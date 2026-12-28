package tr.com.mkk.ksp.emkt;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.dibs.orm.DibsTCMBMKKBakiye;
import tr.com.mkk.ksp.emkt.internal.EmktUtil;
import tr.com.mkk.ksp.emkt.orm.GunlukBakiyeDagilim;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MksEmktIntegration)
public class EM52 {

	/**
	 * serviceName : EM52_PROCESS_EMKT_DIBS_STOCK_LIST
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.EM52_PROCESS_EMKT_DIBS_STOCK_LIST)
	public SP processEmktDibsStockList(SP spIn) throws Exception {

		Session session = null;
		GunlukBakiyeDagilim gbd = null;

		try {

			session = HibernateUtil.getSession();
			String purpose = "DIBS_MKS_BALANCE_ERROR";

			checkNotExistsRecordMakeNotif(spIn, purpose);

			Query<?> query = session.createQuery(
					"select gbd from GunlukBakiyeDagilim gbd where gbd.processed in(:processed1,:processed2) and gbd.processDate =to_date(:processDate,'YYYY.MM.DD') and gbd.errorCodeOid =:errorCodeOid ");
			query.setParameter("processed1", KSPConstants.HAYIR);
			query.setParameter("processed2", KSPConstants.STAT_ERROR);
			query.setParameter("processDate", new MKKDateTime(true).toDateString());
			query.setParameter("errorCodeOid", new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getErrorCode());

			List list = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			for (int i = 0; i < list.size(); i++) {

				try {
					gbd = (GunlukBakiyeDagilim) list.get(i);

					String isinMicOid = EmktUtil.call_IS_ISIN_DEFINED(gbd.getIsin()).getAsString("ISIN_MIC", 0, "ISIN_MIC_OID");
					DibsTCMBMKKBakiye dibsTcmbBakiye = EmktUtil.getTcmbRecord(isinMicOid, new MKKDateTime(true).toDateString());

					if ((dibsTcmbBakiye == null && gbd.getMkkNomAmount().compareTo(new BigDecimal("0")) != 0)
							|| (dibsTcmbBakiye != null && gbd.getMkkNomAmount().compareTo(new BigDecimal("0")) == 1
									&& gbd.getMkkNomAmount().compareTo(dibsTcmbBakiye.getDolasimBakiye()) != 0)) {
						spIn.remove("MSG_FUNCTION_OID");
						spIn.remove("PURPOSE");
						spIn.put("DOLASIM_BAKIYE", dibsTcmbBakiye != null ? dibsTcmbBakiye.getDolasimBakiye() : new BigDecimal("0"));
						spIn.put("ISIN", gbd.getIsin());
						EmktUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, "1", spIn.getAsString("MESSAGE_OID"), KSPConstants.MKK_CODE,
								purpose, KSPConstants.EMKT, "", false);
					}
					else if ((dibsTcmbBakiye != null && gbd.getMkkNomAmount().compareTo(new BigDecimal("0")) != 0)
							|| gbd.getMkkNomAmount().compareTo(new BigDecimal("0")) == 0) {

						gbd.setProcessed(KSPConstants.EVET);
						session.update(gbd);

						String dbDepoAccOid = EmktUtil.getAccount(KSPConstants.TCMB_CODE, KSPConstants.DIBS_ACC_DBDEPO).getAsString("ACC_OID");
						String subAccOid = EmktUtil.getSubAccountOid(KSPConstants.SERBEST);
						String mbrIdOid = EmktUtil.call_ACCOUNT_GET_MEMBER_AND_CHECK_DEFINED(KSPConstants.TCMB_CODE).getAsString("MBR_OID");
						SP balanceSP = EmktUtil.getAccountBalance(mbrIdOid, isinMicOid, dbDepoAccOid, subAccOid);
						BigDecimal totalNomAmount = gbd.getTcmbNomAmount().add(gbd.getBanksNomAmount());
						BigDecimal dbDepoAmount = new BigDecimal("0");

						if (balanceSP.existsAndNotBlank("BALANCE"))
							dbDepoAmount = balanceSP.get("BALANCE").toBigDecimal();

						if (totalNomAmount.compareTo(dbDepoAmount) == -1) { // totalNomAmount
																			// <
																			// dbDepoAmount
							SP instruction = new SP();
							instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
							instruction.put("MKK_INST_MSG_ID_OID", spIn.getAsString("MESSAGE_OID"));
							instruction.put("MKK_INST_ID", EmktUtil.getNewSequence("SEQ_INSTRUCTION_ID"));
							instruction.put("MKK_INST_SEQ_NO", "1");
							instruction.put("MKK_INST_CODE_OID",
									EmktUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.DIBS_DEPO_CIKIS_TALIMATI)
											.getAsString("MKK_INST_CODE_OID"));
							instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
							instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
							instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
							instruction.put("MKK_INST_ISINMIC_OID", isinMicOid);
							instruction.put("MKK_INST_ADD_DEF_CODE_OID", EmktUtil.getAddDefCodeOid(KSPConstants.ADD_DEF_CODE_A));
							instruction.put("MKK_INST_AMOUNT", dbDepoAmount.subtract(totalNomAmount));
							instruction.put("MKK_INST_REMAINDER", dbDepoAmount.subtract(totalNomAmount));
							instruction.put("MKK_INST_FROM_MEMBER_OID", mbrIdOid);
							instruction.put("MKK_INST_TO_MEMBER_OID", "");
							instruction.put("MKK_INST_FROM_ACC_OID", dbDepoAccOid);
							instruction.put("MKK_INST_FROM_SUB_OID", subAccOid);
							instruction.put("MKK_INST_TO_ACC_OID", "");
							instruction.put("MKK_INST_TO_SUB_OID", subAccOid);
							instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
							instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
							instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
							instruction.put("MKK_INST_END_TIME", new MKKDateTime(false).toTimeString());
							instruction.put("MKK_INST_PIECED", KSPConstants.HAYIR);
							instruction.put("MKK_INST_PRIORITY", "50");
							instruction.put("MKK_INST_CSD_PRIORITY", "0");
							ServiceExecuter.execute(instruction);
						}
						else if (totalNomAmount.compareTo(dbDepoAmount) == 1) {
							SP instruction = new SP();
							instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
							instruction.put("MKK_INST_MSG_ID_OID", spIn.getAsString("MESSAGE_OID"));
							instruction.put("MKK_INST_ID", EmktUtil.getNewSequence("SEQ_INSTRUCTION_ID"));
							instruction.put("MKK_INST_SEQ_NO", "1");
							instruction.put("MKK_INST_CODE_OID",
									EmktUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.DIBS_DEPO_GIRIS_TALIMATI)
											.getAsString("MKK_INST_CODE_OID"));
							instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
							instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
							instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
							instruction.put("MKK_INST_ISINMIC_OID", isinMicOid);
							instruction.put("MKK_INST_ADD_DEF_CODE_OID", EmktUtil.getAddDefCodeOid(KSPConstants.ADD_DEF_CODE_A));
							instruction.put("MKK_INST_AMOUNT", totalNomAmount.subtract(dbDepoAmount));
							instruction.put("MKK_INST_REMAINDER", totalNomAmount.subtract(dbDepoAmount));
							instruction.put("MKK_INST_FROM_MEMBER_OID", "");
							instruction.put("MKK_INST_TO_MEMBER_OID", mbrIdOid);
							instruction.put("MKK_INST_FROM_ACC_OID", "");
							instruction.put("MKK_INST_FROM_SUB_OID", subAccOid);
							instruction.put("MKK_INST_TO_ACC_OID", dbDepoAccOid);
							instruction.put("MKK_INST_TO_SUB_OID", subAccOid);
							instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
							instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
							instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
							instruction.put("MKK_INST_END_TIME", new MKKDateTime(false).toTimeString());
							instruction.put("MKK_INST_PIECED", KSPConstants.HAYIR);
							instruction.put("MKK_INST_PRIORITY", "50");
							instruction.put("MKK_INST_CSD_PRIORITY", "0");
							ServiceExecuter.execute(instruction);
						}
					}
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "", e);
					gbd.setProcessed(KSPConstants.STAT_ERROR);
					ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(((KSPException) e).getCode());
					gbd.setErrorCodeOid(
							errorCode != null ? errorCode.getObjid() : new ErrorCodeModel().findByErrorCode(ErrorConstants.SYS0_errorCode).getObjid());
					session.update(gbd);
				}
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	private static void checkNotExistsRecordMakeNotif(SP spIn, String purpose) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			Query<?> queryNotif = session.createQuery(
					"select dbTcBky from DibsTCMBMKKBakiye dbTcBky, IsinsMic im where im.secStat =:secStat and dbTcBky.isinMicOid = im.objid and dbTcBky.bakiyeTarihi =to_date(:bakiyeTarihi,'YYYY.MM.DD') "
							+
							" and not exists (from GunlukBakiyeDagilim gbd where gbd.isin = im.isin.isin and gbd.processed =:processed and gbd.processDate =to_date(:processDate,'YYYY.MM.DD') and gbd.errorCodeOid =:errorCodeOid) ");
			queryNotif.setParameter("secStat", KSPConstants.EVET);
			queryNotif.setParameter("processed", KSPConstants.HAYIR);
			queryNotif.setParameter("processDate", new MKKDateTime(true).toDateString());
			queryNotif.setParameter("bakiyeTarihi", new MKKDateTime(true).toDateString());
			queryNotif.setParameter("errorCodeOid", new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getErrorCode());

			List list = queryNotif.list();

			for (int i = 0; i < list.size(); i++) {
				DibsTCMBMKKBakiye dbTcBky = (DibsTCMBMKKBakiye) list.get(i);
				spIn.put("DOLASIM_BAKIYE", dbTcBky.getDolasimBakiye());
				spIn.put("ISIN", EmktUtil.getIsinMicFromOid(dbTcBky.getIsinMicOid()).getAsString("ISIN"));
				spIn.remove("MSG_FUNCTION_OID");
				spIn.remove("PURPOSE");
				EmktUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, "1", spIn.getAsString("MESSAGE_OID"), KSPConstants.MKK_CODE, purpose,
						KSPConstants.EMKT, "", false);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}
}