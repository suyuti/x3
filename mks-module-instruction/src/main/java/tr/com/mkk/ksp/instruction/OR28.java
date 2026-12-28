/*
 * Created on 19.Ara.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DETAILS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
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
import tr.com.mkk.ksp.instruction.internal.BalanceUtil;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;
import tr.com.mkk.ksp.instruction.orm.Instruction;

/**
 * @author abaser Creation Date: 19.Ara.2005 / 13:29:47
 */
@Component(name = MksComponent.Instruction)
public class OR28 {

	/**
	 * Her Bir Order İçin Gerekli İşlemlerin Yapılması İçin Yazılmış Bir Servistir.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_CHANGE_PRIORITY)
	public SP processOrderChangePriority(SP spin) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();

			// Order Related Information
			String priority = spin.getAsString(PARAM_KEY_MKK_INST_PRIORITY);
			// String statue = spin.getAsString("MKK_INST_STATUE");
			
			Query<Instruction> instructionQuery = session.createQuery(" Select inst from Instruction inst where inst.instId = :instId and inst.instSeqNo = :seqNo ");

			instructionQuery.setParameter("instId", Long.parseLong(spin.getAsString(PARAM_KEY_MKK_INST_ID)));
			instructionQuery.setParameter("seqNo" , Long.parseLong(spin.getAsString(PARAM_KEY_MKK_INST_SEQ_NO)));

			List<Instruction> instructionList = instructionQuery.list();
			
			Instruction instruction = null;
			
			if (!instructionList.isEmpty()) 
				instruction = instructionList.get(0);
			else 
				throw new KSPException(ErrorConstants.TM260_errorCode, "Böyle Bir Talimat Kaydı Yoktur.İşlem Başarısız");
			
			// Instruction Information
			String fromAccountOid     = instruction.getAccountByFromCsdAccIdOid();
			String fromSubOid         = instruction.getSubAccountByFromSubAccCodeOid();
			String secAddDefOid       = instruction.getAddDefCodeOid();
			String isinMicOid         = instruction.getIsinsMicOid();
			String instStat           = instruction.getInstStat();
			MKKDateTime instVlEndDate = new MKKDateTime(instruction.getVlEndDate());
			MKKDateTime instVlEndTime = new MKKDateTime(instruction.getVlEndTime());
			MKKDateTime today         = new MKKDateTime(true);
			MKKDateTime now           = new MKKDateTime(false);
			String instCodeOid        = instruction.getInstCodeOid();

			// Öncelik değerinin 11-99 arasında girişine izin verilmesi lazım
			if (priority.equals("") || Integer.parseInt(priority) < 11 || Integer.parseInt(priority) > 99) 
				throw new KSPException(ErrorConstants.TM460_errorCode, "Parçaların Öncelikleri 10 ile 99 Arasında Olmalıdır.");
			

			// Değiştirilecek Talimatın Durumu BK Olmalıdır.
			if (!instStat.equals(KSPConstants.BEKLEYEN) && !instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)
			        && !instStat.equals(KSPConstants.ON_GIRIS) && !instStat.equals(KSPConstants.BAKIYE_HAZIR)
			        && !instStat.equals(KSPConstants.TALIMAT_BLOKE) && !instStat.equals(KSPConstants.ANLIK)) 
				throw new KSPException(ErrorConstants.TM458_errorCode, "Önceliği değiştirilecek  talimatın Durum Kodu  BB,BK,GO,BH,TB,AN olmalıdır.");
			

			if (MKKDateTimeUtil.isBeforeDate(instVlEndDate, today) || (MKKDateTimeUtil.isEqualsDate(instVlEndDate, today) && MKKDateTimeUtil.isBeforeTime(instVlEndTime, now)))
				throw new KSPException(ErrorConstants.T082_errorCode, "Önceliği değiştirilecek talimatın Bitiş Tarihi>=Güncel Tarih olmalıdır.");

			String instCode = null;

			SP temSp = new SP();
			temSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			temSp.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
			
			temSp = ServiceExecuter.execute(temSp);
			
			instCode = temSp.getAsString(PARAM_KEY_INST_CODE);

			if (StringUtils.equals(KSPConstants.BRUT_ARACI_KURUM_TAKASBANK_BORCLU, instCode)
					|| StringUtils.equals(KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI, instCode)
					|| StringUtils.equals(KSPConstants.MAHSUP_AKTARIM_TALIMATI, instCode)
					|| StringUtils.equals(KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI, instCode)
					|| StringUtils.equals(KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI, instCode)) 
				throw new KSPException(ErrorConstants.TM845_errorCode, "TBBRK, MHBHR, MHAKT,HTEMA ve BTEMA talimat kodları için öncelik değiştirme işlemi yapılamaz.");
			

			if (instruction.getInstStat().equals(KSPConstants.BAKIYE_BEKLEYEN)) {
				instruction.setInstStatWithLog(spin.getAsString(PARAM_KEY_MESSAGE_OID), KSPConstants.BAKIYE_HAZIR);
				instruction.setProcessPackageOid(null);
			}

			instruction.setPriority(new BigDecimal(priority));
			// instruction.setInstStat(statue);
			
			EntityUtil.saveOrUpdateEntity(instruction);
			
			session.flush();

			// Hesap Üzerinde Bakiye Bekleyen Talimat Var mı Kontrol Et ve
			// Bakiye Bekleyen talimatları Bakiye Hazıra çevir.
			List<Instruction> controlBalancePendingList = BalanceUtil.controlBalancePending(fromAccountOid, fromSubOid, isinMicOid, secAddDefOid, new MKKDateTime(false).toTimeString(), null, null);

			if (!controlBalancePendingList.isEmpty()) {
				for (Instruction pendingInstruction : controlBalancePendingList) {

					if (!pendingInstruction.getObjid().equals(instruction.getObjid())) {
						
						InstructionUtil.createInstructionLog(pendingInstruction.getObjid(), spin.getAsString(PARAM_KEY_MESSAGE_OID), pendingInstruction.getInstStat(), KSPConstants.BAKIYE_HAZIR);
						
						pendingInstruction.setInstStat(KSPConstants.BAKIYE_HAZIR);
						pendingInstruction.setProcessPackageOid(null);

						EntityUtil.saveOrUpdateEntity(pendingInstruction);
					}
				}
			}

			session.flush();

			SP spNotification = new SP();
			spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spNotification.putAll(spin);
			spNotification.put(PARAM_KEY_ORDER_INDEX,    "1");
			spNotification.put(PARAM_KEY_ERROR_CODE,     ErrorConstants._0000_errorCode);
			spNotification.put(PARAM_KEY_ERROR_DETAILS,  "Başarılı");

			ServiceExecuter.execute(spNotification);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	/**
	 * Her Bir Order İçin Gerekli İşlemlerin Yapılması İçin Yazılmış Bir Servistir. EKRANDAKİ DURUM GÜNCELLEME BUTONU İÇİN YAZILMIŞ BİR SERVISTİR
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_CHANGE_STATE)
	public SP processOrderChangeState(SP spin) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String statue = spin.getAsString("MKK_INST_STATUE");
			
			Query<Instruction> instructionQuery = session.createQuery(" Select inst from Instruction inst where inst.instId = :instId and inst.instSeqNo = :instSeqNo ");
			instructionQuery.setParameter("instId",     Long.parseLong(spin.getAsString(PARAM_KEY_MKK_INST_ID)));
			instructionQuery.setParameter("instSeqNo",  Long.parseLong(spin.getAsString(PARAM_KEY_MKK_INST_SEQ_NO)));

			List<Instruction> instructionList = instructionQuery.list();
			
			Instruction instruction = null;
			 
			if (!instructionList.isEmpty()) 
				instruction =  instructionList.get(0);
			else 
				throw new KSPException(ErrorConstants.TM260_errorCode, "Böyle Bir Talimat Kaydı Yoktur.İşlem Başarısız");
			
			// Instruction Information
			String fromAccountOid = instruction.getAccountByFromCsdAccIdOid();
			String fromSubOid     = instruction.getSubAccountByFromSubAccCodeOid();
			String secAddDefOid   = instruction.getAddDefCodeOid();
			String isinMicOid     = instruction.getIsinsMicOid();
			String instStat       = instruction.getInstStat();
			String instCodeOid    = instruction.getInstCodeOid();

			// Değiştirilecek Talimatın Durumu BK Olmalıdır.
			if (!instStat.equals(KSPConstants.BEKLEYEN) && !instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)
			      && !instStat.equals(KSPConstants.ON_GIRIS) && !instStat.equals(KSPConstants.BAKIYE_HAZIR)
			      && !instStat.equals(KSPConstants.TALIMAT_BLOKE) && !instStat.equals(KSPConstants.ANLIK)) {
				throw new KSPException(ErrorConstants.TM458_errorCode, "Önceliği değiştirilecek  talimatın Durum Kodu  BB,BK,GO,BH,TB,AN olmalıdır.");
			}

			String instCode = null;

			SP temSp = new SP();
			temSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			temSp.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
			
			temSp = ServiceExecuter.execute(temSp);
			
			instCode = temSp.getAsString(PARAM_KEY_INST_CODE);

			if (StringUtils.equals(KSPConstants.BRUT_ARACI_KURUM_TAKASBANK_BORCLU, instCode)
					|| StringUtils.equals(KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI, instCode)
					|| StringUtils.equals(KSPConstants.MAHSUP_AKTARIM_TALIMATI, instCode)
					|| StringUtils.equals(KSPConstants.AK_TEMHES_TEMERRUT_ALACAGI, instCode)
					|| StringUtils.equals(KSPConstants.AK_TEMHES_BRUT_TEMERRUT_ALACAGI, instCode)) {
				throw new KSPException(ErrorConstants.TM845_errorCode, "TBBRK, MHBHR, MHAKT,HTEMA ve BTEMA talimat kodları için öncelik değiştirme işlemi yapılamaz.");
			}

			if (instruction.getInstStat().equals(KSPConstants.BAKIYE_BEKLEYEN)) {
				InstructionUtil.createInstructionLog(instruction.getObjid(), spin.getAsString(PARAM_KEY_MESSAGE_OID), instruction.getInstStat(), KSPConstants.BAKIYE_HAZIR);
				
				instruction.setInstStat(KSPConstants.BAKIYE_HAZIR);
				instruction.setProcessPackageOid(null);
			}

			instruction.setInstStat(statue);
			
			EntityUtil.saveOrUpdateEntity(instruction);
			
			session.flush();


			// Hesap Üzerinde Bakiye Bekleyen Talimat Var mı Kontrol Et ve
			// Bakiye Bekleyen talimatları Bakiye Hazıra çevir.
			List<Instruction> instructionsList = BalanceUtil.controlBalancePending(fromAccountOid, fromSubOid, isinMicOid, secAddDefOid, new MKKDateTime(false).toTimeString(), null, null);

			if (!instructionsList.isEmpty()) {
				for (Instruction pendingInstruction: instructionsList) {
					if (!pendingInstruction.getObjid().equals(instruction.getObjid())) {
						InstructionUtil.createInstructionLog(instruction.getObjid(), spin.getAsString(PARAM_KEY_MESSAGE_OID), instruction.getInstStat(), KSPConstants.BAKIYE_HAZIR);
						
						instruction.setInstStat(KSPConstants.BAKIYE_HAZIR);
						pendingInstruction.setProcessPackageOid(null);

						EntityUtil.saveOrUpdateEntity(pendingInstruction);
					}
				}
			}

			session.flush();

			SP spNotification = new SP();
			spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spNotification.putAll(spin);
			spNotification.put(PARAM_KEY_ORDER_INDEX,   "1");
			spNotification.put(PARAM_KEY_ERROR_CODE,    ErrorConstants._0000_errorCode);
			spNotification.put(PARAM_KEY_ERROR_DETAILS, "Başarılı");

			ServiceExecuter.execute(spNotification);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_CHANGE_PIECED_STATE)
	public SP changePiecedState(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String instOid = spin.getAsString(PARAM_KEY_MKK_INST_OID);
			String piecedState = spin.getAsString(PARAM_KEY_MKK_INST_PIECED_STATE);
			
			Instruction instruction = session.get(Instruction.class, instOid);
			if(instruction == null)
				throw new KSPException(ErrorConstants.TM260_errorCode, "Böyle Bir Talimat Kaydı Yoktur. İşlem Başarısız");
		
			String instStat = instruction.getInstStat();
			String instCodeOid = instruction.getInstCodeOid();
			
			// Değiştirilecek Talimatın Durumu BK Olmalıdır.
			if (!instStat.equals(KSPConstants.BEKLEYEN) && !instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)
					&& !instStat.equals(KSPConstants.ON_GIRIS) && !instStat.equals(KSPConstants.BAKIYE_HAZIR) && !instStat.equals(KSPConstants.TALIMAT_BLOKE))
				throw new KSPException(ErrorConstants.TM886_errorCode, "Parçalılık durumu değiştirilecek talimatın durum kodu BB,BK,GO,BH,TB olmalıdır.");
			
			SP temSp = new SP();
			temSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			temSp.put("MKK_INST_CODE_OID", instCodeOid);
			temSp = ServiceExecuter.execute(temSp);
			String instCode = temSp.getAsString(PARAM_KEY_INST_CODE);

			if (!(StringUtils.equals(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI, instCode)
					|| StringUtils.equals(KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI, instCode)))
				throw new KSPException(ErrorConstants.TM887_errorCode, "Sadece YBSAB ve BTSAB talimat kodları için parçalılık durumu değiştirilebilir.");

			instruction.setPieced(piecedState);
			session.update(instruction);
			session.flush();

			SP spNotification = new SP();
			spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spNotification.putAll(spin);
			spNotification.put(PARAM_KEY_ORDER_INDEX,   "1");
			spNotification.put(PARAM_KEY_ERROR_CODE,    ErrorConstants._0000_errorCode);
			spNotification.put(PARAM_KEY_ERROR_DETAILS, "Başarılı");

			ServiceExecuter.execute(spNotification);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

}