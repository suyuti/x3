package tr.com.mkk.ksp.instruction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;
import tr.com.mkk.ksp.instruction.orm.Br12Control;

/**
 * @author seren
 */
@Component(name = MksComponent.Instruction)
public class BR12Control {

	public BR12Control() {
	}

	/**
	 * INSTRUCTION_GET_OP_MBR_BALANCES_TOTAL_AMOUNT
	 * 
	 * @param inBag
	 * @return
	 * @throws KSPException
	 * @throws CSException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_GET_OP_MBR_BALANCES_TOTAL_AMOUNT)
	public SP getTotalAmount(SP spIn) throws KSPException {
		SP spOut = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		int i = 0;
		Session session = null;
		Br12Control br12Control = new Br12Control(new MKKDateTime().getDateTime());

		try {
			session = HibernateUtil.getSession();
			String BR12Hint = CacheUtil.getGeneralParamByKeyCode("BR12_SQL_HINT", "").getKeyValue();
			MKKDateTime mkkDate = new MKKDateTime(true);
			mkkDate = MKKDateTimeUtil.addDays(mkkDate, -1);

			StringBuilder expectedIsinsSQL = new StringBuilder("");
			
			String[] exceptedIsinsArray = InstructionUtil.getExceptedIsinsArray();
			
			if(exceptedIsinsArray != null && exceptedIsinsArray.length > 0) {	
				
				StringBuilder inStatement = new StringBuilder("");
				for(int k=0;k<exceptedIsinsArray.length;k++) {
					inStatement.append("?,");
				}						
				expectedIsinsSQL.append(" AND im.RECORD_STATUS = 'A' ");
				expectedIsinsSQL.append(" AND i.RECORD_STATUS = 'A' ");
				expectedIsinsSQL.append(" AND im.ISIN_OID = i.OBJID ");
				expectedIsinsSQL.append(" AND balance.ISIN_MIC_OID = im.objid ");
				expectedIsinsSQL.append(" AND i.ISIN not in ("+StringUtils.removeEnd(inStatement.toString(), ",")+")  ");
			}
			
			
			String sql = "   SELECT " + BR12Hint + " SUM (balance.balance) AS balance " +
					"     FROM accs_in_mbrs accsinmbr, balances balance, members m1, members m2, member_classes mc " +		
						(exceptedIsinsArray != null && exceptedIsinsArray.length > 0 ? " , ISINS i, ISINS_MICS im " : "") +
					"    WHERE accsinmbr.record_status = 'A'    " +
					"      AND m2.record_status = 'A'   " +
					"      AND m1.record_status = 'A'   " +
					"	   AND mc.record_status = 'A'   " +
					"	   AND m1.MBR_CLASS_CODE_OID = mc.objid " +
					"	   AND mc.MBR_CLASS_CODE != 'IH' " +
					"      AND m2.mbr_id = 'TVS'    " +
					"      AND balance.mbr_id_oid = m1.objid    " +
					"      AND accsinmbr.mbr_id_oid = m1.objid  " +
					"      AND m1.op_mbr_id_oid = m2.objid  " +
					"      AND (balance.csd_acc_id_oid = accsinmbr.csd_acc_id_oid)  " +
					"      AND balance.bal_tarih <= TO_DATE (?, 'yyyymmdd')    " +
					"      AND balance.valid_until > TO_DATE (?, 'yyyymmdd')   " +
					expectedIsinsSQL.toString() +
					"      AND (balance.balance > 0)    ";

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sql);

			pstmt.setString(++i, mkkDate.toString());
			pstmt.setString(++i, mkkDate.toString());
			
			if(exceptedIsinsArray != null && exceptedIsinsArray.length > 0) {
				for(String isin : exceptedIsinsArray) {
					pstmt.setString(++i, isin);
				}
			}
			

			result = pstmt.executeQuery();
			while (result.next())
				spOut.put("TOTAL_AMOUNT", result.getString(1));

			br12Control.setBatchEndDate(new MKKDateTime().getDateTime());
			br12Control.setTotalAmount(spOut.get("TOTAL_AMOUNT").toBigDecimal());
			session.save(br12Control);
			session.flush();

			spIn.put(KSPConstants.JOB_QUERY_SIZE, 1);

		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);

		}

		return spOut;
	}

}