/*
 * Created on 03.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CHANGE_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINS_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OLD_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SET_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TOTAL_PIECE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_OR_TALIMAT_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_OR_TALIMAT_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.OR16;
import tr.com.mkk.ksp.instruction.internal.BalanceUtil;
import tr.com.mkk.ksp.instruction.internal.InstructionConstants;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
/**
 * @author gerdogdu
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class OR16AU extends AuroraScreenUI {

	/*
	 * (non-Javadoc)
	 * 
	 * @see tr.com.mkk.ksp.iface.KSPAuroraService#validate(tr.com.mkk.aurora. auroracore.utility.CSBag)
	 */
	public static void validate(SP inSp) throws KSPException {
	}// end of method Validate

	/**
	 * Ekran Üzerinden Güncelle İşlevini Karşılayan Servistir.
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OR16_SAVE)
	 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			// Toplam Parça Sayısı
			int totalPiece = inBag.getSize("MKK_OR_TABLO");

			if (totalPiece == 0)
				ExceptionHandler.throwCSException("Lütfen Parça Adetleri ve Öncelikleri Girerek Tekrar Deneyiniz!.");

			SP message = createMessage(inBag, KSPConstants.ORTAK_ISLEMLER, InstructionConstants.PURPOSE_OR16);

			// Order Related SP Params
			SP inSp = new SP();
			inSp.put(PARAM_KEY_MKK_INST_MSG_ID_OID,     message.get(PARAM_KEY_MESSAGE_OID).toString());
			inSp.put(PARAM_KEY_MKK_INST_MSG_ID,         message.get(PARAM_KEY_MESSAGE_ID).toString());
			inSp.put(PARAM_KEY_MKK_INST_CHANGE_INST_ID, inBag.get(PARAM_KEY_MKK_OR_TALIMAT_ID).toString());
			inSp.put(PARAM_KEY_MKK_INST_SEQ_NO,         inBag.get(PARAM_KEY_MKK_OR_TALIMAT_SEQ_NO).toString());
			inSp.put(PARAM_KEY_MKK_INST_TOTAL_PIECE,    Integer.toString(totalPiece));

			// Toplam Parça Adetleri
			BigDecimal totalAmount = new BigDecimal(0);
			for (int i = 0; i < totalPiece; i++) {
				if (!(inBag.get("MKK_OR_TABLO", i, "MKK_OR_ADET").toString().equals("0") || inBag.get("MKK_OR_TABLO", i, "MKK_OR_ADET").toString().equals("0.000")))
					totalAmount = totalAmount.add(new BigDecimal(inBag.get("MKK_OR_TABLO", i, "MKK_OR_ADET").toString()));
				else
					ExceptionHandler.throwCSException(Integer.toString(i + 1) + ".'i Adet Sıfırdan Farklı Olmalıdır");
			}

			inSp.put("MKK_INST_TOTAL_AMOUNT", totalAmount.toString());

			// Validate Order Free Check
			SP tempSp = OR16.orderFreeCheck(inSp);

			inSp.put(PARAM_KEY_MKK_INST_OID,      tempSp.get(PARAM_KEY_MKK_INST_OID).toString());
			inSp.put(PARAM_KEY_MKK_INST_OLD_STAT, tempSp.get(PARAM_KEY_MKK_INST_OLD_STAT).toString());

			// Sadece öncelik değiştirmek için ise
			if (totalPiece == 1) {
				inSp.setServiceName(MksServiceEnum.MKK_INST_CHANGE_PRIORITY);
				inSp.put(PARAM_KEY_MKK_INST_PIECED, Integer.toString(1));
				inSp.put(PARAM_KEY_MKK_INST_NUMBER, inBag.get("MKK_OR_TABLO", 0, "MKK_OR_ADET").toString());
				
				if (inBag.get("MKK_OR_TABLO", 0, "MKK_OR_ONCELIK").toInteger().intValue() >= 10 && inBag.get("MKK_OR_TABLO", 0, "MKK_OR_ONCELIK").toInteger().intValue() <= 99)
					inSp.put("MKK_INST_PRIORITY", inBag.get("MKK_OR_TABLO", 0, "MKK_OR_ONCELIK").toString());
				else
					ExceptionHandler.throwCSException(Integer.toString(1) + ".'i Adete Ait Öncelik 10 ile 99 Arasında Olmalıdır");

				ServiceExecuter.execute(inSp);

				// Öncelik değiştirmek ve parçalamak için SKAKA,SKAKB,YBALC
			}
			else {
				if (tempSp.getAsString(PARAM_KEY_MKK_INST_CODE).equals(KSPConstants.SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU) ||
						tempSp.getAsString(PARAM_KEY_MKK_INST_CODE).equals(KSPConstants.SAKLAMACI_KURUM_ALACAKLI) ||
						tempSp.getAsString(PARAM_KEY_MKK_INST_CODE).equals(KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI)) {

					for (int i = 0; i < totalPiece; i++) {
						inSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_PIECE);
						inSp.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, Integer.toString(i + 1));
						inSp.put(PARAM_KEY_MKK_INST_NUMBER,     inBag.get("MKK_OR_TABLO", i, "MKK_OR_ADET").toString());
						
						if (Integer.parseInt(inBag.get("MKK_OR_TABLO", i, "MKK_OR_ONCELIK").toString()) >= 10
								&& Integer.parseInt(inBag.get("MKK_OR_TABLO", i, "MKK_OR_ONCELIK").toString()) <= 99)
							inSp.put("MKK_INST_PRIORITY", inBag.get("MKK_OR_TABLO", i, "MKK_OR_ONCELIK").toString());
						else
							ExceptionHandler.throwCSException(Integer.toString(i + 1) + ".'i Adete Ait Öncelik 10 ile 99 Arasında Olmalıdır");

						ServiceExecuter.execute(inSp);
					} 

					// Eğer SKAKA,SKAKB,YBALC değilse talimat parçalanamaz.
				}
				else 
					throw new KSPException(ErrorConstants.TM433_errorCode, "Parçalanmasını istediğiniz talimatın kodu SKAKA,SKAKB,YBALC olmalıdır.");
			}

			createSuccessScreenMessage(outBag, inSp.getAsString(PARAM_KEY_MKK_INST_MSG_ID));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}// end of method save

	
	// MKK_OR16_GET_TALIMAT_ADET_LIST,PURPOSE_MKK_OR16_GET_TALIMAT_ADET_LIST
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OR16_GET_TALIMAT_ADET_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_OR16_GET_TALIMAT_ADET_LIST)
	public static CSBag getTalimatAdetList(CSBag inBag) throws CSException {

		/* Zorunlu alanlar */
		String talimatKodu = inBag.get("TALIMAT_KODU").toString();
		String valorTarih = inBag.get("VALOR_TARIH").toString();

		CSBag outBag = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		int i = 0;

		try {

			if (!StringUtils.isNotBlank(valorTarih))
				ExceptionHandler.throwCSException("Valor Tarih Alanı zorunludur.");
			if (!StringUtils.isNotBlank(talimatKodu))
				ExceptionHandler.throwCSException("Talimat Kodu zorunludur.");

			SP sqlSp = new SP();
			int index = 0;

			StringBuilder sqlStr = new StringBuilder();

			sqlStr.append("SELECT ");
			sqlStr.append("IT.INST_CODE TALIMAT_KODU, ");
			sqlStr.append("I.INST_STAT TALIMAT_DURUMU, ");
			sqlStr.append("COUNT(*) TALIMAT_ADEDI ");
			sqlStr.append(" FROM ");
			sqlStr.append("INSTRUCTIONS I, INST_CODES IT");
			sqlStr.append(" WHERE ");
			sqlStr.append("I.INST_CODE_OID = IT.OBJID ");

			sqlStr.append("AND i.VL_END_DATE= TO_DATE( ? ,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index++, "-1", valorTarih);

			sqlStr.append("AND IT.INST_CODE =? ");
			sqlSp.put("PARAMS", index++, "-1", talimatKodu);

			sqlStr.append(" GROUP BY ");
			sqlStr.append("IT.INST_CODE, I.INST_STAT ");

			sqlSp.put("SQL_STR", sqlStr.toString());
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = JdbcUtil.prepareStatement(conn, sqlSp);
			result = pstmt.executeQuery();
			index = 0;

			while (result.next()) {
				outBag.put("TALIMAT_LIST", index, "TALIMAT_KODU", result.getString(1));
				outBag.put("TALIMAT_LIST", index, "TALIMAT_DURUMU", result.getString(2));
				outBag.put("TALIMAT_LIST", index, "TALIMAT_ADEDI", result.getString(3));
				index++;
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return outBag;


	}
	
	/**
	 * Talimat İle İlgili Bilgilerin Detay Görüntüsünü Verir.
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OR16_GET_TALIMAT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_OR16_GET_TALIMAT_LIST)
	public static CSBag getTalimatList(CSBag inBag) throws CSException, Exception {
		CSBag outBag = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {

			SP sqlSp = new SP();
			int index = 0;

			StringBuilder sqlStr = new StringBuilder();

			sqlStr.append("/* OR16POPUPAU */  ");
			sqlStr.append("SELECT ");
			sqlStr.append("TO_CHAR(ins.INST_DATE,'YYYYMMDD') AS MKK_OR_TALIMAT_TARIHI, ");
			sqlStr.append("ins.INST_ID AS MKK_OR_TALIMAT_ID, ");
			sqlStr.append("ins.INST_SEQ_NO AS MKK_OR_TALIMAT_SEQ_NO, ");
			sqlStr.append("insCode.INST_CODE AS MKK_OR_TALIMAT_KODU, ");
			sqlStr.append("ins.INST_STAT AS MKK_OR_TALIMAT_STATUS, ");
			sqlStr.append("mem1.MBR_ID AS MKK_OR_TALIMAT_FROM_MEMBER, ");
			sqlStr.append("acc1.MBR_ACC_NO AS MKK_OT_TALIMAT_FROM_ACCOUNT, ");
			sqlStr.append("sub1.SUB_ACC_CODE AS MKK_OT_TALIMAT_FROM_SUBACCOUNT, ");
			sqlStr.append("mem2.MBR_ID AS MKK_OR_TALIMAT_TO_MEMBER, ");
			sqlStr.append("acc2.MBR_ACC_NO AS MKK_OT_TALIMAT_TO_ACCOUNT, ");
			sqlStr.append("sub2.SUB_ACC_CODE AS MKK_OT_TALIMAT_TO_SUBACCOUNT, ");
			sqlStr.append("mic.MIC AS MKK_OR_TALIMAT_MIC, ");
			sqlStr.append("isin.ISIN AS MKK_OR_TALIMAT_ISIN, ");
			sqlStr.append("secAddDef.ADD_DEF_CODE AS MKK_OR_TALIMAT_EK, ");
			sqlStr.append("ins.AMOUNT AS MKK_OR_TALIMAT_TOPLAM,  ");
			sqlStr.append("ins.REMAINDER AS MKK_OR_TALIMAT_KALAN,  ");
			sqlStr.append("TO_CHAR(ins.VL_START_DATE,'YYYYMMDD') AS MKK_OR_TALIMAT_BASLANGIC, ");
			sqlStr.append("ins.VL_START_TIME AS MKK_OR_TALIMAT_START_TIME, ");
			sqlStr.append("TO_CHAR(ins.VL_END_DATE,'YYYYMMDD') AS MKK_OR_TALIMAT_BITIS, ");
			sqlStr.append("ins.VL_END_TIME AS MKK_OR_TALIMAT_END_TIME, ");
			sqlStr.append("insCode.INST_CODE_DESC AS MKK_OR_TALIMAT_ACIKLAMA, ");
			sqlStr.append("ins.priority AS MKK_OR_TALIMAT_ONCELIK, ");
			sqlStr.append("ins.OBJID AS MKK_OR_TALIMAT_OID, ");
			sqlStr.append("msg.MESSAGE_ID AS MKK_OR_TALIMAT_MESSAGE_ID, ");
			sqlStr.append("ins.MSG_SEQ_NO AS MKK_OR_TALIMAT_MESSAGE_SEQ_NO ");
			sqlStr.append("FROM INSTRUCTIONS ins,INST_CODES insCode,MEMBERS mem1,MEMBERS mem2,ACCS_IN_MBRS acc1,ACCS_IN_MBRS acc2, ");
			sqlStr.append("ISINS_MICS isinMics,ISINS isin,MICS mic,SUB_ACCOUNTS sub1,SUB_ACCOUNTS sub2,SEC_ADDITIONAL_DEFS secAddDef,MESSAGES msg ");
			sqlStr.append("WHERE  ");
			sqlStr.append("msg.record_status = 'A' ");
			sqlStr.append("AND ins.record_status = 'A' ");
			sqlStr.append("AND ins.MSG_ID_OID = msg.OBJID  ");
			sqlStr.append("AND ins.ADD_DEF_CODE_OID =  secAddDef.OBJID ");
			sqlStr.append("AND ins.FROM_MBR_ID_OID = mem1.OBJID(+)  ");
			sqlStr.append("AND ins.TO_MBR_ID_OID = mem2.OBJID(+) ");
			sqlStr.append("AND ins.FROM_MBR_ID_OID = acc1.MBR_ID_OID(+) ");
			sqlStr.append("AND ins.FROM_CSD_ACC_ID_OID = acc1.CSD_ACC_ID_OID(+) ");
			sqlStr.append("AND ins.INST_CODE_OID = insCode.OBJID ");
			sqlStr.append("AND ins.ISIN_MIC_OID = isinMics.OBJID ");
			sqlStr.append("AND isinMics.ISIN_OID = isin.OBJID ");
			sqlStr.append("AND isinMics.MIC_OID = mic.OBJID ");
			sqlStr.append("AND ins.FROM_SUB_ACC_CODE_OID = sub1.OBJID ");
			sqlStr.append("AND ins.TO_SUB_ACC_CODE_OID = sub2.OBJID ");
			sqlStr.append("AND ins.TO_MBR_ID_OID = acc2.MBR_ID_OID(+) ");
			sqlStr.append("AND ins.TO_CSD_ACC_ID_OID = acc2.CSD_ACC_ID_OID(+) ");
			sqlStr.append("AND ins.inst_stat in ('BB','BH','GO', 'BK', 'SB', 'ST', 'TB')  ");

			if (!inBag.get("MKK_OR_TALIMAT_TO_ACCOUNT").toString().equals("")) {
				sqlStr.append("AND acc2.MBR_ACC_NO=? ");
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MKK_OR_TALIMAT_TO_ACCOUNT").toString());
			}
			if (!inBag.get("MKK_OR_TALIMAT_FROM_ACCOUNT").toString().equals("")) {
				sqlStr.append("AND acc1.MBR_ACC_NO=? ");
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MKK_OR_TALIMAT_FROM_ACCOUNT").toString());
			}
			if (!inBag.get("MKK_OR_TALIMAT_DATE").toString().equals("")) {
				sqlStr.append("AND msg.RECEIVED_DATE = TO_DATE( ? ,'YYYYMMDD') ");
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MKK_OR_TALIMAT_DATE").toString());
			}
			if (!inBag.get("MKK_OR_TALIMAT_ID").toString().equals("")) {
				sqlStr.append("AND ins.INST_ID=? ");
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MKK_OR_TALIMAT_ID").toString());
			}
			if (!inBag.get("MKK_OR_TALIMAT_SEQ").toString().equals("")) {
				sqlStr.append("AND ins.INST_SEQ_NO=? ");
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MKK_OR_TALIMAT_SEQ").toString());
			}
			if (!inBag.get("MKK_OR_TALIMAT_STAT").toString().equals("")) {
				sqlStr.append("AND ins.INST_STAT=? ");
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MKK_OR_TALIMAT_STAT").toString());
			}
			if (!inBag.get("MKK_OR_TALIMAT_KODU").toString().equals("")) {
				sqlStr.append("AND insCode.INST_CODE=? ");
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MKK_OR_TALIMAT_KODU").toString());
			}
			if (!inBag.get("MKK_OR_TALIMAT_FROM_MEMBER").toString().equals("")) {
				sqlStr.append("AND mem1.MBR_ID=? ");
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MKK_OR_TALIMAT_FROM_MEMBER").toString());
			}
			if (!inBag.get("MKK_OR_TALIMAT_TO_MEMBER").toString().equals("")) {
				sqlStr.append("AND mem2.MBR_ID=? ");
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MKK_OR_TALIMAT_TO_MEMBER").toString());
			}
			if (!inBag.get("MKK_OR_TALIMAT_FROM_SUB").toString().equals("")) {
				sqlStr.append("AND sub1.SUB_ACC_CODE=? ");
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MKK_OR_TALIMAT_FROM_SUB").toString());
			}
			if (!inBag.get("MKK_OR_TALIMAT_TO_SUB").toString().equals("")) {
				sqlStr.append("AND sub2.SUB_ACC_CODE=? ");
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MKK_OR_TALIMAT_TO_SUB").toString());
			}
			if (!inBag.get("MKK_OR_TALIMAT_MIC").toString().equals("")) {
				sqlStr.append("AND mic.MIC=? ");
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MKK_OR_TALIMAT_MIC").toString());
			}
			if (!inBag.get("MKK_OR_TALIMAT_ISIN").toString().equals("")) {
				sqlStr.append("AND isin.ISIN=? ");
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MKK_OR_TALIMAT_ISIN").toString());
			}
			if (!inBag.get("MKK_OR_TALIMAT_MSG_ID").toString().equals("")) {
				sqlStr.append("AND msg.message_id=? ");
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MKK_OR_TALIMAT_MSG_ID").toString());
			}
			if (!inBag.get("MKK_OR_TALIMAT_MSG_SEQ_NO").toString().equals("")) {
				sqlStr.append("AND ins.msg_seq_no=? ");
				sqlSp.put("PARAMS", index++, "-1", inBag.get("MKK_OR_TALIMAT_MSG_SEQ_NO").toString());
			}

			sqlStr.append("ORDER BY ins.INST_DATE ASC,ins.INST_ID ASC,ins.INST_SEQ_NO ASC	 ");

			sqlSp.put("SQL_STR", sqlStr.toString());
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = JdbcUtil.prepareStatement(conn, sqlSp);
			result = pstmt.executeQuery();
			index = 0;

			while (result.next()) {
				outBag.put("LIST", index, "MKK_OR_TALIMAT_TARIHI", result.getString(1));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_ID", result.getString(2));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_SEQ_NO", result.getString(3));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_KODU", result.getString(4));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_STATUS", result.getString(5));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_FROM_MEMBER", result.getString(6));
				outBag.put("LIST", index, "MKK_OT_TALIMAT_FROM_ACCOUNT", result.getString(7));
				outBag.put("LIST", index, "MKK_OT_TALIMAT_FROM_SUBACCOUNT", result.getString(8));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_TO_MEMBER", result.getString(9));
				outBag.put("LIST", index, "MKK_OT_TALIMAT_TO_ACCOUNT", result.getString(10));
				outBag.put("LIST", index, "MKK_OT_TALIMAT_TO_SUBACCOUNT", result.getString(11));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_MIC", result.getString(12));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_ISIN", result.getString(13));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_EK", result.getString(14));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_TOPLAM", result.getString(15));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_KALAN", result.getString(16));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_BASLANGIC", result.getString(17));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_START_TIME", result.getString(18));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_BITIS", result.getString(19));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_END_TIME", result.getString(20));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_ACIKLAMA", result.getString(21));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_ONCELIK", result.getString(22));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_OID", result.getString(23));
				outBag.put("LIST", index, "MKK_OR_TALIMAT_MESSAGE_ID", result.getString(24));
				outBag.put("LIST", index++, "MKK_OR_TALIMAT_MESSAGE_SEQ_NO", result.getString(25));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return outBag;

	}// end of method

	@AuroraService(serviceName = AuroraServiceEnum.MKK_CREATE_BALANCE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_CREATE_BALANCE)
	public static CSBag createBalanceCSV(CSBag bag) throws CSException, KSPException {
		// PARSE CSV
		CsvReader csv = CsvReader.parse(bag.get("CSV").toString());

		try {
			while (csv.readRecord()) {

				if (csv.getValues().length < 7) {
					ExceptionHandler.throwCSException("CSV parametreleri eksik. (" + (csv.getCurrentRecord() + 1) + ". satır)");
				}
				CSBag inBag = new CSBag();
				inBag.put("FROM_MEMBER", csv.get(0));
				inBag.put("TO_MEMBER", csv.get(0));

				inBag.put("FROM_ACCOUNT", csv.get(1));
				inBag.put("TO_ACCOUNT", csv.get(1));

				inBag.put("FROM_ISIN", csv.get(2));
				inBag.put("TO_ISIN", csv.get(2));

				inBag.put("SUB_ACCOUNT", csv.get(3));
				inBag.put("MIC", csv.get(4));
				inBag.put("EK_TANIM", csv.get(5));
				inBag.put("AMOUNT", csv.get(6));

				createBalance(inBag);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}

		CSBag outBag = new CSBag();
		createScreenMessage(outBag, "Bakiyeler Başarı ile Güncellendi");

		return outBag;
	}

	/**
	 * Genel Bakiye Yaratmak İçin Kullanılan Servistir. Service: MKK_CREATE_BALANCE
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_CREATE_BALANCE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_CREATE_BALANCE)
	public static CSBag createBalance(CSBag inBag) throws CSException, KSPException {

		if (inBag.existsBagKey(PARAM_KEY_CSV))
			return createBalanceCSV(inBag);

		CSBag outBag = new CSBag();
		
		try {
			Session session = HibernateUtil.getSession();

			String fromMember  = inBag.get(PARAM_KEY_FROM_MEMBER).toString();
			String toMember    = inBag.get(PARAM_KEY_TO_MEMBER).toString();
			String fromAccount = inBag.get(PARAM_KEY_FROM_ACCOUNT).toString();
			String toAccount   = inBag.get(PARAM_KEY_TO_ACCOUNT).toString();
			String fromIsin    = inBag.get(PARAM_KEY_FROM_ISIN).toString();
			String toIsin      = inBag.get(PARAM_KEY_TO_ISIN).toString();
			String subAccount  = inBag.get(PARAM_KEY_SUB_ACCOUNT).toString();
			String mic         = inBag.get(PARAM_KEY_MIC).toString();
			String ekTanim     = inBag.get(PARAM_KEY_EK_TANIM).toString();
			String balance     = inBag.get(PARAM_KEY_AMOUNT).toString();

			String micObjid = getMicObjid(mic);

			SecAdditionalDef secAddDef = getSecAdditionalDef(ekTanim);

			SubAccount subAccountIn = getSubAccount(subAccount);

			SP multipleBalanceLogSP = new SP();
			
			Query<AccsInMbr> accsInMbrQuery = session.createQuery("select accInMbr from AccsInMbr accInMbr where accInMbr.memberByMbrIdOid.objid =:objid and accInMbr.mbrAccNo between :fromAccount and :toAccount");
			accsInMbrQuery.setParameter("fromAccount", fromAccount);
			accsInMbrQuery.setParameter("toAccount", toAccount);

			Query<Isin> isinQuery = session.createQuery("select isin from Isin isin where isin.isin between :fromIsin and :toIsin");
			isinQuery.setParameter("fromIsin", fromIsin);
			isinQuery.setParameter("toIsin", toIsin);
			
			Query<IsinsMic> isinsMicQuery = session.createQuery("select isinMic from IsinsMic isinMic where isinMic.isin.objid = :objid and isinMic.mic.objid = :micObjid");
			isinsMicQuery.setParameter("micObjid", micObjid);
			
			Query<Member> memberQuery = session.createQuery("select mbr from Member mbr where mbr.mbrId between :fromMember and :toMember");
			memberQuery.setParameter("fromMember", fromMember);
			memberQuery.setParameter("toMember", toMember);
			
			List<Member> memberList = memberQuery.list();
			
			if (!memberList.isEmpty()) {
				for (Member member : memberList) {

					accsInMbrQuery.setParameter(QUERY_PARAM_OBJID, member.getObjid());

					List<AccsInMbr> accsInMbrList = accsInMbrQuery.list();

					if (!accsInMbrList.isEmpty()) {
						for (AccsInMbr accsInMbr : accsInMbrList) {
	
							List<Isin> isinList = isinQuery.list();
	
							if (!isinList.isEmpty()) {
								for (Isin isin : isinList) {
									
									isinsMicQuery.setParameter(QUERY_PARAM_OBJID, isin.getObjid());
		
									List<IsinsMic> isinsMicList = isinsMicQuery.list();
		
									if (!isinsMicList.isEmpty()) {
										for (IsinsMic isinMic : isinsMicList) {
			
											Account account = accsInMbr.getAccount();
			
											String mbrIdOid = BalanceUtil.getAccount(account.getObjid()).getAsString(PARAM_KEY_MEMBER_ID_OID);
			
											SP updateBalance = new SP();
											updateBalance.put(PARAM_KEY_MKK_INST_ACC_OID,          account.getObjid());
											updateBalance.put(PARAM_KEY_MKK_INST_SUB_ACC_OID,      subAccountIn.getObjid());
											updateBalance.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, secAddDef.getObjid());
											updateBalance.put(PARAM_KEY_MKK_INST_ISINS_MIC_OID,    isinMic.getObjid());
											updateBalance.put(PARAM_KEY_MKK_INST_BALANCE,          balance);
											updateBalance.put(PARAM_KEY_MKK_INST_SET_BALANCE,      "");
											updateBalance.put(PARAM_KEY_MKK_INST_MBR_ID_OID,       mbrIdOid);
											updateBalance.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE);
			
											SP balanceOutSP = ServiceExecuter.execute(updateBalance);
			
											HibernateUtil.evict(account);
											HibernateUtil.evict(isinMic);
			
											multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY,
											        multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY),
											        KSPConstants.BALANCE_LOG_SP_KEY,
											        balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
										}
									}
									HibernateUtil.evict(isin);
								}
							}
							HibernateUtil.evict(accsInMbr);
						}
					}
					HibernateUtil.evict(member);
				}
			}

			if (!multipleBalanceLogSP.isEmpty()) {
				multipleBalanceLogSP.setServiceName(MksServiceEnum.INST_ADD_MULTIPLE_BALANCE_LOG);

				ServiceExecuter.execute(multipleBalanceLogSP);
			}
			
			createScreenMessage(outBag, "Bakiyeler Başarı ile Güncellendi");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}


	/**
	 * Talimat İle İlgili Bilgilerin Detay Görüntüsünü Verir.
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OR16_SHOW_TALIMAT_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_OR16_SHOW_TALIMAT_INFO)
	public static CSBag showInstructionInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
	
		try {
			SP tempSp = new SP(); 
			
			Session session = HibernateUtil.getSession();
			
			String talimatOid = inBag.get("MKK_OR_TALIMAT_OID").toString();
			
			Instruction instruction  = session.get(Instruction.class, talimatOid);

		    outBag.put("MKK_OR_VALOR_TARIHI",   instruction.getVlStartDate());
		    outBag.put("MKK_OR_END_TARIHI",     instruction.getVlEndDate());
		    outBag.put("MKK_OR_TALIMAT_ID",     String.valueOf(instruction.getInstId()));
		    outBag.put("MKK_OR_TALIMAT_SEQ",    Long.toString(instruction.getInstSeqNo()));
		    outBag.put("MKK_OR_TALIMAT_STATUS", instruction.getInstStat());

		    if (instruction.getPriority() != null)
		    	outBag.put("MKK_OR_TALIMAT_ONCELIK", String.valueOf(instruction.getPriority()));
            
		    InstructionCode instCode = session.get(InstructionCode.class, instruction.getInstCodeOid());
            
		    if (instCode != null) {
		    	outBag.put("MKK_OR_TALIMAT_KODU",     instCode.getInstCode());
		    	outBag.put("MKK_OR_TALIMAT_ACIKLAMA", instCode.getInstCodeDesc());
		    }

		    String fromMemberOid  = instruction.getMemberByFromMbrIdOid();
		    String toMemberOid    = instruction.getMemberByToMbrIdOid();
		    String fromAccountOid = instruction.getAccountByFromCsdAccIdOid();
		    String toAccountOid   = instruction.getAccountByToCsdAccIdOid();
		    String fromSubOid     = instruction.getSubAccountByFromSubAccCodeOid();
		    String toSubOid       = instruction.getSubAccountByToSubAccCodeOid();
		    String isinMicOid     = instruction.getIsinsMicOid();
		    String addDefOid      = instruction.getAddDefCodeOid();

		    if (fromMemberOid != null) {
		    	tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		    	tempSp.put(PARAM_KEY_OID, fromMemberOid);
		    	
		    	tempSp = ServiceExecuter.execute(tempSp);
		    	
		    	if (!tempSp.isEmpty())
		    		outBag.put("MKK_OR_SENDER", tempSp.get(PARAM_KEY_MBR_ID).toString());
		    }
            
		    if (toMemberOid != null) {
		    	tempSp = new SP();
		    	tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		    	tempSp.put(PARAM_KEY_OID, toMemberOid);
		    	
		    	tempSp = ServiceExecuter.execute(tempSp);
		    	
		    if (!tempSp.isEmpty())
		    	outBag.put("MKK_OR_RECEIVER", tempSp.get(PARAM_KEY_MBR_ID).toString());
		    }

		    if (fromAccountOid != null) {
		    	tempSp = new SP();
		    	tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		    	tempSp.put(PARAM_KEY_OID, fromAccountOid);
		    	
		    	tempSp = ServiceExecuter.execute(tempSp);
		    	
		    	if (!tempSp.isEmpty())
		    		outBag.put("MKK_OR_SENDER_ACCOUNT", tempSp.get(PARAM_KEY_ACC_NO).toString());
		    }

		    if (toAccountOid != null) {
		    	tempSp = new SP();
		    	tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		    	tempSp.put(PARAM_KEY_OID, toAccountOid);
		    	
		    	tempSp = ServiceExecuter.execute(tempSp);
		    	
		    	if (!tempSp.isEmpty())
		    		outBag.put("MKK_OR_RECEIVER_ACCOUNT", tempSp.get(PARAM_KEY_ACC_NO).toString());
		    }

		    if (fromSubOid != null) {
			   	tempSp = new SP();
			   	tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
			   	tempSp.put(QUERY_PARAM_SUB_ACC_OID, fromSubOid);
			   	
			   	tempSp = ServiceExecuter.execute(tempSp);
			   	
			   	if (!tempSp.isEmpty())
			   		outBag.put("MKK_OR_SENDER_SUB_ACCOUNT", tempSp.get(QUERY_PARAM_SUB_ACC_CODE).toString());
		    }
           
		    if (toSubOid != null) {
		    	tempSp = new SP();
		    	tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
		    	tempSp.put(QUERY_PARAM_SUB_ACC_OID, toSubOid);
		    	
		    	tempSp = ServiceExecuter.execute(tempSp);
		    	
		    	if (!tempSp.isEmpty())
		    		outBag.put("MKK_OR_RECEIVER_SUB_ACCOUNT", tempSp.get(QUERY_PARAM_SUB_ACC_CODE).toString());
		    }

			if (isinMicOid != null) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				tempSp.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
				
				tempSp = ServiceExecuter.execute(tempSp);
				
				if (!tempSp.isEmpty()) {
					outBag.put("MKK_OR_MIC",  tempSp.get(PARAM_KEY_MIC).toString());
					outBag.put("MKK_OR_ISIN", tempSp.get(PARAM_KEY_ISIN).toString());
				}
			}

			if (addDefOid != null) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				tempSp.put(PARAM_KEY_ADD_DEF_OID, addDefOid);
				
				tempSp = ServiceExecuter.execute(tempSp);
				
				if (!tempSp.isEmpty()) {
					outBag.put("MKK_OR_EKTANIM", tempSp.get(PARAM_KEY_ADD_DEF_CODE).toString());
				}
			}

			BigDecimal total  = instruction.getAmount();
			BigDecimal remain = instruction.getRemainder();
			BigDecimal exec   = total.subtract(remain);

			outBag.put("MKK_OR_TOTAL",  total.toString());
			outBag.put("MKK_OR_REMAIN", remain.toString());
			outBag.put("MKK_OR_EXEC",   exec.toString());
			
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;

	}

	public static String getMicObjid(String mic) throws KSPException, CSException {
		SP spIn = new SP();

		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
		spIn.put(PARAM_KEY_MIC, mic);

		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey(PARAM_KEY_MIC_OID))
			return spOut.getAsString(PARAM_KEY_MIC_OID);
		else
			ExceptionHandler.throwCSException("Böyle Bir Mic Kodu Bulunamadı");
		return null;
	}
	
	
	@SuppressWarnings("unchecked")
	public static SecAdditionalDef getSecAdditionalDef(String secAddDefCode) throws KSPException, DaoException {
		Session session = HibernateUtil.getSession();

		Query<SecAdditionalDef> secAdditionalDefQuery = session.createQuery("select secAddDef from SecAdditionalDef secAddDef  where secAddDef.addDefCode =:addDefCode");
		secAdditionalDefQuery.setParameter(QUERY_PARAM_ADD_DEF_CODE, secAddDefCode);
		
		List<SecAdditionalDef> secAddDefList = secAdditionalDefQuery.list();

		if (secAddDefList.isEmpty())
			throw new KSPException("Böyle Bir Ek Tanım Kodu Bulunamadı");

		return secAddDefList.get(0);
	}
	
	@SuppressWarnings("unchecked")
	public static SubAccount getSubAccount(String subAccount) throws DaoException, CSException {
		Session session = HibernateUtil.getSession();

		Query<SubAccount> subAccountQuery = session.createQuery("select subAcc from SubAccount subAcc where subAcc.subAccCode =:subAccCode");
		subAccountQuery.setParameter(QUERY_PARAM_SUB_ACC_CODE, subAccount);
		
		List<SubAccount> subAccountList = subAccountQuery.list();

		if (subAccountList.isEmpty())
			ExceptionHandler.throwCSException("Böyle Bir Alt Hesap Bulunamadı");

		if (subAccount.equals(KSPConstants.HACZ) || subAccount.equals(KSPConstants.REHIN_VERILEN_KIYMETLER) || subAccount.equals(KSPConstants.REHIN_ALINAN_KIYMETLER))
			ExceptionHandler.throwCSException("Böyle Bir Alt Hesap Türü İçin Bakiye Yüklemesi Yapılamaz");

		return subAccountList.get(0);
	}
}