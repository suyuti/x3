/*
 * Created on 26.Oca.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOR_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REMAINDER;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.IsinTransactionFactorModel;
import tr.com.mkk.ksp.instruction.orm.DorAccInstructions;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.instruction.orm.InstructionLog;
import tr.com.mkk.ksp.instruction.orm.Transaction;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinTransactionFactor;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
/**
 * Talimat İle İlgili Gerekli İşlemler İçin Yazılmış Bir Sınıftır.
 * 
 * @author gerdogdu To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Instruction)
public class InstructionUtil implements KSPConstants {

	/**
	 * MKK_INST_FIND_INSTRUCTION Takas Amaçlı Virman Blokaj Çözme Talimatı,Takas Amaçlı Virman Blokaj Koyma Talimatı, Takas Amaçlı Alacak Aktarım Talimatı,Aracı Kurum TakasBanka Borçlu Talimatları
	 * 
	 * @author gerdogdu
	 * @param Takas Tarihi,Aracı Kurum Kodu,MIC Kodu,ISIN Kodu,Ek Tanım Kodu,Talimat Kodu
	 * @return Talimat Listesi
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INSTRUCTION)
	public SP findInstruction(SP inSp) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;

			// inSp Related Information
			String date = inSp.getAsString("MKK_INST_DATE");
			String mbrIdOid = inSp.getAsString("MKK_INST_MBR_ID_OID");
			String isinMicOid = inSp.getAsString("MKK_INST_ISIN_MIC_OID");
			String instCode = inSp.getAsString("MKK_RT_INST_CODE");
			String addDefCodeOid = inSp.getAsString("MKK_INST_ADD_DEF_CODE_OID");

			SP tempSp = new SP();
			tempSp.put("MKK_INST_CODE", instCode);

			tempSp = findInstructionCode(tempSp);
			String instCodeOid = tempSp.get("MKK_INST_CODE_OID").toString();

			query = session.createQuery("select ins.objid from Instruction ins where ins.vlEndDate =to_date(:instDate,'YYYYMMDD') and " +
					"(ins.memberByFromMbrIdOid =:memberIdOid or ins.memberByToMbrIdOid =:memberIdOid)  and ins.isinsMicOid=:isinsMicOid and ins.addDefCodeOid=:addDefCodeOid "
					+
					"and ins.instCodeOid=:instCodeOid and (ins.instStat=:instStat1 or ins.instStat=:instStat2)");

			query.setParameter("instDate", date);
			query.setParameter("memberIdOid", mbrIdOid);
			query.setParameter("isinsMicOid", isinMicOid);
			query.setParameter("addDefCodeOid", addDefCodeOid);
			query.setParameter("instCodeOid", instCodeOid);
			query.setParameter("instStat1", KSPConstants.BEKLEYEN);
			query.setParameter("instStat2", "BB");

			iterator = query.iterate();
			int i = 0;
			while (iterator.hasNext()) {
				outSp.put("INST_TABLE", i, "INST_OID", iterator.next().toString());
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return outSp;
	}// end of method

	/**
	 * MKK_INST_FIND_INSTRUCTION_BY_TRANS_DATE Verilen bir tarihte, bir hesap icin hareketi gerceklesmis belli bir tipteki talimatları Vermek İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_TRANS_DATE)
	public SP findInstructionsByTransDate(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			String transDate = inSp.getAsString("TRANS_DATE");
			String accOid = inSp.getAsString("ACC_OID");
			String instCodeOid = inSp.getAsString("INST_CODE_OID");

			String queryStr = "select I from Instruction as I where I.instCodeOid=:instCodeOid and " +
					"I.accountByFromCsdAccIdOid = :accOid and exists " +
					"(select t.objid from Transaction as t " +
					"where t.instruction.objid=I.objid and " +
					"t.transactionDate=to_date(:transDate,'yyyymmdd'))";

			Query<?> query = session.createQuery(queryStr);
			query.setParameter("accOid", accOid);
			query.setParameter("transDate", transDate);
			query.setParameter("instCodeOid", instCodeOid);
			List list = query.list();
			int listSize = list.size();
			for (int i = 0; i < listSize; i++) {
				Instruction inst = (Instruction) list.get(i);
				String addDefCodeOid = inst.getAddDefCodeOid();
				outSp.put("LIST", i, "OID", inst.getObjid());
				outSp.put("LIST", i, "ISIN_MIC_OID", inst.getIsinsMicOid());
				outSp.put("LIST", i, "ADD_DEF_CODE_OID", addDefCodeOid);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}

	/**
	 * MKK_INST_FIND_TRANSACTION_BY_TRANS_DATE
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_TRANSACTION_BY_TRANS_DATE)
	public SP findTransactionsByTransDate(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			String transDate = inSp.getAsString("TRANS_DATE");
			String accOid = inSp.getAsString("ACC_OID");
			String instCodeOid = inSp.getAsString("INST_CODE_OID");

			String queryStr = "select T,I from Transaction as T, Instruction as I " +
					"where T.transactionDate=to_date(:transDate,'yyyymmdd') " +
					"and T.instruction.objid=I.objid " +
					"and I.accountByFromCsdAccIdOid=:accOid " +
					"and I.instCodeOid=:instCodeOid";

			Query<?> query = session.createQuery(queryStr);
			query.setParameter("accOid", accOid);
			query.setParameter("transDate", transDate);
			query.setParameter("instCodeOid", instCodeOid);
			List list = query.list();
			int listSize = list.size();
			for (int i = 0; i < listSize; i++) {
				Object obj[] = (Object[]) list.get(i);
				Transaction trans = (Transaction) obj[0];
				Instruction inst = (Instruction) obj[1];
				String addDefCodeOid = inst.getAddDefCodeOid();
				outSp.put("LIST", i, "OID", trans.getObjid());
				outSp.put("LIST", i, "ISIN_MIC_OID", inst.getIsinsMicOid());
				outSp.put("LIST", i, "ADD_DEF_CODE_OID", addDefCodeOid);
				outSp.put("LIST", i, "AMOUNT", trans.getAmount());

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}

	/**
	 * MKK_INST_FIND_INSTRUCTION_WITH_STAT Takas Amaçlı Virman Blokaj Çözme Talimatı,Takas Amaçlı Virman Blokaj Koyma Talimatı, Takas Amaçlı Alacak Aktarım Talimatı,Aracı Kurum TakasBanka Borçlu
	 * Talimatları
	 * 
	 * @author gerdogdu
	 * @param Takas Tarihi,Aracı Kurum Kodu,MIC Kodu,ISIN Kodu,Ek Tanım Kodu,Talimat Kodu
	 * @return Talimat Listesi
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INSTRUCTION_WITH_STAT)
	public SP findInstructionWithStat(SP inSp) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;

			String date = inSp.get("MKK_INST_DATE").toString();
			String mbrIdOid = inSp.get("MKK_INST_MBR_ID_OID").toString();
			String isinMicOid = inSp.get("MKK_INST_ISIN_MIC_OID").toString();
			String addDefCodeOid = inSp.get("MKK_INST_ADD_DEF_CODE_OID").toString();
			String accOid = inSp.get("MKK_INST_ACC_OID").toString();
			String instStat = inSp.get("MKK_INST_STAT").toString();
			String instCodeOid = inSp.existsKey("MKK_INST_CODE_OID") ? inSp.get("MKK_INST_CODE_OID").toString() : "";
			String trnsType = inSp.existsKey("TRANSACTION_TYPE") ? inSp.get("TRANSACTION_TYPE").toString() : "ALL";

			String sqlStr = " select ins.objid from Instruction ins " +
					" where ins.vlEndDate >=to_date(:instDate,'YYYYMMDD') " +
					" and ins.vlStartDate <=to_date(:instDate,'YYYYMMDD') ";

			if (trnsType.equals("ALL")) {
				sqlStr += " and (ins.memberByFromMbrIdOid =:memberIdOid or ins.memberByToMbrIdOid =:memberIdOid) " +
						" and (ins.accountByFromCsdAccIdOid=:accountOid or ins.accountByToCsdAccIdOid=:accountOid) ";
			}
			else if (trnsType.equals("FROM")) {
				sqlStr += " and ins.memberByFromMbrIdOid =:memberIdOid " +
						" and ins.accountByFromCsdAccIdOid=:accountOid  ";
			}
			else if (trnsType.equals("TO")) {
				sqlStr += " and ins.memberByToMbrIdOid =:memberIdOid " +
						" and ins.accountByToCsdAccIdOid=:accountOid ";
			}
			if (!"".equals(addDefCodeOid))
				sqlStr += " and ins.addDefCodeOid=:addDefCodeOid ";
			sqlStr += "and ins.isinsMicOid=:isinsMicOid and ins.instCodeOid like :instCodeOid and ins.instStat=:instStat ";

			query = session.createQuery(sqlStr);

			query.setParameter("instDate", date);
			query.setParameter("memberIdOid", mbrIdOid);
			query.setParameter("isinsMicOid", isinMicOid);
			if (!"".equals(addDefCodeOid))
				query.setParameter("addDefCodeOid", addDefCodeOid);
			query.setParameter("instCodeOid", instCodeOid + "%");
			query.setParameter("accountOid", accOid);
			query.setParameter("instStat", instStat);

			iterator = query.iterate();
			int i = 0;
			while (iterator.hasNext()) {
				outSp.put("INST_TABLE", i, "INST_OID", iterator.next().toString());
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return outSp;
	}// end of method

	/**
	 * MKK_INST_FIND_INST_CODE Talimat Kodu Alarak Bu Koda Ait Talimat Kodu Objesini Verir.
	 * 
	 * @author gerdogdu
	 * @param Talimat Kodu
	 * @return instructionCode
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INST_CODE)
	public static SP findInstructionCode(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			String instCode = null;
			String instCodeOid = null;
			if (inSp.existsKey("MKK_INST_CODE")) {
				instCode = inSp.getAsString("MKK_INST_CODE");

				InstructionCode instructionCode = new InstructionCodeModel().findByInstCode(instCode);
				if (instructionCode != null)
					outSp.put("MKK_INST_CODE_OID", instructionCode.getObjid());
				else
					throw new KSPException(ErrorConstants.TM260_errorCode, "Böyle Bir Talimat Kodu Bulunamadı");
			}
			else if (inSp.existsKey("MKK_INST_CODE_OID")) {
				instCodeOid = inSp.getAsString("MKK_INST_CODE_OID");

				InstructionCode instructionCode = CacheHelper.getCacheByOid(instCodeOid, InstructionCode.class);
				if (instructionCode != null) {
					outSp.put("INST_CODE", instructionCode.getInstCode());
					outSp.put("INST_CODE_DESC", instructionCode.getInstCodeDesc());
				}
				else
					throw new KSPException(ErrorConstants.TM260_errorCode, "Böyle Bir Talimat Kodu Bulunamadı");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}// end of method findInstructionCode

	/**
	 * MKK_INST_FIND_INSTRUCTION_BY_ID İlgili Talimat_Id ve Talimat_Tarihi İle İlgili Talimatları Döner.
	 * 
	 * @author gerdogdu
	 * @param instId,instDate
	 * @return instruction
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_ID)
	public SP findInstructionById(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();

		try {
			session = HibernateUtil.getSession();

			long instId = inSp.get("MKK_INST_ID").toLong();
			String instDate = inSp.get("MKK_INST_DATE").toString();

			Query<String> query = session.createQuery(
					"select ins.objid from Instruction ins where ins.instId = :instId and ins.instDate = to_date(:instDate,'YYYYMMDD') order by ins.instSeqNo asc");
			query.setParameter("instId", instId);
			query.setParameter("instDate", instDate);

			List<String> list = query.list();
			if (!list.isEmpty()) {
				for (int i = 0; i < list.size(); i++) {
					outSp.put("INST_TABLE", i, "INST_OID", list.get(i).toString());
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return outSp;

	}// end of method

	/**
	 * MKK_INST_FIND_INSTRUCTION_BY_MEMBER Verilen Üyeye Ait Talimat Olup Olmadığını Sorgular
	 * 
	 * @author gerdogdu
	 * @param Member
	 * @return boolean
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MEMBER)
	public SP findInstructionByMember(SP inSp) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		SP outSp = new SP();
		try {
			Query<?> query = null;
			session = HibernateUtil.getSession();

			String memberOid = inSp.get("MKK_INST_MEMBER_OID").toString();

			query = session.createQuery("select ins from Instruction ins where ins.memberByFromMbrIdOid =:fromMemberOid or " +
					"ins.memberByToMbrIdOid =:toMemberOid");
			query.setParameter("fromMemberOid", memberOid);
			query.setParameter("toMemberOid", memberOid);

			iterator = query.iterate();
			if (iterator.hasNext()) {
				outSp.put("MKK_INST_EXIST", true);
			}
			else
				outSp.put("MKK_INST_EXIST", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return outSp;
	} // end of Method

	/**
	 * MKK_INST_FIND_INSTRUCTION_BY_MSGOID Bir Mesaj İçersindeki Verilen Emirde Oluşturulmuş Talimatları Döner.
	 * 
	 * @author gerdogdu
	 * @param String msgOid,BigDecimal seqNo
	 * @return Instruction
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID)
	public SP findInstructionByMsgOid(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<Instruction> query = null;

			String msgOid = inSp.get("MKK_INST_MSG_OID").toString();
			BigDecimal seqNo = new BigDecimal(inSp.get("MKK_INST_SEQ_NO").toString());

			query = session.createQuery("select ins from Instruction ins where ins.msgIdOid =:msgIdOid and ins.msgSeqNo=:msgSeqNo");
			query.setParameter("msgIdOid", msgOid);
			query.setParameter("msgSeqNo", seqNo);

			List<Instruction> instList = query.list();
			for (int i = 0; i < instList.size(); i++) {
				Instruction instruction = instList.get(i);
				outSp.put("INST_TABLE", i, "INST_OID", instruction.getObjid());
				outSp.put("INST_TABLE", i, "INST_STAT", instruction.getInstStat());
				outSp.put("INST_TABLE", i, "INST_REMAINDER", instruction.getRemainder().toString());
				outSp.put("INST_TABLE", i, "INST_CODE_OID", instruction.getInstCodeOid());
				outSp.put("INST_TABLE", i, "INST_ID", Long.toString(instruction.getInstId()));
				outSp.put("INST_TABLE", i, "INST_AMOUNT", instruction.getAmount().toString());
				outSp.put("INST_TABLE", i, "INST_TO_ACC_OID",
						(instruction.getAccountByToCsdAccIdOid() != null) ? instruction.getAccountByToCsdAccIdOid() : "");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}// end of method

	/**
	 * FIND_INSTRUCTION_CODE_BY_MSG_OID Bir Mesaj İçersindeki Verilen Emirde Oluşturulmuş Talimatları Döner.
	 * 
	 * @author gerdogdu
	 * @param String msgOid,BigDecimal seqNo
	 * @return Instruction
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.FIND_INSTRUCTION_CODE_BY_MSG_OID)
	public SP findInstructionCodeByMsgOid(SP inSp) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;

			String msgOid = inSp.get("MSG_ID_OID").toString();
			BigDecimal seqNo = new BigDecimal(inSp.get("MSG_SEQ_NO").toString());

			query = session.createQuery("select ic.instCode from Instruction ins, InstructionCode ic where " +
					"ins.instCodeOid=ic.objid and " +
					"ins.msgIdOid =:msgIdOid and ins.msgSeqNo=:msgSeqNo");
			query.setParameter("msgIdOid", msgOid);
			query.setParameter("msgSeqNo", seqNo);

			List list = query.list();
			if (!list.isEmpty()) {
				Object row = (Object) list.get(0);
				outSp.put("INST_CODE", row.toString());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}

		return outSp;
	}// end of method

	/**
	 * <b>Servis adi: </b> INSTRUCTION_ACCOUNT_HAS_ANY_TRANSACTION TRANSACTIONS tablosunda belirtilen tarih icin ilgili kaydin olup olmadigini sorgular. <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>MKK_INST_ACC_OID
	 * <li>MBR_ID_OID
	 * <li>VL_END_DATE
	 * </ul>
	 * <br>
	 * <b>Output:</b>MKK_INST_EXIST (<tt>true|false</tt>)
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_ACCOUNT_HAS_ANY_TRANSACTION)
	public SP accountHasAnyTransaction(SP inSp) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		SP outSp = new SP();
		boolean instExists = false;
		try {
			String accountOid = inSp.getAsString("MKK_INST_ACC_OID");
			String mbrIdOid = inSp.getAsString("MBR_ID_OID");
			String vlEndDate = inSp.getAsString("VL_END_DATE");
			StringBuilder hql = new StringBuilder("select transaction from Transaction transaction ");
			hql.append("where transaction.accountByCdsAccIdOid = :fromAccount and rownum = 1 ");
			hql.append(" and transaction.transactionDate = to_date(:transactionDate, 'YYYYMMDD') ");
			hql.append(" and transaction.memberByFromMbrIdOid = :fromMember ");
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(hql.toString());
			query.setParameter("fromAccount", accountOid);
			query.setParameter("transactionDate", vlEndDate);
			query.setParameter("fromMember", mbrIdOid);
			iterator = query.iterate();
			if (iterator.hasNext())
				instExists = true;
			else
				instExists = false;
			if (!instExists) {
				hql = new StringBuilder("select transaction from Transaction transaction ");
				hql.append("where transaction.accountByToCsdAccOid = :toAccount and rownum = 1 ");
				hql.append(" and transaction.transactionDate = to_date(:transactionDate, 'YYYYMMDD') ");
				hql.append(" and transaction.memberByToMbrIdOid = :toMember ");
				query = session.createQuery(hql.toString());
				query.setParameter("toAccount", accountOid);
				query.setParameter("transactionDate", vlEndDate);
				query.setParameter("toMember", mbrIdOid);
				iterator = query.iterate();
				instExists = iterator.hasNext() ? true : false;
			}
			outSp.put("MKK_INST_EXIST", instExists);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return outSp;
	}

	/**
	 * MKK_INST_IS_ACC_ALIVE_IN_INST
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_IS_ACC_ALIVE_IN_INST)
	public SP isAccountAliveInInstruction(SP inSp) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		SP outSp = new SP();
		try {
			String today = new MKKDateTime(true).toDateString();
			String now = new MKKDateTime(false).toTimeString();

			session = HibernateUtil.getSession();
			Query<?> query = null;

			String accountOid = inSp.get("MKK_INST_ACC_OID").toString();

			query = session.createQuery("select ins from Instruction ins where " +
					" (ins.accountByFromCsdAccIdOid=:accountOid or ins.accountByToCsdAccIdOid=:accountOid) and " +
					" ins.remainder > 0 and " +
					" (ins.instStat not in('IT','IK') ) and " +
					" (ins.vlEndDate > to_date(:vlEndDate, 'YYYYMMDD') or (ins.vlEndDate = to_date(:vlEndDate, 'YYYYMMDD') and ins.vlEndTime >= :vlEndTime))");

			query.setParameter("accountOid", accountOid);
			query.setParameter("vlEndDate", today);
			query.setParameter("vlEndTime", now);

			iterator = query.iterate();
			if (iterator.hasNext())
				outSp.put("MKK_INST_EXIST", true);
			else
				outSp.put("MKK_INST_EXIST", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}

		return outSp;

	}// end of method

	/**
	 * MKK_INST_IS_SUB_ACC_ALIVE_IN_INST
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_IS_SUB_ACC_ALIVE_IN_INST)
	public SP isSubAccountAliveInInstruction(SP inSp) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;

			String subAccountOid = inSp.get("MKK_INST_SUB_ACC_OID").toString();

			query = session.createQuery("select ins from Instruction ins where " +
					" ins.subAccountByFromSubAccCodeOid = :subAccountOid or " +
					" ins.subAccountByToSubAccCodeOid = :subAccountOid");

			query.setParameter("subAccountOid", subAccountOid);

			iterator = query.iterate();
			if (iterator.hasNext())
				outSp.put("MKK_INST_EXIST", true);
			else
				outSp.put("MKK_INST_EXIST", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}

		return outSp;

	}// end of method

	/**
	 * MKK_INST_FIND_INSTRUCTION_BY_IDSEQ Given InstructionId and InstructionSeqNo, and return related Instruction
	 * 
	 * @author gerdogdu
	 * @param instructionId,instSeqNo
	 * @return instruction
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_IDSEQ)
	public static SP findInstructionByIdAndSeq(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();

		try {
			session = HibernateUtil.getSession();
			Query<Object[]> query = null;

			Long instId = inSp.get("MKK_INST_ID").toLong();
			Long seqNo = inSp.get("MKK_INST_SEQ_NO").toLong();

			query = session.createQuery(
					"select ins.objid,ins.instStat,ins.remainder,ins.subAccountByFromSubAccCodeOid,ins.instCodeOid from Instruction ins where ins.instId =:instId and ins.instSeqNo =:seqNo");
			query.setParameter("instId", instId);
			query.setParameter("seqNo", seqNo);

			List<Object[]> list = query.list();
			Object[] temp = null;
			if (!list.isEmpty()) {
				temp = list.get(0);
			}

			if (temp != null) {
				outSp.put("MKK_INST_OID", temp[0].toString());
				outSp.put("MKK_INST_STAT", temp[1].toString());
				outSp.put("MKK_INST_REMAINDER", temp[2].toString());
				outSp.put("MKK_INST_FROM_SUB_OID", temp[3].toString());
				outSp.put("MKK_INST_CODE_OID", temp[4].toString());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}// end of method

	/**
	 * Return the Maximum Seq No related with Instruction
	 * 
	 * @author gerdogdu
	 * @param instructionOid
	 * @return
	 * @throws Exception
	 */
	public static int findInstructionMaxSeq(long instId) throws KSPException {
		Session session = null;
		Iterator iterator = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;

			query = session.createQuery("select max(ins.instSeqNo) from Instruction ins where ins.instId =:instId");
			query.setParameter("instId", instId);

			iterator = query.iterate();
			if (iterator.hasNext())
				return Integer.parseInt(String.valueOf(iterator.next()));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return -1;
	}// end of method

	/**
	 * MKK_INST_FIND_INSTRUCTION_BY_MSG_AND_INSTCODE Return the Maximum Seq No related with Instruction
	 * 
	 * @author gerdogdu
	 * @param instructionOid
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSG_AND_INSTCODE)
	public SP findInstructionByMsgAndInstCode(SP inSp) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;

			String msgIdOid = inSp.get("MKK_INST_MSG_ID_OID").toString();
			String instCodeOid = inSp.get("MKK_INST_CODE_OID").toString();

			query = session.createQuery("select ins.objid from Instruction ins where ins.msgIdOid =:msgIdOid and ins.instCodeOid=:instCodeOid");
			query.setParameter("msgIdOid", msgIdOid);
			query.setParameter("instCodeOid", instCodeOid);

			iterator = query.iterate();
			int i = 0;
			while (iterator.hasNext()) {
				outSp.put("INST_TABLE", i, "INST_OID", iterator.next().toString());
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return outSp;
	}// end of method

	/**
	 * MKK_INST_FIND_INSTRUCTION_BY_MSG_ID Return the Maximum Seq No related with Instruction
	 * 
	 * @author gerdogdu
	 * @param instructionOid
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSG_ID)
	public SP findInstructionByMsgId(SP inSp) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		SP outSp = new SP();

		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			String msgIdOid = "";

			if (inSp.existsKey("MKK_INST_MSG_ID_OID")) {
				msgIdOid = inSp.get("MKK_INST_MSG_ID_OID").toString();
				query = session.createQuery("select ins.objid from Instruction ins where ins.msgIdOid =:msgIdOid");
			}
			else {
				msgIdOid = inSp.get("MKK_INST_REL_MSG_ID_OID").toString();
				query = session.createQuery("select ins.objid from Instruction ins where ins.relatedMessageIdOid =:msgIdOid");
			}

			query.setParameter("msgIdOid", msgIdOid);

			iterator = query.iterate();
			int i = 0;
			while (iterator.hasNext()) {
				outSp.put("INST_TABLE", i, "INST_OID", iterator.next().toString());
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return outSp;
	}// end of method

	/**
	 * MKK_INST_UPDATE_INST_STAT Talimatın Statusunu Güncellemek İçin Kullanılan Dışarıya Verilmiş Bir Servistir.
	 * 
	 * @author gerdogdu
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_UPDATE_INST_STAT)
	public SP updateInstStat(SP inSp) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String instOid = inSp.get("MKK_INST_OID").toString();
			String instStat = inSp.get("MKK_INST_STAT").toString();
			String messageOid = inSp.existsKey("PROCESS_MESSAGE_OID") ? inSp.getAsString("PROCESS_MESSAGE_OID") : null;
			String relatedMsgIdOid = null;
			if (inSp.existsKey("MKK_INST_REL_MSG_ID_OID"))
				relatedMsgIdOid = inSp.getAsString("MKK_INST_REL_MSG_ID_OID");

			Query<?> query = session.createQuery("select ins from Instruction ins where ins.objid =:objid");
			query.setParameter("objid", instOid);

			List<?> list = query.list();
			if (!list.isEmpty()) {
				Instruction inst = (Instruction) list.get(0);

				if (StringUtils.equals(KSPConstants.GERCEKLESTI, inst.getInstStat())) {
					MkkLogger.log(MkkLevel.WARN, "updateInstStat_INSTRUCTION_OID: " + inst.getObjid() + " OK durumunda olan talimat güncellenemez! ");
				}

				inst.setInstStatWithLog(messageOid != null ? messageOid : (relatedMsgIdOid != null ? relatedMsgIdOid : null), instStat);

				if (StringUtils.equals(instStat, KSPConstants.BAKIYE_HAZIR) || StringUtils.equals(instStat, KSPConstants.BEKLEYEN))
					inst.setProcessPackageOid(null);

				if (relatedMsgIdOid != null)
					inst.setRelatedMessageIdOid(relatedMsgIdOid);
				session.update(inst);
				session.flush();
			}
			else
				throw new KSPException(ErrorConstants.SYS0_errorCode, "Durum Kodu Değiştirilmek İstenen Talimat Sistemde Bulunamadı!.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}// end of method updateInstStat

	/**
	 * MKK_INST_FIND_INSTRUCTION_BY_ACCOUNT_OID Gönderilen Hesaba İlişkin Gerçekleşmemiş Talimatları Dönmek İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 * @author gerdogdu
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_ACCOUNT_OID)
	public SP findInstructionByAccountOid(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();

			String accountOid = inSp.get("ACC_OID").toString();
			Query<?> query = null;
			List list = null;
			Date date = new MKKDateTime(true).getTime();

			String sqlQuery = "select inst.objid from Instruction inst where inst.accountByFromCsdAccIdOid=:accountOid and (inst.instStat=:instStat1 or inst.instStat=:instStat2) ";
			if (inSp.existsKey("FROM_TH12")) {
				sqlQuery += " and inst.vlEndDate>=:today ";
			}
			query = session.createQuery(sqlQuery);
			query.setParameter("accountOid", accountOid);
			query.setParameter("instStat1", KSPConstants.BEKLEYEN);
			query.setParameter("instStat2", KSPConstants.BAKIYE_BEKLEYEN);
			if (inSp.existsKey("FROM_TH12"))
				query.setParameter("today", date);

			list = query.list();
			if (!list.isEmpty()) {
				for (int i = 0; i < list.size(); i++)
					outSp.put("INST_TABLE", i, "INST_OID", list.get(i).toString());
			} // end of if

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}// end of method

	/**
	 * MKK_INST_FIND_INST_BY_OID Oidsi Verilen Talimat Bilgilerini Dönmek İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INST_BY_OID)
	public SP findInstructionByOid(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			String instOid = inSp.getAsString("MKK_INST_OID");

			Query<?> query = session.createQuery("select i from Instruction i where i.objid=:objid");
			query.setParameter("objid", instOid);
			Instruction inst = (Instruction) query.list().get(0);

			outSp.put("RCV_MBR_OID", inst.getMemberByToMbrIdOid());
			outSp.put("RCV_ACC_OID", inst.getAccountByToCsdAccIdOid());
			outSp.put("RCV_SUBACC_OID", inst.getSubAccountByToSubAccCodeOid());
			outSp.put("FROM_MBR_OID", inst.getMemberByFromMbrIdOid());
			outSp.put("FROM_ACC_OID", inst.getAccountByFromCsdAccIdOid());
			outSp.put("FROM_SUBACC_OID", inst.getSubAccountByFromSubAccCodeOid());
			outSp.put("INST_CODE_OID", inst.getInstCodeOid());
			outSp.put("INST_STAT", inst.getInstStat());
			outSp.put("AMOUNT", inst.getAmount().toString());
			outSp.put("REMAINDER", inst.getRemainder().toString());
			outSp.put("ISIN_MIC_OID", inst.getIsinsMicOid());
			outSp.put("ADD_DEF_CODE_OID", inst.getAddDefCodeOid());
			outSp.put("MSG_ID_OID", inst.getMsgIdOid());
			outSp.put("MSG_SEQ_NO", inst.getMsgSeqNo());
			outSp.put("VL_END_DATE", inst.getVlEndDate());
			outSp.put("VL_END_TIME", inst.getVlEndTime());
			outSp.put("INST_DATE", inst.getInstDate());
			outSp.put("INST_TIME", inst.getInstTime());
			outSp.put("INST_ID", inst.getInstId());
			outSp.put("PRIORITY", inst.getPriority().toString());
			outSp.put("PIECED", inst.getPieced());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}// end of method

	/**
	 * MKK_INST_FIND_INST_RIGHT_USING Rüçhan İŞlemleri İçin Isin ve Ek Tanım Bazında Bekleyen Talimatları Döner.
	 * 
	 * @author gerdogdu
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INST_RIGHT_USING)
	public SP findInstructionRightUsing(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();

		try {
			Query<?> query = null;
			session = HibernateUtil.getSession();

			String addDefCodeOid = inSp.getAsString("MKK_INST_ADD_DEF_CODE_OID");
			String isinMicOid = inSp.getAsString("MKK_INST_ISIN_MIC_OID");

			query = session.createQuery("select inst.objid from Instruction inst where " +
					"inst.addDefCodeOid like :addDefCodeOid and " + // addDefCodeOid
																	// "" olarak
																	// gelebilir.
																	// bu yüzden
																	// like
																	// kullanılıyor.
					"inst.isinsMicOid=:isinMicOid and " +
					"(inst.instStat=:instStat1 or inst.instStat=:instStat2)");
			query.setParameter("addDefCodeOid", addDefCodeOid);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("instStat1", KSPConstants.BEKLEYEN);
			query.setParameter("instStat2", KSPConstants.BAKIYE_BEKLEYEN);

			List list = query.list();
			if (!list.isEmpty()) {
				for (int i = 0; i < list.size(); i++) {
					outSp.put("TABLO", i, "MKK_INST_OID", list.get(i).toString());
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return outSp;
	}// end of method

	/**
	 * MKK_INST_FIND_INST_NOTIF_BY_OID Talimat İle İlgili Bilgilerin Bildirim Sistemine Döndürülmesi İçin Yazılmış Bir Servistir.
	 * 
	 * @author gerdogdu
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INST_NOTIF_BY_OID)
	public SP findInstNotifByOid(SP inSp) throws KSPException {
		SP outSp = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String transOid = inSp.getAsString("MKK_INST_TRANS_OID");

			Query<?> query = session
					.createQuery("select trans.instruction,trans.transactionDate,trans.transactionTime,trans.amount,trans.transactionId " +
							"from Transaction as trans where trans.objid=" + "'" + transOid + "'");

			List list = query.list();
			if (!list.isEmpty()) {
				Object[] obj = (Object[]) list.get(0);
				Instruction inst = (Instruction) obj[0];

				String transactionId = null;
				String senderRef = null;
				String instCode = null;
				String msgIdOid = null;
				String msgId = null;
				String msgSeqNo = null;
				String instId = null;
				String instSeqNo = null;
				String instDate = null;
				String instStat = null;
				String instTime = null;
				String fromMbrCode = null;
				String fromMbrAcc = null;
				String fromMbrSubAcc = null;
				String toMbrCode = null;
				String toMbrAcc = null;
				String toMbrSubAcc = null;
				String isin = null;
				String mic = null;
				String addDefCode = null;
				String transferDate = null;
				String transferTime = null;
				String transferAmount = null;
				String remainder = null;
				String msgChannel = null;
				String senderMemberOid = null;
				SP tempSp = null;
				String ivrCode = null;

				// Instruction Code
				tempSp = new SP();
				tempSp.put("MKK_INST_CODE_OID", inst.getInstCodeOid());
				tempSp = InstructionUtil.findInstructionCode(tempSp);
				instCode = tempSp.getAsString("INST_CODE");

				// Mesaj ID
				msgIdOid = inst.getMsgIdOid();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
				tempSp.put("MESSAGE_OID", msgIdOid);
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					msgId = tempSp.get("MESSAGE_ID").toString();
					senderRef = tempSp.get("SENDER_REFERENCE").toString();
					msgChannel = tempSp.get("MSG_CHANNEL").toString();
					senderMemberOid = tempSp.get("SENDER_MEMBER_OID").toString();
				}
				else
					throw new KSPException(ErrorConstants.SYS0_errorCode, "İlgili Kayıttaki Mesaj Sistemde Bulunamadı.");

				msgSeqNo = inst.getMsgSeqNo().toString();
				instId = Long.toString(inst.getInstId());
				instSeqNo = Long.toString(inst.getInstSeqNo());
				instDate = inst.getInstDate();
				instStat = inst.getInstStat();
				instTime = inst.getInstTime();

				// FromMbrCode
				if (inst.getMemberByFromMbrIdOid() != null) {
					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					tempSp.put("OID", inst.getMemberByFromMbrIdOid());
					tempSp = ServiceExecuter.execute(tempSp);
					if (!tempSp.isEmpty()) {
						fromMbrCode = tempSp.get("MBR_ID").toString();
					}
				}

				// From Mbr Acc
				if (inst.getAccountByFromCsdAccIdOid() != null
						&& !inst.getAccountByFromCsdAccIdOid().equals("")) {
					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					tempSp.put("OID", inst.getAccountByFromCsdAccIdOid());
					tempSp = ServiceExecuter.execute(tempSp);
					if (!tempSp.isEmpty())
						fromMbrAcc = tempSp.get("ACC_NO").toString();
				}
				else {
					fromMbrAcc = "";
				}

				// FromMbrSubAcc
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
				tempSp.put("subAccOid", inst.getSubAccountByFromSubAccCodeOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					fromMbrSubAcc = tempSp.get("subAccCode").toString();
				}
				else {
					throw new KSPException(ErrorConstants.SYS0_errorCode, "İlgili Kayıttaki Gönderen Alt Hesap Sistemde Bulunamadı.");
				}

				// ToMbrCode
				if (inst.getMemberByToMbrIdOid() != null) {
					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					tempSp.put("OID", inst.getMemberByToMbrIdOid());
					tempSp = ServiceExecuter.execute(tempSp);
					if (!tempSp.isEmpty()) {
						toMbrCode = tempSp.get("MBR_ID").toString();
					}
				}
				// To Mbr Acc
				if (inst.getAccountByToCsdAccIdOid() != null && !inst.getAccountByToCsdAccIdOid().equals("")) {
					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					tempSp.put("OID", inst.getAccountByToCsdAccIdOid());
					tempSp = ServiceExecuter.execute(tempSp);
					if (!tempSp.isEmpty())
						toMbrAcc = tempSp.get("ACC_NO").toString();
				}
				else {
					toMbrAcc = "";
				}
				// ToMbrSubAcc
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
				tempSp.put("subAccOid", inst.getSubAccountByToSubAccCodeOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					toMbrSubAcc = tempSp.get("subAccCode").toString();
				else
					throw new KSPException(ErrorConstants.SYS0_errorCode, "İlgili Kayıttaki Alan Alt Hesap Sistemde Bulunamadı.");
				// Mic,isin
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				tempSp.put("ISIN_MIC_OID", inst.getIsinsMicOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					mic = tempSp.get("MIC").toString();
					isin = tempSp.get("ISIN").toString();
					ivrCode = tempSp.getAsString("IVR_CODE");
				}
				else
					throw new KSPException(ErrorConstants.SYS0_errorCode, "İlgili Kayıttaki Kıymet Sistemde Bulunamadı.");
				// Ek Tanim
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				tempSp.put("ADD_DEF_OID", inst.getAddDefCodeOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					addDefCode = tempSp.get("ADD_DEF_CODE").toString();
				else
					throw new KSPException(ErrorConstants.SYS0_errorCode, "İlgili Kayıttaki Ek Tanım Sistemde Bulunamadı.");
				transferDate = obj[1].toString();
				transferTime = obj[2].toString();
				transferAmount = obj[3].toString();
				transactionId = obj[4].toString();
				remainder = inst.getRemainder().toString();

				outSp.put("MKK_INST_FROM_MBR_SUB_ACC", fromMbrSubAcc);
				if (fromMbrCode != null)
					outSp.put("MKK_INST_FROM_MBR_CODE", fromMbrCode);
				else
					outSp.put("MKK_INST_FROM_MBR_CODE", "");
				if (fromMbrAcc != null)
					outSp.put("MKK_INST_FROM_MBR_ACC", fromMbrAcc);
				else
					outSp.put("MKK_INST_FROM_MBR_ACC", "");
				if (toMbrCode != null)
					outSp.put("MKK_INST_TO_MBR_CODE", toMbrCode);
				else
					outSp.put("MKK_INST_TO_MBR_CODE", "");
				if (toMbrAcc != null)
					outSp.put("MKK_INST_TO_MBR_ACC", toMbrAcc);
				else
					outSp.put("MKK_INST_TO_MBR_ACC", "");
				outSp.put("MKK_TRANS_ID", transactionId);
				outSp.put("MKK_INST_CODE", instCode);
				outSp.put("MKK_INST_MSG_ID_OID", msgIdOid);
				outSp.put("MKK_INST_MSG_ID", msgId);
				outSp.put("MKK_INST_MSG_SEQ", msgSeqNo);
				outSp.put("MKK_INST_ID", instId);
				outSp.put("MKK_INST_SEQ", instSeqNo);
				outSp.put("MKK_INST_DATE", instDate);
				outSp.put("MKK_INST_STAT", instStat);
				outSp.put("MKK_INST_TIME", instTime);
				outSp.put("MKK_INST_TO_MBR_SUB_ACC", toMbrSubAcc);
				outSp.put("MKK_INST_MIC", mic);
				outSp.put("MKK_INST_ISIN", isin);
				outSp.put("MKK_INST_IVR_CODE", ivrCode);
				outSp.put("MKK_INST_ISIN_MIC_OID", inst.getIsinsMicOid());
				outSp.put("MKK_INST_ADD_DEF_CODE", addDefCode);
				outSp.put("MKK_INST_TRANSFER_DATE", transferDate);
				outSp.put("MKK_INST_TRANSFER_TIME", transferTime);
				outSp.put("MKK_INST_TRANSFER_AMOUNT", transferAmount);
				outSp.put("MKK_INST_REMAINDER", remainder);
				outSp.put("MKK_INST_SENDER_REF", senderRef);
				outSp.put("MKK_INST_MSG_CHANNEL", msgChannel);
				outSp.put("SENDER_MEMBER_OID", senderMemberOid);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}// end of method

	/**
	 * MKK_INST_FIND_ALL_TRANSACTIONS
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_ALL_TRANSACTION_OF_INSTRUCTION)
	public static SP findAllTransactionOfAnInstruction(SP inSp) throws KSPException {
		Session session = null;
		List list = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			String instOid = inSp.get("MKK_INST_OID").toString();
			Query<?> query = session.createQuery("select transaction from Transaction transaction where transaction.instruction.objid =:instOid ");
			query.setParameter("instOid", instOid);
			list = query.list();
			for (int j = 0; j < list.size(); j++) {
				Transaction transaction = (Transaction) list.get(j);
				outSp.put("TABLE", j, "MKK_INST_AMOUNT", transaction.getAmount().toString());
				outSp.put("TABLE", j, "MKK_INST_TRANS_ID", transaction.getTransactionId().toString());
				outSp.put("TABLE", j, "MKK_INST_TRANS_DATE", transaction.getTransactionDate());
				outSp.put("TABLE", j, "MKK_INST_TRANS_TIME", transaction.getTransactionTime());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return outSp;
	} // end of method findTransaction

	/**
	 * INST_FIND_TRANSACTION_BY_INST_ID
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.INST_FIND_TRANSACTION_BY_INST_ID)
	public SP findTransactionByInstId(SP inSp) throws KSPException {
		Session session = null;
		List<Instruction> list = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<Instruction> query = session.createQuery(
					"select inst from Instruction inst, InstructionCode ic where inst.instCodeOid = ic.objid and ic.instCode in(:instIdFOPTR, :instIdKTTRN )and inst.instId = :instId");
			query.setParameter("instIdFOPTR", inSp.getAsString("INST_ID_FOPTR"));
			query.setParameter("instIdKTTRN", inSp.getAsString("INST_ID_KTTRN"));
			query.setParameter("instId", Long.parseLong(inSp.getAsString("TRANS_ID")));
			list = query.list();
			for (int j = 0; j < list.size(); j++) {
				Instruction inst = list.get(j);
				outSp.put("TABLE", j, "MKK_INST_AMOUNT", inst.getAmount().toString());
				outSp.put("TABLE", j, "ISIN_MIC_OID", inst.getIsinsMicOid());
				outSp.put("TABLE", j, "ADD_DEF_CODE_OID", inst.getAddDefCodeOid());
				outSp.put("TABLE", j, "MSG_ID_OID", inst.getMsgIdOid());
				outSp.put("EXIST", true);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	} // end of method findTransaction

	/**
	 * MKK_INST_FIND_INSTRUCTION_BY_SECURITY Kıymet ile ilgili (Ek tanım ya da ISIN_MIC) talimatların olup olmadığını döner
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_SECURITY)
	public SP findInstructionBySecurity(SP inSp) throws KSPException {

		Session session = null;
		SP outSp = new SP();
		try {

			session = HibernateUtil.getSession();
			List list = null;
			String isinMicOid = null;
			String addDefOid = null;
			Query<?> query = null;
			String type = inSp.getAsString("MKK_INST_TYPE");

			if (inSp.existsKey("MKK_INST_ISIN_MIC_OID"))
				isinMicOid = inSp.getAsString("MKK_INST_ISIN_MIC_OID");

			if (inSp.existsKey("MKK_INST_SEC_ADD_DEF_OID"))
				addDefOid = inSp.getAsString("MKK_INST_SEC_ADD_DEF_OID");

			int size = 0;
			if (type.equals("I")) {
				if (isinMicOid != null) {
					query = session.createQuery("select inst.objid from Instruction inst " +
							"where " +
							"inst.isinsMicOid=:isinsMicOid and " +
							"inst.instStat=:instStat");

					query.setParameter("isinsMicOid", isinMicOid);
					query.setParameter("instStat", KSPConstants.BEKLEYEN);

					list = query.list();
					if (!list.isEmpty()) {
						for (int i = 0; i < list.size(); i++) {
							outSp.put("TABLO", size, "MKK_INST_OID", list.get(i).toString());
							size++;
						}
					}

				}
				else {
					query = session.createQuery("select inst.objid from Instruction inst " +
							"where " +
							"inst.addDefCodeOid=:addDefCodeOid and " +
							"inst.instStat=:instStat");

					query.setParameter("addDefCodeOid", addDefOid);
					query.setParameter("instStat", KSPConstants.BEKLEYEN);

					list = query.list();
					if (!list.isEmpty()) {
						for (int i = 0; i < list.size(); i++) {
							outSp.put("TABLO", size, "MKK_INST_OID", list.get(i).toString());
							size++;
						}
					}
				}

			}
			else {
				if (isinMicOid != null) {
					query = session.createQuery("select inst.objid from Instruction inst " +
							"where " +
							"inst.isinsMicOid=:isinsMicOid and " +
							"(inst.instStat=:instStat or " +
							"(inst.instStat=:instStat1 and inst.pieced=:pieced))");

					query.setParameter("isinsMicOid", isinMicOid);
					query.setParameter("instStat", KSPConstants.GERCEKLESTI);
					query.setParameter("instStat1", KSPConstants.BAKIYE_BEKLEYEN);
					query.setParameter("pieced", "Y");

					list = query.list();
					if (!list.isEmpty()) {
						for (int i = 0; i < list.size(); i++)
							outSp.put("TABLO", i, "MKK_INST_OID", list.get(i).toString());
					}

				}
				else {
					query = session.createQuery("select inst.objid from Instruction inst " +
							"where " +
							"inst.addDefCodeOid=:addDefCodeOid and " +
							"(inst.instStat=:instStat or " +
							"(inst.instStat=:instStat1 and inst.pieced=:pieced))");

					query.setParameter("addDefCodeOid", addDefOid);
					query.setParameter("instStat", KSPConstants.GERCEKLESTI);
					query.setParameter("instStat1", KSPConstants.BAKIYE_BEKLEYEN);
					query.setParameter("pieced", "Y");

					list = query.list();
					if (!list.isEmpty()) {
						for (int i = 0; i < list.size(); i++)
							outSp.put("TABLO", i, "MKK_INST_OID", list.get(i).toString());
					}
				}

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return outSp;
	} // end of method findTransaction

	/**
	 * Service: INSTRUCTION_FIND_INSTRUCTIONS_FOR_SDD input : INST_DATE(vlEndDate), INST_STAT(yada bakiye bekleyen), INST_CODE_OID output: TABLE[INST_OID]
	 *
	 * @author msurav
	 *
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_FIND_INSTRUCTIONS_FOR_SDD)
	public SP findInstructionsForSDD(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;

		String sqlStr = "";
		List<String> instStatList = new ArrayList<String>();

		try {
			session = HibernateUtil.getSession();

			String vlEndDate = spin.getAsString("INST_DATE");
			for (int i = 0; i < spin.getSize("INSTSTAT_TABLE"); i++) {
				instStatList.add(spin.getAsString("INSTSTAT_TABLE", i, "INST_STAT"));
			}
			String instCode = spin.getAsString("INST_CODE");

			sqlStr = "select i.objid " +
					"from " +
					"Instruction as i, InstructionCode ic " +
					"where i.instCodeOid = ic.objid " +
					"and i.vlEndDate = to_date(:vlEndDate,'YYYYMMDD') " +
					"and ic.instCode = :instCode " +
					"and i.instStat in :instStat ";

			if (instCode.equals(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI)
					|| instCode.equals(KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI)
					|| instCode.equals(KSPConstants.OPSIYON_TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI)) {
				sqlStr = sqlStr + "and i.vlEndDate<>i.vlStartDate ";
			}

			Query<?> query = session.createQuery(sqlStr);

			query.setParameter("vlEndDate", vlEndDate);
			query.setParameter("instCode", instCode);
			query.setParameterList("instStat", instStatList);

			List list = query.list();
			if (!list.isEmpty()) {
				for (int i = 0; i < list.size(); i++)
					spout.put("TABLE", i, "INST_OID", list.get(i).toString());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * Service: MKK_INST_CREATE_TRANSACTION input : INST_OID AMOUNT
	 * 
	 * output: vlDate, vlTime, InstructionCode; Insturciton"dan alınır.
	 * 
	 * @author kgungor
	 *
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_CREATE_TRANSACTION)
	public SP createTransaction(SP spin) throws KSPException {

		String instOid = spin.getAsString("INST_OID");
		BigDecimal amount = spin.get("AMOUNT").toBigDecimal();

		Session session = null;
		SP spOut = new SP();

		try {
			Transaction transaction = null;
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select i from Instruction i where i.objid=:objid");
			query.setParameter("objid", instOid);

			Instruction instruction = (Instruction) query.list().get(0);

			if (amount.compareTo(instruction.getRemainder()) == 1) {
				amount = instruction.getRemainder();
				instruction.setRemainder(new BigDecimal(0));
			}
			else
				instruction.setRemainder(instruction.getRemainder().subtract(amount));

			session.update(instruction);

			query = session.createQuery("select i from InstructionCode i where i.objid=:objid");
			query.setParameter("objid", instruction.getInstCodeOid());

			InstructionCode instructionCode = (InstructionCode) query.list().get(0);

			// Talimat Hareket Dosyasına Kayıt Atılır
			transaction = InstructionUtil.createTransaction(instruction, amount, new MKKDateTime(true).toDateString(), new MKKDateTime(false).toTimeString());

			HibernateUtil.evict(instruction);
			HibernateUtil.evict(instructionCode);

			InstructionUtil.makeNotification(transaction, instructionCode, "");

			spOut.put("MKK_TRANS_OID", transaction.getObjid());

			SP invNotif = new SP();
			InstructionUtil.putAllParams(invNotif, instruction, transaction, false);
			invNotif.putAll(spin);
			invNotif.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_INV_NOTIFICATION);
			ServiceExecuter.execute(invNotif);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}// CREATE_TRANSACTION



	/**
	 * MKK_INST_FIND_INSTRUCTION_WITH_INSTDATE InstDate üzerinden sorgulama yapmaktadır. Temerrüt modülünden kullanılmaktadır. TE22,TE24 ve TE26
	 * 
	 * @author gerdogdu
	 * @param Takas Tarihi,Aracı Kurum Kodu,MIC Kodu,ISIN Kodu,Ek Tanım Kodu,Talimat Kodu
	 * @return Talimat Listesi
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_INSTRUCTION_WITH_INSTDATE)
	public SP findInstructionWithInstDate(SP inSp) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;

			// inSp Related Information
			String date = inSp.getAsString("MKK_INST_DATE");
			String mbrIdOid = inSp.getAsString("MKK_INST_MBR_ID_OID");
			String isinMicOid = inSp.getAsString("MKK_INST_ISIN_MIC_OID");
			String instCode = inSp.getAsString("MKK_RT_INST_CODE");
			String addDefCodeOid = inSp.getAsString("MKK_INST_ADD_DEF_CODE_OID");

			SP tempSp = new SP();
			tempSp.put("MKK_INST_CODE", instCode);

			tempSp = findInstructionCode(tempSp);
			String instCodeOid = tempSp.get("MKK_INST_CODE_OID").toString();

			query = session.createQuery("select ins.objid from Instruction ins where ins.instDate =to_date(:instDate,'YYYYMMDD') and " +
					"(ins.memberByFromMbrIdOid =:memberIdOid or ins.memberByToMbrIdOid =:memberIdOid)  and ins.isinsMicOid=:isinsMicOid and ins.addDefCodeOid=:addDefCodeOid "
					+
					"and ins.instCodeOid=:instCodeOid and (ins.instStat=:instStat1 or ins.instStat=:instStat2 or ins.instStat=:instStat3)");

			query.setParameter("instDate", date);
			query.setParameter("memberIdOid", mbrIdOid);
			query.setParameter("isinsMicOid", isinMicOid);
			query.setParameter("addDefCodeOid", addDefCodeOid);
			query.setParameter("instCodeOid", instCodeOid);
			query.setParameter("instStat1", KSPConstants.BEKLEYEN);
			query.setParameter("instStat2", KSPConstants.BAKIYE_BEKLEYEN);
			query.setParameter("instStat3", KSPConstants.BAKIYE_HAZIR);

			iterator = query.iterate();
			int i = 0;
			while (iterator.hasNext()) {
				outSp.put("INST_TABLE", i, "INST_OID", iterator.next().toString());
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return outSp;
	}// end of method

	/**
	 * MKK_INST_FIND_UNIQUE_INST_NOTIF_BY_OID Talimat İle İlgili Bilgilerin Tek seferde Bildirim Sistemine Döndürülmesi İçin Yazılmış Bir Servistir.
	 * 
	 * @throws KSPException
	 * @author abaser
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_FIND_UNIQUE_INST_NOTIF_BY_OID)
	public SP findUniqueInstNotifByOid(SP inSp) throws KSPException {
		String sqlStr = "";
		SP outSp = new SP();
		String transOid;
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			transOid = inSp.getAsString("MKK_INST_TRANS_OID");
			sqlStr = InstructionUtil.findUniqueInstNotifByOidSQL();

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			// You can now use the conn object to create
			// Statements and retrieve result sets:
			pstmt = conn.prepareStatement(sqlStr);
			pstmt.setString(1, transOid);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				outSp.put("MKK_TRANS_ID", rs.getString(1));
				outSp.put("MKK_INST_SENDER_REF", rs.getString(2));
				outSp.put("MKK_INST_MSG_ID_OID", rs.getString(3));
				outSp.put("MKK_INST_MSG_ID", rs.getString(4));
				outSp.put("MKK_INST_MSG_CHANNEL", rs.getString(5));
				outSp.put("SENDER_MEMBER_OID", rs.getString(6));
				outSp.put("MKK_INST_MSG_SEQ", rs.getString(7));
				outSp.put("MKK_INST_CODE", rs.getString(8));
				outSp.put("MKK_INST_ID", rs.getString(9));
				outSp.put("MKK_INST_SEQ", rs.getString(10));
				outSp.put("MKK_INST_DATE", rs.getString(11));
				outSp.put("MKK_INST_TIME", rs.getString(12));
				outSp.put("MKK_INST_REMAINDER", rs.getString(13));
				outSp.put("MKK_INST_STAT", rs.getString(14));
				outSp.put("MKK_INST_FROM_MBR_CODE", rs.getString(17));
				outSp.put("MKK_INST_FROM_MBR_ACC", rs.getString(18));
				outSp.put("MKK_INST_FROM_MBR_SUB_ACC", rs.getString(19));
				outSp.put("MKK_INST_TO_MBR_CODE", rs.getString(20));
				outSp.put("MKK_INST_TO_MBR_ACC", rs.getString(21));
				outSp.put("MKK_INST_TO_MBR_SUB_ACC", rs.getString(22));
				outSp.put("MKK_INST_ISIN", rs.getString(23));
				outSp.put("MKK_INST_MIC", rs.getString(24));
				outSp.put("MKK_INST_ADD_DEF_CODE", rs.getString(25));
				outSp.put("MKK_INST_TRANSFER_DATE", rs.getString(26));
				outSp.put("MKK_INST_TRANSFER_TIME", rs.getString(27));
				outSp.put("MKK_INST_TRANSFER_AMOUNT", rs.getString(28));
				outSp.put("MKK_INST_TRANSFER_OID", rs.getString(29));
				outSp.put("SENDER_MEMBER", rs.getString(30));

				/*
				 * Eğer kıymet transferi (KTTRN) veya bilinmeyen pay dönüşümü (DPONY) ise ek olarak bu alanlar (vergi alanalrı) da bildirime gönderilir.
				 */
				if (rs.getString(8).equals(KSPConstants.KIYMET_TRANSFER_TALIMATI) ||
						rs.getString(8).equals(KSPConstants.DONUSECEK_PAY_ONAY_TALIMATI)) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.TRANSFER_GET_MSGORDER_TAX_INFOS);
					temp.put("MSG_ID", rs.getString(4));
					temp.put("MSG_SEQ_NO", rs.getString(7));
					temp = ServiceExecuter.execute(temp);

					if (!temp.isEmpty()) {
						if (temp.existsKey("SEND_INVS_TAX_NO"))
							outSp.put("MKK_INST_SEND_INVS_TAX_NO", temp.getAsString("SEND_INVS_TAX_NO"));

						if (temp.existsKey("PURCHASING_COST"))
							outSp.put("MKK_INST_PURCHASING_COST", temp.getAsString("PURCHASING_COST"));

						if (temp.existsKey("PURCHASING_DATE"))
							outSp.put("MKK_INST_PURCHASING_DATE", temp.getAsString("PURCHASING_DATE"));

						if (temp.existsKey("TAX_RATE"))
							outSp.put("MKK_INST_TAX_RATE", temp.getAsString("TAX_RATE"));
					}
				}

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return outSp;
	}// end of method

	/**
	 * INSTRUCTION_CANCEL_INSTRUCTIONS_BY_ISIN_MIC_OID İtfa için girilen isinMicOid'ye ait olan yarım talimatların silinmesini sağlar. INSTRUCTION_CANCEL_INSTRUCTIONS_BY_ISIN_MIC_OID To change the
	 * template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_CANCEL_INSTRUCTIONS_BY_ISIN_MIC_OID)
	public SP cancelInstructionsByIsinMicOid(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String isinMicOid = spin.getAsString("ISIN_MIC_OID");
			String msgIdOid = spin.getAsString("REL_MSG_ID_OID");
			Query<?> query = session.createQuery("select ins from Instruction ins " +
					"where ins.isinsMicOid = :isinMicOid " +
					"and ins.instStat in('BH', 'BK', 'BB') ");
			query.setParameter("isinMicOid", isinMicOid);
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Instruction ins = (Instruction) list.get(i);
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION);
				temp.put("MKK_INST_CANCEL_OID", ins.getObjid());
				temp.put("MKK_INST_CANCEL_TYPE", KSPConstants.KALAN_IPTAL);
				temp.put("MKK_INST_MSG_ID_OID", msgIdOid);
				ServiceExecuter.execute(temp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * INSTRUCTION_CANCEL_ONLY_INSTRUCTIONS_BY_ISIN_MIC_OID İtfa için girilen isinMicOid'ye ait olan yarım talimatların silinmesini sağlar. To change the template for this generated type comment go to
	 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_CANCEL_ONLY_INSTRUCTIONS_BY_ISIN_MIC_OID)
	public SP cancelOnlyInstructionsByIsinMicOid(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String isinMicOid = spin.getAsString("ISIN_MIC_OID");
			String msgIdOid = spin.getAsString("REL_MSG_ID_OID");
			Query<?> query = session.createQuery("select ins from Instruction ins " +
					"where ins.isinsMicOid = :isinMicOid " +
					"and ins.instStat in('BH', 'BK', 'BB') ");
			query.setParameter("isinMicOid", isinMicOid);
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Instruction ins = (Instruction) list.get(i);
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.MKK_INST_CANCEL_ONLY_INSTRUCTION);
				temp.put("MKK_INST_CANCEL_OID", ins.getObjid());
				temp.put("MKK_INST_CANCEL_TYPE", KSPConstants.KALAN_IPTAL);
				temp.put("MKK_INST_MSG_ID_OID", msgIdOid);
				ServiceExecuter.execute(temp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>INSTRUCTION_LOG_DOR_ACC_INSTRUCTIONS <br>
	 * <b>Amac: </b>MBR_ISIN_BALANCES tablosundaki MBR_ACC_NO kolonu yeni degeri ile guncellenir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>MBR_ID, OLD_MBR_ACC_NO, NEW_MBR_ACC_NO
	 * </ul>
	 * <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>TABLE[MIB_OBJID] --> update edilen kayitlarin objidleri
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_LOG_DOR_ACC_INSTRUCTIONS)
	public SP logDorAccInstructions(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();

		String dorAccOid = spIn.getAsString("DOR_ACC_OID");
		String fromCsdIdOid = spIn.getAsString("FROM_CSD_ACC_ID_OID");
		Date date = new MKKDateTime().getDateTime();

		try {
			session = HibernateUtil.getSession();

			Query<?> query = null;
			Instruction inst = null;
			DorAccInstructions dorAccInstructions = null;

			// Degistirilecek kayitlar listeye atanir
			query = session.createQuery(
					"from Instruction ins " +
							"where ins.instStat in('BB', 'BH', 'BK', 'GO') " +
							"and to_char(:today,'yyyymmddhh24miss') <= (to_char(ins.vlEndDate,'yyyymmdd')||to_char(ins.vlEndTime)) " +
							"and ins.accountByFromCsdAccIdOid=:fromCsdIdOid " +
							"and ins.remainder>0 ");

			query.setParameter("today", date);
			query.setParameter("fromCsdIdOid", fromCsdIdOid);

			List listInstruction = query.list();

			String msgIdOid = spIn.getAsString("MESSAGE_OID");

			// Kayitlar degistirilir
			for (int i = 0; i < listInstruction.size(); i++) {
				inst = (Instruction) listInstruction.get(i);

				// Update edilecek kayıt, birbirini ezme durumunu engellemek
				// için kilitlenir.
				EntityUtil.lockObjectWithNoWaitByServiceCall(inst);

				dorAccInstructions = new DorAccInstructions(dorAccOid, inst.getObjid(), inst.getInstStat(), "GR", inst.getRemainder());
				EntityUtil.saveOrUpdateEntity(dorAccInstructions);

				InstructionUtil.createInstructionLog(inst.getObjid(), msgIdOid, inst.getInstStat(), KSPConstants.TALIMAT_BLOKE);
				
				inst.setInstStat(KSPConstants.TALIMAT_BLOKE);
				EntityUtil.saveOrUpdateEntity(inst);

				session.flush();

				spOut.put("EXIST", true);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>INSTRUCTION_GET_DOR_ACC_INSTRUCTION_LIST <br>
	 * <b>Amac: </b>Yatirimcinin bir gun onceki bakiyesini doner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>INV_REG_NO, TYPE <br>
	 * <b>Output:</b>TYPE ACCOUNT ise TABLE(INV_REG_NO_OID, INV_REG_NO, MBR_ID, ACC_NO, PARTNER_PCT, JOINT_ACC) TYPE BALANCE ise TABLE(INV_REG_NO_OID, INV_REG_NO, MBR_ID, ACC_NO, ISIN, ADD_DEF_CODE,
	 * SUB_ACC_CODE, BALANCE, EXCH_CODE, GROUP_CODE, SEC_TYPE_CODE)
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_DOR_ACC_INSTRUCTION_LIST)
	public SP getDorAccInstructionList(SP spin) throws KSPException {
		SP spout = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		int i = 0;

		String dorAccOid = spin.getAsString("DOR_ACC_OID");

		String sqlStr = "SELECT dai.OBJID, inst.INST_ID, ic.INST_CODE, sdrmbr.MBR_ID SDR_MBR_ID, sdraim.MBR_ACC_NO SDR_MBR_ACC_NO, " +
				"sdrsub.SUB_ACC_CODE SDR_SUB_ACC_CODE, rcvmbr.MBR_ID RCV_MBR_ID, rcvaim.MBR_ACC_NO RCV_MBR_ACC_NO, " +
				"rcvsub.SUB_ACC_CODE RCV_SUB_ACC_CODE ,dai.INST_STAT, m.MIC, i.ISIN, " +
				"sad.ADD_DEF_CODE,inst.AMOUNT,inst.REMAINDER, inst.VL_START_DATE, inst.VL_START_TIME, " +
				"inst.VL_END_DATE, inst.VL_END_TIME, inst.PRIORITY " +
				"FROM INSTRUCTIONS inst, INST_CODES ic, SEC_ADDITIONAL_DEFS sad, " +
				"MEMBERS sdrmbr, ACCS_IN_MBRS sdraim, SUB_ACCOUNTS sdrsub ,  " +
				"MEMBERS rcvmbr, ACCS_IN_MBRS rcvaim, SUB_ACCOUNTS rcvsub , " +
				"DOR_ACC_INSTRUCTIONS dai, ISINS i, MICS m, ISINS_MICS im,DORMANT_ACCOUNTS da " +
				"WHERE inst.RECORD_STATUS='A' " +
				"AND ic.RECORD_STATUS='A' " +
				"AND sdrmbr.RECORD_STATUS='A' " +
				"AND sdraim.RECORD_STATUS='A' " +
				"AND sdrsub.RECORD_STATUS='A' " +
				"AND rcvmbr.RECORD_STATUS='A' " +
				"AND rcvaim.RECORD_STATUS='A' " +
				"AND rcvsub.RECORD_STATUS='A' " +
				"AND dai.RECORD_STATUS='A' " +
				"AND da.RECORD_STATUS='A' " +
				"AND i.RECORD_STATUS='A' " +
				"AND m.RECORD_STATUS='A' " +
				"AND im.RECORD_STATUS='A' " +
				"AND inst.INST_CODE_OID=ic.OBJID " +
				"AND inst.FROM_MBR_ID_OID=sdrmbr.OBJID " +
				"and inst.FROM_CSD_ACC_ID_OID=sdraim.CSD_ACC_ID_OID " +
				"and sdrmbr.OBJID=sdraim.MBR_ID_OID " +
				"and inst.FROM_SUB_ACC_CODE_OID=sdrsub.OBJID " +
				"AND inst.TO_MBR_ID_OID=rcvmbr.OBJID " +
				"and inst.TO_CSD_ACC_ID_OID=rcvaim.CSD_ACC_ID_OID " +
				"and rcvmbr.OBJID=rcvaim.MBR_ID_OID " +
				"and inst.TO_SUB_ACC_CODE_OID=rcvsub.OBJID " +
				"and inst.OBJID=dai.INST_OID " +
				"and inst.ISIN_MIC_OID=im.OBJID " +
				"and im.MIC_OID=m.OBJID " +
				"and im.ISIN_OID=i.OBJID " +
				"and inst.ADD_DEF_CODE_OID=sad.OBJID " +
				"and da.OBJID=dai.DOR_ACC_OID " +
				"and dai.OP_STAT='GR' " +
				"and da.OBJID = ? ";

		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlStr);
			pstmt.setString(1, dorAccOid);
			result = pstmt.executeQuery();

			while (result.next()) {
				spout.put("TABLE", i, "DOR_ACC_INST_OID", result.getString("OBJID"));
				spout.put("TABLE", i, "INST_ID", result.getString("INST_ID"));
				spout.put("TABLE", i, "INST_CODE", result.getString("INST_CODE"));
				spout.put("TABLE", i, "SDR_MBR_ID", result.getString("SDR_MBR_ID"));
				spout.put("TABLE", i, "SDR_MBR_ACC_NO", result.getString("SDR_MBR_ACC_NO"));
				spout.put("TABLE", i, "SDR_SUB_ACC_CODE", result.getString("SDR_SUB_ACC_CODE"));
				spout.put("TABLE", i, "RCV_MBR_ID", result.getString("RCV_MBR_ID"));
				spout.put("TABLE", i, "RCV_MBR_ACC_NO", result.getString("RCV_MBR_ACC_NO"));
				spout.put("TABLE", i, "RCV_SUB_ACC_CODE", result.getString("RCV_SUB_ACC_CODE"));
				spout.put("TABLE", i, "INST_STAT", result.getString("INST_STAT"));
				spout.put("TABLE", i, "MIC", result.getString("MIC"));
				spout.put("TABLE", i, "ISIN", result.getString("ISIN"));
				spout.put("TABLE", i, "ADD_DEF_CODE", result.getString("ADD_DEF_CODE"));
				spout.put("TABLE", i, "AMOUNT", result.getString("AMOUNT"));
				spout.put("TABLE", i, "REMAINDER", result.getString("REMAINDER"));
				spout.put("TABLE", i, "VL_START_DATE", result.getString("VL_START_DATE"));
				spout.put("TABLE", i, "VL_START_TIME", result.getString("VL_START_TIME"));
				spout.put("TABLE", i, "VL_END_DATE", result.getString("VL_END_DATE"));
				spout.put("TABLE", i, "VL_END_TIME", result.getString("VL_END_TIME"));
				spout.put("TABLE", i, "PRIORITY", result.getString("PRIORITY"));

				i++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return spout;
	}

	private static String getXMarketOid(String sXmarketCode) throws KSPException {
		SP spHisseSenedi = new SP();
		spHisseSenedi.put("XMARKET_CODE", sXmarketCode);
		spHisseSenedi
				.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_XMARKET);
		spHisseSenedi = ServiceExecuter.execute(spHisseSenedi);
		String sXmarketObjid = spHisseSenedi.getAsString("XMARKET_OID");

		return sXmarketObjid;
	}

	/**
	 * <b>Servis adi: </b>INSTRUCTION_LOG_CANCEL_DOR_ACC_INSTRUCTIONS <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>
	 * </ul>
	 * <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_LOG_CANCEL_DOR_ACC_INSTRUCTIONS)
	public SP logCancelDorAccInstructions(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		String[] instCodesForHisse = { KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI, KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI,
				KSPConstants.AK_ISLEMCI_SAKLAMACI_ALACAKLI, KSPConstants.AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU,
				KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI, KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI,
				KSPConstants.BRUT_AK_ISLEMCI_SAKLAMACI_ALACAKLI, KSPConstants.BRUT_AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU };
		String[] instCodesForTahvil = { KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI,
				KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI };
		SP spMbrSetConfrm = new SP();

		String dorAccInstOid = spIn.getAsString("DOR_ACC_INST_OID");
		String cancelMsgIdOid = spIn.getAsString("CANCEL_MSG_ID_OID");
		String messageOid = cancelMsgIdOid;
		Date date = new MKKDateTime().getDateTime();

		try {
			session = HibernateUtil.getSession();

			Query<?> queryDai = null;
			Query<?> queryInst = null;
			Query<?> queryInstruction = null;
			Instruction inst = null;
			DorAccInstructions dorAccInstructions = null;

			// Degistirilecek kayitlar listeye atanir
			queryDai = session.createQuery(
					"from DorAccInstructions dai " +
							"where dai.objid = :objid ");

			queryDai.setParameter("objid", dorAccInstOid);
			List listdorAccInstructions = queryDai.list();
			List listInstructions = null;
			Iterator iter;

			// Kayitlar degistirilir
			dorAccInstructions = (DorAccInstructions) listdorAccInstructions.get(0);
			queryInstruction = session.createQuery(
					"select inst from Instruction inst " +
							"where inst.objid =:instOid " +
							"and inst.instStat =:bloke ");
			queryInstruction.setParameter("bloke", KSPConstants.TALIMAT_BLOKE);
			queryInstruction.setParameter("instOid", dorAccInstructions.getInstOid());
			iter = queryInstruction.iterate();

			if (iter.hasNext()) {
				if (dorAccInstructions.getInstStat().equals("GO")) {
					// Degistirilecek kayitlar listeye atanir
					queryInst = session.createQuery(
							"from Instruction inst " +
									"where inst.objid = :objid " +
									"and to_char(:today,'yyyymmddhh24miss') <= (to_char(inst.vlEndDate,'yyyymmdd')||to_char(inst.vlEndTime)) ");

					queryInst.setDate("today", date);
					queryInst.setParameter("objid", dorAccInstructions.getInstOid());
					listInstructions = queryInst.list();

					if (listInstructions.size() > 0) {
						inst = (Instruction) listInstructions.get(0);
						try {
							session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(inst);
							session.refresh(inst);
						}
						catch (HibernateException e) {
							throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
						}

						spMbrSetConfrm.put("CI_MBR_ID_OID", inst.getMemberByFromMbrIdOid());
						spMbrSetConfrm.put("SETTLEMENT_DATE", inst.getVlEndDate());
						if (ArrayUtils.contains(instCodesForHisse,
								findInstructionCode(new SP().put("MKK_INST_CODE_OID", inst.getInstCodeOid())).getAsString("INST_CODE")))
							spMbrSetConfrm.put("XMARKET_OID", getXMarketOid(KSPConstants.HISSE_SENEDI_PIYASASI));
						else if ((ArrayUtils.contains(instCodesForTahvil,
								findInstructionCode(new SP().put("MKK_INST_CODE_OID", inst.getInstCodeOid())).getAsString("INST_CODE"))))
							spMbrSetConfrm.put("XMARKET_OID", getXMarketOid(KSPConstants.TAHVIL_BONO_PIYASASI));
						else
							spMbrSetConfrm.put("XMARKET_OID", getXMarketOid(KSPConstants.HISSE_SENEDI_PIYASASI));
						spMbrSetConfrm.setServiceName(MksServiceEnum.AS_GET_MBR_SETT_CONF_APPROVED);
						spMbrSetConfrm = ServiceExecuter.execute(spMbrSetConfrm);
						if (spMbrSetConfrm.get("EXIST").toBoolean())
							inst.setInstStatWithLog(messageOid, "BK");
						else
							inst.setInstStatWithLog(messageOid, "GO");

						session.update(inst);
					}

					// Degistirilecek kayitlar listeye atanir
					queryInst = session.createQuery(
							"from Instruction inst " +
									"where inst.objid = :objid " +
									"and to_char(:today,'yyyymmddhh24miss') > (to_char(inst.vlEndDate,'yyyymmdd')||to_char(inst.vlEndTime)) ");

					queryInst.setDate("today", date);
					queryInst.setParameter("objid", dorAccInstructions.getInstOid());
					listInstructions = queryInst.list();
					if (listInstructions.size() > 0) {
						// Kayitlar degistirilir
						inst = (Instruction) listInstructions.get(0);
						try {
							session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(inst);
							session.refresh(inst);
						}
						catch (HibernateException e) {
							throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
						}
						inst.setInstStatWithLog(messageOid, "GO");
						session.update(inst);
					}

				}
				else {

					// Degistirilecek kayitlar listeye atanir
					queryInst = session.createQuery(
							"from Instruction inst " +
									"where inst.objid = :objid ");

					queryInst.setParameter("objid", dorAccInstructions.getInstOid());
					listInstructions = queryInst.list();
					if (listInstructions.size() > 0) {
						// Kayitlar degistirilir
						inst = (Instruction) listInstructions.get(0);
						try {
							session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(inst);
							session.refresh(inst);
						}
						catch (HibernateException e) {
							throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
						}
						if (KSPConstants.BAKIYE_BEKLEYEN.equals(dorAccInstructions.getInstStat())) {
							inst.setInstStatWithLog(messageOid, KSPConstants.BAKIYE_HAZIR);
							inst.setProcessPackageOid(null);
						}
						else {
							inst.setInstStatWithLog(messageOid, dorAccInstructions.getInstStat());
							if (StringUtils.equals(KSPConstants.BAKIYE_HAZIR, inst.getInstStat()))
								inst.setProcessPackageOid(null);
						}
						session.update(inst);
					}
				}
			}
			dorAccInstructions.setOpStat("IP");
			dorAccInstructions.setCancelMsgIdOid(cancelMsgIdOid);
			session.update(dorAccInstructions);

			session.flush();

			// Degistirilecek kayitlar listeye atanir
			queryDai = session.createQuery(
					"from DorAccInstructions dai " +
							"where dai.opStat='GR' " +
							"and dai.dorAccOid = :objid ");

			queryDai.setParameter("objid", dorAccInstructions.getDorAccOid());
			listdorAccInstructions = queryDai.list();

			if (listdorAccInstructions.size() > 0)
				spOut.put("HAS_MORE_INST", true);
			else
				spOut.put("HAS_MORE_INST", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>INSTRUCTION_HAS_DOR_ACC_INSTRUCTIONS <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>
	 * </ul>
	 * <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_HAS_DOR_ACC_INSTRUCTIONS)
	public SP hasDorAccInstructions(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();

		String dorAccOid = spIn.getAsString("DOR_ACC_OID");
		try {
			session = HibernateUtil.getSession();

			// Degistirilecek kayitlar listeye atanir
			Query<?> query = session.createQuery(
					"from DorAccInstructions dai " +
							"where dai.opStat='GR' " +
							"and dai.dorAccOid = :dorAccOid");

			query.setParameter("dorAccOid", dorAccOid);

			List listdorAccInstructions = query.list();

			if (listdorAccInstructions.size() > 0)
				spOut.put("HAS_MORE_INST", true);
			else
				spOut.put("HAS_MORE_INST", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>INSTRUCTION_SET_DOR_ACC_INSTRUCTIONS <br>
	 * <b>Amac: </b>MBR_ISIN_BALANCES tablosundaki MBR_ACC_NO kolonu yeni degeri ile guncellenir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>MBR_ID, OLD_MBR_ACC_NO, NEW_MBR_ACC_NO
	 * </ul>
	 * <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>TABLE[MIB_OBJID] --> update edilen kayitlarin objidleri
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_SET_DOR_ACC_INSTRUCTIONS)
	public SP setDorAccInstructions(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();

		String dorAccOid = spIn.getAsString("DOR_ACC_OID");
		String instOid = spIn.getAsString("INST_OID");
		String instStat = spIn.getAsString("INST_STAT");
		String remainder = spIn.getAsString("REMAINDER");
		String opStat = spIn.getAsString("OP_STAT");

		try {
			session = HibernateUtil.getSession();
			DorAccInstructions dorAccInstructions = new DorAccInstructions(dorAccOid, instOid, instStat, opStat, new BigDecimal(remainder));
			session.save(dorAccInstructions);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>INSTRUCTION_UPDATE_DOR_ACC_INSTRUCTIONS <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>
	 * </ul>
	 * <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_UPDATE_DOR_ACC_INSTRUCTIONS)
	public SP updateDorAccInstructions(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {

			Session session = HibernateUtil.getSession();

			Query<DorAccInstructions> dorAccInstructionQuery = session.createQuery("select dai from DorAccInstructions dai where dai.instOid = :dorAccInstOid");
			dorAccInstructionQuery.setParameter("dorAccInstOid", spIn.getAsString(PARAM_KEY_INST_OID));

			List<DorAccInstructions> listdorAccInstructions = dorAccInstructionQuery.list();

			if (!listdorAccInstructions.isEmpty()) {

				DorAccInstructions dorAccInstructions = listdorAccInstructions.get(0);
				dorAccInstructions.setCancelMsgIdOid(spIn.getAsString(PARAM_KEY_CANCEL_MSG_ID_OID));
				dorAccInstructions.setOpStat(spIn.getAsString(PARAM_KEY_OP_STAT));

				session.update(dorAccInstructions);
				session.flush();

				spOut.put(PARAM_KEY_DOR_ACC_OID, dorAccInstructions.getDorAccOid());
				spOut.put(PARAM_KEY_REMAINDER,   dorAccInstructions.getRemainder().toString());
				
			}
			else {
				spOut.put(PARAM_KEY_DOR_ACC_OID, "");
				spOut.put(PARAM_KEY_REMAINDER,   "0");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * INSTRUCTION_FIND_PUBLIC_OFFERING_AUTH_FOR_INST
	 * 
	 * @author osari
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_FIND_PUBLIC_OFFERING_AUTH_FOR_INST)
	public SP findPublicOfferingAuthForInst(SP inSp) throws KSPException {
		Session session = null;
		SP mbrSp = new SP();
		SP outSp = new SP();
		try {

			session = HibernateUtil.getSession();
			String sql = "select trn.memberByToMbrIdOid, trn.memberByFromMbrIdOid " +
					"from Transaction trn, InstructionCode instCode, Member mem " +
					"where trn.instCodeOid = instCode.objid " +
					"and trn.memberByToMbrIdOid = mem.objid " +
					"and trn.transactionDate = to_date(:trnDate,'YYYYMMDD') " +
					"and instCode.instCode =:instCode " +
					"and mem.memberClass.mbrClassCode <> :mbrClassCode " +
					"order by trn.memberByToMbrIdOid ";

			Query<?> query = session.createQuery(sql);
			query.setParameter("trnDate", MKKDateTimeUtil.addDays(-1).toString());
			query.setParameter("instCode", ILK_HALKA_ARZ_YATIRIMCI_HESABINA_AKTARIM_TALIMATI);
			query.setParameter("mbrClassCode", KSPConstants.mbrClass_Ihrac);

			HashMap map = new HashMap();
			List list = query.list();
			if (!list.isEmpty()) {
				for (int i = 0; i < list.size(); i++) {
					Object obj[] = (Object[]) list.get(i);
					map.put(obj[0].toString(), obj[1].toString());
				}
				Iterator it = map.entrySet().iterator();
				int index = 0;
				while (it.hasNext()) {
					Map.Entry pairs = (Map.Entry) it.next();
					mbrSp.put("MBR_ID_OID_LIST", index, "MBR_ID_OID", pairs.getKey().toString());
					index++;
				}
				mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_IN_MBR_MIC_DEFS_BY_PUB_OFFER_AUTH);
				mbrSp = ServiceExecuter.execute(mbrSp);
			}

			int index = 0;
			for (int i = 0; i < mbrSp.getSize("MBR_MIC_DEF_LIST"); i++) {
				if (map.containsKey(mbrSp.getAsString("MBR_MIC_DEF_LIST", i, "MBR_ID_OID"))) {
					outSp.put("TABLE", index, "OP_DATE", MKKDateTimeUtil.addDays(-1).toString());
					outSp.put("TABLE", index, "MBR_ID_OID", mbrSp.getAsString("MBR_MIC_DEF_LIST", i, "MBR_ID_OID"));
					outSp.put("TABLE", index, "AUTHORIZATION_TYPE", "PUBLIC_OFFERING_AUTH");
					outSp.put("TABLE", index, "EXPLANATION", ILK_HALKA_ARZ_YATIRIMCI_HESABINA_AKTARIM_TALIMATI + "/"
							+ InstructionUtil.call_GET_MEMBER((map.get(mbrSp.getAsString("MBR_MIC_DEF_LIST", i, "MBR_ID_OID"))).toString()));
					index++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}

	/**
	 * <b>Servis adi: </b>INSTRUCTION_MEMBER_HAS_ANY_TRANSACTION Uyenin belirtilen tarih ve talimat koduna gore talimati olup olmadigini sorgular. <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>MBR_ID_OID
	 * <li>DIRECTION
	 * <li>TRANS_DATE
	 * <li>INST_CODE
	 * </ul>
	 * <br>
	 * <b>Output:</b>MEMBER_HAS_TRANSACTION (<tt>true|false</tt>)
	 * 
	 * @param inSp
	 * @return outSp
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_MEMBER_HAS_ANY_TRANSACTION)
	public SP memberHasAnyTransaction(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		String mbrIdOid = inSp.getAsString("MBR_ID_OID");
		String direction = inSp.getAsString("DIRECTION");
		String instructionCode = inSp.getAsString("INSTRUCTION_CODE");
		String transactionDate = inSp.getAsString("TRANSACTION_DATE");
		try {
			StringBuilder hql = new StringBuilder("select im.isin.isin ");
			hql.append(" from Transaction trans, IsinsMic im, InstructionCode instCode ");
			hql.append(" where trans.isinsMicOid = im.objid ");
			hql.append("   and trans.instCodeOid=instCode.objid ");
			hql.append("   and trans.transactionDate = to_date(:transactionDate,'YYYYMMDD') ");
			hql.append("   and instCode.instCode=:instructionCode ");
			hql.append("   and rownum = 1 "); // for performance issues
			if (direction.equals("SENDER"))
				hql.append(" and trans.memberByFromMbrIdOid = :mbrIdOid ");
			else if (direction.equals("RECEIVER"))
				hql.append(" and trans.memberByToMbrIdOid = :mbrIdOid ");
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(hql.toString());
			query.setParameter("transactionDate", transactionDate);
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("instructionCode", instructionCode);
			List list = query.list();
			if (!list.isEmpty()) {
				outSp.put("MEMBER_HAS_TRANSACTION", true);
				outSp.put("ISIN", list.get(0).toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}

	/**
	 * List all instruction codes and descriptions with the LIST parameter in the returning SP
	 * 
	 * @author osari
	 * @param inSp
	 * @return SP
	 * @throws KSPException INSTRUCTION_GET_INSTRUCTION_CODES
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_INSTRUCTION_CODES)
	public SP getInstructionCodes(SP inSp) throws KSPException {

		SP outSp = new SP();
		try {

			ArrayList instCodeList = getInstructionCodes();

			for (int i = 0; i < instCodeList.size(); i++) {
				String array[] = instCodeList.get(i).toString().split(";");
				outSp.put("LIST", i, "INST_CODE", array[0]);
				outSp.put("LIST", i, "INST_DESC", array[1]);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}

	public static ArrayList<String> getInstructionCodes() throws KSPException {

		ArrayList<String> instCodeList = new ArrayList<String>();

		try {
			Object[] instCodesCache = CacheHelper.getCacheAllByCacheName(InstructionCode.class);
			InstructionCode instCode = null;
			for (int i = 0; i < instCodesCache.length; i++) {
				instCode = (InstructionCode) instCodesCache[i];
				instCodeList.add(instCode.getInstCode() + ";" + instCode.getInstCodeDesc());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return instCodeList;

	}

	public static void call_NOTIFICATION(SP spin, String orderIndex, String errorCode, String errorDescription, boolean newTx) throws KSPException {

		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		try {
			if (newTx)
				ServiceExecuter.executeInNewTx(spNotification);
			else
				ServiceExecuter.execute(spNotification);

		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			if (!newTx)
				throw e;
		}
	}

	public static Transaction createTransaction(Instruction instruction, BigDecimal transferAmount, String today, String now) throws KSPException {
		Transaction transaction = new Transaction();

		try {
			// Talimat Hareket Dosyasına Kayıt Atılır
			transaction.setTransactionId(SequenceGenerator.getNextValue("SEQ_TRANSACTION_ID"));
			transaction.setTransactionDate(today);
			transaction.setTransactionTime(now);
			transaction.setProcessDate(instruction.getInstDate());
			transaction.setVlTime(instruction.getVlStartTime());
			transaction.setAmount(transferAmount);
			transaction.setInstAmount(instruction.getAmount());
			transaction.setAccountByCdsAccIdOid(instruction.getAccountByFromCsdAccIdOid());
			transaction.setAccountByToCsdAccOid(instruction.getAccountByToCsdAccIdOid());
			transaction.setAddDefCodeOid(instruction.getAddDefCodeOid());
			transaction.setInstCodeOid(instruction.getInstCodeOid());
			transaction.setIsinsMicOid(instruction.getIsinsMicOid());
			transaction.setMemberByFromMbrIdOid(instruction.getMemberByFromMbrIdOid());
			transaction.setMemberByToMbrIdOid(instruction.getMemberByToMbrIdOid());
			transaction.setSubAccountByFromSubAccCodeOid(instruction.getSubAccountByFromSubAccCodeOid());
			transaction.setSubAccountByToSubAccCodeOid(instruction.getSubAccountByToSubAccCodeOid());
			transaction.setMsgIdOid(instruction.getMsgIdOid());
			transaction.setMsgSeqNo(instruction.getMsgSeqNo());
			transaction.setInstruction(instruction);
			transaction.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			EntityUtil.saveOrUpdateEntity(transaction);
			HibernateUtil.getSession().flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return transaction;
	}

	public static SP makeNotification(Transaction transaction, InstructionCode instCode, String instantFlag) throws KSPException {
		try {
			SP notifSP = new SP();
			notifSP.put("INSTRUCTION_OID", transaction.getInstruction().getObjid());
			notifSP.put("TRANSACTION_OID", transaction.getObjid());

			notifSP.put("MKK_TRANS_ID", transaction.getTransactionId());
			notifSP.put("MKK_INST_CODE", instCode.getInstCode());
			notifSP.put("MKK_INST_CODE_OID", transaction.getInstCodeOid());
			notifSP.put("MKK_INST_MSG_ID_OID", transaction.getMsgIdOid());
			notifSP.put("MKK_INST_MSG_SEQ", transaction.getMsgSeqNo().toString());

			notifSP.put("MKK_INST_ID", Long.toString(transaction.getInstruction().getInstId()));
			notifSP.put("MKK_INST_SEQ", Long.toString(transaction.getInstruction().getInstSeqNo()));
			notifSP.put("MKK_INST_DATE", transaction.getInstruction().getInstDate());
			notifSP.put("MKK_INST_STAT", transaction.getInstruction().getInstStat());
			notifSP.put("MKK_INST_TIME", transaction.getInstruction().getInstTime());

			notifSP.put("MKK_INST_FROM_MBR_CODE_OID", transaction.getMemberByFromMbrIdOid());
			notifSP.put("MKK_INST_FROM_MBR_ACC_OID", transaction.getAccountByCdsAccIdOid());
			notifSP.put("MKK_INST_FROM_MBR_SUB_ACC_OID", transaction.getSubAccountByFromSubAccCodeOid());
			notifSP.put("MKK_INST_TO_MBR_CODE_OID", transaction.getMemberByToMbrIdOid());
			notifSP.put("MKK_INST_TO_MBR_ACC_OID", transaction.getAccountByToCsdAccOid());
			notifSP.put("MKK_INST_TO_MBR_SUB_ACC_OID", transaction.getSubAccountByToSubAccCodeOid());

			notifSP.put("MKK_INST_ISIN_MIC_OID", transaction.getIsinsMicOid());
			notifSP.put("MKK_INST_ADD_DEF_CODE_OID", transaction.getAddDefCodeOid());
			notifSP.put("MKK_INST_TRANSFER_DATE", transaction.getTransactionDate());
			notifSP.put("MKK_INST_TRANSFER_TIME", transaction.getTransactionTime());
			notifSP.put("MKK_INST_TRANSFER_AMOUNT", transaction.getAmount().toString());
			notifSP.put("MKK_INST_REMAINDER", transaction.getInstruction().getRemainder());
			
			notifSP.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			notifSP.put("TYPE", KSPConstants.TALIMAT);
			notifSP.put("PURPOSE", instCode.getInstCode());
			notifSP.put("ORDER_INDEX", transaction.getMsgSeqNo().toString());
			notifSP.put("TRANS_OID", transaction.getObjid());
			if (StringUtils.isNotBlank(instantFlag))
				notifSP.put("INSTANT_FLAG", instantFlag);
			
			notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(notifSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	public static SP putAllParams(SP notifSP, Instruction inst, Transaction transaction, boolean anlik) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			InstructionCode instCode = session.get(InstructionCode.class, inst.getInstCodeOid());
			
			if (null != transaction) {
				notifSP.put("INSTRUCTION_OID", transaction.getInstruction().getObjid());
				notifSP.put("TRANSACTION_OID", transaction.getObjid());

				notifSP.put("MKK_TRANS_ID", transaction.getTransactionId());
				notifSP.put("MKK_INST_CODE", instCode.getInstCode());
				notifSP.put("MKK_INST_CODE_OID", transaction.getInstCodeOid());
				notifSP.put("MKK_INST_MSG_ID_OID", transaction.getMsgIdOid());
				notifSP.put("MKK_INST_MSG_SEQ", transaction.getMsgSeqNo().toString());

				notifSP.put("MKK_INST_ID", Long.toString(transaction.getInstruction().getInstId()));
				notifSP.put("MKK_INST_SEQ", Long.toString(transaction.getInstruction().getInstSeqNo()));
				notifSP.put("MKK_INST_DATE", transaction.getInstruction().getInstDate());
				notifSP.put("MKK_INST_STAT", transaction.getInstruction().getInstStat());
				notifSP.put("MKK_INST_TIME", transaction.getInstruction().getInstTime());

				notifSP.put("MKK_INST_FROM_MBR_CODE_OID", transaction.getMemberByFromMbrIdOid());
				notifSP.put("MKK_INST_FROM_MBR_ACC_OID", transaction.getAccountByCdsAccIdOid());
				notifSP.put("MKK_INST_FROM_MBR_SUB_ACC_OID", transaction.getSubAccountByFromSubAccCodeOid());
				notifSP.put("MKK_INST_TO_MBR_CODE_OID", transaction.getMemberByToMbrIdOid());
				notifSP.put("MKK_INST_TO_MBR_ACC_OID", transaction.getAccountByToCsdAccOid());
				notifSP.put("MKK_INST_TO_MBR_SUB_ACC_OID", transaction.getSubAccountByToSubAccCodeOid());

				notifSP.put("MKK_INST_ISIN_MIC_OID", transaction.getIsinsMicOid());
				notifSP.put("MKK_INST_ADD_DEF_CODE_OID", transaction.getAddDefCodeOid());
				notifSP.put("MKK_INST_TRANSFER_DATE", transaction.getTransactionDate());
				notifSP.put("MKK_INST_TRANSFER_TIME", transaction.getTransactionTime());
				notifSP.put("MKK_INST_TRANSFER_AMOUNT", transaction.getAmount().toString());
				notifSP.put("MKK_INST_REMAINDER", transaction.getInstruction().getRemainder());
				
				
				notifSP.put("ORDER_INDEX", transaction.getMsgSeqNo().toString());
				notifSP.put("TRANS_OID", transaction.getObjid());
			}else {
				notifSP.put("INSTRUCTION_OID", inst.getObjid());
				notifSP.put("TRANSACTION_OID", "");

				notifSP.put("MKK_TRANS_ID", "");
				notifSP.put("MKK_INST_CODE", instCode.getInstCode());
				notifSP.put("MKK_INST_CODE_OID", inst.getInstCodeOid());
				notifSP.put("MKK_INST_MSG_ID_OID", inst.getMsgIdOid());
				notifSP.put("MKK_INST_MSG_SEQ", inst.getMsgSeqNo().toString());

				notifSP.put("MKK_INST_ID", Long.toString(inst.getInstId()));
				notifSP.put("MKK_INST_SEQ", Long.toString(inst.getInstSeqNo()));
				notifSP.put("MKK_INST_DATE", inst.getInstDate());
				notifSP.put("MKK_INST_STAT", inst.getInstStat());
				notifSP.put("MKK_INST_TIME", inst.getInstTime());

				notifSP.put("MKK_INST_FROM_MBR_CODE_OID", inst.getMemberByFromMbrIdOid());
				notifSP.put("MKK_INST_FROM_MBR_ACC_OID", inst.getAccountByFromCsdAccIdOid());
				notifSP.put("MKK_INST_FROM_MBR_SUB_ACC_OID", inst.getSubAccountByFromSubAccCodeOid());
				notifSP.put("MKK_INST_TO_MBR_CODE_OID", inst.getMemberByToMbrIdOid());
				notifSP.put("MKK_INST_TO_MBR_ACC_OID", inst.getAccountByToCsdAccIdOid());
				notifSP.put("MKK_INST_TO_MBR_SUB_ACC_OID", inst.getSubAccountByToSubAccCodeOid());

				notifSP.put("MKK_INST_ISIN_MIC_OID", inst.getIsinsMicOid());
				notifSP.put("MKK_INST_ADD_DEF_CODE_OID", inst.getAddDefCodeOid());
				notifSP.put("MKK_INST_TRANSFER_DATE", inst.getInstDate());
				notifSP.put("MKK_INST_TRANSFER_TIME", inst.getInstTime());
				notifSP.put("MKK_INST_TRANSFER_AMOUNT", inst.getAmount().toString());
				notifSP.put("MKK_INST_REMAINDER", inst.getRemainder());

				notifSP.put("ORDER_INDEX", inst.getMsgSeqNo().toString());
				notifSP.put("TRANS_OID", "");
			}
			notifSP.put("INSTANT_FLAG", anlik ? KSPConstants.EVET : KSPConstants.HAYIR);
			notifSP.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			notifSP.put("TYPE", KSPConstants.TALIMAT);
			notifSP.put("PURPOSE", instCode.getInstCode());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return notifSP;
	}

	/**
	 * Verilen Üyeye Ait Talimat Olup Olmadığını Sorgular
	 * 
	 * @author gerdogdu
	 * @param Member
	 * @return boolean
	 * @throws Exception
	 */
	public static Instruction findInstructionByMember(String mbrIdOid) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		Instruction inst = null;
		try {
			Query<?> query = null;
			session = HibernateUtil.getSession();

			query = session.createQuery("select ins from Instruction ins where ins.memberByToMbrIdOid =:toMemberOid");
			query.setParameter("toMemberOid", mbrIdOid);

			iterator = query.iterate();
			if (iterator.hasNext())
				inst = (Instruction) iterator.next();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.INFO, e.getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return inst;
	} // end of Method

	private static final String call_GET_MEMBER(String mbrIdOid) throws KSPException {
		SP memberSP = new SP();
		memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		memberSP.put("OID", mbrIdOid);
		memberSP = ServiceExecuter.execute(memberSP);
		return memberSP.getAsString("MBR_ID");
	}

	private static final String findUniqueInstNotifByOidSQL() {

		StringBuilder str = new StringBuilder("");
		str.append("SELECT tra.transaction_id, ");
		str.append("msg.sender_ref, ");
		str.append("msg.objid, ");
		str.append("msg.message_id, ");
		str.append("msg.msg_channel, ");
		str.append("msg.sdr_mbr_id_oid, ");
		str.append("ins.msg_seq_no, ");
		str.append("ins_cds.inst_code, ");
		str.append("ins.inst_id, ");
		str.append("ins.inst_seq_no, ");
		str.append("to_char(ins.inst_date, 'yyyymmdd'), ");
		str.append("ins.inst_time, ");
		str.append("ins.remainder, ");
		str.append("ins.inst_stat, ");
		str.append("to_char(ins.creation_date, 'yyyymmdd'), ");
		str.append("to_char(ins.last_change_date, 'yyyymmdd'), ");
		str.append("mbr1.mbr_id, ");
		str.append("aim1.mbr_acc_no, ");
		str.append("sub_acc1.sub_acc_code, ");
		str.append("mbr2.mbr_id, ");
		str.append("aim2.mbr_acc_no, ");
		str.append("sub_acc2.sub_acc_code, ");
		str.append("isins.isin, ");
		str.append("mics.mic, ");
		str.append("sad.add_def_code, ");
		str.append("to_char(tra.TRANSACTION_DATE, 'yyyymmdd'), ");
		str.append("tra.TRANSACTION_time, ");
		str.append("tra.amount, ");
		str.append("tra.objid, ");
		str.append("mbr3.mbr_id ");
		str.append("FROM instructions ins, ");
		str.append("inst_codes ins_cds, ");
		str.append("transactions tra, ");
		str.append("accs_in_mbrs aim1, ");
		str.append("members mbr1, ");
		str.append("sub_accounts sub_acc1, ");
		str.append("messages msg, ");
		str.append("isins_mics, ");
		str.append("isins, ");
		str.append("mics, ");
		str.append("accs_in_mbrs aim2, ");
		str.append("members mbr2, ");
		str.append("sub_accounts sub_acc2, ");
		str.append("sec_additional_defs sad, ");
		str.append("members mbr3 ");
		str.append("WHERE ins.record_status = 'A' ");
		str.append("AND ins_cds.record_status = 'A' ");
		str.append("AND tra.record_status = 'A' ");
		str.append("AND aim1.record_status = 'A' ");
		str.append("AND mbr1.record_status = 'A' ");
		str.append("AND sub_acc1.record_status = 'A' ");
		str.append("AND msg.record_status = 'A' ");
		str.append("AND isins_mics.record_status = 'A' ");
		str.append("AND isins.record_status = 'A' ");
		str.append("AND mics.record_status = 'A' ");
		str.append("AND aim2.record_status = 'A' ");
		str.append("AND mbr2.record_status = 'A' ");
		str.append("AND sub_acc2.record_status = 'A' ");
		str.append("AND sad.record_status = 'A' ");
		str.append("AND mbr3.record_status = 'A' ");
		str.append("AND ( (tra.inst_oid = ins.objid) ");
		str.append("AND (ins.msg_id_oid = msg.objid) ");
		str.append("AND (ins.inst_code_oid = ins_cds.objid) ");
		str.append("AND (isins_mics.objid = ins.isin_mic_oid) ");
		str.append("AND (isins.objid = isins_mics.isin_oid) ");
		str.append("AND (mics.objid = isins_mics.mic_oid) ");
		str.append("AND (sad.objid = ins.add_def_code_oid) ");
		str.append("AND (ins.from_sub_acc_code_oid = sub_acc1.objid(+)) ");
		str.append("AND (ins.from_csd_acc_id_oid = aim1.csd_acc_id_oid(+)) ");
		str.append("AND (aim1.mbr_id_oid = mbr1.objid(+)) ");
		str.append("AND (aim2.mbr_id_oid = mbr2.objid(+)) ");
		str.append("AND (ins.to_sub_acc_code_oid = sub_acc2.objid(+)) ");
		str.append("AND (ins.to_csd_acc_id_oid = aim2.csd_acc_id_oid(+)) ");
		str.append("AND (msg.sdr_mbr_id_oid = mbr3.objid) ");
		str.append("AND (tra.objid = ?) ");
		str.append(") ");

		return str.toString();

	}

	/**
	 * İlgili mesajı gönderen kullanıcının mesajı göndermeye yetkisi olup olmadığının kontrolünü yapan servisi çağırır. İlgili servis mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ
	 * listesinden yetki kontrolü yapar.
	 *
	 * @param SP
	 * @throws KSPException
	 *
	 **/
	public static void call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(SP orderSP) throws KSPException {
		SP message = new SP();
		SP spout = null;
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			message.put("USER_CODE", orderSP.getAsString("USER_CODE"));
			message.put("MSG_TYPE", orderSP.getAsString("MSG_TYPE"));
			message.put("MSG_PURPOSE", orderSP.getAsString("MSG_PURPOSE"));
			// check the SmartCard ....
			if (orderSP.existsKey("MBR_ID_OID")) {
				message.put("MBR_ID_OID", orderSP.getAsString("MBR_ID_OID"));
			}
			else if (orderSP.existsKey("MBR_ID")) {
				message.put("MBR_ID", orderSP.getAsString("MBR_ID"));
			}
			spout = ServiceExecuter.executeInNewTx(message);
			if (!spout.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan kıymet transfer etmeye yetkisi yok");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void createInstructionLog(String instOid, String msgOid, String oldInstStat, String newInstStat) throws KSPException {
		InstructionLog intructionLog = new InstructionLog();

		intructionLog.setInstructionOid(instOid);
		intructionLog.setMessageOid(msgOid);
		intructionLog.setNewInstStat(newInstStat);
		intructionLog.setOldInstStat(oldInstStat);
		intructionLog.setOpDate(new MKKDateTime().getDateTime());

		EntityUtil.saveOrUpdateEntity(intructionLog);
	}
	
	
	@SuppressWarnings("rawtypes")
	public static IsinsMic getDefinedIsinsMic(String isin, String mic) throws KSPException {
		Session session = null;
		List iter = null;
		IsinsMic isinMic = null;
		try {
			session = HibernateUtil.getSession();
			String str = "select isinmic from IsinsMic as isinmic where isinmic.isin.isin =:isin ";
			if (StringUtils.isNotEmpty(mic))
				str += "and isinmic.mic.mic =:mic";
			Query<?> query = session.createQuery(str);
			query.setParameter("isin", isin);
			if (StringUtils.isNotEmpty(mic))
				query.setParameter("mic", mic);
			query.setMaxResults(1);
			iter = query.list();
			if (iter.size() == 1) {
				isinMic = (IsinsMic) iter.get(0);
			}
			HibernateUtil.evict(isinMic);
			return isinMic;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	/**
	 * ADD_DEF_CODE kodu aracılığıyla sec_additional_defs objid bulur
	 * 
	 * @param session
	 * @param add_def
	 * @return objid
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	public static String getSecAddDefCodeObjid(String add_def) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();

			SecAdditionalDef secAddDef = null;

			Query<?> query = session.createQuery("select def from SecAdditionalDef as def " +
					"where def.addDefCode = :add_def");
			query.setParameter("add_def", add_def);
			List list = query.list();
			if (list.size() > 0) {
				secAddDef = (SecAdditionalDef) list.get(0);
				return secAddDef.getObjid();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * SUB_ACC_CODE kodu aracılığıyla SubAccount objid bulur
	 * 
	 * @param session
	 * @param SubAccount
	 * @return objid
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	public static String getSubAccountObjid(String from_sub_acc) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();

			SubAccount subAcc = null;

			Query<?> query = session.createQuery("select sub from SubAccount as sub " +
					"where sub.subAccCode = :from_sub_acc");
			query.setParameter("from_sub_acc", from_sub_acc);
			List list = query.list();
			if (list.size() > 0) {
				subAcc = (SubAccount) list.get(0);
				return subAcc.getObjid();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
	
	/**
	 * Member kodu aracılığıyla SubAccount objid bulur
	 * 
	 * @param session
	 * @param mbrId
	 * @return objid
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	public static String getAccountObjid(String mbrId) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();

			Member memeber = null;

			Query<?> query = session.createQuery("select mbr from Member as mbr " +
					"where mbr.mbrId = :mbrId");
			query.setParameter("mbrId", mbrId);
			List list = query.list();
			if (list.size() > 0) {
				memeber = (Member) list.get(0);
				return memeber.getObjid();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * InstructionCode kodu aracılığıyla instcode objid bulur
	 * 
	 * @param session
	 * @param instcode
	 * @return objid
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	public static String getInstructionCodeObjid(String instcode) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();

			InstructionCode instructureCode = null;

			Query<?> query = session.createQuery("select inst from InstructionCode as inst " +
					"where inst.instCode = :instcode");
			query.setParameter("instcode", instcode);
			List list = query.list();
			if (list.size() > 0) {
				instructureCode = (InstructionCode) list.get(0);
				return instructureCode.getObjid();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
	
	public static boolean checkTransactionFactor(String isinMicOid, BigDecimal amount) throws KSPException {
		return checkTransactionFactor(isinMicOid, amount, true, "");
	}

	public static boolean checkTransactionFactor(String isinMicOid, BigDecimal amount, boolean isThrowExpection, String instOid) throws KSPException {
		try {
			if (StringUtils.isNotBlank(isinMicOid)) {
				IsinTransactionFactor isinTransactionFactor = new IsinTransactionFactorModel().findIsinTransactionFactorByIsinMicOid(isinMicOid);
				if (isinTransactionFactor != null && isinTransactionFactor.getTransactionFactor() != null
				        && isinTransactionFactor.getTransactionFactor().compareTo(BigDecimal.ZERO) > 0
				        && amount.remainder(isinTransactionFactor.getTransactionFactor()).compareTo(BigDecimal.ZERO) != 0) {

					// Get IsinInfo
					SP isinSP = new SP();
					isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
					isinSP.put("ISIN_MIC_OID", isinMicOid);
					isinSP = ServiceExecuter.execute(isinSP);

					if (isThrowExpection)
						throw new KSPException(ErrorConstants.DB057_errorCode, "İşlem yapılan miktar belirli bir değer veya katları olmalıdır.",
						        new String[] { isinSP.getAsString("ISIN"), String.valueOf(isinTransactionFactor.getTransactionFactor()) });
					else
						MkkLogger.log(MkkLevel.WARN,
						        String.format("checkTransactionFactor [ %s ] >> %s için işlem yapılan miktar %s ve katları olmalıdır.", instOid, isinSP.getAsString("ISIN"),
						                String.valueOf(isinTransactionFactor.getTransactionFactor())));
						
					return false;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return true;
	}
	
	public static String[] getExceptedIsinsArray(){
		String[] exceptedIsinsArray = CacheUtil.getGeneralParamValue(InstructionConstants.EXCEPTED_ISINS_LIST_PARAM, "").split(",");
		if(!StringUtils.isBlank(exceptedIsinsArray[0]))
			return exceptedIsinsArray;
		else 
			return null;
	}
	
	/**
	 * Talimat id üreten servis
	 * 
	 * @param
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CREATE_INSTRUCTION_ID)
	public SP createElusInstructionId(SP spIn) throws KSPException {
		try {
			spIn.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ID, HibernateUtil.sequenceGenerator(KSPConstants.SEQ_INSTRUCTION_ID));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}
	
}// end of class