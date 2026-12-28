package tr.com.mkk.ksp.transfer.internal;

public enum TransferReasonCodeRelations {
	STATE_1("SERB", "RPBL", "14"),
	STATE_2("RPBL", "RPBL", "14,15"),
	STATE_3("RPBL", "SERB", "15"),
	STATE_4("SERB", "MRBL", "16"),
	STATE_5("MRBL", "MRBL", "16,17"),
	STATE_6("MRBL", "SERB", "17"),
	STATE_7("SERB", "MTDB", "18"),
	STATE_8("MTDB", "MTDB", "18,19"),
	STATE_9("MTDB", "SERB", "19");
	                             
	private String sender;
	private String receiver;
	private String transferReasons;
	
	TransferReasonCodeRelations(String sender, String receiver, String transferReasons) {
		this.sender = sender;
		this.receiver = receiver;
		this.transferReasons = transferReasons;
	}
	public String getSender() {
		return sender;
	}
	
	public String getReceiver() {
		return receiver;
	}
	public String getTransferReasons() {
		return transferReasons;
	}
}