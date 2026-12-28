package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BORSA_ISLEM_DURUMU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAPITAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUPON_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CP_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DBA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DBA_CP_GUNC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DBA_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAK_SAHIPLIGI_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_GERCEKLESEN_ULKE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_NEVI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPON_SAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERKEZI_SAKLAMACI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIM_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REAL_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REAL_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_SEKLI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STRIP_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATU;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TYPE;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.D_SATIS;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.ITFA_HAK_SAHIPLIGI_TARIHI;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.REAL_HAK_SAHIPLIGI_TARIHI;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.DBACouponDesc;
import tr.com.mkk.ksp.securities.orm.DBADesc;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author abesler
 */
@SuppressWarnings("unchecked")
public class TM126 {

	private TM126() {}

	public static SP processNew(SP spIn) throws KSPException, DaoException {
		Session session = HibernateUtil.getSession();

		SP spOut = new SP();
		
		String userCode     = spIn.getAsString(PARAM_KEY_SENDER);
		String msgFunction  = spIn.getAsString(PARAM_KEY_PURPOSE);
		String msgType      = spIn.getAsString(PARAM_KEY_TYPE);
		String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);
		String messageIdOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
		
		String isinCode     = spIn.getAsString(PARAM_KEY_ISIN);
		String kiymetNevi   = spIn.getAsString(PARAM_KEY_KIYMET_NEVI);
		String stripIsin    = spIn.getAsString(PARAM_KEY_STRIP_ISIN);
		String kiymetSinifi = spIn.getAsString(PARAM_KEY_KIYMET_SINIFI);
		String ihracciUye   = spIn.getAsString(PARAM_KEY_IHRACCI_UYE);
		
		int kuponSayisi = spIn.getIntOrZero(PARAM_KEY_KUPON_SAYISI);

		StringBuilder sb = new StringBuilder("");

		for (int j = 0; j < spIn.getSize(PARAM_KEY_IHRAC_GERCEKLESEN_ULKE); j++) {
			if (spIn.get(PARAM_KEY_IHRAC_GERCEKLESEN_ULKE, j, PARAM_KEY_CHECK).toBoolean())
				sb.append(spIn.get(PARAM_KEY_IHRAC_GERCEKLESEN_ULKE, j, PARAM_KEY_COUNTRY_CODE) + ",");
		}

		String ihracGerceklesenUlke = sb.toString();

		// Yetki kontroü yapılmaktadır. 
		SecuritiesUtil.checkUserPrivilage(userCode, senderMember, msgType, msgFunction);

		try {
			SP isinSp = SecuritiesUtil.getSecuritiesIsin(PARAM_KEY_ISIN, isinCode);

			if (!isinSp.existsKey(PARAM_KEY_ISIN_OID))
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN Kodu tanımlı olmalıdır.", new String[] { isinCode });

			String isinOid     = isinSp.getAsString(PARAM_KEY_ISIN_OID);
			BigDecimal capital = isinSp.get(PARAM_KEY_CAPITAL).toBigDecimal();
			SP stripIsinSp     = null;

			if (!StringUtils.isEmpty(stripIsin)) {
				stripIsinSp = SecuritiesUtil.getSecuritiesIsin(PARAM_KEY_ISIN, stripIsin);

				if (!kiymetNevi.equals(SecuritiesConstants.TUM_KIYMET) && stripIsinSp.isEmpty())
					throw new KSPException(ErrorConstants.TM815_errorCode, "Strip Üst ISIN Kodu bulunmamaktadır.");
			}

			checkTM413(ihracciUye);

			if (kiymetSinifi.equals(PARAM_KEY_DBA)) {

				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append(" select dbaDesc                    ");
				queryBuilder.append("   from DBADesc dbaDesc            ");
				queryBuilder.append("  where dbaDesc.isinOid = :isinOid ");
				queryBuilder.append("    and dbaDesc.opType  = :type    ");
				queryBuilder.append("    and dbaDesc.opStat  = :statu   ");

				Query<DBADesc> dbaDescQuery = session.createQuery(queryBuilder.toString());
				dbaDescQuery.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
				dbaDescQuery.setParameter(QUERY_PARAM_TYPE,     SecuritiesConstants.OP_TYPE_DESC);
				dbaDescQuery.setParameter(QUERY_PARAM_STATU,    SecuritiesConstants.OP_STAT_ENTRY);
				
				List<DBADesc> dbaDescList = dbaDescQuery.list();

				if (!dbaDescList.isEmpty())
					throw new KSPException(ErrorConstants.TM910_errorCode, "DBA_DESC ve DBA_COUPON_DESC tablolarında ISIN kodu için işlem türü T-Tanım ve durum kodu GR-Giriş olan kayıt olmamalıdır.");

				StringBuilder queryBuilder2 = new StringBuilder();
				queryBuilder2.append(" select dbaCouponDesc                    ");
				queryBuilder2.append("   from DBACouponDesc dbaCouponDesc      ");
				queryBuilder2.append("  where dbaCouponDesc.isinOid = :isinOid ");
				queryBuilder2.append("    and dbaCouponDesc.opStat  = :statu   ");
				queryBuilder2.append("    and dbaCouponDesc.opType  = :type    ");
				
				Query<DBACouponDesc> dbaCouponDescQuery = session.createQuery(queryBuilder2.toString());
				dbaCouponDescQuery.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
				dbaCouponDescQuery.setParameter(QUERY_PARAM_STATU,    SecuritiesConstants.OP_STAT_ENTRY);
				dbaCouponDescQuery.setParameter(QUERY_PARAM_TYPE,     SecuritiesConstants.OP_TYPE_DESC);
				
				List<DBACouponDesc> dbaCouponDescList = dbaCouponDescQuery.list();

				if (!dbaCouponDescList.isEmpty())
					throw new KSPException(ErrorConstants.TM910_errorCode, "DBA_DESC ve DBA_COUPON_DESC tablolarında ISIN kodu için işlem türü T-Tanım ve durum kodu GR-Giriş olan kayıt olmamalıdır.");

				SP ddbsDescSP = null;
				
				try {
					ddbsDescSP = SecuritiesUtil.getDdbsDescSP(isinOid);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "processNew >> getDdbsDescSP() is failed !!", e);
				}

				if (ddbsDescSP != null && ddbsDescSP.existsKey(PARAM_KEY_OBJID))
					throw new KSPException(ErrorConstants.TM969_errorCode, "İlgili ISIN Kodu için DDBS_DESC ve DDBS_COUPONS listesinde kayıt olmamalıdır.");

				checkMY45(stripIsinSp);
			}

			if ((SecuritiesConstants.ANAPARA.equals(kiymetNevi) || SecuritiesConstants.KUPON.equals(kiymetNevi)) && StringUtils.isEmpty(stripIsin))
				throw new KSPException(ErrorConstants.MY44_errorCode, "Kıymet Nev-i ANAPARA veya KUPON olması durumunda STRIP UST ISIN kodu sahası boş geçilemez.");

			int counter = 0;
			for (int i = 0; i < spIn.getSize(PARAM_KEY_COUPON_LIST); i++) {
				if (spIn.existsAndNotBlank(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI))
					counter++;
			}

			if ((0 != kuponSayisi && kuponSayisi != counter) || (0 == kuponSayisi && counter > 0))
				throw new KSPException(ErrorConstants.TM881_errorCode, "Kupon Sayısı kadar Kupon Faiz Ödeme Tarihi bilgisi girilmelidir.");

			counter = 0;
			for (int i = 0; i < spIn.getSize(PARAM_KEY_COUPON_LIST); i++) {
				if (spIn.existsAndNotBlank(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_HAK_SAHIPLIGI_TARIHI))
					counter++;
			}

			if ((0 != kuponSayisi && kuponSayisi != counter) || (0 == kuponSayisi && counter > 0))
				throw new KSPException(ErrorConstants.TM885_errorCode, "Kupon Sayısı kadar Kupon Hak Sahipliği bilgisi girilmelidir.");

			if (kiymetSinifi.equals(PARAM_KEY_DBA)) {
				DBADesc dbaDesc = new DBADesc();

				if (spIn.existsKey(PARAM_KEY_ACIKLAMA))
					dbaDesc.setAciklama(spIn.getAsString(PARAM_KEY_ACIKLAMA));

				dbaDesc.setOpStat(SecuritiesConstants.OP_STAT_ENTRY);
				dbaDesc.setOpType(SecuritiesConstants.OP_TYPE_DESC);

				BigDecimal faizOrani;
				if (StringUtils.isBlank(spIn.getAsString(PARAM_KEY_FAIZ_ORANI)))
					faizOrani = new BigDecimal(1);
				else
					faizOrani = new BigDecimal(spIn.getAsString(PARAM_KEY_FAIZ_ORANI));

				if (spIn.existsKey(PARAM_KEY_FAIZ_ORANI))
					dbaDesc.setFaizOrani(faizOrani);

				if (spIn.existsKey(PARAM_KEY_FAIZ_ORANI_TURU))
					dbaDesc.setFaizOraniTuru(spIn.getAsString(PARAM_KEY_FAIZ_ORANI_TURU));

				if (!ihracGerceklesenUlke.equals(""))
					dbaDesc.setIhracGerceklesenUlke(ihracGerceklesenUlke);

				if (spIn.existsKey(PARAM_KEY_MERKEZI_SAKLAMACI))
					dbaDesc.setMerkeziSaklamaci(spIn.getAsString(PARAM_KEY_MERKEZI_SAKLAMACI));

				dbaDesc.setBorsaIslemDurumu(spIn.getAsString(PARAM_KEY_BORSA_ISLEM_DURUMU));
				dbaDesc.setIsinOid(isinSp.getAsString(PARAM_KEY_ISIN_OID));
				
				if (StringUtils.isNotEmpty(stripIsin))
					dbaDesc.setStripUstIsinOid(stripIsinSp.getAsString(PARAM_KEY_ISIN_OID));

				if (spIn.existsKey(PARAM_KEY_ITFA_KURU))
					dbaDesc.setItfaKuru(new BigDecimal(spIn.getAsString(PARAM_KEY_ITFA_KURU)));

				dbaDesc.setEntMsgIdOid(messageIdOid);
				dbaDesc.setKiymetNevi(kiymetNevi);
				dbaDesc.setItfaHakSahipligiTarihi("".equals(spIn.getAsString(ITFA_HAK_SAHIPLIGI_TARIHI))
				        ? null
				        : MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(ITFA_HAK_SAHIPLIGI_TARIHI)));
				dbaDesc.setItfaOdemeTarihi("".equals(spIn.getAsString(PARAM_KEY_ITFA_ODEME_TARIHI))
				        ? null
				        : MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_ITFA_ODEME_TARIHI)));
				dbaDesc.setToplamIhracNominali(capital);
				dbaDesc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				
				EntityUtil.saveOrUpdateEntity(dbaDesc);

				// ONAY işlemi için objid bilgisi tutuluyor.
				spIn.put(PARAM_KEY_DBA_OBJID, dbaDesc.getObjid());

				for (int i = 0; i < spIn.getSize(PARAM_KEY_COUPON_LIST); i++) {
					DBACouponDesc dbaCp = new DBACouponDesc();
					dbaCp.setIsinOid(isinOid);

					if (spIn.existsAndNotBlank(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI)) {
						checkTM610(spIn, i);

						dbaCp.setFaizOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(
						        spIn.getAsString(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI)));
					}

					if (spIn.existsAndNotBlank(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_HAK_SAHIPLIGI_TARIHI))
						dbaCp.setHakSahipligiTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_HAK_SAHIPLIGI_TARIHI)));

					if (spIn.existsAndNotBlank(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI))
						dbaCp.setFaizOrani(spIn.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI).toBigDecimal());

					dbaCp.setEntMsgIdOid(messageIdOid);
					dbaCp.setOpStat(SecuritiesConstants.OP_STAT_ENTRY);
					dbaCp.setOpType(SecuritiesConstants.OP_TYPE_DESC);
					dbaCp.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					dbaCp.setAppMsgIdOid("");

					EntityUtil.saveOrUpdateEntity(dbaCp);

					// ONAY işlemi için objid bilgisi tutuluyor.
					spIn.put(PARAM_KEY_DBA_CP_GUNC, i, PARAM_KEY_CP_OBJID, dbaCp.getObjid());
					spIn.put(PARAM_KEY_DBA_CP_GUNC, i, PARAM_KEY_FAIZ_ODEME_TARIHI, dbaCp.getFaizOdemeTarihi() != null ? new MKKDateTime(dbaCp.getFaizOdemeTarihi()).toString() : "");
				}
				session.flush();

				SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_DESC);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static SP processUpdate(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			String userCode     = spIn.getAsString(PARAM_KEY_SENDER);
			String msgFunction  = spIn.getAsString(PARAM_KEY_PURPOSE);
			String msgType      = spIn.getAsString(PARAM_KEY_TYPE);
			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);
			String messageIdOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);

			SecuritiesUtil.checkUserPrivilage(userCode, senderMember, msgType, msgFunction);
			
			Session session     = HibernateUtil.getSession();
			String isinCode     = spIn.getAsString(PARAM_KEY_ISIN);
			String kiymetNevi   = spIn.getAsString(PARAM_KEY_KIYMET_NEVI);
			String stripIsin    = spIn.getAsString(PARAM_KEY_STRIP_ISIN);
			String kiymetSinifi = spIn.getAsString(PARAM_KEY_KIYMET_SINIFI);
			String ihracciUye   = spIn.getAsString(PARAM_KEY_IHRACCI_UYE);
			int kuponSayisi     = StringUtils.isNotBlank(spIn.getAsString(PARAM_KEY_KUPON_SAYISI)) ? spIn.get(PARAM_KEY_KUPON_SAYISI).toInteger() : 0;
			StringBuilder sb    = new StringBuilder("");
			
			for (int j = 0; j < spIn.getSize(PARAM_KEY_IHRAC_GERCEKLESEN_ULKE); ++j) {
				if (spIn.get(PARAM_KEY_IHRAC_GERCEKLESEN_ULKE, j, PARAM_KEY_CHECK).toBoolean())
					sb.append(spIn.get(PARAM_KEY_IHRAC_GERCEKLESEN_ULKE, j, PARAM_KEY_COUNTRY_CODE) + ",");
			}
			
			String ihracGerceklesenUlke = sb.toString();
			SP isinSp                   = SecuritiesUtil.getSecuritiesIsin(PARAM_KEY_ISIN, isinCode);
			BigDecimal capital          = isinSp.get(PARAM_KEY_CAPITAL).toBigDecimal();
			
			if (!isinSp.existsKey(PARAM_KEY_ISIN_OID))
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN Kodu tanımlı olmalıdır.");

			String isinOid = isinSp.getAsString(PARAM_KEY_ISIN_OID);
			SP stripIsinSp = null;

			if (StringUtils.isNotEmpty(stripIsin)) {
				stripIsinSp = SecuritiesUtil.getSecuritiesIsin(PARAM_KEY_ISIN, stripIsin);

				if (stripIsinSp.isEmpty())
					throw new KSPException(ErrorConstants.TM815_errorCode, "Strip Üst ISIN Kodu bulunmamaktadır.");
			}

			checkTM413(ihracciUye);

			if (kiymetSinifi.equals(PARAM_KEY_DBA)) {
				Query<DBADesc> dbaDescQuery = session.createQuery("select dbaDesc from DBADesc dbaDesc where dbaDesc.isinOid = :isinOid and dbaDesc.opStat = :statu");
				dbaDescQuery.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
				dbaDescQuery.setParameter(QUERY_PARAM_STATU,    SecuritiesConstants.OP_STAT_ENTRY);

				List<DBADesc> dbaDescList = dbaDescQuery.list();

				if (!dbaDescList.isEmpty())
					throw new KSPException(ErrorConstants.TM968_errorCode, "DBA_DESC ve DBA_COUPON_DESC listelerinde ISIN kodu için durum kodu GR –Giriş- olan kayıt olmamalıdır.");

				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append(" select dbaCouponDesc                    ");
				queryBuilder.append("   from DBACouponDesc dbaCouponDesc      ");
				queryBuilder.append("  where dbaCouponDesc.isinOid = :isinOid ");
				queryBuilder.append("    and dbaCouponDesc.opStat  = :statu   ");

				Query<DBACouponDesc> dbaCouponDescQuery = session.createQuery(queryBuilder.toString());
				dbaCouponDescQuery.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
				dbaCouponDescQuery.setParameter(QUERY_PARAM_STATU,    SecuritiesConstants.OP_STAT_ENTRY);
				
				List<DBACouponDesc> dbaCouponDescList = dbaCouponDescQuery.list();

				if (!dbaCouponDescList.isEmpty())
					throw new KSPException(ErrorConstants.TM968_errorCode, "DBA_DESC ve DBA_COUPON_DESC listelerinde ISIN kodu için durum kodu GR –Giriş- olan kayıt olmamalıdır.");

				checkMY45(stripIsinSp);
			}
			
			if ((SecuritiesConstants.ANAPARA.equals(kiymetNevi) || SecuritiesConstants.KUPON.equals(kiymetNevi)) && StringUtils.isEmpty(stripIsin))
				throw new KSPException(ErrorConstants.MY44_errorCode, "Kıymet Nev-i ANAPARA veya KUPON olması durumunda STRIP UST ISIN kodu sahası boş geçilemez.");

			int counter = 0;
			for (int i = 0; i < spIn.getSize(PARAM_KEY_COUPON_LIST); i++) {
				if (spIn.existsAndNotBlank(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI))
					counter++;
			}

			if (0 != kuponSayisi && kuponSayisi != counter)
				throw new KSPException(ErrorConstants.TM881_errorCode, "Kupon Sayısı kadar Kupon Faiz Ödeme Tarihi bilgisi girilmelidir.");

			counter = 0;
			for (int i = 0; i < spIn.getSize(PARAM_KEY_COUPON_LIST); i++) {
				if (spIn.existsAndNotBlank(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_HAK_SAHIPLIGI_TARIHI))
					counter++;
			}

			if (0 != kuponSayisi && kuponSayisi != counter)
				throw new KSPException(ErrorConstants.TM885_errorCode, "Kupon Sayısı kadar Kupon Hak Sahipliği bilgisi girilmelidir.");

			if (kiymetSinifi.equals(PARAM_KEY_DBA)) {
				DBADesc dbaDesc = new DBADesc();
				dbaDesc.setAciklama(spIn.getAsString(PARAM_KEY_ACIKLAMA));
				dbaDesc.setOpStat(SecuritiesConstants.OP_STAT_ENTRY);
				dbaDesc.setOpType(SecuritiesConstants.OP_TYPE_UPDATE);
				dbaDesc.setFaizOraniTuru(spIn.getAsString(PARAM_KEY_FAIZ_ORANI_TURU));
				dbaDesc.setIsinOid(isinSp.getAsString(PARAM_KEY_ISIN_OID));

				if (spIn.existsKey(PARAM_KEY_ITFA_KURU))
					dbaDesc.setItfaKuru(new BigDecimal(spIn.getAsString(PARAM_KEY_ITFA_KURU)));

				dbaDesc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				dbaDesc.setEntMsgIdOid(messageIdOid);
				dbaDesc.setKiymetNevi(kiymetNevi);

				if (StringUtils.isNotEmpty(stripIsin))
					dbaDesc.setStripUstIsinOid(stripIsinSp.getAsString(PARAM_KEY_ISIN_OID));

				dbaDesc.setItfaHakSahipligiTarihi("".equals(spIn.getAsString(ITFA_HAK_SAHIPLIGI_TARIHI))
				        ? null
				        : MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(ITFA_HAK_SAHIPLIGI_TARIHI)));
				dbaDesc.setItfaOdemeTarihi("".equals(spIn.getAsString(PARAM_KEY_ITFA_ODEME_TARIHI))
				        ? null
				        : MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_ITFA_ODEME_TARIHI)));
				dbaDesc.setToplamIhracNominali(capital);

				if (!ihracGerceklesenUlke.equals(""))
					dbaDesc.setIhracGerceklesenUlke(ihracGerceklesenUlke);

				if (spIn.existsKey(PARAM_KEY_MERKEZI_SAKLAMACI))
					dbaDesc.setMerkeziSaklamaci(spIn.getAsString(PARAM_KEY_MERKEZI_SAKLAMACI));

				if (spIn.existsAndNotBlank(PARAM_KEY_FAIZ_ORANI))
					dbaDesc.setFaizOrani(new BigDecimal(spIn.getAsString(PARAM_KEY_FAIZ_ORANI)));

				Isin isin = session.get(Isin.class, dbaDesc.getIsinOid());

				if (StringUtils.isNotEmpty(isin.getSatisSekli())) {
					if (isin.getSatisSekli().equals("E"))
						dbaDesc.setIhracTuru(D_SATIS);

					else if (isin.getSatisSekli().equals("H"))
						dbaDesc.setIhracTuru(spIn.getAsString(PARAM_KEY_SATIS_SEKLI));
				}
				else
					dbaDesc.setIhracTuru(spIn.getAsString(PARAM_KEY_SATIS_SEKLI));

				dbaDesc.setBorsaIslemDurumu(spIn.getAsString(PARAM_KEY_BORSA_ISLEM_DURUMU));

				EntityUtil.saveOrUpdateEntity(dbaDesc);

				// ONAY işlemi için objid bilgisi tutuluyor.
				spIn.put(PARAM_KEY_DBA_OBJID, dbaDesc.getObjid());

				for (int i = 0; i < spIn.getSize(PARAM_KEY_COUPON_LIST); i++) {
					DBACouponDesc dbaCp = new DBACouponDesc();
					dbaCp.setIsinOid(isinOid);

					if (spIn.existsKey(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_SELECTED) && spIn.getAsString(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_SELECTED).equals("1")) {
						if (spIn.existsAndNotBlank(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI)) {
							if (!spIn.getAsString(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI).equals(spIn.getAsString(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_FAIZ_ODEME_TARIHI)))
								checkTM610(spIn, i);
							dbaCp.setFaizOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI)));
						}

						if (spIn.existsAndNotBlank(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI))
							dbaCp.setFaizOrani(spIn.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI).toBigDecimal());

						if (spIn.existsAndNotBlank(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_HAK_SAHIPLIGI_TARIHI))
							dbaCp.setHakSahipligiTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_HAK_SAHIPLIGI_TARIHI)));
					}
					else {
						if (spIn.existsAndNotBlank(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_FAIZ_ODEME_TARIHI))
							dbaCp.setFaizOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_FAIZ_ODEME_TARIHI)));

						if (spIn.existsAndNotBlank(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_FAIZ_ORANI))
							dbaCp.setFaizOrani(spIn.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_FAIZ_ORANI).toBigDecimal());

						if (spIn.existsAndNotBlank(PARAM_KEY_COUPON_LIST, i, REAL_HAK_SAHIPLIGI_TARIHI))
							dbaCp.setHakSahipligiTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_COUPON_LIST, i, REAL_HAK_SAHIPLIGI_TARIHI)));
					}

					dbaCp.setEntMsgIdOid(messageIdOid);
					dbaCp.setDbaCouponDescOid(spIn.getAsString(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_CP_OBJID));
					dbaCp.setOpStat(SecuritiesConstants.OP_STAT_ENTRY);
					dbaCp.setOpType(SecuritiesConstants.OP_TYPE_UPDATE);
					dbaCp.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					dbaCp.setAppMsgIdOid("");

					EntityUtil.saveOrUpdateEntity(dbaCp);

					// ONAY işlemi için objid bilgisi tutuluyor.
					spIn.put(PARAM_KEY_DBA_CP_GUNC, i, PARAM_KEY_CP_OBJID, dbaCp.getObjid());
					spIn.put(PARAM_KEY_DBA_CP_GUNC, i, PARAM_KEY_FAIZ_ODEME_TARIHI, !dbaCp.getFaizOdemeTarihi().toString().isEmpty()
					        ? new MKKDateTime(dbaCp.getFaizOdemeTarihi()).toString()
					        : "");
				}
			}
			
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_DESC);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	private static void checkTM413(String ihracciUye) throws KSPException {
		SP memberSp = new SP();
		memberSp.put(PARAM_KEY_MEMBER_ID, ihracciUye);
		memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		memberSp = ServiceExecuter.execute(memberSp);

		if (!memberSp.existsKey(PARAM_KEY_MBR_OID))
			throw new KSPException(ErrorConstants.TM413_errorCode, "Üye kodu tanımlı olmalıdır.");
	}

	private static void checkTM610(SP spIn, int index) throws KSPException {
		if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(spIn.getAsString(PARAM_KEY_COUPON_LIST, index, PARAM_KEY_FAIZ_ODEME_TARIHI)), new MKKDateTime(true)))
			throw new KSPException(ErrorConstants.TM610_errorCode, "Faiz ödeme tarihi güncel tarihten küçük olmamalıdır.");
	}

	private static void checkMY45(SP stripIsinSp) throws KSPException {
		if (stripIsinSp != null) {
			SP stripDdbsDescSP = SecuritiesUtil.getDdbsDescSP(stripIsinSp.getAsString(PARAM_KEY_ISIN_OID));

			if (SecuritiesConstants.ANAPARA.equals(stripDdbsDescSP.getAsString(PARAM_KEY_KIYMET_NEVI)) || SecuritiesConstants.KUPON.equals(stripDdbsDescSP.getAsString(PARAM_KEY_KIYMET_NEVI)))
				throw new KSPException(ErrorConstants.MY45_errorCode, "STRIP UST ISIN kodu sahasına Kıymet Nev-i ANAPARA veya KUPON olan bir kıymete ait ISIN kodu girilemez.");
		}
	}
	
	
}