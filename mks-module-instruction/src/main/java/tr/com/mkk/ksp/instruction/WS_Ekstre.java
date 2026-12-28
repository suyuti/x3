/*
 * Created on 30.Haz.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Java class to produce the report WS_Ekstre.
 * 
 * @author osari
 *
 */
@Component(name = MksComponent.Instruction)
public class WS_Ekstre {

	@MksService(serviceName = MksServiceEnum.INSTRUCTION_WEB_EKSTRE_RETURN_INVESTOR_ACCOUNT)
	public SP returnInvAcc(SP spin) throws Exception {

		SP spout = new SP();
		String sqlStr = "";

		String sicilNo = "";
		String adSoyadUnvan = "";
		StringBuilder ortaklar = new StringBuilder("");

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;

		String CSD_ACC_ID_OID = spin.getAsString("CSD_ACC_ID_OID");
		String REGISTRY_NO = spin.getAsString("REGISTRY_NO");

		sqlStr = "SELECT INVS.REGISTRY_NO SICIL_NO," +
				"TRIM(INVS.FIRST_NAME||' '||" +
				"     INVS.LAST_NAME||' '||" +
				"     INVS.TITLE) AD_SOYAD_UNVAN " +
				"FROM " +
				"INVESTORS INVS,ACCOUNT_IDENTITIES AI " +
				"WHERE " +
				"    INVS.RECORD_STATUS='A' " +
				"AND AI.RECORD_STATUS='A' " +
				"AND AI.REGISTRY_NO_OID=INVS.OBJID " +
				"AND AI.CSD_ACC_ID_OID = ? ";

		if (!REGISTRY_NO.equals("")) {
			sqlStr = sqlStr + "AND INVS.REGISTRY_NO != ? ";
		}
		sqlStr = sqlStr + "ORDER BY INVS.REGISTRY_NO ";

		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stmt = conn.prepareStatement(sqlStr);
			stmt.setString(1, CSD_ACC_ID_OID);
			if (!REGISTRY_NO.equals("")) {
				stmt.setString(2, REGISTRY_NO);
			}
			result = stmt.executeQuery();
			int sicilSayisi = 0;
			while (result.next()) {
				if (REGISTRY_NO.equals("")) {
					if (sicilSayisi == 0) {
						sicilNo = result.getString("SICIL_NO");
						adSoyadUnvan = result.getString("AD_SOYAD_UNVAN");
					}
					else {
						if (sicilSayisi > 1) {
							ortaklar.append(" , " + result.getString("SICIL_NO") + " - " + result.getString("AD_SOYAD_UNVAN"));
						}
						else
							ortaklar.append(result.getString("SICIL_NO") + " - " + result.getString("AD_SOYAD_UNVAN"));
					}
				}
				else {
					if (sicilSayisi > 0) {
						ortaklar.append(" , " + result.getString("SICIL_NO") + " - " + result.getString("AD_SOYAD_UNVAN"));
					}
					else
						ortaklar.append(result.getString("SICIL_NO") + " - " + result.getString("AD_SOYAD_UNVAN"));
				}
				sicilSayisi++;
			}

			spout.put("SICIL_NO", sicilNo);
			spout.put("AD_SOYAD_UNVAN", adSoyadUnvan);
			spout.put("ORTAKLAR", ortaklar.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.INSTRUCTION_WEB_EKSTRE_RETURN_INVESTOR)
	public SP returnInv(SP spin) throws Exception {

		SP spout = new SP();
		String sqlStr = "";

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;

		sqlStr = "SELECT INVS.REGISTRY_NO SICIL_NO," +
				"TRIM(INVS.FIRST_NAME||' '||" +
				" INVS.LAST_NAME||' '||" +
				" INVS.TITLE) AD_SOYAD_UNVAN " +
				"FROM " +
				"INVESTORS INVS " +
				"WHERE " +
				"    INVS.RECORD_STATUS='A' " +
				"AND INVS.REGISTRY_NO = ? ";

		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stmt = conn.prepareStatement(sqlStr);
			stmt.setString(1, spin.getAsString("REGISTERY_NO"));
			result = stmt.executeQuery();
			while (result.next()) {
				spout.put("SICIL_NO", result.getString("SICIL_NO"));
				spout.put("AD_SOYAD_UNVAN", result.getString("AD_SOYAD_UNVAN"));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.INSTRUCTION_WEB_EKSTRE_RETURN_ACCOUNT)
	public SP returnAcc(SP spin) throws Exception {

		SP spout = new SP();
		String sqlStr = "";

		String CSD_ACC_ID_OID = spin.getAsString("CSD_ACC_ID_OID");

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;

		sqlStr = "SELECT DECODE(ACCS.JOINT_ACC,'I','TEKİL','J','ORTAK') HESABIN_NITELIGI, " +
				"       DECODE(ACCS.ACC_OP_STAT,'A','AKTİF','P','PASİF','S','ÜYEDE GEÇİCİ İŞLEM YAPAMAZ') HESABIN_DURUMU, " +
				"       COUNT(AI.OBJID) ORTAK_SAYISI " +
				"FROM " +
				"ACCOUNTS ACCS,ACCOUNT_IDENTITIES AI " +
				"WHERE " +
				"    ACCS.RECORD_STATUS='A' " +
				"AND AI.RECORD_STATUS='A' " +
				"AND ACCS.OBJID=AI.CSD_ACC_ID_OID " +
				"AND AI.CSD_ACC_ID_OID = ? " +
				"GROUP BY ACCS.JOINT_ACC,ACCS.ACC_OP_STAT ";

		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stmt = conn.prepareStatement(sqlStr);
			stmt.setString(1, CSD_ACC_ID_OID);
			result = stmt.executeQuery();
			while (result.next()) {
				spout.put("HESABIN_NITELIGI", result.getString("HESABIN_NITELIGI"));
				spout.put("HESABIN_DURUMU", result.getString("HESABIN_DURUMU"));
				spout.put("ORTAK_SAYISI", result.getString("ORTAK_SAYISI"));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		return spout;

	}
}