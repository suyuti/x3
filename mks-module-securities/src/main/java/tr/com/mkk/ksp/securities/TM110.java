package tr.com.mkk.ksp.securities;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.IsinParamMappingUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.VotingRightEntries;

@Component(name = MksComponent.Securities)
public class TM110 {
	/**
	 * <b>Servis adi: </b>TM110_GET_SECNOMVALUE_ENTERY_LIST
	 * 
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TM110_GET_SECNOMVALUE_ENTERY_LIST)
	public SP getSecNomValueEnteryList(SP spIn) throws KSPException {

		SP spOut = new SP();
		Session session = null;
		Query<?> query = null;
		try {

			session = HibernateUtil.getSession();

			if (spIn.getAsString("PROCESS_TYPE").equals("LIST")) {

				query = session
						.createQuery("select vt.objid, vt.isin, vt.votingRightValue from VotingRightEntries vt, Member mbr where vt.opStat=:opstat " +
								"and mbr.objid = vt.mbrIdOid and mbr.mbrId =:mbrId");
				query.setParameter("opstat", spIn.getAsString("OP_STAT"));
				query.setParameter("mbrId", spIn.getAsString("MEMBER_ID"));

				List list = query.list();

				Object[] row = null;

				for (int i = 0; i < list.size(); i++) {
					row = (Object[]) list.get(i);

					BigDecimal capital = SecuritiesUtil._getIsin(row[1].toString(), "").getCapital();
					BigDecimal votingRightValue = new BigDecimal(row[2].toString());
					spOut.put("TABLE", i, "OBJID", row[0].toString());
					spOut.put("TABLE", i, "ISIN", row[1].toString());
					spOut.put("TABLE", i, "CAPITAL", capital);
					spOut.put("TABLE", i, "VOTING_RIGHT_VALUE", votingRightValue);
					spOut.put("TABLE", i, "PAY_ADET", capital.divide(votingRightValue, 3, BigDecimal.ROUND_HALF_EVEN));
				}
			}
			else {
				query = session.createQuery("select vt.objid, vt.isin, vt.votingRightValue from VotingRightEntries vt where vt.objid =:objid ");
				query.setParameter("objid", spIn.getAsString("OBJID"));

				List list = query.list();

				Object[] row = null;

				if (list.size() > 0) {
					row = (Object[]) list.get(0);

					Isin isin = SecuritiesUtil._getIsin(row[1].toString(), "");
					BigDecimal capital = isin.getCapital();
					BigDecimal votingRightValueOld = isin.getVotingRightValue();
					BigDecimal votingRightValue = new BigDecimal(row[2].toString());
					spOut.put("TABLE", 0, "ISIN", row[1].toString());
					spOut.put("TABLE", 0, "CAPITAL", capital);
					spOut.put("TABLE", 0, "VOTING_RIGHT_VALUE", votingRightValue);
					spOut.put("TABLE", 0, "PAY_ADET", capital.divide(votingRightValue, 3, BigDecimal.ROUND_HALF_EVEN));
					spOut.put("TABLE", 1, "ISIN", row[1].toString());
					spOut.put("TABLE", 1, "CAPITAL", capital);
					spOut.put("TABLE", 1, "VOTING_RIGHT_VALUE", votingRightValueOld);
					spOut.put("TABLE", 1, "PAY_ADET", capital.divide(votingRightValueOld, 3, BigDecimal.ROUND_HALF_EVEN));
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>TM110_SECNOMVALUE_OPERATION_APPROVE
	 * 
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TM110_SECNOMVALUE_OPERATION_APPROVE)
	public SP secNomValueOperationApprove(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();

		try {

			session = HibernateUtil.getSession();

			/**
			 * MY04 Yetki kontrolü yapılır
			 */
			SP privNewTrans = new SP();

			privNewTrans.put("USER_CODE", spIn.getAsString("SENDER"));
			privNewTrans.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			privNewTrans.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privNewTrans.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));

			privNewTrans = SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privNewTrans);

			if (!privNewTrans.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}

			Query<?> query = session.createQuery("select vt from VotingRightEntries vt where vt.isin=:isin and vt.opStat=:opstat ");

			query.setParameter("isin", spIn.getAsString("ISIN"));
			query.setParameter("opstat", spIn.getAsString("OP_STAT")); // GR veya
																	// GN
																	// olabilir.

			if (spIn.getAsString("OP_STAT").equals(SecuritiesConstants.STAT_GIRIS)) {
				if (query.list().isEmpty())
					throw new KSPException(ErrorConstants.TM003_errorCode,
							"Giriş onayı/iptali yapılacak kaydın GR durumunda bekleyen kaydı bulunmalıdır.");
			}
			else if (spIn.getAsString("OP_STAT").equals(SecuritiesConstants.STAT_GUNCELLEME)) {
				if (query.list().isEmpty())
					throw new KSPException(ErrorConstants.TM004_errorCode,
							"Güncelleme onayı/iptali yapılacak kaydın GN durumunda bekleyen kaydı bulunmalıdır.");
			}

			VotingRightEntries vte = session.get(VotingRightEntries.class, spIn.getAsString("OBJID"));

			if (spIn.getAsString("PROCESS_TYPE").equals(SecuritiesConstants.PROCESS_TYPE_APPROVE)) {
				if (spIn.getAsString("OP_STAT").equals(SecuritiesConstants.STAT_GIRIS)) {
					vte.setOpStat(SecuritiesConstants.STAT_ONAY);
				}
				else {
					vte.setOpStat(SecuritiesConstants.STAT_GUNCELLEME_ONAY);
				}
			}
			else {
				if (spIn.getAsString("OP_STAT").equals(SecuritiesConstants.STAT_GIRIS)) {
					vte.setOpStat(SecuritiesConstants.STAT_IPTAL);
				}
				else {
					vte.setOpStat(SecuritiesConstants.STAT_GUNCELLEME_IPTAL);
				}
			}

			vte.setAppMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			session.save(vte);
			session.flush();

			if (spIn.getAsString("PROCESS_TYPE").equals(SecuritiesConstants.PROCESS_TYPE_APPROVE)) {

				Isin isin = SecuritiesUtil._getIsin(spIn.getAsString("ISIN"), "");
				BigDecimal nominalRatioOldValue = isin.getVotingRightValue();
				isin.setVotingRightValue(spIn.get("VOTING_RIGHT_VALUE").toBigDecimal());
				session.update(isin);
				session.flush();

				SP tempSP = new SP();
				tempSP.put("ISIN_MIC_OID", isin.getIsinsMics().getObjid());
				tempSP.put("MSG_ID_OID", spIn.getAsString("MESSAGE_OID"));
				tempSP.put("LOG_FIELD_NAME", IsinParamMappingUtil.FIELD_VOTING_RIGHT_VALUE);
				tempSP.put("OLD_VALUE", nominalRatioOldValue == null ? null : nominalRatioOldValue.setScale(3, RoundingMode.HALF_UP));
				tempSP.put("NEW_VALUE", isin.getVotingRightValue() == null ? null : isin.getVotingRightValue().setScale(3, RoundingMode.HALF_UP));
				tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
				ServiceExecuter.execute(tempSP);
			}

			SecuritiesUtil.call_NOTIFICATIONInNewTx(spIn, "1", ErrorConstants._0000_errorCode, "");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

}