package tr.com.mkk.ksp.redemption;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.securities.orm.Isin;


/**
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
@Component(name = MksComponent.Redemption)
public class IK68 {
	/**
	 * Service Type : MKS service BATCH Service Name: DDBS_ITFA_IK68_BATCH
	 * 
	 * @throws KSPException
	 * @throws CSException Spect : http://confluence.mkk.com.tr/pages/viewpage.action?pageId= 12455025
	 */
	@MksService(serviceName = MksServiceEnum.DDBS_ITFA_IK68_BATCH)
	public SP process(SP spin) throws KSPException {

		SP spout = new SP();
		Session session = null;
		SP odemeYapilacakKiymet = new SP();
		SP secClassCodeSP = new SP();
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();

			SP oykSP;
			if (spin.existsKey("ISLEM_TURU") && spin.existsKey("ISIN")) {
				String isinMicOid = RedemptionUtil.call_GET_DEFINED_ISINMIC(new SP().put("ISIN", spin.getAsString("ISIN"))).getAsString("ISIN_MIC_OID");
				secClassCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
				secClassCodeSP.put("ISIN_MIC_OID", isinMicOid);
				secClassCodeSP = ServiceExecuter.execute(secClassCodeSP);
				String secClassCode = secClassCodeSP.getAsString("SEC_CLASS_CODE");

				if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DBA)) {
					odemeYapilacakKiymet.put("ISIN_MIC_OID", isinMicOid);
					odemeYapilacakKiymet.put("VADE_TARIHI", new MKKDateTime(true).toDateString());
					odemeYapilacakKiymet.put("ISLEM_TURU", spin.getAsString("ISLEM_TURU"));
					odemeYapilacakKiymet.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
					odemeYapilacakKiymet.put("TCMB_RAPOR_FLAG", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
					odemeYapilacakKiymet.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
					oykSP = ServiceExecuter.executeInNewTx(odemeYapilacakKiymet);
					
					orderSum += RedemptionUtil.createOdemeBilgileri(spin.getAsString("MESSAGE_OID"), KSPConstants.SECURITY_CLASS_CODE_DBA, oykSP.getAsString("OYK_OID"));
				}
			}
			else {
				SP temp = new SP();

				// DBA_DESC listesinde İtfa Hak Sahipliği Tarihi= Güncel
				// Tarihten 1 gün öncesi olan kıymetler bulunarak
				// bu kıymetler için DIBS_ODEME_YAPILACAK_KIYMET listesine aşağıdaki
				// bilgiler ile yeni kayıt eklenir.
				temp = new SP();
				temp.setServiceName(MksServiceEnum.SECURITY_RETURN_DBA_BY_HAK_SAHIPLIGI_TARIHI);
				temp = ServiceExecuter.execute(temp);

				for (int i = 0; i < temp.getSize("LIST"); i++) {
					orderSum++;
					odemeYapilacakKiymet.clear();
					Isin isin = session.get(Isin.class, temp.getAsString("LIST", i, "ISIN_OID"));
					RedemptionUtil.deleteOdemeYapilacakKiymet(isin.getIsinsMics().getObjid(), RedemptionConstants.ISLEM_TURU_ITFA,
							MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseOracleDateTimeFormattedString(temp.getAsString("LIST", i, "ITFA_HAK_SAHIPLIGI_TARIHI"))),
							RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);

					odemeYapilacakKiymet.put("ISIN_MIC_OID", isin.getIsinsMics().getObjid());
					odemeYapilacakKiymet.put("VADE_TARIHI",
							MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseOracleDateTimeFormattedString(temp.getAsString("LIST", i, "ITFA_HAK_SAHIPLIGI_TARIHI"))));
					odemeYapilacakKiymet.put("ISLEM_TURU", RedemptionConstants.ISLEM_TURU_ITFA);
					odemeYapilacakKiymet.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
					odemeYapilacakKiymet.put("TCMB_RAPOR_FLAG", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
					odemeYapilacakKiymet.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
					oykSP = ServiceExecuter.executeInNewTx(odemeYapilacakKiymet);
					
					orderSum += RedemptionUtil.createOdemeBilgileri(spin.getAsString("MESSAGE_OID"), KSPConstants.SECURITY_CLASS_CODE_DBA, oykSP.getAsString("OYK_OID"));
				}

				// DBA_COUPON_DESC listesinde Kıymet Sınıfı= “DBA” olan ve Hak Sahipliği
				// Tarihi = Güncel Tarih olan
				// kıymetler bulunarak bu kıymetler için DIBS_ODEME_YAPILACAK_KIYMET
				// listesine aşağıdaki bilgiler
				// ile yeni kayıt eklenir.

				temp = new SP();
				temp.setServiceName(MksServiceEnum.DDBS_GET_DBA_COUPON_BY_SECCLASS_FAIZODEME_TARIHI);
				temp.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_DBA);
				temp.put("HAK_SAHIPLIGI_TARIHI", MKKDateTimeUtil.addDays(new MKKDateTime(true), -1).toString());
				temp = ServiceExecuter.execute(temp);

				for (int i = 0; i < temp.getSize("DC_LIST"); i++) {
					orderSum++;
					SP isinMicSp = new SP();
					isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
					isinMicSp.put("ISIN_OID", temp.getAsString("DC_LIST", i, "ISIN_OID"));
					isinMicSp.put("MIC", KSPConstants.MICS_XIST);
					isinMicSp = ServiceExecuter.execute(isinMicSp);
					odemeYapilacakKiymet.clear();
					RedemptionUtil.deleteOdemeYapilacakKiymet(isinMicSp.getAsString("ISIN_MIC_OID"), RedemptionConstants.ISLEM_TURU_KUPON,
							temp.getAsString("DC_LIST", i, "HAK_SAHIPLIGI_TARIHI"), RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
					odemeYapilacakKiymet.put("ISIN_MIC_OID", isinMicSp.getAsString("ISIN_MIC_OID"));
					odemeYapilacakKiymet.put("VADE_TARIHI", temp.getAsString("DC_LIST", i, "HAK_SAHIPLIGI_TARIHI"));
					odemeYapilacakKiymet.put("ISLEM_TURU", RedemptionConstants.ISLEM_TURU_KUPON);
					odemeYapilacakKiymet.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
					odemeYapilacakKiymet.put("TCMB_RAPOR_FLAG", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
					odemeYapilacakKiymet.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
					oykSP = ServiceExecuter.executeInNewTx(odemeYapilacakKiymet);
					
					orderSum += RedemptionUtil.createOdemeBilgileri(spin.getAsString("MESSAGE_OID"), KSPConstants.SECURITY_CLASS_CODE_DBA, oykSP.getAsString("OYK_OID"));
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spout;
	}

	public static SP cancelInstructionsByIsinMicOid(String isinMicOid, String msgIdOid) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select inst from Instruction inst " +
					" where inst.isinsMicOid =:isinMicOid " +
					" and inst.instStat not in ('IK', 'OK') " +
					" and :date <= concat(to_char(inst.vlEndDate,'yyyymmdd'),to_char(inst.vlEndTime)) ");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("date", new MKKDateTime().toDateTimeString());
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Instruction ins = (Instruction) list.get(i);
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.MKK_INST_CANCEL_ONLY_INSTRUCTION);
				temp.put("MKK_INST_CANCEL_OID", ins.getObjid());
				temp.put("MKK_INST_CANCEL_TYPE", KSPConstants.KALAN_IPTAL);
				temp.put("MKK_INST_MSG_ID_OID", msgIdOid);
				ServiceExecuter.execute(temp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

}