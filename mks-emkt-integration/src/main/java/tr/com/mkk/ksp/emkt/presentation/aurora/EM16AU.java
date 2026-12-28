/*
 * Created on 13.Ara.2006
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.emkt.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.ksp.emkt.internal.EmktUtil;

/**
 * @author osari
 *
 */
public class EM16AU extends AuroraScreenUI implements EmktConstants {

	/**
	 * Giriş durumundaki giden depo devir listesini ekrana gonderir.
	 * 
	 * DIBS_EM_EM16_GET_DEBIT_LIST
	 * 
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_EM_EM16_GET_DEBIT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_EM_EM16_GET_DEBIT_LIST)
 public static CSBag getDebitList(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ds.objid, mbr.mbrId, aim.mbrAccNo, im.mic.mic, im.isin.isin, sad.addDefCode, ds.amount ");
			queryBuilder.append("  from EmktDirectSecurityOps as ds, IsinsMic as im, Member as mbr, AccsInMbr as aim, SecAdditionalDef as sad ");
			queryBuilder.append(" where ds.isinMicOid = im.objid");
			queryBuilder.append("   and ds.debitCreditFlag = 'D'");
			queryBuilder.append("   and ds.mbrIdOid = mbr.objid");
			queryBuilder.append("   and mbr.objid = aim.memberByMbrIdOid.objid");
			queryBuilder.append("   and aim.account.objid=ds.csdAccIdOid");
			queryBuilder.append("   and ds.addDefCodeOid = sad.objid");
			queryBuilder.append("   and ds.opCode='DZ'");
			queryBuilder.append("   and ds.objid = :debitObjid");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter("debitObjid", inBag.get("DEBIT_OBJID").toString());

			Object[] row;
			List<Object[]> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				row = list.get(i);

				outBag.put("TABLE", i, "OBJ_ID", row[0] == null ? "" : row[0].toString());
				outBag.put("TABLE", i, "MBR_ID", row[1] == null ? "" : row[1].toString());
				outBag.put("TABLE", i, "ACC_NO", row[2] == null ? "" : row[2].toString());
				outBag.put("TABLE", i, "MIC", row[3] == null ? "" : row[3].toString());
				outBag.put("TABLE", i, "ISIN", row[4] == null ? "" : row[4].toString());
				outBag.put("TABLE", i, "ADD_DEF_CODE", row[5] == null ? "" : row[5].toString());
				outBag.put("TABLE", i, "AMOUNT", row[6] == null ? "" : row[6].toString());

				SP balanceIn = new SP();
				balanceIn.put("MEMBER_CODE", row[1] == null ? "" : row[1].toString());
				balanceIn.put("ISIN", row[4] == null ? "" : row[4].toString());
				balanceIn.put("ACCOUNT_ID", "DBDEPO");
				balanceIn.put("SUBACCOUNT_ID", "SERB");
				balanceIn.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_DIBS);
				balanceIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_ACCOUNT_IN_MEMBER_BALANCE);
				balanceIn = ServiceExecuter.execute(balanceIn);

				if (new BigDecimal(balanceIn.getAsString("BALANCE", i, "BALANCE")).compareTo(new BigDecimal("0")) > 0)
					outBag.put("TABLE", i, "BALANCE", balanceIn.getAsString("BALANCE", i, "BALANCE"));
				else
					outBag.put("TABLE", i, "BALANCE", "0");
			}
		}
		catch (HibernateException e) {
			ExceptionHandler.throwCSException("Data yapısında Database ile yapısal farklılık var.." + e.getMessage());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Ekran tarafından YATIRIMCI PORTFÖY tuşunu karşılayan service
	 * 
	 * DIBS_EM_PORTFOY_AKTAR_EM16
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_EM_PORTFOY_AKTAR_EM16, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_EM_PORTFOY_AKTAR_EM16)
 public static CSBag getBalance(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP balanceIn = new SP();
		SP balanceOut = new SP();
		try {
			if (inBag.existsBagKey("MEMBER_CODE") && !inBag.get("MEMBER_CODE").toString().equals("")) {
				EmktUtil.call_ACCOUNT_GET_MEMBER_AND_CHECK_DEFINED(inBag.get("MEMBER_CODE").toString());
			}

			if (inBag.existsBagKey("ISIN") && !inBag.get("ISIN").toString().equals("")) {
				EmktUtil.call_IS_ISIN_DEFINED(inBag.get("ISIN").toString());
			}

			balanceIn.put("MEMBER_CODE", inBag.get("MEMBER_CODE").toString());
			balanceIn.put("ISIN", inBag.get("ISIN").toString());
			balanceIn.put("ACCOUNT_ID", "DBDEPO");
			balanceIn.put("SUBACCOUNT_ID", "SERB");
			balanceIn.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_DIBS);
			balanceIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_ACCOUNT_IN_MEMBER_BALANCE);

			try {
				balanceOut = ServiceExecuter.execute(balanceIn);
			}
			catch (KSPException e) {
				handleException(e);
			}

			String degerVar = "N";
			int index = 0;
			for (int i = 0; i < balanceOut.getSize("BALANCE"); i++) {
				if (new BigDecimal(balanceOut.getAsString("BALANCE", i, "BALANCE")).compareTo(new BigDecimal("0")) > 0) {
					outBag.put("TABLE", index, "MIC", balanceOut.getAsString("BALANCE", i, "MIC"));
					outBag.put("TABLE", index, "ISIN", balanceOut.getAsString("BALANCE", i, "ISIN"));
					outBag.put("TABLE", index, "ADD_DEF_CODE", balanceOut.getAsString("BALANCE", i, "ADD_DEF_CODE"));
					outBag.put("TABLE", index, "BALANCE", balanceOut.getAsString("BALANCE", i, "BALANCE"));
					outBag.put("TABLE", index, "ACC_NO", "DBDEPO");
					outBag.put("TABLE", index, "MBR_ID", balanceOut.getAsString("BALANCE", i, "MBR_ID"));

					index++;
					degerVar = "Y";
				}
			}
			if (degerVar.equals("N")) {
				ExceptionHandler.throwCSException("Seçilen Hesap ve Alt hesap için bakiye bilgisi bulunamadı...");
			}

			outBag.put("BAKIYE_VAR", degerVar);
		}
		catch (NumberFormatException e) {
			ExceptionHandler.throwCSException("Hesap no uygun değil");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Gelen DIBS Depo Devir mesajının onaylanmasını sağlar.
	 * 
	 * DIBS_DB12AU_CONFIRM_TRANS_INCOMING
	 *
	 * @author osari
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.DIBS_EM_EM16_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			boolean kayit_var_mi = false;
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "IS_SELECTED").toString().equals("1")) {
					kayit_var_mi = true;
					i = inBag.getSize("TABLE");
				}
			}
			// tabloda emirler geliyorsa;
			if (!kayit_var_mi) {
				ExceptionHandler.throwCSException("'İşlemi gerçekleştirebilmek için tablodan satırbaşındaki kutucuk işaretlenerek kayıt seçilmelidir.");
			}

			// Mesaj kayıt işlemi..
			String purpose = "";
			if (inBag.get("DEBIT_OBJID").toString().equals(""))
				purpose = "NEW_EMKT_DKBB_ENTRY";
			else if (!inBag.get("DEBIT_OBJID").toString().equals(""))
				purpose = "UPDATE_EMKT_DKBB_ENTRY";

			SP messageSP = createMessage(inBag, KSPConstants.EMKT, purpose);

			SP spin = new SP();
			spin.putAll(messageSP);

			// emir numarası vermek için
			int orderIndex = 1;

			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "IS_SELECTED").toString().equals("1")) {

					spin.setServiceName(MksServiceEnum.DIBS_EMKT_PROCESS_EMKT_DKBB_ENTRY);
					spin.put("PURPOSE", purpose);
					spin.put("MIC", inBag.get("TABLE", i, "MIC").toString());
					spin.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
					spin.put("ADD_DEF_CODE", inBag.get("TABLE", i, "ADD_DEF_CODE").toString());
					spin.put("BALANCE", inBag.get("TABLE", i, "BALANCE").toString());
					spin.put("ACC_NO", inBag.get("TABLE", i, "ACC_NO").toString());
					spin.put("MBR_ID", inBag.get("TABLE", i, "MBR_ID").toString());
					spin.put("AMOUNT", inBag.get("TABLE", i, "AMOUNT").toString());
					spin.put("ORDER_INDEX", orderIndex);
					spin.put("DEBIT_OBJID", inBag.get("DEBIT_OBJID").toString());

					ServiceExecuter.execute(spin);

					orderIndex++;
				}
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}