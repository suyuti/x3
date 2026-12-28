package tr.com.mkk.ksp.dibs.presentation.aurora;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.utility.mks.constants.PaginationConstants;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author osari
 *
 *         To change the template for this generated type comment go to Window - Preferences - Java - Code Style - Code Templates
 */
public class DB20AU extends AuroraScreenUI {

	/**
	 * Giriş durumundaki giden depo devir listesini ekrana gonderir. DIBS_DB_GIDEN_DEPO_DEVIR_LISTELE
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_DB_DB20_EMKT_GET_GIDEN_DEPO_DEVIR_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_DB_DB20_EMKT_GET_GIDEN_DEPO_DEVIR_LIST)
 public static CSBag getDbGidenDepoDevirListe(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String uyeKodu = inBag.get("GONDEREN_UYE_KODU").toString();
			StringBuilder strBuf = new StringBuilder();

			strBuf.append("select db.objid, me.messageId, db.msgSeqNo, sdrAim.mbrAccNo, " +
					"rcvBank.bankCode, rcvBankBranch.branchCode, db.entryDepoCode, " +
					"m.mic, i.isin, sad.addDefCode, db.amount, db.purchasingDate, " +
					"db.rcvInvName, db.purchasingCost, " +
					"db.rcvAccNo, db.description , db.cancelUpdateReason " +
					"from " +
					"DIBSDepoDevirListesi as db, IsinsMic as im, Mic as m, Isin as i, " +
					"Message as me, SecAdditionalDef as sad, AccsInMbr as sdrAim, " +
					"Bank as rcvBank, BankBranch as rcvBankBranch , Member mbr " +
					"where " +
					"db.isinMicOid = im.objid and " +
					"im.isin.objid = i.objid and " +
					"im.mic.objid = m.objid and " +
					"db.addDefCode = sad.objid and " +
					"db.msgIdOid = me.objid and " +
					"sdrAim.memberByMbrIdOid.objid = db.sdrMbrIdOid and " +
					"sdrAim.account.objid = db.sdrAccIdOid and " +
					"mbr.objid = db.sdrMbrIdOid and " +
					"rcvBank.objid = db.rcvBankCodeOid and " +
					"rcvBankBranch.objid = db.rcvBankBranchCodeOid and " +
					"db.entryExitCode=:entryExitCode and " +
					"db.state=:state " +
					"and db.msgDate=to_date(:today, 'yyyymmdd')");
			if (StringUtils.isNotBlank(uyeKodu))
				strBuf.append("and mbr.mbrId = :mbrId ");
			if (StringUtils.isNotBlank(inBag.get("SDR_ACC_NO").toString()))
				strBuf.append("and sdrAim.mbrAccNo =:sdrAccNo ");
			if (StringUtils.isNotBlank(inBag.get("RCV_BANK_CODE").toString()))
				strBuf.append("and rcvBank.bankCode =:rcvBankCode ");
			if (StringUtils.isNotBlank(inBag.get("RCV_BRANCH_CODE").toString()))
				strBuf.append("and rcvBankBranch.branchCode =:rcvBranchCode ");
			if (StringUtils.isNotBlank(inBag.get("ENTRY_DEPO_CODE").toString()))
				strBuf.append("and db.entryDepoCode =:entryDepoCode ");
			if (StringUtils.isNotBlank(inBag.get("ISIN").toString()))
				strBuf.append("and i.isin =:isin ");
			if (StringUtils.isNotBlank(inBag.get("MESAJ_ID").toString()))
				strBuf.append("and me.messageId =:mesajId ");
			if (StringUtils.isNotBlank(inBag.get("ISIN").toString()))
				strBuf.append("and i.isin like :isin ");
			strBuf.append("order by me.messageId, db.msgSeqNo asc ");

			Query<?> query = session.createQuery(strBuf.toString());

			query.setParameter("entryExitCode", DIBSConstants.DB_DEPO_EXIT);
			query.setParameter("state", DIBSConstants.DB_STATE_GIRIS);
			query.setParameter("today", new MKKDateTime(true).toDateString());
			if (StringUtils.isNotBlank(uyeKodu))
				query.setParameter("mbrId", uyeKodu);
			if (StringUtils.isNotBlank(inBag.get("SDR_ACC_NO").toString()))
				query.setParameter("sdrAccNo", inBag.get("SDR_ACC_NO").toString());
			if (StringUtils.isNotBlank(inBag.get("RCV_BANK_CODE").toString()))
				query.setParameter("rcvBankCode", inBag.get("RCV_BANK_CODE").toString());
			if (StringUtils.isNotBlank(inBag.get("RCV_BRANCH_CODE").toString()))
				query.setParameter("rcvBranchCode", inBag.get("RCV_BRANCH_CODE").toString());
			if (StringUtils.isNotBlank(inBag.get("ENTRY_DEPO_CODE").toString()))
				query.setParameter("entryDepoCode", inBag.get("ENTRY_DEPO_CODE").toString());
			if (StringUtils.isNotBlank(inBag.get("ISIN").toString()))
				query.setParameter("isin", inBag.get("ISIN").toString());
			if (StringUtils.isNotBlank(inBag.get("MESAJ_ID").toString()))
				query.setParameter("mesajId", inBag.get("MESAJ_ID").toString());
			query.setComment(CacheUtil.getGeneralParamByKeyCode("DB12_HINT", "  /*+LEADING(depo) INDEX(aim I_ACCSINMBR_CSDACCID)*/ ").getKeyValue());

			int maxRowCount = PaginationConstants.PAGINATION_MAX_ROW_COUNT_DEFAULT_VALUE;
			String maxRowCountStr = CacheUtil.getGeneralParamByKeyCode("DB20_MAX_ROW_COUNT", "").getKeyValue();
			if (StringUtils.isNotBlank(maxRowCountStr))
				maxRowCount = Integer.parseInt(maxRowCountStr);

			query.setMaxResults(maxRowCount);

			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);

				outBag.put("OTABLE", i, "OBJ_ID", row[0] == null ? "" : row[0].toString());
				outBag.put("OTABLE", i, "MESSAGE_ID", row[1] == null ? "" : row[1].toString());
				outBag.put("OTABLE", i, "MSG_SEQ_NO", row[2] == null ? "" : row[2].toString());
				outBag.put("OTABLE", i, "SENDER_ACCOUNT_NO",
						row[3] == null ? "" : row[3].toString());
				outBag.put("OTABLE", i, "RECEIVER_INVESTOR_BANK_CODE",
						row[4] == null ? "" : row[4].toString());
				outBag.put("OTABLE", i, "RECEIVER_BRANCH_CODE",
						row[5] == null ? "" : row[5].toString());
				outBag.put("OTABLE", i, "ENTRY_DEPO_CODE", row[6] == null ? "" : row[6].toString());
				outBag.put("OTABLE", i, "MIC", row[7] == null ? "" : row[7].toString());
				outBag.put("OTABLE", i, "ISIN", row[8] == null ? "" : row[8].toString());
				outBag.put("OTABLE", i, "ADD_DEF_CODE", row[9] == null ? "" : row[9].toString());
				outBag.put("OTABLE", i, "AMOUNT", row[10] == null ? "" : row[10].toString());
				outBag.put("OTABLE", i, "PURCHASING_DATE",
						row[11] == null ? "" : MKKDateTimeUtil.formatAsMKKDate((Date) row[11]));
				outBag.put("OTABLE", i, "INVESTOR_NAME", row[12] == null ? "" : row[12].toString());
				outBag.put("OTABLE", i, "PURCHASING_COST",
						row[13] == null ? "" : row[13].toString());
				outBag.put("OTABLE", i, "RECEIVER_ACCOUNT_NO",
						row[14] == null ? "" : row[14].toString());
				outBag.put("OTABLE", i, "DESCRIPTION", row[15] == null ? "" : row[15].toString());
				outBag.put("OTABLE", i, "CANCEL_DESCRIPTION",
						row[16] == null ? "" : row[16].toString());
			}

			// Pagination parameters
			setPaginationParams(outBag, "DB20_PAGE_SIZE", "DB20_MAX_ROW_COUNT", "DB20_SELECT_ALL_ALLOWED");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Gelen DIBS Depo Devir mesajının onaylanmasını sağlar. DIBS_DB12AU_CONFIRM_TRANS_INCOMING
	 * 
	 *
	 * @author osari
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.DIBS_DB_DB20_EMKT_PROCESS_TRANS_OUTGOING)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout;
		SP orderResult = new SP();
		String purpose = "";
		try {
			boolean kayit_var_mi = false;
			for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
				if (inBag.get("OTABLE", i, "IS_SELECTED").toString().equals("1")) {
					kayit_var_mi = true;
					i = inBag.getSize("OTABLE");
				}
			}
			// tabloda emirler geliyorsa;
			if (!kayit_var_mi) {
				ExceptionHandler.throwCSException("'İşlemi gerçekleştirebilmek için tablodan satırbaşındaki kutucuk işaretlenerek transfer seçilmelidir.");
			}

			// Gelen işlem için hangi purpose istenmiş
			String button = inBag.get("BUTTON").toString();

			orderResult.put("CIKIS_DEPO", inBag.get("CIKIS_DEPO").toString());
			// Mesajı gönderen üye tarafından verilen referans bilgisi
			if (button.equals("ACCEPT"))
				purpose = DIBSConstants.DB_CONFIRM_TRANS_OUTGOING;
			else if (button.equals("UPDATE"))
				purpose = DIBSConstants.DB_SEND_TRANS_OUTGOING_TO_UPDATE;
			else if (button.equals("CANCEL"))
				purpose = DIBSConstants.DB_CANCEL_TRANS_OUTGOING;

			// Mesaj kayıt işlemi..
			spout = createMessage(inBag, KSPConstants.DIBS, purpose);
			// emir numarası vermek için
			int orderIndex = 0;

			// Onay tuşuna basıldıysa
			if (button.equals("ACCEPT")) {
				for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
					try {
						if (inBag.get("OTABLE", i, "IS_SELECTED").toString().equals("1")) {
							if (inBag.get("OTABLE", i, "MESSAGE_ID") == null || inBag.get("OTABLE", i, "MESSAGE_ID").toString().equals(""))
								ExceptionHandler.throwCSException("Mesaj numarası tanımlı değil");

							if (inBag.get("OTABLE", i, "MSG_SEQ_NO") == null || inBag.get("OTABLE", i, "MSG_SEQ_NO").toString().equals(""))
								ExceptionHandler.throwCSException("Emir numarası tanımlı değil");

							orderIndex++;
							DIBSUtil.call_SERVICE_DB(spout,
									orderIndex,
									inBag.get("OTABLE", i, "MESSAGE_ID").toString(),
									inBag.get("OTABLE", i, "MSG_SEQ_NO").toString(),
									inBag.get("OTABLE", i, "CANCEL_DESCRIPTION").toString(),
									MksServiceEnum.DIBS_DEPODEVIR_CONFIRM_TRANS_OUTGOING_DB20_EMKT,
									orderResult);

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
					if (inBag.get("OTABLE", i, "IS_SELECTED").toString().equals("1")) {
						if (inBag.get("OTABLE", i, "MESSAGE_ID") == null || inBag.get("OTABLE", i, "MESSAGE_ID").toString().equals(""))
							ExceptionHandler.throwCSException("Mesaj numarası tanımlı değil");

						if (inBag.get("OTABLE", i, "MSG_SEQ_NO") == null || inBag.get("OTABLE", i, "MSG_SEQ_NO").toString().equals(""))
							ExceptionHandler.throwCSException("Emir numarası tanımlı değil");

						orderIndex++;
						DIBSUtil.call_SERVICE_DB(spout,
								orderIndex,
								inBag.get("OTABLE", i, "MESSAGE_ID").toString(),
								inBag.get("OTABLE", i, "MSG_SEQ_NO").toString(),
								inBag.get("OTABLE", i, "CANCEL_DESCRIPTION").toString(),
								MksServiceEnum.DIBS_DEPODEVIR_CANCEL_TRANS_OUTGOING_DB20_EMKT,
								orderResult);

					}
				}
			}
			else if (button.equals("UPDATE")) {
				for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
					if (inBag.get("OTABLE", i, "IS_SELECTED").toString().equals("1")) {
						if (inBag.get("OTABLE", i, "MESSAGE_ID") == null || inBag.get("OTABLE", i, "MESSAGE_ID").toString().equals(""))
							ExceptionHandler.throwCSException("Mesaj numarası tanımlı değil");

						if (inBag.get("OTABLE", i, "MSG_SEQ_NO") == null || inBag.get("OTABLE", i, "MSG_SEQ_NO").toString().equals(""))
							ExceptionHandler.throwCSException("Emir numarası tanımlı değil");

						orderIndex++;
						DIBSUtil.call_SERVICE_DB(spout,
								orderIndex,
								inBag.get("OTABLE", i, "MESSAGE_ID").toString(),
								inBag.get("OTABLE", i, "MSG_SEQ_NO").toString(),
								inBag.get("OTABLE", i, "CANCEL_DESCRIPTION").toString(),
								MksServiceEnum.DIBS_DEPODEVIR_SEND_TRANS_OUTGOING_TO_UPDATE_DB20_EMKT,
								orderResult);

					}
				}
			}

			StringBuilder sb = new StringBuilder(
					" Mesajınız " + spout.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");
			for (int j = 1; j < orderResult.getSize("LIST"); j++) {
				sb.append(j + ". emrin sonucu:  " + orderResult.getAsString("LIST", j, "MESSAGE_ID") + "   "
						+ orderResult.getAsString("LIST", j, "ORDER_NO") + "   " + orderResult.getAsString("LIST", j, "ERROR_CODE") + "   "
						+ orderResult.getAsString("LIST", j, "ERROR_DETAILS") + "\n");

			}
			String message = sb.toString();
			if (orderResult.existsAndNotBlank("ERROR"))
				ExceptionHandler.throwCSException(new CSException(0, message.toString()));
			else
				createScreenMessage(outBag, message);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}
