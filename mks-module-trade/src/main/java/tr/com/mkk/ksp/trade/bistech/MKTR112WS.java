package tr.com.mkk.ksp.trade.bistech;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLOCKAGE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXPIRY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_EXECUTION_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GUARANTEE_TRANSFER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IMMEDIATE_TRANSFER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_MKTR212;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KT_PROCESS_TO_END_AUTH_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_EXECUTION_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARTIAL_BLOCKAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARTIAL_TRANSFER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVESTOR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVESTOR_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVESTOR_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVESTOR_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVESTOR_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVESTOR_SURNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVESTOR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_SEND_INVS_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_INVESTOR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_INVESTOR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_INVESTOR_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_INVESTOR_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSFER_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSFER_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSFER_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSFER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML;

import java.io.IOException;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class MKTR112WS implements KSPConstants {
	
	public static SP processMktrKtTransfer(SP spIn) throws KSPException, IOException {

		boolean executeSerial 	= CacheUtil.getGeneralParamValue(TradeConstants.GENERAL_PARAM_HTR212_KT_EXECUTE_SERIAL, KSPConstants.HAYIR).equals(KSPConstants.EVET);

		String purpose 			= KSPConstants.PURPOSE_NEW_TRANSFER_CSV;
		String msgType 			= KSPConstants.KIYMET_TRANSFER;
		String micCode 			= KSPConstants.MICS_XIST;
		
		String sender	 		= spIn.getAsString(PARAM_KEY_SENDER);
		String messageId		= spIn.getAsString(PARAM_KEY_MESSAGE_ID);
		String messageOid 		= spIn.getAsString(PARAM_KEY_MESSAGE_OID);
		String senderType	 	= spIn.getAsString(PARAM_KEY_SENDER_TYPE);
		String msgFuncOid		= spIn.getAsString(PARAM_KEY_MSG_FUNCTION_OID);
		String senderReference  = spIn.getAsString(PARAM_KEY_SENDER_REFERENCE);
		
		CsvReader csv 			= CsvReader.parse(spIn.getAsString(PARAM_KEY_XML));
		
		csv.readRecord(); // Remove Header (0-rowNumber, 1-memberId, 2-custodyMemberId, 3-endInvestorId, 4-isin, 5-netQuantity, 6-debitOrCredit, 7-ccpOrNccp, 8-blockOrPool, 9-fundId)
		csv.readRecord(); // Remove After Header Row (20240430, 6)
					
		String isin				= "";
		String csvRow 			= "";
		String orderNo			= "";
		String invRegNo			= "";
		String invTitle			= "";
		String rcvInvAccNo		= "";
		String invLastName		= "";
		String senderMember     = "";
		String invFirstName		= "";
		String sndrInvAccNo		= "";
		String transferAmount	= "";
		
		String today 			= new MKKDateTime(true).toDateString();
		String rcvMbrId			= KSPConstants.TAKASBANK_CODE;
		
		SP order				= new SP();
		SP investorSP			= new SP();

		while (csv.readRecord()) {
			try {		
				if(StringUtils.equals(csv.get(6), KSPConstants.ALACAK) && StringUtils.equals(csv.get(8), TradeConstants.BLOCK)) {
					
					// 1,TIB,TIB,1,TRAASELS91H2,1.000,C,CCP,BLOCK,AEH

					csvRow 			= csv.getRawRecord();
					
					orderNo 		= csv.get(0);
					senderMember 	= csv.get(1);
					rcvInvAccNo     = csv.get(9);
					isin 			= csv.get(4);
					transferAmount	= csv.get(5);
					sndrInvAccNo    = "" ;
					
					investorSP.clear();
					investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
					investorSP.put(PARAM_KEY_MEMBER_ID, rcvMbrId); 
					investorSP.put(PARAM_KEY_ACC_NO, 	rcvInvAccNo);
					investorSP = ServiceExecuter.execute(investorSP);
					
					invRegNo 		= investorSP.getAsStringNotFound(PARAM_KEY_LIST, 0, PARAM_KEY_REG_NO);
					invFirstName 	= investorSP.getAsStringNotFound(PARAM_KEY_LIST, 0, PARAM_KEY_FIRST_NAME);
					invLastName		= investorSP.getAsStringNotFound(PARAM_KEY_LIST, 0, PARAM_KEY_LAST_NAME);
					invTitle	 	= investorSP.getAsStringNotFound(PARAM_KEY_LIST, 0, PARAM_KEY_TITLE);
					
					if(StringUtils.isNotEmpty(csv.get(9))) {
						String accountNo = TradeUtil.getAccountByChMbrCodeAndMbrIdAndAccountClass(csv.get(9), csv.get(2), KSPConstants.YTRMC_FONU_ISLEMCI_SKLM_HSB);
						
						if (StringUtils.isEmpty(accountNo))
							accountNo = TradeUtil.getAccountByChMbrCodeAndMbrIdAndAccountClass(csv.get(9), csv.get(2), KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB);
						
						if(StringUtils.isNotEmpty(accountNo))
							sndrInvAccNo = accountNo;					
					}
					
					order.clear();
					order.put(PARAM_KEY_CSV_ROW, 						csvRow			);
					order.put(PARAM_KEY_MESSAGE_ID, 					messageId		);
					order.put(PARAM_KEY_MESSAGE_OID, 					messageOid		);
					order.put(PARAM_KEY_TYPE, 							msgType			);
					order.put(PARAM_KEY_SENDER_TYPE, 					senderType		);
					order.put(PARAM_KEY_SENDER, 						sender			);
					order.put(PARAM_KEY_PURPOSE, 						purpose			);
					order.put(PARAM_KEY_MSG_FUNCTION_OID, 				msgFuncOid		);
					order.put(PARAM_KEY_SENDER_REFERENCE, 				senderReference	);
					order.put(PARAM_KEY_ORDER_NO, 						orderNo			);
					order.put(PARAM_KEY_TRANSFER_DATE, 					today			);
					order.put(PARAM_KEY_VALOR_DATE, 					today			);
					order.put(PARAM_KEY_ORDER_INDEX, 					orderNo			);
					order.put(PARAM_KEY_SENDER_INVESTOR_ACC_NO, 		sndrInvAccNo	); 
					order.put(PARAM_KEY_SENDER_MEMBER, 					senderMember	);
					order.put(PARAM_KEY_RCV_INVESTOR_NAME, 				invFirstName	);
					order.put(PARAM_KEY_RCV_INVESTOR_SURNAME, 			invLastName		);
					order.put(PARAM_KEY_RCV_INVESTOR_TITLE, 			invTitle		);
					order.put(PARAM_KEY_RCV_INVESTOR_REG_NO, 			invRegNo		);
					order.put(PARAM_KEY_RCV_INVESTOR_ACC_NO, 			rcvInvAccNo		);
					order.put(PARAM_KEY_TRANSFER_AMOUNT, 				transferAmount	);
					order.put(PARAM_KEY_MIC, 							micCode			);
					order.put(PARAM_KEY_ISIN, 							isin			);
					order.put(PARAM_KEY_EXPIRY_DATE, 					today			);
					order.put(PARAM_KEY_SENDER_INVESTOR_REF, 			""				);
					order.put(PARAM_KEY_SEC_SEND_INVS_KEY, 				""				);
					order.put(PARAM_KEY_SENDER_MEMBER_DESC, 			""				);
					order.put(PARAM_KEY_SENDER_INVESTOR_DESC, 			""				);
					order.put(PARAM_KEY_RCV_INVESTOR_REF, 				""				);
					order.put(PARAM_KEY_BLOCKAGE_CODE, 					"2"				);
					order.put(PARAM_KEY_IS_MKTR212, 					true			);
					order.put(PARAM_KEY_MSG_CHANNEL, 					PARAM_KEY_CSV						                        );
					order.put(PARAM_KEY_SEC_ADD_DEF_CODE, 				EK_TANIM_ACIK						                        );
					order.put(PARAM_KEY_RCV_MEMBER_ID, 					TAKASBANK_CODE						                        );
					order.put(PARAM_KEY_PRIORITY, 						TALIMAT_ONCELIK_BES					                        );
					order.put(PARAM_KEY_IMMEDIATE_TRANSFER, 			TRANSFER_IS_NOT_IMMEDIATE			                        );
					order.put(PARAM_KEY_PARTIAL_TRANSFER, 				TRANSFER_IS_PARTIAL_TRANSFER		                        );
					order.put(PARAM_KEY_TRANSFER_REASON, 				TRANSFER_REASON_MENKUL_KIYMET_TERCIHLI_PAY_REPO_BLOKAJ_ALMA	);
					order.put(PARAM_KEY_RCV_INVESTOR_SUB_ACC_NO, 		REPO_TAKAS_BLOKE_ALT_HESAP			                        );
					order.put(PARAM_KEY_SENDER_INVESTOR_SUB_ACC_NO, 	REPO_TAKAS_BLOKE_ALT_HESAP			                        );
					order.put(PARAM_KEY_TRANSFER_TYPE, 					TRANSFER_TYPE_DIRECT				                        );
					order.put(PARAM_KEY_PARTIAL_BLOCKAGE, 				TRANSFER_IS_NOT_PARTIAL_BLOCKAGE	                        );
					order.put(PARAM_KEY_FIRST_EXECUTION_TIME,	 		DEFAULT_INST_START_TIME				                        );
					order.put(PARAM_KEY_LAST_EXECUTION_TIME, 			DEFAULT_INST_END_TIME				                        );
					order.put(PARAM_KEY_GUARANTEE_TRANSFER, 			TRANSFER_IS_NOT_GUARANTEED			                        );
					order.put(PARAM_KEY_KT_PROCESS_TO_END_AUTH_FLAG,	KT_PROCESS_TO_END_AUTH_FLAG			                        );

					order.setServiceName(MksServiceEnum.KT_NEW_TRANSFER);

					if (executeSerial)
						ServiceExecuter.executeInNewTx(order);
					else
						ServiceExecuter.executeInQueue(order, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);
					
				}
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, "Error occured. : " + csvRow, e);
			}
		}		
	
		return new SP();
	}

}
