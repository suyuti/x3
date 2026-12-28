/*
 * Created on 25.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.InvestorLoginLog;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.mernis.MaliyeUtil;
import tr.com.mkk.ksp.account.mernis.TaxIdentityInfo;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.InvRegPasswdReq;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.InvestorUpdate;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;

/**
 * @author fseyhan
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH40AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {
	/**
	 * SERVICE : MKK_TH40_GET_INVESTORS_UPDATE
	 * 
	 * @param inBag
	 * @return oBag (InvestorsUpdate in table)
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH40_GET_INVESTORS_UPDATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH40_GET_INVESTORS_UPDATE)
 public static CSBag getInvestorsUpdate(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		TaxIdentityInfo maliye = null;
		try {
			String mbrId = inBag.get("MBR_ID").toString();
			String registryNo = inBag.get("CRI_REG_NO").toString();
			String status = inBag.get("STATUS").toString();

			InvestorUpdate investorUpdate = AccountUtil.getInvestorUpdate(mbrId, registryNo, status);

			if (investorUpdate != null) {
				String taxNo = "";
				if (investorUpdate.getNewTaxNo() != null && !investorUpdate.getNewTaxNo().equals(""))
					taxNo = investorUpdate.getNewTaxNo();
				else
					taxNo = "";
				maliye = MaliyeUtil.maliyeQueryDP(taxNo);

				String emptyPattern = "SİLİNDİ";
				oBag.put("UYRUK", null != investorUpdate.getNewForeignFlg() ? investorUpdate.getNewForeignFlg()
				        : (null == investorUpdate.getOldForeignFlg() ? investorUpdate.getForeignFlg() : emptyPattern ));
				oBag.put("KIMLIK_TIPI", null != investorUpdate.getNewGercekTuzel() ? investorUpdate.getNewGercekTuzel()
				        : (null == investorUpdate.getOldGercekTuzel() ? investorUpdate.getGercekTuzel() :emptyPattern ));
				oBag.put("MUKELLEF_TURU", null != investorUpdate.getNewTaxpayerType() ? investorUpdate.getNewTaxpayerType()
				        : (null == investorUpdate.getOldTaxpayerType() ? "" : emptyPattern));
				oBag.put("DOGUM_TARIHI", null != investorUpdate.getNewBirthDate() ? investorUpdate.getNewBirthDate()
				        : (null == investorUpdate.getOldBirthDate() ? "" : emptyPattern));
				oBag.put("DOGUM_YERI", investorUpdate.getNewBirthPlace());
				oBag.put("ULKE", null != investorUpdate.getNewCountry() ? investorUpdate.getNewCountry().getCountryCode()
				        : (null == investorUpdate.getOldCountry() ? "" : emptyPattern));
				oBag.put("ADI", null != investorUpdate.getNewFirstName() ? investorUpdate.getNewFirstName()
				        : (null == investorUpdate.getOldFirstName() ? "" : emptyPattern));
				oBag.put("SOYADI", null != investorUpdate.getNewLastName() ? investorUpdate.getNewLastName()
				        : (null == investorUpdate.getOldLastName() ? "" : emptyPattern));
				oBag.put("BABA_ADI", null != investorUpdate.getNewFatherName() ? investorUpdate.getNewFatherName()
				        : (null == investorUpdate.getOldFatherName() ? "" : emptyPattern));
				oBag.put("ANNE_ADI", null != investorUpdate.getNewMotherName() ? investorUpdate.getNewMotherName()
				        : (null == investorUpdate.getOldMotherName() ? "" : emptyPattern));
				oBag.put("CINSIYETI", null != investorUpdate.getNewGender() ? investorUpdate.getNewGender()
				        : (null == investorUpdate.getOldGender() ? "" : emptyPattern));
				oBag.put("KIMLIK_SERI_NO", null != investorUpdate.getNewIdSerialNo() ? investorUpdate.getNewIdSerialNo()
				        : (null == investorUpdate.getOldIdSerialNo() ? "" : emptyPattern));
				oBag.put("SEKTOR", null != investorUpdate.getNewSector() ? investorUpdate.getNewSector().getSectorCode()
				        : (null == investorUpdate.getOldSector() ? "" : emptyPattern));
				oBag.put("ALT_SEKTOR", null != investorUpdate.getNewSubSector() ? investorUpdate.getNewSubSector().getSubSectorCode() + ""
				        : (null == investorUpdate.getOldSubSector() ? "" : emptyPattern));
				oBag.put("SWIFT_KODU", null != investorUpdate.getNewLei() ? investorUpdate.getNewLei()
				        : (null == investorUpdate.getOldLei() ? "" : emptyPattern));
				oBag.put("VERGI_DAIRESI", null != investorUpdate.getNewTaxDept() ? investorUpdate.getNewTaxDept()
				        : (null == investorUpdate.getOldTaxDept() ? "" : emptyPattern));
				oBag.put("VERGI_KIMLIK_NO", taxNo);
				oBag.put("UNVANI", null != investorUpdate.getNewTitle() ? investorUpdate.getNewTitle()
				        : (null == investorUpdate.getOldTitle() ? "" : emptyPattern));

				String maliyeTitle = maliye.getTitle();
				String maliyeFirstName = maliye.getFirstName();
				String maliyeLastName = maliye.getLastName();

				if (StringUtils.isNotEmpty(maliye.getErrDesc()))
					oBag.put("MALIYE_TITLE", "");
				else if (StringUtils.isNotEmpty(maliyeTitle))
					oBag.put("MALIYE_TITLE", maliyeTitle);
				else
					oBag.put("MALIYE_TITLE", (maliyeFirstName + " " + maliyeLastName).trim());

				oBag.put("TC_KIMLIK_NO", investorUpdate.getMernis() != null ? investorUpdate.getMernis().toString() : "");
				oBag.put("MK_FLAG", investorUpdate.getNewMkFlag() != null ? investorUpdate.getNewMkFlag().toString() : "");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return oBag;
	}

	/**
	 * SERVICE : MKK_TH40_UPDATE_INVESTOR_CANCEL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH40_UPDATE_INVESTOR_CANCEL)
 public static CSBag updateInvestorCancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = null;
		Session session = null;
		boolean fromTH64 = false;
		try {
			session = HibernateUtil.getSession();
			String from = inBag.get("FROM").toString();
			String purpose = from.equals("TH40") ? AccountConstants.PURPOSE_UPDATE_INVESTOR_CANCEL
					: AccountConstants.PURPOSE_MKK_UPDATE_INVESTOR_CANCEL;
			String status = from.equals("TH40") ? DEGISIKLIK_ILK_GIRIS : DEGISIKLIK_GIRIS;

			// mesajın ms10 a gönderilmesi
			spIn = createMessage(inBag, KSPConstants.HESAP, purpose);

			String mbrID = inBag.get("MBR_ID").toString();
			String selectedRegistryNo = inBag.get("SELECTED_REG_NO").toString();

			String userType = spIn.getAsString("SENDER_TYPE");
			if (!userType.equals(MKK_KULLANICISI) && from.equals("TH41"))
				throw new KSPException(MY35_errorCode, "İşlemi yapan kullanıcı MKK kullanıcısı olmalıdır.");

			int size = inBag.getSize("TABLE");
			boolean bDegisiklikVar = false;
			for (int i = 0; i < size; i++) {
				String registryNo = inBag.get("TABLE", i, "MKK_SICIL_NO").toString();
				// sadece seçili olanın iptali edilmesi
				if (registryNo.equals(selectedRegistryNo)) {
					InvestorUpdate investorUpdate = AccountUtil.getInvestorUpdate(mbrID, registryNo, status);
					if ((investorUpdate != null) && investorUpdate.getStatusCode().equals(status)) {

						Message msg = session.get(Message.class, investorUpdate.getMsgIdOid());
						MsgFunction msgFunc = null;

						if (msg != null) {
							msgFunc = CacheHelper.getCacheByOid(msg.getMsgFunctionOid(), MsgFunction.class);
							if (msgFunc != null)
								fromTH64 = msgFunc.getMsgFunction().equalsIgnoreCase(AccountConstants.PURPOSE_UPDATE_INVESTOR_MERNIS_VKN);
						}
						if (fromTH64)
							spIn.put("FROM_TH64", "TH64");

						inBag.put("TABLE", i, "DEGISIKLIK_VAR", "true");
						bDegisiklikVar = true;
					}
					if ((investorUpdate != null) && (!investorUpdate.getMbrIdOid().getMbrId().equals(mbrID))) {
						throw new KSPException(Y177_errorCode, "Değişikliği bildiren üye kodu ile onaylayan üye kodu aynı olmalıdır");
					}
				}
			}

			if (!bDegisiklikVar)
				if (from.equals("TH40"))
					throw new KSPException(ErrorConstants.TM685_errorCode,
							" MKK SİCİL BİLGİ DEĞİŞİKLİK Listesinde durum kodu “IG-Giriş” olan bir kayıt olmalıdır.");
				else if (from.equals("TH41"))
					throw new KSPException(ErrorConstants.TM192_errorCode,
							" MKK SİCİL BİLGİ DEĞİŞİKLİK Listesinde durum kodu “GR-Giriş” olan bir kayıt olmalıdır.");

			spIn.setServiceName(MksServiceEnum.MKK_TH40_UPDATE_INVESTOR_CANCEL);
			spIn.put("MBR_ID", mbrID);
			spIn.put("DESCRIPTION", inBag.existsBagKey("DESCRIPTION") ? inBag.get("DESCRIPTION").toString() : "");
			if ("TH41".equals(from))
				spIn.put("FROM", from);
			for (int i = 0; i < size; i++) {
				if (inBag.existsBagKey("TABLE", i, "DEGISIKLIK_VAR")) {
					spIn.put("CRI_REG_NO", inBag.get("TABLE", i, "MKK_SICIL_NO").toString());
					ServiceExecuter.execute(spIn);
				}
			}

			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : MKK_TH40_UPDATE_INVESTOR_CONFIRM
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH40_UPDATE_INVESTOR_CONFIRM)
 public static CSBag updateInvestorConfirm(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			boolean fromTH38 = false;
			boolean fromTH64 = false;

			if (inBag.existsBagKey("FROM_TH38"))
				fromTH38 = true;

			String from = fromTH38 ? "TH40" : inBag.get("FROM").toString();

			String purpose = from.equals("TH40") ? AccountConstants.PURPOSE_UPDATE_INVESTOR_CONFIRM
					: AccountConstants.PURPOSE_MKK_UPDATE_INVESTOR_CONFIRM;
			String status = from.equals("TH40") ? DEGISIKLIK_ILK_GIRIS : DEGISIKLIK_GIRIS;
			String sender = inBag.existsBagKey("FROM_OI") ? inBag.get("SENDER").toString() : "";
			String senderMember = inBag.existsBagKey("FROM_OI") ? inBag.get("SENDER_MEMBER").toString() : "";

			// mesajın ms10 a gönderilmesi
			if (!inBag.existsBagKey("FROM_OI"))
				spIn = createMessage(inBag, KSPConstants.HESAP, purpose);
			else
				spIn = createMessage(inBag, KSPConstants.HESAP, purpose, senderMember, sender, BaseConstants.CHANNEL_ONLINE_INTEGRATION, true);

			String userType = inBag.get("USER_TYPE").toString();
			String accNo = inBag.get("ACC_NO").toString();
			String mbrID = inBag.get("MBR_ID").toString();
			if (!userType.equals(MKK_KULLANICISI) && from.equals("TH41"))
				throw new KSPException(MY35_errorCode, "İşlemi yapan kullanıcı MKK kullanıcısı olmalıdır.");

			String selectedRegistryNo = inBag.existsBagKey("SELECTED_REG_NO") ? inBag.get("SELECTED_REG_NO").toString() : "";
			int size = inBag.getSize("TABLE");
			boolean[] updateRow = new boolean[size];

			for (int i = 0; i < size; i++) {
				String registryNo = inBag.get("TABLE", i, "MKK_SICIL_NO").toString();

				InvestorUpdate investorUpdate = AccountUtil.getInvestorUpdate(mbrID, registryNo, status);

				if ((fromTH38 || registryNo.equals(selectedRegistryNo)) && investorUpdate != null) {
					Message msg = null;
					if (null != investorUpdate.getMsgIdOid())
						msg = session.get(Message.class, investorUpdate.getMsgIdOid());

					if (msg != null) {
						MsgFunction msgFunc = CacheHelper.getCacheByOid(msg.getMsgFunctionOid(), MsgFunction.class);
						if (msgFunc != null)
							fromTH64 = msgFunc.getMsgFunction().equalsIgnoreCase(AccountConstants.PURPOSE_UPDATE_INVESTOR_MERNIS_VKN);
					}
				}

				Investor investor = AccountUtil.getInvestorByRegNo(registryNo, null);
				Account acc = AccountUtil.getAccount(mbrID, accNo, true);
				if ((investor.getInvStat().equalsIgnoreCase(PASIF) || acc.getAccBannedStat().equalsIgnoreCase(GECICI_ISLEM_YAPAMAZ)) && !fromTH64)
					throw new KSPException(Y309_errorCode, "Sicil 'Pasif' veya Hesap MKK'da işlem yapamaz olmamalıdır.");

				if (fromTH38 || registryNo.equals(selectedRegistryNo)) {
					if (investorUpdate != null) {
						updateRow[i] = true;

						if (!investorUpdate.getMbrIdOid().getMbrId().equals(mbrID)) {
							throw new KSPException(Y176_errorCode, "Değişikliği bildiren üye kodu ile onaylayan üye kodu aynı olmalıdır");
						}

						if (!investorUpdate.getStatusCode().equals(status)) {
							if (from.equals("TH40"))
								throw new KSPException(ErrorConstants.TM685_errorCode,
										"MKK SİCİL BİLGİ DEĞİŞİKLİK Listesinde durum kodu “IG-Giriş” olan bir kayıt olmalıdır.");
							else if (from.equals("TH41"))
								throw new KSPException(ErrorConstants.TM192_errorCode,
										" MKK SİCİL BİLGİ DEĞİŞİKLİK Listesinde durum kodu “GR-Giriş” olan bir kayıt olmalıdır.");
						}

						String uyruk = inBag.get("TABLE", i, "UYRUK").toString();
						String kimlikTipi = inBag.get("TABLE", i, "KIMLIK_TIPI").toString();

						if (investorUpdate.getNewTaxNo() != null) {// Vergi
																	// kimik no
																	// sahası
																	// değiştirildiyse
							Investor invExisting = AccountUtil.getInvestorByTaxNo(investorUpdate.getNewTaxNo(), null);
							if (invExisting != null) {
								if (fromTH64 || from.equals("TH41")) {
									SP regSP = new SP();
									regSP.put("SCREEN_REG_NO", selectedRegistryNo);
									regSP.put("EXISTING_REG_NO", String.valueOf(invExisting.getRegistryNo()));
									regSP = processRegNo(regSP);
									outBag = SPUtil.copySPIntoCSBag(regSP);
									outBag.put("HAS_Y085_ERROR", "1");
									outBag.put("INV_UPDATE_OID", investorUpdate.getObjid());
									return outBag;
								} /**
									 * else throw new KSPException(Y085_errorCode, "Vergi kimik no sahası değiştirildiyse INVESTORS listesinde aynı vergi kimlik no bulunmamalıdır." );
									 */
							}

							// KSP-10254 ile eklenmistir.
							if (!((uyruk.equalsIgnoreCase(UYRUK_YERLI) && (kimlikTipi.equalsIgnoreCase(KIMLIK_GERCEK))) ||
									(uyruk.equalsIgnoreCase(UYRUK_YABANCI) && (kimlikTipi.equalsIgnoreCase(KIMLIK_GERCEK))
											&& investorUpdate.getMernis() != null))) {

								TaxIdentityInfo maliye = MaliyeUtil.maliyeQueryDP(investorUpdate.getNewTaxNo());
								if (StringUtils.isNotBlank(investorUpdate.getNewTaxNo()) && StringUtils.isNotEmpty(maliye.getErrDesc())) {
									throw new KSPException(Y065_errorCode, "MALIYE tablosunda böyle bir kayıt yoktur.");
								}
							}
							// maliye = null;
						}
						if (investorUpdate.getNewTitle() != null) {// Ünvan
																	// sahası
																	// değiştirildiyse
							Investor inv = AccountUtil.getInvestorByTitle(investorUpdate.getNewTitle(), "");
							if (inv != null && !inv.getObjid().equals(investorUpdate.getRegNoOid().getObjid()))
								throw new KSPException(Y167_errorCode, "Unvan değiştirildiyse INVESTORS Listesinde aynı unvan olmamalıdır.");
						}

						if (investorUpdate.getForeignFlg().equals(UYRUK_YABANCI) && investorUpdate.getGercekTuzel().equals(KIMLIK_GERCEK)) {
							String firstName = "";
							String lastName = "";
							String fatherName = "";
							String motherName = "";
							String countryCode = "";
							String birthPlace = "";
							String birthDate = "";
							String gender = "";

							// CountryCode
							if (investorUpdate.getNewCountry() != null)
								countryCode = investorUpdate.getNewCountry().getCountryCode();
							else if (investorUpdate.getRegNoOid().getCountry() != null)
								countryCode = investorUpdate.getRegNoOid().getCountry().getCountryCode();

							// firstName
							if (investorUpdate.getNewFirstName() != null)
								firstName = investorUpdate.getNewFirstName();
							else if (investorUpdate.getRegNoOid().getFirstName() != null)
								firstName = investorUpdate.getRegNoOid().getFirstName();

							// lastName
							if (investorUpdate.getNewLastName() != null)
								lastName = investorUpdate.getNewLastName();
							else if (investorUpdate.getRegNoOid().getLastName() != null)
								lastName = investorUpdate.getRegNoOid().getLastName();

							// fatherName
							if (investorUpdate.getNewFatherName() != null)
								fatherName = investorUpdate.getNewFatherName();
							else if (investorUpdate.getRegNoOid().getFatherName() != null)
								fatherName = investorUpdate.getRegNoOid().getFatherName();

							// motherName
							if (investorUpdate.getNewMotherName() != null)
								motherName = investorUpdate.getNewMotherName();
							else if (investorUpdate.getRegNoOid().getMotherName() != null)
								motherName = investorUpdate.getRegNoOid().getMotherName();

							// birthPlace
							if (investorUpdate.getNewBirthPlace() != null)
								birthPlace = investorUpdate.getNewBirthPlace();
							else if (investorUpdate.getRegNoOid().getBirthPlace() != null)
								birthPlace = investorUpdate.getRegNoOid().getBirthPlace();

							// birthDate
							if (investorUpdate.getNewBirthDate() != null)
								birthDate = investorUpdate.getNewBirthDate();
							else if (investorUpdate.getRegNoOid().getBirthDate() != null)
								birthDate = investorUpdate.getRegNoOid().getBirthDate();

							// gender
							if (investorUpdate.getNewGender() != null)
								gender = investorUpdate.getNewGender();
							else if (investorUpdate.getRegNoOid().getGender() != null)
								gender = investorUpdate.getRegNoOid().getGender();

							Investor tmpInvestor = AccountUtil.getInvestorForeignReal(
									firstName,
									lastName,
									fatherName,
									motherName,
									countryCode,
									birthPlace,
									birthDate,
									gender,
									"");
							if (tmpInvestor != null && !tmpInvestor.getObjid().equals(investorUpdate.getRegNoOid().getObjid())) {
								throw new KSPException(Y178_errorCode,
										"Yabancı gerçek kişiye ait bir sicilde değişiklik yapıldıysa sistemde aynı verilere sahip bir yabancı gerçek kişi olmamalıdır.");
							}
						}
					} // sadece seçilen kayıtın onaylanması
				}
			}

			// MESAJIN İŞLENMESİ
			spIn.put("DESCRIPTION", inBag.existsBagKey("DESCRIPTION") ? inBag.get("DESCRIPTION").toString() : "");
			spIn.setServiceName(MksServiceEnum.MKK_TH40_UPDATE_INVESTOR_CONFIRM);
			spIn.put("MBR_ID", mbrID);
			spIn.put("FROM", from);
			for (int i = 0; i < size; i++) {
				if (updateRow[i]) {
					spIn.put("CRI_REG_NO", inBag.get("TABLE", i, "MKK_SICIL_NO").toString());
					if (fromTH64)
						spIn.put("FROM_TH64", "TH64");

					ServiceExecuter.execute(spIn);
				}
			}

			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	public static SP processRegNo(SP regSP) throws KSPException {
		String screenRegNo = regSP.getAsString("SCREEN_REG_NO");
		String existingRegNo = regSP.getAsString("EXISTING_REG_NO");
		Session session = null;
		boolean invRegPassExistsForScreenRegNo = false;
		boolean invRegPassExistsForExistingRegNo = false;
		SP returnSP = new SP();
		try {

			session = HibernateUtil.getSession();
			// inv_reg_passwd_req
			String invRegPassSQL = "select invRegPass from InvRegPasswdReq " +
					"invRegPass " +
					"where invRegPass.RegistryNoOid.registryNo=:regNo " +
					"and invRegPass.OpStat=:opStat " +
					"order by invRegPass.ReqDate desc";
			Query<InvRegPasswdReq> queryScreenReg = session.createQuery(invRegPassSQL);
			queryScreenReg.setParameter("regNo", Integer.parseInt(screenRegNo));
			queryScreenReg.setParameter("opStat", KSPConstants.ACTIVE);
			List<InvRegPasswdReq> listScreen = queryScreenReg.list();
			invRegPassExistsForScreenRegNo = (listScreen.size() > 0);

			Query<InvRegPasswdReq> queryExistingReg = session.createQuery(invRegPassSQL);
			queryExistingReg.setParameter("regNo", Integer.parseInt(existingRegNo));
			queryExistingReg.setParameter("opStat", "A");
			List<InvRegPasswdReq> listExisting = queryExistingReg.list();
			invRegPassExistsForExistingRegNo = (listExisting.size() > 0);

			// TH56dan manuel olarak gelirse küçük büyüktür karşılaştırması yap
			if (!invRegPassExistsForScreenRegNo && !invRegPassExistsForExistingRegNo) {
				if (Integer.valueOf(existingRegNo).compareTo(Integer.valueOf(screenRegNo)) >= 0) {
					returnSP.put("OLD_REG_NO", screenRegNo);
					returnSP.put("NEW_REG_NO", existingRegNo);
				}
				else {
					returnSP.put("OLD_REG_NO", existingRegNo);
					returnSP.put("NEW_REG_NO", screenRegNo);
				}
			}
			else if (invRegPassExistsForScreenRegNo && invRegPassExistsForExistingRegNo) {
				InvRegPasswdReq invPassReqScreen = (InvRegPasswdReq) listScreen.get(0);
				InvRegPasswdReq invPassReqExisting = (InvRegPasswdReq) listExisting.get(0);
				if (invPassReqScreen.getPassPrintStat().equals("H") && invPassReqExisting.getPassPrintStat().equals("H")) {
					if (Integer.parseInt(screenRegNo) > Integer.parseInt(existingRegNo)) {
						returnSP.put("OLD_REG_NO", existingRegNo);
						returnSP.put("NEW_REG_NO", screenRegNo);
					}
					else {
						returnSP.put("OLD_REG_NO", screenRegNo);
						returnSP.put("NEW_REG_NO", existingRegNo);
					}
				}
				else if (invPassReqScreen.getPassPrintStat().equals(KSPConstants.STAT_EVET) && invPassReqExisting.getPassPrintStat().equals(KSPConstants.STAT_EVET)) {
					InvestorLoginLog invRegScreenLoginLog = AccountUtil.getInvestorLastLoginInfo(screenRegNo, true);
					InvestorLoginLog invRegExistingLoginLog = AccountUtil.getInvestorLastLoginInfo(existingRegNo, true);

					boolean invLogExistsForScreenRegNo = invRegScreenLoginLog != null;
					boolean invLogExistsForExistingRegNo = invRegExistingLoginLog != null;

					if ((!invLogExistsForScreenRegNo && !invLogExistsForExistingRegNo) && invPassReqExisting.getPassPrintDate() != null) {
						MKKDateTime screenDate = new MKKDateTime(invPassReqScreen.getPassPrintDate());
							MKKDateTime existingDate = new MKKDateTime(invPassReqExisting.getPassPrintDate());
							if (MKKDateTimeUtil.isEqualsDate(screenDate, existingDate)) {
								if (Integer.valueOf(existingRegNo).compareTo(Integer.valueOf(screenRegNo)) >= 0) {
									returnSP.put("OLD_REG_NO", screenRegNo);
									returnSP.put("NEW_REG_NO", existingRegNo);
								}
								else {
									returnSP.put("OLD_REG_NO", existingRegNo);
									returnSP.put("NEW_REG_NO", screenRegNo);
								}
							}
							else if (MKKDateTimeUtil.isBeforeDate(screenDate, existingDate)) {
								returnSP.put("OLD_REG_NO", screenRegNo);
								returnSP.put("NEW_REG_NO", existingRegNo);
							}
							else {
								returnSP.put("OLD_REG_NO", existingRegNo);
								returnSP.put("NEW_REG_NO", screenRegNo);
							}
					}
					else if (invLogExistsForScreenRegNo ^ invLogExistsForExistingRegNo) {
						if (invLogExistsForScreenRegNo) {
							returnSP.put("OLD_REG_NO", existingRegNo);
							returnSP.put("NEW_REG_NO", screenRegNo);
						}
						else {
							returnSP.put("OLD_REG_NO", screenRegNo);
							returnSP.put("NEW_REG_NO", existingRegNo);
						}
					}
					else if (invLogExistsForScreenRegNo && invLogExistsForExistingRegNo) {
						if (invRegScreenLoginLog.getLoginDate().after(invRegExistingLoginLog.getLoginDate())) {
							returnSP.put("OLD_REG_NO", existingRegNo);
							returnSP.put("NEW_REG_NO", screenRegNo);
						}
						else {
							returnSP.put("OLD_REG_NO", screenRegNo);
							returnSP.put("NEW_REG_NO", existingRegNo);
						}
					}
				}
				else if (invPassReqScreen.getPassPrintStat().equals("E") || invPassReqExisting.getPassPrintStat().equals("E")) {
					if (invPassReqScreen.getPassPrintStat().equals("E")) {
						returnSP.put("OLD_REG_NO", existingRegNo);
						returnSP.put("NEW_REG_NO", screenRegNo);
					}
					else {
						returnSP.put("OLD_REG_NO", screenRegNo);
						returnSP.put("NEW_REG_NO", existingRegNo);
					}
				}
				else {// Digerleri icin HBX
					if (Integer.valueOf(existingRegNo).compareTo(Integer.valueOf(screenRegNo)) >= 0) {
						returnSP.put("OLD_REG_NO", screenRegNo);
						returnSP.put("NEW_REG_NO", existingRegNo);
					}
					else {
						returnSP.put("OLD_REG_NO", existingRegNo);
						returnSP.put("NEW_REG_NO", screenRegNo);
					}
				}

			}
			if (invRegPassExistsForScreenRegNo ^ invRegPassExistsForExistingRegNo) {
				if (invRegPassExistsForScreenRegNo) {
					returnSP.put("OLD_REG_NO", existingRegNo);
					returnSP.put("NEW_REG_NO", screenRegNo);
				}
				else {
					returnSP.put("OLD_REG_NO", screenRegNo);
					returnSP.put("NEW_REG_NO", existingRegNo);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return returnSP;
	}
}// end class
