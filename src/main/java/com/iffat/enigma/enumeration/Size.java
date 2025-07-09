package com.iffat.enigma.enumeration;

public enum Size {
	SMALL("200000"),
	LARGE("300000");

	private final String price;

	Size(String price) {
		this.price = price;
	}

	public String getPrice() {
		return price;
	}
}
