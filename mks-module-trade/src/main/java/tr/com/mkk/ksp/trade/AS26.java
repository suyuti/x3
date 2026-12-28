/*
 * Created on Jan 2, 2004
 * 
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.trade;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.IiCiPolicy;

/**
 * Service : AS_AS26_UPDATE_AK_SK_STRATEGY AS26AU tarafından kullanılmaktadır.
 * 
 * @author kgungor
 * 
 * 
 */
@Component(name = MksComponent.Trade)
public class AS26 {
	@MksService(serviceName = MksServiceEnum.AS_AS26_UPDATE_AK_SK_STRATEGY)
	public SP updateAkSkStrategy(SP spin) throws KSPException {

		Session session = null;
		SP tmpSP = new SP();
		String memberFor = "";
		String memberBy = "";
		try {
			session = HibernateUtil.getSession();
			// Uygulanan üye kontrolü
			tmpSP.put("MEMBER_ID", spin.getAsString("MBR_FOR"));
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			SP spMemFor = ServiceExecuter.execute(tmpSP);

			if (spMemFor.existsKey("MBR_OID")) {
				memberFor = spMemFor.getAsString("MBR_OID");
			}
			else {
				throw new KSPException(ErrorConstants.U001_errorCode, "Uygulanan üye tanımlı değil!");
			}

			// Uygulayan üye kontrolü
			tmpSP.clear();
			tmpSP.put("MEMBER_ID", spin.getAsString("MBR_BY"));
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			SP spMemberBy = ServiceExecuter.execute(tmpSP);

			if (spMemberBy.existsKey("MBR_OID")) {
				memberBy = spMemberBy.getAsString("MBR_OID");
			}
			else {
				throw new KSPException(ErrorConstants.U001_errorCode, "Uygulayan üye tanımlı değil!");
			}
			// Hesap Kontrolü
			tmpSP.clear();
			tmpSP.put("MEMBER_OID", spMemberBy.getAsString("MBR_OID"));
			tmpSP.put("ACC_NO", spin.getAsString("ACC_NO"));
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			SP spAcc = ServiceExecuter.execute(tmpSP);
			if (!spAcc.existsKey("ACC_OID")) {
				throw new KSPException(ErrorConstants.Y001_errorCode, "Hesap tanımlı değil!");
			}
			// tabloda kayıt var mı?
			IiCiPolicy oldPolicy = TradeUtil.transferPolicy(memberFor, memberBy, spAcc.getAsString("ACC_OID"));

			// Otomatik transfer "hayır" ise
			if (spin.getAsString("AUTO_TRANSFER").equals("0")) {
				// kayıt varsa artık silinmiş demektir
				if (oldPolicy != null) {
					oldPolicy.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(oldPolicy);
					session.flush();
				}
			}
			else if (spin.getAsString("AUTO_TRANSFER").equals("1")) {
				// kayıt yoksa yeni eklenmiş demektir
				if (oldPolicy == null) {
					IiCiPolicy anIPolicy = new IiCiPolicy();
					anIPolicy.setMemberByForMbrIdOid(memberFor);
					anIPolicy.setMemberByMbrIdOid(memberBy);
					anIPolicy.setAutoTrans("Y");
					anIPolicy.setCsdAccIdOid(spAcc.getAsString("ACC_OID"));
					anIPolicy.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.save(anIPolicy);
					session.flush();
				}
			}
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			spin.put("ORDER_INDEX", "1");

			ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

}