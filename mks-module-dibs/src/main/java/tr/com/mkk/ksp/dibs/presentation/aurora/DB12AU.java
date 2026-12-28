package tr.com.mkk.ksp.dibs.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DIBSHabrGenlDetail;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class DB12AU extends AuroraScreenUI {

	/**
	 * Giriş durumundaki depo devir listesini ekrana gonderir. DIBS_DB_GELEN_DEPO_DEVIR_LISTELE
	 * 
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_DB_DB12_GET_GELEN_DEPO_DEVIR_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_DB_DB12_GET_GELEN_DEPO_DEVIR_LIST)
 public static CSBag getDbGelenDepoDevirListe(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet resultSet = null;
		try {

			session = HibernateUtil.getSession();
			String uyeKodu = inBag.get("UYE_KODU").toString();

			StringBuilder strBuf = new StringBuilder();
			strBuf.append("SELECT ");
			strBuf.append(CacheUtil.getGeneralParamByKeyCode("DB12_HINT", "  /*+LEADING(depo) INDEX(aim I_ACCSINMBR_CSDACCID)*/ ").getKeyValue());
			strBuf.append(" DEPO.OBJID AS OBJID, MESSAGE.MESSAGE_ID AS MESSAGE_ID, ");
			strBuf.append("DEPO.MSG_SEQ_NO AS MSG_SEQ_NO, BANK1.BANK_CODE AS BANK_CODE, ");
			strBuf.append("BANK1.BANK_NAME AS BANK_NAME, BRANCH1.BRANCH_CODE AS BRANCH_CODE, ");
			strBuf.append("BRANCH1.BRANCH_NAME AS BRANCH_NAME, MBR.MBR_ID AS MBR_ID, ");
			strBuf.append("BRANCH2.BRANCH_CODE AS BRANCH_CODE2, MIC.MIC AS MIC, ");
			strBuf.append("ISIN.ISIN AS ISIN, SAD.ADD_DEF_CODE AS ADD_DEF_CODE, ");
			strBuf.append("DEPO.AMOUNT AS AMOUNT, DEPO.PURCHASING_DATE AS PURCHASING_DATE, ");
			strBuf.append("DEPO.RCV_INV_NAME AS RCV_INV_NAME, ");
			strBuf.append("DEPO.PURCHASING_COST AS PURCHASING_COST, ");
			strBuf.append("DEPO.RCV_ACC_NO AS RCV_ACC_NO, ");
			strBuf.append("DEPO.DEPO_TRANSFER_COMMENT AS DEPO_TRANSFER_COMMENT ");
			strBuf.append("FROM DIBS_DEPO_DEVIR_LISTESI DEPO,");
			strBuf.append("ISINS_MICS IM, ");
			strBuf.append("MICS MIC, ");
			strBuf.append("ISINS ISIN,");
			strBuf.append("MESSAGES MESSAGE, ");
			strBuf.append("SEC_ADDITIONAL_DEFS SAD, ");
			strBuf.append("ACCS_IN_MBRS AIM, ");
			strBuf.append("BANKS BANK1, ");
			strBuf.append("BANK_BRANCHES BRANCH1, ");
			strBuf.append("BANKS BANK2, ");
			strBuf.append("BANK_BRANCHES BRANCH2, ");
			strBuf.append("MEMBERS MBR ");
			strBuf.append("WHERE IM.RECORD_STATUS = 'A' ");
			strBuf.append("AND MIC.RECORD_STATUS = 'A' ");
			strBuf.append("AND ISIN.RECORD_STATUS = 'A' ");
			strBuf.append("AND MESSAGE.RECORD_STATUS = 'A' ");
			strBuf.append("AND SAD.RECORD_STATUS = 'A' ");
			strBuf.append("AND AIM.RECORD_STATUS = 'A' ");
			strBuf.append("AND BANK1.RECORD_STATUS = 'A' ");
			strBuf.append("AND BRANCH1.RECORD_STATUS = 'A' ");
			strBuf.append("AND BANK2.RECORD_STATUS = 'A' ");
			strBuf.append("AND BRANCH2.RECORD_STATUS = 'A' ");
			strBuf.append("AND MBR.RECORD_STATUS = 'A' ");
			strBuf.append("AND (    (DEPO.ISIN_MIC_OID = IM.OBJID) ");
			strBuf.append("AND (IM.ISIN_OID = ISIN.OBJID) ");
			strBuf.append("AND (IM.MIC_OID = MIC.OBJID) ");
			strBuf.append("AND (DEPO.ADD_DEF_CODE = SAD.OBJID) ");
			strBuf.append("AND (AIM.MBR_ID_OID = DEPO.RCV_MBR_ID_OID) ");
			strBuf.append("AND (AIM.CSD_ACC_ID_OID = DEPO.RCV_ACC_ID_OID) ");
			strBuf.append("AND (BANK1.OBJID = DEPO.SDR_BANK_CODE_OID) ");
			strBuf.append("AND (BRANCH1.OBJID = DEPO.SDR_BANK_BRANCH_OID) ");
			strBuf.append("AND (BANK2.OBJID = DEPO.RCV_BANK_CODE_OID) ");
			strBuf.append("AND (BRANCH2.OBJID = DEPO.RCV_BANK_BRANCH_OID) ");
			strBuf.append("AND (BRANCH2.OBJID = MBR.BANK_BRANCH_OID) ");
			strBuf.append("AND (MBR.OBJID = DEPO.RCV_MBR_ID_OID) ");
			strBuf.append("AND (MESSAGE.OBJID = DEPO.MSG_ID_OID) ");
			strBuf.append("AND (DEPO.ENTRY_EXIT_CODE = 'G') ");
			strBuf.append("AND (DEPO.OP_STAT = 'GR') ");
			strBuf.append("AND (DEPO.MESAJ_TARIHI = to_date(" + new MKKDateTime(true) + ",'YYYYMMDD') ) ");
			if (!uyeKodu.equals(KSPConstants.MKK_CODE))
				strBuf.append("AND MBR.MBR_ID = ? ");
			strBuf.append(") ");
			strBuf.append("ORDER BY MESSAGE.MESSAGE_ID, DEPO.MSG_SEQ_NO ");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(strBuf.toString());
			if (!uyeKodu.equals(KSPConstants.MKK_CODE))
				pstmt.setString(1, uyeKodu);
			resultSet = pstmt.executeQuery();
			int i = 0;

			while (resultSet.next()) {
				Query<DIBSHabrGenlDetail> queryDetail = session.createQuery("select dh from DIBSHabrGenlDetail dh where dh.depoDevirOid = :objid");
				queryDetail.setParameter("objid", resultSet.getString(1));
				List<DIBSHabrGenlDetail> ddetailList = queryDetail.list();
				StringBuilder ad = new StringBuilder("");
				StringBuilder hno = new StringBuilder("");
				StringBuilder kimlik = new StringBuilder("");
				StringBuilder adres = new StringBuilder("");
				for (int j = 0; j < ddetailList.size(); j++) {
					DIBSHabrGenlDetail hb = ddetailList.get(j);
					ad.append(hb.getSdrInvName() == null ? "" : hb.getSdrInvName());
					hno.append(hb.getSdrAccNo() == null ? "" : hb.getSdrAccNo());
					kimlik.append(hb.getSdrTcknVkn() == null ? "" : hb.getSdrTcknVkn());
					adres.append(hb.getAddress() == null ? "" : hb.getAddress());
					ad.append(" ");
					hno.append(" ");
					kimlik.append(" ");
					adres.append(" ");
				}
				outBag.put("OTABLE", i, "OBJ_ID", resultSet.getString(1));
				outBag.put("OTABLE", i, "MESSAGE_ID", resultSet.getString(2));
				outBag.put("OTABLE", i, "MSG_SEQ_NO", resultSet.getString(3));
				outBag.put("OTABLE", i, "SDR_BANK_CODE", resultSet.getString(4));
				outBag.put("OTABLE", i, "SDR_BANK_NAME", resultSet.getString(5));
				outBag.put("OTABLE", i, "SDR_BRANCH_CODE", resultSet.getString(6));
				outBag.put("OTABLE", i, "SDR_BRANCH_NAME", resultSet.getString(7));
				outBag.put("OTABLE", i, "RCV_MBR_ID", resultSet.getString(8));
				outBag.put("OTABLE", i, "RCV_BRANCH_CODE", resultSet.getString(9));
				outBag.put("OTABLE", i, "MIC", resultSet.getString(10));
				outBag.put("OTABLE", i, "ISIN", resultSet.getString(11));
				outBag.put("OTABLE", i, "SEC_ADD_DEF_CODE", resultSet.getString(12));
				outBag.put("OTABLE", i, "AMOUNT", resultSet.getBigDecimal(13) == null ? "" : resultSet.getBigDecimal(13).toString());
				outBag.put("OTABLE", i, "PURCHASING_DATE",
						resultSet.getDate(14) == null ? "" : MKKDateTimeUtil.formatAsMKKDate((resultSet.getDate(14))));
				outBag.put("OTABLE", i, "INVESTOR_NAME", resultSet.getString(15));
				outBag.put("OTABLE", i, "PURCHASING_COST", resultSet.getBigDecimal(16) == null ? "" : resultSet.getBigDecimal(16).toString());
				outBag.put("OTABLE", i, "RECEIVER_INVESTOR_ACCOUNT_NO", resultSet.getString(17));
				outBag.put("OTABLE", i, "DESCRIPTION", resultSet.getString(18));
				outBag.put("OTABLE", i, "GONDEREN_AD_SOYAD_UNVAN", ad.toString().trim());
				outBag.put("OTABLE", i, "GONDEREN_HESAP_NO", hno.toString().trim());
				outBag.put("OTABLE", i, "GONDEREN_TCKN_VKN_YKN", kimlik.toString().trim());
				outBag.put("OTABLE", i, "GONDEREN_ADRES", adres.toString().trim());
				i++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.close(resultSet);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return outBag;
	}

	/**
	 * Gelen DIBS Depo Devir mesajının onaylanmasını- iade edilmesini sağlar. DIBS_DB_12AU_PROCESS_TRANS_INCOMING
	 */

	@AuroraService(serviceName = AuroraServiceEnum.DIBS_DB_DB12_PROCESS_TRANS_INCOMING, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_DB_DB12_PROCESS_TRANS_INCOMING)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout;
		SP orderResult = new SP();
		String purpose = "";
		try {
			boolean kayit_var_mi = false;
			for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
				if (inBag.get("OTABLE", i, "IS_SELECTED").toString().equals("1")) {
					kayit_var_mi = true;
					i = inBag.getSize("OTABLE");
				}
			}

			if (!kayit_var_mi) {
				ExceptionHandler
						.throwCSException("'İşlemi gerçekleştirebilmek için tablodan satırbaşındaki kutucuk işaretlenerek depo devri seçilmelidir.");
			}

			String button = inBag.get("BUTTON").toString();

			if (button.equals("ACCEPT"))
				purpose = DIBSConstants.DB_CONFIRM_TRANS_INCOMING;
			else if (button.equals("CANCEL"))
				purpose = DIBSConstants.DB_SEND_TRANS_INCOMING_BACK;

			spout = createMessage(inBag, KSPConstants.DIBS, purpose);
			int orderIndex = 0;

			if (button.equals("ACCEPT"))
				spout.put("PROCESS_TYPE", "ACCEPT");
			else if (button.equals("CANCEL"))
				spout.put("PROCESS_TYPE", "CANCEL");

			for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
				try {
					if (inBag.get("OTABLE", i, "IS_SELECTED").toString().equals("1")) {
						if (inBag.get("OTABLE", i, "MESSAGE_ID") == null || inBag.get("OTABLE", i, "MESSAGE_ID").toString().equals(""))
							ExceptionHandler.throwCSException("Mesaj numarası tanımlı değil");

						if (inBag.get("OTABLE", i, "MSG_SEQ_NO") == null || inBag.get("OTABLE", i, "MSG_SEQ_NO").toString().equals(""))
							ExceptionHandler.throwCSException("Emir numarası tanımlı değil");

						orderIndex++;
						DIBSUtil.call_SERVICE_DB(spout,
								orderIndex,
								inBag.get("OTABLE", i, "MESSAGE_ID").toString(),
								inBag.get("OTABLE", i, "MSG_SEQ_NO").toString(),
								"",
								MksServiceEnum.DIBS_DEPODEVIR_PROCESS_DB12,
								orderResult);

					}
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}
			}

			StringBuilder sb = new StringBuilder(" Mesajınız " + spout.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");

			for (int j = 1; j < orderResult.getSize("LIST"); j++) {
				sb.append(j + ". emrin sonucu:  " + orderResult.getAsString("LIST", j, "MESSAGE_ID") + "   "
						+ orderResult.getAsString("LIST", j, "ORDER_NO") + "   " + orderResult.getAsString("LIST", j, "ERROR_CODE") + "   "
						+ orderResult.getAsString("LIST", j, "ERROR_DETAILS") + "\n");
			}

			createScreenMessage(outBag, sb.toString());
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}
