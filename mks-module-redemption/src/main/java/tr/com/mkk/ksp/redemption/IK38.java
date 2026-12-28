/*
 * Created on 05.Haz.2006
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.redemption;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeBilgileri;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.redemption.orm.VarantKiymetItfaDetay;
import tr.com.mkk.ksp.securities.orm.VarantDesc;

/**
 * @author cparlak
 *
 */
@Component(name = MksComponent.Redemption)
public class IK38 {

	private static final String DEFAULT_ADD_DEF_CODE = "A";

	/**
	 * <b>Servis adi: </b>DIBS_ITFA_IK38_NEW <br>
	 * <b>Amac: </b>VARANT KIYMET DAĞITIM GİRİŞ <br>
	 * <b>Spec: </b>
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=9438423 <br>
	 * <b>Input: </b>DOYK_OBJID,VD_OBJID,SENDER_MEMBER,SENDER,PURPOSE <br>
	 * <b>Output:
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spout parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK38_NEW)
	public SP process_IK38_New(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		Connection conn = null;
		PreparedStatement stmt = null;
		try {
			session = HibernateUtil.getSession();
			String doykObjid = spin.getAsString("DOYK_OBJID");
			String vdObjid = spin.getAsString("VD_OBJID");

			/**
			 * Kullanıcı yetki kontrolü yapılır.
			 */
			String mbrID = spin.get("SENDER_MEMBER").toString();
			String userCode = spin.get("SENDER").toString();
			String purpose = spin.getAsString("PURPOSE");
			SP authBag = RedemptionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.ITFA, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			/**
			 * DIBS_ODEME_YAPILACAK_KIYMET tablosundaki kaydın durumu GR
			 * olmalıdır.
			 */
			OdemeYapilacakKiymet doyk = session.get(OdemeYapilacakKiymet.class, doykObjid);
			if (!doyk.getOpStat().equals(RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS))
				throw new KSPException(ErrorConstants.IK01_errorCode, "IK01");

			/**
			 * DIBS_ODEME_BILGILERI tablosundaki kayıtların durumu da GR
			 * olmalıdır.
			 */
			Query<?> query = session.createQuery("select dob from OdemeBilgileri as dob " +
					"where dob.odemeYapilacakKiymet.objid=:doykObjid and dob.opStat not in ('GR','OY') ");
			query.setParameter("doykObjid", doykObjid);
			if (query.list().size() > 0)
				throw new KSPException(ErrorConstants.IK08_errorCode, "IK08");

			/**
			 * DIBS_ODEME_BILGILERI tablosundan gelen kayıtlar dağıtılacak isin
			 * bazında toplanır ve dağıtıma aracı üyenin dağıtıma aracı
			 * hesabının bakiyesinin yeterliliği kontrol edilir.
			 */
			query = session.createQuery("select ob.isinMicOid,  sum(ob.odemeTutari) " +
					"from OdemeBilgileri as ob " +
					"where ob.odemeYapilacakKiymet.objid =:doykObjid " +
					"group by ob.isinMicOid");

			query.setParameter("doykObjid", doykObjid);
			List sumList = query.list();

			query = session.createQuery("select vkid from VarantKiymetItfaDetay as vkid " +
					"where vkid.varantDescOid =:vdObjid ");
			query.setParameter("vdObjid", vdObjid);
			VarantKiymetItfaDetay vkid = (VarantKiymetItfaDetay) query.list().get(0);
			SP balanceSP = null;
			BigDecimal balance = new BigDecimal("0");
			for (int i = 0; i < sumList.size(); i++) {
				Object[] row = (Object[]) sumList.get(i);
				balanceSP = RedemptionUtil.call_INSTRUCTION_GET_BALANCE(vkid.getDistAccOid(),
						RedemptionUtil.call_ACCOUNT_GET_SUBACCOUNT_FROM_CODE(KSPConstants.SERBEST),
						RedemptionUtil.call_SECURITIES_GET_ADDITIONAL_DEF(DEFAULT_ADD_DEF_CODE), row[0].toString());
				if (balanceSP.existsKey("BALANCE"))
					balance = balanceSP.get("BALANCE").toBigDecimal();
				if (balance.compareTo(new BigDecimal(row[1].toString())) < 0)
					throw new KSPException(ErrorConstants.IK30_errorCode, "IK30");

			}
			/**
			 * DIBS_ODEME_YAPILACAK_KIYMET tablosundaki kaydın durumu OB olarak
			 * güncellenir.
			 */
			doyk.setOpStat(RedemptionConstants.ODEME_YAPILACAK_KIYMET_OB);
			session.update(doyk);
			session.flush();

			/**
			 * DIBS_ODEME_BILGILERI tablosundaki kayıtların durumu da OB olarak
			 * güncellenir.
			 */

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			String updateSQL = "update DIBS_ODEME_BILGILERI ob set ob.OP_STAT='" + RedemptionConstants.ODEME_BILGILERI_OB + "' " +
					"where ob.ODEME_YAP_KIYMET_OID = ? and ob.OP_STAT = 'GR' ";
			stmt = conn.prepareStatement(updateSQL);
			stmt.setString(1, doykObjid);
			int rowCount = stmt.executeUpdate();

			if (rowCount < 1)
				throw new KSPException(ErrorConstants.XS001_errorCode, "XS001");

			RedemptionUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "İşlem başarıyla tamamlanmıştır.", true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>DIBS_ITFA_IK38_APPROVE <br>
	 * <b>Amac: </b>VARANT KIYMET DAĞITIM ONAY <br>
	 * <b>Spec: </b>
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=9438532 <br>
	 * <b>Input: </b>
	 * DOYK_OBJID,VD_OBJID,MESSAGE_OID,SENDER_MEMBER,SENDER,PURPOSE <br>
	 * <b>Output:
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spout parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK38_APPROVE)
	public SP process_IK38_Approve(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			String doykObjid = spin.getAsString("DOYK_OBJID");
			String vdObjid = spin.getAsString("VD_OBJID");
			String msgOid = spin.getAsString("MESSAGE_OID");
			/**
			 * Kullanıcı yetki kontrolü yapılır.
			 */
			String mbrID = spin.get("SENDER_MEMBER").toString();
			String userCode = spin.get("SENDER").toString();
			String purpose = spin.getAsString("PURPOSE");
			SP authBag = RedemptionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.ITFA, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			/**
			 * DIBS_ODEME_YAPILACAK_KIYMET tablosundaki kaydın durumu OB
			 * olmalıdır.
			 */
			OdemeYapilacakKiymet doyk = session.get(OdemeYapilacakKiymet.class, doykObjid);
			if (!doyk.getOpStat().equals(RedemptionConstants.ODEME_YAPILACAK_KIYMET_OB))
				throw new KSPException(ErrorConstants.IK03_errorCode, "IK03");

			/**
			 * DIBS_ODEME_BILGILERI tablosundaki kayıtların durumu da OB
			 * olmalıdır.
			 */
			Query<?> query = session.createQuery("select dob from OdemeBilgileri as dob " +
					"where dob.odemeYapilacakKiymet.objid=:doykObjid and dob.opStat not in ('OB', 'OY') ");
			query.setParameter("doykObjid", doykObjid);
			if (query.list().size() > 0)
				throw new KSPException(ErrorConstants.IK09_errorCode, "IK09");

			/**
			 * DIBS_ODEME_BILGILERI tablosundan gelen kayıtlar dağıtılacak isin
			 * bazında toplanır ve dağıtıma aracı üyenin dağıtıma aracı
			 * hesabının bakiyesinin yeterliliği kontrol edilir.
			 */
			query = session.createQuery("select ob.isinMicOid,  sum(ob.odemeTutari) " +
					"from OdemeBilgileri as ob " +
					"where ob.odemeYapilacakKiymet.objid =:doykObjid " +
					"group by ob.isinMicOid");

			query.setParameter("doykObjid", doykObjid);
			List sumList = query.list();

			query = session.createQuery("select vkid from VarantKiymetItfaDetay as vkid " +
					"where vkid.varantDescOid =:vdObjid ");
			query.setParameter("vdObjid", vdObjid);
			List vkidList = query.list();
			VarantKiymetItfaDetay vkid = (VarantKiymetItfaDetay) vkidList.get(0);
			VarantDesc vd = session.get(VarantDesc.class, vkid.getVarantDescOid());
			SP balanceSP = null;
			BigDecimal balance = new BigDecimal("1000000");
			String serbOid = RedemptionUtil.call_ACCOUNT_GET_SUBACCOUNT_FROM_CODE(KSPConstants.SERBEST);
			String rhnaOid = RedemptionUtil.call_ACCOUNT_GET_SUBACCOUNT_FROM_CODE(KSPConstants.REHIN_ALINAN_KIYMETLER);
			String rhnvOid = RedemptionUtil.call_ACCOUNT_GET_SUBACCOUNT_FROM_CODE(KSPConstants.REHIN_VERILEN_KIYMETLER);
			String hacizOid = RedemptionUtil.call_ACCOUNT_GET_SUBACCOUNT_FROM_CODE(KSPConstants.HACZ);
			String addDefOid = RedemptionUtil.call_SECURITIES_GET_ADDITIONAL_DEF(DEFAULT_ADD_DEF_CODE);
			for (int i = 0; i < sumList.size(); i++) {
				Object[] row = (Object[]) sumList.get(i);
				balanceSP = RedemptionUtil.call_INSTRUCTION_GET_BALANCE(vkid.getDistAccOid(), serbOid, addDefOid, row[0].toString());
				if (balanceSP.existsKey("BALANCE"))
					balance = balanceSP.get("BALANCE").toBigDecimal();
				if (balance.compareTo(new BigDecimal(row[1].toString())) < 0)
					throw new KSPException(ErrorConstants.IK30_errorCode, "IK30");

			}
			/**
			 * DIBS_ODEME_YAPILACAK_KIYMET tablosundaki kaydın durumu ON olarak
			 * güncellenir.
			 */
			doyk.setOpStat(RedemptionConstants.ODEME_YAPILACAK_KIYMET_ONAY);
			session.update(doyk);

			/**
			 * DIBS_ODEME_BILGILERI tablosundaki herbir kayıt için ITAKT
			 * talimatı oluşturulur
			 */
			query = session.createQuery("select ob " +
					"from OdemeBilgileri as ob " +
					"where ob.odemeYapilacakKiymet.objid =:doykObjid and ob.opStat = 'OB' ");

			query.setParameter("doykObjid", doykObjid);
			Iterator it = query.iterate();
			OdemeBilgileri ob = null;
			SP instSp = null;

			while (it.hasNext()) {
				ob = (OdemeBilgileri) it.next();
				instSp = RedemptionUtil.createInstruction(new MKKDateTime(true).toDateString(),
						vkid.getDistMbrIdOid(),
						RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(ob.getCsdAccIdOid()).getAsString("MEMBER_ID_OID"),
						vkid.getDistAccOid(),
						ob.getCsdAccIdOid(),
						serbOid,
						ob.getSubAccountOid(),
						ob.getIsinMicOid(),
						addDefOid,
						ob.getOdemeTutari(),
						KSPConstants.ITFA_KIYMET_AKTARIM_TALIMATI,
						msgOid,
						"",
						null);
				if (rhnaOid.equals(ob.getSubAccountOid()) || rhnvOid.equals(ob.getSubAccountOid())) {
					query = session.createQuery("select rd.plListOid from RehinDetay as rd " +
							"where rd.odemeBilgileri.objid =:dbObjid");
					query.setParameter("dbObjid", ob.getObjid());
					String plListOid = null;
					if (query.list().size() > 0)
						plListOid = query.list().get(0).toString();
					else
						throw new KSPException("DIBS_ITFA_REHIN_DETAYLARI tablosunda ilgili kayıt bulunamadı.");
					RedemptionUtil.insertNewPlEntry(plListOid, "", msgOid, new BigDecimal(0), "", ob.getIsinMicOid(), addDefOid, ob.getOdemeTutari());
				}
				if (hacizOid.equals(ob.getSubAccountOid())) {
					SP spDistress = new SP();
					if (null == ob.getDistListOid() || StringUtils.isEmpty(ob.getDistListOid()))
						throw new KSPException("DIBS_ODEME_BILGILERI tablosunda haciz referansı bulunamadı.");
					spDistress.setServiceName(MksServiceEnum.MKK_HC_INSERT_HC_TRANSACTION);
					spDistress.put("MKK_HC_LIST_OID", ob.getDistListOid());
					spDistress.put("MKK_HC_AMOUNT", ob.getOdemeTutari());
					spDistress.put("MKK_HC_OLD_ISIN_MIC_OID", doyk.getIsinMicOid());
					spDistress.put("MKK_HC_ISIN_MIC_OID", ob.getIsinMicOid());
					spDistress.put("MKK_HC_ADD_DEF_CODE_OID", addDefOid);
					spDistress.put("MKK_HC_REASON", "VARANT ITFA");
					spDistress.put("TYPE", "BALANCE UPDATE ETMEK");
					spDistress.put("MKK_INST_OID", instSp.getAsString("MKK_INST_OID"));

					ServiceExecuter.execute(spDistress);
				}
				ob.setCommissionDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
				ob.setOpStat(RedemptionConstants.ODEME_BILGILERI_ONAY);
				session.update(ob);
			}
			session.flush();

			/**
			 * bildirim yapılır.
			 */
			String memberIdFromOid = null;
			SP sdrMbrIdOidSP = RedemptionUtil.call_ACCOUNT_GET_MEMBER("", vd.getIsin().getMbrIdOid());
			if (sdrMbrIdOidSP.existsKey("MBR_ID"))
				memberIdFromOid = sdrMbrIdOidSP.getAsString("MBR_ID");
			spin.put("ISSUER_MBR_ID", memberIdFromOid);
			spin.put("MIC", "XIST");
			spin.put("ISIN", vd.getIsin().getIsin());
			spin.put("ITFA_TARIHI", MKKDateTimeUtil.formatAsMKKDate(vd.getItfaVadeTarihi()));
			spin.put("PURPOSE", purpose);
			spin.put("SENDER_MEMBER", mbrID);
			spin.put("TYPE", KSPConstants.ITFA);
			String[] isins = { "", "", "", "", "", "", "", "", "", "" };// 10
																		// luk
																		// isin
																		// dizisi
																		// oluşturduk.
			String[] ratios = { "", "", "", "", "", "", "", "", "", "" };// 10
																			// luk
																			// dağıtım
																			// oranları
																			// dizisi
																			// oluşturduk.
			String[] mics = { "", "", "", "", "", "", "", "", "", "" };// 10 luk
																		// dağıtım
																		// oranları
																		// dizisi
																		// oluşturduk.
			/** Maximum 10 isin ve oran okuyoruz. */
			for (int k = 0; k < vkidList.size() && k < 10; k++) {
				vkid = (VarantKiymetItfaDetay) vkidList.get(k);
				isins[k] = RedemptionUtil.getIsinCode(vkid.getRedemptionIsinOid());
				ratios[k] = null == vkid.getRatio() ? "" : vkid.getRatio().toString();
				mics[k] = "XIST";
			}
			for (int k = 0; k < 10; k++) {
				spin.put("ISIN" + String.valueOf(k + 1), isins[k]);
				spin.put("ORAN" + String.valueOf(k + 1), ratios[k]);
				spin.put("MIC" + String.valueOf(k + 1), mics[k]);
			}
			RedemptionUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "İşlem başarıyla tamamlanmıştır.", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;

	}

	/**
	 * <b>Servis adi: </b>DIBS_ITFA_IK38_CANCEL <br>
	 * <b>Amac: </b>VARANT KIYMET DAĞITIM İPTAL <br>
	 * <b>Spec: </b>
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=9438540 <br>
	 * <b>Input: </b>DOYK_OBJID,SENDER_MEMBER,SENDER,PURPOSE <br>
	 * <b>Output:
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spout parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK38_CANCEL)
	public SP process_IK38_Cancel(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		Connection conn = null;
		PreparedStatement stmt = null;
		try {
			session = HibernateUtil.getSession();
			String doykObjid = spin.getAsString("DOYK_OBJID");
			/**
			 * Kullanıcı yetki kontrolü yapılır.
			 */
			String mbrID = spin.get("SENDER_MEMBER").toString();
			String userCode = spin.get("SENDER").toString();
			String purpose = spin.getAsString("PURPOSE");
			SP authBag = RedemptionUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.ITFA, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			/**
			 * DIBS_ODEME_YAPILACAK_KIYMET tablosundaki kaydın durumu OB
			 * olmalıdır.
			 */
			OdemeYapilacakKiymet doyk = session.get(OdemeYapilacakKiymet.class, doykObjid);
			if (!doyk.getOpStat().equals(RedemptionConstants.ODEME_YAPILACAK_KIYMET_OB))
				throw new KSPException(ErrorConstants.IK03_errorCode, "IK03");

			/**
			 * DIBS_ODEME_BILGILERI tablosundaki kayıtların durumu da OB
			 * olmalıdır.
			 */
			Query<?> query = session.createQuery("select dob from OdemeBilgileri as dob " +
					"where dob.odemeYapilacakKiymet.objid=:doykObjid and dob.opStat not in ('OB','OY') ");
			query.setParameter("doykObjid", doykObjid);
			if (query.list().size() > 0)
				throw new KSPException(ErrorConstants.IK09_errorCode, "IK09");

			/**
			 * DIBS_ODEME_YAPILACAK_KIYMET tablosundaki kaydın durumu IP olarak
			 * güncellenir.
			 */
			doyk.setOpStat(RedemptionConstants.ODEME_YAPILACAK_KIYMET_IPTAL);
			session.update(doyk);
			session.flush();
			/**
			 * DIBS_ODEME_BILGILERI tablosundaki kayıtların durumu da OB olarak
			 * güncellenir.
			 */

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			String updateSQL = "update DIBS_ODEME_BILGILERI ob set ob.OP_STAT='" + RedemptionConstants.ODEME_BILGILERI_IPTAL + "'" +
					"where ob.ODEME_YAP_KIYMET_OID = ? and ob.OP_STAT = 'OB' ";
			stmt = conn.prepareStatement(updateSQL);
			stmt.setString(1, doykObjid);
			int rowCount = stmt.executeUpdate();

			if (rowCount < 1)
				throw new KSPException(ErrorConstants.XS001_errorCode, "XS001");

			RedemptionUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "İşlem başarıyla tamamlanmıştır.", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);

		}
		return spout;
	}

}