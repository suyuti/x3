package tr.com.mkk.ksp.income.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "STOCK_SERVICES")
@Where(clause = "RECORD_STATUS='A'")
public class StockService implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid; 
	
	@NotNull(message = "[STOCK_SERVICES] tablosundaki [STOCKSERVICECODE] kolonu zorunlu bir alandır.")
	@Column(name = "STOCKSERVICECODE")
	private String stockServiceCode;

	@NotNull(message = "[STOCK_SERVICES] tablosundaki [STOCKSERVICEDESC] kolonu zorunlu bir alandır.")
	@Column(name = "STOCKSERVICEDESC")
	private String stockServiceDesc;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getStockServiceCode() {
		return stockServiceCode;
	}

	public void setStockServiceCode(String stockServiceCode) {
		this.stockServiceCode = stockServiceCode;
	}

	public String getStockServiceDesc() {
		return stockServiceDesc;
	}

	public void setStockServiceDesc(String stockServiceDesc) {
		this.stockServiceDesc = stockServiceDesc;
	}

}
