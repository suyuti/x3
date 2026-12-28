/*
 * Created on 15.Kas.2006
 *
 */
package tr.com.mkk.ksp.common.report;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author okayan
 *
 */
public interface ReportIntf {

	public SP generateSQLString(CSBag bagIn) throws Exception;

	public SP generateDWSQLString(CSBag bagIn) throws Exception;

	public CSBag createReport(SP sqlSP) throws CSException;

	public CSBag createZipReport(SP sqlSP) throws CSException;

	public CSBag getdownloadZipFiles(CSBag sqlSP) throws Exception;
	
	public SP getdownloadZipFiles(SP sqlSP) throws KSPException;

}
