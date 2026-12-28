package tr.com.mkk.ksp.account.mernis;

import java.io.Serializable;

public class ForeignPerson extends Person implements Serializable {

	public ForeignPerson() {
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

	private static final long serialVersionUID = 5633453322715292933L;
}
