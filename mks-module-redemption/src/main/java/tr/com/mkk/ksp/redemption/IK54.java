package tr.com.mkk.ksp.redemption;

import static tr.com.mkk.ksp.common.intface.KSPConstants.SECURITY_CLASS_CODE_FON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISLEM_TURU;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TODAY;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_YESTERDAY;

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
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeBilgileri;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.redemption.orm.RehinDetay;
import tr.com.mkk.ksp.securities.orm.FonCouponDesc;
import tr.com.mkk.ksp.securities.orm.FonDesc;

@Component(name = MksComponent.Redemption)
public class IK54 {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK54_BATCH_REDEMPTION_ACCOUNT_LIST)
	public SP processIdentifyItfaRedemptionAccList(SP spin) throws KSPException {
		SP spout = new SP();
		
		int orderSum = 0;
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select fcd                             ");
			queryBuilder.append(" from FonCouponDesc fcd,  FonDesc fd   ");
			queryBuilder.append(" where fcd.intrPayDate is not null     ");
			queryBuilder.append(" and trunc(fcd.intrPayDate) = :today   ");
			queryBuilder.append(" and fcd.isin.isin = fd.isin.isin      ");

			Query<FonCouponDesc> fcdQuery = session.createQuery(queryBuilder.toString());
			
			fcdQuery.setParameter(QUERY_PARAM_TODAY, new MKKDateTime(true).getTime());
			fcdQuery.setReadOnly(true);
			
			List<FonCouponDesc> fonCouponDescList = fcdQuery.list();

			for (FonCouponDesc fcd : fonCouponDescList) {
				orderSum++;
				SP isinMicSp = new SP();
				isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				isinMicSp.put(PARAM_KEY_ISIN, fcd.getIsin().getIsin());
				isinMicSp = ServiceExecuter.execute(isinMicSp);

				RedemptionUtil.createOdemeYapilacakKiymet(isinMicSp.getAsString(PARAM_KEY_ISIN_MIC, 0 ,PARAM_KEY_ISIN_MIC_OID), fcd.getIntrPayDate(), RedemptionConstants.ISLEM_TURU_KUPON, null);
			}

			createOdemeBilgileri(spin.getAsString(PARAM_KEY_MESSAGE_OID), KSPConstants.SECURITY_CLASS_CODE_FON, RedemptionConstants.ISLEM_TURU_KUPON);
			
			queryBuilder = new StringBuilder();			
			queryBuilder.append("select fd                          ");
			queryBuilder.append("  from FonDesc fd                  ");
			queryBuilder.append(" where fd.isin.vadesi = :yesterday ");
		
			Query<FonDesc> fdQuery = session.createQuery(queryBuilder.toString());
			
			fdQuery.setParameter(QUERY_PARAM_YESTERDAY, MKKDateTimeUtil.addDays(-1).getTime());
			fdQuery.setReadOnly(true);
			List<FonDesc> fonDescList = fdQuery.list();

			for (FonDesc fd : fonDescList) {
				orderSum++;
				
				SP isinMicSp = new SP();
				isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				isinMicSp.put(PARAM_KEY_ISIN, fd.getIsin().getIsin());
				isinMicSp = ServiceExecuter.execute(isinMicSp);

				RedemptionUtil.createOdemeYapilacakKiymet(isinMicSp.getAsString(PARAM_KEY_ISIN_MIC, 0 ,PARAM_KEY_ISIN_MIC_OID), fd.getRdmpPayDate(),RedemptionConstants.ISLEM_TURU_ITFA, null);
			}

			createOdemeBilgileri(spin.getAsString(PARAM_KEY_MESSAGE_OID), KSPConstants.SECURITY_CLASS_CODE_FON, RedemptionConstants.ISLEM_TURU_ITFA);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spout;
	}

	@SuppressWarnings("unchecked")
	public static void createOdemeBilgileri(String messageOid, String secClassCode, String islemTuru) throws KSPException {
		
		try {
			MKKDateTime today = new MKKDateTime(true);
			MKKDateTime yesterday = MKKDateTimeUtil.addDays(-1);
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select oyk                                                    ");
			queryBuilder.append("  from OdemeYapilacakKiymet oyk                               ");
			queryBuilder.append(" where oyk.opStat = :opStat                                   ");
			queryBuilder.append("   and oyk.islemTuru = :islemTuru                             ");
			queryBuilder.append("   and (oyk.vadeTarihi = to_date(:today, 'YYYYMMDD')          ");
			queryBuilder.append("    or oyk.vadeTarihi = to_date(:yesterday, 'YYYYMMDD'))      ");

			Query<OdemeYapilacakKiymet> query = session.createQuery(queryBuilder.toString());
			
			query.setParameter(QUERY_PARAM_OP_STAT, RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
			query.setParameter(QUERY_PARAM_ISLEM_TURU, islemTuru);
			query.setParameter(QUERY_PARAM_TODAY, today.toString());
			query.setParameter(QUERY_PARAM_YESTERDAY, yesterday.toString());

			query.setReadOnly(true);
			
			List <OdemeYapilacakKiymet> oykList =  query.list();

			for(OdemeYapilacakKiymet oyk : oykList) {
				
				String isinMicOid = oyk.getIsinMicOid();
				SP isinMicSp = RedemptionUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC(isinMicOid);
				SP isinSp = RedemptionUtil.call_SECURITIES_GET_ISIN(isinMicSp.getAsString(PARAM_KEY_ISIN_OID));
				SP secClassSp = RedemptionUtil.call_SECURITIES_GET_SEC_CLASS_BY_ISIN_MIC_OID(isinMicOid);
				String isinMbrIdOid = isinSp.getAsString(PARAM_KEY_MBR_ID_OID);
				String secTypeCodeOid = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE).put(PARAM_KEY_SEC_CODE, isinSp.getAsString(PARAM_KEY_DET_CLASS_CODE))).getAsString(PARAM_KEY_SEC_TYPE_OID);
				String chkSecClassCode = secClassSp.existsKey(PARAM_KEY_SEC_CLASS_CODE) ? secClassSp.getAsString(PARAM_KEY_SEC_CLASS_CODE) : "";

				if (secClassCode.equals(chkSecClassCode)) {

					if (islemTuru.equals(RedemptionConstants.ISLEM_TURU_ITFA) && !StringUtils.isEmpty(isinSp.getAsString("VADESI")) && !(MKKDateTimeUtil.isEqualsDate(new MKKDateTime(isinSp.getAsString("VADESI")), MKKDateTimeUtil.addDays(-1))))
						continue;

					String haczOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.HACZ);
					String rhnaOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.REHIN_ALINAN_KIYMETLER);
					String rhnvOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.REHIN_VERILEN_KIYMETLER);

					SP spInvestorIsinBalances = RedemptionUtil.call_GET_ISIN_MIC_BALANCE_OF_INVESTORS_BY_DATE(isinMicOid, MKKDateTimeUtil.addDays(today, -1).toString());

					for (int i = 0; i < spInvestorIsinBalances.getSize(PARAM_KEY_BALANCE); i++) {

						String csdAccIdOid = spInvestorIsinBalances.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ACCOUNT_OID);
						String subAccIdOid = spInvestorIsinBalances.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_SUBACCOUNT_OID);
						String addDefCodeOid = spInvestorIsinBalances.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_CODE_OID);
						String accountClass = RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(csdAccIdOid).getAsString(PARAM_KEY_ACC_CLASS);
						BigDecimal amount = spInvestorIsinBalances.get(PARAM_KEY_BALANCE, i, PARAM_KEY_BALANCE).toBigDecimal();

						if (amount.compareTo(BigDecimal.ZERO) <= 0) 
						    continue;

						if ((islemTuru.equals(RedemptionConstants.ISLEM_TURU_KUPON) && !(accountClass.equals(KSPConstants.IHRACCI_STLBLR_PYLR_HSB))) || (islemTuru.equals(RedemptionConstants.ISLEM_TURU_ITFA) && !(accountClass.equals(KSPConstants.IHRACCI_STLBLR_PYLR_HSB)) && !(haczOid.equals(subAccIdOid) || rhnaOid.equals(subAccIdOid) || rhnvOid.equals(subAccIdOid)))) {
							OdemeBilgileri odemeBilgileri = new OdemeBilgileri();
							String refNo = RedemptionUtil.generateReferenceNo(RedemptionConstants.SEQUENCE_ODEME_BILGILERI);
							String opStat = (SECURITY_CLASS_CODE_FON.equals(secClassCode) && RedemptionUtil.hasPaymentPolicy(isinMbrIdOid, secTypeCodeOid, csdAccIdOid)) ? RedemptionConstants.ODEME_YAPILMAYACAK : RedemptionConstants.ODEME_BILGILERI_GIRIS;
							odemeBilgileri.setRefNo(refNo);
							odemeBilgileri.setIsinMicOid(isinMicOid);
							odemeBilgileri.setOdemeYapilacakKiymet(oyk);
							odemeBilgileri.setCsdAccIdOid(csdAccIdOid);
							odemeBilgileri.setSubAccountOid(subAccIdOid);
							odemeBilgileri.setNominal(spInvestorIsinBalances.get(PARAM_KEY_BALANCE, i, PARAM_KEY_BALANCE).toBigDecimal());
							odemeBilgileri.setOpStat(opStat);
							odemeBilgileri.setSecAddDefCodeOid(addDefCodeOid);
					
							session.save(odemeBilgileri);

							if (islemTuru.equals(RedemptionConstants.ISLEM_TURU_KUPON) && (rhnaOid.equals(subAccIdOid) || rhnvOid.equals(subAccIdOid))) {
								SP spRhn = RedemptionUtil.call_RT_FIND_ACCOUNT_RELATED_PL_LIST(csdAccIdOid, isinMicOid, addDefCodeOid);
								for (int j = 0; j < spRhn.getSize(PARAM_KEY_TABLE); j++) {
									BigDecimal plBalance = spRhn.get(PARAM_KEY_TABLE, j, PARAM_KEY_AMOUNT).toBigDecimal();
									String sdrMemberOid = spRhn.getAsString(PARAM_KEY_TABLE, j, PARAM_KEY_SENDER_MEMBER);
									String sdrAccOid = spRhn.getAsString(PARAM_KEY_TABLE, j, PARAM_KEY_SENDER_ACCOUNT);
									String plListOid = spRhn.getAsString(PARAM_KEY_TABLE, j, PARAM_KEY_PL_LIST_OID);

									RehinDetay rehinDetay = new RehinDetay();
									rehinDetay.setOdemeBilgileri(odemeBilgileri);
									rehinDetay.setRehinTutari(plBalance);
									rehinDetay.setCsdAccIdOid(sdrAccOid);
									rehinDetay.setMbrIdOid(sdrMemberOid);
									rehinDetay.setPlListOid(plListOid);
									session.save(rehinDetay);
								}
							}
						}

					}

					if (islemTuru.equals(RedemptionConstants.ISLEM_TURU_ITFA)) {
						SP spInvestorDistLists = RedemptionUtil.call_GET_ISIN_MIC_DIST_LIST_OF_INVESTORS(isinMicOid);
						for (int i = 0; i < spInvestorDistLists.getSize(PARAM_KEY_TABLE); i++) {

							String plListOid = spInvestorDistLists.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_PL_LIST_OID);
							String csdAccIdOid = spInvestorDistLists.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_CSD_ACC_ID_OID);
							String accountClass = RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(csdAccIdOid).getAsString(PARAM_KEY_ACC_CLASS);

							if (!accountClass.equals(KSPConstants.IHRACCI_STLBLR_PYLR_HSB) && StringUtils.isEmpty(plListOid)) {

								OdemeBilgileri odemeBilgileri = new OdemeBilgileri();
								String refNo = RedemptionUtil.generateReferenceNo(RedemptionConstants.SEQUENCE_ODEME_BILGILERI);
								String opStat = (SECURITY_CLASS_CODE_FON.equals(secClassCode) && RedemptionUtil.hasPaymentPolicy(isinMbrIdOid, secTypeCodeOid, csdAccIdOid)) ? RedemptionConstants.ODEME_YAPILMAYACAK : RedemptionConstants.ODEME_BILGILERI_GIRIS;
								odemeBilgileri.setRefNo(refNo);
								odemeBilgileri.setIsinMicOid(isinMicOid);
								odemeBilgileri.setOdemeYapilacakKiymet(oyk);
								odemeBilgileri.setCsdAccIdOid(csdAccIdOid);
								odemeBilgileri.setSubAccountOid(haczOid);
								odemeBilgileri.setNominal(spInvestorDistLists.get(PARAM_KEY_TABLE, i, PARAM_KEY_BALANCE).toBigDecimal());
								odemeBilgileri.setOpStat(opStat);
								odemeBilgileri.setSecAddDefCodeOid(spInvestorDistLists.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_ADD_DEF_CODE_OID));

								session.save(odemeBilgileri);
							}
						}
					}

					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
	}

}