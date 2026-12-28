package tr.com.mkk.ksp.mutualfund;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RECORD_STATUS;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfundBsList;
import tr.com.mkk.ksp.mutualfund.orm.MfundMbrParams;

/**
 * @author merden
 * @ex-author buner
 */
@Component(name = MksComponent.MutualFund)
public class YF12 implements KSPConstants, ErrorConstants {

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile yatırım fonları giriş bilgilerinin doğruluğunu kontrol ederek veritabanındaki ilgili kaydın durumunu onaya çevirme işlemini
	 * gerçekleştiren metot. Girişi yapanın yetki seviyesine göre onay aşamasında geri kalan yatırım fonu onay aşamalarından ilk aşamayı tetikler. <br>
	 * İşlem, satış ve serbest ise takas amaçlı virman blokaj talimatı oluşur.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanındaki ilgili veriyi onaylayacak olan yatırım fonu giriş bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsList Yatırım fonu bilgilerini içeren yatırım fonu nesnesi.
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(servis ismi :
	 *      ACCESS_CONTROL_GET_MESSAGE)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#validateMember(SP) Gönderilen üye bilgilerine göre o üyenin geçerliliğini kontrol edip ilgili üyeye ait objid'yi ve kodu çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_MEMBER)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) İlgili üyeye ait ilgili hesaptaki bakiyeleri çeken metot(servis ismi : ACCOUNT_GET_ACCOUNT)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#validateAccount(SP) Gönderilen hesap bilgilerine göre o hesabın geçerliliğini kontrol edip ilgili hesaba ait bilgileri çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_ACCOUNT)
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundMbrParams Katılma Belgeleri Genel Parametre tipindeki nesne.
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan bilgilerini çeken metot(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.instruction.internal.BalanceUtil#getBalance(SP) Gönderilen ek tanım, hesap objid, alt hesap objid, kıymet objid'sine göre sistemdeki bakiyeyi çeken metot(servis ismi
	 *      : INSTRUCTION_GET_BALANCE)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateAddDefCode(SP) Gönderilen ek tanım bilgilerine göre o ek tanımın geçerliliğini kontrol edip ilgili ek tanıma ait bilgileri
	 *      çeken metot(servis ismi : SECURITIES_VALIDATE_SEC_ADDEF)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Objid'si verilmiş ek tanım bilgilerini sistemden çeken metot(servis ismi : SECURITIES_GET_ADDITIONAL_DEF)
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccountFromCode(SP) Alt hesap numarasına göre objid'sini çeken metot(servis ismi : GET_SUBACCOUNT_FROM_CODE)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateIsinMic(SP) Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken
	 *      metot(servis ismi : SECURITIES_VALIDATE_ISIN_MIC)
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionCode(SP) Gönderilen talimat koduna göre sistemde yer alan ilgili talimat bilgisini çeken metot(servis ismi :
	 *      MKK_INST_FIND_INST_CODE)
	 * @see tr.com.mkk.ksp.instruction.OR10#createInstruction(SP) Gönderilen bilgilere ait talimatı oluşturup s,steme kaydeden metot(servis ismi : MKK_INST_CREATE_INSTRUCTION)
	 * @see tr.com.mkk.ksp.mutualfund.YF12#processOrderFirstAccept(SP) Yatırım fonu giriş onay bilgilerinin kabul giriş sürecinin gerçekleştirildiği metot
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.YF_APPROVE)
	public static SP processOrderApprove(SP spin) throws KSPException {
		
		try {
			Session session       = HibernateUtil.getSession();
			String relatedMessage = spin.getAsString(MutualFundConstants.LBL_MSG_NO);
			BigDecimal orderNo    = new BigDecimal(spin.getAsString(MutualFundConstants.LBL_ORDER_NO));
			String investorMember = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			String userCode       = spin.getAsString(MutualFundConstants.LBL_SENDER);
			String messageType    = spin.getAsString(MutualFundConstants.LBL_TYPE);
			String messagePurpose = spin.getAsString(MutualFundConstants.LBL_PURPOSE);
			SP authBag            = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_APPROVE);
			if (authBag.isEmpty())
				throw new KSPException(MY04_errorCode);
			
			MfundBsList mfList = MutualFundUtil.getMutualFundInformation(relatedMessage, orderNo);
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(mfList);
				session.refresh(mfList);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "");
			}
			
			if (mfList == null)
				throw new KSPException(ErrorConstants.M008_errorCode,"Onay / iptal Emir  sıra numaraları ilgili mesajda tanımlı olmalıdır. Hata Kodu=”M008”");
			
			if (!mfList.getOpStat().equals(KSPConstants.MF_ENTER))
				throw new KSPException(ErrorConstants.M027_errorCode, "Emir sıra numaralarının durumu “GR:Giriş” olmalıdır. Hata Kodu =”M027”");
			
			String investorAccNo = MutualFundUtil.getAccountByOid(mfList.getInvAccNoOid()).getAsString(MutualFundConstants.LBL_ACC_NO);
			String mic = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_MIC);
			String isin = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN);
			spin.put(MutualFundConstants.LBL_ISIN, isin);
			
			String userType = spin.getAsString(PARAM_KEY_SENDER_TYPE);
			// Gönderen Üye Geçerlilik kontrolu yapılır.
			SP tmpMbr = new SP();
			tmpMbr.put(MutualFundConstants.LBL_USER_TYPE, userType);
			tmpMbr.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpMbr.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_APPROVE);
			tmpMbr.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.S_FLAG);
			tmpMbr.put(MutualFundConstants.LBL_MIC_CODE, mic);
			tmpMbr.put(MutualFundConstants.LBL_MEMBER_ID, investorMember);
			MutualFundUtil.validateMember(tmpMbr);
			String mbrOid = MutualFundUtil.getMemberById(investorMember).getAsString(MutualFundConstants.LBL_MBR_OID);
			String investorAccOid = mfList.getInvAccNoOid();
			// Hesap Geçerlilik kontrolu yapılır.
			SP tmpAcc = new SP();
			tmpAcc.put(MutualFundConstants.LBL_USER_TYPE, userType);
			tmpAcc.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAcc.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_APPROVE);
			tmpAcc.put(MutualFundConstants.LBL_SEND_OR_RECEIVE,	mfList.getBsFlag().equals(MutualFundConstants.S_FLAG) ? MutualFundConstants.S_FLAG : MutualFundConstants.R_FLAG);
			tmpAcc.put(MutualFundConstants.LBL_ACC_OID, investorAccOid);
			MutualFundUtil.validateAccount(tmpAcc);
			
			if (!mbrOid.equals(mfList.getIiMbrIdOid()))
				throw new KSPException(ErrorConstants.YF19_errorCode," Mesajdaki Gönderen Üye Kodu ile ilgili mesajdaki Gönderen Üye Kodu aynı olmalıdır. Hata Kodu = “YF19”");
						
			SP temper = MutualFundUtil.getSecIsin(isin);
			boolean ownerOF = false;
			String invMemOid = MutualFundUtil.getMemberById(investorMember).getAsString(MutualFundConstants.LBL_MBR_OID);
			String ownMemId = MutualFundUtil.getMemberByOid(temper.getAsString(MutualFundConstants.LBL_MBR_ID_OID))
					.getAsString(MutualFundConstants.LBL_MBR_ID);
			if (temper.getAsString(MutualFundConstants.LBL_MBR_ID_OID).equals(invMemOid))
				ownerOF = true;
			
			SP outBag2 = new SP();
			SP tmpSP = new SP();
			@SuppressWarnings("unchecked")
			Query<MfundMbrParams> query2 = session.createQuery(" select mf from MfundMbrParams as mf where mf.mbrIdOid=:mbrIdOid and mf.isinMicOid=:isinMicOid and mf.recordStatus=:recordStatus order by mf.mbrIdOid");
			query2.setParameter(QUERY_PARAM_MBR_ID_OID, invMemOid);
			query2.setParameter(QUERY_PARAM_ISIN_MIC_OID, mfList.getIsinMicOid());
			query2.setParameter(QUERY_PARAM_RECORD_STATUS, MutualFundConstants.A_FLAG);
			List<MfundMbrParams> query2MFMbeParamsList = query2.list();
			int  MFMParamsIndex = 0;
			for(MfundMbrParams MFMParamsItem : query2MFMbeParamsList) {				
				tmpSP.put(MutualFundConstants.LBL_OID, MFMParamsItem.getMbrIdOid());
				tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				SP member2 = ServiceExecuter.execute(tmpSP);
				outBag2.put(MutualFundConstants.LBL_TABLE, MFMParamsIndex, MutualFundConstants.LBL_PERM_MEMBER, member2.get(MutualFundConstants.LBL_MBR_ID).toString());
				outBag2.put(MutualFundConstants.LBL_TABLE, MFMParamsIndex, MutualFundConstants.LBL_PERM_MEMBER_DESC, member2.get(MutualFundConstants.LBL_MBR_TITLE).toString());
				outBag2.put(MutualFundConstants.LBL_TABLE, MFMParamsIndex, MutualFundConstants.LBL_REQ_LASTTIME, MFMParamsItem.getLatestNotTime());
				outBag2.put(MutualFundConstants.LBL_TABLE, MFMParamsIndex, MutualFundConstants.LBL_OBJID, MFMParamsItem.getObjid());
				outBag2.put(MutualFundConstants.LBL_DAYS_FOR_NOTIF, MFMParamsItem.getDaysForNotification().toString());
				++MFMParamsIndex;
			}
			// (Valör tarihi-İhbar gün sayısı) işlem gününe eşit olan kayıtlar
			// için mesaj hazırlanma zamanı A/S Talep Bildirim Son Saatinden
			// küçük olmalıdır. (Bk. PR14 Yatırım Fonu Genel Parametrelerinin
			// Bakımı) Hata Kodu =“T033”
			String daysNotf = MutualFundConstants.BLANK;
			String timeNotf = MutualFundConstants.BLANK;
			if (ownerOF) {
				daysNotf = MutualFundConstants.VAL_STR_0;
				timeNotf = KSPConstants.DEFAULT_INST_END_TIME;
			}
			if (!outBag2.isEmpty()) {
				daysNotf = outBag2.getAsString(MutualFundConstants.LBL_DAYS_FOR_NOTIF);
				timeNotf = outBag2.getAsString(MutualFundConstants.LBL_TABLE, 0, MutualFundConstants.LBL_REQ_LASTTIME);
			}
			if (daysNotf.equals(MutualFundConstants.BLANK) || timeNotf.equals(MutualFundConstants.BLANK))
				throw new KSPException(ErrorConstants.YF03_errorCode);
			
			MKKDateTime theDate = new MKKDateTime(mfList.getValorDate());
			theDate = MKKDateTimeUtil.addDays(theDate, (-1) * (Integer.parseInt(daysNotf)));
			MKKDateTime theDate2 = new MKKDateTime(true);
			MKKDateTime theTime = new MKKDateTime(timeNotf);
			MKKDateTime theTime2 = new MKKDateTime(false);
			if (MKKDateTimeUtil.isAfterDate(theDate2, theDate)) {
				throw new KSPException(ErrorConstants.T029_errorCode);
			}
			else if (MKKDateTimeUtil.isEqualsDate(theDate2, theDate) && !MKKDateTimeUtil.isBeforeTime(theTime2, theTime)) {
				throw new KSPException(ErrorConstants.T033_errorCode);
			}
			
			if (mfList.getBsFlag().equals(MutualFundConstants.S_FLAG)) {
				BigDecimal balance = MutualFundUtil.getBalance(mfList.getAddDefCodeOid(), mfList.getInvAccNoOid(), mfList.getInvSubAccNoOid(),
						mfList.getIsinMicOid()).get(MutualFundConstants.LBL_BALANCE).toBigDecimal();
				if (balance.compareTo(mfList.getAmount()) < 0)
					throw new KSPException(ErrorConstants.YF21_errorCode, "Satış kayıtları için yatırımcı hesabında satılacak adetten büyük eşit miktarda bakiye olmalıdır. Hata Kodu = “YF21”");
				
			}
			String secAddDefOid = mfList.getAddDefCodeOid();
			String addDefCode = MutualFundUtil.getSecAddDefByOid(secAddDefOid).getAsString(MutualFundConstants.LBL_ADD_DEF_CODE);
			// Ek Tanım Geçerlilik kontrolu yapılır.
			SP tmpAdc = new SP();
			tmpAdc.put(MutualFundConstants.LBL_ADD_DEF_CODE, addDefCode);
			tmpAdc.put(MutualFundConstants.LBL_USER_TYPE, userType);
			tmpAdc.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAdc.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_APPROVE);
			tmpAdc.put(MutualFundConstants.LBL_MBR_ID, ownMemId);
			tmpAdc.put(MutualFundConstants.LBL_SENDER_RECEIVER, MutualFundConstants.S_FLAG);
			MutualFundUtil.validateAddDefCode(tmpAdc);
			String subAccSERB = MutualFundUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(MutualFundConstants.LBL_SUBACCOID_LC);
			String subAccTEKA = MutualFundUtil.getSubAccountFromCode(KSPConstants.TRANSFER_EDILECEK_KIYMETLER)
					.getAsString(MutualFundConstants.LBL_SUBACCOID_LC);
			// ISIN-MIC Geçerlilik kontrolu yapılır.
			MutualFundUtil.validateISIN(isin, mic, userCode, messageType, messagePurpose);
			String instCodeOid = MutualFundUtil.findInstCodeOidByCode(KSPConstants.YATIRIM_FONU_VIRMAN_BLOKAJ_TALIMATI)
					.getAsString(MutualFundConstants.LBL_MKK_INST_CODE_OID);
			if (mfList.getBsFlag().equals(MutualFundConstants.S_FLAG)) {
				if (mfList.getCtransFlag().equals(MutualFundConstants.N_FLAG)) {

					SP createInstructionSP = new SP();
					createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ID, HibernateUtil.sequenceGenerator(MutualFundConstants.VAL_SQNC_INST));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_SEQ_NO, MutualFundConstants.VAL_STR_1);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CODE_OID, instCodeOid);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_DATE, MKKDateTimeUtil.formatAsMKKDate(mfList.getMbrProcDate()));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ADD_DEF_CODE_OID, secAddDefOid);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_STATUS, KSPConstants.ILK_GIRIS);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_AMOUNT, mfList.getAmount());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_REMAINDER, mfList.getAmount());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_START_DATE, theDate.toString());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_START_TIME, KSPConstants.DEFAULT_INST_START_TIME);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_END_DATE, new MKKDateTime(mfList.getValorDate()).toString());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_END_TIME, KSPConstants.DEFAULT_INST_END_TIME);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_PIECED, MutualFundConstants.N_FLAG);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_PRIORITY, new BigDecimal(50));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_MEMBER_OID, mfList.getIiMbrIdOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_MEMBER_OID, mfList.getIiMbrIdOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_ACC_OID, mfList.getInvAccNoOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_ACC_OID, mfList.getInvAccNoOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ISINMIC_OID, mfList.getIsinMicOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_SUB_OID, subAccSERB);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_SUB_OID, subAccTEKA);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CSD_PRIORITY, new BigDecimal(1));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_SEQ_NO, mfList.getMsgSeqNo());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_ID_OID, mfList.getMsgIdOid());
					ServiceExecuter.execute(createInstructionSP);
				}
			}
			mfList.setOpStat(KSPConstants.MF_APPROVE);
			mfList.setRecordStatus(MutualFundConstants.A_FLAG);
			session.update(mfList);
			session.flush();
			
			String investorMemberOid = MutualFundUtil
					.getSecIsin(MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN))
					.getAsString(MutualFundConstants.LBL_MBR_ID_OID);
			String investorMember2 = MutualFundUtil.getMemberByOid(investorMemberOid).getAsString(MutualFundConstants.LBL_MBR_ID);
			SP authBag2 = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember2, KSPConstants.YATIRIM_FONU,
					MutualFundConstants.PURPOSE_FIRST_ACCEPT);
			if (!authBag2.isEmpty())
				processOrderFirstAccept(spin);
						
			spin.remove(MutualFundConstants.LBL_MSG_FUNCTION_OID);
			spin.put(MutualFundConstants.LBL_ISSUER_MEMBER, MutualFundUtil.getMemberByOid(MutualFundUtil
							.getSecIsin(MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN))
							.getAsString(MutualFundConstants.LBL_MBR_ID_OID)).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_BUYSELL_MEMBER,
					MutualFundUtil.getMemberByOid(mfList.getIiMbrIdOid()).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_PURPOSE, MutualFundConstants.PURPOSE_APPROVE);
			spin.put(MutualFundConstants.LBL_MIC, mic);
			spin.put("VALOR_DATE", mfList.getValorDate());
			spin.put("INV_ACCNO", investorAccNo);
			spin.put("SEC_ADD_DEF_CODE", addDefCode);
			spin.put("BS_FLAG", mfList.getBsFlag());
			spin.put("AMOUNT", mfList.getAmount());
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, _0000_errorCode);
			ServiceExecuter.execute(spin);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile yatırım fonları giriş bilgilerinin doğruluğunu kontrol ederek veritabanındaki ilgili kaydın durumunu iptale çevirme işlemini
	 * gerçekleştiren metot. Girişi yapanın yetki seviyesine göre iptal aşamasında geri kalan yatırım fonu iptal aşamalarından ilk aşamayı tetikler.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanındaki ilgili veriyi iptal edecek olan yatırım fonu giriş bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsList Yatırım fonu bilgilerini içeren yatırım fonu nesnesi.
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(servis ismi :
	 *      ACCESS_CONTROL_GET_MESSAGE)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#validateMember(SP) Gönderilen üye bilgilerine göre o üyenin geçerliliğini kontrol edip ilgili üyeye ait objid'yi ve kodu çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_MEMBER)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan bilgilerini çeken metot(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.YF_CANCEL)
	public SP processOrderCancel(SP spin) throws KSPException {
		
		try {
			Session session        = HibernateUtil.getSession();
			String relatedMessage  = spin.getAsString(MutualFundConstants.LBL_MSG_NO);
			BigDecimal orderNo     = new BigDecimal(spin.getAsString(MutualFundConstants.LBL_ORDER_NO));
			String investorMember  = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			String userCode        = spin.getAsString(MutualFundConstants.LBL_SENDER);
			MfundBsList mfList     = MutualFundUtil.getMutualFundInformation(relatedMessage, orderNo);
			
			if (mfList == null)
				throw new KSPException(ErrorConstants.M008_errorCode, "Onay / iptal Emir sıra numaraları  ilgili mesajda tanımlı olmalıdır. Hata Kodu=”M008”");
						
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember, KSPConstants.YATIRIM_FONU,
					MutualFundConstants.PURPOSE_CANCEL);
			if (authBag.isEmpty())
				throw new KSPException(MY04_errorCode, "Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki  parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata kodu = \"MY04”");
			
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(mfList);
				session.refresh(mfList);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "");
			}
			
			if (!mfList.getOpStat().equals(KSPConstants.MF_ENTER))
				throw new KSPException(ErrorConstants.M027_errorCode, "Emir sıra numaralarının durumu “GR:Giriş” olmalıdır. Hata Kodu =”M027”");
			
			String mic = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_MIC);
			// Gönderen Üye Geçerlilik kontrolu yapılır
			SP tmpMbr = new SP();
			tmpMbr.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpMbr.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpMbr.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_APPROVE);
			tmpMbr.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.S_FLAG);
			tmpMbr.put(MutualFundConstants.LBL_MIC_CODE, mic);
			tmpMbr.put(MutualFundConstants.LBL_MEMBER_ID, investorMember);
			SP member = MutualFundUtil.validateMember(tmpMbr);
			String memberOid = member.getAsString(MutualFundConstants.LBL_MBR_OID);
			
			if (!memberOid.equals(mfList.getIiMbrIdOid()))
				throw new KSPException(ErrorConstants.YF19_errorCode, "Mesajdaki Gönderen Üye Kodu ile ilgili mesajdaki Gönderen Üye Kodu aynı olmalıdır. Hata Kodu = “YF19”");
			
			mfList.setOpStat(KSPConstants.MF_CANCEL);
			mfList.setRecordStatus(MutualFundConstants.A_FLAG);
			session.update(mfList);
			session.flush();
			spin.put(MutualFundConstants.LBL_ISSUER_MEMBER, MutualFundUtil.getMemberByOid(MutualFundUtil
							.getSecIsin(MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN))
							.getAsString(MutualFundConstants.LBL_MBR_ID_OID)).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_BUYSELL_MEMBER, MutualFundUtil.getMemberByOid(mfList.getIiMbrIdOid()).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_PURPOSE, MutualFundConstants.PURPOSE_CANCEL);
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, _0000_errorCode);
			ServiceExecuter.execute(spin);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile yatırım fonları giriş bilgilerinin doğruluğunu kontrol ederek veritabanındaki ilgili kaydın durumunu düzeltmeye geri gönderilmişe
	 * çevirme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanındaki düzeltmeye gönderilmiş olan ilgili veriyi giriş durumuna çevirecek olan yatırım fonu giriş bilgilerini
	 *            içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsList Yatırım fonu bilgilerini içeren yatırım fonu nesnesi.
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(servis ismi :
	 *      ACCESS_CONTROL_GET_MESSAGE)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.YF_CORRECT)
	public SP processOrderCorrect(SP spin) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			String relatedMessage = spin.getAsString(MutualFundConstants.LBL_MSG_NO);
			BigDecimal orderNo = new BigDecimal(spin.getAsString(MutualFundConstants.LBL_ORDER_NO));
			String investorMember = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			MfundBsList mfList = MutualFundUtil.getMutualFundInformation(relatedMessage, orderNo);
			
			if (mfList == null)
				throw new KSPException(ErrorConstants.M008_errorCode, "Onay / iptal Emir sıra numaraları ilgili mesajda tanımlı olmalıdır.  Hata Kodu=”M008”");
						
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember, KSPConstants.YATIRIM_FONU,
					MutualFundConstants.PURPOSE_CORRECT);
			if (authBag.isEmpty())
				throw new KSPException(MY04_errorCode, " Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata kodu = \"MY04”");
			
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(mfList);
				session.refresh(mfList);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "");
			}
			
			if (!(mfList.getOpStat().equals(KSPConstants.MF_ENTER)))
				throw new KSPException(M027_errorCode, " Emir sıra numaralarının durumu “GR:Giriş” olmalıdır. Hata Kodu =”M027”");
			
			String memberOid = MutualFundUtil.getMemberById(investorMember).getAsString(MutualFundConstants.LBL_MBR_OID);
			
			if (!memberOid.equals(mfList.getIiMbrIdOid()))
				throw new KSPException(ErrorConstants.YF19_errorCode, "Mesajdaki Gönderen Üye Kodu ile ilgili mesajdaki Gönderen Üye Kodu aynı olmalıdır. Hata Kodu = “YF19”");
			
			mfList.setOpStat(KSPConstants.MF_UPDATE);
			mfList.setRecordStatus(MutualFundConstants.A_FLAG);
			session.update(mfList);
			session.flush();
			spin.put(MutualFundConstants.LBL_ISSUER_MEMBER,MutualFundUtil.getMemberByOid(MutualFundUtil
							.getSecIsin(MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN))
							.getAsString(MutualFundConstants.LBL_MBR_ID_OID)).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_BUYSELL_MEMBER,MutualFundUtil.getMemberByOid(mfList.getIiMbrIdOid()).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_PURPOSE, MutualFundConstants.PURPOSE_CORRECT);
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, _0000_errorCode);
			ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile yatırım fonları giriş bilgilerinin doğruluğunu kontrol ederek veritabanındaki ilgili kaydın durumunu iptal girişe çevirme işlemini
	 * gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanındaki ilgili veriyi iptal giriş tipine çeirecek olan yatırım fonu giriş bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsList Yatırım fonu bilgilerini içeren yatırım fonu nesnesi.
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(servis ismi :
	 *      ACCESS_CONTROL_GET_MESSAGE)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionByMsgOid(SP) Gönderilen mesaj objid ve emir sıra numarasına göre sistemde yer alan ilgili talimatı çeken
	 *      metot(servis ismi : MKK_INST_FIND_INSTRUCTION_BY_MSGOID)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) İlgili üyeye ait ilgili hesaptaki bakiyeleri çeken metot(servis ismi : ACCOUNT_GET_ACCOUNT)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#validateMember(SP) Gönderilen üye bilgilerine göre o üyenin geçerliliğini kontrol edip ilgili üyeye ait objid'yi ve kodu çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_MEMBER)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#validateAccount(SP) Gönderilen hesap bilgilerine göre o hesabın geçerliliğini kontrol edip ilgili hesaba ait bilgileri çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_ACCOUNT)
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundMbrParams Katılma Belgeleri Genel Parametre tipindeki nesne.
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateAddDefCode(SP) Gönderilen ek tanım bilgilerine göre o ek tanımın geçerliliğini kontrol edip ilgili ek tanıma ait bilgileri
	 *      çeken metot(servis ismi : SECURITIES_VALIDATE_SEC_ADDEF)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan bilgilerini çeken metot(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateIsinMic(SP) Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken
	 *      metot(servis ismi : SECURITIES_VALIDATE_ISIN_MIC)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.YF_APPROVE_COMP_CANCEL)
	public SP processOrderApproveCompCancel(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String relatedMessage = spin.getAsString(MutualFundConstants.LBL_MSG_NO);
			BigDecimal orderNo = new BigDecimal(spin.getAsString(MutualFundConstants.LBL_ORDER_NO));
			MfundBsList mfList = null;
			mfList = MutualFundUtil.getMutualFundInformation(relatedMessage, orderNo);
			
			if (mfList == null) 
				throw new KSPException(ErrorConstants.M008_errorCode, "Emir sıra numaraları ilgili mesajda tanımlı olmalıdır. Hata Kodu=”M008”");
			
			String investorMember = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			String messageType = spin.getAsString(MutualFundConstants.LBL_TYPE);
			String messagePurpose = spin.getAsString(MutualFundConstants.LBL_PURPOSE);
			
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember, KSPConstants.YATIRIM_FONU,
					MutualFundConstants.PURPOSE_APPROVE_COMP_CANCEL);
			if (authBag.isEmpty()) 
				throw new KSPException(MY04_errorCode, "Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden  kontrol edilir. Hata kodu = \"MY04”");
			
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(mfList);
				session.refresh(mfList);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "");
			}
			
			if (!(mfList.getOpStat().equals(KSPConstants.MF_APPROVE)))
				throw new KSPException(ErrorConstants.GV16_errorCode, "İptal mesaj ID + emir sıra numarasının durum kodu -ON - Onay- olmalıdır. Hata Kodu=”GV16”");
			
			String mbrOid            = MutualFundUtil.getMemberById(investorMember).getAsString(MutualFundConstants.LBL_MBR_OID);
			MutualFundUtil.getAccountByOid(mfList.getInvAccNoOid()).getAsString(MutualFundConstants.LBL_ACC_NO);
			String mic               = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_MIC);
			String isin              = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN);
			SP temper                = MutualFundUtil.getSecIsin(isin);
			String daysNotf          = getDaysNotif(mfList, temper.getAsString(MutualFundConstants.LBL_MBR_ID_OID), mbrOid);
			MKKDateTime valorDt      = new MKKDateTime(mfList.getValorDate());
			MKKDateTime valorNotfDt  = MKKDateTimeUtil.addDays(valorDt, (-1) * (Integer.parseInt(daysNotf)));
			MKKDateTime today        = new MKKDateTime(true);

			// İlgili mesaj ve emir sıra numarasının (valör tarihi – İhbar
			// günsayısı) güncel tarihten büyük olmalı veya güncel tarihe eşit
			// ise emir sıra numarası ile ilgili YFSAB talimatının tamamı
			// gerçekleşmemiş olmalıdır. Hata Kodu = “YF18”
			if (MKKDateTimeUtil.isEqualsDate(valorNotfDt, today)) {
				SP relatedInst = MutualFundUtil.findInstByMsgOid(mfList.getMsgIdOid(), mfList.getMsgSeqNo());
				for (int j = 0; j < relatedInst.getSize(MutualFundConstants.LBL_INST_TABLE); j++) {
					String instCode = relatedInst.getAsString(MutualFundConstants.LBL_INST_TABLE, j, MutualFundConstants.LBL_INST_CODE_OID);
					String instRemainder = relatedInst.getAsString(MutualFundConstants.LBL_INST_TABLE, j, MutualFundConstants.LBL_INST_REMAINDER);
					if (instCode.equals(KSPConstants.YATIRIM_FONU_VIRMAN_BLOKAJ_TALIMATI)) {
						if ((new BigDecimal(instRemainder).compareTo(new BigDecimal(0)) == 0))
							throw new KSPException(ErrorConstants.YF18_errorCode, "İlgili mesaj ve emir sıra numarasının (valör tarihi-ihbar gün sayısı) güncel tarihten büyük olmalı veya güncel tarihe eşit ise emir sıra numarasına ait YFSAB talimatının tamamı gerçekleşmemiş olmalıdır.");
						
					}
				}
			}
			
			if (!mbrOid.equals(mfList.getIiMbrIdOid()))
				throw new KSPException(ErrorConstants.YF19_errorCode, "Mesajdaki Gönderen Üye Kodu ile iptal edilecek ilgili YF10 mesajındaki Gönderen Üye Kodu aynı olmalıdır. Hata Kodu = “YF19”");
			
			// İlgili mesajdaki Kıymet Gönderen Üye Geçerlilik kontrolu yapılır.
			SP tmpMbr = new SP();
			tmpMbr.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpMbr.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpMbr.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_APPROVE_COMP_CANCEL);
			tmpMbr.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.S_FLAG);
			tmpMbr.put(MutualFundConstants.LBL_MIC_CODE, mic);
			tmpMbr.put(MutualFundConstants.LBL_MBR_OID, mfList.getIiMbrIdOid());
			MutualFundUtil.validateMember(tmpMbr);
			// İlgili mesajdaki Satış yapan Yatırımcı Hesap Geçerlilik kontrolu yapılır.
			SP tmpAcc = new SP();
			tmpAcc.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpAcc.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAcc.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_APPROVE_COMP_CANCEL);
			tmpAcc.put(MutualFundConstants.LBL_SEND_OR_RECEIVE,	mfList.getBsFlag().equals(MutualFundConstants.S_FLAG) ? MutualFundConstants.S_FLAG : MutualFundConstants.R_FLAG);
			tmpAcc.put(MutualFundConstants.LBL_ACC_OID, mfList.getInvAccNoOid());
			MutualFundUtil.validateAccount(tmpAcc);

			String ownMemId = MutualFundUtil.getMemberByOid(temper.getAsString(MutualFundConstants.LBL_MBR_ID_OID)).getAsString(MutualFundConstants.LBL_MBR_ID);

			if (MKKDateTimeUtil.isBeforeDate(valorNotfDt, today))
				throw new KSPException(ErrorConstants.T028_errorCode, "Tarih güncel tarihe eşit olmalıdır.");
			
			String secAddDef = mfList.getAddDefCodeOid();
			// Ek Tanım Geçerlilik kontrolu yapılır.
			SP tmpAdc = new SP();
			tmpAdc.put(MutualFundConstants.LBL_ADD_DEF_CODE,
					MutualFundUtil.getSecAddDefByOid(secAddDef).getAsString(MutualFundConstants.LBL_ADD_DEF_CODE));
			tmpAdc.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpAdc.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAdc.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_APPROVE);
			tmpAdc.put(MutualFundConstants.LBL_MBR_ID, ownMemId);
			tmpAdc.put(MutualFundConstants.LBL_SENDER_RECEIVER, MutualFundConstants.S_FLAG);
			MutualFundUtil.validateAddDefCode(tmpAdc);
			// ISIN-MIC Geçerlilik kontrolu yapılır.
			MutualFundUtil.validateISIN(isin, mic, userCode, messageType, messagePurpose);
			mfList.setOpStat(KSPConstants.MF_APPROVE_COMP_CANCEL);
			mfList.setRecordStatus(MutualFundConstants.A_FLAG);
			session.update(mfList);

			spin.put(MutualFundConstants.LBL_ISSUER_MEMBER, MutualFundUtil.getMemberByOid(MutualFundUtil
							.getSecIsin(MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN))
							.getAsString(MutualFundConstants.LBL_MBR_ID_OID)).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_BUYSELL_MEMBER, MutualFundUtil.getMemberByOid(mfList.getIiMbrIdOid()).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_PURPOSE, MutualFundConstants.PURPOSE_APPROVE_COMP_CANCEL);
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, _0000_errorCode);
			ServiceExecuter.execute(spin);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	/**
	 * @param HibernateUtil
	 * @param mfList
	 * @param mbrIdOid temper.getAsString(LBL_MBR_ID_OID)
	 * @param invMemOid
	 * @return
	 * @throws KSPException
	 */
	private static String getDaysNotif(MfundBsList mfList, String mbrIdOid, String invMemOid) throws KSPException {
		String daysNotf = MutualFundConstants.BLANK;
		try {
			Session session = HibernateUtil.getSession();
			boolean ownerOF = false;
			@SuppressWarnings("unchecked")
			Query<MfundMbrParams> query2 = session.createQuery("  select mf from MfundMbrParams as mf where mf.mbrIdOid=:mbrIdOid and mf.isinMicOid=:isinMicOid and mf.recordStatus=:recordStatus order by mf.mbrIdOid");
			query2.setParameter(QUERY_PARAM_MBR_ID_OID, invMemOid);
			query2.setParameter(QUERY_PARAM_ISIN_MIC_OID, mfList.getIsinMicOid());
			query2.setParameter(QUERY_PARAM_RECORD_STATUS, MutualFundConstants.A_FLAG);
			List<MfundMbrParams> list = query2.list();
			// (Valör tarihi-İhbar gün sayısı) işlem gününe eşit olan kayıtlar
			// için mesaj hazırlanma zamanı A/S Talep Bildirim Son Saatinden
			// küçük olmalıdır. (Bk. PR14 Yatırım Fonu Genel Parametrelerinin
			// Bakımı) Hata Kodu =“T033”
			if (!list.isEmpty()) {
				MfundMbrParams mfundMbrParams = list.get(0);
				daysNotf = mfundMbrParams.getDaysForNotification().toString();
			}

			if (mbrIdOid.equals(invMemOid))
				ownerOF = true;
			
			if (ownerOF)
				daysNotf = MutualFundConstants.VAL_STR_0;
			
			if (daysNotf.equals(MutualFundConstants.BLANK))
				throw new KSPException(ErrorConstants.YF03_errorCode);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return daysNotf;

	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile yatırım fonları giriş bilgilerinin doğruluğunu kontrol ederek veritabanındaki ilgili kaydın durumunu ilk kabule çevirme işlemini
	 * gerçekleştiren metot. Girişi yapanın yetki seviyesine göre onay aşamasında geri kalan yatırım fonu onay aşamalarından ilk aşamayı tetikler.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanındaki ilgili veriyi ilk kabul durumuna çevirecek olan yatırım fonu giriş bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsList Yatırım fonu bilgilerini içeren yatırım fonu nesnesi.
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(servis ismi :
	 *      ACCESS_CONTROL_GET_MESSAGE)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getIsin(SP) ISIN bilgisi ile sistemden o ISIN'e ait bilgileri çeken metot(servis ismi : SECURITIES_GET_ISIN)
	 * @see tr.com.mkk.ksp.instruction.internal.BalanceUtil#getBalance(SP) Gönderilen ek tanım, hesap objid, alt hesap objid, kıymet objid'sine göre sistemdeki bakiyeyi çeken metot(servis ismi
	 *      : INSTRUCTION_GET_BALANCE)
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionByMsgOid(SP) Gönderilen mesaj objid ve emir sıra numarasına göre sistemde yer alan ilgili talimatı çeken
	 *      metot(servis ismi : MKK_INST_FIND_INSTRUCTION_BY_MSGOID)
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionCode(SP) Gönderilen talimat koduna göre sistemde yer alan ilgili talimat bilgisini çeken metot(servis ismi :
	 *      MKK_INST_FIND_INST_CODE)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#validateMember(SP) Gönderilen üye bilgilerine göre o üyenin geçerliliğini kontrol edip ilgili üyeye ait objid'yi ve kodu çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_MEMBER)
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundMbrParams Katılma Belgeleri Genel Parametre tipindeki nesne.
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#validateAccount(SP) Gönderilen hesap bilgilerine göre o hesabın geçerliliğini kontrol edip ilgili hesaba ait bilgileri çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_ACCOUNT)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateAddDefCode(SP) Gönderilen ek tanım bilgilerine göre o ek tanımın geçerliliğini kontrol edip ilgili ek tanıma ait bilgileri
	 *      çeken metot(servis ismi : SECURITIES_VALIDATE_SEC_ADDEF)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateIsinMic(SP) Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken
	 *      metot(servis ismi : SECURITIES_VALIDATE_ISIN_MIC)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) İlgili üyeye ait ilgili hesaptaki bakiyeleri çeken metot(servis ismi : ACCOUNT_GET_ACCOUNT)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan bilgilerini çeken metot(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Objid'si verilmiş ek tanım bilgilerini sistemden çeken metot(servis ismi : SECURITIES_GET_ADDITIONAL_DEF)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateIsinMic(SP) Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken
	 *      metot(servis ismi : SECURITIES_VALIDATE_ISIN_MIC)
	 * @see tr.com.mkk.ksp.mutualfund.YF12#processOrderAccept(SP) Yatırım fonu Kabul giriş bilgilerinin kabul onay sürecinin gerçekleştirildiği metot
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.YF_FIRST_ACCEPT)
	public static SP processOrderFirstAccept(SP spin) throws KSPException {
		
		try {
			Session session         = HibernateUtil.getSession();
			String relatedMessage   = spin.getAsString(MutualFundConstants.LBL_MSG_NO);
			BigDecimal orderNo      = new BigDecimal(spin.getAsString(MutualFundConstants.LBL_ORDER_NO));
			String userCode         = spin.getAsString(MutualFundConstants.LBL_SENDER);
			String messageType      = spin.getAsString(MutualFundConstants.LBL_TYPE);
			String messagePurpose   = spin.getAsString(MutualFundConstants.LBL_PURPOSE);
			MfundBsList mfList      = MutualFundUtil.getMutualFundInformation(relatedMessage, orderNo);
			if (mfList == null)
				throw new KSPException(ErrorConstants.M008_errorCode);
			
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(mfList);
				session.refresh(mfList);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "");
			}
			
			if (!(mfList.getOpStat().equals(KSPConstants.MF_APPROVE) || mfList.getOpStat().equals(KSPConstants.MF_DUZELT)))
				throw new KSPException(ErrorConstants.M028_errorCode, "Emir sıra numaralarının durumu “ON:Onay” veya “DG-Düzeltme” olmalıdır. Hata Kodu =”M028”");
			
			MutualFundUtil.getAccountByOid(mfList.getInvAccNoOid()).getAsString(MutualFundConstants.LBL_ACC_NO);
			String mic    = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_MIC);
			String isin   = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN);
			spin.put(MutualFundConstants.LBL_ISIN, isin);
			SP temper     = MutualFundUtil.getSecIsin(isin);
			boolean ownerOF = false;
			String invMemOid = mfList.getIiMbrIdOid();
			String ownerOid = temper.getAsString(MutualFundConstants.LBL_MBR_ID_OID);
			String owner = MutualFundUtil.getMemberByOid(ownerOid).getAsString(MutualFundConstants.LBL_MBR_ID);
			if (ownerOid.equals(invMemOid))
				ownerOF = true;
						
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, owner, KSPConstants.YATIRIM_FONU,
					MutualFundConstants.PURPOSE_FIRST_ACCEPT);
			if (authBag.isEmpty()) 
				throw new KSPException(MY04_errorCode, " Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata kodu = \"MY04”");
			
			// İhracçı kurum kotrolü yapılır. Üye Geçerlilik kontrolu yapılır.
			SP tmpAccSnd = new SP();
			tmpAccSnd.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpAccSnd.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAccSnd.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_FIRST_ACCEPT);
			tmpAccSnd.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.S_FLAG);
			tmpAccSnd.put(MutualFundConstants.LBL_MIC_CODE, mic);
			tmpAccSnd.put(MutualFundConstants.LBL_MBR_OID, ownerOid);
			MutualFundUtil.validateMember(tmpAccSnd);
			// İlgili mesaj ve emir sıra numarsına ait YFSAB talimatının tamamı gerçekleşmiş olmalıdır. Hata Kodu = “YF22”
			if (mfList.getBsFlag().equals(MutualFundConstants.S_FLAG)) {
				if (mfList.getCtransFlag().equals(MutualFundConstants.N_FLAG)) {
					SP relatedInst = MutualFundUtil.findInstByMsgOid(mfList.getMsgIdOid(), mfList.getMsgSeqNo());
					for (int j = 0; j < relatedInst.getSize(MutualFundConstants.LBL_INST_TABLE); j++) {
						String reaminder = relatedInst.getAsString(MutualFundConstants.LBL_INST_TABLE, j, MutualFundConstants.LBL_INST_REMAINDER);
						if (new BigDecimal(reaminder).compareTo(new BigDecimal(0)) != 0) {
							throw new KSPException(ErrorConstants.YF22_errorCode);
						}
					}
				}
			}
			// Üye Geçerlilik kontrolu yapılır.
			SP tmpMbr = new SP();
			tmpMbr.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpMbr.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpMbr.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_FIRST_ACCEPT);
			tmpMbr.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.S_FLAG);
			tmpMbr.put(MutualFundConstants.LBL_MIC_CODE, mic);
			tmpMbr.put(MutualFundConstants.LBL_MBR_OID, mfList.getIiMbrIdOid());
			MutualFundUtil.validateMember(tmpMbr);
			SP outBag2 = new SP();
			SP tmpSP = new SP();
			@SuppressWarnings("unchecked")
			Query<MfundMbrParams> query2 = session.createQuery(	" select mf from MfundMbrParams as mf where mf.mbrIdOid=:mbrIdOid and mf.isinMicOid=:isinMicOid and mf.recordStatus=:recordStatus order by mf.mbrIdOid");
			query2.setParameter(QUERY_PARAM_MBR_ID_OID, invMemOid);
			query2.setParameter(QUERY_PARAM_ISIN_MIC_OID, mfList.getIsinMicOid());
			query2.setParameter(QUERY_PARAM_RECORD_STATUS, MutualFundConstants.A_FLAG);
			List<MfundMbrParams> query2MFMParamsList = query2.list();
			int mFMParamsIndex = 0;
			for(MfundMbrParams mFMPItem: query2MFMParamsList) {
				
				tmpSP.put(MutualFundConstants.LBL_OID, mFMPItem.getMbrIdOid());
				tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				SP member2 = ServiceExecuter.execute(tmpSP);
				outBag2.put(MutualFundConstants.LBL_TABLE, mFMParamsIndex, MutualFundConstants.LBL_PERM_MEMBER,
						member2.get(MutualFundConstants.LBL_MBR_ID).toString());
				outBag2.put(MutualFundConstants.LBL_TABLE, mFMParamsIndex, MutualFundConstants.LBL_PERM_MEMBER_DESC,
						member2.get(MutualFundConstants.LBL_MBR_TITLE).toString());
				outBag2.put(MutualFundConstants.LBL_TABLE, mFMParamsIndex, MutualFundConstants.LBL_REQ_LASTTIME, mFMPItem.getLatestNotTime());
				outBag2.put(MutualFundConstants.LBL_TABLE, mFMParamsIndex, MutualFundConstants.LBL_OBJID, mFMPItem.getObjid());
				outBag2.put(MutualFundConstants.LBL_DAYS_FOR_NOTIF, mFMPItem.getDaysForNotification().toString());
				++mFMParamsIndex;
			}
			String daysNotf = MutualFundConstants.BLANK;
			if (ownerOF) 
				daysNotf = MutualFundConstants.VAL_STR_0;
			
			if (!outBag2.isEmpty())
				daysNotf = outBag2.getAsString(MutualFundConstants.LBL_DAYS_FOR_NOTIF);
			
			if (daysNotf.equals(MutualFundConstants.BLANK))
				throw new KSPException(ErrorConstants.YF03_errorCode);
			
			MKKDateTime valorDt = new MKKDateTime(mfList.getValorDate());
			MKKDateTime valorNotfDt = MKKDateTimeUtil.addDays(valorDt, (-1) * (Integer.parseInt(daysNotf)));
			MKKDateTime today = new MKKDateTime(true);
			
			if (MKKDateTimeUtil.isBeforeDate(valorDt, today) || MKKDateTimeUtil.isBeforeDate(today, valorNotfDt))
				throw new KSPException(ErrorConstants.T085_errorCode, " Güncel tarih, valör tarihi ile (valör - ihbar günsayısı) aralığında olmalıdır.Hata Kodu = “T085”");
			
			String frmAccOid = MutualFundUtil.getAccountByClass(owner, KSPConstants.IHRACCI_STLBLR_PYLR_HSB).getAsString(MutualFundConstants.LBL_ACC_OID);
			// İhraçcı satılabilir paylar havuzu için Hesap Geçerlilik kontrolu yapılır.
			SP tmpAccIs = new SP();
			tmpAccIs.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpAccIs.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAccIs.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_FIRST_ACCEPT);
			tmpAccIs.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.BLANK);
			tmpAccIs.put(MutualFundConstants.LBL_ACC_OID, frmAccOid);
			MutualFundUtil.validateAccount(tmpAccIs);
			// Alım/satım yapan işlemci hesap için Hesap Geçerlilik kontrolu yapılır.
			SP tmpAccIn = new SP();
			tmpAccIn.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpAccIn.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAccIn.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_FIRST_ACCEPT);
			tmpAccIn.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, (mfList.getBsFlag().equals(MutualFundConstants.B_FLAG)) ? MutualFundConstants.R_FLAG : MutualFundConstants.S_FLAG);
			tmpAccIn.put(MutualFundConstants.LBL_ACC_OID, mfList.getInvAccNoOid());
			MutualFundUtil.validateAccount(tmpAccIn);
			String secAddDef = mfList.getAddDefCodeOid();
			String addDefCode = MutualFundUtil.getSecAddDefByOid(secAddDef).getAsString(MutualFundConstants.LBL_ADD_DEF_CODE);
			// Ek Tanım Geçerlilik kontrolu yapılır.
			SP tmpAdc = new SP();
			tmpAdc.put(MutualFundConstants.LBL_ADD_DEF_CODE, addDefCode);
			tmpAdc.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpAdc.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAdc.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_FIRST_ACCEPT);
			tmpAdc.put(MutualFundConstants.LBL_MBR_ID, owner);
			tmpAdc.put(MutualFundConstants.LBL_SENDER_RECEIVER, MutualFundConstants.S_FLAG);
			MutualFundUtil.validateAddDefCode(tmpAdc);
			// ISIN-MIC Geçerlilik kontrolu yapılır.
			MutualFundUtil.validateISIN(isin, mic, userCode, messageType, messagePurpose);
			
			if (mfList.getBsFlag().equals(MutualFundConstants.B_FLAG)) {
				String investorMemberOid3 = MutualFundUtil
						.getSecIsin(MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN))
						.getAsString(MutualFundConstants.LBL_MBR_ID_OID);
				String investorMember4 = MutualFundUtil.getMemberByOid(investorMemberOid3).getAsString(MutualFundConstants.LBL_MBR_ID);
				BigDecimal balance = MutualFundUtil.getBalance(mfList.getAddDefCodeOid(),
						MutualFundUtil.getAccountByClass(investorMember4, KSPConstants.IHRACCI_STLBLR_PYLR_HSB)
								.getAsString(MutualFundConstants.LBL_ACC_OID),
						MutualFundUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(MutualFundConstants.LBL_SUBACCOID_LC),
						mfList.getIsinMicOid()).get(MutualFundConstants.LBL_BALANCE).toBigDecimal();
				if (balance.compareTo(mfList.getAmount()) < 0) {
					throw new KSPException(ErrorConstants.YF26_errorCode, "Alış kayıtları için ihraçcı satılabilir paylar havuz hesabında alınacak adetten büyük eşit miktarda bakiye olmalıdır. Hata Kodu = “YF26”");
				}
			}
			mfList.setOpStat(KSPConstants.MF_FIRST_ACCEPT);
			mfList.setRecordStatus(MutualFundConstants.A_FLAG);
			session.update(mfList);
			session.flush();

			String investorMemberOid = MutualFundUtil
					.getSecIsin(MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN))
					.getAsString(MutualFundConstants.LBL_MBR_ID_OID);
			String investorMember2 = MutualFundUtil.getMemberByOid(investorMemberOid).getAsString(MutualFundConstants.LBL_MBR_ID);
			SP authBag3 = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember2, KSPConstants.YATIRIM_FONU,
					MutualFundConstants.PURPOSE_ACCEPT);
			if (!authBag3.isEmpty())
				processOrderAccept(spin);
		
			spin.put(MutualFundConstants.LBL_ISSUER_MEMBER,	MutualFundUtil.getMemberByOid(MutualFundUtil
							.getSecIsin(MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN))
							.getAsString(MutualFundConstants.LBL_MBR_ID_OID)).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_BUYSELL_MEMBER,
					MutualFundUtil.getMemberByOid(mfList.getIiMbrIdOid()).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_PURPOSE, MutualFundConstants.PURPOSE_FIRST_ACCEPT);
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, _0000_errorCode);
			ServiceExecuter.execute(spin);
			return spin;
		}
		catch (KSPException e) {
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile yatırım fonları giriş bilgilerinin doğruluğunu kontrol ederek veritabanındaki ilgili kaydın durumunu ilk redde çevirme işlemini
	 * gerçekleştiren metot. Girişi yapanın yetki seviyesine göre ret aşamasında geri kalan yatırım fonu ret aşamalarından ilk aşamayı tetikler.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanındaki ilgili veriyi ilk ret durumuna çevirecek olan yatırım fonu giriş bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsList Yatırım fonu bilgilerini içeren yatırım fonu nesnesi.
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(servis ismi :
	 *      ACCESS_CONTROL_GET_MESSAGE)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionByMsgOid(SP) Gönderilen mesaj objid ve emir sıra numarasına göre sistemde yer alan ilgili talimatı çeken
	 *      metot(servis ismi : MKK_INST_FIND_INSTRUCTION_BY_MSGOID)
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionCode(SP) Gönderilen talimat koduna göre sistemde yer alan ilgili talimat bilgisini çeken metot(servis ismi :
	 *      MKK_INST_FIND_INST_CODE)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan bilgilerini çeken metot(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getIsin(SP) ISIN bilgisi ile sistemden o ISIN'e ait bilgileri çeken metot(servis ismi : SECURITIES_GET_ISIN)
	 * @see tr.com.mkk.ksp.mutualfund.YF12#processOrderRefuse(spin) Yatırım fonu iptal giriş bilgilerinin iptal sürecinin gerçekleştirildiği metot
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.YF_FIRST_REFUSE)
	public SP processOrderFirstRefuse(SP spin) throws KSPException { // kontrol ihraçcı üzerinden
		
		try {
			Session session       = HibernateUtil.getSession();
			String relatedMessage = spin.getAsString(MutualFundConstants.LBL_MSG_NO);
			BigDecimal orderNo    = new BigDecimal(spin.getAsString(MutualFundConstants.LBL_ORDER_NO));
			String userCode       = spin.getAsString(MutualFundConstants.LBL_SENDER);
			String messageType    = spin.getAsString(MutualFundConstants.LBL_TYPE);
			String messagePurpose = spin.getAsString(MutualFundConstants.LBL_PURPOSE);
			MfundBsList mfList    = MutualFundUtil.getMutualFundInformation(relatedMessage, orderNo);
			
			if (mfList == null)
				throw new KSPException(ErrorConstants.M008_errorCode, " Onay / iptal Emir sıra numaraları ilgili mesajda tanımlı olmalıdır. Hata Kodu=”M008”");
			
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(mfList);
				session.refresh(mfList);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "");
			}
			
			if (!(mfList.getOpStat().equals(KSPConstants.MF_APPROVE) || mfList.getOpStat().equals(KSPConstants.MF_DUZELT)))
				throw new KSPException(ErrorConstants.M028_errorCode, "Emir sıra numaralarının durumu “ON:Onay” veya “DG-Düzeltme” olmalıdır. Hata Kodu =”M028”");
			
			String isin = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN);
			spin.put(MutualFundConstants.LBL_ISIN, isin);
			String investorMemberOid = MutualFundUtil.getSecIsin(isin).getAsString(MutualFundConstants.LBL_MBR_ID_OID);
			String investorMember2 = MutualFundUtil.getMemberByOid(investorMemberOid).getAsString(MutualFundConstants.LBL_MBR_ID);
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember2, KSPConstants.YATIRIM_FONU,
					MutualFundConstants.PURPOSE_FIRST_REFUSE);
			if (authBag.isEmpty())
				throw new KSPException(MY04_errorCode, "Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol\r\n"
						                             + "	 edilir. Hata kodu = \"MY04”");
			
			// FIRST_ACCEPT kismindan kopyalaniyor. KSP-9178
			String mic = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_MIC);
			SP temper = MutualFundUtil.getSecIsin(isin);
			boolean ownerOF = false;
			String ownerOid = temper.getAsString(MutualFundConstants.LBL_MBR_ID_OID);
			String owner = MutualFundUtil.getMemberByOid(ownerOid).getAsString(MutualFundConstants.LBL_MBR_ID);
			SP tmpAccSnd = new SP();
			tmpAccSnd.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpAccSnd.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAccSnd.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_FIRST_ACCEPT);
			tmpAccSnd.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.S_FLAG);
			tmpAccSnd.put(MutualFundConstants.LBL_MIC_CODE, mic);
			tmpAccSnd.put(MutualFundConstants.LBL_MBR_OID, ownerOid);
			MutualFundUtil.validateMember(tmpAccSnd);

			SP tmpMbr = new SP();
			tmpMbr.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpMbr.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpMbr.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_FIRST_ACCEPT);
			tmpMbr.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.S_FLAG);
			tmpMbr.put(MutualFundConstants.LBL_MIC_CODE, mic);
			tmpMbr.put(MutualFundConstants.LBL_MBR_OID, mfList.getIiMbrIdOid());
			MutualFundUtil.validateMember(tmpMbr);
			SP outBag2 = new SP();
			SP tmpSP = new SP();
			String invMemOid = mfList.getIiMbrIdOid();
			@SuppressWarnings("unchecked")
			Query<MfundMbrParams> query2 = session.createQuery("select mf from MfundMbrParams as mf where mf.mbrIdOid=:mbrIdOid and mf.isinMicOid=:isinMicOid and mf.recordStatus=:recordStatus order by mf.mbrIdOid");
			query2.setParameter(QUERY_PARAM_MBR_ID_OID, invMemOid);
			query2.setParameter(QUERY_PARAM_ISIN_MIC_OID, mfList.getIsinMicOid());
			query2.setParameter(QUERY_PARAM_RECORD_STATUS, MutualFundConstants.A_FLAG);
			List<MfundMbrParams> quer2MfunMbrParamsList = query2.list();
			int listIndex = 0;
			for(MfundMbrParams mFMParamsItem : quer2MfunMbrParamsList) {
				tmpSP.put(MutualFundConstants.LBL_OID, mFMParamsItem.getMbrIdOid());
				tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				SP member2 = ServiceExecuter.execute(tmpSP);
				outBag2.put(MutualFundConstants.LBL_TABLE, listIndex, MutualFundConstants.LBL_PERM_MEMBER, member2.get(MutualFundConstants.LBL_MBR_ID).toString());
				outBag2.put(MutualFundConstants.LBL_TABLE, listIndex, MutualFundConstants.LBL_PERM_MEMBER_DESC,	member2.get(MutualFundConstants.LBL_MBR_TITLE).toString());
				outBag2.put(MutualFundConstants.LBL_TABLE, listIndex, MutualFundConstants.LBL_REQ_LASTTIME, mFMParamsItem.getLatestNotTime());
				outBag2.put(MutualFundConstants.LBL_TABLE, listIndex, MutualFundConstants.LBL_OBJID, mFMParamsItem.getObjid());
				outBag2.put(MutualFundConstants.LBL_DAYS_FOR_NOTIF, mFMParamsItem.getDaysForNotification().toString());
				++listIndex;
			}
			String daysNotf = MutualFundConstants.BLANK;
			if (ownerOF)
				daysNotf = MutualFundConstants.VAL_STR_0;
			
			if (!outBag2.isEmpty())
				daysNotf = outBag2.getAsString(MutualFundConstants.LBL_DAYS_FOR_NOTIF);
			
			if (daysNotf.equals(MutualFundConstants.BLANK))
				throw new KSPException(ErrorConstants.YF03_errorCode);
			
			MKKDateTime valorDt = new MKKDateTime(mfList.getValorDate());
			MKKDateTime valorNotfDt = MKKDateTimeUtil.addDays(valorDt, (-1) * (Integer.parseInt(daysNotf)));
			MKKDateTime today = new MKKDateTime(true);
			
			if (MKKDateTimeUtil.isBeforeDate(valorDt, today) || MKKDateTimeUtil.isBeforeDate(today, valorNotfDt))
				throw new KSPException(ErrorConstants.T085_errorCode, "Güncel tarih, valör tarihi ile (valör - ihbar günsayısı) aralığında olmalıdır.Hata Kodu = “T085”");
			
			String frmAccOid = MutualFundUtil.getAccountByClass(owner, KSPConstants.IHRACCI_STLBLR_PYLR_HSB)
					.getAsString(MutualFundConstants.LBL_ACC_OID);
			// İhraçcı satılabilir paylar havuzu için Hesap Geçerlilik kontrolu yapılır.
			SP tmpAccIs = new SP();
			tmpAccIs.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpAccIs.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAccIs.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_FIRST_REFUSE);
			tmpAccIs.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.BLANK);
			tmpAccIs.put(MutualFundConstants.LBL_ACC_OID, frmAccOid);
			MutualFundUtil.validateAccount(tmpAccIs);
			// Alım/satım yapan işlemci hesap için Hesap Geçerlilik kontrolu yapılır.
			SP tmpAccIn = new SP();
			tmpAccIn.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpAccIn.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAccIn.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_FIRST_REFUSE);
			tmpAccIn.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, (mfList.getBsFlag().equals(MutualFundConstants.B_FLAG)) ? MutualFundConstants.R_FLAG : MutualFundConstants.S_FLAG);
			tmpAccIn.put(MutualFundConstants.LBL_ACC_OID, mfList.getInvAccNoOid());
			MutualFundUtil.validateAccount(tmpAccIn);
			String secAddDef = mfList.getAddDefCodeOid();
			String addDefCode = MutualFundUtil.getSecAddDefByOid(secAddDef).getAsString(MutualFundConstants.LBL_ADD_DEF_CODE);
			// Ek Tanım Geçerlilik kontrolu yapılır.
			SP tmpAdc = new SP();
			tmpAdc.put(MutualFundConstants.LBL_ADD_DEF_CODE, addDefCode);
			tmpAdc.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpAdc.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAdc.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_FIRST_REFUSE);
			tmpAdc.put(MutualFundConstants.LBL_MBR_ID, owner);
			tmpAdc.put(MutualFundConstants.LBL_SENDER_RECEIVER, MutualFundConstants.S_FLAG);
			MutualFundUtil.validateAddDefCode(tmpAdc);
			// ISIN-MIC Geçerlilik kontrolu yapılır.
			MutualFundUtil.validateISIN(isin, mic, userCode, messageType, messagePurpose);

			mfList.setOpStat(KSPConstants.MF_FIRST_REFUSE);
			mfList.setRecordStatus(MutualFundConstants.A_FLAG);
			session.update(mfList);
			session.flush();
			try {
				SP authBag3 = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember2, KSPConstants.YATIRIM_FONU,
						MutualFundConstants.PURPOSE_REFUSE);
				if (!authBag3.isEmpty()) 
					processOrderRefuse(spin);
				
			}
			catch (KSPException e2) {
				throw e2;
			}
			spin.put(MutualFundConstants.LBL_ISSUER_MEMBER,
					MutualFundUtil.getMemberByOid(MutualFundUtil
							.getSecIsin(MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN))
							.getAsString(MutualFundConstants.LBL_MBR_ID_OID)).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_BUYSELL_MEMBER,
					MutualFundUtil.getMemberByOid(mfList.getIiMbrIdOid()).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_PURPOSE, MutualFundConstants.PURPOSE_FIRST_REFUSE);
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, _0000_errorCode);
			ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile yatırım fonları giriş bilgilerinin doğruluğunu kontrol ederek veritabanındaki ilgili kaydın durumunu kabul onaya çevirme işlemini
	 * gerçekleştiren metot. <br>
	 * İşlem, satış ve serbest ise fon satış talimatı, alış serbest ise fon alış talimatı oluşur.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanındaki ilgili veriyi kabul onay durumuna çevirecek olan yatırım fonu giriş bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsList Yatırım fonu bilgilerini içeren yatırım fonu nesnesi.
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsListView Yatırım fonu bilgilerini içeren veritabanında yatırım fonu view'a karşılık gelen yatırım fonu tipindeki nesne.
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundMbrParams Katılma Belgeleri Genel Parametre tipindeki nesne.
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#validateMember(SP) Gönderilen üye bilgilerine göre o üyenin geçerliliğini kontrol edip ilgili üyeye ait objid'yi ve kodu çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_MEMBER)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(servis ismi :
	 *      ACCESS_CONTROL_GET_MESSAGE)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan bilgilerini çeken metot(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#validateAccount(SP) Gönderilen hesap bilgilerine göre o hesabın geçerliliğini kontrol edip ilgili hesaba ait bilgileri çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_ACCOUNT)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) İlgili üyeye ait ilgili hesaptaki bakiyeleri çeken metot(servis ismi : ACCOUNT_GET_ACCOUNT)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateAddDefCode(SP) Gönderilen ek tanım bilgilerine göre o ek tanımın geçerliliğini kontrol edip ilgili ek tanıma ait bilgileri
	 *      çeken metot(servis ismi : SECURITIES_VALIDATE_SEC_ADDEF)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Objid'si verilmiş ek tanım bilgilerini sistemden çeken metot(servis ismi : SECURITIES_GET_ADDITIONAL_DEF)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateIsinMic(SP) Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken
	 *      metot(servis ismi : SECURITIES_VALIDATE_ISIN_MIC)
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionCode(SP) Gönderilen talimat koduna göre sistemde yer alan ilgili talimat bilgisini çeken metot(servis ismi :
	 *      MKK_INST_FIND_INST_CODE)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getIsin(SP) ISIN bilgisi ile sistemden o ISIN'e ait bilgileri çeken metot(servis ismi : SECURITIES_GET_ISIN)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getMbrAccByClassAndCode(SP) Üye ve hesap sınıfı ile ilgili hesabın objid'sini çeken metot(servis ismi : ACCOUNT_GET_MBRACC_BY_CLASS)
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccountFromCode(SP) Alt hesap numarasına göre objid'sini çeken metot(servis ismi : GET_SUBACCOUNT_FROM_CODE)
	 * @see tr.com.mkk.ksp.instruction.internal.BalanceUtil#getBalance(SP) Gönderilen ek tanım, hesap objid, alt hesap objid, kıymet objid'sine göre sistemdeki bakiyeyi çeken metot(servis ismi
	 *      : INSTRUCTION_GET_BALANCE)
	 * @see tr.com.mkk.ksp.instruction.OR10#createInstruction(SP) Gönderilen bilgilere ait talimatı oluşturup s,steme kaydeden metot(servis ismi : MKK_INST_CREATE_INSTRUCTION)
	 * @see tr.com.mkk.ksp.dvp.internal.DVPUtil#insertNewDVPContract(SP) Gönderilen parametreler ile sisteme yeni DVP kontratı oluşturan metot(servis ismi : SV_INSERT_NEW_DVP_CONTRACT)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getTodaySecurityPrice(SP) Kıymete ait olan birim fiyat bilgilerini çeken metot(servis ismi : SECURITIES_GET_SECURITY_PRICE)
	 * @see tr.com.mkk.ksp.dvp.SV18#createInstruction(SP) DVP talimatını oluşturan metot(servis ismi : SV_CREATE_SVBLK_INSTRUCTION)
	 * @see tr.com.mkk.ksp.dvp.internal.DVPUtil#getNewDVPContractNo(SP) Sistemden yeni DVP kontrat numarası çeken metot(servis ismi : SV_GET_NEW_DVP_CONTRACT_NO)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.YF_ACCEPT)
	public static SP processOrderAccept(SP spin) throws KSPException {
		
		try {
			Session session       = HibernateUtil.getSession();
			String relatedMessage = spin.getAsString(MutualFundConstants.LBL_MSG_NO);
			BigDecimal orderNo    = new BigDecimal(spin.getAsString(MutualFundConstants.LBL_ORDER_NO));
			String issuerMbrId    = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			MutualFundUtil.getMemberById(issuerMbrId).getAsString(MutualFundConstants.LBL_MBR_OID);
			String userCode       = spin.getAsString(MutualFundConstants.LBL_SENDER);
			String messageType    = spin.getAsString(MutualFundConstants.LBL_TYPE);
			String messagePurpose = spin.getAsString(MutualFundConstants.LBL_PURPOSE);
			MfundBsList mfList    = MutualFundUtil.getMutualFundInformation(relatedMessage, orderNo);
			
			if (mfList == null) 
				throw new KSPException(ErrorConstants.M008_errorCode, "Onay / iptal Emir sıra numaraları  ilgili mesajda tanımlı olmalıdır. Hata Kodu=”M008”");
			
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(mfList);
				session.refresh(mfList);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "");
			}
			
			if (!KSPConstants.MF_FIRST_ACCEPT.equals(mfList.getOpStat()))
				throw new KSPException(ErrorConstants.M030_errorCode, "Onaylanan Emir sıra numaralarının durumu “KG:İlk Kabul” olmalıdır. Hata Kodu =”M030”");
			
			String mic       = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_MIC);
			String isin      = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN);
			spin.put(MutualFundConstants.LBL_ISIN, isin);
			SP temper        = MutualFundUtil.getSecIsin(isin);
			boolean ownerOF  = false;
			String invMemOid = mfList.getIiMbrIdOid();
			String ownerOid  = temper.getAsString(MutualFundConstants.LBL_MBR_ID_OID);
			String owner     = MutualFundUtil.getMemberByOid(ownerOid).getAsString(MutualFundConstants.LBL_MBR_ID);
			if (ownerOid.equals(invMemOid))
				ownerOF = true;			
			
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, owner, KSPConstants.YATIRIM_FONU,
					MutualFundConstants.PURPOSE_ACCEPT);
			if (authBag.isEmpty())
				throw new KSPException(MY04_errorCode, "Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir.  Hata kodu = \"MY04”");
			
			// İhracçı kurum kotrolü yapılır. Üye Geçerlilik kontrolu yapılır.
			SP tmpMemIs = new SP();
			tmpMemIs.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpMemIs.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpMemIs.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_ACCEPT);
			tmpMemIs.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.S_FLAG);
			tmpMemIs.put(MutualFundConstants.LBL_MIC_CODE, mic);
			tmpMemIs.put(MutualFundConstants.LBL_MBR_OID, ownerOid);
			MutualFundUtil.validateMember(tmpMemIs);
			// Onaylanan ilgili mesajdaki A/S yapan kurum kotrolü yapılır. Üye
			// Geçerlilik kontrolu yapılır.
			SP tmpMemIn = new SP();
			tmpMemIn.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpMemIn.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpMemIn.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_ACCEPT);
			tmpMemIn.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.S_FLAG);
			tmpMemIn.put(MutualFundConstants.LBL_MIC_CODE, mic);
			tmpMemIn.put(MutualFundConstants.LBL_MBR_OID, mfList.getIiMbrIdOid());
			MutualFundUtil.validateMember(tmpMemIn);
			String frmAccOid = MutualFundUtil.getAccountByClass(owner, KSPConstants.IHRACCI_STLBLR_PYLR_HSB)
					.getAsString(MutualFundConstants.LBL_ACC_OID);
			// İhraçcı satılabilir paylar havuzu için Hesap Geçerlilik kontrolu yapılır.
			SP tmpAccIs = new SP();
			tmpAccIs.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpAccIs.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAccIs.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_ACCEPT);
			tmpAccIs.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.BLANK);
			tmpAccIs.put(MutualFundConstants.LBL_ACC_OID, frmAccOid);
			MutualFundUtil.validateAccount(tmpAccIs);
			// Alım/satım yapan işlemci hesap için Hesap Geçerlilik kontrolu yapılır.
			SP tmpAccIn = new SP();
			tmpAccIn.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpAccIn.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAccIn.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_ACCEPT);
			tmpAccIn.put(MutualFundConstants.LBL_SEND_OR_RECEIVE,(mfList.getBsFlag().equals(MutualFundConstants.B_FLAG)) ? MutualFundConstants.R_FLAG : MutualFundConstants.S_FLAG);
			tmpAccIn.put(MutualFundConstants.LBL_ACC_OID, mfList.getInvAccNoOid());

			MutualFundUtil.validateAccount(tmpAccIn);

			SP outBag2 = new SP();
			SP tmpSP = new SP();
			@SuppressWarnings("unchecked")
			Query<MfundMbrParams> query2 = session.createQuery("select mf from MfundMbrParams as mf where mf.mbrIdOid=:mbrIdOid and mf.isinMicOid=:isinMicOid and mf.recordStatus=:recordStatus order by mf.mbrIdOid");
			query2.setParameter(QUERY_PARAM_MBR_ID_OID, invMemOid);
			query2.setParameter(QUERY_PARAM_ISIN_MIC_OID, mfList.getIsinMicOid());
			query2.setParameter(QUERY_PARAM_RECORD_STATUS, MutualFundConstants.A_FLAG);
			List<MfundMbrParams> mFundMbrParamsList = query2.list();
			int listIndex = 0;
			for(MfundMbrParams mFundMbrParamsItem : mFundMbrParamsList) {
				tmpSP.put(MutualFundConstants.LBL_OID, mFundMbrParamsItem.getMbrIdOid());
				tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				SP member2 = ServiceExecuter.execute(tmpSP);
				outBag2.put(MutualFundConstants.LBL_TABLE, listIndex, MutualFundConstants.LBL_PERM_MEMBER, member2.get(MutualFundConstants.LBL_MBR_ID).toString());
				outBag2.put(MutualFundConstants.LBL_TABLE, listIndex, MutualFundConstants.LBL_PERM_MEMBER_DESC,	member2.get(MutualFundConstants.LBL_MBR_TITLE).toString());
				outBag2.put(MutualFundConstants.LBL_TABLE, listIndex, MutualFundConstants.LBL_REQ_LASTTIME, mFundMbrParamsItem.getLatestNotTime());
				outBag2.put(MutualFundConstants.LBL_TABLE, listIndex, MutualFundConstants.LBL_OBJID, mFundMbrParamsItem.getObjid());
				outBag2.put(MutualFundConstants.LBL_DAYS_FOR_NOTIF, mFundMbrParamsItem.getDaysForNotification().toString());
				++listIndex;
			}
			String daysNotf = MutualFundConstants.BLANK;
			if (ownerOF)
				daysNotf = MutualFundConstants.VAL_STR_0;
			
			if (!outBag2.isEmpty())
				daysNotf = outBag2.getAsString(MutualFundConstants.LBL_DAYS_FOR_NOTIF);
			
			if (daysNotf.equals(MutualFundConstants.BLANK))
				throw new KSPException(ErrorConstants.YF03_errorCode);
			
			MKKDateTime valorDt = new MKKDateTime(mfList.getValorDate());
			MKKDateTime valorNotfDt = MKKDateTimeUtil.addDays(valorDt, (-1) * (Integer.parseInt(daysNotf)));
			MKKDateTime today = new MKKDateTime(true);
			
			if (MKKDateTimeUtil.isBeforeDate(valorDt, today) || MKKDateTimeUtil.isBeforeDate(today, valorNotfDt))
				throw new KSPException(ErrorConstants.T085_errorCode, "Güncel tarih, valör tarihi ile (valör - ihbar günsayısı) aralığında olmalıdır.Hata Kodu = “T085”");
			
			MutualFundUtil.getAccountByOid(mfList.getInvAccNoOid()).getAsString(MutualFundConstants.LBL_ACC_NO);
			String secAddDef = mfList.getAddDefCodeOid();
			String addDefCode = MutualFundUtil.getSecAddDefByOid(secAddDef).getAsString(MutualFundConstants.LBL_ADD_DEF_CODE);
			// Ek Tanım Geçerlilik kontrolu yapılır.
			SP tmpAdc = new SP();
			tmpAdc.put(MutualFundConstants.LBL_ADD_DEF_CODE, addDefCode);
			tmpAdc.put(MutualFundConstants.LBL_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			tmpAdc.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpAdc.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_ACCEPT);
			tmpAdc.put(MutualFundConstants.LBL_MBR_ID, owner);
			tmpAdc.put(MutualFundConstants.LBL_SENDER_RECEIVER, MutualFundConstants.S_FLAG);
			MutualFundUtil.validateAddDefCode(tmpAdc);
			MutualFundUtil.validateISIN(isin, mic, userCode, messageType, messagePurpose);
			MutualFundUtil.findInstCodeOidByCode(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI)
					.getAsString(MutualFundConstants.LBL_MKK_INST_CODE_OID);
			MutualFundUtil.findInstCodeOidByCode(KSPConstants.FON_SATIS_TALIMATI).getAsString(MutualFundConstants.LBL_MKK_INST_CODE_OID);
			String investorMemberOid = MutualFundUtil.getSecIsin(spin.getAsString(MutualFundConstants.LBL_ISIN))
					.getAsString(MutualFundConstants.LBL_MBR_ID_OID);
			String investorMember2 = MutualFundUtil.getMemberByOid(investorMemberOid).getAsString(MutualFundConstants.LBL_MBR_ID);
			String fromAccOid = MutualFundUtil.getAccountByClass(investorMember2, KSPConstants.IHRACCI_STLBLR_PYLR_HSB)
					.getAsString(MutualFundConstants.LBL_ACC_OID);
			String yFSATinstCode = MutualFundUtil.findInstCodeOidByCode(KSPConstants.FON_SATIS_TALIMATI)
					.getAsString(MutualFundConstants.LBL_MKK_INST_CODE_OID);
			String subAccSERB = MutualFundUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(MutualFundConstants.LBL_SUBACCOID_LC);
			MutualFundUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ).getAsString(MutualFundConstants.LBL_SUBACCOID_LC);
			String subAccTEKA = MutualFundUtil.getSubAccountFromCode(KSPConstants.TRANSFER_EDILECEK_KIYMETLER)
					.getAsString(MutualFundConstants.LBL_SUBACCOID_LC);
			// Valör, işlem günü ile aynı ise Satıcı Yatırımcı Hesabının
			// bakiyesi yeterli olmalıdır. Hata kodu= “B025”
			if (mfList.getBsFlag().equals(MutualFundConstants.S_FLAG) && MKKDateTimeUtil.isEqualsDate(valorDt, today)) {
				BigDecimal balanceInv = MutualFundUtil
						.getBalance(mfList.getAddDefCodeOid(), mfList.getInvAccNoOid(),
								MutualFundUtil.getSubAccountFromCode(KSPConstants.TRANSFER_EDILECEK_KIYMETLER)
										.getAsString(MutualFundConstants.LBL_SUBACCOID_LC),
								mfList.getIsinMicOid())
						.get(MutualFundConstants.LBL_BALANCE).toBigDecimal();
				if (balanceInv.compareTo(mfList.getAmount()) < 0)
					throw new KSPException(ErrorConstants.B025_errorCode);
				
			}
			// Alış kayıtları için ihraçcı satılabilir paylar havuz hesabında
			// alınacak adetten büyük eşit miktarda bakiye olmalıdır. Hata Kodu = “YF26”
			if (mfList.getBsFlag().equals(MutualFundConstants.B_FLAG)) {
				String investorMemberOid3 = MutualFundUtil
						.getSecIsin(MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN))
						.getAsString(MutualFundConstants.LBL_MBR_ID_OID);
				String investorMember4 = MutualFundUtil.getMemberByOid(investorMemberOid3).getAsString(MutualFundConstants.LBL_MBR_ID);
				BigDecimal balance = MutualFundUtil.getBalance(mfList.getAddDefCodeOid(),
						MutualFundUtil.getAccountByClass(investorMember4, KSPConstants.IHRACCI_STLBLR_PYLR_HSB)
								.getAsString(MutualFundConstants.LBL_ACC_OID),
						MutualFundUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(MutualFundConstants.LBL_SUBACCOID_LC),
						mfList.getIsinMicOid()).get(MutualFundConstants.LBL_BALANCE).toBigDecimal();
				if (balance.compareTo(mfList.getAmount()) < 0)
					throw new KSPException(ErrorConstants.YF26_errorCode);
				
			}

			SP issuerSP = new SP();
			issuerSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			issuerSP.put("ISIN_MIC_OID", mfList.getIsinMicOid());

			issuerSP = ServiceExecuter.execute(issuerSP);

			if (mfList.getBsFlag().equals(MutualFundConstants.S_FLAG)) {
				if (mfList.getCtransFlag().equals(MutualFundConstants.N_FLAG)) {
					SP createInstructionSP = new SP();
					createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ID, HibernateUtil.sequenceGenerator(MutualFundConstants.VAL_SQNC_INST));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_SEQ_NO, MutualFundConstants.VAL_STR_1);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CODE_OID, yFSATinstCode);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_DATE, MKKDateTimeUtil.formatAsMKKDate(mfList.getMbrProcDate()));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ADD_DEF_CODE_OID, secAddDef);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_STATUS, KSPConstants.ILK_GIRIS);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_AMOUNT, mfList.getAmount());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_REMAINDER, mfList.getAmount());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_START_DATE, new MKKDateTime(mfList.getValorDate()).toString());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_START_TIME, KSPConstants.DEFAULT_INST_START_TIME);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_END_DATE, new MKKDateTime(mfList.getValorDate()).toString());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_END_TIME, KSPConstants.DEFAULT_INST_END_TIME);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_PIECED, MutualFundConstants.N_FLAG);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_PRIORITY, new BigDecimal(50));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_MEMBER_OID, mfList.getIiMbrIdOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_MEMBER_OID, issuerSP.getAsString("MBR_ID_OID"));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_ACC_OID, mfList.getInvAccNoOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_ACC_OID, fromAccOid);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ISINMIC_OID, mfList.getIsinMicOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_SUB_OID, subAccTEKA);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_SUB_OID, subAccSERB);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CSD_PRIORITY, new BigDecimal(1));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_SEQ_NO, mfList.getMsgSeqNo());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_ID_OID, mfList.getMsgIdOid());

					ServiceExecuter.execute(createInstructionSP);
				}
			}
			else {
				MutualFundUtil.getAccountByClass(investorMember2, KSPConstants.IHRACCI_STLBLR_PYLR_HSB).getAsString(MutualFundConstants.LBL_ACC_OID);
				String yFALSinstCode = MutualFundUtil.findInstCodeOidByCode(KSPConstants.FON_ALIS_TALIMATI)
						.getAsString(MutualFundConstants.LBL_MKK_INST_CODE_OID);
				if (mfList.getCtransFlag().equals(MutualFundConstants.N_FLAG)) {

					SP createInstructionSP = new SP();
					createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ID, HibernateUtil.sequenceGenerator(MutualFundConstants.VAL_SQNC_INST));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_SEQ_NO, MutualFundConstants.VAL_STR_1);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CODE_OID, yFALSinstCode);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_DATE, MKKDateTimeUtil.formatAsMKKDate(mfList.getMbrProcDate()));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ADD_DEF_CODE_OID, secAddDef);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_STATUS, KSPConstants.ILK_GIRIS);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_AMOUNT, mfList.getAmount());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_REMAINDER, mfList.getAmount());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_START_DATE, new MKKDateTime(mfList.getValorDate()).toString());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_START_TIME, KSPConstants.DEFAULT_INST_START_TIME);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_END_DATE, new MKKDateTime(mfList.getValorDate()).toString());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_END_TIME, KSPConstants.DEFAULT_INST_END_TIME);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_PIECED, MutualFundConstants.N_FLAG);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_PRIORITY, new BigDecimal(50));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_MEMBER_OID, issuerSP.getAsString("MBR_ID_OID"));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_MEMBER_OID, mfList.getIiMbrIdOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_ACC_OID, fromAccOid);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_ACC_OID, mfList.getInvAccNoOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ISINMIC_OID, mfList.getIsinMicOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_SUB_OID, subAccSERB);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_SUB_OID, subAccSERB);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CSD_PRIORITY, new BigDecimal(1));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_SEQ_NO, mfList.getMsgSeqNo());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_ID_OID, mfList.getMsgIdOid());

					ServiceExecuter.execute(createInstructionSP);
				}
			}
			mfList.setOpStat(KSPConstants.MF_ACCEPT);
			session.update(mfList);
			session.flush();
			spin.put(MutualFundConstants.LBL_ISSUER_MEMBER,
					MutualFundUtil.getMemberByOid(MutualFundUtil
							.getSecIsin(MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN))
							.getAsString(MutualFundConstants.LBL_MBR_ID_OID)).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_BUYSELL_MEMBER,
					MutualFundUtil.getMemberByOid(mfList.getIiMbrIdOid()).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_PURPOSE, MutualFundConstants.PURPOSE_ACCEPT);
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, _0000_errorCode);
			ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile yatırım fonları giriş bilgilerinin doğruluğunu kontrol ederek veritabanındaki ilgili kaydın durumunu alışsa ret onaya çevirme
	 * işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanındaki ilgili veriyi iptal durumuna çevirecek olan yatırım fonu giriş bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsList Yatırım fonu bilgilerini içeren yatırım fonu nesnesi.
	 * @see tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(servis ismi :
	 *      COMMON_GET_MESSAGE)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionByMsgOid(SP) Gönderilen mesaj objid ve emir sıra numarasına göre sistemde yer alan ilgili talimatı çeken
	 *      metot(servis ismi : MKK_INST_FIND_INSTRUCTION_BY_MSGOID)
	 * @see tr.com.mkk.ksp.instruction.OR12#cancelInstruction(SP) Gönderilen talimat iptal objid, talimat iptal tipi ve mesaj objid'sine göre ilgili talimatı iptal eden metot(servis ismi :
	 *      MKK_INST_CANCEL_INSTRUCTION)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.YF_REFUSE)
	public SP processOrderRefuse(SP spin) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			String relatedMessage = spin.getAsString(MutualFundConstants.LBL_MSG_NO);
			BigDecimal orderNo = new BigDecimal(spin.getAsString(MutualFundConstants.LBL_ORDER_NO));
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			MfundBsList mfList = MutualFundUtil.getMutualFundInformation(relatedMessage, orderNo);
			
			if (mfList == null) 
				throw new KSPException(ErrorConstants.M008_errorCode, "Onay/ iptal Emir sıra numaraları ilgili mesajda tanımlı olmalıdır. Hata Kodu=”M008”");
			
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(mfList);
				session.refresh(mfList);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "");
			}
			
			if (!(mfList.getOpStat().equals(KSPConstants.MF_FIRST_REFUSE))) 
				throw new KSPException(ErrorConstants.M029_errorCode, "Emir sıra numaralarının durumu “KG:İlk Kabul” veya “RG:İlk Red” olmalıdır. Hata Kodu =”M029”");
			
			String isin     = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN);
			SP temper       = MutualFundUtil.getSecIsin(isin);
			String ownerOid = temper.getAsString(MutualFundConstants.LBL_MBR_ID_OID);
			String owner    = MutualFundUtil.getMemberByOid(ownerOid).getAsString(MutualFundConstants.LBL_MBR_ID);
			
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, owner, KSPConstants.YATIRIM_FONU,
					MutualFundConstants.PURPOSE_REFUSE);
			if (authBag.isEmpty())
				throw new KSPException(MY04_errorCode, "Mesaj gönderen  kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata kodu = \"MY04”");
			
			mfList.setOpStat(KSPConstants.MF_REFUSE);
			mfList.setRecordStatus(MutualFundConstants.A_FLAG);
			session.saveOrUpdate(mfList);
			session.flush();

			// İlgili mesaj ve emir sıra numarsına ait YFSAB talimatının tamamı
			// gerçekleşmiş olmalıdır. Hata Kodu = “YF22” PRT-6180 gereği ekleniyor
			if (mfList.getBsFlag().equals(MutualFundConstants.S_FLAG)) {
				if (mfList.getCtransFlag().equals(MutualFundConstants.N_FLAG)) {
					SP relatedInst = MutualFundUtil.findInstByMsgOid(mfList.getMsgIdOid(), mfList.getMsgSeqNo());
					for (int j = 0; j < relatedInst.getSize(MutualFundConstants.LBL_INST_TABLE); j++) {
						String reaminder = relatedInst.getAsString(MutualFundConstants.LBL_INST_TABLE, j, MutualFundConstants.LBL_INST_REMAINDER);
						if (new BigDecimal(reaminder).compareTo(new BigDecimal(0)) != 0)
							throw new KSPException(ErrorConstants.YF22_errorCode);
						
					}
				}
			}

			if (mfList.getBsFlag().equals(MutualFundConstants.S_FLAG)) {
				SP relatedInst = MutualFundUtil.findInstByMsgOid(mfList.getMsgIdOid(), mfList.getMsgSeqNo());
				for (int j = 0; j < relatedInst.getSize(MutualFundConstants.LBL_INST_TABLE); j++) {
					// Talimat iptali, ters talimat yaratilir.
					SP createInstructionSP = new SP();
					createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);					
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ID, getInstactionId());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_SEQ_NO, mfList.getMsgSeqNo());
					String yFSITinstCode = MutualFundUtil.findInstCodeOidByCode(KSPConstants.FON_BLOKAJ_IPTAL_TALIMATI).getAsString(MutualFundConstants.LBL_MKK_INST_CODE_OID);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CODE_OID, yFSITinstCode);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_DATE, new MKKDateTime(true).toDateString());
					String secAddDef = mfList.getAddDefCodeOid();
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ADD_DEF_CODE_OID, secAddDef);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_STATUS, KSPConstants.ILK_GIRIS);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_AMOUNT, mfList.getAmount());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_REMAINDER, mfList.getAmount());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_START_DATE, new MKKDateTime(true).toDateString());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_START_TIME, new MKKDateTime(false).toTimeString());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_END_DATE, new MKKDateTime(true).toDateString());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_END_TIME, KSPConstants.DEFAULT_INST_END_TIME);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_PIECED, MutualFundConstants.N_FLAG);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_PRIORITY, new BigDecimal(50));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_MEMBER_OID, mfList.getIiMbrIdOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_MEMBER_OID, mfList.getIiMbrIdOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_ACC_OID, mfList.getInvAccNoOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_ACC_OID, mfList.getInvAccNoOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ISINMIC_OID, mfList.getIsinMicOid());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_SUB_OID, KSPConstants.TRANSFER_EDILECEK_KIYMETLER);
					String subAccSERB = MutualFundUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(MutualFundConstants.LBL_SUBACCOID_LC);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_SUB_OID, subAccSERB);
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CSD_PRIORITY, new BigDecimal(1));
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_SEQ_NO, mfList.getMsgSeqNo());
					createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_ID_OID, mfList.getMsgIdOid());

					ServiceExecuter.execute(createInstructionSP);

				}
			}
			spin.put(MutualFundConstants.LBL_ISSUER_MEMBER,	MutualFundUtil.getMemberByOid(MutualFundUtil
							.getSecIsin(MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN))
							.getAsString(MutualFundConstants.LBL_MBR_ID_OID)).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_BUYSELL_MEMBER, MutualFundUtil.getMemberByOid(mfList.getIiMbrIdOid()).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_PURPOSE, MutualFundConstants.PURPOSE_REFUSE);
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, _0000_errorCode);
			ServiceExecuter.execute(spin);
		}
		catch (KSPException e) {
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	private String getInstactionId() throws KSPException{
		SP insSP = new SP();
		String instrunctionID = "";
		try {			
			insSP.setServiceName(MksServiceEnum.CREATE_INSTRUCTION_ID);
			SP spOut = ServiceExecuter.execute(insSP);
			instrunctionID = spOut.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_ID);
		}
		catch(Exception e) {
			ExceptionHandler.throwException(e);
		}
		return instrunctionID;
	}
	
	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile yatırım fonları giriş bilgilerinin doğruluğunu kontrol ederek veritabanındaki ilgili kaydın durumunu alışsa ret onaya çevirme
	 * işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanındaki ilgili veriyi iptal durumuna çevirecek olan yatırım fonu giriş bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsList Yatırım fonu bilgilerini içeren yatırım fonu nesnesi.
	 * @see tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(servis ismi :
	 *      COMMON_GET_MESSAGE)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionByMsgOid(SP) Gönderilen mesaj objid ve emir sıra numarasına göre sistemde yer alan ilgili talimatı çeken
	 *      metot(servis ismi : MKK_INST_FIND_INSTRUCTION_BY_MSGOID)
	 * @see tr.com.mkk.ksp.instruction.OR12#cancelInstruction(SP) Gönderilen talimat iptal objid, talimat iptal tipi ve mesaj objid'sine göre ilgili talimatı iptal eden metot(servis ismi :
	 *      MKK_INST_CANCEL_INSTRUCTION)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.YF_APPROVE_CANCELLATION)
	public SP processOrderApproveCancellation(SP spin) throws KSPException {
		
		try {
			Session session       = HibernateUtil.getSession();
			String relatedMessage = spin.getAsString(MutualFundConstants.LBL_MSG_NO);
			BigDecimal orderNo    = new BigDecimal(spin.getAsString(MutualFundConstants.LBL_ORDER_NO));
			String investorMember = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			String userCode       = spin.getAsString(MutualFundConstants.LBL_SENDER);
			MfundBsList mfList    = MutualFundUtil.getMutualFundInformation(relatedMessage, orderNo);
			
			if (mfList == null)
				throw new KSPException(ErrorConstants.M008_errorCode, "Onay /iptal Emir sıra numaraları ilgili mesajda tanımlı olmalıdır. Hata Kodu=”M008”");
						
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember, KSPConstants.YATIRIM_FONU,
					MutualFundConstants.PURPOSE_CANCELLATION_APPROVE);
			if (authBag.isEmpty()) 
				throw new KSPException(MY04_errorCode, "Mesaj gönderen kullanıcının yetkisi  mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata kodu = \"MY04”");
			
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(mfList);
				session.refresh(mfList);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "");
			}
			
			if (!(mfList.getOpStat().equals(KSPConstants.MF_APPROVE_COMP_CANCEL))) 
				throw new KSPException(M027_errorCode, " Emir sıra numaralarının durumu “IG: İptal Giriş” olmalıdır. Hata Kodu =”M027”");
			
			mfList.setOpStat(KSPConstants.MF_CANCEL);
			mfList.setRecordStatus(MutualFundConstants.A_FLAG);
			session.saveOrUpdate(mfList);
			if (mfList.getBsFlag().equals(MutualFundConstants.S_FLAG)) {
				SP relatedInst = MutualFundUtil.findInstByMsgOid(mfList.getMsgIdOid(), mfList.getMsgSeqNo());
				for (int j = 0; j < relatedInst.getSize(MutualFundConstants.LBL_INST_TABLE); j++) {
					String instCodeOid = relatedInst.getAsString(MutualFundConstants.LBL_INST_TABLE, j, MutualFundConstants.LBL_INST_CODE_OID);
					if (instCodeOid.equals(KSPConstants.YATIRIM_FONU_VIRMAN_BLOKAJ_TALIMATI)) {
						String instOid = relatedInst.getAsString(MutualFundConstants.LBL_INST_TABLE, j, MutualFundConstants.LBL_INST_OID);
						MutualFundUtil.cancelInstruction(instOid, KSPConstants.TUMU_IPTAL, mfList.getMsgIdOid());
					}
				}
			}
			spin.put(MutualFundConstants.LBL_ISSUER_MEMBER,	MutualFundUtil.getMemberByOid(MutualFundUtil
							.getSecIsin(MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN))
							.getAsString(MutualFundConstants.LBL_MBR_ID_OID)).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_BUYSELL_MEMBER,
					MutualFundUtil.getMemberByOid(mfList.getIiMbrIdOid()).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_PURPOSE, MutualFundConstants.PURPOSE_CANCELLATION_APPROVE);
			spin.put("VALOR_DATE", mfList.getValorDate());
			SP spAcc = MutualFundUtil.getAccountByOid(mfList.getInvAccNoOid());
			spin.put("INV_ACCNO", spAcc.getAsString("ACC_NO"));
			SP spIsinMic = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid());
			spin.put("MIC", spIsinMic.getAsString("MIC"));
			spin.put("ISIN", spIsinMic.getAsString("ISIN"));
			SP spAddDef = MutualFundUtil.getSecAddDefByOid(mfList.getAddDefCodeOid());
			spin.put("SEC_ADD_DEF_CODE", spAddDef.getAsString("ADD_DEF_CODE"));
			spin.put("BS_FLAG", mfList.getBsFlag());
			spin.put("AMOUNT", mfList.getAmount());
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, _0000_errorCode);
			ServiceExecuter.execute(spin);
			session.flush();
		}
		catch (KSPException e) {
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile yatırım fonları giriş bilgilerinin doğruluğunu kontrol ederek veritabanındaki ilgili kaydın durumunu alışsa ret onaya çevirme
	 * işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanındaki ilgili veriyi iptal durumuna çevirecek olan yatırım fonu giriş bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsList Yatırım fonu bilgilerini içeren yatırım fonu nesnesi.
	 * @see tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(servis ismi :
	 *      COMMON_GET_MESSAGE)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionByMsgOid(SP) Gönderilen mesaj objid ve emir sıra numarasına göre sistemde yer alan ilgili talimatı çeken
	 *      metot(servis ismi : MKK_INST_FIND_INSTRUCTION_BY_MSGOID)
	 * @see tr.com.mkk.ksp.instruction.OR12#cancelInstruction(SP) Gönderilen talimat iptal objid, talimat iptal tipi ve mesaj objid'sine göre ilgili talimatı iptal eden metot(servis ismi :
	 *      MKK_INST_CANCEL_INSTRUCTION)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.YF_REFUSE_CANCELLATION)
	public SP processOrderRefuseCancellation(SP spin) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			String relatedMessage = spin.getAsString(MutualFundConstants.LBL_MSG_NO);
			BigDecimal orderNo = new BigDecimal(spin.getAsString(MutualFundConstants.LBL_ORDER_NO));
			String investorMember = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			MfundBsList mfList = MutualFundUtil.getMutualFundInformation(relatedMessage, orderNo);
			
			if (mfList == null)
				throw new KSPException(ErrorConstants.M008_errorCode, "Onay / iptal Emir sıra numaraları ilgili mesajda tanımlı olmalıdır. Hata Kodu=”M008”");
						
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, investorMember, KSPConstants.YATIRIM_FONU,
					MutualFundConstants.PURPOSE_CANCELLATION_APPROVE);
			if (authBag.isEmpty()) 
				throw new KSPException(MY04_errorCode, "Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata kodu = \"MY04”");
			
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(mfList);
				session.refresh(mfList);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "");
			}
			
			if (!(mfList.getOpStat().equals(KSPConstants.MF_APPROVE_COMP_CANCEL)))
				throw new KSPException(ErrorConstants.M027_errorCode, "Emir sıra numaralarının durumu “IG: İptal Giriş” olmalıdır. Hata Kodu =”M027”");
			
			mfList.setOpStat(KSPConstants.MF_APPROVE);
			mfList.setRecordStatus(MutualFundConstants.A_FLAG);
			session.saveOrUpdate(mfList);

			spin.put(MutualFundConstants.LBL_ISSUER_MEMBER,	MutualFundUtil.getMemberByOid(MutualFundUtil
							.getSecIsin(MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN))
							.getAsString(MutualFundConstants.LBL_MBR_ID_OID)).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_BUYSELL_MEMBER,
					MutualFundUtil.getMemberByOid(mfList.getIiMbrIdOid()).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_PURPOSE, MutualFundConstants.PURPOSE_CANCELLATION_REFUSE);
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, _0000_errorCode);
			ServiceExecuter.execute(spin);
			session.flush();
		}
		catch (KSPException e) {
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile yatırım fonları giriş bilgilerinin doğruluğunu kontrol ederek veritabanındaki ilgili kaydın durumunu düzeltmeye çevirme işlemini
	 * gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile yatırım fonları giriş bilgilerinin doğruluğunu kontrol ederek veritabanındaki ilgili kaydın durumunu düzeltmeye çevirme
	 *            işlemi için gerekli bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsList Yatırım fonu bilgilerini içeren yatırım fonu nesnesi.
	 * @see tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(servis ismi :
	 *      COMMON_GET_MESSAGE)
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionByMsgOid(SP) Gönderilen mesaj objid ve emir sıra numarasına göre sistemde yer alan ilgili talimatı çeken
	 *      metot(servis ismi : MKK_INST_FIND_INSTRUCTION_BY_MSGOID)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) İlgili üyeye ait ilgili hesaptaki bakiyeleri çeken metot(servis ismi : ACCOUNT_GET_ACCOUNT)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan bilgilerini çeken metot(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateIsinMic(SP) Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken
	 *      metot(servis ismi : SECURITIES_VALIDATE_ISIN_MIC)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.YF_SEND_UPDATE)
	public SP processOrderSendUpdate(SP spin) throws KSPException { // kontrol ihraçcı üzerinden
		
		try {
			Session session = HibernateUtil.getSession();
			String relatedMessage = spin.getAsString(MutualFundConstants.LBL_MSG_NO);
			BigDecimal orderNo = new BigDecimal(spin.getAsString(MutualFundConstants.LBL_ORDER_NO));
			MfundBsList mfList = MutualFundUtil.getMutualFundInformation(relatedMessage, orderNo);
			
			if (mfList == null)
				throw new KSPException(ErrorConstants.M008_errorCode, "Onay / iptal Emir sıra numaraları ilgili mesajda tanımlı olmalıdır. Hata Kodu=”M008”");
			
			String investorMember   = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			String userCode         = spin.getAsString(MutualFundConstants.LBL_SENDER);
			String messageType      = spin.getAsString(MutualFundConstants.LBL_TYPE);
			String messagePurpose   = spin.getAsString(MutualFundConstants.LBL_PURPOSE);
			String isin             = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN);
			SP temper               = MutualFundUtil.getSecIsin(isin);
			String ownerOid = temper.getAsString(MutualFundConstants.LBL_MBR_ID_OID);
			String owner = MutualFundUtil.getMemberByOid(ownerOid).getAsString(MutualFundConstants.LBL_MBR_ID);
			
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, owner, KSPConstants.YATIRIM_FONU,
					MutualFundConstants.PURPOSE_SEND_UPDATE);
			if (authBag.isEmpty())
				throw new KSPException(MY04_errorCode, "Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata kodu = \"MY04”");
			
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(mfList);
				session.refresh(mfList);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "");
			}
			
			if (!(mfList.getOpStat().equals(KSPConstants.MF_FIRST_REFUSE) || mfList.getOpStat().equals(KSPConstants.MF_FIRST_ACCEPT))) 
				throw new KSPException(ErrorConstants.M029_errorCode, "Emir sıra numaralarının durumu “KG:İlk Kabul” veya “RG:İlk Red” olmalıdır. Hata Kodu =”M029”");
			
			MutualFundUtil.getMemberById(investorMember).getAsString(MutualFundConstants.LBL_MBR_OID);
			// İlgili mesaj ve emir sıra numarasının (valör tarihi – İhbar
			// günsayısı) güncel tarihten büyük olmalı veya güncel tarihe eşit
			// ise emir sıra numarası ile ilgili YFSAB talimatının tamamı
			// gerçekleşmemiş olmalıdır. Hata Kodu = “YF18”
			if (!MKKDateTimeUtil.isGreaterThanOrEqualToDate(new MKKDateTime(mfList.getValorDate()), new MKKDateTime(true))) {
				SP relatedInst = MutualFundUtil.findInstByMsgOid(mfList.getMsgIdOid(), mfList.getMsgSeqNo());
				for (int j = 0; j < relatedInst.getSize(MutualFundConstants.LBL_INST_TABLE); j++) {
					String instCode = relatedInst.getAsString(MutualFundConstants.LBL_INST_TABLE, j, MutualFundConstants.LBL_INST_CODE_OID);
					BigDecimal instRemainder = new BigDecimal(
							relatedInst.getAsString(MutualFundConstants.LBL_INST_TABLE, j, MutualFundConstants.LBL_INST_REMAINDER));
					if (instCode.equals(KSPConstants.YATIRIM_FONU_VIRMAN_BLOKAJ_TALIMATI)) {
						if ((instRemainder.compareTo(new BigDecimal(0)) == 0))
							throw new KSPException(ErrorConstants.YF18_errorCode);
						
					}
				}
			}
			MutualFundUtil.getAccountByOid(mfList.getInvAccNoOid()).getAsString(MutualFundConstants.LBL_ACC_NO);
			String mic = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_MIC);
			MutualFundUtil.validateISIN(isin, mic, userCode, messageType, messagePurpose);
			mfList.setOpStat(KSPConstants.MF_DUZELT);
			mfList.setRecordStatus(MutualFundConstants.A_FLAG);
			mfList.setOrderType(KSPConstants.ORDER_TYPE_NEW_ENTER);
			session.update(mfList);
			session.flush();
			spin.put(MutualFundConstants.LBL_ISSUER_MEMBER,	MutualFundUtil.getMemberByOid(MutualFundUtil
							.getSecIsin(MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid()).getAsString(MutualFundConstants.LBL_ISIN))
							.getAsString(MutualFundConstants.LBL_MBR_ID_OID)).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_BUYSELL_MEMBER, MutualFundUtil.getMemberByOid(mfList.getIiMbrIdOid()).getAsString(MutualFundConstants.LBL_MBR_ID));
			spin.put(MutualFundConstants.LBL_PURPOSE, MutualFundConstants.PURPOSE_SEND_UPDATE);
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, _0000_errorCode);
			ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

}