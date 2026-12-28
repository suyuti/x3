package tr.com.mkk.ksp.core.constants;

public enum MksComponent {

	AccessControl("mks-module-accesscontrol"),
	Account("mks-module-account"),
	Bankrupt("mks-module-bankrupt"),
	Cash("mks-module-cash"),
	Collateral("mks-module-collateral"),
	Common("mks-module-commmons"),
	CommonProcess("mks-module-commonprocess"),
	Dibs("mks-module-dibs"),
	Distress("mks-module-distress"),
	DVP("mks-module-dvp"),
	DVPE("mks-module-dvpe"),
	Ecommodity("mks-module-ecommodity"),
	EcommodityTrade("mks-module-ecommodity-trade"),
	MksEmktIntegration("mks-emkt-integration"),
	Erec("mks-module-erec"),
	ExchangeBan("mks-module-exchangeban"),
	ExchangeTradeFund("mks-module-exchangetradefund"),
	EDistress("mks-module-edistress"),
	GeneralAssembly("mks-module-generalassembly"),
	Income("mks-module-income"),
	Instruction("mks-module-instruction"),
	InvBlockage("mks-module-invblockage"),
	Management("mks-module-management"),
	Member("mks-module-member"),
	Mevitas("mks-module-mevitas"),
	MutualFund("mks-module-mutualfund"),
	Notification("mks-module-notification"),
	OHSP("mks-module-ohsp"),
	Pon("mks-module-pon"),
	Redemption("mks-module-redemption"),
	Retention("mks-module-retention"),
	RightUsing("mks-module-rightusing"),
	SDD("mks-module-sdd"),
	Securities("mks-module-securities"),
	Security("mks-module-security"),
	SmsIntegration("mks-module-smsintegration"),
	SystemDefinition("mks-module-systemdefinition"),
	Trade("mks-module-trade"),
	Transfer("mks-module-transfer"),
	Fop("mks-module-fop"),
	UnknownShare("mks-module-unknownshare"),
	BistechIntegration("mks-bistech-integration"),
	MksModuleCore("mks-module-core"),
	IVRIntegration("mks-ivr-integration"),
	TVSMQIntegration("mks-tvs-mq-integration"),
	WS_Integration("mks-ws-integration"),
	Swift_Integration("mks-swift-integration"),
	Online_Integration("mks-online-integration"),
	Kap_Integration("mks-kap-integration"),;

	private String moduleName = null;

	private MksComponent(String moduleName) {
		this.moduleName = moduleName;
	}

	public String getModuleName() {
		return moduleName;
	}
}