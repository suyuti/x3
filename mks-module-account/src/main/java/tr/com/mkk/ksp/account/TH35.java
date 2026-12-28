package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountyModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class TH35 implements KSPConstants, ErrorConstants {

	/**
	 * TH35_LIST_ADDRESS
	 * 
	 * @return SP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH35_GET_ADDRESS)
	public SP getAddress(SP spIn) throws KSPException {

		String queryStr = "select adress.addressType, adress.address1, adress.address2, adress.address3, adress.district, adress.township, adress.province, adress.countryCode, adress.postalCode, adress.state, adress.zip, adress.tel, adress.fax, adress.mobile, adress.email1, adress.email2, adress.email3, adress.webSite, adress.cityIdOId, adress.cityName, adress.ward "
		        + "         from Address as adress, Investor as inv "
		        + "        where inv.objid = adress.registryNoOid "
		        + "          and adress.addressClass =:addressClass "
		        + "          and  inv.registryNo = :registryNo ";

		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryStr);
			query.setParameter("registryNo", spIn.get("REGISTRY_NO").toInteger());

			if (spIn.existsKey("ADRESS_CLASS"))
				query.setParameter("addressClass", spIn.getAsString("ADRESS_CLASS"));
			else
				query.setParameter("addressClass", ADRES_IRTIBAT);

			List<Object[]> list = query.list();
			int index = 0;
			int rowCount = 0;
			for (rowCount = 0; rowCount < list.size(); rowCount++) {

				Object[] row = list.get(rowCount);

				String countyCode = (String) row[5];
				County county = null;
				if (countyCode != null && !countyCode.isEmpty())
					county = new CountyModel().findCountyByCode((String) row[5]);

				String cityIdOid = (String) row[18];
				City city = null;

				if (cityIdOid != null && !cityIdOid.isEmpty())
					city = session.get(City.class, cityIdOid);

				spout.put("TABLE_ADDR", index, "ADDRESS_TYPE", (String) row[0]);
				spout.put("TABLE_ADDR", index, "ADDRESS1", (String) row[1]);
				spout.put("TABLE_ADDR", index, "ADDRESS2", (String) row[2]);
				spout.put("TABLE_ADDR", index, "ADDRESS3", (String) row[3]);
				spout.put("TABLE_ADDR", index, "DISTRICT", (String) row[4]);
				spout.put("TABLE_ADDR", index, "TOWNSHIP", county != null ? county.getCountyDesc() : null);
				spout.put("TABLE_ADDR", index, "PROVINCE", (String) row[6]);
				spout.put("TABLE_ADDR", index, "COUNTRY_CODE", (String) row[7]);
				spout.put("TABLE_ADDR", index, "POSTAL_CODE", (String) row[8]);
				spout.put("TABLE_ADDR", index, "STATE", (String) row[9]);
				spout.put("TABLE_ADDR", index, "ZIP", (String) row[10]);
				spout.put("TABLE_ADDR", index, "TEL", (String) row[11]);
				spout.put("TABLE_ADDR", index, "FAX", (String) row[12]);
				spout.put("TABLE_ADDR", index, "MOBILE", (String) row[13]);
				spout.put("TABLE_ADDR", index, "EMAIL1", (String) row[14]);
				spout.put("TABLE_ADDR", index, "EMAIL2", (String) row[15]);
				spout.put("TABLE_ADDR", index, "EMAIL3", (String) row[16]);
				spout.put("TABLE_ADDR", index, "WEBSITE", (String) row[17]);
				spout.put("TABLE_ADDR", index, "CITY_ID_OID", cityIdOid);
				spout.put("TABLE_ADDR", index, "CITY_NAME", city != null ? city.getCityDesc() : null);

				spout.put("TABLE_ADDR", index, "WARD", (String) row[20]);
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * TH35_LIST_INV_INFO
	 * 
	 * @return SP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH35_LIST_INV_INFO)
	public SP getInvInfo(SP spIn) throws KSPException {
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append(" 	SELECT MBR_ID,	");
		queryBuilder.append(" 	       MBR_ACC_NO,	");
		queryBuilder.append(" 	       REGISTRY_NO,	");
		queryBuilder.append(" 	       FIRST_NAME,	");
		queryBuilder.append(" 	       LAST_NAME,	");
		queryBuilder.append(" 	       MERNIS,	");
		queryBuilder.append(" 	       TA_OBJID,	");
		queryBuilder.append(" 	       ADNKS_CHECK,	");
		queryBuilder.append(" 	       INV_STAT,	");
		queryBuilder.append(" 	       ENTRY_DATE	");
		queryBuilder.append(" 	  FROM (SELECT TACCS.MBR_ID,	");
		queryBuilder.append(" 	               TACCS.MBR_ACC_NO,	");
		queryBuilder.append(" 	               TINV.REGISTRY_NO,	");
		queryBuilder.append(" 	               TINV.FIRST_NAME,	");
		queryBuilder.append(" 	               TINV.LAST_NAME,	");
		queryBuilder.append(" 	               TINV.MERNIS,	");
		queryBuilder.append(" 	               TA.OBJID AS TA_OBJID,	");
		queryBuilder.append(" 	               TA.ADNKS_CHECK,	");
		queryBuilder.append(" 	               TINV.INV_STAT,	");
		queryBuilder.append(" 	               TINV.FOREIGN_FLG,	");
		queryBuilder.append(" 	               TINV.GERCEK_TUZEL,	");
		queryBuilder.append(" 	               TA.ENTRY_DATE	");
		queryBuilder.append(" 	          FROM TEMP_ADDRESSES TA,	");
		queryBuilder.append(" 	               TEMP_INVESTORS TINV,	");
		queryBuilder.append(" 	               TEMP_ACCS_IN_MBRS TACCS	");
		queryBuilder.append(" 	         WHERE     TA.TEMP_INVESTOR_OID = TINV.OBJID	");
		queryBuilder.append(" 	               AND TINV.TEMP_ACC_ID_OID = TACCS.OBJID	");
		queryBuilder.append(" 	               AND TA.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND TINV.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND TACCS.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND TA.TEMP_INVESTOR_OID IS NOT NULL	");
		queryBuilder.append("                  AND TINV.FOREIGN_FLG = 'D' ");
		queryBuilder.append("                  AND TINV.GERCEK_TUZEL = 'R' ");
		queryBuilder.append("                  AND TA.ADNKS_CHECK IN ('B','E') ");
		queryBuilder.append(" 	        UNION ALL	");
		queryBuilder.append(" 	        SELECT MEM.MBR_ID,	");
		queryBuilder.append(" 	               ACCS.MBR_ACC_NO,	");
		queryBuilder.append(" 	               I.REGISTRY_NO,	");
		queryBuilder.append(" 	               I.FIRST_NAME,	");
		queryBuilder.append(" 	               I.LAST_NAME,	");
		queryBuilder.append(" 	               I.MERNIS,	");
		queryBuilder.append(" 	               TA.OBJID AS TA_OBJID,	");
		queryBuilder.append(" 	               TA.ADNKS_CHECK,	");
		queryBuilder.append(" 	               I.INV_STAT,	");
		queryBuilder.append(" 	               I.FOREIGN_FLG,	");
		queryBuilder.append(" 	               I.GERCEK_TUZEL,	");
		queryBuilder.append("                  TA.ENTRY_DATE	");
		queryBuilder.append(" 	          FROM TEMP_ADDRESSES TA,	");
		queryBuilder.append(" 	               INVESTORS I,	");
		queryBuilder.append(" 	               ACCS_IN_MBRS ACCS,	");
		queryBuilder.append(" 	               ACCOUNT_IDENTITIES AI,	");
		queryBuilder.append(" 	               MEMBERS MEM	");
		queryBuilder.append(" 	         WHERE     TA.QUERY_MERNIS = I.MERNIS	");
		queryBuilder.append(" 	               AND AI.REGISTRY_NO_OID = I.OBJID	");
		queryBuilder.append(" 	               AND ACCS.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID	");
		queryBuilder.append(" 	               AND ACCS.MBR_ID_OID = MEM.OBJID	");
		queryBuilder.append(" 	               AND TA.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND MEM.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND I.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND ACCS.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND AI.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND TA.TEMP_INVESTOR_OID IS NULL	");
		queryBuilder.append(" 	               AND TA.REGISTRY_NO_OID IS NULL	");
		queryBuilder.append("                  AND I.FOREIGN_FLG = 'D' ");
		queryBuilder.append("                  AND I.GERCEK_TUZEL = 'R' ");
		queryBuilder.append("                  AND TA.ADNKS_CHECK IN ('B','E') ");
		queryBuilder.append(" 	        UNION ALL	");
		queryBuilder.append(" 	        SELECT MEM.MBR_ID,	");
		queryBuilder.append(" 	               ACCS.MBR_ACC_NO,	");
		queryBuilder.append(" 	               I.REGISTRY_NO,	");
		queryBuilder.append(" 	               I.FIRST_NAME,	");
		queryBuilder.append(" 	               I.LAST_NAME,	");
		queryBuilder.append(" 	               I.MERNIS,	");
		queryBuilder.append(" 	               TA.OBJID AS TA_OBJID,	");
		queryBuilder.append(" 	               TA.ADNKS_CHECK,	");
		queryBuilder.append(" 	               I.INV_STAT,	");
		queryBuilder.append(" 	               I.FOREIGN_FLG,	");
		queryBuilder.append(" 	               I.GERCEK_TUZEL,	");
		queryBuilder.append("                  TA.ENTRY_DATE	");
		queryBuilder.append(" 	          FROM TEMP_ADDRESSES TA,	");
		queryBuilder.append(" 	               INVESTORS I,	");
		queryBuilder.append(" 	               ACCS_IN_MBRS ACCS,	");
		queryBuilder.append(" 	               ACCOUNT_IDENTITIES AI,	");
		queryBuilder.append(" 	               MEMBERS MEM	");
		queryBuilder.append(" 	         WHERE     TA.REGISTRY_NO_OID = I.OBJID	");
		queryBuilder.append(" 	               AND AI.REGISTRY_NO_OID = I.OBJID	");
		queryBuilder.append(" 	               AND ACCS.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID	");
		queryBuilder.append(" 	               AND MEM.OBJID =  ACCS.MBR_ID_OID	");
		queryBuilder.append(" 	               AND TA.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND I.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND ACCS.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND AI.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND MEM.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND TA.TEMP_INVESTOR_OID IS NULL	");
		queryBuilder.append(" 	               AND TA.REGISTRY_NO_OID IS NOT NULL	");
		queryBuilder.append("                  AND I.FOREIGN_FLG = 'D' ");
		queryBuilder.append("                  AND I.GERCEK_TUZEL = 'R' ");
		queryBuilder.append("                  AND TA.ADNKS_CHECK IN ('B','E') ");
		queryBuilder.append(" 	        UNION ALL	");
		queryBuilder.append(" 	        SELECT M.MBR_ID AS MBR_ID,	");
		queryBuilder.append(" 	               '' AS MBR_ACC_NO,	");
		queryBuilder.append(" 	               I.REGISTRY_NO,	");
		queryBuilder.append(" 	               TWA.FIRST_NAME,	");
		queryBuilder.append(" 	               TWA.LAST_NAME,	");
		queryBuilder.append(" 	               I.MERNIS,	");
		queryBuilder.append(" 	               TA.OBJID AS TA_OBJID,	");
		queryBuilder.append(" 	               TA.ADNKS_CHECK,	");
		queryBuilder.append(" 	               TWA.INV_STAT,	");
		queryBuilder.append(" 	               TWA.FOREIGN_FLG,	");
		queryBuilder.append(" 	               TWA.GERCEK_TUZEL,	");
		queryBuilder.append("                  TA.ENTRY_DATE	");
		queryBuilder.append(" 	          FROM TEMP_ADDRESSES TA, TEMP_INV_WITHOUT_ACCOUNT TWA, INVESTORS I,MEMBERS M	");
		queryBuilder.append(" 	         WHERE     TA.TEMP_INV_WO_ACC_OID = TWA.OBJID	");
		queryBuilder.append(" 	               AND TWA.REG_NO_OID = I.OBJID	");
		queryBuilder.append(" 	               AND TWA.MBR_ID_OID = M.OBJID	");
		queryBuilder.append(" 	               AND TA.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND TWA.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND M.RECORD_STATUS = 'A'	");
		queryBuilder.append(" 	               AND I.RECORD_STATUS = 'A' 	");
		queryBuilder.append("                  AND TWA.FOREIGN_FLG = 'D' ");
		queryBuilder.append("                  AND TWA.GERCEK_TUZEL = 'R' ");
		queryBuilder.append("                  AND TA.ADNKS_CHECK IN ('B','E') ");
		queryBuilder.append(" 	) WHERE     MERNIS IS NOT NULL	");

		if (spIn.existsAndNotEmpty("END_DATE") && spIn.existsAndNotEmpty("START_DATE"))
			queryBuilder.append(" AND TRUNC(ENTRY_DATE) BETWEEN  TO_DATE(:startDate,'YYYYMMDD') AND TO_DATE(:endDate,'YYYYMMDD')");

		if (spIn.existsAndNotEmpty("TCKN"))
			queryBuilder.append(" AND MERNIS = :tckn");

		if (spIn.existsAndNotEmpty("MBR_ID") && !spIn.getAsString("MBR_ID").equals(KSPConstants.MKK_CODE))
			queryBuilder.append(" AND MBR_ID = :mbrId");

		if ((spIn.existsAndNotEmpty("MBR_ID") && spIn.getAsString("MBR_ID").equals(KSPConstants.MKK_CODE))
		        && (spIn.existsAndNotEmpty("MBR_CODE") && !spIn.getAsString("MBR_CODE").equals(KSPConstants.MKK_CODE)))
			queryBuilder.append(" AND MBR_ID = :mbrId");

		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createSQLQuery(queryBuilder.toString());
			if (spIn.existsAndNotEmpty("END_DATE") && spIn.existsAndNotEmpty("START_DATE")) {
				query.setParameter("startDate", spIn.getAsString("START_DATE"));
				query.setParameter("endDate", spIn.getAsString("END_DATE"));
			}
			if (spIn.existsAndNotEmpty("TCKN"))
				query.setParameter("tckn", new BigDecimal(spIn.getAsString("TCKN")));

			if (spIn.existsAndNotEmpty("MBR_ID") && !spIn.getAsString("MBR_ID").equals(KSPConstants.MKK_CODE))
				query.setParameter("mbrId", spIn.getAsString("MBR_ID"));

			if ((spIn.existsAndNotEmpty("MBR_ID") && spIn.getAsString("MBR_ID").equals(KSPConstants.MKK_CODE))
			        && (spIn.existsAndNotEmpty("MBR_CODE") && !spIn.getAsString("MBR_CODE").equals(KSPConstants.MKK_CODE))) {
				query.setParameter("mbrId", spIn.getAsString("MBR_CODE"));
			}
			String checkNewSystem = CacheUtil.getGeneralParamByKeyCode(AccountConstants.TH35_LIST_QUERY_MAX_RESULTCOUNT, "500").getKeyValue();
			query.setMaxResults(Integer.parseInt(checkNewSystem));

			List<Object[]> list = query.list();

			int index = 0;
			int rowCount = 0;
			Object[] row;
			for (rowCount = 0; rowCount < list.size(); rowCount++) {
				row = list.get(rowCount);
				spout.put("TABLE_INV", index, "MBR_ID", (String) row[0]);
				spout.put("TABLE_INV", index, "ACC_NO", (String) row[1]);
				spout.put("TABLE_INV", index, "REGISTRY_NO", (BigDecimal) row[2]);
				spout.put("TABLE_INV", index, "FIRST_NAME", (String) row[3]);
				spout.put("TABLE_INV", index, "LAST_NAME", (String) row[4]);
				spout.put("TABLE_INV", index, "TCKN", (BigDecimal) row[5]);
				spout.put("TABLE_INV", index, "TEMP_ADDR_OID", (String) row[6]);
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;

	}

	/**
	 * Adres değişikliği geçerlilik kontrolünü yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */

	@SuppressWarnings("unchecked")
	public static void validate(SP spin, Investor investor, String mbrObjid) throws KSPException {
		final int ADRES_LENGTH = 100;
		final int SEMT_LENGTH = 20;
		final int MAHALLE_LENGTH = 50;
		final int POSTA_KODU_TR_LENGTH = 5;
		final int POSTA_KODU_YB_LENGTH = 10;
		final int YABANCI_BOLGE_LENGTH = 50;
		final int YABANCI_IL_LENGTH = 50;
		final int EMAIL_LENGTH = 50;
		final int WEB_LENGTH = 100;
		final int UYE_KODU_LENGTH = 8;
		final int TEL_TOTAL_LENGTH = 15;
		final int ULKE_LENGTH = 2;
		boolean isRegisterNoUsing = false;
		boolean isRegNoIdenMember = false;
		boolean isAccountIdentityFound = false;
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String mbrId = spin.existsKey("MEMBER_ID") ? spin.get("MEMBER_ID").toString() : "";

			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin.get("SENDER").toString(), mbrId, KSPConstants.HESAP,
			        spin.getAsString("PURPOSE"));
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanıcının üye üzerinde adres değiştirme yetkisi olmalıdır.");
			}

			if (investor == null)
				throw new KSPException(TH012_errorCode, "Yatırımcı aktif olmalıdır.");

			String adressType = spin.getAsString("ADRES_IRTIBAT_ADRES_TURU");

			if (adressType.equals(ADRES_TURU_ADNKS))
				throw new KSPException(TH996_errorCode, "Bu ekrandan ADNKS türünde adres tanımlanamaz!");

			AccountIdentity identity = null;
			Query<AccountIdentity> queryAccIden = session.createQuery("select ai from AccountIdentity ai where ai.investor.registryNo = :registryNo ");
			queryAccIden.setParameter("registryNo", investor.getRegistryNo());
			ListIterator<AccountIdentity> list = queryAccIden.list().listIterator();

			while (list.hasNext()) {

				isAccountIdentityFound = true;
				identity = list.next();
				String iMbrID = identity.getMember().getMbrId();
				if (iMbrID.equals(mbrId)) {
					isRegNoIdenMember = true;
					break;
				}
			}

			Query<?> queryProxies = session.createQuery("select p from Proxy p where p.registryNoOid = :registryNoOid and p.member.mbrId =:mbrId ");
			queryProxies.setParameter("registryNoOid", investor.getObjid());
			queryProxies.setParameter("mbrId", mbrId);
			isRegisterNoUsing = (queryProxies.iterate().hasNext()) ? true : false;

			if (!isRegisterNoUsing) {
				Query<?> queryInsider = session
				        .createQuery("select i from Insider i where i.registryNoOid = :registryNoOid and i.member.mbrId =:mbrId ");
				queryInsider.setParameter("registryNoOid", investor.getObjid());
				queryInsider.setParameter("mbrId", mbrId);
				isRegisterNoUsing = (queryInsider.iterate().hasNext()) ? true : false;
			}

			if (!isRegisterNoUsing) {
				Query<?> queryJointD = session
				        .createQuery("select j from JointDeclaration j where j.registryNoOid = :registryNoOid and j.mbrIdOid=:mbrIdOid ");
				queryJointD.setParameter("registryNoOid", investor.getObjid());
				queryJointD.setParameter("mbrIdOid", mbrObjid);
				isRegisterNoUsing = (queryJointD.iterate().hasNext()) ? true : false;
			}
			if (!StringUtils.equals(AccountUtil.call_ACCESS_CONTROL_GET_DEFINED_USER(spin.getAsString("SENDER")), KSPConstants.MKK_KULLANICISI)) {
				if (!isAccountIdentityFound && !isRegisterNoUsing) {
					throw new KSPException(TH969_errorCode,
					        "Sicil herhangi bir hesap ile eşleşmemiş ise vekil ,içsel veya fiili dolaşımda olmayan ortak listelerinin en az birinde aktif kaydı olmalıdır.");
				}

				if (isAccountIdentityFound) {
					if (!isRegNoIdenMember && isRegisterNoUsing) {
						throw new KSPException(TH973_errorCode, "Sicil ile eşleşmiş herhangi bir üyede hesap bulunduğundan, ilgili hesabın bulunduğu üye tarafından güncelleme gerçekleştirilebilir.");
					}
				}
				if (isAccountIdentityFound && (!spin.getAsString("MEMBER_ID").equals(KSPConstants.MKK_CODE) && !isRegNoIdenMember)) {
					throw new KSPException(TH967_errorCode, "İlgili üyede güncellenmek istenen sicil ile eşleşmiş herhangi bir hesap olmalıdır.");
				}
			}
			if (spin.existsKey("FROM_CSV")) {

				if (mbrId.equals("") || mbrId.length() > UYE_KODU_LENGTH)
					throw new KSPException(X002_errorCode, "Üye kodu hatalı");

				if (!spin.getAsString("SENDER_MEMBER").equals(MKK_CODE) && !mbrId.equals(spin.getAsString("SENDER_MEMBER")))
					throw new KSPException(TH333_errorCode, "Üye kodu, mesajı gönderen üye kodu ile aynı olmalıdır.");

				if (!spin.getAsString("ADRES_IRTIBAT_POSTA_KODU").equals("") && ((spin.getAsString("ADRES_IRTIBAT_ULKE").equals("TR")
				        && spin.getAsString("ADRES_IRTIBAT_POSTA_KODU").length() != POSTA_KODU_TR_LENGTH)
				        || (!spin.getAsString("ADRES_IRTIBAT_ULKE").equals("TR")
				                && spin.getAsString("ADRES_IRTIBAT_POSTA_KODU").length() > POSTA_KODU_YB_LENGTH))) {
					throw new KSPException(TH321_errorCode,
					        "Posta Kodu bilgisi; Ülke kodu TR ise 5 karakter, Ülke kodu TR değil ise Max.10 karakter girilmelidir.");
				}
			}

			if (adressType.equals("")
			        || !((adressType.equals(ADRES_TURU_EV)) || adressType.equals(ADRES_TURU_IS) || adressType.equals(ADRES_TURU_DIGER)))
				throw new KSPException(X002_errorCode, "Adres Türü bilgisi yanlış");

			String adres1 = spin.getAsString("ADRES_IRTIBAT_ADRES1");
			String adres2 = spin.getAsString("ADRES_IRTIBAT_ADRES2");
			String adres3 = spin.getAsString("ADRES_IRTIBAT_ADRES3");

			if (!adressType.equals(ADRES_TURU_ADNKS) && adres1.equals(""))
				throw new KSPException(TH979_errorCode, "Adres Türü ADNK değilse, Adres1 alanı zorunludur.");

			if (adres1.equals("") && !adressType.equals(ADRES_TURU_ADNKS))
				throw new KSPException(X002_errorCode, "Adres1 bilgisi yanlış");
			if (!adressType.equals(ADRES_TURU_ADNKS) && (adres1.length() > ADRES_LENGTH
			        || adres2.length() > ADRES_LENGTH
			        || adres3.length() > ADRES_LENGTH))
				throw new KSPException(TM447_errorCode, "Adres1, Adres2, Adres3 sahalarının her biri en fazla 40 karakter olmalıdır.");

			String semt = spin.getAsString("ADRES_IRTIBAT_SEMT");
			if (semt.length() > SEMT_LENGTH && !adressType.equals(ADRES_TURU_ADNKS))
				throw new KSPException(TM317_errorCode, "Semt bilgisi en fazla 20 karakter olmalıdır.");

			String mahKoy = spin.getAsString("ADRES_IRTIBAT_MAHALLE");
			if (mahKoy.length() > MAHALLE_LENGTH && !adressType.equals(ADRES_TURU_ADNKS))
				throw new KSPException(X002_errorCode, "Mahalle/Köy bilgisi en fazla 50 karakter olmalıdır");

			String ilceKodu = spin.getAsString("ADRES_IRTIBAT_ILCE");
			String ilKodu = spin.getAsString("ADRES_IRTIBAT_IL");
			String ulkeKodu = spin.getAsString("ADRES_IRTIBAT_ULKE");

			if (ulkeKodu.equals("") && !adressType.equals(ADRES_TURU_ADNKS))
				throw new KSPException(TM314_errorCode, "Adresteki 'Ülke' bilgisi zorunludur.");
			if (ulkeKodu.length() > ULKE_LENGTH && !adressType.equals(ADRES_TURU_ADNKS))
				throw new KSPException(X002_errorCode, "Ülke kodu max. 2 karakter olmalıdır.");

			String yabanciIl = "";
			String yabanciBolge = "";

			String postaKodu = (spin.existsKey("ADRES_IRTIBAT_POSTA_KODU")) ? spin.getAsString("ADRES_IRTIBAT_POSTA_KODU") : "";
			if (ulkeKodu.equals(TURKIYE)) {
				if (!adressType.equals(ADRES_TURU_ADNKS)) {
					City sehir = AccountUtil.getCityByCode(ilKodu);
					if (ilKodu.equals(""))
						throw new KSPException(TM315_errorCode, "İrtibat adresindeki 'İl' bilgisi zorunludur.");
					if (sehir == null) {
						throw new KSPException(TM227_errorCode, "İrtibat adresindeki 'İl' bilgisi sistemde tanımlı olmalıdır.");
					}
					if (ilceKodu.equals(""))
						throw new KSPException(TM316_errorCode, "İrtibat adresindeki 'İlçe' bilgisi zorunludur.");
					County ilce = AccountUtil.getCountyByCode(sehir.getCityCode(), ilceKodu);
					if (ilce == null) {
						throw new KSPException(TM230_errorCode, "İrtibat adresindeki 'İlçe' bilgisi sistemde tanımlı olmalıdır.", new String[] { ilceKodu });
					}
					if (!ilce.getCity().equals(sehir)) {
						throw new KSPException(TM55_errorCode, "İl ve ilçe uyumlu olmalıdır.");
					}
					if (!postaKodu.equals("") && postaKodu.length() != POSTA_KODU_TR_LENGTH) {
						throw new KSPException(TM324_errorCode, "İrtibat adresindeki posta kodu alanının uzunluğu 5 olmalıdır.");
					}
				}
			}
			else {
				yabanciIl = spin.getAsString("ADRES_IRTIBAT_YABANCI_IL");
				yabanciBolge = spin.getAsString("ADRES_IRTIBAT_YABANCI_BOLGE");
				if (yabanciBolge != null && yabanciBolge.length() > YABANCI_BOLGE_LENGTH)
					throw new KSPException(X002_errorCode, "yabancı bölge alanının uzunluğu en fazla 50 olmalıdır");
				if (yabanciIl.equals(""))
					throw new KSPException(TM431_errorCode, "Ülke Kodu TR degilse yabancı il bilgisi zorunludur");
				if (yabanciIl.length() > YABANCI_IL_LENGTH)
					throw new KSPException(X002_errorCode, "yabancı il alanının uzunluğu en fazla 50 olmalıdır");
				if (!postaKodu.equals("") && postaKodu.length() > POSTA_KODU_YB_LENGTH) {
					throw new KSPException(TM325_errorCode, "İrtibat adresindeki posta kodu alanının uzunluğu max 10 olmalıdır.");
				}
				if (yabanciIl.length() < 3 || yabanciIl.length() > 50) {
					throw new KSPException(TH309_errorCode,
					        "Yabancı İl alanına en az 3 en fazla 50 karakter girilebilir ve küçük harf kullanılmamalıdır.");
				}
			}
			String cepTel = "";

			cepTel = spin.existsKey("ADRES_IRTIBAT_CEP_NO") ? spin.getAsString("ADRES_IRTIBAT_CEP_NO") : "";
			if (cepTel.length() > TEL_TOTAL_LENGTH)
				throw new KSPException(TM439_errorCode, "Cep telefon no alanının uzunluğu 15 karakteri geçmemelidir.");

			String email1 = (spin.existsKey("ADRES_IRTIBAT_EMAIL1")) ? spin.getAsString("ADRES_IRTIBAT_EMAIL1") : "";
			if (!email1.equals("") && email1.length() > EMAIL_LENGTH)
				throw new KSPException(X002_errorCode, "email alanının uzunluğu en fazla 50 olmalıdır");
			if (!email1.equals("")) {
				Pattern p = Pattern.compile(EMAIL_REG_EX);
				Matcher m = p.matcher(email1);
				if (!m.matches())
					throw new KSPException(ErrorConstants.F007_errorCode, "E-mail adresi normlara uygun olmalıdır");
			}
			
			if (adres1.indexOf("\"") > -1 || adres2.indexOf("\"") > -1 || adres3.indexOf("\"") > -1 || semt.indexOf("\"") > -1
			        || mahKoy.indexOf("\"") > -1
			        || ilKodu.indexOf("\"") > -1 || yabanciBolge.indexOf("\"") > -1 || yabanciIl.indexOf("\"") > -1 || postaKodu.indexOf("\"") > -1
			        || cepTel.indexOf("\"") > -1 || email1.indexOf("\"") > -1)
				throw new KSPException(ErrorConstants.TM645_errorCode, "Adres bilgileri içinde tırnak işareti (\") bulunmamalıdır.");

			if (spin.existsKey("ADRES_IRTIBAT_ULKE") && spin.getAsString("ADRES_IRTIBAT_ULKE").equals("XX")) {
				throw new KSPException(TM705_errorCode, "Tanımsız ülke kodu iletilmemelidir.");
			}

			String undefinedCounties = CacheUtil.getGeneralParamByKeyCode(KSPConstants.GENERAL_PARAM_UNDEFINED_COUNTIES, "").getKeyValue();
			String undefinedCountyCodes[] = undefinedCounties.trim().split(",");

			if (spin.existsKey("ADRES_IRTIBAT_ILCE") && ArrayUtils.contains(undefinedCountyCodes, spin.getAsString("ADRES_IRTIBAT_ILCE"))) {
				throw new KSPException(TM706_errorCode, "Tanımsız ilce kodu iletilmemelidir.");
			}

			if (investor.getInvStat().equals(PASIF)) {
				throw new KSPException(Y124_errorCode, "INVESTORS Listesindeki kaydın durumu “P:Pasif” olmamalıdır.");
			}

			if (spin.existsKey("HESAPNO") && !("".equals(spin.getAsString("HESAPNO")))) {
				if ((ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.VALIDATE_ACCOUNT_BY_REG_NO).put("REG_NO", investor.getRegistryNo())
				        .put("ACC_NO", spin.getAsString("HESAPNO")).put("MBR_ID", mbrId)).getAsString("RESULT")).equals("FALSE"))
					throw new KSPException(Y082_errorCode, "Sicil numarası üye koduna ait olmalıdır.");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private void saveAddress(Address address, SP spIn, String mbrIdOid, Investor investor, String msgOID, String orderIndex) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			String mbrId = spIn.existsKey("MEMBER_ID") ? spIn.get("MEMBER_ID").toString() : "";
			Member updMember = AccountUtil.getMember(mbrId);
			validate(spIn, investor, updMember.getObjid());

			if (address == null) {
				address = new Address();
				address.setAddressClass(KSPConstants.ADRES_IRTIBAT);
			}

			address.setRegistryNoOid(investor.getObjid());
			address.setMbrIdOid(updMember.getObjid());
			address.setAddressType(spIn.get("ADRES_IRTIBAT_ADRES_TURU").toString());

			if (StringUtils.isNotBlank(updMember.getMbrId()) && updMember.getMbrId().equals(KSPConstants.MKK_CODE)) {
				address.setMobile(spIn.getAsString("ADRES_IRTIBAT_CEP_NO"));
			}
			else {
				if (StringUtils.equals(updMember.getObjid(), address.getUpdMbrIdOid()))
					address.setMobile(spIn.getAsString("ADRES_IRTIBAT_CEP_NO"));
				else {
					if (spIn.existsAndNotBlank("ADRES_IRTIBAT_CEP_NO"))
						address.setMobile(spIn.getAsString("ADRES_IRTIBAT_CEP_NO"));
				}
			}

			
			if (investor.getForeignFlg().equals(KSPConstants.UYRUK_YERLI) && !StringUtils.equals(investor.getGercekTuzel(), KSPConstants.KIMLIK_GERCEK)) {
				if (StringUtils.equals(updMember.getObjid(), address.getUpdMbrIdOid())) {
					if (spIn.existsKey("ADRES_IRTIBAT_EMAIL1"))
						address.setEmail1(spIn.get("ADRES_IRTIBAT_EMAIL1").toString());
					if (spIn.existsKey("ADRES_IRTIBAT_EMAIL2"))
						address.setEmail2(spIn.get("ADRES_IRTIBAT_EMAIL2").toString());
					if (spIn.existsKey("ADRES_IRTIBAT_EMAIL3"))
						address.setEmail3(spIn.get("ADRES_IRTIBAT_EMAIL3").toString());
				}
				else {
					if (spIn.existsKey("ADRES_IRTIBAT_EMAIL1"))
						address.setEmail1(spIn.get("ADRES_IRTIBAT_EMAIL1").toString());
					if (spIn.existsKey("ADRES_IRTIBAT_EMAIL2"))
						address.setEmail2(spIn.get("ADRES_IRTIBAT_EMAIL2").toString());
					if (spIn.existsKey("ADRES_IRTIBAT_EMAIL3"))
						address.setEmail3(spIn.get("ADRES_IRTIBAT_EMAIL3").toString());
				}
			}
			else {
				if (spIn.existsKey("ADRES_IRTIBAT_EMAIL1"))
					address.setEmail1(spIn.get("ADRES_IRTIBAT_EMAIL1").toString());
				if (spIn.existsKey("ADRES_IRTIBAT_EMAIL2"))
					address.setEmail2(spIn.get("ADRES_IRTIBAT_EMAIL2").toString());
				if (spIn.existsKey("ADRES_IRTIBAT_EMAIL3"))
					address.setEmail3(spIn.get("ADRES_IRTIBAT_EMAIL3").toString());
			}
			

			if (spIn.existsKey("ADRES_IRTIBAT_POSTA_KODU"))
				address.setPostalCode(spIn.get("ADRES_IRTIBAT_POSTA_KODU").toString());

			String countryCode = spIn.get("ADRES_IRTIBAT_ULKE").toString();
			AccountUtil.getCountry(countryCode);

			address.setDistrict(spIn.get("ADRES_IRTIBAT_SEMT").toString());
			address.setWard(countryCode.equals(TURKIYE) ? spIn.get("ADRES_IRTIBAT_MAHALLE").toString() : null);
			address.setState(countryCode.equals(TURKIYE) ? null : spIn.get("ADRES_IRTIBAT_YABANCI_BOLGE").toString());

			if (spIn.existsKey("ADRES_IRTIBAT_ILCE") && countryCode.equals(TURKIYE))
				address.setTownship(spIn.get("ADRES_IRTIBAT_ILCE").toString());
			else
				address.setTownship(null);
			address.setAddress1(spIn.get("ADRES_IRTIBAT_ADRES1").toString());
			address.setAddress2(spIn.get("ADRES_IRTIBAT_ADRES2").toString());
			address.setAddress3(spIn.get("ADRES_IRTIBAT_ADRES3").toString());

			String cityCode = countryCode.equals(TURKIYE) ? spIn.get("ADRES_IRTIBAT_IL").toString()
			        : spIn.get("ADRES_IRTIBAT_YABANCI_IL").toString();

			if (countryCode.equals(TURKIYE)) {
				City city = AccountUtil.getCityByCode(cityCode);
				if (city != null) {
					address.setCityIdOId(city.getObjid());
					address.setCityName(city.getCityDesc());
				}
			}
			else {
				address.setCityName(cityCode);
				address.setCityIdOId(null);
			}

			address.setCountryCode(countryCode);
			address.setRecordStatus(STATUS_ACTIVE);
			address.setUpdMbrIdOid(updMember.getObjid());

			session.saveOrUpdate(address);

			TempAddress tempAddr = session.get(TempAddress.class, spIn.getAsString("TEMP_ADDR_OID"));

			tempAddr.setAdnksCheck(ADDRESS_ADNKS_MANUAL);

			session.update(tempAddr);

			session.flush();

			AccountUtil.createAddressesLogs(mbrIdOid, address, msgOID, msgOID, null, null, new BigDecimal(orderIndex));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * <b>Servis adi: </b>TH35_UPDATE_ADDRESS <br>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH35_UPDATE_ADDRESS)
	public SP updateAddress(SP spin) throws KSPException {

		Session session = null;
		String seqNo = "";
		String msgOID = "";
		String sendRef = "";
		String sendMember = "";
		String purpose = "";

		try {
			seqNo = spin.get("ORDER_INDEX").toString();
			String criRegisterNumber = spin.get("MKK_SICIL_NO").toString();

			session = HibernateUtil.getSession();
			Investor investor = AccountUtil.getInvestorByRegNo(criRegisterNumber);

			msgOID = spin.getAsString("MESSAGE_OID");
			sendRef = spin.getAsString("SENDER_REFERENCE");
			sendMember = spin.getAsString("SENDER_MEMBER");
			purpose = spin.getAsString("PURPOSE");

			Iterator addressList = investor.getAddress().iterator();
			boolean isExist = false;
			while (addressList.hasNext()) {
				Address currentAddress = (Address) addressList.next();
				if (StringUtils.equals(KSPConstants.ADRES_IRTIBAT, currentAddress.getAddressClass())) {
					saveAddress(currentAddress, spin, currentAddress.getMbrIdOid(), investor, msgOID, seqNo);
					isExist = true;
					break;
				}
			}
			if (!isExist)
				saveAddress(null, spin, new MemberModel().findByMbrId(sendMember).getObjid(), investor, msgOID, seqNo);

			spin.put("ERROR_CODE", _0000_errorCode);
			spin.put("TYPE", KSPConstants.HESAP);
			spin.put("PURPOSE", AccountConstants.PURPOSE_UPDATE_ADDRESS);
			spin.put("ORDER_INDEX", (!seqNo.equals("") && Long.parseLong(seqNo) >= 1) ? spin.getAsString("ORDER_INDEX") : "1");
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			try {
				ServiceExecuter.execute(spin);
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}

			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
			}

			session.flush();

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, Tools.stackTraceToString(e));
			if (spin.existsKey("FROM_CSV")) {
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, spin.getAsString("CSV_ROW"), e);
				AccountUtil.makeNotification(new KSPException(e).getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spin, true);
			}
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

}