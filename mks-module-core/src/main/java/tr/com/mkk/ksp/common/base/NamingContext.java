package tr.com.mkk.ksp.common.base;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

public class NamingContext {
	
	private static Context ctx = null;

	public static Context getContext() throws NamingException {
		if (null == ctx)
			ctx = new InitialContext();
		return ctx;
	}

}
