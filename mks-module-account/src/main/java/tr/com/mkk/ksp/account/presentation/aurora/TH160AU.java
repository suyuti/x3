package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.ProxyEntry;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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
 * Ekran tarafından vekalet bilgilere erişimi olanların giriş, güncelleme/silme giriş işlevlerini karşılayan sınıf.
 * 
 * @author merden
 */
public class TH160AU extends AuroraScreenUI {
	/**
	 * Ekran tarafından vekalet bilgilere erişimi olanların giriş, güncelleme/silme giriş işlevlerini karşılayan servis AURORA Servis : MKK_TH160AU_PROCESS
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH160AU_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH160AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		int orderIndex = 1;
		String purpose = "";
		MksServiceEnum serviceName = null;
		MksServiceEnum serviceNameConfirm = MksServiceEnum.CONFIRM_CANCEL_TH162;

		try {
			String process = inBag.get("PROCESS").toString();
			if (StringUtils.equals(process, AccountConstants.PROCESS_PROXY_NEW)) {
				purpose = AccountConstants.PURPOSE_NEW_TH160_REQUEST;
				serviceName = MksServiceEnum.NEW_UPDATE_TH160;
			}
			else if (StringUtils.equals(process, AccountConstants.PROCESS_PROXY_DELETE)) {
				purpose = AccountConstants.PURPOSE_DELETE_TH160_REQUEST;
				serviceName = MksServiceEnum.DELETE_TH160;
			}
			else if (StringUtils.equals(process, AccountConstants.PROCESS_PROXY_UPDATE)) {
				purpose = AccountConstants.PURPOSE_UPDATE_TH160_REQUEST;
				serviceName = MksServiceEnum.NEW_UPDATE_TH160;
			}
			SP spout = createMessage(inBag, KSPConstants.HESAP, purpose);

			SP proxySPOut;

			if (purpose.equals(AccountConstants.PURPOSE_NEW_TH160_REQUEST) || purpose.equals(AccountConstants.PURPOSE_UPDATE_TH160_REQUEST)) {

				if (!inBag.get("PROXY_BIT_TARIH").toString().equals("") && (!MKKDateTimeUtil.isBeforeDate(new MKKDateTime(inBag.get("PROXY_BAS_TARIH").toString()),
						MKKDateTimeUtil.addDays(new MKKDateTime(inBag.get("PROXY_BIT_TARIH").toString()), 1)))) {
					ExceptionHandler.throwCSException("Başlangıç tarihi bitiş tarihinden küçük olmalıdır.");
				}

				SP proxySP = new SP();

				try {
					SPUtil.copyCSBagIntoSP(inBag, spout);

					proxySP.putAll(spout);
					proxySP.put("ORDER_INDEX", orderIndex);
					proxySP.setServiceName(serviceName);
					proxySPOut = ServiceExecuter.execute(proxySP);

					// Auto confirm
					if (inBag.get("IS_AUTO_CONFIRM").toBoolean()) {
						try {
							if (purpose.equals(AccountConstants.PURPOSE_NEW_TH160_REQUEST)) {
								proxySP.put("PROCESS", AccountConstants.PROCESS_PROXY_CONFIRM_NEW);
								proxySP.put("PURPOSE", AccountConstants.PURPOSE_CONFIRM_TH162_REQUEST);
								proxySP.put("OP_TYPE", AccountConstants.PROXY_OPTYPE_GIRIS);
							}
							else {
								proxySP.put("PROCESS", AccountConstants.PROCESS_PROXY_CONFIRM_UPDATE);
								proxySP.put("PURPOSE", AccountConstants.PURPOSE_CONFIRM_TH162_REQUEST);
								proxySP.put("OP_TYPE", AccountConstants.PROXY_OPTYPE_GUNCELLEME_GIRIS);
							}
							proxySP.put("PROXY_UYE", proxySP.getAsString("SENDER_MEMBER"));
							proxySP.put("PROXY_REQ_OID", proxySPOut.getAsString("PROXY_REQ_OID"));
							proxySP.setServiceName(serviceNameConfirm);
							ServiceExecuter.execute(proxySP);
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
			else if (purpose.equals(AccountConstants.PURPOSE_DELETE_TH160_REQUEST)) {
				int tableSize = inBag.getSize("TABLE");
				boolean selected = false;
				for (int i = 0; i < tableSize; i++) {
					if (inBag.get("TABLE", i, "Check").toString().equals("1")) {
						selected = true;
						break;
					}
				}
				
				if (!selected)
					ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

				for (int i = 0; i < tableSize; i++) {
					if (inBag.get("TABLE", i, "Check").toString().equals("1")) {
						SP proxySP = new SP();

						try {
							spout.put("PROCESS", inBag.get("PROCESS").toString());
							spout.put("PROXY_SICIL_NO", inBag.get("TABLE", i, "PROXY_SICIL_NO").toString());
							spout.put("PROXY_UYE", inBag.get("TABLE", i, "PROXY_UYE").toString());
							spout.put("PROXY_REQ_OID", inBag.get("TABLE", i, "PROXY_REQ_OID").toString());
							spout.put("PROXY_ACIKLAMA", inBag.get("TABLE", i, "PROXY_ACIKLAMA").toString());

							proxySP.putAll(spout);
							proxySP.put("ORDER_INDEX", orderIndex);
							proxySP.setServiceName(serviceName);
							proxySPOut = ServiceExecuter.execute(proxySP);

							// Auto confirm
							if (inBag.get("IS_AUTO_CONFIRM").toBoolean()) {
								try {
									proxySP.put("PROCESS", AccountConstants.PROCESS_PROXY_CONFIRM_DELETE);
									proxySP.put("PURPOSE", AccountConstants.PURPOSE_CONFIRM_TH162_REQUEST);
									proxySP.put("OP_TYPE", AccountConstants.PROXY_OPTYPE_SILME_GIRIS);
									proxySP.put("PROXY_REQ_OID", proxySPOut.getAsString("PROXY_REQ_OID"));
									proxySP.setServiceName(serviceNameConfirm);
									ServiceExecuter.execute(proxySP);
								}
								catch (Exception e) {
									MkkLogger.log(MkkLevel.WARN, "CONFIRM_TH162_REQUEST: Otomatik onay isleminde hata olustu.");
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

			StringBuilder message = new StringBuilder("Mesajınız " + spout.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");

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
				ExceptionHandler.throwCSException(new CSException(0, message.toString()));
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
	 * PROXY_ENTRIES tablosundaki aktif kayıtları liste halinde dönen servis AURORA Servis : MKK_GET_PROXY_TH160AU_REQUEST_LIST
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_PROXY_TH160AU_REQUEST_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_PROXY_TH160AU_REQUEST_LIST)
 public static CSBag getProxyRequestList(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder strBuffer = new StringBuilder();
			strBuffer.append("select pe from ProxyEntry pe, AccsInMbr aim where pe.opType in (:opType) and pe.opStat=:opStat " +
					"and aim.memberByMbrIdOid.objid = pe.member.objid and aim.account.objid = pe.csdAccIdOid ");

			if (inBag.existsBagKey("CONFIRM")) {
				strBuffer.append("and pe.proxy is not null and pe.approveMsgIdOid is not null ");
			}
			else
				strBuffer.append(" and pe.approveMsgIdOid is null and pe.cancelMsgIdOid is null ");

			if (inBag.existsBagKey("PROXY_UYE") && !"".equals(inBag.get("PROXY_UYE").toString())) {
				strBuffer.append("and pe.member.mbrId = :mbrId ");
			}

			if (inBag.existsBagKey("PROXY_HESAP_NO") && !"".equals(inBag.get("PROXY_HESAP_NO").toString())) {
				strBuffer.append("and aim.mbrAccNo = :accNo ");
			}

			if (inBag.existsBagKey("PROXY_SICIL_NO") && !"".equals(inBag.get("PROXY_SICIL_NO").toString())) {
				strBuffer.append("and pe.registryNoOid = :registryNoOid ");
			}

			Query<?> query = session.createQuery(strBuffer.toString());

			String[] opStatArray = inBag.get("OP_TYPE").toString().split(",");
			List opType = new ArrayList();
			for (int i = 0; i < opStatArray.length; i++) {
				opType.add(opStatArray[i]);
			}
			query.setParameterList("opType", opType);
			query.setParameter("opStat", inBag.get("OP_STAT").toString());

			if (inBag.existsBagKey("PROXY_UYE") && !"".equals(inBag.get("PROXY_UYE").toString())) {
				query.setParameter("mbrId", inBag.get("PROXY_UYE").toString().trim());
			}

			if (inBag.existsBagKey("PROXY_HESAP_NO") && !"".equals(inBag.get("PROXY_HESAP_NO").toString())) {
				query.setParameter("accNo", inBag.get("PROXY_HESAP_NO").toString().trim());
			}

			if (inBag.existsBagKey("PROXY_SICIL_NO") && !"".equals(inBag.get("PROXY_SICIL_NO").toString())) {
				SP invSP = InvestorUtil
						.getInvestorByRegNo(new SP().put("CRI_REG_NO", inBag.get("PROXY_SICIL_NO").toString()).put("INV_STAT", KSPConstants.HEPSI));
				String registryNoOid = "";
				if (invSP.existsKey("INV_OID"))
					registryNoOid = invSP.getAsString("INV_OID");
				query.setParameter("registryNoOid", registryNoOid);
			}

			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				ProxyEntry peEntry = (ProxyEntry) list.get(i);

				SP accSP = new SP();
				accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				accSP.put("OID", peEntry.getCsdAccIdOid());
				accSP = ServiceExecuter.execute(accSP);
				String proxyAccNo = accSP.getAsString("ACC_NO");

				Investor investor = session.get(Investor.class, peEntry.getRegistryNoOid());

				if ((peEntry.getOpType().equals(AccountConstants.PROXY_OPTYPE_GIRIS)
						|| peEntry.getOpType().equals(AccountConstants.PROXY_OPTYPE_GUNCELLEME_GIRIS)) && peEntry.getApproveMsgIdOid() != null
						|| peEntry.getOpType().equals(AccountConstants.PROXY_OPTYPE_SILME_GIRIS) && peEntry.getCancelMsgIdOid() != null) {
					if (peEntry.getProxy() != null && peEntry.getProxy().getRecordStatus().equals(KSPConstants.ACTIVE)) {
						outBag.put("LIST", i, "PROXY_SICIL_NO", investor.getRegistryNo());
						outBag.put("LIST", i, "PROXY_UYE", peEntry.getMember().getMbrId());
						outBag.put("LIST", i, "PROXY_HESAP_NO", proxyAccNo);
						outBag.put("LIST", i, "PROXY_AD", investor.getFirstName());
						outBag.put("LIST", i, "PROXY_SOYAD", investor.getLastName());
						outBag.put("LIST", i, "PROXY_KONU_A", peEntry.getTrade().equals("Y") ? "1" : "0");
						outBag.put("LIST", i, "PROXY_KONU_H", peEntry.getAcc().equals("Y") ? "1" : "0");
						outBag.put("LIST", i, "PROXY_KONU_D", peEntry.getOther().equals("Y") ? "1" : "0");
						outBag.put("LIST", i, "PROXY_ACIKLAMA", "");
						outBag.put("LIST", i, "PROXY_BAS_TARIH",
								peEntry.getStartDate() != null ? MKKDateTimeUtil.formatAsMKKDate(peEntry.getStartDate()) : "");
						outBag.put("LIST", i, "PROXY_BIT_TARIH",
								peEntry.getEndDate() != null ? MKKDateTimeUtil.formatAsMKKDate(peEntry.getEndDate()) : "");
						outBag.put("LIST", i, "PROXY_REQ_OID", peEntry.getObjid());
					}
				}
				else {
					outBag.put("LIST", i, "PROXY_SICIL_NO", investor.getRegistryNo());
					outBag.put("LIST", i, "PROXY_UYE", peEntry.getMember().getMbrId());
					outBag.put("LIST", i, "PROXY_HESAP_NO", proxyAccNo);
					outBag.put("LIST", i, "PROXY_AD", investor.getFirstName());
					outBag.put("LIST", i, "PROXY_SOYAD", investor.getLastName());
					outBag.put("LIST", i, "PROXY_KONU_A", peEntry.getTrade().equals("Y") ? "1" : "0");
					outBag.put("LIST", i, "PROXY_KONU_H", peEntry.getAcc().equals("Y") ? "1" : "0");
					outBag.put("LIST", i, "PROXY_KONU_D", peEntry.getOther().equals("Y") ? "1" : "0");
					outBag.put("LIST", i, "PROXY_ACIKLAMA", peEntry.getDescription() != null ? peEntry.getDescription() : "");
					outBag.put("LIST", i, "PROXY_BAS_TARIH",
							peEntry.getStartDate() != null ? MKKDateTimeUtil.formatAsMKKDate(peEntry.getStartDate()) : "");
					outBag.put("LIST", i, "PROXY_BIT_TARIH",
							peEntry.getEndDate() != null ? MKKDateTimeUtil.formatAsMKKDate(peEntry.getEndDate()) : "");
					outBag.put("LIST", i, "PROXY_REQ_OID", peEntry.getObjid());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
}
