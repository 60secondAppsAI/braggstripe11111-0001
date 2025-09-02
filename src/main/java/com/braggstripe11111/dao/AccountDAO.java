package com.braggstripe11111.dao;

import java.util.List;

import com.braggstripe11111.dao.GenericDAO;
import com.braggstripe11111.domain.Account;





public interface AccountDAO extends GenericDAO<Account, Integer> {
  
	List<Account> findAll();
	






}


