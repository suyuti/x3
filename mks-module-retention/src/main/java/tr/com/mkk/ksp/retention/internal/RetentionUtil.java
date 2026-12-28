package tr.com.mkk.ksp.retention.internal;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.retention.orm.RetentionEntry;
import tr.com.mkk.ksp.securities.orm.PaymentBanEntry;

/**
 * Hapis işlemleri kapsamında kullanılan veritabanı obje bağlantıları, bağımlı diğer servislerin çağrıldığı class.
 * 
 * @author ocilingir
 * @version v1.0 18.10.2004
 */
public class RetentionUtil {

	/**
	 * Gönderilen sebebin objid'sine göre sebep bilgisini çeken metot.
	 * 
	 * @param spIn Sebep objid'si bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return cancelReasonOutSP İlgili sebep bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see Gönderilen sebebin objid'sine göre sebep bilgisini çeken metot (servis ismi : COMMON_GET_REASON_CODE)
	 */
	public static SP getCancelRetentionCauseByOid(SP spIn) throws KSPException {
		SP cancelReasonSP = new SP();
		cancelReasonSP.setServiceName(MksServiceEnum.COMMON_GET_REASON_CODE);
		cancelReasonSP.putAll(spIn);
		SP cancelReasonOutSP = ServiceExecuter.execute(cancelReasonSP);

		return cancelReasonOutSP;
	}

	/**
	 * Parametre olarak gönderilen referans numarasına ait hapis bilgilerini {@link tr.com.mkk.ksp.retention.orm.Retention Retention(hapis objesi)} tipinde dönen metot.
	 * 
	 * @param retRefNo Hapis referans numarası bilgisi.
	 * @return retention ilgili hapis referansına ait hapis bilgilerini içeren {@link tr.com.mkk.ksp.retention.orm.Retention Retention} tipindeki nesne.
	 * @throws KSPException
	 */
	public static RetentionEntry getRetentionInformation(BigDecimal retRefNo) throws KSPException {
		if (retRefNo == null) {
			throw new KSPException(ErrorConstants.TM397_errorCode, "Hapis referans numarası boş....");
		}
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select ret from RetentionEntry as ret where ret.retenRefNo=:retenRefno and ret.recordStatus=:recordStatus and ( ret.opStat=:opStat or ret.opStat=:opStat1 or ret.opStat=:opStat2 ) ");
			query.setParameter("retenRefno", retRefNo);
			query.setParameter("recordStatus", KSPConstants.ACTIVE);
			query.setParameter("opStat", KSPConstants.HP_ENTER);
			query.setParameter("opStat1", KSPConstants.HP_ACCEPT);
			query.setParameter("opStat2", KSPConstants.HPR_CANCEL);
			List it = query.list();
			if (it.isEmpty()) {
				throw new KSPException(ErrorConstants.TM126_errorCode, "Hapis Referans No : " + retRefNo + " olan emrin sistemde kaydı bulunamadı");
			}

			return (RetentionEntry) it.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return null;
	}

	/**
	 * Parametre olarak gönderilen referans numarasına ait hapis bilgilerini {@link tr.com.mkk.ksp.retention.orm.Retention Retention(hapis objesi)} tipinde dönen metot.
	 * 
	 * @param canRetRefNo İptal edilen hapis referans numarası bilgisi.
	 * @return retention ilgili hapis referansına ait hapis bilgilerini içeren {@link tr.com.mkk.ksp.retention.orm.Retention Retention} tipindeki nesne.
	 * @throws KSPException
	 */
	public static RetentionEntry getCancelRetentionInformation(BigDecimal canRetRefNo) throws KSPException {

		if (canRetRefNo == null) {
			throw new KSPException(ErrorConstants.TM397_errorCode, "Hapis kaldırma referans numarası boş....");
		}
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select ret from RetentionEntry as ret where ret.retenRefNo=:cancelRetenRefno and ret.recordStatus=:recordStatus and ret.opStat=:opStat ");
			query.setParameter("cancelRetenRefno", canRetRefNo);
			query.setParameter("recordStatus", KSPConstants.ACTIVE);
			query.setParameter("opStat", KSPConstants.HPR_ENTER);
			List it = query.list();
			if (it.isEmpty()) {
				throw new KSPException(ErrorConstants.TM126_errorCode,
						"Hapis Kaldırma Referans No : " + canRetRefNo + " olan emrin sistemde kaydı bulunamadı");
			}

			return (RetentionEntry) it.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return null;
	}

	/**
	 * Paket içerisinde gönderilmiş olan, kayıt durumuna göre sistemde yer alan bütün hapis işlemlerini getiren metot.
	 * 
	 * @param spIn Hapis ile ilgili(kıymet bilgisi, hesap objid'si, referans numarası, gönderen üye gibi) bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return retentionOutSP İlgili hapis ve kıymete göre sistemde yer alan uygun hapis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getAllRetentions(SP spIn) throws KSPException {
		SP retentionSP = new SP();
		retentionSP.putAll(spIn);
		Session session = null;
		List list = null;
		String isinMicOid;
		String addDefCodeOid;
		String accIdOid;
		BigDecimal retenRefno;
		String where = RetentionConstants.BLANK;
		String mbrIdOid;
		String recordStatus;
		String opStat;
		SP retentionOutSP = new SP();
		try {
			session = HibernateUtil.getSession();
			isinMicOid = retentionSP.getAsString(RetentionConstants.LBL_ISIN_MIC_OID);
			accIdOid = retentionSP.getAsString(RetentionConstants.LBL_ACCOUNT_OID);
			addDefCodeOid = retentionSP.getAsString(RetentionConstants.LBL_ADD_DEF_CODE_OID);
			retenRefno = new BigDecimal(retentionSP.getAsString(RetentionConstants.LBL_RETREFNO));
			mbrIdOid = retentionSP.getAsString(RetentionConstants.LBL_SENDER_MEMBER);
			recordStatus = retentionSP.getAsString(RetentionConstants.LBL_RECORD_STATUS);
			opStat = retentionSP.getAsString(RetentionConstants.LBL_OPSTAT);
			where = "from RetentionEntry ret where ret.recordStatus=:recordStatus and ret.mbrIdOid=:memberIdOid ";
			if (spIn.existsKey(RetentionConstants.LBL_OPSTAT2)) {
				where = where + " and ( ret.opStat=:opStat2 or ret.opStat=:opStat ) ";
			}
			else {
				where = where + " and ret.opStat=:opStat ";
			}
			if (!retenRefno.toString().equals("0")) {
				where = where + " and ret.retenRefNo=:retenRefno ";
			}
			if (!isinMicOid.equals(RetentionConstants.BLANK)) {
				where = where + " and ret.isinMicOid=:isinMicOid ";
			}
			if (!accIdOid.equals(RetentionConstants.BLANK)) {
				where = where + " and ret.accIdOid=:accIdOid ";
			}
			if (!addDefCodeOid.equals(RetentionConstants.BLANK)) {
				where = where + " and ret.addDefCodeOid=:addDefCodeOid ";
			}
			Query<?> query = session.createQuery(where);
			query.setParameter("recordStatus", recordStatus);
			if (spIn.existsKey(RetentionConstants.LBL_OPSTAT2)) {
				query.setParameter("opStat2", retentionSP.getAsString(RetentionConstants.LBL_OPSTAT2));
				query.setParameter("opStat", opStat);
			}
			else {
				query.setParameter("opStat", opStat);
			}
			query.setParameter("memberIdOid", mbrIdOid);

			if (!retenRefno.toString().equals("0")) {
				query.setParameter("retenRefno", retenRefno);
			}
			if (!isinMicOid.equals(RetentionConstants.BLANK)) {
				query.setParameter("isinMicOid", isinMicOid);
			}
			if (!accIdOid.equals(RetentionConstants.BLANK)) {
				query.setParameter("accIdOid", accIdOid);
			}
			if (!addDefCodeOid.equals(RetentionConstants.BLANK)) {
				query.setParameter("addDefCodeOid", addDefCodeOid);
			}
			list = query.list();
			for (int j = 0; j < list.size(); j++) {
				RetentionEntry retention = (RetentionEntry) list.get(j);
				retentionOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_UYE_HESAP,
						(retention.getAccIdOid() != null ? retention.getAccIdOid().toString() : RetentionConstants.BLANK));
				retentionOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_RETREFNO,
						new BigDecimal((retention.getRetenRefNo() != null ? retention.getRetenRefNo().toString() : "0")));
				retentionOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_ISINMIC_OID,
						(retention.getIsinMicOid() != null ? retention.getIsinMicOid().toString() : RetentionConstants.BLANK));
				retentionOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_ADD_DEF,
						(retention.getAddDefCodeOid() != null ? retention.getAddDefCodeOid().toString() : RetentionConstants.BLANK));
				retentionOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_SUB_ACC_NO,
						(retention.getSubAccCodeOid() != null ? retention.getSubAccCodeOid().toString() : RetentionConstants.BLANK));
				retentionOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_RET_AMOUNT,
						new BigDecimal((retention.getAmount() != null ? retention.getAmount().toString() : RetentionConstants.BLANK)));
				retentionOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_CANCEL_RET_OID,
						(retention.getCancelReasonCodeOid() != null ? retention.getCancelReasonCodeOid().toString() : RetentionConstants.BLANK));
				retentionOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_DESC,
						(retention.getRetenComment() != null ? retention.getRetenComment().toString() : RetentionConstants.BLANK));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return retentionOutSP;
	}

	/**
	 * Gönderilen talimat koduna göre sistemde yer alan ilgili talimat bilgisini çeken metot.
	 * 
	 * @param instCode Talimat kodu bilgisi.
	 * @return findInstructionOutSP İlgili talimat koduna ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionCode(SP) Gönderilen talimat koduna göre sistemde yer alan ilgili talimat bilgisini çeken metot(servis ismi :
	 *      MKK_INST_FIND_INST_CODE)
	 */
	public static SP findInstCodeOidByCode(String instCode) throws KSPException {
		SP findInstructionSP = new SP();
		findInstructionSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		findInstructionSP.put(RetentionConstants.LBL_MKK_INST_CODE, instCode);
		SP findInstructionOutSP = ServiceExecuter.execute(findInstructionSP);
		if (findInstructionOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.TM260_errorCode, instCode + " tanımlı değil.");
		}

		return findInstructionOutSP;
	}

	/**
	 * Sistemde yer alan üye id'si verilmiş üyeye ait bilgileri döndüren metot.
	 * 
	 * @param investorMember Yatırımcı üye kodu.
	 * @return senderMemberOutSP Sistemde yer alan ilgili yatırımcının bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 */
	public static SP getMemberById(String investorMember) throws KSPException {
		SP senderMemberSP = new SP();
		senderMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		senderMemberSP.put(RetentionConstants.LBL_MEMBER_ID, investorMember);
		SP senderMemberOutSP = ServiceExecuter.execute(senderMemberSP);

		if (senderMemberOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.U001_errorCode, "Üye Kodu:" + investorMember + " tanımlı değil.");
		}
		return senderMemberOutSP;
	}

	/**
	 * İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan bilgilerini çeken metot.
	 * 
	 * @param isinMicOid Kıymet objidsi
	 * @return securityOutSP Sistemde kayıtlı olan kıymetin bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan bilgilerini çeken metot(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 */
	public static SP getSecurityByIsinMicByOid(String isinmicOid) throws KSPException {
		SP securitySP = new SP();
		securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		securitySP.put(RetentionConstants.LBL_ISIN_MIC_OID, isinmicOid);
		SP securityOutSP = ServiceExecuter.execute(securitySP);

		if (securityOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.H001_errorCode, "ISIN MIC tanımlı değil.");
		}

		return securityOutSP;
	}

	/**
	 * Hesap objid'si bilgisine göre sistemden ilgili hesaba ait bilgileri çeken metot.
	 * 
	 * @param accountOid Hesap objid'si.
	 * @return senderAccountOutSP Sistemde kayıtlı olan ilgili hesaba ait hesap bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) İlgili üyeye ait ilgili hesaptaki bakiyeleri çeken metot(servis ismi : ACCOUNT_GET_ACCOUNT)
	 */
	public static SP getAccountByOid(String accountOid) throws KSPException {
		SP senderAccountSP = new SP();
		senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		senderAccountSP.put(RetentionConstants.LBL_OID, accountOid);
		SP senderAccountOutSP = ServiceExecuter.execute(senderAccountSP);

		if (senderAccountOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.Y001_errorCode, "Hesap no tanımlı değil.");
		}

		return senderAccountOutSP;
	}

	/**
	 * Üye id'si ve hesap numarası bilgilerine göre sistemden ilgili hesaba ait bilgileri çeken metot.
	 * 
	 * @param mbrId Üye kodu bilgisi.
	 * @param accNo Hesap numarası bilgisi.
	 * @return senderAccountOutSP Sistemde yer alan ilgili üyeye ve hesap numarasına ait hesap bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) Üye id'si ve hesap numarası bilgilerine göre sistemden ilgili hesaba ait bilgileri çeken metot(servis ismi :
	 *      ACCOUNT_GET_ACCOUNT)
	 */
	public static SP getAccountById(String mbrId, String accNo) throws KSPException {
		SP senderAccountSP = new SP();
		senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		senderAccountSP.put(RetentionConstants.LBL_MEMBER_ID, mbrId);
		senderAccountSP.put(RetentionConstants.LBL_ACC_NO, accNo);
		SP senderAccountOutSP = ServiceExecuter.execute(senderAccountSP);

		if (senderAccountOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.U040_errorCode, mbrId + "ya da " + accNo + " tanımlı değil.");
		}

		return senderAccountOutSP;
	}

	/**
	 * Objid'si verilmiş ek tanım bilgilerini sistemden çeken metot.
	 * 
	 * @param secAddDefOid Ek tanım objid'si.
	 * @return secAddDefOutSP İlgili ek tanıma ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Objid'si verilmiş ek tanım bilgilerini sistemden çeken metot(servis ismi : SECURITIES_GET_ADDITIONAL_DEF)
	 */
	public static SP getSecAddDefByOid(String secAddDefOid) throws KSPException {
		SP secAddDefSP = new SP();
		secAddDefSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		secAddDefSP.put(RetentionConstants.LBL_ADD_DEF_OID, secAddDefOid);
		SP secAddDefOutSP = ServiceExecuter.execute(secAddDefSP);

		if (secAddDefOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.H014_errorCode, "Ek tanım tanımlı değil.");
		}

		return secAddDefOutSP;
	}

	/**
	 * Sistemden unique referans numarası bilgisini çeken metot.
	 * 
	 * @return retentionRefNum Sistemden çekilen {@link java.lang.String String} nesnesi tipindeki referans numarası bilgisi.
	 * @throws KSPException
	 */
	public static String getRetentionRefNum() throws KSPException {
		String string = null;
		try {
			String retentionRefNum = HibernateUtil.sequenceGenerator(RetentionConstants.VAL_SEQ_RETENTION_REFNO);

			string = retentionRefNum;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return string;
	}

	/**
	 * Alt hesap objid'si ile sistemde yer alan bu objid'ye karşılık gelen alt hesabın kodunu çeken metot.
	 * 
	 * @param subAccOid Alt hesap objid'si.
	 * @return subAccOutSP İlgili alt hesaba ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccountFromOid(SP) Alt hesap objid'si ile sistemde yer alan bu objid'ye karşılık gelen alt hesabın kodunu çeken metot(servis
	 *      ismi : GET_SUBACCOUNT_FROM_OID)
	 */
	public static SP getSubAccountFromOid(String subAccOid) throws KSPException {
		SP subAccSP = new SP();
		subAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
		subAccSP.put(RetentionConstants.LBL_SUB_ACC_OID, subAccOid);
		SP subAccOutSP = ServiceExecuter.execute(subAccSP);

		if (subAccOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.Y007_errorCode, "Alt hesap tanımlı değil.");
		}

		return subAccOutSP;
	}

	/**
	 * Hesap numarası ve üye kodu bilgisi ile sistemde yer alan yatırımcıları çeken metot.
	 * 
	 * @param investorAccNo Hesap numarası bilgisi.
	 * @param memId Üye kodu bilgisi.
	 * @return getSubAccOutSP İlgili hesaba ait yatırımcı bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.account.internal.InvestorUtil#getInvestorsByMbrAccNo(SP) İlgili hesaba ait yat?r?mc?lar? çeken metot(servis ismi : ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO).
	 */
	public static SP getInvestorFromMemAccOid(String investorAccNo, String memId) throws KSPException {
		SP getSubAccSP = new SP();
		getSubAccSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
		getSubAccSP.put(RetentionConstants.LBL_ACC_NO, investorAccNo);
		getSubAccSP.put(RetentionConstants.LBL_MEMBER_ID, memId);
		SP getSubAccOutSP = ServiceExecuter.execute(getSubAccSP);

		if (getSubAccOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.Y180_errorCode, "Hesap numarası eşleşmemiş ya da tanımlı değil.");
		}

		return getSubAccOutSP;
	}

	/**
	 * İlgili kıymetin sistemde tanımlı olan bilgilerini çeken metot.
	 * 
	 * @param spIn Kıymet bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return senderAccountOutSP Sistemde kayıtlı olan kıymetin bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) İlgili kıymetin sistemde tanımlı olan bilgilerini çeken metot(servis ismi : SECURITIES_GET_DEFINED_ISIN_MIC)
	 */
	public static SP getDefinedIsinMic(SP spIn) throws KSPException {
		SP senderAccountSP = new SP();
		senderAccountSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		senderAccountSP.putAll(spIn);
		SP senderAccountOutSP;

		senderAccountOutSP = ServiceExecuter.execute(senderAccountSP);
		return senderAccountOutSP;
	}

	/**
	 * Gönderilen ek tanım ile o ek tanıma ait bütün bilgileri sistemden çeken metot.
	 * 
	 * @param spIn Ek tanım kodu ile ilgili çeşitli bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return senderAccountOutSP İlgili ek tanıma ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Gönderilen ek tanım ile o ek tanıma ait bütün bilgileri sistemden çeken metot(servis ismi :
	 *      SECURITIES_GET_ADDITIONAL_DEF)
	 */
	public static SP getDefinedAddDef(SP spIn) throws KSPException {
		SP senderAccountSP = new SP();
		senderAccountSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		senderAccountSP.putAll(spIn);
		SP senderAccountOutSP;

		senderAccountOutSP = ServiceExecuter.execute(senderAccountSP);
		return senderAccountOutSP;
	}

	/**
	 * Alt hesap numarasına göre objid'sini çeken metot.
	 * 
	 * @param subAccCode Alt hesap kodu bilgisi.
	 * @return getSubAccOutSP İlgili alt hesaba ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccountFromCode(SP) Alt hesap numarasına göre objid'sini çeken metot(servis ismi : GET_SUBACCOUNT_FROM_CODE)
	 */
	public static SP getSubAccountFromCode(String subAccCode) throws KSPException {
		SP getSubAccSP = new SP();
		getSubAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		getSubAccSP.put(RetentionConstants.LBL_SUB_ACC_CODE_LC, subAccCode);
		SP getSubAccOutSP = ServiceExecuter.execute(getSubAccSP);

		if (getSubAccOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.Y007_errorCode, "Alt Hesap tanımlı değildir", new String[] { subAccCode });
		}

		return getSubAccOutSP;
	}

	/**
	 * Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken metot.
	 * 
	 * @param isin ISIN bilgisi.
	 * @param mic MIC bilgisi.
	 * @param userType Kullanıcı tipi bilgisi.
	 * @param msgType Mesaj tipi bilgisi.
	 * @param msgFunc Mesaj fonksiyon bilgisi.
	 * @return isinOutSP İlgili ISIN'in uygunluğunu ve sistemde kaydının olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateIsinMic(SP) Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken
	 *      metot(servis ismi : SECURITIES_VALIDATE_ISIN_MIC)
	 */
	public static SP validateIsinMic(String isin, String mic, String userType, String msgType, String msgFunc) throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		isinSP.put(RetentionConstants.LBL_ISIN, isin);
		isinSP.put(RetentionConstants.LBL_MIC, mic);
		isinSP.put(RetentionConstants.LBL_USER_TYPE, userType);
		isinSP.put(RetentionConstants.LBL_MSG_TYPE, msgType);
		isinSP.put(RetentionConstants.LBL_MSG_FUNCTION, msgFunc);
		SP isinOutSP = ServiceExecuter.execute(isinSP);

		return isinOutSP;
	}

	/**
	 * Hesap ile ilgili çeşitli bilgilere göre sistemden ilgili hesaba ait bilgileri çeken metot.
	 * 
	 * @param spIn Hesapla ilgili çeşitli bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return senderAccountOutSP Sistemde kayıtlı olan ilgili hesaba ait hesap bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) İlgili üyeye ait ilgili hesaptaki bakiyeleri çeken metot(servis ismi : ACCOUNT_GET_ACCOUNT)
	 */
	public static SP getAccount(SP spIn) throws KSPException {
		SP senderAccountSP = new SP();
		senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		senderAccountSP.putAll(spIn);

		return ServiceExecuter.execute(senderAccountSP);
	}

	/**
	 * Sistemde yer alan çeşitli bilgileri verilmiş üyeye ait bilgileri döndüren metot.
	 * 
	 * @param spIn Yatırımcı üye bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return senderAccountOutSP Sistemde yer alan ilgili yatırımcının bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan çeşitli bilgileri verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 */
	public static SP getMember(SP spIn) throws KSPException {
		SP senderAccountSP = new SP();
		senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		senderAccountSP.putAll(spIn);

		return ServiceExecuter.execute(senderAccountSP);
	}

	/**
	 * Gönderilen hesapla ilgili çeşitli bilgilere göre o hesabın bütün bakiyelerine ait bilgileri çeken metot.
	 * 
	 * @param spIn Hesapla ilgili çeşitli bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return senderAccountOutSP İlgili hesaba ait bütün bakiye bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.instruction.internal.BalanceUtil#getAccountBalances(SP) Gönderilen çeşitli hesap bilgilerine göre o hesaba ait bütün bakiye bilgileri çeken metot(servis ismi :
	 *      INSTRUCTION_GET_ACCOUNT_BALANCES)
	 */
	public static SP getAccountBalances(SP spIn) throws KSPException {
		SP senderAccountSP = new SP();
		senderAccountSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		senderAccountSP.putAll(spIn);
		senderAccountSP.put("GET_ALL_BALANCES", "");

		return ServiceExecuter.execute(senderAccountSP);
	}

	/**
	 * Gönderilen hesapla ilgili çeşitli bilgilere göre o hesabın geçerliliğini kontrol edip ilgili hesaba ait bilgileri çeken metot.
	 * 
	 * @param spIn Hesaba ait çeşitli bilgileri(üye kodu, hesap numarası, kullanıcı tipi, mesaj tipi, mesaj fonksiyonu gibi) içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return senderAccountOutSP İlgili hesabın uygunluğunu ve sistemde kaydının olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#validateAccount(SP) Gönderilen çeşitli hesap bilgilerine göre o hesabın geçerliliğini kontrol edip ilgili hesaba ait bilgileri çeken
	 *      metot(servis ismi : ACCOUNT_VALIDATE_ACCOUNT)
	 */
	public static SP validateAccount(SP spIn) throws KSPException {
		SP senderAccountSP = new SP();
		senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
		senderAccountSP.putAll(spIn);
		SP senderAccountOutSP = ServiceExecuter.execute(senderAccountSP);

		// Yatırımcının Hesap Numarasının Hesap Yasaklılı Durumu İflas
		// olmamalıdır
		SP accountSP = new SP();
		accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		accountSP.put("OID", senderAccountOutSP.getAsString("ACC_OID"));
		accountSP = ServiceExecuter.execute(accountSP);

		if (!accountSP.isEmpty()) {
			// Oppoze için üyenin türüne bakılmalı. MKK ise geçmeli.
			if (accountSP.getAsString("ACC_BANN_STAT").equals(KSPConstants.IFLAS)) {
				if (!spIn.existsKey("USER_TYPE")) {
					// boolean flag=true;
					senderAccountOutSP.put("error", true);
					throw new KSPException(ErrorConstants.Y152_errorCode, "Yatırımcı Hesaplarına İflas Nedeniyle Hapis Uygulanamamaktadır");
				}
				else {
					if (!spIn.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI)) {
						senderAccountOutSP.put("error", true);
						throw new KSPException(ErrorConstants.Y152_errorCode, "Yatırımcı Hesaplarına İflas Nedeniyle Hapis Uygulanamamaktadır");
					}
				}
			}
		}
		else
			throw new KSPException(ErrorConstants.SYS0_errorCode);

		return senderAccountOutSP;
	}

	/**
	 * Gönderilen ek tanım bilgilerine göre o ek tanımın geçerliliğini kontrol edip ilgili ek tanıma ait bilgileri çeken metot.
	 * 
	 * @param addDefCode Kontrol edilecek olan ek tanım bilgisi.
	 * @param userType Kullanıcı tipi bilgisi.
	 * @param msgType Mesaj tipi bilgisi.
	 * @param msgFunc Mesaj fonksiyonu bilgisi.
	 * @return senderAccountOutSP İlgili ek tanımın uygunluğunu ve sistemde kaydının olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateAddDefCode(SP) Gönderilen ek tanım bilgilerine göre o ek tanımın geçerliliğini kontrol edip ilgili ek tanıma ait bilgileri
	 *      çeken metot(servis ismi : SECURITIES_VALIDATE_SEC_ADDEF)
	 */
	public static SP validateAddDef(String addDefCode, String userType, String msgType, String msgFunc, String sender, String mbrOid)
			throws KSPException {
		SP senderAccountSP = new SP();
		senderAccountSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
		senderAccountSP.put(RetentionConstants.LBL_ADD_DEF_CODE, addDefCode);
		senderAccountSP.put(RetentionConstants.LBL_USER_TYPE, userType);
		senderAccountSP.put(RetentionConstants.LBL_MSG_TYPE, msgType);
		senderAccountSP.put(RetentionConstants.LBL_MSG_FUNCTION, msgFunc);
		senderAccountSP.put("SENDER_RECEIVER", sender);
		senderAccountSP.put("MBR_OID", mbrOid);

		return ServiceExecuter.execute(senderAccountSP);
	}

	public static SP validateAddDefByOid(String addDefOid, String userType, String msgType, String msgFunc, String sender, String mbrOid)
			throws KSPException {
		SP senderAccountSP = new SP();
		senderAccountSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
		senderAccountSP.put(RetentionConstants.LBL_ADD_DEF_OID, addDefOid);
		senderAccountSP.put(RetentionConstants.LBL_USER_TYPE, userType);
		senderAccountSP.put(RetentionConstants.LBL_MSG_TYPE, msgType);
		senderAccountSP.put(RetentionConstants.LBL_MSG_FUNCTION, msgFunc);
		senderAccountSP.put("SENDER_RECEIVER", sender);
		senderAccountSP.put("MBR_OID", mbrOid);

		return ServiceExecuter.execute(senderAccountSP);
	}

	/**
	 * Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken metot.
	 * 
	 * @param isin ISIN bilgisi.
	 * @param mic MIC bilgisi.
	 * @param userType Kullanıcı tipi bilgisi.
	 * @param msgType Mesaj tipi bilgisi.
	 * @param msgFunc Mesaj fonksiyon bilgisi.
	 * @return senderAccountOutSP İlgili ISIN'in uygunluğunu ve sistemde kaydının olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateIsinMic(SP) Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken
	 *      metot(servis ismi : SECURITIES_VALIDATE_ISIN_MIC)
	 */
	public static SP validateIsin(String isin, String mic, String userType, String msgType, String msgFunc) throws KSPException {
		SP senderAccountSP = new SP();
		senderAccountSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		senderAccountSP.put(RetentionConstants.LBL_ISIN, isin);
		senderAccountSP.put(RetentionConstants.LBL_MIC, mic);
		senderAccountSP.put(RetentionConstants.LBL_USER_TYPE, userType);
		senderAccountSP.put(RetentionConstants.LBL_MSG_TYPE, msgType);
		senderAccountSP.put(RetentionConstants.LBL_MSG_FUNCTION, msgFunc);

		return ServiceExecuter.execute(senderAccountSP);
	}

	/**
	 * Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde yetkisinin olup olmadığı bilgisini kontrol eden metot.
	 * 
	 * @param userCode Kullanıcı kodu bilgisi.
	 * @param mbrId Üye kodu bilgisi.
	 * @param msgType Mesaj tipi bilgisi.
	 * @param msgPurpose Mesaj işlevi bilgisi.
	 * @return ServiceExecuter.execute(spIn) İlgili bilgilere göre o menüyü ya da fonksiyonu kullanan kişinin hakkının bulunup bulunmadığının bilgisini içeren
	 *         {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 */
	public static void call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(String userCode, String mbrId, String msgType, String msgPurpose) throws KSPException {
		SP hasPrivilegeSP = new SP();

		hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		hasPrivilegeSP.put("USER_CODE", userCode);
		hasPrivilegeSP.put("MBR_ID", mbrId);
		hasPrivilegeSP.put("MSG_TYPE", msgType);
		hasPrivilegeSP.put("MSG_PURPOSE", msgPurpose);

		SP spout = ServiceExecuter.execute(hasPrivilegeSP);

		if (!spout.existsKey("AUTH_ID_OID")) {
			throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
		}

	}

	public static void call_NOTIFICATION(SP spin, String orderIndex,
			String errorCode, String errorDescription) throws KSPException {

		SP spNotification = new SP();

		spNotification
				.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		ServiceExecuter.execute(spNotification);

	}

	public static void call_NOTIFICATIONInNewTx(SP spin, String orderIndex,
			String errorCode, String errorDescription) throws KSPException {

		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		ServiceExecuter.executeInNewTx(spNotification);

	}

	public static SP getIsinMic(String isin, String mic) throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);

		if (!isin.equals(""))
			isinSP.put(RetentionConstants.LBL_ISIN, isin);

		if (!mic.equals(""))
			isinSP.put(RetentionConstants.LBL_MIC, mic);

		return ServiceExecuter.execute(isinSP);
	}

	public static SP getAllAccountBalances(SP spIn) throws KSPException {
		SP accounts = new SP();
		SP temp = new SP();
		temp.putAll(spIn);

		SP tempAccount = getAccountBalances(temp);

		int listSize = tempAccount.getSize("BALANCE");
		for (int j = 0; j < listSize; j++) {
			accounts.put("BALANCE", j, "OID", tempAccount.getAsString(RetentionConstants.LBL_BALANCE, j, "OID"));
			accounts.put("BALANCE", j, "ADD_DEF_CODE_OID", tempAccount.getAsString(RetentionConstants.LBL_BALANCE, j, "ADD_DEF_CODE_OID"));
			accounts.put("BALANCE", j, "ACCOUNT_OID", tempAccount.getAsString(RetentionConstants.LBL_BALANCE, j, "ACCOUNT_OID"));
			accounts.put("BALANCE", j, "SUBACCOUNT_OID", tempAccount.getAsString(RetentionConstants.LBL_BALANCE, j, "SUBACCOUNT_OID"));
			accounts.put("BALANCE", j, "ISIN_MIC_OID", tempAccount.getAsString(RetentionConstants.LBL_BALANCE, j, "ISIN_MIC_OID"));
			accounts.put("BALANCE", j, "BALANCE", tempAccount.getAsString(RetentionConstants.LBL_BALANCE, j, "BALANCE"));
		}

		return accounts;
	}

	public static SP getMemberByOid(String investorMember) throws KSPException {
		SP memberSP = new SP();
		memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		memberSP.put("OID", investorMember);
		SP memberOutSP = ServiceExecuter.execute(memberSP);

		return memberOutSP;
	}

	/**
	 * @param errCode
	 * @param orderIndex
	 * @param msgOid
	 * @param purpose
	 * @param sendRef
	 * @param sendMember
	 * @param spin SP, gonderilirse SP ile notification yapar.
	 * @param bNewTx true : executeInNewTx <br>
	 *            false : execute
	 * @throws KSPException
	 */
	public static void makeNotification(String errCode, String orderIndex, String msgOid, String purpose, String sendRef, String sendMember, SP spin,
			boolean bNewTx) throws KSPException {
		if (spin == null)
			spin = new SP();
		if (orderIndex == null || orderIndex.equals("") || orderIndex.equals("0") || Long.parseLong(orderIndex) <= 0)
			orderIndex = "1";
		spin.put("ERROR_CODE", errCode);
		spin.put("TYPE", KSPConstants.HAPIS);
		spin.put("PURPOSE", purpose);
		spin.put("MESSAGE_OID", msgOid);
		spin.put("SENDER_MEMBER", sendMember);
		spin.put("SENDER_REFERENCE", sendRef);
		spin.put("ORDER_INDEX", orderIndex);
		spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		try {
			if (bNewTx)
				ServiceExecuter.executeInNewTx(spin);
			else
				ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			throw new KSPException(e);
		}
	}

	public static PaymentBanEntry getPaymentBanInformation(BigDecimal retRefNo) throws KSPException {
		if (retRefNo == null) {
			throw new KSPException(ErrorConstants.TM397_errorCode, "Hapis referans numarası boş....");
		}
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select pbe from PaymentBanEntry as pbe where pbe.paymentBansRefNo=:retenRefno and pbe.recordStatus=:recordStatus and ( pbe.opStat=:opStat or pbe.opStat=:opStat1 or pbe.opStat=:opStat2 ) ");
			query.setParameter("retenRefno", retRefNo);
			query.setParameter("recordStatus", KSPConstants.ACTIVE);
			query.setParameter("opStat", KSPConstants.HP_ENTER);
			query.setParameter("opStat1", KSPConstants.HP_ACCEPT);
			query.setParameter("opStat2", KSPConstants.HPR_CANCEL);
			List it = query.list();
			if (it.isEmpty()) {
				throw new KSPException(ErrorConstants.TM418_errorCode, "Opoze Referans No : " + retRefNo + " olan emrin sistemde kaydı bulunamadı");
			}

			return (PaymentBanEntry) it.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return null;
	}

	public static SP getAllPaymentBans(SP spIn) throws KSPException {
		SP payBanSP = new SP();
		payBanSP.putAll(spIn);
		Session session = null;
		List list = null;
		String isinMicOid;
		String addDefCodeOid;
		String accIdOid;
		String where = RetentionConstants.BLANK;
		String mbrIdOid;
		String recordStatus;
		String opStat;
		SP payBanOutSP = new SP();
		try {
			session = HibernateUtil.getSession();
			isinMicOid = payBanSP.getAsString(RetentionConstants.LBL_ISIN_MIC_OID);
			accIdOid = payBanSP.getAsString(RetentionConstants.LBL_ACCOUNT_OID);
			addDefCodeOid = payBanSP.getAsString(RetentionConstants.LBL_ADD_DEF_CODE_OID);
			mbrIdOid = payBanSP.getAsString(RetentionConstants.LBL_SENDER_MEMBER);
			recordStatus = payBanSP.getAsString(RetentionConstants.LBL_RECORD_STATUS);
			opStat = payBanSP.getAsString(RetentionConstants.LBL_OPSTAT);

			where = "from PaymentBanEntry pbe where pbe.recordStatus=:recordStatus ";
			if (!mbrIdOid.equals(RetentionConstants.BLANK)) {
				where = where + " and pbe.mbrIdOid=:memberIdOid  ";
			}
			if (spIn.existsKey(RetentionConstants.LBL_OPSTAT2)) {
				where = where + " and ( pbe.opStat=:opStat2 or pbe.opStat=:opStat ) ";
			}
			else {
				where = where + " and pbe.opStat=:opStat ";
			}
			if (!isinMicOid.equals(RetentionConstants.BLANK)) {
				where = where + " and pbe.isinMicOid=:isinMicOid ";
			}
			if (!accIdOid.equals(RetentionConstants.BLANK)) {
				where = where + " and pbe.accountIdOid=:accIdOid ";
			}
			if (!addDefCodeOid.equals(RetentionConstants.BLANK)) {
				where = where + " and pbe.addDefCodeOid=:addDefCodeOid ";
			}

			Query<?> query = session.createQuery(where);
			query.setParameter("recordStatus", recordStatus);
			if (spIn.existsKey(RetentionConstants.LBL_OPSTAT2)) {
				query.setParameter("opStat2", payBanSP.getAsString(RetentionConstants.LBL_OPSTAT2));
				query.setParameter("opStat", opStat);
			}
			else {
				query.setParameter("opStat", opStat);
			}
			if (!mbrIdOid.equals(RetentionConstants.BLANK)) {
				query.setParameter("memberIdOid", mbrIdOid);
			}
			if (!isinMicOid.equals(RetentionConstants.BLANK)) {
				query.setParameter("isinMicOid", isinMicOid);
			}
			if (!accIdOid.equals(RetentionConstants.BLANK)) {
				query.setParameter("accIdOid", accIdOid);
			}
			if (!addDefCodeOid.equals(RetentionConstants.BLANK)) {
				query.setParameter("addDefCodeOid", addDefCodeOid);
			}

			list = query.list();
			for (int j = 0; j < list.size(); j++) {
				PaymentBanEntry payBanEnt = (PaymentBanEntry) list.get(j);
				payBanOutSP.put(RetentionConstants.LBL_OTABLE, j, "MBR_ID",
						(payBanEnt.getMbrIdOid() != null ? payBanEnt.getMbrIdOid().toString() : RetentionConstants.BLANK));

				payBanOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_UYE_HESAP,
						(payBanEnt.getAccountIdOid() != null ? payBanEnt.getAccountIdOid().toString() : RetentionConstants.BLANK));
				if (spIn.existsKey(RetentionConstants.LBL_RETTYPE)) {
					payBanOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_CANRETREFNO,
							new BigDecimal((payBanEnt.getPaymentBansRefNo() != null ? payBanEnt.getPaymentBansRefNo().toString() : "0")));
				}
				else {
					payBanOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_RETREFNO,
							new BigDecimal((payBanEnt.getPaymentBansRefNo() != null ? payBanEnt.getPaymentBansRefNo().toString() : "0")));
				}
				payBanOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_ISINMIC_OID,
						(payBanEnt.getIsinMicOid() != null ? payBanEnt.getIsinMicOid().toString() : RetentionConstants.BLANK));
				payBanOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_ADD_DEF,
						(payBanEnt.getAddDefCodeOid() != null ? payBanEnt.getAddDefCodeOid().toString() : RetentionConstants.BLANK));
				payBanOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_SUB_ACC_NO,
						(payBanEnt.getSubAccountCodeOid() != null ? payBanEnt.getSubAccountCodeOid().toString() : RetentionConstants.BLANK));
				payBanOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_RET_AMOUNT,
						new BigDecimal((payBanEnt.getAmount() != null ? payBanEnt.getAmount().toString() : RetentionConstants.BLANK)));
				payBanOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_DESC,
						(payBanEnt.getPaymentBansComment() != null ? payBanEnt.getPaymentBansComment().toString() : RetentionConstants.BLANK));

				payBanOutSP.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_RET_RMV_AMOUNT,
						new BigDecimal((payBanEnt.getAmount() != null ? payBanEnt.getAmount().toString() : "0")));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return payBanOutSP;
	}

	public static PaymentBanEntry getCancelPaymentBanInformation(BigDecimal canRetRefNo) throws KSPException {

		if (canRetRefNo == null) {
			throw new KSPException(ErrorConstants.TM397_errorCode, "Hapis kaldırma referans numarası boş....");
		}
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery(
					"select pbe from PaymentBanEntry as pbe where pbe.paymentBansRefNo=:cancelRetenRefno and pbe.recordStatus=:recordStatus and pbe.opStat=:opStat ");

			query.setParameter("cancelRetenRefno", canRetRefNo);
			query.setParameter("recordStatus", KSPConstants.ACTIVE);
			query.setParameter("opStat", KSPConstants.HPR_ENTER);
			List it = query.list();
			if (it.isEmpty()) {
				throw new KSPException(ErrorConstants.TM418_errorCode,
						"Hapis Kaldırma Referans No : " + canRetRefNo + " olan emrin sistemde kaydı bulunamadı");
			}

			return (PaymentBanEntry) it.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return null;
	}

	public static String getPaymentBanRefNum() throws KSPException {
		String string = null;
		try {
			String paymentBanRefNum = HibernateUtil.sequenceGenerator("SEQ_PAYMENT_BANS_REFNO");

			string = paymentBanRefNum;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return string;
	}
}
