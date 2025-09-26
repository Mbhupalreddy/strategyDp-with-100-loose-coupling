package com.nt.sbeans;

import org.springframework.stereotype.Component;

@Component("dEngine")
public final class DesielEngine implements IEngine {

	@Override
	public void startEngine() {
	System.out.println("DisealEngine:diseal Engine Started");
	
		
	}

	@Override
	public void stopEngine() {
		System.out.println("DisealEngine:diseal engine Stopped");
		
	}

}
