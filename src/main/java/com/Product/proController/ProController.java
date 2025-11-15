package com.Product.proController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ProController {
	@Autowired
	ProService es;
}
