package tr.com.mkk.ksp.erec;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecUtil;
import tr.com.mkk.ksp.erec.orm.GmsFlatDescription;
import tr.com.mkk.ksp.erec.orm.GmsProjectDescription;
import tr.com.mkk.ksp.erec.orm.GmsProjectFlatLog;
import tr.com.mkk.ksp.securities.orm.Isin;

@Component(name = MksComponent.Erec)
public class GS12 implements ErrorConstants {

	/**
	 * GS12_FLAT_DEFINITION
	 * 
	 * Daire tanımlama Servisi
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.GS12_FLAT_DEFINITION)
	public SP newFlat(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String msgIdOid = spIn.getAsString("MSG_ID_OID");
			String projeKodu = spIn.getAsString("PROJE_KODU");
			String blok = spIn.getAsString("BLOK");
			String katNo = spIn.getAsString("KAT_NO");
			String daireNo = spIn.getAsString("DAIRE_NO");
			String brutMetre = spIn.getAsString("BRUT_METRE");
			String netMetre = spIn.getAsString("NET_METRE");
			String sertifikaAdedi = spIn.getAsString("SERTIFIKA_ADEDI");
			String isinCode = spIn.getAsString("ISIN_CODE");

			validateMember(spIn);
			// H049
			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put("ISIN", isinCode);

			isinSP = ServiceExecuter.execute(isinSP);
			if (isinSP.isEmpty()) {
				throw new KSPException(H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { isinCode });
			}

			// GS40
			GmsProjectDescription projectInfo = ErecUtil.getProjectInfo(projeKodu);
			if (projectInfo == null)
				throw new KSPException(ErrorConstants.GS40_errorCode, "Proje ile ISIN kodu tutarlı olmalıdır.");

			Query<?> query = session.createQuery("select 1 from GmsDesc project where project.isinOid = :isinOid and project.projeOid = :projectOid ");
			query.setParameter("isinOid", getIsinOid(isinCode));
			query.setParameter("projectOid", projectInfo.getObjid());

			if (query.list().size() == 0)
				throw new KSPException(ErrorConstants.GS40_errorCode, "Proje ile ISIN kodu tutarlı olmalıdır.");

			// GS41
			query = session.createQuery("select 1 from GmsFlatDescription flat, GmsDesc prjdesc where flat.projectInfo.objid = prjdesc.projeOid "
					+ " and flat.projectInfo.objid = :projectOid "
					+ " and flat.blok = :blok and flat.katNo = :katNo and flat.daireNo = :daireNo ");
			query.setParameter("blok", blok);
			query.setParameter("katNo", katNo);
			query.setParameter("daireNo", daireNo);
			query.setParameter("projectOid", projectInfo.getObjid());
			if (query.list().size() > 0)
				throw new KSPException(ErrorConstants.GS41_errorCode, " Proje, ISIN, Blok, Kat, Daire bazında kayıt olmamalıdır.");

			BigDecimal brutMtDecimal = new BigDecimal(brutMetre);
			BigDecimal netMtDecimal = new BigDecimal(netMetre);

			if (brutMtDecimal.compareTo(netMtDecimal) == 0 || brutMtDecimal.compareTo(netMtDecimal) == -1)
				throw new KSPException(ErrorConstants.GS42_errorCode, "Brüt metrekare, net metrekareden büyük olmalıdır.");

			GmsFlatDescription flat = new GmsFlatDescription();
			flat.setProjectInfo(projectInfo);
			flat.setBlok(blok);
			flat.setDaireNo(daireNo);
			flat.setKatNo(katNo);
			flat.setBrutMetre(new BigDecimal(brutMetre));
			flat.setNetMetre(new BigDecimal(netMetre));
			flat.setRezerveDurumu("N");
			flat.setIsinOid(getIsinOid(isinCode));
			flat.setSertifikaAdedi(new BigDecimal(sertifikaAdedi));
			flat.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(flat);
			session.flush();

			GmsProjectFlatLog projectLog = new GmsProjectFlatLog();

			projectLog.setProjectId(projectInfo.getProjectId());
			projectLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			projectLog.setMsdIdOid(msgIdOid);
			projectLog.setFlatProjectOid(flat.getObjid());
			projectLog.setBlok(blok);
			projectLog.setDaireNo(daireNo);
			projectLog.setKatNo(katNo);
			projectLog.setBrutMetre(new BigDecimal(brutMetre));
			projectLog.setNetMetre(new BigDecimal(netMetre));
			projectLog.setSertifikaAdedi(new BigDecimal(sertifikaAdedi));
			projectLog.setOpDate(new MKKDateTime().getDateTime());
			projectLog.setOpType(ErecConstants.OP_TYPE_INSERT);

			session.save(projectLog);
			session.flush();

			ErecUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.GS12_UPDATE_FLAT)
	public SP updateFlat(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String msgIdOid = spIn.getAsString("MSG_ID_OID");
			String projeKodu = spIn.getAsString("PROJECT_ID");
			String blok = spIn.getAsString("BLOCK");
			String daireNo = spIn.getAsString("FLAT_NO");
			String katNo = spIn.getAsString("FLOOR_NO");
			String brutMetre = spIn.getAsString("GROSS_M2");
			String netMetre = spIn.getAsString("NET_M2");
			String sertifikaAdedi = spIn.getAsString("CERTIFICATE_COUNT");
			String flatOid = spIn.getAsString("FLAT_OID");
			String isinCode = spIn.getAsString("ISIN_CODE");

			validateMember(spIn);

			// GS41

			Query<?> query = session.createQuery("select 1 from GmsFlatDescription flat, GmsDesc prjdesc where flat.projectInfo.objid = prjdesc.projeOid "
					+ " and flat.projectInfo.objid = :projectOid "
					+ " and flat.blok = :blok and flat.katNo = :katNo "
					+ " and flat.daireNo = :daireNo "
					+ " and flat.objid != :flatOid");
			query.setParameter("blok", blok);
			query.setParameter("katNo", katNo);
			query.setParameter("daireNo", daireNo);
			query.setParameter("projectOid", ErecUtil.getProjectInfo(projeKodu).getObjid());
			query.setParameter("flatOid", flatOid);

			if (query.list().size() > 0)
				throw new KSPException(ErrorConstants.GS41_errorCode, " Proje, ISIN, Blok, Kat, Daire bazında kayıt olmamalıdır.");

			// GS42
			BigDecimal brutMtDecimal = new BigDecimal(brutMetre);
			BigDecimal netMtDecimal = new BigDecimal(netMetre);

			if (brutMtDecimal.compareTo(netMtDecimal) == 0 || brutMtDecimal.compareTo(netMtDecimal) == -1)
				throw new KSPException(ErrorConstants.GS42_errorCode, "Brüt metrekare, net metrekareden büyük olmalıdır.");

			// GS43
			query = session.createQuery("select 1 from GmsPrimaryObligationRequest request where request.flatInfo.objid = :flatObjid and request.opStat <> 'IP' ");
			query.setParameter("flatObjid", flatOid);

			if (query.list().size() > 0)
				throw new KSPException(ErrorConstants.GS43_errorCode, "Asli Edim talep bilgisi iletilmemiş olmalıdır.");

			// GS44
			query = session.createQuery("select 1 from GmsFlatDescription flat where flat.objid = :flatOid ");
			query.setParameter("flatOid", flatOid);

			if (query.list().size() == 0)
				throw new KSPException(ErrorConstants.GS44_errorCode, " Proje, ISIN, Blok, Kat, Daire bazında kayıt olmalıdır.");

			GmsFlatDescription flat = new GmsFlatDescription();

			GmsProjectDescription projectInfo = ErecUtil.getProjectInfo(projeKodu);

			flat.setProjectInfo(projectInfo);
			flat.setBlok(blok);
			flat.setRezerveDurumu("N");
			flat.setDaireNo(daireNo);
			flat.setKatNo(katNo);

			flat.setBrutMetre(new BigDecimal(brutMetre));
			flat.setNetMetre(new BigDecimal(netMetre));
			flat.setSertifikaAdedi(new BigDecimal(sertifikaAdedi));
			flat.setObjid(flatOid);
			flat.setIsinOid(getIsinOid(isinCode));
			flat.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.update(flat);
			session.flush();

			GmsProjectFlatLog projectLog = new GmsProjectFlatLog();

			projectLog.setProjectId(projectInfo.getProjectId());
			projectLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			projectLog.setMsdIdOid(msgIdOid);
			projectLog.setFlatProjectOid(flat.getObjid());
			projectLog.setBlok(blok);
			projectLog.setDaireNo(daireNo);
			projectLog.setKatNo(katNo);
			projectLog.setBrutMetre(new BigDecimal(brutMetre));
			projectLog.setNetMetre(new BigDecimal(netMetre));
			projectLog.setSertifikaAdedi(new BigDecimal(sertifikaAdedi));
			projectLog.setOpDate(new MKKDateTime().getDateTime());
			projectLog.setOpType(ErecConstants.OP_TYPE_UPDATE);

			session.save(projectLog);
			session.flush();

			ErecUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);

			return spIn;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spIn;
	}

	/**
	 * Daire bilgilerini siler.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.GS12_DELETE_FLAT)
	public SP deleteFlat(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String msgIdOid = spIn.getAsString("MSG_ID_OID");
			String flatOid = spIn.getAsString("FLAT_OID");

			// GS43
			Query<?> query = session.createQuery("select 1 from GmsPrimaryObligationRequest request where request.flatInfo.objid = :flatObjid and request.opStat <> 'IP' ");
			query.setParameter("flatObjid", flatOid);

			if (!query.list().isEmpty())
				throw new KSPException(ErrorConstants.GS43_errorCode, "Asli Edim talep bilgisi iletilmemiş olmalıdır.");

			// GS44
			query = session.createQuery("select 1 from GmsFlatDescription flat where flat.objid = :flatOid ");
			query.setParameter("flatOid", flatOid);

			if (query.list().size() == 0)
				throw new KSPException(ErrorConstants.GS44_errorCode, " Proje, ISIN, Blok, Kat, Daire bazında kayıt olmalıdır.");

			validateMember(spIn);

			GmsFlatDescription flat = session.get(GmsFlatDescription.class, flatOid);

			flat.setProjectInfo(flat.getProjectInfo());
			flat.setRecordStatus(KSPConstants.STATUS_DELETED);

			session.update(flat);
			session.flush();

			GmsProjectFlatLog projectLog = new GmsProjectFlatLog();

			projectLog.setProjectId(flat.getProjectInfo().getProjectId());
			projectLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			projectLog.setMsdIdOid(msgIdOid);
			projectLog.setFlatProjectOid(flat.getObjid());
			projectLog.setBlok(flat.getBlok());
			projectLog.setDaireNo(flat.getDaireNo());
			projectLog.setKatNo(flat.getKatNo());
			projectLog.setBrutMetre(flat.getBrutMetre());
			projectLog.setNetMetre(flat.getNetMetre());
			projectLog.setSertifikaAdedi(flat.getSertifikaAdedi());
			projectLog.setOpDate(new MKKDateTime().getDateTime());
			projectLog.setOpType(ErecConstants.OP_TYPE_DELETE);

			session.save(projectLog);
			session.flush();

			ErecUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spIn;
	}

	protected static void validateMember(SP spIn) throws KSPException {
		SP spout = new SP();
		// TODO Auto-generated method stub
		// String accNo = spIn.getAsStringOrEmpty("ACC_NO");
		// String accIdOid = spIn.getAsStringOrEmpty("ACC_OID");
		String userType = spIn.getAsString("SENDER_TYPE");
		String msgType = spIn.getAsString("TYPE");
		String msgFunc = spIn.getAsString("PURPOSE");
		String mbrId = spIn.getAsString("MBR_ID");

		String mbrIdOid = null;
		// String accNoOid = null;

		// 0R44
		try {
			mbrIdOid = ErecUtil.validateMember(userType, mbrId, msgType, msgFunc, KSPConstants.SENDER, null);
		}
		catch (KSPException e) {
			throw new KSPException(ErrorConstants.OR44_errorCode, "Üye geçerli olmalıdır.");
		}

		/*
		 * // OR46 try { accNoOid = ErecUtil.validateAccount(userType, msgType, msgFunc, mbrId, accNo, accIdOid, KSPConstants.SENDER); } catch (KSPException e) { throw new
		 * KSPException(ErrorConstants.OR44_errorCode, "Hesap geçerli olmalıdır."); }
		 */
		// spout.put("ACC_OID", accNoOid);
		spout.put("MBR_ID_OID", mbrIdOid);
	}

	@SuppressWarnings("unchecked")
	public static String getIsinOid(String isinCode) throws CSException {
		Isin isin = null;
		try {
			Query<Isin> query = null;
			Session session = HibernateUtil.getSession();

			query = session.createQuery(
					"select isin " +
							"from Isin as isin " +
							"where isin.isin = :isinCode");

			query.setParameter("isinCode", isinCode);

			List<Isin> IsinList = query.list();

			if (IsinList.size() > 0)
				isin = (Isin) IsinList.get(0);
			else
				throw new KSPException("Isın bulunamadı!");

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return isin.getObjid();
	}

	/**
	 * GMS Service tarafından kullanılmaktadır.
	 * 
	 * @param spIn
	 * @return returnSP
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.GS12_GET_FLAT_LIST)
	public SP getFlatList(SP spIn) throws KSPException {
		String projectCode = spIn.getAsStringNotFound("PROJECT_CODE");
		String block = spIn.getAsStringNotFound("BLOCK");

		SP spOut = ErecUtil.getFlatInfoList(projectCode, null, block, null, false);
		spOut.put("SUCCESS", "1");

		return spOut;
	}

	@RemoteService
	@MksService(serviceName = MksServiceEnum.GS12_GET_BLOCK_LIST)
	public SP getBlockList(SP spIn) throws KSPException {
		String projectCode = spIn.getAsStringNotFound("PROJECT_CODE");

		SP spOut = ErecUtil.getBlockList(projectCode);
		spOut.put("SUCCESS", "1");

		return spOut;
	}

}