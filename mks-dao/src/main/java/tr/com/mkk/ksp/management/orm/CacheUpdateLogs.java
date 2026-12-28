package tr.com.mkk.ksp.management.orm;

import java.io.Serializable;
import java.sql.Clob;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "CACHE_UPDATE_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class CacheUpdateLogs implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MESSAGE_OID")
	private String messageOid;

	@Column(name = "INSTANCE_NAME")
	private String instanceName;

	@Column(name = "ENTITY_NAME")
	private String entityName;

	@Column(name = "OLD_CACHE_VALUE")
	private Clob oldCacheContent;

	@Column(name = "NEW_CACHE_VALUE")
	private Clob newCacheContent;

	@Column(name = "REQUEST_DATE")
	private Date requestDate;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMessageOid() {
		return messageOid;
	}

	public void setMessageOid(String messageOid) {
		this.messageOid = messageOid;
	}

	public String getInstanceName() {
		return instanceName;
	}

	public void setInstanceName(String instanceName) {
		this.instanceName = instanceName;
	}

	public String getEntityName() {
		return entityName;
	}

	public void setEntityName(String entityName) {
		this.entityName = entityName;
	}

	public Clob getOldCacheContent() {
		return oldCacheContent;
	}

	public void setOldCacheContent(Clob oldCacheContent) {
		this.oldCacheContent = oldCacheContent;
	}

	public Clob getNewCacheContent() {
		return newCacheContent;
	}

	public void setNewCacheContent(Clob newCacheContent) {
		this.newCacheContent = newCacheContent;
	}

	public Date getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(Date requestDate) {
		this.requestDate = requestDate;
	}


}