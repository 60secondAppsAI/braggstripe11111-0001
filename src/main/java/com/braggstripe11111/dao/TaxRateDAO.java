package com.braggstripe11111.dao;

import java.util.List;

import com.braggstripe11111.dao.GenericDAO;
import com.braggstripe11111.domain.TaxRate;





public interface TaxRateDAO extends GenericDAO<TaxRate, Integer> {
  
	List<TaxRate> findAll();
	






}


