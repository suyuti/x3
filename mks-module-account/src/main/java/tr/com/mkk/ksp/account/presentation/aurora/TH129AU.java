package tr.com.mkk.ksp.account.presentation.aurora;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class TH129AU extends AuroraScreenUI {

	/**
	 * SERVICE : MKK_TH129_APPROVE_CHR_MBR_CODE_UPDATES
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH129_PROCESS_CHR_MBR_CODE_UPDATES)
	public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String processType = inBag.get("PROCESS_TYPE").toString();
			String purpose = "";
			MksServiceEnum serviceName = null;

			if (processType.equals("UPDATE")) {
				purpose = AccountConstants.PURPOSE_UPDATE_CH_MBR_CODE;
				serviceName = MksServiceEnum.APPROVE_CH_MBR_CODE_UPDATES;
			}
			else if (processType.equals("CANCEL")) {
				purpose = AccountConstants.PURPOSE_CANCEL_CH_MBR_CODE_UPDATE;
				serviceName = MksServiceEnum.CANCEL_CH_MBR_CODE_UPDATES;
			}

			// mesajın ms128 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, purpose);
			
			boolean kayitVar = false;
			for (int i = 0; i < inBag.getSize("MCU_TABLE"); i++) {
				if (inBag.get("MCU_TABLE", i, "Choose").toString().equals("1")) {
					String objid = inBag.get("MCU_TABLE", i, "Objid").toString();
					if (objid != null && !"".equals(objid)) {
						kayitVar = true;
						spIn.put("OBJID", objid);
						spIn.put("MEMBER_ID", inBag.get("MCU_TABLE", i, "UyeKodu").toString());
						spIn.put("ACC_NO", inBag.get("MCU_TABLE", i, "HesapNo").toString());
						spIn.put("ACC_CLASS", inBag.get("MCU_TABLE", i, "HesapSinifi").toString());
						spIn.put("OLD_CH_MBR_CODE", inBag.get("MCU_TABLE", i, "EskiTakasUyeKodu").toString());
						spIn.put("NEW_CH_MBR_CODE", inBag.get("MCU_TABLE", i, "YeniTakasUyeKodu").toString());

						spIn.setServiceName(serviceName);
						ServiceExecuter.execute(spIn);
					}
				}
			}
			if (!kayitVar)
				ExceptionHandler.throwCSException("Lütfen tablodan bir kayıt seçiniz !");
			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH129_GET_CH_MBR_CODE_UPDATES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH129_GET_CH_MBR_CODE_UPDATES)
	public static CSBag getChMbrCodeList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		try {
			Session session = HibernateUtil.getSession();
			StringBuilder sb = new StringBuilder();
			sb.append(" select mcu.objid, mem.mbrId, aim.mbrAccNo, ac.accClass, aim.chMbrCode, mcu.newChMbrCode ");
			sb.append("   from CHMbrCodeUpdate mcu, Member mem, AccsInMbr aim, AccountClass ac                  ");
			sb.append("  where mcu.mbrIdOid    = mem.objid                                                      ");
			sb.append("    and mcu.csdAccIdOid = aim.account.objid                                              ");
			sb.append("    and mcu.accClassOid = ac.objid                                                       ");
			sb.append("    and mcu.opStat      = :opStat                                                        ");

			Query<Object[]> query = session.createQuery(sb.toString());
			query.setParameter("opStat", AccountConstants.OP_STAT_GR);

			int index = 0;
			for (Object[] mcuList : query.list()) {
				outBag.put("MCU_TABLE", index, "Objid",            mcuList[0].toString());
				outBag.put("MCU_TABLE", index, "UyeKodu",          mcuList[1].toString());
				outBag.put("MCU_TABLE", index, "HesapNo",          mcuList[2].toString());
				outBag.put("MCU_TABLE", index, "HesapSinifi",      mcuList[3].toString());
				outBag.put("MCU_TABLE", index, "EskiTakasUyeKodu", mcuList[4].toString());
				outBag.put("MCU_TABLE", index, "YeniTakasUyeKodu", mcuList[5].toString());
				index++;
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}

		return outBag;
	}

}
