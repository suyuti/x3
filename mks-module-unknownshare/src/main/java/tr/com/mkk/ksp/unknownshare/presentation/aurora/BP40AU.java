package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.orm.PhysicVirtueEntranceUpdate;

public class BP40AU extends AuroraScreenUI {

	/**
	 * BP40AU EKRANINDAKİ ONAY DURUMUNDA BEKLEYEN İPTAL EDİLMESİ VE GÜNCELLENMESİ İSTENEN KAYITLARIN BİLGİLERİNİ REFERANS NUMARALARI BAZINDA TABLOYA DOLDURAN EKRAN
	 * 
	 * @param inBag serviceName: MKK_BP40_GET_DEMATERIAL_ENTRY_UPDATE_ENTRIES
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP40_GET_DEMATERIAL_ENTRY_UPDATE_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP40_GET_DEMATERIAL_ENTRY_UPDATE_ENTRIES)
 public static CSBag getDematerialUpdateEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		Iterator iter = null;
		Iterator iter2 = null;
		try {
			String queryString1 = " SELECT DISTINCT entry.refNo , mb.mbrId , acc.mbrAccNo , im.isin.isin ,   " +
					" sad.addDefCode,SUM(entry.amount) " +
					" FROM   PhysicVirtueEntranceUpdate entry, SecAdditionalDef sad, " +
					" Member mb, IsinsMic im ,AccsInMbr acc " +
					" WHERE  entry.opStat='GR' " +
					" and entry.statusCode='A' " +
					" and entry.addDefOid=sad.objid " +
					" and entry.mbrIdOid=mb.objid   " +
					" and entry.isinMicOid=im.objid " +
					" and acc.account.objid = entry.invAccNoOid " +
					" GROUP BY entry.refNo , mb.mbrId,acc.mbrAccNo,im.isin.isin,sad.addDefCode " +
					" ORDER BY entry.refNo desc";

			String queryString2 = " SELECT DISTINCT entry.refNo , mb.mbrId , acc.mbrAccNo , im.isin.isin ,   " +
					" sad.addDefCode,SUM(entry.amount) " +
					" FROM   PhysicVirtueEntranceUpdate entry, SecAdditionalDef sad, " +
					" Member mb, IsinsMic im ,AccsInMbr acc " +
					" WHERE  entry.opStat='GR' " +
					" and entry.statusCode='P' " +
					" and entry.addDefOid=sad.objid " +
					" and entry.mbrIdOid=mb.objid " +
					" and entry.isinMicOid=im.objid " +
					" and acc.account.objid=entry.invAccNoOid " +
					" GROUP BY entry.refNo , mb.mbrId,acc.mbrAccNo,im.isin.isin,sad.addDefCode " +
					" ORDER BY entry.refNo desc";

			session = HibernateUtil.getSession();
			Query<?> query1 = session.createQuery(queryString1);
			Query<?> query2 = session.createQuery(queryString2);
			iter = query1.iterate();
			iter2 = query2.iterate();
			int i = 0;
			while (iter.hasNext() && iter2.hasNext()) {
				Object[] record1 = (Object[]) iter.next();
				Object[] record2 = (Object[]) iter2.next();
				outBag.put("APPROVE_LIST", i, "REF_NO", ((BigDecimal) record1[0]).toString());
				outBag.put("APPROVE_LIST", i, "UYE", (String) record1[1]);
				outBag.put("APPROVE_LIST", i, "HESAP", (String) record1[2]);
				outBag.put("APPROVE_LIST", i, "ISIN", (String) record1[3]);
				outBag.put("APPROVE_LIST", i, "EK_TANIM", (String) record1[4]);
				outBag.put("APPROVE_LIST", i, "GIRIS_ADET", ((BigDecimal) record1[5]).toString());
				outBag.put("APPROVE_LIST", i, "IPTAL_ADET", ((BigDecimal) record2[5]).toString());
				i++;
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
	 * BP40AU EKRANINDAKİ ONAY DURUMUNDA BEKLEYEN İPTAL EDİLMESİ VE GÜNCELLENMESİ İSTENEN KAYITLARIN REFERANS NUMARALARI BAZINDA DETAYLARINI POPUPDAKİ TABLOYA DOLDURAN SERVİS
	 * 
	 * @param inBag serviceName: MKK_BP40_GET_DEMATERIAL_ENTRY_UPDATE_ENTRY_DETAIL
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP40_GET_DEMATERIAL_ENTRY_UPDATE_ENTRY_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP40_GET_DEMATERIAL_ENTRY_UPDATE_ENTRY_DETAIL)
 public static CSBag getDematerialUpdateEntryDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		Iterator iter = null;
		BigDecimal refNo;
		try {

			refNo = new BigDecimal(inBag.get("REF_NO").toString());

			String queryString = "SELECT entry,mb.mbrId,acc.mbrAccNo,im.isin.isin, " +
					" sad.addDefCode" +
					" FROM   PhysicVirtueEntranceUpdate entry, SecAdditionalDef sad, " +
					" Member mb, IsinsMic im ,AccsInMbr acc " +
					" WHERE  entry.refNo=:refNo " +
					" and entry.addDefOid=sad.objid " +
					" and entry.mbrIdOid=mb.objid " +
					" and entry.isinMicOid=im.objid " +
					" and acc.account.objid=entry.invAccNoOid ";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(queryString);
			query.setParameter("refNo", refNo);

			iter = query.iterate();
			int i = 0;
			while (iter.hasNext()) {
				Object[] record = (Object[]) iter.next();
				PhysicVirtueEntranceUpdate phyVirEntUpdate = (PhysicVirtueEntranceUpdate) record[0];
				outBag.put("ENTRY_DETAIL", i, "REF_NO", phyVirEntUpdate.getRefNo().toString());
				outBag.put("ENTRY_DETAIL", i, "UYE", (String) record[1]);
				outBag.put("ENTRY_DETAIL", i, "HESAP", (String) record[2]);
				outBag.put("ENTRY_DETAIL", i, "ISIN", (String) record[3]);
				outBag.put("ENTRY_DETAIL", i, "EK_TANIM", (String) record[4]);
				outBag.put("ENTRY_DETAIL", i, "DEMAT_REF_NO", phyVirEntUpdate.getDematRefNo().toString());
				outBag.put("ENTRY_DETAIL", i, "TERTIP", phyVirEntUpdate.getOrderName());
				outBag.put("ENTRY_DETAIL", i, "TERTIP_GRUP", phyVirEntUpdate.getOrderGroup());
				outBag.put("ENTRY_DETAIL", i, "NH", phyVirEntUpdate.getToBearerOrToName());
				outBag.put("ENTRY_DETAIL", i, "KUPUR", phyVirEntUpdate.getShareName().toString());
				outBag.put("ENTRY_DETAIL", i, "BASLANGIC_SERI_NO", phyVirEntUpdate.getStartSrNo().toString());
				outBag.put("ENTRY_DETAIL", i, "BITIS_SERI_NO", phyVirEntUpdate.getEndSrNo().toString());

				Currency curr = CacheHelper.getCacheByOid(phyVirEntUpdate.getCurrencyOid(), Currency.class);

				if (curr == null)
					throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));

				outBag.put("ENTRY_DETAIL", i, "DOVIZ", curr.getCurrencyCode());
				outBag.put("ENTRY_DETAIL", i, "TEMETTU", phyVirEntUpdate.getDivCouponNo());
				outBag.put("ENTRY_DETAIL", i, "YENI_PAY", phyVirEntUpdate.getPriorCouponNo());
				outBag.put("ENTRY_DETAIL", i, "STATUS_CODE", phyVirEntUpdate.getStatusCode());
				outBag.put("ENTRY_DETAIL", i, "OP_DATE", phyVirEntUpdate.getProcessDate().toString());
				i++;
				HibernateUtil.evict(phyVirEntUpdate);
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
	 * BP40 EKRANINDAKİ İPTAL EDİLMESİ ve GÜNCELLENMESİ İSTENEN KAYITLARIN BİLGİLERİNİ SEC_DEMATERIAL_UPDATE_ENTRIES TABLOSUNA DOLDURAN AURORA SERVİSİ
	 * 
	 * @param inBag serviceName: MKK_BP40_DEMATERIAL_UPDATE_REQUEST_APPROVAL
	 * @return outBag
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP40_DEMATERIAL_UPDATE_REQUEST_APPROVAL)
 public static CSBag approveDematEntryChanges(CSBag inBag) throws CSException {
		SP spUpdate = new SP();
		CSBag outBag = new CSBag();

		try {
			int typeCount = inBag.getSize("TABLE");
			boolean selected = false;
			for (int i = 0; i < typeCount; i++) {
				if (inBag.get("TABLE", i, "SELECTED").toString().equals("1")) {
					selected = true;
					break;
				}
				else
					continue;
			}
			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");
			if (!KSPConstants.MKK_CODE.equals(CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString()))
				ExceptionHandler.throwCSException("Mesajı gönderen MKK olmalıdır.  ");

			spUpdate.impose(inBag.expose());
			spUpdate.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_BP40_UPDATE_APPROVE));
			spUpdate.put("ORDER_INDEX", "1");

			spUpdate.setServiceName(MksServiceEnum.BP40_APPROVE_DEMATERIAL_UPDATE_ENTRIES);
			ServiceExecuter.execute(spUpdate);

			outBag.put("CORE_MESSAGE", "Seçilen görev başarıyla gerçekleştirildi.");
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * BP40 EKRANINDAKİ İPTAL EDİLMESİ ve GÜNCELLENMESİ İSTENEN KAYITLARIN BİLGİLERİNİ SEC_DEMATERIAL_UPDATE_ENTRIES TABLOSUNA DOLDURAN AURORA SERVİSİ
	 * 
	 * @param inBag serviceName: MKK_BP40_DEMATERIAL_UPDATE_REQUEST_CANCEL
	 * @return outBag
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP40_DEMATERIAL_UPDATE_REQUEST_CANCEL)
 public static CSBag cancelDematEntryChanges(CSBag inBag) throws CSException {

		SP spUpdate = new SP();
		CSBag outBag = new CSBag();

		try {
			int typeCount = inBag.getSize("TABLE");
			boolean selected = false;
			for (int i = 0; i < typeCount; i++) {
				if (inBag.get("TABLE", i, "SELECTED").toString().equals("1")) {
					selected = true;
					break;
				}
				else
					continue;
			}
			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");
			if (!KSPConstants.MKK_CODE.equals(CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString()))
				ExceptionHandler.throwCSException("Mesajı gönderen MKK olmalıdır.  ");

			spUpdate.impose(inBag.expose());
			spUpdate.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_BP40_UPDATE_CANCEL,
					CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString()));
			spUpdate.put("ORDER_INDEX", "1");

			spUpdate.setServiceName(MksServiceEnum.BP40_CANCEL_DEMATERIAL_UPDATE_ENTRIES);
			ServiceExecuter.execute(spUpdate);

			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}
