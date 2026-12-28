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
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.BorcKapamaRepo;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Trade)
public class OI110 implements KSPConstants {
	/**
	 * OI110_APPROVE_OST_BORC_KAPAMA_REPO
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OI110_APPROVE_OST_BORC_KAPAMA_REPO)
	public SP approve(SP spIn) throws KSPException {
		Session session = null;
		String orderIndex = "1";
		try {
			session = HibernateUtil.getSession();

			String lastExecutionTime;
			if (spIn.existsKey("FROM_OI110WS") && spIn.get("FROM_OI110WS").toBoolean())
				lastExecutionTime = CacheUtil.getGeneralParamByKeyCode("OSBA_ALACAK_DAGITIM_SON_SAATI", "180000").getKeyValue();
			else
				lastExecutionTime = CacheUtil.getGeneralParamByKeyCode("OSBA_BORC_KAPATMA_SON_SAATI", "180000").getKeyValue();

			MKKDateTime now = new MKKDateTime(false);
			if (MKKDateTimeUtil.isAfterTime(now, new MKKDateTime(lastExecutionTime)))
				throw new KSPException(ErrorConstants.OI12_errorCode);

			String instCode = spIn.existsKey("INST_CODE") ? spIn.getAsString("INST_CODE") : null;
			String senderType = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE);
			String messageType = spIn.getAsString(KSPConstants.MESSAGE_PARAM_TYPE);
			String purpose = spIn.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);

			BorcKapamaRepo bkr = session.get(BorcKapamaRepo.class, spIn.getAsString("OSBA_OID"));

			// OI01 OST_BORC_KAPAMA_REPO listesinde kaydın durum kodu GR=Giriş olmalıdır.
			if (!KSPConstants.OP_STAT_GIRIS.equals(bkr.getOpStat())) {
				throw new KSPException(ErrorConstants.OI01_errorCode, "");
			}

			// OR40 ISIN-MIC Geçerlilik kontrolü yapılır.
			TradeUtil.call_SECURITIES_VALIDATE_ISIN_MIC(bkr.getIsinsMic().getIsin().getIsin(), bkr.getIsinsMic().getMic().getMic(), senderType, messageType, purpose)
					.getAsString("ISIN_MIC_OID");

			// OR44 Gönderen Aracı kurum Üye Geçerlilik kontrolü yapılır.
			TradeUtil.call_ACCOUNT_VALIDATE_MEMBER(CacheHelper.getCacheByOid(bkr.getSdrMbrIdOid(), Member.class).getMbrId(), senderType, messageType, purpose, KSPConstants.SENDER, "");
			TradeUtil.call_ACCOUNT_VALIDATE_MEMBER(CacheHelper.getCacheByOid(bkr.getRcvMbrIdOid(), Member.class).getMbrId(), senderType, messageType, purpose, KSPConstants.RECEIVER, "");

			// OR42 Ek Tanım Geçerlilik kontrolü yapılır.
			TradeUtil.validateSecAddDefCode(spIn.getAsString("EK_TANIM"), CacheHelper.getCacheByOid(bkr.getSdrMbrIdOid(), Member.class).getMbrId(), spIn.getAsString("SENDER_TYPE"),
					spIn.getAsString("TYPE"), spIn.getAsString("PURPOSE"), "S");

			spIn.put("ISIN", bkr.getIsinsMic().getIsin().getIsin());
			spIn.put("MIC", bkr.getIsinsMic().getMic().getMic());

			bkr.setOpStat(KSPConstants.OP_STAT_ONAY);

			orderIndex = spIn.existsKey("ORDER_INDEX") ? spIn.getAsString("ORDER_INDEX") : orderIndex;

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
					bkr.getIsinsMic().getObjid(),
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

			TradeUtil.makeSuccessNotification(spIn, orderIndex, false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.OI110_GIRIS_KAYDET)
	public static SP createEntry(SP spIn) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();

			String lastExecutionTime;
			if (spIn.existsKey("FROM_OI110WS") && spIn.get("FROM_OI110WS").toBoolean())
				lastExecutionTime = CacheUtil.getGeneralParamByKeyCode("OSBA_ALACAK_DAGITIM_SON_SAATI", "180000").getKeyValue();
			else
				lastExecutionTime = CacheUtil.getGeneralParamByKeyCode("OSBA_BORC_KAPATMA_SON_SAATI", "180000").getKeyValue();

			MKKDateTime now = new MKKDateTime(false);
			if (MKKDateTimeUtil.isAfterTime(now, new MKKDateTime(lastExecutionTime)))
				throw new KSPException(ErrorConstants.OI12_errorCode);

			if (spIn.existsKey("FON_KODU") && StringUtils.isEmpty(spIn.getAsString("FON_KODU"))) {
				spIn.remove("FON_KODU");
			}
			String sdrMbrId = spIn.getAsString("GON_UYE");
			String sdrAccNo = spIn.getAsString("GON_HESAP");
			String sdrSubAccCode = spIn.getAsString("GON_ALT_HESAP");
			String sdrBic = spIn.existsKey("GON_BIC") ? spIn.getAsString("GON_BIC") : "";

			String rcvMbrId = spIn.getAsString("ALAN_UYE");
			String rcvAccNo = spIn.getAsString("ALAN_HESAP");
			String rcvSubAccCode = spIn.getAsString("ALAN_ALT_HESAP");
			String rcvBic = spIn.existsKey("ALAN_BIC") ? spIn.getAsString("ALAN_BIC") : "";

			String addDefCode = spIn.getAsString("EK_TANIM");
			String isin = spIn.getAsString("ISIN");
			String mic = spIn.existsKey("MIC") ? spIn.getAsString("MIC") : null;

			BigDecimal amount = spIn.get("ADET").toBigDecimal();
			String fundCode = spIn.existsKey("FON_KODU") ? spIn.getAsString("FON_KODU") : null;
			String opType = spIn.existsKey("ISLEM_TIPI") ? spIn.getAsString("ISLEM_TIPI") : "";

			String senderType = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE);
			String messageType = spIn.getAsString(KSPConstants.MESSAGE_PARAM_TYPE);
			String purpose = spIn.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);

			String sdrMbrIdOid = "";
			if (StringUtils.isNotEmpty(sdrBic)) {
				sdrMbrIdOid = TradeUtil.getMbrIdOidFromMbrBicCode(sdrBic, KSPConstants.BIC_CODE_BRANCH);
				sdrMbrId = CacheHelper.getCacheByOid(sdrMbrIdOid, Member.class).getMbrId();
			}
			else {
				// OR44 Gönderen Aracı kurum Üye Geçerlilik kontrolü yapılır.
				sdrMbrIdOid = TradeUtil.call_ACCOUNT_VALIDATE_MEMBER(sdrMbrId, senderType, messageType, purpose, KSPConstants.SENDER, "").getAsString("MBR_OID");
			}

			String rcvMbrIdOid = "";
			if (StringUtils.isNotEmpty(rcvBic)) {
				if (!StringUtils.equals(spIn.getAsString("ID_TYPE"), TradeConstants.ID_TYPE_SEED)) {
					rcvMbrIdOid = TradeUtil.getMbrIdOidFromMbrBicCode(rcvBic, KSPConstants.BIC_CODE_BRANCH);
					rcvMbrId = CacheHelper.getCacheByOid(rcvMbrIdOid, Member.class).getMbrId();
				}
				else
					rcvMbrIdOid = TradeUtil.call_ACCOUNT_VALIDATE_MEMBER(rcvMbrId, senderType, messageType, purpose, KSPConstants.SENDER, "").getAsString("MBR_OID");
			}
			else {
				// OR44 Gönderen Aracı kurum Üye Geçerlilik kontrolü yapılır.
				rcvMbrIdOid = TradeUtil.call_ACCOUNT_VALIDATE_MEMBER(rcvMbrId, senderType, messageType, purpose, KSPConstants.SENDER, "").getAsString("MBR_OID");
			}

			// OR40 ISIN-MIC Geçerlilik kontrolü yapılır.
			String isinMicOid = TradeUtil.call_SECURITIES_VALIDATE_ISIN_MIC(isin, mic, senderType, messageType, purpose).getAsString("ISIN_MIC_OID");

			IsinsMic im = session.get(IsinsMic.class, isinMicOid);
			
			if(StringUtils.equals(CacheUtil.getGeneralParamValue(KSPConstants.GENERAL_PARAM_OI_10_SATIS_SEKLI, KSPConstants.EVET), KSPConstants.EVET) && StringUtils.equals(im.getIsin().getSatisSekli(), KSPConstants.STAT_EVET) ) {				
				throw new KSPException(ErrorConstants.OI13_errorCode, "İşlem yapılan kıymetin satış şekli \"Tahsisli Satış\" ise işlem yapılamaz");				
			}

			// Y001 Gönderen Yatırımcı hesap numarası üye koduna ait olmalıdır.
			String sdrAccOid = "";
			try {
				sdrAccOid = TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(sdrMbrId, sdrAccNo).getAsString("ACC_OID");
			}
			catch (Exception ex) {
				throw new KSPException(ErrorConstants.Y001_errorCode, "");
			}

			BorcKapamaRepo bkr = new BorcKapamaRepo();
			bkr.setSdrSubAccOid(TradeUtil.getSubAccOid(sdrSubAccCode));
			bkr.setRcvMbrIdOid(rcvMbrIdOid);
			bkr.setRcvAccIdOid(TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(rcvMbrId, rcvAccNo).getAsString("ACC_OID"));
			bkr.setRcvSubAccOid(TradeUtil.getSubAccOid(rcvSubAccCode));
			bkr.setAddDefCodeOid(TradeUtil.getAddDefOid(addDefCode));
			bkr.setIsinOid(im.getIsin().getObjid());
			bkr.setMicOid(im.getMic().getObjid());
			bkr.setSdrMbrIdOid(sdrMbrIdOid);
			bkr.setSdrAccIdOid(sdrAccOid);
			bkr.setFundCode(fundCode);
			bkr.setAmount(amount);
			bkr.setOpType(opType);

			bkr.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			bkr.setOpStat(KSPConstants.OP_STAT_GIRIS);
			bkr.setIsinsMic(im);
			session.save(bkr);
			session.flush();

			boolean hasApprovePriv = false;
			SP tmp = new SP();
			tmp.put("MBR_ID", sdrMbrId);
			tmp.put("MSG_TYPE", BORC_ALACAK);
			tmp.put("USER_CODE", spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER));
			tmp.put("MSG_PURPOSE", TradeConstants.PURPOSE_OI12_BORC_KAPAMA_ONAY);
			tmp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);

			SP tmpApr = ServiceExecuter.execute(tmp);
			hasApprovePriv = tmpApr.existsKey("AUTH_ID_OID");

			if (hasApprovePriv) {
				spIn.remove("MSG_FUNCTION_OID");
				spIn.put("OSBA_OID", bkr.getObjid());
				spIn.setServiceName(MksServiceEnum.OI110_APPROVE_OST_BORC_KAPAMA_REPO);
				ServiceExecuter.execute(spIn);
			}
			else {

				if (rcvAccNo.equals(KSPConstants.HESAP_NO_OTH))
					spIn.put("TEMPLATE_ACC", KSPConstants.HESAP_NO_OSTH);
				else
					spIn.put("TEMPLATE_ACC", KSPConstants.HESAP_NO_OSTHNC);

				TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, spIn);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "OI110 GIRIS: sürecinde alınan hata :", new KSPException(e));
			TradeUtil.makeErrorNotification(spIn, "", true, e);
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * OI110_CANCEL_OST_BORC_KAPAMA_REPO
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OI110_CANCEL_OST_BORC_KAPAMA_REPO)
	public SP cancel(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			BorcKapamaRepo bkr = null;
			bkr = session.get(BorcKapamaRepo.class, spIn.getAsString("OSBA_OID"));

			if (!KSPConstants.OP_STAT_GIRIS.equals(bkr.getOpStat())) {
				throw new KSPException(ErrorConstants.OI01_errorCode, "");
			}

			bkr.setOpStat(KSPConstants.OP_STAT_IPTAL);

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * OI110_GET_BALANCES_SEC_OST
	 * 
	 * @param spIn{UYE,HESAP,ALT_HESAP,ISIN}
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OI110_GET_BALANCES_SEC_OST)
	public SP getBalancesSecOst(SP spIn) throws KSPException {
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
	 * OI110_LIST_GR_OST_BORC_KAPAMA_REPO
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OI110_LIST_GR_OST_BORC_KAPAMA_REPO)
	public SP onayBekleyenListele(SP spIn) throws KSPException {
		Session session = null;
		SP spout = new SP();
		List<String[]> result = null;
		try {
			String mbrId = spIn.getAsString("UYE");
			String accNo = spIn.getAsString("HESAP");
			String isin = spIn.getAsString("ISIN");
			String opType = spIn.getAsString("ISLEM_TIPI");
			StringBuilder qStr = new StringBuilder();
			session = HibernateUtil.getSession();

			qStr.append("select ");
			qStr.append("mbr.mbrId ,");
			qStr.append("aim.mbrAccNo ,");
			qStr.append("bkr.rcvMbrIdOid ,");
			qStr.append("bkr.rcvAccIdOid , ");
			qStr.append("mc.mic ,");
			qStr.append("isn.isin ,");
			qStr.append("bkr.addDefCodeOid ,");
			qStr.append("bkr.amount ,");
			qStr.append("bkr.objid ,");
			qStr.append("bkr.fundCode,  ");
			qStr.append("bkr.rcvAccIdOid  ");
			qStr.append("from BorcKapamaRepo bkr, AccsInMbr aim ,  IsinsMic im,  Member mbr,  Isin isn,  Mic mc, Account acc where ");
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

			int i;
			for (i = 0; i < result.size(); i++) {
				Object[] row = (Object[]) result.get(i);
				spout.put("TABLE", i, "GON_UYE", (String) row[0]);
				spout.put("TABLE", i, "GON_HESAP", (String) row[1]);

				String rcvMbrId = TradeUtil.getMemberId((String) row[2]);
				SP spRcvAcc = TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccOid(rcvMbrId, (String) row[10]);

				spout.put("TABLE", i, "ALAN_UYE", rcvMbrId);
				spout.put("TABLE", i, "ALAN_HESAP", spRcvAcc.getAsString("ACC_NO"));
				spout.put("TABLE", i, "MIC", (String) row[4]);
				spout.put("TABLE", i, "ISIN", (String) row[5]);
				spout.put("TABLE", i, "EK_TANIM", ((SecAdditionalDef) session.get(SecAdditionalDef.class, (String) row[6])).getAddDefCode());
				spout.put("TABLE", i, "ADET", (BigDecimal) row[7]);
				spout.put("TABLE", i, "OSBA_OID", (String) row[8]);
				spout.put("TABLE", i, "FON_KODU", (String) row[9]);
			}
			spout.put("ROW_COUNT", i);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * OSBA Borç Kapama CSV
	 * 
	 * @servicename OI110_GIRIS_KAYDET_CSV
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OI110_GIRIS_KAYDET_CSV)
	public SP processCSV(SP spIn) throws KSPException {

		Session session = null;
		SP spout = new SP();

		String msgOID = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
		String csvString = spIn.getAsString("CSV");
		String instCode;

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
						bag.put("MIC", csv.get(7));
						bag.put("ISIN", csv.get(8));
						bag.put("EK_TANIM", csv.get(9));
						bag.put("ADET", csv.get(10));

						String rcvAccNo = bag.getAsString("ALAN_HESAP");

						if (!rcvAccNo.equals(HESAP_NO_OTH) && !rcvAccNo.equals(HESAP_NO_OTHNC)) {
							throw new KSPException(ErrorConstants.OI09_errorCode, "Alan hesap OTH olmalıdır.");
						}

						if (TradeConstants.HESAP_NO_OTH.equals(rcvAccNo))
							instCode = KSPConstants.OZEL_SEKTOR_BORC_KAPAMA_TALIMATI;
						else if (TradeConstants.HESAP_NO_OTHNC.equals(rcvAccNo))
							instCode = KSPConstants.OZEL_SEKTOR_BORC_KAPAMA_TALIMATI_OTHNC;
						else
							instCode = KSPConstants.OZEL_SEKTOR_BORC_KAPAMA_TALIMATI;

						bag.put("ISLEM_TIPI", ISLEM_BORC_KAPAMA);
						bag.put("MESSAGE_OID", spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
						bag.put("MESSAGE_ID", spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
						bag.put("SENDER_REFERENCE", spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE));
						bag.put("SENDER_MEMBER", spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE));
						bag.put("SENDER", spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER));
						bag.put("SENDER_TYPE", spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE));
						bag.put("INST_CODE", instCode);
						bag.put("TYPE", BORC_ALACAK);
						bag.put("PURPOSE", TradeConstants.PURPOSE_OI10_BORC_KAPAMA_GIRIS);
						bag.setServiceName(MksServiceEnum.OI110_GIRIS_KAYDET);
						ServiceExecuter.executeInNewTx(bag);
						MessageDetailUtil.createMessageDetailWithTx(msgOID, bag.getAsString("ORDER_INDEX"), csvRow, null);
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
			MkkLogger.log(MkkLevel.WARN, "", e);
			TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(new KSPException(e).getCode(), spIn);
		}
		finally {
			if (csv != null)
				csv.close();
		}
		return spout;
	}

}