package tr.com.mkk.ksp.fop;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MessageChannel;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.MessageChannelModel;
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.ksp.fop.internal.FopUtil;
import tr.com.mkk.ksp.fop.orm.FopExtAcc;
import tr.com.mkk.ksp.fop.orm.FopExtAccBalance;
import tr.com.mkk.ksp.fop.orm.FopMatchedOrder;
import tr.com.mkk.ksp.fop.orm.FopNotifParam;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.fop.orm.FopOrderEntry;
import tr.com.mkk.ksp.transfer.orm.MsgOrderTaxInfos;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Fop)
public class KTE12 implements KSPConstants {

	/**
	 * FOP_APPROVE_TRANS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.FOP_APPROVE_TRANS)
	public SP processApproveFopOrder(SP spin) throws KSPException {
		SP spOut = new SP();
		
		String msgIdOid         = "";
		BigDecimal orderIndex   = spin.get("ORDER_INDEX").toBigDecimal();
		String gonderimAlim     = spin.get("GONDERIM_ALIM").toString();
		String intExtFlag       = spin.get("INTEXT_FLAG").toString();
		boolean flagExternal    = intExtFlag.equals(FOP_EXTERNAL_FLAG);
		boolean islemTipiSeller = gonderimAlim.equals(FOP_MSG_TYPE_SELLER);
		boolean islemTipiBuyer  = gonderimAlim.equals(FOP_MSG_TYPE_BUYER);
		String alanUye          = spin.getAsStringNotFound("ALAN_UYE");
		String gonderenUye      = spin.getAsStringNotFound("GONDEREN_UYE");

		try {
			Session session = HibernateUtil.getSession();
			msgIdOid = spin.getAsString("MESSAGE_OID");
			try {
				String foeObjid   = spin.getAsString("OBJID");
				FopOrderEntry foe = session.get(FopOrderEntry.class, foeObjid);
				String islemTipi  = spin.getAsString("ISLEM_TIPI");
				String msgChannel = spin.getAsString("FOP_MSG_CHANNEL");
				/**
				 * Yetki Kontrolü yapılır.
				 */
				SP privilage = new SP();

				privilage.put("USER_CODE",   spin.getAsString(FopConstants.MESSAGE_SENDER_USER));
				privilage.put("MSG_TYPE",    spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
				privilage.put("MSG_PURPOSE", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
				privilage.put("MBR_ID",      spin.getAsString(FopConstants.KT_SECURITY_SENDER_MEMBER));

				FopUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

				String msgSenderMbrOid = null;
				
				SP msgSenderMbrSP = FopUtil.call_ACCOUNT_GET_MEMBER(spin.getAsString("SENDER_MEMBER"), "");
				
				if (msgSenderMbrSP.existsKey("MBR_OID"))
					msgSenderMbrOid = msgSenderMbrSP.getAsString("MBR_OID");

				FopNotifParam fnp    = FopUtil.getFopNotifParamForMember(msgSenderMbrOid);
				Message msg          = session.get(Message.class, foe.getMsgIdOid());
				String entryUsercode = FopUtil.getDefinedUserCode(msg.getSdrUsercodeOid());
				
				if (StringUtils.equals(entryUsercode, spin.getAsString(FopConstants.MESSAGE_SENDER_USER)) && fnp.getUserAuthFlag().equals(AUTOM_CONFIRM_NO))
					throw new KSPException(ErrorConstants.KTE28_errorCode, "");

				/*
				 * if (flagExternal && spin.existsAndNotEmpty("FOP_95P") && FopUtil.getFopExtAccForExtMbrBic(spin.getAsString("FOP_95P")) == null) { throw new
				 * KSPException(ErrorConstants.KTE57_errorCode, "95P alanında girilen değer FopExtAcc tablosunda tanımlı olmalıdır."); }
				 */

				if (StringUtils.equals(islemTipi, FopConstants.OP_STAT_GR) || StringUtils.equals(islemTipi, FopConstants.OP_STAT_DG)) {

					KTE10.doFopCommonCheck(spin);
					FopOrder fo = null;

					if (StringUtils.equals(islemTipi, FopConstants.OP_STAT_GR)) {
						if (!StringUtils.equals(FopConstants.OP_STAT_GR, foe.getOpStat()))
							throw new KSPException(ErrorConstants.KTE14_errorCode, "Giriş durumunda kayıt olmalıdır.");

						if (FopUtil.isRefUsed(foe.getFopMsgRef()))
							throw new KSPException(ErrorConstants.KTE03_errorCode, "İşlem referansı daha önce kullanılmamış olmalıdır.");

						if (flagExternal && islemTipiSeller && FopUtil.chechkBalance(foe)) 
							throw new KSPException(ErrorConstants.KTE54_errorCode, "Dış işlemler işlem tipi Gönderim ise, bakiye yeterli olmalıdır.");

						foe.setAcceptMsgIdOid(msgIdOid);

						if (StringUtils.equals(msgChannel, FOP_MSG_CHANNEL_SCREEN)) {
							fo = insertOrUpdateFopOrder(foe, msgIdOid, null, spin, false);
							foe.setFopOrder(fo);
							foe.setOpStat(FopConstants.OP_STAT_ON);
						}

						FopUtil.insertLog(msgIdOid, fo, FopConstants.OP_STAT_ON);
						
						session.update(foe);
						session.flush();

						if (flagExternal) {
							if (islemTipiBuyer) {
								SP spMT540NewmExtNotif = new SP();
								spMT540NewmExtNotif.putAll(spin);
								spMT540NewmExtNotif.put("PURPOSE",             FopConstants.FOP_PURPOSE_MT540NEWM_EXT);
								spMT540NewmExtNotif.put("TYPE",                KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
								spMT540NewmExtNotif.put("FOP_ORDER_OID",       foe.getFopOrder().getObjid());
								spMT540NewmExtNotif.put("FOP_MT540_MEMBER_ID", FopUtil.getMbrBicCode(msgSenderMbrOid, BIC_CODE_CENTER));
								
								if (spMT540NewmExtNotif.existsKey("MSG_FUNCTION_OID"))
									spMT540NewmExtNotif.remove("MSG_FUNCTION_OID");

								FopUtil.makeFopOrderNotificationExternal(spMT540NewmExtNotif);

								fo.setFopType(KSPConstants.FOP_TYPE_WAITING);
								
								session.update(fo);
								session.flush();
							}
							else if (islemTipiSeller) {
								SP spMT542NewmExtNotif = new SP();
								spMT542NewmExtNotif.putAll(spin);
								spMT542NewmExtNotif.put("PURPOSE",             FopConstants.FOP_PURPOSE_MT542NEWM_EXT);
								spMT542NewmExtNotif.put("TYPE",                KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
								spMT542NewmExtNotif.put("FOP_ORDER_OID",       foe.getFopOrder().getObjid());
								spMT542NewmExtNotif.put("FOP_MT542_MEMBER_ID", FopUtil.getMbrBicCode(msgSenderMbrOid, BIC_CODE_CENTER));
								
								if (spMT542NewmExtNotif.existsKey("MSG_FUNCTION_OID"))
									spMT542NewmExtNotif.remove("MSG_FUNCTION_OID");

								FopUtil.makeFopOrderNotificationExternal(spMT542NewmExtNotif);

								FopUtil.createInstruction(fo);
								fo.setFopType(KSPConstants.FOP_TYPE_WAITING);
								
								session.update(fo);
								session.flush();
							}
						}
					}

					if (StringUtils.equals(islemTipi, FopConstants.OP_STAT_DG)) { //DG durumunda kayıt olmalıdır.
						foe.setAcceptMsgIdOid(msgIdOid);
						
						if (StringUtils.equals(msgChannel, FOP_MSG_CHANNEL_SCREEN)) {
							foe.setOpStat(FopConstants.OP_STAT_DO);
							fo = insertOrUpdateFopOrder(foe, msgIdOid, foe.getFopOrder().getObjid(), spin, false);
						}
						
						FopUtil.insertLog(msgIdOid, fo, FopConstants.OP_STAT_DO);
						
						session.update(foe);
						session.flush();

						if (StringUtils.equals(FopConstants.OP_STAT_DG, foe.getOpStat()))
							throw new KSPException(ErrorConstants.KTE15_errorCode, "DG durumunda kayıt olmalıdır.");

						SP instSP = FopUtil.getExecutedAmountOfInst(foe.getFopOrder().getObjid());
						
						if (instSP.existsAndNotEmpty("EXECUTED") && !instSP.getAsString("EXECUTED").equals("NONE"))
							throw new KSPException(ErrorConstants.KTE06_errorCode, "Güncellenmek istenen talimat gerçekleşmemiş olmalıdır");

						if (foe.getFopOrder().getFopType().equals(FOP_TYPE_MATCH)) {
							if ((StringUtils.isNotBlank(foe.getMemberPriority()) && StringUtils.isBlank(foe.getFopOrder().getMemberPriority())) ||
									(StringUtils.isBlank(foe.getMemberPriority()) && StringUtils.isNotBlank(foe.getFopOrder().getMemberPriority())))
								throw new KSPException(ErrorConstants.KTE07_errorCode, "");
							
							else if (StringUtils.isNotBlank(foe.getMemberPriority()) && StringUtils.isNotBlank(foe.getFopOrder().getMemberPriority())) {
								if (!foe.getMemberPriority().equals(foe.getFopOrder().getMemberPriority()))
									throw new KSPException(ErrorConstants.KTE07_errorCode, "");
							}
						}

						if (!(foe.getFopOrder().getFopType().equals(FOP_TYPE_MATCH) || foe.getFopOrder().getFopType().equals(FOP_TYPE_UNMATCH)))
							throw new KSPException(ErrorConstants.KTE08_errorCode, "");

						if (!foe.getSdrMbrIdOid().equals(foe.getFopOrder().getSdrMbrIdOid())
						       || (null != foe.getSdrInvAccOid() ? !foe.getSdrInvAccOid().equals(foe.getFopOrder().getSdrInvAccOid()) : false)
						       || !foe.getRcvMbrIdOid().equals(foe.getFopOrder().getRcvMbrIdOid())
						       || !foe.getRcvInvAccOid().equals(foe.getFopOrder().getRcvInvAccOid())
						       || !foe.getIsinMicOid().equals(foe.getFopOrder().getIsinMicOid())
						       || !foe.getAddDefCodeOid().equals(foe.getFopOrder().getAddDefCodeOid())
						       || foe.getTransferAmount().compareTo(foe.getFopOrder().getTransferAmount()) != 0
						       || !MKKDateTimeUtil.isEqualsDate(new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(foe.getValorDate())), new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(foe.getFopOrder().getValorDate()))))
							throw new KSPException(ErrorConstants.KTE15_errorCode, "");

						if (fo.getFopType().equals(FOP_TYPE_MATCH) && !foe.getPieceTransfer().equals(foe.getFopOrder().getPieceTransfer()))
							throw new KSPException(ErrorConstants.KTE16_errorCode, "");

						if (StringUtils.equals(msgChannel, FOP_MSG_CHANNEL_SCREEN)) {
							foe.setOpStat(FopConstants.OP_STAT_DO);
							
							session.update(foe);
							session.flush();
						}

						fo = insertOrUpdateFopOrder(foe, msgIdOid, foe.getFopOrder().getObjid(), spin, false);
						FopUtil.insertLog(msgIdOid, fo, FopConstants.OP_STAT_DO);

						if (StringUtils.equals(foe.getFopOrder().getFopType(), FOP_TYPE_MATCH)) {
							if (foe.getFopMsgType().equals(FOP_MSG_TYPE_SELLER)) {
								SecTransEntry ste = FopUtil.getSecTransEntry(fo.getObjid());
								ste.setAcceptMsgIdOid(msgIdOid);
								ste.setSdrRef(null != foe.getSdrInvRef() ? foe.getSdrInvRef() : null);
								ste.setMbrPriority(new BigDecimal(foe.getMemberPriority()));
								ste.setParcaliTrans(foe.getPieceTransfer());
								ste.setTransReason(foe.getTransferReason());
								
								session.update(ste);

								MsgOrderTaxInfos moti = FopUtil.getMsgOrderTaxInfos(((Message) session.get(Message.class, ste.getMsgIdOid())).getMessageId(), ste.getMsgSeqNo().intValue());
								moti.setPurchasingCost(foe.getPurchasingCost());
								moti.setPurchasingDate(foe.getPurchasingDate() != null ? foe.getPurchasingDate().toString() : "");
								moti.setSenderInvsTaxNo(foe.getSdrInvTaxNo());
								moti.setTaxRate(foe.getTaxRate());
								
								session.update(moti);
							}
						}
					}
				}
				else if (StringUtils.equals(islemTipi, FopConstants.OP_STAT_IG)) {

					FopOrder fo = foe.getFopOrder();

					String gonderenHesap = spin.getAsString("GONDEREN_HESAP");
					String alanHesap     = spin.getAsString("ALAN_HESAP");

					if (!StringUtils.equals(FopConstants.OP_STAT_IG, foe.getOpStat()))
						throw new KSPException(ErrorConstants.KTE10_errorCode, "iptal Giriş durumunda kayıt olmalıdır.");

					if (!flagExternal || (flagExternal && islemTipiSeller)) { // Gönderen üye ve hesap geçerlilik kontrolü yapılır.

						SP senderMemberValidSP = new SP();
						senderMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
						senderMemberValidSP.put("MEMBER_ID", gonderenUye);
						senderMemberValidSP.put("USER_TYPE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
						senderMemberValidSP.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
						senderMemberValidSP.put("MSG_FUNCTION", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
						senderMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);

						SP senderMemberValidSPout = ServiceExecuter.execute(senderMemberValidSP);
						senderMemberValidSP.putAll(senderMemberValidSPout);

						//Gönderen Hesap Geçerlilik Kontrolü yapılır.
						if (StringUtils.isNotBlank(gonderenHesap) && (flagExternal && islemTipiSeller)) {
							SP senderAccountSP = new SP();
							senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
							senderAccountSP.put("MEMBER_ID", gonderenUye);
							senderAccountSP.put("ACC_NO", gonderenHesap);
							senderAccountSP.put("USER_TYPE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
							senderAccountSP.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
							senderAccountSP.put("MSG_FUNCTION", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
							senderAccountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
							
							SP senderAccountSPout = ServiceExecuter.execute(senderAccountSP);
							senderAccountSP.putAll(senderAccountSPout);
						}
					}

					if (!flagExternal || (flagExternal && islemTipiBuyer)) { // Alan üye ve hesap geçerlilik kontrolü yapılır.
						SP receiverMemberValidSP = new SP();
						receiverMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
						receiverMemberValidSP.put("MEMBER_ID", alanUye);
						receiverMemberValidSP.put("USER_TYPE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
						receiverMemberValidSP.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
						receiverMemberValidSP.put("MSG_FUNCTION", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
						receiverMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
						
						SP receiverMemberValidSPout = ServiceExecuter.execute(receiverMemberValidSP);
						receiverMemberValidSP.putAll(receiverMemberValidSPout);

						// Alan Hesap Geçerlilik Kontrolü yapılır.
						if (flagExternal && islemTipiBuyer) {
							SP receiverAccountSP = new SP();
							receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
							receiverAccountSP.put("MEMBER_ID", alanUye);
							receiverAccountSP.put("ACC_NO", alanHesap);
							receiverAccountSP.put("USER_TYPE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
							receiverAccountSP.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
							receiverAccountSP.put("MSG_FUNCTION", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
							receiverAccountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
							
							SP receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
							receiverAccountSP.putAll(receiverAccountSPout);
						}
					}

					SP instSP = FopUtil.getExecutedAmountOfInst(fo.getObjid());
					
					if (instSP.existsAndNotEmpty("EXECUTED")) {
						if (instSP.getAsString("EXECUTED").equals("ALL"))
							throw new KSPException(ErrorConstants.KTE23_errorCode, "İptal edilmek istenen talimatın tamamı gerçekleşmemiş olmalıdır.");
					}

					if (StringUtils.equals(msgChannel, FOP_MSG_CHANNEL_SCREEN))
						foe.setOpStat(FopConstants.OP_STAT_IO);
					
					foe.setAcceptMsgIdOid(msgIdOid);
					
					session.update(foe);

					SP fopExtNotif = new SP();
					if (StringUtils.equals(fo.getFopType(), FOP_TYPE_UNMATCH)) {

						if (fnp != null
								&& ((fnp.getMt548().equals(FOP_NOTIF_PARAM_YES) && !StringUtils.equals(foe.getSdrMbrIdOid(), foe.getRcvMbrIdOid()))
										|| (fnp.getMt548insideOp().equals(FOP_NOTIF_PARAM_YES)
										&& StringUtils.equals(foe.getSdrMbrIdOid(), foe.getRcvMbrIdOid())))
								&& !flagExternal) {

							SP spMT548Notif = new SP();
							spMT548Notif.putAll(spin);
							spMT548Notif.put("PURPOSE",             FopConstants.FOP_PURPOSE_MT548_CANCEL);
							spMT548Notif.put("TYPE",                KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
							spMT548Notif.put("FOP_ORDER_OID",       foe.getFopOrder().getObjid());
							spMT548Notif.put("FOP_MT548_MEMBER_ID", FopUtil.getMbrBicCode(msgSenderMbrOid, BIC_CODE_CENTER));
							
							if (spMT548Notif.existsKey("MSG_FUNCTION_OID"))
								spMT548Notif.remove("MSG_FUNCTION_OID");
							
							FopUtil.makeFopOrderNotification(spMT548Notif);
						}
						else if (flagExternal && islemTipiBuyer) {
							SP spMT540CancExtNotif = new SP();
							spMT540CancExtNotif.putAll(spin);
							spMT540CancExtNotif.put("PURPOSE",             FopConstants.FOP_PURPOSE_MT540CANC_EXT);
							spMT540CancExtNotif.put("TYPE",                KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
							spMT540CancExtNotif.put("FOP_ORDER_OID",       foe.getFopOrder().getObjid());
							spMT540CancExtNotif.put("FOP_MT540_MEMBER_ID", FopUtil.getMbrBicCode(msgSenderMbrOid, BIC_CODE_CENTER));
							
							if (spMT540CancExtNotif.existsKey("MSG_FUNCTION_OID"))
								spMT540CancExtNotif.remove("MSG_FUNCTION_OID");
							
							fopExtNotif = FopUtil.makeFopOrderNotificationExternal(spMT540CancExtNotif);
							fo.setRelFopMsgRef(fopExtNotif.getAsString("MKK_SEND_REF"));
							fo.setFopType(FOP_TYPE_SUSPEND);

							SP spAprCancelNotif = new SP();
							spAprCancelNotif.putAll(spin);
							spAprCancelNotif.put("FOP_ORDER_OID", fo.getObjid());
							spAprCancelNotif.put("PURPOSE",       FopConstants.FOP_PURPOSE_APPROVE_EXT_CANCEL);
							spAprCancelNotif.put("TYPE",          KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
							
							if (spAprCancelNotif.existsKey("MSG_FUNCTION_OID"))
								spAprCancelNotif.remove("MSG_FUNCTION_OID");
							
							FopUtil.makeFopOrderNotificationExternal(spAprCancelNotif);

						}
						else if (flagExternal && islemTipiSeller) {
							SP spMT542CancExtNotif = new SP();
							spMT542CancExtNotif.putAll(spin);
							spMT542CancExtNotif.put("PURPOSE",             FopConstants.FOP_PURPOSE_MT542CANC_EXT);
							spMT542CancExtNotif.put("TYPE",                KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
							spMT542CancExtNotif.put("FOP_ORDER_OID",       foe.getFopOrder().getObjid());
							spMT542CancExtNotif.put("FOP_MT542_MEMBER_ID", FopUtil.getMbrBicCode(msgSenderMbrOid, BIC_CODE_CENTER));
							
							if (spMT542CancExtNotif.existsKey("MSG_FUNCTION_OID"))
								spMT542CancExtNotif.remove("MSG_FUNCTION_OID");
							
							fopExtNotif = FopUtil.makeFopOrderNotificationExternal(spMT542CancExtNotif);
							fo.setRelFopMsgRef(fopExtNotif.getAsString("MKK_SEND_REF"));
							fo.setFopType(FOP_TYPE_SUSPEND);

							SP spAprCancelNotif = new SP();
							spAprCancelNotif.putAll(spin);
							spAprCancelNotif.put("FOP_ORDER_OID", fo.getObjid());
							spAprCancelNotif.put("PURPOSE",       FopConstants.FOP_PURPOSE_APPROVE_EXT_CANCEL);
							spAprCancelNotif.put("TYPE",          KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
							
							if (spAprCancelNotif.existsKey("MSG_FUNCTION_OID"))
								spAprCancelNotif.remove("MSG_FUNCTION_OID");
							
							FopUtil.makeFopOrderNotificationExternal(spAprCancelNotif);
						}
					}
					else if (StringUtils.equals(fo.getFopType(), FOP_TYPE_MATCH)) {

						if (!flagExternal) {
							FopMatchedOrder fmo = FopUtil.getFopMatchedOrder(fo.getObjid());
							SecTransEntry ste   = session.get(SecTransEntry.class, fmo.getSecTransOid());
							FopOrder otherFo    = null;
							
							if (fmo.getFopOrderOid().equals(fo.getObjid()))
								otherFo = session.get(FopOrder.class, fmo.getFopMatchedOrderOid());
							else
								otherFo = session.get(FopOrder.class, fmo.getFopOrderOid());
							
							fmo.setOpType(FOP_OPTYPE_PASIF);

							if (instSP.getAsString("EXECUTED").equals("PARTIAL")) {
								FopUtil.cancelInstruction(fmo.getInstructionOid(), msgIdOid, KSPConstants.KALAN_IPTAL);
								fmo.setReasonCode(KSPConstants.KALAN_IPTAL);
								fmo.setUpdateDate(new MKKDateTime().getDateTime());
								
								otherFo.setFopType(FOP_TYPE_CANCEL);
								
								FopUtil.insertLog(msgIdOid, otherFo, FopConstants.OP_STAT_IP);
								ste.setOpStat(FOP_STE_PARTIAL_CANCEL);
								ste.setAcceptMsgIdOid(msgIdOid);

							}
							else if (instSP.getAsString("EXECUTED").equals("NONE")) {
								if (fnp != null) {
									if (fnp.getMt548().equals(FOP_NOTIF_PARAM_YES)) {
										SP spMT548CancelNotif = new SP();
										spMT548CancelNotif.putAll(spin);
										spMT548CancelNotif.put("FOP_ORDER_OID",       fo.getObjid());
										spMT548CancelNotif.put("FOP_MT548_MEMBER_ID", FopUtil.getMbrBicCode(msgSenderMbrOid, BIC_CODE_CENTER));
										spMT548CancelNotif.put("PURPOSE",             FopConstants.FOP_PURPOSE_MT548_CANCEL);
										spMT548CancelNotif.put("TYPE",                KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
										
										if (spMT548CancelNotif.existsKey("MSG_FUNCTION_OID"))
											spMT548CancelNotif.remove("MSG_FUNCTION_OID");
										
										FopUtil.makeFopOrderNotification(spMT548CancelNotif);
									}
								}
								String toBeNotifiedMbrOid = null;
								
								if (msgSenderMbrOid.equals(foe.getSdrMbrIdOid()))
									toBeNotifiedMbrOid = foe.getRcvMbrIdOid();
								else
									toBeNotifiedMbrOid = foe.getSdrMbrIdOid();
								
								FopNotifParam fnpOther = FopUtil.getFopNotifParamForMember(toBeNotifiedMbrOid);
								
								if (fnpOther != null) {
									if ((fnpOther.getMt548().equals(FOP_NOTIF_PARAM_YES)
											&& !StringUtils.equals(fo.getSdrMbrIdOid(), fo.getRcvMbrIdOid()))
											|| (StringUtils.equals(fo.getSdrMbrIdOid(), fo.getRcvMbrIdOid()) && fnpOther.getMt548insideOp().equals(FOP_NOTIF_PARAM_YES))) {
										SP spMT548UnmatchNotif = new SP();
										spMT548UnmatchNotif.putAll(spin);
										spMT548UnmatchNotif.put("FOP_ORDER_OID",            otherFo.getObjid());
										spMT548UnmatchNotif.put("FOP_MT548_MEMBER_ID",      FopUtil.getMbrBicCode(toBeNotifiedMbrOid, BIC_CODE_CENTER));
										spMT548UnmatchNotif.put("MSG_REF",                  otherFo.getFopMsgRef());
										spMT548UnmatchNotif.put("RELATED_MSG_REF",          fo.getFopMsgRef());
										spMT548UnmatchNotif.put("PURPOSE",                  FopConstants.FOP_PURPOSE_MT548_UNMATCH);
										spMT548UnmatchNotif.put("FOP_TYPE_FOR_REASON_CODE", FOP_TYPE_MATCH);
										
										if (spMT548UnmatchNotif.existsKey("MSG_FUNCTION_OID"))
											spMT548UnmatchNotif.remove("MSG_FUNCTION_OID");
										
										FopUtil.makeFopOrderNotification(spMT548UnmatchNotif);
										otherFo.setUnmatchedNotif(FOP_MATCHED_NOTIF_01);
									}
									else
										otherFo.setUnmatchedNotif(FOP_MATCHED_NOTIF_02);
								}
								else
									otherFo.setUnmatchedNotif(FOP_MATCHED_NOTIF_02);
								
								FopUtil.cancelInstruction(fmo.getInstructionOid(), msgIdOid, KSPConstants.TUMU_IPTAL);
								fmo.setReasonCode(KSPConstants.IPTAL);
								fmo.setUpdateDate(new MKKDateTime().getDateTime());
								
								otherFo.setFopType(FOP_TYPE_UNMATCH);
								
								FopUtil.insertLog(msgIdOid, otherFo, FopConstants.OP_STAT_IP);
								ste.setOpStat(FOP_STE_CANCEL);
								ste.setAcceptMsgIdOid(msgIdOid);
							}
							
							session.update(ste);
							session.update(fmo);
							session.update(otherFo);
							session.flush();
						}
						else if (flagExternal && islemTipiBuyer) {
							SP spMT540CancExtNotif = new SP();
							spMT540CancExtNotif.putAll(spin);
							spMT540CancExtNotif.put("PURPOSE",             FopConstants.FOP_PURPOSE_MT540CANC_EXT);
							spMT540CancExtNotif.put("TYPE",                KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
							spMT540CancExtNotif.put("FOP_ORDER_OID",       foe.getFopOrder().getObjid());
							spMT540CancExtNotif.put("FOP_MT540_MEMBER_ID", FopUtil.getMbrBicCode(msgSenderMbrOid, BIC_CODE_CENTER));
							
							if (spMT540CancExtNotif.existsKey("MSG_FUNCTION_OID"))
								spMT540CancExtNotif.remove("MSG_FUNCTION_OID");
							
							fopExtNotif = FopUtil.makeFopOrderNotificationExternal(spMT540CancExtNotif);
							
							fo.setRelFopMsgRef(fopExtNotif.getAsString("MKK_SEND_REF"));
							fo.setFopType(FOP_TYPE_SUSPEND);

							SP spAprCancelNotif = new SP();
							spAprCancelNotif.putAll(spin);
							spAprCancelNotif.put("FOP_ORDER_OID", fo.getObjid());
							spAprCancelNotif.put("PURPOSE",       FopConstants.FOP_PURPOSE_APPROVE_EXT_CANCEL);
							spAprCancelNotif.put("TYPE",          KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
							
							if (spAprCancelNotif.existsKey("MSG_FUNCTION_OID"))
								spAprCancelNotif.remove("MSG_FUNCTION_OID");
							
							FopUtil.makeFopOrderNotificationExternal(spAprCancelNotif);
						}
						else if (flagExternal && islemTipiSeller) {
							SP spMT542CancExtNotif = new SP();
							spMT542CancExtNotif.putAll(spin);
							spMT542CancExtNotif.put("PURPOSE",             FopConstants.FOP_PURPOSE_MT542CANC_EXT);
							spMT542CancExtNotif.put("TYPE",                KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
							spMT542CancExtNotif.put("FOP_ORDER_OID",       foe.getFopOrder().getObjid());
							spMT542CancExtNotif.put("FOP_MT542_MEMBER_ID", FopUtil.getMbrBicCode(msgSenderMbrOid, BIC_CODE_CENTER));
							
							if (spMT542CancExtNotif.existsKey("MSG_FUNCTION_OID"))
								spMT542CancExtNotif.remove("MSG_FUNCTION_OID");
							
							fopExtNotif = FopUtil.makeFopOrderNotificationExternal(spMT542CancExtNotif);
							
							fo.setRelFopMsgRef(fopExtNotif.getAsString("MKK_SEND_REF"));
							fo.setFopType(FOP_TYPE_SUSPEND);

							SP spAprCancelNotif = new SP();
							spAprCancelNotif.putAll(spin);
							spAprCancelNotif.put("FOP_ORDER_OID", fo.getObjid());
							spAprCancelNotif.put("PURPOSE",       FopConstants.FOP_PURPOSE_APPROVE_EXT_CANCEL);
							spAprCancelNotif.put("TYPE",          KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
							
							if (spAprCancelNotif.existsKey("MSG_FUNCTION_OID"))
								spAprCancelNotif.remove("MSG_FUNCTION_OID");
							
							FopUtil.makeFopOrderNotificationExternal(spAprCancelNotif);
						}
					}
					if (!flagExternal) 
						fo.setFopType(FOP_TYPE_CANCEL);
					
					fo.setCancMsgIdOid(msgIdOid);
					
					FopUtil.insertLog(msgIdOid, fo, FopConstants.OP_STAT_IP);
					
					session.update(fo);
				}
				
				session.flush();

				FopUtil.call_NOTIFICATION(spin, orderIndex.toString(), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
			catch (KSPException e) {
				if (spin.existsKey(FopConstants.KT_MSG_CHANNEL)) {
					int channelType = 0;
					
					try {
						if (!spin.getAsString(FopConstants.KT_MSG_CHANNEL).equals(FopConstants.KT_CSV_MSG_CHANNEL))
							channelType = Integer.parseInt(spin.getAsString(FopConstants.KT_MSG_CHANNEL));
					}
					catch (IllegalArgumentException ex) {
						MkkLogger.log(MkkLevel.WARN, "processApproveFopOrder >> Method failed but ignored: " + ex.getMessage());
					}
					
					MessageChannel channel = null;
					
					if (0 != channelType)
						channel = new MessageChannelModel().findById(String.valueOf(channelType));
					
					if (spin.getAsString(FopConstants.KT_MSG_CHANNEL).equals(FopConstants.KT_CSV_MSG_CHANNEL) || (null != channel)) 
						FopUtil.call_NOTIFICATION(spin, spin.getAsString("ORDER_INDEX"), e.getCode(), e.getMessage());
					
				}
				throw e;
			}
			if (spin.existsKey(FopConstants.KT_MSG_CHANNEL)) {
				if (spin.getAsString(FopConstants.KT_MSG_CHANNEL).equals(FopConstants.KT_CSV_MSG_CHANNEL)) {
					String csvRow = spin.getAsString("CSV_ROW");
					FopUtil.createCSVLog(msgIdOid, orderIndex.toString(), csvRow, ErrorConstants._0000_errorCode, false);
				}
			}
		}
		catch (KSPException e) {
			if (spin.existsKey(FopConstants.KT_MSG_CHANNEL))
				if (spin.getAsString(FopConstants.KT_MSG_CHANNEL).equals(FopConstants.KT_CSV_MSG_CHANNEL)) {
					String csvRow = spin.getAsString("CSV_ROW");
					FopUtil.createCSVLog(msgIdOid, orderIndex.toString(), csvRow, e.getCode(), true);
				}

			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static FopOrder insertOrUpdateFopOrder(FopOrderEntry foe, String msgIdOid, String originalFoObjid, SP spin, boolean fromWS) throws KSPException {
		FopOrder fo = null;
		try {
			Session session = HibernateUtil.getSession();
			if (StringUtils.isNotBlank(originalFoObjid)) {
				fo = session.get(FopOrder.class, originalFoObjid);
				fo.setMemberPriority(foe.getMemberPriority());
				fo.setPieceTransfer(foe.getPieceTransfer());
				fo.setPurchasingCost(foe.getPurchasingCost());
				fo.setPurchasingDate(foe.getPurchasingDate());
				fo.setSdrInvAccOid(foe.getSdrInvAccOid());
				fo.setSdrInvRef(foe.getSdrInvRef());
				fo.setSdrInvTaxNo(foe.getSdrInvTaxNo());
				fo.setValorDate(foe.getValorDate());
				fo.setTaxRate(foe.getTaxRate());
				fo.setTradeDate(foe.getTradeDate());
				fo.setTransferReason(foe.getTransferReason());
			}
			else if (null != foe) {
				fo = new FopOrder();
				Message msg = session.get(Message.class, foe.getAcceptMsgIdOid());
				fo.setMsgIdOid(foe.getAcceptMsgIdOid());
				fo.setMsgChannel(msg.getMsgChannel());
				fo.setAddDefCodeOid(foe.getAddDefCodeOid());
				fo.setErrorCodeOid(foe.getErrorCodeOid());
				fo.setFopMsgType(foe.getFopMsgType());
				fo.setIsinMicOid(foe.getIsinMicOid());
				fo.setLatestExpiryDate(foe.getLatestExpiryDate());
				fo.setMemberPriority(foe.getMemberPriority());
				fo.setFopMsgRef(foe.getFopMsgRef());
				fo.setFopType(FOP_TYPE_UNMATCH);
				fo.setOrderSeqNo(foe.getOrderSeqNo());
				fo.setPieceTransfer(foe.getPieceTransfer());
				fo.setPurchasingCost(foe.getPurchasingCost());
				fo.setPurchasingDate(foe.getPurchasingDate());
				fo.setRcvInvAccOid(foe.getRcvInvAccOid());
				fo.setRcvInvSubAccOid(foe.getRcvInvSubAccOid());
				fo.setRcvMbrIdOid(foe.getRcvMbrIdOid());
				fo.setSdrInvAccOid(foe.getSdrInvAccOid());
				fo.setSdrInvRef(foe.getSdrInvRef());
				fo.setSdrInvSubAccOid(foe.getSdrInvSubAccOid());
				fo.setSdrInvTaxNo(foe.getSdrInvTaxNo());
				fo.setSdrMbrIdOid(foe.getSdrMbrIdOid());
				fo.setValorDate(foe.getValorDate());
				fo.setTaxRate(foe.getTaxRate());
				fo.setTradeDate(foe.getTradeDate());
				fo.setTransferAmount(foe.getTransferAmount());
				fo.setTransferReason(foe.getTransferReason());
				fo.setUnmatchedNotif(FOP_SETTLED_NOTIF_00);
				fo.setAccExtIdOid(foe.getAccExtIdOid());
				fo.setSubAccExtCodeOid(foe.getSubAccExtCodeOid());
				fo.setPlaceOfSettlExt(foe.getPlaceOfSettlExt());
				fo.setIntExtFlag(foe.getIntExtFlag());
				fo.setFop95P(foe.getFop95P());
				fo.setFop97A(foe.getFop97A());
				if (null != foe.getTransferReason()) {
					if (FopUtil.isTransReasonOdunc(foe.getTransferReason())) {
						if (FOP_MSG_TYPE_BUYER.equals(foe.getFopMsgType()))
							fo.setSwiftTransType(SWIFT_TRANS_TYPE_ODUNC_BUYER);
						else if (FOP_MSG_TYPE_SELLER.equals(foe.getFopMsgType()))
							fo.setSwiftTransType(SWIFT_TRANS_TYPE_ODUNC_SELLER);
					}
					else
						fo.setSwiftTransType(SWIFT_TRANS_TYPE_TRAD);
				}
				if (FOP_MSG_TYPE_BUYER.equals(foe.getFopMsgType()))
					fo.setSwiftTransType(SWIFT_TRANS_TYPE_TRAD);
				fo.setSwiftProcessRef(PROCESS_TYPE_FOP + FopUtil.getNewRef(SEQ_SWIFT_PROCESS_REF));

				session.save(fo);
				session.flush();

				if (fo.getFopType().equals(KSPConstants.FOP_TYPE_UNMATCH) && fo.getIntExtFlag().equals(KSPConstants.FOP_INTERNAL_FLAG)) {
					List matchList = FopUtil.getFopMatchItem(fo, "");
					if (matchList.size() == 0 || matchList.size() > 1) {
						fo = FopUtil.doFopUnmatchNotification(spin, session, fo);
						fo.setUnmatchedNotif(FOP_SETTLED_NOTIF_01);

						MkkLogger.log(MkkLevel.INFO, "KTE12_UNMATCHING_MT548, FOP_ORDER_OID: " + fo.getObjid() + " matchList_size: " + matchList.size());
					}
					else {
						MkkLogger.log(MkkLevel.INFO, "KTE12_UNMATCHING_MT548, unmatch bildirim atilmadi: FOP_ORDER_OID: " + fo.getObjid() + " matchList_size: " + matchList.size() + " match objid : "
						        + ((FopOrder) matchList.get(0)).getObjid());
					}
				}
				else {
					MkkLogger.log(MkkLevel.INFO,
					        "KTE12_UNMATCHING_MT548, unmatch bildirim atilmadi: FOP_ORDER_OID: " + fo.getObjid() + " FopType : " + fo.getFopType() + " IntExtFlag : " + fo.getIntExtFlag());
				}

			}
			else if (fromWS) {
				if (spin.existsAndNotBlank("CANCEL_REJECT")) {
					fo = new FopOrder();
					fo.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(spin.getAsString("ERROR_CODE")).getObjid());
					fo.setRelFopMsgRef(spin.getAsString("CANCEL_ID"));
					fo.setFopMsgRef(spin.getAsString("CANCEL_ID"));
					fo.setUnmatchedNotif(FOP_SETTLED_NOTIF_00);
					fo.setFopType(FOP_TYPE_REJECTED);
					fo.setMsgChannel(String.valueOf(BaseConstants.CHANNEL_MOM));
					fo.setSenderBicCode(spin.getAsString("SENDER_BIC_CODE"));
					fo.setSwiftProcessRef(PROCESS_TYPE_FOP + FopUtil.getNewRef(SEQ_SWIFT_PROCESS_REF));
					if (StringUtils.equals(XML_MSG_FUNCTION_RECE, spin.getAsString("FOP_MSG_FUNCTION")))
						fo.setFopMsgType(FOP_MSG_TYPE_BUYER);
					else
						fo.setFopMsgType(FOP_MSG_TYPE_SELLER);
					fo.setIntExtFlag(spin.getAsString("INTEXT_FLAG"));
					session.save(fo);
					session.flush();
				}
				else {
					String islemTipi = spin.getAsString("GONDERIM_ALIM");
					String ekTanim = spin.getAsString("EK_TANIM");
					String isin = spin.getAsString("ISIN");
					BigDecimal adet = spin.get("ADET").toBigDecimal();
					String gonderenUye = spin.getAsString("GONDEREN_UYE");
					String gonderenHesap = spin.getAsString("GONDEREN_HESAP");
					String yatirimciRef = spin.getAsString("YATIRIMCI_REF");
					String alanUye = spin.getAsString("ALAN_UYE");
					String alanHesap = spin.getAsString("ALAN_HESAP");
					String oncelik = spin.getAsString("ONCELIK");
					String islemRef = spin.getAsString("ISLEM_REF");
					String vergiNo = spin.getAsString("VERGI_NO");
					String alisMaliyeti = spin.getAsString("ALIS_MALIYETI");
					String vergiOrani = spin.getAsString("VERGI_ORANI");
					String parcali = spin.getAsString("PARCALI");
					String valorTarihi = spin.getAsString("TAKAS_TARIHI");
					String alisTarihi = spin.getAsString("ALIS_TARIHI");
					String islemTarihi = spin.getAsString("ISLEM_TARIHI");
					String transferNedeni = spin.getAsString("TRANSFER_NEDENI");
					String transferNedenKodu = spin.getAsString("TRANSFER_NEDEN_KODU");
					String senderBicCode = spin.getAsString("SENDER_BIC_CODE");
					String gondAdSoyadUnvan = spin.getAsString("GOND_AD_SOYAD_UNVAN");
					String gondTcknVknAdres = spin.getAsString("GOND_TCKN_VKN_ADRES");
					int minValorDayCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("FOP_MIN_VALOR_DAY_COUNT", "30").getKeyValue());
					String intExtFlag = spin.getAsString("INTEXT_FLAG");
					String takasYeri = spin.getAsString("TAKAS_YERI");
					boolean islemTipiSeller = islemTipi.equals(FOP_MSG_TYPE_SELLER);
					String fopExtMbrId = islemTipiSeller ? gonderenUye : alanUye;
					String fopExtAcc = spin.existsAndNotEmpty("FOP_EXT_ACC") ? spin.getAsString("FOP_EXT_ACC") : "";

					String serbSubAccOid = FopUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

					String sdrMemberOid = null;
					SP sdrMemberSP = FopUtil.call_ACCOUNT_GET_MEMBER(gonderenUye, "");
					if (sdrMemberSP.existsKey("MBR_OID"))
						sdrMemberOid = sdrMemberSP.getAsString("MBR_OID");

					String rcvMemberOid = null;
					SP rcvMemberSP = FopUtil.call_ACCOUNT_GET_MEMBER(alanUye, "");
					if (rcvMemberSP.existsKey("MBR_OID"))
						rcvMemberOid = rcvMemberSP.getAsString("MBR_OID");

					String addDefCodeOid = FopUtil.getAddDefOid(ekTanim);
					String senderAccOid = gonderenUye != null ? FopUtil.call_ACCOUNT_GET_MBRID_ACCNO(gonderenUye, gonderenHesap) : "";
					String receiverAccOid = alanUye != null ? FopUtil.call_ACCOUNT_GET_MBRID_ACCNO(alanUye, alanHesap) : null;
					String isinMicOid = "";
					if (FopUtil.getIsinMicOid(isin, "").existsKey("ISIN_MIC_OID"))
						isinMicOid = FopUtil.getIsinMicOid(isin, "").getAsString("ISIN_MIC_OID");

					fo = new FopOrder();
					fo.setAddDefCodeOid(addDefCodeOid);
					fo.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());
					fo.setFopMsgType(islemTipi);
					fo.setIsinMicOid(isinMicOid);
					fo.setMemberPriority(oncelik);
					fo.setMsgChannel(String.valueOf(BaseConstants.CHANNEL_MOM));
					fo.setMsgIdOid(msgIdOid);
					fo.setOrderSeqNo(spin.getAsString("ORDER_INDEX"));
					if (StringUtils.isNotBlank(alisMaliyeti))
						fo.setPurchasingCost(new BigDecimal(alisMaliyeti));
					if (StringUtils.isNotBlank(alisTarihi))
						fo.setPurchasingDate(MKKDateTimeUtil.parseMKKDateFormattedString(alisTarihi));
					fo.setRcvInvAccOid(receiverAccOid);
					fo.setRcvInvSubAccOid(serbSubAccOid);
					fo.setRcvMbrIdOid(rcvMemberOid);
					fo.setSdrInvAccOid(senderAccOid);
					fo.setSdrInvRef(yatirimciRef);
					fo.setSdrInvSubAccOid(serbSubAccOid);
					fo.setSdrInvTaxNo(vergiNo);
					fo.setSdrMbrIdOid(sdrMemberOid);
					if (StringUtils.isNotBlank(valorTarihi))
						fo.setValorDate(MKKDateTimeUtil.parseMKKDateFormattedString(valorTarihi));
					if (StringUtils.isNotBlank(vergiOrani))
						fo.setTaxRate(new BigDecimal(vergiOrani.replaceAll(",", ".")));
					if (StringUtils.isNotBlank(islemTarihi))
						fo.setTradeDate(MKKDateTimeUtil.parseMKKDateFormattedString(islemTarihi));
					fo.setTransferAmount(adet);
					fo.setTransferReason(transferNedeni);
					fo.setSwiftTransType(transferNedenKodu);
					fo.setGondAdSoyadUnvan(gondAdSoyadUnvan);
					fo.setGondTcknVknAdres(gondTcknVknAdres);
					fo.setFopMsgRef(islemRef);
					fo.setFopType(FOP_TYPE_UNMATCH);
					fo.setSenderBicCode(senderBicCode);
					fo.setSwiftProcessRef(PROCESS_TYPE_FOP + FopUtil.getNewRef(SEQ_SWIFT_PROCESS_REF));
					fo.setIntExtFlag(intExtFlag);
					if (intExtFlag.equals(FOP_EXTERNAL_FLAG)) {
						fo.setUnmatchedNotif(null);
						fo.setLatestExpiryDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(valorTarihi).toString()));

						FopExtAcc fopExtAccObj = FopUtil.getFopExtAcc(fopExtMbrId, fopExtAcc, "");
						if (fopExtAccObj != null)
							fo.setAccExtIdOid(fopExtAccObj.getObjid());
						fo.setSubAccExtCodeOid(FopUtil.getFopExtSubAccForFopExtAccOid(fo.getAccExtIdOid()));
						fo.setPlaceOfSettlExt(takasYeri);
						fo.setPieceTransfer(FOP_CONSTANT_NO);
					}
					else {
						fo.setUnmatchedNotif(FOP_SETTLED_NOTIF_00);
						MKKDateTime expiryDate = MKKDateTimeUtil.addDays(new MKKDateTime(valorTarihi), minValorDayCount);
						fo.setLatestExpiryDate(MKKDateTimeUtil.parseMKKDateFormattedString(expiryDate.toString()));
						if (parcali.equals("1"))
							fo.setPieceTransfer(FOP_CONSTANT_YES);
						else
							fo.setPieceTransfer(FOP_CONSTANT_NO);
					}

					if (spin.existsAndNotBlank("ERROR_CODE")) {
						ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(spin.getAsString("ERROR_CODE"));
						fo.setErrorCodeOid(errorCode.getObjid());
						fo.setFopType(FOP_TYPE_REJECTED);
					}

					session.save(fo);
					session.flush();

					if (fo.getFopType().equals(KSPConstants.FOP_TYPE_UNMATCH) && fo.getIntExtFlag().equals(KSPConstants.FOP_INTERNAL_FLAG)) {
						List matchList = FopUtil.getFopMatchItem(fo, "");
						if (matchList.size() == 0 || matchList.size() > 1) {
							fo = FopUtil.doFopUnmatchNotification(spin, session, fo);
							fo.setUnmatchedNotif(FOP_SETTLED_NOTIF_01);

							MkkLogger.log(MkkLevel.INFO, "KTE12_UNMATCHING_MT548_fromWS, FOP_ORDER_OID: " + fo.getObjid() + " matchList_size: " + matchList.size());
						}
						else {
							MkkLogger.log(MkkLevel.INFO, "KTE12_UNMATCHING_MT548_fromWS, unmatch bildirim atilmadi: FOP_ORDER_OID: " + fo.getObjid() + " matchList_size: " + matchList.size()
							        + " match : " + ((FopOrder) matchList.get(0)).getObjid());
						}
					}
					else {
						MkkLogger.log(MkkLevel.INFO,
						        "KTE12_UNMATCHING_MT548_fromWS, unmatch bildirim atilmadi: FOP_ORDER_OID: " + fo.getObjid() + " FopType : " + fo.getFopType() + " IntExtFlag : " + fo.getIntExtFlag());
					}
				}
			}
			session.saveOrUpdate(fo);
			session.flush();
			session.refresh(fo);
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return fo;
	}

	/**
	 * FOP_CANCEL_TRANS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.FOP_CANCEL_TRANS)
	public SP processCancelFopOrder(SP spin) throws KSPException {
		SP spOut = new SP();
		
		BigDecimal orderIndex = spin.get("ORDER_INDEX").toBigDecimal();

		try {
			Session session = HibernateUtil.getSession();
			
			String msgIdOid   = spin.getAsString("MESSAGE_OID");
			String foeObjid   = spin.getAsString("OBJID");
			FopOrderEntry foe = session.get(FopOrderEntry.class, foeObjid);
			String islemTipi  = spin.getAsString("ISLEM_TIPI");

			//Yetki Kontrolü yapılır.
			SP privilage = new SP();
			privilage.put("USER_CODE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER));
			privilage.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
			privilage.put("MSG_PURPOSE", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
			privilage.put("MBR_ID", spin.getAsString(FopConstants.KT_SECURITY_SENDER_MEMBER));

			FopUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (StringUtils.equals(islemTipi, FopConstants.OP_STAT_GR)) {
				if (!StringUtils.equals(FopConstants.OP_STAT_GR, foe.getOpStat()))
					throw new KSPException(ErrorConstants.KTE11_errorCode, "Giriş durumunda kayıt olmalıdır.");
			}
			
			else if (StringUtils.equals(islemTipi, FopConstants.OP_STAT_DG)) {
				if (!StringUtils.equals(FopConstants.OP_STAT_DG, foe.getOpStat()))
					throw new KSPException(ErrorConstants.KTE12_errorCode, "Güncelleme Giriş durumunda kayıt olmalıdır.");
			}
			
			else if (StringUtils.equals(islemTipi, FopConstants.OP_STAT_IG)) {
				if (!StringUtils.equals(FopConstants.OP_STAT_IG, foe.getOpStat()))
					throw new KSPException(ErrorConstants.KTE13_errorCode, " İptal Giriş durumunda kayıt olmalıdır.");
			}
			
			//FOP_ORDER_ENTRIES kaydının durum kodu IP'ye güncellenir ve acc_msg_id_oid bilgisi iptal işleminin msg_id si ile güncellenir.
			foe.setAcceptMsgIdOid(msgIdOid);
			foe.setOpStat(FopConstants.OP_STAT_IP);
			
			session.update(foe);
			session.flush();
			
			FopUtil.call_NOTIFICATION(spin, orderIndex.toString(), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (KSPException e) {
			if (spin.existsKey(FopConstants.KT_MSG_CHANNEL)) {
				int channelType = 0;
				try {
					if (!spin.getAsString(FopConstants.KT_MSG_CHANNEL).equals(FopConstants.KT_CSV_MSG_CHANNEL))
						channelType = Integer.parseInt(spin.getAsString(FopConstants.KT_MSG_CHANNEL));
				}
				catch (IllegalArgumentException ex) {
					MkkLogger.log(MkkLevel.WARN, "processCancelFopOrder >> Method failed but ignored: " + ex.getMessage());
				}
				
				MessageChannel channel = null;
				
				if (0 != channelType)
					channel = new MessageChannelModel().findById(String.valueOf(channelType));
				
				if (spin.getAsString(FopConstants.KT_MSG_CHANNEL).equals(FopConstants.KT_CSV_MSG_CHANNEL) || (null != channel)) 
					FopUtil.call_NOTIFICATION(spin, spin.getAsString("ORDER_INDEX"), e.getCode(), e.getMessage());
			}
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * FOP_TRANS_WS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.FOP_TRANS_WS)
	public SP processFopOrderFromWS(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = null;
			FopOrder fo = null;
			String msgIdOid = "";
			String excCode = "";
			BigDecimal orderIndex = spin.get("ORDER_INDEX").toBigDecimal();

			try {
				session = HibernateUtil.getSession();
				msgIdOid = spin.getAsString("MESSAGE_OID");

				String fopMsgType = spin.getAsString("HEADER_MSG_TYPE");
				String islemTipi = spin.getAsString("ISLEM_TIPI");
				boolean flagExternal = spin.get("INTEXT_FLAG").toString().equals(FOP_EXTERNAL_FLAG);

				/**
				 * Yetki Kontrolü yapılır.
				 */
				SP privilage = new SP();

				privilage.put("USER_CODE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER));
				privilage.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
				privilage.put("MSG_PURPOSE", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
				privilage.put("MBR_ID", spin.getAsString(FopConstants.KT_SECURITY_SENDER_MEMBER));

				FopUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

				if (StringUtils.equals(islemTipi, FopConstants.OP_STAT_GR)) {
					try {
						String settlAmount = spin.getAsString("TRANSFER_TUTAR");
						String settlAmtCurCode = spin.getAsString("TRANSFER_TUTAR_CURCODE");
						String transReasonCode = spin.getAsString("TRANSFER_NEDEN_KODU");
						String transReason = spin.getAsString("TRANSFER_NEDENI");
						String islemRef = spin.getAsString("ISLEM_REF");
						String parcali = spin.getAsString("PARCALI");
						BigDecimal adet = spin.get("ADET").toBigDecimal();
						String takasYeri = spin.getAsString("TAKAS_YERI");
						String ekTanim = spin.getAsString("EK_TANIM");
						String isin = spin.getAsString("ISIN");
						String gonderenUye = spin.getAsString("GONDEREN_UYE");
						String gonderenHesap = spin.getAsString("GONDEREN_HESAP");
						String yatirimciRef = spin.getAsString("YATIRIMCI_REF");
						String alanUye = spin.getAsString("ALAN_UYE");
						String alanHesap = spin.getAsString("ALAN_HESAP");
						String oncelik = spin.getAsString("ONCELIK");
						String vergiNo = spin.getAsString("VERGI_NO");
						String alisMaliyeti = spin.getAsString("ALIS_MALIYETI");
						String vergiOrani = spin.getAsString("VERGI_ORANI");
						String valorTarihi = spin.getAsString("TAKAS_TARIHI");
						String alisTarihi = spin.getAsString("ALIS_TARIHI");
						String transferNedeni = spin.getAsString("TRANSFER_NEDENI");
						String senderBicCode = spin.getAsString("SENDER_BIC_CODE");
						String gonderimAlim = spin.getAsString("GONDERIM_ALIM");
						String fopMsgFunction = spin.getAsString("FOP_MSG_FUNCTION");
						String hesapNo = spin.getAsString("HESAP_NO");
						String fopExtAcc = spin.existsAndNotEmpty("FOP_EXT_ACC") ? spin.getAsString("FOP_EXT_ACC") : "";

						if ((StringUtils.equals(XML_MSG_FUNCTION_DELI, fopMsgFunction)
								&& (fopMsgType.equals(MSG_TYPE_540) || fopMsgType.equals(MSG_TYPE_542)))
								&& (StringUtils.isEmpty(gonderenUye) || StringUtils.isEmpty(gonderenHesap) || StringUtils.isEmpty(alanUye)
										|| StringUtils.isEmpty(alanHesap))) {
							throw new KSPException(ErrorConstants.KTE18_errorCode, "Güncelleme Giriş durumunda kayıt olmalıdır.");
						}
						else if ((StringUtils.equals(XML_MSG_FUNCTION_RECE, fopMsgFunction)
								&& (fopMsgType.equals(MSG_TYPE_540) || fopMsgType.equals(MSG_TYPE_542)))
								&& (StringUtils.isEmpty(gonderenUye) || StringUtils.isEmpty(alanUye) || StringUtils.isEmpty(alanHesap))) {
							throw new KSPException(ErrorConstants.KTE19_errorCode, "Güncelleme Giriş durumunda kayıt olmalıdır.");
						}

						if (flagExternal && StringUtils.equals(gonderimAlim, FOP_MSG_TYPE_BUYER)) {

							SP tmpSP = FopUtil.call_ACCOUNT_GET_MEMBER("", FopUtil.getFopExtSubAccForExtSubAccCode(gonderenUye).getMbrIdOid());
							if (tmpSP.existsKey("MBR_ID"))
								gonderenUye = tmpSP.getAsString("MBR_ID");
							else
								gonderenUye = null;

							spin.put("GONDEREN_UYE", gonderenUye);
							FopExtAcc fopExtAccObj = FopUtil.getFopExtAcc(alanUye, fopExtAcc, "");
							if (fopExtAccObj == null)
								throw new KSPException(ErrorConstants.KTE64_errorCode);
							spin.put("ALAN_UYE", fopExtAccObj.getExtMbrId());
						}
						else if (!flagExternal && gonderenUye.length() > EXPECTED_MBR_ID_LENGTH) {
							gonderenUye = FopUtil.getMbrIdByBicCode(gonderenUye, BIC_CODE_BRANCH);
							spin.put("GONDEREN_UYE", gonderenUye);
						}

						if (flagExternal && StringUtils.equals(gonderimAlim, FOP_MSG_TYPE_SELLER)) {

							SP tmpSP = FopUtil.call_ACCOUNT_GET_MEMBER("", FopUtil.getFopExtSubAccForExtSubAccCode(alanUye).getMbrIdOid());
							if (tmpSP.existsKey("MBR_ID"))
								alanUye = tmpSP.getAsString("MBR_ID");
							else
								alanUye = null;

							spin.put("ALAN_UYE", alanUye);

							FopExtAcc fopExtAccObj = FopUtil.getFopExtAcc(gonderenUye, fopExtAcc, "");
							if (fopExtAccObj == null)
								throw new KSPException(ErrorConstants.KTE64_errorCode);

							spin.put("GONDEREN_UYE", fopExtAccObj.getExtMbrId());
						}
						else if (!flagExternal && alanUye.length() > EXPECTED_MBR_ID_LENGTH) {
							alanUye = FopUtil.getMbrIdByBicCode(alanUye, BIC_CODE_BRANCH);
							spin.put("ALAN_UYE", alanUye);
						}

						if (flagExternal) {

							if (StringUtils.isEmpty(takasYeri)) {
								throw new KSPException(ErrorConstants.KTE58_errorCode, "Dış işlemler için takas yeri zorunludur");
							}

							if (!FopUtil.checkIsinForExternal(isin)) {
								throw new KSPException(ErrorConstants.KTE53_errorCode,
										"Girilen ISIN bilgisi, dış işlemler  ISIN  listesinde (CROSS_LISTING_ISINS) yer almalıdır.");
							}
						}

						if (StringUtils.isNotBlank(settlAmount)) {
							if (!SETTL_AMT_DEFAULT_CURRENCY.equals(settlAmtCurCode))
								throw new KSPException(ErrorConstants.KTE33_errorCode, "KTE33");
							if (!SETTL_AMT_DEFAULT_AMOUNT.equals(settlAmount))
								throw new KSPException(ErrorConstants.KTE32_errorCode, "KTE32");

							if (!(SWIFT_TRANS_TYPE_ODUNC_BUYER.equals(transReasonCode)
									|| SWIFT_TRANS_TYPE_ODUNC_SELLER.equals(transReasonCode)
									|| SWIFT_TRANS_TYPE_TRAD.equals(transReasonCode)))
								throw new KSPException(ErrorConstants.KTE34_errorCode, "KTE34");
						}

						if (!FopUtil.isTransReasonOdunc(transReason) && !fopMsgType.equals(MSG_TYPE_540) &&
								(SWIFT_TRANS_TYPE_ODUNC_BUYER.equals(transReasonCode)
										|| SWIFT_TRANS_TYPE_ODUNC_SELLER.equals(transReasonCode)))
							throw new KSPException(ErrorConstants.KTE30_errorCode, "KTE30");

						if (FopUtil.isTransReasonOdunc(transReason) && !(SWIFT_TRANS_TYPE_ODUNC_BUYER.equals(transReasonCode)
								|| SWIFT_TRANS_TYPE_ODUNC_SELLER.equals(transReasonCode)))
							throw new KSPException(ErrorConstants.KTE43_errorCode, "KTE43");

						if (FopUtil.isTransReasonOdunc(transReason) && SWIFT_TRANS_TYPE_TRAD.equals(transReasonCode)
								&& !fopMsgType.equals(MSG_TYPE_540))
							throw new KSPException(ErrorConstants.KTE30_errorCode, "KTE30");

						if (!islemRef.matches("[A-Za-z0-9]{1,16}"))
							throw new KSPException(ErrorConstants.KTE37_errorCode, "KTE37");

						if (!adet.toString().matches("([0-9]{1,11})([.][0-9]{1,3})?"))
							throw new KSPException(ErrorConstants.KTE42_errorCode, "KTE42");

						if (!parcali.matches("[0|1]"))
							throw new KSPException(ErrorConstants.KTE38_errorCode, "KTE38");

						String mkkCodeOid = null;
						SP mkkCodeSP = FopUtil.call_ACCOUNT_GET_MEMBER(KSPConstants.MKK_CODE, "");
						if (mkkCodeSP.existsKey("MBR_OID"))
							mkkCodeOid = mkkCodeSP.getAsString("MBR_OID");

						if (!flagExternal && !FopUtil.isBicCodeExists(takasYeri, mkkCodeOid))
							throw new KSPException(ErrorConstants.KTE39_errorCode, "KTE39");

						if (fopMsgType.equals(MSG_TYPE_540)) {
							if (!fopMsgFunction.equals(XML_MSG_FUNCTION_RECE))
								throw new KSPException(ErrorConstants.KTE44_errorCode, "KTE44");
						}
						else if (fopMsgType.equals(MSG_TYPE_542)) {
							if (!fopMsgFunction.equals(XML_MSG_FUNCTION_DELI))
								throw new KSPException(ErrorConstants.KTE44_errorCode, "KTE44");
						}

						if (fopMsgType.equals(MSG_TYPE_540)) {
							if (!hesapNo.equals(alanHesap))
								throw new KSPException(ErrorConstants.KTE47_errorCode, "KTE47");
						}
						else if (fopMsgType.equals(MSG_TYPE_542)) {
							if (!hesapNo.equals(gonderenHesap))
								throw new KSPException(ErrorConstants.KTE47_errorCode, "KTE47");
						}

						if (StringUtils.isBlank(gonderenUye) || StringUtils.isBlank(alanUye))
							throw new KSPException(ErrorConstants.KTE50_errorCode, "KTE50");

						String mbrId = "";
						if (StringUtils.equals(gonderimAlim, FOP_MSG_TYPE_SELLER)) {
							mbrId = gonderenUye;
						}
						else {
							mbrId = alanUye;
						}

						String mbrIdOid = null;
						SP mbrIdSP = FopUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
						if (mbrIdSP.existsKey("MBR_OID"))
							mbrIdOid = mbrIdSP.getAsString("MBR_OID");

						if (!flagExternal && !FopUtil.isBicCodeConsistentWithMbrId(mbrIdOid, senderBicCode))
							throw new KSPException(ErrorConstants.KTE29_errorCode, "KTE29");

						if (FopUtil.isRefUsed(islemRef))
							throw new KSPException(ErrorConstants.KTE03_errorCode, "İşlem referansı daha önce kullanılmamış olmalıdır.");

						if (!flagExternal && StringUtils.equals(gonderimAlim, FOP_MSG_TYPE_SELLER)) {
							if (StringUtils.isEmpty(gonderenUye) || StringUtils.isEmpty(gonderenHesap) || StringUtils.isEmpty(isin)
									|| StringUtils.isEmpty(ekTanim)
									|| StringUtils.isEmpty(alanUye) || StringUtils.isEmpty(alanHesap) || StringUtils.isEmpty(valorTarihi) ||
									StringUtils.isEmpty(transferNedeni) || StringUtils.isEmpty(oncelik) || StringUtils.isEmpty(islemRef)
									|| adet.compareTo(new BigDecimal(0)) == 0)
								throw new KSPException(ErrorConstants.KTE18_errorCode, "KTE18");
						}
						else if (!flagExternal && StringUtils.equals(gonderimAlim, FOP_MSG_TYPE_BUYER)) {
							if (StringUtils.isEmpty(gonderenUye) || StringUtils.isEmpty(isin) || StringUtils.isEmpty(ekTanim)
									|| StringUtils.isEmpty(alanUye) || StringUtils.isEmpty(alanHesap) || StringUtils.isEmpty(valorTarihi) ||
									StringUtils.isEmpty(islemRef) || adet.compareTo(new BigDecimal(0)) == 0)
								throw new KSPException(ErrorConstants.KTE19_errorCode, "KTE19");

							if (StringUtils.isNotBlank(yatirimciRef) || StringUtils.isNotBlank(transferNedeni) || StringUtils.isNotBlank(vergiNo)
									|| StringUtils.isNotBlank(vergiOrani) || StringUtils.isNotBlank(oncelik)
									|| StringUtils.isNotBlank(alisMaliyeti) || StringUtils.isNotBlank(alisTarihi))
								throw new KSPException(ErrorConstants.KTE19_errorCode, "KTE19");
						}

						KTE10.doFopCommonCheck(spin);

						fo = insertOrUpdateFopOrder(null, msgIdOid, null, spin, true);
						FopUtil.insertLog(msgIdOid, fo, FopConstants.OP_STAT_ON);
					}
					catch (Exception e) {
						KSPException kex = new KSPException(e);
						MkkLogger.log(MkkLevel.WARN, null, e);
						spin.put("ERROR_CODE", kex.getCode());
						spin.put("ERROR_DESC", kex.getMessage());
						if (!(flagExternal && fopMsgType.equals(MSG_TYPE_578))) {
							fo = insertOrUpdateFopOrder(null, msgIdOid, null, spin, true);
							spin.put("FOP_ORDER_OID", fo.getObjid());
							spin.put("PURPOSE", FopConstants.FOP_PURPOSE_MT548_REJECT);
							FopUtil.makeFopOrderNotification(spin);
						}
					}
				}
				else if (StringUtils.equals(islemTipi, "IG")) {
					String foObjid = "";
					String islemRef = "";
					try {
						String gonderenUye = spin.getAsString("GONDEREN_UYE");
						String gonderenHesap = spin.getAsString("GONDEREN_HESAP");
						String alanUye = spin.getAsString("ALAN_UYE");
						String alanHesap = spin.getAsString("ALAN_HESAP");
						String senderBicCode = spin.getAsString("SENDER_BIC_CODE");
						String fopMsgFunction = spin.getAsString("FOP_MSG_FUNCTION");
						islemRef = spin.getAsString("CANCEL_ID");

						fo = null;
						String msgLinkRef = spin.getAsString("MSG_LINK_REF");

						Query fopQuery = session.createQuery("select fo from FopOrder fo " +
								"where fo.fopMsgRef=:msgLinkRef and fo.fopType not in (:opStatRejected,:opStatCancelled)");
						fopQuery.setParameter("msgLinkRef", msgLinkRef);
						fopQuery.setParameter("opStatRejected", FOP_TYPE_REJECTED);
						fopQuery.setParameter("opStatCancelled", FOP_TYPE_CANCEL);

						List list = fopQuery.list();
						if (list.size() > 0) {
							fo = (FopOrder) list.get(0);
							spin.put("FOP_ORDER_OID", fo.getObjid());
							foObjid = fo.getObjid();
							if (FopUtil.isRefUsed(islemRef))
								throw new KSPException(ErrorConstants.KTE03_errorCode, "İşlem referansı daha önce kullanılmamış olmalıdır.");

							if (fopMsgType.equals(MSG_TYPE_540)) {
								if (!fopMsgFunction.equals(XML_MSG_FUNCTION_RECE))
									throw new KSPException(ErrorConstants.KTE44_errorCode, "KTE44");
							}
							else if (fopMsgType.equals(MSG_TYPE_542)) {
								if (!fopMsgFunction.equals(XML_MSG_FUNCTION_DELI))
									throw new KSPException(ErrorConstants.KTE44_errorCode, "KTE44");
							}
							else
								throw new KSPException(ErrorConstants.KTE44_errorCode, "KTE44");

							if (fopMsgType.equals(MSG_TYPE_540)) {
								if (StringUtils.equals(fo.getFopMsgType(), FOP_MSG_TYPE_SELLER))
									throw new KSPException(ErrorConstants.KTE46_errorCode, "KTE46");
							}
							else if (fopMsgType.equals(MSG_TYPE_542)) {
								if (StringUtils.equals(fo.getFopMsgType(), FOP_MSG_TYPE_BUYER))
									throw new KSPException(ErrorConstants.KTE46_errorCode, "KTE46");
							}

							gonderenUye = FopUtil.call_ACCOUNT_GET_MEMBER("", fo.getSdrMbrIdOid()).getAsString("MBR_ID");

							if (StringUtils.isNotBlank(fo.getSdrInvAccOid()))
								gonderenHesap = FopUtil.call_ACCOUNT_GET_MBR_ACCNO(gonderenUye, fo.getSdrInvAccOid());
							alanUye = FopUtil.call_ACCOUNT_GET_MEMBER("", fo.getRcvMbrIdOid()).getAsString("MBR_ID");

							alanHesap = FopUtil.call_ACCOUNT_GET_MBR_ACCNO(alanUye, fo.getRcvInvAccOid());

							String mbrIdOid = "";
							if (StringUtils.equals(fo.getFopMsgType(), FOP_MSG_TYPE_SELLER)) {
								mbrIdOid = fo.getSdrMbrIdOid();
							}
							else {
								mbrIdOid = fo.getRcvMbrIdOid();
							}
							if (!FopUtil.isBicCodeConsistentWithMbrId(mbrIdOid, senderBicCode))
								throw new KSPException(ErrorConstants.KTE45_errorCode, "KTE45");

							FopNotifParam fnp = FopUtil.getFopNotifParamForMember(mbrIdOid);

							/**
							 * Gönderen Üye Geçerlilik Kontrolü yapılır.
							 */
							SP senderMemberValidSP = new SP();
							SP senderMemberValidSPout = null;
							senderMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
							senderMemberValidSP.put("MEMBER_ID", gonderenUye);
							senderMemberValidSP.put("USER_TYPE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
							senderMemberValidSP.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
							senderMemberValidSP.put("MSG_FUNCTION", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
							senderMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);

							senderMemberValidSPout = ServiceExecuter.execute(senderMemberValidSP);
							senderMemberValidSP.putAll(senderMemberValidSPout);

							/**
							 * Gönderen Hesap Geçerlilik Kontrolü yapılır.
							 */
							if (StringUtils.isNotBlank(gonderenHesap)) {
								SP senderAccountSP = new SP();
								SP senderAccountSPout = null;
								senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
								senderAccountSP.put("MEMBER_ID", gonderenUye);
								senderAccountSP.put("ACC_NO", gonderenHesap);
								senderAccountSP.put("USER_TYPE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
								senderAccountSP.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
								senderAccountSP.put("MSG_FUNCTION", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
								senderAccountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
								senderAccountSPout = ServiceExecuter.execute(senderAccountSP);
								senderAccountSP.putAll(senderAccountSPout);
							}

							/**
							 * Alan Üye geçerlilik kontrolü yapılır.
							 */
							SP receiverMemberValidSP = new SP();
							SP receiverMemberValidSPout = null;
							receiverMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
							receiverMemberValidSP.put("MEMBER_ID", alanUye);
							receiverMemberValidSP.put("USER_TYPE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
							receiverMemberValidSP.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
							receiverMemberValidSP.put("MSG_FUNCTION", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
							receiverMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
							receiverMemberValidSPout = ServiceExecuter.execute(receiverMemberValidSP);
							receiverMemberValidSP.putAll(receiverMemberValidSPout);

							/**
							 * Alan Hesap Geçerlilik Kontrolü yapılır.
							 */
							SP receiverAccountSP = new SP();
							SP receiverAccountSPout = null;
							receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
							receiverAccountSP.put("MEMBER_ID", alanUye);
							receiverAccountSP.put("ACC_NO", alanHesap);
							receiverAccountSP.put("USER_TYPE", spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
							receiverAccountSP.put("MSG_TYPE", spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
							receiverAccountSP.put("MSG_FUNCTION", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
							receiverAccountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
							receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
							receiverAccountSP.putAll(receiverAccountSPout);

							/**
							 * iptal edilmek istenen talimatın tamamı gerçekleşmemiş olmalıdır. Hata Kodu="KTE23"
							 */
							SP instSP = FopUtil.getExecutedAmountOfInst(fo.getObjid());
							if (instSP.existsAndNotEmpty("EXECUTED")) {
								if (instSP.getAsString("EXECUTED").equals("ALL"))
									throw new KSPException(ErrorConstants.KTE23_errorCode,
											"İptal edilmek istenen talimatın tamamı gerçekleşmemiş olmalıdır.");
							}

							if (StringUtils.equals(fo.getFopType(), FOP_TYPE_UNMATCH)) {
								if (fnp != null) {
									if (fnp.getMt548().equals(FOP_NOTIF_PARAM_YES)) {
										SP spMT548Notif = new SP();
										spMT548Notif.putAll(spin);
										spMT548Notif.put("PURPOSE", FopConstants.FOP_PURPOSE_MT548_CANCEL);
										spMT548Notif.put("TYPE", KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
										spMT548Notif.put("FOP_ORDER_OID", fo.getObjid());
										spMT548Notif.put("FOP_MT548_MEMBER_ID", FopUtil.getMbrBicCode(mbrIdOid, BIC_CODE_CENTER));
										if (spMT548Notif.existsKey("MSG_FUNCTION_OID"))
											spMT548Notif.remove("MSG_FUNCTION_OID");
										FopUtil.makeFopOrderNotification(spMT548Notif);
									}
								}
								fo.setFopType(FOP_TYPE_CANCEL);
								fo.setCancMsgIdOid(msgIdOid);
								fo.setRelFopMsgRef(islemRef);
								FopUtil.insertLog(msgIdOid, fo, FopConstants.OP_STAT_IP);
								session.update(fo);
							}
							else if (StringUtils.equals(fo.getFopType(), FOP_TYPE_MATCH)) {
								fo.setFopType(FOP_TYPE_CANCEL);
								fo.setCancMsgIdOid(msgIdOid);
								FopUtil.insertLog(msgIdOid, fo, FopConstants.OP_STAT_IP);
								session.update(fo);
								FopMatchedOrder fmo = FopUtil.getFopMatchedOrder(fo.getObjid());
								SecTransEntry ste = session.get(SecTransEntry.class, fmo.getSecTransOid());
								FopOrder otherFo = null;
								if (fmo.getFopOrderOid().equals(fo.getObjid()))
									otherFo = session.get(FopOrder.class, fmo.getFopMatchedOrderOid());
								else
									otherFo = session.get(FopOrder.class, fmo.getFopOrderOid());
								fmo.setOpType(FOP_OPTYPE_PASIF);

								if (instSP.getAsString("EXECUTED").equals("PARTIAL")) {
									FopUtil.cancelInstruction(fmo.getInstructionOid(), msgIdOid, KSPConstants.KALAN_IPTAL);
									fmo.setReasonCode(KSPConstants.KALAN_IPTAL);
									fmo.setUpdateDate(new MKKDateTime().getDateTime());
									otherFo.setFopType(FOP_TYPE_CANCEL);
									FopUtil.insertLog(msgIdOid, otherFo, FopConstants.OP_STAT_IP);
									ste.setOpStat(FOP_STE_PARTIAL_CANCEL);
									ste.setAcceptMsgIdOid(msgIdOid);

								}
								else if (instSP.getAsString("EXECUTED").equals("NONE")) {
									if (fnp != null) {
										if (fnp.getMt548().equals(FOP_NOTIF_PARAM_YES)) {
											SP spMT548CancelNotif = new SP();
											spMT548CancelNotif.putAll(spin);
											spMT548CancelNotif.put("FOP_ORDER_OID", fo.getObjid());
											spMT548CancelNotif.put("FOP_MT548_MEMBER_ID", FopUtil.getMbrBicCode(mbrIdOid, BIC_CODE_CENTER));
											spMT548CancelNotif.put("PURPOSE", FopConstants.FOP_PURPOSE_MT548_CANCEL);
											spMT548CancelNotif.put("TYPE", KSPConstants.KIYMET_TRANSFER_ESLESTIRME);
											if (spMT548CancelNotif.existsKey("MSG_FUNCTION_OID"))
												spMT548CancelNotif.remove("MSG_FUNCTION_OID");
											FopUtil.makeFopOrderNotification(spMT548CancelNotif);
										}
									}
									String toBeNotifiedMbrOid = null;
									if (mbrIdOid.equals(fo.getSdrMbrIdOid()))
										toBeNotifiedMbrOid = fo.getRcvMbrIdOid();
									else
										toBeNotifiedMbrOid = fo.getSdrMbrIdOid();
									FopNotifParam fnpOther = FopUtil.getFopNotifParamForMember(toBeNotifiedMbrOid);
									if (fnpOther != null) {
										if (fnpOther.getMt548().equals(FOP_NOTIF_PARAM_YES)) {
											SP spMT548UnmatchNotif = new SP();
											spMT548UnmatchNotif.putAll(spin);
											spMT548UnmatchNotif.put("FOP_ORDER_OID", otherFo.getObjid());
											spMT548UnmatchNotif.put("FOP_MT548_MEMBER_ID",
													FopUtil.getMbrBicCode(toBeNotifiedMbrOid, BIC_CODE_CENTER));
											spMT548UnmatchNotif.put("MSG_REF", otherFo.getFopMsgRef());
											spMT548UnmatchNotif.put("RELATED_MSG_REF", fo.getFopMsgRef());
											spMT548UnmatchNotif.put("PURPOSE", FopConstants.FOP_PURPOSE_MT548_UNMATCH);
											spMT548UnmatchNotif.put("FOP_TYPE_FOR_REASON_CODE", FOP_TYPE_MATCH);
											if (spMT548UnmatchNotif.existsKey("MSG_FUNCTION_OID"))
												spMT548UnmatchNotif.remove("MSG_FUNCTION_OID");
											FopUtil.makeFopOrderNotification(spMT548UnmatchNotif);
											otherFo.setUnmatchedNotif(FOP_MATCHED_NOTIF_01);
										}
										else
											otherFo.setUnmatchedNotif(FOP_MATCHED_NOTIF_02);
									}
									else
										otherFo.setUnmatchedNotif(FOP_MATCHED_NOTIF_02);
									FopUtil.cancelInstruction(fmo.getInstructionOid(), msgIdOid, KSPConstants.TUMU_IPTAL);
									fmo.setReasonCode(KSPConstants.IPTAL);
									fmo.setUpdateDate(new MKKDateTime().getDateTime());
									otherFo.setFopType(FOP_TYPE_UNMATCH);
									FopUtil.insertLog(msgIdOid, otherFo, FopConstants.OP_STAT_IP);
									ste.setOpStat(FOP_STE_CANCEL);
									ste.setAcceptMsgIdOid(msgIdOid);
								}
								fo.setRelFopMsgRef(islemRef);
								session.update(fo);
								session.update(ste);
								session.update(fmo);
								session.update(otherFo);
								session.flush();
							}

						}
						else
							throw new KSPException(ErrorConstants.KTE09_errorCode, "KTE09");
						session.flush();
					}
					catch (Exception e) {
						KSPException kex = new KSPException(e);
						MkkLogger.log(MkkLevel.WARN, null, e);
						spin.put("ERROR_CODE", kex.getCode());
						spin.put("ERROR_DESC", kex.getMessage());
						spin.put("CANCEL_REJECT", true);
						fo = insertOrUpdateFopOrder(null, msgIdOid, null, spin, true);
						foObjid = fo.getObjid();

						spin.put("FOP_ORDER_OID", foObjid);
						spin.put("PURPOSE", FopConstants.FOP_PURPOSE_MT548_CANCEL_REJECT);
						FopUtil.makeFopOrderNotification(spin);
					}
				}
				FopUtil.call_NOTIFICATION(spin,
						orderIndex.toString(),
				        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
			catch (Exception e) {
				FopUtil.call_NOTIFICATION(spin,
						orderIndex.toString(),
						new KSPException(e).getCode(),
						new KSPException(e).getMessage());
			}
			if (fo != null) {
				spOut.put("FOPOID", fo.getObjid());
			}

			spOut.put("ERROR_CODE", excCode);

			if (spin.existsKey("SWIFTIN_OBJID")) {
				MkkLogger.log(MkkLevel.INFO,
						"SWIFTIN tablosundan " + spin.getAsString("SWIFTIN_OBJID") + " objidli kayıt işlenirken oluşan FOP_ORDER_OID: "
								+ (spOut.existsKey("FOPOID") ? spOut.getAsString("FOPOID") : "OLUSMADI") + "HATA: "
								+ (spOut.existsAndNotBlank("ERROR_CODE") ? spOut.getAsString("ERROR_CODE") : "YOK"));
				if (fo != null) {
					if (StringUtils.isNotBlank(excCode)) {
						spin.putObject("FOP_ORDER", fo);
						spin.setServiceName(MksServiceEnum.INSERT_FOP_ORDERS);
						ServiceExecuter.executeInNewTx(spin);
					}
					else {
						fo.setMsgChannel(String.valueOf(BaseConstants.CHANNEL_SWIFT));
						fo.setSenderBicCode(spin.getAsString("SWIFTIN_SENDER_BIC"));
						fo.setFopMessageLob(HibernateUtil.stringToClob(spin.getAsString("SWIFTIN_MSG_BODY_MT")));
						session.update(fo);
						session.flush();
					}
				}

				if (spOut.existsAndNotBlank("ERROR_CODE")) {
					if (new KSPException(spOut.getAsString("ERROR_CODE")).getCode().equals(ErrorConstants.SYS0_errorCode))
						throw new KSPException(ErrorConstants.KTE61_errorCode, "FopOrder kaydında hata oluştu. Hata : {0}",
								new String[] { spOut.getAsString("ERROR_CODE") });
					else
						throw new KSPException(spOut.getAsString("ERROR_CODE"), "");
				}

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/**
	 * KTE_PROCESS_MT535_EXT_INCOMING_MSG
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KTE_PROCESS_MT535_EXT_INCOMING_MSG)
	public SP processMT353ExtIncomingMsg(SP spin) throws KSPException {

		SP spOut = new SP();
		try {
			Session session = null;
			String isinMicOid = "";
			FopExtAccBalance mtInComing = null;
			String excCode = "";
			try {
				session = HibernateUtil.getSession();

				String isin = spin.getAsString("ISIN");
				SP spIsinMic = FopUtil.getIsinMicOid(isin, "");

				if (spIsinMic.existsKey("ISIN_MIC_OID"))
					isinMicOid = spIsinMic.getAsString("ISIN_MIC_OID");

				mtInComing = new FopExtAccBalance();
				mtInComing.setAccount(spin.getAsString("ACCOUNT"));
				mtInComing.setBalance(spin.get("BALANCE").toBigDecimal());
				mtInComing.setIsin(isin);
				mtInComing.setIsinMicOid(isinMicOid);
				mtInComing.setMessageDate(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("MESSAGE_DATE")));
				mtInComing.setOrderNo(FopUtil.getFopExtAccBalanceDailyRecordCount(isin).add(new BigDecimal("1")));
				mtInComing.setSwiftInOid(spin.getAsString("SWIFT_IN_OID"));

				session.save(mtInComing);
				session.flush();

			}
			catch (Exception e) {
				excCode = e.getMessage();
			}

			spOut.put("ERROR_CODE", excCode);
			spOut.put("MT535EXT_OBJID", mtInComing != null ? mtInComing.getObjid() : "");

			if (spin.existsKey("SWIFTIN_OBJID")) {

				MkkLogger.log(MkkLevel.INFO,
						"SWIFTIN tablosundan " + spin.getAsString("SWIFTIN_OBJID") + " objidli kayıt işlenirken oluşan MT535_EXT_INCOMING_OID: "
								+ (spOut.existsKey("MT535EXT_OBJID") ? spOut.getAsString("MT535EXT_OBJID") : "OLUSMADI") + "HATA: "
								+ (spOut.existsAndNotBlank("ERROR_CODE") ? spOut.getAsString("ERROR_CODE") : "YOK"));

				if (spOut.existsAndNotBlank("ERROR_CODE")) {
					if (new KSPException(spOut.getAsString("ERROR_CODE")).getCode().equals(ErrorConstants.SYS0_errorCode))
						throw new KSPException(ErrorConstants.KTE61_errorCode, "Hata oluştu. Hata : {0}",
								new String[] { spOut.getAsString("ERROR_CODE") });
					else
						throw new KSPException(spOut.getAsString("ERROR_CODE"), "");
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}