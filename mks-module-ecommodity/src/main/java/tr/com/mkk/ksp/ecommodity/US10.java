package tr.com.mkk.ksp.ecommodity;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SEQ_EC_BRANCH_SUSPENDED_DATES_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAPACITY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_CAPACITY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUSPENDED_DATE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TVS_CODE;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECBranch;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchCpcity;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchLog;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchSubCapacity;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchSuspendedDate;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchUserAuth;
import tr.com.mkk.ksp.ecommodity.orm.ECCommodityType;
import tr.com.mkk.ksp.ecommodity.orm.ECLdwhDetail;
import tr.com.mkk.ksp.ecommodity.orm.ECStockExchange;

@Component(name = MksComponent.Ecommodity)
public class US10 implements USConstants{
	
	
	@MksService(serviceName = MksServiceEnum.SERVICE_US10_ELUS_NEW_BRANCH_ADDRESS)
	public SP createNewBranchAddress(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();

		try {
			// MKK Giriş
			String ldMbrId = spIn.getAsString(MBR_ID);
			String branchCode = spIn.getAsString(BRANCH_CODE);
			String branchName = spIn.getAsString(BRANCH_NAME);
			String branchStock = spIn.getAsString(BRANCH_STOCK);
			String branchOpStat = spIn.getAsString(BRANCH_OP_STAT);
			String authMember = spIn.getAsString(BRANCH_AUTH_MBR);
			BigDecimal branchCapacity = spIn.get(BRANCH_CAPACITY).toBigDecimal();
			// LD Giriş
			String branchAgent = spIn.getAsString(BRANCH_AGENT);
			String branchEmail = spIn.getAsString(BRANCH_EMAIL);
			String branchAddress = spIn.getAsString(BRANCH_ADDRESS);
			String branchTelNo = spIn.getAsString(BRANCH_TELNO);
			String branchCityCode = spIn.getAsString(BRANCH_CITY);
			String branchCountyCode = spIn.getAsString(BRANCH_COUNTY);

			String sender = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
			String senderMember = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);

			SP spMember;
			spMember = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "");
			String mbrIdOid = spMember.getAsString(MBR_OID);

			SP spAuthMember;
			spAuthMember = USUtil.call_ACCOUNT_GET_MEMBER(authMember, "", "");
			String authMbrIdOid = spAuthMember.getAsString(MBR_OID);

			ECStockExchange ecStock = USUtil.getEcBranchStock(branchStock);
			String countyCodeOid = "";
			if (StringUtils.isNotEmpty(branchCityCode) && StringUtils.isNotEmpty(branchCountyCode)) {
				County county = USUtil.getCountyByCode(branchCityCode, branchCountyCode);
				countyCodeOid = county.getObjid();
			}

			String userType = USUtil.getDefinedUser(sender).getAsString(USER_TYPE);
			if (KSPConstants.MKK_KULLANICISI.equals(userType)) {
				USUtil.accessControlAskForPrivilage(sender, KSPConstants.ELUS, USConstants.CREATE_NEW_BRANCH_ADDRESS, senderMember, null);
				if (StringUtils.isNotBlank(branchAgent) || StringUtils.isNotBlank(branchEmail) || StringUtils.isNotBlank(branchAddress) || StringUtils.isNotBlank(branchTelNo)
						|| StringUtils.isNotBlank(branchCityCode) || StringUtils.isNotBlank(branchCountyCode)) {
					USUtil.accessControlAskForPrivilage(sender, KSPConstants.ELUS, USConstants.CREATE_NEW_BRANCH_ADDRESS_LD, senderMember, null);
				}
			}
			else// MKKkullanıcıları dışında giriş işlemi yapılamaz.
				throw new KSPException(ErrorConstants.US61_errorCode);

			if (spIn.getSize(AUTH_LIST) > 0) {
				throw new KSPException(ErrorConstants.US64_errorCode);
			}			
			
			/**
			 * Aynı lisanslı depo, şubeye ait Sube Bilgileri tablosunda OP_TYPE='T', OP_STAT='GR' veya 'ON' durumunda kayıt olmamalıdır. Hata Kodu: US04
			 */

			session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder("");
			queryBuilder.append("select branchLog from ECBranchLog as branchLog ");
			queryBuilder.append("where branchLog.branchCode =:branchCode ");
			queryBuilder.append("and branchLog.mbrIdOid=:blMbrIdOid ");
			queryBuilder.append("and branchLog.opType =:opType ");
			queryBuilder.append("and (branchLog.opStat=:blOpStat1 or branchLog.opStat=:blOpStat2)" );
			
			@SuppressWarnings("unchecked")
			Query<ECBranchLog> branchQuery = session.createQuery(queryBuilder.toString());
			branchQuery.setParameter("branchCode", branchCode);
			branchQuery.setParameter("blMbrIdOid", mbrIdOid);
			branchQuery.setParameter("blOpStat1", USConstants.GIRIS);
			branchQuery.setParameter("blOpStat2", USConstants.ONAY);
			branchQuery.setParameter("opType", USConstants.OP_TYPE_DEFINITION);
			if (!branchQuery.list().isEmpty()) {
				throw new KSPException(ErrorConstants.US04_errorCode,
						"Aynı lisanslı depo, şubeye ait Şube Bilgileri tablosunda OP_TYPE='T', OP_STAT='GR' veya 'ON' durumunda kayıt olmamalıdır.");
			}
			@SuppressWarnings("unchecked")
			Query<ECBranch> qry = session.createQuery("select eb from ECBranch as eb where eb.branchCode = :ecBranchCode ");
			qry.setParameter("ecBranchCode", branchCode);
			if (!qry.list().isEmpty())
				throw new KSPException(ErrorConstants.US67_errorCode);
			SP userSP = USUtil.getDefinedUser(sender);
			/**
			 * EC_BRANCH_LOGS tablosuna kayıt atılır.
			 */
			ECBranchLog ecBranchLog = new ECBranchLog();
			ecBranchLog.setMbrIdOid(mbrIdOid);
			ecBranchLog.setBranchCode(branchCode);
			ecBranchLog.setBranchName(branchName);
			ecBranchLog.setBranchAddress(branchAddress);
			ecBranchLog.setBranchCountyCodeOid(countyCodeOid);
			ecBranchLog.setBranchTelNo(branchTelNo);
			ecBranchLog.setBranchEmail(branchEmail);
			ecBranchLog.setBranchAgent(branchAgent);
			ecBranchLog.setBranchOpStat(branchOpStat);
			ecBranchLog.setBranchCapacity(branchCapacity);
			ecBranchLog.setOpType(USConstants.OP_TYPE_DEFINITION);
			ecBranchLog.setOpStat(USConstants.GIRIS);
			ecBranchLog.setOpDate(new MKKDateTime().getDateTime());
			ecBranchLog.setAuthMbrIdOid(authMbrIdOid);
			ecBranchLog.setEcStockOid(ecStock.getObjid());
			ecBranchLog.setEntryMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			ecBranchLog.setOpMbrUserOid(userSP.getAsString(USER_OID));

			session.save(ecBranchLog);
			session.flush();



			/**
			 * Bildirim kaydı atılır.
			 */
			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode,
					SUCCESS, true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_US10_ELUS_UPDATE_BRANCH_ADDRESS)
	public SP updateBranchAddress(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();

		try {
			// MKK Giriş
			String ldMbrId = spIn.getAsString(MBR_ID);
			String branchCode = spIn.getAsString(BRANCH_CODE);
			String branchName = spIn.getAsString(BRANCH_NAME);
			String branchStock = spIn.getAsString(BRANCH_STOCK);
			String branchOpStat = spIn.getAsString(BRANCH_OP_STAT);
			String authMember = spIn.getAsString(BRANCH_AUTH_MBR);
			BigDecimal branchCapacity = spIn.get(BRANCH_CAPACITY).toBigDecimal();
			boolean isBreakOffRelationWithYS = spIn.get(BREAK_OFF_YS).toBoolean();
			String tvsCode = spIn.getAsString(PARAM_KEY_TVS_CODE);

			// LD Giriş
			String branchAgent = spIn.getAsString(BRANCH_AGENT);
			String branchEmail = spIn.getAsString(BRANCH_EMAIL);
			String branchAddress = spIn.getAsString(BRANCH_ADDRESS);
			String branchTelNo = spIn.getAsString(BRANCH_TELNO);
			String branchCityCode = spIn.getAsString(BRANCH_CITY);
			String branchCountyCode = spIn.getAsString(BRANCH_COUNTY);
			String branchOid = spIn.getAsString(BRANCH_OID);

			String sender = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
			String senderMember = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);

			SP spMember = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "");
			String mbrIdOid = spMember.getAsString(MBR_OID);

			String authMbrIdOid = null;
			if (!isBreakOffRelationWithYS) {
				SP spAuthMember = USUtil.call_ACCOUNT_GET_MEMBER(authMember, "", "");
				authMbrIdOid = spAuthMember.getAsString(MBR_OID);
			}

			ECStockExchange ecStock = USUtil.getEcBranchStock(branchStock);
			String countyCodeOid = "";
			if (StringUtils.isNotEmpty(branchCityCode) && StringUtils.isNotEmpty(branchCountyCode)) {
				County county = USUtil.getCountyByCode(branchCityCode, branchCountyCode);
				countyCodeOid = county.getObjid();
			}

			SP userSP = USUtil.getDefinedUser(sender);
			String userType = userSP.getAsString(USER_TYPE);
			USUtil.accessControlAskForPrivilage(sender, KSPConstants.ELUS, USConstants.CREATE_NEW_BRANCH_ADDRESS, senderMember, null);
			session = HibernateUtil.getSession();

			Query<ECBranchLog> branchQuery = session.createQuery("select branchLog from ECBranchLog as branchLog " +
					"where branchLog.branchCode =:branchCode and branchLog.mbrIdOid=:branchLogMbrIdOid  " +
					"and branchLog.opType =:opType and branchLog.opStat =:opStat ");
			branchQuery.setParameter("branchCode", branchCode);
			branchQuery.setParameter("branchLogMbrIdOid", mbrIdOid);
			branchQuery.setParameter("opStat", USConstants.GIRIS);
			branchQuery.setParameter("opType", USConstants.OP_TYPE_UPDATE);
			if (!branchQuery.list().isEmpty()) {
				throw new KSPException(ErrorConstants.US11_errorCode,
						"Aynı lisanslı depo, şubeye ait Şube Bilgileri tablosunda OP_TYPE='GN', OP_STAT='GR' durumunda kayıt olmamalıdır.");
			}
			else {
				if (KSPConstants.MKK_KULLANICISI.equals(userType)) {
					USUtil.accessControlAskForPrivilage(sender, KSPConstants.ELUS, USConstants.CREATE_NEW_BRANCH_ADDRESS, senderMember, null);
					if (StringUtils.isNotBlank(branchAgent) || StringUtils.isNotBlank(branchEmail) || StringUtils.isNotBlank(branchAddress) || StringUtils.isNotBlank(branchTelNo)
							|| StringUtils.isNotBlank(branchCityCode) || StringUtils.isNotBlank(branchCountyCode)) {
						USUtil.accessControlAskForPrivilage(sender, KSPConstants.ELUS, USConstants.CREATE_NEW_BRANCH_ADDRESS_LD, senderMember, null);
					}
				}

				ECBranch exBranch = session.get(ECBranch.class, branchOid);

				ECBranchLog branchLog = new ECBranchLog();
				branchLog.setMbrIdOid(mbrIdOid);
				branchLog.setEcBranch(exBranch);
				branchLog.setBranchCode(branchCode);
				branchLog.setBranchName(branchName);
				branchLog.setBranchAddress(branchAddress);
				branchLog.setBranchCountyCodeOid(countyCodeOid);
				branchLog.setBranchTelNo(branchTelNo);
				branchLog.setBranchEmail(branchEmail);
				branchLog.setBranchAgent(branchAgent);
				branchLog.setBranchOpStat(branchOpStat);
				branchLog.setBranchCapacity(branchCapacity);
				branchLog.setOpType(USConstants.OP_TYPE_UPDATE);
				branchLog.setOpStat(USConstants.GIRIS);
				branchLog.setOpDate(new MKKDateTime().getDateTime());
				branchLog.setAuthMbrIdOid(authMbrIdOid);
				branchLog.setEcStockOid(ecStock.getObjid());
				branchLog.setEntryMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
				branchLog.setOpMbrUserOid(userSP.getAsString(USER_OID));
				branchLog.setTvsCode(tvsCode);
				session.save(branchLog);

				SP serviceExecuter = new SP();
				serviceExecuter.setServiceName(MksServiceEnum.SERVICE_US10_EC_BRANCH_USER_AUTH_CREATOR);
				serviceExecuter.put("EC_BRANCH_OID", exBranch.getObjid());
				serviceExecuter.put("OP_STAT", USConstants.GUNCELLEME);
				serviceExecuter.put("OP_USER_OID", userSP.getAsString(USER_OID));
				for (int i = 0; i < spIn.getSize(AUTH_LIST); i++) {
					serviceExecuter.put("AUTH_USER_OID", spIn.getAsString(AUTH_LIST, i, OBJID));
					ServiceExecuter.execute(serviceExecuter);
				}
				
				for (int i = 0; i < spIn.getSize(PARAM_KEY_SUSPENDED_DATE_LIST); i++) {

					if (StringUtils.isEmpty(spIn.getAsStringNotFound(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_OBJID))) {
						ECBranchSuspendedDate ecBranchSuspendedDate = new ECBranchSuspendedDate();
						
						ecBranchSuspendedDate.setEcBranchSuspendedDateId(HibernateUtil.getSequenceValue(SEQ_EC_BRANCH_SUSPENDED_DATES_ID));
						
						ecBranchSuspendedDate.setEcBranchOid(spIn.getAsString(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_BRANCH_OID));
						ecBranchSuspendedDate.setStarDate(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_START_DATE)));
						ecBranchSuspendedDate.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE)));
						ecBranchSuspendedDate.setApFlag(KSPConstants.ACTIVE);
						ecBranchSuspendedDate.setOpStat(USConstants.GIRIS);

						EntityUtil.saveOrUpdateEntity(ecBranchSuspendedDate);
					}
					else {
						if (StringUtils.isNotEmpty(spIn.getAsStringNotFound(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_OBJID))
						        && StringUtils.isEmpty(spIn.getAsString(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_START_DATE))
						        && StringUtils.isEmpty(spIn.getAsString(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE))) {
							ECBranchSuspendedDate ecBranchSuspendedDate = session.get(ECBranchSuspendedDate.class, spIn.getAsString(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_OBJID));

							ECBranchSuspendedDate ecBranchSuspendedDateNew = new ECBranchSuspendedDate();
							ecBranchSuspendedDateNew.setEcBranchSuspendedDateId(HibernateUtil.getSequenceValue(SEQ_EC_BRANCH_SUSPENDED_DATES_ID));
							ecBranchSuspendedDateNew.setEcBranchOid(ecBranchSuspendedDate.getEcBranchOid());
							ecBranchSuspendedDateNew.setStarDate(ecBranchSuspendedDate.getStarDate());
							ecBranchSuspendedDateNew.setEndDate(ecBranchSuspendedDate.getEndDate());
							ecBranchSuspendedDateNew.setApFlag(KSPConstants.ACTIVE);
							ecBranchSuspendedDateNew.setOldSuspendedDateOid(ecBranchSuspendedDate.getObjid());
							ecBranchSuspendedDateNew.setOpStat(KSPConstants.OP_STAT_SILME_GIRIS);

							EntityUtil.saveOrUpdateEntity(ecBranchSuspendedDateNew);
						}
						else {
							ECBranchSuspendedDate ecBranchSuspendedDate = session.get(ECBranchSuspendedDate.class, spIn.getAsString(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_OBJID));

							if (!StringUtils.equals(MKKDateTimeUtil.formatAsMKKDate(ecBranchSuspendedDate.getStarDate()), spIn.getAsString(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_START_DATE))
							        || !StringUtils.equals(MKKDateTimeUtil.formatAsMKKDate(ecBranchSuspendedDate.getEndDate()),
							                spIn.getAsString(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE))) {
								ECBranchSuspendedDate ecBranchSuspendedDateNew = new ECBranchSuspendedDate();
								
								ecBranchSuspendedDateNew.setEcBranchSuspendedDateId(HibernateUtil.getSequenceValue(SEQ_EC_BRANCH_SUSPENDED_DATES_ID));
								ecBranchSuspendedDateNew.setEcBranchOid(spIn.getAsString(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_BRANCH_OID));
								ecBranchSuspendedDateNew.setStarDate(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_START_DATE)));
								ecBranchSuspendedDateNew.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE)));
								ecBranchSuspendedDateNew.setApFlag(KSPConstants.ACTIVE);
								ecBranchSuspendedDateNew.setOldSuspendedDateOid(ecBranchSuspendedDate.getObjid());
								ecBranchSuspendedDateNew.setOpStat(KSPConstants.OP_STAT_GUNCELLEME);

								EntityUtil.saveOrUpdateEntity(ecBranchSuspendedDateNew);
							}

						}
					}
				}
				
				session.flush();
			}

			/**
			 * Bildirim kaydı atılır.
			 */
			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, SUCCESS, true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.SERVICE_US10_EC_BRANCH_USER_AUTH_CREATOR)
	public SP eCBranchUserAuthCreator(SP spin) throws KSPException  {
		try {
			Session session = HibernateUtil.getSession();
			ECBranch exBranch = session.get(ECBranch.class, spin.getAsString("EC_BRANCH_OID"));
			String mbrUserObjid = spin.getAsString("AUTH_USER_OID");
			String opStat = spin.getAsString("OP_STAT");
			String opMbrUserOid = spin.getAsString("OP_USER_OID");
			MbrUser mbrUser = session.get(MbrUser.class, mbrUserObjid);
			ECBranchUserAuth auth = new ECBranchUserAuth();
			auth.setEcBranch(exBranch);
			auth.setMbrUser(mbrUser);
			auth.setOpStat(opStat);
			auth.setOpMbrUserOid(opMbrUserOid);
			session.save(auth);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_US10_ELUS_NEW_BRANCH_CAPACITY)
	public SP createNewBranchCapacity(SP spIn) throws KSPException {
		try {
			String branchCode   = spIn.getAsString(BRANCH_CODE);
			String secTypeOid   = USUtil.getSecTypeByCode(spIn.getAsString(PARAM_KEY_SEC_TYPE_CODE)).getAsString(PARAM_KEY_SEC_TYPE_OID);
			BigDecimal capacity = new BigDecimal(spIn.getAsString(CAPACITY));
			String senderUser   = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
			String userType     = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE);
			String senderMember = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);

			SP spMember = USUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString(MBR_ID), "", "");
			String mbrIdOid = spMember.getAsString(MBR_OID);

			/**
			 * Kapasite tanımlama işlevi için kapasite bilgisi sıfırdan farklı olmalıdır. Hata Kodu:US10
			 */
			if (capacity.compareTo(BigDecimal.ZERO) <= 0)
				throw new KSPException(ErrorConstants.US10_errorCode, US10_ERROR_DESC);
			
			if (capacity.add(USUtil.getTotalBranchCpacity(mbrIdOid)).compareTo(USUtil.getTotalCpacity(mbrIdOid)) > 0)
				throw new KSPException(ErrorConstants.US63_errorCode);
			
			/**
			 * Kapasite bilgilerinin tanımlanması için, şube adres bilgileri tanımlı olmalıdır. Hata Kodu:US16
			 */
			ECBranch branch = USUtil.findBranchObj(spIn.getAsString(MBR_ID), branchCode);
			if (branch == null)
				throw new KSPException(ErrorConstants.US16_errorCode, "Kapasite bilgilerinin tanımlanması için, şube adres bilgileri tanımlı olmalıdır.");

			String branchOid = branch.getObjid();

			USUtil.accessControlAskForPrivilage(senderUser, KSPConstants.ELUS, USConstants.CREATE_NEW_BRANCH_CAPACITY, senderMember, null);

			/**
			 * Aynı lisanslı depo, şubeye ait Sube Bilgileri tablosunda OP_STAT='GR' veya 'ON' durumunda kayıt olmamalıdır. Hata Kodu: US12
			 */
			if (isCapacityExists(mbrIdOid, branchOid, secTypeOid, true))
				throw new KSPException(ErrorConstants.US12_errorCode,  "Aynı lisanslı depo, şube ve ürün cinsine ait, Şube Kapasite tablosunda, kapasitesi sıfırdan farklı OP_STAT='GR' veya 'ON' durumunda kayıt olmamalıdır.");

			/**
			 * EC_BRANCH_CPCITY tablosuna kayıt atılır.
			 */
			ECBranchCpcity branchCapacity = new ECBranchCpcity();
			branchCapacity.setBranch(branch);
			branchCapacity.setSecTypeOid(secTypeOid);
			branchCapacity.setCapacity(capacity);
			branchCapacity.setOpStat(USConstants.GIRIS);
			branchCapacity.setOpDate(new MKKDateTime().getDateTime());
			branchCapacity.setEntryMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			
			Session session = HibernateUtil.getSession();
			session.save(branchCapacity);
			session.flush();

			/**
			 * Bildirim kaydı atılır.
			 */
			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, SUCCESS, true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_US10_ELUS_UPDATE_BRANCH_CAPACITY)
	public SP updateBranchCapacity(SP spIn) throws KSPException {
		try {
			String branchCode   = spIn.getAsString(BRANCH_CODE);
			String secTypeCode  = spIn.getAsString(PARAM_KEY_SEC_TYPE_CODE);
			String secTypeOid   = USUtil.getSecTypeByCode(secTypeCode).getAsString(PARAM_KEY_SEC_TYPE_OID);
			BigDecimal capacity = new BigDecimal(spIn.getAsString(CAPACITY));
			String senderUser   = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
			String senderMember = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);
			String userType     = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE);

			SP spMember = USUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString(MBR_ID), "", "");
			String mbrIdOid = spMember.getAsString(MBR_OID);

			ECBranch branch = USUtil.findBranchObj(spIn.getAsString(MBR_ID), branchCode);
			String branchOid = branch.getObjid();

			if (capacity.add(USUtil.getTotalBranchCpacityForUpdatedBranch(mbrIdOid, branchOid, secTypeOid)).add(USUtil.getTotalBranchCpacityForOtherBranch(mbrIdOid, branchOid)).compareTo(USUtil.getTotalCpacity(mbrIdOid)) > 0)
				throw new KSPException(ErrorConstants.US63_errorCode);

			if (capacity.compareTo(USUtil.getTotalBalance(secTypeCode, branchCode)) < 0)
				throw new KSPException(ErrorConstants.US69_errorCode, "Şube kapasitesi Lisanslı depoya ait ISIN+Kıymet Türü bazında bakiye bilgisinden düşük olmamalıdır.");

	
			USUtil.accessControlAskForPrivilage(senderUser, KSPConstants.ELUS, USConstants.UPDATE_BRANCH_CAPACITY, senderMember, null);

			/**
			 * Aynı lisanslı depo Şube Kapasite tablosunda GN durumunda kayıt olmamalıdır. Hata Kodu: US13
			 */
			if (isCapacityExists(mbrIdOid, branchOid, secTypeOid, false))
				throw new KSPException(ErrorConstants.US13_errorCode, "Aynı lisanslı depo, şube ve ürün cinsine ait, Şube Kapasite tablosunda GN durumunda kayıt olmamalıdır.");
			
			ECBranchCpcity branchCapacity = new ECBranchCpcity();
			branchCapacity.setBranch(branch);
			branchCapacity.setSecTypeOid(secTypeOid);
			branchCapacity.setCapacity(capacity);
			branchCapacity.setOpStat(USConstants.GUNCELLEME);
			branchCapacity.setOpDate(new MKKDateTime().getDateTime());
			branchCapacity.setEntryMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			
			Session session = HibernateUtil.getSession();
			session.save(branchCapacity);
			session.flush();

			/**
			 * Bildirim kaydı atılır.
			 */
			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, SUCCESS, true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.SERVICE_US10_ELUS_NEW_BRANCH_SUB_CAPACITY)
	public SP createBranchSubCapacity(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String messageOid   = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String capacityOid  = spIn.getAsString(PARAM_KEY_CAPACITY_OID);
			String commTypeOid  = spIn.getAsString(PARAM_KEY_COMM_TYPE_OID);
			BigDecimal capacity = spIn.get(CAPACITY).toBigDecimal();
			
			if (capacity.compareTo(BigDecimal.ZERO) <= 0)
				throw new KSPException(ErrorConstants.US10_errorCode, US10_ERROR_DESC);
			
			ECBranchCpcity branchCapacity = session.get(ECBranchCpcity.class, capacityOid);
			if(branchCapacity == null)
				throw new KSPException(ErrorConstants.US104_errorCode, "Şube kapasite bilgisi tanımlı olmalıdır");
			
			if (capacity.add(USUtil.getTotalSubCapacity(branchCapacity.getObjid())).compareTo(branchCapacity.getCapacity()) > 0)
				throw new KSPException(ErrorConstants.US106_errorCode, "Toplam alt kapasite bilgisi, şube kapasite bilgisinden fazla olmamalıdır.");
			
			List<String> opStatList = new ArrayList<>();
			opStatList.add(KSPConstants.OP_STAT_GIRIS);
			opStatList.add(KSPConstants.OP_STAT_ONAY);
			if (USUtil.isSubCapacityExists(branchCapacity.getObjid(), commTypeOid, opStatList, true))
				throw new KSPException(ErrorConstants.US108_errorCode,  "Aynı ürün cinsi ve Tip/Çeşit/Bölge ye ait, Şube Alt Kapasite tablosunda, kapasitesi sıfırdan farklı OP_STAT='GR' veya 'ON' durumunda kayıt olmamalıdır.");
			
			ECCommodityType commodityType = CacheHelper.getCacheByOid(commTypeOid, ECCommodityType.class);
			
			ECBranchSubCapacity branchSubCapacity = new ECBranchSubCapacity();
			branchSubCapacity.setBranchCapacity(branchCapacity);
			branchSubCapacity.setCommodityType(commodityType);
			branchSubCapacity.setCapacity(capacity);
			branchSubCapacity.setOpStat(USConstants.GIRIS);
			branchSubCapacity.setOpDate(new MKKDateTime().getDateTime());
			branchSubCapacity.setEntryMsgOid(messageOid);
			branchSubCapacity.setStockAmount(BigDecimal.ZERO);
			
			session.save(branchSubCapacity);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.SERVICE_US10_ELUS_UPDATE_BRANCH_SUB_CAPACITY)
	public SP updateBranchSubCapacity(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String messageOid     = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String subCapacityOid = spIn.getAsString(PARAM_KEY_SUB_CAPACITY_OID);
			BigDecimal capacity   = spIn.get(CAPACITY).toBigDecimal();
			
			ECBranchSubCapacity olderBranchSubCapacity = session.get(ECBranchSubCapacity.class, subCapacityOid);
			if(olderBranchSubCapacity == null)
				throw new KSPException(ErrorConstants.US105_errorCode, "Şube alt kapasite bilgisi tanımlı olmalıdır");
			
			if (capacity.compareTo(olderBranchSubCapacity.getStockAmount()) < 0)
				throw new KSPException(ErrorConstants.US006_errorCode,
				        String.format("EC_BRANCH_SUB_CAPACITY tablsoundaki STOCK_AMOUNT (%s) değerinden büyük bir değer olmalıdır.", olderBranchSubCapacity.getStockAmount()),
				        new String[] { String.valueOf(olderBranchSubCapacity.getStockAmount()) });
			
			BigDecimal totalSubCapacity = USUtil.getTotalSubCapacity(olderBranchSubCapacity.getBranchCapacity().getObjid());
			// Subtract updated sub capacity
			totalSubCapacity = totalSubCapacity.subtract(olderBranchSubCapacity.getCapacity());
			
			// Add new capacity
			totalSubCapacity = totalSubCapacity.add(capacity);
			
			if (totalSubCapacity.compareTo(olderBranchSubCapacity.getBranchCapacity().getCapacity()) > 0)
				throw new KSPException(ErrorConstants.US106_errorCode, "Toplam alt kapasite bilgisi, şube kapasite bilgisinden fazla olmamalıdır.");
			
			List<String> opStatList = new ArrayList<>();
			opStatList.add(KSPConstants.OP_STAT_GUNCELLEME);
			if (USUtil.isSubCapacityExists(olderBranchSubCapacity.getBranchCapacity().getObjid(), olderBranchSubCapacity.getCommodityType().getObjid(), opStatList, false))
				throw new KSPException(ErrorConstants.US107_errorCode, "Aynı ürün cinsi ve tip/çeşit/bölge ye ait, Şube Alt Kapasite tablosunda GN durumunda kayıt olmamalıdır.");

			ECBranchSubCapacity branchSubCapacity = new ECBranchSubCapacity();
			branchSubCapacity.setBranchCapacity(olderBranchSubCapacity.getBranchCapacity());
			branchSubCapacity.setCommodityType(olderBranchSubCapacity.getCommodityType());
			branchSubCapacity.setStockAmount(olderBranchSubCapacity.getStockAmount());
			branchSubCapacity.setCapacity(capacity);
			branchSubCapacity.setOpStat(KSPConstants.OP_STAT_GUNCELLEME);
			branchSubCapacity.setOpDate(new MKKDateTime().getDateTime());
			branchSubCapacity.setEntryMsgOid(messageOid);
			
			session.save(branchSubCapacity);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_US10_ELUS_NEW_LD_YS_DETAIL)
	public SP createLdYsDetail(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();

		try {

			BigDecimal capacity = spIn.existsKey(LD_CAPACITY) ? spIn.get(LD_CAPACITY).toBigDecimal() : BigDecimal.ZERO;
			String ldMember = spIn.getAsStringNotFound(LD_MEMBER);
			String shortName = spIn.getAsStringNotFound(SHORT_NAME);
			String startDate = spIn.getAsStringNotFound(START_DATE);
			String endDate = spIn.getAsStringNotFound(END_DATE);
			String sender = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
			String senderMember = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);
			String memberType = spIn.getAsString(MEMBER_TYPE);
			String secTypeCodes = spIn.existsKey(SEC_TYPE_CODES) ? spIn.getAsString(SEC_TYPE_CODES) : "";

			String ecDefinition = spIn.existsKey(LD_YS_DEFINITION) ? spIn.getAsString(LD_YS_DEFINITION) : "";

			SP spMember;
			spMember = USUtil.call_ACCOUNT_GET_MEMBER(ldMember, "", "");
			String mbrIdOid = spMember.getAsString(MBR_OID);

			USUtil.accessControlAskForPrivilage(sender, KSPConstants.ELUS, USConstants.CREATE_NEW_LD_YS_DETAIL, senderMember, null);

			session = HibernateUtil.getSession();
			@SuppressWarnings("unchecked")
			Query<ECLdwhDetail> q = session.createQuery("select ecd from ECLdwhDetail ecd where ecd.opStat in(:opStat1, :opStat2) and ecd.mbrIdOid= :mbrIdOid");
			q.setParameter("mbrIdOid", mbrIdOid);
			q.setParameter("opStat1", USConstants.GIRIS);
			q.setParameter("opStat2", USConstants.ONAY);
			List<?> it = q.list();
			if (!it.isEmpty()) {
				throw new KSPException(ErrorConstants.US12_errorCode);
			}
			if (StringUtils.equals(USConstants.FROM_LD, memberType)) {
				if (capacity.compareTo(new BigDecimal(0)) <= 0) {
					throw new KSPException(ErrorConstants.US10_errorCode, US10_ERROR_DESC);
				}
				if (USUtil.getTotalBranchCpacity(mbrIdOid).compareTo(capacity) > 0)
					throw new KSPException(ErrorConstants.US60_errorCode);
			}
			ECLdwhDetail ecd = new ECLdwhDetail();
			if (StringUtils.equals(USConstants.FROM_LD, memberType)) {
				ecd.setCapacity(capacity);
				ecd.setSecTypeCodes(secTypeCodes);
				ecd.setShortName(shortName);
			}
			if (MKKDateTimeUtil.parseMKKDateFormattedString(startDate).after(MKKDateTimeUtil.parseMKKDateFormattedString(endDate)))
				throw new KSPException(ErrorConstants.US62_errorCode);

			ecd.setMbrIdOid(mbrIdOid);
			ecd.setMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			ecd.setOpDate(new MKKDateTime().getDateTime());
			ecd.setStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(startDate));
			ecd.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(endDate));
			ecd.setOpStat(USConstants.GIRIS);
			ecd.setEcDefinition(ecDefinition);
			session.save(ecd);
			session.flush();

			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, SUCCESS, true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_US10_ELUS_UPDATE_LD_YS_DETAIL)
	public SP updateLdYsDetail(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();

		try {

			BigDecimal capacity = spIn.existsKey(LD_CAPACITY) ? spIn.get(LD_CAPACITY).toBigDecimal() : BigDecimal.ZERO;
			String ldMember = spIn.existsKey(LD_MEMBER) ? spIn.getAsString(LD_MEMBER) : "";
			String shortName = spIn.existsKey(SHORT_NAME) ? spIn.getAsString(SHORT_NAME) : "";
			String startDate = spIn.existsKey(START_DATE) ? spIn.getAsString(START_DATE) : "";
			String endDate = spIn.existsKey(END_DATE) ? spIn.getAsString(END_DATE) : "";
			String sender = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
			String senderMember = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);
			String memberType = spIn.getAsString(MEMBER_TYPE);
			String secTypeCodes = spIn.existsKey(SEC_TYPE_CODES) ? spIn.getAsString(SEC_TYPE_CODES) : "";
			String ecDefinition = spIn.existsKey(LD_YS_DEFINITION) ? spIn.getAsString(LD_YS_DEFINITION) : "";

			SP spMember;
			spMember = USUtil.call_ACCOUNT_GET_MEMBER(ldMember, "", "");
			String mbrIdOid = spMember.getAsString(MBR_OID);

			USUtil.accessControlAskForPrivilage(sender, KSPConstants.ELUS, USConstants.CREATE_UPDATE_LD_YS_DETAIL, senderMember, null);

			session = HibernateUtil.getSession();
			@SuppressWarnings("unchecked")
			Query<ECLdwhDetail> q = session.createQuery("select ecd from ECLdwhDetail ecd where ecd.opStat in(:opStat1) and ecd.mbrIdOid= :mbrIdOid");
			q.setParameter("mbrIdOid", mbrIdOid);
			q.setParameter("opStat1", USConstants.GUNCELLEME);
			List<?> it = q.list();
			if (!it.isEmpty()) {
				throw new KSPException(ErrorConstants.US12_errorCode);
			}
			if (StringUtils.equals(USConstants.FROM_LD, memberType)) {
				if (capacity.compareTo(new BigDecimal(0)) <= 0) {
					throw new KSPException(ErrorConstants.US10_errorCode, US10_ERROR_DESC);
				}
				if (USUtil.getTotalBranchCpacity(mbrIdOid).compareTo(capacity) > 0)
					throw new KSPException(ErrorConstants.US60_errorCode);

			}

			ECLdwhDetail ecd = new ECLdwhDetail();
			if (StringUtils.equals(USConstants.FROM_LD, memberType)) {
				ecd.setCapacity(capacity);
				ecd.setSecTypeCodes(secTypeCodes);
				ecd.setShortName(shortName);
			}
			ecd.setMbrIdOid(mbrIdOid);
			ecd.setMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			ecd.setOpDate(new MKKDateTime().getDateTime());
			ecd.setStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(startDate));
			ecd.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(endDate));
			ecd.setOpStat(USConstants.GUNCELLEME);
			ecd.setEcDefinition(ecDefinition);
			session.save(ecd);
			session.flush();

			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, SUCCESS, true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
	
	private boolean isCapacityExists(String mbrIdOid, String branchOid, String secTypeOid, boolean isNewRecord) throws CSException {
		try {
			List<String> opStatList = new ArrayList<>();
			if (isNewRecord) {
				opStatList.add(USConstants.GIRIS);
				opStatList.add(USConstants.ONAY);
			}
			else
				opStatList.add(USConstants.GUNCELLEME);
			
			ECBranchCpcity branchCpacity = USUtil.getBranchCpacity(mbrIdOid, branchOid, secTypeOid, opStatList, isNewRecord);
			return branchCpacity != null;
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		
		return false;
	}
	
}