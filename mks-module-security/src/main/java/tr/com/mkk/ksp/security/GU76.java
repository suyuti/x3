/*
 * Created on 18.May.2012
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.security;

import static tr.com.mkk.ksp.common.intface.KSPConstants.ARACI_KURULUS_BIRLESIM_TALIMATI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.HALKA_ARZ_BONUS_TALIMATI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.JOB_QUERY_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.STATUS_ACTIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;
import com.hazelcast.internal.util.CollectionUtil;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.security.orm.InstComparision;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
/**
 * @author hisik
 * 
 *         Window - Preferences - Java - Code Style - Code Templates
 */
@Component(name = MksComponent.Security)
public class GU76  {

	/*
	 * Gerçekleşen talimat kayıtları için talimatın çalıştığına dair rapor alınabilmesi ilgili kayıtları inst_comparisions tablosuna yazar. INSTRUCTION_STATUS_OK_RECORDS
	 */

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_STATUS_OK_RECORDS)
	public SP process(SP spIn) throws KSPException {
		int orderSum = 0;

		try {
			Session session = HibernateUtil.getSession();

			Query<Instruction> query = session.createQuery("select ins from Instruction ins, InstructionCode ic where "
					+ " ins.vlEndDate = :yesterday and "
					+ " ins.instCodeOid = ic.objid and "
					+ " ins.recordStatus = 'A' and "
					+ " ic.recordStatus = 'A' and "
					+ " ic.instCode in (:akbir, :bonus)");

			query.setParameter("akbir", ARACI_KURULUS_BIRLESIM_TALIMATI);
			query.setParameter("bonus", HALKA_ARZ_BONUS_TALIMATI);
			query.setParameter("yesterday", MKKDateTimeUtil.addDays(-1).getTime());
			List<Instruction> instructions = query.list();
			
			if (CollectionUtil.isEmpty(instructions))
				MkkLogger.log(MkkLevel.INFO, new MKKDateTime(true).toDateString() + " tarihine ait akbir, bonus talimat kaydı bulunamadı.");
			
			for(Instruction instruction : instructions) {
				orderSum++;
				InstComparision ic = new InstComparision();

				ic.setOpDate(new MKKDateTime().getDateTime());
				ic.setModulName("GU76");
				ic.setOpDetail("Gerçekleşen Talimat Kayıtları");
				ic.setMessageOid(instruction.getMsgIdOid()); 
				ic.setMsgSeqNo(instruction.getMsgSeqNo()); 
				ic.setSdrMbrIdOid(instruction.getMemberByFromMbrIdOid()); 
				ic.setSdrAccIdOid(instruction.getAccountByFromCsdAccIdOid());
				ic.setSdrSubAccCodeOid(instruction.getSubAccountByFromSubAccCodeOid());
				ic.setRcvMbrIdOid(instruction.getMemberByToMbrIdOid());
				ic.setRcvAccIdOid(instruction.getAccountByToCsdAccIdOid());
				ic.setRcvSubAccCodeOid(instruction.getSubAccountByToSubAccCodeOid());
				ic.setIsinMicOid(instruction.getIsinsMicOid());
				ic.setAddDefCodeOid(instruction.getAddDefCodeOid());
				ic.setAmount(instruction.getAmount());
				ic.setExplanation((session.get(InstructionCode.class, instruction.getInstCodeOid())).getInstCode() + " talimatı gerçekleşmiştir.");
				ic.setRecordStatus(STATUS_ACTIVE);
				ic.setBatchMessageOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));
				
				EntityUtil.saveOrUpdateEntity(ic);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(JOB_QUERY_SIZE, orderSum);
		}

		return spIn;
	}
}