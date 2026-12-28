/*
 * Created on Jul 28, 2004
 *
 */
package tr.com.mkk.ksp.income.presentation.aurora;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.GE12;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeDef;
import tr.com.mkk.ksp.income.orm.IncomeExemptMember;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Gelirden bağışık kurum bakımı
 */
public class GE12AU extends AuroraScreenUI {

	/**
	 * serviceName: MKK_INCOME_BRING_INCOME_EXEMPT_MEMBER_LIST input: -
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_BRING_INCOME_EXEMPT_MEMBER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_BRING_INCOME_EXEMPT_MEMBER_LIST)
 public static CSBag bringIncomeExemptMemberList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		Session session = null;
		try {
			Date startDate = StringUtils.isNotBlank(inBag.get("START_DATE").toString()) ? MKKDateTimeUtil.parseMKKDateFormattedString(inBag.get("START_DATE").toString())
					: null;
			Date endDate = StringUtils.isNotBlank(inBag.get("END_DATE").toString()) ? MKKDateTimeUtil.parseMKKDateFormattedString(inBag.get("END_DATE").toString()) : null;

			String sqlStr = "select iem from IncomeExemptMember as iem, Member as mbr, "
					+ "IncomeDef as indef where iem.incomeDefOid = indef.objid and iem.mbrIdOid=mbr.objid "
					+ (startDate != null ? " and iem.entryDate = :startDate " : " ")
					+ (endDate != null ? " and iem.cancelDate = :endDate " : " ");

			if (inBag.existsBagKey("INCOME_CODE")
					&& !(inBag.get("INCOME_CODE").toString().equals("") || inBag.get("INCOME_CODE").toString().equals("0")))
				sqlStr += "and indef.objid = :incomeObjid ";
			if (inBag.existsBagKey("MBR_CODE") && !inBag.get("MBR_CODE").toString().equals(""))
				sqlStr += "and mbr.mbrId = :mbrCode ";

			sqlStr += "order by mbr.mbrId ";

			session = HibernateUtil.getSession();
			Query<IncomeExemptMember> query = session.createQuery(sqlStr);

			if (inBag.existsBagKey("INCOME_CODE")
					&& !(inBag.get("INCOME_CODE").toString().equals("") || inBag.get("INCOME_CODE").toString().equals("0")))
				query.setParameter("incomeObjid", inBag.get("INCOME_CODE").toString());

			if (inBag.existsBagKey("MBR_CODE") && !inBag.get("MBR_CODE").toString().equals(""))
				query.setParameter("mbrCode", inBag.get("MBR_CODE").toString());

			if (startDate != null)
				query.setParameter("startDate", startDate);
			if (endDate != null)
				query.setParameter("endDate", endDate);

			int index = 0;
			List<IncomeExemptMember> incomeExemptMemberList = query.list();
			for (IncomeExemptMember iem : incomeExemptMemberList ) {
				String incomeDefOid = "";
				String incomeCode = "";
				String incomeDesc = "";
				incomeDefOid = iem.getIncomeDefOid();

				if (!(incomeDefOid == null)) {
					if (incomeDefOid.equals("0")) {
						incomeCode = "H";
						incomeDesc = "Hepsi";
					}
					else
						try {							
							Query<IncomeDef> incomeDefQuery = session.createQuery("select id from IncomeDef as id where id.objid=:incomeDefOid");
							incomeDefQuery.setParameter("incomeDefOid", incomeDefOid);
							List<IncomeDef> incomeDefList = incomeDefQuery.list();
							for (IncomeDef incomeDef : incomeDefList) {		
								incomeCode = incomeDef.getIncomeCode();
								incomeDesc = incomeDef.getIncomeDesc();
							}
						}
						catch (Exception e) {
							MkkLogger.log(MkkLevel.WARN, null, e);
						}
				}

				outBag.put("TABLE", index, "INCOME_EXP", incomeCode + "-" + incomeDesc);
				outBag.put("TABLE", index, "INC_DEF_OID", incomeDefOid);

				String iemMbrIdOid = "";
				SP iemMbrIdOidSP = IncomeUtil.call_ACCOUNT_GET_MEMBER("", iem.getMbrIdOid());
				if (iemMbrIdOidSP.existsKey("MBR_ID"))
					iemMbrIdOid = iemMbrIdOidSP.getAsString("MBR_ID");

				outBag.put("TABLE", index, "MEMBER", iemMbrIdOid);

				String iemTitle = "";
				SP iemTitleSP = IncomeUtil.call_ACCOUNT_GET_MEMBER("", iem.getMbrIdOid());
				if (iemTitleSP.existsKey("MBR_TITLE"))
					iemTitle = iemTitleSP.getAsString("MBR_TITLE");

				outBag.put("TABLE", index, "TITLE", iemTitle);
				outBag.put("TABLE", index, "OID", iem.getObjid());
				outBag.put("TABLE", index, "START_DATE", iem.getEntryDate() != null ? MKKDateTimeUtil.formatAsMKKDate(iem.getEntryDate()) : "");
				outBag.put("TABLE", index, "END_DATE", iem.getCancelDate() != null ? MKKDateTimeUtil.formatAsMKKDate(iem.getCancelDate()) : "");

				index++;
			}
			
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_SAVE_INCOME_EXEMPT_MEMBER)
 public static CSBag saveIncomeExemptMember(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		try {
			spIn.impose(inBag.expose());

			Date startDate = StringUtils.isNotBlank(inBag.get("START_DATE").toString()) ? MKKDateTimeUtil.parseMKKDateFormattedString(inBag.get("START_DATE").toString())
					: null;
			Date endDate = StringUtils.isNotBlank(inBag.get("END_DATE").toString()) ? MKKDateTimeUtil.parseMKKDateFormattedString(inBag.get("END_DATE").toString()) : null;

			if (startDate == null || endDate == null)
				ExceptionHandler.throwCSException("Lütfen Başlangıç/Bitiş tarihi giriniz!");

			if (startDate.after(endDate))
				ExceptionHandler.throwCSException("Lütfen tarih değerlerini kontrol ediniz!");

			if (inBag.get("INCOME_DEF_OID") == null || inBag.get("INCOME_DEF_OID").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Gelir Kodu alanı boş bırakılamaz");
			if (inBag.get("MBR_ID") == null || inBag.get("MBR_ID").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Üye Kodu alanı boş bırakılamaz");

			SP spMessage = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, GE12.PURPOSE_NEW);
			spIn.putAll(spMessage);
			if (inBag.get("INCOME_DEF_OID").toString().equals("0")) {
				SP incomeSp = IncomeUtil.getAllIncomeDefOid();
				for (int i = 0; i < incomeSp.getSize("LIST"); i++) {
					spIn.put("INCOME_DEF_OID", incomeSp.get("LIST", i, "INCOME_DEF_OID"));
					GE12.saveIncomeExemptMember(spIn);
				}
			}
			else {
				GE12.saveIncomeExemptMember(spIn);
			}

			createSuccessScreenMessage(outBag, spMessage.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}


		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_DELETE_INCOME_EXEMPT_MEMBER)
 public static CSBag deleteIncomeExemptMember(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		spIn.impose(inBag.expose());
		try {
			SP spMessage = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, GE12.PURPOSE_DELETE);
			spIn.putAll(spMessage);
			GE12.deleteIncomeExemptMember(spIn);
			createSuccessScreenMessage(outBag, spMessage.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}