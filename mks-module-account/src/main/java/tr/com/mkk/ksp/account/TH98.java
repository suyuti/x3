package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Account)
public class TH98 implements KSPConstants, ErrorConstants {

	/**
	 * ACCOUNT_PROCESS_INV_ADDRESS_MKK_UPDATE
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_PROCESS_INV_ADDRESS_MKK_UPDATE)
	public SP process(SP spin) throws KSPException {

		Session session = null;
		SP sp = new SP();
		String seqNo = "";
		String msgOID = "";
		String sendRef = "";
		String sendMember = "";
		String purpose = "";
		String csdAccIdOid = "";
		try {

			msgOID = spin.getAsString("MESSAGE_OID");
			sendRef = spin.getAsString("SENDER_REFERENCE");
			sendMember = spin.getAsString("SENDER_MEMBER");
			purpose = spin.getAsString("PURPOSE");
			seqNo = (spin.existsKey("ORDER_INDEX")) ? spin.getAsString("ORDER_INDEX") : "1";
			String regNo = spin.getAsString("REG_NO");
			String processType = spin.getAsString("PROCESS_TYPE");

			SP spAcc = new SP();
			spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
			spAcc.put("CRI_REG_NO", regNo);
			spAcc = ServiceExecuter.execute(spAcc);
			if (!spAcc.isEmpty())
				csdAccIdOid = spAcc.getAsString("LIST", 0, "ACC_OID");

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			ServiceExecuter.execute(spService);

			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select ta from TempAddress as ta " +
					"where ta.investor.registryNo = :regNo " +
					"and ta.opStat = :opStat " +
					"and ta.addressClass = 'I' ");

			query.setParameter("regNo", Integer.parseInt(regNo));
			query.setParameter("opStat", "GR");
			List list = query.list();
			if (0 == list.size())
				throw new KSPException(TM520_errorCode,
						"Sicil Numarası için 'GR-Giriş' durum kodu ile MKK_ADRES_DÜZELTME Tablosunda kayıt olmalıdır");

			TempAddress invAddressUpdate = (TempAddress) list.get(0);

			if ("IP".equals(processType)) {
				invAddressUpdate.setOpStat("IP");
				invAddressUpdate.setApproveMsgIdOid(msgOID);
			}
			else if ("ON".equals(processType)) {
				invAddressUpdate.setApproveMsgIdOid(msgOID);
				invAddressUpdate.setOpStat("ON");

				Address address = invAddressUpdate.getUpdatingAddress();
				if (null == address || STATUS_DELETED.equals(address.getRecordStatus())) {
					throw new KSPException(TM527_errorCode, "Üzerinde değişiklik yapılan adres bulunamadı");
				}
				address.setPostalCode(invAddressUpdate.getPostalCode());
				if (null != invAddressUpdate.getCityIdOId()) {
					address.setCityIdOId(invAddressUpdate.getCityIdOId());
				}
				if (null != invAddressUpdate.getTownship()) {
					address.setTownship(invAddressUpdate.getTownship());
				}
				AccountUtil.createAddressesLogs("", address, invAddressUpdate.getEntryMsgIdOid(), msgOID, csdAccIdOid,
						invAddressUpdate.getEntryMsgSeqNo(), new BigDecimal(seqNo));
				session.update(address);
			}
			invAddressUpdate.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(invAddressUpdate);
			session.flush();

			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
			}

			AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, spin, false);
		}
		catch (KSPException kse) {
			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
				AccountUtil.makeNotification(kse.getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spin, true);
			}
			ExceptionHandler.throwException(kse);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return sp;
	}
}