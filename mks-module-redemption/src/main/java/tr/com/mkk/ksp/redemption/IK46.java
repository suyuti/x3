package tr.com.mkk.ksp.redemption;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;

@Component(name = MksComponent.Redemption)
public class IK46 {

	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK46_BATCH)
	public SP process_IK46_ERKEN_ITFASI_GERCEKLESEN_KIYMET_BAKIYESI_SILME(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();
			String messageOid = spin.getAsString("MESSAGE_OID");
			String itbkOid = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.ITFA_BLOKAJ);
			Query<?> query = session.createQuery("select oyk from OdemeYapilacakKiymet oyk " +
					"where oyk.islemTuru = :islemTuru " +
					"and oyk.vadeTarihi = to_date(:vadeTarihi,'yyyymmdd') ");
			query.setParameter("islemTuru", RedemptionConstants.ISLEM_TURU_ERKEN_ITFA);
			query.setParameter("vadeTarihi", new MKKDateTime(true).toDateString());
			Iterator it = query.iterate();
			while (it.hasNext()) {
				orderSum++;
				OdemeYapilacakKiymet oyk = (OdemeYapilacakKiymet) it.next();
				String isinMicOid = oyk.getIsinMicOid();

				SP spIn = new SP();
				spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
				spIn.put("ISINMIC_OID", isinMicOid);
				spIn.put("SUB_ACC_OID", itbkOid);
				spIn.put("GET_ALL_BALANCES", "");
				SP spIsinAmounts = ServiceExecuter.execute(spIn);

				for (int i = 0; i < spIsinAmounts.getSize("BALANCE"); i++) {
					MKKDateTime today = new MKKDateTime(true);
					String sdrCsdAccIdOid = spIsinAmounts.getAsString("BALANCE", i, "ACCOUNT_OID");
					String sdrSubAccIdOid = spIsinAmounts.getAsString("BALANCE", i, "SUBACCOUNT_OID");
					BigDecimal amount = spIsinAmounts.get("BALANCE", i, "BALANCE").toBigDecimal();
					String addDefCodeOid = spIsinAmounts.getAsString("BALANCE", i, "ADD_DEF_CODE_OID");

					if (!(amount.compareTo(new BigDecimal("0")) > 0))
						continue;

					SP spAccount = RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(sdrCsdAccIdOid);
					String sdrMbrIdOid = spAccount.getAsString("MEMBER_ID_OID");
					RedemptionUtil.createInstruction(today.toString(),
							sdrMbrIdOid,
							"",
							sdrCsdAccIdOid,
							"",
							sdrSubAccIdOid,
							itbkOid, // alan alt hesap boş olamaz hatası
										// nedeniyle serb
							isinMicOid,
							addDefCodeOid,
							amount,
							KSPConstants.ITFASI_YAPILAN_KIYMET_CIKIS_TALIMATI,
							messageOid,
							"",
							null);
				}
				HibernateUtil.evict(oyk);
			}

			RedemptionUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "İşlem başarıyla tamamlanmıştır.", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spout;
	}
}