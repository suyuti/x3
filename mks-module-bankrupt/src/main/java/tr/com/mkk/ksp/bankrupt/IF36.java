package tr.com.mkk.ksp.bankrupt;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bankrupt.orm.BankruptSuspendInfo;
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

@Component(name = MksComponent.Bankrupt)
public class IF36 {

	/**
	 * <b>Servis adi: </b>BANKRUPT_NEW_BANKRUPT_SUSPEND_INFO_ENTRY <br>
	 * <b>Amac: </b>BankruptSuspendInfo kaydı yaratır. <br>
	 * <b>Spec: </b> <br>
	 * <b>Input: </b>MBR_ID veya REGISTRY_NO veya EXECUTIVE_OFFICE veya
	 * DECISION_NUMBER SENDER_MEMBER,SENDER,MESSAGE_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BANKRUPT_NEW_BANKRUPT_SUSPEND_INFO_ENTRY)
	public SP createBankruptSuspendInfo(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();
			String mbrId = (spin.existsKey("MBR_ID") && !"".equals(spin.getAsString("MBR_ID"))) ? spin.getAsString("MBR_ID") : "";
			String registryNo = (spin.existsKey("REGISTRY_NO") && !"".equals(spin.getAsString("REGISTRY_NO"))) ? spin.getAsString("REGISTRY_NO") : "";
			String executiveOffice = (spin.existsKey("EXECUTIVE_OFFICE") && !"".equals(spin.getAsString("EXECUTIVE_OFFICE")))
					? spin.getAsString("EXECUTIVE_OFFICE") : "";
			String decisionNumber = (spin.existsKey("DECISION_NUMBER") && !"".equals(spin.getAsString("DECISION_NUMBER")))
					? spin.getAsString("DECISION_NUMBER") : "";

			// Y123
			String investorOid = validateAndGetInvestorOid(registryNo);
			String mbrOid = getMbrOid(mbrId);
			// YB05
			if (!spin.getAsString("SENDER_MEMBER").equals(KSPConstants.MKK_CODE))
				checkAccountExistance(mbrId, registryNo);

			// # IF03: Bildiren Kurum alanı Max 100 karakter olabilir,boş
			// geçilemez.
			if (StringUtils.isBlank(executiveOffice) || executiveOffice.length() > 100) {
				throw new KSPException(ErrorConstants.IF03_errorCode, "Bildiren Kurum alanı Max 100 karakter olabilir,boş geçilemez.");
			}

			// IF04: Karar No alanı Max 50 karakter olabilir,boş geçilemez.
			if (StringUtils.isBlank(decisionNumber) || decisionNumber.length() > 50) {
				throw new KSPException(ErrorConstants.IF04_errorCode, "Karar No alanı Max 50 karakter olabilir,boş geçilemez.");
			}

			BankruptSuspendInfo bsi = new BankruptSuspendInfo();
			bsi.setInvestorOid(investorOid);
			bsi.setMbrIdOid(mbrOid);
			bsi.setExecutiveOffice(executiveOffice);
			bsi.setDecisionNumber(decisionNumber);
			bsi.setOpStat("GR");
			bsi.setEntryMsgIdOid(spin.getAsString("MESSAGE_OID"));
			bsi.setMbrUserCode(spin.getAsString("SENDER"));
			session.save(bsi);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * BANKRUPT_DELETE_ENTRY_BANKRUPT_SUSPEND_INFO
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BANKRUPT_DELETE_ENTRY_BANKRUPT_SUSPEND_INFO)
	public SP deleteBankruptSuspendInfo(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			/**
			 * BANKRUPT_SUSPEND_DELETE_ENTRY mesaj fonksiyonu ile kaydın
			 * OP_STAT='SG' olarak güncellenir. İFLAS ERTELEME BİLGİLERİ
			 * (BANKRUPT_SUSPEND_INFOS) listesindeki DELETE_ENTRY_MSG_ID_OID
			 * alanı bu işlem sonrası doldurulur.
			 */
			String bsiOid = spin.getAsString("OBJID");
			session = HibernateUtil.getSession();

			BankruptSuspendInfo bsi = session.get(BankruptSuspendInfo.class, bsiOid);

			/** IF01: İşlem yapılacak kaydın durum kodu 'ON' olmalıdır. */
			if (!"ON".equals(spin.getAsString("OP_STAT")))
				throw new KSPException(ErrorConstants.IF01_errorCode, "İşlem yapılacak kaydın durum kodu 'ON' olmalıdır.");

			bsi.setOpStat("SG");
			bsi.setDeleteMsgIdOid(spin.getAsString("MESSAGE_OID"));

			session.update(bsi);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * BANKRUPT_APPROVE_BANKRUPT_SUSPEND_INFO_ENTRY
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BANKRUPT_APPROVE_BANKRUPT_SUSPEND_INFO_ENTRY)
	public SP approveBankruptSuspendInfo(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {

			/**
			 * (BANKRUPT_SUSPEND_APPROVE) mesaj fonksiyonu ile OP_STAT='GR' olan
			 * kayıtların OP_STAT='ON' OP_STAT='SG' olan kayıtların OP_STAT='SO'
			 * olarak güncellenir. APPROVE_MSG_ID_OID alanı bu işlem sonrası
			 * doldurulur.
			 */

			String bsiOid = spin.getAsString("OBJID");
			session = HibernateUtil.getSession();

			BankruptSuspendInfo bsi = session.get(BankruptSuspendInfo.class, bsiOid);

			/** Y123: Sicil Numarası yatırımcı listesinde tanımlı olmalıdır. */
			validateAndGetInvestorOid(spin.getAsString("REGISTRY_NO"));

			if ("GR".equals(bsi.getOpStat())) {
				/**
				 * YB05: Güncellenecek kaydın durumu 'GR' ise ve İşlem yapan Üye
				 * MKK değil ise Yatırımcının ilgili üyede hesabı olmalıdır.
				 */
				if (!spin.getAsString("SENDER_MEMBER").equals(KSPConstants.MKK_CODE))
					checkAccountExistance(spin.getAsString("MBR_ID"), spin.getAsString("REGISTRY_NO"));

				bsi.setOpStat("ON");

			}
			else if ("SG".equals(bsi.getOpStat())) {
				bsi.setOpStat("SO");

			}
			else {/**
					 * IF02: İşlem yapılacak kaydın durum kodu 'GR' veya 'SG'
					 * olmalıdır.
					 */
				throw new KSPException(ErrorConstants.IF02_errorCode, "İşlem yapılacak kaydın durum kodu 'GR' veya 'SG' olmalıdır.");
			}

			bsi.setApproveMsgIdOid(spin.getAsString("MESSAGE_OID"));

			session.update(bsi);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * BANKRUPT_CANCEL_BANKRUPT_SUSPEND_INFO_ENTRY
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BANKRUPT_CANCEL_BANKRUPT_SUSPEND_INFO_ENTRY)
	public SP cancelBankruptSuspendInfo(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {

			/**
			 * (BANKRUPT_SUSPEND_CANCEL) mesaj fonksiyonu ile OP_STAT='GR' olan
			 * kayıtların OP_STAT='IP' OP_STAT='SG' olan kayıtların
			 * OP_STAT='ON';(Silme Giriş Öncesi OP_STAT'ı) olarak güncellenir.
			 * CANCEL_MSG_ID_OID alanı bu işlem sonrası doldurulur.
			 */

			String bsiOid = spin.getAsString("OBJID");
			session = HibernateUtil.getSession();

			BankruptSuspendInfo bsi = session.get(BankruptSuspendInfo.class, bsiOid);

			/** Y123: Sicil Numarası yatırımcı listesinde tanımlı olmalıdır. */
			validateAndGetInvestorOid(spin.getAsString("REGISTRY_NO"));

			if ("GR".equals(bsi.getOpStat())) {
				/**
				 * YB05: Güncellenecek kaydın durumu 'GR' ise ve İşlem yapan Üye
				 * MKK değil ise Yatırımcının ilgili üyede hesabı olmalıdır.
				 */
				if (!spin.getAsString("SENDER_MEMBER").equals(KSPConstants.MKK_CODE))
					checkAccountExistance(spin.getAsString("MBR_ID"), spin.getAsString("REGISTRY_NO"));

				bsi.setOpStat("IP");
			}
			else if ("SG".equals(bsi.getOpStat())) {
				bsi.setOpStat("ON");

			}
			else {// hata
				throw new KSPException(ErrorConstants.IF02_errorCode, "İşlem yapılacak kaydın durum kodu 'GR' veya 'SG' olmalıdır.");
			}

			bsi.setCancelMsgIdOid(spin.getAsString("MESSAGE_OID"));

			session.update(bsi);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * BANKRUPT_EXISTS_BANKRUPT_SUSPEND_INFO
	 * 
	 * @param spin {REGISTRY_NO}
	 * @return {boolean:EXISTS}
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BANKRUPT_EXISTS_BANKRUPT_SUSPEND_INFO)
	public SP existsBankruptSuspendInfoForRegistryNo(SP spin) throws KSPException {
		return new SP().put("EXISTS",
				ServiceExecuter.execute(new SP().setServiceName(
						MksServiceEnum.BANKRUPT_LIST_BANKRUPT_SUSPEND_INFOS)
						.put("REGISTRY_NO", spin.get("REGISTRY_NO")).put("OP_STATS", "ON,SG"))
						.getSize("SUSPEND_INFOS") > 0);

	}

	/**
	 * BANKRUPT_LIST_BANKRUPT_SUSPEND_INFOS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BANKRUPT_LIST_BANKRUPT_SUSPEND_INFOS)
	public SP listBankruptSuspendInfos(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			String objid = (spin.existsKey("OBJID") && !"".equals(spin.getAsString("OBJID"))) ? spin.getAsString("OBJID") : "";
			String mbrId = (spin.existsKey("MBR_ID") && !"".equals(spin.getAsString("MBR_ID"))) ? spin.getAsString("MBR_ID") : "";
			String registryNo = (spin.existsKey("REGISTRY_NO") && !"".equals(spin.getAsString("REGISTRY_NO"))) ? spin.getAsString("REGISTRY_NO") : "";
			String executiveOffice = (spin.existsKey("EXECUTIVE_OFFICE") && !"".equals(spin.getAsString("EXECUTIVE_OFFICE")))
					? spin.getAsString("EXECUTIVE_OFFICE") : "";
			String decisionNumber = (spin.existsKey("DECISION_NUMBER") && !"".equals(spin.getAsString("DECISION_NUMBER")))
					? spin.getAsString("DECISION_NUMBER") : "";
			String[] opStats = StringUtils
					.split(((spin.existsKey("OP_STATS") && !"".equals(spin.getAsString("OP_STATS"))) ? spin.getAsString("OP_STATS") : ""), ",");

			session = HibernateUtil.getSession();

			StringBuilder strBuf = new StringBuilder();
			strBuf.append("select bsi.objid, mbr.mbrId, inv.registryNo, bsi.executiveOffice ,bsi.decisionNumber, bsi.opStat  "
					+ "from BankruptSuspendInfo bsi, Member mbr, Investor inv "
					+ "where bsi.mbrIdOid = mbr.objid and bsi.investorOid=inv.objid "
					+ ("".equals(objid) ? "" : " and bsi.objid=:oid ")
					+ ("".equals(mbrId) ? "" : " and mbr.mbrId=:mi ")
					+ ("".equals(registryNo) ? "" : " and inv.registryNo=:rn ")
					+ ("".equals(executiveOffice) ? "" : " and bsi.executiveOffice =:eo ")
					+ ("".equals(decisionNumber) ? "" : " and bsi.decisionNumber =:dn ")
					+ ((opStats.length > 0) ? " and bsi.opStat in ( :os ) " : ""));

			Query<?> query = session.createQuery(strBuf.toString());

			if (!"".equals(objid)) {
				query.setParameter("oid", objid);
			}
			if (!"".equals(mbrId)) {
				query.setParameter("mi", mbrId);
			}
			if (!"".equals(registryNo)) {
				query.setParameter("rn", Integer.parseInt(registryNo));
			}
			if (!"".equals(executiveOffice)) {
				query.setParameter("eo", executiveOffice);
			}
			if (!"".equals(decisionNumber)) {
				query.setParameter("dn", decisionNumber);
			}
			if (opStats.length > 0) {
				query.setParameterList("os", opStats);
			}
			List list = query.list();
			int rowCount;
			for (rowCount = 0; rowCount < list.size(); rowCount++) {
				Object[] row = (Object[]) list.get(rowCount);
				spout.put("SUSPEND_INFOS", rowCount, "OBJID", row[0].toString());
				spout.put("SUSPEND_INFOS", rowCount, "MBR_ID", row[1].toString());
				spout.put("SUSPEND_INFOS", rowCount, "REGISTRY_NO", row[2].toString());
				spout.put("SUSPEND_INFOS", rowCount, "EXECUTIVE_OFFICE", row[3].toString());
				spout.put("SUSPEND_INFOS", rowCount, "DECISION_NUMBER", row[4].toString());
				spout.put("SUSPEND_INFOS", rowCount, "OP_STAT", row[5].toString());
				spout.put("SUSPEND_INFOS", rowCount, "OP_STAT_DESC", getOpStatDesc(row[5].toString()));
			}
			spout.put("ROW_COUNT", rowCount);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	private static String getOpStatDesc(String opStat) {
		if ("GR".equals(opStat))
			return "GİRİŞ";
		if ("ON".equals(opStat))
			return "ONAY";
		if ("SG".equals(opStat))
			return "SİLME GİRİŞ";
		if ("SO".equals(opStat))
			return "SİLME ONAY";
		if ("IP".equals(opStat))
			return "IPTAL";
		return "";
	}

	/**
	 * mbrId ile servisi cagir, uye yoksa hata at
	 * 
	 * @param mbrId
	 * @return
	 * @throws KSPException
	 */
	private static String getMbrOid(String mbrId) throws KSPException {

		SP tmpSp = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER).put("MEMBER_ID", mbrId));
		if (tmpSp.isEmpty()) {
			throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { mbrId });
		}
		else
			return tmpSp.getAsString("MBR_OID");
	}

	/**
	 * sicil no ile servisi cagir sicil yoksa hata at
	 * 
	 * @param registryNo
	 * @return
	 * @throws KSPException
	 */
	private static String validateAndGetInvestorOid(String registryNo) throws KSPException {
		SP invSp = new SP();
		invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
		invSp.put("CRI_REG_NO", registryNo);
		invSp.put("INV_STAT", KSPConstants.HEPSI);
		invSp = ServiceExecuter.execute(invSp);

		if (invSp.isEmpty()) {
			throw new KSPException(ErrorConstants.Y123_errorCode, "yatırımcı sicil numarası sistemde kayıtlı olmalıdır.");
		}
		return invSp.getAsString("INV_OID");
	}

	/**
	 * sicile ait uyede hesap var mi kontrol et
	 * 
	 * @param mbrId
	 * @param registryNo
	 * @throws KSPException
	 */
	private static void checkAccountExistance(String mbrId, String registryNo) throws KSPException {

		SP tmpSP = new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
		tmpSP.put("CRI_REG_NO", registryNo);
		tmpSP.put("MBR_ID", mbrId);

		tmpSP = ServiceExecuter.execute(tmpSP);

		if (tmpSP.getSize("LIST") <= 0)
			throw new KSPException(ErrorConstants.YB05_errorCode, "Yatırımcının Seçilen Üyede Hesabı Olmalıdır");
	}

}