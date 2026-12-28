package tr.com.mkk.ksp.instruction.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;

@MksCacheable(cacheName = "ElusInstCodeRelation")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "ELUS_INST_CODE_RELATIONS")
@Where(clause = "RECORD_STATUS='A'")
public class ElusInstCodeRelation implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@MksIndexedField
	@MksDisplayField(header = "Talimat Oid")
	@NotNull(message = "[ELUS_INST_CODE_RELATIONS] tablosundaki [INST_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INST_CODE_OID")
	private String instCodeOid;

	/** nullable persistent field */
	@Column(name = "BLOCKAGE_INST_CODE")
	private String blockageInstCode;

	/** nullable persistent field */
	@Column(name = "BLOCKAGE_SUB_ACCOUNT")
	private String blockageSubAccount;

	/** nullable persistent field */
	@MksDisplayField(header = "İptal Talimat Kodu")
	@Column(name = "CANCEL_INST_CODE")
	private String cancelInstCode;

	/** nullable persistent field */
	@MksDisplayField(header = "Gerçekleştirme Talimat Kodu")
	@Column(name = "REALIZE_INST_CODE")
	private String realizeInstCode;

	/** nullable persistent field */
	@MksDisplayField(header = "İşlem Türü")
	@NotNull(message = "[ELUS_INST_CODE_RELATIONS] tablosundaki [INST_CODE_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "INST_CODE_TYPE")
	private String instCodeType;

	/** nullable persistent field */
	@Column(name = "ORDER_FLAG")
	private String orderFlag;

	/** default constructor */
	public ElusInstCodeRelation() {
	}

	public String getInstCodeOid() {
		return instCodeOid;
	}

	public void setInstCodeOid(String instCodeOid) {
		this.instCodeOid = instCodeOid;
	}

	public String getBlockageInstCode() {
		return this.blockageInstCode;
	}

	public void setBlockageSubAccount(String blockageSubAccount) {
		this.blockageSubAccount = blockageSubAccount;
	}

	public String getBlockageSubAccount() {
		return this.blockageSubAccount;
	}

	public void setBlockageInstCode(String blockageInstCode) {
		this.blockageInstCode = blockageInstCode;
	}

	public String getCancelInstCode() {
		return this.cancelInstCode;
	}

	public void setCancelInstCode(String cancelInstCode) {
		this.cancelInstCode = cancelInstCode;
	}

	public String getRealizeInstCode() {
		return this.realizeInstCode;
	}

	public void setRealizeInstCode(String realizeInstCode) {
		this.realizeInstCode = realizeInstCode;
	}

	public String getInstCodeType() {
		return this.instCodeType;
	}

	public void setInstCodeType(String instCodeType) {
		this.instCodeType = instCodeType;
	}

	public String getOrderFlag() {
		return this.orderFlag;
	}

	public void setOrderFlag(String orderFlag) {
		this.orderFlag = orderFlag;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ElusInstCodeRelation))
			return false;
		ElusInstCodeRelation castOther = (ElusInstCodeRelation) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}
}
