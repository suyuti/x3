package tr.com.mkk.ksp.distress;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.internal.DistressUtil;
import tr.com.mkk.ksp.distress.orm.DistressBalance;
import tr.com.mkk.ksp.distress.orm.DistressInfoRelation;
import tr.com.mkk.ksp.distress.orm.DistressInformation;
import tr.com.mkk.ksp.distress.orm.DistressList;
import tr.com.mkk.ksp.distress.orm.DistressTransactions;

@Component(name = MksComponent.Distress)
public class HC14 {

	/**
	 * MKK_HC14_PROCESS_HACIZ_BAKIYE_DAGITIM
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC14_PROCESS_HACIZ_BAKIYE_DAGITIM)
	public SP processHacizBakiyeDagitim(SP spin) throws KSPException {
		Session session = null;
		Iterator it = null;
		SP tempSp = null;

		try {
			session = HibernateUtil.getSession();
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Silme
			 **/
			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", spin.getAsString("SENDER"));
			privilage.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
			privilage.put("MSG_TYPE", spin.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", spin.getAsString("PURPOSE"));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti silme yetkisi olmalıdır.");
			}

			String distListOid = spin.getAsString("MKK_HC_DIST_LIST_OID");
			String isin = spin.getAsString("MKK_HC_ISIN");
			String mic = spin.getAsString("MKK_HC_MIC");
			String ekTanim = spin.getAsString("MKK_HC_EK_TANIM");
			String bakiye = spin.getAsString("MKK_HC_BAKIYE");

			SP isinmic = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC)
					.put("ISIN", isin)
					.put("MIC", mic));
			if (!isinmic.existsKey("ISIN_MIC_OID"))
				throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { mic, isin });

			SP adddef = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF)
					.put("ADD_DEF_CODE", ekTanim));

			DistressList distressList = DistressUtil._getDefinedDistressList(distListOid);
			if (distressList != null) {
				tempSp = new SP()
						.put("MKK_HC_LIST_OID", distressList.getObjid())
						.put("MKK_HC_ISIN_MIC_OID", isinmic.getAsString("ISIN_MIC_OID"))
						.put("MKK_HC_SEC_ADD_DEF_OID", adddef.getAsString("ADD_DEF_OID"));

				DistressBalance disBalance = DistressUtil.findDistBalanceExist(tempSp);

				String fromMbrOid = "", fromAccOid = "", fromSubAccOid = "";
				if (distressList.getPlListOid() != null) {
					SP plSp = ServiceExecuter.execute(new SP()
							.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID)
							.put("PL_LIST_OID", distressList.getPlListOid()));
					fromMbrOid = plSp.getAsString("SENDER_MEMBER");
					fromAccOid = plSp.getAsString("SENDER_ACCOUNT");
				}
				else {
					fromMbrOid = distressList.getFromMbrIdOid();
					fromAccOid = distressList.getFromCsdAccIdOid();
				}
				SP subAccSp = DistressUtil.getSubAccount(new SP()
						.put("subAccCode", KSPConstants.HACZ));
				fromSubAccOid = subAccSp.getAsString("subAccOid");
				// Update edilecek kayıt, birbirini ezme durumunu engellemek
				// için kilitlenir.
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disBalance);
					session.refresh(disBalance);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				disBalance.setAmount(disBalance.getAmount().subtract(new BigDecimal(bakiye)));
				session.update(disBalance);
				session.flush();

				for (int k = 0; k < spin.getSize("DAGITIM"); k++) {
					String objidList = spin.getAsString("DAGITIM", k, "OBJID_LIST");
					String amount = spin.getAsString("DAGITIM", k, "AMOUNT");

					String[] objids = objidList.split(";");
					List infoList = new ArrayList();
					for (int m = 0; m < objids.length; m++) {
						infoList.add(objids[m]);
					}
					BigDecimal relatedRefNo = DistressUtil.findRelatedRefNoByDistInfoObjidList(infoList);
					DistressList relatedDistList = null;
					if (relatedRefNo != null) {
						relatedDistList = DistressUtil.findRelatedDistList(relatedRefNo, distressList);
						if (relatedDistList == null) {
							relatedDistList = new DistressList();
							relatedDistList.setFromCsdAccIdOid(fromAccOid);
							relatedDistList.setFromMbrIdOid(fromMbrOid);
							relatedDistList.setFromSubAccIdOid(fromSubAccOid);
							if (distressList.getPlListOid() != null)
								relatedDistList.setPlListOid(distressList.getPlListOid());
							relatedDistList.setInvRegNoOid(distressList.getInvRegNoOid());
							relatedDistList.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							relatedDistList.setUserCreated(spin.getAsString("SENDER"));
							relatedDistList.setReferenceNo(relatedRefNo);
							relatedDistList.setRelatedDlOid(distressList.getObjid());
							session.save(relatedDistList);
						}
					}
					else {
						BigDecimal newRef = new BigDecimal(DistressUtil.getRefNo("SEQ_DIST_INFO_RELS"));
						int refCount = infoList.size();
						for (int m = 0; m < infoList.size(); m++) {
							DistressInformation distInfo = DistressUtil._getDefinedDistressInformation(infoList.get(m).toString());
							DistressInfoRelation dir = new DistressInfoRelation();
							dir.setDistInfo(distInfo);
							dir.setRelatedRefNo(new BigDecimal(refCount));
							dir.setReferenceNo(newRef);
							dir.setBalanceStat("A");
							dir.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							session.save(dir);
						}

						relatedDistList = new DistressList();
						relatedDistList.setFromCsdAccIdOid(fromAccOid);
						relatedDistList.setFromMbrIdOid(fromMbrOid);
						relatedDistList.setFromSubAccIdOid(fromSubAccOid);
						if (distressList.getPlListOid() != null)
							relatedDistList.setPlListOid(distressList.getPlListOid());
						relatedDistList.setInvRegNoOid(distressList.getInvRegNoOid());
						relatedDistList.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						relatedDistList.setUserCreated(spin.getAsString("SENDER"));
						relatedDistList.setReferenceNo(newRef);
						relatedDistList.setRelatedDlOid(distressList.getObjid());
						session.save(relatedDistList);
					}
					session.flush();
					DistressBalance relatedDisBalance = DistressUtil.findDistBalanceExist(new SP()
							.put("MKK_HC_LIST_OID", relatedDistList.getObjid())
							.put("MKK_HC_ISIN_MIC_OID", isinmic.getAsString("ISIN_MIC_OID"))
							.put("MKK_HC_SEC_ADD_DEF_OID", adddef.getAsString("ADD_DEF_OID")));
					if (relatedDisBalance != null) {
						// Update edilecek kayıt, birbirini ezme durumunu
						// engellemek için kilitlenir.
						try {
							session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedDisBalance);
							session.refresh(relatedDisBalance);
						}
						catch (HibernateException e) {
							throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
						}

						relatedDisBalance.setAmount(relatedDisBalance.getAmount().add(new BigDecimal(amount)));
						session.update(relatedDisBalance);
					}
					else {
						relatedDisBalance = new DistressBalance();
						relatedDisBalance.setAmount(new BigDecimal(amount));
						relatedDisBalance.setDistListOid(relatedDistList.getObjid());
						relatedDisBalance.setIsinsMicOid(isinmic.getAsString("ISIN_MIC_OID"));
						relatedDisBalance.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						relatedDisBalance.setSecAddDefOid(adddef.getAsString("ADD_DEF_OID"));
						relatedDisBalance.setUserCreated(spin.getAsString("SENDER"));

						session.save(relatedDisBalance);
					}
					session.flush();

					if (infoList.size() > 1) {
						DistressInformation distInfo = DistressUtil._getDefinedDistressInformation(objids[0]);
						for (int p = 1; p < objids.length; p++) {
							DistressInformation tempDistInfo = DistressUtil._getDefinedDistressInformation(objids[p]);
							if (tempDistInfo.getNoticeDate().after(distInfo.getNoticeDate()))
								distInfo = tempDistInfo;
						}

						DistressTransactions distressTransactions = new DistressTransactions();
						distressTransactions.setOpType("G");
						distressTransactions.setIsinMicOid(isinmic.getAsString("ISIN_MIC_OID"));
						distressTransactions.setSecAddDefOid(adddef.getAsString("ADD_DEF_OID"));
						distressTransactions.setOpStat("ON");
						distressTransactions.setAmount(new BigDecimal(amount));
						distressTransactions.setExecAmount(new BigDecimal(amount));
						distressTransactions.setRelatedRefOid(distInfo.getObjid());
						distressTransactions.setDistListOid(relatedDistList.getObjid());
						distressTransactions.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						distressTransactions.setTransDate(new MKKDateTime().getDateTime());
						distressTransactions.setTransReason("İŞTİRAK DAĞITIM");

						SP rtTemp = ServiceExecuter.execute(new SP()
								.setServiceName(MksServiceEnum.SECURITIES_GET_SECURITY_DISTRESS_PRICE)
								.put("ISIN_MIC_OID", isinmic.getAsString("ISIN_MIC_OID")));
						if (rtTemp.existsKey("SECPRICE_ORIGINAL_DATE")) {
							distressTransactions.setExchPriceDate(rtTemp.getAsString("SECPRICE_ORIGINAL_DATE"));
							distressTransactions.setTrlAmount(new BigDecimal(amount).multiply(new BigDecimal(rtTemp.getAsString("SECURITY_PRICE"))));
						}

						session.save(distressTransactions);
						session.flush();
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}
}