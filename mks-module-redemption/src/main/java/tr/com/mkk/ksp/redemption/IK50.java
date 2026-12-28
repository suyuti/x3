package tr.com.mkk.ksp.redemption;

import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;

@Component(name = MksComponent.Redemption)
public class IK50 {

	/**
	 * <b>Servis adi: </b>DIBS_ITFA_KUPON_NOTIFICATIONS <br>
	 * <b>Amac: </b>Periyodik islem :IK50 OST,VDMK, VARANT itfa ve kupon ödemelerinin ihraççıya bildirimi <br>
	 * <b>Mesaj fonksiyonu: </b>XB_IK50_DIBS_ITFA_KUPON_NOTIFICATIONS <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=20384382 <br>
	 * <b>Input: </b> - <br>
	 * <b>Output:</b> -
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_KUPON_NOTIFICATIONS)
	public SP processRedemptionKuponNotifications(SP spin) throws KSPException {
		int orderSum = 0;
		try {
			SP mailSp = new SP();

			String settDateFirstAfter = SettlementCalendarUtil.getSettlementDateFirstAfterNotEqual(new MKKDateTime(true).toDateString(), KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);

			MKKDateTime startDate = new MKKDateTime(true);

			while (!MKKDateTimeUtil.isAfterDate(startDate, new MKKDateTime(settDateFirstAfter))) {

				// ISIN tablosunda kıymet sınıfı='OST' olan ve vadesi batchin
				// çalıştığı
				// gün ile bir sonraki iş günü arasındakiler için oluşturulacak
				// mail mesajına eklenir.
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.DIBS_ITFA_GET_MEMBER_ISIN_VADE_BY_SECCLASS);
				temp.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL);
				temp.put("VADE_TARIHI", startDate.toString());
				temp = ServiceExecuter.execute(temp);

				for (int i = 0; i < temp.getSize("LIST"); i++) {
					orderSum++;

					mailSp.put("UYE", temp.getAsString("LIST", i, "MBR_ID"));
					mailSp.put("ISIN", temp.getAsString("LIST", i, "ISIN"));
					mailSp.put("ODEME_TARIHI", temp.getAsString("LIST", i, "VADESI"));
					mailSp.put("NEVI", RedemptionConstants.DIBS_KIYMET_ITFA);
					mailSp.putAll(spin);
					RedemptionUtil.call_NOTIFICATION(mailSp, String.valueOf(1), RedemptionUtil._0000_errorCode, "İşlem başarıyla tamamlanmıştır.",
							true);
					mailSp.clear();
				}

				// OST_COUPON_DESC tablosunda Kıymet Sınıfı= 'OST' olan ve faiz
				// ödeme tarihi batchin çalıştığı
				// gün ile bir sonraki iş günü arasındakiler için oluşturulacak
				// mail mesajına eklenir.
				temp = new SP();
				temp.setServiceName(MksServiceEnum.DIBS_ITFA_GET_MEMBER_ISIN_FAIZODEMETARIHI_BY_SECCLASS);
				temp.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL);
				temp.put("FAIZ_ODEME_TARIHI", startDate.toString());
				temp = ServiceExecuter.execute(temp);

				for (int i = 0; i < temp.getSize("OC_LIST"); i++) {
					orderSum++;
					mailSp.put("UYE", temp.getAsString("OC_LIST", i, "MBR_ID"));
					mailSp.put("ISIN", temp.getAsString("OC_LIST", i, "ISIN"));
					mailSp.put("ODEME_TARIHI", temp.getAsString("OC_LIST", i, "FAIZ_ODEME_TARIHI"));
					mailSp.put("NEVI", RedemptionConstants.DIBS_KIYMET_KUPON);
					mailSp.putAll(spin);
					RedemptionUtil.call_NOTIFICATION(mailSp, String.valueOf(1), RedemptionUtil._0000_errorCode, "İşlem başarıyla tamamlanmıştır.",
							true);
					mailSp.clear();
				}

				// VARANT_DESC tablosunda Kıymet Sınıfı= 'VR' olan ve itfa vade
				// tarihi batchin çalıştığı
				// gün ile bir sonraki iş günü arasındakiler için oluşturulacak
				// mail mesajına eklenir.
				temp = new SP();
				temp.setServiceName(MksServiceEnum.DIBS_ITFA_GET_MEMBER_ISIN_ITFAVADETARIHI_BY_SECCLASS);
				temp.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_VARANT);
				temp.put("ITFA_VADE_TARIHI", startDate.toString());
				temp = ServiceExecuter.execute(temp);

				for (int i = 0; i < temp.getSize("VD_LIST"); i++) {
					orderSum++;
					mailSp.put("UYE", temp.getAsString("VD_LIST", i, "MBR_ID"));
					mailSp.put("ISIN", temp.getAsString("VD_LIST", i, "ISIN"));
					mailSp.put("ODEME_TARIHI", temp.getAsString("VD_LIST", i, "ITFA_VADE_TARIHI"));
					mailSp.put("NEVI", RedemptionConstants.DIBS_KIYMET_ITFA);
					mailSp.putAll(spin);
					RedemptionUtil.call_NOTIFICATION(mailSp, String.valueOf(1), RedemptionUtil._0000_errorCode, "İşlem başarıyla tamamlanmıştır.",
							true);
					mailSp.clear();
				}

				// ISIN tablosunda kıymet sınıfı='VDMK' olan ve vadesi batchin
				// çalıştığı
				// gün ile bir sonraki iş günü arasındakiler için oluşturulacak
				// mail mesajına eklenir.
				temp = new SP();
				temp.setServiceName(MksServiceEnum.DIBS_ITFA_GET_MEMBER_ISIN_VADE_BY_SECCLASS);
				temp.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_VDK);
				temp.put("VADE_TARIHI", startDate.toString());
				temp = ServiceExecuter.execute(temp);

				for (int i = 0; i < temp.getSize("LIST"); i++) {
					orderSum++;
					mailSp.put("UYE", temp.getAsString("LIST", i, "MBR_ID"));
					mailSp.put("ISIN", temp.getAsString("LIST", i, "ISIN"));
					mailSp.put("ODEME_TARIHI", temp.getAsString("LIST", i, "VADESI"));
					mailSp.put("NEVI", RedemptionConstants.DIBS_KIYMET_ITFA);
					mailSp.putAll(spin);
					RedemptionUtil.call_NOTIFICATION(mailSp, String.valueOf(1), RedemptionUtil._0000_errorCode, "İşlem başarıyla tamamlanmıştır.",
							true);
					mailSp.clear();
				}

				// VDMK_COUPON_DESC tablosunda Kıymet Sınıfı= 'VDMK' olan ve
				// faiz ödeme tarihi batchin çalıştığı
				// gün ile bir sonraki iş günü arasındakiler için oluşturulacak
				// mail mesajına eklenir.
				temp = new SP();
				temp.setServiceName(MksServiceEnum.DIBS_ITFA_GET_MEMBER_ISIN_FAIZODEMETARIHI_BY_SECCLASS02);
				temp.put("SEC_CLASS_CODE", KSPConstants.SECURITY_CLASS_CODE_VDK);
				temp.put("FAIZ_ODEME_TARIHI", startDate.toString());
				temp = ServiceExecuter.execute(temp);

				for (int i = 0; i < temp.getSize("VC_LIST"); i++) {
					orderSum++;
					mailSp.put("UYE", temp.getAsString("VC_LIST", i, "MBR_ID"));
					mailSp.put("ISIN", temp.getAsString("VC_LIST", i, "ISIN"));
					mailSp.put("ODEME_TARIHI", temp.getAsString("VC_LIST", i, "FAIZ_ODEME_TARIHI"));
					mailSp.put("NEVI", RedemptionConstants.DIBS_KIYMET_KUPON);
					mailSp.putAll(spin);
					RedemptionUtil.call_NOTIFICATION(mailSp, String.valueOf(1), RedemptionUtil._0000_errorCode, "İşlem başarıyla tamamlanmıştır.",
							true);
					mailSp.clear();
				}

				startDate = MKKDateTimeUtil.addDays(startDate, 1);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return new SP();
	}
}