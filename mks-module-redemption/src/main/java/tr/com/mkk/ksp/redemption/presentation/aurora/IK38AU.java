/*
 * Created on 19.09.2008
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.redemption.presentation.aurora;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;

public class IK38AU extends AuroraScreenUI {
	/**
	 * MKK_DIBS_ITFA_IK38_LISTELE
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK38_LISTELE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DIBS_ITFA_IK38_LISTELE)
 public static CSBag dibsIK38Listele(CSBag inbag) throws CSException {
		Session session = null;
		CSBag bagout = new CSBag();

		try {
			session = HibernateUtil.getSession();

			String isin = "";
			String odemeTarihi = "";
			String opStat = "";
			StringBuilder queryStr = new StringBuilder();
			queryStr.append("select distinct oyk.refNo, im.isin.isin, oyk.vadeTarihi, aim.memberByMbrIdOid.mbrId, aim.mbrAccNo, vd.objid, oyk.objid ");
			queryStr.append("from OdemeYapilacakKiymet as oyk, IsinsMic as im, VarantKiymetItfaDetay as vkid, VarantDesc as vd, AccsInMbr as aim ");
			queryStr.append("where oyk.isinMicOid = im.objid and vkid.varantDescOid = vd.objid and vd.isin.objid = im.isin.objid ");
			queryStr.append("and vkid.distMbrIdOid = aim.memberByMbrIdOid and vkid.distAccOid = aim.account.objid ");
			queryStr.append("and oyk.islemTuru =:islemTuru ");

			if (!StringUtils.isEmpty(inbag.get("OP_STAT").toString())) {
				opStat = inbag.get("OP_STAT").toString();
				queryStr.append("and oyk.opStat = :opStat ");
			}

			if (!StringUtils.isEmpty(inbag.get("ISIN").toString())) {
				isin = inbag.get("ISIN").toString();
				queryStr.append("and im.isin.isin = :isin ");
			}

			if (!StringUtils.isEmpty(inbag.get("ODEME_TARIHI").toString())) {
				odemeTarihi = inbag.get("ODEME_TARIHI").toString();
				queryStr.append("and oyk.vadeTarihi = to_date(:odemeTarihi, 'yyyymmdd') ");
			}

			Query<?> query = session.createQuery(queryStr.toString());
			query.setParameter("islemTuru", RedemptionConstants.ISLEM_TURU_DAGITIM);

			if (!StringUtils.isEmpty(opStat)) {
				query.setParameter("opStat", opStat);
			}
			if (!StringUtils.isEmpty(isin)) {
				query.setParameter("isin", isin);
			}

			if (!StringUtils.isEmpty(odemeTarihi)) {
				query.setParameter("odemeTarihi", odemeTarihi);
			}

			List<?> resultList = query.list();

			for (int i = 0; i < resultList.size(); i++) {
				Object[] bagList = (Object[]) resultList.get(i);

				bagout.put("TABLE", i, "REF_NO", bagList[0].toString());
				bagout.put("TABLE", i, "ISIN", bagList[1].toString());
				bagout.put("TABLE", i, "ODEME_TARIHI", MKKDateTimeUtil.formatAsMKKDate((Date) bagList[2]));
				bagout.put("TABLE", i, "DIST_MBR_ID", bagList[3].toString());
				bagout.put("TABLE", i, "DIST_ACC_NO", bagList[4].toString());
				bagout.put("TABLE", i, "VD_OBJID", bagList[5].toString());
				bagout.put("TABLE", i, "DOYK_OBJID", bagList[6].toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return bagout;
	}

	/**
	 * MKK_DIBS_ITFA_IK38_DETAY_GOSTER
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK38_DETAY_GOSTER, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DIBS_ITFA_IK38_DETAY_GOSTER)
 public static CSBag dibsIK38DetayGoster(CSBag inbag) throws CSException {
		Session session = null;
		CSBag bagout = new CSBag();

		try {
			String opType = "";
			session = HibernateUtil.getSession();
			if (StringUtils.isEmpty(inbag.get("VD_OBJID").toString()))
				throw new CSException(1, "Lütfen geçerli bir kayıt seçiniz!");

			if (inbag.existsBagKey("OP_TYPE"))
				opType = inbag.get("OP_TYPE").toString();
			StringBuilder queryStr = new StringBuilder();
			queryStr.append("select i.isin, vkid.ratio from Isin as i, VarantKiymetItfaDetay as vkid ");
			queryStr.append("where vkid.redemptionIsinOid = i.objid and vkid.varantDescOid=:vdObjid");

			Query<?> query = session.createQuery(queryStr.toString());
			query.setParameter("vdObjid", inbag.get("VD_OBJID").toString());

			List<?> resultList = query.list();

			for (int i = 0; i < resultList.size(); i++) {
				Object[] bagList = (Object[]) resultList.get(i);

				bagout.put("TABLE", i, "DIST_ISIN", bagList[0].toString());
				bagout.put("TABLE", i, "RATIO", bagList[1].toString());
			}
			queryStr = new StringBuilder();
			queryStr.append("select aim.memberByMbrIdOid.mbrId, im.isin.isin, sum(ob.nominal), im2.isin.isin, sum(ob.odemeTutari) ");
			queryStr.append("from IsinsMic as im, AccsInMbr as aim, OdemeBilgileri as ob, IsinsMic as im2 ");
			queryStr.append("where ob.csdAccIdOid = aim.account.objid ");
			queryStr.append("and ob.odemeYapilacakKiymet.isinMicOid = im.objid ");
			queryStr.append("and ob.isinMicOid = im2.objid ");
			queryStr.append("and ob.odemeYapilacakKiymet.objid =:doykObjid ");
			queryStr.append((opType.equals("") ? " " : "and ob.opStat = '" + opType + "' "));
			queryStr.append("group by aim.memberByMbrIdOid.mbrId, im.isin.isin, im2.isin.isin");

			query = session.createQuery(queryStr.toString());
			query.setParameter("doykObjid", inbag.get("DOYK_OBJID").toString());
			resultList = query.list();

			for (int i = 0; i < resultList.size(); i++) {
				Object[] bagList = (Object[]) resultList.get(i);
				bagout.put("DOB_TABLE", i, "UYE", bagList[0].toString());
				bagout.put("DOB_TABLE", i, "ISIN", bagList[1].toString());
				bagout.put("DOB_TABLE", i, "TOTAL_NOMINAL", bagList[2].toString());
				bagout.put("DOB_TABLE", i, "DIST_ISIN", bagList[3].toString());
				bagout.put("DOB_TABLE", i, "DIST_AMOUNT", bagList[4].toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return bagout;
	}

	/**
	 * MKK_DIBS_ITFA_IK38_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK38_PROCESS)
 public static CSBag dibsIK38Process(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout = new SP();

		String purpose = inbag.get("PURPOSE").toString();

		try {

			SPUtil.copyCSBagIntoSP(inbag, spout);
			MksServiceEnum serviceName = null;
			if (RedemptionConstants.PURPOSE_IK38_GIRIS.equals(purpose)) {
				serviceName = MksServiceEnum.DIBS_ITFA_IK38_NEW;
			}
			else if (RedemptionConstants.PURPOSE_IK38_ONAY.equals(purpose)) {
				serviceName = MksServiceEnum.DIBS_ITFA_IK38_APPROVE;
			}
			else if (RedemptionConstants.PURPOSE_IK38_IPTAL.equals(purpose)) {
				serviceName = MksServiceEnum.DIBS_ITFA_IK38_CANCEL;
			}
			else
				ExceptionHandler.throwCSException("Lütfen Giriş, Onay ya da İptal seçeneklerinden birisini seçiniz!");

			spout = createMessage(inbag, KSPConstants.ITFA, purpose);

			if (StringUtils.isEmpty(inbag.get("VD_OBJID").toString()))
				ExceptionHandler.throwCSException("Lütfen listele butonuna basınız!");

			if (StringUtils.isEmpty(inbag.get("DOYK_OBJID").toString()))
				ExceptionHandler.throwCSException("Lütfen bir kaydı seçip detay görüntüle butonuna basınız!");

			spout.put("DOYK_OBJID", inbag.get("DOYK_OBJID").toString());
			spout.put("VD_OBJID", inbag.get("VD_OBJID").toString());
			spout.setServiceName(serviceName);
			ServiceExecuter.execute(spout);

			createScreenMessage(outBag, "Mesajınız " + spout.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}
