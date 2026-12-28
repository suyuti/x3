/*
 * Created on 25.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.transfer.presentation.aurora;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.ksp.transfer.orm.MsgOrderTaxInfos;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 *
 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class KT18AU extends AuroraScreenUI {
	private static final int OBJID = 0;
	private static final int MESSAGE_ID = 1;
	private static final int SENDER_REFERENCE = 2;
	private static final int MSG_SEQ_NO = 3;
	private static final int VALOR_DATE = 4;
	private static final int SDR_MBR_ACC_NO = 5;
	private static final int SDR_SUB_ACC_CODE = 6;
	private static final int SDR_MBR_ID = 7;
	private static final int RCV_MBR_ID = 8;
	private static final int LATEST_DATE = 9;
	private static final int GUARANTEED = 10;
	private static final int SDR_INV_TEXT = 11;
	private static final int RCV_MBR_ACC_NO = 12;
	private static final int RCV_SUB_ACC_CODE = 13;
	private static final int ISIN = 14;
	private static final int MIC = 15;
	private static final int TRANS_AMOUNT = 16;
	private static final int SEC_TRANS_OP_TYPE = 17;
	private static final int SDR_REF = 18;
	private static final int TRANSFER_COMMENT = 19;
	private static final int PARCALI_TRANS = 20;
	private static final int RELATED_SEC_TRANS_ENTRY = 21;
	private static final int MESSAGE_ID_OID = 22;
	private static final int SEC_ADD_DEF_CODE = 23;
	private static final int RCV_FIRST_NAME = 24;
	private static final int RCV_LAST_NAME = 25;
	private static final int RCV_TITLE = 26;
	private static final int RCV_REG_NO = 27;

	private static String purpose;

	public static void validate(CSBag inBag) throws CSException {
		try {
			if (inBag.get(TransferConstants.KT_STATUE_TYPE) == null) {
				ExceptionHandler.throwCSException("Validation Error: İşlem ( Purpose ) bilgisi alınamadı.");
			}
			if (inBag.get(TransferConstants.KT_BUTTON) == null) {
				ExceptionHandler.throwCSException("Hangi tuşa basıldığı anlaşılamadı.");
			}
			String statuType = inBag.get(TransferConstants.KT_STATUE_TYPE).toString();
			String buttonType = inBag.get(TransferConstants.KT_BUTTON).toString();
			if (statuType.equals("ONAY") || statuType.equals("KURUM_DISI_ONAY") || statuType.equals("KURUM_ICI_ONAY")) {
				if (!(buttonType.equals("ACCEPT") || buttonType.equals("CANCEL") || buttonType.equals("UPDATE"))) {
					ExceptionHandler.throwCSException("Onay statüsünde iken Onay ,İptal veya Güncelleme tuşlarından farklı bir tuş bilgisi alındı.");
				}
			}
			else if (statuType.equals("ILK")) {
				if (!(buttonType.equals("ACCEPT") || buttonType.equals("RED") || buttonType.equals("UPDATE"))) {
					ExceptionHandler.throwCSException("İlk Kabul statüsünde iken Onay  veya Red tuşlarından farklı bir tuş bilgisi alındı.");
				}
			}
			else if (statuType.equals("KABUL")) {
				if (!(buttonType.equals("ACCEPT") || buttonType.equals("UPDATE"))) {
					ExceptionHandler.throwCSException(" Kabul statüsünde iken Onay  veya Güncelleme tuşlarından farklı bir tuş bilgisi alındı.");
				}
			}
			else if (statuType.equals("RED")) {
				if (!(buttonType.equals("RED") || buttonType.equals("UPDATE"))) {
					ExceptionHandler.throwCSException(" Kabul red statüsünde iken Red veya Güncelleme tuşlarından farklı bir tuş bilgisi alındı.");
				}
			}
			else {
				ExceptionHandler.throwCSException("Statü bilgisi alınamadı.");
			}
			boolean kayit_var_mi = false;
			for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
				if (inBag.get("OTABLE", i, "Choose").toString().equals("1")) {
					kayit_var_mi = true;
					i = inBag.getSize("OTABLE");
				}
			}
			// tabloda emirler geliyorsa;
			if (!kayit_var_mi) {
				ExceptionHandler
				        .throwCSException("'İşlemi gerçekleştirebilmek için tablodan satırbaşındaki kutucuk işaretlenerek transfer seçilmelidir.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
	}

	/**
	 * Ekran tarafından KAYDET tuşunu karşılayan service Kıymet transferinin onaylanması için kullanılıyor.. Onaylanan emirler ONAY statüsüne alınıyor... Onaylanırken hata alan emirler iptal
	 * ediliyor...
	 * 
	 * MKK_KT18_CONFIRM_000
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT18_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout;
		SP orderResult = new SP();
		try {
			// Gerekli bilgilerin olup olmadığını kontrol edecek...
			validate(inBag);
			// Gelen işlem için hangi purpose istenmiş
			String statue_type = inBag.get(TransferConstants.KT_STATUE_TYPE).toString();
			String button = inBag.get(TransferConstants.KT_BUTTON).toString();

			String processToEndAuthFlag = TransferConstants.PROCESS_TO_END_FLAG_IS_TRUE;

			// iLGİLİ PURPOSE BULUNUYOR..
			purpose = find_PURPOSE_FOR_KT18(statue_type, button);

			// Mesaj kayıt işlemi..
			spout = createMessage(inBag, KSPConstants.KIYMET_TRANSFER, purpose);

			String msgFunctionOid = spout.getAsString("MSG_FUNCTION_OID");

			// emir numarası vermek için
			int orderIndex = 0;

			// Gelen isteğe göre ilgili servis çağrılacak...
			if (statue_type.equals("ONAY") || statue_type.equals("KURUM_ICI_ONAY") || statue_type.equals("KURUM_DISI_ONAY")) {
				// Onay tuşuna basıldıysa
				if (button.equals("ACCEPT")) {
					for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
						try {

							if (inBag.get("OTABLE", i, "Choose").toString().equals("1")) {
								if (TransferConstants.KT_PARTIAL_TRANSFER_YES.equals(inBag.get("OTABLE", i, "Piece_Transfer").toString()) && inBag.get("OTABLE", i, "SecAddDef").toString().length() > 1
								        && TransferConstants.EK_TANIM_BAGLAM.equals(inBag.get("OTABLE", i, "SecAddDef").toString().substring(1, 2))) {
									throw new KSPException(ErrorConstants.KT150_errorCode, "");
								}

								if (inBag.get("OTABLE", i, "Message") == null || inBag.get("OTABLE", i, "Message").toString().equals(""))
									ExceptionHandler.throwCSException("Mesaj numarası tanımlı değil");

								if (inBag.get("OTABLE", i, "Order") == null || inBag.get("OTABLE", i, "Order").toString().equals(""))
									ExceptionHandler.throwCSException("Emir numarası tanımlı değil");

								orderIndex++;
								String relatedMessageId = inBag.get("OTABLE", i, "Message").toString();
								String relatedOrderNo = inBag.get("OTABLE", i, "Order").toString();

								// eğer bu parametre varsa ve 1 ise sicil
								// eşleşmesi kontrolünün yapılacağını bildirir
								// kurum içi giden onay ve kurum dışı giden onay
								// durumlarında parametre dolu gelir.
								// üyenin durumunun kapalı olması halinde
								// transfer işlemini vekaleten MKK, TVS
								// yapıyorsa bu kontrol geçerlidir.
								// açık üye transferlerinde sicil eşleşmesi
								// şartı aranmaz.
								if (inBag.get("UNMATCHED_REG_NO_FLAG").toString().equals("false")) {

									SecTransEntry cancelledOrder = TransferUtil.getTransferInformation(relatedMessageId, relatedOrderNo);

									SP senderMemberSP = new SP();
									senderMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
									senderMemberSP.put("OID", cancelledOrder.getSdrMbrIdOid());

									senderMemberSP = ServiceExecuter.execute(senderMemberSP);

									if (senderMemberSP.existsKey("MBR_STATUS_CODE")) {
										if (!senderMemberSP.getAsString("MBR_STATUS_CODE").equals(KSPConstants.MEMBER_STATUS_ACTIVE)) { // üyenin
										                                                                                                // durumu
										                                                                                                // Aktif
										                                                                                                // haricinde
										                                                                                                // ise

											SP invSP = new SP();
											invSP.put("SDR_MBR_ID_OID", cancelledOrder.getSdrMbrIdOid());
											invSP.put("SDR_INV_ACC_NO_OID", cancelledOrder.getSdrInvAccNoOid());
											invSP.put("RCV_MBR_ID_OID", cancelledOrder.getRcvMbrIdOid());
											invSP.put("RCV_INV_ACC_NO_OID", cancelledOrder.getRcvInvAccNoOid());
											invSP.setServiceName(MksServiceEnum.CONTROL_ACCOUNT_REGISTRY_NO);
											invSP = ServiceExecuter.execute(invSP);

											if (invSP.getAsString("IS_REG_NO_MATCHED").equals("false")) // gönderen
											                                                            // ve
											                                                            // alan
											                                                            // hesabın
											                                                            // sicilleri
											                                                            // arasında
											                                                            // eşleşme
											                                                            // yada
											                                                            // ortaklık
											                                                            // yoksa
											{
												orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
												orderResult.put("LIST", orderIndex, "MESSAGE_ID", relatedMessageId);
												orderResult.put("LIST", orderIndex, "ORDER_NO", relatedOrderNo);
												orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Hayır seçildiği için işleme devam edilmedi.");

												continue;
											}
										}
									}
									else
										throw new KSPException("Uye statusu bulunamadı.");
								}
								spout.put("RCV_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "ReceiverSubAcc").toString());
								spout.put("SENDER_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "SenderSubAcc").toString());
								TransferUtil.call_SERVICE_KT(spout,
								        orderIndex,
								        relatedMessageId,
								        relatedOrderNo,
								        inBag.get("OTABLE", i, "Description").toString(),
								        MksServiceEnum.KT_CONFIRM_TRANSFER,
								        orderResult,
								        TransferConstants.CHECK_FLAG_IS_TRUE,
								        TransferConstants.KT_IN_NEW_TX);
							}
						}
						catch (KSPException e) {
							MkkLogger.log(MkkLevel.WARN, null, e);
						}
					}
				}
				// İptal tuşuna basıldıysa
				else if (button.equals("CANCEL")) {
					for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
						if (inBag.get("OTABLE", i, "Choose").toString().equals("1")) {
							if (inBag.get("OTABLE", i, "Message") == null || inBag.get("OTABLE", i, "Message").toString().equals(""))
								ExceptionHandler.throwCSException("Mesaj numarası tanımlı değil");

							if (inBag.get("OTABLE", i, "Order") == null || inBag.get("OTABLE", i, "Order").toString().equals(""))
								ExceptionHandler.throwCSException("Emir numarası tanımlı değil");

							orderIndex++;
							spout.put("RCV_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "ReceiverSubAcc").toString());
							spout.put("SENDER_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "SenderSubAcc").toString());
							TransferUtil.call_SERVICE_KT(spout,
							        orderIndex,
							        inBag.get("OTABLE", i, "Message").toString(),
							        inBag.get("OTABLE", i, "Order").toString(),
							        inBag.get("OTABLE", i, "Description").toString(),
							        MksServiceEnum.KT_CANCEL_TRANSFER,
							        orderResult,
							        TransferConstants.CHECK_FLAG_IS_TRUE,
							        TransferConstants.KT_IN_NEW_TX);
						}
					}
				}
				else if (button.equals("UPDATE")) {
					for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
						if (inBag.get("OTABLE", i, "Choose").toString().equals("1")) {
							if (inBag.get("OTABLE", i, "Message") == null || inBag.get("OTABLE", i, "Message").toString().equals(""))
								ExceptionHandler.throwCSException("Mesaj numarası tanımlı değil");

							if (inBag.get("OTABLE", i, "Order") == null || inBag.get("OTABLE", i, "Order").toString().equals(""))
								ExceptionHandler.throwCSException("Emir numarası tanımlı değil");

							orderIndex++;
							spout.put("RCV_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "ReceiverSubAcc").toString());
							spout.put("SENDER_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "SenderSubAcc").toString());
							TransferUtil.call_SERVICE_KT(spout,
							        orderIndex,
							        inBag.get("OTABLE", i, "Message").toString(),
							        inBag.get("OTABLE", i, "Order").toString(),
							        inBag.get("OTABLE", i, "Description").toString(),
							        MksServiceEnum.KT_SEND_TRANSFER_TO_UPDATE,
							        orderResult,
							        TransferConstants.CHECK_FLAG_IS_TRUE,
							        TransferConstants.KT_IN_NEW_TX);

						}
					}
				}
			}
			else if (statue_type.equals("ILK")) {
				// Onay tuşuna basıldıysa
				if (button.equals("ACCEPT")) {
					for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
						try {
							if (inBag.get("OTABLE", i, "Choose").toString().equals("1")) {
								spout.put(TransferConstants.MESSAGE_PURPOSE, TransferConstants.PURPOSE_FIRST_ACCEPT);
								spout.put(TransferConstants.MESSAGE_FUNCTION_OID, msgFunctionOid);
								spout.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, processToEndAuthFlag);

								if (inBag.get("OTABLE", i, "Message") == null || inBag.get("OTABLE", i, "Message").toString().equals(""))
									ExceptionHandler.throwCSException("Mesaj numarası tanımlı değil");

								if (inBag.get("OTABLE", i, "Order") == null || inBag.get("OTABLE", i, "Order").toString().equals(""))
									ExceptionHandler.throwCSException("Emir numarası tanımlı değil");

								orderIndex++;
								spout.put("RCV_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "ReceiverSubAcc").toString());
								spout.put("SENDER_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "SenderSubAcc").toString());
								TransferUtil.call_SERVICE_KT(spout,
								        orderIndex,
								        inBag.get("OTABLE", i, "Message").toString(),
								        inBag.get("OTABLE", i, "Order").toString(),
								        inBag.get("OTABLE", i, "Description").toString(),
								        MksServiceEnum.KT_FIRST_ACCEPT_TRANSFER,
								        orderResult,
								        TransferConstants.CHECK_FLAG_IS_TRUE,
								        TransferConstants.KT_IN_NEW_TX);

							}
						}
						catch (KSPException e) {
							MkkLogger.log(MkkLevel.WARN, null, e);
						}
					}
				}
				else if (button.equals("RED")) {
					for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
						if (inBag.get("OTABLE", i, "Choose").toString().equals("1")) {
							if (inBag.get("OTABLE", i, "Message") == null || inBag.get("OTABLE", i, "Message").toString().equals(""))
								ExceptionHandler.throwCSException("Mesaj numarası tanımlı değil");

							if (inBag.get("OTABLE", i, "Order") == null || inBag.get("OTABLE", i, "Order").toString().equals(""))
								ExceptionHandler.throwCSException("Emir numarası tanımlı değil");

							spout.put(TransferConstants.MESSAGE_PURPOSE, TransferConstants.PURPOSE_FIRST_REFUSE);
							spout.put(TransferConstants.MESSAGE_FUNCTION_OID, msgFunctionOid);
							spout.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, processToEndAuthFlag);

							orderIndex++;
							spout.put("RCV_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "ReceiverSubAcc").toString());
							spout.put("SENDER_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "SenderSubAcc").toString());

							TransferUtil.call_SERVICE_KT(spout,
							        orderIndex,
							        inBag.get("OTABLE", i, "Message").toString(),
							        inBag.get("OTABLE", i, "Order").toString(),
							        inBag.get("OTABLE", i, "Description").toString(),
							        MksServiceEnum.KT_FIRST_REFUSE_TRANSFER,
							        orderResult,
							        TransferConstants.CHECK_FLAG_IS_TRUE,
							        TransferConstants.KT_IN_NEW_TX);
						}
					}
				}
			}
			else if (statue_type.equals("KABUL")) {
				// Onay tuşuna basıldıysa
				if (button.equals("ACCEPT")) {
					for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
						if (inBag.get("OTABLE", i, "Choose").toString().equals("1")) {
							if (inBag.get("OTABLE", i, "Message") == null || inBag.get("OTABLE", i, "Message").toString().equals(""))
								ExceptionHandler.throwCSException("Mesaj numarası tanımlı değil");

							if (inBag.get("OTABLE", i, "Order") == null || inBag.get("OTABLE", i, "Order").toString().equals(""))
								ExceptionHandler.throwCSException("Emir numarası tanımlı değil");

							orderIndex++;
							spout.put("RCV_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "ReceiverSubAcc").toString());
							spout.put("SENDER_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "SenderSubAcc").toString());
							TransferUtil.call_SERVICE_KT(spout,
							        orderIndex,
							        inBag.get("OTABLE", i, "Message").toString(),
							        inBag.get("OTABLE", i, "Order").toString(),
							        inBag.get("OTABLE", i, "Description").toString(),
							        MksServiceEnum.KT_ACCEPT_TRANSFER,
							        orderResult,
							        TransferConstants.CHECK_FLAG_IS_TRUE,
							        TransferConstants.KT_IN_NEW_TX);

						}
					}
				}
				else if (button.equals("UPDATE")) {
					for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
						if (inBag.get("OTABLE", i, "Choose").toString().equals("1")) {
							if (inBag.get("OTABLE", i, "Message") == null || inBag.get("OTABLE", i, "Message").toString().equals(""))
								ExceptionHandler.throwCSException("Mesaj numarası tanımlı değil");

							if (inBag.get("OTABLE", i, "Order") == null || inBag.get("OTABLE", i, "Order").toString().equals(""))
								ExceptionHandler.throwCSException("Emir numarası tanımlı değil");

							orderIndex++;
							spout.put("RCV_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "ReceiverSubAcc").toString());
							spout.put("SENDER_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "SenderSubAcc").toString());
							TransferUtil.call_SERVICE_KT(spout,
							        orderIndex,
							        inBag.get("OTABLE", i, "Message").toString(),
							        inBag.get("OTABLE", i, "Order").toString(),
							        inBag.get("OTABLE", i, "Description").toString(),
							        MksServiceEnum.KT_SEND_TRANSFER_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE,
							        orderResult,
							        TransferConstants.CHECK_FLAG_IS_TRUE,
							        TransferConstants.KT_IN_NEW_TX);

						}
					}
				}
			}
			else if (statue_type.equals("RED")) {
				// Onay tuşuna basıldıysa
				if (button.equals("RED")) {
					for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
						if (inBag.get("OTABLE", i, "Choose").toString().equals("1")) {
							if (inBag.get("OTABLE", i, "Message") == null || inBag.get("OTABLE", i, "Message").toString().equals(""))
								ExceptionHandler.throwCSException("Mesaj numarası tanımlı değil");

							if (inBag.get("OTABLE", i, "Order") == null || inBag.get("OTABLE", i, "Order").toString().equals(""))
								ExceptionHandler.throwCSException("Emir numarası tanımlı değil");

							orderIndex++;
							spout.put("RCV_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "ReceiverSubAcc").toString());
							spout.put("SENDER_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "SenderSubAcc").toString());
							TransferUtil.call_SERVICE_KT(spout,
							        orderIndex,
							        inBag.get("OTABLE", i, "Message").toString(),
							        inBag.get("OTABLE", i, "Order").toString(),
							        inBag.get("OTABLE", i, "Description").toString(),
							        MksServiceEnum.KT_REFUSE_TRANSFER,
							        orderResult,
							        TransferConstants.CHECK_FLAG_IS_TRUE,
							        TransferConstants.KT_IN_NEW_TX);

						}
					}
				}
				else if (button.equals("UPDATE")) {
					for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
						if (inBag.get("OTABLE", i, "Choose").toString().equals("1")) {
							if (inBag.get("OTABLE", i, "Message") == null || inBag.get("OTABLE", i, "Message").toString().equals(""))
								ExceptionHandler.throwCSException("Mesaj numarası tanımlı değil");

							if (inBag.get("OTABLE", i, "Order") == null || inBag.get("OTABLE", i, "Order").toString().equals(""))
								ExceptionHandler.throwCSException("Emir numarası tanımlı değil");

							orderIndex++;
							spout.put("RCV_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "ReceiverSubAcc").toString());
							spout.put("SENDER_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "SenderSubAcc").toString());
							TransferUtil.call_SERVICE_KT(spout,
							        orderIndex,
							        inBag.get("OTABLE", i, "Message").toString(),
							        inBag.get("OTABLE", i, "Order").toString(),
							        inBag.get("OTABLE", i, "Description").toString(),
							        MksServiceEnum.KT_SEND_TRANSFER_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE,
							        orderResult,
							        TransferConstants.CHECK_FLAG_IS_TRUE,
							        TransferConstants.KT_IN_NEW_TX);
						}
					}
				}
			}
			StringBuilder sb = new StringBuilder();
			sb.append(" Mesajınız ").append(spout.getAsString("MESSAGE_ID")).append(" mesaj numarası ile sistemimize kaydedilmiştir.").append("\n");
			for (int j = 1; j < orderResult.getSize("LIST"); j++) {
				sb.append(j).append(". emrin sonucu:   ").append(orderResult.getAsString("LIST", j, "MESSAGE_ID")).append("   ")
				        .append(orderResult.getAsString("LIST", j, "ORDER_NO")).append("   ").append(orderResult.getAsString("LIST", j, "ERROR_CODE"))
				        .append("   ").append(orderResult.getAsString("LIST", j, "ERROR_DETAILS")).append("\n");
			}
			outBag.put("CORE_MESSAGE", sb.toString());
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/*
	 * MKK_KT18_CHECK_INVESTOR_REG_NO transfer listesindeki kayıtları işlmden önce tarar ve sicil eşleşmesi kontrolünün yapılıp yapılayacağını belirler. en az bir tane kayıt bulması halinde
	 * UNMATCHED_REG_NO_FLAG i 1 yapar bu değer ekraandan "0" olarak gelir. confirm procesesine gönderilir.
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT18_CHECK_INVESTOR_REG_NO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT18_CHECK_INVESTOR_REG_NO)
 public static CSBag checkInvestorRegNo(CSBag inBag) throws CSException {

		for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
			try {
				if (inBag.get("OTABLE", i, "Choose").toString().equals("1")) {
					if (inBag.get("OTABLE", i, "Message") == null || inBag.get("OTABLE", i, "Message").toString().equals(""))
						ExceptionHandler.throwCSException("Mesaj numarası tanımlı değil");

					if (inBag.get("OTABLE", i, "Order") == null || inBag.get("OTABLE", i, "Order").toString().equals(""))
						ExceptionHandler.throwCSException("Emir numarası tanımlı değil");

					String relatedOrderRowNo = inBag.get("OTABLE", i, "Order").toString();
					String relatedMessageId = inBag.get("OTABLE", i, "Message").toString();
					SecTransEntry cancelledOrder = TransferUtil.getTransferInformation(relatedMessageId, relatedOrderRowNo);

					SP senderMemberSP = new SP();
					senderMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					senderMemberSP.put("OID", cancelledOrder.getSdrMbrIdOid());

					senderMemberSP = ServiceExecuter.execute(senderMemberSP);

					if (senderMemberSP.existsKey("MBR_STATUS_CODE")) {
						if (!senderMemberSP.getAsString("MBR_STATUS_CODE").equals(KSPConstants.MEMBER_STATUS_ACTIVE)) { // üyenin
						                                                                                                // durumu
						                                                                                                // Aktif
						                                                                                                // haricinde
						                                                                                                // ise

							SP invSP = new SP();
							invSP.put("SDR_MBR_ID_OID", cancelledOrder.getSdrMbrIdOid());
							invSP.put("SDR_INV_ACC_NO_OID", cancelledOrder.getSdrInvAccNoOid());
							invSP.put("RCV_MBR_ID_OID", cancelledOrder.getRcvMbrIdOid());
							invSP.put("RCV_INV_ACC_NO_OID", cancelledOrder.getRcvInvAccNoOid());
							invSP.setServiceName(MksServiceEnum.CONTROL_ACCOUNT_REGISTRY_NO);
							invSP = ServiceExecuter.execute(invSP);

							if (invSP.getAsString("IS_REG_NO_MATCHED").equals("false")) // gönderen
							                                                            // ve
							                                                            // alan
							                                                            // hesabın
							                                                            // sicilleri
							                                                            // arasında
							                                                            // eşleşme
							                                                            // yada
							                                                            // ortaklık
							                                                            // yoksa
							{
								inBag.put("UNMATCHED_REG_NO_FLAG", "false");
								return inBag;
							}
						}
					}
					else
						throw new KSPException("Uye statusu bulunamadı.");
				}
			}
			catch (Exception e) {
				handleException(e);
			}
		}

		return inBag;
	}

	private static List<Object[]> _getTransferList(CSBag inBag) throws CSException {
		String sqlStr = "";

		Session session = null;

		try {
			String order_type = inBag.get("ORDER_TYPE").toString();
			if (inBag.get("ORDER_TYPE") == null) {
				ExceptionHandler.throwCSException(
				        "Ekrandan gelen bilgide Emir Tipi bilgisine ratlanılamadı.Emir tipi butonunun seçili olduğundan emin olunuz.");
			}
			String statue_type = inBag.get(TransferConstants.KT_STATUE_TYPE).toString();
			if (inBag.get(TransferConstants.KT_STATUE_TYPE) == null) {
				ExceptionHandler.throwCSException(
				        "Ekrandan gelen bilgide Statü bilgisine rastlanılamadı. Statü tipi butonunun seçili olduğundan emin olunuz.");
			}

			sqlStr = " select sc.objid, msg.messageId, msg.senderReference, sc.msgSeqNo , sc.valorDate, sdraim.mbrAccNo, sa.subAccCode, " +
			        "sdraim.memberByMbrIdOid.mbrId, rcvMbr.mbrId, sc.latestDate, sc.guaranteed, sc.sdrInvText, ";

			sqlStr += " rcvaim.mbrAccNo, ra.subAccCode, ";

			sqlStr += "im.isin.isin, im.mic.mic , " +
			        "sc.transAmount , sc.secTransOpType , sc.sdrRef, sc.transferComment, sc.parcaliTrans, sc.relatedSecTransEntry, msg.objid, " +
			        "sad.addDefCode , sc.rcvFname , sc.rcvLname , sc.rcvTitle, sc.rcvRegNo " +
			        "from SecTransEntry as sc ";
			if (order_type.equals("NORMAL") && statue_type.equals("ILK"))
				sqlStr += ",Instruction as ins ";

			sqlStr += ",IsinsMic im, " +
			        "Message msg, " +
			        "AccsInMbr sdraim, " +
			        "SubAccount sa, " +
			        "Member rcvMbr," +
			        "SecAdditionalDef sad  ";

			sqlStr += " ,AccsInMbr rcvaim, " +
			        "SubAccount ra ";

			sqlStr += "where sc.isinMicOid=im.objid ";

			if (order_type.equals("NORMAL")) {
				sqlStr += "and sc.canceledSecTransOid is null ";
				if (statue_type.equals("ILK"))
					sqlStr += "and ins.msgIdOid=sc.msgIdOid and ins.msgSeqNo=sc.msgSeqNo ";
			}

			sqlStr += "and sc.msgIdOid = msg.objid ";
			/*
			 * "and sc.msgIdOid = msg.objid "+ "and sdraim.memberByMbrIdOid.objid = sc.sdrMbrIdOid " ;
			 */

			sqlStr += "and rcvMbr.objid = sc.rcvMbrIdOid " +
			// "and rcvaim.memberByMbrIdOid.objid = sc.rcvMbrIdOid "
			// +
			        "and rcvaim.memberByMbrIdOid.objid = rcvMbr.objid " +
			        "and rcvaim.account.objid = sc.rcvInvAccNoOid " +
			        "and sc.rcvInvSubaccNoOid = ra.objid ";

			sqlStr += "and sc.addDefCodeOid = sad.objid " +
			        "and sdraim.account.objid = sc.sdrInvAccNoOid " +
			        "and sc.sdrInvSubaccNoOid = sa.objid " +
			        "and sc.orderType=:orderType ";

			if (!inBag.get("RECEIVER_MEMBER").toString().equals(""))
				sqlStr += "and rcvMbr.mbrId=:rcvMbrId ";
			if (!inBag.get("SENDER_MEMBER").toString().equals(""))
				sqlStr += "and sdraim.memberByMbrIdOid.mbrId=:sdrMbrId ";
			if (!inBag.get("SENDER_ACCNO").toString().equals(""))
				sqlStr += "and sdraim.mbrAccNo=:sdrAccNo ";
			if (!inBag.get("RECEIVER_ACCNO").toString().equals(""))
				sqlStr += "and sc.rcvInvAccNoOid=:rcvAccNoOid ";
			if (!inBag.get("MESSAGE_ID").toString().equals(""))
				sqlStr += "and msg.messageId=:msgId ";
			if (!inBag.get("ISIN").toString().equals(""))
				sqlStr += "and im.isin.isin=:isin ";

			if (order_type.equals("NORMAL")) {
				if (statue_type.equals("ILK")) {
					sqlStr += "and ((sc.valorDate=trunc(:today)) or (sc.guaranteed = 'Y' and ins.remainder=0 and sc.valorDate >=trunc(:today))) " +
					        "and (( sc.opStat=:transfer_statu " +
					        "and ((ins.remainder=0 and sc.parcaliTrans = 'N') or (sc.parcaliTrans = 'Y' and (ins.amount-ins.remainder>=0))) and ins.instCodeOid=:instCodeOid )"
					        +
					        "or sc.opStat=:transfer_statu1 ) ";
				}
				else if (statue_type.equals("ONAY")) {
					sqlStr += "and (sc.valorDate>=trunc(:today)) and sc.opStat=:transfer_statu ";
				}
				else if (statue_type.equals("KURUM_ICI_ONAY")) {
					sqlStr += "and (sc.valorDate>=trunc(:today)) and sc.opStat=:transfer_statu " +
					        "and sc.rcvMbrIdOid=sc.sdrMbrIdOid ";
				}
				else if (statue_type.equals("KURUM_DISI_ONAY")) {
					sqlStr += "and sc.rcvMbrIdOid <> sc.sdrMbrIdOid " +
					        "and (sc.valorDate>=trunc(:today)) and sc.opStat=:transfer_statu ";
				}
				else if (statue_type.equals("KABUL") || statue_type.equals("RED")) {
					sqlStr += "and sc.valorDate=trunc(:today) and sc.opStat=:transfer_statu ";
				}
				else if (statue_type.equals("ISSUER_CONFIRM")) {
					sqlStr += "and sc.opStat=:transfer_statu ";
				}
				else {
					ExceptionHandler.throwCSException(
					        "Ekrandan gelen bilgide Emir Tipi NORMAL EMİR seçili olduğu halde Statü Tipi olarak tanımlı bilgilerden (Onay Bekleyenler, İlk Kabul / İlk Red Bekleyenler, Kabul Onay Bekleyenler, Kabul Red Bekleyenler) farklı bir statü tipi seçili.");
				}
			}

			else if (order_type.equals("IPTAL")) {
				sqlStr += "and sc.valorDate=trunc(:today) ";
				if (statue_type.equals("ILK")) {
					sqlStr += "and ( sc.opStat=:transfer_statu or sc.opStat=:transfer_statu1 ) " +
					        "and sc.partialCompleted=:partialCompleted ";
				}
				else if (statue_type.equals("ONAY") || statue_type.equals("KABUL") || statue_type.equals("RED"))
					sqlStr += "and sc.opStat=:transfer_statu ";
				else {
					ExceptionHandler.throwCSException(
					        "Ekrandan gelen bilgide Emir Tipi İPTAL EMİR seçili olduğu halde Statü Tipi olarak tanımlı bilgilerden (Onay Bekleyenler, İlk Kabul / İlk Red Bekleyenler, Kabul Onay Bekleyenler, Kabul Red Bekleyenler) farklı bir statü tipi seçili.");
				}
			}

			sqlStr += "order by msg.messageId,sc.msgSeqNo ";

			session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(sqlStr);

			if (!inBag.get("SENDER_MEMBER").toString().equals(""))
				query.setParameter("sdrMbrId", inBag.get("SENDER_MEMBER").toString());

			if (!inBag.get("RECEIVER_MEMBER").toString().equals(""))
				query.setParameter("rcvMbrId", inBag.get("RECEIVER_MEMBER").toString());

			if (!inBag.get("SENDER_ACCNO").toString().equals(""))
				query.setParameter("sdrAccNo", inBag.get("SENDER_ACCNO").toString());

			if (!inBag.get("RECEIVER_ACCNO").toString().equals(""))
				query.setParameter("rcvAccNoOid",
				        TransferUtil.call_ACCOUNT_GET_MBRID_ACCNO(inBag.get("RECEIVER_MEMBER").toString(), inBag.get("RECEIVER_ACCNO").toString()));

			if (!inBag.get("MESSAGE_ID").toString().equals(""))
				query.setParameter("msgId", inBag.get("MESSAGE_ID").toString());

			if (!inBag.get("ISIN").toString().equals(""))
				query.setParameter("isin", inBag.get("ISIN").toString());

			if (!statue_type.equals("ISSUER_CONFIRM")) {
				query.setParameter("today", new java.util.Date());
			}

			if (order_type.equals("NORMAL")) {
				query.setParameter("orderType", KSPConstants.ORDER_TYPE_NEW_ENTER);

				if (statue_type.equals("ONAY") || statue_type.equals("KURUM_ICI_ONAY") || statue_type.equals("KURUM_DISI_ONAY")) {
					query.setParameter("transfer_statu", KSPConstants.ORDER_STATUE_ENTER);
				}
				else if (statue_type.equals("ILK")) {
					query.setParameter("transfer_statu", KSPConstants.ORDER_STATUE_CONFIRM);
					query.setParameter("transfer_statu1", KSPConstants.ORDER_STATUE_SEND_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE);
					query.setParameter("instCodeOid",
					        TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)
					                .getAsString("MKK_INST_CODE_OID"));

				}
				else if (statue_type.equals("KABUL")) {
					query.setParameter("transfer_statu", KSPConstants.ORDER_STATUE_FIRST_ACCEPT);
				}
				else if (statue_type.equals("RED")) {
					query.setParameter("transfer_statu", KSPConstants.ORDER_STATUE_FIRST_REFUSE);
				}
				else if (statue_type.equals("ISSUER_CONFIRM")) {
					query.setParameter("transfer_statu", KSPConstants.ORDER_STATUE_ISSUER_CONFIRM);
				}
			}
			else if (order_type.equals("IPTAL")) {
				query.setParameter("orderType", KSPConstants.ORDER_TYPE_CANCEL);
				if (statue_type.equals("ONAY")) {
					query.setParameter("transfer_statu", KSPConstants.ORDER_STATUE_ENTER);
				}
				else if (statue_type.equals("ILK")) {
					query.setParameter("transfer_statu", KSPConstants.ORDER_STATUE_CONFIRM);
					query.setParameter("transfer_statu1", KSPConstants.ORDER_STATUE_SEND_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE);
					query.setParameter("partialCompleted", KSPConstants.ORDER_IS_PARTIAL_COMPLETED);
				}
				else if (statue_type.equals("KABUL")) {
					query.setParameter("transfer_statu", KSPConstants.ORDER_STATUE_FIRST_ACCEPT);
				}
				else if (statue_type.equals("RED")) {
					query.setParameter("transfer_statu", KSPConstants.ORDER_STATUE_FIRST_REFUSE);
				}
			}

			return query.list();
		}
		catch (Exception e) {
			handleException(e);
		}
		return null;
	}

	/**
	 * Tamamlanmış transferlerin listesini ekrana gönderir. MKK_KT18_GET_TRANS_LIST
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT18_GET_TRANS_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT18_GET_TRANS_LIST)
 public static CSBag getTransferList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			int index = 0;
			String investorSearchKey;
			String memberID;
			String accNo;
			String mbrId = inBag.get("SENDER_MBR_ID").toString();
			String order_type = inBag.get("ORDER_TYPE").toString();
			String statue_type = inBag.get(TransferConstants.KT_STATUE_TYPE).toString();

			List<Object[]> list = _getTransferList(inBag);

			HashMap<String, SP> investorMap = new HashMap<>();

			for (int i = 0; i < list.size(); i++) {

				Object[] secTrans = (Object[]) list.get(i);
				BigDecimal executedAmount = new BigDecimal(0);
				SP relatedInstructionSP = null;

				try {
					if (order_type.equals("IPTAL")) {
						SecTransEntry relatedSecTrans = TransferUtil.getTransferInformation(secTrans[RELATED_SEC_TRANS_ENTRY].toString());
						relatedInstructionSP = TransferUtil.call_MKK_INST_FIND_INSTRUCTION_BY_MSGOID_AND_SEQ_NO(relatedSecTrans.getMsgIdOid(),
						        relatedSecTrans.getMsgSeqNo().toString());
					}
					else
						relatedInstructionSP = TransferUtil.call_MKK_INST_FIND_INSTRUCTION_BY_MSGOID_AND_SEQ_NO(secTrans[MESSAGE_ID_OID].toString(),
						        secTrans[MSG_SEQ_NO].toString());
				}
				catch (KSPException e) {
					if (e.getCode().equals(ErrorConstants.TM258_errorCode))
						executedAmount = new BigDecimal(0);
				}

				if (null != relatedInstructionSP)
					for (int j = 0; j < relatedInstructionSP.getSize("INST_TABLE"); j++) {
						if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID").equals(TransferUtil
						        .call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI).getAsString("MKK_INST_CODE_OID"))) {
							BigDecimal remainderAmount = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER"));
							BigDecimal totalAmount = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_AMOUNT"));

							executedAmount = executedAmount.add(totalAmount.subtract(remainderAmount));
						}
					}

				outBag.put("OTABLE", index, "OBJ_ID", secTrans[OBJID].toString());
				outBag.put("OTABLE", index, "Message", secTrans[MESSAGE_ID].toString());
				outBag.put("OTABLE", index, "MessageRef", secTrans[SENDER_REFERENCE].toString());
				outBag.put("OTABLE", index, "Order", secTrans[MSG_SEQ_NO].toString());
				outBag.put("OTABLE", index, "ValorDate", secTrans[VALOR_DATE].toString());
				outBag.put("OTABLE", index, "SenderAccount", secTrans[SDR_MBR_ACC_NO].toString());
				outBag.put("OTABLE", index, "SenderSubAcc", secTrans[SDR_SUB_ACC_CODE].toString());
				outBag.put("OTABLE", index, "SenderMember", secTrans[SDR_MBR_ID].toString());
				outBag.put("OTABLE", index, "ReceiverIntInst", secTrans[RCV_MBR_ID].toString());
				outBag.put("OTABLE", index, "latestDate", secTrans[LATEST_DATE].toString());
				outBag.put("OTABLE", index, "Guaranteed_Transfer", secTrans[GUARANTEED].toString());
				if (secTrans[SDR_INV_TEXT] != null) {
					outBag.put("OTABLE", index, "SenderDesc", secTrans[SDR_INV_TEXT].toString());
				}
				else
					outBag.put("OTABLE", index, "SenderDesc", "");

				outBag.put("OTABLE", index, "ReceiverAcc", secTrans[RCV_MBR_ACC_NO].toString());
				outBag.put("OTABLE", index, "ReceiverSubAcc", secTrans[RCV_SUB_ACC_CODE].toString());
				outBag.put("OTABLE", index, "ISIN", secTrans[ISIN].toString());
				outBag.put("OTABLE", index, "MIC", secTrans[MIC].toString());
				outBag.put("OTABLE", index, "SecAddDef", secTrans[SEC_ADD_DEF_CODE].toString());
				outBag.put("OTABLE", index, "NumberTransfered", secTrans[TRANS_AMOUNT].toString());
				outBag.put("OTABLE", index, "EXECUTED_AMOUNT", executedAmount.toString());
				outBag.put("OTABLE", index, "TransferType", TransferUtil.getTransferTypeDescription(secTrans[SEC_TRANS_OP_TYPE].toString()));
				outBag.put("OTABLE", index, "IntInstRef", secTrans[SDR_REF] == null ? "" : secTrans[SDR_REF].toString());
				if (secTrans[TRANSFER_COMMENT] != null)
					outBag.put("OTABLE", index, "Description", secTrans[TRANSFER_COMMENT].toString());
				else
					outBag.put("OTABLE", index, "Description", "");

				outBag.put("OTABLE", index, "Piece_Transfer", secTrans[PARCALI_TRANS].toString());

				// GELİR VERGİSİ
				MsgOrderTaxInfos msgOrderTaxInfos = TransferUtil.getMsgOrderTaxInfos(secTrans[MESSAGE_ID].toString(),
				        Integer.parseInt(secTrans[MSG_SEQ_NO].toString()));
				outBag.put("OTABLE", index, TransferConstants.KT_PURCHASING_DATE, msgOrderTaxInfos.getPurchasingDate());
				if (msgOrderTaxInfos.getPurchasingCost() == null)
					outBag.put("OTABLE", index, TransferConstants.KT_PURCHASING_COST, "");
				else
					outBag.put("OTABLE", index, TransferConstants.KT_PURCHASING_COST, msgOrderTaxInfos.getPurchasingCost().toString());
				outBag.put("OTABLE", index, TransferConstants.KT_SENDER_INV_TAX_NO, msgOrderTaxInfos.getSenderInvsTaxNo());
				if (msgOrderTaxInfos.getTaxRate() == null)
					outBag.put("OTABLE", index, TransferConstants.KT_TAX_RATE, "");
				else
					outBag.put("OTABLE", index, TransferConstants.KT_TAX_RATE, msgOrderTaxInfos.getTaxRate().toString());

				// Emirdeki alıcı yatırımcı bilgileri ve kontrol bilgileri outBag'e konur
				if (secTrans[RCV_FIRST_NAME] != null && secTrans[RCV_LAST_NAME] != null) {
					outBag.put("OTABLE", index, "Entered_Inv_Name",
					        secTrans[RCV_FIRST_NAME].toString() + " " + secTrans[RCV_LAST_NAME].toString());
				}
				else if (secTrans[RCV_FIRST_NAME] != null && secTrans[RCV_LAST_NAME] == null) {
					outBag.put("OTABLE", index, "Entered_Inv_Name", secTrans[RCV_FIRST_NAME].toString());
				}
				else if (secTrans[RCV_FIRST_NAME] == null && secTrans[RCV_LAST_NAME] != null) {
					outBag.put("OTABLE", index, "Entered_Inv_Name", secTrans[RCV_LAST_NAME].toString());
				}
				else if (secTrans[RCV_TITLE] != null) {
					outBag.put("OTABLE", index, "Entered_Inv_Name", secTrans[RCV_TITLE].toString());
				}
				else {
					outBag.put("OTABLE", index, "Entered_Inv_Name", " ");
				}

				if (secTrans[RCV_REG_NO] != null && !secTrans[RCV_REG_NO].toString().equals("-1"))
					outBag.put("OTABLE", index, "Entered_Inv_Regno", secTrans[RCV_REG_NO].toString());

				memberID = secTrans[RCV_MBR_ID].toString();
				accNo = secTrans[RCV_MBR_ACC_NO].toString();
				investorSearchKey = getInvestorMapKey(memberID, accNo);

				SP rcvInvestorOut;
				if (investorMap.containsKey(investorSearchKey))
					rcvInvestorOut = investorMap.get(investorSearchKey);
				else {
					rcvInvestorOut = getInvestorInfo(memberID, accNo);
					investorMap.put(investorSearchKey, rcvInvestorOut);
				}

				if (rcvInvestorOut.existsKey("LIST", 0, "FIRST_NAME") || rcvInvestorOut.existsKey("LIST", 0, "TITLE")) {
					if (!rcvInvestorOut.getAsString("LIST", 0, "FIRST_NAME").equals("")
					        && !rcvInvestorOut.getAsString("LIST", 0, "LAST_NAME").equals("")) {
						outBag.put("OTABLE", index, "Inv_Name",
						        rcvInvestorOut.getAsString("LIST", 0, "FIRST_NAME") + " " + rcvInvestorOut.getAsString("LIST", 0, "LAST_NAME"));
					}
					else if (!rcvInvestorOut.getAsString("LIST", 0, "FIRST_NAME").equals("")
					        && rcvInvestorOut.getAsString("LIST", 0, "LAST_NAME").equals("")) {
						outBag.put("OTABLE", index, "Inv_Name", rcvInvestorOut.getAsString("LIST", 0, "FIRST_NAME"));
					}
					else if (rcvInvestorOut.getAsString("LIST", 0, "FIRST_NAME").equals("")
					        && !rcvInvestorOut.getAsString("LIST", 0, "LAST_NAME").equals("")) {
						outBag.put("OTABLE", index, "Inv_Name", rcvInvestorOut.getAsString("LIST", 0, "LAST_NAME"));
					}
					else if (!rcvInvestorOut.getAsString("LIST", 0, "TITLE").equals("")) {
						outBag.put("OTABLE", index, "Inv_Name", rcvInvestorOut.getAsString("LIST", 0, "TITLE"));
					}
					else {
						outBag.put("OTABLE", index, "Inv_Name", "");
					}
				}
				else {
					outBag.put("OTABLE", index, "Inv_Name", "");
				}
				if (order_type.equals("NORMAL") || order_type.equals("IPTAL"))
					if (statue_type.equals("ONAY") || statue_type.equals("KURUM_DISI_ONAY") || statue_type.equals("KURUM_ICI_ONAY"))
						if (mbrId.equals(secTrans[SDR_MBR_ID].toString())
						        && !secTrans[SDR_MBR_ID].toString().equals(secTrans[RCV_MBR_ID].toString()))
							outBag.put("OTABLE", index, "Inv_Name", "");

				index++;
			}

			// Pagination parameters
			setPaginationParams(outBag, "KT18_PAGE_SIZE", "KT18_MAX_ROW_COUNT", "KT18_SELECT_ALL_ALLOWED");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static SP getInvestorInfo(String memberID, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
		spIn.put("MEMBER_ID", memberID);
		spIn.put("ACC_NO", accNo);

		return ServiceExecuter.execute(spIn);
	}

	private static String getInvestorMapKey(String memberID, String accNo) {
		return memberID + "~" + accNo;
	}

	public static String find_PURPOSE_FOR_KT18(String statue_type, String button) {
		String purpose = "";
		// Gelen bilgiden yapılacak işlemin ne olduğu anlaşılacak...
		if (statue_type.equals("ONAY")) {
			if (button.equals("ACCEPT")) {
				purpose = TransferConstants.PURPOSE_CONFIRM_TRANS;
			}
			else if (button.equals("CANCEL")) {
				purpose = TransferConstants.PURPOSE_CANCEL;
			}
			else if (button.equals("UPDATE")) {
				purpose = TransferConstants.PURPOSE_SEND_TO_UPDATE;
			}
		}
		else if (statue_type.equals("KURUM_ICI_ONAY")) {
			if (button.equals("ACCEPT")) {
				purpose = TransferConstants.PURPOSE_CONFIRM_BETWEEN_MEMBERS_TRANS;
			}
			else if (button.equals("CANCEL")) {
				purpose = TransferConstants.PURPOSE_CANCEL;
			}
			else if (button.equals("UPDATE")) {
				purpose = TransferConstants.PURPOSE_SEND_TO_UPDATE;
			}
		}
		else if (statue_type.equals("KURUM_DISI_ONAY")) {
			if (button.equals("ACCEPT")) {
				purpose = TransferConstants.PURPOSE_CONFIRM_OUTSIDE_MEMBERS_TRANS;
			}
			else if (button.equals("CANCEL")) {
				purpose = TransferConstants.PURPOSE_CANCEL;
			}
			else if (button.equals("UPDATE")) {
				purpose = TransferConstants.PURPOSE_SEND_TO_UPDATE;
			}
		}
		else if (statue_type.equals("ILK")) {
			if (button.equals("ACCEPT")) {
				purpose = TransferConstants.PURPOSE_FIRST_ACCEPT;
			}
			else if (button.equals("RED")) {
				purpose = TransferConstants.PURPOSE_FIRST_REFUSE;
			}
		}
		else if (statue_type.equals("KABUL")) {
			// Onay tuşuna basıldıysa
			if (button.equals("ACCEPT")) {
				purpose = TransferConstants.PURPOSE_ACCEPT;
			}
			else if (button.equals("UPDATE")) {
				purpose = TransferConstants.PURPOSE_SEND_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE;
			}
		}
		else if (statue_type.equals("RED")) {
			// Onay tuşuna basıldıysa
			if (button.equals("RED")) {
				purpose = TransferConstants.PURPOSE_REFUSE;
			}
			else if (button.equals("UPDATE")) {
				purpose = TransferConstants.PURPOSE_SEND_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE;
			}
		}
		return purpose;
	}

}