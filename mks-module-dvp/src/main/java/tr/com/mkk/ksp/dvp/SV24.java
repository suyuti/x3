package tr.com.mkk.ksp.dvp;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPContract;

@Component(name = MksComponent.DVP)
public class SV24 {

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void realizeDVP_validate(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>SV_REALIZE_DVP <br>
	 * <b>Amac: </b>SV24 SV GERÇEKLEŞTİRİLMESİ – MKK <br>
	 * <b>Spect: </b> SV24 SV GERÇEKLEŞTİRİLMESİ – MKK
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV_REALIZE_DVP, validatorMethod = "realizeDVP_validate")
	public SP realizeDVP(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String valorDate = spIn.getAsString("VALOR_DATE");
			String mbrRefNo = spIn.existsKey("MBR_REF_NO") ? spIn.get("MBR_REF_NO").toString() : "1";
			String dvpContractNo = spIn.getAsString("DVP_CONTRACT_NO");

			DVPContract dvpc = DVPUtil.getDVPContractByContractNoWithoutSLStat(dvpContractNo);

			BigDecimal contractAmount = dvpc.getAmount();
			String dvpContractOid = dvpc.getObjid();
			SP cashListGiris = DVPUtil.getDVPCashList(valorDate, dvpContractOid, KSPConstants.DVP_DUECASH_OP_STAT_GIRIS);

			BigDecimal totalReceivedCash = new BigDecimal("0");
			for (int i = 0; i < cashListGiris.getSize("TABLE"); i++) {
				totalReceivedCash = totalReceivedCash.add(cashListGiris.get("TABLE", i, "AMOUNT").toBigDecimal());
			}

			for (int i = 0; i < cashListGiris.getSize("TABLE"); i++) {
				totalReceivedCash = totalReceivedCash.subtract(cashListGiris.get("TABLE", i, "AMOUNT").toBigDecimal());
			}

			// Sozlesmede gecen miktar gelen toplam miktardan kucuk esitse
			if (contractAmount.compareTo(totalReceivedCash) == -1 || contractAmount.compareTo(totalReceivedCash) == 0) {

				String subAccOid = DVPUtil.findInstructionCodeOid(KSPConstants.SARTLI_VIRMAN_BLOKAJ);
				SP spBalance = DVPUtil.findBalance(dvpc.getSdrAccIdOid(), subAccOid, dvpc.getIsinMicOid(), dvpc.getAddDefCodeOid());

				SP secTypeSP = new SP();
				secTypeSP.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
				secTypeSP.put("SEC_CODE", DVPUtil.getIsinMicFromOid(dvpc.getIsinMicOid()).getAsString("DET_CLASS_CODE"));
				SP secClassSP = new SP();
				secClassSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				secClassSP.put("SEC_CLASS_OID", ServiceExecuter.execute(secTypeSP).getAsString("SEC_CLASS_OID"));
				String secClassCode = ServiceExecuter.execute(secClassSP).getAsString("SEC_CLASS_CODE");

				String instCodeOid = new InstructionCodeModel().findByInstCode(secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) ? KSPConstants.ELUS_ALIS_SATIS_TALIMATI
						: KSPConstants.SARTLI_VIRMAN_TRANSFER_TALIMATI).getObjid();

				String instructionOid = SV40.createInstruction(DVPUtil.getTalimatID(),
				        1,
				        dvpc.getValorDate(),
				        dvpc.getSdrMbrIdOid(),
				        dvpc.getRcvMbrIdOid(),
				        dvpc.getSdrAccIdOid(),
				        dvpc.getRcvAccIdOid(),
				        DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ),
				        DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST),
				        dvpc.getAddDefCodeOid(),
				        dvpc.getIsinMicOid(),
				        dvpc.getDvpAmount(),
				        dvpc.getMsgIdOid(),
				        dvpc.getMsgSeqNo().toString(),
				        secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) ? KSPConstants.ELUS_ALIS_SATIS_TALIMATI
				                : KSPConstants.SARTLI_VIRMAN_TRANSFER_TALIMATI,
				        KSPConstants.GERCEKLESTI);

				// Eger yeterince balance varsa
				BigDecimal balance = spBalance.get("BALANCE").toBigDecimal();
				
				SP balanceOutSP;
				SP multipleBalanceLogSP = new SP();

				if (balance.compareTo(dvpc.getDvpAmount()) != -1) {
					balanceOutSP = DVPUtil.updateBalance(dvpc.getSdrAccIdOid(), subAccOid, dvpc.getIsinMicOid(), dvpc.getAddDefCodeOid(),
					        spBalance.getAsString("MEMBER_ID_OID"), dvpc.getDvpAmount(), false, instCodeOid, instructionOid);
					multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
				}

				spBalance = DVPUtil.findBalance(dvpc.getRcvAccIdOid(), dvpc.getRcvSubAccNoOid(), dvpc.getIsinMicOid(), dvpc.getAddDefCodeOid());

				if (!spBalance.existsKey("OID")) {
					balanceOutSP = DVPUtil.insertBalance(dvpc.getRcvAccIdOid(),
							dvpc.getSdrSubAccNoOid(),
							dvpc.getAddDefCodeOid(),
							dvpc.getIsinMicOid(),
					        dvpc.getDvpAmount(), instCodeOid, instructionOid);
					multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
				}
				else {
					balanceOutSP = DVPUtil.updateBalance(dvpc.getRcvAccIdOid(), dvpc.getRcvSubAccNoOid(), dvpc.getIsinMicOid(), dvpc.getAddDefCodeOid(),
					        spBalance.getAsString("MEMBER_ID_OID"), dvpc.getDvpAmount(), true, instCodeOid, instructionOid);
					multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
				}

				// Kiymet transfer islemleri bittikten sonra, nakit transfer
				// islemleri yapilir
				String currCodeOid = "0";

				if (dvpc.getCurrCodeOid() != null)
					currCodeOid = dvpc.getCurrCodeOid();

				DVPUtil.insertCorrbankCashEntry(dvpc.getAmount(), currCodeOid, dvpc.getObjid(),
						KSPConstants.DVP_DUECASH_OP_STAT_CIKIS,
						KSPConstants.DVP_REASON_SOZLESME_GERCEKLESTIRME,
						dvpc.getValorDate(), mbrRefNo, dvpc.getMsgIdOid(), dvpc.getRcvMbrIdOid());

				// Bankaya sozlesmedeki nakit tutari kadar transferin
				// gerceklesmesi bilgisi iletilir
				if (totalReceivedCash.compareTo(contractAmount) == 1) {
					DVPUtil.insertCorrbankCashEntry(totalReceivedCash.subtract(contractAmount),
							dvpc.getCurrCodeOid(), dvpc.getObjid(),
							KSPConstants.DVP_DUECASH_OP_STAT_CIKIS,
							KSPConstants.DVP_REASON_BORC_KAPATMA_IADE,
							dvpc.getValorDate(), mbrRefNo, dvpc.getMsgIdOid(), dvpc.getSdrMbrIdOid());
				}

				dvpc.setDvpOpStat(KSPConstants.DVP_OPSTAT_GERCEKLESTI);
				session.update(dvpc);
				session.flush();
				
				// Add multiple BalanceLog
				if(!multipleBalanceLogSP.isEmpty()) {
					multipleBalanceLogSP.setServiceName(MksServiceEnum.INST_ADD_MULTIPLE_BALANCE_LOG);
					ServiceExecuter.execute(multipleBalanceLogSP);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}