package com.nt.client;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.AppConfig;
import com.nt.sbeans.Vehicle;

public class StrategyDPTest {

	public static void main(String[] args) 
	{
		//create the ioc container
	try(AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class)){
		//get target spring bean class obj 
		Vehicle  vehicle=ctx.getBean("vcl",Vehicle.class);
		//invoke the b.method
	 vehicle.journey("hyd", "goa");
	 //System.out.println(msg);
	}

}
	}
