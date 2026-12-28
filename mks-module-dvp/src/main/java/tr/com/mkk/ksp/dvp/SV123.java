
package tr.com.mkk.ksp.dvp;

import java.math.BigDecimal;
import java.util.ArrayList;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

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
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.util.UUIDGenerator;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPClearingDefinedContracts;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.DVP)
public class SV123 {

	/**
	 * <b>Servis adi: </b>SV123_REALIZE_LINK_DVP_NASDAQ <br>
	 * <b>Amac: </b>SV123 SV GERÇEKLEŞTİRME-TAKASBANK <br>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV123_REALIZE_LINK_DVP_BISTECH)
	public SP processOrder_REALIZE_LINK_DVP_BISTECH(SP spIn) throws KSPException {

		MkkLogger.log(MkkLevel.INFO, "SV123 processOrder_REALIZE_LINK_DVP_BISTECH metodu " + spIn.getAsString("SENDER_REFERENCE") + " basladi.");

		String orderIndex = spIn.get("ORDER_INDEX").toString();
		String contractNo = spIn.getAsString("CONTRACT_NO");
		String isin = spIn.getAsString("ISIN");
		String mic = spIn.getAsString("MIC");
		String msgFunction = spIn.getAsString("PURPOSE");
		String msgType = spIn.getAsString("MSG_TYPE");
		BigDecimal clrdAmount = null;
		DVPContract dvpc = null;
		String saDefOid = "";
		String rcvAccOid = "";
		String rcvSubAccOid = "";
		String rcvMbrOid = "";
		String sdrAccOid = "";
		String sdrSubAccOid = "";
		String sdrMbrOid = "";
		String messageOid = "";
		String sdrMbrId = "";
		String rcvMbrId = "";
		String sdrAccNo = "";
		String rcvAccNo = "";

		Session session = null;
		String talimatId = "";
		int seqNo = 1;
		BigDecimal newTransAmount = null;
		try {
			session = HibernateUtil.getSession();

			dvpc = new DVPContract();
			if (contractNo != null) {
				dvpc = DVPUtil.getDVPContractByContractNoWithoutSLStat(contractNo);
				if (dvpc == null)
					throw new KSPException(ErrorConstants.SV81_errorCode, "Şartlı virman blokageTxId bilgisi tanımlı olmalıdır.");

			}

			String isinMic = DVPUtil.getIsinMicOid(isin, mic);
			if (isinMic == null || !isinMic.equals(dvpc.getIsinMicOid()))
				throw new KSPException(ErrorConstants.SV15_errorCode,
						"Mesajda iletilen sözleşme numarasına ait bilgiler sistemda kayıtlı bilgilerle aynı olmalıdır");

			String valorDate = dvpc.getValorDate();
			BigDecimal secUnit = dvpc.getDvpAmount();
			saDefOid = dvpc.getAddDefCodeOid();
			rcvAccOid = dvpc.getRcvAccIdOid();
			rcvSubAccOid = dvpc.getRcvSubAccNoOid();
			rcvMbrOid = dvpc.getRcvMbrIdOid();
			sdrAccOid = dvpc.getSdrAccIdOid();
			sdrSubAccOid = dvpc.getSdrSubAccNoOid();
			sdrMbrOid = dvpc.getSdrMbrIdOid();
			messageOid = dvpc.getMsgIdOid();

			sdrMbrId = null;
			SP sdrMbrIdSP = DVPUtil.call_ACCOUNT_GET_MEMBER("", sdrMbrOid, "");
			if (sdrMbrIdSP.existsKey("MBR_ID"))
				sdrMbrId = sdrMbrIdSP.getAsString("MBR_ID");

			rcvMbrId = null;
			SP rcvMbrIdSP = DVPUtil.call_ACCOUNT_GET_MEMBER("", rcvMbrOid, "");
			if (rcvMbrIdSP.existsKey("MBR_ID"))
				rcvMbrId = rcvMbrIdSP.getAsString("MBR_ID");

			sdrAccNo = DVPUtil.getAccountNoFromOid(dvpc.getSdrAccIdOid());
			rcvAccNo = DVPUtil.getAccountNoFromOid(dvpc.getRcvAccIdOid());

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(dvpc);
				session.refresh(dvpc);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			if (dvpc.getDvpOpStat().equals(KSPConstants.DVP_OPSTAT_GERCEKLESTI))
				throw new KSPException(ErrorConstants.SV14_errorCode,
						"Şartlı virman sözleşme numarası daha önceden gerçekleştirilmiş şartlı virman numarası olmamalıdır");

			newTransAmount = dvpc.getTransAmount().add(secUnit);
			if (newTransAmount.compareTo(dvpc.getDvpAmount()) == 1)
				throw new KSPException(ErrorConstants.SV54_errorCode,
						"Mesajla gönderilen adet+ Sözleşme için Gerçekleşen Adet > Sözleşme Adedi olmamalıdır.");

			String userType = DVPUtil.getUserType(spIn.getAsString("SENDER"));

			sdrMbrOid = DVPUtil.validateMember(userType, sdrMbrId, msgType, msgFunction, mic, KSPConstants.SENDER);

			String sdrMemberId = null;
			SP sdrmemberIdSP = DVPUtil.call_ACCOUNT_GET_MEMBER("", sdrMbrOid, "");
			if (sdrmemberIdSP.existsKey("MBR_ID"))
				sdrMemberId = sdrmemberIdSP.getAsString("MBR_ID");
			DVPUtil.isDvpCapable(sdrMemberId);

			rcvMbrOid = DVPUtil.validateMember(userType, rcvMbrId, msgType, msgFunction, mic, KSPConstants.RECEIVER);

			String rcvMemberId = null;
			SP rcvMemberIdSP = DVPUtil.call_ACCOUNT_GET_MEMBER("", rcvMbrOid, "");
			if (rcvMemberIdSP.existsKey("MBR_ID"))
				rcvMemberId = rcvMemberIdSP.getAsString("MBR_ID");
			DVPUtil.isDvpCapable(rcvMemberId);

			String isinMicOid = DVPUtil.validateIsinMic(userType, msgType, msgFunction, mic, isin);
			DVPUtil.controlSecurityProcessed(isinMicOid, saDefOid);

			sdrAccOid = DVPUtil.validateAccountY078(userType, msgType, msgFunction, sdrMbrId, sdrAccNo, KSPConstants.SENDER, ErrorConstants.Y078_errorCode);
			rcvAccOid = DVPUtil.validateAccountY078(userType, msgType, msgFunction, rcvMbrId, rcvAccNo, KSPConstants.RECEIVER, ErrorConstants.Y180_errorCode);

			String msgFuncOid = DVPUtil.getDefinedMsgFunc(KSPConstants.SARTLI_VIRMAN, msgFunction);
			DVPUtil.isSubAccsAuthDefined(sdrSubAccOid, rcvSubAccOid, msgFuncOid, KSPConstants.INPUT);

			String serbSubAccOid = DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST);
			String svblSubAccOid = DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ);

			session.update(dvpc);
			session.flush();
			DVPClearingDefinedContracts dvpcc = null;

			SP secTypeSP = new SP();
			secTypeSP.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
			secTypeSP.put("SEC_CODE", DVPUtil.getIsinMicFromOid(isinMicOid).getAsString("DET_CLASS_CODE"));
			SP secClassSP = new SP();
			secClassSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			secClassSP.put("SEC_CLASS_OID", ServiceExecuter.execute(secTypeSP).getAsString("SEC_CLASS_OID"));
			String secClassCode = ServiceExecuter.execute(secClassSP).getAsString("SEC_CLASS_CODE");

			SP balanceOutSP;
			SP multipleBalanceLogSP = new SP();
			
			/**
			 * Takasa tanımlayan üye sözleşmenin GÖNDERENİ ise
			 */
			if (msgType.equals("SENDER")) {

				dvpcc = DVPUtil.getClrdDVPByContractNo(dvpc.getDvpContractNo());
				if (dvpcc == null) {
					throw new KSPException(ErrorConstants.SV83_errorCode, "Sözleşme takasa tanımlı olmalıdır.");
				}

				clrdAmount = dvpcc.getClrdAmount();
				if (clrdAmount != null && clrdAmount.compareTo(new BigDecimal(0)) == 1) {
					String takasBank = null;
					SP takasBankSP = DVPUtil.call_ACCOUNT_GET_MEMBER("", "", KSPConstants.TAKAS);
					if (takasBankSP.existsKey("MBR_OID"))
						takasBank = takasBankSP.getAsString("MBR_OID");

					String takasAccount = DVPUtil.getTakasAccount(takasBank);
					SP spTakasBalance = DVPUtil.findBalance(takasAccount, serbSubAccOid, isinMicOid, saDefOid);

					String generatedInstrOid = StringUtils.replace(UUIDGenerator.getUUID(), DVPConstants.UUID_STRING, "");

					/**
					 * Bakiye işlemleri yapılır.
					 */
					String instCodeOid = new InstructionCodeModel().findByInstCode(KSPConstants.SARTLI_VIRMAN_GERCEKLESTIRME_ALACAK_DAGITIMI).getObjid();
					if (spTakasBalance.existsKey("OID")) {
						BigDecimal takasBalance = spTakasBalance.get("BALANCE").toBigDecimal();

						if (takasBalance.compareTo(clrdAmount) < 0)
							throw new KSPException(ErrorConstants.B043_errorCode, "Takas Havuz bakiyesi yetersiz");

						balanceOutSP = DVPUtil.updateBalance(takasAccount, serbSubAccOid, isinMicOid, saDefOid, spTakasBalance.getAsString("MEMBER_ID_OID"),
						        clrdAmount, false, instCodeOid, generatedInstrOid);
						multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
					}
					else
						throw new KSPException(ErrorConstants.B043_errorCode, "Takas Havuz bakiyesi yetersiz");

					SP spSdrBalance = DVPUtil.findBalance(sdrAccOid, svblSubAccOid, isinMicOid, saDefOid);

					instCodeOid = new InstructionCodeModel().findByInstCode(KSPConstants.TAKAS_ALACAK_DAGITIMI_AMACIYLA_SVBLK).getObjid();
					if (!spSdrBalance.existsKey("OID")) {
						balanceOutSP = DVPUtil.insertBalance(sdrAccOid, svblSubAccOid, saDefOid, isinMicOid, clrdAmount, instCodeOid, generatedInstrOid);
						multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
					}
					else {
						balanceOutSP = DVPUtil.updateBalance(sdrAccOid, svblSubAccOid, isinMicOid, saDefOid, spSdrBalance.getAsString("MEMBER_ID_OID"), clrdAmount,
						        true, instCodeOid, generatedInstrOid);
						multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
					}

					String AKaccOid = DVPUtil.getMbrAccByClass(sdrMbrOid, KSPConstants.AK_TAKAS_HAVUZ_HESABI);
					talimatId = DVPUtil.getTalimatID();

					/**
					 * Gerçekleşti durum kodu ile SVSAC talimatı yaratılır.
					 */
					SV40.createInstruction(
							talimatId,
							seqNo,
							valorDate,
							takasBank,
							sdrMbrOid,
							takasAccount,
							AKaccOid,
							serbSubAccOid,
							serbSubAccOid,
							saDefOid,
							isinMicOid,
							clrdAmount,
							messageOid,
							orderIndex,
							KSPConstants.SARTLI_VIRMAN_GERCEKLESTIRME_ALACAK_DAGITIMI,
							KSPConstants.GERCEKLESTI);

					/**
					 * Gerçekleşti durum kodu ile YBALC talimatı yaratılır.
					 */
					talimatId = DVPUtil.getTalimatID();
					SV40.createInstruction(talimatId,
							seqNo,
							valorDate,
							sdrMbrOid,
							sdrMbrOid,
							AKaccOid,
							sdrAccOid,
							serbSubAccOid,
							serbSubAccOid,
							saDefOid,
							isinMicOid,
							clrdAmount,
							messageOid,
							orderIndex,
							KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI,
							KSPConstants.GERCEKLESTI);

					/**
					 * Gerçekleşti durum kodu ile SVBLA talimatı yaratılır.
					 */
					talimatId = DVPUtil.getTalimatID();
					SV40.createInstruction(talimatId,
							seqNo,
							valorDate,
							sdrMbrOid,
							sdrMbrOid,
							sdrAccOid,
							sdrAccOid,
							serbSubAccOid,
							svblSubAccOid,
							saDefOid,
							isinMicOid,
							clrdAmount,
							messageOid,
							orderIndex,
							KSPConstants.TAKAS_ALACAK_DAGITIMI_AMACIYLA_SVBLK,
							KSPConstants.GERCEKLESTI);
				}

				/**
				 * SB kodlu talimatlar bulunur ve TI(TUMU_IPTAL) olarak iptal edilir.
				 */
				SP insList = DVPUtil.findInstructionByMsgOid(dvpcc.getMsgIdOid(), dvpcc.getMsgSeqNo());

				for (int i = 0; i < insList.getSize("INST_TABLE"); i++) {
					String instStat = insList.getAsString("INST_TABLE", i, "INST_STAT");
					if (instStat.equals(KSPConstants.SARTLI_BLOKE)) {
						DVPUtil.updateInstStat(messageOid, insList.getAsString("INST_TABLE", i, "INST_OID"), KSPConstants.TUMU_IPTAL, null);
					}
				}

				insList = DVPUtil.findInstructionByMsgOid(dvpc.getMsgIdOid(), dvpc.getMsgSeqNo());

				for (int i = 0; i < insList.getSize("INST_TABLE"); i++) {
					String instStat = insList.getAsString("INST_TABLE", i, "INST_STAT");
					if (instStat.equals(KSPConstants.SARTLI_BLOKE)) {
						DVPUtil.updateInstStat(messageOid, insList.getAsString("INST_TABLE", i, "INST_OID"), KSPConstants.TUMU_IPTAL, null);
					}
				}

				String generatedInstrOid = StringUtils.replace(UUIDGenerator.getUUID(), DVPConstants.UUID_STRING, "");

				/**
				 * NORMAL SARTLI VIRMAN GERCEKLESTIRME işlemleri Bakiye işlemleri
				 */
				SP sdrBalance = DVPUtil.findBalance(sdrAccOid, svblSubAccOid, isinMicOid, saDefOid);

				String instCodeOid = new InstructionCodeModel().findByInstCode(secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) ? KSPConstants.ELUS_ALIS_SATIS_TALIMATI
						: KSPConstants.SARTLI_VIRMAN_TRANSFER_TALIMATI).getObjid();

				if (sdrBalance.existsKey("OID")) {
					BigDecimal oldBal = sdrBalance.get("BALANCE").toBigDecimal();
					BigDecimal secUnitAmount = secUnit.subtract(dvpcc.getClrdAmount());
					if (oldBal.compareTo(secUnitAmount) < 0)
						throw new KSPException(ErrorConstants.SV13_errorCode,
								"Sözleşme için gerçekleşen adet kadar, şartlı virman talimatında yer alan yatırımcının şartlı virman blokaj alt hesabında bakiyenin olması gereklidir.");

					balanceOutSP = DVPUtil.updateBalance(sdrAccOid, svblSubAccOid, isinMicOid, saDefOid, sdrBalance.getAsString("MEMBER_ID_OID"), secUnit, false, instCodeOid, generatedInstrOid);
					multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
				}
				else
					throw new KSPException(ErrorConstants.SV13_errorCode,
							"Sözleşme için gerçekleşen adet kadar, şartlı virman talimatında yer alan yatırımcının şartlı virman blokaj alt hesabında bakiyenin olması gereklidir.");
			}

			/**
			 * Gerçekleşti durum kodu ile SVTRN talimatı yaratılır. Raporlarda göstermek için sözleşmenin mesaj numarası ile oluşturuyorum.
			 */
			String svtrnMessageOid = dvpc.getMsgIdOid();
			String svtrnMsgSeqNo = dvpc.getMsgSeqNo().toString();

			talimatId = DVPUtil.getTalimatID();

			SV40.createInstruction(
					talimatId,
					seqNo,
					valorDate,
					sdrMbrOid,
					rcvMbrOid,
					sdrAccOid,
					rcvAccOid,
					svblSubAccOid,
					serbSubAccOid,
					saDefOid,
					isinMicOid,
					secUnit,
					svtrnMessageOid,
					svtrnMsgSeqNo,
					secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) ? KSPConstants.ELUS_ALIS_SATIS_TALIMATI
							: KSPConstants.SARTLI_VIRMAN_TRANSFER_TALIMATI,
					KSPConstants.GERCEKLESTI);
			/**
			 * Sözleşmenin alıcısının BB durumunda talimatları varsa BK olarak güncelliyoruz. Çünkü bizim SERB hesabına attığımız bakiyelerin bekleyen hesaplara transferi gerekiyor.
			 */
			ArrayList<?> rcvInstList = DVPUtil.findInstruction(valorDate, rcvMbrOid, rcvAccOid, isinMicOid, saDefOid, KSPConstants.BAKIYE_BEKLEYEN);

			for (int i = 0; i < rcvInstList.size(); i++) {
				String instOid = (String) rcvInstList.get(i);
				DVPUtil.updateInstStat(messageOid, instOid, KSPConstants.BEKLEYEN, null);
			}

			/**
			 * Takasa tanımlayan sözleşmenin ALANI ise
			 */
			if (msgType.equals("RECEIVER")) {
				dvpcc = DVPUtil.getClrdDVPByContractNo(dvpc.getDvpContractNo());
				if (dvpcc == null) {
					throw new KSPException(ErrorConstants.SV83_errorCode, "Sözleşme takasa tanımlı olmalıdır.");
				}

				clrdAmount = dvpcc.getClrdAmount();
				/**
				 * NORMAL SARTLI VIRMAN GERCEKLESTIRME işlemleri Bakiye işlemleri
				 */
				SP sdrBalance = DVPUtil.findBalance(sdrAccOid, svblSubAccOid, isinMicOid, saDefOid);

				String generatedInstrOid = StringUtils.replace(UUIDGenerator.getUUID(), DVPConstants.UUID_STRING, "");

				if (sdrBalance.existsKey("OID")) {
					BigDecimal oldBal = sdrBalance.get("BALANCE").toBigDecimal();
					if (oldBal.compareTo(secUnit) < 0)
						throw new KSPException(ErrorConstants.SV13_errorCode,
								"Sözleşme için gerçekleşen adet kadar, şartlı virman talimatında yer alan yatırımcının şartlı virman blokaj alt hesabında bakiyenin olması gereklidir.");

					String instCodeOid = new InstructionCodeModel().findByInstCode(secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) ? KSPConstants.ELUS_ALIS_SATIS_TALIMATI
							: KSPConstants.SARTLI_VIRMAN_TRANSFER_TALIMATI).getObjid();

					balanceOutSP = DVPUtil.updateBalance(sdrAccOid, svblSubAccOid, isinMicOid, saDefOid, sdrBalance.getAsString("MEMBER_ID_OID"), secUnit, false, instCodeOid, generatedInstrOid);
					multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
				}
				else
					throw new KSPException(ErrorConstants.SV13_errorCode,
							"Sözleşme için gerçekleşen adet kadar, şartlı virman talimatında yer alan yatırımcının şartlı virman blokaj alt hesabında bakiyenin olması gereklidir.");

				if (clrdAmount != null && clrdAmount.compareTo(new BigDecimal(0)) == 1) {
					/**
					 * Bakiye işlemleri
					 */

					String takasBank = null;
					SP takasBankSP = DVPUtil.call_ACCOUNT_GET_MEMBER("", "", KSPConstants.TAKAS);
					if (takasBankSP.existsKey("MBR_OID"))
						takasBank = takasBankSP.getAsString("MBR_OID");

					String takasAccount = DVPUtil.getTakasAccount(takasBank);
					SP spTakasBalance = DVPUtil.findBalance(takasAccount, serbSubAccOid, isinMicOid, saDefOid);
					String instCodeOid = new InstructionCodeModel().findByInstCode(KSPConstants.SARTLI_VIRMAN_NEDENIYLE_TAKAS_BORC_KAPATMA).getObjid();
					if (spTakasBalance.existsKey("OID")) {
						balanceOutSP = DVPUtil.updateBalance(takasAccount, serbSubAccOid, isinMicOid, saDefOid, spTakasBalance.getAsString("MEMBER_ID_OID"),
						        clrdAmount, true, instCodeOid, generatedInstrOid);
						multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
					}
					else {
						balanceOutSP = DVPUtil.insertBalance(takasAccount, serbSubAccOid, saDefOid, isinMicOid, clrdAmount, instCodeOid, generatedInstrOid);
						multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
					}

					if (secUnit.compareTo(clrdAmount) == 1) {
						SP spRcvBalance = DVPUtil.findBalance(rcvAccOid, serbSubAccOid, isinMicOid, saDefOid);
						instCodeOid = new InstructionCodeModel().findByInstCode(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI).getObjid();
						if (!spRcvBalance.existsKey("OID")) {
							balanceOutSP = DVPUtil.insertBalance(rcvAccOid, serbSubAccOid, saDefOid, isinMicOid, secUnit.subtract(clrdAmount), instCodeOid, generatedInstrOid);
							multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
						}
						else {
							balanceOutSP = DVPUtil.updateBalance(rcvAccOid, serbSubAccOid, isinMicOid, saDefOid, spRcvBalance.getAsString("MEMBER_ID_OID"),
							        secUnit.subtract(clrdAmount), true, instCodeOid, generatedInstrOid);
							multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
						}
					}

					/**
					 * Gerçekleşti durum kodu ile talimatlar yaratılır.
					 */
					String tavSubAccOid = DVPUtil.getSubAccountFromCode(KSPConstants.TAV);
					talimatId = DVPUtil.getTalimatID();
					SV40.createInstruction(talimatId,
							seqNo,
							valorDate,
							rcvMbrOid,
							rcvMbrOid,
							rcvAccOid,
							rcvAccOid,
							serbSubAccOid,
							tavSubAccOid,
							saDefOid,
							isinMicOid,
							clrdAmount,
							messageOid,
							orderIndex,
							KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI,
							KSPConstants.GERCEKLESTI);

					String takasHOid = DVPUtil.getMbrAccByClass(rcvMbrOid, KSPConstants.AK_TAKAS_HAVUZ_HESABI);
					talimatId = DVPUtil.getTalimatID();
					SV40.createInstruction(
							talimatId,
							seqNo,
							valorDate,
							rcvMbrOid,
							rcvMbrOid,
							rcvAccOid,
							takasHOid,
							tavSubAccOid,
							serbSubAccOid,
							saDefOid,
							isinMicOid,
							clrdAmount,
							messageOid,
							orderIndex,
							KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI,
							KSPConstants.GERCEKLESTI);
					/*
					 * talimatId = DVPUtil.getTalimatID(); SV40.createInstruction( talimatId, seqNo, valorDate, rcvMbrOid, rcvMbrOid, rcvAccOid, takasHOid, tavSubAccOid, serbSubAccOid, saDefOid,
					 * isinMicOid, clrdAmount, messageOid, orderIndex, KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI, KSPConstants.GERCEKLESTI);
					 */
					talimatId = DVPUtil.getTalimatID();
					SV40.createInstruction(
							talimatId,
							seqNo,
							valorDate,
							rcvMbrOid,
							takasBank,
							takasHOid,
							takasAccount,
							serbSubAccOid,
							serbSubAccOid,
							saDefOid,
							isinMicOid,
							clrdAmount,
							messageOid,
							orderIndex,
							KSPConstants.SARTLI_VIRMAN_NEDENIYLE_TAKAS_BORC_KAPATMA,
							KSPConstants.GERCEKLESTI);
				}

				/**
				 * SB kodlu talimatlar bulunarak IT(TUMU_IPTAL) olarak iptal edilir.
				 */
				SP insList = DVPUtil.findInstructionByMsgOid(dvpcc.getMsgIdOid(), dvpcc.getMsgSeqNo());

				for (int i = 0; i < insList.getSize("INST_TABLE"); i++) {
					String instStat = insList.getAsString("INST_TABLE", i, "INST_STAT");
					if (instStat.equals(KSPConstants.SARTLI_BLOKE)) {
						DVPUtil.updateInstStat(messageOid, insList.getAsString("INST_TABLE", i, "INST_OID"), KSPConstants.TUMU_IPTAL, null);
					}
				}

				insList = DVPUtil.findInstructionByMsgOid(dvpc.getMsgIdOid(), dvpc.getMsgSeqNo());

				for (int i = 0; i < insList.getSize("INST_TABLE"); i++) {
					String instStat = insList.getAsString("INST_TABLE", i, "INST_STAT");
					if (instStat.equals(KSPConstants.SARTLI_BLOKE)) {
						DVPUtil.updateInstStat(messageOid, insList.getAsString("INST_TABLE", i, "INST_OID"), KSPConstants.TUMU_IPTAL, null);
					}
				}
			}

			/**
			 * Sözleşme no gönderildi ise sözleşmenin gerçekleşen miktarı güncellenir. Sözleşmenin tümü gerçekleşti ise durumu OK olarak güncellenir.
			 */
			if (contractNo != null) {
				BigDecimal dvpAmount = dvpc.getDvpAmount().setScale(6);
				newTransAmount = newTransAmount.setScale(6);
				if (dvpAmount.equals(newTransAmount))
					dvpc.setDvpOpStat(KSPConstants.DVP_OPSTAT_GERCEKLESTI);
				dvpc.setTransAmount(newTransAmount);
				session.update(dvpc);
			}
			session.flush();

			// Add multiple BalanceLog
			if(!multipleBalanceLogSP.isEmpty()) {
				multipleBalanceLogSP.setServiceName(MksServiceEnum.INST_ADD_MULTIPLE_BALANCE_LOG);
				ServiceExecuter.execute(multipleBalanceLogSP);
			}
			
			MkkLogger.log(MkkLevel.INFO, "SV123 processOrder_REALIZE_LINK_DVP_BISTECH metodu " + spIn.getAsString("SENDER_REFERENCE") + " bitti.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}
}