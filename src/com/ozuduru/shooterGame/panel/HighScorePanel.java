package com.ozuduru.shooterGame.panel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import com.ozuduru.shooterGame.Button;
import com.ozuduru.shooterGame.FilePath;
import com.ozuduru.shooterGame.Game;
import com.ozuduru.shooterGame.HighScore;
import com.ozuduru.shooterGame.Size;

public class HighScorePanel extends Panel {
	private static JTextField txtHighScore;
	private static Button backButton0;
	private Font defaultFont;
	
	public HighScorePanel() {
		backButton0 = new Button();
		backButton0.initialize(FilePath.back0, FilePath.back1, FilePath.back2);
		defaultFont = new Font(Font.SERIF, Font.BOLD, 24);
	}
	
	@Override
	public JPanel initializePanel() {
		Size mainWindowSize = Game.getMainWindowSize();
		panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		panel.setBounds(0, 0, mainWindowSize.getWidth(), mainWindowSize.getHeight());
		panel.setBackground(Color.WHITE);
		panel.setCursor(Game.getCursorDefault());
		
		JPanel innerPanel = new JPanel(new GridLayout(2, 1, 5, 5));
		innerPanel.setPreferredSize(new Dimension(800, 220));
		innerPanel.setBackground(Color.WHITE);
		
		JLabel lblMessage = new JLabel("High Score", JLabel.CENTER);
		lblMessage.setForeground(Color.BLACK);
		lblMessage.setFont(defaultFont);
		lblMessage.setHorizontalTextPosition(JLabel.CENTER);
		
		JTextField txtHighScore = setTxtHighScore();
		innerPanel.add(lblMessage, BorderLayout.NORTH);
		innerPanel.add(txtHighScore, BorderLayout.CENTER);
		
		panel.add(innerPanel);
		panel.add(backButton0.getButton());
		return panel;
	}
	
	public JTextField setTxtHighScore() {
		HighScore highScoreClass = Game.getHighScore();
		txtHighScore = new JTextField(Integer.toString(highScoreClass.getHighScore()), 6);
		txtHighScore.setFont(defaultFont);
		txtHighScore.setHorizontalAlignment(JTextField.CENTER);
		txtHighScore.setEditable(false);
		return txtHighScore;
	}
	
	public JTextField getTxtHighScore() {
		return txtHighScore;
	}

	public Button getBackButton0() {
		return backButton0;
	}

	public void setBackButton0(Button backButton0) {
		HighScorePanel.backButton0 = backButton0;
	}
	
	public JButton getBackJButton0() {
		return backButton0.getButton();
	}
	
	public Font getDefaultFont() {
		return defaultFont;
	}

	public void setDefaultFont(Font defaultFont) {
		this.defaultFont = defaultFont;
	}

}
