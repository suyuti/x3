/*
 * Created on 25.Ara.2006
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APPROVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BORSA_ISLEM_SIRASI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COLL_ASET_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COLL_MANAGER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COLL_RATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_ORGANIZATION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUPON_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CP_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIFF_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOVIZ_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DURUM_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_ORAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERKEN_ITFA_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERKEN_ITFA_TALEP_BASL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERKEN_ITFA_TALEP_SON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FLOAT_RATE_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FON_UNVANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GARANTOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GARANTOR_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GUNC_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_GERCEKLESEN_ULKE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_COLL_ASET_TYPE_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_ODEME_KATSAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KAYNAK_KURULUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_NEVI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPON_SAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KURUCU_KURULUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KURUL_KAYIT_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOAD_CP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERKEZI_SAKLAMACI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OST_CP_GUNC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OST_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIM_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_SEKLI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STRIP_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_DOVIZ_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_ODEME_MIKTARI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_ODEME_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_SORGULA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VADESI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YETKILI_KURULUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DURUM_KODU;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ENRTY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATUS;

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
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.dibs.orm.DIBSDesc;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.TM68;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.FonDesc;
import tr.com.mkk.ksp.securities.orm.FonDescEntry;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.OSTCouponDesc;
import tr.com.mkk.ksp.securities.orm.OSTDesc;
import tr.com.mkk.ksp.securities.orm.TaksitliItfa;
import tr.com.mkk.ksp.securities.orm.TaksitliItfaEntries;
import tr.com.mkk.ksp.securities.orm.VDMKCouponDesc;
import tr.com.mkk.ksp.securities.orm.VDMKDesc;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


/**
 * @author meroglu
 * @author yyilmaz
 */
public class TM68AU extends AuroraScreenUI {

	/**
	 * OST_TM68_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@AuroraService(serviceName = AuroraServiceEnum.OST_TM68_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_OST_TM68_PROCESS)
	public static CSBag ostProcess(CSBag inbag) throws CSException {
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
				if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {

					StringBuilder queryStr = new StringBuilder("select ostDesc from OSTDesc ostDesc, Isin isin where ostDesc.opStat = :status and ostDesc.isinOid = isin.objid ");

					if (!KSPConstants.MKK_CODE.equals(senderMember)) {
						queryStr.append("and isin.mbrIdOid = :ihracciUye ");
					}
					
					Query<OSTDesc> query = session.createQuery(queryStr.toString());
					query.setParameter(QUERY_PARAM_STATUS, SecuritiesConstants.OP_STAT_ENTRY);

					if (!KSPConstants.MKK_CODE.equals(senderMember)) {
						query.setParameter(QUERY_PARAM_IHRACCI_UYE, senderMbrOid);
					}

					List<OSTDesc> list = query.list();
					if(list.isEmpty()) {
						throw new KSPException(ErrorConstants.TM068_errorCode, "Kayda ait OST detay bilgileri bulunamamıştır. ");						
					}
					
					for (int i = 0; i < list.size(); i++) {
						OSTDesc ostDesc = list.get(i);
						Isin isin = session.get(Isin.class, ostDesc.getIsinOid());
						IsinsMic isinMic = isin.getIsinsMics();
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ISIN, isin.getIsin());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ISIN_OID, isin.getObjid());
						if (null != ostDesc.getStripUstIsinOid() || !StringUtils.isEmpty(ostDesc.getStripUstIsinOid())) {
							Isin stripIsin = session.get(Isin.class, ostDesc.getStripUstIsinOid());
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_STRIP_ISIN, stripIsin.getIsin());
						}
						if (ostDesc.getOpType().equals("T"))
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_OP_TYPE, "Tanım");
						else
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_OP_TYPE, SecuritiesConstants.DUZELTME);

						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KIYMET_NEVI, ostDesc.getKiymetNevi());

						if (ostDesc.getFaizOrani() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_PRIM_ORANI, ostDesc.getFaizOrani().toString());

						if (ostDesc.getFaizDagitimOrani() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_FAIZ_ORANI, ostDesc.getFaizDagitimOrani());

						if (ostDesc.getFaizOraniTuru() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_FAIZ_ORANI_TURU, ostDesc.getFaizOraniTuru());

						if (ostDesc.getAciklama() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ACIKLAMA, ostDesc.getAciklama());

						if (null != isin.getKuponSayisi())
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KUPON_SAYISI, isin.getKuponSayisi().toString());

						if (ostDesc.getIhracGerceklesenUlke() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_IHRAC_GERCEKLESEN_ULKE, ostDesc.getIhracGerceklesenUlke());

						if (ostDesc.getMerkeziSaklamaci() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_MERKEZI_SAKLAMACI, ostDesc.getMerkeziSaklamaci());

						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KIYMET_TIPI, isin.getDetClassCode());

						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ODEME_TURU, isin.getOdemeTuru());

						if (null != isinMic)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_DOVIZ_KODU, StringUtils.isNotBlank(isinMic.getCurrCode())
									? SecuritiesUtil.getCurrCode(isinMic.getCurrCode()).getCurrencyCode() : "");
						else
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_DOVIZ_KODU, "");

						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_SATIS_SEKLI, isin.getSatisSekli());

						if (ostDesc.getBorsaIslemSirasi() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_BORSA_ISLEM_SIRASI, ostDesc.getBorsaIslemSirasi());

						Member mbr = session.get(Member.class, isin.getMbrIdOid());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_IHRACCI_UYE, mbr.getMbrId());

						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KURUL_KAYIT_TARIHI, ostDesc.getKurulKayitAlinmaTarihi() == null ? ""
								: MKKDateTimeUtil.formatAsMKKDate(ostDesc.getKurulKayitAlinmaTarihi()));

						if (ostDesc.getErkenItfaOdemeTarihi() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI,
									MKKDateTimeUtil.formatAsMKKDate(ostDesc.getErkenItfaOdemeTarihi()));
						if (ostDesc.getErkenItfaTalepBas() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ERKEN_ITFA_TALEP_BASL, MKKDateTimeUtil.formatAsMKKDate(ostDesc.getErkenItfaTalepBas()));
						if (ostDesc.getErkenItfaTalepSon() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ERKEN_ITFA_TALEP_SON, MKKDateTimeUtil.formatAsMKKDate(ostDesc.getErkenItfaTalepSon()));
						if (ostDesc.getErkenItfaOrani() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ERKEN_ITFA_ORANI, ostDesc.getErkenItfaOrani().toString());

						if (ostDesc.getItfaKuru() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ITFA_KURU, ostDesc.getItfaKuru().toString());

						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_OBJID, ostDesc.getObjid());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_DURUM_KODU, ostDesc.getOpStat());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ENTRY_MESSAGE_OID, ostDesc.getEntMsgIdOid());
						
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_IS_COLL_ASET_TYPE_VALUE, ostDesc.getIsCollAsetTypeValue());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_FLOAT_RATE_REF, ostDesc.getFloatRateRef());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_COLL_RATE, ostDesc.getCollRate());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_COLL_ASET_TYPE, ostDesc.getCollAsetType());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_COLL_MANAGER, ostDesc.getCollManager());

					}
				} // if OST

				if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {

					StringBuilder queryStr = new StringBuilder();
					queryStr.append("select vdkDesc from VDMKDesc vdkDesc, Isin isin ");
					queryStr.append(" where vdkDesc.opStat in ('GR','GN') ");
					queryStr.append("   and vdkDesc.opType='A' ");
					queryStr.append("   and vdkDesc.isinOid = isin.objid ");

					if (!KSPConstants.MKK_CODE.equals(senderMember)) {
						queryStr.append("and isin.mbrIdOid = :ihracciUye ");
					}

					Query<VDMKDesc> query = session.createQuery(queryStr.toString());

					if (!KSPConstants.MKK_CODE.equals(senderMember)) {
						query.setParameter(QUERY_PARAM_IHRACCI_UYE, senderMbrOid);
					}

					List<VDMKDesc> list = query.list();

					for (int i = 0; i < list.size(); i++) {
						VDMKDesc vdkDesc = list.get(i);
						Isin isin = session.get(Isin.class, vdkDesc.getIsinOid());
						IsinsMic isinMic = isin.getIsinsMics();
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ISIN, isin.getIsin());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ISIN_OID, isin.getObjid());
						if (null != vdkDesc.getStripUstIsinOid() || !StringUtils.isEmpty(vdkDesc.getStripUstIsinOid())) {
							Isin stripIsin = session.get(Isin.class, vdkDesc.getStripUstIsinOid());
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_STRIP_ISIN, stripIsin.getIsin());
						}
						if (vdkDesc.getOpStat().equals("GR") && vdkDesc.getOpType().equals("A"))
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_OP_TYPE, "Tanım");
						else if (vdkDesc.getOpStat().equals("GN") && vdkDesc.getOpType().equals("A"))
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_OP_TYPE, SecuritiesConstants.DUZELTME);

						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_SATIS_SEKLI, isin.getSatisSekli());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KIYMET_NEVI, vdkDesc.getKiymetNevi());
						if (vdkDesc.getFaizOrani() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_PRIM_ORANI, vdkDesc.getFaizOrani().toString());
						if (vdkDesc.getFaizDagitimOrani() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_FAIZ_ORANI, vdkDesc.getFaizDagitimOrani());
						if (vdkDesc.getFaizOraniTuru() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_FAIZ_ORANI_TURU, vdkDesc.getFaizOraniTuru());

						if (isin.getKuponSayisi() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KUPON_SAYISI, isin.getKuponSayisi().toString());

						if (vdkDesc.getBorsaIslemSirasi() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_BORSA_ISLEM_SIRASI, vdkDesc.getBorsaIslemSirasi());

						Member mbr = session.get(Member.class, isin.getMbrIdOid());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_IHRACCI_UYE, mbr.getMbrId());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KURUL_KAYIT_TARIHI, vdkDesc.getKurulKayitAlinmaTarihi() == null ? ""
								: MKKDateTimeUtil.formatAsMKKDate(vdkDesc.getKurulKayitAlinmaTarihi()));

						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KIYMET_TIPI, isin.getDetClassCode());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ODEME_TURU, isin.getOdemeTuru());
						if (null != isinMic)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_DOVIZ_KODU, StringUtils.isNotBlank(isinMic.getCurrCode())
									? SecuritiesUtil.getCurrCode(isinMic.getCurrCode()).getCurrencyCode() : "");
						else
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_DOVIZ_KODU, "");

						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_SATIS_SEKLI, isin.getSatisSekli());

						if (vdkDesc.getErkenItfaOdemeTarihi() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI,
									MKKDateTimeUtil.formatAsMKKDate(vdkDesc.getErkenItfaOdemeTarihi()));
						if (vdkDesc.getErkenItfaTalepBas() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ERKEN_ITFA_TALEP_BASL, MKKDateTimeUtil.formatAsMKKDate(vdkDesc.getErkenItfaTalepBas()));
						if (vdkDesc.getErkenItfaTalepSon() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ERKEN_ITFA_TALEP_SON, MKKDateTimeUtil.formatAsMKKDate(vdkDesc.getErkenItfaTalepSon()));
						if (vdkDesc.getErkenItfaOrani() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ERKEN_ITFA_ORANI, vdkDesc.getErkenItfaOrani().toString());
						if (vdkDesc.getKaynakKurulus() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KAYNAK_KURULUS, vdkDesc.getKaynakKurulus());
						if (vdkDesc.getKurucuKurulus() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_KURUCU_KURULUS, vdkDesc.getKurucuKurulus());
						if (vdkDesc.getYetkiliKurulus() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_YETKILI_KURULUS, vdkDesc.getYetkiliKurulus());
						if (vdkDesc.getAciklama() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ACIKLAMA, vdkDesc.getAciklama());
						if (vdkDesc.getIhracGerceklesenUlke() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_IHRAC_GERCEKLESEN_ULKE, vdkDesc.getIhracGerceklesenUlke());
						if (vdkDesc.getMerkeziSaklamaci() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_MERKEZI_SAKLAMACI, vdkDesc.getMerkeziSaklamaci());
						if (vdkDesc.getFonUnvani() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_FON_UNVANI, vdkDesc.getFonUnvani());

						if (vdkDesc.getItfaKuru() != null)
							bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ITFA_KURU, vdkDesc.getItfaKuru().toString());

						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_OBJID, vdkDesc.getObjid());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_DURUM_KODU, vdkDesc.getOpStat());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_ENTRY_MESSAGE_OID, vdkDesc.getEntMsgIdOid());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_GARANTOR_FLAG, vdkDesc.getGarantorFlag());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_GARANTOR, vdkDesc.getGarantor());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_IS_COLL_ASET_TYPE_VALUE, vdkDesc.getIsCollAsetTypeValue());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_FLOAT_RATE_REF, vdkDesc.getFloatRateRef());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_COLL_RATE, vdkDesc.getCollRate());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_COLL_ASET_TYPE, vdkDesc.getCollAsetType());
						bagout.put(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_COLL_MANAGER, vdkDesc.getCollManager());

					}

				} // VDK if

			} // Type='Load'

			else if (type.equals(PARAM_KEY_LOAD_CP)) {

				if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
					
					StringBuilder queryStr = new StringBuilder();
					queryStr.append("select ostCoupon from OSTCouponDesc ostCoupon");
					queryStr.append(" where ostCoupon.isinOid = :isinOid");
					queryStr.append("   and ostCoupon.opStat = :durumKodu");
					queryStr.append("   and ostCoupon.entMsgIdOid = :entryMessageOid");
					
					Query<OSTCouponDesc> query = session.createQuery(queryStr.toString());
					
					query.setParameter(QUERY_PARAM_ISIN_OID, inbag.get(PARAM_KEY_ISIN_OID).toString());
					query.setParameter(QUERY_PARAM_DURUM_KODU, SecuritiesConstants.OP_STAT_ENTRY);
					// Ayni isin kodu icin hem tanim, hem de duzenleme durumunda
					// iki kayıt olabilir.
					query.setParameter(QUERY_PARAM_ENRTY_MESSAGE_OID, inbag.get(PARAM_KEY_ENTRY_MESSAGE_OID).toString());
					List<OSTCouponDesc> list = query.list();
					for (int i = 0; i < list.size(); i++) {
						OSTCouponDesc ostCouponDesc = list.get(i);
						if (ostCouponDesc.getFaizOdemeTarihi() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI,
									MKKDateTimeUtil.formatAsMKKDate(ostCouponDesc.getFaizOdemeTarihi()));
						if (ostCouponDesc.getFaizOrani() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_ITFA_ORANI, ostCouponDesc.getFaizOrani().toString());
						if (ostCouponDesc.getItfaKuru() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_ITFA_KURU, ostCouponDesc.getItfaKuru().toString());
						if (ostCouponDesc.getEkOdemeTarihi() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_TARIH, MKKDateTimeUtil.formatAsMKKDate(ostCouponDesc.getEkOdemeTarihi()));
						if (ostCouponDesc.getEkOdemeOrani() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_ORAN, ostCouponDesc.getEkOdemeOrani().toString());

						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_CP_OBJID, ostCouponDesc.getObjid());
					}
				} // OST

				if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {
					
					StringBuilder queryStr = new StringBuilder();
					queryStr.append("select vdkCoupon from VDMKCouponDesc vdkCoupon");
					queryStr.append(" where vdkCoupon.isinOid = :isinOid");
					queryStr.append("   and vdkCoupon.opStat in ('GR','GN')");
					queryStr.append("   and vdkCoupon.opType='A' ");
					
					Query<VDMKCouponDesc> query = session.createQuery(queryStr.toString());
					query.setParameter(QUERY_PARAM_ISIN_OID, inbag.get(PARAM_KEY_ISIN_OID).toString());

					// Ayni isin kodu icin hem tanim, hem de duzenleme durumunda
					// iki kayıt olabilir.
					List list = query.list();
					for (int i = 0; i < list.size(); i++) {
						VDMKCouponDesc vdkCouponDesc = (VDMKCouponDesc) list.get(i);
						if (vdkCouponDesc.getFaizOdemeTarihi() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI,
									MKKDateTimeUtil.formatAsMKKDate(vdkCouponDesc.getFaizOdemeTarihi()));
						if (vdkCouponDesc.getFaizOrani() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_ITFA_ORANI, vdkCouponDesc.getFaizOrani().toString());
						if (vdkCouponDesc.getItfaKuru() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_ITFA_KURU, vdkCouponDesc.getItfaKuru().toString());
						if (vdkCouponDesc.getEkOdemeTarihi() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_TARIH, MKKDateTimeUtil.formatAsMKKDate(vdkCouponDesc.getEkOdemeTarihi()));
						if (vdkCouponDesc.getEkOdemeOrani() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_ORAN, vdkCouponDesc.getEkOdemeOrani().toString());

						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_CP_OBJID, vdkCouponDesc.getObjid());
					}

				} // VDK

				String isinOID = inbag.get(PARAM_KEY_ISIN_OID).toString();
				if (!StringUtils.isEmpty(isinOID)) {
					// Değişen Taksitli İtfa Bilgileri Listeleniyor
					loadTaksitliItfaBilgileri(isinOID, bagout);
				}

			} // LOAD_CP
			else if (type.equals("KUPON_SORGULA")) {
				if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
					
					StringBuilder queryStr = new StringBuilder();
					queryStr.append("select ostCoupon from OSTCouponDesc ostCoupon, DIBSCoupon dibsCoupon");
					queryStr.append(" where dibsCoupon.isinOid = :isinOid");
					queryStr.append("   and ostCoupon.opStat = :durumKodu");
					queryStr.append("   and dibsCoupon.ostCouponOid = ostCoupon.objid");
					
					Query<?> query = session.createQuery(queryStr.toString());
					query.setParameter(QUERY_PARAM_ISIN_OID, inbag.get(PARAM_KEY_ISIN_OID).toString());
					query.setParameter(QUERY_PARAM_DURUM_KODU, SecuritiesConstants.OP_STAT_APPROVE);
					
					// Ayni isin kodu icin hem tanim, hem de duzenleme durumunda
					// iki kayıt olabilir.
					List list = query.list();
					for (int i = 0; i < list.size(); i++) {
						OSTCouponDesc ostCouponDesc = (OSTCouponDesc) list.get(i);
						if (ostCouponDesc.getFaizOdemeTarihi() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI,
									MKKDateTimeUtil.formatAsMKKDate(ostCouponDesc.getFaizOdemeTarihi()));
						if (ostCouponDesc.getFaizOrani() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ORANI, ostCouponDesc.getFaizOrani().toString());
						if (ostCouponDesc.getItfaKuru() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_ITFA_KURU, ostCouponDesc.getItfaKuru().toString());
						if (ostCouponDesc.getEkOdemeTarihi() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_TARIH, MKKDateTimeUtil.formatAsMKKDate(ostCouponDesc.getEkOdemeTarihi()));
						if (ostCouponDesc.getEkOdemeOrani() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_ORAN, ostCouponDesc.getEkOdemeOrani().toString());

						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_CP_OBJID, ostCouponDesc.getObjid());
					}
				} // OST

				if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {
					
					StringBuilder queryStr = new StringBuilder();
					queryStr.append("select vdkCoupon from VDMKCouponDesc vdkCoupon");
					queryStr.append(" where vdkCoupon.isinOid = :isinOid");
					queryStr.append("   and vdkCoupon.opStat = :opStat");
					queryStr.append("   and vdkCoupon.opType='A'");
					
					Query<VDMKCouponDesc> query = session.createQuery(queryStr.toString());

					query.setParameter(QUERY_PARAM_ISIN_OID, inbag.get(PARAM_KEY_ISIN_OID).toString());
					query.setParameter(QUERY_PARAM_OP_STAT, SecuritiesConstants.OP_STAT_APPROVE);

					// Ayni isin kodu icin hem tanim, hem de duzenleme durumunda
					// iki kayıt olabilir.
					List<VDMKCouponDesc> list = query.list();
					for (int i = 0; i < list.size(); i++) {
						VDMKCouponDesc vdkCouponDesc = list.get(i);
						if (vdkCouponDesc.getFaizOdemeTarihi() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI,
									MKKDateTimeUtil.formatAsMKKDate(vdkCouponDesc.getFaizOdemeTarihi()));
						if (vdkCouponDesc.getFaizOrani() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ORANI, vdkCouponDesc.getFaizOrani().toString());
						if (vdkCouponDesc.getItfaKuru() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_ITFA_KURU, vdkCouponDesc.getItfaKuru().toString());
						if (vdkCouponDesc.getEkOdemeTarihi() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_TARIH, MKKDateTimeUtil.formatAsMKKDate(vdkCouponDesc.getEkOdemeTarihi()));
						if (vdkCouponDesc.getEkOdemeOrani() != null)
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_ORAN, vdkCouponDesc.getEkOdemeOrani().toString());

						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_CP_OBJID, vdkCouponDesc.getObjid());
					}

				} // VDK

			}
			else if (type.equals(PARAM_KEY_TAKSITLI_ITFA_SORGULA)) {
				// Mevcut Taksitli İtfa Bilgileri Listeleniyor
				loadCurrentTaksitliItfaBilgileri(inbag.get(PARAM_KEY_ISIN_OID).toString(), bagout);
			}
			else {
				String purpose = "";
				if (type.equals(PARAM_KEY_APPROVE))
					purpose = SecuritiesConstants.PURPOSE_APPROVE_OST_INFO;
				else if (type.equals(PARAM_KEY_CANCEL))
					purpose = SecuritiesConstants.PURPOSE_CANCEL_OST_INFO;
				else
					ExceptionHandler.throwCSException("İşlem Tanımsız.");

				spout = createMessage(inbag, KSPConstants.KIYMET_TANIMLAMA, purpose);
				spout.put(PARAM_KEY_KIYMET_SINIFI, kiymetSinifi);
				boolean selected = false;
				for (int i = 0; i < inbag.getSize(PARAM_KEY_GUNC_LIST); i++) {
					if (inbag.get(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_SELECTION).toString().equals("1")) {
						selected = true;
						spout.put(PARAM_KEY_OST_OBJID, inbag.get(PARAM_KEY_GUNC_LIST, i, PARAM_KEY_OBJID).toString());
						for (int k = 0; k < inbag.getSize(PARAM_KEY_COUPON_LIST); k++) {
							spout.put(PARAM_KEY_OST_CP_GUNC, k, PARAM_KEY_CP_OBJID, inbag.get(PARAM_KEY_COUPON_LIST, k, PARAM_KEY_CP_OBJID).toString());
							spout.put(PARAM_KEY_OST_CP_GUNC, k, PARAM_KEY_FAIZ_ODEME_TARIHI,
									new MKKDateTime(inbag.get(PARAM_KEY_COUPON_LIST, k, PARAM_KEY_FAIZ_ODEME_TARIHI).toString()).toString());
						}

						for (int k = 0; k < inbag.getSize(PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST); k++) {
							spout.put(PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST, k, PARAM_KEY_TAKSITLI_ITFA_OBJID,
									inbag.get(PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST, k, PARAM_KEY_TAKSITLI_ITFA_OBJID).toString());
						}

						if (type.equals(PARAM_KEY_APPROVE))
							TM68.processTM68_APPROVE(spout);
						else if (type.equals(PARAM_KEY_CANCEL))
							TM68.processTM68_CANCEL(spout);
					}
				}
				if (selected) {
					createSuccessScreenMessage(bagout, spout.getAsString(PARAM_KEY_MESSAGE_ID));
				}
				else {
					createScreenMessage(bagout, "İşlem yapılması için en az bir kayıt seçilmelidir. \nMesaj Id : " + spout.getAsString(PARAM_KEY_MESSAGE_ID));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return bagout;
	}

	@AuroraService(serviceName = AuroraServiceEnum.OST_TM68_GET_ISIN_DIFF, messagePurpose = AuroraPurposeEnum.PURPOSE_OST_TM68_GET_ISIN_DIFF)
	public static CSBag getISINDiffList(CSBag inbag) throws CSException{
		Session session = null;
		CSBag bagout = new CSBag();
		try {
			String kiymetSinifi = inbag.get(PARAM_KEY_KIYMET_SINIFI).toString();
			String isinStr = inbag.get(PARAM_KEY_ISIN).toString();
			String type = inbag.get(PARAM_KEY_PROCESS_TYPE).toString();
			session = HibernateUtil.getSession();
			
			if (type.equals(SecuritiesConstants.DUZELTME)) {
				// ost için karşılaştırmalar
				if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
					if (!SPUtil.existsInCSBagAndNotBlank(inbag, PARAM_KEY_ISIN))
						return bagout;
					OSTDesc main = getMainRecordForOST(isinStr);
					OSTDesc update = updatedRecordForOST(isinStr);
					if(update!=null && main!=null) {
						// isin değeri değişmez olduğu için sadece update nesnesi
						// ile bir isin değeri elde ettim
						Isin isin = session.get(Isin.class, update.getIsinOid());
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
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_SATIS_SEKLI,
								formatPair(main.getIhracTuru(), update.getIhracTuru()));
						// Faiz Dağıtım Oranı
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_PRIM_ORANI,
								new String[] { null != main.getFaizOrani() ? main.getFaizOrani().toString() : "",
										null != update.getFaizOrani() ? update.getFaizOrani().toString() : "" });
						// İtfa Prim Oranı
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_FAIZ_ORANI,
								new String[] { null != main.getFaizDagitimOrani() ? main.getFaizDagitimOrani() : "",
										null != update.getFaizDagitimOrani() ? update.getFaizDagitimOrani() : "" });
						// FOT
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_FAIZ_ORANI_TURU,
								formatPair(main.getFaizOraniTuru(), update.getFaizOraniTuru()));
						
						// Borsa İşlem Sırası
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_BORSA_ISLEM_SIRASI,
								formatPair(main.getBorsaIslemSirasi(), update.getBorsaIslemSirasi()));
						// İhraççı Üye
						Member mainMbr = session.get(Member.class, isin.getMbrIdOid());
						Member updateMbr = session.get(Member.class, isin.getMbrIdOid());
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_IHRACCI_UYE,
								formatPair(mainMbr.getMbrId(), updateMbr.getMbrId()));
						// Kıymet Nevi
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_KIYMET_NEVI,
								formatPair(main.getKiymetNevi(), update.getKiymetNevi()));
						// Kurul Kaydına Alınma Tarihi
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_KURUL_KAYIT_TARIHI,
								new String[] { main.getKurulKayitAlinmaTarihi() == null ? ""
										: MKKDateTimeUtil.formatAsMKKDate(main.getKurulKayitAlinmaTarihi()),
										update.getKurulKayitAlinmaTarihi() == null ? ""
												: MKKDateTimeUtil.formatAsMKKDate(update.getKurulKayitAlinmaTarihi()) });
						// İtfa Kuru
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ITFA_KURU,
								new String[] { null != main.getItfaKuru() ? main.getItfaKuru().toString() : "",
										null != update.getItfaKuru() ? update.getItfaKuru().toString() : "" });
						// Erken İtfa Ödeme Tarihi
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI,
								new String[] { main.getErkenItfaOdemeTarihi() == null ? ""
										: MKKDateTimeUtil.formatAsMKKDate(main.getErkenItfaOdemeTarihi()),
										update.getErkenItfaOdemeTarihi() == null ? ""
												: MKKDateTimeUtil.formatAsMKKDate(update.getErkenItfaOdemeTarihi()) });
						// Erken İtfa Talep Başlama Tarihi
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ERKEN_ITFA_TALEP_BASL,
								new String[] {
										main.getErkenItfaTalepBas() == null ? "" : MKKDateTimeUtil.formatAsMKKDate(main.getErkenItfaTalepBas()),
												update.getErkenItfaTalepBas() == null ? ""
														: MKKDateTimeUtil.formatAsMKKDate(update.getErkenItfaTalepBas()) });
						// Erken İtfa Talep Son Tarihi
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ERKEN_ITFA_TALEP_SON,
								new String[] {
										main.getErkenItfaTalepSon() == null ? "" : MKKDateTimeUtil.formatAsMKKDate(main.getErkenItfaTalepSon()),
												update.getErkenItfaTalepSon() == null ? ""
														: MKKDateTimeUtil.formatAsMKKDate(update.getErkenItfaTalepSon()) });
						// Erken İtfa Oranı
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ERKEN_ITFA_ORANI,
								new String[] { null != main.getErkenItfaOrani() ? main.getErkenItfaOrani().toString() : "",
										null != update.getErkenItfaOrani() ? update.getErkenItfaOrani().toString() : "" });
						// Açıklama
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ACIKLAMA,
								formatPair(main.getAciklama(), update.getAciklama()));
						// İhraç Gerçekleşen Ülke
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_IHRAC_GERCEKLESEN_ULKE,
								formatPair(main.getIhracGerceklesenUlke(), update.getIhracGerceklesenUlke()));
						// Merkezi Saklamacı
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_MERKEZI_SAKLAMACI,
								formatPair(main.getMerkeziSaklamaci(), update.getMerkeziSaklamaci()));
						
						
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_IS_COLL_ASET_TYPE_VALUE, formatPair(main.getIsCollAsetTypeValue(), update.getIsCollAsetTypeValue()));
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_FLOAT_RATE_REF, formatPair(main.getFloatRateRef(), update.getFloatRateRef()));
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_COLL_RATE, formatPair(main.getCollRate(), update.getCollRate()));
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_COLL_ASET_TYPE, formatPair(main.getCollAsetType(), update.getCollAsetType()));
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_COLL_MANAGER, formatPair(main.getCollManager(), update.getCollManager()));	
					}else {
						MkkLogger.log(MkkLevel.WARN, "getMainRecordForOST and updatedRecordForOST methods return is null");
					}

				}
				else if (kiymetSinifi.equals("Fon")) {

					if (!SPUtil.existsInCSBagAndNotBlank(inbag, PARAM_KEY_ISIN))
						return bagout;
					FonDesc main = getMainRecordForFon(isinStr);
					FonDescEntry update = updatedRecordForFon(isinStr);

					// isin değeri değişmez olduğu için sadece update nesnesi
					// ile bir isin değeri elde ettim
					if (null != update) {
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
							                ? SecuritiesUtil.getCurrCode(isinMic.getCurrCode()).getCurrencyCode()
							                : "",
							                StringUtils.isNotBlank(isinMic.getCurrCode())
							                        ? SecuritiesUtil.getCurrCode(isinMic.getCurrCode()).getCurrencyCode()
							                        : ""));
						}

						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_IHRAC_TARIHI,
						        new String[] { isin.getExportDate() == null ? "" : MKKDateTimeUtil.formatAsMKKDate(isin.getExportDate()),
						                isin.getExportDate() == null ? "" : MKKDateTimeUtil.formatAsMKKDate(isin.getExportDate()) });

						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_VADESI,
						        new String[] { null != isin.getVadesi() ? isin.getVadesi() : "",
						                null != isin.getVadesi() ? isin.getVadesi() : "" });
					}
				}
				else { // vdmk için karşılaştırmalar
					if (!SPUtil.existsInCSBagAndNotBlank(inbag, PARAM_KEY_ISIN))
						return bagout;
					VDMKDesc main = getMainRecordForVDMK(isinStr);
					VDMKDesc update = updatedRecordForVDMK(isinStr);

					Isin isin = session.get(Isin.class, update.getIsinOid());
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
							formatPair(isin.getOdemeTuru(), isin.getOdemeTuru()));

					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_KUPON_SAYISI,
							formatPair(null != isin.getKuponSayisi() ? isin.getKuponSayisi().toString() : "",
									null != isin.getKuponSayisi() ? isin.getKuponSayisi().toString() : ""));

					// Döviz Kodu
					if (null != isinMic) {
						putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_DOVIZ_KODU,
								formatPair(StringUtils.isNotBlank(isinMic.getCurrCode())
										? SecuritiesUtil.getCurrCode(isinMic.getCurrCode()).getCurrencyCode() : "",
										StringUtils.isNotBlank(isinMic.getCurrCode())
												? SecuritiesUtil.getCurrCode(isinMic.getCurrCode()).getCurrencyCode() : ""));
					}
					// Faiz Dağıtım Oranı
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_PRIM_ORANI,
							new String[] { null != main.getFaizOrani() ? main.getFaizOrani().toString() : "",
									null != update.getFaizOrani() ? update.getFaizOrani().toString() : "" });
					// İtfa Pirim Oranı
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_FAIZ_ORANI,
							new String[] { null != main.getFaizDagitimOrani() ? main.getFaizDagitimOrani() : "",
									null != update.getFaizDagitimOrani() ? update.getFaizDagitimOrani() : "" });
					// FOT
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_FAIZ_ORANI_TURU,
							formatPair(main.getFaizOraniTuru(), update.getFaizOraniTuru()));

					// Borsa İşlem Sırası
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_BORSA_ISLEM_SIRASI,
							formatPair(main.getBorsaIslemSirasi(), update.getBorsaIslemSirasi()));
					// İhraççı Üye
					Member mainMbr = session.get(Member.class, isin.getMbrIdOid());
					Member updateMbr = session.get(Member.class, isin.getMbrIdOid());
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_IHRACCI_UYE,
							formatPair(mainMbr.getMbrId(), updateMbr.getMbrId()));
					// Kıymet Nevi
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_KIYMET_NEVI,
							formatPair(main.getKiymetNevi(), update.getKiymetNevi()));
					// Kurul Kaydına Alınma Tarihi
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_KURUL_KAYIT_TARIHI,
							new String[] { main.getKurulKayitAlinmaTarihi() == null ? ""
									: MKKDateTimeUtil.formatAsMKKDate(main.getKurulKayitAlinmaTarihi()),
									update.getKurulKayitAlinmaTarihi() == null ? ""
											: MKKDateTimeUtil.formatAsMKKDate(update.getKurulKayitAlinmaTarihi()) });
					// İtfa Kuru
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ITFA_KURU,
							new String[] { null != main.getItfaKuru() ? main.getItfaKuru().toString() : "",
									null != update.getItfaKuru() ? update.getItfaKuru().toString() : "" });
					// Erken İtfa Ödeme Tarihi
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI,
							new String[] { main.getErkenItfaOdemeTarihi() == null ? ""
									: MKKDateTimeUtil.formatAsMKKDate(main.getErkenItfaOdemeTarihi()),
									update.getErkenItfaOdemeTarihi() == null ? ""
											: MKKDateTimeUtil.formatAsMKKDate(update.getErkenItfaOdemeTarihi()) });
					// Erken İtfa Talep Başlama Tarihi
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ERKEN_ITFA_TALEP_BASL,
							new String[] {
									main.getErkenItfaTalepBas() == null ? "" : MKKDateTimeUtil.formatAsMKKDate(main.getErkenItfaTalepBas()),
									update.getErkenItfaTalepBas() == null ? ""
											: MKKDateTimeUtil.formatAsMKKDate(update.getErkenItfaTalepBas()) });
					// Erken İtfa Talep Son Tarihi
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ERKEN_ITFA_TALEP_SON,
							new String[] {
									main.getErkenItfaTalepSon() == null ? "" : MKKDateTimeUtil.formatAsMKKDate(main.getErkenItfaTalepSon()),
									update.getErkenItfaTalepSon() == null ? ""
											: MKKDateTimeUtil.formatAsMKKDate(update.getErkenItfaTalepSon()) });
					// Erken İtfa Oranı
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ERKEN_ITFA_ORANI,
							new String[] { null != main.getErkenItfaOrani() ? main.getErkenItfaOrani().toString() : "",
									null != update.getErkenItfaOrani() ? update.getErkenItfaOrani().toString() : "" });
					// Açıklama
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_ACIKLAMA,
							formatPair(main.getAciklama(), update.getAciklama()));
					// İhraç Gerçekleşen Ülke
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_IHRAC_GERCEKLESEN_ULKE,
							formatPair(main.getIhracGerceklesenUlke(), update.getIhracGerceklesenUlke()));
					// Merkezi Saklamacı
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_MERKEZI_SAKLAMACI,
							formatPair(main.getMerkeziSaklamaci(), update.getMerkeziSaklamaci()));
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_KURUCU_KURULUS,
							formatPair(main.getKurucuKurulus(), update.getKurucuKurulus()));
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_YETKILI_KURULUS,
							formatPair(main.getYetkiliKurulus(), update.getYetkiliKurulus()));
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_FON_UNVANI,
							formatPair(main.getFonUnvani(), update.getFonUnvani()));
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_GARANTOR_FLAG,
							formatPair(main.getGarantorFlag(), update.getGarantorFlag()));
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_GARANTOR,
							formatPair(main.getGarantorFlag(), update.getGarantor()));
					
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_IS_COLL_ASET_TYPE_VALUE, formatPair(main.getIsCollAsetTypeValue(), update.getIsCollAsetTypeValue()));
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_FLOAT_RATE_REF, formatPair(main.getFloatRateRef(), update.getFloatRateRef()));
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_COLL_RATE, formatPair(main.getCollRate(), update.getCollRate()));
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_COLL_ASET_TYPE, formatPair(main.getCollAsetType(), update.getCollAsetType()));
					putIntoOutbag(bagout, PARAM_KEY_DIFF_TABLE, PARAM_KEY_COLL_MANAGER, formatPair(main.getCollManager(), update.getCollManager()));
					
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
	private static DIBSDesc getDibsRecord(String isin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryStr = new StringBuilder("select dibsDesc from DIBSDesc dibsDesc, Isin isin where  isin.objid=dibsDesc.isinOid and isin.isin=:isin");
			Query<DIBSDesc> query = session.createQuery(queryStr.toString());
			query.setParameter(QUERY_PARAM_ISIN, isin);
			List<DIBSDesc> list = query.list();
			if (!list.isEmpty()) {
				return list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	private static OSTDesc getMainRecordForOST(String isin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			DIBSDesc dibsDesc = getDibsRecord(isin);
			if (dibsDesc != null) {
				return session.get(OSTDesc.class, dibsDesc.getOstDescOid());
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
			StringBuilder queryStr = new StringBuilder("select fonDesc from FonDesc fonDesc where fonDesc.isin.isin=:isin");
			Query<FonDesc> query = session.createQuery(queryStr.toString());
			query.setParameter(QUERY_PARAM_ISIN, isin);
			List<FonDesc> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings({ "unchecked" })
	private static VDMKDesc getMainRecordForVDMK(String isin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select vdmkDesc                      ");
			queryBuilder.append("    from VDMKDesc vdmkDesc, Isin isin  ");
			queryBuilder.append("   where vdmkDesc.opStat = :status     ");
			queryBuilder.append("     and isin.objid=vdmkDesc.isinOid   ");
			queryBuilder.append("     and isin.isin=:isin               ");	
			queryBuilder.append("     and vdmkDesc.opType=:opType       ");
			
			Query<VDMKDesc> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_STATUS, SecuritiesConstants.OP_STAT_APPROVE);
			query.setParameter(QUERY_PARAM_ISIN, isin);
			query.setParameter(QUERY_PARAM_OP_TYPE, SecuritiesConstants.OP_TYPE_A);
			List<VDMKDesc> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings({ "unchecked" })
	private static OSTDesc updatedRecordForOST(String isin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select ostDesc                       ");
			queryBuilder.append("    from OSTDesc ostDesc, Isin isin    ");
			queryBuilder.append("   where ostDesc.opStat = :status      ");
			queryBuilder.append("     and isin.objid=ostDesc.isinOid    ");
			queryBuilder.append("     and isin.isin=:isin               ");	
			queryBuilder.append("     and ostDesc.opType=:opType        ");
			
			Query<OSTDesc> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_STATUS, SecuritiesConstants.OP_STAT_ENTRY);
			query.setParameter(QUERY_PARAM_ISIN, isin);
			query.setParameter(QUERY_PARAM_OP_TYPE, SecuritiesConstants.OP_TYPE_UPDATE);
			List<OSTDesc> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings({ "unchecked" })
	private static FonDescEntry updatedRecordForFon(String isin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select entry                        ");
			queryBuilder.append("  from FonDescEntry entry            ");
			queryBuilder.append(" where entry.opStat =:opStat         ");
			queryBuilder.append("   and entry.isin.isin=:isin         ");
			queryBuilder.append("   and entry.opType=:opType          ");
			queryBuilder.append("   and entry.approveMsgIdOid is null ");
			queryBuilder.append("   and entry.cancelMsgIdOid is null  ");
					
			Query<FonDescEntry> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_OP_STAT, SecuritiesConstants.OP_TYPE_A);
			query.setParameter(QUERY_PARAM_ISIN, isin);
			query.setParameter(QUERY_PARAM_OP_TYPE, SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS);
			List<FonDescEntry> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings({ "unchecked" })
	private static VDMKDesc updatedRecordForVDMK(String isin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select vdmkDesc                      ");
			queryBuilder.append("   from VDMKDesc vdmkDesc, Isin isin  ");
			queryBuilder.append("  where vdmkDesc.opStat in ('GN')     ");
			queryBuilder.append("    and isin.objid=vdmkDesc.isinOid   ");
			queryBuilder.append("    and isin.isin=:isin               ");
			queryBuilder.append("    and vdmkDesc.opType=:opType       ");
			
			Query<VDMKDesc> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISIN, isin);
			query.setParameter(QUERY_PARAM_OP_TYPE, SecuritiesConstants.OP_TYPE_A);
			List<VDMKDesc> list = query.list();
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

		if (isCurrentEmpty) {
			if (isCandidateEmpty)
				return new String[] { "", "" };
			else
				return new String[] { "", candidateVal };
		}
		else {
			if (isCandidateEmpty)
				return new String[] { currentVal, SILINDI };
			else {
				if (candidateVal.equals(currentVal))
					return new String[] { currentVal, "" };
				else
					return new String[] { currentVal, candidateVal };
			}
		}
	}


	private static final String SILINDI = "SİLİNDİ";

	@SuppressWarnings("unchecked")
	public static CSBag loadTaksitliItfaBilgileri(String isinOid, CSBag outBag) throws CSException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String sqlStr = "select taksitliItfaEntries from TaksitliItfaEntries taksitliItfaEntries where taksitliItfaEntries.isinOid = :isinOid and taksitliItfaEntries.opStat in (:opStatList)";
			Query<TaksitliItfaEntries> query = session.createQuery(sqlStr);
			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
			query.setParameterList(QUERY_PARAM_OP_STAT_LIST, new String[] { SecuritiesConstants.OP_STAT_ENTRY, SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS });

			List<TaksitliItfaEntries> list = query.list();
			TaksitliItfaEntries taksitliItfaEntries;
			for (int i = 0; i < list.size(); i++) {
				taksitliItfaEntries = list.get(i);
				outBag.put(PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_OBJID, taksitliItfaEntries.getObjid());
				outBag.put(PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI, MKKDateTimeUtil.formatAsMKKDate(taksitliItfaEntries.getOdemeTarihi()));
				outBag.put(PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_ORANI, String.valueOf(taksitliItfaEntries.getOdemeOrani()));
				outBag.put(PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_DOVIZ_KURU, String.valueOf(taksitliItfaEntries.getOdemeDovizKuru()));
				outBag.put(PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_MIKTARI, String.valueOf(taksitliItfaEntries.getOdemeMiktari()));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	public static CSBag loadCurrentTaksitliItfaBilgileri(String isinOid, CSBag outBag) throws CSException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String sqlStr = "select taksitliItfa from TaksitliItfa taksitliItfa where taksitliItfa.isinOid = :isinOid";
			Query<TaksitliItfa> query = session.createQuery(sqlStr);
			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);

			List<TaksitliItfa> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				TaksitliItfa taksitliItfa = list.get(i);
				outBag.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_OBJID, taksitliItfa.getObjid());
				outBag.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI, MKKDateTimeUtil.formatAsMKKDate(taksitliItfa.getOdemeTarihi()));
				outBag.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_ORANI, String.valueOf(taksitliItfa.getOdemeOrani()));
				outBag.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_DOVIZ_KURU, String.valueOf(taksitliItfa.getOdemeDovizKuru()));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}