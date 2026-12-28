package tr.com.mkk.ksp.common.menu.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "MKK_MENU_PAGE_FUNCS")
@Where(clause = "RECORD_STATUS='A'")
public class MkkMenuPageFunc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MSG_TYPE")
	private String msgType;

	@Column(name = "MSG_PURPOSE")
	private String msgPurpose;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MKK_MENU_PAGE_OID")
	private MkkMenuPage mkkMenuPage;

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/** full constructor */
	public MkkMenuPageFunc(MkkMenuPage mkkMenuPage, String msgType, String msgPurpose) {
		this.mkkMenuPage = mkkMenuPage;
		this.msgType = msgType;
		this.msgPurpose = msgPurpose;
	}

	/** default constructor */
	public MkkMenuPageFunc() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgType() {
		return msgType;
	}

	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}

	public String getMsgPurpose() {
		return msgPurpose;
	}

	public void setMsgPurpose(String msgPurpose) {
		this.msgPurpose = msgPurpose;
	}

	public MkkMenuPage getMkkMenuPage() {
		return mkkMenuPage;
	}

	public void setMkkMenuPage(MkkMenuPage mkkMenuPage) {
		this.mkkMenuPage = mkkMenuPage;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MkkMenuPageFunc))
			return false;
		MkkMenuPageFunc castOther = (MkkMenuPageFunc) other;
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