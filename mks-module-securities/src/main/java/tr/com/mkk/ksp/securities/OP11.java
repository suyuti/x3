package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPUR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_ENT_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERIES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERIES_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TERTIBI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TERTIPGRUBU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;

import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.OpposeConstants;
import tr.com.mkk.ksp.securities.internal.OpposeUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Denomination;
import tr.com.mkk.ksp.securities.orm.Oppose;
import tr.com.mkk.ksp.securities.orm.OpposeEntry;
import tr.com.mkk.ksp.securities.orm.OpposesLog;

/**
 * Oppose Kayıt bildirimleri
 * 
 * @author toner
 *
 */
@Component(name = MksComponent.Securities)
public class OP11 {

	/**
	 * <b>Servis adi: </b>OPPOSE_CANCEL_OPPOSE <br>
	 * <b>Amac: </b>Oppose İptal İşlemini gerçekleştiren servistir.
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OPPOSE_CANCEL_OPPOSE)
	public SP cancelOppose(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			String msgIdOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			String opEntObjid = spin.getAsString(PARAM_KEY_OP_ENT_OBJID);

			OpposeEntry opEnt = session.get(OpposeEntry.class, opEntObjid);
			/**
			 * İptal edilmek istenen kaydın durumu GR olmalıdır.
			 */
			if (!OpposeConstants.STAT_CODE_GIRIS.equals(opEnt.getOpStat()))
				throw new KSPException(ErrorConstants.OP017_errorCode, "Opposes_Entries tablosunda kaydın durum kodu (OP_STAT)=GR olmalıdır.");

			opEnt.setOpStat(OpposeConstants.STAT_CODE_IPTAL);
			opEnt.setAppMsgIdOid(msgIdOid);
			session.update(opEnt);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spout;
	}

	/**
	 * <b>Servis adi: </b>OPPOSE_APPROVE_OPPOSE <br>
	 * <b>Amac: </b>Oppose onaylama işlemini gerçekleştiren servistir.
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OPPOSE_APPROVE_OPPOSE)
	public SP approveOppose(SP spin) throws KSPException {

		Session session = null;
		SP spout = null;
		try {
			session = HibernateUtil.getSession();

			String mbrId = spin.getAsString("MBR_ID");
			String isin = spin.getAsString("ISIN");
			String invAccId = spin.getAsString("INV_ACC_NO");
			String msgType = spin.getAsString("TYPE");
			String msgFunction = spin.getAsString("PURPOSE");
			String userType = spin.getAsString("SENDER_TYPE");
			String msgIdOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			String opEntObjid = spin.getAsString(PARAM_KEY_OP_ENT_OBJID);
			String currCode = spin.getAsString("CURR_CODE");
			String addDefCode = spin.getAsString("ADD_DEF_CODE");

			/**
			 * Kıymet Kontrolleri yapılır.
			 */
			SP isinSp = new SP();
			isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSp.put("ISIN", isin);
			isinSp = ServiceExecuter.execute(isinSp);
			if (!isinSp.existsKey("ISIN_OID")) {
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { isin });
			}

			/**
			 * Kurum kodu iletilmişse Üye kontrolü yapılır.
			 */
			SP sdrMember = new SP();
			if (!mbrId.equals("")) {
				sdrMember.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				sdrMember.put(PARAM_KEY_MEMBER_ID, mbrId);
				sdrMember.put(PARAM_KEY_USER_TYPE, userType);
				sdrMember.put(PARAM_KEY_MSG_TYPE, msgType);
				sdrMember.put(PARAM_KEY_MSG_FUNCTION, msgFunction);
				sdrMember.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.SENDER);
				sdrMember.put(PARAM_KEY_MIC_CODE, "");
				SP senderMemberValidSPout = ServiceExecuter.execute(sdrMember);
				sdrMember.putAll(senderMemberValidSPout);
			}

			/**
			 * Hesap geçerlilik kontrolü yapılır.
			 */
			SP ownerAcc = new SP();
			if (!invAccId.equals("") && !mbrId.equals("")) {
				ownerAcc.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				ownerAcc.put(PARAM_KEY_MEMBER_ID, mbrId);
				ownerAcc.put("ACC_NO", invAccId);
				ownerAcc.put(PARAM_KEY_MIC_CODE, "");
				ownerAcc.put(PARAM_KEY_USER_TYPE, userType);
				ownerAcc.put(PARAM_KEY_MSG_TYPE, msgType);
				ownerAcc.put(PARAM_KEY_MSG_FUNCTION, msgFunction);
				ownerAcc.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.RECEIVER);
				SP accountSPout = ServiceExecuter.execute(ownerAcc);
				ownerAcc.putAll(accountSPout);
			}
			OpposeEntry opEnt = session.get(OpposeEntry.class, opEntObjid);

			// her bir küpür lotu için kontroller yapılmaktadır
			SP denomSp = new SP();
			denomSp.put("ISIN", isin);
			denomSp.put("START_SERIAL_NO", opEnt.getDenStartSerialNo());
			denomSp.put("END_SERIAL_NO", opEnt.getDenEndSerialNo());
			if (null != opEnt.getDenSeries())
				denomSp.put(PARAM_KEY_SERIES, opEnt.getDenSeries());
			else
				denomSp.put(PARAM_KEY_SERIES, "");
			if (null != opEnt.getDenSeriesGroup())
				denomSp.put(PARAM_KEY_SERIES_GROUP, opEnt.getDenSeriesGroup());
			else
				denomSp.put(PARAM_KEY_SERIES_GROUP, "");
			denomSp.put(PARAM_KEY_KUPUR, opEnt.getDenKupur());
			denomSp.put("NOMINEE_BEARER", opEnt.getDenNomineeBearer());
			denomSp.put("DIVIDENT_COUPON_NO", opEnt.getDenDividentCouponNo());
			denomSp.put("PREEMPTIVE_COUPON_NO", opEnt.getDenPreemptiveCouponNo());
			denomSp.put("OPP_REF_NO", opEnt.getOpposeRefNo());
			denomSp.put("ADD_DEF_OID", opEnt.getAddDefOid());
			denomSp.put("CURR_CODE_OID", opEnt.getDenCurrCodeOid());

			Denomination relatedDen = SecuritiesUtil._getDenominationInfoForOppose(denomSp);

			if (relatedDen == null) {
				throw new KSPException(ErrorConstants.H151_errorCode,
						"Seri numarası + Tertibi + Tertib grubu + küpür + adet + H/N + Temettü kupon numarası +rüçhan kupon numarası sistemde tanımlı olmalıdır");
			}
			if (!OpposeConstants.STAT_CODE_GIRIS.equals(opEnt.getOpStat()))
				throw new KSPException(ErrorConstants.OP017_errorCode, "OP017");
			// İşlem tipi Normalden Opposeye ya da Normalden İptale ise Kıymet
			// Durumu Normal olmalıdır
			if (OpposeConstants.PROCESS_TYPE_GIRIS.equals(opEnt.getOpType())) {
				if (!OpposeConstants.STAT_CODE_FOR_DENOM_NORMAL.equals(relatedDen.getPaymentBanStat()))
					throw new KSPException(ErrorConstants.OP010_errorCode, "İşlem durumu Normalden Opposeye veya Normalden İptale ise Denominations tablosunda kaydın kıymet durumu Normal (PAYMENT_BAN_STAT=N) olmalıdır.");
			}
			else if (OpposeConstants.PROCESS_TYPE_CIKIS.equals(opEnt.getOpType())) {
				if (!OpposeConstants.STAT_CODE_FOR_DENOM_OPPOSE.equals(relatedDen.getPaymentBanStat()))
					throw new KSPException(ErrorConstants.OP011_errorCode, "İşlem durumu Opposeden Normale veya Opposeden İptale ise Denominations tablosunda kaydın kıymet durumu Oppose (PAYMENT_BAN_STAT=O) olmalıdır.");
			}
			else if (OpposeConstants.PROCESS_TYPE_DUZELTME.equals(opEnt.getOpType())) {
				if (OpposeConstants.STAT_CODE_FOR_DENOM_NORMAL.equals(opEnt.getSecStat())
						&& !OpposeConstants.STAT_CODE_FOR_DENOM_NORMAL.equals(relatedDen.getPaymentBanStat()))
					throw new KSPException(ErrorConstants.OP010_errorCode, "İşlem durumu Normalden Opposeye veya Normalden İptale ise Denominations tablosunda kaydın kıymet durumu Normal (PAYMENT_BAN_STAT=N) olmalıdır.");
				if (OpposeConstants.STAT_CODE_FOR_DENOM_OPPOSE.equals(opEnt.getSecStat())
						&& !OpposeConstants.STAT_CODE_FOR_DENOM_OPPOSE.equals(relatedDen.getPaymentBanStat()))
					throw new KSPException(ErrorConstants.OP011_errorCode, "İşlem durumu Opposeden Normale veya Opposeden İptale ise Denominations tablosunda kaydın kıymet durumu Oppose (PAYMENT_BAN_STAT=O) olmalıdır.");
				if (OpposeConstants.STAT_CODE_FOR_DENOM_IPTAL.equals(opEnt.getSecStat())
						&& !OpposeConstants.STAT_CODE_FOR_DENOM_IPTAL.equals(relatedDen.getPaymentBanStat()))
					throw new KSPException(ErrorConstants.OP016_errorCode, "OP016");
			}

			SP serviceSP = new SP();
			serviceSP.putAll(spin);
			serviceSP.put("ISIN", isin);
			serviceSP.put("EKTANIMKODU", addDefCode);
			serviceSP.put("ILKSERINO", opEnt.getDenStartSerialNo());
			serviceSP.put("SONSERINO", opEnt.getDenEndSerialNo());
			if (null != opEnt.getDenSeries())
				serviceSP.put(PARAM_KEY_TERTIBI, opEnt.getDenSeries());
			else
				serviceSP.put(PARAM_KEY_TERTIBI, "");
			if (null != opEnt.getDenSeriesGroup())
				serviceSP.put(PARAM_KEY_TERTIPGRUBU, opEnt.getDenSeriesGroup());
			else
				serviceSP.put(PARAM_KEY_TERTIPGRUBU, "");
			serviceSP.put(PARAM_KEY_KUPUR, opEnt.getDenKupur());
			serviceSP.put("ADET", opEnt.getDenAmount());
			serviceSP.put("NAMA_HAMILINE", opEnt.getDenNomineeBearer());
			serviceSP.put("TEMETTUKUPONNO", opEnt.getDenDividentCouponNo());
			serviceSP.put("RUCHANKUPONNO", opEnt.getDenPreemptiveCouponNo());
			serviceSP.put("IPTALDURUMU", relatedDen.getCancelStat());
			serviceSP.put("IMHADURUMU", relatedDen.getDestructionStat());
			serviceSP.put("KAYDILESMEDURUMU", relatedDen.getDematerializationStat());
			serviceSP.put("SPKKAYITDURUMU", relatedDen.getCmbRecStat());
			serviceSP.put("OPPOSEDURUMU", opEnt.getSecStat());
			serviceSP.put("ORDER_INDEX", 0);
			serviceSP.put("PARABIRIMI", currCode);
			serviceSP.put("NEW_REF_NO", opEnt.getOpposeRefNo());
			serviceSP.put("NEW_SEC_STAT", opEnt.getSecStat());
			serviceSP.put("COURT_NAME", opEnt.getCourtName());
			serviceSP.put("FILE_NO", opEnt.getFileNo());
			serviceSP.put("NOTIF_DATE", opEnt.getNotifDate());
			serviceSP.put("TOTAL_AMOUNT", opEnt.getTotalAmount());
			serviceSP.put("MSG_ID_OID", msgIdOid);
			serviceSP.put("MBR_ID_OID", opEnt.getMbrIdOid());
			serviceSP.put("INV_ACC_ID_OID", opEnt.getInvAccIdOid());
			serviceSP.put("OP_TYPE", opEnt.getOpType());

			/**
			 * Oppose tablosunda girilen bilgilere ait bir kayıt varsa kupür tablosunda olduğu gibi bölme işlemi yapılır. Bunun için updateOppose metodu çağırılır. Eğer kayıt varsa ve işlem yapılmışsa
			 * SP içinde OPPOSE_ID_OID gönderilir.
			 */
			spout = OpposeUtil.updateOppose(serviceSP);
			String opposeOid = "";
			if (!spout.existsKey("OPPOSE_OID")) {
				// gelen oppose bilgileri oppose listesine kaydediliyor
				Oppose oppose = new Oppose();
				oppose.setAddDefOid(opEnt.getAddDefOid());
				oppose.setCourtName(opEnt.getCourtName());
				oppose.setInvAccIdOid(opEnt.getInvAccIdOid());
				oppose.setIsinOid(opEnt.getIsinOid());
				oppose.setMbrIdOid(opEnt.getMbrIdOid());
				oppose.setNotificationDate(opEnt.getNotifDate());
				oppose.setTotalAmount(opEnt.getTotalAmount());
				oppose.setFileNo(opEnt.getFileNo());
				oppose.setOpposeRefNo(opEnt.getOpposeRefNo());
				oppose.setMsgIdOid(msgIdOid);
				oppose.setDenStartSerialNo(opEnt.getDenStartSerialNo());
				oppose.setDenEndSerialNo(opEnt.getDenEndSerialNo());
				oppose.setDenSeries(opEnt.getDenSeries());
				oppose.setDenSeriesGroup(opEnt.getDenSeriesGroup());
				oppose.setDenKupur(opEnt.getDenKupur());
				oppose.setDenAmount(opEnt.getDenAmount());
				oppose.setDenNomineeBearer(opEnt.getDenNomineeBearer());
				oppose.setDenDividentCouponno(opEnt.getDenDividentCouponNo());
				oppose.setDenPreemptiveCouponno(opEnt.getDenPreemptiveCouponNo());
				oppose.setDenCurrCodeOid(opEnt.getDenCurrCodeOid());
				oppose.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				oppose.setStatCode(opEnt.getOpType());
				oppose.setSecStat(opEnt.getSecStat());
				session.save(oppose);

				OpposesLog opposeLog = new OpposesLog();
				opposeLog.setCourtName(opEnt.getCourtName());
				opposeLog.setFileNo(opEnt.getFileNo());
				if (!invAccId.equals(""))
					opposeLog.setInvAccIdOid(ownerAcc.getAsString("ACC_OID"));
				if (!mbrId.equals(""))
					opposeLog.setMbrIdOid(sdrMember.getAsString("MBR_OID"));
				opposeLog.setNotificationDate(opEnt.getNotifDate());
				opposeLog.setOpposeRefNo(opEnt.getOpposeRefNo());
				opposeLog.setStatCode(opEnt.getOpType());
				opposeLog.setSecStat(opEnt.getSecStat());
				opposeLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(opposeLog);
				opposeOid = oppose.getObjid();
			}
			else {
				opposeOid = spout.getAsString("OPPOSE_OID");
			}
			/**
			 * Oppose_entries tablosundaki kaydın durumu güncellenir
			 */
			opEnt.setOpStat(OpposeConstants.STAT_CODE_ONAY);
			opEnt.setAppMsgIdOid(msgIdOid);
			session.update(opEnt);
			session.flush();

			/**
			 * Denominations tablosu güncelleme ve gerekiyorsa kupür bölme işlemi gerçekleştirilir.
			 */
			serviceSP.setServiceName(MksServiceEnum.SECURITIES_OPPOSE_UPDATE_DENOMINATION);
			serviceSP.put("OPPOSE_ID_OID", opposeOid);
			serviceSP.put("KIYMETDURUMUACIKLAMA", opEnt.getCourtName().trim() + " - " + opEnt.getFileNo().trim());
			serviceSP.put("HAMILMINAMILMI", opEnt.getDenNomineeBearer());
			ServiceExecuter.execute(serviceSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>OPPOSE_APPROVE_OPPOSE <br>
	 * <b>Amac: </b>Oppose onaylama işlemini gerçekleştiren servistir.
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OPPOSE_APPROVE_UPDATE)
	public SP approveUpdateOppose(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			String mbrId = spin.getAsString("MBR_ID");
			String isin = spin.getAsString("ISIN");
			String invAccId = spin.getAsString("INV_ACC_NO");
			String msgType = spin.getAsString("TYPE");
			String msgFunction = spin.getAsString("PURPOSE");
			String userType = spin.getAsString("SENDER_TYPE");
			String msgIdOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			String opEntObjid = spin.getAsString(PARAM_KEY_OP_ENT_OBJID);
			String currCode = spin.getAsString("CURR_CODE");
			String addDefCode = spin.getAsString("ADD_DEF_CODE");

			/**
			 * Kurum kodu iletilmişse Üye kontrolü yapılır.
			 */
			SP sdrMember = new SP();
			if (!mbrId.equals("")) {
				sdrMember.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				sdrMember.put(PARAM_KEY_MEMBER_ID, mbrId);
				sdrMember.put(PARAM_KEY_USER_TYPE, userType);
				sdrMember.put(PARAM_KEY_MSG_TYPE, msgType);
				sdrMember.put(PARAM_KEY_MSG_FUNCTION, msgFunction);
				sdrMember.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.SENDER);
				sdrMember.put(PARAM_KEY_MIC_CODE, "");
				SP senderMemberValidSPout = ServiceExecuter.execute(sdrMember);
				sdrMember.putAll(senderMemberValidSPout);
			}

			/**
			 * Hesap geçerlilik kontrolü yapılır.
			 */
			SP ownerAcc = new SP();
			if (!invAccId.equals("") && !mbrId.equals("")) {
				ownerAcc.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				ownerAcc.put(PARAM_KEY_MEMBER_ID, mbrId);
				ownerAcc.put("ACC_NO", invAccId);
				ownerAcc.put(PARAM_KEY_MIC_CODE, "");
				ownerAcc.put(PARAM_KEY_USER_TYPE, userType);
				ownerAcc.put(PARAM_KEY_MSG_TYPE, msgType);
				ownerAcc.put(PARAM_KEY_MSG_FUNCTION, msgFunction);
				ownerAcc.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.RECEIVER);
				SP accountSPout = ServiceExecuter.execute(ownerAcc);
				ownerAcc.putAll(accountSPout);
			}

			OpposeEntry opEnt = session.get(OpposeEntry.class, opEntObjid);

			/**
			 * Onaylanmak istenen kaydın durumu GR olmalıdır.
			 */
			if (!OpposeConstants.STAT_CODE_GIRIS.equals(opEnt.getOpStat()))
				throw new KSPException(ErrorConstants.OP017_errorCode, "OP017");

			List opList = OpposeUtil.getOpposeByRefNo(opEnt.getOpposeRefNo());
			for (int i = 0; i < opList.size(); i++) {
				Oppose opp = (Oppose) opList.get(i);
				// her bir küpür lotu için kontroller yapılmaktadır
				SP denomSp = new SP();
				denomSp.put("ISIN", isin);
				denomSp.put("START_SERIAL_NO", opp.getDenStartSerialNo());
				denomSp.put("END_SERIAL_NO", opp.getDenEndSerialNo());
				if (null != opp.getDenSeries())
					denomSp.put(PARAM_KEY_SERIES, opp.getDenSeries());
				else
					denomSp.put(PARAM_KEY_SERIES, "");
				if (null != opp.getDenSeriesGroup())
					denomSp.put(PARAM_KEY_SERIES_GROUP, opEnt.getDenSeriesGroup());
				else
					denomSp.put(PARAM_KEY_SERIES_GROUP, "");
				denomSp.put(PARAM_KEY_KUPUR, opp.getDenKupur());
				denomSp.put("NOMINEE_BEARER", opp.getDenNomineeBearer());
				denomSp.put("DIVIDENT_COUPON_NO", opp.getDenDividentCouponno());
				denomSp.put("PREEMPTIVE_COUPON_NO", opp.getDenPreemptiveCouponno());
				denomSp.put("OPP_REF_NO", opp.getOpposeRefNo());
				denomSp.put("ADD_DEF_OID", opp.getAddDefOid());
				denomSp.put("CURR_CODE_OID", opp.getDenCurrCodeOid());

				Denomination relatedDen = SecuritiesUtil._getDenominationInfoForOppose(denomSp);

				if (relatedDen == null) {
					throw new KSPException(ErrorConstants.H151_errorCode, "H151");
				}
				if (OpposeConstants.STAT_CODE_FOR_DENOM_NORMAL.equals(opEnt.getSecStat())
						&& !OpposeConstants.STAT_CODE_FOR_DENOM_NORMAL.equals(relatedDen.getPaymentBanStat()))
					throw new KSPException(ErrorConstants.OP010_errorCode, "OP010");
				if (OpposeConstants.STAT_CODE_FOR_DENOM_OPPOSE.equals(opEnt.getSecStat())
						&& !OpposeConstants.STAT_CODE_FOR_DENOM_OPPOSE.equals(relatedDen.getPaymentBanStat()))
					throw new KSPException(ErrorConstants.OP011_errorCode, "OP011");
				if (OpposeConstants.STAT_CODE_FOR_DENOM_IPTAL.equals(opEnt.getSecStat())
						&& !OpposeConstants.STAT_CODE_FOR_DENOM_IPTAL.equals(relatedDen.getPaymentBanStat()))
					throw new KSPException(ErrorConstants.OP016_errorCode, "OP016");

				OpposeUtil.createOpposeLog(opp, SecuritiesConstants.LOG_STATUS_PASIF);

				EntityUtil.lockObjectWithNoWaitByServiceCall(opp);
				
				opp.setCourtName(opEnt.getCourtName());
				opp.setAddDefOid(opEnt.getAddDefOid());
				opp.setInvAccIdOid(opEnt.getInvAccIdOid());
				opp.setMbrIdOid(opEnt.getMbrIdOid());
				opp.setNotificationDate(opEnt.getNotifDate());
				opp.setFileNo(opEnt.getFileNo());
				opp.setMsgIdOid(msgIdOid);
				opp.setStatCode(opEnt.getOpType());
				EntityUtil.saveOrUpdateEntity(opp);
				session.flush();
				OpposeUtil.createOpposeLog(opp, SecuritiesConstants.LOG_STATUS_ACTIVE);

				/**
				 * Denominations tablosu güncelleme ve gerekiyorsa kupür bölme işlemi gerçekleştirilir.
				 */
				SP serviceSP = new SP();
				serviceSP.putAll(spin);
				serviceSP.put("ISIN", isin);
				serviceSP.put("EKTANIMKODU", addDefCode);
				serviceSP.put("ILKSERINO", opp.getDenStartSerialNo());
				serviceSP.put("SONSERINO", opp.getDenEndSerialNo());
				if (null != opp.getDenSeries())
					serviceSP.put(PARAM_KEY_TERTIBI, opp.getDenSeries());
				else
					serviceSP.put(PARAM_KEY_TERTIBI, "");
				if (null != opp.getDenSeriesGroup())
					serviceSP.put(PARAM_KEY_TERTIPGRUBU, opp.getDenSeriesGroup());
				else
					serviceSP.put(PARAM_KEY_TERTIPGRUBU, "");
				serviceSP.put(PARAM_KEY_KUPUR, opp.getDenKupur());
				serviceSP.put("ADET", opp.getDenAmount());
				serviceSP.put("HAMILMINAMILMI", opp.getDenNomineeBearer());
				serviceSP.put("TEMETTUKUPONNO", opp.getDenDividentCouponno());
				serviceSP.put("RUCHANKUPONNO", opp.getDenPreemptiveCouponno());
				serviceSP.put("IPTALDURUMU", relatedDen.getCancelStat());
				serviceSP.put("IMHADURUMU", relatedDen.getDestructionStat());
				serviceSP.put("KAYDILESMEDURUMU", relatedDen.getDematerializationStat());
				serviceSP.put("SPKKAYITDURUMU", relatedDen.getCmbRecStat());
				serviceSP.put("OPPOSEDURUMU", opp.getSecStat());
				serviceSP.put("ORDER_INDEX", 0);
				serviceSP.put("PARABIRIMI", currCode);
				serviceSP.put("COURT_NAME", opEnt.getCourtName());
				serviceSP.put("FILE_NO", opEnt.getFileNo());
				serviceSP.put("NOTIF_DATE", opEnt.getNotifDate());
				serviceSP.put("TOTAL_AMOUNT", opp.getTotalAmount());
				serviceSP.put("MSG_ID_OID", msgIdOid);
				serviceSP.put("MBR_ID_OID", opEnt.getMbrIdOid());
				serviceSP.put("INV_ACC_ID_OID", opEnt.getInvAccIdOid());
				serviceSP.put("OP_TYPE", opEnt.getOpType());
				serviceSP.setServiceName(MksServiceEnum.SECURITIES_OPPOSE_UPDATE_DENOMINATION);
				serviceSP.put("OPPOSE_ID_OID", opp.getObjid());
				serviceSP.put("KIYMETDURUMUACIKLAMA", opEnt.getCourtName().trim() + " - " + opEnt.getFileNo().trim());
				ServiceExecuter.execute(serviceSP);
			}
			// Oppose_entries tablosundaki kaydın durumu güncellenir
			opEnt.setOpStat(OpposeConstants.STAT_CODE_ONAY);
			opEnt.setAppMsgIdOid(msgIdOid);
			session.update(opEnt);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spout;
	}
}