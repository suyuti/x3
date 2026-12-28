
package tr.com.mkk.ksp.account;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.mernis.MaliyeUtil;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.mernis.TaxIdentityInfo;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.InvLogFieldMapping;
import tr.com.mkk.ksp.account.orm.InvLogOperation;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.InvestorUpdate;
import tr.com.mkk.ksp.account.orm.Mernis;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InvLogFieldMappingModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Yatyrymcy kimlik bilgilerinde yapylan de?i?ikli?i onaylar veya iptal eder.
 * 
 * @author fseyhan
 */
@Component(name = MksComponent.Account)
public class TH40 implements KSPConstants, ErrorConstants {

	/**
	 * <b>Servis adi: </b>MKK_TH40_UPDATE_INVESTOR_CONFIRM <br>
	 * <b>Amac: </b>Yatirimci kimlik degisiklik islemini onaylar. <br>
	 * <b>Spec: </b>TH40 (http://confluence.mkk.com.tr/pages/viewpage.action?pageId=8128151) <br>
	 * <b>Input: </b> MBR_ID,CRI_REG_NO,SENDER,PURPOSE,FROM(Optional),DESCRIPTION,MESSAGE_OID, FROM_TH64(Optional) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>bos SP objesi
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_TH40_UPDATE_INVESTOR_CONFIRM)
	public SP processOrder_UPDATE_INVESTOR_CONFIRM(SP spIn) throws KSPException {

		boolean isFirstNameChanged = false;
		boolean isLastNameChanged = false;
		boolean isTitleChanged = false;
		boolean isTaxNoChanged = false;
		boolean isTaxDeptChanged = false;
		boolean isMernisChanged = false;
		boolean isTaxPayerChanged = false;
		boolean isMkFlagChanged = false;
		boolean isForeignFlgChanged = false;
		boolean isGercekTuzelChanged = false;

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			SP spNotif = new SP();
			SP spBag = new SP();
			SP authBag;

			String entMbrUserOid = "";
			String appMbrUserOid = "";

			spBag.putAll(spIn);
			String msgOID = spBag.getAsString("MESSAGE_OID");
			String msgID = spBag.getAsString("MESSAGE_ID");
			String mbrId = spBag.getAsString("MBR_ID");
			String registryNo = spBag.getAsString("CRI_REG_NO");
			String userCode = spBag.get("SENDER").toString();
			String purpose = spBag.getAsString("PURPOSE");
			String sendRef = spBag.getAsString("SENDER_REFERENCE");
			String sendMember = spBag.getAsString("SENDER_MEMBER");
			String from = true == spBag.existsKey("FROM") ? spBag.getAsString("FROM") : "";
			String description = spIn.existsKey("DESCRIPTION") ? spIn.getAsString("DESCRIPTION") : "";
			String oldFirstName = "", oldLastName = "", oldMotherName = "", oldFatherName = "", oldTaxNo = "", oldBirthDate = "", oldTitle = "";

			boolean fromTH64 = spBag.existsKey("FROM_TH64");
			boolean fromTH41 = spIn.getAsString("FROM").equals("TH41");

			if (fromTH41) {
				authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, KSPConstants.MKK_CODE, KSPConstants.HESAP, purpose);
			}
			else {
				authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrId, KSPConstants.HESAP, purpose);
			}
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanycynyn üye üzerinde sicil bilgi onay yetkisi olmalydyr..");
			}
			String status = (purpose.equals(AccountConstants.PURPOSE_UPDATE_INVESTOR_CONFIRM)) ? DEGISIKLIK_ILK_GIRIS : DEGISIKLIK_GIRIS;
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", userCode);
			SP spOut = ServiceExecuter.execute(spService);
			appMbrUserOid = spOut.getAsString("USER_OID");

			/*
			 * MKK SYCYL BYLGY DE?Y?YKLYK Listesindeki Üye Kodu, Hesap no ve Sicil no ya ait kaydyn durum kodu TC Kimlik No girildiyse “ON-Onay” olarak girilmediyse “OK” olarak güncellenir.
			 */
			InvestorUpdate investorUpdate = AccountUtil.getInvestorUpdate(mbrId, registryNo, status);

			if (status.equals(DEGISIKLIK_ILK_GIRIS))
				investorUpdate.setAppMbrUserOid(appMbrUserOid);
			else if (fromTH64) {
				investorUpdate.setAppMbrUserOid(appMbrUserOid);
			}
			else {
				investorUpdate.setEntMbrUserOid(investorUpdate.getAppMbrUserOid());
				investorUpdate.setAppMbrUserOid(appMbrUserOid);
			}
			entMbrUserOid = investorUpdate.getEntMbrUserOid();
			appMbrUserOid = investorUpdate.getAppMbrUserOid();

			/*
			 * MKK SYCYL BYLGY DE?Y?YKLYK Listesindeki sicil no için girilmi? bulunan yeni bilgiler varsa eski bilgiler de?i?tirilerek INVESTORS listesi güncellenir.
			 */
			Investor investor = null;
			Investor updatedInv = null;

			investor = AccountUtil.getInvestorByRegNo(registryNo, null);

			InvLogOperation logOp = null;
			if (fromTH64)
				logOp = AccountUtil.getInvLogOperation(AccountConstants.INV_LOG_OP_TH64);
			else if (from.equals("")) {
				logOp = AccountUtil.getInvLogOperation(AccountConstants.INV_LOG_OP_TH40);
			}
			else {// th41den geliyorsa
				logOp = AccountUtil.getInvLogOperation(AccountConstants.INV_LOG_OP_TH41);
			}

			if (investor != null) {
				
				if (investorUpdate.getNewForeignFlg() != null || (investorUpdate.getOldForeignFlg() != null && investorUpdate.getNewForeignFlg() == null)) {
					isForeignFlgChanged = true;
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FOREIGN_FLAG);					
					if(fromTH41) {
						investorUpdate.setForeignFlg(investorUpdate.getNewForeignFlg());
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getForeignFlg(),
								investorUpdate.getNewForeignFlg(), logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FOREIGN_FLAG, investor.getForeignFlg(),
								investorUpdate.getNewForeignFlg());
						investor.setForeignFlg(investorUpdate.getNewForeignFlg());
					}
				}
				if (investorUpdate.getNewGercekTuzel() != null || (investorUpdate.getOldGercekTuzel() != null && investorUpdate.getNewGercekTuzel() == null)) {
					isGercekTuzelChanged = true;	
					
					if(fromTH41) {	
						investorUpdate.setGercekTuzel(investorUpdate.getNewGercekTuzel());
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_GERCEK_TUZEL);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getGercekTuzel(),
								investorUpdate.getNewGercekTuzel(), logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_TAX_PAYER_TYPE, investor.getGercekTuzel(),
								investorUpdate.getNewGercekTuzel());
						investor.setGercekTuzel(investorUpdate.getNewGercekTuzel());
					}
				}
				
				if (investorUpdate.getNewTaxpayerType() != null
						|| (investorUpdate.getOldTaxpayerType() != null && investorUpdate.getNewTaxpayerType() == null))
					if (AccountUtil.isValueChanged(investor.getTaxpayerType(), investorUpdate.getNewTaxpayerType())) {
						isTaxPayerChanged = true;
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_PAYER_TYPE);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getTaxpayerType(),
								investorUpdate.getNewTaxpayerType(), logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_TAX_PAYER_TYPE, investor.getTaxpayerType(),
								investorUpdate.getNewTaxpayerType());
						if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
							investor.setTaxpayerType(investorUpdate.getNewTaxpayerType());
						}
					}

				if (investorUpdate.getNewMersis() != null
						|| (investorUpdate.getOldMersis() != null && investorUpdate.getNewMersis() == null))
					if (AccountUtil.isValueChanged(investor.getMersis(), investorUpdate.getNewMersis())) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MERSIS);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMersis(),
								investorUpdate.getNewMersis(), logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MERSIS, investor.getMersis(),
								investorUpdate.getNewMersis());
						if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
							investor.setMersis(investorUpdate.getNewMersis());
						}
					}
				if (investorUpdate.getNewMersisTitle() != null
						|| (investorUpdate.getOldMersisTitle() != null && investorUpdate.getNewMersisTitle() == null))
					if (AccountUtil.isValueChanged(investor.getMersisTitle(), investorUpdate.getNewMersisTitle())) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MERSIS_TITLE);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMersisTitle(),
								investorUpdate.getNewMersisTitle(), logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MERSIS_TITLE, investor.getMersisTitle(),
								investorUpdate.getNewMersisTitle());
						if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
							investor.setMersisTitle(investorUpdate.getNewMersisTitle());
						}
					}
				if (investorUpdate.getNewBirthDate() != null
						|| (investorUpdate.getOldBirthDate() != null && investorUpdate.getNewBirthDate() == null)) {
					if (AccountUtil.isValueChanged(investor.getBirthDate(), investorUpdate.getNewBirthDate())) {
						oldBirthDate = investorUpdate.getOldBirthDate();
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BIRTH_DATE);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBirthDate(),
								investorUpdate.getNewBirthDate(), logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_BIRTH_DATE, investor.getBirthDate(),
								investorUpdate.getNewBirthDate());
						if ((!investorUpdate.getForeignFlg().equals("D") || !investorUpdate.getGercekTuzel().equals("R"))
								&& (!isGercekTuzelChanged && !isForeignFlgChanged) 
								|| ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
							investor.setBirthDate(investorUpdate.getNewBirthDate());
						}
					}
				}
				else
					oldBirthDate = investor.getBirthDate();

				if (investorUpdate.getNewBirthPlace() != null
						|| (investorUpdate.getOldBirthPlace() != null && investorUpdate.getNewBirthPlace() == null))
					if (AccountUtil.isValueChanged(investor.getBirthPlace(), investorUpdate.getNewBirthPlace())) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BIRTH_PLACE);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBirthPlace(),
								investorUpdate.getNewBirthPlace(), logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_BIRTH_PLACE, investor.getBirthPlace(),
								investorUpdate.getNewBirthPlace());
						if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
							investor.setBirthPlace(investorUpdate.getNewBirthPlace());
						}
					}
				if (investorUpdate.getNewCountry() != null || (investorUpdate.getOldCountry() != null && investorUpdate.getNewCountry() == null))
					if (AccountUtil.isValueChanged(investor.getCountry(), investorUpdate.getNewCountry())) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_COUNTRY);
						String oldValue = null != investor.getCountry() ? investor.getCountry().getCountryDesc() : null;
						String newValue = null != investorUpdate.getNewCountry() ? investorUpdate.getNewCountry().getCountryDesc() : null;
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, oldValue, newValue, logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_COUNTRY, oldValue, newValue);
						if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
							investor.setCountry(investorUpdate.getNewCountry());
						}
					}
				if (investorUpdate.getNewFirstName() != null
						|| (investorUpdate.getOldFirstName() != null && investorUpdate.getNewFirstName() == null)) {
					if (AccountUtil.isValueChanged(investor.getFirstName(), investorUpdate.getNewFirstName())) {

						oldFirstName = investorUpdate.getOldFirstName();
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FIRST_NAME);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFirstName(),
								investorUpdate.getNewFirstName(), logOp);
						if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
							investor.setFirstName(investorUpdate.getNewFirstName());
						}
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FIRST_NAME, investor.getFirstName(),
								investorUpdate.getNewFirstName());
						isFirstNameChanged = true;
					}
				}
				else
					oldFirstName = investor.getFirstName();

				if (investorUpdate.getNewLastName() != null || (investorUpdate.getOldLastName() != null && investorUpdate.getNewLastName() == null)) {
					if (AccountUtil.isValueChanged(investor.getLastName(), investorUpdate.getNewLastName())) {
						oldLastName = investorUpdate.getOldLastName();
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_LAST_NAME);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getLastName(),
								investorUpdate.getNewLastName(), logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_LAST_NAME, investor.getLastName(),
								investorUpdate.getNewLastName());
						if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
							investor.setLastName(investorUpdate.getNewLastName());
						}
						isLastNameChanged = true;
					}
				}
				else
					oldLastName = investor.getLastName();

				if (investorUpdate.getNewFatherName() != null
						|| (investorUpdate.getOldFatherName() != null && investorUpdate.getNewFatherName() == null)) {
					if (AccountUtil.isValueChanged(investor.getFatherName(), investorUpdate.getNewFatherName())) {
						oldFatherName = investorUpdate.getOldFatherName();
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FATHER_NAME);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFatherName(),
								investorUpdate.getNewFatherName(), logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FATHER_NAME, investor.getFatherName(),
								investorUpdate.getNewFatherName());
						if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
							investor.setFatherName(investorUpdate.getNewFatherName());
						}
					}
				}
				else
					oldFatherName = investor.getFatherName();

				if (investorUpdate.getNewMotherName() != null
						|| (investorUpdate.getOldMotherName() != null && investorUpdate.getNewMotherName() == null)) {
					if (AccountUtil.isValueChanged(investor.getMotherName(), investorUpdate.getNewMotherName())) {
						oldMotherName = investorUpdate.getOldMotherName();
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MOTHER_NAME);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMotherName(),
								investorUpdate.getNewMotherName(), logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MOTHER_NAME, investor.getMotherName(),
								investorUpdate.getNewMotherName());
						if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
							investor.setMotherName(investorUpdate.getNewMotherName());
						}
					}
				}
				else
					oldMotherName = investor.getMotherName();

				if (investorUpdate.getNewGender() != null || (investorUpdate.getOldGender() != null && investorUpdate.getNewGender() == null))
					if (AccountUtil.isValueChanged(investor.getGender(), investorUpdate.getNewGender())) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_GENDER);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getGender(),
								investorUpdate.getNewGender(), logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_GENDER, investor.getGender(),
								investorUpdate.getNewGender());
						if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
							investor.setGender(investorUpdate.getNewGender());
						}
					}
				if (investorUpdate.getNewIdSerialNo() != null
						|| (investorUpdate.getOldIdSerialNo() != null && investorUpdate.getNewIdSerialNo() == null))
					if (AccountUtil.isValueChanged(investor.getIdSerialNo(), investorUpdate.getNewIdSerialNo())) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ID_SERIAL_NO);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getIdSerialNo(),
								investorUpdate.getNewIdSerialNo(), logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_ID_SERIAL_NO, investor.getIdSerialNo(),
								investorUpdate.getNewIdSerialNo());
						if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
							investor.setIdSerialNo(investorUpdate.getNewIdSerialNo());
						}
					}
				if (investorUpdate.getNewTaxNo() != null || (investorUpdate.getOldTaxNo() != null && investorUpdate.getNewTaxNo() == null)) {
					if (AccountUtil.isValueChanged(investor.getTaxNo(), investorUpdate.getNewTaxNo())) {
						isTaxNoChanged = true;
						oldTaxNo = investorUpdate.getOldTaxNo();
						if ((status.equals(DEGISIKLIK_GIRIS) && MernisUtil.getMernis(investorUpdate.getMernis()) != null)
								|| (status.equals(DEGISIKLIK_GIRIS) && investorUpdate.getMernis() == null)) {

							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_NO);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getTaxNo(),
									investorUpdate.getNewTaxNo(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_TAX_NO, investor.getTaxNo(),
									investorUpdate.getNewTaxNo());
							if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
								investor.setTaxNo(investorUpdate.getNewTaxNo());
							}
						}
					}
				}
				else
					oldTaxNo = investor.getTaxNo();

				if (fromTH64 || !isTaxNoChanged || (isTaxNoChanged && status.equals(DEGISIKLIK_GIRIS))) {
					if (investorUpdate.getNewTaxDept() != null || (investorUpdate.getOldTaxDept() != null && investorUpdate.getNewTaxDept() == null))
						if (AccountUtil.isValueChanged(investor.getTaxDept(), investorUpdate.getNewTaxDept())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_DEPT);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getTaxDept(),
									investorUpdate.getNewTaxDept(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_TAX_DEPT, investor.getTaxDept(),
									investorUpdate.getNewTaxDept());
							if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
								investor.setTaxDept(investorUpdate.getNewTaxDept());
							}
							isTaxDeptChanged = true;
						}

					if (investorUpdate.getNewSector() != null || (investorUpdate.getOldSector() != null && investorUpdate.getNewSector() == null))
						if (AccountUtil.isValueChanged(investor.getSector(), investorUpdate.getNewSector())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_SECTOR);
							String oldValue = null != investor.getSector() ? investor.getSector().getSectorDesc() : null;
							String newValue = null != investorUpdate.getNewSector() ? investorUpdate.getNewSector().getSectorDesc() : null;
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, oldValue, newValue,
									logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_SECTOR, oldValue, newValue);
							if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
								investor.setSector(investorUpdate.getNewSector());
							}
						}
					if (investorUpdate.getNewSubSector() != null
							|| (investorUpdate.getOldSubSector() != null && investorUpdate.getNewSubSector() == null))
						if (AccountUtil.isValueChanged(investor.getSubSector(), investorUpdate.getNewSubSector())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_SUB_SECTOR);
							String oldValue = null != investor.getSubSector() ? investor.getSubSector().getSubSectorDesc() : null;
							String newValue = null != investorUpdate.getNewSubSector() ? investorUpdate.getNewSubSector().getSubSectorDesc() : null;
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, oldValue, newValue,
									logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_SUB_SECTOR, oldValue, newValue);
							if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
								investor.setSubSector(investorUpdate.getNewSubSector());
							}
						}
					if (investorUpdate.getNewTitle() != null || (investorUpdate.getOldTitle() != null && investorUpdate.getNewTitle() == null)) {
						if (AccountUtil.isValueChanged(investor.getTitle(), investorUpdate.getNewTitle())) {
							oldTitle = investorUpdate.getOldTitle();
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TITLE);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getTitle(),
									investorUpdate.getNewTitle(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_TITLE, investor.getTitle(),
									investorUpdate.getNewTitle());
							if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
								investor.setTitle(investorUpdate.getNewTitle());
							}
							isTitleChanged = true;
						}
					}
					else
						oldTitle = investor.getTitle();

					if (investorUpdate.getNewLei() != null || (investorUpdate.getOldLei() != null && investorUpdate.getNewLei() == null))
						if (AccountUtil.isValueChanged(investor.getLei(), investorUpdate.getNewLei())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_SWIFT);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getLei(),
									investorUpdate.getNewLei(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_SWIFT, investor.getLei(),
									investorUpdate.getNewLei());
							if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
								investor.setLei(investorUpdate.getNewLei());
							}
						}

					if (investorUpdate.getNewMkFlag() != null || (investorUpdate.getOldMkFlag() != null && investorUpdate.getNewMkFlag() == null))
						if (AccountUtil.isValueChanged(investor.getMkFlag(), investorUpdate.getNewMkFlag())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MK_FLAG);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMkFlag(),
									investorUpdate.getNewMkFlag(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MK_FLAG, investor.getMkFlag(),
									investorUpdate.getNewMkFlag());
							if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
								investor.setMkFlag(investorUpdate.getNewMkFlag());
							}
							isMkFlagChanged = true;
						}

				}
				if (investorUpdate.getMernis() != null) {
					isMernisChanged = true;

					if (status.equals(DEGISIKLIK_GIRIS)) {

						Mernis mernis = MernisUtil.getMernis(investorUpdate.getMernis());
						// PRT-16608
						/*
						 * Mernisin tanimsiz olmasi durumunda investors_update listesindeki kaydın durumu IP olarak güncellenir, açıklama sahasına mernis numarası ile birlikte default
						 * "tanımsız mernis" yazılır.
						 */

						if (fromTH64 && null == mernis) {
							investorUpdate.setStatusCode(DEGISIKLIK_IPTAL);
							description = investorUpdate.getMernis() + " tanımsız mernis";
						}
						else if (fromTH64 && null != mernis) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MERNIS);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, "",
							        investorUpdate.getMernis().toString(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MERNIS, "",
							        investorUpdate.getMernis().toString());

							AccountUtil.doUpdateInvestorByMernis(registryNo, investorUpdate);
							investor.setMernis(investorUpdate.getMernis());
						}
						else if (fromTH41 && null == mernis) {
							investorUpdate.setStatusCode(DEGISIKLIK_IPTAL);
							description = investorUpdate.getMernis() + " tanımsız mernis";
						}
						else if (!isForeignFlgChanged || ((isForeignFlgChanged && fromTH41))) {
							AccountUtil.doUpdateInvestorByMernis(registryNo, investorUpdate);
							investor.setMernis(investorUpdate.getMernis());
						}
					}
				}

				SP spHasGDR = new SP();
				spHasGDR.setServiceName(MksServiceEnum.SERVICE_HK56_HAS_GROSS_DIVIDEND_REQUEST);
				spHasGDR.put("REG_NO_OID", investor.getObjid());
				spHasGDR = ServiceExecuter.execute(spHasGDR);
				if (spHasGDR.get("EXISTS").toBoolean())
					if ((isTaxNoChanged && StringUtils.isEmpty(investorUpdate.getNewTaxNo())) || (isTaxDeptChanged && StringUtils.isEmpty(investorUpdate.getNewTaxDept()))) {
						throw new KSPException(TM816_errorCode);
					}

				SP exchangeSP = new SP();
				exchangeSP.putAll(spIn);
				AccountUtil.call_SERVICE_EXCHANGEBAN_UPDATE_REGISTRY_NO_OID(investor.getObjid(), investor.getRegistryNo(), oldFirstName, oldLastName,
						investor.getMernis() == null ? "" : investor.getMernis().toString(), oldFatherName, oldMotherName,
						oldBirthDate, oldTitle,
						oldTaxNo, investor.getObjid(), investor.getRegistryNo(), investor.getFirstName(), investor.getLastName(),
						investor.getMernis() == null ? "" : investor.getMernis().toString(), investor.getFatherName(), investor.getMotherName(), investor.getBirthDate(),
						investor.getTitle(), investor.getTaxNo(), "", exchangeSP, "");

				if (isFirstNameChanged || isLastNameChanged || isTitleChanged)
					AccountUtil.updateTitleForAllAccounts(investor, investor.getFirstName(), investor.getLastName(), investor.getTitle());

			}

			if (fromTH64) {
				if (investorUpdate.getMernis() != null && MernisUtil.getMernis(investorUpdate.getMernis()) == null) {
					investorUpdate.setStatusCode(DEGISIKLIK_IPTAL);
				}
				else {
					if (isTaxNoChanged || isMernisChanged || isTaxPayerChanged || isMkFlagChanged) {
						if (investor.getInvStat() != null && investor.getInvStat().equalsIgnoreCase(PASIF)) {
							if ((!isGercekTuzelChanged && !isForeignFlgChanged) || ((isGercekTuzelChanged || isForeignFlgChanged) && fromTH41)) {
								investor.setInvStat(AKTIF);
							}
							InvLogFieldMapping updatedFieldInvStat = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_INV_STAT);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldInvStat, PASIF, AKTIF, logOp);
						}
						investorUpdate.setStatusCode(DEGISIKLIK_TAMAM);
					}
				}
			}
			else {
				// TH40
				if (status.equals(DEGISIKLIK_ILK_GIRIS)) {
					
					if (isTaxNoChanged || isGercekTuzelChanged || isForeignFlgChanged)
						investorUpdate.setStatusCode(DEGISIKLIK_GIRIS);

					else if (investorUpdate.getMernis() != null) {// mernis değişiklik var

						int latterRegistryNo = Integer
						        .parseInt(CacheUtil.getGeneralParamByKeyCode("ACCOUNT_TH38_LATTER_REGISTRY_NO", "20000000").getKeyValue());

						if (investorUpdate.getForeignFlg().equalsIgnoreCase(UYRUK_YABANCI) && investorUpdate.getMernis() != null)
							investorUpdate.setStatusCode(DEGISIKLIK_ONAY);
						else {
							// PRT-18135
							InvestorUpdate invUpdate = null;
							Query<InvestorUpdate> qInvestorUpdate = session.createQuery("select inv from InvestorUpdate as inv " +
									"where inv.regNoOid.registryNo = :criRegNo and inv.mernis is not null and " +
									"inv.statusCode = :statusCode ");
							qInvestorUpdate.setParameter("criRegNo", Integer.parseInt(registryNo));
							qInvestorUpdate.setParameter("statusCode", DEGISIKLIK_TAMAM);
							List<InvestorUpdate> listInvestorUpdate = qInvestorUpdate.list();
							if (listInvestorUpdate.size() > 0)
								invUpdate = qInvestorUpdate.list().get(0);

							if ((Integer.parseInt(registryNo) < latterRegistryNo) && null != invUpdate || isInvestorUpdatedByDatabase(registryNo)) {
								investorUpdate.setStatusCode(DEGISIKLIK_ONAY);
							}
							else if (Integer.parseInt(registryNo) < latterRegistryNo)
								investorUpdate.setStatusCode(DEGISIKLIK_GIRIS);
							else
								investorUpdate.setStatusCode(DEGISIKLIK_ONAY);
						}
					}
					else if (investorUpdate.getMernis() == null && !isTaxNoChanged)
						investorUpdate.setStatusCode(DEGISIKLIK_TAMAM);
				}
				else if (status.equals(DEGISIKLIK_GIRIS)) { // TH41
					if (investorUpdate.getMernis() != null && investorUpdate.getQueryFlag() == 1) { // menris bilgileri degişmiş																						// de?i?mi?
						investorUpdate.setMsgIdOid(msgOID);
						updatedInv = AccountUtil.doUpdateInvestor(investorUpdate, spIn);
					}
					else if (investorUpdate.getMernis() != null && investorUpdate.getQueryFlag() == 0)
						investorUpdate.setStatusCode(DEGISIKLIK_ONAY);
					else
						investorUpdate.setStatusCode(DEGISIKLIK_TAMAM);
				}
			}
			investorUpdate.setMsgIdOid(msgOID);
			investorUpdate.setDescription(description);
			session.update(investorUpdate);
			session.update(investor);
			session.flush();
			TaxIdentityInfo maliye = MaliyeUtil.maliyeQueryDP(investorUpdate.getNewTaxNo());
			MaliyeUtil.insertMaliye(maliye);
			if ((spIn.existsAndNotBlank("FROM") && spIn.getAsString("FROM").equals("TH41") && isTaxNoChanged) || (spIn.existsAndNotBlank("FROM")
					&& !spIn.getAsString("FROM").equals("TH41") && !isTaxNoChanged && (isTitleChanged || isTaxDeptChanged))) {
				AccountUtil.changeTaxInformationOnSecGrossDivident(investor, spIn);
			}

			if (investorUpdate.getStatusCode().equals(DEGISIKLIK_TAMAM)) {
				if (null != updatedInv)
					vobInvestorUpdateNotification(updatedInv, AccountConstants.VOB_INVESTOR_UPDATE, msgOID, sendRef, sendMember);
				else
					vobInvestorUpdateNotification(investor, AccountConstants.VOB_INVESTOR_UPDATE, msgOID, sendRef, sendMember);
			}

			// Notification
			spBag.put("ERROR_CODE", _0000_errorCode);
			spBag.put("TYPE", KSPConstants.HESAP);
			spBag.put("PURPOSE", AccountConstants.PURPOSE_UPDATE_INVESTOR);

			spBag.put("ORDER_INDEX", "1");
			spBag.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			try {
				ServiceExecuter.execute(spBag);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}

			if (spNotif.getSize("UPDATE_LIST") > 0)
				AccountUtil.sendNotifInvestorUpdatedFields(spNotif, investor, AccountConstants.PROCESS_TH40, msgID, msgOID, sendRef, sendMember,
						false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>MKK_TH40_UPDATE_INVESTOR_CANCEL <br>
	 * <b>Amac: </b>Yatirimci guncelleme islemini iptal eder. <br>
	 * <b>Spec: </b>TH40 (http://confluence.mkk.com.tr/pages/viewpage.action?pageId=8128151) <br>
	 * <b>Input: </b>spBag MBR_ID,CRI_REG_NO,SENDER,PURPOSE,FROM(Optional),DESCRIPTION,MESSAGE_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>bos SP objesi
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_TH40_UPDATE_INVESTOR_CANCEL)
	public SP processOrder_UPDATE_INVESTOR_CANCEL(SP spBag) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String mbrId = spBag.getAsString("MBR_ID");
			String registryNo = spBag.getAsString("CRI_REG_NO");
			String userCode = spBag.get("SENDER").toString();
			String purpose = spBag.getAsString("PURPOSE");
			String from = true == spBag.existsKey("FROM") ? spBag.getAsString("FROM") : "";
			String authMbr = "".equals(from) ? mbrId : KSPConstants.MKK_CODE;
			String description = spBag.getAsString("DESCRIPTION");
			String status = purpose.equals(AccountConstants.PURPOSE_UPDATE_INVESTOR_CANCEL) ? DEGISIKLIK_ILK_GIRIS : DEGISIKLIK_GIRIS;

			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, authMbr, KSPConstants.HESAP, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanycynyn üye üzerinde sicil bilgi iptal yetkisi olmalydyr..");
			}

			InvestorUpdate investorUpdate = AccountUtil.getInvestorUpdate(mbrId, registryNo, status);
			if (investorUpdate != null) {
				investorUpdate.setStatusCode(DEGISIKLIK_IPTAL);
				investorUpdate.setCancelMsgIdOid(spBag.getAsString("MESSAGE_OID"));
				investorUpdate.setDescription(description);
				session.update(investorUpdate);
				session.flush();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static void vobInvestorUpdateNotification(Investor investor, String purpose, String messageOid, String senderRef, String senderMember)
			throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			boolean vob = false;
			Query<AccountIdentity> query = session.createQuery("select ai from AccountIdentity ai  where ai.investor.registryNo = :reg_no and ai.account.vob<> :vb  ");
			query.setParameter("reg_no", investor.getRegistryNo());
			query.setParameter("vb", HAYIR);
			Iterator<AccountIdentity> iterator = query.iterate();
			String partnerPcp = null;
			if (iterator.hasNext()) {
				AccountIdentity accIdentity = (AccountIdentity) iterator.next();
				partnerPcp = accIdentity.getPartnerPct() != null ? accIdentity.getPartnerPct().toString() : null;
				vob = true;
			}

			if (vob) {
				SP notifSP = new SP();
				notifSP.put("VERSION", KSPConstants.VERSION);
				notifSP.put("RN", investor.getRegistryNo());
				notifSP.put("DF", investor.getForeignFlg());
				notifSP.put("PIT", investor.getGercekTuzel());
				notifSP.put("TT", investor.getTaxpayerType());
				notifSP.put("IS", investor.getInvStat());
				if (StringUtils.isNotEmpty(partnerPcp))
					notifSP.put("PR", partnerPcp);
				if (StringUtils.isNotEmpty(investor.getFirstName()))
					notifSP.put("N", investor.getFirstName());
				if (StringUtils.isNotEmpty(investor.getLastName()))
					notifSP.put("SN", investor.getLastName());
				if (StringUtils.isNotEmpty(investor.getFirstName()))
					notifSP.put("BD", investor.getBirthDate());
				if (investor.getMernis() != null && investor.getMernis().toString().length() == 11)
					notifSP.put("INo", investor.getMernis());
				if (StringUtils.isNotEmpty(investor.getTaxNo()))
					notifSP.put("TINo", investor.getTaxNo());
				if (StringUtils.isNotEmpty(investor.getBirthPlace()))
					notifSP.put("BP", investor.getBirthPlace());
				if (StringUtils.isNotEmpty(investor.getFatherName()))
					notifSP.put("FNa", investor.getFatherName());
				if (StringUtils.isNotEmpty(investor.getMotherName()))
					notifSP.put("MNa", investor.getMotherName());
				if (StringUtils.isNotEmpty(investor.getVolumeNo()))
					notifSP.put("VNo", investor.getVolumeNo());
				if (StringUtils.isNotEmpty(investor.getFamilyRowNo()))
					notifSP.put("FRNo", investor.getFamilyRowNo());
				if (StringUtils.isNotEmpty(investor.getRowNo()))
					notifSP.put("RNo", investor.getRowNo());
				if (StringUtils.isNotEmpty(investor.getNufKayitMahKoy()))
					notifSP.put("NKMK", investor.getNufKayitMahKoy());
				if (StringUtils.isNotEmpty(investor.getNufKayitIlce()))
					notifSP.put("NKic", investor.getNufKayitIlce());
				if (investor.getNufKayitIl() != 0)
					notifSP.put("NKil", investor.getNufKayitIl() < 10 ? "0" + String.valueOf(investor.getNufKayitIl())
							: String.valueOf(investor.getNufKayitIl()));
				if (StringUtils.isNotEmpty(investor.getGender()))
					notifSP.put("G", investor.getGender());
				if (StringUtils.isNotEmpty(investor.getTitle()))
					notifSP.put("Title", investor.getTitle());
				if (StringUtils.isNotEmpty(investor.getTaxDept()))
					notifSP.put("TD", investor.getTaxDept());
				if (StringUtils.isNotEmpty(investor.getLei()))
					notifSP.put("SBIC", investor.getLei());
				if (investor.getCountry() != null)
					notifSP.put("CCC", investor.getCountry().getCountryCode());
				AccountUtil.makeNotification(_0000_errorCode, "1", messageOid, purpose, senderRef, senderMember, notifSP, false);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	public static boolean isInvestorUpdatedByDatabase(String registryNo) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query ilQuery = session.createQuery(
					"select il from InvestorLog il where il.operation.objid=:invLogOpOid and il.investor.registryNo=:registryNo and il.updateDate=trunc(:updateDate)");
			ilQuery.setParameter("invLogOpOid", INV_LOG_OP_OID_MANUEL);
			ilQuery.setParameter("registryNo", Integer.parseInt(registryNo));
			ilQuery.setDate("updateDate", MKKDateTimeUtil.parseDateDotFormattedString(TVS_INVESTORS_UPDATE_DATE));
			List ilList = ilQuery.list();

			if (ilList.size() > 0)
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

}// end class