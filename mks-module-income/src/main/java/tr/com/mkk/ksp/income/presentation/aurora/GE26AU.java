package tr.com.mkk.ksp.income.presentation.aurora;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeConstants;
import tr.com.mkk.ksp.income.orm.IncomeDef;

public class GE26AU extends AuroraScreenUI {

	/**
	 * Sistemde Kayıtlı bulunan Talimat Kodlarını ekrana listeler.
	 * 
	 * @servicename MKK_INCOME_LOAD_INCOMEDEF_INSTCODE_RELATION
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_LOAD_INCOMEDEF_INSTCODE_RELATION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_LOAD_INCOMEDEF_INSTCODE_RELATION)
 public static CSBag loadIncomeDefInstCodeRelations(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select id.incomeCode, id.incomeDesc, ic.instCode, ic.instCodeDesc, " +
					"iir.sendRcv, iir.mbrInOutSep, iir.custSubAccSep, iir.objid " +
					"from IncomeDefInstCodeRelation iir, InstructionCode ic, IncomeDef id " +
					"where iir.incomeDefOid = id.objid " +
					"and iir.instCodeOid = ic.objid " +
					"order by id.incomeCode, ic.instCode ");
			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] obj = (Object[]) list.get(i);
				outBag.put("TABLE", i, "INCOME_CODE", obj[0].toString() + " - " + obj[1].toString());
				outBag.put("TABLE", i, "INST_CODE", obj[2].toString() + " - " + obj[3].toString());
				if (obj[4].toString().equals("G"))
					outBag.put("TABLE", i, "SEND_RCV", "Gönderen");
				else if (obj[4].toString().equals("A"))
					outBag.put("TABLE", i, "SEND_RCV", "Alan");
				if (obj[5].toString().equals("I"))
					outBag.put("TABLE", i, "MBR_INOUT_SEP", "Üye içi");
				else if (obj[5].toString().equals("D"))
					outBag.put("TABLE", i, "MBR_INOUT_SEP", "Üyeler arası");
				if (obj[6].toString().equals("E"))
					outBag.put("TABLE", i, "CUST_SUBACC_SEP", "Evet");
				else if (obj[6].toString().equals("H"))
					outBag.put("TABLE", i, "CUST_SUBACC_SEP", "Hayır");
				outBag.put("TABLE", i, "OBJID", obj[7].toString());
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * Gelir - talimat kodu bağlntı ekleme işlevini karşılar.
	 * 
	 * @servicename MKK_INCOME_ADD_INCOMEDEF_INSTCODE_RELATION
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_ADD_INCOMEDEF_INSTCODE_RELATION)
 public static CSBag addIncomeDefInstCodeRelation(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spOut = new SP();

		try {

			SP message = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, IncomeConstants.GE26_PURPOSE_NEW_INC_INST_REL);
			spOut.putAll(message);
			spOut.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spOut.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			spOut.put("TYPE", KSPConstants.GELIR_ISLEMLERI);
			spOut.put("PURPOSE", IncomeConstants.GE26_PURPOSE_NEW_INC_INST_REL);
			spOut.put("INCOME_CODE", inBag.get("INCOME_CODE").toString().trim());
			spOut.put("INST_CODE", inBag.get("INST_CODE").toString().trim());
			spOut.put("SEND_RCV", inBag.get("SEND_RCV").toString().trim());
			spOut.put("MBR_INOUT_SEP", inBag.get("MBR_INOUT_SEP").toString().trim());
			spOut.put("CUST_SUBACC_SEP", inBag.get("CUST_SUBACC_SEP").toString().trim());
			spOut.setServiceName(MksServiceEnum.SERVICE_INCOME_ADD_INCOMEDEF_INSTCODE_RELATION);
			ServiceExecuter.executeInNewTx(spOut);

			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Gelir - talimat kodu bağlntı silme işlevini karşılar.
	 * 
	 * @servicename MKK_INCOME_DELETE_INCOMEDEF_INSTCODE_RELATION
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_DELETE_INCOMEDEF_INSTCODE_RELATION)
 public static CSBag deleteIncomeDefInstCodeRelation(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spOut = new SP();
		StringBuilder errMsg = new StringBuilder();

		try {

			SP message = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, IncomeConstants.GE26_PURPOSE_DELETE_INC_INST_REL);
			spOut.putAll(message);
			spOut.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spOut.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			spOut.put("TYPE", KSPConstants.GELIR_ISLEMLERI);
			spOut.put("PURPOSE", IncomeConstants.GE26_PURPOSE_DELETE_INC_INST_REL);
			boolean isSelected = false;

			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECTION").toString().equals("1")) {
					isSelected = true;
					spOut.put("OBJID", inBag.get("TABLE", i, "OBJID").toString().trim());
					spOut.setServiceName(MksServiceEnum.SERVICE_INCOME_DELETE_INCOMEDEF_INSTCODE_RELATION);

					try {
						ServiceExecuter.executeInNewTx(spOut);
					}
					catch (Exception e) {
						errMsg.append("\n" + (i + 1) + ". kayıt hata aldı. Hata: " + e.getLocalizedMessage());
					}
				}
			}

			if (isSelected == false) {
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz!");
			}
			createScreenMessage(outBag, "Mesajınız " + spOut.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir. " + errMsg.toString());

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * @servicename MKK_INCOME_FILL_COMBOS
	 * @param inBag
	 * @return LIST
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_FILL_COMBOS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_FILL_COMBOS)
 public static CSBag fillCombos(CSBag inbag) throws CSException {
		CSBag outbag = new CSBag();
		Session session = null;

		try {
			SP instCodeSp = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.INSTRUCTION_GET_INSTRUCTION_CODES));
			for (int i = 0; i < instCodeSp.getSize("LIST"); i++) {
				outbag.put("LIST", i, 0, instCodeSp.getAsString("LIST", i, "INST_CODE"));
				outbag.put("LIST", i, 1, instCodeSp.getAsString("LIST", i, "INST_CODE") + " - " + instCodeSp.getAsString("LIST", i, "INST_DESC"));
			}

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select id from IncomeDef id order by id.incomeCode ");
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				IncomeDef id = (IncomeDef) list.get(i);
				outbag.put("LIST2", i, 0, id.getIncomeCode());
				outbag.put("LIST2", i, 1, id.getIncomeCode() + " - " + id.getIncomeDesc());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outbag;
	}

}