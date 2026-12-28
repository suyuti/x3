package tr.com.mkk.ksp.redemption;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_BRANCH_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_BRANCH_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORRBANK_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORRBANK_TRANS_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURRENCY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURR_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIBS_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIBS_TURU_DOVIZ_ENDEKS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DONUSUM_KATSAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOVIZ_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_IK14;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUER_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_YONTEM_CESIDI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_PAYMENT_REFNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOMINAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEMEYAPILACAK_DOVIZ_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_DETAY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_TUTARI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_YAP_KIYMET_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYMENT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REDEMPTION_EXPLANATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQUENCE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCMB_NOMINAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOPLAM_NOMINAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOPLAM_ODEME_TUTARI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANS_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANS_PAYMENT_REFNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VADE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YATIRIM_ARACI_KIYMET_DEGISIM_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DIBS_TURU;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DOVIZE_ENDEKSLI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISLEM_TURU;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_NEW_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ODEME_YAPILACAK_KIYMET_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VADE_TARIHI;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.dibs.orm.DIBSTuru;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeBilgileri;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Redemption)
public class IK14 extends RedemptionConstants {
	
	@SuppressWarnings("unchecked")
	public static SP processOdemeDetayGoster(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String odemeYapilacakKiymetOid = spin.getAsString(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID);
			String opStat = spin.getAsString(PARAM_KEY_OP_STAT);
			
			OdemeYapilacakKiymet oyk = session.get(OdemeYapilacakKiymet.class, odemeYapilacakKiymetOid);
			
			SP spIsin           = RedemptionUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC(oyk.getIsinMicOid());
			String isin         = spIsin.getAsString(PARAM_KEY_ISIN);
			String secClassCode = RedemptionUtil.call_SECURITIES_GET_SEC_CLASS_BY_ISIN_MIC_OID(oyk.getIsinMicOid()).getAsString(PARAM_KEY_SEC_CLASS_CODE);

			Currency curr = RedemptionUtil.getCurrency(spIsin.getAsString(PARAM_KEY_CURR_CODE_OID));

			String currCode          = curr.getCurrencyCode();
			String currCodeOnIsinMic = currCode;
			String currCodeOid       = spIsin.getAsString(PARAM_KEY_CURR_CODE_OID);

			if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {
				if (spIsin.existsAndNotBlank(PARAM_KEY_ODEME_TURU) && (spIsin.getAsString(PARAM_KEY_ODEME_TURU).equals(KSPConstants.TL_ODEMELI)
						|| spIsin.getAsString(PARAM_KEY_ODEME_TURU).equals(KSPConstants.DOVIZ_ODEMELI))) {
					curr = RedemptionUtil.getCurrency(currCodeOid);
					currCode = curr.getCurrencyCode();
				}
				
				if (spIsin.existsAndNotBlank(PARAM_KEY_ODEME_TURU) && spIsin.getAsString(PARAM_KEY_ODEME_TURU).equals(KSPConstants.DOVIZE_ENDEKSLI))
					currCode = KSPConstants.CURR_CODE_TRY; // TL olabilir
			}
			else {
				SP cpTemp = RedemptionUtil.call_SERVICE_DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID(spIsin.getAsString(PARAM_KEY_ISIN_OID));
				String dibsTuru = cpTemp.getAsString(PARAM_KEY_DIBS_TURU);
				Query<DIBSTuru> query = null;
				if (!dibsTuru.equals("") && (dibsTuru.equals(KSPConstants.TL_ODEMELI) || dibsTuru.equals(KSPConstants.DOVIZ_ODEMELI))) {
					query = session.createQuery("select dt from DIBSTuru dt where dt.dibsTuruCode=:dibsTuru and dt.dovizeEndeksli=:dovizeEndeksli");
					query.setParameter(QUERY_PARAM_DIBS_TURU, dibsTuru);
					query.setParameter(QUERY_PARAM_DOVIZE_ENDEKSLI, "0");
					if (!query.list().isEmpty()) {
						curr = RedemptionUtil.getCurrency(currCodeOid);
						currCode = curr.getCurrencyCode();
					}
				}
				else {
					query = session.createQuery("select dt from DIBSTuru dt where dt.dibsTuruCode=:dibsTuru and dt.dovizeEndeksli=:dovizeEndeksli");
					query.setParameter(QUERY_PARAM_DIBS_TURU, dibsTuru);
					query.setParameter(QUERY_PARAM_DOVIZE_ENDEKSLI, "1");
					if (!query.list().isEmpty())
						currCode = KSPConstants.CURR_CODE_TRY;
				}
			}
			StringBuilder queryBuilder = new StringBuilder();

			queryBuilder.append("select aim.memberByMbrIdOid.mbrId, sum(ob.nominal), sum(ob.odemeTutari) ");
			queryBuilder.append("  from OdemeBilgileri ob,AccsInMbr aim ");
			queryBuilder.append(" where ob.odemeYapilacakKiymet.objid = :odemeYapilacakKiymetOid ");
			queryBuilder.append("   and ob.opStat      = :opStat  ");
			queryBuilder.append("   and ob.csdAccIdOid = aim.account.objid ");
			queryBuilder.append("   and ob.balanceOid  is null ");
			queryBuilder.append("   and ob.distListOid is null ");
			queryBuilder.append("group by aim.memberByMbrIdOid.mbrId ");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ODEME_YAPILACAK_KIYMET_OID , odemeYapilacakKiymetOid);
			query.setParameter(QUERY_PARAM_OP_STAT                    , opStat);
			
			List<Object[]> list = query.list();
			
			Object[] row;
			String mbrCode;
			BigDecimal nominal;
			BigDecimal odemeTutari;
			BigDecimal toplamNominal     = BigDecimal.ZERO;
			BigDecimal toplamOdemeTutari = BigDecimal.ZERO;
			for (int i = 0; i < list.size(); i++) {
				row = list.get(i);
				mbrCode     = (String) row[0];
				nominal     = (BigDecimal) row[1];
				odemeTutari = (BigDecimal) row[2];

				if (null == odemeTutari)
					throw new KSPException(ErrorConstants.IK13_errorCode, "Ödeme Tutarı hesaplanmış olmalıdır.");

				toplamNominal     = toplamNominal.add(nominal);
				toplamOdemeTutari = toplamOdemeTutari.add(odemeTutari);
				spout.put(PARAM_KEY_ODEME_DETAY_LIST, i, PARAM_KEY_UYE_KODU, mbrCode);
				spout.put(PARAM_KEY_ODEME_DETAY_LIST, i, PARAM_KEY_NOMINAL, nominal);
				spout.put(PARAM_KEY_ODEME_DETAY_LIST, i, PARAM_KEY_ODEME_TUTARI, odemeTutari);
				spout.put(PARAM_KEY_ODEME_DETAY_LIST, i, PARAM_KEY_ISIN, isin);
				spout.put(PARAM_KEY_ODEME_DETAY_LIST, i, PARAM_KEY_ODEMEYAPILACAK_DOVIZ_KODU, currCode);
				spout.put(PARAM_KEY_ODEME_DETAY_LIST, i, PARAM_KEY_DOVIZ_KODU, currCodeOnIsinMic);
				spout.put(PARAM_KEY_ODEME_DETAY_LIST, i, PARAM_KEY_ODEME_TARIHI, MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()));
								
			}
			
			spout.put(PARAM_KEY_TCMB_NOMINAL        , RedemptionUtil.calculateTCMBNominal(odemeYapilacakKiymetOid, currCodeOid));
			spout.put(PARAM_KEY_TOPLAM_NOMINAL      , toplamNominal);
			spout.put(PARAM_KEY_TOPLAM_ODEME_TUTARI , toplamOdemeTutari);
			spout.put(PARAM_KEY_ISIN , isin);
		
			if (StringUtils.isNotEmpty(spin.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_MEMBER_ID))){
				getCorrBankInfos(spin.getAsString(KSPParameterConstants.PARAM_KEY_MEMBER_ID), spout);
				getIssuerBalances(spin.getAsString(KSPParameterConstants.PARAM_KEY_MEMBER_ID),spin.getAsString(KSPParameterConstants.PARAM_KEY_VADE_TARIHI),opStat, spout);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}
	
	public static void getIssuerBalances(String memberCode, String vadeTarihi, String opStat, SP spout) throws KSPException {		
		StringBuilder queryBuilder = new StringBuilder();
		try {
			queryBuilder.append("SELECT ");
			queryBuilder.append("    M.MBR_ID, ");
			queryBuilder.append("    SC.SEC_CLASS_CODE, ");
			queryBuilder.append("    C.CURR_DESC, ");
			queryBuilder.append("    SUM(dob.odeme_tutarı) ");
			queryBuilder.append("FROM ");
			queryBuilder.append("    DIBS_ODEME_BILGILERI dob, ");
			queryBuilder.append("    DIBS_ODEME_YAPILACAK_KIYMET doyk, ");
			queryBuilder.append("    isins_mics im, ");
			queryBuilder.append("    isins i, ");
			queryBuilder.append("    sec_types st , ");
			queryBuilder.append("    SEC_CLASSES sc, ");
			queryBuilder.append("    CURRENCIES c, ");
			queryBuilder.append("    members m ");
			queryBuilder.append("WHERE ");
			queryBuilder.append("    DOB.ODEME_YAP_KIYMET_OID = doyk.objid ");
			queryBuilder.append("    AND DOYK.ISIN_MIC_OID = im.objid ");
			queryBuilder.append("    AND im.isin_oid = i.objid ");
			queryBuilder.append("    AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
			queryBuilder.append("    AND ST.SEC_CLASS_CODE_OID = sc.objid ");
			queryBuilder.append("    AND c.objid = IM.CURR_CODE_OID ");
			queryBuilder.append("    AND I.MBR_ID_OID = m.objid ");
			queryBuilder.append("    AND dob.record_status = 'A' ");
			queryBuilder.append("    AND doyk.record_status = 'A' ");
			queryBuilder.append("    AND im.record_status = 'A' ");
			queryBuilder.append("    AND i.record_status = 'A' ");
			queryBuilder.append("    AND st.record_status = 'A' ");
			queryBuilder.append("    AND sc.record_status = 'A' ");
			queryBuilder.append("    AND c.record_status = 'A' ");
			queryBuilder.append("    AND m.record_status = 'A' ");
			queryBuilder.append("    AND DOYK.VADE_TARIHI = to_date(:vadeTarihi,'YYYYMMDD') ");
			queryBuilder.append("    AND DOB.OP_STAT = :opStat ");
			queryBuilder.append("    AND m.mbr_id = :memberCode ");
			queryBuilder.append("GROUP BY ");
			queryBuilder.append("    MBR_ID, ");
			queryBuilder.append("    SEC_CLASS_CODE, ");
			queryBuilder.append("    CURR_DESC ");

			
			@SuppressWarnings("unchecked")
			NativeQuery<Object[]> query = HibernateUtil.getSession().createSQLQuery(queryBuilder.toString());
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MEMBER_CODE, memberCode);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT, opStat);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_VADE_TARIHI, vadeTarihi);
			List<Object[]> items = query.list();
			Object[] item;
			for(int i=0;i<items.size();i++) {
				item = items.get(i);
				spout.put(KSPParameterConstants.PARAM_KEY_ODEME_ISSUER_BALANCE_LIST, i, KSPParameterConstants.PARAM_KEY_MEMBER_CODE, String.valueOf(item[0]));
				spout.put(KSPParameterConstants.PARAM_KEY_ODEME_ISSUER_BALANCE_LIST, i, KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE, String.valueOf(item[1]));
				spout.put(KSPParameterConstants.PARAM_KEY_ODEME_ISSUER_BALANCE_LIST, i, KSPParameterConstants.PARAM_KEY_DOVIZ_KODU,String.valueOf(item[2]));
				spout.put(KSPParameterConstants.PARAM_KEY_ODEME_ISSUER_BALANCE_LIST, i, KSPParameterConstants.PARAM_KEY_BALANCE, String.valueOf(item[3]));
			
			}
		}		
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	public static void getCorrBankInfos(String memberCode, SP spout) throws KSPException {
		StringBuilder queryBuilder = new StringBuilder();
		try {
			
			queryBuilder.append("SELECT ");
			queryBuilder.append("    CA.ACCOUNT_NO, ");
			queryBuilder.append("    C.CURR_DESC, ");
			queryBuilder.append("    CAB.BALANCE ");
			queryBuilder.append("FROM ");
			queryBuilder.append("    corrbank_accounts ca, ");
			queryBuilder.append("    CORRBANK_ACC_BALANCES cab, ");
			queryBuilder.append("    CURRENCIES c,MEMBERS m ");
			queryBuilder.append("WHERE ");
			queryBuilder.append("    CA.OBJID = CAB.CORRBANK_ACC_OID ");
			queryBuilder.append("    AND CAB.CURR_CODE_OID = c.objid ");
			queryBuilder.append("    AND c.record_status = 'A' ");
			queryBuilder.append("    AND cab.record_status = 'A' ");
			queryBuilder.append("    AND ca.record_status = 'A' ");
			queryBuilder.append("    AND m.RECORD_STATUS = 'A' ");
			queryBuilder.append("    AND cab.mbr_id_oid = m.OBJID ");
			queryBuilder.append("    AND cab.BALANCE > 0 ");
			queryBuilder.append("    AND CA.ACCOUNT_NO NOT LIKE  '%-12-1' ");
			queryBuilder.append("    AND CA.ACCOUNT_NO NOT LIKE  '%-13-1' ");
			queryBuilder.append("    AND m.MBR_ID = :memberCode ");
			
			@SuppressWarnings("unchecked")
			NativeQuery<Object[]> query = HibernateUtil.getSession().createSQLQuery(queryBuilder.toString());
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MEMBER_CODE, memberCode);
			List<Object[]> items = query.list();
			Object[] item;
			for(int i=0;i<items.size();i++) {
				item = items.get(i);
				spout.put(KSPParameterConstants.PARAM_KEY_ODEME_HESAP_LIST, i, KSPParameterConstants.PARAM_KEY_ACCOUNT_NO, String.valueOf(item[0]));
				spout.put(KSPParameterConstants.PARAM_KEY_ODEME_HESAP_LIST, i, KSPParameterConstants.PARAM_KEY_DOVIZ_KODU,String.valueOf(item[1]));
				spout.put(KSPParameterConstants.PARAM_KEY_ODEME_HESAP_LIST, i, KSPParameterConstants.PARAM_KEY_BALANCE, String.valueOf(item[2]));
			
			}
		}		
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
	}

	@SuppressWarnings("unchecked")
	public static SP processIK14OnayaGonder(SP spin) throws KSPException {
		SP spout = new SP();

		// Kullanıcının yetkisi var mı kontrolü.
		String mbrID    = spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);
		String userCode = spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
		String purpose  = spin.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);
		SP authBag = RedemptionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.ITFA, purpose);
		if (authBag.isEmpty())
			throw new KSPException(ErrorConstants.MY04_errorCode, WARNING_INSUFFICIENT_AUTH);

		try {
			Session session = HibernateUtil.getSession();
			
			String odemeYapilacakKiymetOid = spin.getAsString(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID);
			
			OdemeYapilacakKiymet odemeYapilacakKiymet = session.get(OdemeYapilacakKiymet.class, odemeYapilacakKiymetOid);
			if (!odemeYapilacakKiymet.getOpStat().equals(RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS))
				throw new KSPException(ErrorConstants.IK01_errorCode, "Ödeme yapılacak Kıymet Ref no’ya ait kaydın durum kodu “GR =Giriş” olmalıdır.");

			String secClassCode = RedemptionUtil.call_SECURITIES_GET_SEC_CLASS_BY_ISIN_MIC_OID(odemeYapilacakKiymet.getIsinMicOid()).getAsString(PARAM_KEY_SEC_CLASS_CODE);

			if (new MKKDateTime().getDateTime().compareTo(odemeYapilacakKiymet.getVadeTarihi()) < 0)
				throw new KSPException(ErrorConstants.IK64_errorCode, "Güncel Tarih, Ödeme Tarihinden küçük olmamalıdır");

			odemeYapilacakKiymet.setOpStat(RedemptionConstants.ODEME_YAPILACAK_KIYMET_OB);
			session.update(odemeYapilacakKiymet);
			session.flush();
			
			SP isinMicSp           = RedemptionUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC(odemeYapilacakKiymet.getIsinMicOid());
			SP isinSp              = RedemptionUtil.call_SECURITIES_GET_ISIN(isinMicSp.getAsString(PARAM_KEY_ISIN_OID));
			String ihracMbrIdOid   = isinSp.getAsString(PARAM_KEY_MBR_ID_OID);
			String currencyCodeOid = isinMicSp.getAsString(PARAM_KEY_CURR_CODE_OID);
			String detClassCode    = isinMicSp.getAsString(PARAM_KEY_DET_CLASS_CODE);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ob from OdemeBilgileri ob ");
			queryBuilder.append(" where ob.odemeYapilacakKiymet.objid = :odemeYapilacakKiymetOid ");
			queryBuilder.append("   and ob.opStat != :opStat ");
			queryBuilder.append("   and ob.odemeTutari is null ");
			
			Query<OdemeBilgileri> queryOdemeBilgileri = session.createQuery(queryBuilder.toString());
			queryOdemeBilgileri.setParameter(QUERY_PARAM_ODEME_YAPILACAK_KIYMET_OID, odemeYapilacakKiymetOid);
			queryOdemeBilgileri.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.ONAY);
			List<OdemeBilgileri> list = queryOdemeBilgileri.list();
			if (!list.isEmpty())
				throw new KSPException(ErrorConstants.IK10_errorCode, "İlgili kayıtların DIBS İTFA/KUPON ÖDEME BİLGİLERİ tablosundaki “Ödeme Tutarı” sahası dolu olmalıdır.");

			StringBuilder odemeBilgileriQueryBuilder = new StringBuilder();
			odemeBilgileriQueryBuilder.append("select ob from OdemeBilgileri ob ");
			odemeBilgileriQueryBuilder.append(" where ob.odemeYapilacakKiymet.objid = :odemeYapilacakKiymetOid ");
			odemeBilgileriQueryBuilder.append("   and ob.opStat = :opStat ");
			odemeBilgileriQueryBuilder.append("   and ob.distListOid is null ");
			odemeBilgileriQueryBuilder.append("   and ob.balanceOid is null ");
			
			queryOdemeBilgileri = session.createQuery(odemeBilgileriQueryBuilder.toString());
			queryOdemeBilgileri.setParameter(QUERY_PARAM_ODEME_YAPILACAK_KIYMET_OID, odemeYapilacakKiymetOid);
			queryOdemeBilgileri.setParameter(QUERY_PARAM_OP_STAT, RedemptionConstants.ODEME_BILGILERI_GIRIS);
			list = queryOdemeBilgileri.list();
			
			SP cpTemp;
			OdemeBilgileri odemeBilgileri;
			String tryCurrencyCodeObjid = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY).getObjid();
			for (int k = 0; k < list.size(); k++) {
				odemeBilgileri = list.get(k);

				if (k == 0) {
					if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {
						IsinsMic isinMic = session.get(IsinsMic.class, odemeBilgileri.getIsinMicOid());

						cpTemp = RedemptionUtil.call_SERVICE_DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID(isinMic.getIsin().getObjid());

						if (StringUtils.isBlank(cpTemp.getAsString(PARAM_KEY_DIBS_TURU)))
							throw new KSPException(ErrorConstants.IK65_errorCode, "Dibs Türü girilmelidir.");

						if (StringUtils.equals(cpTemp.getAsString(PARAM_KEY_DIBS_TURU_DOVIZ_ENDEKS), "1")) {
							currencyCodeOid = tryCurrencyCodeObjid;   // TL olabilir
							String odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("14", currencyCodeOid).getAsString(PARAM_KEY_ACCOUNT_NO);
							controlCorrBankAccBalance(odemeBilgileri.getBankBranchOid(), odemeYapilacakHesapNo, "", spin.getAsString(PARAM_KEY_TOPLAM_ODEME_TUTARI),currencyCodeOid);
						}
						else if (StringUtils.equals(cpTemp.getAsString(PARAM_KEY_DIBS_TURU_DOVIZ_ENDEKS), "0")) {
							String odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("14", isinMic.getCurrCode()).getAsString(PARAM_KEY_ACCOUNT_NO);
							
							controlCorrBankAccBalance(odemeBilgileri.getBankBranchOid(), odemeYapilacakHesapNo, "", spin.getAsString(PARAM_KEY_TOPLAM_ODEME_TUTARI), isinMic.getCurrCode());
						}
					}
					if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DBA)) {
						String mkkBranchOid = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(KSPConstants.TAKASBANK_EFT_CODE, KSPConstants.MKK_BANK_BRANCH_CODE).getAsString(PARAM_KEY_BANK_BRANCH_OID);

						String odemeYapilacakHesapNo = null;
						if (detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DDT) || detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DHB) || detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DKT)) {
							odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("14", currencyCodeOid).getAsString(PARAM_KEY_ACCOUNT_NO);
						}
						else if (detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DOB) || detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DOT)  || detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DOK)) {
							odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("16", currencyCodeOid).getAsString(PARAM_KEY_ACCOUNT_NO);
						}
						
						controlCorrBankAccBalance(mkkBranchOid, odemeYapilacakHesapNo, ihracMbrIdOid, spin.getAsString(PARAM_KEY_TOPLAM_ODEME_TUTARI), currencyCodeOid);
					}
					else if ((secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) && !detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_GMS)) {
						if (isinMicSp.existsAndNotBlank(PARAM_KEY_ODEME_TURU) && isinMicSp.getAsString(PARAM_KEY_ODEME_TURU).equals("DE"))
							currencyCodeOid = tryCurrencyCodeObjid;
						
						String mkkBranchOid = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(KSPConstants.TAKASBANK_EFT_CODE, KSPConstants.MKK_BANK_BRANCH_CODE).getAsString(PARAM_KEY_BANK_BRANCH_OID);
						String odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("16", currencyCodeOid).getAsString(PARAM_KEY_ACCOUNT_NO);
						controlCorrBankAccBalance(mkkBranchOid, odemeYapilacakHesapNo, ihracMbrIdOid, spin.getAsString(PARAM_KEY_TOPLAM_ODEME_TUTARI), currencyCodeOid);
					}
					else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) {
						String hesapSinifi = CacheUtil.getGeneralParamByKeyCode("VARANT_HESAP_SINIFI_19", "19").getKeyValue();
						String mkkBranchOid = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(KSPConstants.TAKASBANK_EFT_CODE, KSPConstants.MKK_BANK_BRANCH_CODE).getAsString(PARAM_KEY_BANK_BRANCH_OID);
						String odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE(hesapSinifi, currencyCodeOid).getAsString(PARAM_KEY_ACCOUNT_NO);
						controlCorrBankAccBalance(mkkBranchOid, odemeYapilacakHesapNo, ihracMbrIdOid, spin.getAsString(PARAM_KEY_TOPLAM_ODEME_TUTARI), currencyCodeOid);
					}
					else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) {
						if (isinMicSp.existsAndNotBlank(PARAM_KEY_ODEME_TURU) && isinMicSp.getAsString(PARAM_KEY_ODEME_TURU).equals("DE"))
							currencyCodeOid = tryCurrencyCodeObjid;
							
						String hesapSinifi  = CacheUtil.getGeneralParamByKeyCode("FON_HESAP_SINIFI", "19").getKeyValue();
						String mkkBranchOid = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(KSPConstants.TAKASBANK_EFT_CODE, KSPConstants.MKK_BANK_BRANCH_CODE).getAsString(PARAM_KEY_BANK_BRANCH_OID);
						String odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE(hesapSinifi, currencyCodeOid).getAsString(PARAM_KEY_ACCOUNT_NO);
						controlCorrBankAccBalance(mkkBranchOid, odemeYapilacakHesapNo, ihracMbrIdOid, spin.getAsString(PARAM_KEY_TOPLAM_ODEME_TUTARI), currencyCodeOid);
					}
				}
				
				// Update with service because of CAST
				updateOdemeBilgileri(odemeBilgileri.getObjid(), RedemptionConstants.ODEME_BILGILERI_OB, null);
			}
			
			RedemptionUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, INFO_SUCCESS_RESULT, true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	@SuppressWarnings("unchecked")
	public static SP processIK14Onay(SP spin) throws KSPException {
		SP spout = new SP();
		MemberModel memberModel = new MemberModel();
		HashMap<String, String> memberMap = new HashMap<>();
		
		String[] changeMember;
		String specifiedMembers = CacheUtil.getGeneralParamByKeyCode("IK14_DONUSUM_YAPILACAK_UYE", "").getKeyValue();
		String[] member = StringUtils.split(specifiedMembers, ";");
		for (int i = 0; i < member.length; i++) {
			changeMember = StringUtils.split(member[i], ",");
			memberMap.put(memberModel.findByMbrId(changeMember[0]).getObjid(), memberModel.findByMbrId(changeMember[1]).getObjid());
		}
		
		// Kullanıcının yetkisi var mı kontrolü.
		String mbrID    = spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);
		String userCode = spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
		String purpose  = spin.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);
		SP authBag = RedemptionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.ITFA, purpose);
		if (authBag.isEmpty())
			throw new KSPException(ErrorConstants.MY04_errorCode, WARNING_INSUFFICIENT_AUTH);

		try {
			Session session = HibernateUtil.getSession();
			
			String odemeYapilacakKiymetOid = spin.getAsString(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID);
			
			OdemeYapilacakKiymet odemeYapilacakKiymet = session.get(OdemeYapilacakKiymet.class, odemeYapilacakKiymetOid);
			if (!odemeYapilacakKiymet.getOpStat().equals(RedemptionConstants.ODEME_YAPILACAK_KIYMET_OB))
				throw new KSPException(ErrorConstants.IK03_errorCode, "Ödeme yapılacak Kıymet Ref no’ya ait kaydın durum kodu “OB =Onay Bekleyen” olmalıdır.");

			if (new MKKDateTime().getDateTime().compareTo(odemeYapilacakKiymet.getVadeTarihi()) < 0)
				throw new KSPException(ErrorConstants.IK64_errorCode, "Güncel Tarih, Ödeme Tarihinden küçük olmamalıdır");

			odemeYapilacakKiymet.setOpStat(RedemptionConstants.ODEME_YAPILACAK_KIYMET_ONAY);
			session.update(odemeYapilacakKiymet);
			session.flush();

			if (odemeYapilacakKiymet.getIslemTuru().equals(RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA)) {
				RedemptionUtil.call_UPDATE_ISINMIC_SEC_STAT(odemeYapilacakKiymet.getIsinMicOid(), KSPConstants.AKTIF, spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), true);
				RedemptionUtil.updateEngineIsinMicSecStat(odemeYapilacakKiymet.getIsinMicOid(), KSPConstants.AKTIF);
			}

			String secClassCode = RedemptionUtil.call_SECURITIES_GET_SEC_CLASS_BY_ISIN_MIC_OID(odemeYapilacakKiymet.getIsinMicOid()).getAsString(PARAM_KEY_SEC_CLASS_CODE);
			SP isinMicSp        = RedemptionUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC(odemeYapilacakKiymet.getIsinMicOid());
			SP isinSp           = RedemptionUtil.call_SECURITIES_GET_ISIN(isinMicSp.getAsString(PARAM_KEY_ISIN_OID));
			
			String ihracMbrIdOid   = isinSp.getAsString(PARAM_KEY_MBR_ID_OID);
			String currencyCodeOid = isinMicSp.getAsString(PARAM_KEY_CURR_CODE_OID);
			String isin            = isinMicSp.getAsString(PARAM_KEY_ISIN);
			String isinOid         = isinMicSp.getAsString(PARAM_KEY_ISIN_OID);
			String currCodeOid     = isinMicSp.getAsString(PARAM_KEY_CURR_CODE_OID);
			String detClassCode    = isinMicSp.getAsString(PARAM_KEY_DET_CLASS_CODE);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ob from OdemeBilgileri ob, AccsInMbr aim ");
			queryBuilder.append(" where ob.odemeYapilacakKiymet.objid = :odemeYapilacakKiymetOid");
			queryBuilder.append("   and ob.opStat = :opStat");
			queryBuilder.append("   and ob.csdAccIdOid = aim.account.objid");
			queryBuilder.append("   and ob.distListOid is null");
			queryBuilder.append("   and ob.balanceOid  is null ");
			
			Query<OdemeBilgileri> queryOdemeBilgileri = session.createQuery(queryBuilder.toString());
			queryOdemeBilgileri.setParameter(QUERY_PARAM_ODEME_YAPILACAK_KIYMET_OID, odemeYapilacakKiymetOid);
			queryOdemeBilgileri.setParameter(QUERY_PARAM_OP_STAT, RedemptionConstants.ODEME_BILGILERI_OB);
			
			List<OdemeBilgileri> listOdemeBilgileri = queryOdemeBilgileri.list();
			
			if (!listOdemeBilgileri.isEmpty()) {
				OdemeBilgileri firstOdemeBilgisi = listOdemeBilgileri.get(0);
				if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {
					IsinsMic isinMic = session.get(IsinsMic.class, firstOdemeBilgisi.getIsinMicOid());

					SP cpTemp = RedemptionUtil.call_SERVICE_DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID(isinMic.getIsin().getObjid());

					if (StringUtils.isBlank(cpTemp.getAsString(PARAM_KEY_DIBS_TURU)))
						throw new KSPException(ErrorConstants.IK65_errorCode, "Dibs Türü girilmelidir.");

					if (StringUtils.equals(cpTemp.getAsString(PARAM_KEY_DIBS_TURU_DOVIZ_ENDEKS), "1")) {
						currencyCodeOid = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY).getObjid(); // TL  olabilir
						String odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("14", currencyCodeOid).getAsString(PARAM_KEY_ACCOUNT_NO);
						controlCorrBankAccBalance(firstOdemeBilgisi.getBankBranchOid(), odemeYapilacakHesapNo, "", spin.getAsString(PARAM_KEY_TOPLAM_ODEME_TUTARI), currencyCodeOid);

						spin.put(PARAM_KEY_CURR_CODE, KSPConstants.CURR_CODE_TRY); // TL olabilir
						spin.put(PARAM_KEY_CORRBANK_ACCOUNT_NO, odemeYapilacakHesapNo);

					}
					else if (StringUtils.equals(cpTemp.getAsString(PARAM_KEY_DIBS_TURU_DOVIZ_ENDEKS), "0")) {
						String odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("14", isinMic.getCurrCode()).getAsString(PARAM_KEY_ACCOUNT_NO);
						controlCorrBankAccBalance(firstOdemeBilgisi.getBankBranchOid(), odemeYapilacakHesapNo, "", spin.getAsString(PARAM_KEY_TOPLAM_ODEME_TUTARI), isinMic.getCurrCode());

						Currency curr = RedemptionUtil.getCurrency(isinMic.getCurrCode());

						spin.put(PARAM_KEY_CURR_CODE, curr.getCurrencyCode());
						spin.put(PARAM_KEY_CORRBANK_ACCOUNT_NO, odemeYapilacakHesapNo);
					}
				}
				else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DBA)) {
					IsinsMic isinMic = session.get(IsinsMic.class, firstOdemeBilgisi.getIsinMicOid());
					String odemeYapilacakHesapNo = null;
					String mkkBranchOid = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(KSPConstants.TAKASBANK_EFT_CODE, KSPConstants.MKK_BANK_BRANCH_CODE).getAsString(PARAM_KEY_BANK_BRANCH_OID);

					if (detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DDT) || detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DHB) || detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DKT)) {
						odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("14", isinMic.getCurrCode()).getAsString(PARAM_KEY_ACCOUNT_NO);
					}
					else if (detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DOB) || detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DOT) || detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DOK)) {
						odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("16", isinMic.getCurrCode()).getAsString(PARAM_KEY_ACCOUNT_NO);
					}

					controlCorrBankAccBalance(mkkBranchOid, odemeYapilacakHesapNo, ihracMbrIdOid, spin.getAsString(PARAM_KEY_TOPLAM_ODEME_TUTARI), isinMic.getCurrCode());

					Currency curr = RedemptionUtil.getCurrency(isinMic.getCurrCode());
					spin.put(PARAM_KEY_CURR_CODE, curr.getCurrencyCode());
					spin.put(PARAM_KEY_CORRBANK_ACCOUNT_NO, odemeYapilacakHesapNo);
				}

				else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {
					if (isinMicSp.existsAndNotBlank(PARAM_KEY_ODEME_TURU) && isinMicSp.getAsString(PARAM_KEY_ODEME_TURU).equals("DE"))
						currencyCodeOid = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY).getObjid();

					String mkkBranchOid = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(KSPConstants.TAKASBANK_EFT_CODE, KSPConstants.MKK_BANK_BRANCH_CODE).getAsString(PARAM_KEY_BANK_BRANCH_OID);
					String odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("16", currencyCodeOid).getAsString(PARAM_KEY_ACCOUNT_NO);
					controlCorrBankAccBalance(mkkBranchOid, odemeYapilacakHesapNo, ihracMbrIdOid, spin.getAsString(PARAM_KEY_TOPLAM_ODEME_TUTARI), currencyCodeOid);
				}
				else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) {
					String hesapSinifi = CacheUtil.getGeneralParamByKeyCode("VARANT_HESAP_SINIFI_16", "16").getKeyValue();
					String mkkBranchOid = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(KSPConstants.TAKASBANK_EFT_CODE, KSPConstants.MKK_BANK_BRANCH_CODE).getAsString(PARAM_KEY_BANK_BRANCH_OID);
					String odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE(hesapSinifi, currencyCodeOid).getAsString(PARAM_KEY_ACCOUNT_NO);
					controlCorrBankAccBalance(mkkBranchOid, odemeYapilacakHesapNo, ihracMbrIdOid, spin.getAsString(PARAM_KEY_TOPLAM_ODEME_TUTARI), currencyCodeOid);
				}
				else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON) && StringUtils.equals(RedemptionConstants.ISLEM_TURU_ITFA, odemeYapilacakKiymet.getIslemTuru())) {
					// ErrorCode IK66
					checkOdemeYapilacakKiymet(odemeYapilacakKiymet);

					if (isinMicSp.existsAndNotBlank(PARAM_KEY_ODEME_TURU) && isinMicSp.getAsString(PARAM_KEY_ODEME_TURU).equals("DE"))
						currencyCodeOid = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY).getObjid();

					String hesapSinifi = CacheUtil.getGeneralParamByKeyCode("FON_HESAP_SINIFI", "19").getKeyValue();
					String mkkBranchOid = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(KSPConstants.TAKASBANK_EFT_CODE, KSPConstants.MKK_BANK_BRANCH_CODE).getAsString(PARAM_KEY_BANK_BRANCH_OID);
					String odemeYapilacakHesapNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE(hesapSinifi, currencyCodeOid).getAsString(PARAM_KEY_ACCOUNT_NO);
					controlCorrBankAccBalance(mkkBranchOid, odemeYapilacakHesapNo, ihracMbrIdOid, spin.getAsString(PARAM_KEY_TOPLAM_ODEME_TUTARI), currencyCodeOid);
				}
			}

			SP cpTemp;
			SP spMember;
			String mbrId;
			String mbrIdOid;
			IsinsMic isinMic;
			BigDecimal odemeTutari;
			String bankBranchCodeOid = "";
			String corrbankAccountNo = "";
			List<OdemeBilgileri> list;
			
			BigDecimal totalAmount      = BigDecimal.ZERO;
			String todayStr             = new MKKDateTime(true).toDateString();
			Currency tryCurrency        = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY);
			String tryCurrencyCodeObjid = tryCurrency.getObjid();
			
			SP spTrans;
			SP spService = new SP();
			spService.put(PARAM_KEY_MSG_ID_OID             , spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			spService.put(PARAM_KEY_VALOR_DATE             , todayStr); // odemeTarihi
			spService.put(PARAM_KEY_ODEME_YAP_KIYMET_OID   , odemeYapilacakKiymet.getObjid());
			spService.put(PARAM_KEY_ISIN                   , isin);
			spService.put(PARAM_KEY_ISIN_OID               , isinOid);
			spService.put(PARAM_KEY_FROM_IK14              , true);
			spService.put(PARAM_KEY_ISSUER_MBR_ID_OID      , ihracMbrIdOid);
			spService.put(PARAM_KEY_REDEMPTION_EXPLANATION , "");
			
			// TVS Fon Notification SP
			SP tvsFonBildirim = new SP();
			tvsFonBildirim.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID        , spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			tvsFonBildirim.put(KSPConstants.MESSAGE_PARAM_SENDER_USER        , spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER));
			tvsFonBildirim.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE , spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE));
			tvsFonBildirim.put(KSPConstants.MESSAGE_PARAM_TYPE               , KSPConstants.ITFA);
			if (StringUtils.equals(RedemptionConstants.ISLEM_TURU_ITFA, odemeYapilacakKiymet.getIslemTuru()))
				tvsFonBildirim.put(KSPConstants.MESSAGE_PARAM_PURPOSE, RedemptionConstants.PURPOSE_FON_ITFA_BILDIRIM);
			else
				tvsFonBildirim.put(KSPConstants.MESSAGE_PARAM_PURPOSE, RedemptionConstants.PURPOSE_FON_KUPON_BILDIRIM);
			
			// TVS Varant Notification SP
			SP tvsVarantBildirim = new SP();
			tvsVarantBildirim.put(KSPConstants.MESSAGE_PARAM_SENDER_USER        , spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER));
			tvsVarantBildirim.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE , spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE));
			tvsVarantBildirim.put(KSPConstants.MESSAGE_PARAM_TYPE               , KSPConstants.ITFA);
			tvsVarantBildirim.put(KSPConstants.MESSAGE_PARAM_PURPOSE            , RedemptionConstants.PURPOSE_VARANT_ITFA_BILDIRIM);
			tvsVarantBildirim.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID        , spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			
			for (int i = 0; i < spin.getSize(PARAM_KEY_TABLE); i++) {
				mbrId        = spin.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_UYE_KODU);
				odemeTutari  = spin.get(PARAM_KEY_TABLE, i, PARAM_KEY_ODEME_TUTARI).toBigDecimal();
				spMember     = RedemptionUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
				mbrIdOid     = spMember.getAsString(PARAM_KEY_MBR_OID);
				
				MkkLogger.log(MkkLevel.INFO, "processIK14Onay >> odemeYapilacakKiymetOid: " + odemeYapilacakKiymetOid +" mbrId: " + mbrId + " odemeTutari: " + odemeTutari + " için odeme bilgileri sorgulanıyor..." );
				
				list = null;
				for(int k=0;k<2;k++) {
					list = getOdemeBilgileri(odemeYapilacakKiymetOid, mbrId, RedemptionConstants.ODEME_BILGILERI_OB);
					if(list.isEmpty()) {
						MkkLogger.log(MkkLevel.INFO, "processIK14Onay >> odemeYapilacakKiymetOid: " + odemeYapilacakKiymetOid + " için odemeBilgileri kaydı bulunamadı..." );
						Thread.sleep(1000L);
					}else
						break;
				}
				
				OdemeBilgileri firstOdemeBilgisi = list.get(0);
				
				if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {
					isinMic = session.get(IsinsMic.class, firstOdemeBilgisi.getIsinMicOid());
					cpTemp = RedemptionUtil.call_SERVICE_DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID(isinMic.getIsin().getObjid());
					if (StringUtils.equals(cpTemp.getAsString(PARAM_KEY_DIBS_TURU_DOVIZ_ENDEKS), "1")) {
						currCodeOid       = tryCurrencyCodeObjid; // TL olabilir
						corrbankAccountNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("14", currCodeOid).getAsString(PARAM_KEY_ACCOUNT_NO);
					}
					else if (StringUtils.equals(cpTemp.getAsString(PARAM_KEY_DIBS_TURU_DOVIZ_ENDEKS), "0")) {
						corrbankAccountNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("14", isinMic.getCurrCode()).getAsString(PARAM_KEY_ACCOUNT_NO);
					}

					bankBranchCodeOid = firstOdemeBilgisi.getBankBranchOid();
				}
				else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DBA)) {
					isinMic = session.get(IsinsMic.class, firstOdemeBilgisi.getIsinMicOid());
					bankBranchCodeOid = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(KSPConstants.TAKASBANK_EFT_CODE, KSPConstants.MKK_BANK_BRANCH_CODE).getAsString(PARAM_KEY_BANK_BRANCH_OID);

					if (detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DDT) || detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DHB) || detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DKT))
						corrbankAccountNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("14", isinMic.getCurrCode()).getAsString(PARAM_KEY_ACCOUNT_NO);
					else if (detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DOB) || detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DOT) || detClassCode.equals(KSPConstants.SECURITY_TYPE_CODE_DOK))
						corrbankAccountNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("16", isinMic.getCurrCode()).getAsString(PARAM_KEY_ACCOUNT_NO);
				}
				else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {
					if (isinMicSp.existsAndNotBlank(PARAM_KEY_ODEME_TURU) && isinMicSp.getAsString(PARAM_KEY_ODEME_TURU).equals("DE")) {
						currCodeOid     = tryCurrencyCodeObjid;
						currencyCodeOid = tryCurrencyCodeObjid;
					}

					bankBranchCodeOid = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(KSPConstants.TAKASBANK_EFT_CODE, KSPConstants.MKK_BANK_BRANCH_CODE).getAsString(PARAM_KEY_BANK_BRANCH_OID);
					corrbankAccountNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE("16", currencyCodeOid).getAsString(PARAM_KEY_ACCOUNT_NO);
				}
				else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) {
					String hesapSinifi = CacheUtil.getGeneralParamByKeyCode("VARANT_HESAP_SINIFI_19", "19").getKeyValue();
					bankBranchCodeOid  = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(KSPConstants.TAKASBANK_EFT_CODE, KSPConstants.MKK_BANK_BRANCH_CODE).getAsString(PARAM_KEY_BANK_BRANCH_OID);
					corrbankAccountNo  = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE(hesapSinifi, currencyCodeOid).getAsString(PARAM_KEY_ACCOUNT_NO);
				}
				else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) {
					if (isinMicSp.existsAndNotBlank(PARAM_KEY_ODEME_TURU) && isinMicSp.getAsString(PARAM_KEY_ODEME_TURU).equals("DE")) {
						currCodeOid     = tryCurrencyCodeObjid;
						currencyCodeOid = tryCurrencyCodeObjid;
					}
					
					String hesapSinifi = CacheUtil.getGeneralParamByKeyCode("FON_HESAP_SINIFI_19", "19").getKeyValue();
					bankBranchCodeOid = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(KSPConstants.TAKASBANK_EFT_CODE, KSPConstants.MKK_BANK_BRANCH_CODE).getAsString(PARAM_KEY_BANK_BRANCH_OID);
					corrbankAccountNo = RedemptionUtil.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE(hesapSinifi, currencyCodeOid).getAsString(PARAM_KEY_ACCOUNT_NO);
				}

				spService.setServiceName(MksServiceEnum.CASH_MB_NEW_REDEMPTION_COUPON_PAYMENT_ENTRY);
				spService.put(PARAM_KEY_AMOUNT               , odemeTutari);
				spService.put(PARAM_KEY_BANK_BRANCH_CODE_OID , bankBranchCodeOid);
				spService.put(PARAM_KEY_CORRBANK_ACCOUNT_NO  , corrbankAccountNo);
				spService.put(PARAM_KEY_MBR_ID_OID           , (null == memberMap.get(mbrIdOid) ? mbrIdOid : memberMap.get(mbrIdOid)));
				spService.put(PARAM_KEY_CURR_CODE_OID        , currCodeOid);
				
				spTrans = ServiceExecuter.execute(spService);

				if (spTrans.existsAndNotBlank(PARAM_KEY_TRANS_PAYMENT_REFNO)) {
					tvsVarantBildirim.put(PARAM_KEY_MKK_PAYMENT_REFNO, spTrans.getAsString(PARAM_KEY_TRANS_PAYMENT_REFNO));
					tvsFonBildirim.put(PARAM_KEY_MKK_PAYMENT_REFNO, spTrans.getAsString(PARAM_KEY_TRANS_PAYMENT_REFNO));
				}
				
				SP itfaSp = RedemptionUtil.getItfaYontemi(isinOid);
				boolean tvsVarantItfaNotif = mbrId.equals(KSPConstants.TAKASBANK_CODE) && secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)
						&& itfaSp.existsAndNotEmpty(PARAM_KEY_ITFA_YONTEM_CESIDI) && itfaSp.getAsString(PARAM_KEY_ITFA_YONTEM_CESIDI).equals("NO") &&
						(isinSp.get(PARAM_KEY_DET_CLASS_CODE).toString().equals("AVR") || isinSp.get(PARAM_KEY_DET_CLASS_CODE).toString().equals("SVR"));

				boolean tvsFonNotif = mbrId.equals(KSPConstants.TAKASBANK_CODE) && secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON);

				int vrNotifCounter  = 0;
				int fonNotifCounter = 0;
				OdemeBilgileri odemeBilgisi = null;
				for (int j = 0; j < list.size(); j++) {
					odemeBilgisi = list.get(j);

					// Update with service because of CAST
					updateOdemeBilgileri(odemeBilgisi.getObjid(), RedemptionConstants.ODEME_BILGILERI_ONAY, spTrans.getAsString(PARAM_KEY_TRANS_OID));
					
					totalAmount = totalAmount.add(odemeBilgisi.getOdemeTutari());
					
					if (tvsVarantItfaNotif) {
						tvsVarantBildirim.put(PARAM_KEY_TABLE, vrNotifCounter, PARAM_KEY_SEQUENCE_NO, vrNotifCounter + 1);
						tvsVarantBildirim.put(PARAM_KEY_TABLE, vrNotifCounter, PARAM_KEY_ISIN, isin);
						tvsVarantBildirim.put(PARAM_KEY_TABLE, vrNotifCounter, PARAM_KEY_VADE, odemeYapilacakKiymet.getVadeTarihi().toString());
						tvsVarantBildirim.put(PARAM_KEY_TABLE, vrNotifCounter, PARAM_KEY_UYE, mbrId);
						tvsVarantBildirim.put(PARAM_KEY_TABLE, vrNotifCounter, PARAM_KEY_HESAP, RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(odemeBilgisi.getCsdAccIdOid()).getAsString(PARAM_KEY_ACC_NO));
						tvsVarantBildirim.put(PARAM_KEY_TABLE, vrNotifCounter, PARAM_KEY_NOMINAL, odemeBilgisi.getNominal());
						tvsVarantBildirim.put(PARAM_KEY_TABLE, vrNotifCounter, PARAM_KEY_DONUSUM_KATSAYISI,  itfaSp.existsAndNotBlank(PARAM_KEY_YATIRIM_ARACI_KIYMET_DEGISIM_ORANI) ? itfaSp.get(PARAM_KEY_YATIRIM_ARACI_KIYMET_DEGISIM_ORANI).toBigDecimal() : BigDecimal.ZERO);
						tvsVarantBildirim.put(PARAM_KEY_TABLE, vrNotifCounter, PARAM_KEY_ODEME_TUTARI, odemeBilgisi.getOdemeTutari());
						vrNotifCounter++;
					}

					if (tvsFonNotif) {
						tvsFonBildirim.put(PARAM_KEY_TABLE, fonNotifCounter, PARAM_KEY_SEQUENCE_NO, fonNotifCounter + 1);
						tvsFonBildirim.put(PARAM_KEY_TABLE, fonNotifCounter, PARAM_KEY_ISIN, isin);
						tvsFonBildirim.put(PARAM_KEY_TABLE, fonNotifCounter, PARAM_KEY_VADE, odemeYapilacakKiymet.getVadeTarihi().toString());
						tvsFonBildirim.put(PARAM_KEY_TABLE, fonNotifCounter, PARAM_KEY_UYE, mbrId);
						tvsFonBildirim.put(PARAM_KEY_TABLE, fonNotifCounter, PARAM_KEY_HESAP, RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(odemeBilgisi.getCsdAccIdOid()).getAsString(PARAM_KEY_ACC_NO));
						tvsFonBildirim.put(PARAM_KEY_TABLE, fonNotifCounter, PARAM_KEY_NOMINAL, odemeBilgisi.getNominal());
						if (StringUtils.equals(RedemptionConstants.ISLEM_TURU_ITFA, odemeYapilacakKiymet.getIslemTuru()))
							tvsFonBildirim.put(PARAM_KEY_TABLE, fonNotifCounter, PARAM_KEY_FAIZ_ORANI, RedemptionUtil.getFonDescByIsinOid(isinOid).get(PARAM_KEY_FAIZ_ORANI).toBigDecimal());
						else
							tvsFonBildirim.put(PARAM_KEY_TABLE, fonNotifCounter, PARAM_KEY_FAIZ_ORANI, RedemptionUtil.getFonCouponDescByIsinAndVade(isinOid, MKKDateTimeUtil.formatAsMKKDate(odemeYapilacakKiymet.getVadeTarihi())).get(PARAM_KEY_FAIZ_ORANI).toBigDecimal());
						
						tvsFonBildirim.put(PARAM_KEY_TABLE, fonNotifCounter, PARAM_KEY_ODEME_TUTARI, odemeBilgisi.getOdemeTutari());
						fonNotifCounter++;
					}
				}
				
				if (tvsVarantItfaNotif)
					RedemptionUtil.call_NOTIFICATION(tvsVarantBildirim, "1", ErrorConstants._0000_errorCode, INFO_SUCCESS_RESULT, true);

				if (tvsFonNotif)
					RedemptionUtil.call_NOTIFICATION(tvsFonBildirim, "1", ErrorConstants._0000_errorCode, INFO_SUCCESS_RESULT, true);
			}
			
			// Ödeme yapılan muhabir banka hesap numarası 4084-16-1 veya 4084-19-1 veya 4084-16YP-10101 veya 4084-16YP-10120
			if (corrbankAccountNo.equals(KSPConstants.ACCOUNT_NO_4084_16_1) || corrbankAccountNo.equals(KSPConstants.ACCOUNT_NO_4084_19_1) 
					|| corrbankAccountNo.equals(KSPConstants.ACCOUNT_NO_4084_16YP_10101) || corrbankAccountNo.equals(KSPConstants.ACCOUNT_NO_4084_16YP_10120)) {
				
				SP ihracMemberSP  = RedemptionUtil.call_ACCOUNT_GET_MEMBER("", ihracMbrIdOid);
				Currency currency = CacheHelper.getCacheByOid(currCodeOid, Currency.class);
				
				SP paymentNofifSP = new SP();
				paymentNofifSP.put(KSPConstants.MESSAGE_PARAM_TYPE    , KSPConstants.ITFA);
				paymentNofifSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE , KSPConstants.PURPOSE_ISSUER_PAYMENT_NOTIF);
				paymentNofifSP.put(PARAM_KEY_MBR_ID       , ihracMemberSP.getAsString(PARAM_KEY_MBR_ID));
				paymentNofifSP.put(PARAM_KEY_MBR_TITLE    , ihracMemberSP.getAsString(PARAM_KEY_MBR_TITLE));
				paymentNofifSP.put(PARAM_KEY_PAYMENT_DATE , todayStr);
				paymentNofifSP.put(PARAM_KEY_PAYMENT_TYPE , RedemptionUtil.getProcessTypeDesc(odemeYapilacakKiymet.getIslemTuru()));
				paymentNofifSP.put(PARAM_KEY_ISIN         , isin);
				paymentNofifSP.put(PARAM_KEY_CURRENCY     , currency != null ? currency.getCurrencyCode() : "");
				paymentNofifSP.put(PARAM_KEY_AMOUNT       , totalAmount);
				
				RedemptionUtil.call_NOTIFICATION(paymentNofifSP, "1", ErrorConstants._0000_errorCode, INFO_SUCCESS_RESULT, true);
			}
			
			session.flush();

			// Call IK18
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.DIBS_ITFA_IK18);
			serviceSP.putAll(spin);
			serviceSP.put(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID, odemeYapilacakKiymetOid);
			ServiceExecuter.execute(serviceSP);

			RedemptionUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, INFO_SUCCESS_RESULT, true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	public static SP processIK14Duzeltme(SP spin) throws KSPException {
		String mbrID    = spin.get(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE).toString();
		String userCode = spin.get(KSPConstants.MESSAGE_PARAM_SENDER_USER).toString();
		String purpose  = spin.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);
		SP authBag      = RedemptionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.ITFA, purpose);
		if (authBag.isEmpty())
			throw new KSPException(ErrorConstants.MY04_errorCode, WARNING_INSUFFICIENT_AUTH);

		try {
			Session session = HibernateUtil.getSession();
			
			String odemeYapilacakKiymetOid = spin.getAsString(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID);
			
			OdemeYapilacakKiymet odemeYapilacakKiymet = session.get(OdemeYapilacakKiymet.class, odemeYapilacakKiymetOid);
			if (!odemeYapilacakKiymet.getOpStat().equals(RedemptionConstants.ODEME_YAPILACAK_KIYMET_OB))
				throw new KSPException(ErrorConstants.IK03_errorCode, "Ödeme yapılacak Kıymet Ref no’ya ait kaydın durum kodu “OB =Onay Bekleyen” olmalıdır.");

			odemeYapilacakKiymet.setOpStat(RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
			session.update(odemeYapilacakKiymet);
			session.flush();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("update OdemeBilgileri ob ");
			queryBuilder.append("   set ob.opStat = :newOpStat");
			queryBuilder.append(" where ob.odemeYapilacakKiymet.objid = :odemeYapilacakKiymetOid ");
			queryBuilder.append("   and ob.opStat = :opStat ");
			queryBuilder.append("   and ob.distListOid is null ");
			queryBuilder.append("   and ob.balanceOid  is null ");
			
			Query<?> updateQuery = session.createQuery(queryBuilder.toString());
			updateQuery.setParameter(QUERY_PARAM_ODEME_YAPILACAK_KIYMET_OID , odemeYapilacakKiymetOid);
			updateQuery.setParameter(QUERY_PARAM_OP_STAT                    , RedemptionConstants.ODEME_BILGILERI_OB);
			updateQuery.setParameter(QUERY_PARAM_NEW_OP_STAT                , RedemptionConstants.ODEME_BILGILERI_GIRIS);

			int updatedRecordCount = updateQuery.executeUpdate();
			
			MkkLogger.log(MkkLevel.INFO, "processIK14Duzeltme >> " + updatedRecordCount + " record(s) updated" );
			
			RedemptionUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, INFO_SUCCESS_RESULT, true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK14_CANCEL)
	public static SP processIK14Iptal(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String odemeYapilacakKiymetOid = spin.getAsString(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID);

			String mbrID    = spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);
			String userCode = spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
			String purpose  = spin.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);

			SP authBag = RedemptionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.ITFA, purpose);
			if (authBag.isEmpty())
				throw new KSPException(ErrorConstants.MY04_errorCode, WARNING_INSUFFICIENT_AUTH);

			OdemeYapilacakKiymet odemeYapilacakKiymet = session.get(OdemeYapilacakKiymet.class, odemeYapilacakKiymetOid);

			// DIBS_ODEME_YAPILACAK_KIYMET tablosundaki kaydın durumu IP olarak güncellenir.
			odemeYapilacakKiymet.setOpStat(RedemptionConstants.ODEME_YAPILACAK_KIYMET_IPTAL);
			session.update(odemeYapilacakKiymet);
			session.flush();

			// DIBS_ODEME_BILGILERI tablosundaki kayıtların durumu da IP olarak güncellenir.
			Query<OdemeBilgileri> updateQuery = session.createQuery("update OdemeBilgileri ob set ob.opStat = :newOpStat where ob.odemeYapilacakKiymet = :odemeYapilacakKiymetOid");
			updateQuery.setParameter(QUERY_PARAM_ODEME_YAPILACAK_KIYMET_OID , odemeYapilacakKiymet);
			updateQuery.setParameter(QUERY_PARAM_NEW_OP_STAT                , RedemptionConstants.ODEME_YAPILACAK_KIYMET_IPTAL);
			
			int updatedRecordCount = updateQuery.executeUpdate();
			
			MkkLogger.log(MkkLevel.INFO, "processIK14Iptal >> " + updatedRecordCount + " record(s) updated" );

			RedemptionUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, INFO_SUCCESS_RESULT, true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	// CAST : Avoid direct or indirect remote calls inside a loop
	public static void updateOdemeBilgileri(String odemeBilgisiOid, String opStat, String coreBankTransOid) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.DIBS_ITFA_IK14_UPDATE_ODEME_BILGILERI);
		serviceSP.put(PARAM_KEY_OBJID              , odemeBilgisiOid);
		serviceSP.put(PARAM_KEY_OP_STAT            , opStat);
		if(coreBankTransOid != null)
			serviceSP.put(PARAM_KEY_CORRBANK_TRANS_OID , coreBankTransOid);
		
		ServiceExecuter.execute(serviceSP);
	}
	
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK14_UPDATE_ODEME_BILGILERI)
	public static SP updateOdemeBilgileri(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String odemeBilgisiOid  = spin.getAsString(PARAM_KEY_OBJID);
			String opStat           = spin.getAsString(PARAM_KEY_OP_STAT);
			String coreBankTransOid = spin.getAsStringNotFound(PARAM_KEY_CORRBANK_TRANS_OID);

			OdemeBilgileri odemeBilgisi = session.get(OdemeBilgileri.class, odemeBilgisiOid);

			odemeBilgisi.setOpStat(opStat);
			if(StringUtils.isNotBlank(coreBankTransOid)) {
				odemeBilgisi.setCommissionDate(new MKKDateTime(true).getTime());
				odemeBilgisi.setCoreBankTransOid(coreBankTransOid);
			}

			session.update(odemeBilgisi);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static final void controlCorrBankAccBalance(String bankBranchOid, String odemeYapilacakHesapNo, String mbrIdOid, String toplamOdemeTutari, String currCodeOid) throws KSPException {
		try {
			String corrBal = RedemptionUtil.getCorrBankAccBalance(bankBranchOid, odemeYapilacakHesapNo, currCodeOid, mbrIdOid);
			BigDecimal corrBankAccBal = new BigDecimal(corrBal);
			if (corrBankAccBal.compareTo(new BigDecimal(toplamOdemeTutari)) < 0)
				throw new KSPException(ErrorConstants.IK02_errorCode, "Muhabir banka hesap bakiye listesinde ödeme için yeterli bakiye olmalıdır.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	
	@SuppressWarnings("unchecked")
	private static List<OdemeBilgileri> getOdemeBilgileri(String odemeYapilacakKiymetOid, String mbrId,String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ob from OdemeBilgileri ob, AccsInMbr aim  ");
			queryBuilder.append(" where ob.odemeYapilacakKiymet.objid = :odemeYapilacakKiymetOid ");
			queryBuilder.append("   and ob.opStat = :opStat ");
			queryBuilder.append("   and ob.csdAccIdOid = aim.account.objid ");
			queryBuilder.append("   and aim.memberByMbrIdOid.mbrId = :memberCode ");
			queryBuilder.append("   and ob.distListOid is null ");
			queryBuilder.append("   and ob.balanceOid  is null ");
		
			Query<OdemeBilgileri> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ODEME_YAPILACAK_KIYMET_OID , odemeYapilacakKiymetOid);
			query.setParameter(QUERY_PARAM_OP_STAT                    , opStat);
			query.setParameter(QUERY_PARAM_MEMBER_CODE                , mbrId);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
	
	@SuppressWarnings("unchecked")
	private static void checkOdemeYapilacakKiymet(OdemeYapilacakKiymet odemeYapilacakKiymet) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder oykQueryBuilder = new StringBuilder();
			oykQueryBuilder.append("select oyk from OdemeYapilacakKiymet oyk ");
			oykQueryBuilder.append(" where oyk.isinMicOid =:isinMicOid ");
			oykQueryBuilder.append("   and oyk.opStat in (:opStat1,:opStat2) ");
			oykQueryBuilder.append("   and oyk.vadeTarihi = to_date(:vadeTarihi, 'YYYYMMDD') ");
			oykQueryBuilder.append("   and oyk.islemTuru  = :islemTuru ");

			Query<OdemeYapilacakKiymet> queryOyk = session.createQuery(oykQueryBuilder.toString());
			queryOyk.setParameter(QUERY_PARAM_ISIN_MIC_OID , odemeYapilacakKiymet.getIsinMicOid());
			queryOyk.setParameter(QUERY_PARAM_OP_STAT1     , RedemptionConstants.ODEME_BILGILERI_GIRIS);
			queryOyk.setParameter(QUERY_PARAM_OP_STAT2     , RedemptionConstants.ODEME_BILGILERI_OB);
			queryOyk.setParameter(QUERY_PARAM_VADE_TARIHI  , MKKDateTimeUtil.formatAsMKKDate(odemeYapilacakKiymet.getVadeTarihi()));
			queryOyk.setParameter(QUERY_PARAM_ISLEM_TURU   , RedemptionConstants.ISLEM_TURU_KUPON);
			if (!queryOyk.list().isEmpty())
				throw new KSPException(ErrorConstants.IK66_errorCode, "Kupon ödemesi yapılmadan İtfa ödemesi yapılmamalıdır.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}