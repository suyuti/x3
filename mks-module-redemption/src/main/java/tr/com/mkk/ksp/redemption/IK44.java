package tr.com.mkk.ksp.redemption;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.EarlyRedemptionRequest;
import tr.com.mkk.ksp.redemption.orm.OdemeBilgileri;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

@Component(name = MksComponent.Redemption)
public class IK44 {

	/**
	 * Service Type : MKS service BATCH Service Name: DIBS_ITFA_IK44_BATCH
	 * 
	 * @throws KSPException Spect : http://confluence.mkk.com.tr/pages/viewpage.action?pageId= 12058717
	 */

	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK44_BATCH)
	public SP process(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();
			/** Turu OST olan ISINlar bulunuyor. */
			Query<?> query = session.createQuery("select isin from Isin isin, SecClasses sc, SecType st, OSTDesc od, DIBSDesc dd " +
					"where  trunc(od.erkenItfaOdemeTarihi) = trunc(:today) " +
					"and isin.detClassCode = st.secTypeCode " +
					"and dd.ostDescOid = od.objid " +
					"and dd.isinOid = isin.objid " +
					"and st.secClassCodeOid = sc.objid " +
					"and sc.secClassCode = :secClassCode ");
			query.setParameter("today", new MKKDateTime().getDateTime());
			query.setParameter("secClassCode", KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL);
			Iterator it = query.iterate();
			int counter = 0;
			while (it.hasNext()) {
				orderSum++;
				Isin isin = (Isin) it.next();
				String isinMicOid = RedemptionUtil.getIsinMicOid(isin.getIsin(), "XIST");
				OdemeYapilacakKiymet oyk = new OdemeYapilacakKiymet();
				String oldDoykObjid = RedemptionUtil.getOdemeYapilacakKiymet(isinMicOid, RedemptionConstants.ISLEM_TURU_ERKEN_ITFA,
						new MKKDateTime(true).toDateString().toString(), RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
				RedemptionUtil.deleteOdemeYapilacakKiymet(isinMicOid, RedemptionConstants.ISLEM_TURU_ERKEN_ITFA,
						new MKKDateTime(true).toDateString().toString(), RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
				RedemptionUtil.deleteOdemeBilgileri(oldDoykObjid);
				oyk.setIsinMicOid(isinMicOid);
				oyk.setVadeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
				oyk.setRefNo(RedemptionUtil.generateReferenceNo(RedemptionConstants.SEQUENCE_ODEME_YAPILACAK_KIYMET));
				oyk.setMesajTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
				oyk.setIslemTuru(RedemptionConstants.ISLEM_TURU_ERKEN_ITFA);
				oyk.setOpStat(RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
				oyk.setTcmbRaporFlag(RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
				session.save(oyk);
				Query<EarlyRedemptionRequest> queryEarlyRedemptionRequest = session.createQuery("SELECT e FROM EarlyRedemptionRequest e where "
						+ " e.isinMicOid=:isinMicOid "
						+ " and e.opStat in (:opStats) "
						+ " and e.apFlag != 'P' " );
				queryEarlyRedemptionRequest.setParameter("isinMicOid", isinMicOid);
				queryEarlyRedemptionRequest.setParameterList("opStats", new String[] { "GR", "ON", "KG", "RG", "IG", "GO", "IP", "RO", "KI", "IO", "II" });
				
				List<EarlyRedemptionRequest> queryEarlyRedemptionRequestList = queryEarlyRedemptionRequest.list();
				
				for (EarlyRedemptionRequest err :queryEarlyRedemptionRequestList ){
					orderSum++;
					err.setApFlag("P");
					EntityUtil.saveOrUpdateEntity(err);
					
					EarlyRedemptionRequest errActive = new EarlyRedemptionRequest();
					errActive.setMbrIdOid (err.getMbrIdOid());
					errActive.setAccIdOid (err.getAccIdOid());
					errActive.setSubAccOid (err.getSubAccOid());
					errActive.setAddDefCodeOid (err.getAddDefCodeOid());
					errActive.setIsinMicOid (err.getIsinMicOid());
					errActive.setAmount ( err.getAmount());
					errActive.setRequestDate ( err.getRequestDate());
					errActive.setOpType ( err.getOpType());
					errActive.setExplanation(err.getExplanation());
					errActive.setMbrUserOid( err.getMbrUserOid());
					errActive.setRefKey( err.getRefKey());
					errActive.setIhMbrIdOid( err.getIhMbrIdOid());
					errActive.setOpStat("PI");
					errActive.setApFlag("A");
					errActive.setMsgIdOid(spin.getAsString("MSG_FUNCTION_OID"));
					EntityUtil.saveOrUpdateEntity(errActive);
				}
				HibernateUtil.evict(isin);
			}
			session.flush();
		Query<?> query2 = session.createQuery("select im, oyk from  IsinsMic im, SecClasses sc, SecType st, OdemeYapilacakKiymet oyk " +
					"where oyk.isinMicOid = im.objid and trunc(oyk.vadeTarihi) = trunc(:today) " +
					"and oyk.opStat='GR' and oyk.islemTuru='E' and " +
					"im.isin.detClassCode = st.secTypeCode " +
					"and st.secClassCodeOid = sc.objid " +
					"and sc.secClassCode = :secClassCode ");
			query2.setDate("today", new MKKDateTime().getDateTime());
			query2.setParameter("secClassCode", KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL);
			it = query2.iterate();
			while (it.hasNext()) {
				orderSum++;
				Object[] o = (Object[]) it.next();
				IsinsMic im = (IsinsMic) o[0];
				OdemeYapilacakKiymet oyk = (OdemeYapilacakKiymet) o[1];
				String isinMicOid = im.getObjid();
				List<Object[]> balanceList = RedemptionUtil.getSubAccountBalances(KSPConstants.ITFA_BLOKAJ, isinMicOid);
				for (Object[] balanceObject : balanceList ) {
				
					String accountOid = String.valueOf(balanceObject[2]);
					String subAccountOid = String.valueOf(balanceObject[7]);
					BigDecimal balance =  new BigDecimal(String.valueOf(balanceObject[3]));
					OdemeBilgileri ob = new OdemeBilgileri();
					ob.setRefNo(RedemptionUtil.generateReferenceNo(RedemptionConstants.SEQUENCE_ODEME_BILGILERI));
					ob.setOdemeYapilacakKiymet(oyk);
					ob.setCsdAccIdOid(accountOid);
					ob.setSubAccountOid(subAccountOid);
					ob.setIsinMicOid(isinMicOid);
					ob.setNominal(balance);
					ob.setOpStat(KSPConstants.OP_STAT_GIRIS);
					session.save(ob);
				}
			}
			session.flush();
			RedemptionUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "İşlem başarıyla tamamlanmıştır.", true);
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spout;
	}
}