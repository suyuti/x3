/*
 * Created on 31.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp;

import java.math.BigDecimal;
import java.util.List;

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
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPClearingDefinedContracts;
import tr.com.mkk.ksp.dvp.orm.DVPContract;

/**
 * 
 * @author osenkal
 *
 */
@Component(name = MksComponent.DVP)
public class SV30 {

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void processOrder_DVP_CRED_ALLOC_validate(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>SV_WS_DVP_CRED_ALLOC <br>
	 * <b>Amac: </b>Bu mesajın amacı kıymetlerin TakasBank üyesinin TAKASBANK_TAKAS_HAVUZ_HESABI'ndan sözleşmenin gönderen tarafının SBLK alt hesabına aktarılmasıdır. <br>
	 * <b>Spect: </b> SV30 SV TAKAS ALACAK DAĞITIMI YAP
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.SV_WS_DVP_CRED_ALLOC, validatorMethod = "processOrder_DVP_CRED_ALLOC_validate")
	public SP processOrder_DVP_CRED_ALLOC(SP spIn) throws KSPException {
		String orderIndex = spIn.getAsString("ORDER_INDEX");
		BigDecimal amount = spIn.get("AMOUNT").toBigDecimal();
		String contractNo = spIn.getAsString("CONTRACT_NO");
		String isin = spIn.getAsString("ISIN");
		String mic = spIn.getAsString("MIC");
		String addDefCode = spIn.getAsString("SEC_ADD_DEF");
		String mbrId = spIn.getAsString("MBR_ID");
		String settDate = spIn.getAsString("SETT_DATE");
		String msgIdOid = spIn.getAsString("MESSAGE_OID");
		String msgType = spIn.getAsString("TYPE");
		String msgFunction = spIn.getAsString("PURPOSE");

		String talimatId = "";
		int seqNo = 1;

		try {
			if (!(MKKDateTimeUtil.isEqualsDate(new MKKDateTime(settDate), new MKKDateTime(true)) ||
					MKKDateTimeUtil.isEqualsDate(new MKKDateTime(settDate), MKKDateTimeUtil.addDays(-1))))
				throw new KSPException(ErrorConstants.T017_errorCode, "Takas tarihi güncel sistem tarihi veya bir gün öncesi olmalıdır");

			if (!DVPUtil.isMemberActive(mbrId))
				throw new KSPException(ErrorConstants.U063_errorCode, "Aracı kurum yasaklılık durumu 'Normal-Yasaksız' olmalıdır");

			String userType = DVPUtil.getUserType(spIn.getAsString("SENDER"));

			DVPContract dvpc = DVPUtil.getDVPContractByContractNo(contractNo, "");

			String sdrAccNo = DVPUtil.getAccountNoFromOid(dvpc.getSdrAccIdOid());

			DVPUtil.validateIsinMic(userType, msgType, msgFunction, mic, isin);
			String mbrOid = null;
			SP mbrOidSP = DVPUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			if (mbrOidSP.existsKey("MBR_OID"))
				mbrOid = mbrOidSP.getAsString("MBR_OID");

			DVPUtil.validateAddDefCode(userType, msgType, msgFunction, addDefCode, KSPConstants.SENDER, mbrOid);
			DVPUtil.validateAccount(userType, msgType, msgFunction, mbrId, sdrAccNo, KSPConstants.SENDER);

			DVPClearingDefinedContracts dvpcc = DVPUtil.getClrdDVPByContractNo(contractNo);

			if (dvpcc == null)
				throw new KSPException(ErrorConstants.SV23_errorCode,
						"Şartlı virman sözleşme numarası, Aracı kurum için Takasa tanımlı bir sözleşme olmalıdır.");

			if (amount.compareTo(dvpcc.getClrdAmount()) == 1)
				throw new KSPException(ErrorConstants.SV24_errorCode,
						"Transfer adedi, şartlı virman sözleşme numarasında yer alan takasa tanımlılık adedinden küçük eşit olmalıdır");

			String serbSubAccOid = DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST);
			String svblSubAccOid = DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ);

			String sysDate = new MKKDateTime(true).toDateString();
			String sysTime = new MKKDateTime(false).toTimeString();

			String takasBank=null;
			SP tmpSP =  DVPUtil.call_ACCOUNT_GET_MEMBER("", "", KSPConstants.TAKAS);
			if(tmpSP.existsKey("MBR_OID"))
			takasBank = tmpSP.getAsString("MBR_OID");
			 
			String takasBankHavuz = DVPUtil.getMbrAccByClass(takasBank, KSPConstants.TAKASBANK_TAKAS_HAVUZ_HESABI);
			String akTakasHavuz = DVPUtil.getMbrAccByClass(dvpc.getSdrMbrIdOid(), KSPConstants.AK_TAKAS_HAVUZ_HESABI);

			String svtacOid = DVPUtil.findInstructionCodeOid(KSPConstants.SARTLI_VIRMAN_TAKAS_ALACAK_DAGITIMI);
			String ybalcOid = DVPUtil.findInstructionCodeOid(KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
			String svblkOid = DVPUtil.findInstructionCodeOid(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI);

			talimatId = DVPUtil.getTalimatID();

			DVPUtil.createInstruction(talimatId,
					seqNo,
					svtacOid,
					amount,
					sysDate,
					sysTime,
					sysDate,
					takasBank,
					dvpc.getSdrMbrIdOid(),
					takasBankHavuz,
					akTakasHavuz,
					serbSubAccOid,
					serbSubAccOid,
					dvpc.getIsinMicOid(),
					dvpc.getAddDefCodeOid(),
					msgIdOid,
					orderIndex,
					KSPConstants.ANLIK, KSPConstants.EVET);

			/**
			 * 
			 * ST kodlu YBALC talimatları bulunarak IT(TUMU_IPTAL) olarak iptal edilir.
			 */
			List insList = DVPUtil.findInstructionByMsgOidAndInstCode(dvpcc.getMsgIdOid(), ybalcOid);

			BigDecimal ybalcAmount = new BigDecimal(0);
			for (int i = 0; i < insList.size(); i++) {
				SP spInst = DVPUtil.findInstructionByOid((String) insList.get(i));

				if (spInst.getAsString("INST_STAT").equals(KSPConstants.SARTLI_TAKAS)) {
					DVPUtil.cancelInstruction((String) insList.get(i), KSPConstants.TUMU_IPTAL, msgIdOid);
					ybalcAmount = ybalcAmount.add(spInst.get("REMAINDER").toBigDecimal());
				}
			}

			if (amount.compareTo(ybalcAmount) == 1)
				throw new KSPException(ErrorConstants.B010_errorCode, "takas alacağı yetersiz");

			talimatId = DVPUtil.getTalimatID();

			/**
			 * Kıymetleri üyenin AK_TAKAS_HAVUZ_HESABI'ndan sözleşmede gönderilen hesabına atıyoruz.
			 */
			DVPUtil.createInstruction(talimatId,
					seqNo,
					ybalcOid,
					amount,
					sysDate,
					sysTime,
					sysDate,
					dvpc.getSdrMbrIdOid(),
					dvpc.getSdrMbrIdOid(),
					akTakasHavuz,
					dvpc.getSdrAccIdOid(),
					serbSubAccOid,
					serbSubAccOid,
					dvpc.getIsinMicOid(),
					dvpc.getAddDefCodeOid(),
					msgIdOid,
					orderIndex,
					KSPConstants.ANLIK, KSPConstants.EVET);

			/**
			 * ST kodlu YBALC miktarı toplamı-transfer miktarı kadar ST kodlu talimat yaratıyoruz.
			 */
			if (ybalcAmount.compareTo(amount) == 1) {
				talimatId = DVPUtil.getTalimatID();

				DVPUtil.createInstruction(talimatId,
						seqNo,
						ybalcOid,
						ybalcAmount.subtract(amount),
						sysDate,
						sysTime,
						sysDate,
						dvpc.getSdrMbrIdOid(),
						dvpc.getSdrMbrIdOid(),
						akTakasHavuz,
						dvpc.getSdrAccIdOid(),
						serbSubAccOid,
						serbSubAccOid,
						dvpc.getIsinMicOid(),
						dvpc.getAddDefCodeOid(),
						dvpcc.getMsgIdOid(),
						dvpcc.getMsgSeqNo().toString(),
						KSPConstants.SARTLI_TAKAS, KSPConstants.EVET);
			}

			/**
			 * ST kodlu SVBLK talimatları bulunarak IT(TUMU_IPTAL) olarak iptal edilir.
			 */
			insList = DVPUtil.findInstructionByMsgOidAndInstCode(dvpc.getMsgIdOid(), svblkOid);
			BigDecimal svblkAmount = new BigDecimal(0);

			for (int i = 0; i < insList.size(); i++) {
				SP spInst = DVPUtil.findInstructionByOid((String) insList.get(i));

				if (spInst.getAsString("INST_STAT").equals(KSPConstants.SARTLI_TAKAS)) {
					DVPUtil.cancelInstruction((String) insList.get(i), KSPConstants.TUMU_IPTAL, msgIdOid);
					svblkAmount = svblkAmount.add(spInst.get("REMAINDER").toBigDecimal());
				}
			}

			/**
			 * Kıymetleri üyenin SBLK alt hesabına atıyoruz.
			 */
			talimatId = DVPUtil.getTalimatID();

			DVPUtil.createInstruction(talimatId,
					seqNo,
					DVPUtil.findInstructionCodeOid(KSPConstants.TAKAS_ALACAK_DAGITIMI_AMACIYLA_SVBLK),
					amount,
					sysDate,
					sysTime,
					sysDate,
					dvpc.getSdrMbrIdOid(),
					dvpc.getSdrMbrIdOid(),
					dvpc.getSdrAccIdOid(),
					dvpc.getSdrAccIdOid(),
					serbSubAccOid,
					svblSubAccOid,
					dvpc.getIsinMicOid(),
					dvpc.getAddDefCodeOid(),
					msgIdOid,
					orderIndex,
					KSPConstants.ANLIK, KSPConstants.EVET);

			/**
			 * ST kodlu SVBLK miktarı toplamı-transfer miktarı kadar ST kodlu talimat yaratıyoruz.
			 */
			if (svblkAmount.compareTo(amount) == 1) {
				talimatId = DVPUtil.getTalimatID();

				DVPUtil.createInstruction(talimatId,
						seqNo,
						svblkOid,
						svblkAmount.subtract(amount),
						sysDate,
						sysTime,
						sysDate,
						dvpc.getSdrMbrIdOid(),
						dvpc.getSdrMbrIdOid(),
						dvpc.getSdrAccIdOid(),
						dvpc.getSdrAccIdOid(),
						serbSubAccOid,
						svblSubAccOid,
						dvpc.getIsinMicOid(),
						dvpc.getAddDefCodeOid(),
						dvpc.getMsgIdOid(),
						dvpc.getMsgSeqNo().toString(),
						KSPConstants.SARTLI_TAKAS, KSPConstants.EVET);
			}

			DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spIn;
	}
}