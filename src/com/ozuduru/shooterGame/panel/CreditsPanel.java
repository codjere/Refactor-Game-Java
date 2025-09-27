package com.ozuduru.shooterGame.panel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;

import com.ozuduru.shooterGame.Button;
import com.ozuduru.shooterGame.FilePath;
import com.ozuduru.shooterGame.Game;

public class CreditsPanel extends Panel {
	private final String fileCredits = "../data/credits.txt";
	private Button backButton1;

	public CreditsPanel() {
		backButton1 = new Button();		
		backButton1.initialize(FilePath.back0, FilePath.back1, FilePath.back2);
	}
	
	@Override
	public JPanel initializePanel() throws IOException {
		panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		panel.setBounds(0, 0, Game.getMainWindowSize().getWidth(), Game.getMainWindowSize().getHeight());
		panel.setBackground(Color.WHITE);
		panel.setCursor(Game.getCursorDefault());
		String text = "CREDITS";

		if(getClass().getResourceAsStream(fileCredits) == null)
			throw new FileNotFoundException("credits.txt could NOT be found!");
		else {
			BufferedReader reader = new BufferedReader(new InputStreamReader(getClass().getResourceAsStream(fileCredits)));
			String line = " ";
			while(line != null) {
				text = text + "\n" + line;
				line = reader.readLine();
			}
			reader.close();
		}
		
		JTextPane txtPane = new JTextPane();
		txtPane.setText(text);
		txtPane.setEditable(false);
		
		StyledDocument doc = txtPane.getStyledDocument();
		
		SimpleAttributeSet body = new SimpleAttributeSet();
		SimpleAttributeSet header = new SimpleAttributeSet();
		
		setBodyFont16AndCenterAlignment(body);
		setBoldHeaderFont24AndCenterAlignment(header);
		
		doc.setParagraphAttributes(7, doc.getLength(), body, false);
		doc.setParagraphAttributes(0, 7, header, false);
		
		JScrollPane scrollPane = new JScrollPane(txtPane);
		scrollPane.setPreferredSize(new Dimension(850, Game.getMainWindowSize().getHeight() - 200));
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

		panel.add(scrollPane);
		panel.add(backButton1.getButton());
		return panel;
	}
	
	public Button getBackButton1() {
		return backButton1;
	}

	public void setBackButton1(Button backButton1) {
		this.backButton1 = backButton1;
	}
	
	public JButton getBackJButton1() {
		return backButton1.getButton();
	}
	
	public void setBodyFont16AndCenterAlignment(SimpleAttributeSet body) {
		StyleConstants.setAlignment(body, StyleConstants.ALIGN_CENTER);
		StyleConstants.setFontSize(body, 16);
	}
	
	public void setBoldHeaderFont24AndCenterAlignment(SimpleAttributeSet header) {
		StyleConstants.setFontSize(header, 24);
		StyleConstants.setBold(header, true);
		StyleConstants.setAlignment(header, StyleConstants.ALIGN_CENTER);
	}
}
