package tr.com.mkk.ksp.dvp;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPChainedContract;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.DVP)
public class SV136 {

	/**
	 * <b>Servis adi: </b>SV_SV136_CANCELCONTRACT_APPROVE_NASDAQ <br>
	 * <b>Amac: </b>SV36 SV SÖZLEŞME İPTAL ONAYI <br>
	 * <b>Spect: </b> SV36 SV SÖZLEŞME İPTAL ET
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV_SV136_CANCELCONTRACT_APPROVE_BISTECH)
	public SP processOrder_CANCEL_CONTRACT_APPROVE(SP spIn) throws KSPException {
		MkkLogger.log(MkkLevel.INFO, "SV136 processOrder_CANCEL_CONTRACT_APPROVE metodu " + spIn.getAsString("SENDER_REFERENCE") + " basladi.");

		String txId = spIn.getAsString("BLOCKAGE_TX_ID");
		String cancalTxId = spIn.getAsString("CANCEL_TX_ID");
		String messageOid = spIn.getAsString("MESSAGE_OID");
		boolean fromSV128 = spIn.existsAndNotBlank("FROM_SV128");
		boolean fromSV74 = spIn.existsAndNotBlank("FROM_SV74");
		boolean isByContractNo = spIn.existsAndNotBlank("BY_CONTRACT_NO");
		String today = new MKKDateTime(true).toDateString();

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			DVPContract dvpc = fromSV74 ? DVPUtil.getDVPContractByOid(spIn.getAsString("DVP_CONTRACT_OID")) : getDVPContractWithRetry(txId, spIn.getAsString("EXRC_EXSC"), isByContractNo);
			if (dvpc == null)
				throw new KSPException(ErrorConstants.SV81_errorCode, "Şartlı virman blokageTxId bilgisi tanımlı olmalıdır.");

			DVPChainedContract dvpcc = DVPUtil.getDVPChainedContractsByContractOid(dvpc.getObjid());

			if (dvpcc != null)
				throw new KSPException(ErrorConstants.SV34_errorCode, "Şartlı virman sözleşmesi zincire konu olmamalıdır.");

			if (!fromSV128 && DVPUtil.getClrdDVPByContractNo(dvpc.getDvpContractNo()) != null)
				throw new KSPException(ErrorConstants.SV42_errorCode, "Sözleşme takasa tanımlı olmamalıdır.");

			String opStat = dvpc.getDvpOpStat();
			if (!opStat.equals(KSPConstants.DVP_OPSTAT_KABULONAY))
				throw new KSPException(ErrorConstants.M026_errorCode, "Şartlı virman sözleşme numarası KO olmalıdır.");

			List<String> svblkList = DVPUtil.findInstructionByMsgOidAndInstCode(dvpc.getMsgIdOid(),
					DVPUtil.findInstructionCodeOid(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI));
			int size = svblkList.size();
			BigDecimal remainder = new BigDecimal(0);
			for (int i = 0; i < size; i++) {
				String instOid = (String) svblkList.get(i);
				SP spInst = DVPUtil.findInstructionByOid(instOid);
				String instStat = spInst.getAsString("INST_STAT");
				if (instStat.equals(KSPConstants.BAKIYE_BEKLEYEN) || instStat.equals(KSPConstants.BEKLEYEN)
						|| instStat.equals(KSPConstants.BAKIYE_HAZIR)) {
					DVPUtil.cancelInstruction(instOid, KSPConstants.KALAN_IPTAL, messageOid);
					remainder = remainder.add(spInst.get("REMAINDER").toBigDecimal());
				}
			}

			/**
			 * Geri alınacak miktar hesaplanır. Sözleşme miktarı-Gerçekleşen sözleşme miktarı-Toplam SVBLK kalanı
			 */
			BigDecimal svbipAmount;
			if (fromSV128 && spIn.existsAndNotBlank("SV128_AMOUNT")) {
				// TTŞV sürecinden geliniyorsa ve gönderen tanımlı ise,
				// (DVP_CLRD_CONTRACTS).Amount - Toplam SVBLK kalanı olarak
				// hesaplanır.
				BigDecimal sv128Amount = new BigDecimal(spIn.getAsString("SV128_AMOUNT"));
				svbipAmount = dvpc.getDvpAmount().subtract(sv128Amount).subtract(dvpc.getTransAmount()).subtract(remainder);
			}
			else {
				svbipAmount = dvpc.getDvpAmount().subtract(dvpc.getTransAmount()).subtract(remainder);
			}

			/**
			 * Geri alınacak miktarı ve SBLK alt hesabının küçük olanı SVBIP talimatının miktarı olarak hesaplanır. Eğer hesaplanan miktar 0'dan büyük ise SVBIP talimatı yaratılır.
			 */
			BigDecimal zero = new BigDecimal(0);
			if (svbipAmount.compareTo(zero) == 1) {

				String svbipMessageOid = messageOid;
				String svbipMsgSeqNo = dvpc.getMsgSeqNo().toString();
				String sblkSubAccOid = DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ);
				SP sblkBalanceSP = DVPUtil.findBalance(dvpc.getSdrAccIdOid(), sblkSubAccOid, dvpc.getIsinMicOid(), dvpc.getAddDefCodeOid());

				if (sblkBalanceSP.existsKey("OID")) {
					BigDecimal sblkBalance = sblkBalanceSP.get("BALANCE").toBigDecimal();

					if (sblkBalance.compareTo(svbipAmount) == -1)
						svbipAmount = sblkBalance;

					if (svbipAmount.compareTo(zero) == 1) {
						DVPUtil.createInstruction(
								DVPUtil.getTalimatID(),
								1,
								DVPUtil.findInstructionCodeOid(KSPConstants.SARTLI_VIRMAN_BLOKAJ_IPTAL_TALIMATI),
								svbipAmount,
								today,
								new MKKDateTime(false).toTimeString(),
								today,
								dvpc.getSdrMbrIdOid(),
								dvpc.getSdrMbrIdOid(),
								dvpc.getSdrAccIdOid(),
								dvpc.getSdrAccIdOid(),
								sblkSubAccOid,
								DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST),
								dvpc.getIsinMicOid(),
								dvpc.getAddDefCodeOid(),
								svbipMessageOid, svbipMsgSeqNo, KSPConstants.ANLIK,
								KSPConstants.EVET);
					}
				}
			}

			/**
			 * Sözleşmenin durumu silindi olarak güncellenir.
			 */
			dvpc.setDvpOpStat(KSPConstants.DVP_OPSTAT_SILINDI);
			dvpc.setCancelTxId(cancalTxId);
			session.update(dvpc);

			if (!fromSV128)
				DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);

			session.flush();
		}
		catch (Exception e) {
			SP tempSP = new SP();
			tempSP.put("BLOCKAGE_TX_ID", txId);
			tempSP.put("MKK_INST_SENDER_REF", spIn.getAsString("SENDER_REFERENCE"));
			tempSP.putAll(spIn);
			DVPUtil.makeNotification(new KSPException(e).getCode(), tempSP);
			ExceptionHandler.throwException(e);
		}
		finally {
			MkkLogger.log(MkkLevel.INFO, "processOrder_CANCEL_CONTRACT_APPROVE metodu " + spIn.getAsString("SENDER_REFERENCE") + " bitti.");
		}
		return spIn;
	}

	private static DVPContract getDVPContractWithRetry(String txId, String exrcExsc, boolean isByContractNo) throws KSPException {
		try {
			int retryCount = Integer.parseInt(CacheUtil.getGeneralParamValue("SV136_DVP_CONTRACT_RETRY_COUNT", "10"));
			int waitTime = Integer.parseInt(CacheUtil.getGeneralParamValue("SV136_DVP_CONTRACT_WAIT_TIME", "1000"));
			DVPContract dvpContract;
			while (retryCount > 0) {
				if (isByContractNo)
					dvpContract = getDVPContractByContractNo(txId);
				else
					dvpContract = DVPUtil.getDVPContractByBlokageTxId(txId, exrcExsc);

				if (dvpContract != null)
					return dvpContract;

				if (retryCount-- > 0) {
					Thread.sleep(waitTime);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	private static DVPContract getDVPContractByContractNo(String dvpContractNo) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<DVPContract> query = session.createQuery("select dvpc from DVPContract as dvpc where dvpc.dvpContractNo = :dvpContractNo");
			query.setParameter("dvpContractNo", dvpContractNo);

			List<DVPContract> contractList = query.list();
			if (contractList.size() > 0)
				return contractList.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}