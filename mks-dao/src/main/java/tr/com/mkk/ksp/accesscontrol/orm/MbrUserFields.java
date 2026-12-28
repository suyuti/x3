package tr.com.mkk.ksp.accesscontrol.orm;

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

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;

@MksCacheable(cacheName = "MbrUserFieldsCache")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_USER_FIELD_MAPPINGS")
@Where(clause = "RECORD_STATUS='A'")
public class MbrUserFields implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@MksIndexedField
	@NotNull(message = "[MBR_USER_FIELD_MAPPINGS] tablosundaki [KEY_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "KEY_CODE")
	private String keyCode;

	public String getKeyCode() {
		return keyCode;
	}

	public String getObjid() {
		return objid;
	}

	public void setKeyCode(String keyCode) {
		this.keyCode = keyCode;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}
}