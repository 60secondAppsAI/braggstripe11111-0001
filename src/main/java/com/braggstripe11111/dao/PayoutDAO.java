package com.braggstripe11111.dao;

import java.util.List;

import com.braggstripe11111.dao.GenericDAO;
import com.braggstripe11111.domain.Payout;





public interface PayoutDAO extends GenericDAO<Payout, Integer> {
  
	List<Payout> findAll();
	






}


