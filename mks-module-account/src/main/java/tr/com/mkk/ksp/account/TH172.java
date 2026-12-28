package tr.com.mkk.ksp.account;

import static tr.com.mkk.ksp.account.internal.AccountConstants.GENERAL_PARAM_TH172_ACC_OPENING_DATE;
import static tr.com.mkk.ksp.account.internal.AccountConstants.TH172_ACC_OPENING_DATE_NO;
import static tr.com.mkk.ksp.account.internal.AccountConstants.TH172_ACC_OPENING_DATE_YES;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.GrossSettlementInvestors;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Account)
public class TH172 implements KSPConstants {

	/**
	 * Servis adi: ACCOUNT_PREPARE_ACC_INF_FOR_BISTECH Nasdaq için hesap bilgilerini hazırlar
	 * 
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_PREPARE_ACC_INF_FOR_BISTECH)
	public SP prepareAccInfForBistech(SP spIn) throws KSPException {

		Session session = null;
		HashMap<String, Object> invHashMap = new HashMap<String, Object>();
		Iterator<?> aiIterator = null;
		StringBuilder strBufCsv = new StringBuilder();
		GrossSettlementInvestors nan = null;

		try {

			session = HibernateUtil.getSession();

			Query qry = session.createQuery("select gsi from GrossSettlementInvestors gsi where gsi.opStat=:opStat");
			qry.setParameter("opStat", ACTIVE);
			List<GrossSettlementInvestors> nanList = qry.list();

			for (Iterator<GrossSettlementInvestors> iterator = nanList.iterator(); iterator.hasNext();) {
				nan = iterator.next();
				if (MKKDateTimeUtil.isLessThanOrEqualToDate(new MKKDateTime(nan.getEndDate()), new MKKDateTime(true))) {
					nan.setOpStat(PASSIVE);
					session.update(nan);
					continue;
				}
				invHashMap.put(nan.getInvestor().getObjid(), nan);
			}
			session.flush();
			
			boolean isAccOpeningDate = StringUtils.equals(CacheUtil.getGeneralParamValue(GENERAL_PARAM_TH172_ACC_OPENING_DATE, TH172_ACC_OPENING_DATE_NO), TH172_ACC_OPENING_DATE_YES);

			strBufCsv.append("DATE_OF_FILE;MEMBER_CODE;MEMBER_TITLE;ACCOUNT_NO;INVESTOR_REGISTRY_NO;INVESTOR_NAME;INVESTOR_SURNAME;INVESTOR_TITLE;GROSS_SETTLEMENT_START_DATE;GROSS_SETTLEMENT_END_DATE");
			if (isAccOpeningDate) {
				strBufCsv.append(";ACC_OPENING_DATE");
			}
			strBufCsv.append(CSV_LINE_SEPARATOR);

			if (!invHashMap.keySet().isEmpty()) {

				Query aiQuery = session.createQuery("select ai from AccountIdentity ai where ai.investor.objid in (:investorsList)");
				aiQuery.setParameterList("investorsList", invHashMap.keySet().toArray());
				aiIterator = aiQuery.iterate();

				for (Iterator<?> iter = aiIterator; iter.hasNext();) {

					AccountIdentity accIdentity = (AccountIdentity) iter.next();

					strBufCsv.append(new MKKDateTime(true).toDateString("/") + CSV_DELIMITER_SEMICOLON);
					strBufCsv.append(accIdentity.getMember().getMbrId() + CSV_DELIMITER_SEMICOLON);
					strBufCsv.append(accIdentity.getMember().getTitle() + CSV_DELIMITER_SEMICOLON);
					strBufCsv.append(accIdentity.getAccount().getAccsInMbrs().getMbrAccNo() + CSV_DELIMITER_SEMICOLON);
					strBufCsv.append(accIdentity.getInvestor().getRegistryNo() + CSV_DELIMITER_SEMICOLON);
					strBufCsv.append((accIdentity.getInvestor().getFirstName() != null ? accIdentity.getInvestor().getFirstName() : "")
							+ CSV_DELIMITER_SEMICOLON);
					strBufCsv.append((accIdentity.getInvestor().getLastName() != null ? accIdentity.getInvestor().getLastName() : "")
							+ CSV_DELIMITER_SEMICOLON);
					strBufCsv.append(
							(accIdentity.getInvestor().getTitle() != null ? accIdentity.getInvestor().getTitle() : "") + CSV_DELIMITER_SEMICOLON);
					nan = (GrossSettlementInvestors) invHashMap.get(accIdentity.getInvestor().getObjid());
					strBufCsv.append((nan.getStartDate() != null ? new MKKDateTime(nan.getStartDate()).toDateString("/") : "")
							+ CSV_DELIMITER_SEMICOLON);
					strBufCsv.append(nan.getEndDate() != null ? new MKKDateTime(nan.getEndDate()).toDateString("/") : "");
					
					if (isAccOpeningDate) {
						strBufCsv.append(CSV_DELIMITER_SEMICOLON);
						strBufCsv.append(accIdentity.getMatchDate() != null ? new MKKDateTime(accIdentity.getMatchDate()).toDateString("/") : "");
					}
					
					strBufCsv.append(CSV_LINE_SEPARATOR);
				}
			}

			int msgCounter = 0;
			Message message = session.get(Message.class, spIn.getAsString("MESSAGE_OID"));
			if(message != null) {
				Query<?> query = session.createQuery("select m.messageId from Message m where objid!=:objid and m.receivedDate=to_date(:receivedDate,'YYYYMMDD') and m.msgFunctionOid=:msgFunctionOid ");
				query.setParameter("objid", message.getObjid());
				query.setParameter("receivedDate", message.getReceivedDate());
				query.setParameter("msgFunctionOid", message.getMsgFunctionOid());
				msgCounter = query.list().size();
			}
			msgCounter++;
			String fileName = "GROSS_SETTLEMENT_ACCOUNT_" + MKKDateTimeUtil.formatAsMKKDate() + "_V" + msgCounter + ".csv";

			FileUtil.writeTextToFile(fileName, strBufCsv.toString(), null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_TAKASBANK_SITE_TH172_PATH, fileName);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}