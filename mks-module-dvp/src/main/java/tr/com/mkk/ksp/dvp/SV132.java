package tr.com.mkk.ksp.dvp;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CASH_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHAIN_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CREDIT_TOTAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEBIT_TOTAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DVP_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DVP_CONTRACTNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LINK_ACC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LINK_CCP_INST_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LINK_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LINK_NET_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_AMOUNT_TEXT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARTIAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POOL_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POOL_INST_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POOL_TOTAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_ACC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REL_TX_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_ACC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRAD_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TX_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_DATE;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bistech.orm.BistechMsgDetails;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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
import tr.com.mkk.ksp.dvp.orm.DVPContract;

@Component(name = MksComponent.DVP)
public class SV132 {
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
	@MksService(serviceName = MksServiceEnum.SV_SAVE_BISTECH_MSG_DETAILS)
	public SP saveBistechMessageDetails(SP spin) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			
			String[] splittedText = null;
			String mbrAmountText = spin.getAsString(PARAM_KEY_MBR_AMOUNT_TEXT);
			if (!StringUtils.isEmpty(mbrAmountText)) {
				splittedText = mbrAmountText.split("/");
			}
			
			if (spin.getAsString(PARAM_KEY_PURPOSE).equals(DVPConstants.PURPOSE_SEND_SECURITIES_TO_XCSD_BISTECH)) { // alan tanımlı ttşv-EXST

				SP notifSP = new SP(spin);

				DVPContract dvp = DVPUtil.getDVPContractByContractNoWithoutSLStat(spin.getAsString("TRAD_ID"));

				if (dvp.getDvpOpStat().equals(KSPConstants.DVP_OPSTAT_KABULONAY)) {
					dvp.setRealizeTxId(spin.getAsString(PARAM_KEY_TX_ID));
					dvp.setExstTxId(spin.getAsString(PARAM_KEY_TX_ID));
					session.update(dvp);
					session.flush();
				}

				if (splittedText.length > 10) {
					notifSP.put("TTSV_AMOUNT", splittedText[9]);
					notifSP.put("TTSV_cash_amount", splittedText[6]);
				}
				
				notifSP.put(PARAM_KEY_TYPE, KSPConstants.SARTLI_VIRMAN);
				notifSP.put(PARAM_KEY_MSG_FUNCTION_OID, new MsgFunctionModel().findByMsgFunction(DVPConstants.PURPOSE_SEND_SECURITIES_TO_XCSD_BISTECH).getObjid());
				DVPUtil.makeNotification(ErrorConstants._0000_errorCode, notifSP);

			}
			
			if (spin.getAsString(PARAM_KEY_PURPOSE).equals(DVPConstants.PURPOSE_SENDER_EXST_BISTECH)) { // gönderen tanımlı ttşv-EXST

				DVPContract dvp = DVPUtil.getDVPContractByContractNoWithoutSLStat(spin.getAsString(PARAM_KEY_TRAD_ID));

				if (dvp.getDvpOpStat().equals(KSPConstants.DVP_OPSTAT_KABULONAY)) {
					dvp.setRealizeTxId(spin.getAsString(PARAM_KEY_TX_ID));
					dvp.setExstTxId(spin.getAsString(PARAM_KEY_TX_ID));
					session.update(dvp);
					session.flush();
				}
			}
			else {
				BistechMsgDetails newMessageDetail = new BistechMsgDetails();
				newMessageDetail.setTxId(spin.getAsString(PARAM_KEY_TX_ID));
				newMessageDetail.setRelTxId(spin.getAsString(PARAM_KEY_REL_TX_ID));
				newMessageDetail.setDvpContractno(spin.getAsString(PARAM_KEY_DVP_CONTRACTNO));
				newMessageDetail.setPoolId(spin.getAsString(PARAM_KEY_POOL_ID));
				
				if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_POOL_INST_NO)))
					newMessageDetail.setPoolInstNo(Integer.valueOf(spin.getAsString(PARAM_KEY_POOL_INST_NO)));
				if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_POOL_TOTAL_NO)))
					newMessageDetail.setPoolTotalNo(Integer.valueOf(spin.getAsString(PARAM_KEY_POOL_TOTAL_NO)));

				newMessageDetail.setLinkCcpInstNo(spin.getAsString(PARAM_KEY_LINK_CCP_INST_NO));
				
				if (spin.existsAndNotBlank(PARAM_KEY_VALOR_DATE))
					newMessageDetail.setValorDate(MKKDateTimeUtil.parseMKKDateDashFormattedString(spin.getAsString(PARAM_KEY_VALOR_DATE)));
				
				newMessageDetail.setSdrMbr(spin.getAsString(PARAM_KEY_SDR_MBR));
				newMessageDetail.setRcvMbr(spin.getAsString(PARAM_KEY_RCV_MBR));
				newMessageDetail.setSdrAcc(spin.getAsString(PARAM_KEY_SDR_ACC));
				newMessageDetail.setRcvAcc(spin.getAsString(PARAM_KEY_RCV_ACC));
				newMessageDetail.setIsin(spin.getAsString(PARAM_KEY_ISIN));
				newMessageDetail.setAddDefCode(spin.getAsString(PARAM_KEY_ADD_DEF_CODE));
				
				if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_DVP_AMOUNT)))
					newMessageDetail.setDvpAmount(new BigDecimal(spin.getAsString(PARAM_KEY_DVP_AMOUNT)));
				if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_LINK_NET_AMOUNT)))
					newMessageDetail.setLinkNetAmount(new BigDecimal(spin.getAsString(PARAM_KEY_LINK_NET_AMOUNT)));
				if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_CASH_AMOUNT)))
					newMessageDetail.setCashAmount(new BigDecimal(spin.getAsString(PARAM_KEY_CASH_AMOUNT)));
				
				newMessageDetail.setLinkMbr(spin.getAsString(PARAM_KEY_LINK_MBR));
				newMessageDetail.setLinkAcc(spin.getAsString(PARAM_KEY_LINK_ACC));
				newMessageDetail.setPartial(StringUtils.equals(spin.getAsString(PARAM_KEY_PARTIAL), "PART") ? "Y" : "N");
				newMessageDetail.setMsgFunctionOid(DVPUtil.getDefinedMsgFunc(spin.getAsString(PARAM_KEY_TYPE), spin.getAsString(PARAM_KEY_PURPOSE)));
				newMessageDetail.setChainStatus(spin.getAsString(PARAM_KEY_CHAIN_STATUS));
				newMessageDetail.setSenderRef(spin.getAsString(PARAM_KEY_SENDER_REFERENCE));
				newMessageDetail.setCreditTotalNo(spin.getAsString(PARAM_KEY_CREDIT_TOTAL_NO));
				newMessageDetail.setDebitTotalNo(spin.getAsString(PARAM_KEY_DEBIT_TOTAL_NO));
				
				if (!StringUtils.isEmpty(mbrAmountText)) {
					if (spin.getAsString(PARAM_KEY_PURPOSE).equals(DVPConstants.PURPOSE_SEND_SECURITIES_TO_XCSD_BISTECH)) {
						if (splittedText.length > 6) 
							newMessageDetail.setChainNetAmount(new BigDecimal(splittedText[6]));
					}
					else {
						if (splittedText.length > 7)
							newMessageDetail.setChainNetAmount(new BigDecimal(splittedText[7]));
					}

					if (splittedText.length > 2) {
						// linkingparticipantid
						String defMember = splittedText[2];
						String defMemberID = "";
						if (defMember.length() >= 8)
							defMemberID = DVPUtil.getMbrIDFromBic(defMember);
						else 
							defMemberID = StringUtils.substring(defMember, defMember.length() - 3);

						if (StringUtils.isEmpty(defMemberID))
							defMemberID = defMember;

						newMessageDetail.setDefMemberId(defMemberID);
					}
				}

				session.save(newMessageDetail);
				session.flush();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}