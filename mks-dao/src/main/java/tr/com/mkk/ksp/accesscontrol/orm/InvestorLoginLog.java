package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

/**
 * 
 * @author memek
 *
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INVESTOR_LOGIN_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class InvestorLoginLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;

	@NotNull(message = "[INVESTOR_LOGIN_LOGS] tablosundaki [LOGIN_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "LOGIN_DATE")
	private Date loginDate;

	@NotNull(message = "[INVESTOR_LOGIN_LOGS] tablosundaki [LOGIN_STATUS] kolonu zorunlu bir alandır.")
	@Column(name = "LOGIN_STATUS")
	private String loginStatus;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "LOGIN_IP")
	private String loginIp;

	@Column(name = "FAILED_LOGIN_TRIAL")
	private int failedLoginTrial;

	@Column(name = "MERNIS")
	private BigDecimal mernis;
	
	@Column(name = "EYAT_CHANNEL")
	private String eyatChannel;

	@Column(name = "KFS_LOGIN")
	private boolean ksfLogin;

	@Column(name = "EDEVLET_LOGIN")
	private boolean edevletLogin;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRegistryNoOid() {
		return registryNoOid;
	}

	public void setRegistryNoOid(String registryNoOid) {
		this.registryNoOid = registryNoOid;
	}

	public Date getLoginDate() {
		return loginDate;
	}

	public void setLoginDate(Date loginDate) {
		this.loginDate = loginDate;
	}

	public String getLoginStatus() {
		return loginStatus;
	}

	public void setLoginStatus(String loginStatus) {
		this.loginStatus = loginStatus;
	}

	public int getFailedLoginTrial() {
		return failedLoginTrial;
	}

	public void setFailedLoginTrial(int failedLoginTrial) {
		this.failedLoginTrial = failedLoginTrial;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getLoginIp() {
		return loginIp;
	}

	public void setLoginIp(String loginIp) {
		this.loginIp = loginIp;
	}

	public BigDecimal getMernis() {
		return mernis;
	}

	public void setMernis(BigDecimal mernis) {
		this.mernis = mernis;
	}

	public boolean isKsfLogin() {
		return ksfLogin;
	}

	public void setKsfLogin(boolean ksfLogin) {
		this.ksfLogin = ksfLogin;
	}

	public boolean isEdevletLogin() {
		return edevletLogin;
	}

	public void setEdevletLogin(boolean edevletLogin) {
		this.edevletLogin = edevletLogin;
	}

	public String getEyatChannel() {
		return eyatChannel;
	}

	public void setEyatChannel(String eyatChannel) {
		this.eyatChannel = eyatChannel;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvestorLoginLog))
			return false;

		InvestorLoginLog castOther = (InvestorLoginLog) other;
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