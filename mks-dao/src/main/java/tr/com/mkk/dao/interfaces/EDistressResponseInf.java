package tr.com.mkk.dao.interfaces;

public interface EDistressResponseInf {

	void setOpStat(Integer opStat);
	
	void setResponsePackageId(String responsePackageId);
	
	void setResponseOpStat(String responseOpStat);
	
	String getObjid();
	
	String getResponsePackageId();
}