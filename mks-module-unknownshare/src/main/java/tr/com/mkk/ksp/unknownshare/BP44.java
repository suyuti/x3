package tr.com.mkk.ksp.unknownshare;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.SecDematSeriesEntry;

/**
 * Bilinmeyen Paylar işlemleri kapsamında yer alan
 * "Kıymet Dönüşümlerinin batch şeklinde Onaylanması" fonksiyonlarını çalıştıran
 * metotların classı.
 * 
 * @author vdogan
 * @author buner
 */

@Component(name = MksComponent.UnknownShare)
public class BP44 {

	@MksService(serviceName = MksServiceEnum.BP44_SEC_DEMAT_SERIES_DISPATCHER)
	public SP dispatcher(SP spin) throws Exception {
		try {

			String purpose = spin.getAsString("PURPOSE");
			String issuerMbrId = spin.getAsString("ISSUER_MBR_ID");
			String isin = spin.getAsString("ISIN");
			String tertip = spin.getAsString("TERTIP");
			String userCode = spin.getAsString("SENDER");
			String messageType = spin.getAsString("TYPE");
			String userType = spin.getAsString("SENDER_TYPE");
			String msgOid = spin.getAsString("MESSAGE_OID");

			UnknownShareUtil.hasPrivilege(userCode, issuerMbrId, messageType, purpose);

			SP mbrSp = UnknownShareUtil.getMemberById(issuerMbrId, KSPConstants.SENDER);
			String issuerMbrIdOid = mbrSp.getAsString("MBR_OID");

			SP memberISIN = UnknownShareUtil.getSecIsinById(isin);
			if (!memberISIN.getAsString("MBR_ID_OID").equals(issuerMbrIdOid)) {
				throw new KSPException(ErrorConstants.H022_errorCode, "ISIN kodu ihraçcı üye koduna ait olmalıdır");
			}

			if (UnknownShareConstants.PURPOSE_BP44_SEC_DEMAT_SERIES_ENTRY.equals(purpose))
				processEntry(issuerMbrIdOid, isin, tertip, userType, messageType, purpose, msgOid);
			else if (UnknownShareConstants.PURPOSE_BP44_SEC_DEMAT_SERIES_CANCEL.equals(purpose))
				processCancel(issuerMbrIdOid, isin, tertip, msgOid);

		}
		catch (KSPException e) {
			UnknownShareUtil.callNotificationInNewTx(spin, spin.getAsString("ORDER_INDEX"), e.getCode(), "");
			ExceptionHandler.throwException(e);
		}
		return new SP();

	}

	public static void processEntry(String issuerMbrIdOid, String isin, String tertip, String userType, String messageType, String purpose,
			String msgOid) throws Exception {
		Session session = null;
		try {

			SP isinSecClassSp = new SP();
			isinSecClassSp.put("ISIN", isin);
			isinSecClassSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			isinSecClassSp = ServiceExecuter.execute(isinSecClassSp);

			if (!isinSecClassSp.existsKey("SEC_CLASS_CODE")
					|| !isinSecClassSp.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_HS))
				throw new KSPException(ErrorConstants.TM619_errorCode, "Kıymet sınıfı HS(Hisse Senedi) olmalıdır.");

			SP isinMicSp = new SP();
			isinMicSp.put("ISIN", isin);
			isinMicSp.put("MIC", KSPConstants.MICS_XIST);
			isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinMicSp = ServiceExecuter.execute(isinMicSp);

			String isinMicOid = isinMicSp.getAsString("ISIN_MIC_OID");
			String isinOid = isinMicSp.getAsString("ISIN_OID");

			session = HibernateUtil.getSession();

			StringBuilder query = new StringBuilder("select secDematSeriesEntry from SecDematSeriesEntry secDematSeriesEntry  ");
			query.append("where secDematSeriesEntry.isinMicOid=:isinMicOid");
			query.append(" and secDematSeriesEntry.issuerMbrOid=:issuerMbrIdOid");
			query.append(" and secDematSeriesEntry.tertip=:tertip");
			query.append(" and secDematSeriesEntry.opStat=:opStat");
			Query result = session.createQuery(query.toString());
			result.setParameter("isinMicOid", isinMicOid);
			result.setParameter("issuerMbrIdOid", issuerMbrIdOid);
			result.setParameter("tertip", tertip);
			result.setParameter("opStat", UnknownShareConstants.OP_STAT_A);
			List list = result.list();

			if (list.size() > 0)
				throw new KSPException(ErrorConstants.BP016_errorCode,
						"Kaydileşme Bilgileri İzleme tablosunda ihraççı üye+ISIN+tertip bazında aktif durumda kayıt olmamalıdır.");

			SP demSp = new SP();
			demSp.put("ISIN_OID", isinOid);
			demSp.put("SERIES", tertip);
			demSp.setServiceName(MksServiceEnum.SECURITIES_GET_DENOMINATION);
			demSp = ServiceExecuter.execute(demSp);
			if (demSp.getSize("LIST") == 0)
				throw new KSPException(ErrorConstants.BP018_errorCode, "Küpür tablosunda ilgili ısın+tertip bazında kayıt olmalıdır.");

			SecDematSeriesEntry secEntry = new SecDematSeriesEntry();
			secEntry.setIsinMicOid(isinMicOid);
			secEntry.setIssuerMbrOid(issuerMbrIdOid);
			secEntry.setMsgIdOid(msgOid);
			secEntry.setOpStat(UnknownShareConstants.OP_STAT_A);
			secEntry.setTertip(tertip);
			session.save(secEntry);
			session.flush();

		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	public static void processCancel(String issuerMbrIdOid, String isin, String tertip, String msgOid) throws Exception {
		Session session = null;
		try {

			session = HibernateUtil.getSession();

			SP isinMicSp = new SP();
			isinMicSp.put("ISIN", isin);
			isinMicSp.put("MIC", KSPConstants.MICS_XIST);
			isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinMicSp = ServiceExecuter.execute(isinMicSp);

			String isinMicOid = isinMicSp.getAsString("ISIN_MIC_OID");

			StringBuilder query = new StringBuilder("select secDematSeriesEntry from SecDematSeriesEntry secDematSeriesEntry ");
			query.append("where secDematSeriesEntry.isinMicOid=:isinMicOid");
			query.append(" and secDematSeriesEntry.issuerMbrOid=:issuerMbrIdOid");
			query.append(" and secDematSeriesEntry.tertip=:tertip");
			query.append(" and secDematSeriesEntry.opStat='A'");
			Query result = session.createQuery(query.toString());
			result.setParameter("isinMicOid", isinMicOid);
			result.setParameter("issuerMbrIdOid", issuerMbrIdOid);
			result.setParameter("tertip", tertip);
			List list = result.list();

			if (list.size() == 0)
				throw new KSPException(ErrorConstants.BP017_errorCode,
						"Kaydileşme Bilgileri İzleme tablosunda ihraççı üye+ISIN+tertip bazında aktif durumda kayıt olmalıdır.");

			SecDematSeriesEntry secEntry = (SecDematSeriesEntry) list.get(0);
			secEntry.setOpStat(UnknownShareConstants.OP_STAT_P);
			secEntry.setCancelMsgIdOid(msgOid);
			session.update(secEntry);
			session.flush();

		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

}