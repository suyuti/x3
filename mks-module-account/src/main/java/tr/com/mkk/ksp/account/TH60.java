package tr.com.mkk.ksp.account;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.AccountLogOperation;
import tr.com.mkk.ksp.account.orm.AccountNoUpdate;
import tr.com.mkk.ksp.account.orm.AccountUpdate;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.DeletedAccounts;
import tr.com.mkk.ksp.account.orm.DeletedAccountsInvestors;
import tr.com.mkk.ksp.account.orm.TempAccsInMbr;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * TH56 SİCİL BİRLEŞTİRME
 * 
 * @author okayan
 */
@Component(name = MksComponent.Account)
public class TH60 implements KSPConstants, ErrorConstants {

	/**
	 * ACCOUNT_UPDATE_MBR_ACC_NO
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_MBR_ACC_NO)
	public SP updateMbrAccNo(SP spin) throws KSPException {
		Session session = null;
		String seqNo = "";
		String msgOID = "";
		String sendRef = "";
		String sendMember = "";
		String purpose = "";
		boolean passTM672Control = false;
		try {
			String mbrId = spin.get(PARAM_KEY_MEMBER_ID).toString();
			String oldAccNo = spin.get(PARAM_KEY_OLD_ACC_NO).toString();
			String newAccNo = spin.get(PARAM_KEY_NEW_ACC_NO).toString();
			msgOID = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			sendRef = spin.getAsString(PARAM_KEY_SENDER_REFERENCE);
			sendMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			purpose = spin.getAsString(PARAM_KEY_PURPOSE);
			seqNo = (spin.existsKey(PARAM_KEY_ORDER_INDEX)) ? spin.getAsString(PARAM_KEY_ORDER_INDEX) : "1";

			session = HibernateUtil.getSession();

			if (!newAccNo.matches("[A-Za-z0-9]{1," + ACC_NO_LENGTH + "}+")) {
				throw new KSPException(Y206_errorCode,
						"Hesap No 15 basamak olmalı ve A-Z aralığında harfler ve 0-9 aralığında rakamlardan oluşmalıdır.");
			}

			// TH60.4.b.
			SP valBag = new SP();
			valBag.put(PARAM_KEY_ACC_NO, oldAccNo);
			valBag.put(PARAM_KEY_MEMBER_ID, mbrId);
			valBag.put(PARAM_KEY_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			valBag.put(PARAM_KEY_MSG_TYPE, KSPConstants.HESAP);
			valBag.put(PARAM_KEY_MSG_FUNCTION, AccountConstants.PURPOSE_ACCOUNT_UPDATE_MBR_ACC_NO_CSV);
			valBag.put(PARAM_KEY_SEND_OR_RECEIVE, SENDER);
			AccountUtil.validateAccount(valBag);

			Account acc = AccountUtil.getAccount(mbrId, newAccNo, true);
			if (null != acc) {
				throw new KSPException(Y229_errorCode, "Yeni Hesap No daha önceden açılmış olmamalıdır.");
			}
			AccsInMbr accsInMbrs = AccountUtil.getAccsInMbr(mbrId, oldAccNo);

			acc = AccountUtil.getAccount(mbrId, oldAccNo, true);

			if (acc != null && acc.getVob() != null && !acc.getVob().equals(HAYIR)
					&& AccountUtil.hasRegistry(acc.getObjid()).getAsString("STATUS").equals(EVET)) {
				throw new KSPException(TM719_errorCode, "Hesabın VOB bilgisi Evet olmamalıdır.");
			}

			if (acc != null) {
				DeletedAccounts delAcc = AccountUtil.getDeletedMbrAccNo(accsInMbrs.getMemberByMbrIdOid().getObjid(), newAccNo);

				if (acc.getAccType().equals(KSPConstants.HESAP_TIPI_NAMA) && null != delAcc) {
					SP out = InvestorUtil.getInvestorsByAccOid(new SP().put(PARAM_KEY_ACC_OID, AccountUtil.getAccount(mbrId, oldAccNo, true).getObjid()));
					List daiList = AccountUtil.getDeletedAccountInvestorsByDeletedAccount(delAcc);
					boolean equalRegNo = false;
					for (int k = 0; k < daiList.size(); k++) {
						equalRegNo = false;
						DeletedAccountsInvestors dai = (DeletedAccountsInvestors) daiList.get(k);
						for (int i = 0; i < out.getSize(PARAM_KEY_LIST); i++) {
							String regNo = out.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_REG_NO);
							if ((dai != null && (null != dai.getInvestor() && regNo.equals(Integer.toString(dai.getInvestor().getRegistryNo()))))
									|| dai == null) {
								equalRegNo = true;
								break;
							}

						}
						if (!equalRegNo)
							throw new KSPException(TM584_errorCode,
									"Eski hesaba ait sicil bilgisi, daha önce hesap no değişikliğe uğrayan yeni hesabın sicili ile aynı olmalıdır.");
					}
					passTM672Control = true;
				}
			}

			if (acc != null) {
				session.flush();
				String accOid = acc.getObjid();
				acc = session.get(Account.class, accOid);
				Iterator iterAccIden = acc.getAccountIdentities().iterator();
				if (iterAccIden.hasNext()) {

					DeletedAccounts delAccount = new DeletedAccounts();
					delAccount.setMbrAccNo(oldAccNo);
					delAccount.setDeleteDate(new MKKDateTime(true).toDateString());
					delAccount.setDeleteTime(new MKKDateTime(false).toTimeString(":"));
					delAccount.setMbrIdOid(accsInMbrs.getMemberByMbrIdOid().getObjid());
					delAccount.setMsgIdOid(msgOID);
					if (spin.existsKey(PARAM_KEY_FROM_CSV))
						delAccount.setProcessType(AccountConstants.ACC_LOG_OP_TH60CSV);
					else
						delAccount.setProcessType(AccountConstants.ACC_LOG_OP_TH60);
					delAccount.setAccPartnershipType(acc.getAccPartnershipType());
					delAccount.setAccountClass(acc.getAccountClass());
					delAccount.setRecordStatus(STATUS_ACTIVE);
					session.save(delAccount);

					iterAccIden = acc.getAccountIdentities().iterator();
					while (iterAccIden.hasNext()) {
						AccountIdentity accIdentity = (AccountIdentity) iterAccIden.next();

						DeletedAccountsInvestors deletedAccountsInvestors = new DeletedAccountsInvestors();
						deletedAccountsInvestors.setDeletedAccounts(delAccount);
						deletedAccountsInvestors.setInvestor(accIdentity.getInvestor());
						deletedAccountsInvestors.setMatchDate(accIdentity.getMatchDate());
						deletedAccountsInvestors.setPartnerPct(accIdentity.getPartnerPct());
						session.save(deletedAccountsInvestors);

					}
				}
			}

			DeletedAccounts delAcc = AccountUtil.getDeletedMbrAccNo(accsInMbrs.getMemberByMbrIdOid().getObjid(), newAccNo);
			if (delAcc != null && !passTM672Control) {
				String reusabilityPeriod = CacheUtil.getGeneralParamByKeyCode("DELETED_ACCOUNT_REUSABILITY_PERIOD", "10").getKeyValue();
				String[] args = { reusabilityPeriod };

				if (MKKDateTimeUtil.isAfterDate(
						MKKDateTimeUtil.addDays(new MKKDateTime(MKKDateTimeUtil.parseMKKDateFormattedString(delAcc.getDeleteDate())), 360 * Integer.parseInt(reusabilityPeriod)),
						new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.TM672_errorCode, "", args);
			}

			if (AccountUtil.call_MUTUALFUND_HAS_NONCOMPLETED_BATCH_OPERATION(mbrId, oldAccNo, YF_GIRIS)) {
				throw new KSPException(TM482_errorCode, "Hesaba ait GR durumunda yatırım fonu batch islemi bulunmamalıdır.");
			}

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put(PARAM_KEY_USER_CODE, spin.getAsString(PARAM_KEY_SENDER));
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString(PARAM_KEY_USER_OID);

			session.evict(accsInMbrs);

			accsInMbrs = AccountUtil.getAccsInMbr(mbrId, oldAccNo);

			accsInMbrs.setMbrAccNo(newAccNo);
			session.update(accsInMbrs);

			AccountUpdate accUpdate = new AccountUpdate();
			accUpdate.setUpdatedMemberByMbrIdOid(accsInMbrs.getMemberByMbrIdOid());
			accUpdate.setAccInMbr(accsInMbrs);
			accUpdate.setOldAccNo(oldAccNo);
			accUpdate.setNewAccNo(newAccNo);
			accUpdate.setMbrUserOid(mbrUserOid);
			accUpdate.setMsgIdOid(msgOID);
			accUpdate.setUpdatedMemberByMbrIdOid(AccountUtil.getMember(sendMember));
			AccountLogOperation logOp = AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_TH60);
			accUpdate.setOperation(logOp);

			session.save(accUpdate);

			AccountNoUpdate accNoAIMUpdate = new AccountNoUpdate();
			accNoAIMUpdate.setAccountUpdate(accUpdate);
			accNoAIMUpdate.setAimOid(accsInMbrs.getObjid());
			session.save(accNoAIMUpdate);

			TempAccsInMbr taim = AccountUtil.getTempAccInMbr(mbrId, oldAccNo, "");
			if (null != taim) {
				taim.setMbrAccNo(newAccNo);
				session.update(taim);
				AccountNoUpdate accNoUpdate = new AccountNoUpdate();
				accNoUpdate.setAccountUpdate(accUpdate);
				accNoUpdate.setTaimOid(taim.getObjid());
				session.save(accNoUpdate);
			}

			SP spMIBUpdates = AccountUtil.call_INSTRUCTION_UPDATE_MBR_ISIN_BALANCES_MBR_ACC_NO(accsInMbrs.getMemberByMbrIdOid().getObjid(), oldAccNo,
					newAccNo);
			for (int i = 0; i < spMIBUpdates.getSize(PARAM_KEY_TABLE); i++) {
				AccountNoUpdate accNoUpdate = new AccountNoUpdate();
				accNoUpdate.setAccountUpdate(accUpdate);
				accNoUpdate.setMibOid(spMIBUpdates.getAsString(PARAM_KEY_TABLE, i, "MIB_OBJID"));
				session.save(accNoUpdate);
			}

			/*
			 * PRT-16464 Takas takvimine gore guncel tarih ve guncel tarih+1 olan kayitlar yeni hesap no ile guncellenir..
			 */
			acc = AccountUtil.getAccount(mbrId, newAccNo,true);
			SP spIn = new SP();
			spIn.put(PARAM_KEY_CSD_ACC_ID_OID, acc.getObjid());
			spIn.put(PARAM_KEY_SETTLEMENT_DATE, new MKKDateTime(true).toDateString());
			spIn.put(PARAM_KEY_MBR_ACC_NO, newAccNo);
			spIn.setServiceName(MksServiceEnum.UPDATE_TRADE_MBR_ACC_NO);
			ServiceExecuter.execute(spIn);

			if (spin.existsKey(PARAM_KEY_FROM_CSV)) {
				String csvRow = spin.getAsString(PARAM_KEY_CSV_ROW);
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
			}
			AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, spin, false);
			session.flush();
			return new SP();
		}
		catch (Exception e) {
			if (spin.existsKey(PARAM_KEY_FROM_CSV)) {
				String csvRow = spin.getAsString(PARAM_KEY_CSV_ROW);
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, e);
				AccountUtil.makeNotification(new KSPException(e).getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spin, true);
			}
			ExceptionHandler.throwException(e);

		} 
		return null;
	}

	/**
	 * ACCOUNT_UPDATE_MBR_ACC_NO_CSV
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_MBR_ACC_NO_CSV)
	public SP updateMbrAccNoCSV(SP spin) throws KSPException {

		SP spout = new SP();
		String csvRow = "";
		String seqNo = "";
		String msgOID = "";
		CsvReader csv = null;
		try {
			msgOID = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			String messageId = spin.getAsString(PARAM_KEY_MESSAGE_ID);
			String sendRef = spin.getAsString(PARAM_KEY_SENDER_REFERENCE);
			String sendMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			String purpose = spin.getAsString(PARAM_KEY_PURPOSE);
			String csvString = spin.getAsString(PARAM_KEY_CSV);
			String sender = spin.getAsString(PARAM_KEY_SENDER);
			String type = spin.getAsString(PARAM_KEY_TYPE);
			String receiver = spin.getAsString(PARAM_KEY_RECEIVER);
			String senderType = spin.getAsString(PARAM_KEY_SENDER_TYPE);
			csv = CsvReader.parse(csvString);

			// PROCESS ORDERS.
			int csvRowCount = CsvUtil.getCsvRowCount(csvString);
			AccountUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgOID, String.valueOf(csvRowCount));
			SP spService = new SP();
			spService.put(PARAM_KEY_MESSAGE_OID, msgOID);
			spService.put(PARAM_KEY_MESSAGE_ID, messageId);
			spService.put(PARAM_KEY_SENDER, sender);
			spService.put(PARAM_KEY_RECEIVER, receiver);
			spService.put(PARAM_KEY_PURPOSE, purpose);
			spService.put(PARAM_KEY_TYPE, type);
			spService.put(PARAM_KEY_SENDER_TYPE, senderType);
			spService.put(PARAM_KEY_SENDER_REFERENCE, sendRef);
			spService.put(PARAM_KEY_SENDER_MEMBER, sendMember);

			HashMap mbrMap = new HashMap();
			HashSet accNoSet = new HashSet();
			while (csv.readRecord()) {

				// 1,EKN,12345710,12345711
				seqNo = csv.get(0); // Order Index
				String mbrId = csv.get(1); // Hesap açan üye kodu
				String oldAccNo = csv.get(2).toUpperCase();// Eski Hesap Numarası
				String newAccNo = csv.get(3).toUpperCase();// Yeni Hesap Numarası

				csvRow = csv.getRawRecord();
				spService.put(PARAM_KEY_CSV_ROW, csvRow);
				
				if (isPblkAccountBalanceGreaterThanZero(mbrId, oldAccNo, newAccNo)) {
					KSPException ex = new KSPException(ErrorConstants.TH899_errorCode, "PBLK alt hesabında bakiye bulunmamalıdır.");
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, ex);
					continue;
				}

				String accNo = csv.get(1) + "," + csv.get(2);
				if (accNoSet.contains(accNo)) {
					KSPException ex = new KSPException(ErrorConstants.TM655_errorCode,
					        "Eski hesap numarası için dosyada 1'den çok kayıt olmamalıdır");
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, ex);
					continue;
				}
				accNoSet.add(accNo);

				if (!mbrMap.containsKey(mbrId)) {
					mbrMap.put(mbrId, _0000_errorCode);
					SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, mbrId, KSPConstants.HESAP, purpose);
					if (authBag.isEmpty()) {
						KSPException ex = new KSPException(MY04_errorCode, "");
						MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, ex);
						mbrMap.put(mbrId, MY04_errorCode);
						continue;
					}

					try {
						SP valBag = new SP();
						valBag.put(PARAM_KEY_MEMBER_ID, mbrId);
						valBag.put(PARAM_KEY_USER_TYPE, senderType);
						valBag.put(PARAM_KEY_MSG_TYPE, KSPConstants.HESAP);
						valBag.put(PARAM_KEY_MSG_FUNCTION, AccountConstants.PURPOSE_ACCOUNT_UPDATE_MBR_ACC_NO_CSV);
						valBag.put(PARAM_KEY_SEND_OR_RECEIVE, SENDER);
						valBag.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
						ServiceExecuter.execute(valBag);
					}
					catch (KSPException ksp) {
						MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, ksp);
						mbrMap.put(mbrId, ksp.getCode());
						continue;
					}
				}
				else {
					if (!_0000_errorCode.equals(mbrMap.get(mbrId))) {
						KSPException ex = new KSPException(mbrMap.get(mbrId).toString(), "");
						MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, ex);
						mbrMap.put(mbrId, mbrMap.get(mbrId));
						continue;
					}
				}

				spService.put(PARAM_KEY_ORDER_INDEX, seqNo);
				spService.put(PARAM_KEY_MEMBER_ID, mbrId);
				spService.put(PARAM_KEY_OLD_ACC_NO, oldAccNo);
				spService.put(PARAM_KEY_NEW_ACC_NO, newAccNo);
				spService.put(PARAM_KEY_FROM_CSV, "true");
				spService.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_MBR_ACC_NO);
				ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, new KSPException(e));
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}

		return spout;
	}

	@SuppressWarnings("unchecked")
	private boolean isPblkAccountBalanceGreaterThanZero(String mbrId, String oldAccNo, String newAccNo) throws KSPException {

		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from Balance b , ");
			queryBuilder.append("              SubAccount sa,");
			queryBuilder.append("              AccsInMbr aim ");
			queryBuilder.append("        where b.accountOid = aim.account.objid ");
			queryBuilder.append("          and b.subAccountOid = sa.objid");
			queryBuilder.append("          and b.isLast = 'E'");
			queryBuilder.append("          and b.balance > 0 ");
			queryBuilder.append("          and sa.subAccCode = 'PBLK'");
			queryBuilder.append("          and aim.memberByMbrIdOid.mbrId = :mbrId");
			queryBuilder.append("          and aim.mbrAccNo in (:oldAccNo,:newAccNo) ");

			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			query.setParameter("mbrId", mbrId);
			query.setParameter("oldAccNo", oldAccNo);
			query.setParameter("newAccNo", newAccNo);

			List<Object[]> list = query.list();

			return !list.isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

}// end class