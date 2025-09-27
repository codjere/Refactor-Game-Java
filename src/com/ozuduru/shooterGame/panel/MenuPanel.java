package com.ozuduru.shooterGame.panel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

import com.ozuduru.shooterGame.Button;
import com.ozuduru.shooterGame.FilePath;
import com.ozuduru.shooterGame.Game;

public class MenuPanel extends Panel {
	private Button playButton, quitButton, creditsButton, highScoreButton;
	
	public MenuPanel() {
		playButton = new Button();
		playButton.initialize(FilePath.play0, FilePath.play1, FilePath.play2);
		highScoreButton = new Button();
		highScoreButton.initialize(FilePath.highScore0, FilePath.highScore1, FilePath.highScore2);
		creditsButton = new Button();
		creditsButton.initialize(FilePath.credits0, FilePath.credits1, FilePath.credits2);
		quitButton = new Button();
		quitButton.initialize(FilePath.quit0, FilePath.quit1, FilePath.quit2);
	}
	
	public Button getPlayButton() {
		return playButton;
	}

	public void setPlayButton(Button playButton) {
		this.playButton = playButton;
	}

	public Button getQuitButton() {
		return quitButton;
	}

	public void setQuitButton(Button quitButton) {
		this.quitButton = quitButton;
	}

	public Button getCreditsButton() {
		return creditsButton;
	}

	public void setCreditsButton(Button creditsButton) {
		this.creditsButton = creditsButton;
	}

	public Button getHighScoreButton() {
		return highScoreButton;
	}

	public void setHighScoreButton(Button highScoreButton) {
		this.highScoreButton = highScoreButton;
	}
	
	public JButton getPlayJButton() {
		return playButton.getButton();
	}

	public JButton getQuitJButton() {
		return quitButton.getButton();
	}

	public JButton getCreditsJButton() {
		return creditsButton.getButton();
	}

	public JButton getHighScoreJButton() {
		return highScoreButton.getButton();
	}

	public JPanel initializePanel() {
		// TODO Auto-generated method stub
		panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		panel.setBounds(0, 0, Game.getMainWindowSize().getWidth(), Game.getMainWindowSize().getHeight());
		panel.setBackground(Color.WHITE);
		panel.setCursor(Game.getCursorDefault());
		
		JPanel innerPanel = new JPanel(new GridLayout(4, 1, 5, 5));
		innerPanel.setPreferredSize(new Dimension(310, 440));
		innerPanel.setBackground(Color.WHITE);
		
		innerPanel.add(playButton.getButton());
		innerPanel.add(highScoreButton.getButton());
		innerPanel.add(creditsButton.getButton());
		innerPanel.add(quitButton.getButton());
		
		panel.add(innerPanel);
		return panel;
	}

}
