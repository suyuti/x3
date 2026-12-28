package tr.com.mkk.ksp.commonprocess.internal.enums;

public enum MKSTextBoxLetterCase {
	NoCase ("N"),
	LowerCase("L"),
	UpperCase("U");
	
	private String dbValue;
	
	private MKSTextBoxLetterCase(String dbValue) {
		this.dbValue = dbValue;
	}
	
	public static MKSTextBoxLetterCase getLetterCaseFromDBValue(String dbValue){
		for (MKSTextBoxLetterCase letterCase : MKSTextBoxLetterCase.values()) {
			if(letterCase.dbValue.equals(dbValue))
				return letterCase;
		}
		
		return NoCase;
	}
}