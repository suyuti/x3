package tr.com.mkk.ksp.management.presentation.aurora;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

import org.apache.commons.lang3.ArrayUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ReferenceDataSQLConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class ReferenceDataAU extends AuroraScreenUI {

	public static CSBag executeService(StringBuilder refDataSQL) throws CSException {
		CSBag outBag = new CSBag();
		Statement stm = null;
		ResultSet result = null;
		Connection conn = null;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stm = conn.createStatement();
			result = stm.executeQuery(refDataSQL.toString());
			int i = 0;
			while (result.next()) {
				outBag.put("CORE_DATA", i, "CODE", result.getString("CODE"));
				outBag.put("CORE_DATA", i, "NAME", result.getString("NAME"));
				i++;
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		finally {
			JdbcUtil.closeAll(conn, stm, result);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_SIGN_CACERTIFICATE_SERVICE)
	public static CSBag prmMkkSignCacertificate(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_SIGN_CACERTIFICATE);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_YT10_MEMBERS_SERVICE)
	public static CSBag prmMkkYt10Members(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_YT10_MEMBERS);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_AURORA_SERVICE_NAMES_SERVICE)
	public static CSBag prmAuroraServiceNames(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_AURORA_SERVICE_NAMES);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_ALT_HESAP_SERVICE)
	public static CSBag prmMkkAltHesap(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_ALT_HESAP);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_ALT_HESAP_FILTERED_SERVICE)
	public static CSBag prmMkkAltHesapFiltered(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_ALT_HESAP_FILTERED);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_ALT_HESAP_FOR_RT_SERVICE)
	public static CSBag prmMkkAltHesapForFt(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_ALT_HESAP_FOR_RT);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_BANKS_SERVICE)
	public static CSBag prmMkkBanks(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_BANKS);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_ALT_HESAP_WITH_OBJID_SERVICE)
	public static CSBag prmMkkAltHesapWithObjid(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_ALT_HESAP_WITH_OBJID);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_CITIES_SERVICE)
	public static CSBag prmMkkCities(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_CITIES);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_CITIES_BY_OBJID_SERVICE)
	public static CSBag prmMkkCitiesByObjid(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_CITIES_BY_OBJID);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_COUNTRIES_SERVICE)
	public static CSBag prmMkkCountries(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_COUNTRIES);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_COUNTRIES_WITH_OBJID_SERVICE)
	public static CSBag prmMkkCountriesWithObjid(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_COUNTRIES_WITH_OBJID);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_CP_STATE_DEFS_SERVICE)
	public static CSBag prmMkkCpStateDefs(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_CP_STATE_DEFS);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_DEPARTMENTS_SERVICE)
	public static CSBag prmMkkDepartments(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_DEPARTMENTS);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_ENDEKS_OID_SERVICE)
	public static CSBag prmMkkEndeksOid(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_ENDEKS_OID);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_ENDEKS_PRIORITY_SERVICE)
	public static CSBag prmMkkEndeksPriority(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_ENDEKS_PRIORITY);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_ERROR_CODES_SERVICE)
	public static CSBag prmMkkErrorCodes(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_ERROR_CODES);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_EUS_SEC_TYPES_SERVICE)
	public static CSBag prmMkkEusSecTypes(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_EUS_SEC_TYPES);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_EUS_SEC_TYPES_WITH_OBJID_SERVICE)
	public static CSBag prmMkkEusSecTypesWithObjid(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_EUS_SEC_TYPES_WITH_OBJID);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_FINANCE_CODES_SERVICE)
	public static CSBag prmMkkFinanceCodes(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_FINANCE_CODES);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_GETMEMBERCLASSES_SERVICE)
	public static CSBag prmMkkGetMemberClasses(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_GETMEMBERCLASSES);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_GET_CURENCIES_SERVICE)
	public static CSBag prmMkkGetCurencies(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_GET_CURENCIES);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_GV_RCV_SUB_ACC_AUTH_SERVICE)
	public static CSBag prmMkkGvRcvSubAccAuth(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_GV_RCV_SUB_ACC_AUTH);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_GV_SDR_SUB_ACC_AUTH_SERVICE)
	public static CSBag prmMkkGvSdrSubAccAuth(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_GV_SDR_SUB_ACC_AUTH);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_HATA_KODU_SERVICE)
	public static CSBag prmMkkHataKodu(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_HATA_KODU);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_HESAP_SINIFI_SERVICE)
	public static CSBag prmMkkHesapSinifi(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_HESAP_SINIFI);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_INCOME_SEGMENTS_SERVICE)
	public static CSBag prmMkkIncomeSegments(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_INCOME_SEGMENTS);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_INCOME_TYPES_SERVICE)
	public static CSBag prmMkkIncomeTypes(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_INCOME_TYPES);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_INC_TYPE_DESC_SERVICE)
	public static CSBag prmMkkIncTypeDesc(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_INC_TYPE_DESC);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_ISIN_MIC_SERVICE)
	public static CSBag prmMkkIsinMic(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_ISIN_MIC);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_KT_RCV_SUB_ACC_AUTH_SERVICE)
	public static CSBag prmMkkKtRcvSubAccAuth(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_KT_RCV_SUB_ACC_AUTH);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_KT_SDR_SUB_ACC_AUTH_SERVICE)
	public static CSBag prmMkkKtSdrSubAccAuth(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_KT_SDR_SUB_ACC_AUTH);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_KUPUR_EK_TANIM_SERVICE)
	public static CSBag prmMkkKupurEkTanim(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_KUPUR_EK_TANIM);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_MBRTYPES_SERVICE)
	public static CSBag prmMkkMbrTypes(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_MBRTYPES);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_MEMBER_ALL_SERVICE)
	public static CSBag prmMkkMemberAll(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_MEMBER_ALL);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_MESAJ_SERVICE)
	public static CSBag prmMkkMesaj(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_MESAJ);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_MESAJ_KANALI_SERVICE)
	public static CSBag prmMkkMesajKanali(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_MESAJ_KANALI);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_MIC_SERVICE)
	public static CSBag prmMkkMic(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_MIC);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_MIC_OBJID_SERVICE)
	public static CSBag prmMkkMicObjid(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_MIC_OBJID);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_MSG_FUNCTION_BY_CODE_SERVICE)
	public static CSBag prmMkkMsgFunctionByCode(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_MSG_FUNCTION_BY_CODE);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_MSG_TYPES_SERVICE)
	public static CSBag prmMkkMsgTypes(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_MSG_TYPES);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_NOTTYPE_SERVICE)
	public static CSBag prmMkkNottype(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_NOTTYPE);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_RCV_SUB_ACC_AUTH_SERVICE)
	public static CSBag prmMkkRcvSubAccAuth(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_RCV_SUB_ACC_AUTH);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_PIYASA_SERVICE)
	public static CSBag prmMkkPiyasa(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_PIYASA);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_PARA_BIRIMI_SERVICE)
	public static CSBag prmMkkParaBirimi(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_PARA_BIRIMI);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_REHIN_ALT_HESAP_SERVICE)
	public static CSBag prmMkkRehinAltHesap(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_REHIN_ALT_HESAP);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_RP026_MBR_STATUSES_SERVICE)
	public static CSBag prmMkkRp026MbrStatuses(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_RP026_MBR_STATUSES);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_SECTORS_WITH_OID_SERVICE)
	public static CSBag prmMkkSectorsWithOid(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_SECTORS_WITH_OID);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_SECURITY_TYPE_SERVICE)
	public static CSBag prmMkkSecurityType(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_SECURITY_TYPE);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_SEC_CLASSES_SERVICE)
	public static CSBag prmMkkSecClasses(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_SEC_CLASSES);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_SEC_CLASSES_WITH_OBJID_SERVICE)
	public static CSBag prmMkkSecClassesWithObjid(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_SEC_CLASSES_WITH_OBJID);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_SEKTOR_SERVICE)
	public static CSBag prmMkkSektor(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_SEKTOR);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_SENDER_SUB_ACC_AUTH_SERVICE)
	public static CSBag prmMkkSenderSubAccAuth(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_SENDER_SUB_ACC_AUTH);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_TALIMAT_SERVICE)
	public static CSBag prmMkkTalimat(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_TALIMAT);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_TM26_HESAP_SINIFI_SERVICE)
	public static CSBag prmMkkTm26HesapSinifi(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_TM26_HESAP_SINIFI);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_TM26_HESAP_SINIFI_1_SERVICE)
	public static CSBag prmMkkTm26HesapSinifi1(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_TM26_HESAP_SINIFI_1);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_TM26_HESAP_SINIFI_ALL_SERVICE)
	public static CSBag prmMkkTm26HesapSinifiAll(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_TM26_HESAP_SINIFI_ALL);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_TM26_HESAP_SINIFI_SICILLI_SERVICE)
	public static CSBag prmMkkTm26HesapSinifiSicilli(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_TM26_HESAP_SINIFI_SICILLI);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MKK_VERGI_DAIRESI_SERVICE)
	public static CSBag prmMkkVergiDairesi(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MKK_VERGI_DAIRESI);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_MSG_FUNCTIONS_SERVICE)
	public static CSBag prmMsgFunctions(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_MSG_FUNCTIONS);
	}

	@AuroraService(serviceName = AuroraServiceEnum.PRM_TICARET_BORSASI_SERVICE)
	public static CSBag prmTicaretBorsasi(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_TICARET_BORSASI);
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.PRM_SETTLEMENT_TYPES_SERVICE)
	public static CSBag prmSettlementTypes(CSBag inBag) throws CSException {
		return executeService(ReferenceDataSQLConstants.PRM_SETTLEMENT_TYPES);
	}

	/**
	 * AURORA Service: MKK_PRM_ALT_SEKTOR_FOR_COMBO Inputs: Sector 0-dim Outputs: SubSector 2-dim
	 * 
	 * @param bagIn
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PRM_ALT_SEKTOR_FOR_COMBO)
	public static CSBag altSektorForCombo(CSBag bagIn) throws CSException {
		CSBag bagOut = new CSBag();

		String sector = bagIn.get("Sector").toString();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session
			        .createQuery("select sub from SubSector sub join sub.sector sector where sector.sectorCode = :sector");
			query.setParameter("sector", sector);
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				tr.com.mkk.ksp.member.orm.SubSector element = (tr.com.mkk.ksp.member.orm.SubSector) list.get(i);

				bagOut.put("SubSector", i, "0", element.getSubSectorCode());
				bagOut.put("SubSector", i, "1", element.getSubSectorDesc());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagOut;
	}

	/**
	 * AURORA Service: MKK_PRM_ILCE_FOR_COMBO Inputs: Il 0-dim Outputs: Ilce 2-dim
	 * 
	 * @param bagIn
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PRM_ILCE_FOR_COMBO)
	public static CSBag ilceForCombo(CSBag bagIn) throws CSException {
		CSBag bagOut = new CSBag();

		String il = bagIn.get("Il").toString();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select ilce from County ilce join ilce.city il where il.cityCode = :il "
			        + "order by ilce.countyDesc");
			query.setParameter("il", il);
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				tr.com.mkk.ksp.account.orm.County element = (tr.com.mkk.ksp.account.orm.County) list.get(i);
				bagOut.put("Ilce", i, "0", element.getCountyCode());
				bagOut.put("Ilce", i, "1", element.getCountyDesc());
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e);
		}
		finally {

		}

		return bagOut;
	}

	/**
	 * AURORA Service: MKK_PRM_ILCE_WO_UNDEFINED_FOR_COMBO
	 * 
	 * Inputs: Il 0-dim Outputs: Ilce 2-dim
	 * 
	 * @param bagIn
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PRM_ILCE_WO_UNDEFINED_FOR_COMBO)
	public static CSBag ilceWithoutUndefinedForCombo(CSBag bagIn) throws CSException {
		CSBag bagOut = new CSBag();
		try {
			Session session = HibernateUtil.getSession();

			Query<County> query = session.createQuery("select ilce from County ilce join ilce.city il where il.cityCode = :il order by ilce.countyDesc");
			query.setParameter("il", bagIn.get("Il").toString());
			List<County> list = query.list();
			int index = 0;

			String undefinedCounties = CacheUtil.getGeneralParamByKeyCode(KSPConstants.GENERAL_PARAM_UNDEFINED_COUNTIES, "").getKeyValue();
			String undefinedCountyCodes[] = undefinedCounties.trim().split(",");

			for (County county : list) {
				if (!ArrayUtils.contains(undefinedCountyCodes, county.getCountyCode())) {
					bagOut.put("Ilce", index, "0", county.getCountyCode());
					bagOut.put("Ilce", index, "1", county.getCountyDesc());
					index++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return bagOut;
	}

}
