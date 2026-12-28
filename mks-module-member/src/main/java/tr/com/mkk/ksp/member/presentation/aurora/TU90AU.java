package tr.com.mkk.ksp.member.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.orm.MbrCodeUpdate;

/**
 * @author merden
 *
 */

public class TU90AU extends AuroraScreenUI {
	/**
	 * MKK_MEMBER_UPDATE_LIST
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEMBER_UPDATE_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEMBER_UPDATE_LIST)
 public static CSBag memberUpdateList(CSBag inbag) throws CSException {
		Session session = null;
		CSBag bagout = new CSBag();

		try {
			session = HibernateUtil.getSession();
			String opStat = "";
			StringBuilder queryStr = new StringBuilder();
			queryStr.append("from MbrCodeUpdate mcu ");

			if (!StringUtils.isEmpty(inbag.get("OP_STAT").toString())) {
				opStat = inbag.get("OP_STAT").toString();
				queryStr.append("where mcu.opStat = :opStat ");
			}

			queryStr.append(" order by mcu.oldMbrId, mcu.newMbrId, mcu.updateDate ");

			Query<?> query = session.createQuery(queryStr.toString());

			if (!StringUtils.isEmpty(opStat)) {
				query.setParameter("opStat", opStat);
			}

			List resultList = query.list();

			for (int i = 0; i < resultList.size(); i++) {
				MbrCodeUpdate mcu = (MbrCodeUpdate) resultList.get(i);
				bagout.put("TABLE", i, "OBJID", mcu.getObjid());
				bagout.put("TABLE", i, "OLD_MBR_ID", mcu.getOldMbrId());
				bagout.put("TABLE", i, "NEW_MBR_ID", mcu.getNewMbrId());
				bagout.put("TABLE", i, "TRADE_REG_DATE", MKKDateTimeUtil.formatAsMKKDate(mcu.getTradeRegDate()));
				bagout.put("TABLE", i, "UPDATE_DATE", MKKDateTimeUtil.formatAsMKKDate(mcu.getUpdateDate()));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return bagout;
	}

	/**
	 * MEMBER_UPDATE_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MEMBER_UPDATE_PROCESS)
 public static CSBag memberUpdateProcess(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String purpose = inbag.get("PURPOSE").toString();

			SP spout = createMessage(inbag, KSPConstants.UYE, purpose);
			spout.setServiceName(MksServiceEnum.MEMBER_UPDATE_PROCESS);

			SPUtil.copyCSBagIntoSP(inbag, spout);

			if (purpose.equals(MemberConstants.PURPOSE_TU90_NEW)) {
				ServiceExecuter.execute(spout);
			}
			else if (purpose.equals(MemberConstants.PURPOSE_TU90_DELETE)) {
				spout.removeAll("TABLE");
				int delIndex = 0;
				for (int i = 0; i < inbag.getSize("TABLE"); ++i) {
					if (inbag.get("TABLE", i, "SELECTED").toString().equals("1")) {
						delIndex++;
						if (StringUtils.isNotEmpty(inbag.get("TABLE", i, "OBJID").toString())) {
							spout.put("OBJID", inbag.get("TABLE", i, "OBJID").toString());
							spout.put("OLD_MBR_ID", inbag.get("TABLE", i, "OLD_MBR_ID").toString());
							ServiceExecuter.execute(spout);
						}
					}
				}
				if (delIndex == 0)
					ExceptionHandler.throwCSException("Lütfen silmek için tablodan kayıt seçiniz!");
			}

			else if (purpose.equals(MemberConstants.PURPOSE_TU92_CONFIRM) || purpose.equals(MemberConstants.PURPOSE_TU92_CANCEL)) {
				int index = 0;
				spout.removeAll("TABLE");
				for (int i = 0; i < inbag.getSize("TABLE"); ++i) {
					if (inbag.get("TABLE", i, "SELECTED").toString().equals("1")) {
						index++;
						if (StringUtils.isNotEmpty(inbag.get("TABLE", i, "OBJID").toString())) {
							spout.put("OBJID", inbag.get("TABLE", i, "OBJID").toString());
							spout.put("TRADE_REG_DATE", inbag.get("TABLE", i, "TRADE_REG_DATE").toString());
							spout.put("NEW_MBR_ID", inbag.get("TABLE", i, "NEW_MBR_ID").toString());
							spout.put("UPDATE_DATE", inbag.get("TABLE", i, "UPDATE_DATE").toString());
							spout.put("OLD_MBR_ID", inbag.get("TABLE", i, "OLD_MBR_ID").toString());
							ServiceExecuter.execute(spout);
						}
					}
				}
				if (index == 0)
					ExceptionHandler.throwCSException("Lütfen işlem için tablodan kayıt seçiniz!");
			}

			createSuccessScreenMessage(outBag, spout.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
