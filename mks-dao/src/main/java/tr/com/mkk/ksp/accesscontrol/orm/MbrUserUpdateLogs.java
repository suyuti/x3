package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_USER_UPDATE_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class MbrUserUpdateLogs implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MBR_USER_UPDATE_LOGS] tablosundaki [MBR_USER_UPD_ENTRIES_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_USER_UPD_ENTRIES_OID")
	private String mbrUserUpdateEntriesOid;

	@NotNull(message = "[MBR_USER_UPDATE_LOGS] tablosundaki [MBR_USER_FIELD_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_USER_FIELD_OID")
	private String mbrUserFieldsOid;

	@Column(name = "OLD_VALUE")
	private String oldValue;

	@Column(name = "NEW_VALUE")
	private String newValue;

	public MbrUserUpdateLogs() {
	}

	public MbrUserUpdateLogs(String objid, String mbrUserUpdateEntriesOid,
	        String mbrUserFieldsOid, String oldValue, String newValue) {

		this.objid = objid;
		this.mbrUserUpdateEntriesOid = mbrUserUpdateEntriesOid;
		this.mbrUserFieldsOid = mbrUserFieldsOid;
		this.oldValue = oldValue;
		this.newValue = newValue;

	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public void setMbrUserUpdateEntriesOid(String mbrUserUpdateEntriesOid) {
		this.mbrUserUpdateEntriesOid = mbrUserUpdateEntriesOid;
	}

	public String getMbrUserUpdateEntriesOid() {
		return mbrUserUpdateEntriesOid;
	}

	public void setMbrUserFieldsOid(String mbrUserFieldsOid) {
		this.mbrUserFieldsOid = mbrUserFieldsOid;
	}

	public String getMbrUserFieldsOid() {
		return mbrUserFieldsOid;
	}

	public void setNewValue(String newValue) {
		this.newValue = newValue;
	}

	public String getNewValue() {
		return newValue;
	}

	public void setOldValue(String oldValue) {
		this.oldValue = oldValue;
	}

	public String getOldValue() {
		return oldValue;
	}

	public void setByColumnName(String columnName, String data) {

		if (!StringUtils.isBlank(columnName)) {
			if (columnName.equals("objid"))
				this.objid = data;
			if (columnName.equals("mbrUserUpdateEntriesOid"))
				this.mbrUserUpdateEntriesOid = data;
			if (columnName.equals("mbrUserFieldsOid"))
				this.mbrUserFieldsOid = data;
			if (columnName.equals("newValue"))
				this.newValue = data;
			if (columnName.equals("oldValue"))
				this.oldValue = data;
		}

	}

}
