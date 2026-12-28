package tr.com.mkk.ksp.pon;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;

@Component(name = MksComponent.Pon)
public class HA30 {
	/**
	 * <b>Servis adi: </b>HA30_BATCH_PROCESS <br>
	 * <b>Amac: </b> BİLDİRİM YAPMAYAN İHRAÇÇI BATCH İŞLEMİ <br>
	 * <b>Spec: </b>HA30
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=25433060 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param spIn ...
	 * @return ...
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.HA30_BATCH_PROCESS)
	public SP process(SP spIn) throws KSPException {

		SP spIn2 = spIn;
		Connection conn = null;
		PreparedStatement stat = null;
		ResultSet rs = null;
		Session session = null;
		String issuerMbrCodeOid = "";
		ArrayList<String> mbrList = new ArrayList<String>();
		int orderSum = 0;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.VERADS);
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select distinct pon.issuerMbrCodeOid from PublicOfferNotification pon, IsinsMic im, SecType st, SecClasses sc " +
							" where pon.opType = :opType " +
							" and pon.stateCode = :stateCode " +
							" and pon.isinMicOid = im.objid " +
							" and im.isin.detClassCode = st.secTypeCode " +
							" and st.secClassCodeOid = sc.objid " +
							" and sc.secClassCode = :secClass ");

			query.setParameter("stateCode", KSPConstants.ORDER_STATUE_COMPLETED);
			query.setParameter("opType", PonConstants.PON_KAYDI_IHRAC);
			query.setParameter("secClass", KSPConstants.SECURITY_CLASS_CODE_HS);
			Iterator iter = query.iterate();
			StringBuilder sb;
			while (iter.hasNext()) {
				orderSum++;
				boolean makeNotif = false;
				issuerMbrCodeOid = iter.next().toString();
				sb = new StringBuilder("");
				sb.append("select distinct pon from PublicOfferNotification pon, Balance b, AccsInMbr acc, SecAdditionalDef sad ");
				sb.append(" where b.isinMicOid = pon.isinMicOid ");
				sb.append(" and b.mbrIdOid = pon.issuerMbrCodeOid");
				sb.append(" and pon.issuerMbrCodeOid = :issuerMbrCodeOid");
				sb.append(" and acc.mbrAccNo = :ihrac ");
				sb.append(" and b.mbrIdOid = acc.memberByMbrIdOid.objid ");
				sb.append(" and acc.memberByMbrIdOid = pon.issuerMbrCodeOid");
				sb.append(" and b.accountOid = acc.account.objid ");
				sb.append(" and b.isLast = 'E' ");
				sb.append(" and sad.objid = b.addDefCodeOid ");
				sb.append(" and sad.addDefCode <> 'X' ");
				sb.append(" and b.balance > 0 ");
				Query q = session.createQuery(sb.toString());
				q.setParameter("issuerMbrCodeOid", issuerMbrCodeOid);
				q.setParameter("ihrac", PonConstants.HESAP_IHRACH);
				Iterator balanceItr = q.iterate();
				if (balanceItr.hasNext())
					makeNotif = true;
				if (!makeNotif) {
					Query qr = session.createQuery("select jd from JointDeclaration jd where jd.mbrIdOid =:mbrIdOid  ");
					qr.setParameter("mbrIdOid", issuerMbrCodeOid);
					Iterator it = qr.iterate();
					if (!it.hasNext())
						makeNotif = true;
				}
				if (!makeNotif) {
					Query qr = session.createQuery("select i from Insider i where i.member.objid =:mbrIdOid  ");
					qr.setParameter("mbrIdOid", issuerMbrCodeOid);
					Iterator it = qr.iterate();
					if (!it.hasNext())
						makeNotif = true;
				}
				if (makeNotif) {
					SP memberSp = new SP();
					memberSp.put("OID", issuerMbrCodeOid);
					memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					memberSp = ServiceExecuter.execute(memberSp);
					spIn.put("MEMBER", memberSp.getAsString("MBR_ID"));
					PonUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "", true);
					mbrList.add(memberSp.getAsString("MBR_ID"));
				}

			}

			stat = conn.prepareStatement("SELECT DISTINCT A12.ISIN_MIC_OID  ISIN_MIC_OID, " +
					"A12.ISIN  ISIN, " +
					"A12.ISIN_DESC  ISIN_DESC, " +
					"A12.NOMINAL_RATIO  NOMINAL_RATIO, " +
					"A12.IHR_MBR_OID  IHR_MBR_OID, " +
					"A13.MBR_ID  MBR_ID, " +
					"A13.MBR_TITLE  MBR_TITLE, " +
					"A13.TAX_NO  TAX_NO, " +
					"A13.MBR_STATUS_OID  MBR_STATUS_OID, " +
					"A14.MBR_STATUS_CODE  MBR_STATUS_CODE, " +
					"A14.MBR_STATUS_DESC  MBR_STATUS_DESC, " +
					"A13.MBR_STATUSES_DESC_OID  MEMBER_STATUSES_DESC_OID, " +
					"A15.MEMBER_STATUSES_DESC  MEMBER_STATUSES_DESC " +
					"FROM    VERA.ISINS_MICS    A12,  " +
					"VERA.MEMBERS    A13,  " +
					"VERA.MEMBER_STATUSES    A14,  " +
					"VERA.MEMBER_STATUSES_DESC    A15 " +
					"WHERE    A12.IHR_MBR_OID = A13.MBR_OID AND  " +
					"A13.MBR_STATUS_OID = A14.MBR_STATUS_OID AND  " +
					"A13.MBR_STATUSES_DESC_OID = A15.MEMBER_STATUSES_DESC_OID " +
					"AND    (A12.SEC_CLASS_OID IN ('8a8ae4a607d623c20107d816e5ea27d0') " +
					"AND A12.SEC_STAT = 'Y' " +
					"AND A12.RECORD_STATUS = 'A' " +
					"AND A14.MBR_STATUS_CODE NOT IN (10, 24) " +
					"AND A15.MEMBER_STATUSES_DESC NOT IN ('Kottan Çıkma/Pazarlardan Sürekli Men')) " +
					"AND A12.NOMINAL_RATIO IS NULL order by MBR_ID");
			rs = stat.executeQuery();
			String banList = CacheUtil.getGeneralParamByKeyCode("VOTING_RIGHT_NOTIF_EXC").getKeyValue();
			while (rs.next()) {
				orderSum++;
				if (!mbrList.contains(rs.getString("MBR_ID"))) {
					spIn2.put("MEMBER", rs.getString("MBR_ID"));
					if (banList == null) {
						PonUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "", true);
						mbrList.add(rs.getString("MBR_ID"));
					}
					else if (!banList.contains(rs.getString("ISIN"))) {
						PonUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "", true);
						mbrList.add(rs.getString("MBR_ID"));
					}
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.closeAll(conn, stat, rs);
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return new SP();
	}
}