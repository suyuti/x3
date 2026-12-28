package tr.com.mkk.dao.interfaces;

import java.util.List;

public interface SSCommonDao {
	public static final String DAO_IDENTIFIER = "dao";

	public String getCustomSQL(List<String> paramList);
}