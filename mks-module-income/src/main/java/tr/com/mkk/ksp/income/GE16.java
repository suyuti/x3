package tr.com.mkk.ksp.income;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeConstants;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeDef;
import tr.com.mkk.ksp.income.orm.IncomeExemptIsinMicEntry;

/**
 * Gelirden Bağışık Kıymetleri Tanımlama
 * 
 * @author toner
 *
 */
@Component(name = MksComponent.Income)
public class GE16 {
	public final static String PURPOSE_NEW = "NEW_INCOME_EXEMPT_ISINMIC";
	public final static String PURPOSE_DELETE = "DELETE_INCOME_EXEMPT_ISINMIC";

	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP saveIncomeExemptIsinMic(SP spIn) throws KSPException {
		SP spOut = new SP();

		Session session = null;
		try {
			String incomeDefOid = spIn.getAsString("INCOME_DEF_OID");
			String micCode = spIn.getAsString("MIC");
			String isinCode = spIn.getAsString("ISIN");
			String openCloseFlag = spIn.getAsString("OPEN_CLOSE_FLAG");
			String isinMicOid = IncomeUtil.getIsinMicOid(micCode, isinCode);

			if (!IncomeUtil.isIncomeDefExist(incomeDefOid))
				throw new KSPException(ErrorConstants.GE006_errorCode, "Gelir kodu daha önceden tanımlanmış olmalıdır");

			if (!IncomeUtil.isMicExist(micCode))
				throw new KSPException(ErrorConstants.H048_errorCode, "Gelirden Bağışık Kıymetin MIC Kodu MICS listesinde tanımlı olmalıdır", new String[] { micCode });

			if (!IncomeUtil.isIsinExist(isinCode))
				throw new KSPException(ErrorConstants.H049_errorCode, "Gelirden Bağışık Kıymetin ISIN Kodu ISIN listesinde tanımlı olmalıdır", new String[] { isinCode });

			if (IncomeUtil.isIsinMicExemptExist(isinMicOid, incomeDefOid, openCloseFlag))
				throw new KSPException(ErrorConstants.GE012_errorCode,
						"Gelir Kodu+Gelirden Bağışık Kıymetin MIC Kodu+ Gelirden Bağışık Kıymetin ISIN Kodu  GELİRDEN BAĞIŞIK KIYMETLER listesinde tanımlı olmamalıdır"); // By

			if (IncomeUtil.isIsinMicExemptEntryExist(isinMicOid, incomeDefOid, openCloseFlag, IncomeConstants.OP_STAT_GR))
				throw new KSPException(ErrorConstants.GE070_errorCode, "GE070");

			session = HibernateUtil.getSession();
			IncomeExemptIsinMicEntry ieim = new IncomeExemptIsinMicEntry();
			ieim.setIsinMicOid(IncomeUtil.getIsinMicOid(spIn.getAsString("MIC"), spIn.getAsString("ISIN")));
			ieim.setOpStat(IncomeConstants.OP_STAT_GR);
			ieim.setIncomeDef(session.get(IncomeDef.class, incomeDefOid));
			ieim.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			ieim.setOpenCloseFlag(spIn.getAsString("OPEN_CLOSE_FLAG"));
			ieim.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			EntityUtil.saveOrUpdateEntity(ieim);
			spOut.put("OID", IncomeUtil.getIsinMicExemptEntry(isinMicOid, incomeDefOid, openCloseFlag, IncomeConstants.OP_STAT_GR).getObjid());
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
	public static SP deleteIncomeExemptIsinMic(SP spIn) throws KSPException {
		SP spOut = new SP();

		Session session = null;
		try {
			String incomeDefOid = spIn.getAsString("INCOME_DEF_OID");
			String micCode = spIn.getAsString("MIC");
			String isinCode = spIn.getAsString("ISIN");
			String openCloseFlag = spIn.getAsString("OPEN_CLOSE_FLAG");
			String isinMicOid = IncomeUtil.getIsinMicOid(micCode, isinCode);

			if (!IncomeUtil.isIsinMicExemptExist(isinMicOid, incomeDefOid, openCloseFlag))
				throw new KSPException(ErrorConstants.GE013_errorCode,
						"Gelir Kodu+Gelirden Bağışık Kıymetin MIC Kodu+ Gelirden Bağışık Kıymetin ISIN Kodu  GELİRDEN BAĞIŞIK KIYMETLER listesinde tanımlı olmalıdır");

			if (IncomeUtil.isIsinMicExemptEntryExist(isinMicOid, incomeDefOid, openCloseFlag, IncomeConstants.OP_STAT_SG))
				throw new KSPException(ErrorConstants.GE070_errorCode, "GE070");

			session = HibernateUtil.getSession();

			IncomeExemptIsinMicEntry ieim = new IncomeExemptIsinMicEntry();
			ieim.setIsinMicOid(IncomeUtil.getIsinMicOid(spIn.getAsString("MIC"), spIn.getAsString("ISIN")));
			ieim.setIncomeDef(session.get(IncomeDef.class, incomeDefOid));
			ieim.setOpStat(IncomeConstants.OP_STAT_SG);
			ieim.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			ieim.setOpenCloseFlag(spIn.getAsString("OPEN_CLOSE_FLAG"));
			ieim.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			ieim.setIncExemptIsinMicOid(spIn.getAsString("OID"));
			spOut.put("OID", (String) session.save(ieim));
			session.flush();

			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}


	@MksService(serviceName = MksServiceEnum.INCOME_EXEMPT_ISIN_MIC_PROCESS)
	public SP processIncomeExemptIsinMic(SP spIn) throws KSPException {

		SP spOut = new SP();
		String incomeDefOid = "";
		String isinMicOid = "";
		String mic = "";

		try {
			String opType = spIn.getAsString("OP_TYPE");
			if (StringUtils.isNotBlank(opType)) {

				String incCode = spIn.getAsString("INC_CODE");
				if (StringUtils.isNotBlank(incCode)) {
					String isin = spIn.getAsString("ISIN");
					isinMicOid = IncomeUtil.getIsinMicOid(isin);
					mic = IncomeUtil.getMicFromIsinMicOid(isinMicOid);
					incomeDefOid = IncomeUtil.getIncomeDefByIncCode(incCode).getObjid();
					entryOrDeleteAproveIncomeExemptIsinMic(incomeDefOid, isin, mic, opType, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), isinMicOid);
				}
				else {
					throw new KSPException(ErrorConstants.GE074_errorCode, "Gelir kodu bilgisi zorunludur.", new String[] { incCode });
				}
			}else {
				throw new KSPException(ErrorConstants.GE073_errorCode, "İşlem Tipi Zorunlu veya Hatalıdır.", new String[] { opType });
			}
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	public void entryOrDeleteAproveIncomeExemptIsinMic(String incomeDefOid, String isin, String mic, String opType, String messageOid, String isinMicOid) throws KSPException {
		try {
			if(StringUtils.equals(opType, IncomeConstants.STATUS_INSERT)) {
				entryOrDeleteAprove(incomeDefOid, isin, mic, opType, messageOid, null);
			} 
			else if (StringUtils.equals(opType, IncomeConstants.STATUS_DELETED)) {
				String incomeExemptIsinMicOid = IncomeUtil.getIncomeExemptIsinMicOid(isinMicOid, incomeDefOid);
				if(StringUtils.isNotBlank(incomeExemptIsinMicOid)) {
					entryOrDeleteAprove(incomeDefOid, isin, mic, opType, messageOid, incomeExemptIsinMicOid);					
				}
				else {
					throw new KSPException(ErrorConstants.GE075_errorCode, "Silinecek kayıt bulunmamaktadır.", new String[] { isinMicOid + " " + incomeDefOid });
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	public void entryOrDeleteAprove(String incomeDefOid, String isin, String mic, String opType, String messageOid, String incomeExemptIsinMicOid) throws KSPException {

		SP entryIn = null;
		SP entryOut = null;

		try {
			entryIn = new SP();
			entryIn.put("INCOME_DEF_OID", incomeDefOid);
			entryIn.put("ISIN", isin);
			entryIn.put("MIC", mic);
			entryIn.put("OPEN_CLOSE_FLAG", IncomeConstants.OPEN_CLOSE_FLAG);
			entryIn.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, messageOid);
			entryIn.put(KSPConstants.MESSAGE_PARAM_TYPE, KSPConstants.GELIR_ISLEMLERI);

			if (StringUtils.equals(opType, IncomeConstants.STATUS_INSERT)) {
				entryIn.put("PURPOSE", IncomeConstants.PURPOSE_NEW);
				entryOut = saveIncomeExemptIsinMic(entryIn);
				entryOut.put("OP_TYPE", IncomeConstants.OP_STAT_GR);
				entryOut.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, messageOid);
				entryOut.put("PURPOSE", IncomeConstants.PURPOSE_NEW);
				entryOut.put(KSPConstants.MESSAGE_PARAM_TYPE, KSPConstants.GELIR_ISLEMLERI);
				GE13.processExemptIsinMicApprove(entryOut);
			}
			else if (StringUtils.equals(opType, IncomeConstants.STATUS_DELETED)) {
				entryIn.put("PURPOSE", IncomeConstants.PURPOSE_DELETE);
				entryIn.put("OID", incomeExemptIsinMicOid);
				entryOut = deleteIncomeExemptIsinMic(entryIn);
				entryOut.put("OP_TYPE", IncomeConstants.OP_STAT_SG);
				entryOut.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, messageOid);
				entryOut.put("PURPOSE", IncomeConstants.PURPOSE_DELETE);
				entryOut.put(KSPConstants.MESSAGE_PARAM_TYPE, KSPConstants.GELIR_ISLEMLERI);
				GE13.processExemptIsinMicApprove(entryOut);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

}
