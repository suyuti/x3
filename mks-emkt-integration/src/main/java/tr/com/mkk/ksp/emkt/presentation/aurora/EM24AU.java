package tr.com.mkk.ksp.emkt.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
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
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.ksp.emkt.orm.EMKTBranchEntries;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class EM24AU extends AuroraScreenUI {

	/**
	 * MKK_EM24_PROCESS_APPCANC_EMKT_BRANCH_ENTRY
	 * 
	 * @param inBag
	 * @return
	 * @throws Exception
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_EM24_PROCESS_APPCANC_EMKT_BRANCH_ENTRY)
 public static CSBag processAppCancEmktBranchEntry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		String message = "";
		String purpose;
		int selectedRowCount = 0;

		try {
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			String processType = inBag.get("PROCESS_TYPE").toString();
			if (StringUtils.equals(processType, EmktConstants.OP_STAT_APPROVE)) {
				purpose = EmktConstants.PURPOSE_EM24_APPROVE_EMKT_BRANCH_PROCESS_ENTRY;
			}
			else if (StringUtils.equals(processType, EmktConstants.OP_STAT_CANCEL)) {
				purpose = EmktConstants.PURPOSE_EM24_CANCEL_EMKT_BRANCH_PROCESS_ENTRY;
			}
			else {
				purpose = EmktConstants.PURPOSE_EM24_APPROVE_EMKT_BRANCH_PROCESS_ENTRY;
			}

			SP messageSP = createMessage(inBag, KSPConstants.EMKT, purpose);
			spIn.putAll(messageSP);
			spIn.setServiceName(MksServiceEnum.EM24_PROCESS_APPCANC_EMKT_BRANCH_ENTRY);

			for (int i = 0; i < inBag.getSize("BRANCH_LIST"); i++) {
				if (inBag.get("BRANCH_LIST", i, "SELECT").toString().equals("1") && StringUtils.isNotEmpty(inBag.get("BRANCH_LIST", i, "OBJID").toString())) {
					spIn.put("ORDER_INDEX", selectedRowCount++);
					spIn.put("OBJID", inBag.get("BRANCH_LIST", i, "OBJID").toString());
					spIn.put("PROCESS_TYPE", processType);
				}
			}

			SP spOut = null;
			if (selectedRowCount == 1) {
				spOut = ServiceExecuter.execute(spIn);
			}
			else if (selectedRowCount == 0) {
				ExceptionHandler.throwCSException("Onay/Iptal işlemi için kayıt seçiniz.");
			}
			else {
				ExceptionHandler.throwCSException("Onay/İptal işlemi için tek kayıt seçilmelidir.");
			}

			if (spOut == null)
				spOut = new SP();

			if (StringUtils.equals(processType, EmktConstants.OP_STAT_APPROVE)) {
				message = " Mesajınız " + messageSP.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "Gelen Sonuç :"
						+ spOut.getAsString("SONUC_KODU") + "-" + spOut.getAsString("SONUC_ACIKLAMA") + "\n";
			}
			else if (StringUtils.equals(processType, EmktConstants.OP_STAT_CANCEL)) {
				message = " Mesajınız " + messageSP.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n";
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString("MESSAGE_ID"), message);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			message = "Mesajınız  hata aldığı için kaydedilemedi.\n";
			message += "Hata Mesajı: " + e.getMessage();
			ExceptionHandler.throwCSException(message);
		}

		return outBag;
	}

	/**
	 * MKK_EM24_GET_EMKT_BRANCH_ENTRY_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_EM24_GET_EMKT_BRANCH_ENTRY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_EM24_GET_EMKT_BRANCH_ENTRY_LIST)
 public static CSBag getEmktBranchEntryList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			String sql = "select emBrncEnt from EMKTBranchEntries emBrncEnt where emBrncEnt.opStat = :opStat ";

			Query<EMKTBranchEntries> query = session.createQuery(sql);
			query.setParameter("opStat", KSPConstants.OP_STAT_GIRIS);

			int index = 0;

			List<EMKTBranchEntries> list = query.list();

			for (EMKTBranchEntries emktBranchEntries : list) {
				outBag.put("BRANCH_LIST", index, "FUNC_TYPE", emktBranchEntries.getFuncType());
				outBag.put("BRANCH_LIST", index, "BRANCH_CODE", emktBranchEntries.getBranchCode());
				outBag.put("BRANCH_LIST", index, "BRANCH_DESC", emktBranchEntries.getBranchDesc());
				outBag.put("BRANCH_LIST", index, "BR_CITY_CODE", emktBranchEntries.getBranchCityCode());
				outBag.put("BRANCH_LIST", index, "OBJID", emktBranchEntries.getObjid());

				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}