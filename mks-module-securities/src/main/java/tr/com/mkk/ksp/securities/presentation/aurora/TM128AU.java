package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APPROVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BORSA_ISLEM_DURUMU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_ORGANIZATION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUPON_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CP_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DBA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DBA_CP_GUNC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIFF_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOVIZ_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GUNC_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAK_SAHIPLIGI_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_GERCEKLESEN_ULKE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_ODEME_KATSAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_NEVI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPON_SAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPON_SORGULA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERKEZI_SAKLAMACI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIM_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_SEKLI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STRIP_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VADESI;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.TM128;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.DBACouponDesc;
import tr.com.mkk.ksp.securities.orm.DBADesc;
import tr.com.mkk.ksp.securities.orm.DDBSDesc;
import tr.com.mkk.ksp.securities.orm.FonDesc;
import tr.com.mkk.ksp.securities.orm.FonDescEntry;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

/**
 * @author abesler
 */
public class TM128AU extends AuroraScreenUI {

	/**
	 * DBA_TM128_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.DBA_TM128_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_DBA_TM128_PROCESS)
 public static CSBag dbaProcess(CSBag inbag) throws CSException {
		Session session = null;
		CSBag bagout = new CSBag();
		SP spout = null;

		String type = inbag.get(PARAM_KEY_PROCESS_TYPE).toString();
		String kiymetSinifi = inbag.get(PARAM_KEY_KIYMET_SINIFI).toString();

		try {
			session = HibernateUtil.getSession();

			String senderMember = CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			SP memberSp = new SP();
			memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSp.put(PARAM_KEY_MEMBER_ID, senderMember);
			memberSp = ServiceExecuter.execute(memberSp);

			String senderMbrOid = memberSp.getAsString(PARAM_KEY_MBR_OID);

			if (type.equals(PARAM_KEY_LOAD)) {
				if (kiymetSinifi.equals(PARAM_KEY_DBA)) {

					StringBuilder queryStr = new StringBuilder("select dbaDesc from DBADesc dbaDesc, Isin isin where dbaDesc.opStat = :statu " +
							"and dbaDesc.isinOid = isin.objid ");

					if (!KSPConstants.MKK_CODE.equals(senderMember)) {
						queryStr.append("and isin.mbrIdOid = :ihracciUye ");

					}
					Query<DBADesc> query = session.createQuery(queryStr.toString());
					query.setParameter("statu", SecuritiesConstants.OP_STAT_ENTRY);

					if (!KSPConstants.MKK_CODE.equals(senderMember)) {
						query.setParameter("ihracciUye", senderMbrOid);
					}

					List<DBADesc> list = query.list();
					SP secClassSp = new SP();
					for (int i = 0; i < list.size(); i++) {
						DBADesc dbaDesc = list.get(i);
						Isin isin = session.get(Isin.class, dbaDesc.getIsinOid());
						IsinsMic isinMic = isin.getIsinsMics();
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ISIN, isin.getIsin());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ISIN_OID, isin.getObjid());
						if (null != dbaDesc.getStripUstIsinOid() || !StringUtils.isEmpty(dbaDesc.getStripUstIsinOid())) {
							Isin stripIsin = session.get(Isin.class, dbaDesc.getStripUstIsinOid());
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_STRIP_ISIN, stripIsin.getIsin());
						}
						if (dbaDesc.getOpType().equals("T"))
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_OP_TYPE, "Tanım");
						else
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_OP_TYPE, "Düzeltme");

						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KIYMET_NEVI, dbaDesc.getKiymetNevi());

						if (dbaDesc.getFaizOrani() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_FAIZ_ORANI, dbaDesc.getFaizOrani().toString());

						if (dbaDesc.getFaizOraniTuru() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_FAIZ_ORANI_TURU, dbaDesc.getFaizOraniTuru());

						if (dbaDesc.getAciklama() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ACIKLAMA, dbaDesc.getAciklama());

						if (null != isin.getKuponSayisi())
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KUPON_SAYISI, isin.getKuponSayisi().toString());

						if (dbaDesc.getIhracGerceklesenUlke() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_IHRAC_GERCEKLESEN_ULKE, dbaDesc.getIhracGerceklesenUlke());

						if (dbaDesc.getMerkeziSaklamaci() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_MERKEZI_SAKLAMACI, dbaDesc.getMerkeziSaklamaci());

						secClassSp.put("SEC_TYPE_CODE", isin.getDetClassCode());
						secClassSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
						secClassSp = ServiceExecuter.execute(secClassSp);

						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KIYMET_TIPI, isin.getDetClassCode());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ODEME_TURU, isin.getOdemeTuru());

						if (null != isinMic)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_DOVIZ_KODU, StringUtils.isNotBlank(isinMic.getCurrCode())
									? SecuritiesUtil.getCurrCode(isinMic.getCurrCode()).getCurrencyCode() : "");
						else
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_DOVIZ_KODU, "");

						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_SATIS_SEKLI, isin.getSatisSekli());

						if (dbaDesc.getBorsaIslemDurumu() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_BORSA_ISLEM_DURUMU, dbaDesc.getBorsaIslemDurumu());

						Member mbr = session.get(Member.class, isin.getMbrIdOid());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_IHRACCI_UYE, mbr.getMbrId());

						bagout.put(PARAM_KEY_GUNC_LIST, i, "ITFA_HAK_SAHIPLIGI_TARIHI", dbaDesc.getItfaHakSahipligiTarihi() == null ? ""
								: MKKDateTimeUtil.formatAsMKKDate(dbaDesc.getItfaHakSahipligiTarihi()));

						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ITFA_ODEME_TARIHI, dbaDesc.getItfaOdemeTarihi() == null ? ""
								: MKKDateTimeUtil.formatAsMKKDate(dbaDesc.getItfaOdemeTarihi()));

						bagout.put(PARAM_KEY_GUNC_LIST, i, "OBJID", dbaDesc.getObjid());
						bagout.put(PARAM_KEY_GUNC_LIST, i, "DURUM_KODU", dbaDesc.getOpStat());
						bagout.put(PARAM_KEY_GUNC_LIST, i, "ENTRY_MESSAGE_OID", dbaDesc.getEntMsgIdOid());

					}
				} // if DBA
			} // Type='Load'

			else if (type.equals("LOAD_CP")) {

				if (kiymetSinifi.equals(PARAM_KEY_DBA)) {
					Query<?> query = session.createQuery("select dbaCoupon from DBACouponDesc dbaCoupon " +
							"where dbaCoupon.isinOid = :isinOid " +
							"and dbaCoupon.opStat = :durumKodu " +
							"and dbaCoupon.entMsgIdOid = :entryMessageOid ");
					query.setParameter("isinOid", inbag.get(PARAM_KEY_ISIN_OID).toString());
					query.setParameter("durumKodu", SecuritiesConstants.OP_STAT_ENTRY);
					// Ayni isin kodu icin hem tanim, hem de duzenleme durumunda
					// iki kayıt olabilir.
					query.setParameter("entryMessageOid", inbag.get("ENTRY_MESSAGE_OID").toString());
					List list = query.list();
					for (int i = 0; i < list.size(); i++) {
						DBACouponDesc dbaCouponDesc = (DBACouponDesc) list.get(i);
						if (dbaCouponDesc.getFaizOdemeTarihi() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI,
									MKKDateTimeUtil.formatAsMKKDate(dbaCouponDesc.getFaizOdemeTarihi()));
						if (dbaCouponDesc.getFaizOrani() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI, dbaCouponDesc.getFaizOrani().toString());
						if (dbaCouponDesc.getHakSahipligiTarihi() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_HAK_SAHIPLIGI_TARIHI,
									MKKDateTimeUtil.formatAsMKKDate(dbaCouponDesc.getHakSahipligiTarihi()));

						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_CP_OBJID, dbaCouponDesc.getObjid());
					}
				} // DBA

				String isinOID = inbag.get(PARAM_KEY_ISIN_OID).toString();

			} // LOAD_CP
			else if (type.equals(PARAM_KEY_KUPON_SORGULA)) {
				if (kiymetSinifi.equals(PARAM_KEY_DBA)) {
					Query<DBACouponDesc> query = session.createQuery("select dbaCoupon from DBACouponDesc dbaCoupon, DDBSCoupon ddbsCoupon  " +
							"where ddbsCoupon.isinOid = :isinOid " +
							"and dbaCoupon.opStat = :durumKodu " +
							"and ddbsCoupon.dbaCouponOid = dbaCoupon.objid");
					query.setParameter("isinOid", inbag.get(PARAM_KEY_ISIN_OID).toString());
					query.setParameter("durumKodu", SecuritiesConstants.OP_STAT_APPROVE);
					// Ayni isin kodu icin hem tanim, hem de duzenleme durumunda
					// iki kayıt olabilir.
					List<DBACouponDesc> list = query.list();
					for (int i = 0; i < list.size(); i++) {
						DBACouponDesc dbaCouponDesc = list.get(i);
						if (dbaCouponDesc.getFaizOdemeTarihi() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI,
									MKKDateTimeUtil.formatAsMKKDate(dbaCouponDesc.getFaizOdemeTarihi()));
						if (dbaCouponDesc.getHakSahipligiTarihi() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_HAK_SAHIPLIGI_TARIHI,
									MKKDateTimeUtil.formatAsMKKDate(dbaCouponDesc.getHakSahipligiTarihi()));
						if (dbaCouponDesc.getFaizOrani() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI, dbaCouponDesc.getFaizOrani().toString());

						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_CP_OBJID, dbaCouponDesc.getObjid());
					}
				} // OST
			}
			else {
				String purpose = "";
				if (type.equals(PARAM_KEY_APPROVE))
					purpose = SecuritiesConstants.PURPOSE_APPROVE_DBA_INFO;
				else if (type.equals(PARAM_KEY_CANCEL))
					purpose = SecuritiesConstants.PURPOSE_CANCEL_DBA_INFO;
				else
					ExceptionHandler.throwCSException("İşlem Tanımsız.");

				spout = createMessage(inbag, KSPConstants.KIYMET_TANIMLAMA, purpose);
				spout.put(PARAM_KEY_KIYMET_SINIFI, kiymetSinifi);
				boolean selected = false;
				for (int i = 0; i < inbag.getSize(PARAM_KEY_GUNC_LIST); i++) {
					if (inbag.get(PARAM_KEY_GUNC_LIST, i, "SELECTION").toString().equals("1")) {
						selected = true;
						spout.put("DBA_OBJID", inbag.get(PARAM_KEY_GUNC_LIST, i, "OBJID").toString());
						for (int k = 0; k < inbag.getSize(PARAM_KEY_COUPON_LIST); k++) {
							spout.put(PARAM_KEY_DBA_CP_GUNC, k, PARAM_KEY_CP_OBJID, inbag.get(PARAM_KEY_COUPON_LIST, k, PARAM_KEY_CP_OBJID).toString());
							spout.put(PARAM_KEY_DBA_CP_GUNC, k, PARAM_KEY_FAIZ_ODEME_TARIHI,
									new MKKDateTime(inbag.get(PARAM_KEY_COUPON_LIST, k, PARAM_KEY_FAIZ_ODEME_TARIHI).toString()).toString());
							spout.put(PARAM_KEY_DBA_CP_GUNC, k, PARAM_KEY_HAK_SAHIPLIGI_TARIHI,
									new MKKDateTime(inbag.get(PARAM_KEY_COUPON_LIST, k, PARAM_KEY_HAK_SAHIPLIGI_TARIHI).toString()).toString());
						}

						if (type.equals(PARAM_KEY_APPROVE))
							TM128.processTM128_APPROVE(spout);
						else if (type.equals(PARAM_KEY_CANCEL))
							TM128.processCancel(spout);
					}
				}
				if (selected) {
					createSuccessScreenMessage(bagout, spout.getAsString("MESSAGE_ID"));
				}
				else {
					createScreenMessage(bagout, "İşlem yapılması için en az bir kayıt seçilmelidir. \nMesaj Id : " + spout.getAsString("MESSAGE_ID"));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		} 
		return bagout;
	}

	/**
	 *** DBA_TM128_GET_ISIN_DIFF***
	 **/
	@AuroraService(serviceName = AuroraServiceEnum.DBA_TM128_GET_ISIN_DIFF, messagePurpose = AuroraPurposeEnum.PURPOSE_DBA_TM128_GET_ISIN_DIFF)
 public static CSBag getISINDiffList(CSBag inbag) throws CSException {
		Session session = null;
		CSBag bagout = new CSBag();
		try {
			String kiymetSinifi = inbag.get(PARAM_KEY_KIYMET_SINIFI).toString();
			String isinStr = inbag.get(PARAM_KEY_ISIN).toString();
			String type = inbag.get(PARAM_KEY_PROCESS_TYPE).toString();
			session = HibernateUtil.getSession();
			if (type.equals("Düzeltme")) {
				// dba için karşılaştırmalar
				if (kiymetSinifi.equals(PARAM_KEY_DBA)) {
					if (!SPUtil.existsInCSBagAndNotBlank(inbag, PARAM_KEY_ISIN))
						return bagout;
					DBADesc main = getMainRecordForDBA(isinStr);
					DBADesc update = updatedRecordForDBA(isinStr);

					// isin değeri değişmez olduğu için sadece update nesnesi
					// ile bir isin değeri elde ettim
					Isin isin = session.get(Isin.class, update !=null ? update.getIsinOid():"");
					IsinsMic isinMic = isin.getIsinsMics();
					// Eski/Yeni
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_OP_TYPE,
							formatPair("Eski", "Yeni"));
					// ISIN - değişmeyecek
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ISIN,
							formatPair(isin.getIsin(), isin.getIsin()));

					// StripÜstISIN
					Isin updateStripIsin = null;
					Isin mainStripIsin = null;
					if (!StringUtils.isEmpty(main.getStripUstIsinOid())) {
						mainStripIsin = session.get(Isin.class, main.getStripUstIsinOid());
					}
					if (!StringUtils.isEmpty(update.getStripUstIsinOid())) {
						updateStripIsin = session.get(Isin.class, update.getStripUstIsinOid());
					}
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_STRIP_ISIN,
							formatPair(null == mainStripIsin ? "" : mainStripIsin.getIsin(),
									null == updateStripIsin ? "" : updateStripIsin.getIsin()));

					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ODEME_TURU,
							formatPair(null == mainStripIsin ? "" : isin.getOdemeTuru(),
									null == updateStripIsin ? "" : isin.getOdemeTuru()));

					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_KUPON_SAYISI,
							formatPair(null == mainStripIsin ? "" : isin.getKuponSayisi().toString(),
									null == updateStripIsin ? "" : isin.getKuponSayisi().toString()));

					// Döviz Kodu
					if (null != isinMic) {
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_DOVIZ_KODU,
								formatPair(StringUtils.isNotBlank(isinMic.getCurrCode())
										? SecuritiesUtil.getCurrCode(isinMic.getCurrCode()).getCurrencyCode() : "",
										StringUtils.isNotBlank(isinMic.getCurrCode())
												? SecuritiesUtil.getCurrCode(isinMic.getCurrCode()).getCurrencyCode() : ""));
					}

					// İhraç Türü
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_SATIS_SEKLI, formatPair(main.getIhracTuru(), update.getIhracTuru()));
					// Faiz Dağıtım Oranı
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_PRIM_ORANI,
							new String[] { null != main.getFaizOrani() ? main.getFaizOrani().toString() : "",
									null != update.getFaizOrani() ? update.getFaizOrani().toString() : "" });
					// İtfa Prim Oranı
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_FAIZ_ORANI,
							new String[] { null != main.getFaizOrani() ? main.getFaizOrani().toString() : "",
									null != update.getFaizOrani() ? update.getFaizOrani().toString() : "" });
					// FOT
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_FAIZ_ORANI_TURU,
							formatPair(main.getFaizOraniTuru(), update.getFaizOraniTuru()));

					// Borsa İşlem Durumu
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_BORSA_ISLEM_DURUMU,
							formatPair(main.getBorsaIslemDurumu(), update.getBorsaIslemDurumu()));
					// İhraççı Üye
					Member mainMbr = session.get(Member.class, isin.getMbrIdOid());
					Member updateMbr = session.get(Member.class, isin.getMbrIdOid());
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_IHRACCI_UYE, formatPair(mainMbr.getMbrId(), updateMbr.getMbrId()));
					// Kıymet Nevi
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_KIYMET_NEVI, formatPair(main.getKiymetNevi(), update.getKiymetNevi()));
					// Kurul Kaydına Alınma Tarihi
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, "ITFA_HAK_SAHIPLIGI_TARIHI",
							new String[] { main.getItfaHakSahipligiTarihi() == null ? ""
									: MKKDateTimeUtil.formatAsMKKDate(main.getItfaHakSahipligiTarihi()),
									update.getItfaHakSahipligiTarihi() == null ? ""
											: MKKDateTimeUtil.formatAsMKKDate(update.getItfaHakSahipligiTarihi()) });
					// İtfa Kuru
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ITFA_KURU,
							new String[] { null != main.getItfaKuru() ? main.getItfaKuru().toString() : "",
									null != update.getItfaKuru() ? update.getItfaKuru().toString() : "" });
					// Açıklama
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ACIKLAMA,
							formatPair(main.getAciklama(), update.getAciklama()));
					// İhraç Gerçekleşen Ülke
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_IHRAC_GERCEKLESEN_ULKE,
							formatPair(main.getIhracGerceklesenUlke(), update.getIhracGerceklesenUlke()));
					// Merkezi Saklamacı
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_MERKEZI_SAKLAMACI,
							formatPair(main.getMerkeziSaklamaci(), update.getMerkeziSaklamaci()));
				}
				else if (kiymetSinifi.equals("Fon")) {

					if (!SPUtil.existsInCSBagAndNotBlank(inbag, PARAM_KEY_ISIN))
						return bagout;
					FonDesc main = getMainRecordForFon(isinStr);
					FonDescEntry update = updatedRecordForFon(isinStr);

					// isin değeri değişmez olduğu için sadece update nesnesi
					// ile bir isin değeri elde ettim
					Isin isin = session.get(Isin.class, update.getIsin().getObjid());
					IsinsMic isinMic = isin.getIsinsMics();
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_OP_TYPE,
							formatPair("Eski", "Yeni"));

					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ISIN,
							formatPair(isin.getIsin(), isin.getIsin()));

					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ODEME_TURU,
							formatPair(null == isin.getOdemeTuru() ? "" : isin.getOdemeTuru(),
									null == isin.getOdemeTuru() ? "" : isin.getOdemeTuru()));

					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ITFA_ODEME_TARIHI,
							new String[] { main.getRdmpPayDate() == null ? "" : MKKDateTimeUtil.formatAsMKKDate(main.getRdmpPayDate()),
									update.getRdmpPayDate() == null ? "" : MKKDateTimeUtil.formatAsMKKDate(update.getRdmpPayDate()) });

					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ITFA_ODEME_KATSAYISI,
							new String[] { null != main.getRdmpPayRate() ? main.getRdmpPayRate().toString() : "",
									null != update.getRdmpPayRate() ? update.getRdmpPayRate().toString() : "" });

					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ITFA_KURU,
							new String[] { null != main.getRdmpRate() ? main.getRdmpRate().toString() : "",
									null != update.getRdmpRate() ? update.getRdmpRate().toString() : "" });

					if (null != isinMic) {
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_DOVIZ_KODU,
								formatPair(StringUtils.isNotBlank(isinMic.getCurrCode())
										? SecuritiesUtil.getCurrCode(isinMic.getCurrCode()).getCurrencyCode() : "",
										StringUtils.isNotBlank(isinMic.getCurrCode())
												? SecuritiesUtil.getCurrCode(isinMic.getCurrCode()).getCurrencyCode() : ""));
					}

					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_IHRAC_TARIHI,
							new String[] { isin.getExportDate() == null ? "" : MKKDateTimeUtil.formatAsMKKDate(isin.getExportDate()),
									isin.getExportDate() == null ? "" : MKKDateTimeUtil.formatAsMKKDate(isin.getExportDate()) });

					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_VADESI,
							new String[] { null != isin.getVadesi() ? isin.getVadesi() : "",
									null != isin.getVadesi() ? isin.getVadesi() : "" });
				}
			}
			else {
				return bagout;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return bagout;
	}

	@SuppressWarnings("unchecked")
	private static DDBSDesc getDdbsRecord(String isin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryStr = new StringBuilder();
			queryStr.append("select ddbsDesc  ");
			queryStr.append("  from DDBSDesc ddbsDesc,");
			queryStr.append("       Isin isin ");
			queryStr.append(" where isin.objid = ddbsDesc.isinOid ");
			queryStr.append("   and isin.isin = :isin ");
			Query<DDBSDesc> query = session.createQuery(queryStr.toString());
			query.setParameter("isin", isin);
			List<DDBSDesc> list = query.list();
			if (!list.isEmpty()) {
				return list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	private static DBADesc getMainRecordForDBA(String isin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			DDBSDesc ddbsDesc = getDdbsRecord(isin);
			if (ddbsDesc != null) {
				return session.get(DBADesc.class, ddbsDesc.getDbaDescOid());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	private static FonDesc getMainRecordForFon(String isin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryStr = new StringBuilder("select fonDesc from FonDesc fonDesc where fonDesc.isin.isin=:isin ");
			Query<FonDesc> query = session.createQuery(queryStr.toString());
			query.setParameter("isin", isin);
			List<FonDesc> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	private static DBADesc updatedRecordForDBA(String isin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryStr = new StringBuilder(
					"select dbaDesc from DBADesc dbaDesc, Isin isin where dbaDesc.opStat = :statu and isin.objid=dbaDesc.isinOid and isin.isin=:isin and dbaDesc.opType=:opType ");
			Query<DBADesc> query = session.createQuery(queryStr.toString());
			query.setParameter("statu", SecuritiesConstants.OP_STAT_ENTRY);
			query.setParameter("isin", isin);
			query.setParameter("opType", SecuritiesConstants.OP_TYPE_UPDATE);
			List<DBADesc> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	private static FonDescEntry updatedRecordForFon(String isin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryStr = new StringBuilder("select entry from FonDescEntry entry where entry.opStat =:opStat " +
					"and entry.isin.isin=:isin and entry.opType=:opType " +
					"and entry.approveMsgIdOid is null and entry.cancelMsgIdOid is null ");
			Query<FonDescEntry> query = session.createQuery(queryStr.toString());
			query.setParameter("opStat", SecuritiesConstants.OP_TYPE_A);
			query.setParameter("isin", isin);
			query.setParameter("opType", SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS);
			List<FonDescEntry> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	private static void putIntoOutbag(CSBag outBag, String table,
			String key, String[] pair) {
		outBag.put(table, 0, key, pair[1]);
		outBag.put(table, 1, key, pair[0]);
	}

	private static String[] formatPair(String currentVal, String candidateVal) {

		boolean isCurrentEmpty = StringUtils.isEmpty(currentVal);
		boolean isCandidateEmpty = StringUtils.isEmpty(candidateVal);

		if (isCurrentEmpty && isCandidateEmpty) {
			return new String[] { "", "" };
		}
		else if (isCurrentEmpty ) {
			return new String[] { "", candidateVal };
		}
		else if (isCandidateEmpty) {
			return new String[] { currentVal, SILINDI };
		}
		else {
			if (candidateVal.equals(currentVal))
				return new String[] { currentVal, "" };
			else
				return new String[] { currentVal, candidateVal };
		}

	}
	private static final String SILINDI = "SİLİNDİ";
}