package com.braggstripe11111.dao;

import java.util.List;

import com.braggstripe11111.dao.GenericDAO;
import com.braggstripe11111.domain.Balance;





public interface BalanceDAO extends GenericDAO<Balance, Integer> {
  
	List<Balance> findAll();
	






}


