package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

/**
 * TM92
 * 
 * @date 14.07.2009
 * @author yyilmaz
 */
public class TM116AU extends AuroraScreenUI {

	/**
	 * Service:MKK_SECURITIES_TM116_GET_DIST_MEMBER
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM116_GET_DIST_MEMBER, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_TM116_GET_DIST_MEMBER)
 public static CSBag getList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Iterator iter = null;
		Session session = null;
		String ihracciUye = "", isin = "", araciUyeKodu = "", hesapNo = "";

		try {
			session = HibernateUtil.getSession();
			isin = inBag.get("ISIN").toString();
			ihracciUye = inBag.get("IHRACCI_UYE").toString();
			Query<?> query = session.createQuery("select m1.mbrId, i.isin, m2.mbrId, aim.mbrAccNo " +
					" from DistMbrsForVarantIsin mem,Isin i,Member m1,Member m2,AccsInMbr aim " +
					" where i.isin =:isin " +
					" and m1.mbrId =:ihracciUye" +
					" and  mem.isinOid = i.objid " +
					" and mem.issuerMbrIdOid = m1.objid " +
					" and mem.distMbrIdOid = m2.objid " +
					" and mem.distCsdAccIdOid = aim.account.objid and mem.apFlag =:apFlag and  mem.opStat =:opStat ");
			query.setParameter("isin", isin);
			query.setParameter("ihracciUye", ihracciUye);
			query.setParameter("apFlag", KSPConstants.ACTIVE);
			query.setParameter("opStat", SecuritiesConstants.OP_STAT_KABUL_ONAY);
			iter = query.iterate();
			if (iter.hasNext()) {
				Object[] row = (Object[]) iter.next();
				ihracciUye = row[0].toString();
				isin = row[1].toString();
				araciUyeKodu = row[2].toString();
				hesapNo = row[3].toString();

			}
			outBag.put("ARACI_UYE_KODU", araciUyeKodu);
			outBag.put("HESAP_NO", hesapNo);
			outBag.put("ISIN", isin);
			outBag.put("IHRACCI_UYE_KODU", ihracciUye);
		}
		catch (Exception cse) {
			ExceptionHandler.throwCSException(cse);
		}
		finally {

			HibernateUtil.closeIterator(iter);
		}
		return outBag;

	}

	/**
	 * @service MKK_SECURITIES_TM116_CREATE
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM116_CREATE)
 public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP inSp = new SP();
		String processType = "", purpose = "";
		try {
			processType = inBag.get("PROCESS_TYPE").toString();

			if (!StringUtils.equals(SecuritiesConstants.PROCESS_TYPE_UPDATE, processType)) {
				purpose = SecuritiesConstants.PURPOSE_TM116_NEW_ENTRY;
				inSp.setServiceName(MksServiceEnum.SECURITIES_TM116_NEW_ENTRY);
			}
			else {
				purpose = SecuritiesConstants.PURPOSE_TM116_UPDATE_ENTRY;
				inSp.setServiceName(MksServiceEnum.SECURITIES_TM116_UPDATE_ENTRY);
				inSp.put("ARACI_UYE_ESKI", inBag.get("ARACI_UYE_ESKI").toString());
				inSp.put("ARACI_HESAP_ESKI", inBag.get("ARACI_HESAP_ESKI").toString());
			}

			inSp = inSp.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose));

			inSp.put("ARACI_UYE_KODU", inBag.get("ARACI_UYE").toString());
			inSp.put("HESAP_NO", inBag.get("HESAP_NO").toString());
			inSp.put("ISIN", inBag.get("ISIN").toString());
			inSp.put("IHRACCI_UYE_KODU", inBag.get("IHRACCI_UYE").toString());
			ServiceExecuter.execute(inSp);
			createScreenMessage(outBag, "İşleminiz " + inSp.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}