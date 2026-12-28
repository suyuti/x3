package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COURT_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_SERIAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_ACC_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPURLER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_MIC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTIFICATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OPP_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_SERIAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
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
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Denomination;
import tr.com.mkk.ksp.securities.orm.Oppose;
import tr.com.mkk.ksp.securities.orm.OpposeEntry;

/**
 * Oppose Kayıt bildirimleri
 * 
 * @author toner
 *
 */
@Component(name = MksComponent.Securities)
public class OP10 {
	/**
	 * <b>Servis adi: </b>OPPOSE_NEW_OPPOSE <br>
	 * <b>Amac: </b>Oppose ekleme işlemini gerçekleştiren servistir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>NOTIFICATION_DATE, FILE_NO, COURT_NAME, MBR_ID, ISIN,
	 * ADD_DEF_CODE, INV_ACC_ID, TOTAL_AMOUNT, TYPE, PURPOSE, SENDER_TYPE,
	 * MESSAGE_OID <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OPPOSE_NEW_OPPOSE)
	public SP newOppose(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();

			String notificationDate = spin.getAsString(PARAM_KEY_NOTIFICATION_DATE);
			String fileNo = spin.getAsString(PARAM_KEY_FILE_NO);
			String courtName = spin.getAsString(PARAM_KEY_COURT_NAME);
			String mbrId = spin.getAsString(PARAM_KEY_MBR_ID); // ekrandaki kurum kodu
			String isin = spin.getAsString(PARAM_KEY_ISIN);
			String addDefCode = spin.getAsString(PARAM_KEY_ADD_DEF_CODE);
			String invAccId = spin.getAsString(PARAM_KEY_INV_ACC_ID);
			String msgType = spin.getAsString("TYPE");
			String msgFunction = spin.getAsString("PURPOSE");
			String userType = spin.getAsString("SENDER_TYPE");
			String msgIdOid = spin.getAsString("MESSAGE_OID");
			String opType = spin.getAsString("OP_TYPE");

			/**
			 * Kıymet Kontrolleri yapılır.
			 */
			SP isinSp = new SP();
			isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSp.put(PARAM_KEY_ISIN, spin.getAsString(PARAM_KEY_ISIN));
			isinSp = ServiceExecuter.execute(isinSp);
			if (!isinSp.existsKey("ISIN_OID")) {
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { spin.getAsString(PARAM_KEY_ISIN) });
			}

			SP secAddDef = new SP();
			secAddDef.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			secAddDef.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
			secAddDef = ServiceExecuter.execute(secAddDef);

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
				sdrMember.put(PARAM_KEY_MKK_MIC_CODE, "");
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
				ownerAcc.put(PARAM_KEY_ACC_NO, invAccId);
				ownerAcc.put(PARAM_KEY_MKK_MIC_CODE, "");
				ownerAcc.put(PARAM_KEY_USER_TYPE, userType);
				ownerAcc.put(PARAM_KEY_MSG_TYPE, msgType);
				ownerAcc.put(PARAM_KEY_MSG_FUNCTION, msgFunction);
				ownerAcc.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.RECEIVER);
				SP accountSPout = ServiceExecuter.execute(ownerAcc);
				ownerAcc.putAll(accountSPout);
			}
			

			 
			StringBuilder oppRefNoString = new StringBuilder();
			// herbir küpür bilgisi için kontroller yapılıyor
			for (int k = 0; k < spin.getSize(PARAM_KEY_KUPURLER); ++k) {
				if (spin.get(PARAM_KEY_KUPURLER, k, "CHECK").toString().equals("1")) {
					BigDecimal opposeRefNo = SequenceGenerator.getNextValue("SEQ_OPPOSE_REFNO");
					oppRefNoString.append(opposeRefNo.toString());
					oppRefNoString.append( ",");
					BigDecimal firstSerialNo = spin.get(PARAM_KEY_KUPURLER, k, "FIRST_SERIAL_NO").toBigDecimal(); // ilk  seri numarası
					BigDecimal lastSerialNo = spin.get(PARAM_KEY_KUPURLER, k, "LAST_SERIAL_NO").toBigDecimal(); // son  seri numarası
					String series = spin.getAsString(PARAM_KEY_KUPURLER, k, "FORMATION"); // tertibi
					String seriesGroup = spin.getAsString(PARAM_KEY_KUPURLER, k, "FORMATION_GROUP"); // tertip  grubu
					BigDecimal kupur = spin.get(PARAM_KEY_KUPURLER, k, "KUPUR").toBigDecimal();
					BigDecimal amount = spin.get(PARAM_KEY_KUPURLER, k, "KUPURADET").toBigDecimal(); // miktar
					String nomineeBearer = spin.getAsString(PARAM_KEY_KUPURLER, k, "HAMILNAMIL"); // hamiline  nama bilgisi
					String oppRefNo = spin.getAsString(PARAM_KEY_KUPURLER, k, PARAM_KEY_OPP_REF_NO); // oppose  referans  no
					String currCodeOid = SecuritiesUtil.getCurrencyOid(spin.getAsString(PARAM_KEY_KUPURLER, k, "CURR_CODE"));

					// her bir küpür lotu için kontroller yapılmaktadır
					SP denomSp = new SP();
					denomSp.put(PARAM_KEY_ISIN, isin);
					denomSp.put(PARAM_KEY_START_SERIAL_NO, firstSerialNo);
					denomSp.put(PARAM_KEY_END_SERIAL_NO, lastSerialNo);
					denomSp.put("SERIES", series);
					denomSp.put("SERIES_GROUP", seriesGroup);
					denomSp.put("KUPUR", kupur);
					denomSp.put("NOMINEE_BEARER", nomineeBearer);
					denomSp.put(PARAM_KEY_OPP_REF_NO, oppRefNo);
					denomSp.put("CURR_CODE_OID", currCodeOid);
					denomSp.put(PARAM_KEY_ADD_DEF_OID, secAddDef.getAsString(PARAM_KEY_ADD_DEF_OID));
					denomSp.put("", spin.getAsString(PARAM_KEY_KUPURLER, k, "CURR_CODE"));

					OpposeEntry relatedOpEnt = OpposeUtil.getOpposeEntryInfo(denomSp);
					// Oppose Entries tablosunda bu kıymete ilişkin GR durumunda
					// kayıt bulunmamalıdır. Hata Kodu:OP012
					if (null != relatedOpEnt)
						throw new KSPException(ErrorConstants.OP012_errorCode, "OP012");

					Denomination relatedDen = SecuritiesUtil._getDenominationInfoForOppose(denomSp);

					if (relatedDen == null) {
						throw new KSPException(ErrorConstants.H151_errorCode, "H151");
					}

					// İşlem tipi Normalden Opposeye ya da Normalden İptale ise
					// Kıymet Durumu Normal olmalıdır
					if (OpposeConstants.NORMALDEN_OPPOSEYE.equals(opType) || OpposeConstants.NORMALDEN_IPTALE.equals(opType)) {
						if (!OpposeConstants.STAT_CODE_FOR_DENOM_NORMAL.equals(relatedDen.getPaymentBanStat()))
							throw new KSPException(ErrorConstants.OP010_errorCode, "OP010");

					} // İşlem tipi Normalden Opposeye ya da Normalden İptale
						// ise
					else if (OpposeConstants.OPPOSEDEN_IPTALE.equals(opType) || OpposeConstants.OPPOSEDEN_NORMALE.equals(opType)) {
						if (!OpposeConstants.STAT_CODE_FOR_DENOM_OPPOSE.equals(relatedDen.getPaymentBanStat()))
							throw new KSPException(ErrorConstants.OP011_errorCode, "OP011");
						Oppose op = session.get(Oppose.class, relatedDen.getOpposeIdOid());
						if (!((OpposeConstants.STAT_CODE_GUNCELLEME.equals(op.getStatCode())
								|| OpposeConstants.STAT_CODE_GIRIS.equals(op.getStatCode())) &&
								OpposeConstants.STAT_CODE_FOR_DENOM_OPPOSE.equals(op.getSecStat())))
							throw new KSPException(ErrorConstants.OP013_errorCode, "OP013");
					}
					/**
					 * Adet, Son Seri No- İlk Seri No+1' eşit olmalıdır.
					 */
					if (amount.compareTo((lastSerialNo.add(new BigDecimal(1))).subtract(firstSerialNo)) != 0) {
						throw new KSPException(ErrorConstants.F063_errorCode,
								"adet bilgisi son seri no ile ilk seri no arassndaki fark + 1 kadar olmalıdır.");
					}

					/**
					 * OPPOSE_ENTRIES tablosuna kayıt atılır.
					 */
					OpposeEntry opEnt = new OpposeEntry();
					opEnt.setNotifDate(notificationDate);
					opEnt.setFileNo(fileNo);
					opEnt.setCourtName(courtName);
					if (!mbrId.equals(""))
						opEnt.setMbrIdOid(sdrMember.getAsString("MBR_OID"));
					opEnt.setIsinOid(isinSp.getAsString("ISIN_OID"));
					opEnt.setAddDefOid(secAddDef.getAsString(PARAM_KEY_ADD_DEF_OID));
					if (!invAccId.equals(""))
						opEnt.setInvAccIdOid(ownerAcc.getAsString("ACC_OID"));
					opEnt.setTotalAmount(spin.get(PARAM_KEY_KUPURLER, k, "TOPLAMADET").toBigDecimal());
					opEnt.setOpposeRefNo(opposeRefNo);

					opEnt.setDenomOid(relatedDen.getObjid());
					opEnt.setDenStartSerialNo(firstSerialNo);
					opEnt.setDenEndSerialNo(lastSerialNo);
					opEnt.setDenSeries(relatedDen.getSeries());
					opEnt.setDenSeriesGroup(relatedDen.getSeriesGroup());
					opEnt.setDenKupur(relatedDen.getKupur());
					opEnt.setDenPaymentBanStat(relatedDen.getPaymentBanStat());
					opEnt.setDenCurrCodeOid(relatedDen.getCurrCode());
					opEnt.setDenNomineeBearer(relatedDen.getNomineeBearer());
					opEnt.setDenAmount(amount);
					opEnt.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					opEnt.setDenAddefCodeOid(secAddDef.getAsString(PARAM_KEY_ADD_DEF_OID));
					opEnt.setOpStat(OpposeConstants.STAT_CODE_GIRIS);
					if (OpposeConstants.NORMALDEN_OPPOSEYE.equals(opType)) {
						opEnt.setSecStat(OpposeConstants.OPPPOSE);
						opEnt.setOpType(OpposeConstants.PROCESS_TYPE_GIRIS);
					}
					if (OpposeConstants.NORMALDEN_IPTALE.equals(opType)) {
						opEnt.setSecStat(OpposeConstants.IPTAL);
						opEnt.setOpType(OpposeConstants.PROCESS_TYPE_GIRIS);
					}
					if (OpposeConstants.OPPOSEDEN_NORMALE.equals(opType)) {
						opEnt.setSecStat(OpposeConstants.NORMAL);
						opEnt.setOpType(OpposeConstants.PROCESS_TYPE_CIKIS);
					}
					if (OpposeConstants.OPPOSEDEN_IPTALE.equals(opType)) {
						opEnt.setSecStat(OpposeConstants.IPTAL);
						opEnt.setOpType(OpposeConstants.PROCESS_TYPE_CIKIS);
					}
					opEnt.setEntMsgIdOid(msgIdOid);
					EntityUtil.saveOrUpdateEntity(opEnt);
				}
				session.flush();
			}
			spout.put("REF_NO", oppRefNoString.substring(0, oppRefNoString.length() - 1));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spout;
	}

	/**
	 * <b>Servis adi: </b>OPPOSE_UPDATE_OPPOSE <br>
	 * <b>Amac: </b>Oppose güncelleme işlemini gerçekleştiren servistir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MBR_ID, INV_ACC_ID, TYPE, PURPOSE, SENDER_TYPE, COURT_NAME,
	 * FILE_NO, NOTIFICATION_DATE, OPPOSE_REF_NO <br>
	 * <b>Output:</b>OPP_REF_NO
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OPPOSE_UPDATE_OPPOSE)
	public SP updateOppose(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		SP tmpSP = new SP();
		try {
			session = HibernateUtil.getSession();

			String mbrId = spin.getAsString(PARAM_KEY_MBR_ID);
			String invAccId = spin.getAsString(PARAM_KEY_INV_ACC_ID);
			String msgType = spin.getAsString("TYPE");
			String msgFunction = spin.getAsString("PURPOSE");
			String userType = spin.getAsString("SENDER_TYPE");
			String courtName = spin.getAsString(PARAM_KEY_COURT_NAME);
			String fileNo = spin.getAsString(PARAM_KEY_FILE_NO);
			String notificationDate = spin.getAsString(PARAM_KEY_NOTIFICATION_DATE);
			String msgIdOid = spin.getAsString("MESSAGE_OID");
			String addDefCode = spin.getAsString(PARAM_KEY_ADD_DEF_CODE);

			BigDecimal opposeRefNo = spin.get("OPPOSE_REF_NO").toBigDecimal();
			spout.put(PARAM_KEY_OPP_REF_NO, opposeRefNo.toString());

			String mbrOid = "";
			String accOid = "";

			/**
			 * OPPOSE Referans numarası tanımlı olmalıdır.
			 */
			List listOpp = OpposeUtil.getOpposeByRefNo(opposeRefNo);

			if (listOpp == null)
				throw new KSPException(ErrorConstants.TM140_errorCode, "Oppose kayıt bildirim referansı tanımlı olmalıdır.");

			Oppose opp = (Oppose) listOpp.get(0);
			/**
			 * Üye geçerlilik kontrolü yapılır.
			 */
			if (!mbrId.equals("")) {
				tmpSP.put(PARAM_KEY_MEMBER_ID, mbrId);
				tmpSP.put(PARAM_KEY_USER_TYPE, userType);
				tmpSP.put(PARAM_KEY_MSG_TYPE, msgType);
				tmpSP.put(PARAM_KEY_MSG_FUNCTION, msgFunction);
				tmpSP.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.SENDER);
				tmpSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);

				mbrOid = ServiceExecuter.execute(tmpSP).getAsString("MBR_OID");
			}

			/**
			 * Hesap geçerlilik kontrolü yapılır.
			 */
			if (!invAccId.equals("")) {
				tmpSP.clear();
				tmpSP.put(PARAM_KEY_MEMBER_ID, mbrId);
				tmpSP.put(PARAM_KEY_ACC_NO, invAccId);
				tmpSP.put(PARAM_KEY_USER_TYPE, userType);
				tmpSP.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.SENDER);
				tmpSP.put(PARAM_KEY_MSG_TYPE, msgType);
				tmpSP.put(PARAM_KEY_MSG_FUNCTION, msgFunction);
				tmpSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);

				accOid = ServiceExecuter.execute(tmpSP).getAsString("ACC_OID");
			}
			/**
			 * Ek tanım'a ait OID bulunur.
			 */
			SP secAddDef = new SP();
			secAddDef.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			secAddDef.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
			secAddDef = ServiceExecuter.execute(secAddDef);

			/**
			 * Oppose kaydının durumu N, O yada I olmalıdır.
			 */
			if (!(OpposeConstants.IPTAL.equals(opp.getSecStat()) ||
					OpposeConstants.NORMAL.equals(opp.getSecStat()) ||
					OpposeConstants.OPPPOSE.equals(opp.getSecStat())))
				throw new KSPException(ErrorConstants.OP015_errorCode, "OP015");

			// Oppose Entries tablosunda bu kıymete ilişkin GR durumunda kayıt
			// bulunmamalıdır. Hata Kodu:OP012
			Query opEntQuery = session.createQuery("select opEnt from OpposeEntry opEnt " +
					"where opEnt.opposeRefNo=:oppRefNo and opEnt.opStat ='GR' ");

			opEntQuery.setParameter("oppRefNo", opposeRefNo);

			if (!opEntQuery.list().isEmpty())
				throw new KSPException(ErrorConstants.OP012_errorCode, "OP012");

			/**
			 * OPPOSE_ENTRIES tablosuna kayıt atılır.
			 */

			OpposeEntry opEnt = new OpposeEntry();
			opEnt.setNotifDate(notificationDate);
			opEnt.setFileNo(fileNo);
			opEnt.setCourtName(courtName);
			if (!mbrId.equals(""))
				opEnt.setMbrIdOid(mbrOid);
			opEnt.setIsinOid(opp.getIsinOid());
			opEnt.setAddDefOid(secAddDef.getAsString(PARAM_KEY_ADD_DEF_OID));
			if (!invAccId.equals(""))
				opEnt.setInvAccIdOid(accOid);
			opEnt.setTotalAmount(opp.getTotalAmount());
			opEnt.setOpposeRefNo(opposeRefNo);
			opEnt.setDenSeries(opp.getDenSeries());
			opEnt.setDenSeriesGroup(opp.getDenSeriesGroup());
			opEnt.setDenKupur(opp.getDenKupur());
			opEnt.setDenPaymentBanStat(opp.getDenPaymentBanStat());
			opEnt.setDenCurrCodeOid(opp.getDenCurrCodeOid());
			opEnt.setDenNomineeBearer(opp.getDenNomineeBearer());
			opEnt.setDenStartSerialNo(opp.getDenStartSerialNo());
			opEnt.setDenEndSerialNo(opp.getDenEndSerialNo());
			opEnt.setDenAmount(opp.getDenAmount());
			opEnt.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			opEnt.setDenAddefCodeOid(opp.getAddDefOid());
			opEnt.setOpStat(OpposeConstants.STAT_CODE_GIRIS);
			opEnt.setDenPaymentBanStat(opp.getDenPaymentBanStat());
			if (OpposeConstants.NORMAL.equals(opp.getSecStat())) {
				opEnt.setSecStat(OpposeConstants.NORMAL);
				opEnt.setOpType(OpposeConstants.PROCESS_TYPE_DUZELTME);
			}
			if (OpposeConstants.OPPPOSE.equals(opp.getSecStat())) {
				opEnt.setSecStat(OpposeConstants.OPPPOSE);
				opEnt.setOpType(OpposeConstants.PROCESS_TYPE_DUZELTME);
			}
			if (OpposeConstants.IPTAL.equals(opp.getSecStat())) {
				opEnt.setSecStat(OpposeConstants.IPTAL);
				opEnt.setOpType(OpposeConstants.PROCESS_TYPE_DUZELTME);
			}
			opEnt.setEntMsgIdOid(msgIdOid);
			session.save(opEnt);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spout;
	}
}