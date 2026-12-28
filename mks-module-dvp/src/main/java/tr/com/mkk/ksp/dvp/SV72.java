package tr.com.mkk.ksp.dvp;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.DVP)
public class SV72 {

	public static void cancelOldDvpContracts_validate(SP spIn) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>SV_CANCEL_OLD_DVP_CONTRACTS <br>
	 * <b>Amac: </b>Periyodik işlem. SBLK alt hesabındaki kıymetler bulunur ve SERB alt hesabına atılır. Valör tarihi gelmemiş KO durumundaki sözleşmeler silinir ve sözleşmeler için oluşturulmuş SVBLK
	 * talimatları IK(KALAN_IPTAL) olarak iptal edilir. <br>
	 * <b>Spect: </b> SV72 BLOKAJ HESABINDA KALAN KIYMETLERİN SERBEST HESABA İADESİ
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV_CANCEL_OLD_DVP_CONTRACTS)
	public SP cancelOldDvpContracts(SP spIn) throws KSPException {
		int orderSum = 0;
		Session session = null;
		try {
			MkkLogger.log(MkkLevel.INFO, "SV72 Batch işlemi başladı");
			String msgIdOid = spIn.getAsString("MESSAGE_OID");
			session = HibernateUtil.getSession();
			String sysDate = new MKKDateTime(true).toDateString();
			Date yesterday = MKKDateTimeUtil.addDays(new MKKDateTime(true), -1).getTime();
			String sblkOid = DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ);
			String serbOid = DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST);
			String svbipOid = DVPUtil.findInstructionCodeOid(KSPConstants.SARTLI_VIRMAN_BLOKAJ_IPTAL_TALIMATI);
			SP spBalance = DVPUtil.getSubAccountBalances(sblkOid);

			/**
			 * SBLK alt hesabındaki kıymetler bulunur ve SERB alt hesabına atılır.
			 */
			for (int i = 0; i < spBalance.getSize("BALANCE"); i++) {
				orderSum++;
				String accOid = spBalance.getAsString("BALANCE", i, "ACCOUNT_OID");
				String mbrIdOid = DVPUtil.getAccount(accOid).getAsString("MEMBER_ID_OID");
				BigDecimal balance = spBalance.get("BALANCE", i, "BALANCE").toBigDecimal();
				String isinMicOid = spBalance.getAsString("BALANCE", i, "ISIN_MIC_OID");
				String addDefCodeOid = spBalance.getAsString("BALANCE", i, "ADD_DEF_CODE_OID");
				String talimatId = DVPUtil.getTalimatID();

				DVPUtil.createInstruction(talimatId,
						1,
						svbipOid,
						balance,
						sysDate,
						new MKKDateTime(false).toTimeString(),
						sysDate,
						mbrIdOid,
						mbrIdOid,
						accOid,
						accOid,
						sblkOid,
						serbOid,
						isinMicOid,
						addDefCodeOid,
						msgIdOid,
						"0",
						KSPConstants.ANLIK, KSPConstants.EVET);
			}

			/**
			 * Valör tarihi gelmemiş KO durumundaki sözleşmeler silinir ve sözleşmeler için oluşturulmuş SVBLK talimatları IK(KALAN_IPTAL) olarak iptal edilir.
			 */
			Query<?> query = session.createQuery("select dvpc from DVPContract as dvpc "
					+ " where dvpc.dvpOpStat=:dvpOpStat"
					+ " and trunc(dvpc.valorDate) =:yesterday");

			query.setParameter("dvpOpStat", KSPConstants.DVP_OPSTAT_KABULONAY);
			query.setParameter("yesterday", yesterday);
			List list = query.list();

			String svblkOid = DVPUtil.findInstructionCodeOid(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI);
			for (int i = 0; i < list.size(); i++) {
				orderSum++;
				DVPContract dvpc = (DVPContract) list.get(i);

				List svblkList = DVPUtil.findInstructionByMsgOidAndInstCode(dvpc.getMsgIdOid(), svblkOid);

				int size = svblkList.size();
				for (int k = 0; k < size; k++) {
					String instOid = (String) svblkList.get(k);
					DVPUtil.cancelInstruction(instOid, KSPConstants.KALAN_IPTAL, msgIdOid);
				}

				dvpc.setDvpOpStat(KSPConstants.DVP_OPSTAT_SILINDI);
				session.update(dvpc);
			}
			spIn.put("PURPOSE", DVPConstants.PURPOSE_CANCEL_OLD_DVPCONTRACTS);
			spIn.put("TYPE", KSPConstants.BATCH_MSG_TYPE);
			spIn.put("ORDER_INDEX", "1");
			DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
			session.flush();
			MkkLogger.log(MkkLevel.INFO, "SV72 Batch işlemi sonlandı");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spIn;
	}
}