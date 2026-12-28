package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;

public class TM48AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM48_GET_VALUES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM48_GET_VALUES)
 public static CSBag getValues(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String processType = inBag.get("PROCESS_TYPE").toString();
			session = HibernateUtil.getSession();

			if (processType.equals("SORGULA")) {
				String queryStr = "select secprice.exchPriceDate, secprice.originalDate, ismic.isin.isin, ismic.mic.mic, " +
						"secprice.weightedAvgPrice, secprice.closingPriceS2, secprice.objid, secprice.dailyAvgPrice, cur.currencyCode " +
						"from SecurityPrice as secprice, IsinsMic as ismic, Currency as cur " +
						"where ismic.isin.isin like :isinCode " +
						"and ismic.mic.mic like :micCode " +
						"and secprice.isinMicOid = ismic.objid " +
						"and secprice.currCode = cur.objid " +
						"and secprice.exchPriceDate=to_date(:priceDate, 'YYYYMMDD') ";
				if (inBag.existsBagKey("ORI_PRICE_DATE") && !inBag.get("ORI_PRICE_DATE").toString().equals(""))
					queryStr += "and secprice.originalDate=to_date(:originalPriceDate, 'YYYYMMDD') ";

				Query<?> query = session.createQuery(queryStr);

				query.setParameter("isinCode", inBag.get("ISIN").toString() + "%");
				query.setParameter("micCode", inBag.get("MIC").toString() + "%");
				query.setParameter("priceDate", inBag.get("PRICE_DATE").toString());
				if (inBag.existsBagKey("ORI_PRICE_DATE") && !inBag.get("ORI_PRICE_DATE").toString().equals(""))
					query.setParameter("originalPriceDate", inBag.get("ORI_PRICE_DATE").toString());

				List list = query.list();
				for (int i = 0; i < list.size(); i++) {
					Object[] obj = (Object[]) list.get(i);
					outBag.put("TABLE", i, "PRICE_DATE", obj[0].toString());
					if (obj[1] != null)
						outBag.put("TABLE", i, "ORI_PRICE_DATE", obj[1].toString());
					else
						outBag.put("TABLE", i, "ORI_PRICE_DATE", "");
					outBag.put("TABLE", i, "ISIN", obj[2].toString());
					outBag.put("TABLE", i, "MIC", obj[3].toString());
					if (obj[4] != null)
						outBag.put("TABLE", i, "WEIGHTED_AVG_PRICE", obj[4].toString());
					if (obj[5] != null)
						outBag.put("TABLE", i, "CLOSING_PRICE", obj[5].toString());
					outBag.put("TABLE", i, "SP_OBJID", obj[6].toString());
					if (obj[7] != null)
						outBag.put("TABLE", i, "DAILY_AVG_PRICE", obj[7].toString());
					if (obj[8] != null)
						outBag.put("TABLE", i, "CURRENCY_CODE", obj[8].toString());
				}
			}
			else if (processType.equals("LOG_SORGULA")) {
				if (inBag.get("MBR_ID").toString().equals(KSPConstants.MKK_CODE)) {
					String opStat = inBag.get("OP_STAT").toString();
					String queryStr = "select secprice.exchPriceDate, secprice.originalDate, ismic.isin.isin, ismic.mic.mic, " +
							"secprice.weightedAvgPrice, secprice.closingPriceS2, secprice.objid, secprice.dailyAvgPrice, ismic.exchCode, cur.currencyCode " +
							"from SecurityPriceLog as secprice, IsinsMic as ismic, Currency as cur " +
							"where secprice.recStat = 'A' " +
							"and secprice.currCode = cur.objid " +
							"and secprice.isinMicOid = ismic.objid ";
					if (!opStat.equals(""))
						queryStr += "and secprice.opStat = :opStat ";
					queryStr += "order by secprice.opStat ";
					Query<?> query = session.createQuery(queryStr);
					if (!opStat.equals(""))
						query.setParameter("opStat", opStat);

					List list = query.list();
					for (int i = 0; i < list.size(); i++) {
						Object[] obj = (Object[]) list.get(i);
						outBag.put("TABLE", i, "PRICE_DATE", obj[0].toString());
						if (obj[1] != null)
							outBag.put("TABLE", i, "ORI_PRICE_DATE", obj[1].toString());
						else
							outBag.put("TABLE", i, "ORI_PRICE_DATE", "");
						outBag.put("TABLE", i, "ISIN", obj[2].toString());
						outBag.put("TABLE", i, "MIC", obj[3].toString());
						if (obj[4] != null)
							outBag.put("TABLE", i, "WEIGHTED_AVG_PRICE", obj[4].toString());
						if (obj[5] != null)
							outBag.put("TABLE", i, "CLOSING_PRICE", obj[5].toString());
						outBag.put("TABLE", i, "SP_OBJID", obj[6].toString());
						if (obj[7] != null)
							outBag.put("TABLE", i, "DAILY_AVG_PRICE", obj[7].toString());
						if (obj[8] != null)
							outBag.put("TABLE", i, "BORSA_KODU", obj[8].toString());
						if (obj[9] != null)
							outBag.put("TABLE", i, "CURRENCY_CODE", obj[9].toString());
					}
				}

				else {
					String opStat = inBag.get("OP_STAT").toString();
					String mbrId = inBag.get("MBR_ID").toString();
					String queryStr = "select secprice.exchPriceDate, secprice.originalDate, ismic.isin.isin, ismic.mic.mic, " +
							"secprice.weightedAvgPrice, secprice.closingPriceS2, secprice.objid, secprice.dailyAvgPrice, ismic.exchCode, cur.currencyCode " +
							"from SecurityPriceLog as secprice, IsinsMic as ismic, Member as mbr, Currency as cur " +
							"where secprice.recStat = 'A' " +
							"and ismic.isin.mbrIdOid = mbr.objid " +
							"and secprice.currCode = cur.objid " +
							"and secprice.isinMicOid = ismic.objid ";
					if (!opStat.equals(""))
						queryStr += "and secprice.opStat = :opStat ";
					if (!mbrId.equals(""))
						queryStr += "and mbr.mbrId = :mbrId ";
					queryStr += "order by secprice.opStat ";
					Query<?> query = session.createQuery(queryStr);
					if (!opStat.equals(""))
						query.setParameter("opStat", opStat);
					if (!opStat.equals(""))
						query.setParameter("mbrId", mbrId);

					List list = query.list();
					for (int i = 0; i < list.size(); i++) {
						Object[] obj = (Object[]) list.get(i);
						outBag.put("TABLE", i, "PRICE_DATE", obj[0].toString());
						if (obj[1] != null)
							outBag.put("TABLE", i, "ORI_PRICE_DATE", obj[1].toString());
						else
							outBag.put("TABLE", i, "ORI_PRICE_DATE", "");
						outBag.put("TABLE", i, "ISIN", obj[2].toString());
						outBag.put("TABLE", i, "MIC", obj[3].toString());
						if (obj[4] != null)
							outBag.put("TABLE", i, "WEIGHTED_AVG_PRICE", obj[4].toString());
						if (obj[5] != null)
							outBag.put("TABLE", i, "CLOSING_PRICE", obj[5].toString());
						outBag.put("TABLE", i, "SP_OBJID", obj[6].toString());
						if (obj[7] != null)
							outBag.put("TABLE", i, "DAILY_AVG_PRICE", obj[7].toString());
						if (obj[8] != null)
							outBag.put("TABLE", i, "BORSA_KODU", obj[8].toString());
						if (obj[9] != null)
							outBag.put("TABLE", i, "CURRENCY_CODE", obj[9].toString());
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	// MKK_TM48_PROCESS_SECURITY_PRICE
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM48_PROCESS_SECURITY_PRICE)
 public static CSBag processSecurityPrice(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spMessageRegister = null;
		String processType = inBag.get("PROCESS_TYPE").toString();
		String purpose = "";
		if (processType.equals("NEW"))
			purpose = SecuritiesConstants.PURPOSE_NEW_PRICE;
		else if (processType.equals("UPDATE"))
			purpose = SecuritiesConstants.PURPOSE_UPDATE_PRICE;
		else if (processType.equals("DELETE"))
			purpose = SecuritiesConstants.PURPOSE_DELETE_PRICE;
		else if (processType.equals("APPROVE"))
			purpose = SecuritiesConstants.PURPOSE_APPROVE_PRICE;
		else if (processType.equals("CANCEL"))
			purpose = SecuritiesConstants.PURPOSE_CANCEL_PRICE;
		try {
			// Mesaj kayıt işlemi..
			spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);
		}
		catch (KSPException e1) {
			ExceptionHandler.throwCSException(e1);
		}

		SP spin = new SP();
		spin.putAll(spMessageRegister);
		try {

			if (processType.equals("UPDATE") || processType.equals("NEW")) {
				Isin isin = SecuritiesUtil._getIsin(inBag.get("ISIN").toString(), "");
				String mbrId = CacheHelper.getCacheByOid(isin.getMbrIdOid(), Member.class).getMbrId();
				String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

				if (!StringUtils.equals(senderMember, KSPConstants.MKK_CODE)) {
					if (!(StringUtils.equals(senderMember, mbrId) && isin.getDetClassCode().equals(KSPConstants.DET_CLASS_CODE_YABANCI_YATIRIM_FONU))) {
							throw new KSPException(ErrorConstants.T006_errorCode, "İşlemi gerçekleştiren üye, fiyat bilgisi girilen Yabancı Yatırım Fonu'nun ihraççısı olmalıdır.");
						}
					}
				}


			spin.put("MSG_FROM", "EKRAN");
			if (processType.equals("NEW")) {
				if (inBag.get("SECOND_SESSION_PRICE").toString().equals("0.000000") || inBag.get("SECOND_SESSION_PRICE").toString().equals(""))
					ExceptionHandler.throwCSException("Kapanış fiyat bilgisi girmelisiniz.");

				spin.setServiceName(MksServiceEnum.SECURITIES_NEW_PRICE);
				spin.put("MIC", inBag.get("MIC").toString());
				spin.put("ISIN", inBag.get("ISIN").toString());
				spin.put("CURRENCY_CODE", KSPConstants.CURR_CODE_TRY);
				spin.put("STOCK_PROCE_DATE", inBag.get("PRICE_DATE").toString());
				spin.put("ORI_PRICE_DATE", inBag.get("ORI_PRICE_DATE").toString());
				spin.put("WEIGHTED_PRICE", inBag.get("WEIGHTED_PRICE").toString());
				spin.put("SECOND_SESSION_PRICE", inBag.get("SECOND_SESSION_PRICE").toString());
				spin.put("DAILY_AVG_PRICE", inBag.get("DAILY_AVG_PRICE").toString());
				spin.put("CURRENCY_CODE", inBag.get("CURRENCY_CODE").toString());
				spin.put("ORDER_INDEX", "1");
				ServiceExecuter.execute(spin);
			}
			else if (processType.equals("UPDATE")) {
				boolean isChecked = false;
				int ordIndex = 1;
				for (int i = 0; i < inBag.getSize("TABLE"); i++) {
					if (inBag.get("TABLE", i, "CHECK").toString().equals("1") && !inBag.get("TABLE", i, "ISIN").toString().equals("")) {
						isChecked = true;
						spin.setServiceName(MksServiceEnum.SECURITIES_UPDATE_PRICE);
						spin.put("SP_OBJID", inBag.get("TABLE", i, "SP_OBJID").toString());
						spin.put("ORI_PRICE_DATE", inBag.get("TABLE", i, "ORI_PRICE_DATE").toString());
						spin.put("WEIGHTED_PRICE", inBag.get("TABLE", i, "WEIGHTED_AVG_PRICE").toString());
						spin.put("SECOND_SESSION_PRICE", inBag.get("TABLE", i, "CLOSING_PRICE").toString());
						spin.put("DAILY_AVG_PRICE", inBag.get("TABLE", i, "DAILY_AVG_PRICE").toString());
						spin.put("CURRENCY_CODE", inBag.get("TABLE", i, "CURRENCY_CODE").toString());
						spin.put("ORDER_INDEX", ordIndex);
						ordIndex++;
						ServiceExecuter.execute(spin);
					}
				}
				if (!isChecked)
					ExceptionHandler.throwCSException("Güncelleme işlemi için tablodan seçim yapmalısınız.");
			}
			else if (processType.equals("DELETE")) {
				boolean isChecked = false;
				int ordIndex = 1;
				for (int i = 0; i < inBag.getSize("TABLE"); i++) {
					if (inBag.get("TABLE", i, "CHECK").toString().equals("1") && !inBag.get("TABLE", i, "ISIN").toString().equals("")) {
						isChecked = true;
						spin.setServiceName(MksServiceEnum.SECURITIES_DELETE_PRICE);
						spin.put("SP_OBJID", inBag.get("TABLE", i, "SP_OBJID").toString());
						spin.put("ORDER_INDEX", ordIndex);
						ordIndex++;
						ServiceExecuter.execute(spin);
					}
				}
				if (!isChecked)
					ExceptionHandler.throwCSException("Silme işlemi için tablodan seçim yapmalısınız.");
			}
			else if (processType.equals("APPROVE")) {
				boolean isChecked = false;
				int ordIndex = 1;
				for (int i = 0; i < inBag.getSize("TABLE"); i++) {
					if (inBag.get("TABLE", i, "CHECK").toString().equals("1") && !inBag.get("TABLE", i, "ISIN").toString().equals("")) {
						isChecked = true;
						spin.setServiceName(MksServiceEnum.SECURITIES_APPROVE_PRICE);
						spin.put("SP_OBJID", inBag.get("TABLE", i, "SP_OBJID").toString());
						spin.put("ORDER_INDEX", ordIndex);
						ordIndex++;
						ServiceExecuter.execute(spin);
					}
				}
				if (!isChecked)
					ExceptionHandler.throwCSException("Onay işlemi için tablodan seçim yapmalısınız.");
			}
			else if (processType.equals("CANCEL")) {
				boolean isChecked = false;
				int ordIndex = 1;
				for (int i = 0; i < inBag.getSize("TABLE"); i++) {
					if (inBag.get("TABLE", i, "CHECK").toString().equals("1") && !inBag.get("TABLE", i, "ISIN").toString().equals("")) {
						isChecked = true;
						spin.setServiceName(MksServiceEnum.SECURITIES_CANCEL_PRICE);
						spin.put("SP_OBJID", inBag.get("TABLE", i, "SP_OBJID").toString());
						spin.put("ORDER_INDEX", ordIndex);
						ordIndex++;
						ServiceExecuter.execute(spin);
					}
				}
				if (!isChecked)
					ExceptionHandler.throwCSException("İptal işlemi için tablodan seçim yapmalısınız.");
			}

			makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, "1", false);

			createScreenMessage(outBag, " Mesajınız " + spin.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
