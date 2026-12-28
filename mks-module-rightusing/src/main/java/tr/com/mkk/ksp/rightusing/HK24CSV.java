package tr.com.mkk.ksp.rightusing;

import static tr.com.mkk.ksp.common.intface.KSPConstants.HACZ;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.REHIN_ALINAN_KIYMETLER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.REHIN_VERILEN_KIYMETLER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_HEADER_ROWS;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bedelli karşılığını yatıran Üye/Yatırımcı kayıt CSV işlemleri
 */

@Component(name = MksComponent.RightUsing)
public class HK24CSV {

	/**
	 * <b>Servis adi: </b>MKK_HK_24_PROCESS_CSV <br>
	 * <b>Amac: </b>Bedelli Karşılıklarını yatıran yatırımcı ile ilgili gelen bilgileri işlenmek üzere teker teker HK24'e gönderir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_HK_24_PROCESS_CSV)
	public SP processCSV(SP spIn) throws KSPException {

		String csvString = spIn.getAsString(PARAM_KEY_CSV);
		CsvReader csv = CsvReader.parse(csvString);
		int csvRowCount = CsvUtil.getCsvRowCount(csvString);
		String csvHeaderString = spIn.getAsString(PARAM_KEY_CSV_HEADER_ROWS);
		String senderMember = spIn.getAsString(MESSAGE_PARAM_SENDER_MEMBER_CODE);
		CsvReader csvHeader = null;

		String mbrId = "";
		String mic = "";
		String isin = "";
		String rowCount = "";
		String isinMicOid = "";
		String hakKullandirimRefNo = "";
		boolean approvePriv = false;
		Session session = null;
		Query<Object[]> query = null;
		String orderIndex = "0";
		try {
			csvHeader = CsvReader.parse(csvHeaderString);
			csvHeader.readRecord();
			String[] firstRow = csvHeader.getValues();

			mbrId = firstRow[0];
			mic = firstRow[1];
			isin = firstRow[2];
			rowCount = firstRow[3];

			if (firstRow.length < 4)
				throw new KSPException(ErrorConstants.X002_errorCode, "CSV format hatası");

			if (!mbrId.matches("[A-Z0-9]{3,8}"))
				throw new KSPException(ErrorConstants.HK154_errorCode, "Gönderen Kurum Kodu en az 3 en fazla 8 alfanümerik karakter olmalıdır.");

			if (!mic.matches("[A-Z]{1,4}"))
				throw new KSPException(ErrorConstants.HK155_errorCode, "MIC en fazla 4 alfa karakter olmalıdır.");

			if (!isin.matches("[A-Z0-9]{1,12}"))
				throw new KSPException(ErrorConstants.HK156_errorCode, "Bedelli Hak Kullanılacak ISIN Kodu en fazla 12 alfanümerik karakter olmalıdır.");

			if (!rowCount.matches("[0-9]{1,20}"))
				throw new KSPException(ErrorConstants.HK157_errorCode, "Detay Satır Sayısı en fazla 20 hane nümerik karakter olmalıdır.");

			if (csvRowCount != Integer.parseInt(firstRow[3]))
				throw new KSPException(ErrorConstants.HK28_errorCode, "CSV baslık satırında belirtilen adet kadar detay satırı girilmiş olmalıdır");
			
			if(!mbrId.equals(senderMember))
				throw new KSPException(ErrorConstants.HK200_errorCode, "CSV başlık satırındaki Üye kodu ile ekrana bağlanılan Üye Kodu aynı olmalıdır.");

			Set<String> s = new HashSet<>();
			while (csv.readRecord()) {
				if (!s.add(csv.get(0))) {
					throw new KSPException(ErrorConstants.M068_errorCode, "Aynı emir numarasına sahip iki emir olamaz");
				}
			}
			
			SP memberSp = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			if (memberSp.isEmpty())
				throw new KSPException(ErrorConstants.U001_errorCode, "Uye Kodu tanimli olmalidir");

			isinMicOid = RightUsingUtil.getIsinMicOid(isin, mic);
			if (isinMicOid == null)
				throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu + ISIN kodu, tanimli olmalidir");

			session = HibernateUtil.getSession();

			StringBuilder hqlBuffer = new StringBuilder("select ruInfo.refNo ,ruInfo.objid  ")
					.append("from RightUsingInfo ruInfo, RuInfoWithPrice ruWp ")
					.append("where ruInfo.objid = ruWp.ruRefOid ")
					.append("and ruInfo.opStat in ( :opStat ) ")
					.append("and ruWp.ruRuchanIsinMicOid=:isinMicOid ")
					.append("and (to_char(ruWp.ruLastDate, 'yyyymmdd') >=:today ")
					.append("or (to_char(ruWp.ruLastDate, 'yyyymmdd') =:today and ruWp.ruLastTime>=:now )) ")
					.append("order by ruWp.ruLastDate desc ");

			query = session.createQuery(hqlBuffer.toString());
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameterList("opStat", new String[] { RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI, RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI });
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("today", new MKKDateTime(true).toDateString());
			query.setParameter("now", new MKKDateTime(false).toTimeString());

			List<Object[]> list = query.list();
			if (list.isEmpty())
				throw new KSPException(ErrorConstants.TM138_errorCode, "Hak Kullandırım Referans numarası sistemde tanımlı olmalıdır");
			
			Object[] row = list.get(0);
			String ruInfoOid = (String) row[1];
			hakKullandirimRefNo = (String) row[0];

			RightUsingUtil.accessControlUpdateMessageOrderCount(spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID), csvRowCount - 1);

			boolean hasApproveAuth = RightUsingUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spIn.getAsString(MESSAGE_PARAM_SENDER_USER), mbrId, spIn.getAsString(MESSAGE_PARAM_TYPE), RightUsingConstants.PURPOSE_HK24_APPROVE)
					.existsKey(PARAM_KEY_AUTH_ID_OID);

			String orderDetail = "";
			csv = CsvReader.parse(csvString);
			SP spOut;

			// Approvement Service SP
			// ----------------------
			SP approveSP = new SP(spIn);
			approveSP.put("AUTO_APPROVE", true);
			approveSP.remove("CSV");
			approveSP.remove("CSV_HEADER_ROWS");
			approveSP.setServiceName(CacheUtil.getGeneralParamByKeyCode("HK2428_ONAY_TIP", "1").getKeyValue().equals("1") ? MksServiceEnum.MKK_HK_HK24_PROCESS_APPROVE_ALL
					: MksServiceEnum.SERVICE_HK_24_PROCESS_APPROVE_FOR_BATCH);

			while (csv.readRecord()) {
				try {
					orderDetail = csv.getRawRecord();
					if (csv.get(2).equals(HACZ))
						throw new KSPException(ErrorConstants.HK22_errorCode, "CSV ekranından Haciz Alt Hesabı işlemi yapılamaz");

					if (!RightUsingUtil.matchesAmountFormat(csv.get(4)))
						throw new KSPException(ErrorConstants.X006_errorCode, "Miktar max uzunluktan fazla");

					if (new BigDecimal(csv.get(4)).compareTo(new BigDecimal(csv.get(4)).setScale(3, BigDecimal.ROUND_DOWN)) != 0)
						throw new KSPException(ErrorConstants.X002_errorCode, "CSV format hatası");

					orderIndex = csv.get(0);

					SP orderSp = new SP();
					orderSp.put(RightUsingConstants.KANAL, RightUsingConstants.KANAL_CSV);
					orderSp.put("NEW_TX", true);
					orderSp.put("CSV_ROW", orderDetail);
					orderSp.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
					orderSp.put(MESSAGE_PARAM_MESSAGE_OID, spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID));
					orderSp.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));
					orderSp.put("TYPE", spIn.getAsString("TYPE"));
					orderSp.put("SENDER_TYPE", spIn.getAsString("SENDER_TYPE"));
					orderSp.put("SENDER", spIn.getAsString("SENDER"));
					orderSp.put("PURPOSE", spIn.getAsString("PURPOSE"));
					orderSp.put("MSG_FUNCTION_OID", spIn.getAsString("MSG_FUNCTION_OID"));
					orderSp.put("SENDER_REFERENCE", "");
					orderSp.put("TODAY", new MKKDateTime(true).toDateString());
					orderSp.put("NOW", new MKKDateTime(false).toTimeString());
					orderSp.put("ORDER_INDEX", orderIndex);
					orderSp.put("HAK_KULLANDIRIM_REF_NO", hakKullandirimRefNo);
					orderSp.put("MBR_ID", mbrId);
					orderSp.put("MBR_OID", memberSp.getAsString("MBR_OID"));
					orderSp.put("MBR_CLASS_CODE", memberSp.getAsString("MBR_CLASS_CODE"));
					orderSp.put("RU_MIC", mic);
					orderSp.put("APPROVE_PRIVILAGE", approvePriv);
					orderSp.put("ACC_NO", csv.get(1));
					orderSp.put("SUB_ACC_ID", csv.get(2));
					orderSp.put("BALANCE", csv.get(4));
					orderSp.put("COMMENT", csv.get(5));
					orderSp.put("ADD_DEF_OID", new SecAdditionalDefModel().findByAddDefCode(csv.get(3)).getObjid());
					orderSp.put("SUB_ACC_OID", new SubAccountModel().findBySubAccCode(csv.get(2)).getObjid());
					orderSp.put("ADD_DEF", csv.get(3));
					orderSp.put("RU_INFO_OID", ruInfoOid);
					orderSp.put(RightUsingConstants.KANAL, RightUsingConstants.KANAL_CSV);
					orderSp.setServiceName(MksServiceEnum.MKK_HK_24_PROCESS_NEW);

					if (orderSp.getAsString("SUB_ACC_ID").equals(REHIN_ALINAN_KIYMETLER)
							|| orderSp.getAsString("SUB_ACC_ID").equals(REHIN_VERILEN_KIYMETLER)) {

						if (csv.getValues().length < 12)
							throw new KSPException(ErrorConstants.X002_errorCode, "CSV format hatası");

						orderSp.put("PL_CONTRACT_NO", csv.get(6));
						orderSp.put("PL_REASON", csv.get(7));
						orderSp.put("PL_SDR_MEMBER", csv.get(8));
						orderSp.put("PL_SDR_ACC", csv.get(9));
						orderSp.put("PL_ALACAKLI_ACC", csv.get(11));
					}

					spOut = ServiceExecuter.executeInNewTx(orderSp);

					if (hasApproveAuth) {
						approveSP.put("REF_NO", spOut.getAsString("REF_NO"));
						approveSP.put("ORDER_INDEX", orderIndex);

						ServiceExecuter.executeInNewTx(approveSP);
					}

					MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID), orderIndex, orderDetail, null);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID), orderIndex, orderDetail, new KSPException(e));
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID), "0", csvHeaderString, new KSPException(e));
		}
		finally {
			if (csvHeader != null) {
				csvHeader.close();
			}
			if (csv != null) {
				csv.close();
			}
		}

		return new SP();
	}
}