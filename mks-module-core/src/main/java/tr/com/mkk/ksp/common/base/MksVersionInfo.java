package tr.com.mkk.ksp.common.base;

import java.util.jar.Attributes;
import java.util.jar.Manifest;

import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class MksVersionInfo {

	private static String implementationTitle;
	private static String implementationVersion;
	private static String buildNumber;

	public static void init(Manifest manifest) {
		Attributes attributes = manifest.getMainAttributes();
		implementationTitle = attributes.getValue("Implementation-Title");
		implementationVersion = attributes.getValue("Implementation-Version");
		buildNumber = attributes.getValue("Hudson-Build-Number");
		MkkLogger.log(MkkLevel.INFO, "Implementation-Title :" + implementationTitle + " Implementation-Version :" + getImplementationVersion());
	}

	public static String getImplementationTitle() {
		return implementationTitle;
	}

	public static String getImplementationVersion() {
		return implementationVersion + "-" + buildNumber;
	}

	public static String getProjectVersion() {
		return implementationVersion;
	}
	
	public static String getMajorProjectVersion() {
		return implementationVersion.contains("-") ? implementationVersion.substring(0, implementationVersion.indexOf("-")) : implementationVersion;
	}

}
