package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;
import java.util.Iterator;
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
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DibsASTradeBatch;
import tr.com.mkk.ksp.dibs.orm.DibsASTradeOrders;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Dibs)
public class DibsASBATCH {

	@MksService(serviceName = MksServiceEnum.DIBS_ALIMSATIM_BATCH)
	public SP processBatch(SP spin) throws KSPException {
		int sizeSum = 0;
		try {
			int PACKAGE_SIZE = Integer.parseInt(spin.getAsString("MAX_QUERY_COUNT"));

			// Satislar islenecek. BS_FLAG = S
			sizeSum += processBatchForSell(PACKAGE_SIZE);
			// Alislar islenecek. BS_FLAG = B
			sizeSum += processBatchForBuy(PACKAGE_SIZE);

			sizeSum += processBatchForOthers();


		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, sizeSum);
		}
		return new SP();
	}

	private static final int processBatchForBuy(int packageSize) throws Exception {

		Session session = HibernateUtil.getSession();
		// Alislar islenecek.
		String sql = "select dtb from DibsASTradeBatch as dtb " +
				"where dtb.statusCode = :statusCode " +
				" and dtb.bsFlag= :bsFlag ";

		Query<?> query = session.createQuery(sql);
		query.setParameter("statusCode", DIBSConstants.DIBS_TRADE_BATCH_GR);
		query.setParameter("bsFlag", DIBSConstants.AS_FLAG_B);
		query.setMaxResults(packageSize);

		Iterator iter = query.iterate();
		boolean bakiyeYetersiz = false;
		String serbOid = DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(KSPConstants.SERBEST);
		int index = 0;
		while (iter.hasNext()) {

			DibsASTradeBatch dibsASTradeBatch = (DibsASTradeBatch) iter.next();

			// ISIN bakiyesini al havuz hesabi icin bakiye al
			SP getBalanceSP = DIBSUtil.getBalance(dibsASTradeBatch.getAddDefCodeOid(), dibsASTradeBatch.getCsdAccIdOid(), serbOid,
					dibsASTradeBatch.getIsinMicOid());
			BigDecimal isinBalance = new BigDecimal(getBalanceSP.getAsString("BALANCE"));

			if (isinBalance.subtract(dibsASTradeBatch.getAmount()).signum() >= 0)
				bakiyeYetersiz = false;
			else
				bakiyeYetersiz = true;

			if (!bakiyeYetersiz) {
				ServiceExecuter.executeInNewTx(new SP().setServiceName(MksServiceEnum.DIBS_ALIMSATIM_PROCESS_BATCH_ROW).put("DIBS_AS_TRADE_BATCH_OID",
						dibsASTradeBatch.getObjid()));
			}
			else {
				dibsASTradeBatch.setErrorCode(ErrorConstants.B074_errorCode);
				dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
				session.update(dibsASTradeBatch);
				session.flush();
			}
			index++;
		}
		return index;
	}

	private static final int processBatchForSell(int packageSize) throws Exception {

		Session session = HibernateUtil.getSession();
		String sql = "select dtb from DibsASTradeBatch as dtb " +
				"where dtb.statusCode = :statusCode " +
				" and dtb.bsFlag= :bsFlag ";

		Query<?> query = session.createQuery(sql);
		query.setParameter("statusCode", DIBSConstants.DIBS_TRADE_BATCH_GR);
		query.setParameter("bsFlag", DIBSConstants.AS_FLAG_S);
		query.setMaxResults(packageSize);

		Iterator iter = query.iterate();
		int index = 0;
		while (iter.hasNext()) {

			DibsASTradeBatch dibsASTradeBatch = (DibsASTradeBatch) iter.next();

			ServiceExecuter.executeInNewTx(
					new SP().setServiceName(MksServiceEnum.DIBS_ALIMSATIM_PROCESS_BATCH_ROW).put("DIBS_AS_TRADE_BATCH_OID", dibsASTradeBatch.getObjid()));

			index++;
		}

		return index;

	}

	private static final int processBatchForOthers() throws Exception {
		Session session = HibernateUtil.getSession();
		String[] flagList = { DIBSConstants.AS_FLAG_B, DIBSConstants.AS_FLAG_S };
		String sql = "select dtb from DibsASTradeBatch as dtb " +
				"where dtb.statusCode = :status " +
				" and nvl(dtb.bsFlag,' ') not in (:flagList) ";
		Query<?> query = session.createQuery(sql);
		query.setParameter("status", DIBSConstants.DIBS_TRADE_BATCH_GR);
		query.setParameterList("flagList", flagList);
		int maxSelectSize = Integer.parseInt(
		        CacheUtil.getGeneralParamByKeyCode(DIBSConstants.DIBS_AS_BATCH_SELECT_SIZE, "10000")
						.getKeyValue());
		query.setMaxResults(maxSelectSize);
		List list = query.list();
		for (int i = 0; i < list.size(); i++) {
			DibsASTradeBatch dibsASTradeBatch = (DibsASTradeBatch) list.get(i);
			dibsASTradeBatch.setErrorCode(DIBSConstants.ERR_YF27);
			dibsASTradeBatch.setIsinMicOid(dibsASTradeBatch.getIsinMicOid());
			dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
			session.update(dibsASTradeBatch);
		}
		session.flush();
		return list.size();
	}

	/**
	 * DIBS_ALIMSATIM_PROCESS_BATCH_ROW
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ALIMSATIM_PROCESS_BATCH_ROW)
	public SP processBatchRow(SP spin) throws KSPException {

		Session session = null;
		String invAccNoOid = "";
		BigDecimal invBalance = null;
		BigDecimal listAmountTotal = new BigDecimal(0);
		DibsASTradeBatch dibsASTradeBatch = null;
		boolean bThrowException = false;
		boolean bMbrCheck = false;
		boolean bMbrAccountCheck = false;
		boolean bIsinMicCheck = false;
		boolean bApproveCheck = false;
		boolean approve = true;
		String serbOid = DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(KSPConstants.SERBEST);

		try {

			session = HibernateUtil.getSession();
			dibsASTradeBatch = session.get(DibsASTradeBatch.class, spin.getAsString("DIBS_AS_TRADE_BATCH_OID"));
			// CMT den dolayi ayni paket queue'dan tekrar alinip islendigi
			// taktirde status_code = 'OK' olan
			// kayıtlar tekrar islenebilir.
			if (!dibsASTradeBatch.getStatusCode().equals(DIBSConstants.DIBS_TRADE_BATCH_OK)) {

				listAmountTotal = listAmountTotal.add(dibsASTradeBatch.getAmount());

				String userType = DIBSUtil.getUserType(dibsASTradeBatch.getSdrMbrUserCode());
				// Alım/satım yapan üye geçerlilik kontrolu yapılır.
				if (!bMbrCheck) {
					DIBSUtil.call_ACCOUNT_VALIDATE_MEMBER(dibsASTradeBatch.getMbrId(), userType, KSPConstants.DIBS,
					        DIBSConstants.AS10_PURPOSE_BATCH_CSV, KSPConstants.SENDER, dibsASTradeBatch.getMic());
					bMbrCheck = true;
				}

				// Mesajı gönderen üye kodu ile mesajdaki Üye kodu aynı
				// olmalıdır
				if (!dibsASTradeBatch.getMbrId().equals(dibsASTradeBatch.getSenderMbrId()))
					throw new KSPException(ErrorConstants.YF19_errorCode, "Mesajı gönderen üye kodu ile mesajdaki Üye kodu aynı olmalıdır");

				// Hesap Geçerlilik kontrolleri yapılır.
				SP spInvAccNo = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(dibsASTradeBatch.getMbrId(), dibsASTradeBatch.getInvAccNo());
				String reasonCodeInv = spInvAccNo.getAsString("REASON_CODE");
				invAccNoOid = spInvAccNo.getAsString("ACC_OID");
				String dgLastDate = new MKKDateTime(true).toDateString();

				dgLastDate = CacheUtil.getGeneralParamByKeyCode("DG_LAST_DATE").getKeyValue();

				MKKDateTime mkdDgLastDate = new MKKDateTime(dgLastDate);
				if (!(reasonCodeInv.equals("DG") && MKKDateTimeUtil.isAfterDate(mkdDgLastDate, new MKKDateTime(true)))) {
					DIBSUtil.call_ACCOUNT_VALIDATE_ACCOUNT(userType, KSPConstants.DIBS, DIBSConstants.AS10_PURPOSE_BATCH_CSV,
							dibsASTradeBatch.getMbrId(), dibsASTradeBatch.getInvAccNo(),
					        (dibsASTradeBatch.getBsFlag().equals(DIBSConstants.AS_FLAG_B)) ? KSPConstants.RECEIVER : KSPConstants.SENDER);
				}

				if (!bMbrAccountCheck) {
					SP spMbrAccNoClass = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(dibsASTradeBatch.getMbrId(),
							dibsASTradeBatch.getMbrAccNo());
					String mbrAccClass = spMbrAccNoClass.getAsString("ACC_CLASS");
					String mbrAccOpStat = spMbrAccNoClass.getAsString("ACC_OP_STAT");
					String mbrAccBanStat = spMbrAccNoClass.getAsString("ACC_BANN_STAT");

					if (!(mbrAccClass.equals(KSPConstants.AK_PORTFOY_HESABI) || mbrAccClass.equals(KSPConstants.DIBS_DEPO_HESABI))) {
						throw new KSPException(ErrorConstants.Y235_errorCode,
								"Üye A/S Hesab? No hesap s?n?f? 4 olan AK Portföy hesab? veya 29 hesap s?n?f?ndaki DBDEPO hesab? olmal?d?r");
					}
					if (mbrAccClass.equals(KSPConstants.AK_PORTFOY_HESABI)) {
						// Uye A/S hesab?=4 hesap s?n?fl? AK Portföy Hesab? ise
						// Hesap Geçerlilik kontrolü yap?l?r
						DIBSUtil.call_ACCOUNT_VALIDATE_ACCOUNT(userType, KSPConstants.DIBS, DIBSConstants.AS10_PURPOSE_BATCH_CSV,
								dibsASTradeBatch.getMbrId(), dibsASTradeBatch.getMbrAccNo(),
						        (dibsASTradeBatch.getBsFlag().equals(DIBSConstants.AS_FLAG_S)) ? KSPConstants.RECEIVER : KSPConstants.SENDER);
					}
					if (mbrAccClass.equals(KSPConstants.DIBS_DEPO_HESABI)) {
						// Uye A/S hesab?=4 hesap s?n?fl? AK Portföy Hesab? ise
						// Hesap Geçerlilik kontrolü yap?l?r
						if (!mbrAccOpStat.equals("A"))
							throw new KSPException(ErrorConstants.DB021_errorCode, "DBDEPO hesab?n?n i?lem durumu aktif olmal?d?r");
						if (!mbrAccBanStat.equals(KSPConstants.NORMAL_YASAKSIZ))
							throw new KSPException(ErrorConstants.DB022_errorCode,
									"DBDEPO Hesab?n?n Yasakl?l?k durumu:A (Normal i?lem yapabilir) olmal?d?r");
					}

					bMbrAccountCheck = true;
				}

				if (!bIsinMicCheck) {
					DIBSUtil.call_SECURITIES_VALIDATE_ISIN_MIC(dibsASTradeBatch.getIsin(), dibsASTradeBatch.getMic(), userType, KSPConstants.DIBS,
					        DIBSConstants.AS10_PURPOSE_BATCH_CSV);
					bIsinMicCheck = true;
				}

				// Kıymet sınıfı Dibs olmalıdır
				SP tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				tempSp.put("ISIN", dibsASTradeBatch.getIsin());
				tempSp = ServiceExecuter.execute(tempSp);

				String secClassCode = tempSp.getAsString("SEC_CLASS_CODE");
				if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS))
					throw new KSPException(ErrorConstants.DB018_errorCode,
							"Kıymet sınıfı Dibs olmalı");

				if (!dibsASTradeBatch.getAddDefCode().equals(DIBSConstants.ADD_DEF_CODE_A))
					throw new KSPException(ErrorConstants.H090_errorCode, "Ek tanım A olmalı");
				DIBSUtil.call_SECURITIES_VALIDATE_SEC_ADDEF(dibsASTradeBatch.getAddDefCode(), userType, KSPConstants.DIBS,
				        DIBSConstants.AS10_PURPOSE_BATCH_CSV, dibsASTradeBatch.getMbrId(),
				        (dibsASTradeBatch.getBsFlag().equals(DIBSConstants.AS_FLAG_B)) ? KSPConstants.RECEIVER : KSPConstants.SENDER);

				/*
				 * Onay Yetkisi Yoksa sadece giriş işlemi yapılır
				 **/
				if (!bApproveCheck) {

					SP privilage = new SP();

					privilage.put("SENDER", dibsASTradeBatch.getSdrMbrUserCode());
					privilage.put("TYPE", KSPConstants.DIBS);
					privilage.put("PURPOSE", DIBSConstants.AS12_PURPOSE_APPROVE);
					privilage.put("SENDER_MEMBER", dibsASTradeBatch.getSenderMbrId());

					SP approveSP = DIBSUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

					if (approveSP.isEmpty()) {
						approve = false;
					}
					bApproveCheck = true;
				}

				if (!approve)
					insertDibsASTradeOrders(dibsASTradeBatch, invAccNoOid, DIBSConstants.DIBS_TRADE_ORDERS_OP_STAT_GIRIS);

				/*
				 * Onay Yetkisi varsa işleme devam edilir islem satis ise yatirimci Hesap Bakiyesi alinir ve bakiye yeterlilik kontrolu yapilir. Eger bakiyesi yeterli degilse ayni yatirimci, hesap ve
				 * kiymet icin islenmemis Alis kaydi" olup olmadigina bakilir. Varsa daha sonra islemek uzere bu kayit gecilir, yoksa hata verilir.
				 */
				else {

					if (dibsASTradeBatch.getBsFlag().equals(DIBSConstants.AS_FLAG_S)) {
						if (invBalance == null) {
							SP getBalanceSP = DIBSUtil.getBalance(
									dibsASTradeBatch.getAddDefCodeOid(),
									invAccNoOid,
									serbOid,
									dibsASTradeBatch.getIsinMicOid());
							invBalance = new BigDecimal(getBalanceSP.getAsString("BALANCE"));
						}
						// Yatirimci bakiyesi bu satis icin yetersiz ise
						if (invBalance.subtract(dibsASTradeBatch.getAmount()).signum() == -1) {
							Query<?> query = session.createQuery("select db from DibsASTradeBatch as db " +
									"where db.isinMicOid = :isinMicOid " +
									"and db.mbrId = :mbrId " +
									"and db.invAccNo = :invAccNo " +
									"and db.bsFlag = :bsFlag " +
									"and db.statusCode = :stat");
							query.setParameter("isinMicOid", dibsASTradeBatch.getIsinMicOid());
							query.setParameter("mbrId", dibsASTradeBatch.getMbrId());
							query.setParameter("invAccNo", dibsASTradeBatch.getInvAccNo());
							query.setParameter("bsFlag", DIBSConstants.AS_FLAG_B);
							query.setParameter("stat", DIBSConstants.DIBS_TRADE_BATCH_GR);

							if (query.list().size() == 0) {
								SP getReBalanceSP = DIBSUtil.getBalance(
										dibsASTradeBatch.getAddDefCodeOid(),
										invAccNoOid,
										serbOid,
										dibsASTradeBatch.getIsinMicOid());
								BigDecimal invReBalance = new BigDecimal(getReBalanceSP.getAsString("BALANCE"));
								if (invReBalance.subtract(dibsASTradeBatch.getAmount()).signum() == -1)
									throw new KSPException(ErrorConstants.B001_errorCode, "Bakiye Yetersiz");
								/*
								 * "Aynı paket içinde yatirimciya ait birden fazla emir varsa ve bunlar satis ise ve yatirimcinin bakiyesi hepsini satmaya yetmiyorsa" bu durumda asagidaki kontrol
								 * yapilmaktadir ve yapabildigini yapar, yapamadigini B065 Bakiye yetersiz hatasi ile continue yapar.
								 */
								else if (invReBalance.subtract(listAmountTotal).signum() == -1) {
									dibsASTradeBatch.setErrorCode(ErrorConstants.B001_errorCode);
									dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
								}
							}
							else {
								dibsASTradeBatch.setErrorCode(ErrorConstants.B001_errorCode);
								session.update(dibsASTradeBatch);
								session.flush();
							}
						}
					}

				} // onay yetkisi varsa

				dibsASTradeBatch.setErrorCode(ErrorConstants._0000_errorCode);
				dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
				session.update(dibsASTradeBatch);
				session.flush();

				if (approve) {
					try {
						SP recordSp = new SP();
						recordSp.setServiceName(MksServiceEnum.DIBS_ALIMSATIM_CREATE_CRITICAL_RECORDS);
						recordSp.put("INV_ACC_NO_OID", invAccNoOid);
						recordSp.put("DIBS_AS_TRADE_BATCH_OID", dibsASTradeBatch.getObjid());
						ServiceExecuter.executeInNewTx(recordSp);

					}
					catch (Exception e) {
						bThrowException = true;
						ExceptionHandler.throwException(e);
					}
				}

				// Bildirim Sistemine İletelim
				SP notifSp = new SP();
				notifSp.put("ERROR_CODE", ErrorConstants._0000_errorCode);
				notifSp.put("TYPE", KSPConstants.DIBS);
				notifSp.put("PURPOSE", DIBSConstants.AS10_PURPOSE_BATCH_CSV);
				notifSp.put("SENDER_REFERENCE", "");
				notifSp.put("ORDER_NO", dibsASTradeBatch.getOrderNo());
				notifSp.put("MESSAGE_OID", dibsASTradeBatch.getMsgIdOid());
				notifSp.put("SENDER_MEMBER", dibsASTradeBatch.getSenderMbrId());
				notifSp.put("MSG_FUNCTION_OID", dibsASTradeBatch.getMsgFunctionOid());

				DIBSUtil.call_NOTIFICATION_MAKE_NOTIFICATION(notifSp);

			} // end try
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, "PROCESSBATCHROW KSPEXCEPTION : " + Tools.stackTraceToString(e));
			if (null != dibsASTradeBatch) {
				SP notifSp = new SP();
				notifSp.put("ERROR_CODE", e.getCode());
				notifSp.put("TYPE", KSPConstants.DIBS);
				notifSp.put("PURPOSE", DIBSConstants.AS10_PURPOSE_BATCH_CSV);
				notifSp.put("SENDER_REFERENCE", "");
				notifSp.put("MESSAGE_OID", dibsASTradeBatch.getMsgIdOid());
				notifSp.put("SENDER_MEMBER", dibsASTradeBatch.getSenderMbrId());
				notifSp.put("MSG_FUNCTION_OID", dibsASTradeBatch.getMsgFunctionOid());

				DIBSUtil.call_NOTIFICATION_MAKE_NOTIFICATION(notifSp, "ERROR");
				dibsASTradeBatch.setErrorCode(e.getCode());
				dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
				try {
					session.update(dibsASTradeBatch);
					session.flush();
				}
				catch (Exception e1) {
					ExceptionHandler.throwException(e1);
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "PROCESSBATCHROW EXCEPTION : " + Tools.stackTraceToString(e));
			if (bThrowException || dibsASTradeBatch == null)
				ExceptionHandler.throwException(e);

			if (dibsASTradeBatch.getErrorCode() != null && dibsASTradeBatch.getErrorCode().equals(ErrorConstants.SYS0_errorCode)) {
				dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
			}
			dibsASTradeBatch.setErrorCode(new KSPException(e).getCode());
			try {
				session.update(dibsASTradeBatch);
				session.flush();
			}
			catch (Exception e1) {
				ExceptionHandler.throwException(e1);
			}
		}

		return spin;
	}

	@MksService(serviceName = MksServiceEnum.DIBS_ALIMSATIM_CREATE_CRITICAL_RECORDS)
	public SP createCriticalRecords(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		String invAccNoOid = spIn.getAsString("INV_ACC_NO_OID");
		String dibsASTradeBatchOid = spIn.getAsString("DIBS_AS_TRADE_BATCH_OID");
		try {
			session = HibernateUtil.getSession();
			DibsASTradeBatch dibsASTradeBatch = session.get(DibsASTradeBatch.class, dibsASTradeBatchOid);

			// Instruction olusturur
			createInstruction(dibsASTradeBatch, invAccNoOid);

			// DibsASTradeOrders kaydi olusturur
			insertDibsASTradeOrders(dibsASTradeBatch, invAccNoOid, DIBSConstants.DIBS_TRADE_ORDERS_OP_STAT_ONAY);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	private static SP createInstruction(DibsASTradeBatch dibsASTradeBatch, String invAccNoOid) throws KSPException {
		/*
		 * INSTRUCTION
		 */
		String instCodeOid = "";
		String fromMemberOid = "";
		String toMemberOid = "";
		String fromAccOid = "";
		String toAccOid = "";
		String instCode = "";
		String instId = "";
		String serbOid = DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(KSPConstants.SERBEST);

		if (dibsASTradeBatch.getBsFlag().equals(DIBSConstants.AS_FLAG_B)) {

			if (dibsASTradeBatch.getOpType().equals(DIBSConstants.OP_TYPE_IHALE))
				instCode = KSPConstants.IHALEDEN_ALIS_TALIMATI;
			else if (dibsASTradeBatch.getOpType().equals(DIBSConstants.OP_TYPE_BORSA))
				instCode = KSPConstants.BORSADAN_ALIS_TALIMATI;
			else if (dibsASTradeBatch.getOpType().equals(DIBSConstants.OP_TYPE_PORTFOY))
				instCode = KSPConstants.PORTFOYDEN_ALIS_TALIMATI;

			SP instCodeSp = new SP();
			instCodeSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			instCodeSp.put("MKK_INST_CODE", instCode);
			instCodeSp = ServiceExecuter.execute(instCodeSp);
			instCodeOid = instCodeSp.getAsString("MKK_INST_CODE_OID");

			fromMemberOid = dibsASTradeBatch.getMbrIdOid();// senderMemberOid;
			toMemberOid = dibsASTradeBatch.getMbrIdOid();// mbrOid;
			fromAccOid = dibsASTradeBatch.getCsdAccIdOid();// frmAccOid;
			toAccOid = invAccNoOid;
		}
		else {

			if (dibsASTradeBatch.getOpType().equals(DIBSConstants.OP_TYPE_IHALE))
				instCode = KSPConstants.IHALEDEN_SATIS_TALIMATI;
			else if (dibsASTradeBatch.getOpType().equals(DIBSConstants.OP_TYPE_BORSA))
				instCode = KSPConstants.BORSADAN_SATIS_TALIMATI;
			else if (dibsASTradeBatch.getOpType().equals(DIBSConstants.OP_TYPE_PORTFOY))
				instCode = KSPConstants.PORTFOYDEN_SATIS_TALIMATI;

			SP instCodeSp = new SP();
			instCodeSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			instCodeSp.put("MKK_INST_CODE", instCode);
			instCodeSp = ServiceExecuter.execute(instCodeSp);
			instCodeOid = instCodeSp.getAsString("MKK_INST_CODE_OID");

			fromMemberOid = dibsASTradeBatch.getMbrIdOid();// mbrOid;
			toMemberOid = dibsASTradeBatch.getMbrIdOid();// senderMemberOid;
			fromAccOid = invAccNoOid;
			toAccOid = dibsASTradeBatch.getCsdAccIdOid();// frmAccOid;
		}

		try {
			instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		SP createInstructionSP = new SP();
		createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
		createInstructionSP.put("MKK_INST_ID", instId);// instIdOid
		createInstructionSP.put("MKK_INST_SEQ_NO", dibsASTradeBatch.getOrderNo());// new
																					// BigDecimal(orderNo)
		createInstructionSP.put("MKK_INST_CODE_OID", instCodeOid);
		createInstructionSP.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
		createInstructionSP.put("MKK_INST_ADD_DEF_CODE_OID", dibsASTradeBatch.getAddDefCodeOid());// secAddDefOid
		createInstructionSP.put("MKK_INST_STATUS", KSPConstants.ANLIK);
		createInstructionSP.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
		createInstructionSP.put("MKK_INST_AMOUNT", dibsASTradeBatch.getAmount());
		createInstructionSP.put("MKK_INST_REMAINDER", dibsASTradeBatch.getAmount());
		createInstructionSP.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
		createInstructionSP.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
		createInstructionSP.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
		createInstructionSP.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
		createInstructionSP.put("MKK_INST_PIECED", "N");
		createInstructionSP.put("MKK_INST_PRIORITY", new BigDecimal(50));
		createInstructionSP.put("MKK_INST_FROM_MEMBER_OID", fromMemberOid);
		createInstructionSP.put("MKK_INST_TO_MEMBER_OID", toMemberOid);
		createInstructionSP.put("MKK_INST_FROM_ACC_OID", fromAccOid);
		createInstructionSP.put("MKK_INST_TO_ACC_OID", toAccOid);
		createInstructionSP.put("MKK_INST_ISINMIC_OID", dibsASTradeBatch.getIsinMicOid());// isinMicOid
		createInstructionSP.put("MKK_INST_FROM_SUB_OID", serbOid);// subAccSERB
		createInstructionSP.put("MKK_INST_TO_SUB_OID", serbOid);// subAccSERB
		createInstructionSP.put("MKK_INST_CSD_PRIORITY", new BigDecimal(1));
		createInstructionSP.put("MKK_INST_MSG_SEQ_NO", dibsASTradeBatch.getOrderNo());
		createInstructionSP.put("MKK_INST_MSG_ID_OID", dibsASTradeBatch.getMsgIdOid());
		return ServiceExecuter.execute(createInstructionSP);
	}

	private static void insertDibsASTradeOrders(DibsASTradeBatch dibsASTradeBatch, String invAccNoOid, String opStat) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			DibsASTradeOrders order = new DibsASTradeOrders();
			order.setAMOUNT(dibsASTradeBatch.getAmount());
			order.setAsFlag(dibsASTradeBatch.getBsFlag());
			order.setCsdAccIdOid(dibsASTradeBatch.getCsdAccIdOid());
			order.setDesc(dibsASTradeBatch.getDesc());
			order.setErrorCodeOid(ErrorConstants._0000_errorCode);
			order.setInvAccIdOid(dibsASTradeBatch.getInvAccIdOid());
			order.setIsinMicOid(dibsASTradeBatch.getIsinMicOid());
			order.setMbrIdOid(dibsASTradeBatch.getMbrIdOid());
			order.setMsgDate(new MKKDateTime(true).getTime());
			order.setMsgIdOid(dibsASTradeBatch.getMsgIdOid());
			order.setLastMsgIdOid(dibsASTradeBatch.getMsgIdOid());
			order.setOpStat(opStat);
			order.setOpType(dibsASTradeBatch.getOpType());
			order.setAddDefCodeOid(dibsASTradeBatch.getAddDefCodeOid());

			session.save(order);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

}