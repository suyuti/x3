package tr.com.mkk.ksp.collateral.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALT_ART_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_COMMENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_ENTRY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_OWNER_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_OWNER_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_OWNER_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_RCV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_RCV_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_RCV_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_SDR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_SDR_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_SDR_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_TRANSACTIONS_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_USER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_TYPE2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TODAY;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.utility.mks.constants.PaginationConstants;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

/**
 * @author scelik
 */
public class RT82AU extends AuroraScreenUI {

	// MKK_RT82_PROCESS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT82_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spIn = new SP();
		SP spRetMsg;
		String plType = inBag.get(PARAM_KEY_PL_TYPE).toString();
		String opStat = inBag.get(PARAM_KEY_OP_STAT).toString();
		String purpose = "";

		try {

			if (plType.equals(CollateralConstants.RT_GIRIS)) {

				if (opStat.equals(CollateralConstants.GIRIS)) {
					purpose = CollateralConstants.PURPOSE_RT76_ALT_ART_REHIN_ONAY;
				}
				else if (opStat.equals(CollateralConstants.ONAY)) {
					purpose = CollateralConstants.PURPOSE_RT76_ALT_ART_REHIN_KABUL_GIRIS;
				}
				else if (opStat.equals(CollateralConstants.ILK_KABUL)) {
					purpose = CollateralConstants.PURPOSE_RT76_ALT_ART_REHIN_KABUL_ONAY;
				}

			}
			else if (plType.equals(CollateralConstants.RT_CIKIS)) {

				if (opStat.equals(CollateralConstants.GIRIS)) {
					purpose = CollateralConstants.PURPOSE_RT80_ALT_ART_REHIN_CIKIS_ONAY;
				}
				else if (opStat.equals(CollateralConstants.ONAY)) {
					purpose = CollateralConstants.PURPOSE_RT80_ALT_ART_REHIN_CIKIS_KABUL_GIRIS;
				}
				else if (opStat.equals(CollateralConstants.ILK_KABUL)) {
					purpose = CollateralConstants.PURPOSE_RT80_ALT_ART_REHIN_CIKIS_KABUL_ONAY;
				}
			}
			int typeCount = inBag.getSize(PARAM_KEY_LIST);
			boolean selected = false;
			for (int i = 0; i < typeCount; i++) {
				if (inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_CHECK).toString().equals("1")) {
					selected = true;
					break;
				}
			}
			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			spRetMsg = createMessage(inBag, KSPConstants.REHIN_TEMINAT, purpose);

			spIn.putAll(spRetMsg);

			for (int i = 0; i < inBag.getSize(PARAM_KEY_LIST); i++) {
				if (inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_CHECK).toString().equals("1")) {
					spIn.put(PARAM_KEY_PL_SDR_MBR_ID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_PL_SDR_MBR_ID).toString());
					spIn.put(PARAM_KEY_PL_SDR_ACC_NO, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_PL_SDR_ACC_NO).toString());
					spIn.put(PARAM_KEY_PL_SDR_SUB_ACC_NO, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_PL_SDR_SUB_ACC_NO).toString());
					spIn.put(PARAM_KEY_PL_RCV_MBR_ID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_PL_RCV_MBR_ID).toString());
					spIn.put(PARAM_KEY_PL_RCV_ACC_NO, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_PL_RCV_ACC_NO).toString());
					spIn.put(PARAM_KEY_PL_RCV_SUB_ACC_NO, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_PL_RCV_SUB_ACC_NO).toString());
					spIn.put(PARAM_KEY_VALOR_DATE, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_VALOR_DATE).toString());
					spIn.put(PARAM_KEY_ADD_DEF_CODE, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE).toString());
					spIn.put(PARAM_KEY_MIC, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_MIC).toString());
					spIn.put(PARAM_KEY_ISIN, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_ISIN).toString());

					CollateralUtil.validate(spIn);

					CollateralUtil.checkUserAndAddDefCodeIsKF(spRetMsg.getAsString(PARAM_KEY_SENDER_USER_OID), inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE).toString());

					spIn.put(PARAM_KEY_PL_TYPE, inBag.get(PARAM_KEY_PL_TYPE).toString());
					spIn.put(PARAM_KEY_OP_STAT, inBag.get(PARAM_KEY_OP_STAT).toString());
					spIn.put(PARAM_KEY_ALT_ART_FLAG, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_ALT_ART_FLAG).toString());
					spIn.put(PARAM_KEY_REF_NO, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_REF_NO).toString());
					spIn.put(PARAM_KEY_PL_REASON, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_PL_REASON).toString());
					spIn.put(PARAM_KEY_MSG_DATE, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_MSG_DATE).toString());
					spIn.put(PARAM_KEY_PL_OWNER_MBR_ID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_PL_OWNER_MBR_ID).toString());
					spIn.put(PARAM_KEY_PL_OWNER_ACC_NO, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_PL_OWNER_ACC_NO).toString());
					spIn.put(PARAM_KEY_PL_OWNER_SUB_ACC_NO, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_PL_OWNER_SUB_ACC_NO).toString());
					spIn.put(PARAM_KEY_ADD_DEF_CODE, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE).toString());
					spIn.put(PARAM_KEY_PL_BALANCE, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_PL_BALANCE).toString());
					spIn.put(PARAM_KEY_PL_AMOUNT, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_PL_AMOUNT).toString());
					spIn.put(PARAM_KEY_PL_COMMENT, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_PL_COMMENT).toString());
					spIn.put(PARAM_KEY_PL_TRANSACTIONS_OID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_PL_TRANSACTIONS_OID).toString());
					spIn.put(PARAM_KEY_PL_ENTRY_OID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_PL_ENTRY_OID).toString());
					spIn.put(PARAM_KEY_MSG_SEQ_NO, i + 1);

					if (!"".equals(purpose)) {

						if (plType.equals(CollateralConstants.RT_GIRIS)) {

							if (opStat.equals(CollateralConstants.GIRIS)) {
								spIn.setServiceName(MksServiceEnum.RT76_ALT_ART_REHIN_ONAY);
							}
							else if (opStat.equals(CollateralConstants.ONAY)) {
								spIn.setServiceName(MksServiceEnum.RT76_ALT_ART_REHIN_KABUL_GIRIS);
							}
							else if (opStat.equals(CollateralConstants.ILK_KABUL)) {
								spIn.setServiceName(MksServiceEnum.RT76_ALT_ART_REHIN_KABUL_ONAY);
							}

						}
						else if (plType.equals(CollateralConstants.RT_CIKIS)) {

							if (opStat.equals(CollateralConstants.GIRIS)) {
								spIn.setServiceName(MksServiceEnum.RT80_ALT_ART_REHIN_CIKIS_ONAY);
							}
							else if (opStat.equals(CollateralConstants.ONAY)) {
								spIn.setServiceName(MksServiceEnum.RT80_ALT_ART_REHIN_CIKIS_KABUL_GIRIS);
							}
							else if (opStat.equals(CollateralConstants.ILK_KABUL)) {
								spIn.setServiceName(MksServiceEnum.RT80_ALT_ART_REHIN_CIKIS_KABUL_ONAY);
							}
						}
						ServiceExecuter.execute(spIn);
					}
				}
			}
			createScreenMessage(outBag, " Mesajınız " + spRetMsg.getAsString(PARAM_KEY_MESSAGE_ID) + " mesaj numarası ile sistemimize kaydedilmiştir.");

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	// MKK_RT82_GET_ENTRY_LIST
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT82_GET_ENTRY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT82_GET_ENTRY_LIST)
	public static CSBag getEntryList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			String mbrId = inBag.get(PARAM_KEY_MBR_ID).toString();
			String plType = inBag.get(PARAM_KEY_PL_TYPE).toString();
			String opStat = inBag.get(PARAM_KEY_OP_STAT).toString();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pt.altArtFlag, pt.plContractNo, pt.plReason, msg.receivedDate, ");
			queryBuilder.append("       pe.valorDate, mem1.mbrId, aim1.mbrAccNo, sa1.subAccCode, mem2.mbrId, ");
			queryBuilder.append("       aim2.mbrAccNo, sa2.subAccCode, mem3.mbrId, aim3.mbrAccNo, sa3.subAccCode, ");
			queryBuilder.append("       im.mic.mic, im.isin.isin, sad.addDefCode, pe.amount, pe.plComment, pt.objid, pe.objid ");
			queryBuilder.append("  from PlTransaction pt, PlEntry pe, Member mem1, Member mem2, Member mem3, AccsInMbr aim1, AccsInMbr aim2, AccsInMbr aim3,");
			queryBuilder.append("       SubAccount sa1, SubAccount sa2, SubAccount sa3, Message msg, IsinsMic im, SecAdditionalDef sad");
			queryBuilder.append(" where pt.msgIdOid = pe.msgIdOid");
			queryBuilder.append("   and pt.msgIdOid = msg.objid");
			queryBuilder.append("   and pt.plOwnerMbrIdOid = mem1.objid");
			queryBuilder.append("   and pt.plOwnerAccIdOid = aim1.account.objid");
			queryBuilder.append("   and pt.plOwnerSubAccNoOid = sa1.objid");
			queryBuilder.append("   and pt.sdrMbrIdOid = mem2.objid");
			queryBuilder.append("   and pt.sdrAccIdOid = aim2.account.objid");
			queryBuilder.append("   and pt.sdrSubAccNoOid = sa2.objid");
			queryBuilder.append("   and pt.rcvMbrIdOid = mem3.objid");
			queryBuilder.append("   and pt.rcvAccIdOid = aim3.account.objid");
			queryBuilder.append("   and pt.rcvSubAccNoOid = sa3.objid");
			queryBuilder.append("   and pe.isinsMicOid = im.objid");
			queryBuilder.append("   and pe.valorDate = trunc(:today)");
			queryBuilder.append("   and pe.secAdditionalDefOid = sad.objid");

			if (opStat.equals(CollateralConstants.GIRIS))
				queryBuilder.append(" and ((pt.altArtFlag = 'L' and mem2.mbrId =:mbrId) or (pt.altArtFlag = 'R' and mem1.mbrId =:mbrId))");
			if (opStat.equals(CollateralConstants.ONAY) || opStat.equals(CollateralConstants.ILK_KABUL))
				queryBuilder.append(" and ((pt.altArtFlag = 'L' and mem1.mbrId =:mbrId) or (pt.altArtFlag = 'R' and mem2.mbrId =:mbrId))");

			queryBuilder.append("   and pt.opStat =:opStat");
			queryBuilder.append("   and pt.plType =:plType");
			queryBuilder.append("   and pe.plType =:plType2");

			query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_TODAY, new MKKDateTime(true).getTime());
			query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			query.setParameter(QUERY_PARAM_OP_STAT, opStat);
			query.setParameter(QUERY_PARAM_PL_TYPE, plType);
			query.setParameter(QUERY_PARAM_PL_TYPE2, plType);

			int maxRowCount = PaginationConstants.PAGINATION_MAX_ROW_COUNT_DEFAULT_VALUE;
			String maxRowCountStr = CacheUtil.getGeneralParamByKeyCode(CollateralConstants.RT82_MAX_ROW_COUNT, "").getKeyValue();
			if (StringUtils.isNotBlank(maxRowCountStr))
				maxRowCount = Integer.parseInt(maxRowCountStr);

			query.setMaxResults(maxRowCount);

			List<?> list = query.list();
			Object[] obj = null;

			for (int i = 0; i < list.size(); ++i) {
				obj = (Object[]) list.get(i);
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_ALT_ART_FLAG, Tools.defaultEmptyIfNull(obj[0]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_REF_NO, Tools.defaultEmptyIfNull(obj[1]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_PL_REASON, Tools.defaultEmptyIfNull(obj[2]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MSG_DATE, Tools.defaultEmptyIfNull(obj[3]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_VALOR_DATE, Tools.defaultEmptyIfNull(obj[4]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_PL_OWNER_MBR_ID, Tools.defaultEmptyIfNull(obj[5]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_PL_OWNER_ACC_NO, Tools.defaultEmptyIfNull(obj[6]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_PL_OWNER_SUB_ACC_NO, Tools.defaultEmptyIfNull(obj[7]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_PL_SDR_MBR_ID, Tools.defaultEmptyIfNull(obj[8]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_PL_SDR_ACC_NO, Tools.defaultEmptyIfNull(obj[9]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_PL_SDR_SUB_ACC_NO, Tools.defaultEmptyIfNull(obj[10]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_PL_RCV_MBR_ID, Tools.defaultEmptyIfNull(obj[11]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_PL_RCV_ACC_NO, Tools.defaultEmptyIfNull(obj[12]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_PL_RCV_SUB_ACC_NO, Tools.defaultEmptyIfNull(obj[13]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MIC, Tools.defaultEmptyIfNull(obj[14]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_ISIN, Tools.defaultEmptyIfNull(obj[15]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_ADD_DEF_CODE, Tools.defaultEmptyIfNull(obj[16]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_PL_AMOUNT, Tools.defaultEmptyIfNull(obj[17]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_PL_COMMENT, Tools.defaultEmptyIfNull(obj[18]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_PL_TRANSACTIONS_OID, Tools.defaultEmptyIfNull(obj[19]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_PL_ENTRY_OID, Tools.defaultEmptyIfNull(obj[20]));
				outBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_PL_BALANCE, "");
			}

			// Pagination parameters
			setPaginationParams(outBag, CollateralConstants.RT82_PAGE_SIZE, CollateralConstants.RT82_MAX_ROW_COUNT, CollateralConstants.RT82_SELECT_ALL_ALLOWED);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	// MKK_RT82_GET_LIST
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT82_GET_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT82_GET_LIST)
	public static CSBag getList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			String mbrId = inBag.get(PARAM_KEY_MBR_ID).toString();
			String plType = inBag.get(PARAM_KEY_PL_TYPE).toString();
			String opStat = inBag.get(PARAM_KEY_OP_STAT).toString();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pt.altArtFlag, pt.plContractNo, pt.plReason, msg.receivedDate,");
			queryBuilder.append("       pe.valorDate, mem1.mbrId, aim1.mbrAccNo, sa1.subAccCode, mem2.mbrId,");
			queryBuilder.append("       aim2.mbrAccNo, sa2.subAccCode, mem3.mbrId, aim3.mbrAccNo, sa3.subAccCode,");
			queryBuilder.append("       im.mic.mic, im.isin.isin, sad.addDefCode, pe.amount, pe.plComment, pt.objid, pe.objid");
			queryBuilder.append("  from PlTransaction pt, PlEntry pe, Member mem1, Member mem2, Member mem3, AccsInMbr aim1, AccsInMbr aim2, AccsInMbr aim3,");
			queryBuilder.append("       SubAccount sa1, SubAccount sa2, SubAccount sa3, Message msg, IsinsMic im, SecAdditionalDef sad");
			queryBuilder.append(" where pt.msgIdOid = pe.msgIdOid");
			queryBuilder.append("   and pt.msgIdOid = msg.objid");
			queryBuilder.append("   and pt.plOwnerMbrIdOid = mem1.objid");
			queryBuilder.append("   and pt.plOwnerAccIdOid = aim1.account.objid");
			queryBuilder.append("   and pt.plOwnerSubAccNoOid = sa1.objid");
			queryBuilder.append("   and pt.sdrMbrIdOid = mem2.objid");
			queryBuilder.append("   and pt.sdrAccIdOid = aim2.account.objid");
			queryBuilder.append("   and pt.sdrSubAccNoOid = sa2.objid");
			queryBuilder.append("   and pt.rcvMbrIdOid = mem3.objid");
			queryBuilder.append("   and pt.rcvAccIdOid = aim3.account.objid");
			queryBuilder.append("   and pt.rcvSubAccNoOid = sa3.objid");
			queryBuilder.append("   and pe.isinsMicOid = im.objid");
			queryBuilder.append("   and pe.secAdditionalDefOid = sad.objid");

			if (opStat.equals(CollateralConstants.KABUL_ONAY))
				queryBuilder.append(" and ((pt.altArtFlag = 'L' and mem3.mbrId =:mbrId) or (pt.altArtFlag = 'R' and mem2.mbrId =:mbrId))");
			if (opStat.equals(CollateralConstants.GIRIS))
				queryBuilder.append(" and ((pt.altArtFlag = 'L' and mem1.mbrId =:mbrId) or (pt.altArtFlag = 'R' and mem2.mbrId =:mbrId))");
			if (opStat.equals(CollateralConstants.ONAY) || opStat.equals(CollateralConstants.ILK_KABUL))
				queryBuilder.append(" and ((pt.altArtFlag = 'L' and mem1.mbrId =:mbrId) or (pt.altArtFlag = 'R' and mem1.mbrId =:mbrId))");

			queryBuilder.append("   and pt.opStat =:opStat");
			queryBuilder.append("   and pt.plType =:plType");
			queryBuilder.append("   and pe.plType =:plType2");

			query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			query.setParameter(QUERY_PARAM_OP_STAT, opStat);
			query.setParameter(QUERY_PARAM_PL_TYPE, plType);
			query.setParameter(QUERY_PARAM_PL_TYPE2, plType);

			List<?> list = query.list();

			Object[] obj = null;
			for (int i = 0; i < list.size(); ++i) {
				obj = (Object[]) list.get(i);
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_ALT_ART_FLAG, Tools.defaultEmptyIfNull(obj[0]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_REF_NO, Tools.defaultEmptyIfNull(obj[1]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_REASON, Tools.defaultEmptyIfNull(obj[2]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_MSG_DATE, Tools.defaultEmptyIfNull(obj[3]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_VALOR_DATE, Tools.defaultEmptyIfNull(obj[4]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_OWNER_MBR_ID, Tools.defaultEmptyIfNull(obj[5]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_OWNER_ACC_NO, Tools.defaultEmptyIfNull(obj[6]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_OWNER_SUB_ACC_NO, Tools.defaultEmptyIfNull(obj[7]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_SDR_MBR_ID, Tools.defaultEmptyIfNull(obj[8]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_SDR_ACC_NO, Tools.defaultEmptyIfNull(obj[9]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_SDR_SUB_ACC_NO, Tools.defaultEmptyIfNull(obj[10]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_RCV_MBR_ID, Tools.defaultEmptyIfNull(obj[11]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_RCV_ACC_NO, Tools.defaultEmptyIfNull(obj[12]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_RCV_SUB_ACC_NO, Tools.defaultEmptyIfNull(obj[13]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_MIC, Tools.defaultEmptyIfNull(obj[14]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN, Tools.defaultEmptyIfNull(obj[15]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE, Tools.defaultEmptyIfNull(obj[16]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_BALANCE, Tools.defaultEmptyIfNull(obj[17]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_COMMENT, Tools.defaultEmptyIfNull(obj[18]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_TRANSACTIONS_OID, Tools.defaultEmptyIfNull(obj[19]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_ENTRY_OID, Tools.defaultEmptyIfNull(obj[20]));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_AMOUNT, "");
			}

			// Pagination parameters
			setPaginationParams(outBag, CollateralConstants.RT82_PAGE_SIZE, CollateralConstants.RT82_MAX_ROW_COUNT, CollateralConstants.RT82_SELECT_ALL_ALLOWED);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}
