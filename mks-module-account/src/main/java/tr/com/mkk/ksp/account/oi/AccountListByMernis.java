package tr.com.mkk.ksp.account.oi;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IDENTITY_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_DESC;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class AccountListByMernis {

	@MksService(serviceName = MksServiceEnum.ACCOUNT_LIST_BY_MERNIS)
	public SP accountListByMernis(SP spin) throws KSPException {
		SP spout = new SP();
		ResultSet result = null;
		PreparedStatement pstat = null;
		Connection conn = null;

		try {

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstat = conn.prepareStatement(getAccountListByMernisSQL());

			pstat.setString(1, spin.getAsStringNotFound(PARAM_KEY_IDENTITY_NUMBER));

			result = pstat.executeQuery();

			int i = 0;
			while (result.next()) {
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID, result.getString(PARAM_KEY_MBR_ID));
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ACC_NO, result.getString(PARAM_KEY_MBR_ACC_NO));
				i++;
			}
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "AccountListByMernis ERROR: " + new KSPException(e).getCode()
					+ " RETURN_DESC: " + new KSPException(e).getMessage());
			spout.put(PARAM_KEY_RETURN_CODE, new KSPException(e).getCode());
			spout.put(PARAM_KEY_RETURN_DESC, e.getMessage());
		} finally {
			JdbcUtil.closeAll(conn, pstat, result);
		}
		return spout;
	}

	public static String getAccountListByMernisSQL() {

		StringBuilder sb = new StringBuilder("");

		sb.append("SELECT ");
		sb.append("DISTINCT m.MBR_ID ,");
		sb.append("aim.MBR_ACC_NO ");
		sb.append("FROM ");
		sb.append("ACCOUNT_IDENTITIES ai, ");
		sb.append("ACCS_IN_MBRS aim, ");
		sb.append("ACCOUNTS a, ");
		sb.append("MEMBERS m, ");
		sb.append("INVESTORS i ");
		sb.append("WHERE ");
		sb.append("ai.RECORD_STATUS = 'A' ");
		sb.append("AND m.RECORD_STATUS = 'A' ");
		sb.append("AND i.RECORD_STATUS = 'A' ");
		sb.append("AND aim.RECORD_STATUS = 'A' ");
		sb.append("AND ai.REGISTRY_NO_OID = i.OBJID ");
		sb.append("AND m.OBJID = aim.MBR_ID_OID ");
		sb.append("AND ai.CSD_ACC_ID_OID = aim.CSD_ACC_ID_OID ");
		sb.append("AND aim.CSD_ACC_ID_OID = a.OBJID ");
		sb.append("AND a.ACC_BANNED_STAT = 'N' ");
		sb.append("AND a.ACC_OP_STAT = 'A' ");
		sb.append("AND a.JOINT_ACC = 'I' ");
		sb.append("AND i.MERNIS =: identityNumber ");
		sb.append("ORDER BY ");
		sb.append("m.MBR_ID ASC , ");
		sb.append("aim.MBR_ACC_NO ASC");

		return sb.toString();
	}
}
