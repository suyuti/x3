package tr.com.mkk.ksp.redemption;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.EarlyRedemptionRequest;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.OSTDesc;

/**
 * @author fyesiltas
 * 
 */
@Component(name = MksComponent.Redemption)
public class IK40 {

	/**
	 * <b>Servis adi: </b>DIBS_ITFA_IK40_DEMAND_ENTER_TG <br>
	 * <b>Amac: </b>erken itfa talep GIRIS servisi <br>
	 * <b>Spec: </b>IK40 (https://confluence.mkk.com.tr/x/JIay) <br>
	 * <b>Input: </b>MEMBER,ISIN,ACCOUNT,NOMINAL,AMOUNT,ADD_DEF_CODE,
	 * START_DATE,END_DATE,APPROVE_USER,MESSAGE_OID <br>
	 * <b>Output:-
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK40_DEMAND_ENTER_TG)
	public SP processDemandEnterTG(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		BigDecimal refNo;

		try {
			String member = spin.getAsString("MEMBER");
			if (StringUtils.isEmpty(member))
				throw new KSPException(ErrorConstants.IK43_errorCode, "Böyle bir kayıt bulunmamaktadır.");

			String isin = spin.getAsString("ISIN");
			String account = spin.getAsString("ACCOUNT");
			String addDefCode = spin.getAsString("ADD_DEF_CODE");
			String addDefCodeOid = RedemptionUtil.getAddDefCodeOid(addDefCode);
			BigDecimal nominal = spin.get("NOMINAL").toBigDecimal();
			BigDecimal amount = spin.get("AMOUNT").toBigDecimal();
			if (amount.compareTo(new BigDecimal(0)) == 0)
				throw new KSPException(ErrorConstants.IK44_errorCode, "İşlem adedi girilmiş olmalıdır.");

			String strStartDate = spin.getAsString("START_DATE");
			MKKDateTime startDate = new MKKDateTime(strStartDate);
			String strEndDate = spin.getAsString("END_DATE");
			MKKDateTime endDate = new MKKDateTime(strEndDate);
			String approveUser = spin.getAsString("APPROVE_USER");
			String approveUserOid = RedemptionUtil.getDefinedUser(approveUser).getAsString("USER_OID");
			MKKDateTime today = new MKKDateTime(true);

			session = HibernateUtil.getSession();

			String isinMicOid = RedemptionUtil.getIsinMicOid(isin, "XIST");

			String mbrIdOid = null;
			SP mbrIdOidSP = RedemptionUtil.call_ACCOUNT_GET_MEMBER(member, "");
			if (mbrIdOidSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

			String subAccOid = RedemptionUtil.getSubAccountOidFromCode("SERB");
			SP accSP = RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(member, account);
			String accountOid = accSP.getAsString("ACC_OID");

			StringBuilder strBuf = new StringBuilder();
			strBuf.append(" select err.objid " +
					" from EarlyRedemptionRequest as err " +
					" where err.mbrIdOid = :mbrIdOid " +
					" and err.accIdOid = :accIdOid " +
					" and err.subAccOid = :subAccOid " +
					" and err.isinMicOid = :isinMicOid " +
					" and err.addDefCodeOid = :addDefCodeOid " +
					" and err.apFlag = 'A' " +
					" and err.opType = 'TG' " +
					" and err.opStat = 'GR' ");
			Query<?> query = session.createQuery(strBuf.toString());
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("accIdOid", accountOid);
			query.setParameter("subAccOid", subAccOid);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("addDefCodeOid", addDefCodeOid);
			if (query.iterate().hasNext())
				throw new KSPException(ErrorConstants.IK31_errorCode,
						"Erken itfa talepleri listesinde aynı bilgileri taşıyan giriş durumunda kayıt olmamalıdır.");

			if (amount.compareTo(nominal) == 1)
				throw new KSPException(ErrorConstants.IK32_errorCode, "İşlem adedi bakiyeden büyük olmamalıdır.");

			StringBuilder strBufOST = new StringBuilder();
			strBufOST.append(" select od.objid " +
					" from Isin isin, SecClasses sc, SecType st, OSTDesc od, DIBSDesc dd " +
					" where isin.detClassCode = st.secTypeCode " +
					" and dd.ostDescOid = od.objid " +
					" and dd.isinOid = isin.objid " +
					" and st.secClassCodeOid = sc.objid " +
					" and sc.secClassCode = 'OST' " +
					" and isin.isin = :isin ");

			Query<?> queryOST = session.createQuery(strBufOST.toString());
			queryOST.setParameter("isin", isin);
			if (!queryOST.iterate().hasNext())
				throw new KSPException(ErrorConstants.IK33_errorCode, "Seçilen ISIN için sistemde tanımlı erken itfa bilgisi bulunmamaktadır.");

			if (MKKDateTimeUtil.isAfterDate(today, endDate))
				throw new KSPException(ErrorConstants.IK34_errorCode, "Güncel tarih küçük eşit Talep bitiş tarihi olmalıdır.");

			if (MKKDateTimeUtil.isAfterDate(startDate, today))
				throw new KSPException(ErrorConstants.IK35_errorCode, "Güncel tarih talep başlangıç tarihinden büyük eşit olmalıdır.");

			EarlyRedemptionRequest err = new EarlyRedemptionRequest();
			err.setMbrIdOid(mbrIdOid);
			err.setAccIdOid(accountOid);
			err.setSubAccOid(subAccOid);
			err.setIsinMicOid(isinMicOid);
			err.setAddDefCodeOid(addDefCodeOid);
			err.setAmount(amount);
			err.setRequestDate(new MKKDateTime().getDateTime());
			err.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
			err.setOpStat("GR");
			err.setOpType("TG");
			err.setApFlag("A");
			err.setMbrUserOid(approveUserOid);
			long refKey = Long.parseLong(HibernateUtil.sequenceGenerator("SEQ_BANKRUPT_REF_NO"));

			err.setRefKey(new BigDecimal(refKey));
			refNo = err.getRefKey();
			spout.put("REF_KEY", refNo);// referans no gönderiliyor

			Isin x = RedemptionUtil.getIsinByIsinMicOid(isinMicOid);
			err.setIhMbrIdOid(x.getMbrIdOid());

			session.save(err);
			session.flush();

			/** Bildirim yapılır. */
			RedemptionUtil.call_NOTIFICATION(spin, String.valueOf(1), ErrorConstants._0000_errorCode, "HATASIZ", true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>DIBS_ITFA_IK40_DEMAND_CANCEL_TGO <br>
	 * <b>Amac: </b>erken itfa talep giris ONAY servisi <br>
	 * <b>Spec: </b>IK40 (https://confluence.mkk.com.tr/x/JIay) <br>
	 * <b>Input: </b>
	 * MEMBER,ISIN,ACCOUNT,DEMAND_AMOUNT,ERR_OBJID,ADD_DEF_CODE,APPROVE_USER,
	 * REF_KEY, MESSAGE_OID <br>
	 * <b>Output:-
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK40_DEMAND_APPROVE_TGO)
	public SP processDemandApproveTGO(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			String member = spin.getAsString("MEMBER");
			if (StringUtils.isEmpty(member))
				throw new KSPException(ErrorConstants.IK43_errorCode, "Böyle bir kayıt bulunmamaktadır.");
			String isin = spin.getAsString("ISIN");
			String account = spin.getAsString("ACCOUNT");
			BigDecimal amount = spin.get("DEMAND_AMOUNT").toBigDecimal();
			String errObjid = spin.getAsString("ERR_OBJID");
			String addDefCode = spin.getAsString("ADD_DEF_CODE");
			String addDefCodeOid = RedemptionUtil.getAddDefCodeOid(addDefCode);
			String approveUser = spin.getAsString("APPROVE_USER");
			String approveUserOid = RedemptionUtil.getDefinedUser(approveUser).getAsString("USER_OID");
			String refKey = spin.getAsString("REF_KEY");
			MKKDateTime today = new MKKDateTime(true);

			session = HibernateUtil.getSession();
			String isinMicOid = RedemptionUtil.getIsinMicOid(isin, "XIST");

			String mbrIdOid = null;
			SP mbrIdOidSP = RedemptionUtil.call_ACCOUNT_GET_MEMBER(member, "");
			if (mbrIdOidSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

			String subAccOid = RedemptionUtil.getSubAccountOidFromCode("SERB");
			SP accSP = RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(member, account);
			String accountOid = accSP.getAsString("ACC_OID");

			StringBuilder strBuf = new StringBuilder();
			strBuf.append(" select err.objid " +
					" from EarlyRedemptionRequest as err " +
					" where err.mbrIdOid = :mbrIdOid " +
					" and err.accIdOid = :accIdOid " +
					" and err.subAccOid = :subAccOid " +
					" and err.isinMicOid = :isinMicOid " +
					" and err.addDefCodeOid = :addDefCodeOid " +
					" and err.apFlag = 'A' " +
					" and err.opType = 'TG' " +
					" and err.opStat = 'GR' ");
			Query<?> query = session.createQuery(strBuf.toString());
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("accIdOid", accountOid);
			query.setParameter("subAccOid", subAccOid);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("addDefCodeOid", addDefCodeOid);
			if (!query.iterate().hasNext())
				throw new KSPException(ErrorConstants.IK36_errorCode, "Giriş durumunda kayıt olmalıdır. ");

			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append("select b.balance " +
					" from Balance b, AccsInMbr aim, IsinsMic im, SubAccount sa " +
					" where b.isinMicOid = im.objid " +
					" and b.accountOid = aim.account.objid " +
					" and b.mbrIdOid = aim.memberByMbrIdOid.objid " +
					" and b.subAccountOid = sa.objid " +
					" and b.isLast = 'E' " +
					" and b.addDefCodeOid = :addDefCodeOid " +
					" and sa.subAccCode = 'SERB' " +
					" and im.isin.isin = :isin " +
					" and aim.memberByMbrIdOid.mbrId = :member " +
					" and aim.mbrAccNo = :account ");

			Query<?> querySql = session.createQuery(sqlStr.toString());

			querySql.setParameter("isin", isin);
			querySql.setParameter("member", member);
			querySql.setParameter("account", account);
			querySql.setParameter("addDefCodeOid", addDefCodeOid);

			List list = querySql.list();
			BigDecimal balance = (BigDecimal) list.get(0);
			if (amount.compareTo(balance) == 1)
				throw new KSPException(ErrorConstants.IK32_errorCode, "İşlem adedi bakiyeden büyük olmamalıdır.");

			StringBuilder strBufOST = new StringBuilder();
			strBufOST.append(" select od " +
					" from Isin isin, SecClasses sc, SecType st, OSTDesc od, DIBSDesc dd " +
					" where isin.detClassCode = st.secTypeCode " +
					" and dd.ostDescOid = od.objid " +
					" and dd.isinOid = isin.objid " +
					" and st.secClassCodeOid = sc.objid " +
					" and sc.secClassCode = 'OST' " +
					" and isin.isin = :isin ");

			Query<?> queryOST = session.createQuery(strBufOST.toString());
			queryOST.setParameter("isin", isin);
			List listOST = queryOST.list();
			OSTDesc ostObject = (OSTDesc) listOST.get(0);

			String strEndDate = MKKDateTimeUtil.formatAsMKKDate(ostObject.getErkenItfaTalepSon());
			MKKDateTime endDate = new MKKDateTime(strEndDate);
			if (MKKDateTimeUtil.isAfterDate(today, endDate))
				throw new KSPException(ErrorConstants.IK34_errorCode, "Güncel tarih küçük eşit Talep bitiş tarihi olmalıdır.");

			EarlyRedemptionRequest oldErr = session.get(EarlyRedemptionRequest.class, errObjid);
			oldErr.setApFlag("P");
			session.update(oldErr);
			session.flush();

			EarlyRedemptionRequest errNew = (EarlyRedemptionRequest) oldErr.clone();
			errNew.setOpStat("GO");
			errNew.setApFlag("A");
			errNew.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
			errNew.setMbrUserOid(approveUserOid);

			Isin x = RedemptionUtil.getIsinByIsinMicOid(isinMicOid);
			errNew.setIhMbrIdOid(x.getMbrIdOid());

			errNew.setRefKey(new BigDecimal(refKey));

			session.save(errNew);
			session.flush();

			querySql = session.createQuery("select i from Isin i where i.isin =:isin ");
			querySql.setParameter("isin", isin);

			Isin ihracciIsin = (Isin) querySql.list().get(0);

			String ihracciUye = null;
			SP ihracciUyeSP = RedemptionUtil.call_ACCOUNT_GET_MEMBER("", ihracciIsin.getMbrIdOid());
			if (ihracciUyeSP.existsKey("MBR_ID"))
				ihracciUye = ihracciUyeSP.getAsString("MBR_ID");

			/** Bildirim yapılır. */
			spin.put("EARLY_DATE", ostObject.getErkenItfaOdemeTarihi().toString());
			spin.put("EARLY_RATE", ostObject.getErkenItfaOrani().toString());
			spin.put("START_DATE", ostObject.getErkenItfaTalepBas().toString());
			spin.put("END_DATE", ostObject.getErkenItfaTalepSon().toString());
			spin.put("ISSUER_MEMBER", ihracciUye);
			spin.put("OP_TYPE", errNew.getOpType().toString());
			RedemptionUtil.call_NOTIFICATION(spin, String.valueOf(1), ErrorConstants._0000_errorCode, "HATASIZ", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>DIBS_ITFA_IK40_DEMAND_APPROVE_OTIGO <br>
	 * <b>Amac: </b>erken itfa onaylanmis talep iptal ONAY servisi <br>
	 * <b>Spec: </b>IK40 (https://confluence.mkk.com.tr/x/JIay) <br>
	 * <b>Input: </b>
	 * MEMBER,ISIN,ACCOUNT,DEMAND_AMOUNT,ERR_OBJID,ADD_DEF_CODE,APPROVE_USER,
	 * MESSAGE_OID <br>
	 * <b>Output:-
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK40_DEMAND_CANCEL_TGO)
	public SP processDemandCancelTGO(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			String member = spin.getAsString("MEMBER");
			if (StringUtils.isEmpty(member))
				throw new KSPException(ErrorConstants.IK43_errorCode, "Böyle bir kayıt bulunmamaktadır.");
			String isin = spin.getAsString("ISIN");
			String account = spin.getAsString("ACCOUNT");
			String errObjid = spin.getAsString("ERR_OBJID");
			String addDefCode = spin.getAsString("ADD_DEF_CODE");
			String addDefCodeOid = RedemptionUtil.getAddDefCodeOid(addDefCode);
			String approveUser = spin.getAsString("APPROVE_USER");
			String approveUserOid = RedemptionUtil.getDefinedUser(approveUser).getAsString("USER_OID");

			session = HibernateUtil.getSession();

			String isinMicOid = RedemptionUtil.getIsinMicOid(isin, "XIST");

			String mbrIdOid = null;
			SP mbrIdOidSP = RedemptionUtil.call_ACCOUNT_GET_MEMBER(member, "");
			if (mbrIdOidSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

			String subAccOid = RedemptionUtil.getSubAccountOidFromCode("SERB");
			SP accSP = RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(member, account);
			String accountOid = accSP.getAsString("ACC_OID");

			StringBuilder strBuf = new StringBuilder();
			strBuf.append(" select err.objid " +
					" from EarlyRedemptionRequest as err " +
					" where err.mbrIdOid = :mbrIdOid " +
					" and err.accIdOid = :accIdOid " +
					" and err.subAccOid = :subAccOid " +
					" and err.isinMicOid = :isinMicOid " +
					" and err.addDefCodeOid = :addDefCodeOid " +
					" and err.apFlag = 'A' " +
					" and err.opType = 'TG' " +
					" and err.opStat = 'GR' ");
			Query<?> query = session.createQuery(strBuf.toString());
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("accIdOid", accountOid);
			query.setParameter("subAccOid", subAccOid);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("addDefCodeOid", addDefCodeOid);
			if (!query.iterate().hasNext())
				throw new KSPException(ErrorConstants.IK36_errorCode, "Giriş durumunda kayıt olmalıdır. ");

			EarlyRedemptionRequest oldErr = session.get(EarlyRedemptionRequest.class, errObjid);
			oldErr.setApFlag("P");
			session.update(oldErr);
			session.flush();

			EarlyRedemptionRequest errNew = (EarlyRedemptionRequest) oldErr.clone();
			errNew.setOpStat("IP");
			errNew.setApFlag("A");
			errNew.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
			errNew.setMbrUserOid(approveUserOid);

			Isin x = RedemptionUtil.getIsinByIsinMicOid(isinMicOid);
			errNew.setIhMbrIdOid(x.getMbrIdOid());

			// errNew.setRefKey(refNo);

			session.save(errNew);
			session.flush();

			Query<?> querySql = session.createQuery("select i from Isin i where i.isin =:isin ");
			querySql.setParameter("isin", isin);

			Isin ihracciIsin = (Isin) querySql.list().get(0);

			String ihracciUye = null;
			SP ihracciUyeSP = RedemptionUtil.call_ACCOUNT_GET_MEMBER("", ihracciIsin.getMbrIdOid());
			if (ihracciUyeSP.existsKey("MBR_ID"))
				ihracciUye = ihracciUyeSP.getAsString("MBR_ID");

			StringBuilder strBufOST = new StringBuilder();
			strBufOST.append(" select od " +
					" from Isin isin, SecClasses sc, SecType st, OSTDesc od, DIBSDesc dd " +
					" where isin.detClassCode = st.secTypeCode " +
					" and dd.ostDescOid = od.objid " +
					" and dd.isinOid = isin.objid " +
					" and st.secClassCodeOid = sc.objid " +
					" and sc.secClassCode = 'OST' " +
					" and isin.isin = :isin ");

			Query<?> queryOST = session.createQuery(strBufOST.toString());
			queryOST.setParameter("isin", isin);
			List listOST = queryOST.list();
			OSTDesc ostObject = (OSTDesc) listOST.get(0);

			/** Bildirim yapılır. */
			spin.put("EARLY_DATE", ostObject.getErkenItfaOdemeTarihi().toString());
			spin.put("EARLY_RATE", ostObject.getErkenItfaOrani().toString());
			spin.put("START_DATE", ostObject.getErkenItfaTalepBas().toString());
			spin.put("END_DATE", ostObject.getErkenItfaTalepSon().toString());
			spin.put("ISSUER_MEMBER", ihracciUye);
			spin.put("OP_TYPE", errNew.getOpType().toString());
			RedemptionUtil.call_NOTIFICATION(spin, String.valueOf(1), ErrorConstants._0000_errorCode, "HATASIZ", true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

}