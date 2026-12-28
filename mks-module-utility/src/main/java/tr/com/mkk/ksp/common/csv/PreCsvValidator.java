package tr.com.mkk.ksp.common.csv;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

public abstract class PreCsvValidator {

	public abstract void validateCSV(SP csvSP) throws KSPException;

}
