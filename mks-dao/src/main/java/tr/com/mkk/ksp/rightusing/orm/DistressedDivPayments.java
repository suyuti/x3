package tr.com.mkk.ksp.rightusing.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "DISTRESSED_DIV_PAYMENTS")
@Where(clause = "RECORD_STATUS='A'")
public class DistressedDivPayments implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DISTRESSED_DIV_PAYMENTS] tablosundaki [SEC_RIGHT_USERS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_RIGHT_USERS_OID")
	private String secRightUsersOid;

	@NotNull(message = "[DISTRESSED_DIV_PAYMENTS] tablosundaki [PAYMENT_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "PAYMENT_TYPE")
	private String paymentType;

	@NotNull(message = "[DISTRESSED_DIV_PAYMENTS] tablosundaki [VALOR_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "VALOR_DATE")
	@Convert(converter = DateStringConverter.class)
	private String valorDate;

	@Column(name = "BANK_CODE_OID")
	private String bankCodeOid;

	@Column(name = "BANK_BRANCH_OID")
	private String bankBranchOid;

	@Column(name = "BANK_ACC_NO")
	private String bankAccNo;

	@Column(name = "NAME_SURNAME_TITLE")
	private String nameSurnameTitle;

	@Column(name = "EXPLANATION")
	private String explanation;

	@NotNull(message = "[DISTRESSED_DIV_PAYMENTS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[DISTRESSED_DIV_PAYMENTS] tablosundaki [AP_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "AP_FLAG")
	private String apFlag;

	@NotNull(message = "[DISTRESSED_DIV_PAYMENTS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public DistressedDivPayments() {
	}

	public DistressedDivPayments(String objid, String secRightUsersOid, String paymentType, String valorDate, String bankCodeOid,
	        String bankBranchOid, String bankAccNo, String nameSurnameTitle, String explanation, String opStat, String apFlag, String msgIdOid,
	        String recordStatus) {
		this.objid = objid;
		this.secRightUsersOid = secRightUsersOid;
		this.paymentType = paymentType;
		this.valorDate = valorDate;
		this.bankCodeOid = bankCodeOid;
		this.bankBranchOid = bankBranchOid;
		this.bankAccNo = bankAccNo;
		this.nameSurnameTitle = nameSurnameTitle;
		this.explanation = explanation;
		this.opStat = opStat;
		this.apFlag = apFlag;
		this.msgIdOid = msgIdOid;
		this.recordStatus = recordStatus;
	}

	public String getApFlag() {
		return apFlag;
	}

	public void setApFlag(String apFlag) {
		this.apFlag = apFlag;
	}

	public String getBankCodeOid() {
		return bankCodeOid;
	}

	public void setBankCodeOid(String bankCodeOid) {
		this.bankCodeOid = bankCodeOid;
	}

	public String getExplanation() {
		return explanation;
	}

	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getNameSurnameTitle() {
		return nameSurnameTitle;
	}

	public void setNameSurnameTitle(String nameSurnameTitle) {
		this.nameSurnameTitle = nameSurnameTitle;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSecRightUsersOid() {
		return secRightUsersOid;
	}

	public void setSecRightUsersOid(String secRightUsersOid) {
		this.secRightUsersOid = secRightUsersOid;
	}

	public String getValorDate() {
		return valorDate;
	}

	public void setValorDate(String valorDate) {
		this.valorDate = valorDate;
	}

	public String getBankAccNo() {
		return bankAccNo;
	}

	public void setBankAccNo(String bankAccNo) {
		this.bankAccNo = bankAccNo;
	}

	public String getBankBranchOid() {
		return bankBranchOid;
	}

	public void setBankBranchOid(String bankBranchOid) {
		this.bankBranchOid = bankBranchOid;
	}

}
