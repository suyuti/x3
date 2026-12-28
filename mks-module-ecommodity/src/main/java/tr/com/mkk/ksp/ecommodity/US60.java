/**
 * 
 */
package tr.com.mkk.ksp.ecommodity;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author ecirpan
 *
 */
@Component(name = MksComponent.Ecommodity)
public class US60 implements KSPConstants, USConstants {

	@MksService(serviceName = MksServiceEnum.US60_ELUS_PROCESS)
	public SP process(SP spIn) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			String[] instStats = { "OK", "IT", "IK" };
			MkkLogger.log(MkkLevel.INFO, "US60 Batch baslatildi");

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select  mem.mbrId, ece.orderSeqNo, accin.mbrAccNo, ece.commercialExchangeName, memrec.mbrId, accinrec.mbrAccNo, ");
			queryBuilder.append("         ece.settlementDate, inst.vlEndTime, im.isin.isin, sad.addDefCode, inst.amount ");
			queryBuilder.append("  from   Instruction inst,ECExchangeContract ece, InstructionCode instcode, Member mem, ");
			queryBuilder.append("         AccsInMbr accin,Member memrec,AccsInMbr accinrec,IsinsMic im, SecAdditionalDef sad ");
			queryBuilder.append(" where   inst.instStat not in (:instStat) and inst.instCodeOid = instcode.objid and instcode.instCode = :instCode ");
			queryBuilder.append("   and   inst.vlStartDate<to_date(:todayStart, 'yyyymmdd') and inst.vlEndDate>=to_date(:todayEnd, 'yyyymmdd') and ece.sdrMbrIdOid = mem.objid  ");
			queryBuilder.append("   and   accin.account = ece.sdrCsdAccIdOid and ece.instOid = inst.objid and memrec.objid=ece.rcvMbrIdOid and ece.rcvCsdAccIdOid = accinrec.account ");
			queryBuilder.append("   and   inst.isinsMicOid = im.objid and sad.objid = inst.addDefCodeOid ");

			@SuppressWarnings("unchecked")
			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			query.setParameterList("instStat", instStats);
			query.setParameter("todayStart", new MKKDateTime(true).toString());
			query.setParameter("todayEnd", new MKKDateTime(true).toString());
			query.setParameter("instCode", ELUS_TICARET_BORSASI_BLOKAJ_TALIMATI);

			List<Object[]> list = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());
			Object[] obj;

			if (list.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, "US60 Kriterlerde data yok");
			}
			else {
				for (int i = 0; i < list.size(); i++) {
					obj = list.get(i);

					spIn.put(MBR_ID, obj[0].toString());
					spIn.put(TB_ORDER_SEQ, obj[1].toString());
					spIn.put(ACC_NO, obj[2].toString());
					spIn.put(TB_NAME, obj[3].toString());
					spIn.put(RCV_MBR_ID, obj[4].toString());
					spIn.put(RCV_ACC_NO, obj[5].toString());
					spIn.put(SETTLEMENT_DATE, obj[6].toString());
					spIn.put(VL_END_TIME, obj[7].toString());
					spIn.put(ISIN, obj[8].toString());
					spIn.put(ADD_DEF_CODE, obj[9].toString());
					spIn.put(SATIS_MIKTARI, BigDecimal.valueOf(Double.valueOf(obj[10].toString())));

					USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);
				}
			}
			MkkLogger.log(MkkLevel.INFO, "US60 Batch bitti");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

}
