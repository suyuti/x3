/**
 * 
 */
package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_DAY_BEFORE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_RUN_DATE;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author aaytar
 *
 */
@Component(name = MksComponent.Ecommodity)
public class US74 implements KSPConstants, USConstants {

	public static final String EXTENSION = ".pdf";
	public static final String CHAR_UNDERLINE = "_";
	public static final String FOLDER_NAME_VALUE = "DIZIN1";
	public static final String REPORT_SUBJECT_VALUE = "Son Depolama Tarihine 45 Gün Kalan Yatırımcı Bilgileri Raporu";

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US74_NOTIF_LAST_DEPOSIT_DATE)
	public static SP process(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String runDate = new MKKDateTime(true).toDateString();
			if (spIn.existsAndNotBlank(RUN_DATE))
				runDate = new MKKDateTime(spIn.getAsString(RUN_DATE)).toDateString();

			String dateCountStr = CacheUtil.getGeneralParamValue(US74_DATE_COUNT, "45");
			if(dateCountStr.contains(GENERAL_PARAM_DELIMITER))
				dateCountStr = dateCountStr.substring(0, dateCountStr.indexOf(GENERAL_PARAM_DELIMITER));
			
			int dayBefore = Integer.parseInt(dateCountStr);
			String batchUserCodeOid = new MbrUserModel().findMbrUserByMbrUsercode(MKK_BATCH_USER).getObjid();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct m");
			queryBuilder.append("  from ECIsinDetail eid, Balance b, Member m");
			queryBuilder.append(" where b.isinMicOid = eid.isinMic.objid");
			queryBuilder.append("   and m.objid = eid.isinMic.isin.mbrIdOid");
			queryBuilder.append("   and b.balance > 0");
			queryBuilder.append("   and b.isLast = 'E'");
			queryBuilder.append("   and trunc(eid.lastDepositDate - :dayBefore) = to_date(:rundate,'YYYYMMDD') ");

			Query<Member> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_DAY_BEFORE, dayBefore);
			query.setParameter(QUERY_RUN_DATE, runDate);

			List<Member> memberList = query.list();
			spIn.put(JOB_QUERY_SIZE, memberList.size());
			SP serviceSP = new SP();
			for (Member memberInfo : memberList) {
				try {
					serviceSP.setServiceName(MksServiceEnum.US74_PROCESS_LAST_DEPOSIT_DATE_REPORT);
					serviceSP.put(MBR_ID, memberInfo.getMbrId());
					serviceSP.put(MBR_ID_OID, memberInfo.getObjid());
					serviceSP.put(USER_CODE_OID, batchUserCodeOid);
					serviceSP.put(RUN_DATE, runDate);
					ServiceExecuter.executeInNewTx(serviceSP);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, memberInfo.getMbrId() + " islenirken hata alinmistir! Hata: " + e.getMessage());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	@MksService(serviceName = MksServiceEnum.US74_PROCESS_LAST_DEPOSIT_DATE_REPORT)
	public static SP processLastDepoReport(SP spIn) throws KSPException {
		SP serviceSP = new SP();
		try {
			String mbrId = spIn.getAsString(MBR_ID);
			String mbrIdOid = spIn.getAsString(MBR_ID_OID);
			String userCodeOid = spIn.getAsString(USER_CODE_OID);
			String runDate = spIn.getAsString(RUN_DATE);

			// LisanlıDepoKodu_SonDepolama45GunELUS_yyyymmdd.pdf
			String fileName = mbrId + CHAR_UNDERLINE + "SonDepolama45GunELUS" + CHAR_UNDERLINE + new MKKDateTime(runDate).toDateString() + EXTENSION;

			// Send to Mevitas
			serviceSP.setServiceName(MksServiceEnum.SERVICE_SEND_TO_MEVITAS_FOR_MEMBERS);
			serviceSP.put(FILE_NAME, fileName);
			serviceSP.put(MBR_ID, mbrId); // For error notif
			serviceSP.put(MBR_ID_OID, mbrIdOid);
			serviceSP.put(USER_CODE_OID, userCodeOid);
			serviceSP.put(FOLDER_NAME, FOLDER_NAME_VALUE);
			serviceSP.put(REPORT_SUBJECT, REPORT_SUBJECT_VALUE);
			serviceSP.put(SOURCE_FTP_PARAM, KSPConstants.FTP_HOST_ELUS_LAST_DEPO);
			serviceSP.put(DESTINATION_FTP_PARAM, FtpParams.FTP_HOST_MEVITAS_UYE.toString());
			ServiceExecuter.execute(serviceSP);

			// Make notification
			SP spNotif = new SP(spIn);
			spNotif.put(FILE_NAME, fileName);
			spNotif.put(TYPE, ELUS);
			spNotif.put(PURPOSE, PURPOSE_US74_LAST_DEPOSIT_DATE_NOTIF);
			USUtil.makeNotification(spNotif, "1", ErrorConstants._0000_errorCode, "İşlem başarılı şekilde gerçekleşmiştir.", false);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "processLastDepoReport is failed !", e);
			KSPException kspEx = new KSPException(e);
			serviceSP.put(TYPE, ELUS);
			serviceSP.put(PURPOSE, PURPOSE_US74_LAST_DEPOSIT_DATE_NOTIF);
			USUtil.makeNotification(serviceSP, "1", kspEx.getCode(), kspEx.getMessage(), true);
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}