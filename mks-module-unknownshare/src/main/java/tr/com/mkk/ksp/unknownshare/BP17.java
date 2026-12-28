package tr.com.mkk.ksp.unknownshare;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BEDELLI_RU_RUCHAN_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BEDELSIZ_RU_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BEDELSIZ_RU_RATIO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAP_DEC_RATIO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_BEDELLI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_BEDELSIZ;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_SERMAYE_AZALTIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAIN_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAIN_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RU_INFOS_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RU_INFO_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TALIMAT_KODU;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TRANSFORM_DATE;
import static tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants.SEQ_UNKNOWN_REF_NO;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans;

@Component(name = MksComponent.UnknownShare)
public class BP17 {

	/**
	 * serviceName : BP_BP17_ADDDEF_CONVERSION_PERFORM
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 * @throws Throwable
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.BP_BP17_ADDDEF_CONVERSION_PERFORM)
	public SP addDefConversionPerform(SP spIn) throws KSPException {
		
		boolean bedelli = false;
		boolean bedelsiz = false;
		boolean sermayeAzaltim = false;
		String newIsinOid = "";
		int seqNo = 0;
		String oldIsinMicOid = "";
		String oldMbrIdOid = "";

		try {

			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select adf");
			queryBuilder.append("  from AddDefCodeTrans adf");
			queryBuilder.append(" where adf.errorCode =:errorCode");
			queryBuilder.append("   and adf.opStat=:opStat and ");
			queryBuilder.append("       adf.talimatKodu=:talimatKodu ");
			queryBuilder.append("   and adf.transformDate =to_date(:transformDate, 'YYYYMMDD')");
			queryBuilder.append("   and adf.akTransfAppDate is not null");
			queryBuilder.append(" order by adf.mbrIdOid, adf.isinMicOid ");
			
			Query<AddDefCodeTrans> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ERROR_CODE, ErrorConstants.T073_errorCode);
			query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.OP_STAT_ONAY);
			query.setParameter(QUERY_PARAM_TALIMAT_KODU, KSPConstants.INST_HATDC_HATDG);
			query.setParameter(QUERY_PARAM_TRANSFORM_DATE, new MKKDateTime(true).toDateString());

			List<AddDefCodeTrans> list = query.list();

			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			BigDecimal oneBigDecimal = new BigDecimal("1");
			BigDecimal hundredBigDecimal = new BigDecimal("100");
			BigDecimal refNoBigDecimal = new BigDecimal(UnknownShareUtil.getRefNo(SEQ_UNKNOWN_REF_NO));
			for (int i = 0; i < list.size(); i++) {

				spIn.put(PARAM_KEY_ORDER_INDEX, i + 1);
				AddDefCodeTrans addDfCdTrns = list.get(i);

				SP secRuSp = UnknownShareUtil.isRuExistsAtDateForIsin(addDfCdTrns.getIsinMicOid(), new MKKDateTime(addDfCdTrns.getTransformDate()));
				String transDate = secRuSp.getAsString(PARAM_KEY_RU_INFO_LIST, 0, PARAM_KEY_TRANS_DATE);

				SP ruDetail = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.HK_GET_RU_INFO_DETAILS).put(PARAM_KEY_RU_INFOS_OID,
						secRuSp.getAsString(PARAM_KEY_RU_INFO_LIST, 0, PARAM_KEY_RU_INFOS_OID)));
				bedelli = ruDetail.get(PARAM_KEY_IS_BEDELLI).toBoolean();
				bedelsiz = ruDetail.get(PARAM_KEY_IS_BEDELSIZ).toBoolean();
				sermayeAzaltim = ruDetail.get(PARAM_KEY_IS_SERMAYE_AZALTIM).toBoolean();

				AddDefCodeTrans addDfCdTrnsNew = new AddDefCodeTrans();
				addDfCdTrnsNew.setMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));
				addDfCdTrnsNew.setMbrIdOid(addDfCdTrns.getMbrIdOid());
				addDfCdTrnsNew.setInvAccIdOid(addDfCdTrns.getInvAccIdOid());
				addDfCdTrnsNew.setInvSubAccIdOid(addDfCdTrns.getInvSubAccIdOid());
				addDfCdTrnsNew.setIsinMicOid(addDfCdTrns.getIsinMicOid());
				addDfCdTrnsNew.setOldIsinMicOid(addDfCdTrns.getOldIsinMicOid());
				addDfCdTrnsNew.setAddDefOid(addDfCdTrns.getAddDefOid());
				addDfCdTrnsNew.setOldAddDefOid(addDfCdTrns.getOldAddDefOid());
				addDfCdTrnsNew
						.setAmount(sermayeAzaltim
								? ((addDfCdTrns.getAmount()
										.multiply(oneBigDecimal.subtract(ruDetail.get(PARAM_KEY_CAP_DEC_RATIO).toBigDecimal()
												.divide(hundredBigDecimal, 12, RoundingMode.DOWN)))).setScale(3, RoundingMode.DOWN))
								: addDfCdTrns.getAmount());
				addDfCdTrnsNew.setTransformDate(transDate);
				addDfCdTrnsNew.setAkTransfAppDate(addDfCdTrns.getAkTransfAppDate());
				addDfCdTrnsNew.setAkTransfAppTime(addDfCdTrns.getAkTransfAppTime());
				addDfCdTrnsNew.setRegNoIdOid(addDfCdTrns.getRegNoIdOid());
				addDfCdTrnsNew.setDebitConstraint(addDfCdTrns.getDebitConstraint());
				addDfCdTrnsNew.setRefNo(refNoBigDecimal);
				addDfCdTrnsNew.setOpStat(KSPConstants.BP_APPROVE);
				addDfCdTrnsNew.setTalimatKodu(KSPConstants.INST_HATDC_HATDG);
				addDfCdTrnsNew.setMsgSeqNo(new BigDecimal(seqNo++));
				
				EntityUtil.saveOrUpdateEntity(addDfCdTrnsNew);
				newIsinOid = addDfCdTrnsNew.getIsinMicOid();

				if (bedelsiz) {
					AddDefCodeTrans addDfCdTrnsNewBedelsiz = new AddDefCodeTrans();
					addDfCdTrnsNewBedelsiz.setMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));
					addDfCdTrnsNewBedelsiz.setMbrIdOid(addDfCdTrns.getMbrIdOid());
					addDfCdTrnsNewBedelsiz.setInvAccIdOid(addDfCdTrns.getInvAccIdOid());
					addDfCdTrnsNewBedelsiz.setInvSubAccIdOid(addDfCdTrns.getInvSubAccIdOid());
					addDfCdTrnsNewBedelsiz.setIsinMicOid(ruDetail.getAsString(PARAM_KEY_BEDELSIZ_RU_ISIN_MIC_OID));
					addDfCdTrnsNewBedelsiz.setOldIsinMicOid(ruDetail.getAsString(PARAM_KEY_BEDELSIZ_RU_ISIN_MIC_OID));
					addDfCdTrnsNewBedelsiz.setAddDefOid(UnknownShareUtil.getSecAddDef(KSPConstants.EK_TANIM_ACIK).getAsString(PARAM_KEY_ADD_DEF_OID));
					addDfCdTrnsNewBedelsiz.setOldAddDefOid(addDfCdTrns.getOldAddDefOid());
					if (addDfCdTrns.getAmount() != null) {
						addDfCdTrnsNewBedelsiz.setAmount((addDfCdTrns.getAmount()
								.multiply(ruDetail.get(PARAM_KEY_BEDELSIZ_RU_RATIO).toBigDecimal().divide(hundredBigDecimal, 12, RoundingMode.DOWN)))
										.setScale(3, RoundingMode.DOWN));
					}

					addDfCdTrnsNewBedelsiz.setTransformDate(transDate);
					addDfCdTrnsNewBedelsiz.setAkTransfAppDate(addDfCdTrns.getAkTransfAppDate());
					addDfCdTrnsNewBedelsiz.setAkTransfAppTime(addDfCdTrns.getAkTransfAppTime());
					addDfCdTrnsNewBedelsiz.setRegNoIdOid(addDfCdTrns.getRegNoIdOid());
					addDfCdTrnsNewBedelsiz.setDebitConstraint(addDfCdTrns.getDebitConstraint());
					addDfCdTrnsNewBedelsiz.setRefNo(refNoBigDecimal);
					addDfCdTrnsNewBedelsiz.setOpStat(KSPConstants.BP_APPROVE);
					addDfCdTrnsNewBedelsiz.setTalimatKodu(KSPConstants.INST_HATDC_HATDG);
					addDfCdTrnsNewBedelsiz.setMsgSeqNo(new BigDecimal(seqNo++));
					
					EntityUtil.saveOrUpdateEntity(addDfCdTrnsNewBedelsiz);
					newIsinOid = addDfCdTrnsNewBedelsiz.getIsinMicOid();
				}

				if (bedelli) {
					AddDefCodeTrans addDfCdTrnsNewBedeli = new AddDefCodeTrans();
					addDfCdTrnsNewBedeli.setMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));
					addDfCdTrnsNewBedeli.setMbrIdOid(addDfCdTrns.getMbrIdOid());
					addDfCdTrnsNewBedeli.setInvAccIdOid(addDfCdTrns.getInvAccIdOid());
					addDfCdTrnsNewBedeli.setInvSubAccIdOid(addDfCdTrns.getInvSubAccIdOid());
					addDfCdTrnsNewBedeli.setIsinMicOid(ruDetail.getAsString(PARAM_KEY_BEDELLI_RU_RUCHAN_ISIN_MIC_OID));
					addDfCdTrnsNewBedeli.setOldIsinMicOid(ruDetail.getAsString(PARAM_KEY_BEDELLI_RU_RUCHAN_ISIN_MIC_OID));
					addDfCdTrnsNewBedeli.setAddDefOid(UnknownShareUtil.getSecAddDef(KSPConstants.EK_TANIM_ACIK).getAsString(PARAM_KEY_ADD_DEF_OID));
					addDfCdTrnsNewBedeli.setOldAddDefOid(addDfCdTrns.getOldAddDefOid());
					addDfCdTrnsNewBedeli
							.setAmount(sermayeAzaltim
									? (addDfCdTrns.getAmount()
											.multiply(oneBigDecimal.subtract(ruDetail.get(PARAM_KEY_CAP_DEC_RATIO).toBigDecimal()
													.divide(hundredBigDecimal, 12, RoundingMode.DOWN)))).setScale(3, RoundingMode.DOWN)
									: addDfCdTrns.getAmount());
					addDfCdTrnsNewBedeli.setTransformDate(transDate);
					addDfCdTrnsNewBedeli.setAkTransfAppDate(addDfCdTrns.getAkTransfAppDate());
					addDfCdTrnsNewBedeli.setAkTransfAppTime(addDfCdTrns.getAkTransfAppTime());
					addDfCdTrnsNewBedeli.setRegNoIdOid(addDfCdTrns.getRegNoIdOid());
					addDfCdTrnsNewBedeli.setDebitConstraint(addDfCdTrns.getDebitConstraint());
					addDfCdTrnsNewBedeli.setRefNo(refNoBigDecimal);
					addDfCdTrnsNewBedeli.setOpStat(KSPConstants.BP_APPROVE);
					addDfCdTrnsNewBedeli.setTalimatKodu(KSPConstants.INST_HATDC_HATDG);
					addDfCdTrnsNewBedeli.setMsgSeqNo(new BigDecimal(seqNo++));
					
					EntityUtil.saveOrUpdateEntity(addDfCdTrnsNewBedeli);
					newIsinOid = addDfCdTrnsNewBedeli.getIsinMicOid();
				}

				addDfCdTrns.setOpStat(KSPConstants.BP_PERIODIC_CANCEL);
				
				EntityUtil.saveOrUpdateEntity(addDfCdTrns);

				if (!addDfCdTrns.getIsinMicOid().equals(oldIsinMicOid) || !addDfCdTrns.getMbrIdOid().equals(oldMbrIdOid)) {

					oldIsinMicOid = addDfCdTrns.getIsinMicOid();
					oldMbrIdOid = addDfCdTrns.getMbrIdOid();

					Member memberCacheHelper = CacheHelper.getCacheByOid(addDfCdTrns.getMbrIdOid(), Member.class);
					String mbrIdByCache = memberCacheHelper.getMbrId();
					String titleByCache = memberCacheHelper.getTitle();
					
					SP isinSp = UnknownShareUtil.getSecurityByOid(addDfCdTrns.getIsinMicOid());
					SP newIsinSp = UnknownShareUtil.getSecurityByOid(newIsinOid);
					spIn.put(PARAM_KEY_MBR_ID, mbrIdByCache);
					spIn.put(PARAM_KEY_MBR_TITLE, titleByCache);
					spIn.put(PARAM_KEY_MAIN_ISIN, isinSp.getAsString(PARAM_KEY_ISIN));
					spIn.put(PARAM_KEY_MAIN_ISIN_DESC, isinSp.getAsString(PARAM_KEY_ISIN_DESC));
					spIn.put(PARAM_KEY_NEW_ISIN, newIsinSp.getAsString(PARAM_KEY_ISIN));
					spIn.put(PARAM_KEY_NEW_ISIN_DESC, newIsinSp.getAsString(PARAM_KEY_ISIN_DESC));
					spIn.put(PARAM_KEY_TRANS_DATE, transDate);

					UnknownShareUtil.callNotificationInNewTx(spIn, String.valueOf(i), ErrorConstants._0000_errorCode, "HATASIZ");
				}
			}
			session.flush();
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}