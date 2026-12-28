package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.orm.InsiderEntry;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Ekran tarafından içsel bilgilere erişimi olanların giriş, güncelleme/silme giriş karşılayan sınıf.
 * 
 * @author merden
 */
public class TH156AU extends AuroraScreenUI {
	/**
	 * Ekran tarafından içsel bilgilere erişimi olanların giriş, güncelleme/silme giriş işlevlerini karşılayan servis AURORA Servis : MKK_TH156AU_PROCESS
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH156AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		int orderIndex = 1;
		String purpose = "";
		MksServiceEnum serviceName = null;
		MksServiceEnum serviceNameConfirm = MksServiceEnum.CONFIRM_CANCEL_TH158;

		try {
			String process = inBag.get("PROCESS").toString();
			if (StringUtils.equals(process, AccountConstants.PROCESS_INSIDER_NEW)) {
				purpose = AccountConstants.PURPOSE_NEW_TH156_REQUEST;
				serviceName = MksServiceEnum.NEW_UPDATE_TH156;
			}
			else if (StringUtils.equals(process, AccountConstants.PROCESS_INSIDER_DELETE)) {
				purpose = AccountConstants.PURPOSE_DELETE_TH156_REQUEST;
				serviceName = MksServiceEnum.DELETE_TH156;
			}
			else if (StringUtils.equals(process, AccountConstants.PROCESS_INSIDER_UPDATE)) {
				purpose = AccountConstants.PURPOSE_UPDATE_TH156_REQUEST;
				serviceName = MksServiceEnum.NEW_UPDATE_TH156;
			}

			SP spout = createMessage(inBag, KSPConstants.HESAP, purpose);

			SP insiderSPOut;

			if (purpose.equals(AccountConstants.PURPOSE_NEW_TH156_REQUEST) || purpose.equals(AccountConstants.PURPOSE_UPDATE_TH156_REQUEST)) {
				SP insiderSP = new SP();

				try {
					SPUtil.copyCSBagIntoSP(inBag, spout);

					insiderSP.putAll(spout);
					insiderSP.put("ORDER_INDEX", orderIndex);

					insiderSP.setServiceName(serviceName);

					insiderSPOut = ServiceExecuter.execute(insiderSP);

					// Auto confirm
					if (inBag.get("IS_AUTO_CONFIRM").toBoolean()) {
						try {
							if (purpose.equals(AccountConstants.PURPOSE_NEW_TH156_REQUEST)) {
								insiderSP.put("PROCESS", AccountConstants.PROCESS_INSIDER_CONFIRM_NEW);
								insiderSP.put("PURPOSE", AccountConstants.PURPOSE_CONFIRM_NEW_TH158_REQUEST);
							}
							else {
								insiderSP.put("PROCESS", AccountConstants.PROCESS_INSIDER_CONFIRM_UPDATE);
								insiderSP.put("PURPOSE", AccountConstants.PURPOSE_CONFIRM_UPDATE_TH158_REQUEST);
							}

							insiderSP.put("OP_STAT", AccountConstants.OP_STAT_GR);
							insiderSP.put("INSIDER_MBR_ID", insiderSP.getAsString("SENDER_MEMBER"));
							insiderSP.put("INSIDER_REQ_OID", insiderSPOut.getAsString("INSIDER_REQ_OID"));
							insiderSP.setServiceName(serviceNameConfirm);
							ServiceExecuter.execute(insiderSP);
						}
						catch (Exception e) {
							MkkLogger.log(MkkLevel.WARN, "CONFIRM_TH158_REQUEST: Otomatik onay isleminde hata olustu.");
						}
					}

					orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
					orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
					orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
					orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.INFO, e);
					orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
					orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
					orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
					orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
				}
			}
			else if (purpose.equals(AccountConstants.PURPOSE_DELETE_TH156_REQUEST)) {
				int tableSize = inBag.getSize("TABLE");
				boolean selected = false;
				for (int i = 0; i < tableSize; i++) {
					if (inBag.get("TABLE", i, "Check").toString().equals("1")) {
						selected = true;
						break;
					}
					else
						continue;
				}
				if (!selected)
					ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

				for (int i = 0; i < tableSize; i++) {
					if (inBag.get("TABLE", i, "Check").toString().equals("1")) {
						SP insiderSP = new SP();

						try {
							spout.put("PROCESS", inBag.get("PROCESS").toString());
							spout.put("INSIDER_SICIL_NO", inBag.get("TABLE", i, "INSIDER_SICIL_NO").toString());
							spout.put("INSIDER_MBR_ID", inBag.get("TABLE", i, "INSIDER_MBR_ID").toString());
							spout.put("INSIDER_REQ_OID", inBag.get("TABLE", i, "INSIDER_REQ_OID").toString());
							spout.put("INSIDER_GUNCEL_TARIH", inBag.get("TABLE", i, "INSIDER_GUNCEL_TARIH").toString());
							spout.put("INSIDER_ACIKLAMA", inBag.get("TABLE", i, "INSIDER_ACIKLAMA").toString());
							spout.put("INSIDER_DEL_ACIKLAMA", inBag.get("TABLE", i, "INSIDER_DEL_ACIKLAMA").toString());

							insiderSP.putAll(spout);
							insiderSP.put("ORDER_INDEX", orderIndex);
							insiderSP.setServiceName(serviceName);

							insiderSPOut = ServiceExecuter.execute(insiderSP);

							// Auto confirm
							if (inBag.get("IS_AUTO_CONFIRM").toBoolean()) {
								try {
									insiderSP.put("PROCESS", AccountConstants.PROCESS_INSIDER_CONFIRM_DELETE);
									insiderSP.put("OP_STAT", AccountConstants.OP_STAT_SG);
									insiderSP.put("INSIDER_ACIKLAMA", inBag.get("TABLE", i, "INSIDER_DEL_ACIKLAMA").toString());
									insiderSP.put("INSIDER_REQ_OID", insiderSPOut.getAsString("INSIDER_REQ_OID"));
									insiderSP.setServiceName(serviceNameConfirm);
									ServiceExecuter.execute(insiderSP);
								}
								catch (Exception e) {
									MkkLogger.log(MkkLevel.WARN, "CONFIRM_TH158_REQUEST: Otomatik onay isleminde hata olustu.");
								}
							}

							orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
							orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
							orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
							orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");
						}
						catch (KSPException e) {
							MkkLogger.log(MkkLevel.INFO, e);
							orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
							orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
							orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
							orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
						}
					}
				}

			}

			StringBuilder message = new StringBuilder(
					" Mesajınız " + spout.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");

			String errorCode = KSPConstants.HAYIR;
			for (int j = 1; j < orderResult.getSize("LIST"); j++) {
				message.append(j + ". emrin sonucu:  " + orderResult.getAsString("LIST", j, "MESSAGE_ID") + "   "
						+ orderResult.getAsString("LIST", j, "ORDER_NO") // + "
																			// "
																			// +
																			// orderResult.getAsString("LIST",
																			// j,
																			// "ERROR_CODE")
						+ "   " + orderResult.getAsString("LIST", j, "ERROR_DETAILS")
						+ "\n");
				if (errorCode.equals(KSPConstants.HAYIR) && !orderResult.getAsString("LIST", j, "ERROR_CODE").equals(ErrorConstants._0000_errorCode)) {
					errorCode = KSPConstants.EVET;
				}
			}
			if (message.length() > 0 && errorCode.equals("Y")) {
				ExceptionHandler.throwCSException(message.toString());
			}
			else {
				createScreenMessage(outBag, message.toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * INSIDER_ENTRIES tablosundaki aktif kayıtları liste halinde dönen servis AURORA Servis : MKK_GET_INSIDER_TH156AU_REQUEST_LIST
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_INSIDER_TH156AU_REQUEST_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_INSIDER_TH156AU_REQUEST_LIST)
 public static CSBag getInsiderRequestList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder strBuffer = new StringBuilder();
			strBuffer.append("select ie from InsiderEntry ie where ie.opStat in (:opStat) and ie.isActive=:isActive ");

			if (inBag.existsBagKey("INSIDER_MBR_ID") && !"".equals(inBag.get("INSIDER_MBR_ID").toString())) {
				strBuffer.append("and ie.member.mbrId = :mbrId ");
			}

			if (inBag.existsBagKey("INSIDER_SICIL_NO") && !"".equals(inBag.get("INSIDER_SICIL_NO").toString())) {
				strBuffer.append("and ie.registryNoOid = :registryNoOid ");
			}

			Query<?> query = session.createQuery(strBuffer.toString());

			String[] opStatArray = inBag.get("OP_STAT").toString().split(",");
			List opStat = new ArrayList();
			for (int i = 0; i < opStatArray.length; i++) {
				opStat.add(opStatArray[i]);
			}
			query.setParameterList("opStat", opStat);
			query.setParameter("isActive", inBag.get("IS_ACTIVE").toString());

			if (inBag.existsBagKey("INSIDER_MBR_ID") && !"".equals(inBag.get("INSIDER_MBR_ID").toString())) {
				query.setParameter("mbrId", inBag.get("INSIDER_MBR_ID").toString().trim());
			}
			if (inBag.existsBagKey("INSIDER_SICIL_NO") && !"".equals(inBag.get("INSIDER_SICIL_NO").toString())) {
				SP invSP = InvestorUtil
						.getInvestorByRegNo(new SP().put("CRI_REG_NO", inBag.get("INSIDER_SICIL_NO").toString()).put("INV_STAT", KSPConstants.HEPSI));
				String registryNoOid = "";
				if (invSP.existsKey("INV_OID"))
					registryNoOid = invSP.getAsString("INV_OID");
				query.setParameter("registryNoOid", registryNoOid);
			}

			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				InsiderEntry ieEntry = (InsiderEntry) list.get(i);
				Investor investor = session.get(Investor.class, ieEntry.getRegistryNoOid());
				if (null != ieEntry.getResponsible())
					outBag.put("LIST", i, "IDARI_SORUMLULUGU_BULUNAN_KISI", ieEntry.getResponsible());
				if (ieEntry.getOpStat().equals(AccountConstants.OP_STAT_ON) || ieEntry.getOpStat().equals(AccountConstants.OP_STAT_GO)
						|| ieEntry.getOpStat().equals(AccountConstants.OP_STAT_IP)) {
					if (ieEntry.getInsider() != null && ieEntry.getInsider().getRecordStatus().equals(KSPConstants.ACTIVE)) {
						outBag.put("LIST", i, "INSIDER_SICIL_NO", String.valueOf(investor.getRegistryNo()));
						outBag.put("LIST", i, "INSIDER_MBR_ID", ieEntry.getMember().getMbrId());
						outBag.put("LIST", i, "INSIDER_AD", StringUtils.isNotEmpty(investor.getFirstName()) ? investor.getFirstName() : "");
						outBag.put("LIST", i, "INSIDER_SOYAD", StringUtils.isNotEmpty(investor.getLastName()) ? investor.getLastName() : "");
						outBag.put("LIST", i, "INSIDER_UNVAN", StringUtils.isNotEmpty(ieEntry.getTitle()) ? ieEntry.getTitle() : "");
						outBag.put("LIST", i, "INSIDER_NEDEN", ieEntry.getReason() != null ? ieEntry.getReason() : "");
						outBag.put("LIST", i, "INSIDER_ACIKLAMA", ieEntry.getDescription() != null ? ieEntry.getDescription() : "");
						outBag.put("LIST", i, "INSIDER_BAS_TARIH",
								ieEntry.getStartDate() != null ? MKKDateTimeUtil.formatAsMKKDate(ieEntry.getStartDate()) : "");
						outBag.put("LIST", i, "INSIDER_BIT_TARIH",
								ieEntry.getEndDate() != null ? MKKDateTimeUtil.formatAsMKKDate(ieEntry.getEndDate()) : "");
						outBag.put("LIST", i, "INSIDER_GUNCEL_TARIH",
								ieEntry.getUpDate() != null ? MKKDateTimeUtil.formatAsMKKDate(ieEntry.getUpDate()) : "");
						outBag.put("LIST", i, "INSIDER_REQ_OID", ieEntry.getObjid());
					}
				}
				else {
					outBag.put("LIST", i, "INSIDER_SICIL_NO", String.valueOf(investor.getRegistryNo()));
					outBag.put("LIST", i, "INSIDER_MBR_ID", ieEntry.getMember().getMbrId());
					outBag.put("LIST", i, "INSIDER_AD", ieEntry.getName());
					outBag.put("LIST", i, "INSIDER_SOYAD", ieEntry.getSurname());
					outBag.put("LIST", i, "INSIDER_UNVAN", ieEntry.getTitle() != null ? ieEntry.getTitle() : "");
					outBag.put("LIST", i, "INSIDER_NEDEN", ieEntry.getReason() != null ? ieEntry.getReason() : "");
					outBag.put("LIST", i, "INSIDER_ACIKLAMA", ieEntry.getDescription() != null ? ieEntry.getDescription() : "");
					outBag.put("LIST", i, "INSIDER_BAS_TARIH",
							ieEntry.getStartDate() != null ? MKKDateTimeUtil.formatAsMKKDate(ieEntry.getStartDate()) : "");
					outBag.put("LIST", i, "INSIDER_BIT_TARIH",
							ieEntry.getEndDate() != null ? MKKDateTimeUtil.formatAsMKKDate(ieEntry.getEndDate()) : "");
					outBag.put("LIST", i, "INSIDER_GUNCEL_TARIH",
							ieEntry.getUpDate() != null ? MKKDateTimeUtil.formatAsMKKDate(ieEntry.getUpDate()) : "");
					outBag.put("LIST", i, "INSIDER_REQ_OID", ieEntry.getObjid());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}
}
