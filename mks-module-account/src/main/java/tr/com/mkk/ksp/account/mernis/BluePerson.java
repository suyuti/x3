package tr.com.mkk.ksp.account.mernis;

import java.io.Serializable;

public class BluePerson extends Person implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7440356977974839720L;

	public BluePerson() {
		super();
	}

	public void setNationalityDesc(String nationalityDesc) {
		this.nationalityDesc = nationalityDesc;
	}

	public String getNationalityDesc() {
		return nationalityDesc;
	}

	public void setNationalityCode(int nationalityCode) {
		this.nationalityCode = nationalityCode;
	}

	public int getNationalityCode() {
		return nationalityCode;
	}

	private int nationalityCode;
	private String nationalityDesc;

}
