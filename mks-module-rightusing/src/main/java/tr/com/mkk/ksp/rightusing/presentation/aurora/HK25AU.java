package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.math.BigDecimal;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.CancelledRuWpInvestor;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.ksp.rightusing.orm.RuWpInvestor;

/**
 * @author abiyik
 */

public class HK25AU extends AuroraScreenUI {

	/* MKK_HK25_CREATE */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK25_CREATE)
 public static CSBag processOrderNew(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		boolean found = false;

		try {

			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "IS_SELECTED").toBoolean()) {
					found = true;
					break;
				}

			}

			if (!found) {
				inBag.put("CORE_MESSAGE", "Herhangi bir seçim yapılmadı.");
				return inBag;
			}

			SP spOut = new SP();
			SPUtil.copyCSBagIntoSP(inBag, spOut);

			spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_HK25_NEW);

			SP spIn = new SP();
			spIn.putAll(spOut);

			int normalIndex = 0;
			boolean processed = false;
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (false == inBag.get("TABLE", i, "IS_SELECTED").toBoolean()) {
					putTheBag(outBag, inBag, i, normalIndex);
					normalIndex++;
					continue;
				}

				String refNo = inBag.get("TABLE", i, "REF_NO").toString();
				spIn.put("WP_INV_REFNO", refNo);
				spIn.put("MBR_ID", inBag.get("TABLE", i, "MBR_ID").toString());
				spIn.setServiceName(MksServiceEnum.MKK_HK_25_PROCESS_NEW);
				try {
					ServiceExecuter.execute(spIn);
					processed = true;
				}
				catch (KSPException e) {
					ExceptionHandler.throwCSException(String.valueOf(i + 1) + ". sıradaki kayıt için " + e.getMessage());
				}

			}
			if (processed) {
				createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
			}
			else {
				createScreenMessage(outBag, "0");
			}

		}
		catch (KSPException e) {
			handleException(e);
		}

		return outBag;
	}

	private static void putTheBag(CSBag outBag, CSBag inBag, int index, int errorIndex) throws CSException {
		Hashtable table = inBag.getColumns("TABLE", index);
		Enumeration enumeration = table.keys();
		while (enumeration.hasMoreElements()) {
			String key = enumeration.nextElement().toString();
			outBag.put("TABLE", errorIndex, key, inBag.get("TABLE", index, key));
		}
	}

	/**
	 * MKK_HK25_LIST_RU_WP_INVS Onay ekranındaki tablonun doldurulması için gerekli bilgileri döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK25_LIST_RU_WP_INVS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK25_LIST_RU_WP_INVS)
 public static CSBag getWPInvsList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {

			String refNo = inBag.get("REF_NO").toString();
			if (null == refNo || "".equals(refNo.trim())) {
				throw new KSPException(ErrorConstants.HK19_errorCode, "RefNo tanimli olmali");
			}

			RightUsingInfo mainRuInfo = RightUsingUtil.getRUInfoByRefNo(refNo);

			// hakkullanim referans numarasi tanimli olmaslidir.
			if (null == mainRuInfo) {
				throw new KSPException(ErrorConstants.HK19_errorCode, "RefNo tanimli olmali");
			}

			String akMbrId = inBag.get("AK_MBR_ID").toString();
			String akMbrIdOid = "";
			if (!akMbrId.equals("")) {
				akMbrIdOid = null;
				SP akMbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(akMbrId, "", "");
				if (akMbrIdOidSP.existsKey("MBR_OID"))
					akMbrIdOid = akMbrIdOidSP.getAsString("MBR_OID");

			}
			String isinMicOid;
			if (inBag.existsBagKey("ISIN") && inBag.existsBagKey("MIC") && !inBag.get("ISIN").toString().equals("")
					&& !inBag.get("MIC").toString().equals(""))
				isinMicOid = RightUsingUtil.getIsinMicOid(inBag.get("ISIN").toString(), inBag.get("MIC").toString());
			else
				isinMicOid = "";

			String addDefCodeOid;
			if (inBag.existsBagKey("ADD_DEF_CODE") && !inBag.get("ADD_DEF_CODE").toString().equals(""))
				addDefCodeOid = RightUsingUtil.getAddDefOid(inBag.get("ADD_DEF_CODE").toString());
			else
				addDefCodeOid = "";

			String accNo1 = "";
			if (inBag.existsBagKey("ACC_NO1") && !inBag.get("ACC_NO1").toString().equals(""))
				accNo1 = inBag.get("ACC_NO1").toString();

			String accNo2 = "";
			if (inBag.existsBagKey("ACC_NO2") && !inBag.get("ACC_NO2").toString().equals(""))
				accNo2 = inBag.get("ACC_NO2").toString();

			String queryStr = "";
			if (!accNo1.equals("") || !accNo2.equals(""))
				queryStr = "select ruWPInv,ruInfo,ruWP " +
						" from RuWpInvestor ruWPInv, RightUsingInfo ruInfo, RuInfoWithPrice ruWP, AccsInMbr aim" +
						" where ruWPInv.ruRefOid=ruInfo.objid and" +
						" ruInfo.refNo = :refNo and" +
						" aim.account.objid = ruWPInv.accIdOid and" +
						" ruInfo.objid=ruWP.ruRefOid and" +
						" ruWP.ruRuchanIsinMicOid like :isinMicOid and " +
						" ruWPInv.mbrIdOid like :akMbrIdOid and " +
						" ruWPInv.addDefCodeOid like :addDefCodeOid " +
						" and (to_char(ruWP.ruLastDate, 'yyyymmdd') >=:today or (to_char(ruWP.ruLastDate, 'yyyymmdd') =:today and ruWP.ruLastTime>=:now))"
						+
						" and aim.mbrAccNo between nvl(:accNo1, ' ') and nvl(:accNo2, 'ZZZZZZZZZZ')" +
						" and (ruWPInv.opStat = '" + RightUsingConstants.ONAY + "' or ruWPInv.opStat = '" + RightUsingConstants.KABUL_ONAY + "') and ruWPInv.instOid is not null " +
						" and ruWPInv.processType = '" + RightUsingConstants.processTypeHK24 + "'" +
						" order by to_number(ruWPInv.refNo) asc";
			else
				queryStr = "select ruWPInv,ruInfo,ruWP " +
						" from RuWpInvestor ruWPInv, RightUsingInfo ruInfo, RuInfoWithPrice ruWP" +
						" where ruWPInv.ruRefOid=ruInfo.objid and" +
						" ruInfo.refNo = :refNo and" +
						" ruInfo.objid=ruWP.ruRefOid and" +
						" ruWP.ruRuchanIsinMicOid like :isinMicOid and " +
						" ruWPInv.mbrIdOid like :akMbrIdOid and " +
						" ruWPInv.addDefCodeOid like :addDefCodeOid " +
						" and (to_char(ruWP.ruLastDate, 'yyyymmdd') >=:today or (to_char(ruWP.ruLastDate, 'yyyymmdd') =:today and ruWP.ruLastTime>=:now))"
						+
						" and (ruWPInv.opStat = '" + RightUsingConstants.ONAY + "' or ruWPInv.opStat = '" + RightUsingConstants.KABUL_ONAY + "') and ruWPInv.instOid is not null " +
						" and ruWPInv.processType in ( '" + RightUsingConstants.processTypeHK24 + "' , '" + RightUsingConstants.processTypeHK28
						+ "') " +
						" order by to_number(ruWPInv.refNo) asc";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(queryStr);

			query.setMaxResults(HKAU.maxResultCount);
			query.setParameter("refNo", refNo);
			query.setParameter("isinMicOid", isinMicOid.equals("") ? "%" : isinMicOid);
			query.setParameter("akMbrIdOid", StringUtils.isBlank(akMbrIdOid) ? "%" : akMbrIdOid);
			query.setParameter("addDefCodeOid", addDefCodeOid.equals("") ? "%" : addDefCodeOid);
			query.setParameter("today", new MKKDateTime(true).toDateString());
			query.setParameter("now", new MKKDateTime(false).toTimeString());

			if (!accNo1.equals("") || !accNo2.equals("")) {
				query.setParameter("accNo1", accNo1);
				query.setParameter("accNo2", accNo2);
			}

			List it = query.list();

			for (int i = 0; i < it.size(); i++) {
				Object[] row = (Object[]) it.get(i);
				if (row != null) {
					RuWpInvestor ruwInv = (RuWpInvestor) row[0];
					RuInfoWithPrice ruwPrice = (RuInfoWithPrice) row[2];

					BigDecimal yatirilmasiGerekenTl = ruwInv.getBalance()
							.multiply(ruwPrice.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN))
							.setScale(3, BigDecimal.ROUND_DOWN);
					yatirilmasiGerekenTl = yatirilmasiGerekenTl.multiply(ruwPrice.getRuPrice());
					yatirilmasiGerekenTl = yatirilmasiGerekenTl.setScale(2, BigDecimal.ROUND_UP);

					SP accSp = RightUsingUtil.getAccountFromOid(ruwInv.getAccIdOid());
					String mbrId = accSp.getAsString("MEMBER_ID");

					outBag.put("TABLE", i, "REF_NO", ruwInv.getRefNo());
					outBag.put("TABLE", i, "BALANCE", ruwInv.getBalance().toString());
					outBag.put("TABLE", i, "EXPLANATION", ruwInv.getExplanation());
					outBag.put("TABLE", i, "KULLANIM_BEDELI", ruwPrice.getRuPrice().toString());
					SP tmpSP = RightUsingUtil.getIsinMicFromOid(ruwPrice.getRuRuchanIsinMicOid());
					outBag.put("TABLE", i, "MIC", tmpSP.getAsString("MIC"));
					outBag.put("TABLE", i, "ISIN", tmpSP.getAsString("ISIN"));
					outBag.put("TABLE", i, "ADD_DEF", RightUsingUtil.getAddDefCode(ruwInv.getAddDefCodeOid()));
					outBag.put("TABLE", i, "BEDELLI_RATIO", ruwPrice.getRuRatio().toString());
					outBag.put("TABLE", i, "OPSTAT", ruwInv.getOpStat());
					outBag.put("TABLE", i, "MBR_ID", mbrId);
					outBag.put("TABLE", i, "ACC_NO", RightUsingUtil.getAccountNoFromOid(ruwInv.getAccIdOid()));
					outBag.put("TABLE", i, "SUB_ACC_ID", RightUsingUtil.getSubAccountFromOid(ruwInv.getSubAccOid()));
					outBag.put("TABLE", i, "BEDELLI_LUD", ruwPrice.getRuLastDate());
					outBag.put("TABLE", i, "EXP", ruwInv.getExplanation());
					outBag.put("TABLE", i, "CASH_AMOUNT", yatirilmasiGerekenTl.toString());
					outBag.put("TABLE", i, "VERILEN_KIYMET_ADEDI",
							ruwInv.getBalance().multiply(ruwPrice.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN))
									.setScale(3, BigDecimal.ROUND_DOWN).toString());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}

	/* MKK_HK25_APPROVE */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK25_APPROVE)
 public static CSBag processOrderApprove(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		boolean found = false;

		try {

			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "IS_SELECTED").toBoolean()) {
					found = true;
					break;
				}

			}

			if (!found) {
				// ExceptionHandler.throwCSException("Herhangi bir seçim
				// yapılmadı.");
				inBag.put("CORE_MESSAGE", "Herhangi bir seçim yapılmadı.");
				return inBag;
			}

			SP spOut = new SP();
			SPUtil.copyCSBagIntoSP(inBag, spOut);

			spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_HK25_APPROVE);

			SP spIn = new SP();
			spIn.putAll(spOut);

			int normalIndex = 0;
			boolean processed = false;
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (false == inBag.get("TABLE", i, "IS_SELECTED").toBoolean()) {
					putTheBag(outBag, inBag, i, normalIndex);
					normalIndex++;
					continue;
				}

				String refNo = inBag.get("TABLE", i, "WP_CANCELLED_REF_NO").toString();
				spIn.put("MBR_ID", inBag.get("TABLE", i, "MBR_ID").toString());
				spIn.put("ORDER_INDEX", 1);
				spIn.put("REF_NO", refNo);
				spIn.setServiceName(MksServiceEnum.MKK_HK_25_PROCESS_APPROVE);
				try {
					ServiceExecuter.execute(spIn);
					processed = true;
				}
				catch (KSPException e) {
					ExceptionHandler.throwCSException(String.valueOf(i + 1) + ". sıradaki kayıt için " + e.getMessage());
				}

			}
			if (processed) {
				createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
			}
			else {
				createScreenMessage(outBag, "0");
			}

		}
		catch (KSPException e) {
			handleException(e);
		}

		return outBag;
	}

	/* MKK_HK25_CANCEL */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK25_CANCEL)
 public static CSBag processOrderCancel(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		boolean found = false;

		try {

			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "IS_SELECTED").toBoolean()) {
					found = true;
					break;
				}

			}

			if (!found) {
				// ExceptionHandler.throwCSException("Herhangi bir seçim
				// yapılmadı.");
				inBag.put("CORE_MESSAGE", "Herhangi bir seçim yapılmadı.");
				return inBag;
			}
			SP spOut = new SP();

			SPUtil.copyCSBagIntoSP(inBag, spOut);
			spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_HK25_CANCEL);

			SP spIn = new SP();
			spIn.putAll(spOut);

			int normalIndex = 0;
			boolean processed = false;
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (false == inBag.get("TABLE", i, "IS_SELECTED").toBoolean()) {
					putTheBag(outBag, inBag, i, normalIndex);
					normalIndex++;
					continue;
				}

				String refNo = inBag.get("TABLE", i, "WP_CANCELLED_REF_NO").toString();
				spIn.put("ORDER_INDEX", 1);
				spIn.put("REF_NO", refNo);
				spIn.setServiceName(MksServiceEnum.MKK_HK_25_PROCESS_CANCEL);
				try {
					ServiceExecuter.execute(spIn);
					processed = true;
				}
				catch (KSPException e) {
					ExceptionHandler.throwCSException(String.valueOf(i + 1) + ". sıradaki kayıt için " + e.getMessage());
				}

			}
			if (processed) {
				createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
			}
			else {
				createScreenMessage(outBag, "0");
			}

		}
		catch (KSPException e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MKK_HK25_LIST_RU_WP_CANCELLED_INVS Onay ekranındaki tablonun doldurulması için gerekli bilgileri döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK25_LIST_RU_WP_CANCELLED_INVS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK25_LIST_RU_WP_CANCELLED_INVS)
 public static CSBag getWPInvsCancelledList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String ruWpRefNo = null;
			String ruWpCancelledRefNo = null;
			String refNo = null;

			refNo = inBag.get("REF_NO").toString().trim();
			ruWpRefNo = inBag.get("WP_REF_NO").toString().trim();
			ruWpCancelledRefNo = inBag.get("WP_CANCELLED_REF_NO").toString().trim();

			if ((null == refNo || "".equals(refNo.trim())) && (null == ruWpRefNo || "".equals(ruWpRefNo.trim()))
					&& (null == ruWpCancelledRefNo || "".equals(ruWpCancelledRefNo.trim()))) {
				ExceptionHandler.throwCSException(
						"Hak Kullanım, Bedelli Karşılıklarını Yatıran Yatırımcı veya, Onaylanmış Bedelli Kullanım İptal Referans numarası  girilmelidir.");
			}
			Query<?> query;
			if (null != ruWpCancelledRefNo && !"".equals(ruWpCancelledRefNo)) {
				query = getRUWPCancelledInvsRefnoQuery(inBag, ruWpCancelledRefNo);
			}
			else if (null != ruWpRefNo && !"".equals(ruWpRefNo)) {
				query = getRUWPInvsRefnoQuery(inBag, ruWpRefNo);
			}
			else {
				query = getRURefnoQuery(inBag, refNo);
			}
			List it = query.list();
			for (int i = 0; i < it.size(); i++) {
				Object[] row = (Object[]) it.get(i);
				if (row != null) {
					RuWpInvestor ruwInv = (RuWpInvestor) row[0];
					RuInfoWithPrice ruwPrice = (RuInfoWithPrice) row[2];
					CancelledRuWpInvestor ruwCancelledInvs = (CancelledRuWpInvestor) row[3];

					BigDecimal yatirilmasiGerekenTl = ruwInv.getBalance()
							.multiply(ruwPrice.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN))
							.setScale(3, BigDecimal.ROUND_DOWN);
					yatirilmasiGerekenTl = yatirilmasiGerekenTl.multiply(ruwPrice.getRuPrice());
					yatirilmasiGerekenTl = yatirilmasiGerekenTl.setScale(2, BigDecimal.ROUND_UP);

					SP accSp = RightUsingUtil.getAccountFromOid(ruwInv.getAccIdOid());
					String mbrId = accSp.getAsString("MEMBER_ID");

					outBag.put("TABLE", i, "REF_NO", ruwInv.getRefNo());
					outBag.put("TABLE", i, "BALANCE", ruwInv.getBalance().toString());
					outBag.put("TABLE", i, "EXPLANATION", ruwInv.getExplanation());
					outBag.put("TABLE", i, "KULLANIM_BEDELI", ruwPrice.getRuPrice().toString());
					SP tmpSP = RightUsingUtil.getIsinMicFromOid(ruwPrice.getRuRuchanIsinMicOid());
					outBag.put("TABLE", i, "MIC", tmpSP.getAsString("MIC"));
					outBag.put("TABLE", i, "ISIN", tmpSP.getAsString("ISIN"));
					outBag.put("TABLE", i, "ADD_DEF", RightUsingUtil.getAddDefCode(ruwInv.getAddDefCodeOid()));
					outBag.put("TABLE", i, "BEDELLI_RATIO", ruwPrice.getRuRatio().toString());
					outBag.put("TABLE", i, "OPSTAT", ruwCancelledInvs.getOpStat());
					outBag.put("TABLE", i, "MBR_ID", mbrId);
					outBag.put("TABLE", i, "ACC_NO", RightUsingUtil.getAccountNoFromOid(ruwInv.getAccIdOid()));
					outBag.put("TABLE", i, "SUB_ACC_ID", RightUsingUtil.getSubAccountFromOid(ruwInv.getSubAccOid()));
					outBag.put("TABLE", i, "BEDELLI_LUD", ruwPrice.getRuLastDate());
					outBag.put("TABLE", i, "EXP", ruwInv.getExplanation());
					outBag.put("TABLE", i, "CASH_AMOUNT", yatirilmasiGerekenTl.toString());
					outBag.put("TABLE", i, "WP_CANCELLED_REF_NO", ruwCancelledInvs.getRefNo().toString());
					outBag.put("TABLE", i, "VERILEN_KIYMET_ADEDI",
							ruwInv.getBalance().multiply(ruwPrice.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN))
									.setScale(3, BigDecimal.ROUND_DOWN).toString());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}

	private static final Query getRURefnoQuery(CSBag inBag, String refNo) throws Exception {
		RightUsingInfo mainRuInfo = RightUsingUtil.getRUInfoByRefNo(refNo);

		// hakkullanim referans numarasi tanimli olmaslidir.
		if (null == mainRuInfo) {
			throw new KSPException(ErrorConstants.HK19_errorCode, "RefNo tanimli olmali");
		}

		String akMbrId = inBag.get("AK_MBR_ID").toString();
		String akMbrIdOid = "";
		if (!akMbrId.equals("")) {
			akMbrIdOid = null;
			SP akMbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(akMbrId, "", "");
			if (akMbrIdOidSP.existsKey("MBR_OID"))
				akMbrIdOid = akMbrIdOidSP.getAsString("MBR_OID");

		}
		String isinMicOid;
		if (inBag.existsBagKey("ISIN") && inBag.existsBagKey("MIC") && !inBag.get("ISIN").toString().equals("")
				&& !inBag.get("MIC").toString().equals(""))
			isinMicOid = RightUsingUtil.getIsinMicOid(inBag.get("ISIN").toString(), inBag.get("MIC").toString());
		else
			isinMicOid = "";

		String addDefCodeOid;
		if (inBag.existsBagKey("ADD_DEF_CODE") && !inBag.get("ADD_DEF_CODE").toString().equals(""))
			addDefCodeOid = RightUsingUtil.getAddDefOid(inBag.get("ADD_DEF_CODE").toString());
		else
			addDefCodeOid = "";

		String accNo1 = "";
		if (inBag.existsBagKey("ACC_NO1") && !inBag.get("ACC_NO1").toString().equals(""))
			accNo1 = inBag.get("ACC_NO1").toString();

		String accNo2 = "";
		if (inBag.existsBagKey("ACC_NO2") && !inBag.get("ACC_NO2").toString().equals(""))
			accNo2 = inBag.get("ACC_NO2").toString();

		String queryStr = "";

		Session session = HibernateUtil.getSession();

		if (!accNo1.equals("") || !accNo2.equals(""))
			queryStr = "select ruWPInv,ruInfo,ruWP,cRuWP " +
					" from RuWpInvestor ruWPInv, RightUsingInfo ruInfo, RuInfoWithPrice ruWP, CancelledRuWpInvestor cRuWP,AccsInMbr aim" +
					" where ruWPInv.ruRefOid=ruInfo.objid and" +
					" cRuWP.wpInvOid = ruWPInv.objid and" +
					" ruInfo.refNo = :refNo and" +
					" aim.account.objid = ruWPInv.accIdOid and" +
					" ruInfo.objid=ruWP.ruRefOid and" +
					" ruWP.ruRuchanIsinMicOid like :isinMicOid and " +
					" ruWPInv.mbrIdOid like :akMbrIdOid and " +
					" ruWPInv.addDefCodeOid like :addDefCodeOid " +
					" and aim.mbrAccNo between nvl(:accNo1, ' ') and nvl(:accNo2, 'ZZZZZZZZZZ')" +
					" and (ruWPInv.opStat = '" + RightUsingConstants.ONAY + "' or ruWPInv.opStat = '" + RightUsingConstants.KABUL_ONAY + "') and ruWPInv.instOid is not null " +
					" and ruWPInv.processType in ( '" + RightUsingConstants.processTypeHK24 + "' , '" + RightUsingConstants.processTypeHK28 + "') " +
					" order by to_number(ruWPInv.refNo) asc";
		else
			queryStr = "select ruWPInv,ruInfo,ruWP,cRuWP " +
					" from RuWpInvestor ruWPInv, RightUsingInfo ruInfo, CancelledRuWpInvestor cRuWP,RuInfoWithPrice ruWP" +
					" where ruWPInv.ruRefOid=ruInfo.objid and" +
					" cRuWP.wpInvOid = ruWPInv.objid and" +
					" ruInfo.refNo = :refNo and" +
					" ruInfo.objid=ruWP.ruRefOid and" +
					" ruWP.ruRuchanIsinMicOid like :isinMicOid and " +
					" ruWPInv.mbrIdOid like :akMbrIdOid and " +
					" ruWPInv.addDefCodeOid like :addDefCodeOid " +
					" and (ruWPInv.opStat = '" + RightUsingConstants.ONAY + "' or ruWPInv.opStat = '" + RightUsingConstants.KABUL_ONAY + "') and ruWPInv.instOid is not null " +
					" and ruWPInv.processType in ( '" + RightUsingConstants.processTypeHK24 + "' , '" + RightUsingConstants.processTypeHK28 + "') " +
					" order by to_number(ruWPInv.refNo) asc";

		Query<?> query = session.createQuery(queryStr);

		query.setMaxResults(HKAU.maxResultCount);
		query.setParameter("refNo", refNo);
		query.setParameter("isinMicOid", isinMicOid.equals("") ? "%" : isinMicOid);
		query.setParameter("akMbrIdOid", StringUtils.isBlank(akMbrIdOid) ? "%" : akMbrIdOid);
		query.setParameter("addDefCodeOid", addDefCodeOid.equals("") ? "%" : addDefCodeOid);

		if (!accNo1.equals("") || !accNo2.equals("")) {
			query.setParameter("accNo1", accNo1);
			query.setParameter("accNo2", accNo2);
		}

		return query;

	}

	private static final Query getRUWPInvsRefnoQuery(CSBag inBag, String wpRefNo) throws Exception {
		Session session = HibernateUtil.getSession();
		String queryStr = "select ruWPInv,ruInfo,ruWP,cRuWP " +
				" from RuWpInvestor ruWPInv, RightUsingInfo ruInfo, CancelledRuWpInvestor cRuWP,RuInfoWithPrice ruWP" +
				" where ruWPInv.ruRefOid=ruInfo.objid and" +
				" cRuWP.wpInvOid = ruWPInv.objid and" +
				" ruWPInv.refNo = :refNo and" +
				" ruInfo.objid=ruWP.ruRefOid";
		Query<?> query = session.createQuery(queryStr);
		query.setParameter("refNo", wpRefNo);

		return query;

	}

	private static final Query getRUWPCancelledInvsRefnoQuery(CSBag inBag, String wpCRefNo) throws Exception {
		Session session = HibernateUtil.getSession();
		String queryStr = "select ruWPInv,ruInfo,ruWP,cRuWP " +
				" from RuWpInvestor ruWPInv, RightUsingInfo ruInfo, CancelledRuWpInvestor cRuWP,RuInfoWithPrice ruWP" +
				" where ruWPInv.ruRefOid=ruInfo.objid and" +
				" cRuWP.wpInvOid = ruWPInv.objid and" +
				" cRuWP.refNo = :refNo and" +
				" ruInfo.objid=ruWP.ruRefOid ";
		Query<?> query = session.createQuery(queryStr);
		query.setParameter("refNo", wpCRefNo);

		return query;
	}

}