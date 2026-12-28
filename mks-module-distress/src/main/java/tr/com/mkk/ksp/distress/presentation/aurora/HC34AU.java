package tr.com.mkk.ksp.distress.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.DormantAccount;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.orm.DistressOnlineConformity;

public class HC34AU extends AuroraScreenUI implements ErrorConstants {

	// MKK_HC34_LOAD_ONLINE_CONFORMITY_AC
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC34_LOAD_ONLINE_CONFORMITY_AC, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC34_LOAD_ONLINE_CONFORMITY_AC)
 public static CSBag loadOnlineConformityAC(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String dorAccOid = null;
		Query dorAccQuery = null;
		SP tempSp = null;
		String sicilNo = inBag.existsBagKey("SICIL_NO") ? inBag.get("SICIL_NO").toString() : "";
		String uyeKodu = inBag.existsBagKey("UYE_KODU") ? inBag.get("UYE_KODU").toString() : "";
		String hesapNo = inBag.existsBagKey("HESAP_NO") ? inBag.get("HESAP_NO").toString() : "";
		String opStat = inBag.existsBagKey("OP_STAT") ? inBag.get("OP_STAT").toString() : "";
		String islTarihi = inBag.existsBagKey("ISLEM_TARIHI") ? inBag.get("ISLEM_TARIHI").toString() : "";
		try {
			session = HibernateUtil.getSession();
			String sqlStr = "";
			sqlStr += "select doc from DistressOnlineConformity doc, AccsInMbr aim " +
					"where doc.recStat = 'A' " +
					"and aim.account.objid = doc.csdAccIdOid ";
			if (!opStat.equals(""))
				sqlStr += "and doc.opStat = :opStat ";
			String mbrIdOid = "", registryNoOid = "";
			if (!uyeKodu.equals("")) {
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				temp.put("MEMBER_ID", uyeKodu);
				temp = ServiceExecuter.execute(temp);
				if (temp.existsKey("MBR_OID"))
					mbrIdOid = temp.getAsString("MBR_OID");
				else
					throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { uyeKodu });
			}
			if (!hesapNo.equals(""))
				sqlStr += "and aim.mbrAccNo like :mbrAccNo ";
			if (!sicilNo.equals("")) {
				SP tmp = new SP();
				tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
				tmp.put("CRI_REG_NO", sicilNo);
				tmp.put("INV_STAT", "ALL");
				tmp = ServiceExecuter.execute(tmp);
				if (tmp.existsKey("INV_OID"))
					registryNoOid = tmp.getAsString("INV_OID");
				else
					throw new KSPException(ErrorConstants.Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır.");
			}
			if (!mbrIdOid.equals(""))
				sqlStr += "and doc.mbrIdOid = :mbrIdOid ";
			if (!registryNoOid.equals(""))
				sqlStr += "and doc.invRegNoOid = :registryNoOid ";
			if (!islTarihi.equals(""))
				sqlStr += "and trunc(doc.recDate) = to_date(:recDate, 'YYYYMMDD') ";

			Query<?> query = session.createQuery(sqlStr);
			if (!opStat.equals(""))
				query.setParameter("opStat", opStat);
			if (!mbrIdOid.equals(""))
				query.setParameter("mbrIdOid", mbrIdOid);
			if (!hesapNo.equals(""))
				query.setParameter("mbrAccNo", hesapNo + "%");
			if (!registryNoOid.equals(""))
				query.setParameter("registryNoOid", registryNoOid);
			if (!islTarihi.equals(""))
				query.setParameter("recDate", islTarihi);
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				DistressOnlineConformity doc = (DistressOnlineConformity) list.get(i);

				dorAccOid = doc.getDorAccOid();

				dorAccQuery = session.createQuery("select dorAcc from DormantAccount dorAcc where dorAcc.objid=:objid");
				dorAccQuery.setParameter("objid", dorAccOid);
				String dorUsercodeOid = (session.get(Message.class, ((DormantAccount) dorAccQuery.list().get(0)).getMsgIdOid())).getSdrUsercodeOid();

				if (!StringUtils.isEmpty(dorUsercodeOid)) {
					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
					tempSp.put("USER_OID", dorUsercodeOid);
					tempSp = ServiceExecuter.execute(tempSp);
					outBag.put("TABLE", i, "HRK_KULLANICI", tempSp.getAsString("USERCODE"));
				}

				if (doc.getMbrIdOid() != null) {
					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					tempSp.put("OID", doc.getMbrIdOid());
					tempSp = ServiceExecuter.execute(tempSp);
					outBag.put("TABLE", i, "UYE_KODU", tempSp.getAsString("MBR_ID"));
				}
				if (doc.getCsdAccIdOid() != null) {
					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					tempSp.put("OID", doc.getCsdAccIdOid());
					tempSp = ServiceExecuter.execute(tempSp);
					if (tempSp.existsKey("ACC_NO"))
						outBag.put("TABLE", i, "HESAP_NO", tempSp.getAsString("ACC_NO"));
					else
						outBag.put("TABLE", i, "HESAP_NO", "");
				}
				if (doc.getInvRegNoOid() != null) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
					temp.put("OID", doc.getInvRegNoOid());
					temp.put("INV_STAT", "ALL");
					temp = ServiceExecuter.execute(temp);
					outBag.put("TABLE", i, "SICIL_NO", temp.getAsString("REG_NO"));
					String yatirimci = "";
					if (temp.existsAndNotBlank("FIRST_NAME"))
						yatirimci = temp.getAsString("FIRST_NAME") + " " + temp.getAsString("LAST_NAME");
					else
						yatirimci = temp.getAsString("TITLE");
					outBag.put("TABLE", i, "YATIRIMCI", yatirimci);
				}
				outBag.put("TABLE", i, "BILDIREN_KURUM", doc.getExecutiveOffice());
				outBag.put("TABLE", i, "DOSYA_NO", doc.getFileNo());
				outBag.put("TABLE", i, "HACIZ_NEDENI", doc.getReason());
				outBag.put("TABLE", i, "ALACAK_TUTARI", doc.getCreditAmount().toString());
				outBag.put("TABLE", i, "OBJID", doc.getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	// MKK_HC34_PROCESS_ONLINE_CONFORMITY_AC
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC34_PROCESS_ONLINE_CONFORMITY_AC)
 public static CSBag processOnlineConformityAC(CSBag inbag) throws CSException {
		CSBag outbag = new CSBag();
		String processType = inbag.get("PROCESS_TYPE").toString();
		String purpose = "";
		if (processType.equals("APPROVE"))
			purpose = DistressConstants.HC34_APP_PURPOSE;
		else if (processType.equals("CANCEL"))
			purpose = DistressConstants.HC34_CAN_PURPOSE;
		try {
			SP temp = createMessage(inbag, KSPConstants.HACIZ_ISLEMLERI, purpose);

			if (processType.equals("APPROVE")) {
				boolean sel = false;
				for (int i = 0; i < inbag.getSize("INPUT_TABLE"); i++) {
					if (inbag.get("INPUT_TABLE", i, "SELECTION").toString().equals("1")) {
						sel = true;
						temp.setServiceName(MksServiceEnum.DISTRESS_ONLINE_CONFORMITY_APPROVE_HC34);
						temp.put("OBJID", inbag.get("INPUT_TABLE", i, "OBJID").toString());
						ServiceExecuter.execute(temp);
					}
				}
				if (!sel) {
					outbag.put("CORE_MESSAGE", "Mesajınız " + temp.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir." + "\n"
							+ "UYARI:" + "\n" + "Mutabakat Onay işlevi için en az bir veri seçilmelidir.");
					outbag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
				}
				else {
					outbag.put("CORE_MESSAGE", "Mesajınız " + temp.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
					outbag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
				}
			}
			else if (processType.equals("CANCEL")) {
				boolean sel = false;
				for (int i = 0; i < inbag.getSize("INPUT_TABLE"); i++) {
					if (inbag.get("INPUT_TABLE", i, "SELECTION").toString().equals("1")) {
						sel = true;
						temp.setServiceName(MksServiceEnum.DISTRESS_ONLINE_CONFORMITY_CANCEL_HC34);
						temp.put("OBJID", inbag.get("INPUT_TABLE", i, "OBJID").toString());
						ServiceExecuter.execute(temp);
					}
				}
				if (!sel)
					createSuccessScreenMessage(outbag, temp.getAsString("MESSAGE_ID"), "Mesajınız " + temp.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir." + "\n"
							+ "UYARI:" + "\n" + "Mutabakat İptal işlevi için en az bir veri seçilmelidir.");
				else
					createSuccessScreenMessage(outbag, temp.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outbag;
	}
}