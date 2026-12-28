package tr.com.mkk.ksp.ohsp.internal;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ohsp.orm.OhspContractMap;
import tr.com.mkk.ksp.ohsp.orm.OhspTransactionMap;

/**
 *
 */
@Component(name = MksComponent.OHSP)
public class OhspUtil {

	/**
	 * Notification'a bildirim yapılacak...
	 * 
	 * @param spin
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 */
	public static void call_NOTIFICATIONInNewTx(SP spin,
			String orderIndex,
			String errorCode,
			String errorDescription) throws KSPException {

		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		ServiceExecuter.executeInNewTx(spNotification);
	}

	public static void makeNotification(SP spin, String orderIndex, String errorCode, String errorDescription) throws KSPException {

		SP spNotification = new SP();
		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		ServiceExecuter.execute(spNotification);

	}

	/**
	 * ohsp sözleşme detayının öğrenilmesinde kullanılacak... Değer bulamazsa null döndürür...
	 * 
	 * @param messageId,orderNo
	 * @return RastEntry
	 */
	public static OhspContractMap getOhspContractInfo(String contractDate, BigDecimal contractNo) throws KSPException {
		OhspContractMap transferDetail = new OhspContractMap();
		if (contractDate == null) {
			throw new KSPException(ErrorConstants.TM414_errorCode, "Sözleşme tarihi boş....");
		}
		if (contractNo == null) {
			throw new KSPException(ErrorConstants.F051_errorCode, "Sözleşme numarası boş....");
		}

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select re from OhspContractMap as re " +
					"where re.contractDate=to_date(:contractDate,'YYYYMMDD') " +
					"and re.contractNumber=:contractNo ");
			query.setParameter("contractDate", contractDate);
			query.setParameter("contractNo", contractNo);
			query.setMaxResults(1);
			List it = query.list();
			if (it.isEmpty()) {
				throw new KSPException(ErrorConstants.OD01_errorCode, " İlgili sözleşmenin sistemde kaydı bulunamadı");
			}
			if (it.size() == 1) {
				if (it.get(0) == null) {
					throw new KSPException(ErrorConstants.OD01_errorCode, " İlgili sözleşmenin sistemde kaydı bulunamadı");
				}
				transferDetail = (OhspContractMap) it.get(0);
			}
			session.flush();
		}
		catch (Exception e) {

			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return transferDetail;

	}

	/**
	 * <b>Servis adi: </b>MKK_IS_ACCOUNT_IN_OHSP_CONTRACT_MAP <br>
	 * <b>Amac: </b> hesabın listede yer alıp almadığını kontrol eder. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>CSD_ACC_ID_OID <br>
	 * <b>Output:</b>RESULT
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_IS_ACCOUNT_IN_OHSP_CONTRACT_MAP)
	public SP isAccountInOhspContractMap(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();

		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			String accountOid = inSp.getAsString("CSD_ACC_ID_OID");

			query = session
					.createQuery("select re from OhspContractMap as re " +
							"where re.lendAccountNoOid=:accountOid or re.borrowAccountNoOid=:accountOid ");
			query.setParameter("accountOid", accountOid);

			List list = query.list();
			if (!list.isEmpty())
				outSp.put("RESULT", true);
			else
				outSp.put("RESULT", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return outSp;
	}

	/**
	 * Girilen sözleşme no ve tarihe göre ilgili sözleşme kaydının sistemde olup olmadığı bilgisini döner
	 * 
	 * @param contractDate
	 * @param contractNo
	 * @return
	 * @throws KSPException
	 */
	public static OhspContractMap isOhspContractExist(String contractDate, BigDecimal contractNo) throws KSPException {
		OhspContractMap transferDetail = null;
		if (contractDate == null) {
			throw new KSPException(ErrorConstants.TM414_errorCode, "Sözleşme tarihi boş....");
		}
		if (contractNo == null) {
			throw new KSPException(ErrorConstants.F051_errorCode, "Sözleşme numarası boş....");
		}

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select re from OhspContractMap as re " +
					"where re.contractDate=to_date(:contractDate,'YYYYMMDD') " +
					"and re.contractNumber=:contractNo ");
			query.setParameter("contractDate", contractDate);
			query.setParameter("contractNo", contractNo);
			query.setMaxResults(1);
			List it = query.list();
			if (it.size() == 1) {
				transferDetail = (OhspContractMap) it.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return transferDetail;
	}

	/**
	 * Girilen sözleşme no, tarih ve kıymet bilgilerine göre ilgili sözleşme hareket kaydının sistemde olup olmadığı bilgisini döner
	 * 
	 * @param contractNo
	 * @param contractDate
	 * @param isinMicOid
	 * @param adddefCodeOid
	 * @return
	 * @throws KSPException
	 */
	public static OhspTransactionMap isOhspTransactionExist(String contractDate, BigDecimal contractNo, String isinMicOid, String adddefCodeOid)
			throws KSPException {
		OhspTransactionMap transferDetail = null;
		if (contractDate == null) {
			throw new KSPException(ErrorConstants.TM414_errorCode, "Sözleşme tarihi boş....");
		}
		if (contractNo == null) {
			throw new KSPException(ErrorConstants.F051_errorCode, "Sözleşme numarası boş....");
		}

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select rt from OhspTransactionMap as rt, OhspContractMap as rc " +
					"where rc.contractDate=to_date(:contractDate,'YYYYMMDD') " +
					"and rc.contractNumber=:contractNo " +
					"and rc.objid = rt.contractNoOid " +
					"and rt.isinMicOid =:isinMicOid " +
					"and rt.addDefCodeOid =:addDefCodeOid");
			query.setParameter("contractDate", contractDate);
			query.setParameter("contractNo", contractNo);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("addDefCodeOid", adddefCodeOid);
			query.setMaxResults(1);
			List it = query.list();
			if (it.size() == 1) {
				transferDetail = (OhspTransactionMap) it.get(0);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return transferDetail;
	}

	/**
	 * ohsp hareket detayının öğrenilmesinde kullanılacak...
	 * 
	 * @param contractDate
	 * @param contractNo
	 * @return
	 * @throws KSPException
	 */
	public static List getOhspTransactionInfoByIsin(
			String contractDate,
			BigDecimal contractNo, String isinMicOid, String addDefCodeOid) throws KSPException {

		if (contractDate == null)
			throw new KSPException(ErrorConstants.TM414_errorCode, "Sözleşme tarihi boş....");
		if (contractNo == null)
			throw new KSPException(ErrorConstants.F051_errorCode, "Sözleşme numarası boş....");
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select re from OhspTransactionMap as re, OhspContractMap as cm " +
					"where cm.objid=re.contractNoOid and re.contractDate=to_date(:contractDate,'YYYYMMDD') " +
					"and cm.contractNumber=:contractNo " +
					"and re.isinMicOid=:isinMicOid " +
					"and re.addDefCodeOid=:addDefCodeOid");
			query.setParameter("contractDate", contractDate);
			query.setParameter("contractNo", contractNo);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("addDefCodeOid", addDefCodeOid);

			List list = query.list();
			if (list.isEmpty())
				throw new KSPException(ErrorConstants.OD18_errorCode,
						"Sözleşmeye ait, mesajda belirtilen (MIC,ISIN,Ek Tanım) ı içeren  detay kaydı bulunamadı");
			return list;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Alt Hesap bilgilerini almak için kullanılacak service için kullanılacak..
	 * 
	 * @param subAccountCode
	 * @return
	 * @throws KSPException
	 */
	public static SP call_GET_SUBACCOUNT_SERVICE_BY_CODE(String subAccountCode) throws KSPException {
		SP subAccountSP = new SP();
		subAccountSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		subAccountSP.put("subAccCode", subAccountCode);
		SP subAccountOutSP = ServiceExecuter.execute(subAccountSP);
		if (subAccountOutSP.isEmpty())
			throw new KSPException(ErrorConstants.Y001_errorCode, subAccountCode + " kodu ile tanımlı alt hesap türü bulunamadı.");
		return subAccountOutSP;
	}

	/**
	 * Mesajı gönderenin ilgili işlem için yetkisi var mı?
	 * 
	 * @param orderSP
	 * @throws KSPException
	 */
	/**
	 * 
	 */
	public static void call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(SP orderSP) throws KSPException {
		SP message = new SP();
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			message.put("USER_CODE", orderSP.getAsString("USER_CODE"));
			message.put("MSG_TYPE", orderSP.getAsString("MSG_TYPE"));
			message.put("MSG_PURPOSE", orderSP.getAsString("MSG_PURPOSE"));
			// check the SmartCard ....
			if (orderSP.existsKey("MBR_ID_OID"))
				message.put("MBR_ID_OID", orderSP.getAsString("MBR_ID_OID"));
			else if (orderSP.existsKey("MBR_ID"))
				message.put("MBR_ID", orderSP.getAsString("MBR_ID"));

			if (!ServiceExecuter.execute(message).existsKey("AUTH_ID_OID"))
				throw new KSPException(ErrorConstants.MY19_errorCode, "Mesajı gönderenin ilgili kurumdan kıymet transfer etmeye yetkisi yok");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * TALİMAT KODUNA KARŞILIK TALİMAT KOD OID BILGISI DONUYOR...
	 * 
	 * @param instCode
	 * @return
	 * @throws KSPException
	 */
	public static SP call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(String instCode) throws KSPException {
		SP instructionCodeSP = new SP();
		instructionCodeSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instructionCodeSP.put("MKK_INST_CODE", instCode);
		SP instructionCodeOutSP = null;
		instructionCodeOutSP = ServiceExecuter.execute(instructionCodeSP);
		if (instructionCodeOutSP.isEmpty())
			throw new KSPException(instCode + " ile tanımlı talimat tipi tanımlı değil.");
		return instructionCodeOutSP;
	}

	@RemoteService
	@MksService(serviceName = MksServiceEnum.EYATIRIMCI_CREATE_OD_REPORT)
	public SP createODReportForEYatirimci(SP spIn) throws KSPException, SQLException {
		SP spOut = new SP();

		ResultSet result = null;
		Connection connection = null;
		PreparedStatement preStmt = null;

		try {
			String today = new MKKDateTime(true).toDateString();
			String accNo = spIn.getAsStringNotFound("ACC_NO");
			String memberID = spIn.getAsStringNotFound("MBR_ID");
			String registryNo = spIn.getAsStringNotFound("REGISTRY_NO");

			boolean isGetByAccountNo = false;
			if (StringUtils.isNotBlank(memberID) && StringUtils.isNotBlank(accNo))
				isGetByAccountNo = true;
			else if (StringUtils.isNotBlank(registryNo))
				isGetByAccountNo = false;
			else
				throw new KSPException(ErrorConstants.OD27_errorCode, "Üye-hesap veya sicil bilgisi ile sorgulama yapılabilir.");

			StringBuilder queryBuilder = new StringBuilder();
			// First part for LEND
			queryBuilder.append(getODReportQueryPart(false, isGetByAccountNo));

			// Union
			queryBuilder.append(" UNION ALL ");

			// Second part for LEND
			queryBuilder.append(getODReportQueryPart(true, isGetByAccountNo));

			// Order by
			queryBuilder.append(" ORDER BY isin, sozlesme_no DESC");

			// Get connection
			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);

			// Create preparedStatement
			preStmt = connection.prepareStatement(queryBuilder.toString());

			int index = 1;
			// First part parameter setting
			preStmt.setString(index++, today);
			if (isGetByAccountNo) {
				preStmt.setString(index++, memberID);
				preStmt.setString(index++, accNo);
			}
			else
				preStmt.setString(index++, registryNo);

			// Second part parameter setting
			preStmt.setString(index++, today);
			if (isGetByAccountNo) {
				preStmt.setString(index++, memberID);
				preStmt.setString(index++, accNo);
			}
			else
				preStmt.setString(index++, registryNo);

			result = preStmt.executeQuery();
			int row = 0;
			while (result.next()) {
				spOut.put("CORE_DATA", row, "UYE", result.getString("UYE"));
				spOut.put("CORE_DATA", row, "HESAP", result.getString("HESAP"));
				spOut.put("CORE_DATA", row, "SICIL", result.getString("SICIL"));
				spOut.put("CORE_DATA", row, "AD", result.getString("AD"));
				spOut.put("CORE_DATA", row, "SOYAD", result.getString("SOYAD"));
				spOut.put("CORE_DATA", row, "UNVAN", result.getString("UNVAN"));
				spOut.put("CORE_DATA", row, "VADE_TARIHI", result.getString("VADE_TARIHI"));
				spOut.put("CORE_DATA", row, "ISLEM_SONUC", result.getString("ISLEM_SONUC"));
				spOut.put("CORE_DATA", row, "ISLEM_TIPI", result.getString("ISLEM_TIPI"));
				spOut.put("CORE_DATA", row, "KAPANMA_TARIHI", result.getString("KAPANMA_TARIHI"));
				spOut.put("CORE_DATA", row, "KOMISYON", result.getString("KOMISYON"));
				spOut.put("CORE_DATA", row, "SOZLESME_NO", result.getString("SOZLESME_NO"));
				spOut.put("CORE_DATA", row, "ISLEM_TARIHI", result.getString("ISLEM_TARIHI"));
				spOut.put("CORE_DATA", row, "T_ISLEM_TIPI", result.getString("T_ISLEM_TIPI"));
				spOut.put("CORE_DATA", row, "ISIN", result.getString("ISIN"));
				spOut.put("CORE_DATA", row, "MIC", result.getString("MIC"));
				spOut.put("CORE_DATA", row, "EK_TANIM", result.getString("EK_TANIM"));
				spOut.put("CORE_DATA", row, "ADET", result.getString("KALAN_ADET"));
				spOut.put("CORE_DATA", row, "VALOR_TARIHI", result.getString("VALOR_TARIHI"));
				spOut.put("CORE_DATA", row, "EK_TANIM_ACIKLAMA", result.getString("EK_TANIM_ACIKLAMA"));

				row++;
			}
		}
		catch (SQLException e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(preStmt);
			JdbcUtil.close(connection);
		}

		return spOut;
	}

	/**
	 * Hesabın ilgili alt hesabı için ilgili kıymetteki bakiyesini getirir Sadece giriş aşamalarında kullanılır.
	 * 
	 * @return
	 * @throws KSPException
	 */
	public static SP call_INSTRUCTION_GET_ACCOUNT_BALANCES(String accOid, String subAccOid, String isinMicOid, String addDefCodeOid)
			throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spIn.put("ACCOUNT_OID", accOid);
		spIn.put("SUBACCOUNT_OID", subAccOid);
		spIn.put("ISINMIC_OID", isinMicOid);
		spIn.put("GET_ALL_BALANCES", "");
		if (!"".equals(addDefCodeOid))
			spIn.put("ADD_DEF_CODE_OID", addDefCodeOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Verilen althesaba ait tüm bakiyeleri dönen servisi çağırır
	 * 
	 * @return SP bakiye bilgileri içeren SP
	 * @throws KSPException
	 */
	public static SP call_BALANCE_GET_SUBACCOUNT_BALANCES(String subAccOid, String subAccount) throws KSPException {
		SP subAccBalance = new SP();
		subAccBalance.setServiceName(MksServiceEnum.BALANCE_GET_SUBACCOUNT_BALANCES);
		subAccBalance.put("SUBACCOUNT_OID", subAccOid);
		if (subAccount.equals(KSPConstants.ODUNC_ALICI_HISSE_SENEDI_PIYASASI_ALT_HESABI)) {
			subAccBalance.put("VALID_FROM", MKKDateTimeUtil.addDays(-1).toString());
		}
		return ServiceExecuter.execute(subAccBalance);
	}

	/**
	 * Servis Adı: OHSP_GET_INVESTOR_INFO Input olarak REGISTRY_NO,BALANCE_DATE ve PROCESS_TYPE parametreleri alan PROCESS_TYPE: LEND veya BORROW olabilir BALANCE_DATE yyyyMMdd sormatında olmalıdır bu
	 * karşılık olarak tabloda kayıtlar dönen metod Tabloda her bir sıra kayıt yandaki şekilde -> Örnek kayıt =Hisse senedi,TRAMIPAZ91J8-A,MIPAZ-E,DHA,51237, Ödünç Alan,05/05/2008,300.000
	 * 
	 * @param spin
	 * @return
	 */
	@MksService(serviceName = MksServiceEnum.OHSP_GET_INVESTOR_INFO)
	public SP getOhspGeneralInfo(SP spin) throws KSPException, SQLException {
		SP outSP = new SP();
		StringBuilder sqlString = new StringBuilder();
		Connection conn = null;
		PreparedStatement stat = null;
		ResultSet rs = null;

		try {

			if (!spin.existsKey("REGISTRY_NO"))
				throw new IllegalArgumentException("Üye bilgisi gönderilmelidir.");
			if (!spin.existsKey("BALANCE_DATE"))
				throw new IllegalArgumentException("Bakiye tarih bilgisi gönderilmelidir.");
			if (!spin.existsKey("PROCESS_TYPE"))
				throw new IllegalArgumentException("İşlem tipi gönderilmelidir.");

			String islem = spin.getAsString("PROCESS_TYPE");

			sqlString.append("select * from ( ");
			sqlString.append(
					"select kiymet_turu,kiymet,ek_tanim,borsa_kodu,grup_kodu,uye,hesapno,durum,tarih,SUM(miktar) toplam,alan_uye,alan_hesap,kiymet_turu_aciklama");

			sqlString.append(" from ( ");

			sqlString.append(
					" select st.sec_type_code kiymet_turu,i.ISIN kiymet,sad.ADD_DEF_CODE ek_tanim, im.EXCH_CODE borsa_kodu,im.GROUP_CODE grup_kodu, mbr.MBR_ID uye, accinmbr.MBR_ACC_NO hesapno,");
			sqlString.append(
					" 'Ödünç Veren' durum, to_char(oc.MATURITY_DATE,'dd/MM/yyyy') tarih, ot.AMOUNT miktar, oc.BORROW_ACC_ID_OID alan_hesap, oc.BORROW_MBR_ID_OID alan_uye, ");
			sqlString.append(" st.COMM_SEC_TYPE_DESC kiymet_turu_aciklama ");
			sqlString.append(" from investors inv, account_identities accin, accs_in_mbrs accinmbr, members mbr, isins i, mics m, isins_mics im,");
			sqlString.append(" ohsp_contracts oc, ohsp_transactions ot,sec_additional_defs sad, sec_types st");
			sqlString.append(" where");
			sqlString.append(" accin.REGISTRY_NO_OID = inv.OBJID");
			sqlString.append(" and accin.CSD_ACC_ID_OID = accinmbr.CSD_ACC_ID_OID");
			sqlString.append(" and accinmbr.MBR_ID_OID = mbr.OBJID");
			if (islem.equalsIgnoreCase(OhspConstants.VEREN)) {
				sqlString.append(" and oc.LEND_ACC_ID_OID = accin.CSD_ACC_ID_OID");
				sqlString.append(" and oc.LEND_MBR_ID_OID = mbr.OBJID");
			}
			else {
				sqlString.append(" and oc.BORROW_ACC_ID_OID = accin.CSD_ACC_ID_OID");
				sqlString.append(" and oc.BORROW_MBR_ID_OID = mbr.OBJID");
			}
			sqlString.append(" and oc.OBJID = ot.CONTRACTNO_OID");
			sqlString.append(" and oc.CONTRACT_DATE = ot.CONTRACT_DATE");
			sqlString.append(" and ot.ISIN_MIC_OID = im.OBJID");
			sqlString.append(" and im.ISIN_OID = i.OBJID");
			sqlString.append(" and im.MIC_OID = m.OBJID");
			sqlString.append(" and sad.OBJID = ot.ADD_DEF_CODE_OID");
			sqlString.append(" and i.DET_CLASS_CODE = st.SEC_TYPE_CODE");

			sqlString.append(" and oc.MATURITY_DATE > to_Date(?,'yyyyMMdd') ");
			sqlString.append(" and oc.VALUE_DATE <= to_Date(?,'yyyyMMdd') ");
			sqlString.append(" and oc.CONTRACT_DATE <= to_Date(?,'yyyyMMdd') ");
			sqlString.append(" and ot.tranx_date <= to_Date(?,'yyyyMMdd') ");
			sqlString.append(" and inv.REGISTRY_NO = ?");
			sqlString.append(" and inv.RECORD_STATUS = 'A'");
			sqlString.append(" and accin.RECORD_STATUS = 'A'");
			sqlString.append(" and accinmbr.RECORD_STATUS = 'A'");
			sqlString.append(" and mbr.RECORD_STATUS = 'A'");
			sqlString.append(" and i.RECORD_STATUS = 'A'");
			sqlString.append(" and m.RECORD_STATUS = 'A'");
			sqlString.append(" and oc.RECORD_STATUS = 'A'");
			sqlString.append(" and ot.RECORD_STATUS = 'A'");
			sqlString.append(" and sad.RECORD_STATUS = 'A'");
			sqlString.append(" and ot.TRANX_TYPE ='A'");

			sqlString.append(" union all");

			sqlString.append(
					" select st.sec_type_code kiymet_turu,i.ISIN kiymet,sad.ADD_DEF_CODE ek_tanim,im.EXCH_CODE borsa_kodu,im.GROUP_CODE grup_kodu, mbr.MBR_ID uye, accinmbr.MBR_ACC_NO hesapno,");
			sqlString.append(
					" 'Ödünç Veren' durum, to_char(oc.MATURITY_DATE,'dd/MM/yyyy') tarih, -ot.AMOUNT miktar, oc.BORROW_ACC_ID_OID alan_uye, oc.BORROW_MBR_ID_OID alan_hesap, ");
			sqlString.append(" st.COMM_SEC_TYPE_DESC kiymet_turu_aciklama ");
			sqlString.append(" from investors inv, account_identities accin, accs_in_mbrs accinmbr, members mbr, isins i, mics m, isins_mics im,");
			sqlString.append(" ohsp_contracts oc, ohsp_transactions ot, sec_additional_defs sad, sec_types st");
			sqlString.append(" where");
			sqlString.append(" accin.REGISTRY_NO_OID = inv.OBJID");
			sqlString.append(" and accin.CSD_ACC_ID_OID = accinmbr.CSD_ACC_ID_OID");
			sqlString.append(" and accinmbr.MBR_ID_OID = mbr.OBJID");
			if (islem.equalsIgnoreCase(OhspConstants.VEREN)) {
				sqlString.append(" and oc.LEND_ACC_ID_OID = accin.CSD_ACC_ID_OID");
				sqlString.append(" and oc.LEND_MBR_ID_OID = mbr.OBJID");
			}
			else {
				sqlString.append(" and oc.BORROW_ACC_ID_OID = accin.CSD_ACC_ID_OID");
				sqlString.append(" and oc.BORROW_MBR_ID_OID = mbr.OBJID");
			}
			sqlString.append(" and oc.OBJID = ot.CONTRACTNO_OID");
			sqlString.append(" and oc.CONTRACT_DATE = ot.CONTRACT_DATE");
			sqlString.append(" and ot.ISIN_MIC_OID = im.OBJID");
			sqlString.append(" and im.ISIN_OID = i.OBJID");
			sqlString.append(" and im.MIC_OID = m.OBJID");
			sqlString.append(" and sad.OBJID = ot.ADD_DEF_CODE_OID");
			sqlString.append(" and i.DET_CLASS_CODE = st.SEC_TYPE_CODE");
			sqlString.append(" and oc.MATURITY_DATE > to_Date(?,'yyyyMMdd') ");
			sqlString.append(" and oc.VALUE_DATE <= to_Date(?,'yyyyMMdd') ");
			sqlString.append(" and oc.CONTRACT_DATE <= to_Date(?,'yyyyMMdd') ");
			sqlString.append(" and ot.tranx_date <= to_Date(?,'yyyyMMdd') ");
			sqlString.append(" and inv.REGISTRY_NO = ?");
			sqlString.append(" and ot.TRANX_TYPE ='V'");
			sqlString.append(" and inv.RECORD_STATUS = 'A'");
			sqlString.append(" and accin.RECORD_STATUS = 'A'");
			sqlString.append(" and accinmbr.RECORD_STATUS = 'A'");
			sqlString.append(" and mbr.RECORD_STATUS = 'A'");
			sqlString.append(" and i.RECORD_STATUS = 'A'");
			sqlString.append(" and m.RECORD_STATUS = 'A'");
			sqlString.append(" and oc.RECORD_STATUS = 'A'");
			sqlString.append(" and ot.RECORD_STATUS = 'A'");
			sqlString.append(" and sad.RECORD_STATUS = 'A'");
			sqlString.append(" )");
			sqlString.append(
					" group by kiymet_turu,kiymet,ek_tanim,borsa_kodu,grup_kodu,uye,hesapno,durum,tarih,alan_uye,alan_hesap,kiymet_turu_aciklama ");
			sqlString.append(" order by kiymet_turu_aciklama,uye,hesapno,kiymet,ek_tanim ");
			sqlString.append(" ) where toplam > 0 ");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			int row = 0;
			int index = 0;
			stat = conn.prepareStatement(sqlString.toString());
			stat.setString(++index, spin.getAsString("BALANCE_DATE"));
			stat.setString(++index, spin.getAsString("BALANCE_DATE"));
			stat.setString(++index, spin.getAsString("BALANCE_DATE"));
			stat.setString(++index, spin.getAsString("BALANCE_DATE"));
			stat.setInt(++index, Integer.parseInt(spin.getAsString("REGISTRY_NO")));

			stat.setString(++index, spin.getAsString("BALANCE_DATE"));
			stat.setString(++index, spin.getAsString("BALANCE_DATE"));
			stat.setString(++index, spin.getAsString("BALANCE_DATE"));
			stat.setString(++index, spin.getAsString("BALANCE_DATE"));
			stat.setInt(++index, Integer.parseInt(spin.getAsString("REGISTRY_NO")));

			rs = stat.executeQuery();

			while (rs.next()) {
				outSP.put("TABLE", row, "ISIN_TYPE", rs.getString(1));
				outSP.put("TABLE", row, "ISIN", rs.getString(2));
				outSP.put("TABLE", row, "ADD_DEF", rs.getString(3));
				outSP.put("TABLE", row, "EXCH_CODE", rs.getString(4));
				outSP.put("TABLE", row, "GROUP_CODE", rs.getString(5));
				outSP.put("TABLE", row, "MBR_ID", rs.getString(6));
				outSP.put("TABLE", row, "MBR_ACC_NO", rs.getString(7));
				if (islem.equalsIgnoreCase(OhspConstants.VEREN))
					outSP.put("TABLE", row, "PROCESS_TYPE", OhspConstants.ODUNC_VEREN);
				else
					outSP.put("TABLE", row, "PROCESS_TYPE", OhspConstants.ODUNC_ALAN);
				outSP.put("TABLE", row, "MATURITY_DATE", rs.getString(9));
				outSP.put("TABLE", row, "AMOUNT", rs.getString(10));
				outSP.put("TABLE", row, "COMM_SEC_TYPE_DESC", StringUtils.defaultString(rs.getString(13)));
				row++;
			}
		}
		catch (SQLException ex) {
			ExceptionHandler.throwException(ex);
		}
		catch (KSPException k_ex) {
			ExceptionHandler.throwException(k_ex);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(stat);
			JdbcUtil.close(conn);
		}
		return outSP;
	}

	/**
	 *
	 * @param regNo Sicil numarası
	 * @return SP
	 * @throws KSPException, CSException
	 **/
	public static SP call_SECURITIES_GET_DEFINED_ISIN_MIC(String mic, String isin, String isinMicOid) throws KSPException {
		SP isinMicSP = new SP();
		if ("".equals(isinMicOid)) {
			isinMicSP.put("MIC", mic);
			isinMicSP.put("ISIN", isin);
		}
		else
			isinMicSP.put("ISIN_MIC_OID", isinMicOid);
		isinMicSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		return ServiceExecuter.execute(isinMicSP);
	}

	/**
	 * Ek tanım kodu, ek tanım objid'si ya da referans numarasından SEC_ADDITIONAL_DEFS tablosundan ek tanım kaydını döner
	 * 
	 * @param addDefCode ek tanım kodu
	 * @param addDefCodeOid ek tanım objid'si
	 * @return
	 * @throws KSPException
	 */
	public static SP call_SECURITIES_GET_ADDITIONAL_DEF(String addDefCode, String addDefCodeOid) throws KSPException {
		SP spAddDef = new SP();
		spAddDef.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		if (!"".equals(addDefCode))
			spAddDef.put("ADD_DEF_CODE", addDefCode);
		else
			spAddDef.put("ADD_DEF_OID", addDefCodeOid);

		return ServiceExecuter.execute(spAddDef);
	}

	public static SP call_ACCOUNT_GET_ACCOUNT_BY_OID(String accOid) throws KSPException {
		SP spAcc = new SP();
		spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spAcc.put("OID", accOid);
		return ServiceExecuter.execute(spAcc);
	}

	private static String getODReportQueryPart(boolean isBorrow, boolean getByAccountNo) {
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("SELECT objid, uye, hesap, sicil, ad, soyad, unvan, vade_tarihi, islem_sonuc, kapanma_tarihi, komisyon, sozlesme_no, sozlesme_tarihi, ");
		queryBuilder.append("	    isin, mic, ek_tanim, SUM (kalan_adet) kalan_adet, islem_tipi, islem_tarihi, t_islem_tipi, valor_tarihi, ek_tanim_aciklama");
		queryBuilder.append("  FROM (SELECT oc.objid objid, TO_CHAR(ot.tranx_date, 'DD/MM/YYYY') islem_tarihi, ot.tranx_type t_islem_tipi, ");
		queryBuilder.append("  			    TO_CHAR (oc.contract_date, 'DD/MM/YYYY') sozlesme_tarihi, mbrs.mbr_id uye, aim.mbr_acc_no hesap, invs.registry_no sicil, invs.first_name ad, ");
		queryBuilder.append("  			    invs.last_name soyad, invs.title unvan, TO_CHAR (oc.maturity_date, 'DD/MM/YYYY') vade_tarihi, ");
		queryBuilder.append("  			    DECODE (oc.contract_stat, 'T', 'Kapandı', 'P', 'Kısmi', 'O', 'Aktif' ) islem_sonuc, ");
		queryBuilder.append("  			    TO_CHAR (oc.closing_date, 'DD/MM/YYYY') kapanma_tarihi, oc.comission komisyon, oc.contractno sozlesme_no, isns.isin isin, mcs.mic mic, ");
		queryBuilder.append("  			    sad.add_def_code ek_tanim, DECODE (ot.tranx_type, 'V', -ot.amount, ot.amount ) kalan_adet, ");

		if (isBorrow)
			queryBuilder.append("  			'Ödünç Alınan' islem_tipi, ");
		else
			queryBuilder.append("  			'Ödünç Gönderilen' islem_tipi, ");

		queryBuilder.append("  			    TO_CHAR (oc.value_date, 'DD/MM/YYYY') valor_tarihi, sad.add_def_desc ek_tanim_aciklama");
		queryBuilder.append("		   FROM members mbrs, accs_in_mbrs aim, account_identities ai, investors invs, ohsp_contracts oc, ohsp_transactions ot, isins_mics im, isins isns, ");
		queryBuilder.append("		 	    mics mcs, sec_additional_defs sad ");
		queryBuilder.append("		  WHERE aim.csd_acc_id_oid = ai.csd_acc_id_oid ");
		queryBuilder.append("		    AND ai.registry_no_oid = invs.objid ");
		queryBuilder.append("		    AND ot.isin_mic_oid = im.objid ");
		queryBuilder.append("  		    AND im.isin_oid = isns.objid ");
		queryBuilder.append("		    AND im.isin_oid = isns.objid ");
		queryBuilder.append("		    AND im.mic_oid = mcs.objid ");
		queryBuilder.append("		    AND ot.add_def_code_oid = sad.objid ");
		queryBuilder.append("		    AND oc.objid = ot.contractno_oid ");
		if (isBorrow) { // BORROW
			queryBuilder.append("	    AND oc.borrow_mbr_id_oid = mbrs.objid ");
			queryBuilder.append("		AND oc.borrow_acc_id_oid = aim.csd_acc_id_oid ");
		}
		else {// LEND
			queryBuilder.append("	    AND oc.lend_mbr_id_oid = mbrs.objid ");
			queryBuilder.append("		AND oc.lend_acc_id_oid = aim.csd_acc_id_oid ");
		}

		queryBuilder.append("		    AND ( (oc.contract_stat IN ('P', 'O')) OR ( oc.contract_stat = 'T' AND TO_CHAR (oc.closing_date, 'YYYYMMDD') = ? ) ) ");

		if (getByAccountNo) {
			queryBuilder.append("AND mbrs.mbr_id LIKE ? ");
			queryBuilder.append("AND aim.mbr_acc_no = ? ");
		}
		else
			queryBuilder.append("AND invs.registry_no = ? ");

		queryBuilder.append(") ");

		queryBuilder.append(" GROUP BY objid, uye, hesap, sicil, ad, soyad, unvan, vade_tarihi, islem_sonuc, kapanma_tarihi, komisyon, sozlesme_no, sozlesme_tarihi, isin, mic, ek_tanim, ");
		queryBuilder.append("		   islem_tipi, t_islem_tipi, islem_tarihi, valor_tarihi, ek_tanim_aciklama ");

		return queryBuilder.toString();
	}
}