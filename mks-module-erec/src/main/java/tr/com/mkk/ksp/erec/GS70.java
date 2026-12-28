package tr.com.mkk.ksp.erec;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQ_INSTRUCTION_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT3;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT4;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT5;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecMapper;
import tr.com.mkk.ksp.erec.internal.ErecUtil;
import tr.com.mkk.ksp.erec.orm.GmsDesc;
import tr.com.mkk.ksp.erec.orm.GmsFlatDescription;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequest;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequestLog;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationWithdraw;
import tr.com.mkk.ksp.erec.orm.GmsProjectDescription;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Erec)
public class GS70 {

	/**
	 * GS70 ASLİ EDİM SÜREÇLERİNDE ZAMAN AŞIMINA UĞRAYAN KAYITLARIN iPTALİ_BATCH
	 * 
	 * GS70_DELETE_GMS_ENTRIES_BATCH
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@SuppressWarnings({ "deprecation", "rawtypes", "unchecked" })
	@MksService(serviceName = MksServiceEnum.GS70_DELETE_GMS_ENTRIES_BATCH)
	public SP deleteGmsEntriesBatch(SP spIn) throws KSPException {

		SP spout = new SP();
		String msgIdOid = spIn.getAsString("MESSAGE_OID");
		int orderSum = 0;

		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select gpow");
			queryBuilder.append("  from GmsPrimaryObligationWithdraw gpow, GmsPrimaryObligationRequest gpor, GmsFlatDescription flat, GmsDesc detail");
			queryBuilder.append(" where gpow.primaryOblReq = gpor.objid");
			queryBuilder.append("   and gpor.flatInfo.objid = flat.objid");
			queryBuilder.append("   and flat.projectInfo.objid = detail.projeOid");
			queryBuilder.append("   and flat.isinOid = detail.isinOid");
			queryBuilder.append("   and detail.asliEdimVazgecmeTarihi + 1 <= :sysdate");
			queryBuilder.append("   and gpow.opStat != :opStat1");
			queryBuilder.append("   and gpow.opStat != :opStat2");
			queryBuilder.append("   and gpow.opStat != :opStat3");

			Session session = HibernateUtil.getSession();
			Query<GmsPrimaryObligationWithdraw> queryGpow = session.createQuery(queryBuilder.toString());

			queryGpow.setParameter("opStat1", ErecConstants.OP_STAT_KABUL_ONAY);
			queryGpow.setParameter("opStat2", ErecConstants.OP_STAT_GIRIS_IPTAL);
			queryGpow.setParameter("opStat3", ErecConstants.OP_STAT_BATCH_IPTAL);
			queryGpow.setParameter("sysdate", new MKKDateTime(true).getTime());

			List<GmsPrimaryObligationWithdraw> gmsPrimaryObligationWithdrawList = queryGpow.getResultList();

			SP serviceSp = new SP();
			List<String> objidList = new ArrayList<>();
			for (GmsPrimaryObligationWithdraw gpow : gmsPrimaryObligationWithdrawList) {
				orderSum++;
				objidList.add(gpow.getObjid());

				GmsPrimaryObligationRequest gpor = session.get(GmsPrimaryObligationRequest.class, gpow.getPrimaryOblReq());
				serviceSp.put(PARAM_KEY_OBJID, gpor.getObjid());
				serviceSp.setServiceName(MksServiceEnum.SAVE_GMS_PRIMARY_OBLIGATION_REQUEST_LOG);
				serviceSp.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
				ServiceExecuter.execute(serviceSp);
			}

			updateGmsPrimaryObligationWithdrawOpStat(objidList, ErecConstants.OP_STAT_BATCH_IPTAL);
			
			queryBuilder = new StringBuilder();
			queryBuilder.append("select gpor");
			queryBuilder.append("  from GmsPrimaryObligationRequest gpor, GmsFlatDescription flat, GmsDesc detail");
			queryBuilder.append(" where gpor.flatInfo.objid = flat.objid");
			queryBuilder.append("   and flat.projectInfo.objid = detail.projeOid");
			queryBuilder.append("   and flat.isinOid = detail.isinOid");
			queryBuilder.append("   and (gpor.opStat = :opStat1");
			queryBuilder.append("        or gpor.opStat = :opStat2");
			queryBuilder.append("        or gpor.opStat = :opStat3");
			queryBuilder.append("        or gpor.opStat = :opStat4");
			queryBuilder.append("        or gpor.opStat = :opStat5)");

			Query<GmsPrimaryObligationRequest> queryGpor = session.createQuery(queryBuilder.toString());
			queryGpor.setParameter(QUERY_PARAM_OP_STAT1, ErecConstants.OP_STAT_GIRIS);
			queryGpor.setParameter(QUERY_PARAM_OP_STAT2, ErecConstants.OP_STAT_GIRIS_ONAY);
			queryGpor.setParameter(QUERY_PARAM_OP_STAT3, ErecConstants.OP_STAT_ONAY_IPTAL_GIRIS);
			queryGpor.setParameter(QUERY_PARAM_OP_STAT4, ErecConstants.OP_STAT_KABUL_GIRIS);
			queryGpor.setParameter(QUERY_PARAM_OP_STAT5, ErecConstants.OP_STAT_RED_GIRIS);

			List<GmsPrimaryObligationRequest> gmsPrimaryObligationRequestList = queryGpor.getResultList();

			String opStat = null;
			Date sysdate = new MKKDateTime().getDateTime();

			serviceSp.clear();
			for (GmsPrimaryObligationRequest gpor : gmsPrimaryObligationRequestList) {
				orderSum++;
				GmsFlatDescription flat = session.get(GmsFlatDescription.class, gpor.getFlatInfo().getObjid());
				GmsProjectDescription project = session.get(GmsProjectDescription.class, flat.getProjectInfo().getObjid());
				GmsDesc projectDetail = ErecUtil.getProjectDetail(project.getObjid(), flat.getIsinOid());

				String exchTranDate = gpor.getRequestDate() == null ? MKKDateTimeUtil.formatAsMKKDate(gpor.getOpDate()) : MKKDateTimeUtil.formatAsMKKDate(gpor.getRequestDate());

				String zamanAsimi = SettlementCalendarUtil.getExchangeDateNdayBeforeAfter(exchTranDate, null,
						KSPConstants.HISSE_SENEDI_PIYASASI, KSPConstants.NDAY_AFTER,
						projectDetail.getSatisVaadiSuresi().intValue() + 1);

				Date tarih = MKKDateTimeUtil.parseMKKDateFormattedString(zamanAsimi);

				if (tarih.compareTo(sysdate) <= 0) {

					opStat = gpor.getOpStat();

					if (opStat.equals(ErecConstants.OP_STAT_GIRIS) || opStat.equals(ErecConstants.OP_STAT_GIRIS_ONAY) || opStat.equals(ErecConstants.OP_STAT_ONAY_IPTAL_GIRIS)
							|| opStat.equals(ErecConstants.OP_STAT_KABUL_GIRIS) || opStat.equals(ErecConstants.OP_STAT_RED_GIRIS)) {

						ErecUtil.updateGmsPrimaryObligationRequestOpStat(gpor.getObjid(), ErecConstants.OP_STAT_BATCH_IPTAL);
					}

					if (opStat.equals(ErecConstants.OP_STAT_GIRIS)) {
						serviceSp.clear();
						serviceSp.put(PARAM_KEY_OBJID, gpor.getObjid());
						serviceSp.setServiceName(MksServiceEnum.SAVE_GMS_PRIMARY_OBLIGATION_REQUEST_LOG);
						serviceSp.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
						ServiceExecuter.execute(serviceSp);
					}

					if (opStat.equals(ErecConstants.OP_STAT_GIRIS_ONAY) || opStat.equals(ErecConstants.OP_STAT_ONAY_IPTAL_GIRIS)
							|| opStat.equals(ErecConstants.OP_STAT_KABUL_GIRIS) || opStat.equals(ErecConstants.OP_STAT_RED_GIRIS)) {

						serviceSp.clear();
						serviceSp.putAll(spIn);
						serviceSp.put(PARAM_KEY_OBJID, gpor.getObjid());
						serviceSp.setServiceName(MksServiceEnum.GS70_CREATE_INSTRUCTION);
						ServiceExecuter.execute(serviceSp);
					}
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}

		return spout;
	}

	@MksService(serviceName = MksServiceEnum.GS70_CREATE_INSTRUCTION)
	public SP createInstruction(SP spIn) throws KSPException {

		try {
			MKKDateTime today = new MKKDateTime(true);

			Session session = HibernateUtil.getSession();
			GmsPrimaryObligationRequest gpor = session.get(GmsPrimaryObligationRequest.class, spIn.getAsString(PARAM_KEY_OBJID));
			GmsFlatDescription flat = session.get(GmsFlatDescription.class, gpor.getFlatInfo().getObjid());

			String isinMicOid = gpor.getIsinMicInfo().getObjid();
			String mbrOid = gpor.getMemberInfo().getObjid();
			String accOid = gpor.getAccIdOid();
			String addDefCode = "A";
			String amount = flat.getSertifikaAdedi().toString();
			String msgIdOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			String secAddDefOid = ErecUtil.getSecAddDefInfo(addDefCode).getObjid();
			String instCode = KSPConstants.ASLI_EDIM_BLOKAJ_CIKIS_TALIMATI;

			SP spIns = new SP();
			spIns.put(PARAM_KEY_MKK_INST_ID, ErecUtil.getNewID(PARAM_KEY_SEQ_INSTRUCTION_ID));// T.Talimat Id: Talimat No
			spIns.put(PARAM_KEY_MKK_INST_SEQ_NO, "1");// T.Talimat Sıra Numarası:
			spIns.put(PARAM_KEY_MKK_INST_CODE_OID, ErecUtil.findInstructionCodeOid(KSPConstants.ASLI_EDIM_BLOKAJ_CIKIS_TALIMATI));// T.Talimat Kodu: GSBLC
			spIns.put(PARAM_KEY_MKK_INST_STATUS, KSPConstants.ANLIK);// T.Talimat Durumu : Anında
			spIns.put(PARAM_KEY_MKK_INST_DATE, today.toString());// T.Talimat Tarihi : Güncel sistem tarihi ve zamanı
			spIns.put(PARAM_KEY_MKK_INST_TIME, new MKKDateTime(false).toTimeString());// T.Talimat Tarihi : Güncel sistem tarihi ve zamanı
			spIns.put(PARAM_KEY_MKK_INST_START_DATE, today.toString());// T. En Erken Gerçekleşme Tarihi: Güncel Tarih
			spIns.put(PARAM_KEY_MKK_INST_END_DATE, today.toString());// T.En Son Gerçekleşme Tarihi: Güncel Tarih
			spIns.put(PARAM_KEY_MKK_INST_START_TIME, new MKKDateTime(false).toTimeString());// T.En Erken Gerçekleşme Zamanı: Güncel Saat
			spIns.put(PARAM_KEY_MKK_INST_END_TIME, new MKKDateTime(23, 59, 00, 0).toTimeString());// T. En Son Gerçekleşme Zamanı:
			spIns.put(PARAM_KEY_MKK_INST_ISINMIC_OID, isinMicOid);// T.MIC Kodu:MIC Kodu + //T.Kıymet ISIN Kodu : Kıymet Kodu
			spIns.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, secAddDefOid);// T.Ek Tanım : A
			spIns.put(PARAM_KEY_MKK_INST_AMOUNT, amount); // T.Transfer Adeti : "Daire Karşılığı Sertifika Adedi" bilgisi
			spIns.put(PARAM_KEY_MKK_INST_REMAINDER, amount); // T.Transfer Adeti : "Daire Karşılığı Sertifika Adedi" bilgisi
			spIns.put(PARAM_KEY_MKK_INST_PIECED, KSPConstants.INST_NOT_PIECED); // T.Parçalı: Hayır
			spIns.put(PARAM_KEY_MKK_INST_PRIORITY, new BigDecimal(KSPConstants.TALIMAT_ONCELIK_BES));// T. Öncelik: 50
			spIns.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, mbrOid);// T.Gönderen Kurum Kodu : GMS_PRIMARY_OBL_REQS tablosundaki MBR_ID_OID bilgisi
			spIns.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, mbrOid);// T.Alıcı Kurum Kodu : GMS_PRIMARY_OBL_REQS tablosundaki MBR_ID_OID bilgisi
			spIns.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, accOid);// T.Gönderen Yatırımcı/Havuz Hesap Numarası : GMS_PRIMARY_OBL_REQS tablosundaki CSD_ACC_ID_OID bilgisi
			spIns.put(PARAM_KEY_MKK_INST_TO_ACC_OID, accOid);// T.Alıcı Yatırımcı/Havuz Hesap Numarası : GMS_PRIMARY_OBL_REQS tablosundaki CSD_ACC_ID_OID bilgisi
			spIns.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, ErecUtil.getSubAccFromCode(KSPConstants.ASLI_EDIM_BLOKAJ_ALT_HESABI));// T.Gönderen Yatırımcı/Havuz Alt Hesap Numarası : GSBL (Asli Edim // Blokaj Alt Hesabı)
			spIns.put(PARAM_KEY_MKK_INST_TO_SUB_OID, ErecUtil.getSubAccFromCode(KSPConstants.SERBEST));// T.Alıcı Yatırımcı/Havuz Alt Hesap Numarası: SERB
			spIns.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, new BigDecimal("0"));
			spIns.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, new BigDecimal("1"));
			spIns.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);// T.Mesaj Id:

			spIns.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

			ServiceExecuter.executeInNewTx(spIns);

			SP instSp = new SP();
			instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			instSp.put(PARAM_KEY_MKK_INST_CODE, instCode);
			instSp = ServiceExecuter.execute(instSp);
			String instCodeOid = instSp.getAsString(PARAM_KEY_MKK_INST_CODE_OID);

			GmsPrimaryObligationRequestLog requestLog = ErecMapper.mapRequestToRequestMap(gpor, msgIdOid, instCodeOid);
			session.save(requestLog);
			session.flush();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.INFO, e.getMessage());
		}
		return new SP();
	}

	private static void updateGmsPrimaryObligationWithdrawOpStat(List<String> objidList, String opStat) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update GmsPrimaryObligationWithdraw gpowd set gpowd.opStat = :opStat where gpowd.objid in (:objidList)");

		updateQuery.setParameter(QUERY_PARAM_OP_STAT, opStat);
		updateQuery.setParameterList(QUERY_PARAM_OBJID_LIST, objidList);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateGmsPrimaryObligationRequestOpStat [ %s ] >> %d record(s) update", "", updatedRecordCount));
	}

}