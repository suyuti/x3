package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HARVERST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORIGIN;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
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
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECIsinDetail;
import tr.com.mkk.ksp.ecommodity.orm.ECIsinDetailLog;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;

@Component(name = MksComponent.Ecommodity)
public class US14 {
	/**
	 * <b>Servis adi: </b>ELUS_CREATE_NEW_ISIN_DETAIL_LOG <br>
	 * <b>Amac: </b>Elus ISIN detay giriş işlemini gerçekleştiren servis. <br>
	 * <b>Spec: </b>US14 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=22481939 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param orderSP ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ELUS_CREATE_NEW_ISIN_DETAIL_LOG)
	public SP elusCreateNewIsinDetailLog(SP orderSP) throws KSPException {
		SP spOut = new SP();
		try {
			checkIsinDetailMessage(orderSP);

			Session session = HibernateUtil.getSession();
			
			ECIsinDetailLog ecIsDetailLog = new ECIsinDetailLog();
			ecIsDetailLog.setCommTypeOid(orderSP.get("COMM_TYPE_OID").toString());
			ecIsDetailLog.setCommClassOid(orderSP.get("COMM_CLASS_OID").toString());
			ecIsDetailLog.setCommGroupOid(orderSP.get("COMM_GROUP_OID").toString());
			ecIsDetailLog.setCommSubGroupOid(orderSP.get("COMM_SUBGROUP_OID").toString());
			ecIsDetailLog.setLastDepositDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.get("LAST_DEPOSIT_DATE").toString()));
			ecIsDetailLog.setHarvestDate("".equals(orderSP.getAsString(PARAM_KEY_HARVERST_DATE)) ? null : orderSP.getAsString(PARAM_KEY_HARVERST_DATE));
			ecIsDetailLog.setBranchOid(USUtil.getBranchOid(orderSP.get("BRANCH_CODE").toString(), USUtil.call_ACCOUNT_GET_MEMBER(orderSP.get("LD_MBR_CODE").toString(), "", "").get("MBR_OID").toString()).getAsString("BRANCH_OID"));
			ecIsDetailLog.setIsinMicOid(USUtil.getIsinMicOid(orderSP.get("ISIN").toString(), KSPConstants.MICS_ELUS));
			ecIsDetailLog.setEntryMsgIdOid(orderSP.get("MESSAGE_OID").toString());
			ecIsDetailLog.setOpDate(new MKKDateTime().getDateTime());
			ecIsDetailLog.setOpStat(USConstants.GIRIS); // güncelleme veya update işleminde kaydın ilk girişi olduğu için hep GR
			ecIsDetailLog.setOpType(orderSP.getAsString(PARAM_KEY_OP_TYPE)); // güncelleme  G, ilk  giriş  T
			ecIsDetailLog.setOrigin(orderSP.getAsString(PARAM_KEY_ORIGIN));
			
			if (orderSP.get(PARAM_KEY_OP_TYPE).toString().equals(USConstants.OP_TYPE_UPDATE)) {
				ECIsinDetail eid = session.get(ECIsinDetail.class, orderSP.getAsString("ISINDETAILOID"));
				ecIsDetailLog.setEcIsinDetail(eid);
				if (!StringUtils.equals(orderSP.getAsString("SENDER_MEMBER"), KSPConstants.MKK_CODE)
						&& (!StringUtils.equals(MKKDateTimeUtil.formatAsMKKDate(eid.getLastDepositDate()), orderSP.getAsString("LAST_DEPOSIT_DATE"))
								|| !StringUtils.equals(eid.getHarvestDate(), orderSP.getAsString(PARAM_KEY_HARVERST_DATE)))) {
					throw new KSPException(ErrorConstants.US55_errorCode);
				}
			}

			session.save(ecIsDetailLog);
			session.flush();

			USUtil.makeNotification(orderSP, orderSP.getAsString(PARAM_KEY_ORDER_INDEX), ErrorConstants._0000_errorCode, "", true);

		}
		catch (Exception e) {
			USUtil.makeNotification(orderSP, orderSP.getAsString(PARAM_KEY_ORDER_INDEX), new KSPException(e).getCode(), new KSPException(e).getMessage(), true);
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	private static void checkIsinDetailMessage(SP spIn) throws KSPException {
		try {
			// giriş ve update işlemi için onayda bekleyen kayıt varmı kontrolü
			checkWaitingRecordForIsin(spIn);
			checkIsinOperation(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@SuppressWarnings("unchecked")
	private static void checkIsinOperation(SP spIn) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			
			if (spIn.getAsString(PARAM_KEY_OP_TYPE).equals(USConstants.OP_TYPE_UPDATE)) { // ürün cinsi güncellenemez

				ECIsinDetail isinDetail = session.get(ECIsinDetail.class, spIn.getAsString("ISINDETAILOID"));

				// ürün tipi kullanıma girdimi
				Query<ECOperationEntry> elusOperationQuery = session.createQuery("select opEntery from ECOperationEntry as opEntery where opEntery.isinMic.objid =:isinMicOid ");
				elusOperationQuery.setParameter("isinMicOid", USUtil.getIsinMicOid(spIn.get("ISIN").toString(), KSPConstants.MICS_ELUS));
				List<ECOperationEntry> entryList = elusOperationQuery.list();

				if (!entryList.isEmpty() && !spIn.get("COMM_TYPE_OID").toString().equals(isinDetail.getCommType().getObjid())) {
					throw new KSPException(ErrorConstants.US03_errorCode,
							"İşlem gören (ELÜS İhraç İşlemleri tablosunda yer alan) ISIN için Tip/Çeşit/Bölge güncellenemez.");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

	@SuppressWarnings("unchecked")
	private static void checkWaitingRecordForIsin(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<ECIsinDetailLog> isinDetQuery = session.createQuery("select isinDetailLog from ECIsinDetailLog as isinDetailLog where isinDetailLog.isinMicOid =:isinMicOid and isinDetailLog.opType=:opType and isinDetailLog.opStat=:opStat");
			isinDetQuery.setParameter("isinMicOid", USUtil.getIsinMicOid(spIn.get("ISIN").toString(), KSPConstants.MICS_ELUS));
			isinDetQuery.setParameter("opStat", USConstants.GIRIS);

			if (spIn.getAsString(PARAM_KEY_OP_TYPE).equals(USConstants.OP_TYPE_DEFINITION)) { // tanım
				isinDetQuery.setParameter("opType", USConstants.OP_TYPE_DEFINITION);
			}
			else {
				isinDetQuery.setParameter("opType", USConstants.OP_TYPE_UPDATE);
			}

			List<ECIsinDetailLog> list = isinDetQuery.list();
			if (!list.isEmpty()) {
				if (spIn.getAsString(PARAM_KEY_OP_TYPE).equals(USConstants.OP_TYPE_DEFINITION)) {
					throw new KSPException(ErrorConstants.US01_errorCode,
							"Tanımlama Giriş işlevi için ELÜS ISIN DETAY TANIMLAMA LOG tablosunda aynı ISIN'a ait OP_STAT='GR' veya OP_STAT='ON' olan kayıt olmamalıdır.");
				}
				else {
					throw new KSPException(ErrorConstants.US02_errorCode,
							"ELÜS Detayı güncellenecek ISIN için ELÜS ISIN DETAY TANIMLAMA LOG tablosunda OP_TYPE='GN', OP_STAT='GR' durumunda kayıt olmamalıdır.");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}
}