/*
 * Created on 06.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.tvs;

import java.util.ArrayList;

import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

/**
 * @author fseyhan
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH14WS implements KSPConstants, ErrorConstants {

	public static SP matchingEntry(SP spIn) throws KSPException {
		try {

			String msgXml = spIn.getAsString("XML");
			tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage mess = ((AccountMessageDocument) Tools
					.unmarshal(msgXml)).getAccountMessage();

			// CHECK IF THE PURPOSE IN THE MESSAGE HEADER IS REAL.
			if (!mess.getAccountBody().getMatching().isSetMatchingEntry()) {
				throw new KSPException(ErrorConstants.MH_F_errorCode, "Purpose in Message Header does not match to purpose in Message XML.");
			}

			// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....
			tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry matching = mess
					.getAccountBody().getMatching().getMatchingEntry();

			String mbrID = matching.getInstCode().toString();
			String accNo = matching.getInvsAccNo().toString();
			int partcipantsCount = matching.getAccountParticipantsArray().length;
			tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants accParticipants[] = matching
					.getAccountParticipantsArray();

			Account account = AccountUtil.getAccount(mbrID, accNo, true);
			if (account == null || AccountUtil.hasAccInvestors(mbrID, accNo)) {// kayıt
																				// yok
																				// veya
																				// var
																				// ama
																				// eşleşmiş
				throw new KSPException(TM91_errorCode,
						"ACCS_IN_MBRS Listesinde Üye kodu ve Hesap no’ya ait durumu “Eşleşmemiş” olan bir kayıt olmalıdır.");
			}
			if (account.getAccType().equals(KSPConstants.HESAP_TIPI_HAMILINE)) {// hesap
																				// tekil
				throw new KSPException(Y129_errorCode, "Eşleştirilecek hesap hamiline olmamalıdır");
			}
			if (AccountUtil.getTempAccInMbr(mbrID, accNo, KSPConstants.ESLESME_GIRIS) != null) {
				throw new KSPException(TM92_errorCode, "EŞLEŞME BEKLEYEN HESAP listesinde Üye kodu + Hesap no’ya ait bir kayıt olmamalıdır.");
			}

			if (account.getJointAcc().equals(TEKIL_HESAP) && partcipantsCount > 1) {
				throw new KSPException(Y179_errorCode, "Tekil hesaplar ile birden fazla kimlik eşleştirilemez.");
			}
			if (account.getJointAcc().equals(MUSTEREK_HESAP) && partcipantsCount < 2) {
				throw new KSPException(TM99_errorCode, "Müşterek hesaplar için birden fazla kimlik olmalı");
			}

			if (account.getJointAcc().equals(MUSTEREK_HESAP) && account.getAccPartnershipType().equals(ORTAKLIK_TIPI_ORANSAL)) {
				int sumPartnerPct = 0;
				for (int i = 0; i < partcipantsCount; i++) {
					sumPartnerPct += Integer.parseInt(accParticipants[i].getPartnershipRatio().toString());
				}
				if (sumPartnerPct != 100) {
					throw new KSPException(TM96_errorCode, "Ortaklık payı toplamları 100 olmalıdır");
				}
			}

			spIn.put("MEMBER_ID", mbrID);
			spIn.put("ACC_NO", accNo);
			spIn.put("ACC_CLASS", account.getAccountClass().getAccClass());
			spIn.put("ACC_TYPE", account.getAccType());
			spIn.put("JOINT_ACC", account.getJointAcc());
			spIn.put("PARTNERSHIP_TYPE", account.getAccPartnershipType());
			spIn.put("PROCESS_TYPE", "GIRIS");

			ArrayList arrEqual = new ArrayList();
			String firstName = "";
			String lastName = "";
			String birthDate = "";
			String taxNo = "";
			String title = "";

			// PROCESS ORDERS.
			for (int orderIndex = 0; orderIndex < partcipantsCount; ++orderIndex) {
				tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants order = accParticipants[orderIndex];
				spIn.put("ORDER_INDEX", orderIndex);

				String domReal = order.getDomesticForeign().toString();// Uyruk
																		// :
																		// Yerli/yabancı
				String real = order.getParticipantIdentityType().toString();// Kimlik
																			// tipi
																			// :
																			// Gerçek,Tüzel,Fon,YatOrtk,Diğer
				String criRegisterNumber = order.isSetCRIRegNo() ? order.getCRIRegNo().toString() : "";// MKKSicil
																										// No
				String partnerPct = order.getPartnershipRatio().toString();
				String taxPayerType = order.getTaxpayerType().toString();
				spIn.put("UYRUK", domReal);
				spIn.put("KIMLIK_TIPI", real);
				spIn.put("ORTAKLIK_ORANI", partnerPct);
				spIn.put("MUKELLEF_TURU", taxPayerType);
				if (!criRegisterNumber.equals("")) {
					spIn.put("MKK_SICIL_NO", criRegisterNumber);
				}
				if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL) && taxPayerType.equals(DAR_MUKELLEF)) {
					spIn.put("DAIMI_TEMSILCI", order.getIsPermanentRepr().toString());// daimi
																						// temsilci
																						// Y,N
				}

				tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity participant = order.getParticipant();

				if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
					firstName = participant.getDomesticReal().getDRName().toString();
					spIn.put("ADI", firstName);
					lastName = participant.getDomesticReal().getDRSurname().toString();
					spIn.put("SOYADI", lastName);
					spIn.put("TC_KIMLIK_NO", participant.getDomesticReal().getDRIdentityNo().toString());
					birthDate = participant.getDomesticReal().getDRBirthDate().toString();
					spIn.put("DOGUM_TARIHI", birthDate);
					taxNo = participant.getDomesticReal().getDRTaxIdentityNo().toString();
					spIn.put("VERGI_KIMLIK_NO", taxNo);
				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
					spIn.put("UNVANI", participant.getDomesticLegal().getDLTitle().toString());
					spIn.put("SEKTOR", participant.getDomesticLegal().getDLSectorCode().toString());
					spIn.put("ALT_SEKTOR", participant.getDomesticLegal().getDLSubSectorCode().toString());
					taxNo = participant.getDomesticLegal().getDLTaxIdentityNo().toString();
					spIn.put("VERGI_KIMLIK_NO", taxNo);
				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK)) {
					spIn.put("UNVANI", participant.getTrust().getTTitle().toString());
					spIn.put("SEKTOR", participant.getTrust().getTSectorCode().toString());
					spIn.put("ALT_SEKTOR", participant.getTrust().getTSubSectorCode().toString());
					spIn.put("SWIFT_KODU", participant.getTrust().getTSwiftBIC().toString());
					taxNo = participant.getTrust().getTTaxIdentityNo().toString();
					spIn.put("VERGI_KIMLIK_NO", taxNo);
				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {
					spIn.put("UNVANI", participant.getDomesticFund().getDFTitle().toString());
					spIn.put("SWIFT_KODU", participant.getDomesticFund().getDFSwiftBIC().toString());
					taxNo = participant.getDomesticFund().getDFTaxIdentityNo().toString();
					spIn.put("VERGI_KIMLIK_NO", taxNo);
				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {
					spIn.put("ADI", participant.getForeignReal().getFRName().toString());
					spIn.put("SOYADI", participant.getForeignReal().getFRSurname().toString());
					spIn.put("KIMLIK_SERI_NO", participant.getForeignReal().getFRIdentityNo().toString());
					spIn.put("BABA_ADI", participant.getForeignReal().getFRFatherName().toString());
					spIn.put("ANNE_ADI", participant.getForeignReal().getFRMotherName().toString());
					spIn.put("ULKE", participant.getForeignReal().getFRCountryCode().toString());
					spIn.put("DOGUM_YERI", participant.getForeignReal().getFRBirthPlace().toString());
					spIn.put("DOGUM_TARIHI", participant.getForeignReal().getFRBirthDate().toString());
					spIn.put("CINSIYETI", participant.getForeignReal().getFRGender().toString());
					taxNo = participant.getForeignReal().getFRTaxIdentityNo().toString();
					spIn.put("VERGI_KIMLIK_NO", taxNo);
				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
					spIn.put("UNVANI", participant.getForeignLegal().getFLTitle().toString());
					spIn.put("SEKTOR", participant.getForeignLegal().getFLSectorCode().toString());
					spIn.put("ALT_SEKTOR", participant.getForeignLegal().getFLSubSectorCode().toString());
					spIn.put("TEMSILCI_UNVANI", participant.getForeignLegal().getFLTaxIdentityTitle().toString());
					taxNo = participant.getForeignLegal().getFLTaxIdentityNo().toString();
					spIn.put("VERGI_KIMLIK_NO", taxNo);
				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
					spIn.put("UNVANI", participant.getForeignFund().getFFTitle().toString());
					spIn.put("SWIFT_KODU", participant.getForeignFund().getFFSwiftBIC().toString());
					spIn.put("TEMSILCI_UNVANI", participant.getForeignFund().getFFTaxTitle().toString());
					taxNo = participant.getForeignFund().getFFTaxIdentityNo().toString();
					spIn.put("VERGI_KIMLIK_NO", taxNo);
				}
				else if (real.equals(KIMLIK_DIGER)) {
					title = participant.getOther().getOtherTitle().toString();
					spIn.put("UNVANI", title);
				}

				tr.com.mkk.ksp.common.message.v0005.AddressType addressType[] = order.getAddressArray();
				for (int i = 0; i < addressType.length; i++) {
					tr.com.mkk.ksp.common.message.v0005.AddressType address = addressType[i];
					String adresTip = "IRTIBAT";
					spIn.put("ADRES_" + adresTip + "_TEL", address.getTelephoneNumber().toString());
					spIn.put("ADRES_" + adresTip + "_CEP", address.getCellTelephoneNumber().toString());
					spIn.put("ADRES_" + adresTip + "_FAX", address.getFaxNumber().toString());
					spIn.put("ADRES_" + adresTip + "_EMAIL1", address.getEmail1().toString());
					spIn.put("ADRES_" + adresTip + "_EMAIL2", address.getEmail2().toString());
					spIn.put("ADRES_" + adresTip + "_EMAIL3", address.getEmail3().toString());
					String contactCountry = address.getCountryCode().toString();
					spIn.put("ADRES_" + adresTip + "_ULKE", contactCountry);
					spIn.put("ADRES_" + adresTip + "_POSTA_KODU", address.getPostalCode().toString());
					spIn.put("ADRES_" + adresTip + "_SEMT", address.getWard().toString());
					if (contactCountry.equals(TURKIYE)) {
						spIn.put("ADRES_" + adresTip + "_MAHALLE", address.getDistrict().toString());
					}
					else {
						spIn.put("ADRES_" + adresTip + "_YABANCI_BOLGE", address.getDistrict().toString());
					}
					spIn.put("ADRES_" + adresTip + "_ILCE", address.getTownship().toString());
					spIn.put("ADRES_" + adresTip + "_ADRES1", address.getAddressPartOne().toString());
					spIn.put("ADRES_" + adresTip + "_ADRES2", address.getAddressPartSecond().toString());
					spIn.put("ADRES_" + adresTip + "_ADRES3", address.getAddressPartThird().toString());
					if (contactCountry.equals(TURKIYE)) {
						spIn.put("ADRES_" + adresTip + "_IL", address.getCity().toString());
					}
					else {
						spIn.put("ADRES_" + adresTip + "_YABANCI_IL", address.getCity().toString());
					}
				}

				if (!"".equals(birthDate)) {
					birthDate = birthDate.substring(0, 4);
				}
				// kimlikler farklı olmalı
				String matchString = firstName + lastName + criRegisterNumber + birthDate + taxNo + title;
				if (arrEqual.contains(matchString)) {
					throw new KSPException(Y159_errorCode, "Hesap Müşterek ise eşleştirilen kimlikler birbirinden farklı olmalıdır.");
				}
				else {
					arrEqual.add(matchString);
				}

				spIn.setServiceName(MksServiceEnum.ACCOUNT_NEW_MATCHING);
				ServiceExecuter.execute(spIn);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}
}
