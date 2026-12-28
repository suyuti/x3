package tr.com.mkk.ksp.account;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.AccBicCode;

@Component(name = MksComponent.Account)
public class TH100 implements KSPConstants {

	public static SP listAccBicCode(SP spIn) throws KSPException {

		Session session = null;
		SP outSp = new SP();

		try {

			session = HibernateUtil.getSession();
			int k = 0;

			Query<?> query = session.createQuery("select a from AccBicCode a where a.isActive=:isActive");
			query.setParameter("isActive", KSPConstants.IS_ACTIVE_AKTIF);
			List<?> lstAccBicCode = query.list();

			for (int i = 0; i < lstAccBicCode.size(); i++) {

				AccBicCode accBicCodes = (AccBicCode) lstAccBicCode.get(i);

				SP tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put("ACC_OID", accBicCodes.getCsdAccIdOid());
				SP tempSpOut = ServiceExecuter.execute(tempSp);

				if (!(tempSpOut.isEmpty()) && (accBicCodes.getIsActive().equals(KSPConstants.IS_ACTIVE_AKTIF))
						&& (!spIn.existsAndNotBlank("UYE_KODU") || tempSpOut.getAsString("MEMBER_ID").equals(spIn.getAsString("UYE_KODU")))) {

					outSp.put("LIST", k, "OBJID", accBicCodes.getObjid());
					outSp.put("LIST", k, "BIC_CODE", accBicCodes.getBicCode());
					outSp.put("LIST", k, "UYE_KODU", tempSpOut.get("MEMBER_ID").toString());
					outSp.put("LIST", k, "HESAP_NO", tempSpOut.get("ACC_NO").toString());
					outSp.put("LIST", k, "TANIM_TARIH", accBicCodes.getStartDate().toString());
					k++;
				}
			}

		}
		catch (Exception kspe) {
			ExceptionHandler.throwException(kspe);
		}

		return outSp;
	}

	public static SP addAccBicCode(SP spIn) throws KSPException {

		Session session = null;
		SP outSp = new SP();
		Iterator<?> it = null;

		try {

			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			tempSp.put("MEMBER_ID", spIn.getAsString("UYE_KODU"));
			tempSp.put("ACC_NO", spIn.getAsString("HESAP_NO"));
			SP tempSpOut = ServiceExecuter.execute(tempSp);

			session = HibernateUtil.getSession();
		
        	Query<?> query = session.createQuery("select a from AccBicCode a where a.csdAccIdOid=:csdAccIdOid and a.bicCode=:bicCode and a.isActive=:isActive");
        	
        	query.setParameter("csdAccIdOid", tempSpOut.getAsString("ACC_OID"));
			query.setParameter("bicCode", spIn.getAsString("BIC_CODE"));
			query.setParameter("isActive", "A" );
			

			it = query.iterate();

			if (it.hasNext()) {
				throw new KSPException(ErrorConstants.TH400_errorCode, "Eklenmek istenen BicCode bu hesap için tanımlıdır.");

			}

			AccBicCode newBicCode = new AccBicCode();
			newBicCode.setCsdAccIdOid(tempSpOut.getAsString("ACC_OID"));
			newBicCode.setBicCode(spIn.getAsString("BIC_CODE"));
			newBicCode.setIsActive("A");
			newBicCode.setStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
			session.save(newBicCode);
			session.flush();


		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	public static SP deleteAccBicCode(SP spIn) throws KSPException {

		Session session = null;
		SP outSp = new SP();

		try {

			session = HibernateUtil.getSession();

            Query<?> query = session.createQuery("select accBicCodes from AccBicCode accBicCodes where accBicCodes.objid=:objid ");
			query.setParameter("objid", spIn.getAsString("OBJID"));

			List<?> lstAccBiceCode = query.list();

			AccBicCode accBicCodeLst = (AccBicCode) lstAccBiceCode.get(0);

			if (!(lstAccBiceCode.size() > 0)) {

				throw new KSPException(ErrorConstants.TH402_errorCode, "Silinmek istenen kayıt sistemde kayıtlı olmalıdır.");

			}
			accBicCodeLst.setIsActive("P");
			session.update(accBicCodeLst);
			session.flush();
			session.evict(accBicCodeLst);

		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	/**
	 * ACCOUNT_TH100_BIC_DEFINITION_CSV
	 * 
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH100_BIC_DEFINITION_CSV)
	public SP processBicDefinitionCSV(SP spin) throws KSPException {

		CsvReader csv = CsvReader.parse(spin.getAsString("CSV"));

		try {
			spin.remove("CSV");
			SP spService = new SP(spin);

			while (csv.readRecord()) {
				spService.put("ORDER_INDEX", csv.get(0));
				spService.put("MEMBER_ID", csv.get(1));
				spService.put("MBR_ACC_NO", csv.get(2));
				spService.put("BIC_CODE", csv.get(3));
				spService.put("PROCESS_TYPE", csv.get(4));
				spService.put("CSV_ROW", csv.getRawRecord());
				spService.setServiceName(MksServiceEnum.ACCOUNT_TH100_BIC_DEFINITION);

				ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			csv.close();
		}

		return new SP();

	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_TH100_BIC_DEFINITION<br>
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH100_BIC_DEFINITION)
	public SP addOrDelBicDefinition(SP inBag) throws KSPException {
		String csvRow = inBag.getAsString("CSV_ROW");
		String msgOID = inBag.getAsString("MESSAGE_OID");
		String seqNo = (inBag.existsKey("ORDER_INDEX")) ? inBag.getAsString("ORDER_INDEX") : "1";

		try {
			String processType = inBag.get("PROCESS_TYPE").toString();
			String memberID = inBag.get("MEMBER_ID").toString();
			String mbrAccNO = inBag.get("MBR_ACC_NO").toString();
			String bicCode = inBag.get("BIC_CODE").toString();

			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			tempSp.put("MEMBER_ID", memberID);
			tempSp.put("ACC_NO", mbrAccNO);
			SP tempSpOut = ServiceExecuter.execute(tempSp);

			Session session = HibernateUtil.getSession();

			Query<AccBicCode> query = session.createQuery("select a from AccBicCode a where a.csdAccIdOid=:csdAccIdOid and a.bicCode=:bicCode and a.isActive=:isActive");
			query.setParameter("csdAccIdOid", tempSpOut.getAsString("ACC_OID"));
			query.setParameter("bicCode", bicCode);
			query.setParameter("isActive", KSPConstants.ACTIVE);
			List<AccBicCode> lstAccBiceCode = query.list();

			if (StringUtils.equals(processType, KSPConstants.TH100_CSV_ADD)) {
				if (!lstAccBiceCode.isEmpty())
					throw new KSPException(ErrorConstants.TH400_errorCode, "Eklenmek istenen BicCode bu hesap için tanımlıdır.");

				AccBicCode newBicCode = new AccBicCode();
				newBicCode.setCsdAccIdOid(tempSpOut.getAsString("ACC_OID"));
				newBicCode.setBicCode(bicCode);
				newBicCode.setIsActive(KSPConstants.ACTIVE);
				newBicCode.setStartDate(new MKKDateTime(true).getTime());
				session.save(newBicCode);
				session.flush();
			}
			else if (StringUtils.equals(processType, KSPConstants.TH100_CSV_DELETE)) {
				if (lstAccBiceCode.isEmpty())
					throw new KSPException(ErrorConstants.TH402_errorCode, "Silinmek istenen kayıt sistemde kayıtlı olmalıdır.");

				AccBicCode accBicCode = lstAccBiceCode.get(0);
				accBicCode.setIsActive(KSPConstants.PASSIVE);
				session.update(accBicCode);
				session.flush();
				session.evict(accBicCode);
			}

			MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);

		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, e);
			ExceptionHandler.throwException(e);
		}


		return new SP();
	}

}
