package tr.com.mkk.ksp.account.mernis;

import java.io.Serializable;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

public class TaxIdentityInfo implements Serializable {

	private static final long serialVersionUID = 5633453322715292931L;

	private String firstName;
	private String lastName;
	private String title;
	private String taxNo;
	private String taxCode;
	private String taxOfficeName;
	private String commpanyType;
	private String fatherName;
	private String iseBaslamaTarihi;
	private String isiBirakmaTarihi;
	private String faalTerkBilgisi;
	private String potansiyelMi;
	private int errCode;
	private String errDesc;

	private List<AddressInfo> adresList;
	private List<JobInfo> jobList;

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getTaxNo() {
		return taxNo;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	public String getTaxCode() {
		return taxCode;
	}

	public void setTaxCode(String taxCode) {
		this.taxCode = taxCode;
	}

	public String getTaxOfficeName() {
		return taxOfficeName;
	}

	public void setTaxOfficeName(String taxOfficeName) {
		this.taxOfficeName = taxOfficeName;
	}

	public String getCommpanyType() {
		return commpanyType;
	}

	public void setCommpanyType(String commpanyType) {
		this.commpanyType = commpanyType;
	}

	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public String getIseBaslamaTarihi() {
		return iseBaslamaTarihi;
	}

	public void setIseBaslamaTarihi(String iseBaslamaTarihi) {
		this.iseBaslamaTarihi = iseBaslamaTarihi;
	}

	public String getIsiBirakmaTarihi() {
		return isiBirakmaTarihi;
	}

	public void setIsiBirakmaTarihi(String isiBirakmaTarihi) {
		this.isiBirakmaTarihi = isiBirakmaTarihi;
	}

	public String getFaalTerkBilgisi() {
		return faalTerkBilgisi;
	}

	public void setFaalTerkBilgisi(String faalTerkBilgisi) {
		this.faalTerkBilgisi = faalTerkBilgisi;
	}

	public String getPotansiyelMi() {
		return potansiyelMi;
	}

	public void setPotansiyelMi(String potansiyelMi) {
		this.potansiyelMi = potansiyelMi;
	}

	public int getErrCode() {
		return errCode;
	}

	public void setErrDesc(String errDesc) {
		this.errDesc = errDesc;
	}

	public String getErrDesc() {
		return errDesc;
	}

	public void setErrCode(int errCode) {
		this.errCode = errCode;
	}

	public List<AddressInfo> getAdresList() {
		return adresList;
	}

	public void setAdresList(List<AddressInfo> adresList) {
		this.adresList = adresList;
	}

	public List<JobInfo> getJobList() {
		return jobList;
	}

	public void setJobList(List<JobInfo> jobList) {
		this.jobList = jobList;
	}

	public String getTitle() {
		this.title = StringUtils.isEmpty(this.firstName) ? (this.firstName + this.lastName) : "";
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public static class AddressInfo {

		private String caddeSokak;
		private String daireNo;
		private String ilKodu;
		private String ilceAdi;
		private String kapiNo;
		private String mahalleSemt;
		private String addressType;

		public String getCaddeSokak() {
			return caddeSokak;
		}

		public void setCaddeSokak(String caddeSokak) {
			this.caddeSokak = caddeSokak;
		}

		public String getDaireNo() {
			return daireNo;
		}

		public void setDaireNo(String daireNo) {
			this.daireNo = daireNo;
		}

		public String getIlKodu() {
			return ilKodu;
		}

		public void setIlKodu(String ilKodu) {
			this.ilKodu = ilKodu;
		}

		public String getIlceAdi() {
			return ilceAdi;
		}

		public void setIlceAdi(String ilceAdi) {
			this.ilceAdi = ilceAdi;
		}

		public String getKapiNo() {
			return kapiNo;
		}

		public void setKapiNo(String kapiNo) {
			this.kapiNo = kapiNo;
		}

		public String getMahalleSemt() {
			return mahalleSemt;
		}

		public void setMahalleSemt(String mahalleSemt) {
			this.mahalleSemt = mahalleSemt;
		}

		public String getAddressType() {
			return addressType;
		}

		public void setAddressType(String addressType) {
			this.addressType = addressType;
		}

	}

	public static class JobInfo {

		private String meslekAdi;
		private String meslekKodu;

		public String getMeslekAdi() {
			return meslekAdi;
		}

		public void setMeslekAdi(String meslekAdi) {
			this.meslekAdi = meslekAdi;
		}

		public String getMeslekKodu() {
			return meslekKodu;
		}

		public void setMeslekKodu(String meslekKodu) {
			this.meslekKodu = meslekKodu;
		}

		public String getSektorCode() {
			if (StringUtils.isNotBlank(meslekKodu) && meslekKodu.length() > 1)
				return meslekKodu.substring(0, 2);
			else
				return "";
		}

		public String getAltSektorCode() {
			if (StringUtils.isNotBlank(meslekKodu) && meslekKodu.length() > 5)
				return meslekKodu.substring(2, 6);
			else
				return "";
		}

	}

}
