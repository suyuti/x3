package tr.com.mkk.ksp.sdd;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_CODE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_STAT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_END_DATE;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.sdd.internal.SddConstants;
import tr.com.mkk.ksp.sdd.internal.SddUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * TE130 Temerrut Islemlerine Basla
 */
@Component(name = MksComponent.SDD)
public class TE130 {

	/**
	 * <b>Servis adi: </b>SDD_START_SEC_DEFAULTS_BISTECH <br>
	 * <b>Amac: </b>Bu işlem, gerçekleşmemiş alım satım talimatlarını bulup iptal eder ve iptal edilen adet kadar temerrüt talimatları oluşturur. <br>
	 * <b>Spec: </b>TE130 (https://confluence.mkk.com.tr/pages/viewpage.action?pageId=47127048) <br>
	 * <b>Input: </b>MESSAGE_OID <br>
	 * <b>Output:</b>
	 * 
	 * @param spIn
	 * @return new SP()
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.SDD_START_SEC_DEFAULTS_BISTECH)
	public SP processOrder(SP spIn) throws KSPException {
		int orderCount = 0;
		
		try {
			List<String> instStatList = new ArrayList<>();
			instStatList.add(KSPConstants.BAKIYE_BEKLEYEN);
			instStatList.add(KSPConstants.ON_GIRIS);
			instStatList.add(KSPConstants.SARTLI_BLOKE);
			instStatList.add(KSPConstants.SARTLI_TAKAS);
			instStatList.add(KSPConstants.BAKIYE_HAZIR);

			List<String> instCodeListDateCriteria = new ArrayList<>();
			instCodeListDateCriteria.add(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI);
			instCodeListDateCriteria.add(KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI);
			instCodeListDateCriteria.add(KSPConstants.OPSIYON_TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI);

			List<String> instCodeList = new ArrayList<>();
			instCodeList.add(KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
			instCodeList.add(KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI);
			instCodeList.add(KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
			instCodeList.add(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI);
			instCodeList.add(KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI);
			instCodeList.add(KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI);
			instCodeList.add(KSPConstants.SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU);
			instCodeList.add(KSPConstants.BRUT_SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU);
			instCodeList.add(KSPConstants.SAKLAMACI_KURUM_ALACAKLI);
			instCodeList.add(KSPConstants.BRUT_SAKLAMACI_KURUM_ALACAKLI);
			instCodeList.add(KSPConstants.AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU);
			instCodeList.add(KSPConstants.BRUT_AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU);
			instCodeList.add(KSPConstants.TEMERRUT_SOZLESME_BORC_KAPATMA);
			instCodeList.add(KSPConstants.AK_ISLEMCI_SAKLAMACI_ALACAKLI);
			instCodeList.add(KSPConstants.BRUT_AK_ISLEMCI_SAKLAMACI_ALACAKLI);
			instCodeList.add(KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU);
			instCodeList.add(KSPConstants.BRUT_ARACI_KURUM_TAKASBANK_BORCLU);
			instCodeList.add(KSPConstants.REPO_ARACI_KURUM_TAKASBANK_BORCLU);
			instCodeList.add(KSPConstants.REPO_ARACI_KURUM_MAHSUP_BORC_KAPATMA);
			instCodeList.add(KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI);
			instCodeList.add(KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
			instCodeList.add(KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI);
			instCodeList.add(KSPConstants.MAHSUP_AKTARIM_TALIMATI);
			instCodeList.add(KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK);
			instCodeList.add(KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK_SOZLESME);

			List<String> cancelList = getInstructionList(instCodeList, instStatList, false);
			List<String> cancelListDateCriteria = getInstructionList(instCodeListDateCriteria, instStatList, true);
			cancelList.addAll(cancelListDateCriteria);
			
			orderCount = cancelList.size();
			
			MkkLogger.log(MkkLevel.INFO, String.format("TE130 >> %d instructions selected", orderCount));

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(SddConstants.TE130_PACKAGE_SIZE, "50").getKeyValue());

			SP optionalSP = new SP();
			optionalSP.put(PARAM_KEY_MESSAGE_OID, spIn.getAsString(PARAM_KEY_MESSAGE_OID));
			
			if (!cancelList.isEmpty())
				PackageUtil.doPackaging(cancelList, packageSize, optionalSP, spIn.getAsString(PARAM_KEY_MSG_FUNCTION_OID), JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE, MksServiceEnum.TE130_PROCESS_PACKAGE, true);

			SddUtil.makeNotification(spIn, ErrorConstants._0000_errorCode);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, null, e);
			SddUtil.makeNotification(spIn, KSPException.getErrorCodeForCause(e));
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderCount);
		}
		
		return new SP();
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.TE130_PROCESS_PACKAGE)
	public SP processPackage(SP spin) throws KSPException {
		SP outSP = new SP();
		String packageOid = "";
		List<String> instOidList = null;

		try {
			packageOid  = spin.getAsString(PARAM_KEY_PROCESS_PACKAGE_OID);
			instOidList = (List<String>) PackageUtil.getPackageContent(packageOid);
		}
		catch (Exception e) {
			outSP.put(PARAM_KEY_PACKAGE_STATUS, KSPConstants.STATUS_CODE_ERROR);
			outSP.put(PARAM_KEY_ERROR_CODE    , ErrorConstants.PKG01_errorCode);
			
			ExceptionHandler.throwException(e);
		}
		
		String instOid = "";
		try {
			if (instOidList == null || instOidList.isEmpty())
				return outSP;
			
			SP updDorAccInstSp = new SP();
			String msgIdOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			
			for (int i = 0; i < instOidList.size(); i++) {
				instOid = instOidList.get(i);
				
				SddUtil.cancelInstruction(instOid, KSPConstants.KALAN_IPTAL, msgIdOid);
				
				updDorAccInstSp.put(PARAM_KEY_INST_OID, instOid);
				updDorAccInstSp.put(PARAM_KEY_OP_STAT, KSPConstants.DOR_ACC_INSTRUCTIONS_OP_STAT_CANCEL);
				updDorAccInstSp.put(PARAM_KEY_CANCEL_MSG_ID_OID, msgIdOid);
				updDorAccInstSp.setServiceName(MksServiceEnum.INSTRUCTION_UPDATE_DOR_ACC_INSTRUCTIONS);
				
				ServiceExecuter.execute(updDorAccInstSp);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, String.format("instOid [ %s ] failed !!", instOid), e);
			ExceptionHandler.throwException(e);
		}
		
		return outSP;
	}
	
	@SuppressWarnings("unchecked")
	private List<String> getInstructionList(List<String> instCodeList, List<String> instStatList, boolean dateCriteria) throws KSPException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select i.objid from Instruction as i, InstructionCode ic ");
			queryBuilder.append(" where i.instCodeOid = ic.objid                          ");
			queryBuilder.append("   and i.vlEndDate   = :vlEndDate						  ");
			queryBuilder.append("   and ic.instCode  in (:instCodeList)                   ");
			queryBuilder.append("   and i.instStat   in (:instStatList)                   ");

			if (dateCriteria)
				queryBuilder.append(" and i.vlEndDate <> i.vlStartDate 					  ");
			
			queryBuilder.append(" order by ic.instCode ");
			
			Query<String> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_VL_END_DATE       , new MKKDateTime(true).getTime());
			query.setParameterList(QUERY_PARAM_INST_CODE_LIST, instCodeList);
			query.setParameterList(QUERY_PARAM_INST_STAT_LIST, instStatList);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return Collections.emptyList();
	}
}