package tr.com.mkk.ksp.dvp;

import java.math.BigDecimal;
import java.util.List;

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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPClearingDefinedContracts;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author aaytar
 *
 */
@Component(name = MksComponent.DVP)
public class SV127 {

	/**
	 * <b>Servis adi : </b> SV127_CLRD_DVP_MAKE
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.SV127_CLRD_DVP_MAKE)
	public SP processOrder_CLRD_DVP_REQUEST(SP spIn) throws KSPException {

		BigDecimal orderIndex = spIn.get("ORDER_INDEX").toBigDecimal();
		BigDecimal secUnit = spIn.get("SEC_UNIT").toBigDecimal();
		BigDecimal cashAmount = spIn.get("CASH_AMOUNT").toBigDecimal();
		String contractNo = spIn.getAsString("CONTRACT_NO");
		String isin = spIn.getAsString("ISIN");
		String mic = spIn.getAsString("MIC");
		String secAddDef = spIn.getAsString("MKK_INST_ADD_DEF_CODE");
		String msgIdOid = spIn.getAsString("MESSAGE_OID");
		String rcvAccNo = spIn.getAsString("RCV_ACC_NO");
		String rcvSubAccNo = spIn.getAsString("RCV_SUB_ACC_NO");
		String rcvMbrId = spIn.getAsString("RCV_MBR_ID");
		String sdrAccNo = spIn.getAsString("SDR_ACC_NO");
		String sdrSubAccNo = spIn.getAsString("SDR_SUB_ACC_NO");
		String sdrMbrId = spIn.getAsString("SDR_MBR_ID");
		String messageOid = spIn.getAsString("MESSAGE_OID");
		String msgType = spIn.getAsString("TYPE");
		String msgFunction = spIn.getAsString("PURPOSE");
		String sender = spIn.getAsString("SENDER");
		String isPieceBlockage = spIn.getAsString("IS_PIECE_BLOCKAGE");
		String senderBIC = spIn.getAsString("senderBIC");
		String rcvBIC = spIn.getAsString("rcvBIC");
		String blockageTxId = spIn.getAsString("BLOCKAGE_TX_ID");

		String svblkOid = DVPUtil.findInstructionCodeOid(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI);
		String serbSubAccOid = DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST);
		String svblSubAccOid = DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ);
		String msgFuncOid = DVPUtil.getDefinedMsgFunc(KSPConstants.SARTLI_VIRMAN, msgFunction);

		String sdrMbrOid = "";
		String rcvMbrOid = "";
		String clrdMbrOid = "";
		BigDecimal invSettBalance = null;
		Session session = null;

		String text = spIn.getAsString("TEXT");
		String textPart[] = StringUtils.split(text, "/");
		String clrdMbrId = textPart[2].toString();// NETRELA sonraki bilgi
		try {

			if (DVPUtil.getDVPContractByContractNoWithoutSLStat(contractNo) != null)
				throw new KSPException(ErrorConstants.SV44_errorCode, "Sözleşme numarası daha önce kullanılmamış olmalıdır");

			session = HibernateUtil.getSession();
			String sysDate = new MKKDateTime(true).toDateString();
			String sysTime = new MKKDateTime(false).toTimeString();
			String valorDate = MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseMKKDateDashFormattedString(spIn.getAsString("VALOR_DATE")));
			if (!StringUtils.equals(valorDate, new MKKDateTime(true).toDateString()))
				throw new KSPException(ErrorConstants.T028_errorCode, "Valör tarihi güncel sistem tarihine eşit olmalıdır");

			String userType = DVPUtil.getUserType(sender);

			if (clrdMbrId.length() >= 8)
				clrdMbrOid = DVPUtil.getMbrIdOidFromMbrBicCode(clrdMbrId, KSPConstants.BIC_CODE_BRANCH);
			else
				clrdMbrOid = DVPUtil.validateMember(userType, StringUtils.substring(clrdMbrId, clrdMbrId.length() - 3), msgType, msgFunction, mic,
						KSPConstants.SENDER);

			if (StringUtils.isNotBlank(sdrMbrId)) {
				sdrMbrId = StringUtils.substring(sdrMbrId, sdrMbrId.length() - 3);
				sdrMbrOid = DVPUtil.validateMember(userType, sdrMbrId, msgType, msgFunction, mic, KSPConstants.SENDER);
			}
			else if (StringUtils.isNotEmpty(senderBIC)) {
				sdrMbrOid = DVPUtil.getMbrIdOidFromMbrBicCode(senderBIC, KSPConstants.BIC_CODE_BRANCH);

				sdrMbrId = null;
				SP sdrMbrIdSP = DVPUtil.call_ACCOUNT_GET_MEMBER("", sdrMbrOid, "");
				if (sdrMbrIdSP.existsKey("MBR_ID"))
					sdrMbrId = sdrMbrIdSP.getAsString("MBR_ID");
			}

			if (StringUtils.isNotEmpty(rcvMbrId)) {
				rcvMbrId = StringUtils.substring(spIn.getAsString("RCV_MBR_ID"), spIn.getAsString("RCV_MBR_ID").length() - 3);
				rcvMbrOid = DVPUtil.validateMember(userType, rcvMbrId, msgType, msgFunction, mic, KSPConstants.RECEIVER);
			}
			else if (StringUtils.isNotEmpty(rcvBIC)) {
				rcvMbrOid = DVPUtil.getMbrIdOidFromMbrBicCode(rcvBIC, KSPConstants.BIC_CODE_BRANCH);

				rcvMbrId = null;
				SP rcvMbrIdSP = DVPUtil.call_ACCOUNT_GET_MEMBER("", rcvMbrOid, "");
				if (rcvMbrIdSP.existsKey("MBR_ID"))
					rcvMbrId = rcvMbrIdSP.getAsString("MBR_ID");
			}

			if (StringUtils.equals(rcvMbrOid, clrdMbrOid))
				invSettBalance = new BigDecimal(textPart[9].toString());// TONET
																		// ten
																		// sonraki
																		// değer
			else if (StringUtils.equals(sdrMbrOid, clrdMbrOid))
				invSettBalance = new BigDecimal(textPart[6].toString());// TONET
																		// ten
																		// sonraki
																		// değer

			DVPUtil.isDvpCapable(sdrMbrId);
			DVPUtil.isDvpCapable(rcvMbrId);

			String sdrAccOid = DVPUtil.validateAccount(userType, msgType, msgFunction, sdrMbrId, sdrAccNo, KSPConstants.SENDER);
			String rcvAccOid = DVPUtil.validateAccount(userType, msgType, msgFunction, rcvMbrId, rcvAccNo, KSPConstants.RECEIVER);

			String sdrSubAccOid = DVPUtil.getSubAccountFromCode(sdrSubAccNo);
			String rcvSubAccOid = DVPUtil.getSubAccountFromCode(rcvSubAccNo);
			DVPUtil.isSubAccsAuthDefined(sdrSubAccOid, rcvSubAccOid, msgFuncOid, KSPConstants.INPUT);

			String isinMicOid = DVPUtil.validateIsinMic(userType, msgType, msgFunction, mic, isin);
			String saDefOid = DVPUtil.validateAddDefCode(userType, msgType, msgFunction, secAddDef, KSPConstants.SENDER, sdrMbrOid);
			DVPUtil.controlSecurityProcessed(isinMicOid, saDefOid);

			DVPContract dvpCon = null;
			dvpCon = new DVPContract();
			dvpCon.setSdrMbrIdOid(sdrMbrOid);
			dvpCon.setSdrAccIdOid(sdrAccOid);
			dvpCon.setSdrSubAccNoOid(sdrSubAccOid);
			dvpCon.setRcvMbrIdOid(rcvMbrOid);
			dvpCon.setRcvAccIdOid(rcvAccOid);
			dvpCon.setRcvSubAccNoOid(rcvSubAccOid);
			dvpCon.setIsinMicOid(isinMicOid);
			dvpCon.setAddDefCodeOid(saDefOid);
			dvpCon.setValorDate(valorDate);
			dvpCon.setDvpContractNo(contractNo);
			dvpCon.setDvpAmount(secUnit);
			dvpCon.setDvpOpStat(KSPConstants.DVP_OPSTAT_KABULONAY);
			dvpCon.setDvpSource(KSPConstants.DVP_SOURCE_TAKASBANK);
			dvpCon.setAmount(new BigDecimal(0));
			dvpCon.setTransAmount(new BigDecimal(0));
			dvpCon.setIsPieceBlockage(StringUtils.equals(isPieceBlockage, DVPConstants.NOT_PIECE_BLOCKAGE) ? DVPConstants.PIECE_BLOCKAGE_NO
					: DVPConstants.PIECE_BLOCKAGE_YES);
			dvpCon.setMsgIdOid(messageOid);
			dvpCon.setMsgSeqNo(new BigDecimal(contractNo));
			dvpCon.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			dvpCon.setCashAmount(cashAmount);
			dvpCon.setBlockageTxId(blockageTxId);
			session.save(dvpCon);
			session.flush();

			/**
			 * Toplam borç hesaplanır.
			 */
			List<?> instructions = DVPUtil.findInstruction(valorDate, clrdMbrOid, dvpCon.getIsinMicOid(),
					KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI,
					dvpCon.getAddDefCodeOid());

			BigDecimal sumDebit = new BigDecimal(0);
			for (int i = 0; i < instructions.size(); i++) {
				Instruction instYBSAC = session.get(Instruction.class, instructions.get(i).toString());

				// ybsac talimatının locklanması
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(instYBSAC);
					session.refresh(instYBSAC);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				SP spInst = DVPUtil.findInstructionByOid(instructions.get(i).toString());
				sumDebit = sumDebit.add(spInst.get("REMAINDER").toBigDecimal());
			}
			/**
			 * Toplam alacak hesaplanır.
			 */
			instructions = DVPUtil.findInstruction(valorDate, clrdMbrOid, dvpCon.getIsinMicOid(),
					KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI,
					dvpCon.getAddDefCodeOid());

			BigDecimal sumCredit = new BigDecimal(0);
			for (int i = 0; i < instructions.size(); i++) {
				// ybalc talimatının locklanması
				Instruction instYBALC = session.get(Instruction.class, instructions.get(i).toString());
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(instYBALC);
					session.refresh(instYBALC);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}
				SP spInst = DVPUtil.findInstructionByOid(instructions.get(i).toString());
				sumCredit = sumCredit.add(spInst.get("REMAINDER").toBigDecimal());
			}

			/**
			 * Alacaklı için 'C', borçlu için 'D', borcu ve alacağı eşit olanlar için C bildirilir.
			 */
			if (sumCredit.compareTo(sumDebit) == 1)
				spIn.put("MBR_SETT_STAT", "C");
			else if (sumDebit.compareTo(sumCredit) == 1)
				spIn.put("MBR_SETT_STAT", "D");
			else
				spIn.put("MBR_SETT_STAT", "C");

			spIn.put("MBR_SETT_BALANCE", sumCredit.subtract(sumDebit).abs());

			boolean yatirimciBorclu = true;
			BigDecimal blockAmount = new BigDecimal(0);

			String instId = DVPUtil.getTalimatID();
			int instSeqNo = 0;

			/**
			 * Takasa tanımlayan sözleşmenin alan tarafı ise
			 */
			if (dvpCon.getRcvMbrIdOid().equals(clrdMbrOid)) {
				/**
				 * Yatırımcının toplam borcu sorgulanır.(YBSAC talimatları)
				 */

				String ybsacOid = DVPUtil.findInstructionCodeOid(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI);
				List<?> ybsacList = DVPUtil.findInstruction(valorDate,
						clrdMbrOid,
						dvpCon.getIsinMicOid(),
						ybsacOid,
						saDefOid,
						dvpCon.getRcvAccIdOid(),
						KSPConstants.BAKIYE_BEKLEYEN);
				int ybsacCount = ybsacList.size();
				BigDecimal ybsacAmount = new BigDecimal(0);
				SP ybsacSP = new SP();
				for (int i = 0; i < ybsacCount; i++) {
					// ybsac talimatının locklanması
					Instruction instYBSAC2 = session.get(Instruction.class, (String) ybsacList.get(i));

					try {
						session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(instYBSAC2);
						session.refresh(instYBSAC2);
					}
					catch (HibernateException e) {
						throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
					}

					ybsacSP = DVPUtil.findInstructionByOid((String) ybsacList.get(i));
					ybsacAmount = ybsacAmount.add(ybsacSP.get("REMAINDER").toBigDecimal());
					DVPUtil.cancelInstruction((String) ybsacList.get(i), KSPConstants.KALAN_IPTAL, msgIdOid);
				}
				if (ybsacCount == 0)
					throw new KSPException(ErrorConstants.SV20_errorCode, "Sözleşmede geçen kıymet alan yatırımcının "
							+ valorDate + " + " + mic + " + " + isin + " + " + secAddDef
							+ "a ait tanımlı Takas Amaçlı Virman Blokaj Çözme Talimatı olmalıdır.");

				if (invSettBalance.compareTo(ybsacAmount) == 1)
					throw new KSPException(ErrorConstants.SV85_errorCode);
				/**
				 * Üyenin borcu sorgulanır.(TBRCK talimatları)
				 */
				List<?> tbrckList = DVPUtil.findInstruction(valorDate,
						clrdMbrOid,
						dvpCon.getIsinMicOid(),
						KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU,
						saDefOid);

				int tbrckCount = tbrckList.size();
				BigDecimal tbrckAmount = new BigDecimal(0);
				int tbrckIndex = -1;
				int k = 0;
				SP tbrckBBSp = new SP();
				// tbrck talimat toplamının bulunması
				for (int i = 0; i < tbrckList.size(); i++) {
					Instruction instTBRCK = session.get(Instruction.class, tbrckList.get(i).toString());

					// tbrck talimatının locklanması
					try {
						session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(instTBRCK);
						session.refresh(instTBRCK);
					}
					catch (HibernateException e) {
						throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
					}

					SP tbrckSP = DVPUtil.findInstructionByOid((String) tbrckList.get(i));
					String instStat = tbrckSP.getAsString("INST_STAT");
					if (instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)) {
						tbrckAmount = tbrckAmount.add(tbrckSP.get("REMAINDER").toBigDecimal());
						tbrckIndex = i;
						tbrckBBSp.put("TABLE", k, "OBJID", (String) tbrckList.get(i));
						k++;

					}
				}
				if (invSettBalance.compareTo(tbrckAmount) == 1)
					throw new KSPException(ErrorConstants.SV85_errorCode);

				for (int i = 0; i < tbrckBBSp.getSize("TABLE"); i++) {
					DVPUtil.cancelInstruction(tbrckBBSp.getAsString("TABLE", i, "OBJID"), KSPConstants.KALAN_IPTAL, msgIdOid);
				}

				if (tbrckCount == 0 || tbrckIndex == -1)
					throw new KSPException(ErrorConstants.SV39_errorCode, valorDate + " + " + mic + " + " + isin + " + " + secAddDef
							+ "'a ait aracı kurumun Aracı Kurum Takasbank'a Borçlu Talimatı olmalıdır.");

				/**
				 * Yatırımcı durum adedi(invSettBalance) YBSAC ve TBRCK miktarlarının küçük olanıdır. Bu değer TakasBank'a gönderilecek. Yatırımcı durum adedi ve mesajda gönderilen miktar arasında
				 * karşılaştırma yapılarak blokeye alınacak miktar bulunur. Bloke miktarı kadar SB kodlu talimat yaratılır. Eğer YBSAC ve TBRCK miktarları bloke miktarından daha büyük ise aradaki fark
				 * kadar GI durumlu talimatlar yaratılır.
				 */

				if (secUnit.compareTo(invSettBalance) == 1)
					blockAmount = invSettBalance;
				else
					blockAmount = secUnit;

				DVPUtil.createInstruction(instId,
						++instSeqNo,
						ybsacOid,
						blockAmount,
						sysDate,
						sysTime,
						ybsacSP.getAsString("VL_END_DATE"),
						ybsacSP.getAsString("FROM_MBR_OID"),
						ybsacSP.getAsString("RCV_MBR_OID"),
						ybsacSP.getAsString("FROM_ACC_OID"),
						ybsacSP.getAsString("RCV_ACC_OID"),
						ybsacSP.getAsString("FROM_SUBACC_OID"),
						ybsacSP.getAsString("RCV_SUBACC_OID"),
						ybsacSP.getAsString("ISIN_MIC_OID"),
						ybsacSP.getAsString("ADD_DEF_CODE_OID"),
						msgIdOid,
						dvpCon.getDvpContractNo(),
						KSPConstants.SARTLI_BLOKE, KSPConstants.EVET);

				instId = DVPUtil.getTalimatID();
				DVPUtil.createInstruction(instId,
						++instSeqNo,
						svblkOid,
						secUnit,
						sysDate,
						sysTime,
						valorDate.toString(),
						sdrMbrOid,
						sdrMbrOid,
						sdrAccOid,
						sdrAccOid,
						serbSubAccOid,
						svblSubAccOid,
						isinMicOid,
						saDefOid,
						msgIdOid,
						dvpCon.getDvpContractNo(),
						KSPConstants.ILK_GIRIS, KSPConstants.HAYIR);
				if (ybsacAmount.compareTo(blockAmount) == 1) {
					instId = DVPUtil.getTalimatID();
					DVPUtil.createInstruction(instId,
							++instSeqNo,
							ybsacOid,
							ybsacAmount.subtract(blockAmount),
							sysDate,
							sysTime,
							ybsacSP.getAsString("VL_END_DATE"),
							ybsacSP.getAsString("FROM_MBR_OID"),
							ybsacSP.getAsString("RCV_MBR_OID"),
							ybsacSP.getAsString("FROM_ACC_OID"),
							ybsacSP.getAsString("RCV_ACC_OID"),
							ybsacSP.getAsString("FROM_SUBACC_OID"),
							ybsacSP.getAsString("RCV_SUBACC_OID"),
							ybsacSP.getAsString("ISIN_MIC_OID"),
							ybsacSP.getAsString("ADD_DEF_CODE_OID"),
							msgIdOid,
							dvpCon.getDvpContractNo(),
							KSPConstants.ILK_GIRIS, KSPConstants.EVET);
				}

				String tbrckOid = DVPUtil.findInstructionCodeOid(KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU);
				SP tbrckSP = DVPUtil.findInstructionByOid((String) tbrckList.get(tbrckIndex));
				instId = DVPUtil.getTalimatID();
				DVPUtil.createInstruction(instId,
						++instSeqNo,
						tbrckOid,
						blockAmount,
						sysDate,
						sysTime,
						tbrckSP.getAsString("VL_END_DATE"),
						tbrckSP.getAsString("FROM_MBR_OID"),
						tbrckSP.getAsString("RCV_MBR_OID"),
						tbrckSP.getAsString("FROM_ACC_OID"),
						tbrckSP.getAsString("RCV_ACC_OID"),
						tbrckSP.getAsString("FROM_SUBACC_OID"),
						tbrckSP.getAsString("RCV_SUBACC_OID"),
						tbrckSP.getAsString("ISIN_MIC_OID"),
						tbrckSP.getAsString("ADD_DEF_CODE_OID"),
						msgIdOid,
						dvpCon.getDvpContractNo(),
						KSPConstants.SARTLI_BLOKE, KSPConstants.EVET);

				if (tbrckAmount.compareTo(blockAmount) == 1) {
					instId = DVPUtil.getTalimatID();
					DVPUtil.createInstruction(instId,
							++instSeqNo,
							tbrckOid,
							tbrckAmount.subtract(blockAmount),
							sysDate,
							sysTime,
							tbrckSP.getAsString("VL_END_DATE"),
							tbrckSP.getAsString("FROM_MBR_OID"),
							tbrckSP.getAsString("RCV_MBR_OID"),
							tbrckSP.getAsString("FROM_ACC_OID"),
							tbrckSP.getAsString("RCV_ACC_OID"),
							tbrckSP.getAsString("FROM_SUBACC_OID"),
							tbrckSP.getAsString("RCV_SUBACC_OID"),
							tbrckSP.getAsString("ISIN_MIC_OID"),
							tbrckSP.getAsString("ADD_DEF_CODE_OID"),
							msgIdOid,
							dvpCon.getDvpContractNo(),
							KSPConstants.ILK_GIRIS, KSPConstants.EVET);
				}
			}
			/**
			 * Takasa tanımlayan sözleşmenin gönderen tarafı ise
			 */
			else if (dvpCon.getSdrMbrIdOid().equals(clrdMbrOid)) {
				yatirimciBorclu = false;

				/**
				 * Yatırımcının toplam alacağı hesaplanır.
				 */
				String ybalcOid = DVPUtil.findInstructionCodeOid(KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
				List<?> ybalcList = DVPUtil.findInstruction(valorDate,
						clrdMbrOid,
						dvpCon.getIsinMicOid(),
						ybalcOid,
						saDefOid,
						dvpCon.getSdrAccIdOid(),
						KSPConstants.BAKIYE_BEKLEYEN);
				int ybalcCount = ybalcList.size();

				SP ybalcSP = new SP();
				BigDecimal ybalcAmount = new BigDecimal(0);
				for (int i = 0; i < ybalcCount; i++) {
					// ybalc talimatının locklanması
					Instruction instYBALC = session.get(Instruction.class, (String) ybalcList.get(i));
					try {
						session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(instYBALC);
						session.refresh(instYBALC);
					}
					catch (HibernateException e) {
						throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
					}

					ybalcSP = DVPUtil.findInstructionByOid((String) ybalcList.get(i));
					ybalcAmount = ybalcAmount.add(ybalcSP.get("REMAINDER").toBigDecimal());

					DVPUtil.cancelInstruction((String) ybalcList.get(i), KSPConstants.KALAN_IPTAL, msgIdOid);
				}

				if (ybalcCount == 0) {
					List<?> ybalcNonAddDefList = DVPUtil.findInstruction(valorDate,
							clrdMbrOid,
							dvpCon.getIsinMicOid(),
							ybalcOid,
							"",
							dvpCon.getSdrAccIdOid(),
							KSPConstants.BAKIYE_BEKLEYEN);

					if (ybalcNonAddDefList != null && ybalcNonAddDefList.size() > 0) {
						throw new KSPException(ErrorConstants.SV79_errorCode, "SV kontrol  utilityde değişiklik oldu.");
					}

					throw new KSPException(ErrorConstants.SV19_errorCode, "Sözleşmede geçen kıymet gönderen yatırımcının "
							+ valorDate + " + " + mic + " + " + isin + " + " + secAddDef
							+ "'a ait tanımlı Yatırımcı Alacak Aktarım Talimatı olmalıdır.");
				}
				if (invSettBalance.compareTo(ybalcAmount) == 1)
					throw new KSPException(ErrorConstants.SV85_errorCode);

				/**
				 * Mesajdaki gönderelin takas tanımlılık miktarı ile yatırımcının takastan alacağı karşılaştırılarak bloke edilecek miktar hesaplanır.
				 */
				if (invSettBalance.compareTo(ybalcAmount) == 1)
					blockAmount = ybalcAmount;
				else
					blockAmount = invSettBalance;
				instId = DVPUtil.getTalimatID();
				DVPUtil.createInstruction(instId,
						++instSeqNo,
						ybalcOid,
						blockAmount,
						sysDate,
						sysTime,
						ybalcSP.getAsString("VL_END_DATE"),
						ybalcSP.getAsString("FROM_MBR_OID"),
						ybalcSP.getAsString("RCV_MBR_OID"),
						ybalcSP.getAsString("FROM_ACC_OID"),
						ybalcSP.getAsString("RCV_ACC_OID"),
						ybalcSP.getAsString("FROM_SUBACC_OID"),
						ybalcSP.getAsString("RCV_SUBACC_OID"),
						ybalcSP.getAsString("ISIN_MIC_OID"),
						ybalcSP.getAsString("ADD_DEF_CODE_OID"),
						msgIdOid,
						dvpCon.getDvpContractNo(),
						KSPConstants.SARTLI_BLOKE, KSPConstants.EVET);

				if (ybalcAmount.compareTo(invSettBalance) == 1) {
					instId = DVPUtil.getTalimatID();
					DVPUtil.createInstruction(instId,
							++instSeqNo,
							ybalcOid,
							ybalcAmount.subtract(invSettBalance),
							sysDate,
							sysTime,
							ybalcSP.getAsString("VL_END_DATE"),
							ybalcSP.getAsString("FROM_MBR_OID"),
							ybalcSP.getAsString("RCV_MBR_OID"),
							ybalcSP.getAsString("FROM_ACC_OID"),
							ybalcSP.getAsString("RCV_ACC_OID"),
							ybalcSP.getAsString("FROM_SUBACC_OID"),
							ybalcSP.getAsString("RCV_SUBACC_OID"),
							ybalcSP.getAsString("ISIN_MIC_OID"),
							ybalcSP.getAsString("ADD_DEF_CODE_OID"),
							msgIdOid,
							dvpCon.getDvpContractNo(),
							KSPConstants.ILK_GIRIS, KSPConstants.EVET);

					instId = DVPUtil.getTalimatID();

				}
				if (secUnit.compareTo(invSettBalance) == 1) {
					DVPUtil.createInstruction(instId,
							++instSeqNo,
							svblkOid,
							secUnit.subtract(invSettBalance),
							sysDate,
							sysTime,
							valorDate.toString(),
							sdrMbrOid,
							sdrMbrOid,
							sdrAccOid,
							sdrAccOid,
							serbSubAccOid,
							svblSubAccOid,
							isinMicOid,
							saDefOid,
							msgIdOid,
							dvpCon.getDvpContractNo(),
							KSPConstants.ILK_GIRIS, KSPConstants.HAYIR);
					MkkLogger.log(MkkLevel.INFO, "instId: " + instId + " insCodeOid: " + svblkOid + " status: " + KSPConstants.SARTLI_BLOKE
							+ " bilgileri ile talimat kaydı oluşturuldu.");
				}

				if (secUnit.compareTo(invSettBalance) == 1 || secUnit.compareTo(invSettBalance) == 0) {
					instId = DVPUtil.getTalimatID();
					DVPUtil.createInstruction(instId,
							++instSeqNo,
							svblkOid,
							invSettBalance,
							sysDate,
							sysTime,
							valorDate.toString(),
							sdrMbrOid,
							sdrMbrOid,
							sdrAccOid,
							sdrAccOid,
							serbSubAccOid,
							svblSubAccOid,
							isinMicOid,
							saDefOid,
							msgIdOid,
							dvpCon.getDvpContractNo(),
							KSPConstants.SARTLI_BLOKE, KSPConstants.HAYIR);
					MkkLogger.log(MkkLevel.INFO, "instId: " + instId + " insCodeOid: " + svblkOid + " status: " + KSPConstants.SARTLI_BLOKE
							+ " bilgileri ile talimat kaydı oluşturuldu.");
				}
				if (secUnit.compareTo(invSettBalance) == 0) {
					SP notifSP = new SP();
					notifSP.putAll(spIn);
					notifSP.put("MKK_INST_SENDER_REF", spIn.getAsString("SENDER_REFERENCE"));
					notifSP.remove("MSG_FUNCTION_OID");
					notifSP.remove("PURPOSE");
					notifSP.put("PURPOSE", DVPConstants.PURPOSE_SEND_RESERVATION_EQUAL_BISTECH);
					DVPUtil.makeNotification(ErrorConstants._0000_errorCode, notifSP);
				}
			}
			else
				throw new KSPException(ErrorConstants.MF18_errorCode,
						"Takasa tanımlayan üye kodu, kıymet gönderen yada kıymet alan üye kodundan biri olmalıdır");

			DVPClearingDefinedContracts dvpcc = new DVPClearingDefinedContracts();
			dvpcc.setClrdAmount(blockAmount);
			dvpcc.setInvSettBalance(invSettBalance);
			dvpcc.setDvpContractNoOid(dvpCon.getObjid());
			dvpcc.setValorDate(valorDate);
			dvpcc.setMsgSeqNo(orderIndex);
			dvpcc.setMsgIdOid(msgIdOid);
			dvpcc.setClrdMbrIdOid(clrdMbrOid);
			dvpcc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(dvpcc);

			if (yatirimciBorclu)
				spIn.put("INV_SETT_STAT", "D");
			else
				spIn.put("INV_SETT_STAT", "C");

			DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spIn;
	}

}