/*********************************************************************************
*File: Game.java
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
 * Code Smell 4	: Large Class (solusinya sama kaya Divergent Change. Karena kelasnya terlalu gede, dilakukan extract class menjadi lebih kecil) (done)
 * Code Smell 7	: Divergent Change (fileCursor (filePath), menuPanel, highScorePanel, creditsPanel, button, Cursor -> MouseCursor) (done)
 * Code Smell 10: Message Chain (fileScore) (done)
 * Code Smell 8	: Long Method (done)
 * Code Smell 2 : Primitive Obsession (highScore) (done)
 * Code Smell 5	: Data Clumps (highScorePanel dan backButton0 dan font, CreditsPanel dan backButton0, MenuPanel dan [playButton, quitButton, creditsButton, highScoreButton])
 */
package com.ozuduru.shooterGame;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

import com.ozuduru.shooterGame.panel.CreditsPanel;
import com.ozuduru.shooterGame.panel.HighScorePanel;
import com.ozuduru.shooterGame.panel.MenuPanel;

public class Game extends JFrame implements ActionListener {
	protected static MouseCursor cursorLocked, cursorUnlocked, cursorDefault;
	
	protected static final Size sizeMainWindow = new Size(900, 500);
	protected final static int REFRESH_TIME = 150;
	protected static HighScore highScore;
	
	private MenuPanel menuPanel;
	private HighScorePanel highScorePanel;
	private CreditsPanel creditsPanel;
	
	public enum GameState {NEW, CONTINUE, OVER, HIGHSCORE, CREDITS, WAIT, QUIT};
	public static GameState state;
	
	public Game() throws HeadlessException, IOException {
		this("SHOOTER GAME");
	}

	public Game(String title) throws IOException {
		super(title);
		highScore = new HighScore(0);
		createCursors();
		initializePanels();
		highScore.loadHighScore();
		addActionListenerMenuPanelButtons();
		setLayoutNull();
	}
	
	public void initializePanels() throws IOException {
		menuPanel = new MenuPanel();
		menuPanel.initializePanel();
		highScorePanel = new HighScorePanel();
		highScorePanel.initializePanel();
		creditsPanel = new CreditsPanel();
		creditsPanel.initializePanel();
	}
	
	public void addActionListenerMenuPanelButtons() {
		JButton playJButton = menuPanel.getPlayJButton(), quitJButton = menuPanel.getQuitJButton(), creditsJButton = menuPanel.getCreditsJButton(), highScoreJButton = menuPanel.getHighScoreJButton(), backJButton0 = highScorePanel.getBackJButton0(), backJButton1 = creditsPanel.getBackJButton1();
		
		playJButton.addActionListener(this);
		quitJButton.addActionListener(this);
		creditsJButton.addActionListener(this);
		highScoreJButton.addActionListener(this);
		backJButton0.addActionListener(this);
		backJButton1.addActionListener(this);
	}
	
	public static Size getMainWindowSize() {
		return sizeMainWindow;
	}
	
	public static HighScore getHighScore() {
		return highScore;
	}
	
	public void setLayoutNull() {
		setLayout(null);
		setPreferredSize(new Dimension(sizeMainWindow.getWidth(), sizeMainWindow.getHeight()));
		setBackground(Color.WHITE);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setResizable(false);
		setVisible(true);
		pack();
	}

	public void createCursors() {
		int hotspots_side = 20;
		cursorLocked = new MouseCursor(FilePath.fileCursorLocked, hotspots_side);
		cursorUnlocked = new MouseCursor(FilePath.fileCursorUnlocked, hotspots_side);
		cursorDefault = new MouseCursor(FilePath.fileCursorDefault, 16);
	}

	public static void setState(GameState state) {
		Game.state = state;
	}

	public static Cursor getCursorLocked() {
		return cursorLocked.getCursor();
	}

	public static Cursor getCursorUnlocked() {
		return cursorUnlocked.getCursor();
	}

	public static Cursor getCursorDefault() {
		return cursorDefault.getCursor();
	}
	
	public void startGame() throws IOException {
		Thread t = new Thread(new Runnable() {	
			@Override
			public void run() {
				showMenuAtBeginning();
				GameBoard board = null;
				while (!state.equals(GameState.QUIT)) {
					if (state.equals(GameState.WAIT)) waitState();
					else if (state.equals(GameState.NEW)) board = newState();
					else if (state.equals(GameState.CONTINUE)) board = continueState(board);
					else if (state.equals(GameState.HIGHSCORE)) highScoreState();
					else if (state.equals(GameState.CREDITS)) creditsState();
					else if (state.equals(GameState.OVER)) overState(board);
					else if (state.equals(GameState.QUIT)) break;
				}
				dispose();
				System.exit(0);
			}
		});
		t.start();
	}
	
	public void waitState() {
		try {
			Thread.sleep(200);
		} catch (InterruptedException e) {
			GameUtils.exceptionOther(e.getMessage());
		}
	}
	
	public void highScoreState() {
		JTextField highScoreJText = highScorePanel.getTxtHighScore();
		highScoreJText.setText(Integer.toString(highScore.getHighScore()));
		remove(menuPanel.getPanel());
		repaint();
		add(highScorePanel.getPanel());
		repaint();
		pack();
		setState(GameState.WAIT);
	}
	
	public GameBoard newState() {
		remove(menuPanel.getPanel());
		repaint();
		GameBoard board = null;
		try {
			 board = new GameBoard();
		} catch (IOException e) {
			GameUtils.exceptionIO(e.getMessage());
		}
		add(board);
		pack();
		board.gameLoop();
		System.out.println(board);
		setState(GameState.WAIT);
		return board;
	}
	
	public GameBoard continueState(GameBoard board) {
		try {
			GameUtils.saveHighScore(highScore.getFileScore(), highScore.getEncodingSystem());
		} catch (IOException e) {
			GameUtils.exceptionIO(e.getMessage());
		} catch (SecurityException e) {
			GameUtils.exceptionSecurity(e.getMessage());
		}
		remove(board);
		repaint();
		try {
			 board = new GameBoard();
		} catch (IOException e) {
			GameUtils.exceptionIO(e.getMessage());
		}
		add(board);
		repaint();
		pack();
		board.gameLoop();
		setState(GameState.WAIT);
		return board;
	}
	
	public void creditsState() {
		remove(menuPanel.getPanel());
		repaint();
		add(creditsPanel.getPanel());
		repaint();
		pack();
		setState(GameState.WAIT);
	}
	
	public void overState(GameBoard board) {
		try {
			GameUtils.saveHighScore(highScore.getFileScore(), highScore.getEncodingSystem());
		} catch (IOException e) {
			GameUtils.exceptionIO(e.getMessage());
		} catch (SecurityException e) {
			GameUtils.exceptionSecurity(e.getMessage());
		}
		remove(board);
		repaint();
		add(menuPanel.getPanel());
		repaint();
		pack();
		setState(GameState.WAIT);
	}
	
	public void showMenuAtBeginning() {
		setState(GameState.WAIT);
		add(menuPanel.getPanel());
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		Object eSource = e.getSource();
		if(eSource.equals(menuPanel.getPlayJButton()))
			setState(GameState.NEW);
		
		else if(eSource.equals(menuPanel.getHighScoreJButton()))
			setState(GameState.HIGHSCORE);
		
		else if(eSource.equals(highScorePanel.getBackJButton0()) || e.getSource().equals(creditsPanel.getBackJButton1())) {
			remove(((JButton) e.getSource()).getParent());
			repaint();
			add(menuPanel.getPanel());
			pack();
			setState(GameState.WAIT);
		}
		
		else if(eSource.equals(menuPanel.getQuitJButton()))
			setState(GameState.QUIT);
		
		else if(eSource.equals(menuPanel.getCreditsJButton()))
			setState(GameState.CREDITS);
	}
	
}
