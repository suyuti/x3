/*
 * Created on 25.Oca.2005
 */
package tr.com.mkk.ksp.unknownshare.orm;

/**
 * @author abaser
 */
public class Order extends Object {

	private String referans;
	private String index;
	private String kurum;
	private String MIC;
	private String ISIN;
	private String ekTanim;
	private String hesapNo;
	private String strSeriNo;
	private String endSeriNo;
	private String amount;
	private String tertip;
	private String tertipGrubu;
	private String kupur;
	private String hn;
	private String temettu;
	private String ruchan;
	private String dovizKupur;

	/**
	 * @param index
	 * @param kurum
	 * @param mic
	 * @param isin
	 * @param ekTanim
	 * @param hesapNo
	 * @param strSeriNo
	 * @param endSeriNo
	 * @param amount
	 * @param tertip
	 * @param tertipGrubu
	 * @param kupur
	 * @param hn
	 * @param temettu
	 * @param ruchan
	 * @param dovizKupur
	 * @param totalAmount
	 */
	public Order(String index, String kurum, String mic, String isin,
	        String ekTanim, String hesapNo, String strSeriNo, String endSeriNo,
	        String amount, String tertip, String tertipGrubu, String kupur,
	        String hn, String temettu, String ruchan, String dovizKupur) {
		this.index = index;
		this.kurum = kurum;
		MIC = mic;
		ISIN = isin;
		this.ekTanim = ekTanim;
		this.hesapNo = hesapNo;
		this.strSeriNo = strSeriNo;
		this.endSeriNo = endSeriNo;
		this.amount = amount;
		this.tertip = tertip;
		this.tertipGrubu = tertipGrubu;
		this.kupur = kupur;
		this.hn = hn;
		this.temettu = temettu;
		this.ruchan = ruchan;
		this.dovizKupur = dovizKupur;
	}

	/**
	 * @return Returns the amount.
	 */
	public String getAmount() {
		return amount;
	}

	/**
	 * @param amount The amount to set.
	 */
	public void setAmount(String amount) {
		this.amount = amount;
	}

	/**
	 * @return Returns the dovizKupur.
	 */
	public String getDovizKupur() {
		return dovizKupur;
	}

	/**
	 * @param dovizKupur The dovizKupur to set.
	 */
	public void setDovizKupur(String dovizKupur) {
		this.dovizKupur = dovizKupur;
	}

	/**
	 * @return Returns the endSeriNo.
	 */
	public String getEndSeriNo() {
		return endSeriNo;
	}

	/**
	 * @param endSeriNo The endSeriNo to set.
	 */
	public void setEndSeriNo(String endSeriNo) {
		this.endSeriNo = endSeriNo;
	}

	/**
	 * @return Returns the hn.
	 */
	public String getHn() {
		return hn;
	}

	/**
	 * @param hn The hn to set.
	 */
	public void setHn(String hn) {
		this.hn = hn;
	}

	/**
	 * @return Returns the kupur.
	 */
	public String getKupur() {
		return kupur;
	}

	/**
	 * @param kupur The kupur to set.
	 */
	public void setKupur(String kupur) {
		this.kupur = kupur;
	}

	/**
	 * @return Returns the ruchan.
	 */
	public String getRuchan() {
		return ruchan;
	}

	/**
	 * @param ruchan The ruchan to set.
	 */
	public void setRuchan(String ruchan) {
		this.ruchan = ruchan;
	}

	/**
	 * @return Returns the strSeriNo.
	 */
	public String getStrSeriNo() {
		return strSeriNo;
	}

	/**
	 * @param strSeriNo The strSeriNo to set.
	 */
	public void setStrSeriNo(String strSeriNo) {
		this.strSeriNo = strSeriNo;
	}

	/**
	 * @return Returns the temettu.
	 */
	public String getTemettu() {
		return temettu;
	}

	/**
	 * @param temettu The temettu to set.
	 */
	public void setTemettu(String temettu) {
		this.temettu = temettu;
	}

	/**
	 * @return Returns the tertip.
	 */
	public String getTertip() {
		return tertip;
	}

	/**
	 * @param tertip The tertip to set.
	 */
	public void setTertip(String tertip) {
		this.tertip = tertip;
	}

	/**
	 * @return Returns the tertipGrubu.
	 */
	public String getTertipGrubu() {
		return tertipGrubu;
	}

	/**
	 * @param tertipGrubu The tertipGrubu to set.
	 */
	public void setTertipGrubu(String tertipGrubu) {
		this.tertipGrubu = tertipGrubu;
	}

	/**
	 * @return Returns the ekTanim.
	 */
	public String getEkTanim() {
		return ekTanim;
	}

	/**
	 * @param ekTanim The ekTanim to set.
	 */
	public void setEkTanim(String ekTanim) {
		this.ekTanim = ekTanim;
	}

	/**
	 * @return Returns the hesapNo.
	 */
	public String getHesapNo() {
		return hesapNo;
	}

	/**
	 * @param hesapNo The hesapNo to set.
	 */
	public void setHesapNo(String hesapNo) {
		this.hesapNo = hesapNo;
	}

	/**
	 * @return Returns the iSIN.
	 */
	public String getISIN() {
		return ISIN;
	}

	/**
	 * @param isin The iSIN to set.
	 */
	public void setISIN(String isin) {
		ISIN = isin;
	}

	/**
	 * @return Returns the kurum.
	 */
	public String getKurum() {
		return kurum;
	}

	/**
	 * @param kurum The kurum to set.
	 */
	public void setKurum(String kurum) {
		this.kurum = kurum;
	}

	/**
	 * @return Returns the mIC.
	 */
	public String getMIC() {
		return MIC;
	}

	/**
	 * @param mic The mIC to set.
	 */
	public void setMIC(String mic) {
		MIC = mic;
	}

	/**
	 *  
	 */
	public Order() {

	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((ISIN == null) ? 0 : ISIN.hashCode());
		result = prime * result + ((MIC == null) ? 0 : MIC.hashCode());
		result = prime * result
		        + ((dovizKupur == null) ? 0 : dovizKupur.hashCode());
		result = prime * result + ((ekTanim == null) ? 0 : ekTanim.hashCode());
		result = prime * result + ((hesapNo == null) ? 0 : hesapNo.hashCode());
		result = prime * result + ((kurum == null) ? 0 : kurum.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Order other = (Order) obj;
		if (ISIN == null) {
			if (other.ISIN != null)
				return false;
		}
		else if (!ISIN.equals(other.ISIN))
			return false;
		if (MIC == null) {
			if (other.MIC != null)
				return false;
		}
		else if (!MIC.equals(other.MIC))
			return false;
		if (dovizKupur == null) {
			if (other.dovizKupur != null)
				return false;
		}
		else if (!dovizKupur.equals(other.dovizKupur))
			return false;
		if (ekTanim == null) {
			if (other.ekTanim != null)
				return false;
		}
		else if (!ekTanim.equals(other.ekTanim))
			return false;
		if (hesapNo == null) {
			if (other.hesapNo != null)
				return false;
		}
		else if (!hesapNo.equals(other.hesapNo))
			return false;
		if (kurum == null) {
			if (other.kurum != null)
				return false;
		}
		else if (!kurum.equals(other.kurum))
			return false;
		return true;
	}

	/**
	 * @return Returns the index.
	 */
	public String getIndex() {
		return index;
	}

	/**
	 * @param index The index to set.
	 */
	public void setIndex(String index) {
		this.index = index;
	}

	/**
	 * @return Returns the referans.
	 */
	public String getReferans() {
		return referans;
	}

	/**
	 * @param referans The referans to set.
	 */
	public void setReferans(String referans) {
		this.referans = referans;
	}
}