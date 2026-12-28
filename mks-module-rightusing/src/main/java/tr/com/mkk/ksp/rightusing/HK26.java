package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Son kullanma tarihinde Rüçhan kıymetlerin İptali periyodik işlemleri
 * 
 * @author hpekgoz
 */
@Component(name = MksComponent.RightUsing)
public class HK26 {

	/**
	 * <b>Servis adi: </b>MKK_HK_26_PROCESS <br>
	 * <b>Amac: </b> Son kullanma tarihinde Rüçhan kıymetlerin İptali
	 * işlemlerini yapar. <br>
	 * <b>Spect: </b>Hak Kullanımları HK26 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_26_PROCESS)
	public SP process(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			String messageOid = spIn.getAsString("MESSAGE_OID");

			// ilk olarak balance tablosunda bulunan Ruchan ISIN'lar bulunur
			/* Bakiye tablosundaki rüçhan kıymetler bulunur. */
			SP ruchanIsinSp = new SP();
			ruchanIsinSp.setServiceName(MksServiceEnum.BALANCE_GET_RUCHAN_ISIN_MIC_OID);
			ruchanIsinSp.put("GROUP_CODE", KSPConstants.TAKAS_GRUP_KODU_RUCHAN);
			ruchanIsinSp = ServiceExecuter.execute(ruchanIsinSp);

			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < ruchanIsinSp.getSize("TABLE"); i++) {
				sb.append("," + "'" + ruchanIsinSp.getAsString("TABLE", i, "ISIN_MIC_OID") + "'");
			}

			String isinMicOidList = sb.toString();
			if (isinMicOidList.equals(""))
				return new SP();
			isinMicOidList = isinMicOidList.substring(1);
			session = HibernateUtil.getSession();

			Query<Object[]> query = session.createQuery(
					"select ruiwp.ruRuchanIsinMicOid, ruInfo.addDefOid from RuInfoWithPrice ruiwp, RightUsingInfo ruInfo where ruInfo.objid=ruiwp.ruRefOid and ruiwp.ruRuchanIsinMicOid in ("
							+ isinMicOidList + ") " +
							"and ruiwp.ruRuchanIsinMicOid not in (select ruiWp.ruRuchanIsinMicOid from RuInfoWithPrice ruiWp, RightUsingInfo ruinfo where to_char(ruiWp.ruLastDate, 'YYYYMMDD')>=:today and ruiWp.ruRefOid = ruinfo.objid and ruinfo.opStat in ('OK', 'OL'))");

			MKKDateTime today;
			if (spIn.existsKey("DATE"))
				today = new MKKDateTime(spIn.getAsString("DATE"));
			else
				today = new MKKDateTime(true);

			query.setParameter("today", today.toString());
			List<Object[]> list = query.list();
			String haczOid = new SubAccountModel().findBySubAccCode(KSPConstants.HACZ).getObjid();
			String rhnaOid = new SubAccountModel().findBySubAccCode(KSPConstants.REHIN_ALINAN_KIYMETLER).getObjid();
			String rhnvOid = new SubAccountModel().findBySubAccCode(KSPConstants.REHIN_VERILEN_KIYMETLER).getObjid();
			String serbOid = new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid();


			/* Herbir Bedelli Hak kullanım için */
			String ruRuchanIsinMicOid;
			String ruInfoAddDefOid;
			Object[] row;

			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			for (int i = 0; i < list.size(); i++) {

				row = list.get(i);
				ruRuchanIsinMicOid = row[0].toString();
				ruInfoAddDefOid = row[1].toString();

				SP sendParams = new SP();
				sendParams.put("RUCHAN_ISIN_MIC_OID", ruRuchanIsinMicOid);
				sendParams.put("ADD_DEF_CODE_OID", ruInfoAddDefOid);
				sendParams.put("TODAY", today.toString());
				sendParams.put("SERB_OID", serbOid);
				sendParams.put("HACZ_OID", haczOid);
				sendParams.put("RHNA_OID", rhnaOid);
				sendParams.put("RHNV_OID", rhnvOid);
				sendParams.put("MESSAGE_OID", messageOid);
				sendParams.put("BATCH_RUN_OID", spIn.getAsString("BATCH_RUN_OID"));

				sendParams.setServiceName(MksServiceEnum.SERVICE_HK_HK26_CANCEL_RUCHAN_ISIN);
				ServiceExecuter.executeInNewTx(sendParams);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
		}
		return spOut;
	}

	/*
	 * OID'si gönderilen talimatı iptal eder.
	 * 
	 * @param instructionCancelOid
	 * 
	 * @param cancelType
	 * 
	 * @param msgIdOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP cancelInstruction(String instructionCancelOid, String cancelType, String msgIdOid) throws KSPException {
		SP spIn = new SP();

		spIn.setServiceName(MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION);
		spIn.put("MKK_INST_CANCEL_TYPE", cancelType); // Kalani Iptal / Tumu
		spIn.put("MKK_INST_MSG_ID_OID", msgIdOid);
		spIn.put("MKK_INST_CANCEL_OID", instructionCancelOid);
		return ServiceExecuter.execute(spIn);
	}


	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK26_CANCEL_RUCHAN_ISIN)
	public SP processRuchanIsin(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		MKKDateTime today = new MKKDateTime(spIn.getAsString("TODAY"));
		String ruchanIsinMicOid = spIn.getAsString("RUCHAN_ISIN_MIC_OID");
		String addDefCodeOid = spIn.getAsString("ADD_DEF_CODE_OID");
		String messageOid = spIn.getAsString("MESSAGE_OID");
		String XOid = new SecAdditionalDefModel().findByAddDefCode(RightUsingConstants.RIGHT_USING_ADD_DEF).getObjid();

		try {

			SP ruchanBalances = RightUsingUtil.getAccountBalancesForIsin(ruchanIsinMicOid, addDefCodeOid);

			MkkLogger.log(MkkLevel.INFO, "HK26 batch'i başladı... Ruchan bakiyeleri sayısı = " + ruchanBalances.getSize("BALANCE"));

			SP newSP = null;

			for (int l = 0; l < ruchanBalances.getSize("BALANCE"); ++l) {

				MkkLogger.log(MkkLevel.INFO,
						"HK26 ruchan bakiyelerinin iptal talimatı yaratılacak...Index : " + String.valueOf(l) + " - ISIN_MIC_OID :" + ruchanIsinMicOid + " - ACCOUNT_OID : "
								+ ruchanBalances.getAsString("BALANCE", l, "ACCOUNT_OID") + " - SUBACCOUNT_OID : " + ruchanBalances.getAsString("BALANCE", l, "SUBACCOUNT_OID")
								+ " - ADD_DEF_CODE_OID : "
								+ ruchanBalances.getAsString("BALANCE", l, "ADD_DEF_CODE_OID"));

				newSP = new SP();
				newSP.put("ACCOUNT_OID", ruchanBalances.getAsString("BALANCE", l, "ACCOUNT_OID"));
				newSP.put("SUBACCOUNT_OID", ruchanBalances.getAsString("BALANCE", l, "SUBACCOUNT_OID"));
				newSP.put("BALANCE", ruchanBalances.getAsString("BALANCE", l, "BALANCE"));
				newSP.put("RUCHAN_ISIN_MIC_OID", spIn.getAsString("RUCHAN_ISIN_MIC_OID"));
				newSP.put("ADD_DEF_CODE_OID", ruchanBalances.getAsString("BALANCE", l, "ADD_DEF_CODE_OID"));
				newSP.put("SERB_OID", spIn.getAsString("SERB_OID"));
				newSP.put("HACZ_OID", spIn.getAsString("HACZ_OID"));
				newSP.put("RHNA_OID", spIn.getAsString("RHNA_OID"));
				newSP.put("RHNV_OID", spIn.getAsString("RHNV_OID"));
				newSP.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
				newSP.put("BATCH_RUN_OID", spIn.getAsString("BATCH_RUN_OID"));
				newSP.put("TODAY", today.toString());
				newSP.setServiceName(MksServiceEnum.SERVICE_HK_HK26_CANCEL_RUCHAN_ISIN_PROCESS);

				ServiceExecuter.executeBatchInQueue(newSP, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);
			}

			session = HibernateUtil.getSession();

			// Ruchan ISIN ve ek tanim koduna ait bekleyen (Bekleyen ve Bakiye
			// Bekleyen)
			// durumundaki kayitlar bulunup iptal edilir (kalani iptal)
			/* Bekleyen veya bakiye bekleyen durumda talimatlar bulunur. */
			SP spSendParams = new SP();
			spSendParams.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_RIGHT_USING);
			spSendParams.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid.equals(XOid) ? addDefCodeOid : "");
			spSendParams.put("MKK_INST_ISIN_MIC_OID", ruchanIsinMicOid);
			SP spGetParams = ServiceExecuter.execute(spSendParams);

			for (int j = 0; j < spGetParams.getSize("TABLO"); j++)
				/* Bu talimatlar iptal edilir. */
				cancelInstruction(spGetParams.getAsString("TABLO", j, "MKK_INST_OID"), KSPConstants.KALAN_IPTAL, messageOid);

			/* İlgili rüçhan ISINın kıymet durumu pasif'e çekilir. */
			IsinsMic isinMic = session.get(IsinsMic.class, ruchanIsinMicOid);
			isinMic.setSecStat(KSPConstants.PASIF);
			session.update(isinMic);
			session.flush();

			HibernateUtil.evict(isinMic);

			/* ISIN_IMICS_OP_LOGS tablosuna kayıt atılır. */
			SP tempSP = new SP();
			tempSP.put("ISIN_MIC_OID", ruchanIsinMicOid);
			tempSP.put("MSG_ID_OID", spIn.getAsString("MESSAGE_OID"));
			tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
			tempSP.put("LOG_FIELD_NAME", "SEC_STAT");
			tempSP.put("OLD_VALUE", KSPConstants.AKTIF);
			tempSP.put("NEW_VALUE", KSPConstants.PASIF);
			ServiceExecuter.execute(tempSP);

			spOut.put("RUN_DESC",
					"Görev başarılı olarak çalıştırıldı. Toplam  " + String.valueOf(ruchanBalances.getSize("BALANCE")) + " adet mesaj çalıştırılmak üzere kuyruğa yollandı! ");

		}
		catch (Exception e) {
			spOut.put("RUN_DETAIL",
					" ISIN MIC : " + ruchanIsinMicOid + " için hata aldı.  " + e.getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {
		}

		return null;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK26_CANCEL_RUCHAN_ISIN_PROCESS)
	public SP ruchanIsinProcess(SP spIn) throws KSPException {
		String ruchanIsinMicOid = spIn.getAsString("RUCHAN_ISIN_MIC_OID");
		String today = spIn.existsKey("TODAY") ? spIn.getAsString("TODAY") : new MKKDateTime(true).toDateTimeString();
		String messageOid = spIn.getAsString("MESSAGE_OID");

		try {
			// Yatirimcilarin Ruchan bakiyelerini iptal icin talimat yaratilir
			/* Rüçhan kıymet çıkış talimatı oluşturulur. */
			MkkLogger.log(MkkLevel.INFO,
					"HK26 ...  ACCOUNT_OID :" + spIn.getAsString("ACCOUNT_OID") + " - SUBACCOUNT_OID : " + spIn.getAsString("SUBACCOUNT_OID")
							+ " - MESSAGE_OID : " + spIn.getAsString("MESSAGE_OID"));

			String mbrOid = null;
			SP mbrOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", "", spIn.getAsString("ACCOUNT_OID"));
			if (mbrOidSP.existsKey("MBR_OID"))
				mbrOid = mbrOidSP.getAsString("MBR_OID");

			SP instOid = RightUsingUtil.createInstruction(today,
			        mbrOid,
					"",
					spIn.getAsString("ACCOUNT_OID"),
					"",
					spIn.getAsString("SUBACCOUNT_OID"),
					spIn.getAsString("SERB_OID"),
					ruchanIsinMicOid,
					spIn.getAsString("ADD_DEF_CODE_OID"),
					spIn.get("BALANCE").toBigDecimal(),
					KSPConstants.HAK_KULLANIM_RUCHAN_KIYMET_CIKIS_TALIMATI,
					messageOid,
					"1",
					RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);

			MkkLogger.log(MkkLevel.INFO, "HK26 ruchan bakiyelerinin çıkış talimatı yaratıldı... INST_OID :" + instOid.getAsString("MKK_INST_OID"));

			if (spIn.getAsString("SUBACCOUNT_OID").equals(spIn.getAsString("HACZ_OID"))) {

				SP distressSp = RightUsingUtil.getHcListByAccOid(spIn.getAsString("ACCOUNT_OID"), spIn.getAsString("ADD_DEF_CODE_OID"));

				for (int hcTransCount = 0; hcTransCount < distressSp.getSize("TABLE"); ++hcTransCount) {

					BigDecimal balance = distressSp.get("TABLE", hcTransCount, "MKK_HC_AMOUNT").toBigDecimal();

					if (balance.compareTo(BigDecimal.valueOf(0)) > 0 && distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ISIN_MIC_OID").equals(ruchanIsinMicOid)) {

						RightUsingUtil.exitHcTransaction(distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_LIST_OID"),
								distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ISIN_MIC_OID"),
								distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ADD_DEF_OID"),
								distressSp.get("TABLE", hcTransCount, "MKK_HC_AMOUNT").toBigDecimal(),
								"RUCHAN KAYITLARIN IPTALI", instOid.getAsString("MKK_INST_OID"));
					}
				}
			}

			if (spIn.getAsString("SUBACCOUNT_OID").equals(spIn.getAsString("RHNA_OID")) || spIn.getAsString("SUBACCOUNT_OID").equals(spIn.getAsString("RHNV_OID"))) {

				SP plSP = RightUsingUtil.findAccountRelatedPlListForRcvAcc(spIn.getAsString("ACCOUNT_OID"), ruchanIsinMicOid, spIn.getAsString("ADD_DEF_CODE_OID"));
						
				for (int k = 0; k < plSP.getSize("BALANCE"); k++) {
					BigDecimal balance = plSP.get("BALANCE", k, "PL_BALANCE").toBigDecimal();
					RightUsingUtil.insertPlExitEntryWithPlOid(plSP.getAsString("BALANCE", k, "PL_LIST_OID"),
							"RUCHAN KAYITLARIN IPTALI",
							messageOid,
							BigDecimal.valueOf(1),
							KSPConstants.MKK_BATCH_USER,
							ruchanIsinMicOid,
							plSP.getAsString("BALANCE", k, "ADD_DEF_OID"),
							balance);
					
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
		}

		return null;
	}

}