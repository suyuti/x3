package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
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
@Table(name = "LMT_SEC_GROUPS")
@Where(clause = "RECORD_STATUS='A'")
public class LmtSecGroup implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "SEC_GROUP")
	private String secGroup;

	@Column(name = "EXPLANATION")
	private String explanation;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@OneToMany(mappedBy = "secGroup", fetch = FetchType.LAZY)
	@Fetch(FetchMode.SELECT)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<LmtSecGroupItem> secGroupItems;

	public LmtSecGroup() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSecGroup() {
		return secGroup;
	}

	public void setSecGroup(String secGroup) {
		this.secGroup = secGroup;
	}

	public String getExplanation() {
		return explanation;
	}

	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public LmtSecGroup(String objid, String secGroup, String explanation,
	        Set secGroupItems, String recordStatus) {
		super();
		this.objid = objid;
		this.secGroup = secGroup;
		this.explanation = explanation;
		this.secGroupItems = secGroupItems;
		this.recordStatus = recordStatus;
	}

	public Set getSecGroupItems() {
		return secGroupItems;
	}

	public void setSecGroupItems(Set secGroupItems) {
		this.secGroupItems = secGroupItems;
	}

}
