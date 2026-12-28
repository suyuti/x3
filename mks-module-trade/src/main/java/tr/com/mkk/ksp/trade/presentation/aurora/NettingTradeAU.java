
package tr.com.mkk.ksp.trade.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.trade.AS116;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;

public class NettingTradeAU extends AuroraScreenUI implements KSPConstants {

	@AuroraService(serviceName = AuroraServiceEnum.NETTING_TRADE_GET_INV_SETTLEMENT_DC, messagePurpose = AuroraPurposeEnum.PURPOSE_NETTING_TRADE_GET_INV_SETTLEMENT_DC)
 public static CSBag getInvSettlementDc(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		String mbrIdOid = "";
		String isinMicOid = "";
		String mbrId = "";
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		Member mbr = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String settlementDate = inBag.get("SETTLEMENT_DATE").toString();
			String opDate = inBag.get("OP_DATE").toString();
			String processType = inBag.get("PROCESS_TYPE").toString();
			String netFlag = inBag.get("NET_FLAG").toString();
			String ccpFlag = inBag.get("CCP_FLAG").toString();
			String settlementType = inBag.get("SETTLEMENT_TYPE").toString();
			String memberId = inBag.get("MBR_ID").toString();
			String isin = inBag.get("ISIN").toString();
			boolean read = inBag.get("READ").toBoolean();
			String recordStatus = inBag.get("RECORD_STATUS").toString();

			if ((StringUtils.isEmpty(settlementDate) && StringUtils.isEmpty(opDate)) && StringUtils.isEmpty(processType))
				ExceptionHandler.throwCSException("Takas veya İşlem Tarihi  ve işlem tipi dolu olmalıdır.");
			HashMap<String, String> cacheAKHavuz = new HashMap<>();
			HashMap<String, String> cacheHatasizAK = TradeUtil.getHatasizAK();
			HashMap<String, String> cacheTavbPreferences = TradeUtil.getTAVBPreferences();
			if (SETTLEMENT_TYPE_NET.equals(settlementType) || SETTLEMENT_TYPE_BRUT.equals(settlementType))
				if (StringUtils.equals(ccpFlag, TradeConstants.CCP))
					cacheAKHavuz = TradeUtil.getAKHavuz(AK_TAKAS_HAVUZ_HESABI);
				else
					cacheAKHavuz = TradeUtil.getAKHavuz(AK_NCCP_TAKAS_HAVUZ_HESABI);
			else if (SETTLEMENT_TYPE_REPO.equals(settlementType))
				cacheAKHavuz = TradeUtil.getAKHavuz(REPO_AK_TAKAS_HAVUZ_HESABI);

			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append(" select invSettDc.isin_Mic_Oid , invSettDc.ii_Mbr_Id_Oid , invSettDc.ccp_Flag , to_char(invSettDc.settlement_Date,'YYYYMMDD') as settlement_Date ");
			sqlStr.append(" from inv_settlement_dc invSettDc, Messages  msg, Msg_Functions msgFunc");
			sqlStr.append(" where invSettDc.op_stat = ? ");
			sqlStr.append(" and invSettDc.msg_Id_Oid = msg.objid  ");
			sqlStr.append(" and msg.msg_Function_Oid = msgFunc.objid  ");
			if (StringUtils.isNotEmpty(opDate))
				sqlStr.append(" and  invSettDc.op_date = to_date(?,'YYYYMMDD')   ");
			if (StringUtils.isNotEmpty(settlementType))
				sqlStr.append(" and invSettDc.settlement_type = ?  ");
			if (StringUtils.isNotEmpty(processType))
				sqlStr.append(" and msgFunc.msg_Function = ? ");
			if (StringUtils.isNotEmpty(netFlag))
				sqlStr.append(" and invSettDc.netting_Flag = ? ");
			if (StringUtils.isNotEmpty(ccpFlag))
				sqlStr.append(" and invSettDc.ccp_Flag = ? ");

			if (StringUtils.isNotEmpty(settlementDate))
				sqlStr.append(" and invSettDc.settlement_Date = to_date(?,'YYYYMMDD')  ");

			if (StringUtils.isNotEmpty(memberId))
				sqlStr.append(" and invSettDc.ii_Mbr_Id_Oid = ?  ");

			if (StringUtils.isNotEmpty(isin))
				sqlStr.append("  and invSettDc.isin_Mic_Oid = ?  ");

			if (StringUtils.equals(KSPConstants.STATUS_ACTIVE, recordStatus) || StringUtils.equals(KSPConstants.STATUS_DELETED, recordStatus))
				sqlStr.append("  and invSettDc.record_status = ?  ");
			else
				sqlStr.append("  and invSettDc.record_status in('A','D')  ");

			sqlStr.append("   GROUP BY invSettDc.isin_Mic_Oid, invSettDc.ii_Mbr_Id_Oid, invSettDc.ccp_Flag, invSettDc.settlement_Date ");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlStr.toString());
			int i = 0;
			pstmt.setString(++i, KSPConstants.ACTIVE);
			if (StringUtils.isNotEmpty(opDate))
				pstmt.setString(++i, opDate);

			if (StringUtils.isNotEmpty(settlementType))
				pstmt.setString(++i, settlementType);

			if (StringUtils.isNotEmpty(processType))
				pstmt.setString(++i, processType);

			if (StringUtils.isNotEmpty(netFlag))
				pstmt.setString(++i, netFlag);

			if (StringUtils.isNotEmpty(ccpFlag))
				pstmt.setString(++i, ccpFlag);

			if (StringUtils.isNotEmpty(settlementDate))
				pstmt.setString(++i, settlementDate);

			if (StringUtils.isNotEmpty(memberId))
				pstmt.setString(++i, TradeUtil.getMemberOid(memberId));

			if (StringUtils.isNotEmpty(isin))
				pstmt.setString(++i, TradeUtil.getIsinMicOid(isin, KSPConstants.MICS_XIST));

			if (StringUtils.equals(KSPConstants.STATUS_ACTIVE, recordStatus) || StringUtils.equals(KSPConstants.STATUS_DELETED, recordStatus))
				pstmt.setString(++i, recordStatus);

			result = pstmt.executeQuery();
			int index = 0;

			while (result.next()) {
				isinMicOid = result.getString("isin_Mic_Oid");
				mbrIdOid = result.getString("ii_Mbr_Id_Oid");
				ccpFlag = result.getString("ccp_Flag");

				mbr = (Member) CacheHelper.getCacheByOid(mbrIdOid, Member.class);
				mbrId = mbr.getMbrId();
				IsinsMic im = session.get(IsinsMic.class, isinMicOid);

				outBag.put("TABLE", index, "ISIN_MIC_OID", im.getObjid());
				outBag.put("TABLE", index, "MEMBER_OID", mbrIdOid);
				outBag.put("TABLE", index, "CCP_FLAG", ccpFlag);
				outBag.put("TABLE", index, "SETTLEMENT_TYPE", settlementType);
				outBag.put("TABLE", index, "SETTLEMENT_DATE", result.getString("settlement_Date"));
				outBag.put("TABLE", index, "intInstCode", mbr.getMbrId());
				outBag.put("TABLE", index, "MSG_SEQ_NO", index);
				outBag.put("TABLE", index, "ISIN", im.getIsin().getIsin());
				outBag.put("TABLE", index, "NET_FLAG", netFlag);
				outBag.put("TABLE", index, "READ", read);
				outBag.put("TABLE", index, "OP_DATE", opDate);

				if (cacheAKHavuz.containsKey(mbrId))
					outBag.put("TABLE", index, "II_POOL_ACCOUNT", (String) cacheAKHavuz.get(mbrId));
				else
					outBag.put("TABLE", index, "II_POOL_ACCOUNT", "");

				if (cacheHatasizAK.containsKey(mbrId)) {
					outBag.put("TABLE", index, "AK_PORTFOY", (String) cacheHatasizAK.get(mbrId));
					outBag.put("TABLE", index, "AK_PORTFOY_STAT", true);
				}
				else {
					outBag.put("TABLE", index, "AK_PORTFOY", "");
					outBag.put("TABLE", index, "AK_PORTFOY_STAT", false);
				}

				if (cacheTavbPreferences.containsKey(mbrId))
					outBag.put("TABLE", index, "TAVB_PREF", (String) cacheTavbPreferences.get(mbrId));
				else
					outBag.put("TABLE", index, "TAVB_PREF", TradeConstants.MBR_TAVB_PREFERENCE_1);
				index++;
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.closeAll(conn, pstmt, result);
		}
		return outBag;

	}

	@AuroraService(serviceName = AuroraServiceEnum.EXECUTE_NETTING_PROCESS)
 public static CSBag executeNettingProcess(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		SP spMs10 = null;
		SP inSP = new SP();
		String settlementType = "";
		boolean checkedRecordExists = false;
		try {
			spMs10 = createMessage(inBag, KSPConstants.ALIM_SATIM, TradeConstants.PURPOSE_SEND_SETTL_INFO_MKK_NETTING_OPERATION);
			inSP.putAll(spMs10);
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECT").toString().equals("1")) {
					settlementType = inBag.get("TABLE", i, "SETTLEMENT_TYPE").toString();
					inSP.putAll(AS116.getParams(settlementType, inSP));
					inSP.put("ISIN_MIC_OID", inBag.get("TABLE", i, "ISIN_MIC_OID").toString());
					inSP.put("MEMBER_OID", inBag.get("TABLE", i, "MEMBER_OID").toString());
					inSP.put("CCP_FLAG", inBag.get("TABLE", i, "CCP_FLAG").toString());
					inSP.put("SETTLEMENT_TYPE", inBag.get("TABLE", i, "SETTLEMENT_TYPE").toString());
					inSP.put("intInstCode", inBag.get("TABLE", i, "intInstCode").toString());
					inSP.put("II_POOL_ACCOUNT", inBag.get("TABLE", i, "II_POOL_ACCOUNT").toString());
					inSP.put("AK_PORTFOY", inBag.get("TABLE", i, "AK_PORTFOY").toString());
					inSP.put("AK_PORTFOY_STAT", inBag.get("TABLE", i, "AK_PORTFOY_STAT").toString());
					inSP.put("TAVB_PREF", inBag.get("TABLE", i, "TAVB_PREF").toString());
					inSP.put("SETTLEMENT_DATE", inBag.get("TABLE", i, "SETTLEMENT_DATE").toString());
					inSP.put("MSG_SEQ_NO", inBag.get("TABLE", i, "MSG_SEQ_NO").toString());
					inSP.put("FROM_SCREEN", true);
					inSP.setServiceName(MksServiceEnum.AS_AS116_NETTING_PROCESS);
					ServiceExecuter.executeInNewTx(inSP);
					checkedRecordExists = true;
				}
			}
			if (!checkedRecordExists)
				ExceptionHandler.throwCSException("İşleme devam edebilmek için lütfen kayıt seçiniz.");
		}
		catch (Exception e) {
			handleException(e);
		}
		
		if(spMs10 != null)
			outBag.put("CORE_MESSAGE","Mesajınız " + spMs10.getAsString("MESSAGE_ID") + " Referans Numarasi ile paketler calistirilmak uzere kuyruga eklenmistir.");
		else
			outBag.put("CORE_MESSAGE", "Mesajiniz paketler calisitirilmak uzere kuyruga eklenmistir. Referans alinamamistir.");
		
		outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);	
		
		return outBag;
	}
}