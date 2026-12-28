/*
 * 
 * Created on 06.Haz.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.redemption;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Redemption)
public class IK18 {

	public static final String HESAP_IHRACSAT = "IHRACSAT";

	private static final String[] PROCESS_TYPE_LIST_COUPON = new String[] {
			RedemptionConstants.ISLEM_TURU_KUPON };

	private static final String[] PROCESS_TYPE_LIST_FUND = new String[] {
			RedemptionConstants.ISLEM_TURU_ITFA,
			RedemptionConstants.ISLEM_TURU_DAGITIM };

	private static final String[] PROCESS_TYPE_LIST_EXCEPT_FUND = new String[] {
			RedemptionConstants.ISLEM_TURU_ITFA,
			RedemptionConstants.ISLEM_TURU_DAGITIM,
			RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA };

	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK18)
	public SP process_IK18_ITFASI_GERCEKLESEN_KIYMET_BAKIYESI_SILME(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			String odemeYapilacakKiymetOID = spin.getAsStringNotFound("ODEME_YAPILACAK_KIYMET_OID");

			MkkLogger.log(MkkLevel.INFO, "DIBS_ITFA_IK18 >> odemeYapilacakKiymetOID : " + odemeYapilacakKiymetOID);

			SP serviceSP = new SP();
			serviceSP.putAll(spin);

			if (StringUtils.isNotBlank(odemeYapilacakKiymetOID)) {
				if (isFundProcess(odemeYapilacakKiymetOID))
					processFonInQueue(serviceSP, odemeYapilacakKiymetOID);
				else if (isExceptFundProcess(odemeYapilacakKiymetOID))
					processExceptFonInQueue(serviceSP, odemeYapilacakKiymetOID);
				else if (isCouponProcess(odemeYapilacakKiymetOID))
					processCouponInQueue(serviceSP, odemeYapilacakKiymetOID);
			}

			RedemptionUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "İşlem başarıyla tamamlanmıştır.", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK18_BATCH)
	public SP process_IK18_ITFASI_GERCEKLESEN_KIYMET_BAKIYESI_SILME_BATCH(SP spin) throws KSPException {
		SP spout = new SP();
		int orderSum=0;
		try {
			SP serviceSP = new SP();
			serviceSP.putAll(spin);

			List<String> odemeYapilacakKiymetOIDList = new ArrayList<>();

			odemeYapilacakKiymetOIDList = getExceptFonList();
			orderSum+=odemeYapilacakKiymetOIDList.size();
			for (String tempOdemeYapilacakKiymetOID : odemeYapilacakKiymetOIDList)
				processExceptFonInQueue(serviceSP, tempOdemeYapilacakKiymetOID);

			odemeYapilacakKiymetOIDList = getFonList();
			orderSum+=odemeYapilacakKiymetOIDList.size();
			for (String tempOdemeYapilacakKiymetOID : odemeYapilacakKiymetOIDList)
				processFonInQueue(serviceSP, tempOdemeYapilacakKiymetOID);

			odemeYapilacakKiymetOIDList = getCouponList();
			orderSum+=odemeYapilacakKiymetOIDList.size();
			for (String tempOdemeYapilacakKiymetOID : odemeYapilacakKiymetOIDList)
				processCouponInQueue(serviceSP, tempOdemeYapilacakKiymetOID);

			RedemptionUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "İşlem başarıyla tamamlanmıştır.", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);

		return spout;
	}

	/**
	 * IK18_PROCESS_PACKAGE_EXCEPT_FON
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.IK18_PROCESS_PACKAGE_EXCEPT_FON, queueName = "REDEMPTION_QUEUE")
	public SP processPackageForExceptFon(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("IK18_PACKAGE_SIZE", "50").getKeyValue());			

			OdemeYapilacakKiymet oyk = (OdemeYapilacakKiymet) session.get(OdemeYapilacakKiymet.class, spin.getAsString("DOYK_OBJID"));

			String isinMicOid = oyk.getIsinMicOid();

			SP spIsinAmounts = RedemptionUtil.call_GET_ISIN_MIC_BALANCE_OF_INVESTORS(isinMicOid);
			
			
			List<SP> packagedList = new ArrayList<SP>();
			int index = 0;
			SP orderSP;

			spin.put(KSPConstants.JOB_QUERY_SIZE, spIsinAmounts.getSize("BALANCE"));
						
			for (int i = 0; i < spIsinAmounts.getSize("BALANCE"); i++) {
				orderSP = new SP();
				orderSP.put("ACCOUNT_OID", spIsinAmounts.getAsString("BALANCE", i, "ACCOUNT_OID"));
				orderSP.put("SUBACCOUNT_OID", spIsinAmounts.getAsString("BALANCE", i, "SUBACCOUNT_OID"));
				orderSP.put("BALANCE", spIsinAmounts.get("BALANCE", i, "BALANCE").toBigDecimal());
				orderSP.put("ADD_DEF_CODE_OID", spIsinAmounts.getAsString("BALANCE", i, "ADD_DEF_CODE_OID"));
				orderSP.put("DOYK_OBJID", spin.getAsString("DOYK_OBJID"));
				orderSP.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
				orderSP.put("ISIN_MIC_OID", isinMicOid);
				packagedList.add(index++,orderSP);
			}
			
			
			if (packagedList.size() > 0)
				PackageUtil.doPackaging(packagedList, packageSize, spin, spin.getAsString("MSG_FUNCTION_OID"), JMSConstants.WEBLOGIC_JMS_REDEMPTION_QUEUENAME, MksServiceEnum.IK18_PROCESS_ALL_EXCEPT_FON, true);

			MkkLogger.log(MkkLevel.INFO, "IK18_PROCESS_PACKAGE_EXCEPT_FON >> processPackageForExceptFon >> " + packagedList.size() + " adet kayit paketlendi. " );
	
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}
	
	
	/**
	 * IK18_PROCESS_ALL_EXCEPT_FON
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.IK18_PROCESS_ALL_EXCEPT_FON, queueName = "REDEMPTION_QUEUE")
	public SP processAllExceptFon(SP spin) throws KSPException {
		SP spout = new SP();
		SP executeSP = null;
		String packageId = "";
		String logPrefix = "";
		
		try {			
			List<SP> packageListSP = null;
			int totalCount = 0;
			
			packageId = spin.getAsString("PROCESS_PACKAGE_OID");
			logPrefix = "IK18_PROCESS_EXCEPT_FON >> processExceptFon >> MessageId: " + spin.getAsString("MESSAGE_OID") + " PackageId: " + packageId + " >> ";

			try {
				packageListSP = (List<SP>) PackageUtil.getPackageContent(packageId);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
				
				spout.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				spout.put("ERROR_CODE",     ErrorConstants.PKG01_errorCode);
				
				ExceptionHandler.throwException(e);
			}			
			
			if (packageListSP == null)
				return spout;
			
			for (SP packageSP : packageListSP) {
				executeSP = new SP();
				executeSP.putAll(packageSP);
				executeSP.putAll(spin);
				executeSP.setServiceName(MksServiceEnum.IK18_PROCESS_EXCEPT_FON);

				try {
					ServiceExecuter.executeInNewTx(executeSP);
					
					totalCount++;
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " hata aldi, SP: " + executeSP.exposeAsXML() + " Hata: " + e.getMessage());
				}

			}

			spout.put("RUN_DETAIL", logPrefix + "Islenen paket sayisi: [" + packageListSP.size() + "] toplam kayit sayisi: [" + totalCount + "]");
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + " basariyla bitti: " + new MKKDateTime(false).toTimeString(":") + " Islenen paket sayisi: [" + packageListSP.size() + "] toplam kayit sayisi: [" + totalCount + "]");			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}
	
	
	/**
	 * IK18_PROCESS_EXCEPT_FON
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.IK18_PROCESS_EXCEPT_FON)
	public SP processExceptFon(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			String rhnaOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.REHIN_ALINAN_KIYMETLER);
			String rhnvOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.REHIN_VERILEN_KIYMETLER);
			String haczOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.HACZ);
			String serbOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.SERBEST);
			String messageOid = spin.getAsString("MESSAGE_OID");

			OdemeYapilacakKiymet oyk = (OdemeYapilacakKiymet) session.get(OdemeYapilacakKiymet.class, spin.getAsString("DOYK_OBJID"));

			String isinMicOid = spin.getAsString("ISIN_MIC_OID");			
			
			SP spIsinAmounts = RedemptionUtil.call_INSTRUCTION_GET_BALANCE(spin.getAsString("ACCOUNT_OID"), spin.getAsString("SUBACCOUNT_OID"), spin.getAsString("ADD_DEF_CODE_OID"), spin.getAsString("ISIN_MIC_OID"));		
			
			MKKDateTime today = new MKKDateTime(true);
			String sdrCsdAccIdOid = spin.getAsString("ACCOUNT_OID");
			String sdrSubAccIdOid = spin.getAsString("SUBACCOUNT_OID");
			BigDecimal amount = spIsinAmounts.get("BALANCE").toBigDecimal();
			String addDefCodeOid = spin.getAsString("ADD_DEF_CODE_OID");

			if (oyk.getIslemTuru().equals(RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA)) {
				String isinOid = ((IsinsMic) session.get(IsinsMic.class, isinMicOid)).getIsin().getObjid();
				BigDecimal odemeOrani = new BigDecimal(RedemptionUtil
						.getTaksitliItfaByIsinOid(isinOid, MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi())).getAsString("ODEME_ORANI"));
				amount = amount.multiply(odemeOrani).divide(new BigDecimal(100));
			}

			amount = amount.setScale(0, BigDecimal.ROUND_DOWN);

			if ((amount.compareTo(new BigDecimal("0")) > 0)) {
			
				SP spAccount = RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(sdrCsdAccIdOid);
				String sdrMbrIdOid = spAccount.getAsString("MEMBER_ID_OID");
				RedemptionUtil.createInstruction(today.toString(),
						sdrMbrIdOid,
						"",
						sdrCsdAccIdOid,
						"",
						sdrSubAccIdOid,
						serbOid, // alan alt hesap boş olamaz hatası nedeniyle
									// serb
						isinMicOid,
						addDefCodeOid,
						amount,
						KSPConstants.ITFASI_YAPILAN_KIYMET_CIKIS_TALIMATI,
						messageOid,
						"",
						null);
	
				// Haciz alt hesabındaki kıymetlerin hacizden çıkışı yapılır.
				/* Haciz alt hesabında bakiye varsa haciz çıkışı yapılır. */
				if (sdrSubAccIdOid.equals(haczOid)) {
					SP distressSp = RedemptionUtil.getHcListByAccOid(sdrCsdAccIdOid);
	
					for (int hcTransCount = 0; hcTransCount < distressSp.getSize("TABLE"); ++hcTransCount) {
						if (distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ISIN_MIC_OID").equals(isinMicOid) &&
								distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ADD_DEF_OID").equals(addDefCodeOid)) {
							// Yatirimcinin hacizli kayitlari haciz listesinden
							// cikariliyor
							if (oyk.getIslemTuru().equals(RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA)) {
								String isinOid = ((IsinsMic) session.get(IsinsMic.class, isinMicOid)).getIsin().getObjid();
								BigDecimal odemeOrani = new BigDecimal(RedemptionUtil
										.getTaksitliItfaByIsinOid(isinOid, MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi())).getAsString("ODEME_ORANI"));
								RedemptionUtil.exitHcTransaction(distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_LIST_OID"),
										distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ISIN_MIC_OID"),
										distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ADD_DEF_OID"),
										distressSp.get("TABLE", hcTransCount, "MKK_HC_AMOUNT").toBigDecimal().multiply(odemeOrani).divide(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_DOWN),
										"ITFASI GERCEKLESEN KIYMET BAKIYE SILME");
							}
							else {
								RedemptionUtil.exitHcTransaction(distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_LIST_OID"),
										distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ISIN_MIC_OID"),
										distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ADD_DEF_OID"),
										distressSp.get("TABLE", hcTransCount, "MKK_HC_AMOUNT").toBigDecimal().setScale(0, BigDecimal.ROUND_DOWN),
										"ITFASI GERCEKLESEN KIYMET BAKIYE SILME");
							}
						}
					}
				}
			}
			

			// R-T Islem listesinden hak kullanim HESAP+ISIN+EK tanim koduna ait
			// bilgiler bulunarak rehin çıkışı yapılıyor.
			
			if( StringUtils.equals(sdrSubAccIdOid, rhnaOid) ||  StringUtils.equals(sdrSubAccIdOid, rhnvOid)) {
				SP plSp = RedemptionUtil.call_RT_FIND_ACCOUNT_RELATED_PL_LIST(sdrCsdAccIdOid, isinMicOid, addDefCodeOid);
	
				for (int l = 0; l < plSp.getSize("TABLE"); l++) {
					BigDecimal balance = plSp.get("TABLE", l, "AMOUNT").toBigDecimal();
					if (oyk.getIslemTuru().equals(RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA)) {
						String isinOid = ((IsinsMic) session.get(IsinsMic.class, isinMicOid)).getIsin().getObjid();
						BigDecimal odemeOrani = new BigDecimal(RedemptionUtil
								.getTaksitliItfaByIsinOid(isinOid, MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi())).getAsString("ODEME_ORANI"));
						balance = balance.multiply(odemeOrani).divide(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_DOWN);
					}
					if (balance.compareTo(new BigDecimal(0)) > 0) {
						/* Rehindeki kayıtların rehin çıkışı yapılır. */
						RedemptionUtil.insertPlExitEntryWithPlOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"),
								"ITFASI GERCEKLESEN KIYMET BAKIYE SILME",
								messageOid,
								KSPConstants.MKK_BATCH_USER,
								isinMicOid,
								plSp.getAsString("TABLE", l, "ADD_DEF_OID"),
								balance.setScale(3, BigDecimal.ROUND_DOWN));
					} // bakiye var mi kontrolu
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}	
	

	/**
	 * IK18_PROCESS_FON
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.IK18_PROCESS_FON, queueName = "REDEMPTION_QUEUE")
	public SP processFon(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			String haczOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.HACZ);
			String serbOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.SERBEST);
			String messageOid = spin.getAsString("MESSAGE_OID");

			OdemeYapilacakKiymet oyk = (OdemeYapilacakKiymet) session.get(OdemeYapilacakKiymet.class, spin.getAsString("DOYK_OBJID"));
			String isinMicOid = oyk.getIsinMicOid();

			String issuerMbrIdOid = RedemptionUtil.call_GET_DEFINED_ISINMIC(new SP().put("ISIN_MIC_OID", isinMicOid)).getAsString("ISSUER_MBR_OID");
			String rcvAccIdOid = RedemptionUtil
			        .call_ACCOUNT_GET_ACCOUNT(RedemptionUtil.call_ACCOUNT_GET_MEMBER("", issuerMbrIdOid).getAsString("MBR_ID"), HESAP_IHRACSAT)
					.getAsString("ACC_OID");

			SP spIsinAmounts = RedemptionUtil.getOdemeBilgileri(oyk.getObjid());
			for (int i = 0; i < spIsinAmounts.getSize("LIST"); i++) {
				MKKDateTime today = new MKKDateTime(true);
				String sdrCsdAccIdOid = spIsinAmounts.getAsString("LIST", i, "ACCOUNT_OID");
				String sdrSubAccIdOid = spIsinAmounts.getAsString("LIST", i, "SUBACCOUNT_OID");
				BigDecimal amount = spIsinAmounts.get("LIST", i, "AMOUNT").toBigDecimal();
				String addDefCodeOid = spIsinAmounts.getAsString("LIST", i, "ADD_DEF_CODE_OID");

				amount = amount.setScale(0, BigDecimal.ROUND_DOWN);

				if (!(amount.compareTo(new BigDecimal("0")) > 0))
					continue;

				SP spAccount = RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(sdrCsdAccIdOid);
				String sdrMbrIdOid = spAccount.getAsString("MEMBER_ID_OID");

				RedemptionUtil.createInstruction(today.toString(),
						sdrMbrIdOid,
						issuerMbrIdOid,
						sdrCsdAccIdOid,
						rcvAccIdOid,
						sdrSubAccIdOid,
						serbOid,
						isinMicOid,
						addDefCodeOid,
						amount,
						KSPConstants.ITFASI_YAPILAN_FON_CIKIS_TALIMATI,
						messageOid,
						"",
						null);

				// Haciz alt hesabındaki kıymetlerin hacizden çıkışı yapılır.
				/* Haciz alt hesabında bakiye varsa haciz çıkışı yapılır. */
				if (sdrSubAccIdOid.equals(haczOid)) {
					SP distressSp = RedemptionUtil.getHcListByAccOid(sdrCsdAccIdOid);

					for (int hcTransCount = 0; hcTransCount < distressSp.getSize("TABLE"); ++hcTransCount) {
						if (distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ISIN_MIC_OID").equals(isinMicOid) &&
								distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ADD_DEF_OID").equals(addDefCodeOid)) {
							// Yatirimcinin hacizli kayitlari haciz listesinden
							// cikariliyor
							RedemptionUtil.exitHcTransaction(distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_LIST_OID"),
									distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ISIN_MIC_OID"),
									distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ADD_DEF_OID"),
									distressSp.get("TABLE", hcTransCount, "MKK_HC_AMOUNT").toBigDecimal(),
									"ITFASI GERCEKLESEN KIYMET BAKIYE SILME");
						}
					}
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * IK18_PROCESS_COUPON
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.IK18_PROCESS_COUPON, queueName = "REDEMPTION_QUEUE")
	public SP processCoupon(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			String messageOid = spin.getAsString("MESSAGE_OID");

			OdemeYapilacakKiymet oyk = (OdemeYapilacakKiymet) session.get(OdemeYapilacakKiymet.class, spin.getAsString("DOYK_OBJID"));
			String isinMicOid = oyk.getIsinMicOid();

			Query q = session.createQuery("select oyk from OdemeYapilacakKiymet oyk " +
					"where oyk.islemTuru in (:islemTuru1, :islemTuru2) " +
					"and oyk.isinMicOid =:isinMicOid " +
					"and oyk.vadeTarihi = to_date(:vadeTarihi,'yyyymmdd') ");

			q.setParameter("islemTuru1", RedemptionConstants.ISLEM_TURU_ITFA);
			q.setParameter("islemTuru2", RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA);
			q.setParameter("isinMicOid", isinMicOid);
			q.setParameter("vadeTarihi", new MKKDateTime(true).toDateString());

			List<?> l = q.list();
			if (l.size() == 0) {
				RedemptionUtil.call_UPDATE_ISINMIC_SEC_STAT(isinMicOid, KSPConstants.KIYMET_NORMAL_ISLEM_YAPABILIR, messageOid, false);

				RedemptionUtil.updateEngineIsinMicSecStat(isinMicOid, KSPConstants.KIYMET_NORMAL_ISLEM_YAPABILIR);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	private static List<String> getExceptFonList() throws DaoException {
		return getExceptFonListByProcessType(PROCESS_TYPE_LIST_EXCEPT_FUND, true);
	}

	private static List<String> getCouponList() throws DaoException {
		return getExceptFonListByProcessType(PROCESS_TYPE_LIST_COUPON, false);
	}

	@SuppressWarnings("unchecked")
	private static List<String> getExceptFonListByProcessType(String[] processTypes, boolean odemeYapılmayacak) throws DaoException {
		StringBuilder queryBuilder = new StringBuilder();

		queryBuilder.append("select doyk.objid from OdemeYapilacakKiymet doyk where doyk.objid in ( ");
		queryBuilder.append("select doyk1.objid");
		queryBuilder.append("  from OdemeYapilacakKiymet doyk1, IsinsMic im, SecClasses sc, SecType st ");
		queryBuilder.append(" where doyk1.islemTuru 		 in (:islemTuruList)");
		queryBuilder.append("   and doyk1.isinMicOid 	 = im.objid");
		queryBuilder.append("   and im.isin.detClassCode = st.secTypeCode");
		queryBuilder.append("   and st.secClassCodeOid 	 = sc.objid ");
		queryBuilder.append("   and doyk1.vadeTarihi 	 = TO_DATE(:vadeTarihi, 'yyyymmdd') ");
		queryBuilder.append("   and sc.secClassCode 	!= 'Fon'");
		queryBuilder.append("   and sc.secClassCode 	!= 'DB'");
		queryBuilder.append("   and im.isin.detClassCode != :detClassCode ");
		if (odemeYapılmayacak)
			queryBuilder.append(
			        "   and (select count(*) from OdemeBilgileri odemeBilgileri where odemeBilgileri.odemeYapilacakKiymet = doyk1 and odemeBilgileri.opStat <> :opStatOdemeYapilmayacak) = 0  ");
		queryBuilder.append(" )or doyk.objid in ( select doyk2.objid");
		queryBuilder.append("  from OdemeYapilacakKiymet doyk2, IsinsMic im, SecClasses sc, SecType st ");
		queryBuilder.append(" where doyk2.islemTuru 		 in (:islemTuruList)");
		queryBuilder.append("   and doyk2.isinMicOid 	 = im.objid");
		queryBuilder.append("   and im.isin.detClassCode = st.secTypeCode");
		queryBuilder.append("   and st.secClassCodeOid 	 = sc.objid ");
		queryBuilder.append("   and doyk2.vadeTarihi 	 = TO_DATE(:vadeTarihi, 'yyyymmdd') ");
		queryBuilder.append("   and sc.secClassCode 	!= 'Fon'");
		queryBuilder.append("   and sc.secClassCode 	= 'DB'");
		queryBuilder.append("   and im.isin.detClassCode != :detClassCode ");
		if (odemeYapılmayacak)
			queryBuilder.append(
			        "   and (select count(*) from OdemeBilgileri odemeBilgileri where odemeBilgileri.odemeYapilacakKiymet = doyk2 and odemeBilgileri.opStat <> :opStatOdemeYapilmayacakDB) = 0 ");
		queryBuilder.append("   ) ");
		Query<String> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());

		query.setParameterList("islemTuruList", processTypes);
		query.setParameter("vadeTarihi", new MKKDateTime(true).toDateString());
		query.setParameter("detClassCode", KSPConstants.SECURITY_TYPE_CODE_GMS);
		if (odemeYapılmayacak) {
			query.setParameter("opStatOdemeYapilmayacak",  RedemptionConstants.ODEME_YAPILMAYACAK);
			query.setParameter("opStatOdemeYapilmayacakDB", RedemptionConstants.ODEME_BILGILERI_ONAY);
		}

		return query.list();
	}

	@SuppressWarnings("unchecked")
	private static List<String> getFonList() throws DaoException {
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select doyk.objid");
		queryBuilder.append("  from OdemeYapilacakKiymet doyk, IsinsMic im, SecClasses sc, SecType st ");
		queryBuilder.append(" where doyk.islemTuru      in (:islemTuruList)");
		queryBuilder.append("   and doyk.isinMicOid 	 = im.objid");
		queryBuilder.append("   and im.isin.detClassCode = st.secTypeCode");
		queryBuilder.append("   and st.secClassCodeOid 	 = sc.objid ");
		queryBuilder.append("   and im.isin.vadesi 		 = TO_DATE(:vadeTarihi, 'yyyymmdd')  ");
		queryBuilder.append("   and sc.secClassCode 	 = 'Fon'");
		queryBuilder.append("   and (select count(*) from OdemeBilgileri odemeBilgileri where odemeBilgileri.odemeYapilacakKiymet = doyk and odemeBilgileri.opStat <> :opStatOdemeYapilmayacak) = 0");

		Query<String> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());

		query.setParameterList("islemTuruList", PROCESS_TYPE_LIST_FUND);
		query.setParameter("vadeTarihi", MKKDateTimeUtil.addDays(-1).toString());
		query.setParameter("opStatOdemeYapilmayacak", RedemptionConstants.ODEME_YAPILMAYACAK);

		return query.list();
	}

	private static boolean isFundProcess(String objid) throws DaoException {
		boolean result = isExpectedProcess(PROCESS_TYPE_LIST_FUND, true, objid);
		MkkLogger.log(MkkLevel.INFO, "DIBS_ITFA_IK18 >> odemeYapilacakKiymetOID : " + objid + ", isFundProcess : " + result);

		return result;
	}

	private static boolean isExceptFundProcess(String objid) throws DaoException {
		boolean result = isExpectedProcess(PROCESS_TYPE_LIST_EXCEPT_FUND, false, objid);
		MkkLogger.log(MkkLevel.INFO, "DIBS_ITFA_IK18 >> odemeYapilacakKiymetOID : " + objid + ", isExceptFundProcess : " + result);

		return result;
	}

	private static boolean isCouponProcess(String objid) throws DaoException {
		boolean result = isExpectedProcess(PROCESS_TYPE_LIST_COUPON, false, objid);
		MkkLogger.log(MkkLevel.INFO, "DIBS_ITFA_IK18 >> odemeYapilacakKiymetOID : " + objid + ", isCouponProcess : " + result);

		return result;
	}

	private static boolean isExpectedProcess(String[] processTypes, boolean isFon, String objid) throws DaoException {
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select 1");
		queryBuilder.append("  from OdemeYapilacakKiymet doyk, IsinsMic im, SecClasses sc, SecType st ");
		queryBuilder.append(" where doyk.isinMicOid 	 = im.objid");
		queryBuilder.append("   and im.isin.detClassCode = st.secTypeCode");
		queryBuilder.append("   and st.secClassCodeOid 	 = sc.objid ");
		queryBuilder.append("   and doyk.objid 	 		 = :objid ");
		queryBuilder.append("   and doyk.islemTuru 		 in (:islemTuruList)");
		if (isFon)
			queryBuilder.append("   and sc.secClassCode  = 'Fon'");
		else
		{
			queryBuilder.append("   and sc.secClassCode != 'Fon'");
			queryBuilder.append("   and im.isin.detClassCode != :detClassCode ");
		}

		Query<?> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
		query.setParameter("objid", objid);
		query.setParameterList("islemTuruList", processTypes);
		if (!isFon)
			query.setParameter("detClassCode", KSPConstants.SECURITY_TYPE_CODE_GMS);

		return query.iterate().hasNext();
	}

	private static void processExceptFonInQueue(SP serviceSP, String objid) throws KSPException {
		serviceSP.put("DOYK_OBJID", objid);
		serviceSP.setServiceName(MksServiceEnum.IK18_PROCESS_PACKAGE_EXCEPT_FON);
		ServiceExecuter.executeBatchInQueue(serviceSP, JMSConstants.WEBLOGIC_JMS_REDEMPTION_QUEUENAME);
	}

	private static void processFonInQueue(SP serviceSP, String objid) throws KSPException {
		serviceSP.put("DOYK_OBJID", objid);
		serviceSP.setServiceName(MksServiceEnum.IK18_PROCESS_FON);
		ServiceExecuter.executeBatchInQueue(serviceSP, JMSConstants.WEBLOGIC_JMS_REDEMPTION_QUEUENAME);
	}

	private static void processCouponInQueue(SP serviceSP, String objid) throws KSPException {
		serviceSP.put("DOYK_OBJID", objid);
		serviceSP.setServiceName(MksServiceEnum.IK18_PROCESS_COUPON);
		ServiceExecuter.executeBatchInQueue(serviceSP, JMSConstants.WEBLOGIC_JMS_REDEMPTION_QUEUENAME);
	}
}