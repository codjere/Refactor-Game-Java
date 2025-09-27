/*********************************************************************************
*File: Cannon.java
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
 * Code Smell 5 : Data Clumps (width, height) (done)
 * Code smell 7	: Divergent Change (cannonImage, cannonFireImage, 3 filePath) (done)
 * Code Smell 10: Message Chain (Toolkit.getDefaultToolkit().getImage(getClass().getResource(filePath))) (done)
 * Code Smell 12: Duplicate Code (Toolkit.getDefaultToolkit().getImage(getClass().getResource(filePath))) (done)
 */
package com.ozuduru.shooterGame;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

public class Cannon extends JPanel {
	private final Size panelSize;
	private ImageObject cannonImage, cannonFireImage, cannonBackgroundImage;
	
	private int positionYOfPanelOnTheWindow, cannonPositionYOnPanel;
	private double cannonAngle;
	private static boolean fire;
	
	public Cannon() {
		panelSize = new Size(100, 150);
		positionYOfPanelOnTheWindow = calculatePositionYOfPanelOnWindow();
		
		setPositionAndSize();
		setBackground(Color.WHITE);
		 
		setFire(false);
		setImages();
	}
	
	public int calculatePositionYOfPanelOnWindow() {
		Size sizeMainWindow = Game.getMainWindowSize();
		return (sizeMainWindow.getHeight() / 2) - (panelSize.getHeight() / 2) + 50;
	}
	
	public void setPositionAndSize() {
		int positionX = 0;
		setBounds(positionX, positionYOfPanelOnTheWindow, panelSize.getWidth(), panelSize.getHeight());
	}

	private void setImages() {
		initializeNormalFireBackgroundCannon();
		waitUntilImageReturnHeight();
		calculateCanonImageYPositionOnThePanel();
	}
	
	public void initializeNormalFireBackgroundCannon() {
		cannonImage = new ImageObject(FilePath.cannonImage);
		cannonFireImage = new ImageObject(FilePath.cannonFireImage);
		cannonBackgroundImage = new ImageObject(FilePath.cannonBackGround);
	}
	
	public void waitUntilImageReturnHeight() {
		int imageHeightUnknownNumber = -1;
		while(cannonImage.getImageHeight() == imageHeightUnknownNumber)
			System.out.println("class Canon: Waiting for image height...");
	}
	
	public void calculateCanonImageYPositionOnThePanel() {
		cannonPositionYOnPanel = (panelSize.getHeight() / 2) - (cannonImage.getImageHeight() / 2) - 15;
		cannonAngle = 0;
	}

	public static void setFire(boolean f) {
		fire = f;
	}
	
	public void rotate(int x, int y, boolean fire) {
		setFire(fire);
		cannonAngle = calculateAngleOfImage(x, y);
		repaint();
	}
	
	public double calculateAngleOfImage(int x, int y) {
		return Math.atan2(y - (positionYOfPanelOnTheWindow + cannonPositionYOnPanel), x);
	}
	
	@Override
	public void paint(Graphics g) {
		super.paint(g);

		Graphics2D g2d = (Graphics2D) g;
		
		int rotationOriginX = 15;
		int rotationOriginY = cannonPositionYOnPanel + 60;
		g2d.rotate(cannonAngle, rotationOriginX, rotationOriginY);
		
		if(!fire)
			cannonImage.paintGraphics2DImage(g2d, 0, cannonPositionYOnPanel);
		else
			cannonFireImage.paintGraphics2DImage(g2d, 0, cannonPositionYOnPanel);
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		cannonBackgroundImage.paintGraphicsImage(g, 0, 0);
	}
}