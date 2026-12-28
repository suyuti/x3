package tr.com.mkk.ksp.ivr.util;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.InvRegPasswdReq;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.ivr.constant.IVRConstants;
import tr.com.mkk.ksp.ivr.constant.IVRMsgFunctionConstants;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.IVRIntegration)
public class ServiceUtil {

	/**
	 * 
	 * SEC_GET_SEC_CLASS servisini çağırır.
	 * 
	 * @param ISIN
	 * @return SP içinde ISIN, OBJID, SEC_CLASS_CODE, SEC_CLASS_DESC, COMM_LIMIT
	 * @throws KSPException
	 */
	public static SP getSecClassByIsin(String isin) throws KSPException {
		SP tmpSP = new SP();
		try {
			tmpSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			tmpSP.put("ISIN", isin);
			return ServiceExecuter.execute(tmpSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
	
	public static SP getIsinInfoByAloMKKCodeForWS(SP spin) throws KSPException {

		Session session = null;
		List list = null;
		SP spout = new SP();

		try {

			session = HibernateUtil.getSession();

			Object row[] = null;

			Query<?> query = session.createQuery("select isin.isin, isin.alomkk, isin.ivrCode,ismic.exchCode, isin.isinDesc " +
					"from Isin as isin, IsinsMic as ismic where isin.alomkk =:alomkk and isin.objid=ismic.isin.objid order by isin.isin");
			query.setParameter("alomkk", new BigDecimal(spin.getAsString("ALO_MKK_CODE")));
			list = query.list();
			if (list.size() > 0) {
				row = (Object[]) list.get(0);

				spout.put("ISIN", row[0].toString());
				spout.put("ALO_MKK_CODE", row[1].toString());
				spout.put("IVR_CODE", row[2].toString());
				spout.put("EXCH_CODE", row[3].toString());
				spout.put("ISIN_DESC", row[4].toString());

				return spout;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;

	}
	
	public static SP getIsinInfoForWS(SP spin) throws KSPException {

		Session session = null;
		List list = null;
		SP spout = new SP();

		try {

			session = HibernateUtil.getSession();

			Object row[] = null;

			Query<?> query = session.createQuery("select isin.isin, isin.alomkk, isin.ivrCode,ismic.exchCode, isin.isinDesc " +
					"from Isin as isin, IsinsMic as ismic where isin.isin =:isin and isin.objid=ismic.isin.objid order by isin.isin");
			query.setParameter("isin", spin.getAsString("ISIN"));
			list = query.list();
			if (list.size() > 0) {
				row = (Object[]) list.get(0);

				spout.put("ISIN", row[0].toString());
				spout.put("AloMKKNo", row[1].toString());
				spout.put("IVRSecurityDefinition", row[2].toString());
				spout.put("XISTCode", row[3].toString());
				spout.put("Title", row[4].toString());

				return spout;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}
	
	@MksService(serviceName = MksServiceEnum.ACCOUNT_INVESTOR_PASSWORD_REQUEST)
	public SP save(SP spin) throws KSPException {
		SP spout = new SP();

		Session session = null;

		String msgOid = spin.getAsString("MESSAGE_OID");
		String purpose = spin.getAsString("PURPOSE");
		String sendMember = spin.getAsString("SENDER_MEMBER");
		String userCode = spin.get("SENDER").toString();
		String invRegNo = spin.getAsString("INV_REG_NO");

		try {
			
			String comPrice = CacheUtil.getGeneralParamByKeyCode("TH82_COM_PRICE", "8").getKeyValue();

			if (spin.existsAndNotBlank("CST_MEMBER_CODE")) {
				sendMember = spin.getAsString("CST_MEMBER_CODE");
			}

			session = HibernateUtil.getSession();
			Member member = new MemberModel().findByMbrId(sendMember);

			SP userSP = new SP();
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP.put("USER_CODE", userCode);
			userSP = ServiceExecuter.execute(userSP);

			Investor investor = getInvestorByRegNo(invRegNo);
			if (investor == null) {
				throw new KSPException(ErrorConstants.YB02_errorCode, "Sicil numarası sistemde tanımlı olmalıdır");
			}
			
			boolean isForeign =  StringUtils.equals(investor.getForeignFlg(), KSPConstants.UYRUK_YABANCI);

			String addressLogOid = null;

			if (userSP.getAsString("USERCODE").equals(KSPConstants.MKK_IVR_USER)) {
				SP addressSP = new SP();
				addressSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ADDRESS_LOGS_OF_INVESTOR);
				addressSP.put("INV_OID", investor.getObjid());
				addressSP = ServiceExecuter.execute(addressSP);
				addressLogOid = addressSP.getAsStringNotFound("OID");
				
			}

			/* Yatırımcı talep eden üyedeki herhangi bir hesabını bulur */
			String csdAccIdOid = "";
			SP accountSP = new SP();
			accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
			accountSP.put("CRI_REG_NO", investor.getRegistryNo());
			accountSP.put("MBR_ID", sendMember);
			accountSP = ServiceExecuter.execute(accountSP);

			if (!accountSP.isEmpty()) {
				csdAccIdOid = accountSP.getAsString("LIST", 0, "ACC_OID");
			}

			if (!userSP.getAsString("USERCODE").equals(KSPConstants.MKK_IVR_USER) && !userSP.getAsString("USERCODE").equals(KSPConstants.EYATUSER)) {
				if (!userSP.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI)) {
					if (!isInvestorDefinedInMbr(invRegNo, sendMember)) {
						throw new KSPException(ErrorConstants.Y141_errorCode, "Sicil numarası üyede tanımlı olmalıdır");
					}
				}
			}

			/**
			 * passPrintStat =H ve passArrivalStat =H olan kayıt olmamalıdır.
			 */
			Query<?> query = session.createQuery("select irpr from InvRegPasswdReq irpr where irpr.RegistryNoOid.objid =:RegistryNoOid "
					+ "and irpr.OpStat =:OpStat order by irpr.ReqDate desc ");
			query.setParameter("RegistryNoOid", investor.getObjid());
			query.setParameter("OpStat", KSPConstants.OP_STAT_AKTIF);
			List list = query.list();

			InvRegPasswdReq invRegPasswdTemp = null;
			List listTemp = null;
			if (list.size() > 0) {
				invRegPasswdTemp = (InvRegPasswdReq) list.get(0);

				Query<?> queryInvRegPassReq = session.createQuery("select irpr from InvRegPasswdReq irpr where irpr.RegistryNoOid.objid =:RegistryNoOid "
						+ " and irpr.OpStat =:OpStat and irpr.PassPrintStat =:PassPrintStat and irpr.PassArrivalStat =:PassArrivalStat "
						+ " and irpr.ReqDate = to_date(:ReqDate ,'yyyyMMdd') ");
				queryInvRegPassReq.setParameter("RegistryNoOid", investor.getObjid());
				queryInvRegPassReq.setParameter("OpStat", KSPConstants.OP_STAT_AKTIF);
				queryInvRegPassReq.setParameter("PassPrintStat", KSPConstants.STAT_HAYIR);
				queryInvRegPassReq.setParameter("PassArrivalStat", KSPConstants.STAT_HAYIR);
				queryInvRegPassReq.setParameter("ReqDate", invRegPasswdTemp.getReqDate());
				listTemp = queryInvRegPassReq.list();

				if (!listTemp.isEmpty()) {
					if (!userCode.equals(KSPConstants.MKK_IVR_USER)) {
						if (userSP.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI))
							throw new KSPException(ErrorConstants.TM462_errorCode,
									"Kullanıcı MKK kullanıcısı ise Sicil numarasına ait SİCİL ŞİFRESİ GÖNDERİLECEK YATIRIMCI listesinde yatırımcının en son talep tarihine ait SICIL_SIFRE _ULASIM sahası: “B-Bulunamadı” olan bir kayıt olmalıdır");

						else
							throw new KSPException(ErrorConstants.YB09_errorCode,
									"Sicil numarasına ait SİCİL ŞİFRESİ GÖNDERİLECEK YATIRIMCI listesinde kayıt var ise, SICIL_SIFRE _ULASIM sahası:Evet  ‘E’ veya Bulunamadı : ‘B’ olmalıdır");
					}
				}
			}

			InvRegPasswdReq invRegPasswd = null;
			if (list.size() > 0) {
				invRegPasswd = (InvRegPasswdReq) list.get(0);
				if (!userCode.equals(KSPConstants.MKK_IVR_USER)) {
					if (userSP.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI)) {
						if (!invRegPasswd.getPassArrivalStat().equals(KSPConstants.STAT_BULUNAMADI)) {
							throw new KSPException(ErrorConstants.TM462_errorCode,
									"Kullanıcı MKK kullanıcısı ise Sicil numarasına ait SİCİL ŞİFRESİ GÖNDERİLECEK YATIRIMCI listesinde yatırımcının en son talep tarihine ait SICIL_SIFRE _ULASIM sahası: “B-Bulunamadı” olan bir kayıt olmalıdır");
						}
						/***
						 * sonradan eklenen tm47 kodu>>En son son talep tarihine ait
						 * ula??m durumu bulunamad? olan kayd?n, gönderim tarihi
						 * dolu olmal?d?r
						 */

						if (StringUtils.isEmpty(invRegPasswd.getPassSendDate())) {
							throw new KSPException(ErrorConstants.TM47_errorCode,
									"En son son talep tarihine ait ula??m durumu bulunamad? olan kayd?n, gönderim tarihi dolu olmal?d?r");

						}
						/**/
						int count = 0;
						for (int i = 0; i < list.size(); i++) {
							InvRegPasswdReq temp = (InvRegPasswdReq) list.get(i);
							if (temp.getPassArrivalStat().equals(KSPConstants.STAT_BULUNAMADI) && temp.getCommCollectStat().equals(KSPConstants.STAT_HAYIR)) {
								count++;
							}
							else {
								break;
							}
						}

						int maxCount = Integer.parseInt(KSPConstants.DEFAULT_TH80_ARRIVAL_COUNT);
						try {
							maxCount = Integer
									.parseInt(CacheUtil.getGeneralParamByKeyCode(IVRConstants.ACCOUNT_TH80_MAX_ARRIVAL_COUNT).getKeyValue());
						}
						catch (Exception e) {
							// GENERAL_PARAMS tablosunda bu kayıt bulunamadı veya
							// sayısal bir deger degil.
						}

						if (count >= maxCount) {
							throw new KSPException(ErrorConstants.TM466_errorCode,
									"MKK kullanıcısı için şifre ulaşım parametresinden büyük kayıt olamaz.");
						}
					}
					else {
						if (invRegPasswd.getPassArrivalStat().equals(KSPConstants.STAT_HAYIR)) {
							throw new KSPException(ErrorConstants.YB09_errorCode,
									"Sicil numarasına ait SİCİL ŞİFRESİ GÖNDERİLECEK YATIRIMCI listesinde kayıt var ise, SICIL_SIFRE _ULASIM sahası:Evet  ‘E’ veya Bulunamadı : ‘B’ olmalıdır");
						}
					}
				}

				if (userCode.equals(KSPConstants.MKK_IVR_USER) || invRegPasswd.getPassArrivalStat().equals(KSPConstants.STAT_EVET)) {
					// Eski kayıt update edilir.
					if (invRegPasswd.getCommCollectStat().equals(KSPConstants.STAT_X)) {
						invRegPasswd.setCommCollectStat(KSPConstants.STAT_F);
						invRegPasswd.setReqDate(new MKKDateTime(true).toDateString());
						invRegPasswd.setPwdStat(KSPConstants.STAT_T);

						session.update(invRegPasswd);
						session.flush();
					}

					// Yeni bir kayıt insert edilir.
					invRegPasswd = new InvRegPasswdReq();
					invRegPasswd.setMbrIdOid(member);
					invRegPasswd.setMbrUsercodeOid(userSP.getAsString("USER_OID"));
					invRegPasswd.setPassArrivalStat(KSPConstants.STAT_HAYIR);
					invRegPasswd.setPassPrintDate(new MKKDateTime(true).toDateString());
					invRegPasswd.setCommAmount(new BigDecimal(comPrice));
					invRegPasswd.setPassPrintStat(StringUtils.equals(spin.getAsStringNotFound("PURPOSE"), IVRMsgFunctionConstants.ACC_CTRL_WS_CREATE_INV_REG_NO_PASSWD) ? KSPConstants.STAT_X : isForeign ? KSPConstants.STAT_HAYIR : KSPConstants.STAT_EVET);
					invRegPasswd.setPassSendStat(KSPConstants.STAT_HAYIR);
					// talep eden üye ise kıymet sınıfı TLP olarak atanır.
					invRegPasswd.setClassCode(userCode.equals(KSPConstants.MKK_IVR_USER) ? KSPConstants.SECURITY_CLASS_CODE_IVR : KSPConstants.SECURITY_CLASS_CODE_TALEP);
					invRegPasswd.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					invRegPasswd.setRegistryNoOid(investor);
					invRegPasswd.setReqDate(new MKKDateTime(true).toDateString());
					invRegPasswd.setConRecPerson(spin.getAsStringNotFound("CON_REC_PERSON"));
					// yeni alanlar
					invRegPasswd.setCommCollectStat(StringUtils.equals(spin.getAsStringNotFound("PURPOSE"), IVRMsgFunctionConstants.ACC_CTRL_WS_CREATE_INV_REG_NO_PASSWD) ? KSPConstants.STAT_HAYIR : KSPConstants.STAT_EVET);
					invRegPasswd.setOpStat(KSPConstants.OP_STAT_AKTIF);
					// yeni alanlar
					invRegPasswd.setCsdAccIdOid(csdAccIdOid);
					invRegPasswd.setAddressLogOid(addressLogOid);

				}
				else if (invRegPasswd.getPassArrivalStat().equals(KSPConstants.STAT_BULUNAMADI)) {

					if (!invRegPasswd.getCommCollectStat().equals(KSPConstants.STAT_X)) {
						// Yeni bir kayıt insert edilir.
						invRegPasswd = new InvRegPasswdReq();
						invRegPasswd.setMbrIdOid(member);
						invRegPasswd.setMbrUsercodeOid(userSP.getAsString("USER_OID"));
						invRegPasswd.setPassArrivalStat(KSPConstants.STAT_HAYIR);
						invRegPasswd.setPassPrintStat(KSPConstants.STAT_HAYIR);
						invRegPasswd.setPassSendStat(KSPConstants.STAT_HAYIR);
						// talep eden üye ise kıymet sınıfı TLP olarak atanır.
						invRegPasswd.setClassCode(userCode.equals(KSPConstants.MKK_IVR_USER) ? KSPConstants.SECURITY_CLASS_CODE_IVR : KSPConstants.SECURITY_CLASS_CODE_TALEP);
						invRegPasswd.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						invRegPasswd.setRegistryNoOid(investor);
						invRegPasswd.setConRecPerson(spin.getAsStringNotFound("CON_REC_PERSON"));
						invRegPasswd.setReqDate(new MKKDateTime(true).toDateString());
						// yeni alanlar
						/*
						 * ulaşımı bulunamadı ve tahsil durumu hayır olan kayıt
						 * toplamı
						 */
						int count = 0;
						for (int i = 0; i < list.size(); i++) {
							InvRegPasswdReq temp = (InvRegPasswdReq) list.get(i);
							if (temp.getPassArrivalStat().equals(KSPConstants.STAT_BULUNAMADI) && temp.getCommCollectStat().equals(KSPConstants.STAT_HAYIR)) {
								count++;
							}
							else {
								break;
							}
						}

						int maxCount = Integer.parseInt(KSPConstants.DEFAULT_TH80_ARRIVAL_COUNT);
						try {
							maxCount = Integer
									.parseInt(CacheUtil.getGeneralParamByKeyCode(IVRConstants.ACCOUNT_TH80_MAX_ARRIVAL_COUNT).getKeyValue());
						}
						catch (Exception e) {
							// GENERAL_PARAMS tablosunda bu kayıt bulunamadı
							// veya sayısal bir deger degil.
						}

						if (count < maxCount)
							invRegPasswd.setCommCollectStat(KSPConstants.STAT_HAYIR);
						else
							invRegPasswd.setCommCollectStat(KSPConstants.STAT_EVET);
						invRegPasswd.setOpStat(KSPConstants.OP_STAT_AKTIF);
						// yeni alanlar
						invRegPasswd.setCsdAccIdOid(csdAccIdOid);

					}
					else if (invRegPasswd.getCommCollectStat().equals(KSPConstants.STAT_X)) {
						// Eski kayıt update edilir.
						invRegPasswd.setCommCollectStat(KSPConstants.STAT_F);
						invRegPasswd.setReqDate(new MKKDateTime(true).toDateString());
						invRegPasswd.setPwdStat(KSPConstants.STAT_T);

						session.update(invRegPasswd);
						session.flush();

						// Yeni bir kayıt insert edilir.
						invRegPasswd = new InvRegPasswdReq();
						invRegPasswd.setMbrIdOid(member);
						invRegPasswd.setMbrUsercodeOid(userSP.getAsString("USER_OID"));
						invRegPasswd.setPassArrivalStat(KSPConstants.STAT_HAYIR);
						invRegPasswd.setPassPrintStat(KSPConstants.STAT_HAYIR);
						invRegPasswd.setPassSendStat(KSPConstants.STAT_HAYIR);
						// talep eden üye ise kıymet sınıfı TLP olarak atanır.
						invRegPasswd.setClassCode(userCode.equals(KSPConstants.MKK_IVR_USER) ? KSPConstants.SECURITY_CLASS_CODE_IVR : KSPConstants.SECURITY_CLASS_CODE_TALEP);
						invRegPasswd.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						invRegPasswd.setRegistryNoOid(investor);
						invRegPasswd.setConRecPerson(spin.getAsStringNotFound("CON_REC_PERSON"));
						invRegPasswd.setReqDate(new MKKDateTime(true).toDateString());
						// yeni alanlar
						invRegPasswd.setCommCollectStat(KSPConstants.STAT_EVET);
						invRegPasswd.setOpStat(KSPConstants.OP_STAT_AKTIF);
						// yeni alanlar
						invRegPasswd.setCsdAccIdOid(csdAccIdOid);
					}
				}

			}
			else {
				if (!userCode.equals(KSPConstants.MKK_IVR_USER) && userSP.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI)) {
					throw new KSPException(ErrorConstants.TM462_errorCode,
							"Kullanıcı MKK kullanıcısı ise Sicil numarasına ait SİCİL ŞİFRESİ GÖNDERİLECEK YATIRIMCI listesinde yatırımcının en son talep tarihine ait SICIL_SIFRE _ULASIM sahası: “B-Bulunamadı” olan bir kayıt olmalıdır");
				}
				else {
					// Kayıt yoksa insert edilir.
					invRegPasswd = new InvRegPasswdReq();

					invRegPasswd.setMbrIdOid(member);
					invRegPasswd.setMbrUsercodeOid(userSP.getAsString("USER_OID"));
					invRegPasswd.setPassArrivalStat(KSPConstants.STAT_HAYIR);
					invRegPasswd.setPassPrintDate(new MKKDateTime(true).toDateString());
					invRegPasswd.setCommAmount(new BigDecimal(comPrice));
					invRegPasswd.setPassPrintStat(StringUtils.equals(spin.getAsStringNotFound("PURPOSE"), IVRMsgFunctionConstants.ACC_CTRL_WS_CREATE_INV_REG_NO_PASSWD) ? KSPConstants.STAT_X : isForeign ? KSPConstants.STAT_HAYIR : KSPConstants.STAT_EVET);
					invRegPasswd.setPassSendStat(KSPConstants.STAT_HAYIR);
					// talep eden üye ise kıymet sınıfı TLP olarak atanır.
					invRegPasswd.setClassCode(userCode.equals(KSPConstants.MKK_IVR_USER) ? KSPConstants.SECURITY_CLASS_CODE_IVR : KSPConstants.SECURITY_CLASS_CODE_TALEP);
					invRegPasswd.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					invRegPasswd.setRegistryNoOid(investor);
					invRegPasswd.setConRecPerson(spin.getAsStringNotFound("CON_REC_PERSON"));
					invRegPasswd.setReqDate(new MKKDateTime(true).toDateString());
					// yeni alanlar
					invRegPasswd.setCommCollectStat(StringUtils.equals(spin.getAsStringNotFound("PURPOSE"), IVRMsgFunctionConstants.ACC_CTRL_WS_CREATE_INV_REG_NO_PASSWD) ? KSPConstants.STAT_HAYIR : KSPConstants.STAT_EVET);
					invRegPasswd.setOpStat(KSPConstants.OP_STAT_AKTIF);
					// yeni alanlar
					invRegPasswd.setCsdAccIdOid(csdAccIdOid);
					invRegPasswd.setAddressLogOid(addressLogOid);

				}
			}

			if (null != invRegPasswd) {
				session.save(invRegPasswd);
				session.flush();
			}
			
			makeNotification(spin, msgOid, purpose, null, sendMember, "1", null, false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}
	
	public static void makeNotification(SP spIn, String messageOid, String purpose, String messageType, String senderMember, String orderIndex, Throwable t, boolean executeInNewTx)
	        throws KSPException {

		String errorCode = ErrorConstants._0000_errorCode;
		if (t != null) {
			errorCode = (t instanceof KSPException) ? ((KSPException) t).getCode() : ErrorConstants.SYS0_errorCode;
			spIn.put("EXCEPTION_DETAIL", t.getMessage());
		}
		
		if(messageType == null)
			messageType = new MsgFunctionModel().findByMsgFunction(purpose).getMsgType().getMsgType();

		if (orderIndex == null || orderIndex.equals("") || orderIndex.equals("0") || Long.parseLong(orderIndex) <= 0)
			orderIndex = "1";

		spIn.put("ERROR_CODE", errorCode);
		spIn.put("ORDER_INDEX", orderIndex);
		spIn.put("MESSAGE_OID", messageOid);
		spIn.put("SENDER_MEMBER", senderMember);
		spIn.put("PURPOSE", purpose);
		spIn.put("TYPE", messageType);

		if (spIn.existsAndNotBlank(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID))
			spIn.remove(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);

		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		if (executeInNewTx)
			ServiceExecuter.executeInNewTx(spIn);
		else
			ServiceExecuter.execute(spIn);
	}


	
	@SuppressWarnings("unchecked")
	public static Investor getInvestorByRegNo(String criRegisterNumber) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<Investor> query = session.createQuery("select inv from Investor as inv where inv.registryNo = :criRegisterNumber and inv.invStat != :invStat");
			query.setParameter("criRegisterNumber", Integer.parseInt(criRegisterNumber));
			query.setParameter("invStat", KSPConstants.PASIF);
			List<Investor> list = query.list();
			if (list.size() > 0) {
				return list.get(0);
			}
			else {
				return null;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
	
	public static boolean isInvestorDefinedInMbr(String criRegNo, String mbrId) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select accIdentity.objid " +
					"from AccsInMbr aim ,AccountIdentity accIdentity  " +
					"where aim.account.objid = accIdentity.account.objid and " +
					"accIdentity.investor.registryNo = :criRegNo and " +
					"aim.memberByMbrIdOid.mbrId = :mbrId");
			query.setParameter("criRegNo", Integer.parseInt(criRegNo));
			query.setParameter("mbrId", mbrId);
			List list = query.list();
			if (list.size() > 0) {
				return true;
			}
			else {
				return false;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}
	

	public static void updateMessage(String messageOid, String returnMessage, String errorCodeStr) {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE);

		spIn.put("MESSAGE_OID", messageOid);
		spIn.put("RETURN_MESSAGE", returnMessage);
		String errorCode = StringUtils.isNotBlank(errorCodeStr) ? errorCodeStr : ErrorConstants._0000_errorCode;
		spIn.put("ERROR_CODE_OID", new ErrorCodeModel().findByErrorCode(errorCode).getObjid());

		try {
			ServiceExecuter.executeInNewTx(spIn);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "IVR mesajinin durumu degistirilirken hata alinmistir !", e);
		}
	}



}
