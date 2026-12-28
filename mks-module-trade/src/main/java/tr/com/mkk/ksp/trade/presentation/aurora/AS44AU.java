package tr.com.mkk.ksp.trade.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.GrossSettlementInvestors;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author skilic
 *
 * 
 */

public class AS44AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_AS44AU_LOAD_TABLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_AS44AU_LOAD_TABLE)
 public static CSBag loadTable(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			String investor = inBag.get("INVESTOR").toString();
			String status = inBag.get("STATUS").toString();
			String startDate = inBag.get("START_DATE").toString();
			String endDate = inBag.get("END_DATE").toString();


			if ((!StringUtils.isEmpty(startDate) && !StringUtils.isEmpty(endDate)) && MKKDateTimeUtil.isAfterDate(new MKKDateTime(startDate), new MKKDateTime(endDate)))
				throw new KSPException(ErrorConstants.GE062_errorCode, "Başlangıç Tarihi, Bitiş Tarihinden küçük olmalıdır.");



			session = HibernateUtil.getSession();
			String qryStr = "select gls from GrossSettlementInvestors gls where 1 = 1 ";

			if (StringUtils.isNotBlank(investor)) {

				qryStr += " and  gls.investor.registryNo = :investor";
			}
			if (StringUtils.isNotBlank(status)) {

				qryStr += " and gls.opStat = :status";
			}

			if (StringUtils.isNotBlank(startDate)) {

				qryStr += " and  TO_DATE( trunc(gls.startDate)) >= TO_DATE( :startDate , 'YYYYMMDD') ";
			}

			if (StringUtils.isNotBlank(endDate)) {

				qryStr += " and TO_DATE( trunc(gls.endDate)) <= TO_DATE( :endDate , 'YYYYMMDD') ";
			}

			Query<?> query = session.createQuery(qryStr);

			if (StringUtils.isNotBlank(investor))
				query.setParameter("investor", Integer.parseInt(investor));
			if (StringUtils.isNotBlank(status))
				query.setParameter("status", status);
			if (StringUtils.isNotBlank(startDate))
				query.setParameter("startDate", startDate);
			if (StringUtils.isNotBlank(endDate))
				query.setParameter("endDate", endDate);

			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				GrossSettlementInvestors gross = (GrossSettlementInvestors) list.get(i);

				outBag.put("TABLO", i, "INVESTER", gross.getInvestor().getRegistryNo());
				outBag.put("TABLO", i, "NAME_SURNAME_TITLE",
				        StringUtils.isNotBlank(gross.getInvestor().getTitle()) ? gross.getInvestor().getTitle() : gross.getInvestor().getFirstName() + " " + gross.getInvestor().getLastName());
				outBag.put("TABLO", i, "STARTING_DATE", MKKDateTimeUtil.formatAsMKKDate(gross.getStartDate()));
				outBag.put("TABLO", i, "END_DATE", MKKDateTimeUtil.formatAsMKKDate(gross.getEndDate()));
				outBag.put("TABLO", i, "STATUS", gross.getOpStat());
				outBag.put("TABLO", i, "OBJID", gross.getObjid());
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}

		return outBag;
	}// end of method

	/**
	 * SERVICE : MKK_AS44AU_SAVE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_AS44AU_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spOut = null;

		String invester = inBag.get("INVESTER").toString();
		String startingDate = inBag.get("STARTING_DATE").toString();
		String endDate = inBag.get("END_DATE").toString();
		String status = inBag.get("STATUS").toString();

		try {
			spOut = createMessage(inBag, KSPConstants.ALIM_SATIM, TradeConstants.PURPOSE_AS44_NEW_GROSS_SETTLEMENT_INVESTORS);

			if (StringUtils.isBlank(invester))
				ExceptionHandler.throwCSException("Yatırımcı alanının doldurulması zorunludur.");

			if (StringUtils.isBlank(startingDate))
				ExceptionHandler.throwCSException("Başlangıç Tarihi alanının doldurulması zorunludur.");

			if (StringUtils.isBlank(endDate))
				ExceptionHandler.throwCSException("Bitiş Tarihi alanının doldurulması zorunludur.");

			if (StringUtils.isBlank(status))
				ExceptionHandler.throwCSException("Durum alanının doldurulması zorunludur.");

			if (MKKDateTimeUtil.isLessThanOrEqualToDate(new MKKDateTime(endDate), new MKKDateTime(startingDate)))
				ExceptionHandler.throwCSException("Bitiş Tarihi Başlangıç Tarihinden küçük ya da eşit olamaz.");


		SP temp = new SP();
		temp.putAll(spOut);

		temp.put("INVESTER", invester);
		temp.put("STARTING_DATE", startingDate);
		temp.put("END_DATE", endDate);
		temp.put("STATUS", status);

		temp.setServiceName(MksServiceEnum.TRADE_AS44_NEW_GROSS_SETTLEMENT_INVESTORS);

			ServiceExecuter.execute(temp);
			createScreenMessage(outBag, "Mesajınız " + spOut.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (KSPException e) {
			handleException(e);

		}
		return outBag;
	}

	/**
	 * <b>Servis adi: </b> MKK_AS44AU_PROCESS <br>
	 * <b>Amac: </b>güncelleme ve silme işlemi yapılır <br>
	 * 
	 * @author skilic
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_AS44AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		try {
			String purpose = "", messageText = "";

			if (inBag.get("PURPOSE").toString().equals("UPDATE"))
				purpose = TradeConstants.PURPOSE_AS44_UPDATE_GROSS_SETTLEMENT_INVESTORS;
			else if (inBag.get("PURPOSE").toString().equals("DELETE"))
				purpose = TradeConstants.PURPOSE_AS44_DELETE_GROSS_SETTLEMENT_INVESTORS;

			SP message = createMessage(inBag, KSPConstants.ALIM_SATIM, purpose);

			boolean check = false;
			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "CHECK").toBoolean()) {
					check = true;
					break;
				}
			}
			if (!check) {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");

				return outBag;
			}

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "CHECK").toBoolean()) {

					try {
						messageText += i + 1;

						SP temp = new SP();
						temp.putAll(message);
						String objId = inBag.get("TABLE", i, "OBJID").toString();
						String invester = inBag.get("TABLE", i, "INVESTER").toString();
						String startingDate = inBag.get("TABLE", i, "STARTING_DATE").toString();
						String endDate = inBag.get("TABLE", i, "END_DATE").toString();
						String status = inBag.get("TABLE", i, "STATUS").toString();

						if (StringUtils.isBlank(invester))
							ExceptionHandler.throwCSException("Yatırımcı alanının doldurulması zorunludur.");

						if (StringUtils.isBlank(startingDate))
							ExceptionHandler.throwCSException("Başlangıç Tarihi alanının doldurulması zorunludur.");

						if (StringUtils.isBlank(endDate))
							ExceptionHandler.throwCSException("Bitiş Tarihi alanının doldurulması zorunludur.");

						if (StringUtils.isBlank(status))
							ExceptionHandler.throwCSException("Durum alanının doldurulması zorunludur.");

						if (MKKDateTimeUtil.isLessThanOrEqualToDate(new MKKDateTime(endDate), new MKKDateTime(startingDate)))
							ExceptionHandler.throwCSException("Bitiş Tarihi Başlangıç Tarihinden küçük ya da eşit olamaz.");

						temp.put("OBJID", objId);
						temp.put("INVESTER", invester);
						temp.put("STARTING_DATE", startingDate);
						temp.put("END_DATE", endDate);
						temp.put("STATUS", status);

						if (inBag.get("PURPOSE").toString().equals("UPDATE")) {
							temp.setServiceName(MksServiceEnum.TRADE_AS44_UPDATE_GROSS_SETTLEMENT_INVESTORS);

						}
						else if (inBag.get("PURPOSE").toString().equals("DELETE")) {
							temp.setServiceName(MksServiceEnum.TRADE_AS44_DELETE_GROSS_SETTLEMENT_INVESTORS);
						}
						ServiceExecuter.executeInNewTx(temp);
					}
					catch (KSPException e) {
						messageText += ".kayıt " + e.getCode() + ": " + e.getMessage() + "hatasını almıştır.\n";
					}
				}
			}
			createScreenMessage(outBag, "Mesajınız " + messageText + message.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;

	}

}// end of class
