package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.ksp.securities.orm.SecClasses;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INST_CODE_SEC_CLASSES")
@Where(clause = "RECORD_STATUS='A'")
public class InstCodeSecClass implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INST_CODE_SEC_CLASSES] tablosundaki [INST_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INST_CODE_OID")
	private String instCodeOid;

	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SEC_CLASS_CODE_OID")
	private SecClasses secClass;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getInstCodeOid() {
		return instCodeOid;
	}

	public void setInstCodeOid(String instCodeOid) {
		this.instCodeOid = instCodeOid;
	}

	public SecClasses getSecClass() {
		return secClass;
	}

	public void setSecClass(SecClasses secClass) {
		this.secClass = secClass;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}
}