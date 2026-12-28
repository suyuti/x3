package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.TM102;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.FonCouponDesc;
import tr.com.mkk.ksp.securities.orm.FonCouponDescEntry;
import tr.com.mkk.ksp.securities.orm.FonDesc;
import tr.com.mkk.ksp.securities.orm.FonDescEntry;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Ekran tarafından vekalet bilgilere erişimi olanların giriş, güncelleme/silme giriş işlevlerini karşılayan sınıf.
 * 
 * @author merden
 */
public class TM100AU extends AuroraScreenUI implements KSPConstants {
	/**
	 * Ekran tarafından Yatırım Fonu Bilgi girişi , güncelleme girişi, işlevlerini karşılayan servis AURORA Servis : MKK_TM100AU_PROCESS
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM100AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		int orderIndex = 1;
		String purpose = "";
		MksServiceEnum serviceName = null;

		try {

			SP spout = null;

			String process = inBag.get("PROCESS").toString();
			if (StringUtils.equals(process, SecuritiesConstants.PROCESS_FON_NEW)) {
				purpose = SecuritiesConstants.PURPOSE_NEW_TM100_REQUEST;
				serviceName = MksServiceEnum.NEW_UPDATE_TM100;
				for (int i = 0; i < inBag.getSize("CTABLE"); i++) {
					if (StringUtils.isBlank(inBag.get("CTABLE", i, "ODEME_TARIHI").toString())) {
						throw new CSException(0, "Faiz Ödeme Tarihi Girilmelidir.");
					}
				}
			}
			else if (StringUtils.equals(process, SecuritiesConstants.PROCESS_FON_UPDATE)) {
				purpose = SecuritiesConstants.PURPOSE_UPDATE_TM100_REQUEST;
				serviceName = MksServiceEnum.NEW_UPDATE_TM100;
			}
			else {
				purpose = SecuritiesConstants.PURPOSE_DELETE_TM100_REQUEST;
				serviceName = MksServiceEnum.NEW_UPDATE_TM100;
			}

			spout = createMessage(inBag, KIYMET_TANIMLAMA, purpose);

			if (purpose.equals(SecuritiesConstants.PURPOSE_NEW_TM100_REQUEST) || purpose.equals(SecuritiesConstants.PURPOSE_UPDATE_TM100_REQUEST)
			        || purpose.equals(SecuritiesConstants.PURPOSE_DELETE_TM100_REQUEST)) {

				SP fonSP = new SP();

				try {
					SPUtil.copyCSBagIntoSP(inBag, spout);


					fonSP.putAll(spout);
					fonSP.put("ORDER_INDEX", orderIndex);

					fonSP.setServiceName(serviceName);

					ServiceExecuter.execute(fonSP);

					orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
					orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
					orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
					orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.INFO, e);
					orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
					orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
					orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
					orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
				}
			}

			StringBuilder message = new StringBuilder(
					" Mesajınız " + spout.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");

			String errorCode = KSPConstants.HAYIR;
			for (int j = 1; j < orderResult.getSize("LIST"); j++) {
				message.append(j + ". emrin sonucu:  " + orderResult.getAsString("LIST", j, "MESSAGE_ID") + "   "
						+ orderResult.getAsString("LIST", j, "ORDER_NO") // + "
																			// "
																			// +
																			// orderResult.getAsString("LIST",
																			// j,
																			// "ERROR_CODE")
						+ "   " + orderResult.getAsString("LIST", j, "ERROR_DETAILS")
						+ "\n");
				if (errorCode.equals(KSPConstants.HAYIR) && !orderResult.getAsString("LIST", j, "ERROR_CODE").equals(ErrorConstants._0000_errorCode)) {
					errorCode = KSPConstants.EVET;
				}
			}
			if (message.length() > 0 && errorCode.equals("Y")) {
				ExceptionHandler.throwCSException(new CSException(0, message.toString()));
			}
			else {
				createScreenMessage(outBag, message.toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * FON_DESC_ENTRIES tablosundaki aktif kayıtları liste halinde dönen servis AURORA Servis : MKK_GET_FON_TM100AU_REQUEST_LIST
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_FON_TM100AU_REQUEST_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_FON_TM100AU_REQUEST_LIST)
 public static CSBag getFonRequestList(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder strBuffer = new StringBuilder();
			
			SP user = new SP();
			user.put("USER_CODE", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			user.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			user = ServiceExecuter.execute(user);
			
			Member issuerMember = session.get(Member.class, user.getAsString("MBR_ID_OID"));

			strBuffer.append("select fe from FonDescEntry fe where fe.isin.isin LIKE :isin and fe.opStat=:opStat and fe.opType in (:opType)  ");

			if (inBag.get("PROCESS").toString().equals(SecuritiesConstants.PROCESS_FON_CONFIRM_NEW) ||
			        inBag.get("PROCESS").toString().equals(SecuritiesConstants.PROCESS_FON_CONFIRM_UPDATE) ||
			        inBag.get("PROCESS").toString().equals(SecuritiesConstants.PROCESS_FON_CONFIRM_DELETE)) {
				strBuffer.append(" and fe.approveMsgIdOid is null and fe.cancelMsgIdOid is null ");
			}
			else
				strBuffer.append(" and fe.approveMsgIdOid is not null and fe.cancelMsgIdOid is null and fe.fonDesc is not null ");
			
			
			if(!KSPConstants.MKK_CODE.equals(issuerMember.getMbrId()))
				strBuffer.append(" and fe.isin.mbrIdOid=:mbrIdOid");

			Query<?> query = session.createQuery(strBuffer.toString());
			

			if (!KSPConstants.MKK_CODE.equals(issuerMember.getMbrId()) && !issuerMember.getOpMbrIdOid().equals("0")) 
				query.setParameter("mbrIdOid", SecuritiesUtil.getMember("",inBag.get("IHRACCI_UYE").toString()).getAsString("MBR_OID"));
			
			
			else if(!KSPConstants.MKK_CODE.equals(issuerMember.getMbrId()))
				query.setParameter("mbrIdOid", issuerMember.getObjid());

			String[] opTypeArray = inBag.get("OP_TYPE").toString().split(",");
			List opType = new ArrayList();
			for (int i = 0; i < opTypeArray.length; i++) {
				opType.add(opTypeArray[i]);
			}

			query.setParameterList("opType", opType);
			query.setParameter("opStat", ACTIVE);
			query.setParameter("isin", "%" + inBag.get("ISIN").toString().trim());

			it = query.iterate();
			FonDescEntry fde = null;
			int i = 0;
			while (it.hasNext()) {
				fde = (FonDescEntry) it.next();
				outBag.put("LIST", i, "ODEME_TURU", fde.getIsin().getOdemeTuru());
				outBag.put("LIST", i, "ISIN", fde.getIsin().getIsin());
				outBag.put("LIST", i, "ITFA_ODEME_TARIHI",
						fde.getRdmpPayDate() != null ? MKKDateTimeUtil.formatAsMKKDate(fde.getRdmpPayDate()) : "");
				outBag.put("LIST", i, "ITFA_ODEME_ORANI", fde.getRdmpPayRate().toString());
				outBag.put("LIST", i, "ITFA_KURU", fde.getRdmpRate().toString());
				outBag.put("LIST", i, "IHRAC_TARIHI",
						fde.getIsin().getExportDate() != null ? MKKDateTimeUtil.formatAsMKKDate(fde.getIsin().getExportDate()) : "");
				outBag.put("LIST", i, "VADESI", fde.getIsin().getVadesi());
				IsinsMic im = fde.getIsin().getIsinsMics();
				Currency currency = session.get(Currency.class, im.getCurrCode());
				outBag.put("LIST", i, "DOVIZ_KODU", currency.getCurrencyCode());
				outBag.put("LIST", i, "ITFA_KURU", fde.getRdmpRate().toString());
				outBag.put("LIST", i, "ENTRY_MSG_OID", fde.getEntryMsgIdOid());
				outBag.put("LIST", i, "OBJID", fde.getObjid());
				i++;
				HibernateUtil.evict(fde);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * FON_COUPON_DESC_ENTRIES tablosundaki aktif kayıtları liste halinde dönen servis AURORA Servis : MKK_GET_FON_COUPON_TM100AU_REQUEST_LIST
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_FON_COUPON_TM100AU_REQUEST_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_FON_COUPON_TM100AU_REQUEST_LIST)
 public static CSBag getFonCouponRequestList(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		Iterator<?> itc = null;
		FonDesc fd = null;
		try {
			session = HibernateUtil.getSession();
			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			spIn.put("ISIN", inBag.get("ISIN").toString());
			spIn = ServiceExecuter.execute(spIn);
			outBag.put("KIYMET_TURU", spIn.getAsString("DET_CLASS_CODE"));


			Query q = session.createQuery("select fd from FonDesc fd where fd.isin.isin =:isin ");
			q.setParameter("isin", inBag.get("ISIN").toString());
			if (q.list().size() > 0)
				fd = (FonDesc) q.list().get(0);
			if (null != fd) {
				outBag.put("EXISTS",            "YES");
				outBag.put("FON_DESC_OID",      fd.getObjid());
				outBag.put("ITFA_ODEME_ORANI",  fd.getRdmpPayRate() != null ? fd.getRdmpPayRate().toString() : "");
				outBag.put("ITFA_ODEME_TARIHI", fd.getRdmpPayDate() != null ? MKKDateTimeUtil.formatAsMKKDate(fd.getRdmpPayDate()) : "");
				outBag.put("ITFA_KURU",         fd.getRdmpRate() != null    ? fd.getRdmpRate().toString() : "");
			}
			else
				outBag.put("EXISTS", "NO");
			Query<?> query = session.createQuery("select fonCoupon from FonCouponDesc fonCoupon " +
					"where fonCoupon.isin.isin =:isin order by fonCoupon.intrPayDate desc");
			query.setParameter("isin", inBag.get("ISIN").toString());
			// Ayni isin kodu icin hem tanim, hem de duzenleme durumunda iki
			// kayıt olabilir.
			List list = query.list();
			int indexCoupon = 0;
			for (int i = 0; i < list.size(); i++) {
				FonCouponDesc fonCouponDesc = (FonCouponDesc) list.get(i);
				if (fonCouponDesc.getIntrPayDate() != null) {
					outBag.put("C_LIST", indexCoupon, "ODEME_TARIHI", fonCouponDesc.getIntrPayDate() != null ? MKKDateTimeUtil.formatAsMKKDate(fonCouponDesc.getIntrPayDate()) : "");
					outBag.put("C_LIST", indexCoupon, "FAIZ_ODEME_TARIHI", fonCouponDesc.getIntrPayDate() != null ? MKKDateTimeUtil.formatAsMKKDate(fonCouponDesc.getIntrPayDate()) : "");
				}
				if (fonCouponDesc.getIntrRate() != null) {
					outBag.put("C_LIST", indexCoupon, "ORAN", fonCouponDesc.getIntrRate().toString());
					outBag.put("C_LIST", indexCoupon, "FAIZ_ORANI", fonCouponDesc.getIntrRate().toString());
				}
				if (fonCouponDesc.getRdmpRate() != null)
					outBag.put("C_LIST", indexCoupon, "ITFA_KURU", fonCouponDesc.getRdmpRate().toString());

				outBag.put("C_LIST", indexCoupon, "STATE", "0");
				outBag.put("C_LIST", indexCoupon, "OBJID", fonCouponDesc.getObjid());
				outBag.put("C_LIST", indexCoupon, "SORT_OBJID", fonCouponDesc.getObjid());
				indexCoupon ++;
			}
			

			if (TM102.getFonDesc(inBag.get("ISIN").toString()).hasNext())
				outBag.put("EXISTS", "YES");
			else
				outBag.put("EXISTS", "NO");
			String[] opTypeArray = inBag.get("OP_TYPE").toString().split(",");

			FonCouponDescEntry fcde = null;
			for (int j = 0; j < opTypeArray.length; j++) {
				itc = TM102.getFonCouponDescEntries(inBag.get("ENTRY_MSG_OID").toString(), opTypeArray[j]);
				while (itc.hasNext()) {
					fcde = (FonCouponDescEntry) itc.next();

					if (inBag.get("PROCESS").toString().equals(SecuritiesConstants.PROCESS_FON_CONFIRM_NEW) ||
							inBag.get("PROCESS").toString().equals(SecuritiesConstants.PROCESS_FON_CONFIRM_UPDATE)) {
						if (fcde.getApproveMsgIdOid() == null && fcde.getCancelMsgIdOid() == null && fcde.getOpStat().equals(ACTIVE)
								&& fcde.getIsin().getIsin().equals(inBag.get("ISIN").toString())) {
							outBag.put("C_LIST", indexCoupon, "ODEME_TARIHI",
									fcde.getIntrPayDate() != null ? MKKDateTimeUtil.formatAsMKKDate(fcde.getIntrPayDate()) : "");
							outBag.put("C_LIST", indexCoupon, "ORAN", fcde.getIntrRate().toString());
							outBag.put("C_LIST", indexCoupon, "ITFA_KURU", fcde.getRdmpRate().toString());
							outBag.put("C_LIST", indexCoupon, "OBJID", fcde.getObjid());
							outBag.put("C_LIST", indexCoupon, "STATE", "1");
							outBag.put("C_LIST", indexCoupon, "SORT_OBJID", fcde.getFonCouponDesc() != null ? fcde.getFonCouponDesc().getObjid() : "");
							indexCoupon++;
						}
					}
					else {
						if (fcde.getApproveMsgIdOid() != null && fcde.getCancelMsgIdOid() == null && fcde.getOpStat().equals(ACTIVE)
								&& fcde.getIsin().getIsin().equals(inBag.get("ISIN").toString())) {
							outBag.put("C_LIST", indexCoupon, "ODEME_TARIHI",
									fcde.getIntrPayDate() != null ? MKKDateTimeUtil.formatAsMKKDate(fcde.getIntrPayDate()) : "");
							outBag.put("C_LIST", indexCoupon, "ORAN", fcde.getIntrRate().toString());
							outBag.put("C_LIST", indexCoupon, "ITFA_KURU", fcde.getRdmpRate().toString());
							outBag.put("C_LIST", indexCoupon, "OBJID", fcde.getObjid());
							outBag.put("C_LIST", indexCoupon, "STATE", "1");
							outBag.put("C_LIST", indexCoupon, "SORT_OBJID", fcde.getFonCouponDesc() != null ? fcde.getFonCouponDesc().getObjid() : "");
							indexCoupon++;
						}
					}
					HibernateUtil.evict(fcde);
				}
			}

			SP clistSP = SPUtil.copyCSBagToSP(outBag);
			
			List<ConcurrentHashMap<String, Object>> cList = new ArrayList<>();
			
			for(int i=0;i<clistSP.getSize("C_LIST");i++) {
				
				cList.add(clistSP.getRow("C_LIST", i));
			}	
			Collections.sort(cList, new Comparator<ConcurrentHashMap>() {
				@Override
				public int compare(ConcurrentHashMap o1, ConcurrentHashMap o2) {
					return o1.get("SORT_OBJID").toString().compareTo(o2.get("SORT_OBJID").toString());
				}
			});		
			clistSP = new SP();
			indexCoupon = 0;
			for (ConcurrentHashMap<String, Object> concurrentHashMap : cList) {
				for (Map.Entry<String,Object> entry : concurrentHashMap.entrySet()) {
					clistSP.put("C_LIST", indexCoupon, entry.getKey(), (String)entry.getValue());
				}
				indexCoupon ++;				
			}
			
			 
			outBag.remove("C_LIST");
			SPUtil.copyCSBagIntoSP(outBag, clistSP);
			return SPUtil.copySPIntoCSBag(clistSP);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}
