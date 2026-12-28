package tr.com.mkk.ksp.pon.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class HA15AU extends AuroraScreenUI {
	/**
	 * HA15 ekranında seçilen tab bilgisine göre onay,ilk giriş ve red durumunda olan kayıtları listeler .
	 * 
	 * AURORA Servis : MKK_HA15AU_GET_OFFER_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws Exception
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA15AU_GET_OFFER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HA15AU_GET_OFFER_LIST)
 public static CSBag getOfferList(CSBag inBag) throws Exception, CSException {
		CSBag bag = new CSBag();
		Session session = null;
		try {
			String processType = inBag.get("PROCESS_TYPE").toString();
			String member = inBag.get("MEMBER").toString();
			session = HibernateUtil.getSession();

			StringBuffer queryBuffer = new StringBuffer();

			queryBuffer.append("select mb.mbrId,im.isin.isin,acc.mbrAccNo,acc1.mbrAccNo,sad.addDefCode, ");
			queryBuffer.append(" 	   pon.publicOfferAmount,mbr1.mbrId,pon.stateCode,pon.publicOfferReferenceNumber,pon.refuseReason,mb.title,im.isin.isinDesc,mbr1.title  ");
			queryBuffer.append("  from PublicOfferTransfer as pon,Member as mb,Member as mbr1, IsinsMic as im,SecAdditionalDef as sad,AccsInMbr as acc,AccsInMbr as acc1  ");
			queryBuffer.append(" where pon.issuerMbrCodeOid = mb.objid ");
			queryBuffer.append("   and pon.memberCodeOid = mbr1.objid  ");
			queryBuffer.append("   and pon.isinMicOid = im.objid ");
			queryBuffer.append("   and pon.addDefCodeOid = sad.objid ");
			queryBuffer.append("   and acc.account.objid = pon.investorAccountOid ");
			queryBuffer.append("   and acc1.account.objid = pon.issuerAccountOid ");
			queryBuffer.append("   and mb.mbrId like :issuerMbrCode ");

			if (!StringUtils.equals(KSPConstants.MKK_CODE, member))
				queryBuffer.append(" and mbr1.mbrId =:member ");

			queryBuffer.append(" and im.isin.isin like :isin ");
			queryBuffer.append(" and pon.transferFlag =:transferFlag ");
			queryBuffer.append(" and acc.mbrAccNo like :accNo ");

			if (StringUtils.equals(processType, "GR"))
				queryBuffer.append(" and pon.stateCode =:opCode ");
			else if (StringUtils.equals(processType, "ON"))
				queryBuffer.append(" and pon.stateCode in (:opCode,:opCode1) ");

			queryBuffer.append(" order by pon.stateCode desc ");

			Query<?> query = session.createQuery(queryBuffer.toString());
			query.setParameter("issuerMbrCode", inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString() + "%");
			query.setParameter("isin", inBag.get(PonConstants.PON_ISIN).toString() + "%");
			query.setParameter("accNo", inBag.get(PonConstants.PON_INVESTOR_ACCOUNT_NO).toString() + "%");
			query.setParameter("transferFlag", PonConstants.PON_TRANSFER_NEW);

			if (!StringUtils.equals(KSPConstants.MKK_CODE, member))
				query.setParameter("member", member);

			if (StringUtils.equals(processType, "GR")) {
				query.setParameter("opCode", KSPConstants.ORDER_STATUE_CONFIRM);
			}
			else if (StringUtils.equals(processType, "ON")) {
				query.setParameter("opCode", KSPConstants.ORDER_STATUE_FIRST_ENTER);
				query.setParameter("opCode1", KSPConstants.ORDER_STATUE_FIRST_REFUSE);
			}

			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				bag.put("LIST", i, PonConstants.PON_ISSUER_MEMBER_CODE, row[0].toString());
				bag.put("LIST", i, PonConstants.PON_ISIN, row[1].toString());
				bag.put("LIST", i, PonConstants.PON_INVESTOR_ACCOUNT_NO, row[2].toString());
				bag.put("LIST", i, PonConstants.PON_ISSUER_ACCOUNT_NO, row[3].toString());
				bag.put("LIST", i, PonConstants.PON_ADDITIONAL_DEF_CODE, row[4].toString());
				bag.put("LIST", i, PonConstants.PON_OFFER_AMOUNT, row[5].toString());
				bag.put("LIST", i, PonConstants.PON_ARACI_KURUM_KODU, row[6].toString());
				bag.put("LIST", i, PonConstants.PON_STATE_CODE, row[7].toString());
				bag.put("LIST", i, PonConstants.PON_OFFER_REFERENCE_NUMBER, row[8].toString());
				bag.put("LIST", i, PonConstants.PON_ISSUER_MEMBER_CODE_DESC, row[10].toString());
				bag.put("LIST", i, PonConstants.PON_ISIN_DESC, row[11].toString());
				bag.put("LIST", i, PonConstants.PON_ARACI_KURUM_KODU_ACIKLAMA, row[12].toString());

				if (null != row[9])
					bag.put("LIST", i, PonConstants.PON_REFUSE_REASON, row[9].toString());
				else
					bag.put("LIST", i, PonConstants.PON_REFUSE_REASON, "");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return bag;
	}

	/**
	 * Ekran tarafından kabul,red,onay,iade işlevlerini karşılayan service AURORA Servis : MKK_HA15AU_PROCESS
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA15AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		int orderIndex = 1;
		String purpose = "";
		MksServiceEnum serviceName = null;

		try {
			String process = inBag.get("PROCESS").toString();
			if (StringUtils.equals(process, PonConstants.PON_AURORA_BUTTON_RED)) {
				purpose = PonConstants.PURPOSE_CANCEL_PON_DIST_ENTRY;
				serviceName = MksServiceEnum.SERVICE_HA15_CANCEL_PON_DIST_ENTRY;
			}
			else if (StringUtils.equals(process, PonConstants.PON_AURORA_BUTTON_IADE)) {
				purpose = PonConstants.PURPOSE_CANCEL_PON_DIST_ENTRY_CONFIRM;
				serviceName = MksServiceEnum.SERVICE_HA15_CANCEL_PON_DIST_ENTRY_CONFIRM;
			}
			else if (StringUtils.equals(process, PonConstants.PON_AURORA_BUTTON_KABUL)) {
				purpose = PonConstants.PURPOSE_NEW_PON_DIST_ENTRY;
				serviceName = MksServiceEnum.SERVICE_HA15_NEW_PON_DIST_ENTRY;
			}
			else if (StringUtils.equals(process, PonConstants.PON_AURORA_BUTTON_ONAY)) {
				purpose = PonConstants.PURPOSE_CONFIRM_PON_DIST_ENTRY;
				serviceName = MksServiceEnum.SERVICE_HA15_CONFIRM_PON_DIST_ENTRY;
			}

			int typeCount = inBag.getSize(PonConstants.PON_AURORA_TABLE);
			boolean selected = false;
			for (int i = 0; i < typeCount; i++) {
				if (inBag.get(PonConstants.PON_AURORA_TABLE, i, "Check").toString().equals("1")) {
					selected = true;
					break;
				}
				else
					continue;
			}
			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			SP spout = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, purpose);

			for (int i = 0; i < inBag.getSize(PonConstants.PON_AURORA_TABLE); i++) {
				if (inBag.get(PonConstants.PON_AURORA_TABLE, i, "Check").toString().equals("1")) {
					SP pon = new SP();
					try {
						String senderMember = inBag.get(PonConstants.PON_AURORA_TABLE, i, PonConstants.PON_ARACI_KURUM_KODU).toString();
						spout.put("SENDER_MEMBER", senderMember);
						String refuseReason = inBag.get(PonConstants.PON_AURORA_TABLE, i, PonConstants.PON_REFUSE_REASON).toString();
						if (StringUtils.equals(process, PonConstants.PON_AURORA_BUTTON_RED) && StringUtils.equals("", refuseReason))
							ExceptionHandler.throwCSException("Red nedeni dolu olmalıdır.");

						spout.put("REFUSE_REASON", refuseReason);
						spout.put("RECEIVER_MBR", inBag.get(PonConstants.PON_AURORA_TABLE, i, PonConstants.PON_ISSUER_MEMBER_CODE_DESC).toString());
						spout.put("RECEIVER_MBR_CODE", inBag.get(PonConstants.PON_AURORA_TABLE, i, PonConstants.PON_ISSUER_MEMBER_CODE).toString());
						spout.put("RECEIVER_ACC_NO", inBag.get(PonConstants.PON_AURORA_TABLE, i, PonConstants.PON_ISSUER_ACCOUNT_NO).toString());
						spout.put("ISIN", inBag.get(PonConstants.PON_AURORA_TABLE, i, PonConstants.PON_ISIN).toString());
						spout.put("ISIN_DESC", inBag.get(PonConstants.PON_AURORA_TABLE, i, PonConstants.PON_ISIN_DESC).toString());
						spout.put("ADD_DEF_CODE", inBag.get(PonConstants.PON_AURORA_TABLE, i, PonConstants.PON_ADDITIONAL_DEF_CODE).toString());
						spout.put("AMOUNT", inBag.get(PonConstants.PON_AURORA_TABLE, i, PonConstants.PON_OFFER_AMOUNT).toString());
						spout.put("SENDER_MBR_CODE", senderMember);
						spout.put("SENDER_MBR", inBag.get(PonConstants.PON_AURORA_TABLE, i, PonConstants.PON_ARACI_KURUM_KODU_ACIKLAMA).toString());
						spout.put("SENDER_ACC_NO", inBag.get(PonConstants.PON_AURORA_TABLE, i, PonConstants.PON_INVESTOR_ACCOUNT_NO).toString());
						pon.putAll(spout);
						pon.put(PonConstants.PON_ORDER_INDEX, orderIndex);
						pon.put(PonConstants.PON_OFFER_REFERENCE_NUMBER,
								inBag.get(PonConstants.PON_AURORA_TABLE, i, PonConstants.PON_OFFER_REFERENCE_NUMBER).toString());
						pon.setServiceName(serviceName);
						ServiceExecuter.executeInNewTx(pon);

						orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
						orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
						orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
						orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");
					}
					catch (KSPException e) {
						MkkLogger.log(MkkLevel.WARN, e);
						orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
						orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
						orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
						orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
					}
				}
			}

			createScreenMessage(outBag, PonUtil.getResultMessage(orderResult, spout.getAsString("MESSAGE_ID"), true));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}