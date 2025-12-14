package com.emp.model;
import java.sql.Date;

public class CouponVO implements java.io.Serializable {
	
	private Integer couponid;
	private Integer employeeid;
	private String couponname;
	private String coupontype;
	private Double couponvalue;
	private Integer couponstate;
	private Integer couponstandard;
	private Date couponst;
	private Date couponed;
	
	public Integer getCouponid() {
		return couponid;
	}
	public void setCouponid(Integer couponid) {
		this.couponid = couponid;
	}
	public Integer getEmployeeid() {
		return employeeid;
	}
	public void setEmployeeid(Integer employeeid) {
		this.employeeid = employeeid;
	}
	public String getCouponname() {
		return couponname;
	}
	public void setCouponname(String couponname) {
		this.couponname = couponname;
	}
	public String getCoupontype() {
		return coupontype;
	}
	public void setCoupontype(String coupontype) {
		this.coupontype = coupontype;
	}
	public Double getCouponvalue() {
		return couponvalue;
	}
	public void setCouponvalue(Double couponvalue) {
		this.couponvalue = couponvalue;
	}
	public Integer getCouponstate() {
		return couponstate;
	}
	public void setCouponstate(Integer couponstate) {
		this.couponstate = couponstate;
	}
	public Integer getCouponstandard() {
		return couponstandard;
	}
	public void setCouponstandard(Integer couponstandard) {
		this.couponstandard = couponstandard;
	}
	public Date getCouponst() {
		return couponst;
	}
	public void setCouponst(Date couponst) {
		this.couponst = couponst;
	}
	public Date getCouponed() {
		return couponed;
	}
	public void setCouponed(Date couponed) {
		this.couponed = couponed;
	}
	
	
}