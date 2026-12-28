package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.JointReasonCode;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class TH136AU extends AuroraScreenUI implements ErrorConstants {

	/**
	 * SERVICE : ACCOUNT_TH136_GET_REASONCODE_LIST input : {REG_NO,TCKN,VKN}
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH136_GET_REASONCODE_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH136_GET_REASONCODE_LIST)
 public static CSBag getReasonCodeList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select j from JointReasonCode j");

			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				JointReasonCode j = (JointReasonCode) list.get(i);
				outBag.put("LIST", i, "REASONCODE", j.getReasonCode());
				outBag.put("LIST", i, "REASON", j.getReason());
				HibernateUtil.evict(j);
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
	 * SERVICE : ACCOUNT_TH136_GET_INVESTOR input : {REG_NO,TCKN,VKN}
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH136_GET_INVESTOR, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH136_GET_INVESTOR)
 public static CSBag getInvestor(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			int regNo = inBag.get("REG_NO").toInteger();

			StringBuilder strSql = new StringBuilder();
			strSql.append("select inv from Investor as inv where inv.registryNo =:registryNo ");

			Query<Investor> query = session.createQuery(strSql.toString());
			query.setParameter("registryNo", regNo);

			List<Investor> list = query.list();
			if (list.size() > 0) {
				Investor inv = list.get(0);
				outBag.put("MERNIS", inv.getMernis() != null ? inv.getMernis().toString() : "");
				outBag.put("REGNO", inv.getRegistryNo());
				outBag.put("VERGI_NO", inv.getTaxNo());
				outBag.put("ADI", inv.getFirstName());
				outBag.put("SOYADI", inv.getLastName());
				outBag.put("UNVAN", inv.getTitle());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service: ACCOUNT_TH136_CREATE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH136_CREATE)
 public static CSBag create(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		boolean rowSelected = false;
		int i = 0;
		try {

			String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			/** Yetki kontrolü yapılıyor */
			if (!AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMember, KSPConstants.HESAP, AccountConstants.PURPOSE_TH136_CREATE)
					.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode,
						"Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}

			SP messageSP = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_TH136_CREATE);
			boolean hasError = false;
			String message = "";
			for (i = 0; i < inBag.getSize("OTABLE"); ++i) {

				/** Geçerli satırlar için işlemler yapılıyor. */
				if (inBag.get("OTABLE", i, "SELECT").toString().equals("1")) {
					rowSelected = true;
					boolean rowSucceed = true;
					if ("".equals(inBag.get("OTABLE", i, "REASON").toString())) {
						message += String.valueOf(i + 1) + " neden kodlu işlemde hata : Neden Alanı Boş Olamaz! \n ";
						rowSelected = false;
					}
					if ("".equals(inBag.get("OTABLE", i, "REASONCODE").toString())) {
						message += String.valueOf(i + 1) + " neden kodlu işlemde hata : Neden Kodu Alanı Boş Olamaz! \n";
						rowSelected = false;
					}

					if (rowSelected) {
						/* mesajlaşma işlemi yapılıyor */
						SP sp = new SP();
						sp.put("SENDER", sender);
						sp.put("SENDERMEMBER", senderMember);
						sp.putAll(messageSP);

						sp.setServiceName(MksServiceEnum.ACCOUNT_TH136_CREATE);
						sp.put("NEDEN", inBag.get("OTABLE", i, "REASON").toString());
						sp.put("NEDENKODU", inBag.get("OTABLE", i, "REASONCODE").toString());
						sp.put("AD", inBag.get("AD").toString());
						sp.put("SOYAD", inBag.get("SOYAD").toString());
						sp.put("UNVAN", inBag.get("UNVAN").toString());
						sp.put("SICILNO", inBag.get("SICILNO").toString());
						sp.put("TCKN", inBag.get("TCKN").toString());
						sp.put("VKN", inBag.get("VKN").toString());
						sp.put("PROCESS_TYPE", inBag.get("TYPE").toString());
						boolean approved = true;
						try {
							SP processSP = ServiceExecuter.executeInNewTx(sp);

							SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMember, KSPConstants.HESAP,
									AccountConstants.PURPOSE_APPROVE_JOINT_DECL_ENTRY);
							if (!authBag.isEmpty()) {
								try {
									processSP.setServiceName(MksServiceEnum.ACCOUNT_APPROVE_JOINT_DECLARATION_ENTRIES);
									ServiceExecuter.executeInNewTx(processSP);
								}
								catch (Exception e) {
									MkkLogger.log(MkkLevel.WARN, String.valueOf(i + 1) + ". işlem onaylamada hata : " + e.getMessage() + " \n");
									approved = false;
								}
							}

						}
						catch (KSPException ke) {
							message += String.valueOf(i + 1) + " neden kodlu işlemde hata : " + ke.getMessage() + " \n";
							hasError = true;
							rowSucceed = false;
						}
						if (rowSucceed) {
							if (approved)
								message += String.valueOf(i + 1) + " neden kodlu işlem başarılı. \n";
							else
								message += String.valueOf(i + 1) + " neden kodlu işlem başarılı ancak onaylanamadı. \n";
						}
					}
					rowSelected = true;
				}
			}
			if (rowSelected) {
				if (hasError) {
					ExceptionHandler.throwCSException(message);
				}
				else {
					createScreenMessage(outBag, "İşleminiz " + messageSP.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir. \n" + message);
				}
			}
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");
		}
		catch (Exception cse) {
			if (cse instanceof CSException)
				ExceptionHandler.throwCSException(cse);
			else
				ExceptionHandler.throwCSException(String.valueOf(i + 1) + " neden kodlu işlemde hata :" + cse.getLocalizedMessage());
		}

		return outBag;
	}

}
