package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.util.Date;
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
@Table(name = "EC_COMM_STORAGE_DATES")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "ECCommStorageDateCache")
public class ECCommStorageDate implements Serializable, SSCommonDao {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_COMM_STORAGE_DATES] tablosundaki [SEC_TYPE_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_TYPE_CODE_OID")
	private String secTypeCodeOid;

	@NotNull(message = "[EC_COMM_STORAGE_DATES] tablosundaki [PERIOD] kolonu zorunlu bir alandır.")
	@Column(name = "PERIOD")
	@MksIndexedField
	@MksDisplayField(header = "Hasat Dönemi")
	private String period;

	@Column(name = "FIRST_STORAGE_DATE")
	private Date firstStorageDate;
	
	@NotNull(message = "[EC_COMM_STORAGE_DATES] tablosundaki [LAST_STORAGE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "LAST_STORAGE_DATE")
	private Date lastStorageDate;

	@Column(name = "EXC_REG_LAST_STORAGE_DATE")
	private Date excRegLastStorageDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "STATUS")
	@MksDisplayField(header = "Durum")
	private String status;
	
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "COMM_TYPE_OID")
	private ECCommodityType commType;
	
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "GROUP_OID")
	private ECCommGroup group;
	
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SUB_GROUP_OID")
	private ECCommSubGroup subGroup;
	
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CLASS_OID")
	private ECCommClass commClass;
	
	
	
	public ECCommStorageDate(String secTypeCodeOid,String period, Date firstStorageDate, Date lastStorageDate, Date excRegLastStorageDate, String recordStatus,
	        String status, tr.com.mkk.ksp.ecommodity.orm.ECCommodityType commType, tr.com.mkk.ksp.ecommodity.orm.ECCommGroup group, tr.com.mkk.ksp.ecommodity.orm.ECCommSubGroup subGroup, tr.com.mkk.ksp.ecommodity.orm.ECCommClass commClass) {
		this.secTypeCodeOid = secTypeCodeOid;
		this.period = period;
		this.firstStorageDate = firstStorageDate;
		this.lastStorageDate = lastStorageDate;
		this.excRegLastStorageDate = excRegLastStorageDate;
		this.recordStatus = recordStatus;
		this.status = status;
		this.commType = commType;
		this.group = group;
		this.subGroup = subGroup;
		this.commClass = commClass;
	}

	public ECCommStorageDate(String period,tr.com.mkk.ksp.ecommodity.orm.ECCommGroup group) {
		this.period = period;
		this.group = group;
	}
	
	public ECCommStorageDate() {
		
	}
	
	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSecTypeCodeOid() {
		return secTypeCodeOid;
	}

	public void setSecTypeCodeOid(String secTypeCodeOid) {
		this.secTypeCodeOid = secTypeCodeOid;
	}

	public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}
	
	public Date getFirstStorageDate() {
		return firstStorageDate;
	}

	public void setFirstStorageDate(Date firstStorageDate) {
		this.firstStorageDate = firstStorageDate;
	}

	public Date getLastStorageDate() {
		return lastStorageDate;
	}

	public void setLastStorageDate(Date lastStorageDate) {
		this.lastStorageDate = lastStorageDate;
	}

	public Date getExcRegLastStorageDate() {
		return excRegLastStorageDate;
	}

	public void setExcRegLastStorageDate(Date excRegLastStorageDate) {
		this.excRegLastStorageDate = excRegLastStorageDate;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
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
	
	public tr.com.mkk.ksp.ecommodity.orm.ECCommodityType getCommType() {
		return commType;
	}

	public void setCommType(tr.com.mkk.ksp.ecommodity.orm.ECCommodityType commType) {
		this.commType = commType;
	}
	
	public String getCommTypeObjid() {
		if (commType != null)
			return commType.getObjid();
		else
			return null;
	}

	public void setCommTypeObjid(String commTypeObjid) throws DaoException {
		setCommType((ECCommodityType) (HibernateUtil.getSession().get(ECCommodityType.class, commTypeObjid)));
	}
	
	public tr.com.mkk.ksp.ecommodity.orm.ECCommGroup getGroup() {
		return this.group;
	}

	public void setGroup(tr.com.mkk.ksp.ecommodity.orm.ECCommGroup group) {
		this.group = group;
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

	public tr.com.mkk.ksp.ecommodity.orm.ECCommSubGroup getSubGroup() {
		return subGroup;
	}

	public void setSubGroup(tr.com.mkk.ksp.ecommodity.orm.ECCommSubGroup subGroup) {
		this.subGroup = subGroup;
	}
	
	public void setsubGroupObjid(String subGroupObjid) throws DaoException {
		setSubGroup((ECCommSubGroup) (HibernateUtil.getSession().get(ECCommSubGroup.class, subGroupObjid)));
	}

	public String getSubGroupObjid() {
		if (subGroup != null)
			return subGroup.getObjid();
		else
			return null;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECCommClass getCommClass() {
		return commClass;
	}

	public void setCommClass(tr.com.mkk.ksp.ecommodity.orm.ECCommClass commClass) {
		this.commClass = commClass;
	}
	
	public void setcommClassObjid(String commClassObjid) throws DaoException {
		setCommClass((ECCommClass) (HibernateUtil.getSession().get(ECCommClass.class, commClassObjid)));
	}

	public String getCommClassObjid() {
		if (commClass != null)
			return commClass.getObjid();
		else
			return null;
	}

	public String getCustomSQL(List<String> paramList) {
		String customSQL = "select " + DAO_IDENTIFIER + " from " + getClass().getSimpleName() + " " + DAO_IDENTIFIER + " where 1=1";
		if (paramList.contains("secTypeCodeOid"))
			customSQL += " and " + DAO_IDENTIFIER + ".secTypeCodeOid " + " = :secTypeCodeOid ";
		
		if (paramList.contains("commTypeObjid"))
			customSQL += " and " + DAO_IDENTIFIER + ".commType.objid = :commTypeObjid ";
		
		if (paramList.contains("commClassObjid"))
			customSQL += " and " + DAO_IDENTIFIER + ".commClass.objid  = :commClassObjid ";
		
		if (paramList.contains("groupObjid"))
			customSQL += " and " + DAO_IDENTIFIER + ".group.objid  = :groupObjid ";
		
		if (paramList.contains("subGroupObjid"))
			customSQL += " and " + DAO_IDENTIFIER + ".subGroup.objid  = :subGroupObjid ";
		
		return customSQL;
	}
}