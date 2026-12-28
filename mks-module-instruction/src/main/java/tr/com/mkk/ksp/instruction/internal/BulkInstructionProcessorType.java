package tr.com.mkk.ksp.instruction.internal;

import java.util.ArrayList;
import java.util.List;

import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;

public enum BulkInstructionProcessorType {

	OR15("OR15 Engine",
	        JMSConstants.WEBLOGIC_JMS_INSTRUCTION_QUEUE,
	        MksServiceEnum.INSTRUCTION_EXECUTE_BULK_INSTRUCTIONS,
	        "OR15_PACKAGE_SIZE",
	        "OR15_GROUP_SIZE",
	        "OR15_ABORT_EXECUTION",
	        "BULK_INST_RUN_INST_CODES",
	        "BULK_INST_RUN_INST_CODES_TO_CSD"),

	OR15_TRADE("OR15 Trade Engine",
	        JMSConstants.WEBLOGIC_JMS_INSTRUCTION_QUEUE_FOR_TRADE,
	        MksServiceEnum.INSTRUCTION_EXECUTE_BULK_INSTRUCTIONS,
	        "OR15_PACKAGE_SIZE_FOR_TRADING",
	        "OR15_GROUP_SIZE_FOR_TRADING",
	        "OR15_ABORT_EXECUTION_TRADING",
	        "TRADE_BULK_INST_RUN_INST_CODES",
	        "TRADE_BULK_INST_RUN_INST_CODES_TO_CSD");

	private BulkInstructionProcessorType(String processDesc, String queueName, MksServiceEnum serviceName, String packageSizeGPName, String groupSizeGPName, String abortExecutionGPName, String instCodeListGPName, String instCodeListByToCsdGPName) {
		this.processDesc = processDesc;
		this.queueName = queueName;
		this.serviceName = serviceName;
		this.packageSizeGPName = packageSizeGPName;
		this.groupSizeGPName = groupSizeGPName;
		this.abortExecutionGPName = abortExecutionGPName;
		this.instCodeListGPName = instCodeListGPName;
		this.instCodeListByToCsdGPName = instCodeListByToCsdGPName;
	}

	private String processDesc;
	private String queueName;
	private MksServiceEnum serviceName;
	private String packageSizeGPName;
	private String groupSizeGPName;
	private String abortExecutionGPName;
	private String instCodeListGPName;
	private String instCodeListByToCsdGPName;

	public String getProcessDesc() {
		return processDesc;
	}

	public String getQueueName() {
		return queueName;
	}

	public MksServiceEnum getServiceName() {
		return serviceName;
	}

	public String getPackageSizeGP() {
		return packageSizeGPName;
	}

	public String getInstCodeListGPName() {
		return instCodeListGPName;
	}

	public String getInstCodeListByToCsdGPName() {
		return instCodeListByToCsdGPName;
	}

	public String getAbortExecutionGPName() {
		return abortExecutionGPName;
	}

	public int getPackageSize() {
		return Integer.parseInt(CacheUtil.getGeneralParamValue(packageSizeGPName, "1000"));
	}
	
	public int getGroupSize() {
		return Integer.parseInt(CacheUtil.getGeneralParamValue(groupSizeGPName, "100"));
	}
	
	public boolean isAbortExecution() {
		return CacheUtil.getGeneralParamValue(abortExecutionGPName, KSPConstants.HAYIR).equals(KSPConstants.EVET);
	}

	public List<String> getInstCodeList() {
		return CacheUtil.getGeneralParamValueAsList(instCodeListGPName);
	}

	public List<String> getInstCodeListByToCsd() {
		return CacheUtil.getGeneralParamValueAsList(instCodeListByToCsdGPName);
	}
	
	public static List<String> getAllInstCodeList() {
		List<String> allInstCodeList = new ArrayList<>();
		
		for (BulkInstructionProcessorType processorType : values())
			allInstCodeList.addAll(processorType.getInstCodeList());
		
		return allInstCodeList;
	}
	
	public static List<String> getAllInstCodeListByToCsd() {
		List<String> instCodeListByToCsd = new ArrayList<>();
		
		for (BulkInstructionProcessorType processorType : values())
			instCodeListByToCsd.addAll(processorType.getInstCodeListByToCsd());
		
		return instCodeListByToCsd;
	}
	
	public static BulkInstructionProcessorType valueOfByProcessDesc(String processDesc) {
		for (BulkInstructionProcessorType processorType : values())
			if(processorType.getProcessDesc().equals(processDesc))
				return processorType;
		
		return BulkInstructionProcessorType.OR15_TRADE;
	}
	
}