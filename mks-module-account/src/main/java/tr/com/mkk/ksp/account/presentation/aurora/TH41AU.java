/*
 * Created on 25.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.model.CityModel;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author fseyhan
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH41AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * SERVICE : MKK_TH41_GET_UPDATED_INVESTORS
	 * 
	 * @param inBag
	 * @return oBag (Investors in table)
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH41_GET_UPDATED_INVESTORS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH41_GET_UPDATED_INVESTORS)
 public static CSBag getInvestors(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String mbrId = inBag.get("MEMBER_ID").toString();
			String accNo = inBag.get("ACC_NO").toString();
			String registryNo = inBag.get("REGISTRY_NO").toString();
			String opType = inBag.get("OP_TYPE").toString();

			Member member = AccountUtil.getMember(mbrId);

			if (null == member && StringUtils.isNotEmpty(mbrId))
				throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { mbrId });

			if (StringUtils.isEmpty(mbrId) && StringUtils.isEmpty(registryNo))
				throw new KSPException(ErrorConstants.TM717_errorCode, "Üye veya sicil bilgisi girilmelidir.");

			String sqlStr = "select ai.investor,ai.partnerPct,ai.matchDate, aim.mbrAccNo, iu.mbrIdOid.mbrId " +
					"from AccountIdentity as ai, InvestorUpdate as iu, AccsInMbr as aim ,Message m, MsgFunction mf " +
					"where ai.investor.objid=iu.regNoOid.objid " +
					"and ai.account.objid = aim.account.objid " +
					"and ai.member.objid = iu.mbrIdOid.objid " +
					"and iu.msgIdOid = m.objid " +
					"and m.msgFunctionOid = mf.objid " +
					"and iu.statusCode =:statusCode ";

			if (!"".equals(mbrId)) {
				sqlStr += "and ai.member.mbrId =:mbrId ";
				sqlStr += "and aim.memberByMbrIdOid.objid =:mbrIdOid ";
			}
			if (!"".equals(accNo))
				sqlStr += "and aim.mbrAccNo=:accNo ";
			if (!"".equals(registryNo))
				sqlStr += "and ai.investor.registryNo=:registryNo ";

			if (opType.equalsIgnoreCase(AccountConstants.PURPOSE_UPDATE_INVESTOR_MERNIS_VKN)) {
				sqlStr += "and mf.msgFunction =:msgFunction ";
			}
			else {
				sqlStr += "and (mf.msgFunction =:msgFunction or mf.msgFunction =:msgFunction2) ";
			}
			sqlStr += "order by ai.investor.registryNo desc ";

			Query<?> query = session.createQuery(sqlStr);

			if (opType.equalsIgnoreCase(AccountConstants.PURPOSE_UPDATE_INVESTOR_MERNIS_VKN)) {
				query.setParameter("msgFunction", opType);
			}
			else {
				query.setParameter("msgFunction", AccountConstants.PURPOSE_UPDATE_INVESTOR);
				query.setParameter("msgFunction2", AccountConstants.PURPOSE_UPDATE_INVESTOR_CONFIRM);
			}

			query.setParameter("statusCode", KSPConstants.DEGISIKLIK_GIRIS);

			if (!"".equals(mbrId)) {
				query.setParameter("mbrId", mbrId);
				query.setParameter("mbrIdOid", member.getObjid());
			}
			if (!"".equals(accNo))
				query.setParameter("accNo", accNo);
			if (!"".equals(registryNo))
				query.setParameter("registryNo", Integer.parseInt(registryNo));

			List invList = query.list();

			int i = 0;
			int index = 0;
			String tempInvOid = "";
			while (index < invList.size()) {
				Object[] row = (Object[]) invList.get(index);
				Investor investor = (Investor) row[0];
				BigDecimal partnerPct = new BigDecimal(row[1].toString());
				Date matchDate = (Date) row[2];
				if (!tempInvOid.equals(investor.getObjid())) {
					oBag.put("TABLE", i, "OID", investor.getObjid());
					oBag.put("TABLE", i, "DOGUM_TARIHI", investor.getBirthDate());
					oBag.put("TABLE", i, "DOGUM_YERI", investor.getBirthPlace());
					oBag.put("TABLE", i, "ULKE", investor.getCountry() != null ? investor.getCountry().getCountryCode() : "");
					oBag.put("TABLE", i, "BABA_ADI", investor.getFatherName());
					oBag.put("TABLE", i, "ADI", investor.getFirstName());
					oBag.put("TABLE", i, "UYRUK", investor.getForeignFlg());
					oBag.put("TABLE", i, "CINSIYETI", investor.getGender());
					oBag.put("TABLE", i, "KIMLIK_TIPI", investor.getGercekTuzel());
					oBag.put("TABLE", i, "TC_KIMLIK_NO", investor.getMernis() != null ? investor.getMernis().toString() : "");
					oBag.put("TABLE", i, "KIMLIK_SERI", investor.getIdSerial());
					oBag.put("TABLE", i, "KIMLIK_SERI_NO", investor.getIdSerialNo());
					oBag.put("TABLE", i, "SOYADI", investor.getLastName());
					oBag.put("TABLE", i, "ANNE_ADI", investor.getMotherName());
					oBag.put("TABLE", i, "MKK_SICIL_NO", investor.getRegistryNo());
					oBag.put("TABLE", i, "SEKTOR", investor.getSector() != null ? investor.getSector().getSectorCode() : "");
					oBag.put("TABLE", i, "ALT_SEKTOR", investor.getSubSector() != null ? investor.getSubSector().getSubSectorCode() + "" : "");
					oBag.put("TABLE", i, "SEKTOR_DESC", investor.getSector() != null ? investor.getSector().getSectorDesc() : "");
					oBag.put("TABLE", i, "ALT_SEKTOR_DESC", investor.getSubSector() != null ? investor.getSubSector().getSubSectorDesc() + "" : "");
					oBag.put("TABLE", i, "SWIFT_KODU", investor.getLei());
					oBag.put("TABLE", i, "VERGI_KIMLIK_NO", investor.getTaxNo());
					oBag.put("TABLE", i, "VERGI_DAIRESI", investor.getTaxDept());
					oBag.put("TABLE", i, "MUKELLEF_TURU", investor.getTaxpayerType());
					oBag.put("TABLE", i, "UNVANI", investor.getTitle());
					oBag.put("TABLE", i, "ORTAKLIK_ORANI", partnerPct.toString());
					oBag.put("TABLE", i, "HESAP_NO", row[3].toString());
					oBag.put("TABLE", i, "UYE_KODU", row[4].toString());
					oBag.put("TABLE", i, "MK_FLAG", StringUtils.equals(investor.getMkFlag(), "1"));

					if (!(investor.getNufKayitIl() == 0)) {
						oBag.put("TABLE", i, "IL", new CityModel().findByCityCode(Integer.toString(investor.getNufKayitIl())).getCityDesc());
					}
					else
						oBag.put("TABLE", i, "IL", "");

					oBag.put("TABLE", i, "ILCE", investor.getNufKayitIlce());
					oBag.put("TABLE", i, "CILT", investor.getVolumeNo());
					oBag.put("TABLE", i, "AILE_SIRA_NO", investor.getFamilyRowNo());
					oBag.put("TABLE", i, "SIRA_NO", investor.getRowNo());

					if (matchDate != null) {
						oBag.put("TABLE", i, "MATCH_DATE", MKKDateTimeUtil.formatAsDateTimeSlash(matchDate));
					}
					i++;
					tempInvOid = investor.getObjid();
				}
				index++;
				HibernateUtil.evict(investor);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return oBag;
	}

}// end class
