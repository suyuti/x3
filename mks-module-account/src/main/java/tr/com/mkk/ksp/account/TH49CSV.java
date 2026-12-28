package tr.com.mkk.ksp.account;

import java.util.HashMap;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.AddressUtil;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class TH49CSV {


	@MksService(serviceName = MksServiceEnum.ADD_INV_ADNKS_ADDRESS_OPERATIONS_TH49_CSV)
	public SP addInvAdnksAddress(SP spin) throws KSPException {
		String orderNo = null;
		String mkkSicilNo = null;
		String csvRow = null;
		Session session = null;
		Investor investor = null;
		try {
			String senderMemberOid = new MemberModel().findByMbrId(spin.getAsString("SENDER_MEMBER")).getObjid();
			String csvString = spin.getAsString("CSV");
			String[][] csv = CsvReader.parseAsMatrix(csvString);
			String[] csvRowData;
			session = HibernateUtil.getSession();
			HashMap registryMap = new HashMap();
			for (int i = 0; i < csv.length; i++) {
				try {
					csvRowData = csv[i];
					orderNo = csvRowData[0];
					csvRow = StringUtils.join(csvRowData, ",");
					mkkSicilNo = csvRowData[1];
					if (registryMap.containsKey(mkkSicilNo)) {
						throw new KSPException(ErrorConstants.TH009_errorCode);
					}
					else
						registryMap.put(mkkSicilNo, mkkSicilNo);
					SP invSp = new SP();
					invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
					invSp.put("CRI_REG_NO", mkkSicilNo);
					invSp.put("INV_STAT", KSPConstants.HEPSI);
					invSp = ServiceExecuter.execute(invSp);

					if (!invSp.existsKey("INV_OID")) {
						throw new KSPException(ErrorConstants.TH008_errorCode, "mkk Sicil Numarasına ait invester tablosunda kayıt bulunamadı.");
					}
					else
						investor = session.get(Investor.class, invSp.getAsString("INV_OID"));

					if (investor.getInvStat().equals(KSPConstants.PASIF))
						throw new KSPException(ErrorConstants.Y124_errorCode, "Sicil Numarasının Statusu P- Pasif olmamalıdır. ");

					if (StringUtils.equals(invSp.getAsString("FOREIGN_FLAG"), KSPConstants.UYRUK_YERLI) && StringUtils.equals(invSp.getAsString("GERCEK_TUZEL"), KSPConstants.UYRUK_YABANCI)) {
						if (null == investor.getMernis())
							throw new KSPException(ErrorConstants.TH006_errorCode);
						// Get adnks addresses from kps webservice
						SP serviceSP = new SP();
						serviceSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ADNKS_ADDRESS_INFO_LIST);
						serviceSP.putAll(spin);
						serviceSP.put("BIRTH_DATE", investor.getBirthDate());
						serviceSP.put("TCKN", investor.getMernis());
						SP addressSP = null;
						try {
							addressSP = ServiceExecuter.execute(serviceSP);
						}
						catch (Exception e) {
							throw new KSPException(ErrorConstants.TH013_errorCode);
						}
						Address contactAddress;
						if (addressSP.getSize("ADDRESS_LIST") > 0) {
							// Get contactAddress of investor for using create new address
							contactAddress = AccountUtil.getInvContactAddress(investor);

							// Create tempAddress
							TempAddress tempAddress = AddressUtil.createTempAddress(investor, spin.getAsString("MESSAGE_OID"), new SP().putAll(addressSP.getRow("ADDRESS_LIST", 0)), contactAddress);

							// Create or update address
							TH26.saveOrUpdateAddress(investor, tempAddress, senderMemberOid);

						}
						else {
							MkkLogger.log(MkkLevel.INFO, "TH49CSV adres listesi boş!");
						}
					}
					else
						throw new KSPException(ErrorConstants.TH007_errorCode, "TH007: Yatırımcın tipi yerli gerçek olmalıdır.  bu hatayı verip bir sonraki satıra geçebilirsin");
					MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), orderNo, csvRow, null);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.INFO, "TH49CSV msgId : " + spin.getAsString("MESSAGE_OID") + mkkSicilNo + " Sicil numaralı kayıt.");
					MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), orderNo, csvRow, e);
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.INFO, "TH49CSV msgId : " + spin.getAsString("MESSAGE_OID") + mkkSicilNo + " Sicil numaralı kayıt.");
			ExceptionHandler.throwException(e);
		}
		return spin;
	}
}
