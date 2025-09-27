/*********************************************************************************
*File: BlueAlien.java
*Author: Onur Ozuduru
*   e-mail: onur.ozuduru { at } gmail.com
*   github: github.com/onurozuduru
*   twitter: twitter.com/OnurOzuduru
*
*License: The MIT License (MIT)
*
*   Copyright (c) 2014 Onur Ozuduru
*   Permission is hereby granted, free of charge, to any person obtaining a copy
*   of this software and associated documentation files (the "Software"), to deal
*   in the Software without restriction, including without limitation the rights
*   to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
*   copies of the Software, and to permit persons to whom the Software is
*   furnished to do so, subject to the following conditions:
*  
*   The above copyright notice and this permission notice shall be included in all
*   copies or substantial portions of the Software.
*  
*   THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
*   IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
*   FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
*   AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
*   LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
*   OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
*   SOFTWARE.
*********************************************************************************/

/*
 * Code Smell 1	: Comment (done)
 * Code Smell 2	: Primitive Obsession (strength) (done)
 * Code Smell 3	: Long Parameter List (Constructor) (done)
 * Code Smell 5	: Data Clumps (x, y) (done)
 * Code Smell 9	: Dead Code (done)
 */
package com.ozuduru.shooterGame;

import java.awt.image.BufferedImage;

public class BlueAlien extends Alien {
	private final int scorePoint = 200;
	protected Strength strength;
	protected int shotCount;
	private int secondLivingLimit;
	
	public BlueAlien(BufferedImage[] frames, int frameLivingLimit, Coordinate coordinate) {
		super(frames, frameLivingLimit / 2, coordinate);
		strength = new Strength();
		secondLivingLimit = frameLivingLimit;
		moveSpeed.setMoveSpeed(6);
		shotCount = 0;
		
		int totalShotToDie = 3;
		strength.setStrength(totalShotToDie);
	}

	@Override
	public void shooting() {
		int frameNumberAfterFirstShot = 6;
		if(++shotCount < strength.getStrength()) {
			frame.setFrameStart(frameNumberAfterFirstShot);
			frame.setFrameLivingLimit(secondLivingLimit);
		}
		else
			isDead = true;
		repaint();
	}

	@Override
	public int getScorePoint() {
		return this.scorePoint;
	}
}
