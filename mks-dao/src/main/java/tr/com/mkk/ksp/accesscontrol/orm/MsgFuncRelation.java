package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MSG_FUNC_RELATIONS")
@Where(clause = "RECORD_STATUS='A'")
public class MsgFuncRelation implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ENTRY_MSG_FUNCTION_OID")
	private MsgFunction msgFunctionForEntry;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "APP_MSG_FUNCTION_OID")
	private MsgFunction msgFunctionForApprove;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public MsgFuncRelation() {

	}

	public MsgFuncRelation(String objid, MsgFunction msgFunctionForEntry, MsgFunction msgFunctionForApprove, String recordStatus) {
		this.objid = objid;
		this.msgFunctionForEntry = msgFunctionForEntry;
		this.msgFunctionForApprove = msgFunctionForApprove;
		this.recordStatus = recordStatus;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public MsgFunction getMsgFunctionForEntry() {
		return this.msgFunctionForEntry;
	}

	public void setMsgFunctionForEntity(MsgFunction msgFunctionForEntry) {
		this.msgFunctionForEntry = msgFunctionForEntry;
	}

	public MsgFunction getMsgFunctionForApprove() {
		return msgFunctionForApprove;
	}

	public void setMsgFunctionForApprove(MsgFunction msgFunctionForApprove) {
		this.msgFunctionForApprove = msgFunctionForApprove;
	}
	
	public String getMsgFunctionForEntryMsgTypeMsgType() {
		return msgFunctionForEntry != null ? msgFunctionForEntry.getMsgType().getMsgType() : "";
	}

	public String getEntryMsgFunction() {
		return msgFunctionForEntry != null ? msgFunctionForEntry.getMsgFunction() : "";
	}

	public String getApproveMsgFunction() {
		return msgFunctionForApprove != null ? msgFunctionForApprove.getMsgFunction() : "";
	}
	
	public String getMsgFunctionForEntryFunctionDesc() {
		return msgFunctionForEntry != null ? msgFunctionForEntry.getFunctionDesc() : "";
	}
	
	public String getMsgFunctionForApproveFunctionDesc() {
		return msgFunctionForApprove != null ? msgFunctionForApprove.getFunctionDesc() : "";
	}
	
	public void setEntryMsgFunction(String entryMsgFunction) throws DaoException {
		if (StringUtils.isNotEmpty(entryMsgFunction))
			setMsgFunctionForEntity(getMsgFunctionByMsgFunction(entryMsgFunction));
	}

	public void setApproveMsgFunction(String approveMsgFunction) throws DaoException {
		if (StringUtils.isNotEmpty(approveMsgFunction))
			setMsgFunctionForApprove(getMsgFunctionByMsgFunction(approveMsgFunction));
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}
	
	@SuppressWarnings("unchecked")
	public MsgFunction getMsgFunctionByMsgFunction(String msgFunction) throws DaoException {
		Query<MsgFunction> query = HibernateUtil.getSession().createQuery("select mf from MsgFunction mf where mf.msgFunction = :msgFunction");
		query.setParameter("msgFunction", msgFunction);

		List<MsgFunction> msgFunctions = query.list();

		if (!msgFunctions.isEmpty())
			return msgFunctions.get(0);

		return null;
	}
}
