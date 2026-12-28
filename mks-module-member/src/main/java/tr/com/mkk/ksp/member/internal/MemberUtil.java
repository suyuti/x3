package tr.com.mkk.ksp.member.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_CLASS_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ALO_MKK_KODU;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BANK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BRANCH_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DVP_CAPABLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_EFT_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_EMKT_BRANCH_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_IVR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ENTRY_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_STATUS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MEMBER_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MEMBER_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MEMBER_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MEMBER_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MERSIS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MIC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_NEW_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_NOT_EQUAL_MBR;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OLD_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RCV_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REFERENCE_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RELATION_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SDR_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SECTOR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATUS_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_SECTOR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TEST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_CODE;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountClass;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.CiPool;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ReasonCode;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.member.orm.Bank;
import tr.com.mkk.ksp.member.orm.BankBranch;
import tr.com.mkk.ksp.member.orm.FinanceCode;
import tr.com.mkk.ksp.member.orm.MbrAuthContacts;
import tr.com.mkk.ksp.member.orm.MbrBicCode;
import tr.com.mkk.ksp.member.orm.MbrBicCodeEntry;
import tr.com.mkk.ksp.member.orm.MbrIPAdresses;
import tr.com.mkk.ksp.member.orm.MbrIssueClass;
import tr.com.mkk.ksp.member.orm.MbrMicDef;
import tr.com.mkk.ksp.member.orm.MbrNote;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.MemberClass;
import tr.com.mkk.ksp.member.orm.MemberEntry;
import tr.com.mkk.ksp.member.orm.MemberStatus;
import tr.com.mkk.ksp.member.orm.MemberType;
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;
import tr.com.mkk.ksp.member.orm.UpdatedMbrCode;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * Üye bilgileri ile ilgili yardımcı fonksiyonları içerir.
 * 
 * @author memek
 *
 */
@Component(name = MksComponent.Member)
public class MemberUtil implements KSPConstants, ErrorConstants {
	
	private static final String U001_ERROR_DESC = "Üye tanımlı olmalıdır";
	private static final String U027_ERROR_DESC = "Üyenin türü ihraccı olmalıdır.";
	private static final String U074_ERROR_DESC = "Şube kodu bilgisi, Üye listesinde başka bir üye için tanımlanmış olmamalıdır.";
	
	// ---------------------------------------------------------------------------------------------------------------------------------------------------------- 
	// ---------------------------------------------------------------------- MKS SERVICES ----------------------------------------------------------------------
	// ----------------------------------------------------------------------------------------------------------------------------------------------------------
	/**
	 * ACCOUNT_VALIDATE_MEMBER input : (MBR_OID veya MEMBER_ID) ve (USER_TYPE,MSG_TYPE,MSG_FUNCTION,SEND_OR_RECEIVE,MIC_CODE) output : MBR_OID,MBR_ID Üye kontrol işlemleri
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_VALIDATE_MEMBER)
	public SP validateMember(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String userType    = spIn.getAsString(PARAM_KEY_USER_TYPE);
			String msgType     = spIn.getAsString(PARAM_KEY_MSG_TYPE);
			String msgFunc     = spIn.getAsString(PARAM_KEY_MSG_FUNCTION);
			String sendRcvFlag = spIn.getAsString(PARAM_KEY_SEND_OR_RECEIVE);
			String mbrOid      = spIn.getAsStringNotFound(PARAM_KEY_MBR_OID);
			String mbrId       = spIn.getAsStringNotFound(PARAM_KEY_MEMBER_ID);
			String mbrOpStat   = "";
			String mbrTypeCode = "";
			String mbrClassCode= "";
			Member member = null;
			// OR44.1.
			if (StringUtils.isEmpty(mbrOid) && StringUtils.isEmpty(mbrId)) {
				if (sendRcvFlag.equals(SENDER)) {
					throw new KSPException(U001_errorCode, U001_ERROR_DESC);
				}
				else if (sendRcvFlag.equals(RECEIVER)) {
					throw new KSPException(U052_errorCode, U001_ERROR_DESC);
				}
			}

			if (StringUtils.isNotEmpty(mbrOid))
				member = getMember("", mbrOid, "", "", "", "", "");
			else
				member = getMember(mbrId);

			if (null != member) {
				mbrOid = member.getObjid();
				mbrId = member.getMbrId();
				mbrOpStat = member.getMbrOpStat();
				mbrTypeCode = member.getMemberType().getMbrTypeCode();
				mbrClassCode = member.getMemberClass().getMbrClassCode();
			}
			else {
				if (sendRcvFlag.equals(SENDER)) {
					throw new KSPException(U001_errorCode, U001_ERROR_DESC);
				}
				else if (sendRcvFlag.equals(RECEIVER)) {
					throw new KSPException(U052_errorCode, U001_ERROR_DESC);
				}
			}

			if (!(msgType.equals(HAK_KULLANIM) || msgType.equals(YATIRIMCI_BLOKAJ) || userType.equals(MKK_KULLANICISI))) {
				if (msgType.equals(HACIZ_ISLEMLERI) && mbrOpStat.equals(GECICI_ISLEM_YAPAMAZ)) {
					if (sendRcvFlag.equals(SENDER)) {
						throw new KSPException(U006_errorCode, "");
					}
					else if (sendRcvFlag.equals(RECEIVER)) {
						throw new KSPException(U053_errorCode, "");
					}

				}
				else if (!msgType.equals(HACIZ_ISLEMLERI)) {
					if (mbrOpStat.equals(IFLAS) || mbrOpStat.equals(TASFIYE)) {
						if (sendRcvFlag.equals(SENDER)) {
							throw new KSPException(U062_errorCode, "");
						}
						else if (sendRcvFlag.equals(RECEIVER)) {
							throw new KSPException(U063_errorCode, "");
						}
					}
					else {

						if ((msgType.equals(ALIM_SATIM) || msgType.equals(VIP_ALIM_SATIM)) && mbrOpStat.equals(SPK_ISLEM_YASAGI)) {
							if (sendRcvFlag.equals(SENDER)) {
								throw new KSPException(U064_errorCode, "");
							}
							else if (sendRcvFlag.equals(RECEIVER)) {
								throw new KSPException(U065_errorCode, "");
							}
						}
						else if (mbrOpStat.equals(GECICI_ISLEM_YAPAMAZ)) {
							if (sendRcvFlag.equals(SENDER)) {
								throw new KSPException(U006_errorCode, "");
							}
							else if (sendRcvFlag.equals(RECEIVER)) {
								throw new KSPException(U053_errorCode, "");
							}
						}
					}
				}
			}
			// OR44.4.
			if (msgType.equals(GENEL_KURUL)) {
				// OR44.4.a.
				if (msgFunc.equals(PURPOSE_INSERT_GK_INFO)) {
					if (!mbrClassCode.equals(IHRACCI)) {
						throw new KSPException(U027_errorCode, U027_ERROR_DESC);
					}
				}
				else {
					if (!mbrClassCode.equals(ARACI_KURULUS) && !mbrClassCode.equals(IHRACCI) && !mbrClassCode.equals(DIGER)) {
						throw new KSPException(U057_errorCode, "Üyenin türü aracı kuruluş, ihraccı ya da diğer olmalıdır.");
					}
				}
			}
			else if (msgType.equals(ILK_HALKA_ARZ)) {
				if (msgFunc.equals(PURPOSE_NEW_PON) || msgFunc.equals(PURPOSE_NEW_PON_TRANSFER)
				        || msgFunc.equals(PURPOSE_NEW_POOL_TO_UNKNOWN_TRANSFER)) {
					// OR44.4.b.
					if (sendRcvFlag.equals(SENDER) && !mbrClassCode.equals(IHRACCI)) {
						throw new KSPException(U027_errorCode, U027_ERROR_DESC);
					}
				}
			}
			else if (msgType.equals(HAK_KULLANIM)) {
				// OR44.4.c.
				if (!(mbrClassCode.equals(ARACI_KURULUS) || mbrTypeCode.equals(TAKAS) || mbrClassCode.equals(IHRACCI))) {
					throw new KSPException(U058_errorCode, "Üyenin türü aracı kuruluş, Takasbank ya da ihraccı olmalıdır.");
				}
			}
			else if (msgType.equals(YATIRIM_FONU)) {
				// OR44.4.d. >> YTM Check (MKS3-754)
				if (!(msgFunc.equals(PURPOSE_BATCH_MF) && mbrId.equals(YTM_MEMBER_CODE)) 
						&& !(mbrClassCode.equals(ARACI_KURULUS) || mbrTypeCode.equals(TAKAS) || mbrClassCode.equals(IHRACCI))) {
					throw new KSPException(U002_errorCode, "Üyenin türü aracı kuruluş ya da ihraccı olmalıdır.");
				}
			}
			else if (msgType.equals(BILINMEYEN_PAYLAR)) {
				// OR44.4.f.
				if (!mbrClassCode.equals(ARACI_KURULUS) && !mbrClassCode.equals(IHRACCI) && !mbrTypeCode.equals(TAKAS)) {
					throw new KSPException(U058_errorCode, "Üyenin türü yatırım kuruluşu ,ihraccı ya da takasbank olmalıdır.");
				}
			}
			else if (msgType.equals(KIYMET_TANIMLAMA)) {
				// OR44.4.g.
				if (!(KSPConstants.PORTFOY_SAKLAYICI_POPUP.equals(msgFunc)) && !(KSPConstants.TM_134_CSV.equals(msgFunc))
				        && !(KSPConstants.PURPOSE_TM50_TRANSFORM_CSV.equals(msgFunc)))
					if (sendRcvFlag.equals(SENDER) && !(mbrClassCode.equals(IHRACCI) || mbrClassCode.equals(MBR_CLASS_EKK))) {
						throw new KSPException(U027_errorCode, U027_ERROR_DESC);
					}
			}

			else if (!msgType.equals(YETKI) && !msgType.equals(KIYMET_TRANSFER)) {
				// OR44.4.h.
				if (!(mbrClassCode.equals(ARACI_KURULUS) || mbrClassCode.equals(IHRACCI) || mbrClassCode.equals(DIGER) || mbrClassCode.equals(MBR_CLASS_EKK))) {
					if (sendRcvFlag.equals(SENDER))
						throw new KSPException(U057_errorCode, "");
					else if (sendRcvFlag.equals(RECEIVER))
						throw new KSPException(U055_errorCode, "");
				}
			}

			if (msgType.equals(ALIM_SATIM) || msgType.equals(HISSE_TERCIHLI_REPO) || msgType.equals(TEMERRUT)) {
				if (!(mbrTypeCode.equals(ARACI_KURUM) || mbrTypeCode.equals(TAKAS) || mbrTypeCode.equals(BANKA))) {
					throw new KSPException(U101_errorCode, "Üyenin Tipi = Aracı Kurum, Banka veya Takasbank olmalıdır.");
				}
			}

			spOut.put(PARAM_KEY_MBR_OID       , mbrOid);
			spOut.put(PARAM_KEY_MBR_ID        , mbrId);
			spOut.put(PARAM_KEY_MBR_OP_STAT   , mbrOpStat);
			spOut.put(PARAM_KEY_MBR_TYPE_CODE , mbrTypeCode);
			spOut.put(PARAM_KEY_MBR_CLASS_CODE, mbrClassCode);
			HibernateUtil.evict(member);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * <b>Servis adi: </b>GET_MEMBERS_FOR_WEB_SITE <br>
	 * <b>Amac: </b> Kurumsal Sitede üyeler listesini göstermek için veri döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-spout - ISSUER_LIST, MEMBER_LIST
	 * 
	 * @return spout çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.GET_MEMBERS_FOR_WEB_SITE)
	public static final SP getMembersForWebSite(SP spin) throws KSPException {

		SP spout = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			StringBuilder sqlBuff = new StringBuilder();
			sqlBuff.append("   SELECT mbr_id,                                                    ");
			sqlBuff.append("          title,                                                     ");
			sqlBuff.append("          cnt.country_desc,                                          ");
			sqlBuff.append("          mbr.ALO_MKK_CODE                                          ");
			sqlBuff.append("     FROM members mbr,                                               ");
			sqlBuff.append("          member_classes c,                                          ");
			sqlBuff.append("          mbr_issue_class mc,                                        ");
			sqlBuff.append("          countries cnt,                                             ");
			sqlBuff.append("          member_types mt,                                           ");
			sqlBuff.append("          member_statuses ms                                         ");
			sqlBuff.append("    WHERE mbr.record_status = 'A'                                    ");
			sqlBuff.append("          AND mc.record_status = 'A'                                 ");
			sqlBuff.append("          AND cnt.record_status = 'A'                                ");
			sqlBuff.append("          AND mt.record_status = 'A'                                 ");
			sqlBuff.append("          AND ms.record_status = 'A'                                 ");
			sqlBuff.append("          AND mc.mbr_id_oid = mbr.objid                              ");
			sqlBuff.append("          AND c.objid = mbr.mbr_class_code_oid                       ");
			sqlBuff.append("          AND mbr.mbr_type_code_oid = mt.objid                       ");
			sqlBuff.append("          AND mbr.country_code_oid = cnt.objid                       ");
			sqlBuff.append("          AND mbr.mbr_status_code_oid = ms.objid                     ");
			sqlBuff.append("          AND ms.mbr_status_code IN ('21', '23', '24')               ");
			sqlBuff.append("          AND mbr.mbr_id NOT LIKE '%TEST%'                           ");
			sqlBuff.append("          AND mbr.title NOT LIKE '%TEST%'                            ");
			sqlBuff.append("          AND mt.mbr_type_code <> 'OP'                               ");
			sqlBuff.append(" ORDER BY c.mbr_class_desc, mbr_type_desc                            ");

			pstmt = conn.prepareStatement(sqlBuff.toString());
			result = pstmt.executeQuery();

			int index = 0;
			while (result.next()) {
				spout.put(PARAM_KEY_MEMBER_LIST, index, PARAM_KEY_CODE        , result.getString(1));
				spout.put(PARAM_KEY_MEMBER_LIST, index, PARAM_KEY_TITLE       , result.getString(2));
				spout.put(PARAM_KEY_MEMBER_LIST, index, PARAM_KEY_COUNTRY     , result.getString(3));
				spout.put(PARAM_KEY_MEMBER_LIST, index, PARAM_KEY_ALO_MKK_CODE, result.getString(4));
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.closeAll(conn, pstmt, result);
		}
		
		return spout;
	}

	/**
	 * ACCOUNT_GET_MEMBER input : OID input : OID , MBR_TYPE_CODE input : MEMBER_ID input : MEMBER_ID MBR_TYPE_CODE input : MBR_TYPE_CODE input : ACC_OID output : MBR_OID, MBR_ID, MBR_OP_STAT,
	 * MBR_TYPE_CODE,MBR_CLASS_CODE,MBR_TITLE
	 * 
	 * @param spBag
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_MEMBER, isCacheable = true, cacheParamKey = PARAM_KEY_MEMBER_ID)
	public SP getMember(SP spBag) throws KSPException {
		SP spOut = new SP();
		try {
			String mbrOid      = spBag.getAsStringNotFound(PARAM_KEY_OID);
			String mbrId       = spBag.getAsStringNotFound(PARAM_KEY_MEMBER_ID);
			String mbrTypeCode = spBag.getAsStringNotFound(PARAM_KEY_MBR_TYPE_CODE);
			String accOid      = spBag.getAsStringNotFound(PARAM_KEY_ACC_OID);
			
			Session session = HibernateUtil.getSession();
			
			Query<Member> query = null;
			if (StringUtils.isNotEmpty(mbrOid) && StringUtils.isEmpty(mbrTypeCode)) { // sadece  mbrOid
				query = session.createQuery("select mbr from Member as mbr where mbr.objid = :mbrOid");
				query.setParameter(QUERY_PARAM_MBR_OID, mbrOid);
			}
			else if (StringUtils.isNotEmpty(mbrOid) && StringUtils.isNotEmpty(mbrTypeCode)) {// mbrOid  ve  mbrTypeCode
				query = session.createQuery("select mbr from Member as mbr where mbr.objid = :mbrOid and mbr.memberType.mbrTypeCode = :mbrTypeCode");
				query.setParameter(QUERY_PARAM_MBR_OID, mbrOid);
				query.setParameter(QUERY_PARAM_MBR_TYPE_CODE, mbrTypeCode);
			}
			else if (StringUtils.isNotEmpty(mbrId)) {// mbrId veya mbrTypeCode
				query = session.createQuery("select mbr from Member as mbr where mbr.mbrId = :mbrId and mbr.memberType.mbrTypeCode like :mbrTypeCode");
				query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
				query.setParameter(QUERY_PARAM_MBR_TYPE_CODE, mbrTypeCode + "%");
			}
			else if (StringUtils.isNotEmpty(mbrTypeCode)) {// sadece mbrTypeCode
				query = session.createQuery("select mbr from Member as mbr where mbr.memberType.mbrTypeCode = :mbrTypeCode");
				query.setParameter(QUERY_PARAM_MBR_TYPE_CODE, mbrTypeCode);
			}
			else if (StringUtils.isNotEmpty(accOid)) {// sadece accOid
				query = session.createQuery("select aim.memberByMbrIdOid from AccsInMbr aim where aim.account.objid = :accOid");
				query.setParameter(QUERY_PARAM_ACC_OID, accOid);
			}

			if (query != null) {
				query.setReadOnly(true);
				List<Member> list = query.list();
				
				if (!list.isEmpty()) {
					
					Member member = list.get(0);
					
					spOut.put(PARAM_KEY_MBR_OID, member.getObjid());// ÜYE OID
					spOut.put(PARAM_KEY_MBR_ID, member.getMbrId());// ÜYE ID
					spOut.put(PARAM_KEY_MBR_OP_STAT, member.getMbrOpStat());// ÜYE İŞLEM DURUMU
					spOut.put(PARAM_KEY_MBR_TITLE, member.getTitle());// ÜYE TITLE
					spOut.put(PARAM_KEY_MBR_YAB_SAK_HIZ, member.getYabanciSaklamaHizmeti());// YABANCI SAKLAMA HIZMETI
					spOut.put(PARAM_KEY_MBR_DVP_CAPABLE, member.getDvpCapable());// ÜYE DVP CAPABLE
					spOut.put(PARAM_KEY_MBR_TYPE_CODE, member.getMemberType().getMbrTypeCode());// ÜYE TİPİ
					spOut.put(PARAM_KEY_MBR_CLASS_CODE, member.getMemberClass().getMbrClassCode());// ÜYE SINIFI
					spOut.put(PARAM_KEY_MBR_FOREIGN_FLAG, member.getForeignFlg());// UYRUK
					spOut.put(PARAM_KEY_MBR_SECTOR_CODE_OID, member.getSector().getObjid());// SEKTÖR KODU
					spOut.put(PARAM_KEY_MBR_SUB_SECTOR_CODE_OID, member.getSubSector().getObjid());// ALT SEKTÖR KODU
					spOut.put(PARAM_KEY_MBR_TRADE_REG_OFFICE, member.getTrdRegOffice());// TICARET SICIL MEMURLUGU
					spOut.put(PARAM_KEY_MBR_TRADE_REG_DATE, member.getTrdRegDate());// TICARET SICIL TARIHI
					spOut.put(PARAM_KEY_MBR_TRADE_REG_NO, member.getTrdRegNo());// TICARET SICIL NO
					spOut.put(PARAM_KEY_MBR_TAX_OFFICE, member.getTaxoffice());// VERGI DAIRESI
					spOut.put(PARAM_KEY_MBR_TAX_NO, member.getTaxNo());// VERGI NO
					spOut.put(PARAM_KEY_MBR_TYPE_DESC, member.getMemberType().getMbrTypeDesc());// ÜYE TİPİ AÇIKLAMASI
					spOut.put(PARAM_KEY_EMKT_BANK_CODE_OID, null != member.getEmktBank() ? member.getEmktBank().getObjid() : "");// EMKT BANKA KODU OID
					spOut.put(PARAM_KEY_BANK_BRANCH_CODE_OID, null != member.getMkkBankBrach() ? member.getMkkBankBrach().getObjid() : "");// ŞUBE KODU OID
					spOut.put(PARAM_KEY_MBR_ALO_MKK_CODE, member.getAloMkkKodu());// ALO MKK KODU
					spOut.put(PARAM_KEY_MBR_PORT_MAN_AUTH, null != member.getPortMngCustCustdAuth() ? member.getPortMngCustCustdAuth() : "");// Portföy Yönetim yetkisi
					spOut.put(PARAM_KEY_MBR_IVR_CODE, member.getIvrCode());// IVR KODU
					spOut.put(PARAM_KEY_MBR_OST_VERSION, member.getOstVersion());// OST_VERSION
					spOut.put(PARAM_KEY_OP_MBR_ID_OID, null != member.getOpMbrIdOid() ? member.getOpMbrIdOid() : "");// OP_MBR_ID_OID
					spOut.put(PARAM_KEY_MBR_STATUS_OBJID, null != member.getMemberStatus() ? member.getMemberStatus().getObjid() : "");
					spOut.put(PARAM_KEY_MBR_STATUS_CODE, null != member.getMemberStatus() ? member.getMemberStatus().getMbrStatusCode() : "");
					spOut.put(PARAM_KEY_MBR_STATUS_DESC, null != member.getMemberStatus() ? member.getMemberStatus().getMbrStatusDesc() : "");
					spOut.put(PARAM_KEY_MT535, member.getMt535());
					if (null != member.getHasCommitment())
						spOut.put(PARAM_KEY_HAS_COMMITMENT, StringUtils.equals(KSPConstants.EVET, member.getHasCommitment()));
					else
						spOut.put(PARAM_KEY_HAS_COMMITMENT, false);
					
					HibernateUtil.evict(member);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static Member getMember(String mbrId) throws KSPException {
		return getMember(mbrId, "", "", "", "", "", "");
	}
	
	/**
	 * Verilen parametrelerle üye nesnesini döner.
	 * 
	 * @param mbrId ,objid, aloMkkKodu,ivrCode
	 * @return üye nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static Member getMember(String mbrId, String objid, String aloMkkKodu, String ivrCode, String notEqualMbr, String taxNo, String mersis) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String rawQuery = "select mbr from Member mbr where 1=1 ";
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(rawQuery);
			
			if (StringUtils.isNotEmpty(mbrId))
				queryBuilder.append(" and mbr.mbrId = :mbrId");
			
			if (StringUtils.isNotEmpty(objid))
				queryBuilder.append(" and mbr.objid = :objid ");
			
			if (StringUtils.isNotEmpty(aloMkkKodu))
				queryBuilder.append(" and mbr.aloMkkKodu = :aloMkkKodu");
			
			if (StringUtils.isNotEmpty(ivrCode))
				queryBuilder.append(" and mbr.ivrCode = :ivrCode");
			
			if (StringUtils.isNotEmpty(notEqualMbr) && StringUtils.isNotEmpty(taxNo))
				queryBuilder.append(" and mbr.taxNo=:taxNo and mbr.mbrId <> :notEqualMbr");
			
			if (StringUtils.isNotEmpty(notEqualMbr) && StringUtils.isNotEmpty(mersis))
				queryBuilder.append(" and mbr.mersisCode=:mersis and mbr.mbrId <> :notEqualMbr");
			
			// Check any parameter exists?
			if (rawQuery.equals(queryBuilder.toString()))
				return null;
			
			Query<Member> query = session.createQuery(queryBuilder.toString());
			
			if (StringUtils.isNotEmpty(mbrId))
				query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			
			if (StringUtils.isNotEmpty(objid))
				query.setParameter(QUERY_PARAM_OBJID, objid);
			
			if (StringUtils.isNotEmpty(aloMkkKodu))
				query.setParameter(QUERY_PARAM_ALO_MKK_KODU, aloMkkKodu);
			
			if (StringUtils.isNotEmpty(ivrCode))
				query.setParameter(QUERY_PARAM_IVR_CODE, ivrCode);
			
			if (StringUtils.isNotEmpty(notEqualMbr) && StringUtils.isNotEmpty(taxNo)) {
				query.setParameter(QUERY_PARAM_TAX_NO, taxNo);
				query.setParameter(QUERY_PARAM_NOT_EQUAL_MBR, notEqualMbr);
			}
			
			if (StringUtils.isNotEmpty(notEqualMbr) && StringUtils.isNotEmpty(mersis)) {
				query.setParameter(QUERY_PARAM_MERSIS, mersis);
				query.setParameter(QUERY_PARAM_NOT_EQUAL_MBR, notEqualMbr);
			}
			
			List<Member> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * ACCOUNT_GET_ALL_MEMBERS input : DVP_CAPABLE(optional), MEMBER_CLASS(optional),MEMBER_TITLE(optional),MBR_OP_STAT(optional), MBR_STATUS_CODE_OID(optional) output :
	 * MBR_OID,MBR_ID,MBR_TITLE,ALO_MKK_KODU,IVR_CODE
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_ALL_MEMBERS)
	public SP getAllMembers(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String dvpCapable       = spIn.getAsStringNotFound(PARAM_KEY_DVP_CAPABLE);
			String memberClass      = spIn.getAsStringNotFound(PARAM_KEY_MEMBER_CLASS);
			String memberTitle      = spIn.getAsStringNotFound(PARAM_KEY_MEMBER_TITLE);
			String memberOpStat     = spIn.getAsStringNotFound(PARAM_KEY_MBR_OP_STAT);
			String mbrStatusCodes   = spIn.getAsStringNotFound(PARAM_KEY_MBR_STATUS_CODE);
			String mbrTypeCode      = spIn.getAsStringNotFound(PARAM_KEY_MBR_TYPE_CODE);
			boolean orderByMbrTitle = spIn.existsKey(PARAM_KEY_ORDER_BY_MBR_TITLE);

			StringBuilder queryBuilder = new StringBuilder("select mbr from Member as mbr where 1=1 ");
			if (!"".equals(dvpCapable))
				queryBuilder.append(" and mbr.dvpCapable = :dvpCapable ");
			if (!"".equals(memberClass))
				queryBuilder.append(" and mbr.memberClass.mbrClassCode = :memberClass");
			if (!"".equals(memberTitle))
				queryBuilder.append(" and mbr.title like :memberTitle ");
			if (!"".equals(memberOpStat))
				queryBuilder.append(" and mbr.mbrOpStat =:memberOpStat ");
			if (!"".equals(mbrStatusCodes))
				queryBuilder.append(" and mbr.memberStatus.mbrStatusCode in (:memberStatus) ");
			if (!"".equals(mbrTypeCode))
				queryBuilder.append(" and mbr.memberType.mbrTypeCode = :mbrTypeCode ");
			if (orderByMbrTitle)
				queryBuilder.append(" order by mbr.title ");
			else
				queryBuilder.append(" order by mbr.mbrId ");

			Session session = HibernateUtil.getSession();
			
			Query<Member> query = session.createQuery(queryBuilder.toString());
			if (!"".equals(dvpCapable))
				query.setParameter(QUERY_PARAM_DVP_CAPABLE, dvpCapable);
			if (!"".equals(memberClass))
				query.setParameter(QUERY_PARAM_MEMBER_CLASS, memberClass);
			if (!"".equals(memberTitle))
				query.setParameter(QUERY_PARAM_MEMBER_TITLE, memberTitle + "%");
			if (!"".equals(memberOpStat))
				query.setParameter(QUERY_PARAM_MEMBER_OP_STAT, memberOpStat);
			if (!"".equals(mbrTypeCode))
				query.setParameter(QUERY_PARAM_MBR_TYPE_CODE, mbrTypeCode);
			if (!"".equals(mbrStatusCodes))
				query.setParameterList(QUERY_PARAM_MEMBER_STATUS, mbrStatusCodes.split(","));
			
			List<Member> list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				Member member = list.get(i);
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_OID, member.getObjid());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID, member.getMbrId());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_TITLE, member.getTitle());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ALO_MKK_KODU, member.getAloMkkKodu());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_IVR_CODE, member.getIvrCode());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_CLASS, member.getMemberClass().getMbrClassCode());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_CUSTD_CLASS, member.getCustdClass());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_TYPE_CODE, member.getMemberType().getMbrTypeCode());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_OP_MBR_ID_OID, member.getOpMbrIdOid());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_TAX_NO, member.getTaxNo());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MERSIS_CODE, member.getMersisCode());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MERSIS_TITLE, member.getMersisTitle());

				if (member.getMbrIssueClass() != null && !member.getMbrIssueClass().isEmpty() && member.getMbrIssueClass().iterator().hasNext()) {
					MbrIssueClass mbrIssueClass = (MbrIssueClass) member.getMbrIssueClass().iterator().next();
					spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_TEST_ISSUER, mbrIssueClass.getTest());
				}
				
				HibernateUtil.evict(member);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS input : MEMBER_TYPE_CODE, MEMBER_CLASS_CODE, MEMBER_CLASS_OID, MEMBER_TYPE_OID output : MBR_OID,MBR_ID,MBR_TITLE,ALO_MKK_KODU
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS)
	public SP getMembersByTypeAndClass(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String memberClass = null;
			String memberType  = null;
			String aloMkkKodu  = null;

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mbr from Member as mbr where 1=1 ");
			
			if (spIn.existsKey(PARAM_KEY_MEMBER_CLASS_OID)) {
				queryBuilder.append(" and mbr.memberClass.objid = :mbrClassCode ");
				memberClass = spIn.getAsString(PARAM_KEY_MEMBER_CLASS_OID);
			}
			else if (spIn.existsKey(PARAM_KEY_MEMBER_CLASS_CODE)) {
				queryBuilder.append(" and mbr.memberClass.mbrClassCode = :mbrClassCode ");
				memberClass = spIn.getAsString(PARAM_KEY_MEMBER_CLASS_CODE);
			}
			
			if (spIn.existsKey(PARAM_KEY_MEMBER_TYPE_OID)) {
				queryBuilder.append("and mbr.memberType.objid = :mbrTypeCode ");
				memberType = spIn.getAsString(PARAM_KEY_MEMBER_TYPE_OID);
			}
			else if (spIn.existsKey(PARAM_KEY_MEMBER_TYPE_CODE)) {
				queryBuilder.append("and mbr.memberType.mbrTypeCode = :mbrTypeCode ");
				memberType = spIn.getAsString(PARAM_KEY_MEMBER_TYPE_CODE);
			}
			else if (spIn.existsKey(PARAM_KEY_ALO_MKK_CODE)) {
				queryBuilder.append("and mbr.aloMkkKodu = :aloMkkKodu ");
				aloMkkKodu = spIn.getAsString(PARAM_KEY_ALO_MKK_CODE);
			}
			
			queryBuilder.append("order by mbr.mbrId");
			
			Session session = HibernateUtil.getSession();
			
			Query<Member> query = session.createQuery(queryBuilder.toString());
		
			if (StringUtils.isNotEmpty(memberClass))
				query.setParameter(QUERY_PARAM_MBR_CLASS_CODE, memberClass);
			
			if (StringUtils.isNotEmpty(memberType))
				query.setParameter(QUERY_PARAM_MBR_TYPE_CODE, memberType);
			
			if (StringUtils.isNotEmpty(aloMkkKodu))
				query.setParameter(QUERY_PARAM_ALO_MKK_KODU, aloMkkKodu);
			
			List<Member> list = query.list();
			
			if (list.isEmpty())
				spOut.put(PARAM_KEY_EXIST, false);
			
			for (int i = 0; i < list.size(); ++i) {
				Member member = list.get(i);
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_OID           , member.getObjid());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID            , member.getMbrId());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_TITLE         , member.getTitle());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ALO_MKK_KODU      , member.getAloMkkKodu());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_IVR_CODE          , member.getIvrCode());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_IVR_CODE          , member.getIvrCode());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MEMBER_CLASS_CODE , member.getMemberClass().getMbrClassCode());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MEMBER_TYPE_CODE  , member.getMemberType().getMbrTypeCode());
				spOut.put(PARAM_KEY_EXIST, true);
				HibernateUtil.evict(member);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	/**
	 * ACCOUNT_MBR_CLASS_TYPE_EXIST 
	 * 
	 * input  : CLASS_CODE ,TYPE_CODE 
	 * output : EXIST Üye türü ve tipinin bağlı olup olmadığı bilgisini verir
	 * 
	 * @param spBag
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_MBR_CLASS_TYPE_EXIST)
	public SP classAndTypeExists(SP spBag) throws KSPException {
		SP spOut = new SP();
		boolean isExists = false;
		try {
			String classCode      = spBag.get("CLASS_CODE").toString();
			String typeCode       = spBag.get("TYPE_CODE").toString();
			String mbrUserTypeOid = spBag.get("MBR_USER_TYPE_OID").toString();
			
			MemberClass mbrClass = getMemberClassFromCode(classCode);
			MemberType  mbrType  = getMemberTypeFromCode(typeCode, "");
			String classOid      = mbrClass != null ? mbrClass.getObjid() : "";
			String typeOid       = mbrType  != null ? mbrType.getObjid() : "";

			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mtc from MbrTypesClass as mtc");
			queryBuilder.append(" where mtc.mbrClassCodeOid = :class_oid");
			queryBuilder.append("   and mtc.mbrTypeCodeOid  = :type_oid");
			queryBuilder.append("   and mtc.mbrUserTypeOid  = :mbrUserTypeOid");
			
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("class_oid", classOid);
			query.setParameter("type_oid" , typeOid);
			query.setParameter("mbrUserTypeOid", mbrUserTypeOid);

			isExists = !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		spOut.put(PARAM_KEY_EXIST, isExists);
		return spOut;
	}

	/**
	 * ACCOUNT_GET_MBR_TYPE input : OID or MEMBER_TYPE_CODE input : MEMBER_CLASS_CODE output : MBR_TYPE_OID, MBR_TYPE_CODE,MBR_TYPE_DESC Üyenin tür bilgisini verir
	 * 
	 * @param spBag
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_MBR_TYPE)
	public SP getMemberType(SP spBag) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			MemberType mbrType = null;
			String mbrTypeOid   = spBag.getAsStringNotFound(PARAM_KEY_OID);

			if (StringUtils.isNotEmpty(mbrTypeOid)) {
				mbrType = session.get(MemberType.class, mbrTypeOid);

				if (mbrType != null) {
					spOut.put(PARAM_KEY_MEMBER_TYPES, 0, PARAM_KEY_MBR_TYPE_OID , mbrType.getObjid());
					spOut.put(PARAM_KEY_MEMBER_TYPES, 0, PARAM_KEY_MBR_TYPE_CODE, mbrType.getMbrTypeCode());
					spOut.put(PARAM_KEY_MEMBER_TYPES, 0, PARAM_KEY_MBR_TYPE_DESC, mbrType.getMbrTypeDesc());

					spOut.put(PARAM_KEY_MBR_TYPE_OID , mbrType.getObjid());
					spOut.put(PARAM_KEY_MBR_TYPE_CODE, mbrType.getMbrTypeCode());
					spOut.put(PARAM_KEY_MBR_TYPE_DESC, mbrType.getMbrTypeDesc());
				}
				
				HibernateUtil.evict(mbrType);
			}
			else {
				String mbrClassCode = spBag.getAsStringNotFound(PARAM_KEY_MEMBER_CLASS_CODE);
				String mbrTypeCode  = spBag.getAsStringNotFound(PARAM_KEY_MEMBER_TYPE_CODE);
				
				StringBuilder queryBuilder = new StringBuilder();
				
				if (StringUtils.isNotEmpty(mbrTypeCode)) {
					queryBuilder.append("select mt from MemberType as mt where mt.mbrTypeCode = :mbrTypeCode");
				}
				else if (StringUtils.isNotEmpty(mbrClassCode)) {
					queryBuilder.append("select mt from MbrTypesClass as mtc, MemberType as mt, MemberClass as mc ");
					queryBuilder.append(" where mt.objid = mtc.mbrTypeCodeOid ");
					queryBuilder.append("   and mc.objid = mtc.mbrClassCodeOid ");
					queryBuilder.append("   and mc.mbrClassCode = :mbrClassCode");
				}
				else
					queryBuilder.append("select mt from MemberType as mt");

				Query<MemberType> query = session.createQuery(queryBuilder.toString());
				
				if (StringUtils.isNotEmpty(mbrTypeCode))
					query.setParameter(QUERY_PARAM_MBR_TYPE_CODE, mbrTypeCode);
				else if (StringUtils.isNotEmpty(mbrClassCode))
					query.setParameter(QUERY_PARAM_MBR_CLASS_CODE, mbrClassCode);
				
				if (query != null) {
					List<MemberType> list = query.list();

					for (int i = 0; i < list.size(); i++) {
						mbrType = list.get(i);
						if (i == 0) {
							spOut.put(PARAM_KEY_MBR_TYPE_OID , mbrType.getObjid());
							spOut.put(PARAM_KEY_MBR_TYPE_CODE, mbrType.getMbrTypeCode());
							spOut.put(PARAM_KEY_MBR_TYPE_DESC, mbrType.getMbrTypeDesc());
						}

						spOut.put(PARAM_KEY_MEMBER_TYPES, i, PARAM_KEY_MBR_TYPE_OID , mbrType.getObjid());
						spOut.put(PARAM_KEY_MEMBER_TYPES, i, PARAM_KEY_MBR_TYPE_CODE, mbrType.getMbrTypeCode());
						spOut.put(PARAM_KEY_MEMBER_TYPES, i, PARAM_KEY_MBR_TYPE_DESC, mbrType.getMbrTypeDesc());
						HibernateUtil.evict(mbrType);
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
     * MbrMicDef kayıtlarının mbr_id_oid'sini döner.
	 * 
	 * input : MBR_ID_OID içeren MBR_ID_OID_LIST 
	 * output : MBR_ID_OID içeren MBR_MIC_DEF_LIST Gönderilen MBR_ID_OID'ye ait publicOfferingAuth='N' olan
	 * 
	 * @param spIn
	 * @return spOut
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_MBR_IN_MBR_MIC_DEFS_BY_PUB_OFFER_AUTH)
	public SP getMbrInMbrMicDefsByPubOfferAuth(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			Collection<String> mbrIdOidList = new ArrayList<>();
			for (int i = 0; i < spIn.getSize(PARAM_KEY_MBR_ID_OID_LIST); i++)
				mbrIdOidList.add(spIn.getAsString(PARAM_KEY_MBR_ID_OID_LIST, i, PARAM_KEY_MBR_ID_OID));

			if (!mbrIdOidList.isEmpty()) {
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select mmd from MbrMicDef mmd, Mic mic ");
				queryBuilder.append(" where mmd.micOid=mic.objid and mmd.member.objid in (:objidList) ");
				queryBuilder.append("   and mmd.publicOfferingAuth in (:statusList) ");
				queryBuilder.append("   and mic.mic=:mic ");
				
				Query<MbrMicDef> query = session.createQuery(queryBuilder.toString());
				query.setParameterList(QUERY_PARAM_OBJID_LIST, mbrIdOidList);
				query.setParameterList(QUERY_PARAM_STATUS_LIST, new String[]{"N","X"});
				query.setParameter(QUERY_PARAM_MIC, MICS_XIST);

				List<MbrMicDef> list = query.list();

				if(!list.isEmpty()) {
					int index = 0;
					for (MbrMicDef mbrMicDef : list)
						spOut.put(PARAM_KEY_MBR_MIC_DEF_LIST, index++, PARAM_KEY_MBR_ID_OID, mbrMicDef.getMember().getObjid());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * ACCOUNT_GET_MBR_IN_MBR_MIC_DEFS_BY_AUTH_TYPE input : AUTH_TYPE [PORTFOLIO_MNG_AUTH | TRADE_AUTH] output : MBR_ID_OID içeren MBR_MIC_DEF_LIST Gönderilen AUTH_TYPE'a ait ilgili kolonu 'N' olan
	 * MbrMicDef kayıtlarının mbr_id_oid'sini döner.
	 * 
	 * @param spIn
	 * @return spOut
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_MBR_IN_MBR_MIC_DEFS_BY_AUTH_TYPE)
	public SP getMbrInMbrMicDefsByAuthType(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String authType = spIn.getAsString("AUTH_TYPE");
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("select mmd from MbrMicDef mmd, Mic mic ");
			queryBuilder.append(" where mmd.micOid=mic.objid ");
			
			if (StringUtils.equals(MemberConstants.PORTFOLIO_MNG_AUTH, authType))
				queryBuilder.append(" and mmd.portfolioMngAuth in (:portfolioMngAuth1, :portfolioMngAuth2) ");
			else if (StringUtils.equals(MemberConstants.TRADE_AUTH, authType))
				queryBuilder.append(" and mmd.tradeAuth in (:tradeAuth1, :tradeAuth2) ");
			else if (StringUtils.equals(MemberConstants.MARGIN_TRADING_PERM, authType))
				queryBuilder.append(" and mmd.marginTradingPerm in (:marginTradingAuth1, :marginTradingAuth2) ");
			
			queryBuilder.append(" and mic.mic =:mic ");
			
			Query<MbrMicDef> query = session.createQuery(queryBuilder.toString());
			
			if (StringUtils.equals(MemberConstants.PORTFOLIO_MNG_AUTH, authType)) {
				query.setParameter("portfolioMngAuth1", "N");
				query.setParameter("portfolioMngAuth2", "X");
			}
			else if (StringUtils.equals(MemberConstants.TRADE_AUTH, authType)) {
				query.setParameter("tradeAuth1", "N");
				query.setParameter("tradeAuth2", "X");
			}
			else if (StringUtils.equals(MemberConstants.MARGIN_TRADING_PERM, authType)) {
				query.setParameter("marginTradingAuth1", "N");
				query.setParameter("marginTradingAuth2", "X");
			}
			
			query.setParameter(QUERY_PARAM_MIC, KSPConstants.MICS_XIST);
			
			List<MbrMicDef> list = query.list();
			if(!list.isEmpty()) {
				int index = 0;
				StringBuilder sb = new StringBuilder("");
				for (MbrMicDef mbrMicDef : list) {
					spOut.put(PARAM_KEY_MBR_MIC_DEF_LIST, index, PARAM_KEY_MBR_ID_OID, mbrMicDef.getMember().getObjid());
					if (StringUtils.equals(mbrMicDef.getMember().getPortMngCustCustdAuth(), KSPConstants.PASIF) || StringUtils.equals(mbrMicDef.getMember().getPortMngCustCustdAuth(), KSPConstants.GECICI_IPTAL))
						sb.append(mbrMicDef.getMember().getObjid() + ",");
					
					index++;
				}
				
				if (!sb.toString().equals(""))
					spOut.put("MBR_MIC_DEF_LIST_MEMBER_FOR_SQL", StringUtils.removeEnd(sb.toString(), ","));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_MBR_MIC_DEFS <br>
	 * <b>Amac: </b> <br>
	 * <b>Spec: </b> <br>
	 * <b>Input: </b>MBR_ID , MIC <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>MBR_MIC_DEFS tablosunun tüm alanlarını döndürür
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_MBR_MIC_DEFS)
	public SP getMemberMicDefinitions(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String mbrId  = spin.getAsStringNotFound(PARAM_KEY_MBR_ID);
			String micOid = getMicOid(spin.getAsString(PARAM_KEY_MIC));

			String str = ("select mmd from MbrMicDef mmd where mmd.micOid =:micOid");
			if (StringUtils.isNotEmpty(mbrId))
				str += " and mmd.member.mbrId =:mbrId ";

			Query<MbrMicDef> query = session.createQuery(str);
			if (StringUtils.isNotEmpty(mbrId))
				query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			
			query.setParameter(QUERY_PARAM_MIC_OID, micOid);
			List<MbrMicDef> list = query.list();
			MbrMicDef mbrMicDef;
			if (list.isEmpty())
				spOut.put(PARAM_KEY_EXIST, false);
			
			for (int i = 0; i < list.size(); i++) {
				mbrMicDef = list.get(i);
				spOut.put(PARAM_KEY_MBR_MIC_DEF_LIST, i, PARAM_KEY_OBJID, mbrMicDef.getObjid());
				spOut.put(PARAM_KEY_MBR_MIC_DEF_LIST, i, PARAM_KEY_BAN_STAT, mbrMicDef.getBanStat());
				spOut.put(PARAM_KEY_MBR_MIC_DEF_LIST, i, PARAM_KEY_CH_MBR_CODE, mbrMicDef.getChMbrCode());
				spOut.put(PARAM_KEY_MBR_MIC_DEF_LIST, i, PARAM_KEY_EXCH_MBR_CODE, mbrMicDef.getExchMbrCode());
				spOut.put(PARAM_KEY_MBR_MIC_DEF_LIST, i, PARAM_KEY_FUTURE_OP_IAB_AUTH, mbrMicDef.getFutureOptIABAuth());
				spOut.put(PARAM_KEY_MBR_MIC_DEF_LIST, i, PARAM_KEY_FUTURE_OP_VOB_AS_AUTH, mbrMicDef.getFutureOptVOBASAuth());
				spOut.put(PARAM_KEY_MBR_MIC_DEF_LIST, i, PARAM_KEY_MARGIN_TRADING_PARAM, mbrMicDef.getMarginTradingPerm());
				spOut.put(PARAM_KEY_MBR_MIC_DEF_LIST, i, PARAM_KEY_OTC_TRADE_AUTH, mbrMicDef.getOtcTradeAuth());
				spOut.put(PARAM_KEY_MBR_MIC_DEF_LIST, i, PARAM_KEY_PORT_MNG_AUTH, mbrMicDef.getPortfolioMngAuth());
				spOut.put(PARAM_KEY_MBR_MIC_DEF_LIST, i, PARAM_KEY_PBC_OFF_AUTH, mbrMicDef.getPublicOfferingAuth());
				spOut.put(PARAM_KEY_MBR_MIC_DEF_LIST, i, PARAM_KEY_REPO_RVR_AUTH, mbrMicDef.getRepoRvrepoAuth());
				spOut.put(PARAM_KEY_MBR_MIC_DEF_LIST, i, PARAM_KEY_TRADE_AUTH, mbrMicDef.getTradeAuth());
				spOut.put(PARAM_KEY_MBR_MIC_DEF_LIST, i, PARAM_KEY_EC_CUST_AUTH, mbrMicDef.getEcCustAuth());
				spOut.put(PARAM_KEY_EXIST, true);
				HibernateUtil.evict(mbrMicDef);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	/**
	 * ACCOUNT_IS_CERTIFIED_MEMBER input : MBR_OID/MBR_ID ihraççı için : CERT_MBR_OID/CERT_MBR_ID yetki belgesi alan kurum için output : EXIST Aracı kuruluşun ihraççı da yetki belgesi olup olmadığının
	 * kontrolünü yapar
	 * 
	 * @param spBag
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_IS_CERTIFIED_MEMBER)
	public SP isCertifiedMember(SP spBag) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			boolean hasMbrOid     = spBag.existsKey(PARAM_KEY_MBR_OID);
			boolean hasCertMbrOid = spBag.existsKey(PARAM_KEY_CERT_MBR_OID);

			String id = spBag.existsKey(PARAM_KEY_MBR_OID) ? spBag.get(PARAM_KEY_MBR_OID).toString() : spBag.get(PARAM_KEY_MBR_ID).toString();
			String certId = spBag.existsKey(PARAM_KEY_CERT_MBR_OID) ? spBag.get(PARAM_KEY_CERT_MBR_OID).toString() : spBag.get(PARAM_KEY_CERT_MBR_ID).toString();

			StringBuilder queryBuilder = new StringBuilder("select cm from CertifiedMember cm ");
			if (hasMbrOid)
				queryBuilder.append(" where cm.member.objid = :id ");
			else
				queryBuilder.append(" where cm.member.mbrId = :id ");

			if (hasCertMbrOid)
				queryBuilder.append(" and cm.certifiedMember.objid = :certId ");
			else
				queryBuilder.append(" and cm.certifiedMember.mbrId = :certId ");
			
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("id", id);
			query.setParameter("certId", certId);

			spOut.put(PARAM_KEY_EXIST, !query.list().isEmpty());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	/**
	 * ACCOUNT_GET_MBR_CLASS input : OID or MEMBER_CLASS_CODE output : MBR_CLASS_OID, MBR_CLASS_CODE,MBR_CLASS_DESC Üyenin tip bilgisini verir
	 * 
	 * @param spBag
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_MBR_CLASS)
	public SP getMemberClass(SP spBag) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String mbrClassOid  = spBag.getAsStringNotFound(PARAM_KEY_OID);
			String mbrClassCode = spBag.getAsStringNotFound(PARAM_KEY_MEMBER_CLASS_CODE);
			
			if (!mbrClassOid.equals("")) {
				MemberClass mbrClass = session.get(MemberClass.class, mbrClassOid);
				if (mbrClass != null) {
					spOut.put(PARAM_KEY_MBR_CLASS_OID , mbrClass.getObjid());
					spOut.put(PARAM_KEY_MBR_CLASS_CODE, mbrClass.getMbrClassCode());
					spOut.put(PARAM_KEY_MBR_CLASS_DESC, mbrClass.getMbrClassDesc());
				}
				
			} 
			else {
				String queryStr = "select mc from MemberClass as mc";

				if (StringUtils.isNotBlank(mbrClassCode))
					queryStr += " where mc.mbrClassCode = :mbrClassCode";

				Query<MemberClass> query = session.createQuery(queryStr);
				if (StringUtils.isNotBlank(mbrClassCode))
					query.setParameter(QUERY_PARAM_MBR_CLASS_CODE, mbrClassCode);

				MemberClass mbrClass;
				List<MemberClass> list = query.list();
			
				for (int i = 0; i < list.size(); i++) {
					mbrClass = list.get(i);
					// Bazı yerlerde sadece bir tane kayıt gelecekmiş gibi işlem yapılmaktadır. Bu nedenle Oid ile işlem yapıldığı gibi bir sonuç da döndürülmüştür.
					if(i == 0) {
						spOut.put(PARAM_KEY_MBR_CLASS_OID  , mbrClass.getObjid());
						spOut.put(PARAM_KEY_MBR_CLASS_CODE , mbrClass.getMbrClassCode());
						spOut.put(PARAM_KEY_MBR_CLASS_DESC , mbrClass.getMbrClassDesc());
					}
					
					spOut.put(PARAM_KEY_MEMBER_TYPES, i, PARAM_KEY_MBR_CLASS_OID , mbrClass.getObjid());
					spOut.put(PARAM_KEY_MEMBER_TYPES, i, PARAM_KEY_MBR_CLASS_CODE, mbrClass.getMbrClassCode());
					spOut.put(PARAM_KEY_MEMBER_TYPES, i, PARAM_KEY_MBR_CLASS_DESC, mbrClass.getMbrClassDesc());
					HibernateUtil.evict(mbrClass);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	/**
	 * ACCOUNT_COMPARE_EMKT_BANK_BRANCH input : RCV_BANK_BRANCH_OID alıcı üyenin emkt sistemindeki mkk şube kodu objid : SDR_BANK_CODE_OID gönderen üyenin banka kodu objidsi : SDR_BANK_BRANCH_OID
	 * gönderen üyenin banka şube kodu objidsi output : VALID MKK Şube kodu gönderilen üyenin emkt banka bilgilerinin (banka+şube) karşılaştırır
	 * 
	 * @param spBag
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_COMPARE_EMKT_BANK_BRANCH)
	public SP compareEMKTBankBranch(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String mkkBankBranchOid  = spIn.getAsString("RCV_BANK_BRANCH_OID");
			String emktBankOid       = spIn.existsKey("SDR_BANK_CODE_OID") ? spIn.getAsString("SDR_BANK_CODE_OID") : null;
			String mkkBankCode       = spIn.existsKey("SDR_BANK_CODE") ? spIn.getAsString("SDR_BANK_CODE") : null;
			String emktBankBranchOid = spIn.existsKey("SDR_BANK_BRANCH_OID") ? spIn.getAsString("SDR_BANK_BRANCH_OID") : null;

			spOut.put(PARAM_KEY_VALID, false);
			
			Session session = HibernateUtil.getSession();

			Query<Member> query = session.createQuery("select mem from Member as mem where mem.mkkBankBrach.objid=:branchOid ");
			query.setParameter(QUERY_PARAM_BRANCH_OID, mkkBankBranchOid);
			List<Member> list = query.list();
			
			if (!list.isEmpty()) {
				Member mbr = list.get(0);
				if (null != emktBankBranchOid && null != mbr.getEmktBank() && null != mbr.getEmktBankBrach()
				        && mbr.getEmktBank().getObjid().equals(emktBankOid) && mbr.getEmktBankBrach().getObjid().equals(emktBankBranchOid)) {
					spOut.put(PARAM_KEY_VALID, true);
				}
				else {
					if (null != mbr.getMkkBankBrach()) {
						BankBranch bb = mbr.getMkkBankBrach();
						if (bb.getBranchCode().equals(mkkBankCode))
							spOut.put(PARAM_KEY_VALID, true);
					}
					else if (null != mbr.getEmktBank() && mbr.getEmktBank().getObjid().equals(emktBankOid)) {
						spOut.put(PARAM_KEY_VALID, true);
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * ACCOUNT_GET_MEMBER_BY_BANK_BRANCH 
	 * 
	 * input : EFT_CODE,BRANCH_CODE input : BANK_BRANCH_OID 
	 * output : MEMBER_OID, MEMBER_ID
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_MEMBER_BY_BANK_BRANCH)
	public SP getMemberByBankBranch(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String eftCode       = spin.getAsStringNotFound(PARAM_KEY_BANK_CODE);
			String branchCode    = spin.getAsStringNotFound(PARAM_KEY_BRANCH_CODE);
			String bankBranchOid = spin.getAsStringNotFound(PARAM_KEY_BANK_BRANCH_OID);

			String sqlStr = "";
			if (!bankBranchOid.equals(""))
				sqlStr = "select mem from Member as mem where mem.mkkBankBrach.objid = :objid ";
			else
				sqlStr = "select mem from Member as mem, BankBranch as bb where mem.mkkBankBrach.branchCode = :branchCode and mem.mkkBankBrach.bank.bankCode = :bankCode ";

			Query<Member> query = session.createQuery(sqlStr);
			if (!bankBranchOid.equals("")) {
				query.setParameter(QUERY_PARAM_OBJID, bankBranchOid);
			}
			else {
				query.setParameter(QUERY_PARAM_BRANCH_CODE, branchCode);
				query.setParameter(QUERY_PARAM_BANK_CODE  , eftCode);
			}
			
			List<Member> list = query.list();
			if (!list.isEmpty()) {
				Member mbr = list.get(0);
				spOut.put(PARAM_KEY_MEMBER_OID        , mbr.getObjid());
				spOut.put(PARAM_KEY_MEMBER_ID         , mbr.getMbrId());
				spOut.put(PARAM_KEY_DIBS_TRANSFER_FLAG, mbr.getDibsTransfer());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	/**
	 * İki üye arasinda iliski olup olmadığı kontrol eden servis
	 * 
	 * @param spIn
	 * @return spOut
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_HAS_MBRS_RELATION)
	public SP hasMbrsRelation(SP spIn) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();

			String sdrMbrIdOid = null;
			String rcvMbrIdOid = null;
			String relTypeCode = null;
			
			if (spIn.existsKey(PARAM_KEY_SDR_MBR_ID_OID))
				sdrMbrIdOid = spIn.getAsString(PARAM_KEY_SDR_MBR_ID_OID);
			
			if (spIn.existsKey(PARAM_KEY_RCV_MBR_ID_OID))
				rcvMbrIdOid = spIn.getAsString(PARAM_KEY_RCV_MBR_ID_OID);
			
			if (spIn.existsKey(PARAM_KEY_MBR_RELATION_TYPE_CODE))
				relTypeCode = spIn.getAsString(PARAM_KEY_MBR_RELATION_TYPE_CODE);
			
			if (spIn.existsKey(PARAM_KEY_SDR_MBR_ID) || spIn.existsKey(PARAM_KEY_RCV_MBR_ID)) {
				if (spIn.existsKey(PARAM_KEY_SDR_MBR_ID))
					sdrMbrIdOid = getMember(spIn.getAsString(PARAM_KEY_SDR_MBR_ID)).getObjid();
				
				if (spIn.existsKey(PARAM_KEY_RCV_MBR_ID))
					rcvMbrIdOid = getMember(spIn.getAsString(PARAM_KEY_RCV_MBR_ID)).getObjid();
			}
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mr from MemberRelation mr ");
			queryBuilder.append(" where (mr.mainMbrIdOid = :sdrMbrIdOid and mr.relMbrIdOid = :rcvMbrIdOid)");
			queryBuilder.append("    or (mr.mainMbrIdOid = :rcvMbrIdOid and mr.relMbrIdOid = :sdrMbrIdOid)");

			if (null != relTypeCode)
				queryBuilder.append("and mr.memberRelationType.relationCode = :relationCode");

			Query<?>  query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_SDR_MBR_ID_OID, sdrMbrIdOid);
			query.setParameter(QUERY_PARAM_RCV_MBR_ID_OID, rcvMbrIdOid);
			if (null != relTypeCode)
				query.setParameter(QUERY_PARAM_RELATION_CODE, relTypeCode);
			
			spout.put("HAS_MBRS_REL", !query.list().isEmpty());

			return spout;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * UPDATED_MBR_CODES tablosu veritabanı tarafından yılda belirli zamanlarda üyelerin mbr_id ve title bilgileri değiştiğinde doldurulmaktadır bu tablonun
	 * tutulmasındaki amaç değişen üyelerin eski bilgilerini tutmaktır bu serviste eski bilgisi verilen üyenin tüm bilgilerini, yeni bilgisi verilen üyenin yine tüm bilgilerini döndürmek içindir.
	 * Parametre olarak OLB_MBR_ID veya NEW_MBR_ID parametresi almaktadır her ikisini görede arama yapılabilmektedir.
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.GET_UPDATED_MBR_CODE_INFO)
	public SP getUpdatedMbrCodeInfo(SP spIn) throws KSPException {
		SP outSP = new SP();
		try {
			String oldMbrId = spIn.getAsStringNotFound("OLD_MBR_ID");
			String newMbrId = spIn.getAsStringNotFound("NEW_MBR_ID");
			
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder("select umc from UpdatedMbrCode umc where 1=1 ");

			if (StringUtils.isNotBlank(oldMbrId))
				queryBuilder.append(" and umc.oldMbrId = :oldMbrId");
			
			if (StringUtils.isNotBlank(newMbrId))
				queryBuilder.append(" and umc.newMbrId = :newMbrId");

			if (spIn.existsKey("DIFFERENCE")) {
				queryBuilder.append(" and umc.oldMbrId != umc.newMbrId ");
				queryBuilder.append(" order by umc.updatedDate desc  ");
			}

			Query<UpdatedMbrCode> query = session.createQuery(queryBuilder.toString());

			if (StringUtils.isNotBlank(oldMbrId))
				query.setParameter(QUERY_PARAM_OLD_MBR_ID, oldMbrId);
			
			if (StringUtils.isNotBlank(newMbrId))
				query.setParameter(QUERY_PARAM_NEW_MBR_ID, newMbrId);

			if (spIn.existsKey("DIFFERENCE"))
				query.setMaxResults(1);

			List<UpdatedMbrCode> list = query.list();
			int index = 0;
			if (!list.isEmpty()) {
				for (UpdatedMbrCode updatedMbrCode : list) {
					outSP.put(PARAM_KEY_MBR_TABLE, index, PARAM_KEY_NEW_MBR_ID, updatedMbrCode.getNewMbrId());
					outSP.put(PARAM_KEY_MBR_TABLE, index, PARAM_KEY_OLD_MBR_ID, updatedMbrCode.getOldMbrId());
					outSP.put(PARAM_KEY_MBR_TABLE, index, PARAM_KEY_OLD_MBR_TITLE, updatedMbrCode.getOldMbrTitle());
					outSP.put(PARAM_KEY_MBR_TABLE, index, PARAM_KEY_NEW_MBR_TITLE, updatedMbrCode.getNewMbrTitle());
					index++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSP;
	}
	
	/**
	 * input  : EFT_CODE, EFT_OID 
	 * output : BANK_OID,BANK_CODE,BANK_NAME
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_BANK)
	public SP getBank(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String eftCode = spin.getAsStringNotFound(PARAM_KEY_EFT_CODE);
			String eftOid  = spin.getAsStringNotFound(PARAM_KEY_EFT_OID);
			
			Bank bank = null;
			if (StringUtils.isNotEmpty(eftOid))
				bank = session.get(Bank.class, eftOid);
			else if (StringUtils.isNotEmpty(eftCode))
				bank = getBankByCode(eftCode);
			
			if (bank != null) {
				spOut.put(PARAM_KEY_BANK_OID , bank.getObjid());
				spOut.put(PARAM_KEY_BANK_CODE, bank.getBankCode());
				spOut.put(PARAM_KEY_BANK_NAME, bank.getBankName());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * ACCOUNT_GET_BANK_LIST
	 * 
	 * output : BANK_OID, BANK_CODE, BANK_NAME
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_BANK_LIST)
	public SP getBankList(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			Query<Bank> query = session.createQuery("select bank from Bank bank");
			List<Bank> bankList = query.list();
			if (bankList != null && !bankList.isEmpty()) {
				
				int i = 0;
				for (Bank bank : bankList) {
					spOut.put(PARAM_KEY_BANK_LIST, i, PARAM_KEY_BANK_OID , bank.getObjid());
					spOut.put(PARAM_KEY_BANK_LIST, i, PARAM_KEY_BANK_CODE, bank.getBankCode());
					spOut.put(PARAM_KEY_BANK_LIST, i, PARAM_KEY_BANK_NAME, bank.getBankName());
					i++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	/**
	 * ACCOUNT_GET_BANK_BRANCH input : EFT_CODE,BRANCH_CODE input : BANK_BRANCH_OID output : BANK_BRANCH_OID,BANK_BRANCH_CODE,BANK_BRANCH_NAME, BANK_CODE, BANK_NAME
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_BANK_BRANCH)
	public SP getBankBranch(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String bankBranchOid = spin.getAsStringNotFound(PARAM_KEY_BANK_BRANCH_OID);
			String eftCode       = spin.getAsStringNotFound(PARAM_KEY_EFT_CODE);
			String branchCode    = spin.getAsStringNotFound(PARAM_KEY_BRANCH_CODE);
			
			BankBranch bankBranch = null;
			if (StringUtils.isNotEmpty(bankBranchOid))
				bankBranch = session.get(BankBranch.class, bankBranchOid);
			else
				bankBranch = getBankBranchByCode(eftCode, branchCode);
			
			if (bankBranch != null) {
				spOut.put(PARAM_KEY_BANK_BRANCH_OID , bankBranch.getObjid());
				spOut.put(PARAM_KEY_BANK_BRANCH_CODE, bankBranch.getBranchCode());
				spOut.put(PARAM_KEY_BANK_BRANCH_NAME, bankBranch.getBranchName());
				spOut.put(PARAM_KEY_BANK_CODE       , bankBranch.getBank().getBankCode());
				spOut.put(PARAM_KEY_BANK_NAME       , bankBranch.getBank().getBankName());
				spOut.put(PARAM_KEY_EMKT_CITY_CODE  , bankBranch.getEmktCityCode());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return spOut;
	}

	/**
	 * ACCOUNT_GET_BANK_BRANCH_LIST
	 * 
	 * input : BANK_CODE
	 * 
	 * output : BANK_BRANCH_OID, BANK_BRANCH_CODE, BANK_BRANCH_NAME, BANK_CODE, BANK_NAME
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_BANK_BRANCH_LIST)
	public SP getBankBranchList(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			String bankCode = spin.getAsStringNotFound(PARAM_KEY_BANK_CODE);
			
			Query<BankBranch> query = session.createQuery("select branch from BankBranch branch where branch.bank.bankCode = :bankCode");
			query.setParameter(QUERY_PARAM_BANK_CODE, bankCode);
			List<BankBranch> branchList = query.list();

			BankBranch bankBranch = null;
			if (branchList != null && !branchList.isEmpty()) {
				for (int i = 0; i < branchList.size(); i++) {
					bankBranch = branchList.get(i);
					spOut.put(PARAM_KEY_BANK_BRANCH_LIST, i, PARAM_KEY_BANK_BRANCH_OID , bankBranch.getObjid());
					spOut.put(PARAM_KEY_BANK_BRANCH_LIST, i, PARAM_KEY_BANK_BRANCH_CODE, bankBranch.getBranchCode());
					spOut.put(PARAM_KEY_BANK_BRANCH_LIST, i, PARAM_KEY_BANK_BRANCH_NAME, bankBranch.getBranchName());
					spOut.put(PARAM_KEY_BANK_BRANCH_LIST, i, PARAM_KEY_BANK_CODE       , bankBranch.getBank().getBankCode());
					spOut.put(PARAM_KEY_BANK_BRANCH_LIST, i, PARAM_KEY_BANK_NAME       , bankBranch.getBank().getBankName());
					spOut.put(PARAM_KEY_BANK_BRANCH_LIST, i, PARAM_KEY_EMKT_CITY_CODE  , bankBranch.getEmktCityCode());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	/**
	 * <b>Servis adi: </b>ACCOUNT_WEB_GET_MBRS_BY_REGISTRY_NO <br>
	 * <b>Amac: </b>Sicil Numarasına göre Üye kodlarını dondurur. <br>
	 * <b>Spec: </b> <br>
	 * <b>Input: </b>REGISTRY_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>MBR_ID, TITLE
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_WEB_GET_MBRS_BY_REGISTRY_NO)
	public SP getInvestorMemberByInvestorRegNoForWEB(SP spBag) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			Integer registryNo = spBag.get(PARAM_KEY_REGISTRY_NO).toInteger();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct aim.memberByMbrIdOid.mbrId, aim.memberByMbrIdOid.title, aim.memberByMbrIdOid.ivrCode ");
			queryBuilder.append("  from AccountIdentity ai,AccsInMbr aim     ");
			queryBuilder.append(" where ai.investor.registryNo = :registryNo ");
			queryBuilder.append("   and ai.account = aim.account             ");
            
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_REGISTRY_NO, registryNo);
			List<Object[]> list = query.list();
			
			for (int i = 0; i < list.size(); i++) {
				Object[] row = list.get(i);
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID  , row[0].toString());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_TITLE   , row[1].toString());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_IVR_CODE, row[2].toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_MEMBER_BANK_INFO <br>
	 * <b>Amac: </b>MbrBankDetails kayıtlarını döndürür. <br>
	 * <b>Spec: </b> <br>
	 * <b>Input: </b>MBR_ID_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>BANK(EFT_CODE, BRANCH_CODE, BANK_ACC_NO)
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_MEMBER_BANK_INFO)
	public SP getMemberBankInfo(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String mbrIdOid = spin.getAsString(PARAM_KEY_MBR_ID_OID);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mbrBankDetails.branch.bank.bankCode, mbrBankDetails.branch.branchCode, mbrBankDetails.bankAccNo ");
			queryBuilder.append("  from MbrBankDetails mbrBankDetails ");
			queryBuilder.append(" where mbrBankDetails.member.objid =:mbrIdOid");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
		
			List<Object[]> list = query.list();
			
			int i = 0;
			for (Object[] row : list) {
				spOut.put(PARAM_KEY_BANK, i, PARAM_KEY_EFT_CODE   , String.valueOf(row[0]));
				spOut.put(PARAM_KEY_BANK, i, PARAM_KEY_BRANCH_CODE, String.valueOf(row[1]));
				spOut.put(PARAM_KEY_BANK, i, PARAM_KEY_BANK_ACC_NO, String.valueOf(row[2]));
				i++;
			}
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_ISSUERS <br>
	 * <b>Amac: </b>Ihracci listesini dondurur <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>-MBR_TITLE(opsiyonel) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>[ISSUERS]</b><br>
	 * MBR_OID,MBR_ID,MBR_TITLE,ALO_MKK_KODU,IVR_CODE
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_ISSUERS)
	public SP getIssuers(SP sp) throws KSPException {
		SP spOut = new SP();
		try {
			String memberClass = KSPConstants.IHRACCI;
			String mbrTitle    = sp.getAsStringNotFound(PARAM_KEY_MBR_TITLE);
			boolean justHS     = sp.existsAndNotBlank(PARAM_KEY_JUST_STOCK_ISSUER);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct mbr from Member as mbr,MbrIssueClass micl ");
			queryBuilder.append(" where micl.member.objid = mbr.objid ");
			queryBuilder.append("   and mbr.memberClass.mbrClassCode = :memberClass ");

			if (StringUtils.isNotBlank(mbrTitle))
				queryBuilder.append(" and upper(mbr.title) like  :mbrTitle ");

			queryBuilder.append(" and micl.test = :test ");

			if (justHS)
				queryBuilder.append(" and micl.hisseSenedi = 'Y' ");
			
			queryBuilder.append("order by mbr.mbrId ");

			Session session = HibernateUtil.getSession();
			
			Query<Member> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MEMBER_CLASS, memberClass);
			query.setParameter(QUERY_PARAM_TEST, KSPConstants.HAYIR);
			
			if (StringUtils.isNotBlank(mbrTitle))
				query.setParameter(QUERY_PARAM_MBR_TITLE, "%" + mbrTitle.toUpperCase() + "%");

			int i = 0;
			List<Member> list = query.list();
			for (Member member : list) {
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_OID     , member.getObjid());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID      , member.getMbrId());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_TITLE   , member.getTitle());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ALO_MKK_KODU, member.getAloMkkKodu());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_IVR_CODE    , member.getIvrCode());
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_PORTAL_FLAG , member.getPortal());
				i++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	// ----------------------------------------------------------------------------------------------------------------------------------------------------------
	// ---------------------------------------------------------------------- AURORA SERVICES -------------------------------------------------------------------
	// ----------------------------------------------------------------------------------------------------------------------------------------------------------
	
	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_MEMBER_STATUS_DESC, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_MEMBER_STATUS_DESC)
	public static CSBag getMemberStatusDesc(CSBag inBag) throws CSException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mbr.objid, mbr.memberStatusDesc       ");
			queryBuilder.append("  from MemberStatusDesc mbr, MemberStatus ms ");
			queryBuilder.append(" where ms.objid = mbr.mbrStatusCodeOid       ");
			queryBuilder.append("   and ms.mbrStatusCode = :mbrStatusCode     ");
			
			Query<Object[]> query  = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_STATUS_CODE, inBag.get(PARAM_KEY_MBR_STAT_CODE).toString());
			List<Object[]> list = query.list();
		
			for (int i = 0; i < list.size(); i++) {
				Object[] row = list.get(i);
				inBag.put(PARAM_KEY_LIST, i, 0, row[0].toString());
				inBag.put(PARAM_KEY_LIST, i, 1, row[1].toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		
		return inBag;
	}
	
	// ----------------------------------------------------------------------------------------------------------------------------------------------------------
	// ---------------------------------------------------------------------- UTILITY METHODS -------------------------------------------------------------------
	// ----------------------------------------------------------------------------------------------------------------------------------------------------------
	
	/**
	 * Üye kodu,Durum kodu ve mesaj işlevi aracılığıyla üye giriş kaydını bulur
	 * 
	 * @param objid
	 * @param mbrId üye kodu
	 * @param opStat durum kodu
	 * @param msgFuncOid mesaj işlevi oidsi
	 * @return üye nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static MemberEntry getMemberEntry(String objid, String mbrId, String opStat, String msgFuncOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mbrEntry from MemberEntry mbrEntry where 1=1 ");
			
			if (StringUtils.isNotEmpty(objid))
				queryBuilder.append(" and mbrEntry.objid = :objid ");
			
			if (StringUtils.isNotEmpty(mbrId))
				queryBuilder.append(" and mbrEntry.mbrId = :mbrId ");
			
			if (StringUtils.isNotEmpty(opStat))
				queryBuilder.append(" and mbrEntry.opStat = :opStat ");
			
			if (StringUtils.isNotEmpty(msgFuncOid))
				queryBuilder.append("and mbrEntry.msgFunctionOid = :msgFunctionOid ");
			
			Query<MemberEntry> query = session.createQuery(queryBuilder.toString());
			
			if (StringUtils.isNotEmpty(objid))
				query.setParameter(QUERY_PARAM_OBJID, objid);
			
			if (StringUtils.isNotEmpty(mbrId))
				query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			
			if (StringUtils.isNotEmpty(opStat))
				query.setParameter(QUERY_PARAM_OP_STAT, opStat);
			
			if (StringUtils.isNotEmpty(msgFuncOid))
				query.setParameter(QUERY_PARAM_MSG_FUNCTION_OID, msgFuncOid);

			List<MemberEntry> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * Üye tür kodundan üye türü nesnesini bulur
	 * 
	 * @param classCode üye tür kodu
	 * @return üye türü nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static MemberClass getMemberClassFromCode(String classCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<MemberClass> query = session.createQuery("select mc from MemberClass as mc where mc.mbrClassCode = :mbrClassCode");
			query.setParameter(QUERY_PARAM_MBR_CLASS_CODE, classCode);
			List<MemberClass> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * İlgili MIC'de üye tipi takasbank olan kayıt olup olmadığı kontrol ediliyor.
	 * 
	 * @param mbrId
	 * @param micOid
	 * @param chMbrCode
	 * @param exchMbrCode
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static void validateMbrMicDef(String mbrId, String micOid, String chMbrCode, String exchMbrCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mmd from MbrMicDef mmd where  mmd.micOid =:micOid ");
			
			if (StringUtils.isEmpty(chMbrCode) && StringUtils.isEmpty(exchMbrCode))
				queryBuilder.append(" and mmd.member.memberType.mbrTypeCode =:mbrTypeCode ");
			
			if (StringUtils.isNotEmpty(chMbrCode))
				queryBuilder.append(" and mmd.chMbrCode   =:chMbrCode ");
			
			if (StringUtils.isNotEmpty(exchMbrCode))
				queryBuilder.append(" and mmd.exchMbrCode =:exchMbrCode ");
			
			Query<MbrMicDef> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MIC_OID, micOid);
			
			String errorCode = "";
			if (StringUtils.isEmpty(chMbrCode) && StringUtils.isEmpty(exchMbrCode)) {
				query.setParameter(QUERY_PARAM_MBR_TYPE_CODE, TAKAS);
				errorCode = U036_errorCode;
			}
			
			if (StringUtils.isNotEmpty(chMbrCode)) {
				query.setParameter("chMbrCode", chMbrCode);
				errorCode = U032_errorCode;
			}
			
			if (StringUtils.isNotEmpty(exchMbrCode)) {
				query.setParameter("exchMbrCode", exchMbrCode);
				errorCode = U032_errorCode;
			}
			
			List<MbrMicDef> list = query.list();
			if(!list.isEmpty()) {
				MbrMicDef mmd = list.get(0);
				if (!mmd.getMember().getMbrId().equals(mbrId))
					throw new KSPException(errorCode, "");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

	/**
	 * 
	 * @param mbrIdOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<MbrBicCode> getMbrBicCodes(String mbrIdOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<MbrBicCode> query = session.createQuery("select bic from MbrBicCode bic where bic.mbrIdOid = :mbrIdOid");
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}
	
	/**
	 * 
	 * @param mbrEntryOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<MbrBicCodeEntry> getMbrBicCodeEntries(String mbrEntryOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<MbrBicCodeEntry> query = session.createQuery("select bice from MbrBicCodeEntry bice where bice.mbrEntryOid = :mbrEntryOid ");
			query.setParameter(QUERY_PARAM_MBR_ENTRY_OID, mbrEntryOid);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}

	/***
	 * Üye statü kodundan ilgili MEMBER_STATUSES tablosu kaydını döndüren servis
	 * 
	 * @param mbrStatusCode Üye statü kodu
	 * @return MemberStatus Üye statü kodlarının ve açıklamalarının bulunduğu kayıt
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static MemberStatus getMbrStatusByStatusCode(String mbrStatusCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<MemberStatus> query = session.createQuery("select ms from MemberStatus ms where ms.mbrStatusCode=:mbrStatusCode ");
			query.setParameter(QUERY_PARAM_MBR_STATUS_CODE, mbrStatusCode);
			List<MemberStatus> list = query.list();
			if (list.size() == 1)
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static SP getMbrIssueClass(String mbrIdOid) throws KSPException {
		SP spOut = new SP();
		try {
			if (StringUtils.isBlank(mbrIdOid))
				return spOut;

			Session session = HibernateUtil.getSession();

			Query<MbrIssueClass> query = session.createQuery("select micl from MbrIssueClass as micl where micl.member.objid =:mbrIdOid");
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);

			List<MbrIssueClass> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				MbrIssueClass mbrIssueClass = list.get(i);
				spOut.put(PARAM_KEY_LIST, i, "HISSE_SENEDI", convToTrueFalse(mbrIssueClass.getHisseSenedi()));
				spOut.put(PARAM_KEY_LIST, i, "YATIRIM_FONU", convToTrueFalse(mbrIssueClass.getYatirimFonu()));
				spOut.put(PARAM_KEY_LIST, i, "BYF"         , convToTrueFalse(mbrIssueClass.getBorsaYatirimFonu()));
				spOut.put(PARAM_KEY_LIST, i, "DIBS"        , convToTrueFalse(mbrIssueClass.getDibs()));
				spOut.put(PARAM_KEY_LIST, i, "DBA"         , convToTrueFalse(mbrIssueClass.getDba()));
				spOut.put(PARAM_KEY_LIST, i, "VARANT"      , convToTrueFalse(mbrIssueClass.getVarant()));
				spOut.put(PARAM_KEY_LIST, i, "VDMK"        , convToTrueFalse(mbrIssueClass.getVdk()));
				spOut.put(PARAM_KEY_LIST, i, "TEST"        , convToTrueFalse(mbrIssueClass.getTest()));
				spOut.put(PARAM_KEY_LIST, i, "OSBA"        , convToTrueFalse(mbrIssueClass.getOzelSektorBorclanmaAraci()));
				spOut.put(PARAM_KEY_LIST, i, "DIGER"       , convToTrueFalse(mbrIssueClass.getDiger()));
				spOut.put(PARAM_KEY_LIST, i, "ELUS"        , convToTrueFalse(mbrIssueClass.getElus()));
				spOut.put(PARAM_KEY_LIST, i, "YYF"         , convToTrueFalse(mbrIssueClass.getYyf()));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * @param errCode
	 * @param orderIndex
	 * @param msgOid
	 * @param purpose
	 * @param sendRef
	 * @param sendMember
	 * @param spin SP, gonderilirse SP ile notification yapar.
	 * @param bNewTx true : executeInNewTx <br>
	 *            false : execute
	 * @throws KSPException
	 */
	public static void makeNotification(String errCode, String orderIndex, String msgOid, String purpose, String sendRef, String sendMember, SP spin, boolean bNewTx, String msgType) throws KSPException {
		if (spin == null)
			spin = new SP();
		
		spin.put(PARAM_KEY_ERROR_CODE, errCode);
		if (StringUtils.isEmpty(msgType))
			spin.put(PARAM_KEY_TYPE, KSPConstants.UYE);
		else
			spin.put(PARAM_KEY_TYPE, msgType);
		
		spin.put(PARAM_KEY_PURPOSE, purpose);
		spin.put(PARAM_KEY_MESSAGE_OID, msgOid);
		spin.put(PARAM_KEY_SENDER_MEMBER, sendMember);
		spin.put(PARAM_KEY_SENDER_REFERENCE, sendRef);
		spin.put(PARAM_KEY_ORDER_INDEX, orderIndex);
		spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		
		try {
			if (bNewTx)
				ServiceExecuter.executeInNewTx(spin);
			else
				ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Kodu verilen ülkeyi bulur.
	 * 
	 * @param countryCode ülke kodu
	 * @return ülke nesnesi
	 * @throws KSPException
	 */
	public static Country getCountry(String countryCode) throws KSPException {
		Country country = new CountryModel().findByCountryCode(countryCode);
		if (country == null)
			throw new KSPException(TM218_errorCode, "Ülke kodu tanımlı olmalıdır.");
		
		return country;
	}

	/**
	 * Üye için havuz hesapları oluşturulur
	 * 
	 * @param mbrId
	 * @param mbrClassCode
	 * @param mbrTypeCode
	 * @throws KSPException
	 */
	public static void setPoolAccounts(String mbrId, String mbrClassCode, String mbrTypeCode, String custdClass ) throws KSPException {
		try {
			if (mbrClassCode.equals(ARACI_KURULUS)) {
				
				// 32
				checkAndCreatePoolAccount(mbrId, "TEFASP", TEFASP, mbrId, HESAP_TIPI_HAMILINE, "0");
				// 66
				checkAndCreatePoolAccount(mbrId, "MRNCH", MKTR_NCCP_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
				// 67
				checkAndCreatePoolAccount(mbrId, "MRTAH", MKTR_AK_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
				// 68
				checkAndCreatePoolAccount(mbrId, "TPNCH", SKP_NCCP_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
				// 69
				checkAndCreatePoolAccount(mbrId, "TPTAH", SKP_AK_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
				// 72
				checkAndCreatePoolAccount(mbrId, "TKNCH", SKO_NCCP_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
				// 73
				checkAndCreatePoolAccount(mbrId, "TKTAH", SKO_AK_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
								
				if (mbrTypeCode.equals(ARACI_KURUM)) {
					// 12
					checkAndCreatePoolAccount(mbrId, "AKTAH", AK_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
					// 56
					checkAndCreatePoolAccount(mbrId, "AKNCH", AK_NCCP_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");

					// 13
					checkAndCreatePoolAccount(mbrId, "AKTEH", AK_TEMERRUT_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");

					// 19
					checkAndCreatePoolAccount(mbrId, "AKTEMHES", AK_TEMERRUT_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
					// 20
					checkAndCreatePoolAccount(mbrId, "AKYTLHES", YTL_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
					// 22
					checkAndCreatePoolAccount(mbrId, "AKHATAP", AK_HATA_PORTFOY_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
					// 27
					checkAndCreatePoolAccount(mbrId, "OSTH", OZEL_SEKTOR_TAHVILI_HAVUZ_HESABI, mbrId, HESAP_TIPI_NAMA, "0");
					
					// 29
					checkAndCreatePoolAccount(mbrId, "DBDEPO", DIBS_DEPO_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
					// 31
					checkAndCreatePoolAccount(mbrId, "FONDEPO", FON_DEPO_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
					// 35
					checkAndCreatePoolAccount(mbrId, "RPTAH", REPO_AK_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");
					
					// 40
					checkAndCreatePoolAccount(mbrId, "RPTEH", REPO_TEMERRUT_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");
					
					//65
					checkAndCreatePoolAccount(mbrId, "RPNCH", RP_NCCP_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
					if(custdClass.contains(CUSTD_CLASS_ELUS_SAKLAMA)) {
						
						// 59
						checkAndCreatePoolAccount(mbrId, "UPAKTAH", URUN_PIYASASI_ARACI_KURUM_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");
						
						// 60
						checkAndCreatePoolAccount(mbrId, "UPTEMHES", URUN_PIYASASI_ARACI_KURUM_TEMERRUT_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");
						
						// 61
						checkAndCreatePoolAccount(mbrId, "UPHATAP", URUN_PIYASASI_HATALI_PORTFOY_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");
						
					}
				}
				else if (mbrTypeCode.equals(BANKA)) {

					// 12
					checkAndCreatePoolAccount(mbrId, "AKTAH", AK_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
					// 56
					checkAndCreatePoolAccount(mbrId, "AKNCH", AK_NCCP_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
					// 19
					checkAndCreatePoolAccount(mbrId, "AKTEMHES", AK_TEMERRUT_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
					// 20
					checkAndCreatePoolAccount(mbrId, "AKYTLHES", YTL_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
					// 22
					checkAndCreatePoolAccount(mbrId, "AKHATAP", AK_HATA_PORTFOY_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
					// 27
					checkAndCreatePoolAccount(mbrId, "OSTH", OZEL_SEKTOR_TAHVILI_HAVUZ_HESABI, mbrId, HESAP_TIPI_NAMA, "0");
					
					// 29
					checkAndCreatePoolAccount(mbrId, "DBDEPO", DIBS_DEPO_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
					// 31
					checkAndCreatePoolAccount(mbrId, "FONDEPO", FON_DEPO_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
					// 35
					checkAndCreatePoolAccount(mbrId, "RPTAH", REPO_AK_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");

					// 40
					checkAndCreatePoolAccount(mbrId, "RPTEH", REPO_TEMERRUT_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");
					
					//65
					checkAndCreatePoolAccount(mbrId, "RPNCH", RP_NCCP_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
					if(custdClass.contains(CUSTD_CLASS_ELUS_SAKLAMA)) {
						
						// 59
						checkAndCreatePoolAccount(mbrId, "UPAKTAH", URUN_PIYASASI_ARACI_KURUM_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");
						
						// 60
						checkAndCreatePoolAccount(mbrId, "UPTEMHES", URUN_PIYASASI_ARACI_KURUM_TEMERRUT_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");
						
						// 61
						checkAndCreatePoolAccount(mbrId, "UPHATAP", URUN_PIYASASI_HATALI_PORTFOY_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");
						
					}
					
				}
				else if (mbrTypeCode.equals(PORTFOY_YONETIM_SIRKETI)) {
					// 20
					checkAndCreatePoolAccount(mbrId, "AKYTLHES", YTL_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");

					// 27
					checkAndCreatePoolAccount(mbrId, "OSTH", OZEL_SEKTOR_TAHVILI_HAVUZ_HESABI, mbrId, HESAP_TIPI_NAMA, "0");
					
					// 29
					checkAndCreatePoolAccount(mbrId, "DBDEPO", DIBS_DEPO_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
				}
				else if (mbrTypeCode.equals(KATILIM_BANKASI)) {
					// 27
					checkAndCreatePoolAccount(mbrId, "OSTH", OZEL_SEKTOR_TAHVILI_HAVUZ_HESABI, mbrId, HESAP_TIPI_NAMA, "0");

					// 29
					checkAndCreatePoolAccount(mbrId, "DBDEPO", DIBS_DEPO_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");

					// 31
					checkAndCreatePoolAccount(mbrId, "FONDEPO", FON_DEPO_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");

					if (custdClass.contains(CUSTD_CLASS_ELUS_SAKLAMA)) {

						// 59
						checkAndCreatePoolAccount(mbrId, "UPAKTAH", URUN_PIYASASI_ARACI_KURUM_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");

						// 60
						checkAndCreatePoolAccount(mbrId, "UPTEMHES", URUN_PIYASASI_ARACI_KURUM_TEMERRUT_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");

						// 61
						checkAndCreatePoolAccount(mbrId, "UPHATAP", URUN_PIYASASI_HATALI_PORTFOY_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");

					}

				}
			}
			
			else if (mbrClassCode.equals(DIGER)) {

				if (mbrTypeCode.equals(TAKAS)) {
					// 14
					checkAndCreatePoolAccount(mbrId, "TBTAH", TAKASBANK_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");

					// 15
					checkAndCreatePoolAccount(mbrId, "TBTEH", TAKASBANK_TEMERRUT_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");

					// 20
					checkAndCreatePoolAccount(mbrId, "AKYTLHES", YTL_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");

					// 21
					checkAndCreatePoolAccount(mbrId, "TBOPH", TAKASBANK_OHSP_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");

					// 28
					checkAndCreatePoolAccount(mbrId, "OTH", TAKASBANK_OZEL_SEKTOR_TAHVILI_TAKAS_HAVUZU, mbrId, HESAP_TIPI_NAMA, "0");

					// 29
					checkAndCreatePoolAccount(mbrId, "DBDEPO", DIBS_DEPO_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
					
				}
				else if (mbrTypeCode.equals(TCMB)) {

					// 29
					checkAndCreatePoolAccount(mbrId, "DBDEPO", DIBS_DEPO_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
				}
			}
			else if (mbrClassCode.equals(IHRACCI)) {

				// 17
				checkAndCreatePoolAccount(mbrId, "IHRACH", IHRACCI_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
				
				// 18
				checkAndCreatePoolAccount(mbrId, "IHRACSAT", IHRACCI_STLBLR_PYLR_HSB, mbrId, HESAP_TIPI_HAMILINE, "0");
				
				// 23
				checkAndCreatePoolAccount(mbrId, "KAYDBOH", KAYDI_BILINMEYEN_ORTAK_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
				
				// 24
				checkAndCreatePoolAccount(mbrId, "FZKBOH", FIZIKI_BILINMEYEN_ORTAK_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");

			}
			
			else if (mbrClassCode.equals(MBR_CLASS_EKK) && mbrTypeCode.equals(LISANSLI_DEPO_ISLETMESI)) {
				// 43
				checkAndCreatePoolAccount(mbrId, "LDH", LISANSLI_DEPO_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "0");
			}
			
			else if (mbrClassCode.equals(MBR_CLASS_EKK) && mbrTypeCode.equals(UPAK) && custdClass.contains(CUSTD_CLASS_ELUS_SAKLAMA)) {
				
				// 59
				checkAndCreatePoolAccount(mbrId, "UPAKTAH", URUN_PIYASASI_ARACI_KURUM_TAKAS_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");
				
				// 60
				checkAndCreatePoolAccount(mbrId, "UPTEMHES", URUN_PIYASASI_ARACI_KURUM_TEMERRUT_HAVUZ_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");
				
				// 61
				checkAndCreatePoolAccount(mbrId, "UPHATAP", URUN_PIYASASI_HATALI_PORTFOY_HESABI, mbrId, HESAP_TIPI_HAMILINE, "1");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Talimat oluşturur.
	 * 
	 * @param date, sdrMbrOid,rcvMbrOid,sdrAccOid,rcvAccOid, sdrSubAccOid, rcvSubAccOid, isinMicOid, addDefCodeOid, amount, instCode, msgIdOid, msgSeqNo
	 * @return
	 * @throws DaoException 
	 * @throws Exception
	 */
	public static SP createInstruction(String date, String sdrMbrOid, String rcvMbrOid, String sdrAccOid, String rcvAccOid, String sdrSubAccOid,
	        String rcvSubAccOid, String isinMicOid, String addDefCodeOid, BigDecimal amount, String instCode, String msgIdOid, String msgSeqNo) throws KSPException, DaoException {
		
		BigDecimal talimatId = HibernateUtil.getSequenceValue(KSPConstants.SEQ_INSTRUCTION_ID);
		
		MKKDateTime startDate = new MKKDateTime(true);
		MKKDateTime valorDate = new MKKDateTime(date);
		if (MKKDateTimeUtil.isBeforeDate(startDate, valorDate))
			startDate = valorDate;
		
		String startDateStr = startDate.toDateString();

		SP instSp = new SP();
		instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instSp.put(PARAM_KEY_MKK_INST_CODE, instCode);
		instSp = ServiceExecuter.execute(instSp);
		String instCodeOid = instSp.getAsString(PARAM_KEY_MKK_INST_CODE_OID);

		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
		spIn.put(PARAM_KEY_MKK_INST_ID, talimatId);
		spIn.put(PARAM_KEY_MKK_INST_SEQ_NO, Integer.toString(1));
		spIn.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
		spIn.put(PARAM_KEY_MKK_INST_DATE, new MKKDateTime(true).toDateString());
		spIn.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, addDefCodeOid);
		spIn.put(PARAM_KEY_MKK_INST_STATUS, KSPConstants.ANLIK);
		spIn.put(PARAM_KEY_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
		spIn.put(PARAM_KEY_MKK_INST_AMOUNT, amount);
		spIn.put(PARAM_KEY_MKK_INST_REMAINDER, amount);
		spIn.put(PARAM_KEY_MKK_INST_START_DATE, startDateStr);
		spIn.put(PARAM_KEY_MKK_INST_START_TIME, DEFAULT_INST_START_TIME);
		spIn.put(PARAM_KEY_MKK_INST_END_DATE, startDateStr);
		spIn.put(PARAM_KEY_MKK_INST_END_TIME, DEFAULT_INST_END_TIME);
		spIn.put(PARAM_KEY_MKK_INST_PIECED, KSPConstants.HAYIR);
		spIn.put(PARAM_KEY_MKK_INST_PRIORITY, new BigDecimal("50"));
		spIn.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, sdrMbrOid);
		spIn.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, rcvMbrOid);
		spIn.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, sdrAccOid);
		spIn.put(PARAM_KEY_MKK_INST_TO_ACC_OID, rcvAccOid);
		spIn.put(PARAM_KEY_MKK_INST_ISINMIC_OID, isinMicOid);
		spIn.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, sdrSubAccOid);
		spIn.put(PARAM_KEY_MKK_INST_TO_SUB_OID, rcvSubAccOid);
		spIn.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, new BigDecimal("0"));
		if (!msgSeqNo.equals(""))
			spIn.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, msgSeqNo);
		else
			spIn.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, "0");
		
		spIn.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);

		return ServiceExecuter.executeInNewTx(spIn);
	}

	/**
	 * EFT kodu aracılığıyla banka bilgisini bulur
	 * 
	 * @param eftCode eft Kodu
	 * @return banka nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static Bank getBankByCode(String eftCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<Bank> query = session.createQuery("select bank from Bank bank where bank.bankCode=:eftCode ");
			query.setParameter(QUERY_PARAM_EFT_CODE, eftCode);
			List<Bank> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * EFT kodu ve şube kodu aracılığıyla şube bilgisini bulur
	 * 
	 * @param eftCode EFT kodu
	 * @param branchCode şube kodu
	 * @return şube nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static BankBranch getBankBranchByCode(String eftCode, String branchCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<BankBranch> query = session.createQuery("select branch from BankBranch branch where branch.bank.bankCode = :eftCode and branch.branchCode = :branchCode");
			query.setParameter(QUERY_PARAM_EFT_CODE, eftCode);
			query.setParameter(QUERY_PARAM_BRANCH_CODE, branchCode);
			List<BankBranch> list = query.list();
			
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * 
	 * @param mbrIdOid
	 * @param opStat
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static SP getAuthContactInf(String mbrIdOid, String opStat) throws KSPException {
		SP outBag = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select authContactInf from MbrAuthContacts authContactInf ");
			queryBuilder.append(" where authContactInf.mbrIdOid = :mbrIdOid                ");
			queryBuilder.append("   and authContactInf.opStat = :opStat                    ");
			queryBuilder.append(" order by authReference                                   ");
			
			Query<MbrAuthContacts> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			query.setParameter(QUERY_PARAM_OP_STAT   , opStat);

			int i= 0;
			List<MbrAuthContacts> list = query.list();
			for (MbrAuthContacts authContactInf : list) {
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID    , authContactInf.getMbrIdOid());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_FIRST_NAME, authContactInf.getFirstName());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_SURNAME   , authContactInf.getSurName());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_TITLE     , authContactInf.getTitle());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_COM_TYPE  , authContactInf.getCommunicationType());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_TEL       , authContactInf.getTel());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_EMAIL     , authContactInf.getEmail());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_REF       , authContactInf.getAuthReference());
				i++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outBag;
	}

	@SuppressWarnings("unchecked")
	public static SP getMbrIpAdresses(String mbrIdOid, String opStat) throws KSPException {
		SP outBag = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String sql = "select mbrIpAdress from MbrIPAdresses mbrIpAdress where mbrIpAdress.mbrIdOid = :mbrIdOid and mbrIpAdress.opStat = :opStat ";
			Query<MbrIPAdresses> query = session.createQuery(sql);
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			query.setParameter(QUERY_PARAM_OP_STAT   , opStat);

			int i = 0;
			List<MbrIPAdresses> list = query.list();
			for (MbrIPAdresses mbrIpAdress : list) {
				outBag.put(PARAM_KEY_LIST, i, "BAG_TURU", mbrIpAdress.getConnectionType());
				outBag.put(PARAM_KEY_LIST, i, "IP_NUM", mbrIpAdress.getIpNumber());
				outBag.put(PARAM_KEY_LIST, i, "TARIH", mbrIpAdress.getStartingDate());
				outBag.put(PARAM_KEY_LIST, i, "OID", mbrIpAdress.getObjid());
				outBag.put(PARAM_KEY_LIST, i, "REF", mbrIpAdress.getIpReference());
				i++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outBag;
	}

	/**
	 * Referans numarasına ait AUTH_CONTACT_INF tablosundaki kayıt bulunur.
	 * 
	 * @param session
	 * @param refno referans numarası
	 * @param opstat
	 * @return AUTH_CONTACT_INF nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static MbrAuthContacts getAuthContactInfByRef(String refNo, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select authContact from MbrAuthContacts as authContact ");
			queryBuilder.append("where authContact.authReference =:referenceNo          ");
			queryBuilder.append("  and authContact.opStat =:opStat                      ");
			
			Query<MbrAuthContacts> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_REFERENCE_NO, refNo);
			query.setParameter(QUERY_PARAM_OP_STAT     , opStat);
			List<MbrAuthContacts> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	@SuppressWarnings("unchecked")
	public static MbrIPAdresses getMbrIpAddByRef(String refNo, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ip from MbrIPAdresses as ip  ");
			queryBuilder.append(" where ip.ipReference =:referenceNo ");
			queryBuilder.append("   and ipReference.opStat =:opStat  ");
					
			Query<MbrIPAdresses> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_REFERENCE_NO, refNo);
			query.setParameter(QUERY_PARAM_OP_STAT     , opStat);
			List<MbrIPAdresses> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * Verilen Kullanıcı Koduna göre MBR_USERS tablosundan ilgili kaydı getirir.
	 * 
	 * @param userCode
	 * @return MbrUser
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public static final MbrUser getDefinedUser(String userCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<MbrUser> query = session.createQuery("select user from MbrUser as user where user.mbrUsercode =:userCode");
			query.setParameter(QUERY_PARAM_USER_CODE, userCode);

			List<MbrUser> list = query.list();
			if (list.size() == 1)
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	public static boolean hasMbrEntFeeNotifEntries(String mbrIdOid, String opStat, String opType) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mbrEnt from MbrEntFeeNotifEntry mbrEnt ");
			queryBuilder.append(" where mbrEnt.mbrIdOid = :mbrIdOid ");
			queryBuilder.append("   and mbrEnt.opStat   = :opStat   ");
			queryBuilder.append("   and mbrEnt.opType   = :opType   ");
			
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			query.setParameter(QUERY_PARAM_OP_STAT   , opStat);
			query.setParameter(QUERY_PARAM_OP_TYPE   , opType);
		
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	/**
	 * Sektör kodu aracılığıyla sektör bilgilerini bulur.
	 * 
	 * @param sectorCode sektör kodu
	 * @return sektör nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static Sector getSector(String sectorCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<Sector> query = session.createQuery("select s from Sector s where s.sectorCode = :sectorCode");
			query.setParameter(QUERY_PARAM_SECTOR_CODE, sectorCode);
			List<Sector> list = query.list();

			if(!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return null;
	}

	/**
	 * Sektör ve alt sektör kodu aracılığıyla alt sektörü bulur.
	 * 
	 * @param subSectorCode alt sektör kodu
	 * @return alt sektör nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static SubSector getSubSector(String sectorCode, String subSectorCode) throws KSPException {
		try {
			// bu alan integer gelmeli kontrol ediliyor.
			Integer.parseInt(subSectorCode); 

			Session session = HibernateUtil.getSession();
			Query<SubSector> query = session.createQuery("select sub from SubSector sub where sub.sector.sectorCode = :sectorCode and sub.subSectorCode = :subSectorCode");
			query.setParameter(QUERY_PARAM_SECTOR_CODE    , sectorCode);
			query.setParameter(QUERY_PARAM_SUB_SECTOR_CODE, Short.valueOf(subSectorCode));
			List<SubSector> list = query.list();

			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * FinanceCode bilgisi ile ilgili kaydın bilgilerini döner
	 * 
	 * @param financeCode
	 * @return banka nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static FinanceCode getFinanceCodeByCodeOrOid(String financeCode, String financeCodeOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			if (!StringUtils.isEmpty(financeCode)) {
				Query<FinanceCode> query = session.createQuery("select finance from  FinanceCode finance where finance.financeCode = :code ");
				query.setParameter(QUERY_PARAM_CODE, financeCode);

				List<FinanceCode> list = query.list();
				if (!list.isEmpty())
					return list.get(0);
			}
			else if (!StringUtils.isEmpty(financeCodeOid))
				return session.get(FinanceCode.class, financeCodeOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static boolean checkTurkishCharacters(String str) {
		char[] turkishChar = { 'ç', 'Ç', 'ğ', 'Ğ', 'İ', 'ı', 'ö', 'Ö', 'ş', 'Ş', 'ü', 'Ü' };

		for (int k = 0; k < str.length(); k++) {
			for (int j = 0; j < turkishChar.length; j++) {
				if (str.charAt(k) == turkishChar[j]) {
					return true;
				}
			}
		}
		
		return false;
	}

	public static void controlNewMember(SP spIn, MemberClass mClass, MemberType mType, String mSectorCodeOid, String mSubSectorCodeOid, BankBranch emktBranch, BankBranch mkkBranch) throws KSPException {
		String mbrId = spIn.getAsString(PARAM_KEY_MBR_ID);
		String opMbrId = spIn.getAsString(PARAM_KEY_OP_MBR_ID);
		String ivrCode = spIn.getAsString(PARAM_KEY_IVR_CODE);
		
		if (mClass == null)
			throw new KSPException(U014_errorCode, "Üye türü tanımlı olmalıdır.");

		if (mType == null)
			throw new KSPException(U014_errorCode, "Üye tipi tanımlı olmalıdır.");

		if (StringUtils.isEmpty(mSectorCodeOid))
			throw new KSPException(U017_errorCode, "Sektör tanımlı olmalıdır.");

		if (StringUtils.isEmpty(mSubSectorCodeOid))
			throw new KSPException(U017_errorCode, "Alt sektör tanımlı olmalıdır.");

		if (null != emktBranch && isBranchCodeUsed(mbrId, null, emktBranch))
			throw new KSPException(U074_errorCode, U074_ERROR_DESC);

		if (null != mkkBranch && isBranchCodeUsed(mbrId, mkkBranch, null))
			throw new KSPException(U072_errorCode, U074_ERROR_DESC);

		if (getMember("", "", "", ivrCode, "", "", "") != null)
			throw new KSPException(U068_errorCode, "Girilen IVR üye tanımı sistemde tanımlı olmaMAlıdır.");

		if (!opMbrId.equals("") && getMember(opMbrId) == null)
			throw new KSPException(U056_errorCode, "Ortak işlem yapan üye kodu sistemde tanımlı olmalıdır.");
	}

	public static void controlUpdateMember(SP spIn, Member member, MemberClass mClass, MemberType mType, String mSectorOid, String mSubSectorOid, BankBranch emktBranch, BankBranch mkkBranch) throws KSPException {

		String mbrId        = spIn.getAsString(PARAM_KEY_MBR_ID);
		String opMbrId      = spIn.getAsString(PARAM_KEY_OP_MBR_ID);
		String aloMkkKodu   = spIn.getAsString(PARAM_KEY_ALO_MKK_KODU);
		String ivrCode      = spIn.getAsString(PARAM_KEY_IVR_CODE);
		String tradeRegDate = spIn.getAsStringNotFound(PARAM_KEY_TRD_REG_DATE);

		if (mClass == null)
			throw new KSPException(U014_errorCode, "Üye türü tanımlı olmalıdır.");

		if (mType == null)
			throw new KSPException(U014_errorCode, "Üye tipi tanımlı olmalıdır.");

		if (StringUtils.isEmpty(mSectorOid))
			throw new KSPException(U017_errorCode, "Sektör tanımlı olmalıdır.");

		if (StringUtils.isEmpty(mSubSectorOid))
			throw new KSPException(U017_errorCode, "Alt sektör tanımlı olmalıdır.");

		if (opMbrId.equals("") || getMember(opMbrId) == null)
			throw new KSPException(U056_errorCode, "Ortak işlem yapan üye kodu sistemde tanımlı olmalıdır.");

		String mbrAloMkkKodu = null != member.getAloMkkKodu() ? member.getAloMkkKodu() : "";
		if (!mbrAloMkkKodu.equals(aloMkkKodu) && getMember("", "", aloMkkKodu, "", "", "", "") != null)
			throw new KSPException(U045_errorCode, "Üye AloMKK kodu sistemde daha önce tanımlanmış olmamalıdır.");

		if (null != emktBranch && isBranchCodeUsed(mbrId, null, emktBranch))
			throw new KSPException(U074_errorCode, U074_ERROR_DESC);

		if (null != mkkBranch && isBranchCodeUsed(mbrId, mkkBranch, null))
			throw new KSPException(U072_errorCode, U074_ERROR_DESC);

		String mbrIvrCode = null != member.getIvrCode() ? member.getIvrCode() : "";
		if (!mbrIvrCode.equals(ivrCode) && getMember("", "", "", ivrCode, "", "", "") != null)
			throw new KSPException(U068_errorCode, "Girilen IVR üye tanımı sistemde tanımlı olmaMAlıdır.");

		if (tradeRegDate != null && !("".equals(tradeRegDate))) {
			String mbrTrdRegDate = null != member.getTrdRegDate() ? member.getTrdRegDate() : "";
			if (!mbrTrdRegDate.equals(tradeRegDate) && !(MKKDateTimeUtil.isBeforeDate(new MKKDateTime(tradeRegDate), new MKKDateTime(true))))
				throw new KSPException(U078_errorCode, "Ticaret sicil tarihi, güncel tarihten küçük olmalıdır.");
		}

		if (member.getMemberClass().getMbrClassCode().equals(IHRACCI)
		        && !mClass.getMbrClassCode().equals(IHRACCI)
		        && memberHasIsin(member.getObjid())) {
			throw new KSPException(U051_errorCode, "İhraçcı üyenin üzerinde herhangi bir ısın tanımlı olmamalıdır.");
		}

		if (!member.getMemberClass().equals(mClass) && hasMemberNonAutoAccount(member.getMbrId()))
			throw new KSPException(U019_errorCode, "Üye türü güncellemesi için üye adına tanımlı hiçbir hesap olmamalıdır.");
	}

	public static void controlDeleteMember(Member member) throws KSPException {
		if (member == null)
			throw new KSPException(U001_errorCode, "İşlemleri yapan üye kodu sistemde tanımlı olmalıdır.");

		// İhraçcı üye silinecek ise ISIN tanımlanmaımş olmalıdır
		if (member.getMemberClass().getMbrClassCode().equals(IHRACCI) && memberHasIsin(member.getObjid()))
			throw new KSPException(U051_errorCode, "İhraçcı üyenin üzerinde herhangi bir ISIN tanımlı olmamalıdır.");

		// Uyenin hesabi var mi yok mu kontrolu
		if (hasMemberNonAutoAccount(member.getMbrId()))
			throw new KSPException(U019_errorCode, "Üyeyi silebilmek için üye adına tanımlı hiçbir hesap olmamalıdır.");

		// Uyeye kiymet tanimlanip tanimlanmadigini kontrol et
		if (isDefinedIsinMicExists(member.getObjid()))
			throw new KSPException(BUS0_errorCode, "Üyenin adına tanımlı menkul kıymet olduğu için üyeyi silemezsiniz. Öncelikle üyeye ait menkul kıymet tanımlarını silmelisiniz.");

		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spIn.put(PARAM_KEY_MBR_ID_OID, member.getObjid());
		spIn.put(PARAM_KEY_GET_ALL_BALANCES, "");
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey(PARAM_KEY_EXIST))
			throw new KSPException(U020_errorCode, "Üye koduna ait, herhangi bir bakiye olmamalıdır.");
	}

	/**
	 * 0/1 değerini Y/N a dönüştürür
	 * 
	 * @param oneOrZero
	 * @return Y/N
	 */
	public static String convToYesNo(String oneOrZero) {
		if (oneOrZero == null)
			return "N";
		
		if (oneOrZero.equals("1"))
			return "Y";
		else
			return "N";
	}

	/**
	 * Yes/No değerini true/false a dönüştürür 
	 * 
	 * @param trueOrFalse
	 * @return
	 */
	public static boolean convToTrueFalse(String trueOrFalse) {
		if (trueOrFalse == null)
			return false;
		
		return trueOrFalse.equals("Y");
	}

	/**
	 * Yes/No değerini 1/0 a dönüştürür 
	 * 
	 * @param yesOrNo
	 * @return
	 */
	public static String convToZeroOne(String yesOrNo) {
		if (yesOrNo == null)
			return null;
		
		if (yesOrNo.equals("Y"))
			return "1";
		else
			return "0";
	}

	/**
	 * Gönderen aracılığıyla kullanıcı tipini bulur.
	 * 
	 * @param sender gönderen
	 * @return kullanıcı tipi
	 * @throws KSPException
	 */
	public static SP getDefinedUserSP(String sender) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		spIn.put(PARAM_KEY_USER_CODE, sender);
		return ServiceExecuter.execute(spIn);
	}
	
	/**
	 * 
	 * @param userOid
	 * @return
	 * @throws KSPException
	 */
	public static String getDefinedUserCode(String userOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		spIn.put(PARAM_KEY_USER_OID, userOid);
		return ServiceExecuter.execute(spIn).getAsString(PARAM_KEY_USERCODE);
	}

	/**
	 * Yetki Kontrolü Yapar
	 * 
	 * @param purpose
	 * @param sender
	 * @param senderMember
	 * @param messageType
	 * @param channel
	 * @return
	 * @throws KSPException
	 */
	public static SP createMessage(String purpose, String sender, String senderMember, String messageType, String channel) throws KSPException {
		SP message = new SP();
		message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
		message.put(PARAM_KEY_RECEIVER, KSPConstants.MKK_CODE);
		message.put(PARAM_KEY_SENDER, sender);
		message.put(PARAM_KEY_SENDER_MEMBER, senderMember);
		message.put(PARAM_KEY_PREPARATION_DATE, new MKKDateTime(true).toDateString());
		message.put(PARAM_KEY_RECEIVED_DATE, new MKKDateTime(true).toDateString());
		message.put(PARAM_KEY_SENDER_REFERENCE, "");
		message.put(PARAM_KEY_PURPOSE, purpose);
		message.put(PARAM_KEY_VERSION, KSPConstants.VERSION);
		message.put(PARAM_KEY_TYPE, messageType);
		message.put(PARAM_KEY_MSG_CHANNEL, channel);
		message.put(PARAM_KEY_XML, "No SmartCard is present");
		message.put(PARAM_KEY_SIGN, "");

		try {
			SP spout = ServiceExecuter.execute(message);
			message.put(PARAM_KEY_MESSAGE_ID, spout.getAsString(PARAM_KEY_MESSAGE_ID));
			message.put(PARAM_KEY_MESSAGE_OID, spout.getAsString(PARAM_KEY_MESSAGE_OID));
			message.put(PARAM_KEY_SENDER_TYPE, spout.getAsString(PARAM_KEY_SENDER_TYPE));
			message.put(PARAM_KEY_MSG_FUNCTION_OID, spout.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
		}
		catch (KSPException e1) {
			ExceptionHandler.throwException(e1);
		}
		
		return message;
	}

	/**
	 * Mesaj fonksiyonu kodu değeri ile mesaj fonksiyonunun oid degeri döndürür
	 * 
	 * @param session
	 * @param msgFuncCode, msgFuncOid
	 * @return SP
	 * @throws KSPException
	 */
	public static String getMessageFunctionCode(String msgFuncOid) throws KSPException {
		SP msgFuncSP = new SP();
		msgFuncSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		msgFuncSP.put(PARAM_KEY_MSG_FUNC_OID, msgFuncOid);

		return ServiceExecuter.execute(msgFuncSP).getAsString(PARAM_KEY_MSG_FUNC_CODE);
	}

	/**
	 *  Mesaj fonksiyonu oid değeri ile mesaj fonksiyonunun kodu degeri döndürür
	 * 
	 * @param session
	 * @param msgFuncCode, msgFuncOid
	 * @return SP
	 * @throws KSPException
	 */
	public static String getMessageFunctionOid(String msgFuncCode) throws KSPException {
		SP msgFuncSP = new SP();
		msgFuncSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		msgFuncSP.put(PARAM_KEY_MSG_FUNC_CODE, msgFuncCode);
		
		return ServiceExecuter.execute(msgFuncSP).getAsString(PARAM_KEY_MSG_FUNC_OID);
	}
	
	/**
	 * 
	 * @param spIn
	 * @param member
	 * @param purpose
	 * @param newMbrId
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static void notifPortalParamsForAcl(SP spIn, Member member, String purpose, String newMbrId) throws KSPException {
		try {
			int index = 0;
		
			List<MbrBicCode> bicList = getMbrBicCodes(member.getObjid());
			for (int i = 0; i < bicList.size(); i++) {
				MbrBicCode bic = bicList.get(i);
				spIn.put(MemberConstants.ACL_PARAM_MBR_NOTES, i, MemberConstants.BIC_PARAM_BIC_CODE, bic.getBicCode());
				spIn.put(MemberConstants.ACL_PARAM_MBR_NOTES, i, MemberConstants.BIC_PARAM_CB_FLAG , bic.getCbFlag());
				spIn.put(MemberConstants.ACL_PARAM_MBR_NOTES, i, MemberConstants.BIC_PARAM_OBJID   , bic.getObjid());
			}
			
			if (null != member.getMbrNotes()) {
				MbrNote mNote;
				Iterator<MbrNote> mbrNoteIterator = member.getMbrNotes().iterator();

				while (mbrNoteIterator.hasNext()) {
					mNote = mbrNoteIterator.next();
					spIn.put(MemberConstants.ACL_PARAM_MBR_NOTES, index, "noteDate", mNote.getNoteDate());
					spIn.put(MemberConstants.ACL_PARAM_MBR_NOTES, index, "noteText", mNote.getNoteText());
					spIn.put(MemberConstants.ACL_PARAM_MBR_NOTES, index, "objId"   , mNote.getObjid());
					index++;
				}
			}
			
			if (null != member.getMbrMicDefs()) {
				index = 0;
				MbrMicDef mbrMicDef;
				
				Iterator<MbrMicDef> mbrMicDefIterator = member.getMbrMicDefs().iterator();
				
				while (mbrMicDefIterator.hasNext()) {
					mbrMicDef = mbrMicDefIterator.next();
					spIn.put(MemberConstants.ACL_PARAM_MBR_MIC_DEFS, index, "chMbrCode"  , mbrMicDef.getChMbrCode());
					spIn.put(MemberConstants.ACL_PARAM_MBR_MIC_DEFS, index, "exchMbrCode", mbrMicDef.getExchMbrCode());
					spIn.put(MemberConstants.ACL_PARAM_MBR_MIC_DEFS, index, "objId"      , mbrMicDef.getObjid());
					spIn.put(MemberConstants.ACL_PARAM_MBR_MIC_DEFS, index, "micObjId"   , mbrMicDef.getMicOid());
					index++;
				}
			}
			
			if (null != member.getMbrIssueClass()) {
				index = 0;
				MbrIssueClass mbrIssueClass;
				StringBuilder issueClassBuilder = new StringBuilder();
				
				Iterator<MbrIssueClass> mbrIssueClassIterator = member.getMbrIssueClass().iterator();
				
				while (mbrIssueClassIterator.hasNext()) {
					mbrIssueClass = mbrIssueClassIterator.next();
					spIn.put(MemberConstants.ACL_PARAM_ISSUE_CLASSES, index, "HISSE_SENEDI", convToTrueFalse(mbrIssueClass.getHisseSenedi()));
					spIn.put(MemberConstants.ACL_PARAM_ISSUE_CLASSES, index, "YATIRIM_FONU", convToTrueFalse(mbrIssueClass.getYatirimFonu()));
					spIn.put(MemberConstants.ACL_PARAM_ISSUE_CLASSES, index, "BYF"   , convToTrueFalse(mbrIssueClass.getBorsaYatirimFonu()));
					spIn.put(MemberConstants.ACL_PARAM_ISSUE_CLASSES, index, "DIBS"  , convToTrueFalse(mbrIssueClass.getDibs()));
					spIn.put(MemberConstants.ACL_PARAM_ISSUE_CLASSES, index, "DBA"   , convToTrueFalse(mbrIssueClass.getDba()));
					spIn.put(MemberConstants.ACL_PARAM_ISSUE_CLASSES, index, "VARANT", convToTrueFalse(mbrIssueClass.getVarant()));
					spIn.put(MemberConstants.ACL_PARAM_ISSUE_CLASSES, index, "VDMK"  , convToTrueFalse(mbrIssueClass.getVdk()));
					spIn.put(MemberConstants.ACL_PARAM_ISSUE_CLASSES, index, "TEST"  , convToTrueFalse(mbrIssueClass.getTest()));
					spIn.put(MemberConstants.ACL_PARAM_ISSUE_CLASSES, index, "OSBA"  , convToTrueFalse(mbrIssueClass.getOzelSektorBorclanmaAraci()));
					spIn.put(MemberConstants.ACL_PARAM_ISSUE_CLASSES, index, "DIGER" , convToTrueFalse(mbrIssueClass.getDiger()));
					spIn.put(MemberConstants.ACL_PARAM_ISSUE_CLASSES, index, "ELUS"  , convToTrueFalse(mbrIssueClass.getElus()));
					spIn.put(MemberConstants.ACL_PARAM_ISSUE_CLASSES, index, "YYF"   , convToTrueFalse(mbrIssueClass.getYyf()));
					index++;
					
					// Empty Builder
					issueClassBuilder.setLength(0);
					
					if (convToTrueFalse(mbrIssueClass.getHisseSenedi()))
						issueClassBuilder.append("HISSE_SENEDI-");
					if (convToTrueFalse(mbrIssueClass.getYatirimFonu()))
						issueClassBuilder.append("YATIRIM_FONU-");
					if (convToTrueFalse(mbrIssueClass.getBorsaYatirimFonu()))
						issueClassBuilder.append("BYF-");
					if (convToTrueFalse(mbrIssueClass.getDibs()))
						issueClassBuilder.append("DIBS-");
					if (convToTrueFalse(mbrIssueClass.getDba()))
						issueClassBuilder.append("DBA-");
					if (convToTrueFalse(mbrIssueClass.getVarant()))
						issueClassBuilder.append("VARANT-");
					if (convToTrueFalse(mbrIssueClass.getVdk()))
						issueClassBuilder.append("VDMK-");
					if (convToTrueFalse(mbrIssueClass.getTest()))
						issueClassBuilder.append("TEST-");
					if (convToTrueFalse(mbrIssueClass.getOzelSektorBorclanmaAraci()))
						issueClassBuilder.append("OSBA-");
					if (convToTrueFalse(mbrIssueClass.getDiger()))
						issueClassBuilder.append("DIGER-");
					if (convToTrueFalse(mbrIssueClass.getElus()))
						issueClassBuilder.append("ELUS-");
					if (convToTrueFalse(mbrIssueClass.getYyf()))
						issueClassBuilder.append("YYF-");
					
					spIn.put("issueClassText", issueClassBuilder.toString());
				}
			}
			
			spIn.remove(PARAM_KEY_MSG_FUNCTION_OID);
			spIn.remove(PARAM_KEY_PURPOSE);
			spIn.remove(PARAM_KEY_TYPE);
			spIn.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
			spIn.put(PARAM_KEY_TYPE, KSPConstants.UYE);
			spIn.put(PARAM_KEY_PURPOSE, purpose);
			
			spIn.put("mkkBankBranchCode", null != member.getMkkBankBrach() ? member.getMkkBankBrach().getBranchCode() : "");
			spIn.put("countryCode", null != member.getCountryCodeOid() ? member.getCountryCodeOid() : "");
			spIn.put("emktBankBranchCode", null != member.getEmktBankBrach() ? member.getEmktBankBrach().getBranchCode() : "");
			spIn.put("emktBankCode", null != member.getEmktBank() ? member.getEmktBank().getBankCode() : "");
			spIn.put("financeCode", null != member.getFinanceCodeOid() ? member.getFinanceCodeOid() : "");
			spIn.put("gmAppDate", null != member.getGtbDate() ? new MKKDateTime(member.getGtbDate()).toString() : "");
			spIn.put("gmNo", null != member.getGtbNo() ? member.getGtbNo() : "");
			spIn.put("gkDate", null != member.getGkDate() ? new MKKDateTime(member.getGkDate()).toString() : "");
			spIn.put("gtbDate", null != member.getGtbDate() ? new MKKDateTime(member.getGtbDate()).toString() : "");
			spIn.put("gtbNo", null != member.getGtbNo() ? member.getGtbNo() : "");
			spIn.put("ivrCode", null != member.getIvrCode() ? member.getIvrCode() : "");
			spIn.put("mbrId", member.getMbrId());
			spIn.put("mbrClassCode", member.getMemberClass().getMbrClassCode());
			spIn.put("mbrTypeCode", member.getMemberType().getMbrTypeCode());
			spIn.put("mbrStatusCode", member.getMemberStatus().getMbrStatusCode());
			spIn.put("mbrStatusDescOid", member.getMemberStatusDesc().getObjid());
			spIn.put("mersis", null != member.getMersisCode() ? member.getMersisCode() : "");
			spIn.put("aloMkkCode", null != member.getAloMkkKodu() ? member.getAloMkkKodu() : "");
			spIn.put("mkkRequestDate", null != member.getMkkRegDate() ? new MKKDateTime(member.getMkkRegDate()).toString() : "");
			spIn.put("mksMemberOid", member.getObjid());
			spIn.put("mksRequestDate", null != member.getMkkRegDate() ? new MKKDateTime(member.getMkkRegDate()).toString() : "");
			spIn.put("mbrOpStat", member.getMbrOpStat());
			spIn.put("ostVersion", member.getOstVersion());
			spIn.put("outgoingDate", null != member.getOutgoingDate() ? new MKKDateTime(member.getOutgoingDate()).toString() : "");
			spIn.put("outgoingNo", null != member.getOutgoingNo() ? member.getOutgoingNo() : "");
			spIn.put("portal", null != member.getPortal() ? member.getPortal() : "");
			spIn.put("sendMemberOid", null != member.getSendMember() ? member.getSendMember() : "");
			spIn.put("custdClass", null != member.getCustdClass() ? member.getCustdClass() : "");
			spIn.put("sectorCode", null != member.getSector() ? member.getSector().getSectorCode() : "");
			spIn.put("subSectorCode", member.getSubSector().getSubSectorCode());
			spIn.put("taxNo", null != member.getTaxNo() ? member.getTaxNo() : "");
			spIn.put("taxOffice", null != member.getTaxoffice() ? member.getTaxoffice() : "");
			spIn.put("title", member.getTitle());
			spIn.put("tradeRegDate", StringUtils.isNotBlank(member.getTrdRegDate()) ? member.getTrdRegDate() : "");
			spIn.put("tradeRegNo", null != member.getTrdRegNo() ? member.getTrdRegNo() : "");
			spIn.put("tradeRegOffice", null != member.getTrdRegOffice() ? member.getTrdRegOffice() : "");
			spIn.put("cancelMbrComment", null != member.getCancelComment() ? member.getCancelComment() : "");
			spIn.put("opMksMbrOid", null != member.getOpMbrIdOid() ? member.getOpMbrIdOid() : "");
			spIn.put("committedCapital", "");
			spIn.put("issueClass", "");
			spIn.put("mksAsgariGirisAidati", "");
			spIn.put("paidCapital", "");
			spIn.put("registeredCapital", "");
			spIn.put("transactionId", "");
			spIn.put("newMbrId", StringUtils.isNotEmpty(newMbrId) ? newMbrId : "");
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Oid aracılığıyla MIC kod bilgisini bulur
	 * 
	 * @param micCode borsa kodu
	 * @return borsa koduna ait MIC varsa MIC OID aksi taktirde null
	 * @throws KSPException
	 */
	public static String getMicCode(String micOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
		spIn.put(PARAM_KEY_MIC_OID, micOid);
		return ServiceExecuter.execute(spIn).getAsStringNotFound(PARAM_KEY_MIC);
	}
	
	/**
	 * MIC kod aracılığıyla MIC Oid bilgisini bulur
	 * 
	 * @param micCode borsa kodu
	 * @return borsa koduna ait MIC varsa MIC OID aksi taktirde null
	 * @throws KSPException
	 */
	public static String getMicOid(String micCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
		spIn.put(PARAM_KEY_MIC, micCode);
		return ServiceExecuter.execute(spIn).getAsStringNotFound(PARAM_KEY_MIC_OID);
	}
	
	public static void deleteMemberObject(Class<?> entityClass, String mbrIdOid, String memberIdentifiter) throws KSPException {
		deleteMemberObject(entityClass.getSimpleName(), mbrIdOid, memberIdentifiter);
	}
	
	/**
	 * Üye ile ilişkili tablolardaki kayıtları toplu siler
	 * 
	 * @param objectName
	 * @param mbrIdOid
	 * @param memberIdentifiter
	 * @throws KSPException
	 */
	public static void deleteMemberObject(String objectName, String mbrIdOid, String memberIdentifiter) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder updateQueryBuilder = new StringBuilder();
			updateQueryBuilder.append("update ");
			updateQueryBuilder.append(objectName);
			updateQueryBuilder.append(" m set recordStatus = 'D' ");
			updateQueryBuilder.append(" where m.");
			updateQueryBuilder.append(memberIdentifiter);
			updateQueryBuilder.append(" = :mbrIdOid");
			
			Query<?> query = session.createQuery(updateQueryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			
			int deletedObjCount = query.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, String.format("deleteMemberObject >> %d [ %s ] records updated", deletedObjCount, objectName));
		}
		catch (Exception e) {                                                             
			ExceptionHandler.throwException(e);                                           
		}
	}
	
	// ----------------------------------------------------------------------------------------------------------------------------------------------------------
	// --------------------------------------------------------------------------- PRIVATE METHODS --------------------------------------------------------------
	// ----------------------------------------------------------------------------------------------------------------------------------------------------------
	/**
	 * 
	 * @param accOpenRsnCode
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static ReasonCode getReasonCode(String accOpenRsnCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<ReasonCode> query = session.createQuery("select rc from ReasonCode rc where rc.reasonCode=:code");
			query.setParameter(QUERY_PARAM_CODE, accOpenRsnCode);
			List<ReasonCode> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	/**
	 * Verilen ihraçcı üyenin üzerinde tanımlı Isın olup olmadığını kontrol eder
	 * 
	 * @param mbrId Isın kontrolü yapılacak ihraçcı
	 * @return true: Isın tanımlı ise; false: diğer durumlarda
	 */
	private static boolean memberHasIsin(String mbrIdOid) throws KSPException {
		SP service = new SP();
		service.put(PARAM_KEY_MBR_ID_OID, mbrIdOid);
		service.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		return ServiceExecuter.execute(service).existsKey(PARAM_KEY_ISIN_OID);
	}

	/**
	 * Üyenin verilen sınıftaki hesabını bulur
	 * 
	 * @param mbrId üye kodu
	 * @param accClass hesap sınıfı
	 * @return hesap nesnesi
	 * @throws KSPException
	 */
	private static String getMbrAccByClass(String mbrId, String accClass) throws KSPException {
		SP service = new SP();
		service.put(PARAM_KEY_MEMBER_ID, mbrId);
		service.put(PARAM_KEY_ACC_CLASS, accClass);
		service.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
		SP spOut = ServiceExecuter.execute(service);
		
		if (spOut.existsKey(PARAM_KEY_ACC_OID))
			return spOut.getAsString(PARAM_KEY_ACC_OID);
		
		return null;
	}

	/**
	 * Üyeye ait kıymet tanımlı olup olmadığı bilgisini verir
	 * 
	 * @param mbrOid üye OID
	 * @return üyeye ait kıymet varsa <code>true</code> , aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	private static boolean isDefinedIsinMicExists(String mbrOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put(PARAM_KEY_MBR_ID_OID, mbrOid);
		SP spOut = ServiceExecuter.execute(spIn);
		
		return (spOut.existsKey(PARAM_KEY_LIST) && spOut.getSize(PARAM_KEY_LIST) > 0);
	}

	/**
	 * Üye tip kodundan üye tipi nesnesini bulur
	 * 
	 * @param typeCode üye tip kodu
	 * @return üye tipi nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static MemberType getMemberTypeFromCode(String typeCode, String typeDesc) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mt from MemberType as mt   ");
			queryBuilder.append(" where mt.mbrTypeCode = :mbrTypeCode ");
			
			if (StringUtils.isNotBlank(typeDesc))
				queryBuilder.append(" and mt.mbrTypeDesc = :mbrTypeDesc");
		
			Query<MemberType> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_TYPE_CODE, typeCode);
			if (StringUtils.isNotBlank(typeDesc))
				query.setParameter(QUERY_PARAM_MBR_TYPE_DESC, typeDesc);
			
			List<MemberType> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * mbrId, emkt ve mkk için BankBranch bilgilerine ait kayıt olup olmadığını döner
	 * 
	 * @param session
	 * @param mbrid
	 * @param mkkbranch
	 * @param emktBranch
	 * @return boolean
	 * @throws KSPException
	 */
	private static boolean isBranchCodeUsed(String mbrid, BankBranch mkkbranch, BankBranch emktBranch) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mbr from Member mbr ");
			queryBuilder.append(" where mbr.mbrId <> :mbrId  ");
			
			if (null != emktBranch)
				queryBuilder.append(" and mbr.emktBankBrach.objid = :emktBranchOid ");
			
			if (null != mkkbranch)
				queryBuilder.append(" and mbr.mkkBankBrach.objid = :branchOid ");

			Query<?> query = session.createQuery(queryBuilder.toString());
			if (null != emktBranch)
				query.setParameter(QUERY_PARAM_EMKT_BRANCH_OID, emktBranch.getObjid());
			
			if (null != mkkbranch)
				query.setParameter(QUERY_PARAM_BRANCH_OID, mkkbranch.getObjid());
			
			query.setParameter(QUERY_PARAM_MBR_ID, mbrid);

			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	/**
	 * Üyenin otomatik olarak açılan hesapları dışında bir hesabı olup olmadığını kontrol eder
	 * 
	 * @param mbrId üye kodu
	 * @return üyenin otomatik açılan hesapları dışında bir hesabı varsa <code>true</code> , aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	private static boolean hasMemberNonAutoAccount(String mbrId) throws KSPException {
		try {
			String[] autoAccountsArray = CacheUtil.getGeneralParamValue("AUTO_ACCOUNTS", "").split(",");
			
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("select aim.account.objid ");
			queryBuilder.append("  from AccsInMbr aim     ");
			queryBuilder.append(" where aim.memberByMbrIdOid.mbrId = :mbrId ");
			queryBuilder.append("   and aim.account.accountClass.accClass not in (:accClassList)");
			
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			query.setParameterList(QUERY_PARAM_ACC_CLASS_LIST, autoAccountsArray);

			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return true;
	}

	@SuppressWarnings("unchecked")
	private static AccountClass getAccClassByCode(String accClass) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<AccountClass> query = session.createQuery("select ac from AccountClass ac where ac.accClass=:accClass");
			query.setParameter(QUERY_PARAM_ACC_CLASS, accClass);
			List<AccountClass> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	/**
	 * Default değerler ile Havuz Hesabı Oluşturur
	 * 
	 * @param mbrId
	 * @param accNo
	 * @param accOpenRsnCode
	 * @param accClass
	 * @param custMbrId
	 * @param isBearedAcc
	 * @param yatirimciBlokaj
	 * @return
	 * @throws KSPException
	 */
	private static void checkAndCreatePoolAccount(String mbrId, String accNo, String accClass, String custMbrId, String isBearedAcc, String yatirimciBlokaj) throws KSPException {
		try {
			String mbrAccOid = getMbrAccByClass(mbrId, accClass);
			if (StringUtils.isBlank(mbrAccOid) ) {
				create(mbrId, accNo, "", NDN_KODU_NORMAL, NORMAL, NORMAL_ISLEM_YAPABILIR, accClass, custMbrId, "", "", "", "", isBearedAcc, TEKIL_HESAP, HAYIR, yatirimciBlokaj);

				HibernateUtil.getSession().flush();
			} 
			else
				MkkLogger.log(MkkLevel.INFO, String.format("checkAndCreatePoolAccount >> [ %s ] pool account exists for member [ %s ]. AccountOid = %s", accClass, mbrId, mbrAccOid));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * Hesap yaratılır. İşlemci hesabı(7) açılırken, saklamcı kurum netleştirme havuz hesabı(16) otomatik olarak açılır.
	 * 
	 * @param mbrId, accNo, iBAN, accOpenRsnCode, accPrcssStatus, accBanStatus, accClass, custMbrId, prtfCode, invsmntFundMemberCode, trustCompanyMemberCode, accPartnershipType, isBearedAcc,
	 *            jointType, aloMKKPassWord, vOB
	 * @return yaratılan hesap sınıfı
	 * @throws KSPException
	 */
	private static Account create(String mbrId, String accNo, String iBAN, String accOpenRsnCode, String accPrcssStatus, String accBanStatus,
	        String accClass, String custMbrId,
	        String prtfCode, String invsmntFundMemberCode, String trustCompanyMemberCode, String accPartnershipType, String isBearedAcc,
	        String jointType, String vOB, String yatirimciBlokaj) throws KSPException {

		Account account = null;
		try {

			account = new Account();
			account.setCsdAccId(SequenceGenerator.getNextValue("SEQ_CSD_ACC_ID"));
			account.setAccOpeningRsn(accOpenRsnCode);
			account.setJointAcc(jointType); // hesap türü (tekil,müşterek)
			account.setOpeningDate(new MKKDateTime(true).toDateString());// closingDate null
			account.setAccPartnershipType(accPartnershipType);// oransal, muteselsil
			account.setReasonCode(getReasonCode(accOpenRsnCode));
			account.setAccountClass(getAccClassByCode(accClass));
			account.setAutoBlokageFlag(HAYIR);// Otomatik blokaj: N
			account.setPreferenceFlag(HAYIR);// Referanslı sistem tercihi : N
			account.setVob(vOB);
			account.setRecordStatus(STATUS_ACTIVE);
			account.setYatirimciBlokaj(yatirimciBlokaj);
			if (accClass.equals(ACENTE_ISLEMCI_SKLM_HSB)) {
				account.setAccBannedStat(NORMAL_ISLEM_YAPABILIR); // hesap yasaklılık durumu
				account.setAccOpStat(NORMAL);// hesap işlem durumu
				account.setAccType(HESAP_TIPI_HAMILINE); // hesap tipi (nama,hamiline)
				account.setAccDormantStat(HESAP_HAREKETLI_HAMILINE_HESAP);
				
				EntityUtil.saveOrUpdateEntity(account);
			}
			else {
				// create Account (ACCOUNTS)
				account.setAccBannedStat(accBanStatus); // hesap yasaklılık durumu
				account.setAccOpStat(accPrcssStatus);// hesap işlem durumu
				account.setAccType(isBearedAcc); // hesap tipi (nama,hamiline)
				if (isBearedAcc.equalsIgnoreCase(HESAP_TIPI_HAMILINE))
					account.setAccDormantStat(HESAP_HAREKETLI_HAMILINE_HESAP);
				else if (isBearedAcc.equalsIgnoreCase(HESAP_TIPI_NAMA))
					account.setAccDormantStat(HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP);
				
				EntityUtil.saveOrUpdateEntity(account);
			}

			// create AccountInMember (ACCS_IN_MBRS)
			AccsInMbr accInMbr = new AccsInMbr();
			accInMbr.setMbrAccNo(accNo);
			accInMbr.setMbrAccStat(HESAP_ISLEM_DURUM_NORMAL);
			accInMbr.setIban(iBAN);
			accInMbr.setOpeningDate(new MKKDateTime(true).toDateString());
			
			if (accClass.equals(PRTFY_YTRMC_SKLM_HSB) || accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB))
				accInMbr.setChMbrCode(prtfCode);
			else if (accClass.equals(YTRMC_FONU_SKLM_HSB) || accClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB))
				accInMbr.setChMbrCode(invsmntFundMemberCode);
			else if (accClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB) || accClass.equals(YTRM_ORTK_SKLM_HSB))
				accInMbr.setChMbrCode(trustCompanyMemberCode);
			
			Member mbr = getMember(mbrId);
			Member custMbr = getMember(custMbrId);
			accInMbr.setMemberByMbrIdOid(mbr);
			accInMbr.setMemberByCustdMbrIdOid(custMbr);
			accInMbr.setAccount(account);
			accInMbr.setRecordStatus(STATUS_ACTIVE);
			EntityUtil.saveOrUpdateEntity(accInMbr);

			if (accClass.equals(ACENTE_ISLEMCI_SKLM_HSB)) {
				// Saklamacı kurum için 16 numaralı hesap açılır.
				// recursive call
				Account poolAcc16 = create(custMbrId, mbrId + "NETHVZ", "", NDN_KODU_NORMAL, NORMAL, NORMAL_ISLEM_YAPABILIR, SK_NETLESTIRME_HAVUZU, custMbrId, "", "", "", "", HESAP_TIPI_HAMILINE, TEKIL_HESAP, HAYIR, "0");

				// create CI_POOL
				CiPool ciPool16 = new CiPool();
				ciPool16.setIiMember(mbr);// aracı kurum
				ciPool16.setCiMember(custMbr);// saklamacı kurum
				ciPool16.setIiCiAccount(account);// aracı kurum işlemci hesabı (acc_class = 7)
				ciPool16.setCiPoolAccount(poolAcc16);// saklamacı kurum netleştirme havuzu
				ciPool16.setRecordStatus(STATUS_ACTIVE);
				EntityUtil.saveOrUpdateEntity(ciPool16);

				// Saklamacı kurum için 26 numaralı hesap açılır.
				// recursive call
				Account poolAcc26 = create(custMbrId, mbrId + "TEMHVZ", "", NDN_KODU_NORMAL, NORMAL, NORMAL_ISLEM_YAPABILIR, SK_TEMERRUT_HAVUZU, custMbrId, "", "", "", "", HESAP_TIPI_HAMILINE, TEKIL_HESAP, HAYIR, "0");

				// create CI_POOL
				CiPool ciPool26 = new CiPool();
				ciPool26.setIiMember(mbr);// aracı kurum
				ciPool26.setCiMember(custMbr);// saklamacı kurum
				ciPool26.setIiCiAccount(account);// aracı kurum işlemci hesabı (acc_class = 7)
				ciPool26.setCiPoolAccount(poolAcc26);// saklamacı kurum netleştirme havuzu
				ciPool26.setRecordStatus(STATUS_ACTIVE);
				EntityUtil.saveOrUpdateEntity(ciPool26);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return account;
	}

}