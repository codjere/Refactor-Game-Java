package com.ozuduru.shooterGame;

import javax.swing.Timer;

public class AnimationTimer {
	private Timer animationTimer;
	
	public void startAnimationTimer() {
		this.animationTimer.start();
	}
	
	public void stopAnimationTimer() {
		this.animationTimer.stop();
	}
	
	public Timer getAnimationTimer() {
		return animationTimer;
	}

	public void setAnimationTimer(Timer animationTimer) {
		this.animationTimer = animationTimer;
	}
	
}
