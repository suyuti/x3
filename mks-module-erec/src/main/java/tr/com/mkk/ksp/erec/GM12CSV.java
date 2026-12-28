package tr.com.mkk.ksp.erec;

import java.util.HashSet;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecUtil;
import tr.com.mkk.ksp.erec.orm.GmsFlatDescription;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.Erec)
public class GM12CSV {
	/**
	 * GM12_ISIN_DETAY_BILGI
	 * 
	 * @param paramSP
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.GM12_ISIN_DETAY_BILGI)
	public SP isinCSV(SP paramSP) throws KSPException {
		String orderNo = null;

		try {
			String csvString = paramSP.getAsString("CSV");

			String[][] csv = CsvReader.parseAsMatrix(csvString);

			HashSet<String> emirNoList = new HashSet<>();

			for (int i = 0; i < csv.length; i++) {
				orderNo = csv[i][0];

				if (!emirNoList.add(orderNo))
					throw new KSPException(ErrorConstants.M068_errorCode, "Aynı emir numarasına sahip iki emir olamaz");

				if (!ErecUtil.isStringNumeric(orderNo) || orderNo.length() > 17)
					throw new KSPException(ErrorConstants.M082_errorCode, "Emir sıra no sayısal değerler içermelidir.");
			}

			SP messageSP = new SP();
			messageSP.put("MSG_ID_OID", paramSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			messageSP.put("SENDER_TYPE", paramSP.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE));
			messageSP.put("TYPE", paramSP.getAsString(KSPConstants.MESSAGE_PARAM_TYPE));
			messageSP.put("PURPOSE", paramSP.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE));
			messageSP.put("MBR_ID", paramSP.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE));

			for (int i = 0; i < csv.length; i++) {
				processCsv(csv, i, messageSP, paramSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static void processCsv(String[][] csv, int index, SP messageSP, SP paramSP) throws KSPException {
		String projectCode;
		String isinCode;
		String block;
		String floor;// kat
		String flat;// Daire
		String gross;// Brüt Metrekara
		String net; // Net Metrekare
		String certificate;// Sertifika adeti
		String processType;// İşlem türü
		String csvRow = null;
		String[] csvRowData;
		String orderNo = null;

		try {
			csvRowData = csv[index];
			orderNo = csvRowData[0];
			csvRow = StringUtils.join(csvRowData, ",");
			projectCode = csvRowData[1];
			isinCode = csvRowData[2];
			block = csvRowData[3];
			floor = csvRowData[4];
			flat = csvRowData[5];
			gross = csvRowData[6];
			net = csvRowData[7];
			certificate = csvRowData[8];
			processType = csvRowData[9];

			SP serviceParam = new SP(messageSP);
			serviceParam.put("ISIN_CODE", isinCode);

			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			tempSp.put("ISIN", isinCode);
			tempSp = ServiceExecuter.execute(tempSp);

			if (tempSp.isEmpty()) {
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { isinCode });
			}

			Member member = CacheHelper.getCacheByOid(tempSp.getAsString("MBR_ID_OID"), Member.class);

			if (!member.getMbrId().equals(paramSP.getAsString("SENDER_MEMBER")))
				throw new KSPException(ErrorConstants.H162_errorCode, "ISIN ilgili ihraççıya ait olmalıdır!");

			if (processType.equals(ErecConstants.PROCESS_TYPE_DEFINITION)) {
				serviceParam.setServiceName(MksServiceEnum.GS12_FLAT_DEFINITION);
				serviceParam.put("PROJE_KODU", projectCode);
				serviceParam.put("BLOK", block);
				serviceParam.put("KAT_NO", floor);
				serviceParam.put("DAIRE_NO", flat);
				serviceParam.put("BRUT_METRE", gross);
				serviceParam.put("NET_METRE", net);
				serviceParam.put("SERTIFIKA_ADEDI", certificate);
			}
			else {
				GmsFlatDescription flatDesc = ErecUtil.getFlatDescription(projectCode, flat, block, floor);
				if (flatDesc == null)
					throw new KSPException(ErrorConstants.GS44_errorCode,
					        "Güncelleme ve iptal işlemi ise aktif durumda kayıt olmalıdır.(Proje,ISIN, Blok, Kat, Daire bazında kayıt olmalıdır)");

				serviceParam.setServiceName(MksServiceEnum.GS12_DELETE_FLAT);
				serviceParam.put("FLAT_OID", flatDesc.getObjid());
			}

			ServiceExecuter.executeInNewTx(serviceParam);

			MessageDetailUtil.createMessageDetailWithNewTrx(paramSP.getAsString("MESSAGE_OID"), orderNo, csvRow, null);

		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(paramSP.getAsString("MESSAGE_OID"), orderNo, csvRow, e);
		}
	}

}
