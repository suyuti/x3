package tr.com.mkk.ksp.instruction.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINS_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REALIZE_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ElusInstCodeRelationModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.instruction.orm.Balance;
import tr.com.mkk.ksp.instruction.orm.BalanceLog;
import tr.com.mkk.ksp.instruction.orm.ElusInstCodeRelation;
import tr.com.mkk.ksp.instruction.orm.ElusIsinBalance;
import tr.com.mkk.ksp.instruction.orm.ElusIsinBalanceEntry;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.instruction.orm.MbrIsinBalance;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Instruction)
public class BalanceUtil {
	/**
	 * <b>Servis adi: </b>INSTRUCTION_GET_BALANCE <br>
	 * <b>Amac: </b>Girdilere karşılık gelen Balance nesnesinin alanlarını döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>OID, ACCOUNT_OID, SUBACCOUNT_OID, ISIN_MIC_OID
	 * <li>ACCOUNT_OID, SUBACCOUNT_OID, ISIN_MIC_OID, ADD_DEF_CODE_OID
	 * <li>ADD_DEF_CODE_OID
	 * <li>ADD_DEF_CODE_OID, ISIN
	 * <li>SUBACCOUNT_OID
	 * </ul>
	 * <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>OID,ADD_DEF_CODE_OID,ACCOUNT_OID,SUBACCOUNT_OID,ISIN_MIC_OID,BALANCE
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_BALANCE)
	public SP getBalance(SP spin) throws KSPException {
		Balance balance = null;
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();

			Query<?> query = null;
			if (spin.existsKey("OID")) {
				query = session.createQuery("select b from Balance b where b.objid=:objid");
				query.setReadOnly(true);
				query.setParameter("objid", spin.getAsString("OID"));
			}
			else if (spin.existsKey("WITH_SEC_CLASS_CODE")) {

				String queryStr = "select bal from Balance bal, IsinsMic im, Isin isin, SecType st, SecClasses sc "
						+ "where bal.isLast = 'E' and "
						+ "bal.isinMicOid=im.objid and "
						+ "im.isin.objid = isin.objid and "
						+ "bal.accountOid = :accountOid and "
						+ "isin.detClassCode = st.secTypeCode and "
						+ "st.secClassCodeOid = sc.objid ";

				if (spin.existsAndNotBlank("SEC_CLASS_CODE") && spin.getAsString("SEC_CLASS_CODE").equals("F"))
					queryStr += " and (sc.secClassCode like :secCode or sc.secClassCode=:byfCode)";
				else if (spin.existsAndNotBlank("SEC_CLASS_CODE"))
					queryStr += " and sc.secClassCode like :secCode";

				if (spin.existsAndNotBlank("SUB_ACCOUNT_OID"))
					queryStr += " and bal.subAccountOid = :subAccOid";

				query = session.createQuery(queryStr);
				query.setParameter("accountOid", spin.getAsString("ACCOUNT_OID"));

				if (spin.existsAndNotBlank("SEC_CLASS_CODE") && spin.getAsString("SEC_CLASS_CODE").equals("F")) {
					query.setParameter("secCode", spin.getAsString("SEC_CLASS_CODE") + "%");
					query.setParameter("byfCode", "BYF");
				}
				else if (spin.existsAndNotBlank("SEC_CLASS_CODE"))
					query.setParameter("secCode", spin.getAsString("SEC_CLASS_CODE") + "%");

				if (spin.existsAndNotBlank("SUB_ACCOUNT_OID"))
					query.setParameter("subAccOid", spin.getAsString("SUB_ACCOUNT_OID"));

			}
			else if (spin.existsKey("WITH_MBR_ID_SEC_CLASS_CODE")) {

				if (!spin.existsKey("MBR_ID") && !spin.existsKey("SEC_CLASS_CODE")) {
					throw new KSPException("Invalid SP");
				}

				String queryStr = "select bal from Balance bal, IsinsMic im, SubAccount sub, AccsInMbr aim "
						+ "where bal.isLast = 'E' "
						+ "and bal.isinMicOid = im.objid "
						+ "and bal.mbrIdOid = aim.memberByMbrIdOid.objid "
						+ "and bal.accountOid = aim.account.objid "
						+ "and bal.subAccountOid = sub.objid "
						+ "and aim.memberByMbrIdOid.mbrId =:mbrId "
						+ "and im.isin.detClassCode = :secClassCode "
						+ "and bal.balance>0 ";

				query = session.createQuery(queryStr);
				query.setReadOnly(true);

				query.setParameter("mbrId", spin.getAsString("MBR_ID"));
				query.setParameter("secClassCode", spin.getAsString("SEC_CLASS_CODE"));

			}
			else {

				String str = "select b from Balance b where b.isLast = 'E' ";

				if (spin.existsAndNotBlank("ACCOUNT_OID")) {
					str += " and b.accountOid = :accountOid ";
					if (spin.existsAndNotBlank("ISINMIC_OID") || spin.existsAndNotBlank("ISIN_MIC_OID"))
						str += " and b.isinMicOid = :isinMicOid ";
					if (spin.existsAndNotBlank("SUBACCOUNT_OID") || spin.existsAndNotBlank("SUB_ACC_OID"))
						str += " and b.subAccountOid = :subAccountOid ";
					if (spin.existsAndNotBlank("ADD_DEF_CODE_OID"))
						str += " and b.addDefCodeOid = :addDefCodeOid ";
					if (spin.existsAndNotBlank("MBR_ID_OID"))
						str += " and b.mbrIdOid =:mbrIdOid ";
					if (spin.existsKey("BALANCE_GREATER_THAN_ZERO"))
						str += " and b.balance > 0 ";
				}
				else if (spin.existsAndNotBlank("ISINMIC_OID") || spin.existsAndNotBlank("ISIN_MIC_OID")) {
					str += " and b.isinMicOid = :isinMicOid ";
					if (spin.existsAndNotBlank("ADD_DEF_CODE_OID"))
						str += " and b.addDefCodeOid = :addDefCodeOid ";
					if (spin.existsAndNotBlank("SUBACCOUNT_OID") || spin.existsAndNotBlank("SUB_ACC_OID"))
						str += " and b.subAccountOid = :subAccountOid ";
					if (spin.existsKey("BALANCE_GREATER_THAN_ZERO"))
						str += " and b.balance > 0 ";
				}
				else if (spin.existsAndNotBlank("ADD_DEF_CODE_OID")) {
					str += " and b.addDefCodeOid = :addDefCodeOid ";
				}
				else if (spin.existsAndNotBlank("SUB_ACC_OID") || spin.existsAndNotBlank("SUBACCOUNT_OID")) {
					str += " and b.subAccountOid =:subAccountOid ";
				}
				else if (spin.existsAndNotBlank("MBR_ID_OID")) {
					str += " and b.mbrIdOid = :mbrIdOid ";
				}

				if (spin.existsKey("BALANCE"))
					str += " and b.balance >= :balance";

				if (!(spin.existsAndNotBlank("ACCOUNT_OID") &&
						(spin.existsAndNotBlank("ISINMIC_OID") || spin.existsAndNotBlank("ISIN_MIC_OID")) &&
						(spin.existsAndNotBlank("SUBACCOUNT_OID") || spin.existsAndNotBlank("SUB_ACC_OID")) &&
						(spin.existsAndNotBlank("ADD_DEF_CODE_OID"))))
					str += " order by b.isinMicOid , b.addDefCodeOid asc ";

				query = session.createQuery(str);
				query.setReadOnly(true);

				if (spin.existsKey("BALANCE"))
					query.setParameter("balance", BigDecimal.valueOf(0));

				if (spin.existsAndNotBlank("ACCOUNT_OID")) {
					query.setParameter("accountOid", spin.getAsString("ACCOUNT_OID"));

					if (spin.existsAndNotBlank("ISINMIC_OID"))
						query.setParameter("isinMicOid", spin.getAsString("ISINMIC_OID"));
					else if (spin.existsAndNotBlank("ISIN_MIC_OID"))
						query.setParameter("isinMicOid", spin.getAsString("ISIN_MIC_OID"));

					if (spin.existsAndNotBlank("SUBACCOUNT_OID") || spin.existsAndNotBlank("SUB_ACC_OID")) {
						if (spin.existsAndNotBlank("SUBACCOUNT_OID"))
							query.setParameter("subAccountOid", spin.getAsString("SUBACCOUNT_OID"));
						else if (spin.existsAndNotBlank("SUB_ACC_OID"))
							query.setParameter("subAccountOid", spin.getAsString("SUB_ACC_OID"));
					}

					if (spin.existsAndNotBlank("ADD_DEF_CODE_OID"))
						query.setParameter("addDefCodeOid", spin.getAsString("ADD_DEF_CODE_OID"));

					if (spin.existsAndNotBlank("MBR_ID_OID"))
						query.setParameter("mbrIdOid", spin.getAsString("MBR_ID_OID"));
				}
				else if (spin.existsAndNotBlank("ISINMIC_OID") || spin.existsAndNotBlank("ISIN_MIC_OID")) {

					if (spin.existsAndNotBlank("ISINMIC_OID"))
						query.setParameter("isinMicOid", spin.getAsString("ISINMIC_OID"));
					else if (spin.existsAndNotBlank("ISIN_MIC_OID"))
						query.setParameter("isinMicOid", spin.getAsString("ISIN_MIC_OID"));

					if (spin.existsAndNotBlank("ADD_DEF_CODE_OID"))
						query.setParameter("addDefCodeOid", spin.getAsString("ADD_DEF_CODE_OID"));

					if (spin.existsAndNotBlank("SUBACCOUNT_OID") || spin.existsAndNotBlank("SUB_ACC_OID")) {
						if (spin.existsAndNotBlank("SUBACCOUNT_OID"))
							query.setParameter("subAccountOid", spin.getAsString("SUBACCOUNT_OID"));
						else if (spin.existsAndNotBlank("SUB_ACC_OID"))
							query.setParameter("subAccountOid", spin.getAsString("SUB_ACC_OID"));
					}
				}
				else if (spin.existsAndNotBlank("ADD_DEF_CODE_OID")) {
					query.setParameter("addDefCodeOid", spin.getAsString("ADD_DEF_CODE_OID"));
				}
				else if (spin.existsAndNotBlank("SUBACCOUNT_OID") || spin.existsAndNotBlank("SUB_ACC_OID")) {
					if (spin.existsAndNotBlank("SUBACCOUNT_OID"))
						query.setParameter("subAccountOid", spin.getAsString("SUBACCOUNT_OID"));
					else if (spin.existsAndNotBlank("SUB_ACC_OID"))
						query.setParameter("subAccountOid", spin.getAsString("SUB_ACC_OID"));
				}
				else if (spin.existsAndNotBlank("MBR_ID_OID")) {
					query.setParameter("mbrIdOid", spin.getAsString("MBR_ID_OID"));
				}
				else {
					throw new KSPException("Invalid SP");
				}
			}

			if (!spin.existsKey("GET_ALL_BALANCES")) {
				List<?> list = query.list();
				spout.put("BALANCE_COUNT", 0);
				spout.put("TOTAL_BALANCE", new BigDecimal(-1));

				if (list.size() > 0) {

					balance = (Balance) list.get(0);
					spout.put("EXIST", "Y");
					spout.put("OID", balance.getObjid());
					spout.put("ADD_DEF_CODE_OID", balance.getAddDefCodeOid());
					spout.put("ACCOUNT_OID", balance.getAccountOid());
					spout.put("SUBACCOUNT_OID", balance.getSubAccountOid());
					spout.put("MEMBER_ID_OID", balance.getMbrIdOid());
					spout.put("MBR_ID_OID", balance.getMbrIdOid());
					spout.put("ISIN_MIC_OID", balance.getIsinMicOid());
					spout.put("IS_LAST", balance.getIsLast());
					spout.put("BALANCE", balance.getBalance().toString());
					spout.put("BALANCE_COUNT", 1);
					spout.put("TOTAL_BALANCE", balance.getBalance().toString());
					spout.put("VALID_FROM", MKKDateTimeUtil.formatAsMKKDate(balance.getValidFrom()));
					spout.put("VALID_TO", MKKDateTimeUtil.formatAsMKKDate(balance.getValidTo()));
				}
			}
			else {
				List<?> list = query.list();
				int balanceCount = list.size();
				spout.put("BALANCE_COUNT", balanceCount);
				spout.put("TOTAL_BALANCE", new BigDecimal(-1));
				BigDecimal totalBalance = new BigDecimal(0);
				for (int i = 0; i < balanceCount; i++) {
					balance = (Balance) list.get(i);
					spout.put("EXIST", "Y");
					spout.put("BALANCE", i, "OID", balance.getObjid());
					spout.put("BALANCE", i, "ADD_DEF_CODE_OID", balance.getAddDefCodeOid());
					spout.put("BALANCE", i, "ACCOUNT_OID", balance.getAccountOid());
					spout.put("BALANCE", i, "SUBACCOUNT_OID", balance.getSubAccountOid());
					spout.put("BALANCE", i, "MEMBER_ID_OID", balance.getMbrIdOid());
					spout.put("BALANCE", i, "MBR_ID_OID", balance.getMbrIdOid());
					spout.put("BALANCE", i, "ISIN_MIC_OID", balance.getIsinMicOid());
					spout.put("BALANCE", i, "IS_LAST", balance.getIsLast());
					spout.put("BALANCE", i, "BALANCE", balance.getBalance().toString());
					spout.put("BALANCE", i, "VALID_FROM", MKKDateTimeUtil.formatAsMKKDate(balance.getValidFrom()));
					spout.put("BALANCE", i, "VALID_TO", MKKDateTimeUtil.formatAsMKKDate(balance.getValidTo()));
					totalBalance = totalBalance.add(balance.getBalance());
				}
				if (balanceCount > 0)
					spout.put("TOTAL_BALANCE", totalBalance);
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
	 * <b>Servis adi: </b>BALANCE_GET_SUBACCOUNT_BALANCES <br>
	 * <b>Amac: </b>Alt hesaba göre son bakiyeleri döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>SUBACCOUNT_OID
	 * </ul>
	 * <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>BALANCE table (OID,ADD_DEF_CODE_OID,ACCOUNT_OID,SUBACCOUNT_OID,ISIN_MIC_OID,BALANCE)
	 * <li>BALANCE_COUNT Kayıt Sayısı
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BALANCE_GET_SUBACCOUNT_BALANCES)
	public SP getSubAccountBalances(SP spin) throws KSPException {
		SP spout = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {
			String balanceHint = CacheUtil.getGeneralParamByKeyCode("GET_SUBACCOUNT_BALANCES_HINT", "").getKeyValue();
			StringBuilder sqlBuffer = new StringBuilder();
			sqlBuffer.append(" select ");
			if (!spin.existsKey("VALID_FROM"))
				sqlBuffer.append(balanceHint);
			sqlBuffer.append(
					" objid,add_def_code_oid,csd_acc_id_oid,sub_acc_code_oid,isin_mic_oid,balance,mbr_id_oid from BALANCES b where B.IS_LAST = ? ");
			sqlBuffer.append(" and B.BALANCE > 0 ");
			sqlBuffer.append(" and B.SUB_ACC_CODE_OID = ? ");
			if (spin.existsKey("VALID_FROM"))
				sqlBuffer.append(" and B.BAL_TARIH >= to_date(?, 'YYYYMMDD') ");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlBuffer.toString());
			pstmt.setString(1, InstructionConstants.LAST_BALANCE);
			pstmt.setString(2, spin.getAsString("SUBACCOUNT_OID"));
			if (spin.existsKey("VALID_FROM"))
				pstmt.setString(3, spin.getAsString("VALID_FROM"));
			result = pstmt.executeQuery();
			int i = 0;
			while (result.next()) {
				spout.put("BALANCE", i, "OID", result.getString("objid"));
				spout.put("BALANCE", i, "ADD_DEF_CODE_OID", result.getString("add_def_code_oid"));
				spout.put("BALANCE", i, "ACCOUNT_OID", result.getString("csd_acc_id_oid"));
				spout.put("BALANCE", i, "SUBACCOUNT_OID", result.getString("sub_acc_code_oid"));
				spout.put("BALANCE", i, "ISIN_MIC_OID", result.getString("isin_mic_oid"));
				spout.put("BALANCE", i, "BALANCE", result.getString("balance"));
				spout.put("BALANCE", i, "MBR_ID_OID", result.getString("mbr_id_oid"));
				i++;
			}
			spout.put("BALANCE_COUNT", i);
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

	/**
	 * <b>Servis adi: </b>INSTRUCTION_GET_ACCOUNT_IN_MEMBER_BALANCE <br>
	 * <b>Amac: </b>Hesap, ISIN_MIC, Alt Hesap ve Ek Tanım'a göre bakiye toplamlarını döner. Alt Hesap girilmezse tum Alt Hesaplara gore calisiyor. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>MEMBER_CODE, ACCOUNT_ID, SUBACCOUNT_ID
	 * </ul>
	 * <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>BALANCE table (MIC, ISIN, ADD_DEF_CODE, BALANCE)
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_ACCOUNT_IN_MEMBER_BALANCE)
	public SP getAccountInMemberBalance(SP spin)
			throws KSPException {
		// Inputs MEMBER_CODE, ACCOUNT_ID, SUBACCOUNT_ID
		Session session = null;
		SP spout = new SP();
		String sqlStr = "";

		try {
			session = HibernateUtil.getSession();
			sqlStr = "select "
					+ " sec.mic.mic,"
					+ " sec.isin.isin,"
					+ " add.addDefCode,"
					+ " sum(bal.balance), "
					+ " aim.memberByMbrIdOid.mbrId,  "
					+ " sub.subAccCode "
					+ "from AccsInMbr aim, "
					+ " Balance bal,"
					+ " SubAccount sub,"
					+ " SecAdditionalDef add,"
					+ " SecClasses sc,"
					+ " SecType st,"
					+ " IsinsMic sec "
					+ "where bal.isLast = 'E' "
					+ "and aim.account.objid=bal.accountOid "
					+ "and bal.subAccountOid=sub.objid "
					+ "and bal.addDefCodeOid=add.objid "
					+ "and bal.isinMicOid=sec.objid "
					+ "and sec.isin.detClassCode=st.secTypeCode "
					+ "and sc.objid=st.secClassCodeOid "
					+ "and aim.mbrAccNo=:myAccountNo ";

			if (spin.existsAndNotBlank("MEMBER_CODE"))
				sqlStr += "and aim.memberByMbrIdOid.mbrId=:myMbrID ";
			if (spin.existsAndNotBlank("SUBACCOUNT_ID"))
				sqlStr += "and sub.subAccCode=:subAccount ";
			if (spin.existsKey("SEC_CLASS_CODE"))
				sqlStr += "and sc.secClassCode=:secClassCode ";
			if (spin.existsAndNotBlank("ISIN"))
				sqlStr += "and sec.isin.isin=:isin ";
			if (spin.existsAndNotBlank("ADD_DEF_CODE"))
				sqlStr += "and add.addDefCode = :addDefCode ";

			sqlStr += "group by aim.memberByMbrIdOid.mbrId, sec.mic.mic,"
					+ "sec.isin.isin,add.addDefCode,sub.subAccCode "
					+ "order by aim.memberByMbrIdOid.mbrId, sub.subAccCode, sec.mic.mic, sec.isin.isin ";

			Query<?> query = session.createQuery(sqlStr);

			query.setParameter("myAccountNo", spin.getAsString("ACCOUNT_ID"));
			if (spin.existsAndNotBlank("MEMBER_CODE"))
				query.setParameter("myMbrID", spin.getAsString("MEMBER_CODE"));
			if (spin.existsAndNotBlank("SUBACCOUNT_ID"))
				query.setParameter("subAccount", spin.getAsString("SUBACCOUNT_ID"));
			if (spin.existsKey("SEC_CLASS_CODE"))
				query.setParameter("secClassCode", spin.getAsString("SEC_CLASS_CODE"));
			if (spin.existsAndNotBlank("ISIN"))
				query.setParameter("isin", spin.getAsString("ISIN"));
			if (spin.existsAndNotBlank("ADD_DEF_CODE"))
				query.setParameter("addDefCode", spin.getAsString("ADD_DEF_CODE"));

			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);

				spout.put("BALANCE", i, "MIC", row[0].toString());
				spout.put("BALANCE", i, "ISIN", row[1].toString());
				spout.put("BALANCE", i, "ADD_DEF_CODE", row[2].toString());
				spout.put("BALANCE", i, "BALANCE", row[3].toString());
				spout.put("BALANCE", i, "MBR_ID", row[4].toString());
				spout.put("BALANCE", i, "SUB_ACC_CODE", row[5].toString());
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
	 * <b>Servis adi: </b>INSTRUCTION_GET_ACCOUNT_IN_MEMBER_BALANCE_SUB <br>
	 * <b>Amac: </b>Hesap, ISIN_MIC, Alt Hesap ve Ek Tanım'a göre bakiye toplamlarını döner. Alt Hesap girilmezse tum Alt Hesaplara gore calisiyor. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>MEMBER_CODE, ACCOUNT_ID, SUBACCOUNT_ID
	 * </ul>
	 * <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>BALANCE table (MIC, ISIN, ADD_DEF_CODE, BALANCE, SUB_ACCOUNT)
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_ACCOUNT_IN_MEMBER_BALANCE_SUB)
	public SP getAccountInMemberBalanceSub(SP spin) throws KSPException {
		// Inputs MEMBER_CODE, ACCOUNT_ID, SUBACCOUNT_ID
		Session session = null;
		SP spout = new SP();
		String sqlStr = "";

		try {
			session = HibernateUtil.getSession();
			sqlStr = "select  sec.mic.mic,"
					+ " sec.isin.isin,"
					+ " add.addDefCode,"
					+ " sum(bal.balance), "
					+ " sub.subAccCode "
					+ "from AccsInMbr aim, "
					+ " Balance bal,"
					+ " SubAccount sub,"
					+ " SecAdditionalDef add,"
					+ " SecClasses sc,"
					+ " SecType st,"
					+ " IsinsMic sec "
					+ "where bal.isLast = 'E' "
					+ "and aim.account.objid=bal.accountOid "
					+ "and bal.subAccountOid=sub.objid "
					+ "and bal.addDefCodeOid=add.objid "
					+ "and bal.isinMicOid=sec.objid "
					+ "and sec.isin.detClassCode=st.secTypeCode "
					+ "and sc.objid=st.secClassCodeOid "
					+ "and aim.memberByMbrIdOid.mbrId=:myMbrID "
					+ "and aim.mbrAccNo=:myAccountNo ";
			if (spin.existsAndNotBlank("SUBACCOUNT_ID"))
				sqlStr += "and sub.subAccCode=:subAccount ";
			if (spin.existsKey("SEC_CLASS_CODE"))
				sqlStr += "and sc.secClassCode=:secClassCode ";
			sqlStr += "group by sec.mic.mic,"
					+ "sec.isin.isin, add.addDefCode, sub.subAccCode "
					+ "order by sec.mic.mic, sec.isin.isin";

			Query<?> query = session.createQuery(sqlStr);

			query.setParameter("myMbrID", spin.getAsString("MEMBER_CODE"));
			query.setParameter("myAccountNo", spin.getAsString("ACCOUNT_ID"));
			if (spin.existsAndNotBlank("SUBACCOUNT_ID"))
				query.setParameter("subAccount", spin.getAsString("SUBACCOUNT_ID"));
			if (spin.existsKey("SEC_CLASS_CODE"))
				query.setParameter("secClassCode", spin.getAsString("SEC_CLASS_CODE"));

			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);

				spout.put("BALANCE", i, "MIC", row[0].toString());
				spout.put("BALANCE", i, "ISIN", row[1].toString());
				spout.put("BALANCE", i, "ADD_DEF_CODE", row[2].toString());
				spout.put("BALANCE", i, "BALANCE", row[3].toString());
				spout.put("BALANCE", i, "SUB_ACCOUNT", row[4].toString());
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
	 * <b>Servis adi: </b>INSTRUCTION_GET_ACCOUNT_IN_MEMBER_BALANCE_BY_YTL <br>
	 * <b>Amac: </b>Alt Hesaba göre küsürlü olan bakiyeleri istenen azami satır sayısında döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>SUB_ACC_CODE, MAX_ROW_COUNT </ul <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>BALANCE table (MBR_OID, MBR_ID, MBR_ACC_NO, ISIN_MIC_OID, ADD_DEF_CODE_OID, BALANCE)
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_ACCOUNT_IN_MEMBER_BALANCE_BY_YTL)
	public SP getAccountInMemberBalanceByYtl(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		Query<?> query = null;
		List<?> list = null;

		try {
			session = HibernateUtil.getSession();

			String addDefCodeParam = spin.getAsString("ADD_DEF_CODE_PARAM");
			String secClassCodeOid = spin.getAsString("SEC_CLASS_CODE_OID");
			String subAccountOid = spin.getAsString("SUB_ACC_CODE_OID");
			String mbrIdOid = spin.getAsString("MBR_ID_OID");
			String csdAccIdOid = spin.getAsString("CSD_ACC_ID_OID");

			String sqlStr = "select " +
					"b.mbrIdOid, b.accountOid ,b.isinMicOid, b.addDefCodeOid, b.balance " +
					"from  " +
					"Balance b ";

			if (!"".equals(secClassCodeOid))
				sqlStr += " , IsinsMic im, SecClasses sc, SecType st ";
			if (!"".equals(addDefCodeParam))
				sqlStr += " , SecAdditionalDef sad ";

			sqlStr += "where " +
					"b.isLast = 'E' " +
					"and b.balance > 0 " +
					"and b.mbrIdOid = :mbrIdOid " +
					"and b.subAccountOid = :subaccoid " +
					"and substr(b.balance - trunc(b.balance),4,1) > 0 " +
					"and b.accountOid <> :accountOid ";

			if (!"".equals(secClassCodeOid))
				sqlStr += "and b.isinMicOid = im.objid " +
						"and im.isin.detClassCode = st.secTypeCode " +
						"and st.secClassCodeOid = sc.objid " +
						"and sc.objid=:secClassCodeOid ";

			if (!"".equals(addDefCodeParam))
				sqlStr += "and b.addDefCodeOid=sad.objid " +
						"and sad.openCloseFlag=:addDefCodeParam ";

			query = session.createQuery(sqlStr);

			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("accountOid", csdAccIdOid);
			query.setParameter("subaccoid", subAccountOid);
			if (!"".equals(addDefCodeParam))
				query.setParameter("addDefCodeParam", addDefCodeParam);
			if (!"".equals(secClassCodeOid))
				query.setParameter("secClassCodeOid", secClassCodeOid);

			list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				spout.put("BALANCE", i, "MBR_OID", row[0].toString());
				spout.put("BALANCE", i, "CSD_ACC_ID_OID", row[1].toString());
				spout.put("BALANCE", i, "ISIN_MIC_OID", row[2].toString());
				spout.put("BALANCE", i, "ADD_DEF_CODE_OID", row[3].toString());
				spout.put("BALANCE", i, "BALANCE", row[4].toString());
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
	 * <b>Servis adi: </b>MKK_INST_UPDATE_BALANCE <br>
	 * <b>Amac: </b>Balanceların Update Edilmesi içindir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>MKK_INST_INCREASE veya MKK_INST_DECREASE veya MKK_INST_SET_BALANCE
	 * <li>MKK_INST_ACC_OID, MKK_INST_SUB_ACC_OID, MKK_INST_ADD_DEF_CODE_OID, MKK_INST_ISINS_MIC_OID, MKK_INST_BALANCE
	 * </ul>
	 * <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>MKK_INST_BALANCE_OID
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.MKK_INST_UPDATE_BALANCE)
	public SP updateBalance(SP inSp) throws KSPException {
		SP outSp = null;
		int RETRY_COUNT = 100;

		try {
			RETRY_COUNT = inSp.existsKey("RETRY_COUNT") ? Integer.parseInt(inSp.getAsString("RETRY_COUNT"))
					: Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("UPDATE_BALANCE_RETRY_COUNT", "100").getKeyValue());
			inSp.put("RETRY_COUNT", RETRY_COUNT);
			outSp = updateBalanceProcess(inSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	public SP updateBalanceProcess(SP inSp) throws KSPException {
		Connection conn = null;
		SP outSp = new SP();
		
		long currentTime = System.currentTimeMillis();
		int retryIndex   = 0;
		try {
			if (!inSp.existsKey("RETRY_COUNT") && !inSp.existsKey("MKK_INST_INCREASE") && !inSp.existsKey("MKK_INST_DECREASE") && !inSp.existsKey("MKK_INST_SET_BALANCE")) 
				throw new KSPException("MKK_INST_INCREASE, MKK_INST_DECREASE veya MKK_INST_SET_BALANCE keylerinden hiçbiri gelmedi!");
			
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			
			int lockRetryCount    = inSp.get("RETRY_COUNT").toInteger();
			String accountOid     = inSp.getAsString("MKK_INST_ACC_OID");
			String instCodeOid    = inSp.existsKey("MKK_INST_CODE_OID") ? inSp.getAsString("MKK_INST_CODE_OID") : "";
			
			if (StringUtils.equals(KSPConstants.EVET, CacheUtil.getGeneralParamValue("INSTANT_BALANCE_UPDATE_RUN_ONCE", KSPConstants.HAYIR)))
			{
				if(StringUtils.isNotBlank(instCodeOid))
				{
					InstructionCode instCode = CacheHelper.getCacheByOid(instCodeOid, InstructionCode.class);
					if(StringUtils.equals(instCode.getWaitAlgorithm(), "ONCE")) {
						lockRetryCount = 1;
					}
				}
			}
			
			String subAccOid      = inSp.getAsString("MKK_INST_SUB_ACC_OID");
			String addDefCodeOid  = inSp.getAsString("MKK_INST_ADD_DEF_CODE_OID");
			String isinsMicOid    = inSp.getAsString("MKK_INST_ISINS_MIC_OID");
			String amount         = inSp.getAsString("MKK_INST_BALANCE");
			String instructionOid = inSp.existsAndNotBlank("MKK_INST_OID") ? inSp.getAsString("MKK_INST_OID") : "";
			String balanceOid     = null;
			BigDecimal balancePrevAmount = new BigDecimal("0");
			BigDecimal balanceNextAmount = new BigDecimal(amount);
			String type = (inSp.existsKey("MKK_INST_INCREASE") ? "I" : inSp.existsKey("MKK_INST_DECREASE") ? "D" : "I");
			SP mkkBalanceOutSP;
			String today = new MKKDateTime(true).toDateString();
			
			if (inSp.existsKey("MKK_INST_TODAY"))
				today = inSp.getAsString("MKK_INST_TODAY");

			if (inSp.existsKey("MKK_INST_SET_BALANCE")) {
				inSp.remove("MKK_INST_SET_BALANCE");
				inSp.put("MKK_INST_INCREASE", "");
			}

			MkkLogger.log(MkkLevel.INFO, "updateBalanceProcess_BALANCE_1: " + " accountOid: " + accountOid + " subAccOid: " + subAccOid + " addDefCodeOid: " + addDefCodeOid + " isinsMicOid: " + isinsMicOid + " amount: " + amount);

			String newBalanceOid = null;
			String oldBalanceOid = null;

			while (lockRetryCount > 0) {
				retryIndex++;

				try {
					SP mkkBalanceSP = new SP();
					mkkBalanceSP.put("ACCOUNT_OID", accountOid);
					mkkBalanceSP.put("SUB_ACC_OID", subAccOid);
					mkkBalanceSP.put("ISIN_MIC_OID", isinsMicOid);
					mkkBalanceSP.put("ADD_DEF_CODE_OID", addDefCodeOid);
					mkkBalanceSP = getBalanceByAnsiSQL(conn, mkkBalanceSP);

					if (mkkBalanceSP.existsKey("OID")) {

						oldBalanceOid = mkkBalanceSP.getAsString("OID");

						if (mkkBalanceSP.getAsString("VALID_FROM").equals(today)) {
							MkkLogger.log(MkkLevel.INFO,
									"updateBalanceProcess_BALANCE_2: " + " exist_balance_oid: " + oldBalanceOid + " accountOid: "
											+ accountOid + " subAccOid: " + subAccOid + " addDefCodeOid: " + addDefCodeOid + " isinsMicOid: " + isinsMicOid);
							
							mkkBalanceOutSP   = updateMkkBalanceByAnsiSQL(conn, mkkBalanceSP, new BigDecimal(amount), today, type, InstructionConstants.LAST_BALANCE);
							balanceOid        = mkkBalanceOutSP.getAsString("BALANCE_OID");
							balancePrevAmount = new BigDecimal(mkkBalanceOutSP.getAsString("PREV_AMOUNT"));
							balanceNextAmount = new BigDecimal(mkkBalanceOutSP.getAsString("NEXT_AMOUNT"));
						}
						else {
							SP balanceSP = new SP();
							
							BigDecimal resultAmount  = null;
							BigDecimal balanceAmount = mkkBalanceSP.get("BALANCE").toBigDecimal();
							
							balanceSP.putAll(inSp);
							balanceSP.put("MKK_BALANCE_MBR_ID_OID", mkkBalanceSP.getAsString("MKK_BALANCE_MBR_ID_OID"));

							if (type.equals("I")) {
								resultAmount = balanceAmount.add(new BigDecimal(amount));
								balanceSP.put("MKK_INST_BALANCE", resultAmount);
							}
							else {

								resultAmount = balanceAmount.subtract(new BigDecimal(amount));

								if (resultAmount.compareTo(new BigDecimal(0)) < 0)
									throw new KSPException(ErrorConstants.B065_errorCode, "Bakiye Yetersiz");

								balanceSP.put("MKK_INST_BALANCE", resultAmount);
							}
							newBalanceOid = newMkkBalanceByAnsiSQL(conn, balanceSP);
							
							MkkLogger.log(MkkLevel.INFO,
									"updateBalanceProcess_BALANCE_3: " + "exist_balance_oid: " + oldBalanceOid + " new_balance_oid: " + newBalanceOid + " amount: "
											+ balanceSP.getAsString("MKK_INST_BALANCE") + " accountOid: " + accountOid + " subAccOid: " + subAccOid
											+ " addDefCodeOid: " + addDefCodeOid + " isinsMicOid: " + isinsMicOid);

							updateMkkBalanceByAnsiSQL(conn, mkkBalanceSP, balanceAmount, today, "", InstructionConstants.OLD_BALANCE); // old balance
							
							balanceOid        = newBalanceOid;
							balancePrevAmount = balanceAmount;
							balanceNextAmount = resultAmount;
						}
					}
					else {
						SP balanceSP = new SP();
						balanceSP.putAll(inSp);
						
						if (type.equals("D"))
							throw new KSPException(ErrorConstants.B065_errorCode, "Bakiye Yetersiz");
						
						newBalanceOid     = newMkkBalanceByAnsiSQL(conn, balanceSP);
						balanceOid        = newBalanceOid;
						balancePrevAmount = new BigDecimal("0");
						balanceNextAmount = new BigDecimal(amount);
						
						MkkLogger.log(MkkLevel.INFO,
								"updateBalanceProcess_BALANCE_5: " + " new_balance_oid: " + newBalanceOid + " amount: "
										+ balanceSP.getAsString("MKK_INST_BALANCE") + " accountOid: " + accountOid + " subAccOid: " + subAccOid
										+ " addDefCodeOid: " + addDefCodeOid + " isinsMicOid: " + isinsMicOid);
					}

					break; // balance process successfully completed at this point
				}
				catch (Exception e) {
					if (e instanceof KSPException) {
						
						String errorCode = ((KSPException) e).getCode();
						
						if (errorCode.equals(ErrorConstants.X004_errorCode) || errorCode.equals(ErrorConstants.X013_errorCode) || errorCode.equals(ErrorConstants.X015_errorCode)) {
							lockRetryCount = lockRetryCount - 1;
							
							if (lockRetryCount == 0) 
								ExceptionHandler.throwException(e);
							
							else {
								Long waitTime = calculateWaitTime(instCodeOid, retryIndex).longValue();
								
								MkkLogger.log(MkkLevel.INFO, "updateBalanceProcess --> WaitTime for InstOid : " + instructionOid + " InstructionCodeOid : " + instCodeOid + " Index : " + retryIndex + " CalculatedValue : " + waitTime);
								
								Thread.sleep(waitTime);
								
								continue;
							}
						}
						else
							ExceptionHandler.throwException(e);
					}
					else
						ExceptionHandler.throwException(e);
				}
			}

			// For BalanceLog
			SP balanceLogSP = new SP();
			balanceLogSP.put("BALANCE_OID",               balanceOid);
			balanceLogSP.put("PREV_BALANCE_OID",          oldBalanceOid);
			balanceLogSP.put("MKK_INST_OID",              instructionOid);
			balanceLogSP.put("MKK_INST_ISINS_MIC_OID",    isinsMicOid);
			balanceLogSP.put("PREV_AMOUNT",               balancePrevAmount);
			balanceLogSP.put("NEXT_AMOUNT",               balanceNextAmount);
			balanceLogSP.put("OP_DATE",                   MKKDateTimeUtil.formatAsDateTimeDot());
			balanceLogSP.put("OP_TYPE",                   type);
			balanceLogSP.put("AMOUNT",                    amount);
			balanceLogSP.put("MKK_INST_ACC_OID",          accountOid);
			balanceLogSP.put("MKK_INST_SUB_ACC_OID",      subAccOid);
			balanceLogSP.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
			balanceLogSP.put("MKK_INST_ISINS_MIC_OID",    isinsMicOid);
			balanceLogSP.put("MKK_INST_BALANCE",          amount);
			balanceLogSP.put("MKK_INST_CODE_OID",         instCodeOid);
			balanceLogSP.put("MKK_INST_DONT_ADD_ELUS_BALANCE_LOG", inSp.existsAndNotBlank("MKK_INST_DONT_ADD_ELUS_BALANCE_LOG") ? inSp.get("MKK_INST_DONT_ADD_ELUS_BALANCE_LOG").toBoolean() : false);
			
			if (inSp.existsAndNotBlank("MKK_INST_DATE"))
				balanceLogSP.put("MKK_INST_DATE", inSp.getAsString("MKK_INST_DATE"));

			if (inSp.existsAndNotBlank("MKK_INST_FROM_ACC_OID"))
				balanceLogSP.put("MKK_INST_FROM_ACC_OID", inSp.getAsString("MKK_INST_FROM_ACC_OID"));
			
			outSp.put(KSPConstants.BALANCE_LOG_SP_KEY, balanceLogSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(conn);
			
			outSp.put("PROCESS_WAIT_TIME", System.currentTimeMillis() - currentTime);
			outSp.put("TRY_COUNT", retryIndex);
		}
		
		return outSp;
	}

	public BigDecimal calculateWaitTime(String instCodeOid, int tryCount) throws KSPException {
		
		try {

			String defaultMeanWaitTime = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_ANALYSE_DEFAULT_MEAN_WAIT_TIME", "1000").getKeyValue();

			if (StringUtils.isEmpty(instCodeOid))
				return new BigDecimal(defaultMeanWaitTime);
			
			InstructionCode instCode = CacheHelper.getCacheByOid(instCodeOid, InstructionCode.class);

			if (null == instCode.getAnalysable() || instCode.getAnalysable().equals("0"))
				return new BigDecimal(defaultMeanWaitTime);

			BigDecimal waitCoefficient = instCode.getWaitCoefficient() == null ? new BigDecimal(1) : new BigDecimal(instCode.getWaitCoefficient());

			String meanWaitTime = instCode.getMeanWaitTime();
			if (meanWaitTime == null || meanWaitTime.equals("0.000"))
				meanWaitTime = defaultMeanWaitTime;

			BigDecimal waitTime;

			if ((instCode.getAnalysable() != null && instCode.getAnalysable().equals("1")))
				waitTime = new BigDecimal(tryCount).multiply(new BigDecimal(defaultMeanWaitTime));
			else {
				switch (instCode.getWaitAlgorithm()) {
				case InstructionConstants.ALGORITHM_LINEAR:
					waitTime = waitCoefficient.multiply(new BigDecimal(tryCount).multiply(new BigDecimal(meanWaitTime)));
					break;
				case InstructionConstants.ALGORITHM_QUADRATIC:
					waitTime = waitCoefficient.pow(2).multiply(new BigDecimal(tryCount)).multiply(new BigDecimal(meanWaitTime));
					break;
				default:
					waitTime = waitCoefficient.multiply(new BigDecimal(tryCount).multiply(new BigDecimal(meanWaitTime)));
				}
			}

			return waitTime;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;

	}

	public static SP getBalanceByAnsiSQL(Connection conn, SP balanceSP) throws KSPException {
		PreparedStatement stat = null;
		ResultSet rs = null;
		String balanceOid = null;
		String validFrom = "";
		BigDecimal balance = null;
		SP outSP = new SP();
		try {
			outSP.put("ACCOUNT_OID", balanceSP.getAsString("ACCOUNT_OID"));
			outSP.put("SUB_ACC_OID", balanceSP.getAsString("SUB_ACC_OID"));
			outSP.put("ADD_DEF_CODE_OID", balanceSP.getAsString("ADD_DEF_CODE_OID"));
			outSP.put("ISIN_MIC_OID", balanceSP.getAsString("ISIN_MIC_OID"));
			
			stat = conn.prepareStatement("select objid, bal_tarih, balance, mbr_id_oid from balances where IS_LAST = ? and CSD_ACC_ID_OID = ? and SUB_ACC_CODE_OID = ? and ADD_DEF_CODE_OID = ? and ISIN_MIC_OID = ?");
			stat.setString(1, "E");
			stat.setString(2, balanceSP.getAsString("ACCOUNT_OID"));
			stat.setString(3, balanceSP.getAsString("SUB_ACC_OID"));
			stat.setString(4, balanceSP.getAsString("ADD_DEF_CODE_OID"));
			stat.setString(5, balanceSP.getAsString("ISIN_MIC_OID"));
			rs = stat.executeQuery();
			if (rs.next()) {
				balanceOid = rs.getString(1);
				validFrom = MKKDateTimeUtil.formatAsMKKDate(rs.getDate(2));
				balance = rs.getBigDecimal(3);

				outSP.put("OID", balanceOid);
				outSP.put("BALANCE", balance);
				outSP.put("VALID_FROM", validFrom);
				outSP.put("MKK_BALANCE_MBR_ID_OID", rs.getString(4));
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(stat);
		}
		
		return outSP;
	}

	public static String newMkkBalanceByAnsiSQL(Connection conn, SP balanceSP) throws KSPException {
		PreparedStatement stat = null;
		ResultSet rs = null;
		String objid = "";

		try {
			String today = new MKKDateTime(true).toDateString();
			
			if (balanceSP.existsKey("MKK_INST_TODAY"))
				today = balanceSP.getAsString("MKK_INST_TODAY");

			String accountOid       = balanceSP.getAsString("MKK_INST_ACC_OID");
			String subAccOid        = balanceSP.getAsString("MKK_INST_SUB_ACC_OID");
			String addDefCodeOid    = balanceSP.getAsString("MKK_INST_ADD_DEF_CODE_OID");
			String isinsMicOid      = balanceSP.getAsString("MKK_INST_ISINS_MIC_OID");
			String amount           = balanceSP.getAsString("MKK_INST_BALANCE");
			String mbrIdOid         = balanceSP.existsAndNotEmpty("MKK_BALANCE_MBR_ID_OID") ? balanceSP.getAsString("MKK_BALANCE_MBR_ID_OID") : getAccount(accountOid).getAsString("MBR_ID_OID");
			java.sql.Date validFrom = new java.sql.Date(MKKDateTimeUtil.parseMKKDateFormattedString(today).getTime());
			java.sql.Date validTo   = new java.sql.Date(MKKDateTimeUtil.parseMKKDateFormattedString(InstructionConstants.year2092).getTime());

			MkkLogger.log(MkkLevel.INFO,
			   		"BalanceUtil - newMkkBalance_BEFORE : " + objid + " AccountOid : " + accountOid + " AddDefCodeOid : " + addDefCodeOid
				  + " Balance : " + amount + " IsinMicOid: " + isinsMicOid + " MbrIdOid : " + mbrIdOid + " SubAccCodeOid : " + subAccOid
				  + " BalTarih : " + validFrom + " ValidUntil : " + validTo + " IsLast : " + InstructionConstants.LAST_BALANCE);

			stat = conn.prepareStatement("insert into BALANCES (OBJID, CSD_ACC_ID_OID, SUB_ACC_CODE_OID, ADD_DEF_CODE_OID, ISIN_MIC_OID, " +
					"BALANCE, BAL_TARIH, IS_LAST, VALID_UNTIL, MBR_ID_OID) values (sys_guid(), ?, ?, ?, ?, ?, ?, ?, ?, ?) ", new String[] { "objid" });

			stat.setString(1, accountOid);
			stat.setString(2, subAccOid);
			stat.setString(3, addDefCodeOid);
			stat.setString(4, isinsMicOid);
			stat.setBigDecimal(5, new BigDecimal(amount));
			stat.setDate(6, validFrom);
			stat.setString(7, InstructionConstants.LAST_BALANCE);
			stat.setDate(8, validTo);
			stat.setString(9, mbrIdOid);

			if (stat.executeUpdate() > 0) {
				rs = stat.getGeneratedKeys();
				if (rs != null && rs.next())
					objid = rs.getString(1);
			}

			if (objid.equals(""))
				throw new KSPException(ErrorConstants.X015_errorCode, "New balance insert failed...!");

			MkkLogger.log(MkkLevel.INFO,
					"BalanceUtil - newMkkBalance_END : " + objid + " AccountOid : " + accountOid + " AddDefCodeOid : " + addDefCodeOid + " Balance : "
							+ amount + " IsinMicOid: " + isinsMicOid + " MbrIdOid : " + mbrIdOid + " SubAccCodeOid : " + subAccOid + " BalTarih : "
							+ validFrom + " ValidUntil : " + validTo + " IsLast : " + InstructionConstants.LAST_BALANCE);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "newMkkBalanceByAnsiSQL; ERROR_BALANCE_NEW_INSERT : ", e);
			
			throw new KSPException(ErrorConstants.X015_errorCode, "New Balance insert error: {0} ", new String[] { e.getMessage() });
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(stat);
		}
		
		return objid;
	}

	public static SP updateMkkBalanceByAnsiSQL(Connection conn, SP balanceSP, BigDecimal amount, String validDate, String type, String isLast) throws KSPException {

		PreparedStatement stat = null;
		ResultSet rs           = null;
		
		SP balanceOutSP = new SP();
		
		BigDecimal balanceAmount    = null;
		BigDecimal balanceNetAmount = null;
		
		String balanceOid = balanceSP.getAsString("OID");
		String logPrefix  = String.format("updateMkkBalanceByAnsiSQL [ %s ] >> ", balanceOid);
		
		try {
			MkkLogger.log(MkkLevel.INFO, logPrefix + "amount: " + amount + ", type: " + type + ", isLast : " + isLast);
			
			java.sql.Date date = new java.sql.Date(MKKDateTimeUtil.parseMKKDateFormattedString(validDate).getTime());

			balanceAmount = null;
			balanceNetAmount = null;

			if (isLast.equals(InstructionConstants.LAST_BALANCE) && !(balanceSP.getAsString("VALID_FROM").equals(new MKKDateTime(true).toDateString()))) 
				throw new KSPException(ErrorConstants.X013_errorCode, "Update Balance Date Wrong; balance oid: {0}, bal_tarih: {1} ", new String[] { balanceOid, balanceSP.getAsString("VALID_FROM") });
			
			try {
				stat = conn.prepareStatement("select balance from balances where objid = ? for update nowait ");
				stat.setString(1, balanceOid);
				rs = stat.executeQuery();

				if (rs.next())
					balanceAmount = rs.getBigDecimal(1);
				else
					throw new KSPException(ErrorConstants.X004_errorCode, "Kayıt kilitleme hatası.");
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.X004_errorCode, "Kayıt kilitleme hatası.");
			}
			finally {
				JdbcUtil.close(rs);
				JdbcUtil.close(stat);
			}

			if (balanceAmount.compareTo(amount) < 0 && type.equals("D"))
				throw new KSPException(ErrorConstants.B065_errorCode, "Bakiye Yetersiz");

			int index = 1;

			if (isLast.equals(InstructionConstants.OLD_BALANCE)) 
				stat = conn.prepareStatement("update balances set  valid_until = ?, is_last = ? where objid = ? ");
			
			else {
				if (type.equals("I"))
					stat = conn.prepareStatement("update balances set balance = balance + ?, bal_tarih = ?, is_last = ? where objid = ? ");
				else
					stat = conn.prepareStatement("update balances set balance = balance - ?, bal_tarih = ?, is_last = ? where objid = ? ");

				stat.setBigDecimal(index++, amount);
			}

			if (isLast.equals(InstructionConstants.LAST_BALANCE)) {
				if (type.equals("I"))
					balanceNetAmount = balanceAmount.add(amount);
				else
					balanceNetAmount = balanceAmount.subtract(amount);
			}
			else 
				balanceNetAmount = balanceAmount;

			stat.setDate(index++, date);
			stat.setString(index++, isLast);
			stat.setString(index++, balanceOid);

			stat.executeUpdate();

			MkkLogger.log(MkkLevel.INFO, logPrefix + "balanceAmount : " + balanceAmount + ", balanceNetAmount: " + balanceNetAmount);

			balanceOutSP.put("BALANCE_OID", balanceOid);
			balanceOutSP.put("PREV_AMOUNT", balanceAmount);
			balanceOutSP.put("NEXT_AMOUNT", balanceNetAmount);

		}
		catch (Exception e) {
			if (ErrorConstants.X004_errorCode.equals(KSPException.getErrorCodeForCause(e)))
				MkkLogger.log(MkkLevel.WARN, logPrefix + "X004 Error Occured !!");
			else
				MkkLogger.log(MkkLevel.WARN, logPrefix + "Unexpected Error Occured !! : ", e);
			
			ExceptionHandler.throwException(e); 
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(stat);
		}

		return balanceOutSP;
	}

	/**
	 * <b>Servis adi: </b>MKK_INST_UPDATE_BALANCE_FOR_ENGINE <br>
	 * <b>Amac: </b>Motor tarafından Balanceların Update Edilmesi İçin Yazılmış Bir Servistir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>MKK_INST_INCREASE veya MKK_INST_DECREASE veya MKK_INST_SET_BALANCE
	 * <li>MKK_INST_ACC_OID, MKK_INST_SUB_ACC_OID, MKK_INST_ADD_DEF_CODE_OID, MKK_INST_ISINS_MIC_OID, MKK_INST_BALANCE
	 * </ul>
	 * <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>MKK_INST_BALANCE_OID
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_UPDATE_BALANCE_FOR_ENGINE)
	public SP updateBalanceForEngine(SP inSp) throws KSPException {
		SP outSp = null;
		try {
			inSp.put("RETRY_COUNT", "1");
			outSp = updateBalance(inSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}

	@MksService(serviceName = MksServiceEnum.MKK_INST_BALANCE_BY_REG_NO)
	public SP getAccountBalanceByRegNo(SP spin)
			throws KSPException {
		// Inputs REGISTRY_NO_OID
		Session session = null;
		StringBuilder secClassListBuffer = new StringBuilder();
		String secClassList = "";
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();

			if (spin.existsKey("SEC_CLASS_LIST", 0, "SEC_CLASS_CODE")) {
				for (int i = 0; i < spin.getSize("SEC_CLASS_LIST"); i++)
					secClassListBuffer.append("'" + spin.getAsString("SEC_CLASS_LIST", i, "SEC_CLASS_CODE") + "',");
				secClassList = secClassListBuffer.substring(0, secClassListBuffer.length() - 1);
			}

			String sqlStr = "select sec.mic.mic,"
					+ " sec.mic.objid,"
					+ " sec.isin.isin, "
					+ " sec.isin.objid, "
					+ " add.addDefCode,"
					+ " add.objid,"
					+ " sub.subAccCode,"
					+ " sub.objid,"
					+ " aim.memberByMbrIdOid.mbrId,"
					+ " aim.memberByMbrIdOid.objid,"
					+ " aim.mbrAccNo,"
					+ " bal.accountOid,"
					+ " sec.objid, "
					+ " bal.balance "
					+ " from AccsInMbr aim, "
					+ " Balance bal,"
					+ " SubAccount sub,"
					+ " SecAdditionalDef add,"
					+ " IsinsMic sec, "
					+ " AccountIdentity acId ";

			if (!"".equals(secClassList))
				sqlStr += ", SecClasses sc, SecType st ";

			sqlStr += " where "
					+ " bal.isLast = 'E' "
					+ " and bal.balance > 0 "
					+ " and aim.account.objid=bal.accountOid "
					+ " and bal.subAccountOid=sub.objid "
					+ " and bal.addDefCodeOid=add.objid "
					+ " and bal.isinMicOid=sec.objid "
					+ " and acId.account.objid=bal.accountOid "
					+ " and acId.member.objid = aim.memberByMbrIdOid.objid ";

			if (!"".equals(secClassList))
				sqlStr += " and st.secClassCodeOid=sc.objid  "
						+ " and sec.isin.detClassCode=st.secTypeCode "
						+ " and sc.secClassCode in (" + secClassList + ")";

			sqlStr += " and acId.investor.objid=:registryNoOid order by aim.memberByMbrIdOid.mbrId asc ";

			Query<?> query = session.createQuery(sqlStr);

			query.setParameter("registryNoOid", spin.getAsString("REGISTRY_NO_OID"));

			List<?> list = query.list();
			String addDef = "";
			String mbrId = "";
			Member mbr = null;
			boolean notif = false;
			int index = 0;
			int count = 0;
			HashMap<String, String> map = new HashMap<String, String>();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				addDef = row[4].toString();
				mbrId = row[8].toString();
				mbr = session.get(Member.class, row[9].toString());
				if ((spin.existsKey("CHECK_BAN_ADD_DEF") && !(addDef.length() > 3 && StringUtils.equals(KSPConstants.ISLEM_YASAKLI, addDef.substring(3, 4))))) {
					if (!map.containsKey(mbrId)) {
						map.put(mbrId, mbrId);
						spout.put("MEMBER_LIST", index, "MBR_ID", mbrId);
						spout.put("MEMBER_LIST", index, "MBR_TITLE", mbr.getTitle());
						index++;
					}
					spout.put("BALANCE", count, "MIC", row[0].toString());
					spout.put("BALANCE", count, "MIC_OBJID", row[1].toString());
					spout.put("BALANCE", count, "ISIN", row[2].toString());
					spout.put("BALANCE", count, "ISIN_OBJID", row[3].toString());
					spout.put("BALANCE", count, "ADD_DEF_CODE", addDef);
					spout.put("BALANCE", count, "ADD_DEF_CODE_OBJID", row[5].toString());
					spout.put("BALANCE", count, "SUB_ACC_CODE", row[6].toString());
					spout.put("BALANCE", count, "SUB_ACC_CODE_OBJID", row[7].toString());
					spout.put("BALANCE", count, "MBR_ID", mbrId);
					spout.put("BALANCE", count, "MBR_OBJID", row[9].toString());
					spout.put("BALANCE", count, "ACC_NO", row[10].toString());
					spout.put("BALANCE", count, "ACC_OBJID", row[11].toString());
					spout.put("BALANCE", count, "ISIN_MIC_OBJID", row[12].toString());
					spout.put("BALANCE", count, "BALANCE", row[13].toString());
					count++;
					notif = true;
				}
				else if (!spin.existsKey("CHECK_BAN_ADD_DEF")) {
					spout.put("BALANCE", i, "MIC", row[0].toString());
					spout.put("BALANCE", i, "MIC_OBJID", row[1].toString());
					spout.put("BALANCE", i, "ISIN", row[2].toString());
					spout.put("BALANCE", i, "ISIN_OBJID", row[3].toString());
					spout.put("BALANCE", i, "ADD_DEF_CODE", addDef);
					spout.put("BALANCE", i, "ADD_DEF_CODE_OBJID", row[5].toString());
					spout.put("BALANCE", i, "SUB_ACC_CODE", row[6].toString());
					spout.put("BALANCE", i, "SUB_ACC_CODE_OBJID", row[7].toString());
					spout.put("BALANCE", i, "MBR_ID", row[8].toString());
					spout.put("BALANCE", i, "MBR_OBJID", row[9].toString());
					spout.put("BALANCE", i, "ACC_NO", row[10].toString());
					spout.put("BALANCE", i, "ACC_OBJID", row[11].toString());
					spout.put("BALANCE", i, "ISIN_MIC_OBJID", row[12].toString());
					spout.put("BALANCE", i, "BALANCE", row[13].toString());
				}

			}
			spout.put("NOTIF", notif);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * MKK_INST_BALANCE_BY_REG_NO_ISIN_MIC input : REGISTRY_NO, MIC,ISIN,ADD_DEF_CODE,ACC_NO output : MIC", MIC_OBJID,ISIN,ISIN_OBJID,ADD_DEF_CODE,ADD_DEF_CODE_OBJID
	 * ,SUB_ACC_CODE,SUB_ACC_CODE_OBJID,MBR_ID,MBR_OBJID,ACC_NO ,ACC_OBJID,ISIN_MIC_OBJID,BALANCE
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_BALANCE_BY_REG_NO_ISIN_MIC)
	public SP getAccountBalanceByRegNoISINMIC(SP spin) throws KSPException {
		// Inputs REGISTRY_NO
		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select sec.mic.mic,"
							+ " sec.mic.objid,"
							+ " sec.isin.isin, "
							+ " sec.isin.objid, "
							+ " add.addDefCode,"
							+ " add.objid,"
							+ " sub.subAccCode,"
							+ " sub.objid,"
							+ " aim.memberByMbrIdOid.mbrId,"
							+ " aim.memberByMbrIdOid.objid,"
							+ " aim.mbrAccNo,"
							+ " bal.accountOid,"
							+ " sec.objid, "
							+ " sum(bal.balance) "
							+ " from AccsInMbr aim, "
							+ " Balance bal,"
							+ " SubAccount sub,"
							+ " SecAdditionalDef add,"
							+ " IsinsMic sec, "
							+ " AccountIdentity acId "
							+ " where bal.isLast = 'E' "
							+ " and aim.account.objid=bal.accountOid "
							+ " and bal.subAccountOid=sub.objid "
							+ " and bal.addDefCodeOid=add.objid "
							+ " and bal.isinMicOid=sec.objid "
							+ " and acId.account.objid=bal.accountOid "
							+ " and acId.investor.registryNo=:registryNo "
							+ " and acId.account = aim.account "
							+ " and sec.mic.mic=:mic "
							+ " and sec.isin.isin=:isin "
							+ " and add.addDefCode=:addDefCode "
							+ " and aim.mbrAccNo=:mbrAccNo "
							+ " and sub.objid=:subAccOid "
							+ " and aim.memberByMbrIdOid.mbrId = :mbrId "
							+ " group by sec.mic.mic,sec.mic.objid,"
							+ " sec.isin.isin,sec.isin.objid,"
							+ " add.addDefCode,add.objid,sub.subAccCode,sub.objid,aim.memberByMbrIdOid.mbrId,"
							+ " aim.memberByMbrIdOid.objid,aim.mbrAccNo,bal.accountOid,sec.objid ");

			query.setParameter("registryNo", spin.get("REGISTRY_NO").toInteger());
			query.setParameter("mic", spin.getAsString("MIC"));
			query.setParameter("isin", spin.getAsString("ISIN"));
			query.setParameter("addDefCode", spin.getAsString("ADD_DEF_CODE"));
			query.setParameter("mbrAccNo", spin.getAsString("ACC_NO"));
			query.setParameter("subAccOid", spin.getAsString("SUBACCOUNT_OID"));
			query.setParameter("mbrId", spin.getAsString("MEMBER_ID"));
			query.setMaxResults(1);

			List<?> list = query.list();
			if (list.size() == 0)
				return null;
			Object[] row = (Object[]) list.get(0);

			spout.put("MIC", row[0].toString());
			spout.put("MIC_OBJID", row[1].toString());
			spout.put("ISIN", row[2].toString());
			spout.put("ISIN_OBJID", row[3].toString());
			spout.put("ADD_DEF_CODE", row[4].toString());
			spout.put("ADD_DEF_CODE_OBJID", row[5].toString());
			spout.put("SUB_ACC_CODE", row[6].toString());
			spout.put("SUB_ACC_CODE_OBJID", row[7].toString());
			spout.put("MBR_ID", row[8].toString());
			spout.put("MBR_OBJID", row[9].toString());
			spout.put("ACC_NO", row[10].toString());
			spout.put("ACC_OBJID", row[11].toString());
			spout.put("ISIN_MIC_OBJID", row[12].toString());
			spout.put("BALANCE", row[13].toString());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>MKK_INST_BALANCE_PARTNERS_BY_REG_NO <br>
	 * <b>Amac: </b>Yatirimcinin bir gun onceki bakiyesini doner <br>
	 * <b>Spec: </b>- <br>
	 * <b>Input: </b>INV_REG_NO <br>
	 * <b>Output:</b>TABLE(INV_REG_NO_OID, INV_REG_NO, MBR_ID, ACC_NO, ISIN, ADD_DEF_CODE, SUB_ACC_CODE, BALANCE, EXCH_CODE, GROUP_CODE, SEC_TYPE_CODE, COMM_SEC_TYPE_DESC)
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_BALANCE_PARTNERS_BY_REG_NO)
	public SP getAccountPartnersBalanceByRegNo(SP spin) throws KSPException {
		SP spout = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		String csdAccIdOidList = "";
		int accCount = 0;
		int i = 0;

		SP spAcc = new SP();
		spAcc.put("REGISTRY_NO", spin.getAsString("INV_REG_NO"));
		spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_CSDACCIDOIDLIST_BY_REGISTRY_NO);
		spAcc = ServiceExecuter.executeInNewTx(spAcc);
		csdAccIdOidList = spAcc.getAsString("CSD_ACC_ID_OID_LIST");
		accCount = Integer.parseInt(spAcc.getAsString("CSD_ACC_ID_OID_COUNT"));

		StringBuilder sqlBuffer = new StringBuilder("/* MKK_INST_BALANCE_PARTNERS_BY_REG_NO */ ");
		sqlBuffer.append("   SELECT inv.objid, inv.registry_no, i.isin, sad.add_def_code, ");
		sqlBuffer.append("           sub.sub_acc_code, m.mbr_id, aim.mbr_acc_no, b.balance, ai.partner_pct,  ");
		sqlBuffer.append("           a.joint_acc, im.exch_code, im.group_code, st.sec_type_code, ");
		sqlBuffer.append("           sc.sec_class_code, st.comm_sec_type_desc, i.ivr_code ");
		sqlBuffer.append("   FROM accs_in_mbrs aim,   ");
		sqlBuffer.append("           balances b,  ");
		sqlBuffer.append("           sub_accounts sub,   ");
		sqlBuffer.append("           sec_additional_defs sad,    ");
		sqlBuffer.append("           isins_mics im,  ");
		sqlBuffer.append("           account_identities ai,  ");
		sqlBuffer.append("           sec_classes sc, ");
		sqlBuffer.append("           sec_types st,   ");
		sqlBuffer.append("           isins i,    ");
		sqlBuffer.append("           investors inv,  ");
		sqlBuffer.append("           members m,  ");
		sqlBuffer.append("           accounts a  ");
		sqlBuffer.append("   WHERE aim.record_status = 'A' ");
		sqlBuffer.append("       AND sub.record_status = 'A' ");
		sqlBuffer.append("       AND sad.record_status = 'A' ");
		sqlBuffer.append("       AND im.record_status = 'A'  ");
		sqlBuffer.append("       AND ai.record_status = 'A'  ");
		sqlBuffer.append("       AND sc.record_status = 'A'  ");
		sqlBuffer.append("       AND st.record_status = 'A'  ");
		sqlBuffer.append("       AND im.isin_oid = i.objid   ");
		sqlBuffer.append("       AND i.record_status = 'A'   ");
		sqlBuffer.append("       AND ai.registry_no_oid = inv.objid  ");
		sqlBuffer.append("       AND inv.record_status = 'A' ");
		sqlBuffer.append("       AND aim.mbr_id_oid = m.objid    ");
		sqlBuffer.append("       AND m.record_status = 'A'   ");
		sqlBuffer.append("       AND ai.csd_acc_id_oid = a.objid ");
		sqlBuffer.append("       AND a.record_status = 'A'   ");
		sqlBuffer.append("       AND b.bal_tarih <= TO_DATE (?, 'YYYYMMDD')  ");
		sqlBuffer.append("       AND b.valid_until > TO_DATE (?, 'YYYYMMDD')  ");
		sqlBuffer.append("       AND b.balance > 0   ");
		sqlBuffer.append("       AND aim.csd_acc_id_oid = b.csd_acc_id_oid   ");
		sqlBuffer.append("       AND b.sub_acc_code_oid = sub.objid  ");
		sqlBuffer.append("       AND b.add_def_code_oid = sad.objid  ");
		sqlBuffer.append("       AND b.isin_mic_oid = im.objid   ");
		sqlBuffer.append("       AND ai.csd_acc_id_oid = b.csd_acc_id_oid    ");
		sqlBuffer.append("       AND sc.objid = st.sec_class_code_oid    ");
		sqlBuffer.append("       AND sub.sub_acc_code not in (?, ?) ");
		sqlBuffer.append("       AND st.sec_type_code = i.det_class_code AND im.isin_oid = i.objid   ");
		sqlBuffer.append("       AND ai.registry_no_oid = inv.objid ");
		sqlBuffer.append("       and b.IS_LAST IN ('E','H') ");
		sqlBuffer.append("       AND inv.registry_no = ? ");
		String[] cArray = null;
		if (accCount < 1000) {
			StringBuilder sb = new StringBuilder("");
			csdAccIdOidList = StringUtils.remove(csdAccIdOidList, "'");
			cArray = csdAccIdOidList.split(",");
			sqlBuffer.append("       AND B.CSD_ACC_ID_OID IN (");

			for (int j = 0; j < cArray.length; j++) {
				sb.append("?,");
			}
			sqlBuffer.append(StringUtils.removeEnd(sb.toString(), ",") + ") ");
		}
		else
			MkkLogger.log(MkkLevel.WARN,
					spin.getAsString("INV_REG_NO") + " sicil numaralı kayıt için hesap sayısı 1000'i geçiyor, queue'dan silinmesi gerekiyor.");
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlBuffer.toString());
			String yesterday = MKKDateTimeUtil.addDays(-1).toString();

			int index = 1;
			pstmt.setString(index++, yesterday);
			pstmt.setString(index++, yesterday);
			pstmt.setString(index++, KSPConstants.REHIN_ALINAN_KIYMETLER);
			pstmt.setString(index++, KSPConstants.REHIN_VERILEN_KIYMETLER);
			pstmt.setString(index++, spin.getAsString("INV_REG_NO"));

			if (cArray != null) {
				for (int j = 0; j < cArray.length; j++) {
					pstmt.setString(index++, cArray[j]);
				}
			}

			result = pstmt.executeQuery();
			while (result.next()) {
				spout.put("TABLE", i, "INV_REG_NO_OID", result.getString("objid"));
				spout.put("TABLE", i, "INV_REG_NO", result.getString("registry_no"));
				spout.put("TABLE", i, "ISIN", result.getString("isin"));
				spout.put("TABLE", i, "ADD_DEF_CODE", result.getString("add_def_code"));
				spout.put("TABLE", i, "SUB_ACC_CODE", result.getString("sub_acc_code"));
				spout.put("TABLE", i, "MBR_ID", result.getString("mbr_id"));
				spout.put("TABLE", i, "ACC_NO", result.getString("mbr_acc_no"));
				spout.put("TABLE", i, "BALANCE", result.getString("balance"));
				spout.put("TABLE", i, "EXCH_CODE", StringUtils.defaultString(result.getString("exch_code")));
				spout.put("TABLE", i, "GROUP_CODE", StringUtils.defaultString(result.getString("group_code")));
				spout.put("TABLE", i, "SEC_TYPE_CODE", result.getString("sec_type_code"));
				spout.put("TABLE", i, "COMM_SEC_TYPE_DESC", StringUtils.defaultString(result.getString("comm_sec_type_desc")));
				spout.put("TABLE", i, "IVR_CODE", StringUtils.defaultString(result.getString("ivr_code")));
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

	@MksService(serviceName = MksServiceEnum.MKK_INST_BALANCE_BY_BAN_REF_NO)
	public SP getBalanceByBanRefNo(SP spin) throws KSPException {
		// Inputs BAN_REF_NO
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet resultSet = null;
		SP spout = new SP();

		try {

			String exchBanRmvHint = CacheUtil.getGeneralParamByKeyCode("IY15_EXCH_BAN_RMV_HINT", "").getKeyValue();

			StringBuilder qBuff = new StringBuilder();
			qBuff.append("SELECT ");
			qBuff.append(exchBanRmvHint + " ");
			qBuff.append("mc.mic as MIC, ");
			qBuff.append("im.mic_oid as MIC_OBJID, ");
			qBuff.append("i.isin as ISIN, ");
			qBuff.append("im.isin_oid as ISIN_OBJID, ");
			qBuff.append("sec.add_def_code as ADD_DEF_CODE, ");
			qBuff.append("sec.objid as ADD_DEF_CODE_OBJID, ");
			qBuff.append("sa.sub_acc_code as SUB_ACC_CODE, ");
			qBuff.append("sa.objid as SUB_ACC_CODE_OBJID, ");
			qBuff.append("m.mbr_id as MBR_ID, ");
			qBuff.append("aim.mbr_id_oid as MBR_OBJID, ");
			qBuff.append("aim.mbr_acc_no as ACC_NO, ");
			qBuff.append("b.csd_acc_id_oid as ACC_OBJID, ");
			qBuff.append("im.objid as ISIN_MIC_OBJID, ");
			qBuff.append("b.balance as BALANCE ");
			qBuff.append("FROM accs_in_mbrs aim, ");
			qBuff.append("members m, ");
			qBuff.append("balances b, ");
			qBuff.append("sub_accounts sa, ");
			qBuff.append("sec_additional_defs sec, ");
			qBuff.append("isins_mics im, ");
			qBuff.append("mics mc, ");
			qBuff.append("isins i ");
			qBuff.append("WHERE aim.mbr_id_oid = m.objid ");
			qBuff.append("AND im.mic_oid = mc.objid ");
			qBuff.append("AND im.isin_oid = i.objid ");
			qBuff.append("AND b.is_last = 'E' ");
			qBuff.append("AND b.balance > 0 ");
			qBuff.append("AND aim.csd_acc_id_oid = b.csd_acc_id_oid ");
			qBuff.append("AND b.sub_acc_code_oid = sa.objid ");
			qBuff.append("AND b.add_def_code_oid = sec.objid ");
			qBuff.append("AND b.isin_mic_oid = im.objid ");
			qBuff.append("AND sec.ban_stat = 'Y' ");
			qBuff.append("AND sec.ban_ref_no = ? ");
			qBuff.append("AND b.bal_tarih >= TO_DATE (?, 'YYYYMMDD') ");
			qBuff.append("AND aim.record_status = 'A' ");
			qBuff.append("AND sa.record_status = 'A' ");
			qBuff.append("AND sec.record_status = 'A' ");
			qBuff.append("AND im.record_status = 'A' ");
			qBuff.append("AND mc.record_status = 'A' ");
			qBuff.append("AND i.record_status = 'A' ");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(qBuff.toString());
			int paramIndex = 1;
			pstmt.setString(paramIndex++, spin.getAsString("BAN_REF_NO"));
			pstmt.setString(paramIndex++, spin.getAsString("BALANCE_DATE"));
			resultSet = pstmt.executeQuery();

			int index = 0;
			while (resultSet.next()) {
				spout.put("BALANCE", index, "MIC", resultSet.getString("MIC"));
				spout.put("BALANCE", index, "MIC_OBJID", resultSet.getString("MIC_OBJID"));
				spout.put("BALANCE", index, "ISIN", resultSet.getString("ISIN"));
				spout.put("BALANCE", index, "ISIN_OBJID", resultSet.getString("ISIN_OBJID"));
				spout.put("BALANCE", index, "ADD_DEF_CODE", resultSet.getString("ADD_DEF_CODE"));
				spout.put("BALANCE", index, "ADD_DEF_CODE_OBJID", resultSet.getString("ADD_DEF_CODE_OBJID"));
				spout.put("BALANCE", index, "SUB_ACC_CODE", resultSet.getString("SUB_ACC_CODE"));
				spout.put("BALANCE", index, "SUB_ACC_CODE_OBJID", resultSet.getString("SUB_ACC_CODE_OBJID"));
				spout.put("BALANCE", index, "MBR_ID", resultSet.getString("MBR_ID"));
				spout.put("BALANCE", index, "MBR_OBJID", resultSet.getString("MBR_OBJID"));
				spout.put("BALANCE", index, "ACC_NO", resultSet.getString("ACC_NO"));
				spout.put("BALANCE", index, "ACC_OBJID", resultSet.getString("ACC_OBJID"));
				spout.put("BALANCE", index, "ISIN_MIC_OBJID", resultSet.getString("ISIN_MIC_OBJID"));
				spout.put("BALANCE", index, "BALANCE", resultSet.getString("BALANCE"));
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(resultSet);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return spout;
	}

	/**
	 * Service: INSTRUCTION_GET_BALANCE_BY_MEMBER
	 * 
	 * @param spin contains DATE, MEMBER_OID
	 * @return BALANCE
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_BALANCE_BY_MEMBER)
	public SP getBalanceByMember(SP spin) throws KSPException {
		Session session = null;

		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select sum(b.balance) "
					+ "from Balance b "
					+ "where "
					+ "( "
					+ "(b.validTo-1)=to_date(:date, 'yyyymmdd') "
					+ "or "
					+ "(b.validFrom<=to_date(:date, 'yyyymmdd') and b.validTo>to_date(:date, 'yyyymmdd') )"
					+ ") "
					+ "and b.accountOid in (select aim.account.objid "
					+ "from AccsInMbr aim "
					+ "where aim.memberByMbrIdOid.objid = :member)");

			query.setParameter("date", spin.getAsString("DATE"));
			query.setParameter("member", spin.getAsString("MEMBER_OID"));

			List<?> list = query.list();
			BigDecimal balance = new BigDecimal("0");
			if (list.size() > 0) {
				balance = (BigDecimal) list.get(0);
				if (balance == null) {
					balance = new BigDecimal("0");
				}
			}

			spout.put("BALANCE", balance);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * Service: INSTRUCTION_GET_BALANCE_BY_ISIN
	 * 
	 * @param spin contains DATE, ISIN_OID
	 * @return BALANCE
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_BALANCE_BY_ISIN)
	public SP getBalanceByIsin(SP spin) throws KSPException {
		Session session = null;

		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select sum(b.balance) "
					+ "from Balance b, IsinsMic im "
					+ "where "
					+ "( "
					+ "(b.validTo-1)=to_date(:date, 'yyyymmdd') "
					+ "or "
					+ "(b.validFrom<=to_date(:date, 'yyyymmdd') and b.validTo>to_date(:date, 'yyyymmdd') )"
					+ ") "
					+ "and b.isinMicOid = im.objid "
					+ "and im.isin.objid = :isin");

			query.setParameter("date", spin.getAsString("DATE"));
			query.setParameter("isin", spin.getAsString("ISIN_OID"));

			List<?> list = query.list();
			BigDecimal balance = new BigDecimal("0");
			if (list.size() > 0) {
				balance = (BigDecimal) list.get(0);
				if (balance == null) {
					balance = new BigDecimal("0");
				}
			}

			spout.put("BALANCE", balance);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * Halka Arz için servis 2 parametre alacak isin ve ek tanım halka açıklık veya kapalılık flagı. ilgili isin halka açıklık statusüne göre sistemdeki bütün bakiyeyi dönecek.
	 * 
	 * Service: INSTRUCTION_GET_BALANCE_BY_ISIN_AND_OPEN_CLOSE_FLAG
	 * 
	 * @param spin contains DATE, ISIN_OID
	 * @return BALANCE
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_BALANCE_BY_ISIN_AND_OPEN_CLOSE_FLAG)
	public SP getBalanceByIsinAndOpenCloseFlag(SP spin)
			throws KSPException {
		Session session = null;

		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select sum(b.balance) "
					+ "from Balance b, IsinsMic im,SecAdditionalDef add "
					+ "where b.isLast='E' " + "and b.isinMicOid = im.objid "
					+ "and b.addDefCodeOid=add.objid "
					+ "and add.openCloseFlag=:openCloseFlag "
					+ "and im.isin.objid = :isin");

			query.setParameter("isin", spin.getAsString("ISIN_OID"));
			query.setParameter("openCloseFlag", spin
					.getAsString("OPEN_CLOSE_FLAG"));

			List<?> list = query.list();
			BigDecimal balance = new BigDecimal("0");
			if (list.size() > 0) {
				balance = (BigDecimal) list.get(0);
				if (balance == null) {
					balance = new BigDecimal("0");
				}
			}

			spout.put("BALANCE", balance);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/*
	 * INSTRUCTION_WS_GET_INV_BALANCES
	 * 
	 * input: { [ ( REGISTRY_NO(1) && ACCOUNT_ID(0-1) && MEMBER_CODE(0-1) ) || ( MEMBER_CODE(1) && ACCOUNT_ID(1) ) ] && ( ISIN(0-1) && ISIN_TYPE(0-1){HS:Hisse Senedi, F:Yatırım Fonu} ) } output:
	 * BALANCE_TABLE ", j, "MIC" BALANCE_TABLE", j, "ISIN" BALANCE_TABLE", j, "ADD_DEF_CODE" BALANCE_TABLE", j, "BALANCE" BALANCE_TABLE", j, "MBR_ID" BALANCE_TABLE ", j, "MBR_ACC_NO" BALANCE_TABLE",
	 * j, "SUB_ACC_CODE" BALANCE_TABLE", j, " DET_CLASS_CODE" BALANCE_TABLE", j, "SEC_TYPE_DESC" BALANCE_TABLE", j, " SUB_ACC_CODE_DESC" BALANCE_TABLE", j, "ADD_DEF_CODE_DESC" BALANCE_TABLE ", i, "
	 * PARTNER_PCT" (Sicil numarasi gelmisse)
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_WS_GET_INV_BALANCES)
	public SP getInvBalances(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			// Eğer sicil numarası iletildiyse

			if (spin.existsKey("REGISTRY_NO")) {

				String mbrId = spin.existsKey("MEMBER_CODE") ? spin.get("MEMBER_CODE").toString() : "%";
				String accNo = spin.existsKey("ACCOUNT_ID") ? spin.get("ACCOUNT_ID").toString() : "%";
				String subAccCode = spin.existsKey("SUB_ACC_CODE") ? spin.get("SUB_ACC_CODE").toString() : "%";
				String isin = spin.existsKey("ISIN") ? spin.get("ISIN").toString() : "%";
				// YF veya HS için eklenmiştir. (F olarak alnır ve bütün yatırım
				// fonlarını getirir.)
				String isinType = spin.existsKey("ISIN_TYPE") ? spin.get("ISIN_TYPE").toString() + "%" : "%";

				// Hesap kontrol durumu.
				if (!(mbrId.equals("%") || accNo.equals("%"))) {
					SP accountSP = new SP();
					accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					accountSP.put("MEMBER_ID", mbrId);
					accountSP.put("ACC_NO", accNo);
					SP accountOutSP = ServiceExecuter.execute(accountSP);

					if (accountOutSP.isEmpty()) {
						throw new KSPException(ErrorConstants.IVR14_errorCode, "Yatımcının üyede hesabı olmalıdır.");
					}
				}
				Query<?> query = null;

				query = session.createQuery(
						"select  sec.mic.mic, sec.isin.isin, add.addDefCode, bal.balance,aim.memberByMbrIdOid.mbrId,aim.mbrAccNo,sub.subAccCode,sec.isin.detClassCode,secType.secTypeDesc,sec.isin.ivrCode,sub.subAccDesc,add.addDefDesc, accIdentity.partnerPct, sec.isin.isinDesc as isinDesc "
								+
								"from AccsInMbr as aim,  Balance as bal, SubAccount as sub, SecAdditionalDef as add, IsinsMic as sec,AccountIdentity as accIdentity,SecType as secType "
								+
								"where bal.subAccountOid=sub.objid and "
								+
								"bal.addDefCodeOid=add.objid and bal.isinMicOid=sec.objid and sec.isin.isin like :isin and sec.isin.detClassCode like :isinType and "
								+
								"accIdentity.investor.registryNo = :invRegNo and aim.memberByMbrIdOid.mbrId like :myMbrID "
								+
								"and aim.mbrAccNo like :myAccountNo and  bal.accountOid=accIdentity.account.objid and aim.account.objid=accIdentity.account.objid "
								+
								"and sub.subAccCode like :subAccCode and bal.isLast ='E' and bal.balance>0 and sec.isin.detClassCode=secType.secTypeCode "
								+
								"order by aim.memberByMbrIdOid.mbrId,aim.mbrAccNo,sub.subAccCode ");

				query.setParameter("invRegNo", spin.get("REGISTRY_NO").toInteger());
				query.setParameter("myMbrID", mbrId);
				query.setParameter("myAccountNo", accNo);
				query.setParameter("subAccCode", subAccCode);
				query.setParameter("isin", isin);
				query.setParameter("isinType", isinType);

				List<?> list = query.list();
				// Hesabında bakiye olmaması durumu.
				if (list.isEmpty())
					throw new KSPException(ErrorConstants.IVR15_errorCode, "Yatırımcının Bakiyesi olamlıdır.");

				for (int i = 0; i < list.size(); i++) {
					Object[] row = (Object[]) list.get(i);
					spout.put("BALANCE_TABLE", i, "MIC", row[0].toString());
					spout.put("BALANCE_TABLE", i, "ISIN", row[1].toString());
					spout.put("BALANCE_TABLE", i, "ADD_DEF_CODE", row[2].toString());
					spout.put("BALANCE_TABLE", i, "BALANCE", (BigDecimal) row[3]);
					spout.put("BALANCE_TABLE", i, "MBR_ID", row[4].toString());
					spout.put("BALANCE_TABLE", i, "MBR_ACC_NO", row[5].toString());
					spout.put("BALANCE_TABLE", i, "SUB_ACC_CODE", row[6].toString());
					spout.put("BALANCE_TABLE", i, "DET_CLASS_CODE", row[7].toString());
					spout.put("BALANCE_TABLE", i, "SEC_TYPE_DESC", row[8].toString());
					spout.put("BALANCE_TABLE", i, "IVR_SEC_DEF", row[9].toString());
					spout.put("BALANCE_TABLE", i, "SUB_ACC_CODE_DESC", row[10].toString());
					spout.put("BALANCE_TABLE", i, "ADD_DEF_CODE_DESC", row[11].toString());
					spout.put("BALANCE_TABLE", i, "PARTNER_PCT", Double.parseDouble(row[12].toString()));
					spout.put("BALANCE_TABLE", i, "ISIN_DESC", row[13].toString());

				}
			}
			// Sicil numarası yok olduğunda
			else {
				String mbrId = spin.getAsString("MEMBER_CODE");
				String accNo = spin.getAsString("ACCOUNT_ID");
				String isin = spin.existsKey("ISIN") ? spin.get("ISIN").toString() : "%";
				// YF veya HS için eklenmiştir. (F olarak alnır ve bütün yatırım
				// fonlarını getirir.)
				String isinType = spin.existsKey("ISIN_TYPE") ? spin.get("ISIN_TYPE").toString() + "%" : "%";
				String subAccCode = spin.existsKey("SUB_ACC_CODE") ? spin.get("SUB_ACC_CODE").toString() : "%";

				// Hesap kontrol durumu.
				SP accountSP = new SP();
				accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				accountSP.put("MEMBER_ID", mbrId);
				accountSP.put("ACC_NO", accNo);
				SP accountOutSP = ServiceExecuter.execute(accountSP);

				if (accountOutSP.isEmpty()) {
					throw new KSPException(ErrorConstants.IVR14_errorCode, "Yatımcının üyede hesabı olmalıdır.");
				}

				Query<?> query = session.createQuery(
						"select  sec.mic.mic, sec.isin.isin, add.addDefCode, bal.balance,aim.memberByMbrIdOid.mbrId,aim.mbrAccNo,sub.subAccCode,sec.isin.detClassCode,secType.secTypeDesc,sec.isin.ivrCode,sub.subAccDesc,add.addDefDesc, sec.isin.isinDesc as isinDesc "
								+
								"from AccsInMbr as aim,  Balance as bal, SubAccount as sub, SecAdditionalDef as add, IsinsMic as sec,SecType as secType "
								+
								"where aim.memberByMbrIdOid.mbrId=:myMbrID "
								+
								"and aim.mbrAccNo=:myAccountNo and bal.subAccountOid=sub.objid  "
								+
								"and bal.addDefCodeOid=add.objid and bal.isinMicOid=sec.objid and sec.isin.isin like :isin "
								+
								"and bal.accountOid=aim.account.objid and sub.subAccCode like :subAccCode "
								+
								"and bal.isLast='E' and bal.balance>0 and sec.isin.detClassCode=secType.secTypeCode and sec.isin.detClassCode like :isinType "
								+
								"order by aim.memberByMbrIdOid.mbrId,aim.mbrAccNo,sub.subAccCode ");

				query.setParameter("myMbrID", mbrId);
				query.setParameter("myAccountNo", accNo);
				query.setParameter("subAccCode", subAccCode);
				query.setParameter("isin", isin);
				query.setParameter("isinType", isinType);

				List<?> list = query.list();
				// Hesabında bakiye olmaması durumu.
				if (list.isEmpty())
					throw new KSPException(ErrorConstants.IVR15_errorCode, "Yatırımcının Bakiyesi olamlıdır.");

				for (int i = 0; i < list.size(); i++) {
					Object[] row = (Object[]) list.get(i);
					spout.put("BALANCE_TABLE", i, "MIC", row[0].toString());
					spout.put("BALANCE_TABLE", i, "ISIN", row[1].toString());
					spout.put("BALANCE_TABLE", i, "ADD_DEF_CODE", row[2].toString());
					spout.put("BALANCE_TABLE", i, "BALANCE", (BigDecimal) row[3]);
					spout.put("BALANCE_TABLE", i, "MBR_ID", row[4].toString());
					spout.put("BALANCE_TABLE", i, "MBR_ACC_NO", row[5].toString());
					spout.put("BALANCE_TABLE", i, "SUB_ACC_CODE", row[6].toString());
					spout.put("BALANCE_TABLE", i, "DET_CLASS_CODE", row[7].toString());
					spout.put("BALANCE_TABLE", i, "SEC_TYPE_DESC", row[8].toString());
					spout.put("BALANCE_TABLE", i, "IVR_SEC_DEF", row[9].toString());
					spout.put("BALANCE_TABLE", i, "SUB_ACC_CODE_DESC", row[10].toString());
					spout.put("BALANCE_TABLE", i, "ADD_DEF_CODE_DESC", row[11].toString());
					spout.put("BALANCE_TABLE", i, "ISIN_DESC", row[12].toString());

				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.BALANCE_GET_RUCHAN_ISIN_MIC_OID)
	public SP getRuchanIsinMicOid(SP spIn) throws KSPException {
		SP spOut = new SP();
		String groupCode = spIn.getAsString("GROUP_CODE");

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select distinct im.objid " +
					"from Balance bal, IsinsMic im, RightUsingInfo rui, RuInfoWithPrice rwp " +
					"where bal.isinMicOid = im.objid " +
					"and rwp.ruRefOid = rui.objid " +
					"and rwp.ruRuchanIsinMicOid = im.objid " +
					"and im.groupCode = :groupCode " +
					"and rui.opStat in (:opstat1, :opstat2) " +
					"and bal.isLast = 'E' " +
					"and rwp.ruLastDate = to_date(:yesterday, 'yyyymmdd') " +
					"and bal.balance>=0 ");

			query.setParameter("groupCode", groupCode);
			query.setParameter("opstat1", "OL");
			query.setParameter("opstat2", "OK");
			query.setParameter("yesterday", MKKDateTimeUtil.addDays(-1).toString());
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++)
				spOut.put("TABLE", i, "ISIN_MIC_OID", list.get(i).toString());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spOut;
	}

	/*
	 * INSTRUCTION_WS_GET_ACC_BALANCES_BY_DATE input: { [ ( REGISTRY_NO(1) && ACCOUNT_ID(0-1) && MEMBER_CODE(0-1) ) || ( MEMBER_CODE(1) && ACCOUNT_ID(1) ) ] && ( ISIN(0-1) && ISIN_TYPE(0-1) ) }
	 * output: BALANCE_TABLE", j, "MIC" BALANCE_TABLE", j, "ISIN" BALANCE_TABLE", j, " ADD_DEF_CODE" BALANCE_TABLE", j, "BALANCE" BALANCE_TABLE", j, "MBR_ID" BALANCE_TABLE", j, "MBR_ACC_NO
	 * " BALANCE_TABLE", j, "SUB_ACC_CODE"
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_WS_GET_ACC_BALANCES_BY_DATE)
	public SP getAccBalancesByDate(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			String balDate = spin.getAsString("BALANCE_DATE");
			String mbrId = spin.getAsString("MEMBER_CODE");
			String accNo = spin.existsKey("ACCOUNT_ID") ? spin.get("ACCOUNT_ID").toString() : "%";
			String subAccCode = spin.existsKey("SUB_ACC_CODE") ? spin.get("SUB_ACC_CODE").toString() : "%";
			String mic = spin.existsKey("MIC") ? spin.get("MIC").toString() : "%";
			String isin = spin.existsKey("ISIN") ? spin.get("ISIN").toString() : "%";
			String addDefCode = spin.existsKey("ADD_DEF_CODE") ? spin.get("ADD_DEF_CODE").toString() : "%";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select  sec.mic.mic, sec.isin.isin, add.addDefCode, bal.balance,aim.memberByMbrIdOid.mbrId,aim.mbrAccNo,sub.subAccCode " +
							"from AccsInMbr as aim,  Balance as bal, SubAccount as sub, SecAdditionalDef as add, IsinsMic as sec  " +
							"where aim.memberByMbrIdOid.mbrId=:myMbrID " +
							"and aim.mbrAccNo like :myAccountNo " +
							"and bal.subAccountOid=sub.objid  " +
							"and bal.addDefCodeOid=add.objid " +
							"and add.addDefCode like :addDefCode " +
							"and bal.isinMicOid=sec.objid " +
							"and sec.isin.isin like :isin " +
							"and sec.mic.mic like :mic " +
							"and bal.accountOid=aim.account.objid " +
							"and sub.subAccCode like :subAccCode " +
							"and ( (bal.validTo-1)=to_date(:date, 'yyyymmdd') or (bal.validFrom<=to_date(:date, 'yyyymmdd') and bal.validTo>to_date(:date, 'yyyymmdd') )) "
							+
							"and bal.balance>0 " +
							"order by aim.memberByMbrIdOid.mbrId,aim.mbrAccNo,sub.subAccCode,sec.mic.mic, sec.isin.isin, add.addDefCode ");

			query.setParameter("myMbrID", mbrId);
			query.setParameter("myAccountNo", accNo);
			query.setParameter("subAccCode", subAccCode);
			query.setParameter("isin", isin);
			query.setParameter("mic", mic);
			query.setParameter("date", balDate);
			query.setParameter("addDefCode", addDefCode);

			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				spout.put("BALANCE_TABLE", i, "OrderSeqNo", i + 1);
				spout.put("BALANCE_TABLE", i, "MIC", row[0].toString());
				spout.put("BALANCE_TABLE", i, "ISIN", row[1].toString());
				spout.put("BALANCE_TABLE", i, "ADD_DEF_CODE", row[2].toString());
				spout.put("BALANCE_TABLE", i, "BALANCE", (BigDecimal) row[3]);
				spout.put("BALANCE_TABLE", i, "MBR_ID", row[4].toString());
				spout.put("BALANCE_TABLE", i, "MBR_ACC_NO", row[5].toString());
				spout.put("BALANCE_TABLE", i, "SUB_ACC_CODE", row[6].toString());
				spout.put("BALANCE_TABLE", i, "BAL_DATE", balDate);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	public static SP getFirstAccBalancesByDate() throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select  sec.mic.mic, sec.isin.isin, add.addDefCode, bal.balance,aim.memberByMbrIdOid.mbrId,aim.mbrAccNo,sub.subAccCode " +
							"from AccsInMbr as aim,  Balance as bal, SubAccount as sub, SecAdditionalDef as add, IsinsMic as sec  " +
							"where " +
							"bal.subAccountOid=sub.objid  " +
							"and bal.addDefCodeOid=add.objid " +
							"and bal.isinMicOid=sec.objid " +
							"and bal.accountOid=aim.account.objid " +
							"and bal.isLast = 'E' ");

			query.setMaxResults(1);
			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				spout.put("OrderSeqNo", i + 1);
				spout.put("MIC", row[0].toString());
				spout.put("ISIN", row[1].toString());
				spout.put("ADD_DEF_CODE", row[2].toString());
				spout.put("BALANCE", (BigDecimal) row[3]);
				spout.put("MBR_ID", row[4].toString());
				spout.put("MBR_ACC_NO", row[5].toString());
				spout.put("SUB_ACC_CODE", row[6].toString());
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
	 * INSTRUCTION_UPDATE_BW_MBR_ACC_NO SPIN: CSD_ACC_ID_OID, OLD_MBR_ACC_NO, NEW_MBR_ACC_NO SPOUT: TABLE(BW_OBJID)
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_UPDATE_BW_MBR_ACC_NO)
	public SP updateBWMbrAccNo(SP spIn) throws KSPException {
		SP spOut = new SP();
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet result = null;

		String csdAccIdOid = spIn.getAsString("CSD_ACC_ID_OID");
		String oldMbrAccNo = spIn.getAsString("OLD_MBR_ACC_NO");
		String newMbrAccNo = spIn.getAsString("NEW_MBR_ACC_NO");

		try {
			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);

			String sSql = "select bw.objid from balances_weekly bw where bw.CSD_ACC_ID_OID = ? and bw.MBR_ACC_NO = ? ";
			pStatement = connection.prepareStatement(sSql);
			pStatement.setString(1, csdAccIdOid);
			pStatement.setString(2, oldMbrAccNo);
			result = pStatement.executeQuery();

			int i = 0;
			while (result.next()) {
				spOut.put("TABLE", i++, "BW_OBJID", result.getString(1));
			}

			JdbcUtil.close(pStatement);

			MkkLogger.log(MkkLevel.INFO, "INSTRUCTION_UPDATE_BW_MBR_ACC_NO: " + i + " rows selected!");

			sSql = " update balances_weekly bw set bw.MBR_ACC_NO = ? where bw.CSD_ACC_ID_OID = ? and bw.MBR_ACC_NO = ? ";
			pStatement = connection.prepareStatement(sSql);

			pStatement.setString(1, newMbrAccNo);
			pStatement.setString(2, csdAccIdOid);
			pStatement.setString(3, oldMbrAccNo);
			int count = pStatement.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "INSTRUCTION_UPDATE_BW_MBR_ACC_NO: " + count + " rows updated!");

		} // end of try
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pStatement);
			JdbcUtil.close(connection);
		} // finally
		return spOut;

	}

	/**
	 * <b>Servis adi: </b>INSTRUCTION_CHECK_DISTRESS_BALANCE <br>
	 * <b>Amac: </b>Sicil noya göre tüm bakiyeleri döner. Eger kurum MKK degilse kriter olarak kurum idsini de girer. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>REGISTRY_NO, IS_MKK, MBR_ID
	 * </ul>
	 * <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>HAS_OUT_OF_DISTRESS_BALANCE
	 * </ul>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_CHECK_DISTRESS_BALANCE)
	public SP checkDistressBalance(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		String strSql = "select " +
				"bal.objid " +
				"from AccsInMbr aim, " +
				"Balance bal, " +
				"SubAccount sub, " +
				"SecAdditionalDef add, " +
				"IsinsMic sec, " +
				"AccountIdentity acId " +
				"where " +
				"bal.isLast = 'E' " +
				"and bal.balance > 0 " +
				"and aim.account.objid=bal.accountOid " +
				"and bal.subAccountOid=sub.objid " +
				"and bal.addDefCodeOid=add.objid " +
				"and bal.isinMicOid=sec.objid " +
				"and acId.account.objid=bal.accountOid " +
				"and acId.investor.registryNo=:registryNo ";

		if (spIn.existsKey("OUT_OF_DISTRESS")) {
			strSql += "and sub.subAccCode NOT IN " +
					"('" + KSPConstants.HACZ + "', " +
					"'" + KSPConstants.REHIN_VERILEN_KIYMETLER +
					"', '" + KSPConstants.REHIN_ALINAN_KIYMETLER +
					"', '" + KSPConstants.OPPOSE_ALT_HESABI + "') ";
		}
		else {
			strSql += "and sub.subAccCode = " +
					"'" + KSPConstants.HACZ + "' ";
		}

		strSql += "and rownum <= 1 ";
		try {
			session = HibernateUtil.getSession();

			if (spIn.getAsString("IS_MKK").equals("0"))
				strSql += "and aim.memberByMbrIdOid.mbrId=:mbrId ";

			Query<?> query = session.createQuery(strSql);

			query.setParameter("registryNo", spIn.get("REGISTRY_NO").toInteger());
			if (spIn.getAsString("IS_MKK").equals("0"))
				query.setParameter("mbrId", spIn.getAsString("MBR_ID"));

			if (spIn.existsKey("OUT_OF_DISTRESS")) {
				if (query.list().size() == 1)
					spOut.put("HAS_DISTRESS_BALANCE", "1");
				else
					spOut.put("HAS_DISTRESS_BALANCE", "0");
			}
			else {
				if (query.list().size() == 1)
					spOut.put("HAS_DISTRESS_BALANCE", "0");
				else
					spOut.put("HAS_DISTRESS_BALANCE", "1");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spOut;
	}

	/**
	 * <b>Servis adi: </b>INSTRUCTION_GET_PL_BALANCES <br>
	 * <b>Amac: </b>Belli bir tarihteki sicil noya ait hesaplardaki tüm rehin/teminat bakiyelerini döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>REGISTRY_NO, BALANCE_DATE
	 * </ul>
	 * <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>TABLE[ISIN, EXCH_CODE, GROUP_CODE, SUB_ACC_CODE, SEC_TYPE_CODE, ADD_DEF_CODE, RCV_MBR_ID, SDR_MBR_ID, SDR_MBR_ACC_NO, BALANCE, COMM_SEC_TYPE_DESC]
	 * </ul>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_PL_BALANCES)
	public SP getPlBalances(SP spIn) throws KSPException {
		SP spOut = new SP();
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet result = null;
		StringBuilder sqlStr = new StringBuilder();

		try {
			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);
			String sqlHintPlBlncs = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_GET_PL_BALANCES_HINT", "").getKeyValue();
			String columnNames[] = new String[] {
					"ISIN",
					"EXCH_CODE",
					"GROUP_CODE",
					"SUB_ACC_CODE",
					"SEC_TYPE_CODE",
					"ADD_DEF_CODE",
					"RCV_MBR_ID",
					"RCV_MBR_ACC_NO",
					"SDR_MBR_ID",
					"SDR_MBR_ACC_NO",
					"BALANCE",
					"COMM_SEC_TYPE_DESC",
					"IVR_CODE"
			};

			sqlStr.append("   SELECT  ");
			sqlStr.append(sqlHintPlBlncs + " ");
			sqlStr.append(" i.isin, im.exch_code, sub.sub_acc_code, st.sec_type_code, ");
			sqlStr.append(" sad.add_def_code, mbr_rcv.mbr_id rcv_mbr_id, aim_rcv.mbr_acc_no rcv_mbr_acc_no, ");
			sqlStr.append(" aim_sdr.mbr_acc_no sdr_mbr_acc_no, mbr_sdr.mbr_id sdr_mbr_id, ");
			sqlStr.append(" sum(pl_bal.balance) balance, im.group_code, st.comm_sec_type_desc, i.ivr_code ");
			sqlStr.append(" FROM sec_types st, ");
			sqlStr.append(" isins i, ");
			sqlStr.append(" isins_mics im, ");
			sqlStr.append(" sub_accounts sub, ");
			sqlStr.append(" investors inv, ");
			sqlStr.append(" account_identities ai, ");
			sqlStr.append(" old_balance_details pl_bal, pl_list pl, ");
			sqlStr.append(" sec_additional_defs sad,  ");
			sqlStr.append(" accs_in_mbrs aim_rcv,  ");
			sqlStr.append(" accs_in_mbrs aim_sdr, ");
			sqlStr.append(" members mbr_rcv, ");
			sqlStr.append(" members mbr_sdr ");
			sqlStr.append(" WHERE pl_bal.record_status = 'A' ");
			sqlStr.append(" AND ai.record_status = 'A' ");
			sqlStr.append(" AND inv.record_status = 'A' ");
			sqlStr.append(" AND i.record_status = 'A' ");
			sqlStr.append(" AND im.record_status = 'A' ");
			sqlStr.append(" AND sub.record_status = 'A' ");
			sqlStr.append(" AND st.record_status = 'A' ");
			sqlStr.append(" AND sad.record_status = 'A' ");
			sqlStr.append(" AND aim_rcv.record_status = 'A' ");
			sqlStr.append(" AND aim_sdr.record_status = 'A' ");
			sqlStr.append(" AND mbr_rcv.record_status = 'A' ");
			sqlStr.append(" AND mbr_sdr.record_status = 'A' ");
			sqlStr.append(" AND ai.registry_no_oid = inv.objid ");
			sqlStr.append(" AND pl.objid = pl_bal.pl_list_oid  ");
			sqlStr.append(" AND pl.rcv_acc_id_oid = pl_bal.csd_acc_id_oid ");
			sqlStr.append(" AND pl.rcv_mbr_id_oid = pl_bal.mbr_id_oid  ");
			sqlStr.append(" AND pl.sdr_acc_id_oid = ai.csd_acc_id_oid  ");
			sqlStr.append(" AND pl_bal.sub_acc_code_oid = sub.objid  ");
			sqlStr.append(" AND pl_bal.isin_mic_oid = im.objid ");
			sqlStr.append(" AND im.isin_oid = i.objid ");
			sqlStr.append(" AND st.sec_type_code = i.det_class_code ");
			sqlStr.append(" AND sad.objid = pl_bal.add_def_code_oid ");
			sqlStr.append(" AND aim_rcv.csd_acc_id_oid = pl_bal.csd_acc_id_oid ");
			sqlStr.append(" AND aim_sdr.csd_acc_id_oid = pl.sdr_acc_id_oid ");
			sqlStr.append(" AND aim_rcv.mbr_id_oid = mbr_rcv.objid ");
			sqlStr.append(" AND aim_sdr.mbr_id_oid = mbr_sdr.objid ");
			sqlStr.append(" AND sub.sub_acc_code IN ('RHNA', 'RHNV') ");
			sqlStr.append(" AND inv.registry_no = ? ");
			sqlStr.append(" AND pl_bal.bal_tarih = TO_DATE (?, 'YYYYMMDD') ");
			sqlStr.append(" group by i.isin, im.exch_code, sub.sub_acc_code, st.sec_type_code, ");
			sqlStr.append(" sad.add_def_code, mbr_rcv.mbr_id , ");
			sqlStr.append(" aim_rcv.mbr_acc_no , aim_sdr.mbr_acc_no, ");
			sqlStr.append(" mbr_sdr.mbr_id , im.group_code, ");
			sqlStr.append(" st.comm_sec_type_desc, i.ivr_code ");
			sqlStr.append(" ORDER BY ");
			sqlStr.append(" st.comm_sec_type_desc asc, ");
			sqlStr.append(" mbr_sdr.mbr_id asc, ");
			sqlStr.append(" aim_sdr.mbr_acc_no asc, ");
			sqlStr.append(" i.isin asc, ");
			sqlStr.append(" sad.add_def_code asc, ");
			sqlStr.append(" sub.sub_acc_code asc ");

			pStatement = connection.prepareStatement(sqlStr.toString());
			pStatement.setString(1, spIn.getAsString("REGISTRY_NO"));
			pStatement.setString(2, spIn.getAsString("BALANCE_DATE"));
			result = pStatement.executeQuery();

			int i = 0;
			while (result.next()) {
				for (int j = 0; j < columnNames.length; j++)
					spOut.put("TABLE", i, columnNames[j], StringUtils.defaultString(result.getString(columnNames[j])));
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pStatement);
			JdbcUtil.close(connection);
		}

		return spOut;
	}

	/**
	 * <b>Servis adi: </b>INSTRUCTION_UPDATE_MBR_ISIN_BALANCES_MBR_ACC_NO <br>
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
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_UPDATE_MBR_ISIN_BALANCES_MBR_ACC_NO)
	public SP updateMbrIsinBalancesMbrAccNo(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			Session session = HibernateUtil.getSession();

			Query<MbrIsinBalance> query = session.createQuery("select mib from MbrIsinBalance mib where mib.mbrIdOid = :mbrIdOid and mib.mbrAccNo = :mbrAccNo");
			query.setParameter("mbrIdOid", spIn.getAsString("MBR_ID_OID"));
			query.setParameter("mbrAccNo", spIn.getAsString("OLD_MBR_ACC_NO"));

			List<MbrIsinBalance> listMbrIsinBalances = query.list();

			int updateIndex = 0;
			for (MbrIsinBalance mbrIsinBalance : listMbrIsinBalances) {
				spOut.put("TABLE", updateIndex++, "MIB_OBJID", mbrIsinBalance.getObjid());

				EntityUtil.lockObjectWithNoWaitByServiceCall(mbrIsinBalance);

				mbrIsinBalance.setMbrAccNo(spIn.getAsString("NEW_MBR_ACC_NO"));

				EntityUtil.saveOrUpdateEntity(mbrIsinBalance);
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_MEMBER_BALANCE_BY_ISIN)
	public SP getMemberBalanceByIsin(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		String sqlStr = "";

		try {
			session = HibernateUtil.getSession();
			sqlStr = "select bal.mbrIdOid, sum(bal.balance) "
					+ "from Balance bal "
					+ "where bal.isLast = 'E' "
					+ "and bal.isinMicOid=:isinMicOid "
					+ "group by bal.mbrIdOid";

			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("isinMicOid", spin.getAsString("ISIN_MIC_OID"));

			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				spout.put("BALANCE", i, "MEMBER_ID_OID", row[0].toString());
				spout.put("BALANCE", i, "ISIN_MIC_OID", spin.getAsString("ISIN_MIC_OID"));
				spout.put("BALANCE", i, "BALANCE", (BigDecimal) row[1]);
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
	 * <b>Servis adi: </b>INSTRUCTION_GET_ACCOUNT_BALANCE_SUM_BY_ISIN <br>
	 * <b>Amac: </b>Hesap, ISIN_MIC ve Ek Tanım'a göre bakiye toplamlarını döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>ACCOUNT_OID, ISIN_MIC_OID, ADD_DEF_CODE_OID
	 * </ul>
	 * <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>BALANCE table (OID, ACCOUNT_OID, ISIN_MIC_OID, ADD_DEF_CODE_OID, BALANCE)
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_ACCOUNT_BALANCE_SUM_BY_ISIN)
	public SP getAccountBalanceSumByIsin(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		String sqlStr = "";

		try {
			session = HibernateUtil.getSession();
			sqlStr = "select sum(bal.balance) "
					+ "from Balance bal "
					+ "where bal.balance>0 "
					+ "and bal.validTo > to_date(:yesterday,'YYYYMMDD') "
					+ "and bal.validFrom <= to_date(:yesterday,'YYYYMMDD') "
					+ "and bal.accountOid=:accountOid "
					+ "and bal.isinMicOid=:isinMicOid "
					+ "and bal.subAccountOid!=:gkrlOid "
					+ "and bal.addDefCodeOid in (:addDefCodeOid) "
					+ "group by bal.accountOid, bal.isinMicOid, bal.addDefCodeOid ";

			Query<?> query = session.createQuery(sqlStr);

			query.setParameter("accountOid", spin.getAsString("ACCOUNT_OID"));
			query.setParameter("isinMicOid", spin.getAsString("ISIN_MIC_OID"));
			query.setParameter("addDefCodeOid", spin.getAsString("ADD_DEF_CODE_OID"));
			query.setParameter("gkrlOid", spin.getAsString("GKRL_OID"));
			query.setParameter("yesterday", MKKDateTimeUtil.addDays(-1).toString());

			List<?> list = query.list();
			if (list.size() > 0) {
				spout.put("BALANCE", list.get(0).toString());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/** INSTRUCTION_GET_BALANCE_BY_ISINMICOID_DATE */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_BALANCE_BY_ISINMICOID_DATE)
	public SP getAccBalancesByIsinMicOidDate(SP spin) throws KSPException {
		SP spout = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			String balDate = spin.getAsString("BALANCE_DATE");
			String isinMicOid = spin.getAsString("ISIN_MIC_OID");

			StringBuilder sb = new StringBuilder();

			sb.append(" SELECT ");
			sb.append(CacheUtil.getGeneralParamByKeyCode("GET_BALANCE_BY_ISINMICOID_DATE_SQL_HINT", "").getKeyValue());
			sb.append(" balance0_.objid AS objid, ");
			sb.append(" balance0_.csd_acc_id_oid AS csd_acc_id_oid, ");
			sb.append(" balance0_.sub_acc_code_oid AS sub_acc_code_oid, ");
			sb.append(" balance0_.add_def_code_oid AS add_def_code_oid, ");
			sb.append(" balance0_.isin_mic_oid AS isin_mic_oid, ");
			sb.append(" balance0_.mbr_id_oid AS mbr_id_oid, ");
			sb.append(" balance0_.balance AS balance, ");
			sb.append(" balance0_.bal_tarih AS bal_tarih, ");
			sb.append(" balance0_.valid_until AS valid_until, ");
			sb.append(" balance0_.is_last AS is_last ");
			sb.append(" FROM balances balance0_ ");
			sb.append(" WHERE     (balance0_.isin_mic_oid = ?) ");
			sb.append(" AND (balance0_.balance > 0) ");
			sb.append(" AND (balance0_.valid_until > TO_DATE (?, 'YYYYMMDD')) ");
			sb.append(" AND (balance0_.bal_tarih <= TO_DATE (?, 'YYYYMMDD')) ");
			sb.append(" AND (balance0_.is_last = 'E') ");

			pstmt = conn.prepareStatement(sb.toString());

			pstmt.setString(1, isinMicOid);
			pstmt.setString(2, balDate);
			pstmt.setString(3, balDate);

			result = pstmt.executeQuery();
			int i = 0;
			while (result.next()) {
				spout.put("BALANCE", i, "OID", result.getString("objid"));
				spout.put("BALANCE", i, "ADD_DEF_CODE_OID", result.getString("add_def_code_oid"));
				spout.put("BALANCE", i, "ACCOUNT_OID", result.getString("csd_acc_id_oid"));
				spout.put("BALANCE", i, "SUBACCOUNT_OID", result.getString("sub_acc_code_oid"));
				spout.put("BALANCE", i, "ISIN_MIC_OID", result.getString("isin_mic_oid"));
				spout.put("BALANCE", i, "BALANCE", result.getString("balance"));
				spout.put("BALANCE", i, "MBR_ID_OID", result.getString("mbr_id_oid"));
				i++;
			}

			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);

			sb = new StringBuilder();
			sb.append(" SELECT ");
			sb.append(CacheUtil.getGeneralParamByKeyCode("GET_BALANCE_BY_ISINMICOID_DATE_SQL_HINT", "").getKeyValue());
			sb.append(" balance0_.objid AS objid, ");
			sb.append(" balance0_.csd_acc_id_oid AS csd_acc_id_oid, ");
			sb.append(" balance0_.sub_acc_code_oid AS sub_acc_code_oid, ");
			sb.append(" balance0_.add_def_code_oid AS add_def_code_oid, ");
			sb.append(" balance0_.isin_mic_oid AS isin_mic_oid, ");
			sb.append(" balance0_.mbr_id_oid AS mbr_id_oid, ");
			sb.append(" balance0_.balance AS balance, ");
			sb.append(" balance0_.bal_tarih AS bal_tarih, ");
			sb.append(" balance0_.valid_until AS valid_until, ");
			sb.append(" balance0_.is_last AS is_last ");
			sb.append(" FROM balances balance0_ ");
			sb.append(" WHERE     (balance0_.isin_mic_oid = ?) ");
			sb.append(" AND (balance0_.balance > 0) ");
			sb.append(" AND (balance0_.valid_until > TO_DATE (?, 'YYYYMMDD')) ");
			sb.append(" AND (balance0_.bal_tarih <= TO_DATE (?, 'YYYYMMDD')) ");
			sb.append(" AND (balance0_.is_last = 'H') ");

			pstmt = conn.prepareStatement(sb.toString());

			pstmt.setString(1, isinMicOid);
			pstmt.setString(2, balDate);
			pstmt.setString(3, balDate);
			result = pstmt.executeQuery();

			int j = 0;
			while (result.next()) {
				spout.put("BALANCE", i + j, "OID", result.getString("objid"));
				spout.put("BALANCE", i + j, "ADD_DEF_CODE_OID", result.getString("add_def_code_oid"));
				spout.put("BALANCE", i + j, "ACCOUNT_OID", result.getString("csd_acc_id_oid"));
				spout.put("BALANCE", i + j, "SUBACCOUNT_OID", result.getString("sub_acc_code_oid"));
				spout.put("BALANCE", i + j, "ISIN_MIC_OID", result.getString("isin_mic_oid"));
				spout.put("BALANCE", i + j, "BALANCE", result.getString("balance"));
				spout.put("BALANCE", i + j, "MBR_ID_OID", result.getString("mbr_id_oid"));
				j++;
			}

			spout.put("BALANCE_COUNT", i + j);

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

	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_BALANCE_BY_SUBACCCODE)
	public SP getAccBalancesBySubAccCodeOidDate(SP spin) throws KSPException {
		SP spout = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {
			String balDate = spin.getAsString("BALANCE_DATE");
			String secClassCode = spin.getAsString("SEC_CLASS_CODE");
			String subAccCodeOidList = spin.getAsString("SUB_ACC_CODE_OID_LIST");

			StringBuilder sqlBuffer2 = new StringBuilder();
			StringBuilder sqlBufferWhere = new StringBuilder();
			String ihracCode = "IH";

			if (spin.getAsString("NOTIHRAC").equals("1")) {
				sqlBuffer2.append(", MEMBERS mbr, MEMBER_CLASSES mc ");
				sqlBufferWhere.append("and bal.MBR_ID_OID = mbr.OBJID ");
				sqlBufferWhere.append("and mbr.MBR_CLASS_CODE_OID = mc.OBJID(+) ");
				sqlBufferWhere.append("and mc.MBR_CLASS_CODE <> ? ");
			}

			StringBuilder sqlBuffer = new StringBuilder();
			sqlBuffer.append("select ");
			sqlBuffer.append(CacheUtil.getGeneralParamByKeyCode("BF16_HINT", "").getKeyValue());
			sqlBuffer.append("bal.objid as objid, ");
			sqlBuffer.append("bal.csd_acc_id_oid as csd_acc_id_oid, ");
			sqlBuffer.append("bal.sub_acc_code_oid as sub_acc_code_oid, ");
			sqlBuffer.append("bal.add_def_code_oid as add_def_code_oid, ");
			sqlBuffer.append("bal.isin_mic_oid as isin_mic_oid, ");
			sqlBuffer.append("bal.mbr_id_oid as mbr_id_oid, ");
			sqlBuffer.append("bal.balance as balance, ");
			sqlBuffer.append("bal.bal_tarih as bal_tarih, ");
			sqlBuffer.append("bal.valid_until as valid_until, ");
			sqlBuffer.append("bal.is_last as is_last ");
			sqlBuffer.append("from   balances bal, ");
			sqlBuffer.append("sec_classes sc, ");
			sqlBuffer.append("sec_types st, ");
			sqlBuffer.append("isins_mics isinmic, ");
			sqlBuffer.append("isins isn ");
			sqlBuffer.append(sqlBuffer2);
			sqlBuffer.append("where       sc.record_status = 'A' ");
			sqlBuffer.append("and st.record_status = 'A' ");
			sqlBuffer.append("and isinmic.record_status = 'A' ");
			sqlBuffer.append("and isn.record_status = 'A' ");
			sqlBuffer.append("and ( (bal.isin_mic_oid = isinmic.objid) ");
			sqlBuffer.append("and (isn.det_class_code = st.sec_type_code ");
			sqlBuffer.append("and isinmic.isin_oid = isn.objid) ");
			sqlBuffer.append("and (st.sec_class_code_oid = sc.objid) ");
			sqlBuffer.append("and (sc.sec_class_code = ?) ");
			sqlBuffer.append("and (bal.balance > 0) ");
			sqlBuffer.append("and (bal.valid_until > to_date (?, 'YYYYMMDD')) ");
			sqlBuffer.append("and (bal.bal_tarih <= to_date (?, 'YYYYMMDD')) ");
			sqlBuffer.append(sqlBufferWhere);
			sqlBuffer.append("and (bal.sub_acc_code_oid not in (?))) ");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlBuffer.toString());

			pstmt.setString(1, secClassCode);
			pstmt.setString(2, balDate);
			pstmt.setString(3, balDate);
			pstmt.setString(5, subAccCodeOidList);
			if (spin.getAsString("NOTIHRAC").equals("1")) {
				pstmt.setString(4, ihracCode);
			}
			result = pstmt.executeQuery();
			int index = 0;

			while (result.next()) {
				spout.put("BALANCE", index, "BALANCE_DATE", balDate);
				spout.put("BALANCE", index, "CSD_ACC_ID_OID", result.getString("csd_acc_id_oid"));
				spout.put("BALANCE", index, "ISIN_MIC_OID", result.getString("isin_mic_oid"));
				spout.put("BALANCE", index, "ADD_DEF_CODE_OID", result.getString("add_def_code_oid"));
				spout.put("BALANCE", index, "BALANCE", result.getString("balance"));
				spout.put("BALANCE", index, "SUB_ACC_CODE_OID", result.getString("sub_acc_code_oid"));
				spout.put("BALANCE", index, "MBR_ID_OID", result.getString("mbr_id_oid"));
				index++;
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

	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_OLD_BALANCE_BY_SUBACCCODE)
	public SP getOldBalancesBySubAccCodeOid(SP spin) throws KSPException {
		SP spout = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {
			String subAccCodeOid = spin.getAsString("SUB_ACC_CODE_OID");
			String secClassCode = spin.getAsString("SEC_CLASS_CODE");
			String balDate = spin.getAsString("BALANCE_DATE");
			StringBuilder sqlStr2 = new StringBuilder();
			StringBuilder sqlStrWhere = new StringBuilder();
			StringBuilder sqlStr = new StringBuilder();
			String ihracCode = "IH";
			if (spin.getAsString("NOTIHRAC").equals("1")) {
				sqlStr2.append(",Members mbr, MEMBER_CLASSES mc ");
				sqlStrWhere.append("and bal.MBR_ID_OID = mbr.OBJID ");
				sqlStrWhere.append("and mbr.MBR_CLASS_CODE_OID = mc.OBJID(+) ");
				sqlStrWhere.append("and mc.MBR_CLASS_CODE <> ? ");
			}
			sqlStr.append("SELECT bal.objid AS objid, ");
			sqlStr.append("bal.csd_acc_id_oid AS csd_acc_id_oid, ");
			sqlStr.append("bal.sub_acc_code_oid AS sub_acc_code_oid, ");
			sqlStr.append("bal.add_def_code_oid AS add_def_code_oid, ");
			sqlStr.append("bal.isin_mic_oid AS isin_mic_oid, ");
			sqlStr.append("bal.mbr_id_oid AS mbr_id_oid, ");
			sqlStr.append("bal.balance AS balance, ");
			sqlStr.append("bal.bal_tarih AS bal_tarih, ");
			sqlStr.append("bal.pl_list_oid AS pl_list_oid ");
			sqlStr.append("FROM Old_Balance_Details bal, ");
			sqlStr.append("Sec_Classes sc, ");
			sqlStr.append("Sec_Types st, ");
			sqlStr.append("Isins_Mics im, ");
			sqlStr.append("isins isin ");
			sqlStr.append(sqlStr2.toString());
			sqlStr.append("where sc.record_status = 'A' ");
			sqlStr.append("and st.record_status = 'A' ");
			sqlStr.append("and im.record_status = 'A' ");
			sqlStr.append("AND isin.record_status = 'A' ");
			sqlStr.append("and bal.isin_Mic_Oid = im.objid ");
			sqlStr.append("AND isin.objid = im.isin_oid ");
			sqlStr.append("AND isin.det_Class_Code = st.sec_Type_Code ");
			sqlStr.append("and st.sec_class_code_oid = sc.objid ");
			sqlStr.append("and sc.sec_Class_Code = ? ");
			sqlStr.append("and bal.sub_acc_code_oid = ? ");
			sqlStr.append("and bal.bal_tarih = to_date(?,'YYYYMMDD')  ");
			sqlStr.append(sqlStrWhere.toString());

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlStr.toString());
			pstmt.setString(1, secClassCode);
			pstmt.setString(2, subAccCodeOid);
			pstmt.setString(3, balDate);
			if (spin.getAsString("NOTIHRAC").equals("1"))
				pstmt.setString(4, ihracCode);

			result = pstmt.executeQuery();
			int index = 0;
			while (result.next()) {
				spout.put("BALANCE", index, "BALANCE_DATE", balDate);
				spout.put("BALANCE", index, "CSD_ACC_ID_OID", result.getString("csd_acc_id_oid"));
				spout.put("BALANCE", index, "ISIN_MIC_OID", result.getString("isin_mic_oid"));
				spout.put("BALANCE", index, "ADD_DEF_CODE_OID", result.getString("add_def_code_oid"));
				spout.put("BALANCE", index, "BALANCE", result.getString("balance"));
				spout.put("BALANCE", index, "PL_LIST_OID", result.getString("pl_list_oid"));
				spout.put("BALANCE", index, "MBR_ID_OID", result.getString("mbr_id_oid"));
				index++;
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

	public static boolean higherPriorityInstExist(
			String accountOid,
			String subAccountOid,
			String isinMicOid,
			String addDefOid,
			String instId,
			String priority,
			boolean isFromOR14) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			
			//Gönderen tarafı boş olmayan talimatlar öncelik kontrolüne konu oluyor.
			if(StringUtils.isBlank(accountOid)) {
				MkkLogger.log(MkkLevel.INFO, "INST_ID: " + instId + " gönderen tarafı boş olduğundan öncelik kontrolüne girmedi.");
				return false;
			}
			
			String now = new MKKDateTime(false).toTimeString();
			
			StringBuilder queryBuilder = new StringBuilder();
	        queryBuilder.append("select 1 from Instruction instruction ");
			queryBuilder.append(" where instruction.isinsMicOid=:isinsMicOid ");
			queryBuilder.append("   and instruction.addDefCodeOid=:addDefCodeOid ");
			queryBuilder.append("   and instruction.accountByFromCsdAccIdOid =:accountOid ");
			queryBuilder.append("   and instruction.subAccountByFromSubAccCodeOid =:subAccCodeOid ");
			queryBuilder.append("   and ((instruction.vlEndDate >= to_date(:vlEndDate,'YYYYMMDD') and instruction.vlEndTime >= :vlEndTime) or instruction.vlEndDate > to_date(:vlEndDate,'YYYYMMDD')) ");
			queryBuilder.append("   and ((instruction.vlStartDate <= to_date(:vlStartDate,'YYYYMMDD') and instruction.vlStartTime <= :vlStartTime) or instruction.vlStartDate < to_date(:vlStartDate,'YYYYMMDD')) ");
			queryBuilder.append("   and (instruction.priority < :priority)");
			// Index kullanımı için bind variable kullanılmamıştır
			if(isFromOR14)
				queryBuilder.append(" and instruction.instStat in ('BB', 'BH', 'BK') ");
			else
				queryBuilder.append(" and instruction.instStat in ('BB', 'BH') ");
			
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("priority"      , new BigDecimal(priority));
			query.setParameter("accountOid"    , accountOid);
			query.setParameter("vlEndDate"     , new MKKDateTime(true).toDateString());
			query.setParameter("vlStartDate"   , new MKKDateTime(true).toDateString());
			query.setParameter("vlStartTime"   , now);
			query.setParameter("vlEndTime"	   , now);
			query.setParameter("subAccCodeOid" , subAccountOid);
			query.setParameter("addDefCodeOid" , addDefOid);
			query.setParameter("isinsMicOid"   , isinMicOid);
			query.setMaxResults(1);

			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	@SuppressWarnings("unchecked")
	public static List<Instruction> controlBalancePending(String accountOid, String subAccountOid, String isinMicOid, String addDefOid, String vlEndTime, String instId, String priority) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select instruction from Instruction instruction                ");
			queryBuilder.append("where instruction.isinsMicOid=:isinsMicOid                     ");
			queryBuilder.append("and instruction.addDefCodeOid=:addDefCodeOid                   ");
			queryBuilder.append("and instruction.accountByFromCsdAccIdOid =:accountOid          ");
			queryBuilder.append("and instruction.subAccountByFromSubAccCodeOid =:subAccCodeOid  ");
			queryBuilder.append("and instruction.instStat in (:instStat)                        ");
			queryBuilder.append("and instruction.vlEndDate >= to_date(:vlEndDate,'YYYYMMDD')    ");
			
			
			if (null != vlEndTime)
				queryBuilder.append("and instruction.vlEndTime >= :vlEndTime ");
			
			if (StringUtils.isNotBlank(instId) && StringUtils.isNotBlank(priority)) {
				queryBuilder.append("and ((instruction.priority =:priority and instruction.instId < :instId) OR (instruction.priority < :priority)) ");
			}

			queryBuilder.append("order by instruction.priority asc, instruction.csdPriority desc,            ");
			queryBuilder.append("instruction.instDate asc, instruction.instTime asc, instruction.amount asc, ");
			queryBuilder.append("instruction.instId asc, instruction.instSeqNo asc                           ");

			// Önce Bu Accounta Ait Bekleyen Talimatları Bulalım
			Query<Instruction> query = session.createQuery(queryBuilder.toString());

			if (null != vlEndTime)
				query.setParameter("vlEndTime", vlEndTime);
			
			if (StringUtils.isNotBlank(instId) && StringUtils.isNotBlank(priority)) {
				query.setParameter("priority", priority);
				query.setParameter("instId", instId);
			}
			
			String[] instStats = { KSPConstants.BAKIYE_BEKLEYEN, KSPConstants.BAKIYE_HAZIR };
			
			query.setParameter("accountOid",    accountOid);
			query.setParameter("vlEndDate",     new MKKDateTime(true).toDateString());
			query.setParameter("subAccCodeOid", subAccountOid);
			query.setParameter("addDefCodeOid", addDefOid);
			query.setParameter("isinsMicOid",   isinMicOid);
			query.setParameterList("instStat",  instStats);

			return query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * @param accOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getAccount(String accOid) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select aim.memberByMbrIdOid.objid from AccsInMbr aim where aim.account.objid =:accOid");
			query.setParameter("accOid", accOid);
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				spOut.put("MEMBER_ID_OID", (String) list.get(i));
				spOut.put("MBR_ID_OID", (String) list.get(i));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.INST_ADD_MULTIPLE_BALANCE_LOG)
	public SP addMultipleBalanceLog(SP spIn) throws KSPException {
		boolean addBalanceLog = CacheUtil.getGeneralParamByKeyCode(KSPConstants.ADD_BALANCE_LOG_PARAM, KSPConstants.EVET).getKeyValue().equals(KSPConstants.EVET);
		boolean addElusBalanceLog = CacheUtil.getGeneralParamByKeyCode(KSPConstants.ADD_ELUS_BALANCE_LOG_PARAM, KSPConstants.EVET).getKeyValue().equals(KSPConstants.EVET);
		boolean addElusBalanceLogWithSenk = CacheUtil.getGeneralParamByKeyCode(KSPConstants.ADD_ELUS_BALANCE_LOG_WITH_SENK, KSPConstants.HAYIR).getKeyValue().equals(KSPConstants.EVET);
		
		if(spIn.getSize(KSPConstants.BALANCE_LOG_LIST_KEY) == 0) {
			MkkLogger.log(MkkLevel.WARN, "addMultipleBalanceLog SP is empty !!!");
			return null;
		}
		
		String instructionOid = spIn.get(KSPConstants.BALANCE_LOG_LIST_KEY, 0, KSPConstants.BALANCE_LOG_SP_KEY).toSP().getAsString("MKK_INST_OID");
		
		String logPrefix = "addMultipleBalanceLog [ " + instructionOid + " ] >> ";
		if (addBalanceLog || addElusBalanceLog) {
			if (addBalanceLog) {
				spIn.setServiceName(MksServiceEnum.INST_ADD_BALANCE_LOG);
				ServiceExecuter.executeInQueue(spIn);

				MkkLogger.log(MkkLevel.INFO, logPrefix + "sent to queue for balanceLog");
			}

			if (addElusBalanceLog && (addElusBalanceLogWithSenk || !addBalanceLog)) {
				try {
					for (int i = 0; i < spIn.getSize(KSPConstants.BALANCE_LOG_LIST_KEY); i++) {
						SP balanceSP = spIn.get(KSPConstants.BALANCE_LOG_LIST_KEY, i, KSPConstants.BALANCE_LOG_SP_KEY).toSP();
						balanceSP.setServiceName(MksServiceEnum.INST_ADD_ELUS_BALANCE_LOG);
						if (addElusBalanceLogWithSenk) {
							ServiceExecuter.execute(balanceSP);
							MkkLogger.log(MkkLevel.INFO, logPrefix + "elus balance log added. Type: " + balanceSP.getAsString("OP_TYPE"));
						}
						else {
							IsinsMic isinsMic = HibernateUtil.getSession().get(IsinsMic.class, balanceSP.getAsString("MKK_INST_ISINS_MIC_OID"));
							if (isinsMic != null && StringUtils.equals(KSPConstants.MICS_ELUS, isinsMic.getMic().getMic())) {
								ServiceExecuter.executeInQueue(balanceSP);
								MkkLogger.log(MkkLevel.INFO, logPrefix + "sent to queue for elusBalanceLog");
							}
						}
					}
				}
				catch (Exception e2) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + "error occured while adding elus balance log : " + e2.getMessage());
					ExceptionHandler.throwException(e2);
				}
			}
		}
		else {
			MkkLogger.log(MkkLevel.INFO, logPrefix + "didn't send to queue because of general param");
		}
		
		return null;
	}

	@MksService(serviceName = MksServiceEnum.INST_ADD_BALANCE_LOG, queueName = JMSConstants.WEBLOGIC_JMS_BALANCE_LOG_QUEUE)
	public SP addBalanceLog(SP spin) throws KSPException {
		
		SP balanceSP = null;
		try {
			
			for (int i = 0; i < spin.getSize(KSPConstants.BALANCE_LOG_LIST_KEY); i++) {
				balanceSP = spin.get(KSPConstants.BALANCE_LOG_LIST_KEY, i, KSPConstants.BALANCE_LOG_SP_KEY).toSP();

				BalanceLog balLog = new BalanceLog();
				balLog.setBalanceOid(balanceSP.getAsString("BALANCE_OID"));
				balLog.setPrevBalanceOid(balanceSP.getAsString("PREV_BALANCE_OID"));
				balLog.setInstOid(balanceSP.getAsString("MKK_INST_OID"));
				balLog.setPrevAmount(new BigDecimal(balanceSP.getAsString("PREV_AMOUNT")));
				balLog.setNextAmount(new BigDecimal(balanceSP.getAsString("NEXT_AMOUNT")));
				balLog.setOpDate(MKKDateTimeUtil.parseDateTimeDotFormattedString(balanceSP.getAsString("OP_DATE")));
				balLog.setOpType(balanceSP.getAsString("OP_TYPE"));
				balLog.setInstCodeOid(balanceSP.getAsString("MKK_INST_CODE_OID"));

				EntityUtil.saveOrUpdateEntity(balLog);

				if (CacheUtil.getGeneralParamByKeyCode(KSPConstants.ADD_ELUS_BALANCE_LOG_PARAM, KSPConstants.EVET).getKeyValue().equals(KSPConstants.EVET)
				        && CacheUtil.getGeneralParamByKeyCode(KSPConstants.ADD_ELUS_BALANCE_LOG_WITH_SENK, KSPConstants.HAYIR).getKeyValue().equals(KSPConstants.HAYIR)) {

					addElusIsinBalance(balanceSP);
				}
			}
			
			HibernateUtil.getSession().flush();
		}
		catch (Exception e) {
			if (balanceSP != null) {
				StringBuilder logBuilder = new StringBuilder();
				logBuilder.append("INST_ADD_BALANCE_LOG >> addBalanceLog : ");
				logBuilder.append("\n BALANCE_OID: " + balanceSP.getAsStringNotFound("BALANCE_OID"));
				logBuilder.append("\n PREV_BALANCE_OID: " + balanceSP.getAsStringNotFound("PREV_BALANCE_OID"));
				logBuilder.append("\n MKK_INST_OID: " + balanceSP.getAsStringNotFound("MKK_INST_OID"));
				logBuilder.append("\n PREV_AMOUNT: " + balanceSP.getAsStringNotFound("PREV_AMOUNT"));
				logBuilder.append("\n NEXT_AMOUNT: " + balanceSP.getAsStringNotFound("NEXT_AMOUNT"));
				logBuilder.append("\n OP_DATE: " + balanceSP.getAsStringNotFound("OP_DATE"));
				logBuilder.append("\n OP_TYPE: " + balanceSP.getAsStringNotFound("OP_TYPE"));
				logBuilder.append("\n " + (balanceSP.existsKey("MKK_INST_CODE_OID") ? ", MKK_INST_CODE_OID: " + balanceSP.getAsString("MKK_INST_CODE_OID") : ""));
				MkkLogger.log(MkkLevel.WARN, logBuilder.toString(), e);
			}
			else
				MkkLogger.log(MkkLevel.ERROR, "Error occured while adding balancelog", e);
			
			throw new KSPException(ErrorConstants.M083_errorCode, "Log atılamadığından işlem gerçekleştirilemiyor.");
		}
	
		return null;
	}
	
	@MksService(serviceName = MksServiceEnum.INST_ADD_ELUS_ISIN_BALANCE_BY_INSTRUCTION)
	public SP addElusIsinBalanceByInstruction(SP instructionSP) throws KSPException {
		try {
			String micCode = getMicFromIsinMicOid(instructionSP.getAsString(PARAM_KEY_MKK_INST_ISINMIC_OID));
			if (!micCode.equals(KSPConstants.MICS_ELUS))
				return null;
			
			InstructionCode instCode = CacheHelper.getCacheByOid(instructionSP.getAsString(PARAM_KEY_MKK_INST_CODE_OID), InstructionCode.class);

			if (instructionSP.existsAndNotBlank(PARAM_KEY_MKK_INST_FROM_ACC_OID)) {
				SP decreaseSP = new SP();
				decreaseSP.put(PARAM_KEY_MKK_INST_CODE            , instCode.getInstCode());
				decreaseSP.put(PARAM_KEY_MKK_INST_OID             , instructionSP.getAsString(PARAM_KEY_MKK_INST_OID));
				decreaseSP.put(PARAM_KEY_MKK_INST_DATE            , instructionSP.getAsString(PARAM_KEY_MKK_INST_DATE));
				decreaseSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID    , instructionSP.getAsString(PARAM_KEY_MKK_INST_FROM_ACC_OID));
				decreaseSP.put(PARAM_KEY_MKK_INST_CODE_OID        , instructionSP.getAsString(PARAM_KEY_MKK_INST_CODE_OID));
				decreaseSP.put(PARAM_KEY_MKK_INST_ACC_OID         , instructionSP.getAsString(PARAM_KEY_MKK_INST_FROM_ACC_OID));
				decreaseSP.put(PARAM_KEY_MKK_INST_SUB_ACC_OID     , instructionSP.getAsString(PARAM_KEY_MKK_INST_FROM_SUB_OID));
				decreaseSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, instructionSP.getAsString(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID));
				decreaseSP.put(PARAM_KEY_MKK_INST_ISINS_MIC_OID   , instructionSP.getAsString(PARAM_KEY_MKK_INST_ISINMIC_OID));
				decreaseSP.put(PARAM_KEY_MKK_INST_MBR_ID_OID      , instructionSP.getAsString(PARAM_KEY_MKK_INST_FROM_MEMBER_OID));
				decreaseSP.put(PARAM_KEY_MKK_INST_BALANCE         , instructionSP.getAsString(PARAM_KEY_MKK_INST_AMOUNT));
				decreaseSP.put(PARAM_KEY_OP_TYPE, KSPConstants.DECREASE);

				addElusIsinBalance(decreaseSP);
			}

			if (instructionSP.existsAndNotBlank(PARAM_KEY_MKK_INST_TO_ACC_OID)) {
				SP increaseSP = new SP();
				increaseSP.put(PARAM_KEY_MKK_INST_CODE            , instCode.getInstCode());
				increaseSP.put(PARAM_KEY_MKK_INST_OID             , instructionSP.getAsString(PARAM_KEY_MKK_INST_OID));
				increaseSP.put(PARAM_KEY_MKK_INST_DATE            , instructionSP.getAsString(PARAM_KEY_MKK_INST_DATE));
				increaseSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID    , instructionSP.getAsString(PARAM_KEY_MKK_INST_FROM_ACC_OID));
				increaseSP.put(PARAM_KEY_MKK_INST_CODE_OID        , instructionSP.getAsString(PARAM_KEY_MKK_INST_CODE_OID));
				increaseSP.put(PARAM_KEY_MKK_INST_ACC_OID         , instructionSP.getAsString(PARAM_KEY_MKK_INST_TO_ACC_OID));
				increaseSP.put(PARAM_KEY_MKK_INST_SUB_ACC_OID     , instructionSP.getAsString(PARAM_KEY_MKK_INST_TO_SUB_OID));
				increaseSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, instructionSP.getAsString(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID));
				increaseSP.put(PARAM_KEY_MKK_INST_ISINS_MIC_OID   , instructionSP.getAsString(PARAM_KEY_MKK_INST_ISINMIC_OID));
				increaseSP.put(PARAM_KEY_MKK_INST_MBR_ID_OID      , instructionSP.getAsString(PARAM_KEY_MKK_INST_TO_MEMBER_OID));
				increaseSP.put(PARAM_KEY_MKK_INST_BALANCE         , instructionSP.getAsString(PARAM_KEY_MKK_INST_AMOUNT));
				increaseSP.put(PARAM_KEY_OP_TYPE, KSPConstants.INCREASE);

				addElusIsinBalance(increaseSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	// ************************************** ElusIsinBalances **********************************************//
	@MksService(serviceName = MksServiceEnum.INST_ADD_ELUS_BALANCE_LOG, queueName = JMSConstants.WEBLOGIC_JMS_BALANCE_LOG_QUEUE)
	public SP addElusIsinBalance(SP spin) throws KSPException {
		String errorLogBuff = "";
		try {
			Session session = HibernateUtil.getSession();
			String opType = spin.getAsString("OP_TYPE");
			String accountOid = spin.getAsString("MKK_INST_ACC_OID");
			String subAccOid = spin.getAsString("MKK_INST_SUB_ACC_OID");
			String addDefCodeOid = spin.getAsString("MKK_INST_ADD_DEF_CODE_OID");
			String isinsMicOid = spin.getAsString("MKK_INST_ISINS_MIC_OID");
			String instCodeOid = spin.existsKey("MKK_INST_CODE_OID") ? spin.getAsString("MKK_INST_CODE_OID") : "";
			String instOid = spin.getAsString("MKK_INST_OID");
			BigDecimal amount = new BigDecimal(spin.getAsString("MKK_INST_BALANCE"));

			boolean dontAddBalanceLog = spin.existsAndNotBlank("MKK_INST_DONT_ADD_ELUS_BALANCE_LOG") ? spin.get("MKK_INST_DONT_ADD_ELUS_BALANCE_LOG").toBoolean() : false;
			if (dontAddBalanceLog) {
				MkkLogger.log(MkkLevel.INFO, "[ " + instOid + " ] parametreden dolayı ELUS_BALANCE_LOG işlemleri yapılmadı.");
				return null;
			}

			IsinsMic im = session.get(IsinsMic.class, isinsMicOid);
			if (StringUtils.equals(KSPConstants.MICS_ELUS, im.getMic().getMic())) {
				StringBuilder logBuff = new StringBuilder();
				logBuff.append("insertUpdateElusIsinBalance" + "\n");
				logBuff.append("OP_TYPE: " + opType + "\n");
				logBuff.append("MKK_INST_ACC_OID: " + accountOid + "\n");
				logBuff.append("MKK_INST_SUB_ACC_OID: " + subAccOid + "\n");
				logBuff.append("MKK_INST_ADD_DEF_CODE_OID: " + addDefCodeOid + "\n");
				logBuff.append("MKK_INST_ISINS_MIC_OID: " + isinsMicOid + "\n");
				logBuff.append("MKK_INST_CODE_OID: " + instCodeOid + "\n");
				logBuff.append("MKK_INST_OID: " + instOid + "\n");
				logBuff.append("AMOUNT: " + amount + "\n");
				errorLogBuff = logBuff.toString();

				if (StringUtils.isBlank(instOid)) {
					MkkLogger.log(MkkLevel.WARN, logBuff.toString() + "\n addElusIsinBalance--> instOid Null!!");
					throw new KSPException(ErrorConstants.US100_errorCode);
				}

				String instDate = "";
				String fromAccountOid = "";
				if (spin.existsAndNotBlank("MKK_INST_DATE") && spin.existsAndNotBlank("MKK_INST_FROM_ACC_OID")) {
					instDate = spin.getAsString("MKK_INST_DATE");
					fromAccountOid = spin.getAsString("MKK_INST_FROM_ACC_OID");
				}
				else {
					Instruction instruction = getInstructionWithRetry(instOid);
					if (instruction == null) {
						MkkLogger.log(MkkLevel.WARN, logBuff.toString() + " addElusIsinBalance--> Talimat Null :" + instOid + "\n");
						throw new KSPException(ErrorConstants.US100_errorCode);
					}

					instDate = instruction.getInstDate();
					fromAccountOid = instruction.getAccountByFromCsdAccIdOid();
					if (StringUtils.isEmpty(instCodeOid))
						instCodeOid = instruction.getInstCodeOid();
				}

				InstructionCode instCode = session.get(InstructionCode.class, instCodeOid);
				if (StringUtils.equals(KSPConstants.INCREASE, opType))
					increaseElusIsinBalance(accountOid, addDefCodeOid, isinsMicOid, amount, subAccOid, instOid, instDate, fromAccountOid, instCode, logBuff);
				else
					decreaseElusIsinBalance(accountOid, addDefCodeOid, isinsMicOid, amount, subAccOid, instOid, instDate, instCode, logBuff);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Hata olustu !! \n" + errorLogBuff, e);
			throw new KSPException(ErrorConstants.M083_errorCode, "Log atılamadığından işlem gerçekleştirilemiyor.");
		}

		return null;
	}

	private static void increaseElusIsinBalance(String accountOid, String addDefCodeOid, String isinsMicOid, BigDecimal amount, String subAccOid, String instructionOid, String instDateStr,
	        String fromAccOid, InstructionCode instCode, StringBuilder logBuff) throws KSPException {

		boolean instCodeInParamsRealize = false;
		BigDecimal zero = BigDecimal.ZERO;
		Date sysDate = new MKKDateTime(true).getTime();
		String todayStr = new MKKDateTime(true).toDateString();
		List<ElusIsinBalance> list = null;
		ElusIsinBalance elusLogIn = null;
		StringBuilder logPrefix = logBuff;
		String balDate = "";
		BigDecimal entryAmount = BigDecimal.ZERO;
		int reTryCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("ELUS_ISIN_BALANCE_LOG_RETRY_COUNT", "10").getKeyValue());
		BigDecimal instructionAmount = amount;
		int k = 0;
		try {
			Date instDate = StringUtils.isEmpty(instructionOid) ? sysDate : new MKKDateTime(instDateStr).getTime();
			instCodeInParamsRealize = instCodeInParams("ELUS_ISIN_BALANCE_LOG_INST_CODES_REALIZE", KSPConstants.ELUS_ALIS_SATIS_TALIMATI + "," + KSPConstants.IHRAC_TRASFER_HAVUZ_CIKIS_TALIMATI,
			        instCode.getInstCode());// USALS, USIHC
			boolean resetBalDate = instCodeInParamsRealize ? true : isElusSubAccountBlockage(instCode, instructionOid);
			// ********************************************************************* USALS, USIHC *******************************************************************************
			if (resetBalDate) {
				for (k = 0; k < reTryCount; k++) {
					List<ElusIsinBalanceEntry> entryList = getElusIsinBalanceEntry(StringUtils.isNotEmpty(instructionOid) ? instructionOid : instCode.getObjid(), null, null,
					        StringUtils.isEmpty(instructionOid) ? todayStr : null, false, false, KSPConstants.DECREASE, logBuff);
					if (!entryList.isEmpty()) {
						for (int c = 0; c < entryList.size(); c++) {
							logBuff = logPrefix;
							logBuff.append(" USALS DENEME TUR : " + (c + 1) + "\n");
							ElusIsinBalanceEntry entry = entryList.get(c);
							entryAmount = entry.getAmount();
							balDate = new MKKDateTime(true).toDateString();

							list = getElusIsinBalance(isinsMicOid, accountOid, addDefCodeOid, subAccOid, "", balDate, false, false, false, null, logBuff);
							if (!list.isEmpty()) {
								increaseAmount(list, entryAmount, instructionOid, instructionAmount, logPrefix);
							}
							else {// Aynı güne ait log kaydı yoksa yeni opDate + balDate = sysDate kayıt yaratılır.
								elusLogIn = newElusIsinBalance(accountOid, addDefCodeOid, isinsMicOid, entryAmount, zero, subAccOid, sysDate, new MKKDateTime(balDate).getTime(), instructionOid);
								logBuff.append("METHOD : USALS-USIHC newElusIsinBalance elusLogOid : " + elusLogIn.getObjid() + "\n");
								newElusIsinBalanceEntry(accountOid, addDefCodeOid, isinsMicOid, entryAmount, amount, subAccOid, instDate, elusLogIn.getDepoDate(), instructionOid, elusLogIn.getObjid(), KSPConstants.INCREASE);
							}

						}
						break;
					}
					else
						Thread.sleep(1000);
				}

				if (k == reTryCount)// Decrease işlemi yapılana kadar denemeli
					throw new KSPException(ErrorConstants.US100_errorCode);
			}
			else {
				ElusIsinBalance elusLog = null;
				if (StringUtils.isEmpty(fromAccOid)) { // sonsuzdan gelen bakiye kayıtları için
					list = getElusIsinBalance(isinsMicOid, accountOid, addDefCodeOid, subAccOid, instDateStr, "", false, false, false, null, logBuff);
					if (!list.isEmpty())
						increaseAmount(list, amount, instructionOid, instructionAmount, logPrefix);
					else { // Aynı güne ait log kaydı yoksa instdate tarihli yeni kayıt yaratılır.
						elusLogIn = newElusIsinBalance(accountOid, addDefCodeOid, isinsMicOid, amount, zero, subAccOid, new MKKDateTime(instDateStr).getTime(), sysDate, instructionOid);
						logBuff.append("METHOD : EXPORT newElusIsinBalance elusLogOid : " + elusLogIn.getObjid() + "\n");
						newElusIsinBalanceEntry(accountOid, addDefCodeOid, isinsMicOid, amount, amount, subAccOid, instDate, elusLogIn.getDepoDate(), instructionOid, elusLogIn.getObjid(), KSPConstants.INCREASE);
					}
				}
				else {
					for (k = 0; k < reTryCount; k++) {
						logBuff = logPrefix;
						logBuff.append("DENEME TUR : " + (k + 1) + "\n");
						List<ElusIsinBalanceEntry> entryList = getElusIsinBalanceEntry(StringUtils.isNotEmpty(instructionOid) ? instructionOid : instCode.getObjid(), null, null,
						        StringUtils.isEmpty(instructionOid) ? todayStr : null, false, false, KSPConstants.DECREASE, instructionAmount, true, logBuff);
						if (!entryList.isEmpty()) {
							for (int c = 0; c < entryList.size(); c++) {
								logBuff = logPrefix;
								ElusIsinBalanceEntry entry = entryList.get(c);
								entryAmount = entry.getAmount();
								balDate = new MKKDateTime(entry.getBalDate()).toDateString();
								List<ElusIsinBalance> createdBeforeList = getElusIsinBalance(isinsMicOid, accountOid, addDefCodeOid, subAccOid, "", balDate, false, false, false, null, logBuff);
								if (!createdBeforeList.isEmpty()) {
									increaseAmount(createdBeforeList, entryAmount, instructionOid, instructionAmount, logPrefix);
								}
								else {
									elusLog = newElusIsinBalance(accountOid, addDefCodeOid, isinsMicOid, entryAmount, zero, subAccOid, sysDate, entry.getBalDate(), instructionOid);
									logBuff.append("METHOD : INCREASE newElusIsinBalance elusLogOid : " + elusLog.getObjid() + "\n");
									newElusIsinBalanceEntry(accountOid, addDefCodeOid, isinsMicOid, entryAmount, amount, subAccOid, instDate, entry.getBalDate(), instructionOid, elusLog.getObjid(), KSPConstants.INCREASE);
								}
							}
							break;
						}
						else
							Thread.sleep(1000);
					}

					if (k == reTryCount)// Decrease işlemi yapılana kadar denemeli
						throw new KSPException(ErrorConstants.US100_errorCode);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			MkkLogger.log(MkkLevel.INFO, "METHOD : increaseElusIsinBalance : " + logBuff.toString());
		}
	}

	private static void decreaseElusIsinBalance(String accountOid, String addDefCodeOid, String isinsMicOid, BigDecimal amount, String subAccOid, String instructionOid, String instDateStr,
			InstructionCode instCode, StringBuilder logBuff) throws KSPException {

		Date sysDate = new MKKDateTime(true).getTime();
		List<ElusIsinBalance> list = null;
		List<ElusIsinBalanceEntry> entryList = null;
		StringBuilder logPrefix = logBuff;
		try {
			boolean instCodeInParamsExport = instCodeInParams("ELUS_ISIN_BALANCE_LOG_INST_CODES_EXPORT", KSPConstants.IHRAC_TRASFER_HAVUZ_CIKIS_TALIMATI, instCode.getInstCode());
			Session session = HibernateUtil.getSession();

			int reTryCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("ELUS_ISIN_BALANCE_LOG_RETRY_COUNT", "10").getKeyValue());
			String instCodeInstOid = StringUtils.isNotEmpty(instructionOid) ? instructionOid : instCode.getObjid();
			int i = 0;
			// ************************************************************************ EXPORT ****************************************************************
			if (instCodeInParamsExport) {
				// Sonsuzdan gelen USIHG talimatının gerçekleşip havuzda bakiye olmasına göre USIHC talimatı gerçekleşecektir, bu sebepten deneme yapılmaktadır
				for (i = 0; i < reTryCount; i++) {
					logBuff = logPrefix;
					logBuff.append("EXPORT DENEME TUR : " + (i + 1) + "\n");
					list = getElusIsinBalance(isinsMicOid, accountOid, addDefCodeOid, subAccOid, instDateStr, new MKKDateTime(true).toDateString(), true, false, true, null, logBuff);
					if (!list.isEmpty()) {
						decreaseAmount(list, amount, instructionOid, sysDate, logBuff, instCodeInstOid);
						break;
					}
					else
						Thread.sleep(1000);
				}
				if (i == reTryCount)// Deneme sonucunda kayıt bulunamamıştır.
					throw new KSPException(ErrorConstants.US100_errorCode);
			}
			// ************************************************************** BLOCKAGE - REALIZE - CANCEL ****************************************************
			else {
				ElusInstCodeRelation relation = getInstCodeRelation(instCode);
				// ***************************************************************** BLOCKAGE ****************************************************************
				if (StringUtils.equals(relation.getInstCodeType(), KSPConstants.INST_CODE_TYPE_BLOCKAGE)) {
					for (i = 0; i < reTryCount; i++) {
						logBuff = logPrefix;
						logBuff.append("BLOCKAGE DENEME TUR : " + (i + 1) + "\n");
						if (StringUtils.equals(subAccOid, new SubAccountModel().findBySubAccCode(KSPConstants.TICARET_BORSASI_BLOKAJ_ALT_HESABI).getObjid()))
							list = getElusIsinBalance(isinsMicOid, accountOid, addDefCodeOid, subAccOid, "", "", true, false, false, amount, logBuff);
						else
							list = getElusIsinBalance(isinsMicOid, accountOid, addDefCodeOid, subAccOid, "", "", true, false, false, null, logBuff);

						if (!list.isEmpty()) {
							decreaseAmount(list, amount, instructionOid, sysDate, logBuff, instCodeInstOid);
							break;
						}
						else
							Thread.sleep(1000);
					}
					if (i == reTryCount)// Kayıt bulunana kadar denemeli
						throw new KSPException(ErrorConstants.US100_errorCode);
				}
				// ************************************************************** REALIZE ***********************************************************************
				else if (StringUtils.equals(relation.getInstCodeType(), KSPConstants.INST_CODE_TYPE_REALIZE)) {
					// USALS veya Blokajdan gelen gerçekleştirme
					for (i = 0; i < reTryCount; i++) {
						logBuff = logPrefix;
						logBuff.append("REALIZE DENEME TUR : " + (i + 1) + "\n");

						// 1. realizeInstOid e gore kayitlari bul
						entryList = getElusIsinBalanceEntryList("", instructionOid, KSPConstants.INCREASE, StringUtils.equals(relation.getOrderFlag(), KSPConstants.ORDER_FLAG_LIFO), logBuff, amount);

						// 2. realizeInstOid e gore bulamaz isek bu sefer son 1 haftalik Entry kayitlari uzerinden bulmaya calis
						if (entryList.isEmpty()) {
							list = getElusIsinBalanceByEntry(isinsMicOid, accountOid, addDefCodeOid, subAccOid, KSPConstants.INCREASE, amount,
							        StringUtils.equals(relation.getOrderFlag(), KSPConstants.ORDER_FLAG_LIFO), logBuff);

							// 3. son 1 haftalik Entry kayitlari uzerinden bulamazsak bu sefer istenilen Amount kadar olan kayitlari bul
							if (list.isEmpty())
								list = getElusIsinBalance(isinsMicOid, accountOid, addDefCodeOid, subAccOid, "", "", true, false,
								        StringUtils.equals(relation.getOrderFlag(), KSPConstants.ORDER_FLAG_LIFO), amount, logBuff);
						}
						else {
							// Clear RealizeInstOid
							SP serviceSP = new SP();
							serviceSP.setServiceName(MksServiceEnum.INSTRUCTION_ELUS_CLEAR_CANCEL_REALIZE_INST_OID);
							serviceSP.put(PARAM_KEY_REALIZE_INST_OID, instructionOid);
							ServiceExecuter.executeInNewTx(serviceSP);
							
							decreaseAmountWithEntryList(entryList, amount, instructionOid, sysDate, logBuff, instCodeInstOid);
							break;
						}

						if (!list.isEmpty()) {
							decreaseAmount(list, amount, instructionOid, sysDate, logBuff, instCodeInstOid);
							break;
						}
						else
							Thread.sleep(1000);
					}
					if (i == reTryCount)// Kayıt bulunana kadar denemeli
						throw new KSPException(ErrorConstants.US100_errorCode);
				}
				// *********************************************************** CANCEL **********************************************************************
				else {
					for (i = 0; i < reTryCount; i++) {
						logBuff = logPrefix;
						logBuff.append("CANCEL DENEME TUR : " + (i + 1) + "\n");

						// 1. cancelInstOid e gore kayitlari bul
						entryList = getElusIsinBalanceEntryList(instructionOid, "", KSPConstants.INCREASE, StringUtils.equals(relation.getOrderFlag(), KSPConstants.ORDER_FLAG_LIFO), logBuff, amount);
						if (entryList.isEmpty()) {
							// 2. realizeInstOid e gore bulamaz isek bu sefer son 1 haftalik Entry kayitlari uzerinden bulmaya calis
							list = getElusIsinBalanceByEntry(isinsMicOid, accountOid, addDefCodeOid, subAccOid, KSPConstants.INCREASE, amount,
							        StringUtils.equals(relation.getOrderFlag(), KSPConstants.ORDER_FLAG_LIFO), logBuff);

							// 3. son 1 haftalik Entry kayitlari uzerinden bulamazsak isinsMicOid, accountOid, addDefCodeOid, subAccOid ile Log kaydi bulmaya calisiyoruz
							if (list.isEmpty())
								list = getElusIsinBalance(isinsMicOid, accountOid, addDefCodeOid, subAccOid, "", "", true, true,
								        StringUtils.equals(relation.getOrderFlag(), KSPConstants.ORDER_FLAG_LIFO), amount, logBuff);
							
							if (!list.isEmpty()) {
								decreaseAmount(list, amount, instructionOid, sysDate, logBuff, instCodeInstOid);
								break;
							}
							else
								Thread.sleep(1000);
						}
						else {
							// Clear CancelInstOid
							SP serviceSP = new SP();
							serviceSP.setServiceName(MksServiceEnum.INSTRUCTION_ELUS_CLEAR_CANCEL_REALIZE_INST_OID);
							serviceSP.put(PARAM_KEY_CANCEL_INST_OID, instructionOid);
							ServiceExecuter.executeInNewTx(serviceSP);
							
							decreaseAmountWithEntryList(entryList, amount, instructionOid, sysDate, logBuff, instCodeInstOid);
							break;
						}
					}

					if (i == reTryCount)// Kayıt bulunana kadar denemeli
						throw new KSPException(ErrorConstants.US100_errorCode);
				}
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void increaseAmount(List<ElusIsinBalance> list, BigDecimal amount, String instOid, BigDecimal instructionAmount, StringBuilder logBuilder) throws KSPException {
		ElusIsinBalance elusLogIn = null;
		BigDecimal oldAmount = BigDecimal.ZERO;
		Date sysDate = new MKKDateTime(true).getTime();
		try {
			if (!list.isEmpty()) {
				Session session = HibernateUtil.getSession();

				String balanceOid = list.get(0).getObjid();
				elusLogIn = session.get(ElusIsinBalance.class, balanceOid);

				lockEntityWithRetry(elusLogIn, balanceOid, logBuilder);

				MkkLogger.log(MkkLevel.INFO, (logBuilder != null ? logBuilder.toString() : "") + "\n" + " Increase edilen ElusBalanceLogOid : " + elusLogIn.getObjid());

				oldAmount = elusLogIn.getAmount();
				elusLogIn.setPreviousAmount(oldAmount);
				elusLogIn.setAmount(elusLogIn.getAmount().add(amount));
				elusLogIn.setOpDate(sysDate);

				EntityUtil.saveOrUpdateEntity(elusLogIn);
				session.flush();

				newElusIsinBalanceEntry(elusLogIn.getAccountOid(), elusLogIn.getAddDefCodeOid(), elusLogIn.getIsinMicOid(), amount, instructionAmount, elusLogIn.getSubAccOid(), sysDate,
				        elusLogIn.getDepoDate(), instOid, elusLogIn.getObjid(), KSPConstants.INCREASE);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void decreaseAmount(List<ElusIsinBalance> list, BigDecimal amount, String instOid, Date opDate, StringBuilder logBuilder, String instCodeInstOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String balanceOid;
			BigDecimal oldAmount;
			BigDecimal zero = BigDecimal.ZERO;
			BigDecimal instructionAmount = amount;
			Date sysDate = new MKKDateTime(true).getTime();
			
			for (ElusIsinBalance elusLogIn : list) {

				balanceOid = elusLogIn.getObjid();

				lockEntityWithRetry(elusLogIn, balanceOid, logBuilder);
				
				MkkLogger.log(MkkLevel.INFO, logBuilder.toString() + "\n" + " Decrease edilen ElusBalanceLogOid : " + elusLogIn.getObjid());

				if (elusLogIn.getAmount().compareTo(BigDecimal.ZERO) == 0)
					throw new KSPException(ErrorConstants.B099_errorCode, "Bakiye yetersiz.");

				oldAmount = elusLogIn.getAmount();
				elusLogIn.setPreviousAmount(oldAmount);
				elusLogIn.setInstOid(instOid);

				if (elusLogIn.getAmount().compareTo(amount) < 0) {
					amount = amount.subtract(elusLogIn.getAmount());
					elusLogIn.setAmount(zero);
					elusLogIn.setOpDate(opDate);
					
					EntityUtil.saveOrUpdateEntity(elusLogIn);
					session.flush();
					
					newElusIsinBalanceEntry(elusLogIn.getAccountOid(), elusLogIn.getAddDefCodeOid(), elusLogIn.getIsinMicOid(), oldAmount, instructionAmount, elusLogIn.getSubAccOid(),
							sysDate, elusLogIn.getDepoDate(), instCodeInstOid, elusLogIn.getObjid(), KSPConstants.DECREASE);
				}
				else {
					elusLogIn.setAmount(oldAmount.subtract(amount));
					elusLogIn.setOpDate(opDate);
					
					EntityUtil.saveOrUpdateEntity(elusLogIn);
					session.flush();
					
					newElusIsinBalanceEntry(elusLogIn.getAccountOid(), elusLogIn.getAddDefCodeOid(), elusLogIn.getIsinMicOid(), amount, instructionAmount, elusLogIn.getSubAccOid(),
							sysDate, elusLogIn.getDepoDate(), instCodeInstOid, elusLogIn.getObjid(), KSPConstants.DECREASE);
					amount = zero;
					break;
				}
			}

			if (amount.compareTo(zero) > 0) {
				logBuilder.append("Decrease edilemeyen miktar: " + amount.toString() + "\n");
				MkkLogger.log(MkkLevel.FATAL, "DGS decreaseAmount failed !! \n\n" + logBuilder.toString());
				if (StringUtils.equals(CacheUtil.getGeneralParamByKeyCode("ELUS_LOG_DECREASE_THROW_EXCEPTION", "0").getKeyValue(), KSPConstants.LOG))
					throw new KSPException(ErrorConstants.US100_errorCode);
			}
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	private static void decreaseAmountWithEntryList(List<ElusIsinBalanceEntry> list, BigDecimal amount, String instOid, Date opDate, StringBuilder logBuilder, String instCodeInstOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String entryOid;
			String balanceOid;
			BigDecimal oldAmount;
			BigDecimal totalPreviousEntryAmount;
			BigDecimal entryAmount;
			BigDecimal newEntryAmount;
			BigDecimal zero = BigDecimal.ZERO;
			BigDecimal instructionAmount = amount;
			ElusIsinBalance elusIsinBalance;
			Date sysDate = new MKKDateTime(true).getTime();
			
			for (ElusIsinBalanceEntry elusIsinBalanceEntry : list) {

				balanceOid = elusIsinBalanceEntry.getElusLogOid();
				entryOid   = elusIsinBalanceEntry.getObjid();
				elusIsinBalance  = session.get(ElusIsinBalance.class, balanceOid);

				lockEntityWithRetry(elusIsinBalance, balanceOid, logBuilder);
				
				MkkLogger.log(MkkLevel.INFO, String.format("%s%n Kullanılan EntryOid : %s%n Decrease edilen ElusBalanceLogOid : %s", logBuilder.toString(), elusIsinBalanceEntry.getObjid(), balanceOid));

				if (elusIsinBalance.getAmount().compareTo(BigDecimal.ZERO) == 0) {
					logBuilder.append("Tutar bilgisi 0 olan log kaydı bulundu !! >> " + elusIsinBalance.getObjid() + "\n");
					continue;
				}

				// Previous total entry amount
				totalPreviousEntryAmount = getTotalEntryAmount(entryOid, KSPConstants.DECREASE, logBuilder);
				
				entryAmount = elusIsinBalanceEntry.getAmount();
				oldAmount   = elusIsinBalance.getAmount();
				elusIsinBalance.setPreviousAmount(oldAmount);
				elusIsinBalance.setInstOid(instOid);
				
				// Find net amount
				entryAmount = entryAmount.subtract(totalPreviousEntryAmount);
				
				if(entryAmount.compareTo(zero) > 0) {
					
					if (entryAmount.compareTo(oldAmount) > 0)
						entryAmount = oldAmount;
					
					if (entryAmount.compareTo(amount) < 0) {
						elusIsinBalance.setAmount(oldAmount.subtract(entryAmount));
						elusIsinBalance.setOpDate(opDate);
						
						newEntryAmount = entryAmount;
						amount = amount.subtract(entryAmount);
					}
					else {
						elusIsinBalance.setAmount(oldAmount.subtract(amount));
						elusIsinBalance.setOpDate(opDate);
						
						newEntryAmount = amount;
						amount = zero;
					}
					
					EntityUtil.saveOrUpdateEntity(elusIsinBalance);
					

					newElusIsinBalanceEntry(elusIsinBalance.getAccountOid(), elusIsinBalance.getAddDefCodeOid(), elusIsinBalance.getIsinMicOid(), newEntryAmount, instructionAmount, elusIsinBalance.getSubAccOid(),
							sysDate, elusIsinBalance.getDepoDate(), instCodeInstOid, elusIsinBalance.getObjid(), KSPConstants.DECREASE, entryOid);
					
					if(amount.compareTo(zero) == 0)
						break;
				}
			}
			
			session.flush();

			if (amount.compareTo(zero) > 0) {
				logBuilder.append("Decrease edilebilen miktar: " + instructionAmount.toString() + "\n");
				logBuilder.append("Decrease edilemeyen miktar: " + amount.toString() + "\n");
				MkkLogger.log(MkkLevel.WARN, "METHOD : decreaseAmount " + logBuilder.toString());
				
				if (StringUtils.equals(CacheUtil.getGeneralParamByKeyCode("ELUS_LOG_DECREASE_THROW_EXCEPTION", "0").getKeyValue(), KSPConstants.LOG))
					throw new KSPException(ErrorConstants.US100_errorCode);
			}
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static ElusInstCodeRelation getInstCodeRelation(InstructionCode instCode) throws KSPException {
		ElusInstCodeRelation instCodeRelation = new ElusInstCodeRelationModel().findByInstCodeOid(instCode.getObjid());
		if (instCodeRelation != null)
			return instCodeRelation;
		else {
			MkkLogger.log(MkkLevel.FATAL, "InstCodeRelation cachede [ " + instCode.getInstCode() + " ] icin kayit bulunamamistir !!");
			throw new KSPException(ErrorConstants.US99_errorCode, "InstCodeRelation tanımı bulunamamıştır!");
		}
	}

	private static ElusIsinBalance newElusIsinBalance(String accountOid, String addDefCodeOid, String isinsMicOid, BigDecimal amount, BigDecimal updateAmount, String subAccOid, Date opDate,
			Date balDate, String instOid) throws KSPException {
		Session session = null;
		ElusIsinBalance elusLog = new ElusIsinBalance();
		try {
			session = HibernateUtil.getSession();
			elusLog.setAccountOid(accountOid);
			elusLog.setAddDefCodeOid(addDefCodeOid);
			elusLog.setIsinMicOid(isinsMicOid);
			elusLog.setAmount(amount);
			elusLog.setPreviousAmount(updateAmount);
			elusLog.setSubAccOid(subAccOid);
			elusLog.setOpDate(opDate);
			if (balDate != null)
				elusLog.setDepoDate(balDate);
			elusLog.setInstOid(instOid);
			
			EntityUtil.saveOrUpdateEntity(elusLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return elusLog;
	}

	private static boolean instCodeInParams(String generalParamName, String defaultValue, String instCode)
			throws KSPException {

		String[] instCodes = null;
		boolean instCodeInParams = false;
		try {
			instCodes = CacheUtil.getGeneralParamByKeyCode(generalParamName, defaultValue).getKeyValue().split(",");
			for (int i = 0; i < instCodes.length; i++) {
				if (StringUtils.equals(instCode, instCodes[i])) {
					instCodeInParams = true;
					break;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return instCodeInParams;
	}

	private static boolean isElusSubAccountBlockage(InstructionCode instCode, String instructionOid) throws KSPException, DaoException {

		if (instCode.getInstCode().equals(KSPConstants.HACIZ_AKTARIM_TALIMATI)) {
			Instruction instruction = getInstructionWithRetry(instructionOid);

			if (instruction != null) {

				String instructionFromSubAccNoOid = instruction.getSubAccountByFromSubAccCodeOid();
				String instructionToSubAccNoOid = instruction.getSubAccountByToSubAccCodeOid();

				String fromSubAccNo = getSubAccCodeFromSubAccNoOid(instructionFromSubAccNoOid);
				String toSubAccNo = getSubAccCodeFromSubAccNoOid(instructionToSubAccNoOid);

				if ((KSPConstants.UPAK_BLOKAJ.equals(fromSubAccNo) || KSPConstants.SARTLI_PIYASA_BLOKAJ.equals(fromSubAccNo)) && KSPConstants.HACZ.equals(toSubAccNo))
					return true;
			}
		}

		return false;

	}

	private static String getSubAccCodeFromSubAccNoOid(String subAccountOid) throws KSPException {
		
		SP subAccNo = new SP();
		subAccNo.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
		subAccNo.put("subAccOid", subAccountOid);
		subAccNo = ServiceExecuter.execute(subAccNo);
		return subAccNo.getAsString("subAccCode");
	}
	
	private static String newElusIsinBalanceEntry(String accountOid, String addDefCodeOid, String isinsMicOid, BigDecimal amount, BigDecimal logAmount, String subAccOid, Date opDate, Date balDate,
			String instOid, String newElusLogOid, String opType) throws KSPException {
		return newElusIsinBalanceEntry(accountOid, addDefCodeOid, isinsMicOid, amount, logAmount, subAccOid, opDate, balDate, instOid, newElusLogOid, opType, null);
	}
	
	private static String newElusIsinBalanceEntry(String accountOid, String addDefCodeOid, String isinsMicOid, BigDecimal amount, BigDecimal logAmount, String subAccOid, Date opDate, Date balDate,
			String instOid, String newElusLogOid, String opType, String relatedEntryOid) throws KSPException {
		
		ElusIsinBalanceEntry entry = new ElusIsinBalanceEntry();
		try {
			entry.setAccountOid(accountOid);
			entry.setAddDefCodeOid(addDefCodeOid);
			entry.setIsinMicOid(isinsMicOid);
			entry.setAmount(amount);
			entry.setSubAccOid(subAccOid);
			entry.setOpDate(opDate);
			entry.setBalDate(balDate);
			entry.setInstAmount(logAmount);
			entry.setInstOid(instOid);
			entry.setElusLogOid(newElusLogOid);
			entry.setOpType(opType);
			if(relatedEntryOid != null)
				entry.setRelatedEntryOid(relatedEntryOid);
			
			EntityUtil.saveOrUpdateEntity(entry);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return entry.getObjid();
	}

	@MksService(serviceName = MksServiceEnum.GET_ELUS_LOG_DEPOSIT_DAY_COUNT)
	public SP getDepositDayCount(SP spin) throws KSPException {
		SP spOut = new SP();
		String isinsMicOid = spin.getAsString("ISIN_MIC_OID");
		String accountOid = spin.getAsString("ACC_ID_OID");
		String addDefCodeOid = spin.getAsString("ADD_DEF_CODE_OID");
		String subAccOid = spin.getAsString("SUB_ACCOUNT_OID");
		BigDecimal amount = new BigDecimal(spin.getAsString("AMOUNT"));
		StringBuilder logBuff = new StringBuilder();
		ElusIsinBalance elusLog = null;
		Date sysDate = new MKKDateTime(true).getTime();
		Date balDate = null;
		try {
			logBuff.append("getElusBalanceLogDepositDayCount >> amount : " + amount + ", accOid : " + accountOid + ", isinMicOid : " + isinsMicOid + ", addDefCodeOid : " + addDefCodeOid
					+ ", subAccount : " + subAccOid);
			List<?> list = getElusIsinBalance(isinsMicOid, accountOid, addDefCodeOid, subAccOid, "", "", true, false, false, null, logBuff);
			if (list.size() > 0) {
				for (int i = 0; i < list.size(); i++) {
					elusLog = (ElusIsinBalance) list.get(i);
					balDate = new MKKDateTime(elusLog.getDepoDate()).getTime();
					long fark = (sysDate.getTime() - balDate.getTime()) / (1000 * 60 * 60 * 24);
					if (elusLog.getAmount().compareTo(amount) < 0) {
						amount = amount.subtract(elusLog.getAmount());
						spOut.put("TABLE", i, "GUN", fark);
						spOut.put("TABLE", i, "AMOUNT", elusLog.getAmount());
					}
					else {
						spOut.put("TABLE", i, "GUN", fark);
						spOut.put("TABLE", i, "AMOUNT", amount);
						break;
					}
				}
			}
			else {
				spOut.put("TABLE", 0, "GUN", 0);
				spOut.put("TABLE", 0, "AMOUNT", 0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.GET_ELUS_LOG_BY_ENTRY_DEPOSIT_DAY_COUNT)
	public SP getDepositDayCountByTransactions(SP spin) throws KSPException {
		SP spOut = new SP();
		ElusIsinBalanceEntry entry = null;
		MKKDateTime sysDate = new MKKDateTime(true);
		try {
			StringBuilder logBuffer = new StringBuilder("getDepositDayCountByTransactions >> ");

			List<String> instOidList = new ArrayList<>();
			for (int i = 0; i < spin.getSize("INST_OID_LIST"); i++)
				instOidList.add(spin.getAsString("INST_OID_LIST", i, "INST_OID"));

			List<ElusIsinBalanceEntry> elusEntryList = getElusDepoDateForCancelForm(instOidList, logBuffer);
			long fark;
			for (int i = 0; i < elusEntryList.size(); i++) {
				entry = elusEntryList.get(i);
				fark = MKKDateTimeUtil.getTotalDaysBetweenTwoDate(new MKKDateTime(entry.getBalDate()), sysDate);
				spOut.put("TABLE", i, "GUN", fark);
				spOut.put("TABLE", i, "AMOUNT", entry.getAmount());
			}

			if (spOut.getSize("TABLE") == 0) {
				spOut.put("TABLE", 0, "GUN", 0);
				spOut.put("TABLE", 0, "AMOUNT", 0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@SuppressWarnings("unchecked")
	private static List<ElusIsinBalance> getElusIsinBalance(String isinMicOid, String accountOid, String addDefCodeOid, String subAccOid, String opDate, String depoDate,
			boolean notzeroAmount, boolean orderAmount, boolean lifo, BigDecimal amount, StringBuilder logBuffer)
			throws KSPException {

		List<ElusIsinBalance> list = null;
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder builder = new StringBuilder();
			builder.append("select elusLog from ElusIsinBalance elusLog ");
			builder.append(" where elusLog.accountOid = :accountOid ");
			builder.append("   and elusLog.isinMicOid = :isinMicOid ");
			builder.append("   and elusLog.subAccOid = :subAccOid ");
			builder.append("   and elusLog.addDefCodeOid = :addDefCodeOid ");

			if (StringUtils.isNotBlank(opDate))
				builder.append("and elusLog.opDate = to_date(:opDate,'yyyyMMdd')");

			if (StringUtils.isNotBlank(depoDate))
				builder.append("and elusLog.depoDate = to_date(:depoDate,'yyyyMMdd')");

			if (notzeroAmount)
				builder.append("and elusLog.amount > '0'  ");

			String orderDirection = lifo ? " desc " : " asc ";
			if (orderAmount) {
				builder.append(" order by elusLog.depoDate ").append(orderDirection);
				builder.append(" , elusLog.amount ").append(orderDirection);
			}
			else {
				builder.append(" order by elusLog.depoDate ").append(orderDirection);
			}

			Query<ElusIsinBalance> query = session.createQuery(builder.toString());
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("accountOid", accountOid);
			query.setParameter("addDefCodeOid", addDefCodeOid);
			query.setParameter("subAccOid", subAccOid);

			if (StringUtils.isNotBlank(opDate))
				query.setParameter("opDate", opDate);

			if (StringUtils.isNotBlank(depoDate))
				query.setParameter("depoDate", depoDate);

			list = query.list();

			logBuffer.append("getElusIsinBalance --> Opdate : " + opDate + "\n");
			logBuffer.append("getElusIsinBalance --> DepoDate : " + depoDate + "\n");
			logBuffer.append("getElusIsinBalance --> Amount > 0 : " + notzeroAmount + "\n");
			logBuffer.append("getElusIsinBalance --> lifo : " + lifo + "\n");
			logBuffer.append("getElusIsinBalance --> OrderAmount : " + orderAmount + "\n");
			logBuffer.append("getElusIsinBalance --> SorguSonucu : " + list.size() + "\n");

			if (null != amount) {
				BigDecimal totalAmount = BigDecimal.ZERO;
				for (ElusIsinBalance elusIsinBalance : list)
					totalAmount = totalAmount.add(elusIsinBalance.getAmount());

				logBuffer.append("getElusIsinBalance --> Amount : " + amount + "\n");
				logBuffer.append("getElusIsinBalance --> TotalAmount : " + totalAmount + "\n");

				if (totalAmount.compareTo(amount) < 0) {
					logBuffer.append("getElusIsinBalance --> Toplam tutar kucuk oldugundan donus yapilmiyor\n");
					list = new ArrayList<>();
				}
			}
			else
				logBuffer.append("getElusIsinBalance --> Amount is null \n");

			MkkLogger.log(MkkLevel.INFO, logBuffer.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return list;
	}
	
	private static List<ElusIsinBalanceEntry> getElusIsinBalanceEntry(String instOid, String cancelInstOid, String realizeInstOid, String opDate, boolean lifo, boolean orderAmount, String opType, StringBuilder logBuffer)
	        throws KSPException {
		return getElusIsinBalanceEntry(instOid, cancelInstOid, realizeInstOid, opDate, lifo, orderAmount, opType, null, false, logBuffer);
	}

	@SuppressWarnings("unchecked")
	private static List<ElusIsinBalanceEntry> getElusIsinBalanceEntry(String instOid, String cancelInstOid, String realizeInstOid, String opDate, boolean lifo, boolean orderAmount, String opType, 
			BigDecimal instAmount, boolean checkIncrease, StringBuilder logBuffer) throws KSPException {
		StringBuilder queryBuilder = new StringBuilder();
		List<ElusIsinBalanceEntry> list = null;
		String order = CacheUtil.getGeneralParamByKeyCode("ELUS_ISIN_BALANCE_LOG_ENTRY_ORDER_PARAM", "A").getKeyValue();
		try {
			Session session = HibernateUtil.getSession();
			queryBuilder.append("select entry from ElusIsinBalanceEntry entry ");
			queryBuilder.append(" where 1=1 ");

			if (StringUtils.isNotBlank(instOid))
				queryBuilder.append(" and entry.instOid = :instOid ");

			if (StringUtils.isNotBlank(cancelInstOid))
				queryBuilder.append(" and entry.cancelInstOid = :cancelInstOid ");

			if (StringUtils.isNotBlank(realizeInstOid))
				queryBuilder.append(" and entry.realizeInstOid = :realizeInstOid ");

			if (StringUtils.isNotBlank(opType))
				queryBuilder.append(" and entry.opType = :opType ");

			if (StringUtils.isNotBlank(opDate))
				queryBuilder.append(" and entry.opDate = to_date(:opDate,'yyyyMMdd') ");
			
			if (instAmount != null)
				queryBuilder.append(" and entry.instAmount = :instAmount ");
			
			if (StringUtils.equals(InstructionConstants.ORDER_BY_DESC, order) || lifo) {
				if (orderAmount)
					queryBuilder.append(" order by entry.balDate , entry.amount desc ");
				else
					queryBuilder.append(" order by entry.balDate desc ");
			}
			else {
				if (orderAmount)
					queryBuilder.append(" order by entry.balDate , entry.amount asc ");
				else
					queryBuilder.append(" order by entry.balDate asc ");
			}

			Query<ElusIsinBalanceEntry> query = session.createQuery(queryBuilder.toString());
			if (StringUtils.isNotBlank(instOid))
				query.setParameter("instOid", instOid);

			if (StringUtils.isNotBlank(cancelInstOid))
				query.setParameter("cancelInstOid", cancelInstOid);

			if (StringUtils.isNotBlank(realizeInstOid))
				query.setParameter("realizeInstOid", realizeInstOid);

			if (StringUtils.isNotBlank(opType))
				query.setParameter("opType", opType);

			if (StringUtils.isNotBlank(opDate))
				query.setParameter("opDate", opDate);
			
			if (instAmount != null)
				query.setParameter("instAmount", instAmount);

			list = query.list();
			
			if (checkIncrease && list.size() > 1 && isPartialInstruction(instOid)) {
				list = list.stream()
						.filter(e -> e.getCreationDate() == null)
						.collect(Collectors.toList());

				logBuffer.append("getElusIsinBalanceEntry --> Parçalı talimat, son oluşturulan seçildi \n");
			}

			logBuffer.append("getElusIsinBalanceEntry --> OpType : " + opType + "\n");
			logBuffer.append("getElusIsinBalanceEntry --> Opdate : " + opDate + "\n");
			logBuffer.append("getElusIsinBalanceEntry --> InstOid : " + instOid + "\n");
			logBuffer.append("getElusIsinBalanceEntry --> cancelInstOid : " + cancelInstOid + "\n");
			logBuffer.append("getElusIsinBalanceEntry --> realizeInstOid : " + realizeInstOid + "\n");
			logBuffer.append("getElusIsinBalanceEntry --> Order : " + order + "\n");
			logBuffer.append("getElusIsinBalanceEntry --> SorguSonucu : " + list.size() + "\n");

			MkkLogger.log(MkkLevel.INFO, logBuffer.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return list;
	}

	@SuppressWarnings("unchecked")
	private static BigDecimal getTotalEntryAmount(String relatedEntryOid, String opType, StringBuilder logBuilder) throws KSPException {
		
		BigDecimal totalAmount = BigDecimal.ZERO;
		
		try {
			if (StringUtils.isBlank(relatedEntryOid))
				return totalAmount;

			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select sum(entry.amount) from ElusIsinBalanceEntry entry");
			queryBuilder.append(" where entry.relatedEntryOid = :relatedEntryOid ");
			queryBuilder.append("   and entry.opType = :opType");
			
			Query<BigDecimal> query = session.createQuery(queryBuilder.toString());
			query.setParameter("relatedEntryOid", relatedEntryOid);
			query.setParameter("opType", opType);

			List<BigDecimal> list = query.list();
			
			if(!list.isEmpty() && list.get(0) != null)
				totalAmount = list.get(0);

			logBuilder.append("getTotalEntryAmount --> relatedEntryOid : " + relatedEntryOid + "\n");
			logBuilder.append("getTotalEntryAmount --> opType : " + opType + "\n");
			logBuilder.append("getTotalEntryAmount --> totalAmount : " + totalAmount + "\n");
			
			MkkLogger.log(MkkLevel.INFO, logBuilder.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return totalAmount;
	}
	
	@SuppressWarnings("unchecked")
	private static List<ElusIsinBalanceEntry> getElusIsinBalanceEntryList(String cancelInstOid, String realizeInstOid, String opType, boolean lifo, StringBuilder logBuffer, BigDecimal amount) throws KSPException {
       
        List<ElusIsinBalanceEntry> elusIsinBalanceEntryList = new ArrayList<>();
        
		try {
						
			if (amount == null || (StringUtils.isBlank(cancelInstOid) && StringUtils.isBlank(realizeInstOid)))
				return new ArrayList<>();

			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select elusLog, entry from ElusIsinBalanceEntry entry, ElusIsinBalance elusLog ");
			queryBuilder.append(" where elusLog.objid = entry.elusLogOid                                        ");
			queryBuilder.append("   and elusLog.amount > 0                                                      ");

			if (StringUtils.isNotBlank(cancelInstOid))
				queryBuilder.append(" and entry.cancelInstOid = :cancelInstOid ");

			if (StringUtils.isNotBlank(realizeInstOid))
				queryBuilder.append(" and entry.realizeInstOid = :realizeInstOid ");

			if (StringUtils.isNotBlank(opType))
				queryBuilder.append(" and entry.opType = :opType ");

			if (lifo)
				queryBuilder.append(" order by elusLog.depoDate desc ");
			else
				queryBuilder.append(" order by elusLog.depoDate asc ");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			
			if (StringUtils.isNotBlank(cancelInstOid))
				query.setParameter("cancelInstOid", cancelInstOid);

			if (StringUtils.isNotBlank(realizeInstOid))
				query.setParameter("realizeInstOid", realizeInstOid);

			if (StringUtils.isNotBlank(opType))
				query.setParameter("opType", opType);
			
			List<Object[]> list = query.list();

			logBuffer.append("getElusIsinBalanceEntryList --> lifo : " + lifo + "\n");
			logBuffer.append("getElusIsinBalanceEntryList --> OpType : " + opType + "\n");
			logBuffer.append("getElusIsinBalanceEntryList --> cancelInstOid : " + cancelInstOid + "\n");
			logBuffer.append("getElusIsinBalanceEntryList --> realizeInstOid : " + realizeInstOid + "\n");
			logBuffer.append("getElusIsinBalanceEntryList --> SorguSonucu : " + list.size() + "\n");							

			BigDecimal totalAmount = BigDecimal.ZERO;
			
			for (Object[] objectItem : list) {
				ElusIsinBalance elusIsinBalance = (ElusIsinBalance) objectItem[0];
				totalAmount = totalAmount.add(elusIsinBalance.getAmount());
				elusIsinBalanceEntryList.add((ElusIsinBalanceEntry) objectItem[1]);
			}
			logBuffer.append("getElusIsinBalanceEntryList --> Amount : " + amount + "\n");
			logBuffer.append("getElusIsinBalanceEntryList --> TotalAmount : " + totalAmount + "\n");

			if (totalAmount.compareTo(amount) < 0) {
				logBuffer.append("getElusIsinBalanceEntryList --> Toplam tutar kucuk oldugundan donus yapilmiyor\n");
				elusIsinBalanceEntryList.clear();
			}
			
			MkkLogger.log(MkkLevel.INFO, logBuffer.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return elusIsinBalanceEntryList;
	}

	@SuppressWarnings("unchecked")
	private static List<ElusIsinBalanceEntry> getElusDepoDateForCancelForm(List<String> instOidList, StringBuilder logBuffer) throws KSPException {
		StringBuilder queryBuilder = new StringBuilder();
		List<ElusIsinBalanceEntry> list = null;
		try {
			Session session = HibernateUtil.getSession();
			queryBuilder.append("select distinct entry from ElusIsinBalanceEntry entry");
			queryBuilder.append(" where entry.amount > 0 ");
			queryBuilder.append("   and entry.opType = :opType ");
			queryBuilder.append("   and entry.instOid in (:instOidList) ");
			queryBuilder.append(" order by entry.balDate asc ");

			Query<ElusIsinBalanceEntry> query = session.createQuery(queryBuilder.toString());
			query.setParameterList("instOidList", instOidList);
			query.setParameter("opType", KSPConstants.DECREASE);

			list = query.list();

			logBuffer.append("getElusDepoDateForCancelForm --> instOidList : " + StringUtils.join(instOidList, ",") + "\n");
			logBuffer.append("getElusDepoDateForCancelForm --> SorguSonucu : " + list.size() + "\n");

			MkkLogger.log(MkkLevel.INFO, logBuffer.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return list;
	}

	@SuppressWarnings("unchecked")
	private static List<ElusIsinBalance> getElusIsinBalanceByEntry(String isinMicOid, String accountOid, String addDefCodeOid, String subAccOid, String opType, BigDecimal amount, boolean lifo,
	        StringBuilder logBuffer) throws KSPException {
		List<ElusIsinBalance> list = new ArrayList<>();
		
		// FIFO olarak çalışan talimat kodları için son 1 haftalık kayıtlara bakma (MKS3-868)
		if(!lifo)
			return list;
		
		try {
			Session session = HibernateUtil.getSession();

			int beforeDayCount = Integer.parseInt(CacheUtil.getGeneralParamValue("ELUS_ENTRY_OPDATE_BEFORE_DAY_COUNT", "7"));
			Date firstOpDate = MKKDateTimeUtil.addDays(beforeDayCount * -1).getTime();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct elusLog from ElusIsinBalanceEntry entry, ElusIsinBalance elusLog ");
			queryBuilder.append(" where elusLog.objid = entry.elusLogOid ");
			queryBuilder.append("   and elusLog.amount > 0 ");
			queryBuilder.append("   and entry.accountOid = :accountOid ");
			queryBuilder.append("   and entry.isinMicOid = :isinMicOid ");
			queryBuilder.append("   and entry.subAccOid = :subAccOid ");
			queryBuilder.append("   and entry.addDefCodeOid = :addDefCodeOid ");
			queryBuilder.append("   and entry.opDate >= :firstOpDate ");

			if (StringUtils.isNotBlank(opType))
				queryBuilder.append(" and entry.opType = :opType ");

			queryBuilder.append(" order by elusLog.depoDate desc ");

			Query<ElusIsinBalance> query = session.createQuery(queryBuilder.toString());
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("accountOid", accountOid);
			query.setParameter("addDefCodeOid", addDefCodeOid);
			query.setParameter("subAccOid", subAccOid);
			query.setParameter("firstOpDate", firstOpDate);

			if (StringUtils.isNotBlank(opType))
				query.setParameter("opType", opType);

			list = query.list();

			logBuffer.append("getElusIsinBalanceByEntry --> lifo : " + lifo + "\n");
			logBuffer.append("getElusIsinBalanceByEntry --> opType : " + opType + "\n");
			logBuffer.append("getElusIsinBalanceByEntry --> firstOpDate : " + firstOpDate + "\n");
			logBuffer.append("getElusIsinBalanceByEntry --> SorguSonucu : " + list.size() + "\n");
			
			if (null != amount) {
				BigDecimal totalAmount = BigDecimal.ZERO;
				for (ElusIsinBalance elusIsinBalance : list)
					totalAmount = totalAmount.add(elusIsinBalance.getAmount());

				logBuffer.append("getElusIsinBalanceByEntry --> Amount : " + amount + "\n");
				logBuffer.append("getElusIsinBalanceByEntry --> TotalAmount : " + totalAmount + "\n");

				if (totalAmount.compareTo(amount) < 0) {
					logBuffer.append("getElusIsinBalanceByEntry --> Toplam tutar kucuk oldugundan donus yapilmiyor\n");
					list = new ArrayList<>();
				}
			}
			else
				logBuffer.append("getElusIsinBalanceByEntry --> Amount is null \n");

			MkkLogger.log(MkkLevel.INFO, logBuffer.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return list;
	}
	// ************************************** WEB Services **********************************************//


	/**
	 * SERVICE_NAME = INSTRUCTION_WEB_GET_ACC_BALANCE_PARAMS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_WEB_GET_ACC_BALANCE_PARAMS)
	public SP getAccountBalanceParamsWEB(SP spIn) throws KSPException {
		SP spout = new SP();
		SP spSql = new SP();
		String sqlStr = "";
		String sqlParameters[] = new String[] {
				"MEMBER_CODE",
				"ACCOUNT_ID",
				"ISIN",
				"ISIN_TYPE",
				"REGISTRY_NO" };

		String sqlCriteria[] = new String[] {
				"AND MEMBER.MBR_ID = ? ",
				"AND AIM.MBR_ACC_NO = ? ",
				"AND ISIN.ISIN = ? ",
				"AND SC.SEC_CLASS_CODE LIKE ? ",
				"AND INVESTOR.REGISTRY_NO = ? " };

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		Date yesterday = MKKDateTimeUtil.addDays(-1).getTime();

		// FON ise F% yapilir
		if (spIn.existsKey("ISIN_TYPE") && spIn.getAsString("ISIN_TYPE").equals("F")) {
			spIn.put("ISIN_TYPE", "F%");
		}

		boolean isInvestor = spIn.existsKey("REGISTRY_NO");

		sqlStr = "/* INSTRUCTION_WEB_GET_ACC_BALANCE_PARAMS */ " +
				"SELECT " +
				"MIC.MIC AS MIC,  " +
				"ISIN.ISIN AS ISIN, " +
				"SECADD.ADD_DEF_CODE AS ADD_DEF_CODE,  " +
				"BALANCE.BALANCE AS BALANCE, " +
				"MEMBER.MBR_ID AS MBR_ID,  " +
				"AIM.MBR_ACC_NO AS MBR_ACC_NO, " +
				"SUBACCOUNT.SUB_ACC_CODE AS SUB_ACC_CODE,  " +
				"BALANCE.BAL_TARIH AS BAL_TARIH, " +
				"SUBACCOUNT.SUB_ACC_DESC AS SUB_ACC_DESC, " +
				"SECADD.ADD_DEF_DESC AS ADD_DEF_DESC,  " +
				"ISIN.DET_CLASS_CODE AS DET_CLASS_CODE, " +
				"ST.SEC_TYPE_DESC AS SEC_TYPE_DESC, " +
				"NVL(SECPRICE.CLOSING_PRICE_S2, 0) AS CLOSING_PRICE_S2, " +
				"SC.SEC_CLASS_DESC AS SEC_CLASS_DESC ," +
				"SC.SEC_CLASS_CODE AS SEC_CLASS_CODE," +
				"ST.SEC_TYPE_CODE AS SEC_TYPE_CODE ";

		sqlStr += "FROM ACCS_IN_MBRS AIM, " +
				"BALANCES BALANCE, " +
				"SUB_ACCOUNTS SUBACCOUNT, " +
				"SEC_ADDITIONAL_DEFS SECADD, " +
				"ISINS_MICS ISINMIC, " +
				"SECURITY_PRICES SECPRICE, " +
				"ISINS ISIN, " +
				"MEMBERS MEMBER, " +
				"MICS MIC, " +
				"SEC_TYPES ST, " +
				"SEC_CLASSES SC ";
		if (isInvestor)
			sqlStr += ",ACCOUNT_IDENTITIES AI, " +
					"INVESTORS INVESTOR ";

		sqlStr += "WHERE AIM.RECORD_STATUS = 'A' " +
				"AND SUBACCOUNT.RECORD_STATUS = 'A' " +
				"AND SECADD.RECORD_STATUS = 'A' " +
				"AND ISINMIC.RECORD_STATUS = 'A' " +
				"AND SECPRICE.RECORD_STATUS(+) = 'A' " +
				"AND ISINMIC.ISIN_OID = ISIN.OBJID " +
				"AND ISIN.RECORD_STATUS = 'A' " +
				"AND AIM.MBR_ID_OID = MEMBER.OBJID " +
				"AND MEMBER.RECORD_STATUS = 'A' " +
				"AND ISINMIC.MIC_OID = MIC.OBJID " +
				"AND MIC.RECORD_STATUS = 'A' " +
				"AND BALANCE.SUB_ACC_CODE_OID = SUBACCOUNT.OBJID " +
				"AND BALANCE.ADD_DEF_CODE_OID = SECADD.OBJID " +
				"AND BALANCE.ISIN_MIC_OID = ISINMIC.OBJID " +
				"AND ISINMIC.ISIN_OID = ISIN.OBJID " +
				"AND ISINMIC.ISIN_OID = ISIN.OBJID " +
				"AND BALANCE.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID " +
				"AND BALANCE.IS_LAST = 'E' " +
				"AND ISINMIC.ISIN_OID = ISIN.OBJID " +
				"AND ST.SEC_TYPE_CODE = ISIN.DET_CLASS_CODE " +
				"AND ST.SEC_CLASS_CODE_OID = SC.OBJID " +
				"AND SC.RECORD_STATUS = 'A' " +
				"AND SECPRICE.EXCH_PRICE_DATE(+) = to_date(?,'YYYYMMDD') " +
				"AND SECPRICE.ISIN_MIC_OID(+) = ISINMIC.OBJID " +
				"AND AIM.MBR_ID_OID = MEMBER.OBJID ";
		if (isInvestor)
			sqlStr += "AND AI.RECORD_STATUS = 'A' " +
					"AND INVESTOR.RECORD_STATUS = 'A' " +
					"AND AIM.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID " +
					"AND AI.REGISTRY_NO_OID = INVESTOR.OBJID ";

		try {
			int paramIndex = 0;

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			spSql.put("PARAMS", paramIndex++, "-1", yesterday.toString());

			if (spIn.existsKey("SUB_ACC_CODE")) {
				pstmt = conn.prepareStatement(
						"SELECT SUB.OBJID " +
								"FROM SUB_ACCOUNTS SUB " +
								"WHERE SUB.SUB_ACC_CODE = ? " +
								"AND SUB.RECORD_STATUS = 'A'");
				pstmt.setString(1, spIn.getAsString("SUB_ACC_CODE"));
				result = pstmt.executeQuery();
				if (result.next()) {
					sqlStr += "AND SUBACCOUNT.OBJID = ? ";
					spSql.put("PARAMS", paramIndex++, "-1", result.getString(1));
				}

				JdbcUtil.close(result);
				JdbcUtil.close(pstmt);
			}

			StringBuilder sb = new StringBuilder("");
			for (int i = 0; i < sqlParameters.length; i++) {
				if (spIn.existsKey(sqlParameters[i])) {
					sb.append(sqlCriteria[i]);
					spSql.put("PARAMS", paramIndex++, "-1", spIn.getAsString(sqlParameters[i]));
				}
			}

			sqlStr += sb.toString();
			sqlStr += "ORDER BY MIC.MIC, ISIN.ISIN ";
			spSql.put("SQL_STR", sqlStr);
			MkkLogger.log(MkkLevel.WARN, "INSTRUCTION_WEB_GET_ACC_BALANCE_PARAMS SQL :" + sqlStr);
			pstmt = JdbcUtil.prepareStatement(conn, spSql);

			result = pstmt.executeQuery();

			int j = 0;
			int k = 0;

			while (result.next()) {
				if (spIn.existsKey("BIR_ADET")) {
					BigDecimal value = new BigDecimal(result.getString(4));
					BigDecimal v = value.setScale(0, BigDecimal.ROUND_FLOOR);
					if (v.longValue() > 0) {
						spout.put("BALANCE", j, "MIC", result.getString(1));
						spout.put("BALANCE", j, "ISIN", result.getString(2));
						spout.put("BALANCE", j, "ADD_DEF_CODE", result.getString(3));
						spout.put("BALANCE", j, "BALANCE", v.toString());
						spout.put("BALANCE", j, "MBR_ID", result.getString(5));
						spout.put("BALANCE", j, "MBR_ACC_NO", result.getString(6));
						spout.put("BALANCE", j, "SUB_ACC_CODE", result.getString(7));
						spout.put("BALANCE", j, "LAST_TRANS_DATE", result.getString(8));
						try {
							BigDecimal portVal = new BigDecimal(result.getString(4)).multiply(new BigDecimal(result.getString(13)));
							portVal = portVal.setScale(0, BigDecimal.ROUND_FLOOR);
							spout.put("BALANCE", j, "LAST_PRICE", result.getString(13));
							spout.put("BALANCE", j, "PORT_VALUE", portVal.toString());
						}
						catch (Exception ex) {
							MkkLogger.log(MkkLevel.WARN, null, ex);
						}
						spout.put("BALANCE", j, "ENDEKS", "");
						spout.put("BALANCE", j, "SUB_ACC_DESC", result.getString(9));
						spout.put("BALANCE", j, "ADD_DEF_DESC", result.getString(10));
						spout.put("BALANCE", j, "DET_CLASS_CODE", result.getString(11));
						spout.put("BALANCE", j, "SEC_TYPE_DESC", result.getString(12));
						spout.put("BALANCE", j, "SEC_CLASS_DESC", result.getString(14));
						spout.put("BALANCE", j, "SEC_CLASS_CODE", result.getString(15));
						spout.put("BALANCE", j, "SEC_TYPE_CODE", result.getString(16));
						j = j + 1;
					}
				}
				else if (!spIn.existsKey("BIR_ADET")) {
					spout.put("BALANCE", k, "MIC", result.getString(1));
					spout.put("BALANCE", k, "ISIN", result.getString(2));
					spout.put("BALANCE", k, "ADD_DEF_CODE", result.getString(3));
					spout.put("BALANCE", k, "BALANCE", result.getString(4));
					spout.put("BALANCE", k, "MBR_ID", result.getString(5));
					spout.put("BALANCE", k, "MBR_ACC_NO", result.getString(6));
					spout.put("BALANCE", k, "SUB_ACC_CODE", result.getString(7));
					spout.put("BALANCE", k, "LAST_TRANS_DATE", result.getString(8));

					try {
						spout.put("BALANCE", k, "LAST_PRICE", result.getString(13));
						spout.put("BALANCE", k, "PORT_VALUE",
								new BigDecimal(result.getString(4)).multiply(new BigDecimal(result.getString(13))).toString());
					}
					catch (Exception ex) {
						MkkLogger.log(MkkLevel.WARN, null, ex);
					}

					spout.put("BALANCE", k, "ENDEKS", "");
					spout.put("BALANCE", k, "SUB_ACC_DESC", result.getString(9));
					spout.put("BALANCE", k, "ADD_DEF_DESC", result.getString(10));
					spout.put("BALANCE", k, "DET_CLASS_CODE", result.getString(11));
					spout.put("BALANCE", k, "SEC_TYPE_DESC", result.getString(12));
					spout.put("BALANCE", k, "SEC_CLASS_DESC", result.getString(14));
					spout.put("BALANCE", k, "SEC_CLASS_CODE", result.getString(15));
					spout.put("BALANCE", k, "SEC_TYPE_CODE", result.getString(16));

				}
				k++;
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

	/**
	 * @throws KSPException
	 * 
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_WEB_GET_ACC_BALANCE)
	public SP getAccountBalanceWEB(SP spin) throws KSPException {
		SP spout = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		String sqlStr = "", accNo = "", mbrId = "", regNo = "";
		boolean isInvestor = false;
		int i = 0;

		try {
			if (spin.existsKey("REGISTRY_NO")) {
				isInvestor = true;
				regNo = spin.getAsString("REGISTRY_NO");
				sqlStr = "SELECT    " +
						"MIC.MIC AS MIC,  " +
						"ISIN.ISIN AS ISIN, " +
						"SAD.ADD_DEF_CODE AS ADD_DEF_CODE,  " +
						"BALANCE.BALANCE AS BALANCE, " +
						"MEMBER.MBR_ID AS MEMBER,  " +
						"ACCSINMBR.MBR_ACC_NO AS MBR_ACC_NO, " +
						"SUBACCOUNT.SUB_ACC_CODE AS SUB_ACC_CODE,  " +
						"BALANCE.BAL_TARIH AS BAL_TARIH, " +
						"SUBACCOUNT.SUB_ACC_DESC AS SUB_ACC_DESC, " +
						"SAD.ADD_DEF_DESC AS ADD_DEF_DESC,  " +
						"SC.SEC_CLASS_CODE AS DET_CLASS_CODE, " +
						"SC.SEC_CLASS_DESC AS SEC_TYPE_DESC, " +
						"NVL(SECURITYPR.CLOSING_PRICE_S2, 0) AS SEC_PRICE " +
						"FROM  " +
						"ACCS_IN_MBRS ACCSINMBR, " +
						"BALANCES BALANCE, " +
						"SUB_ACCOUNTS SUBACCOUNT, " +
						"SEC_ADDITIONAL_DEFS SAD, " +
						"ISINS_MICS ISINSMIC, " +
						"SEC_TYPES SECTYPE, " +
						"SECURITY_PRICES SECURITYPR, " +
						"MEMBERS MEMBER, " +
						"ISINS ISIN, " +
						"MICS MIC, " +
						"ACCOUNT_IDENTITIES AI, " +
						"INVESTORS INV," +
						"SEC_CLASSES SC " +
						"WHERE  " +
						"ACCSINMBR.RECORD_STATUS = 'A' " +
						"AND SUBACCOUNT.RECORD_STATUS = 'A' " +
						"AND SAD.RECORD_STATUS = 'A' " +
						"AND ISINSMIC.RECORD_STATUS = 'A' " +
						"AND SECTYPE.RECORD_STATUS = 'A' " +
						"AND SECURITYPR.RECORD_STATUS(+) = 'A' " +
						"AND MEMBER.RECORD_STATUS = 'A' " +
						"AND ISINSMIC.ISIN_OID = ISIN.OBJID " +
						"AND ISIN.RECORD_STATUS = 'A' " +
						"AND ISINSMIC.MIC_OID = MIC.OBJID " +
						"AND MIC.RECORD_STATUS = 'A' " +
						"AND AI.RECORD_STATUS = 'A' " +
						"AND INV.RECORD_STATUS = 'A' " +
						"AND SC.RECORD_STATUS = 'A' " +
						"AND BALANCE.SUB_ACC_CODE_OID = SUBACCOUNT.OBJID " +
						"AND BALANCE.ADD_DEF_CODE_OID = SAD.OBJID " +
						"AND BALANCE.ISIN_MIC_OID = ISINSMIC.OBJID " +
						"AND ACCSINMBR.MBR_ID_OID = MEMBER.OBJID " +
						"AND BALANCE.CSD_ACC_ID_OID = ACCSINMBR.CSD_ACC_ID_OID " +
						"AND BALANCE.IS_LAST = 'E' " +
						"AND ISIN.DET_CLASS_CODE = SECTYPE.SEC_TYPE_CODE " +
						"AND SECTYPE.SEC_CLASS_CODE_OID = SC.OBJID " +
						"AND ISINSMIC.ISIN_OID = ISIN.OBJID " +
						"AND NVL(SECURITYPR.EXCH_PRICE_DATE, TO_DATE('29991231', 'YYYYMMDD')) =  " +
						"NVL((SELECT MAX (SECURITYPR.EXCH_PRICE_DATE) FROM SECURITY_PRICES SECURITYPR " +
						"WHERE SECURITYPR.RECORD_STATUS = 'A' " +
						"AND SECURITYPR.ISIN_MIC_OID = ISINSMIC.OBJID), TO_DATE('29991231', 'YYYYMMDD'))               " +
						"AND SECURITYPR.ISIN_MIC_OID(+) = ISINSMIC.OBJID " +
						"AND ACCSINMBR.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID " +
						"AND AI.REGISTRY_NO_OID = INV.OBJID " +
						"AND INV.REGISTRY_NO = ? " +
						"ORDER BY MIC.MIC, ISIN.ISIN ";
			}
			// Kurum ve hesap iletildiğinde.
			else {
				mbrId = spin.getAsString("MEMBER_CODE");
				accNo = spin.getAsString("ACCOUNT_ID");
				sqlStr = "SELECT    " +
						"MIC.MIC AS MIC,  " +
						"ISIN.ISIN AS ISIN, " +
						"SAD.ADD_DEF_CODE AS ADD_DEF_CODE,  " +
						"BALANCE.BALANCE AS BALANCE, " +
						"MEMBER.MBR_ID AS MEMBER,  " +
						"ACCSINMBR.MBR_ACC_NO AS MBR_ACC_NO, " +
						"SUBACCOUNT.SUB_ACC_CODE AS SUB_ACC_CODE,  " +
						"BALANCE.BAL_TARIH AS BAL_TARIH, " +
						"SUBACCOUNT.SUB_ACC_DESC AS SUB_ACC_DESC, " +
						"SAD.ADD_DEF_DESC AS ADD_DEF_DESC,  " +
						"SC.SEC_CLASS_CODE AS DET_CLASS_CODE, " +
						"SC.SEC_CLASS_DESC AS SEC_TYPE_DESC, " +
						"NVL(SECURITYPR.CLOSING_PRICE_S2, 0) AS SEC_PRICE " +
						"FROM  " +
						"ACCS_IN_MBRS ACCSINMBR, " +
						"BALANCES BALANCE, " +
						"SUB_ACCOUNTS SUBACCOUNT, " +
						"SEC_ADDITIONAL_DEFS SAD, " +
						"ISINS_MICS ISINSMIC, " +
						"SEC_TYPES SECTYPE, " +
						"SECURITY_PRICES SECURITYPR, " +
						"MEMBERS MEMBER, " +
						"ISINS ISIN, " +
						"MICS MIC ," +
						"SEC_CLASSES SC " +
						"WHERE  " +
						"ACCSINMBR.RECORD_STATUS = 'A' " +
						"AND SUBACCOUNT.RECORD_STATUS = 'A' " +
						"AND SAD.RECORD_STATUS = 'A' " +
						"AND ISINSMIC.RECORD_STATUS = 'A' " +
						"AND SECTYPE.RECORD_STATUS = 'A' " +
						"AND SECURITYPR.RECORD_STATUS(+) = 'A' " +
						"AND MEMBER.RECORD_STATUS = 'A' " +
						"AND ISINSMIC.ISIN_OID = ISIN.OBJID " +
						"AND ISIN.RECORD_STATUS = 'A' " +
						"AND ISINSMIC.MIC_OID = MIC.OBJID " +
						"AND MIC.RECORD_STATUS = 'A' " +
						"AND SC.RECORD_STATUS = 'A' " +
						"AND BALANCE.SUB_ACC_CODE_OID = SUBACCOUNT.OBJID " +
						"AND BALANCE.ADD_DEF_CODE_OID = SAD.OBJID " +
						"AND BALANCE.ISIN_MIC_OID = ISINSMIC.OBJID " +
						"AND MEMBER.MBR_ID = ?  " +
						"AND ACCSINMBR.MBR_ID_OID = MEMBER.OBJID " +
						"AND ACCSINMBR.MBR_ACC_NO = ? " +
						"AND BALANCE.CSD_ACC_ID_OID = ACCSINMBR.CSD_ACC_ID_OID " +
						"AND BALANCE.IS_LAST = 'E' " +
						"AND ISIN.DET_CLASS_CODE = SECTYPE.SEC_TYPE_CODE " +
						"AND SECTYPE.SEC_CLASS_CODE_OID = SC.OBJID " +
						"AND ISINSMIC.ISIN_OID = ISIN.OBJID " +
						"AND NVL(SECURITYPR.EXCH_PRICE_DATE, TO_DATE('29991231', 'YYYYMMDD')) =  " +
						"NVL((SELECT MAX (SECURITYPR.EXCH_PRICE_DATE) FROM SECURITY_PRICES SECURITYPR " +
						"WHERE SECURITYPR.RECORD_STATUS = 'A' " +
						"AND SECURITYPR.ISIN_MIC_OID = ISINSMIC.OBJID), TO_DATE('29991231', 'YYYYMMDD'))               " +
						"AND SECURITYPR.ISIN_MIC_OID(+) = ISINSMIC.OBJID " +
						"ORDER BY MIC.MIC, ISIN.ISIN ";
			}

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlStr);

			if (isInvestor)
				pstmt.setString(++i, regNo);

			else {
				pstmt.setString(++i, mbrId);
				pstmt.setString(++i, accNo);
			}

			result = pstmt.executeQuery();

			int j = 0;
			int k = 0;
			while (result.next()) {
				if (spin.existsKey("BIR_ADET")) {
					BigDecimal value = new BigDecimal(result.getString(4));
					BigDecimal v = value.setScale(0, BigDecimal.ROUND_FLOOR);
					if (v.longValue() > 0) {
						spout.put("BALANCE", j, "MIC", result.getString(1));
						spout.put("BALANCE", j, "ISIN", result.getString(2));

						spout.put("BALANCE", j, "ADD_DEF_CODE", result.getString(3));
						spout.put("BALANCE", j, "BALANCE", v.toString());
						spout.put("BALANCE", j, "MBR_ID", result.getString(5));
						spout.put("BALANCE", j, "MBR_ACC_NO", result.getString(6));
						spout.put("BALANCE", j, "SUB_ACC_CODE", result.getString(7));
						spout.put("BALANCE", j, "LAST_TRANS_DATE", result.getString(8));
						try {
							BigDecimal portVal = new BigDecimal(result.getString(4)).multiply(new BigDecimal(result.getString(13)));
							portVal = portVal.setScale(0, BigDecimal.ROUND_FLOOR);
							spout.put("BALANCE", j, "LAST_PRICE", result.getString(13));
							spout.put("BALANCE", j, "PORT_VALUE", portVal.toString());
						}
						catch (Exception ex) {
							MkkLogger.log(MkkLevel.WARN, ex);
						}
						spout.put("BALANCE", j, "ENDEKS", "");
						spout.put("BALANCE", j, "SUB_ACC_DESC", result.getString(9));
						spout.put("BALANCE", j, "ADD_DEF_DESC", result.getString(10));
						spout.put("BALANCE", j, "DET_CLASS_CODE", result.getString(11));
						spout.put("BALANCE", j, "SEC_TYPE_DESC", result.getString(12));
						j = j + 1;
					}
				}
				else if (!spin.existsKey("BIR_ADET")) {
					spout.put("BALANCE", k, "MIC", result.getString(1));
					spout.put("BALANCE", k, "ISIN", result.getString(2));

					spout.put("BALANCE", k, "ADD_DEF_CODE", result.getString(3));
					spout.put("BALANCE", k, "BALANCE", result.getString(4));
					spout.put("BALANCE", k, "MBR_ID", result.getString(5));
					spout.put("BALANCE", k, "MBR_ACC_NO", result.getString(6));
					spout.put("BALANCE", k, "SUB_ACC_CODE", result.getString(7));
					spout.put("BALANCE", k, "LAST_TRANS_DATE", result.getString(8));

					try {
						spout.put("BALANCE", k, "LAST_PRICE", result.getString(13));
						spout.put("BALANCE", k, "PORT_VALUE",
								new BigDecimal(result.getString(4)).multiply(new BigDecimal(result.getString(13))).toString());
					}
					catch (Exception ex) {
						MkkLogger.log(MkkLevel.WARN, null, ex);
					}

					spout.put("BALANCE", k, "ENDEKS", "");
					spout.put("BALANCE", k, "SUB_ACC_DESC", result.getString(9));
					spout.put("BALANCE", k, "ADD_DEF_DESC", result.getString(10));
					spout.put("BALANCE", k, "DET_CLASS_CODE", result.getString(11));
					spout.put("BALANCE", k, "SEC_TYPE_DESC", result.getString(12));
				}
				k++;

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

	/**
	 * Service: INSTRUCTION_GET_ADD_DEF_BY_ISIN_WEB
	 * 
	 * @param spin contains DATE(yyyyMMdd), ISIN
	 * @return TABLE tablo formatında alanları ADD_DEF_CODE,ADD_DEF_CODE_DESC
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_ADD_DEF_BY_ISIN_WEB)
	public SP getAddDefByIsinForWeb(SP spin) throws KSPException {
		SP spout = new SP();
		String date = spin.getAsString("DATE");
		String isin = spin.getAsString("ISIN");

		String sqlStr =

				"/* INSTRUCTION_GET_ADD_DEF_BY_ISIN_WEB */ " +
						"SELECT " +
						"DISTINCT SAD.add_def_code, SAD.add_def_desc " +
						"FROM  " +
						"balances B, sec_additional_defs sad, ISINS I, ISINS_MICS IM " +
						"WHERE  " +
						"SAD.RECORD_STATUS='A' " +
						"AND I.RECORD_STATUS='A'  " +
						"AND IM.RECORD_STATUS='A'  " +
						"AND IM.ISIN_OID=I.OBJID " +
						"AND IM.OBJID=B.ISIN_MIC_OID " +
						"AND B.BAL_TARIH<= TO_DATE (?,'yyyymmdd') " +
						"AND B.VALID_UNTIL>TO_DATE (?,'yyyymmdd') " +
						"AND I.isin = ? " +
						"AND B.balance > 0  " +
						"and B.ADD_DEF_CODE_OID=SAD.OBJID " +
						"ORDER BY SAD.add_def_code, SAD.add_def_desc ";

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlStr);
			pstmt.setString(1, date);
			pstmt.setString(2, date);
			pstmt.setString(3, isin);
			result = pstmt.executeQuery();

			int i = 0;
			while (result.next()) {
				String row[] = new String[2];
				row[0] = result.getString(1);
				row[1] = result.getString(2);

				spout.put("TABLE", i, "ADD_DEF_CODE", row[0].toString());
				spout.put("TABLE", i, "ADD_DEF_CODE_DESC", row[1].toString());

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


	/**
	 * SERVICE_NAME = INSTRUCTION_WEB_GET_BALANCE
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_WEB_GET_BALANCE)
	public SP getAccountBalanceWeb(SP spIn) throws KSPException {
		SP spout = new SP();
		SP spSql = new SP();
		String sqlStr = "";

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		Date yesterday = MKKDateTimeUtil.addDays(-1).getTime();

		// FON ise F% yapilir
		if (spIn.existsKey("ISIN_TYPE") && spIn.getAsString("ISIN_TYPE").equals("F")) {
			spIn.put("ISIN_TYPE", "F%");
		}

		sqlStr = "/* INSTRUCTION_WEB_GET_ACC_BALANCE_PARAMS */ " +
				"SELECT " +
				"MIC.MIC AS MIC,  " +
				"ISIN.ISIN AS ISIN, " +
				"SECADD.ADD_DEF_CODE AS ADD_DEF_CODE,  " +
				"BALANCE.BALANCE AS BALANCE, " +
				"MEMBER.MBR_ID AS MBR_ID,  " +
				"AIM.MBR_ACC_NO AS MBR_ACC_NO, " +
				"SUBACCOUNT.SUB_ACC_CODE AS SUB_ACC_CODE,  " +
				"BALANCE.BAL_TARIH AS BAL_TARIH, " +
				"SUBACCOUNT.SUB_ACC_DESC AS SUB_ACC_DESC, " +
				"SECADD.ADD_DEF_DESC AS ADD_DEF_DESC,  " +
				"ISIN.DET_CLASS_CODE AS DET_CLASS_CODE, " +
				"SC.SEC_CLASS_DESC AS SEC_TYPE_DESC, " +
				"NVL(SECPRICE.CLOSING_PRICE_S2, 0) AS CLOSING_PRICE_S2 , " +
				"MEMBER.TITLE AS MBR_TITLE , " +
				"ISINMIC.GROUP_CODE AS GROUP_CODE, " +
				"SC.SEC_CLASS_CODE AS SEC_CLASS_CODE, " +
				"ISINMIC.EXCH_CODE AS EXCH_CODE , " +
				"ISIN.ISIN_DESC AS ISIN_DESC, " +
				"SC.TITLE AS SEC_CLASS_TITLE, " +
				"IMBR.IVR_CODE AS ISIN_MBR_IVR_CODE, " +
				"IMBR.MBR_ID AS ISIN_MBR_ID, " +
				"IMBR.TITLE AS ISIN_MBR_TITLE, " +
				"ISIN.IVR_CODE AS IVR_SEC_DEF ";
		sqlStr += "FROM ACCS_IN_MBRS AIM, " +
				"BALANCES BALANCE, " +
				"SUB_ACCOUNTS SUBACCOUNT, " +
				"SEC_ADDITIONAL_DEFS SECADD, " +
				"ISINS_MICS ISINMIC, " +
				"SECURITY_PRICES SECPRICE, " +
				"ISINS ISIN, " +
				"MEMBERS MEMBER, " +
				"MICS MIC, " +
				"SEC_TYPES ST , " +
				"SEC_CLASSES SC " +
				", ACCOUNT_IDENTITIES AI, " +
				"INVESTORS INVESTOR ," +
				"MEMBERS IMBR " +
				"WHERE AIM.RECORD_STATUS = 'A' " +
				"AND SUBACCOUNT.RECORD_STATUS = 'A' " +
				"AND SECADD.RECORD_STATUS = 'A' " +
				"AND ISINMIC.RECORD_STATUS = 'A' " +
				"AND SECPRICE.RECORD_STATUS(+) = 'A' " +
				"AND ISINMIC.ISIN_OID = ISIN.OBJID " +
				"AND ISIN.RECORD_STATUS = 'A' " +
				"AND AIM.MBR_ID_OID = MEMBER.OBJID " +
				"AND MEMBER.RECORD_STATUS = 'A' " +
				"AND IMBR.RECORD_STATUS = 'A' " +
				"AND ISINMIC.MIC_OID = MIC.OBJID " +
				"AND MIC.RECORD_STATUS = 'A' " +
				"AND BALANCE.SUB_ACC_CODE_OID = SUBACCOUNT.OBJID " +
				"AND BALANCE.ADD_DEF_CODE_OID = SECADD.OBJID " +
				"AND BALANCE.ISIN_MIC_OID = ISINMIC.OBJID " +
				"AND ISINMIC.ISIN_OID = ISIN.OBJID " +
				"AND ISINMIC.ISIN_OID = ISIN.OBJID " +
				"AND BALANCE.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID " +
				"AND BALANCE.IS_LAST = 'E' " +
				"AND BALANCE.BALANCE > 0 " +
				"AND ISINMIC.ISIN_OID = ISIN.OBJID " +
				"AND ST.SEC_TYPE_CODE = ISIN.DET_CLASS_CODE " +
				"AND ST.SEC_CLASS_CODE_OID=SC.OBJID  " +
				"AND SECPRICE.EXCH_PRICE_DATE(+) = ? " +
				"AND SECPRICE.ISIN_MIC_OID(+) = ISINMIC.OBJID " +
				"AND AIM.MBR_ID_OID = MEMBER.OBJID " +
				"AND ISIN.MBR_ID_OID = IMBR.OBJID " +
				"AND AI.RECORD_STATUS = 'A' " +
				"AND INVESTOR.RECORD_STATUS = 'A' " +
				"AND AIM.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID " +
				"AND AI.REGISTRY_NO_OID = INVESTOR.OBJID ";

		try {

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			sqlStr += "AND INVESTOR.REGISTRY_NO = " + spIn.getAsString("REGISTRY_NO") + " ";

			String[] mbrIdIn = createCommaSeperatedSqlInExpression(spIn, "BALANCE_LIST", "MBR_ID");
			String[] accountNoIn = createCommaSeperatedSqlInExpression(spIn, "BALANCE_LIST", "ACC_ID");
			String[] isinIn = createCommaSeperatedSqlInExpression(spIn, "BALANCE_LIST", "ISIN");
			String[] subAccountIn = createCommaSeperatedSqlInExpression(spIn, "BALANCE_LIST", "SUB_ACC_ID");

			if (mbrIdIn != null) {
				sqlStr += " AND MEMBER.MBR_ID in (" + mbrIdIn[0] + ") ";
			}

			if (accountNoIn != null) {
				sqlStr += " AND AIM.MBR_ACC_NO in (" + accountNoIn[0] + ") ";
			}

			if (isinIn != null) {

				sqlStr += " AND ISIN.ISIN in (" + isinIn[0] + ") ";
			}

			if (subAccountIn != null) {

				sqlStr += " AND SUBACCOUNT.OBJID in ( " +
						"SELECT SUB.OBJID " +
						"FROM SUB_ACCOUNTS SUB " +
						"WHERE SUB.SUB_ACC_CODE in (" + subAccountIn[0] + ") " +
						"AND SUB.RECORD_STATUS = 'A')";
			}

			sqlStr += "ORDER BY MEMBER.MBR_ID,AIM.MBR_ACC_NO,MIC.MIC, ISIN.ISIN ASC ";
			spSql.put("SQL_STR", sqlStr);
			pstmt = JdbcUtil.prepareStatement(conn, spSql);

			int paramIndex = 1;
			pstmt.setDate(paramIndex++, new java.sql.Date(yesterday.getTime()));
			if (mbrIdIn != null) {
				String[] inArray = mbrIdIn[1].split(",");
				for (int j = 0; j < inArray.length; j++)
					pstmt.setString(paramIndex++, inArray[j]);
			}
			if (accountNoIn != null) {
				String[] inArray = accountNoIn[1].split(",");
				for (int j = 0; j < inArray.length; j++)
					pstmt.setString(paramIndex++, inArray[j]);
			}
			if (isinIn != null) {
				String[] inArray = isinIn[1].split(",");
				for (int j = 0; j < inArray.length; j++)
					pstmt.setString(paramIndex++, inArray[j]);
			}
			if (subAccountIn != null) {
				String[] inArray = subAccountIn[1].split(",");
				for (int j = 0; j < inArray.length; j++)
					pstmt.setString(paramIndex++, inArray[j]);
			}

			result = pstmt.executeQuery();

			int j = 0;
			int k = 0;

			while (result.next()) {
				if (spIn.existsKey("BIR_ADET")) {
					BigDecimal value = new BigDecimal(result.getString(4));
					BigDecimal v = value.setScale(0, BigDecimal.ROUND_FLOOR);
					if (v.longValue() > 0) {
						spout.put("BALANCE", j, "MIC", result.getString(1));
						spout.put("BALANCE", j, "ISIN", result.getString(2));
						spout.put("BALANCE", j, "ADD_DEF_CODE", result.getString(3));
						spout.put("BALANCE", j, "BALANCE", v.toString());
						spout.put("BALANCE", j, "MBR_ID", result.getString(5));
						spout.put("BALANCE", j, "MBR_ACC_NO", result.getString(6));
						spout.put("BALANCE", j, "SUB_ACC_CODE", result.getString(7));
						spout.put("BALANCE", j, "LAST_TRANS_DATE", result.getString(8));

						BigDecimal portVal = new BigDecimal(result.getString(4)).multiply(new BigDecimal(result.getString(13)));
						portVal = portVal.setScale(0, BigDecimal.ROUND_FLOOR);
						spout.put("BALANCE", j, "LAST_PRICE", result.getString(13));
						spout.put("BALANCE", j, "PORT_VALUE", portVal.toString());

						spout.put("BALANCE", j, "ENDEKS", "");
						spout.put("BALANCE", j, "SUB_ACC_DESC", result.getString(9));
						spout.put("BALANCE", j, "ADD_DEF_DESC", result.getString(10));
						spout.put("BALANCE", j, "DET_CLASS_CODE", result.getString(11));
						spout.put("BALANCE", j, "SEC_TYPE_DESC", result.getString(12));
						spout.put("BALANCE", j, "MBR_TITLE", result.getString(14));
						spout.put("BALANCE", j, "GROUP_CODE", result.getString(15));
						spout.put("BALANCE", j, "SEC_CLASS_CODE", result.getString(16));
						spout.put("BALANCE", j, "EXCH_CODE", result.getString(17));
						spout.put("BALANCE", j, "ISIN_DESC", result.getString(18));
						spout.put("BALANCE", j, "SEC_CLASS_TITLE", result.getString(19));
						spout.put("BALANCE", j, "ISIN_MBR_IVR_CODE", result.getString(20));
						spout.put("BALANCE", j, "ISIN_MBR_ID", result.getString(21));
						spout.put("BALANCE", j, "ISIN_MBR_TITLE", result.getString(22));
						spout.put("BALANCE", j, "IVR_SEC_DEF", result.getString(23));
						j = j + 1;
					}
				}
				else if (!spIn.existsKey("BIR_ADET")) {
					spout.put("BALANCE", k, "MIC", result.getString(1));
					spout.put("BALANCE", k, "ISIN", result.getString(2));
					spout.put("BALANCE", k, "ADD_DEF_CODE", result.getString(3));
					spout.put("BALANCE", k, "BALANCE", result.getString(4));
					spout.put("BALANCE", k, "MBR_ID", result.getString(5));
					spout.put("BALANCE", k, "MBR_ACC_NO", result.getString(6));
					spout.put("BALANCE", k, "SUB_ACC_CODE", result.getString(7));
					spout.put("BALANCE", k, "LAST_TRANS_DATE", result.getString(8));

					try {
						spout.put("BALANCE", k, "LAST_PRICE", result.getString(13));
						spout.put("BALANCE", k, "PORT_VALUE",
								new BigDecimal(result.getString(4)).multiply(new BigDecimal(result.getString(13))).toString());
					}
					catch (Exception ex) {
						MkkLogger.log(MkkLevel.WARN, null, ex);
					}

					spout.put("BALANCE", k, "ENDEKS", "");
					spout.put("BALANCE", k, "SUB_ACC_DESC", result.getString(9));
					spout.put("BALANCE", k, "ADD_DEF_DESC", result.getString(10));
					spout.put("BALANCE", k, "DET_CLASS_CODE", result.getString(11));
					spout.put("BALANCE", k, "SEC_TYPE_DESC", result.getString(12));
					spout.put("BALANCE", k, "MBR_TITLE", result.getString(14));
					spout.put("BALANCE", k, "GROUP_CODE", result.getString(15));
					spout.put("BALANCE", k, "SEC_CLASS_CODE", result.getString(16));
					spout.put("BALANCE", k, "EXCH_CODE", result.getString(17));
					spout.put("BALANCE", k, "ISIN_DESC", result.getString(18));
					spout.put("BALANCE", k, "SEC_CLASS_TITLE", result.getString(19));
					spout.put("BALANCE", k, "ISIN_MBR_IVR_CODE", result.getString(20));
					spout.put("BALANCE", k, "ISIN_MBR_ID", result.getString(21));
					spout.put("BALANCE", k, "ISIN_MBR_TITLE", result.getString(22));
					spout.put("BALANCE", k, "IVR_SEC_DEF", result.getString(23));
				}
				k++;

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

	private static String[] createCommaSeperatedSqlInExpression(SP spIn, String list, String key) throws KSPException {

		int listSize = spIn.getSize(list);
		String[] result = new String[2];
		StringBuilder resultKey = new StringBuilder("");
		StringBuilder resultValue = new StringBuilder("");
		if (listSize > 0 && spIn.existsKey(list, 0, key)) {

			for (int i = 0; i < spIn.getSize(list); i++) {

				if (spIn.existsKey(list, i, key)) {
					resultKey.append("?,");
					resultValue.append(spIn.getAsString(list, i, key) + ",");
				}
			}

			result[0] = StringUtils.removeEnd(resultKey.toString(), ",");
			result[1] = StringUtils.removeEnd(resultValue.toString(), ",");
		}
		else
			result = null;

		return result;
	}


	/**
	 * SERVICE_NAME = INSTRUCTION_WEB_GET_ACC_BALANCE_BY_VERA
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_WEB_GET_ACC_BALANCE_BY_VERA)
	public SP getAccountBalanceByVERA(SP spin) throws KSPException {

		SP spout = new SP();

		String regNo = spin.existsKey("REGISTRY_NO") ? spin.getAsString("REGISTRY_NO") : "";
		String isinType = spin.existsKey("ISIN_TYPE") ? spin.getAsString("ISIN_TYPE") : "";
		MKKDateTime date = spin.existsKey("DATE") ? new MKKDateTime(spin.get("DATE").toString()) : new MKKDateTime(true);
		// FON ise
		if (isinType.equals("F")) {
			isinType = "F%";
		}
		int paramIndex = 1;
		boolean putList = false;

		String sqlHint = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_WEB_GET_ACC_BALANCE_BY_VERA_HINT", "").getKeyValue();

		StringBuilder sqlStr = new StringBuilder();

		sqlStr.append(" /* INSTRUCTION_WEB_GET_ACC_BALANCE_BY_VERA */ ");
		sqlStr.append(" SELECT ");
		sqlStr.append(sqlHint);
		sqlStr.append(" im.mic, im.isin, sad.add_def_code, b.balance_acc, m.mbr_id, ");
		sqlStr.append("        i.mbr_acc_no, sa.sub_acc_code, b.bal_tarih, sa.sub_acc_desc, ");
		sqlStr.append("        sad.add_def_desc, st.sec_type_code, st.sec_type_desc, ");
		sqlStr.append("        NVL(sp.rp_closing_price_s2,0) rp_closing_price_s2, ");
		sqlStr.append("        sc.sec_class_code, im.group_code, m.mbr_title, im.exch_code, ");
		sqlStr.append("        im.isin_desc, sc.title, ihm.ivr_code AS isin_mbr_ivr_code, ");
		sqlStr.append("        ihm.mbr_id AS isin_mbr_id, ihm.mbr_title AS isin_mbr_title, ");
		sqlStr.append("        m.ivr_code AS acc_mbr_ivr_code, im.ivr_code isin_ivr_code, ");
		sqlStr.append("        sc.sec_class_desc, im.sec_stat ");
		sqlStr.append("   FROM vera.balances_acc b, ");
		sqlStr.append("        vera.account_identities i, ");
		sqlStr.append("        vera.sub_accounts sa, ");
		sqlStr.append("        vera.members m, ");
		sqlStr.append("        vera.sec_additional_defs sad, ");
		sqlStr.append("        vera.members ihm, ");
		sqlStr.append("        vera.isins_mics im, ");
		sqlStr.append("        vera.sec_types st, ");
		sqlStr.append("        vera.sec_classes sc, ");
		sqlStr.append("        vera.security_prices sp ");
		sqlStr.append(" WHERE b.date_oid = ? ");
		sqlStr.append("    and sp.date_oid=(select max(date_oid) from vera.security_prices where date_oid<=?) ");
		sqlStr.append("    and b.isin_Mic_oid=sp.isin_mic_oid ");
		sqlStr.append("    and sp.record_status='A' ");
		sqlStr.append("    AND b.sub_acc_oid = sa.sub_acc_oid ");
		sqlStr.append("    AND b.mbr_oid = m.mbr_oid ");
		sqlStr.append("    AND b.add_def_oid = sad.add_def_oid ");
		sqlStr.append("    AND b.ihr_mbr_oid = ihm.mbr_oid ");
		sqlStr.append("    AND b.isin_mic_oid = im.isin_mic_oid ");
		sqlStr.append("    AND b.acc_oid = i.acc_oid ");
		sqlStr.append("    AND im.sec_type_oid = st.sec_type_oid ");
		sqlStr.append("    AND im.sec_class_oid = sc.sec_class_oid ");
		sqlStr.append("    AND i.record_status = 'A' ");
		sqlStr.append("    AND sa.record_status = 'A' ");
		sqlStr.append("    AND m.record_status = 'A' ");
		sqlStr.append("    AND sad.record_status = 'A' ");
		sqlStr.append("    AND ihm.record_status = 'A' ");
		sqlStr.append("    AND st.record_status = 'A' ");
		sqlStr.append("    AND sc.record_status = 'A' ");
		sqlStr.append("    AND i.registry_no = ? ");

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.VERADS);
			String sql = sqlStr.toString();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(paramIndex++, date.toString());
			pstmt.setString(paramIndex++, date.toString());
			pstmt.setString(paramIndex++, regNo);
			result = pstmt.executeQuery();

			int j = 0;

			while (result.next()) {
				if (spin.existsKey("BIR_ADET")) {
					BigDecimal value = (BigDecimal) result.getBigDecimal(4);
					BigDecimal v = value.setScale(0, BigDecimal.ROUND_FLOOR);
					if (v.longValue() > 0) {
						putList = true;
						spout.put("BALANCE", j, "BALANCE", v.toString());
						try {
							BigDecimal portVal = result.getBigDecimal(4).multiply(result.getBigDecimal(13));
							portVal = portVal.setScale(0, BigDecimal.ROUND_FLOOR);
							spout.put("BALANCE", j, "LAST_PRICE", result.getString(13));
							spout.put("BALANCE", j, "PORT_VALUE", portVal.toString());
						}
						catch (Exception ex) {
							spout.put("BALANCE", j, "LAST_PRICE", "1");
							spout.put("BALANCE", j, "PORT_VALUE", result.getBigDecimal(4).multiply(new BigDecimal(1)).toString());
						}

					}
				}
				else {
					putList = true;
					spout.put("BALANCE", j, "BALANCE", result.getString(4));
					try {
						spout.put("BALANCE", j, "LAST_PRICE", result.getString(13));
						spout.put("BALANCE", j, "PORT_VALUE", (result.getBigDecimal(4)).multiply(result.getBigDecimal(13)).toString());
					}
					catch (Exception ex) {
						MkkLogger.log(MkkLevel.WARN, null, ex);
					}
				}

				if (putList) {
					spout.put("BALANCE", j, "MIC", result.getString(1));
					spout.put("BALANCE", j, "ISIN", result.getString(2));
					spout.put("BALANCE", j, "ADD_DEF_CODE", result.getString(3));
					spout.put("BALANCE", j, "MBR_ID", result.getString(5));
					spout.put("BALANCE", j, "MBR_ACC_NO", result.getString(6));
					spout.put("BALANCE", j, "SUB_ACC_CODE", result.getString(7));
					spout.put("BALANCE", j, "LAST_TRANS_DATE", result.getString(8));
					spout.put("BALANCE", j, "ENDEKS", "");
					spout.put("BALANCE", j, "SUB_ACC_DESC", result.getString(9));
					spout.put("BALANCE", j, "ADD_DEF_DESC", result.getString(10));
					spout.put("BALANCE", j, "DET_CLASS_CODE", result.getString(11));
					spout.put("BALANCE", j, "SEC_TYPE_DESC", result.getString(12));
					spout.put("BALANCE", j, "SEC_CLASS_CODE", result.getString(14));
					spout.put("BALANCE", j, "GROUP_CODE", result.getString(15));
					spout.put("BALANCE", j, "MBR_TITLE", result.getString(16));
					spout.put("BALANCE", j, "EXCH_CODE", result.getString(17));
					spout.put("BALANCE", j, "ISIN_DESC", result.getString(18));
					spout.put("BALANCE", j, "SEC_CLASS_TITLE", result.getString(19));
					spout.put("BALANCE", j, "ISIN_MBR_IVR_CODE", result.getString(20));
					spout.put("BALANCE", j, "ISIN_MBR_ID", result.getString(21));
					spout.put("BALANCE", j, "ISIN_MBR_TITLE", result.getString(22));
					spout.put("BALANCE", j, "ACC_MBR_IVR_CODE", result.getString(23));
					spout.put("BALANCE", j, "ISIN_IVR_CODE", result.getString(24));
					spout.put("BALANCE", j, "SEC_CLASS_DESC", result.getString(25));
					spout.put("BALANCE", j, "SEC_STAT", result.getString(26));

					j = j + 1;
					putList = false;
				}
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

	/**
	 * SERVICE_NAME = INSTRUCTION_WEB_GET_ACC_DISPOSAL_BALANCE
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_WEB_GET_ACC_DISPOSAL_BALANCE)
	public SP getAccountDisposalBalance(SP spin) throws KSPException {

		SP spout = new SP();

		String regNo = spin.existsKey("REGISTRY_NO") ? spin.getAsString("REGISTRY_NO") : "";
		MKKDateTime date = spin.existsKey("DATE") ? new MKKDateTime(spin.get("DATE").toString()) : new MKKDateTime(true);
		int paramIndex = 1;

		StringBuilder sqlStr = new StringBuilder();

		sqlStr.append("SELECT   'RHN' SUB_ACC_CODE,M.MBR_ID AS X0_0_, M.MBR_TITLE X1_0_, IM.EXCH_CODE AS X2_0_, IM.GROUP_CODE AS X3_0_, ");
		sqlStr.append("                   IM.ISIN AS X4_0_, IM.SEC_CLASS_CODE AS X5_0_, SUM (B.PL_BALANCE) BALANCE, ");
		sqlStr.append("                   M.IVR_CODE AS X7_0_, IM.IVR_CODE AS X8_0_ , 'Kıymet rehne verilmiştir.' sub_acc_desc , im.isin_desc ");
		sqlStr.append("              FROM VERA.PL_BALANCE_DAILY B, ");
		sqlStr.append("                   VERA.ACCOUNT_IDENTITIES AI, ");
		sqlStr.append("                   VERA.MEMBERS M, ");
		sqlStr.append("                   VERA.ISINS_MICS IM ");
		sqlStr.append("             WHERE B.DATE_OID = ? ");
		sqlStr.append("               AND B.SDR_ACC_OID = AI.ACC_OID ");
		sqlStr.append("               AND AI.MBR_OID = M.MBR_OID ");
		sqlStr.append("               AND B.ISIN_MIC_OID = IM.ISIN_MIC_OID ");
		sqlStr.append("               AND AI.RECORD_STATUS = 'A' ");
		sqlStr.append("               AND M.RECORD_STATUS = 'A' ");
		sqlStr.append("               AND IM.RECORD_STATUS = 'A' ");
		sqlStr.append("               AND AI.REGISTRY_NO = ? ");
		sqlStr.append("          GROUP BY M.MBR_ID, ");
		sqlStr.append("                   M.MBR_TITLE, ");
		sqlStr.append("                   IM.EXCH_CODE, ");
		sqlStr.append("                   IM.GROUP_CODE, ");
		sqlStr.append("                   IM.ISIN, ");
		sqlStr.append("                   IM.SEC_CLASS_CODE, ");
		sqlStr.append("                   M.IVR_CODE, ");
		sqlStr.append("                   IM.IVR_CODE, im.isin_desc ");
		sqlStr.append("          UNION ALL ");
		sqlStr.append("          SELECT   'GKRL' SUB_ACC_CODE,M.MBR_ID AS X0_0_, M.MBR_TITLE X1_0_, IM.EXCH_CODE AS X2_0_, IM.GROUP_CODE AS X3_0_, ");
		sqlStr.append("                   IM.ISIN AS X4_0_, IM.SEC_CLASS_CODE AS X5_0_, SUM (B.GK_BALANCE) BALANCE, ");
		sqlStr.append(
				"                   M.IVR_CODE AS X7_0_, IM.IVR_CODE AS X8_0_ , 'Genel Kurul alt hesabında bulunan rehinli kıymettir' sub_acc_desc , im.isin_desc ");
		sqlStr.append("              FROM VERA.GK_BALANCES_DAILY B, ");
		sqlStr.append("                   VERA.GK_LISTS G, ");
		sqlStr.append("                   VERA.PL_LIST PL, ");
		sqlStr.append("                   VERA.ISINS_MICS IM, ");
		sqlStr.append("                   VERA.MEMBERS M, ");
		sqlStr.append("                   VERA.ACCOUNT_IDENTITIES AI ");
		sqlStr.append("             WHERE DATE_OID = ? ");
		sqlStr.append("               AND G.FROM_SUB_ACC_OID IN ('RHNA') ");
		sqlStr.append("               AND G.GK_LIST_OID = B.GK_LIST_OID ");
		sqlStr.append("               AND G.PL_LIST_OID = PL.PL_LIST_OID ");
		sqlStr.append("               AND B.GK_BALANCE > 0 ");
		sqlStr.append("               AND PL.SDR_ACC_OID = AI.ACC_OID ");
		sqlStr.append("               AND AI.MBR_OID = M.MBR_OID ");
		sqlStr.append("               AND B.ISIN_MIC_OID = IM.ISIN_MIC_OID ");
		sqlStr.append("               AND G.RECORD_STATUS = 'A' ");
		sqlStr.append("               AND PL.RECORD_STATUS = 'A' ");
		sqlStr.append("               AND IM.RECORD_STATUS = 'A' ");
		sqlStr.append("               AND M.RECORD_STATUS = 'A' ");
		sqlStr.append("               AND AI.RECORD_STATUS = 'A' ");
		sqlStr.append("               AND AI.REGISTRY_NO = ? ");
		sqlStr.append("          GROUP BY M.MBR_ID, ");
		sqlStr.append("                   M.MBR_TITLE, ");
		sqlStr.append("                   IM.EXCH_CODE, ");
		sqlStr.append("                   IM.GROUP_CODE, ");
		sqlStr.append("                   IM.ISIN, ");
		sqlStr.append("                   IM.SEC_CLASS_CODE, ");
		sqlStr.append("                   M.IVR_CODE, ");
		sqlStr.append("                   IM.IVR_CODE, im.isin_desc ");
		sqlStr.append("UNION ALL          ");
		sqlStr.append("SELECT   SA.SUB_ACC_CODE,M.MBR_ID AS X0_0_, M.MBR_TITLE AS X1_0_, IM.EXCH_CODE AS X2_0_, ");
		sqlStr.append("         IM.GROUP_CODE AS X3_0_, IM.ISIN AS X4_0_, IM.SEC_CLASS_CODE AS X5_0_, ");
		sqlStr.append("         SUM (B.BALANCE_ACC) AS X6_0_, M.IVR_CODE AS X7_0_,  ");
		sqlStr.append(
				"         IM.IVR_CODE AS X8_0_ , DECODE(sa.sub_acc_code, 'HACZ','Kıymete haciz işlemi gerçekleşmiştir.','HAPS','Kıymete hapis işlemi gerçekleşmiştir.','') as sub_acc_desc  , im.isin_desc ");
		sqlStr.append("    FROM VERA.BALANCES_ACC B, ");
		sqlStr.append("         VERA.ACCOUNT_IDENTITIES AI, ");
		sqlStr.append("         VERA.MEMBERS M, ");
		sqlStr.append("         VERA.ISINS_MICS IM, ");
		sqlStr.append("         VERA.SUB_ACCOUNTS SA ");
		sqlStr.append("   WHERE B.DATE_OID = ? ");
		sqlStr.append("     AND B.ACC_OID = AI.ACC_OID ");
		sqlStr.append("     AND AI.MBR_OID = M.MBR_OID ");
		sqlStr.append("     AND B.ISIN_MIC_OID = IM.ISIN_MIC_OID ");
		sqlStr.append("     AND B.SUB_ACC_OID=SA.SUB_ACC_OID ");
		sqlStr.append("     AND SA.RECORD_STATUS='A' ");
		sqlStr.append("     AND AI.RECORD_STATUS = 'A' ");
		sqlStr.append("     AND M.RECORD_STATUS = 'A' ");
		sqlStr.append("     AND IM.RECORD_STATUS = 'A' ");
		sqlStr.append("     AND SA.SUB_ACC_CODE IN ('HAPS', 'HACZ') ");
		sqlStr.append("     AND AI.REGISTRY_NO = ? ");
		sqlStr.append("GROUP BY SA.SUB_ACC_CODE, ");
		sqlStr.append("         M.MBR_ID, ");
		sqlStr.append("         M.MBR_TITLE, ");
		sqlStr.append("         IM.EXCH_CODE, ");
		sqlStr.append("         IM.GROUP_CODE, ");
		sqlStr.append("         IM.ISIN, ");
		sqlStr.append("         IM.SEC_CLASS_CODE, ");
		sqlStr.append("         M.IVR_CODE, ");
		sqlStr.append("         IM.IVR_CODE,sa.sub_acc_desc , im.isin_desc ");

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.VERADS);
			pstmt = conn.prepareStatement(sqlStr.toString());
			for (int i = 0; i < 3; i++) {
				pstmt.setString(paramIndex++, date.toString());
				pstmt.setString(paramIndex++, regNo);
			}

			result = pstmt.executeQuery();
			int j = 0;
			while (result.next()) {
				spout.put("LIST", j, "SUB_ACC_CODE", result.getString(1));
				spout.put("LIST", j, "MBR_ID", result.getString(2));
				spout.put("LIST", j, "MBR_TITLE", result.getString(3));
				spout.put("LIST", j, "EXCH_CODE", result.getString(4));
				spout.put("LIST", j, "GROUP_CODE", result.getString(5));
				spout.put("LIST", j, "ISIN", result.getString(6));
				spout.put("LIST", j, "SEC_CLASS_CODE", result.getString(7));
				spout.put("LIST", j, "BALANCE", result.getString(8));
				spout.put("LIST", j, "MBR_IVR_CODE", result.getString(9));
				spout.put("LIST", j, "IVR_CODE", result.getString(10));
				spout.put("LIST", j, "SUB_ACC_DESC", result.getString(11));
				spout.put("LIST", j, "ISIN_DESC", result.getString(12));

				j++;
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

	@MksService(serviceName = MksServiceEnum.INSTRUCTION_UPDATE_ENTRY_WH_NEW_INST_OID)
	public SP updateEntryWithNewInstOid(SP spin) throws KSPException {
		String instOid    = spin.getAsString(PARAM_KEY_INST_OID);
		String newInstOid = spin.getAsString(PARAM_KEY_NEW_INST_OID);
		String type       = spin.getAsStringNotFound(PARAM_KEY_TYPE);
		
		if (StringUtils.isBlank(instOid)) {
			MkkLogger.log(MkkLevel.INFO, "updateEntryWithNewInstOid >> instOid is empty !! newInstOid = " + newInstOid);
			return new SP();
		}

		StringBuilder logBuilder = new StringBuilder("updateEntryWithNewInstOid >> type[" + type + "] newInstOid[" + newInstOid + "] currentInstOid[ " + instOid + " ]\n");
		try {
			List<ElusIsinBalanceEntry> entryList = getElusIsinBalanceEntry(instOid, null, null, null, false, false, KSPConstants.INCREASE, logBuilder);
			if (!entryList.isEmpty()) {

				ElusIsinBalanceEntry entry;
				for (int i = 0; i < entryList.size(); i++) {
					entry = entryList.get(i);
					if (type.equals(KSPConstants.INST_CODE_TYPE_REALIZE))
						entry.setRealizeInstOid(newInstOid);
					else {
						if (StringUtils.isNotBlank(newInstOid))
							entry.setCancelInstOid(newInstOid);
						else
							entry.setCancelInstOid(null);
					}

					EntityUtil.saveOrUpdateEntity(entry);
				}

				HibernateUtil.getSession().flush();
			}
			else
				MkkLogger.log(MkkLevel.INFO, logBuilder.toString() + " Kayit Bulunamadi !!!");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.INSTRUCTION_ELUS_CLEAR_CANCEL_REALIZE_INST_OID)
	public SP clearCancelRealizeInstOid(SP spin) throws KSPException {
		String cancelInstOid  = spin.getAsStringNotFound(PARAM_KEY_CANCEL_INST_OID);
		String realizeInstOid = spin.getAsStringNotFound(PARAM_KEY_REALIZE_INST_OID);
		
		if (StringUtils.isBlank(cancelInstOid) && StringUtils.isBlank(realizeInstOid)) {
			MkkLogger.log(MkkLevel.INFO, "clearCancelRealizeInstOid >> parameters are empty !!");
			return new SP();
		}

		StringBuilder logBuilder = new StringBuilder("clearCancelRealizeInstOid >> cancelInstOid[ " + cancelInstOid + " ], realizeInstOid[ " + realizeInstOid + " ]\n");
		
		try {
			List<ElusIsinBalanceEntry> entryList = getElusIsinBalanceEntry(null, cancelInstOid, realizeInstOid, null, false, false, KSPConstants.INCREASE, logBuilder);
			if (!entryList.isEmpty()) {
				Session session = HibernateUtil.getSession();

				ElusIsinBalanceEntry entry;
				for (int i = 0; i < entryList.size(); i++) {
					entry = entryList.get(i);
					if (StringUtils.isNotBlank(cancelInstOid))
						entry.setCancelInstOid(null);

					if (StringUtils.isNotBlank(realizeInstOid))
						entry.setRealizeInstOid(null);

					EntityUtil.saveOrUpdateEntity(entry);
				}

				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static Instruction getInstructionWithRetry(String instOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			int retryCount = Integer.parseInt(CacheUtil.getGeneralParamValue("ELUS_ISIN_BALANCE_LOG_RETRY_COUNT", "10"));

			Instruction instruction;
			while (retryCount > 0) {
				instruction = session.get(Instruction.class, instOid);
				if (instruction != null)
					return instruction;

				if (retryCount-- > 0) {
					Thread.sleep(1000);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	private static void lockEntityWithRetry(Object entity, String balanceOid, StringBuilder logBuilder) throws KSPException, InterruptedException, DaoException {
		int retryCount = Integer.parseInt(CacheUtil.getGeneralParamValue("ELUS_BALANCE_LOG_RETRY_COUNT", "100"));
		int waitTime   = Integer.parseInt(CacheUtil.getGeneralParamValue("ELUS_BALANCE_LOG_WAIT_TIME", "1000"));

		while (retryCount > 0) {
			try {
				EntityUtil.lockObjectWithNoWaitByServiceCall(entity);
				break;
			}
			catch (Exception e) {
				retryCount--;

				MkkLogger.log(MkkLevel.INFO, balanceOid + " retryCountRemainder : " + retryCount);

				if (logBuilder != null)
					logBuilder.append("retryCountRemainder : " + retryCount + "\n");

				if (retryCount == 0)
					throw new KSPException(ErrorConstants.X004_errorCode, "Kayıt kilitleme hatası.");

				Thread.sleep(waitTime);
			}
		}
	}
	
	public static String getMicFromIsinMicOid(String isinMicOid) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		tempSp.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		return ServiceExecuter.execute(tempSp).getAsStringNotFound(PARAM_KEY_MIC);
	}
	
	private static boolean isPartialInstruction(String instructionOid) throws KSPException {
		Instruction instruction = getInstructionWithRetry(instructionOid);
		return instruction != null && instruction.getAmount().compareTo(instruction.getRemainder()) != 0;
	}
}