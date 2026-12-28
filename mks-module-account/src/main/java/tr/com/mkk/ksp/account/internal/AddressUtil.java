package tr.com.mkk.ksp.account.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BIRTH_DATE;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.exception.ConstraintViolationException;
import org.hibernate.internal.util.SerializationHelper;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.kps.adres.KimlikNoileBeldeAdresi;
import tr.com.mkk.kps.adres.KimlikNoileIlIlceMerkezi;
import tr.com.mkk.kps.adres.KimlikNoileKisiAdresBilgileri;
import tr.com.mkk.kps.adres.KimlikNoileKisiAdresBilgisi;
import tr.com.mkk.kps.adres.KimlikNoileKoyAdresi;
import tr.com.mkk.kps.adres.KimlikNoileYurtDisiAdresi;
import tr.com.mkk.ksp.accesscontrol.orm.InvestorPasswordInfo;
import tr.com.mkk.ksp.account.mernis.MernisConstants;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.account.orm.TempInvWithoutAccount;
import tr.com.mkk.ksp.account.orm.TempInvestor;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.JsonUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.enums.InvestorPasswordOpType;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Yatırımcı adres bilgileri ile ilgili yardımcı fonksiyonları içerir.
 * 
 * @author fseyhan
 */

@Component(name = MksComponent.Account)
public class AddressUtil implements KSPConstants {

	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_COUNTRY_BY_OID)
	public SP getCountryByOid(SP spin) throws KSPException {
		SP spout = new SP();
		Country country;
		String countryOid = spin.existsKey("COUNTRY_OID") ? spin.getAsString("COUNTRY_OID") : "";
		String countryCode = spin.existsKey("COUNTRY_CODE") ? spin.getAsString("COUNTRY_CODE") : "";
		if (StringUtils.isEmpty(countryCode))
			country = CacheHelper.getCacheByOid(countryOid, Country.class);
		else
			country = AccountUtil.getCountryByCode(countryCode);
		if (country != null) {
			spout.put("COUNTRY_CODE", country.getCountryCode());
			spout.put("COUNTRY_DESC", country.getCountryDesc());
		}
		return spout;
	}

	/**
	 * ACCOUNT_SET_ADDRESS_FOR_USER Kullanıcıya ait adres bilgisini tanımlar.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_SET_ADDRESS_FOR_USER)
	public SP setAddressForUser(SP spin) throws KSPException {
		String userCode = spin.getAsString("USERCODE_OID");
		String addressClass = spin.getAsString("ADDRESS_CLASS");
		Iterator iter = null;

		SP spout = new SP();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Address address = null;
			Query<?> query = session.createQuery(
			        "select adress from Address as adress where adress.registryNoOid =:registryNoOid and adress.addressClass =:addressClass");
			query.setParameter("registryNoOid", userCode);
			query.setParameter("addressClass", addressClass);
			query.setMaxResults(1);
			iter = query.iterate();
			boolean update = false;
			if (iter.hasNext()) {
				update = true;
				address = (Address) iter.next();
			}
			else {
				address = new Address();
			}
			HibernateUtil.closeIterator(iter);
			address.setAddressClass(spin.getAsString("ADDRESS_CLASS"));
			address.setAddressType(spin.getAsString("ADDRESS_TYPE"));
			address.setAddress1(spin.getAsString("ADDRESS1"));
			address.setAddress2(spin.getAsString("ADDRESS2"));
			address.setAddress3(spin.getAsString("ADDRESS3"));
			address.setDistrict(spin.getAsString("DISTRICT"));
			address.setTownship(spin.getAsString("TOWNSHIP"));
			address.setProvince(spin.getAsString("PROVINCE"));
			address.setCountryCode(spin.getAsString("COUNTRY_CODE"));
			address.setPostalCode(spin.getAsString("POSTAL_CODE"));
			address.setState(spin.getAsString("STATE"));
			address.setZip(spin.getAsString("ZIP"));
			address.setTel(spin.getAsString("TEL"));
			address.setFax(spin.getAsString("FAX"));
			address.setMobile(spin.getAsString("MOBILE"));
			address.setEmail1(spin.getAsString("EMAIL1"));
			address.setEmail2(spin.getAsString("EMAIL2"));
			address.setEmail3(spin.getAsString("EMAIL3"));
			address.setCityIdOId(spin.getAsString("CITY_ID_OID"));
			address.setCityName(spin.getAsString("CITY_NAME"));
			address.setWard(spin.getAsString("WARD"));
			if (update == true) {
				session.update(address);
			}
			else {
				address.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(address);
			}

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}

		return spout;
	}

	/**
	 * Üyenin adres bilgilerini verir. ACCOUNT_GET_ADDRESS_OF_MEMBER
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_ADDRESS_OF_MEMBER)
	public SP getAddressOfMember(SP spin) throws KSPException {
		String mbrIdOid = spin.getAsString("MBR_ID_OID");
		SP spout = new SP();
		Session session = null;
		try {
			Address address = null;
			session = HibernateUtil.getSession();
			Query<?> query = session
			        .createQuery("select adress from Address as adress where adress.mbrIdOid =:mbrIdOid and adress.addressClass =:addressClass");
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("addressClass", ADRES_IRTIBAT);
			List list = query.list();
			if (list.size() > 0) {
				address = (Address) list.get(0);
			}

			if (address != null) {
				if (address.getCityIdOId() != null && !address.getCityIdOId().equals("")) {
					City city = CacheHelper.getCacheByOid(address.getCityIdOId(), City.class);
					if (city != null)
						spout.put("CITY_DESC", city.getCityDesc());
					if (!StringUtils.isEmpty(address.getTownship())) {
						County county = AccountUtil.getCountyByCode(city.getCityCode(), address.getTownship());
						if (county != null)
							spout.put("COUNTY_DESC", county.getCountyDesc());
					}
				}

				spout.put("OID", address.getObjid());
				spout.put("ADDRESS_CLASS", address.getAddressClass());
				spout.put("ADDRESS_TYPE", address.getAddressType());
				spout.put("ADDRESS1", address.getAddress1());
				spout.put("ADDRESS2", address.getAddress2());
				spout.put("ADDRESS3", address.getAddress3());
				spout.put("DISTRICT", address.getDistrict());
				spout.put("TOWNSHIP", address.getTownship());
				spout.put("PROVINCE", address.getProvince());
				spout.put("COUNTRY_CODE", address.getCountryCode());
				spout.put("POSTAL_CODE", address.getPostalCode());
				spout.put("STATE", address.getState());
				spout.put("ZIP", address.getZip());
				spout.put("TEL", address.getTel());
				spout.put("FAX", address.getFax());
				spout.put("MOBILE", address.getMobile());
				spout.put("EMAIL1", address.getEmail1());
				spout.put("EMAIL2", address.getEmail2());
				spout.put("EMAIL3", address.getEmail3());
				spout.put("CITY_ID_OID", address.getCityIdOId());
				spout.put("CITY_NAME", address.getCityName());
				spout.put("WARD", address.getWard());
				spout.put("WEB_SITE", address.getWebSite());
				HibernateUtil.evict(address);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * Yatırımcının adres bilgisini verir. ACCOUNT_GET_ADDRESS_OF_INVESTOR
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_ADDRESS_OF_INVESTOR)
	public static SP getAddressOfInvestor(SP spin) throws KSPException {

		String invOid = "";
		String queryStr = "select adress from Address as adress where adress.registryNoOid =:invOid and adress.addressClass =:addressClass";

		if (spin.existsAndNotBlank("REGISTRY_NO")) {
			queryStr = "select adress from Address as adress, Investor as inv where inv.objid = adress.registryNoOid and adress.addressClass =:addressClass and  inv.registryNo = :registryNo ";
		}
		else {
			invOid = spin.getAsString("INV_OID");
		}

		SP spout = new SP();
		Session session = null;
		try {
			Address address = null;
			session = HibernateUtil.getSession();
			Query<Address> query = session.createQuery(queryStr);
			if (spin.existsKey("REGISTRY_NO"))
				query.setParameter("registryNo", spin.get("REGISTRY_NO").toInteger());
			else {
				query.setParameter("invOid", invOid);
			}

			if (spin.existsKey("ADRESS_CLASS"))
				query.setParameter("addressClass", spin.getAsString("ADRESS_CLASS"));
			else
				query.setParameter("addressClass", ADRES_IRTIBAT);
			List<Address> list = query.list();
			if (list.size() > 0) {
				address = list.get(0);
			}
			if (address != null) {
				if (address.getCityIdOId() != null && !address.getCityIdOId().equals("")) {

					Country country = AccountUtil.getCountryByCode(address.getCountryCode());
					City city = CacheHelper.getCacheByOid(address.getCityIdOId(), City.class);
					County county = null;
					
					if(country != null)
					{
						spout.put("COUNTRY_DESC", country.getCountryDesc());
					}

					if (city != null) {
						spout.put("CITY_DESC", city.getCityDesc());
						spout.put("CITY_CODE", city.getCityCode());
						county = AccountUtil.getCountyByCode(city.getCityCode(), address.getTownship());
					}

					if (county != null) {
						spout.put("COUNTY_DESC", county.getCountyDesc());
						spout.put("COUNTY_CODE_OID", county.getObjid());
					}
				}
				spout.put("OID", address.getObjid());
				spout.put("ADDRESS_CLASS", address.getAddressClass());
				spout.put("ADDRESS_TYPE", address.getAddressType());
				spout.put("ADDRESS1", address.getAddress1());
				spout.put("ADDRESS2", address.getAddress2());
				spout.put("ADDRESS3", address.getAddress3());
				spout.put("DISTRICT", address.getDistrict());
				spout.put("TOWNSHIP", address.getTownship());
				spout.put("PROVINCE", address.getProvince());
				spout.put("COUNTRY_CODE", address.getCountryCode());
				spout.put("POSTAL_CODE", address.getPostalCode());
				spout.put("STATE", address.getState());
				spout.put("ZIP", address.getZip());
				spout.put("TEL", address.getTel());
				spout.put("FAX", address.getFax());
				spout.put("MOBILE", address.getMobile());
				spout.put("EMAIL1", address.getEmail1());
				spout.put("EMAIL2", address.getEmail2());
				spout.put("EMAIL3", address.getEmail3());
				spout.put("CITY_ID_OID", address.getCityIdOId());
				spout.put("CITY_NAME", address.getCityName());
				spout.put("WARD", address.getWard());
				spout.put("WEB", address.getWebSite());
				HibernateUtil.evict(address);
				return spout;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * Yatırımcının adres log bilgisini verir. ACCOUNT_GET_ADDRESS_LOGS_OF_INVESTOR
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_ADDRESS_LOGS_OF_INVESTOR)
	public SP getAddressLogsOfInvestor(SP spin) throws KSPException {
		String invOid = spin.getAsString("INV_OID");
		String addressClass = spin.existsAndNotBlank("ADDRESS_CLASS") ? spin.getAsString("ADDRESS_CLASS") : ADRES_IRTIBAT;
		SP spout = new SP();
		Connection conn = null;
		PreparedStatement stat = null;
		ResultSet rs = null;
		try {
			String updateMbrSql = "";

			if (spin.existsAndNotEmpty("UPDATE_MBR_OID")) {
				updateMbrSql = " upd_mbr_id_oid = ?  and";
			}

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			String sqlString = "select al.objid,al.city_id_oid,al.township,al.address_type,al.address1,al.address2,al.address3,al.district, " +
			        " al.province,al.country_code,al.postal_code,al.state,al.zip,al.tel,al.fax,al.mobile,al.email1,al.email2,al.email3,al.city_name,al.ward"
			        +
			        " from address_logs al where al.record_status = 'A' " +
			        " and al.registry_no_oid = ? and al.address_class = ? and " + updateMbrSql
			        + " al.op_date = (select max(op_date) from address_logs als " +
			        " where als.record_Status = 'A' and als.registry_no_oid = ? and als.address_class = ? and " + updateMbrSql
			        + " als.op_date is not null)";
			stat = conn.prepareStatement(sqlString);
			if ("".equals(updateMbrSql)) {
				stat.setString(1, invOid);
				stat.setString(2, addressClass);
				stat.setString(3, invOid);
				stat.setString(4, addressClass);
			}
			else {
				stat.setString(1, invOid);
				stat.setString(2, addressClass);
				stat.setString(3, spin.getAsString("UPDATE_MBR_OID"));
				stat.setString(4, invOid);
				stat.setString(5, addressClass);
				stat.setString(6, spin.getAsString("UPDATE_MBR_OID"));
			}
			rs = stat.executeQuery();
			while (rs.next()) {
				spout.put("OID", rs.getString(1));
				spout.put("ADDRESS_TYPE", rs.getString(4));
				spout.put("ADDRESS1", rs.getString(5));
				spout.put("ADDRESS2", rs.getString(6));
				spout.put("ADDRESS3", rs.getString(7));
				spout.put("DISTRICT", rs.getString(8));
				spout.put("TOWNSHIP", rs.getString(3));
				spout.put("PROVINCE", rs.getString(9));
				spout.put("COUNTRY_CODE", rs.getString(10));
				spout.put("POSTAL_CODE", rs.getString(11));
				spout.put("STATE", rs.getString(12));
				spout.put("ZIP", rs.getString(13));
				spout.put("TEL", rs.getString(14));
				spout.put("FAX", rs.getString(15));
				spout.put("MOBILE", rs.getString(16));
				spout.put("EMAIL1", rs.getString(17));
				spout.put("EMAIL2", rs.getString(18));
				spout.put("EMAIL3", rs.getString(19));
				spout.put("CITY_NAME", rs.getString(20));
				spout.put("WARD", rs.getString(21));
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(stat);
			JdbcUtil.close(conn);
		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_ADDRESS <br>
	 * <b>Amac: </b>IVR icin yatirimci veya uyenin adres bilgisini verir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>( [REGISTRY_NO | MBR_ID | INV_IDENTITY_NO], [ADDRESS_CLASS]) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>ADDRESS_TYPE,ADDRESS_CLASS,PHONE,MOBILE,FAX,EMAIL,POSTAL_CODE, DISTRICT, WARD,TOWNSHIP,ADDRESS1,ADDRESS2,ADDRESS3,COUNTRY_CODE,CITY
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_ADDRESS)
	public static SP getAddress(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			String regNo = spin.existsKey("REGISTRY_NO") ? spin.getAsString("REGISTRY_NO") : "";
			String mbrId = spin.existsKey("MBR_ID") ? spin.getAsString("MBR_ID") : "";
			String InvIdentityNumber = spin.existsKey("INV_IDENTITY_NO") ? spin.getAsString("INV_IDENTITY_NO") : "";
			String addressClass = spin.existsKey("ADDRESS_CLASS") ? spin.getAsString("ADDRESS_CLASS") : "";
			String strQuery = "";
			Address address = null;
			strQuery = "select address from Address as address " +
			        "where address.addressClass like :addressClass and ";
			if (!regNo.equals("") || !InvIdentityNumber.equals(""))
				strQuery += "address.registryNoOid =:regNoOid ";
			else if (!mbrId.equals(""))
				strQuery += "address.mbrIdOid = :mbrIdOid ";
			else
				strQuery = "select address from Address as address " +
				        "where address.addressClass like :addressClass";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(strQuery);
			if (!regNo.equals(""))
				query.setParameter("regNoOid", "" + AccountUtil.getInvestorByRegNo(regNo).getObjid());
			else if (!InvIdentityNumber.equals(""))
				query.setParameter("regNoOid", "" + AccountUtil.getInvestorByMernis(new BigDecimal(InvIdentityNumber)).getObjid());
			else if (!mbrId.equals(""))
				query.setParameter("mbrIdOid", AccountUtil.getMember(mbrId).getObjid());
			query.setParameter("addressClass", addressClass + "%");
			List list = query.list();
			if (list.size() > 0) {
				for (int i = 0; i < list.size(); i++) {
					address = (Address) list.get(i);
					if (address != null) {
						spout.put("ADDRESS_TABLE", i, "ADDRESS_TYPE", address.getAddressType());
						spout.put("ADDRESS_TABLE", i, "ADDRESS_CLASS", address.getAddressClass());
						spout.put("ADDRESS_TABLE", i, "PHONE", address.getTel());
						spout.put("ADDRESS_TABLE", i, "MOBILE", address.getMobile());
						spout.put("ADDRESS_TABLE", i, "FAX", address.getFax());
						spout.put("ADDRESS_TABLE", i, "EMAIL1", address.getEmail1());
						spout.put("ADDRESS_TABLE", i, "EMAIL2", address.getEmail2());
						spout.put("ADDRESS_TABLE", i, "EMAIL3", address.getEmail3());
						spout.put("ADDRESS_TABLE", i, "POSTAL_CODE", address.getPostalCode());
						spout.put("ADDRESS_TABLE", i, "DISTRICT", address.getDistrict());
						spout.put("ADDRESS_TABLE", i, "WARD", address.getWard());
						spout.put("ADDRESS_TABLE", i, "TOWNSHIP", address.getTownship());
						spout.put("ADDRESS_TABLE", i, "ADDRESS1", address.getAddress1());
						spout.put("ADDRESS_TABLE", i, "ADDRESS2", address.getAddress2());
						spout.put("ADDRESS_TABLE", i, "ADDRESS3", address.getAddress3());
						spout.put("ADDRESS_TABLE", i, "COUNTRY_CODE", address.getCountryCode());
						if (address.getCityIdOId() != null && !address.getCityIdOId().equals("")) {
							spout.put("ADDRESS_TABLE", i, "CITY", CacheHelper.getCacheByOid(address.getCityIdOId(), City.class).getCityCode());
						}
						else {
							spout.put("ADDRESS_TABLE", i, "CITY", address.getCityName());
						}
						spout.put("ADDRESS_TABLE", i, "WEB_SITE", address.getWebSite());
						HibernateUtil.evict(address);
					}
				}
			}
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * ACCOUNT_GET_ADDRESS_BY_MOBILE Kullanıcıya ait adres bilgisini verir.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_ADDRESS_BY_MOBILE)
	public SP getAddressByMobile(SP spin) throws KSPException {
		String mobile = spin.getAsString("MOBILE");
		String addressClass = spin.getAsString("ADDRESS_CLASS");
		int index = 0;
		SP spout = new SP();
		Session session = null;
		ListIterator iter = null;
		try {
			Address address = null;
			session = HibernateUtil.getSession();
			Query<?> query = session
			        .createQuery("select adress from Address as adress where adress.mobile =:mobile and adress.addressClass =:addressClass");
			query.setParameter("mobile", mobile);
			query.setParameter("addressClass", addressClass);
			iter = query.list().listIterator();
			while (iter.hasNext()) {
				address = (Address) iter.next();
				spout.put("ADDRESS_TABLE", index, "OID", address.getObjid());
				spout.put("ADDRESS_TABLE", index, "ADDRESS_CLASS", address.getAddressClass());
				spout.put("ADDRESS_TABLE", index, "REGISTRY_NO_OID", address.getRegistryNoOid());
				spout.put("ADDRESS_TABLE", index, "MBR_ID_OID", address.getMbrIdOid());
				spout.put("ADDRESS_TABLE", index, "ADDRESS_TYPE", address.getAddressType());
				spout.put("ADDRESS_TABLE", index, "ADDRESS1", address.getAddress1());
				spout.put("ADDRESS_TABLE", index, "ADDRESS2", address.getAddress2());
				spout.put("ADDRESS_TABLE", index, "ADDRESS3", address.getAddress3());
				spout.put("ADDRESS_TABLE", index, "DISTRICT", address.getDistrict());
				spout.put("ADDRESS_TABLE", index, "TOWNSHIP", address.getTownship());
				spout.put("ADDRESS_TABLE", index, "PROVINCE", address.getProvince());
				spout.put("ADDRESS_TABLE", index, "COUNTRY_CODE", address.getCountryCode());
				spout.put("ADDRESS_TABLE", index, "POSTAL_CODE", address.getPostalCode());
				spout.put("ADDRESS_TABLE", index, "STATE", address.getState());
				spout.put("ADDRESS_TABLE", index, "ZIP", address.getZip());
				spout.put("ADDRESS_TABLE", index, "TEL", address.getTel());
				spout.put("ADDRESS_TABLE", index, "FAX", address.getFax());
				spout.put("ADDRESS_TABLE", index, "MOBILE", address.getMobile());
				spout.put("ADDRESS_TABLE", index, "EMAIL1", address.getEmail1());
				spout.put("ADDRESS_TABLE", index, "EMAIL2", address.getEmail2());
				spout.put("ADDRESS_TABLE", index, "EMAIL3", address.getEmail3());
				spout.put("ADDRESS_TABLE", index, "CITY_ID_OID", address.getCityIdOId());
				spout.put("ADDRESS_TABLE", index, "CITY_NAME", address.getCityName());
				spout.put("ADDRESS_TABLE", index, "WARD", address.getWard());
				index++;
				HibernateUtil.evict(address);
			}
			return spout;
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * ACCOUNT_GET_ADDRESS_FOR_USER Kullanıcıya ait adres bilgisini verir.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_ADDRESS_FOR_USER)
	public SP getAddressForUser(SP spin) throws KSPException {
		String userCode = spin.getAsString("USER_CODE");
		String addressClass = spin.getAsString("ADDRESS_CLASS");
		SP spout = new SP();
		Session session = null;
		ListIterator iter = null;
		try {
			Address address = null;
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
			        "select adress from Address as adress where adress.mbrUserCode =:mbrUserCode and adress.addressClass =:addressClass");
			query.setParameter("mbrUserCode", userCode);
			query.setParameter("addressClass", addressClass);
			query.setMaxResults(1);
			iter = query.list().listIterator();
			if (iter.hasNext()) {
				address = (Address) iter.next();
			}

			if (address != null) {
				spout.put("OID", address.getObjid());
				spout.put("ADDRESS_CLASS", address.getAddressClass());
				spout.put("ADDRESS_TYPE", address.getAddressType());
				spout.put("ADDRESS1", address.getAddress1());
				spout.put("ADDRESS2", address.getAddress2());
				spout.put("ADDRESS3", address.getAddress3());
				spout.put("DISTRICT", address.getDistrict());
				spout.put("TOWNSHIP", address.getTownship());
				spout.put("PROVINCE", address.getProvince());
				spout.put("COUNTRY_CODE", address.getCountryCode());
				spout.put("POSTAL_CODE", address.getPostalCode());
				spout.put("STATE", address.getState());
				spout.put("ZIP", address.getZip());
				spout.put("TEL", address.getTel());
				spout.put("FAX", address.getFax());
				spout.put("MOBILE", address.getMobile());
				spout.put("EMAIL1", address.getEmail1());
				spout.put("EMAIL2", address.getEmail2());
				spout.put("EMAIL3", address.getEmail3());
				spout.put("CITY_ID_OID", address.getCityIdOId());
				spout.put("CITY_NAME", address.getCityName());
				spout.put("WARD", address.getWard());
				HibernateUtil.evict(address);
				return spout;
			}

		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * ACCOUNT_DELETE_ADDRESS Kullancıya ait adres bilgisini siler.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_DELETE_ADDRESS)
	public SP deleteAddress(SP spin) throws KSPException {
		String userCode = spin.getAsString("USER_CODE");
		String addressClass = spin.getAsString("ADDRESS_CLASS");

		Session session = null;
		Iterator iter = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
			        "select adress from Address as adress where adress.mbrUserCode =:mbrUserCode and adress.addressClass =:addressClass");
			query.setParameter("mbrUserCode", userCode);
			query.setParameter("addressClass", addressClass);
			query.setMaxResults(1);
			iter = query.iterate();
			Address adres = null;
			if (iter.hasNext())
				adres = (Address) iter.next();
			HibernateUtil.closeIterator(iter);
			if (adres != null) {
				adres.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(adres);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}

		return new SP();
	}

	/**
	 * Ülke kodu aracılığıyla bulunan oid bilgisini verir. ACCOUNT_GET_COUNTRY_OID
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_COUNTRY_OID)
	public SP getCountryOid(SP spin) throws KSPException {
		return getCountry(spin);
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_COUNTRY <br>
	 * <b>Amac: </b>Ulke bilgisini dondurur <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>COUNTRY_CODE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><br>
	 * COUNTRY_OID, COUNTRY_CODE, COUNTRY_DESC
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return sp Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_COUNTRY)
	public SP getCountry(SP sp) throws KSPException {
		if (!sp.existsAndNotBlank("COUNTRY_CODE")) {
			if (sp.existsKey("MSG_CHANNEL") && BaseConstants.CHANNEL_WEB == sp.get("MSG_CHANNEL").toInteger()) {
				sp.put("CITY_CODE", "");
				sp.put("CITY_DESC", "");
			}
			else
				throw new IllegalArgumentException("Parametre eksik veya hatali");
		}
		else {
			String countryCode = sp.getAsString("COUNTRY_CODE");
			Country country = AccountUtil.getCountry(countryCode);
			if (country != null) {
				sp.put("COUNTRY_OID", country.getObjid());
				sp.put("COUNTRY_DESC", country.getCountryDesc());
			}
		}
		return sp;
	}

	public static SP getCacheByOid(SP spin) throws KSPException {
		SP spout = new SP();
		Country country;
		String countryOid = spin.existsKey("COUNTRY_OID") ? spin.getAsString("COUNTRY_OID") : "";
		String countryCode = spin.existsKey("COUNTRY_CODE") ? spin.getAsString("COUNTRY_CODE") : "";
		if (StringUtils.isEmpty(countryCode))
			country = CacheHelper.getCacheByOid(countryOid, Country.class);
		else
			country = AccountUtil.getCountryByCode(countryCode);
		if (country != null) {
			spout.put("COUNTRY_CODE", country.getCountryCode());
			spout.put("COUNTRY_DESC", country.getCountryDesc());
		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_COUNTRIES <br>
	 * <b>Amac: </b>Tum ulke bilgilerini dondurur <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>[COUNTRY_TABLE]</b><br>
	 * COUNTRY_OBJID, COUNTRY_CODE, COUNTRY_DESC
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return sp Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_COUNTRIES)
	public SP getCountries(SP sp) throws KSPException {
		SP spout = new SP();
		try {
			Country country = null;
			Object[] countries = CacheHelper.getCacheAllByCacheName(Country.class);
			for (int i = 0; i < countries.length; i++) {
				country = (Country) countries[i];
				spout.put("COUNTRY_TABLE", i, "COUNTRY_OBJID", country.getObjid());
				spout.put("COUNTRY_TABLE", i, "COUNTRY_CODE", country.getCountryCode());
				spout.put("COUNTRY_TABLE", i, "COUNTRY_DESC", country.getCountryDesc());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_CITIES <br>
	 * <b>Amac: </b>Tum sehirleri dondurur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>[CITY_TABLE]</b><br>
	 * CITY_ID_OID, CITY_CODE, CITY_DESC
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_CITIES)
	public SP getAllCities(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			City city = null;
			Object[] cities = CacheHelper.getCacheAllByCacheName(City.class);
			for (int i = 0; i < cities.length; i++) {
				city = (City) cities[i];
				spout.put("CITY_TABLE", i, "CITY_ID_OID", city.getObjid());
				spout.put("CITY_TABLE", i, "CITY_CODE", city.getCityCode());
				spout.put("CITY_TABLE", i, "CITY_DESC", city.getCityDesc());
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_COUNTIES_BY_CITY_CODE <br>
	 * <b>Amac: </b>Sehrin tum ilcelerini dondurur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>CITY_OBJID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>[COUNTY_TABLE]</b><br>
	 * COUNTY_CODE, COUNTY_DESC, COUNTY_ID_OID <br>
	 * <b>Input: </b>CITY_CODE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>[COUNTY_TABLE]</b><br>
	 * COUNTY_ID_OID, COUNTY_CODE, COUNTY_DESC
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_COUNTIES_BY_CITY_CODE)
	public SP getCountiesByCityCode(SP spin) throws KSPException {
		return getCounties(spin);
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_COUNTIES <br>
	 * <b>Amac: </b>Sehrin tum ilcelerini dondurur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>CITY_ID_OID veya CITY_CODE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>[COUNTY_TABLE]</b><br>
	 * COUNTY_CODE, COUNTY_DESC, COUNTY_ID_OID <br>
	 * <b>Input: </b>CITY_CODE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>[COUNTY_TABLE]</b><br>
	 * COUNTY_ID_OID, COUNTY_CODE, COUNTY_DESC
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_COUNTIES)
	public SP getCounties(SP sp) throws KSPException {
		SP spOut = new SP();
		try {
			String cityOid = sp.existsAndNotEmpty("CITY_ID_OID") ? sp.getAsString("CITY_ID_OID") : null;
			String cityCode = sp.existsAndNotEmpty("CITY_CODE") ? sp.getAsString("CITY_CODE") : null;
			County county = null;
			List list = null;
			if (null != cityOid)
				list = getCountiesByCityOid(cityOid);
			else if (null != cityCode)
				list = getCountiesByCityCode(cityCode);
			else
				throw new IllegalArgumentException("Parameter cannot be null");
			for (int i = 0; i < list.size(); i++) {
				county = (County) list.get(i);
				spOut.put("COUNTY_TABLE", i, "COUNTY_ID_OID", county.getObjid());
				spOut.put("COUNTY_TABLE", i, "COUNTY_CODE", county.getCountyCode());
				spOut.put("COUNTY_TABLE", i, "COUNTY_DESC", county.getCountyDesc());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/**
	 * Gets County by cityCode and countyCode
	 * 
	 * @param cityCode
	 * @param countyCode
	 * @return County
	 */
	public static List getCountiesByCityOid(String cityOid) {

		if (null == cityOid)
			throw new IllegalArgumentException("Parameter cannot be null");
		ArrayList countyList = new ArrayList();
		Object[] arr = CacheHelper.getCacheAllByCacheName(County.class);
		County county = null;
		for (int i = 0; i < arr.length; i++) {
			county = (County) arr[i];
			if (cityOid.equals(county.getCity().getObjid()))
				countyList.add(county);
		}
		return countyList;
	}

	/**
	 * Gets County list by cityCode
	 * 
	 * @param cityCode
	 * @return County
	 */
	public static List getCountiesByCityCode(String cityCode) {

		if (null == cityCode)
			throw new IllegalArgumentException("Parameter cannot be null");
		ArrayList countyList = new ArrayList();
		Object[] arr = CacheHelper.getCacheAllByCacheName(County.class);
		County county = null;
		for (int i = 0; i < arr.length; i++) {
			county = (County) arr[i];
			if (cityCode.equals(county.getCity().getCityCode()))
				countyList.add(county);
		}
		return countyList;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_COUNTY_BY_CODE <br>
	 * <b>Amac: </b>Ilce bilgisini dondurur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>COUNTY_CODE, CITY_CODE (optional) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><br>
	 * COUNTY_CODE, COUNTY_DESC
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_COUNTY_BY_CODE)
	public SP getCountyByCode(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			if (!spin.existsKey("COUNTY_CODE")) {
				if (spin.existsKey("MSG_CHANNEL") && BaseConstants.CHANNEL_WEB == spin.get("MSG_CHANNEL").toInteger()) {
					spOut.put("COUNTY_CODE", "");
					spOut.put("COUNTY_DESC", "");
				}
				else
					throw new IllegalArgumentException("Eksik parametre girildi");
			}
			else {
				String cityCode = spin.existsKey("CITY_CODE") ? spin.getAsString("CITY_CODE") : "";
				String countyCode = spin.getAsString("COUNTY_CODE");
				County county = CacheUtil.getCountyByCityAndCountyCode(cityCode, countyCode);
				if (county != null) {
					spOut.put("COUNTY_CODE", county.getCountyCode());
					spOut.put("COUNTY_DESC", county.getCountyDesc());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/**
	 * Il bilgisi dondurur ACCOUNT_GET_CITY_BY_CODE input : CITY_CODE output : CITY_DESC
	 * 
	 * @param sp
	 * @return @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_CITY_BY_CODE)
	public SP getCityByCode(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			if (!spin.existsAndNotBlank("CITY_CODE")) {
				if (spin.existsKey("MSG_CHANNEL") && BaseConstants.CHANNEL_WEB == spin.get("MSG_CHANNEL").toInteger()) {
					spOut.put("CITY_CODE", "");
					spOut.put("CITY_DESC", "");
				}
				else
					throw new IllegalArgumentException("Parametre eksik veya hatali");
			}
			else {

				String cityCode = spin.getAsString("CITY_CODE");

				City city = AccountUtil.getCityByCode(cityCode);
				if (city != null) {
					spOut.put("CITY_CODE", city.getCityCode());
					spOut.put("CITY_DESC", city.getCityDesc());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/**
	 * ACCOUNT_GET_INV_ADDRESS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INV_ADDRESS)
	public SP getInvAddress(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator iter = null;
		try {
			session = HibernateUtil.getSession();

			String regNoOid = spin.existsKey("INV_OID") ? spin.getAsString("INV_OID")
			        : AccountUtil.getInvestorByRegNo(spin.getAsString("REGISTRY_NO")).getObjid();
			String addressType = spin.existsKey("ADDRESS_TYPE") ? spin.getAsString("ADDRESS_TYPE") : KSPConstants.ADRES_WEB;

			Query<?> query = session.createQuery("select addr from Address addr where " +
			        "addr.registryNoOid = :registryNoOid and addr.addressClass = :addressType");

			query.setParameter("registryNoOid", regNoOid);
			query.setParameter("addressType", addressType);
			iter = query.iterate();
			if (iter.hasNext()) {
				Address webAddr = (Address) iter.next();

				spout.put("OID", webAddr.getObjid());
				spout.put("ADDRESS_CLASS", webAddr.getAddressClass());
				spout.put("ADDRESS_TYPE", webAddr.getAddressType());
				spout.put("ADDRESS1", webAddr.getAddress1());
				spout.put("ADDRESS2", webAddr.getAddress2());
				spout.put("ADDRESS3", webAddr.getAddress3());
				spout.put("DISTRICT", webAddr.getDistrict());
				spout.put("TOWNSHIP", webAddr.getTownship());
				spout.put("PROVINCE", webAddr.getProvince());
				spout.put("COUNTRY_CODE", webAddr.getCountryCode());
				spout.put("POSTAL_CODE", webAddr.getPostalCode());
				spout.put("STATE", webAddr.getState());
				spout.put("ZIP", webAddr.getZip());
				spout.put("TEL", StringUtils.defaultString(webAddr.getTel(), ""));
				spout.put("FAX", StringUtils.defaultString(webAddr.getFax(), ""));
				spout.put("MOBILE", StringUtils.defaultString(webAddr.getMobile(), ""));
				spout.put("EMAIL1", StringUtils.defaultString(webAddr.getEmail1(), ""));
				spout.put("EMAIL2", webAddr.getEmail2());
				spout.put("EMAIL3", webAddr.getEmail3());
				spout.put("CITY_ID_OID", webAddr.getCityIdOId());
				City city = CacheHelper.getCacheByOid(webAddr.getCityIdOId(), City.class);
				spout.put("CITY_NAME", StringUtils.equals(webAddr.getCountryCode(), "TR") ?
				        (city == null ? "" : city.getCityDesc()) : webAddr.getCityName());
				spout.put("WARD", StringUtils.equals(webAddr.getCountryCode(), "TR") ? webAddr.getWard() : webAddr.getState());
				spout.put("HAS_WEB_ADDRESS", true);
				spout.put("MOBILE_TOKEN", webAddr.getMobileToken());
				HibernateUtil.evict(webAddr);
			}
			else {
				throw new KSPException(ErrorConstants.YT105_errorCode, "İlgili sicilin ADDRESSES tablosunda kaydı yok.");

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_INVESTOR_ADDRESS_FOR_IVR)
	public SP updateInvestorAddressForIVR(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String messageID = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID);
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String registryNo = spIn.getAsStringNotFound("REGISTRY_NO");
			String mernis = spIn.getAsStringNotFound("MERNIS");
			String mobile = spIn.getAsStringNotFound("MOBILE");
			String email = spIn.getAsStringNotFound("EMAIL");

			if (StringUtils.isBlank(registryNo) && StringUtils.isBlank(mernis))
				throw new KSPException(ErrorConstants.WS027_errorCode, "Sicil No veya TCKN bilgisi zorunludur.");

			if (StringUtils.isBlank(mobile) && StringUtils.isBlank(email))
				throw new KSPException(ErrorConstants.WS028_errorCode, "Eposta adresi veya cep telefonu bilgisi zorunludur.");

			if (StringUtils.isNotBlank(mobile) && StringUtils.isNotBlank(email))
				throw new KSPException(ErrorConstants.WS029_errorCode, "Aynı anda hem Eposta adresi hem de cep telefonu numaranızı güncelleyemezsiniz");

			boolean isUpdateMobileNumber = StringUtils.isNotBlank(mobile);
			if (isUpdateMobileNumber) {
				Pattern p = Pattern.compile(MOBIL_REG_EX);
				Matcher m = p.matcher(mobile);
				if (!m.matches())
					throw new KSPException(ErrorConstants.TH035_errorCode, "Cep Telefonu en az 10, en fazla 14 nümerik değerden oluşmalıdır.");
			}
			else {
				Pattern p = Pattern.compile(EMAIL_REG_EX);
				Matcher m = p.matcher(email);
				if (!m.matches())
					throw new KSPException(ErrorConstants.F007_errorCode, "E-mail adresi normlara uygun olmalıdır");
			}

			SP investorSP = new SP();
			investorSP.put("REGISTRY_NO", registryNo);
			investorSP.put("MERNIS", mernis);
			investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_INFO);
			investorSP = ServiceExecuter.execute(investorSP);
			if (!investorSP.existsAndNotBlank("INV_OID"))
				throw new KSPException(ErrorConstants.YB02_errorCode, "Yatırımcı sicil no sistemde tanımlı olmalıdır.");

			Investor investor = session.get(Investor.class, investorSP.getAsString("INV_OID"));

			// WS014, WS015
			checkInvestorContactInfoIsUnique(email, mobile, String.valueOf(investor.getRegistryNo()));

			TempAddress tempAddress = new TempAddress();
			tempAddress.setInvestor(investor);
			tempAddress.setAddressType(KSPConstants.ADRES_WEB);
			tempAddress.setAddressClass(KSPConstants.ADRES_WEB);
			tempAddress.setOpStat(KSPConstants.OP_STAT_GIRIS);
			tempAddress.setAdnksCheck(KSPConstants.ADRESS_ADNKS_NO);
			tempAddress.setEntryMsgIdOid(messageOid);
			tempAddress.setEntryMsgSeqNo(BigDecimal.ONE);
			tempAddress.setEntryDate(new MKKDateTime(true).getTime());

			if (isUpdateMobileNumber)
				tempAddress.setMobile(mobile);
			else
				tempAddress.setEmail1(email);

			session.save(tempAddress);
			session.flush();

			// Update mobile, send SMS
			if (isUpdateMobileNumber) {
				String smsTemplateCode = CacheUtil.getGeneralParamValue(AccountConstants.GENERAL_PARAM_IVR_UPDATE_ADDRESS_SMS_TEMP_CODE, "");
				String smsMessage = CacheUtil.getGeneralParamValue(AccountConstants.GENERAL_PARAM_IVR_UPDATE_ADDRESS_SMS_MESSAGE,
				        "Cep telefonu bilginizi değiştirmek için kullanabileceğiniz onay kodunuz:");

				SP sendConfirmationCodeBySMS = new SP();
				sendConfirmationCodeBySMS.put("CHANNEL", KSPConstants.CHANNEL_SMS);
				sendConfirmationCodeBySMS.put("TO_ADDRESS", mobile);
				sendConfirmationCodeBySMS.put("SUBJECT", KSPConstants.NOTIF_SUBJECT_UPDATE_ADDRESS);
				sendConfirmationCodeBySMS.put("SYNC_SEND", true);
				sendConfirmationCodeBySMS.put("MESSAGE", smsMessage + messageID);
				if (StringUtils.isNotBlank(smsTemplateCode)) {
					sendConfirmationCodeBySMS.put("TEMPLATE_CODE", smsTemplateCode);
					sendConfirmationCodeBySMS.put("SERVICE_PARAM_LIST", 0, "PARAM_KEY", "CONFIRMATION_CODE");
					sendConfirmationCodeBySMS.put("SERVICE_PARAM_LIST", 0, "PARAM_VALUE", messageID);
				}

				sendConfirmationCodeBySMS.setServiceName(MksServiceEnum.MKK_SEND_MESSAGE);
				ServiceExecuter.execute(sendConfirmationCodeBySMS);
			}
			else {
				String emailTemplateCode = CacheUtil.getGeneralParamValue(AccountConstants.GENERAL_PARAM_IVR_UPDATE_ADDRESS_EMAIL_TEMP_CODE, "");
				String emailMessage = CacheUtil.getGeneralParamValue(AccountConstants.GENERAL_PARAM_IVR_UPDATE_ADDRESS_EMAIL_MESSAGE,
				        "Elektronik posta bilginizi değiştirmek için kullanabileceğiniz onay kodunuz:");

				SP sendConfirmationCodeByEmail = new SP();
				sendConfirmationCodeByEmail.put("CHANNEL", KSPConstants.CHANNEL_EMAIL);
				sendConfirmationCodeByEmail.put("TO_ADDRESS", email);
				sendConfirmationCodeByEmail.put("EMAIL_SUBJECT", "MKK Onay Kodu Bildirimi");
				sendConfirmationCodeByEmail.put("SUBJECT", KSPConstants.NOTIF_SUBJECT_UPDATE_ADDRESS);
				sendConfirmationCodeByEmail.put("SYNC_SEND", true);
				sendConfirmationCodeByEmail.put("MESSAGE", emailMessage + messageID);
				if (StringUtils.isNotBlank(emailTemplateCode)) {
					sendConfirmationCodeByEmail.put("TEMPLATE_CODE", emailTemplateCode);
					sendConfirmationCodeByEmail.put("SERVICE_PARAM_LIST", 0, "PARAM_KEY", "CONFIRMATION_CODE");
					sendConfirmationCodeByEmail.put("SERVICE_PARAM_LIST", 0, "PARAM_VALUE", messageID);
				}
				sendConfirmationCodeByEmail.setServiceName(MksServiceEnum.MKK_SEND_MESSAGE);
				ServiceExecuter.execute(sendConfirmationCodeByEmail);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CONFIRM_INVESTOR_ADDRESS_UPDATE_FOR_IVR)
	public SP confirmInvestorAddressUpdateForIVR(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String confirmationCode = spIn.getAsString("CONFIRMATION_CODE");
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String registryNo = spIn.getAsStringNotFound("REGISTRY_NO");
			String mernis = spIn.getAsStringNotFound("MERNIS");

			if (StringUtils.isBlank(registryNo) && StringUtils.isBlank(mernis))
				throw new KSPException(ErrorConstants.WS027_errorCode, "Sicil No veya TCKN bilgisi zorunludur.");

			SP investorSP = new SP();
			investorSP.put("REGISTRY_NO", registryNo);
			investorSP.put("MERNIS", mernis);
			investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_INFO);
			investorSP = ServiceExecuter.execute(investorSP);
			if (!investorSP.existsAndNotBlank("INV_OID"))
				throw new KSPException(ErrorConstants.YB02_errorCode, "Yatırımcı sicil no sistemde tanımlı olmalıdır.");

			registryNo = investorSP.getAsString("REG_NO");
			String registryNoOid = investorSP.getAsString("INV_OID");

			// TempAddress
			StringBuilder tempAddressQueryBuilder = new StringBuilder();
			tempAddressQueryBuilder.append("select tempAddress from TempAddress tempAddress,  Message mes");
			tempAddressQueryBuilder.append(" where mes.objid = tempAddress.entryMsgIdOid");
			tempAddressQueryBuilder.append("   and mes.messageId = :messageId");
			tempAddressQueryBuilder.append("   and tempAddress.investor.objid = :registryNoOid");

			Query tempAddressQuery = session.createQuery(tempAddressQueryBuilder.toString());
			tempAddressQuery.setParameter("messageId", confirmationCode);
			tempAddressQuery.setParameter("registryNoOid", registryNoOid);
			List<TempAddress> tempAddressList = tempAddressQuery.list();
			if (tempAddressList == null || tempAddressList.size() == 0)
				throw new KSPException(ErrorConstants.TM528_errorCode, "Onaylanmak istenen adres bulunamamıştır.");

			TempAddress tempAddress = tempAddressList.get(0);
			
			// WS014, WS015
			checkInvestorContactInfoIsUnique(tempAddress.getEmail1(), tempAddress.getMobile(), registryNo);

			// Current Address
			Query addressQuery = session.createQuery("select address from Address address where address.addressClass = 'W' and address.registryNoOid = :registryNoOid");
			addressQuery.setParameter("registryNoOid", registryNoOid);
			List<Address> addressList = addressQuery.list();
			if (addressList == null || addressList.size() == 0)
				throw new KSPException(ErrorConstants.TH147_errorCode, "Web yatırımcı adres bilgisi bulunamamıştır.");
			
			Address currentAddress = addressList.get(0);

			if (StringUtils.isNotBlank(tempAddress.getMobile()))
				currentAddress.setMobile(tempAddress.getMobile());

			if (StringUtils.isNotBlank(tempAddress.getEmail1()))
				currentAddress.setEmail1(tempAddress.getEmail1());

			// Update Address
			session.save(currentAddress);

			// Update TempAddress
			tempAddress.setApproveMsgIdOid(messageOid);
			tempAddress.setApproveMsgSeqNo(BigDecimal.ONE);
			tempAddress.setOpStat(KSPConstants.OP_STAT_ONAY);
			session.save(tempAddress);
			session.flush();
			
			// Add address log
			AccountUtil.createAddressesLogs("", currentAddress,
			        tempAddress.getEntryMsgIdOid(), tempAddress.getApproveMsgIdOid(),
			        null, tempAddress.getEntryMsgSeqNo(), tempAddress.getApproveMsgSeqNo());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_INV_WEB_ADDRESS <br>
	 * <b>Amac: </b>Yatırımcıya ait web-adres bilgisini döner. Eğer web adresi yoksa adres bilgisini döndürür (PRT-13708) <br>
	 * <b>Spec: </b> <br>
	 * <b>Input: </b>INV_OID veya REGISTRY_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>ADDRESS_CLASS, ADDRESS_TYPE, ADDRESS1, ADDRESS2,ADDRESS3, DISTRICT, TOWNSHIP, PROVINCE, COUNTRY_CODE, POSTAL_CODE, STATE,ZIP,TEL,FAX, MOBILE, EMAIL1, EMAIL2,
	 * EMAIL3,CITY_ID_OID,CITY_NAME,HAS_WEB_ADDRESS
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INV_WEB_ADDRESS)
	public SP getInvWebAddress(SP spin) throws KSPException {
		SP spout = null;
		try {

			String regNoOid = spin.existsKey("INV_OID") ? spin.getAsString("INV_OID")
			        : AccountUtil.getInvestorByRegNo(spin.getAsString("REGISTRY_NO")).getObjid();

			return getInvAddress(new SP().put("INV_OID", regNoOid).put("ADDRESS_TYPE", KSPConstants.ADRES_WEB));

		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * ACCOUNT_GET_INV_WEB_ADDRESS_BY_IVR Yatırımcıya ait web-adres bilgisini döner. Eğer web adresi yoksa adres bilgisini döndürür (PRT-13708)
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INV_WEB_ADDRESS_BY_IVR)
	public SP getInvWebAddressByIvr(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator iter = null;
		try {
			session = HibernateUtil.getSession();

			String regNoOid = spin.existsKey("INV_OID") ? spin.getAsString("INV_OID")
			        : AccountUtil.getInvestorByRegNo(spin.getAsString("REGISTRY_NO"), null).getObjid();

			Query<?> query = session.createQuery("select addr  from Address addr where " +
			        "addr.registryNoOid = :registryNoOid and addr.addressClass = :addressType");

			query.setParameter("registryNoOid", regNoOid);
			query.setParameter("addressType", KSPConstants.ADRES_WEB);
			spout.put("HAS_WEB_ADDRESS", false);
			iter = query.iterate();
			if (iter.hasNext()) {
				Address webAddr = (Address) iter.next();

				spout.put("MOBILE", StringUtils.defaultString(webAddr.getMobile(), ""));
				spout.put("EMAIL1", StringUtils.defaultString(webAddr.getEmail1(), ""));
				spout.put("HAS_WEB_ADDRESS", true);
			}
			else {
				spout.put("MOBILE", "");
				spout.put("EMAIL1", "");
			}
			query = session.createQuery("select addr  from Address addr where " +
			        "addr.registryNoOid = :registryNoOid and addr.addressClass =:addressType");

			query.setParameter("registryNoOid", regNoOid);
			query.setParameter("addressType", KSPConstants.ADRES_IRTIBAT);
			iter = query.iterate();

			if (iter.hasNext()) {
				Address addr = (Address) iter.next();

				spout.put("OID", addr.getObjid());
				spout.put("ADDRESS_CLASS", addr.getAddressClass());
				spout.put("ADDRESS_TYPE", addr.getAddressType());
				spout.put("ADDRESS1", addr.getAddress1());
				spout.put("ADDRESS2", addr.getAddress2());
				spout.put("ADDRESS3", addr.getAddress3());
				spout.put("DISTRICT", addr.getDistrict());
				spout.put("TOWNSHIP", addr.getTownship());
				spout.put("PROVINCE", addr.getProvince());
				spout.put("COUNTRY_CODE", addr.getCountryCode());
				spout.put("POSTAL_CODE", addr.getPostalCode());
				spout.put("STATE", addr.getState());
				spout.put("ZIP", addr.getZip());
				spout.put("TEL", StringUtils.defaultString(addr.getTel(), ""));
				spout.put("FAX", StringUtils.defaultString(addr.getFax(), ""));
				spout.put("CITY_ID_OID", addr.getCityIdOId());
				spout.put("COUNTY_DESC",
				        addr.getCountryCode().equals("TR") ? AccountUtil
				                .getCountyByCode((CacheHelper.getCacheByOid(addr.getCityIdOId(), City.class).getCityCode()), addr.getTownship())
				                .getCountyDesc() : "");
				spout.put("CITY_NAME", addr.getCountryCode().equals("TR") ? CacheHelper.getCacheByOid(addr.getCityIdOId(), City.class).getCityDesc()
				        : addr.getCityName());
				spout.put("WARD", addr.getCountryCode().equals("TR") ? addr.getWard() : addr.getState());

			}
			else
				throw new KSPException("İlgili sicilin ADDRESSES tablosunda kaydı yok.");

			if (spin.existsKey("CHANNEL") && spin.getAsString("CHANNEL").equals(String.valueOf(BaseConstants.CHANNEL_IVR))) {
				spout.put("ADDRESS_TABLE", 0, "OID", spout.getAsString("OID"));
				spout.put("ADDRESS_TABLE", 0, "CONTACT", spout.getAsString("ADDRESS_CLASS").equals(ADRES_IRTIBAT) ? "Y" : "N");
				spout.put("ADDRESS_TABLE", 0, "ADDRESS_TYPE", spout.getAsString("ADDRESS_TYPE"));
				spout.put("ADDRESS_TABLE", 0, "ADDRESS1", spout.getAsString("ADDRESS1"));
				spout.put("ADDRESS_TABLE", 0, "ADDRESS2", spout.getAsString("ADDRESS2"));
				spout.put("ADDRESS_TABLE", 0, "ADDRESS3", spout.getAsString("ADDRESS3"));
				spout.put("ADDRESS_TABLE", 0, "DISTRICT", spout.getAsString("DISTRICT"));
				spout.put("ADDRESS_TABLE", 0, "TOWNSHIP", spout.getAsString("TOWNSHIP"));
				spout.put("ADDRESS_TABLE", 0, "PROVINCE", spout.getAsString("PROVINCE"));
				spout.put("ADDRESS_TABLE", 0, "COUNTRY_CODE", spout.getAsString("COUNTRY_CODE"));
				spout.put("ADDRESS_TABLE", 0, "POSTAL_CODE", spout.getAsString("POSTAL_CODE"));
				spout.put("ADDRESS_TABLE", 0, "STATE", spout.getAsString("STATE"));
				spout.put("ADDRESS_TABLE", 0, "ZIP", spout.getAsString("ZIP"));
				spout.put("ADDRESS_TABLE", 0, "TEL", spout.getAsString("TEL"));
				spout.put("ADDRESS_TABLE", 0, "PHONE", spout.getAsString("TEL"));
				spout.put("ADDRESS_TABLE", 0, "FAX", spout.getAsString("FAX"));
				spout.put("ADDRESS_TABLE", 0, "MOBILE", spout.getAsString("MOBILE"));
				spout.put("ADDRESS_TABLE", 0, "EMAIL", spout.getAsString("EMAIL1"));
				spout.put("ADDRESS_TABLE", 0, "CITY_ID_OID", spout.getAsString("CITY_ID_OID"));
				spout.put("ADDRESS_TABLE", 0, "CITY_NAME", spout.getAsString("CITY_NAME"));
				spout.put("ADDRESS_TABLE", 0, "CITY", spout.getAsString("CITY_NAME"));
				spout.put("ADDRESS_TABLE", 0, "WARD", spout.getAsString("WARD"));
				spout.put("ADDRESS_TABLE", 0, "HAS_WEB_ADDRESS", spout.getAsString("HAS_WEB_ADDRESS"));
			}

			return spout;
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b> - <br>
	 * <b>Amac: </b> Bildirim için üye adres detayını döndürür. <br>
	 * <b>Spect: </b> - <br>
	 * <b>Input: </b> -
	 * </ul>
	 * 
	 * @param accounts kaydının objidsi.
	 * @return hasBalance
	 * @throws KSPException
	 */
	public static SP getMbrAddrDetail(String mbrOid) throws KSPException {

		SP spOut = new SP();
		Iterator addressIt = null;
		try {
			addressIt = AccountUtil.getAddressesByMbrOid(mbrOid).iterator();
			while (addressIt.hasNext()) {
				Address address = (Address) addressIt.next();
				if (ADRES_IRTIBAT.equals(address.getAddressClass())) {
					String addressStr = null != address.getAddress1() ? address.getAddress1() + " " : "";
					addressStr += null != address.getAddress2() ? address.getAddress2() + " " : "";
					addressStr += null != address.getAddress3() ? address.getAddress3() + " " : "";
					addressStr += null != address.getWard() ? address.getWard() + " " : "";
					addressStr += null != address.getDistrict() ? address.getDistrict() + " " : "";

					spOut.put("ADDRESS", addressStr.trim());

					City city = null;
					if (null != address.getCityIdOId()) {
						city = CacheHelper.getCacheByOid(address.getCityIdOId(), City.class);
					}

					if (null != city) {
						if (null != address.getTownship()) {
							County county = AccountUtil.getCountyByCode(city.getCityCode(), address.getTownship());
							if (null != county) {
								spOut.put("COUNTY", county.getCountyDesc());
							}
						}
						spOut.put("CITY", city.getCityDesc());
					}

					if (null != address.getCountryCode()) {
						Country country = AccountUtil.getCountry(address.getCountryCode());
						if (null != country) {
							spOut.put("COUNTRY", country.getCountryDesc());
						}
					}

					if (null != address.getPostalCode() && !"".equals(address.getPostalCode())) {
						spOut.put("POSTAL_CODE", address.getPostalCode());
					}

					break;
				}
			}
		}
		finally {
			HibernateUtil.closeIterator(addressIt);
		}
		return spOut;
	}

	/**
	 * ACCOUNT_SET_WEB_ADDRESS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_SET_WEB_ADDRESS)
	public SP setWebAddress(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator iter = null;
		boolean isCreated = false;

		String regNoOid = spin.getAsString("USERCODE_OID");
		String addressClass = spin.existsKey("ADDRESS_CLASS") ? spin.getAsString("ADDRESS_CLASS") : ADRES_WEB;
		String addressType = spin.existsKey("ADDRESS_TYPE") ? spin.getAsString("ADDRESS_TYPE") : "";
		String tel = spin.existsKey("TEL") ? spin.getAsString("TEL") : "";
		String fax = spin.existsKey("FAX") ? spin.getAsString("FAX") : "";
		String mobile = spin.existsKey("MOBILE") ? spin.getAsString("MOBILE") : "";
		String email1 = spin.existsKey("EMAIL1") ? spin.getAsString("EMAIL1") : "";
		String email2 = spin.existsKey("EMAIL2") ? spin.getAsString("EMAIL2") : "";
		String email3 = spin.existsKey("EMAIL3") ? spin.getAsString("EMAIL3") : "";

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select addr from Address addr " +
			        "where addr.registryNoOid = :registryNoOid " +
			        "and addr.addressClass = 'W' ");

			query.setParameter("registryNoOid", regNoOid);
			iter = query.iterate();
			Address webAddr = null;

			if (iter.hasNext()) {
				webAddr = (Address) iter.next();
				isCreated = true;
			}
			else
				webAddr = new Address();

			if (isCreated) {
				webAddr.setRegistryNoOid(regNoOid);
				webAddr.setAddressClass(addressClass);
				webAddr.setAddressType(addressType);
				webAddr.setTel(tel);
				webAddr.setFax(fax);
				webAddr.setMobile(mobile);
				webAddr.setEmail1(email1);
				webAddr.setEmail2(email2);
				webAddr.setEmail3(email3);

				session.update(webAddr);
			}
			else {
				query = session.createQuery("select addr from Address addr " +
				        "where addr.registryNoOid = :registryNoOid " +
				        "and addr.addressClass = 'I' ");
				query.setParameter("registryNoOid", regNoOid);
				iter = query.iterate();
				if (iter.hasNext()) {
					webAddr = (Address) iter.next();
				}

				webAddr.setAddressClass(addressClass);
				webAddr.setAddressType(addressType);
				webAddr.setTel(tel);
				webAddr.setFax(fax);
				webAddr.setMobile(mobile);
				webAddr.setEmail1(email1);
				webAddr.setEmail2(email2);
				webAddr.setEmail3(email3);
				session.save(webAddr);
			}

			if (isCreated)
				MkkLogger.log(MkkLevel.INFO, " Sicil no oidsi " + regNoOid + " olan yatirimcinin yaratilan web_adresses oid " + webAddr.getObjid());
			else
				MkkLogger.log(MkkLevel.INFO, " Sicil no oidsi " + regNoOid + " olan yatirimcinin guncellenen web_adresses oid " + webAddr.getObjid());

			AccountUtil.createAddressesLogs(null, webAddr, null, spin.getAsString("MESSAGE_OID"), null, null, new BigDecimal("1"));

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			if (e instanceof ConstraintViolationException
			        && ErrorConstants.DB_UNIQUE_CONSTRAINT_VIOLATION_ERROR_CODE == ((ConstraintViolationException) e).getErrorCode()) {
				throw new KSPException(ErrorConstants.WS012_errorCode,
				        "Girilen cep telefonu numarası için tanımlama yapılmıştır, aynı numara tekrar kullanılamaz.");
			}
			else
				ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}
		return spout;
	}

	/**
	 * ACCOUNT_SET_WEB_ADDRESS_FROM_IADRESS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_SET_WEB_ADDRESS_FROM_IADRESS)
	public SP copyIAddressToWadres(SP spin) throws KSPException {
		Session session = null;
		Iterator iter = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();

			String regNoOid = spin.existsKey("INV_OID") ? spin.getAsString("INV_OID")
			        : AccountUtil.getInvestorByRegNo(spin.getAsString("REGISTRY_NO")).getObjid();

			Query<?> query = session.createQuery("select addr from Address addr where " +
			        "addr.registryNoOid = :registryNoOid and addr.addressClass = 'W'");

			query.setParameter("registryNoOid", regNoOid);
			iter = query.iterate();
			if (iter.hasNext()) {
				return outSp;
			}
			else {
				query = session.createQuery("select addr from Address addr where " +
				        "addr.registryNoOid = :registryNoOid and addr.addressClass = 'I'");
				query.setParameter("registryNoOid", regNoOid);
				iter = query.iterate();

				if (iter.hasNext()) {
					Address addr = (Address) iter.next();

					Address kaddr = (Address) SerializationHelper.clone(addr);
					kaddr.setAddressClass("W");
					kaddr.setLastChangeDate(null);
					if (!StringUtils.isBlank(addr.getMobile()) && !addr.getMobile().matches("[0][5][0-9]{9}")) {
						kaddr.setMobile("");
					}
					if (!StringUtils.isBlank(addr.getEmail1()) && !addr.getEmail1().matches(EMAIL_REG_EX)) {
						kaddr.setEmail1("");
					}
					session.save(kaddr);
					session.flush();
				}
				else
					throw new KSPException("İlgili sicilin ADDRESSES tablosunda kaydı yok.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}
		return outSp;
	}

	@RemoteService
	@MksService(serviceName = MksServiceEnum.EYATIRIMCI_CHECK_INVESTOR_CONTACT_INFO)
	public SP checkInvestorContactInfo(SP spin) throws KSPException {
		SP outSp = new SP();

		String registryNo = spin.getAsString("REGISTRY_NO");
		String email = spin.getAsStringNotFound("EMAIL");
		String mobile = spin.getAsStringNotFound("MOBILE");

		if (StringUtils.isNotBlank(email) || StringUtils.isNotBlank(mobile))
			checkInvestorContactInfoIsUnique(email, mobile, registryNo);

		outSp.put("RESULT", true);
		return outSp;
	}

	/**
	 * <b>Servis adi: </b>EYATIRIMCI_UPDATE_INVESTOR_INFORMATION <br>
	 * <b>Amac: </b>Yatırımcının kontak ve karşılama mesaj bilgileri güncellenir. <br>
	 * <b>Input: </b>REGISTRY_NO, MOBILE_NO , EMAIL, NEW_GREETING_MESSAGE,KFS_USER <br>
	 * <b>Output: </b>RESULT
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.EYATIRIMCI_UPDATE_INVESTOR_INFORMATION)
	public SP updateInvestorInformation(SP spin) throws KSPException {
		SP out = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String registryNo         = spin.getAsStringNotFound("REGISTRY_NO");
			String mobileNo           = spin.getAsStringNotFound("MOBILE_NO");
			String email              = spin.getAsStringNotFound("EMAIL");
			String mobileToken        = spin.getAsStringNotFound("MOBILE_TOKEN");
			String newGreetingMessage = spin.getAsStringNotFound("NEW_GREETING_MESSAGE");

			out.put("RESULT", false);

			if (StringUtils.isBlank(registryNo))
				throw new KSPException(ErrorConstants.YT007_errorCode, "Eksik parametre REGISTRY_NO");

			Investor investor = AccountUtil.getInvestorByRegNo(registryNo, null);

			if (investor == null)
				throw new KSPException(ErrorConstants.YB02_errorCode, "Yatırımcı sicil no sistemde tanımlı olmalıdır.");

			if (StringUtils.isNotBlank(mobileNo) || StringUtils.isNotBlank(email) || StringUtils.isNotBlank(mobileToken)) {
				// W adresi yoksa I adresinden olustur.
				SP wAdres = new SP().setServiceName(MksServiceEnum.ACCOUNT_SET_WEB_ADDRESS_FROM_IADRESS).put("INV_OID", investor.getObjid());
				
				ServiceExecuter.executeInNewTx(wAdres);

				Query<Address> queryAddress = session.createQuery("select addr from Address addr where addr.registryNoOid = :registryNoOid and addr.addressClass = 'W' ");
				queryAddress.setParameter("registryNoOid", investor.getObjid());

				List<Address> addressList = queryAddress.list();

				if (!addressList.isEmpty()) {
					Address address = addressList.get(0);
					
					if (StringUtils.isNotBlank(mobileNo)) {
						Pattern p = Pattern.compile(MOBIL_REG_EX);
						Matcher m = p.matcher(mobileNo);
						if (!m.matches())
							throw new KSPException(ErrorConstants.TH035_errorCode,
							        "Cep Telefonu en az 10, en fazla 14 nümerik değerden oluşmalıdır. Örnek1: 5357654321 Örnek2: 05357654321 Örnek3: 00905357654321");
						else
							address.setMobile(mobileNo);
					}
					
					if (StringUtils.isNotBlank(email)) {
						Pattern p = Pattern.compile(EMAIL_REG_EX);
						Matcher m = p.matcher(email);
						if (!m.matches())
							throw new KSPException(ErrorConstants.F007_errorCode, "E-mail adresi normlara uygun olmalıdır");
						else
							address.setEmail1(email);
					}
					
					if (StringUtils.isNotBlank(mobileToken)) 
					{
						deleteSameMobileToken(mobileToken, address.getObjid());
						
						address.setMobileToken(mobileToken);
						address.setTokenLastChangeDate(new MKKDateTime().getDateTime());
					}
					
					session.update(address);
					session.flush();
					
					AccountUtil.createAddressesLogs(null, address, null, spin.getAsString("MESSAGE_OID"), null, null, new BigDecimal("1"));
					
					out.put("RESULT", true);
				}
			}

			if (StringUtils.isNotEmpty(newGreetingMessage)) {
				Query<InvestorPasswordInfo> queryInvPassInfo = session.createQuery("select invPassInfo from InvestorPasswordInfo invPassInfo where invPassInfo.registryNoOid=:registryNoOid");
				queryInvPassInfo.setParameter("registryNoOid", investor.getObjid());
				
				List<InvestorPasswordInfo> investorPasswordInfoList = queryInvPassInfo.list();
				
				if (!investorPasswordInfoList.isEmpty()) {
					InvestorPasswordInfo invPassInfo = investorPasswordInfoList.get(0);
					
					String oldGreetingMessage  = invPassInfo.getGreetingMessage();
					int sizenewGreetingMessage = newGreetingMessage.length();

					if (sizenewGreetingMessage <= 255)
						invPassInfo.setGreetingMessage(newGreetingMessage);
					else
						throw new KSPException(ErrorConstants.TH997_errorCode, "Bilgilendirme mesajı 255 Karakterten fazla olmamalı");

					session.update(invPassInfo);
					session.flush();

					// Add log
					SP passwordLogSP = new SP();
					passwordLogSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ADD_INVESTOR_PASSWORD_INFO_LOG);
					passwordLogSP.put("REGISTRY_NO_OID", investor.getObjid());
					passwordLogSP.put("OP_TYPE", InvestorPasswordOpType.UPDATE_GREETING_MSG.getDbValue());
					passwordLogSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					passwordLogSP.put("OLD_GREETING_MESSAGE", oldGreetingMessage);
					passwordLogSP.put("NEW_GREETING_MESSAGE", newGreetingMessage);
					
					ServiceExecuter.execute(passwordLogSP);
					
					out.put("RESULT", true);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return out;
	}


	/**
	 * <b>Servis adi: </b>EYATIRIMCI_GET_INVESTOR_INFORMATION <br>
	 * <b>Amac: </b>Yatırımcının iletişim ve karşılama mesaj bilgileri dönülür.<br>
	 * <b>Input: </b>REGISTRY_NO, MERNIS, TAX_NO <br>
	 * <b>Output: </b>SECRET_CODE_CHANGE_DATE, MERNIS, COUNTRY_CODE, WEB_STATE, TAX_NO, LAST_NAME, INV_STAT, FIRST_NAME, MOBILE_NO, REG_NO, EMAIL, GREETING_MESSAGE, GERCEK_TUZEL, TITLE
	 * 
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */


	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.EYATIRIMCI_GET_INVESTOR_INFORMATION)
	public SP getProfileInfo(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			String registryNo = spin.getAsStringNotFound("REGISTRY_NO");
			String mernis = spin.getAsStringNotFound("MERNIS");
			String taxNo = spin.getAsStringNotFound("TAX_NO");

			if (StringUtils.isEmpty(registryNo) && StringUtils.isEmpty(mernis) && StringUtils.isEmpty(taxNo))
				throw new KSPException(ErrorConstants.YT021_errorCode, "Sicil No, TCKN veya Vergi No parametrelerinden biri dolu olmalıdır");

			SP spGetInvestor = new SP();
			spGetInvestor.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_INFO);
			spGetInvestor.put("REGISTRY_NO", registryNo);
			spGetInvestor.put("MERNIS", mernis);
			spGetInvestor.put("TAX_NO", taxNo);
			spGetInvestor = ServiceExecuter.execute(spGetInvestor);

			if (spGetInvestor.existsKey("INV_OID")) {

				String invOid = spGetInvestor.getAsString("INV_OID");

				spout.put("REG_NO", spGetInvestor.getAsStringNotFound("REG_NO"));
				spout.put("TAX_NO", spGetInvestor.getAsStringNotFound("TAX_NO"));
				spout.put("TITLE", spGetInvestor.getAsStringNotFound("TITLE"));
				spout.put("MERNIS", spGetInvestor.getAsStringNotFound("MERNIS"));
				spout.put("FIRST_NAME", spGetInvestor.getAsStringNotFound("FIRST_NAME"));
				spout.put("LAST_NAME", spGetInvestor.getAsStringNotFound("LAST_NAME"));
				spout.put("GERCEK_TUZEL", spGetInvestor.getAsStringNotFound("GERCEK_TUZEL"));
				spout.put("INV_STAT", spGetInvestor.getAsStringNotFound("INV_STAT"));
				spout.put("BIRTH_DATE", spGetInvestor.getAsStringNotFound("BIRTH_DATE"));
				
				String channelType = String.valueOf(BaseConstants.CHANNEL_EYATIRIMCI);

				if (StringUtils.equals(channelType, spin.getAsString(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL)))
					spout.put("QUALIFICATION_STAT", spGetInvestor.getAsStringNotFound("QUALIFICATION_STAT"));

				session = HibernateUtil.getSession();
				Query<InvestorPasswordInfo> queryinvPassInfo = session.createQuery("select invPassInfo from InvestorPasswordInfo invPassInfo where invPassInfo.registryNoOid=:registryNoOid");
				queryinvPassInfo.setParameter("registryNoOid", invOid);
				List<InvestorPasswordInfo> list = queryinvPassInfo.list();
				if (list.size() > 0) {
					InvestorPasswordInfo invPassInfo = (InvestorPasswordInfo) list.get(0);
					spout.put("GREETING_MESSAGE", invPassInfo.getGreetingMessage());
					spout.put("SECRET_CODE_CHANGE_DATE", invPassInfo.getPasswordLastChangeDate() != null ? MKKDateTimeUtil.formatAsMKKDateTime(invPassInfo.getPasswordLastChangeDate()) : null);
					spout.put("WEB_STATE", invPassInfo.getPasswordStatus() != null ? invPassInfo.getPasswordStatus() : null);
				}
				else {
					spout.put("GREETING_MESSAGE", "");
					spout.put("SECRET_CODE_CHANGE_DATE", "");
					spout.put("WEB_STATE", "");
				}

				// Get Web Address
				SP addressWeb = getInvestorAddress(invOid, KSPConstants.ADRES_WEB);
				if (!addressWeb.isEmpty()) {
					spout.put("MOBILE_NO", addressWeb.getAsString("MOBILE"));
					spout.put("EMAIL", addressWeb.getAsString("EMAIL1"));
					spout.put("COUNTRY_CODE_W", addressWeb.getAsString("COUNTRY_CODE"));
				}
				else {
					spout.put("MOBILE_NO", "");
					spout.put("EMAIL", "");
					spout.put("COUNTRY_CODE_W", "");
				}

				// Get Irtibat Address
				SP addressIrtibat = getInvestorAddress(invOid, KSPConstants.ADRES_IRTIBAT);
				if (!addressIrtibat.isEmpty())
					spout.put("COUNTRY_CODE", addressIrtibat.getAsString("COUNTRY_CODE"));
				else
					spout.put("COUNTRY_CODE", "");
			}
			else
				throw new KSPException(ErrorConstants.YB02_errorCode, "Yatırımcı sicil no sistemde tanımlı olmalıdır.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	public static Country getCountryLikeMernisCountryNo(String mernisCountryNo) throws KSPException {

		Session session = null;
		Country country = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select c from Country c where c.mernisCountryNo like '%" + mernisCountryNo + "%'");
			List<?> list = query.list();
			if (list.size() > 0) {
				country = (Country) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return country;
	}

	public static String generateOpenAddress(SP addressSP) throws KSPException {
		try {
			StringBuilder openAddressBuilder = new StringBuilder();
			openAddressBuilder.append(addressSP.getAsString("DISTRICT_NAME"));
			openAddressBuilder.append(" ");
			openAddressBuilder.append(addressSP.getAsString("STREET_NAME"));
			openAddressBuilder.append(" ");
			openAddressBuilder.append(addressSP.getAsString("BUILDING_NAME"));
			openAddressBuilder.append(" ");
			openAddressBuilder.append(addressSP.getAsString("BLOCK_NAME"));
			openAddressBuilder.append(" NO: ");
			openAddressBuilder.append(addressSP.getAsString("OUTDOOR_NO"));
			openAddressBuilder.append(" İÇ KAPI NO: ");
			openAddressBuilder.append(addressSP.getAsString("INDOOR_NO"));

			return openAddressBuilder.toString();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_ADNKS_ADDRESS_INFO_LIST)
	public static SP getMernisAddressInfoList(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			String tckn = spIn.getAsString("TCKN");
			String birthDate = spIn.getAsStringNotFound(PARAM_KEY_BIRTH_DATE);

			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String senderMemberCode = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);
 
			// Get address info for TCKN
			List<KimlikNoileKisiAdresBilgileri> addressList = MernisUtil.mernisKpsAdresSorguDP(senderMemberCode,
							messageOid, tckn, birthDate);

			int i = 0;
			boolean addressExists;
			for (KimlikNoileKisiAdresBilgileri addressInfo : addressList) {
				if (addressInfo.getHataBilgisi() != null && !addressInfo.getHataBilgisi().isNil())
					ExceptionHandler.throwCSException(addressInfo.getHataBilgisi().getValue().getAciklama().getValue());

				if (addressInfo.getYerlesimYeriAdresi() != null && !addressInfo.getYerlesimYeriAdresi().isNil() && addressInfo.getYerlesimYeriAdresi().getValue() != null) {
					addressExists = addAddressInfoDetails(spOut, i, addressInfo.getYerlesimYeriAdresi().getValue());
					if (addressExists) {
						spOut.put("ADDRESS_LIST", i, "TCKN", tckn);
						spOut.put("ADDRESS_LIST", i, "ADDRESS_TYPE", MernisConstants.ADDRESS_INFO_TYPE_SETTLEMENT);
						i++;
					}
				}

				if (addressInfo.getDigerAdresBilgileri() != null && !addressInfo.getDigerAdresBilgileri().isNil() && addressInfo.getDigerAdresBilgileri().getValue() != null) {
					for (KimlikNoileKisiAdresBilgisi otherAddressInfo : addressInfo.getDigerAdresBilgileri().getValue().getKimlikNoileKisiAdresBilgisi()) {
						addressExists = addAddressInfoDetails(spOut, i, otherAddressInfo);
						if (addressExists) {
							spOut.put("ADDRESS_LIST", i, "TCKN", tckn);
							spOut.put("ADDRESS_LIST", i, "ADDRESS_TYPE", MernisConstants.ADDRESS_INFO_TYPE_OTHER);
							i++;
						}
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	private static boolean addAddressInfoDetails(SP spOut, int rowNo, KimlikNoileKisiAdresBilgisi addressDetail) {
		if (addressDetail.getAdresNo() == null || addressDetail.getAdresNo().isNil())
			return false;

		spOut.put("ADDRESS_LIST", rowNo, "ADDRESS_NO", addressDetail.getAdresNo().getValue());

		if (addressDetail.getAdresTip() == null || addressDetail.getAdresTip().getValue().getKod().getValue() == MernisConstants.ADDRESS_TYPE_ABROAD) {
			spOut.put("ADDRESS_LIST", rowNo, "ADDRESS_LOCATION_TYPE", MernisConstants.ADDRESS_LOCATION_TYPE_ABROAD);

			addAbroadAddress(spOut, rowNo, addressDetail.getYurtDisiAdresi().getValue());
		}
		else {
			spOut.put("ADDRESS_LIST", rowNo, "OPEN_ADDRESS", addressDetail.getAcikAdres().getValue());
			spOut.put("ADDRESS_LIST", rowNo, "ADDRESS_LOCATION_TYPE", MernisConstants.ADDRESS_LOCATION_TYPE_DOMESTIC);

			if (addressDetail.getAdresTip().getValue().getKod().getValue() == MernisConstants.ADDRESS_TYPE_CITY)
				addCityAddress(spOut, rowNo, addressDetail.getIlIlceMerkezAdresi().getValue());
			else if (addressDetail.getAdresTip().getValue().getKod().getValue() == MernisConstants.ADDRESS_TYPE_TOWN)
				addTownAddress(spOut, rowNo, addressDetail.getBeldeAdresi().getValue());
			else if (addressDetail.getAdresTip().getValue().getKod().getValue() == MernisConstants.ADDRESS_TYPE_VILLAGE)
				addVillageAddress(spOut, rowNo, addressDetail.getKoyAdresi().getValue());
		}

		return true;
	}

	private static void addCityAddress(SP spOut, int rowNo, KimlikNoileIlIlceMerkezi addressDetailForCity) {
		spOut.put("ADDRESS_LIST", rowNo, "CITY_CODE", JsonUtil.getJsonIntValue(addressDetailForCity.getIlKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "CITY_NAME", JsonUtil.getJsonStringValue(addressDetailForCity.getIl()));
		spOut.put("ADDRESS_LIST", rowNo, "COUNTY_CODE", JsonUtil.getJsonIntValue(addressDetailForCity.getIlceKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "COUNTY_NAME", JsonUtil.getJsonStringValue(addressDetailForCity.getIlce()));
		spOut.put("ADDRESS_LIST", rowNo, "DISTRICT_CODE", JsonUtil.getJsonIntValue(addressDetailForCity.getMahalleKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "DISTRICT_NAME", JsonUtil.getJsonStringValue(addressDetailForCity.getMahalle()));
		spOut.put("ADDRESS_LIST", rowNo, "STREET_CODE", JsonUtil.getJsonIntValue(addressDetailForCity.getCsbmKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "STREET_NAME", JsonUtil.getJsonStringValue(addressDetailForCity.getCsbm()));
		spOut.put("ADDRESS_LIST", rowNo, "OUTDOOR_NO", JsonUtil.getJsonStringValue(addressDetailForCity.getDisKapiNo()));
		spOut.put("ADDRESS_LIST", rowNo, "INDOOR_NO", JsonUtil.getJsonStringValue(addressDetailForCity.getIcKapiNo()));
		spOut.put("ADDRESS_LIST", rowNo, "BUILDING_NO", JsonUtil.getJsonIntValue(addressDetailForCity.getBinaNo()));
		spOut.put("ADDRESS_LIST", rowNo, "BUILDING_CODE", JsonUtil.getJsonLongValue(addressDetailForCity.getBinaKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "BUILDING_NAME", JsonUtil.getJsonStringValue(addressDetailForCity.getBinaSiteAdi()));
		spOut.put("ADDRESS_LIST", rowNo, "BLOCK_NAME", JsonUtil.getJsonStringValue(addressDetailForCity.getBinaBlokAdi()));
		spOut.put("ADDRESS_LIST", rowNo, "FLOOR_NO", JsonUtil.getJsonStringValue(addressDetailForCity.getKatNo()));
		spOut.put("ADDRESS_LIST", rowNo, "VILLAGE_CODE", "");
		spOut.put("ADDRESS_LIST", rowNo, "VILLAGE_NAME", "");
	}

	private static void addVillageAddress(SP spOut, int rowNo, KimlikNoileKoyAdresi addressDetailForVillage) {
		spOut.put("ADDRESS_LIST", rowNo, "CITY_CODE", JsonUtil.getJsonIntValue(addressDetailForVillage.getIlKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "CITY_NAME", JsonUtil.getJsonStringValue(addressDetailForVillage.getIl()));
		spOut.put("ADDRESS_LIST", rowNo, "COUNTY_CODE", JsonUtil.getJsonIntValue(addressDetailForVillage.getIlceKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "COUNTY_NAME", JsonUtil.getJsonStringValue(addressDetailForVillage.getIlce()));
		spOut.put("ADDRESS_LIST", rowNo, "DISTRICT_CODE", JsonUtil.getJsonIntValue(addressDetailForVillage.getMahalleKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "DISTRICT_NAME", JsonUtil.getJsonStringValue(addressDetailForVillage.getMahalle()));
		spOut.put("ADDRESS_LIST", rowNo, "STREET_CODE", JsonUtil.getJsonIntValue(addressDetailForVillage.getCsbmKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "STREET_NAME", JsonUtil.getJsonStringValue(addressDetailForVillage.getCsbm()));
		spOut.put("ADDRESS_LIST", rowNo, "OUTDOOR_NO", JsonUtil.getJsonStringValue(addressDetailForVillage.getDisKapiNo()));
		spOut.put("ADDRESS_LIST", rowNo, "INDOOR_NO", JsonUtil.getJsonStringValue(addressDetailForVillage.getIcKapiNo()));
		spOut.put("ADDRESS_LIST", rowNo, "BUILDING_NO", JsonUtil.getJsonIntValue(addressDetailForVillage.getBinaNo()));
		spOut.put("ADDRESS_LIST", rowNo, "BUILDING_CODE", JsonUtil.getJsonLongValue(addressDetailForVillage.getBinaKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "BUILDING_NAME", JsonUtil.getJsonStringValue(addressDetailForVillage.getBinaSiteAdi()));
		spOut.put("ADDRESS_LIST", rowNo, "BLOCK_NAME", JsonUtil.getJsonStringValue(addressDetailForVillage.getBinaBlokAdi()));
		spOut.put("ADDRESS_LIST", rowNo, "FLOOR_NO", JsonUtil.getJsonStringValue(addressDetailForVillage.getKatNo()));
		spOut.put("ADDRESS_LIST", rowNo, "VILLAGE_CODE", JsonUtil.getJsonLongValue(addressDetailForVillage.getKoyKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "VILLAGE_NAME", JsonUtil.getJsonStringValue(addressDetailForVillage.getKoy()));
	}

	private static void addTownAddress(SP spOut, int rowNo, KimlikNoileBeldeAdresi addressDetailForTown) {
		spOut.put("ADDRESS_LIST", rowNo, "CITY_CODE", JsonUtil.getJsonIntValue(addressDetailForTown.getIlKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "CITY_NAME", JsonUtil.getJsonStringValue(addressDetailForTown.getIl()));
		spOut.put("ADDRESS_LIST", rowNo, "COUNTY_CODE", JsonUtil.getJsonIntValue(addressDetailForTown.getIlceKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "COUNTY_NAME", JsonUtil.getJsonStringValue(addressDetailForTown.getIlce()));
		spOut.put("ADDRESS_LIST", rowNo, "DISTRICT_CODE", JsonUtil.getJsonIntValue(addressDetailForTown.getMahalleKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "DISTRICT_NAME", JsonUtil.getJsonStringValue(addressDetailForTown.getMahalle()));
		spOut.put("ADDRESS_LIST", rowNo, "STREET_CODE", JsonUtil.getJsonIntValue(addressDetailForTown.getCsbmKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "STREET_NAME", JsonUtil.getJsonStringValue(addressDetailForTown.getCsbm()));
		spOut.put("ADDRESS_LIST", rowNo, "OUTDOOR_NO", JsonUtil.getJsonStringValue(addressDetailForTown.getDisKapiNo()));
		spOut.put("ADDRESS_LIST", rowNo, "INDOOR_NO", JsonUtil.getJsonStringValue(addressDetailForTown.getIcKapiNo()));
		spOut.put("ADDRESS_LIST", rowNo, "BUILDING_NO", JsonUtil.getJsonIntValue(addressDetailForTown.getBinaNo()));
		spOut.put("ADDRESS_LIST", rowNo, "BUILDING_CODE", JsonUtil.getJsonLongValue(addressDetailForTown.getBinaKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "BUILDING_NAME", JsonUtil.getJsonStringValue(addressDetailForTown.getBinaSiteAdi()));
		spOut.put("ADDRESS_LIST", rowNo, "BLOCK_NAME", JsonUtil.getJsonStringValue(addressDetailForTown.getBinaBlokAdi()));
		spOut.put("ADDRESS_LIST", rowNo, "FLOOR_NO", JsonUtil.getJsonStringValue(addressDetailForTown.getKatNo()));
		spOut.put("ADDRESS_LIST", rowNo, "VILLAGE_CODE", JsonUtil.getJsonLongValue(addressDetailForTown.getKoyKodu()));
		spOut.put("ADDRESS_LIST", rowNo, "VILLAGE_NAME", JsonUtil.getJsonStringValue(addressDetailForTown.getKoy()));
	}

	private static void addAbroadAddress(SP spOut, int rowNo, KimlikNoileYurtDisiAdresi addressDetailForAbroad) {
		spOut.put("ADDRESS_LIST", rowNo, "OPEN_ADDRESS", JsonUtil.getJsonStringValue(addressDetailForAbroad.getYabanciAdres()));
		spOut.put("ADDRESS_LIST", rowNo, "CITY_NAME", JsonUtil.getJsonStringValue(addressDetailForAbroad.getYabanciSehir()));
		spOut.put("ADDRESS_LIST", rowNo, "COUNTRY_NAME", addressDetailForAbroad.getYabanciUlke().getValue().getAciklama().getValue());
		spOut.put("ADDRESS_LIST", rowNo, "COUNTRY_CODE", addressDetailForAbroad.getYabanciUlke().getValue().getKod().getValue());
		spOut.put("ADDRESS_LIST", rowNo, "CITY_CODE", "");
		spOut.put("ADDRESS_LIST", rowNo, "COUNTY_CODE", "");
		spOut.put("ADDRESS_LIST", rowNo, "COUNTY_NAME", "");
		spOut.put("ADDRESS_LIST", rowNo, "DISTRICT_CODE", "");
		spOut.put("ADDRESS_LIST", rowNo, "DISTRICT_NAME", "");
		spOut.put("ADDRESS_LIST", rowNo, "STREET_CODE", "");
		spOut.put("ADDRESS_LIST", rowNo, "STREET_NAME", "");
		spOut.put("ADDRESS_LIST", rowNo, "OUTDOOR_NO", "");
		spOut.put("ADDRESS_LIST", rowNo, "INDOOR_NO", "");
		spOut.put("ADDRESS_LIST", rowNo, "BUILDING_NO", "");
		spOut.put("ADDRESS_LIST", rowNo, "BUILDING_CODE", "");
		spOut.put("ADDRESS_LIST", rowNo, "BUILDING_NAME", "");
		spOut.put("ADDRESS_LIST", rowNo, "BLOCK_NAME", "");
		spOut.put("ADDRESS_LIST", rowNo, "FLOOR_NO", "");
		spOut.put("ADDRESS_LIST", rowNo, "VILLAGE_CODE", "");
		spOut.put("ADDRESS_LIST", rowNo, "VILLAGE_NAME", "");
	}

	private static void checkInvestorContactInfoIsUnique(String email, String mobile, String registryNo) throws KSPException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from addresses address, investors investor ");
			queryBuilder.append(" where address.registry_no_oid = investor.objid ");
			queryBuilder.append("   and address.address_class 	= :addressClass ");
			queryBuilder.append("   and address.record_status   = 'A' ");
			queryBuilder.append("   and investor.record_status  = 'A' ");
			queryBuilder.append("   and investor.registry_no   <> :registryNo ");

			if (StringUtils.isNotBlank(email))
				queryBuilder.append(" and upper(address.email1) = upper(:email) ");
			else
				queryBuilder.append(" and address.mobile = :mobile");

			Session session = HibernateUtil.getSession();

			NativeQuery<?> query = session.createSQLQuery(queryBuilder.toString());

			query.setParameter("addressClass", ADRES_WEB);
			query.setParameter("registryNo", registryNo);
			if (StringUtils.isNotBlank(email))
				query.setParameter("email", email);
			else
				query.setParameter("mobile", mobile);

			if (query.list().size() > 0) {
				if (StringUtils.isNotBlank(email))
					throw new KSPException(ErrorConstants.WS014_errorCode, "Girmiş olduğunuz e-posta adresi sistemde kayıtlıdır.");
				else if (StringUtils.isNotBlank(mobile))
					throw new KSPException(ErrorConstants.WS015_errorCode, "Girmiş olduğunuz cep telefonu numarası sistemde kayıtlıdır.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public SP getInvestorAddress(String registryNoOid, String addressClass) throws KSPException {
		try {
			SP addressSP = new SP();
			addressSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INV_ADDRESS);
			addressSP.put("INV_OID", registryNoOid);
			addressSP.put("ADDRESS_TYPE", addressClass);
			return ServiceExecuter.execute(addressSP);
		}
		catch (KSPException e) {
			if (e.getCode().equals(ErrorConstants.YT105_errorCode))
				return new SP();

			throw e;
		}
	}

	/**
	 * ADNKS den gelecek bilgileri bos olan bir adres kaydi olusturur
	 * 
	 * @param tempAddress
	 * @param messageOid
	 * @param memberOId
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static void createAddressForAdnks(Investor investor, TempAddress tempAddress, String memberId) throws KSPException {
		Iterator<Address> invAddresses = null;
		try {
			Address address = null;
			Address _address;
			Session session = HibernateUtil.getSession();
	
			if (investor.getAddress() != null) {
				invAddresses = investor.getAddress().iterator();
				while (invAddresses.hasNext()) {
					_address = invAddresses.next();
					if (_address.getAddressClass().equals(KSPConstants.ADRES_IRTIBAT)) {
						address = _address;
						break;
					}
				}
			}
	
			if (address == null) {
				address = new Address();
				address.setAddressType(KSPConstants.ADRES_TURU_DUMMY);
			}
	
			String memberOid = new MemberModel().findByMbrId(memberId).getObjid();
	
			address.setAddressClass(tempAddress.getAddressClass());
			address.setDistrict(tempAddress.getDistrict());
			address.setProvince(tempAddress.getProvince());
			address.setRegistryNoOid(investor.getObjid());
			address.setUpdMbrIdOid(memberOid);
			address.setWard(tempAddress.getWard());
			address.setWebSite(tempAddress.getWebSite());
			address.setTel(tempAddress.getTel());
			if (StringUtils.isNotBlank(tempAddress.getEmail1()))
			address.setEmail1(tempAddress.getEmail1());
			address.setEmail2(tempAddress.getEmail2());
			address.setEmail3(tempAddress.getEmail3());
			address.setFax(tempAddress.getFax());
			if (StringUtils.isNotBlank(tempAddress.getMobile()))
			address.setMobile(tempAddress.getMobile());
			address.setPostalCode(tempAddress.getPostalCode());
	
			session.save(address);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Geçici adres bilgilerini kullanarak yatırımcıya ait kalıcı adres bilgilerini oluşturur.
	 * 
	 * @param mbrId üye kodu
	 * @param investor kimlik bilgilerini tutan nesne
	 * @param tempAddress geçici adres bilgilerini tutan nesne
	 * @throws KSPException
	 */
	public static void createAddress(String mbrId, Investor investor,
			TempAddress tempAddress) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Member updMember = AccountUtil.getMember(mbrId);
			Account account;
			try {
				account = AccountUtil.getAccount(tempAddress
						.getTempInvestor().getAccMbr().getMbrId(),
						tempAddress
				                .getTempInvestor().getAccMbr().getMbrAccNo(),
				        true);
			}
			catch (NullPointerException e) {
				account = null;
			}
	
			Iterator iterAdd = AccountUtil.getAddressesByRegNoOid(
					investor.getObjid(), "").iterator();
			Address newAddress = null;
	
			// ---------------------------------------------------------------------------
			// Sicil No bazında adres sınıfı "I" olan sadece bir kayıt olması
			// gerekiyor
			// ---------------------------------------------------------------------------
			if (iterAdd.hasNext()) {
				while (iterAdd.hasNext()) {
					Address address = (Address) iterAdd.next();
					if (address.getAddressClass().equals(ADRES_IRTIBAT)) {
						newAddress = address;
					}
				}
			}
			else {
				newAddress = new Address();
			}
	
			if (null != newAddress) {
				newAddress.setAddress1(tempAddress.getAddress1());
				newAddress.setAddress2(tempAddress.getAddress2());
				newAddress.setAddress3(tempAddress.getAddress3());
				newAddress.setAddressClass(tempAddress.getAddressClass());
				newAddress.setAddressType(tempAddress.getAddressType());
				newAddress.setCityIdOId(tempAddress.getCityIdOId());
				newAddress.setCityName(tempAddress.getCityName());
				newAddress.setCountryCode(tempAddress.getCountryCode());
				newAddress.setDistrict(tempAddress.getDistrict());
				if (StringUtils.isNotBlank(tempAddress.getEmail1()))
				newAddress.setEmail1(tempAddress.getEmail1());
				newAddress.setFax(tempAddress.getFax());
				if (StringUtils.isNotBlank(tempAddress.getMobile()))
				newAddress.setMobile(tempAddress.getMobile());
				newAddress.setPostalCode(tempAddress.getPostalCode());
				newAddress.setProvince(tempAddress.getProvince());
				newAddress.setRegistryNoOid(investor.getObjid());
				newAddress.setState(tempAddress.getState());
				newAddress.setTel(tempAddress.getTel());
				newAddress.setTownship(tempAddress.getTownship());
				newAddress.setUpdMbrIdOid(updMember.getObjid());
				newAddress.setWard(tempAddress.getWard());
				newAddress.setWebSite(tempAddress.getWebSite());
				newAddress.setZip(tempAddress.getZip());
				session.saveOrUpdate(newAddress);
				AccountUtil.createAddressesLogs(updMember.getObjid(),
						newAddress, tempAddress.getEntryMsgIdOid(), tempAddress
								.getApproveMsgIdOid(),
						account == null ? null : account.getObjid(),
						tempAddress.getEntryMsgSeqNo(), tempAddress
								.getApproveMsgSeqNo());
				// adres yarat
				session.flush();
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			if (e instanceof ConstraintViolationException
					&& ErrorConstants.DB_UNIQUE_CONSTRAINT_VIOLATION_ERROR_CODE == ((ConstraintViolationException) e).getErrorCode()) {
				ExceptionHandler
						.throwException(
								new KSPException(
										ErrorConstants.TM562_errorCode,
										"Aynı sicil için 1'den fazla irtibat adresi yaratılmaya çalışılırken hata oluştu"));
			}
			else {
				ExceptionHandler.throwException(e);
			}
		}
	}

	/**
	 * Yatırımcıya ait geçici adres bilgilerini bulur.
	 * 
	 * @param tempInvWithoutAccount geçici yatırımcı nesnesi
	 * @return liste halinde adres kayıtları
	 * @throws KSPException
	 */
	public static List getAddresses(TempInvWithoutAccount tempInvWithoutAccount) throws KSPException {
		Session session = null;
		ArrayList outList = new ArrayList();
		try {
			session = HibernateUtil.getSession();
	
			Query<?> query = session.createQuery("select tadd from TempAddress tadd where tadd.tempInvWithoutAccount=:tempInvWithoutAccount");
			query.setEntity("tempInvWithoutAccount", tempInvWithoutAccount);
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				outList.add(list.get(i));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
	
		}
		return outList;
	}

	/**
	 * Yatırımcıya ait geçici adres bilgilerini bulur.
	 * 
	 * @param tempInvestor geçici yatırımcı nesnesi
	 * @return liste halinde adres kayıtları
	 * @throws KSPException
	 */
	public static List<TempAddress> getAddresses(TempInvestor tempInvestor) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
	
			@SuppressWarnings("unchecked")
			Query<TempAddress> query = session.createQuery("select tadd from TempAddress tadd where tadd.tempInvestor.objid=:tempInvestorObjid");
			query.setParameter("tempInvestorObjid", tempInvestor.getObjid());
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new ArrayList<>();
	}

	public static TempAddress createTempAddress(Investor investor, String messageOid, SP addressSP, Address contactAddress) throws KSPException {
		TempAddress tempAddress = new TempAddress();
		try {
			tempAddress.setInvestor(investor);
			tempAddress.setAddressType(KSPConstants.ADRES_ADNKS);
			tempAddress.setAddressClass(KSPConstants.ADRES_IRTIBAT);
			tempAddress.setOpStat(KSPConstants.OP_STAT_ONAY);
			tempAddress.setAdnksCheck(KSPConstants.ADRESS_ADNKS_OK);
			tempAddress.setEntryMsgIdOid(messageOid);
			tempAddress.setEntryMsgSeqNo(new BigDecimal(1));
			tempAddress.setApproveMsgIdOid(messageOid);
			tempAddress.setApproveMsgSeqNo(new BigDecimal(1));
			tempAddress.setRecordStatus(STATUS_ACTIVE);
			tempAddress.setAddressNo((addressSP.getAsString("ADDRESS_NO")));
			tempAddress.setPostalCode("");
			tempAddress.setEntryDate(new MKKDateTime(true).getTime());
	
			if (addressSP.getAsString("ADDRESS_LOCATION_TYPE").equals(MernisConstants.ADDRESS_LOCATION_TYPE_DOMESTIC)) { // Yerli
				tempAddress.setCountryCode(KSPConstants.TURKIYE);
				tempAddress.setCityIdOId(AccountUtil.getCityByCode(addressSP.getAsString("CITY_CODE")).getObjid());
				tempAddress.setTownship(addressSP.getAsString("COUNTY_CODE"));
				tempAddress.setWardCode(addressSP.getAsString("DISTRICT_CODE"));
				tempAddress.setStreetCode(addressSP.getAsString("STREET_CODE"));
				tempAddress.setStreetDesc(addressSP.getAsString("STREET_NAME"));
				tempAddress.setOpenAddress(generateOpenAddress(addressSP));
	
			}
			else {
				Country country = new CountryModel().findByMernisCountryNo(addressSP.getAsString("COUNTRY_CODE"));
				if (country == null)
					MkkLogger.log(MkkLevel.WARN, addressSP.getAsString("COUNTRY_CODE") + " icin gecerli ulke bulunamadi");
				else
					tempAddress.setCountryCode(country.getCountryCode());
	
				tempAddress.setCityName(addressSP.getAsString("CITY_NAME"));
				tempAddress.setOpenAddress(addressSP.getAsString("OPEN_ADDRESS"));
				tempAddress.setTownship("");
				tempAddress.setWardCode("");
				tempAddress.setStreetCode("");
				tempAddress.setStreetDesc("");
				tempAddress.setCountyCodeOId("");
				tempAddress.setCityIdOId("");
			}
	
			if (contactAddress != null) {
				tempAddress.setUpdatingAddress(contactAddress);
				tempAddress.setWebSite(contactAddress.getWebSite());
				tempAddress.setTel(contactAddress.getTel());
				tempAddress.setEmail1(contactAddress.getEmail1());
				tempAddress.setEmail2(contactAddress.getEmail2());
				tempAddress.setEmail3(contactAddress.getEmail3());
				tempAddress.setFax(contactAddress.getFax());
				tempAddress.setMobile(contactAddress.getMobile());
			}
	
			Session session = HibernateUtil.getSession();
			session.save(tempAddress);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return tempAddress;
	}
	
	
	public void deleteSameMobileToken(String mobileToken, String objid) throws DaoException {
		Session session = HibernateUtil.getSession();

		StringBuilder updateQuery = new StringBuilder();
		updateQuery.append(" update Address addr                        ");
		updateQuery.append("    set addr.mobileToken = '',              ");
		updateQuery.append("        addr.tokenLastChangeDate = :sysdate ");
		updateQuery.append("  where addr.mobileToken = :mobileToken     ");
		updateQuery.append("    and addr.objid      != :objid           ");

		Query<?> updateAddressQuery = session.createQuery(updateQuery.toString());
		updateAddressQuery.setParameter("sysdate",     new MKKDateTime().getDateTime());
		updateAddressQuery.setParameter("mobileToken", mobileToken);
		updateAddressQuery.setParameter("objid",       objid);

		updateAddressQuery.executeUpdate();
	}

}