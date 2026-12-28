package tr.com.mkk.ksp.account;

import java.util.Iterator;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Hesap kimlik eşleştirme kayıtları yaratılır. Geçici üye ve kimlik tablolarında tutulan kayıtlardan, mernis ve maliye bilgileri onaylanmış olanlar kullanılarak gerçek eşleştirme yapılır.
 * 
 * @author fseyhan
 */
public class TH26 implements KSPConstants, ErrorConstants {
	/**
	 * Geçici adres bilgisini kalıcı adrese dönüştürür
	 * 
	 * @param tempAddress
	 * @param messageOid
	 * @param memberOId
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static void saveOrUpdateAddress(Investor investor, TempAddress tempAddress, String memberOId) throws KSPException {
		try {
			Address address = null;
			Address _address;
			Session session = HibernateUtil.getSession();

			Iterator<Address> invAddresses = investor.getAddress().iterator();
			while (invAddresses.hasNext()) {
				_address = invAddresses.next();
				if (_address.getAddressClass().equals(KSPConstants.ADRES_IRTIBAT)) {
					address = _address;
					break;
				}
			}

			// Delete dummy record
			if (address != null && address.getAddressType().equals(KSPConstants.ADRES_TURU_DUMMY)) {
				address.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.save(address);
				session.flush();

				address = null;
			}

			if (address == null)
				address = new Address();

			address.setAddressNo(tempAddress.getAddressNo());
			address.setAddress1(tempAddress.getAddress1());
			address.setAddress2(tempAddress.getAddress2());
			address.setAddress3(tempAddress.getAddress3());
			address.setAddressClass(tempAddress.getAddressClass());
			address.setAddressType(tempAddress.getAddressType());
			address.setCityIdOId(tempAddress.getCityIdOId());
			address.setCityName(tempAddress.getCityName());
			address.setCountryCode(tempAddress.getCountryCode());
			address.setDistrict(tempAddress.getDistrict());
			address.setProvince(tempAddress.getProvince());
			address.setRegistryNoOid(investor.getObjid());
			address.setTownship(tempAddress.getTownship());
			address.setUpdMbrIdOid(memberOId);
			address.setWard(tempAddress.getWard());
			address.setWardCode(tempAddress.getWardCode());
			address.setStreetDesc(tempAddress.getStreetDesc());
			address.setStreetCode(tempAddress.getStreetCode());
			address.setWebSite(tempAddress.getWebSite());
			address.setTel(tempAddress.getTel());
			address.setEmail1(tempAddress.getEmail1());
			address.setEmail2(tempAddress.getEmail2());
			address.setEmail3(tempAddress.getEmail3());
			address.setFax(tempAddress.getFax());
			address.setMobile(tempAddress.getMobile());
			address.setPostalCode(tempAddress.getPostalCode());

			session.save(address);

			AccountUtil.createAddressesLogs(memberOId,
					address,
					tempAddress.getEntryMsgIdOid(),
					tempAddress.getApproveMsgIdOid(),
					"",
					tempAddress.getEntryMsgSeqNo(),
					tempAddress.getApproveMsgSeqNo());

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}
