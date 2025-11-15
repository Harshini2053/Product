package com.Product.proService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Product.proDao.ProDao;

@Service
public class ProService {
	@Autowired
	ProDao ed;

}
