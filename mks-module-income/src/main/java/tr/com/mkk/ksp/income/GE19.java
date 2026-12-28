package tr.com.mkk.ksp.income;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeConstants;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeDef;
import tr.com.mkk.ksp.income.orm.IncomeExemptAcc;
import tr.com.mkk.ksp.income.orm.IncomeExemptAccEntry;
import tr.com.mkk.ksp.income.orm.IncomeExemptInv;
import tr.com.mkk.ksp.income.orm.IncomeExemptInvEntry;

@Component(name = MksComponent.Income)
public class GE19 {

	@MksService(serviceName = MksServiceEnum.INCOME_BAGISIK_SICIL_LIST)
	public SP processBagSicilList(SP spin) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String sicilNo = spin.getAsString("SICIL_NO");

			StringBuilder strBuf = new StringBuilder();
			strBuf.append(" select aim.memberByMbrIdOid.mbrId, aim.mbrAccNo, aid.investor.objid, aim.account.objid " +
					" from AccsInMbr aim, AccountIdentity aid " +
					" where aid.account.objid = aim.account.objid " +
					" and aid.member = aim.memberByMbrIdOid " +
					" and aid.investor.registryNo = :sicilNo ");

			Query<?> query = session.createQuery(strBuf.toString());
			query.setParameter("sicilNo", Integer.parseInt(sicilNo));

			List resultList = query.list();
			for (int i = 0; i < resultList.size(); i++) {
				Object[] bagList = (Object[]) resultList.get(i);
				spOut.put("UYE_HESAP_TABLE", i, "UYE_KODU", bagList[0].toString());
				spOut.put("UYE_HESAP_TABLE", i, "HESAP_NO", bagList[1].toString());
				spOut.put("UYE_HESAP_TABLE", i, "REG_NO_OID", bagList[2].toString());
				spOut.put("UYE_HESAP_TABLE", i, "CSD_ACC_ID_OID", bagList[3].toString());
			}
			spOut.put("START_DATE", (new MKKDateTime(true)).toString());
		}
		catch (KSPException kspe) {
			ExceptionHandler.throwException(kspe);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.INCOME_BAGISIK_SICIL_HESAP_LIST)
	public SP processBagSicilveHesapList(SP spin) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String sicilNo = spin.getAsString("SICIL_NO");
			String gelirKodu = spin.getAsString("GELIR_KODU");

			StringBuilder strBuf = new StringBuilder();
			strBuf.append(" select idef.incomeDesc, aim.memberByMbrIdOid.mbrId, aim.mbrAccNo, inexac.objid " +
					" from AccsInMbr aim, AccountIdentity aid, IncomeDef idef, IncomeExemptAcc inexac " +
					" where aid.account.objid = aim.account.objid " +
					" and aid.member = aim.memberByMbrIdOid " +
					" and inexac.incCodeOid = idef.objid " +
					" and inexac.csdAccIdOid = aim.account.objid " +
					" and aid.investor.registryNo = :sicilNo ");
			if (!StringUtils.equals(gelirKodu, "0"))
				strBuf.append("and idef.objid = :gelirKodu ");

			Query<?> query = session.createQuery(strBuf.toString());
			query.setParameter("sicilNo", Integer.parseInt(sicilNo));
			if (!StringUtils.equals(gelirKodu, "0"))
				query.setParameter("gelirKodu", gelirKodu);

			List resultList = query.list();
			for (int i = 0; i < resultList.size(); i++) {
				Object[] bagList = (Object[]) resultList.get(i);
				spOut.put("GELIR_UYE_HESAP_TABLE", i, "GELIR_KODU", bagList[0].toString());
				spOut.put("GELIR_UYE_HESAP_TABLE", i, "UYE_KODU", bagList[1].toString());
				spOut.put("GELIR_UYE_HESAP_TABLE", i, "HESAP_NO", bagList[2].toString());
				spOut.put("GELIR_UYE_HESAP_TABLE", i, "INEXAC_OBJID", bagList[3].toString());
			}

			// GELİRDEN BAĞIŞIK SİCİLLER
			StringBuilder strBufSicil = new StringBuilder();
			strBufSicil.append(" select idef.incomeDesc, inv.registryNo, " +
					" inexinv.entryDate, inexinv.cancelDate, inexinv.objid " +
					" from IncomeDef idef, IncomeExemptInv inexinv, Investor inv " +
					" where inv.objid = inexinv.registryNoOid " +
					" and inexinv.incCodeOid = idef.objid " +
					" and inv.registryNo = :sicilNo ");
			if (!StringUtils.equals(gelirKodu, "0"))
				strBufSicil.append(" and idef.objid = :gelirKodu ");

			Query<?> querySicil = session.createQuery(strBufSicil.toString());
			querySicil.setParameter("sicilNo", Integer.parseInt(sicilNo));
			if (!StringUtils.equals(gelirKodu, "0"))
				querySicil.setParameter("gelirKodu", gelirKodu);

			List resultListSicil = querySicil.list();
			for (int i = 0; i < resultListSicil.size(); i++) {
				Object[] bagList = (Object[]) resultListSicil.get(i);
				spOut.put("GELIR_SICIL_TABLE", i, "GELIR_KODU", bagList[0].toString());
				spOut.put("GELIR_SICIL_TABLE", i, "SICIL_NO", bagList[1].toString());
				spOut.put("GELIR_SICIL_TABLE", i, "START_DATE",
						null != bagList[2] ? MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseOracleDateTimeFormattedString(bagList[2].toString())) : "");
				spOut.put("GELIR_SICIL_TABLE", i, "END_DATE", null != bagList[3] ? MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseOracleDateTimeFormattedString(bagList[3].toString())) : "");
				spOut.put("GELIR_SICIL_TABLE", i, "INEXINV_OBJID", bagList[4].toString());
			}

		}
		catch (KSPException kspe) {
			ExceptionHandler.throwException(kspe);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.INCOME_BAGISIK_SICIL_HESAP_EKLE)
	public SP processBagSicilveHesapEkle(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			String gelirKoduOid = spin.getAsString("GELIR_KODU");
			String sicilNo = spin.getAsString("SICIL_NO");
			String uyeKodu = spin.getAsString("UYE_KODU");
			String hesapNo = spin.getAsString("HESAP_NO");
			String startDate = spin.getAsString("START_DATE");
			String endDate = spin.getAsString("END_DATE");
			String regNoOid = spin.getAsString("REG_NO_OID");
			String csdAccIdOid = spin.getAsString("CSD_ACC_ID_OID");

			if (StringUtils.isEmpty(startDate))
				startDate = (new MKKDateTime(true)).toString();

			session = HibernateUtil.getSession();

			StringBuilder strIdef = new StringBuilder();
			strIdef.append("select idef.objid " +
					" from IncomeDef idef" +
					" where idef.objid = :gelirKoduOid ");
			Query<?> queryIdef = session.createQuery(strIdef.toString());
			queryIdef.setParameter("gelirKoduOid", gelirKoduOid);
			List listIdef = queryIdef.list();
			Iterator iterIdef = listIdef.iterator();
			if (!iterIdef.hasNext()) {
				throw new KSPException(ErrorConstants.GE006_errorCode, "Gelir kodu daha önceden tanımlanmış olmalıdır.");
			}

			if (IncomeUtil.isAccExemptEntryExist(csdAccIdOid, gelirKoduOid, IncomeConstants.OP_STAT_GR) == true)
				throw new KSPException(ErrorConstants.GE070_errorCode, "GE070");

			StringBuilder strBuf = new StringBuilder();
			strBuf.append("select inexinv.objid  " +
					" from IncomeExemptInvEntry inexinv, Investor inv " +
					" where inv.objid = inexinv.registryNoOid " +
					" and inexinv.incomeDef.objid =:gelirKodu " +
					" and inv.registryNo = :sicilNo and inexinv.opStat = :giris");

			Query<?> query = session.createQuery(strBuf.toString());
			query.setParameter("sicilNo", Integer.parseInt(sicilNo));
			query.setParameter("gelirKodu", gelirKoduOid);
			query.setParameter("giris", KSPConstants.ORDER_STATUE_ENTER);

			List resultList = query.list();
			if (resultList.size() == 0) {
				IncomeExemptInvEntry inExInvEntry = new IncomeExemptInvEntry();
				inExInvEntry.setRegistryNoOid(regNoOid);
				inExInvEntry.setIncomeDef((IncomeDef) session.get(IncomeDef.class, gelirKoduOid));
				if (!StringUtils.isEmpty(endDate))
					inExInvEntry.setCancelDate(MKKDateTimeUtil.parseMKKDateFormattedString(endDate));
				inExInvEntry.setEntryDate(MKKDateTimeUtil.parseMKKDateFormattedString(startDate));
				inExInvEntry.setEntryMsgIdOid(spin.getAsString("MESSAGE_OID"));
				inExInvEntry.setOpStat(IncomeConstants.OP_STAT_GR);
				session.save(inExInvEntry);
				session.flush();
			}
			StringBuilder strBufHes = new StringBuilder();
			strBufHes.append(" select inexac.objid " +
					" from AccsInMbr aim, AccountIdentity aid, IncomeDef idef, IncomeExemptAcc inexac " +
					" where aid.account.objid = aim.account.objid " +
					" and aid.member.objid = aim.memberByMbrIdOid.objid " +
					" and inexac.incCodeOid = idef.objid " +
					" and inexac.csdAccIdOid = aim.account.objid " +
					" and aid.investor.registryNo = :sicilNo " +
					" and idef.objid = :gelirKodu " +
					" and aim.mbrAccNo = :accNo " +
					" and aim.memberByMbrIdOid.mbrId = :mbrId ");

			Query<?> queryHes = session.createQuery(strBufHes.toString());
			queryHes.setParameter("accNo", hesapNo);
			queryHes.setParameter("mbrId", uyeKodu);
			queryHes.setParameter("sicilNo", Integer.parseInt(sicilNo));
			queryHes.setParameter("gelirKodu", gelirKoduOid);

			List resultListHes = queryHes.list();
			if (resultListHes.size() == 0) {
				IncomeExemptAccEntry inExAcc = new IncomeExemptAccEntry();
				inExAcc.setCsdAccIdOid(csdAccIdOid);
				inExAcc.setIncomeDef((IncomeDef) session.get(IncomeDef.class, gelirKoduOid));
				inExAcc.setOpStat(IncomeConstants.OP_STAT_GR);
				inExAcc.setEntryMsgIdOid(spin.getAsString("MESSAGE_OID"));
				session.save(inExAcc);
				session.flush();
			}
			else {
				throw new KSPException(ErrorConstants.GE042_errorCode,
						"“Gelir Kodu”+ “Üye Kodu” + “Gelirden Bağışık Hesap No”  sistemde GELİRDEN BAĞIŞIK HESAPLAR listesinde tanımlı olmamalıdır.");
			}
			
			IncomeUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");

		}
		catch (KSPException kspe) {
			ExceptionHandler.throwException(kspe);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.INCOME_BAGISIK_SICIL_HESAP_SIL)
	public SP processBagSicilveHesapSil(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			String from = spin.getAsString("FROM");

			session = HibernateUtil.getSession();
			if (StringUtils.equals(from, "UYE_HESAP")) {
				String inExAccObjid = spin.getAsString("INEXAC_OBJID");
				IncomeExemptAcc inExAccObject = session.get(IncomeExemptAcc.class, inExAccObjid);
				if (null != inExAccObject) {
					if (IncomeUtil.isAccExemptEntryExist(inExAccObject.getCsdAccIdOid(), inExAccObject.getIncCodeOid(),
							IncomeConstants.OP_STAT_SG) == true)
						throw new KSPException(ErrorConstants.GE070_errorCode, "GE070");

					IncomeExemptAccEntry entry = new IncomeExemptAccEntry();
					entry.setOpStat(IncomeConstants.OP_STAT_SG);
					entry.setEntryMsgIdOid(spin.getAsString("MESSAGE_OID"));
					entry.setIncExemptAccOid(inExAccObject.getObjid());
					entry.setCsdAccIdOid(inExAccObject.getCsdAccIdOid());
					entry.setIncomeDef((IncomeDef) session.get(IncomeDef.class, inExAccObject.getIncCodeOid()));
					
					EntityUtil.saveOrUpdateEntity(entry);
					
					session.flush();
				}
			}
			else if (StringUtils.equals(from, "SICIL")) {
				String inExInvObjid = spin.getAsString("INEXINV_OBJID");
				String sicilNo = spin.getAsString("SICIL_NO");
				String gelirKoduOid = spin.getAsString("GELIR_KODU");
				IncomeExemptInv iei = session.get(IncomeExemptInv.class, inExInvObjid);
				if (iei != null) {
					if (IncomeUtil.isAccExemptEntryExist(iei.getRegistryNoOid(), iei.getIncCodeOid(), IncomeConstants.OP_STAT_SG) == true)
						throw new KSPException(ErrorConstants.GE070_errorCode, "GE070");

					IncomeExemptInvEntry entry = new IncomeExemptInvEntry();
					entry.setOpStat(IncomeConstants.OP_STAT_SG);
					entry.setEntryMsgIdOid(spin.getAsString("MESSAGE_OID"));
					entry.setIncExemptInvOid(iei.getObjid());
					entry.setRegistryNoOid(iei.getRegistryNoOid());
					entry.setCancelDate(iei.getCancelDate());
					entry.setEntryDate(iei.getEntryDate());
					entry.setIncomeDef((IncomeDef) session.get(IncomeDef.class, iei.getIncCodeOid()));
					
					EntityUtil.saveOrUpdateEntity(entry);
					
					session.flush();
				}

				StringBuilder strBuf = new StringBuilder();
				strBuf.append(" select inexac " +
						" from AccsInMbr aim, AccountIdentity aid, IncomeDef idef, IncomeExemptAcc inexac " +
						" where aid.account.objid = aim.account.objid " +
						" and aid.member = aim.memberByMbrIdOid " +
						" and inexac.incCodeOid = idef.objid " +
						" and inexac.csdAccIdOid = aim.account.objid " +
						" and aid.investor.registryNo = :sicilNo " +
						" and idef.objid = :gelirKodu ");

				Query<?> query = session.createQuery(strBuf.toString());
				query.setParameter("sicilNo", Integer.parseInt(sicilNo));
				query.setParameter("gelirKodu", gelirKoduOid);

				List resultList = query.list();
				for (int i = 0; i < resultList.size(); i++) {
					IncomeExemptAcc iea = (IncomeExemptAcc) resultList.get(i);
					IncomeExemptAccEntry entry = new IncomeExemptAccEntry();
					entry.setOpStat(IncomeConstants.OP_STAT_SG);
					entry.setEntryMsgIdOid(spin.getAsString("MESSAGE_OID"));
					entry.setIncExemptAccOid(iea.getObjid());
					entry.setCsdAccIdOid(iea.getCsdAccIdOid());
					entry.setIncomeDef((IncomeDef) session.get(IncomeDef.class, iea.getIncCodeOid()));
					
					EntityUtil.saveOrUpdateEntity(entry);
					
					session.flush();
				}
			}
			IncomeUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
		}
		catch (KSPException kspe) {
			ExceptionHandler.throwException(kspe);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}
}