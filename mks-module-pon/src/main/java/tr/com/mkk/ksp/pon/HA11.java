package tr.com.mkk.ksp.pon;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TYPE_CODE;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.BigDecimalFormatter;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.PonFieldMappingModel;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PonFieldMapping;
import tr.com.mkk.ksp.pon.orm.PublicOfferNotification;
import tr.com.mkk.ksp.pon.orm.PublicOfferNotificationLog;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.OSTDesc;
import tr.com.mkk.ksp.securities.orm.VDMKDesc;

/**
 * İhraç Talebi Giriş Onay / İptal İşlemlerinin gerçekleştirildiği sınıf.
 * 
 * @author vdogan
 * @author aaytar
 * @author merden
 */
@Component(name = MksComponent.Pon)
public class HA11 {
	/**
	 * İlk Halka Arz İPTAL işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PON_CANCELLATION)
	public SP processOrder_CANCEL_PON(SP orderSP) throws KSPException {
		Session session = null;

		try {

			PublicOfferNotification relatedPon = PonUtil
			        .getPonInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER)));
			String userType = PonUtil.call_ACCESS_CONTROL_GET_DEFINED_USER(orderSP.getAsString("SENDER"));
			if (!userType.equals(KSPConstants.MKK_KULLANICISI))
				throw new KSPException(ErrorConstants.TM132_errorCode, " Onaylayan Kullanıcı MKK Kullanıcısı olmalıdır.");

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));

			if (KSPConstants.MKK_KULLANICISI.equals(orderSP.getAsString("SENDER_TYPE"))) {
				if (orderSP.getAsString("SENDER_MEMBER").equals(orderSP.getAsString("RECEIVER")))
					privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
				else
					privilage.put("MBR_ID", orderSP.getAsString("RECEIVER"));
			}
			else
				privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP control = new SP();
			control.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			control.put("MEMBER_ID", privilage.getAsString("MBR_ID"));
			control = ServiceExecuter.execute(control);

			if (!(KSPConstants.ORDER_STATUE_ENTER.equals(relatedPon.getStateCode())))
				throw new KSPException(ErrorConstants.TM146_errorCode, "İptal edilmek istenen halka arz kaydının durumu GR olmalıdır");

			if (orderSP.get(PonConstants.PON_OFFER_REFERENCE_NUMBER) == null)
				throw new KSPException(ErrorConstants.TM191_errorCode, "Validation Error : Reference numarası dolu olmalıdır.");

			session = HibernateUtil.getSession();

			PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_OP_CODE);

			PublicOfferNotificationLog log = new PublicOfferNotificationLog();
			log.setPon(relatedPon);
			log.setIssuerMbrCodeOid(control.getAsString("MBR_OID"));
			log.setNewValue(KSPConstants.ORDER_STATUE_FIRST_REFUSE);
			log.setOldValue(relatedPon.getStateCode());
			log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			log.setUpdatedField(mapping);
			session.save(log);

			if (orderSP.existsKey(PonConstants.PON_EXPLANATION))
				relatedPon.setExplanation(orderSP.getAsString(PonConstants.PON_EXPLANATION));
			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_FIRST_REFUSE);

			relatedPon.setBoardPrice(orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal());
			relatedPon.setPaidPrice(orderSP.get(PonConstants.PON_PAID_BOARD_PRICE).toBigDecimal());

			session.update(relatedPon);

			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		finally {

		}
		return new SP();
	}

	/**
	 * İlk Halka Arz ONAY işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PON_CONFIRM)
	public SP processOrder_CONFIRM_PON(SP orderSP) throws KSPException {
		Session session = null;
		try {

			PublicOfferNotification relatedPon = PonUtil
			        .getPonInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER)));

			String userType = PonUtil.call_ACCESS_CONTROL_GET_DEFINED_USER(orderSP.getAsString("SENDER"));
			if (!userType.equals(KSPConstants.MKK_KULLANICISI)) {
				throw new KSPException(ErrorConstants.TM132_errorCode, " Onaylayan Kullanıcı MKK Kullanıcısı olmalıdır.");

			}

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			if (KSPConstants.MKK_KULLANICISI.equals(orderSP.getAsString("SENDER_TYPE"))) {
				if (orderSP.getAsString("SENDER_MEMBER").equals(orderSP.getAsString("RECEIVER")))
					privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
				else
					privilage.put("MBR_ID", orderSP.getAsString("RECEIVER"));
			}
			else
				privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP control = new SP();
			control.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			control.put("MEMBER_ID", privilage.getAsString("MBR_ID"));
			control = ServiceExecuter.execute(control);

			if (!(KSPConstants.ORDER_STATUE_ENTER.equals(relatedPon.getStateCode())))
				throw new KSPException(ErrorConstants.TM146_errorCode, "Onaylanmak istenen Halka Arz Kaydının durumu GR olmalıdır.");

			if (orderSP.get(PonConstants.PON_OFFER_REFERENCE_NUMBER) == null)
				throw new KSPException(ErrorConstants.TM191_errorCode, "Validation Error : Reference numarası dolu olmalıdır.");

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(true), new MKKDateTime(relatedPon.getProcessDate())))
				throw new KSPException(ErrorConstants.T065_errorCode, " İlgili emrin işlem tarihi"
				        + new MKKDateTime(relatedPon.getProcessDate()).toFormatedString(MKKDateTimeFormat.Date_Dot) + " güncel tarihten sonraki bir tarihe ait.");

			session = HibernateUtil.getSession();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_OP_CODE);
			PublicOfferNotificationLog log = new PublicOfferNotificationLog();
			log.setPon(relatedPon);
			log.setIssuerMbrCodeOid(control.getAsString("MBR_OID"));
			log.setNewValue(KSPConstants.ORDER_STATUE_FIRST_ACCEPT);
			log.setOldValue(relatedPon.getStateCode());
			log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			log.setUpdatedField(mapping);

			session.save(log);

			PonUtil.controlAndProcessLimitsRel(relatedPon.getIssuerMbrCodeOid(), relatedPon.getPublicOfferAmount(), relatedPon.getIsinMicOid(),
			        KSPConstants.ORDER_STATUE_FIRST_ACCEPT, orderSP.getAsString("MESSAGE_OID"), relatedPon.getProcessDate(),
			        orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal(), orderSP.getAsString(PonConstants.PON_CURR_DATE), true);

			if (orderSP.existsKey(PonConstants.PON_EXPLANATION))
				relatedPon.setExplanation(orderSP.getAsString(PonConstants.PON_EXPLANATION));

			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_FIRST_ACCEPT);

			SP secSp = new SP();
			secSp.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			secSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			secSp = ServiceExecuter.execute(secSp);
			Isin isin = session.get(Isin.class, secSp.getAsString("ISIN_OID"));
			if (PonUtil.existInSecTypes(isin.getDetClassCode()) && StringUtils.equals(PonConstants.YURT_ICI, isin.getSalePlace())) {
				if (orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal().compareTo(new BigDecimal(0)) == 0) {
					throw new KSPException(ErrorConstants.H213_errorCode, "Kıymetin kıymet sınıf OST ise Kurul Ücreti hesaplanmış olmalıdır.");
				}
			}

			relatedPon.setBoardPrice(orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal());
			relatedPon.setPaidPrice(orderSP.get(PonConstants.PON_PAID_BOARD_PRICE).toBigDecimal());
			relatedPon.setReceiptDate(orderSP.getAsString("RECEIPT_DATE"));
			relatedPon.setReceiptAmount(orderSP.get("RECEIPT_AMOUNT").toBigDecimal());
			relatedPon.setCurrDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString(PonConstants.PON_CURR_DATE)));
			session.update(relatedPon);

			session.flush();

			String fark = "";
			if (StringUtils.isNotBlank(isin.getVadesi()) && StringUtils.isNotBlank(isin.getMaturityStartDate())) {
				MKKDateTime isinVade = new MKKDateTime(isin.getVadesi());
				MKKDateTime isinVadeBaslangici = new MKKDateTime(isin.getMaturityStartDate());
				fark = String.valueOf(MKKDateTimeUtil.getTotalDaysBetweenTwoDate(isinVadeBaslangici, isinVade));
			}

			makeNotification(orderSP, relatedPon, isin, fark);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * @param orderSP
	 * @param relatedPon
	 * @param isin
	 * @param fark
	 * @throws KSPException
	 * @throws Exception
	 */
	private void makeNotification(SP orderSP, PublicOfferNotification relatedPon, Isin isin, String fark) throws KSPException {
		
		try {
			SP type = new SP();
			type.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
			type.put("SEC_CODE", isin.getDetClassCode());
			type = ServiceExecuter.execute(type);						
			
			boolean exist = PonUtil.existInSecTypes(isin.getDetClassCode());

			if (exist) {
				String vadesi = isin.getVadesi();
				Date exportDate = isin.getExportDate();
				BigDecimal kurulUcretTutari = relatedPon.getBoardPrice();
				BigDecimal ihracNominali = isin.getCapital();
				SP ihrSP = PonUtil.getMemberSP("", isin.getMbrIdOid());
				
				SP notifSp = new SP();				
				notifSp.put("TYPE", orderSP.getAsString("TYPE"));
				notifSp.put("MESSAGE_OID", orderSP.getAsString("MESSAGE_OID"));
				notifSp.put("ISIN", isin.getIsin());
				notifSp.put("VADESI", (vadesi == null ? null : new MKKDateTime(isin.getVadesi()).toDateString(".")));
				notifSp.put("IHR_MBR_TYPE_DESC", ihrSP.getAsStringNotFound("MBR_TYPE_DESC"));
				notifSp.put("IHR_MBR_TITLE", ihrSP.getAsStringNotFound("MBR_TITLE"));
				notifSp.put("IHR_MBR_ID", ihrSP.getAsString("MBR_ID"));
				notifSp.put("SEC_TYPE_DESC", type.getAsString("SEC_TYPE_DESC"));
				notifSp.put("KURUL_UCRETI_TUTARI", kurulUcretTutari == null ? "0" : BigDecimalFormatter.getInstance().getTRFormattedValue(relatedPon.getBoardPrice().setScale(2, BigDecimal.ROUND_HALF_EVEN), 2));
				notifSp.put("IHRAC_NOMINAL", (ihracNominali == null ? null : BigDecimalFormatter.getInstance().getTRFormattedValue(isin.getCapital(), 3)));
				notifSp.put("IHRAC_TARIHI", (exportDate == null ? null : new MKKDateTime(isin.getExportDate()).toDateString(".")));
				notifSp.put("VADE_GUN_SAYISI", fark);
				notifSp.put("KAYNAK_KURULUS", getKaynakKurulus(isin.getObjid()));
				
				boolean isIhrMbrTypeCodeYO = ihrSP.getAsString(PARAM_KEY_MBR_TYPE_CODE).equals(KSPConstants.YATIRIM_ORTAKLIGI);

				String purpose = getPurposeBySecTypeCode(isin.getDetClassCode(), false, isIhrMbrTypeCodeYO);

				notifSp.put("PURPOSE", purpose);

				PonUtil.call_NOTIFICATION(notifSp, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
			
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@SuppressWarnings("unchecked")
	private static String getKaynakKurulus(String isinOid) throws DaoException {
		Session session = HibernateUtil.getSession();
		Query<VDMKDesc> query = session.createQuery("select dd from VDMKDesc dd where dd.opType='A' and dd.opStat = 'ON' and dd.isinOid = :isinOid ");
		query.setParameter("isinOid", isinOid);
		List<VDMKDesc> list = query.list();

		return !list.isEmpty() ? list.get(0).getKaynakKurulus() : "";
	}

	@MksService(serviceName = MksServiceEnum.PON_REFUSE)
	public SP processOrder_REFUSE_PON(SP orderSP) throws KSPException {
		Session session = null;
		try {

			PublicOfferNotification relatedPon = PonUtil
			        .getPonInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER)));
			String userType = PonUtil.call_ACCESS_CONTROL_GET_DEFINED_USER(orderSP.getAsString("SENDER"));
			if (!userType.equals(KSPConstants.MKK_KULLANICISI))
				throw new KSPException(ErrorConstants.TM132_errorCode, " Onaylayan Kullanıcı MKK Kullanıcısı olmalıdır.");

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));

			if (KSPConstants.MKK_KULLANICISI.equals(orderSP.getAsString("SENDER_TYPE"))) {
				if (orderSP.getAsString("SENDER_MEMBER").equals(orderSP.getAsString("RECEIVER")))
					privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
				else
					privilage.put("MBR_ID", orderSP.getAsString("RECEIVER"));
			}
			else
				privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP control = new SP();
			control.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			control.put("MEMBER_ID", privilage.getAsString("MBR_ID"));
			control = ServiceExecuter.execute(control);

			if (!(KSPConstants.ORDER_STATUE_FIRST_ACCEPT.equals(relatedPon.getStateCode())))
				throw new KSPException(ErrorConstants.H108_errorCode, "İptal edilmek istenen halka arz kaydının durumu IK olmalıdır");
			if (orderSP.get(PonConstants.PON_OFFER_REFERENCE_NUMBER) == null)
				throw new KSPException(ErrorConstants.TM191_errorCode, "Validation Error : Reference numarası dolu olmalıdır.");

			session = HibernateUtil.getSession();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_OP_CODE);
			PublicOfferNotificationLog log = new PublicOfferNotificationLog();
			log.setPon(relatedPon);
			log.setIssuerMbrCodeOid(control.getAsString("MBR_OID"));
			log.setNewValue(KSPConstants.ORDER_STATUE_FIRST_REFUSE);
			log.setOldValue(relatedPon.getStateCode());
			log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			log.setUpdatedField(mapping);
			session.save(log);

			if (orderSP.existsKey(PonConstants.PON_EXPLANATION))
				relatedPon.setExplanation(orderSP.getAsString(PonConstants.PON_EXPLANATION));
			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_FIRST_REFUSE);

			relatedPon.setBoardPrice(orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal());
			relatedPon.setPaidPrice(orderSP.get(PonConstants.PON_PAID_BOARD_PRICE).toBigDecimal());
			session.update(relatedPon);

			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		finally {

		}
		return new SP();
	}

	/**
	 * İlk Halka Arz ONAY işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PON_ACCEPT)
	public SP processOrder_ACCEPT_PON(SP orderSP) throws KSPException {
		Session session = null;
		BigDecimal currAmount;
		String state = KSPConstants.ORDER_STATUE_CONFIRM;
		try {

			PublicOfferNotification relatedPon = PonUtil
			        .getPonInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER)));

			String userType = PonUtil.call_ACCESS_CONTROL_GET_DEFINED_USER(orderSP.getAsString("SENDER"));
			if (!userType.equals(KSPConstants.MKK_KULLANICISI)) {
				throw new KSPException(ErrorConstants.TM132_errorCode, " Onaylayan Kullanıcı MKK Kullanıcısı olmalıdır.");

			}

			SP control = new SP();
			control.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			control.put("OID", relatedPon.getIssuerMbrCodeOid());
			control = ServiceExecuter.execute(control);

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			if (KSPConstants.MKK_KULLANICISI.equals(orderSP.getAsString("SENDER_TYPE"))) {
				if (orderSP.getAsString("SENDER_MEMBER").equals(orderSP.getAsString("RECEIVER")))
					privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
				else
					privilage.put("MBR_ID", orderSP.getAsString("RECEIVER"));
			}
			else
				privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (!(KSPConstants.ORDER_STATUE_FIRST_ACCEPT.equals(relatedPon.getStateCode())))
				throw new KSPException(ErrorConstants.H108_errorCode, "Onaylanmak istenen Halka Arz Kaydının durumu KG olmalıdır.");

			SP isinMic = new SP();
			isinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinMic.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			isinMic = ServiceExecuter.execute(isinMic);

			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put("ISIN", isinMic.getAsString("ISIN"));
			isinSP = ServiceExecuter.execute(isinSP);

			BigDecimal balanceISIN = PonUtil.getBalanceByIsinMicOid(relatedPon.getIsinMicOid());

			BigDecimal supplyAmount = new BigDecimal(relatedPon.getPublicOfferAmount().toBigInteger());

			BigDecimal capital = new BigDecimal(isinSP.getAsString("CAPITAL"));

			BigDecimal totalSupplyAmount = PonUtil.getPonSupplyAmount(relatedPon.getIsinMicOid());

			if (supplyAmount.compareTo(capital.subtract(balanceISIN.add(totalSupplyAmount))) > 0) {
				throw new KSPException(ErrorConstants.H024_errorCode, " Arz adedi sermaye miktarıyla karşılanamıyor.");
			}
			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(true), new MKKDateTime(relatedPon.getProcessDate())))
				throw new KSPException(ErrorConstants.T065_errorCode, " İlgili emrin işlem tarihi"
				        + new MKKDateTime(relatedPon.getProcessDate()).toFormatedString(MKKDateTimeFormat.Date_Dot) + " güncel tarihten sonraki bir tarihe ait.");

			if (orderSP.get(PonConstants.PON_OFFER_REFERENCE_NUMBER) == null)
				throw new KSPException(ErrorConstants.TM191_errorCode, "Validation Error : Reference numarası dolu olmalıdır.");

			session = HibernateUtil.getSession();
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}
			if (orderSP.existsKey(PonConstants.PON_EXPLANATION))
				relatedPon.setExplanation(orderSP.getAsString(PonConstants.PON_EXPLANATION));

			if (orderSP.existsAndNotBlank("RECEIPT_AMOUNT"))
				relatedPon.setReceiptAmount(orderSP.get("RECEIPT_AMOUNT").toBigDecimal());

			if (orderSP.existsAndNotBlank("RECEIPT_DATE"))
				relatedPon.setReceiptDate(orderSP.get("RECEIPT_DATE").toString());

			SP secSp = new SP();
			secSp.put("ISIN", isinMic.getAsString("ISIN"));
			secSp = secSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			String secClassCode = ServiceExecuter.execute(secSp).getAsString("SEC_CLASS_CODE");

			Isin isin = session.get(Isin.class, isinSP.getAsString("ISIN_OID"));

			SP type = new SP();
			type.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
			type.put("SEC_CODE", isin.getDetClassCode());
			type = ServiceExecuter.execute(type);
			boolean existInSecTypes = PonUtil.existInSecTypes(isin.getDetClassCode());
			if (existInSecTypes && StringUtils.equals(isin.getSalePlace(), PonConstants.YURT_ICI)) {

				MKKDateTime isinVade = new MKKDateTime(isin.getVadesi());
				MKKDateTime isinVadeBaslangici = new MKKDateTime(isin.getMaturityStartDate());
				int fark = MKKDateTimeUtil.getTotalDaysBetweenTwoDate(isinVadeBaslangici, isinVade);
				BigDecimal ratio = PonUtil.getRegistrationFeeRatio(fark, isin.getDetClassCode()).getRatio();

				SP notifSp = PonUtil.controlAndProcessLimitsRel(relatedPon.getIssuerMbrCodeOid(), relatedPon.getPublicOfferAmount(),
				        relatedPon.getIsinMicOid(), PonConstants.OP_STAT_CONFIRM, orderSP.getAsString("MESSAGE_OID"), relatedPon.getProcessDate(),
				        orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal(), orderSP.getAsString(PonConstants.PON_CURR_DATE), false);
				notifSp.putAll(orderSP);
				if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, secClassCode)) {
					SP dibsdescSp = PonUtil.call_SERVICE_DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID(isin.getObjid());
					OSTDesc ostDesc = session.get(OSTDesc.class, dibsdescSp.getAsString("OST_DESC_OID"));
					notifSp.put("FAIZ_ORANI", ostDesc.getFaizDagitimOrani());
					notifSp.put("KURUL_KARAR_TARIHI", MKKDateTimeUtil.formatAsDateSlash(ostDesc.getKurulKayitAlinmaTarihi()));
				}
				notifSp.put("IHRACCI_UNVAN", control.getAsString("MBR_ID") + "-" + control.getAsString("MBR_TITLE"));
				notifSp.put("IHR_MBR_ID", control.getAsString("MBR_ID"));
				notifSp.put("IHRACCI_TIPI", control.getAsString("MBR_TYPE_DESC"));
				notifSp.put("KIYMET_TURU", isin.getDetClassCode() + "-" + type.getAsString("SEC_TYPE_DESC"));
				notifSp.put("SERMAYE", isin.getCapital());
				notifSp.put("VADE_GUN_SAYISI", fark);

				String satisYontemi = "";
				if (StringUtils.equals(isin.getSatisSekli(), "E"))
					satisYontemi = "Tahsisli Satış ";
				else if (StringUtils.equals(isin.getSatisSekli(), "H"))
					satisYontemi = "Halka Arz";
				else if (StringUtils.equals(isin.getSatisSekli(), "N"))
					satisYontemi = "Nitelikli Yatırımcılara Satış ";
				else
					satisYontemi = "Yurtdışı";
				notifSp.put("SATIS_YONTEMI", satisYontemi);
				notifSp.put("ISIN", isin.getIsin());
				notifSp.put("KURUL_UCRETI_ORANI", ratio);
				notifSp.put("KURUL_UCRETI_TUTARI",
						relatedPon.getBoardPrice() == null ? "0" : BigDecimalFormatter.getInstance().getTRFormattedValue(relatedPon.getBoardPrice().setScale(2, BigDecimal.ROUND_HALF_EVEN), 2));
				notifSp.put("DEKONT_TARIHI", relatedPon.getReceiptDate() == null ? "" : new MKKDateTime(relatedPon.getReceiptDate()).toDateString("/"));
				notifSp.put("DEKONT_TUTARI", relatedPon.getReceiptAmount());
				notifSp.put(PonConstants.PON_OFFER_AMOUNT, relatedPon.getPublicOfferAmount());
				if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VDK, secClassCode)) {
					SP vdkDescSp = new SP();
					vdkDescSp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_VDMKDESC_BY_ISINOID);
					vdkDescSp.put("ISIN_OID", isin.getObjid());
					vdkDescSp = ServiceExecuter.execute(vdkDescSp);
					notifSp.put("FAIZ_ORANI", vdkDescSp.getAsString("FAIZ_DAGITIM_ORANI"));
					notifSp.put("KURUL_KARAR_TARIHI", vdkDescSp.getAsString("KURUL_KAYIT_TARIHI"));
					notifSp.put("KAYNAK_KURULUS", vdkDescSp.getAsString("KAYNAK_KURULUS"));
					notifSp.put("KURUCU_KURULUS", vdkDescSp.getAsString("KURUCU_KURULUS"));
					notifSp.put("YETKILI_KURULUS", vdkDescSp.getAsString("YETKILI_KURULUS"));
					notifSp.put("FON_UNVANI", vdkDescSp.getAsString("FON_UNVANI"));
				}
				notifSp.remove("MSG_FUNCTION_OID");
				notifSp.remove("PURPOSE");
				
				String mbrTypeCode = control.getAsString(PARAM_KEY_MBR_TYPE_CODE);
				
				boolean isMbrTypeCodeYO = mbrTypeCode.equals(KSPConstants.YATIRIM_ORTAKLIGI);
				
				String purpose = getPurposeBySecTypeCode(isin.getDetClassCode(), true, isMbrTypeCodeYO);

				notifSp.put("PURPOSE", purpose);

				PonUtil.call_NOTIFICATION(notifSp, notifSp.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);

				state = KSPConstants.ILK_ONAY;
				if (orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal().compareTo(new BigDecimal(0)) == 0
				        && StringUtils.equals(PonConstants.YURT_ICI, isin.getSalePlace())) {
					throw new KSPException(ErrorConstants.H213_errorCode, "Kıymetin kıymet sınıf OST ise Kurul Ücreti hesaplanmış olmalıdır.");
				}
			}
					
			PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_OP_CODE);
			PublicOfferNotificationLog log = new PublicOfferNotificationLog();
			log.setPon(relatedPon);
			log.setIssuerMbrCodeOid(control.getAsString("MBR_OID"));
			log.setNewValue(state);
			log.setOldValue(relatedPon.getStateCode());
			log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			log.setUpdatedField(mapping);
			session.save(log);

			if (!existInSecTypes
			        || (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, secClassCode)
			                && StringUtils.equals(isin.getSalePlace(), PonConstants.YURT_DISI))) {
				SP spBag = new SP(PonUtil.controlAndProcessLimitsRel(relatedPon.getIssuerMbrCodeOid(), relatedPon.getPublicOfferAmount(),
				        relatedPon.getIsinMicOid(), PonConstants.OP_STAT_CONFIRM, orderSP.getAsString("MESSAGE_OID"), relatedPon.getProcessDate(),
				        orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal(), orderSP.getAsString(PonConstants.PON_CURR_DATE), true));
				if (spBag.existsAndNotBlank("CURR_AMOUNT")) {
					currAmount = new BigDecimal(spBag.getAsString("CURR_AMOUNT"));
					if (!(isin.getOdemeTuru().equals(KSPConstants.TL_ODEMELI))) {
						relatedPon.setCurrAmount(currAmount);
					}
				}
				relatedPon.setStateCode(state);
				session.update(relatedPon);
				session.flush();
				if (!new MKKDateTime(true).toDateString().equals(relatedPon.getProcessDate().toString())) {
					throw new KSPException(ErrorConstants.H207_errorCode);
				}
			}
			else
				relatedPon.setStateCode(state);
			relatedPon.setBoardPrice(orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal());
			relatedPon.setPaidPrice(orderSP.get(PonConstants.PON_PAID_BOARD_PRICE).toBigDecimal());
			relatedPon.setCurrDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString(PonConstants.PON_CURR_DATE)));
			session.update(relatedPon);
			session.flush();

			if (relatedPon.getProcessDate().equals(new MKKDateTime(true).toDateString()) && !StringUtils.equals(state, KSPConstants.ILK_ONAY))
				PonUtil.processOrder_PON_TO_ISSUER_POOL_ACC_TODAY(orderSP);

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		finally {

		}
		return new SP();

	}

	/**
	 * SPK_FIRST_REFUSE_PON
	 */
	@MksService(serviceName = MksServiceEnum.SPK_FIRST_REFUSE_PON)
	public SP processSPKFirstRefusePon(SP orderSP) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			PublicOfferNotification relatedPon = PonUtil
			        .getPonInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER)));

			SP control = new SP();
			control.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			control.put("MEMBER_ID", privilage.getAsString("MBR_ID"));
			control = ServiceExecuter.execute(control);

			if (!(KSPConstants.ILK_ONAY.equals(relatedPon.getStateCode())))
				throw new KSPException(ErrorConstants.H229_errorCode, "İptal edilmek istenen halka arz kaydının durumu IO olmalıdır");

			if (orderSP.get(PonConstants.PON_OFFER_REFERENCE_NUMBER) == null)
				throw new KSPException(ErrorConstants.TM191_errorCode, "Validation Error : Reference numarası dolu olmalıdır.");

			PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_OP_CODE);
			PublicOfferNotificationLog log = new PublicOfferNotificationLog();
			log.setPon(relatedPon);
			log.setIssuerMbrCodeOid(control.getAsString("MBR_OID"));
			log.setNewValue(KSPConstants.ORDER_STATUE_ENTER);
			log.setOldValue(relatedPon.getStateCode());
			log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			log.setUpdatedField(mapping);
			session.save(log);

			if (orderSP.existsKey(PonConstants.PON_EXPLANATION))
				relatedPon.setExplanation(orderSP.getAsString(PonConstants.PON_EXPLANATION));
			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_ENTER);
			relatedPon.setBoardPrice(orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal());
			relatedPon.setPaidPrice(orderSP.get(PonConstants.PON_PAID_BOARD_PRICE).toBigDecimal());
			session.update(relatedPon);
			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		finally {

		}
		return new SP();
	}

	/**
	 * SPK_FIRST_ACCEPT_PON
	 */
	@MksService(serviceName = MksServiceEnum.SPK_FIRST_ACCEPT_PON)
	public SP processSPKFirstAcceptPon(SP orderSP) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			PublicOfferNotification relatedPon = PonUtil
			        .getPonInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER)));

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP control = new SP();
			control.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			control.put("MEMBER_ID", privilage.getAsString("MBR_ID"));

			control = ServiceExecuter.execute(control);

			if (!(KSPConstants.ILK_ONAY.equals(relatedPon.getStateCode())))
				throw new KSPException(ErrorConstants.H229_errorCode, "Halka arz kaydının durumu IO olmalıdır");

			if (orderSP.get(PonConstants.PON_OFFER_REFERENCE_NUMBER) == null)
				throw new KSPException(ErrorConstants.TM191_errorCode, "Validation Error : Reference numarası dolu olmalıdır.");

			SP secSp = new SP();
			secSp.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			secSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			secSp = ServiceExecuter.execute(secSp);

			SP isinMic = new SP();
			isinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinMic.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			isinMic = ServiceExecuter.execute(isinMic);

			SP secClassSp = new SP();
			secClassSp.put("ISIN", isinMic.getAsString("ISIN"));
			secClassSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			String secClassCode = ServiceExecuter.execute(secClassSp).getAsString("SEC_CLASS_CODE");

			Isin isin = session.get(Isin.class, secSp.getAsString("ISIN_OID"));

			if (PonUtil.existInSecTypes(isin.getDetClassCode())
			        && orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal().compareTo(new BigDecimal(0)) == 0
			        && StringUtils.equals(PonConstants.YURT_ICI, isin.getSalePlace()))
				throw new KSPException(ErrorConstants.H213_errorCode, "Kıymetin kıymet sınıf OST ise Kurul Ücreti hesaplanmış olmalıdır.");

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}
			PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_OP_CODE);
			PublicOfferNotificationLog log = new PublicOfferNotificationLog();
			log.setPon(relatedPon);
			log.setIssuerMbrCodeOid(control.getAsString("MBR_OID"));
			log.setNewValue(KSPConstants.ORDER_STATUE_SGK_FIRST_ACCEPT);
			log.setOldValue(relatedPon.getStateCode());
			log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			log.setUpdatedField(mapping);
			session.save(log);
			
			String relatedPonIssueLimitNo = null;
			String newRelatedPonIssueLimitNo = orderSP.getAsStringNotFound(PonConstants.PON_LMT_ISSUE_LIMIT);
			
			if (relatedPon.getIssueLimit() != null)
				relatedPonIssueLimitNo = relatedPon.getIssueLimit().getIssueLimitNo();

			if (!newRelatedPonIssueLimitNo.isEmpty())
				relatedPonIssueLimitNo = newRelatedPonIssueLimitNo.equals(relatedPonIssueLimitNo) ? relatedPonIssueLimitNo : newRelatedPonIssueLimitNo;

			if (relatedPonIssueLimitNo != null) {
				PonUtil.controlAndProcessLimit(relatedPonIssueLimitNo, relatedPon.getPublicOfferAmount(), relatedPon.getIsinMicOid(),
				        KSPConstants.ORDER_STATUE_FIRST_ACCEPT, orderSP.getAsString("MESSAGE_OID"), relatedPon.getProcessDate(),
				        orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal(), orderSP.getAsString(PonConstants.PON_CURR_DATE), true);

				relatedPon.setIssueLimit(PonUtil.getDefinedLimitByIssueLimitNoAndOpStat(relatedPonIssueLimitNo, KSPConstants.ONAY));
				session.update(relatedPon);
				session.flush();
			}
			else
				PonUtil.controlAndProcessLimitsRel(relatedPon.getIssuerMbrCodeOid(), relatedPon.getPublicOfferAmount(), relatedPon.getIsinMicOid(),
				        KSPConstants.ORDER_STATUE_FIRST_ACCEPT, orderSP.getAsString("MESSAGE_OID"), relatedPon.getProcessDate(),
				        orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal(), orderSP.getAsString(PonConstants.PON_CURR_DATE), true);
			
			
			if (orderSP.existsKey(PonConstants.PON_EXPLANATION))
				relatedPon.setExplanation(orderSP.getAsString(PonConstants.PON_EXPLANATION));
			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_SGK_FIRST_ACCEPT);
			relatedPon.setBoardPrice(orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal());
			relatedPon.setPaidPrice(orderSP.get(PonConstants.PON_PAID_BOARD_PRICE).toBigDecimal());
			relatedPon.setReceiptDate(orderSP.getAsString("RECEIPT_DATE"));
			relatedPon.setReceiptAmount(orderSP.get("RECEIPT_AMOUNT").toBigDecimal());
			relatedPon.setCurrDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString(PonConstants.PON_CURR_DATE)));
			session.update(relatedPon);
			session.flush();

			if (CacheUtil.getGeneralParamByKeyCode("HA11_MV_AUTO_REPORT", "N").getKeyValue().equals("Y")) {

				if ((StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VDK, secClassCode)
				        || StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, secClassCode))
				        && StringUtils.equals(isin.getSatisSekli(), "N")) {

					SP tempRapor = new SP();
					String uyeKodu = orderSP.getAsString("SELECTED_PON_ISSUER_MEMBER_CODE");
					SP selectedMember = PonUtil.getMemberSP(uyeKodu, "");
					tempRapor.setServiceName(MksServiceEnum.SERVICE_MEVITAS_VERA_DEMAND_REPORTS);
					tempRapor.put("RAPOR_TESLIM_SEKIL", KSPConstants.RAPOR_TESLIM_SEKIL_ADRESE_POSTA);
					tempRapor.put("RAPOR_TURU", KSPConstants.OSBA_SATIS_RAPOR_TURU);
					tempRapor.put("UYE_KODU", orderSP.getAsString("SELECTED_PON_ISSUER_MEMBER_CODE"));

					tempRapor.put("OSBA_ISIN", isin.getIsin());
					tempRapor.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
					tempRapor.put("MBR_OID", selectedMember.getAsString("MBR_OID"));
					tempRapor.put("RAPOR_TIPI", KSPConstants.RAPOR_TIPI);
					tempRapor.put("BAL_TARIH", new MKKDateTime().toDateString());
					tempRapor.put("NOMINAL_ADET", relatedPon.getPublicOfferAmount());
					tempRapor.put("IHRAC_YONTEMI", KSPConstants.RAPOR_IHRAC_YONTEMI);
					tempRapor.put("GONDER_YER", KSPConstants.GONDERILEN_YER_UYE);
					tempRapor.put("UYE_UNVAN", selectedMember.getAsString("MBR_TITLE"));
					tempRapor.put("RAPOR_OTOMATIK", KSPConstants.OSBA_SATIS_RAPOR_OTOMATIK_MI);
					ServiceExecuter.execute(tempRapor);
				}
			}
			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * SPK_PON_REFUSE
	 */
	@MksService(serviceName = MksServiceEnum.SPK_PON_REFUSE)
	public SP processSPKRefusePon(SP orderSP) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP control = new SP();
			control.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			control.put("MEMBER_ID", privilage.getAsString("MBR_ID"));
			control = ServiceExecuter.execute(control);
			PublicOfferNotification relatedPon = PonUtil
			        .getPonInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER)));
			if (!(KSPConstants.ORDER_STATUE_SGK_FIRST_ACCEPT.equals(relatedPon.getStateCode())))
				throw new KSPException(ErrorConstants.H301_errorCode, "Onaylanmak istenen Halka Arz Kaydının durumu SG olmalıdır.");
			if (orderSP.get(PonConstants.PON_OFFER_REFERENCE_NUMBER) == null)
				throw new KSPException(ErrorConstants.TM191_errorCode, "Validation Error : Reference numarası dolu olmalıdır.");

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_OP_CODE);
			PublicOfferNotificationLog log = new PublicOfferNotificationLog();
			log.setPon(relatedPon);
			log.setIssuerMbrCodeOid(control.getAsString("MBR_OID"));
			log.setNewValue(KSPConstants.ORDER_STATUE_ENTER);
			log.setOldValue(relatedPon.getStateCode());
			log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			log.setUpdatedField(mapping);
			session.save(log);

			if (orderSP.existsKey(PonConstants.PON_EXPLANATION))
				relatedPon.setExplanation(orderSP.getAsString(PonConstants.PON_EXPLANATION));
			relatedPon.setStateCode(KSPConstants.ILK_ONAY);
			relatedPon.setBoardPrice(orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal());
			relatedPon.setPaidPrice(orderSP.get(PonConstants.PON_PAID_BOARD_PRICE).toBigDecimal());
			session.update(relatedPon);
			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		finally {

		}
		return new SP();
	}

	/**
	 * SPK_PON_ACCEPT
	 */
	@MksService(serviceName = MksServiceEnum.SPK_PON_ACCEPT)
	public SP processSPKAcceptPon(SP orderSP) throws KSPException {
		Session session = null;
		BigDecimal currAmount;

		try {
			session = HibernateUtil.getSession();
			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP control = new SP();
			control.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			control.put("MEMBER_ID", orderSP.getAsString("PON_ISSUER_MEMBER_CODE"));
			control = ServiceExecuter.execute(control);

			PublicOfferNotification relatedPon = PonUtil
			        .getPonInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER)));
			if (!(KSPConstants.ORDER_STATUE_SGK_FIRST_ACCEPT.equals(relatedPon.getStateCode())))
				throw new KSPException(ErrorConstants.H301_errorCode, "Onaylanmak istenen Halka Arz Kaydının durumu SG olmalıdır.");

			SP isinMic = new SP();
			isinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinMic.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());
			isinMic = ServiceExecuter.execute(isinMic);

			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put("ISIN", isinMic.getAsString("ISIN"));
			isinSP = ServiceExecuter.execute(isinSP);

			BigDecimal balanceISIN = PonUtil.getBalanceByIsinMicOid(relatedPon.getIsinMicOid());

			BigDecimal supplyAmount = new BigDecimal(relatedPon.getPublicOfferAmount().toBigInteger());
			BigDecimal capital = new BigDecimal(isinSP.getAsString("CAPITAL"));
			BigDecimal totalSupplyAmount = PonUtil.getPonSupplyAmount(relatedPon.getIsinMicOid());
			if (supplyAmount.compareTo(capital.subtract(balanceISIN.add(totalSupplyAmount))) > 0)
				throw new KSPException(ErrorConstants.H024_errorCode, " Arz adedi sermaye miktarıyla karşılanamıyor.");

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(true), new MKKDateTime(relatedPon.getProcessDate())))
				throw new KSPException(ErrorConstants.T065_errorCode, " İlgili emrin işlem tarihi"
				        + new MKKDateTime(relatedPon.getProcessDate()).toFormatedString(MKKDateTimeFormat.Date_Dot) + " güncel tarihten sonraki bir tarihe ait.");

			if (orderSP.get(PonConstants.PON_OFFER_REFERENCE_NUMBER) == null)
				throw new KSPException(ErrorConstants.TM191_errorCode, "Validation Error : Reference numarası dolu olmalıdır.");

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			PonFieldMapping mapping = new PonFieldMappingModel().findByKey(PonConstants.FIELD_OP_CODE);
			PublicOfferNotificationLog log = new PublicOfferNotificationLog();
			log.setPon(relatedPon);
			log.setIssuerMbrCodeOid(control.getAsString("MBR_OID"));
			log.setNewValue(KSPConstants.ORDER_STATUE_CONFIRM);
			log.setOldValue(relatedPon.getStateCode());
			log.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			log.setUpdatedField(mapping);
			session.save(log);

			if (orderSP.existsKey(PonConstants.PON_EXPLANATION))
				relatedPon.setExplanation(orderSP.getAsString(PonConstants.PON_EXPLANATION));

			Isin isin = session.get(Isin.class, isinMic.getAsString("ISIN_OID"));

			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_CONFIRM);
			boolean existInSecTypes = PonUtil.existInSecTypes(isin.getDetClassCode());
			if (existInSecTypes) {
				BigDecimal amount = PonUtil.existInSecTypesAU(isin.getDetClassCode()) ? relatedPon.getPublicOfferAmount().multiply(isin.getRegValue()) : relatedPon.getPublicOfferAmount();
				
				SP spBag = new SP();
				if (relatedPon.getIssueLimit() != null)
					spBag = PonUtil.controlAndProcessLimit(relatedPon.getIssueLimit().getIssueLimitNo(), amount,
					        relatedPon.getIsinMicOid(), PonConstants.OP_STAT_CONFIRM, orderSP.getAsString("MESSAGE_OID"), relatedPon.getProcessDate(),
					        orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal(), orderSP.getAsString(PonConstants.PON_CURR_DATE), true);
				else
					spBag = PonUtil.controlAndProcessLimitsRel(relatedPon.getIssuerMbrCodeOid(), amount,
					        relatedPon.getIsinMicOid(), PonConstants.OP_STAT_CONFIRM, orderSP.getAsString("MESSAGE_OID"), relatedPon.getProcessDate(),
					        orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal(), orderSP.getAsString(PonConstants.PON_CURR_DATE), true);

				if (spBag.existsAndNotBlank("CURR_AMOUNT")) {
					currAmount = new BigDecimal(spBag.getAsString("CURR_AMOUNT"));
					if (!(isin.getOdemeTuru().equals(KSPConstants.TL_ODEMELI))) {
						relatedPon.setCurrAmount(currAmount);
					}
				}
				session.update(relatedPon);
				if (!new MKKDateTime(true).toDateString().equals(relatedPon.getProcessDate().toString())) {
					throw new KSPException(ErrorConstants.H207_errorCode);
				}
			}
			if (existInSecTypes) {
				if (orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal().compareTo(new BigDecimal(0)) == 0
				        && StringUtils.equals(PonConstants.YURT_ICI, isin.getSalePlace())) {
					throw new KSPException(ErrorConstants.H213_errorCode, "Kıymetin kıymet sınıf OST ise Kurul Ücreti hesaplanmış olmalıdır.");
				}
			}
			relatedPon.setBoardPrice(orderSP.get(PonConstants.PON_BOARD_PRICE).toBigDecimal());
			relatedPon.setPaidPrice(orderSP.get(PonConstants.PON_PAID_BOARD_PRICE).toBigDecimal());
			relatedPon.setCurrDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString(PonConstants.PON_CURR_DATE)));
			session.update(relatedPon);
			session.flush();

			if (relatedPon.getProcessDate().equals(new MKKDateTime(true).toDateString()))
				PonUtil.processOrder_PON_TO_ISSUER_POOL_ACC_TODAY(orderSP);

			if (CacheUtil.getGeneralParamByKeyCode("HA11_MV_AUTO_REPORT", "N").getKeyValue().equals("Y")) {

				if ((StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VDK, isin.getDetClassCode())
				        || StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, isin.getDetClassCode()))
				        && StringUtils.equals(isin.getSatisSekli(), "N")) {

					SP tempRapor = new SP();
					String uyeKodu = orderSP.getAsString("SELECTED_PON_ISSUER_MEMBER_CODE");
					SP selectedMember = PonUtil.getMemberSP(uyeKodu, "");
					tempRapor.setServiceName(MksServiceEnum.SERVICE_MEVITAS_VERA_DEMAND_REPORTS);
					tempRapor.put("RAPOR_TESLIM_SEKIL", KSPConstants.RAPOR_TESLIM_SEKIL_ADRESE_POSTA);
					tempRapor.put("RAPOR_TURU", KSPConstants.OSBA_SATIS_RAPOR_TURU);
					tempRapor.put("UYE_KODU", orderSP.getAsString("SELECTED_PON_ISSUER_MEMBER_CODE"));

					tempRapor.put("OSBA_ISIN", isin.getIsin());
					tempRapor.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
					tempRapor.put("MBR_OID", selectedMember.getAsString("MBR_OID"));
					tempRapor.put("RAPOR_TIPI", KSPConstants.RAPOR_TIPI);
					tempRapor.put("BAL_TARIH", new MKKDateTime().toDateString());
					tempRapor.put("NOMINAL_ADET", relatedPon.getPublicOfferAmount());
					tempRapor.put("IHRAC_YONTEMI", KSPConstants.RAPOR_IHRAC_YONTEMI);
					tempRapor.put("GONDER_YER", KSPConstants.GONDERILEN_YER_UYE);
					tempRapor.put("UYE_UNVAN", selectedMember.getAsString("MBR_TITLE"));
					tempRapor.put("RAPOR_OTOMATIK", KSPConstants.OSBA_SATIS_RAPOR_OTOMATIK_MI);
					ServiceExecuter.execute(tempRapor);

				}
			}

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		finally {

		}
		return new SP();

	}
	
	private static String getPurposeBySecTypeCode(String secTypeCode, boolean isOst, boolean isIhrMbrTypeCodeYO) {
		List<String> yihrSecTypeCodes = CacheUtil.getGeneralParamValueAsList("HA11_SEC_TYPES_YIHR");
		List<String> kisSecTypeCodes = CacheUtil.getGeneralParamValueAsList("HA11_SEC_TYPES_KIS");

		String purpose = "";

		if (isOst && kisSecTypeCodes.contains(secTypeCode))
			purpose = PonConstants.PURPOSE_HA11_OST_SPK_KIS;
		else if (isOst && yihrSecTypeCodes.contains(secTypeCode))
			purpose = PonConstants.PURPOSE_HA11_OST_SPK_YIHR;
		else if (!isOst && kisSecTypeCodes.contains(secTypeCode))
			purpose = PonConstants.PURPOSE_ACCEPT_PON_NOTIF_KG_KIS;
		else if (!isOst && yihrSecTypeCodes.contains(secTypeCode))
			purpose = PonConstants.PURPOSE_ACCEPT_PON_NOTIF_KG_YIHR;

		if (isOst && purpose.isEmpty())
			purpose = isIhrMbrTypeCodeYO ? PonConstants.PURPOSE_ACCEPT_PON_NOTIF_SPK_YO : PonConstants.PURPOSE_ACCEPT_PON_NOTIF_SPK;

		else if (!isOst && purpose.isEmpty())
			purpose = isIhrMbrTypeCodeYO ? PonConstants.PURPOSE_ACCEPT_PON_NOTIF_KG_YO : PonConstants.PURPOSE_ACCEPT_PON_NOTIF_KG;

		return purpose;
	}
}