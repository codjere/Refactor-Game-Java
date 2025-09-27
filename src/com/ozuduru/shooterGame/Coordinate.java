package com.ozuduru.shooterGame;

public class Coordinate {
    private int x, y;
    
    public Coordinate(int x, int y) {
    	this.x = x;
    	this.y = y;
    }
    
    public boolean isAlienReachingGameOverBoundary(int gameOverBoundary) {
		return x <= gameOverBoundary;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		if(x >= 0)
			this.x = x;
		else
			throw new IllegalArgumentException("x CANNOT BE negative!");
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		if(y >= 0)
			this.y = y;
		else
			throw new IllegalArgumentException("y CANNOT BE negative!");		
	}
    
}
