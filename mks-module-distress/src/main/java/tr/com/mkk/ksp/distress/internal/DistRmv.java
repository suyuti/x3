package tr.com.mkk.ksp.distress.internal;

import java.math.BigDecimal;

import tr.com.mkk.ksp.distress.orm.DistressBalance;
import tr.com.mkk.ksp.distress.orm.DistressList;

/**
 * Haciz kaldırma önceliğini hesaplayan sınıf. DISTRESS_BALANCE kayıtlarını
 * sub_account_priority özelliğine göre tersten sıralar...
 * 
 * @author mdemir
 *
 */
public class DistRmv {

	private String refNo;
	private String distInfoOid;
	private DistressList distList;
	private DistressBalance distBalance;
	private Integer subAccPriority;
	private BigDecimal amount;

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public String getRefNo() {
		return refNo;
	}

	public void setDistInfoOid(String distInfoOid) {
		this.distInfoOid = distInfoOid;
	}

	public String getDistInfoOid() {
		return distInfoOid;
	}

	public DistressBalance getDistBalance() {
		return distBalance;
	}

	public void setDistBalance(DistressBalance distBalance) {
		this.distBalance = distBalance;
	}

	public Integer getSubAccPriority() {
		return subAccPriority;
	}

	public void setSubAccPriority(Integer subAccPriority) {
		this.subAccPriority = subAccPriority;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public DistressList getDistList() {
		return distList;
	}

	public void setDistList(DistressList distList) {
		this.distList = distList;
	}

}
