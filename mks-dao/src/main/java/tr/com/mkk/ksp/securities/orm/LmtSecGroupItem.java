package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "LMT_SEC_GROUP_ITEMS")
@Where(clause = "RECORD_STATUS='A'")
public class LmtSecGroupItem implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "SEC_TYPE_OID")
	private String secTypeOid;

	@Column(name = "SEC_CLASS_OID")
	private String secClassOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "LMT_SEC_GROUP_OID")
	private LmtSecGroup secGroup;

	public LmtSecGroupItem() {
	}

	public LmtSecGroupItem(LmtSecGroup secGroup, String secTypeOid,
	        String secClassOid, String recordStatus) {
		super();
		this.secGroup = secGroup;
		this.secTypeOid = secTypeOid;
		this.secClassOid = secClassOid;
		this.recordStatus = recordStatus;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public LmtSecGroup getSecGroup() {
		return secGroup;
	}

	public void setSecGroup(LmtSecGroup secGroup) {
		this.secGroup = secGroup;
	}

	public String getSecTypeOid() {
		return secTypeOid;
	}

	public void setSecTypeOid(String secTypeOid) {
		this.secTypeOid = secTypeOid;
	}

	public String getSecClassOid() {
		return secClassOid;
	}

	public void setSecClassOid(String secClassOid) {
		this.secClassOid = secClassOid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

}
