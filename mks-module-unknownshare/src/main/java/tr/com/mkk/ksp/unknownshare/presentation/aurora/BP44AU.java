package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;

/**
 * Bilinmeyen Paylar kapsamında yer alan "Dönüşüm Bilgilerinin İletilmesi" ekranı için ekran fonksiyonlarının karşılandığı class.
 * 
 * @author vdogan
 * @ex-author buner
 */

public class BP44AU extends AuroraScreenUI {

	/**
	 * Dönüşüm bilgileri onay/iptal emirlerini sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Ekrandan tablo içerisinden onay/iptal işlemi için seçilmiş olan kaydın bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Onay/iptal durumuna çevrilmek istenen kaydın durum bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.BP44_PROCESS_SEC_DEMAT_SERIES, messagePurpose = AuroraPurposeEnum.PURPOSE_BP44_PROCESS_SEC_DEMAT_SERIES)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();

		try {
			StringBuilder errMsg = new StringBuilder();
			String button = inBag.get("BUTTON").toString();

			spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, button.equals("GIRIS")
					? UnknownShareConstants.PURPOSE_BP44_SEC_DEMAT_SERIES_ENTRY : UnknownShareConstants.PURPOSE_BP44_SEC_DEMAT_SERIES_CANCEL,
					CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString()));

			if (button.equals("GIRIS")) {
				spin.put("ISSUER_MBR_ID", inBag.get("ISSUER_MBR_ID").toString());
				spin.put("ISIN", inBag.get("ISIN").toString());
				spin.put("TERTIP", inBag.get("TERTIP").toString());
				spin.put("ORDER_INDEX", "1");
				if ("".equals(inBag.get("ISSUER_MBR_ID").toString())
						|| "".equals(inBag.get("ISIN").toString())
						|| "".equals(inBag.get("TERTIP").toString()))
					ExceptionHandler.throwCSException("Giriş işlemi için Üye, ISIN ve Tertip bilgisi girilmiş olmalıdır!");
				spin.setServiceName(MksServiceEnum.BP44_SEC_DEMAT_SERIES_DISPATCHER);
				ServiceExecuter.executeInNewTx(spin);
			}
			else if (button.equals("IPTAL")) {
				boolean isSelected = false;
				for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
					if (inBag.get("TABLE", i, "SELECT").toString().equals("1")) {
						isSelected = true;
						spin.put("ISSUER_MBR_ID", inBag.get("TABLE", i, "MBR_ID").toString());
						spin.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
						spin.put("TERTIP", inBag.get("TABLE", i, "TERTIP").toString());
						spin.put("ORDER_INDEX", i + 1);
						spin.setServiceName(MksServiceEnum.BP44_SEC_DEMAT_SERIES_DISPATCHER);
						try {
							ServiceExecuter.executeInNewTx(spin);
						}
						catch (KSPException e) {
							errMsg.append(e.getMessage() + "\n");
						}

						if (errMsg.length() > 0) {
							ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
						}
					}
				}
				if (!isSelected)
					ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");
			}

			createSuccessScreenMessage(outBag, spin.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.BP44_GET_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_BP44_GET_ENTRIES)
 public static CSBag getEntries(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			String mbrId = inBag.get("MBR_ID").toString();
			String isin = inBag.get("ISIN").toString();
			String tertip = inBag.get("TERTIP").toString();
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select mem.mbrId,im.isin.isin, sde.tertip, sde.opStat, sde.objid from SecDematSeriesEntry sde, Member mem, IsinsMic im " +
							"where sde.isinMicOid = im.objid and sde.issuerMbrOid = mem.objid " +
							"and mem.mbrId=:mbrId and im.isin.isin like :isin and sde.tertip like :tertip and sde.opStat = 'A'");
			query.setParameter("mbrId", mbrId);
			if (!"".equals(isin))
				query.setParameter("isin", isin);
			else
				query.setParameter("isin", "%");
			if (!"".equals(tertip))
				query.setParameter("tertip", tertip);
			else
				query.setParameter("tertip", "%");
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] obj = (Object[]) list.get(i);
				outBag.put("TABLE", i, "MBR_ID", obj[0].toString());
				outBag.put("TABLE", i, "ISIN", obj[1].toString());
				outBag.put("TABLE", i, "TERTIP", obj[2].toString());
				outBag.put("TABLE", i, "OP_STAT", obj[3].toString());
				outBag.put("TABLE", i, "OBJID", obj[4].toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}
}
