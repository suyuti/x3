package tr.com.mkk.ksp.management;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BREAK_COMMON_ERR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BREAK_ON_ERROR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLASS_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_MSGFUNC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_TEMPLATE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DAILY_LIMIT_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DAILY_LIMIT_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DO_COMMON_LOGGING_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ILLEGAL_CHAR_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ILLEGAL_CHAR_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIMIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_ROWS_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_ROWS_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAM_CNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAM_CNT_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAM_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAM_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAME_FILENAME_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAME_SEQNO_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQNO_NUMBER_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQNO_NUMBER_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALIDATE_FIRST_ROW_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CSV_MSG_FUNC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CSV_TEMPLATE_OID;

import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.csv.orm.CSVTemplate;
import tr.com.mkk.ksp.common.csv.orm.CsvMsgFunction;
import tr.com.mkk.ksp.common.csv.orm.CsvTemplateParam;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;

public class CsvTemplate implements ErrorConstants, KSPConstants {

	public static final String MESSAGE = "Kullanıcının giriş yetkisi olmalıdır.";
	public static final String SQL_CSV_TEMPLATE = "select ct from CSVTemplate ct where ct.objid = :csvTemplateOid ";
	/**
	 * CSV Template ekleme işlemi gerçekleştirilir
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	public static SP processAddCsvTemplate(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu
			 * :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Giriş
			 **/
			SP privilage;

			String userCode = inSP.getAsString(PARAM_KEY_SENDER);
			String mbrId = inSP.getAsString(PARAM_KEY_SENDER_MEMBER);
			String msgType = inSP.getAsString(PARAM_KEY_TYPE);
			String msgPurpose = inSP.getAsString(PARAM_KEY_PURPOSE);

			privilage = CsvUtil.callAccessControlAskForPrivilage(userCode, mbrId, msgType, msgPurpose);
			if (privilage.isEmpty()) {
				throw new KSPException(MY04_errorCode, MESSAGE);
			}

			CSVTemplate newCSVT = new CSVTemplate();
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ct from CSVTemplate ct where ct.csvMsgFunction.objid = :csvMsgFuncOid ");

			query.setParameter(QUERY_PARAM_CSV_MSG_FUNC_OID, inSP.getAsString(PARAM_KEY_CSV_MSG_FUNCTION_OID));
			it = query.iterate();
			if (it.hasNext()) {
				throw new KSPException("Bir CSV şablonu en fazla bir CSV fonksiyonuna bağlanabilir.");
			}
			else {

				newCSVT.setCsvMsgFunction(CsvUtil.getCsvMsgFunctionByOid(inSP.getAsString(PARAM_KEY_CSV_MSG_FUNCTION_OID)));
				newCSVT.setDailyLimitFlag(inSP.getAsString(PARAM_KEY_DAILY_LIMIT_FLAG).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				if (inSP.existsKey(PARAM_KEY_DAILY_LIMIT_PARAM)) {
					SP spService = new SP();
					spService.setServiceName(MksServiceEnum.MKK_COMMON_CSV_UPDATE_DAILY_LIMIT_BY_CMF);

					if (inSP.getAsString(PARAM_KEY_DAILY_LIMIT_PARAM).equals(""))
						newCSVT.setDailyLimitParam(null);
					else {
						newCSVT.setDailyLimitParam(inSP.get(PARAM_KEY_DAILY_LIMIT_PARAM).toBigDecimal());
						spService.put(PARAM_KEY_LIMIT, inSP.get(PARAM_KEY_DAILY_LIMIT_PARAM).toBigDecimal());
					}
					CsvMsgFunction cmf = CsvUtil.getCsvMsgFunctionByOid(inSP.getAsString(PARAM_KEY_CSV_MSG_FUNCTION_OID));
					spService.put(PARAM_KEY_CSV_MSGFUNC_OID, cmf.getObjid());
					ServiceExecuter.execute(spService);
				}
				newCSVT.setMaxRowNumberFlag(inSP.getAsString(PARAM_KEY_MAX_ROWS_FLAG).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				if (inSP.existsKey(PARAM_KEY_MAX_ROWS_PARAM)) {
					if (inSP.getAsString(PARAM_KEY_MAX_ROWS_PARAM).equals(""))
						newCSVT.setMaxRowNumberParam(null);
					else
						newCSVT.setMaxRowNumberParam(inSP.get(PARAM_KEY_MAX_ROWS_PARAM).toBigDecimal());
				}
				newCSVT.setParamCountFlag(inSP.getAsString(PARAM_KEY_PARAM_CNT_FLAG).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				if (inSP.existsKey(PARAM_KEY_PARAM_CNT)) {
					if (inSP.getAsString(PARAM_KEY_PARAM_CNT).equals("")) 
						newCSVT.setParamCountParam(null);
					else 
						newCSVT.setParamCountParam(inSP.get(PARAM_KEY_PARAM_CNT).toBigDecimal());
				}
				newCSVT.setSeqNoNumberFlag(inSP.getAsString(PARAM_KEY_SEQNO_NUMBER_FLAG).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				if (inSP.existsKey(PARAM_KEY_SEQNO_NUMBER_PARAM)) {
					if (inSP.getAsString(PARAM_KEY_SEQNO_NUMBER_PARAM).equals(""))
						newCSVT.setSeqNoNumberParam(null);
					else
						newCSVT.setSeqNoNumberParam(inSP.get(PARAM_KEY_SEQNO_NUMBER_PARAM).toBigDecimal());
				}
				newCSVT.setLegalCharacterFlag(inSP.getAsString(PARAM_KEY_ILLEGAL_CHAR_FLAG).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				if (inSP.existsKey(PARAM_KEY_ILLEGAL_CHAR_PARAM)) {
					if (inSP.getAsString(PARAM_KEY_ILLEGAL_CHAR_PARAM).equals(""))
						newCSVT.setLegalCharacterParam(null);
					else
						newCSVT.setLegalCharacterParam(inSP.getAsString(PARAM_KEY_ILLEGAL_CHAR_PARAM));
				}
				newCSVT.setSameSecNoFlag(inSP.getAsString(PARAM_KEY_SAME_SEQNO_FLAG).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				newCSVT.setSameFileNameFlag(inSP.getAsString(PARAM_KEY_SAME_FILENAME_FLAG).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				newCSVT.setBreakOnErrorCommon(inSP.getAsString(PARAM_KEY_BREAK_COMMON_ERR).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				// ---------------------------------------------------------------------------------------------------------------------------
				// validateFirstRowFlag => ekranda "ilk satır kontrolü yapma"
				// seçiliyse F, seçili değilse T yapılacak (Default seçili
				// değil)
				// ---------------------------------------------------------------------------------------------------------------------------
				newCSVT.setValidateFirstRowFlag(inSP.getAsString(PARAM_KEY_VALIDATE_FIRST_ROW_FLAG).equals(EBML_TRUE) ? DB_FALSE : DB_TRUE);
				// ---------------------------------------------------------------------------------------------------------------------------
				// doCommonLoggingFlag => ekranda "ortak tarafta loglama yapma"
				// seçiliyse F, seçili değilse T yapılacak (Default seçili
				// değil)
				// ---------------------------------------------------------------------------------------------------------------------------
				newCSVT.setDoCommonLoggingFlag(inSP.getAsString(PARAM_KEY_DO_COMMON_LOGGING_FLAG).equals(EBML_TRUE) ? DB_FALSE : DB_TRUE);
				session.save(newCSVT);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		return new SP();
	}

	/**
	 * CSV Template silme işlemi gerçekleştirilir
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	public static SP processDeleteCsvTemplate(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		Iterator itT = null;

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu
			 * :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Güncelleme
			 **/

			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put(PARAM_KEY_USER_CODE, inSP.getAsString(PARAM_KEY_SENDER));
			privilage.put(PARAM_KEY_MBR_ID, inSP.getAsString(PARAM_KEY_SENDER_MEMBER));
			privilage.put(PARAM_KEY_MSG_TYPE, inSP.getAsString(PARAM_KEY_TYPE));
			privilage.put(PARAM_KEY_MSG_PURPOSE, inSP.getAsString(PARAM_KEY_PURPOSE));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının güncelleme yetkisi olmalıdır.");
			}

			CSVTemplate deleteCSVT;
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(SQL_CSV_TEMPLATE);

			query.setParameter(QUERY_PARAM_CSV_TEMPLATE_OID, inSP.getAsString(PARAM_KEY_CSV_TEMPLATE_OID));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException("CSV şablonu tanımlı olmalıdır.");
			}
			else {
				deleteCSVT = (CSVTemplate) it.next();

				query = session.createQuery("select ctp from CsvTemplateParam ctp where ctp.csvTemplate.objid = :csvTemplateOid ");
				query.setParameter(QUERY_PARAM_CSV_TEMPLATE_OID, inSP.getAsString(PARAM_KEY_CSV_TEMPLATE_OID));
				itT = query.iterate();
				if (itT.hasNext()) {
					throw new KSPException("Bir CSV şablonu, ona ait tanımlı CsvTemplateParam varsa silinemez.");
				}
				else {
					deleteCSVT.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(deleteCSVT);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
			HibernateUtil.closeIterator(itT);
		}
		return new SP();
	}

	/**
	 * CSV Template güncelleme işlemi gerçekleştirilir
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	public static SP processUpdateCsvTemplate(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		Iterator itT = null;

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu
			 * :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Güncelleme
			 **/

			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put(PARAM_KEY_USER_CODE, inSP.getAsString(PARAM_KEY_SENDER));
			privilage.put(PARAM_KEY_MBR_ID, inSP.getAsString(PARAM_KEY_SENDER_MEMBER));
			privilage.put(PARAM_KEY_MSG_TYPE, inSP.getAsString(PARAM_KEY_TYPE));
			privilage.put(PARAM_KEY_MSG_PURPOSE, inSP.getAsString(PARAM_KEY_PURPOSE));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının güncelleme yetkisi olmalıdır.");
			}

			CSVTemplate updateCSVT;
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(SQL_CSV_TEMPLATE);

			query.setParameter(QUERY_PARAM_CSV_TEMPLATE_OID, inSP.getAsString(PARAM_KEY_CSV_TEMPLATE_OID));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException("CSV şablonu tanımlı olmalıdır.");
			}
			else {
				updateCSVT = (CSVTemplate) it.next();

				if (!updateCSVT.getCsvMsgFunction().getObjid().equals(inSP.getAsString(PARAM_KEY_CSV_MSG_FUNCTION_OID))) {
					query = session.createQuery("select ct from CSVTemplate ct where ct.csvMsgFunction.objid = :csvMsgFuncOid ");
					query.setParameter(QUERY_PARAM_CSV_MSG_FUNC_OID, inSP.getAsString(PARAM_KEY_CSV_MSG_FUNCTION_OID));
					itT = query.iterate();
					if (itT.hasNext()) {
						throw new KSPException("Bir CSV şablonu en fazla bir CSV fonksiyonuna bağlanabilir.");
					}
				}

				updateCSVT.setCsvMsgFunction(CsvUtil.getCsvMsgFunctionByOid(inSP.getAsString(PARAM_KEY_CSV_MSG_FUNCTION_OID)));
				updateCSVT.setDailyLimitFlag(inSP.getAsString(PARAM_KEY_DAILY_LIMIT_FLAG).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				if (inSP.existsKey(PARAM_KEY_DAILY_LIMIT_PARAM)) {
					SP spService = new SP();
					spService.setServiceName(MksServiceEnum.MKK_COMMON_CSV_UPDATE_DAILY_LIMIT_BY_CMF);

					if (inSP.getAsString(PARAM_KEY_DAILY_LIMIT_PARAM).equals(""))
						updateCSVT.setDailyLimitParam(null);
					else {
						updateCSVT.setDailyLimitParam(inSP.get(PARAM_KEY_DAILY_LIMIT_PARAM).toBigDecimal());
						spService.put(PARAM_KEY_LIMIT, inSP.get(PARAM_KEY_DAILY_LIMIT_PARAM).toBigDecimal());
					}

					spService.put(PARAM_KEY_CSV_MSGFUNC_OID, inSP.getAsString(PARAM_KEY_CSV_MSG_FUNCTION_OID));
					ServiceExecuter.execute(spService);
				}
				updateCSVT.setMaxRowNumberFlag(inSP.getAsString(PARAM_KEY_MAX_ROWS_FLAG).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				if (inSP.existsKey(PARAM_KEY_MAX_ROWS_PARAM)) {
					if (inSP.getAsString(PARAM_KEY_MAX_ROWS_PARAM).equals(""))
						updateCSVT.setMaxRowNumberParam(null);
					else
						updateCSVT.setMaxRowNumberParam(inSP.get(PARAM_KEY_MAX_ROWS_PARAM).toBigDecimal());
				}
					updateCSVT.setParamCountFlag(inSP.getAsString(PARAM_KEY_PARAM_CNT_FLAG).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				if (inSP.existsKey(PARAM_KEY_PARAM_CNT)) {
					if (inSP.getAsString(PARAM_KEY_PARAM_CNT).equals(""))
						updateCSVT.setParamCountParam(null);
					else
						updateCSVT.setParamCountParam(inSP.get(PARAM_KEY_PARAM_CNT).toBigDecimal());
				}
				updateCSVT.setSeqNoNumberFlag(inSP.getAsString(PARAM_KEY_SEQNO_NUMBER_FLAG).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				if (inSP.existsKey(PARAM_KEY_SEQNO_NUMBER_PARAM)) {
					if (inSP.getAsString(PARAM_KEY_SEQNO_NUMBER_PARAM).equals(""))
						updateCSVT.setSeqNoNumberParam(null);
					else
						updateCSVT.setSeqNoNumberParam(inSP.get(PARAM_KEY_SEQNO_NUMBER_PARAM).toBigDecimal());
				}
				updateCSVT.setLegalCharacterFlag(inSP.getAsString(PARAM_KEY_ILLEGAL_CHAR_FLAG).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				if (inSP.existsKey(PARAM_KEY_ILLEGAL_CHAR_PARAM)) {
					if (inSP.getAsString(PARAM_KEY_ILLEGAL_CHAR_PARAM).equals(""))
						updateCSVT.setLegalCharacterParam(null);
					else
						updateCSVT.setLegalCharacterParam(inSP.getAsString(PARAM_KEY_ILLEGAL_CHAR_PARAM));
				}
				updateCSVT.setSameSecNoFlag(inSP.getAsString(PARAM_KEY_SAME_SEQNO_FLAG).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				updateCSVT.setSameFileNameFlag(inSP.getAsString(PARAM_KEY_SAME_FILENAME_FLAG).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				updateCSVT.setBreakOnErrorCommon(inSP.getAsString(PARAM_KEY_BREAK_COMMON_ERR).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
				// ---------------------------------------------------------------------------------------------------------------------------
				// validateFirstRowFlag => ekranda "ilk satır kontrolü yapma"
				// seçiliyse F, seçili değilse T yapılacak (Default seçili
				// değil)
				// ---------------------------------------------------------------------------------------------------------------------------
				updateCSVT.setValidateFirstRowFlag(inSP.getAsString(PARAM_KEY_VALIDATE_FIRST_ROW_FLAG).equals(EBML_TRUE) ? DB_FALSE : DB_TRUE);
				// ---------------------------------------------------------------------------------------------------------------------------
				// doCommonLoggingFlag => ekranda "ortak tarafta loglama yapma"
				// seçiliyse F, seçili değilse T yapılacak (Default seçili
				// değil)
				// ---------------------------------------------------------------------------------------------------------------------------
				updateCSVT.setDoCommonLoggingFlag(inSP.getAsString(PARAM_KEY_DO_COMMON_LOGGING_FLAG).equals(EBML_TRUE) ? DB_FALSE : DB_TRUE);
				session.update(updateCSVT);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
			HibernateUtil.closeIterator(itT);
		}
		return new SP();
	}

	/**
	 * CSV TemplateParam ekleme işlemi gerçekleştirilir
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	public static SP processAddCsvTemplateParam(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu
			 * :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Giriş
			 **/
			SP privilage;

			String userCode = inSP.getAsString(PARAM_KEY_SENDER);
			String mbrId = inSP.getAsString(PARAM_KEY_SENDER_MEMBER);
			String msgType = inSP.getAsString(PARAM_KEY_TYPE);
			String msgPurpose = inSP.getAsString(PARAM_KEY_PURPOSE);

			privilage = CsvUtil.callAccessControlAskForPrivilage(userCode, mbrId, msgType, msgPurpose);
			if (privilage.isEmpty()) {
				throw new KSPException(MY04_errorCode, MESSAGE);
			}

			CsvTemplateParam newCSVTP = new CsvTemplateParam();
			session = HibernateUtil.getSession();

			CSVTemplate ct = CsvUtil.getCSVTemplateByOid(inSP.getAsString(PARAM_KEY_CSV_TEMPLATE_OID));
			if (null == ct)
				throw new KSPException("Bir CSV şablon parametresinin bağlanacağı CSV şablonu tanımlı olmalıdır.");

			if ((ct.getParamCountParam() != null) && inSP.get(PARAM_KEY_PARAM_NO).toBigDecimal().compareTo(ct.getParamCountParam()) > 0)
					throw new KSPException("ParamNo değeri CSVTemplate'da belirtilen paramCnt değerinden büyük olamaz.");
			ErrorCode err = new ErrorCodeModel().findByErrorCode(inSP.getAsString(PARAM_KEY_ERROR_CODE));
			if (null == err)
				throw new KSPException(ErrorConstants.TM677_errorCode, "Kullanılan hata kodu sistemde tanımlı olmalıdır.");
			newCSVTP.setCsvTemplate(ct);
			newCSVTP.setErrorCode(new ErrorCodeModel().findByErrorCode(inSP.getAsString(PARAM_KEY_ERROR_CODE)));
			newCSVTP.setParamNo(inSP.get(PARAM_KEY_PARAM_NO).toBigDecimal());
			newCSVTP.setParamDesc(inSP.getAsString(PARAM_KEY_PARAM_DESC));
			newCSVTP.setRegexp(inSP.getAsString(PARAM_KEY_REG_EXP));
			newCSVTP.setClassName(inSP.getAsString(PARAM_KEY_CLASS_NAME));
			newCSVTP.setBreakOnError(inSP.getAsString(PARAM_KEY_BREAK_ON_ERROR).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
			session.save(newCSVTP);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		return new SP();
	}

	/**
	 * CSV TemplateParam güncelleme işlemi gerçekleştirilir
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	public static SP processUpdateCsvTemplateParam(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu
			 * :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Giriş
			 **/
			SP privilage;

			String userCode = inSP.getAsString(PARAM_KEY_SENDER);
			String mbrId = inSP.getAsString(PARAM_KEY_SENDER_MEMBER);
			String msgType = inSP.getAsString(PARAM_KEY_TYPE);
			String msgPurpose = inSP.getAsString(PARAM_KEY_PURPOSE);

			privilage = CsvUtil.callAccessControlAskForPrivilage(userCode, mbrId, msgType, msgPurpose);
			if (privilage.isEmpty()) {
				throw new KSPException(MY04_errorCode, MESSAGE);
			}

			CsvTemplateParam updateCSVTP;
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ctp from CsvTemplateParam ctp where ctp.objid = :csvTemplateParamOid ");

			query.setParameter("csvTemplateParamOid", inSP.getAsString("CTP_OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException("Bir CSVTemplateParam nesnesi tanımlı olmalıdır.");
			}
			else {
				updateCSVTP = (CsvTemplateParam) it.next();

				query = session.createQuery(SQL_CSV_TEMPLATE);

				query.setParameter(QUERY_PARAM_CSV_TEMPLATE_OID, inSP.getAsString(PARAM_KEY_CSV_TEMPLATE_OID));
				it = query.iterate();
				if (!it.hasNext()) {
					throw new KSPException("Bir CSV şablon parametresinin bağlanacağı CSV şablonu tanımlı olmalıdır.");
				}
				else {
					CSVTemplate ct = CsvUtil.getCSVTemplateByOid(inSP.getAsString(PARAM_KEY_CSV_TEMPLATE_OID));
					if (ct.getParamCountParam() != null)
						if (inSP.get(PARAM_KEY_PARAM_NO).toBigDecimal().compareTo(ct.getParamCountParam()) > 0)
							throw new KSPException("ParamNo değeri CSVTemplate'da belirtilen paramCnt değerinden büyük olamaz.");

					updateCSVTP.setCsvTemplate(ct);
					updateCSVTP.setErrorCode(new ErrorCodeModel().findByErrorCode(inSP.getAsString(PARAM_KEY_ERROR_CODE)));
					updateCSVTP.setParamNo(inSP.get(PARAM_KEY_PARAM_NO).toBigDecimal());
					updateCSVTP.setParamDesc(inSP.getAsString(PARAM_KEY_PARAM_DESC));
					updateCSVTP.setRegexp(inSP.getAsString(PARAM_KEY_REG_EXP));
					updateCSVTP.setClassName(inSP.getAsString(PARAM_KEY_CLASS_NAME));
					updateCSVTP.setBreakOnError(inSP.getAsString(PARAM_KEY_BREAK_ON_ERROR).equals(EBML_TRUE) ? DB_TRUE : DB_FALSE);
					session.update(updateCSVTP);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		return new SP();
	}

	/**
	 * CSV TemplateParam silme işlemi gerçekleştirilir
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	public static SP processDeleteCsvTemplateParam(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		
		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu
			 * :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Giriş
			 **/
			SP privilage;

			String userCode = inSP.getAsString(PARAM_KEY_SENDER);
			String mbrId = inSP.getAsString(PARAM_KEY_SENDER_MEMBER);
			String msgType = inSP.getAsString(PARAM_KEY_TYPE);
			String msgPurpose = inSP.getAsString(PARAM_KEY_PURPOSE);

			privilage = CsvUtil.callAccessControlAskForPrivilage(userCode, mbrId, msgType, msgPurpose);
			if (privilage.isEmpty()) {
				throw new KSPException(MY04_errorCode, MESSAGE);
			}

			CsvTemplateParam deleteCSVTP;
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ctp from CsvTemplateParam ctp where ctp.objid = :csvTemplateParamOid ");

			query.setParameter("csvTemplateParamOid", inSP.getAsString("CTP_OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException("Bir CSVTemplateParam nesnesi tanımlı olmalıdır.");
			}
			else {
				deleteCSVTP = (CsvTemplateParam) it.next();

				deleteCSVTP.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(deleteCSVTP);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		return new SP();
	}
}