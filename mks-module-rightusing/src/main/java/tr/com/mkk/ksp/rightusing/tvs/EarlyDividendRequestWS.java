package tr.com.mkk.ksp.rightusing.tvs;

import java.util.Date;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument;

/**
 * Web servisten gelen Bedelli Karşılıklarını yatıran Üye/Yatırımcı XMLlerini uygun fonksiyonlara yönlendirir.
 * 
 * @author fyesiltas
 */
@Component(name = MksComponent.RightUsing)
public class EarlyDividendRequestWS {

	/**
	 * Web servisten gelen XMLleri yönlendirir.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EARLY_DIVIDENT_REQUEST_PROCESS_MESSAGE)
	public SP processMesssage(SP spIn) throws KSPException {

		String xmlMessage = spIn.getAsString("XML");
		tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue mess = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			mess = ((RightIssueDocument) Tools.unmarshal(xmlMessage)).getRightIssue();

			Date today = new MKKDateTime(true).getTime();

			String opType = mess.getRightIssueBody().getEarlyDividendRequest().getOpType().toString();

			if (opType.equals("I")) {
				SP orderSP = spIn;
				orderSP.put("FROM_TEST_MESSAGE", "1");// HK62 de servisin
														// buradan çağrıldığını
														// belirtmek için
														// kullanıldı
				orderSP.put("UYE", mess.getRightIssueBody().getEarlyDividendRequest().getMbrCode());
				orderSP.put("HESAP", mess.getRightIssueBody().getEarlyDividendRequest().getInvsAccNo());
				orderSP.put("ALT_HESAP", mess.getRightIssueBody().getEarlyDividendRequest().getInvsSubAccNo());
				orderSP.put("EK_TANIM", mess.getRightIssueBody().getEarlyDividendRequest().getSecAddDef());
				orderSP.put("TALEP_ADEDI", mess.getRightIssueBody().getEarlyDividendRequest().getAmount());
				orderSP.put("CANCEL_AMOUNT", mess.getRightIssueBody().getEarlyDividendRequest().getAmount());
				orderSP.put("ORDER_INDEX", "0");

				// isin mic oid elde edilir.
				String isin = mess.getRightIssueBody().getEarlyDividendRequest().getISIN();
				String mic = mess.getRightIssueBody().getEarlyDividendRequest().getMIC();
				String isinMicOid = RightUsingUtil.getIsinMicOid(isin, mic);
				orderSP.put("ISIN_MIC_OID", isinMicOid);
				orderSP.put("ISIN", isin);

				// ref_no elde edilir.
				StringBuilder queryStr = new StringBuilder();
				queryStr.append("Select rui.refNo ");
				queryStr.append("From RightUsingInfo rui,RuInfoDivident rid, ");
				queryStr.append("IsinsMic im ");
				queryStr.append("Where rui.objid=rid.ruRefOid ");
				queryStr.append("and im.objid=rui.isinMicOid ");
				queryStr.append("and rui.opStat='ON' ");
				queryStr.append("and rui.capIncDate > :today ");
				queryStr.append("and im.isin.isin=:isin ");
				queryStr.append("and im.mic.mic=:mic ");
				Query<?> query = session.createQuery(queryStr.toString());
				query.setParameter("isin", mess.getRightIssueBody().getEarlyDividendRequest().getISIN());
				query.setParameter("mic", mess.getRightIssueBody().getEarlyDividendRequest().getMIC());
				query.setParameter("today", today);

				List resultList = query.list();

				if (resultList.size() == 0) {
					throw new KSPException(
							ErrorConstants.HK99_errorCode,
							"Mesajda yer alan ISIN koduna ait erken temettü talep edilebilecek temettü işlemi bulunamadı.");
				}
				else
					orderSP.put("REF_NO", resultList.get(0).toString());

				orderSP.setServiceName(MksServiceEnum.HK62_ADD_DIV_PAYMENT);
				SP spApprove = ServiceExecuter.execute(orderSP);
				spApprove.setServiceName(MksServiceEnum.HK62ONAY_ADD_DIV_PAYMENT);
				ServiceExecuter.execute(spApprove);

				RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, "", spIn.getAsString("MESSAGE_OID"),
						spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_EARLY_DIVIDEND_REQUEST, KSPConstants.HAK_KULLANIM, "", false);

			}
			else if (opType.equals("O")) {
				SP orderSP = spIn;
				orderSP.put("FROM_TEST_MESSAGE", "1"); // HK63 te servisin
														// buradan çağrıldığını
														// belirtmek için
														// kullanıldı
				orderSP.put("UYE", mess.getRightIssueBody().getEarlyDividendRequest().getMbrCode());
				orderSP.put("HESAP", mess.getRightIssueBody().getEarlyDividendRequest().getInvsAccNo());
				orderSP.put("ALT_HESAP", mess.getRightIssueBody().getEarlyDividendRequest().getInvsSubAccNo());
				orderSP.put("EK_TANIM", mess.getRightIssueBody().getEarlyDividendRequest().getSecAddDef());
				orderSP.put("CANCEL_AMOUNT", mess.getRightIssueBody().getEarlyDividendRequest().getAmount());
				orderSP.put("TALEP_ADEDI", mess.getRightIssueBody().getEarlyDividendRequest().getAmount());
				orderSP.put("ORDER_INDEX", "0");

				// isin mic oid elde edilir.
				String isin = mess.getRightIssueBody().getEarlyDividendRequest().getISIN();
				String mic = mess.getRightIssueBody().getEarlyDividendRequest().getMIC();
				String isinMicOid = RightUsingUtil.getIsinMicOid(isin, mic);
				orderSP.put("ISIN_MIC_OID", isinMicOid);
				orderSP.put("ISIN", isin);

				// ref_no elde edilir.
				StringBuilder queryStr = new StringBuilder();
				queryStr.append("Select rui.refNo ");
				queryStr.append("From RightUsingInfo rui,RuInfoDivident rid, ");
				queryStr.append("IsinsMic im ");
				queryStr.append("Where rui.objid=rid.ruRefOid ");
				queryStr.append("and im.objid=rui.isinMicOid ");
				queryStr.append("and rui.opStat='ON' ");
				queryStr.append("and rui.capIncDate > :today ");
				queryStr.append("and im.isin.isin=:isin ");
				queryStr.append("and im.mic.mic=:mic ");
				Query<?> query = session.createQuery(queryStr.toString());
				query.setParameter("isin", mess.getRightIssueBody().getEarlyDividendRequest().getISIN());
				query.setParameter("mic", mess.getRightIssueBody().getEarlyDividendRequest().getMIC());
				query.setParameter("today", today);

				List resultList = query.list();

				if (resultList.size() == 0) {
					throw new KSPException(
							ErrorConstants.HK99_errorCode,
							"Mesajda yer alan ISIN koduna ait erken temettü talep edilebilecek temettü işlemi bulunamadı.");
				}
				else
					orderSP.put("REF_NO", resultList.get(0).toString());

				orderSP.setServiceName(MksServiceEnum.SERVICE_HK63_IPTAL_GIRIS);
				SP spApprove = ServiceExecuter.execute(orderSP);
				spApprove.setServiceName(MksServiceEnum.SERVICE_HK63_IPTAL_ONAY);
				ServiceExecuter.execute(spApprove);

				RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, "", spIn.getAsString("MESSAGE_OID"),
						spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_EARLY_DIVIDEND_REQUEST, KSPConstants.HAK_KULLANIM, "", false);
			}
			return new SP();
		}
		catch (Exception e) {
			RightUsingUtil.makeNotification(spIn, new KSPException(e).getCode(), "", spIn.getAsString("MESSAGE_OID"), spIn.getAsString("SENDER_MEMBER"),
					RightUsingConstants.PURPOSE_EARLY_DIVIDEND_REQUEST, KSPConstants.HAK_KULLANIM, "", true);
			throw new KSPException(ErrorConstants.X001_errorCode, "XML Format Hatası");
		}
		finally {

		}
	}
}