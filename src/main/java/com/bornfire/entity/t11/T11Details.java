package com.bornfire.entity.t11;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "\"T11_CDD_TRAN_TERM_DETAILS\"", schema = "\"AML\"")
public class T11Details {

	@Column(name = "\"CUST_ID\"")
	private String	cust_id;
	@Column(name = "\"CUST_NAME\"")
	private String	cust_name;
	@Column(name = "\"CUST_TYPE\"")
	private String	cust_type;
	@Column(name = "\"CUST_RATING\"")
	private String	cust_rating;
	@Column(name = "\"ACCT_NO\"")
	private String	acct_no;
	@Column(name = "\"ACCT_NAME\"")
	private String	acct_name;
	@Column(name = "\"TRAN_TYPE\"")
	private String	tran_type;
	@Column(name = "\"TRAN_SUB_TYPE\"")
	private String	tran_sub_type;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	@Column(name = "\"TRAN_DATE\"")
	private Date	tran_date;
	@Column(name = "\"TRAN_ID\"")
	private String	tran_id;
	@Column(name = "\"PART_TRAN_ID\"")
	private BigDecimal	part_tran_id;
	@Column(name = "\"PART_TRAN_TYPE\"")
	private Character	part_tran_type;
	@Column(name = "\"TRAN_CRNCY\"")
	private String	tran_crncy;
	@Column(name = "\"TRAN_AMT\"")
	private BigDecimal	tran_amt;
	@Column(name = "\"TRAN_CATEGORY\"")
	private String	tran_category;
	@Column(name = "\"QTR_FLG\"")
	private Character	qtr_flg;
	@Column(name = "\"ENTITY_FLG\"")
	private Character	entity_flg;
	@Column(name = "\"DEL_FLG\"")
	private Character	del_flg;
	@Column(name = "\"MODIFY_FLG\"")
	private Character	modify_flg;
	@Column(name = "\"ENTRY_DATE\"")
	private Date	entry_date;
	@Column(name = "\"MODIFY_DATE\"")
	private Date	modify_date;
	@Column(name = "\"VERIFY_DATE\"")
	private Date	verify_date;
	@Column(name = "\"ENTRY_USER\"")
	private String	entry_user;
	@Column(name = "\"MODIFY_USER\"")
	private String	modify_user;
	@Column(name = "\"VERIFY_USER\"")
	private String	verify_user;
	@Column(name = "\"REPORT_CODE\"")
	private String	report_code;
	@Column(name = "\"REPORT_NAME\"")
	private Date	report_name;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	@Column(name = "\"REPORT_DATE\"")
	private Date	report_date;
	@Column(name = "\"ARCH_FLG\"")
	private Character	arch_flg;
	@Column(name = "\"CDD\"")
	private String cdd;
	@Column(name = "\"CFT\"")
	private String cft;
	@Id
	@Column(name = "\"SRL_NO\"")
	private String srl_no;
	
	public String getCft() {
		return cft;
	}
	public void setCft(String cft) {
		this.cft = cft;
	}
	
	
	
	public String getSrl_no() {
		return srl_no;
	}
	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
	}
	public String getCust_id() {
		return cust_id;
	}
	public void setCust_id(String cust_id) {
		this.cust_id = cust_id;
	}
	public String getCust_name() {
		return cust_name;
	}
	public void setCust_name(String cust_name) {
		this.cust_name = cust_name;
	}
	public String getCust_type() {
		return cust_type;
	}
	public void setCust_type(String cust_type) {
		this.cust_type = cust_type;
	}
	public String getCust_rating() {
		return cust_rating;
	}
	public void setCust_rating(String cust_rating) {
		this.cust_rating = cust_rating;
	}
	public String getAcct_no() {
		return acct_no;
	}
	public void setAcct_no(String acct_no) {
		this.acct_no = acct_no;
	}
	public String getAcct_name() {
		return acct_name;
	}
	public void setAcct_name(String acct_name) {
		this.acct_name = acct_name;
	}
	public String getTran_type() {
		return tran_type;
	}
	public void setTran_type(String tran_type) {
		this.tran_type = tran_type;
	}
	public String getTran_sub_type() {
		return tran_sub_type;
	}
	public void setTran_sub_type(String tran_sub_type) {
		this.tran_sub_type = tran_sub_type;
	}
	public Date getTran_date() {
		return tran_date;
	}
	public void setTran_date(Date tran_date) {
		this.tran_date = tran_date;
	}
	public String getTran_id() {
		return tran_id;
	}
	public void setTran_id(String tran_id) {
		this.tran_id = tran_id;
	}
	public BigDecimal getPart_tran_id() {
		return part_tran_id;
	}
	public void setPart_tran_id(BigDecimal part_tran_id) {
		this.part_tran_id = part_tran_id;
	}
	public Character getPart_tran_type() {
		return part_tran_type;
	}
	public void setPart_tran_type(Character part_tran_type) {
		this.part_tran_type = part_tran_type;
	}
	public String getTran_crncy() {
		return tran_crncy;
	}
	public void setTran_crncy(String tran_crncy) {
		this.tran_crncy = tran_crncy;
	}
	public BigDecimal getTran_amt() {
		return tran_amt;
	}
	public void setTran_amt(BigDecimal tran_amt) {
		this.tran_amt = tran_amt;
	}
	public String getTran_category() {
		return tran_category;
	}
	public void setTran_category(String tran_category) {
		this.tran_category = tran_category;
	}
	public Character getQtr_flg() {
		return qtr_flg;
	}
	public void setQtr_flg(Character qtr_flg) {
		this.qtr_flg = qtr_flg;
	}
	public Character getEntity_flg() {
		return entity_flg;
	}
	public void setEntity_flg(Character entity_flg) {
		this.entity_flg = entity_flg;
	}
	public Character getDel_flg() {
		return del_flg;
	}
	public void setDel_flg(Character del_flg) {
		this.del_flg = del_flg;
	}
	public Character getModify_flg() {
		return modify_flg;
	}
	public void setModify_flg(Character modify_flg) {
		this.modify_flg = modify_flg;
	}
	public Date getEntry_date() {
		return entry_date;
	}
	public void setEntry_date(Date entry_date) {
		this.entry_date = entry_date;
	}
	public Date getModify_date() {
		return modify_date;
	}
	public void setModify_date(Date modify_date) {
		this.modify_date = modify_date;
	}
	public Date getVerify_date() {
		return verify_date;
	}
	public void setVerify_date(Date verify_date) {
		this.verify_date = verify_date;
	}
	public String getEntry_user() {
		return entry_user;
	}
	public void setEntry_user(String entry_user) {
		this.entry_user = entry_user;
	}
	public String getModify_user() {
		return modify_user;
	}
	public void setModify_user(String modify_user) {
		this.modify_user = modify_user;
	}
	public String getVerify_user() {
		return verify_user;
	}
	public void setVerify_user(String verify_user) {
		this.verify_user = verify_user;
	}
	public String getReport_code() {
		return report_code;
	}
	public void setReport_code(String report_code) {
		this.report_code = report_code;
	}
	public Date getReport_name() {
		return report_name;
	}
	public void setReport_name(Date report_name) {
		this.report_name = report_name;
	}
	public Date getReport_date() {
		return report_date;
	}
	public void setReport_date(Date report_date) {
		this.report_date = report_date;
	}
	public Character getArch_flg() {
		return arch_flg;
	}
	public void setArch_flg(Character arch_flg) {
		this.arch_flg = arch_flg;
	}
	
	public String getCdd() {
		return cdd;
	}
	public void setCdd(String cdd) {
		this.cdd = cdd;
	}
	public T11Details() {
		super();
		// TODO Auto-generated constructor stub
		
	}
	public T11Details(String cust_id, String cust_name, String cust_type, String cust_rating, String acct_no,
			String acct_name, String tran_type, String tran_sub_type, Date tran_date, String tran_id,
			BigDecimal part_tran_id, Character part_tran_type, String tran_crncy, BigDecimal tran_amt,
			String tran_category, Character qtr_flg, Character entity_flg, Character del_flg, Character modify_flg,
			Date entry_date, Date modify_date, Date verify_date, String entry_user, String modify_user,
			String verify_user, String report_code, Date report_name, Date report_date, Character arch_flg, String cdd,
			String srl_no) {
		super();
		this.cust_id = cust_id;
		this.cust_name = cust_name;
		this.cust_type = cust_type;
		this.cust_rating = cust_rating;
		this.acct_no = acct_no;
		this.acct_name = acct_name;
		this.tran_type = tran_type;
		this.tran_sub_type = tran_sub_type;
		this.tran_date = tran_date;
		this.tran_id = tran_id;
		this.part_tran_id = part_tran_id;
		this.part_tran_type = part_tran_type;
		this.tran_crncy = tran_crncy;
		this.tran_amt = tran_amt;
		this.tran_category = tran_category;
		this.qtr_flg = qtr_flg;
		this.entity_flg = entity_flg;
		this.del_flg = del_flg;
		this.modify_flg = modify_flg;
		this.entry_date = entry_date;
		this.modify_date = modify_date;
		this.verify_date = verify_date;
		this.entry_user = entry_user;
		this.modify_user = modify_user;
		this.verify_user = verify_user;
		this.report_code = report_code;
		this.report_name = report_name;
		this.report_date = report_date;
		this.arch_flg = arch_flg;
		this.cdd = cdd;
		this.srl_no = srl_no;
	}

}