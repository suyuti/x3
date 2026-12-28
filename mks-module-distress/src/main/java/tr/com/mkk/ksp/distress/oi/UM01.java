package tr.com.mkk.ksp.distress.oi;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALUE;

@Component(name = MksComponent.Online_Integration)
public class UM01 {

	/**
	 * <b>Servis adi:</b>OI_GET_ACCOUNT_INFO_LIST <br>
	 * <b>Amac: </b>MASAK Hesap Sorgulama Servisi <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>IDENTITY_NUMBER/TAX_IDENTITY_NO <br>
	 * <b>Output:</b>ACCOUNT_INFO_LIST
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_GET_ACCOUNT_INFO_LIST)
	public SP getAccountListForMASAK(SP spBag) {
		Session session = null;
		SP oBag = new SP();
		try {
			session = HibernateUtil.getSession();
			String investorOid = null;
			SP spTempInput;
			SP spTempOutput;

			oBag.put("MESSAGE_ID", spBag.getAsString("MESSAGE_ID"));

			// Yatırımcının TC/Yabancı Kimlik Numarası
			if (spBag.existsAndNotBlank("IDENTITY_NUMBER")) {
				spTempInput = new SP();
				spTempInput.put("MERNIS", spBag.get("IDENTITY_NUMBER"));
				spTempInput.put("INV_STAT", InvestorUtil.HEPSI);

				spTempOutput = InvestorUtil.getInvestorByMernis(spTempInput);
				if (spTempOutput.existsAndNotBlank("INV_OID"))
					investorOid = spTempOutput.getAsString("INV_OID");
				else
					throw new KSPException(ErrorConstants.TM926_errorCode, "Bu TCKN/YKN veya VKN'ya ait yatırımcı bulunmamaktadır.");

			} // Yatırımcının Vergi Kimlik Numarası
			else if (spBag.existsAndNotBlank("TAX_IDENTITY_NO")) {
				spTempInput = new SP();
				spTempInput.put("TAX_NO", spBag.get("TAX_IDENTITY_NO"));
				spTempInput.put("INV_STAT", InvestorUtil.HEPSI);

				spTempOutput = InvestorUtil.getInvestorByTaxNo(spTempInput);
				if (spTempOutput.existsAndNotBlank("INV_OID"))
					investorOid = spTempOutput.getAsString("INV_OID");
				else
					throw new KSPException(ErrorConstants.TM926_errorCode, "Bu TCKN/YKN veya VKN'ya ait yatırımcı bulunmamaktadır.");
			}
			else
				throw new KSPException(ErrorConstants.TM927_errorCode, "TCKN/YKN veya VKN alanlarından en az ve sadece biri dolu olmalıdır.");

			Query<AccsInMbr> query = session.createQuery(
			        "select aim from AccountIdentity ai,AccsInMbr aim where ai.account=aim.account and ai.investor.objid = :investorOid");
			query.setParameter("investorOid", investorOid);

			List<AccsInMbr> list = query.list();
			if (list.size() == 0)
				throw new KSPException(ErrorConstants.TH972_errorCode, "Bu TCKN/YKN veya VKN için MKS'de tanımlı bir hesap yoktur.");

			int index = 0;
			for (AccsInMbr accsInMbr : list) {
				oBag.put("ACCOUNT_INFO_LIST", index, "MEMBER_CODE", accsInMbr.getMemberByMbrIdOid().getMbrId());
				oBag.put("ACCOUNT_INFO_LIST", index, "MEMBER_TITLE", accsInMbr.getMemberByMbrIdOid().getTitle());
				oBag.put("ACCOUNT_INFO_LIST", index, "ACCOUNT_NUMBER", accsInMbr.getMbrAccNo());
				
				oBag.put("ACCOUNT_INFO_LIST", index, "HESAP_DURUMU", accsInMbr.getAccount().getAccOpStat());
				oBag.put("ACCOUNT_INFO_LIST", index, "ORTAK_HESAP", getPartnerPct(accsInMbr).equals("100") ? "N": "Y");
				oBag.put("ACCOUNT_INFO_LIST", index, "ORTAKLIK_PAYI", getPartnerPct(accsInMbr));
				oBag.put("ACCOUNT_INFO_LIST", index, "HESAP_ACILIS_TARIHI", accsInMbr.getAccount().getOpeningDate());
				oBag.put("ACCOUNT_INFO_LIST", index, "HESAP_KAPANIS_TARIHI", accsInMbr.getAccount().getClosingDate());
				oBag.put("ACCOUNT_INFO_LIST", index, "MKK_SICIL_NUMARASI", spTempOutput.getAsString("REG_NO"));
				oBag.put("ACCOUNT_INFO_LIST", index, "ARACI_KURUM_VERGI_NUMARASI", spTempOutput.getAsString("TAX_NO"));

				index++;
			}

			oBag.put("RETURN_CODE", ErrorConstants._0000_errorCode);
			oBag.put("RETURN_DESC", "İşlem Başarılı");

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			oBag.put("RETURN_CODE", new KSPException(e).getCode());
			oBag.put("RETURN_DESC", new KSPException(e).getMessage());
		}
		finally {

		}

		return oBag;
	}

	/**
	 * OI_REPORT_FOR_MASAK
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_REPORT_FOR_MASAK)
	public SP oiReportForMasak(SP spin) throws KSPException {
		SP spout = new SP();
		String senderReference = "";
		String senderMember = "";
		String memberCode = "", accountNumber = "", reportStartDate = "", reportEndDate = "";
		Session session = null;
		ResultSet result = null;
		PreparedStatement pstat = null;
		Connection conn = null;

		try {

			session = HibernateUtil.getSession();

			Message message = session.get(Message.class, spin.getAsString("MESSAGE_OID"));

			if (spin.existsAndNotEmpty("SENDER_MEMBER"))
				senderMember = spin.getAsString("SENDER_MEMBER");
			if (spin.existsAndNotEmpty("SENDER_REFERENCE"))
				senderReference = spin.getAsString("SENDER_REFERENCE");

			if (spin.existsAndNotEmpty("memberCode"))
				memberCode = spin.getAsString("memberCode");
			if (spin.existsAndNotEmpty("accountNumber"))
				accountNumber = spin.getAsString("accountNumber");
			if (spin.existsAndNotEmpty("reportStartDate"))
				reportStartDate = spin.getAsString("reportStartDate");
			if (spin.existsAndNotEmpty("reportEndDate"))
				reportEndDate = spin.getAsString("reportEndDate");

			Member member = AccountUtil.getMember(memberCode);
			if (null == member)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.", new String[] { memberCode });

			SP spTemp = new SP();
			spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			spTemp.put("MEMBER_ID", memberCode);
			spTemp.put("ACC_NO", accountNumber);
			spTemp = ServiceExecuter.execute(spTemp);
			if (!spTemp.existsKey("ACC_OID"))
				throw new KSPException(ErrorConstants.TM114_errorCode, "Hesap No üyede açılmış olmalıdır.");

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(reportStartDate), new MKKDateTime(reportEndDate)))
				throw new KSPException(ErrorConstants.GE062_errorCode, "Başlangıç Tarihi, Bitiş Tarihinden küçük olmalıdır.");

			conn = JdbcUtil.getConnection(KSPConstants.VERADS);
			pstat = conn.prepareStatement(getMasakReportSQL());

			pstat.setString(1, reportStartDate);
			pstat.setString(2, reportEndDate);
			pstat.setString(3, reportStartDate);
			pstat.setString(4, reportEndDate);
			pstat.setString(5, memberCode);
			pstat.setString(6, accountNumber);
			pstat.setString(7, MKKDateTimeUtil.addDays(new MKKDateTime(reportStartDate), -1).toString());

			result = pstat.executeQuery();
			result.setFetchSize(0);

			SP accBalanceSP = null;
			SP accBalanceDetailSP = null;
			SP transactionsDetailSP = null;
			SP investorSP = null;

			HashMap<String, SP> accBalanceMap = new HashMap<String, SP>();
			HashMap<String, SP> accBalanceDetailMap = new HashMap<String, SP>();
			HashMap<String, SP> transactionsDetailMap = new HashMap<String, SP>();

			spout.put("reportStartDate", reportStartDate);
			spout.put("reportEndDate", reportEndDate);
			spout.put("memberCode", memberCode);
			spout.put("memberTitle", member.getTitle());
			spout.put("accountNumber", accountNumber);

			spout.put("messageId", message.getMessageId());
			spout.put("recieverMember", spin.getAsString("RECEIVER"));
			spout.put("mkkSenderReference", message.getSenderReference());
			spout.put("RETURN_CODE", new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getErrorCode());
			spout.put("RETURN_DESC", new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getErrorDesc());
			spout.put("SenderReference", senderReference);
			spout.put("SENDER_MEMBER", senderMember);

			int uniqueCounter = 0;
			while (result.next()) {
				if (!accBalanceMap.containsKey(result.getString("SUB_ACC_CODE"))) {
					accBalanceSP = new SP();
					accBalanceSP.put("subAccNo", StringUtils.isNotBlank(result.getString("SUB_ACC_CODE")) ? result.getString("SUB_ACC_CODE") : "");
					accBalanceMap.put(result.getString("SUB_ACC_CODE"), accBalanceSP);
				}

				if (!accBalanceDetailMap
				        .containsKey(result.getString("SUB_ACC_CODE") + "#" + result.getString("ISIN") + "#" + result.getString("ADD_DEF_CODE"))) {

					accBalanceDetailSP = new SP();
					accBalanceDetailSP.put("isin", StringUtils.isNotBlank(result.getString("ISIN")) ? result.getString("ISIN") : "");
					accBalanceDetailSP.put("isinDesc", StringUtils.isNotBlank(result.getString("ISIN_DESC")) ? result.getString("ISIN_DESC") : "");
					accBalanceDetailSP.put("exchCode", StringUtils.isNotBlank(result.getString("EXCH_CODE")) ? result.getString("EXCH_CODE") : "");
					accBalanceDetailSP.put("groupCode", StringUtils.isNotBlank(result.getString("GROUP_CODE")) ? result.getString("GROUP_CODE") : "");
					accBalanceDetailSP.put("secAddDefCode",
					        StringUtils.isNotBlank(result.getString("ADD_DEF_CODE")) ? result.getString("ADD_DEF_CODE") : "");
					accBalanceDetailSP.put("prevDayBalance", result.getBigDecimal("BEGINNING_BALANCE"));

					accBalanceDetailMap.put(
					        result.getString("SUB_ACC_CODE") + "#" + result.getString("ISIN") + "#" + result.getString("ADD_DEF_CODE"),
					        accBalanceDetailSP);
				}

				if (!transactionsDetailMap.containsKey(result.getString("SUB_ACC_CODE") + "#" + result.getString("ISIN") + "#"
				        + result.getString("ADD_DEF_CODE") + "#" + uniqueCounter)) {

					transactionsDetailSP = new SP();
					transactionsDetailSP.put("transDate",
					        StringUtils.isNotBlank(result.getString("TRANSACTION_DATE")) ? result.getString("TRANSACTION_DATE") : "");
					transactionsDetailSP.put("transTime",
					        StringUtils.isNotBlank(result.getString("TRANSACTION_TIME")) ? result.getString("TRANSACTION_TIME") : "");
					transactionsDetailSP.put("sendRcvFlag",
					        StringUtils.isNotBlank(result.getString("TRANS_DIRECTION_01")) ? result.getString("TRANS_DIRECTION_01") : "");
					transactionsDetailSP.put("transMbrCode",
					        StringUtils.isNotBlank(result.getString("OTHER_MBR_ID")) ? result.getString("OTHER_MBR_ID") : "");
					transactionsDetailSP.put("transAccNo",
					        StringUtils.isNotBlank(result.getString("OTHER_MBR_ACC_NO")) ? result.getString("OTHER_MBR_ACC_NO") : "");
					transactionsDetailSP.put("amount", result.getBigDecimal("TRANS_AMOUNT"));
					transactionsDetailSP.put("endingBalance",
					        StringUtils.isNotBlank(result.getString("BALANCE_AFTER_TRANS")) ? result.getString("BALANCE_AFTER_TRANS") : "");
					transactionsDetailSP.put("price",
							        StringUtils.isNotBlank(result.getString("CLOSING_PRICE")) ? result.getString("CLOSING_PRICE") : "");

					transactionsDetailMap.put(result.getString("SUB_ACC_CODE") + "#" + result.getString("ISIN") + "#"
					        + result.getString("ADD_DEF_CODE") + "#" + uniqueCounter, transactionsDetailSP);
				}

				SP tempSP = transactionsDetailMap.get(result.getString("SUB_ACC_CODE") + "#" + result.getString("ISIN") + "#"
				        + result.getString("ADD_DEF_CODE") + "#" + uniqueCounter);

				investorSP = new SP();
				investorSP.put("invName", StringUtils.isNotBlank(result.getString("NAME_LAST_NAME")) ? result.getString("NAME_LAST_NAME") : "");
				investorSP.put("identityNumber", StringUtils.isNotBlank(result.getString("MERNIS")) ? result.getString("MERNIS") : "");
				boolean isInvestorExist = false;
				for (int s = 0; s < tempSP.getSize("INVESTORS"); s++) {
					if (StringUtils.contains(tempSP.getAsString("INVESTORS", s, ""),
					        ">" + (StringUtils.isNotBlank(result.getString("MERNIS")) ? result.getString("MERNIS") : "") + "<")) {
						isInvestorExist = true;
						break;
					}
				}
				if (!isInvestorExist)
					if( spin.getAsStringNotFound(PARAM_KEY_API_TYPE).equals(BaseConstants.REST_API_TYPE)) {
						tempSP.put("INVESTORS", tempSP.getSize("INVESTORS"), PARAM_KEY_VALUE, investorSP);
					} else {
						tempSP.put("INVESTORS", tempSP.getSize("INVESTORS"), "", investorSP.exposeAsXML());
					}
					

				uniqueCounter++;

				if (uniqueCounter > Integer.parseInt((CacheUtil.getGeneralParamByKeyCode("MASAK_MAX_REPORT_COUNT", "10000")).getKeyValue())) {
					// fazla kayıt
					spout.put("RETURN_CODE", ErrorConstants.TM012_errorCode);
					spout.put("RETURN_DESC", new ErrorCodeModel().findByErrorCode(ErrorConstants.TM012_errorCode).getErrorDesc());
					return spout;
				}
			}

			if (uniqueCounter == 0) {
				// kayıt bulunamadı
				spout.put("RETURN_CODE", ErrorConstants.TM011_errorCode);
				spout.put("RETURN_DESC", new ErrorCodeModel().findByErrorCode(ErrorConstants.TM011_errorCode).getErrorDesc());
				return spout;
			}

			for (Entry<String, SP> transactionsDetail : transactionsDetailMap.entrySet()) {
				String[] transactionsDetailKey = transactionsDetail.getKey().split("#");
				String newKey = "";
				String[] keys = new String[transactionsDetailKey.length - 1];
				for (int j = 0; j < transactionsDetailKey.length - 1; j++) {
					keys[j] = transactionsDetailKey[j];
				}
				newKey = StringUtils.join(keys, "#");
				newKey = StringUtils.removeEnd(newKey, "#");
				if (accBalanceDetailMap.containsKey(newKey)) {
					SP tempSP = (SP) accBalanceDetailMap.get(newKey);
					String xml = StringUtils.replace(transactionsDetail.getValue().exposeAsXML(), "&lt;", "<");
					xml = StringUtils.replace(xml, "<?xml version=\"1.0\" encoding=\"UTF-8\"?>", "");
					if( spin.getAsStringNotFound(PARAM_KEY_API_TYPE).equals(BaseConstants.REST_API_TYPE)) {
						tempSP.put("TRANSACTION_DETAILS", tempSP.getSize("TRANSACTION_DETAILS"), PARAM_KEY_VALUE, transactionsDetail.getValue());	
					} else {
						tempSP.put("TRANSACTION_DETAILS", tempSP.getSize("TRANSACTION_DETAILS"), "", xml);
					}
					
				}
				else {
					MkkLogger.log(MkkLevel.WARN, "OI_REPORT_FOR_MASAK IllegalIdentifierException for transactionsDetail : Parent bulunamadi...!");
				}
			}

			for (Entry<String, SP> accBalanceDetail : accBalanceDetailMap.entrySet()) {
				String[] accBalanceDetailKey = accBalanceDetail.getKey().split("#");
				String newKey = "";
				String[] keys = new String[accBalanceDetailKey.length - 2];
				for (int j = 0; j < accBalanceDetailKey.length - 2; j++) {
					keys[j] = accBalanceDetailKey[j];
				}
				newKey = StringUtils.join(keys, "#");
				newKey = StringUtils.removeEnd(newKey, "#");
				if (accBalanceMap.containsKey(newKey)) {
					SP tempSP = (SP) accBalanceMap.get(newKey);
					String xml = StringUtils.replace(accBalanceDetail.getValue().exposeAsXML(), "&lt;", "<");
					xml = StringUtils.replace(xml, "<?xml version=\"1.0\" encoding=\"UTF-8\"?>", "");
					if( spin.getAsStringNotFound(PARAM_KEY_API_TYPE).equals(BaseConstants.REST_API_TYPE)) {
						tempSP.put("ACC_BALANCE_DETAILS", tempSP.getSize("ACC_BALANCE_DETAILS"), PARAM_KEY_VALUE, accBalanceDetail.getValue());
					} else {
						tempSP.put("ACC_BALANCE_DETAILS", tempSP.getSize("ACC_BALANCE_DETAILS"), "", xml);
					}
					
				}
				else {
					MkkLogger.log(MkkLevel.WARN, "OI_REPORT_FOR_MASAK IllegalIdentifierException for accBalanceDetail : Parent bulunamadi...!");
				}
			}

			int index = 0;
			for (Entry<String, SP> accBalance : accBalanceMap.entrySet()) {
				String xml = StringUtils.replace(accBalance.getValue().exposeAsXML(), "&lt;", "<");
				xml = StringUtils.replace(xml, "<?xml version=\"1.0\" encoding=\"UTF-8\"?>", "");
				if( spin.getAsStringNotFound(PARAM_KEY_API_TYPE).equals(BaseConstants.REST_API_TYPE)) {
					spout.put("LIST", index++, "ACC_BALANCES", accBalance.getValue());
				} else {
					spout.put("LIST", index++, "ACC_BALANCES", xml);
				}
				
			}

			if (spout.getSize("LIST") == 0) {
				// sonuç bulunamadı !
				spout.put("RETURN_CODE", ErrorConstants.TM011_errorCode);
				spout.put("RETURN_DESC", new ErrorCodeModel().findByErrorCode(ErrorConstants.TM011_errorCode).getErrorDesc());
				return spout;
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN,
			        "OI_REPORT_FOR_MASAK ERROR RETURN_CODE: " + new KSPException(e).getCode() + " RETURN_DESC: " + new KSPException(e).getMessage());
			spout.put("RETURN_CODE", new KSPException(e).getCode());
			spout.put("RETURN_DESC", e.getMessage());
		}
		finally {
			JdbcUtil.closeAll(conn, pstat, result);
		}

		return spout;
	}

	public static String getMasakReportSQL() {

		StringBuilder sb = new StringBuilder("");

		sb.append("SELECT PA11.START_DATE,  ");
		sb.append("PA11.END_DATE,  ");
		sb.append("PA11.MBR_ID,  ");
		sb.append("PA11.MBR_ACC_NO,  ");
		sb.append("PA11.SUB_ACC_CODE,  ");
		sb.append("PA11.ISIN,  ");
		sb.append("PA11.ISIN_DESC,  ");
		sb.append("PA11.EXCH_CODE,  ");
		sb.append("PA11.GROUP_CODE,  ");
		sb.append("PA11.ADD_DEF_CODE,  ");
		sb.append("NVL (PA12.WJXBFS1, 0) BEGINNING_BALANCE,  ");
		sb.append("PA11.TRANSACTION_DATE,  ");
		sb.append("PA11.TRANSACTION_TIME,  ");
		sb.append("PA11.TRANS_DIRECTION_01,  ");
		sb.append("PA11.OTHER_MBR_ID,  ");
		sb.append("PA11.OTHER_MBR_ACC_NO,  ");
		sb.append("PA11.MERNIS,  ");
		sb.append("PA11.NAME_LAST_NAME,  ");
		sb.append("NVL (PA11.WJXBFS2, 0) TRANS_AMOUNT,  ");
		sb.append("(NVL (PA12.WJXBFS1, 0) + NVL (PA11.WJXBFS1, 0)) BALANCE_AFTER_TRANS  ,");
		sb.append(" CLOSING_PRICE ");
		sb.append("FROM (  SELECT ? START_DATE,  ");
		sb.append("? END_DATE,  ");
		sb.append("A.MBR_ID,  ");
		sb.append("A.MBR_ACC_NO,  ");
		sb.append("SA.SUB_ACC_CODE,  ");
		sb.append("IM.ISIN,  ");
		sb.append("IM.ISIN_DESC,  ");
		sb.append("IM.EXCH_CODE,  ");
		sb.append("IM.GROUP_CODE,  ");
		sb.append("SAD.ADD_DEF_CODE,  ");
		sb.append("DECODE (AA.MBR_ID, 'X', '', AA.MBR_ID) OTHER_MBR_ID,  ");
		sb.append("DECODE (AA.MBR_ACC_NO, 'X', '', AA.MBR_ACC_NO)  ");
		sb.append("OTHER_MBR_ACC_NO,  ");
		sb.append("AI.MERNIS,  ");
		sb.append("AI.FIRST_NAME || ' ' || AI.LAST_NAME NAME_LAST_NAME,  ");
		sb.append("A11.DATE_OID,  ");
		sb.append("A11.ISIN_MIC_OID,  ");
		sb.append("A11.ACC_OID, ");
		sb.append("A11.TRANSACTION_TIME,  ");
		sb.append("A11.TRANS_DIRECTION_01,  ");
		sb.append("A11.TRANSACTION_DATE,  ");
		sb.append("A11.TRANSACTION_OID,  ");
		sb.append("A11.ADD_DEF_OID,  ");
		sb.append("A11.SUB_ACC_OID,  ");
		sb.append("SUM (  ");
		sb.append("SUM ( (A11.TRNS_AMOUNT * A11.TRANS_DIRECTION_01)))  ");
		sb.append("OVER (  ");
		sb.append("PARTITION BY A11.ISIN_MIC_OID,  ");
		sb.append("A11.ACC_OID,  ");
		sb.append("A11.ADD_DEF_OID,  ");
		sb.append("A11.SUB_ACC_OID  ");
		sb.append("ORDER BY  ");
		sb.append("A11.TRANSACTION_DATE ASC,  ");
		sb.append("A11.TRANSACTION_TIME ASC,  ");
		sb.append("A11.TRANS_DIRECTION_01 DESC,  ");
		sb.append("A11.TRANSACTION_OID ASC  ");
		sb.append("ROWS UNBOUNDED PRECEDING)  ");
		sb.append("WJXBFS1,  ");
		sb.append("SUM ( (A11.TRNS_AMOUNT * A11.TRANS_DIRECTION_01)) WJXBFS2  ,");
		sb.append(" A11.RP_CLOSING_PRICE_S2 CLOSING_PRICE ");
		sb.append("FROM VERA.TRANS_EKSTRE A11,  ");
		sb.append("VERA.ACCOUNT_IDENTITIES AI,  ");
		sb.append("VERA.ACCOUNTS A,  ");
		sb.append("VERA.ACCOUNTS AA,  ");
		sb.append("VERA.SUB_ACCOUNTS SA,  ");
		sb.append("VERA.ISINS_MICS IM,  ");
		sb.append("VERA.SEC_ADDITIONAL_DEFS SAD  ");
		sb.append("WHERE     A11.DATE_OID BETWEEN ? AND ?   ");
		sb.append("AND A11.ACC_OID = A.ACC_OID  ");
		sb.append("AND A11.FROM_TO_ACC_OID = AA.ACC_OID  ");
		sb.append("AND A11.SUB_ACC_OID = SA.SUB_ACC_OID  ");
		sb.append("AND A11.FROM_TO_ACC_OID = AI.ACC_OID(+)  ");
		sb.append("AND AI.RECORD_STATUS(+) = 'A'  ");
		sb.append("AND A11.ISIN_MIC_OID = IM.ISIN_MIC_OID  ");
		sb.append("AND A11.ADD_DEF_OID = SAD.ADD_DEF_OID  ");
		sb.append("AND A.MBR_ID = ?   ");
		sb.append("AND A.MBR_ACC_NO = ?     ");
		sb.append("GROUP BY A.MBR_ID,  ");
		sb.append("A.MBR_ACC_NO,  ");
		sb.append("SA.SUB_ACC_CODE,  ");
		sb.append("IM.ISIN,  ");
		sb.append("IM.ISIN_DESC,  ");
		sb.append("IM.EXCH_CODE,  ");
		sb.append("IM.GROUP_CODE,  ");
		sb.append("SAD.ADD_DEF_CODE,  ");
		sb.append("A11.TRANSACTION_DATE,  ");
		sb.append("A11.TRANSACTION_TIME,  ");
		sb.append("A11.TRANS_DIRECTION_01,  ");
		sb.append("DECODE (AA.MBR_ID, 'X', '', AA.MBR_ID),  ");
		sb.append("DECODE (AA.MBR_ACC_NO, 'X', '', AA.MBR_ACC_NO),  ");
		sb.append("AI.MERNIS,  ");
		sb.append("AI.FIRST_NAME || ' ' || AI.LAST_NAME,  ");
		sb.append("A11.DATE_OID,  ");
		sb.append("A11.ISIN_MIC_OID,  ");
		sb.append("A11.MBR_OID,  ");
		sb.append("A11.ACC_OID,  ");
		sb.append("A11.TRANSACTION_TIME,  ");
		sb.append("A11.TRANS_DIRECTION_01,  ");
		sb.append("A11.TRANSACTION_DATE,  ");
		sb.append("A11.TRANSACTION_OID,  ");
		sb.append("A11.ADD_DEF_OID,  ");
		sb.append("A11.SUB_ACC_OID, ");
		sb.append("A11.RP_CLOSING_PRICE_S2) PA11,");
		sb.append("(  SELECT A11.DATE_OID,  ");
		sb.append("A11.ISIN_MIC_OID ISIN_MIC_OID,  ");
		sb.append("A11.ACC_OID ACC_OID,  ");
		sb.append("A11.ADD_DEF_OID ADD_DEF_OID,  ");
		sb.append("A11.SUB_ACC_OID SUB_ACC_OID,  ");
		sb.append("SUM (A11.BALANCE_ACC) WJXBFS1  ");
		sb.append("FROM VERA.BALANCES_ACC A11  ");
		sb.append("WHERE A11.DATE_OID = ?   ");
		sb.append("GROUP BY A11.DATE_OID,  ");
		sb.append("A11.ISIN_MIC_OID,  ");
		sb.append("A11.ACC_OID,  ");
		sb.append("A11.ADD_DEF_OID,  ");
		sb.append("A11.SUB_ACC_OID) PA12  ");
		sb.append("WHERE     PA11.ACC_OID = PA12.ACC_OID(+)  ");
		sb.append("AND PA11.ISIN_MIC_OID = PA12.ISIN_MIC_OID(+)  ");
		sb.append("AND PA11.SUB_ACC_OID = PA12.SUB_ACC_OID(+)  ");
		sb.append("AND PA11.ADD_DEF_OID = PA12.ADD_DEF_OID(+)  ");

		return sb.toString();
	}

	private String getPartnerPct(AccsInMbr accsInMbr) {
		@SuppressWarnings("unchecked")
		Set<AccountIdentity> accountIdentities = accsInMbr.getAccount().getAccountIdentities();
		Optional<BigDecimal> partnerPct = accountIdentities.stream().map(AccountIdentity::getPartnerPct).findFirst();
		return partnerPct.isPresent() ? partnerPct.get().toString() : "";
	}
}
