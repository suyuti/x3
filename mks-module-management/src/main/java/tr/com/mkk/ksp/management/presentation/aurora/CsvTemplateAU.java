/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.management.presentation.aurora;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.orm.CSVTemplate;
import tr.com.mkk.ksp.common.csv.orm.CsvMsgFunction;
import tr.com.mkk.ksp.common.csv.orm.CsvTemplateParam;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.management.CsvTemplate;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class CsvTemplateAU extends AuroraScreenUI implements KSPConstants {

	private static final String CSV_PURPOSE2 = "CSV_TEMPLATE_PARAM_TANIMLAMA";
	private static final String CSV_PURPOSE1 = "CSV_TEMPLATE_TANIMLAMA";

	/**
	 * @param inBag input: - serviceName: MKK_COMMON_PROCESS_CSV_TEMPLATE_DEF
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_PROCESS_CSV_TEMPLATE_DEF, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_PROCESS_CSV_TEMPLATE_DEF)
 public static CSBag processCsvTemplateDef(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		String type = inBag.get("PROCESS_TYPE").toString();
		try {
			session = HibernateUtil.getSession();

			if (type.equals("CMF_LOAD")) {
				Query<?> query = session.createQuery("select cmf from CsvMsgFunction cmf " +
						"order by cmf.title ");
				List list = query.list();
				for (int i = 0; i < list.size(); i++) {
					CsvMsgFunction cmf = (CsvMsgFunction) list.get(i);
					outBag.put("CMF_LIST", i, 0, cmf.getObjid());
					outBag.put("CMF_LIST", i, 1, cmf.getTitle());
				}
			}
			else if (type.equals("LOAD")) {
				Query<?> query = session.createQuery("select ct from CSVTemplate ct ");
				List list = query.list();
				for (int i = 0; i < list.size(); i++) {
					CSVTemplate ct = (CSVTemplate) list.get(i);
					outBag.put("CT_TABLE", i, "OBJID", ct.getObjid());
					outBag.put("CT_TABLE", i, "CSV_MSG_FUNCTION_OID", ct.getCsvMsgFunction().getObjid());
					outBag.put("CT_TABLE", i, "CSV_MSG_FUNCTION", ct.getCsvMsgFunction().getTitle());
					outBag.put("CT_TABLE", i, "MAX_ROWS_FLAG", (ct.getMaxRowNumberFlag().equals(DB_TRUE) ? EBML_TRUE : EBML_FALSE));
					if (ct.getMaxRowNumberParam() != null)
						outBag.put("CT_TABLE", i, "MAX_ROWS_PARAM", ct.getMaxRowNumberParam().toString());

					outBag.put("CT_TABLE", i, "DAILY_LIMIT_FLAG", (ct.getDailyLimitFlag().equals(DB_TRUE) ? EBML_TRUE : EBML_FALSE));
					if (ct.getDailyLimitParam() != null)
						outBag.put("CT_TABLE", i, "DAILY_LIMIT_PARAM", ct.getDailyLimitParam().toString());

					outBag.put("CT_TABLE", i, "PARAM_CNT_FLAG", (ct.getParamCountFlag().equals(DB_TRUE) ? EBML_TRUE : EBML_FALSE));
					if (ct.getParamCountParam() != null)
						outBag.put("CT_TABLE", i, "PARAM_CNT", ct.getParamCountParam().toString());
					outBag.put("CT_TABLE", i, "SEQNO_NUMBER_FLAG", (ct.getSeqNoNumberFlag().equals(DB_TRUE) ? EBML_TRUE : EBML_FALSE));
					if (ct.getSeqNoNumberParam() != null)
						outBag.put("CT_TABLE", i, "SEQNO_NUMBER_PARAM", ct.getSeqNoNumberParam().toString());
					outBag.put("CT_TABLE", i, "ILLEGAL_CHAR_FLAG", (ct.getLegalCharacterFlag().equals(DB_TRUE) ? EBML_TRUE : EBML_FALSE));
					if (ct.getLegalCharacterParam() != null)
						outBag.put("CT_TABLE", i, "ILLEGAL_CHAR_PARAM", ct.getLegalCharacterParam());
					outBag.put("CT_TABLE", i, "SAME_SEQNO_FLAG", (ct.getSameSecNoFlag().equals(DB_TRUE) ? EBML_TRUE : EBML_FALSE));
					outBag.put("CT_TABLE", i, "SAME_FILENAME_FLAG", (ct.getSameFileNameFlag().equals(DB_TRUE) ? EBML_TRUE : EBML_FALSE));
					outBag.put("CT_TABLE", i, "BREAK_COMMON_ERR", (ct.getBreakOnErrorCommon().equals(DB_TRUE) ? EBML_TRUE : EBML_FALSE));
					outBag.put("CT_TABLE", i, "VALIDATE_FIRST_ROW_FLAG", (ct.getValidateFirstRowFlag().equals(DB_FALSE) ? EBML_TRUE : EBML_FALSE));
					outBag.put("CT_TABLE", i, "DO_COMMON_LOGGING_FLAG", (ct.getDoCommonLoggingFlag().equals(DB_TRUE) ? EBML_FALSE : EBML_TRUE));
				}
			}
			else {
				SP spIn = new SP();
				spIn.impose(inBag.expose());

				// Oncelikle mesaj alinma islemi yapilir
				SP spMessOut = null;
				try {
					spMessOut = createMessage(inBag, KSPConstants.MANAGE, CSV_PURPOSE1, CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
					spMessOut.put("VERSION", KSPConstants.VERSION);

					spIn.putAll(spMessOut);
				}
				catch (KSPException e) {
					handleException(e);
				}

				if (type.equals("SAVE")) {
					CsvTemplate.processAddCsvTemplate(spIn);
				}
				else if (type.equals("DELETE")) {
					CsvTemplate.processDeleteCsvTemplate(spIn);
				}
				else if (type.equals("UPDATE")) {
					CsvTemplate.processUpdateCsvTemplate(spIn);
				}

				createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * @param inBag input: - serviceName: MKK_COMMON_PROCESS_CSV_TEMPLATE_PARAM_DEF
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_PROCESS_CSV_TEMPLATE_PARAM_DEF, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_PROCESS_CSV_TEMPLATE_PARAM_DEF)
 public static CSBag processCsvTemplateParamDef(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		String type = inBag.get("PROCESS_TYPE").toString();
		try {
			session = HibernateUtil.getSession();

			if (type.equals("LOAD")) {
				Query<?> query = session.createQuery("select ctp from CsvTemplateParam ctp " +
						"where ctp.csvTemplate.objid = :csvTemplateOid order by ctp.paramNo");
				query.setParameter("csvTemplateOid", inBag.get("CSV_TEMPLATE_OID").toString());
				List list = query.list();
				for (int i = 0; i < list.size(); i++) {
					CsvTemplateParam ctp = (CsvTemplateParam) list.get(i);
					outBag.put("CTP_TABLE", i, "OBJID", ctp.getObjid());
					outBag.put("CTP_TABLE", i, "CSV_TEMPLATE_OID", ctp.getCsvTemplate().getObjid());
					outBag.put("CTP_TABLE", i, "ERROR_CODE_OID", ctp.getErrorCode().getObjid());
					outBag.put("CTP_TABLE", i, "ERROR_CODE", ctp.getErrorCode().getErrorCode());
					if (ctp.getParamNo() != null)
						outBag.put("CTP_TABLE", i, "PARAM_NO", ctp.getParamNo().toString());
					outBag.put("CTP_TABLE", i, "PARAM_DESC", ctp.getParamDesc());
					outBag.put("CTP_TABLE", i, "REG_EXP", ctp.getRegexp());
					outBag.put("CTP_TABLE", i, "CLASS_NAME", ctp.getClassName());
					outBag.put("CTP_TABLE", i, "BREAK_ON_ERROR", (ctp.getBreakOnError().equals(DB_TRUE) ? EBML_TRUE : EBML_FALSE));
				}
			}
			else {
				SP spIn = new SP();
				spIn.impose(inBag.expose());

				// Oncelikle mesaj alinma islemi yapilir
				SP spMessOut = null;
				try {
					spMessOut = createMessage(inBag, KSPConstants.MANAGE, CSV_PURPOSE2, "MKK");
					spMessOut.put("ORDER_INDEX", 0);

					spIn.putAll(spMessOut);
				}
				catch (KSPException e) {
					handleException(e);
				}

				if (type.equals("SAVE")) {
					CsvTemplate.processAddCsvTemplateParam(spIn);
				}
				else if (type.equals("DELETE")) {
					CsvTemplate.processDeleteCsvTemplateParam(spIn);
				}
				else if (type.equals("UPDATE")) {
					CsvTemplate.processUpdateCsvTemplateParam(spIn);
				}

				createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		finally {

		}
		return outBag;
	}
}
