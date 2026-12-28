package tr.com.mkk.ksp.income.orm;

import java.io.Serializable;
import java.sql.Clob;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INCOME_PAYMENT_PLAN_ACTION_HISTORY")
@Where(clause = "RECORD_STATUS='A'")
public class IncomePaymentPlanActionHistory implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid; 
	
	@Column(name = "ACTION")
	private String action;
	
	@Column(name = "URL")
	private String url;
	
	@Column(name = "REQUEST_BODY")
	private Clob requestBody;
	
	@Column(name = "RESPONSE_BODY")
	private Clob responseBody;
	
	@Column(name = "STATUS_CODE")
	private String statusCode;
	
	@Column(name = "MESSAGE_OID")
	private String messageOid;
	
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public Clob getRequestBody() {
		return requestBody;
	}

	public void setRequestBody(String requestBody) throws DaoException {
		this.requestBody = HibernateUtil.stringToClob(requestBody);
	}

	public Clob getResponseBody() {
		return responseBody;
	}

	public void setResponseBody(String responseBody) throws DaoException {
		this.responseBody = HibernateUtil.stringToClob(responseBody);
	}

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getMessageOid() {
		return messageOid;
	}

	public void setMessageOid(String messageOid) {
		this.messageOid = messageOid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}
	

}
