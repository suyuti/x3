package tr.com.mkk.ksp.trade;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.transfer.orm.MarketTransfer;

@Component(name = MksComponent.Transfer)
public class HTR22 extends TradeConstants {

	@MksService(serviceName = MksServiceEnum.ADD_MARKET_TRANSFER)
	public SP addMarketTransfer(SP spIn) throws KSPException {

		Session session = null;
		String orderIndex = "1";
		try {
			session = HibernateUtil.getSession();
			String mbrId = spIn.getAsString("MBR_ID");
			String accNo = spIn.getAsString("ACC_NO");
			String isin = spIn.getAsString("ISIN");
			String opType = spIn.getAsString("OP_TYPE");
			BigDecimal amount = spIn.get("AMOUNT").toBigDecimal();

			String msgIdOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String senderType = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE);
			String messageType = spIn.getAsString(KSPConstants.MESSAGE_PARAM_TYPE);
			String purpose = spIn.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);

			/**
			 * OR44 - Gönderen Aracı kurum Üye Geçerlilik kontrolü yapılır.
			 */
			SP memberSP = TradeUtil.call_ACCOUNT_VALIDATE_MEMBER(mbrId, senderType, messageType, purpose, KSPConstants.SENDER, "");
			String mbrIdOid = memberSP.getAsString("MBR_OID");

			/**
			 * Y001 : Gönderen yatırımcı hesap no üye koduna ait olmalıdır.
			 */
			String accIdOid = "";
			try {
				accIdOid = TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, accNo).getAsString("ACC_OID");
			}
			catch (Exception ex) {
				throw new KSPException(ErrorConstants.Y001_errorCode, "Gönderen yatırımcı hesap no üye koduna ait olmalıdır");
			}

			/**
			 * OR40 - ISIN-MIC Geçerlilik kontrolü yapılır.
			 */
			String isinMicOid = TradeUtil.call_SECURITIES_VALIDATE_ISIN_MIC(isin, KSPConstants.MICS_XIST, senderType, messageType, purpose).getAsString("ISIN_MIC_OID");

			/**
			 * U103 : Üyenin tipi aracı kurum olmalıdır.
			 */
			if (!StringUtils.equals(KSPConstants.ARACI_KURUM, memberSP.getAsString("MBR_TYPE_CODE")))
				throw new KSPException(ErrorConstants.U103_errorCode, "Üyenin tipi aracı kurum olmalıdır.");

			/**
			 * U104 : Piyasalar arası aktarım bildirim son saati aşılmıştır, bildirim yapılamaz.
			 */
			String lastExecutionTime = CacheUtil.getGeneralParamByKeyCode("MARKET_TRANSFER_LAST_EXECUTION_TIME", KSPConstants.DEFAULT_INST_END_TIME).getKeyValue();
			MKKDateTime now = new MKKDateTime(false);
			if (MKKDateTimeUtil.isAfterTime(now, new MKKDateTime(lastExecutionTime)))
				throw new KSPException(ErrorConstants.U104_errorCode, "Piyasalar arası aktarım bildirim son saati aşılmıştır, bildirim yapılamaz. ");

			/**
			 * U105: Hesap numarası, (22 hesap sınıflı) aracı kurum hata portföyü hesabı veya havuz hesabına ait olmamalıdır.
			 */
			SP accSP = TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, accNo);

			if (StringUtils.equals(KSPConstants.AK_HATA_PORTFOY_HESABI, accSP.getAsString("ACC_CLASS"))
					|| StringUtils.equals(KSPConstants.HESAP_SINIFI_HAVUZ_HESABIDIR, accSP.getAsString("ACC_CLASS_IS_POOL"))) {

				throw new KSPException(ErrorConstants.U105_errorCode, "Hesap numarası, (22 hesap sınıflı) aracı kurum hata portföyü hesabı veya havuz hesabına ait olmamalıdır.");
			}

			MarketTransfer mt = new MarketTransfer();
			mt.setAccOid(accIdOid);
			mt.setAmount(amount);
			mt.setIsinOid(TradeUtil.getIsinOid(isin));
			mt.setMbrIdOid(mbrIdOid);
			mt.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			mt.setOpStat(OP_STAT_ONAY);
			mt.setOpType(spIn.getAsString("OP_TYPE"));
			mt.setValorDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
			session.save(mt);

			String today = new MKKDateTime(true).toDateString();
			if (StringUtils.equals(OP_TYPE_REPO_BORC_KAPATMA, opType)) {
				String tvsOid = TradeUtil.getMemberOid(KSPConstants.TAKASBANK_CODE);

				String aktahOid = TradeUtil.getAccountOidByClassAndMbrOid(mbrIdOid, KSPConstants.AK_TAKAS_HAVUZ_HESABI);
				String rptahOid = TradeUtil.getAccountOidByClassAndMbrOid(mbrIdOid, KSPConstants.REPO_AK_TAKAS_HAVUZ_HESABI);
				String serbOid = TradeUtil.getSubAccOid(KSPConstants.SERBEST);
				String mblkOid = TradeUtil.getSubAccOid(KSPConstants.MAHSUP_BLOKE_ALT_HESABI);
				String othOid = TradeUtil.getAccountOidByClassAndMbrOid(tvsOid, KSPConstants.TAKASBANK_OZEL_SEKTOR_TAHVILI_TAKAS_HAVUZU);

				Instruction rpsacInst = TradeUtil.findInstruction(today, mbrIdOid, isinMicOid, KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI, accIdOid, FROM_FLAG, "");
				Instruction trbrkInst = TradeUtil.findInstruction(today, mbrIdOid, isinMicOid, KSPConstants.REPO_ARACI_KURUM_TAKASBANK_BORCLU, rptahOid, FROM_FLAG, "");
				Instruction ybalcInst = TradeUtil.findInstruction(today, mbrIdOid, isinMicOid, KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI, accIdOid, TO_FLAG, "");

				if (null != TradeUtil.findInstruction(today, mbrIdOid, isinMicOid, KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI, accIdOid, TO_FLAG, KSPConstants.BAKIYE_BEKLEYEN)
						|| null != TradeUtil.findInstruction(today, mbrIdOid, isinMicOid, KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI, accIdOid, TO_FLAG, KSPConstants.BEKLEYEN)) {
					throw new KSPException(ErrorConstants.U107_errorCode,
							"Sistemde aktif piyasalar arası aktarım tanımı bulunmaktadır, bu tanıma ait talimatlar gerçekleşmeden yeni bir tanım girilemez");
				}

				if (null == rpsacInst || null == trbrkInst || null == ybalcInst)
					throw new KSPException(ErrorConstants.B097_errorCode, "İptal edilecek talimat bulunamadı.");

				if (amount.compareTo(rpsacInst.getRemainder()) > 0)
					throw new KSPException(ErrorConstants.B091_errorCode, "Talep edilen adet, repo borç talimat adedinden büyük olmamalıdır.");

				if (amount.compareTo(trbrkInst.getRemainder()) > 0)
					throw new KSPException(ErrorConstants.B091_errorCode, "Talep edilen adet, repo borç talimat adedinden büyük olmamalıdır.");

				if (amount.compareTo(ybalcInst.getRemainder()) > 0)
					throw new KSPException(ErrorConstants.B092_errorCode, "Talep edilen adet, hisse alacak talimat adedinden büyük olmamalıdır.");

				if (amount.compareTo(TradeUtil.getTotalNetAmount(mbrIdOid, isinMicOid, KSPConstants.ALACAK, KSPConstants.SETTLEMENT_TYPE_NET)) > 0)
					throw new KSPException(ErrorConstants.B093_errorCode, "Talep edilen adet, üye bazında hisse alacak adedinden büyük olmamalıdır.");

				TradeUtil.createInstruction(
						today,
						mbrIdOid,
						mbrIdOid,
						aktahOid,
						accIdOid,
						serbOid,
						mblkOid,
						isinMicOid,
						ybalcInst.getAddDefCodeOid(),
						amount,
						KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI,
						msgIdOid,
						orderIndex,
						KSPConstants.BEKLEYEN,
						new BigDecimal(KSPConstants.TALIMAT_ONCELIK_BES),
						KSPConstants.EVET);

				TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(ybalcInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);

				if ((ybalcInst.getRemainder().subtract(amount)).compareTo(new BigDecimal(0)) > 0) {
					TradeUtil.createInstruction(
							ybalcInst.getVlEndDate(),
							ybalcInst.getMemberByFromMbrIdOid(),
							ybalcInst.getMemberByToMbrIdOid(),
							ybalcInst.getAccountByFromCsdAccIdOid(),
							ybalcInst.getAccountByToCsdAccIdOid(),
							ybalcInst.getSubAccountByFromSubAccCodeOid(),
							ybalcInst.getSubAccountByToSubAccCodeOid(),
							ybalcInst.getIsinsMicOid(),
							ybalcInst.getAddDefCodeOid(),
							ybalcInst.getRemainder().subtract(amount),
							KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI,
							msgIdOid,
							orderIndex,
							KSPConstants.BEKLEYEN,
							ybalcInst.getPriority(),
							KSPConstants.EVET);
				}

				TradeUtil.createInstruction(
						today,
						mbrIdOid,
						tvsOid,
						accIdOid,
						othOid,
						mblkOid,
						serbOid,
						isinMicOid,
						ybalcInst.getAddDefCodeOid(),
						amount,
						KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI,
						msgIdOid,
						orderIndex,
						KSPConstants.BEKLEYEN,
						new BigDecimal(KSPConstants.TALIMAT_ONCELIK_DORT),
						KSPConstants.EVET);

				TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(trbrkInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);

				if ((trbrkInst.getRemainder().subtract(amount)).compareTo(new BigDecimal(0)) > 0) {
					TradeUtil.createInstruction(
							trbrkInst.getVlEndDate(),
							trbrkInst.getMemberByFromMbrIdOid(),
							trbrkInst.getMemberByToMbrIdOid(),
							trbrkInst.getAccountByFromCsdAccIdOid(),
							trbrkInst.getAccountByToCsdAccIdOid(),
							trbrkInst.getSubAccountByFromSubAccCodeOid(),
							trbrkInst.getSubAccountByToSubAccCodeOid(),
							trbrkInst.getIsinsMicOid(),
							trbrkInst.getAddDefCodeOid(),
							trbrkInst.getRemainder().subtract(amount),
							KSPConstants.REPO_ARACI_KURUM_TAKASBANK_BORCLU,
							msgIdOid,
							orderIndex,
							KSPConstants.BEKLEYEN,
							trbrkInst.getPriority(),
							KSPConstants.EVET);
				}

				TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(rpsacInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);

				if ((rpsacInst.getRemainder().subtract(amount)).compareTo(new BigDecimal(0)) > 0) {
					TradeUtil.createInstruction(
							rpsacInst.getVlEndDate(),
							rpsacInst.getMemberByFromMbrIdOid(),
							rpsacInst.getMemberByToMbrIdOid(),
							rpsacInst.getAccountByFromCsdAccIdOid(),
							rpsacInst.getAccountByToCsdAccIdOid(),
							rpsacInst.getSubAccountByFromSubAccCodeOid(),
							rpsacInst.getSubAccountByToSubAccCodeOid(),
							rpsacInst.getIsinsMicOid(),
							rpsacInst.getAddDefCodeOid(),
							rpsacInst.getRemainder().subtract(amount),
							KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI,
							msgIdOid,
							orderIndex,
							KSPConstants.BEKLEYEN,
							rpsacInst.getPriority(),
							KSPConstants.EVET);
				}

				TradeUtil.makeSuccessNotification(spIn, "1", true);
			}
			else if (StringUtils.equals(OP_TYPE_TAKAS_BORC_KAPATMA, opType)) {
				String tvsOid = TradeUtil.getMemberOid(KSPConstants.TAKASBANK_CODE);
				String rptahOid = TradeUtil.getAccountOidByClassAndMbrOid(mbrIdOid, KSPConstants.REPO_AK_TAKAS_HAVUZ_HESABI);
				String serbOid = TradeUtil.getSubAccOid(KSPConstants.SERBEST);
				String mblkOid = TradeUtil.getSubAccOid(KSPConstants.MAHSUP_BLOKE_ALT_HESABI);
				String aktahOid = TradeUtil.getAccountOidByClassAndMbrOid(mbrIdOid, KSPConstants.AK_TAKAS_HAVUZ_HESABI);
				String tbtahOid = TradeUtil.getAccountOidByClassAndMbrOid(tvsOid, KSPConstants.TAKASBANK_TAKAS_HAVUZ_HESABI);

				Instruction rpalcInst = TradeUtil.findInstruction(today, mbrIdOid, isinMicOid, KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI, accIdOid, TO_FLAG, "");
				Instruction ybsacInst = TradeUtil.findInstruction(today, mbrIdOid, isinMicOid, KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI, accIdOid, FROM_FLAG, "");
				Instruction tbrckInst = TradeUtil.findInstruction(today, mbrIdOid, isinMicOid, KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU, aktahOid, FROM_FLAG, "");

				if (null != TradeUtil.findInstruction(today, mbrIdOid, isinMicOid, KSPConstants.MAHSUP_AKTARIM_TALIMATI, accIdOid, TO_FLAG, KSPConstants.BAKIYE_BEKLEYEN)
						|| null != TradeUtil.findInstruction(today, mbrIdOid, isinMicOid, KSPConstants.MAHSUP_AKTARIM_TALIMATI, accIdOid, TO_FLAG, KSPConstants.BEKLEYEN)) {
					throw new KSPException(ErrorConstants.U107_errorCode,
							"Sistemde aktif piyasalar arası aktarım tanımı bulunmaktadır, bu tanıma ait talimatlar gerçekleşmeden yeni bir tanım girilemez");
				}

				if (null == rpalcInst || null == ybsacInst || null == tbrckInst)
					throw new KSPException(ErrorConstants.B097_errorCode, "İptal edilecek talimat bulunamadı.");

				if (amount.compareTo(rpalcInst.getRemainder()) > 0) {
					throw new KSPException(ErrorConstants.B094_errorCode, "Talep edilen adet, repo alacak talimat adedinden büyük olmamalıdır.");
				}

				if (amount.compareTo(ybsacInst.getRemainder()) > 0) {
					throw new KSPException(ErrorConstants.B095_errorCode, "Talep edilen adet, hisse borç talimat adedinden büyük olmamalıdır.");
				}

				if (amount.compareTo(tbrckInst.getRemainder()) > 0) {
					throw new KSPException(ErrorConstants.B095_errorCode, "Talep edilen adet, hisse borç talimat adedinden büyük olmamalıdır.");
				}

				if (amount.compareTo(TradeUtil.getTotalNetAmount(mbrIdOid, isinMicOid, KSPConstants.ALACAK, KSPConstants.SETTLEMENT_TYPE_REPO)) > 0)
					throw new KSPException(ErrorConstants.B096_errorCode, "Talep edilen adet, üye bazında hisse repo alacak adedinden büyük olmamalıdır.");

				TradeUtil.createInstruction(
						today,
						mbrIdOid,
						mbrIdOid,
						rptahOid,
						accIdOid,
						serbOid,
						mblkOid,
						isinMicOid,
						rpalcInst.getAddDefCodeOid(),
						amount,
						KSPConstants.MAHSUP_AKTARIM_TALIMATI,
						msgIdOid,
						orderIndex,
						KSPConstants.BEKLEYEN,
						new BigDecimal(KSPConstants.TALIMAT_ONCELIK_BES),
						KSPConstants.EVET);

				TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(rpalcInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);

				if ((rpalcInst.getRemainder().subtract(amount)).compareTo(new BigDecimal(0)) > 0) {
					TradeUtil.createInstruction(
							rpalcInst.getVlEndDate(),
							rpalcInst.getMemberByFromMbrIdOid(),
							rpalcInst.getMemberByToMbrIdOid(),
							rpalcInst.getAccountByFromCsdAccIdOid(),
							rpalcInst.getAccountByToCsdAccIdOid(),
							rpalcInst.getSubAccountByFromSubAccCodeOid(),
							rpalcInst.getSubAccountByToSubAccCodeOid(),
							rpalcInst.getIsinsMicOid(),
							rpalcInst.getAddDefCodeOid(),
							rpalcInst.getRemainder().subtract(amount),
							KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI,
							msgIdOid,
							orderIndex,
							KSPConstants.BEKLEYEN,
							rpalcInst.getPriority(),
							KSPConstants.EVET);
				}

				TradeUtil.createInstruction(
						today,
						mbrIdOid,
						mbrIdOid,
						accIdOid,
						aktahOid,
						mblkOid,
						mblkOid,
						isinMicOid,
						rpalcInst.getAddDefCodeOid(),
						amount,
						KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI,
						msgIdOid,
						orderIndex,
						KSPConstants.BEKLEYEN,
						new BigDecimal(KSPConstants.TALIMAT_ONCELIK_BES),
						KSPConstants.EVET);

				TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(ybsacInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);

				if ((ybsacInst.getRemainder().subtract(amount)).compareTo(new BigDecimal(0)) > 0) {
					TradeUtil.createInstruction(
							ybsacInst.getVlEndDate(),
							ybsacInst.getMemberByFromMbrIdOid(),
							ybsacInst.getMemberByToMbrIdOid(),
							ybsacInst.getAccountByFromCsdAccIdOid(),
							ybsacInst.getAccountByToCsdAccIdOid(),
							ybsacInst.getSubAccountByFromSubAccCodeOid(),
							ybsacInst.getSubAccountByToSubAccCodeOid(),
							ybsacInst.getIsinsMicOid(),
							ybsacInst.getAddDefCodeOid(),
							ybsacInst.getRemainder().subtract(amount),
							KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI,
							msgIdOid,
							orderIndex,
							KSPConstants.BEKLEYEN,
							ybsacInst.getPriority(),
							KSPConstants.EVET);
				}

				TradeUtil.createInstruction(
						today,
						mbrIdOid,
						tvsOid,
						aktahOid,
						tbtahOid,
						mblkOid,
						serbOid,
						isinMicOid,
						rpalcInst.getAddDefCodeOid(),
						amount,
						KSPConstants.REPO_ARACI_KURUM_MAHSUP_BORC_KAPATMA,
						msgIdOid,
						orderIndex,
						KSPConstants.BEKLEYEN,
						new BigDecimal(KSPConstants.TALIMAT_ONCELIK_DORT),
						KSPConstants.EVET);

				TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(tbrckInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);

				if ((tbrckInst.getRemainder().subtract(amount)).compareTo(new BigDecimal(0)) > 0) {
					TradeUtil.createInstruction(
							tbrckInst.getVlEndDate(),
							tbrckInst.getMemberByFromMbrIdOid(),
							tbrckInst.getMemberByToMbrIdOid(),
							tbrckInst.getAccountByFromCsdAccIdOid(),
							tbrckInst.getAccountByToCsdAccIdOid(),
							tbrckInst.getSubAccountByFromSubAccCodeOid(),
							tbrckInst.getSubAccountByToSubAccCodeOid(),
							tbrckInst.getIsinsMicOid(),
							tbrckInst.getAddDefCodeOid(),
							tbrckInst.getRemainder().subtract(amount),
							KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU,
							msgIdOid,
							orderIndex,
							KSPConstants.BEKLEYEN,
							tbrckInst.getPriority(),
							KSPConstants.EVET);
				}

				TradeUtil.makeSuccessNotification(spIn, "1", true);
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.CANCEL_MARKET_TRANSFER)
	public SP cancelMarketTransfer(SP spIn) throws KSPException {
		Session session = null;
		String orderIndex = "1";
		BigDecimal remainder = new BigDecimal(0);
		try {
			session = HibernateUtil.getSession();
			String objid = spIn.getAsString("OBJID");
			String opType = spIn.getAsString("OP_TYPE");
			String msgIdOid = spIn.getAsString("MESSAGE_OID");
			String mbrId = spIn.getAsString("MBR_ID");
			String rptahOid = TradeUtil.getAccountOidByClassAndMbrOid(TradeUtil.getMemberOid(mbrId), KSPConstants.REPO_AK_TAKAS_HAVUZ_HESABI);
			String serbOid = TradeUtil.getSubAccOid(KSPConstants.SERBEST);
			String tavbOid = TradeUtil.getSubAccOid(KSPConstants.TAV);

			MarketTransfer mt = session.get(MarketTransfer.class, objid);

			if (StringUtils.equals(OP_TYPE_REPO_BORC_KAPATMA, opType)) {
				String mhalcObjid = TradeUtil.findInstructionByMsgOidAndSeqNo(mt.getMsgIdOid(), orderIndex, KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI, KSPConstants.BAKIYE_BEKLEYEN);
				String ybalcObjid = TradeUtil.findInstructionByMsgOidAndSeqNo(mt.getMsgIdOid(), orderIndex, KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI, KSPConstants.BAKIYE_BEKLEYEN);
				String mhbhrObjid = TradeUtil.findInstructionByMsgOidAndSeqNo(mt.getMsgIdOid(), orderIndex, KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI, KSPConstants.BAKIYE_BEKLEYEN);
				String trbrkObjid = TradeUtil.findInstructionByMsgOidAndSeqNo(mt.getMsgIdOid(), orderIndex, KSPConstants.REPO_ARACI_KURUM_TAKASBANK_BORCLU, KSPConstants.BAKIYE_BEKLEYEN);

				if (StringUtils.isBlank(mhalcObjid) || StringUtils.isBlank(mhbhrObjid))
					throw new KSPException(ErrorConstants.B097_errorCode, "Talimat bulunamadı.");

				Instruction mhalcInst = session.get(Instruction.class, mhalcObjid);
				Instruction mhbhrInst = session.get(Instruction.class, mhbhrObjid);
				Instruction ybalcInst = null;
				Instruction trbrkInst = null;

				if (StringUtils.isNotBlank(ybalcObjid))
					ybalcInst = session.get(Instruction.class, ybalcObjid);

				if (StringUtils.isNotBlank(trbrkObjid))
					trbrkInst = session.get(Instruction.class, trbrkObjid);

				remainder = mhalcInst.getRemainder();

				if (mhalcInst.getRemainder().compareTo(mhbhrInst.getRemainder()) != 0)
					throw new KSPException(ErrorConstants.U106_errorCode, "Piyasalar arası aktarım talimatları kalan adetleri tutarsız, iptal gerçekleştirilemedi");

				BigDecimal totalYbalcAmount = mhalcInst.getRemainder();
				if (null != ybalcInst) {
					totalYbalcAmount = mhalcInst.getRemainder().add(ybalcInst.getRemainder());
					TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(ybalcInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);
				}

				TradeUtil.createInstruction(
						mhalcInst.getVlEndDate(),
						mhalcInst.getMemberByFromMbrIdOid(),
						mhalcInst.getMemberByToMbrIdOid(),
						mhalcInst.getAccountByFromCsdAccIdOid(),
						mhalcInst.getAccountByToCsdAccIdOid(),
						mhalcInst.getSubAccountByFromSubAccCodeOid(),
						serbOid,
						mhalcInst.getIsinsMicOid(),
						mhalcInst.getAddDefCodeOid(),
						totalYbalcAmount,
						KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI,
						msgIdOid,
						orderIndex,
						KSPConstants.BEKLEYEN,
						mhalcInst.getPriority(),
						KSPConstants.EVET);

				TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(mhalcInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);

				BigDecimal totalTrbrkAmount = mhbhrInst.getRemainder();
				if (null != trbrkInst) {
					totalTrbrkAmount = mhbhrInst.getRemainder().add(trbrkInst.getRemainder());
					TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(trbrkInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);
				}

				TradeUtil.createInstruction(
						mhbhrInst.getVlEndDate(),
						mhbhrInst.getMemberByFromMbrIdOid(),
						mhbhrInst.getMemberByToMbrIdOid(),
						rptahOid,
						mhbhrInst.getAccountByToCsdAccIdOid(),
						serbOid,
						mhbhrInst.getSubAccountByToSubAccCodeOid(),
						mhbhrInst.getIsinsMicOid(),
						mhbhrInst.getAddDefCodeOid(),
						totalTrbrkAmount,
						KSPConstants.REPO_ARACI_KURUM_TAKASBANK_BORCLU,
						msgIdOid,
						orderIndex,
						KSPConstants.BEKLEYEN,
						mhbhrInst.getPriority(),
						KSPConstants.EVET);

				TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(mhbhrInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);

				String rpsacObjid = TradeUtil.findInstructionByMsgOidAndSeqNo(mt.getMsgIdOid(), orderIndex, KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI, KSPConstants.BAKIYE_BEKLEYEN);

				BigDecimal totalRpsacAmount = mhbhrInst.getRemainder();
				if (StringUtils.isNotBlank(rpsacObjid)) {
					Instruction rpsacInst = session.get(Instruction.class, rpsacObjid);
					totalRpsacAmount = rpsacInst.getRemainder().add(mhbhrInst.getRemainder());
					TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(rpsacInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);
				}

				TradeUtil.createInstruction(
						mhbhrInst.getVlEndDate(),
						mhbhrInst.getMemberByFromMbrIdOid(),
						mhbhrInst.getMemberByFromMbrIdOid(),
						mhbhrInst.getAccountByFromCsdAccIdOid(),
						rptahOid,
						serbOid,
						serbOid,
						mhbhrInst.getIsinsMicOid(),
						mhbhrInst.getAddDefCodeOid(),
						totalRpsacAmount,
						KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI,
						msgIdOid,
						orderIndex,
						KSPConstants.BEKLEYEN,
						mhbhrInst.getPriority(),
						KSPConstants.EVET);
			}
			else if (StringUtils.equals(OP_TYPE_TAKAS_BORC_KAPATMA, opType)) {
				String mhaktObjid = TradeUtil.findInstructionByMsgOidAndSeqNo(mt.getMsgIdOid(), orderIndex, KSPConstants.MAHSUP_AKTARIM_TALIMATI, KSPConstants.BAKIYE_BEKLEYEN);
				String rpalcObjid = TradeUtil.findInstructionByMsgOidAndSeqNo(mt.getMsgIdOid(), orderIndex, KSPConstants.HISSE_TERCIHLI_REPO_ALACAK_AKTARIMI, KSPConstants.BAKIYE_BEKLEYEN);
				String mhsacObjid = TradeUtil.findInstructionByMsgOidAndSeqNo(mt.getMsgIdOid(), orderIndex, KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI, KSPConstants.BAKIYE_BEKLEYEN);
				String ybsacObjid = TradeUtil.findInstructionByMsgOidAndSeqNo(mt.getMsgIdOid(), orderIndex, KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI, KSPConstants.BAKIYE_BEKLEYEN);
				String tbrckObjid = TradeUtil.findInstructionByMsgOidAndSeqNo(mt.getMsgIdOid(), orderIndex, KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU, KSPConstants.BAKIYE_BEKLEYEN);
				String tmbrkObjid = TradeUtil.findInstructionByMsgOidAndSeqNo(mt.getMsgIdOid(), orderIndex, KSPConstants.REPO_ARACI_KURUM_MAHSUP_BORC_KAPATMA, KSPConstants.BAKIYE_BEKLEYEN);

				if (StringUtils.isBlank(mhaktObjid) || StringUtils.isBlank(mhsacObjid) || StringUtils.isBlank(tmbrkObjid))
					throw new KSPException(ErrorConstants.B097_errorCode, "Talimat bulunamadı.");

				Instruction mhaktInst = session.get(Instruction.class, mhaktObjid);
				Instruction mhsacInst = session.get(Instruction.class, mhsacObjid);
				Instruction tmbrkInst = session.get(Instruction.class, tmbrkObjid);
				Instruction rpalcInst = null;
				Instruction ybsacInst = null;
				Instruction tbrckInst = null;
				if (StringUtils.isNotBlank(rpalcObjid))
					rpalcInst = session.get(Instruction.class, rpalcObjid);
				if (StringUtils.isNotBlank(ybsacObjid))
					ybsacInst = session.get(Instruction.class, ybsacObjid);
				if (StringUtils.isNotBlank(tbrckObjid))
					tbrckInst = session.get(Instruction.class, tbrckObjid);

				remainder = mhaktInst.getRemainder();

				if (mhaktInst.getRemainder().compareTo(mhsacInst.getRemainder()) != 0
						|| mhaktInst.getRemainder().compareTo(tmbrkInst.getRemainder()) != 0
						|| tmbrkInst.getRemainder().compareTo(mhsacInst.getRemainder()) != 0)
					throw new KSPException(ErrorConstants.U106_errorCode,
							"Piyasalar arası aktarım talimatları kalan adetleri tutarsız, iptal gerçekleştirilemedi");

				BigDecimal totalRpalcAmount = mhaktInst.getRemainder();
				if (null != rpalcInst) {
					totalRpalcAmount = mhaktInst.getRemainder().add(rpalcInst.getRemainder());
					TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(rpalcInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);
				}

				TradeUtil.createInstruction(
						mhaktInst.getVlEndDate(),
						mhaktInst.getMemberByFromMbrIdOid(),
						mhaktInst.getMemberByToMbrIdOid(),
						mhaktInst.getAccountByFromCsdAccIdOid(),
						mhaktInst.getAccountByToCsdAccIdOid(),
						mhaktInst.getSubAccountByFromSubAccCodeOid(),
						serbOid,
						mhaktInst.getIsinsMicOid(),
						mhaktInst.getAddDefCodeOid(),
						totalRpalcAmount,
						KSPConstants.HISSE_TERCIHLI_REPO_ALACAK_AKTARIMI,
						msgIdOid,
						orderIndex,
						KSPConstants.BEKLEYEN,
						mhaktInst.getPriority(),
						KSPConstants.EVET);

				TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(mhaktInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);

				BigDecimal totalYbsacAmount = mhsacInst.getRemainder();
				if (null != ybsacInst) {
					totalYbsacAmount = mhsacInst.getRemainder().add(ybsacInst.getRemainder());
					TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(ybsacInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);
				}

				TradeUtil.createInstruction(
						mhsacInst.getVlEndDate(),
						mhsacInst.getMemberByFromMbrIdOid(),
						mhsacInst.getMemberByToMbrIdOid(),
						mhsacInst.getAccountByFromCsdAccIdOid(),
						mhsacInst.getAccountByToCsdAccIdOid(),
						tavbOid,
						serbOid,
						mhsacInst.getIsinsMicOid(),
						mhsacInst.getAddDefCodeOid(),
						totalYbsacAmount,
						KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI,
						msgIdOid,
						orderIndex,
						KSPConstants.BEKLEYEN,
						mhsacInst.getPriority(),
						KSPConstants.EVET);

				TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(mhsacInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);

				BigDecimal totalTbrckAmount = tmbrkInst.getRemainder();
				if (null != tbrckInst) {
					totalTbrckAmount = tbrckInst.getRemainder().add(tmbrkInst.getRemainder());
					TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(tbrckInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);
				}

				TradeUtil.createInstruction(
						tmbrkInst.getVlEndDate(),
						tmbrkInst.getMemberByFromMbrIdOid(),
						tmbrkInst.getMemberByToMbrIdOid(),
						tmbrkInst.getAccountByFromCsdAccIdOid(),
						tmbrkInst.getAccountByToCsdAccIdOid(),
						serbOid,
						tmbrkInst.getSubAccountByToSubAccCodeOid(),
						tmbrkInst.getIsinsMicOid(),
						tmbrkInst.getAddDefCodeOid(),
						totalTbrckAmount,
						KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU,
						msgIdOid,
						orderIndex,
						KSPConstants.BEKLEYEN,
						tmbrkInst.getPriority(),
						KSPConstants.EVET);

				TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(tmbrkInst.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);
			}

			TradeUtil.makeSuccessNotification(spIn, "1", true);

			mt.setOpStat(OP_STAT_IPTAL);
			session.update(mt);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		SP spout = new SP();
		spout.put("GERCEKLESEN_ADET", remainder);

		return spout;
	}
}