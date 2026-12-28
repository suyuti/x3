package tr.com.mkk.ksp.notification.orm;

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
@DynamicUpdate
@DynamicInsert
@Table(name = "ITFA_SWIFT_NOTIFS")
@Where(clause = "RECORD_STATUS='A'")
public class ItfaSwiftNotif implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MSG_TYPE")
	private int msgType;
	
	@Column(name = "MSG_REF")
	private String msgRef;

	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;

	@Column(name = "EVENT_TYPE")
	private String eventType;

	@Column(name = "SWIFT_PROCESS_REF")
	private String swiftProcessRef;

	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "OST_COUPON_DESC_OID")
	private String ostCouponDescOid;

	@Column(name = "VDMK_COUPON_DESC_OID")
	private String vdmkCouponDescOid;

	@Column(name = "VARANT_DESC_OID")
	private String varantDescOid;

	@Column(name = "DIBS_COUPONS_OID")
	private String dibsCouponsOid;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public int getMsgType() {
		return msgType;
	}

	public void setMsgType(int msgType) {
		this.msgType = msgType;
	}

	public String getMsgRef() {
		return msgRef;
	}

	public void setMsgRef(String msgRef) {
		this.msgRef = msgRef;
	}

	public String getMsgFunctionOid() {
		return msgFunctionOid;
	}

	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	public String getEventType() {
		return eventType;
	}

	public void setEventType(String eventType) {
		this.eventType = eventType;
	}

	public void setSwiftProcessRef(String swiftProcessRef) {
		this.swiftProcessRef = swiftProcessRef;
	}

	public String getSwiftProcessRef() {
		return swiftProcessRef;
	}

	public String getIsinOid() {
		return isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public String getOstCouponDescOid() {
		return ostCouponDescOid;
	}

	public void setOstCouponDescOid(String ostCouponDescOid) {
		this.ostCouponDescOid = ostCouponDescOid;
	}

	public String getVdmkCouponDescOid() {
		return vdmkCouponDescOid;
	}

	public void setVdmkCouponDescOid(String vdmkCouponDescOid) {
		this.vdmkCouponDescOid = vdmkCouponDescOid;
	}

	public void setVarantDescOid(String varantDescOid) {
		this.varantDescOid = varantDescOid;
	}

	public String getVarantDescOid() {
		return varantDescOid;
	}

	public void setDibsCouponsOid(String dibsCouponsOid) {
		this.dibsCouponsOid = dibsCouponsOid;
	}

	public String getDibsCouponsOid() {
		return dibsCouponsOid;
	}

	public ItfaSwiftNotif() {
	}

	public ItfaSwiftNotif(String objid, int msgType, String msgRef, String msgFunctionOid, String eventType, String isinOid, String ostCouponDescOid,
	        String vdmkCouponDescOid, String varantDescOid) {
		this.objid = objid;
		this.msgType = msgType;
		this.msgRef = msgRef;
		this.msgFunctionOid = msgFunctionOid;
		this.eventType = eventType;
		this.isinOid = isinOid;
		this.ostCouponDescOid = ostCouponDescOid;
		this.vdmkCouponDescOid = vdmkCouponDescOid;
		this.varantDescOid = varantDescOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ItfaSwiftNotif))
			return false;
		ItfaSwiftNotif castOther = (ItfaSwiftNotif) other;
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
