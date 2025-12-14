package com.emp.model;

import java.util.*;

public interface CouponDAO_interface {
		public void insert(CouponVO couponVO);
		public void update(CouponVO couponVO);
		public CouponVO findByPrimaryKey(Integer couponid);
		public List<CouponVO> getAll();
}
