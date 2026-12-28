
package tr.com.mkk.ksp.member;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TYPE;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.MbrEmgContact;
import tr.com.mkk.ksp.member.orm.MbrEmgContactEntry;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author scelik
 */
@Component(name = MksComponent.Member)
public class TU84 {

	/**
	 * <b>Servis adi: </b>ACCOUNT_NEW_MBR_EMG_CONTACTS_TU84 <br>
	 * <b>Amac: </b>Üyelere ait acil durum irtibat bilgileri giriş kaydı oluşturur. <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=25433150 <br>
	 * <b>Input:</b>mbr_id, first_name, last_name, title, country, address1, address2, address3, city, county, tel, fax, email, web, postal_code <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_NEW_MBR_EMG_CONTACTS_TU84)
	public SP createNewMbrEmgContact(SP spIn) throws KSPException {
		return processNewMbrEmgContact(spIn, MemberConstants.OP_TYPE_ENTRY);
				
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_UPDATE_MBR_EMG_CONTACTS_TU84 <br>
	 * <b>Amac: </b>Üyelere ait acil durum irtibat bilgileri güncelleme giriş kaydı oluşturur. <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=25433150 <br>
	 * <b>Input:</b>mbr_id, first_name, last_name, title, country, address1, address2, address3, city, county, tel, fax, email, web, postal_code <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_MBR_EMG_CONTACTS_TU84)
	public SP updateMbrEmgContact(SP spIn) throws KSPException {
		return processNewMbrEmgContact(spIn, MemberConstants.OP_TYPE_UPDATE);
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_DELETE_MBR_EMG_CONTACTS_TU84 <br>
	 * <b>Amac: </b>Üyelere ait acil durum irtibat bilgileri silme giriş kaydı oluşturur. <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=25433150 <br>
	 * <b>Input:</b>mbr_id, first_name, last_name, title, country, address1, address2, address3, city, county, tel, fax, email, web, postal_code <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_DELETE_MBR_EMG_CONTACTS_TU84)
	public SP deleteMbrEmgContact(SP spIn) throws KSPException {
		return processNewMbrEmgContact(spIn, MemberConstants.OP_TYPE_C);
	}
	
	public SP processNewMbrEmgContact(SP spIn, String opType) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String mbrId    = spIn.getAsString("MBR_ID");
			String typeFlag = spIn.getAsString("TYPE_FLAG");
			Member member   = MemberUtil.getMember(mbrId);
			String mbrIdOid = member.getObjid();

			if (typeFlag.equals(MemberConstants.TYPE_FLAG_A))
				validateMbrEmgContactEntries(mbrIdOid, opType, false);

			/**
			 * MBR_EMG_CONTACT_ENTRIES tablosuna kayıt atılır.
			 */
			MbrEmgContactEntry mbrEmgContactEntries = new MbrEmgContactEntry();
			mbrEmgContactEntries.setMbrIdOid(mbrIdOid);
			mbrEmgContactEntries.setFirstName(spIn.getAsString("FIRST_NAME"));
			mbrEmgContactEntries.setLastName(spIn.getAsString("LAST_NAME"));
			mbrEmgContactEntries.setTitle(spIn.getAsString("TITLE"));
			mbrEmgContactEntries.setCountryCode(spIn.getAsString("COUNTRY"));
			mbrEmgContactEntries.setAddress1(spIn.getAsString("ADDRESS1"));
			mbrEmgContactEntries.setAddress2(spIn.getAsString("ADDRESS2"));
			mbrEmgContactEntries.setAddress3(spIn.getAsString("ADDRESS3"));
			mbrEmgContactEntries.setCityIdOId(spIn.getAsString("CITY"));
			mbrEmgContactEntries.setCountyCodeOid(spIn.getAsString("COUNTY"));
			mbrEmgContactEntries.setTel(spIn.getAsString("TEL"));
			mbrEmgContactEntries.setFax(spIn.getAsString("FAX"));
			mbrEmgContactEntries.setEmail(spIn.getAsString("EMAIL"));
			mbrEmgContactEntries.setWebSite(spIn.getAsString("WEB_SITE"));
			mbrEmgContactEntries.setPostalCode(spIn.getAsString("POSTAL_CODE"));
			mbrEmgContactEntries.setEntMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			mbrEmgContactEntries.setOpType(opType);
			mbrEmgContactEntries.setOpStat(MemberConstants.OP_STAT_ENTRY);
			mbrEmgContactEntries.setEntryDate(new MKKDateTime().getDateTime());
			mbrEmgContactEntries.setTypeFlag(MemberConstants.TYPE_FLAG_A);
			
			if(!MemberConstants.OP_TYPE_ENTRY.equals(opType))
				mbrEmgContactEntries.setMbrEmgContactOid(spIn.getAsString("MBR_EMG_CONTACT_OID"));

			session.save(mbrEmgContactEntries);
			session.flush();

			/**
			 * Bildirim kaydı atılır.
			 */
			MemberUtil.makeNotification(ErrorConstants._0000_errorCode, "0", spIn.getAsString("MESSAGE_OID"), spIn.getAsString("PURPOSE"),
					spIn.getAsString("SENDER_REFERENCE"), spIn.getAsString("SENDER_MEMBER"), null, false, "");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	public static void validateMbrEmgContactEntries(String mbrIdOid, String opType, boolean isApprove) throws KSPException {
		boolean hasMbrEmgContactEntries = hasMbrEmgContactEntries(mbrIdOid, opType);
		if ((isApprove && !hasMbrEmgContactEntries) || (!isApprove && hasMbrEmgContactEntries))
			throw new KSPException(ErrorConstants.TU001_errorCode, "Üyenin Acil Durum İrtibat Bilgisine ait Giriş durumunda kayıt olmamalıdır.");

		if (opType.equals(MemberConstants.OP_TYPE_ENTRY) && getMbrEmgContactCount(mbrIdOid) >= 4)
			throw new KSPException(ErrorConstants.TU002_errorCode, "Üyeye ait dörtten fazla Acil Durum İrtibat Bilgisi girilemez.");
	}
	
	private static boolean hasMbrEmgContactEntries(String mbrIdOid, String opType) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mbrEmg from MbrEmgContactEntry mbrEmg ");
			queryBuilder.append(" where mbrEmg.mbrIdOid = :mbrIdOid ");
			queryBuilder.append("   and mbrEmg.opStat   = :opStat ");
			queryBuilder.append("   and mbrEmg.opType   = :opType ");
			queryBuilder.append("   and mbrEmg.typeFlag = :type   ");
	        
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			query.setParameter(QUERY_PARAM_OP_STAT   , MemberConstants.OP_STAT_ENTRY);
			query.setParameter(QUERY_PARAM_OP_TYPE   , opType);
			query.setParameter(QUERY_PARAM_TYPE      , MemberConstants.TYPE_FLAG_A);
			
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}
	
	/**
	 * Üye ve durum kodu aracılığıyla acil durum irtibat bilgileri giriş kayıtlarını bulur.
	 * 
	 * @param session
	 * @param mbrIdOid üye kodu oid
	 * @param opStat durum kodu
	 * @return mbrEmgContactEntries nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static int getMbrEmgContactCount(String mbrIdOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
		
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mbrEmg from MbrEmgContact mbrEmg ");
			queryBuilder.append(" where mbrEmg.mbrIdOid =:mbrIdOid       ");
			queryBuilder.append("   and mbrEmg.typeFlag =:type           ");
			
			Query<MbrEmgContact> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			query.setParameter(QUERY_PARAM_TYPE      , MemberConstants.TYPE_FLAG_A);
			return query.list().size();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return 0;
	}

}