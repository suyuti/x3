/*
 * Created on 30.May.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dibs.internal;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.dibs.orm.DIBSAnuiteDesc;
import tr.com.mkk.ksp.dibs.orm.DIBSCoupon;
import tr.com.mkk.ksp.dibs.orm.DIBSCouponGuncelleme;
import tr.com.mkk.ksp.dibs.orm.DIBSDepoDevirListesi;
import tr.com.mkk.ksp.dibs.orm.DIBSDesc;
import tr.com.mkk.ksp.dibs.orm.DIBSGuncelleme;
import tr.com.mkk.ksp.dibs.orm.DIBSTuru;
import tr.com.mkk.ksp.dibs.orm.DibsASTradeOrders;
import tr.com.mkk.ksp.dibs.orm.DibsTCMBMKKBakiye;
import tr.com.mkk.ksp.erec.orm.GmsCouponDesc;
import tr.com.mkk.ksp.erec.orm.GmsDesc;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.securities.orm.DBACouponDesc;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.TaksitliItfa;
import tr.com.mkk.ksp.securities.orm.VDMKCouponDesc;
import tr.com.mkk.ksp.securities.orm.VDMKDesc;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Dibs)
public class DIBSUtil extends DIBSConstants implements ErrorConstants {

	/**
	 * Kiymet Tipi OST olan tum DIBS_COUPON ve ISIN bigilerini döner. Service Adı : DIBS_MENKULKIYMET_GET_DIBSCOUPON_AND_ISINS_FOR_WEB
	 * 
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSCOUPON_AND_ISINS_FOR_WEB)
	public SP getDibsCpAndIsinsForWEB(SP spIn) throws KSPException {
		SP spOut = new SP();

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;
		StringBuilder buffer = new StringBuilder();

		int i = 0;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			buffer.append(" SELECT " +
					"'ITFA' AS odeme_turu, " + // 1
					"i.isin, " + // 2
					"i.isin_desc AS hisse_adi, " + // 3
					"od.faiz_orani, " + // 4
					(spIn.existsKey("FROM_IVR") ? "to_char(i.vadesi,'YYYY/MM/DD') AS odeme_tarihi, " : "i.vadesi AS odeme_tarihi, ") + // 5
					"sc.sec_class_desc," + // 6
					"i.ivr_code, " + // 7
					"od.IHRAC_TURU , " + // 8
					"I.ODEME_TURU as odeme_cinsi,  " + // 9
					"od.kiymet_nevi, " + // 10
					"od.ihrac_tarihi, " + // 11
					"od.faiz_orani_turu, " + // 12
					"od.erken_itfa_odeme_tarihi, " + // 13
					"i.kupon_sayisi,  " + // 14
					"m.title AS mbr_title," + // 15
					"m.mbr_id"); // 16
			buffer.append("   FROM dibs_desc dd, ");
			buffer.append("        isins i, ");
			buffer.append("        members m, ");
			buffer.append("        mbr_issue_class mbic, ");
			buffer.append("        sec_types st, ");
			buffer.append("        ost_desc od,        ");
			buffer.append("        sec_classes sc ");
			buffer.append("  WHERE dd.record_status = 'A' ");
			buffer.append("    AND i.record_status = 'A' ");
			buffer.append("    AND m.record_status = 'A' ");
			buffer.append("    AND mbic.record_status = 'A' ");
			buffer.append("    AND st.record_status = 'A' ");
			buffer.append("    AND od.record_status = 'A'    ");
			buffer.append("    AND sc.record_status = 'A' ");
			buffer.append("    AND sc.sec_class_code = 'OST' ");
			buffer.append("    AND sc.objid = st.sec_class_code_oid   ");
			buffer.append("    AND mbic.mbr_id_oid = m.objid ");
			buffer.append("    AND mbic.TEST = 'N' ");
			buffer.append("    AND dd.isin_oid = i.objid ");
			buffer.append("    AND i.mbr_id_oid = m.objid ");
			buffer.append("    AND i.det_class_code = st.sec_type_code ");
			buffer.append("    AND dd.ostdesc_oid = od.objid ");
			buffer.append(
					"    AND m.custd_class not like ('%,5,%') and m.custd_class not like ('5,%')  and m.custd_class not like ('%,5') and m.custd_class !='5' ");
			if (spIn.existsAndNotBlank("ISIN"))
				buffer.append("    AND i.isin = ? ");
			if (spIn.existsAndNotBlank("START_DATE"))
				buffer.append("  and i.vadesi >= to_date(?,'YYYYMMDD') ");
			if (spIn.existsAndNotBlank("END_DATE"))
				buffer.append("  and i.vadesi <= to_date(?,'YYYYMMDD') ");
			buffer.append(" UNION ALL ");
			buffer.append(" SELECT  " +
					"'KUPON' AS odeme_turu, " + // 1
					"i.isin, " + // 2
					"i.isin_desc AS hisse_adi, " + // 3
					"dc.faiz_orani, " + // 4
					(spIn.existsKey("FROM_IVR") ? "to_char(dc.faiz_odeme_tarihi,'YYYY/MM/DD') AS odeme_tarihi, " : "dc.faiz_odeme_tarihi AS odeme_tarihi, ") + // 5
					"sc.sec_class_desc AS kiymet_turu," + // 6
					"i.ivr_code,  " + // 7
					"od.IHRAC_TURU , " + // 8
					"I.ODEME_TURU as odeme_cinsi,   " + // 9
					"od.kiymet_nevi, " + // 10
					"od.ihrac_tarihi, " + // 11
					"od.faiz_orani_turu, " + // 12
					"od.erken_itfa_odeme_tarihi, " + // 13
					"i.kupon_sayisi,  " + // 14
					"m.title AS mbr_title," + // 15
					"m.mbr_id"); // 16
			buffer.append("   FROM dibs_desc dd, ");
			buffer.append("        isins i, ");
			buffer.append("        members m, ");
			buffer.append("        mbr_issue_class mbic, ");
			buffer.append("        sec_types st, ");
			buffer.append("        ost_desc od,        ");
			buffer.append("        sec_classes sc, ");
			buffer.append("        dibs_coupons dc ");
			buffer.append("  WHERE dd.record_status = 'A' ");
			buffer.append("    AND i.record_status = 'A' ");
			buffer.append("    AND m.record_status = 'A' ");
			buffer.append("    AND mbic.record_status = 'A' ");
			buffer.append("    AND st.record_status = 'A' ");
			buffer.append("    AND od.record_status = 'A' ");
			buffer.append("    AND sc.record_status = 'A' ");
			buffer.append("    AND dc.record_status = 'A' ");
			buffer.append("    AND sc.sec_class_code = 'OST' ");
			buffer.append("    AND sc.objid = st.sec_class_code_oid ");
			buffer.append("    AND i.objid = dc.isin_oid ");
			buffer.append("    AND mbic.mbr_id_oid = m.objid ");
			buffer.append("    AND mbic.TEST = 'N' ");
			buffer.append("    AND dd.isin_oid = i.objid ");
			buffer.append("    AND i.mbr_id_oid = m.objid ");
			buffer.append("    AND i.det_class_code = st.sec_type_code ");
			buffer.append("    AND dd.ostdesc_oid = od.objid ");
			buffer.append(
					"    AND m.custd_class not like ('%,5,%') and m.custd_class not like ('5,%')  and m.custd_class not like ('%,5') and m.custd_class !='5' ");
			if (spIn.existsAndNotBlank("ISIN"))
				buffer.append("    AND i.isin = ? ");
			if (spIn.existsAndNotBlank("START_DATE"))
				buffer.append("  and i.vadesi >= to_date(?,'YYYYMMDD') ");
			if (spIn.existsAndNotBlank("END_DATE"))
				buffer.append("  and i.vadesi <= to_date(?,'YYYYMMDD') ");

			int index = 1;
			stmt = conn.prepareStatement(buffer.toString());
			for (int j = 0; j < 2; j++) {
				if (spIn.existsAndNotBlank("ISIN")) {
					stmt.setString(index++, spIn.getAsString("ISIN"));
				}
				if (spIn.existsAndNotBlank("START_DATE"))
					stmt.setString(index++, spIn.getAsString("START_DATE"));
				if (spIn.existsAndNotBlank("END_DATE"))
					stmt.setString(index++, spIn.getAsString("END_DATE"));
			}

			result = stmt.executeQuery();

			while (result.next()) {
				spOut.put("TABLE", i, "ODEME_TURU", result.getString(1));
				spOut.put("TABLE", i, "KIYMET", result.getString(2));
				spOut.put("TABLE", i, "HISSE_ADI", result.getString(3));
				spOut.put("TABLE", i, "FAIZ_ORANI", result.getBigDecimal(4));
				spOut.put("TABLE", i, "ODEME_TARIHI", result.getString(5));
				spOut.put("TABLE", i, "KIYMET_TURU", result.getString(6));
				spOut.put("TABLE", i, "IVR_KODU", result.getString(7));
				spOut.put("TABLE", i, "IHRAC_TURU", result.getString(8));
				spOut.put("TABLE", i, "ODEME_CINSI", result.getString(9));
				spOut.put("TABLE", i, "KIYMET_NEVI", result.getString(10));
				spOut.put("TABLE", i, "IHRAC_TARIHI", result.getString(11));
				spOut.put("TABLE", i, "FAIZ_ORANI_TURU", result.getString(12));
				spOut.put("TABLE", i, "ERKEN_ITFA_ODEME_TARIHI", result.getString(13));
				spOut.put("TABLE", i, "KUPON_SAYISI", result.getString(14));
				spOut.put("TABLE", i, "MBR_TITLE", result.getString(15));
				spOut.put("TABLE", i, "MBR_ID", result.getString(16));
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		return spOut;
	}

	/**
	 * Kiymet Tipi OST olan tum DIBS ödeme bilgiler Service Adı : DIBS_MENKULKIYMET_GET_DIBS_BILGI_FOR_WEB
	 * 
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBS_BILGI_FOR_WEB)
	public SP getDibsBilgiForWEB(SP spIn) throws KSPException {
		SP spOut = new SP();

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;
		StringBuilder buffer = new StringBuilder();

		int i = 0;

		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			buffer.append(" SELECT i.isin, 'ITFA' , st.sec_type_desc, od.kiymet_nevi, ");
			buffer.append("        od.ihrac_tarihi, od.ihrac_turu, m.mbr_id, i.isin_desc, i.vadesi, ");
			buffer.append("        i.odeme_turu, od.faiz_orani, od.faiz_orani_turu, i.kupon_sayisi,  ");
			buffer.append("        od.erken_itfa_odeme_tarihi, m.title,i.ivr_code ");
			buffer.append("   FROM dibs_desc dd, ");
			buffer.append("        isins i, ");
			buffer.append("        members m, ");
			buffer.append("        mbr_issue_class mbic, ");
			buffer.append("        sec_types st, ");
			buffer.append("        ost_desc od, ");
			buffer.append("        sec_classes sc ");
			buffer.append("  WHERE dd.record_status = 'A' ");
			buffer.append("    AND i.record_status = 'A' ");
			buffer.append("    AND m.record_status = 'A' ");
			buffer.append("    AND mbic.record_status = 'A' ");
			buffer.append("    AND st.record_status = 'A' ");
			buffer.append("    AND od.record_status = 'A' ");
			buffer.append("    AND sc.record_status = 'A' ");
			buffer.append("    AND sc.sec_class_code = 'OST' ");
			buffer.append("    AND sc.objid = st.sec_class_code_oid ");
			buffer.append("    AND mbic.mbr_id_oid = m.objid ");
			buffer.append("    AND mbic.TEST = 'N' ");
			buffer.append("    AND dd.isin_oid = i.objid ");
			buffer.append("    AND i.mbr_id_oid = m.objid ");
			buffer.append("    AND i.det_class_code = st.sec_type_code ");
			buffer.append("    AND dd.ostdesc_oid = od.objid ");
			buffer.append("    AND m.custd_class != 5 ");

			if (spIn.existsAndNotBlank("START_DATE"))
				buffer.append("    AND i.vadesi >= to_date(?,'YYYYMMDD') ");
			if (spIn.existsAndNotBlank("END_DATE"))
				buffer.append("    AND i.vadesi <= to_date(?,'YYYYMMDD') ");
			if (spIn.existsAndNotBlank("MBR_ID"))
				buffer.append("    AND m.mbr_id = ? ");
			if (spIn.existsAndNotBlank("MBR_TITLE"))
				buffer.append("    AND m.title like ? ");

			stmt = conn.prepareStatement(buffer.toString());
			int index = 0;
			if (spIn.existsAndNotBlank("START_DATE"))
				stmt.setString(++index, spIn.getAsString("START_DATE"));
			if (spIn.existsAndNotBlank("END_DATE"))
				stmt.setString(++index, spIn.getAsString("END_DATE"));
			if (spIn.existsAndNotBlank("MBR_ID"))
				stmt.setString(++index, spIn.getAsString("MBR_ID"));
			if (spIn.existsAndNotBlank("MBR_TITLE"))
				stmt.setString(++index, "%" + spIn.getAsString("MBR_TITLE") + "%");

			result = stmt.executeQuery();

			while (result.next()) {
				spOut.put("TABLE", i, "KIYMET", result.getString(1));
				spOut.put("TABLE", i, "ODEME_TIPI", result.getString(2));
				spOut.put("TABLE", i, "KIYMET_TURU", result.getString(3));
				spOut.put("TABLE", i, "KIYMET_NEVI", result.getString(4));
				spOut.put("TABLE", i, "IHRAC_TARIHI", result.getString(5));
				spOut.put("TABLE", i, "IHRAC_TURU", result.getString(6));
				spOut.put("TABLE", i, "IHRACCI_UYE", result.getString(7));
				spOut.put("TABLE", i, "KIYMET_ADI", result.getString(8));
				spOut.put("TABLE", i, "VADE", result.getString(9));
				spOut.put("TABLE", i, "ODEME_TURU", result.getString(10));
				spOut.put("TABLE", i, "FAIZ_ORANI", result.getString(11));
				spOut.put("TABLE", i, "FAIZ_ORANI_TURU", result.getString(12));
				spOut.put("TABLE", i, "KUPON_SAYISI", result.getString(13));
				spOut.put("TABLE", i, "ERKEN_ITFA_ODEME_TARIHI", result.getString(14));
				spOut.put("TABLE", i, "MBR_TITLE", result.getString(15));
				spOut.put("TABLE", i, "IVR_KODU", result.getString(16));
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		return spOut;
	}

	/**
	 * ISIN_OID verilen DIBS_DESC kaydı bigilerini döner. Service Adı : DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID
	 * 
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID)
	public SP getDibsDescByIsinOid(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dd from DIBSDesc dd " +
					"where dd.isinOid = :isinOid ");
			query.setParameter("isinOid", spin.getAsString("ISIN_OID"));
			List list = query.list();
			int size = list.size();
			DIBSDesc dibsDsc;
			if (size == 0 && spin.existsKey("CHECK_FROM_TM10_TM11"))
				return new SP();
			if (size > 0)
				dibsDsc = (DIBSDesc) list.get(0);
			else
				throw new KSPException(ErrorConstants.TM560_errorCode, "DIBSDesc tablosunda ilgili kıymet koduna ait kayıt bulunamadı.");
			Isin isin = session.get(Isin.class, spin.getAsString("ISIN_OID"));
			spout.put("OBJID", dibsDsc.getObjid());
			if (dibsDsc.getOstDescOid() == null) {
				if (dibsDsc.getDibsTuru() != null) {
					DIBSTuru dt = DIBSUtil.getDibsTuruByOid(dibsDsc.getDibsTuru());
					spout.put("DIBS_TURU", dt.getDibsTuruCode());
					spout.put("DIBS_TURU_DOVIZ_ENDEKS", dt.getDovizeEndeksli());
				}
				else {
					spout.put("DIBS_TURU", "");
					spout.put("DIBS_TURU_DOVIZ_ENDEKS", "0");
				}
			}
			else {
				spout.put("DIBS_TURU_DOVIZ_ENDEKS", "DE".equals(isin.getOdemeTuru()) ? "1" : "0");
				spout.put("DIBS_TURU", "");
			}

			if (dibsDsc.getItfaKuru() != null)
				spout.put("ITFA_KURU", dibsDsc.getItfaKuru().toString());
			else
				spout.put("ITFA_KURU", "");
			spout.put("FAIZ_ORANI_DEGISMEZI", dibsDsc.getFaizOraniDegismezi());
			spout.put("FAIZ_ORANI", dibsDsc.getFaizOrani());
			spout.put("HESAPLANMIS_FAIZ_ORANI", dibsDsc.getFaizOrani() != null
					? dibsDsc.getFaizOrani().divide(new BigDecimal(100), 8, BigDecimal.ROUND_UNNECESSARY) : BigDecimal.valueOf(0));
			spout.put("KIYMET_NEVI", dibsDsc.getKiymetNevi());
			spout.put("OST_DESC_OID", dibsDsc.getOstDescOid());
			HibernateUtil.evict(isin);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	/**
	 * Service Adı : DIBS_MENKULKIYMET_GET_DIBSTURU_BY_DOVIZENDEKS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static SP getDibsTuruByDovizEndeks(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dt from DIBSTuru dt " +
					"where dt.dovizeEndeksli = :dovizeEndeksli ");
			query.setParameter("dovizeEndeksli", spin.getAsString("DOVIZ_ENDEKS"));
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				DIBSTuru dt = (DIBSTuru) list.get(i);
				spout.put("DIBS_TURU_LIST", i, "CODE", dt.getDibsTuruCode());
				spout.put("DIBS_TURU_LIST", i, "DESC", dt.getDibsTuruDesc());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * DIBS_MENKUL_KIYMET_DELETE_DIBS_RECORDS_BY_ISIN_OID
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_MENKUL_KIYMET_DELETE_DIBS_RECORDS_BY_ISIN_OID)
	public SP deleteDibsRecordsByIsinOid(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			// DIBSDesc
			Query<?> query = session.createQuery("select dd from DIBSDesc dd " +
					"where dd.isinOid = :isinOid");
			query.setParameter("isinOid", spin.getAsString("ISIN_OID"));
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				DIBSDesc dd = (DIBSDesc) list.get(i);
				dd.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(dd);
			}
			session.flush();
			// DIBSGuncelleme
			query = session.createQuery("select dg from DIBSGuncelleme dg " +
					"where dg.isinOid = :isinOid");
			query.setParameter("isinOid", spin.getAsString("ISIN_OID"));
			list = query.list();
			for (int i = 0; i < list.size(); i++) {
				DIBSGuncelleme dg = (DIBSGuncelleme) list.get(i);
				dg.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(dg);
			}
			session.flush();
			// DIBSCoupon
			query = session.createQuery("select dc from DIBSCoupon dc " +
					"where dc.isinOid = :isinOid");
			query.setParameter("isinOid", spin.getAsString("ISIN_OID"));
			list = query.list();
			for (int i = 0; i < list.size(); i++) {
				DIBSCoupon dc = (DIBSCoupon) list.get(i);
				dc.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(dc);
			}
			session.flush();
			// DIBSCouponGuncelleme
			query = session.createQuery("select dcg from DIBSCouponGuncelleme dcg " +
					"where dcg.isinOid = :isinOid");
			query.setParameter("isinOid", spin.getAsString("ISIN_OID"));
			list = query.list();
			for (int i = 0; i < list.size(); i++) {
				DIBSCouponGuncelleme dcg = (DIBSCouponGuncelleme) list.get(i);
				dcg.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(dcg);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBS_COUPONS_BY_SECCLASS_FAIZODEME_TARIHI)
	public SP getDibsCouponsBySecClassFaizOdemeTarihi(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dc from DIBSCoupon dc " +
					"where dc.faizOdemeTarihi = to_date(:faizOdemeTarihi, 'yyyymmdd') " +
					"and dc.faizOdemeTarihi is not null ");
			query.setParameter("faizOdemeTarihi", spin.getAsString("FAIZ_ODEME_TARIHI"));
			List list = query.list();
			int index = 0;
			for (int i = 0; i < list.size(); i++) {
				DIBSCoupon dc = (DIBSCoupon) list.get(i);
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				temp.put("ISIN_OID", dc.getIsinOid());
				temp = ServiceExecuter.execute(temp);

				if (temp.getAsString("SEC_CLASS_CODE").equals(spin.getAsString("SEC_CLASS_CODE"))) {
					spout.put("DC_LIST", index, "ISIN_OID", dc.getIsinOid());
					spout.put("DC_LIST", index, "FAIZ_ODEME_TARIHI", MKKDateTimeUtil.formatAsMKKDate(dc.getFaizOdemeTarihi()));
					index++;
				}
				HibernateUtil.evict(dc);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBS_COUPONS_BY_SECCLASS_EKODEME_TARIHI)
	public SP getDibsCouponsBySecClassEkOdemeTarihi(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dc from DIBSCoupon dc " +
					"where dc.ekOdemeTarihi = to_date(:ekOdemeTarihi, 'yyyymmdd') " +
					"and dc.ekOdemeTarihi is not null ");
			query.setParameter("ekOdemeTarihi", spin.getAsString("EK_ODEME_TARIHI"));
			List list = query.list();
			int index = 0;
			for (int i = 0; i < list.size(); i++) {
				DIBSCoupon dc = (DIBSCoupon) list.get(i);
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				temp.put("ISIN_OID", dc.getIsinOid());
				temp = ServiceExecuter.execute(temp);

				if (temp.getAsString("SEC_CLASS_CODE").equals(spin.getAsString("SEC_CLASS_CODE"))) {
					spout.put("DC_LIST", index, "ISIN_OID", dc.getIsinOid());
					spout.put("DC_LIST", index, "FAIZ_ODEME_TARIHI", MKKDateTimeUtil.formatAsMKKDate(dc.getFaizOdemeTarihi()));
					spout.put("DC_LIST", index, "EK_ODEME_ORAN", dc.getEkOdemeOrani());
					index++;
				}
				HibernateUtil.evict(dc);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_VDMK_COUPONS_BY_SECCLASS_EKODEME_TARIHI)
	public SP getVDMKCouponsBySecClassEkOdemeTarihi(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select vcd from VDMKCouponDesc vcd " +
					"where vcd.ekOdemeTarihi = to_date(:ekOdemeTarihi, 'yyyymmdd') " +
					"and vcd.opType = 'A' " +
					"and vcd.ekOdemeTarihi is not null ");
			query.setParameter("ekOdemeTarihi", spin.getAsString("EK_ODEME_TARIHI"));
			List list = query.list();
			int index = 0;
			for (int i = 0; i < list.size(); i++) {
				VDMKCouponDesc vcd = (VDMKCouponDesc) list.get(i);
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				temp.put("ISIN_OID", vcd.getIsinOid());
				temp = ServiceExecuter.execute(temp);

				if (temp.getAsString("SEC_CLASS_CODE").equals(spin.getAsString("SEC_CLASS_CODE"))) {
					spout.put("VDMK_LIST", index, "ISIN_OID", vcd.getIsinOid());
					spout.put("VDMK_LIST", index, "FAIZ_ODEME_TARIHI", MKKDateTimeUtil.formatAsMKKDate(vcd.getFaizOdemeTarihi()));
					spout.put("VDMK_LIST", index, "EK_ODEME_ORAN", MKKDateTimeUtil.formatAsMKKDate(vcd.getFaizOdemeTarihi()));
					index++;
				}
				HibernateUtil.evict(vcd);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * DIBS_MENKULKIYMET_GET_TAKSITLI_ITFA
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_TAKSITLI_ITFA)
	public SP getTaksitliItfa(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;

		try {

			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select ti from TaksitliItfa ti where ti.odemeTarihi = to_date(:odemeTarihi, 'yyyymmdd') ");
			query.setParameter("odemeTarihi", spin.getAsString("ODEME_TARIHI"));
			List<?> list = query.list();
			int index = 0;

			for (int i = 0; i < list.size(); i++) {
				TaksitliItfa ti = (TaksitliItfa) list.get(i);
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				temp.put("ISIN_OID", ti.getIsinOid());
				temp = ServiceExecuter.execute(temp);

				if (temp.getAsString("SEC_CLASS_CODE").equals(spin.getAsString("SEC_CLASS_CODE"))) {
					spout.put("DC_LIST", index, "ISIN_OID", ti.getIsinOid());
					spout.put("DC_LIST", index, "ODEME_TARIHI", MKKDateTimeUtil.formatAsMKKDate(ti.getOdemeTarihi()));
					index++;
				}
				HibernateUtil.evict(ti);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * ISIN_OID verilen VDMK_DESC kaydı bigilerini döner. Service Adı : DIBS_MENKULKIYMET_GET_VDMKDESC_BY_ISINOID
	 * 
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_VDMKDESC_BY_ISINOID)
	public SP getVdmkDescByIsinOid(SP spin) throws KSPException {
		SP spout = new SP();
		Session session;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dd from VDMKDesc dd " +
					"where dd.isinOid = :isinOid and dd.opType='A' and dd.opStat = 'ON' ");
			query.setParameter("isinOid", spin.getAsString("ISIN_OID"));
			List list = query.list();
			VDMKDesc vdmkDsc;
			if (list.size() > 0)
				vdmkDsc = (VDMKDesc) list.get(0);
			else
				throw new KSPException(ErrorConstants.TM560_errorCode, "VDMKDesc tablosunda ilgili kıymet koduna ait kayıt bulunamadı.");
			Isin isin = session.get(Isin.class, spin.getAsString("ISIN_OID"));
			spout.put("OBJID", vdmkDsc.getObjid());
			spout.put("VDMK_TURU", "");
			if ("DE".equals(isin.getOdemeTuru())) {
				spout.put("ODEME_TURU_DOVIZ_ENDEKS", true);
			}
			else {
				spout.put("ODEME_TURU_DOVIZ_ENDEKS", false);
			}

			if (vdmkDsc.getItfaKuru() != null)
				spout.put("ITFA_KURU", vdmkDsc.getItfaKuru().toString());
			else
				spout.put("ITFA_KURU", "");
			spout.put("FAIZ_ORANI", vdmkDsc.getFaizOrani());
			spout.put("HESAPLANMIS_FAIZ_ORANI", vdmkDsc.getFaizOrani() != null
					? vdmkDsc.getFaizOrani().divide(new BigDecimal(100), 8, BigDecimal.ROUND_UNNECESSARY) : BigDecimal.valueOf(0));
			spout.put("KIYMET_NEVI", vdmkDsc.getKiymetNevi());
			spout.put("KAYNAK_KURULUS", vdmkDsc.getKaynakKurulus());
			spout.put("KURUCU_KURULUS", vdmkDsc.getKurucuKurulus());
			spout.put("YETKILI_KURULUS", vdmkDsc.getYetkiliKurulus());
			spout.put("FON_UNVANI", vdmkDsc.getFonUnvani());
			spout.put("KURUL_KAYIT_TARIHI", MKKDateTimeUtil.formatAsDateSlash(vdmkDsc.getKurulKayitAlinmaTarihi()));
			spout.put("FAIZ_DAGITIM_ORANI", vdmkDsc.getFaizDagitimOrani());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	/**
	 * ISIN_OID verilen GMS_DESC kaydı bigilerini döner. Service Adı : GET_GMSDESC_BY_ISINOID
	 * 
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_GMSDESC_BY_ISINOID)
	public SP getGmsDescByIsinOid(SP spin) throws KSPException {
		SP spout = new SP();
		Session session;
		Iterator<?> it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dd from GmsDesc dd " +
					"where dd.isinOid = :isinOid and dd.opType='A' and dd.opStat = 'ON' ");
			query.setParameter("isinOid", spin.getAsString("ISIN_OID"));
			List<?> list = query.list();
			GmsDesc gmsDsc;
			if (list.size() > 0)
				gmsDsc = (GmsDesc) list.get(0);
			else
				throw new KSPException(ErrorConstants.GS80_errorCode, "GmsDesc tablosunda ilgili kıymet koduna ait kayıt bulunamadı.");
			Isin isin = session.get(Isin.class, spin.getAsString("ISIN_OID"));
			spout.put("OBJID", gmsDsc.getObjid());
			spout.put("KIYMET_NEVI", (gmsDsc.getKiymetNevi() == null) ? "" : gmsDsc.getKiymetNevi());
			if ("DE".equals(isin.getOdemeTuru())) {
				spout.put("ODEME_TURU_DOVIZ_ENDEKS", true);
			}
			else {
				spout.put("ODEME_TURU_DOVIZ_ENDEKS", false);
			}
			spout.put("ITFA_KURU", (gmsDsc.getIfaKuru() == null) ? "" : gmsDsc.getIfaKuru().toString());
			spout.put("ITFA_ODM_KATSAYI", (gmsDsc.getItfaOdmKatsayi() == null) ? "" : gmsDsc.getItfaOdmKatsayi().toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	/**
	 * Service Adı : DIBS_MENKULKIYMET_GET_TAKSITLI_ITFA_BY_ISINOID
	 * 
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_TAKSITLI_ITFA_BY_ISINOID)
	public SP getTaksitliItfaByIsinOid(SP spin) throws KSPException {
		SP spout = new SP();
		Session session;
		Iterator<?> it = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select ti from TaksitliItfa ti where ti.isinOid = :isinOid and ti.odemeTarihi = to_date(:odemeTarihi, 'yyyymmdd')  ");
			query.setParameter("isinOid", spin.getAsString("ISIN_OID"));
			query.setParameter("odemeTarihi", spin.getAsString("ODEME_TARIHI"));
			List<?> list = query.list();
			TaksitliItfa taksitliItfa;
			if (list.size() > 0)
				taksitliItfa = (TaksitliItfa) list.get(0);
			else
				throw new KSPException(ErrorConstants.TM096_errorCode, "TaksitliItfa tablosunda ilgili kıymet koduna ait kayıt bulunamadı.");

			Isin isin = session.get(Isin.class, spin.getAsString("ISIN_OID"));
			spout.put("OBJID", taksitliItfa.getObjid());
			spout.put("VDMK_TURU", "");
			if ("DE".equals(isin.getOdemeTuru())) {
				spout.put("ODEME_TURU_DOVIZ_ENDEKS", true);
			}
			else {
				spout.put("ODEME_TURU_DOVIZ_ENDEKS", false);
			}

			if (taksitliItfa.getOdemeDovizKuru() != null)
				spout.put("ITFA_KURU", taksitliItfa.getOdemeDovizKuru().toString());
			else
				spout.put("ITFA_KURU", "");
			spout.put("FAIZ_ORANI", taksitliItfa.getOdemeOrani());
			spout.put("HESAPLANMIS_FAIZ_ORANI", taksitliItfa.getOdemeOrani() != null
					? taksitliItfa.getOdemeOrani().divide(new BigDecimal(100), 8, BigDecimal.ROUND_UNNECESSARY) : BigDecimal.valueOf(0));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	/**
	 * ISIN_OID verilen VDMK_COUPON kaydı bigilerini döner. Service Adı : DIBS_MENKULKIYMET_GET_VDMKCOUPON_BY_ISINOID
	 * 
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_VDMKCOUPON_BY_ISINOID)
	public SP getVdmkCpByIsinOid(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dc from VDMKCouponDesc dc " +
					"where dc.isinOid = :isinOid and dc.opType = 'A' and dc.opStat ='ON' ");
			query.setParameter("isinOid", spin.getAsString("ISIN_OID"));
			List list = query.list();
			for (int k = 0; k < list.size(); k++) {
				VDMKCouponDesc dibsCp = (VDMKCouponDesc) list.get(k);
				spout.put("VDMK_CP_LIST", k, "OBJID", dibsCp.getObjid());
				spout.put("VDMK_CP_LIST", k, "ISIN_OID", dibsCp.getIsinOid());
				spout.put("VDMK_CP_LIST", k, "ITFA_KURU", dibsCp.getItfaKuru());
				spout.put("VDMK_CP_LIST", k, "FAIZ_ORANI", dibsCp.getFaizOrani());
				spout.put("VDMK_CP_LIST", k, "HESAPLANMIS_FAIZ_ORANI", dibsCp.getFaizOrani() != null
						? dibsCp.getFaizOrani().divide(new BigDecimal(100), 8, BigDecimal.ROUND_UNNECESSARY) : BigDecimal.valueOf(0));
				spout.put("VDMK_CP_LIST", k, "FAIZ_ODEME_TARIHI",
						dibsCp.getFaizOdemeTarihi() != null ? MKKDateTimeUtil.formatAsMKKDate(dibsCp.getFaizOdemeTarihi()) : "");
				spout.put("VDMK_CP_LIST", k, "EK_ODEME_TARIH",
						dibsCp.getEkOdemeTarihi() != null ? MKKDateTimeUtil.formatAsMKKDate(dibsCp.getEkOdemeTarihi()) : "");
				spout.put("VDMK_CP_LIST", k, "EK_ODEME_ORAN", dibsCp.getEkOdemeOrani());
				spout.put("VDMK_CP_LIST", k, "HESAPLANMIS_EK_ODEME_ORAN",
						dibsCp.getEkOdemeOrani() != null ? dibsCp.getEkOdemeOrani().divide(new BigDecimal(100), 8, BigDecimal.ROUND_UNNECESSARY) : BigDecimal.valueOf(0));
				spout.put("VDMK_CP_LIST", k, "VADE_SONU", "");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	/**
	 * ISIN_OID verilen GMS_COUPON_DESC kaydı bigilerini döner. Service Adı : GET_GMSCOUPON_BY_ISINOID
	 * 
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_GMSCOUPON_BY_ISINOID)
	public SP getGmsCpByIsinOid(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator<?> it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dc from GmsCouponDesc dc " +
					"where dc.isinOid = :isinOid and dc.opType = 'A' and dc.opStat ='ON' ");
			query.setParameter("isinOid", spin.getAsString("ISIN_OID"));
			List<?> list = query.list();
			for (int k = 0; k < list.size(); k++) {
				GmsCouponDesc gmsCp = (GmsCouponDesc) list.get(k);
				spout.put("GMS_CP_LIST", k, "OBJID", gmsCp.getObjid());
				spout.put("GMS_CP_LIST", k, "ISIN_OID", gmsCp.getIsinOid());
				spout.put("GMS_CP_LIST", k, "ITFA_KURU", gmsCp.getIfaKuru());
				spout.put("GMS_CP_LIST", k, "FAIZ_ORANI", gmsCp.getFaizOrani());
				spout.put("GMS_CP_LIST", k, "FAIZ_ODEME_TARIHI", gmsCp.getFaizOdemeTarihi() != null ? MKKDateTimeUtil.formatAsMKKDate(gmsCp.getFaizOdemeTarihi()) : "");
				spout.put("GMS_CP_LIST", k, "HESAPLANMIS_FAIZ_ORANI", gmsCp.getFaizOrani() != null
						? gmsCp.getFaizOrani().divide(new BigDecimal(100), 8, BigDecimal.ROUND_UNNECESSARY)
						: BigDecimal.valueOf(0));
				spout.put("GMS_CP_LIST", k, "EK_ODEME_TARIH",
						gmsCp.getEkOdemeTarihi() != null ? MKKDateTimeUtil.formatAsMKKDate(gmsCp.getEkOdemeTarihi()) : "");
				spout.put("GMS_CP_LIST", k, "EK_ODEME_ORAN", gmsCp.getEkOdemeOrani());
				spout.put("GMS_CP_LIST", k, "HESAPLANMIS_EK_ODEME_ORAN",
						gmsCp.getEkOdemeOrani() != null ? gmsCp.getEkOdemeOrani().divide(new BigDecimal(100), 8, BigDecimal.ROUND_UNNECESSARY) : BigDecimal.valueOf(0));
				spout.put("GMS_CP_LIST", k, "VADE_SONU", "");

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_VDDMK_COUPON_BY_SECCLASS_FAIZODEME_TARIHI)
	public SP getVDMKCouponDescBySecClassFaizOdemeTarihi(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select vd from VDMKCouponDesc vd " +
					"where vd.faizOdemeTarihi = to_date(:faizOdemeTarihi, 'yyyymmdd') " +
					"and vd.faizOdemeTarihi is not null " +
					"and vd.opStat ='ON' " +
					"and vd.opType ='A' ");

			query.setParameter("faizOdemeTarihi", spin.getAsString("FAIZ_ODEME_TARIHI"));
			List list = query.list();
			int index = 0;
			for (int i = 0; i < list.size(); i++) {
				VDMKCouponDesc dc = (VDMKCouponDesc) list.get(i);
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				temp.put("ISIN_OID", dc.getIsinOid());
				temp = ServiceExecuter.execute(temp);

				if (temp.getAsString("SEC_CLASS_CODE").equals(spin.getAsString("SEC_CLASS_CODE"))) {
					spout.put("DC_LIST", index, "ISIN_OID", dc.getIsinOid());
					spout.put("DC_LIST", index, "FAIZ_ODEME_TARIHI", MKKDateTimeUtil.formatAsMKKDate(dc.getFaizOdemeTarihi()));
					index++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.DDBS_GET_DBA_COUPON_BY_SECCLASS_FAIZODEME_TARIHI)
	public SP getDBACouponDescBySecClassFaizOdemeTarihi(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dba from DDBSCoupon ddbs, DBACouponDesc dba " +
					" where ddbs.dbaCouponOid = dba.objid "
					+ " and dba.hakSahipligiTarihi = to_date(:hakSahipligiTarihi, 'yyyymmdd') "
					+ " and dba.opStat = :opStat");

			query.setParameter("hakSahipligiTarihi", spin.getAsString("HAK_SAHIPLIGI_TARIHI"));
			query.setParameter("opStat", KSPConstants.OP_STAT_ONAY);
			List list = query.list();
			int index = 0;
			for (int i = 0; i < list.size(); i++) {
				DBACouponDesc dc = (DBACouponDesc) list.get(i);
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				temp.put("ISIN_OID", dc.getIsinOid());
				temp = ServiceExecuter.execute(temp);

				if (temp.getAsString("SEC_CLASS_CODE").equals(spin.getAsString("SEC_CLASS_CODE"))) {
					spout.put("DC_LIST", index, "ISIN_OID", dc.getIsinOid());
					spout.put("DC_LIST", index, "HAK_SAHIPLIGI_TARIHI", MKKDateTimeUtil.formatAsMKKDate(dc.getHakSahipligiTarihi()));
					index++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	public static SP call_ACCESS_CONTROL_PROCESS_MESSAGE(SP spin) throws KSPException, CSException {
		SP message = new SP();
		SP spout;

		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			message.put("RECEIVER", KSPConstants.MKK_CODE);
			if (spin.existsKey("SENDER"))
				message.put("SENDER", spin.getAsString("SENDER"));
			else
				message.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			if (spin.existsKey("SENDER_MEMBER"))
				message.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));
			else
				message.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			// check the SmartCard ....
			if (spin.existsKey("CORE_RC")) {
				// SmartCard present
				message.put("XML", spin.get("CORE_RC").toString());
				message.put("SIGN", spin.get("CORE_SIGN").toString());
			}
			else {
				// No Smartcard
				message.put("XML", "No SmartCard is present");
				message.put("SIGN", "");
			}

			message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
			message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
			message.put("SENDER_REFERENCE", "");
			message.put("PURPOSE", spin.getAsString("PURPOSE"));
			message.put("VERSION", KSPConstants.VERSION);
			message.put("TYPE", spin.getAsString("TYPE"));
			message.put("MSG_CHANNEL", String.valueOf(BaseConstants.CHANNEL_SCREEN));
			try {
				spout = ServiceExecuter.executeInNewTx(message);
				message.remove("SENDER_REFERENCE");
				spout.putAll(message);
				message.put("MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
				message.put("MESSAGE_OID", spout.getAsString("MESSAGE_OID"));
				message.put("SENDER_TYPE", spout.getAsString("SENDER_TYPE"));
				message.put("MSG_FUNCTION_OID", spout.getAsString("MSG_FUNCTION_OID"));
			}
			catch (KSPException e1) {
				throw e1;
			}
		}
		catch (KSPException e1) {
			throw e1;
		}
		return spout;
	}



	public static SP call_CREATE_OR_UPDATE_DIBSISIN_SERVICE(SP spin) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.SECURITIES_CREATE_OR_UPDATE_DIBS_ISIN);
			temp.putAll(spin);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static SP call_CREATE_OR_UPDATE_DIBSISINMIC_SERVICE(SP spin) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.SECURITIES_CREATE_OR_UPDATE_DIBS_ISINMIC);
			temp.putAll(spin);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}





	public static String getCurrencyOidByCode(String currencyCode) throws KSPException {
		try {
			Currency currency = new CurrencyModel().findByCurrencyCode(currencyCode);
			if (currency == null)
				throw new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil");
			return currency.getObjid();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	public static void call_NOTIFICATION(SP spin, String orderIndex, String errorCode, String errorDescription, boolean newTx) throws KSPException {
		SP spNotification = new SP();
		try {
			spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spNotification.putAll(spin);
			spNotification.put("ORDER_INDEX", orderIndex);
			spNotification.put("ERROR_CODE", errorCode);
			spNotification.put("ERROR_DETAILS", errorDescription);
			if (newTx)
				ServiceExecuter.executeInNewTx(spNotification);
			else
				ServiceExecuter.execute(spNotification);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static SP getIsinByIsinCode(String isinCode) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			temp.put("ISIN", isinCode);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static SP getIsinByIsinOid(String isinOid) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			temp.put("ISIN_OID", isinOid);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static SP getMicByMicCode(String micCode) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
			temp.put("MIC", micCode);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static SP getIsinMicByIsinAndMic(String isin, String mic) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			temp.put("ISIN", isin);
			temp.put("MIC", mic);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static DIBSGuncelleme getDibsGuncByIsinOidDurumKodu(String isinOid, String durumKodu) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dg from DIBSGuncelleme dg " +
					"where dg.isinOid = :isinOid " +
					"and dg.durumKodu = :durumKodu ");
			query.setParameter("isinOid", isinOid);
			query.setParameter("durumKodu", durumKodu);
			it = query.iterate();
			if (it.hasNext())
				return (DIBSGuncelleme) it.next();
			else
				return null;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static DIBSAnuiteDesc getDibsAnbyObjid(String objid) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dba from DIBSAnuiteDesc dba " +
					"where dba.objid = :objid ");

			query.setParameter("objid", objid);
			it = query.iterate();
			if (it.hasNext())
				return (DIBSAnuiteDesc) it.next();
			else
				return null;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static SP getOdemeYapilacakKiymetByIsinAndVade(String isinMicOid, String vadeTarihi) throws KSPException {
		Session session = null;
		List list = null;
		SP spout = new SP();
		OdemeYapilacakKiymet oyk = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select oyk from OdemeYapilacakKiymet oyk "
					+ "where oyk.isinMicOid=:isinMicOid and oyk.vadeTarihi=to_date(:vadeTarihi,'yyyyMMdd') ");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("vadeTarihi", vadeTarihi);

			list = query.list();
			if (list.size() > 0) {
				oyk = (OdemeYapilacakKiymet) list.get(0);
				spout.put("OBJID", oyk.getObjid());
				spout.put("ISIN_MIC_OID", oyk.getIsinMicOid());
				spout.put("VADE_TARIH", MKKDateTimeUtil.formatAsMKKDate(oyk.getVadeTarihi()));
				spout.put("MESAJ_TARIH", MKKDateTimeUtil.formatAsMKKDate(oyk.getMesajTarihi()));
				spout.put("MESAJ_NO", oyk.getMesajNo());
				spout.put("TCMB_RAPOR_FLAG", oyk.getTcmbRaporFlag());
				spout.put("VARANT_SON_ISLEM_TARIH", MKKDateTimeUtil.formatAsMKKDate(oyk.getVarantSonIslemTarihi()));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static List getDibsCpGuncByIsinOidDurumKodu(String isinOid, String durumKodu) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dcg from DIBSCouponGuncelleme dcg " +
					"where dcg.isinOid = :isinOid " +
					"and dcg.durumKodu = :durumKodu ");
			query.setParameter("isinOid", isinOid);
			query.setParameter("durumKodu", durumKodu);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static DIBSDesc getDibsDescByIsinOid(String isinOid) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dd from DIBSDesc dd " +
					"where dd.isinOid = :isinOid ");
			query.setParameter("isinOid", isinOid);
			it = query.iterate();
			if (it.hasNext())
				return (DIBSDesc) it.next();
			else
				return null;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	/**
	 * ISIN_OID verilen DIBS_ANUITE_DESC kaydı bigilerini döner. Service Adı : DIBS_MENKULKIYMET_GET_DIBSANUITE_BY_ISINOID
	 * 
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSANUITE_BY_ISINOID)
	public SP getDibsAnuiteByIsinOid(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select da from DIBSAnuiteDesc da " +
					"where da.isinOid = :isinOid ");
			query.setParameter("isinOid", spin.getAsString("ISIN_OID"));
			List<?> list = query.list();
			for (int k = 0; k < list.size(); k++) {
				DIBSAnuiteDesc dibsAn = (DIBSAnuiteDesc) list.get(k);
				spout.put("DIBS_AN_LIST", k, "OBJID", dibsAn.getObjid());
				spout.put("DIBS_AN_LIST", k, "ISIN_OID", dibsAn.getIsinOid());
				spout.put("DIBS_AN_LIST", k, "DIBS_DESC_OID", dibsAn.getDibsDescOid());
				spout.put("DIBS_AN_LIST", k, "PAYMENT_DATE", MKKDateTimeUtil.formatAsMKKDate(dibsAn.getPaymentDate()));
				spout.put("DIBS_AN_LIST", k, "PAYMENT_RATE", dibsAn.getPaymentRate());
				spout.put("DIBS_AN_LIST", k, "CURRENCY_RATE", dibsAn.getCurrencyRate());
				HibernateUtil.evict(dibsAn);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	/**
	 * ISIN_OID verilen DIBS_COUPON kaydı bigilerini döner. Service Adı : DIBS_MENKULKIYMET_GET_DIBSCOUPON_BY_ISINOID
	 * 
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSCOUPON_BY_ISINOID)
	public SP getDibsCpByIsinOid(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dc from DIBSCoupon dc " +
					"where dc.isinOid = :isinOid ");
			query.setParameter("isinOid", spin.getAsString("ISIN_OID"));
			List list = query.list();
			for (int k = 0; k < list.size(); k++) {
				DIBSCoupon dibsCp = (DIBSCoupon) list.get(k);
				spout.put("DIBS_CP_LIST", k, "OBJID", dibsCp.getObjid());
				spout.put("DIBS_CP_LIST", k, "ISIN_OID", dibsCp.getIsinOid());
				spout.put("DIBS_CP_LIST", k, "BILD_GOST", dibsCp.getBildGost());
				spout.put("DIBS_CP_LIST", k, "SIL_GOST", dibsCp.getSilGost());
				spout.put("DIBS_CP_LIST", k, "ITFA_KURU", dibsCp.getItfaKuru());
				spout.put("DIBS_CP_LIST", k, "FAIZ_ORANI", dibsCp.getFaizOrani());
				spout.put("DIBS_CP_LIST", k, "HESAPLANMIS_FAIZ_ORANI", dibsCp.getFaizOrani() != null
						? dibsCp.getFaizOrani().divide(new BigDecimal(100), 8, BigDecimal.ROUND_UNNECESSARY) : BigDecimal.valueOf(0));
				spout.put("DIBS_CP_LIST", k, "FAIZ_ODEME_TARIHI", MKKDateTimeUtil.formatAsMKKDate(dibsCp.getFaizOdemeTarihi()));
				spout.put("DIBS_CP_LIST", k, "EK_ODEME_TARIH", MKKDateTimeUtil.formatAsMKKDate(dibsCp.getEkOdemeTarihi()));
				spout.put("DIBS_CP_LIST", k, "EK_ODEME_ORAN", dibsCp.getEkOdemeOrani());
				spout.put("DIBS_CP_LIST", k, "HESAPLANMIS_EK_ODEME_ORAN",
						dibsCp.getEkOdemeOrani() != null ? dibsCp.getEkOdemeOrani().divide(new BigDecimal(100), 8, BigDecimal.ROUND_UNNECESSARY) : BigDecimal.valueOf(0));
				spout.put("DIBS_CP_LIST", k, "VADE_SONU", "");
				HibernateUtil.evict(dibsCp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	public static DIBSTuru getDibsTuruByCode(String dibsTuruKodu) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dt from DIBSTuru dt " +
					"where dt.dibsTuruCode = :dibsTuruKodu ");
			query.setParameter("dibsTuruKodu", dibsTuruKodu);
			it = query.iterate();
			if (it.hasNext())
				return (DIBSTuru) it.next();
			else
				return null;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static DIBSTuru getDibsTuruByOid(String dibsTuruOid) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dt from DIBSTuru dt " +
					"where dt.objid = :dibsTuruOid ");
			query.setParameter("dibsTuruOid", dibsTuruOid);
			it = query.iterate();
			if (it.hasNext())
				return (DIBSTuru) it.next();
			else
				return null;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static SP getIsinMicGroupCodeByDesc(String groupDesc) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.SECURITIES_GET_ISINMIC_GROUP_CODE);
			temp.put("DESC", groupDesc);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	// DIBS_MENKUL_KIYMET_UPDATE_DIBSGUNC_DURUM_KODU_BY_OBJID
	@MksService(serviceName = MksServiceEnum.DIBS_MENKUL_KIYMET_UPDATE_DIBSGUNC_DURUM_KODU_BY_OBJID)
	public SP updateDibsGuncDurumKoduByOid(SP spin) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dg from DIBSGuncelleme dg " +
					"where dg.objid = :dibsGuncOid ");
			query.setParameter("dibsGuncOid", spin.getAsString("DG_OBJID"));
			it = query.iterate();
			if (it.hasNext()) {
				DIBSGuncelleme dg = (DIBSGuncelleme) it.next();
				dg.setDurumKodu(spin.getAsString("DURUM_KODU"));
				session.update(dg);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static SP deleteDibsGuncByIsinOid(String isinOid) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			// DIBSGuncelleme
			Query<?> query = session.createQuery("select dg from DIBSGuncelleme dg " +
					"where dg.isinOid = :isinOid " +
					"and dg.durumKodu = :durumKodu ");
			query.setParameter("isinOid", isinOid);
			query.setParameter("durumKodu", DIBSConstants.DIBS_DURUM_KODU_GIRIS);
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				DIBSGuncelleme dg = (DIBSGuncelleme) list.get(i);
				dg.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(dg);
			}
			session.flush();
			// DIBSCouponGuncelleme
			query = session.createQuery("select dcg from DIBSCouponGuncelleme dcg " +
					"where dcg.isinOid = :isinOid " +
					"and dcg.durumKodu = :durumKodu ");
			query.setParameter("isinOid", isinOid);
			query.setParameter("durumKodu", DIBSConstants.DIBS_DURUM_KODU_GIRIS);
			list = query.list();
			for (int i = 0; i < list.size(); i++) {
				DIBSCouponGuncelleme dcg = (DIBSCouponGuncelleme) list.get(i);
				dcg.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(dcg);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken metot.
	 * 
	 * @param isin ISIN bilgisi.
	 * @param mic MIC bilgisi.
	 * @param userType Kullanıcı tipi bilgisi.
	 * @param msgType Mesaj tipi bilgisi.
	 * @param msgFunc Mesaj fonksiyon bilgisi.
	 * @return isinOutSP İlgili ISIN'in uygunluğunu ve sistemde kaydının olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#validateIsinMic(SP) Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken
	 *      metot(servis ismi : SECURITIES_VALIDATE_ISIN_MIC)
	 */
	public static SP validateISIN(String isin, String mic, String userType, String msgType, String msgFunc) throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		isinSP.put("ISIN", isin);
		isinSP.put("MIC", mic);
		isinSP.put("USER_TYPE", userType);
		isinSP.put("MSG_TYPE", msgType);
		isinSP.put("MSG_FUNCTION", msgFunc);

		return ServiceExecuter.execute(isinSP);
	}

	public static boolean isStripKiymetNevi(String isinOid) throws KSPException {
		Session session = null;
		boolean isNevi = false;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dg from DIBSGuncelleme dg, DIBSDesc dc " +
					"where (dg.isinOid = :isinOid and (dg.kiymetNevi = :anapara or dg.kiymetNevi = :kupon)) " +
					" or (dc.isinOid = :isinOid and (dc.kiymetNevi = :anapara or dc.kiymetNevi = :kupon))");

			query.setParameter("isinOid", isinOid);
			query.setParameter("anapara", "ANP");
			query.setParameter("kupon", "KPN");

			Iterator iter = query.iterate();
			if (iter.hasNext())
				isNevi = true;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return isNevi;
	}

	public static void callCreateIsinLogService(String isinMicOid, String msgIdOid, String fieldName, String oldValue, String newValue, String type)
			throws KSPException {
		try {
			SP tempSP = new SP();
			if (StringUtils.equals(type, TYPE_STRING) || StringUtils.equals(type, TYPE_DATE)) {
				if (StringUtils.equals(oldValue, newValue))
					return;
			}
			else if (StringUtils.equals(type, TYPE_BIGDECIMAL)) {
				if (StringUtils.isNotBlank(oldValue) && StringUtils.isNotBlank(newValue)) {
					if (new BigDecimal(oldValue).compareTo(new BigDecimal(newValue)) == 0)
						return;
				}
				else if (StringUtils.isBlank(oldValue) && StringUtils.isBlank(newValue))
					return;
				if (StringUtils.isNotBlank(newValue)) {
					if (new BigDecimal(newValue).compareTo(new BigDecimal(newValue).setScale(0, BigDecimal.ROUND_DOWN)) == 0)
						newValue = new BigDecimal(newValue).setScale(0, BigDecimal.ROUND_DOWN).toString();
				}
			}
			if (StringUtils.equals(type, TYPE_DATE)) {
				if (StringUtils.isNotBlank(oldValue))
					oldValue = MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(oldValue));
				if (StringUtils.isNotBlank(newValue))
					newValue = MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(newValue));
			}

			tempSP.put("ISIN_MIC_OID", isinMicOid);
			tempSP.put("MSG_ID_OID", msgIdOid);
			tempSP.put("LOG_FIELD_NAME", fieldName);
			tempSP.put("OLD_VALUE", oldValue);
			tempSP.put("NEW_VALUE", newValue);
			tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
			ServiceExecuter.execute(tempSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static String getCurrencyDescByOid(String currencyCodeOid) throws KSPException {
		try {
			Currency currency = CacheHelper.getCacheByOid(currencyCodeOid, Currency.class);
			if (currency != null && StringUtils.isNotBlank(currency.getCurrencyDesc()))
				return currency.getCurrencyDesc();
			else
				return "";
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	/**
	 * Kiymet Tipi DIBS olan tum DIBS_COUPON ve ISIN bigilerini döner. Service Adı : DIBS_MENKULKIYMET_GET_DIBSCOUPON_AND_ISINS_FOR_IVR
	 * 
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSCOUPON_AND_ISINS_FOR_IVR)
	public SP getDibsCpAndIsinsForIVR(SP spIn) throws KSPException {
		SP spOut = new SP();

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;
		StringBuilder buffer = new StringBuilder();

		int i = 0;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			buffer.append(
					"    SELECT * FROM (SELECT DECODE (dt.dovize_endeksli,'1', 'Dövize Endeksli', '0', DECODE (c.curr_code,'TRY', 'TL Ödemeli', 'Döviz Ödemeli' ) ) odeme_turu, ");
			buffer.append("    	 I.ISIN, I.ISIN_DESC, ");
			buffer.append("      dd.faiz_orani, ");
			if (spIn.existsKey("FROM_IVR"))
				buffer.append("      TO_CHAR(i.vadesi, 'YYYY/MM/DD') odeme_tarihi, ");
			else
				buffer.append("      TO_CHAR(i.vadesi, 'DD/MM/YYYY') odeme_tarihi, ");

			buffer.append("      SC.SEC_CLASS_DESC , ");
			buffer.append("      I.IVR_CODE, ");
			buffer.append("      ST.SEC_TYPE_DESC , ");
			buffer.append("      C.CURR_CODE , ");
			buffer.append("      'Itfa' ISLEM_TIPI, ");
			buffer.append(
					"      DD.IHRAC_TARIHI,DD.IHRAC_TURU, I.VADESI, I.ODEME_TURU ISIN_ODEME_TURU, DD.FAIZ_ORANI_TURU, I.KUPON_SAYISI, M.MBR_ID, M.TITLE ");
			buffer.append("    FROM ISINS I , ");
			buffer.append("      SEC_CLASSES SC , ");
			buffer.append("      SEC_TYPES ST , ");
			buffer.append("      MBR_ISSUE_CLASS MI, ");
			buffer.append("      MEMBERS M, ");
			buffer.append("      ISINS_MICS IM, ");
			buffer.append("      CURRENCIES C, ");
			buffer.append("      DIBS_DESC DD, ");
			buffer.append("      DIBS_TYPES DT ");
			buffer.append("    WHERE I.RECORD_STATUS = 'A' ");
			buffer.append("    AND SC.RECORD_STATUS  = 'A' ");
			buffer.append("    AND ST.RECORD_STATUS  = 'A' ");
			buffer.append("    AND MI.RECORD_STATUS  = 'A' ");
			buffer.append("    AND M.RECORD_STATUS   = 'A' ");
			buffer.append("    AND IM.RECORD_STATUS  = 'A' ");
			buffer.append("    AND C.RECORD_STATUS   = 'A' ");
			buffer.append("    AND DD.RECORD_STATUS  = 'A' ");
			buffer.append("    AND DT.RECORD_STATUS  = 'A' ");
			buffer.append("    AND I.OBJID           = DD.ISIN_OID ");
			buffer.append("    AND I.OBJID           = IM.ISIN_OID ");
			buffer.append("    AND DD.DIBS_TURU      = DT.OBJID(+) ");
			buffer.append("    AND IM.CURR_CODE_OID  = C.OBJID ");
			buffer.append("    AND SC.SEC_CLASS_CODE = 'DB' ");
			buffer.append("    AND SC.OBJID          = ST.SEC_CLASS_CODE_OID ");
			buffer.append("    AND ST.SEC_TYPE_CODE  = I.DET_CLASS_CODE ");
			buffer.append("    AND I.MBR_ID_OID      = MI.MBR_ID_OID ");
			buffer.append("    AND MI.TEST           = 'N' ");
			buffer.append("    AND I.MBR_ID_OID      = M.OBJID ");
			buffer.append("    AND UPPER(M.MBR_ID) NOT LIKE '%TEST%' ");
			buffer.append("    AND UPPER(I.ISIN) NOT LIKE '%TEST%' ");
			if (spIn.existsAndNotBlank("ISIN"))
				buffer.append("    AND i.isin = ? ");
			if (spIn.existsAndNotBlank("START_DATE"))
				buffer.append("  and i.vadesi >= to_date(?,'YYYYMMDD') ");
			if (spIn.existsAndNotBlank("END_DATE"))
				buffer.append("  and i.vadesi <= to_date(?,'YYYYMMDD') ");
			if (spIn.existsAndNotBlank("MBR_ID"))
				buffer.append("    AND M.MBR_ID = ? ");
			buffer.append("    UNION ALL ");
			buffer.append(
					"    SELECT DECODE (dt.dovize_endeksli,'1', 'Dövize Endeksli', '0', DECODE (c.curr_code,'TRY', 'TL Ödemeli', 'Döviz Ödemeli' ) ) odeme_turu, ");
			buffer.append("    I.ISIN , I.ISIN_DESC, ");
			buffer.append("      dC.faiz_orani, ");
			if (spIn.existsKey("FROM_IVR"))
				buffer.append("      TO_CHAR(DC.FAIZ_ODEME_TARIHI, 'YYYY/MM/DD') odeme_tarihi, ");
			else
				buffer.append("      TO_CHAR(DC.FAIZ_ODEME_TARIHI, 'DD/MM/YYYY') odeme_tarihi, ");

			buffer.append("      SC.SEC_CLASS_DESC , ");
			buffer.append("      I.IVR_CODE, ");
			buffer.append("      ST.SEC_TYPE_DESC , ");
			buffer.append("      C.CURR_CODE , ");
			buffer.append("      'Kupon' ISLEM_TIPI, ");
			buffer.append(
					"      DD.IHRAC_TARIHI,DD.IHRAC_TURU, I.VADESI, I.ODEME_TURU ISIN_ODEME_TURU, DD.FAIZ_ORANI_TURU, I.KUPON_SAYISI, M.MBR_ID, M.TITLE ");
			buffer.append("    FROM ISINS I , ");
			buffer.append("      SEC_CLASSES SC , ");
			buffer.append("      SEC_TYPES ST , ");
			buffer.append("      MBR_ISSUE_CLASS MI, ");
			buffer.append("      MEMBERS M, ");
			buffer.append("      ISINS_MICS IM, ");
			buffer.append("      CURRENCIES C, ");
			buffer.append("      DIBS_DESC DD, ");
			buffer.append("      DIBS_TYPES DT, ");
			buffer.append("      DIBS_COUPONS DC ");
			buffer.append("    WHERE I.RECORD_STATUS = 'A' ");
			buffer.append("    AND SC.RECORD_STATUS  = 'A' ");
			buffer.append("    AND ST.RECORD_STATUS  = 'A' ");
			buffer.append("    AND MI.RECORD_STATUS  = 'A' ");
			buffer.append("    AND M.RECORD_STATUS   = 'A' ");
			buffer.append("    AND IM.RECORD_STATUS  = 'A' ");
			buffer.append("    AND C.RECORD_STATUS   = 'A' ");
			buffer.append("    AND DD.RECORD_STATUS  = 'A' ");
			buffer.append("    AND DT.RECORD_STATUS  = 'A' ");
			buffer.append("    AND DC.RECORD_STATUS  = 'A' ");
			buffer.append("    AND I.OBJID           = DD.ISIN_OID ");
			buffer.append("    AND DC.ISIN_OID           = DD.ISIN_OID ");
			buffer.append("    AND I.OBJID           = IM.ISIN_OID ");
			buffer.append("    AND DD.DIBS_TURU      = DT.OBJID(+) ");
			buffer.append("    AND IM.CURR_CODE_OID  = C.OBJID ");
			buffer.append("    AND SC.SEC_CLASS_CODE = 'DB' ");
			buffer.append("    AND SC.OBJID          = ST.SEC_CLASS_CODE_OID ");
			buffer.append("    AND ST.SEC_TYPE_CODE  = I.DET_CLASS_CODE ");
			buffer.append("    AND I.MBR_ID_OID      = MI.MBR_ID_OID ");
			buffer.append("    AND MI.TEST           = 'N' ");
			buffer.append("    AND I.MBR_ID_OID      = M.OBJID ");
			buffer.append("    AND UPPER(M.MBR_ID) NOT LIKE '%TEST%' ");
			buffer.append("    AND UPPER(I.ISIN) NOT LIKE '%TEST%' ");
			if (spIn.existsAndNotBlank("ISIN"))
				buffer.append("    AND i.isin = ? ");
			if (spIn.existsAndNotBlank("START_DATE"))
				buffer.append("  and i.vadesi >= to_date(?,'YYYYMMDD') ");
			if (spIn.existsAndNotBlank("END_DATE"))
				buffer.append("  and i.vadesi <= to_date(?,'YYYYMMDD') ");
			if (spIn.existsAndNotBlank("MBR_ID"))
				buffer.append("    AND M.MBR_ID = ? ");
			buffer.append("   ) ORDER BY ISIN			    ");

			int index = 1;
			stmt = conn.prepareStatement(buffer.toString());
			for (int j = 0; j < 2; j++) {
				if (spIn.existsAndNotBlank("ISIN")) {
					stmt.setString(index++, spIn.getAsString("ISIN"));
				}
				if (spIn.existsAndNotBlank("START_DATE"))
					stmt.setString(index++, spIn.getAsString("START_DATE"));
				if (spIn.existsAndNotBlank("END_DATE"))
					stmt.setString(index++, spIn.getAsString("END_DATE"));
				if (spIn.existsAndNotBlank("MBR_ID"))
					stmt.setString(index++, spIn.getAsString("MBR_ID"));
			}

			result = stmt.executeQuery();
			
			String tableName = spIn.existsKey("FROM_IVR") && spIn.get("FROM_IVR").toBoolean() ? "DIBS_TABLE" : "CORE_DATA";
			
			while (result.next()) {
				spOut.put(tableName, i, "ODEME_TURU", result.getString(1));
				spOut.put(tableName, i, "KIYMET", result.getString(2));
				spOut.put(tableName, i, "HISSE_ADI", result.getString(3));
				spOut.put(tableName, i, "FAIZ_ORANI", result.getBigDecimal(4));
				spOut.put(tableName, i, "ODEME_TARIHI", result.getString(5));
				spOut.put(tableName, i, "KIYMET_TURU", result.getString(6));
				spOut.put(tableName, i, "IVR_KODU", result.getString(7));
				spOut.put(tableName, i, "KIYMET_TIPI", result.getString(8));
				spOut.put(tableName, i, "DOVIZ_KODU", result.getString(9));
				spOut.put(tableName, i, "ISLEM_TIPI", result.getString(10));

				spOut.put(tableName, i, "IHRAC_TARIHI", result.getString(11));
				spOut.put(tableName, i, "IHRAC_TURU", result.getString(12));
				spOut.put(tableName, i, "VADESI", result.getString(13));
				spOut.put(tableName, i, "ISIN_ODEME_TURU", result.getString(14));
				spOut.put(tableName, i, "FAIZ_ORANI_TURU", result.getString(15));
				spOut.put(tableName, i, "KUPON_SAYISI", result.getString(16));
				spOut.put(tableName, i, "MBR_ID", result.getString(17));
				spOut.put(tableName, i, "MBR_TITLE", result.getString(18));
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		return spOut;
	}

	public static SP getSecClassBySecTypeCode(String secTypeCode) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			temp.put("SEC_TYPE_CODE", secTypeCode);
			spout = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static SP getIsinMicBalance(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spIn.put("ISINMIC_OID", isinMicOid);
		spIn.put("GET_ALL_BALANCES", "");
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * SECURITIES_GET_DEFINED_ISIN_MIC servisini çağırır.
	 * 
	 * @param isin , mic
	 * @return
	 * @throws KSPException
	 */
	public static SP getDefinedIsinMic(String isin, String mic)
	        throws KSPException {
		SP isinMicSP = new SP();
		isinMicSP
		        .setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		isinMicSP.put("ISIN", isin);
		isinMicSP.put("MIC", mic);

		isinMicSP = ServiceExecuter.execute(isinMicSP);
		if (isinMicSP.isEmpty()) {
			throw new KSPException(H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { mic, isin });
		}

		return isinMicSP;

	}

	/**
	 * 
	 * SECURITIES_GET_ISIN servisini çağırır.
	 * 
	 * @param isin
	 * @return
	 * @throws KSPException
	 */
	public static void validateIsin(String isin) throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		isinSP.put("ISIN", isin);

		isinSP = ServiceExecuter.execute(isinSP);
		if (isinSP.isEmpty()) {
			throw new KSPException(H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { isin });
		}

	}

	/**
	 * Miktarın küsaratlı olup olmadığı bilgisini dönen metod
	 * 
	 * @param amaount
	 * @param errorCode
	 */
	public static boolean isAmountHasKurush(String amount) throws KSPException {

		try {
			int index = amount.indexOf(".");

			if (index > 0 && !amount.substring(index + 1).equals("0"))
				return true;

		}
		catch (Exception e) {

			ExceptionHandler.throwException(e);
		}
		return false;
	}

	/**
	 * @param errCode
	 * @param orderIndex
	 * @param msgOid
	 * @param purpose
	 * @param sendRef
	 * @param sendMember
	 * @param spin SP, gonderilirse SP ile notification yapar.
	 * @param bNewTx true : executeInNewTx <br>
	 *            false : execute
	 * @throws KSPException
	 */
	public static void makeNotification(String errCode, String orderIndex,
	        String msgOid, String purpose, String sendRef, String sendMember,
	        SP spin, boolean bNewTx) throws KSPException {
		if (spin == null)
			spin = new SP();
		if (orderIndex == null || orderIndex.equals("")
		        || orderIndex.equals("0") || Long.parseLong(orderIndex) <= 0)
			orderIndex = "1";
		spin.put("ERROR_CODE", errCode);
		spin.put("TYPE", KSPConstants.MUTABAKAT);
		spin.put("PURPOSE", purpose);
		spin.put("MESSAGE_OID", msgOid);
		spin.put("SENDER_MEMBER", sendMember);
		spin.put("SENDER_REFERENCE", sendRef);
		spin.put("ORDER_INDEX", orderIndex);
		spin
		        .setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		try {
			if (bNewTx)
				ServiceExecuter.executeInNewTx(spin);
			else
				ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			throw new KSPException(e);
		}
	}

	public static DibsTCMBMKKBakiye getTcmbRecord(String isinMicOid,
	        String date) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
			        .createQuery("Select tcmb from DibsTCMBMKKBakiye tcmb "
			                + "where tcmb.isinMicOid=:isinMicOid "
			                + "and tcmb.bakiyeTarihi=to_date(:date,'YYYYMMDD') ");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("date", date);
			List list = query.list();
			if (!list.isEmpty())
				return (DibsTCMBMKKBakiye) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static Isin getIsinByIsinMicOid(String isinMicOid) throws KSPException {
		IsinsMic isinMic = null;
		Query<?> query = null;
		try {
			Session session = HibernateUtil.getSession();
			query = session.createQuery("select im from IsinsMic im where im.objid=:objid ");
			query.setParameter("objid", isinMicOid);
			isinMic = (IsinsMic) query.uniqueResult();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		if (null != isinMic)
			return isinMic.getIsin();
		return null;
	}

	public static SP call_ACCOUNT_GET_MEMBER(String mbrOid, String mbrId, String accOid) throws KSPException {
		SP spOut = null;
		try {
			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			if (StringUtils.isNotEmpty(mbrOid))
				spIn.put("OID", mbrOid);
			if (StringUtils.isNotEmpty(mbrId))
				spIn.put("MEMBER_ID", mbrId);
			if (StringUtils.isNotEmpty(accOid))
				spIn.put("ACC_OID", accOid);
			spOut = ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	public static List<SP> getMKKBalances() throws KSPException {
		java.sql.Connection connection = null;
		PreparedStatement preStmt = null;
		ResultSet resultSet = null;
		List<SP> resultList = new ArrayList<>();
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  SELECT A.ISIN_MIC_OID, A.ISIN,");
			queryBuilder.append("         SUM (A.DOLASIM_BAKIYE) DOLASIM_BAKIYE, ");
			queryBuilder.append("         SUM (A.OMNIBUS_BAKIYE) OMNIBUS_BAKIYE, ");
			queryBuilder.append("         SUM (A.FZKBOH_BAKIYE) FZKBOH_BAKIYE, ");
			queryBuilder.append("         NVL (A.CAPITAL, 0) CAPITAL ");
			queryBuilder.append("    FROM (SELECT " + CacheUtil.getGeneralParamByKeyCode("MT30_HINT", "").getKeyValue());
			queryBuilder.append("               BAL_DOLASIM.ISIN_MIC_OID, ");
			queryBuilder.append("               SUM (BAL_DOLASIM.BALANCE) DOLASIM_BAKIYE, ");
			queryBuilder.append("               0 OMNIBUS_BAKIYE, ");
			queryBuilder.append("               0 FZKBOH_BAKIYE, ");
			queryBuilder.append("               ISNS.CAPITAL CAPITAL, ");
			queryBuilder.append("               ISNS.ISIN ISIN ");
			queryBuilder.append("          FROM BALANCES BAL_DOLASIM, ");
			queryBuilder.append("               ISINS ISNS, ");
			queryBuilder.append("               MICS MCS, ");
			queryBuilder.append("               ISINS_MICS IS_MIC, ");
			queryBuilder.append("               SEC_TYPES ST, ");
			queryBuilder.append("               SEC_CLASSES SC, ");
			queryBuilder.append("               MEMBERS MBR ");
			queryBuilder.append("         WHERE BAL_DOLASIM.IS_LAST = 'E' ");
			queryBuilder.append("           AND ISNS.RECORD_STATUS = 'A' ");
			queryBuilder.append("           AND MCS.RECORD_STATUS = 'A' ");
			queryBuilder.append("           AND IS_MIC.RECORD_STATUS = 'A' ");
			queryBuilder.append("           AND ST.RECORD_STATUS = 'A' ");
			queryBuilder.append("           AND SC.RECORD_STATUS = 'A' ");
			queryBuilder.append("           AND MBR.RECORD_STATUS = 'A' ");
			queryBuilder.append("           AND BAL_DOLASIM.ISIN_MIC_OID = IS_MIC.OBJID ");
			queryBuilder.append("           AND IS_MIC.ISIN_OID = ISNS.OBJID ");
			queryBuilder.append("           AND ISNS.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
			queryBuilder.append("           AND ISNS.VADESI > ?");
			queryBuilder.append("           AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
			queryBuilder.append("           AND SC.SEC_CLASS_CODE = 'DB' ");
			queryBuilder.append("           AND MCS.MIC = 'XIST' ");
			queryBuilder.append("           AND BAL_DOLASIM.MBR_ID_OID = MBR.OBJID ");
			queryBuilder.append("           AND MBR.MBR_ID <> 'TCMB' ");
			queryBuilder.append("      GROUP BY ISIN_MIC_OID, ISIN, ISNS.CAPITAL) A ");
			queryBuilder.append("GROUP BY ISIN_MIC_OID, ISIN, CAPITAL ");

			connection = JdbcUtil.getConnection(ConfigurationFacade.getInstance().getProperty("mkkDataSource", KSPConstants.MKKDS));
			preStmt = connection.prepareStatement(queryBuilder.toString());
			preStmt.setDate(1, new Date(new MKKDateTime(true).getTimeInMillies()));

			resultSet = preStmt.executeQuery();

			SP resultSP;
			while (resultSet.next()) {
				resultSP = new SP();
				resultSP.put("ISIN_MIC_OID", resultSet.getString("ISIN_MIC_OID"));
				resultSP.put("ISIN", resultSet.getString("ISIN"));
				resultSP.put("DOLASIM_BAKIYE", new BigDecimal(resultSet.getString("DOLASIM_BAKIYE")));
				resultSP.put("OMNIBUS_BAKIYE", new BigDecimal(resultSet.getString("OMNIBUS_BAKIYE")));
				resultSP.put("FZKBOH_BAKIYE", new BigDecimal(resultSet.getString("FZKBOH_BAKIYE")));
				resultSP.put("CAPITAL", new BigDecimal(resultSet.getString("CAPITAL")));

				resultList.add(resultSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.closeAll(connection, preStmt, resultSet);
		}

		return resultList;
	}

	/**
	 * 
	 * @param mbrId
	 * @param accClass
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCOUNT_GET_MBRACC_BY_CLASS_withMbrID(String mbrId, String accClass) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_CLASS", accClass);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * @param mbrId
	 * @param accClass
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCOUNT_GET_MBR_ACCNO(String mbrId, String accClass) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_OID", accClass);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * @param addDefCode
	 * @return Objid of AddefCode
	 * @throws KSPException
	 */
	public static String call_SECURITIES_GET_ADDITIONAL_DEF_ByCode(String addDefCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		spIn.put("ADD_DEF_CODE", addDefCode);

		spIn = ServiceExecuter.execute(spIn);
		if (!spIn.existsKey("ADD_DEF_OID"))
			return null;
		return spIn.getAsString("ADD_DEF_OID");
	}

	/**
	 * @param subAccCode
	 * @return Objid of SubAcc
	 * @throws KSPException
	 */
	public static String call_GET_SUBACCOUNT_FROM_CODE(String subAccCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		spIn.put("subAccCode", subAccCode);
		spIn = ServiceExecuter.execute(spIn);
		if (!spIn.existsKey("subAccOid"))
			return null;
		return spIn.getAsString("subAccOid");
	}


	/**
	 * 
	 * @param isinCode
	 * @param micCode
	 * @return objid of IsinMic table
	 * @throws KSPException
	 */
	public static String call_SECURITIES_GET_DEFINED_ISIN_MIC_ByCode(String isinCode, String micCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN", isinCode);
		spIn.put("MIC", micCode);

		spIn = ServiceExecuter.execute(spIn);
		if (!spIn.existsKey("ISIN_MIC_OID"))
			return null;
		return spIn.getAsString("ISIN_MIC_OID");
	}

	/**
	 * 
	 * @param isin
	 * @param mic
	 * @param userType
	 * @param msgType
	 * @param msgFunc
	 * @return
	 * @throws KSPException
	 */
	public static SP call_SECURITIES_VALIDATE_ISIN_MIC(String isin, String mic, String userType, String msgType, String msgFunc) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		spIn.put("ISIN", isin);
		spIn.put("MIC", mic);
		spIn.put("USER_TYPE", userType);
		spIn.put("MSG_TYPE", msgType);
		spIn.put("MSG_FUNCTION", msgFunc);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * @param mbrId
	 * @param userType
	 * @param msgType
	 * @param msgFunc
	 * @param sendRcv
	 * @param mic
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCOUNT_VALIDATE_MEMBER(String mbrId, String userType, String msgType, String msgFunc, String sendRcv, String mic)
	        throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("USER_TYPE", userType);
		spIn.put("MSG_TYPE", msgType);
		spIn.put("MSG_FUNCTION", msgFunc);
		spIn.put("SEND_OR_RECEIVE", sendRcv);
		spIn.put("MIC_CODE", mic);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * @param addDefCode
	 * @param userType
	 * @param msgType
	 * @param msgFunc
	 * @return
	 * @throws KSPException
	 */
	public static SP call_SECURITIES_VALIDATE_SEC_ADDEF(String addDefCode, String userType, String msgType, String msgFunc, String mbrId,
	        String senderOrReceiver) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
		spIn.put("ADD_DEF_CODE", addDefCode);
		spIn.put("USER_TYPE", userType);
		spIn.put("MSG_TYPE", msgType);
		spIn.put("MSG_FUNCTION", msgFunc);
		spIn.put("MBR_ID", mbrId);
		spIn.put("SENDER_RECEIVER", senderOrReceiver);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * ACCOUNT_VALIDATE_ACCOUNT servisini çağırır.
	 * 
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @param MemberID
	 * @param AccNo
	 * @param SendReceive
	 * @return
	 * @throws KSPException
	 */
	public static String call_ACCOUNT_VALIDATE_ACCOUNT(String userType, String msgType, String msgFunction, String MemberID, String AccNo,
	        String SendReceive) throws KSPException {
		SP tmpSP = new SP();
		tmpSP.put("MEMBER_ID", MemberID);
		tmpSP.put("ACC_NO", AccNo);
		tmpSP.put("USER_TYPE", userType);
		tmpSP.put("SEND_OR_RECEIVE", SendReceive);
		tmpSP.put("MSG_TYPE", msgType);
		tmpSP.put("MSG_FUNCTION", msgFunction);
		tmpSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);

		return ServiceExecuter.execute(tmpSP).getAsString("ACC_OID");

	}

	/**
	 * Yetki Kontrolu yapilir
	 * 
	 * @param inBag
	 * @param purpose
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_PROCESS_MESSAGE(CSBag inBag, String purpose) throws KSPException {
		SP message = new SP();
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			message.put("RECEIVER", "MKK");
			message.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			message.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

			// check the SmartCard ....
			if (inBag.existsBagKey("CORE_RC")) {
				// SmartCard present
				message.put("XML", inBag.get("CORE_RC").toString());
				message.put("SIGN", inBag.get("CORE_SIGN").toString());
			}
			else {
				// No Smartcard
				message.put("XML", "No SmartCard is present");
				message.put("SIGN", "");
			}
			message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
			message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
			message.put("SENDER_REFERENCE", "");
			message.put("PURPOSE", purpose);
			message.put("VERSION", KSPConstants.VERSION);
			message.put("TYPE", KSPConstants.DIBS);
			try {
				message.putAll(ServiceExecuter.executeInNewTx(message));
			}
			catch (KSPException e1) {

				ExceptionHandler.throwException(e1);
			}
		}
		catch (Exception e) {
			throw new KSPException(e);
		}
		return message;
	}

	/**
	 * ACCESS_CONTROL_GET_DEFINED_USER servisini çağırır.
	 * 
	 * @param userCode
	 * @return
	 * @throws KSPException
	 */
	public static String getUserType(String userCode) throws KSPException {
		SP tmpSP = new SP();
		tmpSP.put("USER_CODE", userCode);
		tmpSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		return ServiceExecuter.execute(tmpSP).getAsString("USER_TYPE");
	}

	/**
	 * Yapılan işlemleri bildirim sistemine iletir. Eğer paramtreler boş geçilmişse SP'de var olduğu kabul edilir.
	 * 
	 * @param spIn
	 * @param errorCode
	 * @param errorDetails
	 * @param orderIndex
	 * @param messageOid
	 * @param msgType
	 * @param senderMember
	 * @param purpose
	 * @param SenderReference
	 * @param LogNote
	 * @param newTxtt true for new Transaction
	 * @throws KSPException
	 */
	public static void makeNotification(SP spIn, String errorCode, String ErrorDetails,
	        String orderIndex, String messageOid, String msgType, String senderMember,
	        String purpose, String senderReference, String logNote, boolean newTx, Exception e) throws KSPException {
		if (errorCode.length() > 0)
			spIn.put("ERROR_CODE", errorCode);
		if (ErrorDetails.length() > 0)
			spIn.put("ERROR_DETAILS", ErrorDetails);
		if (orderIndex.length() > 0)
			spIn.put("ORDER_INDEX", orderIndex);
		if (messageOid.length() > 0)
			spIn.put("MESSAGE_OID", messageOid);
		if (purpose.length() > 0)
			spIn.put("PURPOSE", purpose);
		if (senderMember.length() > 0)
			spIn.put("SENDER_MEMBER", senderMember);
		if (senderReference.length() > 0)
			spIn.put("SENDER_REFERENCE", senderReference);
		if (msgType.length() > 0)
			spIn.put("TYPE", msgType);
		if (logNote.length() > 0)
			spIn.put("NOTES", logNote);
		if (e != null) {
			MkkLogger.log(MkkLevel.WARN, e);
			ErrorDetails += e.getMessage();
			spIn.put("ERROR_DETAILS", ErrorDetails);
		}

		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);// "NOTIFICATION_MAKE_NOTIFICATION");
		if (newTx)
			ServiceExecuter.executeInNewTx(spIn);
		else
			ServiceExecuter.execute(spIn);

		if (messageOid.length() <= 0)
			messageOid = spIn.getAsString("MESSAGE_OID");
		if (orderIndex.length() <= 0)
			orderIndex = spIn.getAsString("ORDER_INDEX");
		createCSVLog(messageOid, orderIndex, "tamamlandı.", errorCode, true);
	}// makeNotification

	public static void createCSVLog(String msgOid, String msgSeqNo, String csvRow, String errorCode, boolean bNewTx) throws KSPException {
		long nMsgSeqNo;
		nMsgSeqNo = Long.parseLong(msgSeqNo);
		if (nMsgSeqNo < 1)
			msgSeqNo = "1";

		MessageDetailUtil.createMessageDetail(msgOid, msgSeqNo, csvRow, errorCode, bNewTx);
	}


	/**
	 * 
	 * @param mbrId
	 * @param accNo
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(String mbrId, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_NO", accNo);
		return ServiceExecuter.execute(spIn);
	}// call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo

	/**
	 * MESSAGES tablosundaki ORDER_COUNT sahasına kayıt atar
	 * 
	 * @param msgIdOid
	 * @param Count
	 * @return
	 * @throws KSPException
	 */
	public static void call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(String sMsgIdOid, String sOrderCOunt) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT);
		spIn.put("MESSAGE_OID", sMsgIdOid);
		spIn.put("ORDER_COUNT", sOrderCOunt);
		ServiceExecuter.execute(spIn);
	}

	public static String call_SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID(String sIsinMicOid) throws KSPException {
		SP spSecClass = new SP();
		spSecClass.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
		spSecClass.put("ISIN_MIC_OID", sIsinMicOid);
		spSecClass = ServiceExecuter.execute(spSecClass);
		return spSecClass.getAsString("SEC_CLASS_CODE");
	}



	/**
	 * GET_SUBACCOUNT_FROM_CODE Alt hesap kodu aracılığıyla alt hesap kaydını bulur.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	private static String getSubAccCodeOid(String subAccCode) throws KSPException {
		SP tmpSP = new SP();

		String subAccCodeOid = "";
		tmpSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		tmpSP.put("subAccCode", subAccCode);
		tmpSP = ServiceExecuter.execute(tmpSP);
		if (!tmpSP.isEmpty())
			subAccCodeOid = tmpSP.getAsString("subAccOid");

		return subAccCodeOid;
	}

	/**
	 * @param addDefCodeOid
	 * @return Objid of AddefCode
	 * @throws KSPException
	 */
	private static String call_SECURITIES_GET_ADDITIONAL_DEF_ByOid(String addDefCodeOid) throws KSPException {
		// Ek Tanim
		String addDefCode = "";
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		tempSp.put("ADD_DEF_OID", addDefCodeOid);
		tempSp = ServiceExecuter.execute(tempSp);
		if (!tempSp.isEmpty()) {
			addDefCode = tempSp.get("ADD_DEF_CODE").toString();
		}
		return addDefCode;
	}

	/**
	 * 
	 * @param accNoOid
	 * @param
	 * @return
	 * @throws KSPException
	 */
	private static String call_ACCOUNT_GET_ACCOUNT_ByOid(String accNoOid) throws KSPException {
		// Üye Hesap
		String accNo = "";
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		tempSp.put("OID", accNoOid);
		tempSp = ServiceExecuter.execute(tempSp);
		if (!tempSp.isEmpty()) {
			accNo = tempSp.get("ACC_NO").toString();
		}

		return accNo;
	}

	/**
	 * 
	 * @param accOid,
	 * @param subAccOid
	 * @param isinMicOid
	 * @param addDefOid
	 * @return
	 * @throws KSPException
	 */
	public static BigDecimal call_INSTRUCTION_GET_BALANCE(String accOid, String subAccOid, String isinMicOid, String addDefOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spIn.put("ACCOUNT_OID", accOid);
		spIn.put("SUBACCOUNT_OID", subAccOid);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		spIn.put("ADD_DEF_CODE_OID", addDefOid);

		spIn = ServiceExecuter.execute(spIn);

		if (spIn.get("BALANCE_COUNT").toInteger() == 0) {
			return new BigDecimal(0);
		}
		else {
			if (spIn.existsKey("BALANCE")) {
				return spIn.get("BALANCE").toBigDecimal();
			}
			else {
				return new BigDecimal(0);
			}
		}

	}

	/**
	 * NOTIFICATION_MAKE_NOTIFICATION
	 * 
	 * ilgili hataların bildirim sistemine gönderilmesini sağlamak için yazılmış bir servistir
	 * 
	 * @author oatas
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	public static SP call_NOTIFICATION_MAKE_NOTIFICATION(SP inSp, String type) throws KSPException {
		try {
			String errCode = ErrorConstants._0000_errorCode;
			String errDetails = "Başarılı";

			if (inSp.existsKey("ERROR_CODE"))
				errCode = inSp.get("ERROR_CODE").toString();
			if (inSp.existsKey("ERROR_DETAILS"))
				errDetails = inSp.get("ERROR_DETAILS").toString();

			inSp.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			inSp.put("ERROR_CODE", errCode);
			inSp.put("ERROR_DETAILS", errDetails);
			ServiceExecuter.executeInNewTx(inSp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * NOTIFICATION_MAKE_NOTIFICATION
	 * 
	 * ilgili hataların bildirim sistemine gönderilmesini sağlamak için yazılmış bir servistir
	 * 
	 * @author oatas
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	public static SP call_NOTIFICATION_MAKE_NOTIFICATION(SP inSp) throws KSPException {
		try {
			String errCode = ErrorConstants._0000_errorCode;
			String errDetails = "Başarılı";

			if (inSp.existsKey("ERROR_CODE"))
				errCode = inSp.get("ERROR_CODE").toString();
			if (inSp.existsKey("ERROR_DETAILS"))
				errDetails = inSp.get("ERROR_DETAILS").toString();

			inSp.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			inSp.put("ERROR_CODE", errCode);
			inSp.put("ERROR_DETAILS", errDetails);
			ServiceExecuter.execute(inSp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * 
	 * @param objid
	 * @return
	 * @throws KSPException
	 */
	public static DibsASTradeOrders getDibsTradeOrdersByOid(String objid) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		DibsASTradeOrders dibsTradeOrders = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;

			query = session.createQuery("select dibsTradeOrders from  DibsASTradeOrders dibsTradeOrders where dibsTradeOrders.objid = :objid ");
			query.setParameter("objid", objid);

			iterator = query.iterate();
			if (iterator.hasNext()) {
				dibsTradeOrders = ((DibsASTradeOrders) iterator.next());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return dibsTradeOrders;
	}

	@MksService(serviceName = MksServiceEnum.DIBS_ALIMSATIM_SET_ERROR)
	public SP setError(SP inSP) throws KSPException {

		Session session = null;
		Iterator iterator = null;
		DibsASTradeOrders dibsTradeOrders = null;
		String errorCode = inSP.getAsString("ERROR_CODE");
		String objid = inSP.getAsString("OBJID");

		try {

			String errorCodeOid = null;

			if (new ErrorCodeModel().findByErrorCode(errorCode) != null)
				errorCodeOid = new ErrorCodeModel().findByErrorCode(errorCode).getObjid();
			else {
				errorCodeOid = new ErrorCodeModel().findByErrorCode(ErrorConstants.SYS0_errorCode).getObjid();
			}

			session = HibernateUtil.getSession();
			Query<?> query = null;

			query = session.createQuery("select dibsTradeOrders from DibsASTradeOrders dibsTradeOrders where dibsTradeOrders.objid = :objid ");
			query.setParameter("objid", objid);

			iterator = query.iterate();
			if (iterator.hasNext()) {
				dibsTradeOrders = ((DibsASTradeOrders) iterator.next());
				dibsTradeOrders.setErrorCodeOid(errorCodeOid);
				dibsTradeOrders.setOpStat(DIBSConstants.DIBS_TRADE_ORDERS_OP_STAT_HATA);
				session.save(dibsTradeOrders);

			}
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}

		return null;

	}

	/**
	 * 
	 * @param isinMicOid
	 * @param
	 * @return isin, mic
	 * @throws KSPException
	 */
	private static SP call_SECURITIES_GET_DEFINED_ISIN_MIC_ByOid(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN_MIC_OID", isinMicOid);

		spIn = ServiceExecuter.execute(spIn);

		return spIn;
	}


	/**
	 * ACCESS_CONTROL_GET_DEFINED_USER servisini çağırır.
	 * 
	 * @param userCode
	 * @return
	 * @throws KSPException
	 */
	public static String getUserCodeOid(String userCode) throws KSPException {
		SP tmpSP = new SP();

		String userCodeOid = "";
		tmpSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		tmpSP.put("USER_CODE", userCode);
		tmpSP = ServiceExecuter.execute(tmpSP);
		if (!tmpSP.isEmpty())
			userCodeOid = tmpSP.getAsString("USER_OID");

		return userCodeOid;
	}

	/**
	 * Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde yetkisinin olup olmadığı bilgisini kontrol eden metot.
	 * 
	 * @param userCode Kullanıcı kodu bilgisi.
	 * @param mbrId Üye kodu bilgisi.
	 * @param msgType Mesaj tipi bilgisi.
	 * @param msgPurpose Mesaj işlevi bilgisi.
	 * @return ServiceExecuter.execute(spIn) İlgili bilgilere göre o menüyü ya da fonksiyonu kullanan kişinin hakkının bulunup bulunmadığının bilgisini içeren
	 *         {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil#isUserHasEnoughPrivilage(SP) Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde
	 *      yetkisinin olup olmadığı bilgisini kontrol eden metot(servis ismi : ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	 * Yetki kontrolünü çağıran servis.
	 * 
	 * @param orderSP
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(SP spin) throws KSPException {
		SP privilage = new SP();
		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Giriş
			 **/

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put(DIBSConstants.LBL_USER_CODE, spin.getAsString("SENDER"));
			privilage.put(DIBSConstants.LBL_MBR_ID, spin.getAsString("SENDER_MEMBER"));
			privilage.put(DIBSConstants.LBL_MSG_TYPE, spin.getAsString("TYPE"));
			privilage.put(DIBSConstants.LBL_MSG_PURPOSE, spin.getAsString("PURPOSE"));
			privilage = ServiceExecuter.executeInNewTx(privilage);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return privilage;
	}
	
	
	public static SP accessControlAskForPrivilageThrowError(SP spin) throws KSPException {
		SP privilage = null;
		try {
			privilage = call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin);
			if(privilage.isEmpty())
				throw new KSPException(ErrorConstants.MY04_errorCode,"Mesajı gönderen kullanıcının, mesaj bazında yetkisi olmalıdır.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return privilage;
	}

	/**
	 * Gönderilen ek tanım, hesap objid, alt hesap objid, kıymet objid'sine göre sistemdeki bakiyeyi çeken metot.
	 * 
	 * @param addDefCodeOid Ke tanım objid'si.
	 * @param invAccOid Hesap numarası objid'si.
	 * @param subAccOid Alt hesap objid'si.
	 * @param isinMicOid Kıymet objid'si.
	 * @return getBalanceOutSP İlgili bilgilere uygun olan bakiye bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.instruction.internal.BalanceUtil#getBalance(SP) Gönderilen ek tanım, hesap objid, alt hesap objid, kıymet objid'sine göre sistemdeki bakiyeyi çeken metot(servis ismi
	 *      : INSTRUCTION_GET_BALANCE)
	 */
	public static SP getBalance(String addDefCodeOid, String invAccOid, String subAccOid, String isinMicOid) throws KSPException {
		SP getBalanceSP = new SP();
		getBalanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		getBalanceSP.put("ADD_DEF_CODE_OID", addDefCodeOid);
		getBalanceSP.put("ACCOUNT_OID", invAccOid);
		getBalanceSP.put("SUBACCOUNT_OID", subAccOid);
		getBalanceSP.put("ISIN_MIC_OID", isinMicOid);
		SP getBalanceOutSP = ServiceExecuter.execute(getBalanceSP);
		if (getBalanceOutSP.get("BALANCE_COUNT").toInteger() == 0) {
			getBalanceOutSP.put("BALANCE", "0");
		}

		return getBalanceOutSP;
	}

	public static SP call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(String msgType, String msgPurpose) throws KSPException {

		SP msgFuncSP = new SP();
		msgFuncSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		msgFuncSP.put("MSG_TYPE_CODE", KSPConstants.DIBS);
		msgFuncSP.put("MSG_FUNC_CODE", DIBSConstants.AS10_PURPOSE_BATCH_CSV);
		return ServiceExecuter.execute(msgFuncSP);

	}

	public static SP getASTradeOrders(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator iterator = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;

			String mbrId = spin.get("UYE_KODU").toString();
			String date = spin.get("TARIH").toString();
			String opStat = spin.get("OP_STAT").toString();

			String mbrOid = "";
			if (!mbrId.equals(""))
				mbrOid = DIBSUtil.call_ACCOUNT_GET_MEMBER("", mbrId, "").isEmpty() ? "" : DIBSUtil.call_ACCOUNT_GET_MEMBER("", mbrId, "").getAsString("MBR_OID");

			if (mbrId.equals("")) {
				query = session
				        .createQuery("select tradeOrders from DibsASTradeOrders tradeOrders where tradeOrders.opStat=:opStat and "
				                + " tradeOrders.msgDate = to_date(:msgDate,'YYYYMMDD')"
				                + " order by tradeOrders.msgDate asc");
				query.setParameter("opStat", opStat);
				query.setParameter("msgDate", date);
			}
			else {
				query = session
				        .createQuery("select tradeOrders from DibsASTradeOrders tradeOrders where tradeOrders.opStat=:opStat and "
				                + "tradeOrders.mbrIdOid=:mbrIdOid and tradeOrders.msgDate = to_date(:msgDate,'YYYYMMDD')"
				                + " order by tradeOrders.msgDate asc");

				query.setParameter("opStat", opStat);
				query.setParameter("mbrIdOid", mbrOid);
				query.setParameter("msgDate", date);
			}
			iterator = query.iterate();
			int j = 0;
			// Tablo Bilgileri
			String objid = "";
			String mbrAccNo = "";
			String mbrBalance = "";
			String invBalance = "";
			String invAccNo = "";
			String mic = "";
			String isin = "";
			String addDefCode = "";
			String processType = "";
			String processCode = "";
			String processAmount = "";
			String description = "";

			while (iterator.hasNext()) {
				// en fazla tabloda 100 kayıt gösterilecek
				if (j == 100)
					break;

				DibsASTradeOrders dibsTradeOrders = (DibsASTradeOrders) iterator.next();
				objid = dibsTradeOrders.getObjid();

				SP tempSp = DIBSUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC_ByOid(dibsTradeOrders.getIsinMicOid());
				if (!tempSp.isEmpty()) {
					mic = tempSp.get("MIC").toString();
					isin = tempSp.get("ISIN").toString();
				}

				// Ek Tanim
				addDefCode = DIBSUtil.call_SECURITIES_GET_ADDITIONAL_DEF_ByOid(dibsTradeOrders.getAddDefCodeOid());

				// Üye Hesap
				mbrAccNo = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByOid(dibsTradeOrders.getCsdAccIdOid());

				// Üye
				mbrId = DIBSUtil.call_ACCOUNT_GET_MEMBER(dibsTradeOrders.getMbrIdOid(), "", "").isEmpty() ? ""
				        : DIBSUtil.call_ACCOUNT_GET_MEMBER(dibsTradeOrders.getMbrIdOid(), "", "").getAsString("MBR_ID");

				// Yatırımcı Hesap
				invAccNo = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByOid(dibsTradeOrders.getInvAccIdOid());

				// SERB alt hesap kodu oid
				String serbOid = DIBSUtil.getSubAccCodeOid(KSPConstants.SERBEST);

				// Üye bakiye
				mbrBalance = DIBSUtil.call_INSTRUCTION_GET_BALANCE(dibsTradeOrders.getCsdAccIdOid(), serbOid, dibsTradeOrders.getIsinMicOid(),
				        dibsTradeOrders.getAddDefCodeOid()).toString();

				// Yatırımcı bakiye
				invBalance = DIBSUtil.call_INSTRUCTION_GET_BALANCE(dibsTradeOrders.getInvAccIdOid(), serbOid, dibsTradeOrders.getIsinMicOid(),
				        dibsTradeOrders.getAddDefCodeOid()).toString();

				// Adet
				if (dibsTradeOrders.getAMOUNT() != null) {
					processAmount = dibsTradeOrders.getAMOUNT().toString();
				}

				// Açıklama
				if (dibsTradeOrders.getDesc() != null) {
					description = dibsTradeOrders.getDesc();
				}

				// İşlem Tipi
				if (dibsTradeOrders.getOpType() != null) {
					processType = dibsTradeOrders.getOpType();
				}

				// İşlem Türü
				if (dibsTradeOrders.getAsFlag() != null) {
					processCode = dibsTradeOrders.getAsFlag();
				}

				// Hata Kodu
				if (dibsTradeOrders.getErrorCodeOid() != null && opStat.equals(DIBSConstants.DIBS_TRADE_ORDERS_OP_STAT_HATA)) {
					String errorCode = CacheHelper.getCacheByOid(dibsTradeOrders.getErrorCodeOid(), ErrorCode.class).getErrorCode();
					spout.put("ORDER_TABLE", j, "ERROR_CODE", errorCode);
				}
				spout.put("ORDER_TABLE", j, "OBJID", objid);
				spout.put("ORDER_TABLE", j, "MBR_ID", mbrId);
				spout.put("ORDER_TABLE", j, "MBR_ACC_NO", mbrAccNo);
				spout.put("ORDER_TABLE", j, "MBR_BALANCE", mbrBalance);
				spout.put("ORDER_TABLE", j, "INV_ACC_NO", invAccNo);
				spout.put("ORDER_TABLE", j, "MIC", mic);
				spout.put("ORDER_TABLE", j, "ISIN", isin);
				spout.put("ORDER_TABLE", j, "ADD_DEF_CODE", addDefCode);
				spout.put("ORDER_TABLE", j, "BALANCE", invBalance);
				spout.put("ORDER_TABLE", j, "PROCESS_TYPE", processType);
				spout.put("ORDER_TABLE", j, "PROCESS_CODE", processCode);
				spout.put("ORDER_TABLE", j, "AMOUNT", processAmount);
				spout.put("ORDER_TABLE", j, "DESC", description);

				j++;
			} // end of while

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return spout;
	}

	// DepeDevir

	/**
	 * Verilen talimat koduna karşılık oid'yi döner.
	 * 
	 * @param instCode
	 * @return
	 * @throws KSPException
	 */
	public static SP call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(String instCode) throws KSPException {
		SP instructionCodeSP = new SP();
		instructionCodeSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instructionCodeSP.put("MKK_INST_CODE", instCode);

		SP instructionCodeOutSP = ServiceExecuter.execute(instructionCodeSP);

		if (instructionCodeOutSP.isEmpty()) {
			throw new KSPException(TM258_errorCode, "instcode+ ile tanımlı talimat tipi tanımlı değil.");
		}
		return instructionCodeOutSP;
	}

	/**
	 * Bildirim sistemini çağırır.
	 * 
	 * @param spin
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 */
	public static void call_NOTIFICATION(
	        SP spin,
	        String orderIndex,
	        String errorCode,
	        String errorDescription) throws KSPException {

		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);
		if (spin.existsKey("MESSAGE_ID"))
			spNotification.put("LOG_RELATED_MSG_ID", spin.getAsString("MESSAGE_ID"));
		else
			spNotification.put("LOG_RELATED_MSG_ID", "");
		spNotification.put("LOG_RELATED_MSG_SEQ_NO", orderIndex);

		try {
			if (errorCode.equals(ErrorConstants._0000_errorCode))
				ServiceExecuter.execute(spNotification);
			else
				ServiceExecuter.executeInNewTx(spNotification);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Transfer detayının öğrenilmesinde kullanılacak... Değer bulamazsa null döndürür...
	 * 
	 * @author osari
	 * @param messageId,orderNo
	 * @return SecTransEntry
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	public static DIBSDepoDevirListesi getDepoDevirInformation(String msgIdOid, String orderNo) throws KSPException {
		DIBSDepoDevirListesi depoDevirDetail;
		if (msgIdOid == null) {
			throw new KSPException(M002_errorCode, "Message numarası boş....");
		}
		try {
			Session session = HibernateUtil.getSession();
			Query<DIBSDepoDevirListesi> query = session.createQuery("select db from DIBSDepoDevirListesi as db  where db.msgIdOid=:msgIdOid and db.msgSeqNo=:orderno ");
			query.setParameter("msgIdOid", msgIdOid);
			query.setParameter("orderno", new BigDecimal(orderNo));
			query.setMaxResults(1);
			List<DIBSDepoDevirListesi> it = query.list();
			if (it.isEmpty()) {
				throw new KSPException(M008_errorCode, "");
			}

			if (it.size() == 1) {
				depoDevirDetail = it.get(0);
				if (!(depoDevirDetail == null)) {
					return depoDevirDetail;
				}
				else {
					throw new KSPException(M008_errorCode, "");
				}
			}
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Transfer detayının öğrenilmesinde kullanılacak... Değer bulamazsa null döndürür...
	 * 
	 * @author osari
	 * @return SecTransEntry
	 * @throws CSException
	 */
	public static DIBSDepoDevirListesi getDepoDevirInformation(String emktMasterObjid) throws KSPException {
		if (emktMasterObjid == null) {
			throw new KSPException(M002_errorCode, "Message numarası boş....");
		}
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select db from DIBSDepoDevirListesi as db " +
			        "where db.emktMasterOid=:emktMasterOid ");
			query.setParameter("emktMasterOid", emktMasterObjid);
			query.setMaxResults(1);
			List it = query.list();
			if (it.isEmpty()) {
				throw new KSPException(M008_errorCode, "");
			}
			if (it.size() == 1) {
				DIBSDepoDevirListesi depoDevirDetail = (DIBSDepoDevirListesi) it.get(0);
				if (!(depoDevirDetail == null)) {
					return depoDevirDetail;
				}
				else {
					throw new KSPException(M008_errorCode, "");
				}
			}
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Transfer detayının öğrenilmesinde kullanılacak... Değer bulamazsa null döndürür...
	 * 
	 * @author osari
	 * @param messageId,orderNo
	 * @return SecTransEntry
	 * @throws CSException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_DEPODEVIR_GET_DEPO_DEVIR)
	public SP getDepoDevirSp(SP spin) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String sql = "select db.objid, sdrAim.mbrAccNo, " +
			        "m.mic, i.isin, sad.addDefCode, db.amount, db.purchasingDate, " +
			        "db.rcvInvName, db.purchasingCost, " +
			        "db.rcvAccNo, db.description, sub.subAccCode, " +
			        "db.sdrAccIdOid, db.sdrSubAccIdOid, db.isinMicOid, " +
			        "rcvbank.bankCode, rcvBranch.branchCode, db.entryDepoCode, db.sdrMbrIdOid " +
			        "from " +
			        "DIBSDepoDevirListesi as db, IsinsMic as im, Mic as m, Isin as i, " +
			        "SecAdditionalDef as sad, AccsInMbr as sdrAim, SubAccount sub, " +
			        "Bank rcvbank, BankBranch rcvBranch " +
			        "where " +
			        "db.isinMicOid = im.objid and " +
			        "im.isin.objid = i.objid and " +
			        "im.mic.objid = m.objid and " +
			        "rcvbank.objid=db.rcvBankCodeOid and " +
			        "rcvBranch.objid=db.rcvBankBranchCodeOid and " +
			        "db.addDefCode = sad.objid and " +
			        "db.sdrSubAccIdOid=sub.objid and " +
			        "sdrAim.memberByMbrIdOid.objid = db.sdrMbrIdOid and " +
			        "sdrAim.account.objid = db.sdrAccIdOid and " +
			        "db.objid like :objid ";

			Query<?> query = session.createQuery(sql);

			query.setParameter("objid", spin.getAsString("OBJID"));
			query.setMaxResults(1);

			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);

				spOut.put("OBJ_ID", row[0] == null ? "" : row[0].toString());
				spOut.put("SENDER_ACCOUNT_NO", row[1] == null ? "" : row[1].toString());
				spOut.put("MIC", row[2] == null ? "" : row[2].toString());
				spOut.put("ISIN", row[3] == null ? "" : row[3].toString());
				spOut.put("ADD_DEF_CODE", row[4] == null ? "" : row[4].toString());
				spOut.put("AMOUNT", row[5] == null ? "" : row[5].toString());
				spOut.put("PURCHASING_DATE", row[6] == null ? "" : row[6].toString());
				spOut.put("INVESTOR_NAME", row[7] == null ? "" : row[7].toString());
				spOut.put("PURCHASING_COST", row[8] == null ? "" : row[8].toString());
				spOut.put("RECEIVER_ACCOUNT_NO", row[9] == null ? "" : row[9].toString());
				spOut.put("DESCRIPTION", row[10] == null ? "" : row[10].toString());
				spOut.put("SDR_SUB_ACC", row[11] == null ? "" : row[11].toString());
				spOut.put("SDR_ACC_OID", row[12] == null ? "" : row[12].toString());
				spOut.put("SDR_SUB_OID", row[13] == null ? "" : row[13].toString());
				spOut.put("ISIN_MIC_OID", row[14] == null ? "" : row[14].toString());
				spOut.put("ALAN_BANKA_KODU", row[15] == null ? "" : row[15].toString());
				spOut.put("ALAN_SUBE_KODU", row[16] == null ? "" : row[16].toString());
				spOut.put("DEPO_KODU", row[17] == null ? "" : row[17].toString());
				spOut.put("SDR_MBR_ID_OID", row[18] == null ? "" : row[18].toString());

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * Transfer detayının öğrenilmesinde kullanılacak... Değer bulamazsa null döndürür...
	 * 
	 * @param messageId,orderNo
	 * @return SecTransEntry
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	public static DIBSDepoDevirListesi getDepoDevirInformation(String messageId, BigDecimal orderNo) throws KSPException {
		if (messageId == null) {
			throw new KSPException(M002_errorCode, "Message numarası boş....");
		}
		try {
			Session session = HibernateUtil.getSession();
			Query<DIBSDepoDevirListesi> query = session
			        .createQuery("select db from DIBSDepoDevirListesi as db, Message as ms where db.msgIdOid=ms.objid and ms.messageId=:messageId and db.msgSeqNo=:orderno ");
			query.setParameter("messageId", messageId);
			query.setParameter("orderno", orderNo);
			query.setMaxResults(1);
			List<DIBSDepoDevirListesi> list = query.list();
			if (list.isEmpty()) {
				throw new KSPException(M036_errorCode, "Mesaj Id=" + messageId + "ve Emir No=" + orderNo + "olan emrin sistemde kaydı bulunamadı");
			}

			if (list.size() == 1) {
				DIBSDepoDevirListesi depoDevirDetail = list.get(0);
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(depoDevirDetail);
					session.refresh(depoDevirDetail);
				}
				catch (HibernateException e) {
					throw new KSPException(M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}
				if (depoDevirDetail != null) {
					return depoDevirDetail;
				}
				else {
					throw new KSPException(M008_errorCode,
					        "Mesaj Id=" + messageId + "ve Emir No=" + orderNo + "olan emrin sistemde kaydı bulunamadı");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}


	/**
	 * Kıymet transferini EKRANLARDAN onaylamada kullanılır.
	 * 
	 * @param spout
	 * @param orderIndex
	 * @param relatedMessageId
	 * @param relatedOrderNo
	 * @param description
	 * @param serviceName
	 * @param orderResult
	 * @param checkFlag
	 * @throws KSPException
	 */
	public static void call_SERVICE_DB(
	        SP spout,
	        int orderIndex,
	        String relatedMessageId,
	        String relatedOrderNo,
	        String description,
	        MksServiceEnum serviceName,
	        SP orderResult) throws KSPException {
		SP orderSP = new SP();
		try {
			orderSP.putAll(spout);

			orderSP.put("RELATED_MESSAGE_ID", relatedMessageId);
			orderSP.put("ORDER_NO", relatedOrderNo);
			orderSP.put("ORDER_INDEX", orderIndex);
			orderSP.put("DESCRIPTION", description);
			if (orderResult.existsKey("CIKIS_DEPO"))
				orderSP.put("CIKIS_DEPO", orderResult.getAsString("CIKIS_DEPO"));
			orderSP.setServiceName(serviceName);
			;
			ServiceExecuter.executeInNewTx(orderSP);

			// ekrana bilgi göndermek için
			orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
			orderResult.put("LIST", orderIndex, "MESSAGE_ID", relatedMessageId);
			orderResult.put("LIST", orderIndex, "ORDER_NO", relatedOrderNo);
			orderResult.put("LIST", orderIndex, "ERROR_DETAILS", KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (KSPException e) {
			orderResult.put("ERROR", "EXISTS");
			orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
			orderResult.put("LIST", orderIndex, "MESSAGE_ID", relatedMessageId);
			orderResult.put("LIST", orderIndex, "ORDER_NO", relatedOrderNo);
			orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Mesaj bilgilerini almak için kullanılacak service için kullanılır.
	 * 
	 * @param messageInfo
	 * @return
	 * @throws KSPException
	 */

	public static SP call_GET_MESSAGE(SP messageInfo) throws KSPException {
		SP messageSP = new SP();
		SP messageSPout;
		messageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);

		if (messageInfo.existsKey("MESSAGE_ID")) {
			messageSP.put("MESSAGE_ID", messageInfo.getAsString("MESSAGE_ID"));
		}
		else if (messageInfo.existsKey("MESSAGE_OID")) {
			messageSP.put("MESSAGE_OID", messageInfo.getAsString("MESSAGE_OID"));
		}
		messageSPout = ServiceExecuter.execute(messageSP);

		if (messageSPout.isEmpty()) {
			if (messageInfo.existsKey("MESSAGE_ID")) {
				throw new KSPException(M002_errorCode,
				        messageInfo.getAsString("MESSAGE_ID") + " mesaj numarası ile tanımlı mesaj sistemde bulunamamıştır");
			}
			else {
				throw new KSPException(M002_errorCode, " İlgili mesaj sistemde bulunamamıştır");
			}
		}
		return messageSPout;
	}

	public static String emktField(String str, int finalIndex, String delimeter) {
		int index = 0;

		if (str == null)
			str = "";
		index = str.length();
		if (index > finalIndex)
			return str.substring(0, finalIndex);
		if (delimeter.equals(" ")) {
			StringBuilder sb = new StringBuilder(str);
			for (int i = 0; i < finalIndex - index; i++) {
				sb.append(delimeter);
			}
			str = sb.toString();
		}
		else if (delimeter.equals("0"))
			for (int i = 0; i < finalIndex - index; i++)
				str = delimeter + str;

		return str;
	}

	public static String habrGenlEmktField(String str, int finalIndex) {
		int index = 0;
		if (str == null)
			str = "";
		index = str.length();
		if (index > finalIndex)
			return str.substring(0, finalIndex);
		return str;
	}

	public static String call_GET_DEFINED_USER(String userCode) throws KSPException {
		SP senderUserSp = new SP();
		senderUserSp.put("USER_CODE", userCode);
		senderUserSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		senderUserSp = ServiceExecuter.execute(senderUserSp);
		return senderUserSp.getAsString("USER_OID");
	}



	public static String call_GET_ADDITIONAL_DEF(String addDefCode) throws KSPException {
		SP addDefCodeSP = new SP();
		addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		addDefCodeSP.put("ADD_DEF_CODE", addDefCode);
		addDefCodeSP = ServiceExecuter.execute(addDefCodeSP);
		return addDefCodeSP.getAsString("ADD_DEF_OID");
	}


	public static String call_GET_BANK_BRANCH_CONTROL(String bankCode, String bankBranchCode) throws KSPException {
		SP sdrBankBranchSp = new SP();
		sdrBankBranchSp.put("EFT_CODE", bankCode);
		sdrBankBranchSp.put("BRANCH_CODE", bankBranchCode);
		sdrBankBranchSp.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK_BRANCH);
		sdrBankBranchSp = ServiceExecuter.execute(sdrBankBranchSp);
		if (sdrBankBranchSp.isEmpty())
			return DB017_errorCode;
		else
			return sdrBankBranchSp.getAsString("BANK_BRANCH_OID");
	}

	public static String call_GET_BANK_BRANCH(String bankCode, String bankBranchCode) throws KSPException {
		SP sdrBankBranchSp = new SP();
		sdrBankBranchSp.put("EFT_CODE", bankCode);
		sdrBankBranchSp.put("BRANCH_CODE", bankBranchCode);
		sdrBankBranchSp.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK_BRANCH);
		sdrBankBranchSp = ServiceExecuter.execute(sdrBankBranchSp);
		if (sdrBankBranchSp.isEmpty())
			throw new KSPException(DB017_errorCode, "");
		return sdrBankBranchSp.getAsString("BANK_BRANCH_OID");
	}

	public static SP call_ACCOUNT_GET_BANK_BRANCH(String branchOid) throws KSPException {
		SP spout = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK_BRANCH);
			temp.put("BANK_BRANCH_OID", branchOid);
			spout = ServiceExecuter.execute(temp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}


	public static SP call_GET_BANK(String bankCode, String bankCodeOid) throws KSPException {
		SP sdrBankSp = new SP();
		try {
			if (StringUtils.isNotBlank(bankCode))
				sdrBankSp.put("EFT_CODE", bankCode);
			else
				sdrBankSp.put("EFT_OID", bankCodeOid);
			sdrBankSp.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK);
			sdrBankSp = ServiceExecuter.execute(sdrBankSp);
			if (sdrBankSp.isEmpty())
				throw new KSPException(DB016_errorCode, "", new String[] { bankCode });
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return sdrBankSp;
	}




	public static String call_GET_ACCOUNT(String memberId, String accNo) throws KSPException {
		SP accSP = new SP();
		accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		accSP.put("MEMBER_ID", memberId);
		accSP.put("ACC_NO", accNo);
		accSP = ServiceExecuter.execute(accSP);
		return accSP.getAsString("ACC_OID");
	}

	public static String call_GET_ISIN(String isinMicOid) throws KSPException {
		SP isinSp = new SP();
		isinSp.put("ISIN_MIC_OID", isinMicOid);
		isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		isinSp = ServiceExecuter.execute(isinSp);
		return isinSp.getAsString("ISIN");
	}





	public static SP call_GET_INVESTOR_BY_ACC_OID(String accOid) throws KSPException {
		SP accSP = new SP();
		accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
		accSP.put("ACC_OID", accOid);
		return ServiceExecuter.execute(accSP);
	}



	public static int getFieldSize(String serviceFieldName, SP fieldsSP) throws KSPException {
		int fieldSize = 0;
		for (int i = 0; i < fieldsSP.getSize("FIELDS"); i++) {
			if (fieldsSP.getAsString("FIELDS", i, "SERVICE_FIELD_NAME").equals(serviceFieldName)) {
				fieldSize = fieldsSP.get("FIELDS", i, "FIELD_LENGTH").toInteger();
				break;
			}
		}
		return fieldSize;
	}

}