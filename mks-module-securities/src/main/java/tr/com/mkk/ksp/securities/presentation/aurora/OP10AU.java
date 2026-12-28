/*
 * Created on 11.May.2004
 *
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.securities.internal.OpposeConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Oppose;

// import tr.com.mkk.ksp.securities.orm.Denomination;
/**
 * Oppose ekran sınıfı
 * 
 * @author toner
 * @author Özlem Ataş
 *
 */
public class OP10AU extends AuroraScreenUI {

	/**
	 * Oppose ekleme için çalışacak olan metod
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OP10_NEW_OPPPOSE)
 public static CSBag newOppose(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		SP spin = new SP();

		String purpose = "";
		try {

			outBag.put("HATA_VAR", "Y");
			String processType = inBag.get("OPPOSE_PROCESS_TYPE").toString();

			// Gelen mesajın amacı
			if (processType.equals(OpposeConstants.PROCESS_TYPE_GIRIS)) {
				validateNewOppose(inBag);
				purpose = OpposeConstants.OPPOSE_PURPOSE_NEW_OPPOSE;
			}
			else if (processType.equals(OpposeConstants.PROCESS_TYPE_DUZELTME)) {
				validateUpdateOppose(inBag);
				purpose = OpposeConstants.OPPOSE_PURPOSE_UPDATE_OPPOSE;
			}

			SP spout = createMessage(inBag, KSPConstants.OPPOSE, purpose);

			spin.putAll(spout);
			SPUtil.copyCSBagIntoSP(inBag, spin);

			String message = opposeProcess(spin);

			createScreenMessage(outBag, message);
		}
		catch (Exception e) {
			createScreenMessage(outBag, e.getMessage());
			handleException(e);
		}

		outBag.put("HATA_VAR", "N");
		return outBag;
	}

	/**
	 * İlgili işleme göre Oppose ekleme /güncelleme / iptal servisi çağırılır
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static String opposeProcess(SP spin) throws KSPException {

		String message = "";
		String processType = spin.get("OPPOSE_PROCESS_TYPE").toString();

		try {
			if (processType.equals(OpposeConstants.PROCESS_TYPE_GIRIS)) {
				spin.setServiceName(MksServiceEnum.OPPOSE_NEW_OPPOSE);

				SP spFindRefNo = ServiceExecuter.execute(spin);

				spin.put("OPPOSE_REF_NO", spFindRefNo.getAsString("REF_NO"));

				makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, "0", false);

				if (spFindRefNo.existsKey("REF_NO")) {
					message = "Mesajınız " + spin.getAsString("MESSAGE_ID") + " Mesaj Numarası ve " + spFindRefNo.getAsString("REF_NO")
							+ " Oppose Referans Numarasıyla Kaydedilmiştir.";
				}
				else {
					message = "Mesajınız " + spin.getAsString("MESSAGE_ID") + " Mesaj Numarasıyla Kaydedilmiştir.";
				}
			}
			else if (processType.equals(OpposeConstants.PROCESS_TYPE_DUZELTME)) {
				spin.setServiceName(MksServiceEnum.OPPOSE_UPDATE_OPPOSE);

				SP spFindRefNo = ServiceExecuter.execute(spin);
				spin.put("OPPOSE_REF_NO", spFindRefNo.getAsString("OPP_REF_NO"));

				makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, "0", false);

				message = "Mesajınız " + spin.getAsString("MESSAGE_ID") + " Mesaj Numarası ve " + spFindRefNo.getAsString("OPP_REF_NO")
						+ " Oppose Referans Numarasıyla Kaydedilmiştir.";

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return message;
	}

	/**
	 * Oppose güncelleme kontrolleri yapılır
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	private static void validateUpdateOppose(CSBag inBag) throws CSException {
		// Düzeltme işlemi için oppose referans numarası girilmesi mecburidir.
		if (inBag.get("OPPOSE_REF_NO") == null || inBag.get("OPPOSE_REF_NO").toString().equals(""))
			ExceptionHandler.throwCSException("Oppose referans numarası boş olamaz.");

		// Kaydetme işlemi için Ödeme yasağı tarihi girilmesi mecburidir.
		if (inBag.get("NOTIFICATION_DATE") == null || inBag.get("NOTIFICATION_DATE").toString().equals(""))
			ExceptionHandler.throwCSException("Ödeme yasağı tarihi boş olamaz.");

		// Kaydetme işlemi için Mahkeme Adı girilmesi mecburidir.
		else if (inBag.get("COURT_NAME") == null || inBag.get("COURT_NAME").toString().equals(""))
			ExceptionHandler.throwCSException("Mahkeme Adı boş olamaz.");

		// Kaydetme işlemi için Dosya No girilmesi mecburidir.
		else if (inBag.get("FILE_NO") == null || inBag.get("FILE_NO").toString().equals(""))
			ExceptionHandler.throwCSException("Dosya No boş olamaz.");

	}

	/**
	 * Ekleme ile ilgili kontroller yapılır
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	private static void validateNewOppose(CSBag inBag) throws CSException {
		try {
			// Kaydetme işlemi için hesap no girildiyse üye kodu tanımlı
			// olmalıdır uyarısı
			if (inBag.get("INV_ACC_ID") != null && !inBag.get("INV_ACC_ID").toString().equals("")) {
				if (inBag.get("MBR_ID") == null || inBag.get("MBR_ID").toString().equals("")) {
					ExceptionHandler.throwCSException("Hesap no girildiyse üye kodu tanımlı olmalıdır.");
				}
			}

			// Kaydetme işlemi için Ödeme yasağı tarihi girilmesi mecburidir.
			if (inBag.get("NOTIFICATION_DATE") == null || inBag.get("NOTIFICATION_DATE").toString().equals(""))
				ExceptionHandler.throwCSException("Ödeme yasağı tarihi boş olamaz.");

			// Kaydetme işlemi için Mahkeme Adı girilmesi mecburidir.
			else if (inBag.get("COURT_NAME") == null || inBag.get("COURT_NAME").toString().equals(""))
				ExceptionHandler.throwCSException("Mahkeme Adı boş olamaz.");

			// Kaydetme işlemi için Dosya No girilmesi mecburidir.
			else if (inBag.get("FILE_NO") == null || inBag.get("FILE_NO").toString().equals(""))
				ExceptionHandler.throwCSException("Dosya No boş olamaz.");

			// Kaydetme işlemi için ISIN girilmesi mecburidir.
			else if (inBag.get("ISIN") == null || inBag.get("ISIN").toString().equals(""))
				ExceptionHandler.throwCSException("ISIN boş olamaz.");

			else if (SecuritiesUtil._getIsin(inBag.get("ISIN").toString(), "") == null)
				ExceptionHandler.throwCSException(ErrorConstants.H001_errorCode + ": MIC Kodu + ISIN kodu, tanımlı olmalıdır.");

			// Kaydetme işlemi için Ek Tanım girilmesi mecburidir.
			else if (inBag.get("ADD_DEF_CODE") == null || inBag.get("ADD_DEF_CODE").toString().equals(""))
				ExceptionHandler.throwCSException("Ek Tanım boş olamaz.");

			else if (inBag.get("OP_TYPE") == null || inBag.get("OP_TYPE").toString().equals(""))
				ExceptionHandler.throwCSException("İşlem Durumu boş olamaz.");

			else if (SecuritiesUtil.getDefinedAddDef("", inBag.get("ADD_DEF_CODE").toString()) == null)
				ExceptionHandler.throwCSException(ErrorConstants.H014_errorCode + ": Ek Tanım Kodu tanımlı olmalıdır.");

			else if (inBag.getSize("KUPURLER") == 0)
				ExceptionHandler.throwCSException("Tablo boş olamaz.");

			boolean isSelected = false;
			for (int i = 0; i < inBag.getSize("KUPURLER"); i++) {
				if (inBag.get("KUPURLER", i, "CHECK").toString().equals("1") && !"".equals(inBag.get("KUPURLER", i, "FIRST_SERIAL_NO").toString())) {
					isSelected = true;
					break;
				}
				else
					continue;
			}
			if (!isSelected)
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçilmiş olmalıdır.");

			for (int i = 0; i < inBag.getSize("KUPURLER"); ++i) {
				if (inBag.get("KUPURLER", i, "FIRST_SERIAL_NO") == null || inBag.get("KUPURLER", i, "FIRST_SERIAL_NO").toString().equals("")
						|| inBag.get("KUPURLER", i, "FIRST_SERIAL_NO").toString().equals("0"))
					ExceptionHandler.throwCSException("Başlangıç Seri No boş veya sıfır olamaz.");

				if (inBag.get("KUPURLER", i, "LAST_SERIAL_NO") == null || inBag.get("KUPURLER", i, "LAST_SERIAL_NO").toString().equals("")
						|| inBag.get("KUPURLER", i, "LAST_SERIAL_NO").toString().equals("0"))
					ExceptionHandler.throwCSException("Bitiş Seri No boş veya sıfır olamaz.");

				if (new BigDecimal(inBag.get("KUPURLER", i, "LAST_SERIAL_NO").toString())
						.compareTo(new BigDecimal(inBag.get("KUPURLER", i, "FIRST_SERIAL_NO").toString())) == -1)
					ExceptionHandler.throwCSException("Bitiş Seri No başlangıç seri numarasından büyük veya eşit olmalıdır.");

				if (inBag.get("KUPURLER", i, "HAMILNAMIL") == null || inBag.get("KUPURLER", i, "HAMILNAMIL").toString().equals("")
						|| inBag.get("KUPURLER", i, "HAMILNAMIL").toString().equals("0"))
					ExceptionHandler.throwCSException("Hamiline / Nama boş olamaz.");

				if (inBag.get("KUPURLER", i, "KUPUR") == null || inBag.get("KUPURLER", i, "KUPUR").toString().equals("")
						|| inBag.get("KUPURLER", i, "KUPUR").toString().equals("0.000"))
					ExceptionHandler.throwCSException("Küpür boş veya sıfır olamaz.");

				if (inBag.get("KUPURLER", i, "KUPURADET") == null || inBag.get("KUPURLER", i, "KUPURADET").toString().equals("")
						|| inBag.get("KUPURLER", i, "KUPURADET").toString().equals("0"))
					ExceptionHandler.throwCSException("Küpür Adet boş veya sıfır olamaz.");

			}

			boolean kayit_var = false;
			for (int i = 0; i < inBag.getSize("KUPURLER"); ++i) {
				if (!inBag.get("KUPURLER", i, "TOPLAMADET").toString().equals("0")) {
					kayit_var = true;
				}
			}

			if (!kayit_var)
				ExceptionHandler.throwCSException("Tabloda tüm değerler sıfıra eşit.");
		}
		catch (Exception e) {
			handleException(e);
		}
	}

	/**
	 * Girilmiş Olan Referans Numarasına Bağlı Kayıtları Ekrana Getirmek için Yazılmış Bir Servistir.
	 * 
	 * @author toner
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OP_LIST_DENOM_RECORD, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_OP_LIST_DENOM_RECORD)
 public static CSBag listDenomRecord(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		SP tmpSP = new SP();
		try {
			session = HibernateUtil.getSession();
			if (inBag.get("MKK_OP_REF_NO") == null || inBag.get("MKK_OP_REF_NO").toString().equals("")) {
				ExceptionHandler.throwCSException(" Oppose referans numarası girilmeden sorgulanamaz..");
			}

			String opposeRefNo = inBag.get("MKK_OP_REF_NO").toString();

			Query<?> query = session.createQuery("select op " +
					"from Oppose as op " +
					"where op.opposeRefNo=:opposeRefNo ");
			query.setParameter("opposeRefNo", new BigDecimal(opposeRefNo));

			List list = query.list();
			for (int k = 0; k < list.size(); k++) {
				Oppose op = (Oppose) list.get(k);
				outBag.put("ORDER_TABLE", k, "OPP_REF_NO", op.getOpposeRefNo().toString());
				outBag.put("ORDER_TABLE", k, "FIRST_SERIAL_NO", op.getDenStartSerialNo().toString());
				outBag.put("ORDER_TABLE", k, "LAST_SERIAL_NO", op.getDenEndSerialNo().toString());
				outBag.put("ORDER_TABLE", k, "FORMATION", op.getDenSeries() == null ? "" : op.getDenSeries());
				outBag.put("ORDER_TABLE", k, "FORMATION_GROUP", op.getDenSeriesGroup() == null ? "" : op.getDenSeriesGroup());
				outBag.put("ORDER_TABLE", k, "HAMILNAMIL", op.getDenNomineeBearer());
				outBag.put("ORDER_TABLE", k, "KUPUR", op.getDenKupur().toString());
				outBag.put("ORDER_TABLE", k, "KUPURADET", op.getDenAmount().toString());
				outBag.put("ORDER_TABLE", k, "TOPLAMADET", op.getTotalAmount().toString());

				Currency curr = (Currency) CacheHelper.getCacheByOid(op.getDenCurrCodeOid(), Currency.class);

				if (curr == null)
					throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));

				outBag.put("ORDER_TABLE", k, "CURR_CODE", curr.getCurrencyCode());

				if (op.getNotificationDate() == null)
					outBag.put("DATE", "");
				else
					outBag.put("DATE", op.getNotificationDate());

				if (op.getCourtName() == null)
					outBag.put("COURT_NAME", "");
				else
					outBag.put("COURT_NAME", op.getCourtName());

				if (op.getFileNo() == null)
					outBag.put("FILE_NO", "");
				else
					outBag.put("FILE_NO", op.getFileNo());

				if (op.getMbrIdOid() == null)
					outBag.put("MBR_ID", "");
				else {
					tmpSP.clear();
					tmpSP.put("OID", op.getMbrIdOid());
					tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					SP spMbr = ServiceExecuter.execute(tmpSP);
					outBag.put("MEMBER_ID", spMbr.getAsString("MBR_ID"));
				}

				if (op.getInvAccIdOid() == null)
					outBag.put("INV_ACCOUNT", "");
				else {
					tmpSP.clear();
					tmpSP.put("OID", op.getInvAccIdOid());
					tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					SP spMbr = ServiceExecuter.execute(tmpSP);
					outBag.put("INV_ACCOUNT", spMbr.getAsString("ACC_NO"));
				}
				outBag.put("ISIN", op.getIsinOid().toString());

				if (op.getIsinOid() == null)
					outBag.put("ISIN", "");
				else {
					tmpSP.clear();
					tmpSP.put("ISIN_OID", op.getIsinOid());
					tmpSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
					SP spMbr = ServiceExecuter.execute(tmpSP);
					outBag.put("ISIN", spMbr.getAsString("ISIN"));
				}
				outBag.put("ADD_DEF_CODE", op.getAddDefOid().toString());
				if (op.getAddDefOid() == null)
					outBag.put("ADD_DEF_CODE", "");
				else {
					tmpSP.clear();
					tmpSP.put("ADD_DEF_OID", op.getAddDefOid());
					tmpSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
					SP spMbr = ServiceExecuter.execute(tmpSP);
					outBag.put("ADD_DEF_CODE", spMbr.getAsString("ADD_DEF_CODE"));
				}
				if (null != op.getSecStat())
					outBag.put("SEC_STAT", op.getSecStat());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * refno ya göre Oppose bilgisi bulunur
	 * 
	 * @author toner
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OP_GET_OPPOSE_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_OP_GET_OPPOSE_INFO)
 public static CSBag getOpposeInfoByRefNo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			if (inBag.get("OPPOSE_REF_NO") == null || inBag.get("OPPOSE_REF_NO").toString().equals("")) {
				ExceptionHandler.throwCSException("");
			}
			Query<?> query = session.createQuery("select op from Oppose as op " +
					"where op.opposeRefNo=:opposeRefNo");
			query.setParameter("opposeRefNo", inBag.get("OPPOSE_REF_NO").toString());
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Oppose op = (Oppose) list.get(i);
				outBag.put("NOTIFICATION_DATE", op.getNotificationDate());
				outBag.put("COURT_NAME", op.getCourtName());
				outBag.put("FILE_NO", op.getFileNo());

				SP memberSP = new SP();
				if (op.getMbrIdOid() == null || op.getMbrIdOid().equals("")) {
					outBag.put("INST_CODE", "");
				}
				else {
					memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					memberSP.put("OID", op.getMbrIdOid());
					memberSP = ServiceExecuter.execute(memberSP);
					if (memberSP.isEmpty()) {
						outBag.put("INST_CODE", "");
					}
					else {
						outBag.put("INST_CODE", memberSP.getAsString("MBR_ID"));
					}
				}

				if (op.getInvAccIdOid() == null || op.getInvAccIdOid().equals("")) {
					outBag.put("ACCOUNT_NO", "");
				}
				else {
					SP accountSP = new SP();
					accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					accountSP.put("OID", op.getInvAccIdOid());
					accountSP = ServiceExecuter.execute(accountSP);
					if (accountSP.isEmpty()) {
						outBag.put("ACCOUNT_NO", "");
					}
					else {
						outBag.put("ACCOUNT_NO", accountSP.getAsString("ACC_NO"));
					}
				}
				SP isinSP = new SP();
				isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
				isinSP.put("ISIN_OID", op.getIsinOid());

				isinSP = ServiceExecuter.execute(isinSP);

				if (isinSP.isEmpty()) {
					outBag.put("ISIN", "");
				}
				else {
					outBag.put("ISIN", isinSP.getAsString("ISIN"));
				}
				SP addDefSP = new SP();
				addDefSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				addDefSP.put("ADD_DEF_OID", op.getAddDefOid());
				addDefSP = ServiceExecuter.execute(addDefSP);

				if (addDefSP.isEmpty()) {
					outBag.put("EK_TANIM", "");
				}
				else {
					outBag.put("EK_TANIM", addDefSP.getAsString("ADD_DEF_CODE"));
				}
				if (null != op.getSecStat())
					outBag.put("SEC_STAT", op.getSecStat());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * Girilmiş Olan Referans Numarasına Bağlı Kayıtları Ekrana Getirmek için Yazılmış Bir Servistir.
	 * 
	 * @author toner
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.OP10_LIST_DEN_BY_ISIN, messagePurpose = AuroraPurposeEnum.PURPOSE_OP10_LIST_DEN_BY_ISIN)
 public static CSBag listDenomRecordByIsin(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		SP tmpSP = new SP();
		SP isinSP = new SP();
		try {
			session = HibernateUtil.getSession();
			if (inBag.get("ISIN") == null || inBag.get("ISIN").toString().equals("")) {
				ExceptionHandler.throwCSException(" ISIN girilmeden sorgulanamaz..");
			}
			isinSP.put("ISIN", inBag.get("ISIN").toString());
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP = ServiceExecuter.execute(isinSP);

			Query<?> query = session.createQuery("select op " +
					"from Oppose as op " +
					"where " +
					"op.isinOid=:isinOid");

			query.setParameter("isinOid", isinSP.get("ISIN_OID").toString());

			List list = query.list();
			int index = 0;
			for (int k = 0; k < list.size(); k++) {
				Oppose op = (Oppose) list.get(k);

				tmpSP.put("OPPOSE_OID", op.getObjid());
				tmpSP.setServiceName(MksServiceEnum.SECURITIES_GET_DENOMINATION);
				SP spDen = ServiceExecuter.execute(tmpSP);

				for (int i = 0; i < spDen.getSize("LIST"); i++) {
					outBag.put("ORDER_TABLE", index, "OPP_REF_NO", op.getOpposeRefNo().toString());
					outBag.put("ORDER_TABLE", index, "FIRST_SERIAL_NO", spDen.getAsString("LIST", i, "START_SERIALNO"));
					outBag.put("ORDER_TABLE", index, "LAST_SERIAL_NO", spDen.getAsString("LIST", i, "END_SERIALNO"));
					outBag.put("ORDER_TABLE", index, "FORMATION", spDen.getAsString("LIST", i, "SERIES"));
					outBag.put("ORDER_TABLE", index, "FORMATION_GROUP", spDen.getAsString("LIST", i, "SERIES_GROUP"));
					outBag.put("ORDER_TABLE", index, "HAMILNAMIL", spDen.getAsString("LIST", i, "NOMINEE_BEARER"));
					outBag.put("ORDER_TABLE", index, "KUPUR", spDen.getAsString("LIST", i, "KUPUR"));
					outBag.put("ORDER_TABLE", index, "KUPURADET", spDen.getAsString("LIST", i, "AMOUNT"));
					outBag.put("ORDER_TABLE", index, "TOPLAMADET",
							new BigDecimal(spDen.getAsString("LIST", i, "KUPUR")).multiply(spDen.get("LIST", i, "AMOUNT").toBigDecimal()).toString());
					outBag.put("ORDER_TABLE", index, "DENOMINATION_OID", spDen.getAsString("LIST", i, "DENOMINATION_ID_OID"));
					index++;
				}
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
