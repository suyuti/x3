package tr.com.mkk.ksp.dibs.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "DIBS_HABR_GENL_DETAILS")
@Where(clause = "RECORD_STATUS='A'")
public class DIBSHabrGenlDetail implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "EMKTMASTER_OID")
	private String emktMasterOid;

	@Column(name = "DEPO_DEVIR_OID")
	private String depoDevirOid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "SDR_TCKN_VKN")
	private String sdrTcknVkn;

	@Column(name = "SDR_INV_NAME")
	private String sdrInvName;

	@Column(name = "SDR_ACC_NO")
	private String sdrAccNo;

	@Column(name = "ADDRESS")
	private String address;

	/** full constructor */
	public DIBSHabrGenlDetail(String emktMasterOid, String depoDevirOid, String msgIdOid, String sdrTcknVkn, String sdrInvName, String sdrAccNo,
	        String address) {
		this.emktMasterOid = emktMasterOid;
		this.depoDevirOid = depoDevirOid;
		this.msgIdOid = msgIdOid;
		this.sdrTcknVkn = sdrTcknVkn;
		this.sdrInvName = sdrInvName;
		this.sdrAccNo = sdrAccNo;
		this.address = address;
	}

	/** default constructor */
	public DIBSHabrGenlDetail() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getEmktMasterOid() {
		return this.emktMasterOid;
	}

	public void setEmktMasterOid(String emktMasterOid) {
		this.emktMasterOid = emktMasterOid;
	}

	public String getDepoDevirOid() {
		return this.depoDevirOid;
	}

	public void setDepoDevirOid(String depoDevirOid) {
		this.depoDevirOid = depoDevirOid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getSdrTcknVkn() {
		return this.sdrTcknVkn;
	}

	public void setSdrTcknVkn(String sdrTcknVkn) {
		this.sdrTcknVkn = sdrTcknVkn;
	}

	public String getSdrInvName() {
		return this.sdrInvName;
	}

	public void setSdrInvName(String sdrInvName) {
		this.sdrInvName = sdrInvName;
	}

	public String getSdrAccNo() {
		return this.sdrAccNo;
	}

	public void setSdrAccNo(String sdrAccNo) {
		this.sdrAccNo = sdrAccNo;
	}

	public String getAddress() {
		return this.address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DIBSHabrGenlDetail))
			return false;
		DIBSHabrGenlDetail castOther = (DIBSHabrGenlDetail) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

}
