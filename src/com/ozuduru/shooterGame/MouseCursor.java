package com.ozuduru.shooterGame;

import java.awt.Cursor;
import java.awt.Image;
import java.awt.Point;
import java.awt.Toolkit;

public class MouseCursor {
	private Cursor cursor;
	
	public MouseCursor(String filePath, int hotspots_side) {
		Toolkit toolkit = getDefaultToolKit();
		Image image = readImageFromFilePath(toolkit, filePath);
		cursor = createNewCursor(toolkit, hotspots_side, image);
	}
	
	public Toolkit getDefaultToolKit() {
		return Toolkit.getDefaultToolkit();
	}
	
	public Image readImageFromFilePath(Toolkit toolkit, String filePath) {
		return toolkit.getImage(getClass().getResource(filePath));
	}
	
	public Cursor createNewCursor(Toolkit toolkit, int hotspots_side, Image image) {
		return toolkit.createCustomCursor(image, new Point(hotspots_side, hotspots_side), "cursorLocked");
	}

	public Cursor getCursor() {
		return cursor;
	}

	public void setCursor(Cursor cursor) {
		this.cursor = cursor;
	}
	
}
