package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("vcl")
public final class Vehicle {

   
//Has-a property
    @Autowired
   // @Qualifier("pEngine")
    @Qualifier("travel")
	private IEngine iEngine;
	
	public Vehicle( )
	{
		System.out.println("Vehicle.Vehicle(0-param constructor)");
		
		
	}
	//b.method
	public void journey(String start,String End) {
		iEngine.startEngine();
		System.out.println("Started from::"+start);
		iEngine.stopEngine();
		System.out.println("Ended from::"+End);
		//return null;
		//return  start+" "+ End;
	}
}
