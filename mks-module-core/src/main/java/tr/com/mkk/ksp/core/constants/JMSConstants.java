package tr.com.mkk.ksp.core.constants;

public interface JMSConstants {

	// TVS
	public static final String TVS_JMS_TVSNQACKName = "TVSNQACK";
	public static final String TVS_JMS_TVSQueueName = "TVSQ";
	public static final String TVS_JMS_TVSQACKName = "TVSQACK";
	public static final String TVS_JMS_TVSQforTradeName = "TVSQforTrade";
	public static final String TVS_JMS_TVSQParalelName = "TVSQParallel";
	public static final String TVS_JMS_TVSQforOPSPName = "TVSQforOPSP";
	public static final String TVS_JMS_TVSQforVOBName = "TVSQforVOB";
	public static final String TVS_JMS_SWIFT_N_QUEUE_NAME = "TVSNQforSWIFT";
	public static final String TVS_JMS_SWIFT_QUEUE_NAME = "TVSQforSWIFT";
	public static final String TVS_JMS_TVS_BATCH_QUEUE = "TVS_BATCH_QUEUE";

	// BISTECH
	public static final String BISTECH_JMS_XSG_MKK_PUT = "XSG_MKK.PUT";

	public static final String WEBLOGIC_JMS_SERVICE_QUEUE = "SERVICE_QUEUE";
	public static final String WEBLOGIC_JMS_SERVICE_BATCH_QUEUE = "SERVICE_BATCH_QUEUE";
	public static final String WEBLOGIC_JMS_TRADE_QUEUE = "TRADE_QUEUE";
	public static final String WEBLOGIC_JMS_INSTRUCTION_QUEUE = "INSTRUCTION_QUEUE";
	public static final String WEBLOGIC_JMS_INSTRUCTION_QUEUE_FOR_TRADE = "INSTRUCTION_FOR_TRADE_QUEUE";
	public static final String WEBLOGIC_JMS_TVS_MESSAGE_QUEUE = "TVS_MESSAGE_QUEUE";

	public static final String WEBLOGIC_JMS_REPORT_QUEUE = "REPORT_QUEUE";
	public static final String WEBLOGIC_JMS_DW_REPORT_QUEUE = "DW_REPORT_QUEUE";
	public static final String WEBLOGIC_JMS_SCHEDULER_LISTENER_TOPIC = "SCHEDULER_LISTENER_TOPIC";
	public static final String WEBLOGIC_JMS_DEAD_QUEUE = "DEAD_QUEUE";
	public static final String WEBLOGIC_JMS_YFBATCH_QUEUE = "YFBATCH_QUEUE";
	public static final String WEBLOGIC_JMS_RTBATCH_QUEUE = "RTBATCH_QUEUE";
	public static final String WEBLOGIC_JMS_TVS_SERVICE_EXECUTION_QUEUE = "TVS_SERVICE_EXECUTION_QUEUE";
	public static final String WEBLOGIC_JMS_BISTECH_SERVICE_EXECUTION_QUEUE = "BISTECH_SERVICE_EXECUTION_QUEUE";
	public static final String WEBLOGIC_JMS_BISTECH_MESSAGE_PARSER_QUEUE = "BISTECH_MESSAGE_PARSER_QUEUE";
	public static final String WEBLOGIC_JMS_BISTECH_MESSAGE_QUEUE = "BISTECH_MESSAGE_QUEUE";
	public static final String WEBLOGIC_JMS_MERNIS_MALIYE_LOG_QUEUE = "MERNIS_MALIYE_LOG_QUEUE";

	public static final String WEBLOGIC_JMS_UNKNOWN_SHARE_QUEUE = "UNKNOWN_SHARE_QUEUE";
	public static final String WEBLOGIC_JMS_TRANSFER_QUEUE = "TRANSFER_QUEUE";
	public static final String WEBLOGIC_JMS_RIGHTUSING_QUEUE = "RIGHT_USING_QUEUE";
	public static final String WEBLOGIC_JMS_SECURITIES_QUEUE = "SECURITIES_QUEUE";
	public static final String WEBLOGIC_JMS_ACCOUNT_QUEUE = "ACCOUNT_QUEUE";
	public static final String WEBLOGIC_JMS_PON_QUEUE = "PON_QUEUE";
	public static final String WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME = "ACCESSCONTROL_QUEUE";
	public static final String WEBLOGIC_JMS_OI_MESSAGES_QUEUENAME = "OI_MESSAGE_QUEUE";
	public static final String WEBLOGIC_JMS_OI_EXECUTION_QUEUE = "OI_EXECUTION_QUEUE";
	public static final String WEBLOGIC_JMS_TURIB_MESSAGES_QUEUENAME = "TURIB_MESSAGE_QUEUE";
	public static final String WEBLOGIC_JMS_TURIB_EXECUTION_QUEUE = "TURIB_EXECUTION_QUEUE";
	public static final String WEBLOGIC_JMS_TURIB_QUEUE = "TURIB_QUEUE";
	public static final String WEBLOGIC_JMS_ADDRESS_QUEUENAME = "ADDRESS_QUEUE";
	public static final String WEBLOGIC_JMS_REDEMPTION_QUEUENAME = "REDEMPTION_QUEUE";
	public static final String WEBLOGIC_JMS_BALANCE_LOG_QUEUE = "BALANCE_LOG_QUEUE";
	public static final String WEBLOGIC_JMS_KAP_MESSAGE_QUEUE = "KAP_MESSAGE_QUEUE";
	public static final String WEBLOGIC_JMS_ECOMMODITY_QUEUE = "ECOMMODITY_QUEUE";
	public static final String WEBLOGIC_JMS_EDISTRESS_QUEUE = "EDISTRESS_QUEUE";
	public static final String WEBLOGIC_JMS_EDISTRESS_EXECUTION_QUEUE = "EDISTRESS_EXECUTION_QUEUE";
	public static final String WEBLOGIC_JMS_EDISTRESS_CANCELLATION_QUEUE = "EDISTRESS_CANCELLATION_QUEUE";
	

	// Notificaiton Queues
	public static final String WEBLOGIC_JMS_INV_NOTIF_TVS_PREP_QUEUE = "INV_NOTIF_TVS_PREP_QUEUE";
	public static final String WEBLOGIC_JMS_INV_NOTIF_TVS_SEND_QUEUE = "INV_NOTIF_TVS_SEND_QUEUE";
	public static final String WEBLOGIC_JMS_NOTIF_TVS_PREP_QUEUE = "NOTIF_TVS_PREP_QUEUE";
	public static final String WEBLOGIC_JMS_NOTIF_PREP_MAIL_QUEUE = "NOTIF_PREP_MAIL_QUEUE";
	public static final String WEBLOGIC_JMS_NOTIF_PREP_SWIFT_QUEUE = "NOTIF_PREP_SWIFT_QUEUE";
	public static final String WEBLOGIC_JMS_NOTIF_INV_PREP_QUEUE = "NOTIF_INV_PREP_QUEUE";
	public static final String WEBLOGIC_JMS_NOTIF_INV_SEND_QUEUE = "NOTIF_INV_SEND_QUEUE";
	public static final String WEBLOGIC_JMS_NOTIF_TVS_PREP_BISTECH_QUEUE = "NOTIF_TVS_PREP_BISTECH_QUEUE";
	public static final String WEBLOGIC_JMS_NOTIF_PREP_ACL_QUEUE = "NOTIF_PREP_ACL_QUEUE";
	public static final String WEBLOGIC_JMS_NOTIF_PREP_KAP_QUEUE = "NOTIF_PREP_KAP_QUEUE";
	public static final String WEBLOGIC_JMS_NOTIF_PREP_INTEGRATION_QUEUE = "NOTIF_PREP_INTEGRATION_QUEUE";

	// Notificaiton Send Queues
	public static final String WEBLOGIC_JMS_NOTIF_TVS_SEND_QUEUE = "NOTIF_TVS_SEND_QUEUE";
	public static final String WEBLOGIC_JMS_NOTIF_SEND_MAIL_QUEUE = "NOTIF_SEND_MAIL_QUEUE";
	public static final String WEBLOGIC_JMS_NOTIF_SEND_SWIFT_QUEUE = "NOTIF_SEND_SWIFT_QUEUE";
	public static final String WEBLOGIC_JMS_NOTIF_SEND_EMKT_QUEUE = "NOTIF_SEND_EMKT_QUEUE";
	public static final String WEBLOGIC_JMS_NOTIF_TVS_SEND_BISTECH_QUEUE = "NOTIF_TVS_SEND_BISTECH_QUEUE";
	public static final String WEBLOGIC_JMS_NOTIF_SEND_ACL_QUEUE = "NOTIF_SEND_ACL_QUEUE";
	public static final String WEBLOGIC_JMS_NOTIF_SEND_KAP_QUEUE = "NOTIF_SEND_KAP_QUEUE";

	public static final String WEBLOGIC_JMS_SWIFT_EXECUTION_QUEUE = "SWIFT_EXECUTION_QUEUE";

	public static final String JMS_FLAG_AFTER_CONFIRMATION = "T";
	public static final String JMS_FLAG_FINISHED = "F";
	public static final String MSG_EXECUTE_TYPE_SERIAL = "S";
	public static final String MSG_EXECUTE_TYPE_PARALLEL = "P";
	public static final String BISTECH_MESSAGE_STATE_READY_FOR_SERIAL = "S";
	public static final int QUERY_COUNT = 100;

	public static final String REDELIVERY_LIMIT = "_REDELIVERY_LIMIT";

	public static final String DESTINATION_TYPE_JMS_QUEUE = "javax.jms.Queue";
	public static final String DESTINATION_TYPE_JMS_TOPIC = "javax.jms.Topic";

	public static final String CONNECTION_FACTORY_WL = "WL_JMS_XA_CONN_FACT";
	public static final String CONNECTION_FACTORY_TVS = "TVS_JMS_CONN_FACT";
	public static final String CONNECTION_FACTORY_BISTECH = "BISTECH_JMS_CONN_FACT";
	public static final String CONNECTION_FACTORY_WL_FOREIGN = "WL_FOREIGN_JMS_XA_CONN_FACT";

	public static final String QUEUE_CONNECTION_FACTORIES_BIND_NAME = "queueConnectionFactories";
	public static final String TOPIC_CONNECTION_FACTORIES_BIND_NAME = "topicConnectionFactories";
	
	public static final String JMS_XDELIVERY_COUNT = "JMSXDeliveryCount";
}