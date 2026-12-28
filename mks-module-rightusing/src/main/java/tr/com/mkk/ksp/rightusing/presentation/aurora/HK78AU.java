package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;

public class HK78AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK78_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK78_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {

			StringBuilder errMsg = new StringBuilder();
			String opType = inBag.get("OP_TYPE").toString();
			String purpose = "";
			if (StringUtils.equals(RightUsingConstants.OP_TYPE_APPROVE, opType))
				purpose = RightUsingConstants.PURPOSE_HK78_APPROVE_JOINT_INFO;
			else if (StringUtils.equals(RightUsingConstants.OP_TYPE_CANCEL, opType))
				purpose = RightUsingConstants.PURPOSE_HK78_CANCEL_JOINT_INFO;
			else if (StringUtils.equals(RightUsingConstants.OP_TYPE_DELETE, opType))
				purpose = RightUsingConstants.PURPOSE_HK78_DELETE_JOINT_INFO;

			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

			SP spin = new SP();
			spin.putAll(spOut);
			spin.setServiceName(MksServiceEnum.HK78_APP_CAN_DEL_JOINT_INFO);
			boolean islemVarmi = false;
			boolean errorExists = false;

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "SELECTED").toInteger() == 1) {
					String objid = inBag.get("TABLE", i, "OBJID").toString();
					if (objid.equals("")) {
						continue;
					}
					islemVarmi = true;
					spin.put("OBJID", objid);
					spin.put("OP_TYPE", opType);
					spin.put("ACC_NO", inBag.get("TABLE", i, "ACC_NO").toString());
					spin.put("ADD_DEF_CODE", inBag.get("TABLE", i, "ADD_DEF_CODE").toString());
					spin.put("MBR_ID", inBag.get("TABLE", i, "MBR_ID").toString());
					spin.put("REF_NO", inBag.get("TABLE", i, "REF_NO").toString());
					spin.put("ORDER_INDEX", i + 1);
					try {
						ServiceExecuter.executeInNewTx(spin);
						errMsg.append(i + 1 + ". kayıt başarıyla işlenmiştir." + "\n");
					}
					catch (KSPException e) {
						errMsg.append(i + 1 + ". kayıt hata aldı. Hata: " + e.getMessage() + "\n");
						errorExists = true;
					}
				}
			}
			if (!islemVarmi) {
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz!");
			}
			if (errorExists) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}
			if (!errorExists && islemVarmi) {
				createScreenMessage(outBag, "İşlem başarılı bir şekilde gerçekleşmiştir.");
			}
		}
		catch (KSPException kspe) {
			ExceptionHandler.throwCSException(kspe);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK78_LIST_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK78_LIST_ENTRIES)
 public static CSBag listJointInfoEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String refNo = inBag.get("REF_NO").toString();
			String opStat = inBag.get("OP_STAT").toString();
			String mbrId = inBag.get("MBR_ID").toString();
			String mbrClass = inBag.get("MBR_CLASS").toString();

			if (!StringUtils.equals(KSPConstants.ARACI_KURULUS, mbrClass)) {
				session = HibernateUtil.getSession();
				StringBuilder strBuf = new StringBuilder();
				strBuf.append("select jointInfo.ruInfo.refNo, im.isin.isin, mem.mbrId, jointInfo.accIdOid, ");
				strBuf.append("subAcc.subAccDesc, jointInfo.addDefCodeOid, jointInfo.opStat, jointInfo.objid  ");
				strBuf.append("from RuJointInfo jointInfo, IsinsMic im, SubAccount subAcc,Member mem  ");
				strBuf.append("where jointInfo.subAccOid = subAcc.objid ");
				strBuf.append("and jointInfo.ruInfo.isinMicOid = im.objid ");
				strBuf.append("and jointInfo.mbrIdOid = mem.objid ");
				if (StringUtils.isNotBlank(refNo))
					strBuf.append("and jointInfo.ruInfo.refNo =:refNo ");
				if (StringUtils.isNotBlank(opStat))
					strBuf.append("and jointInfo.opStat =:opStat ");
				if (StringUtils.equals(KSPConstants.IHRACCI, mbrClass))
					strBuf.append("and jointInfo.ruInfo.mbrIdOid =:mbrIdOid ");

				Query<?> query = session.createQuery(strBuf.toString());

				if (StringUtils.isNotBlank(refNo))
					query.setParameter("refNo", refNo);
				if (StringUtils.isNotBlank(opStat))
					query.setParameter("opStat", opStat);
				if (StringUtils.equals(KSPConstants.IHRACCI, mbrClass)) {

					String memberId = null;
					SP memberIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
					if (memberIdSP.existsKey("MBR_OID"))
						memberId = memberIdSP.getAsString("MBR_OID");
					query.setParameter("mbrIdOid", memberId);
				}
				List list = query.list();
				Object[] obj = null;
				for (int i = 0; i < list.size(); i++) {
					obj = (Object[]) list.get(i);
					outBag.put("TABLE", i, "REF_NO", obj[0].toString());
					outBag.put("TABLE", i, "ISIN", obj[1].toString());
					outBag.put("TABLE", i, "MBR_ID", obj[2].toString());
					if (null != obj[3])
						outBag.put("TABLE", i, "ACC_NO", RightUsingUtil.getAccountNoFromOid(obj[3].toString()));
					else
						outBag.put("TABLE", i, "ACC_NO", "");
					outBag.put("TABLE", i, "SUB_ACC_CODE", obj[4].toString());
					if (null != obj[5])
						outBag.put("TABLE", i, "ADD_DEF_CODE", RightUsingUtil.getAddDefCode(obj[5].toString()));
					else
						outBag.put("TABLE", i, "ADD_DEF_CODE", "");
					outBag.put("TABLE", i, "OP_STAT", obj[6].toString());
					outBag.put("TABLE", i, "OBJID", obj[7].toString());
				}
			}
		}
		catch (KSPException kspe) {
			ExceptionHandler.throwCSException(kspe);
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}
}
