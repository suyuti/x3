package tr.com.mkk.ksp.dvp;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SOZLESME_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.instruction.orm.Instruction;

@Component(name = MksComponent.DVP)
public class SV172 {

	/**
	 * <b>Servis adi: </b>SV172_CANCEL_OLD_DVP_CONTRACTS <br>
	 * <b>Amac: </b>Periyodik işlem. SBLK alt hesabındaki kıymetler bulunur ve SERB alt hesabına atılır. Valör tarihi gelmemiş KO durumundaki sözleşmeler silinir 
	 *  ve sözleşmeler için oluşturulmuş SVBLKtalimatları IK(KALAN_IPTAL) olarak iptal edilir. <br>
	 * <b>Spect: </b> SV172 BLOKAJ HESABINDA KALAN KIYMETLERİN SERBEST HESABA İADESİ
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings({ "unchecked" })
	@MksService(serviceName = MksServiceEnum.SV172_CANCEL_OLD_DVP_CONTRACTS)
	public SP cancelBistechOldDvpContracts(SP spIn) throws KSPException {
		int orderSum = 0;
		try {
			Session session = HibernateUtil.getSession();

			String msgIdOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			Date opDate = spIn.existsAndNotBlank(PARAM_KEY_OP_DATE) ? new MKKDateTime(spIn.getAsString(PARAM_KEY_OP_DATE)).getTime() : MKKDateTimeUtil.addDays(-1).getTime(); // Default yesterday

			String sysDate = new MKKDateTime(true).toDateString();
			String serbOid = DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST);

			if (spIn.existsKey(PARAM_KEY_SOZLESME_NO)) {
				DVPUtil.createSVBIP(spIn.getAsString(PARAM_KEY_SOZLESME_NO), msgIdOid);
			}
			else {

				String sblkOid  = DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ);
				String svbinOid = DVPUtil.findInstructionCodeOid(KSPConstants.SARTLI_VIRMAN_BLOKAJ_IPTAL_BISTECH_TALIMATI);
				SP spBalance    = DVPUtil.getSubAccountBalances(sblkOid, MKKDateTimeUtil.formatAsMKKDate(opDate)); // Default yesterday

				// SBLK alt hesabındaki kıymetler bulunur ve SERB alt hesabına atılır.
				for (int i = 0; i < spBalance.getSize(PARAM_KEY_BALANCE); i++) {
					orderSum++;
					String accOid 		 = spBalance.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ACCOUNT_OID);
					BigDecimal balance   = spBalance.get(PARAM_KEY_BALANCE, i, PARAM_KEY_BALANCE).toBigDecimal();
					String isinMicOid    = spBalance.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ISIN_MIC_OID);
					String addDefCodeOid = spBalance.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_CODE_OID);
					String mbrIdOid 	 = DVPUtil.getAccount(accOid).getAsString(PARAM_KEY_MEMBER_ID_OID);
					String talimatId	 = DVPUtil.getTalimatID();

					DVPUtil.createInstruction(talimatId,
							1,
							svbinOid,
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

				// Valör tarihi gelmemiş KO durumundaki sözleşmeler silinir ve sözleşmeler için oluşturulmuş SVBLK talimatları IK(KALAN_IPTAL) olarak iptal edilir.
				Query<DVPContract> query = session.createQuery("select dvpc from DVPContract as dvpc where dvpc.dvpOpStat=:dvpOpStat and trunc(dvpc.valorDate) =:dateParam");
				query.setParameter("dvpOpStat", KSPConstants.DVP_OPSTAT_KABULONAY);
				query.setParameter("dateParam", opDate);
				List<DVPContract> list = query.list();

				String svblkOid = DVPUtil.findInstructionCodeOid(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI);
				String svzblOid = DVPUtil.findInstructionCodeOid(KSPConstants.SARTLI_VIRMAN_ZINCIR_SOZLESME);
				for (int i = 0; i < list.size(); i++) {
					orderSum++;
					DVPContract dvpc = list.get(i);

					List<Instruction> svblkList = DVPUtil.findInstructions(dvpc.getMsgIdOid(), svblkOid);
					if (svblkList != null && !svblkList.isEmpty()) {
						for (Instruction instruction : svblkList)
							DVPUtil.cancelInstruction(instruction.getObjid(), KSPConstants.KALAN_IPTAL, msgIdOid);
					}

					List<String> svzblList = DVPUtil.findInstructionByMsgOidAndInstCode(dvpc.getMsgIdOid(), svzblOid);

					int count = svzblList.size();
					for (int k = 0; k < count; k++) {
						String instOid = svzblList.get(k);
						DVPUtil.cancelInstruction(instOid, KSPConstants.KALAN_IPTAL, msgIdOid);
					}

					dvpc.setDvpOpStat(KSPConstants.DVP_OPSTAT_SILINDI);
					session.update(dvpc);
				}
				spIn.put(PARAM_KEY_PURPOSE, DVPConstants.PURPOSE_CANCEL_OLD_DVPCONTRACTS_BISTECH);
				spIn.put(PARAM_KEY_TYPE, KSPConstants.BATCH_MSG_TYPE);
				spIn.put(PARAM_KEY_ORDER_INDEX, "1");
				
				DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
				session.flush();
			}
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