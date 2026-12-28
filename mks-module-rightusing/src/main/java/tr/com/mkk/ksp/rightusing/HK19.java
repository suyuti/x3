package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.ksp.rightusing.orm.RuInfoDivident;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWOPrice;
import tr.com.mkk.ksp.rightusing.orm.SecRuSqueezeOut;

/**
 * HK19 Hak Kullanım Küsurat farkı hesaplama, periyodik olarak çalışır
 * 
 * @author cparlak
 */
@Component(name = MksComponent.RightUsing)
public class HK19 implements ErrorConstants {

	/**
	 * <b>Servis adi: </b>HK_19_PROCESS_BATCH <br>
	 * <b>Amac: </b> Kayıt tarihi ya da işlem tarihi güncel tarihe eşit olan Hak
	 * Kullanım kayıtlarını bulup küsurat farklarını hesaplar ve ilgili
	 * kayıtları yaratır. <br>
	 * <b>Spect: </b>Hak Kullanımları HK19 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HK_19_PROCESS_BATCH)
	public SP calculateAndProcessRightUsingFractions(SP spIn) throws KSPException {
		SP spOut = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		String sqlStr = "";
		Session session = null;
		Iterator<?> it = null;
		MKKDateTime today = new MKKDateTime(true);
		int orderSum = 0;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			session = HibernateUtil.getSession();
			String rhnaOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.REHIN_ALINAN_KIYMETLER);

			String takasOid = null;
			SP takasOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(KSPConstants.TAKASBANK_CODE, "", "");
			if (takasOidSP.existsKey("MBR_OID"))
				takasOid = takasOidSP.getAsString("MBR_OID");

			/**
			 * BEDELSIZ Hak Kullanım işlemleri için aşağıdakiler yapılır.
			 */
			/**
			 * Bedelsiz işlemine ait Hak Kullanım Kayıtları üye, hesap, isin_mic
			 * ve ektanım bazında toplanır.
			 */
			sqlStr = generateRightUsersSQL(KSPConstants.RU_OPCODE_BEDELSIZ, rhnaOid, takasOid);
			pstmt = conn.prepareStatement(sqlStr);
			result = pstmt.executeQuery();
			/**
			 * Herbir kayıt için balance tablosundaki toplam bakiye bulunur.
			 */
			while (result.next()) {
				orderSum++;
				String mbrIdOid = result.getString("MBR_ID_OID");
				String accNoOid = result.getString("ACC_ID_OID");
				String isinMicOid = result.getString("ISIN_MIC_OID");
				String addDefOid = result.getString("ADD_DEF_CODE_OID");
				BigDecimal totalRuAmount = result.getBigDecimal("AMOUNT");
				BigDecimal totalBalSubjectToRu = result.getBigDecimal("BALANCE");
				String ruInfosOid = result.getString("RU_INFOS_OID");

				Query ruWopQuery = session.createQuery("select ruwop from RuInfoWOPrice ruwop where ruwop.ruRefOid=:ruRefOid");
				ruWopQuery.setParameter("ruRefOid", ruInfosOid);
				List<?> listWop = ruWopQuery.list();

				RuInfoWOPrice ruWop = null;
				BigDecimal ruwopRatio = new BigDecimal("0");
				for (int r = 0; r < listWop.size(); r++) {
					ruWop = (RuInfoWOPrice) listWop.get(r);
					ruwopRatio = ruwopRatio.add(ruWop.getRuRatio());
				}

				BigDecimal expectedRuBalance = totalBalSubjectToRu.multiply(ruwopRatio.divide(new BigDecimal(100), 12, BigDecimal.ROUND_UNNECESSARY));
				BigDecimal distBalance = expectedRuBalance.subtract(totalRuAmount);
				distBalance = distBalance.setScale(3, BigDecimal.ROUND_DOWN);
				if (distBalance.compareTo(new BigDecimal(0)) > 0 && distBalance.compareTo(new BigDecimal(1)) < 0) {
					RightUsers ru = new RightUsers();
					ru.setIsinMicOid(isinMicOid);
					ru.setAddDefOid(addDefOid);
					ru.setMbrIdOid(mbrIdOid);
					ru.setComissionDate(today.toString());
					ru.setAccIdOid(accNoOid);
					ru.setRuRefOid(ruInfosOid);
					ru.setSubAccIdOid(RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST));
					ru.setBalSubjectToRu(new BigDecimal(0));
					ru.setRuBalance(distBalance);
					ru.setOpType(KSPConstants.RU_OPCODE_BEDELSIZ);
					ru.setOpStat(RightUsingConstants.GIRIS);
					ru.setRuCreatingDate(new MKKDateTime(true).toDateString());
					ru.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
					session.save(ru);
					session.flush();
				}
			} /* Bedelsiz */
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);

			/**
			 * TEMETTÜ Hak Kullanım işlemleri için aşağıdakiler yapılır.
			 */
			/**
			 * Brüt Temettü işlemine ait Hak Kullanım Kayıtları üye, hesap,
			 * isin_mic ve ektanım bazında toplanır.
			 */
			sqlStr = generateRightUsersSQL(KSPConstants.RU_OPCODE_TEMETTU_BRUT, rhnaOid, takasOid);
			pstmt = conn.prepareStatement(sqlStr);
			result = pstmt.executeQuery();

			/**
			 * Herbir brüt kayıt için balance tablosundaki toplam bakiye
			 * bulunur.
			 */
			while (result.next()) {
				orderSum++;
				String mbrIdOid = result.getString("MBR_ID_OID");
				String accNoOid = result.getString("ACC_ID_OID");
				String isinMicOid = result.getString("ISIN_MIC_OID");
				String addDefOid = result.getString("ADD_DEF_CODE_OID");
				BigDecimal totalRuAmount = result.getBigDecimal("AMOUNT");
				BigDecimal totalBalSubjectToRu = result.getBigDecimal("BALANCE");
				String ruInfosOid = result.getString("RU_INFOS_OID");

				Query ruDivQuery = session.createQuery("select rudiv from RuInfoDivident rudiv where rudiv.ruRefOid=:ruRefOid");
				ruDivQuery.setParameter("ruRefOid", ruInfosOid);
				List<?> listDiv = ruDivQuery.list();
				RuInfoDivident ruDiv = (RuInfoDivident) listDiv.get(0);

				BigDecimal expectedRuBalance = totalBalSubjectToRu
						.multiply(ruDiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_UNNECESSARY));
				BigDecimal distBalance = expectedRuBalance.subtract(totalRuAmount);
				distBalance = distBalance.setScale(2, BigDecimal.ROUND_HALF_UP);
				if (distBalance.compareTo(new BigDecimal(0)) > 0 && distBalance.compareTo(new BigDecimal(1)) < 0) {
					RightUsers ru = new RightUsers();
					ru.setIsinMicOid(isinMicOid);
					ru.setAddDefOid(addDefOid);
					ru.setMbrIdOid(mbrIdOid);
					ru.setComissionDate(today.toString());
					ru.setAccIdOid(accNoOid);
					ru.setRuRefOid(ruInfosOid);
					ru.setSubAccIdOid(RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST));
					ru.setBalSubjectToRu(new BigDecimal(0));
					ru.setRuBalance(distBalance);
					ru.setOpType(KSPConstants.RU_OPCODE_TEMETTU_BRUT);
					ru.setOpStat(RightUsingConstants.GIRIS);
					ru.setRuCreatingDate(new MKKDateTime(true).toDateString());
					ru.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
					session.save(ru);
					session.flush();
				}
			} // Net Temettü
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			/**
			 * Net Temettü işlemine ait Hak Kullanım Kayıtları üye, hesap,
			 * isin_mic ve ektanım bazında toplanır.
			 */
			sqlStr = generateRightUsersSQL(KSPConstants.RU_OPCODE_TEMETTU_NET, rhnaOid, takasOid);
			pstmt = conn.prepareStatement(sqlStr);
			result = pstmt.executeQuery();
			/**
			 * Herbir net kayıt için balance tablosundaki toplam bakiye bulunur.
			 */
			while (result.next()) {
				orderSum++;
				String mbrIdOid = result.getString("MBR_ID_OID");
				String accNoOid = result.getString("ACC_ID_OID");
				String isinMicOid = result.getString("ISIN_MIC_OID");
				String addDefOid = result.getString("ADD_DEF_CODE_OID");
				BigDecimal totalRuAmount = result.getBigDecimal("AMOUNT");
				BigDecimal totalBalSubjectToRu = result.getBigDecimal("BALANCE");
				String ruInfosOid = result.getString("RU_INFOS_OID");

				Query ruDivQuery = session.createQuery("select rudiv from RuInfoDivident rudiv where rudiv.ruRefOid=:ruRefOid");
				ruDivQuery.setParameter("ruRefOid", ruInfosOid);
				List<?> listDiv = ruDivQuery.list();
				RuInfoDivident ruDiv = (RuInfoDivident) listDiv.get(0);

				BigDecimal expectedRuBalance = totalBalSubjectToRu
						.multiply(ruDiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_UNNECESSARY));
				BigDecimal distBalance = expectedRuBalance.subtract(totalRuAmount);
				distBalance = distBalance.setScale(2, BigDecimal.ROUND_HALF_UP);
				if (distBalance.compareTo(new BigDecimal(0)) > 0 && distBalance.compareTo(new BigDecimal(1)) < 0) {
					RightUsers ru = new RightUsers();
					ru.setIsinMicOid(isinMicOid);
					ru.setAddDefOid(addDefOid);
					ru.setMbrIdOid(mbrIdOid);
					ru.setComissionDate(today.toString());
					ru.setAccIdOid(accNoOid);
					ru.setRuRefOid(ruInfosOid);
					ru.setSubAccIdOid(RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST));
					ru.setBalSubjectToRu(new BigDecimal(0));
					ru.setRuBalance(distBalance);
					ru.setOpType(KSPConstants.RU_OPCODE_TEMETTU_NET);
					ru.setOpStat(RightUsingConstants.GIRIS);
					ru.setRuCreatingDate(new MKKDateTime(true).toDateString());
					ru.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
					session.save(ru);
					session.flush();
				}
			} // Brüt Temettü
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);

			// ORTAKLIKTAN CIKARMA Hak Kullanım işlemleri için aşağıdakiler
			// yapılır.
			// ORTAKLIKTAN CIKARMA (net) işlemine ait Hak Kullanım Kayıtları
			// üye, hesap, isin_mic ve ektanım bazında toplanır.
			sqlStr = generateRightUsersSQL(KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_NET, rhnaOid, takasOid);
			pstmt = conn.prepareStatement(sqlStr);
			result = pstmt.executeQuery();
			// Herbir net kayıt için balance tablosundaki toplam bakiye bulunur.

			while (result.next()) {
				orderSum++;
				String mbrIdOid = result.getString("MBR_ID_OID");
				String accNoOid = result.getString("ACC_ID_OID");
				String isinMicOid = result.getString("ISIN_MIC_OID");
				String addDefOid = result.getString("ADD_DEF_CODE_OID");
				BigDecimal totalRuAmount = result.getBigDecimal("AMOUNT");
				BigDecimal totalBalSubjectToRu = result.getBigDecimal("BALANCE");
				String ruInfosOid = result.getString("RU_INFOS_OID");

				Query ruDivQuery = session.createQuery("select squ from SecRuSqueezeOut squ where squ.ruRefOid=:ruRefOid");
				ruDivQuery.setParameter("ruRefOid", ruInfosOid);
				List<?> listDiv = ruDivQuery.list();
				SecRuSqueezeOut squ = (SecRuSqueezeOut) listDiv.get(0);

				BigDecimal expectedRuBalance = totalBalSubjectToRu
						.multiply(squ.getSquOutNetRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_UNNECESSARY));
				BigDecimal distBalance = expectedRuBalance.subtract(totalRuAmount);
				distBalance = distBalance.setScale(2, BigDecimal.ROUND_HALF_UP);
				if (distBalance.compareTo(new BigDecimal(0)) > 0 && distBalance.compareTo(new BigDecimal(1)) < 0) {
					RightUsers ru = new RightUsers();
					ru.setIsinMicOid(isinMicOid);
					ru.setAddDefOid(addDefOid);
					ru.setMbrIdOid(mbrIdOid);
					ru.setComissionDate(today.toString());
					ru.setAccIdOid(accNoOid);
					ru.setRuRefOid(ruInfosOid);
					ru.setSubAccIdOid(RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST));
					ru.setBalSubjectToRu(new BigDecimal(0));
					ru.setRuBalance(distBalance);
					ru.setOpType(KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_NET);
					ru.setOpStat(RightUsingConstants.GIRIS);
					ru.setRuCreatingDate(new MKKDateTime(true).toDateString());
					ru.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
					session.save(ru);
					session.flush();
				}
			} // ORTAKLIKTAN CIKARMA (net)
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spOut;
	}

	private static String generateRightUsersSQL(String ruType, String rhnaOid, String takasOid) throws KSPException {
		MKKDateTime today = new MKKDateTime(true);
		String sqlStr = "SELECT SR.MBR_ID_OID AS MBR_ID_OID, SR.ACC_ID_OID AS ACC_ID_OID, " +
				"SR.ISIN_MIC_OID AS ISIN_MIC_OID, " +
				"SR.ADD_DEF_CODE_OID AS ADD_DEF_CODE_OID, " +
				"SUM(SR.AMOUNT) AS AMOUNT, " +
				"SUM(SR.BAL_SUBJECT_TO_RU) AS BALANCE, " +
				"INFO.OBJID RU_INFOS_OID " +
				"FROM SEC_RIGHT_USERS SR, SEC_RU_INFOS INFO, SEC_ADDITIONAL_DEFS SAD " +
				"WHERE SR.RECORD_STATUS = 'A'  " +
				"AND INFO.RECORD_STATUS = 'A' " +
				"AND SAD.RECORD_STATUS = 'A' " +
				"AND SR.RU_INFOS_OID = INFO.OBJID " +
				"AND SR.ADD_DEF_CODE_OID = SAD.OBJID " +
				"AND SR.RU_TYPE = '" + ruType + "' " +
				"AND SR.MBR_ID_OID <> '" + takasOid + "'   " +
				"AND SR.SUB_ACC_CODE_OID <> '" + rhnaOid + "'  " +
				"AND SR.OP_STAT =  '" + RightUsingConstants.GIRIS + "' " +
				"AND ( " +
				"(INFO.CAP_INC_DATE = TO_DATE('" + today + "', 'yyyymmdd') AND INFO.OP_STAT = '" + RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI
				+ "' AND SAD.OPEN_CLOSE_FLAG ='" + KSPConstants.HALKA_KAPALI + "') OR " +
				"(INFO.TRANS_DATE = TO_DATE('" + today + "', 'yyyymmdd') AND INFO.OP_STAT = '" + RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI
				+ "' AND SAD.OPEN_CLOSE_FLAG ='" + KSPConstants.HALKA_ACIK + "') " +
				") " +
				"GROUP BY INFO.OBJID, SR.MBR_ID_OID, SR.ACC_ID_OID, SR.ISIN_MIC_OID, SR.ADD_DEF_CODE_OID";
		return sqlStr;
	}
}