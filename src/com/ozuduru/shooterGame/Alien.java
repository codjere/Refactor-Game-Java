/*********************************************************************************
*File: Alien.java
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
 * Code Smell 1	: Comment [Solusi : mengganti nama variable dan nama method yang dapat menjelaskan comments] (done)
 * Code Smell 2	: Primitive Obsession (frameLivingLimit, frameDeadLimit, frameCurrent, frameStart) (done)
 * Code Smell 3	: Long Parameter List (Constructor) (done)
 * Code Smell 4	: Large Class (animationTimer, moveSpeed, dan lainnya yang diextract classnya) (done)
 * Code Smell 5	: Data Clumps (x, y | width, height | filePath, row, column) (done)
 * Code Smell 6	: Temporary Field (gameOverBoundary) (done)
 * Code smell 7	: Divergent Change (animationTimer, moveSpeed, dan lainnya yang diextract classnya) (done)
 * Code Smell 8	: Long Method (Constructor) (done)
 * Code Smell 9	: Dead Code (done)
 */
package com.ozuduru.shooterGame;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;
import javax.swing.Timer;

public abstract class Alien extends JPanel implements Creature, MouseListener {
	private final int scorePoint = 100;
	
	protected boolean isDead;
	protected Coordinate coordinate;
	protected Size size;
	protected MoveSpeed moveSpeed;
	protected Frame frame;
	protected AnimationTimer animationTimer;
	
	public Alien(BufferedImage[] frames, int frameLivingLimit, Coordinate coordinate) {
		frame = new Frame();
		size = new Size(frames[0].getWidth(), frames[0].getHeight());
		animationTimer = new AnimationTimer();
		moveSpeed = new MoveSpeed();
		frame.setAnimationImageFrames(frames, frameLivingLimit);
		
		this.coordinate = coordinate;
		
		setWidthAndHeight();
		isDead = false;
		
		setPanelSizeAndPosition();
		
		setTransparentBackground();
		
		addListener();
		
		animationLoop();
	}
	
	public void animationLoop() {
		animationTimer.setAnimationTimer(new Timer(Game.REFRESH_TIME, new ActionListener() {		
			@Override
			public void actionPerformed(ActionEvent e) {
				if(!GameBoard.isGameOver)
					update();
			}
		}));
		animationTimer.startAnimationTimer();
	}
	
	public void setWidthAndHeight() {
		size.setWidth(frame.getFrameWidth());
		size.setHeight(frame.getFrameHeight());
	}
	
	public void setPanelSizeAndPosition() {
		int width = size.getWidth();
		int height = size.getHeight();
		setPreferredSize(new Dimension(width, height));
		setBounds(coordinate.getX(), coordinate.getY(), width, height);
	}
	
	public void setTransparentBackground() {
		setOpaque(true);
		setBackground(new Color(0, 0, 0, 0));
	}
	
	public void addListener() {
		addMouseListener(this);
	}
	
	public abstract void shooting();
	
	@Override
	public Timer getAnimationTimer() {
		return animationTimer.getAnimationTimer();
	}
	
	@Override
	public void move() {
		int gameOverBoundary = 100;
		if(!isDead){
			if (coordinate.isAlienReachingGameOverBoundary(gameOverBoundary)) {
				coordinate.setX(gameOverBoundary);
				GameBoard.isGameOver = true;
				animationTimer.stopAnimationTimer();
			} else {
				coordinate.setX(coordinate.getX() - moveSpeed.getMoveSpeed());
			}
			setLocationFromPanel();
		}
	}
	
	public void setLocationFromPanel() {
		setLocation(coordinate.getX(), coordinate.getY()); 
	}

	@Override
	public boolean isAlive() {
		return (frame.isAlive());
	}
	
	@Override
	public void paint(Graphics g) {
		callPaintSuperClassToClear(g);
		Graphics2D g2d = (Graphics2D) g;
		
		if(isAlive())
			frame.drawCurrentImage(g2d);
		else
			drawTransparentColor();
	}
	
	public void callPaintSuperClassToClear(Graphics g) {
		super.paint(g);
	}
	
	public void drawTransparentColor() {
		setForeground(new Color(0,0,0,0));
	}
	
	@Override
	public void update() {
		setNewLocationOfThePanel();
		
		frame.decideFrameCurrent(isDead);
		
		paintCurrentImage();
	}
	
	public void setNewLocationOfThePanel() {
		move();
	}
	
	public void paintCurrentImage() {
		repaint();
	}

	@Override
	public int getScorePoint() {
		return this.scorePoint;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		if(GameBoard.isGameOver)
			return;
		Cannon.setFire(true);
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		setCursor(Game.getCursorLocked());
	}

	@Override
	public void mouseExited(MouseEvent e) {
		setCursor(Game.getCursorUnlocked());
	}

	@Override
	public void mousePressed(MouseEvent e) {
		if(GameBoard.isGameOver)
			return;
		Cannon.setFire(true);
		shooting();
		update();
	}
	
	@Override
	public void mouseReleased(MouseEvent e) {
		if(GameBoard.isGameOver)
			return;
		Cannon.setFire(false);
	}
}
