/*
 * Created on 17.Şub.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.IbanUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.DistressedDivPayments;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;

/**
 * @author hpekgoz
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.RightUsing)
public class HK50 implements ErrorConstants {

	@MksService(serviceName = MksServiceEnum.MKK_HK_50_PROCESS)
	public SP process(SP spIn) throws KSPException {
		SP spOut = new SP();
		SP privilage = new SP();

		final String[] turkishLetters = { "Ç", "İ", "Ğ", "Ö", "Ş", "Ü" };
		final String[] englishLetters = { "C", "I", "G", "O", "S", "U" };

		privilage.put("USER_CODE", spIn.getAsString("SENDER"));
		privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
		privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_DIVIDENT_PAYMENT_NOT_PAID_ENTRY);
		privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
		RightUsingUtil.askForPrivilage(privilage);

		String ruOid = spIn.getAsString("RU_OID");
		MKKDateTime valorDate = new MKKDateTime(spIn.getAsString("VALOR_DATE"));
		String bankCode = spIn.getAsString("BANK_CODE");
		String branchCode = spIn.getAsString("BRANCH_CODE");
		String bankAccNo = spIn.getAsString("BANK_ACC_NO");
		String nameSurnameTitle = spIn.getAsString("NAME_SURNAME_TITLE");
		String subAccId = spIn.getAsString("SUB_ACC_NO");
		String paymentType = spIn.getAsString("PAYMENT_TYPE");
		String explanation = spIn.getAsString("EXPLANATION");

		for (int i = 0; i < turkishLetters.length; i++) {
			nameSurnameTitle = nameSurnameTitle.replaceAll(turkishLetters[i], englishLetters[i]);
			explanation = explanation.replaceAll(turkishLetters[i], englishLetters[i]);
		}

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			RightUsers ru = null;
			if (null != session.get(RightUsers.class, ruOid))
				ru = session.get(RightUsers.class, ruOid);
			else
				throw new KSPException(HK24_errorCode, "HK24");

			if (!ru.getOpStat().equals(RightUsingConstants.GIRIS))
				throw new KSPException(HK25_errorCode, "Hak Kullanım Sahipleri listesinde bulunan kaydın durum kodu 'GR' olmalıdır");

			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, ru.getRuRefOid());
			if (ruInfo == null)
				throw new KSPException(SYS0_errorCode, "Sistem hatası");

			/**
			 * Hacizli Temettü Ödemeleri listesinde aynı bilgilere sahip GR
			 * durumunda kayıt olmamalıdır.
			 */
			Query<?> query = session.createQuery("select distDivPay.objid from DistressedDivPayments distDivPay " +
					" where distDivPay.secRightUsersOid=:ruObjid " +
					" and distDivPay.opStat=:opStat " +
					" and distDivPay.apFlag=:aktif");
			query.setParameter("ruObjid", ru.getObjid());
			query.setParameter("opStat", RightUsingConstants.GIRIS);
			query.setParameter("aktif", RightUsingConstants.AKTIF);

			List list = query.list();
			if (list.size() > 0)
				throw new KSPException("DISTRESSED_DIV_PAYMENTS tablosunda kayıt olmamalıdır.");

			if (MKKDateTimeUtil.isBeforeDate(valorDate, new MKKDateTime(true)))
				throw new KSPException(T086_errorCode, "Valör Tarihi güncel tarihten büyük/eşit olmalıdır");

			if (!subAccId.equals(KSPConstants.HACZ) &&
					!subAccId.equals(KSPConstants.OPPOSE_ALT_HESABI))
				throw new KSPException(HK26_errorCode, "Hak sahibi alt hesap no Haciz veya Opoze alt hesap numarası olmalıdır");

			if (RightUsingConstants.HAVALE.equals(paymentType)
					&& (!"".equals(bankCode) || !"".equals(branchCode) || !"".equals(bankAccNo) || !"".equals(nameSurnameTitle)))
				throw new KSPException(ErrorConstants.HK77_errorCode, "HK77");

			if (RightUsingConstants.EFT.equals(paymentType)
					&& ("".equals(bankCode) || "".equals(branchCode) || "".equals(bankAccNo) || "".equals(nameSurnameTitle)))
				throw new KSPException(ErrorConstants.HK78_errorCode, "HK78");

			if (bankAccNo != null)
				bankAccNo = bankAccNo.trim();
			if (bankCode != null)
				bankCode = bankCode.trim();
			if (branchCode != null)
				branchCode = branchCode.trim();
			if (nameSurnameTitle != null)
				nameSurnameTitle = nameSurnameTitle.trim();

			boolean _eft = StringUtils.isEmpty(bankCode);
			boolean _branch = StringUtils.isEmpty(branchCode);
			boolean _bank = StringUtils.isEmpty(bankAccNo);
			boolean _nst = StringUtils.isEmpty(nameSurnameTitle);

			if ((_eft & _branch & _bank & _nst) ^ (_eft | _branch | _bank | _nst)) {
				throw new KSPException(HK58_errorCode,
						"banka kodu ,  sube kodu, banka hesap no ve alacakliadisoyadünvan sahalarindan en az biri dolu ise; diger üçü de dolu olmali");
			}

			/** EFT ise IB01 kontrolu */
			if (RightUsingConstants.EFT.equals(paymentType)) {
				RightUsingUtil.controlBankAccNo(bankAccNo);
				/** Y317 hata kontolu IBAN oldugu durum icin */
				if (!((bankAccNo == null || bankAccNo.length() != 26) || (!bankAccNo.startsWith(IbanUtil._TR)))) {
					String newBankCode = StringUtils.leftPad(bankCode.trim(), 5, '0');
					if (!StringUtils.equals(bankAccNo.substring(4, 9), newBankCode))
						throw new KSPException(Y317_errorCode);
				}

				/** Y319 hata kontolu */
				if (StringUtils.equals(KSPConstants.TAKASBANK_EFT_CODE, bankCode))
					throw new KSPException(Y319_errorCode, "Banka Kodu alanına takasbank eft kodu (0132) girilmemelidir.");
			}

			/**
			 * Kontrollerden başarılı olarak geçen kayıtlar için Hacizli Temettü
			 * Ödemeleri tablouna kayıt atılır.
			 */

			DistressedDivPayments distDivPay = new DistressedDivPayments();
			distDivPay.setSecRightUsersOid(ru.getObjid());
			distDivPay.setValorDate(valorDate.toString());
			distDivPay.setPaymentType(paymentType);
			if (!"".equals(bankCode))
				distDivPay.setBankCodeOid(RightUsingUtil.call_GET_BANK(bankCode, "").getAsString("BANK_OID"));
			if (!"".equals(branchCode) && !"".equals(bankCode))
				distDivPay.setBankBranchOid(RightUsingUtil.getBranchOid(branchCode, bankCode));
			distDivPay.setBankAccNo(bankAccNo);
			distDivPay.setNameSurnameTitle(nameSurnameTitle);
			distDivPay.setExplanation(explanation);
			distDivPay.setOpStat(RightUsingConstants.GIRIS);
			distDivPay.setApFlag(RightUsingConstants.AKTIF);
			distDivPay.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			distDivPay.setRecordStatus(RightUsingConstants.AKTIF);
			session.save(distDivPay);

			/**
			 * SRU tablosundaki kaydın durumu GO olarak güncellenir.
			 */
			ru.setOpStat(RightUsingConstants.GIRIS_ONAY);
			session.update(ru);
			session.flush();

			RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_DIVIDENT_PAYMENT_NOT_PAID_ENTRY, KSPConstants.HAK_KULLANIM,
					"HK50LogNote", true);
			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;

	}

	public static void default_validator(SP inSp) throws KSPException {
	}
}