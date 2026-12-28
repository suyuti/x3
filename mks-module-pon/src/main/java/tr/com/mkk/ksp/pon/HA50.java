package tr.com.mkk.ksp.pon;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_HEADER_ROWS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_AUTO_APPROVAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVED_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MESSAGE_ID;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.csv.PreCsvValidator;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PublicOfferTransferFile;

@Component(name = MksComponent.Pon)
public class HA50 extends PreCsvValidator {

	@MksService(serviceName = MksServiceEnum.HA50_SAVE_PUBLIC_OFFER_TRANSFER_FILE_CSV)
	public SP process(SP spIn) throws KSPException {

		SP spOut = new SP();
		String messageIdOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
		String fileName     = spIn.getAsString(PARAM_KEY_FILE_NAME);

		try {
			String userCode     = spIn.getAsString(PARAM_KEY_SENDER);
			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);

			SP saveServiceSp = new SP();
			saveServiceSp.putAll(spIn);
			saveServiceSp.setServiceName(MksServiceEnum.SAVE_PUBLIC_OFFER_TRANSFER_FILE);
			SP publicOfferTransferFile = ServiceExecuter.executeInNewTx(saveServiceSp);
							
			if (!PonUtil.askForPrivilage(userCode, senderMember,KSPConstants.HA52_PUBOFF_TRANS_FILE_BATCH_CSV).isEmpty()) {
				SP approveServiceSP = new SP();
				
				approveServiceSP.setServiceName(MksServiceEnum.PON_HA52_APROVE);
				approveServiceSP.put(PARAM_KEY_OBJID, publicOfferTransferFile.getAsString(PARAM_KEY_OBJID) );
				approveServiceSP.put(PARAM_KEY_MESSAGE_OID, spIn.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
				approveServiceSP.put(PARAM_KEY_SENDER_TYPE, spIn.getAsString(PARAM_KEY_SENDER_TYPE));
				approveServiceSP.put(PARAM_KEY_FILE_NAME, spIn.getAsString(PARAM_KEY_FILE_NAME));
				approveServiceSP.put(PARAM_KEY_SENDER_MEMBER, senderMember);
				approveServiceSP.putObject(PARAM_KEY_IS_AUTO_APPROVAL, true);
				ServiceExecuter.executeInNewTx(approveServiceSP);	
			}
			
			MessageDetailUtil.createMessageDetail(messageIdOid, "1", fileName, ErrorConstants._0000_errorCode, false);
			PonUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", false);

		}
		catch (Exception e) {	
			MessageDetailUtil.createMessageDetailWithNewTrx(messageIdOid, "1", spIn.getAsStringNotFound(PARAM_KEY_FILE_NAME), e);
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.SAVE_PUBLIC_OFFER_TRANSFER_FILE)
	public SP savePublicOfferTransferFile(SP spIn) throws KSPException {
		SP spOut = new SP();
		String messageIdOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);

		try {
			Session session     = HibernateUtil.getSession();

			String fileName      = spIn.getAsString(PARAM_KEY_FILE_NAME);
			String csvString     = spIn.getAsString(PARAM_KEY_CSV);			
			String headerString  = spIn.getAsString(PARAM_KEY_CSV_HEADER_ROWS);
			
			String[][] csvHeader = CsvReader.parseAsMatrix(headerString);
			String date          = csvHeader[0][0];
			String memberId      = csvHeader[0][1];
			String senderAccNo   = csvHeader[0][2];
			String mic           = csvHeader[0][3];
			String isin          = csvHeader[0][4];
			String addDefCode    = csvHeader[0][5];
			
			int packageSize        = CsvUtil.getCsvRowCount(csvString);
			BigDecimal totalAmount = calculateTotalAmount(csvString);

			PublicOfferTransferFile publicOfferTransferFile = new PublicOfferTransferFile();
			publicOfferTransferFile.setFileName(fileName);
			publicOfferTransferFile.setProcessDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
			publicOfferTransferFile.setMbrIdOid(new MemberModel().findByMbrId(memberId).getObjid());
			publicOfferTransferFile.setSdrAccIdOid(PonUtil.getAccount(memberId, senderAccNo).getAsString(PARAM_KEY_ACC_OID));
			publicOfferTransferFile.setIsinMicOid(PonUtil.getIsinMicByIsinAndMic(isin, mic).getAsString(PARAM_KEY_ISIN_MIC_OID));
			publicOfferTransferFile.setAddDefCodeOid(PonUtil.getAddDefSP(addDefCode, "").getAsString(PARAM_KEY_ADD_DEF_OID));
			publicOfferTransferFile.setFileContent(HibernateUtil.stringToClob(headerString + "\n" + csvString));
			publicOfferTransferFile.setOpStat(KSPConstants.OP_STAT_GIRIS);
			publicOfferTransferFile.setEntMsgIdOid(messageIdOid);
			publicOfferTransferFile.setTotalAmount(totalAmount);
			publicOfferTransferFile.setPackageSize(packageSize);
			publicOfferTransferFile.setValorDate(MKKDateTimeUtil.parseMKKDateFormattedString(date));

			session.save(publicOfferTransferFile);
			session.flush();
			
			spOut.put(PARAM_KEY_OBJID, publicOfferTransferFile.getObjid());
			spOut.put(PARAM_KEY_MEMBER_CODE, memberId);
			
		}
		catch (Exception e) {	
			ExceptionHandler.throwException(e);
		}
		return spOut;
			
	}
	
	@Override
	public void validateCSV(SP csvSP) throws KSPException {

		CsvReader csv = null;
		try {
			String fileName     = csvSP.existsKey(PARAM_KEY_FILE_NAME) ? csvSP.getAsString(PARAM_KEY_FILE_NAME) : "";
			String senderMbrId  = csvSP.getAsString(PARAM_KEY_SENDER_MEMBER);
			String msgDate      = csvSP.getAsString(PARAM_KEY_RECEIVED_DATE);
			String headerString = csvSP.getAsString(PARAM_KEY_CSV_HEADER_ROWS);

			csv = CsvReader.parse(headerString);
			csv.readRecord();
			
			String csvString = csvSP.getAsStringNotFound(PARAM_KEY_CSV);

			if (csv.getColumnCount() != 6)
				throw new KSPException(ErrorConstants.HA84_errorCode, "Başlık satırı parametresi Kurum İşlem Tarihi, Üye, Gönderen Hesap, MIC, ISIN, Ek Tanım bilgilerinden oluşmalıdır. ");
			
			checkHeaderFieldIsEmpty(headerString);
			
			String headerSenderType = csvSP.getAsString(PARAM_KEY_SENDER_TYPE);
			String headerDate       = csv.get(0);
			String headerMbrId      = csv.get(1);
			String senderAccNo      = csv.get(2);
			String headerMic        = csv.get(3);
			String headerIsin       = csv.get(4);
			String addDeffCode      = csv.get(5);
			
			if (!StringUtils.equals(senderMbrId, headerMbrId))
				throw new KSPException(ErrorConstants.YF81_errorCode, "Mesajı ileten üye kodu ile dosya içeriğinde yer alan üye kodu aynı olmalıdır");
			
			PonUtil.validateISIN(headerIsin, headerMic, headerSenderType, KSPConstants.ILK_HALKA_ARZ, KSPConstants.HA50_SAVE_PUBLIC_OFFER_TRANSFER_FILE_CSV);
			
			PonUtil.call_ACCOUNT_VALIDATE_MEMBER(senderMbrId, headerSenderType, KSPConstants.ILK_HALKA_ARZ, KSPConstants.HA50_SAVE_PUBLIC_OFFER_TRANSFER_FILE_CSV, PonConstants.SENDER_FLAG, headerMic);
			
			PonUtil.validateAccount(headerSenderType, KSPConstants.ILK_HALKA_ARZ, KSPConstants.HA50_SAVE_PUBLIC_OFFER_TRANSFER_FILE_CSV, senderMbrId, senderAccNo, KSPConstants.SENDER);
			
			if (!PonUtil.getAccount(headerMbrId, senderAccNo).getAsString(PARAM_KEY_ACC_CLASS).equals(PonConstants.PON_ACCOUNT_CLASS))
				throw new KSPException(ErrorConstants.HA80_errorCode, "Gönderen Hesabın hesap sınıfı Halka Arz olmalıdır.");
			
			if (!PonConstants.ADD_DEF_CODE_A.equals(addDeffCode))
				throw new KSPException(ErrorConstants.H090_errorCode, "Ek tanım sahası 'A' olmalıdır.");
			
			PonUtil.validateAddDefCode(PonConstants.SENDER_FLAG, senderMbrId, addDeffCode, headerSenderType, KSPConstants.ILK_HALKA_ARZ, KSPConstants.HA50_SAVE_PUBLIC_OFFER_TRANSFER_FILE_CSV);

			validateFileName(fileName, msgDate, headerDate, headerMbrId, headerIsin);
			
			checkReceiveAccountNoRepeated(csvString);

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

			if (csv != null) {
				csv.close();
			}
		}

	}

	private BigDecimal calculateTotalAmount(String csvString) throws KSPException {

		CsvReader csv = null;
		BigDecimal totalAmount = new BigDecimal(0);

		try {
			csv = CsvReader.parse(csvString);
			while (csv.readRecord()) {
				totalAmount = totalAmount.add(new BigDecimal(csv.get(2).trim()));
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {
			if (csv != null) 
				csv.close();	
		}
		return totalAmount;
	}
	
	private void checkHeaderFieldIsEmpty(String headerString) throws KSPException {
		CsvReader csv = null;
		List<String> emtyFieldList = Arrays.asList("Tarih", "Üye", "Gönderen Hesap", "MIC", "ISIN", "Ek Tanım");
		try {
			csv = CsvReader.parse(headerString);
			csv.readRecord();

			for (int i = 0; i < csv.getColumnCount(); i++) {
				if (csv.get(i).isEmpty())
					throw new KSPException(ErrorConstants.HA92_errorCode, "Başlık satırında {0} alanı boş olmamalıdır", new String[] { emtyFieldList.get(i) });
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {
			if (csv != null)
				csv.close();
		}
	}
	
	private void checkReceiveAccountNoRepeated(String csvString) throws KSPException {

		CsvReader csv = null;
		try {
			csv = CsvReader.parse(csvString);
			Set<String> receiveAccountNoSet = new HashSet<>();
			while (csv.readRecord()) {
				if (receiveAccountNoSet.contains(csv.get(1))) 
					throw new KSPException(ErrorConstants.HA78_errorCode, "Aynı alan hesap no ile aynı dosya içerisinde ikinci bir emir olamaz.", new String[] {csv.get(0)});				
				receiveAccountNoSet.add(csv.get(1));
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {
			if (csv != null) 
				csv.close();
		}
	}

	@SuppressWarnings("unchecked")
	private boolean isFileExist(String fileName) throws DaoException {

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select ponTransFile                         ");
		queryBuilder.append("  from PublicOfferTransferFile ponTransFile ");
		queryBuilder.append(" where ponTransFile.fileName =:fileName     ");

		Query<PublicOfferTransferFile> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
		query.setParameter(QUERY_PARAM_FILE_NAME, fileName);

		return !query.list().isEmpty();
	}

	private boolean validateFileName(String fileName, String msgDate, String headerDate, String headerMbrId, String headerIsin) throws KSPException, DaoException {

		if (fileName.equals(""))
			throw new KSPException(ErrorConstants.CSV02_errorCode, "");

		if (isFileExist(fileName))
			throw new KSPException(ErrorConstants.HA88_errorCode, "İletilen dosya ile aynı isimde dosya sistemde mevcuttur.");

		String[] variables = fileName.split("_");

		if (variables.length != 4)
			throw new KSPException(ErrorConstants.CSV02_errorCode, "");

		String fileMemberId = variables[0];
		String fileIsin     = variables[1];
		String fileDate     = variables[2];
		String fileSeqNo    = variables[3];

		try {
			new BigDecimal(fileSeqNo);
		}
		catch (NumberFormatException ex) {
			throw new KSPException(ErrorConstants.CSV02_errorCode, "");
		}
		
		MKKDateTime validFileDate;
		MKKDateTime validHeaderDate;
		try {
			validFileDate = new MKKDateTime(fileDate);
			validHeaderDate = new MKKDateTime(headerDate);
		}
		catch (KSPException ex) {
			throw new KSPException(ErrorConstants.HA90_errorCode, "Dosya ismindeki tarih bilgisi {0} hatalıdır. YYYYAAGG şeklinde olmalıdır." , new String[] {fileDate});
		}
		
		String maxValorDay = CacheUtil.getGeneralParamValue("HA50_MAX_VALOR_DAY","0");
		MKKDateTime valorDate = MKKDateTimeUtil.addDays(Integer.parseInt(maxValorDay));
		
		if (!fileMemberId.equals(headerMbrId))
			throw new KSPException(ErrorConstants.HA79_errorCode, "Dosya ismindeki üye kodu ile dosya içeriğindeki başlık satırındaki üye kodu  aynı olmalıdır.");
		
		if (!fileDate.equals(msgDate) || !MKKDateTimeUtil.isEqualsDate(validFileDate, new MKKDateTime(true)))
			throw new KSPException(ErrorConstants.T028_errorCode, "Mesaj hazırlanma tarihi güncel tarihe eşit olmalıdır.");
		
		if (MKKDateTimeUtil.isBeforeDate(validHeaderDate, new MKKDateTime(true)))
			throw new KSPException(ErrorConstants.HA93_errorCode, "Başlık satırına girilen tarih güncel tarihten önce olamaz.");
		
		if (MKKDateTimeUtil.isAfterDate(validHeaderDate, valorDate))
			throw new KSPException(ErrorConstants.HA94_errorCode, "Başlık satırına girilen tarih güncel tarihten sadece {0} gün ileri tarihli olabilir.",new String[] {maxValorDay});

		if (!fileIsin.equals(headerIsin))
			throw new KSPException(ErrorConstants.HA85_errorCode, "Dosya ismindeki isin ile başlık satırındaki isin aynı olmalıdır");

		return true;
	}
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.OI_REST_HA50_QUERY_RESULT)
	public SP oiRestHA50QueryResult(SP spIn) throws KSPException{
		
		
		SP spOut = new SP();
		
		try {
					
			String messageId = spIn.getAsStringNotFound(PARAM_KEY_MESSAGE_ID);
			String memberCode = spIn.getAsStringNotFound(PARAM_KEY_MEMBER_CODE);
			int maxQueryCount = spIn.getIntOrZero(PARAM_KEY_MAX_QUERY_COUNT);

			
			StringBuilder stringQuery = new StringBuilder();
			stringQuery.append("SELECT * FROM (SELECT p.ORDER_SEQ_NO,");
			stringQuery.append("                      e.ERROR_CODE,");
			stringQuery.append("                      e.ERROR_DESC ");
			stringQuery.append("                 FROM PUBOFF_TRANS_BATCH p,");
			stringQuery.append("                      PUBOFF_TRANS_FILE f,");
			stringQuery.append("                      MEMBERS m,");
			stringQuery.append("                      MESSAGES msg,");
			stringQuery.append("                      ERROR_CODES e ");
			stringQuery.append("                WHERE p.RECORD_STATUS = 'A' ");
			stringQuery.append("                  AND m.RECORD_STATUS = 'A' ");
			stringQuery.append("                  AND f.RECORD_STATUS = 'A' ");
			stringQuery.append("                  AND f.OBJID = p.PUBOFF_TRANS_FILE_OID ");
			stringQuery.append("                  AND f.MBR_ID_OID = m.OBJID");
			stringQuery.append("                  AND p.ERROR_CODE_OID IS NOT NULL");
			stringQuery.append("                  AND p.ERROR_CODE_OID <> '0000'");
			stringQuery.append("                  AND e.OBJID = p.ERROR_CODE_OID");
			stringQuery.append("                  AND m.MBR_ID = :memberCode ");
			stringQuery.append("                  AND msg.MESSAGE_ID = :messageId ");
			stringQuery.append("                  AND msg.OBJID = f.ENT_MSG_ID_OID ");
			stringQuery.append("   UNION ALL ");
			stringQuery.append("               SELECT ");
			stringQuery.append("                      p.ORDER_SEQ_NO,");
			stringQuery.append("    DECODE (i.INST_STAT, 'OK', '0000', ''),");
			stringQuery.append("    DECODE (i.INST_STAT, 'OK', 'Başarılı', 'Halka arz hesabında yeterli bakiye yok veya emir henüz işlenmedi')");
			stringQuery.append("    FROM ");
			stringQuery.append("            PUBOFF_TRANS_BATCH p,");
			stringQuery.append("            PUBOFF_TRANS_FILE f,");
			stringQuery.append("            MEMBERS m,");
			stringQuery.append("            MESSAGES msg,");
			stringQuery.append("            INSTRUCTIONS I");
			stringQuery.append("    WHERE");
			stringQuery.append("                p.RECORD_STATUS = 'A'");
			stringQuery.append("            AND m.RECORD_STATUS = 'A'");
			stringQuery.append("            AND i.RECORD_STATUS = 'A'");
			stringQuery.append("            AND f.RECORD_STATUS = 'A'");
			stringQuery.append("            AND f.OBJID = p.PUBOFF_TRANS_FILE_OID");
			stringQuery.append("            AND f.MBR_ID_OID = m.OBJID");
			stringQuery.append("            AND m.MBR_ID = :memberCode ");
			stringQuery.append("            AND p.INST_ID = i.INST_ID");
			stringQuery.append("            AND f.ENT_MSG_ID_OID = i.MSG_ID_OID");
			stringQuery.append("            AND msg.MESSAGE_ID = :messageId ");
			stringQuery.append("            AND msg.OBJID = f.ENT_MSG_ID_OID ");
			stringQuery.append("   UNION ALL ");
			stringQuery.append("                SELECT");
            stringQuery.append("                      0,");
			stringQuery.append("                      e.ERROR_CODE,");
			stringQuery.append("                      e.ERROR_DESC");
            stringQuery.append("    FROM");
            stringQuery.append("                      MEMBERS m,");
            stringQuery.append("                      MESSAGES msg,");
            stringQuery.append("                      MESSAGE_DETAILS d,");
            stringQuery.append("                      ERROR_CODES e ");
            stringQuery.append("    WHERE ");
            stringQuery.append("                msg.RECORD_STATUS = 'A'");
            stringQuery.append("            AND m.RECORD_STATUS = 'A'");
            stringQuery.append("            AND d.RECORD_STATUS = 'A'");
            stringQuery.append("            AND d.MSG_ID_OID = msg.OBJID");
            stringQuery.append("            AND msg.SDR_MBR_ID_OID = m.OBJID");
            stringQuery.append("            AND d.ERROR_CODE_OID = e.OBJID");
			stringQuery.append("            AND e.ERROR_CODE <> '0000'");
            stringQuery.append("            AND m.MBR_ID = :memberCode");
            stringQuery.append("            AND msg.MESSAGE_ID = :messageId )");
            stringQuery.append("   ORDER BY");
			stringQuery.append("    1 ASC ");
			
			
			
			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createSQLQuery(stringQuery.toString());
			
			query.setParameter(QUERY_PARAM_MEMBER_CODE, memberCode);
			query.setParameter(QUERY_PARAM_MESSAGE_ID, messageId);
			query.setMaxResults(maxQueryCount);
		
			List<Object[]> list = query.list();
					
			if (!list.isEmpty()) {
				for (int i = 0; i < list.size(); i++) {
					Object[] row = list.get(i);
					spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ORDER_SEQ_NO, Tools.defaultEmptyIfNull(row[0]));
					spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ERROR_CODE,  Tools.defaultEmptyIfNull(row[1]));
					spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ERROR_DESC,   Tools.defaultEmptyIfNull(row[2]));
				}
				
			}
			else{
				throw new KSPException(ErrorConstants.YF92_errorCode,  "Kayıt bulunamadı.");
				
			}		
			
		}
		catch (Exception e)
		{
			
			ExceptionHandler.throwException(e);
		}
		
		
		return spOut;
	}
	
}
