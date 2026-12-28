/*
 * Created on 25.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.transfer.presentation.aurora;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.common.paging.Page;
import tr.com.mkk.ksp.common.paging.PageFactory;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 *
 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class KT11AU extends AuroraScreenUI {
	public static void validate(CSBag inBag) throws CSException {
		try {
			if (inBag.get(TransferConstants.KT_BUTTON) == null) {
				ExceptionHandler.throwCSException("Hangi tuşa basıldığı anlaşılamadı.");
			}
			String buttonType = inBag.get(TransferConstants.KT_BUTTON).toString();
			if (buttonType.equals("ACCEPT") || buttonType.equals("CANCEL") || buttonType.equals("UPDATE")) {
				ExceptionHandler.throwCSException("Onay statüsünde iken Onay ,İptal veya Güncelleme tuşlarından farklı bir tuş bilgisi alındı.");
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
				ExceptionHandler.throwCSException("En az bir emri ekranın sol tarafından işaretleyiniz...");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
	}

	/**
	 * Ekran tarafından KAYDET tuşunu karşılayan service KUG transferinde hesap girişlerinin yapılıp kaydedilmesi için kullanılıyor..
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT11_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		try {
			// Gerekli bilgilerin olup olmadığını kontrol edecek...
			validate(inBag);

			// Mesaj kayıt işlemi..
			SP spout = createMessage(inBag, KSPConstants.KIYMET_TRANSFER, TransferConstants.PURPOSE_TRANS_CANCEL_REQUEST);
			// mesajın işlenmesi
			SP spin = new SP();
			// buton
			String processToEndAuthFlag = TransferConstants.PROCESS_TO_END_FLAG_IS_TRUE;
			// Emir numaraları almak için
			int orderIndex = 0;
			boolean selected = false;
			for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
				try {
					if (inBag.get("OTABLE", i, "Choose").toString().equals("1")
					        && (new BigDecimal(inBag.get("OTABLE", i, "CancelAmount").toString()).compareTo(new BigDecimal(0)) > 0)) {
						selected = true;
						/*
						 * try {
						 */
						spin.putAll(spout);
						spin.put(TransferConstants.KT_RELATED_MESSAGE_ID, inBag.get("OTABLE", i, "Message").toString());
						spin.put("ORDER_NO", inBag.get("OTABLE", i, "Order").toString());
						spin.put("ORDER_INDEX", orderIndex);
						spin.put("DESCRIPTION", inBag.get("OTABLE", i, "Description").toString());
						spin.put("PARTIAL_CANCEL", inBag.get("OTABLE", i, "PARTIAL_CANCEL").toString());
						spin.put("SENDER_ACCOUNT", inBag.get("OTABLE", i, "SenderAccount").toString());

						spin.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, processToEndAuthFlag);
						orderIndex++;

						spin.put("RCV_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "ReceiverSubAcc").toString());
						spin.put("SENDER_INVESTOR_SUB_ACC_NO", inBag.get("OTABLE", i, "SenderSubAcc").toString());
						TransferUtil.call_SERVICE_KT(spin,
						        orderIndex,
						        inBag.get("OTABLE", i, "Message").toString(),
						        inBag.get("OTABLE", i, "Order").toString(),
						        inBag.get("OTABLE", i, "Description").toString(),
						        MksServiceEnum.KT_TRANSFER_CANCEL_REQUEST,
						        orderResult,
						        TransferConstants.CHECK_FLAG_IS_TRUE,
						        TransferConstants.KT_IN_NEW_TX);
					}
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}

			}
			if (!selected) {
				ExceptionHandler.throwCSException("En az bir mesajı ekranın sol tarafından işaretleyiniz...");
			}
			StringBuilder sb = new StringBuilder();
			sb.append(" Mesajınız ").append(spout.getAsString("MESSAGE_ID")).append(" mesaj numarası ile sistemimize kaydedilmiştir.").append("\n");
			for (int j = 1; j < orderResult.getSize("LIST"); j++) {
				sb.append(j).append(". emrin sonucu:  ").append(orderResult.getAsString("LIST", j, "MESSAGE_ID")).append("   ")
				        .append(orderResult.getAsString("LIST", j, "ORDER_NO")).append("   ").append(orderResult.getAsString("LIST", j, "ERROR_CODE"))
				        .append("  ").append(orderResult.getAsString("LIST", j, "ERROR_DETAILS")).append("\n");
			}
			outBag.put("CORE_MESSAGE", sb.toString());
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	private static List<?> getTransList(CSBag inBag) throws Exception {
		int pageNumber = inBag.get("PAGE_NUMBER").toInteger();
		int pageCount = inBag.get("PAGE_COUNT").toInteger();
		String pageType = inBag.get("PAGE_TYPE").toString();
		String date = " ";

		try {
			StringBuilder buf = new StringBuilder();

			String sqlHint = CacheUtil.getGeneralParamByKeyCode("KT11_SQL_HINT", "").getKeyValue();

			if (inBag.get("VALOR_DATE") == null || inBag.get("VALOR_DATE").toString().equals("")) {
				date = new MKKDateTime(true).toDateString();
			}
			else {
				date = inBag.get("VALOR_DATE").toString();

				MKKDateTime valorDate = new MKKDateTime(date);
				MKKDateTime today = new MKKDateTime(true);

				if (!MKKDateTimeUtil.isAfterDate(valorDate, today)) {
					if (MKKDateTimeUtil.getTotalDaysBetweenTwoDate(today, valorDate) > 7) {
						ExceptionHandler.throwCSException("Valör Tarihi 1 hafta önce gerçekleşen işlemler sorgulanamaz.");
					}
				}
			}

			ErrorCode ec = new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode);

			List<String> paramList = new ArrayList<String>();

			buf.append("select ");
			buf.append(sqlHint);
			buf.append(" sec.OBJID as col_0, msg.MESSAGE_ID as col_1, msg.SENDER_REF as col_2, sec.MSG_SEQ_NO as col_3, ");
			buf.append("sec.TRANS_AMOUNT as col_4, sec.VALOR_DATE as col_5, accsinmbr5_.MBR_ACC_NO as col_6, subaccount6_.SUB_ACC_CODE as col_7, ");
			buf.append("rcvmbr.MBR_ID as col_8, accsinmbr11_.mbr_acc_no as col_9, subaccount10_.SUB_ACC_CODE as col_10, isin.ISIN as col_11, ");
			buf.append("mic.MIC as col_12, secadd.ADD_DEF_CODE as col_13, instruction.REMAINDER as col_14, sec.SEC_TRANS_OP_TYPE as col_15, ");
			buf.append("sec.SDR_REF as col_16, sec.SDR_INV_TEXT as col_17, instcode.INST_CODE as col_18, sec.LATEST_DATE as col_19, ");
			buf.append("sec.PARCALI_TRANS as col_20, sec.GUARANTEED as col_21, sec.OP_STAT as col_22, sec.MSG_ID_OID as col_23 ");
			buf.append(" from SEC_TRANS_ENTRIES sec, INSTRUCTIONS instruction, INST_CODES instcode, ISINS_MICS isinmic, ISINS isin, MICS mic, ");
			buf.append("MESSAGES msg, ACCS_IN_MBRS accsinmbr5_, SUB_ACCOUNTS subaccount6_, MEMBERS rcvmbr, SEC_ADDITIONAL_DEFS secadd, ");
			buf.append("SUB_ACCOUNTS subaccount10_, ACCS_IN_MBRS accsinmbr11_, MEMBERS sdrmbr where ");
			buf.append(
			        "isinmic.ISIN_OID=isin.OBJID and isinmic.MIC_OID=mic.OBJID and accsinmbr5_.MBR_ID_OID=sdrmbr.OBJID and instruction.MSG_ID_OID=sec.MSG_ID_OID and ");
			buf.append("sec.ISIN_MIC_OID=isinmic.OBJID and sec.MSG_ID_OID=msg.OBJID and accsinmbr5_.MBR_ID_OID=sec.SDR_MBR_ID_OID ");
			buf.append(
			        "and sec.ADD_DEF_CODE_OID=secadd.OBJID and rcvmbr.OBJID=sec.RCV_MBR_ID_OID and accsinmbr5_.CSD_ACC_ID_OID=sec.SDR_INV_ACC_ID_OID and ");
			buf.append("sec.SDR_INV_SUBACC_NO_OID=subaccount6_.OBJID and instcode.OBJID=instruction.INST_CODE_OID and sec.ERROR_CODE_OID= ? ");
			buf.append(
			        "and sec.VALOR_DATE=to_date(?, 'YYYYMMDD') and instruction.MSG_ID_OID=sec.MSG_ID_OID and instruction.MSG_SEQ_NO=sec.MSG_SEQ_NO and sec.OP_STAT<> 'IP' and sec.OP_STAT<> 'RO' and sdrmbr.MBR_ID= ? ");
			buf.append(
			        " and sec.RCV_INV_ACC_ID_OID = accsinmbr11_.CSD_ACC_ID_OID and sec.RCV_INV_SUBACC_NO_OID=subaccount10_.OBJID and accsinmbr11_.MBR_ID_OID=sec.RCV_MBR_ID_OID");
			buf.append(" and accsinmbr11_.MBR_ID_OID=rcvmbr.OBJID and instruction.inst_stat <>'IK' ");

			paramList.add(ec.getObjid());
			paramList.add(date);
			paramList.add(inBag.get("INST_CODE").toString());

			if (!inBag.get("RCV_MEMBER").toString().equals("")) {
				buf.append(" and rcvmbr.MBR_ID = ? ");
				paramList.add(inBag.get("RCV_MEMBER").toString());
			}
			if (!inBag.get("ACCOUNT_NO").toString().equals("")) {
				buf.append(" and accsinmbr5_.MBR_ACC_NO = ? ");
				paramList.add(inBag.get("ACCOUNT_NO").toString());
			}
			if (!inBag.get("RCV_ACCOUNT_NO").toString().equals("")) {
				buf.append(" and accsinmbr11_.MBR_ACC_NO = ?");
				paramList.add(inBag.get("RCV_ACCOUNT_NO").toString());
			}
			if (!inBag.get("MESAJ_ID").toString().equals("")) {
				buf.append(" and msg.MESSAGE_ID = ? ");
				paramList.add(inBag.get("MESAJ_ID").toString());
			}
			if (!inBag.get("ISIN").toString().equals("")) {
				buf.append(" and(isin.ISIN= ? ");
				paramList.add(inBag.get("ISIN").toString());
				buf.append(" and isinmic.ISIN_OID=isin.OBJID)");
			}

			buf.append(" union all ");

			buf.append("select ");
			buf.append("sec.OBJID as col_0, msg.MESSAGE_ID as col_1, msg.SENDER_REF as col_2, sec.MSG_SEQ_NO as col_3, ");
			buf.append("sec.TRANS_AMOUNT as col_4, sec.VALOR_DATE as col_5, accsinmbr5_.MBR_ACC_NO as col_6, subaccount6_.SUB_ACC_CODE as col_7, ");
			buf.append(
			        "rcvmbr.MBR_ID as col_8, nvl(sec.RCV_INV_ACC_ID_OID,'') as col_9, nvl(sec.RCV_INV_SUBACC_NO_OID,'') as col_10, isin.ISIN as col_11, ");
			buf.append("mic.MIC as col_12, secadd.ADD_DEF_CODE as col_13, instruction.REMAINDER as col_14, sec.SEC_TRANS_OP_TYPE as col_15, ");
			buf.append("sec.SDR_REF as col_16, sec.SDR_INV_TEXT as col_17, instcode.INST_CODE as col_18, sec.LATEST_DATE as col_19, ");
			buf.append("sec.PARCALI_TRANS as col_20, sec.GUARANTEED as col_21, sec.OP_STAT as col_22, sec.MSG_ID_OID as col_23 ");
			buf.append(" from SEC_TRANS_ENTRIES sec, INSTRUCTIONS instruction, INST_CODES instcode, ISINS_MICS isinmic, ISINS isin, MICS mic, ");
			buf.append("MESSAGES msg, ACCS_IN_MBRS accsinmbr5_, SUB_ACCOUNTS subaccount6_, SEC_ADDITIONAL_DEFS secadd, MEMBERS rcvmbr, ");
			buf.append("MEMBERS sdrmbr where ");
			buf.append(
			        "isinmic.ISIN_OID=isin.OBJID and isinmic.MIC_OID=mic.OBJID and accsinmbr5_.MBR_ID_OID=sdrmbr.OBJID and instruction.MSG_ID_OID=sec.MSG_ID_OID and ");
			buf.append("sec.ISIN_MIC_OID=isinmic.OBJID and sec.MSG_ID_OID=msg.OBJID and accsinmbr5_.MBR_ID_OID=sec.SDR_MBR_ID_OID ");
			buf.append(
			        "and sec.ADD_DEF_CODE_OID=secadd.OBJID and rcvmbr.OBJID=sec.RCV_MBR_ID_OID and accsinmbr5_.CSD_ACC_ID_OID=sec.SDR_INV_ACC_ID_OID and ");
			buf.append("sec.SDR_INV_SUBACC_NO_OID=subaccount6_.OBJID and instcode.OBJID=instruction.INST_CODE_OID and sec.ERROR_CODE_OID= ? ");
			buf.append(
			        "and sec.VALOR_DATE=to_date(?, 'YYYYMMDD') and instruction.MSG_ID_OID=sec.MSG_ID_OID and instruction.MSG_SEQ_NO=sec.MSG_SEQ_NO and sec.OP_STAT<> 'IP' and sec.OP_STAT<> 'RO' and sdrmbr.MBR_ID= ? and rcvmbr.objid = sec.RCV_MBR_ID_OID and sec.RCV_INV_ACC_ID_OID is null and sec.RCV_INV_SUBACC_NO_OID is null and instruction.inst_stat <>'IK'");

			paramList.add(ec.getObjid());
			paramList.add(date);
			paramList.add(inBag.get("INST_CODE").toString());

			if (!inBag.get("RCV_MEMBER").toString().equals("")) {
				buf.append(" and rcvmbr.MBR_ID = ? ");
				paramList.add(inBag.get("RCV_MEMBER").toString());
			}
			if (!inBag.get("ACCOUNT_NO").toString().equals("")) {
				buf.append(" and accsinmbr5_.MBR_ACC_NO = ? ");
				paramList.add(inBag.get("ACCOUNT_NO").toString());
			}
			if (!inBag.get("MESAJ_ID").toString().equals("")) {
				buf.append(" and msg.MESSAGE_ID = ? ");
				paramList.add(inBag.get("MESAJ_ID").toString());
			}
			if (!inBag.get("ISIN").toString().equals("")) {
				buf.append(" and(isin.ISIN= ? ");
				paramList.add(inBag.get("ISIN").toString());
				buf.append(" and isinmic.ISIN_OID=isin.OBJID)");
			}

			if (TransferConstants.FIRST_PAGE.equals(pageType))
				pageNumber = 1;
			else if (TransferConstants.NEXT_PAGE.equals(pageType) && pageNumber < pageCount)
				pageNumber = pageNumber + 1;
			else if (TransferConstants.PREV_PAGE.equals(pageType) && 1 != pageNumber)
				pageNumber = pageNumber - 1;
			else if (TransferConstants.LAST_PAGE.equals(pageType))
				pageNumber = pageCount;

			Page page = PageFactory.getFactory(PageFactory.FACTORY_TYPE_JDBC).createPage(buf.toString(), pageNumber,
			        Integer.parseInt(TransferConstants.KT11_PAGE_SIZE), paramList);

			if (TransferConstants.FIRST_PAGE.equals(pageType)) {
				int totalPages = page.getPageCount();
				if (totalPages > 0)
					pageCount = totalPages;
				else
					pageCount = 1;
			}

			inBag.put("PAGE_NUMBER", pageNumber);
			inBag.put("PAGE_COUNT", pageCount);

			List<?> list = page.getContent();

			return list;

		}
		catch (Exception e) {
			handleException(e);
		}
		return null;
	}

	/**
	 * Tamamlanmış transferlerin listesini ekrana gönderir. MKK_KT11AU_GET_TRANS_LIST
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT11_GET_TRANS_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT11_GET_TRANS_LIST)
 public static CSBag getTransferList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			int index = 0;

			List<?> list = getTransList(inBag);

			int pageNumber = inBag.get("PAGE_NUMBER").toInteger();
			int pageSize = Integer.parseInt(TransferConstants.KT11_PAGE_SIZE);

			// Buraya tüm talimatlar gelmiş durumda olacak...Bazı emirler için
			// hem KTBLK hem de KTTRN talimatları olmuş olacak
			// Bu durumlarda KTBLK talimatı dikkate alınmamalı

			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);

				// Talimat kodu kontrolü
				String insCode = row[18].toString();

				// Mesaj numarası
				String messageId = row[1].toString();

				// Mesaj emir numarası
				String msgSeqNo = row[3].toString();

				// Transfer tipi
				String transferType = row[15].toString();

				// Garantili mi
				String isGuaranteed = row[21].toString();

				BigDecimal remainder = new BigDecimal(row[14].toString());

				String ste_OpStat = row[22].toString();

				// Eğer bu talimat KTBLK ise KTTRN olup olmadığı kontrol
				// edilmelidir...
				boolean kayit_var = false;
				if (!isGuaranteed.equals(KSPConstants.TRANSFER_IS_GUARANTEED)) {
					if (transferType.equals(KSPConstants.TRANSFER_TYPE_DIRECT)) {
						if (insCode.equals(KSPConstants.KIYMET_TRANSFER_TALIMATI)) {
							kayit_var = true;
						}
					}
					else if (transferType.equals(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED)) {
						if (insCode.equals(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)) {
							kayit_var = true;
						}
					}
					else if (transferType.equals(KSPConstants.TRANSFER_TYPE_MIX)) {
						if (insCode.equals(KSPConstants.KIYMET_TRANSFER_TALIMATI)) {
							kayit_var = true;
						}
						if (insCode.equals(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)
						        && ste_OpStat.equals(KSPConstants.ORDER_STATUE_COMPLETED)) {
							kayit_var = false;
						}
						if (insCode.equals(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)
						        && !ste_OpStat.equals(KSPConstants.ORDER_STATUE_COMPLETED)) {
							kayit_var = true;
						}
					}
					else {
						if (insCode.equals(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)) {
							for (int j = 0; !kayit_var && (j < list.size()); j++) {
								Object[] rowCheck = (Object[]) list.get(j);

								if (rowCheck[1].toString().equals(messageId)
								        && rowCheck[3].toString().equals(msgSeqNo)
								        && rowCheck[18].toString().equals(KSPConstants.KIYMET_TRANSFER_TALIMATI)) {
									kayit_var = true;
								}
							}
						}
					}
				}
				else {
					// işlem garantili ise emrin ekrana düşmesi için KTBLK
					// talimatının hepsinin gerçekleşmiş olması gerekmektedir.
					if (insCode.equals(KSPConstants.TRANSFER_EDILECEK_KIYMETLER_HESABINA_AKTARIM)
					        && remainder.compareTo(new BigDecimal(0)) == 0 && ste_OpStat.equals(KSPConstants.ORDER_STATUE_COMPLETED)) {
						kayit_var = true;
					}
					if (insCode.equals(KSPConstants.KIYMET_TRANSFER_TALIMATI)) {
						kayit_var = false;
					}
				}

				if (kayit_var) {
					SP relatedInstructionSP = TransferUtil.call_MKK_INST_FIND_INSTRUCTION_BY_MSGOID_AND_SEQ_NO(row[23].toString(), row[3].toString());
					BigDecimal executedAmount = new BigDecimal(0);
					for (int j = 0; j < relatedInstructionSP.getSize("INST_TABLE"); j++) {
						if (relatedInstructionSP.getAsString("INST_TABLE", j, "INST_CODE_OID").equals(TransferUtil
						        .call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI).getAsString("MKK_INST_CODE_OID"))) {
							BigDecimal remainderAmount = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_REMAINDER"));
							BigDecimal totalAmount = new BigDecimal(relatedInstructionSP.getAsString("INST_TABLE", j, "INST_AMOUNT"));

							executedAmount = executedAmount.add(totalAmount.subtract(remainderAmount));
						}

					}

					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "OBJ_ID", row[0].toString());
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "Message", row[1].toString());

					if (row[2] == null) {
						outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "MessageRef", "");
					}
					else {
						outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "MessageRef", row[2].toString());
					}
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "Order", row[3].toString());
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "CancelAmount", row[4].toString());
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "ValorDate", row[5].toString());
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "SenderAccount", row[6].toString());
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "SenderSubAcc", row[7].toString());
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "ReceiverIntInst", row[8].toString());
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "latestDate", row[19].toString());
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "Pieced_Transfer", row[20].toString());
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "Guaranteed_transfer", row[21].toString());
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "opStat", row[22].toString());
					if (row[9] == null) {
						outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "ReceiverAcc", "");
					}
					else {
						outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "ReceiverAcc", row[9].toString());
					}

					if (row[10] == null) {
						outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "ReceiverSubAcc", "");
					}
					else {
						outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "ReceiverSubAcc", row[10].toString());
					}

					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "ISIN", row[11].toString());
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "MIC", row[12].toString());
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "SecAddDef", row[13].toString());
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "NumberTransfered", executedAmount.toString());
					outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "TransferType",
					        TransferUtil.getTransferTypeDescription(row[15].toString()));

					if (row[16] == null) {
						outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "IntInstRef", "");
					}
					else {
						outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "IntInstRef", row[16].toString());
					}

					if (row[17] == null) {
						outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "Description", "");
					}
					else {
						outBag.put("OTABLE", (pageNumber - 1) * pageSize + index, "Description", row[17].toString());
					}

					index++;
				}
			}
			outBag.put("PAGE_NUMBER", inBag.get("PAGE_NUMBER").toString());
			outBag.put("PAGE_COUNT", inBag.get("PAGE_COUNT").toString());

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Transfer detayının öğrenilmesinde kullanılacak MKK_KT11AU_GET_TRANSFER_DETAIL_INFORMATION
	 * 
	 * Transfer detayının öğrenilmesinde kullanılacak
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT11_GET_TRANS_DETAIL_INFORMATION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT11_GET_TRANS_DETAIL_INFORMATION)
 public static CSBag getDetailTransferInformation(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select sc from SecTransEntry as sc where sc.objid=:objid ");
			query.setParameter("objid", inBag.get("OBJ_ID").toString());
			query.setMaxResults(1);
			List<?> it = query.list();
			if (it.isEmpty()) {
				throw new KSPException(ErrorConstants.M008_errorCode, "İlgili emrin kaydı bulunamadı");
			}
			SecTransEntry secTransfer = (SecTransEntry) it.get(0);
			outBag.put("dtvalortarihi", secTransfer.getValorDate());
			outBag.put("dtexpirydate", secTransfer.getLatestDate());
			outBag.put("txtdevirnedeni", secTransfer.getTransReason());
			outBag.put("txttransfertipi", TransferUtil.getTransferTypeDescription(secTransfer.getSecTransOpType()));
			outBag.put("txtblokedurumu", TransferUtil.getTransferBlockageDescription(secTransfer.getBlockageCode()));
			outBag.put("timeilksaat", secTransfer.getEarliestTime());
			outBag.put("timesonsaat", secTransfer.getLatestTime());
			String sdrMbrId = TransferUtil.call_ACCOUNT_GET_MEMBER("", secTransfer.getSdrMbrIdOid()).getAsString("MBR_ID");
			String sdrAccNo = TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(sdrMbrId, secTransfer.getSdrInvAccNoOid());
			String rcvMbrId = TransferUtil.call_ACCOUNT_GET_MEMBER("", secTransfer.getRcvMbrIdOid()).getAsString("MBR_ID");
			outBag.put("txtuye", sdrMbrId);
			outBag.put("txtuyeonceligi", secTransfer.getMbrPriority().toString());
			outBag.put("txtgonderenuyeaciklama", secTransfer.getSdrMbrText());
			outBag.put("txtgonderenyatirimcihesapno", TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(sdrMbrId, secTransfer.getSdrInvAccNoOid()));
			outBag.put("tvtgonderenyatirimcireferans", secTransfer.getSdrRef());
			outBag.put("txtgonderenyatirimciaciklama", secTransfer.getSdrInvText());
			outBag.put("txtgonderenyatirimcialthesapno", TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(secTransfer.getSdrInvSubaccNoOid()).getAsString("subAccCode"));

			String rcvAccNo = TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(rcvMbrId, secTransfer.getRcvInvAccNoOid());

			outBag.put("TABLE", 0, "Acc_No", rcvAccNo);
			outBag.put("TABLE", 0, "Sub_Acc_No",
			        TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(secTransfer.getRcvInvSubaccNoOid()).getAsString("subAccCode"));
			outBag.put("TABLE", 0, "Amount", secTransfer.getTransAmount().toString());
			// added by CParlak

			outBag.put("txtGondGirAd", secTransfer.getRcvFname());
			outBag.put("txtGondGirSoyad", secTransfer.getRcvLname());
			outBag.put("txtGondGirUnvan", secTransfer.getRcvTitle());

			SP rcvInvestorIn = new SP();
			SP rcvInvestorOut = new SP();
			rcvInvestorIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			rcvInvestorIn.put("MEMBER_ID", rcvMbrId);
			rcvInvestorIn.put("ACC_NO", rcvAccNo);
			try {
				rcvInvestorOut = ServiceExecuter.execute(rcvInvestorIn);
			}
			catch (KSPException e) {
				MkkLogger.log(null, e);

				handleException(e);
			}

			if (!rcvInvestorOut.isEmpty()) {
				outBag.put("txtAliciAd", rcvInvestorOut.getAsString("LIST", 0, "FIRST_NAME"));
				outBag.put("txtAliciSoyad", rcvInvestorOut.getAsString("LIST", 0, "LAST_NAME"));
				outBag.put("txtAliciUnvan", rcvInvestorOut.getAsString("LIST", 0, "TITLE"));
			}
			else {
				outBag.put("txtAliciAd", "");
				outBag.put("txtAliciSoyad", "");
				outBag.put("txtAliciUnvan", "");
			}

			SP isinSp = new SP();
			isinSp.put("ISIN_MIC_OID", secTransfer.getIsinMicOid());
			isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinSp = ServiceExecuter.execute(isinSp);

			outBag.put("txtmic", isinSp.getAsString("MIC"));
			outBag.put("txtisin", isinSp.getAsString("ISIN"));
			if (secTransfer.getParcaliBlokaj().equals(KSPConstants.TRANSFER_IS_PARTIAL_BLOCKAGE)) {
				outBag.put("bgparcaliblokaj", "E");
			}
			else {
				outBag.put("bgparcaliblokaj", "H");
			}
			if (secTransfer.getParcaliTrans().equals(KSPConstants.TRANSFER_IS_PARTIAL_TRANSFER)) {
				outBag.put("bgparcalitransfer", "E");
			}
			else {
				outBag.put("bgparcalitransfer", "H");
			}
			if (secTransfer.getGuaranteed().equals(KSPConstants.TRANSFER_IS_GUARANTEED)) {
				outBag.put("bggarantili", "E");
			}
			else {
				outBag.put("bggarantili", "H");
			}

			outBag.put("txtektanim",
			        TransferUtil.call_SECURITIES_GET_ADDITIONAL_DEF_SERVICE_FROM_OID(secTransfer.getAddDefCodeOid()).getAsString("ADD_DEF_CODE"));
			SP sdrInvestorIn = new SP();
			SP sdrInvestorOut = new SP();

			sdrInvestorIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			sdrInvestorIn.put("MEMBER_ID", sdrMbrId);
			sdrInvestorIn.put("ACC_NO", sdrAccNo);
			try {
				sdrInvestorOut = ServiceExecuter.execute(sdrInvestorIn);
			}
			catch (KSPException e) {
				MkkLogger.log(null, e);

				handleException(e);
			}
			if (!sdrInvestorOut.isEmpty()) {
				outBag.put("txtgonderenyatirimciad", sdrInvestorOut.getAsString("LIST", 0, "FIRST_NAME"));
				outBag.put("txtgonderenyatirimcisoyad", sdrInvestorOut.getAsString("LIST", 0, "LAST_NAME"));
				outBag.put("txtgonderenyatirimciunvan", sdrInvestorOut.getAsString("LIST", 0, "TITLE"));
				outBag.put("txtgonderenmkksicilno", sdrInvestorOut.getAsString("LIST", 0, "REG_NO"));
			}
			else {
				outBag.put("txtgonderenyatirimciad", "");
				outBag.put("txtgonderenyatirimcisoyad", "");
				outBag.put("txtgonderenyatirimciunvan", "");
				outBag.put("txtgonderenmkksicilno", "");
			}
		}
		catch (HibernateException e) {
			MkkLogger.log(null, e.getMessage());

			ExceptionHandler.throwCSException("Data yapısında Database ile yapısal farklılık var.." + e.getMessage());
		}

		finally {

		}
		return outBag;
	}

}
