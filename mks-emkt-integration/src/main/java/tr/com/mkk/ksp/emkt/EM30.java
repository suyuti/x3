package tr.com.mkk.ksp.emkt;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.orm.DIBSDepoDevirListesi;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.ksp.emkt.internal.EmktUtil;
import tr.com.mkk.ksp.emkt.orm.EMKTGiden;

@Component(name = MksComponent.MksEmktIntegration)
public class EM30 {

	/**
	 * <b>Servis adi: </b> EMKT_PROCESS_ERROR_MESSAGE <br>
	 * <b>Amac: </b> EM30 GİDEN HATA ALAN ve İPTAL MESAJLARIN İŞLENMESİ <br>
	 * <b>Spec: </b>
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=9438046 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin
	 * @return spout
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EMKT_PROCESS_ERROR_MESSAGE)
	public SP processErrorMessage(SP spin) throws KSPException {

		SP spout = new SP();
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String islemNumarası = spin.getAsString("ISLEM_NUMARASI");
			String sonucKodu = spin.getAsString("SONUC_KODU");
			String islemTuru = spin.getAsString("ISLEM_TURU");
			String mesajKodu = "";
			EMKTGiden emktGiden = null;
			DIBSDepoDevirListesi depoDevirListesi = null;

			Query<?> query = session.createQuery("select eg from EMKTGiden eg where eg.sorguNumarasi =:sorguNumarasi ");
			query.setParameter("sorguNumarasi", islemNumarası.substring(4, 11));
			if (query.list().size() > 0) {
				emktGiden = (EMKTGiden) query.list().get(0);
				mesajKodu = emktGiden.getMesajKodu();
			}
			else {
				throw new KSPException(ErrorConstants.DB024_errorCode);
			}

			if (mesajKodu.equals(EmktConstants.MesajKodu_EmktKiymetAktarimIslemiGiden)) {
				depoDevirListesi = EmktUtil.getDibsDepoDevirByEmktMasterOid(emktGiden.getObjid());

				SP instruction = new SP();
				instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				instruction.put("MKK_INST_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				instruction.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
				instruction.put("MKK_INST_SEQ_NO", "1");
				instruction.put("MKK_INST_CODE_OID",
						EmktUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.DIBS_TRANSFER_GIDEN_DEPO_DEVIR_IPTAL_TALIMATI)
								.getAsString("MKK_INST_CODE_OID"));
				instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
				instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_ISINMIC_OID", depoDevirListesi.getIsinMicOid());
				instruction.put("MKK_INST_ADD_DEF_CODE_OID", depoDevirListesi.getAddDefCode());
				instruction.put("MKK_INST_AMOUNT", depoDevirListesi.getAmount());
				instruction.put("MKK_INST_REMAINDER", depoDevirListesi.getAmount());
				instruction.put("MKK_INST_FROM_MEMBER_OID", "");
				instruction.put("MKK_INST_TO_MEMBER_OID", depoDevirListesi.getSdrMbrIdOid());
				instruction.put("MKK_INST_FROM_ACC_OID", "");
				instruction.put("MKK_INST_FROM_SUB_OID", EmktUtil.getSubAccountOid(KSPConstants.SERBEST));
				instruction.put("MKK_INST_TO_ACC_OID", depoDevirListesi.getSdrAccIdOid());
				instruction.put("MKK_INST_TO_SUB_OID", EmktUtil.getSubAccountOid(KSPConstants.SERBEST));
				instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_END_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_PIECED", KSPConstants.HAYIR);
				instruction.put("MKK_INST_PRIORITY", "50");
				instruction.put("MKK_INST_CSD_PRIORITY", "0");
				ServiceExecuter.execute(instruction);

				depoDevirListesi.setState(EmktConstants.OP_STAT_CANCEL_ONAY);
				depoDevirListesi.setErrorCodeOid(sonucKodu);
				depoDevirListesi.setCancelMsgIdOid(spin.getAsString("MESSAGE_OID"));
				session.update(depoDevirListesi);
				session.flush();

				emktGiden.setDurum(EmktConstants.OP_STAT_IADE);
				emktGiden.setHataAciklama(EmktConstants.MesajKodu_BildirimEmktHataIptalRedBildirimi);
				session.update(emktGiden);
				session.flush();

			}
			else if (islemTuru.equals(EmktConstants.MesajKodu_BildirimEmktHataIptalRedBildirimi)
					&& spin.getAsString("BILDIRIM_TURU").equals("MKSIB")) {

				spin.setServiceName(MksServiceEnum.SVE28_PROCESS_EMKT_RETURN_MESSAGE_FOR_SVE_CANCEL);
				ServiceExecuter.executeInNewTx(spin);
			}
			else if (mesajKodu.equals(EmktConstants.MesajKodu_EmktMkkKiymetSatis)
					|| mesajKodu.equals(EmktConstants.MesajKodu_EmktKiymetSatisİptalİslemi)) {

				EmktUtil.makeNotification(spin, ErrorConstants._0000_errorCode,
						"1", spin.getAsString("MESSAGE_OID"),
						KSPConstants.MKK_CODE,
						EmktConstants.EMKT_PROCESS_ERROR_MESSAGE,
						KSPConstants.EMKT, "", true);

				emktGiden.setDurum(EmktConstants.OP_STAT_IADE);
				emktGiden.setHataAciklama(sonucKodu);
				session.update(emktGiden);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}
}