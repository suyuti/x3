
package tr.com.mkk.ksp.distress.presentation.aurora;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Iterator;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.orm.DistressList;
import tr.com.mkk.ksp.distress.orm.DistressTransactions;

/**
 * Haciz izleme ile ilgili işlemlerin yapılması için yazılmış bir servstir
 * 
 * @author gerdogdu
 * @author Özlem Ataş
 */
public class HCZWATCHAU extends AuroraScreenUI {

	public static BigDecimal findRefNoRelatedTotalAmount(String refNoOid, String loginMbr, String opType) throws CSException {

		Session session = null;
		String sqlStr = null;
		String sqlStr2 = null;
		Query<?> query = null;
		Query<?> query2 = null;
		BigDecimal result = new BigDecimal(0);

		try {
			session = HibernateUtil.getSession();

			// login olan kullanıcı uye kodu oid'si bulunur
			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSP.put("MEMBER_ID", loginMbr);
			memberSP = ServiceExecuter.execute(memberSP);
			String mbrIdOid = memberSP.getAsString("MBR_OID");

			if (loginMbr.equals(KSPConstants.MKK_CODE)) {
				sqlStr = "from DistressTransactions disTrans " +
						"where disTrans.relatedRefOid=:relatedRefOid " +
						"and disTrans.opStat <> :opStat";
			}
			else {
				sqlStr = "select disTrans from DistressTransactions disTrans, DistressList dl " +
						"where disTrans.relatedRefOid=:relatedRefOid " +
						"and disTrans.opStat <> :opStat " +
						"and dl.objid = disTrans.distListOid " +
						"and dl.plListOid is null " +
						"and dl.fromMbrIdOid = :fromMbrIdOid ";
				sqlStr2 = "select disTrans from DistressTransactions disTrans, DistressList dl, PlList pl " +
						"where disTrans.relatedRefOid=:relatedRefOid " +
						"and disTrans.opStat <> :opStat " +
						"and dl.objid = disTrans.distListOid " +
						"and dl.plListOid = pl.objid " +
						"and pl.memberBySdrMbrIdOid = :memberBySdrMbrIdOid ";
				query2 = session.createQuery(sqlStr2);
				query2.setParameter("relatedRefOid", refNoOid);
				query2.setParameter("opStat", KSPConstants.IPTAL);
				query2.setParameter("memberBySdrMbrIdOid", mbrIdOid);
			}

			query = session.createQuery(sqlStr);

			query.setParameter("relatedRefOid", refNoOid);
			query.setParameter("opStat", KSPConstants.IPTAL);
			if (!loginMbr.equals(KSPConstants.MKK_CODE))
				query.setParameter("fromMbrIdOid", mbrIdOid);

			List list = query.list();

			if (!loginMbr.equals(KSPConstants.MKK_CODE)) {
				List list2 = query2.list();
				for (int j = 0; j < list2.size(); j++)
					list.add(list2.get(j));
			}

			DistressTransactions disTrans = null;
			if (!list.isEmpty()) {
				for (int i = 0; i < list.size(); i++) {
					disTrans = (DistressTransactions) list.get(i);
					if (disTrans.getOpType().equals(opType)) {
						query = session.createQuery("select disList.plListOid " +
								"from DistressList as disList " +
								"where " +
								"disList.objid=:objid");
						query.setParameter("objid", disTrans.getDistListOid());

						List listNext = query.list();
						if (!listNext.isEmpty()) {
							if (disTrans.getTrlAmount() != null)
								result = result.add(disTrans.getTrlAmount().setScale(2, BigDecimal.ROUND_HALF_UP));
						}
						else
							ExceptionHandler.throwCSException("Sistem Hatası.");
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return result;
	}

	/**
	 * Haciz Giriş ile İlgili Kayıtları Vermek
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC_WATCH_SHOW_DIST_ENTRY)
 public static CSBag showDistressEntry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		Iterator itT = null;
		Iterator itPl = null;
		Iterator itIstirakHaczi = null;
		Iterator itIstirakHaczi2 = null;

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		String distRmvFlag = "";
		if (inBag.existsBagKey("DIST_RMV_FLAG") && !inBag.get("DIST_RMV_FLAG").toString().equals(""))
			distRmvFlag = inBag.get("DIST_RMV_FLAG").toString();

		try {
			createRemoteCallLog(inBag);
			createMessage(inBag, KSPConstants.HACIZ_ISLEMLERI, DistressConstants.HCZWATCH_PURPOSE);
			SP tempSp = new SP();
			SP userSP = new SP();
			SP memberSP = new SP();
			String invRegNoOid = null;
			session = HibernateUtil.getSession();
			String invRegNo = inBag.get("MKK_HC_INV_REGNO").toString();
			String loginUser = inBag.get("LOGIN_USER").toString();

			if (invRegNo.equals(""))
				ExceptionHandler.throwCSException("Lütfen Yatırımcı Sicil Seçerek Tekrar Deneyiniz");

			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			tempSp.put("CRI_REG_NO", invRegNo);
			tempSp.put("INV_STAT", "ALL");
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				invRegNoOid = tempSp.getAsString("INV_OID");
			else
				ExceptionHandler.throwCSException("Yatırımcı Sicil Numarası Sistemde Bulunamadı");

			Query<?> query = null;

			// login olan kullanıcı uye kodu oid'si bulunur
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSP.put("MEMBER_ID", loginUser);
			memberSP = ServiceExecuter.execute(memberSP);
			String mbrIdOid = memberSP.getAsString("MBR_OID");

			String sqlStr = "";
			sqlStr += "select " +
					"dis.refNo," +
					"dis.opStat," +
					"dis.ownerFlag," +
					"dis.noticeDate," +
					"dis.fileNo," +
					"dis.executiveOffice," +
					"dis.creditAmount," +
					"dis.isSubdivision," +
					"dis.reason," +
					"dis.explanation," +
					"dis.objid, " +
					"dis.usercode, " +
					"dis.distRemovalFlag, " +
					"dis.usercodeMbrIdOid " +
					"from DistressInformation dis " +
					"where " +
					"dis.distressInvOid=:distressInvOid " +
					"and " +
					"dis.opStat <> :opStat ";
			if (!distRmvFlag.equals("")) {
				if (distRmvFlag.equals("K"))
					sqlStr += "and (dis.distRemovalFlag = :distRmvFlag or dis.distRemovalFlag is null) ";
				else if (distRmvFlag.equals("T"))
					sqlStr += "and dis.distRemovalFlag = :distRmvFlag ";
			}

			sqlStr += "order by dis.refNo asc";
			query = session.createQuery(sqlStr);

			query.setParameter("distressInvOid", invRegNoOid);
			query.setParameter("opStat", KSPConstants.HC_CANCEL);
			if (!distRmvFlag.equals("") && (distRmvFlag.equals("K") || distRmvFlag.equals("T")))
				query.setParameter("distRmvFlag", distRmvFlag);
			if (loginUser.equals(KSPConstants.MKK_CODE)) {
				List list = query.list();
				Object[] obj = null;
				String mbrCode = "";
				if (!list.isEmpty()) {
					for (int i = 0; i < list.size(); i++) {
						userSP = new SP();
						memberSP = new SP();

						obj = (Object[]) list.get(i);

						// ilgili kayıt için işlem yapan kullanıcı, uye kodu
						// bulunur
						userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
						userSP.put("USER_CODE", obj[11].toString());
						userSP = ServiceExecuter.execute(userSP);
						if (!userSP.isEmpty()) {
							memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
							memberSP.put("OID", userSP.getAsString("MBR_ID_OID"));
							memberSP = ServiceExecuter.execute(memberSP);
							mbrCode = memberSP.getAsString("MBR_ID");
						}

						if (loginUser.equals(KSPConstants.MKK_CODE) || (!loginUser.equals(KSPConstants.MKK_CODE)
								&& (mbrCode.equals(KSPConstants.MKK_CODE) || mbrCode.equals(loginUser)))) {
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_GR_REFNO", obj[0].toString());
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_GR_DURUM_KODU", obj[1].toString());
							if (obj[2].toString().equals("0"))
								outBag.put("MKK_HC_TABLO", i, "MKK_HC_GR_ISLEM_YAPAN", KSPConstants.MKK_CODE);
							else {
								outBag.put("MKK_HC_TABLO", i, "MKK_HC_GR_ISLEM_YAPAN", mbrCode);
							}
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_GR_BILDIRIM_TARIHI",
									MKKDateTimeUtil.formatAsDateWithHourMinute((java.util.Date) obj[3]));
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_GR_DOSYA_NUMARASI", obj[4].toString());
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_GR_BILDIREN_KURUM", obj[5].toString());
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_GR_TUTARI", obj[6].toString());
							if (obj[7].toString().equals("0"))
								outBag.put("MKK_HC_TABLO", i, "MKK_HC_GR_FERILER", "H");
							else
								outBag.put("MKK_HC_TABLO", i, "MKK_HC_GR_FERILER", "E");
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_GR_KARAR", obj[8].toString());
							if (obj[9] != null)
								outBag.put("MKK_HC_TABLO", i, "MKK_HC_GR_ACIKLAMA", obj[9].toString());
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_GR_OID", obj[10].toString());
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_GR_TOPLAM_TUTAR",
									findRefNoRelatedTotalAmount(obj[10].toString(), loginUser, "G").toString());
							if (obj[12] != null) {
								if (obj[12].toString().equals("K"))
									outBag.put("MKK_HC_TABLO", i, "MKK_HC_DIST_RMV_FLAG", "KISMİ");
								if (obj[12].toString().equals("T"))
									outBag.put("MKK_HC_TABLO", i, "MKK_HC_DIST_RMV_FLAG", "TAMAMI");
							}
						}
					} // end for
				}
			}
			else {
				List list = query.list();
				Object[] obj = null;
				String mbrCode = "";
				if (!list.isEmpty()) {
					int j = 0;
					for (int i = 0; i < list.size(); i++) {
						userSP = new SP();
						memberSP = new SP();

						obj = (Object[]) list.get(i);
						String disOid = obj[10].toString();

						// rehin degilse ve haczin kurum ile ilgili hareketi
						// varsa
						Query<?> queryT = session.createQuery("select dl " +
								"from DistressInformation dis, DistressTransactions dt, DistressList dl " +
								"where dt.distListOid = dl.objid " +
								"and dt.relatedRefOid = dis.objid " +
								"and dl.plListOid is null " +
								"and dl.fromMbrIdOid = :fromMbrIdOid " +
								"and dis.objid = :disOid ");
						queryT.setParameter("disOid", disOid);
						queryT.setParameter("fromMbrIdOid", mbrIdOid);
						itT = queryT.iterate();

						// rehin ise ve haczin kurum ile ilgili hareketi varsa
						Query<?> queryPl = session.createQuery("select dl " +
								"from DistressInformation dis, DistressTransactions dt, DistressList dl, PlList pl " +
								"where dt.distListOid = dl.objid " +
								"and dt.relatedRefOid = dis.objid " +
								"and dl.plListOid = pl.objid " +
								"and pl.memberBySdrMbrIdOid = :sdrMbrIdOid " +
								"and dis.objid = :disOid ");
						queryPl.setParameter("disOid", disOid);
						queryPl.setParameter("sdrMbrIdOid", mbrIdOid);
						itPl = queryPl.iterate();

						// Uyenin ve sicilin Dist_Balances'ta bakiyesi var mi
						Query<?> queryIstirakHaczi = session.createQuery("select dl " +
								"from DistressBalance db, DistressList dl " +
								"where db.distListOid = dl.objid " +
								"and db.amount > 0 " +
								"and dl.fromMbrIdOid = :fromMbrIdOid " +
								"and dl.invRegNoOid = :invRegNoOid ");
						queryIstirakHaczi.setParameter("fromMbrIdOid", mbrIdOid);
						queryIstirakHaczi.setParameter("invRegNoOid", invRegNoOid);
						itIstirakHaczi = queryIstirakHaczi.iterate();

						// sonuc donmezse istirak haczidir
						Query<?> queryIstirakHaczi2 = session.createQuery("select dt " +
								"from DistressTransactions dt " +
								"where dt.relatedRefOid = :disOid ");
						queryIstirakHaczi2.setParameter("disOid", disOid);
						itIstirakHaczi2 = queryIstirakHaczi2.iterate();

						boolean control = false;
						if (itT.hasNext() || itPl.hasNext() || (itIstirakHaczi.hasNext() && !itIstirakHaczi2.hasNext())) {
							control = true;
						}

						if (control) {
							userSP = new SP();
							memberSP = new SP();

							obj = (Object[]) list.get(i);

							// //ilgili kayıt için işlem yapan kullanıcı, uye
							// kodu bulunur
							// userSP.setServiceName(ServiceNameEnum.AccessControl.ACCESS_CONTROL_GET_DEFINED_USER);
							// userSP.put("USER_CODE",obj[11].toString());
							// userSP = ServiceExecuter.execute(userSP);
							String distMbrOid = "";
							if (obj[13] != null)
								distMbrOid = obj[13].toString();

							if (!distMbrOid.equals("")) {
								memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
								memberSP.put("OID", distMbrOid);
								memberSP = ServiceExecuter.execute(memberSP);
								mbrCode = memberSP.getAsString("MBR_ID");
							}

							if (loginUser.equals(KSPConstants.MKK_CODE) || (!loginUser.equals(KSPConstants.MKK_CODE)
									&& (mbrCode.equals(KSPConstants.MKK_CODE) || mbrCode.equals(loginUser)))) {
								outBag.put("MKK_HC_TABLO", j, "MKK_HC_GR_REFNO", obj[0].toString());
								outBag.put("MKK_HC_TABLO", j, "MKK_HC_GR_DURUM_KODU", obj[1].toString());
								if (obj[2].toString().equals("0")) {
									outBag.put("MKK_HC_TABLO", j, "MKK_HC_GR_ISLEM_YAPAN", KSPConstants.MKK_CODE);
								}
								else {
									outBag.put("MKK_HC_TABLO", j, "MKK_HC_GR_ISLEM_YAPAN", mbrCode);
								}
								outBag.put("MKK_HC_TABLO", j, "MKK_HC_GR_BILDIRIM_TARIHI",
										MKKDateTimeUtil.formatAsDateWithHourMinute((java.util.Date) obj[3]));
								outBag.put("MKK_HC_TABLO", j, "MKK_HC_GR_DOSYA_NUMARASI", obj[4].toString());
								outBag.put("MKK_HC_TABLO", j, "MKK_HC_GR_BILDIREN_KURUM", obj[5].toString());
								outBag.put("MKK_HC_TABLO", j, "MKK_HC_GR_TUTARI", obj[6].toString());
								if (obj[7].toString().equals("0"))
									outBag.put("MKK_HC_TABLO", j, "MKK_HC_GR_FERILER", "H");
								else
									outBag.put("MKK_HC_TABLO", j, "MKK_HC_GR_FERILER", "E");
								outBag.put("MKK_HC_TABLO", j, "MKK_HC_GR_KARAR", obj[8].toString());
								if (obj[9] != null)
									outBag.put("MKK_HC_TABLO", j, "MKK_HC_GR_ACIKLAMA", obj[9].toString());
								outBag.put("MKK_HC_TABLO", j, "MKK_HC_GR_OID", obj[10].toString());
								// outBag.put("MKK_HC_TABLO",j,"MKK_HC_GR_TOPLAM_TUTAR",
								// DistressMyUtil.getTotalDistressAmount(obj[10].toString()));
								outBag.put("MKK_HC_TABLO", j, "MKK_HC_GR_TOPLAM_TUTAR",
										findRefNoRelatedTotalAmount(obj[10].toString(), loginUser, "G").toString());
								if (obj[12] != null) {
									if (obj[12].toString().equals("K"))
										outBag.put("MKK_HC_TABLO", j, "MKK_HC_DIST_RMV_FLAG", "KISMİ");
									if (obj[12].toString().equals("T"))
										outBag.put("MKK_HC_TABLO", j, "MKK_HC_DIST_RMV_FLAG", "TAMAMI");
								}
								j++;
							}
						}
					}
				}
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);

		}
		return outBag;
	}// end of method

	/**
	 * Haciz Çıkış ile İlgili Kayıtları Vermek
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC_WATCH_DIST_REM_ENTRY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC_WATCH_DIST_REM_ENTRY)
 public static CSBag showDistressRemoveEntry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		Iterator itT = null;
		Iterator itPl = null;
		Iterator itIstirakHaczi = null;
		Iterator itIstirakHaczi2 = null;

		// Connection conn = null;
		// PreparedStatement pstmt = null;
		// ResultSet result = null;

		String distRmvFlag = "";
		if (inBag.existsBagKey("DIST_RMV_FLAG") && !inBag.get("DIST_RMV_FLAG").toString().equals(""))
			distRmvFlag = inBag.get("DIST_RMV_FLAG").toString();

		try {
			SP tempSp = new SP();
			SP memberSP = new SP();
			SP userSP = new SP();
			String invRegNoOid = null;
			session = HibernateUtil.getSession();
			String invRegNo = inBag.get("MKK_HC_INV_REGNO").toString();
			String loginUser = inBag.get("LOGIN_USER").toString();

			if (invRegNo.equals(""))
				ExceptionHandler.throwCSException("Lütfen Yatırımcı Sicil Seçerek Tekrar Deneyiniz");

			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			tempSp.put("CRI_REG_NO", invRegNo);
			tempSp.put("INV_STAT", "ALL");
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				invRegNoOid = tempSp.getAsString("INV_OID");
			else
				ExceptionHandler.throwCSException("Yatırımcı Sicil Numarası Sistemde Bulunamadı");

			// login olan kullanıcı uye kodu oid'si bulunur
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSP.put("MEMBER_ID", loginUser);
			memberSP = ServiceExecuter.execute(memberSP);
			String mbrIdOid = memberSP.getAsString("MBR_OID");

			Query<?> query = null;
			String sqlStr = "";
			sqlStr += "select " +
					"dis.refNo," +
					"dis.opStat," +
					"dis.creditInvRegNoOid," +
					"dis.noticeDate," +
					"dis.fileNo," +
					"dis.executiveOffice," +
					"dis.creditCsdAccIdOid," +
					"dis.creditSubAccIdOid," +
					"dis.reason," +
					"dis.explanation," +
					"dis.objid, " +
					"dis.usercode, " +
					"dis.distRemovalFlag, " +
					"dis.usercodeMbrIdOid " +
					"from DistressRemoveInformation dis " +
					"where " +
					"dis.invRegNoOid=:invRegNoOid " +
					"and " +
					"dis.opStat <> :opStat ";
			if (!distRmvFlag.equals("")) {
				if (distRmvFlag.equals("K"))
					sqlStr += "and (dis.distRemovalFlag = :distRmvFlag or dis.distRemovalFlag is null) ";
				else if (distRmvFlag.equals("T"))
					sqlStr += "and dis.distRemovalFlag = :distRmvFlag ";
			}
			sqlStr += "order by dis.refNo asc";
			query = session.createQuery(sqlStr);

			query.setParameter("invRegNoOid", invRegNoOid);
			query.setParameter("opStat", KSPConstants.HC_CANCEL);
			if (!distRmvFlag.equals("") && (distRmvFlag.equals("K") || distRmvFlag.equals("T")))
				query.setParameter("distRmvFlag", distRmvFlag);

			if (loginUser.equals(KSPConstants.MKK_CODE)) {
				List list = query.list();
				Object[] obj = null;
				String mbrCode = "";
				if (!list.isEmpty()) {
					for (int i = 0; i < list.size(); i++) {
						userSP = new SP();
						memberSP = new SP();
						obj = (Object[]) list.get(i);

						// ilgili kayıt için işlem yapan kullanıcı, uye kodu
						// bulunur
						userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
						userSP.put("USER_CODE", obj[12].toString());
						userSP = ServiceExecuter.execute(userSP);
						if (!userSP.isEmpty()) {
							memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
							memberSP.put("OID", userSP.getAsString("MBR_ID_OID"));
							memberSP = ServiceExecuter.execute(memberSP);
							mbrCode = memberSP.getAsString("MBR_ID");
						}

						if (loginUser.equals(KSPConstants.MKK_CODE) || (!loginUser.equals(KSPConstants.MKK_CODE)
								&& (mbrCode.equals(KSPConstants.MKK_CODE) || mbrCode.equals(loginUser)))) {

							outBag.put("MKK_HC_TABLO", i, "MKK_HC_KLR_REFERANS", obj[0].toString());
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_KLR_DURUM_KODU", obj[1].toString());
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_KLR_ISLEM_YAPAN", mbrCode);

							if (obj[2] != null) {
								tempSp = new SP();
								tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
								tempSp.put("OID", obj[2].toString());
								tempSp = ServiceExecuter.execute(tempSp);
								if (!tempSp.isEmpty())
									outBag.put("MKK_HC_TABLO", i, "MKK_HC_KLR_MUNF_ALACAK", tempSp.getAsString("REG_NO"));
								else
									ExceptionHandler.throwCSException("Münferit Alacaklı Sicil Hatası");
							}
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_KLR_BILDIRIM_TARIHI",
									MKKDateTimeUtil.formatAsDateWithHourMinute((java.util.Date) obj[3]));
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_KLR_DOSYA_NUMARASI", obj[4].toString());
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_KLR_BILDIREN_KURUM", obj[5].toString());

							if (obj[6] != null) {
								tempSp = new SP();
								tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
								tempSp.put("OID", obj[6].toString());
								tempSp = ServiceExecuter.execute(tempSp);
								if (!tempSp.isEmpty()) {
									outBag.put("MKK_HC_TABLO", i, "MKK_HC_KLR_KIYMET_HAREKET_HESAP", tempSp.getAsString("ACC_NO"));
									outBag.put("MKK_HC_TABLO", i, "MKK_HC_KLR_KIYMET_HAREKET_UYE", tempSp.getAsString("MEMBER_ID"));
								}
								else
									ExceptionHandler.throwCSException("Kıymet Hareket Hesap Hatası");
							}

							if (obj[7] != null) {
								tempSp = new SP();
								tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
								tempSp.put("subAccOid", obj[7].toString());
								tempSp = ServiceExecuter.execute(tempSp);
								if (!tempSp.isEmpty())
									outBag.put("MKK_HC_TABLO", i, "MKK_HC_KLR_KIYMET_HAREKET_ALT_HESAP", tempSp.getAsString("subAccCode"));
								else
									ExceptionHandler.throwCSException("Kıymet Hareket Alt Hesap Hatası");
							}

							outBag.put("MKK_HC_TABLO", i, "MKK_HC_KLR_NEDENI", obj[8].toString());
							if (obj[9] != null)
								outBag.put("MKK_HC_TABLO", i, "MKK_HC_KLR_ACIKLAMA", obj[9].toString());
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_KLR_OID", obj[10].toString());
							outBag.put("MKK_HC_TABLO", i, "MKK_HC_KLR_TOPLAM_TUTAR",
									findRefNoRelatedTotalAmount(obj[10].toString(), loginUser, "C").toString());
							if (obj[12] != null) {
								if (obj[12].toString().equals("K"))
									outBag.put("MKK_HC_TABLO", i, "MKK_HC_DIST_RMV_FLAG", "KISMİ");
								if (obj[12].toString().equals("T"))
									outBag.put("MKK_HC_TABLO", i, "MKK_HC_DIST_RMV_FLAG", "TAMAMI");
							}
						} // end if loginUser...
					} // end for
				}
			}
			else {
				List list = query.list();
				Object[] obj = null;
				String mbrCode = "";
				if (!list.isEmpty()) {
					int j = 0;
					for (int i = 0; i < list.size(); i++) {
						userSP = new SP();
						memberSP = new SP();

						obj = (Object[]) list.get(i);
						String disOid = obj[10].toString();

						// rehin ise ve haczin kurum ile ilgili hareketi varsa
						Query<?> queryT = session.createQuery("select dl " +
								"from DistressRemoveInformation dis, DistressTransactions dt, DistressList dl " +
								"where dt.distListOid = dl.objid " +
								"and dt.relatedRefOid = dis.objid " +
								"and dl.plListOid is null " +
								"and dl.fromMbrIdOid = :fromMbrIdOid " +
								"and dis.objid = :disOid ");
						queryT.setParameter("disOid", disOid);
						queryT.setParameter("fromMbrIdOid", mbrIdOid);
						itT = queryT.iterate();

						// rehin ise ve haczin kurum ile ilgili hareketi varsa
						Query<?> queryPl = session.createQuery("select dl " +
								"from DistressRemoveInformation dis, DistressTransactions dt, DistressList dl, PlList pl " +
								"where dt.distListOid = dl.objid " +
								"and dt.relatedRefOid = dis.objid " +
								"and dl.plListOid = pl.objid " +
								"and pl.memberBySdrMbrIdOid = :sdrMbrIdOid " +
								"and dis.objid = :disOid ");
						queryPl.setParameter("disOid", disOid);
						queryPl.setParameter("sdrMbrIdOid", mbrIdOid);
						itPl = queryPl.iterate();

						// Uyenin ve sicilin Dist_Balances'ta bakiyesi var mi
						Query<?> queryIstirakHaczi = session.createQuery("select dl " +
								"from DistressBalance db, DistressList dl " +
								"where db.distListOid = dl.objid " +
								"and db.amount > 0 " +
								"and dl.fromMbrIdOid = :fromMbrIdOid " +
								"and dl.invRegNoOid = :invRegNoOid ");
						queryIstirakHaczi.setParameter("fromMbrIdOid", mbrIdOid);
						queryIstirakHaczi.setParameter("invRegNoOid", invRegNoOid);
						itIstirakHaczi = queryIstirakHaczi.iterate();

						// sonuc donmezse istirak haczidir
						Query<?> queryIstirakHaczi2 = session.createQuery("select dt " +
								"from DistressTransactions dt " +
								"where dt.relatedRefOid = :disOid ");
						queryIstirakHaczi2.setParameter("disOid", disOid);
						itIstirakHaczi2 = queryIstirakHaczi2.iterate();

						boolean control = false;
						if (itT.hasNext() || itPl.hasNext() || (itIstirakHaczi.hasNext() && !itIstirakHaczi2.hasNext())) {
							control = true;
						}

						if (control) {
							userSP = new SP();
							memberSP = new SP();
							obj = (Object[]) list.get(i);

							String distMbrOid = "";
							if (obj[13] != null)
								distMbrOid = obj[13].toString();

							if (!distMbrOid.equals("")) {
								memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
								memberSP.put("OID", distMbrOid);
								memberSP = ServiceExecuter.execute(memberSP);
								mbrCode = memberSP.getAsString("MBR_ID");
							}

							if (loginUser.equals(KSPConstants.MKK_CODE) || (!loginUser.equals(KSPConstants.MKK_CODE)
									&& (mbrCode.equals(KSPConstants.MKK_CODE) || mbrCode.equals(loginUser)))) {

								outBag.put("MKK_HC_TABLO", j, "MKK_HC_KLR_REFERANS", obj[0].toString());
								outBag.put("MKK_HC_TABLO", j, "MKK_HC_KLR_DURUM_KODU", obj[1].toString());
								outBag.put("MKK_HC_TABLO", j, "MKK_HC_KLR_ISLEM_YAPAN", mbrCode);

								if (obj[2] != null) {
									tempSp = new SP();
									tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
									tempSp.put("OID", obj[2].toString());
									tempSp = ServiceExecuter.execute(tempSp);
									if (!tempSp.isEmpty())
										outBag.put("MKK_HC_TABLO", j, "MKK_HC_KLR_MUNF_ALACAK", tempSp.getAsString("REG_NO"));
									else
										ExceptionHandler.throwCSException("Münferit Alacaklı Sicil Hatası");
								}

								outBag.put("MKK_HC_TABLO", j, "MKK_HC_KLR_BILDIRIM_TARIHI", MKKDateTimeUtil.formatAsDateWithHourMinute((java.util.Date) obj[3]));
								outBag.put("MKK_HC_TABLO", j, "MKK_HC_KLR_DOSYA_NUMARASI", obj[4].toString());
								outBag.put("MKK_HC_TABLO", j, "MKK_HC_KLR_BILDIREN_KURUM", obj[5].toString());

								if (obj[6] != null) {
									tempSp = new SP();
									tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
									tempSp.put("OID", obj[6].toString());
									tempSp = ServiceExecuter.execute(tempSp);
									if (!tempSp.isEmpty()) {
										outBag.put("MKK_HC_TABLO", j, "MKK_HC_KLR_KIYMET_HAREKET_HESAP", tempSp.getAsString("ACC_NO"));
										outBag.put("MKK_HC_TABLO", j, "MKK_HC_KLR_KIYMET_HAREKET_UYE", tempSp.getAsString("MEMBER_ID"));
									}
									else
										ExceptionHandler.throwCSException("Kıymet Hareket Hesap Hatası");
								}

								if (obj[7] != null) {
									tempSp = new SP();
									tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
									tempSp.put("subAccOid", obj[7].toString());
									tempSp = ServiceExecuter.execute(tempSp);
									if (!tempSp.isEmpty())
										outBag.put("MKK_HC_TABLO", j, "MKK_HC_KLR_KIYMET_HAREKET_ALT_HESAP", tempSp.getAsString("subAccCode"));
									else
										ExceptionHandler.throwCSException("Kıymet Hareket Alt Hesap Hatası");
								}

								outBag.put("MKK_HC_TABLO", j, "MKK_HC_KLR_NEDENI", obj[8].toString());
								if (obj[9] != null)
									outBag.put("MKK_HC_TABLO", j, "MKK_HC_KLR_ACIKLAMA", obj[9].toString());
								outBag.put("MKK_HC_TABLO", j, "MKK_HC_KLR_OID", obj[10].toString());
								outBag.put("MKK_HC_TABLO", j, "MKK_HC_KLR_TOPLAM_TUTAR",
										findRefNoRelatedTotalAmount(obj[10].toString(), loginUser, "C").toString());
								if (obj[12] != null) {
									if (obj[12].toString().equals("K"))
										outBag.put("MKK_HC_TABLO", j, "MKK_HC_DIST_RMV_FLAG", "KISMİ");
									if (obj[12].toString().equals("T"))
										outBag.put("MKK_HC_TABLO", j, "MKK_HC_DIST_RMV_FLAG", "TAMAMI");
								}
								j++;
							} // end if loginUser...
						}
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}// end of method

	/**
	 * Giriş İşlemine Ait Hareket Kayıtlarını Getirir.
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC_WATCH_SHOW_DIST_TRANS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC_WATCH_SHOW_DIST_TRANS)
 public static CSBag showDistressTransEntry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String sqlStr = null;
		String sqlStr2 = null;
		Query<?> query = null;
		Query<?> query2 = null;

		try {
			SP tempSp = new SP();
			String loginUser = inBag.get("LOGIN_USER").toString();
			session = HibernateUtil.getSession();
			String refNoOid = inBag.get("MKK_HC_REFNO_OID").toString();
			if (refNoOid.equals(""))
				ExceptionHandler.throwCSException("Lütfen Referans Seçerek Tekrar Deneyiniz");

			// login olan kullanıcı uye kodu oid'si bulunur
			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSP.put("MEMBER_ID", loginUser);
			memberSP = ServiceExecuter.execute(memberSP);
			String mbrIdOid = memberSP.getAsString("MBR_OID");

			if (loginUser.equals(KSPConstants.MKK_CODE)) {
				sqlStr = "from DistressTransactions disTrans " +
						"where " +
						"disTrans.relatedRefOid=:relatedRefOid " +
						"and disTrans.opStat <> :opStat";
			}
			else {
				sqlStr = "select disTrans from DistressTransactions disTrans, DistressList dl " +
						"where " +
						"disTrans.relatedRefOid=:relatedRefOid " +
						"and disTrans.opStat <> :opStat " +
						"and dl.objid = disTrans.distListOid " +
						"and dl.plListOid is null " +
						"and dl.fromMbrIdOid = :fromMbrIdOid ";
				sqlStr2 = "select disTrans from DistressTransactions disTrans, DistressList dl, PlList pl " +
						"where " +
						"disTrans.relatedRefOid=:relatedRefOid " +
						"and disTrans.opStat <> :opStat " +
						"and dl.objid = disTrans.distListOid " +
						"and dl.plListOid = pl.objid " +
						"and pl.memberBySdrMbrIdOid = :memberBySdrMbrIdOid ";
				query2 = session.createQuery(sqlStr2);
				query2.setParameter("relatedRefOid", refNoOid);
				query2.setParameter("opStat", KSPConstants.IPTAL);
				query2.setParameter("memberBySdrMbrIdOid", mbrIdOid);
			}

			query = session.createQuery(sqlStr);

			query.setParameter("relatedRefOid", refNoOid);
			query.setParameter("opStat", KSPConstants.IPTAL);
			if (!loginUser.equals(KSPConstants.MKK_CODE))
				query.setParameter("fromMbrIdOid", mbrIdOid);

			List list = query.list();

			if (!loginUser.equals(KSPConstants.MKK_CODE)) {
				List list2 = query2.list();
				for (int j = 0; j < list2.size(); j++)
					list.add(list2.get(j));
			}

			DistressTransactions disTrans = null;
			int size = 0;
			if (!list.isEmpty()) {
				for (int i = 0; i < list.size(); i++) {
					disTrans = (DistressTransactions) list.get(i);

					query = session.createQuery("select disList from DistressList as disList " +
							"where disList.objid=:objid");
					query.setParameter("objid", disTrans.getDistListOid());

					List listNext = query.list();
					if (!listNext.isEmpty()) {
						DistressList disList = (DistressList) listNext.get(0);
						outBag.put("MKK_HC_TABLO", size, "MKK_HC_KAR_GIR_CIK", disTrans.getOpType());
						tempSp = new SP();
						tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
						tempSp.put("ISIN_MIC_OID", disTrans.getIsinMicOid());
						tempSp = ServiceExecuter.execute(tempSp);
						if (!tempSp.isEmpty()) {
							outBag.put("MKK_HC_TABLO", size, "MKK_HC_HAR_MIC", tempSp.getAsString("MIC"));
							outBag.put("MKK_HC_TABLO", size, "MKK_HC_HAR_ISIN", tempSp.getAsString("ISIN"));
						}
						else
							ExceptionHandler.throwCSException("İlgili Kayıttaki Kıymet Sistemde Bulunamadı.");

						// Ek Tanim
						tempSp = new SP();
						tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
						tempSp.put("ADD_DEF_OID", disTrans.getSecAddDefOid());
						tempSp = ServiceExecuter.execute(tempSp);
						if (!tempSp.isEmpty())
							outBag.put("MKK_HC_TABLO", size, "MKK_HC_HAR_EK_TANIM", tempSp.getAsString("ADD_DEF_CODE"));
						else
							ExceptionHandler.throwCSException("İlgili Kayıttaki Ek Tanım Sistemde Bulunamadı.");

						outBag.put("MKK_HC_TABLO", size, "MKK_HC_HAR_TALEP_ADETI", disTrans.getAmount().toString());
						outBag.put("MKK_HC_TABLO", size, "MKK_HC_HAR_GERC_ADET", disTrans.getExecAmount().toString());
						outBag.put("MKK_HC_TABLO", size, "MKK_HC_HAR_DURUM_KODU", disTrans.getOpStat().toString());
						if (disTrans.getTransReason() != null)
							outBag.put("MKK_HC_TABLO", size, "MKK_HC_TRANS_REASON", disTrans.getTransReason().toString());

						// YTL Tutarı
						if (disTrans.getTrlAmount() != null)
							outBag.put("MKK_HC_TABLO", size, "MKK_HC_KIYMET_FIYATI",
									disTrans.getTrlAmount().setScale(2, BigDecimal.ROUND_HALF_UP).toString());

						if (disList.getPlListOid() != null) {
							outBag.put("MKK_HC_TABLO", size, "MKK_HC_HAR_RT_DETAY", true);
							outBag.put("MKK_HC_TABLO", size, "MKK_HC_RT_LIST_OID", disList.getPlListOid());
						}
						if (disList.getReferenceNo() != null)
							outBag.put("MKK_HC_TABLO", size, "MKK_HC_REFERENCE_NO", disList.getReferenceNo().toString());
						outBag.put("MKK_HC_TABLO", size, "MKK_HC_DIST_LIST_OID", disList.getObjid());

						size++;
					}
					else
						ExceptionHandler.throwCSException("Sistem Hatası.");
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

}
