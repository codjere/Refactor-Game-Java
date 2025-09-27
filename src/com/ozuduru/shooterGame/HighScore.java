package com.ozuduru.shooterGame;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.net.URLDecoder;
import java.security.CodeSource;
import java.security.ProtectionDomain;

public class HighScore {
	ProtectionDomain protectionDomain = getClass().getProtectionDomain();
	CodeSource codeSource = protectionDomain.getCodeSource();
	URL location = codeSource.getLocation();
	String path = location.getPath();
	private final String fileScore = new File(path).getParent() +
			File.separator + "__score_data__.txt";
	private int highScore = 0;
	private String encodingSystem = "UTF-8";
	
	public HighScore(int highScore) {
		this.setHighScore(highScore);
	}
	
	public void setHighScoreZeroIfFileIsEmpty(String line) {
		setHighScore( (line != null) ? Integer.parseInt(line) : 0 );
	}
	
	public void loadHighScore() throws IOException {
		File file = new File(URLDecoder.decode(fileScore, encodingSystem));
		
		if (!doesFileExist(file)) {
			file.createNewFile();
			setHighScore(0);
		}
		else {
			BufferedReader reader = new BufferedReader(new FileReader(file));
			String line = reader.readLine();
			setHighScoreZeroIfFileIsEmpty(line);
			reader.close();
		}
	}
	
	public boolean doesFileExist(File file) {
		return file.canRead();
	}

	public void setHighScore(int score) {
		if(score < 0)
			throw new IllegalArgumentException("High Score CANNOT BE a negative number!");
		if(score > highScore)
			highScore = score;
	}
	
	public int getHighScore() {
		return highScore;
	}

	public String getFileScore() {
		return fileScore;
	}

	public String getEncodingSystem() {
		return encodingSystem;
	}

	public void setEncodingSystem(String encodingSystem) {
		this.encodingSystem = encodingSystem;
	}
}
