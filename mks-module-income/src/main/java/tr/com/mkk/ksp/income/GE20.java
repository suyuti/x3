/*
 * Created on Jul 26, 2004
 *
 */
package tr.com.mkk.ksp.income;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeConstants;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeSegDetail;
import tr.com.mkk.ksp.income.orm.IncomeSegDetailEntry;
import tr.com.mkk.ksp.income.orm.IncomeSegment;
import tr.com.mkk.ksp.income.orm.IncomeSegmentEntry;

/**
 * Gelir Dilimleri Bakımı
 * 
 * @author toner
 *
 */
@Component(name = MksComponent.Income)
public class GE20 {
	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP saveSegment(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String segmentCode = spIn.getAsString("SEGMENT_CODE");
			String segmentDesc = spIn.getAsString("SEGMENT_DESC");

			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", spIn.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));
			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin işlemi yapmaya yetkisi yoktur");
			}

			// i. “Dilim kodu” + “Seviye Sıra No” tanımlı olmaMAlıdır. Hata kodu
			// = “GE016”
			if (IncomeUtil.isSegmentExist(segmentCode) == true)
				throw new KSPException(ErrorConstants.GE016_errorCode, "Dilim kodu” + Seviye Sıra No tanımlı olmaMAlıdır. ");

			if (IncomeUtil.isSegmentEntryExist(segmentCode))
				throw new KSPException(ErrorConstants.GE064_errorCode, " Aynı kayda ait giriş durumunda bekleyen kayıt bulunmamalıdır");
			int rowCount = spIn.getSize("SEGMENT_TABLE");
			if (rowCount == 0)
				throw new KSPException(ErrorConstants.GE031_errorCode, "Dilim aralıgı tanımlanmadan dilim kodu tanımlanamaz. ");

			IncomeSegmentEntry incomeSegment = new IncomeSegmentEntry();
			incomeSegment.setSegmentCode(segmentCode);
			incomeSegment.setSegmentDesc(segmentDesc);
			incomeSegment.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			incomeSegment.setCurrCodeOid(IncomeUtil.getCurrOid(spIn.getAsString("CURR_CODE")));
			incomeSegment.setOpStat(IncomeConstants.OP_STAT_FIRST_ENTRY);
			incomeSegment.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			
			EntityUtil.saveOrUpdateEntity(incomeSegment);
			
			session.flush();

			for (int i = 0; i < rowCount; i++) {
				BigDecimal incomeRatio = spIn.get("SEGMENT_TABLE", i, "INCOME_RATIO").toBigDecimal();
				BigDecimal incomeAmount = spIn.get("SEGMENT_TABLE", i, "INCOME_VALUE").toBigDecimal();

				// Negatif Değer Kontrolü
				if (spIn.get("SEGMENT_TABLE", i, "START_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (spIn.get("SEGMENT_TABLE", i, "END_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (spIn.get("SEGMENT_TABLE", i, "INCOME_RATIO").toBigDecimal().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (spIn.get("SEGMENT_TABLE", i, "INCOME_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (spIn.get("SEGMENT_TABLE", i, "SEG_ADD_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (spIn.get("SEGMENT_TABLE", i, "SEG_MIN_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (spIn.get("SEGMENT_TABLE", i, "SEG_MAX_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");

				// max >= min olabilir.
				if (spIn.get("SEGMENT_TABLE", i, "SEG_MAX_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) == 1)
					if (spIn.get("SEGMENT_TABLE", i, "SEG_MAX_VALUE").toBigDecimal()
							.compareTo(spIn.get("SEGMENT_TABLE", i, "SEG_MIN_VALUE").toBigDecimal()) == -1)
						throw new KSPException(ErrorConstants.GE030_errorCode,
								"Aynı dilim aralığındaki maximum tutar, minimum tutardan büyük eşit olmalıdır ");

				// ii.“Gelir Oranı” veya “Gelir Tutarı” alanlarından sadece
				// birisi sıfırdan büyük olmalıdır. Hata kodu = “GE017”
				if (((incomeRatio.multiply(incomeAmount)).compareTo(new BigDecimal(0)) != 0)) // ||
																								// ((incomeRatio.add(incomeAmount)).compareTo(new
																								// BigDecimal(0))==0))
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");

				// iii. Başlangıç değeri bitiş değerinden küçük olmalıdır. Hata
				// kodu = “GE024”
				if (spIn.get("SEGMENT_TABLE", i, "END_VALUE").toBigDecimal()
						.compareTo(spIn.get("SEGMENT_TABLE", i, "START_VALUE").toBigDecimal()) == -1) {
					throw new KSPException(ErrorConstants.GE024_errorCode, "Başlangıç değeri bitiş değerinden küçük olmalıdır ");
				}
				// iv. Seviye sıra no 1 değil ise başlangıç değeri bir önceki
				// seviyenin bitiş değerine eşit olarak tanımlanmalıdır. Hata
				// kodu =“GE018”
				if (i > 0 && spIn.get("SEGMENT_TABLE", i, "START_VALUE").toBigDecimal()
						.compareTo(spIn.get("SEGMENT_TABLE", i - 1, "END_VALUE").toBigDecimal()) != 0)
					throw new KSPException(ErrorConstants.GE018_errorCode,
							"Seviye sıra no 1 değil ise başlangıç değeri bir önceki seviyenin bitiş değerinden +1 büyük olarak tanımlanmalıdır ");

				//
				if (i == 0 && spIn.get("SEGMENT_TABLE", i, "START_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) != 0)
					throw new KSPException(ErrorConstants.GE032_errorCode, "Dilim aralıgının ilk satırındaki başlangıç değeri 0 olmalıdır. ");

				//
				if (i == (rowCount - 1)
						&& spIn.get("SEGMENT_TABLE", i, "END_VALUE").toBigDecimal().compareTo(new BigDecimal("99999999999999999999")) != 0)
					throw new KSPException(ErrorConstants.GE033_errorCode,
							"Dilim aralıgının son dilim aralığının bitiş değeri 99999999999999999999 olmalıdır. ");

				if (spIn.get("SEGMENT_TABLE", i, "INCOME_RATIO").toBigDecimal().compareTo(new BigDecimal("1")) != -1)
					throw new KSPException(ErrorConstants.GE034_errorCode, "Gelir oranı 1 den küçük olmalıdır ");

				IncomeSegDetailEntry incomeSegDetail = new IncomeSegDetailEntry();
				incomeSegDetail.setIncomeSegOid(incomeSegment.getObjid());
				incomeSegDetail.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				incomeSegDetail.setStartValue(spIn.get("SEGMENT_TABLE", i, "START_VALUE").toBigDecimal());
				incomeSegDetail.setEndValue(spIn.get("SEGMENT_TABLE", i, "END_VALUE").toBigDecimal());
				incomeSegDetail.setIncRatio(incomeRatio);
				incomeSegDetail.setIncAmount(incomeAmount);
				incomeSegDetail.setSegAddAmount(spIn.get("SEGMENT_TABLE", i, "SEG_ADD_VALUE").toBigDecimal());
				incomeSegDetail.setMinValue(spIn.get("SEGMENT_TABLE", i, "SEG_MIN_VALUE").toBigDecimal());
				incomeSegDetail.setMaxAmount(spIn.get("SEGMENT_TABLE", i, "SEG_MAX_VALUE").toBigDecimal());
				incomeSegDetail.setLevelIndex(new BigDecimal(i + 1));
				
				EntityUtil.saveOrUpdateEntity(incomeSegDetail);
				
				session.flush();
			}
			
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP updateSegment(SP spIn) throws KSPException {
		SP spOut = new SP();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String segmentOid = spIn.getAsString("SEGMENT_OID");
			String segmentCode = spIn.getAsString("SEGMENT_CODE");

			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", spIn.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));
			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin işlemi yapmaya yetkisi yoktur");
			}
			if (IncomeUtil.isSegmentEntryExist(segmentCode))
				throw new KSPException(ErrorConstants.GE064_errorCode, " Aynı kayda ait giriş durumunda bekleyen kayıt bulunmamalıdır");

			if (IncomeUtil.isSegmentExist(segmentCode) == false)
				throw new KSPException(ErrorConstants.GE019_errorCode, "Dilim kodu” + Seviye Sıra No tanımlı olmalıdır. ");

			if (IncomeUtil.isSegmentUsedInIncomeAccCalc(segmentOid) == true)
				throw new KSPException(ErrorConstants.GE029_errorCode, "Dilim kodu herhangi bir hesaplama işlemine bağlı olmamalıdır ");

			int rowCount = spIn.getSize("SEGMENT_TABLE");
			if (rowCount == 0)
				throw new KSPException(ErrorConstants.GE031_errorCode, "Dilim aralıgı tanımlanmadan dilim kodu tanımlanamaz. ");
			IncomeSegmentEntry incomeSegment = new IncomeSegmentEntry();
			incomeSegment.setSegmentCode(spIn.getAsString("SEGMENT_CODE"));
			incomeSegment.setSegmentDesc(spIn.getAsString("SEGMENT_DESC"));
			incomeSegment.setCurrCodeOid(IncomeUtil.getCurrOid(spIn.getAsString("CURR_CODE")));
			incomeSegment.setRelEntryOid(segmentOid);
			incomeSegment.setOpStat(IncomeConstants.OP_STAT_UPDATE_ENTRY);
			incomeSegment.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));

			EntityUtil.saveOrUpdateEntity(incomeSegment);

			for (int i = 0; i < rowCount; i++) {
				BigDecimal incomeRatio = spIn.get("SEGMENT_TABLE", i, "INCOME_RATIO").toBigDecimal();
				BigDecimal incomeAmount = spIn.get("SEGMENT_TABLE", i, "INCOME_VALUE").toBigDecimal();

				// Negatif Değer Kontrolü
				if (spIn.get("SEGMENT_TABLE", i, "START_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (spIn.get("SEGMENT_TABLE", i, "END_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (spIn.get("SEGMENT_TABLE", i, "INCOME_RATIO").toBigDecimal().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (spIn.get("SEGMENT_TABLE", i, "INCOME_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (spIn.get("SEGMENT_TABLE", i, "SEG_ADD_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (spIn.get("SEGMENT_TABLE", i, "SEG_MIN_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (spIn.get("SEGMENT_TABLE", i, "SEG_MAX_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");

				// max >= min olabilir.
				if (spIn.get("SEGMENT_TABLE", i, "SEG_MAX_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) == 1)
					if (spIn.get("SEGMENT_TABLE", i, "SEG_MAX_VALUE").toBigDecimal()
							.compareTo(spIn.get("SEGMENT_TABLE", i, "SEG_MIN_VALUE").toBigDecimal()) == -1)
						throw new KSPException(ErrorConstants.GE030_errorCode,
								"Aynı dilim aralığındaki maximum tutar, minimum tutardan büyük eşit olmalıdır ");

				// ii.“Gelir Oranı” veya “Gelir Tutarı” alanlarından sadece
				// birisi sıfırdan büyük olmalıdır. Hata kodu = “GE017”
				if (((incomeRatio.multiply(incomeAmount)).compareTo(new BigDecimal(0)) != 0)) // ||
																								// ((incomeRatio.add(incomeAmount)).compareTo(new
																								// BigDecimal(0))==0))
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");

				// iii. Başlangıç değeri bitiş değerinden küçük olmalıdır. Hata
				// kodu = “GE024”
				if (spIn.get("SEGMENT_TABLE", i, "END_VALUE").toBigDecimal()
						.compareTo(spIn.get("SEGMENT_TABLE", i, "START_VALUE").toBigDecimal()) == -1) {
					throw new KSPException(ErrorConstants.GE024_errorCode, "Başlangıç değeri bitiş değerinden küçük olmalıdır ");
				}
				// iv. Seviye sıra no 1 değil ise başlangıç değeri bir önceki
				// seviyenin bitiş değerine eşit olarak tanımlanmalıdır. Hata
				// kodu =“GE018”
				if (i > 0 && spIn.get("SEGMENT_TABLE", i, "START_VALUE").toBigDecimal()
						.compareTo(spIn.get("SEGMENT_TABLE", i - 1, "END_VALUE").toBigDecimal()) != 0)
					throw new KSPException(ErrorConstants.GE018_errorCode,
							"Seviye sıra no 1 değil ise başlangıç değeri bir önceki seviyenin bitiş değerinden +1 büyük olarak tanımlanmalıdır ");
				//
				if (i == 0 && spIn.get("SEGMENT_TABLE", i, "START_VALUE").toBigDecimal().compareTo(new BigDecimal("0")) != 0)
					throw new KSPException(ErrorConstants.GE032_errorCode, "Dilim aralıgının ilk satırındaki başlangıç değeri 0 olmalıdır. ");

				//
				if (i == (rowCount - 1)
						&& spIn.get("SEGMENT_TABLE", i, "END_VALUE").toBigDecimal().compareTo(new BigDecimal("99999999999999999999")) != 0)
					throw new KSPException(ErrorConstants.GE033_errorCode, "Dilim aralıgının ilk satırındaki başlangıç değeri 0 olmalıdır. ");

				if (spIn.get("SEGMENT_TABLE", i, "INCOME_RATIO").toBigDecimal().compareTo(new BigDecimal("1")) != -1)
					throw new KSPException(ErrorConstants.GE034_errorCode, "Gelir oranı 1 den küçük olmalıdır ");

				IncomeSegDetailEntry incomeSegDetail = new IncomeSegDetailEntry();
				incomeSegDetail.setIncomeSegOid(incomeSegment.getObjid());
				incomeSegDetail.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				incomeSegDetail.setStartValue(spIn.get("SEGMENT_TABLE", i, "START_VALUE").toBigDecimal());
				incomeSegDetail.setEndValue(spIn.get("SEGMENT_TABLE", i, "END_VALUE").toBigDecimal());
				incomeSegDetail.setIncRatio(incomeRatio);
				incomeSegDetail.setIncAmount(incomeAmount);
				incomeSegDetail.setSegAddAmount(spIn.get("SEGMENT_TABLE", i, "SEG_ADD_VALUE").toBigDecimal());
				incomeSegDetail.setMinValue(spIn.get("SEGMENT_TABLE", i, "SEG_MIN_VALUE").toBigDecimal());
				incomeSegDetail.setMaxAmount(spIn.get("SEGMENT_TABLE", i, "SEG_MAX_VALUE").toBigDecimal());
				incomeSegDetail.setLevelIndex(new BigDecimal(i + 1));
				
				EntityUtil.saveOrUpdateEntity(incomeSegDetail);
			}

			session.flush();
			
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP deleteSegment(SP spIn) throws KSPException {
		IncomeSegDetail isdBefore = null;
		SP spOut = new SP();
		Iterator it = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String segmentOid = spIn.getAsString("SEGMENT_OID");
			String segmentCode = spIn.getAsString("SEGMENT_CODE");
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", spIn.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));
			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin işlemi yapmaya yetkisi yoktur");
			}
			if (IncomeUtil.isSegmentEntryExist(segmentCode))
				throw new KSPException(ErrorConstants.GE064_errorCode, " Aynı kayda ait giriş durumunda bekleyen kayıt bulunmamalıdır");

			// i. “Gelir dilim kodu” tanımlı olmalıdır. Hata kodu = ”GE020”
			if (IncomeUtil.isSegmentExist(segmentCode) == false)
				throw new KSPException(ErrorConstants.GE020_errorCode, "Gelir dilim kodu tanımlı olmalıdır ");

			// iii. Dilim kodu herhangi bir gelir tanımına bağlı olmamalıdır.
			// Hata kodu = “GE025”
			if (IncomeUtil.isSegmentUsedInIncomeDef(segmentOid) == true)
				throw new KSPException(ErrorConstants.GE025_errorCode, "Dilim kodu herhangi bir gelir tanımına bağlı olmamalıdır ");

			// iv. Dilim kodu herhangi bir gelir hesaplama işlemine bağlı
			// olmamalıdır. Hata kodu = “GE029”
			if (IncomeUtil.isSegmentUsedInIncomeAccCalc(segmentOid) == true)
				throw new KSPException(ErrorConstants.GE029_errorCode, "Dilim kodu herhangi bir hesaplama işlemine bağlı olmamalıdır ");

			IncomeSegment incomeSegment = session.get(IncomeSegment.class, segmentOid);

			IncomeSegmentEntry newIncomeSegment = new IncomeSegmentEntry();
			newIncomeSegment.setRelEntryOid(segmentOid);
			newIncomeSegment.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			newIncomeSegment.setSegmentCode(segmentCode);
			newIncomeSegment.setSegmentDesc(incomeSegment.getSegmentDesc());
			newIncomeSegment.setCurrCodeOid(incomeSegment.getCurrCodeOid());
			newIncomeSegment.setOpStat(IncomeConstants.OP_STAT_DELETE_ENTRY);
			
			EntityUtil.saveOrUpdateEntity(newIncomeSegment);

			Query<?> query = session.createQuery("select isd from IncomeSegDetail as isd where isd.incomeSegOid=:incomeSegOid");
			query.setParameter("incomeSegOid", segmentOid);
			it = query.iterate();
			while (it.hasNext()) {
				isdBefore = (IncomeSegDetail) it.next();
				IncomeSegDetailEntry isde = new IncomeSegDetailEntry();
				isde.setEndValue(isdBefore.getEndValue());
				isde.setIncAmount(isdBefore.getIncomeAmount());
				isde.setIncomeSegOid(newIncomeSegment.getObjid());
				isde.setIncRatio(isdBefore.getIncomeRatio());
				isde.setLevelIndex(isdBefore.getLevelIndex());
				isde.setMaxAmount(isdBefore.getMaxAmount());
				isde.setMinValue(isdBefore.getMinAmount());
				isde.setSegAddAmount(isdBefore.getSegAddAmount());
				isde.setStartValue(isdBefore.getStartValue());
				
				EntityUtil.saveOrUpdateEntity(isde);
			}

			session.flush();
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.INCOME_RETURN_INCOME_SEGMENT_LIST_BY_CURR_CODE_OID)
	public SP returnIncomeSegmentListByCurrCodeOid(SP spIn) throws Exception {

		SP spOut = new SP();
		Session session = null;
		try {

			String sqlStr = "select incseg " +
					"from IncomeSegment as incseg, Currency curr " +
					"where incseg.currCodeOid=curr.objid" +
					" and curr.currencyCode=:currCode";
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("currCode", spIn.getAsString("CURR_CODE"));

			Iterator it = query.iterate();
			int row = 0;
			while (it.hasNext()) {
				IncomeSegmentEntry incomeSegment = (IncomeSegmentEntry) it.next();
				spOut.put("CORE_DATA", row, "CURR_CODE_OID", incomeSegment.getCurrCodeOid());
				row++;
			}

			HibernateUtil.closeIterator(it);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

}