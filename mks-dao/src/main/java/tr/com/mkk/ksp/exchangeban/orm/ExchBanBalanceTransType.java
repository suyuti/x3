package tr.com.mkk.ksp.exchangeban.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "exch_ban_balance_trans_type")
@Where(clause = "RECORD_STATUS='A'")
public class ExchBanBalanceTransType implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@Column(name = "TRANS_CODE")
	private String banBalanceTransTypeCode;

	/** nullable persistent field */
	@Column(name = "TRANS_DESC")
	private String banBalanceTransTypeDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** default constructor */
	public ExchBanBalanceTransType() {
	}

	public String getBanBalanceTransTypeCode() {
		return banBalanceTransTypeCode;
	}

	public void setBanBalanceTransTypeCode(String banBalanceTransTypeCode) {
		this.banBalanceTransTypeCode = banBalanceTransTypeCode;
	}

	public String getBanBalanceTransTypeDesc() {
		return banBalanceTransTypeDesc;
	}

	public void setBanBalanceTransTypeDesc(String banBalanceTransTypeDesc) {
		this.banBalanceTransTypeDesc = banBalanceTransTypeDesc;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

}
