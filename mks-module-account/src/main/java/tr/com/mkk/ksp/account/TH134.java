package tr.com.mkk.ksp.account;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.InvLogFieldMapping;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.QualifyInvs;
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
import tr.com.mkk.ksp.core.model.InvLogFieldMappingModel;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.Account)
public class TH134 implements KSPConstants,
        ErrorConstants {

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_QUALIFY_INVS_APPROVE_CANCEL <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=19890942<br>
	 * <b>Input: </b>STATUS_CODE,MBR_ID <br>
	 * <b>Output:</b> -LIST_QUALIFY_INVS(OBJID,MBR_ID,ACC_TYPE,MBR_ACC_NO,INV_REG_NO,INV_TITLE)
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_QUALIFY_INVS_APPROVE_CANCEL)
	public SP getQualifyInvsForApproveCancel(SP in) throws KSPException {

		Session session = null;

		SP out = new SP();
		try {
			session = HibernateUtil.getSession();

			String statusCode = in.getAsString("STATUS_CODE");
			String mbrId = in.getAsString("MBR_ID");
			String mbrAccNo = "";
			String accType = "";
			AccsInMbr aim = null;
			
			SP mbrSp = new SP();
			mbrSp.put("MEMBER_ID", mbrId);
			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrSp = ServiceExecuter.execute(mbrSp);
			String mbrIdOid = mbrSp.getAsString("MBR_OID");
			
			StringBuilder sql = new StringBuilder();
			sql.append(" select  qi ");
			sql.append("  from QualifyInvs qi ");
			sql.append(" where qi.statusCode=:statusCodes");
			sql.append(" and (qi.member.mbrId=:mbrId");
			sql.append(" or qi.deleteMbrIdOid = :mbrIdOid ) ");

			Query<QualifyInvs> query = session.createQuery(sql.toString());
			query.setParameter("statusCodes", statusCode);
			query.setParameter("mbrId", mbrId);
			query.setParameter("mbrIdOid", mbrIdOid);
			
			List<QualifyInvs> qualifyInvsList = query.list();
			
			int i = 0;
			for (QualifyInvs qualifyInvs : qualifyInvsList) {
				Investor investor = qualifyInvs.getInvestor();
				
				if(qualifyInvs.getAccount() != null) {
					accType = qualifyInvs.getAccount().getAccType();
					aim = qualifyInvs.getAccount().getAccsInMbrs();
				}
				
				if (statusCode.equals("GR")) {
					mbrAccNo = mbrAccNoByStatusCodeGr(qualifyInvs.getDeleteCsdAccOid(), aim, qualifyInvs.getMember());
				} else if (statusCode.equals("SG")) {
					if (aim != null && StringUtils.isEmpty(qualifyInvs.getDeleteCsdAccOid()) && aim.getMemberByMbrIdOid() == qualifyInvs.getMember()) {
						mbrAccNo = aim.getMbrAccNo();
					} else if (mbrIdOid.equals(qualifyInvs.getDeleteMbrIdOid()) && StringUtils.isNotEmpty(qualifyInvs.getDeleteCsdAccOid())) {
						mbrAccNo = qualifyInvs.getDeleteCsdAccOid();
					} else {
						continue;
					}
				}
				
				out.put("LIST_QUALIFY_INVS", i, "OBJID", qualifyInvs.getObjid());
				out.put("LIST_QUALIFY_INVS", i, "MBR_ID", qualifyInvs.getMember().getMbrId());
				out.put("LIST_QUALIFY_INVS", i, "QUALIFICATION_STAT", qualifyInvs.getQualificationStat());
				out.put("LIST_QUALIFY_INVS", i, "REG_NO", Integer.toString(investor.getRegistryNo()));
				out.put("LIST_QUALIFY_INVS", i, "INV_OID", qualifyInvs.getInvestor().getObjid());
				out.put("LIST_QUALIFY_INVS", i, "MBR_ACC_NO", mbrAccNo);
				out.put("LIST_QUALIFY_INVS", i, "ACC_TYPE", accType);

				if (investor.getTitle() != null)
					out.put("LIST_QUALIFY_INVS", i, "INV_TITLE", qualifyInvs.getInvestor().getTitle());
				else
					out.put("LIST_QUALIFY_INVS", i, "INV_TITLE", investor.getFirstName() + " " + investor.getLastName());
				
				if(StringUtils.isNotEmpty(qualifyInvs.getDeleteMbrIdOid())) {
					out.put("LIST_QUALIFY_INVS", i, "MBR_ID", mbrId);
				}
				i++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return out;
	}
	
	private static String mbrAccNoByStatusCodeGr(String deleteCsdAccOid, AccsInMbr aim, Member member) {
		if (StringUtils.isNotEmpty(deleteCsdAccOid)) {
			return deleteCsdAccOid;
		} else if (aim != null && aim.getMemberByMbrIdOid() == member) {
			return aim.getMbrAccNo();
		}
		return "";
	}
	/**
	 * <b>Servis adi: </b>ACCOUNT_UPDATE_QUALIFY_INVS <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_QUALIFY_INVS)
	public SP updateQualifyInvsEntry(SP in) throws KSPException {

		Session session = null;
		SP out = new SP();
		SP inv = new SP();
		try {
			session = HibernateUtil.getSession();
			String statusCode = in.getAsString("STATUS_CODE");
			String msgIdOid = in.getAsString("MESSAGE_OID");
			String memberId = in.existsAndNotBlank("MEMBER_ID") ? in.getAsString("MEMBER_ID") : "";

			Query<QualifyInvs> query = null;

			for (int j = 0; j < in.getSize("TABLE"); j++) {

				if (in.get("TABLE", j, "SELECT").toBoolean()) {
					SP invSP = InvestorUtil.getInvestorByRegNo(
					        new SP().put("CRI_REG_NO", in.existsKey("REG_NO") ? in.getAsString("REG_NO").toString() : in.get("TABLE", j, "REG_NO").toString()).put("INV_STAT", KSPConstants.HEPSI));

					inv.put("INV_OID", invSP.getAsString("INV_OID").toString());
					inv.put("MEMBER_ID", memberId);
					inv.put("STATUS_CODE", in.getAsString("STATUS_CODE_SEARCH").toString());
					inv.setServiceName(MksServiceEnum.ACCOUNT_GET_QUALIFY_INVS);
					SP outSP = ServiceExecuter.execute(inv);

					if (outSP.isEmpty())
						throw new KSPException(TM735_errorCode, "");
						

					QualifyInvs qualifyInv = session.get(QualifyInvs.class, outSP.getAsString("TABLE", 0, "OBJID"));
					qualifyInv.setStatusCode(statusCode);
					String qualificationStat = qualifyInv.getQualificationStat();
					String invQualificationStat = qualifyInv.getInvestor().getQualificationStat();
					
					if (qualificationStat.equals(invQualificationStat)) {
						throw new KSPException(TM759_errorCode, "İgili kayıt için güncellenmek istenen durum onaylanmıştır. Tekrar onaylama işlemi yapılamaz.");
					}

					if (statusCode.equals(QUALIFY_INVS_GIRIS_ONAY))
						qualifyInv.setApproveMsgId(msgIdOid);
					else if (statusCode.equals(QUALIFY_INVS_SILME_ONAY)) {
						qualifyInv.setDeleteApproveMsgId(msgIdOid);
						query = session.createQuery("select qi from QualifyInvs qi where qi.investor.registryNo=:registryNo and qi.statusCode='ON'");
						query.setParameter("registryNo", qualifyInv.getInvestor().getRegistryNo());
						List<QualifyInvs> listQi = query.list();
						for (int l = 0; l < listQi.size(); l++) {
							qualifyInv = (QualifyInvs) listQi.get(l);
							qualifyInv.setDeleteApproveMsgId(msgIdOid);
							qualifyInv.setStatusCode(statusCode);
						}

					}

					if (null != qualifyInv.getInvestor().getQualificationStat()
					        && !(qualifyInv.getInvestor().getQualificationStat().equalsIgnoreCase(qualificationStat))) {
						createLogs(in, qualifyInv);
						Investor investor = session.get(Investor.class, qualifyInv.getInvestor().getObjid());
						investor.setQualificationStat(qualificationStat);
						session.save(investor);
					}

					session.save(qualifyInv);

					if (StringUtils.isEmpty(memberId))
						memberId = in.get("TABLE", j, "MBR_ID").toString();
					query = session.createQuery(
					        "select distinct aim.memberByMbrIdOid.mbrId  from AccountIdentity ai, AccsInMbr aim where ai.investor.objid = :investorOid and aim.account=ai.account and aim.memberByMbrIdOid.mbrId != :mbrId ");
					query.setParameter("investorOid", qualifyInv.getInvestor().getObjid());
					query.setParameter("mbrId", memberId);

					List list = query.list();
					SP notifSP = new SP();
					notifSP.putAll(in);
					notifSP.put("QUALIFICATION_STAT", qualificationStat);
					for (int l = 0; l < list.size(); l++) {
						notifSP.put("MEMBER_ID", list.get(l).toString());
						notifSP.put("REG_NO", qualifyInv.getInvestor().getRegistryNo());
						makeNotification(notifSP, AccountConstants.PURPOSE_NOTIFY_CHANGE_OF_QUALIFICATION_STAT);
					}
				}
			}
			session.flush();

			if (statusCode.equals(QUALIFY_INVS_GIRIS_ONAY))
				makeNotification(in, AccountConstants.PURPOSE_ACCEPT_QUALIFY_INVS);
			else if (statusCode.equals(QUALIFY_INVS_SILME_ONAY))
				makeNotification(in, AccountConstants.PURPOSE_ACCEPT_NEW_DELETE_QUALIFY_INVS);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return out;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_CANCEL_QUALIFY_INVS <br>
	 * <b>Amac: </b>Nitelikli yatırımcı-hesap bilgileri listesinde ilgili kaydın durum kodu IP = İPTAL olarak güncellenir. <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>MESSAGE_OID,TABLE <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_QUALIFY_INVS)
	public SP cancelQualifyInvsEntry(SP in) throws KSPException {

		Session session = null;
		SP out = new SP();
		try {
			session = HibernateUtil.getSession();
			String msgIdOid = in.getAsString("MESSAGE_OID");

			for (int j = 0; j < in.getSize("TABLE"); j++) {

				if (in.get("TABLE", j, "SELECT").toBoolean()) {
					QualifyInvs qualifyInv = session.get(QualifyInvs.class, in.getAsString("TABLE", j, "OBJID"));
					qualifyInv.setStatusCode(QUALIFY_INVS_IPTAL);
					qualifyInv.setApproveMsgId(msgIdOid);

					session.save(qualifyInv);
				}
			}
			session.flush();
			makeNotification(in, AccountConstants.PURPOSE_CANCEL_JOINT_DECL_ENTRY);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return out;
	}

	public static void createLogs(SP in, QualifyInvs qualifyInv) throws KSPException {
		String qualificationStat = in.getAsString("QUALIFICATION_STAT");
		String userCode = in.get("SENDER").toString();
		String msgIdOid = in.getAsString("MESSAGE_OID");

		try {
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", userCode);
			SP spMbrUser = ServiceExecuter.execute(spService);
			String mbrUserOid = spMbrUser.getAsString("USER_OID");
			Investor investor = qualifyInv.getInvestor();

			InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_QUALIFICATION_STAT);
			AccountUtil.createInvLog(msgIdOid, mbrUserOid, mbrUserOid,
			        investor, null, updatedFieldRegNo, investor
			                .getQualificationStat(),
			        qualificationStat, AccountUtil
			                .getInvLogOperation(AccountConstants.INV_LOG_OP_TH134));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

	}

	private static void makeNotification(SP in, String purpose) throws KSPException {
		// Notification
		in.put("ERROR_CODE", _0000_errorCode);
		in.put("TYPE", KSPConstants.HESAP);
		in.put("PURPOSE", purpose);
		in.remove("MSG_FUNCTION_OID");
		in.put("ORDER_INDEX", "1");
		in.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		ServiceExecuter.execute(in);
	}
}