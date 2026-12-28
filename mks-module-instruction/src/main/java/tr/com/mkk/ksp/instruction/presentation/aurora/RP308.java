package tr.com.mkk.ksp.instruction.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;

import java.text.ParseException;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

public class RP308 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException, ParseException {

		SP sqlSp = new SP();
		int index = 0;

		/* kriterler */
		String bakiyeTarihi = bagIn.get("TARIH").toString();// zorunlu
		String uyeKodu = bagIn.existsBagKey("MBR_ID") ? bagIn.get("MBR_ID").toString() : "";
		String kiymetSinifi = bagIn.existsBagKey("SEC_CLASS_CODE") ? bagIn.get("SEC_CLASS_CODE").toString() : "";
		String kiymetTuru = bagIn.existsBagKey("DET_CLASS_CODE") ? bagIn.get("DET_CLASS_CODE").toString() : "";
		String mic = bagIn.existsBagKey("MIC") ? bagIn.get("MIC").toString() : "";
		String isin = bagIn.existsBagKey("ISIN") ? bagIn.get("ISIN").toString() : "";
		String mbrAccNo = bagIn.existsBagKey("MBR_ACC_NO") ? bagIn.get("MBR_ACC_NO").toString() : "";
		String altHesap = bagIn.existsBagKey("SUB_ACC_CODE") ? bagIn.get("SUB_ACC_CODE").toString() : "";
		String sicilNo = bagIn.get("REGISTRY_NO").toString(); // zorunlu

		String balance1Str = bagIn.existsBagKey("BALANCE_1") ? bagIn.get("BALANCE_1").toString() : "";
		String balance2Str = bagIn.existsBagKey("BALANCE_2") ? bagIn.get("BALANCE_2").toString() : "";

		float balance1 = (bagIn.get("BALANCE_1").toSimpleFloat());
		float balance2 = bagIn.get("BALANCE_2").toSimpleFloat();
		boolean adresli = bagIn.get("ADRESLI_MI").toString().equals("1");
		boolean bakiyeli = bagIn.get("BAKIYELI_MI").toString().equals("1");
		boolean kimlikli = bagIn.get("KIMLIKLI_MI").toString().equals("1");

		boolean useBalanceOld = (bakiyeTarihi.compareTo(MKKDateTimeUtil.addDays(-7).toString()) < 0); // eski
		// tabloya
		// gidilmeli
		// mi?

		StringBuilder strBuff = new StringBuilder();

		String adi = "", soyadi = "", unvani = "", adresi = "", invOid = "", dYeri = "", dTarihi = "", mernis = "", anneAdi = "", babaAdi = "";

		// sicile ait bilgileri al

		SP tmpSp = new SP();
		tmpSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
		tmpSp.put("CRI_REG_NO", sicilNo);
		tmpSp.put("INV_STAT", KSPConstants.HEPSI);
		tmpSp = ServiceExecuter.executeInNewTx(tmpSp);

		if (tmpSp.existsKey("INV_OID")) {
			adi = getBlankIfNull(tmpSp.get("FIRST_NAME").toString());
			soyadi = getBlankIfNull(tmpSp.get("LAST_NAME").toString());
			unvani = getBlankIfNull(tmpSp.get("TITLE").toString());
			dYeri = getBlankIfNull(tmpSp.get("BIRTH_PLACE").toString());
			dTarihi = StringUtils.isEmpty(tmpSp.getAsString("BIRTH_DATE")) ? ""
					: MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(tmpSp.get("BIRTH_DATE").toString()));
			mernis = getBlankIfNull(tmpSp.get("MERNIS").toString());
			anneAdi = getBlankIfNull(tmpSp.get("MOTHER_NAME").toString());
			babaAdi = getBlankIfNull(tmpSp.get("FATHER_NAME").toString());
			invOid = getBlankIfNull(tmpSp.get("INV_OID").toString());
		}
		if (!invOid.equals("") && adresli) {
			tmpSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ADDRESS_OF_INVESTOR);
			tmpSp = ServiceExecuter.executeInNewTx(tmpSp);
			if (tmpSp.existsKey("OID")) {
				adresi = getBlankIfNull(tmpSp.getAsString("ADDRESS1")) + " "
						+ getBlankIfNull(tmpSp.getAsString("ADDRESS2")) + " "
						+ getBlankIfNull(tmpSp.getAsString("ADDRESS3")) + " "
						+ getBlankIfNull(tmpSp.getAsString("WARD")) + " "
						+ getBlankIfNull(tmpSp.getAsString("DISTRICT")) + " ";
				adresi += tmpSp.existsKey("CITY_DESC") ? tmpSp.getAsString("CITY_DESC") + " " : "";
				adresi += tmpSp.existsKey("COUNTY_DESC") ? tmpSp.getAsString("COUNTY_DESC") + " " : ""
						+ getBlankIfNull(tmpSp.getAsString("CITY_NAME")) + " "
						+ getBlankIfNull(tmpSp.getAsString("STATE")) + " "
						+ getBlankIfNull(tmpSp.getAsString("POSTAL_CODE")) + " ";

				SP spCode = new SP();
				spCode.setServiceName(MksServiceEnum.ACCOUNT_GET_COUNTRY_BY_OID);
				spCode.put("COUNTRY_CODE", tmpSp.getAsString("COUNTRY_CODE"));
				String country = StringUtils.isEmpty(tmpSp.getAsString("COUNTRY_CODE")) ? ""
						: ServiceExecuter.execute(spCode).getAsString("COUNTRY_DESC");
				adresi += country;
			}
		}
		// sicil yoksa boş don
		if (invOid.equals("")) {
			return bosVeriGonder(sqlSp);
		}

		// hesap dahil bu bilgileri ekle
		strBuff.append("( ");
		index = appendAccountInfos(sqlSp, index, bakiyeTarihi, uyeKodu, kimlikli, strBuff, adi, soyadi, unvani, dYeri, dTarihi, mernis, anneAdi,
				babaAdi, adresi, invOid);

		if (bakiyeli) {
			strBuff.append("union ( ");
			index = appendBalanceQuery(strBuff, sqlSp, adi, soyadi, unvani, dYeri, dTarihi, mernis, anneAdi, babaAdi, adresi, bakiyeTarihi, invOid,
			        uyeKodu, kiymetTuru, kiymetSinifi, isin, mbrAccNo, altHesap, mic, balance1Str, balance2Str, balance1, balance2, index, false, kimlikli);
			if (useBalanceOld) {
				strBuff.append("union all ");
				index = appendBalanceQuery(strBuff, sqlSp, adi, soyadi, unvani, dYeri, dTarihi, mernis, anneAdi, babaAdi, adresi, bakiyeTarihi,
						invOid, uyeKodu, kiymetTuru, kiymetSinifi, isin, mbrAccNo, altHesap, mic, balance1Str, balance2Str, balance1, balance2,
				        index, true, kimlikli);
			}
			
			strBuff.append(") ");
			
			strBuff.append("union ( ");
			appendPlBalanceQuery(strBuff, sqlSp, adi, soyadi, unvani, dYeri, dTarihi, mernis, anneAdi, babaAdi, adresi, bakiyeTarihi,
					invOid, uyeKodu, kiymetTuru, kiymetSinifi, isin, mbrAccNo, altHesap, mic, balance1Str, balance2Str, balance1, balance2, index, kimlikli);
			strBuff.append(") ");
		}

		strBuff.append(") ORDER BY ADI, UNVANI, HESAP, UYE_UNVAN,ISIN,ALT_HESAP");

		sqlSp.put("SQL_STR", strBuff.toString());
		return sqlSp;
	}

	private int appendAccountInfos(SP sqlSp, int index, String bakiyeTarihi, String uyeKodu, boolean kimlikli, StringBuilder strBuff, String adi,
	        String soyadi, String unvani, String dYeri, String dTarihi, String mernis, String anneAdi, String babaAdi, String adresi, String invOid) {
		strBuff.append("SELECT  ? ADI, ? SOYADI, ? UNVANI, " +
		        " ? DOGUM_YERI, " +
		        " ? DOGUM_TARIHI, " +
		        " ? TC_KIMLIK_NO, " +
		        " ? ANNE_ADI, " +
		        " ? BABA_ADI, " +
		        "? BAKIYE_TARIHI, " +
		        "AIM.MBR_ACC_NO HESAP, " +
		        "DECODE (ACCS.JOINT_ACC, 'I', 'Tekil', 'J', 'Müşterek') HESAP_TURU, " +
		        "AI.PARTNER_PCT ORAN, " +
		        "TO_CHAR (ACCS.OPENING_DATE, 'DD/MM/YYYY') HESAP_ACIM_TARIHI, " +
		        "MBRS.TITLE UYE_UNVAN, " +
		        "? ADRES , " +
		        "'' ALT_HESAP,'' EK_TANIM, 0 ADET, '' ISIN, 0 TUTAR   " +
		        "FROM " +
		        "   ACCOUNTS ACCS, ACCS_IN_MBRS AIM,ACCOUNT_IDENTITIES AI, MEMBERS MBRS " +
		        " WHERE ACCS.RECORD_STATUS = 'A'" +
		        "   AND AIM.RECORD_STATUS = 'A'" +
		        "   AND MBRS.RECORD_STATUS = 'A'" +
		        "   AND AI.RECORD_STATUS = 'A'" +
		        "   AND AIM.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID" +
		        "   AND AIM.CSD_ACC_ID_OID = ACCS.OBJID" +
		        "   AND AIM.MBR_ID_OID = MBRS.OBJID" +
		        "   AND AI.REGISTRY_NO_OID = ?" + /* INV_OID */
		        "   AND ACCS.OPENING_DATE  <=  TO_DATE (?, 'yyyymmdd') " + // bakiyeTarih
		        ("".equals(uyeKodu) ? "" : "   AND MBRS.MBR_ID = ? "));

		sqlSp.put("PARAMS", index++, "-1", adi);
		sqlSp.put("PARAMS", index++, "-1", soyadi);
		sqlSp.put("PARAMS", index++, "-1", unvani);
		if (kimlikli) {
			sqlSp.put("PARAMS", index++, "-1", dYeri);
			sqlSp.put("PARAMS", index++, "-1", dTarihi);
		}
		else {
			sqlSp.put("PARAMS", index++, "-1", allStarRegex(dYeri));
			sqlSp.put("PARAMS", index++, "-1", dTarihi.replaceAll("[A-Za-z0-9]", "*"));
		}
		if (kimlikli) {
			sqlSp.put("PARAMS", index++, "-1", mernis);
			sqlSp.put("PARAMS", index++, "-1", anneAdi);
			sqlSp.put("PARAMS", index++, "-1", babaAdi);
		}
		else {
			sqlSp.put("PARAMS", index++, "-1", mernis.replaceAll("(?!^.?).(?!.{0}$)", "*").replace(" ", ""));
			sqlSp.put("PARAMS", index++, "-1", allStarRegex(anneAdi));
			sqlSp.put("PARAMS", index++, "-1", allStarRegex(babaAdi));
		}

		sqlSp.put("PARAMS", index++, "-1", bakiyeTarihi);
		if (kimlikli)
			sqlSp.put("PARAMS", index++, "-1", adresi);
		else
			sqlSp.put("PARAMS", index++, "-1", allStarRegex(adresi));
		sqlSp.put("PARAMS", index++, "-1", invOid);
		sqlSp.put("PARAMS", index++, "-1", bakiyeTarihi);

		if (!"".equals(uyeKodu))
			sqlSp.put("PARAMS", index++, "-1", uyeKodu);
		return index;
	}

	private SP bosVeriGonder(SP sqlSp) {
		sqlSp.put("SQL_STR",
		        "select '' ADI, '' SOYADI, '' UNVANI," +
		                " '' DOGUM_YERI, " +
		                " ''DOGUM_TARIHI, " +
		                " '' TC_KIMLIK_NO, " +
		                " '' ANNE_ADI, " +
		                " '' BABA_ADI, " +
		                " '' BAKIYE_TARIHI, " +
		                " '' HESAP, " +
		                " '' HESAP_TURU, " +
		                " '' ORAN," +
		                " '' HESAP_ACIM_TARIHI," +
		                " '' UYE_UNVAN," +
		                " '' ADRES, " +
		                "'' ALT_HESAP, '' EK_TANIM, 0 ADET, '' ISIN, 0 TUTAR from ACCOUNTS where ROWNUM=1");
		return sqlSp;
	}

	private String getBlankIfNull(String string) {

		return string == null ? "" : string;
	}

	private static int appendBalanceQuery(
	        StringBuilder strBuff, SP sqlSp,
	        String ad, String soyad, String unvan, String dYeri, String dTarihi, String mernis, String anneAdi, String babaAdi, String adres,
	        String bakiyeTarihi, String invOid,
	        String uyeKodu, String kiymetTuru, String kiymetSinifi, String isin,
	        String mbrAccNo, String altHesap, String mic,
	        String balance1Str, String balance2Str, float balance1, float balance2, int index, boolean oldBalance, boolean kimlikli) {

		strBuff.append(
		        " SELECT " +
		                CacheUtil.getGeneralParamByKeyCode(oldBalance ? "RP308_OLD_SQL_HINT" : "RP308_SQL_HINT", "").getKeyValue() +
		                " ? ADI, " + // ad
		                " ? SOYADI, " + // soyad
		                " ? UNVANI, " + // unvan
		                " ? DOGUM_YERI, " + // dYeri
		                " ? DOGUM_TARIHI, " + // dTarihi
		                " ? TC_KIMLIK_NO, " + // mernis
		                " ? ANNE_ADI, " + // anneAdı
		                " ? BABA_ADI, " + // babaAdı
		                " ? BAKIYE_TARIHI, " + // bakiyeTarih
		                " aim.mbr_acc_no HESAP, " +
		                " DECODE (accs.joint_acc,'I', 'Tekil', 'J', 'Müşterek') HESAP_TURU," +
		                " ai.partner_pct ORAN, " +
		                " TO_CHAR (accs.opening_date,'DD/MM/YYYY') HESAP_ACIM_TARIHI, " +
		                " mbrs.title UYE_UNVAN, " +
		                " ? ADRES, " + // adres
		                " sa.sub_acc_desc ALT_HESAP,  " +
		                " sad.add_def_code EK_TANIM, " +
		                " ROUND (NVL(blncs.balance,0), 3) ADET, " +
		                " isns.isin_desc ISIN, " +
		                " round((NVL(sp.closing_price_S2,0)*NVL(blncs.balance,0)),3) TUTAR " +
		                " FROM 	accounts accs, " +
		                " accs_in_mbrs aim, " +
		                " account_identities ai, " +
		                " members mbrs, " +
		                " SEC_CLASSES sc, " +
		                " MICS mcs, " +
		                " SEC_TYPES st, " +
		                (oldBalance ? " balances_old blncs, " : " balances blncs, ") +
		                " sub_accounts sa, " +
		                " isins_mics im, " +
		                " isins isns, " +
		                " SEC_ADDITIONAL_DEFS sad, " +
		                " security_prices sp " +
		                " WHERE sa.record_status= 'A' " +
		                " AND accs.record_status='A' " +
		                " AND aim.record_status='A' " +
		                " AND ai.record_status='A' " +
		                " AND st.RECORD_STATUS='A' " +
		                " AND sc.RECORD_STATUS='A' " +
		                " AND mcs.RECORD_STATUS='A' " +
		                " AND sp.record_status(+) = 'A' " +
		                " AND im.record_status = 'A' " +
		                " AND isns.record_status = 'A' " +
		                " AND sad.record_status = 'A' " +
		                " AND blncs.isin_mic_oid= im.objid " +
		                " AND blncs.sub_acc_code_oid = sa.objid " +
		                (oldBalance ? " AND blncs.is_last ='H' " : " AND blncs.is_last in ('E', 'H') ") +
		                " AND blncs.csd_acc_id_oid = aim.csd_acc_id_oid " +
		                " AND blncs.mbr_id_oid = mbrs.objid " +
		                " AND blncs.add_def_code_oid=sad.objid " +
		                " AND aim.csd_acc_id_oid = ai.csd_acc_id_oid " +
		                " AND aim.csd_acc_id_oid = accs.objid " +
		                " AND aim.mbr_id_oid = mbrs.objid " +
		                " AND ai.registry_no_oid = ? " + // inv_oid
		                ("".equals(uyeKodu) ? "" : " AND mbrs.mbr_id = ?  ") + // mbr_id
		                " AND st.SEC_CLASS_CODE_OID=sc.OBJID " +
		                " AND isns.DET_CLASS_CODE=st.SEC_TYPE_CODE " +
		                " AND isns.objid=im.isin_oid " +
		                " AND im.MIC_OID=mcs.OBJID " +
		                " AND sp.isin_mic_oid(+) = blncs.isin_mic_oid " +
		                " AND blncs.bal_tarih <= TO_DATE (?, 'yyyymmdd') " + // bakiyeTarih
		                " AND blncs.valid_until > TO_DATE (?, 'yyyymmdd') " + // bakiyeTarih
		                " AND ACCS.OPENING_DATE  <=  TO_DATE (?, 'yyyymmdd') " + // bakiyeTarih
		                " AND blncs.balance > 0 " +
		                " AND sp.exch_price_date(+) = TO_DATE (?, 'yyyymmdd') ");// gunceltarih-1
		sqlSp.put("PARAMS", index++, "-1", ad);
		sqlSp.put("PARAMS", index++, "-1", soyad);
		sqlSp.put("PARAMS", index++, "-1", unvan);
		if (kimlikli) {
			sqlSp.put("PARAMS", index++, "-1", dYeri);
			sqlSp.put("PARAMS", index++, "-1", dTarihi);
		}
		else {
			sqlSp.put("PARAMS", index++, "-1", allStarRegex(dYeri));
			sqlSp.put("PARAMS", index++, "-1", dTarihi.replaceAll("[A-Za-z0-9]", "*"));
		}

		if (kimlikli) {
			sqlSp.put("PARAMS", index++, "-1", mernis);
			sqlSp.put("PARAMS", index++, "-1", anneAdi);
			sqlSp.put("PARAMS", index++, "-1", babaAdi);
		}
		else {
			sqlSp.put("PARAMS", index++, "-1", mernis.replaceAll("(?!^.?).(?!.{0}$)", "*").replace(" ", ""));
			sqlSp.put("PARAMS", index++, "-1", allStarRegex(anneAdi));
			sqlSp.put("PARAMS", index++, "-1", allStarRegex(babaAdi));
		}

		sqlSp.put("PARAMS", index++, "-1", bakiyeTarihi);
		if (kimlikli)
			sqlSp.put("PARAMS", index++, "-1", adres);
		else
			sqlSp.put("PARAMS", index++, "-1", allStarRegex(adres));
		sqlSp.put("PARAMS", index++, "-1", invOid);
		if (!"".equals(uyeKodu))
			sqlSp.put("PARAMS", index++, "-1", uyeKodu);
		sqlSp.put("PARAMS", index++, "-1", bakiyeTarihi);
		sqlSp.put("PARAMS", index++, "-1", bakiyeTarihi);
		sqlSp.put("PARAMS", index++, "-1", bakiyeTarihi);
		sqlSp.put("PARAMS", index++, "-1", (new MKKDateTime(true).toDateString().equals(bakiyeTarihi) ? MKKDateTimeUtil.addDays(-1).toString() : bakiyeTarihi));

		if (!kiymetTuru.equals("")) {
			strBuff.append("AND isns.DET_CLASS_CODE=? ");
			sqlSp.put("PARAMS", index++, "-1", kiymetTuru);
		}

		if (!kiymetSinifi.equals("")) {
			strBuff.append("AND sc.SEC_CLASS_CODE=? ");
			sqlSp.put("PARAMS", index++, "-1", kiymetSinifi);
		}

		// ISIN
		if (!isin.equals("")) {
			strBuff.append("AND isns.ISIN=? ");
			sqlSp.put("PARAMS", index++, "-1", isin);
		}
		// HesapNo
		if (!mbrAccNo.equals("")) {
			strBuff.append("AND aim.MBR_ACC_NO = ? ");
			sqlSp.put("PARAMS", index++, "-1", mbrAccNo);
		}

		// Alt HesapNo
		if (!altHesap.equals("")) {
			strBuff.append("AND sa.SUB_ACC_CODE=? ");
			sqlSp.put("PARAMS", index++, "-1", altHesap);
		}

		// MIC
		if (!mic.equals("")) {
			strBuff.append("AND mcs.MIC=? ");
			sqlSp.put("PARAMS", index++, "-1", mic);
		}

		if (!balance1Str.equals("")) {
			strBuff.append("AND blncs.BALANCE>=? ");
			sqlSp.put("PARAMS", index++, "-1", balance1);
		}

		if (!balance2Str.equals("")) {
			strBuff.append("AND blncs.BALANCE<=? ");
			sqlSp.put("PARAMS", index++, "-1", balance2);
		}

		return index;
	}
	
	private static void appendPlBalanceQuery(
	        StringBuilder strBuff, SP sqlSp,
	        String ad, String soyad, String unvan, String dYeri, String dTarihi, String mernis, String anneAdi, String babaAdi, String adres,
	        String bakiyeTarihi, String invOid,
	        String uyeKodu, String kiymetTuru, String kiymetSinifi, String isin,
	        String mbrAccNo, String altHesap, String mic,
	        String balance1Str, String balance2Str, float balance1, float balance2, int index, boolean kimlikli) {

		String sqlHintPlListSdrAcc = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_RP227_PLLIST_SDR_ACC_HINT", "").getKeyValue();
		
		StringBuilder queryBuilder = new StringBuilder();
	    queryBuilder.append("SELECT ").append(sqlHintPlListSdrAcc); // HINT
		queryBuilder.append("       DISTINCT ");
		queryBuilder.append("       ? ADI, "); 
        queryBuilder.append("       ? SOYADI, ");
        queryBuilder.append("       ? UNVANI, ");		
        queryBuilder.append("       ? DOGUM_YERI, "); 	
        queryBuilder.append("       ? DOGUM_TARIHI, "); 	
        queryBuilder.append("       ? TC_KIMLIK_NO, "); 	
        queryBuilder.append("       ? ANNE_ADI, "); 		
        queryBuilder.append("       ? BABA_ADI, "); 	
        queryBuilder.append("       ? BAKIYE_TARIHI, ");
		queryBuilder.append("       AIM.MBR_ACC_NO HESAP, ");
		queryBuilder.append("       DECODE (ACC.JOINT_ACC,'I', 'Tekil', 'J', 'Müşterek') HESAP_TURU,");
        queryBuilder.append("       AID.PARTNER_PCT ORAN, ");
        queryBuilder.append("       TO_CHAR (ACC.OPENING_DATE,'DD/MM/YYYY') HESAP_ACIM_TARIHI, ");
        queryBuilder.append("       MBR.TITLE UYE_UNVAN, ");
        queryBuilder.append("       ? ADRES, ");
        queryBuilder.append("       SA.SUB_ACC_DESC ALT_HESAP,  ");
        queryBuilder.append("       SAD.ADD_DEF_CODE EK_TANIM, ");
        queryBuilder.append("       ROUND (NVL(PLB.PL_BALANCE,0), 3) ADET, ");
        queryBuilder.append("       ISIN.ISIN_DESC ISIN, ");
        queryBuilder.append("       ROUND((NVL(SP.CLOSING_PRICE_S2,0)*NVL(PLB.PL_BALANCE,0)),3) TUTAR ");
		queryBuilder.append("  FROM PL_LIST PL, ");
		queryBuilder.append("       PL_BALANCE PLB, ");
		queryBuilder.append("       MEMBERS MBR, ");
		queryBuilder.append("       ACCS_IN_MBRS AIM, ");
		queryBuilder.append("       SUB_ACCOUNTS SA, ");
		queryBuilder.append("       MICS MCS, ");
		queryBuilder.append("       ISINS ISIN, ");
		queryBuilder.append("       SEC_ADDITIONAL_DEFS SAD, ");
		queryBuilder.append("       ISINS_MICS IM,");
		queryBuilder.append("       INVESTORS INV, ");
		queryBuilder.append("       ACCOUNTS ACC, ");
		queryBuilder.append("       ACCOUNT_IDENTITIES AID, ");
		queryBuilder.append("       SECURITY_PRICES SP, ");
		queryBuilder.append("       SEC_CLASSES SC, ");
		queryBuilder.append("       SEC_TYPES ST ");
		queryBuilder.append(" WHERE PL.RECORD_STATUS='A' ");
		queryBuilder.append("   AND PLB.RECORD_STATUS='A' ");
		queryBuilder.append("   AND MBR.RECORD_STATUS='A' ");
		queryBuilder.append("   AND AIM.RECORD_STATUS='A' ");
		queryBuilder.append("   AND SA.RECORD_STATUS='A' ");
		queryBuilder.append("   AND MCS.RECORD_STATUS='A' ");
		queryBuilder.append("   AND ISIN.RECORD_STATUS='A' ");
		queryBuilder.append("   AND SAD.RECORD_STATUS='A' ");
		queryBuilder.append("   AND IM.RECORD_STATUS='A' ");
		queryBuilder.append("   AND INV.RECORD_STATUS='A' ");
		queryBuilder.append("   AND ACC.RECORD_STATUS='A' ");
		queryBuilder.append("   AND AID.RECORD_STATUS='A' ");
		queryBuilder.append("   AND SC.RECORD_STATUS='A' ");
		queryBuilder.append("   AND ST.RECORD_STATUS='A' ");
		queryBuilder.append("   AND PL.OBJID = PLB.PL_OID ");
		queryBuilder.append("   AND PL.SDR_MBR_ID_OID=MBR.OBJID ");
		queryBuilder.append("   AND PL.RCV_SUBACC_NO_OID=SA.OBJID ");
		queryBuilder.append("   AND PLB.ISIN_MIC_OID=IM.OBJID ");
		queryBuilder.append("   AND IM.MIC_OID=MCS.OBJID ");
		queryBuilder.append("   AND IM.ISIN_OID=ISIN.OBJID ");
		queryBuilder.append("   AND PLB.ADD_DEF_CODE_OID=SAD.OBJID ");
		queryBuilder.append("   AND PL.SDR_ACC_ID_OID=AIM.CSD_ACC_ID_OID ");
		queryBuilder.append("   AND AIM.CSD_ACC_ID_OID = ACC.OBJID ");
		queryBuilder.append("   AND SA.SUB_ACC_CODE = 'RHNA' ");
		queryBuilder.append("   AND PLB.PL_BALANCE > 0 ");
		queryBuilder.append("   AND AID.CSD_ACC_ID_OID = PL.SDR_ACC_ID_OID ");
		queryBuilder.append("   AND INV.OBJID = AID.REGISTRY_NO_OID ");
		queryBuilder.append("   AND SP.RECORD_STATUS='A' ");
		queryBuilder.append("   AND SP.ISIN_MIC_OID(+) = PLB.ISIN_MIC_OID ");
		queryBuilder.append("   AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
		queryBuilder.append("   AND ISIN.DET_CLASS_CODE = st.SEC_TYPE_CODE ");
		queryBuilder.append("   AND AID.REGISTRY_NO_OID = ? ");
        queryBuilder.append("   AND PLB.BAL_DATE          < TO_DATE (?, 'YYYYMMDD') "); 
        queryBuilder.append("   AND ACC.OPENING_DATE     <= TO_DATE (?, 'YYYYMMDD') "); 
		queryBuilder.append("   AND SP.EXCH_PRICE_DATE(+) = TO_DATE (?, 'YYYYMMDD') ");

		sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", ad);
		sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", soyad);
		sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", unvan);
		
		if (kimlikli) {
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", dYeri);
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", dTarihi);
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", mernis);
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", anneAdi);
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", babaAdi);
		}
		else {
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", allStarRegex(dYeri));
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", dTarihi.replaceAll("[A-Za-z0-9]", "*"));
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", mernis.replaceAll("(?!^.?).(?!.{0}$)", "*").replace(" ", ""));
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", allStarRegex(anneAdi));
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", allStarRegex(babaAdi));
		}

		sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", bakiyeTarihi);
		sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", (kimlikli ? adres : allStarRegex(adres)));
		sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", invOid);
		sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", bakiyeTarihi);
		sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", bakiyeTarihi);
		sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", (new MKKDateTime(true).toDateString().equals(bakiyeTarihi) ? MKKDateTimeUtil.addDays(-1).toString() : bakiyeTarihi));
		
		if (StringUtils.isNotBlank(uyeKodu)) {
			queryBuilder.append("AND MBR.MBR_ID = ? ");
			sqlSp.put("PARAMS", index++, "-1", uyeKodu);
		}

		if (StringUtils.isNotBlank(kiymetTuru)) {
			queryBuilder.append("AND ISIN.DET_CLASS_CODE=? ");
			sqlSp.put("PARAMS", index++, "-1", kiymetTuru);
		}

		if (StringUtils.isNotBlank(kiymetSinifi)) {
			queryBuilder.append("AND SC.SEC_CLASS_CODE=? ");
			sqlSp.put("PARAMS", index++, "-1", kiymetSinifi);
		}

		if (StringUtils.isNotBlank(isin)) {
			queryBuilder.append("AND ISIN.ISIN=? ");
			sqlSp.put("PARAMS", index++, "-1", isin);
		}
		if (StringUtils.isNotBlank(mbrAccNo)) {
			queryBuilder.append("AND AIM.MBR_ACC_NO = ? ");
			sqlSp.put("PARAMS", index++, "-1", mbrAccNo);
		}

		if (StringUtils.isNotBlank(altHesap)) {
			queryBuilder.append("AND SA.SUB_ACC_CODE=? ");
			sqlSp.put("PARAMS", index++, "-1", altHesap);
		}

		if (StringUtils.isNotBlank(mic)) {
			queryBuilder.append("AND MCS.MIC=? ");
			sqlSp.put("PARAMS", index++, "-1", mic);
		}

		if (StringUtils.isNotBlank(balance1Str)) {
			queryBuilder.append("AND PLB.PL_BALANCE >= ? ");
			sqlSp.put("PARAMS", index++, "-1", balance1);
		}

		if (StringUtils.isNotBlank(balance2Str)) {
			queryBuilder.append("AND PLB.PL_BALANCE <= ? ");
			sqlSp.put("PARAMS", index, "-1", balance2);
		}
		
		strBuff.append(queryBuilder.toString());
	}

	public static String allStarRegex(String s) {
		StringBuilder sb = new StringBuilder(s.length());
		for (int i = 0; i < s.length(); i++) {
			sb.append('*');
		}
		return sb.toString();
	}

}
