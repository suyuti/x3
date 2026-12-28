package tr.com.mkk.ksp.transfer;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.ksp.transfer.orm.SecAcceptancePolicy;

@Component(name = MksComponent.Transfer)
public class KT70 {
	/**
	 * serviceName : PARAMETER_MEMBER_STRATEGY_CSV
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.PARAMETER_MEMBER_STRATEGY_CSV)
	public SP processMessage_CHANGE_TRANS_STRATEGIES_CSV(SP orderSP) throws KSPException {

		SP orderResult = new SP();
		CsvReader csv = null;
		try {

			String csvString = orderSP.getAsString("CSV");
			int csvRowCount = CsvUtil.getCsvRowCount(csvString);
			csv = CsvReader.parse(csvString);

			if (StringUtils.isEmpty(csvString) || csv == null)
				throw new KSPException(ErrorConstants.KT101_errorCode, "");

			SP orderCountSP = new SP();
			orderCountSP.put("MESSAGE_OID", orderSP.getAsString("MESSAGE_OID"));
			orderCountSP.put("ORDER_COUNT", csvRowCount);
			orderCountSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT);
			ServiceExecuter.execute(orderCountSP);
			orderCountSP = null;

			if (orderSP.existsKey("CSV"))
				orderSP.remove("CSV");
			while (csv.readRecord()) {

				SP order = new SP();
				order.put(TransferConstants.MESSAGE_MESSAGE_ID, orderSP.getAsString("MESSAGE_ID"));
				order.put(TransferConstants.MESSAGE_MESSAGE_OID, orderSP.getAsString("MESSAGE_OID"));
				order.put(TransferConstants.MESSAGE_SENDER_MEMBER_CODE, orderSP.getAsString("SENDER_MEMBER"));
				order.put(TransferConstants.MESSAGE_TYPE_CODE, orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
				order.put(TransferConstants.MESSAGE_SENDER_USER_TYPE, orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
				order.put(TransferConstants.MESSAGE_SENDER_USER, orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
				order.put(TransferConstants.MESSAGE_PURPOSE, orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
				order.put(TransferConstants.MESSAGE_FUNCTION_OID, orderSP.getAsString(TransferConstants.MESSAGE_FUNCTION_OID));
				order.put(TransferConstants.MESSAGE_SENDER_REFERENCE, orderSP.getAsString(TransferConstants.MESSAGE_SENDER_REFERENCE));
				order.put("ORDER_NO", csv.get(0));
				order.put(TransferConstants.KT_STRATEGY_FROM_MEMBER_CODE, csv.get(1));
				order.put(TransferConstants.KT_STRATEGY_FOR_MEMBER_CODE, csv.get(2));
				order.put(TransferConstants.KT_STRATEGY_DOG_TRANSFER_POLICY, csv.get(3));

				if (csv.get(3).toString().equals("Y"))
					order.put(TransferConstants.KT_STRATEGY_DOG_TRANSFER_CONTROL_STRATEGY, csv.get(4));
				else
					order.put(TransferConstants.KT_STRATEGY_DOG_TRANSFER_CONTROL_STRATEGY, "2");

				order.put(TransferConstants.KT_STRATEGY_DOG_OP_LIMIT, "0");

				order.put(TransferConstants.KT_STRATEGY_KUO_TRANSFER_POLICY, csv.get(6));

				if (csv.get(6).toString().equals("Y"))
					order.put(TransferConstants.KT_STRATEGY_KUO_TRANSFER_CONTROL_STRATEGY, csv.get(7));
				else
					order.put(TransferConstants.KT_STRATEGY_KUO_TRANSFER_CONTROL_STRATEGY, "2");

				order.put(TransferConstants.KT_STRATEGY_NAMESURNAME_VISIBLE, csv.get(8));
				order.put(TransferConstants.KT_STRATEGY_MIX_TRANSFER_POLICY, csv.get(10));
				order.put("ORDER_INDEX", csv.get(0));
				order.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, TransferConstants.PROCESS_TO_END_FLAG_IS_TRUE);
				order.put(TransferConstants.KT_MSG_CHANNEL, TransferConstants.KT_CSV_MSG_CHANNEL);
				
				order.setServiceName(MksServiceEnum.PARAMETER_MEMBER_STRATEGY);

				order.put(TransferConstants.KT_MSG_CHANNEL, TransferConstants.KT_CSV_MSG_CHANNEL);
				order.put("CSV_ROW", csv.getRawRecord());
				order.put("FROM_CSV", true);

				ServiceExecuter.executeInQueue(order, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null)
				csv.close();
		}
		return orderResult;

	}

	/**
	 * serviceName : PARAMETER_MEMBER_STRATEGY
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.PARAMETER_MEMBER_STRATEGY)
	public SP memberStrategyInsert(SP spin) throws KSPException {
		Session session = null;
		SP tmpSP = new SP();
		try {
			session = HibernateUtil.getSession();
			SecAcceptancePolicy sapOpLimit = null;
			SecAcceptancePolicy sap = null;
			Date today = new MKKDateTime().getDateTime();

			String appliedMemberCode = spin.get("appliedMemberCode").toString();
			String applyingMemberCode = spin.get("applyingMemberCode").toString();

			SP privilage = new SP();
			privilage.put("USER_CODE", spin.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spin.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", spin.getAsString("PURPOSE"));
			privilage.put("MBR_ID", applyingMemberCode);

			try {
				TransferUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
			}
			catch (KSPException e) {
				if (e.getCode().equals(ErrorConstants.MY04_errorCode)) {
					throw new KSPException(ErrorConstants.KT128_errorCode,
					        "Kıymet transfer kabul politika değişikliği yapacak kullanıcının kabul politikası uygulacak üyede yetkisi olmalıdır.");
				}
			}
			
			if (applyingMemberCode.equals(appliedMemberCode))
				throw new KSPException(ErrorConstants.KT127_errorCode, "");

			if (spin.getAsString("MixedSecurityTransferAcceptenceStrategy").equals(KSPConstants.EVET)
			        && !(applyingMemberCode.equals(KSPConstants.TAKASBANK_CODE) || appliedMemberCode.equals(KSPConstants.TAKASBANK_CODE))) {

				throw new KSPException(ErrorConstants.KT135_errorCode, "Karma işlem tipi sadece Takasbank için kullanılabilir.");
			}

			if (!(spin.getAsString(TransferConstants.KT_STRATEGY_DOG_TRANSFER_CONTROL_STRATEGY).equals("1")
			        || spin.getAsString(TransferConstants.KT_STRATEGY_DOG_TRANSFER_CONTROL_STRATEGY).equals("2"))) {
				
				throw new KSPException(ErrorConstants.KT136_errorCode, "DOG Transfer Kontrol Stratejisi 1 veya 2 değerlerinden biri olmalıdır");
			}

			if (!(spin.getAsString(TransferConstants.KT_STRATEGY_KUO_TRANSFER_CONTROL_STRATEGY).equals("1")
			        || spin.getAsString(TransferConstants.KT_STRATEGY_KUO_TRANSFER_CONTROL_STRATEGY).equals("2"))) {

				throw new KSPException(ErrorConstants.KT137_errorCode, "KUO Transfer Kontrol Stratejisi 1 veya 2 değerlerinden biri olmalıdır");
			}
			
			// politika uygulayan üye için üye geçerlilik kontrolü yapılır
			SP receiverMemberValidSP = new SP();
			receiverMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			receiverMemberValidSP.put("MEMBER_ID", applyingMemberCode);
			receiverMemberValidSP.put("USER_TYPE", spin.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
			receiverMemberValidSP.put("MSG_TYPE", spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
			receiverMemberValidSP.put("MSG_FUNCTION", spin.getAsString(TransferConstants.MESSAGE_PURPOSE));
			receiverMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);

			ServiceExecuter.execute(receiverMemberValidSP);

			// Kabul politikalarından en az biri seçilmiş olmalıdır.
			if (spin.getAsString("MixedSecurityTransferAcceptenceStrategy").equals("N")
					&& spin.getAsString("CounterPartyApprovedSecurityTransferAcceptenceStrategy").equals("N")
			        && spin.getAsString("DirectSecurityTransferAcceptanceStrategy").equals("N")) {
				throw new KSPException(ErrorConstants.KT61_errorCode, "Transfer Politikalarına ilişkin hiçbir seçenek işaretlenmemiş");
			}
			
			boolean isMixedTransferChanged = spin.existsAndNotBlank("IS_MIXED_TRANSFER_CHANGED") ? spin.get("IS_MIXED_TRANSFER_CHANGED").toBoolean() : true;	
			
			// PRT-12049 Kabul Politikası Uygulanan Üye kodunun TVS olması
			// durumda,daha önceden işaretlenmişolan “Karma Transfer Yapabilir”
			// seçeneği değiştirilemez.Hata Kodu= “KT58”
			if (!applyingMemberCode.equals("TCMB") && appliedMemberCode.equals(KSPConstants.TAKASBANK_CODE) && isMixedTransferChanged) {
				if (spin.getAsString("MixedSecurityTransferAcceptenceStrategy").equals("N")) {
					throw new KSPException(ErrorConstants.KT58_errorCode, "");
				}
			}
			tmpSP.clear();
			tmpSP.put("MEMBER_ID", appliedMemberCode);
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);

			SP spAppliedMemberCode = ServiceExecuter.execute(tmpSP);

			if (!spAppliedMemberCode.existsKey("MBR_OID"))
				throw new KSPException(ErrorConstants.U052_errorCode, "Uygulanan üye tanımlı değil!");

			tmpSP.clear();
			tmpSP.put("MEMBER_ID", applyingMemberCode);
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);

			SP spApplyingMemberCode = ServiceExecuter.execute(tmpSP);

			// policy_change_dat kolonu eklendikten sonra güncelleme işlevi kalktı. her defada yeni bir kayıt atılacak
			if (!spApplyingMemberCode.existsKey("MBR_OID"))
				throw new KSPException(ErrorConstants.U001_errorCode, "Uygulayan üye tanımlı değil!");

			Query<SecAcceptancePolicy> query = session.createQuery("select sap from SecAcceptancePolicy as sap "
					+ " where sap.memberByForMbrIdOid = :memberByForMbrIdOid "
					+ " and sap.memberByMbrIdOid = :memberByMbrIdOid "
					+ " order by sap.policyChangeDate desc");

			query.setParameter("memberByForMbrIdOid", spAppliedMemberCode.getAsString("MBR_OID"));
			query.setParameter("memberByMbrIdOid", spApplyingMemberCode.getAsString("MBR_OID"));

			List<SecAcceptancePolicy> list = query.list();
			if (list.size() > 0) {
				sapOpLimit = list.get(0);

				if (!((sapOpLimit.getCaTransAccpt().equals(spin.get("CounterPartyApprovedSecurityTransferAcceptenceStrategy").toString())) &&
						(sapOpLimit.getDirectApproval().equals(spin.get("DirectSecurityTransferAcceptanceMethodCheckStrategy").toString())) &&
						(sapOpLimit.getDirectSecTrans().equals(spin.get("DirectSecurityTransferAcceptanceStrategy").toString())) &&
						(sapOpLimit.getInvVisible().equals(spin.get("DisplayMyCustomersNameInfoStrategy").toString())) &&
						(sapOpLimit.getKuoBorcKabul()
								.equals(spin.get("CounterPartyApprovedSecurityTransferAcceptanceMethodCheckStrategy").toString()))
						&&
						(sapOpLimit.getMixTransAccpt().equals(spin.get("MixedSecurityTransferAcceptenceStrategy").toString())))) {
					query = session.createQuery("select sap from SecAcceptancePolicy as sap "
							+ " where sap.memberByForMbrIdOid = :memberByForMbrIdOid "
							+ " and sap.memberByMbrIdOid = :memberByMbrIdOid " +
							"and trunc(sap.policyChangeDate) = to_date(:today, 'YYYYMMDD')");

					query.setParameter("memberByForMbrIdOid", spAppliedMemberCode.getAsString("MBR_OID"));
					query.setParameter("memberByMbrIdOid", spApplyingMemberCode.getAsString("MBR_OID"));
					query.setParameter("today", new MKKDateTime(true).toDateString());

					list = query.list();
					if (list.size() > 0)
						sap = list.get(0);
					else
						sap = new SecAcceptancePolicy();

					sap.setMemberByForMbrIdOid(spAppliedMemberCode.getAsString("MBR_OID"));
					sap.setMemberByMbrIdOid(spApplyingMemberCode.getAsString("MBR_OID"));
					sap.setCaTransAccpt(spin.get("CounterPartyApprovedSecurityTransferAcceptenceStrategy").toString());
					sap.setDirectSecTrans(spin.get("DirectSecurityTransferAcceptanceStrategy").toString());
					sap.setMixTransAccpt(spin.get("MixedSecurityTransferAcceptenceStrategy").toString());
					sap.setInvVisible(spin.get("DisplayMyCustomersNameInfoStrategy").toString());
					sap.setKuoBorcKabul(spin.get("CounterPartyApprovedSecurityTransferAcceptanceMethodCheckStrategy").toString());
					sap.setDirectApproval(spin.get("DirectSecurityTransferAcceptanceMethodCheckStrategy").toString());
					sap.setPolicyChangeDate(today);
					sap.setRecordStatus(KSPConstants.STATUS_ACTIVE);

					session.saveOrUpdate(sap);
				}

				session.update(sapOpLimit);
				session.flush();

				TransferUtil.call_NOTIFICATION(spin,
						"1",
				        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}

			if (spin.existsKey("FROM_CSV"))
				TransferUtil.createCSVLog(spin.getAsString("MESSAGE_OID"), spin.getAsString("ORDER_INDEX"), spin.getAsString("CSV_ROW"), ErrorConstants._0000_errorCode, false);
		}
		catch (Exception e) {
			if (spin.existsKey("FROM_CSV"))
				TransferUtil.createCSVLog(spin.getAsString("MESSAGE_OID"), spin.getAsString("ORDER_INDEX"), spin.getAsString("CSV_ROW"), ((KSPException) e).getCode(), true);

			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}