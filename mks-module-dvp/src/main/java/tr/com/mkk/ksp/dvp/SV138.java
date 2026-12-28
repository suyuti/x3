package tr.com.mkk.ksp.dvp;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPClearingDefinedContracts;
import tr.com.mkk.ksp.dvp.orm.DVPContract;

@Component(name = MksComponent.DVP)
public class SV138 {
	/**
	 * <b>Servis adi: </b>SV_SAVE_NASDAQ_MSG_DETAILS<br>
	 * <b>Amac: </b>MQ dan okunan mesajın SV bussiness süreçlerinde kullanılacak detay bilgilerinin tabloya yazılmasını sağlar<br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>(MQ_MESSAGE = Tabloya yazılacak MQ mesajı<br>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return void
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV_SV138_PROCESS_EXST_MESSAGE)
	public SP saveBistechMessageDetails(SP spin) throws KSPException {

		Session session;
		String saDefOid = "";
		String rcvMbrOid = "";
		String sdrAccOid = "";
		String sdrMbrOid = "";
		String sdrMbrId = "";
		String rcvMbrId = "";
		String sdrAccNo = "";
		String rcvAccNo = "";
		BigDecimal newTransAmount = null;
		try {

			String isin = spin.getAsString("ISIN");
			String mic = spin.getAsString("MIC");
			String msgFunction = spin.getAsString("PURPOSE");
			String msgType = spin.getAsString("MSG_TYPE");
			String userType = DVPUtil.getUserType(spin.getAsString("SENDER"));
			DVPContract dvpc = DVPUtil.getDVPContractByContractNoWithoutSLStat(spin.getAsString("TRAD_ID"));

			BigDecimal secUnit = dvpc.getDvpAmount();
			saDefOid = dvpc.getAddDefCodeOid();
			rcvMbrOid = dvpc.getRcvMbrIdOid();
			sdrAccOid = dvpc.getSdrAccIdOid();
			sdrMbrOid = dvpc.getSdrMbrIdOid();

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

			if (dvpc.getDvpOpStat().equals(KSPConstants.DVP_OPSTAT_GERCEKLESTI))
				throw new KSPException(ErrorConstants.SV14_errorCode,
						"Şartlı virman sözleşme numarası daha önceden gerçekleştirilmiş şartlı virman numarası olmamalıdır");

			newTransAmount = dvpc.getTransAmount().add(secUnit);
			if (newTransAmount.compareTo(dvpc.getDvpAmount()) == 1)
				throw new KSPException(ErrorConstants.SV54_errorCode,
						"Mesajla gönderilen adet+ Sözleşme için Gerçekleşen Adet > Sözleşme Adedi olmamalıdır.");

			sdrMbrOid = DVPUtil.validateMember(userType, sdrMbrId, msgType, msgFunction, mic, KSPConstants.SENDER);

			String sdrMemberId = null;
			SP sdrMemberIdSP = DVPUtil.call_ACCOUNT_GET_MEMBER("", sdrMbrOid, "");
			if (sdrMemberIdSP.existsKey("MBR_ID"))
				sdrMemberId = sdrMemberIdSP.getAsString("MBR_ID");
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
			DVPUtil.validateAccountY078(userType, msgType, msgFunction, rcvMbrId, rcvAccNo, KSPConstants.RECEIVER, ErrorConstants.Y180_errorCode);

			DVPClearingDefinedContracts dvpcc = DVPUtil.getClrdDVPByContractNo(dvpc.getDvpContractNo());
			if (dvpcc == null) {
				throw new KSPException(ErrorConstants.SV83_errorCode, "Sözleşme takasa tanımlı olmalıdır.");
			}
			String svblSubAccOid = DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ);
			SP sdrBalance = DVPUtil.findBalance(sdrAccOid, svblSubAccOid, isinMicOid, saDefOid);

			if (sdrBalance.existsKey("OID")) {
				BigDecimal oldBal = sdrBalance.get("BALANCE").toBigDecimal();
				if (oldBal.compareTo(secUnit) < 0)
					throw new KSPException(ErrorConstants.SV13_errorCode,
							"Sözleşme için gerçekleşen adet kadar, şartlı virman talimatında yer alan yatırımcının şartlı virman blokaj alt hesabında bakiyenin olması gereklidir.");
			}
			else
				throw new KSPException(ErrorConstants.SV13_errorCode,
						"Sözleşme için gerçekleşen adet kadar, şartlı virman talimatında yer alan yatırımcının şartlı virman blokaj alt hesabında bakiyenin olması gereklidir.");

			session = HibernateUtil.getSession();
			String[] splittedText = null;
			String mbrAmountText = spin.getAsString("MBR_AMOUNT_TEXT");
			if (!StringUtils.isEmpty(mbrAmountText)) {
				splittedText = mbrAmountText.split("/");
			}
			if (spin.getAsString("PURPOSE").equals(DVPConstants.PURPOSE_SEND_SECURITIES_TO_XCSD_BISTECH)) { // alan tanımlı ttşv-EXST

				SP notifSP = new SP(spin);

				if (dvpc.getDvpOpStat().equals(KSPConstants.DVP_OPSTAT_KABULONAY)) {
					dvpc.setRealizeTxId(spin.getAsString("TX_ID"));
					dvpc.setExstTxId(spin.getAsString("TX_ID"));
					session.update(dvpc);
					session.flush();
				}

				if (splittedText.length > 10) {
					notifSP.put("TTSV_AMOUNT", splittedText[9]);
					notifSP.put("TTSV_cash_amount", splittedText[6]);
				}
				notifSP.put("TYPE", KSPConstants.SARTLI_VIRMAN);
				notifSP.put("MSG_FUNCTION_OID", new MsgFunctionModel().findByMsgFunction(DVPConstants.PURPOSE_SEND_SECURITIES_TO_XCSD_BISTECH).getObjid());
				DVPUtil.makeNotification(ErrorConstants._0000_errorCode, notifSP);

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}