package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;

/**
 * @author vdogan
 * @ex-author otortop
 *
 */

public class BP38AU extends AuroraScreenUI {

	/**
	 * BP38AU EKRANINDAKİ İPTAL EDİLMESİ İSTENEN KAYITLARIN BİLGİLERİNİ İPTAL EDİLECEKLER TABLOSUNA DOLDURAN AURORA SERVİSİ
	 * 
	 * @param inBag serviceName: MKK_BP38_GET_DEMATERIAL_ENTRIES
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP38_GET_DEMATERIAL_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP38_GET_DEMATERIAL_ENTRIES)
 public static CSBag getDematerialEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		Iterator iter = null;
		try {
			String refNo = inBag.get("REFERANS_NO").toString(); // REFERANS_NO
			String orderName = inBag.get("TERTIP").toString(); // TERTİP
			String shareName = inBag.get("KUPUR").toString(); // KÜPÜR
			String startSrNo = inBag.get("BASLANGIC_SERI_NO").toString(); //
			String endSrNo = inBag.get("BITIS_SERI_NO").toString(); //

			String queryString = " SELECT entry.objid,mb.mbrId,acc.mbrAccNo,im.isin.isin, " +
					" sad.addDefCode,entry.orderName,entry.orderGroup, " +
					" entry.startSrNo,entry.endSrNo,entry.toBearerOrToName, " +
					" entry.divCouponNo,entry.priorCouponNo,entry.shareName, " +
					" entry.currencyOid,entry.amount, " +
					" entry.mbrIdOid,entry.addDefOid,entry.isinMicOid, " +
					" entry.invAccNoOid,cur.currencyCode " +
					" FROM PhysicVirtueEntrance entry, SecAdditionalDef sad," +
					" AccsInMbr acc, Member mb, IsinsMic im ,Currency cur" +
					" WHERE entry.opStat='KO' " +
					" and entry.addDefOid=sad.objid " +
					" and entry.mbrIdOid=mb.objid " +
					" and entry.isinMicOid=im.objid " +
					" and acc.account.objid=entry.invAccNoOid " +
					" and cur.objid=entry.currencyOid ";

			if (!"".equals(refNo) && null != refNo) {
				queryString += " and entry.refNo=:refNo ";
			}
			if (!"".equals(orderName) && null != orderName) {
				queryString += " and entry.orderName=:orderName ";
			}
			if (!"".equals(shareName) && null != shareName) {
				queryString += " and entry.shareName=:shareName ";
			}
			if (!"".equals(startSrNo) && null != startSrNo) {
				queryString += " and entry.startSrNo=:startSrNo ";
			}
			if (!"".equals(endSrNo) && null != endSrNo) {
				queryString += " and entry.endSrNo=:endSrNo ";
			}

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(queryString);

			if (inBag.existsBagKey("REFERANS_NO"))
				query.setParameter("refNo", new BigDecimal(refNo));
			if (!"".equals(orderName) && null != orderName)
				query.setParameter("orderName", orderName);
			if (!"".equals(shareName) && null != shareName)
				query.setParameter("shareName", new BigDecimal(shareName));
			if (!"".equals(startSrNo) && null != startSrNo)
				query.setParameter("startSrNo", new BigDecimal(startSrNo));
			if (!"".equals(endSrNo) && null != endSrNo)
				query.setParameter("endSrNo", new BigDecimal(endSrNo));

			iter = query.iterate();
			int i = 0;

			while (iter.hasNext()) {
				Object[] record = (Object[]) iter.next();
				outBag.put("DEMAT_LIST", i, "OBJID", (String) record[0]);
				outBag.put("DEMAT_LIST", i, "UYE", (String) record[1]);
				outBag.put("DEMAT_LIST", i, "HESAP", (String) record[2]);
				outBag.put("DEMAT_LIST", i, "ISIN", (String) record[3]);
				outBag.put("DEMAT_LIST", i, "EK_TANIM", (String) record[4]);
				outBag.put("DEMAT_LIST", i, "TERTIP", (String) record[5]);
				outBag.put("DEMAT_LIST", i, "SERI", (String) record[6]);
				outBag.put("DEMAT_LIST", i, "BASLANGIC_SERI_NO", ((BigDecimal) record[7]).toString());
				outBag.put("DEMAT_LIST", i, "BITIS_SERI_NO", ((BigDecimal) record[8]).toString());
				outBag.put("DEMAT_LIST", i, "HN", (String) record[9]);
				outBag.put("DEMAT_LIST", i, "TEMETTU", (String) record[10]);
				outBag.put("DEMAT_LIST", i, "YENI_PAY", (String) record[11]);
				outBag.put("DEMAT_LIST", i, "KUPUR", ((BigDecimal) record[12]).toString());
				outBag.put("DEMAT_LIST", i, "DOVIZ_KODU", (String) record[13]);
				outBag.put("DEMAT_LIST", i, "ADET", ((BigDecimal) record[14]).toString());
				outBag.put("DEMAT_LIST", i, "MBR_ID_OID", ((String) record[15]).toString());
				outBag.put("DEMAT_LIST", i, "ADD_DEF_CODE_OID", ((String) record[16]).toString());
				outBag.put("DEMAT_LIST", i, "ISIN_MIC_OID", ((String) record[17]).toString());
				outBag.put("DEMAT_LIST", i, "INV_ACC_NO_OID", ((String) record[18]).toString());
				outBag.put("DEMAT_LIST", i, "DOVIZ", ((String) record[19]).toString());
				outBag.put("DEMAT_LIST", i, "INDEX", (String.valueOf(i)));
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
	 * BP38AU EKRANINDAKİ İPTAL EDİLMESİ VE GÜNCELLENMESİ İSTENEN KAYITLARIN İSTEK BİLGİLERİNİ KAYDEDEN SERVİS
	 * 
	 * @param inBag serviceName: MKK_BP38_SAVE_DEMATERIAL_ENTRY_CHANGE_REQUESTS
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP38_SAVE_DEMATERIAL_ENTRY_CHANGE_REQUESTS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP38_SAVE_DEMATERIAL_ENTRY_CHANGE_REQUESTS)
 public static CSBag saveDematerialEntryChangeRequests(CSBag inBag) throws CSException {

		SP spUpdate = new SP();
		CSBag outBag = new CSBag();

		try {
			int typeCount = inBag.getSize("CTABLE");
			boolean selected = false;
			for (int i = 0; i < typeCount; i++) {
				if (inBag.get("CTABLE", i, "SELECTED").toString().equals("1")) {
					selected = true;
					break;
				}
				else
					continue;
			}
			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");
			selected = false;
			typeCount = inBag.getSize("NTABLE");
			for (int i = 0; i < typeCount; i++) {
				if (inBag.get("NTABLE", i, "SELECTED").toString().equals("1")) {
					selected = true;
					break;
				}
				else
					continue;
			}
			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");
			if (!KSPConstants.TAKASBANK_CODE.equals(CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString()))
				ExceptionHandler.throwCSException("Mesajı gönderen Takasbank olmalıdır.  ");

			spUpdate.impose(inBag.expose());
			spUpdate.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_BP38_UPDATE_REQUEST,
					CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString()));
			spUpdate.put("ORDER_INDEX", "1");

			spUpdate.setServiceName(MksServiceEnum.BP38_SAVE_DEMATERIAL_UPDATE_ENTRIES);
			ServiceExecuter.execute(spUpdate);

			createScreenMessage(outBag, "Seçilen görev başarıyla gerçekleştirildi.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}
