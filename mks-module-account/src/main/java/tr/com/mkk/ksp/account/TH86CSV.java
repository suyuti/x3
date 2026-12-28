package tr.com.mkk.ksp.account;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.InvRegPasswdReq;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author merden
 */
@Component(name = MksComponent.Account)
public class TH86CSV implements KSPConstants, ErrorConstants {

	/**
	 * <b>Servis adi: </b>ACCOUNT_INV_PASSWD_UPDATE_CSV_PROCESS <br>
	 * <b>Amac: </b>Sicil şifresi gönderilecek yatırımcı listesini güncelleme <br>
	 * <b>Spec: </b>TH86CSV https://confluence.mkk.com.tr/pages/viewpage.action?pageId=8128305 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_INV_PASSWD_UPDATE_CSV_PROCESS)
	public SP processCSV(SP spin) throws KSPException {
		SP outSP = new SP();
		String csvRow = "";
		CsvReader csv = null;
		try {
			String csvStr = spin.getAsString("CSV");
			csv = CsvReader.parse(csvStr);
			spin.remove("CSV");

			SP orderSP = new SP();
			while (csv.readRecord()) {
				csvRow = csv.getRawRecord();
				orderSP.put("ORDER_INDEX", csv.get(0));
				orderSP.put("INV_REG_NO", csv.get(1).toUpperCase());
				orderSP.put("REQ_DATE", csv.get(2));
				orderSP.put("MBR_CODE", csv.get(3).toUpperCase());
				orderSP.put("USER_CODE", csv.get(4).toUpperCase());
				orderSP.put("PRINT_STAT", csv.get(5).toUpperCase());
				orderSP.put("PRINT_DATE", csv.get(6));
				orderSP.put("SEND_STAT", csv.get(7).toUpperCase());
				orderSP.put("SEND_DATE", csv.get(8));
				orderSP.put("ARRIVAL_STAT", csv.get(9).toUpperCase());
				orderSP.put("ARRIVAL_DATE", csv.get(10));
				orderSP.put("COMM_STAT", csv.get(11).toUpperCase());
				orderSP.put("COMM_DATE", csv.get(12));
				orderSP.put("POSTAL_BARCODE", csv.get(13).toUpperCase());

				if (csv.get(14).equalsIgnoreCase("FON")) {
					spin.put("CLASS_CODE", "Fon");
				}
				else
					spin.put("CLASS_CODE", csv.get(14).toUpperCase());

				orderSP.put("FROM_CSV", "true");
				orderSP.put("CSV_ROW", csvRow);
				orderSP.putAll(spin);

				orderSP.setServiceName(MksServiceEnum.ACCOUNT_INV_PASSWD_UPDATE_PROCESS);
				ServiceExecuter.executeInQueue(orderSP, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
				orderSP.clear();
			}

			AccountUtil.makeNotification(ErrorConstants._0000_errorCode,
					"1",
					spin.getAsString("MESSAGE_OID"),
					spin.getAsString("PURPOSE"),
					spin.getAsString("SENDER_REFERENCE"),
					spin.getAsString("SENDER_MEMBER"),
					spin, true);

		}
		catch (Exception e) {
			AccountUtil.makeNotification(new KSPException(e).getCode(),
						"1",
						spin.getAsString("MESSAGE_OID"),
						spin.getAsString("PURPOSE"),
						spin.getAsString("SENDER_REFERENCE"),
						spin.getAsString("SENDER_MEMBER"),
						spin, true);
			MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), "1", csvRow, e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return outSP;
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_INV_PASSWD_UPDATE_PROCESS)
	public SP update(SP spin) throws KSPException {
		SP spout = new SP();

		Session session = null;

		String msgOid = spin.getAsString("MESSAGE_OID");
		String purpose = spin.getAsString("PURPOSE");
		String sendRef = spin.getAsString("SENDER_REFERENCE");
		String seqNo = spin.getAsString("ORDER_INDEX");
		String updUserCode = spin.getAsString("SENDER");

		String invRegNo = spin.getAsString("INV_REG_NO");
		String reqDate = spin.getAsString("REQ_DATE");
		String printStat = spin.getAsString("PRINT_STAT");
		String sendStat = spin.getAsString("SEND_STAT");
		String arrivalSat = spin.getAsString("ARRIVAL_STAT");
		String printDate = spin.getAsString("PRINT_DATE").equals("") ? new MKKDateTime(true).toDateString() : spin.getAsString("PRINT_DATE");
		String sendDate = spin.getAsString("SEND_DATE");
		String arrivalDate = spin.getAsString("ARRIVAL_DATE");
		String commStat = spin.getAsString("COMM_STAT");
		String commDate = spin.getAsString("COMM_DATE");
		String postalBarcode = spin.getAsString("POSTAL_BARCODE");
		String userCode = spin.getAsString("USER_CODE");
		String sendMember = spin.getAsString("MBR_CODE");
		String classCode = spin.getAsString("CLASS_CODE");

		try {
			session = HibernateUtil.getSession();

			Member member = AccountUtil.getMember(sendMember);
			if (!sendMember.equals("") && (null == member))
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.", new String[] { sendMember });

			SP updUserSP = new SP();
			updUserSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			updUserSP.put("USER_CODE", updUserCode);
			updUserSP = ServiceExecuter.execute(updUserSP);

			SP userSP = new SP();
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP.put("USER_CODE", userCode);
			userSP = ServiceExecuter.execute(userSP);
			if (!userCode.equals("") && userSP.isEmpty()) {
				throw new KSPException(ErrorConstants.MY12_errorCode, "Kullanıcı kodu tanımlı olmalıdır.");
			}

			Investor investor = AccountUtil.getInvestorByRegNo(invRegNo);
			if (investor == null) {
				throw new KSPException(ErrorConstants.YB02_errorCode, "Sicil numarası sistemde tanımlı olmalıdır");
			}

			Query<?> query = session.createQuery("select irpr from InvRegPasswdReq irpr where irpr.RegistryNoOid.objid =:RegistryNoOid  "
					+ "and irpr.OpStat =:OpStat order by irpr.ReqDate desc ");
			query.setParameter("RegistryNoOid", investor.getObjid());
			query.setParameter("OpStat", OP_STAT_AKTIF);
			List list = query.list();

			InvRegPasswdReq invRegPasswd = null;
			InvRegPasswdReq invRegPasswdOld = null;
			if (!list.isEmpty()) {
				invRegPasswdOld = (InvRegPasswdReq) list.get(0);

				// Eski kayıt pasif yapılır.
				invRegPasswdOld.setOpStat(KSPConstants.OP_STAT_PASIF);
				session.update(invRegPasswdOld);
				session.flush();

				// Yeni bir kayıt insert edilir.
				invRegPasswd = new InvRegPasswdReq();
				invRegPasswd.setMbrIdOid(sendMember.equals("") ? invRegPasswdOld.getMbrIdOid() : member);
				invRegPasswd.setMbrUsercodeOid(userCode.equals("") ? invRegPasswdOld.getMbrUsercodeOid() : userSP.getAsString("USER_OID"));
				invRegPasswd.setPassArrivalStat(arrivalSat.equals("") ? invRegPasswdOld.getPassArrivalStat() : arrivalSat);
				invRegPasswd.setPassPrintStat(printStat.equals("") ? invRegPasswdOld.getPassPrintStat() : printStat);
				invRegPasswd.setPassSendStat(sendStat.equals("") ? invRegPasswdOld.getPassSendStat() : sendStat);
				invRegPasswd.setClassCode(classCode.equals("") ? invRegPasswdOld.getClassCode() : classCode);
				invRegPasswd.setPassArrivalDate(arrivalDate.equals("") ? invRegPasswdOld.getPassArrivalDate() : arrivalDate);
				invRegPasswd.setPassPrintDate(printDate.equals("") ? invRegPasswdOld.getPassPrintDate() : printDate);
				invRegPasswd.setPassSendDate(sendDate.equals("") ? invRegPasswdOld.getPassSendDate() : sendDate);
				invRegPasswd.setCommCollectStat(commStat.equals("") ? invRegPasswdOld.getCommCollectStat() : commStat);
				invRegPasswd.setCommCollectDate(commDate.equals("") ? invRegPasswdOld.getCommCollectDate() : commDate);
				invRegPasswd.setRegistryNoOid(investor);
				invRegPasswd.setReqDate(reqDate.equals("") ? invRegPasswdOld.getReqDate() : reqDate);
				invRegPasswd.setPostalBarcode(postalBarcode.equals("") ? invRegPasswdOld.getPostalBarcode() : postalBarcode);
				invRegPasswd.setClassCode(classCode.equals("") ? invRegPasswdOld.getClassCode() : classCode);
				invRegPasswd.setUpdMbrUsercodeOid(updUserSP.getAsString("USER_OID"));

				invRegPasswd.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				invRegPasswd.setOpStat(KSPConstants.OP_STAT_AKTIF);

				// yeni alanlar
				invRegPasswd.setCsdAccIdOid(invRegPasswdOld.getCsdAccIdOid());
				invRegPasswd.setPortfolioValue(invRegPasswdOld.getPortfolioValue());
				invRegPasswd.setPwdStat(invRegPasswdOld.getPwdStat());

			}
			else {
				throw new KSPException(ErrorConstants.YB10_errorCode,
						"SİCİL ŞİFRESİ GÖNDERİLECEK YATIRIMCI listesinde sicil numarasına ait kayıt olmalıdır. ");
			}

			if (null != invRegPasswd) {
				session.save(invRegPasswd);
				session.flush();
			}

			String csvRow = spin.getAsString("CSV_ROW");
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, seqNo, csvRow, null);
			AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOid, purpose, sendRef, sendMember, spin, false);

		}
		catch (Exception e) {
			String csvRow = spin.getAsString("CSV_ROW");
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, seqNo, csvRow,
					new KSPException(e));
			AccountUtil.makeNotification(new KSPException(e).getCode(), seqNo, msgOid, purpose, sendRef, sendMember, spin, true);
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}
}