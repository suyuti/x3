package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOG_FIELD_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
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
import tr.com.mkk.ksp.securities.internal.IsinParamMappingUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.FonCouponDesc;
import tr.com.mkk.ksp.securities.orm.FonCouponDescEntry;
import tr.com.mkk.ksp.securities.orm.FonDesc;
import tr.com.mkk.ksp.securities.orm.FonDescEntry;
import tr.com.mkk.ksp.securities.orm.Isin;

/**
 * @author merden
 */
@Component(name = MksComponent.Securities)
public class TM102 implements KSPConstants {
	/**
	 * <b>Servis adi: </b>CONFIRM_CANCEL_TM102 <br>
	 * <b>Amac: </b>TM102 Yatırım Fonu Bilgi Giriş Onay,İptal <br>
	 * <b>Spec: </b>TM102
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=25430137 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param orderSP ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CONFIRM_CANCEL_TM102)
	public SP processOrder_CONFIRM_CANCEL_FON_REQUEST(SP orderSP) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {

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
			if (!isinSP.existsKey("ISIN_OID"))
				throw new KSPException(ErrorConstants.H009_errorCode, "ISIN kodu, sistemde tanımlı olan ISIN kodları içerisinde olmamalıdır.");

			session = HibernateUtil.getSession();

			Isin isin = session.get(Isin.class, isinSP.getAsString("ISIN_OID"));

			FonDescEntry fDescEntry = session.get(FonDescEntry.class, orderSP.getAsString("FON_REQ_OID"));

			if (fDescEntry == null || fDescEntry.getApproveMsgIdOid() != null || fDescEntry.getCancelMsgIdOid() != null)
				throw new KSPException(ErrorConstants.VK08_errorCode, "Kaydın durumu giriş olmalıdır.");

			if (orderSP.getAsString(PARAM_KEY_PROCESS).equals(SecuritiesConstants.PROCESS_FON_CONFIRM_NEW) ||
			        orderSP.getAsString(PARAM_KEY_PROCESS).equals(SecuritiesConstants.PROCESS_FON_CONFIRM_UPDATE) ||
			        orderSP.getAsString(PARAM_KEY_PROCESS).equals(SecuritiesConstants.PROCESS_FON_CONFIRM_DELETE)) {
				
				if ((null != fDescEntry.getRdmpPayDate()) && (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(fDescEntry.getRdmpPayDate()), new MKKDateTime(true))))
						throw new KSPException(ErrorConstants.TM995_errorCode, "İtfa Ödeme Tarihi, güncel tarihten küçük olmamalıdır. ");
				 
				if ((null != fDescEntry.getRdmpPayDate() && StringUtils.isNotBlank(isin.getVadesi()))
				        && (MKKDateTimeUtil.isAfterDate(new MKKDateTime(isin.getVadesi()), new MKKDateTime(fDescEntry.getRdmpPayDate()))))
						throw new KSPException(ErrorConstants.T1000_errorCode, "İtfa ödeme tarihi, yatırım dönemi bitiş tarihinden büyük olmalıdır");
				 

				if (orderSP.getAsString(PARAM_KEY_OP_TYPE).equals(SecuritiesConstants.OP_STAT_ENTRY)) {
					fDescEntry.setApproveMsgIdOid(orderSP.getAsString(PARAM_KEY_MESSAGE_OID));
					FonDesc fDesc = new FonDesc();

					SP tempSP = new SP();
					tempSP.put(PARAM_KEY_ISIN_MIC_OID, isin.getIsinsMics().getObjid());
					tempSP.put(PARAM_KEY_MSG_ID_OID, orderSP.getAsString(PARAM_KEY_MESSAGE_OID));
					tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_RECORD_STATUS);
					tempSP.put(PARAM_KEY_OLD_VALUE, "");
					tempSP.put(PARAM_KEY_NEW_VALUE, "TANIMLANDI");
					ServiceExecuter.execute(tempSP);

					fDesc.setIsin(fDescEntry.getIsin());
					fDesc.setRdmpPayDate(fDescEntry.getRdmpPayDate());
					fDesc.setRdmpRate(fDescEntry.getRdmpRate());
					fDesc.setRdmpPayRate(fDescEntry.getRdmpPayRate());

					fDescEntry.setFonDesc(fDesc);
					
					session.save(fDesc);
					session.update(fDescEntry);
					session.flush();

					Iterator it = getFonCouponDescEntries(fDescEntry.getEntryMsgIdOid(), SecuritiesConstants.OP_STAT_ENTRY);

					while (it.hasNext()) {
						FonCouponDescEntry fce = (FonCouponDescEntry) it.next();
						fce.setApproveMsgIdOid(orderSP.getAsString(PARAM_KEY_MESSAGE_OID));

						FonCouponDesc fCouponDesc = new FonCouponDesc();
						fCouponDesc.setIntrPayDate(fce.getIntrPayDate());
						fCouponDesc.setIntrRate(fce.getIntrRate());
						fCouponDesc.setIsin(fce.getIsin());
						fCouponDesc.setRdmpRate(fce.getRdmpRate());
						EntityUtil.saveOrUpdateEntity(fCouponDesc);

						fce.setFonCouponDesc(fCouponDesc);
						EntityUtil.saveOrUpdateEntity(fce);
						session.flush();
						HibernateUtil.evict(fce);
					}
				}
				else if (orderSP.getAsString(PARAM_KEY_OP_TYPE).equals(SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS)) {
					fDescEntry.setApproveMsgIdOid(orderSP.getAsString(PARAM_KEY_MESSAGE_OID));

					Iterator it = getFonDescEntries(fDescEntry.getFonDesc());
					while (it.hasNext()) {
						FonDescEntry oldFonDescEntry = (FonDescEntry) it.next();
						if (oldFonDescEntry.getOpStat().equals(ACTIVE) && oldFonDescEntry.getCancelMsgIdOid() == null
								&& !fDescEntry.equals(oldFonDescEntry)) {
							oldFonDescEntry.setOpStat(PASSIVE);
							EntityUtil.saveOrUpdateEntity(oldFonDescEntry);
							session.flush();
						}
						HibernateUtil.evict(oldFonDescEntry);
					}

					FonDesc fDesc = fDescEntry.getFonDesc(); // Orjinal kayıt

					SP tempSP = new SP();
					tempSP.put(PARAM_KEY_ISIN_MIC_OID, isin.getIsinsMics().getObjid());
					tempSP.put(PARAM_KEY_MSG_ID_OID, orderSP.getAsString(PARAM_KEY_MESSAGE_OID));
					tempSP.put("CHANNEL", "TM102");
					tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
					if (fDesc != null) {
						if (!Objects.equals(fDescEntry.getRdmpPayDate(), fDesc.getRdmpPayDate())) {
							tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_PRDMP_PAY_DATE);
							tempSP.put(PARAM_KEY_OLD_VALUE, null != fDesc.getRdmpPayDate() ? MKKDateTimeUtil.formatAsDateSlash(fDesc.getRdmpPayDate()) : "");
							tempSP.put(PARAM_KEY_NEW_VALUE, null != fDescEntry.getRdmpPayDate() ? MKKDateTimeUtil.formatAsDateSlash(fDescEntry.getRdmpPayDate()) : "");
							ServiceExecuter.execute(tempSP);
						}
						if (!StringUtils.equals(fDescEntry.getRdmpPayRate().toString(), fDesc.getRdmpPayRate().toString())) {
							tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_PRDMP_PAY_RATE);
							tempSP.put(PARAM_KEY_OLD_VALUE, fDesc.getRdmpPayRate().toString());
							tempSP.put(PARAM_KEY_NEW_VALUE, fDescEntry.getRdmpPayRate().toString());
							ServiceExecuter.execute(tempSP);
						}
						if (!StringUtils.equals(fDescEntry.getRdmpRate().toString(), fDesc.getRdmpRate().toString())) {
							tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_PRDMP_RATE);
							tempSP.put(PARAM_KEY_OLD_VALUE, fDesc.getRdmpRate().toString());
							tempSP.put(PARAM_KEY_NEW_VALUE, fDescEntry.getRdmpRate().toString());
							ServiceExecuter.execute(tempSP);
						}
					}
					fDesc.setRdmpPayDate(fDescEntry.getRdmpPayDate());

					if (fDescEntry.getIsin() != null)
						fDesc.setIsin(fDescEntry.getIsin());

					if (fDescEntry.getRdmpRate() != null)
						fDesc.setRdmpRate(fDescEntry.getRdmpRate());

					if (fDescEntry.getRdmpPayRate() != null)
						fDesc.setRdmpPayRate(fDescEntry.getRdmpPayRate());
					
					session.update(fDesc);
					session.update(fDescEntry);
					session.flush();

					it = getFonCouponDescEntries(fDescEntry.getEntryMsgIdOid(), SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS);

					while (it.hasNext()) {
						FonCouponDescEntry fce = (FonCouponDescEntry) it.next();
						fce.setApproveMsgIdOid(orderSP.getAsString(PARAM_KEY_MESSAGE_OID));

						if (fce.getFonCouponDesc() != null) {
							Iterator itc = getFonCouponDescEntries(fce.getFonCouponDesc());
							while (itc.hasNext()) {
								FonCouponDescEntry oldFonCouponDescEntry = (FonCouponDescEntry) itc.next();
								if (oldFonCouponDescEntry.getOpStat().equals(ACTIVE) && oldFonCouponDescEntry.getCancelMsgIdOid() == null
										&& !fce.equals(oldFonCouponDescEntry)) {
									oldFonCouponDescEntry.setOpStat(PASSIVE);
									EntityUtil.saveOrUpdateEntity(oldFonCouponDescEntry);
									session.flush();
								}
								HibernateUtil.evict(oldFonCouponDescEntry);
							}
						}

						FonCouponDesc fCouponDesc = null;

						if (fce.getFonCouponDesc() != null)
							fCouponDesc = fce.getFonCouponDesc();
						else
							fCouponDesc = new FonCouponDesc();

						fCouponDesc.setIntrPayDate(fce.getIntrPayDate());
						fCouponDesc.setIntrRate(fce.getIntrRate());
						fCouponDesc.setIsin(fce.getIsin());
						fCouponDesc.setRdmpRate(fce.getRdmpRate());

						if (fce.getFonCouponDesc() != null)
							EntityUtil.saveOrUpdateEntity(fCouponDesc);
						else {
							fce.setFonCouponDesc(fCouponDesc);
							EntityUtil.saveOrUpdateEntity(fce);
							EntityUtil.saveOrUpdateEntity(fCouponDesc);
						}
						session.flush();
						HibernateUtil.evict(fce);
					}
				}
				else {

					fDescEntry.setApproveMsgIdOid(orderSP.getAsString(PARAM_KEY_MESSAGE_OID));

					Iterator<?> it = getFonDescEntries(fDescEntry.getFonDesc());
					while (it.hasNext()) {
						FonDescEntry oldFonDescEntry = (FonDescEntry) it.next();
						if (oldFonDescEntry.getOpStat().equals(ACTIVE) && oldFonDescEntry.getCancelMsgIdOid() == null) {
							oldFonDescEntry.setOpStat(PASSIVE);
							EntityUtil.saveOrUpdateEntity(oldFonDescEntry);
							session.flush();
						}
						HibernateUtil.evict(oldFonDescEntry);
					}

					SP tempSP = new SP();
					tempSP.put(PARAM_KEY_ISIN_MIC_OID, isin.getIsinsMics().getObjid());
					tempSP.put(PARAM_KEY_MSG_ID_OID, orderSP.getAsString(PARAM_KEY_MESSAGE_OID));
					tempSP.put("CHANNEL", "TM102");
					tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_SILME);
					tempSP.put(PARAM_KEY_OLD_VALUE, KSPConstants.STATUS_ACTIVE);
					tempSP.put(PARAM_KEY_NEW_VALUE, KSPConstants.STATUS_DELETED);
					ServiceExecuter.execute(tempSP);


					it = getFonCouponDescEntries(fDescEntry.getEntryMsgIdOid(), SecuritiesConstants.OP_STAT_SILME_GIRIS);

					while (it.hasNext()) {
						FonCouponDescEntry fce = (FonCouponDescEntry) it.next();
						fce.setApproveMsgIdOid(orderSP.getAsString(PARAM_KEY_MESSAGE_OID));

						if (fce.getFonCouponDesc() != null) {
							FonCouponDesc fCouponDesc = fce.getFonCouponDesc();
							fCouponDesc.setRecordStatus(KSPConstants.STATUS_DELETED);
							EntityUtil.saveOrUpdateEntity(fCouponDesc);
							session.flush();
						}
					}
					session.flush();
				}
			}
			else if (orderSP.getAsString(PARAM_KEY_PROCESS).equals(SecuritiesConstants.PROCESS_FON_CANCEL)) {
				fDescEntry.setCancelMsgIdOid(orderSP.getAsString(PARAM_KEY_MESSAGE_OID));
				EntityUtil.saveOrUpdateEntity(fDescEntry);
				session.flush();

				Iterator<?> it = getFonCouponDescEntries(fDescEntry.getEntryMsgIdOid(),
				        StringUtils.equals(orderSP.getAsString(PARAM_KEY_OP_TYPE), SecuritiesConstants.OP_STAT_SILME_GIRIS) ? SecuritiesConstants.OP_STAT_SILME_GIRIS
				                : SecuritiesConstants.OP_STAT_ENTRY + "," + SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS);
				while (it.hasNext()) {
					FonCouponDescEntry fcde = (FonCouponDescEntry) it.next();
					fcde.setCancelMsgIdOid(orderSP.getAsString(PARAM_KEY_MESSAGE_OID));
					EntityUtil.saveOrUpdateEntity(fcde);
				}
				session.flush();

			}

			SecuritiesUtil.call_NOTIFICATIONInNewTx(orderSP, orderSP.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/**
	 * Belirli bir giriş mesajına ait kupon tanım girişlerini bulur
	 * 
	 * @param entryMsgIdOid, opType
	 * @return
	 * @throws KSPException
	 */
	public static Iterator getFonCouponDescEntries(String entryMsgIdOid, String opType) throws KSPException {
		Iterator it = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select fc from FonCouponDescEntry fc where fc.entryMsgIdOid = :msgIdOid and fc.opType in (:opType) and fc.opStat=:opStat");
			query.setParameter("msgIdOid", entryMsgIdOid);

			String[] opTypeArray = opType.split(",");
			List opTypeList = new ArrayList();
			for (int i = 0; i < opTypeArray.length; i++) {
				opTypeList.add(opTypeArray[i]);
			}
			query.setParameterList("opType", opTypeList);
			query.setParameter("opStat", ACTIVE);
			it = query.iterate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return it;
	}

	/**
	 * FonCouponDesc için entry kaydını bulur
	 * 
	 * @param FonCouponDesc
	 * @return
	 * @throws KSPException
	 */
	public static Iterator getFonCouponDescEntries(FonCouponDesc fcd) throws KSPException {
		Iterator it = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fce from FonCouponDescEntry fce where fce.fonCouponDesc = :fcd and fce.opStat=:opStat");
			query.setParameter("fcd", fcd);
			query.setParameter("opStat", ACTIVE);
			it = query.iterate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return it;
	}

	/**
	 * FonDesc için entry kaydını bulur
	 * 
	 * @param entryMsgIdOid, opType
	 * @return
	 * @throws KSPException
	 */
	public static Iterator getFonDescEntries(FonDesc fd) throws KSPException {
		Iterator it = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fe from FonDescEntry fe where fe.fonDesc = :fonDesc and fe.opStat=:opStat");
			query.setParameter("fonDesc", fd);
			query.setParameter("opStat", ACTIVE);
			it = query.iterate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return it;
	}

	public static Iterator getFonDesc(String isin) throws KSPException {
		Iterator it = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fd from FonDesc fd where fd.isin.isin=:isin ");
			query.setParameter("isin", isin);
			it = query.iterate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return it;
	}

}