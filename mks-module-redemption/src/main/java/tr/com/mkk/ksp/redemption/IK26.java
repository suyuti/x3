package tr.com.mkk.ksp.redemption;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.securities.orm.VarantDesc;
import tr.com.mkk.ksp.trade.orm.SettlementCalender;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Redemption)
public class IK26 {
	
	private static final String DET_CLASS_CODE_TAV = "TAV";
	private static final String DET_CLASS_CODE_TSV = "TSV";
	private static final String SP_PARAM_VARANT_DESC_OID = "VARANT_DESC_OID";
	
	
	/**
	 * DIBS_ITFA_PROCESS_IDENTIFY_VARANT_ITFA_HOLDERS
	 * 
	 * @param deleteDate
	 * 
	 * @throws KSPException
	 *
	 */

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_PROCESS_IDENTIFY_VARANT_ITFA_HOLDERS)
	public SP processIdentifyVarantItfaHolders(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		String islemTarihi = null;
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();

			String logPrefix = "IK26BATCH >> ";

			String todayStr = new MKKDateTime(true).toDateString();
			

			if (SettlementCalendarUtil.isExchangeDateDefined(todayStr, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI)) {

				String prevExchTranDate = SettlementCalendarUtil.getExchTranDateFirstBefore(todayStr, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);

				List<SettlementCalender> exchTranDateList = SettlementCalendarUtil.getExchTranDateList(prevExchTranDate, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);

				SP processVarantSP = new SP(spin);
				processVarantSP.remove("XML");
				processVarantSP.setServiceName(MksServiceEnum.IK26_PROCESS_VARANT_ITFA);
				
				for (SettlementCalender exchTranDate : exchTranDateList) {

					islemTarihi = exchTranDate.getExchTranDate();

					logPrefix = "IK26BATCH [" + islemTarihi + "] >> ";

					 // VARANT_DESC tablosunda son islem tarihi = islem tarihi olan kayıtlar çekilir.
					StringBuilder queryBuilder = new StringBuilder();
					queryBuilder.append("select vd from VarantDesc vd ");
					queryBuilder.append(" where vd.itfaYontemCesidi in (:itfaYontemCesidi, :itfaYontemCesidi2)");
					queryBuilder.append("   and vd.opStat = 'ON' ");
					queryBuilder.append("   and ((vd.sonIslemTarihi = to_date(:sonIslemTarihi,'YYYYMMDD') and vd.nakavtTarihi is null) or (vd.nakavtTarihi is not null and vd.nakavtTarihi = to_date(:nakavtTarihi,'YYYYMMDD')))");
					
					Query<VarantDesc> queryVarantDesc = session.createQuery(queryBuilder.toString());
					queryVarantDesc.setParameter("nakavtTarihi", islemTarihi);
					queryVarantDesc.setParameter("sonIslemTarihi", islemTarihi);
					queryVarantDesc.setParameter("itfaYontemCesidi", RedemptionConstants.ITFA_YONTEM_NAKIT_ODEME);
					queryVarantDesc.setParameter("itfaYontemCesidi2", RedemptionConstants.ITFA_YONTEM_NAKIT_KIYMET_ODEME);

					List<VarantDesc> varantDescList = queryVarantDesc.list();
					
					int totalVarantSize = varantDescList.size();
					orderSum+= totalVarantSize;
					
					MkkLogger.log(MkkLevel.INFO, logPrefix + "Islenecek Toplam Varant Sayisi: " + totalVarantSize);
					
					if (totalVarantSize > 0) {
						for (VarantDesc varantDesc : varantDescList) {
							
							processVarantSP.put(SP_PARAM_VARANT_DESC_OID, varantDesc.getObjid());
							ServiceExecuter.executeBatchInQueue(processVarantSP, JMSConstants.WEBLOGIC_JMS_REDEMPTION_QUEUENAME);
						}
					}
				}
			}
			
			String resultMessage = "Görev başarılı olarak çalıştırıldı. Toplam " + orderSum + " adet mesaj çalıştırılmak üzere kuyruğa yollandı.";
			MkkLogger.log(MkkLevel.INFO, logPrefix + resultMessage);
			spout.put("RUN_DESC", resultMessage);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.IK26_PROCESS_VARANT_ITFA)
	public SP processVarantItfa(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			
			VarantDesc varantDesc = session.get(VarantDesc.class, spin.getAsString("VARANT_DESC_OID"));
			
			String logPrefix = "IK26_processVarantItfa [ " + varantDesc.getObjid() + " ] >> ";

			MkkLogger.log(MkkLevel.INFO, logPrefix + "processing");

			SP isinsMic = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC)
			        .put("ISIN", varantDesc.getIsin().getIsin())
			        .put("MIC", KSPConstants.MICS_XIST));
			
			if (!isinsMic.existsKey("ISIN_MIC_OID"))
				throw new KSPException(ErrorConstants.H010_errorCode, "ISIN + MIC kodu, MENKUL KIYMET listesinde bulunmalıdır.");

			SP odemeYapilacakKiymet = new SP();
			odemeYapilacakKiymet.put("ISIN_MIC_OID", isinsMic.getAsString("ISIN_MIC_OID"));
			if (isinsMic.getAsString("DET_CLASS_CODE").equals(DET_CLASS_CODE_TAV) || isinsMic.getAsString("DET_CLASS_CODE").equals(DET_CLASS_CODE_TSV)) {
				odemeYapilacakKiymet.put("VADE_TARIHI", null != varantDesc.getNakavtTarihi()
				        ? SettlementCalendarUtil.getSettlementDateNdayBeforeAfter(
				                MKKDateTimeUtil.formatAsMKKDate(varantDesc.getNakavtTarihi()), KSPConstants.MICS_XIST,
				                KSPConstants.HISSE_SENEDI_PIYASASI,
				                KSPConstants.NDAY_AFTER, 3)
				        : SettlementCalendarUtil.getSettlementDateNdayBeforeAfter(
				                MKKDateTimeUtil.formatAsMKKDate(varantDesc.getSonIslemTarihi()), KSPConstants.MICS_XIST,
				                KSPConstants.HISSE_SENEDI_PIYASASI,
				                KSPConstants.NDAY_AFTER, 3));
			}
			else
				odemeYapilacakKiymet.put("VADE_TARIHI", MKKDateTimeUtil.formatAsMKKDate(varantDesc.getItfaVadeTarihi()));

			odemeYapilacakKiymet.put("VARANT_SON_ISLEM_TARIHI",  null != varantDesc.getNakavtTarihi() ? ""  : MKKDateTimeUtil.formatAsMKKDate(varantDesc.getSonIslemTarihi()));
			odemeYapilacakKiymet.put("ISLEM_TURU", RedemptionConstants.ISLEM_TURU_ITFA);
			odemeYapilacakKiymet.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
			odemeYapilacakKiymet.put("TCMB_RAPOR_FLAG", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
			odemeYapilacakKiymet.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
			SP oykSP = ServiceExecuter.executeInNewTx(odemeYapilacakKiymet);
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "Odeme Bilgileri Cagriliyor >> VADE_TARIHI :" + odemeYapilacakKiymet.getAsString("VADE_TARIHI"));

			RedemptionUtil.createOdemeBilgileri(spin.getAsString("MESSAGE_OID"), KSPConstants.SECURITY_CLASS_CODE_VARANT, oykSP.getAsString("OYK_OID"), true, varantDesc.getObjid());

			spout.put("RUN_DETAIL",  varantDesc.getObjid() + " >> varant başarılı bir şekilde işlendi.");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.FATAL, spin.getAsString("VARANT_DESC_OID") + " objid li varant kaydı işlenirken hata alındı !!", e);
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}
}