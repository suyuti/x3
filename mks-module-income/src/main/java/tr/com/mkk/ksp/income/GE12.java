package tr.com.mkk.ksp.income;

import java.util.Date;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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
import tr.com.mkk.ksp.income.orm.IncomeExemptMemberEntry;

/**
 * Gelirden Bağışık Kurum Bakımı
 */
@Component(name = MksComponent.Income)
public class GE12 {

	public final static String PURPOSE_NEW = "NEW_INCOME_EXEMPT_MEMBER";
	public final static String PURPOSE_DELETE = "DELETE_INCOME_EXEMPT_MEMBER";

	@MksService(serviceName = MksServiceEnum.SERVICE_INCOME_SAVE_INC_EXEMPT_MEMBER)
	public static SP saveIncomeExemptMember(SP spIn) throws KSPException {
		SP spOut = new SP();

		Session session = null;
		try {

			String mbrIdOid = "";
			SP mbrIdOidSP = IncomeUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("MBR_ID"), "");
			if (mbrIdOidSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

			String incomeDefOid = spIn.getAsString("INCOME_DEF_OID");
			Date startDate = spIn.existsAndNotBlank("START_DATE") ? MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("START_DATE")) : null;
			Date endDate = spIn.existsAndNotBlank("END_DATE") ? MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("END_DATE")) : null;

			if (IncomeUtil.isIncomeDefExist(incomeDefOid) == false)
				throw new KSPException(ErrorConstants.GE006_errorCode, "Gelir kodu daha önceden tanımlanmış olmalıdır");

			if (IncomeUtil.isMbrExist(mbrIdOid) == false)
				throw new KSPException(ErrorConstants.U014_errorCode, "Üye kodu tanımlı olmalıdır");

			if (IncomeUtil.isMbrExemptExist(mbrIdOid, incomeDefOid, startDate, endDate) == true)
				throw new KSPException(ErrorConstants.GE007_errorCode,
						"Gelir Kodu+ÜYE Koduna ait sistemde GELİRDEN BAĞIŞIK KURUM listesinde tanımlı olmamalıdır");

			if (IncomeUtil.isMbrExemptEntryExist(mbrIdOid, incomeDefOid, startDate, endDate, IncomeConstants.OP_STAT_GR) == true)
				throw new KSPException(ErrorConstants.GE070_errorCode, "GE070");

			if (!(incomeDefOid.equals("0"))) {
				if (IncomeUtil.isIncomeExemptMbrMbrClassTypeEqualsIncomeDefMbrClassType(mbrIdOid, incomeDefOid) == false)
					throw new KSPException(ErrorConstants.GE009_errorCode,
							"Gelir Kodu+ÜYE Koduna ait sistemde GELİRDEN BAĞIŞIK KURUM listesinde tanımlı olmamalıdır");
			}

			session = HibernateUtil.getSession();
			IncomeExemptMemberEntry ieme = new IncomeExemptMemberEntry();
			ieme.setMbrIdOid(mbrIdOid);
			ieme.setIncomeDef((IncomeDef) session.get(IncomeDef.class, incomeDefOid));
			ieme.setOpStat(IncomeConstants.OP_STAT_GR);
			ieme.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			ieme.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			ieme.setCancelDate(endDate);
			ieme.setEntryDate(startDate);
			EntityUtil.saveOrUpdateEntity(ieme);
			session.flush();

			if (spIn.existsKey("CSV_ROW"))
				MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString("MSG_ID_OID"), spIn.getAsString("MSQ_SEQ_NO"),
						spIn.getAsString("CSV_ROW"), null);

			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP deleteIncomeExemptMember(SP spIn) throws KSPException {
		SP spOut = new SP();

		Session session = null;
		try {
			String mbrIdOid = "";

			SP mbrIdOidSP = IncomeUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("MBR_ID"), "");
			if (mbrIdOidSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

			String incomeDefOid = spIn.getAsString("INCOME_DEF_OID");
			Date startDate = spIn.existsAndNotBlank("START_DATE") ? MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("START_DATE")) : null;
			Date endDate = spIn.existsAndNotBlank("END_DATE") ? MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("END_DATE")) : null;

			if (IncomeUtil.isMbrExemptExist(mbrIdOid, incomeDefOid, startDate, endDate) == false)
				throw new KSPException(ErrorConstants.GE008_errorCode,
						"Gelir Kodu+ÜYE Koduna ait sistemde GELİRDEN BAĞIŞIK KURUM listesinde tanımlı olmalıdır");

			if (IncomeUtil.isMbrExemptEntryExist(mbrIdOid, incomeDefOid, startDate, endDate, IncomeConstants.OP_STAT_SG) == true)
				throw new KSPException(ErrorConstants.GE070_errorCode, "GE070");

			session = HibernateUtil.getSession();
			IncomeExemptMemberEntry ieme = new IncomeExemptMemberEntry();
			ieme.setMbrIdOid(mbrIdOid);
			ieme.setIncomeDef((IncomeDef) session.get(IncomeDef.class, incomeDefOid));
			ieme.setOpStat(IncomeConstants.OP_STAT_SG);
			ieme.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			ieme.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			ieme.setIncExemptMemberOid(spIn.getAsString("OID"));
			ieme.setEntryDate(startDate);
			ieme.setCancelDate(endDate);
			session.save(ieme);
			session.flush();
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
}