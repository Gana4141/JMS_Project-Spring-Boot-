package com.nt.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Customer;

@RestController
public class CustomerOperationController
{
	@GetMapping("/report")
      public  Customer showData()
      {
    	  Customer cust = new Customer(1010,"Sanjay","Bang",4525.90f);
    	    return cust;
      }
}
