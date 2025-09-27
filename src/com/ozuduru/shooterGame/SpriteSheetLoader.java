/*********************************************************************************
*File: SpriteSheetLoader.java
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
 * Code Smell 5	: Data Clumps (done)
 */
package com.ozuduru.shooterGame;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class SpriteSheetLoader {
	
	public SpriteSheetLoader() {		
	}
	
	public static BufferedImage readImage(SpriteSheetInfo ssi) throws IOException {
		return ImageIO.read(SpriteSheetLoader.class.getResourceAsStream(ssi.getFilePath()));
	}
	
	public static BufferedImage[] createSprites(SpriteSheetInfo ssi) 
			throws IOException {
		int row = ssi.getRow();
		int col = ssi.getCol();
		if(row <= 0 || col <= 0)
			throw new IllegalArgumentException("row and col must be positive!");
		
		int arraySize = row * col;
		BufferedImage spriteSheet = readImage(ssi);
		
		int width = calculateSpriteWidth(spriteSheet, col);
		int height = calculateSpriteHeight(spriteSheet, row);

		BufferedImage[] sprites = getSpritesFromSpriteSheet(spriteSheet, arraySize, row, col, width, height);
		return sprites;
	}
	
	public static int calculateSpriteWidth(BufferedImage spriteSheet, int col) {
		return spriteSheet.getWidth() / col;
	}
	
	public static int calculateSpriteHeight(BufferedImage spriteSheet, int row) {
		return spriteSheet.getHeight() / row;
	}
	
	public static BufferedImage[] getSpritesFromSpriteSheet(BufferedImage spriteSheet, int arraySize, int row, int col, int width, int height) {
		BufferedImage[] sprites = new BufferedImage[row * col];
		for(int i = 0; i < row; ++i)
			for(int j = 0; j < col; ++j)
				sprites[(i * col) + j] = spriteSheet.getSubimage(j * width, i * height, width, height);
		return sprites;
	}
}
