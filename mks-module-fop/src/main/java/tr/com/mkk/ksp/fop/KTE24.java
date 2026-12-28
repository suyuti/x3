package tr.com.mkk.ksp.fop;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.ksp.fop.internal.FopUtil;
import tr.com.mkk.ksp.fop.orm.FopMatchedOrder;
import tr.com.mkk.ksp.fop.orm.FopNotifParam;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Fop)
public class KTE24 {

	/**
	 * serviceName : FOP_KTE24_MATCHING_FOP_CANCEL
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.FOP_KTE24_MATCHING_FOP_CANCEL)
	public SP matchingFopCancel(SP spIn) throws Exception {

		Session session = null;
		Instruction instruction = null;
		InstructionCode instCode = null;
		SecTransEntry secTrans = null;
		FopOrder fopOrdMatchFopOrder1 = null;
		FopOrder fopOrdMatchFopOrder2 = null;
		Query<?> query = null;
		SP spNotif = new SP();
		boolean isInstructionCodeFOPTRS = false;

		try {

			spIn.put("PURPOSE", FopConstants.FOP_PURPOSE_MT548_SETT_CANCEL);
			spIn.put("TYPE", KSPConstants.KIYMET_TRANSFER_ESLESTIRME);

			session = HibernateUtil.getSession();
			query = session.createQuery(
					"select fo from FopOrder fo where fo.intExtFlag =:flag and fo.fopType in (:unmatch,:match)and fo.latestExpiryDate = trunc(:today) ");
			query.setParameter("flag", KSPConstants.FOP_INTERNAL_FLAG);
			query.setParameter("match", KSPConstants.FOP_TYPE_MATCH);
			query.setParameter("unmatch", KSPConstants.FOP_TYPE_UNMATCH);
			query.setParameter("today", new MKKDateTime().getDateTime());
			List list = query.list();

			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			for (int i = 0; i < list.size(); i++) {

				spIn.put("ORDER_INDEX", i + 1);
				FopOrder fopOrd = (FopOrder) list.get(i);

				String notifMbrOid = "";
				if (StringUtils.equals(fopOrd.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_SELLER)) {
					notifMbrOid = fopOrd.getSdrMbrIdOid();
				}
				else {
					notifMbrOid = fopOrd.getRcvMbrIdOid();
				}

				FopNotifParam tempNotifParam = null;

				if (fopOrd.getFopType().equals(KSPConstants.FOP_TYPE_UNMATCH)
						&& MKKDateTimeUtil.isBeforeDate(MKKDateTimeUtil.addDays(new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(fopOrd.getLatestExpiryDate())), -1), new MKKDateTime(true))) {

					fopOrd.setFopType(KSPConstants.FOP_TYPE_CANCEL);
					fopOrd.setCancMsgIdOid(spIn.getAsString("MESSAGE_OID"));
					session.update(fopOrd);
					session.flush();

					spIn.put("FOP_ORDER_OID", fopOrd.getObjid());

					tempNotifParam = FopUtil.findFopNotifParam(notifMbrOid);
					if (tempNotifParam != null) {
						if ((tempNotifParam.getMt548().equals(KSPConstants.FOP_NOTIF_PARAM_YES)
								&& !StringUtils.equals(fopOrd.getSdrMbrIdOid(), fopOrd.getRcvMbrIdOid())) ||
								(StringUtils.equals(fopOrd.getSdrMbrIdOid(), fopOrd.getRcvMbrIdOid())
										&& tempNotifParam.getMt548insideOp().equals(KSPConstants.FOP_NOTIF_PARAM_YES))) {

							spNotif = FopUtil.makeFopOrderNotification(spIn);
							MkkLogger.log(MkkLevel.INFO, "KTE24_MATCHINGCANCEL_FOP_ORDER_OID: " + fopOrd.getObjid() + " CREATED_NOTIF_OID: "
									+ spNotif.getAsString("NOTIFICATION_OID"));
						}
					}
				}
				else if (fopOrd.getFopType().equals(KSPConstants.FOP_TYPE_MATCH)
						&& MKKDateTimeUtil.isBeforeDate(MKKDateTimeUtil.addDays(new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(fopOrd.getLatestExpiryDate())), -1), new MKKDateTime(true))) {

					FopMatchedOrder fopMOrd = FopUtil.getFopMatchedOrderWithFopOrderOid(fopOrd.getObjid());

					if (fopMOrd != null) {

						instruction = session.get(Instruction.class, fopMOrd.getInstructionOid());
						instCode = session.get(InstructionCode.class, instruction.getInstCodeOid());

						isInstructionCodeFOPTRS = KSPConstants.FOP_TRANSFER_TALIMATI.equals(instCode.getInstCode());

						if (isInstructionCodeFOPTRS && instruction.getRemainder().compareTo(new BigDecimal(0)) == 1
								&& instruction.getRemainder().compareTo(instruction.getAmount()) == 0) {
							instruction.setInstStatWithLog(spIn.getAsString("MESSAGE_OID"), KSPConstants.TUMU_IPTAL);
							instruction.setRelatedMessageIdOid(spIn.getAsString("MESSAGE_OID"));
							fopMOrd.setOpType(KSPConstants.FOP_OPTYPE_PASIF);
							fopMOrd.setReasonCode(KSPConstants.FOP_MATCH_REASON_GECERLI_ZAMAN_BITTI);

							secTrans = FopUtil.getSecTransEntryWithFopOrderOid(fopMOrd.getFopOrderOid());
							secTrans.setOpStat(KSPConstants.ORDER_STATUE_CANCEL);
							secTrans.setAcceptMsgIdOid(spIn.getAsString("MESSAGE_OID"));

							fopOrdMatchFopOrder1 = session.get(FopOrder.class, fopMOrd.getFopOrderOid());
							fopOrdMatchFopOrder1.setFopType(KSPConstants.FOP_TYPE_CANCEL);
							fopOrdMatchFopOrder1.setCancMsgIdOid(spIn.getAsString("MESSAGE_OID"));
							fopOrdMatchFopOrder2 = session.get(FopOrder.class, fopMOrd.getFopMatchedOrderOid());
							fopOrdMatchFopOrder2.setFopType(KSPConstants.FOP_TYPE_CANCEL);
							fopOrdMatchFopOrder2.setCancMsgIdOid(spIn.getAsString("MESSAGE_OID"));

							if (StringUtils.equals(fopOrdMatchFopOrder1.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_SELLER)) {
								notifMbrOid = fopOrdMatchFopOrder1.getSdrMbrIdOid();
							}
							else {
								notifMbrOid = fopOrdMatchFopOrder1.getRcvMbrIdOid();
							}

							tempNotifParam = FopUtil.findFopNotifParam(notifMbrOid);
							if (tempNotifParam != null) {
								if ((tempNotifParam.getMt548().equals(KSPConstants.FOP_NOTIF_PARAM_YES)
										&& !StringUtils.equals(fopOrdMatchFopOrder1.getSdrMbrIdOid(), fopOrdMatchFopOrder1.getRcvMbrIdOid())) ||
										(StringUtils.equals(fopOrdMatchFopOrder1.getSdrMbrIdOid(), fopOrdMatchFopOrder1.getRcvMbrIdOid())
												&& tempNotifParam.getMt548insideOp().equals(KSPConstants.FOP_NOTIF_PARAM_YES))) {

									spIn.put("FOP_ORDER_OID", fopOrdMatchFopOrder1.getObjid());
									spNotif = FopUtil.makeFopOrderNotification(spIn);
									MkkLogger.log(MkkLevel.INFO, "KTE24_MATCHINGCANCEL_FOP_ORDER_OID: " + fopOrd.getObjid() + " CREATED_NOTIF_OID: "
											+ spNotif.getAsString("NOTIFICATION_OID"));
								}
							}

							if (StringUtils.equals(fopOrdMatchFopOrder2.getFopMsgType(), KSPConstants.FOP_MSG_TYPE_SELLER)) {
								notifMbrOid = fopOrdMatchFopOrder2.getSdrMbrIdOid();
							}
							else {
								notifMbrOid = fopOrdMatchFopOrder2.getRcvMbrIdOid();
							}

							tempNotifParam = FopUtil.findFopNotifParam(notifMbrOid);

							if (tempNotifParam != null) {
								if ((tempNotifParam.getMt548().equals(KSPConstants.FOP_NOTIF_PARAM_YES)
										&& !StringUtils.equals(fopOrdMatchFopOrder2.getSdrMbrIdOid(), fopOrdMatchFopOrder2.getRcvMbrIdOid())) ||
										(StringUtils.equals(fopOrdMatchFopOrder2.getSdrMbrIdOid(), fopOrdMatchFopOrder2.getRcvMbrIdOid())
												&& tempNotifParam.getMt548insideOp().equals(KSPConstants.FOP_NOTIF_PARAM_YES))) {
									spIn.put("FOP_ORDER_OID", fopOrdMatchFopOrder2.getObjid());
									spNotif = FopUtil.makeFopOrderNotification(spIn);
									MkkLogger.log(MkkLevel.INFO, "KTE24_MATCHINGCANCEL_FOP_ORDER_OID: " + fopOrd.getObjid() + " CREATED_NOTIF_OID: "
											+ spNotif.getAsString("NOTIFICATION_OID"));
								}
							}
							FopUtil.insertLog(spIn.getAsString("MESSAGE_OID"), fopOrdMatchFopOrder1, KSPConstants.FOP_OPSTAT_IPTAL_ONAY);
							FopUtil.insertLog(spIn.getAsString("MESSAGE_OID"), fopOrdMatchFopOrder2, KSPConstants.FOP_OPSTAT_IPTAL_ONAY);

							session.update(instruction);
							session.update(fopMOrd);
							session.update(secTrans);
							session.update(fopOrdMatchFopOrder1);
							session.update(fopOrdMatchFopOrder2);

						}
						else if (isInstructionCodeFOPTRS && instruction.getRemainder().compareTo(new BigDecimal(0)) == 1) {
							instruction.setInstStatWithLog(spIn.getAsString("MESSAGE_OID"), KSPConstants.KALAN_IPTAL);
							instruction.setRelatedMessageIdOid(spIn.getAsString("MESSAGE_OID"));
							fopMOrd.setOpType(KSPConstants.FOP_OPTYPE_PASIF);
							fopMOrd.setReasonCode(KSPConstants.FOP_MATCH_REASON_GECERLI_ZAMAN_BITTI);

							secTrans = FopUtil.getSecTransEntryWithFopOrderOid(fopMOrd.getFopOrderOid());
							secTrans.setOpStat(KSPConstants.ORDER_STATUE_CANCEL);
							secTrans.setAcceptMsgIdOid(spIn.getAsString("MESSAGE_OID"));

							fopOrdMatchFopOrder1 = session.get(FopOrder.class, fopMOrd.getFopOrderOid());
							fopOrdMatchFopOrder1.setFopType(KSPConstants.FOP_TYPE_CANCEL);
							fopOrdMatchFopOrder1.setCancMsgIdOid(spIn.getAsString("MESSAGE_OID"));
							fopOrdMatchFopOrder2 = session.get(FopOrder.class, fopMOrd.getFopMatchedOrderOid());
							fopOrdMatchFopOrder2.setFopType(KSPConstants.FOP_TYPE_CANCEL);
							fopOrdMatchFopOrder2.setCancMsgIdOid(spIn.getAsString("MESSAGE_OID"));

							FopUtil.insertLog(spIn.getAsString("MESSAGE_OID"), fopOrdMatchFopOrder2, KSPConstants.FOP_OPSTAT_IPTAL_ONAY);

							session.update(instruction);
							session.update(fopMOrd);
							session.update(secTrans);
							session.update(fopOrdMatchFopOrder1);
							session.update(fopOrdMatchFopOrder2);
						}
					}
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
}