package tr.com.mkk.ksp.income.orm;

import java.io.Serializable;
import java.math.BigDecimal;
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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "MKK_KURUM_DEVIR")
@Where(clause = "RECORD_STATUS='A'")
public class MkkKurumDevir implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MKK_KURUM_DEVIR] tablosundaki [FUNC_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "FUNC_CODE")
	private String funcCode;

	@NotNull(message = "[MKK_KURUM_DEVIR] tablosundaki [FUNC_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "FUNC_FLAG")
	private String funcFlag;

	@Column(name = "IDX")
	private String idx;

	@Column(name = "ISLEM_TAR")
	private String islemTar;

	@Column(name = "VALOR_TAR")
	private String valorTar;

	@NotNull(message = "[MKK_KURUM_DEVIR] tablosundaki [ACCNO1] kolonu zorunlu bir alandır.")
	@Column(name = "ACCNO1")
	private String accNo1;

	@Column(name = "ACCNO2")
	private String accNo2;

	@Column(name = "ACCNO3")
	private String accNo3;

	@Column(name = "ACCNO4")
	private String accNo4;

	@Column(name = "ISLEM_TURU")
	private String islemTuru;

	@Column(name = "FIS_NO")
	private String fisNo;

	@Column(name = "TITLE")
	private String title;

	@Column(name = "TITLE_TALI_1")
	private String titleTali1;

	@Column(name = "TITLE_TALI_2")
	private String titleTali2;

	@Column(name = "BORC")
	private String borc;

	@Column(name = "ALACAK")
	private String alacak;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[MKK_KURUM_DEVIR] tablosundaki [FUNC_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "FUNC_DATE")
	private Date funcDate;

	@Column(name = "MATRAH")
	private BigDecimal matrah;

	@NotNull(message = "[MKK_KURUM_DEVIR] tablosundaki [SEQUENCE] kolonu zorunlu bir alandır.")
	@Column(name = "SEQUENCE")
	private BigDecimal sequence;

	@Column(name = "DEPTNO")
	private BigDecimal deptNo;

	@Column(name = "EMPNO")
	private BigDecimal empNo;

	@Column(name = "MALIYET")
	private BigDecimal maliyet;

	/** default constructor */
	public MkkKurumDevir() {
	}

	/** full constructor */
	public MkkKurumDevir(String objid, String funcCode, Date funcDate, BigDecimal sequence, String funcFlag, String idx, String islemTar, String valorTar, String accNo1, String accNo2, String accNo3,
	        String accNo4, BigDecimal deptNo, BigDecimal empNo, String islemTuru, String fisNo, String title, String titleTali1, String titleTali2, String borc, String alacak, BigDecimal maliyet,
	        String recordStatus,    BigDecimal matrah) {
		super();
		this.objid = objid;
		this.funcCode = funcCode;
		this.funcDate = funcDate;
		this.sequence = sequence;
		this.funcFlag = funcFlag;
		this.idx = idx;
		this.islemTar = islemTar;
		this.valorTar = valorTar;
		this.accNo1 = accNo1;
		this.accNo2 = accNo2;
		this.accNo3 = accNo3;
		this.accNo4 = accNo4;
		this.deptNo = deptNo;
		this.empNo = empNo;
		this.islemTuru = islemTuru;
		this.fisNo = fisNo;
		this.title = title;
		this.titleTali1 = titleTali1;
		this.titleTali2 = titleTali2;
		this.borc = borc;
		this.alacak = alacak;
		this.maliyet = maliyet;
		this.recordStatus = recordStatus;
		this.matrah = matrah;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getFuncCode() {
		return funcCode;
	}

	public void setFuncCode(String funcCode) {
		this.funcCode = funcCode;
	}

	public Date getFuncDate() {
		return funcDate;
	}

	public void setFuncDate(Date funcDate) {
		this.funcDate = funcDate;
	}

	public BigDecimal getSequence() {
		return sequence;
	}

	public void setSequence(BigDecimal sequence) {
		this.sequence = sequence;
	}

	public String getFuncFlag() {
		return funcFlag;
	}

	public void setFuncFlag(String funcFlag) {
		this.funcFlag = funcFlag;
	}

	public String getIdx() {
		return idx;
	}

	public void setIdx(String idx) {
		this.idx = idx;
	}

	public String getIslemTar() {
		return islemTar;
	}

	public void setIslemTar(String islemTar) {
		this.islemTar = islemTar;
	}

	public String getValorTar() {
		return valorTar;
	}

	public void setValorTar(String valorTar) {
		this.valorTar = valorTar;
	}

	public String getAccNo1() {
		return accNo1;
	}

	public void setAccNo1(String accNo1) {
		this.accNo1 = accNo1;
	}

	public String getAccNo2() {
		return accNo2;
	}

	public void setAccNo2(String accNo2) {
		this.accNo2 = accNo2;
	}

	public String getAccNo3() {
		return accNo3;
	}

	public void setAccNo3(String accNo3) {
		this.accNo3 = accNo3;
	}

	public String getAccNo4() {
		return accNo4;
	}

	public void setAccNo4(String accNo4) {
		this.accNo4 = accNo4;
	}

	public BigDecimal getDeptNo() {
		return deptNo;
	}

	public void setDeptNo(BigDecimal deptNo) {
		this.deptNo = deptNo;
	}

	public BigDecimal getEmpNo() {
		return empNo;
	}

	public void setEmpNo(BigDecimal empNo) {
		this.empNo = empNo;
	}

	public String getIslemTuru() {
		return islemTuru;
	}

	public void setIslemTuru(String islemTuru) {
		this.islemTuru = islemTuru;
	}

	public String getFisNo() {
		return fisNo;
	}

	public void setFisNo(String fisNo) {
		this.fisNo = fisNo;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getTitleTali1() {
		return titleTali1;
	}

	public void setTitleTali1(String titleTali1) {
		this.titleTali1 = titleTali1;
	}

	public String getTitleTali2() {
		return titleTali2;
	}

	public void setTitleTali2(String titleTali2) {
		this.titleTali2 = titleTali2;
	}

	public String getBorc() {
		return borc;
	}

	public void setBorc(String borc) {
		this.borc = borc;
	}

	public String getAlacak() {
		return alacak;
	}

	public void setAlacak(String alacak) {
		this.alacak = alacak;
	}

	public BigDecimal getMaliyet() {
		return maliyet;
	}

	public void setMaliyet(BigDecimal maliyet) {
		this.maliyet = maliyet;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public BigDecimal getMatrah() {
		return matrah;
	}

	public void setMatrah(BigDecimal matrah) {
		this.matrah = matrah;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
