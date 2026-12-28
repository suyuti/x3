/*
 * Created on Jul 26, 2004
 *
 */
package tr.com.mkk.ksp.income;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeConstants;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeDef;
import tr.com.mkk.ksp.income.orm.IncomeDefEntry;
import tr.com.mkk.ksp.income.orm.IncomeSegDetail;
import tr.com.mkk.ksp.income.orm.IncomeSegDetailEntry;
import tr.com.mkk.ksp.income.orm.IncomeSegment;
import tr.com.mkk.ksp.income.orm.IncomeSegmentEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Gelir Dilimleri Bakımı Onay/Iptal
 * 
 * @author aaytar
 *
 */
@Component(name = MksComponent.Income)
public class GE21 {
	/**
	 * INCOME_APPROVE_SEGMENT_PROCESS
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_APPROVE_SEGMENT_PROCESS)
	public SP approveSegment(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String segEntryOid = spIn.getAsString("SEGMENT_OID");
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", spIn.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));
			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) 
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin işlemi yapmaya yetkisi yoktur");
			
			IncomeSegmentEntry incomeSegmentEntry = IncomeUtil.getIncSegmentEntry(segEntryOid);
			if (incomeSegmentEntry == null)
				throw new KSPException(ErrorConstants.GE065_errorCode, "Onaylanacak/iptal edilecek kayıt giriş durumunda olmalıdır.");
			if (!(StringUtils.equals(incomeSegmentEntry.getOpStat(), IncomeConstants.OP_STAT_FIRST_ENTRY)
					|| StringUtils.equals(incomeSegmentEntry.getOpStat(), IncomeConstants.OP_STAT_UPDATE_ENTRY)
					|| StringUtils.equals(incomeSegmentEntry.getOpStat(), IncomeConstants.OP_STAT_DELETE_ENTRY)))
				throw new KSPException(ErrorConstants.GE065_errorCode, "Onaylanacak/iptal edilecek kayıt giriş durumunda olmalıdır.");

			if (StringUtils.equals(spIn.getAsString("PROCESS"), IncomeConstants.OP_STAT_FIRST_ENTRY)) {
				if (IncomeUtil.isSegmentExist(incomeSegmentEntry.getSegmentCode()) == true)
					throw new KSPException(ErrorConstants.GE016_errorCode, "Dilim kodu” + Seviye Sıra No tanımlı olmaMAlıdır. ");
				IncomeSegment incomeSegment = new IncomeSegment();

				incomeSegment.setSegmentCode(incomeSegmentEntry.getSegmentCode());
				incomeSegment.setSegmentDesc(incomeSegmentEntry.getSegmentDesc());
				incomeSegment.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				incomeSegment.setCurrCodeOid(incomeSegmentEntry.getCurrCodeOid());
				session.save(incomeSegment);
				validateAndSaveIncomeDetail(segEntryOid, incomeSegment.getObjid());
				incomeSegmentEntry.setOpStat(IncomeConstants.OP_STAT_APROVE);
				incomeSegmentEntry.setAppMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				session.update(incomeSegmentEntry);
				session.flush();
			}
			else if (StringUtils.equals(spIn.getAsString("PROCESS"), IncomeConstants.OP_STAT_UPDATE_ENTRY)) {
				IncomeSegment incomeSegment = session.get(IncomeSegment.class, incomeSegmentEntry.getRelEntryOid());

				if (IncomeUtil.isSegmentExist(incomeSegmentEntry.getSegmentCode()) == false)
					throw new KSPException(ErrorConstants.GE019_errorCode, "Dilim kodu” + Seviye Sıra No tanımlı olmalıdır. ");

				if (IncomeUtil.isSegmentUsedInIncomeAccCalc(incomeSegmentEntry.getObjid()) == true)
					throw new KSPException(ErrorConstants.GE029_errorCode, "Dilim kodu herhangi bir hesaplama işlemine bağlı olmamalıdır ");

				IncomeSegment incomeSegmentNew = new IncomeSegment();
				incomeSegmentNew.setSegmentCode(incomeSegmentEntry.getSegmentCode());
				incomeSegmentNew.setSegmentDesc(incomeSegmentEntry.getSegmentDesc());
				incomeSegmentNew.setCurrCodeOid(incomeSegmentEntry.getCurrCodeOid());
				session.save(incomeSegmentNew);
				
				List<IncomeDef> incomeDefList = getIncomeDefWithIncomeSegmentOid(incomeSegment.getObjid());
				int index = incomeDefList.size();
				if (CollectionUtils.isNotEmpty(incomeDefList)) {
					createNewIncomeDefEntry(incomeDefList, incomeSegment.getObjid(), incomeSegmentNew.getObjid(), spIn.getAsString("MESSAGE_OID"));
					updateIncomeDefWithNewSegmentOid(incomeDefList, incomeSegmentNew.getObjid(), spIn.getAsString("MESSAGE_OID"));
				}
				
				Query<?> query = session.createQuery("select isd from IncomeSegDetail as isd where isd.incomeSegOid=:incomeSegOid");
				query.setParameter("incomeSegOid", incomeSegment.getObjid());
				Iterator it = query.iterate();

				while (it.hasNext()) {
					IncomeSegDetail isd = (IncomeSegDetail) it.next();
					isd.setRecordStatus(KSPConstants.STATUS_DELETED);
					
					EntityUtil.saveOrUpdateEntity(isd);
				}
				validateAndSaveIncomeDetail(segEntryOid, incomeSegmentNew.getObjid());
				incomeSegmentEntry.setOpStat(IncomeConstants.OP_STAT_APROVE);
				incomeSegmentEntry.setAppMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				incomeSegment.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(incomeSegment);
				session.update(incomeSegmentEntry);
				session.flush();
			}
			else if (StringUtils.equals(spIn.getAsString("PROCESS"), IncomeConstants.OP_STAT_DELETE_ENTRY)) {
				IncomeSegment incomeSegment = session.get(IncomeSegment.class, incomeSegmentEntry.getRelEntryOid());
				String segmentOid = incomeSegment.getObjid();
				String segmentCode = incomeSegment.getSegmentCode();

				if (IncomeUtil.isSegmentExist(segmentCode) == false)
					throw new KSPException(ErrorConstants.GE020_errorCode, "Gelir dilim kodu tanımlı olmalıdır ");

				if (IncomeUtil.isSegmentUsedInIncomeDef(segmentOid) == true)
					throw new KSPException(ErrorConstants.GE025_errorCode, "Dilim kodu herhangi bir gelir tanımına bağlı olmamalıdır ");

				if (IncomeUtil.isSegmentUsedInIncomeAccCalc(segmentOid) == true)
					throw new KSPException(ErrorConstants.GE029_errorCode, "Dilim kodu herhangi bir hesaplama işlemine bağlı olmamalıdır ");

				Query<?> query = session.createQuery("select isd from IncomeSegDetail as isd where isd.incomeSegOid=:incomeSegOid");
				query.setParameter("incomeSegOid", segmentOid);
				Iterator it = query.iterate();

				while (it.hasNext()) {
					IncomeSegDetail isd = (IncomeSegDetail) it.next();
					isd.setRecordStatus(KSPConstants.STATUS_DELETED);
					
					EntityUtil.saveOrUpdateEntity(isd);
				}
				incomeSegment.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(incomeSegment);
				incomeSegmentEntry.setOpStat(IncomeConstants.OP_STAT_APROVE_DELETE_ENTRY);
				incomeSegmentEntry.setAppMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				session.update(incomeSegmentEntry);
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
	public static void validateAndSaveIncomeDetail(String segEntryOid, String incSegOid) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			List detailList = IncomeUtil.getIncSegDetailEntry(segEntryOid);
			if (detailList.size() == 0)
				throw new KSPException(ErrorConstants.GE031_errorCode, "Dilim aralıgı tanımlanmadan dilim kodu tanımlanamaz. ");

			for (int i = 0; i < detailList.size(); i++) {

				IncomeSegDetailEntry incomeSegDetailEntry = (IncomeSegDetailEntry) detailList.get(i);
				BigDecimal incomeRatio = incomeSegDetailEntry.getIncRatio();
				BigDecimal incomeAmount = incomeSegDetailEntry.getIncAmount();

				// Negatif Değer Kontrolü
				if (incomeSegDetailEntry.getStartValue().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (incomeSegDetailEntry.getEndValue().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (incomeRatio.compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (incomeAmount.compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (incomeSegDetailEntry.getSegAddAmount().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (incomeSegDetailEntry.getMinValue().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");
				if (incomeSegDetailEntry.getMaxAmount().compareTo(new BigDecimal("0")) == -1)
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");

				if (incomeSegDetailEntry.getMaxAmount().compareTo(new BigDecimal("0")) == 1)
					if (incomeSegDetailEntry.getMaxAmount().compareTo(incomeSegDetailEntry.getMinValue()) == -1)
						throw new KSPException(ErrorConstants.GE030_errorCode,
								"Aynı dilim aralığındaki maximum tutar, minimum tutardan büyük eşit olmalıdır ");

				if (((incomeRatio.multiply(incomeAmount)).compareTo(new BigDecimal(0)) != 0))
					throw new KSPException(ErrorConstants.GE017_errorCode,
							"Gelir Oranı veya Gelir Tutarı alanlarından sadece birisi sıfırdan büyük olmalıdır ");

				if (incomeSegDetailEntry.getEndValue().compareTo(incomeSegDetailEntry.getStartValue()) == -1) {
					throw new KSPException(ErrorConstants.GE024_errorCode, "Başlangıç değeri bitiş değerinden küçük olmalıdır ");
				}
				if (i > 0) {
					IncomeSegDetailEntry incSegDetailEntryControl = (IncomeSegDetailEntry) detailList.get(i - 1);
					if (incomeSegDetailEntry.getStartValue().compareTo(incSegDetailEntryControl.getEndValue()) != 0)
						throw new KSPException(ErrorConstants.GE018_errorCode,
								"Seviye sıra no 1 değil ise başlangıç değeri bir önceki seviyenin bitiş değerinden +1 büyük olarak tanımlanmalıdır ");
				}
				if (i == 0 && incomeSegDetailEntry.getStartValue().compareTo(new BigDecimal("0")) != 0)
					throw new KSPException(ErrorConstants.GE032_errorCode, "Dilim aralıgının ilk satırındaki başlangıç değeri 0 olmalıdır. ");

				if (i == (detailList.size() - 1) && incomeSegDetailEntry.getEndValue().compareTo(new BigDecimal("99999999999999999999")) != 0)
					throw new KSPException(ErrorConstants.GE033_errorCode,
							"Dilim aralıgının son dilim aralığının bitiş değeri 99999999999999999999 olmalıdır. ");

				if (incomeSegDetailEntry.getIncRatio().compareTo(new BigDecimal("1")) != -1)
					throw new KSPException(ErrorConstants.GE034_errorCode, "Gelir oranı 1 den küçük olmalıdır ");

				IncomeSegDetail incomeSegDetail = new IncomeSegDetail();
				incomeSegDetail.setIncomeSegOid(incSegOid);
				incomeSegDetail.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				incomeSegDetail.setStartValue(incomeSegDetailEntry.getStartValue());
				incomeSegDetail.setEndValue(incomeSegDetailEntry.getEndValue());
				incomeSegDetail.setIncomeRatio(incomeRatio);
				incomeSegDetail.setIncomeAmount(incomeAmount);
				incomeSegDetail.setSegAddAmount(incomeSegDetailEntry.getSegAddAmount());
				incomeSegDetail.setMinAmount(incomeSegDetailEntry.getMinValue());
				incomeSegDetail.setMaxAmount(incomeSegDetailEntry.getMaxAmount());
				incomeSegDetail.setLevelIndex(new BigDecimal(i + 1));
				
				EntityUtil.saveOrUpdateEntity(incomeSegDetail);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

	/**
	 * INCOME_CANCEL_SEGMENT_PROCESS
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_CANCEL_SEGMENT_PROCESS)
	public SP cancelSegment(SP spIn) throws KSPException {

		SP spOut = new SP();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String segEntryOid = spIn.getAsString("SEGMENT_OID");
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
			IncomeSegmentEntry incomeSegmentEntry = IncomeUtil.getIncSegmentEntry(segEntryOid);
			if (!(StringUtils.equals(incomeSegmentEntry.getOpStat(), IncomeConstants.OP_STAT_FIRST_ENTRY)
					|| StringUtils.equals(incomeSegmentEntry.getOpStat(), IncomeConstants.OP_STAT_UPDATE_ENTRY)
					|| StringUtils.equals(incomeSegmentEntry.getOpStat(), IncomeConstants.OP_STAT_DELETE_ENTRY)))
				throw new KSPException(ErrorConstants.GE065_errorCode, "Onaylanacak/iptal edilecek kayıt giriş durumunda olmalıdır.");

			if (StringUtils.equals(spIn.getAsString("PROCESS"), IncomeConstants.OP_STAT_FIRST_ENTRY)) {
				incomeSegmentEntry.setOpStat(IncomeConstants.OP_STAT_CANCEL_FIRST_ENTRY);
			}
			else if (StringUtils.equals(spIn.getAsString("PROCESS"), IncomeConstants.OP_STAT_UPDATE_ENTRY)) {
				incomeSegmentEntry.setOpStat(IncomeConstants.OP_STAT_CANCEL_UPDATE_ENTRY);
			}
			if (StringUtils.equals(spIn.getAsString("PROCESS"), IncomeConstants.OP_STAT_DELETE_ENTRY)) {
				incomeSegmentEntry.setOpStat(IncomeConstants.OP_STAT_CANCEL_DELETE_ENTRY);
			}
			incomeSegmentEntry.setAppMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			session.update(incomeSegmentEntry);
			session.flush();
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	private void updateIncomeDefWithNewSegmentOid(List<IncomeDef> incomeDefList, String newIncomeSegmentOid, String msgIdOid) throws KSPException {

		try {
			List<String> incomeDefObjIdList = new ArrayList<>();

			for (IncomeDef incomeDef : incomeDefList)
				incomeDefObjIdList.add(incomeDef.getObjid());

			Session session = HibernateUtil.getSession();

			Query<?> updateQuery = session.createQuery("update IncomeDef incd set incd.incomeSegOid = :incomeSegmentOid where incd.id in (:objidList)");

			updateQuery.setParameter(KSPQueryParameterConstants.QUERY_PARAM_INCOME_SEGMENT_OID, newIncomeSegmentOid);
			updateQuery.setParameterList(KSPQueryParameterConstants.QUERY_PARAM_OBJID_LIST, incomeDefObjIdList);

			int updatedRecordCount = updateQuery.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, String.format("updateIncomeDefWithNewSegmentOid [ %s ] >> %d record(s) update", "", updatedRecordCount));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

	private void createNewIncomeDefEntry(List<IncomeDef> incomeDefList, String oldIncomeSegmentOid, String newIncomeSegmentOid, String msgIdOid) throws KSPException {

		try {
			if (isIncomeDefEntryExistWithIncomeSegmentOid(oldIncomeSegmentOid))
				throw new KSPException(ErrorConstants.GE068_errorCode, "Dilim kodu herhangi bir Onaylanacak/iptal edilecek kayıt giriş durumundaki gelir tanımına bağlı olmamalıdır.");

			for (IncomeDef incomeDef : incomeDefList) {
				IncomeDefEntry newIncomeDefEntry = new IncomeDefEntry();
				newIncomeDefEntry.setIncomeCode(incomeDef.getIncomeCode());
				newIncomeDefEntry.setIncomeDesc(incomeDef.getIncomeDesc());
				newIncomeDefEntry.setIncomeTypeOid(incomeDef.getIncomeTypeOid());
				newIncomeDefEntry.setMbrClassOid(incomeDef.getMbrClassOid());
				newIncomeDefEntry.setMbrTypeOid(incomeDef.getMbrTypeOid());
				newIncomeDefEntry.setSecClassCode(incomeDef.getSecClassCode());
				newIncomeDefEntry.setGercekTuzel(incomeDef.getGercekTuzel());
				newIncomeDefEntry.setCalcPeriod(incomeDef.getCalcPeriod());
				newIncomeDefEntry.setCalcDate(incomeDef.getCalcDate());
				newIncomeDefEntry.setIsCalculated(incomeDef.getIsCalculated());
				newIncomeDefEntry.setIncomeSegOid(newIncomeSegmentOid);
				newIncomeDefEntry.setBsmv(incomeDef.getBsmv());
				newIncomeDefEntry.setStopaj(incomeDef.getStopaj());
				newIncomeDefEntry.setDamgaVergisi(incomeDef.getDamgaVergisi());
				newIncomeDefEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				newIncomeDefEntry.setOpenCloseFlag(incomeDef.getOpenCloseFlag());
				newIncomeDefEntry.setTaliAccNo(incomeDef.getTaliAccNo());
				newIncomeDefEntry.setDetailAccNo(incomeDef.getDetailAccNo());
				newIncomeDefEntry.setPersAccNo(incomeDef.getPersAccNo());
				newIncomeDefEntry.setIncAccDesc(incomeDef.getIncAccDesc());
				newIncomeDefEntry.setIncSubType(incomeDef.getIncSubType());
				newIncomeDefEntry.setSecKind(incomeDef.getSecKind());
				newIncomeDefEntry.setEntryMsgIdOid(msgIdOid);
				newIncomeDefEntry.setAppCanMsgIdOid(msgIdOid);
				newIncomeDefEntry.setIncomeDefOid(incomeDef.getObjid());
				newIncomeDefEntry.setOpStat(KSPConstants.OP_STAT_ONAY);

				EntityUtil.saveOrUpdateEntity(newIncomeDefEntry);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

	@SuppressWarnings("unchecked")
	private List<IncomeDef> getIncomeDefWithIncomeSegmentOid(String incomeSegmentOid) throws KSPException {

		List<IncomeDef> incomeDefList = new ArrayList<>();

		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select id                             ");
			queryBuilder.append("  from IncomeDef as id                ");
			queryBuilder.append(" where id.incomeSegOid =:incomeSegOid ");

			Query<IncomeDef> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			query.setParameter("incomeSegOid", incomeSegmentOid);
			incomeDefList = query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return incomeDefList;

	}

	@SuppressWarnings("unchecked")
	private boolean isIncomeDefEntryExistWithIncomeSegmentOid(String incomeSegmentOid) throws DaoException {

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select ide                                           ");
		queryBuilder.append("  from IncomeDefEntry ide                            ");
		queryBuilder.append(" where ide.incomeSegOid =:incomeSegOid               ");
		queryBuilder.append("   and ide.opStat in (:opStat1, :opStat2, :opStat3 ) ");

		Query<IncomeDefEntry> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
		query.setParameter("incomeSegOid", incomeSegmentOid);
		query.setParameter("opStat1", KSPConstants.OP_STAT_GIRIS);
		query.setParameter("opStat2", KSPConstants.OP_STAT_GUNCELLEME);
		query.setParameter("opStat3", KSPConstants.OP_STAT_SILME);

		return CollectionUtils.isNotEmpty(query.list());
	}
}