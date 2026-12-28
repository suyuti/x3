/*
 * Created on 11.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CANCEL_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CANCEL_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OLD_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_NO;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.instruction.internal.BalanceUtil;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;
import tr.com.mkk.ksp.instruction.orm.Balance;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.Mic;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;

/**
 * @author gerdogdu
 *
 */
@Component(name = MksComponent.Instruction)
public final class OR16 {

	/**
	 * Orderlardan Bağımsız Olan Bussiness Kontrollerini Yapmak İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return
	 * @throws Exception
	 */
	public static SP orderFreeCheck(SP inSp) throws KSPException {
		SP tempSp = new SP();
		SP outSp = new SP();
		try {
			// CONTROL MESSAGE SPECIFIC CONTROLS
			String changeInstructionId = inSp.getAsString("MKK_INST_CHANGE_INST_ID");
			String sequenceNo = inSp.getAsString("MKK_INST_SEQ_NO");
			BigDecimal totalAmount = inSp.get("MKK_INST_TOTAL_AMOUNT").toBigDecimal();

			tempSp.put("MKK_INST_ID", changeInstructionId);
			tempSp.put("MKK_INST_SEQ_NO", sequenceNo);
			tempSp = InstructionUtil.findInstructionByIdAndSeq(tempSp);

			if (!tempSp.isEmpty()) {
				outSp.put("MKK_INST_OID", tempSp.get("MKK_INST_OID").toString());
				outSp.put("MKK_INST_OLD_STAT", tempSp.get("MKK_INST_STAT").toString());

				// Değiştirilecek Talimatın Durumu BK Olmalıdır.
				if (!tempSp.get("MKK_INST_STAT").toString().equals(KSPConstants.BEKLEYEN)
						&& !tempSp.get("MKK_INST_STAT").toString().equals(KSPConstants.BAKIYE_BEKLEYEN)
						&& !tempSp.get("MKK_INST_STAT").toString().equals(KSPConstants.ON_GIRIS)) {
					throw new KSPException(ErrorConstants.TM31_errorCode, "Seçilen Talimatın Durumu BK,BB veya GO Olmalıdır");
				}

				if (new BigDecimal(tempSp.get("MKK_INST_REMAINDER").toString()).compareTo(totalAmount) != 0) {
					throw new KSPException(ErrorConstants.M004_errorCode, "Parça Adetlerinin Toplamı Talimat'ın Kalan Adedine Eşit Olmalıdır.");
				}

				tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
				tempSp.put("subAccOid", tempSp.get("MKK_INST_FROM_SUB_OID").toString());
				SP retSp = ServiceExecuter.execute(tempSp);
				if (!retSp.get("subAccCode").toString().equals(KSPConstants.SERBEST)) {
					throw new KSPException(ErrorConstants.TM85_errorCode, "Seçilen Talimatın Alt Hesabı Serbest Olmalıdır");
				}

				tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
				retSp = ServiceExecuter.execute(tempSp);

				outSp.put("MKK_INST_CODE", retSp.get("INST_CODE").toString());

			}
			else
				throw new KSPException(ErrorConstants.TM260_errorCode, "Böyle Bir Talimat Kaydı Yoktur.İşlem Başarısız");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}// end of method

	/**
	 * Her Bir Order İçin Gerekli İşlemlerin Yapılması İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_CREATE_PIECE)
	public SP processOrderPieceInstruction(SP inSp) throws KSPException {
		SP tempSp = new SP();

		try {
			Session session = HibernateUtil.getSession();

			String msgSeqNo = inSp.getAsString(PARAM_KEY_MKK_INST_MSG_SEQ_NO);
			String number   = inSp.getAsString(PARAM_KEY_MKK_INST_NUMBER);
			String priority = inSp.getAsString(PARAM_KEY_MKK_INST_PRIORITY);
			String instOid  = inSp.getAsString(PARAM_KEY_MKK_INST_OID);
			String msgIdOid = inSp.getAsString(PARAM_KEY_MKK_INST_MSG_ID_OID);
			String oldStat  = inSp.getAsString(PARAM_KEY_MKK_INST_OLD_STAT);

			Instruction instruction = session.get(Instruction.class, instOid);

			int maxSeq = InstructionUtil.findInstructionMaxSeq(instruction.getInstId()) + 1;

			// Instruction Information
			String fromAccountOid = instruction.getAccountByFromCsdAccIdOid();
			String fromSubOid     = instruction.getSubAccountByFromSubAccCodeOid();
			String secAddDefOid   = instruction.getAddDefCodeOid();
			String isinMicOid     = instruction.getIsinsMicOid();

			// Öncelik değerinin 11-99 arasında girişine izin verilmesi lazım
			if (Integer.parseInt(priority) < 11 || Integer.parseInt(priority) > 99)
				throw new KSPException(ErrorConstants.TM34_errorCode, "Parçaların Öncelikleri 10 ile 99 Arasında Olmalıdır.");

			// Eski Talimatı Kalanını İptal Et.(Talimat İptal İşlemleri.)
			if (!instruction.getInstStat().equals(KSPConstants.KALAN_IPTAL)) {
				tempSp.put(PARAM_KEY_MKK_INST_CANCEL_OID,  instruction.getObjid());
				tempSp.put(PARAM_KEY_MKK_INST_CANCEL_TYPE, KSPConstants.KALAN_IPTAL);
				tempSp.put(PARAM_KEY_MKK_INST_MSG_ID_OID,  msgIdOid);

				OR12.cancelInstruction(tempSp);
			}

			// Her Bir Parça İçin Yeni Talimat Oluştur.
			String instId        = String.valueOf(instruction.getInstId());
			String instSeqNo     = Integer.toString(maxSeq);
			String instCodeOid   = instruction.getInstCodeOid();
			String instDate      = new MKKDateTime(true).toDateString();
			String addDefCodeOid = instruction.getAddDefCodeOid();

			// Bölünen Talimatın Kodu BB ise GI
			if (oldStat.equals(KSPConstants.BAKIYE_BEKLEYEN))
				oldStat = KSPConstants.ILK_GIRIS;

			String instStatus      = oldStat;
			String instTime        = new MKKDateTime(false).toTimeString();
			BigDecimal amount      = new BigDecimal(number);
			BigDecimal remainder   = new BigDecimal(number);
			String startDate       = instruction.getVlStartDate();
			String startTime       = instruction.getVlStartTime();
			String endDate         = instruction.getVlEndDate();
			String endTime         = instruction.getVlEndTime();
			String pieced          = instruction.getPieced();
			BigDecimal prior       = new BigDecimal(priority);
			String fromMemberOid   = instruction.getMemberByFromMbrIdOid();
			String toMemberOid     = instruction.getMemberByToMbrIdOid();
			String toAccountOid    = instruction.getAccountByToCsdAccIdOid();
			String fromSubAccOid   = instruction.getSubAccountByFromSubAccCodeOid();
			String toSubAccOid     = instruction.getSubAccountByToSubAccCodeOid();
			BigDecimal csdPriority = instruction.getCsdPriority();

			tempSp.clear();
			tempSp.put(PARAM_KEY_MKK_INST_ID,               instId);
			tempSp.put(PARAM_KEY_MKK_INST_SEQ_NO,           instSeqNo);
			tempSp.put(PARAM_KEY_MKK_INST_CODE_OID,         instCodeOid);
			tempSp.put(PARAM_KEY_MKK_INST_DATE,             instDate);
			tempSp.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, addDefCodeOid);
			tempSp.put(PARAM_KEY_MKK_INST_STATUS,           instStatus);
			tempSp.put(PARAM_KEY_MKK_INST_TIME,             instTime);
			tempSp.put(PARAM_KEY_MKK_INST_AMOUNT,           amount.toString());
			tempSp.put(PARAM_KEY_MKK_INST_REMAINDER,        remainder.toString());
			tempSp.put(PARAM_KEY_MKK_INST_START_DATE,       startDate);
			tempSp.put(PARAM_KEY_MKK_INST_START_TIME,       startTime);
			tempSp.put(PARAM_KEY_MKK_INST_END_DATE,         endDate);
			tempSp.put(PARAM_KEY_MKK_INST_END_TIME,         endTime);
			tempSp.put(PARAM_KEY_MKK_INST_PIECED,           pieced);
			tempSp.put(PARAM_KEY_MKK_INST_PRIORITY,         prior.toString());
			tempSp.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID,  fromMemberOid);
			tempSp.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID,    toMemberOid);
			tempSp.put(PARAM_KEY_MKK_INST_FROM_ACC_OID,     fromAccountOid);
			tempSp.put(PARAM_KEY_MKK_INST_TO_ACC_OID,       toAccountOid);
			tempSp.put(PARAM_KEY_MKK_INST_ISINMIC_OID,      isinMicOid);
			tempSp.put(PARAM_KEY_MKK_INST_FROM_SUB_OID,     fromSubAccOid);
			tempSp.put(PARAM_KEY_MKK_INST_TO_SUB_OID,       toSubAccOid);
			tempSp.put(PARAM_KEY_MKK_INST_CSD_PRIORITY,     csdPriority.toString());
			tempSp.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO,       msgSeqNo);
			tempSp.put(PARAM_KEY_MKK_INST_MSG_ID_OID,       msgIdOid);
			tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			
			ServiceExecuter.execute(tempSp);

			
			// Hesap Üzerinde Bakiye Bekleyen Talimat Var mı Kontrol Et ve
			// Bakiye Bekleyen talimatları Bakiye Hazıra çevir.
			List<Instruction> controlBalancePendingList = BalanceUtil.controlBalancePending(fromAccountOid, fromSubOid, isinMicOid, secAddDefOid, null, null, null);

			if (!controlBalancePendingList.isEmpty()) {
				for (Instruction pendingInstruction : controlBalancePendingList) {
					
					InstructionUtil.createInstructionLog(pendingInstruction.getObjid(), msgIdOid, pendingInstruction.getInstStat(), KSPConstants.BAKIYE_HAZIR);
					
					pendingInstruction.setInstStat(KSPConstants.BAKIYE_HAZIR);
					
					pendingInstruction.setProcessPackageOid(null);

					EntityUtil.saveOrUpdateEntity(pendingInstruction);

					session.flush();
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	
	protected boolean isTestInstance() {
		String instanceId = ConfigurationFacade.getInstance().getProperty("instanceId").toUpperCase();
		return !(instanceId.contains("PROD") || instanceId.contains("TAKAS"));
	}
	
	/**
	 * TEST amaçlı bakiye sorgu servisi.
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.TEST_MKK_GET_BALANCES)
	public SP getTestBalances(SP inSp) throws KSPException {
		Session session = null;
		try {

			if(!isTestInstance()) {
				throw new KSPException(ErrorConstants.TST01_errorCode,"Bu servis sadece Test ortamında çalışır.");
			}
			
			session = HibernateUtil.getSession();
			SP spOut = new SP();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select b from Balance b, AccsInMbr a       ");
			queryBuilder.append("where b.accountOid = a.account.objid       ");
			queryBuilder.append("and b.accountOid = a.account.objid         ");
			queryBuilder.append("and b.mbrIdOid = a.memberByMbrIdOid.objid  ");
			queryBuilder.append("and a.memberByMbrIdOid.mbrId = :mbrId      ");
			queryBuilder.append("and a.mbrAccNo = :mbrAccNo                 ");
			queryBuilder.append("and b.balance > 0                          ");
			queryBuilder.append("and b.isLast = 'E'                         ");
			
			@SuppressWarnings("unchecked")
			Query<Balance> query = session.createQuery(queryBuilder.toString());
			query.setParameter("mbrId", inSp.getAsString(PARAM_KEY_MBR_ID));
			query.setParameter("mbrAccNo", inSp.getAsString(PARAM_KEY_ACCOUNT_NO));
			int index=0;
			List<Balance> balanceList = query.list();
			for(Balance balance : balanceList) {
				spOut.put(PARAM_KEY_LIST,index,PARAM_KEY_SUB_ACC_NO, CacheHelper.getCacheByOid(balance.getSubAccountOid(), SubAccount.class).getSubAccCode());
				spOut.put(PARAM_KEY_LIST,index,PARAM_KEY_ADD_DEF_CODE,CacheHelper.getCacheByOid(balance.getAddDefCodeOid(), SecAdditionalDef.class).getAddDefCode());
				spOut.put(PARAM_KEY_LIST,index,PARAM_KEY_AMOUNT,balance.getBalance());
				IsinsMic isinMic = session.get(IsinsMic.class, balance.getIsinMicOid());
				spOut.put(PARAM_KEY_LIST,index,PARAM_KEY_ISIN,isinMic.getIsin().getIsin());
				spOut.put(PARAM_KEY_LIST,index,PARAM_KEY_MIC,isinMic.getMic().getMic());
				spOut.put(PARAM_KEY_LIST,index,PARAM_KEY_MBR_ID,inSp.getAsString(PARAM_KEY_MBR_ID));
				spOut.put(PARAM_KEY_LIST,index,PARAM_KEY_ACCOUNT_NO,inSp.getAsString(PARAM_KEY_ACCOUNT_NO));
				session.evict(isinMic);
				session.evict(balance);
				index++;
			}	
			if(index==0)
				throw new KSPException(ErrorConstants.X014_errorCode, "Hesabın Bakiye kaydı yoktur.");
			return spOut;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	/**
	 * TEST amaçlı bakiye oluşturma servisi.
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.TEST_MKK_CREATE_BALANCE)
	public SP createTestBalance(SP inSp) throws KSPException {
		Session session = null;
		
		SP outBag = new SP();
		SP balanceOutSP;		
		try {
			
			if(!isTestInstance()) {
				throw new KSPException(ErrorConstants.TST01_errorCode,"Bu servis sadece Test ortamında çalışır.");
			}
			session = HibernateUtil.getSession();

			String memberId = inSp.get(PARAM_KEY_MBR_ID).toString();
			String accountNo = inSp.get(PARAM_KEY_ACCOUNT_NO).toString();
			String isin = inSp.get(PARAM_KEY_ISIN).toString();
			String subAccount = inSp.get(PARAM_KEY_SUB_ACC_NO).toString();

			String mic = inSp.get(PARAM_KEY_MIC).toString();
			String addDefCode = inSp.get(PARAM_KEY_ADD_DEF_CODE).toString();
			String balance = inSp.get(PARAM_KEY_AMOUNT).toString();
	 		
			Query<Mic> queryMic = session.createQuery("select mic from Mic mic where mic.mic =:mic");
			queryMic.setParameter("mic", mic);
			if (queryMic.list().isEmpty()){
				throw new KSPException(ErrorConstants.H048_errorCode,"MIC kodu tanımlı olmalıdır.");
			}
			
			String secAddDefOid = InstructionUtil.getSecAddDefCodeObjid(addDefCode);
			if (secAddDefOid == null) {
				throw new KSPException(ErrorConstants.TM407_errorCode,"Ek Tanım kodu tanımlı olmalıdır.");
			}
			
			String subAccountOid = InstructionUtil.getSubAccountObjid(subAccount);
			if (subAccountOid == null) {
				throw new KSPException(ErrorConstants.HC004_errorCode,"Alt Hesap Sistemde Bulunamadı");
			}

			if (subAccount.equals(KSPConstants.HACZ) ||
					subAccount.equals(KSPConstants.REHIN_VERILEN_KIYMETLER) ||
					subAccount.equals(KSPConstants.REHIN_ALINAN_KIYMETLER)) {
				throw new KSPException("Böyle Bir Alt Hesap Türü İçin Bakiye Yüklemesi Yapılamaz");
			}

			Member member  = new MemberModel().findByMbrId(memberId);
			
			if(member == null)
				throw new KSPException(ErrorConstants.TM413_errorCode,"Üye kodu tanımlı omalıdır. ");
			
			IsinsMic isinsMic = InstructionUtil.getDefinedIsinsMic(isin, mic);
			if(isinsMic == null)
				throw new KSPException(ErrorConstants.H049_errorCode,"ISIN kodu tanımlı olmalıdır.");
					

			SP multipleBalanceLogSP = new SP();
			Query<AccsInMbr> queryAccsInMbr;
			
			queryAccsInMbr = session.createQuery(
					"select accInMbr from AccsInMbr accInMbr where accInMbr.memberByMbrIdOid.objid =:memberOid " +
							"and accInMbr.mbrAccNo = :accountNo ");
			queryAccsInMbr.setParameter("memberOid", member.getObjid());
			queryAccsInMbr.setParameter("accountNo", accountNo);

			List<AccsInMbr> listAccsInMbr = queryAccsInMbr.list();
			
			if(listAccsInMbr.isEmpty())
				throw new KSPException(ErrorConstants.Y001_errorCode, "Gönderen Yatırımcı hesap numarası üye koduna ait olmalıdır.");
				
			
			for (AccsInMbr accsInMbr : listAccsInMbr) {
				Account account = accsInMbr.getAccount();
				// update the balances via MKK_INST_UPDATE_BALANCE service
				SP updateBalance = new SP();
				updateBalance.put("MKK_INST_ACC_OID", account.getObjid());
				updateBalance.put("MKK_INST_SUB_ACC_OID", subAccountOid);
				updateBalance.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);
				updateBalance.put("MKK_INST_ISINS_MIC_OID", isinsMic.getObjid());
				updateBalance.put("MKK_INST_BALANCE", balance);
				updateBalance.put("MKK_INST_SET_BALANCE", "");
				String mbrIdOid = BalanceUtil.getAccount(account.getObjid()).getAsString("MEMBER_ID_OID");
				updateBalance.put("MKK_INST_MBR_ID_OID", mbrIdOid);
				updateBalance.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE);
				balanceOutSP = ServiceExecuter.execute(updateBalance);
				HibernateUtil.evict(account);
				
				multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY,
				        balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
			
				HibernateUtil.evict(accsInMbr);
			}
			// Add multiple BalanceLog
			if (!multipleBalanceLogSP.isEmpty()) {
				multipleBalanceLogSP.setServiceName(MksServiceEnum.INST_ADD_MULTIPLE_BALANCE_LOG);
				ServiceExecuter.execute(multipleBalanceLogSP);
			}
			return outBag;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}// end of class