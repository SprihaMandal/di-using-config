package com.pworks.demo;

public class OpeningDiscount implements Discount {

	@Override
	public void getDiscount() {
		System.out.println("20% off over everything!");
	}

}
