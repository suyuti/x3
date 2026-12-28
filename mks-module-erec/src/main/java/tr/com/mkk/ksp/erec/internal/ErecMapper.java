package tr.com.mkk.ksp.erec.internal;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequest;
import tr.com.mkk.ksp.erec.orm.GmsPrimaryObligationRequestLog;
import tr.com.mkk.ksp.member.orm.Member;

public class ErecMapper {

	public static GmsPrimaryObligationRequestLog mapRequestToRequestMap(GmsPrimaryObligationRequest request, String msgIdOid, String instOid) throws KSPException {
		return mapRequestToRequestMap(request, msgIdOid, instOid, null, null, null, null);
	}

	public static GmsPrimaryObligationRequestLog mapRequestToRequestMap(GmsPrimaryObligationRequest request, String msgIdOid, String instOid, String opStat, String accIdOid, Member member,
			String withDraw)
					throws KSPException {
		GmsPrimaryObligationRequestLog requestLog = new GmsPrimaryObligationRequestLog();
		requestLog.setRequestInfo(request);
		requestLog.setAccIdOid(StringUtils.isEmpty(accIdOid) ? request.getAccIdOid() : accIdOid);
		requestLog.setMemberInfo(null == member ? request.getMemberInfo() : member);
		requestLog.setMsgIdOid(msgIdOid);
		requestLog.setInstOid(instOid);
		requestLog.setOpStat(StringUtils.isEmpty(opStat) ? request.getOpStat() : opStat);
		requestLog.setOpDate(new MKKDateTime().getDateTime());
		if (StringUtils.isNotBlank(withDraw))
			requestLog.setWithDraw(withDraw);
		return requestLog;
	}
}
