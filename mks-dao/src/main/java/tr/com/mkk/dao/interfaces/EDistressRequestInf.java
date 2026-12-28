package tr.com.mkk.dao.interfaces;

import java.math.BigDecimal;

public interface EDistressRequestInf {

	void setOpStat(String opStat);
	
	void setReplyFlag(String replyFlag);

	void setRepeatFlag(String repeatFlag);
	
	void setDormantOpStat(String dormantOpStat);

	String getObjid();

	String getPackageId();

	String getOpStat();

	String getDormantOpStat();
	
	String getRepeatFlag();

	String getHbno();

	String getTaxNo();

	String getTaxOffice();

	BigDecimal getAmount();

	String getName();

	String getSurname();
	
	String getFatherName();

	String getMernis();
}