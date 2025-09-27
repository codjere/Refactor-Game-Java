/*********************************************************************************
*File: EnemyGenerator.java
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
 * Code Smell 2	: Divergent Change [fileGreenAlien dan fileBlueAlien] (done)
 * Code Smell 3	: Long Parameter List (done)
 */
package com.ozuduru.shooterGame;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

public class EnemyGenerator {
	private BufferedImage[] greenFrames, blueFrames;
	private Random rand;
	
	public EnemyGenerator() throws IOException {
		rand = new Random(1000000000);
		greenFrames = SpriteSheetLoader.createSprites(new SpriteSheetInfo(FilePath.greenAlien, 2, 5));
		blueFrames = SpriteSheetLoader.createSprites(new SpriteSheetInfo(FilePath.blueAlien, 3, 6));
	}
	
	public Alien randomlyGenerateNewEnemy() {
		Size sizeMainWindow = Game.sizeMainWindow;
		int creatureType = rand.nextInt(2);
		Coordinate coordinate = new Coordinate((rand.nextInt(100) + (sizeMainWindow.getWidth() - 100)), rand.nextInt(sizeMainWindow.getHeight() - 200) + 50);
		
		switch (creatureType) {
		case 0:
			return new GreenAlien(greenFrames, 5, coordinate);
		case 1:
			return new BlueAlien(blueFrames, 12, coordinate);
		}
		
		return null;
	}

}
