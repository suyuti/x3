package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_SUBGROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NET_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author merden
 *
 */

public class US16AU extends AuroraScreenUI {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_AMOUNT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ELUS_AMOUNT_LIST)
	public static CSBag amountList(CSBag inbag) throws CSException {
		CSBag bagout = new CSBag();

		try {
			Session session = HibernateUtil.getSession();
			
			SP isinDetailSP;
			String opType     = inbag.get(PARAM_KEY_OP_TYPE).toString();
			String opStat     = inbag.get(PARAM_KEY_OP_STAT).toString();
			String isin       = inbag.get(PARAM_KEY_ISIN).toString();
			String branchCode = inbag.get(PARAM_KEY_SUBE_KODU).toString();

			StringBuilder queryBuilder = new StringBuilder();
			
			if (!opStat.equals(USConstants.ONAY)) {
				if (opStat.equals(USConstants.GIRIS)) {
					queryBuilder.append("select distinct aa.objid, aa.mbrIdOid, aa.isinMic.isin.isin, aa.amount from ECAnalyseAmountOp aa, ECIsinDetail ed, ECBranch ebr, Member mbr ");
					queryBuilder.append(" where ed.isinMic.objid = aa.isinMic.objid ");
					queryBuilder.append("   and aa.mbrIdOid      = ebr.authMbrIdOid ");
					queryBuilder.append("   and mbr.objid        = ebr.authMbrIdOid ");
					queryBuilder.append("   and mbr.mbrId        = :mbrId       ");
				}
				else {
					queryBuilder.append("select distinct aa.objid, aa.mbrIdOid, aa.isinMic.isin.isin, aa.amount from ECAnalyseAmountOp aa, ECIsinDetail ed, ECBranch ebr ");
					queryBuilder.append(" where ed.isinMic.objid = aa.isinMic.objid ");
					queryBuilder.append("   and aa.mbrIdOid      = ebr.authMbrIdOid ");
				}

				if (StringUtils.isNotEmpty(opStat))
					queryBuilder.append("and aa.opStat = :opStat ");

				if (StringUtils.isNotEmpty(opType))
					queryBuilder.append("and aa.opType = :opType ");

				if (StringUtils.isNotEmpty(isin))
					queryBuilder.append("and aa.isinMic.isin.isin = :isin ");

				if (StringUtils.isNotEmpty(branchCode))
					queryBuilder.append("and ebr.branchCode = :branchCode ");

				queryBuilder.append(" order by aa.amount desc ");

				Query<Object[]> query = session.createQuery(queryBuilder.toString());

				if (opStat.equals(USConstants.GIRIS))
					query.setParameter(QUERY_PARAM_MBR_ID, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());

				if (StringUtils.isNotEmpty(opStat))
					query.setParameter(QUERY_PARAM_OP_STAT, opStat);

				if (StringUtils.isNotEmpty(opType))
					query.setParameter(QUERY_PARAM_OP_TYPE, opType);

				if (StringUtils.isNotEmpty(isin))
					query.setParameter(QUERY_PARAM_ISIN, isin);

				if (StringUtils.isNotEmpty(branchCode))
					query.setParameter(QUERY_PARAM_BRANCH_CODE, branchCode);

				List<Object[]> resultList = query.list();
				Object[] row;
				for (int i = 0; i < resultList.size(); i++) {
					row = resultList.get(i);
					bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_OID           , row[0].toString());
					bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID        , row[1] != null ? ((Member) session.get(Member.class, row[1].toString())).getMbrId() : "");
					bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN          , row[2].toString());
					
				    isinDetailSP = USUtil.getElusIsinDetail(row[2].toString(), KSPConstants.MICS_ELUS);
					bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_SEC_TYPE      , isinDetailSP.getAsString(PARAM_KEY_ISIN_SEC_TYPE_CODE));
					bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_SEC_CLASS     , KSPConstants.SECURITY_CLASS_CODE_EUS);
					bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_TYPE     , isinDetailSP.getAsString(PARAM_KEY_COMM_TYPE));
					bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT        , opStat.equals(USConstants.ONAY) ? "" : Tools.defaultEmptyIfNull(row[3]));
					bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_NET_AMOUNT    , isinDetailSP.getAsString(PARAM_KEY_NET_AMOUNT));
					bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_CLASS    , isinDetailSP.getAsString(PARAM_KEY_COMM_CLASS));
					bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_TYPE     , isinDetailSP.getAsString(PARAM_KEY_COMM_TYPE));
					bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_GROUP    , isinDetailSP.getAsString(PARAM_KEY_COMM_GROUP));
					bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_SUBGROUP , isinDetailSP.getAsString(PARAM_KEY_COMM_SUBGROUP));
					bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_LD_MBR_ID     , isinDetailSP.getAsString(PARAM_KEY_LD_MBR_ID));
					bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_SUBE_CODE     , isinDetailSP.getAsString(PARAM_KEY_BRANCH_CODE));
				}
			}
			else {
				isinDetailSP = USUtil.getElusIsinDetail(isin, KSPConstants.MICS_ELUS);
				if(isinDetailSP.existsAndNotBlank(PARAM_KEY_ISIN_SEC_TYPE_CODE)) {
					bagout.put(PARAM_KEY_TABLE, 0, PARAM_KEY_ISIN       , isin);
					bagout.put(PARAM_KEY_TABLE, 0, PARAM_KEY_MBR_ID     , CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
					bagout.put(PARAM_KEY_TABLE, 0, PARAM_KEY_SEC_TYPE   , isinDetailSP.getAsString(PARAM_KEY_ISIN_SEC_TYPE_CODE));
					bagout.put(PARAM_KEY_TABLE, 0, PARAM_KEY_COMM_TYPE  , isinDetailSP.getAsString(PARAM_KEY_COMM_TYPE));
					bagout.put(PARAM_KEY_TABLE, 0, PARAM_KEY_NET_AMOUNT , isinDetailSP.getAsString(PARAM_KEY_NET_AMOUNT));
					bagout.put(PARAM_KEY_TABLE, 0, PARAM_KEY_LD_MBR_ID  , isinDetailSP.getAsString(PARAM_KEY_LD_MBR_ID));
					bagout.put(PARAM_KEY_TABLE, 0, PARAM_KEY_SUBE_CODE  , isinDetailSP.getAsString(PARAM_KEY_BRANCH_CODE));	
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagout;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_AMOUNT_PROCESS)
	public static CSBag amountProcess(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout;

		try {
			String purpose = inbag.get(KSPConstants.MESSAGE_PARAM_PURPOSE).toString();

			spout = createMessage(inbag, KSPConstants.ELUS, purpose);
			spout.setServiceName(MksServiceEnum.ELUS_AMOUNT_PROCESS);

			SPUtil.copyCSBagIntoSP(inbag, spout);

			if (purpose.equals(USConstants.PURPOSE_ELUS_US16_NEW)) {
				spout.removeAll(PARAM_KEY_TABLE);
				int addIndex = 0;
				for (int i = 0; i < inbag.getSize(PARAM_KEY_TABLE); ++i) {
					if (inbag.get(PARAM_KEY_TABLE, i, PARAM_KEY_CHECK).toBoolean()) {
						if (inbag.get(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT).toString().equals("0"))
							ExceptionHandler.throwCSException("Arttırım/Azaltım miktarı 0'dan farklı olmalıdır.");

						addIndex++;
						spout.put(PARAM_KEY_ISIN   , inbag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN).toString());
						spout.put(PARAM_KEY_MBR_ID , CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
						spout.put(PARAM_KEY_AMOUNT , inbag.get(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT).toString());
						ServiceExecuter.execute(spout);
					}
				}
				if (addIndex == 0)
					ExceptionHandler.throwCSException("Lütfen eklemek için tablodan kayıt seçiniz!");
			}

			else if (purpose.equals(USConstants.PURPOSE_ELUS_US18_CONFIRM) || purpose.equals(USConstants.PURPOSE_ELUS_US18_CANCEL)) {
				int index = 0;
				for (int i = 0; i < inbag.getSize(PARAM_KEY_TABLE); ++i) {
					if (inbag.get(PARAM_KEY_TABLE, i, PARAM_KEY_CHECK).toBoolean()) {
						index++;
						if (StringUtils.isNotEmpty(inbag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OID).toString())) {
							spout.put(PARAM_KEY_ISIN   , inbag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN).toString());
							spout.put(PARAM_KEY_AMOUNT , inbag.get(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT).toString());
							spout.put(PARAM_KEY_OBJID  , inbag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OID).toString());
							spout.put(PARAM_KEY_MBR_ID , CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
							ServiceExecuter.execute(spout);
						}
					}
				}
				
				if (index == 0)
					ExceptionHandler.throwCSException("Lütfen işlem için tablodan kayıt seçiniz!");
			}

			createSuccessScreenMessage(outBag, spout.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}