/*
 * Created on 18.Haz.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.security.orm;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

/**
 * @author otortop
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "UNAUTHORIZED_MBR_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class UnauthorizedMemberLogs {

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[UNAUTHORIZED_MBR_LOGS] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[UNAUTHORIZED_MBR_LOGS] tablosundaki [AUTHORIZATION_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "AUTHORIZATION_TYPE")
	private String authorizationType;

	@Column(name = "OP_DESC")
	private String explanation;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * @return Returns the authorizationType.
	 */
	public String getAuthorizationType() {
		return authorizationType;
	}

	/**
	 * @param authorizationType The authorizationType to set.
	 */
	public void setAuthorizationType(String authorizationType) {
		this.authorizationType = authorizationType;
	}

	/**
	 * @return Returns the explanation.
	 */
	public String getExplanation() {
		return explanation;
	}

	/**
	 * @param explanation The explanation to set.
	 */
	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}

	/**
	 * @return Returns the mbrIdOid.
	 */
	public String getMbrIdOid() {
		return mbrIdOid;
	}

	/**
	 * @param mbrIdOid The mbrIdOid to set.
	 */
	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the opDate.
	 */
	public Date getOpDate() {
		return opDate;
	}

	/**
	 * @param opDate The opDate to set.
	 */
	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}
}
