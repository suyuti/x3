package tr.com.mkk.mks.rest.api.v1.kt.model;

import java.util.Objects;

public class SecurityTransferServiceStatusResponseInfo {

	private String entryMessageId = null;
	private String seqNo = null;
	private String sdrMember = null;
	private String receiverMember = null;
	private String opStat = null;
	private String instStat=null;

	public String getEntryMessageId() {
		return entryMessageId;
	}

	public void setEntryMessageId(String entryMessageId) {
		this.entryMessageId = entryMessageId;
	}

	public String getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(String seqNo) {
		this.seqNo = seqNo;
	}

	public String getSdrMember() {
		return sdrMember;
	}

	public void setSdrMember(String sdrMember) {
		this.sdrMember = sdrMember;
	}

	public String getReceiverMember() {
		return receiverMember;
	}

	public void setReceiverMember(String receiverMember) {
		this.receiverMember = receiverMember;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}
	
	public String getInstStat() {
		return instStat;
	}

	public void setInstStat(String instStat) {
		this.instStat = instStat;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		SecurityTransferServiceStatusResponseInfo securityTransferServiceStatusResponseInfo = (SecurityTransferServiceStatusResponseInfo) o;
		return Objects.equals(this.entryMessageId, securityTransferServiceStatusResponseInfo.entryMessageId)
						&& Objects.equals(this.seqNo, securityTransferServiceStatusResponseInfo.seqNo)
						&& Objects.equals(this.sdrMember, securityTransferServiceStatusResponseInfo.sdrMember)
						&& Objects.equals(this.receiverMember, securityTransferServiceStatusResponseInfo.receiverMember)
						&& Objects.equals(this.opStat, securityTransferServiceStatusResponseInfo.opStat)
		                && Objects.equals(this.instStat, securityTransferServiceStatusResponseInfo.instStat);
	}

	@Override
	public int hashCode() {
		return Objects.hash(entryMessageId, seqNo, sdrMember, receiverMember, opStat, instStat);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class SecurityTransferServiceStatusResponseInfo {\n");

		sb.append("    entryMessageId: ").append(toIndentedString(entryMessageId)).append("\n");
		sb.append("    seqNo: ").append(toIndentedString(seqNo)).append("\n");
		sb.append("    sdrMember: ").append(toIndentedString(sdrMember)).append("\n");
		sb.append("    receiverMember: ").append(toIndentedString(receiverMember)).append("\n");
		sb.append("    opStat: ").append(toIndentedString(opStat)).append("\n");
		sb.append("    instStat: ").append(toIndentedString(instStat)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}
