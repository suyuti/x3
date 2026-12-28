package tr.com.mkk.ksp.edistress.internal;

import static tr.com.mkk.ksp.common.intface.KSPConstants.ACTIVE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BATCH_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.EDistressDS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.HACIZ_ISLEMLERI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.HACZ;
import static tr.com.mkk.ksp.common.intface.KSPConstants.HEPSI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_PREPARATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_RECEIVED_DATE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SIGN;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_VERSION;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_XML;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_E_DISTRESS_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.NOTIFY_SUCCESS_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.OP_STAT_GIRIS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.OP_STAT_ONAY;
import static tr.com.mkk.ksp.common.intface.KSPConstants.STATUS_ACTIVE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.VERSION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESCRIPTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.INSTITUTION_NAME_GIB;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.INSTITUTION_NAME_SGK;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.OP_TYPE_G;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.PURPOSE_HC_CANCEL_NOTIFY;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.PURPOSE_HC_CANCEL_NOTIFY_MKK;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.PURPOSE_HC_DUPLICATE_DIST_BALANCE_NOTIFY_MKK;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.PURPOSE_HC_PASSIVE_ISIN_NOTIFY_MKK;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_DIST_LIST_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_DIST_TYPE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_FILE_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_OP_STATS;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_PACKAGE_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_PACKAGE_TYPE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_READ_FLAG;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_REC_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_REFERENCE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_REQUEST_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_PARAM_TAX_OFFICE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.QUERY_STATEMENT_FROM;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ADD_DEF_CODE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ADD_DEF_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_AMOUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_AMOUNT_TRL;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_BALANCE_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_BAL_TABLE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_BILDIREN_KURUM;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_CANCEL_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_EXCEPTION_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_INFO_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_PROCESS_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_REQUEST_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_RESPONSE_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_RMV_TYPE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_TYPE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ERROR_CODE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ERROR_DETAILS;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_EXECUTIVE_OFFICE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_GK;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_HBN;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_HBNO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_HESAP_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_INV_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ISIN;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ISLEM_TURU;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_IS_SGK;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MBR_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MERNIS;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_BORCLU_TCKN_VKN;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_DOSYA_NUMARASI;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_INV_FIRST_NAME;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_INV_LAST_NAME;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_HC_YATIRIMCI_SICIL;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MKK_SICIL;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MSG_ID_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_NOTICE_DATE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_OP_STAT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ORDER_COUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ORDER_INDEX;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PACKAGE_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PRICE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PROCESS_TYPE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_READ_FLAG;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_REF_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_REG_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_REPLY_FLAG;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_SECPRICE_ORIGINAL_DATE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_SECURITY_PRICE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_SOURCE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_SUB_ACC_CODE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_SUB_ACC_ID_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_SUB_ACC_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TABLE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TAX_OFFICE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TOTAL_AMOUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TOTAL_TRL_AMOUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TUTAR;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_USER_CODE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_USER_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_UYE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_VDKOD;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Properties;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.id.Configurable;
import org.hibernate.id.IdentifierGenerator;
import org.hibernate.id.UUIDHexGenerator;
import org.hibernate.query.Query;
import org.hibernate.type.StringType;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.interfaces.EDistressCancelInf;
import tr.com.mkk.dao.interfaces.EDistressExceptionInf;
import tr.com.mkk.dao.interfaces.EDistressPackageInf;
import tr.com.mkk.dao.interfaces.EDistressProcessInf;
import tr.com.mkk.dao.interfaces.EDistressRequestInf;
import tr.com.mkk.dao.interfaces.EDistressResponseInf;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.orm.PlList;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.orm.DistInfoUpdateLog;
import tr.com.mkk.ksp.distress.orm.DistressBalance;
import tr.com.mkk.ksp.distress.orm.DistressInfoRelation;
import tr.com.mkk.ksp.distress.orm.DistressInformation;
import tr.com.mkk.ksp.distress.orm.DistressList;
import tr.com.mkk.ksp.edistress.internal.enums.DistressType;
import tr.com.mkk.ksp.edistress.internal.enums.PackageReadFlag;
import tr.com.mkk.ksp.edistress.internal.enums.PackageStatus;
import tr.com.mkk.ksp.edistress.internal.enums.PackageType;
import tr.com.mkk.ksp.edistress.internal.enums.RequestStatusCode;
import tr.com.mkk.ksp.edistress.orm.EDistressCancel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author memek
 *
 */
@Component(name = MksComponent.EDistress)
public class EDistressUtil {

	@MksService(serviceName = MksServiceEnum.UPDATE_EDISTRESS_REQUEST_FLAGS)
	public SP updateEDistressRequestOpStat(SP spIn) throws KSPException {
		try {
			boolean isSGK     = spIn.get(SP_PARAM_IS_SGK).toBoolean();
			String requestOid = spIn.getAsString(SP_PARAM_DIST_REQUEST_OID);
			String opStat     = spIn.getAsStringNotFound(SP_PARAM_OP_STAT);
			String replyFlag  = spIn.getAsStringNotFound(SP_PARAM_REPLY_FLAG);
			
			Session session = HibernateUtil.getSession(EDistressDS);
			
			EDistressRequestInf distressRequest = EDistressObjectFactory.getEDistressRequest(requestOid, isSGK);

			if(StringUtils.isNotBlank(opStat))
				distressRequest.setOpStat(opStat);
				
			if(StringUtils.isNotBlank(replyFlag))
				distressRequest.setReplyFlag(replyFlag);
			
			session.update(distressRequest);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.UPDATE_EDISTRESS_CANCEL_OP_STAT)
	public SP updateEDistressCancelOpStat(SP spIn) throws KSPException {
		try {
			boolean isSGK    = spIn.get(SP_PARAM_IS_SGK).toBoolean();
			String opStat    = spIn.getAsString(SP_PARAM_OP_STAT);
			String cancelOid = spIn.getAsString(SP_PARAM_DIST_CANCEL_OID);
			
			EDistressCancelInf distressCancel = EDistressObjectFactory.getEDistressCancel(cancelOid, isSGK);
			
			// Update EDistress Cancel record OpStat
			updateDistressCancelOpStat(distressCancel, PackageStatus.getPackageStatusFromDBValue(opStat));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.UPDATE_EDISTRESS_PROCESS_OP_STAT)
	public SP updateEDistressProcessOpStat(SP spIn) throws KSPException {
		try {
			boolean isSGK     = spIn.get(SP_PARAM_IS_SGK).toBoolean();
			String opStat     = spIn.getAsString(SP_PARAM_OP_STAT);
			String processOid = spIn.getAsString(SP_PARAM_DIST_PROCESS_OID);
			
			Session session = HibernateUtil.getSession(EDistressDS);
			
			EDistressProcessInf distressProcess = EDistressObjectFactory.getEDistressProcess(processOid, isSGK);
			
			distressProcess.setOpStat(opStat);
			session.update(distressProcess);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.UPDATE_EDISTRESS_PACKAGE_FLAGS)
	public SP updateDistressPackageFlags(SP spIn) throws KSPException {
		try {
			boolean isSGK     = spIn.get(SP_PARAM_IS_SGK).toBoolean();
			String packageId  = spIn.getAsString(SP_PARAM_PACKAGE_ID);
			String opStat     = spIn.getAsString(SP_PARAM_OP_STAT);
			String readFlag   = spIn.getAsString(SP_PARAM_READ_FLAG);
			
			Session session = HibernateUtil.getSession(EDistressDS);
			
			EDistressPackageInf distressPackage = getEDistressPackage(packageId, isSGK);

			if (distressPackage != null) {
				if (StringUtils.isNotBlank(readFlag))
					distressPackage.setReadFlag(Integer.parseInt(readFlag));

				if (StringUtils.isNotBlank(opStat))
					distressPackage.setOpStat(opStat);

				session.update(distressPackage);
				session.flush();
			}
			else
				MkkLogger.log(MkkLevel.WARN, "updateDistressPackageFlags >> distressPackage is null !! packageId: " + packageId);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.UPDATE_EDISTRESS_RESPONSE)
	public SP updateEDistressResponse(SP spIn) throws KSPException {
		try {
			boolean isSGK      = spIn.get(SP_PARAM_IS_SGK).toBoolean();
			String opStat      = spIn.getAsString(SP_PARAM_OP_STAT);
			String packageId   = spIn.getAsString(SP_PARAM_PACKAGE_ID);
			String responseOid = spIn.getAsString(SP_PARAM_DIST_RESPONSE_OID);
			
			Session session = HibernateUtil.getSession(EDistressDS);
			
			EDistressResponseInf distressResponse = EDistressObjectFactory.getEDistressResponse(responseOid, isSGK);
			
			distressResponse.setResponsePackageId(packageId);
			distressResponse.setResponseOpStat(opStat);
			session.update(distressResponse);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	
	@MksService(serviceName = MksServiceEnum.UPDATE_EDISTRESS_EXCEPTION_READ_FLAG)
	public SP updateEDistressExceptionReadFlag(SP spIn) throws KSPException {
		try {
			boolean isSGK       = spIn.get(SP_PARAM_IS_SGK).toBoolean();
			String readFlag     = spIn.getAsString(SP_PARAM_READ_FLAG);
			String exceptionOid = spIn.getAsString(SP_PARAM_DIST_EXCEPTION_OID);
			
			Session session = HibernateUtil.getSession(EDistressDS);
			
			EDistressExceptionInf distressException = EDistressObjectFactory.getEDistressException(exceptionOid, isSGK);

			distressException.setReadFlag(Integer.parseInt(readFlag));
			session.update(distressException);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public static void updateDistressRequestOpStatInNewTx(String requestOid, RequestStatusCode opStat, boolean isSGK) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.UPDATE_EDISTRESS_REQUEST_FLAGS);
		serviceSP.put(SP_PARAM_IS_SGK           , isSGK);
		serviceSP.put(SP_PARAM_OP_STAT          , opStat.getDbValue());
		serviceSP.put(SP_PARAM_DIST_REQUEST_OID , requestOid);
		ServiceExecuter.executeInNewTx(serviceSP);
	}
	
	public static void updateDistressPackageFlags(String packageId, PackageStatus statusCode, PackageReadFlag readFlag, boolean isSGK) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.UPDATE_EDISTRESS_PACKAGE_FLAGS);
		serviceSP.put(SP_PARAM_IS_SGK     , isSGK);
		serviceSP.put(SP_PARAM_OP_STAT    , statusCode != null ? statusCode.getDbValue() : "");
		serviceSP.put(SP_PARAM_READ_FLAG  , readFlag != null   ? String.valueOf(readFlag.getDbValue()) : "");
		serviceSP.put(SP_PARAM_PACKAGE_ID , packageId);

		ServiceExecuter.execute(serviceSP);
	}
	
	public static void updateEDistressResponse(String responseOid, String packageId, PackageStatus opStat, boolean isSGK) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.UPDATE_EDISTRESS_RESPONSE);
		serviceSP.put(SP_PARAM_IS_SGK            , isSGK);
		serviceSP.put(SP_PARAM_OP_STAT           , opStat.getDbValue());
		serviceSP.put(SP_PARAM_PACKAGE_ID        , packageId);
		serviceSP.put(SP_PARAM_DIST_RESPONSE_OID , responseOid);
		ServiceExecuter.executeInNewTx(serviceSP);
	}
	
	public static void updateEDistressExceptionReadFlag(String exceptionOid,PackageReadFlag readFlag, boolean isSGK) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.UPDATE_EDISTRESS_EXCEPTION_READ_FLAG);
		serviceSP.put(SP_PARAM_IS_SGK             , isSGK);
		serviceSP.put(SP_PARAM_READ_FLAG          , readFlag != null ? String.valueOf(readFlag.getDbValue()) : "");
		serviceSP.put(SP_PARAM_DIST_EXCEPTION_OID , exceptionOid);

		ServiceExecuter.execute(serviceSP);
	}
	
	public static void updateDistressCancelOpStat(EDistressCancelInf distressCancel, PackageStatus statusCode) throws DaoException {
		Session session = HibernateUtil.getSession(EDistressDS);

		distressCancel.setOpStat(statusCode.getDbValue());
		session.update(distressCancel);
		session.flush();
	}
	
	public static SP processMessage(String senderUserCode, String senderMember, String msgPurpose) throws KSPException {
		SP message = new SP();
		message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
		message.put(MESSAGE_PARAM_RECEIVER          , MKK_CODE);
		message.put(MESSAGE_PARAM_SENDER_USER       , senderUserCode);
		message.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
		message.put(MESSAGE_PARAM_XML               , "No SmartCard is present");
		message.put(MESSAGE_PARAM_SIGN              , "");
		message.put(MESSAGE_PARAM_SENDER_REFERENCE  , "");
		message.put(MESSAGE_PARAM_PREPARATION_DATE  , new MKKDateTime(true).toDateString());
		message.put(MESSAGE_PARAM_RECEIVED_DATE     , new MKKDateTime(true).toDateString());
		message.put(MESSAGE_PARAM_PURPOSE           , msgPurpose);
		message.put(MESSAGE_PARAM_VERSION           , VERSION);
		message.put(MESSAGE_PARAM_TYPE              , BATCH_MSG_TYPE);
		return ServiceExecuter.executeInNewTx(message);
	}
	
	public static void makeNotification(SP spin, String orderIndex, String errorCode, String errorDescription, boolean newTrans) throws KSPException {
		SP spNotification = new SP();
		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put(SP_PARAM_ORDER_INDEX  , orderIndex);
		spNotification.put(SP_PARAM_ERROR_CODE   , errorCode);
		spNotification.put(SP_PARAM_ERROR_DETAILS, errorDescription);

		if (newTrans)
			ServiceExecuter.executeInNewTx(spNotification);
		else
			ServiceExecuter.execute(spNotification);
	}
	
	public static void updateMessageOrderCount(String messageOid, int orderCount) throws KSPException {
		SP updateSp = new SP();
		updateSp.put(MESSAGE_PARAM_MESSAGE_OID, messageOid);
		updateSp.put(SP_PARAM_ORDER_COUNT     , orderCount);
		updateSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT);
		ServiceExecuter.execute(updateSp);
	}
	
	public static boolean hasInvestorDuplicateDistBalance(Integer registryNo) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.MKK_HC20_HAS_INV_DUPLICATE_DIST_BALANCE);
		serviceSP.put(PARAM_KEY_REGISTRY_NO, registryNo);
		return ServiceExecuter.execute(serviceSP).get(PARAM_KEY_EXIST).toBoolean();
	}
	
	/**
	 * Get package content without read flag separation
	 * 
	 * @param <T>
	 * @param clazz
	 * @param packageType
	 * @return
	 * @throws KSPException
	 */
	public static List<EDistressPackageInf> getEDistressPackage(PackageType packageType, boolean isSGK) throws KSPException {
		return getEDistressPackage(packageType, PackageStatus.GIRIS, 0, false, isSGK);
	}

	/**
	 * For HC48 / HC148
	 * 
	 * @param <T>
	 * @param clazz
	 * @param packageType
	 * @return
	 * @throws KSPException
	 */
	public static List<EDistressPackageInf> getEDistressPackageOnlyNotRead(PackageType packageType, boolean isSGK) throws KSPException {
		return getEDistressPackage(packageType, PackageStatus.GIRIS, 0, true, isSGK);
	}
	
	/**
	 * For HC62 / HC162
	 * 
	 * @param <T>
	 * @param clazz
	 * @param packageType
	 * @param maxQueryCount
	 * @return
	 * @throws KSPException
	 */
	public static List<EDistressPackageInf> getEDistressPackageForPreparingResponsePackage(PackageType packageType, int maxQueryCount, boolean isSGK) throws KSPException {
		return getEDistressPackage(packageType, PackageStatus.CEVAPLAR_HAZIRLANDI, maxQueryCount, false, isSGK);
	}
	
	@SuppressWarnings("unchecked")
	public static EDistressPackageInf getEDistressPackage(String packageId, boolean isSGK) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);

			Query<EDistressPackageInf> distressPacketQuery = session.createQuery("select packet from " + (isSGK ? "ESGKDistressPackage" : "EDistressPackage") + " packet where packet.packageId = :packageId");
			distressPacketQuery.setParameter(QUERY_PARAM_PACKAGE_ID, packageId);
			List<EDistressPackageInf> packageList = distressPacketQuery.list();
			if (!packageList.isEmpty())
				return packageList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	/**
	 * Kiymet fiyatini ve tarihini döndürüyor.
	 * 
	 * <br>
	 * Input: ISIN_MIC_OID <br>
	 * Output: SECURITY_PRICE, SECPRICE_DATE
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	public static SP getIsinPriceAndDate(String isinMicOid) throws KSPException {
		SP outSp = new SP();
		MkkLogger.log(MkkLevel.INFO, "Haciz için " + isinMicOid + " kıymetinin fiyatı sorgulanmakta.");

		SP sp = new SP();
		sp.setServiceName(MksServiceEnum.SECURITIES_GET_SECURITY_DISTRESS_PRICE);
		sp.put(SP_PARAM_ISIN_MIC_OID, isinMicOid);
		sp = ServiceExecuter.execute(sp);
		if (!sp.isEmpty())
			outSp.put(SP_PARAM_SECURITY_PRICE, sp.getAsString(SP_PARAM_SECURITY_PRICE));
		else // değer gelmezse sp'de key hataya düşmesin diye boş dönüyor
			throw new KSPException(ErrorConstants.GE053_errorCode, "Bazı kıymetler için kıymet fiyatı tanımlı olmadığından işlem çalıştırılamıyor.");
		
		if (sp.existsKey(SP_PARAM_SECPRICE_ORIGINAL_DATE))
			outSp.put(SP_PARAM_SECPRICE_ORIGINAL_DATE, sp.getAsString(SP_PARAM_SECPRICE_ORIGINAL_DATE));
		else // değer gelmezse sp'de key hataya düşmesin diye boş dönüyor
			throw new KSPException(ErrorConstants.GE053_errorCode, "Bazı kıymetler için kıymet fiyatı tanımlı olmadığından işlem çalıştırılamıyor.");
		
		return outSp;
	}
	
	public static void updateCurrentDistressInfo(String fileNo, String taxOffice, String distType, BigDecimal blokeTutar) throws KSPException {
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			temp.put(SP_PARAM_USER_CODE, MKK_E_DISTRESS_USER);
			temp = ServiceExecuter.execute(temp);
			String senderOid = "";
			if (temp.existsKey(SP_PARAM_USER_OID))
				senderOid = temp.getAsString(SP_PARAM_USER_OID);

			Session session = HibernateUtil.getSession();
			
			DistressInformation distInfo =  getDistressInformation(distType, fileNo, taxOffice);
			if(distInfo == null) {
				MkkLogger.log(MkkLevel.WARN, "Current DistInfo is null !! taxOffice:" + taxOffice + ", fileNo:" + fileNo + ", distType:" + distType);
				return;
			}
				
			distInfo.setCreditAmount(blokeTutar);
			session.update(distInfo);
			session.flush();

			DistInfoUpdateLog diul = new DistInfoUpdateLog();
			diul.setExecutiveOffice(distInfo.getExecutiveOffice());
			diul.setFileNo(distInfo.getFileNo());
			diul.setReason(distInfo.getReason());
			diul.setCreditAmount(distInfo.getCreditAmount());
			diul.setDistRemovalFlag(distInfo.getDistRemovalFlag());
			diul.setExplanation(distInfo.getExplanation());
			diul.setRelatedRefOid(distInfo.getObjid());
			diul.setOpType(OP_TYPE_G);
			diul.setMsgIdOid(distInfo.getMsgIdOid());
			diul.setSdrMbrUserOid(senderOid);
			diul.setRecDate(new MKKDateTime().getDateTime());
			diul.setRecordStatus(STATUS_ACTIVE);
			
			session.save(diul);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * Güncel haciz bakiyelerini dönen metod
	 * 
	 * @param fileNo
	 * @param taxOffice
	 * @param distType
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static SP getCurrentDistressBalance(String fileNo, String taxOffice, String distType) throws KSPException {
		SP outSP = new SP();
		
		BigDecimal secPrice = null;
		BigDecimal totalAmount = BigDecimal.ZERO;
		BigDecimal totalTLAmount = BigDecimal.ZERO;
		
		int index = 0;
		try {
			Session session = HibernateUtil.getSession();
			
			Query<BigDecimal> distInfoRelQuery = null;
			StringBuilder distInfoRelQueryBuilder = new StringBuilder();
			
			if (distType.equals(DistressType.E_HACIZ.getDbValue()) || distType.equals(DistressType.E_SGK_HACIZ.getDbValue())) {
				distInfoRelQueryBuilder.append("select distinct disInfoRel.referenceNo from DistressInfoRelation disInfoRel");
				distInfoRelQueryBuilder.append(" where disInfoRel.distInfo.taxOffice = :taxOffice");
				distInfoRelQueryBuilder.append("   and disInfoRel.distInfo.fileNo    = :fileNo");
				distInfoRelQueryBuilder.append("   and disInfoRel.distInfo.distType  = :distType");
				
				distInfoRelQuery = session.createQuery(distInfoRelQueryBuilder.toString());
				distInfoRelQuery.setParameter(QUERY_PARAM_FILE_NO    , fileNo);
				distInfoRelQuery.setParameter(QUERY_PARAM_TAX_OFFICE , taxOffice);
				distInfoRelQuery.setParameter(QUERY_PARAM_DIST_TYPE  , distType);
			}
			else {
				distInfoRelQueryBuilder.append("select distinct disInfoRel.referenceNo from DistressInfoRelation disInfoRel");
				distInfoRelQueryBuilder.append(" where disInfoRel.distInfo.executiveOffice = :taxOffice");
				distInfoRelQueryBuilder.append("   and disInfoRel.distInfo.fileNo          = :fileNo");
						
				distInfoRelQuery = session.createQuery(distInfoRelQueryBuilder.toString());
				distInfoRelQuery.setParameter(QUERY_PARAM_FILE_NO    , fileNo);
				distInfoRelQuery.setParameter(QUERY_PARAM_TAX_OFFICE , taxOffice);
			}
			
			DistressList distList;
			DistressBalance disBalance;
			List<Object[]> distListAndBalanceList;
			String subAccOidOfHacz = getSubAccOidFromCode(HACZ);
			List<BigDecimal> referenceList = distInfoRelQuery.list();
			for (BigDecimal reference : referenceList) {
				
				/**
				 * Hacizdeki bakiyeyi bulmak için
				 */
				distListAndBalanceList = getDistressListAndBalance(reference);
				for (Object[] distListAndBalance : distListAndBalanceList) {
					distList = (DistressList) distListAndBalance[0];
					disBalance = (DistressBalance) distListAndBalance[1];
					
					outSP.put(SP_PARAM_BAL_TABLE, index, SP_PARAM_ISIN_MIC_OID    , disBalance.getIsinsMicOid());
					outSP.put(SP_PARAM_BAL_TABLE, index, SP_PARAM_ADD_DEF_CODE_OID, disBalance.getSecAddDefOid());
					
					/**
					 * Rehin kısmı için rehinden hesap numarasını almak için PlList tablosuna gidilmekte
					 */
					if (!StringUtils.isEmpty(distList.getPlListOid())) {
						PlList plList = session.get(PlList.class, distList.getPlListOid());
						outSP.put(SP_PARAM_BAL_TABLE, index, SP_PARAM_CSD_ACC_ID_OID, plList.getAccountBySdrAccIdOid());
					}
					else
						outSP.put(SP_PARAM_BAL_TABLE, index, SP_PARAM_CSD_ACC_ID_OID, distList.getFromCsdAccIdOid());
					
					outSP.put(SP_PARAM_BAL_TABLE, index, SP_PARAM_MBR_ID_OID     , distList.getFromMbrIdOid());
					outSP.put(SP_PARAM_BAL_TABLE, index, SP_PARAM_SUB_ACC_ID_OID , subAccOidOfHacz);
					outSP.put(SP_PARAM_BAL_TABLE, index, SP_PARAM_AMOUNT         , disBalance.getAmount());
					outSP.put(SP_PARAM_BAL_TABLE, index, SP_PARAM_BALANCE_OID    , disBalance.getObjid());
					outSP.put(SP_PARAM_BAL_TABLE, index, SP_PARAM_GK             , "0");
					secPrice = disBalance.getAmount().multiply(EDistressUtil.getIsinPriceAndDate(disBalance.getIsinsMicOid()).get(SP_PARAM_SECURITY_PRICE).toBigDecimal());
					outSP.put(SP_PARAM_BAL_TABLE, index, SP_PARAM_AMOUNT_TRL     , secPrice);
					
					totalTLAmount = totalTLAmount.add(secPrice);
					totalAmount   = totalAmount.add(disBalance.getAmount());
					
					index++;
					HibernateUtil.evict(disBalance);
				}
			}

			outSP.put(SP_PARAM_TOTAL_AMOUNT , totalAmount);
			outSP.put(SP_PARAM_TOTAL_TRL_AMOUNT, totalTLAmount);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return outSP;
	}
	
	public static BigDecimal getLastDistressBlockageAmount(String taxOffice, String fileNo, String distType) throws KSPException {
		DistressInformation currentDistressInfo = getDistressInformation(distType, fileNo, taxOffice);
		return currentDistressInfo != null ? currentDistressInfo.getCreditAmount() : null;
	}
	
	/**
	 * Parameters below filled by calling addDistressRequestInfoToNotifSP methods by caller methods (HC48, HC60...) !!
	 * Notif Parameters : ISLEM_TURU, TUTAR, MKK_HC_INV_FIRST_NAME, MKK_HC_INV_LAST_NAME, MKK_BORCLU_TCKN_VKN, BILDIREN_KURUM, MKK_HC_DOSYA_NUMARASI
	 * 
	 * @param spIn
	 * @param distressRequestOid
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static void makeNotificationForCancelOperation(SP spIn, EDistressRequestInf request, boolean isForSGK) throws KSPException {
		try {
			Map<String, String> accountMap = new HashMap<>();
			
			SP notifSP = new SP(spIn);
			notifSP.put(MESSAGE_PARAM_TYPE            , HACIZ_ISLEMLERI);
			notifSP.put(SP_PARAM_ISLEM_TURU           , isForSGK ? DistressType.E_SGK_HACIZ.getDbValue() : DistressType.E_HACIZ.getDbValue());
			notifSP.put(SP_PARAM_TUTAR                , request.getAmount());
			notifSP.put(SP_PARAM_MKK_HC_INV_FIRST_NAME, request.getName());
			notifSP.put(SP_PARAM_MKK_HC_INV_LAST_NAME , request.getSurname());
			notifSP.put(SP_PARAM_MKK_BORCLU_TCKN_VKN  , request.getMernis());
			notifSP.put(SP_PARAM_BILDIREN_KURUM       , EDistressUtil.sixDigitFormattedTaxOffice(request.getTaxOffice()));
			notifSP.put(SP_PARAM_MKK_HC_DOSYA_NUMARASI, request.getHbno());

			Session session = HibernateUtil.getSession();

			StringBuilder notifInfoQueryBuilder = new StringBuilder();
			notifInfoQueryBuilder.append("select inv.registryNo, accs.memberByMbrIdOid.mbrId, accs.mbrAccNo from DistressOnlineConformity doc, Investor inv, AccsInMbr accs");
			notifInfoQueryBuilder.append(" where inv.objid = doc.invRegNoOid");
			notifInfoQueryBuilder.append("   and accs.account.objid = doc.csdAccIdOid");
			notifInfoQueryBuilder.append("   and doc.electronicDistressRequestOid = :requestOid");
			notifInfoQueryBuilder.append("   and doc.recStat = :recStat ");

			Query<Object[]> notifInfoQuery = session.createQuery(notifInfoQueryBuilder.toString());
			notifInfoQuery.setParameter(QUERY_PARAM_REQUEST_OID , request.getObjid());
			notifInfoQuery.setParameter(QUERY_PARAM_REC_STAT    , ACTIVE);
			List<Object[]> notifInfoList = notifInfoQuery.list();
			
			String memberID;
			String accountNo;
			if (!notifInfoList.isEmpty()) {
				Object[] rowData;
				for (int i = 0; i < notifInfoList.size(); i++) {
					rowData = notifInfoList.get(i);
					memberID = String.valueOf(rowData[1]);
					accountNo = String.valueOf(rowData[2]);
					notifSP.put(SP_PARAM_MKK_SICIL, String.valueOf(rowData[0]));
					if (!accountMap.containsKey(memberID))
						accountMap.put(memberID, "");
					
					accountMap.put(memberID, accountMap.get(memberID) + accountNo + ", ");
				}
			}
			
			if(accountMap.isEmpty()) {
				String mernis = notifSP.getAsString(SP_PARAM_MKK_BORCLU_TCKN_VKN);
			
				// Set Investor Registry No
				notifSP.put(SP_PARAM_MKK_SICIL, getRegistryNoByMernis(mernis));
				
				notifSP.put(MESSAGE_PARAM_PURPOSE, PURPOSE_HC_CANCEL_NOTIFY_MKK);
				EDistressUtil.makeNotification(notifSP, "1", ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE, false);
			}
			else {
				notifSP.put(MESSAGE_PARAM_PURPOSE, PURPOSE_HC_CANCEL_NOTIFY);
			
				// Make notification for each member
				int index = 1;
				for (Entry<String, String> accountEntry : accountMap.entrySet()) {
					notifSP.put(SP_PARAM_UYE     , accountEntry.getKey());
					notifSP.put(SP_PARAM_HESAP_NO, accountEntry.getValue().trim().replaceAll(",$", "")); // Remove last comma (,)
					EDistressUtil.makeNotification(notifSP, String.valueOf(index++), ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE, false);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	public static void removeDistress(String msgIdOid, String taxOffice, String hbno, String distRequestOid, String source, String removeType) throws KSPException {
		removeDistress(msgIdOid, taxOffice, hbno, distRequestOid, source, removeType, null);
	}
	
	public static void removeDistress(String msgIdOid, String taxOffice, String hbno, String distRequestOid, String source, String removeType, BigDecimal blokageAmount) throws KSPException {
		try {
			// Haciz Kaldırma
			SP distressRemovalSp = new SP();
			distressRemovalSp.setServiceName(MksServiceEnum.DISTRESS_AUTOMATIC_DISTRESS_REMOVAL);
			distressRemovalSp.put(SP_PARAM_MSG_ID_OID      , msgIdOid);
			distressRemovalSp.put(SP_PARAM_VDKOD           , taxOffice);
			distressRemovalSp.put(SP_PARAM_HBN             , hbno);
			distressRemovalSp.put(SP_PARAM_DIST_REQUEST_OID, distRequestOid);
			distressRemovalSp.put(SP_PARAM_SOURCE          , source);
			distressRemovalSp.put(SP_PARAM_DIST_RMV_TYPE   , removeType);
			if(blokageAmount != null)
				distressRemovalSp.put(SP_PARAM_PRICE       , blokageAmount);	
				
			ServiceExecuter.execute(distressRemovalSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static List<DistressInformation> getDistressInformationListByOpStat(String distType, String fileNo, String taxOffice) throws KSPException {
		return getDistressInformationList(distType, fileNo, taxOffice, true);
	}
	
	public static DistressInformation getDistressInformation(String distType, String fileNo, String taxOffice) throws KSPException {
		List<DistressInformation> distList = getDistressInformationList(distType, fileNo, taxOffice, false);
		if(!distList.isEmpty())
			return distList.get(0);
		else
			return null;
	}
	
	@SuppressWarnings("unchecked")
	public static List<BigDecimal> getDistInfoRelReferenceList(String distType, String fileNo, String taxOffice) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder referenceListQueryBuilder = new StringBuilder();
			referenceListQueryBuilder.append("select distinct disInfoRel.referenceNo ");
			referenceListQueryBuilder.append("  from DistressInfoRelation disInfoRel");
			referenceListQueryBuilder.append(" where disInfoRel.distInfo.taxOffice = :taxOffice");
			referenceListQueryBuilder.append("   and disInfoRel.distInfo.fileNo    = :fileNo");
			referenceListQueryBuilder.append("   and disInfoRel.distInfo.distType  = :distType");
			
			Query<BigDecimal> referenceListQuery = session.createQuery(referenceListQueryBuilder.toString());
			referenceListQuery.setParameter(QUERY_PARAM_FILE_NO    , fileNo);
			referenceListQuery.setParameter(QUERY_PARAM_TAX_OFFICE , taxOffice);
			referenceListQuery.setParameter(QUERY_PARAM_DIST_TYPE  , distType);
			
			return referenceListQuery.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
	
	@SuppressWarnings("unchecked")
	public static SP getIstirakSayisi(BigDecimal reference) throws KSPException {
		SP outSP = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			Query<DistressInfoRelation> query = session.createQuery("select disInfoRel from DistressInfoRelation disInfoRel where disInfoRel.referenceNo =:reference order by disInfoRel.distInfo.noticeDate asc");
			query.setParameter(QUERY_PARAM_REFERENCE, reference);
			List<DistressInfoRelation> listInfoRels = query.list();
			
			DistressInfoRelation disInfo;
			for (int i = 0; i < listInfoRels.size(); i++) {
				disInfo = listInfoRels.get(i);
				outSP.put(SP_PARAM_TABLE, i, SP_PARAM_DIST_INFO_OID   , disInfo.getDistInfo().getObjid());
				outSP.put(SP_PARAM_TABLE, i, SP_PARAM_DIST_TYPE       , disInfo.getDistInfo().getDistType());
				outSP.put(SP_PARAM_TABLE, i, SP_PARAM_REF_NO          , disInfo.getDistInfo().getRefNo());
				outSP.put(SP_PARAM_TABLE, i, SP_PARAM_VDKOD           , disInfo.getDistInfo().getTaxOffice());
				outSP.put(SP_PARAM_TABLE, i, SP_PARAM_HBNO            , disInfo.getDistInfo().getFileNo());
				outSP.put(SP_PARAM_TABLE, i, SP_PARAM_TAX_OFFICE      , disInfo.getDistInfo().getTaxOffice());
				outSP.put(SP_PARAM_TABLE, i, SP_PARAM_EXECUTIVE_OFFICE, disInfo.getDistInfo().getExecutiveOffice());
				outSP.put(SP_PARAM_TABLE, i, SP_PARAM_NOTICE_DATE     , MKKDateTimeUtil.formatAsMKKDateTime(disInfo.getDistInfo().getNoticeDate()));
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return outSP;
	}
	
	@SuppressWarnings("unchecked")
	public static SP getDistBalance(String distListOid) throws KSPException {
		SP outSP = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			Query<DistressBalance> query = session.createQuery("select distBalance from DistressBalance distBalance where distBalance.distListOid = :distListOid and distBalance.amount > 0");
			query.setParameter(QUERY_PARAM_DIST_LIST_OID, distListOid);
			List<DistressBalance> listBalances = query.list();
			DistressBalance distBalance;
			for (int i = 0; i < listBalances.size(); i++) {
				distBalance =  listBalances.get(i);
				outSP.put(SP_PARAM_TABLE, i, SP_PARAM_ISIN_MIC_OID, distBalance.getIsinsMicOid());
				outSP.put(SP_PARAM_TABLE, i, SP_PARAM_AMOUNT, distBalance.getAmount());
				outSP.put(SP_PARAM_TABLE, i, SP_PARAM_ADD_DEF_CODE_OID, distBalance.getSecAddDefOid());
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return outSP;
	}

	public static SP getAccountSP(String accOid) throws KSPException {
		SP spAcc = new SP();
		spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spAcc.put(SP_PARAM_OID, accOid);
		return ServiceExecuter.execute(spAcc);
	}
	
	public static String getMemberId(String mbrOid) throws KSPException {
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			temp.put(SP_PARAM_OID, mbrOid);
			
			return ServiceExecuter.execute(temp).getAsStringNotFound(SP_PARAM_MBR_ID);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}
	
	public static String getAddDefCode(String addDefCodeOid) throws KSPException {
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			temp.put(SP_PARAM_ADD_DEF_OID, addDefCodeOid);
			
			return ServiceExecuter.execute(temp).getAsStringNotFound(SP_PARAM_ADD_DEF_CODE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}
	
	public static String getSecClassCode(String isin) throws KSPException {
		try {
			SP secClassSP = new SP();
			secClassSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			secClassSP.put(SP_PARAM_ISIN, isin);
			return ServiceExecuter.execute(secClassSP).getAsString(SP_PARAM_SEC_CLASS_CODE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}
	
	public static String getSubAccountCode(String subAccOid) throws KSPException {
		try {
			SP subAccountSP = new SP();
			subAccountSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
			subAccountSP.put(SP_PARAM_SUB_ACC_OID, subAccOid);
			return ServiceExecuter.execute(subAccountSP).getAsString(SP_PARAM_SUB_ACC_CODE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}
	
	public static void lockObject(Object obj, Session session) throws KSPException {
		try {
			session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(obj);
			session.refresh(obj);
		}
		catch (HibernateException e) {
			throw new KSPException(ErrorConstants.HC080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
		}
	}
	
	public static SP getIsinSP(String isinMicOid) throws KSPException {
		try {
			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put(SP_PARAM_ISIN_MIC_OID, isinMicOid);
			return ServiceExecuter.execute(isinSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	public static String getIsinDesc(String isinCode) throws KSPException {
		try {
			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put(SP_PARAM_ISIN, isinCode);
			return ServiceExecuter.execute(isinSP).getAsStringNotFound(PARAM_KEY_DESCRIPTION);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}
	
	@SuppressWarnings("unchecked")
	public static List<DistressList> getDistressList(BigDecimal reference) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<DistressList> distListQuery = session.createQuery("select distList from DistressList distList where distList.referenceNo =:reference");
			distListQuery.setParameter(QUERY_PARAM_REFERENCE, reference);
			return distListQuery.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}

	/**
	 * Haciz cevap paketleri için 36 karakterlik bir uuid döndüren metod.
	 * 
	 * @return
	 * @throws KSPException
	 */
	public static String getUUID() throws KSPException {
		Properties props = new Properties();
		String id = "";
		try {
			IdentifierGenerator gen = new UUIDHexGenerator();
			((Configurable) gen).configure(StringType.INSTANCE, props, null);
			id = (String) gen.generate(null, null);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return (id.substring(0, 7) + "-" + id.substring(7, 11) + "-" + id.substring(11, 15) + "-" + id.substring(15, 19) + "-" + id.substring(19, 32));
	}
	
	@SuppressWarnings("unchecked")
	public static List<EDistressResponseInf> getEDistressResponseList(String packageId, String taxOffice, String fileNo, boolean isSGK) throws KSPException {
		try {
			String entityName;
			if(isSGK)
				entityName = "ESGKDistressResponse";
			else
				entityName = "EDistressResponse";
						
			Session session = HibernateUtil.getSession(EDistressDS);

			StringBuilder responseQueryBuilder = new StringBuilder();
			responseQueryBuilder.append("select response " );
			responseQueryBuilder.append(QUERY_STATEMENT_FROM).append(entityName).append(" response");
			responseQueryBuilder.append(" where response.requestPackageId = :packageId");
			responseQueryBuilder.append("   and response.taxOffice        = :taxOffice");
			responseQueryBuilder.append("   and response.hbno             = :fileNo");
			
			Query<EDistressResponseInf> responseQuery = session.createQuery(responseQueryBuilder.toString());
			responseQuery.setParameter(QUERY_PARAM_TAX_OFFICE , taxOffice);
			responseQuery.setParameter(QUERY_PARAM_FILE_NO    , fileNo);
			responseQuery.setParameter(QUERY_PARAM_PACKAGE_ID , packageId);

			return responseQuery.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}
	
	@SuppressWarnings("unchecked")
	public static <T> List<T> getEDistressResponseList(Class<T> clazz, String packageId) throws KSPException {
		try {
			// clazz parameter use for determining hibernate entityName !
			String entityName = clazz.getSimpleName();
						
			Session session = HibernateUtil.getSession(EDistressDS);

			StringBuilder responseQueryBuilder = new StringBuilder();
			responseQueryBuilder.append("select response " );
			responseQueryBuilder.append(QUERY_STATEMENT_FROM).append(entityName).append(" response");
			responseQueryBuilder.append(" where response.requestPackageId = :packageId");
			responseQueryBuilder.append("   and response.responseOpStat   = :opStat");
			
			Query<T> responseQuery = session.createQuery(responseQueryBuilder.toString());
			responseQuery.setParameter(QUERY_PARAM_PACKAGE_ID, packageId);
			responseQuery.setParameter(QUERY_PARAM_OP_STAT   , PackageStatus.GIRIS.getDbValue());

			return responseQuery.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}
	
	public static void makeNotificationForPassiveIsin(SP spIn, Integer registryNo, String isinCode, String isinDesc, EDistressRequestInf request, boolean isSGK) throws KSPException {
		try {
			SP notifSP = new SP(spIn);
			notifSP.put(MESSAGE_PARAM_TYPE             , HACIZ_ISLEMLERI);
			notifSP.put(MESSAGE_PARAM_PURPOSE          , PURPOSE_HC_PASSIVE_ISIN_NOTIFY_MKK);
			notifSP.put(SP_PARAM_ISLEM_TURU            , isSGK ? DistressType.E_SGK_HACIZ.getDbValue() : DistressType.E_HACIZ.getDbValue());
			notifSP.put(SP_PARAM_ISIN                  , isinCode);
			notifSP.put(PARAM_KEY_ISIN_DESC            , isinDesc);
			notifSP.put(SP_PARAM_TUTAR                 , request.getAmount());
			notifSP.put(SP_PARAM_MKK_HC_INV_FIRST_NAME , request.getName());
			notifSP.put(SP_PARAM_MKK_HC_INV_LAST_NAME  , request.getSurname());
			notifSP.put(SP_PARAM_MKK_BORCLU_TCKN_VKN   , request.getMernis());
			notifSP.put(SP_PARAM_BILDIREN_KURUM        , EDistressUtil.sixDigitFormattedTaxOffice(request.getTaxOffice()));
			notifSP.put(SP_PARAM_MKK_HC_DOSYA_NUMARASI , request.getHbno());
			notifSP.put(SP_PARAM_MKK_HC_YATIRIMCI_SICIL, registryNo);
			
			EDistressUtil.makeNotification(notifSP, "1", ErrorConstants._0000_errorCode, "", true);	
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "makeNotificationForPassiveIsin >> Error occured !!", e);
		}
	}
	
	public static void makeNotificationForDistBalanceError(SP spIn, Integer registryNo, EDistressRequestInf request, String processType, boolean isSGK) throws KSPException {
		try {
			SP notifSP = new SP(spIn);
			notifSP.put(MESSAGE_PARAM_TYPE             , HACIZ_ISLEMLERI);
			notifSP.put(MESSAGE_PARAM_PURPOSE          , PURPOSE_HC_DUPLICATE_DIST_BALANCE_NOTIFY_MKK);
			notifSP.put(SP_PARAM_ISLEM_TURU            , isSGK ? DistressType.E_SGK_HACIZ.getDbValue() : DistressType.E_HACIZ.getDbValue());
			notifSP.put(SP_PARAM_TUTAR                 , request.getAmount());
			notifSP.put(SP_PARAM_MKK_HC_INV_FIRST_NAME , request.getName());
			notifSP.put(SP_PARAM_MKK_HC_INV_LAST_NAME  , request.getSurname());
			notifSP.put(SP_PARAM_MKK_BORCLU_TCKN_VKN   , request.getMernis());
			notifSP.put(SP_PARAM_BILDIREN_KURUM        , EDistressUtil.sixDigitFormattedTaxOffice(request.getTaxOffice()));
			notifSP.put(SP_PARAM_MKK_HC_DOSYA_NUMARASI , request.getHbno());
			notifSP.put(SP_PARAM_MKK_HC_YATIRIMCI_SICIL, registryNo);
			notifSP.put(SP_PARAM_PROCESS_TYPE          , processType);
			
			EDistressUtil.makeNotification(notifSP, "1", ErrorConstants._0000_errorCode, "", true);	
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "makeNotificationForDistBalanceError >> Error occured !!", e);
		}
	}
	
	public static void makeNotificationForDistBalanceError(SP spIn, Integer registryNo, EDistressProcessInf process, String processType, boolean isSGK) throws KSPException {
		try {
			SP notifSP = new SP(spIn);
			notifSP.put(MESSAGE_PARAM_TYPE             , HACIZ_ISLEMLERI);
			notifSP.put(MESSAGE_PARAM_PURPOSE          , PURPOSE_HC_DUPLICATE_DIST_BALANCE_NOTIFY_MKK);
			notifSP.put(SP_PARAM_ISLEM_TURU            , isSGK ? DistressType.E_SGK_HACIZ.getDbValue() : DistressType.E_HACIZ.getDbValue());
			notifSP.put(SP_PARAM_TUTAR                 , BigDecimal.ZERO);
			notifSP.put(SP_PARAM_MKK_HC_INV_FIRST_NAME , process.getName());
			notifSP.put(SP_PARAM_MKK_HC_INV_LAST_NAME  , process.getSurname());
			notifSP.put(SP_PARAM_MKK_BORCLU_TCKN_VKN   , process.getMernis());
			notifSP.put(SP_PARAM_BILDIREN_KURUM        , EDistressUtil.sixDigitFormattedTaxOffice(process.getTaxOffice()));
			notifSP.put(SP_PARAM_MKK_HC_DOSYA_NUMARASI , process.getHbno());
			notifSP.put(SP_PARAM_MKK_HC_YATIRIMCI_SICIL, registryNo);
			notifSP.put(SP_PARAM_PROCESS_TYPE          , processType);
			
			EDistressUtil.makeNotification(notifSP, "1", ErrorConstants._0000_errorCode, "", true);	
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "makeNotificationForDistBalanceError >> Error occured !!", e);
		}
	}
	
	public static String getEdistressInstitutionName(boolean isSGK) {
		return isSGK ? INSTITUTION_NAME_SGK : INSTITUTION_NAME_GIB;
	}
	
	public static Integer getRegistryNoByMernis(String mernis) throws KSPException {
		SP invSP = new SP();
		invSP.put(SP_PARAM_MERNIS  , mernis);
		invSP.put(SP_PARAM_INV_STAT, HEPSI);
		invSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MERNIS);
		invSP = ServiceExecuter.execute(invSP);
		if(invSP.existsAndNotBlank(SP_PARAM_REG_NO))
			return invSP.get(SP_PARAM_REG_NO).toInteger();
		else
			return 0;
	}
	
	@SuppressWarnings("unchecked")
	public static boolean isCancelPackageExists(String vdkod, String hbno, boolean isSGK) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);

			String queryStr = "select cancel.objid from " + (isSGK ? "ESGKDistressCancel" : "EDistressCancel") + " cancel where cancel.taxOffice = :taxOffice and cancel.hbno = :fileNo";
			
			Query<EDistressCancel> cancelQuery = session.createQuery(queryStr);
			cancelQuery.setParameter(QUERY_PARAM_TAX_OFFICE, vdkod);
			cancelQuery.setParameter(QUERY_PARAM_FILE_NO   , hbno);
			
			return !cancelQuery.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	@SuppressWarnings("unchecked")
	private static List<DistressInformation> getDistressInformationList(String distType, String fileNo, String taxOffice, boolean byOpStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder distInfoQueryBuilder = new StringBuilder();
			distInfoQueryBuilder.append("select disInfo from DistressInformation disInfo");
			distInfoQueryBuilder.append(" where disInfo.fileNo    = :fileNo");
			distInfoQueryBuilder.append("   and disInfo.taxOffice = :taxOffice");
			distInfoQueryBuilder.append("   and disInfo.distType  = :distType");
			if(byOpStat)
				distInfoQueryBuilder.append(" and disInfo.opStat in (:opStats)");
			
			distInfoQueryBuilder.append(" order by disInfo.creationDate desc ");

			Query<DistressInformation> invQuery = session.createQuery(distInfoQueryBuilder.toString());
			invQuery.setParameter(QUERY_PARAM_FILE_NO    , fileNo);
			invQuery.setParameter(QUERY_PARAM_TAX_OFFICE , taxOffice);
			invQuery.setParameter(QUERY_PARAM_DIST_TYPE  , distType);
			if(byOpStat) {
				// opStats
				invQuery.setParameterList(QUERY_PARAM_OP_STATS , new String[] { OP_STAT_GIRIS, OP_STAT_ONAY });
			}

			return invQuery.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
	
	@SuppressWarnings("unchecked")
	private static List<EDistressPackageInf> getEDistressPackage(PackageType packageType, PackageStatus packageStatus, int maxQueryCount, boolean onlyNotRead, boolean isSGK) throws KSPException {
		try {
			String entityName;
			if(isSGK)
				entityName = "ESGKDistressPackage";
			else
				entityName = "EDistressPackage";
			
			StringBuilder packageQueryBuilder = new StringBuilder();
			packageQueryBuilder.append("select distressPackage ");
			packageQueryBuilder.append(QUERY_STATEMENT_FROM).append(entityName).append(" distressPackage");
			packageQueryBuilder.append(" where distressPackage.opStat      = :opStat ");
			packageQueryBuilder.append("   and distressPackage.packageType = :packageType ");
			
			if(onlyNotRead)
				packageQueryBuilder.append("  and distressPackage.readFlag = :readFlag ");
			
			Session session = HibernateUtil.getSession(EDistressDS);
			
			Query<EDistressPackageInf> packageQuery = session.createQuery(packageQueryBuilder.toString());
			if(maxQueryCount > 0)
				packageQuery.setMaxResults(maxQueryCount);
			
			packageQuery.setParameter(QUERY_PARAM_OP_STAT       , packageStatus.getDbValue());
			packageQuery.setParameter(QUERY_PARAM_PACKAGE_TYPE  , packageType.getDbValue());
			if(onlyNotRead)
				packageQuery.setParameter(QUERY_PARAM_READ_FLAG , PackageReadFlag.OKUNMADI.getDbValue());
			
			return packageQuery.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
	
	private static List<Object[]> getDistressListAndBalance(BigDecimal reference) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			// DistBalance Query
			StringBuilder distListBalanceQueryBuilder = new StringBuilder();
			distListBalanceQueryBuilder.append("select disList, disBalance from DistressList disList, DistressBalance disBalance");
			distListBalanceQueryBuilder.append(" where disBalance.distListOid = disList.objid");
			distListBalanceQueryBuilder.append("   and disBalance.amount   > 0 ");
			distListBalanceQueryBuilder.append("   and disList.referenceNo = :reference");
			
			@SuppressWarnings("unchecked")
			Query<Object[]> distListBalanceQuery = session.createQuery(distListBalanceQueryBuilder.toString());
			distListBalanceQuery.setParameter(QUERY_PARAM_REFERENCE, reference);
			
			return distListBalanceQuery.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
	
	private static String getSubAccOidFromCode(String subAccCode) throws KSPException {
		try {
			SP tmpSP = new SP();
			tmpSP.put(SP_PARAM_SUB_ACC_CODE, subAccCode);
			tmpSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			SP spOut = ServiceExecuter.execute(tmpSP);
			if (spOut.existsKey(SP_PARAM_SUB_ACC_OID))
				return spOut.getAsString(SP_PARAM_SUB_ACC_OID);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	public static String eightDigitFormattedTaxOffice(String vdKodu) {
		vdKodu = StringUtils.trimToEmpty(vdKodu); 
		
	    if(vdKodu.length() == 6)
	    	return "0" + vdKodu.substring(0, 4) + "0" + vdKodu.substring(4, 6);
	    
	    return vdKodu;
	}
	
	
	public static String sixDigitFormattedTaxOffice(String vdKodu) {
		vdKodu = StringUtils.trimToEmpty(vdKodu); 
		
	    if (vdKodu.length() == 8) 
	    	return vdKodu.substring(1, 5) + vdKodu.substring(6);
	    
	    return vdKodu;
	}
}