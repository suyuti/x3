/*
 * Created on 06.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLOCKAGE_TX_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_TX_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXRC_EXSC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_ADDTL_DTLS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_PIECE_BLOCKAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_BIC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SENDER_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_UNIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TX_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_DATE;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.DVP)
public class SV122 {

	/**
	 * <b>Servis adi: </b>SV_WS_TAKASBANK_REALIZE_NASDAQ <br>
	 * <b>Amac: </b>SV22 SV GERÇEKLEŞTİRME-TAKASBANK <br>
	 * <b>Spect: </b>SV22 SV GERÇEKLEŞTİRME-TAKASBANK
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV_WS_TAKASBANK_REALIZE_BISTECH)
	public SP processOrderTvsRealizeBistech(SP spIn) throws KSPException {

		MkkLogger.log(MkkLevel.INFO, "SV122 processOrder_TAKASBANK_REALIZE_BISTECH metodu " + spIn.getAsString(PARAM_KEY_SENDER_REF) + " basladi.");

		String mic 				= spIn.getAsString(PARAM_KEY_MIC);
		String txId 			= spIn.getAsString(PARAM_KEY_TX_ID);
		String isin 			= spIn.getAsString(PARAM_KEY_ISIN);
		String msgType 			= spIn.getAsString(PARAM_KEY_TYPE);
		String rcvMbrId 		= spIn.getAsString(PARAM_KEY_RCV_MBR_ID);
		String sdrMbrId 		= spIn.getAsString(PARAM_KEY_SDR_MBR_ID);
		String rcvAccNo 		= spIn.getAsString(PARAM_KEY_RCV_ACC_NO);
		String sdrAccNo 		= spIn.getAsString(PARAM_KEY_SDR_ACC_NO);
		String contractNo 		= spIn.getAsString(PARAM_KEY_CONTRACT_NO);
		String msgFunction 		= spIn.getAsString(PARAM_KEY_PURPOSE);
		BigDecimal secUnit 		= spIn.get(PARAM_KEY_SEC_UNIT).toBigDecimal();
		boolean isAddtlDtls 	= spIn.existsKey(PARAM_KEY_IS_ADDTL_DTLS);
		String secAddDefCode 	= spIn.getAsString(PARAM_KEY_MKK_INST_ADD_DEF_CODE);
		String isPieceBlokage 	= spIn.getAsString(PARAM_KEY_IS_PIECE_BLOCKAGE);
		String senderReference 	= spIn.getAsString(PARAM_KEY_SENDER_REFERENCE);
		
		int seqNo 					= 1;
		BigDecimal newTransAmount 	= new BigDecimal(0);

		try {
			Session session 	= HibernateUtil.getSession();
			DVPContract dvpc 	= new DVPContract();
			String valorDate 	= MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseMKKDateDashFormattedString(spIn.getAsString(PARAM_KEY_VALOR_DATE)));
			
			if (!StringUtils.equals(contractNo, "")) {
				dvpc = DVPUtil.getDVPContractByContractNoWithoutSLStat(contractNo);
				if (dvpc == null)
					throw new KSPException(ErrorConstants.SV37_errorCode, "Girilen sözleşme numarası sistemde tanımlı olmalıdır");
				else {
					spIn.put(PARAM_KEY_BLOCKAGE_TX_ID, 	dvpc.getBlockageTxId());
					spIn.put(PARAM_KEY_CANCEL_TX_ID, 	dvpc.getCancelTxId());
					spIn.put("FROM_SV128", 				false);
					spIn.put(PARAM_KEY_EXRC_EXSC, 		DVPConstants.TYPE_EXRC);
				}
				
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(dvpc);
					session.refresh(dvpc);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
				}

				if (dvpc.getDvpOpStat().equals(KSPConstants.DVP_OPSTAT_GERCEKLESTI))
					throw new KSPException(ErrorConstants.SV14_errorCode, "Şartlı virman sözleşme numarası daha önceden gerçekleştirilmiş şartlı virman numarası olmamalıdır");

				newTransAmount = dvpc.getTransAmount().add(secUnit);
				if (newTransAmount.compareTo(dvpc.getDvpAmount()) > 0)
					throw new KSPException(ErrorConstants.SV54_errorCode, "Mesajla gönderilen adet+ Sözleşme için Gerçekleşen Adet > Sözleşme Adedi olmamalıdır.");

				checkDVPCWithMessage(dvpc, spIn);
			}

			String userType 	= DVPUtil.getUserType(spIn.getAsString(PARAM_KEY_SENDER));
			String sdrMbrOid 	= DVPUtil.validateMember(userType, sdrMbrId, msgType, msgFunction, mic, KSPConstants.SENDER);
			DVPUtil.isDvpCapable(sdrMbrId);
			
			String rcvMbrOid 	= DVPUtil.validateMember(userType, rcvMbrId, msgType, msgFunction, mic, KSPConstants.RECEIVER);
			DVPUtil.isDvpCapable(rcvMbrId);
			
			String isinMicOid 	= DVPUtil.validateIsinMic(userType, msgType, msgFunction, mic, isin);
			String saDefOid 	= DVPUtil.validateAddDefCode(userType, msgType, msgFunction, secAddDefCode, KSPConstants.SENDER, sdrMbrOid);
			DVPUtil.controlSecurityProcessed(isinMicOid, saDefOid);
			
			String sdrAccOid 		= DVPUtil.validateAccountY078(userType, msgType, msgFunction, sdrMbrId, sdrAccNo, KSPConstants.SENDER, ErrorConstants.Y078_errorCode);
			String rcvAccOid 		= DVPUtil.validateAccountY078(userType, msgType, msgFunction, rcvMbrId, rcvAccNo, KSPConstants.RECEIVER, ErrorConstants.Y180_errorCode);
			String serbSubAccOid 	= DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST);
			String svblSubAccOid 	= DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ);

			SP secTypeSP = new SP();
			secTypeSP.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
			secTypeSP.put(PARAM_KEY_SEC_CODE, DVPUtil.getIsinMicFromOid(isinMicOid).getAsString(PARAM_KEY_DET_CLASS_CODE));

			SP secClassSP = new SP();
			secClassSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			secClassSP.put(PARAM_KEY_SEC_CLASS_OID, ServiceExecuter.execute(secTypeSP).getAsString(PARAM_KEY_SEC_CLASS_OID));
			String secClassCode = ServiceExecuter.execute(secClassSP).getAsString(PARAM_KEY_SEC_CLASS_CODE);

			String instCodeOid = new InstructionCodeModel().findByInstCode(secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) ? KSPConstants.ELUS_ALIS_SATIS_TALIMATI : KSPConstants.SARTLI_VIRMAN_TRANSFER_TALIMATI).getObjid();
			
			/**
			 * Gerçekleşti durum kodu ile SVTRN talimatı yaratılır.
			 */
			String svtrnMessageOid = dvpc.getMsgIdOid();
			String svtrnMsgSeqNo = dvpc.getMsgSeqNo().toString();
			String talimatId = DVPUtil.getTalimatID();

			String instrucOid = DVPUtil.createInstruction(talimatId,
					seqNo,
					instCodeOid,
					secUnit,
					new MKKDateTime(true).toDateString(),
					((MKKDateTimeUtil.isBeforeDate(new MKKDateTime(true), new MKKDateTime(valorDate))) ? "090000" : new MKKDateTime(false).toTimeString()),
					new MKKDateTime(true).toDateString(),
					sdrMbrOid,
					rcvMbrOid,
					sdrAccOid,
					rcvAccOid,
					svblSubAccOid,
					serbSubAccOid,
					isinMicOid,
					saDefOid,
					svtrnMessageOid,
					svtrnMsgSeqNo,
					KSPConstants.ANLIK, KSPConstants.INST_NOT_PIECED);

			MkkLogger.log(MkkLevel.INFO, "SV122 >> messageOid: " + svtrnMessageOid + " anlik talimat olustu >> instructionOid: " + instrucOid);

			/**
			 * Sözleşme no gönderildi ise sözleşmenin gerçekleşen miktarı güncellenir. Sözleşmenin tümü gerçekleşti ise durumu OK olarak güncellenir.
			 */
			if (contractNo != null) {
				BigDecimal dvpAmount = dvpc.getDvpAmount().setScale(6);
				newTransAmount = newTransAmount.setScale(6);
				if (dvpAmount.equals(newTransAmount))
					dvpc.setDvpOpStat(KSPConstants.DVP_OPSTAT_GERCEKLESTI);
				
				dvpc.setTransAmount(newTransAmount);
				dvpc.setRealizeTxId(txId);
				dvpc.setIsPieceBlockage(StringUtils.equals(isPieceBlokage, DVPConstants.NOT_PIECE_BLOCKAGE) ? DVPConstants.PIECE_BLOCKAGE_NO : DVPConstants.PIECE_BLOCKAGE_YES);
				session.update(dvpc);
			}
			
			session.flush();
			
			SP tempSP = new SP();
			tempSP.put(PARAM_KEY_BLOCKAGE_TX_ID, txId);
			tempSP.put(PARAM_KEY_MKK_INST_SENDER_REF, senderReference);
			tempSP.put(PARAM_KEY_MKK_BIC_CODE, DVPUtil.getMbrBicCode(KSPConstants.MKK_CODE));
			tempSP.putAll(spIn);
			DVPUtil.makeNotification(ErrorConstants._0000_errorCode, tempSP);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}

	/**
	 * Şartlı Virman sözleşmesi ile mesajda gönderilen bilgilerin uyuşup uyuşmadığını kontrol eder.
	 * 
	 * @param dvpc
	 * @param spIn
	 * @throws KSPException
	 */
	private static final void checkDVPCWithMessage(DVPContract dvpc, SP spIn) throws KSPException {
		boolean conflict = false;

		String mic 				= spIn.getAsString(PARAM_KEY_MIC);
		String isin 			= spIn.getAsString(PARAM_KEY_ISIN);
		String rcvAccNo 		= spIn.getAsString(PARAM_KEY_RCV_ACC_NO);
		String rcvMbrId 		= spIn.getAsString(PARAM_KEY_RCV_MBR_ID);
		String sdrAccNo 		= spIn.getAsString(PARAM_KEY_SDR_ACC_NO);
		String sdrMbrId 		= spIn.getAsString(PARAM_KEY_SDR_MBR_ID);
		String secAddDefCode 	= spIn.getAsString(PARAM_KEY_MKK_INST_ADD_DEF_CODE);

		SP tmpSP = DVPUtil.call_ACCOUNT_GET_MEMBER(sdrMbrId, "", "");
		String sdrMbrOid = null;

		if (tmpSP.existsKey(PARAM_KEY_MBR_OID))
			sdrMbrOid = tmpSP.getAsString(PARAM_KEY_MBR_OID);
		
		if (sdrMbrOid == null || !sdrMbrOid.equals(dvpc.getSdrMbrIdOid()))
			conflict = true;

		String sdrAccOid = DVPUtil.getAccountOid(sdrMbrId, sdrAccNo);
		if (sdrAccOid == null || !sdrAccOid.equals(dvpc.getSdrAccIdOid()))
			conflict = true;

		String rcvMbrOid = null;
		SP tmpNewSP = DVPUtil.call_ACCOUNT_GET_MEMBER(rcvMbrId, "", "");
		if (tmpNewSP.existsKey(PARAM_KEY_MBR_OID))
			rcvMbrOid = tmpNewSP.getAsString(PARAM_KEY_MBR_OID);

		if (rcvMbrOid == null || !rcvMbrOid.equals(dvpc.getRcvMbrIdOid()))
			conflict = true;

		String rcvAccOid = DVPUtil.getAccountOid(rcvMbrId, rcvAccNo);
		if (rcvAccOid == null || !rcvAccOid.equals(dvpc.getRcvAccIdOid()))
			conflict = true;

		String isinMicOid = DVPUtil.getIsinMicOid(isin, mic);
		if (isinMicOid == null || !isinMicOid.equals(dvpc.getIsinMicOid()))
			conflict = true;

		String saDefOid = DVPUtil.getAddDefOid(secAddDefCode);
		if (saDefOid == null || !saDefOid.equals(dvpc.getAddDefCodeOid()))
			conflict = true;

		if (conflict)
			throw new KSPException(ErrorConstants.SV15_errorCode, "Mesajda iletilen sözleşme numarasına ait bilgiler sistemda kayıtlı bilgilerle aynı olmalıdır");
	}
}