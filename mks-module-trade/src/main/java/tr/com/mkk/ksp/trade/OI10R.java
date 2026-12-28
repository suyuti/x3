package tr.com.mkk.ksp.trade;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.BorcKapamaRepo;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Trade)
public class OI10R implements KSPConstants, ErrorConstants {
	/**
	 * OI10R_APPROVE_REPO
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OI10R_APPROVE_REPO)
	public SP approve(SP spIn) throws KSPException {
		Session session = null;
		String orderIndex = "1";
		try {
			session = HibernateUtil.getSession();

			if (spIn.existsKey("FON_KODU") && StringUtils.isEmpty(spIn.getAsString("FON_KODU"))) {
				spIn.remove("FON_KODU");
			}

			String isinMicOid = TradeUtil.getIsinMicOid(spIn.getAsString("ISIN"), spIn.existsKey("MIC") ? spIn.getAsString("MIC") : null);

			// OR40 ISIN-MIC Geçerlilik kontrolü yapılır.
			TradeUtil.validateIsinMic(isinMicOid, spIn.getAsString("SENDER_TYPE"), spIn.getAsString("TYPE"), spIn.getAsString("PURPOSE"));

			IsinsMic im = session.get(IsinsMic.class, isinMicOid);
			spIn.put("ISIN", im.getIsin().getIsin());
			spIn.put("MIC", im.getMic().getMic());
			spIn.put("ISLEM_TIPI", ISLEM_REPO);

			BorcKapamaRepo bkr = null;
			if (spIn.existsKey("OSBA_OID")) {
				bkr = session.get(BorcKapamaRepo.class, spIn.getAsString("OSBA_OID"));
			}

			if (bkr == null) {
				throw new KSPException("Giriş kaydı bulunamadı!");
			}

			// OI01 OST_BORC_KAPAMA_REPO listesinde kaydın durum kodu GR=Giriş olmalıdır.
			if (!TradeConstants.OP_STAT_GIRIS.equals(bkr.getOpStat())) {
				throw new KSPException(ErrorConstants.OI01_errorCode, "");
			}

			// OR44 Gönderen Aracı kurum Üye Geçerlilik kontrolü yapılır.
			TradeUtil.validateMember(spIn.getAsString("GON_UYE"), spIn.getAsString("SENDER_TYPE"), spIn.getAsString("TYPE"), spIn.getAsString("PURPOSE"), "S");

			// OR46 Hesap numarası kontrolleri yapılır.
			TradeUtil.validateAccount(spIn.getAsString("GON_HESAP"), spIn.getAsString("GON_UYE"), spIn.getAsString("SENDER_TYPE"),
					spIn.getAsString("TYPE"), spIn.getAsString("PURPOSE"), "S", spIn.getAsString("MIC"), new MKKDateTime(true).toDateString());

			// OR42 Ek Tanım Geçerlilik kontrolü yapılır.
			TradeUtil.validateSecAddDefCode(spIn.getAsString("EK_TANIM"), spIn.getAsString("GON_UYE"), spIn.getAsString("SENDER_TYPE"),
					spIn.getAsString("TYPE"), spIn.getAsString("PURPOSE"), "S");

			bkr.setOpStat(TradeConstants.OP_STAT_ONAY);

			session.update(bkr);

			String instCode = KSPConstants.OZEL_SEKTOR_REPO_TALIMATI;

			orderIndex = spIn.existsKey("ORDER_INDEX") ? spIn.getAsString("ORDER_INDEX") : "1";

			// onaylama ekranindan gelmiyor bu degerler bildirim icin ekleniyor
			if (!spIn.existsKey("ALAN_ALT_HESAP")) {
				spIn.put("ALAN_ALT_HESAP", TradeUtil.getSubAccCode(bkr.getRcvSubAccOid()));
			}
			if (!spIn.existsKey("GON_ALT_HESAP")) {
				spIn.put("GON_ALT_HESAP", TradeUtil.getSubAccCode(bkr.getSdrSubAccOid()));
			}

			String instID = TradeUtil.createInstruction(
					new MKKDateTime(true).toDateString(),
					bkr.getSdrMbrIdOid(),
					bkr.getRcvMbrIdOid(),
					bkr.getSdrAccIdOid(),
					bkr.getRcvAccIdOid(),
					bkr.getSdrSubAccOid(),
					bkr.getRcvSubAccOid(),
					isinMicOid,
					bkr.getAddDefCodeOid(),
					bkr.getAmount(),
					instCode,
					spIn.getAsString("MESSAGE_OID"),
					orderIndex,
					KSPConstants.ANLIK,
					new BigDecimal(50),
					KSPConstants.HAYIR).getAsString("MKK_INST_ID");

			spIn.put("MKK_INST_ID", instID);

			session.flush();
			spIn.put("IS_EXECUTE_SAME_TX", true);
			TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}

	/**
	 * OI10R_GIRIS_KAYDET
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OI10R_GIRIS_KAYDET)
	public static SP girisKaydet(SP spIn) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();

			if (spIn.existsKey("FON_KODU") && StringUtils.isEmpty(spIn.getAsString("FON_KODU"))) {
				spIn.remove("FON_KODU");
			}

			/** parametreleri al */
			String sdrMbrId = spIn.getAsString("GON_UYE");
			String sdrAccNo = spIn.getAsString("GON_HESAP");
			String sdrSubAccCode = spIn.getAsString("GON_ALT_HESAP");
			String sdrMbrIdOid = "";

			String sender = spIn.getAsString("SENDER");

			String rcvMbrId = spIn.getAsString("ALAN_UYE");
			String rcvAccNo = spIn.getAsString("ALAN_HESAP");
			String rcvSubAccCode = spIn.getAsString("ALAN_ALT_HESAP");

			String addDefCode = spIn.getAsString("EK_TANIM");
			String isin = spIn.getAsString("ISIN");
			String mic = spIn.existsKey("MIC") ? spIn.getAsString("MIC") : null;

			BigDecimal amount = spIn.get("ADET").toBigDecimal();
			String fundCode = spIn.existsKey("FON_KODU") ? spIn.getAsString("FON_KODU") : null;
			String opType = TradeConstants.ISLEM_REPO;

			// OR40 ISIN-MIC Geçerlilik kontrolü yapılır.
			String isinMicOid = TradeUtil.getIsinMicOid(isin, mic);
			TradeUtil.validateIsinMic(isinMicOid, spIn.getAsString("SENDER_TYPE"),
					spIn.getAsString("TYPE"), spIn.getAsString("PURPOSE"));
			IsinsMic im = session.get(IsinsMic.class, isinMicOid);

			// member validasyon
			sdrMbrIdOid = TradeUtil.validateMember(sdrMbrId, spIn.getAsString("SENDER_TYPE"),
					spIn.getAsString("TYPE"), spIn.getAsString("PURPOSE"), "S");

			// Y001 Gönderen Yatırımcı hesap numarası üye koduna ait olmalıdır.
			String sdrAccOid = "";
			try {
				sdrAccOid = TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(sdrMbrId, sdrAccNo).getAsString("ACC_OID");
			}
			catch (Exception ex) {
				throw new KSPException(ErrorConstants.Y001_errorCode, "");
			}

			validateSecClassCode(isin, opType);
			// TM839
			if (!StringUtils.isEmpty(fundCode)) {// WS kısmında bu kontrol yok

				String accClass = TradeUtil.getAccClass(KSPConstants.TAKASBANK_CODE, fundCode);
				if (StringUtils.isEmpty(accClass) || (!StringUtils.equals("3", accClass) && !StringUtils.equals("10", accClass))) {
					throw new KSPException(ErrorConstants.TM839_errorCode,
							"Fon Kodu bilgisi TVS üyesinde tanımlı 3 veya 10 sınıflı hesaplardan biri olmalıdır. (Fon kodu girildi ise) ");
				}
			}

			if (!spIn.getAsString("ALAN_HESAP").equals(KSPConstants.HESAP_NO_TRBLH)) {
				throw new KSPException(ErrorConstants.OI09_errorCode,
						"İşlem Tipi repo ise alan hesap TRBLH olmalıdır.");
			}

			BigDecimal balance = getBalance(spIn, opType);
			if (spIn.get("ADET").toBigDecimal().compareTo(balance) > 0 || balance.compareTo(new BigDecimal("0")) == 0) {
				throw new KSPException(ErrorConstants.OI11_errorCode, "Adet mevcut bakiyeden küçük eşit ve sıfırdan büyük olmalıdır.");
			}

			BorcKapamaRepo bkr = new BorcKapamaRepo();
			bkr.setSdrMbrIdOid(sdrMbrIdOid);
			bkr.setSdrAccIdOid(sdrAccOid);
			bkr.setSdrSubAccOid(TradeUtil.getSubAccOid(sdrSubAccCode));
			bkr.setRcvMbrIdOid(TradeUtil.getMemberOid(rcvMbrId));
			bkr.setRcvAccIdOid(TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(rcvMbrId, rcvAccNo).getAsString("ACC_OID"));
			bkr.setRcvSubAccOid(TradeUtil.getSubAccOid(rcvSubAccCode));
			String addDefCodeOid = TradeUtil.getAddDefOid(addDefCode);
			bkr.setAddDefCodeOid(addDefCodeOid);
			bkr.setIsinOid(im.getIsin().getObjid());
			bkr.setMicOid(im.getMic().getObjid());
			bkr.setFundCode(fundCode);
			bkr.setAmount(amount);

			bkr.setOpStat(KSPConstants.OP_STAT_GIRIS);
			bkr.setOpType(opType);
			bkr.setIsinsMic(im);
			bkr.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			session.save(bkr);
			session.flush();

			spout.put("OSBA_OID", bkr.getObjid());

			TradeUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			try {
				// onay yetki kontrol
				SP approveBag = TradeUtil.checkPrivilageForApprove(TradeConstants.ISLEM_REPO, spIn.getAsString("GON_UYE"), sender);
				if (approveBag.get("APPROVE_PRIV").toBoolean()) {
					SP spApprove = new SP();
					spApprove.putAll(spIn);
					spApprove.put("PURPOSE", approveBag.get("MSG_PURPOSE"));
					spApprove.put("OSBA_OID", bkr.getObjid());
					spApprove.put("FROM_ENTRY", true);
					spApprove.remove("MSG_FUNCTION_OID");
					spApprove.setServiceName(MksServiceEnum.OI10R_APPROVE_REPO);
					ServiceExecuter.execute(spApprove);
				}
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, "OI10R Onay sürecinde alınan hata :", e);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	private static BigDecimal getBalance(SP bag, String opType) throws KSPException {
		SP tmp = new SP();
		tmp.setServiceName(MksServiceEnum.OI10_GET_BALANCES_SEC_OST);
		tmp.put("HESAP", bag.getAsString("GON_HESAP"));
		tmp.put("ISIN", bag.getAsString("ISIN"));
		tmp.put("UYE", bag.getAsString("GON_UYE"));
		tmp.put("ALT_HESAP", bag.getAsString("GON_ALT_HESAP"));
		tmp.put("ISLEM_TIPI", opType);

		tmp = ServiceExecuter.execute(tmp);

		return tmp.existsKey("TABLE", 0, "BAKIYE") ? tmp.get("TABLE", 0, "BAKIYE").toBigDecimal() : new BigDecimal("0");
	}

	private static void validateSecClassCode(String isin, String opType) throws KSPException {
		// TM838 Parametrik olarak belirlenen kıymet sınıflarından
		// (ÖST)olmalıdır.
		String[] expSecClasses = CacheUtil.getGeneralParamByKeyCode("OI10_SEC_CLASS_PARAM", "").getKeyValue().split(",");
		String sc = TradeUtil.getSecClassCodeByIsin(isin);

		for (int i = 0; i < expSecClasses.length; i++) {
			if (expSecClasses[i].equals(sc)) {
				if (opType.equals(ISLEM_REPO))
					return;
			}
		}
		throw new KSPException(ErrorConstants.TM838_errorCode, "",
				new String[] { CacheUtil.getGeneralParamByKeyCode("OI10_SEC_CLASS_PARAM", "").getKeyValue() });
	}

	/**
	 * OI10R_CANCEL_REPO
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OI10R_CANCEL_REPO)
	public SP cancel(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			BorcKapamaRepo bkr = null;
			bkr = session.get(BorcKapamaRepo.class, spIn.getAsString("OSBA_OID"));

			if (!TradeConstants.OP_STAT_GIRIS.equals(bkr.getOpStat())) {
				throw new KSPException(ErrorConstants.OI01_errorCode, "");
			}

			bkr.setOpStat(TradeConstants.OP_STAT_IPTAL);

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * OI10R_GET_BALANCES_SEC_OST
	 * 
	 * @param spIn{UYE,HESAP,ALT_HESAP,ISIN}
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OI10R_GET_BALANCES_SEC_OST)
	public SP girisListele(SP spIn) throws KSPException {
		Session session = null;
		String accCsdOid, subAccOid, isin;
		SP tmp, spOut = new SP();

		isin = (spIn.existsKey("ISIN")) ? spIn.getAsString("ISIN") : "";

		try {
			session = HibernateUtil.getSession();

			{// accCsdOid, mbrOid
				tmp = new SP();

				// account oidyi al
				tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tmp.put("MEMBER_ID", spIn.get("UYE"));
				tmp.put("ACC_NO", spIn.get("HESAP"));
				tmp = ServiceExecuter.execute(tmp);

				if (!tmp.existsKey("ACC_OID"))
					return new SP();

				accCsdOid = tmp.getAsString("ACC_OID");

			}

			{// subAccOid al
				tmp = new SP();
				tmp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
				tmp.put("subAccCode", spIn.get("ALT_HESAP"));
				tmp = ServiceExecuter.execute(tmp);

				subAccOid = tmp.getAsString("subAccOid");
			}

			// ost sinifindan isinmicleri al
			Query q = session.createQuery("select im.objid, im.isin.isin, im.mic.mic from IsinsMic im, SecType st, SecClasses sc" +
					" where im.isin.detClassCode = st.secTypeCode and st.secClassCodeOid = sc.objid " +
					" and sc.secClassCode in( :secClassCode ) and ( :isinCode is null or  im.isin.isin=:isinCode ) ");

			String[] secClass = CacheUtil.getGeneralParamByKeyCode("OI10_SEC_CLASS_PARAM", "").getKeyValue().split(",");

			List secClassL = new ArrayList(Arrays.asList(secClass));
			q.setParameterList("secClassCode", secClassL);
			q.setParameter("isinCode", isin);

			List rl = q.list();
			int index = 0;
			int rowCount = 0;
			String addDefCodeOid = TradeUtil.getAddDefOid(KSPConstants.EK_TANIM_ACIK);
			for (rowCount = 0; rowCount < rl.size(); rowCount++) {

				Object[] row = (Object[]) rl.get(rowCount);

				String imObj = (String) row[0];

				String imIsin = (String) row[1];

				String imMic = (String) row[2];

				// her isinmic icin bakiye al

				tmp = new SP();
				tmp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
				tmp.put("ACCOUNT_OID", accCsdOid);
				tmp.put("SUBACCOUNT_OID", subAccOid);
				tmp.put("ISIN_MIC_OID", imObj);
				tmp.put("ADD_DEF_CODE_OID", addDefCodeOid);
				tmp = ServiceExecuter.execute(tmp);

				// kayit yok
				if (!tmp.existsKey("BALANCE") || tmp.get("BALANCE").toBigDecimal().signum() <= 0)
					continue;

				SecAdditionalDef addDef = session.get(SecAdditionalDef.class, tmp.getAsString("ADD_DEF_CODE_OID"));

				spOut.put("TABLE", index, "UYE", spIn.get("UYE"));
				spOut.put("TABLE", index, "HESAP", spIn.get("HESAP"));
				spOut.put("TABLE", index, "ALT_HESAP", spIn.get("ALT_HESAP"));
				spOut.put("TABLE", index, "ISIN", imIsin);
				spOut.put("TABLE", index, "MIC", imMic);
				spOut.put("TABLE", index, "BAKIYE", tmp.get("BALANCE"));
				spOut.put("TABLE", index, "EK_TANIM", addDef.getAddDefCode());
				index++;
			}
			spOut.put("ROW_COUNT", rowCount);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * OI10R_LIST_GR_REPO
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 * 
	 *             // TODO
	 * 
	 */
	@MksService(serviceName = MksServiceEnum.OI10R_LIST_GR_REPO)
	public SP onayBekleyenListele(SP spIn) throws KSPException {
		Session session = null;
		SP spout = new SP();
		List<String[]> result = null;
		try {
			String mbrId = spIn.getAsString("UYE");
			String accNo = spIn.getAsString("HESAP");
			String isin = spIn.getAsString("ISIN");
			String opType = TradeConstants.ISLEM_REPO;
			StringBuilder qStr = new StringBuilder();
			session = HibernateUtil.getSession();

			qStr.append(" select ");
			qStr.append("mbr.mbrId ,");
			qStr.append("aim.mbrAccNo ,");
			qStr.append("bkr.rcvMbrIdOid ,");
			qStr.append("bkr.rcvAccIdOid , ");
			qStr.append("mc.mic ,");
			qStr.append("isn.isin ,");
			qStr.append("bkr.addDefCodeOid ,");
			qStr.append("bkr.amount ,");
			qStr.append("bkr.objid ,");
			qStr.append("bkr.fundCode  ");
			qStr.append(" from BorcKapamaRepo bkr, AccsInMbr aim ,  IsinsMic im,  Member mbr,  Isin isn,  Mic mc, Account acc "
					+ " where ");
			qStr.append(" bkr.sdrMbrIdOid=aim.memberByMbrIdOid.objid ");
			qStr.append(" and bkr.sdrAccIdOid=acc.objid ");
			qStr.append(" and aim.account.objid = acc.objid ");
			qStr.append(" and bkr.isinOid = im.isin.objid ");
			qStr.append(" and bkr.micOid = im.mic.objid ");
			qStr.append(" and mc.objid = bkr.micOid ");
			qStr.append(" and bkr.opStat='GR' ");
			qStr.append(" and aim.memberByMbrIdOid.objid = mbr.objid  ");
			qStr.append(" and im.isin.objid = isn.objid  ");
			qStr.append(" and mbr.mbrId = :mbrId and bkr.opType= :opType ");

			if (!"".equals(accNo))
				qStr.append(" AND aim.mbrAccNo= :mbrAccNo ");
			if (!"".equals(isin))
				qStr.append(" and isn.isin= :isin ");

			Query<String[]> query = session.createQuery(qStr.toString());

			query.setParameter("mbrId", mbrId);
			query.setParameter("opType", opType);
			if (!"".equals(accNo))
				query.setParameter("mbrAccNo", accNo);
			if (!"".equals(isin))
				query.setParameter("isin", isin);
			result = query.list();

			for (int i = 0; i < result.size(); i++) {
				Object[] row = (Object[]) result.get(i);
				spout.put("TABLE", i, "GON_UYE", (String) row[0]);
				spout.put("TABLE", i, "GON_HESAP", (String) row[1]);

				String rcvMbrId = TradeUtil.getMemberId((String) row[2]);

				spout.put("TABLE", i, "ALAN_UYE", rcvMbrId);
				spout.put("TABLE", i, "ALAN_HESAP", TradeUtil.getAccId(rcvMbrId, (String) row[3]));
				spout.put("TABLE", i, "MIC", (String) row[4]);
				spout.put("TABLE", i, "ISIN", (String) row[5]);
				spout.put("TABLE", i, "EK_TANIM", ((SecAdditionalDef) session.get(SecAdditionalDef.class, (String) row[6])).getAddDefCode());
				spout.put("TABLE", i, "ADET", (BigDecimal) row[7]);
				spout.put("TABLE", i, "OSBA_OID", (String) row[8]);
				spout.put("TABLE", i, "FON_KODU", (String) row[9]);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * OI10R_COLLECT_NOTIF_INFORMATION
	 * 
	 * @param spIn
	 * @return spOut
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OI10R_COLLECT_NOTIF_INFORMATION)
	public SP collectNotifInformation(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			String mkkInsCode = spIn.getAsString("MKK_INST_CODE");

			if (mkkInsCode.equals(KSPConstants.OZEL_SEKTOR_BORC_KAPAMA_TALIMATI))
				spOut.put("TEMPLATE_ACC", KSPConstants.HESAP_NO_OSTH);
			else if (mkkInsCode.equals(KSPConstants.OZEL_SEKTOR_BORC_KAPAMA_TALIMATI_OTHNC))
				spOut.put("TEMPLATE_ACC", KSPConstants.HESAP_NO_OSTHNC);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/**
	 * Repo borç kapama csv
	 * 
	 * @servicename OI10R_GIRIS_KAYDET_CSV
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OI10R_GIRIS_KAYDET_CSV)
	public SP girisKaydetCSV(SP spIn) throws KSPException {
		Session session = null;
		SP spout = new SP();

		String msgOID = spIn.getAsString("MESSAGE_OID");
		String messageId = spIn.getAsString("MESSAGE_ID");
		String sendRef = spIn.getAsString("SENDER_REFERENCE");
		String sendMember = spIn.getAsString("SENDER_MEMBER");
		String sender = spIn.getAsString("SENDER");
		String csvString = spIn.getAsString("CSV");
		CsvReader csv = null;
		String csvRow = "";
		SP bag = new SP();

		try {
			session = HibernateUtil.getSession();

			csv = CsvReader.parse(csvString);
			if (csv != null)
				while (csv.readRecord()) {
					try {
						csvRow = csv.getRawRecord();

						bag.put("ORDER_INDEX", csv.get(0));
						bag.put("GON_UYE", csv.get(1));
						bag.put("GON_HESAP", csv.get(2));
						bag.put("GON_ALT_HESAP", csv.get(3));
						bag.put("ALAN_UYE", csv.get(4));
						bag.put("ALAN_HESAP", csv.get(5));
						bag.put("ALAN_ALT_HESAP", csv.get(6));
						bag.put("FON_KODU", csv.get(7));
						bag.put("MIC", csv.get(8));
						bag.put("ISIN", csv.get(9));
						bag.put("EK_TANIM", csv.get(10));
						bag.put("ADET", csv.get(11));

						bag.put("INST_CODE", KSPConstants.OZEL_SEKTOR_REPO_TALIMATI);

						bag.put("ISLEM_TIPI", ISLEM_REPO);
						bag.put("MESSAGE_OID", msgOID);
						bag.put("MESSAGE_ID", messageId);
						bag.put("SENDER_REFERENCE", sendRef);
						bag.put("SENDER_MEMBER", sendMember);
						bag.put("PURPOSE", TradeConstants.PURPOSE_OI10_REPO_GIRIS);
						bag.put("SENDER", sender);
						bag.put("SENDER_TYPE", spIn.getAsString("SENDER_TYPE"));
						bag.put("TYPE", TradeConstants.OI_MESSAGE_TYPE);
						bag.setServiceName(MksServiceEnum.OI10R_GIRIS_KAYDET);
						ServiceExecuter.executeInNewTx(bag);
						MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, bag.getAsString("ORDER_INDEX"), csvRow, null);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, e);
						MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, bag.getAsString("ORDER_INDEX"), csvRow, e);
					}
				}
			session.flush();

			TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, spIn);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "OI10R >> ", e);
			TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(new KSPException(e).getCode(), spIn);
		}
		finally {
			if (csv != null)
				csv.close();
		}

		return spout;
	}

}