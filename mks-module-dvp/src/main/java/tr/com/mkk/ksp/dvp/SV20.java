package tr.com.mkk.ksp.dvp;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLRD_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_MKK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_PIECE_BLOCKAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_UNIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TB_ORDER_SEQ;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_DATE;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.ecommodity.orm.ECExchangeContract;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.DVP)
public class SV20 {

	/**
	 * <b>Servis adi: </b>SV_WS_TRANSFER_TAKASBANK_INSERT_ORDER <br>
	 * <b>Amac: </b>Şartlı Virman Sözleşme girişi dondurur. <br>
	 * Şartlı virman işlemlerinde Borç kapama ifadesi SVBLK talimatlarına karşılık gelir.</br>
	 * <br>
	 * <b>Spect: </b>SV20 SV SÖZLEŞMELERİNİ GÖNDER
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV_WS_TRANSFER_TAKASBANK_INSERT_ORDER)
	public SP processOrder(SP spIn) throws KSPException {
		
		SP spOut = new SP();
		try {
			BigDecimal orderIndex 	= spIn.get(PARAM_KEY_ORDER_INDEX).toBigDecimal();
			String clrdMbrId	  	= spIn.getAsString(PARAM_KEY_CLRD_MBR_ID);
			String contractNo 	  	= spIn.getAsString(PARAM_KEY_CONTRACT_NO);
			String isinCode 	  	= spIn.getAsString(PARAM_KEY_ISIN);
			String micCode 		  	= spIn.getAsString(PARAM_KEY_MIC);
			String rcvAccNo 	  	= spIn.getAsString(PARAM_KEY_RCV_ACC_NO);
			String rcvSubAccNo 	  	= spIn.getAsString(PARAM_KEY_RCV_SUB_ACC_NO);
			String rcvMbrId 	 	= spIn.getAsString(PARAM_KEY_RCV_MBR_ID);
			String secAddDef 	  	= spIn.getAsString(PARAM_KEY_SEC_ADD_DEF);
			BigDecimal secUnit 	  	= spIn.get(PARAM_KEY_SEC_UNIT).toBigDecimal();
			String sdrAccNo		  	= spIn.getAsString(PARAM_KEY_SDR_ACC_NO);
			String sdrSubAccNo	  	= spIn.getAsString(PARAM_KEY_SDR_SUB_ACC_NO);
			String sdrMbrId 		= spIn.getAsString(PARAM_KEY_SDR_MBR_ID);
			String strValorDate 	= spIn.getAsString(PARAM_KEY_VALOR_DATE);
			String messageOid 		= spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			String msgType 			= spIn.getAsString(PARAM_KEY_TYPE);
			String msgFunction 		= spIn.getAsString(PARAM_KEY_PURPOSE);
			String sender			= spIn.getAsString(PARAM_KEY_SENDER);
			String senderMember 	= spIn.getAsString(PARAM_KEY_SENDER_MEMBER);
			String isPieceBlockage 	= spIn.getAsString(PARAM_KEY_IS_PIECE_BLOCKAGE);
			String tbOrderSeq 		= spIn.getAsString(PARAM_KEY_TB_ORDER_SEQ);

			String userType   = DVPUtil.getUserType(sender);
			String isinMicOid = DVPUtil.validateIsinMic(userType, msgType, msgFunction, micCode, isinCode);

			DVPUtil.isUniqueTbOrderSeq(isinMicOid, strValorDate, tbOrderSeq);

			if (StringUtils.equals(micCode, KSPConstants.MICS_ELUS) && StringUtils.isEmpty(tbOrderSeq))
				throw new KSPException(ErrorConstants.US74_errorCode);

			String sdrAccOid = DVPUtil.validateAccount(userType, msgType, msgFunction, sdrMbrId, sdrAccNo, KSPConstants.SENDER);
			
			String tbblkInstOid = "";
			if (StringUtils.equals(micCode, KSPConstants.MICS_ELUS)) {
				ECExchangeContract ec = getExchangeContractDetail(tbOrderSeq, isinMicOid, strValorDate, sdrAccOid);
				if (ec == null) {
					MkkLogger.log(MkkLevel.INFO, String.format("No record found for orderSeqNo: %s, isinMicOid: %s, sdrAccOid: %s", tbOrderSeq, isinMicOid, sdrAccOid));
					throw new KSPException(ErrorConstants.OD01_errorCode, "İlgili sözleşme bulunamadı");
				}
				
				if (ec.getAmount().compareTo(secUnit) != 0) {
					MkkLogger.log(MkkLevel.INFO, String.format("Amounts are different !! >> ecAmount: %s, secUnit: %f", ec.getAmount(), secUnit));
					throw new KSPException(ErrorConstants.SV93_errorCode, "Mesajda gönderilen blokaj miktarı ilgili TB sözleşme numarasına ait blokaj miktarı ile eşit olmalıdır.");
				}
				
				tbblkInstOid = ec.getInstOid();
				
				MkkLogger.log(MkkLevel.INFO, String.format("tbblkInstOid: %s for tbOrderSeq: %s", tbblkInstOid, tbOrderSeq));
			}

			if (!isPieceBlockage.equals("Y"))
				throw new KSPException(ErrorConstants.SV66_errorCode, "Sözleşme numarası daha önce kullanılmamış olmalıdır");

			DVPContract tempDvpCon = DVPUtil.getDVPContractByContractNoWithoutSLStat(contractNo);
			if (tempDvpCon != null)
				throw new KSPException(ErrorConstants.SV44_errorCode, "Sözleşme numarası daha önce kullanılmamış olmalıdır");

			String sdrMbrOid = DVPUtil.validateMember(userType, sdrMbrId, msgType, msgFunction, micCode, KSPConstants.SENDER);
			DVPUtil.isDvpCapable(sdrMbrId);

			String sdrSubAccOid = DVPUtil.getSubAccountFromCode(sdrSubAccNo);
			if (sdrSubAccOid == null)
				throw new KSPException(ErrorConstants.Y007_errorCode, "Gönderen alt hesap kodu sistemde tanımlı değil", new String[] { sdrSubAccNo });

			String rcvMbrOid = DVPUtil.validateMember(userType, rcvMbrId, msgType, msgFunction, micCode, KSPConstants.RECEIVER);
			DVPUtil.isDvpCapable(rcvMbrId);
			String rcvAccOid    = DVPUtil.validateAccount(userType, msgType, msgFunction, rcvMbrId, rcvAccNo, KSPConstants.RECEIVER);
			String rcvSubAccOid = DVPUtil.getSubAccountFromCode(rcvSubAccNo);
			if (rcvSubAccOid == null)
				throw new KSPException(ErrorConstants.Y007_errorCode, "Alan alt hesap kodu sistemde tanımlı değil", new String[] { rcvSubAccNo });

			String msgFuncOid = DVPUtil.getDefinedMsgFunc(KSPConstants.SARTLI_VIRMAN, msgFunction);
			DVPUtil.isSubAccsAuthDefined(sdrSubAccOid, rcvSubAccOid, msgFuncOid, KSPConstants.INPUT);

			String saDefOid = DVPUtil.validateAddDefCode(userType, msgType, msgFunction, secAddDef, KSPConstants.SENDER, sdrMbrOid);
			DVPUtil.controlSecurityProcessed(isinMicOid, saDefOid);
						
			SP omniBusSP = new SP();
			omniBusSP.setServiceName(MksServiceEnum.CONTROL_OMNIBUS_ACCOUNT);
			omniBusSP.put(PARAM_KEY_SENDER			, sender);
			omniBusSP.put(PARAM_KEY_SENDER_ACC_OID	, sdrAccOid);
			omniBusSP.put(PARAM_KEY_RECEIVER_ACC_OID, rcvAccOid);
			omniBusSP.put(PARAM_KEY_ISIN			, isinCode);
			omniBusSP.put(PARAM_KEY_IS_MKK			, false);
			ServiceExecuter.execute(omniBusSP);
			
			// OR50 ABS Kontrol Servisi
			SP controlSP = new SP();
			controlSP.setServiceName(MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS);
			controlSP.put(PARAM_KEY_MSG_TYPE			, msgType);
			controlSP.put(PARAM_KEY_USER_CODE			, sender);
			controlSP.put(PARAM_KEY_FROM_MBR_ID_OID		, sdrMbrOid);
			controlSP.put(PARAM_KEY_FROM_CSD_ACC_ID_OID	, sdrAccOid);
			controlSP.put(PARAM_KEY_TO_CSD_ACC_ID_OID	, rcvAccOid);
			controlSP.put(PARAM_KEY_ISIN_MIC_OID		, isinMicOid);
			ServiceExecuter.execute(controlSP);

			Session session = HibernateUtil.getSession();
			
			DVPContract dvpCon = new DVPContract();
			dvpCon.setSdrMbrIdOid(sdrMbrOid);
			dvpCon.setSdrAccIdOid(sdrAccOid);
			dvpCon.setSdrSubAccNoOid(sdrSubAccOid);
			dvpCon.setRcvMbrIdOid(rcvMbrOid);
			dvpCon.setRcvAccIdOid(rcvAccOid);
			dvpCon.setRcvSubAccNoOid(rcvSubAccOid);
			dvpCon.setIsinMicOid(isinMicOid);
			dvpCon.setAddDefCodeOid(saDefOid);
			dvpCon.setValorDate(strValorDate);
			dvpCon.setDvpContractNo(contractNo);
			dvpCon.setDvpAmount(secUnit);
			dvpCon.setDvpOpStat(KSPConstants.DVP_OPSTAT_KABULONAY);
			dvpCon.setDvpSource(KSPConstants.DVP_SOURCE_TAKASBANK);
			if (StringUtils.equals(micCode, KSPConstants.MICS_ELUS))
				dvpCon.setTbOrderSeq(tbOrderSeq);

			dvpCon.setAmount(BigDecimal.ZERO);
			dvpCon.setTransAmount(BigDecimal.ZERO);
			dvpCon.setIsPieceBlockage(isPieceBlockage);
			dvpCon.setMsgIdOid(messageOid);
			dvpCon.setMsgSeqNo(orderIndex);
			dvpCon.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(dvpCon);
			session.flush();

			// Takasa tanımlama yapılan durumlarda takasa tanımlayan üye sözleşmenin göndereni ise borç kapamanın yapılmaması için SVBLK talimatı GO durumunda oluşturulur.
			String instStatus;
			if (clrdMbrId != null && clrdMbrId.equals(sdrMbrId))
				instStatus = KSPConstants.ON_GIRIS;
			else
				instStatus = StringUtils.equals(micCode, KSPConstants.MICS_ELUS) ? KSPConstants.ANLIK : KSPConstants.ILK_GIRIS;
			
			String senderTypeCode = DVPUtil.call_ACCOUNT_GET_MEMBER(senderMember, "", "").getAsString(PARAM_KEY_MBR_TYPE_CODE);
			
			String instructionOid = createInstruction(dvpCon, instStatus, senderTypeCode, isPieceBlockage, StringUtils.equals(micCode, KSPConstants.MICS_ELUS), tbblkInstOid);

			DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);

			/**
			 * Sözleşme giriş mesajında takasa tanımlılık varsa SV20WS sınıfında takasa tanımlılık takep işlemini gerçekleştirmek için REQUEST_LINK_DVP(SV26.processOrder_CLRD_DVP_REQUEST(SP) metodu)
			 * servisi çağrılıyor. Takasa tanımlılık talepte hata alınması durumunda GO durumunda oluşturulan borç kapatma talimatının gerçekleşebilmesi için durumu BK olarak güncelleniyor. tmpSP
			 * nesnesinde bulunan MKK_INST_OID değeri bu güncellemenin yapılabilmesi için SV20WS nesnesine döndürülüyor.
			 */
			spOut.put(PARAM_KEY_MKK_INST_OID, instructionOid);
		}
		catch (Exception e2) {
			ExceptionHandler.throwException(e2);
		}
		
		return spOut;
	}
	
	public static String createInstruction(DVPContract dvpc, String status, String mbrTypeCode, String isPieced, boolean isElus, String tbblkInstOid) throws KSPException {
		try {
			MKKDateTime startDate = new MKKDateTime(true);
			String sysTimeStr	  = new MKKDateTime(false).toTimeString();
			MKKDateTime valorDate = new MKKDateTime(dvpc.getValorDate());
			if (MKKDateTimeUtil.isBeforeDate(startDate, valorDate)) {
				startDate = valorDate;
				sysTimeStr = "090000";
			}
			String startDateStr = startDate.toDateString();

			String instCode = KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI;
			if (mbrTypeCode.equals(KSPConstants.ARACI_KURUM))
				instCode = KSPConstants.AK_SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI;
			else if (mbrTypeCode.equals(KSPConstants.TAKAS))
				instCode = KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI;

			String fromSubAcc  = isElus? KSPConstants.TICARET_BORSASI_BLOKAJ_ALT_HESABI : KSPConstants.SERBEST;
			String toSubAcc    = KSPConstants.SARTLI_VIRMAN_BLOKAJ;
			String instDate    = valorDate.toString();
			String pieced      = StringUtils.equals(isPieced, DVPConstants.NOT_PIECE_BLOCKAGE) ? DVPConstants.PIECE_BLOCKAGE_NO : DVPConstants.PIECE_BLOCKAGE_YES;
			List<String> relatedInstOidList = Arrays.asList(tbblkInstOid);
			
			return DVPUtil.createInstructionWithDGS(dvpc, instCode, fromSubAcc, toSubAcc, instDate, startDateStr, sysTimeStr, status, pieced, dvpc.getMsgIdOid(), dvpc.getDvpContractNo(), dvpc.getDvpAmount(), relatedInstOidList);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	@SuppressWarnings("unchecked")
	private static ECExchangeContract getExchangeContractDetail(String orderSeqNo, String isinMicOid, String settlementDate, String sdrAccOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ec from ECExchangeContract ec,ErrorCode err ");
			queryBuilder.append(" where ec.settlementDate	= :date 				");
			queryBuilder.append("   and ec.isinMicOid 		= :isinMicOid 			");
			queryBuilder.append("   and ec.orderSeqNo 		= :orderSeqNo 			");
			queryBuilder.append("   and err.objid 			= ec.errorCodeOid 		");
			queryBuilder.append("   and ec.sdrCsdAccIdOid 	= :sdrCsdAccIdOid		");
			queryBuilder.append("   and err.errorCode		= :errorCode			");
			
			Query<ECExchangeContract> query = session.createQuery(queryBuilder.toString());
			query.setParameter("date"			, MKKDateTimeUtil.parseMKKDateFormattedString(settlementDate));
			query.setParameter("errorCode"		, ErrorConstants._0000_errorCode);
			query.setParameter("orderSeqNo"		, orderSeqNo);
			query.setParameter("isinMicOid"		, isinMicOid);
			query.setParameter("sdrCsdAccIdOid"	, sdrAccOid);
			List<ECExchangeContract> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
}