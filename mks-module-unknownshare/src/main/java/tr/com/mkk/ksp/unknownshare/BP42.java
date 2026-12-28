package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER_OID;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans;

/**
 * Bilinmeyen Paylar işlemleri kapsamında yer alan "Kıymet Dönüşümlerinin batch şeklinde Onaylanması" fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author vdogan
 * @ex-author buner
 */

@Component(name = MksComponent.UnknownShare)
public class BP42 {

	@MksService(serviceName = MksServiceEnum.BP42_BATCH)
	public SP processOrderBP42(SP sp) throws KSPException {
		SP notifSp = new SP();

		try {

			notifSp.put(PARAM_KEY_MESSAGE_OID, sp.getAsString(PARAM_KEY_MESSAGE_OID));
			notifSp.put(PARAM_KEY_MSG_FUNCTION_OID, sp.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
			notifSp.put(PARAM_KEY_SENDER_MEMBER_OID, sp.getAsString(PARAM_KEY_SENDER_MEMBER_OID));

			Session session = HibernateUtil.getSession();

			String trnsDay = CacheUtil.getGeneralParamByKeyCode("BP42_TRANSFORM_DAY", "10").getKeyValue();

			String sSettlementDate = SettlementCalendarUtil.getSettlementDateDayBefore(KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI, Integer.parseInt(trnsDay));

			if (StringUtils.isEmpty(sSettlementDate))
				return null;

			String sqlStr = "from AddDefCodeTrans as re where re.opStat=:opStat and re.akTransfAppDate<=to_date(:akTransfAppDate, 'yyyymmdd') ";
			Query<AddDefCodeTrans> query = session.createQuery(sqlStr);
			query.setParameter("opStat", KSPConstants.BP_CANCEL_REQUEST_APPROVE);
			query.setParameter("akTransfAppDate", sSettlementDate);

			List<AddDefCodeTrans> it = query.list();
			sp.put(KSPConstants.JOB_QUERY_SIZE, it.size());

			for (int i = 0; i < it.size(); i++) {
				AddDefCodeTrans addDefCodeTrns =  it.get(i);
				addDefCodeTrns.setOpStat(KSPConstants.BP_CANCEL);
				EntityUtil.saveOrUpdateEntity(addDefCodeTrns);
			}

			UnknownShareUtil.callNotificationInNewTx(notifSp, String.valueOf("1"), ErrorConstants._0000_errorCode, "");

		}
		catch (KSPException e) {
			UnknownShareUtil.callNotificationInNewTx(notifSp, String.valueOf("1"), e.getCode(), e.getMessage());
			ExceptionHandler.throwException(e);

		}
		catch (Exception e) {
			UnknownShareUtil.callNotificationInNewTx(notifSp, String.valueOf("1"), ErrorConstants.SYS0_errorCode, e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return sp;
	}
}