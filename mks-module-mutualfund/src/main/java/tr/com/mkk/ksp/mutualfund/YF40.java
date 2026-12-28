package tr.com.mkk.ksp.mutualfund;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALL_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALUE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RECORD_STATUS;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.securities.orm.TefasMembers;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MutualFund)
public class YF40 {

	/**
	 * YF40_PROCESS_TEFASMEMBER_NOTIFY
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.YF40_PROCESS_TEFASMEMBER_NOTIFY)
	public SP processTefasMemberNotify(SP spin) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			
			String orderIndex = spin.getAsString(PARAM_KEY_ORDER_INDEX);
			String instCode   = spin.getAsString(PARAM_KEY_INST_CODE);

			SP notifSP = new SP();
			notifSP.putAll(spin);

			SP memberSp = MutualFundUtil.getMemberByMbrId(instCode);

			if (memberSp.isEmpty()) {
				notifSP.remove(PARAM_KEY_MSG_FUNCTION_OID);
				notifSP.put(PARAM_KEY_PURPOSE, MutualFundConstants.PURPOSE_TEFAS_LACK_MEMBER);
				MutualFundUtil.call_NOTIFICATION_MAKE_NOTIFICATION(notifSP, orderIndex, ErrorConstants.GU05_errorCode,
				        new KSPException(ErrorConstants.GU05_errorCode, "", new String[] { instCode }).getSimpleMessage());
			}
			else {
				Query<TefasMembers> query = session.createQuery("select tm from TefasMembers tm where tm.mbrIdOid = :mbrIdOid ");
				query.setParameter(QUERY_PARAM_MBR_ID_OID, memberSp.getAsString(PARAM_KEY_MBR_OID));
				List<TefasMembers> list = query.list();

				if (list.isEmpty()) {
					TefasMembers tfMbr = new TefasMembers();
					tfMbr.setMbrIdOid(memberSp.getAsString(PARAM_KEY_MBR_OID));
					tfMbr.setStartDate(MKKDateTimeUtil.parseDateDotFormattedString(new MKKDateTime(spin.getAsString(PARAM_KEY_VALUE_DATE)).toDateString(".")));
					session.save(tfMbr);
					session.flush();
				}
			}

			if (StringUtils.equals(spin.getAsString(PARAM_KEY_ORDER_SIZE), spin.getAsString(PARAM_KEY_INDEX))) {

				ArrayList<String> memberList = new ArrayList<>();
				for (int k = 0; k < spin.getSize(PARAM_KEY_ALL_INST_CODE); k++)
					memberList.add(spin.getAsString(PARAM_KEY_ALL_INST_CODE, k, PARAM_KEY_INST_CODE));
				
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("update TefasMembers ");
				queryBuilder.append("   set recordStatus = :recordStatus, endDate = :endDate ");
				queryBuilder.append(" where objid in ( select tm.objid from TefasMembers tm, Member mbr where tm.mbrIdOid= mbr.objid and mbr.mbrId not in (:mbrIdList) )");
				queryBuilder.append("   and recordStatus = 'A' ");

				Query<?> updateStmt = session.createQuery(queryBuilder.toString());
				updateStmt.setParameter(QUERY_PARAM_RECORD_STATUS   , KSPConstants.STATUS_DELETED);
				updateStmt.setParameter(QUERY_PARAM_END_DATE        , MKKDateTimeUtil.parseDateDotFormattedString(new MKKDateTime(true).toDateString(".")));
				updateStmt.setParameterList(QUERY_PARAM_MBR_ID_LIST , memberList);
				
				int updatedRecordCount = updateStmt.executeUpdate();
				MkkLogger.log(MkkLevel.INFO, "processTefasMemberNotify >> " + updatedRecordCount + " record(s) updated");
			}

			MutualFundUtil.makeNotification(spin, orderIndex, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spin;
	}
}