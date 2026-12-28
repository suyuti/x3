package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BAKIYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EKTANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_NEVI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ROW_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STRIP_UST_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.OSTDesc;
import tr.com.mkk.ksp.securities.orm.StrippedIsinOperation;

@Component(name = MksComponent.Securities)
public class TM84 {

	/**
	 * Service Type : MKS service Service Name: SECURITIES_TM84_GET_LIST
	 * 
	 * @param spIn
	 * @return SP:TABLE{uye+, hesap+, mic, isin, ektanim+, islemAdedi},ROW_COUNT
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM84_GET_LIST)
	public SP getList(SP spIn) throws KSPException {
		SP spout = new SP();
		try {
			String stripUstIsin = spIn.getAsString(PARAM_KEY_STRIP_UST_ISIN);
			String islemTuru    = spIn.getAsString(PARAM_KEY_ISLEM_TURU);
			String uyeKodu      = spIn.getAsString(PARAM_KEY_UYE_KODU);
			String hesapNo      = spIn.getAsString(PARAM_KEY_HESAP_NO);
			String mbrOid       = SecuritiesUtil.getMember("", uyeKodu).getAsString(PARAM_KEY_MBR_OID);
			String subAccOid    = getSerbSubAccOid();

			List<List<String>> list = null;
			if ("A".equals(islemTuru))
				list = getListForAyristirma(mbrOid, hesapNo, subAccOid, stripUstIsin);
			else
				list = getListForBirlestirme(mbrOid, hesapNo, subAccOid, stripUstIsin);

			// {uye+, hesap+, mic, isin, ektanim+, BAKİYE},ROW_COUNT
			int i = 0;
			for (i = 0; i < list.size(); i++) {
				List<String> row = list.get(i);
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_UYE     , uyeKodu);
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_HESAP   , row.get(0));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_MIC     , row.get(1));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN    , row.get(2));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_EKTANIM , row.get(3));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_BAKIYE  , row.get(4));
			}
			
			spout.put(PARAM_KEY_ROW_COUNT, i);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	@SuppressWarnings("unchecked")
	private static List<List<String>> getListForAyristirma(String mbrOid, String accountNo, String subAccOid, String dibsIsin) throws KSPException {
		List<List<String>> resutList = new ArrayList<>();

		try {
			StringBuilder mainQueryBuilder = new StringBuilder();
		    mainQueryBuilder.append("select im from DIBSDesc dd, IsinsMic im, OSTDesc ost ");
			mainQueryBuilder.append(" where dd.stripIsinOid is null		");
			mainQueryBuilder.append("   and ost.stripUstIsinOid is null ");
			mainQueryBuilder.append("   and dd.ostDescOid = ost.objid 	");
			mainQueryBuilder.append("   and ost.kiymetNevi = 'TUM' 		");
			mainQueryBuilder.append("   and dd.isinOid = im.isin.objid 	");
			mainQueryBuilder.append("   and exists(select d2.isinOid from DIBSDesc d2, OSTDesc o2 where d2.stripIsinOid=dd.isinOid and d2.ostDescOid=o2.objid and ost.kiymetNevi='TUM' )");
			if(StringUtils.isNotEmpty(dibsIsin))
				mainQueryBuilder.append(" and im.isin.isin = :isin  ");
			
			Query<IsinsMic> mainQuery = HibernateUtil.getSession().createQuery(mainQueryBuilder.toString());
			if(StringUtils.isNotEmpty(dibsIsin))
				mainQuery.setParameter(QUERY_PARAM_ISIN, dibsIsin);

			List<IsinsMic> dibsList = mainQuery.list();

			List<Object[]> balanceList;
			for (IsinsMic isinsMic : dibsList) {

				balanceList = getBalances(accountNo, mbrOid, isinsMic.getObjid(), subAccOid);
				
				for (int j = 0; j < balanceList.size(); j++) {
					Object[] balanceRow = balanceList.get(j);

					resutList.add(getRawData(String.valueOf(balanceRow[0]), isinsMic.getMic().getMic(), isinsMic.getIsin().getIsin(), String.valueOf(balanceRow[1]), String.valueOf(balanceRow[2])));
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return resutList;
	}

	@SuppressWarnings("unchecked")
	private static List<List<String>> getListForBirlestirme(String mbrOid, String hesapNo, String subAccOid, String dibsIsin) throws KSPException {
		List<List<String>> resutList = new ArrayList<>();
		
		try {
			StringBuilder mainQueryBuilder = new StringBuilder();
			mainQueryBuilder.append("select im from DIBSDesc dd, IsinsMic im, OSTDesc ost 	");
			mainQueryBuilder.append(" where dd.stripIsinOid is not null 					");
			mainQueryBuilder.append("   and ost.stripUstIsinOid = dd.stripIsinOid 			");
			mainQueryBuilder.append("   and dd.ostDescOid = ost.objid						");
			mainQueryBuilder.append("   and ost.kiymetNevi = 'TUM' 							");
			mainQueryBuilder.append("   and dd.isinOid = im.isin.objid 						");
			if(StringUtils.isNotEmpty(dibsIsin))
				mainQueryBuilder.append(" and im.isin.isin = :isin  ");
				 
			Query<IsinsMic> mainQuery = HibernateUtil.getSession().createQuery(mainQueryBuilder.toString());
			if(StringUtils.isNotEmpty(dibsIsin))
				mainQuery.setParameter(QUERY_PARAM_ISIN, dibsIsin);

			List<IsinsMic> dibsList = mainQuery.list();

			for (int i = 0; i < dibsList.size(); i++) {
				IsinsMic im = dibsList.get(i);
				
				List<String> isinMicOidList = getIsinsMicOidListForAnpKpn(im.getIsin().getObjid());

				List<Object[]> balanceList = getBalances(hesapNo, mbrOid, isinMicOidList, subAccOid, true);

				Map<String, String> hm = new HashMap<>();

				BigDecimal minBalance = BigDecimal.ZERO;
				String currAcc = "";
				String ekTanim = "";
				
				for (Object[] balance : balanceList) {

					if (currAcc.equals("")) {// ilk atama ise
						currAcc = (String) balance[0];
						minBalance = (BigDecimal) balance[2];
					}
					else if (!currAcc.equals( balance[0])) {// yeni bir hesap ise
						if (currAcc.equals(""))
							continue;
						
						boolean hasAll = true;

						// oncekindeki butun isinlari kapatamamissa bakiye sifir kaydedilecek
						for (String isinMicOid : isinMicOidList) {
							// her hangi bir isin yoksa allHas=false
							if (!hm.containsKey(isinMicOid)) {
								hasAll = false;
								break;
							}
						}
						
						// eksik varsa bakiyeyi sıfır goster
						if (!hasAll)
							minBalance = new BigDecimal(0);

						// listeye ekle
						resutList.add(getRawData(currAcc, im.getMic().getMic(), im.getIsin().getIsin(), ekTanim, String.valueOf(minBalance)));

						// parametrelere ilk degerleri ata
						hm.clear();
						currAcc = (String) balance[0];
						minBalance = (BigDecimal) balance[2];
					}

					ekTanim = (String) balance[1];
					BigDecimal currBal = (BigDecimal) balance[2];
					String isnStr = (String) balance[3];

					minBalance = (minBalance.compareTo(currBal) > 0) ? currBal : minBalance;
					hm.put(isnStr, "1");
				}

				// son satir icin
				if (currAcc.equals(""))
					continue;
				
				boolean hasAll = true;
				// oncekindeki butun isinlari kapatamamissa bakiye sifir kaydedilecek
				for (String isinMicOid : isinMicOidList) {
					// her hangi bir isin yoksa allHas=false
					if (!hm.containsKey(isinMicOid)) {
						hasAll = false;
						break;
					}
				}
				
				if (!hasAll)
					minBalance = new BigDecimal(0);
				
				resutList.add(getRawData(currAcc, im.getMic().getMic(), im.getIsin().getIsin(), ekTanim, String.valueOf(minBalance)));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return resutList;
	}

	/**
	 * Service Type : MKS service Service Name: SECURITIES_TM84_PROCESS
	 * 
	 * @param spIn {EKTANIM,ISIN,MIC,ISLEM_TURU,UYE,HESAP,MESSAGE_OID, ISLEM_ADEDI}
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM84_PROCESS)
	public SP process(SP spIn) throws KSPException {
		try {

			String ektanimOid = SecuritiesUtil.getDefinedAddDef("", spIn.getAsString("EKTANIM")).getObjid();
			IsinsMic isinMic  = SecuritiesUtil._getDefinedOBj(spIn.getAsString("ISIN"), spIn.getAsString("MIC"));
			String islemTuru  = spIn.getAsString("ISLEM_TURU");
			String mbrOid     = SecuritiesUtil.getMember("", spIn.getAsString("UYE")).getAsString(PARAM_KEY_MBR_OID);
			String msgOid     = spIn.getAsString("MESSAGE_OID");
			String accOid     = "";
			String subAccOid  = getSerbSubAccOid();
			BigDecimal transAmount = new BigDecimal(spIn.getAsString("ISLEM_ADEDI"));
			BigDecimal bakiye = new BigDecimal(spIn.getAsString("BAKIYE"));

			SP tmpSp = new SP();
			tmpSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			tmpSp.put("ACC_NO", spIn.getAsString("HESAP"));
			tmpSp.put("MEMBER_OID", mbrOid);
			accOid = ServiceExecuter.execute(tmpSp).getAsString("ACC_OID");
			
			Session session = HibernateUtil.getSession();

			if (islemTuru.equals("A")) {
				if (transAmount.compareTo(bakiye) > 0)
					throw new KSPException(ErrorConstants.TM708_errorCode, "Ayrıştırmaya konu kıymetin kıymet nevi Tüm Kıymet olmalıdır.");

				Query<?> tm740Query = session.createQuery("select ost.objid from DIBSDesc dd, OSTDesc ost where dd.isinOid=:isinOid and dd.ostDescOid=ost.objid and ost.kiymetNevi='TUM' ");
				tm740Query.setParameter("isinOid", isinMic.getIsin().getObjid());
				
				if (tm740Query.list().isEmpty())
					throw new KSPException(ErrorConstants.TM740_errorCode, "Ayrıştırmaya konu kıymetin kıymet nevi Tüm Kıymet olmalıdır.");
			}

			// birlestirme durumunda bakiye min degeri tutuyor zaten. giris oldugundan db'den kontrole gidilmedi, onaya bırakıldı.
			if (islemTuru.equals("B") && transAmount.compareTo(bakiye) > 0)
				throw new KSPException(ErrorConstants.TM709_errorCode, "İşlem türü birleştirme ise; İlgili Strip ISIN a ait İşlem adedi hesapta bulunan minimum kupon veya anapara bakiyesinden büyük olamaz.");
			
			StringBuilder tm711QueryBuilder = new StringBuilder();
            tm711QueryBuilder.append("select sio.objid from StrippedIsinOperation sio   ");
			tm711QueryBuilder.append(" where sio.addDefCodeOid = :ekTanimOid            ");
			tm711QueryBuilder.append("   and sio.csdAccNoOid = :accOid                  ");
			tm711QueryBuilder.append("   and sio.isinMicOid = :isinMicOid               ");
			tm711QueryBuilder.append("   and sio.opStat = :opStat                       ");
			tm711QueryBuilder.append("   and sio.opType = :opType                       ");
			tm711QueryBuilder.append("   and sio.subAccCodeOid = :subAccOid             ");
			tm711QueryBuilder.append("   and sio.mbrIdOid = :mbrOid                     ");
			tm711QueryBuilder.append("   and sio.apFlag = 'A'                           ");
			tm711QueryBuilder.append("   and sio.recordStatus = 'A'                     ");
			
			Query<?> tm711Query = session.createQuery(tm711QueryBuilder.toString());
			tm711Query.setParameter("ekTanimOid", ektanimOid);
			tm711Query.setParameter("accOid"    , accOid);
			tm711Query.setParameter("isinMicOid", isinMic.getObjid());
			tm711Query.setParameter("opStat"    , SecuritiesConstants.OP_STAT_ENTRY);
			tm711Query.setParameter("opType"    , islemTuru);
			tm711Query.setParameter("subAccOid" , subAccOid);
			tm711Query.setParameter("mbrOid"    , mbrOid);
			if (!tm711Query.list().isEmpty())
				throw new KSPException(ErrorConstants.TM711_errorCode, "Stripli ÖST Ayrıştırma Birleştirme Listesinde aynı bilgilere sahip olan Giriş durumunda aktif bir kayıt olmamalıdır.");

			if (islemTuru.equals("B")) {
				SP retSp = new SP();
				retSp.putAll(spIn);
				retSp.setServiceName(MksServiceEnum.SECURITIES_TM84_GET_STRIP_DETAILS);
				retSp = ServiceExecuter.execute(retSp);
				for (int i = 0; i < retSp.getSize(PARAM_KEY_TABLE); i++) {
					// bakiye 1 den buyuk degilse
					if (new BigDecimal(retSp.get(PARAM_KEY_TABLE, i, PARAM_KEY_BAKIYE).toString()).compareTo(BigDecimal.ZERO) < 1)
						throw new KSPException(ErrorConstants.TM712_errorCode,
								"İşlem türü birleştirme ise; birleştirilmek istenen Strip Üst ISIN'a ait olan ve vade tarihi güncel tarihten büyük olan kupon ve anapara kıymetlerden ilgili hesabın "
								+ "SERB alt hesabında herbir kupon ve anapara kıymetlerden en az birer adet olması gerekir.");
				}
			}

			// Stripli ÖST Ayrıştırma Birleştirme listesine(STRIPPED_ISIN_OPERATIONS) aşağıdaki bilgiler ile yeni bir kayıt eklenir.
			StrippedIsinOperation sio = new StrippedIsinOperation();
			sio.setAddDefCodeOid(ektanimOid);
			sio.setCsdAccNoOid(accOid);
			sio.setIsinMicOid(isinMic.getObjid());
			sio.setProcessDate(new MKKDateTime().getDateTime());
			sio.setOpStat(SecuritiesConstants.OP_STAT_ENTRY);
			sio.setOpType(islemTuru);
			sio.setSubAccCodeOid(subAccOid);
			sio.setMbrIdOid(mbrOid);
			sio.setMsgIdOid(msgOid);
			sio.setApFlag(KSPConstants.STATUS_ACTIVE);
			sio.setTransAmount(transAmount);
			sio.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(sio);
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Service Type : MKS service Service Name: SECURITIES_TM84_GET_STRIP_DETAILS
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM84_GET_STRIP_DETAILS)
	public SP getStripDetails(SP spIn) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String uyeKodu      = spIn.getAsString(PARAM_KEY_UYE);
			String hesapNo      = spIn.getAsString(PARAM_KEY_HESAP);
			String mic          = spIn.getAsString(PARAM_KEY_MIC);
			String stripUstIsin = spIn.getAsString(PARAM_KEY_ISIN);
			String ekTanim      = spIn.getAsString(PARAM_KEY_EKTANIM);
			String subAccOid    = getSerbSubAccOid();

			if (uyeKodu.equals("")) {
				spout.put(PARAM_KEY_ROW_COUNT, 0);
				return spout;
			}
			
			String mbrOid = SecuritiesUtil.getMember("", uyeKodu).getAsString(PARAM_KEY_MBR_OID);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select im2, ost from DIBSDesc dd, IsinsMic im, IsinsMic im2, OSTDesc ost ");
			queryBuilder.append(" where dd.stripIsinOid is not null ");
			queryBuilder.append("   and ost.stripUstIsinOid = dd.stripIsinOid ");
			queryBuilder.append("   and dd.ostDescOid = ost.objid ");
			queryBuilder.append("   and ost.kiymetNevi in ('ANP','KPN') ");
			queryBuilder.append("   and dd.isinOid = im2.isin.objid ");
			queryBuilder.append("   and dd.stripIsinOid = im.isin.objid ");
			queryBuilder.append("   and im.isin.isin = :dibsIsin ");
			queryBuilder.append("   and im.isin.vadesi >trunc(:bugun) ");
			queryBuilder.append("   and im.mic.mic = :mic");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter("bugun", new MKKDateTime().getDateTime());
			query.setParameter("dibsIsin", stripUstIsin);
			query.setParameter("mic", mic);

			List<Object[]> dibsList = query.list();

			for (int i = 0; i < dibsList.size(); i++) {
				Object[] objs = dibsList.get(i);

				IsinsMic im = (IsinsMic) objs[0];
				OSTDesc ost = (OSTDesc)  objs[1];

				//  aim.mbrAccNo, sad.addDefCode, blnc.balance, blnc.isinMicOid, im.mic.mic, im.isin.isin
				List<Object[]> balanceList = getBalances(hesapNo, mbrOid, im.getObjid(), subAccOid);

				// bakiye yok ise bakiye 0 goster
				if (balanceList.isEmpty()) {
					spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_UYE    , uyeKodu);
					spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_HESAP  , hesapNo);
					spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_MIC    , im.getMic().getMic());
					spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN   , im.getIsin().getIsin());
					spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_EKTANIM, ekTanim);
					spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_BAKIYE , new BigDecimal(0).toString());
					spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_KIYMET_NEVI, kiymetNeviKodunuAciklamayaCevir(ost.getKiymetNevi()));
					continue;
				}

				for (int j = 0; j < balanceList.size(); j++) {
					Object[] row = balanceList.get(j);
					spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_UYE     , uyeKodu);
					spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_HESAP   , row[0].toString());
					spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_EKTANIM , row[1].toString());
					spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_BAKIYE  , row[2].toString());
					spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_MIC     , row[4].toString());
					spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN    , row[5].toString());
					spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_KIYMET_NEVI, kiymetNeviKodunuAciklamayaCevir(ost.getKiymetNevi()));
				}
			}

			spout.put(PARAM_KEY_ROW_COUNT, dibsList.size());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	private static String kiymetNeviKodunuAciklamayaCevir(String kiymetNevi) {
		switch (kiymetNevi) {
		case "KPN":
			return "KUPON";
		case "ANP":
			return "ANAPARA";
		case "TUM":
			return "TÜM";
		default:
			break;
		}

		return kiymetNevi;
	}
	
	/**
	 * 
	 * @param accountNo
	 * @param mbrOid
	 * @param isinMicOid
	 * @param subAccOid
	 * @return aim.mbrAccNo, sad.addDefCode, blnc.balance, blnc.isinMicOid, im.mic.mic, im.isin.isin
	 * @throws KSPException
	 */
	private static List<Object[]> getBalances(String accountNo, String mbrOid, String isinMicOid, String subAccOid) throws KSPException {
		return getBalances(accountNo, mbrOid, Arrays.asList(isinMicOid), subAccOid, false);
	}

	/**
	 * 
	 * @param accountNo
	 * @param mbrOid
	 * @param isinMicOidList
	 * @param subAccOid
	 * @param isOrdered
	 * @return aim.mbrAccNo, sad.addDefCode, blnc.balance, blnc.isinMicOid, im.mic.mic, im.isin.isin
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static List<Object[]> getBalances(String accountNo, String mbrOid, List<String> isinMicOidList, String subAccOid, boolean isOrdered) throws KSPException {
		try {
			if(isinMicOidList.isEmpty())
				return Collections.emptyList();	
				
			StringBuilder balanceQueryBuilder = new StringBuilder();
			balanceQueryBuilder.append("select aim.mbrAccNo, sad.addDefCode, blnc.balance, blnc.isinMicOid, im.mic.mic, im.isin.isin ");
			balanceQueryBuilder.append("  from Balance blnc, AccsInMbr aim, SecAdditionalDef sad, IsinsMic im ");
			balanceQueryBuilder.append(" where blnc.isLast        = 'E' 					     ");
			balanceQueryBuilder.append("   and blnc.mbrIdOid      = :mbrOid 					 ");
			balanceQueryBuilder.append("   and blnc.addDefCodeOid = sad.objid 					 ");
			balanceQueryBuilder.append("   and blnc.isinMicOid   in (:isinMicOidList)			 ");
			balanceQueryBuilder.append("   and blnc.subAccountOid = :subAccOid 					 ");
			balanceQueryBuilder.append("   and blnc.mbrIdOid      = aim.memberByMbrIdOid.objid 	 ");
			balanceQueryBuilder.append("   and blnc.accountOid    = aim.account.objid 			 ");
			balanceQueryBuilder.append("   and blnc.isinMicOid    = im.objid 			         ");
			if(StringUtils.isNotEmpty(accountNo))
				balanceQueryBuilder.append(" and aim.mbrAccNo = :accountNo ");
			
			if(isOrdered)
				balanceQueryBuilder.append(" order by aim.mbrAccNo ");
			
			Query<Object[]> balanceQuery = HibernateUtil.getSession().createQuery(balanceQueryBuilder.toString());
			if(StringUtils.isNotEmpty(accountNo))
				balanceQuery.setParameter("accountNo", accountNo);
			
			balanceQuery.setParameter("mbrOid"     , mbrOid);
			balanceQuery.setParameter("subAccOid"  , subAccOid);
			balanceQuery.setParameterList("isinMicOidList" , isinMicOidList);

			return balanceQuery.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return Collections.emptyList();
		
	}
	
	@SuppressWarnings("unchecked")
	private static List<String> getIsinsMicOidListForAnpKpn(String stripIsinOid) throws KSPException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select im.objid from IsinsMic im, DIBSDesc dd, OSTDesc ost ");
			queryBuilder.append(" where dd.stripIsinOid = :stripIsinOid  			  ");
			queryBuilder.append("   and dd.ostDescOid = ost.objid 					  ");
			queryBuilder.append("   and ost.kiymetNevi in ('ANP', 'KPN') 			  ");
			queryBuilder.append("   and dd.isinOid = im.isin.objid 					  ");
			queryBuilder.append("   and im.isin.vadesi > trunc(:today)				  ");
			
			Query<String> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			query.setParameter("today"       , new MKKDateTime().getDateTime());
			query.setParameter("stripIsinOid", stripIsinOid);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return Collections.emptyList();
	}
	
	private static List<String> getRawData(String accountNo, String micCode, String isinCode, String addDefCode, String balance) {
		List<String> rawData = new ArrayList<>();
		rawData.add(accountNo);		// hesapno
		rawData.add(micCode);		// mic
		rawData.add(isinCode);		// isin
		rawData.add(addDefCode);	// ektanim
		rawData.add(balance);		// balance
		
		return rawData;
	}
	
	private static String getSerbSubAccOid() throws KSPException {
		SP sptmp = new SP();
		sptmp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		sptmp.put("subAccCode", "SERB");
		return ServiceExecuter.execute(sptmp).getAsString("subAccOid");
	}
}