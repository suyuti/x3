package tr.com.mkk.ksp.redemption;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.PreCsvValidator;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;

@Component(name = MksComponent.Redemption)
public class IK76 extends PreCsvValidator {

	@MksService(serviceName = MksServiceEnum.IK76_CREATE_ODEME_YAPILACAK_KIYMET_CSV)
	public SP createOdemeYapilacakKiymetCSV(SP spIn) throws KSPException {
		SP spOut = new SP();
		CsvReader csv = null;
		try {
			String controlStr, orderIndex, csvRow;
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			List<String> controlList = new ArrayList<>();

			SP serviceSP = new SP();
			serviceSP.putAll(spIn, new String[] {
			        KSPConstants.MESSAGE_PARAM_MESSAGE_ID,
			        KSPConstants.MESSAGE_PARAM_MESSAGE_OID,
			        KSPConstants.MESSAGE_PARAM_TYPE,
			        KSPConstants.MESSAGE_PARAM_PURPOSE,
			        KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE });

			// Header Info
			String[][] csvHeader = CsvReader.parseAsMatrix(spIn.getAsString("CSV_HEADER_ROWS"));
			String mic = csvHeader[0][0];
			String isin = csvHeader[0][1];
			String vadeTarihi = csvHeader[0][2];
			String islemTuru = csvHeader[0][3];

			// Get IsinMic
			SP isinMicSP = new SP();
			isinMicSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinMicSP.put("ISIN", isin);
			isinMicSP.put("MIC", mic);
			isinMicSP = ServiceExecuter.execute(isinMicSP);

			String isinMicOid = isinMicSP.getAsString("ISIN_MIC_OID");

			// SEC_CLASS_OID
			SP secTypeSP = new SP();
			secTypeSP.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
			secTypeSP.put("SEC_CODE", isinMicSP.getAsString("DET_CLASS_CODE"));
			secTypeSP = ServiceExecuter.execute(secTypeSP);

			// Create DIBS_ODEME_YAPILACAK_KIYMET record
			SP odemeYapilacakKiymetSP = new SP();
			odemeYapilacakKiymetSP.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_YAPILACAK_KIYMET);
			odemeYapilacakKiymetSP.put("ISIN_MIC_OID", isinMicOid);
			odemeYapilacakKiymetSP.put("VADE_TARIHI", vadeTarihi);
			odemeYapilacakKiymetSP.put("ISLEM_TURU", islemTuru);
			odemeYapilacakKiymetSP.put("VARANT_SON_ISLEM_TARIHI", vadeTarihi);
			odemeYapilacakKiymetSP.put("OP_STAT", RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
			odemeYapilacakKiymetSP.put("TCMB_RAPOR_FLAG", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
			String oykOid = ServiceExecuter.execute(odemeYapilacakKiymetSP).getAsString("OYK_OID");

			serviceSP.put("OYK_OID", oykOid);
			serviceSP.put("ISIN_MIC_OID", isinMicOid);
			serviceSP.put("ISSUER_MBR_OID", isinMicSP.getAsString("ISSUER_MBR_OID"));
			serviceSP.put("SEC_TYPE_OID", secTypeSP.getAsString("SEC_TYPE_OID"));

			csv = CsvReader.parse(spIn.getAsString("CSV"));

			while (csv.readRecord()) {
				orderIndex = csv.get(0);
				csvRow = csv.getRawRecord();

				controlStr = csv.get(1) + "#" + csv.get(2) + "#" + csv.get(3) + "#" + csv.get(4);

				if (!controlList.contains(controlStr)) {
					serviceSP.put("CSV_ROW", csvRow);
					serviceSP.put("ORDER_INDEX", orderIndex);
					serviceSP.put("MEMBER_ID", csv.get(1));
					serviceSP.put("ACCOUNT_NO", csv.get(2));
					serviceSP.put("SUB_ACCOUNT_CODE", csv.get(3));
					serviceSP.put("ADD_DEF_CODE", csv.get(4));
					serviceSP.put("BALANCE", new BigDecimal(csv.get(5)));
					serviceSP.setServiceName(MksServiceEnum.IK76_CREATE_ODEME_YAPILACAK_KIYMET);
					ServiceExecuter.executeInQueue(serviceSP, JMSConstants.WEBLOGIC_JMS_REDEMPTION_QUEUENAME);

					controlList.add(controlStr);
				}
				else
					MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, orderIndex, csvRow, new KSPException(ErrorConstants.IK80_errorCode, "Aynı özelliklere ait kayıt olmamalıdır."));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.IK76_CREATE_ODEME_YAPILACAK_KIYMET)
	public SP createOdemeYapilacakKiymet(SP spin) throws KSPException {
		String csvRow = spin.getAsString("CSV_ROW");
		String orderIndex = spin.getAsString("ORDER_INDEX");
		String messageOid = spin.getAsString("MESSAGE_OID");
		try {
			String oykOid = spin.getAsString("OYK_OID");
			String isinMicOid = spin.getAsString("ISIN_MIC_OID");
			String issuerMbrOid = spin.getAsString("ISSUER_MBR_OID");
			String secTypeOid = spin.getAsString("SEC_TYPE_OID");
			String subAccCode = spin.getAsString("SUB_ACCOUNT_CODE");
			String balance = spin.getAsString("BALANCE");

			SP validationResultSP = validateCSVRow(spin);
			String accountOid = validationResultSP.getAsString("ACC_OID");
			String accountClass = validationResultSP.getAsString("ACC_CLASS");
			String secAddDefOid = validationResultSP.get("ADD_DEF_CODE_OID").toString();

			String subAccOid = RedemptionUtil.getSubAccountByCode(subAccCode).getAsString("subAccOid");
			String rhnaOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.REHIN_ALINAN_KIYMETLER);
			String rhnvOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.REHIN_VERILEN_KIYMETLER);

			// Create DIBS_ODEME_BILGILERI record
			SP odemeBilgileriSP = new SP();
			odemeBilgileriSP.put("ISIN_MIC_OID", isinMicOid);
			odemeBilgileriSP.put("OYK_OID", oykOid);
			odemeBilgileriSP.put("CSD_ACC_ID_OID", accountOid);
			odemeBilgileriSP.put("SUB_ACC_ID_OID", subAccOid);
			odemeBilgileriSP.put("ADD_DEF_CODE_OID", secAddDefOid);
			odemeBilgileriSP.put("ACCOUNT_CLASS", accountClass);
			odemeBilgileriSP.put("BALANCE", balance);
			odemeBilgileriSP.put("SEC_TYPE_CODE_OID", secTypeOid);
			odemeBilgileriSP.put("IHRAC_MBR_ID_OID", issuerMbrOid);
			odemeBilgileriSP.put("RHNA_OID", rhnaOid);
			odemeBilgileriSP.put("RHNV_OID", rhnvOid);
			odemeBilgileriSP.put("MESSAGE_OID", messageOid);
			odemeBilgileriSP.setServiceName(MksServiceEnum.DIBS_CREATE_ODEME_BILGILERI);
			ServiceExecuter.execute(odemeBilgileriSP);

			MessageDetailUtil.createMessageDetailWithTx(messageOid, orderIndex, csvRow, null);
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, orderIndex, csvRow, e);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public SP validateCSVRow(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			String memberId = spin.getAsString("MEMBER_ID");
			String accountNo = spin.getAsString("ACCOUNT_NO");
			String addDefCode = spin.getAsString("ADD_DEF_CODE");

			// OR44
			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memberSP.put("MEMBER_ID", memberId);
			memberSP.put("USER_TYPE", spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE));
			memberSP.put("MSG_TYPE", spin.getAsString(KSPConstants.MESSAGE_PARAM_TYPE));
			memberSP.put("MSG_FUNCTION", spin.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE));
			memberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			try {
				ServiceExecuter.execute(memberSP);
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.OR44_errorCode, "Üye geçerli olmalıdır.");
			}

			// OR46 (Validation)
			SP accSP = new SP();
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP.put("MEMBER_ID", memberId);
			accSP.put("ACC_NO", accountNo);

				accSP = ServiceExecuter.execute(accSP);
			if (!accSP.existsKey("ACC_OID"))
				throw new KSPException(ErrorConstants.Y001_errorCode, "Hesap tanımlı olmalıdır.");
				// TODO: handle exception

			// Ek Tanım Tanımlı Olmalıdır
			SP addDefCodeSP = new SP();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeSP.put("ADD_DEF_CODE", addDefCode);
			addDefCodeSP.put("MBR_ID", memberId);
			addDefCodeSP.put("USER_TYPE", spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE));
			addDefCodeSP.put("MSG_TYPE", spin.getAsString(KSPConstants.MESSAGE_PARAM_TYPE));
			addDefCodeSP.put("MSG_FUNCTION", spin.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE));
			addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeSP = ServiceExecuter.execute(addDefCodeSP);
			if (!addDefCodeSP.existsAndNotBlank("ADD_DEF_CODE_OID"))
				throw new KSPException(ErrorConstants.TM407_errorCode, "Ek Tanım kodu tanımlı olmalıdır");

			spOut.put("ACC_OID", accSP.getAsString("ACC_OID"));
			spOut.put("ACC_CLASS", accSP.getAsString("ACC_CLASS"));
			spOut.put("ADD_DEF_CODE_OID", addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}


	@Override
	public void validateCSV(SP csvSP) throws KSPException {
		try {
			// Header Info
			String[][] csvHeader = CsvReader.parseAsMatrix(csvSP.getAsString("CSV_HEADER_ROWS"));
			String mic = csvHeader[0][0];
			String isin = csvHeader[0][1];
			String vadeTarihi = csvHeader[0][2];
			String islemTuru = csvHeader[0][3];

			// OR40 (Validation)
			SP isinMicSP = new SP();
			isinMicSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			isinMicSP.put("ISIN", isin);
			isinMicSP.put("MIC", mic);
			isinMicSP.put("USER_TYPE", csvSP.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE));
			isinMicSP.put("MSG_TYPE", csvSP.getAsString(KSPConstants.MESSAGE_PARAM_TYPE));
			isinMicSP.put("MSG_FUNCTION", csvSP.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE));
			try {
				isinMicSP = ServiceExecuter.execute(isinMicSP);
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.OR40_errorCode, "ISIN-MIC geçerli olmalıdır.", new String[] { e.getCode(), e.getSimpleMessage() });
			}

			if (isOdemeYapilacakKiymetExists(isinMicSP.getAsString("ISIN_MIC_OID"), vadeTarihi, islemTuru))
				throw new KSPException(ErrorConstants.IK81_errorCode, "Ödeme Yapılacak Kıymet tablosunda aynı bilgilerle kayıt olmamalıdır.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private boolean isOdemeYapilacakKiymetExists(String isinMicOid, String vadeTarihi, String islemTuru) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from OdemeYapilacakKiymet oyk ");
			queryBuilder.append(" where oyk.isinMicOid = :isinMicOid");
			queryBuilder.append("   and oyk.vadeTarihi = :vadeTarihi");
			queryBuilder.append("   and oyk.islemTuru  = :islemTuru");

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("vadeTarihi", new MKKDateTime(vadeTarihi).getTime());
			query.setParameter("islemTuru", islemTuru);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}
}