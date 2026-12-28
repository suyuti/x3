package tr.com.mkk.ksp.exchangeban;

import java.math.BigDecimal;
import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.ksp.instruction.orm.Balance;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.ExchangeBan)
public class IY21 {

	@MksService(serviceName = MksServiceEnum.IY21_BATCH_PROCESS)
	public SP processIY21Batch(SP spIn) throws KSPException {
		SP outSp = new SP();
		Session session = null;
		int orderSum = 0;
		try {

			String today = new MKKDateTime(true).toDateString();

			if (spIn.existsAndNotBlank("RUN_DATE"))
				today = new MKKDateTime(spIn.getAsString("RUN_DATE")).toDateString();

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select ins.memberByFromMbrIdOid,ins.isinsMicOid,ins.accountByFromCsdAccIdOid,ins.addDefCodeOid,sum(ins.remainder), " +
							"insCode.instCode from Instruction ins , SecAdditionalDef ektanim ,InstructionCode insCode " +
							"where ins.vlEndDate =to_date(:instDate,'YYYYMMDD') " +
							"	and ins.addDefCodeOid != ektanim.objid " +
							"	and ektanim.addDefCode =:addDefCode " +
							"	and ins.instCodeOid=insCode.objid " +
							"	and insCode.instCode in(:insCode1,:insCode3) " +
							"	and ins.instStat in (:instStat1,:instStat2)" +
							"	group by ins.memberByFromMbrIdOid,ins.isinsMicOid,ins.accountByFromCsdAccIdOid,ins.addDefCodeOid, insCode.instCode ");

			query.setParameter("instDate", today);
			query.setParameter("addDefCode", KSPConstants.EK_TANIM_ACIK);
			query.setParameter("insCode1", KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
			query.setParameter("insCode3", KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
			query.setParameter("instStat1", KSPConstants.BAKIYE_HAZIR);
			query.setParameter("instStat2", KSPConstants.BAKIYE_BEKLEYEN);

			Iterator iter = query.iterate();
			while (iter.hasNext()) {
				orderSum++;
				Object[] insArray = (Object[]) iter.next();
				SP balSp = new SP();
				balSp.setServiceName(MksServiceEnum.EXCHANGEBAN_PROCESS_IY21_BALANCE);
				balSp.put("MEMBER_BY_FROM_MBR_ID_OID", (String) insArray[0]);
				balSp.put("ISINS_MIC_OID", (String) insArray[1]);
				balSp.put("FROM_CSD_ACC_ID_OID", (String) insArray[2]);
				balSp.put("ADD_DEF_CODE_OID", (String) insArray[3]);
				balSp.put("TOTAL_AMOUNT", ((BigDecimal) insArray[4]).toString());
				balSp.put("INST_CODE", (String) insArray[5]);
				balSp.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
				ServiceExecuter.executeInNewTx(balSp);
			}
		}
		catch (Exception e) {
			ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spIn, "1", new KSPException(e).getCode(), new KSPException(e).getMessage());
			outSp.put("RUN_DESC", "Hata olustu : " + e.getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return outSp;
	}

	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_PROCESS_IY21_BALANCE)
	public SP processIY21Balance(SP spIn) throws KSPException {
		SP outSp = new SP();
		Session session = null;
		String errorLog = "";
		try {
			String insMemberByFromMbrIdOid = spIn.getAsString("MEMBER_BY_FROM_MBR_ID_OID");
			String insIsinsMicOid = spIn.getAsString("ISINS_MIC_OID");
			String insAccountByFromCsdAccIdOid = spIn.getAsString("FROM_CSD_ACC_ID_OID");
			String insAddDefCodeOid = spIn.getAsString("ADD_DEF_CODE_OID");
			BigDecimal totalAmount = new BigDecimal(spIn.getAsString("TOTAL_AMOUNT"));
			String insCode = spIn.getAsString("INST_CODE");

			Iterator innerIt = null;
			session = HibernateUtil.getSession();
			Query balQuery = session.createQuery("select bal from Balance bal,SecAdditionalDef addDef,SubAccount subAcc " +
					" where bal.mbrIdOid =:mbrIdOid " +
					" and bal.isinMicOid =:isinMicOid " +
					" and bal.addDefCodeOid =addDef.objid " +
					" and addDef.addDefCode =:addDefCode " +
					" and bal.subAccountOid =subAcc.objid " +
					" and subAcc.subAccCode =:subAccCode " +
					" and bal.accountOid =:csdAccIdOid " +
					" and bal.balance > 0 " +
					" and bal.isLast =:isLast ");
			balQuery.setParameter("mbrIdOid", insMemberByFromMbrIdOid);
			balQuery.setParameter("isinMicOid", insIsinsMicOid);
			balQuery.setParameter("addDefCode", KSPConstants.EK_TANIM_ACIK);
			if (StringUtils.equals(insCode, KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI))
				balQuery.setParameter("subAccCode", KSPConstants.SERBEST);
			else if (StringUtils.equals(insCode, KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI))
				balQuery.setParameter("subAccCode", KSPConstants.BRUT);
			balQuery.setParameter("csdAccIdOid", insAccountByFromCsdAccIdOid);
			balQuery.setParameter("isLast", "E");
			innerIt = balQuery.iterate();

			while (innerIt.hasNext() && totalAmount.compareTo(new BigDecimal(0)) == 1) {
				Balance bal = (Balance) innerIt.next();
				BigDecimal currentAmount = bal.getBalance();

				if (totalAmount.compareTo(currentAmount) <= 0) { // BAKİYE
																	// MİKTARI
																	// TALIMATTAKİ
																	// MİKTARDAN
																	// B
					errorLog = totalAmount + " / " + currentAmount + " / " + bal.getAddDefCodeOid() + " / " + insAddDefCodeOid + " / "
							+ totalAmount.toString() + " / " + insMemberByFromMbrIdOid + " / " + bal.getAccountOid() + " / " + bal.getIsinMicOid()
							+ " / " + spIn.getAsString("MESSAGE_OID") + " / " + bal.getSubAccountOid();
					MkkLogger.log(MkkLevel.INFO, "IY21 Islenen :" + errorLog);
					ExchangeBanUtil.call_SECURITIES_MAKE_INSTRUCTION_TM50(bal.getAddDefCodeOid(), insAddDefCodeOid, totalAmount.toString(),
							insMemberByFromMbrIdOid, bal.getAccountOid(), bal.getIsinMicOid(), spIn.getAsString("MESSAGE_OID"),
							bal.getSubAccountOid(), true);
					break;
				}
				else {
					errorLog = totalAmount + " / " + currentAmount + " / " + bal.getAddDefCodeOid() + " / " + insAddDefCodeOid + " / "
							+ currentAmount.toString() + " / " + insMemberByFromMbrIdOid + " / " + bal.getAccountOid() + " / " + bal.getIsinMicOid()
							+ " / " + spIn.getAsString("MESSAGE_OID") + " / " + bal.getSubAccountOid();
					MkkLogger.log(MkkLevel.INFO, "IY21 Islenen :" + errorLog);
					ExchangeBanUtil.call_SECURITIES_MAKE_INSTRUCTION_TM50(bal.getAddDefCodeOid(), insAddDefCodeOid, currentAmount.toString(),
							insMemberByFromMbrIdOid, bal.getAccountOid(), bal.getIsinMicOid(), spIn.getAsString("MESSAGE_OID"),
							bal.getSubAccountOid(), true);
					totalAmount = totalAmount.subtract(currentAmount);
				}
				HibernateUtil.evict(bal);
			}
		}
		catch (Exception e) {
			ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spIn, "1", new KSPException(e).getCode(), new KSPException(e).getMessage());
			outSp.put("RUN_DESC", "Hata olustu : " + new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}

}