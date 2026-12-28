/*
 * Created on 06.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.tvs;

import tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;

/**
 *
 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH14CSVWS implements ErrorConstants {

	public static SP matchingEntryCSV(SP spin) throws KSPException {
		String msgXml = spin.getAsString("XML");
		tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage mess = ((AccountMessageDocument) Tools
				.unmarshal(msgXml)).getAccountMessage();

		// CHECK IF THE PURPOSE IN THE MESSAGE HEADER IS REAL.
		if (!mess.getAccountBody().isSetCSVContent()) {
			throw new KSPException(X001_errorCode, "Purpose in Message Header does not match to purpose in Message XML.");
		}

		spin.setServiceName(MksServiceEnum.ACCOUNT_NEW_MATCHING_CSV);
		spin.put("CSV", mess.getAccountBody().getCSVContent().toString());
		spin.put("FROM_XML", "true");
		SP spout = ServiceExecuter.execute(spin);

		return spout;
	}
}
