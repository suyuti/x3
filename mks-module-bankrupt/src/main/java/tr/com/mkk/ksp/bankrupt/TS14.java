package tr.com.mkk.ksp.bankrupt;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bankrupt.internal.BankruptConstants;
import tr.com.mkk.ksp.bankrupt.internal.BankruptUtil;
import tr.com.mkk.ksp.bankrupt.orm.Tasfiye;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate.TemplateRendererType;

@Component(name = MksComponent.Bankrupt)
public class TS14 {

	private static final String LINE_SEPARATOR = System.getProperty("line.separator");
	private final static String templateTS = "Sayın Yetkili, " + LINE_SEPARATOR + LINE_SEPARATOR +
			" $elements.BILDIREN_KURUM tarafından $elements.SICIL_NO MKK sicil numaralı müşteriniz " +
			" $elements.AD_SOYAD_UNVAN 'nın tasfiyesine karar verildiği Kuruluşumuza bildirildiğinden tasfiye kaydı ilgilinin siciline işlenmiştir. Bilgilerinizi rica ederiz."
			+
			LINE_SEPARATOR + LINE_SEPARATOR +
			"Saygılarımızla,";

	private final static String templateTK = "Sayın Yetkili, " + LINE_SEPARATOR + LINE_SEPARATOR +
			" $elements.BILDIREN_KURUM tarafından $elements.SICIL_NO MKK sicil numaralı müşteriniz " +
			" $elements.AD_SOYAD_UNVAN 'nın tasfiyesinin kaldırılmasına karar verildiği Kuruluşumuza bildirildiğinden tasfiye kaldırma kaydı ilgilinin siciline işlenmiştir. Bilgilerinizi rica ederiz."
			+
			LINE_SEPARATOR + LINE_SEPARATOR +
			"Saygılarımızla,";

	/**
	 * <b>Servis adi: </b>TS14_TASFIYE_PROCESS <br>
	 * <b>Amac: </b> TS14 Onay_İptal <br>
	 * <b>Spect: </b> http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11044081 <br>
	 * <b>Input: </b> PROCESS_TYPE,TASFIYE_TYPE,SENDER,USER_OID,INV_REG_NO_OID <br>
	 * <b>Output: </b> REFERANS_NUMARASI,KARAR_TARIHI,KARAR_NUMARASI,BILDIREN_KURUM, ACIKLAMA,ISLEM_TIPI,ISLEM_TARIHI,KULLANICI,KAYIT_DURUMU
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TS14_TASFIYE_PROCESS)
	public SP tasfiyeProcess(SP sp) throws KSPException {

		Session session = null;
		try {
			String processType = sp.getAsString("PROCESS_TYPE");
			String tasfiyeType = sp.getAsString("TASFIYE_TYPE");
			String sender = sp.getAsString("SENDER");
			String userCodeOid = BankruptUtil.getDefinedUser(sender).getAsString("USER_OID");
			String invRegNoOid = sp.get("INV_REG_NO_OID").toString();
			session = HibernateUtil.getSession();

			/** TS011 Kontrolü */
			List tasfiyeList = BankruptUtil.getTasfiye(invRegNoOid, tasfiyeType, "GR", "A");

			if (tasfiyeList.size() == 0) {
				if ("TS".equals(tasfiyeType)) {
					throw new KSPException(BankruptConstants.TS010_ErrorCode,
							"Sicile ait, Tasfiye Tipi=TS, İşlem Tipi=GR, Kayıt Durumu=A tipinde bir kayıt olması gereklidir.");

				}
				else
					throw new KSPException(BankruptConstants.TS011_ErrorCode,
							"Sicile ait, Tasfiye Tipi=TK, İşlem Tipi=GR, Kayıt Durumu=A tipinde bir kayıt olması gereklidir. ");
			}

			/** Tablodaki tasfiye kaydı alınır. */
			Tasfiye tasfiye = (Tasfiye) tasfiyeList.get(0);

			/**
			 * Tasfiye giriş veye kaldırma onay için kayıt durumu A olan kayıtlar P yapılır.
			 */
			List list = null;
			if ("ON".equals(processType) && "TK".equals(tasfiye.getTasfiyeTipi())) {
				list = BankruptUtil.getTasfiye(invRegNoOid, "TK", "GR", "A");

				list.addAll(BankruptUtil.getTasfiye(invRegNoOid, "TS", "ON", "A"));

				for (Iterator iter = list.iterator(); iter.hasNext();) {
					Tasfiye tas = (Tasfiye) iter.next();
					tas.setKayitDurumu("P");
					session.update(tas);
				}
			}
			else if ("ON".equals(processType) && "TS".equals(tasfiye.getTasfiyeTipi())) {
				list = BankruptUtil.getTasfiye(invRegNoOid, "TS", "GR", "A");
				list.addAll(BankruptUtil.getTasfiye(invRegNoOid, "TK", "ON", "A"));

				for (Iterator iter = list.iterator(); iter.hasNext();) {
					Tasfiye tas = (Tasfiye) iter.next();
					tas.setKayitDurumu("P");
					session.update(tas);
				}
			}

			/** Yeni bir tasfiye kaydı oluşturulur. Ve varolan güncellenir. */
			Tasfiye tasfiyeNew = new Tasfiye();
			tasfiyeNew.setAciklama(tasfiye.getAciklama());
			tasfiyeNew.setBildirenKurum(tasfiye.getBildirenKurum());
			tasfiyeNew.setIslemTarihi(new MKKDateTime().getDateTime());
			tasfiyeNew.setIslemTipi(processType);
			tasfiyeNew.setKararNumarasi(tasfiye.getKararNumarasi());
			tasfiyeNew.setKararTarihi(tasfiye.getKararTarihi());
			tasfiyeNew.setKayitDurumu("A");
			tasfiyeNew.setMbrUserCodeOid(userCodeOid);
			tasfiyeNew.setRefNo(tasfiye.getRefNo());
			tasfiyeNew.setRegNoOid(tasfiye.getRegNoOid());
			tasfiyeNew.setTasfiyeTipi(tasfiyeType);
			tasfiyeNew.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			/**
			 * İptal durumları için durum kodu=" GR " ve kayıt durumu= " A olan " P " olarak güncellenir
			 */
			if ("IP".equals(processType)) {
				tasfiye.setKayitDurumu("P");
				session.update(tasfiye);
			}
			session.save(tasfiyeNew);
			session.flush();

			/*
			 * Yapılan işlemler için sicilin hesabının bulunduğu her bir üye için, ayrı ayrı, bildirim sistemine "Sicil No", "Karar Tarihi", "Karar Numarası", "Bildiren Kurum", "Açıklama",
			 * "İşlem Tipi", "Tasfiye Tipi", "İşlem Tarihi", "Kullanıcı", "Kayıt Durumu" bilgileri gönderilir.
			 */
			Set mbrSet = new HashSet();
			if ("ON".equals(processType)) {
				sp.put("REFERANS_NUMARASI", sp.getAsString("MESSAGE_ID"));
				sp.put("KARAR_TARIHI", MKKDateTimeUtil.formatAsMKKDate(tasfiye.getKararTarihi()));
				sp.put("KARAR_NUMARASI", tasfiye.getKararNumarasi());
				sp.put("BILDIREN_KURUM", tasfiye.getBildirenKurum());
				sp.put("ACIKLAMA", tasfiye.getAciklama());
				sp.put("ISLEM_TIPI", tasfiye.getIslemTipi());
				sp.put("ISLEM_TARIHI", MKKDateTimeUtil.formatAsMKKDate(tasfiye.getIslemTarihi()));
				sp.put("KULLANICI", sender);
				sp.put("KAYIT_DURUMU", tasfiye.getKayitDurumu());

				/**
				 * İlgili sicile bağlı tüm memberlar(mbrOpStat!=K olanlar) alınıyor.
				 */
				ListIterator iter = BankruptUtil.getAccMbrByInvOid(tasfiye.getRegNoOid()).listIterator();
				while (iter.hasNext()) {
					Object[] currentRow = (Object[]) iter.next();
					mbrSet.add(currentRow[2]);
				}

				/**
				 * Sicile bağlı herbir üyenin tüm kullanıcılarına duyuru yapılır, email gönderilir.
				 */
				String infoMessageTS = new SP().put("BILDIREN_KURUM", tasfiye.getBildirenKurum())
						.put("SICIL_NO", sp.getAsString("REG_NO")).put("AD_SOYAD_UNVAN", sp.getAsString("AD_SOYAD_UNVAN"))
						.fillTemplate(templateTS, TemplateRendererType.VELOCITY);
				String infoMessageTK = new SP().put("BILDIREN_KURUM", tasfiye.getBildirenKurum())
						.put("SICIL_NO", sp.getAsString("REG_NO")).put("AD_SOYAD_UNVAN", sp.getAsString("AD_SOYAD_UNVAN"))
						.fillTemplate(templateTK, TemplateRendererType.VELOCITY);
				for (Iterator iterId = mbrSet.iterator(); iterId.hasNext();) {
					String mbrId = (String) iterId.next();
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MEMBER_USERLIST);
					temp.put("MBR_CODE", mbrId);
					temp.put("STATUS", KSPConstants.USER_ACTIVE);
					temp = ServiceExecuter.execute(temp);
					/** Duyurular yapılır */
					for (int j = 0; j < temp.getSize("LIST"); j++) {
						SP message = new SP();
						message.setServiceName(MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE);
						message.put("MBR_USERCODE", temp.getAsString("LIST", j, "USER_CODE"));
						message.put("SENDER", "BATCHUSER");
						message.put("MSG_PRIORITY", "2");
						message = message.putAll(temp);
						if ("TS".equals(tasfiyeType)) {
							message.put("MESSAGE", infoMessageTS);
							message.put("MSG_SUBJECT", "Tasfiye ");
						}
						else {
							message.put("MESSAGE", infoMessageTK);
							message.put("MSG_SUBJECT", "Tasfiye Kaldırma ");
						}
						ServiceExecuter.execute(message);

						/**
						 * Mailler gönderilir. Üye nin Herbir kullanıcına yollanır.
						 */
						sp.put("MBR_USERCODE", temp.getAsString("LIST", j, "USER_CODE"));
						if ("TS".equals(tasfiyeType)) {
							sp.put("PURPOSE", BankruptConstants.PURPOSE_TS14_APPROVE_TASFIYE_GIRIS);
							sp.put("TYPE", BankruptConstants.TS_MESSAGE_TYPE);
							BankruptUtil.call_NOTIFICATION(sp, "1", ErrorConstants._0000_errorCode, infoMessageTS);
						}
						else if ("TK".equals(tasfiyeType)) {
							sp.put("PURPOSE", BankruptConstants.PURPOSE_TS14_APPROVE_TASFIYE_KALDIRMA_GIRIS);
							sp.put("TYPE", BankruptConstants.TS_MESSAGE_TYPE);
							BankruptUtil.call_NOTIFICATION(sp, "1", ErrorConstants._0000_errorCode, infoMessageTK);
						}

					} // end for

				} // end outer for
			} // end if "ON".equals(processType)
		}
		catch (Exception e) {
			BankruptUtil.call_NOTIFICATION(sp, "1", new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return sp;
	}
}