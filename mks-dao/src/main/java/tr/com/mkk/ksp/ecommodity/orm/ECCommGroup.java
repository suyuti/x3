package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.interfaces.SSCommonDao;
import tr.com.mkk.dao.util.HibernateUtil;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EC_COMM_GROUPS")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "ECCommGroupCache")
public class ECCommGroup implements Serializable, SSCommonDao {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_COMM_GROUPS] tablosundaki [GROUP_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "GROUP_CODE")
	@MksIndexedField
	@MksDisplayField(header = "Grup Kodu")
	private String groupCode;

	@Column(name = "GROUP_DESC")
	@MksDisplayField(header = "Grup Açıklaması")
	private String groupDesc;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "STATUS")
	@MksDisplayField(header = "Durum")
	private String status;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "COMM_TYPE_OID")
	private ECCommodityType commType;

	/** full constructor */
	public ECCommGroup(String groupCode, String groupDesc, String recordStatus,
	        tr.com.mkk.ksp.ecommodity.orm.ECCommodityType commType) {
		this.groupCode = groupCode;
		this.groupDesc = groupDesc;
		this.recordStatus = recordStatus;
		this.commType = commType;
	}

	/** default constructor */
	public ECCommGroup() {
	}

	/** minimal constructor */
	public ECCommGroup(String groupCode, tr.com.mkk.ksp.ecommodity.orm.ECCommodityType commType) {
		this.groupCode = groupCode;
		this.commType = commType;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getGroupCode() {
		return this.groupCode;
	}

	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}

	public String getGroupDesc() {
		return this.groupDesc;
	}

	public void setGroupDesc(String groupDesc) {
		this.groupDesc = groupDesc;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECCommodityType getCommType() {
		return this.commType;
	}

	public void setCommType(tr.com.mkk.ksp.ecommodity.orm.ECCommodityType commType) {
		this.commType = commType;
	}

	public String getSecTypeCode() {
		if (commType != null)
			return commType.getSecTypeCode();
		else
			return null;
	}

	public void setCommTypeObjid(String commTypeObjid) throws DaoException {
		setCommType((ECCommodityType) (HibernateUtil.getSession().get(ECCommodityType.class, commTypeObjid)));
	}

	public String getCommTypeObjid() {
		if (commType != null)
			return commType.getObjid();
		else
			return null;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public boolean isActive() {
		return StringUtils.equals(this.status, "A");
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECCommGroup))
			return false;
		ECCommGroup castOther = (ECCommGroup) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getCustomSQL(List<String> paramList) {
		String customSQL = "select " + DAO_IDENTIFIER + " from " + getClass().getSimpleName() + " " + DAO_IDENTIFIER + " where 1=1 ";
		if (paramList.contains("secTypeCode"))
			customSQL += " and " + DAO_IDENTIFIER + ".commType.secTypeCode " + " = :secTypeCode ";

		return customSQL;
	}
}