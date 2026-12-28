package tr.com.mkk.ksp.generalassembly.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLKG_APP_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLKG_APP_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLKG_APP_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLKG_APP_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLKG_CANCEL_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLKG_CANCEL_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLKG_STOP_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLKG_STOP_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CA_CREATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CA_CREATION_DTTM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CA_CREATION_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CA_NOTIF_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DETAILS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EVENT_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_PORTAL_OR_WEB;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GEN_ASSL_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GEN_ASSL_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GK_REFNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GK_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GK_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GROUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUER_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUER_MBR_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IVR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEETING_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEETING_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEET_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_MIC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PLACE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECORD_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_EVENT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SWIFT_PROCESS_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SWIFT_PROCESS_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_EXCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_GK_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_GK_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISSUER_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_KEY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATUS2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATUS_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TEST;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.Session.LockRequest;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.generalassembly.orm.GkInfo;
import tr.com.mkk.ksp.generalassembly.orm.GkInfoLog;
import tr.com.mkk.ksp.generalassembly.orm.GkInfoLogFieldMapping;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author vdogan
 * @ex-author osenkal
 *
 */

@Component(name = MksComponent.GeneralAssembly)
public class GKUtil implements KSPConstants, ErrorConstants {

	/**
	 * <b>Servis adi: </b>SERVICE_GK_GET_GK_INFOS <br>
	 * <b>Amac: </b>Genel Kurul bilgilerini döndürür. <br>
	 * <b>Spect: </b>-
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SERVICE_GK_GET_GK_INFOS)
	public SP getGKInfos(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		SP memberSP = null;
		SP isinSP = null;

		try {
			session = HibernateUtil.getSession();

			String issuerMbrId = spIn.existsKey(PARAM_KEY_ISSUER_MBR_ID) ? spIn.get(PARAM_KEY_ISSUER_MBR_ID).toString() : "";
			String exchCode = spIn.existsKey(PARAM_KEY_EXCH_CODE) ? spIn.get(PARAM_KEY_EXCH_CODE).toString() : "";
			String isin = spIn.existsKey(PARAM_KEY_ISIN) ? spIn.get(PARAM_KEY_ISIN).toString() : "";
			String startDate = spIn.existsKey(PARAM_KEY_START_DATE) ? spIn.get(PARAM_KEY_START_DATE).toString() : "";
			String endDate = spIn.existsKey(PARAM_KEY_END_DATE) ? spIn.get(PARAM_KEY_END_DATE).toString() : "";

			String issuerMbrOid = "";
			String isinOid = "";

			if (StringUtils.isNotEmpty(issuerMbrId)) {
				memberSP = getMember(issuerMbrId, "");
				if (memberSP != null && memberSP.existsAndNotBlank(PARAM_KEY_MBR_OID))
					issuerMbrOid = memberSP.getAsString(PARAM_KEY_MBR_OID);
				else
					throw new KSPException(U001_errorCode, "Üye tanımlı olmalıdır");
			}

			if (StringUtils.isNotEmpty(isin)) {
				isinSP = getIsin(isin, "");
				if (isinSP.existsAndNotBlank(PARAM_KEY_ISIN_OID))
					isinOid = isinSP.getAsString(PARAM_KEY_ISIN_OID);
				else
					throw new KSPException(H009_errorCode, "Kıymet tanımlı olmalıdır");
			}
			StringBuilder hqlBuilder = new StringBuilder();
			hqlBuilder.append(" from GkInfo gkInfo,IsinsMic im ,MbrIssueClass micl ");
			hqlBuilder.append("where gkInfo.issuerMbrOid like :issuerMbrOid ");
			hqlBuilder.append("  and gkInfo.isinOid like :isinOid");
			hqlBuilder.append("  and gkInfo.isinOid = im.isin.objid");
			hqlBuilder.append("  and gkInfo.issuerMbrOid = micl.member.objid");
			hqlBuilder.append("  and micl.test = :test");

			if (!spIn.existsKey(PARAM_KEY_FROM_PORTAL_OR_WEB))
				hqlBuilder.append(" and gkInfo.status = :status ");
			else
				hqlBuilder.append("and gkInfo.status in ( :status,:status2) ");

			if (!"".equals(startDate))
				hqlBuilder.append(" and gkInfo.startDate >= :startDate ");
			if (!"".equals(endDate))
				hqlBuilder.append(" and gkInfo.startDate <= :endDate ");
			if (!"".equals(exchCode))
				hqlBuilder.append("  and im.exchCode like :exchCode ");

			hqlBuilder.append(" order by gkInfo.startDate desc ");

			Query<Object[]> query = session.createQuery(hqlBuilder.toString());

			query.setParameter(QUERY_PARAM_ISSUER_MBR_OID, issuerMbrOid + "%");
			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid + "%");
			query.setParameter(QUERY_PARAM_TEST, HAYIR);

			if (!spIn.existsKey(PARAM_KEY_FROM_PORTAL_OR_WEB))
				query.setParameter(QUERY_PARAM_STATUS, ONAY);
			else {
				query.setParameter(QUERY_PARAM_STATUS, ONAY);
				query.setParameter(QUERY_PARAM_STATUS2, IPTAL);
			}

			if (!"".equals(startDate)) {
				query.setParameter(QUERY_PARAM_START_DATE, new MKKDateTime(startDate).getTime());
			}

			if (!"".equals(endDate))
				query.setParameter(QUERY_PARAM_END_DATE, new MKKDateTime(endDate).getTime());

			if (!"".equals(exchCode))
				query.setParameter(QUERY_PARAM_EXCH_CODE, exchCode + "%");

			List<Object[]> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] row = list.get(i);

				GkInfo gkInfo = (GkInfo) row[0];
				IsinsMic im = (IsinsMic) row[1];

				SP spMember = getSpMemberByOidFromCache(gkInfo.getIssuerMbrOid());
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_GK_REFNO, gkInfo.getGkRefNum().toString());
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_ISSUER_MBR_ID, spMember.getAsString(PARAM_KEY_MBR_ID));
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_ISSUER_MBR_NAME, spMember.getAsString(PARAM_KEY_MBR_TITLE));
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_IVR_CODE, getIvrCode(gkInfo.getIsinOid()));
			 
				
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_MKK_ISIN_CODE, getIsin("", gkInfo.getIsinOid()).getAsStringNotFound(PARAM_KEY_ISIN) );
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_PLACE, gkInfo.getPlace());
				if (spIn.existsKey("FROM_IVR"))
					spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_START_DATE, MKKDateTimeUtil.formatAsMKKDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(gkInfo.getStartDate())));
				else
					spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_START_DATE, gkInfo.getStartDate());
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_START_TIME, gkInfo.getStartTime());
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_BLKG_APP_START_DATE, gkInfo.getBlkgAppStartDate());
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_BLKG_APP_START_TIME, gkInfo.getBlkgAppStartTime());
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_BLKG_APP_END_DATE, gkInfo.getBlkgAppEndDate());
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_BLKG_APP_END_TIME, gkInfo.getBlkgAppEndTime());
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_BLKG_STOP_END_DATE, gkInfo.getBlkgStopEndDate());
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_BLKG_STOP_END_TIME, gkInfo.getBlkgStopEndTime());
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_BLKG_CANCEL_END_DATE, gkInfo.getBlkgCancelEndDate());
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_BLKG_CANCEL_END_TIME, gkInfo.getBlkgCancelEndTime());
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_GK_STATUS, gkInfo.getStatus());
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_EXCH_CODE, im.getExchCode());
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_GROUP_CODE, im.getGroupCode());
				spOut.put(PARAM_KEY_GK_TABLE, i, PARAM_KEY_DET_CLASS_CODE, im.getIsin().getDetClassCode());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	private static SP getSpMemberByOidFromCache(String mbrOid) throws KSPException {
		SP tmpSPOut = new SP();
		try {
			Member member = CacheHelper.getCacheByOid(mbrOid, Member.class);

			tmpSPOut.put(PARAM_KEY_MBR_TITLE, member.getTitle());
			tmpSPOut.put(PARAM_KEY_MBR_ID, member.getMbrId());
			return tmpSPOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return tmpSPOut;
	}

	private static final String getIvrCode(String isinOid) throws KSPException {
		SP tmpSP = new SP();
		String ivrCode = "";
		try {
			tmpSP.put(PARAM_KEY_ISIN_OID, isinOid);
			tmpSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			SP spOut = ServiceExecuter.execute(tmpSP);

			if (spOut.existsKey(PARAM_KEY_IVR_CODE))
				ivrCode = spOut.getAsString(PARAM_KEY_IVR_CODE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return ivrCode;
	}

	/**
	 * Verilen genel kurul tarihinde, ilgili isin için ve ilgili statülere sahip kaydın olup olmadığını döndürür.
	 * 
	 * @param gkStartDate Genel Kurul tarihi
	 * @param isinOid isin objid
	 * @param statusList op_stat listesi
	 * @return boolean
	 * @throws KSPException
	 */
	public static boolean hasGKInfo(MKKDateTime gkStartDate, String isinOid, String[] statusList, String gkType) throws KSPException {
		boolean rturn = false;
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select gi from GkInfo gi ");
			queryBuilder.append(" where gi.startDate = to_date(:gkStartDate,'YYYYMMDD') ");
			queryBuilder.append("   and gi.status in (:statusList) ");
			queryBuilder.append("   and gi.isinOid = :isinOid ");
			queryBuilder.append("   and gi.gkType = :gkType");
			Query<?> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_GK_START_DATE, gkStartDate.toString());
			query.setParameterList(QUERY_PARAM_STATUS_LIST, statusList);
			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
			query.setParameter(QUERY_PARAM_GK_TYPE, gkType);
		 
			if (!query.list().isEmpty())
				rturn = true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return rturn;
	}

	/**
	 * Notification'a bildirim yapılacak...
	 * 
	 * @param spin
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 * @throws KSPException 
	 */
	public static void callNotificationInNewTx(SP spin, String orderIndex, String errorCode, String errorDescription) throws KSPException {
		try {
			SP spNotification = new SP();

			spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spNotification.putAll(spin);
			spNotification.put(PARAM_KEY_ORDER_INDEX, orderIndex);
			spNotification.put(PARAM_KEY_ERROR_CODE, errorCode);
			spNotification.put(PARAM_KEY_ERROR_DETAILS, errorDescription);

			ServiceExecuter.executeInNewTx(spNotification);
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static BigDecimal getNewID(String sequenceName) throws KSPException {
		String newID = "";
		try {
			newID = HibernateUtil.sequenceGenerator(sequenceName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		 
		return new BigDecimal(newID);
	}

	public static SP callAccountGetMembersByTypeAndClass(String mbrclassCode) throws KSPException {
		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS);
		spTemp.put(PARAM_KEY_MEMBER_CLASS_CODE, mbrclassCode);
		return ServiceExecuter.execute(spTemp);
	}

	public static Isin getDefinedIsinByOid(String isinOid) throws KSPException {

		Session session = null;
		Isin isin = null;

		try {
			session = HibernateUtil.getSession();
			isin = session.get(Isin.class, isinOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return isin;
	}

	@SuppressWarnings("unchecked")
	private static final synchronized   GkInfoLogFieldMapping getGkInfoLogFieldMapping(String keyCode) throws KSPException {

		Session session = null;
		try {
			GkInfoLogFieldMapping map = null;
			session = HibernateUtil.getSession();
			Query<GkInfoLogFieldMapping> query = session.createQuery("select gm from GkInfoLogFieldMapping gm where gm.keyCode =:keyCode ");
			query.setParameter(QUERY_PARAM_KEY_CODE, keyCode);
			List<GkInfoLogFieldMapping> list = query.list();
			if (!list.isEmpty()) {
				map =list.get(0);
			}
			return map;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;

	}

	public static void setGkInfoLog(String oldValue, String newValue, String field, String msgIdOid, GkInfo gkInfo) throws KSPException {
		GkInfoLog gkInfoLog = new GkInfoLog();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			gkInfoLog.setGkInfo(gkInfo);
			gkInfoLog.setMsgIdOid(msgIdOid);
			GkInfoLogFieldMapping mapping = GKUtil.getGkInfoLogFieldMapping(field);
			gkInfoLog.setUpdatedField(mapping);
			gkInfoLog.setNewValue(newValue);
			gkInfoLog.setOldValue(oldValue);
			gkInfoLog.setRecDate(new MKKDateTime().getDateTime());
			session.save(gkInfoLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static SP getMember(String mbrId, String mbrIdOid) throws KSPException {
		SP request = new SP();
		try {
			request.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			if (!"".equals(mbrId))
				request.put(PARAM_KEY_MEMBER_ID, mbrId);
			else if (!"".equals(mbrIdOid))
				request.put(PARAM_KEY_OID, mbrIdOid);

			return ServiceExecuter.execute(request);
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}


	public static void makeNotification(String errorCode, SP spIn) throws KSPException {
		String notes = "";
		String orderIndex = "1";
		String purpose = "";
		try {
			if (spIn.existsKey(PARAM_KEY_SEQ_NO))
				orderIndex = spIn.getAsString(PARAM_KEY_SEQ_NO);
		
			if (spIn.existsKey(PARAM_KEY_PURPOSE)) {
				purpose = spIn.getAsString(PARAM_KEY_PURPOSE);
			}
			else if (spIn.existsKey(PARAM_KEY_MSG_FUNCTION_OID)) {
				purpose = getDefinedMsgFuncCode(spIn.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
			}

			notes = GENEL_KURUL + " " + purpose + " işlemi başarılı olarak gerçekleştirildi";

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.INFO, GENEL_KURUL + " " + purpose + " işlemisırasında hata aldı. " + " message_oid: " + (spIn.existsKey("MSG_ID_OID") ? spIn.getAsString("MSG_ID_OID"):""));
		}

		spIn.put(PARAM_KEY_NOTES, notes);
		spIn.put(PARAM_KEY_ERROR_CODE, errorCode);
		spIn.put(PARAM_KEY_ORDER_INDEX, orderIndex);
		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		ServiceExecuter.execute(spIn);
	}

	public static String getDefinedMsgFuncOid(String msgTypeCode, String msgFuncCode) throws KSPException {
		SP spIn = new SP();
		spIn.put(PARAM_KEY_MSG_FUNC_CODE, msgFuncCode);
		if (msgTypeCode != null && !msgTypeCode.equals(""))
			spIn.put(PARAM_KEY_MSG_TYPE_CODE, msgTypeCode);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey(PARAM_KEY_MSG_FUNC_OID))
			return spOut.getAsString(PARAM_KEY_MSG_FUNC_OID);
		return null;
	}

	public static String getDefinedUser(String sender) throws KSPException {
		SP tmpSP = new SP();
		String user = null;

		try {
			tmpSP.put(PARAM_KEY_USER_CODE, sender);
			tmpSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);

			user = ServiceExecuter.execute(tmpSP).getAsString(PARAM_KEY_USER_TYPE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return user;
	}

	public static SP getIsin(String isinCode, String isinOid) throws KSPException {
		SP tmpSP = new SP();
		try {
			if (!("".equals(isinCode)))
				tmpSP.put(PARAM_KEY_ISIN, isinCode);
			else
				tmpSP.put(PARAM_KEY_ISIN_OID, isinOid);
			tmpSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			return ServiceExecuter.execute(tmpSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	public static String validateMember(String userType, String memberID, String msgType, String msgFunction, String micCode, String sendReceive)
			throws KSPException {
		SP tmpSP = new SP();
		String mbrOid = null;

		try {
			tmpSP.put(PARAM_KEY_MEMBER_ID, memberID);
			tmpSP.put(PARAM_KEY_USER_TYPE, userType);
			tmpSP.put(PARAM_KEY_MSG_TYPE, msgType);
			tmpSP.put(PARAM_KEY_MSG_FUNCTION, msgFunction);
			tmpSP.put(PARAM_KEY_SEND_OR_RECEIVE, sendReceive);
			tmpSP.put(PARAM_KEY_MKK_MIC_CODE, micCode);
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);

			mbrOid = ServiceExecuter.execute(tmpSP).getAsString(PARAM_KEY_MBR_OID);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return mbrOid;
	}


	private static final String getDefinedMsgFuncCode(String msgFuncOid) throws KSPException {
		SP spIn = new SP();
		spIn.put(PARAM_KEY_MSG_FUNC_OID, msgFuncOid);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey(PARAM_KEY_MSG_FUNC_CODE))
			return spOut.getAsString(PARAM_KEY_MSG_FUNC_CODE);
		return null;
	}

	public static SP getGroupCode(String groupCode) throws KSPException {
		SP tmpSP = new SP();
		SP tmpSPOut = null;
		try {
			tmpSP.put(PARAM_KEY_CODE, groupCode);
			tmpSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISINMIC_GROUP_CODE);
			tmpSPOut = ServiceExecuter.execute(tmpSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return tmpSPOut;
	}

	public static void createSwiftNotif(GkInfo gkInfo, SP spIn, String purpose) throws KSPException {

		Session session = null;
		String swiftProcessRef = "";
		try {

			session = HibernateUtil.getSession();
			Isin isin = GKUtil.getDefinedIsinByOid(gkInfo.getIsinOid());
			
			SP mbrSP = GKUtil.getMember("", gkInfo.getIssuerMbrOid());
			MKKDateTime sysdate = new MKKDateTime(true);
			MKKDateTime sysTime = new MKKDateTime(new MKKDateTime(false).toTimeString().substring(0, 4) + "00");
			MKKDateTime startDate = new MKKDateTime(spIn.getAsString(PARAM_KEY_GEN_ASSL_START_DATE));
			MKKDateTime startTime = new MKKDateTime(spIn.getAsString(PARAM_KEY_GEN_ASSL_START_TIME));

			if (StringUtils.isNotEmpty(gkInfo.getSwiftRefNo()))
				swiftProcessRef = gkInfo.getSwiftRefNo();
			else if (StringUtils.equals("T", CacheUtil.getGeneralParamByKeyCode(GKConstants.KAP4_SWIFT_PROCESS_REF_SORGULAMA, "T").getKeyValue()))
				swiftProcessRef = getSwiftInfoFromKap((isin !=null ? isin.getIsin():""), gkInfo.getKapEventId(), KSPConstants.SUB_EVENT_TYPE_MEET).getAsString(PARAM_KEY_SWIFT_PROCESS_REF_NO);
			else
				swiftProcessRef = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.GET_SWIFT_PROCESS_REF)).getAsString(PARAM_KEY_SWIFT_PROCESS_REF_NO);

			gkInfo.setSwiftRefNo(swiftProcessRef);
			session.update(gkInfo);
			session.flush();

			/**
			 * Swift Bildirimi
			 * 
			 * MSG_RCV_BIC, MSG_SDR_BIC, PURPOSE_MSG_TYPE, MKK_SEND_REF, MKK_SWIFT_SEND_REF bilgileri, bildirim hazirlamada set ediliyor.
			 */
			spIn.remove(PARAM_KEY_MSG_FUNC_OID);
			spIn.remove(PARAM_KEY_MSG_FUNCTION_OID);
			spIn.put(PARAM_KEY_PURPOSE, purpose);
			spIn.put(PARAM_KEY_TYPE, KSPConstants.GENEL_KURUL);
			spIn.put(PARAM_KEY_CA_CREATION_DTTM, sysdate.toDateStringAs("-") + " " + sysTime.toTimeString(":"));
			spIn.put(PARAM_KEY_CA_CREATION_DATE, sysdate.toDateStringAs("-") + "T");
			spIn.put(PARAM_KEY_CA_CREATION_TIME, sysTime.toTimeString(":"));
			spIn.put(PARAM_KEY_CA_NOTIF_DATE, sysdate.toDateStringAs("-"));
			spIn.put(PARAM_KEY_MEETING_DATE, startDate.toDateStringAs("-") + "T");
			spIn.put(PARAM_KEY_MEETING_TIME, startTime.toTimeString(":"));
			spIn.put(PARAM_KEY_SWIFT_PROCESS_REF, swiftProcessRef);
			spIn.put(PARAM_KEY_MEET_TYPE, gkInfo.getGkType());
			String[] text = gkInfo.getPlace().replaceAll("\\p{P}", "").split("\\s");

			StringBuilder txt = new StringBuilder();
			for (int j = 0; j < text.length; j++)
				txt.append(text[j]);

			String txt2 = txt.toString().replace("+", "").replace("=", "").replace("^", "");

			spIn.put(PARAM_KEY_ADDRESS, Tools.convertTurkishToEnglish(txt2));
			spIn.put(PARAM_KEY_ISSUER_MBR_ID, mbrSP.getAsString(PARAM_KEY_MBR_ID));
			spIn.put(PARAM_KEY_ISIN, (isin !=null ? isin.getIsin():""));
			spIn.put(PARAM_KEY_RECORD_DATE, MKKDateTimeUtil.addDays(startDate, -1).toDateStringAs("-"));
			GKUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static SP getSwiftInfoFromKap(String isin, String eventId, String ruType) throws KSPException {
		try {
			SP prcsSPIn = new SP();
			prcsSPIn.put(PARAM_KEY_ISIN, isin);
			prcsSPIn.put(PARAM_KEY_EVENT_ID, eventId);
			prcsSPIn.put(PARAM_KEY_SUB_EVENT_TYPE, ruType);
			prcsSPIn.setServiceName(MksServiceEnum.KAP4_GET_SWIFT_DETAIL);
			return ServiceExecuter.execute(prcsSPIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	
	public static void lockObject(Object obj) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			LockRequest lockRequest = session.buildLockRequest(LockOptions.UPGRADE);
			lockRequest.setLockMode(LockMode.UPGRADE_NOWAIT);
			lockRequest.lock(obj);
			session.refresh(obj);
		}
		catch (Exception e) {
			throw new KSPException(ErrorConstants.M080_errorCode, "İşleminiz gerçekleştirilemedi, tekrar deneyiniz.");
		}
	}

}