package com.emp.model;

import java.sql.Date;
import java.util.List;

public class CouponService {

	private CouponDAO_interface dao;

	public CouponService() {
		dao = new CouponDAO();
	}

	public CouponVO addCoupon( Integer employeeid, String couponname, String coupontype,Double couponvalue, 
			Integer couponstate,Integer couponstandard,Date couponst,Date couponed) {

		CouponVO couponVO = new CouponVO();

		couponVO.setEmployeeid(employeeid);
		couponVO.setCouponname(couponname);
		couponVO.setCoupontype(coupontype);
		couponVO.setCouponvalue(couponvalue);
		couponVO.setCouponstate(couponstate);
		couponVO.setCouponstandard(couponstandard);
		couponVO.setCouponst(couponst);
		couponVO.setCouponed(couponed);
		dao.insert(couponVO);

		return couponVO;
	}
	
	public CouponVO updateCoupon( Integer couponid, Integer employeeid, String couponname, String coupontype,Double couponvalue, 
			Integer couponstate,Integer couponstandard,Date couponst,Date couponed) {

		CouponVO couponVO = new CouponVO();

		couponVO.setCouponid(couponid);
		couponVO.setEmployeeid(employeeid);
		couponVO.setCouponname(couponname);
		couponVO.setCoupontype(coupontype);
		couponVO.setCouponvalue(couponvalue);
		couponVO.setCouponstate(couponstate);
		couponVO.setCouponstandard(couponstandard);
		couponVO.setCouponst(couponst);
		couponVO.setCouponed(couponed);
		dao.update(couponVO);

		return couponVO;
	}

	public CouponVO getOneCoupon(Integer couponid) {
		return dao.findByPrimaryKey(couponid);
	}

	public List<CouponVO> getAll() {
		return dao.getAll();
	}
}