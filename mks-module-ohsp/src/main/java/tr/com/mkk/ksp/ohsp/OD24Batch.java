package tr.com.mkk.ksp.ohsp;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ohsp.internal.OhspConstants;
import tr.com.mkk.ksp.ohsp.internal.OhspUtil;
import tr.com.mkk.ksp.ohsp.orm.OhspContractMap;

@Component(name = MksComponent.OHSP)
public final class OD24Batch {

	@MksService(serviceName = MksServiceEnum.MKK_PROCESS_OD24_BATCH)
	public void processOD24Batch(SP spin) throws KSPException {
		Session session = null;
		int orderSum = 0;
		try {

			session = HibernateUtil.getSession();
			String optdOid = null;
			String opspOid = null;
			String serbOid = null;

			SP subAccountSp = new SP();
			subAccountSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			subAccountSp.put("subAccCode", KSPConstants.ODUNC_ALICI_HISSE_SENEDI_PIYASASI_ALT_HESABI);
			subAccountSp = ServiceExecuter.executeInNewTx(subAccountSp);
			optdOid = subAccountSp.getAsString("subAccOid");

			subAccountSp.clear();
			subAccountSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			subAccountSp.put("subAccCode", KSPConstants.ODUNC_HISSE_SENEDI_PIYASASI_ALT_HESABI);
			subAccountSp = ServiceExecuter.executeInNewTx(subAccountSp);
			opspOid = subAccountSp.getAsString("subAccOid");

			subAccountSp.clear();
			subAccountSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			subAccountSp.put("subAccCode", KSPConstants.SERBEST);
			subAccountSp = ServiceExecuter.executeInNewTx(subAccountSp);
			serbOid = subAccountSp.getAsString("subAccOid");

			String msgIdOid = spin.getAsString("MESSAGE_OID");

			SP balanceListOptd = OhspUtil.call_BALANCE_GET_SUBACCOUNT_BALANCES(optdOid, KSPConstants.ODUNC_ALICI_HISSE_SENEDI_PIYASASI_ALT_HESABI);

			String instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
			SP instruction = new SP();
			String instCodeOid = (OhspUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.ODUNC_HISSE_SENEDI_PIYASASI_ISLEM_BLOKAJ_IPTALI))
					.getAsString("MKK_INST_CODE_OID");

			SP currBalanceSPin;
			for (int i = 0; i < balanceListOptd.getSize("BALANCE"); i++) {
				orderSum++;
				instruction = new SP();
				instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				instruction.put("MKK_INST_ID", instId);
				instruction.put("MKK_INST_SEQ_NO", i + 1);
				instruction.put("MKK_INST_CODE_OID", instCodeOid);
				instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_ADD_DEF_CODE_OID", balanceListOptd.getAsString("BALANCE", i, "ADD_DEF_CODE_OID"));
				instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
				instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_AMOUNT", balanceListOptd.getAsString("BALANCE", i, "BALANCE"));
				instruction.put("MKK_INST_REMAINDER", balanceListOptd.getAsString("BALANCE", i, "BALANCE"));
				instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
				instruction.put("MKK_INST_PIECED", "N");
				instruction.put("MKK_INST_PRIORITY", 50);
				instruction.put("MKK_INST_CSD_PRIORITY", "1");
				instruction.put("MKK_INST_FROM_MEMBER_OID", balanceListOptd.getAsString("BALANCE", i, "MBR_ID_OID"));
				instruction.put("MKK_INST_TO_MEMBER_OID", balanceListOptd.getAsString("BALANCE", i, "MBR_ID_OID"));
				instruction.put("MKK_INST_FROM_ACC_OID", balanceListOptd.getAsString("BALANCE", i, "ACCOUNT_OID"));
				instruction.put("MKK_INST_TO_ACC_OID", balanceListOptd.getAsString("BALANCE", i, "ACCOUNT_OID"));
				instruction.put("MKK_INST_ISINMIC_OID", balanceListOptd.getAsString("BALANCE", i, "ISIN_MIC_OID"));
				instruction.put("MKK_INST_FROM_SUB_OID", optdOid);
				instruction.put("MKK_INST_TO_SUB_OID", serbOid);
				instruction.put("MKK_INST_MSG_ID_OID", msgIdOid);
				instruction.put("MKK_INST_MSG_SEQ_NO", i);

				ServiceExecuter.execute(instruction);

			}

			SP balOpspSP = OhspUtil.call_BALANCE_GET_SUBACCOUNT_BALANCES(opspOid, KSPConstants.ODUNC_HISSE_SENEDI_PIYASASI_ALT_HESABI);
			String balOid;
			String mbrIdOid;
			String csdAccIdOid;
			String isinMicOid;
			String addDefCodeOid;
			BigDecimal balance;
			HashMap balOpspMap = new HashMap();

			String key; // üye, hesap, isinmic bazında uniqueliği sağlayacak
						// balOpspMap keyi (csdAccIdOid üyeler için unique
						// olduğundan dolayı mbrIdOid keye dahil edilmeyebilir)
			SP opspMapSP; // üye, hesap, isinmic ve bakiye bilgilerini içerecek
							// balOpspMap entrysi

			for (int i = 0; i < balOpspSP.getSize("BALANCE"); i++) {
				balOid = balOpspSP.getAsString("BALANCE", i, "OID");
				mbrIdOid = balOpspSP.getAsString("BALANCE", i, "MBR_ID_OID");
				csdAccIdOid = balOpspSP.getAsString("BALANCE", i, "ACCOUNT_OID");
				isinMicOid = balOpspSP.getAsString("BALANCE", i, "ISIN_MIC_OID");
				addDefCodeOid = balOpspSP.getAsString("BALANCE", i, "ADD_DEF_CODE_OID"); // OPSP
																							// althesabındaki
																							// bakiyelerim
																							// ektanımı
																							// daima
																							// "A"
																							// olarak
																							// geliyor
				balance = balOpspSP.get("BALANCE", i, "BALANCE").toBigDecimal();

				opspMapSP = new SP();
				opspMapSP.put("OID", balOid);
				opspMapSP.put("MBR_ID_OID", mbrIdOid);
				opspMapSP.put("ACCOUNT_OID", csdAccIdOid);
				opspMapSP.put("ISIN_MIC_OID", isinMicOid);
				opspMapSP.put("ADD_DEF_CODE_OID", addDefCodeOid);

				key = csdAccIdOid + isinMicOid + addDefCodeOid;

				if (!balOpspMap.containsKey(key)) {
					opspMapSP.put("BALANCE", balance);
					balOpspMap.put(key, opspMapSP);
				}
				else {
					SP currentOpspMapSP = (SP) balOpspMap.get(key);
					BigDecimal currentBalance = currentOpspMapSP.get("BALANCE").toBigDecimal();
					balance = balance.add(currentBalance);
					currentOpspMapSP.put("BALANCE", balance);
				}
			}

			Query<?> query = session.createQuery("select sum(ot.amount) " +
					"from OhspContractMap oc,OhspTransactionMap ot " +
					"where oc.valueDate > to_date(:today,'YYYYMMDD') " +
					"and oc.contractStateCode =:contractStat " +
					"and ot.contractNoOid = oc.objid " +
					"and oc.lendMbrCodeOid = :lendMbrIdOid " +
					"and oc.lendAccountNoOid = :lendCsdAccIdOid " +
					"and ot.addDefCodeOid = :addDefCodeOid " +
					"and ot.isinMicOid = :isinMicOid ");

			query.setParameter("today", new MKKDateTime(true).toDateString());
			query.setParameter("contractStat", OhspConstants.OHSP_CONTRACT_STATE_OPEN);

			Iterator balOpspMapIt = balOpspMap.values().iterator();
			SP balOpspMapSP;
			List list;
			BigDecimal balanceAmount;
			BigDecimal totalTransAmount;
			String lenderMbrIdOid;
			String lenderAccIdOid;
			String contIsinMicOid;
			int instSeqNo = 0;

			while (balOpspMapIt.hasNext()) {
				orderSum++;
				balOpspMapSP = (SP) balOpspMapIt.next();

				balOid = balOpspMapSP.getAsString("OID");
				lenderMbrIdOid = balOpspMapSP.getAsString("MBR_ID_OID");
				lenderAccIdOid = balOpspMapSP.getAsString("ACCOUNT_OID");
				contIsinMicOid = balOpspMapSP.getAsString("ISIN_MIC_OID");
				addDefCodeOid = balOpspMapSP.getAsString("ADD_DEF_CODE_OID");
				balanceAmount = balOpspMapSP.get("BALANCE").toBigDecimal();

				query.setParameter("lendMbrIdOid", lenderMbrIdOid);
				query.setParameter("lendCsdAccIdOid", lenderAccIdOid);
				query.setParameter("isinMicOid", contIsinMicOid);
				query.setParameter("addDefCodeOid", addDefCodeOid);

				list = query.list();

				if (list.size() == 1) {
					if (list.get(0) != null)
						totalTransAmount = (BigDecimal) list.get(0);
					else
						totalTransAmount = new BigDecimal("0");
				}
				else
					totalTransAmount = new BigDecimal("0");

				BigDecimal diffAmount = balanceAmount.subtract(totalTransAmount);

				if (diffAmount.compareTo(new BigDecimal("0")) > 0) {

					instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
					instruction = new SP();
					instCodeOid = (OhspUtil
							.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.ODUNC_HISSE_SENEDI_PIYASASI_ISLEM_BLOKAJ_IPTALI))
									.getAsString("MKK_INST_CODE_OID");

					instruction = new SP();
					instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					instruction.put("MKK_INST_ID", instId);
					instruction.put("MKK_INST_SEQ_NO", instSeqNo + 1);
					instruction.put("MKK_INST_CODE_OID", instCodeOid);
					instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
					instruction.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
					instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
					instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
					instruction.put("MKK_INST_AMOUNT", diffAmount);
					instruction.put("MKK_INST_REMAINDER", diffAmount);
					instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
					instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
					instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
					instruction.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
					instruction.put("MKK_INST_PIECED", "N");
					instruction.put("MKK_INST_PRIORITY", 50);
					instruction.put("MKK_INST_CSD_PRIORITY", "1");
					instruction.put("MKK_INST_FROM_MEMBER_OID", lenderMbrIdOid);
					instruction.put("MKK_INST_TO_MEMBER_OID", lenderMbrIdOid);
					instruction.put("MKK_INST_FROM_ACC_OID", lenderAccIdOid);
					instruction.put("MKK_INST_TO_ACC_OID", lenderAccIdOid);
					instruction.put("MKK_INST_ISINMIC_OID", contIsinMicOid);
					instruction.put("MKK_INST_FROM_SUB_OID", opspOid);
					instruction.put("MKK_INST_TO_SUB_OID", serbOid);
					instruction.put("MKK_INST_MSG_ID_OID", msgIdOid);
					instruction.put("MKK_INST_MSG_SEQ_NO", instSeqNo);

					ServiceExecuter.execute(instruction);
					instSeqNo++;

				}
			}

			query = session.createQuery("select oc " +
					"from OhspContractMap oc " +
					"where oc.valueDate > oc.contractDate " +
					"and oc.valueDate <= :today " +
					"and oc.realztnMsgIdOid is null");

			query.setParameter("today", new MKKDateTime(true).getTime());
			Iterator ocIt = query.iterate();

			while (ocIt.hasNext()) {
				orderSum++;
				OhspContractMap ocm = (OhspContractMap) ocIt.next();
				ocm.setContractStateCode(OhspConstants.OHSP_CONTRACT_STATE_CANCEL);
				session.update(ocm);
				session.flush();
				HibernateUtil.evict(ocm);
			}

		}
		catch (KSPException e) {
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}

	}

}