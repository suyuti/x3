package tr.com.mkk.ksp.dvp;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_DATE;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPChainedContract;
import tr.com.mkk.ksp.dvp.orm.DVPContract;

@Component(name = MksComponent.DVP)
public class SV36 {

	/**
	 * <b>Servis adi: </b>SV_SV36_CANCELCONTRACT_NEW <br>
	 * <b>Amac: </b>SV36 SV SÖZLEŞME İPTAL GİRİŞİ <br>
	 * <b>Spect: </b> SV36 SV SÖZLEŞME İPTAL ET
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV_SV36_CANCELCONTRACT_NEW)
	public SP createNewCancelContract(SP spIn) throws KSPException {

		try {
			String contractNo 	= spIn.getAsString(PARAM_KEY_CONTRACT_NO);
			String senderMember = spIn.getAsStringNotFound(PARAM_KEY_SENDER_MEMBER);
			String userCode 	= spIn.getAsStringNotFound(PARAM_KEY_SENDER);
			String msgType 		= spIn.getAsString(PARAM_KEY_TYPE);
			String sdrMbrOid = "";
			
			DVPContract dvpc = DVPUtil.getDVPContractByContractNo(contractNo, "");
			if (dvpc == null)
				throw new KSPException(ErrorConstants.SV37_errorCode, "Şartlı virman sözleşme numarası tanımlı olmalıdır.");

			String opStat = dvpc.getDvpOpStat();
			if (!opStat.equals(KSPConstants.DVP_OPSTAT_KABULONAY))
				throw new KSPException(ErrorConstants.M026_errorCode, "Şartlı virman sözleşme numarası KO olmalıdır.");

			DVPChainedContract dvpcc = DVPUtil.getDVPChainedContractsByContractOid(dvpc.getObjid());
			if (dvpcc != null)
				throw new KSPException(ErrorConstants.SV34_errorCode, "Şartlı virman sözleşmesi zincire konu olmamalıdır.");

			// Mesajı gönderen üye ve sözleşmeyi gönderen üye kontrolleri. Bu kontrole aslında gerek yok. Sözleşmeler sadece TVS tarafından girilecek ve iptal edilecek.
			SP sdrMbrSP = DVPUtil.call_ACCOUNT_GET_MEMBER(senderMember, "", "");
			sdrMbrOid = sdrMbrSP.getAsString(PARAM_KEY_MBR_OID);

			if (sdrMbrSP.getAsString(PARAM_KEY_MBR_TYPE_CODE).equals(KSPConstants.ARACI_KURUM)) {
				if (!sdrMbrOid.equals(dvpc.getSdrMbrIdOid()) && !sdrMbrOid.equals(dvpc.getRcvMbrIdOid()))
					throw new KSPException(ErrorConstants.MF15_errorCode, "Sözleşmede yer alan kıymet gönderen veya kıymet alan üye kodu, mesajı gönderen üye koduna eşit olmalıdır.");
				
				if (!dvpc.getDvpSource().equals(KSPConstants.DVP_SOURCE_MKK))
					throw new KSPException(ErrorConstants.MF16_errorCode, "Kaynak, MKK olmalıdır");
			}
			else if (senderMember.equals(KSPConstants.MKK_CODE) && !dvpc.getDvpSource().equals(KSPConstants.DVP_SOURCE_MKK))
				throw new KSPException(ErrorConstants.MF16_errorCode, "Kaynak, MKK olmalıdır");
			
			else if (senderMember.equals(KSPConstants.TAKASBANK_CODE)) {
				if (!dvpc.getDvpSource().equals(KSPConstants.DVP_SOURCE_TAKASBANK))
					throw new KSPException(ErrorConstants.MF17_errorCode, "Kaynak, TAKASBANK olmalıdır");

				if (DVPUtil.getClrdDVPByContractNo(dvpc.getDvpContractNo()) != null)
					throw new KSPException(ErrorConstants.SV42_errorCode, "Sözleşme takasa tanımlı olmamalıdır.");
			}

			// Sözleşme için oluşturulmuş SVBLK talimatları bulunarak durumu IB(IPTAL_BEKLEYEN olarak güncellenir.)
			List<String> svblkList = DVPUtil.findInstructionByMsgOidAndInstCode(dvpc.getMsgIdOid(), DVPUtil.findInstructionCodeOid(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI));
			
			for (String instOid : svblkList) {
				SP spInst = DVPUtil.findInstructionByOid(instOid);
				String instStat = spInst.getAsString(PARAM_KEY_INST_STAT);

				if (instStat.equals(KSPConstants.BAKIYE_BEKLEYEN) || instStat.equals(KSPConstants.BEKLEYEN) || instStat.equals(KSPConstants.BAKIYE_HAZIR)) {
					DVPUtil.updateInstStat(spIn.getAsString(PARAM_KEY_MESSAGE_OID), instOid, KSPConstants.IPTAL_BEKLEYEN, null);
				}
			}

			DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);

			if (DVPUtil.isUserHasEnoughPrivilage(userCode, msgType, DVPConstants.PURPOSE_CANCEL_CONTRACT_APPROVE, sdrMbrOid)) {
				SP spApprove = new SP();
				spApprove.putAll(spIn);
				spApprove.remove(PARAM_KEY_MSG_FUNCTION_OID);
				spApprove.put(PARAM_KEY_PURPOSE, DVPConstants.PURPOSE_CANCEL_CONTRACT_APPROVE);
				
				approveCancelContract(spApprove);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	/**
	 * <b>Servis adi: </b>SV_SV36_CANCELCONTRACT_APPROVE <br>
	 * <b>Amac: </b>SV36 SV SÖZLEŞME İPTAL ONAYI <br>
	 * <b>Spect: </b> SV36 SV SÖZLEŞME İPTAL ET
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV_SV36_CANCELCONTRACT_APPROVE)
	public SP approveCancelContract(SP spIn) throws KSPException {
		String valorDate  = spIn.getAsString(PARAM_KEY_VALOR_DATE);
		String contractNo = spIn.getAsString(PARAM_KEY_CONTRACT_NO);
		String messageOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
		String orderIndex = spIn.getAsString(PARAM_KEY_ORDER_INDEX);

		try {
			Session session = HibernateUtil.getSession();
			
			DVPContract dvpc = DVPUtil.getDVPContractByContractNo(contractNo, "");
			if (dvpc == null)
				throw new KSPException(ErrorConstants.SV37_errorCode, "Sözleşme numarasına ait ŞARTLI VİRMAN SÖZLEŞME listesinde kayıt olmalıdır. ");

			if (!dvpc.getValorDate().equals(valorDate))
				throw new KSPException(ErrorConstants.T031_errorCode, "Valör tarihi + ilgili mesaj ID-ye ait sistemde kayıt olmalıdır .");

			String today = new MKKDateTime(true).toDateString();
			BigDecimal remainder = BigDecimal.ZERO;
			
			// Sartli virman sozlesmesine ait IB durumundaki talimatlar bulunur ve kalanı iptal edilir.
			SP instList = DVPUtil.findInstructionByMsgOid(dvpc.getMsgIdOid(), dvpc.getMsgSeqNo());
			
			for (int i = 0; i < instList.getSize(PARAM_KEY_INST_TABLE); i++) {
				String instOid     = instList.getAsString(PARAM_KEY_INST_TABLE, i, PARAM_KEY_INST_OID);
				String insStat     = instList.getAsString(PARAM_KEY_INST_TABLE, i, PARAM_KEY_INST_STAT);
				
				if (insStat.equals(KSPConstants.IPTAL_BEKLEYEN)) {
					DVPUtil.cancelInstruction(instOid, KSPConstants.KALAN_IPTAL, messageOid);
					remainder = remainder.add(instList.get(PARAM_KEY_INST_TABLE, i, PARAM_KEY_INST_REMAINDER).toBigDecimal());
				}
			}

			// Geri alınacak miktar hesaplanır. Sözleşme miktarı-Gerçekleşen sözleşme miktarı-Toplam SVBLK kalanı
			BigDecimal svbipAmount = dvpc.getDvpAmount().subtract(dvpc.getTransAmount()).subtract(remainder);

			// Geri alınacak miktarı ve SBLK alt hesabının küçük olanı SVBIP talimatının miktarı olarak hesaplanır. Eğer hesaplanan miktar 0'dan büyük ise SVBIP talimatı yaratılır.
			BigDecimal zero = BigDecimal.ZERO;
			if (svbipAmount.compareTo(zero) > 0) {
				String sblkSubAccOid = DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ);
				String secClassCode = DVPUtil.getSecClassCodeByIsinMicOid(dvpc.getIsinMicOid()).getAsString(PARAM_KEY_SEC_CLASS_CODE);
				
				SP sblkBalanceSP = DVPUtil.findBalance(dvpc.getSdrAccIdOid(), sblkSubAccOid, dvpc.getIsinMicOid(), dvpc.getAddDefCodeOid());

				if (sblkBalanceSP.existsKey(PARAM_KEY_OID)) {
					BigDecimal sblkBalance = sblkBalanceSP.get(PARAM_KEY_BALANCE).toBigDecimal();

					if (sblkBalance.compareTo(svbipAmount) < 0)
						svbipAmount = sblkBalance;

					if (svbipAmount.compareTo(zero) > 0) {
						if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) && dvpc.getDvpOpStat().equals(KSPConstants.DVP_OPSTAT_GERCEKLESTI))
							throw new KSPException(ErrorConstants.SV36_errorCode, "Gerçekleşmiş durumdaki şartlı virman talimatları iptal edilemez");

						String startDateStr = today;
						String instDate     = new MKKDateTime(true).toString();
						String sysTimeStr   = new MKKDateTime(false).toTimeString();
						String toSubAcc     = secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) ? KSPConstants.TICARET_BORSASI_BLOKAJ_ALT_HESABI : KSPConstants.SERBEST;
						List<String> relatedInstOidList = DVPUtil.findInstructionByMsgOidAndInstCode(dvpc.getMsgIdOid(), DVPUtil.findInstructionCodeOid(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI));
						
						DVPUtil.createInstructionWithDGS(dvpc, KSPConstants.SARTLI_VIRMAN_BLOKAJ_IPTAL_TALIMATI, KSPConstants.SARTLI_VIRMAN_BLOKAJ, toSubAcc, instDate, startDateStr, sysTimeStr, 
														 KSPConstants.ANLIK, KSPConstants.EVET, messageOid, orderIndex, svbipAmount, relatedInstOidList);
					}
				}
			}

			// Sözleşmenin durumu silindi olarak güncellenir.
			dvpc.setDvpOpStat(KSPConstants.DVP_OPSTAT_SILINDI);
			session.update(dvpc);

			// Nakit işlemleri yapılır.
			SP cashListGiris = DVPUtil.getDVPCashList(valorDate, dvpc.getDvpContractNo(), KSPConstants.DVP_DUECASH_OP_STAT_GIRIS);

			BigDecimal totalReceivedCash = new BigDecimal("0");
			for (int i = 0; i < cashListGiris.getSize(PARAM_KEY_TABLE); i++)
				totalReceivedCash = totalReceivedCash.add(cashListGiris.get(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT).toBigDecimal());

			DVPUtil.getDVPCashList(valorDate, dvpc.getDvpContractNo(), KSPConstants.DVP_DUECASH_OP_STAT_CIKIS);

			for (int i = 0; i < cashListGiris.getSize(PARAM_KEY_TABLE); i++)
				totalReceivedCash = totalReceivedCash.subtract(cashListGiris.get(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT).toBigDecimal());

			if (totalReceivedCash.compareTo(new BigDecimal(0)) > 0) {
				String mbrRefNo = "1";
				DVPUtil.insertCorrbankCashEntry(totalReceivedCash,
						dvpc.getCurrCodeOid(), dvpc.getObjid(),
						KSPConstants.DVP_DUECASH_OP_STAT_CIKIS,
						KSPConstants.DVP_REASON_SOZLESME_IPTAL,
						dvpc.getValorDate(), mbrRefNo, dvpc.getMsgIdOid(), dvpc.getRcvMbrIdOid());
			}

			DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return spIn;
	}

	/**
	 * <b>Servis adi: </b>SV_SV36_CANCELCONTRACT_REFUSE <br>
	 * <b>Amac: </b>SV36 SV SÖZLEŞME İPTAL İPTALİ <br>
	 * <b>Spect: </b> SV36 SV SÖZLEŞME İPTAL ET
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV_SV36_CANCELCONTRACT_REFUSE)
	public SP refuseCancelContract(SP spIn) throws KSPException {
		String valorDate = spIn.getAsString(PARAM_KEY_VALOR_DATE);
		String contractNo = spIn.getAsString(PARAM_KEY_CONTRACT_NO);

		try {
			DVPContract dvpc = DVPUtil.getDVPContractByContractNo(contractNo, "");

			if (dvpc == null)
				throw new KSPException(ErrorConstants.SV37_errorCode, "Sözleşme numarasına ait ŞARTLI VİRMAN SÖZLEŞME listesinde kayıt olmalıdır.");

			if (!dvpc.getValorDate().equals(valorDate))
				throw new KSPException(ErrorConstants.T031_errorCode, "Valör tarihi + ilgili mesaj ID-ye ait sistemde kayıt olmalıdır.");

			// Şartli virman sözleşmesine ait IB durumundaki talimatlar bulunur ve BK olarak güncellenir
			SP instList = DVPUtil.findInstructionByMsgOid(dvpc.getMsgIdOid(), dvpc.getMsgSeqNo());
			int size = instList.getSize(PARAM_KEY_INST_TABLE);
			for (int i = 0; i < size; i++) {
				String instOid = instList.getAsString(PARAM_KEY_INST_TABLE, i, PARAM_KEY_INST_OID);
				String instStat = instList.getAsString(PARAM_KEY_INST_TABLE, i, PARAM_KEY_INST_STAT);
				if (instStat.equals(KSPConstants.IPTAL_BEKLEYEN))
					DVPUtil.updateInstStat(spIn.getAsString(PARAM_KEY_MESSAGE_OID), instOid, KSPConstants.BEKLEYEN, null);
			}

			DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spIn;
	}
}