package tr.com.mkk.ksp.sdd.internal;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.sdd.orm.IiSecDefault;
import tr.com.mkk.ksp.sdd.orm.SecDefaultContract;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Temerrut Modulunde kullanilan servis
 * 
 * @author merden
 * @exauthor kgungor
 */
@Component(name = MksComponent.SDD)
public class SddUtil implements KSPConstants {

	/**
	 * SDD_GET_INV_SEC_DEFAULTS Hak Kullanımları tarafından kullanılan Temerrüt bilgilerini vermek için yazılmış bir servisidir. input : ISIN_MIC_OID,SETTLEMENT_DATE,ADD_DEF_CODE_OID output :
	 * ACC_OID,AMOUNT,SEC_DEFAULT_STAT(D,C),MEMBER_OID,INST_ID_OID, ADD_DEF_CODE_OID
	 * 
	 * @param add_def_Code_oid ektanım optional
	 * @param isinmic_oid
	 * @param settelement_date takas_tarihi Bu servis mikatarı 0"dan büyük olan temrrüt kayıtlarını (ii_Sec_Default tablosunu) objid ile birlikte döner.
	 */
	@MksService(serviceName = MksServiceEnum.SDD_GET_INV_SEC_DEFAULTS)
	public SP getInvSecDef(SP spBag) throws KSPException {

		Session session = null;
		SP oBag = new SP();
		try {
			session = HibernateUtil.getSession();

			String isinsMic = spBag.get("ISIN_MIC_OID").toString();
			String addDefOid = spBag.existsKey("ADD_DEF_CODE_OID") ? spBag.get("ADD_DEF_CODE_OID").toString() : "";

			String sSql = "select inst from Instruction as inst "
					+ " where inst.isinsMicOid  = :isinsMic"
					+ "   and (inst.instStat =:instStatBB or inst.instStat =:instStatBH or inst.instStat =:instStatBK )"
					+ "   and (inst.instCodeOid =:HTEMAOid  "
					+ "		OR inst.instCodeOid =:HTEMBOid  "
					+ "		OR inst.instCodeOid =:SKTEAOid  "
					+ "		OR inst.instCodeOid =:SKTEBOid  )"
					+ "   and inst.vlEndDate >= to_date(:today,'YYYYMMDD') ";
			if (addDefOid.length() > 0)
				sSql += " and inst.addDefCodeOid = :addDefCodeOid";
			Query<Instruction> query = session.createQuery(sSql);

			if (addDefOid.length() > 0)
				query.setParameter("addDefCodeOid", addDefOid);

			query.setParameter("today", new MKKDateTime(true).toDateString());
			query.setParameter("isinsMic", isinsMic);
			query.setParameter("instStatBB", KSPConstants.BAKIYE_BEKLEYEN);
			query.setParameter("instStatBH", KSPConstants.BAKIYE_HAZIR);
			query.setParameter("instStatBK", KSPConstants.BEKLEYEN);
			query.setParameter("HTEMAOid", SddUtil.findInstructionCodeOid(KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI));
			query.setParameter("HTEMBOid", SddUtil.findInstructionCodeOid(KSPConstants.AK_TEMHES_TEMERRUT_BORCU));
			query.setParameter("SKTEAOid", SddUtil.findInstructionCodeOid(KSPConstants.SAKLAMACI_KURUM_ARACI_KURUMDAN_TEMERRUT_ALACAKLI));
			query.setParameter("SKTEBOid", SddUtil.findInstructionCodeOid(KSPConstants.SAKLAMACI_KURUM_ARACI_KURUMA_TEMERRUT_BORCLU));

			List<Instruction> list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				Instruction inst = list.get(i);
				oBag.put("LIST", i, "OBJID", inst.getObjid());
				oBag.put("LIST", i, "ACC_OID", inst.getAccountByFromCsdAccIdOid());
				oBag.put("LIST", i, "AMOUNT", inst.getRemainder().toString());
				oBag.put("LIST", i, "MEMBER_OID", inst.getMemberByFromMbrIdOid());
				oBag.put("LIST", i, "INST_ID_OID", inst.getInstId());
				oBag.put("LIST", i, "ADD_DEF_CODE_OID", inst.getAddDefCodeOid());
				HibernateUtil.evict(inst);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		} // finally
		return oBag;
	}

	/**
	 * SDD_SET_INV_SEC_DEFAULTS Hak Kullanımları tarafından kullanılan Temerrüt miktarını artırıp azaltmak için yazılmış bir servisidir. input : INSTOID, AMOUNT
	 * 
	 * @OBJID INSTRUCTION"deki objid
	 * @ISIN_MIC_OID **INSTRUCTION"daki tablosundaki kayıttan farklı olabilir
	 * @ADD_DEF_CODE_OID **INSTRUCTION"daki tablosundaki kayıttan farklı olabilir
	 * @BALANCE miktar String aradaki fark kadar +,- olabilir.
	 * 
	 *          INSTRUCTION tablosuna ınstoid"li talimat iptal edilir özellikleri iptal dilenle aynı olan amountu yeni amount olan bir talimat yaratılacaktır. Eger talimat ATETB ise instructions
	 *          tablosu güncellenecektir.
	 * 
	 **/

	@MksService(serviceName = MksServiceEnum.SDD_SET_INV_SEC_DEFAULTS)
	public SP setInvSecDef(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			String instOid = "";
			session = HibernateUtil.getSession();
			Instruction inst = session.get(Instruction.class, spIn.getAsString("OBJID"));
			Instruction cancelInstruction = session.get(Instruction.class, spIn.getAsString("OBJID"));
			String cancelInstStat = cancelInstruction.getInstStat();
			MKKDateTime cancelInstVlStartDate;
			MKKDateTime cancelInstVlEndDate;
			String calcelInstVlStartTime = "";
			String calcelInstVlEndTime = "";
			if (cancelInstruction.getVlStartDate() == null)
				cancelInstVlStartDate = new MKKDateTime(true);
			else
				cancelInstVlStartDate = new MKKDateTime(cancelInstruction.getVlStartDate());
			if (MKKDateTimeUtil.isBeforeDate(cancelInstVlStartDate, new MKKDateTime(true)))
				cancelInstVlStartDate = new MKKDateTime(true);

			if (cancelInstruction.getVlEndDate() == null)
				cancelInstVlEndDate = new MKKDateTime(true);
			else
				cancelInstVlEndDate = new MKKDateTime(cancelInstruction.getVlEndDate());
			if (MKKDateTimeUtil.isBeforeDate(cancelInstVlEndDate, new MKKDateTime(true)))
				cancelInstVlEndDate = new MKKDateTime(true);

			if (cancelInstruction.getVlStartTime() != null)
				calcelInstVlStartTime = cancelInstruction.getVlStartTime();
			if (cancelInstruction.getVlEndTime() != null)
				calcelInstVlEndTime = cancelInstruction.getVlEndTime().toString();
			if (MKKDateTimeUtil.isEqualsDate((cancelInstVlStartDate), cancelInstVlEndDate) && cancelInstruction.getVlStartTime() != null
					&& cancelInstruction.getVlEndTime() != null) {
				if (MKKDateTimeUtil.isBeforeTime(new MKKDateTime(calcelInstVlEndTime), new MKKDateTime(calcelInstVlStartTime))) {
					// OR10 E912_errorCode hatası için
					String tmp = calcelInstVlEndTime;
					calcelInstVlEndTime = calcelInstVlStartTime;
					calcelInstVlStartTime = tmp;
				}
			}

			String sIsinMicOid = cancelInstruction.getIsinsMicOid();
			if (spIn.existsKey("ISIN_MIC_OID"))
				sIsinMicOid = spIn.getAsString("ISIN_MIC_OID");
			String sAddDefCodeOid = cancelInstruction.getAddDefCodeOid();
			if (spIn.existsKey("ADD_DEF_CODE_OID"))
				sAddDefCodeOid = spIn.getAsString("ADD_DEF_CODE_OID");

			if ((inst.getIsinsMicOid().equals(spIn.getAsString("ISIN_MIC_OID")))// Aynı
																				// isin
																				// için
					&& (inst.getAddDefCodeOid().equals(sAddDefCodeOid))) // Aynı
																			// ektanım
																			// için
																			// ek
																			// tanım
																			// SP"de
																			// var
																			// ise
																			// tabii
			// Var olan Talimat mı yoksa Yeni mi
			{
				SddUtil.cancelInstruction(cancelInstruction.getObjid(), KSPConstants.KALAN_IPTAL, inst.getMsgIdOid());
				if (new BigDecimal(spIn.getAsString("BALANCE")).signum() != 0) {
					// Balance 0"dan büyükse yeni talimat yaratılır. Bilinmeyen
					// Paylar 10.10.2005
					instOid = SddUtil.createInstruction(SddUtil.getTalimatID(),
							cancelInstruction.getInstSeqNo(),
							cancelInstruction.getInstCodeOid(),
							cancelInstruction.getAddDefCodeOid(),
							cancelInstruction.getRemainder().add(new BigDecimal(spIn.getAsString("BALANCE"))),
							cancelInstVlStartDate.toString(),
							calcelInstVlStartTime,
							cancelInstruction.getMemberByFromMbrIdOid(),
							cancelInstruction.getMemberByToMbrIdOid(),
							cancelInstruction.getAccountByFromCsdAccIdOid(),
							cancelInstruction.getAccountByToCsdAccIdOid(),
							cancelInstruction.getIsinsMicOid(),
							cancelInstruction.getSubAccountByFromSubAccCodeOid(),
							cancelInstruction.getSubAccountByToSubAccCodeOid(),
							String.valueOf(cancelInstruction.getMsgSeqNo()),
							cancelInstruction.getMsgIdOid(),
							cancelInstruction.getInstDate(),
							cancelInstVlEndDate.toString(), calcelInstVlEndTime,
							(cancelInstruction.getPriority() == null ? "" : cancelInstruction.getPriority().toString()),
							cancelInstStat,
							(cancelInstruction.getPieced() == null ? "" : cancelInstruction.getPieced()));
				}
			}
			else {// Yeni Talimat oluşturulmaktadır.
				instOid = SddUtil.createInstruction(SddUtil.getTalimatID(),
						cancelInstruction.getInstSeqNo(),
						cancelInstruction.getInstCodeOid(),
						sAddDefCodeOid,
						new BigDecimal(spIn.getAsString("BALANCE")),
						cancelInstVlStartDate.toString(),
						calcelInstVlStartTime,
						cancelInstruction.getMemberByFromMbrIdOid(),
						cancelInstruction.getMemberByToMbrIdOid(),
						cancelInstruction.getAccountByFromCsdAccIdOid(),
						cancelInstruction.getAccountByToCsdAccIdOid(),
						sIsinMicOid,
						cancelInstruction.getSubAccountByFromSubAccCodeOid(),
						cancelInstruction.getSubAccountByToSubAccCodeOid(),
						String.valueOf(cancelInstruction.getMsgSeqNo()),
						cancelInstruction.getMsgIdOid(),
						cancelInstruction.getInstDate(),
						cancelInstVlEndDate.toString(), calcelInstVlEndTime,
						(cancelInstruction.getPriority() == null ? "" : cancelInstruction.getPriority().toString()),
						cancelInstStat,
						(cancelInstruction.getPieced() == null ? "" : cancelInstruction.getPieced()));
			}

			session.flush();

			spOut.put("INST_OID", instOid);
			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		} // finally
		return null;
	}// setInvSecDef service

	/**
	 * ACCESS_CONTROL_GET_DEFINED_USER servisini çağırır.
	 * 
	 * @param userCode
	 * @return
	 * @throws KSPException
	 */
	public static String getUserType(String userCode) throws KSPException {
		SP tmpSP = new SP();

		tmpSP.put("USER_CODE", userCode);
		tmpSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		return ServiceExecuter.execute(tmpSP).getAsString("USER_TYPE");
	}

	/**
	 * 
	 * ACCOUNT_VALIDATE_MEMBER servisini çağırır.
	 * 
	 * @param userType
	 * @param memberID
	 * @param msgType
	 * @param msgFunction
	 * @param MicCode
	 * @param SendReceive
	 * @return
	 * @throws KSPException
	 */
	public static String validateMember(String userType, String memberID, String msgType, String msgFunction, String MicCode, String SendReceive)
			throws KSPException {
		SP tmpSP = new SP();

		// Üye Geçerlilik kontrolleri
		tmpSP.put("MEMBER_ID", memberID);
		tmpSP.put("USER_TYPE", userType);
		tmpSP.put("MSG_TYPE", msgType);
		tmpSP.put("MSG_FUNCTION", msgFunction);
		tmpSP.put("SEND_OR_RECEIVE", SendReceive);
		tmpSP.put("MIC_CODE", MicCode);
		tmpSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);

		return ServiceExecuter.execute(tmpSP).getAsString("MBR_OID");

	}

	/**
	 * 
	 * PARAMETER_GET_TRADE_TRANS_PARAM servisini çağırır.
	 * 
	 * @return
	 * @throws KSPException
	 */
	public static SP getTradeTransParam() throws KSPException {
		SP tmpSP = new SP();
		tmpSP.setServiceName(MksServiceEnum.PARAMETER_GET_TRADE_TRANS_PARAM);
		tmpSP.put("SETTLEMENT_TYPE", KSPConstants.SETTLEMENT_TYPE_NET);
		return ServiceExecuter.execute(tmpSP);
	}

	/**
	 * 
	 * ACCOUNT_GET_MBRACC_BY_CLASS servisini çağırır.
	 * 
	 * @param mbrOid
	 * @param accClass
	 * @return
	 * @throws KSPException
	 */
	public static String getMbrAccByClass(String mbrOid, String accClass) throws KSPException {
		SP tmpSP = new SP();
		tmpSP.put("MEMBER_OID", mbrOid);
		tmpSP.put("ACC_CLASS", accClass);
		tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
		SP spOut = ServiceExecuter.execute(tmpSP);
		if (spOut.existsKey("ACC_OID")) {
			return spOut.getAsString("ACC_OID");
		}
		else {
			throw new KSPException(ErrorConstants.U005_errorCode, " ***Uye bulunamadi mbrOid=" + mbrOid + ", turu=" + accClass + ". ***");
		}
	}// getMbrAccByClass

	/**
	 * 
	 * TakasBank OBJID'sini döndürür.
	 * 
	 * @return
	 * @throws KSPException
	 */
	public static String getMemberTakasbank() throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		spIn.put("MBR_TYPE_CODE", KSPConstants.TAKAS);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MBR_OID"))
			return spOut.getAsString("MBR_OID");
		return null;
	}

	/**
	 * 
	 * ACCOUNT_GET_ACCOUNT servisini çağırır.
	 * 
	 * @param mbrId
	 * @param accNo
	 * @return
	 * @throws KSPException
	 */
	public static SP getAccount(String mbrId, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_NO", accNo);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * ACCOUNT_GET_ACCOUNT servisini çağırır.
	 * 
	 * @param mbrIdOID
	 * @param accNo
	 * @return
	 * @throws KSPException
	 */
	public static SP getAccountByMbrIdOID(String mbrIdOID, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_OID", mbrIdOID);
		spIn.put("ACC_NO", accNo);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * ACCOUNT_GET_ACCOUNT servisini çağırır.
	 * 
	 * @param accOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getAccountByOid(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("OID", accOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * GET_SUBACCOUNT_FROM_CODE servisini çağırır.
	 * 
	 * @param subAccCode
	 * @return
	 * @throws KSPException
	 */
	public static String getSubAccountFromCode(String subAccCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		spIn.put("subAccCode", subAccCode);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("subAccOid"))
			return spOut.getAsString("subAccOid");
		return null;
	}

	/**
	 * 
	 * SECURITIES_VALIDATE_ISIN_MIC servisini çağırır.
	 * 
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @param micCode
	 * @param isinCode
	 * @return
	 * @throws KSPException
	 */
	public static String validateIsinMic(String userType, String msgType, String msgFunction, String micCode, String isinCode) throws KSPException {
		SP tmpSP = new SP();

		// ISIN-MIC kontrolleri
		tmpSP.put("MIC", micCode);
		tmpSP.put("ISIN", isinCode);
		tmpSP.put("USER_TYPE", userType);
		tmpSP.put("MSG_TYPE", msgType);
		tmpSP.put("MSG_FUNCTION", msgFunction);
		tmpSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		return ServiceExecuter.execute(tmpSP).getAsString("ISIN_MIC_OID");

	}

	/**
	 * 
	 * SECURITIES_VALIDATE_SEC_ADDEF servisini çağırır.
	 * 
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @param AddDefCode
	 * @return
	 * @throws KSPException
	 */
	public static String validateAddDefCode(String userType, String msgType, String msgFunction,
			String addDefCode, String senderReceiver, String mbrOid) throws KSPException {
		SP tmpSP = new SP();

		// Ektanım kontrolleri
		tmpSP.put("ADD_DEF_CODE", addDefCode);
		tmpSP.put("USER_TYPE", userType);
		tmpSP.put("MSG_TYPE", msgType);
		tmpSP.put("MSG_FUNCTION", msgFunction);
		tmpSP.put("SENDER_RECEIVER", senderReceiver);
		tmpSP.put("MBR_OID", mbrOid);
		tmpSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);

		return ServiceExecuter.execute(tmpSP).getAsString("ADD_DEF_CODE_OID");

	}

	/**
	 * 
	 * MKK_INST_FIND_INSTRUCTION servisini çağırır.
	 * 
	 * @param valorDate
	 * @param mbrOid
	 * @param isinMicOid
	 * @param instCodeOid
	 * @param addDefCodeOid
	 * @return
	 * @throws KSPException
	 */
	public static List findInstruction(String valorDate, String mbrOid, String isinMicOid, String instCode, String addDefCodeOid)
			throws KSPException {
		List resultList = new ArrayList();
		SP spIn = new SP();

		spIn.put("MKK_INST_DATE", valorDate);
		spIn.put("MKK_INST_MBR_ID_OID", mbrOid);
		spIn.put("MKK_INST_ISIN_MIC_OID", isinMicOid);
		spIn.put("MKK_RT_INST_CODE", instCode);
		spIn.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);

		spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_WITH_INSTDATE);
		SP spOut = ServiceExecuter.execute(spIn);
		int count = spOut.getSize("INST_TABLE");
		for (int i = 0; i < count; i++)
			resultList.add(spOut.getAsString("INST_TABLE", i, "INST_OID"));
		return resultList;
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
	 * MKK_INST_FIND_INST_BY_OID servisini çağırır.
	 * 
	 * @param instOid
	 * @return
	 * @throws KSPException
	 */
	public static SP findInstructionByOid(String instOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("MKK_INST_OID", instOid);
		spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_BY_OID);

		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * MKK_INST_FIND_INST_BY_OID servisini çağırır.
	 * 
	 * @param instOid
	 * @return
	 * @throws KSPException
	 */
	public static ArrayList findInstructionsForSDD(String instdate, String instCode, List instStat) throws KSPException {
		ArrayList resultList = new ArrayList();
		SP spIn = new SP();
		spIn.put("INST_DATE", instdate);
		spIn.put("INST_CODE", instCode);
		for (int i = 0; i < instStat.size(); i++) {
			spIn.put("INSTSTAT_TABLE", i, "INST_STAT", instStat.get(i).toString());
		}

		spIn.setServiceName(MksServiceEnum.INSTRUCTION_FIND_INSTRUCTIONS_FOR_SDD);

		SP spOut = ServiceExecuter.execute(spIn);

		for (int i = 0; i < spOut.getSize("TABLE"); i++)
			resultList.add(spOut.getAsString("TABLE", i, "INST_OID"));

		return resultList;
	}

	/**
	 * 
	 * MKK_INST_CANCEL_INSTRUCTION servisini çağırır.
	 * 
	 * @param instOid
	 * @param cancelType
	 * @param msgOid
	 * @throws KSPException
	 */
	public static void cancelInstruction(String instOid, String cancelType, String msgOid) throws KSPException {
		SP tmpSP = new SP();

		tmpSP.put("MKK_INST_CANCEL_OID", instOid);
		tmpSP.put("MKK_INST_CANCEL_TYPE", cancelType);
		tmpSP.put("MKK_INST_MSG_ID_OID", msgOid);
		tmpSP.setServiceName(MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION);

		ServiceExecuter.execute(tmpSP);
	}

	/**
	 * 
	 * MKK_INST_CREATE_INSTRUCTION servisini çağırır.
	 * 
	 * @param talimatId
	 * @param seqNo
	 * @param insCodeOid
	 * @param secAddDefOid
	 * @param amount
	 * @param startDate
	 * @param startTime
	 * @param fromMbrOid
	 * @param toMbrOid
	 * @param fromAccOid
	 * @param toAccOid
	 * @param isinMicOid
	 * @param fromSubAccOid
	 * @param toSubAccOid
	 * @param msgSeqNo
	 * @param msgOid
	 * @param sIsPieced "Y" veya "N"
	 * @return
	 * @throws KSPException
	 */
	public static String createInstruction(String talimatId, long seqNo, String insCodeOid, String secAddDefOid,
			BigDecimal amount, String startDate, String startTime, String fromMbrOid,
			String toMbrOid, String fromAccOid, String toAccOid, String isinMicOid,
			String fromSubAccOid, String toSubAccOid, String msgSeqNo, String msgOid,
			String instDate, String sEndDate, String sEndTime, String sPriority,
			String sInstStat, String sIsPieced)
					throws KSPException {
		try {
			String msgReceivedDate = "";
			SP spMessage = SddUtil.getMessage(msgOid);
			if (spMessage.existsAndNotBlank("RECEIVED_DATE"))
				msgReceivedDate = spMessage.getAsString("RECEIVED_DATE");
			else
				msgReceivedDate = (new MKKDateTime(true)).toString();

			MKKDateTime systime = new MKKDateTime(false);

			SP spIns = new SP();
			spIns.clear();
			spIns.put("MKK_INST_ID", talimatId);
			spIns.put("MKK_INST_SEQ_NO", String.valueOf(seqNo));
			spIns.put("MKK_INST_CODE_OID", insCodeOid);
			if (!"".equals(instDate))
				spIns.put("MKK_INST_DATE", instDate);
			else
				spIns.put("MKK_INST_DATE", msgReceivedDate);
			spIns.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);

			if (!"".equals(sInstStat))
				spIns.put("MKK_INST_STATUS", sInstStat);
			else
				spIns.put("MKK_INST_STATUS", KSPConstants.ILK_GIRIS);
			spIns.put("MKK_INST_TIME", systime.toString());
			spIns.put("MKK_INST_AMOUNT", amount);
			spIns.put("MKK_INST_REMAINDER", amount);
			spIns.put("MKK_INST_START_DATE", startDate);
			spIns.put("MKK_INST_START_TIME", startTime);
			if (!"".equals(sEndDate))
				spIns.put("MKK_INST_END_DATE", sEndDate);
			else
				spIns.put("MKK_INST_END_DATE", startDate);
			if (!"".equals(sEndTime))
				spIns.put("MKK_INST_END_TIME", sEndTime);
			else
				spIns.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);

			if (!"".equals(sIsPieced))
				spIns.put("MKK_INST_PIECED", sIsPieced);
			else
				spIns.put("MKK_INST_PIECED", "Y");

			if (!"".equals(sPriority))
				spIns.put("MKK_INST_PRIORITY", new BigDecimal(sPriority));
			else
				spIns.put("MKK_INST_PRIORITY", new BigDecimal("50"));
			spIns.put("MKK_INST_FROM_MEMBER_OID", fromMbrOid);
			spIns.put("MKK_INST_TO_MEMBER_OID", toMbrOid);
			spIns.put("MKK_INST_FROM_ACC_OID", fromAccOid);
			spIns.put("MKK_INST_TO_ACC_OID", toAccOid);
			spIns.put("MKK_INST_ISINMIC_OID", isinMicOid);
			spIns.put("MKK_INST_FROM_SUB_OID", fromSubAccOid);
			spIns.put("MKK_INST_TO_SUB_OID", toSubAccOid);
			spIns.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0"));
			spIns.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
			spIns.put("MKK_INST_MSG_ID_OID", msgOid);

			spIns.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

			return ServiceExecuter.execute(spIns).getAsString("MKK_INST_OID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * 
	 * SECURITIES_GET_MIC servisini çağırır.
	 * 
	 * @param mic
	 * @return
	 * @throws KSPException
	 */
	public static String getDefinedMic(String mic) throws KSPException {
		SP spIn = new SP();

		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
		spIn.put("MIC", mic);

		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MIC_OID"))
			return spOut.getAsString("MIC_OID");
		return null;
	}

	/**
	 * 
	 * ACCOUNT_GET_INVESTOR_BANN_DATE servisini çağırır.
	 * 
	 * @param mbrId
	 * @param accNo
	 * @return
	 * @throws KSPException
	 */
	public static SP getInvestorBanStartAndEndDate(String mbrId, String accNo) throws KSPException {
		SP tmpSP = new SP();

		tmpSP.put("MEMBER_ID", mbrId);
		tmpSP.put("ACC_NO", accNo);
		tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BANN_DATE);
		SP spOut = ServiceExecuter.execute(tmpSP);
		return spOut;
	}

	/**
	 * 
	 * ACCOUNT_IS_DORMANT servisini çağırır.
	 * 
	 * @param accOid
	 * @throws KSPException
	 */
	public static void isDormant(String accOid) throws KSPException {
		SP tmpSP = new SP();
		tmpSP.put("ACC_OID", accOid);
		tmpSP.setServiceName(MksServiceEnum.ACCOUNT_IS_DORMANT);
		ServiceExecuter.execute(tmpSP);
	}

	/**
	 * 
	 * INSTRUCTION_GET_BALANCE servisini çağırır.
	 * 
	 * @param accOid
	 * @param subAccOid
	 * @param isinMicOid
	 * @param addDefCodeOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getBalance(String accOid, String subAccOid, String isinMicOid, String addDefCodeOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);

		spIn.put("ACCOUNT_OID", accOid);
		spIn.put("SUBACCOUNT_OID", subAccOid);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		spIn.put("ADD_DEF_CODE_OID", addDefCodeOid);
		SP spOut = ServiceExecuter.execute(spIn);
		return spOut;
	}

	/**
	 * 
	 * Taliamat id üretir
	 * 
	 * @return
	 * @throws Exception
	 */
	public static String getTalimatID() throws Exception {
		try {
			// Take Talimat Id'si
			String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
			return talimatId;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * 
	 * SECURITIES_GET_DEFINED_XMARKET servisini çağırır.
	 * 
	 * @param xMarketCode
	 * @param xMarketOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getDefinedXMarket(String xMarketCode, String xMarketOid) throws KSPException {
		SP spIn = new SP();

		if (xMarketCode != null && !xMarketCode.equals(""))
			spIn.put("XMARKET_CODE", xMarketCode);

		if (xMarketOid != null && !xMarketOid.equals(""))
			spIn.put("XMARKET_OID", xMarketOid);

		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_XMARKET);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * ACCOUNT_VALIDATE_ACCOUNT servisini çağırır.
	 * 
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @param MemberID
	 * @param AccNo
	 * @param SendReceive
	 * @return
	 * @throws KSPException
	 */
	public static String validateAccount(String userType, String msgType, String msgFunction, String MemberID, String AccNo, String SendReceive)
			throws KSPException {
		SP tmpSP = new SP();

		// Ektanım kontrolleri
		tmpSP.put("MEMBER_ID", MemberID);
		tmpSP.put("ACC_NO", AccNo);
		tmpSP.put("USER_TYPE", userType);
		tmpSP.put("SEND_OR_RECEIVE", SendReceive);
		tmpSP.put("MSG_TYPE", msgType);
		tmpSP.put("MSG_FUNCTION", msgFunction);
		tmpSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);

		return ServiceExecuter.execute(tmpSP).getAsString("ACC_OID");

	}

	public static List<IiSecDefault> getIiSecDefaults(String secDefaultDate, String memberOid, String isinMicOid,
			String addDefCodeOid, String secDefaultStat, String settlementDate, String secType) throws KSPException {

		Session session = null;
		Query<IiSecDefault> query = null;
		try {

			session = HibernateUtil.getSession();

			String strQuery = "select iiSecDef from IiSecDefault iiSecDef "
					+ " where iiSecDef.member like :member "
					+ "   and iiSecDef.isinsMic like :isinMic "
					+ "   and iiSecDef.addDefCodeOid like :addDefCodeOid "
					+ "   and iiSecDef.secDefaultStat like :secDefaultStat "
					+ "	  and iiSecDef.secType = :secType ";

			if (!secDefaultDate.equals(""))
				strQuery += " and iiSecDef.secDefaultDate =to_date(:secDefaultDate,'YYYYMMDD')";

			if (!settlementDate.equals(""))
				strQuery += " and iiSecDef.settlementDate=to_date(:settlementDate,'YYYYMMDD')";

			query = session.createQuery(strQuery);

			query.setParameter("member", memberOid + "%");
			query.setParameter("isinMic", isinMicOid + "%");
			query.setParameter("addDefCodeOid", addDefCodeOid + "%");
			query.setParameter("secDefaultStat", secDefaultStat + "%");
			query.setParameter("secType", secType);

			if (!secDefaultDate.equals(""))
				query.setParameter("secDefaultDate", secDefaultDate);

			if (!settlementDate.equals(""))
				query.setParameter("settlementDate", settlementDate);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return query.list();
	}

	public static ArrayList getSecDefaultContracts(String secDefaultDate, String memberOid, String accountOid, String isinMicOid,
			String addDefCodeOid, String dcFlag, String settlementDate, String contractDate, String secType) throws KSPException {
		ArrayList secDefContractList = new ArrayList();
		Session session = null;
		Iterator iterator = null;
		try {
			session = HibernateUtil.getSession();

			String strQuery = "select secDefCon from SecDefaultContract secDefCon "
					+ " where secDefCon.member like :member "
					+ "   and secDefCon.isinMicOid like :isinMicOid "
					+ "   and secDefCon.secAdditionalDef like :secAdditionalDef "
					+ "   and secDefCon.account like :account "
					+ "   and secDefCon.dcFlag like :dcFlag "
					+ "   and secDefCon.secType like :secType ";

			if (!secDefaultDate.equals(""))
				strQuery += " and secDefCon.secDefaultDate=to_date(:secDefaultDate,'YYYYMMDD') ";
			if (!contractDate.equals(""))
				strQuery += " and secDefCon.contractDate=to_date(:contractDate,'YYYYMMDD') ";
			if (!settlementDate.equals(""))
				strQuery += " and secDefCon.settlementDate = to_date(:settlementDate,'YYYYMMDD') ";

			Query<?> query = session.createQuery(strQuery);

			query.setParameter("member", memberOid + "%");
			query.setParameter("isinMicOid", isinMicOid + "%");
			query.setParameter("secAdditionalDef", addDefCodeOid + "%");
			query.setParameter("account", accountOid + "%");
			query.setParameter("dcFlag", dcFlag + "%");
			query.setParameter("secType", secType + "%");

			if (!secDefaultDate.equals(""))
				query.setParameter("secDefaultDate", secDefaultDate);
			if (!settlementDate.equals(""))
				query.setParameter("settlementDate", settlementDate);
			if (!contractDate.equals(""))
				query.setParameter("contractDate", contractDate);

			iterator = query.iterate();

			while (iterator.hasNext()) {
				SecDefaultContract secDefContract = (SecDefaultContract) iterator.next();
				secDefContractList.add(secDefContract);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return secDefContractList;
	}

	/**
	 * Yapılan işlemleri bildirim sistemine iletir. Eğer paramtreler boş geçilmişse SP'de var olduğu kabul edilir.
	 * 
	 * @param spIn
	 * @param errorCode
	 * @param errorDetails
	 * @param orderIndex
	 * @param messageOid
	 * @param msgType
	 * @param senderMember
	 * @param purpose
	 * @param SenderReference
	 * @param LogNote
	 * @param newTxtt true for new Transaction
	 * @throws KSPException
	 */
	public static void makeNotification(SP spIn, String errorCode) throws KSPException {
		if (errorCode.length() > 0)
			spIn.put("ERROR_CODE", errorCode);
		else
			throw new IllegalArgumentException(errorCode);

		if (!spIn.existsKey("ORDER_INDEX"))
			spIn.put("ORDER_INDEX", "0");

		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);// "NOTIFICATION_MAKE_NOTIFICATION");
		ServiceExecuter.executeInNewTx(spIn);

	}

	/**
	 * CSV logu atan metot COMMON_LOG_CSV_OPERATIONS servisini çağırır. MESSAGE_OID, MSG_SEQ_NO, CSV_ROW, ERROR_CODE
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param csvRow
	 * @param errorCode
	 */
	public static void createCSVLog(String msgOid, String msgSeqNo, String csvRow, String errorCode, boolean bNewTx) throws KSPException {
		long nMsgSeqNo;
		nMsgSeqNo = Long.parseLong(msgSeqNo);
		if (nMsgSeqNo < 1)
			msgSeqNo = "1";

		MessageDetailUtil.createMessageDetail(msgOid, msgSeqNo, csvRow, errorCode, bNewTx);
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_MESSAGE servisini çağırır.
	 * 
	 * @param MESSAGE_OID
	 * @return SP RECEIVED_DATE ve digerlerini icermektedir.
	 * @throws KSPException talimat yaratırken inst_Date bilgisi sisitem saati yerine mesajın received date'i olarak güncellenirken bu servis cagrilacaktir.
	 */
	public static SP getMessage(String msgIdOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		spIn.put("MESSAGE_OID", msgIdOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * * @author kgungor Sec_default_Contract tablosunun amount miktari verilen miktar kadar azaltılır.
	 * 
	 * @param ObJid
	 * @return decreaseAmount
	 * @throws KSPException
	 */
	public static void decreaseSecDefaultContractAmount(String sObjid, String sDecreaseAmount) throws KSPException {
		// SELECT FOR UPDATE İLE AMOUNT AZALTILACAKTIR.
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			SecDefaultContract secDefaultContract = session.get(SecDefaultContract.class, sObjid);
			try {

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(secDefaultContract);
				session.refresh(secDefaultContract);

			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.INFO, "SEC_DEFAULT_CONTRACTS oid :" + secDefaultContract.getObjid() + " kayit kilitenemedi.");
				throw new KSPException(ErrorConstants.M080_errorCode, "Kayıt kilitleme hatası.");
			}
			BigDecimal oldAmount = secDefaultContract.getAmount();
			BigDecimal newAmount = new BigDecimal(sDecreaseAmount);
			newAmount = oldAmount.subtract(newAmount);
			secDefaultContract.setAmount(newAmount);
			session.update(secDefaultContract);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	} // decreaseIiSecDefaultAmount

	/**
	 * MESSAGES tablosundaki ORDER_COUNT sahasına kayıt atar
	 * 
	 * @param msgIdOid
	 * @param Count
	 * @return
	 * @throws KSPException
	 */
	public static void call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(String sMsgIdOid, String sOrderCOunt) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT);
		spIn.put("MESSAGE_OID", sMsgIdOid);
		spIn.put("ORDER_COUNT", sOrderCOunt);
		ServiceExecuter.execute(spIn);
	}

	public static SP getIsinsMicByIsinMic(String isin, String mic) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN", isin);
		spIn.put("MIC", mic);
		SP isinsMicsSP = ServiceExecuter.execute(spIn);
		if (isinsMicsSP.isEmpty()) {
			throw new KSPException(ErrorConstants.H001_errorCode, "");
		}

		return isinsMicsSP;
	}

	public static SP validate(SP spin) throws KSPException {
		SP spOut = new SP();
		try {

			// OR40
			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", spin.getAsString("ISIN"));
			securitySP.put("MIC", spin.getAsString("MIC"));
			securitySP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			securitySP.put("MSG_TYPE", KSPConstants.TEMERRUT);
			securitySP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
			try {
				securitySP = ServiceExecuter.execute(securitySP);
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.OR40_errorCode, "", new String[] { e.getCode(), e.getMessage() });
			}

			// OR42
			SP secAddDef = new SP();
			secAddDef.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			secAddDef.put("ADD_DEF_CODE", spin.get("ADD_DEF_CODE"));
			secAddDef.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			secAddDef.put("MSG_TYPE", spin.getAsString("TYPE"));
			secAddDef.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
			secAddDef.put("SENDER_RECEIVER", KSPConstants.SENDER);
			secAddDef.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
			secAddDef = ServiceExecuter.execute(secAddDef);

			// OR44
			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memberSP.put("MEMBER_ID", spin.getAsString("SENDER_MEMBER"));
			memberSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			memberSP.put("MSG_TYPE", spin.getAsString("TYPE"));
			memberSP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
			memberSP.put("SEND_OR_RECEIVE", "S");
			try {
				memberSP = ServiceExecuter.execute(memberSP);
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.OR44_errorCode, "OR44");
			}

			// OR46
			SP accSP = new SP();
			accSP.put("MEMBER_ID", spin.getAsString("SENDER_MEMBER"));
			accSP.put("ACC_NO", spin.getAsString("HESAP_NO"));
			accSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			accSP.put("SEND_OR_RECEIVE", "S");
			accSP.put("MSG_TYPE", spin.getAsString("TYPE"));
			accSP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
			accSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			try {
				accSP = ServiceExecuter.execute(accSP); // ACC_OID
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.OR46_errorCode, "", new String[] { e.getCode(), e.getMessage() });
			}

			spOut.put("ACC_OID", accSP.getAsString("ACC_OID"));
			spOut.put("ACC_NO", spin.getAsString("HESAP_NO"));
			spOut.put("MBR_ID", memberSP.getAsString("MBR_ID"));
			spOut.put("MBR_ID_OID", memberSP.getAsString("MBR_OID"));
			spOut.put("ADD_DEF_CODE", spin.get("ADD_DEF_CODE"));
			spOut.put("ADD_DEF_CODE_OID", secAddDef.getAsString("ADD_DEF_CODE_OID"));
			spOut.put("ISIN_MIC_OID", securitySP.getAsString("ISIN_MIC_OID"));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;

	}
	
	public static void callNotification(SP spin, String orderIndex,
			String errorCode, String errorDescription, boolean newTrans) throws KSPException {

		SP spNotification = new SP();

		spNotification
				.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		if (newTrans)
			ServiceExecuter.executeInNewTx(spNotification);
		else
			ServiceExecuter.execute(spNotification);
	}
}