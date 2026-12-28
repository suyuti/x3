package tr.com.mkk.ksp.generalassembly.presentation.aurora;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.generalassembly.internal.GKConstants;
import tr.com.mkk.ksp.generalassembly.internal.GKUtil;
import tr.com.mkk.ksp.generalassembly.orm.GkInfo;

/**
 * @ex-author osenkal
 * @author vdogan
 *
 */
public class GK10AU extends AuroraScreenUI {
	/**
	 * 
	 * AURORA Servis: MKK_GK10_SAVE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GK10_SAVE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GK10_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();

		try {
			String issuerMbrID = inBag.get("ISSUER_MBR_ID").toString();

			String[] memberList = CacheUtil.getGeneralParamValue("GK10_MEMBER_LIST", "").split(",");
			boolean memberExists = false;
			for (int i = 0; i < memberList.length; i++) {
				if (issuerMbrID.equals(memberList[i].trim())) {
					memberExists = true;
					break;
				}
			}

			if (!memberExists)
				throw new KSPException(ErrorConstants.GK043_errorCode, "Bu ekran işlem yapmanıza kapalıdır.");

			String purpose = "";
			// Basilan butona gore PURPOSE key'i set edilir.
			if (Integer.parseInt(inBag.get("PURPOSE").toString()) == 1)
				purpose = GKConstants.PURPOSE_INSERT_GK_INFO;
			else if (Integer.parseInt(inBag.get("PURPOSE").toString()) == 2)
				purpose = GKConstants.PURPOSE_APPROVE_GK_INFO;
			else if (Integer.parseInt(inBag.get("PURPOSE").toString()) == 4)
				purpose = GKConstants.PURPOSE_CANCEL_GK_INFO;
			else if (Integer.parseInt(inBag.get("PURPOSE").toString()) == 5)
				purpose = GKConstants.PURPOSE_UPDATE_GK_INFO;

			spIn.put("VERSION", KSPConstants.VERSION);

			SP spMessOut = createMessage(inBag, KSPConstants.GENEL_KURUL, purpose);
			spIn.putAll(spMessOut);
			spIn.put("ORDER_INDEX", "1");

			// -------------------------------------------------------------------------------------------------------------
			// Giriş yapan kullanıcının ekranda seçilen ihraççı üyede yetkisi
			// varsa işlen yapılmasına izin verilecek
			// -------------------------------------------------------------------------------------------------------------
			askForPrivilage(inBag, KSPConstants.GENEL_KURUL, spIn.getAsString("PURPOSE"), issuerMbrID, CSSession.getSession().getSessionParameter("CORE_USERNAME").toString(),
					true);

			spIn.put("REFNO", inBag.get("REFNO").toString());

			if (Integer.parseInt(inBag.get("PURPOSE").toString()) == 1) {
				spIn.put("ISIN", inBag.get("ISIN").toString());
				spIn.put("MIC", KSPConstants.MICS_XIST);
				spIn.put("ISSUER_MBR_ID", issuerMbrID);
				spIn.put("GEN_ASSL_PLACE", inBag.get("GEN_ASSL_PLACE").toString());
				spIn.put("GEN_ASSL_DEFINITION", inBag.get("GEN_ASSL_DEFINITION").toString());
				spIn.put("GEN_ASSL_START_DATE", inBag.get("GEN_ASSL_START_DATE").toString());
				spIn.put("GEN_ASSL_START_TIME", inBag.get("GEN_ASSL_START_TIME").toString());
				spIn.put("GEN_ASSL_TYPE", inBag.get("GEN_ASSL_TYPE").toString());
				spIn.setServiceName(MksServiceEnum.GK_INSERT_GK_INFO);
			}
			else if (Integer.parseInt(inBag.get("PURPOSE").toString()) == 2) {
				spIn.put("ISIN", inBag.get("ISIN").toString());
				spIn.put("ISSUER_MBR_ID", issuerMbrID);
				spIn.put("ISSUER_MBR_TITLE", inBag.get("ISSUER_MBR_TITLE").toString());
				spIn.put("MIC", KSPConstants.MICS_XIST);
				spIn.put("GEN_ASSL_PLACE", inBag.get("GEN_ASSL_PLACE").toString());
				spIn.put("GEN_ASSL_DEFINITION", inBag.get("GEN_ASSL_DEFINITION").toString());
				spIn.put("GEN_ASSL_START_DATE", inBag.get("GEN_ASSL_START_DATE").toString());
				spIn.put("GEN_ASSL_START_TIME", inBag.get("GEN_ASSL_START_TIME").toString());
				spIn.put("GEN_ASSL_TYPE", inBag.get("GEN_ASSL_TYPE").toString());
				spIn.put("USER_CODE", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
				spIn.setServiceName(MksServiceEnum.GK_APPROVE_GK_INFO);
			}
			else if (Integer.parseInt(inBag.get("PURPOSE").toString()) == 4) {
				spIn.put("ISIN", inBag.get("ISIN").toString());
				spIn.put("ISIN_DEF", inBag.get("ISIN_DESC").toString());
				spIn.put("ISSUER_MBR_ID", issuerMbrID);
				spIn.put("ISSUER_MBR_TITLE", inBag.get("ISSUER_MBR_TITLE").toString());
				spIn.put("MIC", KSPConstants.MICS_XIST);
				spIn.put("GEN_ASSL_PLACE", inBag.get("GEN_ASSL_PLACE").toString());
				spIn.put("GEN_ASSL_DEFINITION", inBag.get("GEN_ASSL_DEFINITION").toString());
				spIn.put("GEN_ASSL_START_DATE", inBag.get("GEN_ASSL_START_DATE").toString());
				spIn.put("GEN_ASSL_START_TIME", inBag.get("GEN_ASSL_START_TIME").toString());
				spIn.put("GEN_ASSL_TYPE", inBag.get("GEN_ASSL_TYPE").toString());
				spIn.put("USER_CODE", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
				spIn.setServiceName(MksServiceEnum.GK_CANCEL_GK_INFO);
			}
			else if (Integer.parseInt(inBag.get("PURPOSE").toString()) == 5) {
				spIn.put("ISIN", inBag.get("ISIN").toString());
				spIn.put("ISSUER_MBR_ID", issuerMbrID);
				spIn.put("ISSUER_MBR_TITLE", inBag.get("ISSUER_MBR_TITLE").toString());
				spIn.put("MIC", KSPConstants.MICS_XIST);
				spIn.put("GEN_ASSL_PLACE", inBag.get("GEN_ASSL_PLACE").toString());
				spIn.put("GEN_ASSL_DEFINITION", inBag.get("GEN_ASSL_DEFINITION").toString());
				spIn.put("GEN_ASSL_START_DATE", inBag.get("GEN_ASSL_START_DATE").toString());
				spIn.put("GEN_ASSL_START_TIME", inBag.get("GEN_ASSL_START_TIME").toString());
				spIn.put("GEN_ASSL_TYPE", inBag.get("GEN_ASSL_TYPE").toString());
				spIn.put("USER_CODE", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
				spIn.setServiceName(MksServiceEnum.GK_UPDATE_GK_INFO);
			}

			ServiceExecuter.execute(spIn);

			createSuccessScreenMessage(outBag, spMessOut.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * Genel Kurul referans no'suna ait bilgileri döndürür. AURORA Servis: MKK_GK10_GET_DATE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GK10_GET_DATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GK10_GET_DATE)
 public static CSBag getBlokajTarihByRefNo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		Iterator iter = null;
		try {
			session = HibernateUtil.getSession();

			String gkRefNum = inBag.get("REF_NO").toString();

			Query<?> query = session.createQuery("select gkInfo from GkInfo gkInfo where gkInfo.gkRefNum = :gkRefNum");

			query.setParameter("gkRefNum", new BigDecimal(gkRefNum));

			iter = query.iterate();

			if (iter.hasNext()) {
				GkInfo gkInfo = (GkInfo) iter.next();

				SP spMember = GKUtil.getMember("", gkInfo.getIssuerMbrOid());

				outBag.put("ISSUER_MBR_ID", spMember.getAsString("MBR_ID"));
				outBag.put("ISSUER_MBR_NAME", spMember.getAsString("MBR_TITLE"));
				outBag.put("ISIN_CODE", GKUtil.getIsin("", gkInfo.getIsinOid()).getAsString("ISIN"));
				outBag.put("ISIN_DESC", GKUtil.getDefinedIsinByOid(gkInfo.getIsinOid()).getIsinDesc());
				outBag.put("PLACE", gkInfo.getPlace());
				outBag.put("DEFINITION", gkInfo.getGkDef());
				outBag.put("START_DATE", gkInfo.getStartDate());
				outBag.put("START_TIME", gkInfo.getStartTime());
				outBag.put("OP_STAT", gkInfo.getStatus());
				outBag.put("GK_TYPE", gkInfo.getGkType());
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_GK10_GET_SETTLEMENT_DATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GK10_GET_SETTLEMENT_DATE)
 public static CSBag getSettlementDate(CSBag spin) throws CSException {
		Session session = null;
		CSBag spout = new CSBag();

		Iterator iterator = null;
		try {
			SP spXmarket = new SP();
			spXmarket.put("XMARKET_CODE", GKConstants.NP);
			spXmarket.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_XMARKET);
			SP spXmarketOut = ServiceExecuter.execute(spXmarket);
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select calendar.settlementDate from SettlementCalender calendar, Mic mic "
							+ " where mic.mic =:mic "
							+ " and calendar.micOid = mic.objid "
							+ "   and calendar.marketOid =:marketOid "
							+ "   and calendar.exchTranDate < TO_DATE( :borsaIslemTarih , 'YYYYMMDD') order by calendar.exchTranDate desc");
			query.setParameter("mic", KSPConstants.MICS_XIST);
			query.setParameter("marketOid", spXmarketOut.getAsString("XMARKET_OID"));
			query.setParameter("borsaIslemTarih", spin.get("EXCH_TRAN_DATE").toString());
			iterator = query.iterate();

			int count = 0;
			String settDate = "";

			while (iterator.hasNext() && count <= 2) {
				settDate = (String) iterator.next();
				count++;
			}

			if (!"".equals(settDate))
				spout.put("SETTLEMENT_DATE", settDate);

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return spout;
	}

}
