package com.braggstripe11111.dao;

import java.util.List;

import com.braggstripe11111.dao.GenericDAO;
import com.braggstripe11111.domain.Log;





public interface LogDAO extends GenericDAO<Log, Integer> {
  
	List<Log> findAll();
	






}


