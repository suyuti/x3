
package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bistech.orm.BistechMessages;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.tvsintegration.orm.SonicJmsMessages;

public class BistechMessagesControlAU extends AuroraScreenUI {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_BISTECH_LIST_SEARCH_MESSAGES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_NASDAQ_LIST_SEARCH_MESSAGES)
	public static CSBag bistechSearchMessages(CSBag inBag) throws CSException {
		Session session = null;

		CSBag outBag = new CSBag();

		try {
			validateSearchCriteria(inBag);
			String date = inBag.get("DATE").toString();
			String senderRef = inBag.get("SENDER_REFERENCE").toString();
			String statuSender = inBag.get("STATU_SENDER").toString();
			String mesajTipi = inBag.get("MESAJ_TIPI").toString();

			session = HibernateUtil.getSession();

			if (StringUtils.equals(mesajTipi, "BISTECH")) {
				StringBuilder sqlQueryBuilder = new StringBuilder();
				sqlQueryBuilder.append("select bistechMesage from BistechMessages bistechMesage ");
				sqlQueryBuilder.append("where trunc(bistechMesage.msgRcvTime) = to_date(:date, 'YYYYMMDD') ");
				sqlQueryBuilder.append(" and bistechMesage.recordStatus = 'A' ");
				if (StringUtils.isNotBlank(senderRef))
					sqlQueryBuilder.append("and bistechMesage.senderReference = :senderRef ");
				if (StringUtils.isNotBlank(statuSender))
					sqlQueryBuilder.append("and bistechMesage.msgState = :statuSender ");

				Query<BistechMessages> query = session.createQuery(sqlQueryBuilder.toString());

				query.setParameter("date", date);
				if (!StringUtils.isEmpty(senderRef))
					query.setParameter("senderRef", senderRef);
				if (!StringUtils.isEmpty(statuSender))
					query.setParameter("statuSender", statuSender);

				List<BistechMessages> lstBistechList = query.list();

				for (int i = 0; i < lstBistechList.size(); i++) {

					BistechMessages bistechList = lstBistechList.get(i);

					outBag.put("NASDAQ_TABLE", i, "OBJID", bistechList.getObjid());
					outBag.put("NASDAQ_TABLE", i, "TARIH", bistechList.getMsgRcvTime().toString());
					outBag.put("NASDAQ_TABLE", i, "SENDER_REF", bistechList.getSenderReference() == null ? "" : bistechList.getSenderReference().toString());
					outBag.put("NASDAQ_TABLE", i, "DURUM", bistechList.getMsgState() == null ? "" : bistechList.getMsgState().toString());
					outBag.put("NASDAQ_TABLE", i, "DOSYA_ADI", bistechList.getFileName() == null ? "" : bistechList.getFileName().toString());
					outBag.put("NASDAQ_TABLE", i, "MESSAGE", bistechList.getMsgLob() == null ? "" : HibernateUtil.clobToString(bistechList.getMsgLob()));

				}
			}
			else if (StringUtils.equals(mesajTipi, "SONIC")) {

				StringBuilder sqlQueryBuilder = new StringBuilder();
				sqlQueryBuilder.append(" select sonic from SonicJmsMessages sonic ");
				sqlQueryBuilder.append(" where trunc(sonic.preparationDate) = to_date(:date, 'YYYYMMDD') ");
				sqlQueryBuilder.append(" and sonic.recordStatus = 'A' ");
				if (StringUtils.isNotBlank(senderRef))
					sqlQueryBuilder.append("and sonic.senderReference = :senderRef ");
				if (StringUtils.isNotBlank(statuSender))
					sqlQueryBuilder.append("and sonic.jmsFlag = :statuSender ");

				Query<SonicJmsMessages> querySonic = session.createQuery(sqlQueryBuilder.toString());

				querySonic.setParameter("date", date);
				if (!StringUtils.isEmpty(senderRef))
					querySonic.setParameter("senderRef", senderRef);
				if (!StringUtils.isEmpty(statuSender))
					querySonic.setParameter("statuSender", statuSender);

				List<SonicJmsMessages> lstSonicList = querySonic.list();

				for (int i = 0; i < lstSonicList.size(); i++) {

					SonicJmsMessages sonicList = lstSonicList.get(i);

					outBag.put("NASDAQ_TABLE", i, "OBJID", sonicList.getObjid());
					outBag.put("NASDAQ_TABLE", i, "TARIH", sonicList.getPreparationDate().toString());
					outBag.put("NASDAQ_TABLE", i, "SENDER_REF", sonicList.getSenderReference() == null ? "" : sonicList.getSenderReference().toString());
					outBag.put("NASDAQ_TABLE", i, "DURUM", sonicList.getJmsFlag() == null ? "" : sonicList.getJmsFlag());
					outBag.put("NASDAQ_TABLE", i, "DOSYA_ADI", "");
					outBag.put("NASDAQ_TABLE", i, "MESSAGE", sonicList.getMessageText() == null ? "" : HibernateUtil.clobToString(sonicList.getMessageText()));

				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_UPDATE_BISTECH_MESSAGE)
	public static CSBag updateBistechMessage(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		try {
			String durum = inBag.get("DURUM").toString();

			if (StringUtils.equals(durum, "T"))
				createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.BISTECH_MES_T);
			else if (StringUtils.equals(durum, "F"))
				createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.BISTECH_MES_F);
			else if (StringUtils.equals(durum, "D"))
				createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.BISTECH_MES_D);
			else if (StringUtils.equals(durum, "UPLOAD"))
				createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.BISTECH_MES_UPLOAD);

			if (StringUtils.equals(durum, "UPLOAD")) {
				SP spin = new SP();
				spin.put("FILE_TEXT", inBag.get("FILE_TEXT").toString());
				spin.put("FILE_NAME", inBag.get("FILE_NAME").toString());
				spin.put("PURPOSE_OID", inBag.get("PURPOSE_OID").toString());
				spin.setServiceName(MksServiceEnum.BISTECH_PROCESS_UPLOAD_FILE);
				ServiceExecuter.execute(spin);
				createScreenMessage(outBag, "İşleminiz başarıyla gerçekleştirilmiştir.");
			}
			else {
				SP spOut = new SP();
				boolean isSelectedExists = false;
				for (int i = 0; i < inBag.getSize("NASDAQ_TABLE"); i++) {
					if (inBag.get("NASDAQ_TABLE", i, "SELECTION").toString().equals("1")) {

						isSelectedExists = true;
						spOut.put("OBJID", inBag.get("NASDAQ_TABLE", i, "OBJID").toString());
						spOut.put("SENDER_REF", inBag.get("NASDAQ_TABLE", i, "SENDER_REF").toString());
						spOut.put("DURUM", durum);
						spOut.put("MESAJ_TIPI", inBag.get("MESAJ_TIPI").toString());
						spOut.put("FILE_NAME", inBag.get("NASDAQ_TABLE", i, "DOSYA_ADI").toString());
						spOut.setServiceName(MksServiceEnum.SERVICE_MANAGEMENT_UPDATE_MQ_BISTECH_MESSAGES);
						ServiceExecuter.execute(spOut);
					}
				}

				if (!isSelectedExists)
					createScreenMessage(outBag, "işlemi gerçekleştirmek için en az bir veri seçilmelidir.");
				else
					createScreenMessage(outBag, "İşleminiz başarıyla gerçekleştirilmiştir.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static void validateSearchCriteria(CSBag inBag) throws CSException {

		if (StringUtils.isEmpty(inBag.get("DATE").toString()))
			ExceptionHandler.throwCSException("Tarihi bilgisi dolu olmalıdır.");
	}

}