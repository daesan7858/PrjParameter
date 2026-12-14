package com.green.basic.loose;

public class CoffeeMaker {
	private CoffeeMachine coffeeMachine;
	
	// 생성자
	public CoffeeMaker(CoffeeMachine coffeeMachine) {
		this.coffeeMachine = coffeeMachine;
	}

	// Setter
	public void setCoffeeMachine(CoffeeMachine coffeeMachine) {
		this.coffeeMachine = coffeeMachine;
	}
	
	// Method
	public void makeCoffee() {
		System.out.println(coffeeMachine.brew());
	}
	
}
