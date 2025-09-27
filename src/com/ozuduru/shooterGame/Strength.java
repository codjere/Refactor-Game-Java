package com.ozuduru.shooterGame;

public class Strength {
	private int strength;

	public int getStrength() {
		return strength;
	}

	public void setStrength(int strength) {
		if (strength >= 0)
			this.strength = strength;
		else
			throw new IllegalArgumentException("Value of strength CANNOT BE a negative number!");
	}
}
