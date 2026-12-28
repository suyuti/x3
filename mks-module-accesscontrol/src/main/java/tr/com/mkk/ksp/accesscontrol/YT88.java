package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BIRTH_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BIRTH_PLACE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FATHER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IDENTITY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ID_SERIAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MOTHER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PERSON_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PERSON_SP;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
/**
 * @author havar
 *
 **/

@Component(name = MksComponent.AccessControl)
public class YT88 implements KSPConstants {

	/**
	 * <b>Periyodik işlem : </b> <br>
	 * <b>Servis adi: </b>YT88_UPDATE_MBR_USER_FROM_MERNIS<br>
	 * <b>Amac: </b>Kullanıcıların sertifaları insert veya update edildidiğinde mbr user tablosunu update eder.
	 * 
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 **/

	@MksService(serviceName = MksServiceEnum.YT88_UPDATE_MBR_USER_FROM_MERNIS)
	public SP process(SP spIn) throws KSPException {

		   List<Object[]> mernisList = null;
		    List<Map<String, Object>> mernisListQuery = new ArrayList<>();
		    
		String mernis = spIn.existsKey("MERNIS") ? spIn.getAsString("MERNIS") : "";
				
		try {

			mernisList = getMernisListForUpdate(mernis);

			if (mernisList != null) {
				spIn.put(KSPConstants.JOB_QUERY_SIZE, mernisList.size());

				int size = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("TH88_LIST_QUERY_MAX_RESULT_COUNT", "50").getKeyValue());

				for (int i = 0; i < mernisList.size(); i++) {
					Object[] row = mernisList.get(i);
	                Long mernisNo = (Long) row[0];
	                String  birthDate =  row[1].toString();

	                Map<String, Object> record = new HashMap<>();
	                record.put("mernis", mernisNo);
	                record.put("birthDate", birthDate);

	                mernisListQuery.add(record);
					
					try {
						if (mernisListQuery.size() == size) {
							updateMbrUserFromMernisInfo(mernisListQuery, spIn.getAsString("MESSAGE_OID"));
							mernisListQuery.clear();
						}
					}
					catch (Exception ex) {
						MkkLogger.log(MkkLevel.WARN, "SORGULANAN MERNIS : " + StringUtils.join(mernisListQuery, ",") + " HATA : " + Tools.stackTraceToString(ex));
					}
				}

				try {
					if (!mernisListQuery.isEmpty())
						updateMbrUserFromMernisInfo(mernisListQuery, spIn.getAsString("MESSAGE_OID"));
				}
				catch (Exception ex) {
					MkkLogger.log(MkkLevel.WARN, "SORGULANAN MERNIS : " + StringUtils.join(mernisListQuery, ",") + " HATA : " + Tools.stackTraceToString(ex));
				}

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	/**
	 * Update edilecek olan mernis listelerini bulur
	 * @param 	mernis
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<Object[]> getMernisListForUpdate(String mernis) throws KSPException {

	    List<Object[]> list = null;
		try {
			Session session = HibernateUtil.getSession();
			 
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select user.mernis, user.birthDate            ");
			queryBuilder.append("    from MbrUser user                           ");
			queryBuilder.append("   where user.mernis = nvl(:mernis,user.mernis) ");
			queryBuilder.append("     and NVL(user.mrnsFlag,'P')= 'P'            ");
			queryBuilder.append("     and user.opStat = :opStat                  ");

			@SuppressWarnings("rawtypes")
			Query  query = session.createQuery(queryBuilder.toString());
			query.setParameter("mernis", StringUtils.isBlank(mernis) ? Long.valueOf(0) : Long.valueOf(mernis));
			query.setParameter("opStat", AccessControlConstants.ISLEM_YAPABILIR);

			list = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return list;
	}
	
	/**
	 * 
	 * @param 	mernisListIn
	 * @param 	msgIdOid
	 * @throws 	KSPException
	 */
	private static void updateMbrUserFromMernisInfo(List<Map<String, Object>> mernisListIn, String msgIdOid) throws KSPException {
		MbrUser mbrUser = null;
		
		SP reqMernisSP = new SP();
		for (int i = 0; i < mernisListIn.size(); i++) {
			Map<String, Object> item=mernisListIn.get(i);
			reqMernisSP.put("MERNIS_LIST_SERIAL", i, "NO", item.get("mernis").toString());
			reqMernisSP.put("MERNIS_LIST_SERIAL", i, PARAM_KEY_BIRTH_DATE, item.get("birthDate").toString());
		}
		reqMernisSP.put("MSG_ID_OID", msgIdOid);
		reqMernisSP.setServiceName(MksServiceEnum.GET_MERNIS_INFO_FROM_KPS);
			
		SP mernisOutSp = ServiceExecuter.execute(reqMernisSP);

		try {
			for (int i = 0; i < mernisOutSp.getSize(PARAM_KEY_PERSON_LIST); i++) {
				
				SP personSP = mernisOutSp.get(PARAM_KEY_PERSON_LIST, i, PARAM_KEY_PERSON_SP).toSP();
				mbrUser = getUserByMernis(personSP.getAsString(PARAM_KEY_MERNIS));
				
				if(mbrUser!=null) {
					mbrUser.setBirthDate(personSP.getAsString(PARAM_KEY_BIRTH_DATE));
					mbrUser.setBirthPlace(personSP.getAsString(PARAM_KEY_BIRTH_PLACE));
					mbrUser.setFatherName(personSP.getAsString(PARAM_KEY_FATHER_NAME));
					mbrUser.setMotherName(personSP.getAsString(PARAM_KEY_MOTHER_NAME));
					mbrUser.setIdentityType(personSP.getAsString(PARAM_KEY_IDENTITY_TYPE));
					mbrUser.setIdSerial(personSP.getAsString(PARAM_KEY_ID_SERIAL));
					mbrUser.setMrnsFlag(KSPConstants.MERNIS_FLAG_AKTIVE);
					EntityUtil.saveOrUpdateEntity(mbrUser);					
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * @param 	mernis
	 * @return	mbrUser
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	private static MbrUser getUserByMernis(String mernis) throws KSPException {
		MbrUser mbrUser = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<MbrUser> query = session.createQuery("select user from MbrUser user where user.mernis = :mernis and user.opStat = :opStat");
			query.setParameter(QUERY_PARAM_MERNIS, Long.valueOf(mernis));
			query.setParameter(QUERY_PARAM_OP_STAT, AccessControlConstants.ISLEM_YAPABILIR);
			List<MbrUser> mbrUserList = query.list();
			
			if (!mbrUserList.isEmpty()) {
				mbrUser = mbrUserList.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return mbrUser;
	}
}