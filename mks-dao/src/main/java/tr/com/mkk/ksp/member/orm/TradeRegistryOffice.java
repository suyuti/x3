package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;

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
 * @author ecirpan
 *
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "TRADE_REGISTRY_OFFICE")
@Where(clause = "RECORD_STATUS='A'")
public class TradeRegistryOffice implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[TRADE_REGISTRY_OFFICE] tablosundaki [OFFICE_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "OFFICE_CODE")
	private String officeCode;

	@NotNull(message = "[TRADE_REGISTRY_OFFICE] tablosundaki [OFFICE_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "OFFICE_NAME")
	private String officeName;

	public TradeRegistryOffice(String objid, String officeCode, String officeName) {
		this.objid = objid;
		this.officeCode = officeCode;
		this.officeName = officeName;
	}

	public TradeRegistryOffice() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOfficeCode() {
		return officeCode;
	}

	public void setOfficeCode(String officeCode) {
		this.officeCode = officeCode;
	}

	public String getOfficeName() {
		return officeName;
	}

	public void setOfficeName(String officeName) {
		this.officeName = officeName;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((objid == null) ? 0 : objid.hashCode());
		result = prime * result + ((officeCode == null) ? 0 : officeCode.hashCode());
		result = prime * result + ((officeName == null) ? 0 : officeName.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TradeRegistryOffice other = (TradeRegistryOffice) obj;
		if (objid == null) {
			if (other.objid != null)
				return false;
		}
		else if (!objid.equals(other.objid))
			return false;
		if (officeCode == null) {
			if (other.officeCode != null)
				return false;
		}
		else if (!officeCode.equals(other.officeCode))
			return false;
		if (officeName == null) {
			if (other.officeName != null)
				return false;
		}
		else if (!officeName.equals(other.officeName))
			return false;
		return true;
	}

}
