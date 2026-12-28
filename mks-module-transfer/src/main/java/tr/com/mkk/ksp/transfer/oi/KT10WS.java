package tr.com.mkk.ksp.transfer.oi;

import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;

@Component(name = MksComponent.Transfer)
public class KT10WS {
	/**
	 * <b>Servis adi: </b>OI_KT_NEW_TRANSFER <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile transfer işlemi için kullanılacaktır. <br>
	 * <b>Input: </b> MESSAGE_OID,SENDER_REFERENCE,SENDER,SENDER_MEMBER, PURPOSE ORDER_INDEX,... <br>
	 * <b>Output:</b>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_KT_NEW_TRANSFER)
	public SP newTransfer(SP spIn) throws KSPException {
		try {
			spIn.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER_ID"));
			spIn.setServiceName(MksServiceEnum.KT_NEW_TRANSFER);
			return ServiceExecuter.execute(spIn);
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.KT_GET_TRANSFER_STATUSES)
	public SP getTransferStatuses(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT * FROM (  ");
			sqlQuery.append("SELECT ");
			sqlQuery.append("  t1.entryMessageId, ");
			sqlQuery.append("  t1.seqNo,");
			sqlQuery.append("  t1.sdrMember,");
			sqlQuery.append("  t1.receiverMember,");
			sqlQuery.append("  t1.opStat,");
			sqlQuery.append("  t1.instStat,");
			sqlQuery.append("  t1.instId,");
			sqlQuery.append("  t1.msgIdOid,");
			sqlQuery.append("  ROW_NUMBER() OVER (PARTITION BY msgIdOid,seqNo ORDER BY  instId desc ) AS RN ");
			sqlQuery.append("FROM ");
			sqlQuery.append(" ( SELECT");
			sqlQuery.append("  message3_.MESSAGE_ID AS entryMessageId, ");
			sqlQuery.append("  sectransen0_.MSG_SEQ_NO AS seqNo ,");
			sqlQuery.append("  member10_.MBR_ID AS sdrMember,");
			sqlQuery.append("  member6_.MBR_ID AS receiverMember ,");
			sqlQuery.append("  sectransen0_.OP_STAT AS opStat,");
			sqlQuery.append("  sectransen0_.MSG_ID_OID AS msgIdOid,");
			sqlQuery.append("  instructio1_.INST_ID  AS instId,");
			sqlQuery.append("  INSTRUCTIO1_.INST_STAT AS instStat ");
			sqlQuery.append("   FROM ");
			sqlQuery.append(" SEC_TRANS_ENTRIES sectransen0_ ");
			sqlQuery.append(" CROSS JOIN MESSAGES message3_ ");
			sqlQuery.append(" CROSS JOIN ACCS_IN_MBRS accsinmbr4_ ");
			sqlQuery.append(" CROSS JOIN MEMBERS member10_ ");
			sqlQuery.append(" CROSS JOIN MEMBERS member6_ ");
			sqlQuery.append(" CROSS JOIN ACCS_IN_MBRS accsinmbr8_ ");
			sqlQuery.append(" LEFT JOIN  INSTRUCTIONS instructio1_ ");
			sqlQuery.append("  ON   instructio1_.MSG_ID_OID = sectransen0_.MSG_ID_OID AND instructio1_.MSG_SEQ_NO = sectransen0_.MSG_SEQ_NO ");
			sqlQuery.append("WHERE ");
			sqlQuery.append("       ( sectransen0_.RECORD_STATUS = 'A') ");
			sqlQuery.append("       AND ( message3_.RECORD_STATUS = 'A') ");
			sqlQuery.append("       AND ( accsinmbr4_.RECORD_STATUS = 'A') ");
			sqlQuery.append("       AND ( member6_.RECORD_STATUS = 'A') ");
			sqlQuery.append("       AND ( accsinmbr8_.RECORD_STATUS = 'A') ");
			sqlQuery.append("       AND accsinmbr4_.MBR_ID_OID = member10_.objid ");
			sqlQuery.append("       AND sectransen0_.MSG_ID_OID = message3_.objid ");
			sqlQuery.append("       AND member6_.objid = sectransen0_.RCV_MBR_ID_OID ");
			sqlQuery.append("       AND accsinmbr8_.MBR_ID_OID = member6_.objid ");
			sqlQuery.append("       AND accsinmbr8_.CSD_ACC_ID_OID = sectransen0_.RCV_INV_ACC_ID_OID ");
			sqlQuery.append("       AND accsinmbr4_.CSD_ACC_ID_OID = sectransen0_.SDR_INV_ACC_ID_OID ");	                        
			sqlQuery.append("       AND sectransen0_.ORDER_TYPE = 'N'");
			sqlQuery.append("       AND sectransen0_.TRANS_DATE = to_date(:processDate, 'YYYYMMDD') ");
			sqlQuery.append("       AND sectransen0_.VALOR_DATE = to_date(:valueDate, 'YYYYMMDD')");
			
			if (StringUtils.isNotBlank(spin.getAsString(KSPParameterConstants.PARAM_KEY_RECEIVER_MEMBER))) {
				sqlQuery.append(" AND member6_.MBR_ID = :receiverMember");
			}
			if (StringUtils.isNotBlank(spin.getAsString(KSPParameterConstants.PARAM_KEY_SDR_MEMBER))) {
				sqlQuery.append("  AND member10_.MBR_ID = :sdrMember");
			}
			if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_OP_STAT))) {
				sqlQuery.append(" AND sectransen0_.OP_STAT = :opStat");
			}
			
			sqlQuery.append(" ORDER BY entryMessageId,seqNo ");		
			sqlQuery.append(" ) t1 ");
			sqlQuery.append(" ) t2");
			sqlQuery.append(" WHERE t2.RN=1 ");

			Query<Object[]> query = session.createSQLQuery(sqlQuery.toString());

			query.setParameter("processDate", spin.getAsString(KSPParameterConstants.PARAM_KEY_PROCESS_DATE));
			query.setParameter("valueDate", spin.getAsString(KSPParameterConstants.PARAM_KEY_VALUE_DATE));

			if (StringUtils.isNotBlank(spin.getAsString(KSPParameterConstants.PARAM_KEY_RECEIVER_MEMBER))) {
				query.setParameter("receiverMember", spin.getAsString(KSPParameterConstants.PARAM_KEY_RECEIVER_MEMBER));
			}
			if (StringUtils.isNotBlank(spin.getAsString(KSPParameterConstants.PARAM_KEY_SDR_MEMBER))) {
				query.setParameter("sdrMember", spin.getAsString(PARAM_KEY_SDR_MEMBER));
			}
			if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_OP_STAT))) {
				query.setParameter("opStat", spin.getAsString(PARAM_KEY_OP_STAT));
			}

			List<Object[]> list = query.list();
			Object[] obj = null;
			for (int i = 0; i < list.size(); i++) {
				obj = list.get(i);
				spOut.put(PARAM_KEY_TABLE, i, KSPParameterConstants.PARAM_KEY_ENTRY_MESSAGE_OID,
								Tools.defaultEmptyIfNull(obj[0]));
				spOut.put(PARAM_KEY_TABLE, i, KSPParameterConstants.PARAM_KEY_SEQ_NO, Tools.defaultEmptyIfNull(obj[1]));
				spOut.put(PARAM_KEY_TABLE, i, KSPParameterConstants.PARAM_KEY_SDR_MEMBER,
								Tools.defaultEmptyIfNull(obj[2]));
				spOut.put(PARAM_KEY_TABLE, i, KSPParameterConstants.PARAM_KEY_RECEIVER_MEMBER,
								Tools.defaultEmptyIfNull(obj[3]));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_OP_STAT, Tools.defaultEmptyIfNull(obj[4]));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_INST_STAT, Tools.defaultEmptyIfNull(obj[5]));										
			}

		} catch (Exception e) {

			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.KT_GET_TRANSFER_DETAIL)
	public SP getTransferDetailStatus(SP spin) throws KSPException {

		checkAuthorizationForTransferDetailStatuses(
						spin.getAsString(PARAM_KEY_SENDER_MEMBER),
						spin.getAsString(PARAM_KEY_MESSAGE_ID),
						spin.getAsString(PARAM_KEY_SEQ_NO));

		SP spOut = new SP();
		try {

			String instCodeOid = TransferUtil
							.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_TRANSFER_TALIMATI)
							.getAsString(PARAM_KEY_MKK_INST_CODE_OID);

			Session session = HibernateUtil.getSession();
			StringBuilder sqlQuery = new StringBuilder();

			sqlQuery.append("SELECT ");
			sqlQuery.append("    TO_CHAR(sectransen0_.VALOR_DATE,'YYYYMMDD') AS valueDate, ");
			sqlQuery.append("    TO_CHAR(sectransen0_.TRANS_DATE,'YYYYMMDD') AS processDate, ");
			sqlQuery.append("    sectransen0_.TRANS_REASON AS reasonCode, ");
			sqlQuery.append("    accsinmbr4_.MBR_ACC_NO AS sendAccNo, ");
			sqlQuery.append("    subaccount5_.SUB_ACC_CODE AS sendSubAccNo, ");
			sqlQuery.append("    member10_.MBR_ID AS sendMemberCode, ");
			sqlQuery.append("    sectransen0_.SDR_MBR_TEXT AS sendMemberDesc, ");
			sqlQuery.append("    member6_.MBR_ID AS rcvMemberCode, ");
			sqlQuery.append("    TO_CHAR(sectransen0_.LATEST_DATE,'YYYYMMDD') AS expiryDate, ");
			sqlQuery.append("    sectransen0_.SDR_INV_TEXT AS sendInvsDesc, ");
			sqlQuery.append("    accsinmbr8_.MBR_ACC_NO AS rcvAccNo, ");
			sqlQuery.append("    subaccount9_.SUB_ACC_CODE AS rcvSubAccNo, ");
			sqlQuery.append("    isin11_.ISIN AS isin, ");
			sqlQuery.append("    mic12_.MIC AS mic, ");
			sqlQuery.append("    sectransen0_.TRANS_AMOUNT AS amount, ");
			sqlQuery.append("    CASE WHEN instructio1_.INST_CODE_OID = '");
			sqlQuery.append(instCodeOid);
			sqlQuery.append("' THEN (NVL(sectransen0_.TRANS_AMOUNT,0) - NVL(instructio1_.REMAINDER,0)) ELSE 0 END AS actualAmount, ");
			sqlQuery.append("    sectransen0_.SEC_TRANS_OP_TYPE AS processType, ");
			sqlQuery.append("    sectransen0_.SDR_REF AS sendInvRefNo, ");
			sqlQuery.append("    sectransen0_.PARCALI_TRANS AS partialTrans, ");
			sqlQuery.append("    secadditio7_.ADD_DEF_CODE AS secAddDefCode, ");
			sqlQuery.append("    sectransen0_.RCV_FNAME AS rcvInvsName, ");
			sqlQuery.append("    sectransen0_.RCV_LNAME AS rcvInvsSurname, ");
			sqlQuery.append("    sectransen0_.RCV_TITLE AS rcvInvsTitlle, ");
			sqlQuery.append("    sectransen0_.RCV_REG_NO AS rcvInvsRegNo, ");
			sqlQuery.append("    sectransen0_.EARLIEST_TIME AS earliestExecutionTime, ");
			sqlQuery.append("    sectransen0_.LATEST_TIME AS lastExecutionTime, ");
			sqlQuery.append("    sectransen0_.MBR_PRIORITY AS priority, ");
			sqlQuery.append("    sectransen0_.TRANS_COMMENTS AS refuseReason ");
			sqlQuery.append(" FROM ");
			sqlQuery.append("    (SEC_TRANS_ENTRIES sectransen0_ ");
			sqlQuery.append(" LEFT OUTER JOIN INSTRUCTIONS instructio1_ ON ");
			sqlQuery.append("    instructio1_.MSG_ID_OID = sectransen0_.MSG_ID_OID ");
			sqlQuery.append("    AND instructio1_.MSG_SEQ_NO = sectransen0_.MSG_SEQ_NO) ");
			sqlQuery.append(" CROSS JOIN ISINS_MICS isinsmic2_ ");
			sqlQuery.append(" CROSS JOIN ISINS isin11_ ");
			sqlQuery.append(" CROSS JOIN MICS mic12_ ");
			sqlQuery.append(" CROSS JOIN MESSAGES message3_ ");
			sqlQuery.append(" CROSS JOIN ACCS_IN_MBRS accsinmbr4_ ");
			sqlQuery.append(" CROSS JOIN MEMBERS member10_ ");
			sqlQuery.append(" CROSS JOIN SUB_ACCOUNTS subaccount5_ ");
			sqlQuery.append(" CROSS JOIN MEMBERS member6_ ");
			sqlQuery.append(" CROSS JOIN SEC_ADDITIONAL_DEFS secadditio7_ ");
			sqlQuery.append(" CROSS JOIN ACCS_IN_MBRS accsinmbr8_ ");
			sqlQuery.append(" CROSS JOIN SUB_ACCOUNTS subaccount9_ ");
			sqlQuery.append(" WHERE ");
			sqlQuery.append("    ( sectransen0_.RECORD_STATUS = 'A') ");
			sqlQuery.append("    AND ( isinsmic2_.RECORD_STATUS = 'A') ");
			sqlQuery.append("    AND ( message3_.RECORD_STATUS = 'A') ");
			sqlQuery.append("    AND ( accsinmbr4_.RECORD_STATUS = 'A') ");
			sqlQuery.append("    AND ( subaccount5_.RECORD_STATUS = 'A') ");
			sqlQuery.append("    AND ( member6_.RECORD_STATUS = 'A') ");
			sqlQuery.append("    AND ( secadditio7_.RECORD_STATUS = 'A') ");
			sqlQuery.append("    AND ( accsinmbr8_.RECORD_STATUS = 'A') ");
			sqlQuery.append("    AND ( subaccount9_.RECORD_STATUS = 'A') ");
			sqlQuery.append("    AND isinsmic2_.ISIN_OID = isin11_.objid ");
			sqlQuery.append("    AND isinsmic2_.MIC_OID = mic12_.objid ");
			sqlQuery.append("    AND accsinmbr4_.MBR_ID_OID = member10_.objid ");
			sqlQuery.append("    AND sectransen0_.ISIN_MIC_OID = isinsmic2_.objid ");
			sqlQuery.append("    AND sectransen0_.MSG_ID_OID = message3_.objid ");
			sqlQuery.append("    AND member6_.objid = sectransen0_.RCV_MBR_ID_OID ");
			sqlQuery.append("    AND accsinmbr8_.MBR_ID_OID = member6_.objid ");
			sqlQuery.append("    AND accsinmbr8_.CSD_ACC_ID_OID = sectransen0_.RCV_INV_ACC_ID_OID ");
			sqlQuery.append("    AND sectransen0_.RCV_INV_SUBACC_NO_OID = subaccount9_.objid ");
			sqlQuery.append("    AND sectransen0_.ADD_DEF_CODE_OID = secadditio7_.objid ");
			sqlQuery.append("    AND accsinmbr4_.CSD_ACC_ID_OID = sectransen0_.SDR_INV_ACC_ID_OID ");
			sqlQuery.append("    AND sectransen0_.SDR_INV_SUBACC_NO_OID = subaccount5_.objid ");
			sqlQuery.append("    AND sectransen0_.ORDER_TYPE = 'N' ");
			sqlQuery.append("    AND message3_.MESSAGE_ID = :messageId ");
			sqlQuery.append("    AND sectransen0_.MSG_SEQ_NO = :seqNo ");
			sqlQuery.append("    ORDER BY instructio1_.INST_ID  DESC ");

			@SuppressWarnings("unchecked")
			Query<Object[]> query = session.createSQLQuery(sqlQuery.toString());

			query.setParameter("messageId", spin.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_ID));
			query.setParameter("seqNo", spin.getAsString(KSPParameterConstants.PARAM_KEY_SEQ_NO));

			List<Object[]> listMain = query.list();
			if (listMain.isEmpty())
				throw new KSPException(ErrorConstants.YF92_errorCode, "Kayıt Bulunamadı");

			Object[] rowMain = listMain.get(0);

			spOut.put(KSPParameterConstants.PARAM_KEY_VALUE_DATE, Tools.defaultEmptyIfNull(rowMain[0]));
			spOut.put(KSPParameterConstants.PARAM_KEY_PROCESS_DATE, Tools.defaultEmptyIfNull(rowMain[1]));
			spOut.put(KSPParameterConstants.PARAM_KEY_REASON_CODE, Tools.defaultEmptyIfNull(rowMain[2]));
			spOut.put(KSPParameterConstants.PARAM_KEY_SEND_ACC_NO, Tools.defaultEmptyIfNull(rowMain[3]));
			spOut.put(KSPParameterConstants.PARAM_KEY_SEND_SUB_ACC_NO, Tools.defaultEmptyIfNull(rowMain[4]));
			spOut.put(KSPParameterConstants.PARAM_KEY_SEND_MEMBER_CODE, Tools.defaultEmptyIfNull(rowMain[5]));
			spOut.put(KSPParameterConstants.PARAM_KEY_SEND_MEMBER_DESC, Tools.defaultEmptyIfNull(rowMain[6]));
			spOut.put(KSPParameterConstants.PARAM_KEY_RCV_MEMBER_CODE, Tools.defaultEmptyIfNull(rowMain[7]));
			spOut.put(KSPParameterConstants.PARAM_KEY_EXPIRY_DATE, Tools.defaultEmptyIfNull(rowMain[8]));
			spOut.put(KSPParameterConstants.PARAM_KEY_SEND_INVS_DESC, Tools.defaultEmptyIfNull(rowMain[9]));
			spOut.put(KSPParameterConstants.PARAM_KEY_RCV_ACC_NO, Tools.defaultEmptyIfNull(rowMain[10]));
			spOut.put(KSPParameterConstants.PARAM_KEY_RCV_SUB_ACC_NO, Tools.defaultEmptyIfNull(rowMain[11]));
			spOut.put(KSPParameterConstants.PARAM_KEY_ISIN, Tools.defaultEmptyIfNull(rowMain[12]));
			spOut.put(KSPParameterConstants.PARAM_KEY_MIC, Tools.defaultEmptyIfNull(rowMain[13]));
			spOut.put(KSPParameterConstants.PARAM_KEY_AMOUNT, Tools.defaultEmptyIfNull(rowMain[14]));
			spOut.put(KSPParameterConstants.PARAM_KEY_ACTUAL_AMOUNT, Tools.defaultEmptyIfNull(rowMain[15]));
			spOut.put(KSPParameterConstants.PARAM_KEY_PROCESS_TYPE, Tools.defaultEmptyIfNull(rowMain[16]));
			spOut.put(KSPParameterConstants.PARAM_KEY_SEND_INV_REF_NO, Tools.defaultEmptyIfNull(rowMain[17]));
			spOut.put(KSPParameterConstants.PARAM_KEY_PARTIAL_TRANS, Tools.defaultEmptyIfNull(rowMain[18]));
			spOut.put(KSPParameterConstants.PARAM_KEY_SEC_ADD_DEF_CODE, Tools.defaultEmptyIfNull(rowMain[19]));
			spOut.put(KSPParameterConstants.PARAM_KEY_RCV_INVS_NAME, Tools.defaultEmptyIfNull(rowMain[20]));
			spOut.put(KSPParameterConstants.PARAM_KEY_RCV_INVS_SURNAME, Tools.defaultEmptyIfNull(rowMain[21]));
			spOut.put(KSPParameterConstants.PARAM_KEY_RCV_INVS_TITLE, Tools.defaultEmptyIfNull(rowMain[22]));
			spOut.put(KSPParameterConstants.PARAM_KEY_RCV_INVS_REG_NO, Tools.defaultEmptyIfNull(rowMain[23]));
			spOut.put(KSPParameterConstants.PARAM_KEY_EARLIEST_EXECUTION_TIME, Tools.defaultEmptyIfNull(rowMain[24]));
			spOut.put(KSPParameterConstants.PARAM_KEY_LAST_EXECUTION_TIME, Tools.defaultEmptyIfNull(rowMain[25]));
			spOut.put(KSPParameterConstants.PARAM_KEY_PRIORITY, Tools.defaultEmptyIfNull(rowMain[26]));
			spOut.put(KSPParameterConstants.PARAM_KEY_REFUSE_REASON, Tools.defaultEmptyIfNull(rowMain[27]));

			sqlQuery.setLength(0);
			sqlQuery.append("SELECT ");
			sqlQuery.append("    sc.SDR_INVS_TAX_NO AS sendInvsTaxNo, ");
			sqlQuery.append("    sc.PURCHASING_COST AS purchasingCost, ");
			sqlQuery.append("   TO_CHAR(sc.PURCHASING_DATE,'YYYYMMDD') AS purchasingDate, ");
			sqlQuery.append("    sc.TAX_RATE AS taxRate ");
			sqlQuery.append(" FROM ");
			sqlQuery.append("    FAZ1ADM2.MSG_ORDER_TAX_INFOS sc, ");
			sqlQuery.append("    FAZ1ADM2.MESSAGES m ");
			sqlQuery.append(" WHERE ");
			sqlQuery.append("    sc.MSG_ID_OID = m.OBJID ");
			sqlQuery.append("    AND m.RECORD_STATUS = 'A' ");
			sqlQuery.append("    AND sc.RECORD_STATUS = 'A' ");
			sqlQuery.append("    AND m.MESSAGE_ID = :messageId ");
			sqlQuery.append("    AND sc.MSG_SEQ_NO = :seqNo ");

			query = session.createSQLQuery(sqlQuery.toString());
			query.setParameter("messageId", spin.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_ID));
			query.setParameter("seqNo", spin.getAsString(KSPParameterConstants.PARAM_KEY_SEQ_NO));

			List<Object[]> listDetail = query.list();

			Object[] rowDetail = null;
			if (!listDetail.isEmpty())
				rowDetail = listDetail.get(0);

			spOut.put(KSPParameterConstants.PARAM_KEY_SEND_INVS_TAX_NO,
							rowDetail == null ? "" : Tools.defaultEmptyIfNull(rowDetail[0]));
			spOut.put(KSPParameterConstants.PARAM_KEY_PURCHASING_COST,
							rowDetail == null ? "" : Tools.defaultEmptyIfNull(rowDetail[1]));
			spOut.put(KSPParameterConstants.PARAM_KEY_PURCHASING_DATE,
							rowDetail == null ? "" : Tools.defaultEmptyIfNull(rowDetail[2]));
			spOut.put(KSPParameterConstants.PARAM_KEY_TAX_RATE,
							rowDetail == null ? "" : Tools.defaultEmptyIfNull(rowDetail[3]));

		} catch (Exception e) {

			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	private void checkAuthorizationForTransferDetailStatuses(String senderMember, String messageId, String seqNo)
					throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT ");
			sqlQuery.append(" (SELECT MBR_ID FROM FAZ1ADM2.MEMBERS m2  WHERE m2.OBJID =m.SDR_MBR_ID_OID) AS MSG_SDR_MBR , ");
			sqlQuery.append(" (SELECT MBR_ID FROM FAZ1ADM2.MEMBERS m2 WHERE m2.OBJID=ste.SDR_MBR_ID_OID) AS KT_SDR_MBR , ");
			sqlQuery.append(" (SELECT MBR_ID FROM FAZ1ADM2.MEMBERS m2 WHERE m2.OBJID=ste.RCV_MBR_ID_OID) AS KT_RCV_MBR  ");
			sqlQuery.append(" FROM ");
			sqlQuery.append(" FAZ1ADM2.MESSAGES m, ");
			sqlQuery.append(" FAZ1ADM2.SEC_TRANS_ENTRIES ste ");
			sqlQuery.append(" WHERE ");
			sqlQuery.append(" m.OBJID = ste.MSG_ID_OID ");
			sqlQuery.append(" AND m.RECORD_STATUS = 'A' ");
			sqlQuery.append(" AND ste.RECORD_STATUS = 'A' ");
			sqlQuery.append(" AND m.MESSAGE_ID = :messageId");
			sqlQuery.append(" AND ste.MSG_SEQ_NO =:seqNo");

			Query<Object[]> query = session.createSQLQuery(sqlQuery.toString());

			query.setParameter("messageId", messageId);
			query.setParameter("seqNo", seqNo);;

			List<Object[]> list = query.list();
			if (list.isEmpty())
				throw new KSPException(ErrorConstants.KT162_errorCode,
								"Gönderilen üye koduna ait messageId bilgisi bulunamamıştır.");

			List<String> memberList = new ArrayList<>(Arrays.asList(list.get(0)[0].toString(),
							list.get(0)[1].toString(), list.get(0)[2].toString()));

			if (!memberList.contains(senderMember))
				throw new KSPException(ErrorConstants.KT162_errorCode,
								"Gönderilen üye koduna ait messageId bilgisi bulunamamıştır.");
		} catch (Exception e) {

			ExceptionHandler.throwException(e);
		}
	}
}
