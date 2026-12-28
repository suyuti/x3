/*
 * Created on 08.Mar.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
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

public class GE27AU extends AuroraScreenUI {

	/**
	 * Onaylanacak Talimat Kodlarını ekrana listeler.
	 * 
	 * @servicename: MKK_INCOME_LOAD_INCOMEDEF_INSTCODE_RELATION_ENTRY
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_LOAD_INCOMEDEF_INSTCODE_RELATION_ENTRY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_LOAD_INCOMEDEF_INSTCODE_RELATION_ENTRY)
 public static CSBag loadIncomeDefInstCodeRelationEntry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			Query<?> query = null;
			session = HibernateUtil.getSession();

			if (inBag.get("OP_STAT").toString().equals(KSPConstants.OP_STAT_SILME_GIRIS)) {

				query = session.createQuery("select id.incomeCode, id.incomeDesc, ic.instCode, ic.instCodeDesc, " +
						"iir.sendRcv, iir.mbrInOutSep, iir.custSubAccSep, iire.objid " +
						"from IncomeDefInstCodeRelationEntry iire, IncomeDefInstCodeRelation iir, InstructionCode ic, IncomeDef id " +
						"where iir.objid = iire.incInstcodeRelationOid " +
						"and iir.incomeDefOid = id.objid " +
						"and iir.instCodeOid = ic.objid " +
						"and iire.opStat =:opStat " +
						"order by id.incomeCode, ic.instCode ");

				query.setParameter("opStat", KSPConstants.OP_STAT_SILME_GIRIS);
			}
			else {

				query = session.createQuery("select id.incomeCode, id.incomeDesc, ic.instCode, ic.instCodeDesc, " +
						"iir.sendRcv, iir.mbrInOutSep, iir.custSubAccSep, iir.objid " +
						"from IncomeDefInstCodeRelationEntry iir, InstructionCode ic, IncomeDef id " +
						"where iir.incomeDefOid = id.objid " +
						"and iir.instCodeOid = ic.objid " +
						"and iir.opStat =:opStat " +
						"order by id.incomeCode, ic.instCode ");

				query.setParameter("opStat", KSPConstants.OP_STAT_GIRIS);
			}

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
	 * @servicename MKK_INCOME_APPROVE_INCOMEDEF_INSTCODE_RELATION
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_APPROVE_INCOMEDEF_INSTCODE_RELATION)
 public static CSBag approveIncomeDefInstCodeRelation(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spOut = new SP();
		StringBuilder errMsg = new StringBuilder();

		try {

			SP message = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, IncomeConstants.GE27_PURPOSE_APPROVE_INC_INST_REL);
			spOut.putAll(message);
			spOut.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spOut.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			spOut.put("TYPE", KSPConstants.GELIR_ISLEMLERI);
			spOut.put("PURPOSE", IncomeConstants.GE27_PURPOSE_APPROVE_INC_INST_REL);
			boolean isSelected = false;
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECTION").toString().equals("1")) {
					isSelected = true;
					spOut.put("OBJID", inBag.get("TABLE", i, "OBJID").toString().trim());
					spOut.setServiceName(MksServiceEnum.INCOME_GE27_APPROVE_INSTCODE_RELATION);
					try {
						ServiceExecuter.executeInNewTx(spOut);
					}
					catch (Exception e) {
						errMsg.append("\n" + (i + 1) + ". kayıt hata aldı. Hata: " + e.getLocalizedMessage());
					}
				}
			}

			if (isSelected == false) {
				ExceptionHandler.throwCSException("Onay işlemi için en az bir kayıt seçilmelidir.");
			}
			createScreenMessage(outBag, "Mesajınız " + spOut.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir. " + errMsg.toString());
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Gelir - talimat kodu bağlntı silme işlevini karşılar.
	 * 
	 * @servicename MKK_INCOME_CANCEL_INCOMEDEF_INSTCODE_RELATION
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_CANCEL_INCOMEDEF_INSTCODE_RELATION)
 public static CSBag cancelIncomeDefInstCodeRelation(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spOut = new SP();
		StringBuilder errMsg = new StringBuilder();
		try {
			SP message = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, IncomeConstants.GE27_CANCEL_INC_INST_REL);
			spOut.putAll(message);
			spOut.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spOut.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			spOut.put("TYPE", KSPConstants.GELIR_ISLEMLERI);
			spOut.put("PURPOSE", IncomeConstants.GE27_CANCEL_INC_INST_REL);

			boolean isSelected = false;
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECTION").toString().equals("1")) {
					isSelected = true;
					spOut.put("OBJID", inBag.get("TABLE", i, "OBJID").toString().trim());
					spOut.setServiceName(MksServiceEnum.INCOME_GE27_CANCEL_INSTCODE_RELATION);
					try {
						ServiceExecuter.executeInNewTx(spOut);
					}
					catch (Exception e) {
						errMsg.append("\n" + (i + 1) + ". kayıt hata aldı. Hata: " + e.getLocalizedMessage());
					}
				}
			}

			if (isSelected == false) {
				ExceptionHandler.throwCSException("Silme işlemi için en az bir kayıt seçilmelidir.");
			}
			createScreenMessage(outBag, "Mesajınız " + spOut.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir. " + errMsg.toString());
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}