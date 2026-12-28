package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQ_INSTRUCTION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SIO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.orm.DIBSDesc;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.internal.UsufructUtil;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.OSTDesc;
import tr.com.mkk.ksp.securities.orm.StrippedIsinOperation;

@Component(name = MksComponent.Securities)
public class TM86 {

	/**
	 * SECURITIES_TM86_STRIPED_OST_REQUESTS_LIST
	 * 
	 * @param spIn:STRIP_UST_ISIN, ISLEM_TURU, UYE_KODU, HESAP_NO
	 * @return SP:TABLE{uye+, hesap+, mic, isin, ektanim+, islemAdedi, oid},ROW_COUNT
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM86_STRIPED_OST_REQUESTS_LIST)
	public SP listele(SP spIn) throws KSPException {

		Session session = null;
		SP spout = new SP();

		try {
			String stripUstIsin = spIn.getAsString("STRIP_UST_ISIN");
			String islemTuru = spIn.getAsString("ISLEM_TURU");
			String uyeKodu = spIn.getAsString("UYE_KODU");
			String hesapNo = spIn.getAsString("HESAP_NO");

			session = HibernateUtil.getSession();
			StringBuilder strSql = new StringBuilder();
			strSql.append("select aim.memberByMbrIdOid.title, ");
			strSql.append("       aim.mbrAccNo, ");
			strSql.append("       im.mic.mic, ");
			strSql.append("       im.isin.isin, ");
			strSql.append("       sad.addDefCode, ");
			strSql.append("       sio.transAmount, ");
			strSql.append("       sio.opType, ");
			strSql.append("       sio.objid ");
			strSql.append("  from AccsInMbr aim, ");
			strSql.append("       IsinsMic im,  ");
			strSql.append("       SecAdditionalDef sad, ");
			strSql.append("       StrippedIsinOperation sio ");
			strSql.append(" where im.objid=sio.isinMicOid ");
			strSql.append("  and aim.memberByMbrIdOid.objid=sio.mbrIdOid ");
			strSql.append("  and aim.account.objid=sio.csdAccNoOid  ");
			strSql.append("  and sad.objid=sio.addDefCodeOid ");
			strSql.append("  and sio.opStat=:opStat ");
			strSql.append("  and sio.opType=:opType ");
			strSql.append("  and sio.apFlag='A' ");
			if (!uyeKodu.equals(""))
				strSql.append("  and aim.memberByMbrIdOid.mbrId=:mbrId ");
			if (!hesapNo.equals(""))
				strSql.append("  and aim.mbrAccNo=:accountNo ");
			if (!stripUstIsin.equals(""))
				strSql.append("  and im.isin.isin=:isin ");

			Query<?> query = session.createQuery(strSql.toString());
			query.setParameter("opStat", "GR");
			query.setParameter("opType", islemTuru);
			if (!uyeKodu.equals(""))
				query.setParameter("mbrId", uyeKodu);
			if (!hesapNo.equals(""))
				query.setParameter("accountNo", hesapNo);
			if (!stripUstIsin.equals(""))
				query.setParameter("isin", stripUstIsin);

			// sorguyu cek
			List strips = query.list();

			for (int i = 0; i < strips.size(); i++) {// tabloyu doldur
				Object[] row = (Object[]) strips.get(i);

				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_UYE, row[0].toString());
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_HESAP, row[1].toString());
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_MIC, row[2].toString());
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN, row[3].toString());
				spout.put(PARAM_KEY_TABLE, i, "EKTANIM", row[4].toString());
				spout.put(PARAM_KEY_TABLE, i, "ISLEMADEDI", row[5].toString());
				spout.put(PARAM_KEY_TABLE, i, "ISLEMTURU", row[6].toString());
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_SIO_OID, row[7].toString());
			}

			spout.put("ROW_COUNT", strips.size());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * SECURITIES_TM86_STRIPED_OST_REQUESTS_APPROVE
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM86_STRIPED_OST_REQUESTS_APPROVE)
	public SP onayla(SP spIn) throws KSPException {

		Session session = null;
		try {

			String islemTuru = spIn.getAsString("ISLEM_TURU");
			String sioOid = spIn.getAsString(PARAM_KEY_SIO_OID);
			String msgOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);

			session = HibernateUtil.getSession();
			StrippedIsinOperation sio = session.get(StrippedIsinOperation.class, sioOid);

			/*
			 * TM712 Stripli ÖST Ayrıştırma Birleştirme Listesindeki kaydın durumu Giriş olmalıdır.
			 */
			if (!"GR".equals(sio.getOpStat()))
				throw new KSPException(ErrorConstants.TM712_errorCode,
				        "Stripli ÖST Ayrıştırma Birleştirme Listesindeki kaydın durumu Giriş olmalıdır.");

			if ("A".equals(islemTuru)) {

				StringBuilder strQuery = new StringBuilder();
				strQuery.append("select b.balance, ");
				strQuery.append("       ost.kiymetNevi ");
				strQuery.append("  from Balance b, ");
				strQuery.append("       DIBSDesc dd, ");
				strQuery.append("       OSTDesc ost,  ");
				strQuery.append("       IsinsMic im ");
				strQuery.append(" where b.isLast='E' ");
				strQuery.append("   and b.isinMicOid=:isinMicOid ");
				strQuery.append("   and b.mbrIdOid=:mbrOid ");
				strQuery.append("   and b.subAccountOid=:subAccOid ");
				strQuery.append("   and b.addDefCodeOid=:addDefCodeOid ");
				strQuery.append("   and b.accountOid=:accOid ");
				strQuery.append("   and b.isinMicOid=im.objid ");
				strQuery.append("   and dd.isinOid=im.isin.objid  ");
				strQuery.append("   and ost.objid=dd.ostDescOid ");
				strQuery.append("");

				Query<?> query = session.createQuery(strQuery.toString());
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, sio.getIsinMicOid());
				query.setParameter("mbrOid", sio.getMbrIdOid());
				query.setParameter("subAccOid", sio.getSubAccCodeOid());
				query.setParameter("addDefCodeOid", sio.getAddDefCodeOid());
				query.setParameter("accOid", sio.getCsdAccNoOid());

				List list = query.list();

				if (list.size() != 1)
					throw (new KSPException("balance tablosundan beklenenden farklı sayida" +
					        "kayıt geldi. gelen kayit sayisi:" + list.size()));

				Object[] objs = (Object[]) list.get(0);
				BigDecimal balance = (BigDecimal) objs[0];
				String kiymetNevi = (String) objs[1];

				/*
				 * TM740 Ayrıştırmaya konu kıymetin kıymet nevi Tüm Kıymet olmalıdır.
				 */
				if (!kiymetNevi.equals(SecuritiesConstants.TUM_KIYMET)) {
					throw new KSPException(ErrorConstants.TM740_errorCode, "Ayrıştırmaya konu kıymetin kıymet nevi Tüm Kıymet olmalıdır.");
				}

				/*
				 * TM708 İşlem türü ayrıştırma ise; İşlem adedi hesap bakiyesinden büyük olamaz.
				 */
				if (sio.getTransAmount().compareTo(balance) > 0) {
					throw new KSPException(ErrorConstants.TM708_errorCode, "İşlem adedi hesap bakiyesinden büyük olamaz.");
				}

				ayristirmaYap(sio, msgOid);
			}
			else if ("B".equals(islemTuru)) {
				/*
				 * TM709 İşlem türü birleştirme ise; İlgili Strip ISIN a ait İşlem adedi hesapta bulunan minimum kupon veya anapara bakiyesinden büyük olamaz.
				 */

				// //anapara ve kuponlari al
				StringBuilder strQuery = new StringBuilder();
				strQuery.append("select im ");
				strQuery.append("  from IsinsMic im, ");
				strQuery.append("       IsinsMic im2, ");
				strQuery.append("       DIBSDesc dd, ");
				strQuery.append("       OSTDesc ost ");
				strQuery.append(" where dd.stripIsinOid=im2.isin.objid ");
				strQuery.append("   and im2.objid=:stripImOid ");
				strQuery.append("   and dd.ostDescOid=ost.objid ");
				strQuery.append("   and ost.kiymetNevi in ('ANP', 'KPN') ");
				strQuery.append("   and dd.isinOid=im.isin.objid ");
				strQuery.append("   and im.isin.vadesi>trunc(:guncelTarih) ");
				Query<?> query = session.createQuery(strQuery.toString());

				query.setParameter("guncelTarih", new MKKDateTime().getDateTime());
				query.setParameter("stripImOid", sio.getIsinMicOid());
				List anpKpns = query.list();
				SP sp = null;
				for (int i = 0; i < anpKpns.size(); i++) {

					IsinsMic im = (IsinsMic) anpKpns.get(i);

					sp = new SP();
					sp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
					sp.put("ACCOUNT_OID", sio.getCsdAccNoOid());
					sp.put("SUBACCOUNT_OID", sio.getSubAccCodeOid());
					sp.put("ISIN_MIC_OID", im.getObjid());
					sp.put("ADD_DEF_CODE_OID", sio.getAddDefCodeOid());
					sp.put("MBR_ID_OID", sio.getMbrIdOid());

					sp = ServiceExecuter.execute(sp);
					if (!sp.existsKey("BALANCE") || sp.get("BALANCE").toBigDecimal().compareTo(sio.getTransAmount()) < 0)
						throw new KSPException(ErrorConstants.TM709_errorCode,
						        "İlgili Strip ISIN a ait İşlem adedi hesapta bulunan minimum kupon veya anapara bakiyesinden büyük olamaz.");
				}

				birlestirmeYap(sio, msgOid);
			}

			/*
			 * Stripli ÖST Ayrıştırma Birleştirme listesindeki(STRIPPED_ISIN_OPERATIONS) Giriş durumundaki kaydın A/P flag'i Pasif olarak güncellenir ve tabloya yeni bir kayıt eklenir.
			 */

			sio.setApFlag("P");
			session.update(sio);

			StrippedIsinOperation nSio = new StrippedIsinOperation();

			// yeni kayit at
			nSio.setOpType(sio.getOpType());
			nSio.setMbrIdOid(sio.getMbrIdOid());
			nSio.setCsdAccNoOid(sio.getCsdAccNoOid());
			nSio.setSubAccCodeOid(sio.getSubAccCodeOid());
			nSio.setIsinMicOid(sio.getIsinMicOid());
			nSio.setAddDefCodeOid(sio.getAddDefCodeOid());
			nSio.setTransAmount(sio.getTransAmount());
			nSio.setOpStat("ON");
			nSio.setApFlag("A");
			nSio.setProcessDate(new MKKDateTime().getDateTime());
			nSio.setMsgIdOid(msgOid);
			nSio.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(nSio);
			session.flush();

			/* Sistem, yapılan işlemi BİLDİRİM sistemine iletir. */
			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");

			/*
			 * Kullanıcı kodu, değişiklik tarih ve saatiyle birlikte yapılan işlemlerin log kaydı tutulur.
			 */

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static void birlestirmeYap(StrippedIsinOperation sio, String msgOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder strQuery = new StringBuilder();
			strQuery.append("select im, ost, dd  ");
			strQuery.append("  from DIBSDesc dd, ");
			strQuery.append("       IsinsMic im, ");
			strQuery.append("       OSTDesc ost, ");
			strQuery.append("       IsinsMic im2 ");
			strQuery.append(" where ost.kiymetNevi in ('ANP', 'KPN') ");
			strQuery.append("  and dd.isinOid=im.isin.objid ");
			strQuery.append("  and im.isin.vadesi>trunc(:guncelTarih) ");
			strQuery.append("  and ost.objid=dd.ostDescOid ");
			strQuery.append("  and im2.objid =:stripImOid ");
			strQuery.append("  and im2.isin.objid=dd.stripIsinOid ");
			Query query = session.createQuery(strQuery.toString());

			query.setParameter("stripImOid", sio.getIsinMicOid());
			query.setParameter("guncelTarih", new MKKDateTime().getDateTime());

			List ll = query.list();
			SP tempSP = new SP();
			String instCodeOid = UsufructUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.STRIPLI_KIYMET_BIRLESTIRME_CIKIS__TALIMATI).getAsString(PARAM_KEY_MKK_INST_CODE_OID);

			MKKDateTime startDate = new MKKDateTime(true);
			MKKDateTime valorDate = new MKKDateTime(new MKKDateTime(true).toDateString());
			if (MKKDateTimeUtil.isBeforeDate(startDate, valorDate))
				startDate = valorDate;
			String startDateStr = startDate.toDateString();

			for (int i = 0; i < ll.size(); i++) {
				Object[] row = (Object[]) ll.get(i);

				IsinsMic im = (IsinsMic) row[0];
				OSTDesc ost = (OSTDesc) row[1];
				DIBSDesc dibs = (DIBSDesc) row[2];

				tempSP.clear();
				tempSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				tempSP.put(PARAM_KEY_MKK_INST_ID,SequenceGenerator.getNextStringValue(PARAM_KEY_SEQ_INSTRUCTION_ID));
				tempSP.put(PARAM_KEY_MKK_INST_SEQ_NO, Integer.toString(1));
				tempSP.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
				tempSP.put(PARAM_KEY_MKK_INST_DATE, new MKKDateTime(true).toDateString());
				tempSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, sio.getAddDefCodeOid());
				tempSP.put(PARAM_KEY_MKK_INST_STATUS, KSPConstants.ANLIK);
				tempSP.put(PARAM_KEY_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
				tempSP.put(PARAM_KEY_MKK_INST_AMOUNT, sio.getTransAmount());
				tempSP.put(PARAM_KEY_MKK_INST_REMAINDER, sio.getTransAmount());
				tempSP.put(PARAM_KEY_MKK_INST_START_DATE, startDateStr);
				tempSP.put(PARAM_KEY_MKK_INST_START_TIME, KSPConstants.DEFAULT_INST_START_TIME);
				tempSP.put(PARAM_KEY_MKK_INST_END_DATE, startDateStr);
				tempSP.put(PARAM_KEY_MKK_INST_END_TIME, KSPConstants.DEFAULT_INST_END_TIME);
				tempSP.put(PARAM_KEY_MKK_INST_PIECED, KSPConstants.HAYIR);
				tempSP.put(PARAM_KEY_MKK_INST_PRIORITY, SecuritiesConstants.DEFAULT_INSTRUCTION_PRIORITY);
				tempSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, sio.getMbrIdOid());
				tempSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, "");
				tempSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, sio.getCsdAccNoOid());
				tempSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID, "");
				tempSP.put(PARAM_KEY_MKK_INST_ISINMIC_OID, im.getObjid());
				tempSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, sio.getSubAccCodeOid());
				tempSP.put(PARAM_KEY_MKK_INST_TO_SUB_OID, sio.getSubAccCodeOid());
				tempSP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, new BigDecimal("0"));
				tempSP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, "1");
				tempSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgOid);
				ServiceExecuter.execute(tempSP);

				/*
				 * Talimat yaratılan her bir kıymet için (Kupon-anapara) DIBS_DESC tablosundaki ve (bu tabloya OSTDESC_OID ile bağlanan) OST_DESC tablosundaki kayıtların İhraç Nominali(IHRAC_NOMINALI)
				 * değeri "işlem adedi" kadar azaltılır.
				 */

				dibs.setIhracEdilenNominal(dibs.getIhracEdilenNominal().subtract(sio.getTransAmount()));

				EntityUtil.saveOrUpdateEntity(dibs);
				EntityUtil.saveOrUpdateEntity(ost);
			}

			/*
			 * STBIG STRİPLİ KIYMET BİRLEŞTİRME GİRİŞ TALİMATI yaratılır
			 */
			// ust isin_mici al
			
			StringBuilder strBuilder = new StringBuilder();
			strBuilder.append("select im2  ");
			strBuilder.append("  from DIBSDesc dd, ");
			strBuilder.append("       IsinsMic im, ");
			strBuilder.append("       OSTDesc ost, ");
			strBuilder.append("       IsinsMic im2 ");
			strBuilder.append(" where ost.kiymetNevi ='TUM' ");
			strBuilder.append("   and dd.isinOid=im.isin.objid ");
			strBuilder.append("   and ost.objid=dd.ostDescOid ");
			strBuilder.append("   and im.objid =:araIsinOid ");
			strBuilder.append("   and im2.isin.objid=dd.stripIsinOid ");
			query = session.createQuery(strBuilder.toString());

			query.setParameter("araIsinOid", sio.getIsinMicOid());
			IsinsMic im = (IsinsMic) query.list().get(0);

			instCodeOid = UsufructUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.STRIPLI_KIYMET_BIRLESTIRME_GIRIS__TALIMATI).getAsString(PARAM_KEY_MKK_INST_CODE_OID);
			tempSP.clear();
			tempSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			tempSP.put(PARAM_KEY_MKK_INST_ID, SequenceGenerator.getNextStringValue(PARAM_KEY_SEQ_INSTRUCTION_ID));
			tempSP.put(PARAM_KEY_MKK_INST_SEQ_NO, Integer.toString(1));
			tempSP.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
			tempSP.put(PARAM_KEY_MKK_INST_DATE, new MKKDateTime(true).toDateString());
			tempSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, sio.getAddDefCodeOid());
			tempSP.put(PARAM_KEY_MKK_INST_STATUS, KSPConstants.ANLIK);
			tempSP.put(PARAM_KEY_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
			tempSP.put(PARAM_KEY_MKK_INST_AMOUNT, sio.getTransAmount());
			tempSP.put(PARAM_KEY_MKK_INST_REMAINDER, sio.getTransAmount());
			tempSP.put(PARAM_KEY_MKK_INST_START_DATE, startDateStr);
			tempSP.put(PARAM_KEY_MKK_INST_START_TIME, KSPConstants.DEFAULT_INST_START_TIME);
			tempSP.put(PARAM_KEY_MKK_INST_END_DATE, startDateStr);
			tempSP.put(PARAM_KEY_MKK_INST_END_TIME, KSPConstants.DEFAULT_INST_END_TIME);
			tempSP.put(PARAM_KEY_MKK_INST_PIECED, KSPConstants.HAYIR);
			tempSP.put(PARAM_KEY_MKK_INST_PRIORITY, SecuritiesConstants.DEFAULT_INSTRUCTION_PRIORITY);
			tempSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, "");
			tempSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, sio.getMbrIdOid());
			tempSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, "");
			tempSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID, sio.getCsdAccNoOid());
			tempSP.put(PARAM_KEY_MKK_INST_ISINMIC_OID, im.getObjid());
			tempSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, sio.getSubAccCodeOid());
			tempSP.put(PARAM_KEY_MKK_INST_TO_SUB_OID, sio.getSubAccCodeOid());
			tempSP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, new BigDecimal("0"));
			tempSP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, "1");
			tempSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgOid);
			ServiceExecuter.execute(tempSP);

			/*
			 * Strip Üst ISIN kodlu kıymetin Strip Üst ISIN ına ait DIBS_DESC tablosundaki ve (bu tabloya OSTDESC_OID ile bağlanan) OST_DESC tablosundaki kaydın İhraç Nominali(IHRAC_NOMINALI) değeri
			 * "işlem adedi" kadar artırılır.
			 */
			query = session.createQuery("select ost, d2 from OSTDesc ost, DIBSDesc d1, DIBSDesc d2, IsinsMic im " +
			        "where im.objid=:isinMicOid " +
			        "and d1.isinOid=im.isin.objid " +
			        "and d2.isinOid=d1.stripIsinOid " +
			        "and d2.ostDescOid=ost.objid ");
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, sio.getIsinMicOid());
			List lo = query.list();

			if (lo.size() != 1)
				throw new KSPException("beklenmedik sayida kayıt var");

			Object[] row = (Object[]) lo.get(0);

			OSTDesc ost = (OSTDesc) row[0];
			DIBSDesc dibs = (DIBSDesc) row[1];

			dibs.setIhracEdilenNominal(dibs.getIhracEdilenNominal().add(sio.getTransAmount()));

			session.saveOrUpdate(dibs);
			session.saveOrUpdate(ost);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void ayristirmaYap(StrippedIsinOperation sio, String msgOid) throws KSPException {
		try {

			String instCodeOid = UsufructUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.STRIPLI_KIYMET_AYRISTIRMA_CIKIS_TALIMATI).getAsString(PARAM_KEY_MKK_INST_CODE_OID);

			MKKDateTime startDate = new MKKDateTime(true);
			MKKDateTime valorDate = new MKKDateTime(new MKKDateTime(true).toDateString());
			if (MKKDateTimeUtil.isBeforeDate(startDate, valorDate))
				startDate = valorDate;
			String startDateStr = startDate.toDateString();

			SP tempSP = new SP();
			tempSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			tempSP.put(PARAM_KEY_MKK_INST_ID, SequenceGenerator.getNextStringValue(PARAM_KEY_SEQ_INSTRUCTION_ID));
			tempSP.put(PARAM_KEY_MKK_INST_SEQ_NO, Integer.toString(1));
			tempSP.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
			tempSP.put(PARAM_KEY_MKK_INST_DATE, new MKKDateTime(true).toDateString());
			tempSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, sio.getAddDefCodeOid());
			tempSP.put(PARAM_KEY_MKK_INST_STATUS, KSPConstants.ANLIK);
			tempSP.put(PARAM_KEY_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
			tempSP.put(PARAM_KEY_MKK_INST_AMOUNT, sio.getTransAmount());
			tempSP.put(PARAM_KEY_MKK_INST_REMAINDER, sio.getTransAmount());
			tempSP.put(PARAM_KEY_MKK_INST_START_DATE, startDateStr);
			tempSP.put(PARAM_KEY_MKK_INST_START_TIME, KSPConstants.DEFAULT_INST_START_TIME);
			tempSP.put(PARAM_KEY_MKK_INST_END_DATE, startDateStr);
			tempSP.put(PARAM_KEY_MKK_INST_END_TIME, KSPConstants.DEFAULT_INST_END_TIME);
			tempSP.put(PARAM_KEY_MKK_INST_PIECED, KSPConstants.HAYIR);
			tempSP.put(PARAM_KEY_MKK_INST_PRIORITY, SecuritiesConstants.DEFAULT_INSTRUCTION_PRIORITY);
			tempSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, sio.getMbrIdOid());
			tempSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, "");
			tempSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, sio.getCsdAccNoOid());
			tempSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID, "");
			tempSP.put(PARAM_KEY_MKK_INST_ISINMIC_OID, sio.getIsinMicOid());
			tempSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, sio.getSubAccCodeOid());
			tempSP.put(PARAM_KEY_MKK_INST_TO_SUB_OID, sio.getSubAccCodeOid());
			tempSP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, new BigDecimal("0"));
			tempSP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, "1");
			tempSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgOid);
			ServiceExecuter.execute(tempSP);

			/*
			 * Strip Üst ISIN kodlu kıymetin DIBS_DESC tablosundaki kaydının ve ( OSTDESC_OID alanı ile OST_DESC tablosundaki OBJID bağlanan) OST_DESC tablosundaki kaydının İhraç
			 * Nominali(IHRAC_NOMINALI) değeri "işlem adedi" kadar azaltılır.
			 */
			Session session = HibernateUtil.getSession();
			Query strQuery = session.createQuery("select ost,dd from OSTDesc ost, DIBSDesc dd, IsinsMic im " +
			        " where im.objid =:isinMicOid " +
			        " and dd.isinOid=im.isin.objid " +
			        " and dd.ostDescOid=ost.objid ");
			strQuery.setParameter(QUERY_PARAM_ISIN_MIC_OID, sio.getIsinMicOid());
			List list = strQuery.list();
			Object[] rowList = (Object[]) list.get(0);

			OSTDesc ostDesc = (OSTDesc) rowList[0];
			DIBSDesc dibsDesc = (DIBSDesc) rowList[1];

			dibsDesc.setIhracEdilenNominal(dibsDesc.getIhracEdilenNominal().subtract(sio.getTransAmount()));

			session.saveOrUpdate(dibsDesc);
			session.saveOrUpdate(ostDesc);

			/*
			 * DIBS_DESC tablosundaki STRIP_ISIN_OID sahası mesajdaki Strip Üst ISIN koduna eşit olan, kıymet nev'i tüm kıymet olan kıymet bulunur.(1) DIBS_DESC tablosunda STRIP_ISIN_OID sahaları (1)
			 * de bulunan kıymete eşit olan, kıymet nevi kupon veya anapara olan ve vade tarihi (ISINS tablosunda) güncel tarihten büyük olan tüm kıymetler için STAYG STRİPLİ KIYMET AYRIŞTIRMA GİRİŞ
			 * TALİMATI yaratılır:
			 */

			/* ara isini al */
			Query q = session.createQuery("select im from IsinsMic im, IsinsMic im2, DIBSDesc dd, OSTDesc ost " +
			        "where dd.stripIsinOid=im2.isin.objid " +
			        " and im2.objid=:stripIm " +
			        " and dd.isinOid=im.isin.objid " +
			        " and dd.ostDescOid=ost.objid " +
			        " and ost.kiymetNevi='TUM' ");

			q.setParameter("stripIm", sio.getIsinMicOid());

			IsinsMic araIsin = (IsinsMic) q.list().get(0);// ara isini al

			/* anapara ve kuponlari al */
			q = session.createQuery("select im, ost,dd from IsinsMic im, DIBSDesc dd, OSTDesc ost " +
			        " where im.isin.objid=dd.isinOid " +
			        " and dd.stripIsinOid=:araIsinOid " +
			        " and dd.ostDescOid=ost.objid " +
			        " and ost.kiymetNevi in('ANP', 'KPN') " +
			        " and im.isin.vadesi >trunc(:todayDate) ");
			q.setParameter("araIsinOid", araIsin.getIsin().getObjid());
			q.setDate("todayDate", new MKKDateTime().getDateTime());

			List ll = q.list();
			for (int i = 0; i < ll.size(); i++) {
				Object[] row = (Object[]) ll.get(i);

				IsinsMic im = (IsinsMic) row[0];
				OSTDesc ost = (OSTDesc) row[1];
				DIBSDesc dibs = (DIBSDesc) row[2];

				instCodeOid = UsufructUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.STRIPLI_KIYMET_AYRISTIRMA_GIRIS_TALIMATI).getAsString(PARAM_KEY_MKK_INST_CODE_OID);

				tempSP.clear();
				tempSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				tempSP.put(PARAM_KEY_MKK_INST_ID,  SequenceGenerator.getNextStringValue(PARAM_KEY_SEQ_INSTRUCTION_ID));
				tempSP.put(PARAM_KEY_MKK_INST_SEQ_NO, Integer.toString(1));
				tempSP.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
				tempSP.put(PARAM_KEY_MKK_INST_DATE, new MKKDateTime(true).toDateString());
				tempSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, sio.getAddDefCodeOid());
				tempSP.put(PARAM_KEY_MKK_INST_STATUS, KSPConstants.ANLIK);
				tempSP.put(PARAM_KEY_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
				tempSP.put(PARAM_KEY_MKK_INST_AMOUNT, sio.getTransAmount());
				tempSP.put(PARAM_KEY_MKK_INST_REMAINDER, sio.getTransAmount());
				tempSP.put(PARAM_KEY_MKK_INST_START_DATE, startDateStr);
				tempSP.put(PARAM_KEY_MKK_INST_START_TIME, KSPConstants.DEFAULT_INST_START_TIME);
				tempSP.put(PARAM_KEY_MKK_INST_END_DATE, startDateStr);
				tempSP.put(PARAM_KEY_MKK_INST_END_TIME, KSPConstants.DEFAULT_INST_END_TIME);
				tempSP.put(PARAM_KEY_MKK_INST_PIECED, KSPConstants.HAYIR);
				tempSP.put(PARAM_KEY_MKK_INST_PRIORITY, SecuritiesConstants.DEFAULT_INSTRUCTION_PRIORITY);
				tempSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, "");
				tempSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, sio.getMbrIdOid());
				tempSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, "");
				tempSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID, sio.getCsdAccNoOid());
				tempSP.put(PARAM_KEY_MKK_INST_ISINMIC_OID, im.getObjid());
				tempSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, sio.getSubAccCodeOid());
				tempSP.put(PARAM_KEY_MKK_INST_TO_SUB_OID, sio.getSubAccCodeOid());
				tempSP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, new BigDecimal("0"));
				tempSP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, "1");
				tempSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgOid);
				ServiceExecuter.execute(tempSP);

				/*
				 * Talimat yaratılan !!her bir kıymet!! için (Kupon-anapara) (DIBS_DESC) tablosundaki ve (bu tabloya OSTDESC_OID ile bağlanan) OST_DESC tablosundaki kayıtların İhraç
				 * Nominali(IHRAC_NOMINALI) değeri "işlem adedi" kadar artırılır.
				 * 
				 */

				dibs.setIhracEdilenNominal(dibs.getIhracEdilenNominal().add(sio.getTransAmount()));

				EntityUtil.saveOrUpdateEntity(dibs);
				EntityUtil.saveOrUpdateEntity(ost);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * SECURITIES_TM86_STRIPED_OST_REQUESTS_CANCEL
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM86_STRIPED_OST_REQUESTS_CANCEL)
	public SP iptal(SP spIn) throws KSPException {

		Session session = null;
		try {

			/*
			 * Stripli ÖST Ayrıştırma Birleştirme listesindeki (STRIPPED_ISIN_OPERATIONS) Giriş durumundaki kaydın A/P flag'i Pasif olarak güncellenir ve tabloya yeni bir kayıt eklenir.
			 */

			String sioOid = spIn.getAsString(PARAM_KEY_SIO_OID);
			String msgOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);

			session = HibernateUtil.getSession();
			StrippedIsinOperation sio = session.get(
			        StrippedIsinOperation.class, sioOid);

			/*
			 * TM712 Stripli ÖST Ayrıştırma Birleştirme Listesindeki kaydın durumu Giriş olmalıdır.
			 */
			if (!"GR".equals(sio.getOpStat())) {
				throw new KSPException(ErrorConstants.TM712_errorCode,
				        "Stripli ÖST Ayrıştırma Birleştirme Listesindeki kaydın durumu Giriş olmalıdır.");
			}

			sio.setApFlag("P");
			session.update(sio);

			StrippedIsinOperation nSio = new StrippedIsinOperation();
			nSio.setOpType(sio.getOpType());
			nSio.setMbrIdOid(sio.getMbrIdOid());
			nSio.setCsdAccNoOid(sio.getCsdAccNoOid());
			nSio.setSubAccCodeOid(sio.getSubAccCodeOid());
			nSio.setAddDefCodeOid(sio.getAddDefCodeOid());
			nSio.setTransAmount(sio.getTransAmount());
			nSio.setIsinMicOid(sio.getIsinMicOid());
			nSio.setOpStat("IP");
			nSio.setApFlag("A");
			nSio.setProcessDate(new MKKDateTime().getDateTime());
			nSio.setMsgIdOid(msgOid);
			nSio.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(nSio);

			/* Sistem, yapılan işlemi BİLDİRİM sistemine iletir. */
			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");

			/*
			 * Kullanıcı kodu, değişiklik tarih ve saatiyle birlikte yapılan işlemlerin log kaydı tutulur.
			 */
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}