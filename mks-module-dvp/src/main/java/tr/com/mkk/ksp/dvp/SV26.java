package tr.com.mkk.ksp.dvp;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPClearingDefinedContracts;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.instruction.orm.Instruction;

@Component(name = MksComponent.DVP)
public class SV26 {

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void processOrder_CLRD_DVP_REQUEST_validate(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi : </b> SV_WS_CLRD_DVP_REQUEST <br>
	 * <b>Amac : </b> Takasa tanımlılık işlemleri sözleşmenin alanı ve göndereni
	 * için farklı yapılır. Sözleşmenin gönderen tarafının takasa tanımlı olması
	 * borcun takastan gelecek kıymetlerle kapanacak olmasıdır. Sözleşmenin
	 * göndereni takasa tanımlanırsa gönderen tarafın Takastan alacağı olması
	 * gereklidir. Takastan alacağı mesajda gönderilen miktardan küçükse toplam
	 * alacak bloke edilir.(SB kodlu talimat üretilmesi) Eğer yatırımcının
	 * takastan alacağı mesajda gönderilen miktardan büyükse mesajdaki miktar
	 * kadar blokeye alınır. Aradaki fark kadar ilk giriş(GI) durumlu talimat
	 * yaratılır. Hesaplanan takasa tanımlılık miktarı kadar SB kodlu SVBLK
	 * talimatı yaratılır. SVBLK talimatının miktarı takasa tanımlılık
	 * miktarından büyükse farka kadar ilk giriş(GI) durumlu talimat yaratılır.
	 * Sözleşmenin alan tarafının takasa tanımlanması sözleşmeden gelen
	 * kıymetlerin takasa gidecek olmasıdır. Alan tarafın takası tanımlanması
	 * için takasa borç kaydının olması gereklidir. YBSAC,TBRCK ve mesajda
	 * gönderilen miktar arasındaki en küçük değer takasa tanımlılık miktarı
	 * olarak hesaplanır. Hesaplanan miktar kadar SB kodlu YBSAC ve TBRCK
	 * talimatı yaratılır. YBSAC ve TBRCK miktarları hesaplanan miktardan
	 * büyükse aradaki fark kadar ilk giriş(GI) kodlu talimat yaratılır. <br>
	 * <b>Spect: </b> SV26 SV TAKASA TANIMLAMA TALEP
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.SV_WS_CLRD_DVP_REQUEST, validatorMethod = "processOrder_CLRD_DVP_REQUEST_validate")
	public SP processOrder_CLRD_DVP_REQUEST(SP spIn) throws KSPException {
		String orderIndex = spIn.getAsString("ORDER_INDEX");
		String clrdMbrId = spIn.getAsString("CLRD_MBR_ID");
		String contractNo = spIn.getAsString("CONTRACT_NO");
		String isin = spIn.getAsString("ISIN");
		String mic = spIn.getAsString("MIC");
		String secAddDef = spIn.getAsString("SEC_ADD_DEF");
		BigDecimal secUnit = spIn.get("CLRD_SEC_UNIT").toBigDecimal();
		String valorDateStr = spIn.getAsString("VALOR_DATE");
		String msgIdOid = spIn.getAsString("MESSAGE_OID");

		String msgType = KSPConstants.SARTLI_VIRMAN;
		String msgFunction = DVPConstants.PURPOSE_REQUEST_LINK_DVP;

		/**
		 * Doğru çalışması için XML'de gönderilen verilerin sözleşmedekilerle aynı olması gerekli
		 */
		try {
			spIn.put("MSG_FUNCTION_OID", DVPUtil.getDefinedMsgFunc(KSPConstants.SARTLI_VIRMAN, DVPConstants.PURPOSE_CLRD_DVP_REQUEST));
			spIn.put("PURPOSE", DVPConstants.PURPOSE_CLRD_DVP_REQUEST);
			spIn.put("TYPE", KSPConstants.SARTLI_VIRMAN);

			Session session = HibernateUtil.getSession();
			
			String msgFuncOid = DVPUtil.getDefinedMsgFunc(msgType, msgFunction);

			MKKDateTime valorDate = new MKKDateTime(valorDateStr);
			String sysDate = new MKKDateTime(true).toDateString();
			String sysTime = new MKKDateTime(false).toTimeString();

			if (!MKKDateTimeUtil.isEqualsDate(valorDate, new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.T028_errorCode, "Valör tarihi güncel sistem tarihine eşit olmalıdır");

			DVPContract dvpc = DVPUtil.getDVPContractByContractNo(contractNo, "");
			if (dvpc == null)
				throw new KSPException(ErrorConstants.SV37_errorCode, "Sözleşme numarası kayıtlı olmalıdır");

			String userType = DVPUtil.getUserType(spIn.getAsString("SENDER"));

			String clrdMbrOid = DVPUtil.validateMember(userType, clrdMbrId, msgType, msgFunction, mic, KSPConstants.SENDER);
			DVPUtil.validateMemberByOid(userType, dvpc.getSdrMbrIdOid(), msgType, msgFunction, mic, KSPConstants.SENDER);
			DVPUtil.validateMemberByOid(userType, dvpc.getRcvMbrIdOid(), msgType, msgFunction, mic, KSPConstants.SENDER);
			DVPUtil.validateAccountByAccOid(userType, msgType, msgFunction, dvpc.getSdrAccIdOid(), KSPConstants.SENDER);
			DVPUtil.validateIsinMic(userType, msgType, msgFunction, mic, isin);
			String sadOid = DVPUtil.validateAddDefCode(userType, msgType, msgFunction, secAddDef, KSPConstants.SENDER, dvpc.getSdrMbrIdOid());
			DVPUtil.controlSecurityProcessed(dvpc.getIsinMicOid(), dvpc.getAddDefCodeOid());
			DVPUtil.isDvpCapableByOid(dvpc.getSdrMbrIdOid());
			DVPUtil.isDvpCapableByOid(dvpc.getRcvMbrIdOid());
			DVPUtil.isSubAccsAuthDefined(dvpc.getSdrSubAccNoOid(), dvpc.getRcvSubAccNoOid(), msgFuncOid, KSPConstants.INPUT);

			/**
			 * Takasa tanımlılık talep işleminde üye ve yatırımcı borç/alacak
			 * bilgikleri TakasBank'a bildirilir. Bu borç/alacak bilgilerine
			 * göre TVS Takasa tanımlılık gerçekleştirmede takasa tanımlılık
			 * miktarını değiştirir.
			 */

			/**
			 * Toplam borç hesaplanır.
			 */
			List instructions = DVPUtil.findInstruction(valorDateStr, clrdMbrOid, dvpc.getIsinMicOid(),
					KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI,
					dvpc.getAddDefCodeOid());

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
			instructions = DVPUtil.findInstruction(valorDateStr, clrdMbrOid, dvpc.getIsinMicOid(),
					KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI,
					dvpc.getAddDefCodeOid());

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
			 * Alacaklı için 'C', borçlu için 'D', borcu ve alacağı eşit olanlar
			 * için C bildirilir.
			 */
			if (sumCredit.compareTo(sumDebit) == 1)
				spIn.put("MBR_SETT_STAT", "C");
			else if (sumDebit.compareTo(sumCredit) == 1)
				spIn.put("MBR_SETT_STAT", "D");
			else
				spIn.put("MBR_SETT_STAT", "C");

			spIn.put("MBR_SETT_BALANCE", sumCredit.subtract(sumDebit).abs());

			BigDecimal invSettBalance = new BigDecimal("0");

			boolean yatirimciBorclu = true;

			BigDecimal blockAmount = new BigDecimal(0);

			String instId = DVPUtil.getTalimatID();
			int instSeqNo = 0;

			/**
			 * Takasa tanımlayan sözleşmenin alan tarafı ise
			 */
			if (dvpc.getRcvMbrIdOid().equals(clrdMbrOid)) {
				/**
				 * Yatırımcının toplam borcu sorgulanır.(YBSAC talimatları)
				 */

				String ybsacOid = DVPUtil.findInstructionCodeOid(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI);
				List ybsacList = DVPUtil.findInstruction(valorDateStr,
						clrdMbrOid,
						dvpc.getIsinMicOid(),
						ybsacOid,
						sadOid,
						dvpc.getRcvAccIdOid(),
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
							+ valorDateStr + " + " + mic + " + " + isin + " + " + secAddDef
							+ "a ait tanımlı Takas Amaçlı Virman Blokaj Çözme Talimatı olmalıdır.");

				/**
				 * Üyenin borcu sorgulanır.(TBRCK talimatları)
				 */
				List tbrckList = DVPUtil.findInstruction(valorDateStr,
						clrdMbrOid,
						dvpc.getIsinMicOid(),
						KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU,
						sadOid);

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

				for (int i = 0; i < tbrckBBSp.getSize("TABLE"); i++) {
					DVPUtil.cancelInstruction(tbrckBBSp.getAsString("TABLE", i, "OBJID"), KSPConstants.KALAN_IPTAL, msgIdOid);
				}

				if (tbrckCount == 0 || tbrckIndex == -1)
					throw new KSPException(ErrorConstants.SV39_errorCode, valorDateStr + " + " + mic + " + " + isin + " + " + secAddDef
							+ "'a ait aracı kurumun Aracı Kurum Takasbank'a Borçlu Talimatı olmalıdır.");

				/**
				 * Yatırımcı durum adedi(invSettBalance) YBSAC ve TBRCK
				 * miktarlarının küçük olanıdır. Bu değer TakasBank'a
				 * gönderilecek. Yatırımcı durum adedi ve mesajda gönderilen
				 * miktar arasında karşılaştırma yapılarak blokeye alınacak
				 * miktar bulunur. Bloke miktarı kadar SB kodlu talimat
				 * yaratılır. Eğer YBSAC ve TBRCK miktarları bloke miktarından
				 * daha büyük ise aradaki fark kadar GI durumlu talimatlar
				 * yaratılır.
				 */
				if (ybsacAmount.compareTo(tbrckAmount) == 1)
					invSettBalance = tbrckAmount;
				else
					invSettBalance = ybsacAmount;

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
						orderIndex,
						KSPConstants.SARTLI_BLOKE, KSPConstants.EVET);

				if (ybsacAmount.compareTo(blockAmount) == 1) {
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
							orderIndex,
							KSPConstants.ILK_GIRIS, KSPConstants.EVET);
				}

				String tbrckOid = DVPUtil.findInstructionCodeOid(KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU);
				SP tbrckSP = DVPUtil.findInstructionByOid((String) tbrckList.get(tbrckIndex));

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
						orderIndex,
						KSPConstants.SARTLI_BLOKE, KSPConstants.EVET);

				if (tbrckAmount.compareTo(blockAmount) == 1) {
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
							orderIndex,
							KSPConstants.ILK_GIRIS, KSPConstants.EVET);
				}
			}
			/**
			 * Takasa tanımlayan sözleşmenin gönderen tarafı ise
			 */
			else if (dvpc.getSdrMbrIdOid().equals(clrdMbrOid)) {
				yatirimciBorclu = false;

				/**
				 * Yatırımcının toplam alacağı hesaplanır.
				 */
				String ybalcOid = DVPUtil.findInstructionCodeOid(KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
				List ybalcList = DVPUtil.findInstruction(valorDateStr,
						clrdMbrOid,
						dvpc.getIsinMicOid(),
						ybalcOid,
						sadOid,
						dvpc.getSdrAccIdOid(),
						KSPConstants.BAKIYE_BEKLEYEN);
				int ybalcCount = ybalcList.size();

				SP ybalcSP = new SP();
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
					invSettBalance = invSettBalance.add(ybalcSP.get("REMAINDER").toBigDecimal());
					DVPUtil.cancelInstruction((String) ybalcList.get(i), KSPConstants.KALAN_IPTAL, msgIdOid);
				}

				if (ybalcCount == 0) {

					List ybalcNonAddDefList = DVPUtil.findInstruction(valorDateStr,
							clrdMbrOid,
							dvpc.getIsinMicOid(),
							ybalcOid,
							"",
							dvpc.getSdrAccIdOid(),
							KSPConstants.BAKIYE_BEKLEYEN);

					if (ybalcNonAddDefList != null && ybalcNonAddDefList.size() > 0) {
						throw new KSPException(ErrorConstants.SV79_errorCode, "SV kontrol  utilityde değişiklik oldu.");
					}

					throw new KSPException(ErrorConstants.SV19_errorCode, "Sözleşmede geçen kıymet gönderen yatırımcının "
							+ valorDateStr + " + " + mic + " + " + isin + " + " + secAddDef
							+ "'a ait tanımlı Yatırımcı Alacak Aktarım Talimatı olmalıdır.");
				}
				/**
				 * Mesajdaki gönderelin takas tanımlılık miktarı ile
				 * yatırımcının takastan alacağı karşılaştırılarak bloke
				 * edilecek miktar hesaplanır.
				 */
				if (secUnit.compareTo(invSettBalance) == 1)
					blockAmount = invSettBalance;
				else
					blockAmount = secUnit;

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
						orderIndex,
						KSPConstants.SARTLI_BLOKE, KSPConstants.EVET);

				if (invSettBalance.compareTo(secUnit) == 1) {
					DVPUtil.createInstruction(instId,
							++instSeqNo,
							ybalcOid,
							invSettBalance.subtract(secUnit),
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
							orderIndex,
							KSPConstants.ILK_GIRIS, KSPConstants.EVET);
				}

				boolean exist = false;

				/**
				 * SVBLK talimatları sorgulanır. SVBLK talimatları sözleşmenin
				 * girildiği mesajın objid'si ile ilişkilendirilmiştir.
				 */
				SP svblkList = DVPUtil.findInstructionByMsgOid(dvpc.getMsgIdOid(), dvpc.getMsgSeqNo());
				int svblkCount = svblkList.getSize("INST_TABLE");
				String svblkOid = DVPUtil.findInstructionCodeOid(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI);

				String instOid = "", instStat = "";
				BigDecimal svblkAmount = new BigDecimal(0);

				SP svblkSP = new SP();

				for (int i = 0; i < svblkCount; i++) {

					// svblk talimatının locklanması
					Instruction instSVBLK = session.get(Instruction.class, svblkList.getAsString("INST_TABLE", i, "INST_OID"));
					try {
						session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(instSVBLK);
						session.refresh(instSVBLK);
					}
					catch (HibernateException e) {
						throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
					}

					if (!svblkList.getAsString("INST_TABLE", i, "INST_CODE_OID").equals(svblkOid))
						continue;

					instStat = svblkList.getAsString("INST_TABLE", i, "INST_STAT");

					/**
					 * SVBLK talimatlarının GO ve BB durumunda olanları dikkate
					 * alınacak.
					 */
					if (!instStat.equals(KSPConstants.ON_GIRIS) && !instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)
							&& !instStat.equals(KSPConstants.BEKLEYEN) && !instStat.equals(KSPConstants.BAKIYE_HAZIR))
						continue;

					exist = true;

					instOid = svblkList.getAsString("INST_TABLE", i, "INST_OID");

					if (svblkSP.isEmpty())
						svblkSP = DVPUtil.findInstructionByOid(instOid);

					BigDecimal amount = svblkList.get("INST_TABLE", i, "INST_AMOUNT").toBigDecimal();
					BigDecimal remainder = svblkList.get("INST_TABLE", i, "INST_REMAINDER").toBigDecimal();

					/**
					 * SVBLK talimatlarının AMOUNT ve REMAINDER alanlarının eşit
					 * olması gerekiyor.
					 */
					if (!amount.equals(remainder))
						throw new KSPException(ErrorConstants.SV52_errorCode, "Borç kapama yapılmış");

					svblkAmount = svblkAmount.add(amount);

					DVPUtil.cancelInstruction(instOid, KSPConstants.KALAN_IPTAL, msgIdOid);

				}

				if (!exist)
					throw new KSPException(ErrorConstants.SV45_errorCode,
							"Bakiye bekleyen durumunda SARTLI_VIRMAN BLOKAJINA ALMA_TALIMATI bulunamadı.");

				/**
				 * Bloke edilecek kadar SB durum kodlu, Toplam SVBLK
				 * miktarı-Bloke miktarı kadar GI durum kodlu talimatlar
				 * yaratılır.
				 */
				DVPUtil.createInstruction(instId,
						++instSeqNo,
						svblkOid,
						blockAmount,
						sysDate,
						sysTime,
						svblkSP.getAsString("VL_END_DATE"),
						svblkSP.getAsString("FROM_MBR_OID"),
						svblkSP.getAsString("RCV_MBR_OID"),
						svblkSP.getAsString("FROM_ACC_OID"),
						svblkSP.getAsString("RCV_ACC_OID"),
						svblkSP.getAsString("FROM_SUBACC_OID"),
						svblkSP.getAsString("RCV_SUBACC_OID"),
						svblkSP.getAsString("ISIN_MIC_OID"),
						svblkSP.getAsString("ADD_DEF_CODE_OID"),
						dvpc.getMsgIdOid(),
						dvpc.getMsgSeqNo().toString(),
						KSPConstants.SARTLI_BLOKE, KSPConstants.EVET);

				if (svblkAmount.compareTo(blockAmount) == 1) {
					DVPUtil.createInstruction(instId,
							++instSeqNo,
							svblkOid,
							svblkAmount.subtract(blockAmount),
							sysDate,
							sysTime,
							svblkSP.getAsString("VL_END_DATE"),
							svblkSP.getAsString("FROM_MBR_OID"),
							svblkSP.getAsString("RCV_MBR_OID"),
							svblkSP.getAsString("FROM_ACC_OID"),
							svblkSP.getAsString("RCV_ACC_OID"),
							svblkSP.getAsString("FROM_SUBACC_OID"),
							svblkSP.getAsString("RCV_SUBACC_OID"),
							svblkSP.getAsString("ISIN_MIC_OID"),
							svblkSP.getAsString("ADD_DEF_CODE_OID"),
							dvpc.getMsgIdOid(),
							dvpc.getMsgSeqNo().toString(),
							KSPConstants.ILK_GIRIS, KSPConstants.EVET);
				}
			}
			else {
				throw new KSPException(ErrorConstants.MF18_errorCode,
						"Takasa tanımlayan üye kodu, kıymet gönderen yada kıymet alan üye kodundan biri olmalıdır");
			}

			/**
			 * Sözleşme takas tanımlı sözleşmelerin tutulduğu DVP_CLRD_CONTRACTS
			 * tablosuna girilir.
			 */
			DVPClearingDefinedContracts dvpcc = new DVPClearingDefinedContracts();
			dvpcc.setClrdAmount(blockAmount);
			dvpcc.setInvSettBalance(invSettBalance);
			dvpcc.setDvpContractNoOid(dvpc.getObjid());
			dvpcc.setValorDate(valorDateStr);
			dvpcc.setMsgSeqNo(new BigDecimal(orderIndex));
			dvpcc.setMsgIdOid(msgIdOid);
			dvpcc.setClrdMbrIdOid(clrdMbrOid);
			dvpcc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(dvpcc);

			/**
			 * TakasBank'a bildirilecek yatırımcı durumu ve adedi SP objesine
			 * koyulur.
			 */
			if (yatirimciBorclu)
				spIn.put("INV_SETT_STAT", "D");
			else
				spIn.put("INV_SETT_STAT", "C");

			spIn.put("INV_SETT_BALANCE", invSettBalance);

			DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);

			session.flush();
		}
		catch (Exception e) {
			DVPUtil.makeNotificationNewTx(new KSPException(e).getCode(), spIn);
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}
}