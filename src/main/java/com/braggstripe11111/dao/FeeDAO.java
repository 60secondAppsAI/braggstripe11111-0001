package com.braggstripe11111.dao;

import java.util.List;

import com.braggstripe11111.dao.GenericDAO;
import com.braggstripe11111.domain.Fee;





public interface FeeDAO extends GenericDAO<Fee, Integer> {
  
	List<Fee> findAll();
	






}


