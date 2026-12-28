package tr.com.mkk.ksp.distress;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HCZKO_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.internal.AutomaticDistComp;
import tr.com.mkk.ksp.distress.internal.AutomaticDistress;
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.internal.DistressUtil;
import tr.com.mkk.ksp.distress.orm.DistInfoUpdateLog;
import tr.com.mkk.ksp.distress.orm.DistressBalance;
import tr.com.mkk.ksp.distress.orm.DistressInfoRelation;
import tr.com.mkk.ksp.distress.orm.DistressInformation;
import tr.com.mkk.ksp.distress.orm.DistressList;
import tr.com.mkk.ksp.distress.orm.DistressTransactions;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Distress)
public class HC10 {

	/**
	 * Manuel ve CSV den gelen hacizler için kontrolleri yapmaktadır
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */

	public static SP checkDistressInfo(SP inSp) throws KSPException {
		SP outSp = new SP();
		SP tempSp = new SP();

		try {
			String senderMember = inSp.getAsString("MKK_HC_SENDER_MEMBER");// Bildirim
																			// Yapan
																			// Üye
			String automaticDistress = inSp.getAsString("MKK_HC_OTOMATIK_HACIZ");

			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
			tempSp.put("CRI_REG_NO", inSp.getAsString("MKK_HC_YATIRIMCI_SICIL"));
			tempSp.put("INV_STAT", "ALL");
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				String accOid = null;
				SP temp = new SP();
				for (int i = 0; i < tempSp.getSize("LIST"); i++) {
					accOid = tempSp.get("LIST", i, "ACC_OID").toString();

					temp.clear();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					temp.put("OID", accOid);
					temp = ServiceExecuter.execute(temp);
					if (!temp.isEmpty()) {
						if(!inSp.existsKey("IS_CSV")) {
							for (int j = 0; j < inSp.getSize("MKK_HC_TABLO"); j++) {
								if (inSp.get("MKK_HC_TABLO", j, "MKK_HC_CHECK").toString().equals("1") && 
										temp.getAsString("MEMBER_ID").equals(inSp.get("MKK_HC_TABLO", j, "MKK_HC_ARACI_KURUM").toString())
										&& temp.getAsString("ACC_BANN_STAT").equals(KSPConstants.IFLAS))
									throw new KSPException(ErrorConstants.Y152_errorCode, "Yatırımcı Hesaplarına İflas Nedeniyle Haciz Uygulanamamaktadır");
							}							
						}
						
						if (inSp.existsKey("IS_CSV") && temp.getAsString("ACC_BANN_STAT").equals(KSPConstants.IFLAS))
							throw new KSPException(ErrorConstants.Y152_errorCode, "Yatırımcı Hesaplarına İflas Nedeniyle Haciz Uygulanamamaktadır");
					}
				}
			}
			else {
				throw new KSPException(ErrorConstants.Y017_errorCode, "Yatırımcı sicil numarası tanımlı olmalıdır.");
			}

			SP privilege = new SP();
			if (inSp.existsKey("IS_CSV") && inSp.get("IS_CSV").toBoolean()) {
				privilege.put("USER_CODE", inSp.getAsString("MKK_HC_SENDER"));
				privilege.put("MBR_ID", inSp.getAsString("MKK_HC_SENDER_MEMBER"));
				privilege.put("MSG_PURPOSE", DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY_CSV);
			}
			else {
				privilege.put("USER_CODE", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
				privilege.put("MBR_ID", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
				privilege.put("MSG_PURPOSE", DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY);
			}
			privilege.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);

			DistressUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilege);

			if (inSp.getSize("MKK_HC_TABLO") > 0) {
				for (int i = 0; i < inSp.getSize("MKK_HC_TABLO"); i++) {
					if (inSp.get("MKK_HC_TABLO", i, "MKK_HC_CHECK").toString().equals("1")) {
						if (StringUtils.isNotBlank(inSp.get("MKK_HC_TABLO", i, "MKK_HC_RT_LIST_OID").toString())) {
							SP rtSP = new SP();
							rtSP.setServiceName(MksServiceEnum.MKK_RT_FIND_RELATED_PL_LIST);
							rtSP.put("PL_LIST_OID", inSp.get("MKK_HC_TABLO", i, "MKK_HC_RT_LIST_OID").toString());
							rtSP = ServiceExecuter.execute(rtSP);
							if (rtSP.getSize("TABLE") > 0) {
								SP accountSP = DistressUtil.getAccountSP(rtSP.getAsString("TABLE", 0, "SENDER_ACCOUNT"));
								DistressUtil.validateAccountOfInvestor(accountSP.getAsString("MEMBER_ID"), accountSP.getAsString("ACC_NO"),
										inSp.getAsString("MKK_HC_YATIRIMCI_SICIL"));
							}
							else {
								DistressUtil.validateAccountOfInvestor(inSp.getAsString("MKK_HC_TABLO", i, "MKK_HC_ARACI_KURUM"),
										inSp.getAsString("MKK_HC_TABLO", i, "MKK_HC_HESAP_NO"), inSp.getAsString("MKK_HC_YATIRIMCI_SICIL"));
							}
						}
						else
							DistressUtil.validateAccountOfInvestor(inSp.getAsString("MKK_HC_TABLO", i, "MKK_HC_ARACI_KURUM"),
									inSp.getAsString("MKK_HC_TABLO", i, "MKK_HC_HESAP_NO"), inSp.getAsString("MKK_HC_YATIRIMCI_SICIL"));
					}
				}
			}

			// Gönderen Üye Kontrol İşlemleri
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			if (senderMember.equals(KSPConstants.MKK_CODE))
				tempSp.put("USER_TYPE", KSPConstants.MKK_KULLANICISI);
			else
				tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			tempSp.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
			tempSp.put("MSG_FUNCTION", DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tempSp.put("MEMBER_ID", senderMember);
			tempSp = ServiceExecuter.execute(tempSp);
			outSp.put("MKK_HC_FROM_OID", tempSp.get("MBR_OID").toString());

			if (automaticDistress.equals("1"))
				if (!senderMember.equals(KSPConstants.MKK_CODE))
					throw new KSPException(ErrorConstants.TM165_errorCode, "Haciz Gönderen Üye MKK Olmalıdır!.");

			tempSp.clear();
			if (ServiceExecuter.execute(
					tempSp.setServiceName(MksServiceEnum.BANKRUPT_EXISTS_BANKRUPT_SUSPEND_INFO).put("REGISTRY_NO",
							inSp.getAsString("MKK_HC_YATIRIMCI_SICIL")))
					.get("EXISTS").toBoolean())
				throw new KSPException(ErrorConstants.HC059_errorCode, "");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}

	/**
	 * Hacizin DistInfo kayıdını yaratmaktadır
	 * 
	 * @param inSp
	 * @param session
	 * @return
	 * @throws KSPException
	 * @throws HibernateException
	 */

	public static SP createDistInfoRecord(SP inSp) throws KSPException {

		SP outSP = new SP();
		Session session = null;
		DistressInformation disInfo = new DistressInformation();

		try {

			session = HibernateUtil.getSession();

			String senderOid = "";
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			temp.put("USER_CODE", inSp.getAsString("MKK_HC_SENDER"));
			temp = ServiceExecuter.execute(temp);
			if (temp.existsKey("USER_OID"))
				senderOid = temp.getAsString("USER_OID");

			Query<?> query = session.createQuery("select disInfo from DistressInformation disInfo " +
					"where disInfo.fileNo = :fileNo " +
					"and disInfo.taxOffice = :office and disInfo.opStat in ('GR','ON') and disInfo.distType = :distType");

			query.setParameter("fileNo", inSp.getAsString("MKK_HC_DOSYA_NUMARASI"));
			query.setParameter("office", inSp.getAsString("MKK_HC_VERGI_DAIRESI"));
			query.setParameter("distType", inSp.existsKey("DIST_TYPE") ? inSp.getAsString("DIST_TYPE") : DistressConstants.E_HACIZ_KARARI_DHA_KOD);

			List list = query.list();

			if (!list.isEmpty()) {
				if (inSp.existsKey("MKK_HC_TEKRAR_ALACAK_MIKTARI"))
					disInfo.setCreditAmount(inSp.get("MKK_HC_TEKRAR_ALACAK_MIKTARI").toBigDecimal());
				else
					disInfo.setCreditAmount(inSp.get("MKK_HC_ALACAK_MIKTARI").toBigDecimal());
				outSP.put("MKK_HC_REPEATED", "1");
			}
			else {
				disInfo.setCreditAmount(inSp.get("MKK_HC_ALACAK_MIKTARI").toBigDecimal());
				outSP.put("MKK_HC_REPEATED", "0");
			}
			disInfo.setRefNo(new BigDecimal(DistressUtil.getRefNo("SEQ_DISTRESS_CONTRACTNO")));

			disInfo.setCreditMoneyType(inSp.getAsString("MKK_HC_ALACAK_PARA_BIRIMI"));
			disInfo.setAutoDistress(inSp.getAsString("MKK_HC_OTOMATIK_HACIZ"));
			disInfo.setReason(inSp.getAsString("MKK_HC_KARAR"));
			disInfo.setDistressInvOid(inSp.getAsString("MKK_HC_INV_REG_NO_OID"));
			disInfo.setExecutiveOffice(inSp.getAsString("MKK_HC_ICRA_DAIRESI"));
			if (inSp.existsKey("MKK_HC_SOURCE") && inSp.getAsString("MKK_HC_SOURCE").equals(DistressConstants.MSG_CHANNEL_EDISTRESS))
				disInfo.setTaxOffice(inSp.getAsString("MKK_HC_VERGI_DAIRESI"));
			disInfo.setExplanation(inSp.getAsString("MKK_HC_ACIKLAMA"));
			disInfo.setFileNo(inSp.getAsString("MKK_HC_DOSYA_NUMARASI"));
			disInfo.setIsCredit(inSp.getAsString("MKK_HC_BEKLENEN_ALACAK"));
			disInfo.setIsSubdivision(inSp.getAsString("MKK_HC_FERILERI_ICER"));
			if (inSp.getAsString("MKK_HC_SENDER_MEMBER").equals(KSPConstants.MKK_CODE))
				disInfo.setOwnerFlag("0");
			else
				disInfo.setOwnerFlag("1");
			disInfo.setNoticeDate(new MKKDateTime().getDateTime());
			disInfo.setOpStat("GR");
			disInfo.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			disInfo.setUsercode(inSp.getAsString("MKK_HC_SENDER"));
			disInfo.setUsercodeMbrIdOid(DistressUtil.call_ACCOUNT_GET_MEMBER(inSp.getAsString("MKK_HC_SENDER_MEMBER"), "").getAsString("MBR_OID"));
			disInfo.setMsgIdOid(inSp.getAsString("MKK_HC_MSG_OID"));
			disInfo.setDistType(inSp.getAsString("DIST_TYPE"));

			session.save(disInfo);

			session.flush();

			DistInfoUpdateLog diul = new DistInfoUpdateLog();
			diul.setExecutiveOffice(disInfo.getExecutiveOffice());
			diul.setFileNo(disInfo.getFileNo());
			diul.setReason(disInfo.getReason());
			diul.setCreditAmount(disInfo.getCreditAmount());
			diul.setDistRemovalFlag(disInfo.getDistRemovalFlag());
			diul.setExplanation(disInfo.getExplanation());
			diul.setRelatedRefOid(disInfo.getObjid());

			diul.setOpType(DistressConstants.OP_TYPE_G);
			diul.setMsgIdOid(disInfo.getMsgIdOid());
			diul.setSdrMbrUserOid(senderOid);
			diul.setRecDate(new MKKDateTime().getDateTime());
			diul.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(diul);

			session.flush();

			outSP.put("MKK_HC_DIST_INF_OID", disInfo.getObjid());
			outSP.put("MKK_HC_DIST_REF_NO", disInfo.getRefNo());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSP;
	}

	/**
	 * MKK_HC_CREATE_MANUEL_DISTRESS Manuel haciz koyan servis
	 * 
	 * @param inSp
	 * @param session
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 * @throws HibernateException
	 */

	@MksService(serviceName = MksServiceEnum.MKK_HC_CREATE_MANUEL_DISTRESS)
	public SP createManuelDistress(SP inSp) throws KSPException {

		SP orderRelParam = new SP();
		SP outSp = new SP();
		String error = "";
		outSp.put("ERROR_MESSAGE", error);
		String invRegNoOid = ServiceExecuter.execute(new SP()
				.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO)
				.put("CRI_REG_NO", inSp.getAsString("MKK_HC_YATIRIMCI_SICIL"))
				.put("INV_STAT", "ALL")).getAsString("INV_OID");

		inSp.put("MKK_HC_INV_REG_NO_OID", invRegNoOid);
		// vergi dairesi gelmiyor, e-hacize dair olan bir kavram
		inSp.put("MKK_HC_VERGI_DAIRESI", "XXX");

		if (inSp.getAsString("MKK_HC_KARAR").equals(DistressConstants.HACIZ_KARARI) ||
				inSp.getAsString("MKK_HC_KARAR").equals(DistressConstants.IHTIYATI_HACIZ_KARARI))
			inSp.put("DIST_TYPE", DistressConstants.HACIZ_KARARI_DHA_KOD);
		else if (inSp.getAsString("MKK_HC_KARAR").equals(DistressConstants.KIYMETE_TEDBIR) ||
				inSp.getAsString("MKK_HC_KARAR").equals(DistressConstants.HESABA_TEDBIR))
			inSp.put("DIST_TYPE", DistressConstants.TEDBIR_KARARI_DHA_KOD);

		inSp.put("MKK_HC_VERGI_DAIRESI", "XXX");

		MkkLogger.log(MkkLevel.INFO, "DistInfo kaydi yaratiliyor: Icra Dairesi : " + inSp.getAsString("MKK_HC_ICRA_DAIRESI") + " Dosya Numarasi : "
				+ inSp.getAsString("MKK_HC_DOSYA_NUMARASI"));

		inSp.putAll(createDistInfoRecord(inSp));

		MkkLogger.log(MkkLevel.INFO, "DistInfo kaydi yaratildi: Oid : " + inSp.getAsString("MKK_HC_DIST_INF_OID"));

		SP invSp = ServiceExecuter.execute(new SP()
				.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID)
				.put("OID", inSp.get("MKK_HC_INV_REG_NO_OID").toString())
				.put("INV_STAT", "ALL"));

		orderRelParam.put("MKK_HC_BILDIRIM_TARIHI", inSp.getAsString("MKK_HC_BILDIRIM_TARIHI"))
				.put("MKK_HC_DOSYA_NUMARASI", inSp.getAsString("MKK_HC_DOSYA_NUMARASI"))
				.put("MKK_HC_ICRA_DAIRESI", inSp.getAsString("MKK_HC_ICRA_DAIRESI"))
				.put("MKK_HC_ALACAK_PARA_BIRIMI", inSp.getAsString("MKK_HC_ALACAK_PARA_BIRIMI"))
				.put("MKK_HC_ALACAK_MIKTARI", inSp.getAsString("MKK_HC_ALACAK_MIKTARI"))
				.put("MKK_HC_KARAR", inSp.getAsString("MKK_HC_KARAR"))
				.put("MKK_HC_ACIKLAMA", inSp.getAsString("MKK_HC_ACIKLAMA"))
				.put("MKK_HC_INV_REG_NO", inSp.getAsString("MKK_HC_YATIRIMCI_SICIL"))
				.put("MKK_HC_INV_FIRST_NAME", invSp.getAsString("FIRST_NAME"))
				.put("MKK_HC_INV_LAST_NAME", invSp.getAsString("LAST_NAME"))
				.put("MKK_HC_INV_TITLE", invSp.getAsString("TITLE"))
				.put("SENDER", inSp.getAsString("MKK_HC_SENDER"))
				.put("SENDER_MEMBER", inSp.getAsString("MKK_HC_SENDER_MEMBER"))
				.put("MKK_SENDER_REFERENCE", "")
				.put("MKK_RT_MSG_ID", inSp.getAsString("MKK_RT_MSG_ID"))
				.put("MESSAGE_OID", inSp.getAsString("MKK_HC_MSG_OID"))
				.put("MKK_HC_DIST_INF_OID", inSp.getAsString("MKK_HC_DIST_INF_OID"))
				.put("MKK_HC_INV_REG_NO_OID", inSp.getAsString("MKK_HC_INV_REG_NO_OID"))
				.put("MKK_HC_DIST_REF_NO", inSp.getAsString("MKK_HC_DIST_REF_NO"));

		boolean tableSelected = false;
		boolean checkBalance = false;
		int hcz_index = 0;

		for (int i = 0; i < inSp.getSize("MKK_HC_TABLO"); i++) {
			if (inSp.get("MKK_HC_TABLO", i, "MKK_HC_CHECK").toString().equals("1")) {
				tableSelected = true;

				if (!(inSp.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET").toString().equals("0")
						|| inSp.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET").toString().equals("0.000"))) {

					if ((inSp.get("MKK_HC_TABLO", i, "IS_DIBS").toString().equals("1") || inSp.get("MKK_HC_TABLO", i, "IS_OST").toString().equals("1")
							|| inSp.get("MKK_HC_TABLO", i, "IS_FON").toString().equals("1")
							|| inSp.get("MKK_HC_TABLO", i, "IS_VR").toString().equals("1")
							|| inSp.get("MKK_HC_TABLO", i, "IS_VDK").toString().equals("1")
							|| inSp.get("MKK_HC_TABLO", i, "IS_ELUS").toString().equals("1"))
							&& DistressUtil.hasScale(inSp.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET").toBigDecimal().setScale(3)))
						throw new KSPException(ErrorConstants.HC009_errorCode, "Kiymet sinifi DIBS ise, Haciz girilecek adet küsuratli olamaz.");

					/**
					 * Manuel haciz işleminde isin_mic isin_cross_list tablosunda yer alırsa ve küsuratı var ise hata veriyoruz, koşul olması ve tablodaki digit alanının 0 olması
					 */
					if (DistressUtil
							.controlIsinCrossList(DistressUtil.getIsinMicSP("", inSp.get("MKK_HC_TABLO", i, "MKK_HC_MIC").toString(),
									inSp.get("MKK_HC_TABLO", i, "MKK_HC_ISIN").toString()).getAsString("ISIN_MIC_OID"))
							&& DistressUtil.hasScale(inSp.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET").toBigDecimal().setScale(3)))
						throw new KSPException(ErrorConstants.KT143_errorCode,
								"Kiymet sinifi DIBS veya OST ise, Haciz girilecek adet küsuratli olamaz.");

					checkBalance = true;

					orderRelParam.setServiceName(MksServiceEnum.MKK_HC10_CREATE_DISTRESS_INFORMATION)
							.put("PURPOSE", DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY)
							.put("SENDER_REFERENCE", "").put("VERSION", KSPConstants.VERSION)
							.put("TYPE", KSPConstants.HACIZ_ISLEMLERI)
							.put("MKK_HC_ARACI_KURUM", inSp.get("MKK_HC_TABLO", i, "MKK_HC_ARACI_KURUM").toString())
							.put("MKK_HC_YATIRIMCI_HESAP", inSp.get("MKK_HC_TABLO", i, "MKK_HC_HESAP_NO").toString())
							.put("MKK_HC_YATIRIMCI_ALT_HESAP", inSp.get("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP").toString())
							.put("MKK_HC_MIC", inSp.get("MKK_HC_TABLO", i, "MKK_HC_MIC").toString())
							.put("MKK_HC_ISIN", inSp.get("MKK_HC_TABLO", i, "MKK_HC_ISIN").toString())
							.put("MKK_HC_EK_TANIM", inSp.get("MKK_HC_TABLO", i, "MKK_HC_EK_TANIM").toString())
							.put("MKK_HC_HACZE_ADET", inSp.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET").toString())
							.put("IS_FON", inSp.get("MKK_HC_TABLO", i, "IS_FON").toString())
							.put("IS_VR", inSp.get("MKK_HC_TABLO", i, "IS_VR").toString())
							.put("IS_VDK", inSp.get("MKK_HC_TABLO", i, "IS_VDK").toString())
							.put("IS_ELUS", inSp.get("MKK_HC_TABLO", i, "IS_ELUS").toString())
							.put("ORDER_INDEX", hcz_index + 1);

					if (!StringUtils.isEmpty(inSp.getAsString("MKK_HC_TABLO", i, "MKK_HC_RT_LIST_OID"))) {
						orderRelParam.put("MKK_HC_RT_LIST_OID", inSp.get("MKK_HC_TABLO", i, "MKK_HC_RT_LIST_OID").toString());
					}
					else {
						if (orderRelParam.existsKey("MKK_HC_RT_LIST_OID"))
							orderRelParam.remove("MKK_HC_RT_LIST_OID");
					}

					if (!StringUtils.isEmpty(inSp.getAsString("MKK_HC_TABLO", i, "MKK_HC_DIST_LIST_OID"))) {
						orderRelParam.put("MKK_HC_DIST_LIST_OID", inSp.get("MKK_HC_TABLO", i, "MKK_HC_DIST_LIST_OID").toString());
					}
					else {
						if (orderRelParam.existsKey("MKK_HC_DIST_LIST_OID"))
							orderRelParam.remove("MKK_HC_DIST_LIST_OID");
					}

					try {
						MkkLogger.log(MkkLevel.INFO, "MKK_HC10_CREATE_DISTRESS_INFORMATION servisi cagriliyor: Icra Dairesi : "
								+ inSp.getAsString("MKK_HC_ICRA_DAIRESI") + " Dosya Numarasi : " + inSp.getAsString("MKK_HC_DOSYA_NUMARASI"));
						ServiceExecuter.execute(orderRelParam);
					}
					catch (KSPException e) {
						error = error.trim() + "Emir :" + (i + 1) + "," + "Error Reason : " + e.getMessage() + ",";
						outSp.put("ERROR_MESSAGE", error);
						ExceptionHandler.throwException(e);
					}
					hcz_index++;
				}
			}
		}

		if (tableSelected && !checkBalance)
			throw new KSPException(ErrorConstants.HC052_errorCode, "Haciz girilecek adet sıfırdan büyük olmalıdır.");

		if (!(inSp.getSize("MKK_HC_TABLO") == 0) && tableSelected && !checkBalance)
			throw new KSPException(ErrorConstants.HC052_errorCode, "Haciz girilecek adet sıfırdan büyük olmalıdır.");

		return outSp;
	}

	/**
	 * MKK_HC_CREATE_MANUEL_DISTRESS_APPROVE Manuel haciz koyan servis onayı
	 * 
	 * @param inSp
	 * @param session
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 * @throws HibernateException
	 */

	@MksService(serviceName = MksServiceEnum.MKK_HC_CREATE_MANUEL_DISTRESS_APPROVE)
	public SP createManuelDistressApprove(SP inSp) throws KSPException {

		boolean approveAccess = false;
		SP outSp = new SP();
		String error = "";
		outSp.put("ERROR_MESSAGE", error);
		Session session = null;

		try {
			DistressUtil.checkPrivilege(DistressConstants.HC10_PURPOSE_APPROVE, inSp.getAsString("MKK_HC_SENDER"),
					inSp.getAsString("MKK_HC_SENDER_MEMBER"));
			approveAccess = true;
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, e);
		}

		if (approveAccess) // Onaylama Yetkisi var
		{
			outSp.put("APPROVE", "1");
			try {
				SP spInvestor = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID)
						.put("OID", inSp.get("MKK_HC_INV_REG_NO_OID").toString())
						.put("INV_STAT", "ALL"));

				SP approveSp = new SP().setServiceName(MksServiceEnum.MKK_HC10_APPROVE)
						.put("MKK_HC_SENDER", inSp.getAsString("MKK_HC_SENDER"))
						.put("MKK_HC_SENDER_MEMBER", inSp.getAsString("MKK_HC_SENDER_MEMBER"))
						.put("MKK_SENDER_REFERENCE", "").put("MESSAGE_OID", inSp.getAsString("MKK_HC_MSG_OID"))
						.put("MKK_HC_MSG_ID", inSp.getAsString("MKK_RT_MSG_ID"))
						.put("SENDER_REFERENCE", "")
						.put("SENDER_MEMBER", inSp.getAsString("MKK_HC_SENDER_MEMBER"))
						.put("PURPOSE", DistressConstants.HC10_PURPOSE_APPROVE)
						.put("VERSION", KSPConstants.VERSION)
						.put("TYPE", KSPConstants.HACIZ_ISLEMLERI)
						.put("MKK_IS_TRANSACTION_BOUND", "Y")
						.put("MKK_HC_INV_FIRST_NAME", spInvestor.getAsString("FIRST_NAME"))
						.put("MKK_HC_INV_LAST_NAME", spInvestor.getAsString("LAST_NAME"))
						.put("MKK_HC_INV_TITLE", spInvestor.getAsString("TITLE"))
						.put("MKK_HC_BILDIRIM_TARIHI", inSp.get("MKK_HC_BILDIRIM_TARIHI").toString())
						.put("MKK_HC_DOSYA_NUMARASI", inSp.get("MKK_HC_DOSYA_NUMARASI").toString())
						.put("MKK_HC_ICRA_DAIRESI", inSp.get("MKK_HC_ICRA_DAIRESI").toString())
						.put("MKK_HC_ALACAK_PARA_BIRIMI", inSp.get("MKK_HC_ALACAK_PARA_BIRIMI").toString())
						.put("MKK_HC_ALACAK_MIKTARI", inSp.get("MKK_HC_ALACAK_MIKTARI").toString())
						.put("MKK_HC_KARAR", inSp.get("MKK_HC_KARAR").toString())
						.put("MKK_HC_ACIKLAMA", inSp.getAsString("MKK_HC_ACIKLAMA"))
						.put("IS_AUTO_DIST", "0")
						.put("SOURCE", inSp.existsKey("SOURCE") ? inSp.getAsString("SOURCE") : DistressConstants.SENDER_HC10)
						.put("MKK_HC_INV_REG_NO", inSp.get("MKK_HC_YATIRIMCI_SICIL").toString());

				boolean appSel = false;
				int hcz_table_index = 0;

				for (int i = 0; i < inSp.getSize("MKK_HC_TABLO"); i++) {

					if (inSp.get("MKK_HC_TABLO", i, "MKK_HC_CHECK").toString().equals("1")) {

						if (!(inSp.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET").toString().equals("0")
								|| inSp.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET").toString().equals("0.000"))) {

							appSel = true;
							approveSp.put("ORDER_INDEX", hcz_table_index + 1)
									.put("MKK_HC_DIST_OID", inSp.get("MKK_HC_DIST_INF_OID").toString())
									.put("HCZ_TABLE", hcz_table_index, "MKK_HC_DIST_REF_NO", inSp.get("MKK_HC_DIST_REF_NO").toString())
									.put("HCZ_TABLE", hcz_table_index, "MKK_HC_YATIRIMCI_ALT_HESAP",
											inSp.get("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP").toString())
									.put("HCZ_TABLE", hcz_table_index, "MKK_HC_ARACI_KURUM",
											inSp.get("MKK_HC_TABLO", i, "MKK_HC_ARACI_KURUM").toString())
									.put("HCZ_TABLE", hcz_table_index, "MKK_HC_YATIRIMCI_HESAP",
											inSp.get("MKK_HC_TABLO", i, "MKK_HC_HESAP_NO").toString())
									.put("HCZ_TABLE", hcz_table_index, "MKK_HC_MIC", inSp.get("MKK_HC_TABLO", i, "MKK_HC_MIC").toString())
									.put("HCZ_TABLE", hcz_table_index, "MKK_HC_ISIN", inSp.get("MKK_HC_TABLO", i, "MKK_HC_ISIN").toString())
									.put("HCZ_TABLE", hcz_table_index, "MKK_HC_EK_TANIM", inSp.get("MKK_HC_TABLO", i, "MKK_HC_EK_TANIM").toString())
									.put("HCZ_TABLE", hcz_table_index, "MKK_HC_HACZE_ADET",
											inSp.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET").toString());

							hcz_table_index++;
						}
					}
				} // end of for

				try {
					if (appSel) {
						approveSp.put("IS_AUTOMATIC_APPROVAL", "Y");
						ServiceExecuter.execute(approveSp);
					}
				}
				catch (KSPException e) {
					error = "\n" + error.trim() + "Emir :" + 1 + ","
							+ "Error Reason : " + e.getMessage() + ",";
					outSp.put("ERROR_MESSAGE", error);
					ExceptionHandler.throwException(e);
				}

				if (!appSel) {

					session = HibernateUtil.getSession();
					String refNoOid = inSp.getAsString("MKK_HC_DIST_INF_OID");
					Query<?> query = session.createQuery("select dis from DistressInformation dis where dis.objid=:objid");
					query.setParameter("objid", refNoOid);

					List list = query.list();
					DistressInformation disInf = null;
					if (!list.isEmpty()) {
						disInf = (DistressInformation) list.get(0);

						try {
							session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disInf);
							session.refresh(disInf);
						}
						catch (HibernateException e) {
							throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
						}

						if (!disInf.getOpStat().equals("GR"))
							throw new KSPException(ErrorConstants.TM127_errorCode, "Haciz Referans Numarasının Durum Kodu Giriş Olmalıdır!.");

						disInf.setOpStat("ON");
						session.update(disInf);
						session.flush();
					}
				}
			}
			catch (Exception e) {
				error = "\n" + error.trim() + "Emir :" + 1 + ","
						+ "Error Reason : " + e.getMessage() + ",";
				outSp.put("ERROR_MESSAGE", error);
				ExceptionHandler.throwException(e);
			}
			finally {

			}
		}
		return outSp;
	}

	/**
	 * Otomatik haciz yaratan servis. Genel akışı şu şekildedir : Haciz koyulacak yatırımcının Sicil No(ları) ile DistressUtil deki findAutoSecurity metodu yardımı ile tüm hesapları çekilir. Çekilen
	 * bu hesaplar önceliklere(yatırım fonu , kıymet önceligi vb.) kriterlere göre sıralanıp. Haciz miktarı veya eldeki kıymet bitene kadar haciz işlemi yapılır. Eğer eldeki kıymet haciz miktarını
	 * tutturamadıysa ve elde TL karşılığı sıfır olan kıymetler varsa bu kıymetlere de haciz konur. Daha sonra işlemi yapan üyenin onay yetkisi varsa onay işlemi gerçekleşir ve bakiyeler transaction
	 * tablosuna göre dağılır. SERVİS ADI :MKK_HC_CREATE_AUTO_DISTRESS
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC_CREATE_AUTO_DISTRESS)
	public SP createAutoDistress(SP inSp) throws KSPException {
		SP orderRelParam = new SP();
		SP tempSp = new SP();
		SP outSp = new SP();
		SP notifSp = new SP();
		String error = "";
		outSp.put("ERROR_MESSAGE", error);
		Session session = null;
		boolean approveAccess = false;
		boolean priceNotif = false;

		try {
			session = HibernateUtil.getSession();
			SP regSP = new SP();
			regSP = ServiceExecuter.execute(regSP
					.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO)
					.put("CRI_REG_NO", inSp.getAsString("MKK_HC_YATIRIMCI_SICIL"))
					.put("INV_STAT", "ALL"));
			String invRegNoOid = regSP.getAsString("INV_OID");
			inSp.put("MKK_HC_INV_REG_NO_OID", invRegNoOid);

			if (StringUtils.equals(regSP.getAsString("FOREIGN_FLAG"), KSPConstants.UYRUK_YERLI)
					&& StringUtils.equals(regSP.getAsString("GERCEK_TUZEL"), KSPConstants.KIMLIK_FON)) {
				throw new KSPException(ErrorConstants.HC065_errorCode);
			}
			if (!inSp.existsKey("DIST_TYPE")) {
				if (inSp.getAsString("MKK_HC_KARAR").equals(DistressConstants.HACIZ_KARARI) ||
						inSp.getAsString("MKK_HC_KARAR").equals(DistressConstants.IHTIYATI_HACIZ_KARARI))
					inSp.put("DIST_TYPE", DistressConstants.HACIZ_KARARI_DHA_KOD);
				else if (inSp.getAsString("MKK_HC_KARAR").equals(DistressConstants.KIYMETE_TEDBIR) ||
						inSp.getAsString("MKK_HC_KARAR").equals(DistressConstants.HESABA_TEDBIR))
					inSp.put("DIST_TYPE", DistressConstants.TEDBIR_KARARI_DHA_KOD);
			}

			if (!inSp.existsKey("MKK_HC_EDISTRESS_REQ_OID") && !inSp.existsAndNotBlank("FROM_HC70")) {
				if (!inSp.getAsString("MKK_HC_KARAR").equals(DistressConstants.HESABA_TEDBIR) && !DistressUtil
						.isDistressExistInDıstOnlineConformities(inSp.getAsString("MKK_HC_DOSYA_NUMARASI"), inSp.getAsString("MKK_HC_ICRA_DAIRESI")))
					throw new KSPException(ErrorConstants.HC51_errorCode, "Distress Online Conformities tablosunda ilgili hacize ait kayıt bulunamadı");

				if (!inSp.getAsString("MKK_HC_KARAR").equals(DistressConstants.HESABA_TEDBIR)
						&& !DistressUtil.isDistressExistInDıstOnlineConformities(inSp.getAsString("MKK_HC_DOSYA_NUMARASI"),
								inSp.getAsString("MKK_HC_ICRA_DAIRESI"), inSp.getAsString("MKK_HC_YATIRIMCI_SICIL")))
					throw new KSPException(ErrorConstants.HC012_errorCode, "Distress Online Conformities tablosunda ilgili hacize ait kayıt bulunamadı");
			}

			MkkLogger.log(MkkLevel.INFO, "DistInfo kaydi yaratiliyor: Icra Dairesi : " + inSp.getAsString("MKK_HC_ICRA_DAIRESI")
					+ " Dosya Numarasi : " + inSp.getAsString("MKK_HC_DOSYA_NUMARASI"));

			inSp.putAll(createDistInfoRecord(inSp));

			MkkLogger.log(MkkLevel.INFO, "DistInfo kaydi yaratildi: Oid : " + inSp.getAsString("MKK_HC_DIST_INF_OID"));

			SP invSp = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID)
					.put("OID", inSp.get("MKK_HC_INV_REG_NO_OID").toString())
					.put("INV_STAT", "ALL"));

			orderRelParam.put("MKK_HC_BILDIRIM_TARIHI", inSp.getAsString("MKK_HC_BILDIRIM_TARIHI"))
					.put("MKK_HC_DOSYA_NUMARASI", inSp.getAsString("MKK_HC_DOSYA_NUMARASI"))
					.put("MKK_HC_ICRA_DAIRESI", inSp.getAsString("MKK_HC_ICRA_DAIRESI"))
					.put("MKK_HC_ALACAK_PARA_BIRIMI", inSp.getAsString("MKK_HC_ALACAK_PARA_BIRIMI"))
					.put("MKK_HC_ALACAK_MIKTARI", inSp.getAsString("MKK_HC_ALACAK_MIKTARI"))
					.put("MKK_HC_KARAR", inSp.getAsString("MKK_HC_KARAR"))
					.put("MKK_HC_ACIKLAMA", inSp.getAsString("MKK_HC_ACIKLAMA"))
					.put("MKK_HC_INV_REG_NO", inSp.getAsString("MKK_HC_YATIRIMCI_SICIL"))
					.put("MKK_HC_INV_FIRST_NAME", invSp.getAsString("FIRST_NAME"))
					.put("MKK_HC_INV_LAST_NAME", invSp.getAsString("LAST_NAME"))
					.put("MKK_HC_INV_TITLE", invSp.getAsString("TITLE"))
					.put("SENDER", inSp.getAsString("MKK_HC_SENDER"))
					.put("SENDER_MEMBER", inSp.getAsString("MKK_HC_SENDER_MEMBER"))
					.put("MKK_SENDER_REFERENCE", "")
					.put("MKK_RT_MSG_ID", inSp.getAsString("MKK_RT_MSG_ID"))
					.put("MESSAGE_OID", inSp.getAsString("MKK_HC_MSG_OID"))
					.put("MKK_HC_DIST_INF_OID", inSp.getAsString("MKK_HC_DIST_INF_OID"))
					.put("MKK_HC_INV_REG_NO_OID", inSp.getAsString("MKK_HC_INV_REG_NO_OID"))
					.put("MKK_HC_DIST_REF_NO", inSp.getAsString("MKK_HC_DIST_REF_NO"))
					.put("DIST_TYPE", inSp.getAsString("DIST_TYPE"));

			tempSp.putAll(orderRelParam);

			BigDecimal creditAmount = new BigDecimal(inSp.getAsString("MKK_HC_ALACAK_MIKTARI"));
			BigDecimal autoCredit = new BigDecimal(inSp.getAsString("MKK_HC_ALACAK_MIKTARI"));
			// Tum bakiyeye haciz koyabilmek icin
			if (inSp.existsAndNotBlank("FROM_HC70"))
				creditAmount = new BigDecimal("999999999999");

			SP haczTblSp = new SP();
			SP spAutoDistress = new SP();
			if (inSp.existsAndNotBlank("FROM_HC70"))
				spAutoDistress.put("FROM_HC70", true);

			spAutoDistress.put("MKK_HC_INV_REG_NO", inSp.get("MKK_HC_YATIRIMCI_SICIL").toString());
			spAutoDistress.put("MKK_HC_REPEATED", inSp.get("MKK_HC_REPEATED").toString());
			spAutoDistress.put("MKK_HC_DIST_INF_OID", inSp.get("MKK_HC_DIST_INF_OID").toString());
			spAutoDistress.put("MKK_HC_KARAR", inSp.get("MKK_HC_KARAR").toString());
			spAutoDistress.put("MKK_HC_DOSYA_NUMARASI", inSp.get("MKK_HC_DOSYA_NUMARASI").toString());
			spAutoDistress.put("MKK_HC_ICRA_DAIRESI", inSp.get("MKK_HC_ICRA_DAIRESI").toString());
			spAutoDistress.put("DIST_TYPE", inSp.getAsString("DIST_TYPE"));
			for (int i = 0; i < inSp.getSize("MKK_HC_INV_REG_NO_TABLE"); i++) {
				spAutoDistress.put("MKK_HC_INV_REG_NO_TABLE", i, "REG_NO", inSp.getAsString("MKK_HC_INV_REG_NO_TABLE", i, "REG_NO"));
			}
			if (inSp.existsKey("MKK_HC_EDISTRESS_REQ_OID"))
				spAutoDistress.put("MKK_HC_EDISTRESS_REQ_OID", inSp.getAsString("MKK_HC_EDISTRESS_REQ_OID"));

			spAutoDistress = DistressUtil.findAutoSecurity(spAutoDistress);// SİCİL
																			// BAZINDA
																			// KIYMETLER
																			// ÇEKİLDİ
			AutomaticDistress automDist = null;
			ArrayList arrayList = new ArrayList();

			if (spAutoDistress.getSize("MKK_HC_TABLO") == 0)
				throw new KSPException(ErrorConstants.B001_errorCode, "Haciz Konulacak Kiymet Sistemde Bulunamadi.");

			for (int i = 0; i < spAutoDistress.getSize("MKK_HC_TABLO"); i++) {
				if (spAutoDistress.existsKey("MKK_HC_TABLO", i, "MKK_HC_BAKIYE")) {
					if (spAutoDistress.get("MKK_HC_TABLO", i, "MKK_HC_BAKIYE").toBigDecimal().compareTo(DistressConstants.ZERO) == 1) {
						SP isinSecClassSP = ServiceExecuter.execute(new SP()
								.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS)
								.put("ISIN", spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_ISIN")));
						isinSecClassSP.put("IS_FON",
								isinSecClassSP.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_FON) ? "1" : "0");
						isinSecClassSP.put("IS_OST",
								isinSecClassSP.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) ? "1" : "0");
						isinSecClassSP.put("IS_DIBS",
								isinSecClassSP.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_DIBS) ? "1" : "0");
						isinSecClassSP.put("IS_VR",
								isinSecClassSP.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_VARANT) ? "1" : "0");
						isinSecClassSP.put("IS_VDK",
								isinSecClassSP.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_VDK) ? "1" : "0");
						isinSecClassSP.put("IS_GOLD", DistressUtil.isGoldenSecurities(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_ISIN")));
						isinSecClassSP.put("IS_ELUS",
								isinSecClassSP.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_EUS) ? "1" : "0");
						
						MkkLogger.log(MkkLevel.INFO, "HC10: Siralama Oncesi Bakiye " +
								spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_ARACI_KURUM") + "," +
								spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_HESAP_NO") + "," +
								spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP") + "," +
								spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP_ONCELIK") + "," +
								spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_ISIN") + "," +
								spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_MIC") + "," +
								spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_EK_TANIM") + "," +
								(spAutoDistress.existsKey("MKK_HC_TABLO", i, "MKK_HC_RT_LIST_OID")
										? spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_RT_LIST_OID")
										: "")
								+ "," +
								spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_DET_CLASS_CODE_PRIORITY") + "," +
								spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_TL") + "," +
								spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_PARTNER_PCT") + "," +
								spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_JOINT_ACC") + "," +
								spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_BAKIYE") + "," +
								(spAutoDistress.existsKey("MKK_HC_TABLO", i, "MKK_HC_DIST_LIST_OID")
										? spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_DIST_LIST_OID")
										: "")
								+ "," +
								(spAutoDistress.existsKey("MKK_HC_TABLO", i, "MKK_HC_DIST_INFO_COUNT")
										? spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_DIST_INFO_COUNT")
										: "")
								+ "\r\n");

						automDist = new AutomaticDistress();

						if (DistressUtil.controlIsinCrossList(DistressUtil.getIsinMicOid(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_ISIN"),
								spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_MIC"))))
							automDist.setCrossListed("1");
						else
							automDist.setCrossListed("0");
						automDist.setFon(isinSecClassSP.getAsString("IS_FON"));
						automDist.setOst(isinSecClassSP.getAsString("IS_OST"));
						automDist.setDibs(isinSecClassSP.getAsString("IS_DIBS"));
						automDist.setVr(isinSecClassSP.getAsString("IS_VR"));
						automDist.setVdk(isinSecClassSP.getAsString("IS_VDK"));
						automDist.setGold(isinSecClassSP.get("IS_GOLD").toBoolean());
						automDist.setElus(isinSecClassSP.get("IS_ELUS").toBoolean());
						automDist.setCsdMbrId(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_ARACI_KURUM"));
						automDist.setCsdAccId(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_HESAP_NO"));
						automDist.setCsdSubAcc(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP"));
						automDist.setCsdSubAccPriority(new BigDecimal(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP_ONCELIK")));
						automDist.setIsin(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_ISIN"));
						automDist.setMic(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_MIC"));
						automDist.setAddDefCode(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_EK_TANIM"));
						String[] mfAddDefCodeList = CacheUtil.getGeneralParamValue(KSPConstants.GP_MF_ADD_DEF_CODE_LIST, "A,A1,A2").trim().split(",");

						if (ArrayUtils.contains(mfAddDefCodeList, automDist.getAddDefCode()))
							automDist.setAddDefPriority(new BigDecimal(1));
						else if (automDist.getAddDefCode().equals(DistressConstants.EKTANIM_KH))
							automDist.setAddDefPriority(new BigDecimal(2));
						else if (automDist.getAddDefCode().equals(DistressConstants.EKTANIM_KN))
							automDist.setAddDefPriority(new BigDecimal(3));
						else if (automDist.getAddDefCode().length() > 4 && automDist.getAddDefCode().charAt(3) == 'Y')
							automDist.setAddDefPriority(new BigDecimal(5));
						else
							automDist.setAddDefPriority(new BigDecimal(4));
						automDist.setMicPriority(DistressConstants.ZERO);
						if (spAutoDistress.existsKey("MKK_HC_TABLO", i, "MKK_HC_RT_LIST_OID"))
							automDist.setRtOid(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_RT_LIST_OID"));
						automDist.setSecurityTypePriority(
								new BigDecimal(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_DET_CLASS_CODE_PRIORITY")));
						automDist.setTlValue(new BigDecimal(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_TL")));
						automDist.setPartnerPct(new BigDecimal(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_PARTNER_PCT")));
						automDist.setJointAcc(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_JOINT_ACC"));
						automDist.setBalance((isinSecClassSP.getAsString("IS_FON").equals("1") || isinSecClassSP.getAsString("IS_VR").equals("1")
								|| isinSecClassSP.getAsString("IS_VDK").equals("1") || isinSecClassSP.getAsString("IS_ELUS").equals("1"))
										? new BigDecimal(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_BAKIYE")).setScale(0,
												BigDecimal.ROUND_DOWN)
										: automDist.isCrossListed().equals("1")
												? new BigDecimal(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_BAKIYE")).setScale(0,
														BigDecimal.ROUND_DOWN)
												: (isinSecClassSP.getAsString("IS_OST").equals("1")
														|| isinSecClassSP.getAsString("IS_DIBS").equals("1"))
																? new BigDecimal(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_BAKIYE"))
																		.setScale(0, BigDecimal.ROUND_UP)
																: new BigDecimal(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_BAKIYE")));
						String tempInvRegNoOid = ServiceExecuter.execute(new SP()
								.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO)
								.put("CRI_REG_NO", spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_REG_NO"))
								.put("INV_STAT", "ALL")).getAsString("INV_OID");
						automDist.setInvRegNoOid(tempInvRegNoOid);
						if (spAutoDistress.existsKey("MKK_HC_TABLO", i, "MKK_HC_DIST_LIST_OID"))
							automDist.setHcOid(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_DIST_LIST_OID"));
						if (spAutoDistress.existsKey("MKK_HC_TABLO", i, "MKK_HC_DIST_INFO_COUNT"))
							automDist.setDistInfoCount(Integer.parseInt(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_DIST_INFO_COUNT")));
						automDist.setSecPrice(spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_SEC_PRICE"));
						arrayList.add(automDist);

					}
				}

				notifSp.put("MESSAGE_OID", inSp.getAsString("MKK_HC_MSG_OID"));
				notifSp.put("TYPE", KSPConstants.HACIZ_ISLEMLERI);
				notifSp.put("PURPOSE", DistressConstants.HC10_PRICE_NOTIF);
				notifSp.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
				notifSp.put("MKK_HC_DOSYA_NUMARASI", inSp.get("MKK_HC_DOSYA_NUMARASI").toString());
				notifSp.put("MKK_HC_ICRA_DAIRESI", inSp.get("MKK_HC_ICRA_DAIRESI").toString());
				notifSp.put("MKK_HC_YATIRIMCI_SICIL", inSp.get("MKK_HC_YATIRIMCI_SICIL").toString());

				if (spAutoDistress.existsKey("MKK_HC_TABLO", i, "MKK_HC_SEC_PRICE") && spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_SEC_PRICE").equals("0")) {
					priceNotif = true;
					notifSp.put("HCZ_TABLE", i, "MKK_HC_ISIN", spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_ISIN"));
					notifSp.put("HCZ_TABLE", i, "MKK_HC_MIC", spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_MIC"));
					notifSp.put("HCZ_TABLE", i, "MKK_HC_EK_TANIM", spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_EK_TANIM"));
					notifSp.put("HCZ_TABLE", i, "MKK_HC_SEC_PRICE", spAutoDistress.getAsString("MKK_HC_TABLO", i, "MKK_HC_SEC_PRICE"));
				}
			}

			if (priceNotif)
				DistressUtil.call_NOTIFICATION(notifSp, "1", ErrorConstants._0000_errorCode, "", false);

			if (arrayList.size() < 1)
				throw new KSPException(ErrorConstants.B001_errorCode, "Haciz Konulacak Kiymet Sistemde Bulunamadi.");

			if (arrayList.size() == 0)
				throw new KSPException(ErrorConstants.B001_errorCode, "Haciz Konulacak Kiymet Sistemde Bulunamadi.");

			Collections.sort(arrayList, new AutomaticDistComp());

			int orderIndex = 1;

			for (int i = 0; i < arrayList.size(); i++) {

				automDist = (AutomaticDistress) arrayList.get(i);

				BigDecimal instPrice = automDist.getCsdSubAcc().equals(KSPConstants.HACZ) ? automDist.getTlValue()
						: automDist.getTlValue().multiply(automDist.getPartnerPct()).divide(DistressConstants.HUNDRED, 3, BigDecimal.ROUND_HALF_UP);

				MkkLogger.log(MkkLevel.INFO, "HC10 Siralama Sorasi Bakiye:" + String.valueOf(i + 1) + "--" + automDist.getCsdMbrId() + "--"
						+ automDist.getCsdAccId() + "--" +
						automDist.getCsdSubAcc() + "--" + automDist.getMic() + "--" + automDist.getIsin() + "--" + automDist.getAddDefCode() + "--" +
						automDist.getBalance().toString() + "-" +
						automDist.getTlValue() + "\r\n");

				if (!automDist.getCsdSubAcc().equals(KSPConstants.HACZ) ||
						(automDist.getCsdSubAcc().equals(KSPConstants.HACZ) &&
								DistressUtil.findHcListByOid(new SP().put("MKK_HC_LIST_OID", automDist.getHcOid()))
										.getAsString("MKK_HC_INV_REG_NO_OID").equals(automDist.getInvRegNoOid()))) {
					if (creditAmount.compareTo(DistressConstants.ZERO) == 1) {

						if (creditAmount.compareTo(instPrice) == 1 && instPrice.compareTo(DistressConstants.ZERO) == 1) {
							orderRelParam.clear();
							orderRelParam.putAll(tempSp);
							orderRelParam.setServiceName(MksServiceEnum.MKK_HC10_CREATE_DISTRESS_INFORMATION);
							orderRelParam.put("PURPOSE", DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY);
							orderRelParam.put("SENDER_REFERENCE", "");
							orderRelParam.put("VERSION", KSPConstants.VERSION);
							orderRelParam.put("TYPE", KSPConstants.HACIZ_ISLEMLERI);
							orderRelParam.put("MKK_HC_ARACI_KURUM", automDist.getCsdMbrId());
							orderRelParam.put("MKK_HC_YATIRIMCI_HESAP", automDist.getCsdAccId());
							orderRelParam.put("MKK_HC_YATIRIMCI_ALT_HESAP", automDist.getCsdSubAcc());
							orderRelParam.put("MKK_HC_MIC", automDist.getMic());
							orderRelParam.put("MKK_HC_ISIN", automDist.getIsin());
							orderRelParam.put("MKK_HC_EK_TANIM", automDist.getAddDefCode());

							String distAmount = "0";

							if ((!automDist.getCsdSubAcc().equals(KSPConstants.HACZ))
									&& automDist.getPartnerPct().compareTo(DistressConstants.HUNDRED) != 0 && automDist.getJointAcc().equals("J") &&
									(automDist.isFon().equals("1") || automDist.isCrossListed().equals("1") || automDist.isOst().equals("1")
											|| automDist.isDibs().equals("1")
											|| automDist.isVr().equals("1") || automDist.isVdk().equals("1"))) {
								distAmount = automDist.getBalance().multiply(automDist.getPartnerPct())
										.divide(DistressConstants.HUNDRED, 0, BigDecimal.ROUND_UP).toString();
							}
							else if ((!automDist.getCsdSubAcc().equals(KSPConstants.HACZ))
									&& automDist.getPartnerPct().compareTo(DistressConstants.HUNDRED) != 0 && automDist.getJointAcc().equals("J")) {
								distAmount = automDist.getBalance().multiply(automDist.getPartnerPct())
										.divide(DistressConstants.HUNDRED, 3, BigDecimal.ROUND_HALF_UP).toString();
							}
							else if (automDist.isFon().equals("1") || automDist.isCrossListed().equals("1") || automDist.isOst().equals("1")
									|| automDist.isDibs().equals("1") || automDist.isVr().equals("1") || automDist.isVdk().equals("1")) {
								if (automDist.isFon().equals("1") || automDist.isCrossListed().equals("1") || automDist.isVr().equals("1")
										|| automDist.isVdk().equals("1"))
									distAmount = automDist.getBalance().setScale(0, BigDecimal.ROUND_DOWN).toString();
								else
									distAmount = automDist.getBalance().setScale(0, BigDecimal.ROUND_UP).toString();
							}
							else
								distAmount = automDist.getBalance().toString();

							orderRelParam.put("MKK_HC_HACZE_ADET", distAmount);
							orderRelParam.put("MKK_HC_INV_REG_NO_OID", automDist.getInvRegNoOid());
							orderRelParam.put("DIST_TYPE", inSp.getAsString("DIST_TYPE"));

							haczTblSp.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_ARACI_KURUM", automDist.getCsdMbrId())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_YATIRIMCI_HESAP", automDist.getCsdAccId())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_YATIRIMCI_ALT_HESAP", automDist.getCsdSubAcc())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_MIC", automDist.getMic())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_ISIN", automDist.getIsin())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_EK_TANIM", automDist.getAddDefCode())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_HACZE_ADET", automDist.getBalance().toString())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_DIST_REF_NO", inSp.get("MKK_HC_DIST_REF_NO").toString());

							orderRelParam.put("IS_FON", automDist.isFon());
							orderRelParam.put("IS_OST", automDist.isOst());
							orderRelParam.put("IS_DIBS", automDist.isDibs());
							orderRelParam.put("IS_VR", automDist.isVr());
							orderRelParam.put("IS_VDK", automDist.isVdk());
							orderRelParam.put("IS_GOLD", automDist.isGold());
							orderRelParam.put("IS_ELUS", automDist.isElus());
							orderRelParam.put("ORDER_INDEX", orderIndex);

							if (automDist.getRtOid() != null)
								orderRelParam.put("MKK_HC_RT_LIST_OID", automDist.getRtOid());
							if (automDist.getHcOid() != null) {
								orderRelParam.put("MKK_HC_DIST_LIST_OID", automDist.getHcOid());

								SP dlSp = DistressUtil.findHcListByOid(new SP().put("MKK_HC_LIST_OID", automDist.getHcOid()));
								if (dlSp.getAsString("MKK_HC_REFERENCE_NO").equals("")) {
									SP user = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER)
											.put("USER_CODE", inSp.getAsString("MKK_HC_SENDER")));
									outSp.put("IS_USER_MKK", user.getAsString("USER_TYPE").equals("1") ? "T" : "F");
									outSp.put("NEED_MODIFY", "T");
									outSp.put("DAGITIM_PERMISSION", "F");

									String refNoOid = inSp.get("MKK_HC_DIST_INF_OID").toString();
									Query<?> query = session.createQuery("select dis from DistressInformation dis where dis.objid=:objid");
									query.setParameter("objid", refNoOid);

									List list = query.list();
									DistressInformation disInf = null;
									if (!list.isEmpty()) {
										disInf = (DistressInformation) list.get(0);

										try {
											session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disInf);
											session.refresh(disInf);
										}
										catch (HibernateException e) {
											throw new KSPException(ErrorConstants.M080_errorCode,
													"Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
										}

										disInf.setRecordStatus(KSPConstants.STATUS_DELETED);
										session.update(disInf);
										session.flush();
									}
									query = session.createQuery("select dt from DistressTransactions dt " +
											"where dt.relatedRefOid = :relatedRefOid ");
									query.setParameter("relatedRefOid", refNoOid);
									list = query.list();
									for (int p = 0; p < list.size(); p++) {
										DistressTransactions dt = (DistressTransactions) list.get(p);
										dt.setRecordStatus(KSPConstants.STATUS_DELETED);
										session.update(dt);
									}
									session.flush();
									return outSp;
								}
							}

							try {
								ServiceExecuter.execute(orderRelParam);
								creditAmount = creditAmount.subtract(instPrice);
							}
							catch (KSPException e) {
								error = "\n" + error.trim() + "Emir :" + (orderIndex) + "," + "Error Reason : " + e.getMessage() + ",";
								outSp.put("ERROR_MESSAGE", "Alınan Hatalar: " + "\n" + error + "\n");
								throw e;
							}
							orderIndex++;
						}
						else if (instPrice.compareTo(DistressConstants.ZERO) == 1) {
							BigDecimal secPrice = new BigDecimal(automDist.getSecPrice());

							orderRelParam.clear();
							orderRelParam.putAll(tempSp);
							orderRelParam.setServiceName(MksServiceEnum.MKK_HC10_CREATE_DISTRESS_INFORMATION);
							orderRelParam.put("PURPOSE", DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY);
							orderRelParam.put("SENDER_REFERENCE", "");
							orderRelParam.put("VERSION", KSPConstants.VERSION);
							orderRelParam.put("TYPE", KSPConstants.HACIZ_ISLEMLERI);
							orderRelParam.put("MKK_HC_ARACI_KURUM", automDist.getCsdMbrId());
							orderRelParam.put("MKK_HC_YATIRIMCI_HESAP", automDist.getCsdAccId());
							orderRelParam.put("MKK_HC_YATIRIMCI_ALT_HESAP", automDist.getCsdSubAcc());
							orderRelParam.put("MKK_HC_MIC", automDist.getMic());
							orderRelParam.put("MKK_HC_ISIN", automDist.getIsin());
							orderRelParam.put("MKK_HC_EK_TANIM", automDist.getAddDefCode());

							orderRelParam.put("IS_FON", automDist.isFon());
							orderRelParam.put("IS_OST", automDist.isOst());
							orderRelParam.put("IS_DIBS", automDist.isDibs());
							orderRelParam.put("IS_VR", automDist.isVr());
							orderRelParam.put("IS_VDK", automDist.isVdk());
							orderRelParam.put("IS_GOLD", automDist.isGold());
							orderRelParam.put("IS_ELUS", automDist.isElus());
							orderRelParam.put("ORDER_INDEX", orderIndex);

							orderRelParam.put("MKK_HC_HACZE_ADET", (orderRelParam.getAsString("IS_FON").equals("1")
									|| orderRelParam.getAsString("IS_VR").equals("1") || orderRelParam.getAsString("IS_VDK").equals("1") || orderRelParam.getAsString("IS_ELUS").equals("1")
									|| automDist.isCrossListed().equals("1") || orderRelParam.getAsString("IS_OST").equals("1")
							        || orderRelParam.getAsString("IS_DIBS").equals("1") || orderRelParam.get("IS_GOLD").toBoolean())
											? creditAmount.divide(secPrice, 0, BigDecimal.ROUND_UP).toString()
											: creditAmount.divide(secPrice, 3, BigDecimal.ROUND_UP).toString());

							// ADT ve ADK ise TransactionFactor in katlari set edilir
							if (orderRelParam.get("IS_GOLD").toBoolean()) {
								BigDecimal amount = orderRelParam.get("MKK_HC_HACZE_ADET").toBigDecimal();
								orderRelParam.put("MKK_HC_HACZE_ADET", getDistressAmount(automDist.getIsin(), automDist.getMic(), amount));
							}

							orderRelParam.put("MKK_HC_INV_REG_NO_OID", automDist.getInvRegNoOid());
							orderRelParam.put("DIST_TYPE", inSp.getAsString("DIST_TYPE"));

							haczTblSp.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_ARACI_KURUM", automDist.getCsdMbrId())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_YATIRIMCI_HESAP", automDist.getCsdAccId())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_YATIRIMCI_ALT_HESAP", automDist.getCsdSubAcc())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_MIC", automDist.getMic())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_ISIN", automDist.getIsin())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_EK_TANIM", automDist.getAddDefCode())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_HACZE_ADET", automDist.getBalance().toString())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_DIST_REF_NO", inSp.get("MKK_HC_DIST_REF_NO").toString());

							if (automDist.getRtOid() != null)
								orderRelParam.put("MKK_HC_RT_LIST_OID", automDist.getRtOid());
							if (automDist.getHcOid() != null)
								orderRelParam.put("MKK_HC_DIST_LIST_OID", automDist.getHcOid());

							orderRelParam.put("MESSAGE_OID", inSp.getAsString("MKK_HC_MSG_OID"));

							if (automDist.getHcOid() != null) {
								SP dlSp = DistressUtil.findHcListByOid(new SP().put("MKK_HC_LIST_OID", automDist.getHcOid()));
								if (dlSp.getAsString("MKK_HC_REFERENCE_NO").equals("")) {
									SP user = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER)
											.put("USER_CODE", inSp.getAsString("MKK_HC_SENDER")));
									outSp.put("IS_USER_MKK", user.getAsString("USER_TYPE").equals("1") ? "T" : "F");
									outSp.put("NEED_MODIFY", "T");
									outSp.put("DAGITIM_PERMISSION", "F");

									String refNoOid = inSp.get("MKK_HC_DIST_INF_OID").toString();
									Query<?> query = session.createQuery("select dis from DistressInformation dis where dis.objid=:objid");
									query.setParameter("objid", refNoOid);

									List list = query.list();
									DistressInformation disInf = null;
									if (!list.isEmpty()) {
										disInf = (DistressInformation) list.get(0);

										try {
											session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disInf);
											session.refresh(disInf);
										}
										catch (HibernateException e) {
											throw new KSPException(ErrorConstants.M080_errorCode,
													"Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
										}

										disInf.setRecordStatus(KSPConstants.STATUS_DELETED);
										session.update(disInf);
										session.flush();
									}
									query = session.createQuery("select dt from DistressTransactions dt " +
											"where dt.relatedRefOid = :relatedRefOid ");
									query.setParameter("relatedRefOid", refNoOid);
									list = query.list();
									for (int p = 0; p < list.size(); p++) {
										DistressTransactions dt = (DistressTransactions) list.get(p);
										dt.setRecordStatus(KSPConstants.STATUS_DELETED);
										session.update(dt);
									}
									session.flush();
									return outSp;
								}
							}

							try {
								ServiceExecuter.execute(orderRelParam);
								creditAmount = DistressConstants.ZERO;
							}
							catch (KSPException e) {
								error = "\n" + error.trim() + "Emir :" + (orderIndex) + "," + "Error Reason : " + e.getMessage() + ",";
								outSp.put("ERROR_MESSAGE", "Alınan Hatalar: " + "\n" + error + "\n");
								throw e;
							}
							orderIndex++;
						}
					}
				}
			}

			if (creditAmount.compareTo(DistressConstants.ZERO) == 1) {

				for (int i = 0; i < arrayList.size(); i++) {
					automDist = (AutomaticDistress) arrayList.get(i);

					if (automDist.getTlValue().compareTo(DistressConstants.ZERO) == 0) {
						if (!automDist.getCsdSubAcc().equals(KSPConstants.HACZ) ||
								(automDist.getCsdSubAcc().equals(KSPConstants.HACZ) &&
										DistressUtil.findHcListByOid(new SP().put("MKK_HC_LIST_OID", automDist.getHcOid()))
												.getAsString("MKK_HC_INV_REG_NO_OID").equals(automDist.getInvRegNoOid()))) {
							orderRelParam.clear();
							orderRelParam.putAll(tempSp);
							orderRelParam.setServiceName(MksServiceEnum.MKK_HC10_CREATE_DISTRESS_INFORMATION);
							orderRelParam.put("PURPOSE", DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY);
							orderRelParam.put("SENDER_REFERENCE", "");
							orderRelParam.put("VERSION", KSPConstants.VERSION);
							orderRelParam.put("TYPE", KSPConstants.HACIZ_ISLEMLERI);
							orderRelParam.put("MKK_HC_ARACI_KURUM", automDist.getCsdMbrId());
							orderRelParam.put("MKK_HC_YATIRIMCI_HESAP", automDist.getCsdAccId());
							orderRelParam.put("MKK_HC_YATIRIMCI_ALT_HESAP", automDist.getCsdSubAcc());
							orderRelParam.put("MKK_HC_MIC", automDist.getMic());
							orderRelParam.put("MKK_HC_ISIN", automDist.getIsin());
							orderRelParam.put("MKK_HC_EK_TANIM", automDist.getAddDefCode());

							orderRelParam.put("IS_FON", automDist.isFon());
							orderRelParam.put("IS_OST", automDist.isOst());
							orderRelParam.put("IS_DIBS", automDist.isDibs());
							orderRelParam.put("IS_VR", automDist.isVr());
							orderRelParam.put("IS_VDK", automDist.isVdk());
							orderRelParam.put("IS_ELUS", automDist.isElus());
							orderRelParam.put("ORDER_INDEX", orderIndex);
							String distAmount = "0";

							if ((!automDist.getCsdSubAcc().equals(KSPConstants.HACZ))
									&& automDist.getPartnerPct().compareTo(DistressConstants.HUNDRED) != 0 && automDist.getJointAcc().equals("J")
									&& (automDist.isFon().equals("1") || automDist.isCrossListed().equals("1") || automDist.isOst().equals("1")
											|| automDist.isDibs().equals("1") || automDist.isVr().equals("1") || automDist.isVdk().equals("1"))) {
								distAmount = automDist.getBalance().multiply(automDist.getPartnerPct())
										.divide(DistressConstants.HUNDRED, 0, BigDecimal.ROUND_UP).toString();
							}
							else if ((!automDist.getCsdSubAcc().equals(KSPConstants.HACZ))
									&& automDist.getPartnerPct().compareTo(DistressConstants.HUNDRED) != 0 && automDist.getJointAcc().equals("J")) {
								distAmount = automDist.getBalance().multiply(automDist.getPartnerPct())
										.divide(DistressConstants.HUNDRED, 3, BigDecimal.ROUND_HALF_UP).toString();
							}
							else if (automDist.isFon().equals("1") || automDist.isCrossListed().equals("1") || automDist.isOst().equals("1")
									|| automDist.isDibs().equals("1") || automDist.isVr().equals("1") || automDist.isVdk().equals("1")) {
								if (automDist.isFon().equals("1") || automDist.isCrossListed().equals("1")
										|| automDist.isVr().equals("1") || automDist.isVdk().equals("1"))
									distAmount = automDist.getBalance().setScale(0, BigDecimal.ROUND_DOWN).toString();
								else
									distAmount = automDist.getBalance().setScale(0, BigDecimal.ROUND_UP).toString();
							}
							else
								distAmount = automDist.getBalance().toString();

							orderRelParam.put("MKK_HC_HACZE_ADET", distAmount);
							orderRelParam.put("MKK_HC_INV_REG_NO_OID", automDist.getInvRegNoOid());
							orderRelParam.put("DIST_TYPE", inSp.getAsString("DIST_TYPE"));
							haczTblSp.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_ARACI_KURUM", automDist.getCsdMbrId())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_YATIRIMCI_HESAP", automDist.getCsdAccId())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_YATIRIMCI_ALT_HESAP", automDist.getCsdSubAcc())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_MIC", automDist.getMic())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_ISIN", automDist.getIsin())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_EK_TANIM", automDist.getAddDefCode())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_HACZE_ADET", automDist.getBalance().toString())
									.put("HCZ_TABLE", orderIndex - 1, "MKK_HC_DIST_REF_NO", inSp.get("MKK_HC_DIST_REF_NO").toString());

							if (automDist.getRtOid() != null)
								orderRelParam.put("MKK_HC_RT_LIST_OID", automDist.getRtOid());
							if (automDist.getHcOid() != null) {
								orderRelParam.put("MKK_HC_DIST_LIST_OID", automDist.getHcOid());

								SP dlSp = DistressUtil.findHcListByOid(new SP().put("MKK_HC_LIST_OID", automDist.getHcOid()));
								if (dlSp.getAsString("MKK_HC_REFERENCE_NO").equals("")) {
									SP user = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER)
											.put("USER_CODE", inSp.getAsString("MKK_HC_SENDER")));
									outSp.put("IS_USER_MKK", user.getAsString("USER_TYPE").equals("1") ? "T" : "F");
									outSp.put("NEED_MODIFY", "T");
									outSp.put("DAGITIM_PERMISSION", "F");

									String refNoOid = inSp.get("MKK_HC_DIST_INF_OID").toString();
									Query<?> query = session.createQuery("select dis from DistressInformation dis where dis.objid=:objid");
									query.setParameter("objid", refNoOid);

									List list = query.list();
									DistressInformation disInf = null;
									if (!list.isEmpty()) {
										disInf = (DistressInformation) list.get(0);

										try {
											session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disInf);
											session.refresh(disInf);
										}
										catch (HibernateException e) {
											throw new KSPException(ErrorConstants.M080_errorCode,
													"Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
										}

										disInf.setRecordStatus(KSPConstants.STATUS_DELETED);
										session.update(disInf);
										session.flush();
									}
									query = session.createQuery("select dt from DistressTransactions dt " +
											"where dt.relatedRefOid = :relatedRefOid ");
									query.setParameter("relatedRefOid", refNoOid);
									list = query.list();
									for (int p = 0; p < list.size(); p++) {
										DistressTransactions dt = (DistressTransactions) list.get(p);
										dt.setRecordStatus(KSPConstants.STATUS_DELETED);
										session.update(dt);
									}
									session.flush();
									return outSp;
								}
							}

							try {
								ServiceExecuter.execute(orderRelParam);
							}
							catch (KSPException e) {
								error = "\n" + error.trim() + "Emir :" + (orderIndex) + "," + "Error Reason : " + e.getMessage() + ",";
								outSp.put("ERROR_MESSAGE", "Alınan Hatalar: " + "\n" + error + "\n");
								throw e;
							}
							orderIndex++;
						}
					}
				}
			}
			try {
				DistressUtil.checkPrivilege(DistressConstants.HC10_PURPOSE_APPROVE, inSp.getAsString("MKK_HC_SENDER"),
						inSp.getAsString("MKK_HC_SENDER_MEMBER"));
				approveAccess = true;
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.WARN, e);
			}

			if (approveAccess) {
				SP spInvestor = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID)
						.put("OID", inSp.get("MKK_HC_INV_REG_NO_OID").toString())
						.put("INV_STAT", "ALL"));

				SP approveSp = new SP()
						.setServiceName(MksServiceEnum.MKK_HC10_APPROVE)
						.put("MKK_HC_SENDER", inSp.getAsString("MKK_HC_SENDER"))
						.put("MKK_HC_SENDER_MEMBER", inSp.getAsString("MKK_HC_SENDER_MEMBER"))
						.put("MKK_SENDER_REFERENCE", "")
						.put("MESSAGE_OID", inSp.getAsString("MKK_HC_MSG_OID"))
						.put("MKK_HC_MSG_ID", inSp.get("MKK_RT_MSG_ID").toString())
						.put("SENDER_REFERENCE", "")
						.put("SENDER_MEMBER", inSp.getAsString("MKK_HC_SENDER_MEMBER"))
						.put("PURPOSE", DistressConstants.HC10_PURPOSE_APPROVE)
						.put("VERSION", KSPConstants.VERSION)
						.put("TYPE", KSPConstants.HACIZ_ISLEMLERI)
						.put("MKK_IS_TRANSACTION_BOUND", "Y")
						.put("MKK_HC_INV_FIRST_NAME", spInvestor.getAsString("FIRST_NAME"))
						.put("MKK_HC_INV_LAST_NAME", spInvestor.getAsString("LAST_NAME"))
						.put("MKK_HC_INV_TITLE", spInvestor.getAsString("TITLE"))
						.put("MKK_HC_BILDIRIM_TARIHI", inSp.get("MKK_HC_BILDIRIM_TARIHI").toString())
						.put("MKK_HC_DOSYA_NUMARASI", inSp.get("MKK_HC_DOSYA_NUMARASI").toString())
						.put("MKK_HC_ICRA_DAIRESI", inSp.get("MKK_HC_ICRA_DAIRESI").toString())
						.put("MKK_HC_ALACAK_PARA_BIRIMI", inSp.get("MKK_HC_ALACAK_PARA_BIRIMI").toString())
						.put("MKK_HC_ALACAK_MIKTARI", autoCredit)
						.put("MKK_HC_KARAR", inSp.get("MKK_HC_KARAR").toString())
						.put("MKK_HC_ACIKLAMA", inSp.get("MKK_HC_ACIKLAMA").toString())
						.put("MKK_HC_INV_REG_NO", inSp.get("MKK_HC_YATIRIMCI_SICIL").toString())
						.put("MKK_HC_DIST_OID", inSp.get("MKK_HC_DIST_INF_OID").toString())
						.put("ORDER_INDEX", "1")
						.put("IS_AUTO_DIST", "1")
						.put("SOURCE", inSp.existsKey("SOURCE") ? inSp.getAsString("SOURCE") : DistressConstants.SENDER_HC10)
						.put("DIST_TYPE", inSp.getAsString("DIST_TYPE"));
				if (inSp.existsKey("MKK_HC_EDISTRESS_REQ_OID"))
					approveSp.put("MKK_HC_EDISTRESS_REQ_OID", inSp.getAsString("MKK_HC_EDISTRESS_REQ_OID"));
				approveSp.putAll(haczTblSp);
				for (int i = 0; i < inSp.getSize("MKK_HC_INV_REG_NO_TABLE"); i++) {
					String tempRegNoOid = ServiceExecuter.execute(new SP()
							.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO)
							.put("CRI_REG_NO", inSp.getAsString("MKK_HC_INV_REG_NO_TABLE", i, "REG_NO"))
							.put("INV_STAT", "ALL")).getAsString("INV_OID");
					approveSp.put("MKK_HC_INV_REG_NO_OID_TABLE", i, "REG_NO_OID", tempRegNoOid);
				}

				try {
					if (haczTblSp.getSize("HCZ_TABLE") > 0) {
						approveSp.put("IS_AUTOMATIC_APPROVAL", "Y");
						ServiceExecuter.execute(approveSp);
					}
				}
				catch (KSPException e) {
					error = "\n" + error.trim() + "Emir :" + 1 + "," + "Error Reason : " + e.getMessage() + ",";
					outSp.put("ERROR_MESSAGE", "Alınan Hatalar: " + "\n" + error + "\n");
					throw e;
				}

				if (haczTblSp.getSize("HCZ_TABLE") == 0) {
					MkkLogger.log(MkkLevel.INFO, "Dist_info_oid :" + inSp.get("MKK_HC_DIST_INF_OID") + " haciz bakiyesi bulunamadi!");
					throw new KSPException(ErrorConstants.B001_errorCode, "Haciz Konulacak Kiymet Sistemde Bulunamadi.");
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		if (approveAccess)
			outSp.put("APPROVE", approveAccess);
		return outSp;
	}

	/**
	 * Müsterinin HACZ alt hesabi disinda haczedilebilecek kiymeti varken bakiyesiz haciz girisi yapilamaz. Boyle bir durumda 
	 * "B071: Müsterinin HACZ alt hesabi disinda haczedilebilecek kiymeti varken
	 * bakiyesiz haciz girisi yapilamaz. Lütfen haczedebileceginiz kiymeti seçiniz." seklinde hata donulur.
	 * 
	 * @param investorRegNo
	 * @param isMKK
	 * @param connectedMemberId
	 * @throws KSPException
	 */
	public static void checkOutOfDistressBalance(String investorRegNo, String isMKK, String connectedMemberId) throws KSPException {
		if (ServiceExecuter.execute(new SP()
				.setServiceName(MksServiceEnum.INSTRUCTION_CHECK_DISTRESS_BALANCE)
				.put("REGISTRY_NO", investorRegNo)
				.put("IS_MKK", isMKK)
				.put("OUT_OF_DISTRESS", "")
				.put("MBR_ID", connectedMemberId))
				.getAsString("HAS_DISTRESS_BALANCE").equals("1")) {
			throw new KSPException(ErrorConstants.B071_errorCode,
					"Müsterinin HACZ alt hesabi disinda haczedilebilecek kiymeti varken bakiyesiz haciz girisi yapilamaz. Lütfen haczedebileceginiz kiymeti seçiniz..");
		}
	}

	public static void checkDistressBalance(String investorRegNo, String isMKK, String connectedMemberId) throws KSPException {
		if (ServiceExecuter.execute(new SP()
				.setServiceName(MksServiceEnum.INSTRUCTION_CHECK_DISTRESS_BALANCE)
				.put("REGISTRY_NO", investorRegNo)
				.put("IS_MKK", isMKK)
				.put("MBR_ID", connectedMemberId))
				.getAsString("HAS_DISTRESS_BALANCE").equals("1")) {
			throw new KSPException(ErrorConstants.B076_errorCode, "İştirak haczi koyabilmek için müsterinin HACZ alt hesabinda bakiye bulunmalıdır.");
		}
	}

	/**
	 * MKK_HC10_CREATE_DISTRESS_INFORMATION
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC10_CREATE_DISTRESS_INFORMATION)
	public SP processOrder_CREATE_NEW_ENTRY(SP inSp) throws KSPException {
		SP outSp = new SP();
		Session session = null;
		SP tempSp = new SP();

		try {
			session = HibernateUtil.getSession();

			String intInstCode = inSp.getAsString("MKK_HC_ARACI_KURUM");
			String mic = inSp.getAsString("MKK_HC_MIC");
			String isin = inSp.getAsString("MKK_HC_ISIN");
			String addDefCode = inSp.getAsString("MKK_HC_EK_TANIM");
			String invAccNo = inSp.getAsString("MKK_HC_YATIRIMCI_HESAP");
			String invSubAcc = inSp.getAsString("MKK_HC_YATIRIMCI_ALT_HESAP");
			String senderMember = inSp.getAsString("SENDER_MEMBER");
			String sender = inSp.getAsString("SENDER");
			String disInfOid = inSp.getAsString("MKK_HC_DIST_INF_OID");
			String amount = inSp.getAsString("MKK_HC_HACZE_ADET");
			String invRegNoOid = inSp.getAsString("MKK_HC_INV_REG_NO_OID");
			String plListOid = null;
			String distListOid = null;

			if (inSp.existsKey("MKK_HC_RT_LIST_OID"))
				plListOid = inSp.getAsString("MKK_HC_RT_LIST_OID");
			if (inSp.existsKey("MKK_HC_DIST_LIST_OID"))
				distListOid = inSp.getAsString("MKK_HC_DIST_LIST_OID");

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
			tempSp.put("MSG_PURPOSE", DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(ErrorConstants.MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");

			if (plListOid != null) {
				String plSdrMbr = "", plSdrAcc = "", plSdrSubAcc = "", plRcvMbr = "",
						plRcvAcc = "", plRcvSubAcc = "", plContractNo = "", plReason = "";

				SP plSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID)
						.put("PL_LIST_OID", plListOid));
				String sdrMbrOid = plSp.getAsString("SENDER_MEMBER");
				String sdrAccOid = plSp.getAsString("SENDER_ACCOUNT");
				String sdrSubAccOid = plSp.getAsString("SENDER_SUBACCOUNT");
				String rcvMbrOid = plSp.getAsString("RCV_MEMBER");
				String rcvAccOid = plSp.getAsString("RCV_ACCOUNT");
				String rcvSubAccOid = plSp.getAsString("RCV_SUBACCOUNT");

				SP mbrSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
						.put("OID", sdrMbrOid));
				plSdrMbr = mbrSp.getAsString("MBR_ID");

				SP accSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
						.put("OID", sdrAccOid));
				plSdrAcc = accSp.getAsString("ACC_NO");

				SP subAccSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
						.put("subAccOid", sdrSubAccOid));
				plSdrSubAcc = subAccSp.getAsString("subAccCode");

				SP rcvMbrSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
						.put("OID", rcvMbrOid));
				plRcvMbr = rcvMbrSp.getAsString("MBR_ID");

				SP rcvAccSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
						.put("OID", rcvAccOid));
				plRcvAcc = rcvAccSp.getAsString("ACC_NO");

				SP rcvSubAccSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
						.put("subAccOid", rcvSubAccOid));
				plRcvSubAcc = rcvSubAccSp.getAsString("subAccCode");

				plContractNo = plSp.getAsString("CONTRACT_NO");
				plReason = plSp.getAsString("REASON");

				inSp.put("PL_SENDER_MEMBER", plSdrMbr);
				inSp.put("PL_SENDER_ACCOUNT", plSdrAcc);
				inSp.put("PL_SENDER_SUBACCOUNT", plSdrSubAcc);
				inSp.put("PL_RECEIVER_MEMBER", plRcvMbr);
				inSp.put("PL_RECEIVER_ACCOUNT", plRcvAcc);
				inSp.put("PL_RECEIVER_SUBACCOUNT", plRcvSubAcc);
				inSp.put("PL_CONTRACT_NO", plContractNo);
				inSp.put("PL_REASON", plReason);
			}
			else {
				inSp.put("PL_SENDER_MEMBER", intInstCode);
			}

			String isinMicOid = null, addDefCodeOid = null, invAccNoOid = null,
					invSubAccOid = null, mbrOid = null;

			if (!senderMember.equals(KSPConstants.MKK_CODE)) {
				if (!senderMember.equals(intInstCode))
					throw new KSPException(ErrorConstants.TM166_errorCode, "Saklamacı Kurum ile Bildirim Yapan Kurum Aynı Olmalıdır.");
			}

			// Üye Bul
			tempSp = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
					.put("MEMBER_ID", intInstCode));
			if (!tempSp.isEmpty())
				mbrOid = tempSp.getAsString("MBR_OID");
			else
				throw new KSPException(ErrorConstants.U001_errorCode, "Sistem Hatası. Üye Bulunamadı!.");

			// Kıymet Kontrolü
			tempSp.put("ISIN", isin);
			tempSp.put("MIC", mic);
			if (senderMember.equals(KSPConstants.MKK_CODE))
				tempSp.put("USER_TYPE", KSPConstants.MKK_KULLANICISI);
			else
				tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			tempSp.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
			tempSp.put("MSG_FUNCTION", DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY);
			tempSp = DistressUtil.validateIsinMic(tempSp);
			if (!tempSp.isEmpty())
				isinMicOid = tempSp.getAsString("ISIN_MIC_OID");
			else
				throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { mic, isin });

			// Ek Tanım Kontrolü
			tempSp.clear();
			tempSp.put("ADD_DEF_CODE", addDefCode);
			if (senderMember.equals(KSPConstants.MKK_CODE))
				tempSp.put("USER_TYPE", KSPConstants.MKK_KULLANICISI);
			else
				tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			tempSp.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
			tempSp.put("MSG_FUNCTION", DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY);
			tempSp.put("SENDER_RECEIVER", KSPConstants.SENDER);
			tempSp.put("MBR_ID", intInstCode);
			tempSp = DistressUtil.validateAddDefCode(tempSp);
			if (!tempSp.isEmpty())
				addDefCodeOid = tempSp.get("ADD_DEF_CODE_OID").toString();
			else
				throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { addDefCode });

			// Hesap İflas Kontrolü
			tempSp.clear();
			tempSp.put("ACC_NO", invAccNo);
			tempSp.put("MEMBER_ID", intInstCode);
			tempSp = DistressUtil.getAccount(tempSp);
			if (!tempSp.isEmpty()) {
				invAccNoOid = tempSp.getAsString("ACC_OID");
				if (tempSp.get("ACC_BANN_STAT").toString().equals(KSPConstants.IFLAS))
					throw new KSPException(ErrorConstants.Y152_errorCode, "Hesap Yasaklılık Durumu İflas Olmamalıdır!.");
			}
			else
				throw new KSPException(ErrorConstants.Y208_errorCode, "Sistem Hatası. Hesap Bulunamadı!.");

			// Alt Hesap Bul
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", invSubAcc);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				invSubAccOid = tempSp.getAsString("subAccOid");
				if (tempSp.get("subAccCode").toString().equals(KSPConstants.TICARET_BORSASI_BLOKAJ))
					throw new KSPException(ErrorConstants.Y320_errorCode, "Alt Hesap Kodu TBBL olmamalıdır!.");
			}
			else
				throw new KSPException(ErrorConstants.Y007_errorCode, "Sistem Hatası. Alt Hesap Bulunamadı!.", new String[] { invSubAcc });

			String hcListOid = null;
			BigDecimal referenceNo = new BigDecimal(DistressUtil.getRefNo("SEQ_DIST_INFO_RELS"));
			BigDecimal relatedRefNo = null;
			int refCount = 0;
			if (StringUtils.isNotEmpty(distListOid)) {
				relatedRefNo = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.MKK_HC_FIND_HC_LIST_BY_OID)
						.put("MKK_HC_LIST_OID", distListOid)).get("MKK_HC_REFERENCE_NO").toBigDecimal();
				List infoRelList = DistressUtil.findRefRelatedDistInfoObjids(relatedRefNo);
				infoRelList.add(disInfOid);

				relatedRefNo = DistressUtil.findRelatedRefNoByDistInfoObjidList(infoRelList);

				DistressList distList = new DistressList();
				distList.setFromCsdAccIdOid(invAccNoOid);
				distList.setFromMbrIdOid(mbrOid);
				distList.setFromSubAccIdOid(invSubAccOid);
				if (StringUtils.isNotEmpty(plListOid))
					distList.setPlListOid(plListOid);
				distList.setInvRegNoOid(invRegNoOid);
				distList.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				distList.setUserCreated(sender);
				distList.setReferenceNo(relatedRefNo == null ? referenceNo : relatedRefNo);
				if (StringUtils.isNotEmpty(distListOid))
					distList.setRelatedDlOid(distListOid);

				if (relatedRefNo == null) {
					refCount = infoRelList.size();
					for (int m = 0; m < infoRelList.size(); m++) {
						DistressInfoRelation dir = new DistressInfoRelation();
						dir.setDistInfo(DistressUtil.getDistInfoByOid(infoRelList.get(m).toString()));
						dir.setRelatedRefNo(new BigDecimal(refCount));
						dir.setReferenceNo(referenceNo);
						dir.setBalanceStat("A");
						dir.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						session.save(dir);
					}

					session.save(distList);
					session.flush();

					hcListOid = distList.getObjid();
				}
				else {
					DistressList distressList = DistressUtil.findRelatedDistList(relatedRefNo, distList);
					if (distressList != null) {
						hcListOid = distressList.getObjid();
					}
					else {
						session.save(distList);
						session.flush();
						hcListOid = distList.getObjid();
					}
				}
			}
			else {
				List infoList = new ArrayList();
				infoList.add(disInfOid);
				relatedRefNo = DistressUtil.findRelatedRefNoByDistInfoObjidList(infoList);

				DistressList distList = new DistressList();
				distList.setFromCsdAccIdOid(invAccNoOid);
				distList.setFromMbrIdOid(mbrOid);
				distList.setFromSubAccIdOid(invSubAccOid);
				if (StringUtils.isNotEmpty(plListOid))
					distList.setPlListOid(plListOid);
				distList.setInvRegNoOid(invRegNoOid);
				distList.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				distList.setUserCreated(sender);
				distList.setReferenceNo(relatedRefNo == null ? referenceNo : relatedRefNo);
				if (StringUtils.isNotEmpty(distListOid))
					distList.setRelatedDlOid(distListOid);

				if (relatedRefNo == null) {
					DistressInfoRelation dir = new DistressInfoRelation();
					dir.setDistInfo(DistressUtil.getDistInfoByOid(disInfOid));
					dir.setReferenceNo(referenceNo);
					dir.setRelatedRefNo(new BigDecimal(1));
					dir.setBalanceStat("A");
					dir.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.save(dir);

					session.save(distList);
					session.flush();
					hcListOid = distList.getObjid();
				}
				else {
					DistressList distressList = DistressUtil.findRelatedDistList(relatedRefNo, distList);
					if (distressList != null) {
						hcListOid = distressList.getObjid();
					}
					else {
						session.save(distList);
						session.flush();
						hcListOid = distList.getObjid();
					}
				}
			}

			tempSp = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.SECURITIES_GET_SECURITY_DISTRESS_PRICE)
					.put("ISIN_MIC_OID", isinMicOid));
			BigDecimal secPrice = BigDecimal.valueOf(0);
			String secPriceDate = null;
			BigDecimal trlAmount = BigDecimal.valueOf(0);

			if (tempSp.existsKey("SECURITY_PRICE"))
				secPrice = tempSp.get("SECURITY_PRICE").toBigDecimal();
			if (tempSp.existsKey("SECPRICE_ORIGINAL_DATE")) {
				secPriceDate = tempSp.get("SECPRICE_ORIGINAL_DATE").toString();
				trlAmount = secPrice.multiply(new BigDecimal(amount));
			}

			DistressTransactions distressTransactions = new DistressTransactions();
			distressTransactions.setOpType("G");
			distressTransactions.setIsinMicOid(isinMicOid);
			distressTransactions.setSecAddDefOid(addDefCodeOid);
			distressTransactions.setOpStat("GR");
			distressTransactions.setAmount(new BigDecimal(amount));
			distressTransactions.setExecAmount(DistressConstants.ZERO);
			distressTransactions.setTrlAmount(trlAmount);
			if (secPriceDate != null)
				distressTransactions.setExchPriceDate(secPriceDate);
			distressTransactions.setRelatedRefOid(disInfOid);
			distressTransactions.setDistListOid(hcListOid);
			distressTransactions.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(distressTransactions);
			session.flush();

			DistressUtil.call_NOTIFICATION(inSp, inSp.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode,
					KSPConstants.NOTIFY_SUCCESS_MESSAGE, false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}// end of method

	/**
	 * MKK_HC10_APPROVE
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC10_APPROVE)
	public SP processOrder_DISTRESS_ENTRY_APPROVE(SP inSp) throws KSPException {
		SP outSp = new SP();
		SP tempSp = new SP();
		SP notifSp = new SP();
		Session session = null;
		BigDecimal execAmount = null; // Islenen bakiyeyi tutuyor

		String transactionBound = inSp.get("MKK_IS_TRANSACTION_BOUND").toString();
		String totalNotifFlag = CacheUtil.getGeneralParamByKeyCode("HC10_APPROVE_TOTAL_NOTIF_FLAG", "F").getKeyValue();

		try {
			session = HibernateUtil.getSession();

			Query<?> query = null;
			String refNoOid = inSp.get("MKK_HC_DIST_OID").toString();
			String msgIdOid = inSp.get("MESSAGE_OID").toString();
			String msgSeq = inSp.get("ORDER_INDEX").toString();
			String sender = inSp.get("MKK_HC_SENDER").toString();
			String senderMember = inSp.get("MKK_HC_SENDER_MEMBER").toString();
			String instCodeOid = null;

			// For Total Notif
			SP totalNotifSP = new SP();
			totalNotifSP.put("HC_DIST_OID", refNoOid);
			totalNotifSP.putAll(inSp, new String[] {
			        KSPConstants.MESSAGE_PARAM_MESSAGE_ID,
			        KSPConstants.MESSAGE_PARAM_MESSAGE_OID,
			        KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE,
			        KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE });

			SP memberSP = new SP();
			SP memberSPout;
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memberSP.put("MEMBER_ID", senderMember);
			if (senderMember.equals(KSPConstants.MKK_CODE))
				memberSP.put("USER_TYPE", KSPConstants.MKK_KULLANICISI);
			else
				memberSP.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			memberSP.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
			memberSP.put("MSG_FUNCTION", DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY);
			memberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			memberSP.put("MIC_CODE", "");

			memberSPout = ServiceExecuter.execute(memberSP);
			memberSP.putAll(memberSPout);

			if (!senderMember.equals(KSPConstants.MKK_CODE)) {
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
				tempSp.put("USER_CODE", sender);
				tempSp.put("MBR_ID", senderMember);
				tempSp.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
				tempSp.put("MSG_PURPOSE", DistressConstants.HC10_PURPOSE_APPROVE);
				tempSp = ServiceExecuter.execute(tempSp);
				if (tempSp.isEmpty())
					throw new KSPException(ErrorConstants.MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");
			}

			// Talimat Numarası
			String instId = DistressUtil.getRefNo("SEQ_INSTRUCTION_ID");

			tempSp.clear();
			tempSp = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE)
					.put("MKK_INST_CODE", "HCZKO"));
			if (!tempSp.isEmpty())
				instCodeOid = tempSp.getAsString("MKK_INST_CODE_OID");

			String toSubOid = null;
			tempSp.clear();
			tempSp = DistressUtil.getSubAccount(new SP().put("subAccCode", KSPConstants.HACZ));
			if (!tempSp.isEmpty())
				toSubOid = tempSp.getAsString("subAccOid");
			else
				throw new KSPException(ErrorConstants.Y007_errorCode, "Sistem Hatası.Alt Hesap Sistemde Bulunamadı!.", new String[] { KSPConstants.HACZ });

			query = session.createQuery("select dis from DistressInformation dis where dis.objid=:objid");
			query.setParameter("objid", refNoOid);

			List list = query.list();
			DistressInformation disInf = null;
			if (!list.isEmpty()) {
				disInf = (DistressInformation) list.get(0);

				// Update edilecek kayıt, birbirini ezme durumunu engellemek
				// için kilitlenir.
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disInf);
					session.refresh(disInf);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				if (!disInf.getOpStat().equals("GR"))
					throw new KSPException(ErrorConstants.TM127_errorCode, "Haciz Referans Numarasının Durum Kodu Giriş Olmalıdır!.");

				disInf.setOpStat("ON");
				disInf.setMsgIdOid(msgIdOid);
				session.update(disInf);
				session.flush();

				// Investor Info For Total Notif
				totalNotifSP.putAll(DistressUtil.getInvestorByOid(disInf.getDistressInvOid(), "ALL"));
				totalNotifSP.put("FILE_NO", disInf.getFileNo());
				totalNotifSP.put("EXECUTIVE_OFFICE", disInf.getExecutiveOffice());

				query = session.createQuery("select disTrans from DistressTransactions disTrans " +
						"where disTrans.relatedRefOid = :relatedRefOid " +
						"and disTrans.opStat = :opStat " +
						"and disTrans.opType = :opType ");

				query.setParameter("relatedRefOid", refNoOid);
				query.setParameter("opStat", "GR");
				query.setParameter("opType", "G");

				list = query.list();
				DistressTransactions disTrans = null;
				if (!list.isEmpty()) {
					for (int i = 0; i < list.size(); i++) {
						disTrans = (DistressTransactions) list.get(i);

						notifSp.clear();

						/*
						 * Bildirime göndermek üzere notifSp isimli SP burada dolduruluyor.
						 */

						notifSp.putAll(inSp);
						notifSp.put("MKK_PARAM", KSPConstants.MKK_CODE);
						notifSp.put("SUBJECT_PARAM", "HACİZ İŞLEM BİLDİRİMİ");

						// Bu Harekete Ait HC_LIST BUL
						query = session.createQuery("select disList from DistressList disList " +
								"where disList.objid=:objid ");

						query.setParameter("objid", disTrans.getDistListOid());
						List listNext = query.list();
						DistressList distressList = null;
						if (!listNext.isEmpty()) {
							distressList = (DistressList) listNext.get(0);

							try {
								session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(distressList);
								session.refresh(distressList);
							}
							catch (HibernateException e) {
								throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
							}

							tempSp.clear();
							tempSp = DistressUtil.getAccount(new SP().put("OID", distressList.getFromCsdAccIdOid()));
							if (!tempSp.isEmpty()) {
								if (tempSp.getAsString("ACC_BANN_STAT").equals(KSPConstants.IFLAS))
									throw new KSPException(ErrorConstants.Y152_errorCode, "Hesabın Yasaklılık Durumu İflas Olmamalıdır");
							}
							else
								throw new KSPException(ErrorConstants.Y208_errorCode, "Sistem Hatası.Hareket Listesindeki Hesap Bulunamadı!.");

							String onlineConformAccIdOid = distressList.getFromCsdAccIdOid();

							if (distressList.getPlListOid() != null) {
								String plListOid = distressList.getPlListOid();

								if (plListOid != null) {
									String plSdrMbr = "", plSdrAcc = "", plSdrSubAcc = "", plRcvMbr = "",
											plRcvAcc = "", plRcvSubAcc = "", plContractNo = "", plReason = "";

									SP plSp = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID)
											.put("PL_LIST_OID", plListOid));
									String sdrMbrOid = plSp.getAsString("SENDER_MEMBER");
									String sdrAccOid = plSp.getAsString("SENDER_ACCOUNT");
									String sdrSubAccOid = plSp.getAsString("SENDER_SUBACCOUNT");
									String rcvMbrOid = plSp.getAsString("RCV_MEMBER");
									String rcvAccOid = plSp.getAsString("RCV_ACCOUNT");
									String rcvSubAccOid = plSp.getAsString("RCV_SUBACCOUNT");

									onlineConformAccIdOid = sdrAccOid;

									SP mbrSp = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
											.put("OID", sdrMbrOid));
									plSdrMbr = mbrSp.getAsString("MBR_ID");

									SP accSp = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
											.put("OID", sdrAccOid));
									plSdrAcc = accSp.getAsString("ACC_NO");

									SP subAccSp = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
											.put("subAccOid", sdrSubAccOid));
									plSdrSubAcc = subAccSp.getAsString("subAccCode");

									SP rcvMbrSp = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
											.put("OID", rcvMbrOid));
									plRcvMbr = rcvMbrSp.getAsString("MBR_ID");

									SP rcvAccSp = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
											.put("OID", rcvAccOid));
									plRcvAcc = rcvAccSp.getAsString("ACC_NO");

									SP rcvSubAccSp = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
											.put("subAccOid", rcvSubAccOid));
									plRcvSubAcc = rcvSubAccSp.getAsString("subAccCode");

									plContractNo = plSp.getAsString("CONTRACT_NO");
									plReason = plSp.getAsString("REASON");

									notifSp.put("PL_SENDER_MEMBER", plSdrMbr);
									notifSp.put("PL_SENDER_ACCOUNT", plSdrAcc);
									notifSp.put("PL_SENDER_SUBACCOUNT", plSdrSubAcc);
									notifSp.put("PL_RECEIVER_MEMBER", plRcvMbr);
									notifSp.put("PL_RECEIVER_ACCOUNT", plRcvAcc);
									notifSp.put("PL_RECEIVER_SUBACCOUNT", plRcvSubAcc);
									notifSp.put("PL_CONTRACT_NO", plContractNo);
									notifSp.put("PL_REASON", plReason);

									SP notSP = new SP();
									notSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
									notSP.put("OID", distressList.getFromMbrIdOid());
									notSP = ServiceExecuter.execute(notSP);
									totalNotifSP.put("HCZ_TABLE", i, "MKK_HC_ARACI_KURUM", notSP.getAsString("MBR_ID"));
									notifSp.put("MKK_HC_ARACI_KURUM", notSP.getAsString("MBR_ID"));
									notifSp.put("MKK_HC_DIST_REF_NO", disInf.getRefNo());
									notSP.clear();
									notSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
									notSP.put("ADD_DEF_OID", disTrans.getSecAddDefOid());
									notSP = ServiceExecuter.execute(notSP);
									notifSp.put("MKK_HC_EK_TANIM", notSP.get("ADD_DEF_CODE"));
									notSP.clear();
									notSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
									notSP.put("ISIN_MIC_OID", disTrans.getIsinMicOid());
									notSP = ServiceExecuter.execute(notSP);
									notifSp.put("MKK_HC_ISIN", notSP.get("ISIN"));
									notifSp.put("MKK_HC_MIC", notSP.get("MIC"));
									notSP.clear();
									notSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
									notSP.put("subAccOid", distressList.getFromSubAccIdOid());
									notSP = ServiceExecuter.execute(notSP);
									notifSp.put("MKK_HC_YATIRIMCI_ALT_HESAP", notSP.getAsString("subAccCode"));
									notSP.clear();
									notSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
									notSP.put("OID", distressList.getFromCsdAccIdOid());
									notSP = ServiceExecuter.execute(notSP);
									notifSp.put("MKK_HC_YATIRIMCI_HESAP", notSP.getAsString("ACC_NO"));
								}

								BigDecimal instAmount = null;
								String fromMemberOid = null;
								String fromAccOid = null;
								String rcvMemberOid = null;
								String rcvAccOid = null;
								if (distressList.getRelatedDlOid() == null) {
									tempSp.clear();
									tempSp = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.MKK_RT_FIND_RELATED_PL_LIST)
											.put("PL_LIST_OID", distressList.getPlListOid()));
									BigDecimal rtBalance = BigDecimal.valueOf(0);
									for (int j = 0; j < tempSp.getSize("TABLE"); j++) {
										if (tempSp.getAsString("TABLE", j, "ISIN_MIC").equals(disTrans.getIsinMicOid()) &&
												tempSp.getAsString("TABLE", j, "ADD_DEF_OID").equals(disTrans.getSecAddDefOid())) {
											rtBalance = new BigDecimal(tempSp.getAsString("TABLE", j, "AMOUNT"));
											fromMemberOid = tempSp.getAsString("TABLE", j, "SENDER_MEMBER");
											fromAccOid = tempSp.getAsString("TABLE", j, "SENDER_ACCOUNT");
											rcvMemberOid = tempSp.getAsString("TABLE", j, "RCV_MEMBER");
											rcvAccOid = tempSp.getAsString("TABLE", j, "RCV_ACCOUNT");

											break;
										}
									}

									if (disTrans.getAmount().compareTo(rtBalance) < 0)
										instAmount = disTrans.getAmount();
									else if (disTrans.getAmount().compareTo(rtBalance) > 0) {
										if (DistressUtil.isFon(disTrans.getIsinMicOid())
												|| (DistressUtil.controlIsinCrossList(disTrans.getIsinMicOid())
														&& DistressUtil.hasScale(rtBalance.setScale(3))))
											instAmount = rtBalance.setScale(0, BigDecimal.ROUND_DOWN);
										else
											instAmount = rtBalance;
									}
									else
										instAmount = disTrans.getAmount();
								}
								else
									instAmount = disTrans.getAmount();

								// MKS2-6477 : Altın tahvili ve altın kira sertifikalarında haciz modülü için 995 in katları şeklinde haciz konulması
								instAmount = DistressUtil.getDistressAmount(disTrans.getIsinMicOid(), instAmount);

								execAmount = instAmount; // bildirime islenen degeri gondermek icin bu atama yapiliyor.

								notifSp.put("MKK_HC_ISLENEN_BAKIYE", execAmount);
								notifSp.put("MKK_HC_HACZE_ADET", disTrans.getAmount());

								if (instAmount.compareTo(DistressConstants.ZERO) > 0) {

									List distInfoList = DistressUtil.findRefRelatedDistInfos(distressList.getReferenceNo());
									List infoList = new ArrayList();
									for (int k = 0; k < distInfoList.size(); k++) {
										DistressInfoRelation dir = (DistressInfoRelation) distInfoList.get(k);
										if (!dir.getDistInfo().getObjid().equals(disInf.getObjid()))
											infoList.add(dir);
									}

									disTrans.setExecAmount(instAmount);
									updateRelatedDistBalance(infoList, disTrans, distressList, sender);

									String instructionOid = "";
									if (infoList.isEmpty()) {
										SP instructionSP = DistressUtil.createInstructionWithoutAddElusBalanceLog(instId, i + 1, instCodeOid, rcvMemberOid, rcvAccOid,
												distressList.getFromSubAccIdOid(), fromMemberOid, fromAccOid, toSubOid,
												disTrans.getIsinMicOid(), disTrans.getSecAddDefOid(), instAmount, instAmount, msgIdOid, msgSeq);

										instructionOid = instructionSP.getAsString(PARAM_KEY_MKK_INST_OID);
										
										// RT Çık Emir Oluşturalım
										ServiceExecuter.execute(new SP()
												.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_EXIT_ENTRY_WITH_PLOID)
												.put(PARAM_KEY_PL_OID        , distressList.getPlListOid())
												.put(PARAM_KEY_MSG_ID_OID    , msgIdOid)
												.put(PARAM_KEY_SENDER        , sender)
												.put(PARAM_KEY_ISIN_MIC_OID  , disTrans.getIsinMicOid())
												.put(PARAM_KEY_ADD_DEF_OID   , disTrans.getSecAddDefOid())
										        .put(PARAM_KEY_AMOUNT        , instAmount)
										        .put(PARAM_KEY_REASON        , DistressConstants.REASON_HACIZ)
												.put(PARAM_KEY_HCZKO_INST_OID, instructionSP.getAsString(PARAM_KEY_MKK_INST_OID)));
										
										// Manually adding Elus Isin Balance record after setting instOid
										instructionSP.setServiceName(MksServiceEnum.INST_ADD_ELUS_ISIN_BALANCE_BY_INSTRUCTION);
										ServiceExecuter.execute(instructionSP);
									}

									disTrans.setInstOid(instructionOid);
									
									SP spPriceAndDate = DistressUtil.getIsinPriceAndDate(disTrans.getIsinMicOid());
									if (spPriceAndDate.existsAndNotBlank("SECURITY_PRICE")) {
										disTrans.setTrlAmount(spPriceAndDate.get("SECURITY_PRICE").toBigDecimal().multiply(instAmount));
										if (spPriceAndDate.existsKey("SECPRICE_ORIGINAL_DATE"))
											disTrans.setExchPriceDate(spPriceAndDate.getAsString("SECPRICE_ORIGINAL_DATE"));
									}
								}
							}
							else {

								SP notSP = new SP();
								notSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
								notSP.put("OID", distressList.getFromMbrIdOid());
								notSP = ServiceExecuter.execute(notSP);

								BigDecimal balance = null;
								BigDecimal instAmount = null;
								tempSp.clear();
								tempSp = ServiceExecuter.execute(new SP()
										.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE)
										.put("ACCOUNT_OID", distressList.getFromCsdAccIdOid())
										.put("SUBACCOUNT_OID", distressList.getFromSubAccIdOid())
										.put("ISIN_MIC_OID", disTrans.getIsinMicOid())
										.put("ADD_DEF_CODE_OID", disTrans.getSecAddDefOid()));
								if (tempSp.get("BALANCE_COUNT").toInteger() != 0)
									balance = new BigDecimal(tempSp.getAsString("BALANCE"));
								else
									balance = DistressConstants.ZERO;

								if (balance.compareTo(DistressConstants.ZERO) == 0 && disTrans.getAmount().compareTo(DistressConstants.ZERO) > 0)
									throw new KSPException(ErrorConstants.B001_errorCode,
											"Onaylanacak Haciz Hesabının Bakiyesi '0' dır. Onay İşlemi Gerçekleştirilemedi");

								MkkLogger.log(MkkLevel.INFO,
										"Hesap:" + distressList.getFromCsdAccIdOid() + " Alt hesap:" + distressList.getFromSubAccIdOid() + " Kıymet:"
												+ disTrans.getIsinMicOid() + " Ek tanım:" + disTrans.getSecAddDefOid()
												+ "DistressTransaction amount : " + disTrans.getAmount() + "----- Bakiye : " + balance);

								if (disTrans.getAmount().compareTo(balance) < 0)
									instAmount = disTrans.getAmount();
								else if (disTrans.getAmount().compareTo(balance) > 0) {
									if (DistressUtil.isFon(disTrans.getIsinMicOid()) || (DistressUtil.controlIsinCrossList(disTrans.getIsinMicOid())
											&& DistressUtil.hasScale(balance.setScale(3))))
										instAmount = balance.setScale(0, BigDecimal.ROUND_DOWN);
									else
										instAmount = balance;
								}
								else
									instAmount = disTrans.getAmount();

								// MKS2-6477 : Altın tahvili ve altın kira sertifikalarında haciz modülü için 995 in katları şeklinde haciz konulması
								instAmount = DistressUtil.getDistressAmount(disTrans.getIsinMicOid(), instAmount);

								execAmount = instAmount; // bildirime islenen degeri gondermek icin bu atama yapiliyor.

								/*
								 * GMS için bu noktada ekstra yapılacak işlemler 1. Bakiye adedi ne olursa olsun, o kıymetin içinde bulunduğu tüm talep için asli edim çıkış servisi çağırılacak 2. Asli
								 * edim blokaj çözme talimatı yaratılacak 3. üyeye ihraççıya yatırımcıya bildirim
								 */
								String gmsDistressFlag = CacheUtil.getGeneralParamByKeyCode("GMS_DISTRESS_FLAG", "F").getKeyValue();
								SP gmsFromSubAcc = DistressUtil.getSubAccountSP(distressList.getFromSubAccIdOid());							
								boolean  isGmsFromSubAcc = KSPConstants.ASLI_EDIM_BLOKAJ_ALT_HESABI.equals(gmsFromSubAcc.getAsString("subAccCode"));
								if (gmsDistressFlag.equals("T") && isGmsFromSubAcc) {
									SP gmsDistSp = new SP();
									gmsDistSp.put("ACC_ID_OID", distressList.getFromCsdAccIdOid());
									gmsDistSp.put("MBR_ID_OID", distressList.getFromMbrIdOid());
									gmsDistSp.put("ISIN_MIC_OID", disTrans.getIsinMicOid());
									gmsDistSp.put("ADD_DEF_CODE_OID", disTrans.getSecAddDefOid());
									gmsDistSp.put("MESSAGE_OID", msgIdOid);
									gmsDistSp.put("SUB_ACC_OID", distressList.getFromSubAccIdOid());
									gmsDistSp.setServiceName(MksServiceEnum.DISTRESS_GMS_PROCESS);
									gmsDistSp = ServiceExecuter.execute(gmsDistSp);
									SP subAccSp = new SP();
									subAccSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
									subAccSp.put("subAccCode", KSPConstants.SERBEST);
									subAccSp = ServiceExecuter.execute(subAccSp);
									if (!subAccSp.isEmpty())
										distressList.setFromSubAccIdOid(subAccSp.get("subAccOid").toString());

									MkkLogger.log(MkkLevel.INFO, "GMS HACIZ  ACC_ID_OID: " + distressList.getFromCsdAccIdOid() + " MBR_ID_OID : " + distressList.getFromMbrIdOid()
									        + " ISIN_MIC_OID :" + disTrans.getIsinMicOid());

								}

								notifSp.put("MKK_HC_ISLENEN_BAKIYE", execAmount);
								totalNotifSP.put("HCZ_TABLE", i, "MKK_HC_ARACI_KURUM", notSP.getAsString("MBR_ID"));
								notifSp.put("MKK_HC_ARACI_KURUM", notSP.getAsString("MBR_ID"));
								notifSp.put("PL_SENDER_MEMBER", notSP.getAsString("MBR_ID"));
								notifSp.put("MKK_HC_DIST_REF_NO", disInf.getRefNo());
								notSP.clear();
								notSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
								notSP.put("ADD_DEF_OID", disTrans.getSecAddDefOid());
								notSP = ServiceExecuter.execute(notSP);
								notifSp.put("MKK_HC_EK_TANIM", notSP.get("ADD_DEF_CODE"));
								notifSp.put("MKK_HC_HACZE_ADET", disTrans.getAmount());
								notSP.clear();
								notSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
								notSP.put("ISIN_MIC_OID", disTrans.getIsinMicOid());
								notSP = ServiceExecuter.execute(notSP);
								notifSp.put("MKK_HC_ISIN", notSP.get("ISIN"));
								notifSp.put("MKK_HC_MIC", notSP.get("MIC"));
								notSP.clear();
								notSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
								notSP.put("subAccOid", distressList.getFromSubAccIdOid());
								notSP = ServiceExecuter.execute(notSP);
								notifSp.put("MKK_HC_YATIRIMCI_ALT_HESAP", notSP.getAsString("subAccCode"));
								notSP.clear();
								notSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
								notSP.put("OID", distressList.getFromCsdAccIdOid());
								notSP = ServiceExecuter.execute(notSP);
								notifSp.put("MKK_HC_YATIRIMCI_HESAP", notSP.getAsString("ACC_NO"));

								if (instAmount.compareTo(DistressConstants.ZERO) > 0) {

									List distInfoList = DistressUtil.findRefRelatedDistInfos(distressList.getReferenceNo());
									List infoList = new ArrayList();
									for (int k = 0; k < distInfoList.size(); k++) {
										DistressInfoRelation dir = (DistressInfoRelation) distInfoList.get(k);
										if (!dir.getDistInfo().getObjid().equals(disInf.getObjid()))
											infoList.add(dir);
									}

									disTrans.setExecAmount(instAmount);
									updateRelatedDistBalance(infoList, disTrans, distressList, sender);

									SP instructionSp = new SP();
									if (infoList.size() == 0) {
										tempSp.put("MKK_INST_ID", instId);
										tempSp.put("MKK_INST_SEQ_NO", Integer.toString(i + 1));
										tempSp.put("MKK_INST_CODE_OID", instCodeOid);
										tempSp.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
										tempSp.put("MKK_INST_ADD_DEF_CODE_OID", disTrans.getSecAddDefOid());
										tempSp.put("MKK_INST_STATUS", KSPConstants.ANLIK);
										tempSp.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
										tempSp.put("MKK_INST_AMOUNT", instAmount.toString());
										tempSp.put("MKK_INST_REMAINDER", instAmount.toString());
										tempSp.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
										tempSp.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
										tempSp.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
										tempSp.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
										tempSp.put("MKK_INST_PIECED", "N");
										tempSp.put("MKK_INST_PRIORITY", "50");
										tempSp.put("MKK_INST_FROM_MEMBER_OID", distressList.getFromMbrIdOid());
										tempSp.put("MKK_INST_TO_MEMBER_OID", distressList.getFromMbrIdOid());
										tempSp.put("MKK_INST_FROM_ACC_OID", distressList.getFromCsdAccIdOid());
										tempSp.put("MKK_INST_TO_ACC_OID", distressList.getFromCsdAccIdOid());
										tempSp.put("MKK_INST_ISINMIC_OID", disTrans.getIsinMicOid());
										tempSp.put("MKK_INST_FROM_SUB_OID", distressList.getFromSubAccIdOid());
										tempSp.put("MKK_INST_TO_SUB_OID", toSubOid);
										tempSp.put("MKK_INST_CSD_PRIORITY", "1");
										tempSp.put("MKK_INST_MSG_SEQ_NO", msgSeq);
										tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);

										instructionSp = DistressUtil.createInstruction(tempSp);
									}

									if (instructionSp.existsKey("MKK_INST_OID"))
										disTrans.setInstOid(instructionSp.getAsString("MKK_INST_OID"));

									SP spPriceAndDate = DistressUtil.getIsinPriceAndDate(disTrans.getIsinMicOid());
									if (spPriceAndDate.existsAndNotBlank("SECURITY_PRICE")) {
										disTrans.setTrlAmount(spPriceAndDate.get("SECURITY_PRICE").toBigDecimal().multiply(instAmount));
										if (spPriceAndDate.existsKey("SECPRICE_ORIGINAL_DATE"))
											disTrans.setExchPriceDate(spPriceAndDate.getAsString("SECPRICE_ORIGINAL_DATE"));
									}
								}
							}

							String onlineConformFlag = CacheUtil.getGeneralParamByKeyCode("HC10_ONLINE_CONFORMITY", "F").getKeyValue();
							boolean autoDistress = inSp.existsKey("IS_AUTO_DIST") ? inSp.getAsString("IS_AUTO_DIST").equals("1") : false;
							if (onlineConformFlag.equals("T")) {
								if (!autoDistress && inSp.getAsString("MKK_HC_SENDER_MEMBER").equals(KSPConstants.MKK_CODE)) {
									SP dorAcc = new SP();
									dorAcc.setServiceName(MksServiceEnum.HC_CALL_ONLINE_CONFORMITY_BY_HC10);
									dorAcc.put("CSD_ACC_ID_OID", onlineConformAccIdOid);
									dorAcc.put("MESSAGE_OID", inSp.getAsString("MESSAGE_OID"));
									dorAcc.put("SENDER_REFERENCE", inSp.existsKey("SENDER_REFERENCE") ? inSp.getAsString("SENDER_REFERENCE") : "");
									dorAcc.put("SENDER_MEMBER", inSp.getAsString("MKK_HC_SENDER_MEMBER"));
									dorAcc.put("SENDER", inSp.getAsString("MKK_HC_SENDER"));
									dorAcc.put("MKK_HC_DOSYA_NUMARASI", inSp.getAsString("MKK_HC_DOSYA_NUMARASI"));
									dorAcc.put("SOURCE", DistressConstants.SENDER_HC10);
									ServiceExecuter.execute(dorAcc);
								}
							}
						}
						else
							throw new KSPException(ErrorConstants.TM189_errorCode, "Hareket Tablosundaki İlgili HC_LIST Bulunamadı");

						disTrans.setOpStat("ON");
						disTrans.setTransDate(new MKKDateTime().getDateTime());
						session.update(disTrans);
						session.flush();

						notifSp.removeAll("HCZ_TABLE");

						DistressUtil.call_NOTIFICATION(notifSp, Integer.toString(i + 1), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, false);

					} // end of for
					if (totalNotifFlag.equals("T")) {
						DistressUtil.call_TOTAL_NOTIFICATION(totalNotifSP, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, false);
					}
				} // end of if
			} // end of if
			else
				throw new KSPException(ErrorConstants.TM126_errorCode, "Referans Numarası Tanımlı Olmalıdır!.");



			for (int i = 0; i < inSp.getSize("MKK_HC_INV_REG_NO_OID_TABLE"); i++) {
				SP dorRegSP = new SP();
				dorRegSP.setServiceName(MksServiceEnum.HC_CALL_ONLINE_CONFORMITY_BY_REGNO_OID);
				dorRegSP.put("INV_REG_NO_OID", inSp.getAsString("MKK_HC_INV_REG_NO_OID_TABLE", i, "REG_NO_OID"));
				dorRegSP.put("MESSAGE_OID", inSp.getAsString("MESSAGE_OID"));
				dorRegSP.put("SENDER_REFERENCE", inSp.existsKey("SENDER_REFERENCE") ? inSp.getAsString("SENDER_REFERENCE") : "");
				dorRegSP.put("SENDER_MEMBER", inSp.getAsString("MKK_HC_SENDER_MEMBER"));
				dorRegSP.put("SENDER", inSp.getAsString("MKK_HC_SENDER"));
				dorRegSP.put("IS_AUTO_DIST", inSp.getAsString("IS_AUTO_DIST"));
				dorRegSP.put("MKK_HC_DOSYA_NUMARASI", inSp.getAsString("MKK_HC_DOSYA_NUMARASI"));
				dorRegSP.put("MKK_HC_ICRA_DAIRESI", inSp.getAsString("MKK_HC_ICRA_DAIRESI"));
				dorRegSP.put("SOURCE", DistressConstants.SENDER_HC10);
				if (inSp.existsKey("MKK_HC_EDISTRESS_REQ_OID"))
					dorRegSP.put("MKK_HC_EDISTRESS_REQ_OID", inSp.getAsString("MKK_HC_EDISTRESS_REQ_OID"));
				ServiceExecuter.execute(dorRegSP);
			}

		}
		catch (Exception e) {
			if (transactionBound.equals("N")) {
				notifSp.putAll(inSp);
				DistressUtil.call_NOTIFICATION(inSp, inSp.getAsString("ORDER_INDEX"), new KSPException(e).getCode(), new KSPException(e).getMessage(), true);
			}
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}// end of method

	private static void updateRelatedDistBalance(List infoList, DistressTransactions disTrans, DistressList distressList, String sender)
			throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			if (infoList.size() > 0) {
				DistressList relatedDistList = DistressUtil._getDefinedDistressList(distressList.getRelatedDlOid());
				DistressBalance relatedDisBalance = DistressUtil.findDistBalanceExist(new SP()
						.put("MKK_HC_LIST_OID", relatedDistList.getObjid())
						.put("MKK_HC_ISIN_MIC_OID", disTrans.getIsinMicOid())
						.put("MKK_HC_SEC_ADD_DEF_OID", disTrans.getSecAddDefOid()));

				MkkLogger.log(MkkLevel.INFO, "Distlist_Oid : " + distressList.getObjid() + " getRelatedDlOid : " + distressList.getRelatedDlOid()
						+ " getIsinMicOid : " + disTrans.getIsinMicOid() + " getSecAddDefOid : " + disTrans.getSecAddDefOid());

				// Update edilecek kayıt, birbirini ezme durumunu engellemek
				// için kilitlenir.
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedDisBalance);
					session.refresh(relatedDisBalance);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				MkkLogger.log(MkkLevel.INFO, "Distlist_Oid : " + relatedDistList.getObjid() + " Isinmic Oid : " + disTrans.getIsinMicOid()
						+ " AddDefCode Oid : " + disTrans.getSecAddDefOid() + " olan bakiye kaydı güncelleniyor, " + " DistBalanceOid : "
						+ relatedDisBalance.getObjid() + " DistBalanceAmount : " + relatedDisBalance.getAmount() + " Distransaction Exec Amount: "
						+ disTrans.getExecAmount() + " Güncellendiği tutar : " + relatedDisBalance.getAmount().subtract(disTrans.getExecAmount()));

				relatedDisBalance.setAmount(relatedDisBalance.getAmount().subtract(disTrans.getExecAmount()));
				session.update(relatedDisBalance);
				session.flush();
			}
			SP tempSp = new SP();
			tempSp.put("MKK_HC_LIST_OID", distressList.getObjid());
			tempSp.put("MKK_HC_ISIN_MIC_OID", disTrans.getIsinMicOid());
			tempSp.put("MKK_HC_SEC_ADD_DEF_OID", disTrans.getSecAddDefOid());

			DistressBalance disBalance = DistressUtil.findDistBalanceExist(tempSp);

			if (disBalance != null) {
				// Update edilecek kayıt, birbirini ezme durumunu engellemek
				// için kilitlenir.
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disBalance);
					session.refresh(disBalance);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				disBalance.setAmount(disBalance.getAmount().add(disTrans.getExecAmount()));
				session.update(disBalance);
				session.flush();
			}
			else {
				disBalance = new DistressBalance();
				disBalance.setAmount(disTrans.getExecAmount());
				disBalance.setDistListOid(distressList.getObjid());
				disBalance.setIsinsMicOid(disTrans.getIsinMicOid());
				disBalance.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				disBalance.setSecAddDefOid(disTrans.getSecAddDefOid());
				disBalance.setUserCreated(sender);

				session.save(disBalance);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	/**
	 * MKK_HC10_CANCEL
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC10_CANCEL)
	public SP processOrder_DISTRESS_ENTRY_CANCEL(SP inSp) throws KSPException {
		SP outSp = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			String refNoOid = inSp.get("MKK_HC_DIST_OID").toString();
			String senderMember = inSp.get("MKK_HC_SENDER_MEMBER").toString();
			String sender = inSp.get("MKK_HC_SENDER").toString();

			SP memberSP = new SP();
			SP memberSPout;
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memberSP.put("MEMBER_ID", senderMember);
			if (senderMember.equals(KSPConstants.MKK_CODE))
				memberSP.put("USER_TYPE", KSPConstants.MKK_KULLANICISI);
			else
				memberSP.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			memberSP.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
			memberSP.put("MSG_FUNCTION", DistressConstants.HC10_PURPOSE_CANCEL);
			memberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			memberSP.put("MIC_CODE", "");

			memberSPout = ServiceExecuter.execute(memberSP);
			memberSP.putAll(memberSPout);

			if (!senderMember.equals(KSPConstants.MKK_CODE)) {
				SP tempSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
						.put("USER_CODE", sender)
						.put("MBR_ID", senderMember)
						.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI)
						.put("MSG_PURPOSE", DistressConstants.HC10_PURPOSE_CANCEL));
				if (tempSp.isEmpty())
					throw new KSPException(ErrorConstants.MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");
			}

			query = session.createQuery("select dis from DistressInformation dis where dis.objid=:objid");
			query.setParameter("objid", refNoOid);

			List list = query.list();
			DistressInformation disInf = null;
			if (!list.isEmpty()) {
				disInf = (DistressInformation) list.get(0);

				// Update edilecek kayıt, birbirini ezme durumunu engellemek
				// için kilitlenir.
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disInf);
					session.refresh(disInf);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				if (!disInf.getOpStat().equals("GR"))
					throw new KSPException(ErrorConstants.TM127_errorCode, "Haciz Referans Numarasının Durum Kodu Giriş Olmalıdır!.");

				disInf.setOpStat("IP");
				session.update(disInf);
				session.flush();

				// Hareket Kayıtlarının Durum Kodunu İptale Çevir
				query = session.createQuery("select disTrans from DistressTransactions disTrans " +
						"where disTrans.relatedRefOid = :relatedRefOid ");
				query.setParameter("relatedRefOid", disInf.getObjid());
				list = query.list();
				DistressTransactions disTrans = null;
				if (!list.isEmpty()) {
					for (int i = 0; i < list.size(); i++) {
						disTrans = (DistressTransactions) list.get(i);

						// Update edilecek kayıt, birbirini ezme durumunu
						// engellemek için kilitlenir.
						try {
							session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disTrans);
							session.refresh(disTrans);
						}
						catch (HibernateException e) {
							throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
						}

						disTrans.setOpStat("IP");
						session.update(disTrans);
						session.flush();
					} // end of for
				} // end of if
			}
			else
				throw new KSPException(ErrorConstants.TM126_errorCode, "Referans Numarası Tanımlı Olmalıdır!.");

			DistressUtil.call_NOTIFICATION(inSp, inSp.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode,
					KSPConstants.NOTIFY_SUCCESS_MESSAGE, true);

		}
		catch (Exception e) {
			DistressUtil.call_NOTIFICATION(inSp, inSp.getAsString("ORDER_INDEX"), new KSPException(e).getCode(), e.getMessage(), true);
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}// end of method

	/**
	 * MKK_HC10_PROCESS_CSV
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC10_PROCESS_CSV)
	public SP processCSV(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		SP orderRelParam = new SP();
		SP spDistInfo = null;
		String error = "";
		boolean approveAccess = false;
		int errCount = 0;
		try {
			SP valid = new SP()
					.setServiceName(MksServiceEnum.MKK_HC10_PROCESS_CSV_VALIDATE)
					.putAll(spin);
			ServiceExecuter.execute(valid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		try {
			int size = spin.getSize("TABLE");

			BigDecimal creditAmount = BigDecimal.valueOf(0);
			String decision = spin.get("TABLE", 0, "MKK_HC_KARAR").toString();

			if (decision.equals("P") || decision.equals("H")) {
				if (!(spin.get("TABLE", 0, "MKK_HC_ALACAK_MIKTARI").toBigDecimal().compareTo(DistressConstants.ZERO) == -1) &&
						!(spin.get("TABLE", 0, "MKK_HC_ALACAK_MIKTARI").toString().equals("")))
					creditAmount = spin.get("TABLE", 0, "MKK_HC_ALACAK_MIKTARI").toBigDecimal();
				else
					creditAmount = DistressConstants.ZERO;
			}
			else {
				creditAmount = spin.get("TABLE", 0, "MKK_HC_ALACAK_MIKTARI").toBigDecimal();
				if (creditAmount.compareTo(DistressConstants.ZERO) == 0)
					throw new KSPException(ErrorConstants.HC024_errorCode, "Lütfen Alacak Tutarını Girerek Tekrar Deneyiniz");
			}

			SP privilege = new SP();
			privilege.put("USER_CODE", spin.getAsString("SENDER"));
			privilege.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
			privilege.put("MSG_PURPOSE", DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY_CSV);
			privilege.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
			DistressUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilege);

			if (spin.get("TABLE", 0, "IS_EMPTY").toBoolean())
				HC10.checkDistressBalance(spin.getAsString("TABLE", 0, "MKK_HC_YATIRIMCI_SICIL"),
						(spin.getAsString("SENDER_MEMBER").equals(KSPConstants.MKK_CODE) ? "1" : "0"), spin.getAsString("SENDER_MEMBER"));

			SP inSP = new SP()
					.put("MKK_HC_SENDER_MEMBER", spin.getAsString("SENDER_MEMBER")) // Haciz
																					// Gönderen
																					// Üye
																					// Kodu
					.put("MKK_HC_SENDER", spin.getAsString("SENDER")) // Gönderen
																		// Kullanıcı
					.put("MKK_HC_OTOMATIK_HACIZ", "0")// Otomatik Haciz
					.put("MKK_HC_BILDIRIM_TARIHI", new MKKDateTime(true).toDateString())
					.put("MKK_HC_DOSYA_NUMARASI", spin.getAsString("TABLE", 0, "MKK_HC_DOSYA_NUMARASI"))
					.put("MKK_HC_ICRA_DAIRESI", spin.getAsString("TABLE", 0, "MKK_HC_ICRA_DAIRESI"))
					.put("MKK_HC_ALACAK_PARA_BIRIMI", "TRL")
					.put("MKK_HC_ALACAK_MIKTARI", spin.getAsString("TABLE", 0, "MKK_HC_ALACAK_MIKTARI"))
					.put("MKK_HC_BEKLENEN_ALACAK", "0")
					.put("MKK_HC_FERILERI_ICER", "1")
					.put("MKK_HC_KARAR", decision)
					.put("MKK_HC_ACIKLAMA", spin.getAsString("TABLE", 0, "MKK_HC_ACIKLAMA"))
					.put("MKK_HC_YATIRIMCI_SICIL", spin.getAsString("TABLE", 0, "MKK_HC_YATIRIMCI_SICIL"))
					.put("MKK_HC_MSG_OID", spin.getAsString("MESSAGE_OID"))
					.put("MKK_RT_MSG_ID", spin.getAsString("MESSAGE_ID"))
					.put("IS_CSV", true);

			spDistInfo = HC10.checkDistressInfo(inSP);

			String invRegNoOid = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO)
					.put("CRI_REG_NO", inSP.getAsString("MKK_HC_YATIRIMCI_SICIL"))
					.put("INV_STAT", "ALL")).getAsString("INV_OID");

			inSP.put("MKK_HC_INV_REG_NO_OID", invRegNoOid);
			inSP.put("MKK_HC_VERGI_DAIRESI", "XXX");

			if (decision.equals(DistressConstants.HACIZ_KARARI) || decision.equals(DistressConstants.IHTIYATI_HACIZ_KARARI))
				inSP.put("DIST_TYPE", DistressConstants.HACIZ_KARARI_DHA_KOD);
			else if (decision.equals(DistressConstants.KIYMETE_TEDBIR) || decision.equals(DistressConstants.HESABA_TEDBIR))
				inSP.put("DIST_TYPE", DistressConstants.TEDBIR_KARARI_DHA_KOD);

			spDistInfo.putAll(createDistInfoRecord(inSP));

			SP invSp = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID)
					.put("OID", inSP.get("MKK_HC_INV_REG_NO_OID").toString())
					.put("INV_STAT", "ALL"));

			orderRelParam.put("MKK_HC_BILDIRIM_TARIHI", new MKKDateTime(true).toDateString())
					.put("MKK_HC_DOSYA_NUMARASI", spin.getAsString("TABLE", 0, "MKK_HC_DOSYA_NUMARASI"))
					.put("MKK_HC_ICRA_DAIRESI", spin.getAsString("TABLE", 0, "MKK_HC_ICRA_DAIRESI"))
					.put("MKK_HC_ALACAK_PARA_BIRIMI", "TRL")
					.put("MKK_HC_ALACAK_MIKTARI", creditAmount)
					.put("MKK_HC_KARAR", decision)
					.put("MKK_HC_ACIKLAMA", spin.getAsString("TABLE", 0, "MKK_HC_ACIKLAMA"))
					.put("MKK_HC_INV_REG_NO", spin.getAsString("TABLE", 0, "MKK_HC_YATIRIMCI_SICIL"))
					.put("MKK_HC_INV_FIRST_NAME", invSp.getAsString("FIRST_NAME"))
					.put("MKK_HC_INV_LAST_NAME", invSp.getAsString("LAST_NAME"))
					.put("MKK_HC_INV_TITLE", invSp.getAsString("TITLE"))
					.put("SENDER", spin.getAsString("SENDER"))
					.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"))
					.put("MKK_SENDER_REFERENCE", "")
					.put("MKK_RT_MSG_ID", spin.getAsString("MESSAGE_ID"))
					.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"))
					.put("MKK_HC_DIST_INF_OID", spDistInfo.get("MKK_HC_DIST_INF_OID").toString())
					.put("MKK_HC_INV_REG_NO_OID", inSP.get("MKK_HC_INV_REG_NO_OID").toString())
					.put("MKK_HC_DIST_REF_NO", spDistInfo.get("MKK_HC_DIST_REF_NO").toString());

			SP tempSp = new SP();
			tempSp.putAll(orderRelParam);

			SP approveDetailSP = new SP();

			if (!spin.get("TABLE", 0, "IS_EMPTY").toBoolean()) {

				for (int i = 0; i < size; i++) {
					String mbrId = spin.getAsString("TABLE", i, "MKK_HC_ARACI_KURUM");
					String mbrAccNo = spin.getAsString("TABLE", i, "MKK_HC_YATIRIMCI_HESAP");
					String subAccCode = spin.getAsString("TABLE", i, "MKK_HC_YATIRIMCI_ALT_HESAP");
					String mic = spin.getAsString("TABLE", i, "MKK_HC_MIC");
					String isin = spin.getAsString("TABLE", i, "MKK_HC_ISIN");
					String addDefCode = spin.getAsString("TABLE", i, "MKK_HC_EK_TANIM");
					BigDecimal totalDistAmount = spin.get("TABLE", i, "MKK_HC_HACZE_ADET").toBigDecimal().setScale(3);
					SP accSP = DistressUtil.getAccountSP(mbrAccNo, mbrId);
					String accOid = accSP.getAsString("ACC_OID");

					SP isinMicSP = DistressUtil.getIsinMicSP("", mic, isin);
					String isinMicOid = isinMicSP.getAsString("ISIN_MIC_OID");

					SP addDefSP = DistressUtil.getAddDefSP("", addDefCode);
					String addDefOid = addDefSP.getAsString("ADD_DEF_OID");

					// ------------------------------------------------------
					// RHNV, RHNA ve HACZ bakiyeleri için yapılan işlemler
					// ------------------------------------------------------
					if (KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAccCode) || KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccCode)
							|| KSPConstants.HACZ.equals(subAccCode)) {

						SP detSP = null; // Rehin detay veya Haciz(iştirak) +
											// bakiye bilgisini tutar.
						if (KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAccCode) || KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccCode)) {
							SP plListSP = new SP();
							plListSP.setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST);
							plListSP.put("ACCOUNT_OID", accOid);
							plListSP.put("ISIN_MIC_OID", isinMicOid);
							plListSP.put("ADD_DEF_OID", addDefOid);
							if (spin.existsKey("HC10CSV"))
								plListSP.put("TYPE", true);
							detSP = ServiceExecuter.execute(plListSP);
						}
						else {
							SP hcListSP = new SP();
							hcListSP.setServiceName(MksServiceEnum.MKK_HC_FIND_ACC_RELATED_DISTRESS);
							hcListSP.put("MKK_HC_ACC_OID", accOid);
							hcListSP.put("ISIN_MIC_OID", isinMicOid);
							hcListSP.put("ADD_DEF_OID", addDefOid);
							detSP = ServiceExecuter.execute(hcListSP);
						}

						if (null != detSP) {
							SP orderDetSP = new SP();
							SP approveDetSP = new SP(); // Onay işlemi için
														// kullanılacak rehin
														// detay veya
														// Haciz(iştirak) bakiye
														// bilgisini tutar
							int approveIdx = 0;
							boolean hasBalanceForDistress = false;
							for (int j = 0; j < detSP.getSize("TABLE"); j++) {
								// --------------------------
								// Detay bakiyesi çekilir
								// --------------------------
								BigDecimal detAmount = DistressConstants.ZERO;
								if (KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAccCode)
										|| KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccCode)) {

									String plRcvSubAccOid = detSP.getAsString("TABLE", j, "RCV_SUBACCOUNT");
									SP plRcvSubAccSP = DistressUtil.getSubAccountSP(plRcvSubAccOid);
									String plRcvSubAccCode = plRcvSubAccSP.getAsString("subAccCode");
									if (!subAccCode.equals(plRcvSubAccCode))
										continue;

									// -------------------------------------------------------------------------------------------
									// Sadece kendi üyesinde saklanan rehinlere
									// haciz konabilir. Rehin saklama hesabı
									// farklı
									// üyede olan rehinlere haciz konulamaz.
									// RHNV için kontrole gerek yok.
									// -------------------------------------------------------------------------------------------
									if (KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccCode)) {
										String plRcvMbrOid = detSP.getAsString("TABLE", j, "RCV_MEMBER");
										SP plRcvMbrSP = DistressUtil.call_ACCOUNT_GET_MEMBER("", plRcvMbrOid);
										String plRcvMbr = plRcvMbrSP.getAsString("MBR_ID");
										String senderMbr = spin.getAsString("SENDER_MEMBER");

										if (!senderMbr.equals(plRcvMbr))
											continue;
									}

									orderDetSP.put("MKK_HC_RT_LIST_OID", detSP.getAsString("TABLE", j, "PL_LIST_OID"));
									detAmount = new BigDecimal(detSP.getAsString("TABLE", j, "PL_BALANCE")).setScale(3);
								}
								else if (KSPConstants.HACZ.equals(subAccCode)) {
									orderDetSP.put("MKK_HC_DIST_LIST_OID", detSP.getAsString("TABLE", j, "MKK_HC_LIST_OID"));
									if (detSP.existsKey("TABLE", j, "MKK_HC_PL_LIST_OID"))
										orderDetSP.put("MKK_HC_RT_LIST_OID", detSP.getAsString("TABLE", j, "MKK_HC_PL_LIST_OID"));
									detAmount = new BigDecimal(detSP.getAsString("TABLE", j, "MKK_HC_AMOUNT")).setScale(3);
								}
								// ------------------------------------------------------------------
								// 0 olan detay bakiyeleri için bir sonraki
								// detay bakiyesine geçilir
								// ------------------------------------------------------------------
								if (detAmount.compareTo(DistressConstants.ZERO_SCALABLE) == 0)
									continue;
								// ---------------------------------------------------------------------------------------------------------------
								// Haciz konulacak toplam miktar bulunan detay
								// bakiyesinden azsa haciz konulacak miktar
								// toplam miktar kadardır
								// ---------------------------------------------------------------------------------------------------------------
								if (totalDistAmount.compareTo(detAmount) < 0)
									detAmount = totalDistAmount;

								if (detAmount.compareTo(DistressConstants.ZERO_SCALABLE) > 0) {
									hasBalanceForDistress = true;
									errCount = i;

									SP secClassSP = DistressUtil.getSecClassSP(isin);
									String secClassCode = secClassSP.getAsString("SEC_CLASS_CODE");
									// -----------------------------------------------------------
									// Kıymet miktarının küsürat olabilme durumu
									// kontrol edilir
									// -----------------------------------------------------------
									controlIsinAmountScalability(secClassCode, totalDistAmount);

									if (DistressUtil.controlIsinCrossList(isinMicOid) && DistressUtil.hasScale(totalDistAmount.setScale(3)))
										throw new KSPException(ErrorConstants.KT143_errorCode,
												"Kiymet sinifi DIBS veya OST ise, Haciz girilecek adet küsuratli olamaz.");

									orderDetSP.put("PURPOSE", DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY_CSV)
											.put("SENDER_REFERENCE", "")
											.put("VERSION", KSPConstants.VERSION)
											.put("TYPE", KSPConstants.HACIZ_ISLEMLERI)
											.put("MKK_HC_ARACI_KURUM", mbrId)
											.put("MKK_HC_YATIRIMCI_HESAP", mbrAccNo)
											.put("MKK_HC_YATIRIMCI_ALT_HESAP", subAccCode)
											.put("MKK_HC_MIC", mic)
											.put("MKK_HC_ISIN", isin)
											.put("MKK_HC_EK_TANIM", addDefCode)
											.put("MKK_HC_HACZE_ADET", detAmount)
											.put("IS_FON", secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON) ? "1" : "0")
											.put("IS_VR", secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT) ? "1" : "0")
											.put("IS_VDK", secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) ? "1" : "0")
											.put("IS_ELUS", secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) ? "1" : "0")
											.put("ORDER_INDEX", i + 1);

									approveDetSP.put("HCZ_TABLE", approveIdx, "MKK_HC_DIST_REF_NO", spDistInfo.get("MKK_HC_DIST_REF_NO").toString())
											.put("HCZ_TABLE", approveIdx, "MKK_HC_ARACI_KURUM", mbrId)
											.put("HCZ_TABLE", approveIdx, "MKK_HC_YATIRIMCI_HESAP", mbrAccNo)
											.put("HCZ_TABLE", approveIdx, "MKK_HC_YATIRIMCI_ALT_HESAP", subAccCode)
											.put("HCZ_TABLE", approveIdx, "MKK_HC_MIC", mic)
											.put("HCZ_TABLE", approveIdx, "MKK_HC_ISIN", isin)
											.put("HCZ_TABLE", approveIdx, "MKK_HC_EK_TANIM", addDefCode)
											.put("HCZ_TABLE", approveIdx, "MKK_HC_HACZE_ADET", detAmount);

									approveIdx++;

									MkkLogger.log(MkkLevel.INFO,
											"HC10CSV haczedilecek bakiye: UYE:\"" + mbrId + "\" HESAP:\"" + mbrAccNo + "\" ALTHESAP:\"" + subAccCode
													+ "\" MIC:\"" + mic + "\" ISIN:\"" + isin + "\" EKTANIM:\"" + addDefCode + "\" ADET:\""
													+ detAmount + "\"");

									SP distEntrySP = new SP();
									distEntrySP.setServiceName(MksServiceEnum.MKK_HC10_CREATE_DISTRESS_INFORMATION);
									distEntrySP.putAll(orderRelParam);
									distEntrySP.putAll(orderDetSP);

									try {
										ServiceExecuter.execute(distEntrySP);
									}
									catch (KSPException e) {
										error = error.trim() + "Emir :" + (i + 1) + "," + "Error Reason : " + e.getMessage() + ",";
										spout.put("CORE_MESSAGE", "Alınan Hatalar: " + "\n" + error + "\n");
										spout.put("ERROR_INDEX", String.valueOf(i));
										throw e;
									}

									totalDistAmount = totalDistAmount.subtract(detAmount);
									orderDetSP.clear();

									if (totalDistAmount.compareTo(DistressConstants.ZERO_SCALABLE) == 0)
										break;
								}
							}

							if (hasBalanceForDistress)
								approveDetailSP.put("APPROVE_TABLE", i, "APPROVE_DET_SP", approveDetSP);
							else {
								MkkLogger.log(MkkLevel.INFO,
										"HC10CSV yetersiz bakiye: UYE:\"" + mbrId + "\" HESAP:\"" + mbrAccNo + "\" ALTHESAP:\"" + subAccCode
												+ "\" MIC:\"" + mic + "\" ISIN:\"" + isin + "\" EKTANIM:\"" + addDefCode + "\" ADET:\""
												+ totalDistAmount.toString() + "\"");
								throw new KSPException(ErrorConstants.B055_errorCode, "Yatırımcı hesabına ait uygun bakiye bulunamadı.");
							}
						}
					}
					else {
						// ----------------------------------------------------------
						// RHNV, RHNA ve HACZ harici bakiyeler için yapılan
						// işlemler
						// ----------------------------------------------------------
						SP approveDetSP = new SP(); // Onay işlemi için
													// kullanılacak rehin ve
													// haciz(iştirak) dışı
													// bakiye bilgisini tutar
						errCount = i;

						SP secClassSP = DistressUtil.getSecClassSP(isin);
						String secClassCode = secClassSP.getAsString("SEC_CLASS_CODE");
						// -----------------------------------------------------------
						// Kıymet miktarının küsürat olabilme durumu kontrol edilir
						// -----------------------------------------------------------
						controlIsinAmountScalability(secClassCode, totalDistAmount);

						if (DistressUtil.controlIsinCrossList(isinMicOid) && DistressUtil.hasScale(totalDistAmount.setScale(3)))
							totalDistAmount = totalDistAmount.setScale(0, BigDecimal.ROUND_DOWN);

						// MKS2-6477 : Altın tahvili ve altın kira sertifikalarında haciz modülü için 995 in katları şeklinde haciz konulması
						totalDistAmount = DistressUtil.getDistressAmount(isinMicOid, totalDistAmount);

						SP orderDetSP = new SP().put("PURPOSE", DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY_CSV)
								.put("SENDER_REFERENCE", "")
								.put("VERSION", KSPConstants.VERSION)
								.put("TYPE", KSPConstants.HACIZ_ISLEMLERI)
								.put("MKK_HC_ARACI_KURUM", mbrId)
								.put("MKK_HC_YATIRIMCI_HESAP", mbrAccNo)
								.put("MKK_HC_YATIRIMCI_ALT_HESAP", subAccCode)
								.put("MKK_HC_MIC", mic)
								.put("MKK_HC_ISIN", isin)
								.put("MKK_HC_EK_TANIM", addDefCode)
								.put("MKK_HC_HACZE_ADET", totalDistAmount)
								.put("IS_FON", secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON) ? "1" : "0")
								.put("IS_VR", secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT) ? "1" : "0")
								.put("IS_VDK", secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) ? "1" : "0")
								.put("IS_ELUS", secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) ? "1" : "0")
								.put("ORDER_INDEX", i + 1);

						approveDetSP.put("HCZ_TABLE", 0, "MKK_HC_DIST_REF_NO", spDistInfo.get("MKK_HC_DIST_REF_NO").toString())
								.put("HCZ_TABLE", 0, "MKK_HC_ARACI_KURUM", mbrId)
								.put("HCZ_TABLE", 0, "MKK_HC_YATIRIMCI_HESAP", mbrAccNo)
								.put("HCZ_TABLE", 0, "MKK_HC_YATIRIMCI_ALT_HESAP", subAccCode)
								.put("HCZ_TABLE", 0, "MKK_HC_MIC", mic)
								.put("HCZ_TABLE", 0, "MKK_HC_ISIN", isin)
								.put("HCZ_TABLE", 0, "MKK_HC_EK_TANIM", addDefCode)
								.put("HCZ_TABLE", 0, "MKK_HC_HACZE_ADET", totalDistAmount);

						approveDetailSP.put("APPROVE_TABLE", i, "APPROVE_DET_SP", approveDetSP);

						MkkLogger.log(MkkLevel.INFO,
								"HC10CSV haczedilecek bakiye: UYE:\"" + mbrId + "\" HESAP:\"" + mbrAccNo + "\" ALTHESAP:\"" + subAccCode + "\" MIC:\""
										+ mic + "\" ISIN:\"" + isin + "\" EKTANIM:\"" + addDefCode + "\" ADET:\"" + totalDistAmount.toString()
										+ "\"");

						SP distEntrySP = new SP();
						distEntrySP.setServiceName(MksServiceEnum.MKK_HC10_CREATE_DISTRESS_INFORMATION);
						distEntrySP.putAll(orderRelParam);
						distEntrySP.putAll(orderDetSP);

						try {
							ServiceExecuter.execute(distEntrySP);
						}
						catch (KSPException e) {
							error = error.trim() + "Emir :" + (i + 1) + "," + "Error Reason : " + e.getMessage() + ",";
							spout.put("CORE_MESSAGE", "Alınan Hatalar: " + "\n" + error + "\n");
							spout.put("ERROR_INDEX", String.valueOf(i));
							throw e;
						}
					}
				} // end of for
			}
			errCount = 0;
			// Mesajı gönderenin mesajı onaylamaya yetkisi var mı ???
			// Mesajı onaylamaya yetkisi varsa onaylamaya devam edilecek..
			try {
				privilege.clear();
				privilege.put("USER_CODE", spin.getAsString("SENDER"));
				privilege.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
				privilege.put("MSG_PURPOSE", DistressConstants.HC10_PURPOSE_APPROVE);
				privilege.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
				DistressUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilege);
				approveAccess = true;
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.WARN, e);
			}

			if (approveAccess) // Onaylama Yetkisi var
			{
				try {
					SP spInvestor = ServiceExecuter.execute(new SP()
							.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID)
							.put("OID", inSP.get("MKK_HC_INV_REG_NO_OID").toString())
							.put("INV_STAT", "ALL"));

					SP approveSp = new SP()
							.setServiceName(MksServiceEnum.MKK_HC10_APPROVE)
							.put("MKK_HC_SENDER", spin.getAsString("SENDER"))
							.put("MKK_HC_SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"))
							.put("MKK_SENDER_REFERENCE", "")
							.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"))
							.put("MKK_HC_MSG_ID", spin.get("MESSAGE_ID").toString())
							.put("PURPOSE", DistressConstants.HC10_PURPOSE_APPROVE)
							.put("VERSION", KSPConstants.VERSION)
							.put("TYPE", KSPConstants.HACIZ_ISLEMLERI)
							.put("MKK_IS_TRANSACTION_BOUND", "Y")
							.put("MKK_HC_INV_FIRST_NAME", spInvestor.getAsString("FIRST_NAME"))
							.put("MKK_HC_INV_LAST_NAME", spInvestor.getAsString("LAST_NAME"))
							.put("MKK_HC_INV_TITLE", spInvestor.getAsString("TITLE"))
							.put("MKK_HC_BILDIRIM_TARIHI", new MKKDateTime(true).toDateString())
							.put("MKK_HC_DOSYA_NUMARASI", spin.getAsString("TABLE", 0, "MKK_HC_DOSYA_NUMARASI"))
							.put("MKK_HC_ICRA_DAIRESI", spin.getAsString("TABLE", 0, "MKK_HC_ICRA_DAIRESI"))
							.put("MKK_HC_ALACAK_PARA_BIRIMI", "TRL")
							.put("MKK_HC_ALACAK_MIKTARI", creditAmount)
							.put("MKK_HC_KARAR", decision)
							.put("IS_AUTO_DIST", "0")
							.put("MKK_HC_ACIKLAMA", spin.getAsString("TABLE", 0, "MKK_HC_ACIKLAMA"))
							.put("SOURCE", spin.existsKey("SOURCE") ? spin.getAsString("SOURCE") : DistressConstants.SENDER_HC10)
							.put("MKK_HC_INV_REG_NO", spin.getAsString("TABLE", 0, "MKK_HC_YATIRIMCI_SICIL"));

					if (spin.getAsString("SENDER_MEMBER").equals(KSPConstants.MKK_CODE))
						approveSp.put("MKK_HC_INV_REG_NO_OID_TABLE", 0, "REG_NO_OID", inSP.get("MKK_HC_INV_REG_NO_OID"));

					boolean appSel = false;
					int hcz_table_index = 0;

					for (int i = 0; i < approveDetailSP.getSize("APPROVE_TABLE"); i++) {
						appSel = true;
						approveSp.put("ORDER_INDEX", i + 1);
						approveSp.put("MKK_HC_DIST_OID", spDistInfo.get("MKK_HC_DIST_INF_OID").toString());
						SP approveDetSP = approveDetailSP.get("APPROVE_TABLE", i, "APPROVE_DET_SP").toSP();

						for (int j = 0; j < approveDetSP.getSize("HCZ_TABLE"); j++) {
							approveSp.put("HCZ_TABLE", hcz_table_index, "MKK_HC_DIST_REF_NO",
									approveDetSP.getAsString("HCZ_TABLE", j, "MKK_HC_DIST_REF_NO"))
									.put("HCZ_TABLE", hcz_table_index, "MKK_HC_ARACI_KURUM",
											approveDetSP.getAsString("HCZ_TABLE", j, "MKK_HC_ARACI_KURUM"))
									.put("HCZ_TABLE", hcz_table_index, "MKK_HC_YATIRIMCI_HESAP",
											approveDetSP.getAsString("HCZ_TABLE", j, "MKK_HC_YATIRIMCI_HESAP"))
									.put("HCZ_TABLE", hcz_table_index, "MKK_HC_YATIRIMCI_ALT_HESAP",
											approveDetSP.getAsString("HCZ_TABLE", j, "MKK_HC_YATIRIMCI_ALT_HESAP"))
									.put("HCZ_TABLE", hcz_table_index, "MKK_HC_MIC", approveDetSP.getAsString("HCZ_TABLE", j, "MKK_HC_MIC"))
									.put("HCZ_TABLE", hcz_table_index, "MKK_HC_ISIN", approveDetSP.getAsString("HCZ_TABLE", j, "MKK_HC_ISIN"))
									.put("HCZ_TABLE", hcz_table_index, "MKK_HC_EK_TANIM", approveDetSP.getAsString("HCZ_TABLE", j, "MKK_HC_EK_TANIM"))
									.put("HCZ_TABLE", hcz_table_index, "MKK_HC_HACZE_ADET",
											approveDetSP.getAsString("HCZ_TABLE", j, "MKK_HC_HACZE_ADET"));

							hcz_table_index++;
						}
					}

					try {
						if (appSel) {
							// Otomatik onay olup olmadığını belirleyen anahtar
							// (Y=YES)
							approveSp.put("IS_AUTOMATIC_APPROVAL", "Y");
							ServiceExecuter.execute(approveSp);
						}
					}
					catch (KSPException e) {
						error = "\n" + error.trim() + "Emir :" + 1 + "," + "Error Reason : " + e.getMessage() + ",";
						spout.put("CORE_MESSAGE", "Alınan Hatalar: " + "\n" + error + "\n");
						throw e;
					}

					if (!appSel) {
						session = HibernateUtil.getSession();
						String refNoOid = spDistInfo.get("MKK_HC_DIST_INF_OID").toString();
						Query<?> query = session.createQuery(" select dis from DistressInformation dis where dis.objid=:objid");
						query.setParameter("objid", refNoOid);

						List list = query.list();
						DistressInformation disInf = null;
						if (!list.isEmpty()) {
							disInf = (DistressInformation) list.get(0);

							// Update edilecek kayıt, birbirini ezme durumunu
							// engellemek için kilitlenir.
							try {
								session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disInf);
								session.refresh(disInf);
							}
							catch (HibernateException e) {
								throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
							}

							if (!disInf.getOpStat().equals("GR"))
								throw new KSPException(ErrorConstants.TM127_errorCode, "Haciz Referans Numarasının Durum Kodu Giriş Olmalıdır!.");

							disInf.setOpStat("ON");
							session.update(disInf);
							session.flush();
						}
					}
				}
				catch (KSPException e) {
					throw e;
				}
			}

			for (int i = 0; i < size; i++) {
				if (spin.existsKey("TABLE", i, "MSG_CHANNEL")) {
					if (spin.getAsString("TABLE", i, "MSG_CHANNEL").equals(DistressConstants.MSG_CHANNEL_CSV)) {
						String csvRow = spin.getAsString("TABLE", i, "CSV_ROW");
						DistressUtil.createCSVLog(spin.getAsString("MESSAGE_OID"), spin.getAsString("TABLE", i, "ORDER_INDEX"), csvRow,
								ErrorConstants._0000_errorCode, true);
					}
				}
			}
		}
		catch (Exception e) {
			for (int k = 0; k < spin.getSize("TABLE"); k++) {
				if (spin.existsKey("TABLE", k, "MSG_CHANNEL")) {
					if (spin.getAsString("TABLE", k, "MSG_CHANNEL").equals(DistressConstants.MSG_CHANNEL_CSV)) {
						String csvRow = spin.getAsString("TABLE", k, "CSV_ROW");
						if (k == errCount)
							DistressUtil.createCSVLog(spin.getAsString("MESSAGE_OID"), spin.getAsString("TABLE", k, "ORDER_INDEX"), csvRow, new KSPException(e).getCode(),
									true);
						else
							DistressUtil.createCSVLog(spin.getAsString("MESSAGE_OID"), spin.getAsString("TABLE", k, "ORDER_INDEX"), csvRow,
									ErrorConstants.HC038_errorCode, true);
					}
				}
			}
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}// end of method

	/**
	 * <b>Servis adi: </b>MKK_HC_PROCESS_DISTRESS <br>
	 * <b>Amac: </b>Verilen bir haciz servisini kuyrukta çalıştırır. <br>
	 * <b>Spec: </b>HC10 --- <br>
	 * <b>Input: </b>SP(MKK_HC_DISTRESS_SERVICE) <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>SP()</li>
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC_PROCESS_DISTRESS)
	public SP processDistress(SP spIn) throws KSPException {
		SP orderSP = new SP();
		try {
			String serviceName = spIn.getAsString("MKK_HC_DISTRESS_SERVICE");
			orderSP.setServiceName(MksServiceEnum.valueOf(serviceName));
			orderSP.putAll(spIn);
			orderSP.remove("MKK_HC_DISTRESS_SERVICE");
			ServiceExecuter.executeInNewTx(orderSP);

			DistressUtil.createCSVLog(orderSP.getAsString("MESSAGE_OID"), orderSP.getAsString("ORDER_INDEX"), orderSP.getAsString("ORDER_DETAIL"),
					ErrorConstants._0000_errorCode, true);

		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, e);
			DistressUtil.createCSVLog(orderSP.getAsString("MESSAGE_OID"), orderSP.getAsString("ORDER_INDEX"), orderSP.getAsString("ORDER_DETAIL"),
					e.getCode(), true);
		}
		return new SP();
	}

	/**
	 * Gönderilen kıymet sınıfına göre kıymet miktarının küsürat alıp almayacağını kontrol eder.
	 * 
	 * @param secClassCode kıymet sınıf kodu
	 * @param amount kıymet miktarı
	 * @throws KSPException
	 */
	private static void controlIsinAmountScalability(String secClassCode, BigDecimal amount) throws KSPException {
		if ((secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS) || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
				|| secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON) || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DBA)
				|| secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT) || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)
				|| secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS))
				&& DistressUtil.hasScale(amount.setScale(3)))
			throw new KSPException(ErrorConstants.HC009_errorCode, "Kiymet sinifi DIBS veya OST ise, Haciz girilecek adet küsuratli olamaz.");
	}

	private static BigDecimal getDistressAmount(String isin, String mic, BigDecimal amount) throws KSPException {
		SP isinMicSP = DistressUtil.getIsinMicSP("", mic, isin);
		if (isinMicSP.existsAndNotBlank("ISIN_MIC_OID")) {
			String isinMicOid = isinMicSP.getAsString("ISIN_MIC_OID");
			String secTypeCode = isinMicSP.getAsString("DET_CLASS_CODE");

			BigDecimal isinTransactionFactor = DistressUtil.getIsinTransactionFactor(isinMicOid);
			if (isinTransactionFactor.compareTo(BigDecimal.ZERO) > 0
			        && (secTypeCode.equals(KSPConstants.SEC_TYPE_ALTINA_DAYALI_TAHVIL) || secTypeCode.equals(KSPConstants.SEC_TYPE_ALTINA_DAYALI_KIRA_SERTIFIKASI))) {

				return amount.divide(isinTransactionFactor, RoundingMode.UP).multiply(isinTransactionFactor);
			}
		}
		else
			MkkLogger.log(MkkLevel.WARN, "getDistressAmount >> " + isin + " için tanımlı isinsMic bulunamadı!");

		return amount;
	}
}