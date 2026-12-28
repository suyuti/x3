package tr.com.mkk.ksp.securities;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CTABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;

import java.util.HashMap;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.FonCouponDescEntry;
import tr.com.mkk.ksp.securities.orm.FonDesc;
import tr.com.mkk.ksp.securities.orm.FonDescEntry;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 */
@Component(name = MksComponent.Securities)
public class TM100 implements KSPConstants {
	/**
	 * <b>Servis adi: </b>NEW_UPDATE_TM100 <br>
	 * <b>Amac: </b>Fon kupon giriş/güncelleme işlemi <br>
	 * <b>Spec: </b>TM100 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=25430135 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param orderSP ...
	 * @return ...
	 * @throws KSPException
	 */
	private static final String  H067ErrorCode ="ISIN Uzunluğu 12 karakter olmalı, ilk 2 karakteri alfabetik olmalı ve son karakteri nümerik olmalıdır.";
	
	@MksService(serviceName = MksServiceEnum.NEW_UPDATE_TM100)
	public SP processOrder_NEW_UPDATE_FON_REQUEST(SP orderSP) throws KSPException {
		Session session = null;
		SP spOut = new SP();

		try {
			String process = orderSP.get("PROCESS").toString();
			String senderUserType = orderSP.getAsString("SENDER_TYPE");
			String sender = orderSP.getAsString("SENDER");
			String messageType = orderSP.getAsString("TYPE");
			String messagePurpose = orderSP.getAsString("PURPOSE");
			String reqMbrId = orderSP.getAsString("SENDER_MEMBER");

			/**
			 * MY04 Yetki kontrolü yapılır
			 */
			SP privNewTrans = new SP();

			privNewTrans.put("USER_CODE", sender);
			privNewTrans.put("MBR_ID", reqMbrId);
			privNewTrans.put("MSG_TYPE", messageType);
			privNewTrans.put("MSG_PURPOSE", messagePurpose);

			privNewTrans = SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privNewTrans);

			if (!privNewTrans.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}



			// OR44 Üye geçerlilik kontrolü yapılır.
			if (!StringUtils.equals(KSPConstants.MKK_CODE, reqMbrId)) {
				SP memberSP = new SP();
				memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				memberSP.put("MEMBER_ID", reqMbrId);
				memberSP.put("USER_TYPE", senderUserType);
				memberSP.put("MSG_TYPE", messageType);
				memberSP.put("MSG_FUNCTION", messagePurpose);
				memberSP.put("SEND_OR_RECEIVE", "S");
				ServiceExecuter.execute(memberSP);
			}

			// H009 ISIN kodu tanımlı olmalıdır.
			SP isinSP = ServiceExecuter.execute(new SP()
			        .setServiceName(MksServiceEnum.SECURITIES_GET_ISIN)
			        .put("ISIN", orderSP.getAsString("ISIN")));
			if (!isinSP.existsKey(PARAM_KEY_ISIN_OID))
				throw new KSPException(ErrorConstants.H009_errorCode, "ISIN kodu, sistemde tanımlı olan ISIN kodları içerisinde olmamalıdır.");

			// H067
			String kiymetKodu = orderSP.getAsString("ISIN");
			if (kiymetKodu.length() != 12)
				throw new KSPException(ErrorConstants.H067_errorCode, H067ErrorCode);
			if (Character.isDigit(kiymetKodu.charAt(0)) || Character.isDigit(kiymetKodu.charAt(1)))
				throw new KSPException(ErrorConstants.H067_errorCode, H067ErrorCode);
			if (!Character.isDigit(kiymetKodu.substring(kiymetKodu.length() - 1).toCharArray()[0]))
				throw new KSPException(ErrorConstants.H067_errorCode, H067ErrorCode);

			session = HibernateUtil.getSession();

			Isin isin = session.get(Isin.class, isinSP.getAsString(PARAM_KEY_ISIN_OID));

			if ((StringUtils.isNotBlank(orderSP.getAsString(PARAM_KEY_ITFA_ODEME_TARIHI)))
			        && (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(orderSP.getAsString(PARAM_KEY_ITFA_ODEME_TARIHI)), new MKKDateTime(true))))
					throw new KSPException(ErrorConstants.TM995_errorCode, "İtfa Ödeme Tarihi, güncel tarihten küçük olmamalıdır. ");

			FonDescEntry fDescEntry = null;

			if (StringUtils.equals(process, SecuritiesConstants.PROCESS_FON_NEW)) {

				Query<?> query = session.createQuery("select fde from FonDescEntry fde where fde.isin.objid=:isin " +
				        "and fde.cancelMsgIdOid is null and fde.approveMsgIdOid is null and fde.opStat=:opstat ");

				query.setParameter("isin", isinSP.getAsString(PARAM_KEY_ISIN_OID));
				query.setParameter("opstat", ACTIVE);

				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.TM998_errorCode, "İlgili ISIN'a ait aynı özelliklerde giriş durumunda kayıt olmamalıdır.");

				Query q = session.createQuery("select fd from FonDesc fd where fd.isin.objid=:isin ");

				q.setParameter("isin", isinSP.getAsString(PARAM_KEY_ISIN_OID));

				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.TM1002_errorCode, "İlgili ISIN'a ait yatırım fonu kaydı olmamalıdır.");

				fDescEntry = new FonDescEntry();

				fDescEntry.setEntryMsgIdOid(orderSP.getAsString(PARAM_KEY_MESSAGE_OID));
				fDescEntry.setIsin(isin);
				fDescEntry.setOpStat(ACTIVE);
				fDescEntry.setOpType(SecuritiesConstants.OP_STAT_ENTRY);
				if (StringUtils.isNotBlank(orderSP.getAsString(PARAM_KEY_ITFA_ODEME_TARIHI)))
					fDescEntry.setRdmpPayDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString(PARAM_KEY_ITFA_ODEME_TARIHI)));
				fDescEntry.setRdmpPayRate(orderSP.get("ITFA_ODEME_ORANI").toBigDecimal());
				fDescEntry.setRdmpRate(orderSP.get(PARAM_KEY_ITFA_KURU).toBigDecimal());
				EntityUtil.saveOrUpdateEntity(fDescEntry);
				session.flush();

				HashMap otMap = new HashMap();

				for (int i = 0; i < orderSP.getSize(PARAM_KEY_CTABLE); i++) {
					FonCouponDescEntry fCouponDescEntry = new FonCouponDescEntry();
					fCouponDescEntry.setEntryMsgIdOid(fDescEntry.getEntryMsgIdOid());
					if (StringUtils.isNotBlank(orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_ODEME_TARIHI))) {
						if (!otMap.containsKey(orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_ODEME_TARIHI))) {
							otMap.put(orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_ODEME_TARIHI), "");
						}
						else
							throw new KSPException(ErrorConstants.TM997_errorCode, "Faiz Ödeme Tarihi aynı olan birden fazla kayıt olmamalıdır.");

						fCouponDescEntry.setIntrPayDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_ODEME_TARIHI)));
					}
					if ((StringUtils.isNotEmpty(orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_ODEME_TARIHI))
					        && StringUtils.isNotEmpty(orderSP.getAsString(PARAM_KEY_ITFA_ODEME_TARIHI))) 
						&& (MKKDateTimeUtil.isAfterDate(new MKKDateTime(orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_ODEME_TARIHI)), new MKKDateTime(orderSP.getAsString(PARAM_KEY_ITFA_ODEME_TARIHI)))))
							throw new KSPException(ErrorConstants.TM999_errorCode, "Faiz Ödeme Tarihi, İtfa Ödeme Tarihinden büyük olamaz.");

					if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_ODEME_TARIHI)), new MKKDateTime(true)))
						throw new KSPException(ErrorConstants.T1001_errorCode, "Faiz Ödeme Tarihi, güncel tarihten küçük olamaz. ");

					fCouponDescEntry.setIntrRate(orderSP.get(PARAM_KEY_CTABLE, i, "ORAN").toBigDecimal());
					fCouponDescEntry.setIsin(fDescEntry.getIsin());
					fCouponDescEntry.setOpStat(fDescEntry.getOpStat());
					fCouponDescEntry.setOpType(fDescEntry.getOpType());
					fCouponDescEntry.setRdmpRate(orderSP.get(PARAM_KEY_CTABLE, i, PARAM_KEY_ITFA_KURU).toBigDecimal());
					EntityUtil.saveOrUpdateEntity(fCouponDescEntry);
					session.flush();
				}
			}

			if (StringUtils.equals(process, SecuritiesConstants.PROCESS_FON_UPDATE) || StringUtils.equals(process, SecuritiesConstants.PROCESS_FON_DELETE)) {
				Query<?> query = session.createQuery("select fde from FonDescEntry fde where fde.isin.objid=:isin " +
				        "and fde.cancelMsgIdOid is null and fde.approveMsgIdOid is null and fde.opStat=:opstat ");

				query.setParameter("isin", isinSP.getAsString(PARAM_KEY_ISIN_OID));
				query.setParameter("opstat", ACTIVE);

				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.TM998_errorCode, "İlgili ISIN'a ait aynı özelliklerde giriş durumunda kayıt olmamalıdır.");

				FonDesc fonDesc = session.get(FonDesc.class, orderSP.getAsString("FON_UP_OID"));

				if ((null == fonDesc))
					throw new KSPException(ErrorConstants.VK15_errorCode, "Kaydın durumu onay olmalıdır.");

				fDescEntry = new FonDescEntry();

				fDescEntry.setEntryMsgIdOid(orderSP.getAsString(PARAM_KEY_MESSAGE_OID));
				fDescEntry.setFonDesc(fonDesc); // eski fon
				                                // kaydı
				fDescEntry.setIsin(isin);
				fDescEntry.setOpStat(ACTIVE);
				fDescEntry.setOpType(StringUtils.equals(process, SecuritiesConstants.PROCESS_FON_UPDATE) ? SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS : SecuritiesConstants.OP_STAT_SILME_GIRIS);
				fDescEntry.setRdmpPayDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString(PARAM_KEY_ITFA_ODEME_TARIHI)));
				fDescEntry.setRdmpPayRate(orderSP.get("ITFA_ODEME_ORANI").toBigDecimal());
				fDescEntry.setRdmpRate(orderSP.get(PARAM_KEY_ITFA_KURU).toBigDecimal());
				EntityUtil.saveOrUpdateEntity(fDescEntry);
				session.flush();

				HashMap<Object, Object> otMap = new HashMap<Object, Object>();
				if (StringUtils.equals(process, SecuritiesConstants.PROCESS_FON_UPDATE)) {
					for (int i = 0; i < orderSP.getSize(PARAM_KEY_CTABLE); i++) {
						if (orderSP.get(PARAM_KEY_CTABLE, i, PARAM_KEY_CHECK).toString().equals("1")) 
							SecuritiesUtil.newFonCouponDescEntry(orderSP, fDescEntry, i, otMap, true);
					}
				}
				else {
					boolean isExistsCheck = false;
					for (int i = 0; i < orderSP.getSize(PARAM_KEY_CTABLE); i++) {
						if (orderSP.get(PARAM_KEY_CTABLE, i, PARAM_KEY_CHECK).toString().equals("1")) {
							SecuritiesUtil.newFonCouponDescEntry(orderSP, fDescEntry, i, otMap, false);
							isExistsCheck = true;
						}
					}
					if(!isExistsCheck)
						throw new CSException(0, "Silme işlemi yapılacak olan satır/satırlar seçilmesi gereklidir.");
				}
			}

			spOut.put("FON_REQ_OID", fDescEntry.getObjid());

			if (orderSP.existsKey("FROM_CSV")) {
				// Auto confirm
				if ("1".equals(orderSP.getAsString("IS_AUTO_CONFIRM"))) {
					SP confirmSP = new SP().putAll(orderSP);

					try {
						confirmSP.put("PROCESS", SecuritiesConstants.PROCESS_FON_CONFIRM_NEW);
						confirmSP.put("OP_TYPE", SecuritiesConstants.OP_STAT_ENTRY);
						confirmSP.put("FON_REQ_OID", fDescEntry.getObjid());
						confirmSP.setServiceName(MksServiceEnum.CONFIRM_CANCEL_TM102);
						ServiceExecuter.execute(confirmSP);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, "CONFIRM_TM102_REQUEST: Otomatik onay isleminde hata olustu.");
					}
				}

				MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString(PARAM_KEY_MESSAGE_OID),
				        orderSP.getAsString(PARAM_KEY_ORDER_INDEX),
				        orderSP.getAsString("CSV_ROW"), null);
			}
			else
				SecuritiesUtil.call_NOTIFICATIONInNewTx(orderSP, orderSP.getAsString(PARAM_KEY_ORDER_INDEX), ErrorConstants._0000_errorCode, "");
		}
		catch (Exception e) {
			if (orderSP.existsKey("FROM_CSV")) {
				MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString(PARAM_KEY_MESSAGE_OID),
						orderSP.getAsString(PARAM_KEY_ORDER_INDEX),
						orderSP.getAsString("CSV_ROW"), e);
			}
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}