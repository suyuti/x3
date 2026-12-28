/*
 * Created on 25.Şub.2004
 * 
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.transfer.presentation.aurora;

import java.util.HashMap;
import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.orm.DirectTransException;
import tr.com.mkk.ksp.transfer.orm.SecAcceptancePolicy;

public class KT72AU extends AuroraScreenUI {
	protected void validate(CSBag inbag) throws CSException {
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT72_ADD_DIRECT_TRANS_EXCP)
	public static CSBag addDirectTransExcp(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			SP spin = createMessage(inBag, KSPConstants.KIYMET_TRANSFER, TransferConstants.PURPOSE_NEW_DIRECT_TRANS_EXCEPTION);
			
			checkIfDuplicateExistsInTables(inBag);
			checkIfEmptyColumnsExistInTables(inBag);
			
			spin.put("FOR_MEMBER_ID", inBag.get("UYGULANAN_UYE").toString());
			spin.put("MEMBER_ID", inBag.get("UYGULAYAN_UYE").toString());
			
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				
				if (inBag.get("TABLE", i, "SELECT").toString().equals("1")) {
					spin.put("ORDER_INDEX", i + 1);
					spin.put("ACC_NO", inBag.get("TABLE", i, "ALICI_HESAP_NO").toString());
					
					if (inBag.get("DOGRUDAN_UYE_POLITIKA").toInteger() == 1) 
						spin.put("DOGRUDAN_YATIRIMCI_POLITIKA", "N");
					
					else 
						spin.put("DOGRUDAN_YATIRIMCI_POLITIKA", "Y");
					
					spin.setServiceName(MksServiceEnum.PARAMETER_ADD_DIRECT_TRANS_EXCP);
					
					ServiceExecuter.execute(spin);
					
					// if we are here, everything is ok!
					outBag.put("CORE_MESSAGE",         spin.getAsString("MESSAGE_ID") + " nolu emir başarıyla kaydedilmiştir");
					outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
				}

			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT72_DELETE_DIRECT_TRANS_EXCP)
	public static CSBag deleteDirectTransExcp(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = null;

		try {
			spin = createMessage(inBag, KSPConstants.KIYMET_TRANSFER, TransferConstants.PURPOSE_CANCEL_DIRECT_TRANS_EXCEPTION);
			spin.put("FOR_MEMBER_ID", inBag.get("UYGULANAN_UYE").toString());
			spin.put("MEMBER_ID", inBag.get("UYGULAYAN_UYE").toString());
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECT").toString().equals("1")) {
					if (inBag.get("TABLE", i, "ALICI_HESAP_NO") == null || inBag.get("TABLE", i, "ALICI_HESAP_NO").toString().equals("")) {
						ExceptionHandler.throwCSException("Alıcı hesap no alanı dolu olmalıdır.");
					}
					spin.put("ORDER_INDEX", i + 1);
					spin.put("ACC_NO", inBag.get("TABLE", i, "ALICI_HESAP_NO").toString());
					spin.setServiceName(MksServiceEnum.PARAMETER_DELETE_DIRECT_TRANS_EXCP);
					ServiceExecuter.execute(spin);
					outBag.put("CORE_MESSAGE", spin.getAsString("MESSAGE_ID") + " nolu emir başarıyla kaydedilmiştir");
					outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
				}

			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	private static void checkIfEmptyColumnsExistInTables(CSBag inBag) throws KSPException, CSException {
		int numberRowsTable = inBag.getSize("TABLE");

		for (int i = 0; i < numberRowsTable; i++) {

			if (inBag.get("TABLE", i, "ALICI_HESAP_NO").toString().equals(""))
				throw new KSPException(ErrorConstants.KT89_errorCode, "Alıcı hesap no alanı dolu olmalıdır.");

		}
	}

	private static void checkIfDuplicateExistsInTables(CSBag inBag) throws KSPException, CSException {

		int numberRowsTable     = inBag.getSize("TABLE");
		String dogrudanTransfer = "";
		HashMap<String, String> aMap = new HashMap<String, String>();

		for (int i = 0; i < numberRowsTable; i++) {

			if (!aMap.containsKey(inBag.get("TABLE", i, "ALICI_HESAP_NO").toString())) 
				aMap.put(inBag.get("TABLE", i, "ALICI_HESAP_NO").toString(), dogrudanTransfer);
			
			else 
				throw new KSPException(ErrorConstants.KT019_errorCode, inBag.get("TABLE", i, "ALICI_HESAP_NO").toString() + " hesap numarasını içeren birden fazla kayıt var", new String[] { inBag.get("TABLE", i, "ALICI_HESAP_NO").toString() });
		}
		
	}

	// MKK_KT28_READ_000
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT72_LOAD_TABLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT72_LOAD_TABLE)
	public static CSBag loadTable(CSBag inBag) throws Exception, CSException {

		CSBag outbag = new CSBag();
		Session session = null;
		SP tmpSP = new SP();
		try {
			session = HibernateUtil.getSession();
			String memberID = inBag.get("UYGULAYAN_UYE").toString();

			String forMemberID = inBag.get("UYGULANAN_UYE").toString();

			tmpSP.put("MEMBER_ID", memberID);
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);

			String memberOid = ServiceExecuter.execute(tmpSP).getAsString("MBR_OID");

			tmpSP.put("MEMBER_ID", forMemberID);
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);

			String forMemberOid = ServiceExecuter.execute(tmpSP).getAsString("MBR_OID");

			Query qt = session.createQuery("select dte from DirectTransException dte "
					+ " where dte.memberByForMbrIdOid = :forMemberOid "
					+ "   and dte.memberByMbrIdOid = :memberOid ");
			qt.setParameter("forMemberOid", forMemberOid);
			qt.setParameter("memberOid", memberOid);

			Iterator<?> it = qt.iterate();
			SP invSP = new SP();
			int i = 0;
			while (it.hasNext()) {
				DirectTransException dte = (DirectTransException) it.next();
				tmpSP.clear();
				tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tmpSP.put("OID", dte.getAccount());
				outbag.put("TABLE", i, "ALICI_HESAP_NO", ServiceExecuter.execute(tmpSP).getAsString("ACC_NO"));
				outbag.put("TABLE", i, "DOGRUDAN_KIYMET_TRANSFER", 1);
				invSP.clear();
				invSP.put("ACC_OID", dte.getAccount());
				invSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
				invSP = ServiceExecuter.execute(invSP);

				if (invSP.existsKey("LIST", 0, "FIRST_NAME")) {
					outbag.put("TABLE", i, "NAME", invSP.getAsString("LIST", 0, "FIRST_NAME"));
				}
				else
					outbag.put("TABLE", i, "NAME", " ");
				if (invSP.existsKey("LIST", 0, "LAST_NAME")) {
					outbag.put("TABLE", i, "SURNAME", invSP.getAsString("LIST", 0, "LAST_NAME"));
				}
				else
					outbag.put("TABLE", i, "SURNAME", " ");
				if (invSP.existsKey("LIST", 0, "TITLE")) {
					outbag.put("TABLE", i, "TITLE", invSP.getAsString("LIST", 0, "TITLE"));
				}
				else
					outbag.put("TABLE", i, "TITLE", " ");

				i++;
			}

			qt = session.createQuery("select secPol from SecAcceptancePolicy as secPol " +
					"where (secPol.policyChangeDate, secPol.memberByForMbrIdOid, secPol.memberByMbrIdOid) in " +
					"(select max(sap.policyChangeDate),sap.memberByForMbrIdOid,sap.memberByMbrIdOid from SecAcceptancePolicy as sap " +
					"where sap.memberByForMbrIdOid =:forMemberOid and sap.memberByMbrIdOid =:memberOid " +
					"and trunc(sap.policyChangeDate) < to_date(:today, 'YYYYMMDD') group by sap.memberByMbrIdOid, sap.memberByForMbrIdOid)");

			qt.setParameter("forMemberOid", forMemberOid);
			qt.setParameter("memberOid", memberOid);
			qt.setParameter("today", new MKKDateTime(true).toDateString());

			Iterator<?> iter = qt.iterate();
			SecAcceptancePolicy secAppPol = null;
			if (iter.hasNext())
				secAppPol = (SecAcceptancePolicy) iter.next();
			// bugün değişiklik yapılmış mı?
			Query<?> querySec = session
					.createQuery("select sap.policyChangeDate,sap.memberByForMbrIdOid,sap.memberByMbrIdOid from SecAcceptancePolicy as sap " +
							"where sap.memberByForMbrIdOid =:uygulananOid and sap.memberByMbrIdOid =:uygulayanOid " +
							"and trunc(sap.policyChangeDate) = to_date(:today, 'YYYYMMDD')");

			querySec.setParameter("uygulananOid", forMemberOid);
			querySec.setParameter("uygulayanOid", memberOid);
			querySec.setParameter("today", new MKKDateTime(true).toDateString());
			
			Iterator<?> iterator = querySec.iterate();
			if (iterator.hasNext()) {
				outbag.put("TODAY_CHANGED", "YES");
			}

			try {
				if (secAppPol != null && secAppPol.getDirectSecTrans().equals("Y"))
					outbag.put("DOGRUDAN_UYE_POLITIKA", 1);
				else
					outbag.put("DOGRUDAN_UYE_POLITIKA", 0);
			}
			catch (Exception e) {
				outbag.put("DOGRUDAN_UYE_POLITIKA", 0);
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outbag;
	}
}