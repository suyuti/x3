package tr.com.mkk.ksp.trade.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;

public class HTR22AU extends AuroraScreenUI {

	/**
	 * Service Name : MKK_HTR22_LIST_MARKET_TRANSFERS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HTR22_LIST_MARKET_TRANSFERS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HTR22_LIST_MARKET_TRANSFERS)
 public static CSBag listMarketTransfers(CSBag inbag) throws CSException {
		Session session = null;
		CSBag outbag = new CSBag();
		String mbrId = inbag.get("MBR_ID").toString();
		String accNo = inbag.get("ACC_NO").toString();
		String isin = inbag.get("ISIN").toString();
		String opType = inbag.get("OP_TYPE").toString();
		try {
			session = HibernateUtil.getSession();

			StringBuilder strBuffer = new StringBuilder();
			strBuffer.append("select aim.memberByMbrIdOid.mbrId, aim.mbrAccNo, i.isin, mt.amount, mt.objid, mt.msgIdOid ");
			strBuffer.append("  from MarketTransfer mt, Isin i, AccsInMbr aim ");
			strBuffer.append(" where mt.mbrIdOid 	= aim.memberByMbrIdOid.objid ");
			strBuffer.append("   and mt.isinOid 	= i.objid  ");
			strBuffer.append("	 and mt.accOid 		= aim.account.objid");
			strBuffer.append("	 and mt.opStat 		= :opStat");
			strBuffer.append("   and mt.valorDate 	= to_date(:today, 'YYYYMMDD')");
			strBuffer.append("   and mt.opType		= :opType ");
			strBuffer.append("   and aim.memberByMbrIdOid.mbrId = :mbrId  ");

			if (StringUtils.isNotBlank(accNo))
				strBuffer.append("and aim.mbrAccNo=:accNo ");

			if (StringUtils.isNotBlank(isin))
				strBuffer.append("and i.isin=:isin ");

			strBuffer.append("order by mt.objid desc ");

			Query<Object[]> query = session.createQuery(strBuffer.toString());
			query.setParameter("mbrId", mbrId);
			query.setParameter("opStat", TradeConstants.OP_STAT_ONAY);
			query.setParameter("today", new MKKDateTime(true).toDateString());
			query.setParameter("opType", opType);

			if (StringUtils.isNotBlank(accNo))
				query.setParameter("accNo", accNo);

			if (StringUtils.isNotBlank(isin))
				query.setParameter("isin", isin);

			Object[] row = null;
			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				row = list.get(i);
				if (StringUtils.equals(TradeConstants.OP_TYPE_REPO_BORC_KAPATMA, opType)) {
					String mhalcObjid = TradeUtil.findInstructionByMsgOidAndSeqNo(row[5].toString(), "1", KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI, KSPConstants.BAKIYE_BEKLEYEN);
					if (StringUtils.isNotBlank(mhalcObjid)) {
						outbag.put("TABLE", i, "MBR_ID", row[0].toString());
						outbag.put("TABLE", i, "ACC_NO", row[1].toString());
						outbag.put("TABLE", i, "ISIN", row[2].toString());
						outbag.put("TABLE", i, "AMOUNT", row[3].toString());
						outbag.put("TABLE", i, "OBJID", row[4].toString());
					}
				}
				else if (StringUtils.equals(TradeConstants.OP_TYPE_TAKAS_BORC_KAPATMA, opType)) {
					String mhaktObjid = TradeUtil.findInstructionByMsgOidAndSeqNo(row[5].toString(), "1", KSPConstants.MAHSUP_AKTARIM_TALIMATI, KSPConstants.BAKIYE_BEKLEYEN);
					if (StringUtils.isNotBlank(mhaktObjid)) {
						outbag.put("TABLE", i, "MBR_ID", row[0].toString());
						outbag.put("TABLE", i, "ACC_NO", row[1].toString());
						outbag.put("TABLE", i, "ISIN", row[2].toString());
						outbag.put("TABLE", i, "AMOUNT", row[3].toString());
						outbag.put("TABLE", i, "OBJID", row[4].toString());
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outbag;
	}

	/**
	 * Service Name : MKK_HTR22_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HTR22_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HTR22_PROCESS)
 public static CSBag process(CSBag inbag) throws CSException {
		CSBag outbag = new CSBag();
		SP spIn = new SP();
		String processType = inbag.get("PROCESS_TYPE").toString();
		SP spMessage = new SP();
		try {
			String purpose = "";
			if (StringUtils.equals(TradeConstants.OP_TYPE_ADD, processType)) {
				purpose = TradeConstants.PURPOSE_ADD_MARKET_TRANSFER;

				spIn.put("MBR_ID", inbag.get("MBR_ID").toString());
				spIn.put("ACC_NO", inbag.get("ACC_NO").toString());
				spIn.put("ISIN", inbag.get("ISIN").toString());
				spIn.put("AMOUNT", inbag.get("AMOUNT").toString());
				spIn.put("OP_TYPE", inbag.get("OP_TYPE").toString());

				if (StringUtils.isBlank(inbag.get("MBR_ID").toString()) || StringUtils.isBlank(inbag.get("ACC_NO").toString())
						|| StringUtils.isBlank(inbag.get("ISIN").toString()) || StringUtils.isBlank(inbag.get("AMOUNT").toString())
						|| StringUtils.isBlank(inbag.get("OP_TYPE").toString()))
					ExceptionHandler.throwCSException("Üye Kodu, Hesap No, ISIN, Adet ve İşlem Tipi girilmiş olmalıdır!");

				spIn.setServiceName(MksServiceEnum.ADD_MARKET_TRANSFER);
			}
			else if (StringUtils.equals(TradeConstants.OP_TYPE_CANCEL, processType)) {
				purpose = TradeConstants.PURPOSE_CANCEL_MARKET_TRANSFER;

				spIn.put("MBR_ID", inbag.get("MBR_ID").toString());
				spIn.put("OBJID", inbag.get("OBJID").toString());
				spIn.put("OP_TYPE", inbag.get("OP_TYPE").toString());

				if (StringUtils.isBlank(inbag.get("OBJID").toString()))
					ExceptionHandler.throwCSException("Lütfen geçerli bir satır seçiniz!");

				spIn.setServiceName(MksServiceEnum.CANCEL_MARKET_TRANSFER);
			}

			spIn.putAll(createMessage(inbag, KSPConstants.HISSE_TERCIHLI_REPO, purpose));

			SP spOut = ServiceExecuter.execute(spIn);

			String message = "";
			if (spOut.existsKey("GERCEKLESEN_ADET"))
				message = "Girdiğiniz tanıma ait, " + spOut.getAsString("GERCEKLESEN_ADET") + " adetlik iptal işlemi gerçekleştirilmiştir.";

			// GERCEKLESEN_ADET Girdiğiniz tanıma ait, 8 adetlik iptal işlemi gerçekleştirilmiştir.
			createSuccessScreenMessage(outbag, "İşleminiz " + spMessage.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + message);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outbag;
	}
}