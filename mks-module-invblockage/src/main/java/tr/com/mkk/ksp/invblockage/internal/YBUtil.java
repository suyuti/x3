/*
 * Created on 27.May.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.invblockage.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALOMKK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTO_BLOCKAGES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLK_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLK_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLOCKAGE_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLOCKAGE_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GROUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUER_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IVR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_IVR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RELATED_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INVESTOR_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TODAY;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TYPE_LIST;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.invblokage.orm.AutoBlockage;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author osenkal
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.InvBlockage)
public class YBUtil {
	public static final BigDecimal INFINITY_AMOUNT = new BigDecimal("999999999999999");

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void getInvBlockParamTime_validate(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>YB_CREATECANCELTIME <br>
	 * <b>Amac: </b>Genel Parametrelerden Yatırımcı blokaj parametrelerini döndürür. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>CREATE_START,CREATE_END,CANCEL_START,CANCEL_END
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.YB_CREATECANCELTIME, validatorMethod = "getInvBlockParamTime_validate")
	public static SP getInvBlockParamTime(SP spin) throws KSPException {
		SP outSp = new SP();
		try {
			String invBlkCreateStartTime = CacheUtil.getGeneralParamByKeyCode("INV_BLK_PUT_START_TIME", "210000").getKeyValue();
			String invBlkCreateEndTime = CacheUtil.getGeneralParamByKeyCode("INV_BLK_PUT_END_TIME", "080000").getKeyValue();
			String eyatInvAutoBlkCreateStartTime = CacheUtil.getGeneralParamByKeyCode("EYAT_INV_AUTO_BLK_START_TIME", "235900").getKeyValue();
			String eyatInvAutoBlkCreateEndTime = CacheUtil.getGeneralParamByKeyCode("EYAT_INV_AUTO_BLK_END_TIME", "060000").getKeyValue();
			String invBlkCancelStartTime = CacheUtil.getGeneralParamByKeyCode("INV_BLK_UNPUT_START_TIME", KSPConstants.DEFAULT_INST_START_TIME).getKeyValue();
			String invBlkCancelEndTime = CacheUtil.getGeneralParamByKeyCode("INV_BLK_UNPUT_END_TIME", KSPConstants.DEFAULT_INST_END_TIME).getKeyValue();

			outSp.put(YBConstants.INV_BLK_CREATE_START_TIME_PARAM, invBlkCreateStartTime);
			outSp.put(YBConstants.INV_BLK_CREATE_END_TIME_PARAM, invBlkCreateEndTime);
			outSp.put(YBConstants.INV_EYAT_AUTO_BLK_CREATE_START_PARAM, eyatInvAutoBlkCreateStartTime);
			outSp.put(YBConstants.INV_EYAT_AUTO_BLK_CREATE_END_PARAM, eyatInvAutoBlkCreateEndTime);
			outSp.put(YBConstants.INV_BLK_CANCEL_START_TIME_PARAM, invBlkCancelStartTime);
			outSp.put(YBConstants.INV_BLK_CANCEL_END_TIME_PARAM, invBlkCancelEndTime);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}

	@MksService(serviceName = MksServiceEnum.YB_AB_UPDATE_REGISTRY_NO_OID_GET_OBJID)
	public SP updateAutoBlockagesReturnOID(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		Iterator it = null;
		Query<?> query = null;
		String sqlString = null;

		try {
			String oldRegistryNoOid = spIn.getAsString("OLD_REGISTRY_NO_OID");
			String newRegistryNoOid = spIn.getAsString("NEW_REGISTRY_NO_OID");

			session = HibernateUtil.getSession();

			sqlString = "select ab " +
					"from AutoBlockage ab " +
					"where ab.invOid=:registryNoOid ";

			query = session.createQuery(sqlString);
			query.setParameter("registryNoOid", oldRegistryNoOid);

			it = query.iterate();

			int i = 0;
			while (it.hasNext()) {
				AutoBlockage autoBlockage = (AutoBlockage) it.next();

				spOut.put("TABLE", i, "AB_OBJID", autoBlockage.getObjid());

				autoBlockage.setInvOid(newRegistryNoOid);
				session.update(autoBlockage);
				i++;

			}
			session.flush();
			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			return null;
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
	}

	/**
	 * 
	 * MKK_INST_FIND_INST_CODE servisini çağırır.
	 * 
	 * @param instCode
	 * @return
	 * @throws KSPException
	 */
	public static String findInstructionCodeOid(String instCode) throws KSPException {
		SP instSp = new SP();
		instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instSp.put("MKK_INST_CODE", instCode);
		instSp = ServiceExecuter.execute(instSp);
		if (instSp.existsKey("MKK_INST_CODE_OID"))
			return instSp.getAsString("MKK_INST_CODE_OID");
		return null;
	}

	/**
	 * 
	 * Sequence ismine göre yeni ID üretir.
	 * 
	 * @param sequenceName
	 * @return
	 * @throws Exception
	 */
	public static String getNewID(String sequenceName) throws Exception {
		try {
			// Take new ID
			String newID = HibernateUtil.sequenceGenerator(sequenceName);
			return newID;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * 
	 * ACCOUNT_GET_ACC_BY_INV_REGNO servisini çağırır.
	 * 
	 * @param criRegisterNumber
	 * @param mbrId
	 * @param mbrOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getAccByInvRegNo(String criRegisterNumber, String mbrId, String mbrOid) throws KSPException {
		SP tmpSP = new SP();
		SP spAccount;
		try {
			tmpSP.put("INV_STAT", KSPConstants.AKTIF);
			tmpSP.put("CRI_REG_NO", criRegisterNumber);
			tmpSP.put("MBR_ID", mbrId);
			tmpSP.put("MBR_OID", mbrOid);

			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
			spAccount = ServiceExecuter.execute(tmpSP);
			if (spAccount.getSize("LIST") <= 0) {
				tmpSP.put("INV_STAT", KSPConstants.INVESTOR_BANNED);
				spAccount = ServiceExecuter.execute(tmpSP);
			}
			return spAccount;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * 
	 * ACCOUNT_GET_ACC_BY_INV_OID servisini çağırır.
	 * 
	 * @param invOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getAccByInvInvOid(String invOid) throws KSPException {
		SP tmpSP = new SP();

		try {
			tmpSP.put("INV_OID", invOid);
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_OID);

			return ServiceExecuter.execute(tmpSP);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * 
	 * SEC_GET_SEC_CLASS servisini çağırır.
	 * 
	 * @param ISIN
	 * @return SP içinde ISIN, OBJID, SEC_CLASS_CODE, SEC_CLASS_DESC, COMM_LIMIT
	 * @throws KSPException
	 */
	public static SP getSecClassByIsin(String isin) throws KSPException {
		SP tmpSP = new SP();
		tmpSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
		tmpSP.put("ISIN", isin);
		return ServiceExecuter.execute(tmpSP);
	}

	/**
	 * 
	 * SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID servisini çağırır.
	 * 
	 * @param ISIN_MIC_OID
	 * @return SP içinde SEC_CLASS_CODE, SEC_CLASS_CODE_OID
	 * @throws KSPException
	 */
	public static SP getSecClassByIsinMicOid(String isinMicOid) throws KSPException {
		SP tmpSP = new SP();

		try {
			tmpSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
			tmpSP.put("ISIN_MIC_OID", isinMicOid);

			return ServiceExecuter.execute(tmpSP);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * 
	 * SECURITIES_GET_ISIN servisini çağırır.
	 * 
	 * @param isin
	 * @return
	 * @throws KSPException
	 */
	public static SP getIsin(String isin, String isinMicOid) throws KSPException {
		SP tmpSP = new SP();

		try {
			if (!isin.equals(""))
				tmpSP.put("ISIN", isin);
			else if (!isinMicOid.equals(""))
				tmpSP.put("ISIN_MIC_OID", isinMicOid);
			tmpSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			return ServiceExecuter.execute(tmpSP);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * 
	 * INSTRUCTION_GET_ACCOUNT_BALANCES servisini çağırır.
	 * 
	 * @param accOid
	 * @param subAccOid
	 * @param isinMicOid
	 * @param addDefOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getBalance(String accOid, String subAccOid, String isinMicOid, String addDefOid) throws KSPException {
		SP tmpSP = new SP();

		try {
			tmpSP.put("ACCOUNT_OID", accOid);

			if (subAccOid != null && !subAccOid.equals(""))
				tmpSP.put("SUBACCOUNT_OID", subAccOid);

			if (isinMicOid != null && !isinMicOid.equals(""))
				tmpSP.put("ISINMIC_OID", isinMicOid);

			if (addDefOid != null && !addDefOid.equals(""))
				tmpSP.put("ADD_DEF_CODE_OID", addDefOid);

			tmpSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);

			tmpSP.put("GET_ALL_BALANCES", "");

			return ServiceExecuter.execute(tmpSP);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * 
	 * INSTRUCTION_GET_BALANCE servisini çağırır.
	 * 
	 * @param accOid
	 * @param subAccOid
	 * @param isinMicOid
	 * @param addDefOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getBalanceBySecType(String accOid, String subAccOid, String secClassCode) throws KSPException {
		SP tmpSP = new SP();

		try {
			tmpSP.put("ACCOUNT_OID", accOid);
			tmpSP.put("SUB_ACCOUNT_OID", subAccOid);
			tmpSP.put("SEC_CODE", secClassCode);
			tmpSP.put("GET_ALL_BALANCES", "");
			tmpSP.put("WITH_SEC_CLASS_CODE", "");

			tmpSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);

			return ServiceExecuter.execute(tmpSP);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * 
	 * SECURITIES_GET_DEFINED_ISIN_MIC servisini çağırır.
	 * 
	 * @param isinMicOid
	 * @return ISIN-MIC bilgilerini döndürür.
	 * @throws KSPException
	 */
	public static SP getIsinMicFromOid(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * YB_CREATE_OR_CANCEL_BLOCKAGE servisini çağırır.
	 * 
	 * @param isinMicOid
	 * @param mbrOid
	 * @param accOid
	 * @param addDefOid
	 * @param balance
	 * @param messageOid
	 * @param orderIndex
	 * @param blockageType
	 * @throws KSPException
	 */
	public static void createOrCancelInvBlockage(String isinMicOid, String mbrOid, String accOid, String addDefOid,
			String balance, String messageOid, String orderIndex, String blockageType,
			String userType, String msgType, String msgFunction, String secClassCode) throws KSPException {
		SP tmpSP = new SP();

		try {
			tmpSP.put("MESSAGE_OID", messageOid);
			tmpSP.put("ORDER_INDEX", orderIndex);
			tmpSP.put("BLOCKAGE_TYPE", blockageType);
			tmpSP.put("ISIN_MIC_OID", isinMicOid);
			tmpSP.put("MBR_OID", mbrOid);
			tmpSP.put("ACC_OID", accOid);
			tmpSP.put("ADD_DEF_OID", addDefOid);
			tmpSP.put("AMOUNT", balance);
			tmpSP.put("USER_TYPE", userType);
			tmpSP.put("MSG_TYPE", msgType);
			tmpSP.put("MSG_FUNCTION", msgFunction);
			tmpSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			tmpSP.put("SEC_CLASS_CODE", secClassCode);

			tmpSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			ServiceExecuter.execute(tmpSP);

			tmpSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			ServiceExecuter.execute(tmpSP);

			tmpSP.setServiceName(MksServiceEnum.YB_CREATE_OR_CANCEL_BLOCKAGE);

			ServiceExecuter.executeInNewTx(tmpSP);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

	/**
	 * 
	 * SECURITIES_VALIDATE_ISIN_MIC servisini çağırır.
	 * 
	 * @param mic
	 * @param isin
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @return
	 * @throws KSPException
	 */
	public static String validateIsinMic(String mic, String isin, String userType, String msgType, String msgFunction) throws KSPException {
		SP tmpSP = new SP();

		try {
			tmpSP.put("MIC", mic);
			tmpSP.put("ISIN", isin);
			tmpSP.put("USER_TYPE", userType);
			tmpSP.put("MSG_TYPE", msgType);
			tmpSP.put("MSG_FUNCTION", msgFunction);
			tmpSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);

			return ServiceExecuter.execute(tmpSP).getAsString("ISIN_MIC_OID");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static String validateAddDefCode(String userType, String msgType, String msgFunction, String addDefCode, String senderReceiver,
			String mbrOid) throws KSPException {
		SP tmpSP = new SP();

		// Ektanım kontrolleri
		tmpSP.put("ADD_DEF_CODE", addDefCode);
		tmpSP.put("USER_TYPE", userType);
		tmpSP.put("MSG_TYPE", msgType);
		tmpSP.put("MSG_FUNCTION", msgFunction);
		tmpSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
		tmpSP.put("SENDER_RECEIVER", senderReceiver);
		tmpSP.put("MBR_OID", mbrOid);

		return ServiceExecuter.execute(tmpSP).getAsString("ADD_DEF_CODE_OID");

	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_DEFINED_USER servisini çağırır.
	 * 
	 * @param sender
	 * @return
	 * @throws KSPException
	 */
	public static String getDefinedUser(String sender) throws KSPException {
		SP tmpSP = new SP();

		try {
			tmpSP.put("USER_CODE", sender);
			tmpSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);

			return ServiceExecuter.execute(tmpSP).getAsString("USER_TYPE");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * 
	 * ACCOUNT_GET_INVESTOR_BY_REGNO servisini çağırır.
	 * 
	 * @param invRegNo
	 * @return
	 * @throws KSPException
	 */
	public static String getInvestorByRegNo(String invRegNo) throws KSPException {
		SP tmpSP = new SP();
		String invOid = null;
		try {
			tmpSP.put("INV_STAT", KSPConstants.AKTIF);
			tmpSP.put("CRI_REG_NO", invRegNo);
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			SP spInv = ServiceExecuter.execute(tmpSP);

			if (spInv.existsKey("INV_OID"))
				invOid = spInv.getAsString("INV_OID");
			else {
				tmpSP.put("INV_STAT", KSPConstants.INVESTOR_BANNED);
				spInv = ServiceExecuter.execute(tmpSP);
				if (spInv.existsKey("INV_OID"))
					invOid = spInv.getAsString("INV_OID");
			}
			return invOid;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static String getInvestorByRegNo(String invRegNo, String invStat) throws KSPException {
		SP tmpSP = new SP();
		String invOid = null;
		try {
			tmpSP.put("INV_STAT", invStat);
			tmpSP.put("CRI_REG_NO", invRegNo);
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			SP spInv = ServiceExecuter.execute(tmpSP);

			if (spInv.existsKey("INV_OID")) {
				if (spInv.existsKey("INV_STAT") &&
						!(KSPConstants.AKTIF.equals(spInv.getAsString("INV_STAT")) ||
								KSPConstants.INVESTOR_BANNED.equals((spInv.getAsString("INV_STAT")))))
					throw new KSPException(ErrorConstants.PR001_errorCode, "Sicil aktif ya da yasaklı olabilir.");

				invOid = spInv.getAsString("INV_OID");
			}

			return invOid;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static SP call_ACCOUNT_GET_MEMBER(String mbrId, String mbrOid) throws KSPException {
		SP temp = new SP();
		temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		if (StringUtils.isNotEmpty(mbrId))
			temp.put("MEMBER_ID", mbrId);
		else if (StringUtils.isNotEmpty(mbrOid))
			temp.put("OID", mbrOid);
		
		return ServiceExecuter.execute(temp);
	}

	/**
	 * 
	 * GET_SUBACCOUNT_FROM_CODE servisini çağırır.
	 * 
	 * @param subAccCode
	 * @return
	 * @throws KSPException
	 */
	public static String getSubAccFromCode(String subAccCode) throws KSPException {
		SP tmpSP = new SP();

		try {
			tmpSP.put("subAccCode", subAccCode);
			tmpSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);

			return ServiceExecuter.execute(tmpSP).getAsString("subAccOid");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * 
	 * ACCOUNT_GET_INVESTOR_BY_OID servisini çağırır.
	 * 
	 * @param invOid
	 * @return
	 * @throws KSPException
	 */
	public static String getInvestorByOid(String invOid) throws KSPException {
		SP tmpSP = new SP();
		SP spInvestor;
		try {
			tmpSP.put("OID", invOid);
			tmpSP.put("INV_STAT", KSPConstants.AKTIF);
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
			spInvestor = ServiceExecuter.execute(tmpSP);
			if (!spInvestor.existsKey("REG_NO")) {
				tmpSP.put("INV_STAT", KSPConstants.INVESTOR_BANNED);
				spInvestor = ServiceExecuter.execute(tmpSP);
			}
			return spInvestor.getAsString("REG_NO");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_MESSAGE servisini çağırır.
	 * 
	 * @param msgOid
	 * @return Mesaj Id'si döndürür.
	 * @throws KSPException
	 */
	private static final String getMsgIdFromOid(String msgOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("MESSAGE_OID", msgOid);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MESSAGE_ID"))
			return spOut.getAsString("MESSAGE_ID");
		return null;
	}

	/**
	 * 
	 * ACCOUNT_GET_MBR_ACCNO servisini çağırır.
	 * 
	 * @param mbrId
	 * @param accOid
	 * @return
	 * @throws KSPException
	 */
	private static final String getMbrAccNo(String mbrId, String accOid) throws KSPException {
		SP tmpSP = new SP();

		try {
			tmpSP.put("MEMBER_ID", mbrId);
			tmpSP.put("ACC_OID", accOid);

			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);

			SP spOut = ServiceExecuter.execute(tmpSP);
			if (spOut.existsKey("ACC_NO"))
				return spOut.getAsString("ACC_NO");

			return null;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}



	/**
	 * 
	 * SECURITIES_GET_ADDITIONAL_DEF servisini çağırır.
	 * 
	 * @param addDefOid
	 * @return
	 * @throws KSPException
	 */
	private static final SP getSpAddDefCode(String addDefOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		spIn.put("ADD_DEF_OID", addDefOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * SECURITIES_GET_ADDITIONAL_DEF servisini çağırır.
	 * 
	 * @param addDefOid
	 * @return
	 * @throws KSPException
	 */
	public static String getAddDefCode(String addDefOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		spIn.put("ADD_DEF_OID", addDefOid);
		SP spOut = ServiceExecuter.execute(spIn);

		if (spOut.existsKey("ADD_DEF_CODE"))
			return spOut.getAsString("ADD_DEF_CODE");
		return null;
	}

	/**
	 * <b>Servis adi: </b>YB_GET_ALL_AUTO_BLK <br>
	 * <b>Amac: </b>Investor autoblokajlarini doner. <br>
	 * <b>Spec: </b> <br>
	 * <b>Input: </b>SP(REGISTRY_NO,BLOCKAGE_TYPE) <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>SP(BLOCKAGE_CLASS , RELATED_MSG_ID , BLOCKAGE_TYPE",MBR_ID ,MBR_TITLE,MBR_ACC_NO,DET_CLASS_CODE,MIC,ISIN,IVR_CODE,ADD_DEF_CODE, ADD_DEF_DESC,AMOUNT,BLK_START_DATE,BLK_END_DATE)</li>
	 * </ul>
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.YB_GET_ALL_AUTO_BLK)
	public SP getAutoBlockageOrdersService(SP spin) throws KSPException {

		String invRegNo = spin.getAsString(PARAM_KEY_REGISTRY_NO);
		String blockageType = spin.getAsString(PARAM_KEY_BLOCKAGE_TYPE);

		return getAutoBlockageOrders(invRegNo, blockageType);
	}

	@SuppressWarnings("unchecked")
	public static SP getAutoBlockageOrders(String invRegNo, String blockageType) throws KSPException {
		SP spOut = new SP();

		try {
			Session session = HibernateUtil.getSession();

			List<String> blockageTypeList = new ArrayList<>();
			if (blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)) {
				blockageTypeList.add(YBConstants.INVESTOR_BLOCKAGE_CREATE);
				blockageTypeList.add(YBConstants.INVESTOR_BLOCKAGE_AUTO_CREATE);
			}
			else {
				blockageTypeList.add(YBConstants.INVESTOR_BLOCKAGE_CANCEL);
				blockageTypeList.add(YBConstants.INVESTOR_BLOCKAGE_AUTO_CANCEL);
			}

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ab from AutoBlockage as ab 					 ");
			queryBuilder.append(" where ab.invOid = :investorOid 					 ");
			queryBuilder.append("   and ab.blockageType in (:typeList) 				 ");
			queryBuilder.append("   and ab.status = :status 						 ");
			queryBuilder.append("   and ab.blkEndDate >= to_date(:today, 'yyyymmdd') ");
			
			Query<AutoBlockage> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_INVESTOR_OID	 , getInvestorByRegNo(invRegNo));
			query.setParameter(QUERY_PARAM_TODAY		 , new MKKDateTime(true).toString());
			query.setParameter(QUERY_PARAM_STATUS		 , KSPConstants.AKTIF);
			query.setParameterList(QUERY_PARAM_TYPE_LIST , blockageTypeList);

			List<AutoBlockage> list = query.list();
			
			SP tmpSP = null;
			String relatedMsgId = "";
			String mbrId 		= "";
			String mbrTitle 	= "";
			String mbrAccNo 	= "";
			String detClassCode = "";
			String detClassDesc = "";
			String mic 			= "";
			String isin 		= "";
			String ivrCode 		= "";
			String addDefCode 	= "";
			String addDefDesc 	= "";
			String amount 		= "";
			String exchCode 	= "";
			String groupCode 	= "";
			String aloMkk		= "";
			String issuerMbrOid		= "";
			
			for (int i = 0; i < list.size(); i++) {
				AutoBlockage ab = list.get(i);

				if (ab.getMsgOid() != null)
					relatedMsgId = getMsgIdFromOid(ab.getMsgOid());

				if (ab.getMbrOid() != null) {
					tmpSP = call_ACCOUNT_GET_MEMBER("", ab.getMbrOid());
					mbrId    = tmpSP.getAsStringNotFound(PARAM_KEY_MBR_ID);
					mbrTitle = tmpSP.getAsStringNotFound(PARAM_KEY_MBR_TITLE);	

					if (ab.getAccOid() != null)
						mbrAccNo = getMbrAccNo(mbrId, ab.getAccOid());
				}

				if (ab.getDetClassCode() != null) {
					detClassCode = ab.getDetClassCode();
					
					SP secClassSP = new SP();
					secClassSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
					secClassSP.put(PARAM_KEY_SEC_CLASS_CODE, detClassCode);
					detClassDesc = ServiceExecuter.execute(secClassSP).getAsStringNotFound(PARAM_KEY_SEC_CLASS_DESC);
				}

				if (ab.getIsinMicOid() != null) {
					tmpSP 		 = getIsinMicFromOid(ab.getIsinMicOid());
					mic 		 = tmpSP.getAsString(PARAM_KEY_MIC);
					isin 	 	 = tmpSP.getAsString(PARAM_KEY_ISIN);
					exchCode 	 = tmpSP.getAsString(PARAM_KEY_EXCH_CODE);
					groupCode 	 = tmpSP.getAsString(PARAM_KEY_GROUP_CODE);
					aloMkk 		 = tmpSP.getAsString(PARAM_KEY_ALOMKK);
					issuerMbrOid = tmpSP.getAsString(PARAM_KEY_ISSUER_MBR_OID);
					ivrCode 	 = call_ACCOUNT_GET_MEMBER("", issuerMbrOid).getAsStringNotFound(PARAM_KEY_MBR_IVR_CODE);
					
					if (StringUtils.isEmpty(detClassCode)) {
						SP secClassSP = getSecClassByIsin(tmpSP.getAsString(PARAM_KEY_ISIN));
						detClassCode = secClassSP.getAsStringNotFound(PARAM_KEY_SEC_CLASS_CODE);
						detClassDesc = secClassSP.getAsStringNotFound(PARAM_KEY_SEC_CLASS_DESC);
					}
				}

				if (ab.getAddDefCodeOid() != null) {
					tmpSP = getSpAddDefCode(ab.getAddDefCodeOid());
					addDefCode = tmpSP.getAsString(PARAM_KEY_ADD_DEF_CODE);
					addDefDesc = tmpSP.getAsString(PARAM_KEY_ADD_DEF_DESC);
				}

				if (ab.getAmount() != null)
					amount = ab.getAmount().toString();
				
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_BLOCKAGE_CLASS	, ab.getBlockageClass().toString());
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_RELATED_MSG_ID	, relatedMsgId);
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_BLOCKAGE_TYPE	, ab.getBlockageType());
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_MBR_ID			, mbrId);
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_MBR_TITLE		, mbrTitle);
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_MBR_ACC_NO		, mbrAccNo);
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_DET_CLASS_CODE	, detClassCode);
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_DET_CLASS_DESC	, detClassDesc);
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_MIC			, mic);
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_ISIN			, isin);
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_IVR_CODE		, ivrCode);
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_EXCH_CODE		, exchCode);
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_GROUP_CODE		, groupCode);
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_ADD_DEF_CODE	, addDefCode);
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_ADD_DEF_DESC	, addDefDesc);
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_AMOUNT			, amount);
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_BLK_START_DATE	, ab.getBlkStartDate());
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_BLK_END_DATE	, ab.getBlkEndDate());
				spOut.put(PARAM_KEY_AUTO_BLOCKAGES, i, PARAM_KEY_ALOMKK			, aloMkk);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * Account modulundeki SERVICE_ACCOUNT_VALIDATE_ACCOUNT_BY_REG_NO servisini cagirirarak, sicil numarasi, uye kodu ve hesap numarasinin tutarliligini sinar.
	 * 
	 * @param mbrId Uye kodu
	 * @param accNo Hesap numarasi
	 * @param invRegNo Yatirimcinin sicil numarasi
	 * @return Belirtilen uyenin, belirtilen hesabi ilgili sicile aitse true aksi durumda false dondurur.
	 */
	public static boolean validateAccountByRegNo(String mbrId, String accNo, String invRegNo) throws KSPException {
		SP spIn = new SP();

		spIn.setServiceName(MksServiceEnum.VALIDATE_ACCOUNT_BY_REG_NO);
		spIn.put("MBR_ID", mbrId);
		spIn.put("ACC_NO", accNo);
		spIn.put("REG_NO", invRegNo);

		SP spOut = ServiceExecuter.execute(spIn);

		String result = spOut.getAsString("RESULT");
		return "TRUE".equals(result);
	}

	public static SP validateAccount(String memberId, String accountNo, String userType, String msgType, String msgFunc, String sendReceive)
			throws KSPException {
		SP accountSP = new SP();
		accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
		accountSP.put("MEMBER_ID", memberId);
		accountSP.put("ACC_NO", accountNo);
		accountSP.put("USER_TYPE", userType);
		accountSP.put("MSG_TYPE", msgType);
		accountSP.put("MSG_FUNCTION", msgFunc);
		accountSP.put("SEND_OR_RECEIVE", sendReceive);
		SP accountOutSP = ServiceExecuter.execute(accountSP);

		return accountOutSP;
	}

	/*
	 * 
	 * YB_AUTO_BLOCKAGE_BATCH_PROCESS
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.YB_AUTO_BLOCKAGE_BATCH_PROCESS)
	public SP autoBlockageBatchProcess(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			int dateCountParam = Integer.parseInt(CacheUtil.getGeneralParamValue("YB24_DATE_COUNT", "7"));
			String opDate      = spin.existsAndNotBlank("DATE") ?  spin.getAsString("DATE") : new MKKDateTime(true).toString();
			
			MkkLogger.log(MkkLevel.INFO, "YB24 Batch started... opDate : " + opDate);
			
			List<String> blockageTypeList = new ArrayList<>();
			blockageTypeList.add(YBConstants.INVESTOR_BLOCKAGE_CREATE);
			blockageTypeList.add(YBConstants.INVESTOR_BLOCKAGE_AUTO_CREATE);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ab from AutoBlockage as ab ");
			queryBuilder.append(" where ab.status = :status");
			queryBuilder.append("   and ab.blockageType in (:typeParams) ");
			queryBuilder.append("   and ab.blkStartDate <= to_date(:date,    'yyyymmdd') ");
			queryBuilder.append("   and ab.blkStartDate >= to_date(:minDate, 'yyyymmdd') ");
			
			Query<AutoBlockage> query = session.createQuery(queryBuilder.toString());
			query.setParameter("date"   , opDate);
			query.setParameter("status" , KSPConstants.AKTIF);
			query.setParameter("minDate", MKKDateTimeUtil.addDays(-dateCountParam).toString()); // Default last 7 days
			query.setParameterList("typeParams", blockageTypeList);
			
			List<AutoBlockage> autoBlockageList = query.list();

			spin.put(KSPConstants.JOB_QUERY_SIZE, autoBlockageList.size());

			SP service = new SP();
			for (AutoBlockage autoBlockage : autoBlockageList) {
				try {
					service.clear();
					service.put("MESSAGE_OID"  , autoBlockage.getMsgOid());
					service.put("BLOCKAGE_TYPE", autoBlockage.getBlockageType());
					service.setServiceName(MksServiceEnum.YB_CRE_OR_CNCL_AUTO_BLK_INS);
					ServiceExecuter.executeInNewTx(service);
					
					autoBlockage.setStatus(KSPConstants.PASIF);
					session.saveOrUpdate(autoBlockage);
				}
				catch (KSPException e1) {
					MkkLogger.log(MkkLevel.FATAL, "Error occured while processing autoBlokage. autoBlockageMsgOid: " +  autoBlockage.getMsgOid(), e1);
				}
				
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	public static int spBalanceCollector(SP newSpin, SP spin, int row, int index) throws KSPException {
		String key = "BALANCE";
		try {
			Session session = HibernateUtil.getSession();
			Member member = null;
			SubAccount subAccount = null;
			IsinsMic isinMic = null;
			SecAdditionalDef addDefCode = null;
			ConcurrentHashMap<String, String> map = spin.getRow(key, row);
			for (Entry<String, String> entry : map.entrySet()) {
				newSpin.put(key, index, entry.getKey(), entry.getValue());
			}
			member = CacheHelper.getCacheByOid(map.get("MEMBER_ID_OID"), Member.class);
			newSpin.put(key, index, "MEMBER_ID", member != null ? member.getMbrId() : "");
			newSpin.put(key, index, "ACCOUNT_NO", getMbrAccNo(member != null ? member.getMbrId() : null, map.get("ACCOUNT_OID")));
			subAccount = CacheHelper.getCacheByOid(map.get("SUBACCOUNT_OID"), SubAccount.class);
			newSpin.put(key, index, "SUBACCOUNT_NO", subAccount != null ? subAccount.getSubAccCode() : "");
			isinMic = session.get(IsinsMic.class, map.get("ISIN_MIC_OID"));
			newSpin.put(key, index, "ISIN", isinMic != null ? isinMic.getIsin().getIsin() : "");
			addDefCode = CacheHelper.getCacheByOid(map.get("ADD_DEF_CODE_OID"), SecAdditionalDef.class);
			newSpin.put(key, index, "ADD_DEF_CODE", addDefCode != null ? addDefCode.getAddDefCode() : "");
			index++;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return index;
	}
	
}