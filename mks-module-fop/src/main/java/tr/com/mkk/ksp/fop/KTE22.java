package tr.com.mkk.ksp.fop;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
/**
 * @author merden
 */
@Component(name = MksComponent.Fop)
public class KTE22 {

	/**
	 * <b>Servis adi: </b>FOP_KTE22_MATCHING_ENGINE <br>
	 * <b>Amac: </b>Kıymet Transfer Eşleştirme Motoru <br>
	 * <b>Spec: </b>KTE22
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=30900340 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin ...
	 * @return ...
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.FOP_KTE22_MATCHING_ENGINE)
	public SP matchingEngine(SP spin) throws KSPException {
		Session session = null;
		Query<?> query = null;
		try {
			
			
			String today = new MKKDateTime(true).toDateString();
			boolean isSettlementDefined = SettlementCalendarUtil.isSettlementDateDefined(today, KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI);

			if (!isSettlementDefined) {
				MkkLogger.log(MkkLevel.WARN, "KTE22 >> FOP_KTE22_MATCHING_ENGINE >> Çalışma zamanı (" + new MKKDateTime(today).toDateString("/") + ") nakit piyasası tarihi olmadığı için görev çalıştırılmadı! ");
				return new SP();
			}
			
			
			session = HibernateUtil.getSession();
			query = session.createQuery("select fo.objid, matchFo.objid from FopOrder fo, FopOrder matchFo where matchFo.sdrMbrIdOid = fo.sdrMbrIdOid "
					+ "and matchFo.addDefCodeOid = fo.addDefCodeOid and matchFo.rcvMbrIdOid = fo.rcvMbrIdOid and matchFo.rcvInvAccOid = fo.rcvInvAccOid "
					+ "and matchFo.fopType = fo.fopType and matchFo.transferAmount = fo.transferAmount and matchFo.isinMicOid = fo.isinMicOid "
					+ "and matchFo.valorDate = fo.valorDate and fo.fopType = :fopType and fo.intExtFlag = :flag and fo.fopMsgType = :fopMsgType1 "
					+ "and matchFo.fopMsgType = :fopMsgType2 and ( (matchFo.sdrInvAccOid is not null and fo.sdrInvAccOid is not null "
					+ "and matchFo.sdrInvAccOid = fo.sdrInvAccOid) or matchFo.sdrInvAccOid is null or fo.sdrInvAccOid is null) order by fo.valorDate asc ");
			query.setParameter("fopType", KSPConstants.FOP_TYPE_UNMATCH);
			query.setParameter("flag", KSPConstants.FOP_INTERNAL_FLAG);
			query.setParameter("fopMsgType1", KSPConstants.FOP_MSG_TYPE_BUYER);
			query.setParameter("fopMsgType2", KSPConstants.FOP_MSG_TYPE_SELLER);
			query.setMaxResults(Integer.parseInt(spin.getAsString("MAX_QUERY_COUNT")));
			List list = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			SP processSP = new SP();
			processSP.setServiceName(MksServiceEnum.FOP_KTE20_MATCHING_PROCESS);
			for (int i = 0; i < list.size(); i++) {
				if (i == 0) {
					SP message = new SP();
					message.put("RECEIVER", KSPConstants.MKK_CODE);
					message.put("SENDER", KSPConstants.MKK_BATCH_USER);
					message.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
					message.put("XML", "No SmartCard is present");
					message.put("SIGN", "");
					message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
					message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
					message.put("SENDER_REFERENCE", "");
					message.put("PURPOSE", FopConstants.FOP_PURPOSE_KTE22_MATCHING_ENGINE);
					message.put("VERSION", KSPConstants.VERSION);
					message.put("TYPE", KSPConstants.BATCH_MSG_TYPE);
					message.put("MSG_CHANNEL", String.valueOf(BaseConstants.CHANNEL_INTERNAL));
					message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
					message.putAll(ServiceExecuter.executeInNewTx(message));
					processSP.putAll(message);
				}
				Object[] row = (Object[]) list.get(i);
				processSP.put("FOP_ORDER_OID", (String) row[0]);
				processSP.put("MATCH_FOP_ORDER_OID", (String) row[1]);
				processSP.put("ORDER_INDEX", i + 1);
				try {
					ServiceExecuter.executeInNewTx(processSP);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, e.getMessage());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return new SP();
	}
}