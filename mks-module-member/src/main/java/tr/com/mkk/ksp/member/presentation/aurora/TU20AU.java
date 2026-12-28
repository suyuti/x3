package tr.com.mkk.ksp.member.presentation.aurora;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.MbrEntFeeNotif;
import tr.com.mkk.ksp.member.orm.MbrIssueClass;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author scelik
 */

public class TU20AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	@AuroraService(serviceName = AuroraServiceEnum.TU20_GET_MEMBERSHIP_TYPE, messagePurpose = AuroraPurposeEnum.PURPOSE_TU20_GET_MEMBERSHIP_TYPE)
 public static CSBag getMembershipType(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;
		int index = 0;

		try {
			session = HibernateUtil.getSession();
			SP memberSp = new SP();
			memberSp.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());
			memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSp = ServiceExecuter.execute(memberSp);
			String mbrIdOid = memberSp.getAsString("MBR_OID");
			String mbrTypeCode = memberSp.getAsString("MBR_TYPE_CODE");
			String mbrClassCode = memberSp.getAsString("MBR_CLASS_CODE");
			Member member = session.get(Member.class, mbrIdOid);
			Iterator mbrIssueClassIterator = member.getMbrIssueClass().iterator();

			boolean issueTypeHS = false;
			while (mbrIssueClassIterator.hasNext() && !issueTypeHS) {
				MbrIssueClass mbrIssueClass = (MbrIssueClass) mbrIssueClassIterator.next();
				if (mbrIssueClass.getHisseSenedi() != null && MemberUtil.convToTrueFalse(mbrIssueClass.getHisseSenedi()))
					issueTypeHS = true;
			}

			if (mbrClassCode.equals(KSPConstants.ARACI_KURULUS) && mbrTypeCode.equals(KSPConstants.ARACI_KURUM)) {
				outBag.put("MBRSHIP_TYPE", index, 0, "NR");
				outBag.put("MBRSHIP_TYPE", index, 1, "Normal");
				index++;
				outBag.put("MBRSHIP_TYPE", index, 0, "DR");
				outBag.put("MBRSHIP_TYPE", index, 1, "Diğer");
				index++;
				outBag.put("MBRSHIP_TYPE", index, 0, "61");
				outBag.put("MBRSHIP_TYPE", index, 1, "61/B");
				index++;
				outBag.put("MBRSHIP_TYPE", index, 0, "TS");
				outBag.put("MBRSHIP_TYPE", index, 1, "TVS ile saklama sözleşmesi var.");
				index++;
			}
			else if (mbrClassCode.equals(KSPConstants.ARACI_KURULUS) && !mbrTypeCode.equals(KSPConstants.ARACI_KURUM)) {
				outBag.put("MBRSHIP_TYPE", index, 0, "NR");
				outBag.put("MBRSHIP_TYPE", index, 1, "Normal");
				index++;
				outBag.put("MBRSHIP_TYPE", index, 0, "DR");
				outBag.put("MBRSHIP_TYPE", index, 1, "Diğer");
				index++;
				outBag.put("MBRSHIP_TYPE", index, 0, "TS");
				outBag.put("MBRSHIP_TYPE", index, 1, "TVS ile saklama sözleşmesi var.");
				index++;
			}
			else if (mbrClassCode.equals(KSPConstants.IHRACCI) && issueTypeHS) {
				outBag.put("MBRSHIP_TYPE", index, 0, "NR");
				outBag.put("MBRSHIP_TYPE", index, 1, "Normal");
				index++;
				outBag.put("MBRSHIP_TYPE", index, 0, "GS");
				outBag.put("MBRSHIP_TYPE", index, 1, "GİP/POP");
				index++;
				outBag.put("MBRSHIP_TYPE", index, 0, "DR");
				outBag.put("MBRSHIP_TYPE", index, 1, "Diğer");
				index++;
			}
			else {
				outBag.put("MBRSHIP_TYPE", index, 0, "NR");
				outBag.put("MBRSHIP_TYPE", index, 1, "Normal");
				index++;
				outBag.put("MBRSHIP_TYPE", index, 0, "DR");
				outBag.put("MBRSHIP_TYPE", index, 1, "Diğer");
				index++;
			}
			outBag.put("MBR_TYPE_CODE", mbrTypeCode);
			outBag.put("MBR_CLASS_CODE", mbrClassCode);
			outBag.put("ISSUE_TYPE_HS", issueTypeHS);
			outBag.put("MBR_ID_OID", mbrIdOid);
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.TU20_GET_MEMBERSHIP_FEE_AMOUNT, messagePurpose = AuroraPurposeEnum.PURPOSE_TU20_GET_MEMBERSHIP_FEE_AMOUNT)
 public static CSBag getMbrshipFeeAmount(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String mbrIdOid = inBag.get("MBR_ID_OID").toString();
			String mbrTypeCode = inBag.get("MBR_TYPE_CODE").toString();
			String mbrClassCode = inBag.get("MBR_CLASS_CODE").toString();
			String mbrshipType = inBag.get("MBRSHIP_TYPE").toString();
			BigDecimal paidCapital = inBag.get("PAID_CAPITAL").toBigDecimal();
			BigDecimal mbrShipAmount = null;
			Member member = session.get(Member.class, mbrIdOid);

			SP mbrIssueClassSP = MemberUtil.getMbrIssueClass(inBag.get("MBR_ID_OID").toString());
			if (mbrClassCode.equals(KSPConstants.ARACI_KURULUS) && mbrTypeCode.equals(KSPConstants.ARACI_KURUM)
					&& (member.getCustdClass().contains(KSPConstants.CUSTD_CLASS_GENEL_SAKLAMA)
							|| member.getCustdClass().contains(KSPConstants.CUSTD_CLASS_SINIRLI_SAKLAMA))
					&& mbrshipType.equals(KSPConstants.MBRSHIP_FEE_NORMAL)) {
				outBag.put("MBRSHIP_FEE_AMOUNT", "52500");
			}
			else if (mbrClassCode.equals(KSPConstants.ARACI_KURULUS) && mbrTypeCode.equals(KSPConstants.BANKA)
					&& (member.getCustdClass().contains(KSPConstants.CUSTD_CLASS_GENEL_SAKLAMA)
							|| member.getCustdClass().contains(KSPConstants.CUSTD_CLASS_SINIRLI_SAKLAMA))
					&& mbrshipType.equals(KSPConstants.MBRSHIP_FEE_NORMAL)) {
				outBag.put("MBRSHIP_FEE_AMOUNT", "52500");
			}
			else if (mbrClassCode.equals(KSPConstants.ARACI_KURULUS) && mbrTypeCode.equals(KSPConstants.YMSK)
					&& (member.getCustdClass().contains(KSPConstants.CUSTD_CLASS_GENEL_SAKLAMA)
							|| member.getCustdClass().contains(KSPConstants.CUSTD_CLASS_SINIRLI_SAKLAMA))
					&& mbrshipType.equals(KSPConstants.MBRSHIP_FEE_NORMAL)) {
				outBag.put("MBRSHIP_FEE_AMOUNT", "52500");
			}
			else if (mbrClassCode.equals(KSPConstants.ARACI_KURULUS) && mbrTypeCode.equals(KSPConstants.KATILIM_BANKASI)
					&& (member.getCustdClass().contains(KSPConstants.CUSTD_CLASS_GENEL_SAKLAMA)
							|| member.getCustdClass().contains(KSPConstants.CUSTD_CLASS_SINIRLI_SAKLAMA))
					&& mbrshipType.equals(KSPConstants.MBRSHIP_FEE_NORMAL)) {
				outBag.put("MBRSHIP_FEE_AMOUNT", "52500");
			}
			else if (mbrClassCode.equals(KSPConstants.ARACI_KURULUS) && mbrTypeCode.equals(KSPConstants.VADELI_ISLEMLER_ARACILIK_SIRKETI)
					&& (member.getCustdClass().contains(KSPConstants.CUSTD_CLASS_GENEL_SAKLAMA)
							|| member.getCustdClass().contains(KSPConstants.CUSTD_CLASS_SINIRLI_SAKLAMA))
					&& mbrshipType.equals(KSPConstants.MBRSHIP_FEE_NORMAL)) {
				outBag.put("MBRSHIP_FEE_AMOUNT", "21000");
			}
			else if (mbrClassCode.equals(KSPConstants.ARACI_KURULUS) && mbrTypeCode.equals(KSPConstants.PORTFOY_YONETIM_SIRKETI)
					&& (member.getCustdClass().contains(KSPConstants.CUSTD_CLASS_GENEL_SAKLAMA)
							|| member.getCustdClass().contains(KSPConstants.CUSTD_CLASS_SINIRLI_SAKLAMA))
					&& mbrshipType.equals(KSPConstants.MBRSHIP_FEE_NORMAL)) {
				outBag.put("MBRSHIP_FEE_AMOUNT", "21000");
			}
			else if (mbrClassCode.equals(KSPConstants.IHRACCI) && mbrIssueClassSP.get("LIST", 0, "HISSE_SENEDI").toBoolean()
					&& mbrshipType.equals(KSPConstants.MBRSHIP_FEE_NORMAL)) {
				if (((paidCapital.divide(new BigDecimal(1000), 0, BigDecimal.ROUND_DOWN)).compareTo(new BigDecimal(2000)) < 0))
					outBag.put("MBRSHIP_FEE_AMOUNT", "2100");
				else if (((paidCapital.divide(new BigDecimal(1000), 0, BigDecimal.ROUND_DOWN)).compareTo(new BigDecimal(50000)) > 0))
					outBag.put("MBRSHIP_FEE_AMOUNT", "52500");
				else {
					mbrShipAmount = paidCapital.divide(BigDecimal.valueOf(1000), 3, BigDecimal.ROUND_DOWN)
							.multiply(BigDecimal.valueOf(1.05).setScale(2, BigDecimal.ROUND_DOWN));
					outBag.put("MBRSHIP_FEE_AMOUNT", (mbrShipAmount.toString()));
				}
			}
			else if (mbrClassCode.equals(KSPConstants.IHRACCI) && mbrIssueClassSP.get("LIST", 0, "HISSE_SENEDI").toBoolean()
					&& mbrshipType.equals(KSPConstants.MBRSHIP_FEE_GIP_SIP)) {
				if (((paidCapital.divide(new BigDecimal(10000), 0, BigDecimal.ROUND_DOWN)).compareTo(new BigDecimal(200)) < 0))
					outBag.put("MBRSHIP_FEE_AMOUNT", "210");
				else if (((paidCapital.divide(new BigDecimal(10000), 0, BigDecimal.ROUND_DOWN)).compareTo(new BigDecimal(5000)) > 0))
					outBag.put("MBRSHIP_FEE_AMOUNT", "5250");
				else {
					mbrShipAmount = paidCapital.divide(BigDecimal.valueOf(10000), 4, BigDecimal.ROUND_DOWN).multiply(BigDecimal.valueOf(1.05))
							.setScale(2, BigDecimal.ROUND_DOWN);
					outBag.put("MBRSHIP_FEE_AMOUNT", (mbrShipAmount.toString()));
				}
			}
			else if (mbrClassCode.equals(KSPConstants.IHRACCI) && mbrIssueClassSP.get("LIST", 0, "HISSE_SENEDI").toBoolean()
					&& mbrshipType.equals(KSPConstants.MBRSHIP_FEE_NORMAL)) {
				outBag.put("MBRSHIP_FEE_AMOUNT", "21000");
			}
			else if ((mbrClassCode.equals(KSPConstants.IHRACCI) && mbrshipType.equals(KSPConstants.MBRSHIP_FEE_NORMAL) && mbrTypeCode.equals(KSPConstants.PORTFOY_YONETIM_SIRKETI)
					&& (mbrIssueClassSP.get("LIST", 0, "YATIRIM_FONU").toBoolean() || mbrIssueClassSP.get("LIST", 0, "BYF").toBoolean()))) {
				outBag.put("MBRSHIP_FEE_AMOUNT", "10500");
			}
			else if ((mbrClassCode.equals(KSPConstants.IHRACCI) && mbrshipType.equals(KSPConstants.MBRSHIP_FEE_NORMAL)) &&
					(mbrIssueClassSP.get("LIST", 0, "YATIRIM_FONU").toBoolean() || mbrIssueClassSP.get("LIST", 0, "OSBA").toBoolean() ||
							mbrIssueClassSP.get("LIST", 0, "VDMK").toBoolean() ||
							mbrIssueClassSP.get("LIST", 0, "BYF").toBoolean() || mbrIssueClassSP.get("LIST", 0, "DIGER").toBoolean() ||
							mbrIssueClassSP.get("LIST", 0, "VARANT").toBoolean())) {
				outBag.put("MBRSHIP_FEE_AMOUNT", "21000");
			}

			else {
				outBag.put("MBRSHIP_FEE_AMOUNT", "0");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.TU20_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spIn = new SP();
		String type = inBag.get("PROCESS_TYPE").toString();
		String purpose = "";

		try {
			if (type.equals("SAVE")) {
				purpose = MemberConstants.MSG_PURPOSE_TU20_NEW_MBR_ENT_FEE_NOTIFS;
			}
			else if (type.equals("UPDATE")) {
				purpose = MemberConstants.MSG_PURPOSE_TU20_UPDATE_MBR_ENT_FEE_NOTIFS;
			}

			SP spMessage = createMessage(inBag, KSPConstants.UYE, purpose);

			spIn.putAll(spMessage);
			spIn.put("MBR_ID_OID", inBag.get("MBR_ID_OID").toString());
			spIn.put("MEMBERSHIP_TYPE", inBag.get("MEMBERSHIP_TYPE").toString());
			spIn.put("PAID_CAPITAL", inBag.get("PAID_CAPITAL").toString());
			spIn.put("MEMBERSHIP_FEE", inBag.get("MEMBERSHIP_FEE").toString());
			spIn.put("USERCODE_OID", inBag.get("USERCODE_OID").toString());
			if (inBag.existsBagKey("MBR_ENT_FEE_NOTIF_OID"))
				spIn.put("MBR_ENT_FEE_OID", inBag.get("MBR_ENT_FEE_NOTIF_OID").toString());

			SP mbrIssueClassSP = MemberUtil.getMbrIssueClass(inBag.get("MBR_ID_OID").toString());
			if (mbrIssueClassSP.get("LIST", 0, "HISSE_SENEDI").toBoolean())
				spIn.put("MBR_ISSUE_CLASS", "STOCK");
			else if (mbrIssueClassSP.get("LIST", 0, "YATIRIM_FONU").toBoolean())
				spIn.put("MBR_ISSUE_CLASS", "YF");
			else if (mbrIssueClassSP.get("LIST", 0, "OSBA").toBoolean())
				spIn.put("MBR_ISSUE_CLASS", "OSBA");
			else if (mbrIssueClassSP.get("LIST", 0, "VDMK").toBoolean())
				spIn.put("MBR_ISSUE_CLASS", "VDMK");
			else if (mbrIssueClassSP.get("LIST", 0, "BYF").toBoolean())
				spIn.put("MBR_ISSUE_CLASS", "BYF");
			else if (mbrIssueClassSP.get("LIST", 0, "VARANT").toBoolean())
				spIn.put("MBR_ISSUE_CLASS", KSPConstants.SECURITY_CLASS_CODE_VARANT);
			else if (mbrIssueClassSP.get("LIST", 0, "DIGER").toBoolean())
				spIn.put("MBR_ISSUE_CLASS", "OTHER");
			else if (mbrIssueClassSP.get("LIST", 0, "TEST").toBoolean())
				spIn.put("MBR_ISSUE_CLASS", "TEST");
			else if (mbrIssueClassSP.get("LIST", 0, "DIBS").toBoolean())
				spIn.put("MBR_ISSUE_CLASS", "DIBS");
			else if (mbrIssueClassSP.get("LIST", 0, "ELUS").toBoolean())
				spIn.put("MBR_ISSUE_CLASS", "ELUS");
			else if (mbrIssueClassSP.get("LIST", 0, "YYF").toBoolean())
				spIn.put("MBR_ISSUE_CLASS", "YYF");

			if (!"".equals(purpose)) {
				if (type.equals("SAVE")) {
					spIn.setServiceName(MksServiceEnum.TU20_NEW_ENT_FEE_NOTIFS);
				}
				else if (type.equals("UPDATE")) {
					spIn.setServiceName(MksServiceEnum.TU20_UPDATE_ENT_FEE_NOTIFS);
				}
				ServiceExecuter.execute(spIn);
			}

			createSuccessScreenMessage(outBag, spMessage.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.TU20_GET_MB_ENT_FEE_NOTIF_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_TU20_GET_MB_ENT_FEE_NOTIF_LIST)
 public static CSBag getMbrEntFeeNotifList(CSBag inBag) throws CSException, KSPException {

		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder strBuffer = new StringBuilder();
			strBuffer.append("select mbrEnt from MbrEntFeeNotif mbrEnt, Member mbr ");
			strBuffer.append("where mbr.objid=mbrEnt.mbrIdOid ");
			strBuffer.append("and mbr.mbrId =:mbrId ");
			Query<?> query = session.createQuery(strBuffer.toString());
			query.setParameter("mbrId", inBag.get("MBR_ID").toString());
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MbrEntFeeNotif mbrEnt = (MbrEntFeeNotif) list.get(i);
				outBag.put("OBJID", null != mbrEnt.getObjid() ? mbrEnt.getObjid() : "");
				outBag.put("MEMBERSHIP_TYPE", null != mbrEnt.getMembershipType() ? mbrEnt.getMembershipType() : "");
				outBag.put("PAID_CAPITAL", null != mbrEnt.getPaidCapital() ? mbrEnt.getPaidCapital().toString() : "");
				outBag.put("MEMBERSHIP_FEE", null != mbrEnt.getMembershipFee() ? mbrEnt.getMembershipFee().toString() : "");
				outBag.put("MBR_ID_OID", null != mbrEnt.getMbrIdOid() ? mbrEnt.getMbrIdOid() : "");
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
