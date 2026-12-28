package tr.com.mkk.ksp.ohsp;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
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
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ohsp.internal.OhspConstants;
import tr.com.mkk.ksp.ohsp.internal.OhspUtil;
import tr.com.mkk.ksp.ohsp.orm.OhspContractMap;
import tr.com.mkk.ksp.ohsp.orm.OhspTransactionMap;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.OHSP)
public class OD19 {

	@MksService(serviceName = MksServiceEnum.OD_RENEW_CONTRACT, validatorMethod = "validator_OD")
	public SP processOrder_RENEW_OD(SP orderSP) throws KSPException {

		Session session = null;

		try {

			SP tvsMemberSP = new SP();
			tvsMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tvsMemberSP.put("MBR_TYPE_CODE", KSPConstants.TAKAS);
			tvsMemberSP = ServiceExecuter.execute(tvsMemberSP);

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString(OhspConstants.MESSAGE_SENDER_USER));
			privilage.put("MSG_TYPE", orderSP.getAsString(OhspConstants.MESSAGE_TYPE_CODE));
			privilage.put("MSG_PURPOSE", orderSP.getAsString(OhspConstants.MESSAGE_PURPOSE));
			privilage.put("MBR_ID", tvsMemberSP.get("MBR_ID").toString());

			OhspUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			// Talimat valör tarihi, güncel tarihe eşit veya büyük olmalıdır.
			// Hata kodu= “F036”
			MKKDateTime valueDate = new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_VALUE_DATE));

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(true), valueDate))
				throw new KSPException(ErrorConstants.OD10_errorCode,
						" Valör tarihi :" + valueDate.toString() + " güncel tarihten büyük yada eşit olmalıdır.");

			// Ödünç Vade tarihi Valör tarihinden büyük/eşit olmalıdır. Hata
			// Kodu =”F061”
			MKKDateTime maturityDate = new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_MATURITY_DATE));

			if (MKKDateTimeUtil.isAfterDate(valueDate, maturityDate))
				throw new KSPException(ErrorConstants.OD11_errorCode,
						" Vade tarihi :" + maturityDate.toString() + " valör tarihinden :" + valueDate.toString() + " büyük yada eşit olmalıdır.");

			// Transfer Adetinin kontrolü yapılır.Transfer adedi, sıfırdan büyük
			// olmalıdır. Hata kodu= “F034”
			BigDecimal transferAmount = new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_AMOUNT));

			if (!(transferAmount.compareTo(new BigDecimal(0)) == 1))
				throw new KSPException(ErrorConstants.OD13_errorCode, " Transfer miktarı sıfırdan büyük olmalıdır.");

			OhspContractMap renewedContract = OhspUtil.getOhspContractInfo(
					new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_RENEWED_CONTRACT_DATE)).toString(),
					new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_RENEWED_CONTRACT_NUMBER)));

			session = HibernateUtil.getSession();

			// Mesajdaki temdit edilen Sözleşme No+ Sözleşme Tarihi ile OHSP_CONTRACTS tablosunda eşleşen (CONTRACTNO,CONTRACT_DATE) kaydın bilgileri güncellenir.
			renewedContract.setContractStateCode(OhspConstants.OHSP_CONTRACT_STATE_CLOSE);
			renewedContract.setLastCloseMsgIdOid(orderSP.getAsString(OhspConstants.OHSP_RENEWED_MSG_ID_OID));
			renewedContract.setLastCloseMsgSeqNo(new BigDecimal(orderSP.getAsString(OhspConstants.ORDER_SEQ_NO)));
			renewedContract.setLastCloseDate(new MKKDateTime(true).toDateString());

			session.update(renewedContract);
			session.flush();

			Query<OhspTransactionMap> query = session.createQuery("select ot from OhspTransactionMap ot " +
					"where ot.contractNoOid = :contractOid ");

			query.setParameter("contractOid", renewedContract.getObjid());

			String isinMicOid;
			String addDefCodeOid;

			String lenderAccOid = renewedContract.getLendAccountNoOid();
			String lenderMbrIdOid = renewedContract.getLendMbrCodeOid();

			@SuppressWarnings("unchecked")
			List<OhspTransactionMap> ohspTrans = query.list();
			OhspTransactionMap transMap = null;

			if (ohspTrans.size() > 0) {
				transMap = (OhspTransactionMap) ohspTrans.get(0);
				isinMicOid = transMap.getIsinMicOid();
				addDefCodeOid = transMap.getAddDefCodeOid();
				SP isinSP = OhspUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", isinMicOid);
				String isin = "";
				if (null != isinSP && !isinSP.isEmpty())
					isin = isinSP.getAsString("ISIN");

				SP addDefSP = OhspUtil.call_SECURITIES_GET_ADDITIONAL_DEF("", addDefCodeOid);
				String addDefCode = "";
				if (null != addDefSP && !addDefSP.isEmpty())
					addDefCode = addDefSP.getAsString("ADD_DEF_CODE");

				MkkLogger.log(MkkLevel.INFO, "Temdit edilmek istenen sozlesme no: " + orderSP.getAsString(OhspConstants.OHSP_RENEWED_CONTRACT_NUMBER) + " - ISIN: " + isin + " - ADD_DEF_CODE: "
						+ addDefCode + " - AMOUNT: " + orderSP.getAsString(OhspConstants.OHSP_AMOUNT));
			}
			else
				throw new KSPException("Transaction bulunamadı!");

			query = session.createQuery("select sum(ot.amount) " +
					"  from OhspTransactionMap ot, OhspContractMap oc "
					+ "where ot.contractNoOid = oc.objid "
					+ "  and oc.contractDate = :contractDate"
					+ "  and oc.contractNumber = :contractNo"
					+ "  and ot.processType = 'A' ");

			query.setParameter("contractNo", renewedContract.getContractNumber());
			query.setParameter("contractDate", MKKDateTimeUtil.parseMKKDateFormattedString(renewedContract.getContractDate()));

			@SuppressWarnings("rawtypes")
			List list = query.list();
			BigDecimal realizedAmount = new BigDecimal("0");

			if (list.size() == 1) {
				if (null != list.get(0))
					realizedAmount = new BigDecimal(list.get(0).toString());
			}

			query = session.createQuery("select sum(ot.amount) " +
					"  from OhspTransactionMap ot, OhspContractMap oc "
					+ "where ot.contractNoOid = oc.objid "
					+ "  and oc.contractNumber = :contractNo"
					+ "  and oc.contractDate = :contractDate"
					+ "  and ot.processType = 'V' ");

			query.setParameter("contractNo", renewedContract.getContractNumber());
			query.setParameter("contractDate", MKKDateTimeUtil.parseMKKDateFormattedString(renewedContract.getContractDate()));

			@SuppressWarnings("rawtypes")
			List list2 = query.list();
			BigDecimal closedAmount = new BigDecimal("0");

			if (list.size() == 1) {
				if (null != list2.get(0))
					closedAmount = new BigDecimal(list2.get(0).toString());
			}

			BigDecimal amount = realizedAmount.subtract(closedAmount);

			BigDecimal sentAmount = new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_AMOUNT));

			if (amount.compareTo(sentAmount) != 0)
				throw new KSPException(ErrorConstants.OD26_errorCode,
						" Gönderilen Sözleşme Adedi (" + orderSP.getAsString(OhspConstants.OHSP_AMOUNT) + "), Mevcut sözleşmenin kalan adedine (" + amount.toString() + " eşit olmalıdır.");

			// Kapatılan sözleşme için aşağıda detayları verilen şekilde ödünç hareket (OHSP_TRANSACTIONS) kaydı oluşturulur.
			OhspTransactionMap transaction = new OhspTransactionMap();

			transaction.setContractNoOid(renewedContract.getObjid());
			transaction.setContractDate(new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_RENEWED_CONTRACT_DATE)).toString());
			transaction.setProcessType(OhspConstants.OHSP_TRANSACTION_V);
			transaction.setProcessDate(new MKKDateTime(true).toDateString());
			transaction.setMsgIdOid(orderSP.getAsString(OhspConstants.OHSP_RENEWED_MSG_ID_OID));
			transaction.setMsgSeqNo(new BigDecimal(orderSP.getAsString(OhspConstants.ORDER_SEQ_NO)));
			transaction.setIsinMicOid(isinMicOid);
			transaction.setAddDefCodeOid(addDefCodeOid);
			transaction.setAmount(amount);
			transaction.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(transaction);

			// Mesajdan gelen ve eski sözleşmeye ait bilgilerle aşağıda detayları verilen şekilde OHSP_CONTRACTS tablosunda yeni sözleşme oluşturulur.
			OhspContractMap contract = null;

			contract = new OhspContractMap();

			contract.setContractDate(new MKKDateTime(true).toString());
			contract.setContractNumber(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_CONTRACT_NUMBER)));
			contract.setLendMbrCodeOid(lenderMbrIdOid);
			contract.setLendAccountNoOid(lenderAccOid);
			contract.setBorrowMbrCodeOid(renewedContract.getBorrowMbrCodeOid());
			contract.setBorrowAccountNoOid(renewedContract.getBorrowAccountNoOid());
			contract.setMaturityDate(maturityDate.toString());
			contract.setContractStateCode(OhspConstants.OHSP_CONTRACT_STATE_OPEN);
			contract.setMsgIdOid(orderSP.getAsString(OhspConstants.MESSAGE_MESSAGE_OID));
			contract.setMsgSeqNo(new BigDecimal(orderSP.getAsString(OhspConstants.ORDER_SEQ_NO)));
			contract.setLastCloseMsgIdOid(null);
			contract.setCommission(new BigDecimal(orderSP.getAsString(OhspConstants.OHSP_COMMISSION)));
			contract.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			contract.setValueDate(new MKKDateTime(orderSP.getAsString(OhspConstants.OHSP_VALUE_DATE)).toString());
			contract.setRenewedContractnoOid(renewedContract.getObjid());

			session.save(contract);
			
			// Yeni sözleşme için Ödünç Hareket kaydı oluşturulur.
			OhspTransactionMap transactionNew = new OhspTransactionMap();
			transactionNew.setContractNoOid(contract.getObjid());
			transactionNew.setContractDate(new MKKDateTime(true).toString());
			transactionNew.setProcessType(OhspConstants.OHSP_TRANSACTION_OPEN);
			transactionNew.setProcessDate(new MKKDateTime(true).toDateString());
			transactionNew.setMsgIdOid(orderSP.getAsString(OhspConstants.OHSP_RENEWED_MSG_ID_OID));
			transactionNew.setMsgSeqNo(new BigDecimal(orderSP.getAsString(OhspConstants.ORDER_SEQ_NO)));
			transactionNew.setIsinMicOid(isinMicOid);
			transactionNew.setAddDefCodeOid(addDefCodeOid);
			transactionNew.setAmount(amount);
			transactionNew.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(transactionNew);

			session.flush();

			OhspUtil.makeNotification(orderSP, orderSP.getAsString(OhspConstants.ORDER_SEQ_NO),
			        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			OhspUtil.call_NOTIFICATIONInNewTx(orderSP, orderSP.getAsString(OhspConstants.ORDER_SEQ_NO), new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void validator_OD(SP spin) throws KSPException {

		if (StringUtils.isEmpty(spin.getAsString(OhspConstants.MESSAGE_SENDER_USER)))
			throw new KSPException(ErrorConstants.TM416_errorCode, "Validation Error : Mesajı gönderen kullanıcı dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.MESSAGE_TYPE_CODE)))
			throw new KSPException(ErrorConstants.TM417_errorCode, "Validation Error : Mesaj tipi dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.MESSAGE_SENDER_USER_TYPE)))
			throw new KSPException(ErrorConstants.TM418_errorCode, "Validation Error : Mesajı gönderen kullanıcı tipi dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.MESSAGE_PURPOSE)))
			throw new KSPException(ErrorConstants.MF10_errorCode, "Validation Error : Mesaj amacı dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.OHSP_VALUE_DATE)))
			throw new KSPException(ErrorConstants.TM419_errorCode, "Validation Error : Valör tarihi dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.OHSP_MATURITY_DATE)))
			throw new KSPException(ErrorConstants.TM420_errorCode, "Validation Error : Vade tarihi dolu olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.ORDER_SEQ_NO)))
			throw new KSPException(ErrorConstants.TM422_errorCode, "Validation Error : Emir numarası tanımlı olmalıdır.");
		else if (StringUtils.isEmpty(spin.getAsString(OhspConstants.MESSAGE_MESSAGE_OID)))
			throw new KSPException(ErrorConstants.TM423_errorCode, "Validation Error : Messaja numarası dolu olmalıdır.");

		try {
			new BigDecimal(spin.getAsString(OhspConstants.OHSP_AMOUNT));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

}