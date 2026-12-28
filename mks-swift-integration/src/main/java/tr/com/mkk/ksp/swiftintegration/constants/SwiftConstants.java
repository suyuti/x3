package tr.com.mkk.ksp.swiftintegration.constants;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * @author merden
 *
 */
public interface SwiftConstants {

	public final static int SWIFT_RECORD_UNREAD = 0;
	public final static int SWIFT_RECORD_READ = 1;
	public final static int SWIFT_RECORD_ERROR = 2;
	public final static int SWIFT_RECORD_EGK = 3;
	public static final String UNREAD = "0";
	public static final String STATE_READY = "R";

	public static final List<String> SWIFT_EGK_MSG_FUNCTIONS = Collections.synchronizedList(Arrays.asList(new String[] { "NEWMMEET", "CANCMEET" }));
}