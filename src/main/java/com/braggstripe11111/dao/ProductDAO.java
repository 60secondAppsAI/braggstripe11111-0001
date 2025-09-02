package com.braggstripe11111.dao;

import java.util.List;

import com.braggstripe11111.dao.GenericDAO;
import com.braggstripe11111.domain.Product;





public interface ProductDAO extends GenericDAO<Product, Integer> {
  
	List<Product> findAll();
	






}


