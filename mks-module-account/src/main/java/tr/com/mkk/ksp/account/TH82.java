package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.InvRegPasswdReq;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
/**
 * @author merden
 *
 */
@Component(name = MksComponent.Account)
public class TH82 implements KSPConstants, ErrorConstants {

	/**
	 * Hesabında oluşan bakiyenin ilgili limiti aşması durumunda yatırımcı sicil şifresi basılması gereken yatırımcıların tespit edilmesi sürecidir.
	 * 
	 * @param spIn
	 * @return spOut Service Name = "ACCOUNT_INV_PASSWORD_REQ_ENTRY"
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCOUNT_INV_PASSWORD_REQ_ENTRY)
	public SP process_TH82_BALANCE_CONTROL_BATCH(SP spin) throws KSPException {
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet rs = null;
		SP outSP = new SP();
		try {

			StringBuilder sb = new StringBuilder();
			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);
			
			
			sb.append(" SELECT /*+INDEX (ai I_ACCOUNTIDENTITIES_REGNO)*/ ai.REGISTRY_NO_OID, ai.MBR_ID_OID, ai.CSD_ACC_ID_OID  ");
			sb.append("   FROM account_identities  ai,                                                                         ");
			sb.append("   (SELECT /*+INDEX (ai I_ACCOUNTIDENTITIES_REGNO)*/ ai.REGISTRY_NO_OID, MIN (ai.match_date) match_date ");
			sb.append("      FROM investors b, account_identities ai, members m, accounts a, members m2                        ");
			sb.append("     WHERE TRUNC (b.REGNO_DATE) = TO_DATE (?, 'YYYY-MM-DD')                                             ");
			sb.append("       AND m.mbr_id NOT LIKE ('TEST%')                                                                  ");
			sb.append("       AND m2.mbr_id        != 'KVMKS'                                                                  ");
			sb.append("       AND a.record_status   = 'A'                                                                      ");
			sb.append("       AND a.acc_op_stat     = 'A'                                                                      ");
			sb.append("       AND ai.record_status  = 'A'                                                                      ");
			sb.append("       AND m.record_status   = 'A'                                                                      ");
			sb.append("       AND b.record_status   = 'A'                                                                      ");
			sb.append("       AND m2.record_status  = 'A'                                                                      ");
			sb.append("       AND b.objid = ai.registry_no_oid                                                                 ");
			sb.append("       AND m.objid = ai.mbr_id_oid                                                                      ");
			sb.append("       AND a.objid = ai.csd_acc_id_oid                                                                  ");
			sb.append("       AND b.reg_creator_mbr_id_oid = m2.objid                                                          ");
			sb.append("       AND NOT EXISTS                                                                                   ");
			sb.append("       (SELECT /*+INDEX(irpr I_INVREGPASSREQ_REGNOOID)*/                                                ");
			sb.append("                irpr.registry_no_oid                                                                    ");
			sb.append("          FROM inv_reg_passwd_req irpr                                                                  ");
			sb.append("         WHERE irpr.record_status = 'A'                                                                 ");
			sb.append("           AND irpr.op_stat = 'A'                                                                       ");
			sb.append("           AND irpr.comm_collect_stat != 'X'                                                            ");
            sb.append("           AND irpr.comm_amount > 0                                                                     ");
            sb.append("           AND irpr.registry_no_oid = ai.registry_no_oid )                                              ");
			sb.append("      GROUP BY ai.REGISTRY_NO_OID) s                                                                    ");
			sb.append("     WHERE ai.REGISTRY_NO_OID = s.REGISTRY_NO_OID                                                       ");
			sb.append("       AND ai.MATCH_DATE = s.match_date and ai.record_status = 'A'                                      ");

			pStatement = connection.prepareStatement(sb.toString());

			if (spin.existsKey("TARIH")) {
				pStatement.setString(1, spin.getAsString("TARIH"));
			}
			else {
				java.sql.Date yesterday = new java.sql.Date(MKKDateTimeUtil.addDays(-1).getTime().getTime());
				pStatement.setString(1, yesterday.toString());
			}
			rs = pStatement.executeQuery();

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("TH82_PACKAGE_SIZE", "50").getKeyValue());
			String comPrice = CacheUtil.getGeneralParamByKeyCode("TH82_COM_PRICE", "8").getKeyValue();

			List<SP> packagedList = new ArrayList<SP>();
			int index = 0;
			SP orderSP = null;
			while (rs.next()) {
				orderSP = new SP();
				orderSP.put("REGISTRY_NO_OID", rs.getString("REGISTRY_NO_OID"));
				orderSP.put("MBR_ID_OID", rs.getString("MBR_ID_OID"));
				orderSP.put("CSD_ACC_ID_OID", rs.getString("CSD_ACC_ID_OID"));
				orderSP.put("COM_PRICE", comPrice);
				orderSP.put("ORDER_INDEX", index);
				packagedList.add(index++, orderSP);
			}

			if (packagedList.size() > 0)
				PackageUtil.doPackaging(packagedList, packageSize, spin, spin.getAsString("MSG_FUNCTION_OID"), JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE,
						MksServiceEnum.TH82_PACKAGE_PROCESS, true);

			spin.put(KSPConstants.JOB_QUERY_SIZE, packagedList.size());

			outSP.put("RUN_DESC", "Görev başarılı şekilde gerçekleştirildi. Yeni Şifre Talebi Sayısı:" + index);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(pStatement);
			JdbcUtil.close(connection);
		}
		return outSP;
	}

	@MksService(serviceName = MksServiceEnum.TH82_PACKAGE_PROCESS)
	public SP packageProcess(SP spin) throws KSPException {
		SP executeSP = null;
		SP outSP = new SP();
		String packageId = "";
		String logPrefix = "";
		try {

			List<SP> packageListSP;
			int totalCount = 0;
			packageId = spin.getAsString("PROCESS_PACKAGE_OID");
			logPrefix = "TH82 >> packageProcess >> MessageId: " + spin.getAsString("MESSAGE_OID") + " PackageId: " + packageId + " >> ";

			try {
				packageListSP = (List<SP>) PackageUtil.getPackageContent(packageId);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
				outSP.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				outSP.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);
				return outSP;
			}

			for (SP packageSP : packageListSP) {
				executeSP = new SP();
				executeSP.putAll(packageSP);
				executeSP.putAll(spin);
				executeSP.setServiceName(MksServiceEnum.ACCOUNT_INV_PASSWORD_REQ_ENTRY_PROCESS);

				try {
					ServiceExecuter.executeInNewTx(executeSP);
				}
				catch (Exception e) {

					MkkLogger.log(MkkLevel.WARN,
							logPrefix + " hata aldı, REGISTRY_NO_OID:" + packageSP.getAsString("REGISTRY_NO_OID") + " Hata: " + e.getMessage());
				}
				totalCount++;
			}

			outSP.put("RUN_DETAIL", logPrefix + "İşlenen paket sayısı: [" + packageListSP.size() + "] toplam kayıt sayısı: [" + totalCount + "]");

		}
		catch (Exception e) {
			outSP.put("RUN_DETAIL", logPrefix + " için işlem hata aldı. Hata : " + e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_INV_PASSWORD_REQ_ENTRY_PROCESS)
	public SP process_TH82_BALANCE_CONTROL_BATCH_PROCESS(SP spin) throws KSPException {
		String messageDetail = null;
		SP outSP = new SP();
		Investor investor = null;
		String registryNoOid = "";
		String mbrIdOid = "";
		String csdAccIdOid = "";
		String mobile = "";
		String email = "";
		int orderIndex = 0;
		String comPrice = "8";
		try {
			Session session = HibernateUtil.getSession();
			registryNoOid = spin.getAsString("REGISTRY_NO_OID");
			mbrIdOid = spin.getAsString("MBR_ID_OID");
			csdAccIdOid = spin.getAsString("CSD_ACC_ID_OID");
			orderIndex = spin.get("ORDER_INDEX").toInteger();
			comPrice = spin.getAsString("COM_PRICE");

			try {
				investor = session.get(Investor.class, registryNoOid);
				boolean isDomesticReal = StringUtils.equals(investor.getGercekTuzel(), KSPConstants.KIMLIK_GERCEK) && StringUtils.equals(investor.getForeignFlg(), KSPConstants.UYRUK_YERLI);
				boolean isDomesticNotReal = !StringUtils.equals(investor.getGercekTuzel(), KSPConstants.KIMLIK_GERCEK) && StringUtils.equals(investor.getForeignFlg(), KSPConstants.UYRUK_YERLI);
				try {
					SP addressSP = AccountUtil.getAddressOfInvestor(registryNoOid, KSPConstants.ADRES_IRTIBAT);
					if (isDomesticReal)
					mobile = addressSP.getAsStringNotFound("MOBILE");
					else
					email = addressSP.getAsStringNotFound("EMAIL1");
				}
				catch (Exception ex) {
					MkkLogger.log(MkkLevel.WARN, ex);
					mobile = "";
					email = "";
				}

				Member member = session.get(Member.class, mbrIdOid);
				String userType = getUserType(spin.getAsString("SENDER"));

				SP accSP = new SP();
				accSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				accSP.put("MEMBER_ID", member.getMbrId());
				accSP.put("ACC_OID", csdAccIdOid);
				accSP.put("USER_TYPE", userType);
				accSP.put("MSG_TYPE", KSPConstants.HESAP);
				accSP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
				accSP.put("SEND_OR_RECEIVE", SENDER);
				ServiceExecuter.execute(accSP);

				// Kayıt yoksa insert edilir.
				InvRegPasswdReq invRegPasswd = new InvRegPasswdReq();
				invRegPasswd.setCommCollectStat(STAT_ERROR);
				invRegPasswd.setMbrIdOid(member);
				invRegPasswd.setMbrUsercodeOid(new MbrUserModel().findMbrUserByMbrUsercode(KSPConstants.MKK_BATCH_USER).getObjid());
				invRegPasswd.setReqDate(new MKKDateTime(true).toDateString());
				invRegPasswd.setPassPrintStat(STAT_HAYIR);
				invRegPasswd.setPassSendStat(STAT_HAYIR);
				invRegPasswd.setPassArrivalStat(STAT_HAYIR);
				invRegPasswd.setPortfolioValue(null);
				invRegPasswd.setCommCollectStat(STAT_ERROR);
				invRegPasswd.setCsdAccIdOid(csdAccIdOid);
				invRegPasswd.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				invRegPasswd.setClassCode(KSPConstants.SECURITY_CLASS_CODE_INV);
				invRegPasswd.setRegistryNoOid(investor);
				invRegPasswd.setOpStat(KSPConstants.OP_STAT_AKTIF);

				if (isDomesticReal && StringUtils.isNotBlank(mobile)) {
					invRegPasswd.setCommAmount(new BigDecimal(comPrice));
					invRegPasswd.setCommCollectStat(STAT_EVET);
					invRegPasswd.setPassSendStat(STAT_SEND_SMS);
					invRegPasswd.setPassPrintDate(new MKKDateTime(true).toDateString());
				}

				if (isDomesticReal && !StringUtils.isNotBlank(mobile)) {
					invRegPasswd.setCommAmount(new BigDecimal(comPrice));
                    invRegPasswd.setCommCollectStat(STAT_EVET);
					invRegPasswd.setPassSendStat(STAT_X);
					invRegPasswd.setPassPrintDate(new MKKDateTime(true).toDateString());
				}
				
				if(isDomesticNotReal && StringUtils.isNotBlank(email)) {
					invRegPasswd.setCommAmount(new BigDecimal(comPrice));
					invRegPasswd.setCommCollectStat(STAT_EVET);
					invRegPasswd.setPassSendStat(STAT_SEND_EMAIL);
					invRegPasswd.setPassPrintDate(new MKKDateTime(true).toDateString());
				}
				if (isDomesticNotReal && !StringUtils.isNotBlank(email)) {
                    invRegPasswd.setCommAmount(new BigDecimal(comPrice));
                    invRegPasswd.setCommCollectStat(STAT_EVET);
					invRegPasswd.setPassSendStat(STAT_X);
					invRegPasswd.setPassPrintDate(new MKKDateTime(true).toDateString());
				}

				session.save(invRegPasswd);
				session.flush();

				messageDetail = "REGISTRY_NO_OID: " + registryNoOid + "REGISTRY_NO: " + investor.getRegistryNo()
						+ " - CSD_ACC_ID_OID:" + spin.getAsString("CSD_ACC_ID_OID")
						+ " - MBR_ID:"
						+ member.getObjid();

				MessageDetailUtil.createMessageDetail(spin.getAsString("MESSAGE_OID"), String.valueOf(orderIndex + 1), messageDetail, ErrorConstants._0000_errorCode, false);

			}
			catch (Exception ex) {
				messageDetail = "REGISTRY_NO_OID: " + registryNoOid
						+ " - CSD_ACC_ID_OID:" + spin.getAsString("CSD_ACC_ID_OID")
						+ " - MBR_ID_OID:"
						+ mbrIdOid;
				MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), String.valueOf(orderIndex + 1), messageDetail, new KSPException(ex));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
		}
		return outSP;
	}

	public static String getUserType(String userCode) throws KSPException {
		SP tmpSP = new SP();

		tmpSP.put("USER_CODE", userCode);
		tmpSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);

		return ServiceExecuter.execute(tmpSP).getAsString("USER_TYPE");
	}
}