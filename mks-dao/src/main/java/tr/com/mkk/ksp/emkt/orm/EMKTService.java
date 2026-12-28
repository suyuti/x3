package tr.com.mkk.ksp.emkt.orm;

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
@Table(name = "EMKT_SERVICES")
@Where(clause = "RECORD_STATUS='A'")
public class EMKTService implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;

	@Column(name = "MESAJ_KODU")
	private String mesajKodu;

	@Column(name = "ACTIVATION")
	private String activation;

	@Column(name = "SERVICE_NAME")
	private String mksService;

	/** full constructor */
	public EMKTService(String msgFunctionOid, String mesajKodu, String activation, String mksService) {
		this.msgFunctionOid = msgFunctionOid;
		this.mesajKodu = mesajKodu;
		this.activation = activation;
		this.mksService = mksService;
	}

	/** default constructor */
	public EMKTService() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgFunctionOid() {
		return this.msgFunctionOid;
	}

	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	public String getMesajKodu() {
		return this.mesajKodu;
	}

	public void setMesajKodu(String mesajKodu) {
		this.mesajKodu = mesajKodu;
	}

	public String getActivation() {
		return this.activation;
	}

	public void setActivation(String activation) {
		this.activation = activation;
	}

	public String getMksService() {
		return this.mksService;
	}

	public void setMksService(String mksService) {
		this.mksService = mksService;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof EMKTService))
			return false;
		EMKTService castOther = (EMKTService) other;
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
