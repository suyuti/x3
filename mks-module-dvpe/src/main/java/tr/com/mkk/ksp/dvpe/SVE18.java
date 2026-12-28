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
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.dvpe.internal.DVPEConstants;
import tr.com.mkk.ksp.dvpe.internal.DVPEUtil;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.fop.orm.FopOrderEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.DVPE)
public class SVE18 implements KSPConstants {

	/**
	 * SERVICE_SVE18_CANCEL_FOP
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SVE18_CANCEL_FOP_ENTRY)
	public SP processCancelEntry(SP spin) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String foeObjid = spin.getAsString("OBJID");
			FopOrder fo = session.get(FopOrder.class, foeObjid);

			int minValorDayCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("SVE_MIN_VALOR_DATE", "30").getKeyValue());
			BigDecimal orderIndex = spin.get("ORDER_INDEX").toBigDecimal();
			String gonderenUye = spin.getAsString("GONDEREN_UYE");
			String gonderenHesap = spin.getAsString("GONDEREN_HESAP");
			String alanUye = spin.getAsString("ALAN_UYE");
			String alanHesap = spin.getAsString("ALAN_HESAP");

			SP privilage = new SP();
			privilage.put("USER_CODE", spin.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spin.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", spin.getAsString("PURPOSE"));
			privilage.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
			DVPEUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SVE18.validate(spin);

			if (fo.getFopType().equals(FOP_TYPE_MATCH)) {
				SP instSP = DVPEUtil.getExecutedAmountOfInst(fo.getObjid(), EMKT_SARTLI_VIRMAN);
				if (instSP.existsAndNotEmpty("EXECUTED")) {
					if (instSP.getAsString("EXECUTED").equals("ALL"))
						throw new KSPException(ErrorConstants.KTE23_errorCode, "İptal edilmek istenen talimatın tamamı gerçekleşmemiş olmalıdır.");
				}
			}

			Query<?> query = session.createQuery("select foe from FopOrderEntry foe where foe.fopOrder.objid=:fopOrderOid and foe.opStat='IG' ");
			query.setParameter("fopOrderOid", foeObjid);
			List list = query.list();
			if (list.size() > 0) {
				throw new KSPException(ErrorConstants.SVE11_errorCode, "İptal edilmek istenen talimata ait IG durumunda aktif kayıt bulunmamalıdır.");
			}

			/**
			 * FOP_ORDER_ENTRY ve SVE_DTLS tabloları yaratılır.
			 */
			FopOrderEntry foe = new FopOrderEntry();
			foe.setAddDefCodeOid(DVPEUtil.getAddDefOid(spin.getAsString("EK_TANIM")));
			foe.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());
			foe.setFopMsgType(spin.getAsString("GONDERIM_ALIM"));
			foe.setMsgChannel(spin.getAsString("MSG_CHANNEL"));
			foe.setOrderSeqNo(spin.getAsString("ORDER_INDEX"));
			foe.setSdrInvTaxNo(spin.getAsString("VERGI_NO"));
			foe.setSdrMbrIdOid(DVPEUtil.call_ACCOUNT_GET_MEMBER(gonderenUye, "").getAsString("MBR_OID"));
			foe.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
			foe.setOpStat(DVPEConstants.OP_STAT_IG);
			foe.setTransferAmount(spin.get("ADET").toBigDecimal());
			foe.setCurrCodeOid(spin.getAsString("PARA_BIRIMI_OID"));
			foe.setExpl(spin.getAsString("ACIKLAMA"));
			foe.setCashAmount(spin.get("TUTAR").toBigDecimal());
			foe.setTlrnFlag(spin.getAsString("KUSURAT_FARK_KABUL"));
			foe.setFopMsgRef(fo.getFopMsgRef());
			foe.setIntExtFlag(FOP_SVE_FLAG);
			foe.setRcvInvAccOid(DVPEUtil.call_ACCOUNT_GET_MBRID_ACCNO(alanUye, alanHesap));
			foe.setRcvInvSubAccOid(DVPEUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid"));
			foe.setRcvMbrIdOid(DVPEUtil.call_ACCOUNT_GET_MEMBER(alanUye, "").getAsString("MBR_OID"));
			foe.setSdrInvAccOid(DVPEUtil.call_ACCOUNT_GET_MBRID_ACCNO(gonderenUye, gonderenHesap));
			foe.setSdrInvSubAccOid(DVPEUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid"));
			if (StringUtils.isNotBlank(spin.getAsString("VALOR_TARIHI"))) {
				MKKDateTime expiryDate = MKKDateTimeUtil.addDays(new MKKDateTime(spin.getAsString("VALOR_TARIHI")), minValorDayCount);
				foe.setLatestExpiryDate(MKKDateTimeUtil.parseMKKDateFormattedString(expiryDate.toString()));
			}
			if (StringUtils.isNotBlank(spin.getAsString("ALIS_MALIYETI")))
				foe.setPurchasingCost(new BigDecimal(spin.getAsString("ALIS_MALIYETI")));
			if (StringUtils.isNotBlank(spin.getAsString("ALIS_TARIHI")))
				foe.setPurchasingDate(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("ALIS_TARIHI")));

			if (StringUtils.isNotBlank(spin.getAsString("VALOR_TARIHI")))
				foe.setValorDate(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("VALOR_TARIHI")));
			if (StringUtils.isNotBlank(spin.getAsString("VERGI_ORANI")))
				foe.setTaxRate(new BigDecimal(spin.getAsString("VERGI_ORANI")));
			String isinMicOid = "";
			if (DVPEUtil.getIsinMicOid(spin.getAsString("ISIN"), "").existsKey("ISIN_MIC_OID"))
				isinMicOid = DVPEUtil.getIsinMicOid(spin.getAsString("ISIN"), "").getAsString("ISIN_MIC_OID");
			foe.setIsinMicOid(isinMicOid);
			foe.setFopOrder(fo);
			session.save(foe);
			session.flush();

			DVPEUtil.call_NOTIFICATION(spin, orderIndex.toString(), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

			SP privConfirm = new SP();
			privConfirm.put("USER_CODE", spin.getAsString("SENDER"));
			privConfirm.put("MSG_TYPE", spin.getAsString("TYPE"));
			privConfirm.put("MSG_PURPOSE", spin.getAsString("PURPOSE"));
			privConfirm.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));

			try {
				DVPEUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privConfirm);
				SP orderSP = new SP();
				orderSP.putAll(spin);
				orderSP.put("INTEXT_FLAG", DVPEConstants.INT_EXT_FLAG_DVP);
				orderSP.put("OBJID", foe.getObjid());
				orderSP.put("ISLEM_TIPI", DVPEConstants.OP_STAT_IG);
				orderSP.put("AUTOM_CONFIRM", true);
				orderSP.put("FOP_MSG_CHANNEL", FOP_MSG_CHANNEL_SCREEN);
				orderSP.setServiceName(MksServiceEnum.SVE12_APPROVE);
				ServiceExecuter.execute(orderSP);
			}
			catch (KSPException e) {
				if (e.getCode().equals(ErrorConstants.MY04_errorCode) || e.getCode().equals(ErrorConstants.KTE28_errorCode)) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					DVPEUtil.call_NOTIFICATION(spin, spin.existsAndNotBlank("ORDER_INDEX") ? spin.getAsString("ORDER_INDEX") : "0", e.getCode(),
							e.getMessage());
				}
				else {
					throw e;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	public static SP validate(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			String userType = spin.getAsString("SENDER_TYPE");
			String type = spin.getAsString("TYPE");
			String purpose = spin.getAsString("PURPOSE");
			String gonderenUye = spin.getAsString("GONDEREN_UYE");
			String gonderenHesap = spin.getAsString("GONDEREN_HESAP");
			String alanUye = spin.getAsString("ALAN_UYE");
			String alanHesap = spin.getAsString("ALAN_HESAP");

			// Gönderen Üye ve hesap Geçerlilik Kontrolü yapılır.
			SP senderMemberValidSP = new SP();
			SP senderMemberValidSPout = null;
			senderMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			senderMemberValidSP.put("MEMBER_ID", gonderenUye);
			senderMemberValidSP.put("USER_TYPE", userType);
			senderMemberValidSP.put("MSG_TYPE", type);
			senderMemberValidSP.put("MSG_FUNCTION", purpose);
			senderMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);

			if (spin.existsKey("FOP_MSG_CHANNEL") && spin.getAsString("FOP_MSG_CHANNEL").equals(FOP_MSG_CHANNEL_MOM)) {
				try {
					senderMemberValidSPout = ServiceExecuter.execute(senderMemberValidSP);
				}
				catch (Exception e) {
					throw new KSPException(ErrorConstants.OR44_errorCode, "OR44");
				}
			}
			else {
				senderMemberValidSPout = ServiceExecuter.execute(senderMemberValidSP);
			}
			senderMemberValidSP.putAll(senderMemberValidSPout);

			if (!gonderenHesap.equals("")) {
				SP senderAccountSP = new SP();
				SP senderAccountSPout = null;
				senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				senderAccountSP.put("MEMBER_ID", gonderenUye);
				senderAccountSP.put("ACC_NO", gonderenHesap);
				senderAccountSP.put("USER_TYPE", userType);
				senderAccountSP.put("MSG_TYPE", type);
				senderAccountSP.put("MSG_FUNCTION", purpose);
				senderAccountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				if (spin.existsKey("FOP_MSG_CHANNEL") && spin.getAsString("FOP_MSG_CHANNEL").equals(FOP_MSG_CHANNEL_MOM)) {
					try {
						senderAccountSPout = ServiceExecuter.execute(senderAccountSP);
					}
					catch (KSPException e) {
						throw new KSPException(ErrorConstants.OR46_errorCode, "", new String[] { e.getCode(), e.getMessage() });
					}
				}
				else {
					senderAccountSPout = ServiceExecuter.execute(senderAccountSP);
				}
				senderMemberValidSP.putAll(senderAccountSPout);
			}
			spout.put("GONDEREN_UYE_OID", senderMemberValidSP.getAsString("MBR_OID"));
			spout.put("GONDEREN_HESAP_OID", senderMemberValidSP.getAsString("ACC_OID"));

			// Alan Üye ve hesap geçerlilik kontrolü yapılır.;
			SP receiverMemberValidSP = new SP();
			SP receiverMemberValidSPout = null;
			receiverMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			receiverMemberValidSP.put("MEMBER_ID", alanUye);
			receiverMemberValidSP.put("USER_TYPE", userType);
			receiverMemberValidSP.put("MSG_TYPE", type);
			receiverMemberValidSP.put("MSG_FUNCTION", purpose);
			receiverMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			if (spin.existsKey("FOP_MSG_CHANNEL") && spin.getAsString("FOP_MSG_CHANNEL").equals(FOP_MSG_CHANNEL_MOM)) {
				try {
					receiverMemberValidSPout = ServiceExecuter.execute(receiverMemberValidSP);
				}
				catch (KSPException e) {
					throw new KSPException(ErrorConstants.OR44_errorCode, "", new String[] { e.getCode(), e.getMessage() });
				}
			}
			else {
				receiverMemberValidSPout = ServiceExecuter.execute(receiverMemberValidSP);
			}
			receiverMemberValidSP.putAll(receiverMemberValidSPout);
			if (!alanHesap.equals("")) {
				SP receiverAccountSP = new SP();
				SP receiverAccountSPout = null;
				receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				receiverAccountSP.put("MEMBER_ID", alanUye);
				receiverAccountSP.put("ACC_NO", alanHesap);
				receiverAccountSP.put("USER_TYPE", userType);
				receiverAccountSP.put("MSG_TYPE", type);
				receiverAccountSP.put("MSG_FUNCTION", purpose);
				receiverAccountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
				if (spin.existsKey("FOP_MSG_CHANNEL") && spin.getAsString("FOP_MSG_CHANNEL").equals(FOP_MSG_CHANNEL_MOM)) {
					try {
						receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
					}
					catch (KSPException e) {
						throw new KSPException(ErrorConstants.OR46_errorCode, "", new String[] { e.getCode(), e.getMessage() });
					}
				}
				else {
					receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
				}
				receiverMemberValidSP.putAll(receiverAccountSPout);
			}
			spout.put("ALAN_UYE_OID", receiverMemberValidSP.getAsString("MBR_OID"));
			spout.put("ALAN_HESAP_OID", receiverMemberValidSP.getAsString("ACC_OID"));
		}
		catch (KSPException e1) {
			throw e1;
		}
		catch (Exception e) {
			throw new KSPException(e);
		}
		return spout;
	}
}