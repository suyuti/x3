package tr.com.mkk.ksp.emkt;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.ksp.emkt.internal.EmktUtil;
import tr.com.mkk.ksp.emkt.orm.EmktDirectSecurityOps;

@Component(name = MksComponent.MksEmktIntegration)
public class EM12 implements KSPConstants, EmktConstants, ErrorConstants {

	/**
	 * EMKT_EM12_PROCESS_DKAB_MESSAGE
	 */
	@MksService(serviceName = MksServiceEnum.EMKT_EM12_PROCESS_DKAB_MESSAGE)
	public SP processOrder_EMKT_DKAB_MESSAGE(SP spin) throws KSPException {

		SP spOut = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			// Kıymet geçerlilik kontrolü yapılır. (bk. OR40 ISIN MIC Geçerlilik
			// kontrolü)
			SP securitySP = new SP();
			SP securitySPout;
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", spin.getAsString("KIYMET_KODU"));
			securitySP.put("MIC", DB_MIC_VALUE);
			securitySP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			securitySP.put("MSG_TYPE", EMKT);
			securitySP.put("MSG_FUNCTION", EmktConstants.PURPOSE_PROCESS_EMKT_DKAB_MESSAGE);
			securitySPout = ServiceExecuter.execute(securitySP);
			securitySP.putAll(securitySPout);

			// Giriş yapılacak depo kodu, Genel Parametrelerde MKK için tanımlı
			// Depo Kodu ile aynı olmalıdır.
			BigDecimal miktar;
			if (!spin.getAsString("GIRIS_YAPILACAK_DEPO_KODU").equals(
					CacheUtil.getGeneralParamByKeyCode(DIBS_MKK_DEPO_KODU, "222").getKeyValue()))
				throw new KSPException(DB002_errorCode, "");

			try {
				miktar = new BigDecimal(spin.getAsString("MIKTAR"));
				if (spin.getAsString("MIKTAR").length() > 18)
					throw new KSPException(DB007_errorCode, "");
			}
			catch (Exception e) {
				throw new KSPException(DB007_errorCode, "");
			}

			if (miktar.scale() > 0)
				throw new KSPException(DB008_errorCode, "");

			EmktDirectSecurityOps emktDirectsecOps = new EmktDirectSecurityOps();
			emktDirectsecOps.setEmktMasterOid(spin.getAsString("EMKT_GELEN_OBJID"));
			emktDirectsecOps.setIsinMicOid(securitySP.getAsString("ISIN_MIC_OID"));
			emktDirectsecOps.setAddDefCodeOid(EmktUtil.call_GET_ADDITIONAL_DEF("A"));
			emktDirectsecOps.setAmount(new BigDecimal(spin.getAsString("MIKTAR")));
			emktDirectsecOps.setEntryDepoCode(spin.getAsString("GIRIS_YAPILACAK_DEPO_KODU").trim());
			if (spin.existsAndNotBlank("ACIKLAMA"))
				emktDirectsecOps.setDescription(spin.getAsString("ACIKLAMA").trim());
			emktDirectsecOps.setDebitCreditFlag("C");
			emktDirectsecOps.setOpCode("IG");
			session.save(emktDirectsecOps);
			session.flush();
			EmktUtil.call_NOTIFICATION(spin,
					spin.getAsString("ORDER_INDEX"),
					ErrorConstants._0000_errorCode,
					NOTIFY_SUCCESS_MESSAGE);

		}
		catch (KSPException e) {
			String orderIndex = "";
			if (spin.existsKey("ORDER_INDEX"))
				orderIndex = spin.getAsString("ORDER_INDEX");
			else
				orderIndex = "1";
			EmktUtil.call_NOTIFICATION(spin,
					orderIndex,
					e.getCode(),
					e.getMessage());
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		spOut.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
		return spOut;
	}
}