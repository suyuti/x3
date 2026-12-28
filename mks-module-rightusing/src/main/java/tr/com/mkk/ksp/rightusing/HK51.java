/*
 * Created on 17.Şub.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.DistressedDivPayments;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoDivident;

/**
 * @author hpekgoz
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.RightUsing)
public class HK51 implements ErrorConstants {

	@MksService(serviceName = MksServiceEnum.HK51_DIV_PAYMENT_APPROVE)
	public SP approve(SP spIn) throws KSPException {

		SP spOut = new SP();
		SP privilage = new SP();

		privilage.put("USER_CODE", spIn.getAsString("SENDER"));
		privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
		privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_DIVIDENT_PAYMENT_NOT_PAID_APPROVE);
		privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
		RightUsingUtil.askForPrivilage(privilage);

		String ruOid = spIn.getAsString("RU_OID");
		String distDivPayOid = spIn.getAsString("DIST_DIV_PAY_OID");
		String explanation = spIn.getAsString("EXPLANATION");

		BigDecimal dividendOpenAmount = new BigDecimal(0);
		BigDecimal dividendCloseAmpount = new BigDecimal(0);
		BigDecimal correctionOpenAmount = new BigDecimal(0);
		BigDecimal correctionCloseAmount = new BigDecimal(0);

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			RightUsers ru = null;
			if (null != session.get(RightUsers.class, ruOid))
				ru = session.get(RightUsers.class, ruOid);
			else
				throw new KSPException(HK24_errorCode, "HK24");

			if (!ru.getOpStat().equals(RightUsingConstants.GIRIS_ONAY))
				throw new KSPException(ErrorConstants.HK79_errorCode, "HK79");

			StringBuilder queryRunInfo = new StringBuilder("select ruInfoDiv from RuInfoDivident ruInfoDiv where ruInfoDiv.ruRefOid=:ruRefOid");
			Query result = session.createQuery(queryRunInfo.toString());
			result.setParameter("ruRefOid", ru.getRuRefOid());
			RuInfoDivident ruDiv = (RuInfoDivident) result.list().get(0);

			/**
			 * Hacizli Temettü Ödemeleri tablosnda kaydın durumu GR olmalıdır.
			 */
			DistressedDivPayments distDivPayment = session.get(DistressedDivPayments.class, distDivPayOid);
			if (!RightUsingConstants.GIRIS.equals(distDivPayment.getOpStat()))
				throw new KSPException(ErrorConstants.HK80_errorCode, "HK80");

			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, ru.getRuRefOid());
			if (ruInfo == null)
				throw new KSPException(SYS0_errorCode, "Sistem hatası");

			if (StringUtils.equals(RightUsingConstants.EFT, distDivPayment.getPaymentType()) &&
					StringUtils.equals(KSPConstants.TAKASBANK_EFT_CODE,
			                RightUsingUtil.call_GET_BANK("", distDivPayment.getBankCodeOid()).getAsString("BANK_CODE"))) {
				throw new KSPException(Y319_errorCode, "Banka Kodu alanına takasbank eft kodu (0132) girilmemelidir.");
			}

			/**
			 * Kontrollerden başarılı olarak geçen kayıtlar için Hacizli Temettü
			 * Ödemeleri tablosundaki kaydın AP_FLAG sahası P yapılır. ON
			 * durumunda Aktif bir kayıt eklenir.
			 */
			distDivPayment.setApFlag(RightUsingConstants.PASIF);
			session.update(distDivPayment);

			DistressedDivPayments newDistDiv = new DistressedDivPayments();
			newDistDiv.setApFlag(RightUsingConstants.AKTIF);
			newDistDiv.setOpStat(RightUsingConstants.ONAY);
			newDistDiv.setBankAccNo(distDivPayment.getBankAccNo());
			newDistDiv.setBankBranchOid(distDivPayment.getBankBranchOid());
			newDistDiv.setBankCodeOid(distDivPayment.getBankCodeOid());
			newDistDiv.setExplanation(distDivPayment.getExplanation());
			newDistDiv.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			newDistDiv.setNameSurnameTitle(distDivPayment.getNameSurnameTitle());
			newDistDiv.setPaymentType(distDivPayment.getPaymentType());
			newDistDiv.setRecordStatus(RightUsingConstants.AKTIF);
			newDistDiv.setSecRightUsersOid(distDivPayment.getSecRightUsersOid());
			newDistDiv.setValorDate(new MKKDateTime(true).toDateString());
			session.save(newDistDiv);

			String openCloseFlag = RightUsingUtil.getAddDefOpenFlagFromOid(ru.getAddDefOid());

			if ((ru.getOpType().equals(KSPConstants.RU_OPCODE_TEMETTU_BRUT) || ru.getOpType().equals(KSPConstants.RU_OPCODE_TEMETTU_NET))
					&& openCloseFlag.equals(KSPConstants.EVET))
				dividendOpenAmount = ru.getRuBalance();
			else if ((ru.getOpType().equals(KSPConstants.RU_OPCODE_TEMETTU_BRUT) || ru.getOpType().equals(KSPConstants.RU_OPCODE_TEMETTU_NET))
					&& openCloseFlag.equals(KSPConstants.HAYIR))
				dividendCloseAmpount = ru.getRuBalance();
			else if (ru.getOpType().equals(KSPConstants.RU_OPCODE_TEMETTU_FARK) && openCloseFlag.equals(KSPConstants.EVET))
				correctionOpenAmount = ru.getRuBalance();
			else if (ru.getOpType().equals(KSPConstants.RU_OPCODE_TEMETTU_FARK) && openCloseFlag.equals(KSPConstants.HAYIR))
				correctionCloseAmount = ru.getRuBalance();

			/**
			 * Bildirim parametreleri hazırlanır.
			 */
			SP spSendParams = new SP();
			spSendParams.putAll(spIn);

			spSendParams.put("MSG_ID_OID", spIn.getAsString("MESSAGE_OID"));
			spSendParams.put("VALOR_DATE", new MKKDateTime(true).toDateString());
			spSendParams.put("ISIN", RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString("ISIN"));
			spSendParams.put("ISIN_OID", RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString("ISIN_OID"));
			spSendParams.put("ISSUER_MBR_ID_OID", ruInfo.getMbrIdOid());
			spSendParams.put("RU_OID", ruInfo.getObjid());
			spSendParams.put("RU_REFNO", ruInfo.getRefNo());
			spSendParams.put("MBR_ID_OID", ru.getMbrIdOid());

			if (null != distDivPayment.getBankCodeOid())
				spSendParams.put("INST_EFT_CODE", RightUsingUtil.call_GET_BANK("", distDivPayment.getBankCodeOid()).getAsString("BANK_CODE"));
			if (null != distDivPayment.getBankBranchOid())
				spSendParams.put("INST_BRANCH_CODE", RightUsingUtil.getBranch(distDivPayment.getBankBranchOid()).getAsString("BANK_BRANCH_CODE"));
			if (null != distDivPayment.getNameSurnameTitle())
				spSendParams.put("NAME_SURNAME_TITLE", distDivPayment.getNameSurnameTitle());
			if (null != distDivPayment.getBankAccNo())
				spSendParams.put("BANK_ACC_NO", distDivPayment.getBankAccNo());
			spSendParams.put("EXPLANATION", distDivPayment.getExplanation());

			spSendParams.put("AMOUNT", ru.getRuBalance());
			spSendParams.put("TEM_A_AMOUNT", dividendOpenAmount);
			spSendParams.put("TEM_K_AMOUNT", dividendCloseAmpount);
			spSendParams.put("DUZ_A_AMOUNT", correctionOpenAmount);
			spSendParams.put("DUZ_K_AMOUNT", correctionCloseAmount);
			spSendParams.put("CURR_CODE_OID", ruDiv.getCurrCodeOid());

			String bankBranchOid = RightUsingUtil.getCorrBankBranchOid(ruDiv.getCurrCodeOid());
			spSendParams.put("BANK_BRANCH_CODE_OID", bankBranchOid);
			spSendParams.put("CORRBANK_ACCOUNT_NO", RightUsingUtil.getCorrBankDistAccNo(bankBranchOid, ruDiv.getCurrCodeOid()));
			spSendParams.put("CURR_CODE", RightUsingUtil.getCurrencyCode(ruDiv.getCurrCodeOid()));
			spSendParams.put("RECEIVER", "TVS");
			spSendParams.put("CUSTOM_COMMENT", explanation);

			spIn.putAll(spSendParams);
			spSendParams.put("MB002_FREE", "TRUE");
			spSendParams.setServiceName(MksServiceEnum.MB_DIVIDENT_PAYMENT_ENTRY);
			SP spPayment = ServiceExecuter.execute(spSendParams);

			/**
			 * SRU tablosundaki kaydın durumu ve bilgileri güncellenir.
			 */

			ru.setCorrBankTransOid(spPayment.getAsString("TRANS_OID"));
			ru.setOpStat(RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);

			if (RightUsingConstants.KOMISYON_ALINMADI.equals(ru.getDivComState())) {
				ru.setDivComState(RightUsingConstants.KOMISYON_ALINDI);
				ru.setComissionDate(new MKKDateTime(true).toDateString());
			}

			ru.setRuProcessDate(new MKKDateTime(true).toDateString());
			session.update(ru);
			session.flush();
			RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_DIVIDENT_PAYMENT_NOT_PAID_ENTRY, KSPConstants.HAK_KULLANIM,
					explanation, true);
			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;

	}

	@MksService(serviceName = MksServiceEnum.HK51_DIV_PAYMENT_CANCEL)
	public SP cancel(SP spIn) throws KSPException {

		SP spOut = new SP();
		SP privilage = new SP();

		privilage.put("USER_CODE", spIn.getAsString("SENDER"));
		privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
		privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_DIVIDENT_PAYMENT_NOT_PAID_CANCEL);
		privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
		RightUsingUtil.askForPrivilage(privilage);

		String ruOid = spIn.getAsString("RU_OID");
		String distDivPayOid = spIn.getAsString("DIST_DIV_PAY_OID");

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			RightUsers ru = null;
			if (null != session.get(RightUsers.class, ruOid))
				ru = session.get(RightUsers.class, ruOid);
			else
				throw new KSPException(HK24_errorCode, "HK24");

			if (!ru.getOpStat().equals(RightUsingConstants.GIRIS_ONAY))
				throw new KSPException(ErrorConstants.HK79_errorCode, "HK79");

			/**
			 * Hacizli Temettü Ödemeleri tablosnda kaydın durumu GR olmalıdır.
			 */
			DistressedDivPayments distDivPayment = session.get(DistressedDivPayments.class, distDivPayOid);
			if (!RightUsingConstants.GIRIS.equals(distDivPayment.getOpStat()))
				throw new KSPException(ErrorConstants.HK80_errorCode, "HK80");

			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, ru.getRuRefOid());
			if (ruInfo == null)
				throw new KSPException(SYS0_errorCode, "Sistem hatası");

			/**
			 * Kontrollerden başarılı olarak geçen kayıtlar için Hacizli Temettü
			 * Ödemeleri tablosundaki kaydın AP_FLAG sahası P yapılır. IP
			 * durumunda Aktif bir kayıt eklenir.
			 */
			distDivPayment.setApFlag(RightUsingConstants.PASIF);
			session.update(distDivPayment);

			DistressedDivPayments newDistDiv = new DistressedDivPayments();
			newDistDiv.setApFlag(RightUsingConstants.AKTIF);
			newDistDiv.setOpStat(RightUsingConstants.IPTAL);
			newDistDiv.setBankAccNo(distDivPayment.getBankAccNo());
			newDistDiv.setBankBranchOid(distDivPayment.getBankBranchOid());
			newDistDiv.setBankCodeOid(distDivPayment.getBankCodeOid());
			newDistDiv.setExplanation(distDivPayment.getExplanation());
			newDistDiv.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			newDistDiv.setNameSurnameTitle(distDivPayment.getNameSurnameTitle());
			newDistDiv.setPaymentType(distDivPayment.getPaymentType());
			newDistDiv.setRecordStatus(RightUsingConstants.AKTIF);
			newDistDiv.setSecRightUsersOid(distDivPayment.getSecRightUsersOid());
			newDistDiv.setValorDate(distDivPayment.getValorDate());
			session.save(newDistDiv);

			/**
			 * SRU tablosundaki kaydın durumu güncellenir.
			 */
			ru.setOpStat(RightUsingConstants.GIRIS);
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