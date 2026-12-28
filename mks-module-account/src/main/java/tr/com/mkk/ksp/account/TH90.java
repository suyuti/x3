/*
 * Created on 15.Eyl.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.InvHesapDurum;
import tr.com.mkk.ksp.accesscontrol.orm.InvestorPasswordInfo;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.AccStatNotif;
import tr.com.mkk.ksp.account.orm.InvRegPasswdReq;
import tr.com.mkk.ksp.account.orm.PrintMergeRegistry;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Creation Date: 15.Eyl.2005 / 17:04:41
 */
@Component(name = MksComponent.Account)
public class TH90 implements KSPConstants, ErrorConstants {

	// serviceName : ACCOUNT_INV_PASSWD_RETURN_CSV_PROCESS
	/** Şifre mektubu iadeleri */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_INV_PASSWD_RETURN_CSV_PROCESS)
	public SP processCSV(SP spin) throws KSPException {
		SP spout = new SP();

		String csvText = spin.getAsString("CSV");
		CsvReader csv = null;
		try {
			csv = CsvReader.parse(csvText);
			int csvRowCount = CsvUtil.getCsvRowCount(csvText);
			/* alanlar boşaltılır. */
			csvText = null;
			spin.remove("CSV");

			/* Mesaj tablosuna order count atılır. */
			SP orderCnt = new SP();
			orderCnt.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT);
			orderCnt.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
			orderCnt.put("ORDER_COUNT", csvRowCount);

			ServiceExecuter.execute(orderCnt);
			spin.setServiceName(MksServiceEnum.ACCOUNT_INV_PROCESS_PASSWORD_INFO_RETURN);

			while (csv.readRecord()) {
				spin.put("POSTAL_BARCODE", csv.get(1));
				spin.put("ORDER_INDEX", csv.getCurrentRecord() + 1);
				spin.put("CSV_ROW", csv.getRawRecord());

				ServiceExecuter.executeInQueue(spin, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}

		return spout;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_INV_PROCESS_PASSWORD_INFO_RETURN)
	public SP processPasswordReturn(SP spin) throws KSPException {
		SP spout = new SP();

		Session session = null;

		String msgOid = spin.getAsString("MESSAGE_OID");
		String purpose = spin.getAsString("PURPOSE");
		String sendRef = spin.getAsString("SENDER_REFERENCE");
		String sendMember = spin.getAsString("SENDER_MEMBER");
		String seqNo = spin.getAsString("ORDER_INDEX");
		String postalBarcode = spin.getAsString("POSTAL_BARCODE");
		String first2Digit = postalBarcode.substring(0, 2).toUpperCase();

		try {
			session = HibernateUtil.getSession();

			String charAtFour = postalBarcode.charAt(3) + "";
			String charAtSix = postalBarcode.charAt(5) + "";

			int intAtFour = Integer.parseInt(charAtFour);
			int intAtSix = Integer.parseInt(charAtSix);

			if ((first2Digit.equals("26")) && (intAtSix == 7)) {
				Query<?> query = session.createQuery("select pmr from PrintMergeRegistry pmr where pmr.postalBarcode =:postalBarcode " +
				        "and pmr.arrivalStat =:arrivalStat and pmr.arrivalDate is null ");
				query.setParameter("postalBarcode", postalBarcode);
				query.setParameter("arrivalStat", "B");
				List list = query.list();
				PrintMergeRegistry pmr = null;
				if (list.size() > 0) {
					pmr = (PrintMergeRegistry) list.get(0);
					pmr.setArrivalStat("X");
					pmr.setArrivalDate(new MKKDateTime(true).toDateString());
					pmr.setArrivalTime(new MKKDateTime(false).toTimeString(":"));
					session.update(pmr);
					session.flush();
				}
				else {
					throw new KSPException(ErrorConstants.TM463_errorCode, "Yatırımcıya ait sicil şifre gönderim kaydı bulunamadı.");
				}
			}
			else if (((first2Digit.equals("MK")) && (intAtFour < 8)) || (first2Digit.equals("26")) && (intAtSix < 7)) {
				Query<?> query = session.createQuery("select irpr from InvRegPasswdReq irpr where irpr.PostalBarcode =:PostalBarcode " +
				        "and irpr.PassArrivalStat =:PassArrivalStat and irpr.OpStat =:OpStat and irpr.PassArrivalDate is null " +
				        "order by irpr.ReqDate desc ");
				query.setParameter("PostalBarcode", postalBarcode);
				query.setParameter("PassArrivalStat", STAT_HAYIR);
				query.setParameter("OpStat", OP_STAT_AKTIF);
				List list = query.list();

				InvRegPasswdReq invRegPasswd = null;
				if (list.size() > 0) {
					invRegPasswd = (InvRegPasswdReq) list.get(0);
					invRegPasswd.setPassArrivalStat(STAT_BULUNAMADI);
					invRegPasswd.setPassArrivalDate(new MKKDateTime(true).toDateString());
					session.update(invRegPasswd);
					session.flush();
				}
				else {
					throw new KSPException(ErrorConstants.TM463_errorCode, "Yatırımcıya ait sicil şifre gönderim kaydı bulunamadı.");
				}
				/**
				 * PRT-16716 : İade dönen sicil-şifre mektupları ile ilgili, sicillerin gönderim durumlarının güncellenmesi için TH90'dan sisteme csv tanımlandığında,
				 * aynı zamanda sicile ait şifre durumununda pasif hale getirilmesi
				 */
				Query<InvestorPasswordInfo> queryPasswordInfo = session.createQuery("select passwordInfo from InvestorPasswordInfo passwordInfo where passwordInfo.registryNoOid =:regNoOid ");
				queryPasswordInfo.setParameter("regNoOid", invRegPasswd.getRegistryNoOid().getObjid());
				List<InvestorPasswordInfo> passwordInfoList = queryPasswordInfo.list();
				for (InvestorPasswordInfo investorPasswordInfo : passwordInfoList) {
					investorPasswordInfo.setPasswordStatus(KSPConstants.PASSIVE);
					session.update(investorPasswordInfo);

					// Add log
					SP passwordLogSP = new SP();
					passwordLogSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ADD_INVESTOR_PASSWORD_INFO_LOG);
					passwordLogSP.put("REGISTRY_NO_OID", investorPasswordInfo.getRegistryNoOid());
					passwordLogSP.put("MSG_ID_OID", msgOid);
					passwordLogSP.put("OP_TYPE", KSPConstants.PASSIVE);
					ServiceExecuter.execute(passwordLogSP);
				}

				session.flush();
			}
			else if (((first2Digit.equals("MK")) && (intAtFour >= 8)) || (first2Digit.equals("26")) && (intAtSix > 7)) {
				Query<?> query = session.createQuery("select asn from AccStatNotif asn where asn.postalBarcode =:postalBarcode " +
				        "and asn.accessStat =:accessStat and asn.refusalDate is null ");
				query.setParameter("postalBarcode", postalBarcode);
				query.setParameter("accessStat", "N");
				List list = query.list();
				AccStatNotif accStatNotif = null;
				if (list.size() > 0) {
					accStatNotif = (AccStatNotif) list.get(0);
					accStatNotif.setAccessStat(STAT_BULUNAMADI);
					accStatNotif.setRefusalDate(new MKKDateTime(true).toDateString());
					session.update(accStatNotif);
					session.flush();
				}
				else {
					throw new KSPException(ErrorConstants.TM463_errorCode, "Yatırımcıya ait sicil şifre gönderim kaydı bulunamadı.");
				}

				if ((first2Digit.equals("26")) && (intAtSix > 7)) {
					Query<?> queryIhd = session.createQuery("select ihd from InvHesapDurum ihd where ihd.postalBarcode =:postalBarcode " +
					        "and ihd.invOid =:invOid ");
					queryIhd.setParameter("postalBarcode", postalBarcode);
					queryIhd.setParameter("invOid", accStatNotif.getInvestor().getObjid());
					List listInvAcc = queryIhd.list();
					InvHesapDurum invAccStat = null;
					for (int j = 0; j < listInvAcc.size(); j++) {
						invAccStat = (InvHesapDurum) listInvAcc.get(j);
						invAccStat.setArrivalStat(STAT_BULUNAMADI);
						invAccStat.setArrivalDate(new MKKDateTime(true).toDateString());
						session.update(invAccStat);
						session.flush();
					}
				}
			}
			else {
				throw new KSPException(ErrorConstants.TM463_errorCode, "Yatırımcıya ait sicil şifre gönderim kaydı bulunamadı.");
			}

			String csvRow = spin.getAsString("CSV_ROW");
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, seqNo, csvRow, null);
			AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOid, purpose, sendRef, sendMember, spin, false);
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, seqNo, spin.getAsString("CSV_ROW"), e);
			AccountUtil.makeNotification(new KSPException(e).getCode(), seqNo, msgOid, purpose, sendRef, sendMember, spin, true);
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

}