package com.braggstripe11111.dao;

import java.util.List;

import com.braggstripe11111.dao.GenericDAO;
import com.braggstripe11111.domain.Coupon;





public interface CouponDAO extends GenericDAO<Coupon, Integer> {
  
	List<Coupon> findAll();
	






}


