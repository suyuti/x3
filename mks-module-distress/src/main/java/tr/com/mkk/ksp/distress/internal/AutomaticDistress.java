
package tr.com.mkk.ksp.distress.internal;

import java.math.BigDecimal;

/**
 * Otomatik haciz için yazılmış yardımcı bir sınıftır
 */
public class AutomaticDistress {

	private String csdMbrId;
	private String csdAccId;
	private String csdSubAcc;
	private String mic;
	private String isin;
	private String addDefCode;
	private String rtOid;
	private String gkOid;
	private String hcOid;
	private BigDecimal csdSubAccPriority;
	private BigDecimal endeksPriority;
	private BigDecimal micPriority;
	private BigDecimal securityTypePriority;
	private BigDecimal addDefPriority;
	private BigDecimal tlValue;
	private BigDecimal partnerPct;
	private String jointAcc;
	private BigDecimal balance;
	private int distInfoCount;
	private String invRegNoOid;
	private String isFon;
	private String isOst;
	private String isDibs;
	private String isVr;
	private String isVdk;
	private String isCrossListed;
	private boolean isGold;
	private boolean isElus;
	private String secPrice;

	/**
	 * 
	 */
	public AutomaticDistress() {
		super();
	}

	/**
	 * @return
	 */
	public String getCsdAccId() {
		return csdAccId;
	}

	/**
	 * @return
	 */
	public String getCsdMbrId() {
		return csdMbrId;
	}

	/**
	 * @return
	 */
	public String getCsdSubAcc() {
		return csdSubAcc;
	}

	/**
	 * @return
	 */
	public BigDecimal getCsdSubAccPriority() {
		return csdSubAccPriority;
	}

	/**
	 * @return
	 */
	public BigDecimal getEndeksPriority() {
		return endeksPriority;
	}

	/**
	 * @return
	 */
	public String getGkOid() {
		return gkOid;
	}

	/**
	 * @return
	 */
	public String getIsin() {
		return isin;
	}

	/**
	 * @return
	 */
	public String getMic() {
		return mic;
	}

	/**
	 * @return
	 */
	public BigDecimal getMicPriority() {
		return micPriority;
	}

	/**
	 * @return
	 */
	public String getRtOid() {
		return rtOid;
	}

	/**
	 * @return
	 */
	public BigDecimal getSecurityTypePriority() {
		return securityTypePriority;
	}

	/**
	 * @return
	 */
	public BigDecimal getTlValue() {
		return tlValue;
	}

	/**
	 * @param string
	 */
	public void setCsdAccId(String string) {
		csdAccId = string;
	}

	/**
	 * @param string
	 */
	public void setCsdMbrId(String string) {
		csdMbrId = string;
	}

	/**
	 * @param string
	 */
	public void setCsdSubAcc(String string) {
		csdSubAcc = string;
	}

	/**
	 * @param decimal
	 */
	public void setCsdSubAccPriority(BigDecimal decimal) {
		csdSubAccPriority = decimal;
	}

	/**
	 * @param decimal
	 */
	public void setEndeksPriority(BigDecimal decimal) {
		endeksPriority = decimal;
	}

	/**
	 * @param string
	 */
	public void setGkOid(String string) {
		gkOid = string;
	}

	/**
	 * @param string
	 */
	public void setIsin(String string) {
		isin = string;
	}

	/**
	 * @param string
	 */
	public void setMic(String string) {
		mic = string;
	}

	/**
	 * @param decimal
	 */
	public void setMicPriority(BigDecimal decimal) {
		micPriority = decimal;
	}

	/**
	 * @param string
	 */
	public void setRtOid(String string) {
		rtOid = string;
	}

	/**
	 * @param decimal
	 */
	public void setSecurityTypePriority(BigDecimal decimal) {
		securityTypePriority = decimal;
	}

	/**
	 * @param decimal
	 */
	public void setTlValue(BigDecimal decimal) {
		tlValue = decimal;
	}

	/**
	 * @return
	 */
	public String getAddDefCode() {
		return addDefCode;
	}

	/**
	 * @param string
	 */
	public void setAddDefCode(String string) {
		addDefCode = string;
	}

	/**
	 * @return
	 */
	public BigDecimal getPartnerPct() {
		return partnerPct;
	}

	/**
	 * @param decimal
	 */
	public void setPartnerPct(BigDecimal decimal) {
		partnerPct = decimal;
	}

	/**
	 * @return
	 */
	public BigDecimal getBalance() {
		return balance;
	}

	/**
	 * @param decimal
	 */
	public void setBalance(BigDecimal decimal) {
		balance = decimal;
	}

	public BigDecimal getAddDefPriority() {
		return addDefPriority;
	}

	public void setAddDefPriority(BigDecimal addDefPriority) {
		this.addDefPriority = addDefPriority;
	}

	public int getDistInfoCount() {
		return distInfoCount;
	}

	public void setDistInfoCount(int distInfoCount) {
		this.distInfoCount = distInfoCount;
	}

	public String getHcOid() {
		return hcOid;
	}

	public void setHcOid(String hcOid) {
		this.hcOid = hcOid;
	}

	public String getJointAcc() {
		return jointAcc;
	}

	public void setJointAcc(String jointAcc) {
		this.jointAcc = jointAcc;
	}

	public String getInvRegNoOid() {
		return invRegNoOid;
	}

	public void setInvRegNoOid(String invRegNoOid) {
		this.invRegNoOid = invRegNoOid;
	}

	public String isFon() {
		return isFon;
	}

	public void setFon(String isFon) {
		this.isFon = isFon;
	}

	public String isOst() {
		return isOst;
	}

	public void setOst(String isOst) {
		this.isOst = isOst;
	}

	public String isDibs() {
		return isDibs;
	}

	public void setDibs(String isDibs) {
		this.isDibs = isDibs;
	}

	public String isVr() {
		return isVr;
	}

	public void setVr(String isVr) {
		this.isVr = isVr;
	}

	public String isVdk() {
		return isVdk;
	}

	public void setVdk(String isVdk) {
		this.isVdk = isVdk;
	}

	public String isCrossListed() {
		return isCrossListed;
	}

	public void setCrossListed(String crossListed) {
		this.isCrossListed = crossListed;
	}

	public boolean isGold() {
		return isGold;
	}

	public void setGold(boolean isGold) {
		this.isGold = isGold;
	}

	public boolean isElus() {
		return isElus;
	}

	public void setElus(boolean isElus) {
		this.isElus = isElus;
	}

	public String getSecPrice() {
		return secPrice;
	}

	public void setSecPrice(String secPrice) {
		this.secPrice = secPrice;
	}

}// end of class