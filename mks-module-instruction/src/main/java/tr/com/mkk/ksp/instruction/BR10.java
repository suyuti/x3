/*
 * Created on 11.May.2005
 *
 */
package tr.com.mkk.ksp.instruction;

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
import tr.com.mkk.ksp.instruction.internal.BalanceUtil;

/**
 * @author abaser Creation Date: 11.May.2005 / 17:46:28
 */
@Component(name = MksComponent.Instruction)
public class BR10 implements ErrorConstants {

	/**
	 * 
	 */
	public BR10() {
	}

	@MksService(serviceName = MksServiceEnum.INSTRUCTION_BR10_BALANCE_REQUEST)
	public SP process(SP spIn) throws KSPException {
		SP spOut = null;

		String memberId = spIn.getAsString("MEMBER_CODE");
		String accountId = spIn.getAsString("ACCOUNT_ID");
		String subAccCode = "";
		String mic = "";
		String isin = "";
		String addDefCode = "";

		SP hasPrivilegeSP = new SP();
		hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		hasPrivilegeSP.put("USER_CODE", spIn.getAsString("SENDER"));
		hasPrivilegeSP.put("MBR_ID", spIn.getAsString("MEMBER_CODE"));
		hasPrivilegeSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
		hasPrivilegeSP.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));

		SP spout = ServiceExecuter.execute(hasPrivilegeSP);

		if (!spout.existsKey("AUTH_ID_OID")) {
			throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
		}

		SP memberSP = new SP();
		memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		memberSP.put("MEMBER_ID", memberId);

		memberSP = ServiceExecuter.execute(memberSP);
		if (memberSP.isEmpty()) {
			throw new KSPException(U067_errorCode, "Tanımsız Hesap");
		}

		SP accountSP = new SP();
		accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		accountSP.put("MEMBER_ID", memberId);
		accountSP.put("ACC_NO", accountId);

		accountSP = ServiceExecuter.execute(accountSP);
		if (accountSP.isEmpty()) {
			throw new KSPException(Y001_errorCode, "Tanımsız Hesap");
		}

		if (spIn.existsKey("SUB_ACC_CODE")) {
			subAccCode = spIn.getAsString("SUB_ACC_CODE");
			SP getSubAccSP = new SP();
			getSubAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			getSubAccSP.put("subAccCode", subAccCode);
			getSubAccSP = ServiceExecuter.execute(getSubAccSP);

			if (getSubAccSP.isEmpty()) {
				throw new KSPException(ErrorConstants.Y007_errorCode, "Alt Hesap tanımlı değildir", new String[] { subAccCode });
			}
		}

		if (spIn.existsKey("MIC")) {
			mic = spIn.getAsString("MIC");
			SP micSP = new SP();
			micSP.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
			micSP.put("MIC", mic);

			micSP = ServiceExecuter.execute(micSP);
			if (micSP.isEmpty()) {
				throw new KSPException(H048_errorCode, "Tanımsız MIC", new String[] { mic });
			}
		}

		if (spIn.existsKey("ISIN")) {
			isin = spIn.getAsString("ISIN");
			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put("ISIN", isin);

			isinSP = ServiceExecuter.execute(isinSP);
			if (isinSP.isEmpty()) {
				throw new KSPException(H049_errorCode, "Tanımsız ISIN", new String[] { isin });
			}
		}

		if (spIn.existsKey("ADD_DEF_CODE")) {
			addDefCode = spIn.getAsString("ADD_DEF_CODE");
			SP addDefSP = new SP();
			addDefSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			addDefSP.put("ADD_DEF_CODE", addDefCode);

			addDefSP = ServiceExecuter.execute(addDefSP);
			if (addDefSP.isEmpty()) {
				throw new KSPException(H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { addDefCode });
			}
		}

		spIn.setServiceName(MksServiceEnum.INSTRUCTION_WS_GET_ACC_BALANCES_BY_DATE);
		spOut = ServiceExecuter.execute(spIn);

		if (!spOut.existsKey("BALANCE_TABLE", 0, "MIC")) {
			SP blncSp = BalanceUtil.getFirstAccBalancesByDate();

			spout.put("BALANCE_TABLE", 0, "OrderSeqNo", blncSp.getAsString("OrderSeqNo"));
			spOut.put("BALANCE_TABLE", 0, "MIC", mic.equals("") ? blncSp.getAsString("MIC") : mic);
			spOut.put("BALANCE_TABLE", 0, "ISIN", isin.equals("") ? blncSp.getAsString("ISIN") : isin);
			spOut.put("BALANCE_TABLE", 0, "ADD_DEF_CODE", addDefCode.equals("") ? blncSp.getAsString("ADD_DEF_CODE") : addDefCode);
			spOut.put("BALANCE_TABLE", 0, "BALANCE", 0);
			spOut.put("BALANCE_TABLE", 0, "MBR_ID", "");
			spOut.put("BALANCE_TABLE", 0, "MBR_ACC_NO", "");
			spOut.put("BALANCE_TABLE", 0, "SUB_ACC_CODE", subAccCode.equals("") ? blncSp.getAsString("SUB_ACC_CODE") : subAccCode);
			spOut.put("BALANCE_TABLE", 0, "BAL_DATE", "");

		}

		spIn.putAll(spOut);

		if (spIn.getAsString("BALANCE_DATE").equals(new MKKDateTime(true).toDateString()))
			spIn.put("BALANCE_TIME", new MKKDateTime(false).toTimeString());
		else
			spIn.put("BALANCE_TIME", KSPConstants.DEFAULT_INST_END_TIME);

		return spIn;
	}

}