package tr.com.mkk.ksp.erec;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecMapper;
import tr.com.mkk.ksp.erec.internal.ErecUtil;
import tr.com.mkk.ksp.erec.orm.GmsDesc;
import tr.com.mkk.ksp.erec.orm.GmsFlatDescription;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequest;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequestLog;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

@Component(name = MksComponent.Erec)
public class GS20 {

	@MksService(serviceName = MksServiceEnum.GS20_MAKE_NEW_REQUEST)
	public SP makeNewRequest(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			if (StringUtils.isEmpty(spIn.getAsString("FLAT_OID")))
				throw new KSPException(ErrorConstants.GS009_errorCode, "Kayıt listesi olmadığı için talep girilemez.");

			GmsFlatDescription flatInfo = session.get(GmsFlatDescription.class, spIn.getAsString("FLAT_OID"));

			spIn.put("FLAT_CERT_COUNT", flatInfo.getSertifikaAdedi());
			spIn.put("PROJECT_CODE", flatInfo.getProjectInfo().getProjectId());

			SP validateSP = validateSPForNewPrimaryObligationRequest(spIn);

			String msgIdOid = spIn.getAsString("MSG_ID_OID");
			String requestDate = spIn.getAsString("REQUEST_DATE");

			String accIdOid = validateSP.getAsString("ACC_OID");
			IsinsMic isinMic = session.get(IsinsMic.class, validateSP.getAsString("ISIN_MIC_OID"));
			Member memberInfo = CacheHelper.getCacheByOid(validateSP.getAsString("MBR_ID_OID"), Member.class);

			GmsPrimaryObligationRequest newRequest = new GmsPrimaryObligationRequest();
			newRequest.setAccIdOid(accIdOid);
			newRequest.setFlatInfo(flatInfo);
			newRequest.setIsinMicInfo(isinMic);
			newRequest.setMemberInfo(memberInfo);
			newRequest.setOpStat(KSPConstants.OP_STAT_GIRIS);
			if (StringUtils.isNotBlank(requestDate))
				newRequest.setRequestDate(MKKDateTimeUtil.parseDateWithHourMinuteFormattedString(requestDate));

			session.save(newRequest);
			session.flush();

			GmsPrimaryObligationRequestLog requestLog = ErecMapper.mapRequestToRequestMap(newRequest, msgIdOid, null);
			session.save(requestLog);
			session.flush();

			spOut.put("REQUEST_OID", newRequest.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	protected static SP validateSPForNewPrimaryObligationRequest(SP spIn) throws KSPException {
		SP spout = new SP();
		try {
			String accNo = spIn.getAsStringNotFound("ACC_NO");
			String accIdOid = spIn.getAsStringNotFound("ACC_OID");
			String userType = spIn.getAsString("SENDER_TYPE");
			String msgType = spIn.getAsString("TYPE");
			String msgFunc = spIn.getAsString("PURPOSE");
			String flatOid = spIn.getAsString("FLAT_OID");
			String mbrId = spIn.getAsString("MBR_ID");
			String isinCode = spIn.getAsString("ISIN_CODE");
			String projectCode = spIn.getAsString("PROJECT_CODE");
			String requestOid = spIn.getAsStringNotFound("REQUEST_OID");

			String accNoOid = "";
			String isinMicOid = "";
			String mbrIdOid = "";

			// OR40
			try {
				isinMicOid = ErecUtil.validateISIN(isinCode, KSPConstants.MICS_XIST, userType, msgType, msgFunc);
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.OR40_errorCode, "ISIN-MIC geçerli olmalıdır");
			}

			// 0R44
			try {
				mbrIdOid = ErecUtil.validateMember(userType, mbrId, msgType, msgFunc, KSPConstants.SENDER, null);
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.OR44_errorCode, "Üye geçerli olmalıdır.");
			}

			// OR46
			try {
				accNoOid = ErecUtil.validateAccount(userType, msgType, msgFunc, mbrId, accNo, accIdOid, KSPConstants.SENDER);
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.OR46_errorCode, "Hesap geçerli olmalıdır.");
			}

			Session session = HibernateUtil.getSession();

			// GS001
			Query<?> query = session.createQuery("select 1 from GmsPrimaryObligationRequest request where request.flatInfo.objid = :flatObjid and request.opStat = 'KO' ");
			query.setParameter("flatObjid", flatOid);

			if (query.iterate().hasNext())
				throw new KSPException(ErrorConstants.GS001_errorCode, "Daire için, ihraççı tarafından kabul onay yapılmış bir talep varsa, yeni bir talep iletilemez.");

			// GS002
			String secAddDefOid = new SecAdditionalDefModel().findByAddDefCode(KSPConstants.ADD_DEF_CODE_A).getObjid();
			String subAccSERB = new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid();
			long flatCertCount = spIn.get("FLAT_CERT_COUNT").toLong();
			if (ErecUtil.getBalance(mbrIdOid, accNoOid, isinMicOid, subAccSERB, secAddDefOid).compareTo(new BigDecimal(flatCertCount)) == -1)
				throw new KSPException(ErrorConstants.GS002_errorCode, "Bakiye, Daire Karşılığı Sertifika Adedinden büyük eşit olmalıdır.");

			// GS003
			String queryStr = "select 1 from GmsPrimaryObligationRequest request where request.flatInfo.objid = :flatObjid and request.memberInfo.mbrId = :mbrId and request.accIdOid = :accIdOid and request.opStat not in ('IP', 'IO', 'RO')";
			if (StringUtils.isNotEmpty(requestOid))
				queryStr += " and request.objid <> :requestOid";

			query = session.createQuery(queryStr);
			query.setParameter("flatObjid", flatOid);
			query.setParameter("mbrId", mbrId);
			query.setParameter("accIdOid", accNoOid);
			if (StringUtils.isNotEmpty(requestOid))
				query.setParameter("requestOid", requestOid);

			if (query.iterate().hasNext())
				throw new KSPException(ErrorConstants.GS003_errorCode, "Aynı daire için aynı Üye+Hesap için tekrar talep iletilemez.");

			// GS008
			String[] opStatList = new String[] { ErecConstants.OP_STAT_GIRIS_ONAY };
			GmsDesc isinDetail = ErecUtil.getGMSIsinDetails(projectCode, isinCode, opStatList, ErecConstants.OP_TYPE_AKTIF);
			if (isinDetail != null && isinDetail.getAsliEdimBitisTarihi() != null && MKKDateTimeUtil.isAfterDate(new MKKDateTime(), new MKKDateTime(isinDetail.getAsliEdimBitisTarihi())))
				throw new KSPException(ErrorConstants.GS008_errorCode, "Asli Edim Başvuru Bitiş Tarihi'nden sonra talep girişi veya onayı yapılamaz.");

			spout.put("ACC_OID", accNoOid);
			spout.put("MBR_ID_OID", mbrIdOid);
			spout.put("ISIN_MIC_OID", isinMicOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}
}