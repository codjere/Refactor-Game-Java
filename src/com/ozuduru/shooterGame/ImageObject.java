package com.ozuduru.shooterGame;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;

public class ImageObject {
	private Image image;

	public ImageObject (String filePath) {
		Toolkit defaultToolKit = Toolkit.getDefaultToolkit();
		this.image = defaultToolKit.getImage(getClass().getResource(filePath));
	}
	
	public void paintGraphics2DImage(Graphics2D g2d, int x, int y) {
		g2d.drawImage(image, x, y, null);
	}
	
	public void paintGraphicsImage(Graphics g, int x, int y) {
		g.drawImage(image, x, y, null);
	}
	
	public int getImageHeight() {
		return this.image.getHeight(null);
	}

	public Image getImage() {
		return image;
	}

	public void setImage(Image image) {
		this.image = image;
	}
	
}
