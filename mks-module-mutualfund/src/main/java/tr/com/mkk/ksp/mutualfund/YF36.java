package tr.com.mkk.ksp.mutualfund;

import java.math.BigDecimal;
import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfAppPayDeclaration;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

@Component(name = MksComponent.MutualFund)
public class YF36 {
	// MUTUALFUND_YF36_NEW_ENTRY
	@MksService(serviceName = MksServiceEnum.MUTUALFUND_YF36_NEW_ENTRY)
	public SP processOrder_NEW_ENTRY(SP spin) throws KSPException {
		Session session = null;
		String msgOID = "";
		String sendMember = "";
		String seqNo = "";
		String userType = "";
		String csvRow = "";
		try {
			msgOID = spin.getAsString(MutualFundConstants.LBL_MESSAGE_OID);
			sendMember = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			seqNo = spin.getAsString(MutualFundConstants.LBL_ORDER_NO);
			csvRow = spin.getAsString(MutualFundConstants.LBL_CSV_ROW);
			userType = spin.existsKey("SENDER_TYPE") ? spin.getAsString("SENDER_TYPE") : "";
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			String messageType = spin.getAsString(MutualFundConstants.LBL_TYPE);
			String messagePurpose = spin.getAsString(MutualFundConstants.LBL_PURPOSE);
			String msgOid = spin.getAsString(MutualFundConstants.LBL_MESSAGE_OID);
			String isin = spin.getAsString(MutualFundConstants.LBL_ISIN);
			String fonUnvani = spin.getAsString(MutualFundConstants.LBL_FON_UNVANI);
			String gunlukOran = spin.getAsString(MutualFundConstants.LBL_GUNLUK_YONETIM_UCRETI_ORANI);
			String yillikOran = spin.getAsString(MutualFundConstants.LBL_YILLIK_YONETIM_UCRETI_ORANI);
			String gunlukUygulanan = spin.getAsString(MutualFundConstants.LBL_GUNLUK_UYGULANAN_YONETIM_UCRETI);
			String yillikUygulanan = spin.getAsString(MutualFundConstants.LBL_YILLIK_UYGULANAN_YONETIM_UCRETI);
			String girisKomisyonu = spin.getAsString(MutualFundConstants.LBL_GIRIS_KOMISYONU);
			String grKomAciklama = spin.getAsString(MutualFundConstants.LBL_GIRIS_KOMISYONU_ACIKLAMA);
			String cikisKomisyonu = spin.getAsString(MutualFundConstants.LBL_CIKIS_KOMISYONU);
			String ckKomAciklama = spin.getAsString(MutualFundConstants.LBL_CIKIS_KOMISYONU_ACIKLAMA);
			String islemTipi = spin.getAsString(MutualFundConstants.LBL_ISLEM_TIPI);

			session = HibernateUtil.getSession();
			// ----------------------------------------------------------------------------------------
			// Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			// parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			// edilir. Hata kodu = "MY04
			// ----------------------------------------------------------------------------------------
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, sendMember, KSPConstants.YATIRIM_FONU,
					KSPConstants.PURPOSE_YF36_CSV);
			if (authBag.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode);
			}
			// ----------------------------------------------------------------------------------------
			// Üye Geçerlilik kontrolu yapılır.
			// ----------------------------------------------------------------------------------------
			SP tmpMbr = new SP();
			tmpMbr.put(MutualFundConstants.LBL_USER_TYPE, userType);// YFConstants.BLANK);
			tmpMbr.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpMbr.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_NEW_MF);
			tmpMbr.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.S_FLAG);
			tmpMbr.put(MutualFundConstants.LBL_MEMBER_ID, sendMember);
			SP member = MutualFundUtil.validateMember(tmpMbr);
			String mbrOid = member.getAsString(MutualFundConstants.LBL_MBR_OID);

			// ----------------------------------------------------------------------------------------
			// Girilen ISIN ekrandan bağlanılan İhaççı Üyeye ait olmalıdır.
			// ----------------------------------------------------------------------------------------
			String isinMbrIdOid = MutualFundUtil.getSecIsin(isin).getAsString("MBR_ID_OID");
			SP isinSP = MutualFundUtil.getMemberById(sendMember);
			if (!StringUtils.equals(isinMbrIdOid, isinSP.getAsString("MBR_OID")))
				throw new KSPException(ErrorConstants.YF60_errorCode);

			// ----------------------------------------------------------------------------------------
			// Girilen ISIN ının kıymet sınıfı Yatırım Fonu olmalıdır.
			// ----------------------------------------------------------------------------------------
			String secClassCode = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS)
					.put("ISIN", isin))
					.getAsString("SEC_CLASS_CODE");
			if (!StringUtils.equals(secClassCode, KSPConstants.SECURITY_CLASS_CODE_FON)
					&& !StringUtils.equals(secClassCode, KSPConstants.SECURITY_CLASS_CODE_BORSA_YATIRIM_FONU))
				throw new KSPException(ErrorConstants.YF66_errorCode);

			// ----------------------------------------------------------------------------------------
			// ISIN Geçerlilik kontrolu yapılır.
			// ----------------------------------------------------------------------------------------
			IsinsMic isinMic = MutualFundUtil.getDefinedIsinMicByIsinOnly(isin);
			String isinMicOid = isinMic.getObjid();
			validateIsin(isinMic, userType, messageType, messagePurpose, islemTipi);

			if (StringUtils.isEmpty(gunlukOran) || StringUtils.isEmpty(yillikOran) || StringUtils.isEmpty(gunlukUygulanan) ||
					StringUtils.isEmpty(yillikUygulanan) || StringUtils.isEmpty(girisKomisyonu) || StringUtils.isEmpty(cikisKomisyonu)
					|| StringUtils.isEmpty(isin) || StringUtils.isEmpty(fonUnvani)) {
				throw new KSPException(ErrorConstants.YF63_errorCode);
			}

			Query<?> query = session.createQuery("select mf from MfAppPayDeclaration mf  where mf.endDate is null and mf.isinMicOid =:isinMicOid ");
			query.setParameter("isinMicOid", isinMicOid);
			Iterator it = query.iterate();
			if (it.hasNext()) {
				MfAppPayDeclaration mf = (MfAppPayDeclaration) it.next();
				if (MKKDateTimeUtil.formatAsMKKDate(mf.getStartDate()).equals(new MKKDateTime(true).toDateString())) {
					mf.setAppManPayRatDay(new BigDecimal(gunlukUygulanan));
					mf.setAppManPayRatYear(new BigDecimal(yillikUygulanan));
					mf.setEntranceCom(new BigDecimal(girisKomisyonu));
					mf.setEntranceComComment(grKomAciklama);
					mf.setExitCom(new BigDecimal(cikisKomisyonu));
					mf.setExitComComment(ckKomAciklama);
					mf.setManPayRatDay(new BigDecimal(gunlukOran));
					mf.setManPayRatYear(new BigDecimal(yillikOran));
					mf.setTitle(fonUnvani);
					mf.setMsgIdOid(msgOid);
					session.update(mf);
				}
				else {
					mf.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(MKKDateTimeUtil.addDays(-1).toString()));
					session.update(mf);
					MfAppPayDeclaration newMf = new MfAppPayDeclaration();
					newMf.setIsinMicOid(isinMicOid);
					newMf.setMbrIdOid(mbrOid);
					newMf.setAppManPayRatDay(new BigDecimal(gunlukUygulanan));
					newMf.setAppManPayRatYear(new BigDecimal(yillikUygulanan));
					newMf.setStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
					newMf.setEntranceCom(new BigDecimal(girisKomisyonu));
					newMf.setEntranceComComment(grKomAciklama);
					newMf.setExitCom(new BigDecimal(cikisKomisyonu));
					newMf.setExitComComment(ckKomAciklama);
					newMf.setManPayRatDay(new BigDecimal(gunlukOran));
					newMf.setManPayRatYear(new BigDecimal(yillikOran));
					newMf.setTitle(fonUnvani);
					newMf.setMsgIdOid(msgOid);
					session.save(newMf);
				}
			}
			else {
				MfAppPayDeclaration newMf = new MfAppPayDeclaration();
				newMf.setIsinMicOid(isinMicOid);
				newMf.setMbrIdOid(mbrOid);
				newMf.setAppManPayRatDay(new BigDecimal(gunlukUygulanan));
				newMf.setAppManPayRatYear(new BigDecimal(yillikUygulanan));
				newMf.setStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
				newMf.setEntranceCom(new BigDecimal(girisKomisyonu));
				newMf.setEntranceComComment(grKomAciklama);
				newMf.setExitCom(new BigDecimal(cikisKomisyonu));
				newMf.setExitComComment(ckKomAciklama);
				newMf.setManPayRatDay(new BigDecimal(gunlukOran));
				newMf.setManPayRatYear(new BigDecimal(yillikOran));
				newMf.setTitle(fonUnvani);
				newMf.setMsgIdOid(msgOid);
				session.save(newMf);
			}
			session.flush();
			if (spin.existsKey(MutualFundConstants.LBL_CSV_ROW))
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
		}
		catch (Exception e) {
			if (spin.existsKey(MutualFundConstants.LBL_CSV_ROW)) {
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow,
						new KSPException(e));
			}
			else
				ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spin;
	}

	// MUTUALFUND_YF36_DELETE
	@MksService(serviceName = MksServiceEnum.MUTUALFUND_YF36_DELETE)
	public SP processOrder_DELETE(SP spin) throws KSPException {
		Session session = null;
		String msgOID = "";
		String sendMember = "";
		String seqNo = "";
		String userType = "";
		String csvRow = "";
		try {

			msgOID = spin.getAsString(MutualFundConstants.LBL_MESSAGE_OID);
			sendMember = spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			seqNo = spin.getAsString(MutualFundConstants.LBL_ORDER_NO);
			csvRow = spin.getAsString(MutualFundConstants.LBL_CSV_ROW);
			userType = spin.existsKey("SENDER_TYPE") ? spin.getAsString("SENDER_TYPE") : "";
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			String messageType = spin.getAsString(MutualFundConstants.LBL_TYPE);
			String messagePurpose = spin.getAsString(MutualFundConstants.LBL_PURPOSE);
			String msgOid = spin.getAsString(MutualFundConstants.LBL_MESSAGE_OID);
			String isin = spin.getAsString(MutualFundConstants.LBL_ISIN);
			String gunlukOran = spin.getAsString(MutualFundConstants.LBL_GUNLUK_YONETIM_UCRETI_ORANI);
			String yillikOran = spin.getAsString(MutualFundConstants.LBL_YILLIK_YONETIM_UCRETI_ORANI);
			String gunlukUygulanan = spin.getAsString(MutualFundConstants.LBL_GUNLUK_UYGULANAN_YONETIM_UCRETI);
			String yillikUygulanan = spin.getAsString(MutualFundConstants.LBL_YILLIK_UYGULANAN_YONETIM_UCRETI);
			String girisKomisyonu = spin.getAsString(MutualFundConstants.LBL_GIRIS_KOMISYONU);
			String cikisKomisyonu = spin.getAsString(MutualFundConstants.LBL_CIKIS_KOMISYONU);
			String girisKomAciklama = spin.getAsString(MutualFundConstants.LBL_GIRIS_KOMISYONU_ACIKLAMA);
			String cikisKomAciklama = spin.getAsString(MutualFundConstants.LBL_CIKIS_KOMISYONU_ACIKLAMA);
			String fonUnvani = spin.getAsString(MutualFundConstants.LBL_FON_UNVANI);
			String islemTipi = spin.getAsString(MutualFundConstants.LBL_ISLEM_TIPI);

			session = HibernateUtil.getSession();

			// Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			// parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			// edilir. Hata kodu = "MY04
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, sendMember, KSPConstants.YATIRIM_FONU,
					KSPConstants.PURPOSE_YF36_CSV);
			if (authBag.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode);
			}
			// Üye Geçerlilik kontrolu yapılır.
			SP tmpMbr = new SP();
			tmpMbr.put(MutualFundConstants.LBL_USER_TYPE, userType);// YFConstants.BLANK);
			tmpMbr.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tmpMbr.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_NEW_MF);
			tmpMbr.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.S_FLAG);
			tmpMbr.put(MutualFundConstants.LBL_MEMBER_ID, sendMember);
			MutualFundUtil.validateMember(tmpMbr);

			// Girilen ISIN ekrandan bağlanılan İhaççı Üyeye ait olmalıdır.
			String isinMbrIdOid = MutualFundUtil.getSecIsin(isin).getAsString("MBR_ID_OID");
			SP isinSP = MutualFundUtil.getMemberById(sendMember);
			if (!StringUtils.equals(isinMbrIdOid, isinSP.getAsString("MBR_OID")))
				throw new KSPException(ErrorConstants.YF60_errorCode);

			// ----------------------------------------------------------------------------------------
			// Girilen ISIN ının kıymet sınıfı Yatırım Fonu olmalıdır.
			// ----------------------------------------------------------------------------------------
			String secClassCode = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS)
					.put("ISIN", isin))
					.getAsString("SEC_CLASS_CODE");
			if (!StringUtils.equals(secClassCode, KSPConstants.SECURITY_CLASS_CODE_FON)
					&& !StringUtils.equals(secClassCode, KSPConstants.SECURITY_CLASS_CODE_BORSA_YATIRIM_FONU))
				throw new KSPException(ErrorConstants.YF66_errorCode);

			// ISIN Geçerlilik kontrolu yapılır.
			IsinsMic isinMic = MutualFundUtil.getDefinedIsinMicByIsinOnly(isin);
			validateIsin(isinMic, userType, messageType, messagePurpose, islemTipi);

			if (!(StringUtils.isEmpty(gunlukOran) && StringUtils.isEmpty(yillikOran) && StringUtils.isEmpty(gunlukUygulanan)
					&& StringUtils.isEmpty(yillikUygulanan) &&
					StringUtils.isEmpty(girisKomisyonu) && StringUtils.isEmpty(cikisKomisyonu) && StringUtils.isEmpty(girisKomAciklama) &&
					StringUtils.isEmpty(cikisKomAciklama) && StringUtils.isEmpty(fonUnvani)) || StringUtils.isEmpty(isin)) {
				throw new KSPException(ErrorConstants.YF64_errorCode);
			}
			Query<?> query = session.createQuery("select mf from MfAppPayDeclaration mf  where mf.endDate is null and mf.isinMicOid =:isinMicOid ");
			query.setParameter("isinMicOid", isinMic.getObjid());
			Iterator it = query.iterate();
			if (it.hasNext()) {
				MfAppPayDeclaration mf = (MfAppPayDeclaration) it.next();
				mf.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
				mf.setCancelMsgIdOid(msgOid);
				session.update(mf);
				session.flush();
			}
			else
				throw new KSPException(ErrorConstants.YF62_errorCode);

			if (spin.existsKey(MutualFundConstants.LBL_CSV_ROW))
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);

		}
		catch (Exception e) {
			if (spin.existsKey(MutualFundConstants.LBL_CSV_ROW)) {
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow,
						new KSPException(e));
			}
			else
				ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spin;
	}

	public static void validateIsin(IsinsMic isinMic, String userType, String messageType, String messagePurpose, String islemTipi)
			throws KSPException {

		SP isinValSP = new SP();
		isinValSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		isinValSP.put(MutualFundConstants.LBL_ISIN_MIC_OID, isinMic.getObjid());
		isinValSP.put(MutualFundConstants.LBL_USER_TYPE, userType);
		isinValSP.put(MutualFundConstants.LBL_MSG_TYPE, messageType);
		isinValSP.put(MutualFundConstants.LBL_MSG_FUNCTION, messagePurpose);
		isinValSP.put(MutualFundConstants.LBL_ISLEM_TIPI, islemTipi);

		ServiceExecuter.execute(isinValSP);
	}

}