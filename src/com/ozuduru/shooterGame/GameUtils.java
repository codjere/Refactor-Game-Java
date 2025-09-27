package com.ozuduru.shooterGame;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URLDecoder;

import javax.swing.JOptionPane;

public class GameUtils {
	public static void exceptionIO(String e) {
		JOptionPane.showMessageDialog(null,
				"It seems that there is a problem on your file system!\nError: " + e,
				"Opps!! Something went wrong!", JOptionPane.ERROR_MESSAGE);
	}
	
	public static void exceptionOther(String e) {
		JOptionPane.showMessageDialog(null,
				"We are sorry about that!\nError: " + e,
				"Opps!! Something went wrong!", JOptionPane.ERROR_MESSAGE);
	}
	
	public static void exceptionSecurity(String e) {
		JOptionPane.showMessageDialog(null,
				"It seems that there is a problem about file's permission!\nError: " + e,
				"Opps!! Something went wrong!", JOptionPane.ERROR_MESSAGE);
	}
	
	public static void saveHighScore(String fileScore, String encodingSystem) throws IOException, SecurityException {
		File file = new File(URLDecoder.decode(fileScore, encodingSystem));
		HighScore highScorePanel = Game.getHighScore();
		
		if(!file.canWrite())
			file.createNewFile();
		BufferedWriter writer = new BufferedWriter(new FileWriter(file));
		
		writer.write(Integer.toString(highScorePanel.getHighScore()));
		writer.close();
	}
}
