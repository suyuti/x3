package tr.com.mkk.ksp.rightusing;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.DivDistinctionReqInvs;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.RightUsing)
public class HK60 implements ErrorConstants, KSPConstants {

	@MksService(serviceName = MksServiceEnum.HK60_DIV_DISTINCTION_REQUEST_CONFIRM)
	public SP confirmDividendDistinctionRequest(SP spIn) throws KSPException {

		SP privilage = new SP();

		privilage.put("USER_CODE", spIn.getAsString("SENDER"));
		privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
		privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_CONFIRM);
		privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
		RightUsingUtil.askForPrivilage(privilage);

		try {
			Session session = HibernateUtil.getSession();
			String divDistReqOid = spIn.getAsString("DIV_DIST_REQ_OBJID");
			DivDistinctionReqInvs divDistReq = session.get(DivDistinctionReqInvs.class, divDistReqOid);
			RightUsers rUser = session.get(RightUsers.class, divDistReq.getDistSecRightUsersOid());

			/**
			 * Hak Kullanım Sahipleri listesinde kaydın durumu KG olmalıdır.
			 * "HK86"
			 */
			if (!RightUsingConstants.KABUL_GIRIS.equals(rUser.getOpStat()))
				throw new KSPException(HK86_errorCode, "HK86");

			rUser.setOpStat(RightUsingConstants.GIRIS);
			session.update(rUser);

			divDistReq.setApFlag(RightUsingConstants.PASIF);
			session.update(divDistReq);

			DivDistinctionReqInvs newDivDistReq = new DivDistinctionReqInvs();
			newDivDistReq.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			newDivDistReq.setDistSecRightUsersOid(divDistReq.getDistSecRightUsersOid());
			newDivDistReq.setNetSecRightUsersOid(divDistReq.getNetSecRightUsersOid());
			newDivDistReq.setRequestReason(divDistReq.getRequestReason());
			newDivDistReq.setRegistryNo(divDistReq.getRegistryNo());
			newDivDistReq.setAddress(divDistReq.getAddress());
			newDivDistReq.setCountryCodeOid(divDistReq.getCountryCodeOid());
			newDivDistReq.setPermAgentTitle(divDistReq.getPermAgentTitle());
			newDivDistReq.setTaxDept(divDistReq.getTaxDept());
			newDivDistReq.setTaxNo(divDistReq.getTaxNo());
			newDivDistReq.setTitle(divDistReq.getTitle());
			newDivDistReq.setReasonExplanation(divDistReq.getReasonExplanation());
			newDivDistReq.setStopageRatio(divDistReq.getStopageRatio());
			newDivDistReq.setOpStat(RightUsingConstants.KABUL_ONAY);
			newDivDistReq.setApFlag(RightUsingConstants.AKTIF);
			session.save(newDivDistReq);

			session.flush();
			SP spnotif = RightUsingUtil.prepareDivDistReqNotification(divDistReqOid, spIn.getAsString("MESSAGE_ID"));
			spIn.putAll(spnotif);
			spIn.remove("MSG_FUNCTION_OID");
			spIn.remove("TYPE");
			spIn.remove("PURPOSE");
			RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_CONFIRM, KSPConstants.HAK_KULLANIM, "", false);

			String serbSubAccOid = "";
			SP subAccSP = new SP();
			subAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			subAccSP.put("subAccCode", KSPConstants.REHIN_ALINAN_KIYMETLER);
			subAccSP = ServiceExecuter.execute(subAccSP);
			if (!subAccSP.isEmpty()) {
				serbSubAccOid = subAccSP.get("subAccOid").toString();
			}

			if (rUser.getPlListOid() != null && rUser.getSubAccIdOid().equals(serbSubAccOid)) {

				SP spSendParams = new SP();
				spSendParams.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID);// "MKK_RT_FIND_LIST_INFORMATION_BY_OID");
				spSendParams.put("PL_LIST_OID", rUser.getPlListOid());
				SP spGetParams = ServiceExecuter.execute(spSendParams);

				spIn.put("SDR_MBR_ID", RightUsingUtil.call_ACCOUNT_GET_MEMBER("", spGetParams.getAsString("SENDER_MEMBER"), "").getAsString("MBR_ID"));
				spIn.put("RCV_MBR_ID", RightUsingUtil.call_ACCOUNT_GET_MEMBER("", spGetParams.getAsString("RCV_MEMBER"), "").getAsString("MBR_ID"));
				spIn.remove("MSG_FUNCTION_OID");
				spIn.remove("TYPE");
				spIn.remove("PURPOSE");

				RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
						spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_HK60_NOTIF_FOR_PL, KSPConstants.HAK_KULLANIM, "", false);

				MkkLogger.log(MkkLevel.INFO, "rUser_objid : " + rUser.getObjid() + " rUser_plListObjid :" + rUser.getPlListOid()
						+ " HK60_NOTIF_FOR_PL bildirimi atılmıştır.");

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.HK60_DIV_DISTINCTION_REQUEST_ACCEPT)
	public SP acceptDividendDistinctionRequest(SP spIn) throws KSPException {

		SP privilage = new SP();

		privilage.put("USER_CODE", spIn.getAsString("SENDER"));
		privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
		privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_ACCEPT);
		privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
		RightUsingUtil.askForPrivilage(privilage);

		try {
			Session session = HibernateUtil.getSession();
			String divDistReqOid = spIn.getAsString("DIV_DIST_REQ_OBJID");
			DivDistinctionReqInvs divDistReq = session.get(DivDistinctionReqInvs.class, divDistReqOid);
			RightUsers rUser = session.get(RightUsers.class, divDistReq.getDistSecRightUsersOid());

			/**
			 * Hak Kullanım Sahipleri listesinde kaydın durumu GO olmalıdır.
			 * "HK69"
			 */

			if (!RightUsingConstants.GIRIS_ONAY.equals(rUser.getOpStat()))
				throw new KSPException(HK69_errorCode, "HK69");
			rUser.setOpStat(RightUsingConstants.KABUL_GIRIS);
			session.update(rUser);

			divDistReq.setApFlag(RightUsingConstants.PASIF);
			session.update(divDistReq);

			DivDistinctionReqInvs newDivDistReq = new DivDistinctionReqInvs();
			newDivDistReq.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			newDivDistReq.setDistSecRightUsersOid(divDistReq.getDistSecRightUsersOid());
			newDivDistReq.setNetSecRightUsersOid(divDistReq.getNetSecRightUsersOid());
			newDivDistReq.setRequestReason(divDistReq.getRequestReason());
			newDivDistReq.setRegistryNo(divDistReq.getRegistryNo());
			newDivDistReq.setAddress(divDistReq.getAddress());
			newDivDistReq.setCountryCodeOid(divDistReq.getCountryCodeOid());
			newDivDistReq.setPermAgentTitle(divDistReq.getPermAgentTitle());
			newDivDistReq.setTaxDept(divDistReq.getTaxDept());
			newDivDistReq.setTaxNo(divDistReq.getTaxNo());
			newDivDistReq.setTitle(divDistReq.getTitle());
			newDivDistReq.setReasonExplanation(divDistReq.getReasonExplanation());
			newDivDistReq.setStopageRatio(divDistReq.getStopageRatio());
			newDivDistReq.setOpStat(RightUsingConstants.KABUL_GIRIS);
			newDivDistReq.setApFlag(RightUsingConstants.AKTIF);
			session.save(newDivDistReq);

			session.flush();
			SP spnotif = RightUsingUtil.prepareDivDistReqNotification(divDistReqOid, spIn.getAsString("MESSAGE_ID"));
			spIn.putAll(spnotif);
			RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_ACCEPT, KSPConstants.HAK_KULLANIM, "", false);
			try {
				SP spOut = new SP();
				spIn.putAll(spOut);
				spIn.put("DIV_DIST_REQ_OBJID", newDivDistReq.getObjid());
				spIn.setServiceName(MksServiceEnum.HK60_DIV_DISTINCTION_REQUEST_CONFIRM);
				ServiceExecuter.execute(spIn);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.INFO, "Kayıt onaylanmaya calisilirken hata aldı.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.HK60_DIV_DISTINCTION_REQUEST_REFUSE)
	public SP refuseDividendDistinctionRequest(SP spIn) throws KSPException {

		SP privilage = new SP();

		privilage.put("USER_CODE", spIn.getAsString("SENDER"));
		privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
		privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_REFUSE);
		privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
		RightUsingUtil.askForPrivilage(privilage);

		try {
			Session session = HibernateUtil.getSession();
			String divDistReqOid = spIn.getAsString("DIV_DIST_REQ_OBJID");

			DivDistinctionReqInvs divDistReq = session.get(DivDistinctionReqInvs.class, divDistReqOid);
			RightUsers rUser = session.get(RightUsers.class, divDistReq.getDistSecRightUsersOid());

			/**
			 * Hak Kullanım Sahipleri listesinde kaydın durumu GO, KG ya da GR
			 * olmalıdır. "HK70"
			 */
			if (!(RightUsingConstants.GIRIS_ONAY.equals(rUser.getOpStat()) ||
					RightUsingConstants.KABUL_GIRIS.equals(rUser.getOpStat()) || RightUsingConstants.GIRIS.equals(rUser.getOpStat())))
				throw new KSPException(HK70_errorCode, "HK70");
			String opStat = rUser.getOpStat();
			rUser.setOpStat(RightUsingConstants.IPTAL);
			session.update(rUser);

			divDistReq.setApFlag(RightUsingConstants.PASIF);
			session.update(divDistReq);

			DivDistinctionReqInvs newDivDistReq = new DivDistinctionReqInvs();
			newDivDistReq.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			newDivDistReq.setDistSecRightUsersOid(divDistReq.getDistSecRightUsersOid());
			newDivDistReq.setNetSecRightUsersOid(divDistReq.getNetSecRightUsersOid());
			newDivDistReq.setRequestReason(divDistReq.getRequestReason());
			newDivDistReq.setRegistryNo(divDistReq.getRegistryNo());
			newDivDistReq.setAddress(divDistReq.getAddress());
			newDivDistReq.setCountryCodeOid(divDistReq.getCountryCodeOid());
			newDivDistReq.setPermAgentTitle(divDistReq.getPermAgentTitle());
			newDivDistReq.setTaxDept(divDistReq.getTaxDept());
			newDivDistReq.setTaxNo(divDistReq.getTaxNo());
			newDivDistReq.setTitle(divDistReq.getTitle());
			newDivDistReq.setReasonExplanation(divDistReq.getReasonExplanation());
			newDivDistReq.setStopageRatio(divDistReq.getStopageRatio());
			newDivDistReq.setOpStat(RightUsingConstants.KABUL_IPTAL);
			newDivDistReq.setApFlag(RightUsingConstants.AKTIF);
			session.save(newDivDistReq);

			session.flush();
			SP spnotif = RightUsingUtil.prepareDivDistReqNotification(divDistReqOid, spIn.getAsString("MESSAGE_ID"));
			spIn.putAll(spnotif);
			RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_REFUSE, KSPConstants.HAK_KULLANIM, "", false);
			if (opStat.equals(RightUsingConstants.GIRIS)) {
				spIn.remove("MSG_FUNCTION_OID");
				RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
						spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_REFUSE_NOTIFICATION,
						KSPConstants.HAK_KULLANIM, "", false);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public static void default_validator(SP inSp) throws KSPException {
	}

}