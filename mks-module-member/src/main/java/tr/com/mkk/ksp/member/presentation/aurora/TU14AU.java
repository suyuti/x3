package tr.com.mkk.ksp.member.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPConstants.ARACI_KURULUS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.ARACI_KURUM;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BANKA;
import static tr.com.mkk.ksp.common.intface.KSPConstants.EKK;
import static tr.com.mkk.ksp.common.intface.KSPConstants.IP_CONNECTION_TYPE_TURIB_RPOD;
import static tr.com.mkk.ksp.common.intface.KSPConstants.IP_CONNECTION_TYPE_TURIB_TEST;
import static tr.com.mkk.ksp.common.intface.KSPConstants.KATILIM_BANKASI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES3;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ADRES_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_BOLGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_EMAIL1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_EMAIL2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_EMAIL3;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_FAKS_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_FAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_IL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ILCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ILCEKOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_SEMT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_TEL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_ULKE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_WEB;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_YABANCI_BOLGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_YABANCI_IL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_TUR_AD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BAG_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEKONT_GONDERIM_YERI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IP_BAGLANTI_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IP_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IP_NUM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IP_NUMARASI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IP_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IP_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LISTFORADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_IP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SURNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRADEREFNUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRADEREGDATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRADEREGOFFICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRADE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_OID;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.MbrAuthContacts;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.TradeRegistryOffice;



/**
 * @author vdogan 
 * 
 * TU14 Bilgi Giriş/Güncelleme Ekranı için yazılmış bilgi getiren ve validasyonu yapan sınıftır. 
 * 
 * 13/03/2008 TU10 ekranından üye bilgilerinin girildiği ve onaylanmış olduğu varsayılmaktadır.
 */
public class TU14AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.TU14_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException, KSPException {

		CSBag outBag = new CSBag();
		validateInfo(inBag);

		try {
			String purpose = "";
			MksServiceEnum serviceName = null;
			if (inBag.get(PARAM_KEY_PURPOSE).toString().equals(PARAM_KEY_ENTRY)) {
				purpose = MemberConstants.TU14_GIRIS_PURPOSE;
				serviceName = MksServiceEnum.SERVICE_TU14_NEW_ENTRY;
			}
			else if (inBag.get(PARAM_KEY_PURPOSE).toString().equals(PARAM_KEY_UPDATE)) {
				purpose = MemberConstants.TU14_UPDATE_PURPOSE;
				serviceName = MksServiceEnum.SERVICE_TU14_UPDATE;
			}

			SP message = createMessage(inBag, KSPConstants.UYE, purpose, inBag.get(PARAM_KEY_MEMBERCODE).toString());

			SP temp = new SP();
			temp.putAll(message);

			int idariCount = 0;
			int teknikCount = 0;
			int ustYoneticiCount = 0;
			
			for (int i = 0; i < inBag.getSize(PARAM_KEY_LIST); ++i) {
				if (inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_COM_TYPE).toString().equals(KSPConstants.IY))
					idariCount++;

				if (inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_COM_TYPE).toString().equals(KSPConstants.TY))
					teknikCount++;

				if (inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_COM_TYPE).toString().equals(KSPConstants.UY))
					ustYoneticiCount++;
			}

			if (!(idariCount <= 3 && teknikCount <= 20 && ustYoneticiCount <= 3)) {
				ExceptionHandler.throwCSException("İletişim yetkilileri için  iletişim türü alanı en fazla 3 idari, 20 teknik, 3 üst yönetim yetkilisi girilebilir.");
			}

			int n = 0;
			boolean isChecked = false;
			MbrAuthContacts oldAuthContact = null;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_LIST); ++i) {

				oldAuthContact = MemberUtil.getAuthContactInfByRef(inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_REF).toString(), KSPConstants.ONAY);

				if (StringUtils.equals(KSPConstants.IY, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_COM_TYPE).toString()))
					isChecked = true;
				if (StringUtils.isEmpty(inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_EMAIL).toString()))
					ExceptionHandler.throwCSException("İletişim yetkilileri  bilgilerinin email alanı zorunlu olmalıdır.");

				if (StringUtils.isEmpty(inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_TEL).toString()))
					ExceptionHandler.throwCSException("İletişim yetkilileri  bilgilerinin telefon alanı zorunlu olmalıdır.");

				if (StringUtils.isEmpty(inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_FIRST_NAME).toString()) || StringUtils.isEmpty(inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_SURNAME).toString()))
					ExceptionHandler.throwCSException("İletişim yetkilileri  bilgilerinin ad ve soyad alanı zorunlu olmalıdır.");

				temp.put(PARAM_KEY_LISTFORADDRESS, i, PARAM_KEY_EMAIL, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_EMAIL).toString());
				temp.put(PARAM_KEY_LIST, n, PARAM_KEY_FIRST_NAME, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_FIRST_NAME).toString());
				temp.put(PARAM_KEY_LIST, n, PARAM_KEY_SURNAME, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_SURNAME).toString());
				temp.put(PARAM_KEY_LIST, n, PARAM_KEY_TITLE, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_TITLE).toString());
				temp.put(PARAM_KEY_LIST, n, PARAM_KEY_TEL, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_TEL).toString());
				temp.put(PARAM_KEY_LIST, n, PARAM_KEY_EMAIL, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_EMAIL).toString());
				temp.put(PARAM_KEY_LIST, n, PARAM_KEY_REF, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_REF).toString());
				temp.put(PARAM_KEY_LIST, n, PARAM_KEY_COM_TYPE, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_COM_TYPE).toString());

				if (StringUtils.isEmpty(inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_COM_TYPE).toString())) {
					ExceptionHandler.throwCSException("İletişim Türü Alanı Seçili Olması Gerekmektedir.");
				}
				n++;
			}

			if (!isChecked)
				ExceptionHandler.throwCSException("İletişim yetkilileri  bilgilerinin iletişim türü en az bir adet  idari yetkili kaydı olmalıdır.");

			int z = 0;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_IP_LIST); ++i) {
				if (StringUtils.isEmpty(inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_BAG_TURU).toString()))
					ExceptionHandler.throwCSException("IP adresleri bilgilerinden seçilen kayıtlar için bağlantı türü alanı zorunludur.");
				if (StringUtils.isEmpty(inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_IP_NUM).toString()))
					ExceptionHandler.throwCSException("IP adresleri bilgilerinden seçilen kayıtlar için IP numarası alanı zorunludur.");
				if (StringUtils.isEmpty(inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_TARIH).toString()))
					ExceptionHandler.throwCSException("IP adresleri bilgilerinden seçilen kayıtlar için Başlangıç/Geçerlilik Tarihi alanı zorunludur.");
				temp.put(PARAM_KEY_IP_LIST, z, PARAM_KEY_BAG_TURU, inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_BAG_TURU).toString());
				temp.put(PARAM_KEY_IP_LIST, z, PARAM_KEY_IP_NUM, inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_IP_NUM).toString());

				temp.put(PARAM_KEY_IP_LIST, z, PARAM_KEY_TARIH, inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_TARIH).toString());
				temp.put(PARAM_KEY_IP_LIST, z, PARAM_KEY_OID, inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_OID).toString());
				temp.put(PARAM_KEY_IP_LIST, z, PARAM_KEY_REF, inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_REF).toString());
				temp.put(PARAM_KEY_IP_LIST, z, PARAM_KEY_OP_TYPE, inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_OP_TYPE).toString());
				z++;
			}

			temp.put(PARAM_KEY_MBR_ID, inBag.get(PARAM_KEY_MBR_ID).toString());
			temp.put(PARAM_KEY_MBR_ID_OID, inBag.get(PARAM_KEY_MBR_ID_OID).toString());
			temp.put(PARAM_KEY_TRADEREFNUMBER, inBag.get(PARAM_KEY_TRADEREFNUMBER).toString());
			temp.put(PARAM_KEY_TRADEREGOFFICE, inBag.get(PARAM_KEY_TRADEREGOFFICE).toString());
			temp.put(PARAM_KEY_TRADEREGDATE, inBag.get(PARAM_KEY_TRADEREGDATE).toString());
			temp.put(PARAM_KEY_ADRES_OBJID, inBag.get(PARAM_KEY_ADRES_OBJID).toString());
			temp.put(PARAM_KEY_ADRES_IRTIBAT_ULKE, inBag.get(PARAM_KEY_ADRES_IRTIBAT_ULKE).toString());
			temp.put(PARAM_KEY_ADRES_IRTIBAT_ADRES1, inBag.get(PARAM_KEY_ADRES_IRTIBAT_ADRES1).toString());
			temp.put(PARAM_KEY_ADRES_IRTIBAT_ADRES2, inBag.get(PARAM_KEY_ADRES_IRTIBAT_ADRES2).toString());
			temp.put(PARAM_KEY_ADRES_IRTIBAT_ADRES3, inBag.get(PARAM_KEY_ADRES_IRTIBAT_ADRES3).toString());
			temp.put(PARAM_KEY_ADRES_IRTIBAT_YABANCI_BOLGE, inBag.get(PARAM_KEY_ADRES_IRTIBAT_YABANCI_BOLGE).toString());
			temp.put(PARAM_KEY_ADRES_IRTIBAT_SEMT, inBag.get(PARAM_KEY_ADRES_IRTIBAT_SEMT).toString());
			temp.put(PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU, inBag.get(PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU).toString());
			temp.put(PARAM_KEY_ADRES_IRTIBAT_ILCE, inBag.get(PARAM_KEY_ADRES_IRTIBAT_ILCE).toString());
			temp.put(PARAM_KEY_ADRES_IRTIBAT_IL, inBag.get(PARAM_KEY_ADRES_IRTIBAT_IL).toString());
			temp.put(PARAM_KEY_ADRES_IRTIBAT_TEL_NO, inBag.get(PARAM_KEY_ADRES_IRTIBAT_TEL_NO).toString());
			temp.put(PARAM_KEY_ADRES_IRTIBAT_FAKS_NO, inBag.get(PARAM_KEY_ADRES_IRTIBAT_FAKS_NO).toString());
			temp.put(PARAM_KEY_ADRES_IRTIBAT_WEB, inBag.get(PARAM_KEY_ADRES_IRTIBAT_WEB).toString());
			temp.put(PARAM_KEY_USER, inBag.get(PARAM_KEY_USER).toString());
			temp.put(PARAM_KEY_ADRES_IRTIBAT_YABANCI_IL, inBag.get(PARAM_KEY_ADRES_IRTIBAT_YABANCI_IL).toString());
			temp.put(PARAM_KEY_SEND_MEMBER, inBag.get(PARAM_KEY_DEKONT_GONDERIM_YERI).toString());

			temp.setServiceName(serviceName);
			ServiceExecuter.execute(temp);
			
			createSuccessScreenMessage(outBag, message.getAsString(PARAM_KEY_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}
	 
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TU14_ADD_UPDATE_IP_TABLES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TU14_ADD_UPDATE_IP_TABLES)
	public static CSBag addUpdateIpTables(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String ipAddress    = inBag.get(PARAM_KEY_IP_NUMARASI).toString();
			String tarih        = inBag.get(PARAM_KEY_IP_TARIH).toString();
			String baglantiTuru = inBag.get(PARAM_KEY_IP_BAGLANTI_TURU).toString();
			String mbrClassCode = inBag.get(PARAM_KEY_MBR_CLASS_CODE).toString();
			String mbrTypeCode = inBag.get(PARAM_KEY_MBR_TYPE_CODE).toString();
			
			if ((baglantiTuru.equals(IP_CONNECTION_TYPE_TURIB_RPOD) || baglantiTuru.equals(IP_CONNECTION_TYPE_TURIB_TEST)) && !( mbrClassCode.equals(EKK) || (mbrClassCode.equals(ARACI_KURULUS ) && (mbrTypeCode.equals(ARACI_KURUM) || mbrTypeCode.equals(BANKA) || mbrTypeCode.equals(KATILIM_BANKASI)))))
				throw new KSPException(ErrorConstants.TU037_errorCode, "Bu bağlantı türü için IP girişi yapamazsınız.");
			
			if ((MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toString())).compareTo(MKKDateTimeUtil.parseMKKDateFormattedString(tarih)) > 0)
				ExceptionHandler.throwCSException("Başlangıç/Geçerlilik Tarihi güncel tarihten küçük girilmemelidir.");

			if (!isValidIp(ipAddress))
				ExceptionHandler.throwCSException("Ip adresi 4 Oktet olmalıdır.Herbir oktet ise en fazla 3 rakamdan oluşur ve oktetler arası nokta ile ayrılmalıdır. Örneğin: 12.23.21.32 şeklinde.");

			int size = inBag.getSize(PARAM_KEY_IP_LIST);
	
			if ((size != 0) && !StringUtils.equals(mbrClassCode, KSPConstants.DIGER)) {
				for (int i = 0; i < inBag.getSize(PARAM_KEY_IP_LIST); ++i) {
					boolean isSameConnectionType = StringUtils.equals(baglantiTuru, inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_BAG_TURU).toString());
					boolean isSameIpAdress = StringUtils.equals(ipAddress, inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_IP_NUM).toString());
					if (isSameConnectionType && isSameIpAdress) {
						ExceptionHandler.throwCSException("Aynı ip ve bağlantı türü için kayıt mevcuttur.");
					}
				}
			}

			for (int i = 0; i < size; i++) {
				if (StringUtils.equals(inBag.get(PARAM_KEY_IP_OBJID).toString(), inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_OID).toString())) {
					outBag.put(PARAM_KEY_LIST_IP, i, PARAM_KEY_BAG_TURU, inBag.get(PARAM_KEY_IP_BAGLANTI_TURU).toString());
					outBag.put(PARAM_KEY_LIST_IP, i, PARAM_KEY_IP_NUM, ipAddress);
					outBag.put(PARAM_KEY_LIST_IP, i, PARAM_KEY_TARIH, inBag.get(PARAM_KEY_IP_TARIH).toString());
					outBag.put(PARAM_KEY_LIST_IP, i, PARAM_KEY_OP_TYPE, KSPConstants.OP_TYPE_UPDATE);
				}
				else {
					outBag.put(PARAM_KEY_LIST_IP, i, PARAM_KEY_BAG_TURU, inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_BAG_TURU).toString());
					outBag.put(PARAM_KEY_LIST_IP, i, PARAM_KEY_IP_NUM, inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_IP_NUM).toString());
					outBag.put(PARAM_KEY_LIST_IP, i, PARAM_KEY_TARIH, inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_TARIH).toString());
					outBag.put(PARAM_KEY_LIST_IP, i, PARAM_KEY_OP_TYPE, inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_OP_TYPE).toString());
				}

				outBag.put(PARAM_KEY_LIST_IP, i, PARAM_KEY_OID, inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_OID).toString());
				outBag.put(PARAM_KEY_LIST_IP, i, PARAM_KEY_REF, inBag.get(PARAM_KEY_IP_LIST, i, PARAM_KEY_REF).toString());
			}

			if (StringUtils.isBlank(inBag.get(PARAM_KEY_IP_OBJID).toString())) {
				outBag.put(PARAM_KEY_LIST_IP, size, PARAM_KEY_BAG_TURU, baglantiTuru);
				outBag.put(PARAM_KEY_LIST_IP, size, PARAM_KEY_IP_NUM, ipAddress);
				outBag.put(PARAM_KEY_LIST_IP, size, PARAM_KEY_TARIH, tarih);
				outBag.put(PARAM_KEY_LIST_IP, size, PARAM_KEY_OID, "-");
				outBag.put(PARAM_KEY_LIST_IP, size, PARAM_KEY_OP_TYPE, KSPConstants.OP_TYPE_NEW);
			}

			if (!StringUtils.equals(mbrClassCode, KSPConstants.DIGER)) {
				int mbrIpLimitNumber = Integer.parseInt(CacheUtil.getGeneralParamValue(MemberConstants.GENERAL_PARAM_TU14_MEMBER_IP_LIMIT_NUMBER, "15"));
				if (outBag.getSize(PARAM_KEY_LIST_IP) > mbrIpLimitNumber) {
					ExceptionHandler.throwCSException("Girilebilecek IP bilgisi sayı sınırı aşılmıştır. Kullanılmayan IP’lerinizi silerek yeni ekleme yapabilirsiniz.");
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TU14_GETMBRINFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TU14_GETMBRINFO)
	public static CSBag getList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			Member member = session.get(Member.class, inBag.get(PARAM_KEY_MBR_ID_OID).toString());
			
			outBag.put(PARAM_KEY_TRADEREFNUMBER, member.getTrdRegNo());
			outBag.put(PARAM_KEY_TRADEREGOFFICE, member.getTrdRegOffice());
			outBag.put(PARAM_KEY_TRADEREGDATE, member.getTrdRegDate());
			outBag.put(PARAM_KEY_OP_MEMBER_ID, StringUtils.isNotEmpty(member.getOpMbrIdOid()) ? ((Member) session.get(Member.class, member.getOpMbrIdOid())).getMbrId() : "");
			outBag.put(PARAM_KEY_MBR_CLASS_CODE, member.getMemberClass().getMbrClassCode());
			outBag.put(PARAM_KEY_MBR_TYPE_CODE, member.getMemberType().getMbrTypeCode());

			if (null != member.getSendMember()) {
				Member sendMember = MemberUtil.getMember("", member.getSendMember(), "", "", "", "", "");
				outBag.put(PARAM_KEY_SEND_MEMBER, null != sendMember ? sendMember.getMbrId() : "");
			}
			List<Address> addressList = getAddressesByMbrOid(member.getObjid());

			for (int index = 0; index < addressList.size(); index++) {

				Address address = addressList.get(index);

				outBag.put(PARAM_KEY_ADRES_OBJID, address.getObjid());
				outBag.put(PARAM_KEY_ADDRESS_TABLE, index, PARAM_KEY_ADRES_TUR_AD, getAdresTurAd(address.getAddressType()));
				outBag.put(PARAM_KEY_ADRES_IRTIBAT_ADRES_TURU, address.getAddressType());
				outBag.put(PARAM_KEY_ADRES_IRTIBAT_ULKE, address.getCountryCode());
				outBag.put(PARAM_KEY_ADRES_IRTIBAT_ADRES1, address.getAddress1());
				outBag.put(PARAM_KEY_ADRES_IRTIBAT_ADRES2, address.getAddress2());
				outBag.put(PARAM_KEY_ADRES_IRTIBAT_ADRES3, address.getAddress3());
				outBag.put(PARAM_KEY_ADRES_IRTIBAT_SEMT, address.getDistrict());
				outBag.put(PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU, address.getPostalCode());
				outBag.put(PARAM_KEY_ADRES_IRTIBAT_ILCEKOD, address.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE) ? address.getTownship() : "");

				if (address.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE) && null != address.getCityIdOId() && null != address.getTownship()) {
					outBag.put(PARAM_KEY_ADRES_IRTIBAT_ILCE,
					        address.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE)
					                ? (CacheUtil.getCountyByCityAndCountyCode((CacheHelper.getCacheByOid(address.getCityIdOId(), City.class)).getCityCode(), address.getTownship())).getCountyCode()
					                : "");
				}

				if (address.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE)) {
					outBag.put(PARAM_KEY_ADRES_IRTIBAT_IL, address.getCountryCode().equalsIgnoreCase(KSPConstants.TURKIYE)
							? (CacheHelper.getCacheByOid(address.getCityIdOId(), City.class)).getCityCode() : "");
				}
				else {
					outBag.put(PARAM_KEY_ADRES_IRTIBAT_YABANCI_IL, address.getCityName());
					outBag.put(PARAM_KEY_ADRES_IRTIBAT_BOLGE, address.getState());
				}

				outBag.put(PARAM_KEY_ADRES_IRTIBAT_TEL_NO, address.getTel());
				outBag.put(PARAM_KEY_ADRES_IRTIBAT_FAX_NO, address.getFax());
				outBag.put(PARAM_KEY_ADRES_IRTIBAT_EMAIL1, address.getEmail1());
				outBag.put(PARAM_KEY_ADRES_IRTIBAT_EMAIL2, address.getEmail2());
				outBag.put(PARAM_KEY_ADRES_IRTIBAT_EMAIL3, address.getEmail3());
				outBag.put(PARAM_KEY_ADRES_IRTIBAT_WEB, address.getWebSite());
				Member m = MemberUtil.getMember("", address.getMbrIdOid(), "", "", "", "", "");
				Member sendm = MemberUtil.getMember("", m.getSendMember(), "", "", "", "", "");
				outBag.put(PARAM_KEY_SEND_MEMBER, null != sendm ? sendm.getMbrId() : "");
				outBag.put(PARAM_KEY_OP_MEMBER_ID, StringUtils.isNotEmpty(m.getOpMbrIdOid()) ? ((Member) session.get(Member.class, m.getOpMbrIdOid())).getMbrId() : "");
			}

			SP spAuthContactInf = MemberUtil.getAuthContactInf(member.getObjid(), KSPConstants.OP_STAT_ONAY);
			for (int i = 0; i < spAuthContactInf.getSize(PARAM_KEY_LIST); i++) {
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID, spAuthContactInf.get(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_FIRST_NAME, spAuthContactInf.get(PARAM_KEY_LIST, i, PARAM_KEY_FIRST_NAME).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_SURNAME, spAuthContactInf.get(PARAM_KEY_LIST, i, PARAM_KEY_SURNAME).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_TITLE, spAuthContactInf.get(PARAM_KEY_LIST, i, PARAM_KEY_TITLE).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_TEL, spAuthContactInf.get(PARAM_KEY_LIST, i, PARAM_KEY_TEL).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_EMAIL, spAuthContactInf.get(PARAM_KEY_LIST, i, PARAM_KEY_EMAIL).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_REF, spAuthContactInf.get(PARAM_KEY_LIST, i, PARAM_KEY_REF).toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_COM_TYPE, spAuthContactInf.get(PARAM_KEY_LIST, i, PARAM_KEY_COM_TYPE).toString());
			}

			SP spMbrIpAdresses = MemberUtil.getMbrIpAdresses(member.getObjid(), KSPConstants.OP_STAT_ONAY);
			for (int i = 0; i < spMbrIpAdresses.getSize(PARAM_KEY_LIST); i++) {
				outBag.put(PARAM_KEY_LIST_IP, i, PARAM_KEY_BAG_TURU, spMbrIpAdresses.get(PARAM_KEY_LIST, i, PARAM_KEY_BAG_TURU).toString());
				outBag.put(PARAM_KEY_LIST_IP, i, PARAM_KEY_IP_NUM, spMbrIpAdresses.get(PARAM_KEY_LIST, i, PARAM_KEY_IP_NUM).toString());
				outBag.put(PARAM_KEY_LIST_IP, i, PARAM_KEY_TARIH, spMbrIpAdresses.get(PARAM_KEY_LIST, i, PARAM_KEY_TARIH).toString());
				outBag.put(PARAM_KEY_LIST_IP, i, PARAM_KEY_OID, spMbrIpAdresses.get(PARAM_KEY_LIST, i, PARAM_KEY_OID).toString());
				outBag.put(PARAM_KEY_LIST_IP, i, PARAM_KEY_REF, spMbrIpAdresses.get(PARAM_KEY_LIST, i, PARAM_KEY_REF).toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.GET_TRADE_REGISTRY_OFFICE, messagePurpose = AuroraPurposeEnum.PURPOSE_GET_TRADE_REGISTRY_OFFICE)
	public static CSBag getTicaretSicilMemurluguCombo(CSBag inBag) throws CSException {
		CSBag output = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			Query<TradeRegistryOffice> query = session.createQuery(" select office from TradeRegistryOffice office  ");
			List<TradeRegistryOffice> officeList = query.list();
			for (int i = 0; i < officeList.size(); i++) {
				TradeRegistryOffice registryOffice = officeList.get(i);
				output.put(PARAM_KEY_TRADE_LIST, i, 0, registryOffice.getOfficeCode());
				output.put(PARAM_KEY_TRADE_LIST, i, 1, registryOffice.getOfficeName());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return output;
	}
	
	/**
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	private static void validateInfo(CSBag inBag) throws CSException {

		try {
			String ulke = inBag.get(PARAM_KEY_ADRES_IRTIBAT_ULKE).toString();
			String adres1 = inBag.get(PARAM_KEY_ADRES_IRTIBAT_ADRES1).toString();
			String il = inBag.get(PARAM_KEY_ADRES_IRTIBAT_IL).toString();
			String postaKodu = inBag.get(PARAM_KEY_ADRES_IRTIBAT_POSTA_KODU).toString();
			String tel = inBag.get(PARAM_KEY_ADRES_IRTIBAT_TEL_NO).toString();
			String faks = inBag.get(PARAM_KEY_ADRES_IRTIBAT_FAKS_NO).toString();
			String ticSicilNo = inBag.get(PARAM_KEY_TRADEREFNUMBER).toString();
			String dekontGonderim = inBag.get(PARAM_KEY_DEKONT_GONDERIM_YERI).toString();
			String ticSicMemurlugu = inBag.get(PARAM_KEY_TRADEREGOFFICE).toString();
			String tradeRegistryDate = inBag.get(PARAM_KEY_TRADEREGDATE).toString();

			if (!"".equals(ulke) && "".equals(adres1) && "".equals(il) && "".equals(postaKodu) && "".equals(tel) && "".equals(faks)) {
				ExceptionHandler.throwCSException("Ulke,Adres1,Posta Kodu,Telefon,Faks No alanları zorunludur.");
			}

			if (StringUtils.equals(MemberConstants.TURKIYE, ulke) && (StringUtils.isEmpty(ticSicilNo) || StringUtils.isEmpty(ticSicMemurlugu) || StringUtils.isEmpty(tradeRegistryDate))) {
				ExceptionHandler.throwCSException("Ticaret Sicil Numarası, Ticaret Sicil Memurluğu, Ticaret Sicil Kayıt Tarihi alanları zorunludur.");
			}

			if (StringUtils.equals(MemberConstants.TURKIYE, ulke) && "".equals(ticSicMemurlugu) && "".equals(dekontGonderim) && "".equals(ticSicilNo)) {
				ExceptionHandler.throwCSException("Tic.Sic Memurluğu,Dekont Gonderim Yeri,Tic.Sic.No alanları zorunludur.");
			}
			
			if (MemberUtil.checkTurkishCharacters(inBag.get(PARAM_KEY_MEMBERCODE).toString()))
				ExceptionHandler.throwCSException("Üye kodu Türkçe karakter içermemelidir.");

			String tradeRegDate = inBag.get(PARAM_KEY_TRADEREGDATE).toString();
			if (!tradeRegDate.equals("") && MKKDateTimeUtil.isAfterDate(new MKKDateTime(tradeRegDate), new MKKDateTime(true))) {
				ExceptionHandler.throwCSException("Sicil kayıt tarihi bugünün tarihinden küçük olmalıdır.");
			}
			
			String mbrClassCode = inBag.get(PARAM_KEY_MBR_CLASS_CODE).toString();
			int ipListSize = inBag.getSize(PARAM_KEY_IP_LIST);
			if ((ipListSize == 0)
			        && !StringUtils.equals(mbrClassCode, KSPConstants.DIGER)
			        && !StringUtils.equals(mbrClassCode, KSPConstants.ARACI_KURULUS)
			        && (StringUtils.equals(mbrClassCode, KSPConstants.EKK) || StringUtils.equals(mbrClassCode, KSPConstants.IHRACCI))) {
				ExceptionHandler.throwCSException("IP tablosuna giriş yapılması gerekmektedir.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
	}

	/**
	 * 
	 * @param addressType
	 * @return
	 */
	private static String getAdresTurAd(String addressType) {
		String tur = "";
		if (addressType.equalsIgnoreCase(KSPConstants.ADRES_TURU_EV))
			tur = KSPConstants.ADRES_TURU_EV_AD;
		else if (addressType.equalsIgnoreCase(KSPConstants.ADRES_TURU_IS))
			tur = KSPConstants.ADRES_TURU_IS_AD;
		else if (addressType.equalsIgnoreCase(KSPConstants.ADRES_TURU_DIGER))
			tur = KSPConstants.ADRES_TURU_DIGER_AD;
		return tur;
	}
	
	/**
	 * 
	 * @param ipAddr
	 * @return
	 */
	private static boolean isValidIp(String ipAddr) {
		Pattern ptn = Pattern.compile("^(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})$");
		Matcher mtch = ptn.matcher(ipAddr);
		return mtch.find();
	}

	/**
	 * Üyeye ait adres bilgilerini bulur
	 * 
	 * @param mbrOid üye OID
	 * @return liste halinde üye adres bilgileri
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static List<Address> getAddressesByMbrOid(String mbrOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<Address> query = session.createQuery("select add from Address add where add.mbrIdOid=:mbrOid and add.registryNoOid is null ");
			query.setParameter(QUERY_PARAM_MBR_OID, mbrOid);
			
			return query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}

}