package com.ozuduru.shooterGame;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class Frame {
	private BufferedImage[] frames;
	private int frameLivingLimit, frameDeadLimit, frameCurrent, frameStart;
	
	public int getFrameWidth() {
		return frames[0].getWidth();
	}
	
	public int getFrameHeight() {
		return frames[0].getHeight();
	}
	
	public void setAnimationImageFrames(BufferedImage[] frames, int frameLivingLimit) {
		this.frames = frames;
		if(frameLivingLimit > 0)
			this.frameLivingLimit = frameLivingLimit;
		else
			throw new IllegalArgumentException("frameLivingLimit CANNOT BE zero or a negative number!");
		this.frameDeadLimit = frames.length;
		this.frameStart = 0;
		this.frameCurrent = frameStart;
	}
	
	public boolean isAlive() {
		return frameCurrent < frameDeadLimit;
	}
	
	public void drawCurrentImage(Graphics2D g2d) {
		g2d.drawImage(frames[frameCurrent], 0, 0, null);
	}
	
	public void decideFrameCurrent(boolean isDead) {
		if((++frameCurrent == frameLivingLimit) && !isDead)
			frameCurrent = frameStart;
		else if(isDead) 
			frameCurrent = (frameCurrent < frameLivingLimit) ? frameLivingLimit : (frameCurrent + 1);
	}
	
	public BufferedImage[] getFrames() {
		return frames;
	}
	
	public void setFrames(BufferedImage[] frames) {
		this.frames = frames;
	}
	
	public int getFrameLivingLimit() {
		return frameLivingLimit;
	}
	
	public void setFrameLivingLimit(int frameLivingLimit) {
		this.frameLivingLimit = frameLivingLimit;
	}
	
	public int getFrameDeadLimit() {
		return frameDeadLimit;
	}
	
	public void setFrameDeadLimit(int frameDeadLimit) {
		this.frameDeadLimit = frameDeadLimit;
	}
	
	public int getFrameCurrent() {
		return frameCurrent;
	}
	
	public void setFrameCurrent(int frameCurrent) {
		this.frameCurrent = frameCurrent;
	}
	
	public int getFrameStart() {
		return frameStart;
	}
	
	public void setFrameStart(int frameStart) {
		this.frameStart = frameStart;
	}
	
}
