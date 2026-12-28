package tr.com.mkk.ksp.member;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_CLASS_CODE_OID;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.MemberTransferParam;

/**
 * YTL Havuz Hesabi parametresini gunceller. 
 * MEMBERS tablosunda TRANSFER field i guncellenir
 * 
 */
@Component(name = MksComponent.Member)
public class TU74 implements KSPConstants, ErrorConstants {

	/**
	 * YTL Havuz Hesabina Aktarim Parametresi bakimi parametre 
	 * input : MBR_ID
	 * 
	 * TRANSFER ilgili uyenin TRANSFER alanini girilen degere gore gunceller.
	 * 
	 * @param spin girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CREATE_TRANSFER_YTL)
	public SP processOrderCreateTransferYTL(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String msgOID       = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			String sendRef      = spin.getAsString(PARAM_KEY_SENDER_REFERENCE);
			String sendMember   = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			String purpose      = spin.getAsString(PARAM_KEY_PURPOSE);
			String mbrId        = spin.getAsString(PARAM_KEY_MBR_ID);
			String secClassCode = spin.getAsString(PARAM_KEY_SEC_CLASS_CODE);
			int addDefCodeParam = spin.get(PARAM_KEY_ADD_DEF_CODE_PARAM).toInteger().intValue();

			SP mbrSp = new SP();
			mbrSp.put(PARAM_KEY_MEMBER_ID, mbrId);
			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			SP mbrOutSp = ServiceExecuter.execute(mbrSp);
			
			String mbrIdOid = mbrOutSp.getAsString(PARAM_KEY_MBR_OID);
			String mbrClassCode = mbrOutSp.getAsString(PARAM_KEY_MBR_CLASS_CODE);
			if (mbrClassCode.equals(KSPConstants.mbrClass_Ihrac))
				throw new KSPException(ErrorConstants.U093_errorCode, "Girilen üyenin türü ihraççı olmamalıdır.");

			String secClassCodeOid = "";
			if (!"H".equals(secClassCode)) {
				SP secClassSp = new SP();
				secClassSp.put(PARAM_KEY_SEC_CLASS_CODE, secClassCode);
				secClassSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				secClassCodeOid = ServiceExecuter.execute(secClassSp).getAsString(PARAM_KEY_SEC_CLASS_OID);

				if (isMemberTransferParamExists(mbrIdOid, secClassCodeOid))
					throw new KSPException(ErrorConstants.U088_errorCode, "İlgili kıymet sınıfı için tabloda aktif kayıt olmamalıdır");

				if (isMemberTransferParamExists(mbrIdOid, null))
					throw new KSPException(ErrorConstants.U087_errorCode, "Tabloda tüm kıymet sınıfları için aktarım evet seçeneği zaten mevcuttur");

			}
			else {
				if (isMemberTransferParamExists(mbrIdOid, null))
					throw new KSPException(ErrorConstants.U087_errorCode, "Tabloda tüm kıymet sınıfları için aktarım evet seçeneği zaten mevcuttur");

				// Delete all related MemberTransferParams
				MemberUtil.deleteMemberObject(MemberTransferParam.class, mbrIdOid, QUERY_PARAM_MBR_ID_OID);
			}

			MemberTransferParam mbrTransParam = new MemberTransferParam(mbrIdOid, secClassCodeOid, addDefCodeParam);
			session.save(mbrTransParam);
			session.flush();

			MemberUtil.makeNotification(_0000_errorCode, "0", msgOID, purpose, sendRef, sendMember, null, false, "");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	/**
	 * YTL Havuz Hesabina Aktarim Parametresi bakimi parametre . 
	 * input : MBR_ID
	 * 
	 * TRANSFER ilgili uyenin TRANSFER alanini girilen degere gore gunceller.
	 * 
	 * @param spin girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_DELETE_TRANSFER_YTL)
	public SP processOrderDeleteTransferYTL(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String msgOID     = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			String sendRef    = spin.getAsString(PARAM_KEY_SENDER_REFERENCE);
			String sendMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			String purpose    = spin.getAsString(PARAM_KEY_PURPOSE);
			String objid      = spin.getAsString(PARAM_KEY_OBJID);

			MemberTransferParam mbrTransParam = session.get(MemberTransferParam.class, objid);
			mbrTransParam.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(mbrTransParam);
			session.flush();

			MemberUtil.makeNotification(_0000_errorCode, "0", msgOID, purpose, sendRef, sendMember, null, false, "");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	/**
	 * MemberTransferParam ile ilgili yapılan sorgular tek method da toplanmıştır
	 * 
	 * @param mbrIdOid
	 * @param secClassCodeOid
	 * @return
	 * @throws KSPException
	 */
	private static boolean isMemberTransferParamExists(String mbrIdOid, String secClassCodeOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mtp from MemberTransferParam mtp where mtp.mbrIdOid=:mbrIdOid ");
			if(secClassCodeOid != null)
				queryBuilder.append("and mtp.secClassCodeOid = :secClassCodeOid ");
			else
				queryBuilder.append("and mtp.secClassCodeOid is null ");
			
			Query<?> queryMtp = session.createQuery(queryBuilder.toString());
			queryMtp.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			if(secClassCodeOid != null)
				queryMtp.setParameter(QUERY_PARAM_SEC_CLASS_CODE_OID, secClassCodeOid);
			
			return !queryMtp.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}
}