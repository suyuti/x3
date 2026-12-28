package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALT_GRUP_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_SUBGROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GRUP_CIRCIRLAMA_BOY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HARVERST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HASAT_DONEMI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISINDETAILOID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_KATSAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TIPI_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LDMEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIN_TESLIM_MIKTARI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLCU_BIRIMI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORIGIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_DURUMU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SINIF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SON_DEPOLAMA_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TIP_CESIT_BOLGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESCRIPTION;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;

import static tr.com.mkk.ksp.common.intface.KSPConstants.SEQ_EC_ISIN_DETAIL_ID;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECBranch;
import tr.com.mkk.ksp.ecommodity.orm.ECCommClass;
import tr.com.mkk.ksp.ecommodity.orm.ECCommGroup;
import tr.com.mkk.ksp.ecommodity.orm.ECCommSubGroup;
import tr.com.mkk.ksp.ecommodity.orm.ECCommodityType;
import tr.com.mkk.ksp.ecommodity.orm.ECIsinDetail;
import tr.com.mkk.ksp.ecommodity.orm.ECIsinDetailLog;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

@Component(name = MksComponent.Ecommodity)
public class US15 {

	/**
	 * <b>Servis adi: </b>ELUS_GET_ISIN_DETAIL_ENTERY_LIST <br>
	 * <b>Amac: </b>Elus isin detay giriş ve update işlemininde onaylanacak işlemleri döner.
	 * 
	 * @return ...
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ELUS_GET_ISIN_DETAIL_ENTERY_LIST)
	public SP getIsinDetailEnteryList(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select isd.objid, isd.ecIsinDetail.objid, brn.branchCode, brn.branchName, isd.isinMicOid, isd.commClassOid, isd.commGroupOid, isd.commSubGroupOid,");
			queryBuilder.append("       ctype.commCode, ctype.commDesc, isd.lastDepositDate, isd.harvestDate, isd.branchOid, isd.origin ");
			queryBuilder.append("  from ECIsinDetailLog isd, ECBranch brn, ECCommodityType ctype ");
			queryBuilder.append(" where brn.objid   = isd.branchOid ");
			queryBuilder.append("   and ctype.objid = isd.commTypeOid ");
			queryBuilder.append("   and isd.opStat  = :opStat ");
			queryBuilder.append("   and isd.opType  = :opType");

			Query<Object[]> isinDetailEnteryList = session.createQuery(queryBuilder.toString()); 
			isinDetailEnteryList.setParameter(QUERY_PARAM_OP_STAT, USConstants.GIRIS);
			isinDetailEnteryList.setParameter(QUERY_PARAM_OP_TYPE, spIn.getAsString(PARAM_KEY_OP_TYPE));
			
			List<Object[]> list = isinDetailEnteryList.list();
			
			Object[] row = null;
			for (int i = 0; i < list.size(); i++) {
				row =  list.get(i);
				
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_OID               , row[0].toString());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISINDETAILOID     , null == row[1] ? "0" : row[1].toString());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_LDMEMBER          ,  USUtil.call_ACCOUNT_GET_MEMBER("", ((ECBranch) session.get(ECBranch.class, row[12].toString())).getMbrIdOid(), "").getAsString(PARAM_KEY_MBR_ID));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH            , row[2].toString());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN              , USUtil.getIsinFromIsinMicOid(row[4].toString()).get(PARAM_KEY_ISIN));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_TYPE         , row[9].toString());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_GROUP        , null == row[6] ? "" : ((ECCommGroup) session.get(ECCommGroup.class, row[6].toString())).getGroupDesc());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_SUBGROUP     , null == row[7] ? "" : ((ECCommSubGroup) session.get(ECCommSubGroup.class, row[7].toString())).getSubGroupDesc());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_CLASS        , null == row[5] ? "" : ((ECCommClass) session.get(ECCommClass.class, row[5].toString())).getClassDesc());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_LAST_DEPOSIT_DATE , "".equals(row[10]) ? "" : MKKDateTimeUtil.formatAsMKKDate((Date) row[10]));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_HARVERST_DATE     , null == row[11] ? "" : row[11].toString());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ORIGIN            , Tools.defaultEmptyIfNull(row[13]));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>ELUS_APPROVE_ISIN_DETAIL <br>
	 * <b>Amac: </b>Elus isin detay giriş ve update işlemini gerçekleştiren onay servisi.
	 * 
	 * @return ...
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ELUS_APPROVE_ISIN_DETAIL)
	public SP approveIsinDetail(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			USUtil.accessControlAskForPrivilage(spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER), 
					KSPConstants.ELUS, 
					USConstants.PURPOSE_ELUS_US15_APPROVE_ISIN_DETAIL,
					spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE),
					null);
			
			Session session = HibernateUtil.getSession();

			ECIsinDetail ecIsinDetailNewObj = null;
			ECIsinDetailLog isinDetailLog = session.get(ECIsinDetailLog.class, spIn.getAsString(PARAM_KEY_OBJID));
			String cClassOid      = isinDetailLog.getCommClassOid();
			String cClassGrOid    = isinDetailLog.getCommGroupOid();
			String cClassSubGrOid = isinDetailLog.getCommSubGroupOid();

			if (USConstants.OP_TYPE_DEFINITION.equals(spIn.getAsString(PARAM_KEY_OP_TYPE))) { 

				Query<ECIsinDetail> query = session.createQuery("select eid from ECIsinDetail eid  where eid.isinMic.objid = :isinMicOid ");
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, USUtil.getIsinMicOid(spIn.get(PARAM_KEY_ISIN).toString(), KSPConstants.MICS_ELUS));

				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.US01_errorCode, "ELÜS Detayı tanımlanacak ISIN için giriş veya onay durumunda kayıt olmamalıdır.");

				if (!isinDetailLog.getOpStat().equals(USConstants.GIRIS)) {
					throw new KSPException(ErrorConstants.US19_errorCode, "Kaydın durumu OP_STAT='GR' olmalıdır.");
				}
				else {
					// Create new object
					ecIsinDetailNewObj = processIsinDetail(null, isinDetailLog);

					spIn.put(PARAM_KEY_ISLEM_TIPI, "TANIMLAMA");
				}
			}
			else {
				
				if (!isinDetailLog.getOpStat().equals(USConstants.GIRIS)) {
					throw new KSPException(ErrorConstants.US19_errorCode, "Kaydın durumu OP_STAT='GR' olmalıdır.");
				}
				else {
					ECIsinDetail ecIsinDetail = session.get(ECIsinDetail.class, isinDetailLog.getEcIsinDetail().getObjid());
					// Update current object
					processIsinDetail(ecIsinDetail, isinDetailLog);
					
					spIn.put(PARAM_KEY_ISLEM_TIPI, "GUNCELLEME");
				}
			}

			if (isinDetailLog.getOpType().equals(USConstants.OP_TYPE_UPDATE))
				isinDetailLog.setEcIsinDetail(session.get(ECIsinDetail.class, isinDetailLog.getEcIsinDetail().getObjid()));
			else
				isinDetailLog.setEcIsinDetail(ecIsinDetailNewObj);

			isinDetailLog.setOpStat(USConstants.ONAY);
			isinDetailLog.setOpDate(new MKKDateTime().getDateTime());
			isinDetailLog.setAppCancMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			session.update(isinDetailLog);
			session.flush();

			SP secSp = new SP();
			secSp.put(PARAM_KEY_ISIN, spIn.get(PARAM_KEY_ISIN));
			secSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			secSp = ServiceExecuter.execute(secSp);

			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put(PARAM_KEY_ISIN, spIn.getAsString(PARAM_KEY_ISIN));
			isinSP = ServiceExecuter.execute(isinSP);

			spIn.put(PARAM_KEY_SINIF                     , null == cClassOid ? null : (session.get(ECCommClass.class, cClassOid)).getClassCode());
			spIn.put(PARAM_KEY_GRUP_CIRCIRLAMA_BOY       , (null == cClassGrOid ? null : (session.get(ECCommGroup.class, cClassGrOid)).getGroupCode()));
			spIn.put(PARAM_KEY_TIP_CESIT_BOLGE           , (session.get(ECCommodityType.class, isinDetailLog.getCommTypeOid())).getCommCode());
			spIn.put(PARAM_KEY_MIN_TESLIM_MIKTARI        , (session.get(ECCommodityType.class, isinDetailLog.getCommTypeOid())).getMinimumAmount());
			spIn.put(PARAM_KEY_ISLEM_KATSAYISI           , (session.get(ECCommodityType.class, isinDetailLog.getCommTypeOid())).getCommOpCoefficient());
			spIn.put(PARAM_KEY_ALT_GRUP_ACIKLAMA         , null == cClassSubGrOid ? null : (session.get(ECCommSubGroup.class, cClassSubGrOid)).getSubGroupDesc());
			spIn.put(PARAM_KEY_OLCU_BIRIMI               , (session.get(ECCommodityType.class, isinDetailLog.getCommTypeOid())).getCommUnit());
			spIn.put(PARAM_KEY_SON_DEPOLAMA_TARIHI       , MKKDateTimeUtil.formatAsMKKDate(isinDetailLog.getLastDepositDate()));
			spIn.put(PARAM_KEY_HASAT_DONEMI              , isinDetailLog.getHarvestDate());
			spIn.put(PARAM_KEY_KIYMET_SINIFI             , secSp.getAsString(PARAM_KEY_SEC_CLASS_CODE));
			spIn.put(PARAM_KEY_KIYMET_SINIFI_ACIKLAMA    , secSp.getAsString(PARAM_KEY_SEC_CLASS_DESC));
			spIn.put(PARAM_KEY_KIYMET_TIPI               , isinSP.getAsString(PARAM_KEY_DET_CLASS_CODE));
			spIn.put(PARAM_KEY_ISIN_DESC                 , isinSP.getAsString(PARAM_KEY_DESCRIPTION));
			spIn.put(PARAM_KEY_KIYMET_TIPI_ACIKLAMA      , USUtil.getSecTypeByCode(isinSP.getAsString(PARAM_KEY_DET_CLASS_CODE)).getAsString(PARAM_KEY_SEC_TYPE_DESC));
			spIn.put(KSPConstants.MESSAGE_PARAM_PURPOSE  , USConstants.PURPOSE_EC_ISIN_DETAIL_NOTIF);
			spIn.put(PARAM_KEY_KIYMET_DURUMU			 , isinSP.getAsString(PARAM_KEY_KIYMET_DURUMU));

			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "İşlem başarılı şekilde gerçekleşmiştir.", true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>ELUS_REFUSE_ISIN_DETAIL <br>
	 * <b>Amac: </b>Elus isin detay giriş ve update işlemini iptal eden iptal servisi.
	 * 
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ELUS_REFUSE_ISIN_DETAIL)
	public SP refuseIsinDetail(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			USUtil.accessControlAskForPrivilage(spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER), 
					KSPConstants.ELUS, 
					USConstants.PURPOSE_ELUS_US15_CANCEL_ISIN_DETAIL,
					spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE),
					null);

			ECIsinDetailLog isinDetLogList =  session.get(ECIsinDetailLog.class, spIn.getAsString(PARAM_KEY_OBJID));
			isinDetLogList.setOpStat(USConstants.IPTAL);
			isinDetLogList.setOpDate(new MKKDateTime().getDateTime());
			isinDetLogList.setAppCancMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			session.update(isinDetLogList);
			session.flush();

			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, USConstants.SUCCESS, true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	private static ECIsinDetail processIsinDetail(ECIsinDetail ecIsinDetail, ECIsinDetailLog isinDetailLog) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			ECCommClass commClass        = null == isinDetailLog.getCommClassOid()    ? null : session.get(ECCommClass.class,    isinDetailLog.getCommClassOid());
			ECCommGroup commGroup        = null == isinDetailLog.getCommGroupOid()    ? null : session.get(ECCommGroup.class,    isinDetailLog.getCommGroupOid());
			ECCommSubGroup classSubGroup = null == isinDetailLog.getCommSubGroupOid() ? null : session.get(ECCommSubGroup.class, isinDetailLog.getCommSubGroupOid());
			
			if(ecIsinDetail == null) {
				ecIsinDetail = new ECIsinDetail();
				ecIsinDetail.setEcIsinDetailId(HibernateUtil.getSequenceValue(SEQ_EC_ISIN_DETAIL_ID));
				ecIsinDetail.setNetStockAmount(BigDecimal.ZERO);
				ecIsinDetail.setIsinCreationDate(new MKKDateTime().getDateTime());
			}
				
			ecIsinDetail.setBranch(session.get(ECBranch.class, isinDetailLog.getBranchOid()));
			ecIsinDetail.setCommClass(commClass);
			ecIsinDetail.setCommGroup(commGroup);
			ecIsinDetail.setCommSubGroup(classSubGroup);
			ecIsinDetail.setCommType( session.get(ECCommodityType.class, isinDetailLog.getCommTypeOid()));
			ecIsinDetail.setHarvestDate(isinDetailLog.getHarvestDate());
			ecIsinDetail.setIsinMic(session.get(IsinsMic.class, isinDetailLog.getIsinMicOid()));
			ecIsinDetail.setLastDepositDate(isinDetailLog.getLastDepositDate());
			ecIsinDetail.setOrigin(isinDetailLog.getOrigin());
			
			session.saveOrUpdate(ecIsinDetail);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return ecIsinDetail;
	}

}