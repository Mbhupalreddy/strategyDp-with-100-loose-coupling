package com.nt.sbeans;

import org.springframework.stereotype.Component;

//first dependent 
@Component("pEngine")
public final class PetrolEngine implements IEngine {

	@Override
	public void startEngine() {
	System.out.println("PetrolEngine.Petrol Engine Started");
	
		
	}

	@Override
	public void stopEngine() {
		System.out.println("PetrolEngine.petrol engine Stopped");
		
	}

}
