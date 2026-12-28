package tr.com.mkk.ksp.rightusing.tvs;

import java.util.Iterator;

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
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.RightUsing)
public class HK24WS {
	/**
	 * Web servisten gelen XMLleri yönlendirir.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HK24WS_PROCESS_MESSAGE)
	public SP processMesssage(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");
		String purpose = spIn.getAsString("PURPOSE");
		Session session = null;
		Iterator it = null;
		tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue mess = null;

		try {

			session = HibernateUtil.getSession();

			try {
				mess = ((RightIssueDocument) Tools.unmarshal(xmlMessage)).getRightIssue();
			}
			catch (Exception ex) {
				MkkLogger.log(MkkLevel.WARN, null, ex);
				throw new KSPException(ErrorConstants.X001_errorCode, "XML Format Hatası");
			}

			SP orderSP = new SP();
			orderSP.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
			orderSP.put("SENDER", spIn.getAsString("SENDER"));
			orderSP.put("PURPOSE", spIn.getAsString("PURPOSE"));
			orderSP.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
			orderSP.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));
			orderSP.put("TYPE", spIn.getAsString("TYPE"));
			orderSP.put("SENDER_REFERENCE", spIn.getAsString("SENDER_REFERENCE"));
			orderSP.put("SENDER_TYPE", spIn.getAsString("SENDER_TYPE"));
			orderSP.put("ORDER_INDEX", "1");
			orderSP.put("NEW_TX", true);

			if (purpose.equals(RightUsingConstants.PURPOSE_HK24_NEW)) {
				String isinMicOid = RightUsingUtil.getIsinMicOid(mess.getRightIssueBody().getGetRightIssue().getISIN(),
						mess.getRightIssueBody().getGetRightIssue().getMIC());
				if (isinMicOid == null)
					throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu + ISIN kodu, tanimli olmalidir");

				Query<?> query = session.createQuery("select ruInfo.refNo from RightUsingInfo ruInfo, RuInfoWithPrice ruWp " +
						"where ruInfo.objid = ruWp.ruRefOid and ruWp.ruRuchanIsinMicOid=:isinMicOid " +
						"and ruInfo.opStat in ('OL', 'OK')  " +
						"order by ruWp.ruLastDate desc");
				query.setParameter("isinMicOid", isinMicOid);
				it = query.iterate();

				if (!it.hasNext())
					throw new KSPException(ErrorConstants.TM138_errorCode, "Hak Kullandırım Referans numarası sistemde tanımlı olmalıdır");

				orderSP.put("HAK_KULLANDIRIM_REF_NO", it.next().toString());

				if (mess.getRightIssueBody().getGetRightIssue().getExplanation().length() > 100)
					throw new KSPException(ErrorConstants.X006_errorCode, "Açıklama max uzunluktan fazla");

				if (!RightUsingUtil.matchesAmountFormat(mess.getRightIssueBody().getGetRightIssue().getAmount().toString()))
					throw new KSPException(ErrorConstants.X006_errorCode, "Miktar max uzunluktan fazla");

				orderSP.put("MBR_ID", mess.getRightIssueBody().getGetRightIssue().getMbrCode());
				orderSP.put("ACC_NO", mess.getRightIssueBody().getGetRightIssue().getInvsAccNo());
				orderSP.put("SUB_ACC_ID", mess.getRightIssueBody().getGetRightIssue().getInvsSubAccNo());
				orderSP.put("BALANCE", mess.getRightIssueBody().getGetRightIssue().getAmount());
				orderSP.put("ADD_DEF", mess.getRightIssueBody().getGetRightIssue().getSecAddDef());
				orderSP.put("COMMENT", mess.getRightIssueBody().getGetRightIssue().getExplanation());
				orderSP.put("RU_MIC", mess.getRightIssueBody().getGetRightIssue().getMIC());

				if (orderSP.getAsString("SUB_ACC_ID").equals(KSPConstants.REHIN_ALINAN_KIYMETLER)
						|| orderSP.getAsString("SUB_ACC_ID").equals(KSPConstants.REHIN_VERILEN_KIYMETLER)) {
					if (!mess.getRightIssueBody().getGetRightIssue().isSetPLAccNo()
							|| !mess.getRightIssueBody().getGetRightIssue().isSetPLReason()
							|| !mess.getRightIssueBody().getGetRightIssue().isSetPLReceiverAccNo()
							|| !mess.getRightIssueBody().getGetRightIssue().isSetSendInstCode()) {
						throw new KSPException(ErrorConstants.MF29_errorCode, "Eksik Bilgi");
					}

					if (mess.getRightIssueBody().getGetRightIssue().isSetPLRef())
						orderSP.put("PL_CONTRACT_NO", mess.getRightIssueBody().getGetRightIssue().getPLRef());
					else
						orderSP.put("PL_CONTRACT_NO", "");

					orderSP.put("PL_SDR_MEMBER", mess.getRightIssueBody().getGetRightIssue().getSendInstCode());
					orderSP.put("PL_SDR_ACC", mess.getRightIssueBody().getGetRightIssue().getPLAccNo());
					orderSP.put("PL_ALACAKLI_ACC", mess.getRightIssueBody().getGetRightIssue().getPLReceiverAccNo());
					orderSP.put("PL_REASON", mess.getRightIssueBody().getGetRightIssue().getPLReason().toString());
				}

				orderSP.setServiceName(MksServiceEnum.MKK_HK_24_PROCESS_NEW);
				SP spOut = ServiceExecuter.executeInNewTx(orderSP);

				SP approveSP = new SP();

				approveSP.putAll(orderSP);

				SP privilage = new SP();
				privilage.put("USER_CODE", spIn.getAsString("SENDER"));
				privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
				privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_HK24_APPROVE);
				privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
				RightUsingUtil.askForPrivilage(privilage);

				approveSP.put("NEW_TX", true);
				approveSP.put("AUTO_APPROVE", true);
				approveSP.put("REF_NO", spOut.getAsString("REF_NO"));
				approveSP.put("ORDER_INDEX", spOut.getAsString("ORDER_INDEX"));
				approveSP.setServiceName(MksServiceEnum.MKK_HK_HK24_PROCESS_APPROVE_ALL);

				ServiceExecuter.executeInNewTx(approveSP);

			}
			else if (purpose.equals(RightUsingConstants.PURPOSE_HK24_APPROVE)) {

				orderSP.put("REF_NO", mess.getRightIssueBody().getProcessGetRightIssue().getGetRightIssueRefNo());
				orderSP.put("ORDER_INDEX", 1);
				orderSP.setServiceName(MksServiceEnum.MKK_HK_HK24_PROCESS_APPROVE_ALL);
				ServiceExecuter.executeInNewTx(orderSP);

			}
			else if (purpose.equals(RightUsingConstants.PURPOSE_HK24_CANCEL)) {

				orderSP.put("REF_NO", mess.getRightIssueBody().getProcessGetRightIssue().getGetRightIssueRefNo());
				orderSP.setServiceName(MksServiceEnum.MKK_HK_24_PROCESS_CANCEL);
				ServiceExecuter.executeInNewTx(orderSP);

			}
			else if (purpose.equals(RightUsingConstants.PURPOSE_HK24_UPDATE)) {

				if (mess.getRightIssueBody().getGetRightIssue().getExplanation().length() > 100)
					throw new KSPException(ErrorConstants.X006_errorCode, "Açıklama max uzunluktan fazla");

				if (!RightUsingUtil.matchesAmountFormat(mess.getRightIssueBody().getGetRightIssue().getAmount().toString()))
					throw new KSPException(ErrorConstants.X006_errorCode, "Miktar max uzunluktan fazla");

				if (!mess.getRightIssueBody().getGetRightIssue().isSetGetRightIssueRefNo())
					throw new KSPException(ErrorConstants.TM144_errorCode,
							"Bedelli Karşılıklarını Yatıran Yatırımcı Referans numarası tanımlı olmalıdır");

				String isinMicOid = RightUsingUtil.getIsinMicOid(mess.getRightIssueBody().getGetRightIssue().getISIN(),
						mess.getRightIssueBody().getGetRightIssue().getMIC());

				if (isinMicOid == null)
					throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu + ISIN kodu, tanimli olmalidir");

				Query<?> query = session.createQuery(
						"select ruInfo.refNo from RightUsingInfo ruInfo, RuInfoWithPrice ruWp where ruInfo.objid = ruWp.ruRefOid and ruWp.ruRuchanIsinMicOid=:isinMicOid");
				query.setParameter("isinMicOid", isinMicOid);
				it = query.iterate();

				if (!it.hasNext())
					throw new KSPException(ErrorConstants.TM138_errorCode, "Hak Kullandırım Referans numarası sistemde tanımlı olmalıdır");

				orderSP.put("HAK_KULLANDIRIM_REF_NO", it.next().toString());
				orderSP.put("REF_NO", mess.getRightIssueBody().getGetRightIssue().getGetRightIssueRefNo());
				orderSP.put("MBR_ID", mess.getRightIssueBody().getGetRightIssue().getMbrCode());
				orderSP.put("ACC_NO", mess.getRightIssueBody().getGetRightIssue().getInvsAccNo());
				orderSP.put("SUB_ACC_ID", mess.getRightIssueBody().getGetRightIssue().getInvsSubAccNo());
				orderSP.put("BALANCE", mess.getRightIssueBody().getGetRightIssue().getAmount());
				orderSP.put("ADD_DEF", mess.getRightIssueBody().getGetRightIssue().getSecAddDef());
				orderSP.put("COMMENT", mess.getRightIssueBody().getGetRightIssue().getExplanation());
				orderSP.put("RU_MIC", mess.getRightIssueBody().getGetRightIssue().getMIC());

				if (orderSP.getAsString("SUB_ACC_ID").equals(KSPConstants.REHIN_ALINAN_KIYMETLER)
						|| orderSP.getAsString("SUB_ACC_ID").equals(KSPConstants.REHIN_VERILEN_KIYMETLER)) {
					if (!mess.getRightIssueBody().getGetRightIssue().isSetPLAccNo()
							|| !mess.getRightIssueBody().getGetRightIssue().isSetPLReason()
							|| !mess.getRightIssueBody().getGetRightIssue().isSetPLReceiverAccNo()
							|| !mess.getRightIssueBody().getGetRightIssue().isSetSendInstCode()) {
						throw new KSPException(ErrorConstants.MF29_errorCode, "Eksik Bilgi");
					}

					if (mess.getRightIssueBody().getGetRightIssue().isSetPLRef())
						orderSP.put("PL_CONTRACT_NO", mess.getRightIssueBody().getGetRightIssue().getPLRef());
					else
						orderSP.put("PL_CONTRACT_NO", "");

					orderSP.put("PL_SDR_MEMBER", mess.getRightIssueBody().getGetRightIssue().getSendInstCode());
					orderSP.put("PL_SDR_ACC", mess.getRightIssueBody().getGetRightIssue().getPLAccNo());
					orderSP.put("PL_ALACAKLI_ACC", mess.getRightIssueBody().getGetRightIssue().getPLReceiverAccNo());
					orderSP.put("PL_REASON", mess.getRightIssueBody().getGetRightIssue().getPLReason().toString());
				}

				orderSP.setServiceName(MksServiceEnum.MKK_HK_24_PROCESS_UPDATE);
				ServiceExecuter.executeInNewTx(orderSP);
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}
}