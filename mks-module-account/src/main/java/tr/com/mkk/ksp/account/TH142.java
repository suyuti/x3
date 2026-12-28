package tr.com.mkk.ksp.account;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;
import org.hibernate.internal.util.SerializationHelper;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.JointDeclaration;
import tr.com.mkk.ksp.account.orm.JointDeclarationEntry;
import tr.com.mkk.ksp.account.orm.JointReasonCode;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.MbrIssueClass;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.Account)
public class TH142 implements KSPConstants, ErrorConstants {
	/**
	 * <b>Servis adi: </b>ACCOUNT_PROCESS_JOINT_ENRTRIES <br>
	 * <b>Amac: </b>Joint_declaration_entries tablosuna kontrollerden sonra kayit atar. <br>
	 * <b>Spec: </b>TH142 <br>
	 * <b>Input: </b> SP(MESSAGE_OID,MEMBER_ID,REGISTRY_NO,TCKN,FIRST_NAME,LAST_NAME,TITLE, REASON_CODE,OP_TYPE,SENDER_MEMBER) <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>SP()</li>
	 * </ul>
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCOUNT_PROCESS_JOINT_ENRTRIES)
	public SP processJointEntry(SP spin) throws KSPException {
		Session session = null;

		String msgOID = spin.getAsString("MESSAGE_OID");
		String sendRef = spin.getAsString("SENDER_REFERENCE");
		String sendMember = spin.getAsString("SENDER_MEMBER");
		String purpose = spin.getAsString("PURPOSE");
		String sender = spin.getAsString("SENDER");
		BigDecimal seqNo = new BigDecimal(spin.getAsString("ORDER_INDEX"));

		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String msgIdOid = spin.getAsString("MESSAGE_OID");
			String mbrID = spin.getAsString("MEMBER_ID");
			String regNo = spin.getAsString("REGISTRY_NO");
			String firstName = spin.getAsString("FIRST_NAME");
			String lastName = spin.getAsString("LAST_NAME");
			String title = spin.getAsString("TITLE");
			String reasonCode = spin.getAsString("REASON_CODE");
			String opType = spin.getAsString("OP_TYPE");
			Date date = new MKKDateTime().getDateTime();
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, mbrID, KSPConstants.HESAP, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanicinin yetkisi olmalidir.");
			}

			Member member = AccountUtil.getMember(mbrID);

			if (!member.getMemberClass().getMbrClassCode().equals(IHRACCI)) {
				throw new KSPException(TM957_errorCode, " Bilgi iletilen uyenin turu Ihracci, ihrac turu Hisse Senedi olmalidir.");
			}
			else {
				Iterator mbrIssueClassIterator = member.getMbrIssueClass().iterator();
				boolean isMbrHasIsn = false;
				while (mbrIssueClassIterator.hasNext() && !isMbrHasIsn) {
					MbrIssueClass mbrIssueClass = (MbrIssueClass) mbrIssueClassIterator.next();
					if (mbrIssueClass.getHisseSenedi() != null && AccountUtil.convToTrueFalse(mbrIssueClass.getHisseSenedi()))
						isMbrHasIsn = true;
				}
				if (!isMbrHasIsn)
					throw new KSPException(TM957_errorCode, " Bilgi iletilen uyenin turu Ihracci, ihrac turu Hisse Senedi olmalidir.");
			}

			if ((StringUtils.isNotEmpty(firstName) || StringUtils.isNotEmpty(lastName))
					&& (reasonCode.equals("10") || reasonCode.equals("13"))) {
				throw new KSPException(TM951_errorCode, "Neden kodu 10, 13 ise Ad/Soyad bilgisi girilmemelidir.");
			}

			if ((StringUtils.isNotEmpty(title)) && reasonCode.equals("12")) {
				throw new KSPException(TM952_errorCode, "Neden kodu 12 ise ünvan bilgisi girilmemelidir.");
			}

			JointReasonCode reason = AccountUtil.getJointReasonCode(reasonCode);
			if (null == reason) {
				throw new KSPException(TM948_errorCode, "Hesap açma neden kodu tanımlanmış kodlardan farklı olmamalıdır");
			}
			String reasonCodeOid = reason.getObjid();
			String mbrIdOid = member.getObjid();
			Investor investor = null;

			investor = AccountUtil.getInvestorByRegNo(regNo, null);
			if (investor == null)
				throw new KSPException(TM953_errorCode, " Sicil No MKK daki siciller arasinda bulunamamistir. ");

			if (opType.equals("E") && (StringUtils.isNotBlank(firstName) || StringUtils.isNotBlank(lastName)) && StringUtils.isNotBlank(title))
				throw new KSPException(TM921_errorCode, "İşlem tipi E ise,Ad+soyad veya unvan dan sadece biri dolu olabilir.");

			if (opType.equals("E") && ((!StringUtils.isNotBlank(firstName) || !StringUtils.isNotBlank(lastName)) && !StringUtils.isNotBlank(title)))
				throw new KSPException(TM949_errorCode, "İşlem tipi E ise ve Sicil No girildiyse, ünvan veya AD+SOYAD alanları zorunludur.");

			StringBuilder jointEntryControl = new StringBuilder();
			jointEntryControl.append(
					"select jde from JointDeclarationEntry jde where jde.opType='E' and jde.opStat='ON' and jde.isActive='A' and jde.reasonCodeOid=:reasonCodeOid and jde.mbrIdOid=:mbrIdOid ");
			jointEntryControl.append(" and jde.registryNoOid =:regNoOid ");
			Query qry = session.createQuery(jointEntryControl.toString());
			qry.setParameter("regNoOid", investor.getObjid());
			qry.setParameter("reasonCodeOid", reasonCodeOid);
			qry.setParameter("mbrIdOid", mbrIdOid);

			List lst = qry.list();
			if (lst.size() > 0) {
				if (opType.equals("E"))
					throw new KSPException(TM924_errorCode,
							"İşlem Tipi E ise daha önce girilmiş aynı üye, sicil no ve neden koduna ait Onay durumunda aktif ekleme kaydı olmamalıdır.");
			}
			else {
				if (opType.equals("K"))
					throw new KSPException(TM925_errorCode,
							"İşlem Tipi K ise daha önce girilmiş aynı üye, sicil no ve neden koduna ait Onay durumunda aktif ekleme kaydı olmalıdır.");
			}

			if (opType.equals("E")) {

				if (StringUtils.isNotBlank(regNo) && StringUtils.isNotBlank(firstName) && StringUtils.isNotBlank(lastName)) {
					if (firstName.equals(investor.getFirstName()) && lastName.equals(investor.getLastName())) {
						saveJointDeclarationEntry(mbrIdOid, investor.getFirstName(), investor.getLastName(), investor.getObjid(), investor.getTitle(),
								investor.getMernis(), investor.getTaxNo(), reasonCodeOid, msgIdOid, regNo);
					}
					else {
						throw new KSPException(TM928_errorCode, "Sicil No MKK daki siciller arasinda bulunamistir.");
					}
				}
				else if (StringUtils.isNotBlank(regNo) && StringUtils.isNotBlank(title)) {
					if (title.equals(investor.getTitle())) {
						saveJointDeclarationEntry(mbrIdOid, investor.getFirstName(), investor.getLastName(), investor.getObjid(), investor.getTitle(),
								investor.getMernis(), investor.getTaxNo(), reasonCodeOid, msgIdOid, regNo);
					}
					else {
						throw new KSPException(TM928_errorCode, "Sicil No MKK daki siciller arasinda bulunamistir.");
					}
				}
			}
			else if (opType.equals("K")) {

				StringBuilder jointEntry = new StringBuilder();
				jointEntry.append(
						"select jde from JointDeclarationEntry jde where jde.opType='E' and jde.opStat='ON' and jde.isActive='A' and jde.reasonCodeOid=:reasonCodeOid and jde.mbrIdOid=:mbrIdOid ");
				jointEntry.append(" and jde.registryNoOid =:regNoOid ");

				Query<?> query = session.createQuery(jointEntry.toString());
				query.setParameter("regNoOid", investor.getObjid());
				query.setParameter("reasonCodeOid", reasonCodeOid);
				query.setParameter("mbrIdOid", mbrIdOid);
				List list = query.list();
				if (list.size() > 0) {

					JointDeclarationEntry jde = (JointDeclarationEntry) list.get(0);
					jde.setProcessEndDate(date);
					JointDeclarationEntry newjde = (JointDeclarationEntry) SerializationHelper.clone(jde);
					jde.setIsActive("P");
					newjde.setOpType("C");
					newjde.setMsgIdOid(msgIdOid);
					newjde.setProcessEndDate(date);
					newjde.setEntryDate(date);
					session.save(jde);
					session.save(newjde);
				}
				if (list.size() > 0) {
					StringBuilder joint = new StringBuilder();
					joint.append("select jde from JointDeclaration jde where jde.reasonCodeOid=:reasonCodeOid  and jde.mbrIdOid=:mbrIdOid ");
					joint.append(" and jde.registryNoOid =:regNoOid ");
					query = session.createQuery(joint.toString());
					query.setParameter("regNoOid", investor.getObjid());
					query.setParameter("reasonCodeOid", reasonCodeOid);
					query.setParameter("mbrIdOid", mbrIdOid);
					list = query.list();
					if (list.size() > 0) {
						JointDeclaration jd = (JointDeclaration) list.get(0);
						jd.setRecordStatus(KSPConstants.STATUS_DELETED);
						jd.setProcessEndDate(date);
						session.save(jd);

					}
				}
			}
			session.flush();
			String csvRow = spin.getAsString("CSV_ROW");
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo.toString(), csvRow, null);
		}
		catch (Exception e) {
			String csvRow = spin.getAsString("CSV_ROW");
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo.toString(), csvRow, new KSPException(e));
			AccountUtil.makeNotification(new KSPException(e).getCode(), seqNo.toString(), msgOID, purpose, sendRef, sendMember, spin, true);
		}
		finally {

		}
		return spOut;

	}

	public static void saveJointDeclarationEntry(String mbrIdOid, String firstName, String lastName, String regNoOid, String title, BigDecimal tckn,
			String vkn, String reasonCodeOid, String msgIdOid, String regNo) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Date date = new MKKDateTime().getDateTime();
			JointDeclarationEntry jde = new JointDeclarationEntry();
			jde.setMbrIdOid(mbrIdOid);
			jde.setFirstName(firstName);
			jde.setLastName(lastName);
			jde.setRegistryNoOid(regNoOid);
			jde.setTitle(title);
			jde.setTckn(tckn);
			if (StringUtils.isNotBlank(vkn))
				jde.setVkn(vkn);
			jde.setReasonCodeOid(reasonCodeOid);
			jde.setMsgIdOid(msgIdOid);
			jde.setProcessStartDate(date);
			jde.setOpType("E");
			jde.setOpStat("ON");
			jde.setIsActive("A");
			jde.setEntryDate(date);
			jde.setTransRegNo(regNo);
			jde.setRegDate(date);
			session.save(jde);

			JointDeclaration jd = new JointDeclaration();
			jd.setMbrIdOid(mbrIdOid);
			jd.setRegistryNoOid(regNoOid);
			jd.setFirstName(firstName);
			jd.setLastName(lastName);
			jd.setTitle(title);
			jd.setTckn(tckn);
			if (StringUtils.isNotBlank(vkn))
				jd.setVkn(vkn);
			jd.setReasonCodeOid(reasonCodeOid);
			jd.setProcessStartDate(date);
			jd.setTransRegNo(regNo);
			jd.setRegDate(date);
			session.save(jd);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_PROCESS_JOINT_ENRTRIES_CSV <br>
	 * <b>Amac: </b>Joint_declaration_entries tablosuna kontrollerden sonra kayit atar. <br>
	 * <b>Spec: </b>TH142 <br>
	 * <b>Input: </b> SP(MESSAGE_OID,MESSAGE_ID,SENDER_MEMBER,PURPOSE,CSV,TYPE,RECEIVER, SENDER_TYPE) <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>SP()</li>
	 * </ul>
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_PROCESS_JOINT_ENRTRIES_CSV)
	public SP processJointEntryCSV(SP spin) throws KSPException {

		String msgOID = spin.getAsString("MESSAGE_OID");
		String messageId = spin.getAsString("MESSAGE_ID");
		String sendRef = spin.getAsString("SENDER_REFERENCE");
		String sendMember = spin.getAsString("SENDER_MEMBER");
		String purpose = spin.getAsString("PURPOSE");
		String csvString = spin.getAsString("CSV");
		String sender = spin.getAsString("SENDER");
		String type = spin.getAsString("TYPE");
		String receiver = spin.getAsString("RECEIVER");
		String senderType = spin.getAsString("SENDER_TYPE");
		CsvReader csv = CsvReader.parse(csvString);

		SP spService = new SP();
		spService.put("MESSAGE_OID", msgOID);
		spService.put("MESSAGE_ID", messageId);
		spService.put("SENDER", sender);
		spService.put("RECEIVER", receiver);
		spService.put("PURPOSE", purpose);
		spService.put("TYPE", type);
		spService.put("SENDER_TYPE", senderType);
		spService.put("SENDER_REFERENCE", sendRef);
		spService.put("SENDER_MEMBER", sendMember);
		List rowList = new ArrayList();
		BigDecimal seqNo = null;

		try {
			while (csv.readRecord()) {
				seqNo = new BigDecimal(csv.get(0));

				String csvRow = csv.getRawRecord();
				spService.put("CSV_ROW", csvRow);

				if (StringUtils.isNotBlank(csvRow)) {
					String rowWithOutOderIndex = csvRow.substring(csvRow.indexOf(',') + 1, csvRow.length());
					for (int i = 0; i < rowList.size(); i++) {
						if (rowWithOutOderIndex.equalsIgnoreCase((String) rowList.get(i)))
							throw new KSPException(TM955_errorCode, "Satırları birbirinin aynı olan kayıt olmamalıdır.");
					}
					rowList.add(rowWithOutOderIndex);
				}

				spService.put("ORDER_INDEX", csv.get(0));
				spService.put("MEMBER_ID", csv.get(1));
				spService.put("REGISTRY_NO", csv.get(2));
				spService.put("FIRST_NAME", csv.get(3));
				spService.put("LAST_NAME", csv.get(4));
				spService.put("TITLE", csv.get(5));
				spService.put("REASON_CODE", csv.get(6));
				spService.put("OP_TYPE", csv.get(7));
				spService.setServiceName(MksServiceEnum.ACCOUNT_PROCESS_JOINT_ENRTRIES);
				ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
			}
		}
		catch (KSPException e) {
			String csvRow = spService.getAsString("CSV_ROW");
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo.toString(), csvRow, e);
			AccountUtil.makeNotification(e.getCode(), seqNo.toString(), msgOID, purpose, sendRef, sendMember, spService, true);
		}
		catch (IOException e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return new SP();
	}
}