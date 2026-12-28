/*
 * Created on 06.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp;

import java.math.BigDecimal;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.util.UUIDGenerator;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPChainedContract;
import tr.com.mkk.ksp.dvp.orm.DVPClearingDefinedContracts;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.dvp.orm.FailedDVPContracts;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author osenkal
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
@Component(name = MksComponent.DVP)
public class SV22 {

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void processFailedDVPContracts_validate(SP spin) throws KSPException {
	}

	/**
	 * 
	 * Hata alınan SV22 mesajlarını tekrar çalıştırır. Eğer mesajın en son çalıştıralacağı tarih geçmişse mesajı bildirim sistemine iletir. Service: SV_PROCESS_FAILED_DVP_CONTRACTS
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processFailedDVPContracts(SP spIn) throws KSPException {
		Session session = null;
		FailedDVPContracts fdvpc = new FailedDVPContracts();

		try {
			MKKDateTime sysDate = new MKKDateTime(true);

			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select fdvpc from FailedDVPContracts fdvpc"
					+ " where fdvpc.startDate <= to_date(:sysDate,'YYYYMMDD')");

			query.setParameter("sysDate", sysDate.toString());
			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				fdvpc = (FailedDVPContracts) list.get(i);

				MKKDateTime endDate = new MKKDateTime(fdvpc.getEndDate());

				SP sp = new SP();
				sp.impose(HibernateUtil.clobToString(fdvpc.getDvpContractSp()).toCharArray());

				if (MKKDateTimeUtil.isBeforeDate(endDate, sysDate)) {
					sp.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					ServiceExecuter.execute(sp);
				}
				else {
					try {
						ServiceExecuter.execute(sp);
					}
					catch (KSPException e) {
						sp.put("ERROR_CODE", e.getCode());

						session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(fdvpc);
						session.refresh(fdvpc);

						Clob clob = fdvpc.getDvpContractSp();
						java.io.Writer pw = clob.setCharacterStream(0L);

						pw.write(sp.expose());
						pw.close();
						session.flush();
						continue;
					}
				}

				fdvpc.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			try {
				if (fdvpc != null) {
					if (fdvpc.getDvpContractSp().getCharacterStream() != null) {
						fdvpc.getDvpContractSp().getCharacterStream().close();
					}
				}
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, e);
			}
		}

		return new SP();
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

		String rcvAccNo = spIn.getAsString("RCV_ACC_NO");
		String rcvMbrId = spIn.getAsString("RCV_MBR_ID");
		String sdrAccNo = spIn.getAsString("SDR_ACC_NO");
		String sdrMbrId = spIn.getAsString("SDR_MBR_ID");

		String mic = spIn.getAsString("MIC");
		String isin = spIn.getAsString("ISIN");
		String secAddDefCode = spIn.getAsString("SEC_ADD_DEF");

		String sdrMbrOid = null;
		SP sdrMbrOidSP = DVPUtil.call_ACCOUNT_GET_MEMBER(sdrMbrId, "", "");
		if (sdrMbrOidSP.existsKey("MBR_OID"))
			sdrMbrOid = sdrMbrOidSP.getAsString("MBR_OID");

		if (sdrMbrOid == null || !sdrMbrOid.equals(dvpc.getSdrMbrIdOid()))
			conflict = true;

		String sdrAccOid = DVPUtil.getAccountOid(sdrMbrId, sdrAccNo);
		if (sdrAccOid == null || !sdrAccOid.equals(dvpc.getSdrAccIdOid()))
			conflict = true;

		String rcvMbrOid = null;
		SP rcvMbrOidSP = DVPUtil.call_ACCOUNT_GET_MEMBER(rcvMbrId, "", "");
		if (rcvMbrOidSP.existsKey("MBR_OID"))
			rcvMbrOid = rcvMbrOidSP.getAsString("MBR_OID");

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
			throw new KSPException(ErrorConstants.SV15_errorCode,
					"Mesajda iletilen sözleşme numarasına ait bilgiler sistemda kayıtlı bilgilerle aynı olmalıdır");
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void processOrder_TAKASBANK_REALIZE_validate(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>SV_WS_TAKASBANK_REALIZE <br>
	 * <b>Amac: </b>SV22 SV GERÇEKLEŞTİRME-TAKASBANK <br>
	 * <b>Spect: </b>SV22 SV GERÇEKLEŞTİRME-TAKASBANK
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV_WS_TAKASBANK_REALIZE, validatorMethod = "processOrder_TAKASBANK_REALIZE_validate")
	public SP processOrder_TAKASBANK_REALIZE(SP spIn) throws KSPException {

		String logPrefix = "SV22 : processOrder_TAKASBANK_REALIZE :  " + spIn.getAsString("SENDER_REF") + " >> ";

		MkkLogger.log(MkkLevel.INFO, logPrefix + "basladi.");

		String orderIndex     = spIn.getAsString("ORDER_INDEX");
		Object tmp            = spIn.get("CLRD_AMOUNT");
		BigDecimal clrdAmount = null;
		
		if (tmp != null)
			clrdAmount = spIn.get("CLRD_AMOUNT").toBigDecimal();
			
		String clrdMbrId   = spIn.getAsString("CLRD_MBR_ID");
		String contractNo  = spIn.getAsString("CONTRACT_NO");
		String rcvAccNo    = spIn.getAsString("RCV_ACC_NO");
		String rcvSubAccNo = spIn.getAsString("RCV_SUB_ACC_NO");
		String rcvMbrId    = spIn.getAsString("RCV_MBR_ID");
		BigDecimal secUnit = spIn.get("SEC_UNIT").toBigDecimal();
		String sdrAccNo    = spIn.getAsString("SDR_ACC_NO");
		String sdrSubAccNo = spIn.getAsString("SDR_SUB_ACC_NO");
		String sdrMbrId    = spIn.getAsString("SDR_MBR_ID");
		String messageOid  = spIn.getAsString("MESSAGE_OID");

		String mic                = spIn.getAsString("MIC");
		String isin               = spIn.getAsString("ISIN");
		String secAddDefCode      = spIn.getAsString("SEC_ADD_DEF");
		String valorDate          = spIn.getAsString("VALOR_DATE");
		String chainNo            = spIn.existsKey("CHAIN_NO") ? spIn.get("CHAIN_NO").toString() : "";
		String strLastExecuteTime = spIn.getAsString("LAST_EXECUTION_TIME");

		String msgType     = spIn.getAsString("TYPE");
		String msgFunction = spIn.getAsString("PURPOSE");

		
		String talimatId = "";
		int seqNo = 1;
		BigDecimal newTransAmount = new BigDecimal(0);
		try {
			Session session = HibernateUtil.getSession();

			if (!strLastExecuteTime.equals("")) {
				MKKDateTime sysTime = new MKKDateTime(false);
				MKKDateTime lastExecuteTime = new MKKDateTime(strLastExecuteTime);

				if (MKKDateTimeUtil.isBeforeTime(lastExecuteTime, sysTime))
					throw new KSPException(ErrorConstants.T090_errorCode, "Son saat Güncel Saatten küçük olmalıdır");
			}

			DVPContract dvpc = new DVPContract();
			if (StringUtils.isNotBlank(contractNo)) {
				MkkLogger.log(MkkLevel.DEBUG, logPrefix + "sozlesme validasyonlari basladi.");

				dvpc = DVPUtil.getDVPContractByContractNoWithoutSLStat(contractNo);
				
				if (dvpc == null)
					throw new KSPException(ErrorConstants.SV37_errorCode, "Girilen sözleşme numarası sistemde tanımlı olmalıdır");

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
				
				if (newTransAmount.compareTo(dvpc.getDvpAmount()) == 1)
					throw new KSPException(ErrorConstants.SV54_errorCode, "Mesajla gönderilen adet+ Sözleşme için Gerçekleşen Adet > Sözleşme Adedi olmamalıdır.");

				checkDVPCWithMessage(dvpc, spIn);

				MkkLogger.log(MkkLevel.DEBUG, logPrefix + "sozlesme validasyonlari bitti.");
			}

			String userType = DVPUtil.getUserType(spIn.getAsString("SENDER"));

			String sdrMbrOid = DVPUtil.validateMember(userType, sdrMbrId, msgType, msgFunction, mic, KSPConstants.SENDER);
			DVPUtil.isDvpCapable(sdrMbrId);
			String rcvMbrOid = DVPUtil.validateMember(userType, rcvMbrId, msgType, msgFunction, mic, KSPConstants.RECEIVER);
			DVPUtil.isDvpCapable(rcvMbrId);
			String isinMicOid = DVPUtil.validateIsinMic(userType, msgType, msgFunction, mic, isin);
			String saDefOid = DVPUtil.validateAddDefCode(userType, msgType, msgFunction, secAddDefCode, KSPConstants.SENDER, sdrMbrOid);
			DVPUtil.controlSecurityProcessed(isinMicOid, saDefOid);
			String sdrAccOid = DVPUtil.validateAccount(userType, msgType, msgFunction, sdrMbrId, sdrAccNo, KSPConstants.SENDER);
			String rcvAccOid = DVPUtil.validateAccount(userType, msgType, msgFunction, rcvMbrId, rcvAccNo, KSPConstants.RECEIVER);

			String sdrSubAccOid = DVPUtil.getSubAccountFromCode(sdrSubAccNo);
			if (sdrSubAccOid == null)
				throw new KSPException(ErrorConstants.Y007_errorCode, "Gönderen alt hesap kodu sistemde tanımlı değil", new String[] { sdrSubAccNo });

			String rcvSubAccOid = DVPUtil.getSubAccountFromCode(rcvSubAccNo);
			if (rcvSubAccOid == null)
				throw new KSPException(ErrorConstants.Y007_errorCode, "Alan alt hesap kodu sistemde tanımlı değil", new String[] { rcvSubAccNo });

			String msgFunc = DVPUtil.getDefinedMsgFunc(KSPConstants.SARTLI_VIRMAN, msgFunction);
			DVPUtil.isSubAccsAuthDefined(sdrSubAccOid, rcvSubAccOid, msgFunc, KSPConstants.INPUT);

			String serbSubAccOid = DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST);
			String svblSubAccOid = DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ);

			SP balanceOutSP;
			SP multipleBalanceLogSP = new SP();
			
			/**
			 * Takasa tanımlayan üye sözleşmenin göndereni ise
			 */
			if (clrdMbrId != null && clrdMbrId.equals(sdrMbrId)) {
				DVPClearingDefinedContracts dvpcc = DVPUtil.getClrdDVPByContractNo(contractNo);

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

					MkkLogger.log(MkkLevel.DEBUG, logPrefix + "bakiye islemleri basladi. (Takasa tanimlayan uye sozlesmenin gondereni durumu)");

					if (spTakasBalance.existsKey("OID")) {
						BigDecimal takasBalance = spTakasBalance.get("BALANCE").toBigDecimal();

						if (takasBalance.compareTo(clrdAmount) < 0)
							throw new KSPException(ErrorConstants.B043_errorCode, "Takas Havuz bakiyesi yetersiz");

						String instCodeOid = new InstructionCodeModel().findByInstCode(KSPConstants.SARTLI_VIRMAN_GERCEKLESTIRME_ALACAK_DAGITIMI).getObjid();

						balanceOutSP = DVPUtil.updateBalance(takasAccount, serbSubAccOid, isinMicOid, saDefOid, spTakasBalance.getAsString("MEMBER_ID_OID"),
								clrdAmount, false, instCodeOid, generatedInstrOid);
						multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
					}
					else
						throw new KSPException(ErrorConstants.B043_errorCode, "Takas Havuz bakiyesi yetersiz");

					SP spSdrBalance = DVPUtil.findBalance(sdrAccOid, svblSubAccOid, isinMicOid, saDefOid);

					String instCodeOid = new InstructionCodeModel().findByInstCode(KSPConstants.TAKAS_ALACAK_DAGITIMI_AMACIYLA_SVBLK).getObjid();

					if (!spSdrBalance.existsKey("OID")) {
						balanceOutSP = DVPUtil.insertBalance(sdrAccOid, svblSubAccOid, saDefOid, isinMicOid, clrdAmount, instCodeOid, generatedInstrOid);
						multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
					}
					else {
						balanceOutSP = DVPUtil.updateBalance(sdrAccOid, svblSubAccOid, isinMicOid, saDefOid, spSdrBalance.getAsString("MEMBER_ID_OID"), clrdAmount, true, instCodeOid, generatedInstrOid);
						multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
					}

					MkkLogger.log(MkkLevel.DEBUG, logPrefix + "bakiye islemleri bitti. (Takasa tanimlayan uye sozlesmenin gondereni durumu)");

					MkkLogger.log(MkkLevel.DEBUG, logPrefix + "talimat islemleri basladi. (Takasa tanimlayan uye sozlesmenin gondereni durumu)");

					String AKaccOid = DVPUtil.getMbrAccByClass(sdrMbrOid, KSPConstants.AK_TAKAS_HAVUZ_HESABI);
					
					talimatId = DVPUtil.getTalimatID();

					/**
					 * Gerçekleşti durum kodu ile SVSAC talimatı yaratılır.
					 */
					SV40.createInstruction(talimatId,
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

					MkkLogger.log(MkkLevel.DEBUG, logPrefix + "talimat islemleri bitti. (Takasa tanimlayan uye sozlesmenin gondereni durumu)");
				}

				MkkLogger.log(MkkLevel.DEBUG, logPrefix + "talimat iptal islemleri basladi. (Takasa tanimlayan uye sozlesmenin gondereni durumu)");

				/**
				 * ST kodlu talimatlar bulunur ve TI(TUMU_IPTAL) olarak iptal edilir.
				 */
				SP insList = DVPUtil.findInstructionByMsgOid(dvpcc.getMsgIdOid(), dvpcc.getMsgSeqNo());

				for (int i = 0; i < insList.getSize("INST_TABLE"); i++) {
					String instStat = insList.getAsString("INST_TABLE", i, "INST_STAT");
					if (instStat.equals(KSPConstants.SARTLI_TAKAS)) {
						DVPUtil.updateInstStat(messageOid, insList.getAsString("INST_TABLE", i, "INST_OID"), KSPConstants.TUMU_IPTAL, null);
					}
				}

				insList = DVPUtil.findInstructionByMsgOid(dvpc.getMsgIdOid(), dvpc.getMsgSeqNo());

				for (int i = 0; i < insList.getSize("INST_TABLE"); i++) {
					String instStat = insList.getAsString("INST_TABLE", i, "INST_STAT");
					if (instStat.equals(KSPConstants.SARTLI_TAKAS)) {
						DVPUtil.updateInstStat(messageOid, insList.getAsString("INST_TABLE", i, "INST_OID"), KSPConstants.TUMU_IPTAL, null);
					}
				}

				MkkLogger.log(MkkLevel.DEBUG, logPrefix + "talimat iptal islemleri bitti. (Takasa tanimlayan uye sozlesmenin gondereni durumu)");
			}

			/**
			 * NORMAL SARTLI VIRMAN GERCEKLESTIRME işlemleri Burada ayrımı chainNo değişkenine göre yapıyoruz. Aslında doğru olan gönderen alan üye ayrımı yapmak. Fakat TakasBank fon işlemlerinde
			 * gönderen ve alan üyeyi aynı üye gönderiyor. Bu yüzden normal şartlı virman işlemlerinde SV20WS'den zincir no göndermiyorum.
			 */

			if (chainNo.equals("")) {

				MkkLogger.log(MkkLevel.DEBUG, logPrefix + "bakiye islemleri basladi. (Normal Sartli Virman)");
				/**
				 * Bakiye işlemleri
				 */

				SP secTypeSP = new SP();
				secTypeSP.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
				secTypeSP.put("SEC_CODE", DVPUtil.getIsinMicFromOid(isinMicOid).getAsString("DET_CLASS_CODE"));
				SP secClassSP = new SP();
				secClassSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				secClassSP.put("SEC_CLASS_OID", ServiceExecuter.execute(secTypeSP).getAsString("SEC_CLASS_OID"));
				String secClassCode = ServiceExecuter.execute(secClassSP).getAsString("SEC_CLASS_CODE");

				/**
				 * Gerçekleşti durum kodu ile SVTRN talimatı yaratılır. Raporlarda göstermek için sözleşmenin mesaj numarası ile oluşturuyorum.
				 */

				MkkLogger.log(MkkLevel.DEBUG, logPrefix + "talimat islemleri basladi. (Normal Sartli Virman)");

				String svtrnMessageOid = dvpc.getMsgIdOid();
				String svtrnMsgSeqNo = dvpc.getMsgSeqNo().toString();

				talimatId = DVPUtil.getTalimatID();

				boolean USALSwithOR14 = CacheUtil.getGeneralParamValue("SV22_USALS_WITH_OR14", "0").equals("1");

				String instructionOid = "";

				try {
					instructionOid = SV40.createInstruction(talimatId,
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
							secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) && USALSwithOR14 ? KSPConstants.BEKLEYEN : KSPConstants.ANLIK);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " instruction isleme hatasi: ", e);
					ExceptionHandler.throwException(e); 
				}

				MkkLogger.log(MkkLevel.DEBUG, logPrefix + "talimat islemleri bitti. (Normal Sartli Virman) instructionOid: " + instructionOid);
			}

			/**
			 * Zincir işlemleri
			 */
			if (!chainNo.equals("")) {
				if ((clrdAmount == null || clrdMbrId == null || clrdMbrId.equals("") || clrdMbrId.equals(sdrMbrId)) && (sdrMbrId.equals(rcvMbrId))) {

					MkkLogger.log(MkkLevel.DEBUG, logPrefix + "bakiye islemleri basladi. (Sartli Virman)");

					/**
					 * Bakiye SBLK alt hesabına atılır.
					 */

					/**
					 * Gerçekleşti durum kodu ile SVBLA talimatı yaratılır.
					 */
					talimatId = DVPUtil.getTalimatID();
					String instrucOid = "";
					try {
						instrucOid = SV40.createInstruction(talimatId,
								seqNo,
								valorDate,
								sdrMbrOid,
								rcvMbrOid,
								sdrAccOid,
								rcvAccOid,
								serbSubAccOid,
								svblSubAccOid,
								saDefOid,
								isinMicOid,
								secUnit,
								messageOid,
								orderIndex,
								KSPConstants.TAKAS_ALACAK_DAGITIMI_AMACIYLA_SVBLK,
								KSPConstants.ANLIK);

						MkkLogger.log(MkkLevel.DEBUG, logPrefix + "talimat islemleri anlik yapildi. (Sartli Virman) instrucOid: " + instrucOid);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, logPrefix + " instruction isleme hatasi: ", e);
						ExceptionHandler.throwException(e);
					}

					MkkLogger.log(MkkLevel.DEBUG, logPrefix + "bakiye islemleri bitti. (Sartli Virman)");

				}

				/**
				 * Zincir sözleşmeleri OK olarak güncellenir.
				 */
				ArrayList<?> dvpccList = DVPUtil.getDVPChainedContractsByRefNo(valorDate, chainNo, "", "");

				for (int i = 0; i < dvpccList.size(); i++) {
					DVPChainedContract dvpcc = (DVPChainedContract) dvpccList.get(i);

					dvpcc.setOpStat(KSPConstants.DVP_OPSTAT_GERCEKLESTI);
					session.update(dvpcc);
				}

				MkkLogger.log(MkkLevel.DEBUG, logPrefix + "talimat islemleri bitti. (Sartli Virman)");
			}

			/**
			 * Takasa tanımlayan sözleşmenin alanı ise
			 */
			if (clrdMbrId != null && !clrdMbrId.equals("") && clrdMbrId.equals(rcvMbrId)) {
				DVPClearingDefinedContracts dvpcc = DVPUtil.getClrdDVPByContractNo(contractNo);

				if (clrdAmount != null && clrdAmount.compareTo(new BigDecimal(0)) == 1) {
					/**
					 * Bakiye işlemleri
					 */
					MkkLogger.log(MkkLevel.DEBUG, logPrefix + "bakiye islemleri basladi. (Takasa tanimlayan sozlesmenin alani durumu)");

					String generatedInstrOid = StringUtils.replace(UUIDGenerator.getUUID(), DVPConstants.UUID_STRING, "");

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
						balanceOutSP = DVPUtil.insertBalance(takasAccount,
								serbSubAccOid,
								saDefOid,
								isinMicOid,
								clrdAmount, instCodeOid, generatedInstrOid);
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

					MkkLogger.log(MkkLevel.DEBUG, logPrefix + "bakiye islemleri bitti. (Takasa tanimlayan sozlesmenin alani durumu)");

					MkkLogger.log(MkkLevel.DEBUG, logPrefix + "talimat islemleri basladi. (Takasa tanimlayan sozlesmenin alani durumu)");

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
					SV40.createInstruction(talimatId,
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

					talimatId = DVPUtil.getTalimatID();
					SV40.createInstruction(talimatId,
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

					MkkLogger.log(MkkLevel.DEBUG, logPrefix + "talimat islemleri bitti. (Takasa tanimlayan sozlesmenin alani durumu)");
				}

				MkkLogger.log(MkkLevel.DEBUG, logPrefix + "talimat iptal islemleri basladi. (Takasa tanimlayan sozlesmenin alani durumu)");

				/**
				 * ST kodlu talimatlar bulunarak IT(TUMU_IPTAL) olarak iptal edilir.
				 */
				SP insList = DVPUtil.findInstructionByMsgOid(dvpcc.getMsgIdOid(), dvpcc.getMsgSeqNo());

				for (int i = 0; i < insList.getSize("INST_TABLE"); i++) {
					String instStat = insList.getAsString("INST_TABLE", i, "INST_STAT");
					if (instStat.equals(KSPConstants.SARTLI_TAKAS)) {
						DVPUtil.updateInstStat(messageOid, insList.getAsString("INST_TABLE", i, "INST_OID"), KSPConstants.TUMU_IPTAL, null);
					}
				}

				insList = DVPUtil.findInstructionByMsgOid(dvpc.getMsgIdOid(), dvpc.getMsgSeqNo());

				for (int i = 0; i < insList.getSize("INST_TABLE"); i++) {
					String instStat = insList.getAsString("INST_TABLE", i, "INST_STAT");
					if (instStat.equals(KSPConstants.SARTLI_TAKAS)) {
						DVPUtil.updateInstStat(messageOid, insList.getAsString("INST_TABLE", i, "INST_OID"), KSPConstants.TUMU_IPTAL, null);
					}
				}

				MkkLogger.log(MkkLevel.DEBUG, logPrefix + "talimat iptal islemleri bitti. (Takasa tanimlayan sozlesmenin alani durumu)");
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
		}
		catch (Exception e2) {
			ExceptionHandler.throwException(e2);
		}
		finally {
			MkkLogger.log(MkkLevel.INFO, logPrefix + "bitti.");
		}

		return spIn;
	}

	/**
	 * <b>Servis adi: </b>SV_CALL_TAKAS_DVP_PROC <br>
	 * <b>Amac: </b>TakasBank'ın prosedürünü çağıran metod. <br>
	 * <b>Spect: </b>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV_CALL_TAKAS_DVP_PROC)
	public SP callTakasDvpProc(SP spIn) throws KSPException {
		Connection connection = null;
		PreparedStatement proc = null;
		ResultSet rs = null;
		MkkLogger.log(MkkLevel.INFO, "SV22 callTakasDvpProc metodu " + spIn.getAsString("SENDER_REF") + " basladi.");
		try {
			try {
				connection = JdbcUtil.getConnection(KSPConstants.TakasbankDS);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, "SV22 callTakasDvpProc SENDER_REF: "+spIn.getAsString("SENDER_REF") + "Takasbank baglanti sorunu baglanilan datasource : " + KSPConstants.TakasbankDS + " hata : ", e);
				throw new KSPException(ErrorConstants.M074_errorCode, "TakasBank SyBase veri tabanına bağlantı hatası");
			}

			proc = connection.prepareStatement("{ call Pr_SrvSozlesmeGerceklestir(?,?,?)}");

			if (spIn.existsKey("CHAIN_NO") && spIn.get("CHAIN_NO") != null) {
				proc.setInt(1, spIn.get("CHAIN_NO").toInteger());
				proc.setInt(2, 0);
				proc.setBigDecimal(3, spIn.get("SENDER_REF").toBigDecimal());
			}
			else {
				proc.setInt(1, 0);
				proc.setInt(2, spIn.get("CONTRACT_NO").toInteger());
				proc.setBigDecimal(3, spIn.get("SENDER_REF").toBigDecimal());
			}
			MkkLogger.log(MkkLevel.INFO, "SV22 callTakasDvpProc metodu executeQuery() " + spIn.getAsString("SENDER_REF") + " basladi.");
			rs = proc.executeQuery();
			MkkLogger.log(MkkLevel.INFO, "SV22 callTakasDvpProc metodu executeQuery() " + spIn.getAsString("SENDER_REF") + " bitti.");
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, "SV22 callTakasDvpProc SENDER_REF: "+spIn.getAsString("SENDER_REF")+"  hata " + e.getMessage());
			throw e;
		}
		catch (SQLException e) {
			String errorCode = Integer.toString(e.getErrorCode());

			if (new ErrorCodeModel().findByErrorCode(errorCode) == null) {
				MkkLogger.log(MkkLevel.WARN, "SV22 callTakasDvpProc SENDER_REF: "+spIn.getAsString("SENDER_REF")+" Pr_SrvSozlesmeGerceklestir  hata " + e.getMessage());
				errorCode = ErrorConstants.SVR0_errorCode;
			}
			else 
				MkkLogger.log(MkkLevel.WARN, "SV22 callTakasDvpProc SENDER_REF: "+spIn.getAsString("SENDER_REF")+"  hata " + e.getMessage());
			
			throw new KSPException(errorCode, "");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SV22 callTakasDvpProc SENDER_REF: "+spIn.getAsString("SENDER_REF")+"  hata " + e.getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(proc);
			JdbcUtil.close(connection);
			MkkLogger.log(MkkLevel.INFO, "SV22 callTakasDvpProc metodu " + spIn.getAsString("SENDER_REF") + " bitti.");
		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SV_CALL_TAKAS_TAHVIL_SVRGRUP_PROC <br>
	 * <b>Amac: </b>TakasBank'ın tahvil Pr_KydSvrGrupGercekle prosedürünü çağıran metod. <br>
	 * <b>Spect: </b>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV_CALL_TAKAS_TAHVIL_SVRGRUP_PROC)
	public SP callTakasTahvilSvrGrupProc(SP spIn) throws KSPException {
		Connection connection = null;
		PreparedStatement proc = null;
		ResultSet rs = null;
		MkkLogger.log(MkkLevel.INFO, "SV22 callTakasTahvilSvrGrupProc metodu " + spIn.getAsString("SENDER_REF") + " basladi.");
		try {
			try {
				connection = JdbcUtil.getConnection(KSPConstants.TakasTahvilDS);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.M074_errorCode, "TakasBank SyBase DB_Tahvil veri tabanına bağlantı hatası");
			}

			proc = connection.prepareStatement("{ call Pr_KydSvrGrupGercekle(?,?)}");
			proc.setInt(1, spIn.get("ORDER_SEQ_NO").toInteger());
			proc.setInt(2, spIn.get("SENDER_REF").toInteger());
			MkkLogger.log(MkkLevel.INFO, "SV22 callTakasTahvilSvrGrupProc metodu executeQuery() " + spIn.getAsString("SENDER_REF") + " basladi.");
			rs = proc.executeQuery();
			MkkLogger.log(MkkLevel.INFO, "SV22 callTakasTahvilSvrGrupProc metodu executeQuery() " + spIn.getAsString("SENDER_REF") + " bitti.");
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, "SV22 callTakasTahvilSvrGrupProc SENDER_REF: "+spIn.getAsString("SENDER_REF")+"  hata " + e.getMessage());
			throw e;
		}
		catch (SQLException e) {
			String errorCode = Integer.toString(e.getErrorCode());
			if (new ErrorCodeModel().findByErrorCode(errorCode) == null) {
				MkkLogger.log(MkkLevel.INFO, "SV22 callTakasTahvilSvrGrupProc SENDER_REF: "+spIn.getAsString("SENDER_REF")+ "Pr_KydSvrGrupGercekle  " + spIn.getAsString("ORDER_SEQ_NO") + "," + spIn.getAsString("SENDER_REF")
						+ " hata " + e.getMessage());
				errorCode = ErrorConstants.SVR0_errorCode;
			}else {
				MkkLogger.log(MkkLevel.WARN, "SV22 callTakasTahvilSvrGrupProc SENDER_REF: "+spIn.getAsString("SENDER_REF")+"  hata " + e.getMessage());
			}
			throw new KSPException(errorCode, "");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SV22 callTakasTahvilSvrGrupProc SENDER_REF: "+spIn.getAsString("SENDER_REF")+"  hata " + e.getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(proc);
			JdbcUtil.close(connection);
			MkkLogger.log(MkkLevel.INFO, "SV22 callTakasTahvilSvrGrupProc metodu " + spIn.getAsString("SENDER_REF") + " bitti.");
		}

		return new SP();
	}

}