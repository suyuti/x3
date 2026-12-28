package tr.com.mkk.ksp.common.process.orm;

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
@DynamicInsert
@DynamicUpdate
@Table(name = "AURORA_DYNAMIC_REMOTE_SERVICES")
@Where(clause = "RECORD_STATUS='A'")
public class DynamicRemoteService implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "SERVICE_NAME")
	private String serviceName;

	@Column(name = "SERVICE_INPUT_PARAM_NAME")
	private String serviceInputParameterName;

	@Column(name = "SERVICE_OUTPUT_PARAM_NAME")
	private String serviceOutputParameterName;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public DynamicRemoteService() {
		super();
	}

	public DynamicRemoteService(String objid) {
		super();
		this.objid = objid;
	}

	public DynamicRemoteService(String serviceName, String serviceInputParameterName, String serviceOutputParameterName) {
		super();
		this.serviceName = serviceName;
		this.serviceInputParameterName = serviceInputParameterName;
		this.serviceOutputParameterName = serviceOutputParameterName;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getServiceInputParameterName() {
		return serviceInputParameterName;
	}

	public void setServiceInputParameterName(String serviceInputParameterName) {
		this.serviceInputParameterName = serviceInputParameterName;
	}

	public String getServiceOutputParameterName() {
		return serviceOutputParameterName;
	}

	public void setServiceOutputParameterName(String serviceOutputParameterName) {
		this.serviceOutputParameterName = serviceOutputParameterName;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DynamicRemoteService))
			return false;

		DynamicRemoteService castOther = (DynamicRemoteService) other;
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