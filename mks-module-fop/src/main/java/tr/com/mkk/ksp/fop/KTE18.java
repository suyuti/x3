package tr.com.mkk.ksp.fop;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MessageChannel;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.MessageChannelModel;
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.ksp.fop.internal.FopUtil;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.fop.orm.FopOrderEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Fop)
public class KTE18 implements KSPConstants {

	/**
	 * FOP_UPDATE_ENTRY_TRANS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.FOP_UPDATE_ENTRY_TRANS)
	public SP processUpdateEntryFopOrder(SP spin) throws KSPException {
		SP spOut = new SP();
		String msgIdOid = "";
		BigDecimal orderIndex = spin.get("ORDER_INDEX").toBigDecimal();

		try {
			Session session = HibernateUtil.getSession();
			
			msgIdOid = spin.getAsString("MESSAGE_OID");
			
			try {
				String foObjid = spin.getAsString("OBJID");
				FopOrder fo    = session.get(FopOrder.class, foObjid);
				
				//Yetki Kontrolü yapılır.
				SP privilage = new SP();
				privilage.put("USER_CODE",   spin.getAsString(FopConstants.MESSAGE_SENDER_USER));
				privilage.put("MSG_TYPE",    spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
				privilage.put("MSG_PURPOSE", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
				privilage.put("MBR_ID",      spin.getAsString(FopConstants.KT_SECURITY_SENDER_MEMBER));

				FopUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

				String ekTanim       = spin.getAsString("EK_TANIM");
				String isin          = spin.getAsString("ISIN");
				BigDecimal adet      = spin.get("ADET").toBigDecimal();
				String gonderenUye   = spin.getAsString("GONDEREN_UYE");
				String gonderenHesap = spin.getAsString("GONDEREN_HESAP");
				String alanUye       = spin.getAsString("ALAN_UYE");
				String alanHesap     = spin.getAsString("ALAN_HESAP");
				String takasTarihi   = spin.getAsString("TAKAS_TARIHI");
				boolean parcali      = spin.get("PARCALI").toBoolean();
				String oncelik       = spin.getAsString("ONCELIK");
				String sdrMemberOid  = null;
				SP sdrMemberSP       = FopUtil.call_ACCOUNT_GET_MEMBER(gonderenUye, "");
				
				if (sdrMemberSP.existsKey("MBR_OID"))
					sdrMemberOid = sdrMemberSP.getAsString("MBR_OID");

				String rcvMemberOid = null;
				
				SP rcvMemberSP = FopUtil.call_ACCOUNT_GET_MEMBER(alanUye, "");
				
				if (rcvMemberSP.existsKey("MBR_OID"))
					rcvMemberOid = rcvMemberSP.getAsString("MBR_OID");

				String addDefCodeOid  = FopUtil.getAddDefOid(ekTanim);
				String senderAccOid   = FopUtil.call_ACCOUNT_GET_MBRID_ACCNO(gonderenUye, gonderenHesap);
				String receiverAccOid = FopUtil.call_ACCOUNT_GET_MBRID_ACCNO(alanUye, alanHesap);
				String intExtFlag     = spin.getAsString("INTEXT_FLAG");
				String isinMicOid     = "";
				
				if (FopUtil.getIsinMicOid(isin, "").existsKey("ISIN_MIC_OID"))
					isinMicOid = FopUtil.getIsinMicOid(isin, "").getAsString("ISIN_MIC_OID");
				else
					throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { "", isin });

				String parcaliInfo = FOP_CONSTANT_NO;
				
				if (parcali)
					parcaliInfo = FOP_CONSTANT_YES;

				String vergiNo        = spin.getAsString("VERGI_NO");
				String alisMaliyeti   = spin.getAsString("ALIS_MALIYETI");
				String vergiOrani     = spin.getAsString("VERGI_ORANI");
				String alisTarihi     = spin.getAsString("ALIS_TARIHI");
				String islemTarihi    = spin.getAsString("ISLEM_TARIHI");
				String yatirimciRef   = spin.getAsString("YATIRIMCI_REF");
				String transferNedeni = spin.getAsString("TRANSFER_NEDENI");

				if (!StringUtils.equals(takasTarihi, fo.getValorDate().toString()) && (StringUtils.equals(intExtFlag, KSPConstants.FOP_INTERNAL_FLAG)
				        && StringUtils.equals(FOP_TYPE_MATCH, spin.getAsString("FOP_TYPE"))
				        || StringUtils.equals(intExtFlag, KSPConstants.FOP_EXTERNAL_FLAG)))
					throw new KSPException(ErrorConstants.KTE31_errorCode, "");
				/**
				 * FOP Ortak Kontrolleri yapılır.
				 */
				KTE10.doFopCommonCheck(spin);

				SP instSP = FopUtil.getExecutedAmountOfInst(fo.getObjid());
				
				if (instSP.existsAndNotEmpty("EXECUTED") && !instSP.getAsString("EXECUTED").equals("NONE"))
					throw new KSPException(ErrorConstants.KTE06_errorCode, "Güncellenmek istenen talimat gerçekleşmemiş olmalıdır.");

				if (fo.getFopType().equals(FOP_TYPE_MATCH)) {
					
					if ((StringUtils.isNotBlank(oncelik) && StringUtils.isBlank(fo.getMemberPriority())) || (StringUtils.isBlank(oncelik) && StringUtils.isNotBlank(fo.getMemberPriority())))
						throw new KSPException(ErrorConstants.KTE07_errorCode, "");
					
					else if (StringUtils.isNotBlank(oncelik) && StringUtils.isNotBlank(fo.getMemberPriority())) {
						if (!oncelik.equals(fo.getMemberPriority()))
							throw new KSPException(ErrorConstants.KTE07_errorCode, "");
					}
				}

				if (!(fo.getFopType().equals(FOP_TYPE_MATCH) || fo.getFopType().equals(FOP_TYPE_UNMATCH)))
					throw new KSPException(ErrorConstants.KTE08_errorCode, "");

				if (!(StringUtils.equals(sdrMemberOid, fo.getSdrMbrIdOid())
				        && (fo.getSdrInvAccOid() != null ? senderAccOid.equals(fo.getSdrInvAccOid()) : true)
				        && StringUtils.equals(rcvMemberOid, fo.getRcvMbrIdOid())
				        && receiverAccOid.equals(fo.getRcvInvAccOid())
				        && isinMicOid.equals(fo.getIsinMicOid())
				        && addDefCodeOid.equals(fo.getAddDefCodeOid())
				        && adet.compareTo(fo.getTransferAmount()) == 0))
					throw new KSPException(ErrorConstants.KTE15_errorCode, "KTE15");
				
				boolean islemTarihiChanged = false;
				
				if (StringUtils.isNotBlank(islemTarihi) && fo.getTradeDate() == null)
					islemTarihiChanged = true;

				else if (StringUtils.isNotBlank(islemTarihi) && fo.getTradeDate() != null) {
					if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(islemTarihi), new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(fo.getTradeDate()))))
						islemTarihiChanged = true;
				}

				else if (StringUtils.isBlank(islemTarihi) && fo.getTradeDate() != null)
					islemTarihiChanged = true;

				boolean alisTarihiChanged = false;

				if (StringUtils.isNotBlank(alisTarihi) && fo.getPurchasingDate() == null)
					alisTarihiChanged = true;

				else if (StringUtils.isNotBlank(alisTarihi) && fo.getPurchasingDate() != null) {
					if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(alisTarihi), new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(fo.getPurchasingDate()))))
						alisTarihiChanged = true;
				}
				
				else if (StringUtils.isBlank(alisTarihi) && fo.getPurchasingDate() != null)
					alisTarihiChanged = true;

				if (     !((fo.getSdrInvRef()      != null ? !yatirimciRef.equals(fo.getSdrInvRef())                        : StringUtils.isNotBlank(yatirimciRef))
						|| (fo.getTransferReason() != null ? !transferNedeni.equals(fo.getTransferReason())                 : StringUtils.isNotBlank(transferNedeni))
						|| (fo.getSdrInvTaxNo()    != null ? !vergiNo.equals(fo.getSdrInvTaxNo())                           : StringUtils.isNotBlank(vergiNo))
						|| (fo.getTaxRate()        != null ? !vergiOrani.equals(fo.getTaxRate().toString())                 : StringUtils.isNotBlank(vergiOrani))
						|| (fo.getPurchasingCost() != null ? !alisMaliyeti.equals(fo.getPurchasingCost().toString())        : StringUtils.isNotBlank(alisMaliyeti))
						|| (fo.getPieceTransfer()  != null ? !parcaliInfo.equals(fo.getPieceTransfer())                     : StringUtils.isNotBlank(parcaliInfo))
						|| (fo.getMemberPriority() != null ? !oncelik.equals(fo.getMemberPriority())                        : StringUtils.isNotBlank(oncelik))
						|| (fo.getSdrInvAccOid()   != null ? !senderAccOid.equals(fo.getSdrInvAccOid())                     : StringUtils.isNotBlank(senderAccOid))
						|| (fo.getValorDate()      != null ? !StringUtils.equals(takasTarihi, fo.getValorDate().toString()) : StringUtils.isNotBlank(takasTarihi))
						|| islemTarihiChanged 
						|| alisTarihiChanged))
					throw new KSPException(ErrorConstants.KTE41_errorCode, "Hiçbir değişiklik yapılmadı");

				if (fo.getFopType().equals(FOP_TYPE_MATCH) && !parcaliInfo.equals(fo.getPieceTransfer()))
					throw new KSPException(ErrorConstants.KTE16_errorCode, "");

				/**
				 * DG durumunda FOP_ORDER_ENTRY yaratılır.
				 */
				FopOrderEntry foe = createFopOrderEntry(spin, fo, msgIdOid, FopConstants.OP_STAT_DG);

				FopUtil.call_NOTIFICATION(spin, orderIndex.toString(), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

				// Yetki kontrolü
				SP privConfirm = new SP();
				privConfirm.put("USER_CODE",   spin.getAsString(FopConstants.MESSAGE_SENDER_USER));
				privConfirm.put("MSG_TYPE",    spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
				privConfirm.put("MSG_PURPOSE", FopConstants.PURPOSE_APPROVE_FOP_TRANSFER);
				privConfirm.put("MBR_ID",      spin.getAsString(FopConstants.KT_SECURITY_SENDER_MEMBER));

				try {
					FopUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privConfirm);
					
					SP orderSP = new SP();
					orderSP.putAll(spin);
					orderSP.put("OBJID",           foe.getObjid());
					orderSP.put("ISLEM_TIPI",      FopConstants.OP_STAT_DG);
					orderSP.put("AUTOM_CONFIRM",   true);
					orderSP.put("FOP_MSG_CHANNEL", FOP_MSG_CHANNEL_SCREEN);
					orderSP.setServiceName(MksServiceEnum.FOP_APPROVE_TRANS);
					
					ServiceExecuter.execute(orderSP);
				}
				catch (KSPException e) {
					if (e.getCode().equals(ErrorConstants.MY04_errorCode) || e.getCode().equals(ErrorConstants.KTE28_errorCode)) {
						MkkLogger.log(MkkLevel.WARN, null, e);
						
						FopUtil.call_NOTIFICATION(spin, spin.existsAndNotBlank("ORDER_INDEX") ? spin.getAsString("ORDER_INDEX") : "0", e.getCode(), e.getMessage());
					}
					else {
						throw e;
					}
				}
			}
			catch (KSPException e) {
				if (spin.existsKey(FopConstants.KT_MSG_CHANNEL)) {
					int channelType = 0;
					
					try {
						if (!spin.getAsString(FopConstants.KT_MSG_CHANNEL).equals(FopConstants.KT_CSV_MSG_CHANNEL))
							channelType = Integer.parseInt(spin.getAsString(FopConstants.KT_MSG_CHANNEL));
					}
					catch (IllegalArgumentException ex) {
						MkkLogger.log(MkkLevel.WARN, "processUpdateEntryFopOrder >> Method failed but ignored: " + ex.getMessage());
					}
					
					MessageChannel channel = null;
					if (0 != channelType)
						channel = new MessageChannelModel().findById(String.valueOf(channelType));
					
					if (spin.getAsString(FopConstants.KT_MSG_CHANNEL).equals(FopConstants.KT_CSV_MSG_CHANNEL) || ((null != channel))) 
						FopUtil.call_NOTIFICATION(spin, spin.getAsString("ORDER_INDEX"), e.getCode(), e.getMessage());
					
				}
				throw e;
			}
			if (spin.existsKey(FopConstants.KT_MSG_CHANNEL)) {
				if (spin.getAsString(FopConstants.KT_MSG_CHANNEL).equals(FopConstants.KT_CSV_MSG_CHANNEL)) {
					String csvRow = spin.getAsString("CSV_ROW");
					FopUtil.createCSVLog(msgIdOid, orderIndex.toString(), csvRow, ErrorConstants._0000_errorCode, false);
				}
			}
		}
		catch (KSPException e) {
			if (spin.existsKey(FopConstants.KT_MSG_CHANNEL))
				if (spin.getAsString(FopConstants.KT_MSG_CHANNEL).equals(FopConstants.KT_CSV_MSG_CHANNEL)) {
					String csvRow = spin.getAsString("CSV_ROW");
					FopUtil.createCSVLog(msgIdOid, orderIndex.toString(), csvRow, e.getCode(), true);
				}
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * FOP_CANCEL_ENTRY_TRANS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.FOP_CANCEL_ENTRY_TRANS)
	public SP processCancelEntryFopOrder(SP spin) throws KSPException {
		SP spOut = new SP();
		
		BigDecimal orderIndex   = spin.get("ORDER_INDEX").toBigDecimal();
		String gonderimAlim     = spin.get("GONDERIM_ALIM").toString();
		String intExtFlag       = spin.get("INTEXT_FLAG").toString();
		boolean flagExternal    = intExtFlag.equals(FOP_EXTERNAL_FLAG);
		boolean islemTipiSeller = gonderimAlim.equals(FOP_MSG_TYPE_SELLER);
		boolean islemTipiBuyer  = gonderimAlim.equals(FOP_MSG_TYPE_BUYER);

		try {
			Session session      = HibernateUtil.getSession();
			String msgIdOid      = spin.getAsString("MESSAGE_OID");
			String foeObjid      = spin.getAsString("OBJID");
			FopOrder fo          = session.get(FopOrder.class, foeObjid);
			String gonderenUye   = spin.getAsString("GONDEREN_UYE");
			String gonderenHesap = spin.getAsString("GONDEREN_HESAP");
			String alanUye       = spin.getAsString("ALAN_UYE");
			String alanHesap     = spin.getAsString("ALAN_HESAP");

			FopOrderEntry checkFoe = FopUtil.getFopOrderEntByRefNo(spin.getAsString("ISLEM_REF"), FopConstants.OP_STAT_IG);

			if (checkFoe != null) 
				throw new KSPException(ErrorConstants.KTE66_errorCode, "İptal edilecek referansa ait iptal giriş durumunda aktif kayıt olmamalıdır.");

			//Yetki Kontrolü yapılır.
			SP privilage = new SP();
			privilage.put("USER_CODE",   spin.getAsString(FopConstants.MESSAGE_SENDER_USER));
			privilage.put("MSG_TYPE",    spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
			privilage.put("MSG_PURPOSE", spin.getAsString(FopConstants.MESSAGE_PURPOSE));
			privilage.put("MBR_ID",      spin.getAsString(FopConstants.KT_SECURITY_SENDER_MEMBER));

			FopUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (!flagExternal || (flagExternal && islemTipiSeller)) { // Gönderen Üye ve hesap geçerlilik kontrolü yapılır.
				SP senderMemberValidSP    = new SP();
				senderMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				senderMemberValidSP.put("MEMBER_ID",       gonderenUye);
				senderMemberValidSP.put("USER_TYPE",       spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
				senderMemberValidSP.put("MSG_TYPE",        spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
				senderMemberValidSP.put("MSG_FUNCTION",    spin.getAsString(FopConstants.MESSAGE_PURPOSE));
				senderMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);

				SP senderMemberValidSPout = ServiceExecuter.execute(senderMemberValidSP);
				
				senderMemberValidSP.putAll(senderMemberValidSPout);

				if (StringUtils.isNotBlank(gonderenHesap) && (flagExternal && islemTipiBuyer)) { // Gönderen hesap geçerlilik kontrolü yapılır.
					SP senderAccountSP = new SP();
					senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
					senderAccountSP.put("MEMBER_ID",       gonderenUye);
					senderAccountSP.put("ACC_NO",          gonderenHesap);
					senderAccountSP.put("USER_TYPE",       spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
					senderAccountSP.put("MSG_TYPE",        spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
					senderAccountSP.put("MSG_FUNCTION",    spin.getAsString(FopConstants.MESSAGE_PURPOSE));
					senderAccountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
					
					SP senderAccountSPout = ServiceExecuter.execute(senderAccountSP);
					
					senderAccountSP.putAll(senderAccountSPout);
				}
			}

			if (!flagExternal || (flagExternal && islemTipiBuyer)) { // Alan Üye ve hesap geçerlilik kontrolü yapılır.
				SP receiverMemberValidSP = new SP();
				receiverMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				receiverMemberValidSP.put("MEMBER_ID",       alanUye);
				receiverMemberValidSP.put("USER_TYPE",       spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
				receiverMemberValidSP.put("MSG_TYPE",        spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
				receiverMemberValidSP.put("MSG_FUNCTION",    spin.getAsString(FopConstants.MESSAGE_PURPOSE));
				receiverMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
				
				SP receiverMemberValidSPout = ServiceExecuter.execute(receiverMemberValidSP);
				
				receiverMemberValidSP.putAll(receiverMemberValidSPout);
				
				if (flagExternal && islemTipiBuyer) {
					SP receiverAccountSP = new SP(); // Alan Hesap Geçerlilik Kontrolü yapılır.
					receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
					receiverAccountSP.put("MEMBER_ID",       alanUye);
					receiverAccountSP.put("ACC_NO",          alanHesap);
					receiverAccountSP.put("USER_TYPE",       spin.getAsString(FopConstants.MESSAGE_SENDER_USER_TYPE));
					receiverAccountSP.put("MSG_TYPE",        spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
					receiverAccountSP.put("MSG_FUNCTION",    spin.getAsString(FopConstants.MESSAGE_PURPOSE));
					receiverAccountSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
					
					SP receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
					
					receiverAccountSP.putAll(receiverAccountSPout);
				}
			}

			if (!(fo.getFopType().equals(FOP_TYPE_MATCH) || fo.getFopType().equals(FOP_TYPE_UNMATCH)))
				throw new KSPException(ErrorConstants.KTE08_errorCode, "");

			/**
			 * iptal edilmek istenen talimatın tamamı gerçekleşmemiş olmalıdır.
			 * Hata Kodu="KTE23"
			 */
			if (!flagExternal && fo.getFopType().equals(FOP_TYPE_MATCH)) {
				SP instSP = FopUtil.getExecutedAmountOfInst(fo.getObjid());
				
				if (instSP.existsAndNotEmpty("EXECUTED")) {
					if (instSP.getAsString("EXECUTED").equals("ALL"))
						throw new KSPException(ErrorConstants.KTE23_errorCode, "İptal edilmek istenen talimatın tamamı gerçekleşmemiş olmalıdır.");
				}
				else
					throw new KSPException("Talimat bulunamadı");
			}

			/**
			 * IG durumunda FOP_ORDER_ENTRY yaratılır.
			 */
			FopOrderEntry foe = createFopOrderEntry(spin, fo, msgIdOid, FopConstants.OP_STAT_IG);

			FopUtil.call_NOTIFICATION(spin, orderIndex.toString(), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			// Mesajı gönderenin mesajı onaylamaya yetkisi varmı ???
			// Mesajı onaylamaya yetkisi varsa onaylamaya devam edilecek..
			SP privConfirm = new SP();
			privConfirm.put("USER_CODE",   spin.getAsString(FopConstants.MESSAGE_SENDER_USER));
			privConfirm.put("MSG_TYPE",    spin.getAsString(FopConstants.MESSAGE_TYPE_CODE));
			privConfirm.put("MSG_PURPOSE", FopConstants.PURPOSE_APPROVE_FOP_TRANSFER);
			privConfirm.put("MBR_ID",      spin.getAsString(FopConstants.KT_SECURITY_SENDER_MEMBER));

			try {
				FopUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privConfirm);
				
				SP orderSP = new SP();
				orderSP.putAll(spin);
				orderSP.put("OBJID",           foe.getObjid());
				orderSP.put("ISLEM_TIPI",      FopConstants.OP_STAT_IG);
				orderSP.put("AUTOM_CONFIRM",   true);
				orderSP.put("FOP_MSG_CHANNEL", FOP_MSG_CHANNEL_SCREEN);
				orderSP.setServiceName(MksServiceEnum.FOP_APPROVE_TRANS);
				
				ServiceExecuter.execute(orderSP);
			}
			catch (KSPException e) {
				if (e.getCode().equals(ErrorConstants.MY04_errorCode) || e.getCode().equals(ErrorConstants.KTE28_errorCode)) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					FopUtil.call_NOTIFICATION(spin, spin.existsAndNotBlank("ORDER_INDEX") ? spin.getAsString("ORDER_INDEX") : "0", e.getCode(), e.getMessage());
				}
				else {
					throw e;
				}
			}

		}
		catch (KSPException e) {
			if (spin.existsKey(FopConstants.KT_MSG_CHANNEL)) {
				int channelType = 0;
				try {
					if (!spin.getAsString(FopConstants.KT_MSG_CHANNEL).equals(FopConstants.KT_CSV_MSG_CHANNEL))
						channelType = Integer.parseInt(spin.getAsString(FopConstants.KT_MSG_CHANNEL));
				}
				catch (IllegalArgumentException ex) {
					MkkLogger.log(MkkLevel.WARN, "processCancelEntryFopOrder >> Method failed but ignored: " + ex.getMessage());
				}
				
				MessageChannel channel = null;
				
				if (0 != channelType)
					channel = new MessageChannelModel().findById(String.valueOf(channelType));
				
				if (spin.getAsString(FopConstants.KT_MSG_CHANNEL).equals(FopConstants.KT_CSV_MSG_CHANNEL) || ((null != channel))) 
					FopUtil.call_NOTIFICATION(spin, spin.getAsString("ORDER_INDEX"), e.getCode(), e.getMessage());

			}
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	public static FopOrderEntry createFopOrderEntry(SP spin, FopOrder fo, String msgIdOid, String opStat) throws KSPException {
		FopOrderEntry foe = new FopOrderEntry();
		try {
			Session session = HibernateUtil.getSession();
			
			int minValorDayCount    = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("FOP_MIN_VALOR_DAY_COUNT", "30").getKeyValue());
			String islemTipi        = spin.getAsString("GONDERIM_ALIM");
			String ekTanim          = spin.getAsString("EK_TANIM");
			String isin             = spin.getAsString("ISIN");
			BigDecimal adet         = spin.get("ADET").toBigDecimal();
			String gonderenUye      = spin.getAsString("GONDEREN_UYE");
			String gonderenHesap    = spin.getAsString("GONDEREN_HESAP");
			String alanUye          = spin.getAsString("ALAN_UYE");
			String alanHesap        = spin.getAsString("ALAN_HESAP");
			String vergiNo          = spin.getAsString("VERGI_NO");
			String alisMaliyeti     = spin.getAsString("ALIS_MALIYETI");
			String vergiOrani       = spin.getAsString("VERGI_ORANI");
			String takasTarihi      = spin.getAsString("TAKAS_TARIHI");
			String alisTarihi       = spin.getAsString("ALIS_TARIHI");
			String islemTarihi      = spin.getAsString("ISLEM_TARIHI");
			boolean parcali         = spin.get("PARCALI").toBoolean();
			String oncelik          = spin.getAsString("ONCELIK");
			String yatirimciRef     = spin.getAsString("YATIRIMCI_REF");
			String transferNedeni   = spin.getAsString("TRANSFER_NEDENI");
			String msgChannel       = spin.getAsString("FOP_MSG_CHANNEL");
			String takasYeri        = spin.getAsString("TAKAS_YERI");
			String fop95P           = spin.getAsString("FOP_95P");
			String fop97A           = spin.getAsString("FOP_97A");
			String gonderimAlim     = spin.get("GONDERIM_ALIM").toString();
			String intExtFlag       = spin.get("INTEXT_FLAG").toString();
			boolean flagExternal    = intExtFlag.equals(FOP_EXTERNAL_FLAG);
			boolean islemTipiSeller = gonderimAlim.equals(FOP_MSG_TYPE_SELLER);
			boolean islemTipiBuyer  = gonderimAlim.equals(FOP_MSG_TYPE_BUYER);
			String fopExtMbrId      = islemTipiSeller ? alanUye : gonderenUye;
			String fopExtSubMbrId   = islemTipiSeller ? gonderenUye : alanUye;
			String serbSubAccOid    = FopUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");
			String addDefCodeOid    = FopUtil.getAddDefOid(ekTanim);
			String gonderenUyeOid   = null;

			SP gonderenUyeSP = FopUtil.call_ACCOUNT_GET_MEMBER(gonderenUye, "");

			if (gonderenUyeSP.existsKey("MBR_OID"))
				gonderenUyeOid = gonderenUyeSP.getAsString("MBR_OID");

			String sdrMemberOid = (flagExternal && islemTipiBuyer) ? "" : gonderenUyeOid;
			String alanUyeOid   = null;
			SP alanUyeSP        = FopUtil.call_ACCOUNT_GET_MEMBER(alanUye, "");
			
			if (alanUyeSP.existsKey("MBR_OID"))
				alanUyeOid = alanUyeSP.getAsString("MBR_OID");

			String rcvMemberOid   = (flagExternal && islemTipiSeller) ? "" : alanUyeOid;
			String senderAccOid   = (flagExternal && islemTipiBuyer)  ? "" : FopUtil.call_ACCOUNT_GET_MBRID_ACCNO(gonderenUye, gonderenHesap);
			String receiverAccOid = (flagExternal && islemTipiSeller) ? "" : FopUtil.call_ACCOUNT_GET_MBRID_ACCNO(alanUye, alanHesap);

			String isinMicOid = "";
			
			if (FopUtil.getIsinMicOid(isin, "").existsKey("ISIN_MIC_OID"))
				isinMicOid = FopUtil.getIsinMicOid(isin, "").getAsString("ISIN_MIC_OID");
			else
				throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { "", isin });

			foe.setAddDefCodeOid(addDefCodeOid);
			foe.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());
			foe.setFopMsgType(islemTipi);
			foe.setIsinMicOid(isinMicOid);
			
			if (StringUtils.isNotBlank(takasTarihi)) {
				MKKDateTime expiryDate = MKKDateTimeUtil.addDays(new MKKDateTime(takasTarihi), minValorDayCount);
				foe.setLatestExpiryDate(MKKDateTimeUtil.parseMKKDateFormattedString(expiryDate.toString()));
			}
			
			foe.setMemberPriority(oncelik);
			foe.setMsgChannel(spin.getAsString("MSG_CHANNEL"));
			foe.setMsgIdOid(msgIdOid);
			foe.setOpStat(opStat);
			foe.setOrderSeqNo(spin.getAsString("ORDER_INDEX"));
			
			if (parcali)
				foe.setPieceTransfer(FOP_CONSTANT_YES);
			else
				foe.setPieceTransfer(FOP_CONSTANT_NO);
			
			if (StringUtils.isNotBlank(alisMaliyeti))
				foe.setPurchasingCost(new BigDecimal(alisMaliyeti));
			
			if (StringUtils.isNotBlank(alisTarihi))
				foe.setPurchasingDate(MKKDateTimeUtil.parseMKKDateFormattedString(alisTarihi));
			
			foe.setRcvInvAccOid(receiverAccOid);
			foe.setRcvInvSubAccOid(serbSubAccOid);
			foe.setRcvMbrIdOid(rcvMemberOid);
			foe.setSdrInvAccOid(senderAccOid);
			foe.setSdrInvRef(yatirimciRef);
			foe.setSdrInvSubAccOid(serbSubAccOid);
			foe.setSdrInvTaxNo(vergiNo);
			foe.setSdrMbrIdOid(sdrMemberOid);
			
			if (StringUtils.isNotBlank(takasTarihi))
				foe.setValorDate(MKKDateTimeUtil.parseMKKDateFormattedString(takasTarihi));
			
			if (StringUtils.isNotBlank(vergiOrani))
				foe.setTaxRate(new BigDecimal(vergiOrani));
			
			if (StringUtils.isNotBlank(islemTarihi))
				foe.setTradeDate(MKKDateTimeUtil.parseMKKDateFormattedString(islemTarihi));
			foe.setTransferAmount(adet);
			foe.setTransferReason(transferNedeni);
			foe.setFopMsgRef(fo.getFopMsgRef());
			foe.setMsgChannel(msgChannel);

			if (flagExternal) {
				foe.setAccExtIdOid(FopUtil.getFopExtAccForExtMember(fopExtMbrId).getObjid());
				foe.setSubAccExtCodeOid(FopUtil.getFopExtSubAccForExtMember(fopExtSubMbrId).getObjid());
				foe.setPlaceOfSettlExt(takasYeri);
				foe.setFop95P(fop95P);
				foe.setFop97A(fop97A);
				foe.setIntExtFlag(FOP_EXTERNAL_FLAG);
			}
			else
				foe.setIntExtFlag(FOP_INTERNAL_FLAG);

			foe.setFopOrder(fo);
			
			session.save(foe);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return foe;
	}

}