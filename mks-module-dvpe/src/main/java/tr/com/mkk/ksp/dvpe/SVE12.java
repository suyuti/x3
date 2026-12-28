package tr.com.mkk.ksp.dvpe;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.dvpe.internal.DVPEConstants;
import tr.com.mkk.ksp.dvpe.internal.DVPEUtil;
import tr.com.mkk.ksp.dvpe.orm.SVEDetail;
import tr.com.mkk.ksp.emkt.orm.EMKTGiden;
import tr.com.mkk.ksp.fop.orm.FopMatchedOrder;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.fop.orm.FopOrderEntry;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.DVPE)
public class SVE12 implements KSPConstants {

	/**
	 * SVE12_APPROVE
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SVE12_APPROVE)
	public SP processApprove(SP spin) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		String msgIdOid = "";
		String createdNotifOid = "";
		boolean isInstructionCodeESBLK = false;

		BigDecimal orderIndex = spin.get("ORDER_INDEX").toBigDecimal();
		try {
			session = HibernateUtil.getSession();
			msgIdOid = spin.getAsString("MESSAGE_OID");
			String foeObjid = spin.getAsString("OBJID");
			FopOrderEntry foe = (FopOrderEntry) session.get(FopOrderEntry.class, foeObjid);
			String islemTipi = spin.getAsString("ISLEM_TIPI");
			String msgChannel = spin.getAsString("FOP_MSG_CHANNEL");
			if (StringUtils.equals(islemTipi, DVPEConstants.OP_STAT_NEW_ENTRY)) {
				spin.putAll(SVE10.validate(spin));
				FopOrder fo = null;
				if (!StringUtils.equals(DVPEConstants.OP_STAT_NEW_ENTRY, foe.getOpStat()))
					throw new KSPException(ErrorConstants.KTE14_errorCode, "Giriş durumunda kayıt olmalıdır.");

				if (DVPEUtil.isRefUsed(foe.getFopMsgRef()))
					throw new KSPException(ErrorConstants.KTE03_errorCode, "İşlem referansı daha önce kullanılmamış olmalıdır.");

				foe.setAcceptMsgIdOid(msgIdOid);
				if (StringUtils.equals(msgChannel, FOP_MSG_CHANNEL_SCREEN)) {
					fo = insertOrUpdateFopOrder(foe, msgIdOid, null, FOP_MSG_CHANNEL_SCREEN);
					foe.setFopOrder(fo);
					foe.setOpStat(DVPEConstants.OP_STAT_APPROVE);
				}
				DVPEUtil.insertLog(msgIdOid, fo, DVPEConstants.OP_STAT_APPROVE);
				session.update(foe);
				session.flush();
				DVPEUtil.call_NOTIFICATION(spin, orderIndex.toString(), ErrorConstants._0000_errorCode, "");
			}
			else {
				FopOrder fo = foe.getFopOrder();

				if (!StringUtils.equals(DVPEConstants.OP_STAT_CANCEL_ENTRY, foe.getOpStat()))
					throw new KSPException(ErrorConstants.KTE10_errorCode, "İptal giriş durumunda kayıt olmalıdır.");

				if (fo.getFopType().equals(FOP_TYPE_MATCH)) {
					SP instSP = DVPEUtil.getExecutedAmountOfInst(fo.getObjid(), KSPConstants.EMKT_SARTLI_VIRMAN);
					if (instSP.existsAndNotEmpty("EXECUTED")) {
						if (instSP.getAsString("EXECUTED").equals("ALL"))
							throw new KSPException(ErrorConstants.KTE23_errorCode,
									"İptal edilmek istenen talimatın tamamı gerçekleşmemiş olmalıdır.");
					}
				}

				String sellerMbrIdOid = "";
				String buyerMbrIdOid = null;

				if (StringUtils.equals(fo.getFopMsgType(), FOP_MSG_TYPE_SELLER)) {
					sellerMbrIdOid = fo.getSdrMbrIdOid();
					buyerMbrIdOid = fo.getRcvMbrIdOid();
				}
				else {
					sellerMbrIdOid = fo.getRcvMbrIdOid();
					buyerMbrIdOid = fo.getSdrMbrIdOid();
				}

				String sellerMbrId = CacheHelper.getCacheByOid(sellerMbrIdOid, Member.class).getMbrId();
				String buyerMbrId = CacheHelper.getCacheByOid(buyerMbrIdOid, Member.class).getMbrId();

				if (StringUtils.equals(msgChannel, FOP_MSG_CHANNEL_SCREEN))
					foe.setOpStat(DVPEConstants.OP_STAT_IO);
				foe.setAcceptMsgIdOid(msgIdOid);
				session.update(foe);

				if (StringUtils.equals(fo.getFopType(), FOP_TYPE_UNMATCH)) {
					SP spMT548Notif = new SP();
					spMT548Notif.putAll(spin);
					spMT548Notif.put("PURPOSE", DVPEConstants.FOP_PURPOSE_MT548_CANCEL_SVE);
					spMT548Notif.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
					spMT548Notif.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
					spMT548Notif.put("FOP_ORDER_OID", fo.getObjid());
					spMT548Notif.put("FOP_NOTIF_MEMBER_ID", sellerMbrId);
					spMT548Notif.put("FOP_MT548_MEMBER_ID", DVPEUtil.getMbrBicCode(sellerMbrIdOid, BIC_CODE_CENTER));
					if (spMT548Notif.existsKey("MSG_FUNCTION_OID"))
						spMT548Notif.remove("MSG_FUNCTION_OID");
					spMT548Notif.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
					spMT548Notif = ServiceExecuter.execute(spMT548Notif);
					createdNotifOid = spMT548Notif.getAsString("NOTIFICATION_OID");
					MkkLogger.log(MkkLevel.INFO, "SVE12, FOP_ORDER_OID: " + fo.getObjid() + " CREATED_NOTIF_OID: " + createdNotifOid
							+ " MESSAGE_OID: " + spin.getAsString("MESSAGE_OID"));

					fo.setFopType(FOP_TYPE_CANCEL);
					fo.setCancMsgIdOid(msgIdOid);
					DVPEUtil.insertLog(msgIdOid, fo, DVPEConstants.OP_STAT_IP);
					session.update(fo);
				}
				else if (StringUtils.equals(fo.getFopType(), FOP_TYPE_MATCH) || StringUtils.equals(fo.getFopType(), FOP_TYPE_TCMB_WAITING)) {

					FopMatchedOrder fmo = DVPEUtil.getFopMatchedOrder(fo.getObjid());
					Instruction instruction = (Instruction) session.get(Instruction.class, fmo.getInstructionOid());
					InstructionCode instCode = (InstructionCode) session.get(InstructionCode.class, instruction.getInstCodeOid());
					isInstructionCodeESBLK = KSPConstants.SARTLI_VIRMAN_ESLESTIRME_BLOKAJ_TALIMATI.equals(instCode.getInstCode());

					if (isInstructionCodeESBLK && !instruction.getInstStat().equals("OK")) {
						FopOrder otherFo = null;
						if (fmo.getFopOrderOid().equals(fo.getObjid()))
							otherFo = (FopOrder) session.get(FopOrder.class, fmo.getFopMatchedOrderOid());
						else
							otherFo = (FopOrder) session.get(FopOrder.class, fmo.getFopOrderOid());

						fo.setFopType(FOP_TYPE_CANCEL);
						fo.setCancMsgIdOid(msgIdOid);
						otherFo.setCancMsgIdOid(msgIdOid);
						otherFo.setFopType(FOP_TYPE_UNMATCH);
						DVPEUtil.insertLog(msgIdOid, fo, DVPEConstants.OP_STAT_IP);
						DVPEUtil.insertLog(msgIdOid, otherFo, DVPEConstants.OP_STAT_IP);
						fmo.setReasonCode(KSPConstants.IPTAL);
						fmo.setUpdateDate(new MKKDateTime().getDateTime());

						DVPContract dvpContract = (DVPContract) session.get(DVPContract.class, fmo.getDvpContractOid());
						dvpContract.setDvpOpStat(KSPConstants.OP_STAT_IPTAL);
						dvpContract.setUpdateMsgIdOid(msgIdOid);
						instruction.setInstStatWithLog(spin.getAsString("MESSAGE_OID"), KSPConstants.TUMU_IPTAL);

						session.update(fo);
						session.update(fmo);
						session.update(dvpContract);
						session.update(instruction);


						SP spMT548CancelNotif = new SP();
						spMT548CancelNotif.putAll(spin);
						spMT548CancelNotif.put("FOP_ORDER_OID", fo.getObjid());
						spMT548CancelNotif.put("FOP_NOTIF_MEMBER_ID", sellerMbrId);
						spMT548CancelNotif.put("FOP_MT548_MEMBER_ID", DVPEUtil.getMbrBicCode(sellerMbrIdOid, BIC_CODE_CENTER));
						spMT548CancelNotif.put("PURPOSE", DVPEConstants.FOP_PURPOSE_MT548_CANCEL_SVE);
						spMT548CancelNotif.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
						spMT548CancelNotif.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
						if (spMT548CancelNotif.existsKey("MSG_FUNCTION_OID"))
							spMT548CancelNotif.remove("MSG_FUNCTION_OID");
						spMT548CancelNotif.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
						spMT548CancelNotif = ServiceExecuter.execute(spMT548CancelNotif);
						createdNotifOid = spMT548CancelNotif.getAsString("NOTIFICATION_OID");
						MkkLogger.log(MkkLevel.INFO, "SVE12, FOP_ORDER_OID: " + fo.getObjid() + " CREATED_NOTIF_OID: " + createdNotifOid
								+ " MESSAGE_OID: " + spin.getAsString("MESSAGE_OID"));

						SP spMT548UnmatchNotif = new SP();
						spMT548UnmatchNotif.putAll(spin);
						spMT548UnmatchNotif.put("FOP_ORDER_OID", otherFo.getObjid());
						spMT548UnmatchNotif.put("FOP_NOTIF_MEMBER_ID", buyerMbrId);
						spMT548UnmatchNotif.put("FOP_MT548_MEMBER_ID", DVPEUtil.getMbrBicCode(buyerMbrIdOid, BIC_CODE_CENTER));
						spMT548UnmatchNotif.put("MSG_REF", otherFo.getFopMsgRef());
						spMT548UnmatchNotif.put("RELATED_MSG_REF", fo.getFopMsgRef());
						spMT548UnmatchNotif.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
						spMT548UnmatchNotif.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
						spMT548UnmatchNotif.put("PURPOSE", DVPEConstants.PURPOSE_MT548_UNMATCH_SVE);
						spMT548UnmatchNotif.put("FOP_TYPE_FOR_REASON_CODE", FOP_TYPE_MATCH);
						if (spMT548UnmatchNotif.existsKey("MSG_FUNCTION_OID"))
							spMT548UnmatchNotif.remove("MSG_FUNCTION_OID");
						spMT548UnmatchNotif.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
						spMT548UnmatchNotif = ServiceExecuter.execute(spMT548UnmatchNotif);
						createdNotifOid = spMT548UnmatchNotif.getAsString("NOTIFICATION_OID");
						MkkLogger.log(MkkLevel.INFO, "SVE12, FOP_ORDER_OID: " + otherFo.getObjid() + " CREATED_NOTIF_OID: " + createdNotifOid
								+ " MESSAGE_OID: " + spin.getAsString("MESSAGE_OID"));
						if (otherFo.getUnmatchedNotif().equals(FOP_UNMATCHED_NOTIF_00))
							otherFo.setUnmatchedNotif(FOP_UNMATCHED_NOTIF_01);

						session.update(otherFo);
						session.flush();
					}
					else if (isInstructionCodeESBLK && instruction.getInstStat().equals("OK")) {
						EMKTGiden giden = null;
						String sozlesmeNumarasi = ((DVPContract) session.get(DVPContract.class, fmo.getDvpContractOid())).getDvpContractNo()
								.toString();
						Query<?> queryFMO = session
								.createQuery("select emktGiden from EMKTGiden emktGiden where emktGiden.svSozlesmeNo = :dvpContractNo ");
						queryFMO.setParameter("dvpContractNo", sozlesmeNumarasi);
						if (queryFMO.list().size() > 0) {
							giden = (EMKTGiden) queryFMO.list().get(0);
						}

						SP emktGidenSp = new SP();
						emktGidenSp.setServiceName(MksServiceEnum.EMKT_PUT_SP_TO_EMKTGIDEN);
						emktGidenSp.put("GONDEREN_SUBE_KODU", KSPConstants.MKK_MERKEZ_SUBE_KODU);
						emktGidenSp.put("GONDEREN_KATILIMCI_KODU", KSPConstants.MKK_BANK_CODE);
						emktGidenSp.put("ALAN_KATILIMCI_KODU", KSPConstants.TCMB_BANK_CODE);
						emktGidenSp.put("ONCELIK", "2");
						emktGidenSp.put("MESAJ_KODU", KSPConstants.MesajKodu_EmktKiymetSatisİptalİslemi);
						emktGidenSp.put("MESAJ_OID", spin.getAsString("MESSAGE_OID"));
						emktGidenSp.put("STATE", KSPConstants.ORDER_STATUE_ENTER);
						emktGidenSp.put("SV_SOZLESME_NO", sozlesmeNumarasi);
						SP servisParametreSp = new SP();
						servisParametreSp.put("ISLEM_TURU", KSPConstants.MesajKodu_EmktKiymetSatisİptalİslemi);
						servisParametreSp.put("GONDEREN_SUBE_KODU", KSPConstants.MKK_MERKEZ_SUBE_KODU);
						servisParametreSp.put("GONDEREN_KATILIMCI_KODU", KSPConstants.MKK_BANK_CODE);
						servisParametreSp.put("ALAN_KATILIMCI_KODU", KSPConstants.TCMB_BANK_CODE);
						servisParametreSp.put("ONCELIK", "2");
						servisParametreSp.put("SATIS_ISLEM_NUMARASI", KSPConstants.MKK_BANK_CODE + (null != giden ? giden.getSorguNumarasi() : ""));
						emktGidenSp.put("SERVIS_PARAMETRE", servisParametreSp);
						ServiceExecuter.execute(emktGidenSp);
						fo.setFopType(FOP_TYPE_X);
						session.update(fo);
						session.flush();
					}
				}
			}
			session.flush();
		}
		catch (KSPException e) {
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * SVE12_CANCEL
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SVE12_CANCEL)
	public SP processCancel(SP spin) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		String msgIdOid = "";
		BigDecimal orderIndex = spin.get("ORDER_INDEX").toBigDecimal();

		try {
			session = HibernateUtil.getSession();
			msgIdOid = spin.getAsString("MESSAGE_OID");
			String foeObjid = spin.getAsString("OBJID");
			FopOrderEntry foe = (FopOrderEntry) session.get(FopOrderEntry.class, foeObjid);
			String islemTipi = spin.getAsString("ISLEM_TIPI");

			SP privilage = new SP();
			privilage.put("USER_CODE", spin.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spin.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", spin.getAsString("PURPOSE"));
			privilage.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
			DVPEUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (StringUtils.equals(islemTipi, DVPEConstants.OP_STAT_NEW_ENTRY)) {
				if (!StringUtils.equals(DVPEConstants.OP_STAT_NEW_ENTRY, foe.getOpStat()))
					throw new KSPException(ErrorConstants.KTE11_errorCode, "Giriş durumunda kayıt olmalıdır.");
			}
			else if (StringUtils.equals(islemTipi, DVPEConstants.OP_STAT_CANCEL_ENTRY)) {
				if (!StringUtils.equals(DVPEConstants.OP_STAT_CANCEL_ENTRY, foe.getOpStat()))
					throw new KSPException(ErrorConstants.KTE13_errorCode, " İptal Giriş durumunda kayıt olmalıdır.");
			}
			foe.setAcceptMsgIdOid(msgIdOid);
			foe.setOpStat(DVPEConstants.OP_STAT_CANCEL);
			session.update(foe);
			session.flush();
			DVPEUtil.call_NOTIFICATION(spin,
					orderIndex.toString(),
					ErrorConstants._0000_errorCode, "");
		}
		catch (KSPException e) {
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	public static FopOrder insertOrUpdateFopOrder(FopOrderEntry foe, String msgIdOid, SP spin, String msgChannel) throws KSPException {

		FopOrder fo = null;
		try {
			Session session = HibernateUtil.getSession();
			if (StringUtils.equals(msgChannel, FOP_MSG_CHANNEL_SCREEN)) {
				fo = new FopOrder();
				Message msg = (Message) session.get(Message.class, foe.getAcceptMsgIdOid());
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
				fo.setSwiftTransType(SWIFT_TRANS_TYPE_TRAD);
				fo.setCurrCodeOid(foe.getCurrCodeOid());
				fo.setCashAmount(foe.getCashAmount());
				fo.setTlrnFlag(foe.getTlrnFlag());
				fo.setExpl(foe.getExpl());
				fo.setSveDtlOid(foe.getSveDtlOid());
				fo.setMsgIdOid(msgIdOid);
				fo.setSwiftProcessRef(PROCESS_TYPE_FOP + DVPEUtil.getNewRef(SEQ_SWIFT_PROCESS_REF));

			}
			else if (StringUtils.equals(msgChannel, FOP_MSG_CHANNEL_MOM)) {

				if (spin.existsAndNotBlank("CANCEL_REJECT")) {
					fo = new FopOrder();
					fo.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(spin.getAsString("ERROR_CODE")).getObjid());
					fo.setRelFopMsgRef(spin.getAsString("CANCEL_ID"));
					fo.setFopMsgRef(spin.getAsString("CANCEL_ID"));
					fo.setUnmatchedNotif(FOP_SETTLED_NOTIF_00);
					fo.setFopType(FOP_TYPE_REJECTED);
					fo.setMsgChannel(String.valueOf(BaseConstants.CHANNEL_MOM));
					fo.setSenderBicCode(spin.getAsString("SENDER_BIC_CODE"));
					fo.setSwiftProcessRef(PROCESS_TYPE_FOP + DVPEUtil.getNewRef(SEQ_SWIFT_PROCESS_REF));
					fo.setFopMsgType(StringUtils.equals(XML_MSG_FUNCTION_RECE, spin.getAsString("FOP_MSG_FUNCTION")) ? FOP_MSG_TYPE_BUYER
							: FOP_MSG_TYPE_SELLER);
					fo.setIntExtFlag(FOP_SVE_FLAG);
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
					String valorTarihi = spin.getAsString("VALOR_TARIHI");
					String alisTarihi = spin.getAsString("ALIS_TARIHI");
					String islemTarihi = spin.getAsString("ISLEM_TARIHI");
					String emktUye = spin.getAsString("EMKT_UYE");
					String emktHesap = spin.getAsString("EMKT_HESAP");
					String emktSube = spin.getAsString("EMKT_SUBE");
					String emktDepo = spin.getAsString("EMKT_DEPO");
					String transferNedeni = spin.getAsString("TRANSFER_NEDENI");
					String transferNedenKodu = spin.getAsString("TRANSFER_NEDEN_KODU");
					String senderBicCode = spin.getAsString("SENDER_BIC_CODE");
					String gondAdSoyadUnvan = spin.getAsString("GOND_AD_SOYAD_UNVAN");
					String gondTcknVknAdres = spin.getAsString("GOND_TCKN_VKN_ADRES");
					String settlAmount = spin.getAsString("TRANSFER_TUTAR");
					String settlAmtCurCode = spin.getAsString("PARA_BIRIMI");
					String tlrnFlag = spin.getAsString("TLRN_FLAG");
					String explain = spin.getAsString("EXPLAIN");

					int minValorDayCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("FOP_MIN_VALOR_DAY_COUNT", "30").getKeyValue());
					String serbSubAccOid = DVPEUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

					String sdrMemberOid = DVPEUtil.call_ACCOUNT_GET_MEMBER(gonderenUye, "").getAsString("MBR_OID");
					String rcvMemberOid = DVPEUtil.call_ACCOUNT_GET_MEMBER(alanUye, "").getAsString("MBR_OID");
					String addDefCodeOid = DVPEUtil.getAddDefOid(ekTanim);
					String senderAccOid = gonderenUye != null ? DVPEUtil.call_ACCOUNT_GET_MBRID_ACCNO(gonderenUye, gonderenHesap) : "";
					String receiverAccOid = alanUye != null ? DVPEUtil.call_ACCOUNT_GET_MBRID_ACCNO(alanUye, alanHesap) : null;

					fo = new FopOrder();
					fo.setAddDefCodeOid(addDefCodeOid);
					fo.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());
					fo.setFopMsgType(islemTipi);
					fo.setIsinMicOid((DVPEUtil.getIsinMicOid(isin, "").existsKey("ISIN_MIC_OID"))
							? DVPEUtil.getIsinMicOid(isin, "").getAsString("ISIN_MIC_OID") : "");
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
					fo.setSwiftProcessRef(PROCESS_TYPE_FOP + DVPEUtil.getNewRef(SEQ_SWIFT_PROCESS_REF));
					fo.setIntExtFlag(FOP_SVE_FLAG);
					fo.setUnmatchedNotif(FOP_SETTLED_NOTIF_00);
					fo.setLatestExpiryDate(MKKDateTimeUtil.parseMKKDateFormattedString(MKKDateTimeUtil.addDays(new MKKDateTime(valorTarihi), minValorDayCount).toString()));
					fo.setPieceTransfer(parcali.equals("1") ? FOP_CONSTANT_YES : FOP_CONSTANT_NO);
					fo.setExpl(explain);
					fo.setTlrnFlag(tlrnFlag);
					fo.setCashAmount(new BigDecimal(settlAmount));
					fo.setCurrCodeOid(DVPEUtil.getCurrencyObjid(settlAmtCurCode));

					if (spin.existsAndNotBlank("ERROR_CODE")) {
						ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(spin.getAsString("ERROR_CODE"));
						fo.setErrorCodeOid(errorCode.getObjid());
						fo.setFopType(FOP_TYPE_REJECTED);
					}

					if (StringUtils.isNotEmpty(emktUye) && StringUtils.isNotEmpty(emktSube) && StringUtils.isNotEmpty(emktDepo)) {
						Member member = null;
						if (StringUtils.equals(islemTipi, DVPEConstants.PROCESS_TYPE_SELLER)) {
							member = (Member) session.get(Member.class, sdrMemberOid);
						}
						else
							member = (Member) session.get(Member.class, rcvMemberOid);
						SVEDetail sveDetail = new SVEDetail();
						sveDetail.setEmktMbrOid(DVPEUtil.call_GET_BANK(emktUye, "").getAsString("BANK_OID"));
						sveDetail.setEmktAcc(emktHesap);
						sveDetail.setEmktBrncOid(DVPEUtil.call_GET_BANK_BRANCH(emktUye, emktSube));
						sveDetail.setEmktDepoId(emktDepo);
						sveDetail.setCorrBankBranch(member.getCorrBankBranch());
						sveDetail.setCorrBankAcc(member.getCorrBankAcc());
						sveDetail.setCorrBankMbr(member.getCorrBankMbr());
						session.save(sveDetail);
						fo.setSveDtlOid(sveDetail.getObjid());
					}
				}
			}
			session.saveOrUpdate(fo);
			session.flush();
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
	 * SVE_PROCESS_FOP_ORDER_WS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SVE_PROCESS_FOP_ORDER_WS)
	public SP processFopOrderFromWS(SP spin) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		FopOrder fo = null;
		String msgIdOid = "";
		String excCode = "";
		boolean isInstructionCodeESBLK = false;
		BigDecimal orderIndex = spin.get("ORDER_INDEX").toBigDecimal();

		try {

			session = HibernateUtil.getSession();
			msgIdOid = spin.getAsString("MESSAGE_OID");
			String islemTipi = spin.getAsString("ISLEM_TIPI");
			SP privilage = new SP();
			privilage.put("USER_CODE", spin.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spin.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", spin.getAsString("PURPOSE"));
			privilage.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
			DVPEUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (StringUtils.equals(islemTipi, DVPEConstants.OP_STAT_GR)) {

				try {

					validateSVE12WSEnteryMessage(spin);
					SVE10.validate(spin);
					fo = insertOrUpdateFopOrder(null, msgIdOid, spin, FOP_MSG_CHANNEL_MOM);
					DVPEUtil.insertLog(msgIdOid, fo, DVPEConstants.OP_STAT_ON);

				}
				catch (Exception e) {

					excCode = (e instanceof KSPException) ? ((KSPException) e).getCode() : e.getMessage();
					MkkLogger.log(MkkLevel.WARN, null, e);
					spin.put("ERROR_CODE", (e instanceof KSPException) ? ((KSPException) e).getCode() : new KSPException(e).getCode());
					spin.put("ERROR_DESC", e.getMessage());
					fo = insertOrUpdateFopOrder(null, msgIdOid, spin, FOP_MSG_CHANNEL_MOM);
					spin.put("FOP_ORDER_OID", fo.getObjid());
					spin.put("PURPOSE", DVPEConstants.FOP_PURPOSE_MT548_REJECT_SVE);
					spin.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
					spin.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
					spin.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
					ServiceExecuter.execute(spin);
				}

			}
			else if (StringUtils.equals(islemTipi, DVPEConstants.OP_STAT_IG)) {

				String islemRef = "";

				try {

					String gonderenHesap = spin.getAsString("GONDEREN_HESAP");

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

						String sellerMbrIdOid = "";
						String buyerMbrIdOid = "";

						if (StringUtils.equals(fo.getFopMsgType(), FOP_MSG_TYPE_SELLER)) {
							sellerMbrIdOid = fo.getSdrMbrIdOid();
							buyerMbrIdOid = fo.getRcvMbrIdOid();
						}
						else {
							sellerMbrIdOid = fo.getRcvMbrIdOid();
							buyerMbrIdOid = fo.getSdrMbrIdOid();
						}

						String sellerMbrId = CacheHelper.getCacheByOid(sellerMbrIdOid, Member.class).getMbrId();
						String buyerMbrId = CacheHelper.getCacheByOid(buyerMbrIdOid, Member.class).getMbrId();

						validateSVE12WSCancelMessage(spin, fo, gonderenHesap, sellerMbrIdOid, islemRef);

						if (StringUtils.equals(fo.getFopType(), FOP_TYPE_UNMATCH)) {

							SP spMT548Notif = new SP();
							spMT548Notif.putAll(spin);
							spMT548Notif.put("PURPOSE", DVPEConstants.FOP_PURPOSE_MT548_CANCEL_SVE);
							spMT548Notif.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
							spMT548Notif.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
							spMT548Notif.put("FOP_ORDER_OID", fo.getObjid());
							spMT548Notif.put("FOP_NOTIF_MEMBER_ID", sellerMbrId);
							spMT548Notif.put("FOP_MT548_MEMBER_ID", DVPEUtil.getMbrBicCode(sellerMbrIdOid, BIC_CODE_CENTER));
							if (spMT548Notif.existsKey("MSG_FUNCTION_OID"))
								spMT548Notif.remove("MSG_FUNCTION_OID");
							spMT548Notif.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
							ServiceExecuter.execute(spMT548Notif);

							fo.setFopType(FOP_TYPE_CANCEL);
							fo.setCancMsgIdOid(msgIdOid);
							fo.setRelFopMsgRef(islemRef);
							DVPEUtil.insertLog(msgIdOid, fo, DVPEConstants.OP_STAT_IP);
							session.update(fo);
						}
						else if (StringUtils.equals(fo.getFopType(), FOP_TYPE_MATCH) || StringUtils.equals(fo.getFopType(), FOP_TYPE_TCMB_WAITING)) {

							FopMatchedOrder fmo = DVPEUtil.getFopMatchedOrder(fo.getObjid());
							Instruction instruction = (Instruction) session.get(Instruction.class, fmo.getInstructionOid());
							InstructionCode instCode = (InstructionCode) session.get(InstructionCode.class, instruction.getInstCodeOid());
							isInstructionCodeESBLK = KSPConstants.SARTLI_VIRMAN_ESLESTIRME_BLOKAJ_TALIMATI.equals(instCode.getInstCode());

							if (isInstructionCodeESBLK && !instruction.getInstStat().equals("OK")) {

								FopOrder otherFo = null;
								if (fmo.getFopOrderOid().equals(fo.getObjid()))
									otherFo = (FopOrder) session.get(FopOrder.class, fmo.getFopMatchedOrderOid());
								else
									otherFo = (FopOrder) session.get(FopOrder.class, fmo.getFopOrderOid());

								fo.setFopType(FOP_TYPE_CANCEL);
								fo.setCancMsgIdOid(msgIdOid);
								fo.setRelFopMsgRef(islemRef);
								otherFo.setCancMsgIdOid(msgIdOid);
								otherFo.setFopType(FOP_TYPE_UNMATCH);
								DVPEUtil.insertLog(msgIdOid, fo, DVPEConstants.OP_STAT_IP);
								DVPEUtil.insertLog(msgIdOid, otherFo, DVPEConstants.OP_STAT_IP);
								fmo.setReasonCode(KSPConstants.IPTAL);
								fmo.setUpdateDate(new MKKDateTime().getDateTime());

								DVPContract dvpContract = (DVPContract) session.get(DVPContract.class, fmo.getDvpContractOid());
								dvpContract.setDvpOpStat(KSPConstants.OP_STAT_IPTAL);
								dvpContract.setUpdateMsgIdOid(msgIdOid);
								instruction.setInstStatWithLog(spin.getAsString("MESSAGE_OID"), KSPConstants.TUMU_IPTAL);

								SP spMT548CancelNotif = new SP();
								spMT548CancelNotif.putAll(spin);
								spMT548CancelNotif.put("FOP_ORDER_OID", fo.getObjid());
								spMT548CancelNotif.put("FOP_NOTIF_MEMBER_ID", sellerMbrId);
								spMT548CancelNotif.put("FOP_MT548_MEMBER_ID", DVPEUtil.getMbrBicCode(sellerMbrIdOid, BIC_CODE_CENTER));
								spMT548CancelNotif.put("PURPOSE", DVPEConstants.FOP_PURPOSE_MT548_CANCEL_SVE);
								spMT548CancelNotif.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
								spMT548CancelNotif.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
								if (spMT548CancelNotif.existsKey("MSG_FUNCTION_OID"))
									spMT548CancelNotif.remove("MSG_FUNCTION_OID");
								spMT548CancelNotif.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
								ServiceExecuter.execute(spMT548CancelNotif);

								SP spMT548UnmatchNotif = new SP();
								spMT548UnmatchNotif.putAll(spin);
								spMT548UnmatchNotif.put("FOP_ORDER_OID", otherFo.getObjid());
								spMT548UnmatchNotif.put("FOP_NOTIF_MEMBER_ID", buyerMbrId);
								spMT548UnmatchNotif.put("FOP_MT548_MEMBER_ID", DVPEUtil.getMbrBicCode(buyerMbrIdOid, BIC_CODE_CENTER));
								spMT548UnmatchNotif.put("MSG_REF", otherFo.getFopMsgRef());
								spMT548UnmatchNotif.put("RELATED_MSG_REF", fo.getFopMsgRef());
								spMT548UnmatchNotif.put("PURPOSE", DVPEConstants.PURPOSE_MT548_UNMATCH_SVE);
								spMT548UnmatchNotif.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
								spMT548UnmatchNotif.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
								spMT548UnmatchNotif.put("FOP_TYPE_FOR_REASON_CODE", FOP_TYPE_MATCH);
								if (spMT548UnmatchNotif.existsKey("MSG_FUNCTION_OID"))
									spMT548UnmatchNotif.remove("MSG_FUNCTION_OID");
								spMT548UnmatchNotif.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
								ServiceExecuter.execute(spMT548UnmatchNotif);
								otherFo.setUnmatchedNotif(FOP_MATCHED_NOTIF_01);

								session.update(dvpContract);
								session.update(otherFo);
								session.update(fo);
								session.update(instruction);
							}
							else if (isInstructionCodeESBLK && instruction.getInstStat().equals("OK")) {

								EMKTGiden giden = null;
								String sozlesmeNumarasi = ((DVPContract) session.get(DVPContract.class, fmo.getDvpContractOid())).getDvpContractNo()
										.toString();

								Query<?> queryFMO = session
										.createQuery("select emktGiden from EMKTGiden emktGiden where emktGiden.svSozlesmeNo = :dvpContractNo ");
								queryFMO.setParameter("dvpContractNo", sozlesmeNumarasi);

								if (queryFMO.list().size() > 0) {
									giden = (EMKTGiden) queryFMO.list().get(0);
								}

								SP emktGidenSp = new SP();
								emktGidenSp.setServiceName(MksServiceEnum.EMKT_PUT_SP_TO_EMKTGIDEN);
								emktGidenSp.put("GONDEREN_SUBE_KODU", KSPConstants.MKK_MERKEZ_SUBE_KODU);
								emktGidenSp.put("GONDEREN_KATILIMCI_KODU", KSPConstants.MKK_BANK_CODE);
								emktGidenSp.put("ALAN_KATILIMCI_KODU", KSPConstants.TCMB_BANK_CODE);
								emktGidenSp.put("ONCELIK", "2");
								emktGidenSp.put("MESAJ_KODU", KSPConstants.MesajKodu_EmktKiymetSatisİptalİslemi);
								emktGidenSp.put("MESAJ_OID", spin.getAsString("MESSAGE_OID"));
								emktGidenSp.put("STATE", KSPConstants.ORDER_STATUE_ENTER);
								emktGidenSp.put("SV_SOZLESME_NO", sozlesmeNumarasi);
								SP servisParametreSp = new SP();
								servisParametreSp.put("ISLEM_TURU", KSPConstants.MesajKodu_EmktKiymetSatisİptalİslemi);
								servisParametreSp.put("GONDEREN_SUBE_KODU", KSPConstants.MKK_MERKEZ_SUBE_KODU);
								servisParametreSp.put("GONDEREN_KATILIMCI_KODU", KSPConstants.MKK_BANK_CODE);
								servisParametreSp.put("ALAN_KATILIMCI_KODU", KSPConstants.TCMB_BANK_CODE);
								servisParametreSp.put("ONCELIK", "2");
								servisParametreSp.put("SATIS_ISLEM_NUMARASI",
										KSPConstants.MKK_BANK_CODE + (null != giden ? giden.getSorguNumarasi() : ""));
								emktGidenSp.put("SERVIS_PARAMETRE", servisParametreSp);
								ServiceExecuter.execute(emktGidenSp);
								fo.setFopType(FOP_TYPE_X);
							}
							session.update(fo);
							session.update(fmo);
							session.flush();
						}
					}
					else
						throw new KSPException(ErrorConstants.KTE09_errorCode, "KTE09");
					session.flush();
				}
				catch (Exception e) {

					excCode = (e instanceof KSPException) ? ((KSPException) e).getCode() : e.getMessage();
					MkkLogger.log(MkkLevel.WARN, null, e);
					spin.put("ERROR_CODE", (e instanceof KSPException) ? ((KSPException) e).getCode() : new KSPException(e).getCode());
					spin.put("ERROR_DESC", e.getMessage());
					spin.put("CANCEL_REJECT", true);
					fo = insertOrUpdateFopOrder(null, msgIdOid, spin, FOP_MSG_CHANNEL_MOM);
					spin.put("FOP_ORDER_OID", fo.getObjid());
					spin.put("PURPOSE", DVPEConstants.FOP_PURPOSE_MT548_CANCEL_REJECT_SVE);
					spin.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
					spin.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
					spin.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
					ServiceExecuter.execute(spin);
				}
			}
			DVPEUtil.call_NOTIFICATION(spin, orderIndex.toString(), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			KSPException kex = new KSPException(e);
			DVPEUtil.call_NOTIFICATION(spin, orderIndex.toString(), kex.getCode(), kex.getMessage());
		}

		if (fo != null) {
			spOut.put("FOPOID", fo.getObjid());
			spOut.put("FOP_ORDER_OID", fo.getObjid());
			spOut.put("FOP_ORDER_MSG_ID_OID", fo.getMsgIdOid());
			spOut.put("FOP_ORDER_ERROR_CODE_OID", fo.getErrorCodeOid());
			spOut.put("FOP_ORDER_SWIFT_PROCESS_REF", fo.getSwiftProcessRef());
		}
		spOut.put("ERROR_CODE", excCode);

		try {
			if (spin.existsKey("SWIFTIN_OBJID")) {

				MkkLogger.log(MkkLevel.INFO,
						"SWIFTIN tablosundan " + spin.getAsString("SWIFTIN_OBJID") + " objidli kayıt işlenirken oluşan FOP_ORDER_OID: "
								+ (spOut.existsKey("FOPOID") ? spOut.getAsString("FOPOID") : "OLUSMADI") + "HATA: "
								+ (spOut.existsAndNotBlank("ERROR_CODE") ? spOut.getAsString("ERROR_CODE") : "YOK"));

				if (spOut.existsAndNotBlank("ERROR_CODE")) {
					if (new KSPException(spOut.getAsString("ERROR_CODE")).getCode().equals(ErrorConstants.SYS0_errorCode))
						throw new KSPException(ErrorConstants.KTE61_errorCode, "FopOrder kaydında hata oluştu. Hata : {0}",
								new String[] { spOut.getAsString("ERROR_CODE") });
					else
						throw new KSPException(spOut.getAsString("ERROR_CODE"), "");
				}

				if (fo != null) {
					fo.setMsgChannel(String.valueOf(BaseConstants.CHANNEL_SWIFT));
					fo.setSenderBicCode(spin.getAsString("SWIFTIN_SENDER_BIC"));
					fo.setFopMessageLob(HibernateUtil.stringToClob(spin.getAsString("SWIFTIN_MSG_BODY_MT")));
					session.update(fo);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	private static SP validateSVE12WSCancelMessage(SP spin, FopOrder fo, String gonderenHesap, String mbrIdOid, String islemRef) throws KSPException {

		String fopMsgType = spin.getAsString("HEADER_MSG_TYPE");
		String fopMsgFunction = spin.getAsString("FOP_MSG_FUNCTION");
		String senderBicCode = spin.getAsString("SENDER_BIC_CODE");
		String gonderenUye = spin.getAsString("GONDEREN_UYE");

		if (DVPEUtil.isRefUsed(islemRef))
			throw new KSPException(ErrorConstants.KTE03_errorCode, "İşlem referansı daha önce kullanılmamış olmalıdır.");

		gonderenUye = DVPEUtil.call_ACCOUNT_GET_MEMBER("", fo.getSdrMbrIdOid()).getAsString("MBR_ID");

		if (StringUtils.isNotBlank(fo.getSdrInvAccOid()))
			gonderenHesap = DVPEUtil.call_ACCOUNT_GET_MBR_ACCNO(gonderenUye, fo.getSdrInvAccOid());

		String alanUye = DVPEUtil.call_ACCOUNT_GET_MEMBER("", fo.getRcvMbrIdOid()).getAsString("MBR_ID");
		String alanHesap = DVPEUtil.call_ACCOUNT_GET_MBR_ACCNO(alanUye, fo.getRcvInvAccOid());

		if (fopMsgType.equals(MSG_TYPE_541) && !fopMsgFunction.equals(XML_MSG_FUNCTION_RECE)) {
			throw new KSPException(ErrorConstants.KTE44_errorCode, "KTE44");
		}
		else if (fopMsgType.equals(MSG_TYPE_543) && !fopMsgFunction.equals(XML_MSG_FUNCTION_DELI)) {
			throw new KSPException(ErrorConstants.KTE44_errorCode, "KTE44");
		}
		else if (!fopMsgType.equals(MSG_TYPE_541) && !fopMsgType.equals(MSG_TYPE_543)) {
			throw new KSPException(ErrorConstants.KTE44_errorCode, "KTE44");
		}

		if (fopMsgType.equals(MSG_TYPE_541) && StringUtils.equals(fo.getFopMsgType(), FOP_MSG_TYPE_SELLER)) {
			throw new KSPException(ErrorConstants.KTE46_errorCode, "KTE46");
		}
		else if (fopMsgType.equals(MSG_TYPE_543) && StringUtils.equals(fo.getFopMsgType(), FOP_MSG_TYPE_BUYER)) {
			throw new KSPException(ErrorConstants.KTE46_errorCode, "KTE46");
		}

		if (!DVPEUtil.isBicCodeConsistentWithMbrId(mbrIdOid, senderBicCode))
			throw new KSPException(ErrorConstants.KTE45_errorCode, "KTE45");

		/**
		 * Gönderen Üye Geçerlilik Kontrolü yapılır.
		 */
		SP senderMemberValidSP = new SP();
		SP senderMemberValidSPout = null;
		senderMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
		senderMemberValidSP.put("MEMBER_ID", gonderenUye);
		senderMemberValidSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
		senderMemberValidSP.put("MSG_TYPE", spin.getAsString("TYPE"));
		senderMemberValidSP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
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
			senderAccountSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			senderAccountSP.put("MSG_TYPE", spin.getAsString("TYPE"));
			senderAccountSP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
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
		receiverMemberValidSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
		receiverMemberValidSP.put("MSG_TYPE", spin.getAsString("TYPE"));
		receiverMemberValidSP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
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
		receiverAccountSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
		receiverAccountSP.put("MSG_TYPE", spin.getAsString("TYPE"));
		receiverAccountSP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
		receiverAccountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
		receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
		receiverAccountSP.putAll(receiverAccountSPout);

		/**
		 * iptal edilmek istenen talimatın tamamı gerçekleşmemiş olmalıdır. Hata Kodu="KTE23"
		 */
		SP instSP = DVPEUtil.getExecutedAmountOfInst(fo.getObjid(), EMKT_SARTLI_VIRMAN);
		if (instSP.existsAndNotEmpty("EXECUTED")) {
			if (instSP.getAsString("EXECUTED").equals("ALL"))
				throw new KSPException(ErrorConstants.KTE23_errorCode, "İptal edilmek istenen talimatın tamamı gerçekleşmemiş olmalıdır.");
		}
		return instSP;
	}

	private static void validateSVE12WSEnteryMessage(SP spin) throws KSPException {

		String settlAmount = spin.getAsString("TRANSFER_TUTAR");
		String settlAmtCurCode = spin.getAsString("PARA_BIRIMI");
		String transReasonCode = spin.getAsString("TRANSFER_NEDEN_KODU");
		String transReason = spin.getAsString("TRANSFER_NEDENI");
		String islemRef = spin.getAsString("ISLEM_REF");
		String parcali = spin.getAsString("PARCALI");
		BigDecimal adet = spin.get("ADET").toBigDecimal();
		String takasYeri = spin.getAsString("TAKAS_YERI");
		String gonderenUye = spin.getAsString("GONDEREN_UYE");
		String gonderenHesap = spin.getAsString("GONDEREN_HESAP");
		String alanUye = spin.getAsString("ALAN_UYE");
		String alanHesap = spin.getAsString("ALAN_HESAP");
		String senderBicCode = spin.getAsString("SENDER_BIC_CODE");
		String gonderimAlim = spin.getAsString("GONDERIM_ALIM");
		String fopMsgType = spin.getAsString("HEADER_MSG_TYPE");
		String fopMsgFunction = spin.getAsString("FOP_MSG_FUNCTION");
		String hesapNo = spin.getAsString("HESAP_NO");

		if ((StringUtils.equals(XML_MSG_FUNCTION_DELI, fopMsgFunction) && (fopMsgType.equals(MSG_TYPE_541) || fopMsgType.equals(MSG_TYPE_543)))
				&& (StringUtils.isEmpty(gonderenUye) || StringUtils.isEmpty(gonderenHesap) || StringUtils.isEmpty(alanUye)
						|| StringUtils.isEmpty(alanHesap))) {
			throw new KSPException(ErrorConstants.KTE18_errorCode, "Güncelleme Giriş durumunda kayıt olmalıdır.");
		}
		else if ((StringUtils.equals(XML_MSG_FUNCTION_RECE, fopMsgFunction) && (fopMsgType.equals(MSG_TYPE_541) || fopMsgType.equals(MSG_TYPE_543)))
				&& (StringUtils.isEmpty(gonderenUye) || StringUtils.isEmpty(alanUye) || StringUtils.isEmpty(alanHesap))) {
			throw new KSPException(ErrorConstants.KTE19_errorCode, "Güncelleme Giriş durumunda kayıt olmalıdır.");
		}

		if (gonderenUye.length() > EXPECTED_MBR_ID_LENGTH) {
			gonderenUye = DVPEUtil.getMbrIdByBicCode(gonderenUye, BIC_CODE_BRANCH);
			spin.put("GONDEREN_UYE", gonderenUye);
		}

		if (alanUye.length() > EXPECTED_MBR_ID_LENGTH) {
			alanUye = DVPEUtil.getMbrIdByBicCode(alanUye, BIC_CODE_BRANCH);
			spin.put("ALAN_UYE", alanUye);
		}

		if (StringUtils.isNotBlank(settlAmount)) {
			if (!SETTL_AMT_DEFAULT_CURRENCY.equals(settlAmtCurCode))
				throw new KSPException(ErrorConstants.KTE33_errorCode, "KTE33");
			if (SETTL_AMT_DEFAULT_AMOUNT.equals(settlAmount))
				throw new KSPException(ErrorConstants.KTE32_errorCode, "KTE32");
		}

		if ((!isTransReasonOdunc(transReason) && !fopMsgType.equals(MSG_TYPE_541)
				&& (SWIFT_TRANS_TYPE_ODUNC_BUYER.equals(transReasonCode) || SWIFT_TRANS_TYPE_ODUNC_SELLER.equals(transReasonCode)))
		        || (isTransReasonOdunc(transReason) && SWIFT_TRANS_TYPE_TRAD.equals(transReasonCode)
						&& !fopMsgType.equals(MSG_TYPE_541)))
			throw new KSPException(ErrorConstants.KTE30_errorCode, "KTE30");

		if (!islemRef.matches("[A-Za-z0-9]{1,16}"))
			throw new KSPException(ErrorConstants.KTE37_errorCode, "KTE37");

		if (!adet.toString().matches("([0-9]{1,11})([.][0-9]{1,3})?"))
			throw new KSPException(ErrorConstants.KTE42_errorCode, "KTE42");

		if (!parcali.matches("[0|1]"))
			throw new KSPException(ErrorConstants.KTE38_errorCode, "KTE38");

		if (!DVPEUtil.isBicCodeExists(takasYeri, DVPEUtil.call_ACCOUNT_GET_MEMBER(KSPConstants.MKK_CODE, "").getAsString("MBR_OID")))

			throw new KSPException(ErrorConstants.KTE39_errorCode, "KTE39");

		if (fopMsgType.equals(MSG_TYPE_541)) {

			if (!fopMsgFunction.equals(XML_MSG_FUNCTION_RECE))
				throw new KSPException(ErrorConstants.KTE44_errorCode, "KTE44");

			if (!hesapNo.equals(alanHesap))
				throw new KSPException(ErrorConstants.KTE47_errorCode, "KTE47");

		}
		else if (fopMsgType.equals(MSG_TYPE_543)) {

			if (!fopMsgFunction.equals(XML_MSG_FUNCTION_DELI))
				throw new KSPException(ErrorConstants.KTE44_errorCode, "KTE44");

			if (!hesapNo.equals(gonderenHesap))
				throw new KSPException(ErrorConstants.KTE47_errorCode, "KTE47");
		}

		if (StringUtils.isBlank(gonderenUye) || StringUtils.isBlank(alanUye))
			throw new KSPException(ErrorConstants.KTE50_errorCode, "KTE50");

		String mbrId = StringUtils.equals(gonderimAlim, FOP_MSG_TYPE_SELLER) ? gonderenUye : alanUye;

		if (!DVPEUtil.isBicCodeConsistentWithMbrId(DVPEUtil.call_ACCOUNT_GET_MEMBER(mbrId, "").getAsString("MBR_OID"), senderBicCode))
			throw new KSPException(ErrorConstants.KTE29_errorCode, "KTE29");

		if (DVPEUtil.isRefUsed(islemRef))
			throw new KSPException(ErrorConstants.KTE03_errorCode, "İşlem referansı daha önce kullanılmamış olmalıdır.");

	}

	private static boolean isTransReasonOdunc(String transReason) {
		return KSPConstants.TRANSFER_REASON_ODUNC.equals(transReason) || KSPConstants.TRANSFER_REASON_ODUNC_IADESI.equals(transReason);
	}
}