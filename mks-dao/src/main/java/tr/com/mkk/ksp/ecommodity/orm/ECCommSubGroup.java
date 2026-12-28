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
@Table(name = "EC_COMM_SUB_GROUPS")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "ECCommSubGroupCache")
public class ECCommSubGroup implements Serializable, SSCommonDao {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_COMM_SUB_GROUPS] tablosundaki [SUB_GROUP_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "SUB_GROUP_CODE")
	@MksIndexedField
	@MksDisplayField(header = "Alt Grup Kodu")
	private String subGroupCode;

	@Column(name = "SUB_GROUP_DESC")
	@MksDisplayField(header = "Alt Grup Açıklaması")
	private String subGroupDesc;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "STATUS")
	@MksDisplayField(header = "Durum")
	private String status;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "GROUP_OID")
	private ECCommGroup group;

	/** full constructor */
	public ECCommSubGroup(String subGroupCode, String subGroupDesc, String recordStatus,
	        tr.com.mkk.ksp.ecommodity.orm.ECCommGroup group) {
		this.subGroupCode = subGroupCode;
		this.subGroupDesc = subGroupDesc;
		this.recordStatus = recordStatus;
		this.group = group;
	}

	/** default constructor */
	public ECCommSubGroup() {
	}

	/** minimal constructor */
	public ECCommSubGroup(String subGroupCode, tr.com.mkk.ksp.ecommodity.orm.ECCommGroup group) {
		this.subGroupCode = subGroupCode;
		this.group = group;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSubGroupCode() {
		return this.subGroupCode;
	}

	public void setSubGroupCode(String subGroupCode) {
		this.subGroupCode = subGroupCode;
	}

	public String getSubGroupDesc() {
		return this.subGroupDesc;
	}

	public void setSubGroupDesc(String subGroupDesc) {
		this.subGroupDesc = subGroupDesc;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECCommGroup getGroup() {
		return this.group;
	}

	public void setGroup(tr.com.mkk.ksp.ecommodity.orm.ECCommGroup group) {
		this.group = group;
	}

	public String getSecTypeCode() {
		if (group != null && group.getCommType() != null)
			return group.getCommType().getSecTypeCode();
		else
			return null;
	}

	public String getCommTypeObjid() {
		if (group != null && group.getCommType() != null)
			return group.getCommType().getObjid();
		else
			return null;
	}

	public void setGroupObjid(String groupObjid) throws DaoException {
		setGroup((ECCommGroup) (HibernateUtil.getSession().get(ECCommGroup.class, groupObjid)));
	}

	public String getGroupObjid() {
		if (group != null)
			return group.getObjid();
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
		if (!(other instanceof ECCommSubGroup))
			return false;
		ECCommSubGroup castOther = (ECCommSubGroup) other;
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
			customSQL += " and " + DAO_IDENTIFIER + ".group.commType.secTypeCode " + " = :secTypeCode ";
		
		if (paramList.contains("groupObjid"))
			customSQL += " and " + DAO_IDENTIFIER + ".group.objid = :groupObjid ";

		if (paramList.contains("commTypeObjid"))
			customSQL += " and " + DAO_IDENTIFIER + ".group.commType.objid = :commTypeObjid ";

		return customSQL;
	}
}