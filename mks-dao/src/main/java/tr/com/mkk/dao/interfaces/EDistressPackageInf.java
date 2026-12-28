package tr.com.mkk.dao.interfaces;

public interface EDistressPackageInf {

	void setOpStat(String opStat);
	
	void setReadFlag(int readFlag);
	
	int getRecordCount();
	
	String getObjid();
	
	String getOpStat();

	String getPackageId();
	
	String getPackageContentDate();
}