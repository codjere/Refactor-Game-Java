/*********************************************************************************
*File: GameBoard.java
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
 * Code Smell 6	: Temporary Field (cannon) (done)
 * Code Smell 10: Message Chain (g.drawImage) (done)
 * Code Smell 12: Duplicate Code (Toolkit.getDefaultToolkit().getImage(getClass().getResource(filePath))) (done)
 * Code Smell 13: DeadCode (kode AudioClip tidak bisa dipakai lagi, udah outdated)
 */
package com.ozuduru.shooterGame;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;

import com.ozuduru.shooterGame.Game.GameState;

public class GameBoard extends JPanel {
	protected static boolean isGameOver = false;
	int score;
	private boolean isStopped;
	
	private EnemyGenerator generator;
	private JLabel lblScore;
	private JPanel headerPanel;
	private JButton restartButton, stopButton;
	private Timer mainTimer;
	private JCheckBox effectOn;
	private Font defaultFont;
	
	public GameBoard() throws IOException {
		isStopped = false;
		generator = new EnemyGenerator();
		isGameOver = false;
		score = 0;
		defaultFont = new Font(Font.SERIF, Font.BOLD, 24);
		setEffectOn(defaultFont);
		
		setPositionSize();
		
		setLayout(null);
		setCursor(Game.getCursorUnlocked());
		setHeader();
		setCannon();
	}
	
	public void setPositionSize() {
		Size sizeMainWindow = Game.sizeMainWindow;
		setBounds(0, 0, sizeMainWindow.getWidth(), sizeMainWindow.getHeight());
	}
	
	private void setEffectOn(Font defaultFont) {
		effectOn = new JCheckBox("Sound Effects    ", true);
		setTransparentBackground(effectOn);
		effectOn.setFont(defaultFont);
		effectOn.setFocusable(false);
	}
	
	public void setTransparentBackground(JCheckBox effectOn) {
		effectOn.setBackground(new Color(0, 0, 0, 0));
	}
	
	private void setHeader() {
		Size sizeMainWindow = Game.sizeMainWindow;
		JLabel scoreMsg = new JLabel("Your Score: ");
		scoreMsg.setForeground(Color.BLACK);
		scoreMsg.setFont(defaultFont);
		
		lblScore = new JLabel(Integer.toString(score));
		lblScore.setForeground(Color.BLACK);
		lblScore.setFont(defaultFont);
		
		headerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		headerPanel.setBounds(0, 0, sizeMainWindow.getWidth(), 50);
		headerPanel.setOpaque(true);
		headerPanel.setBackground(new Color(0, 0, 0, 0));
		
		headerPanel.add(effectOn);
		headerPanel.add(scoreMsg);
		headerPanel.add(lblScore);
		
		addRestartStopButtons();
	}
	
	public void addRestartStopButtons() {
		BufferedImage[] buttonIcons = null;
		try {
			buttonIcons = SpriteSheetLoader.createSprites(new SpriteSheetInfo(FilePath.innerButton, 2, 3));
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		ImageIcon[] icons = new ImageIcon[buttonIcons.length];
		for(int i = 0; i < buttonIcons.length; ++i)
			icons[i] = new ImageIcon(buttonIcons[i]);

		restartButton = createButtons(icons[0], icons[1], icons[2]);
		stopButton = createButtons(icons[3], icons[4], icons[5]);
		
		headerPanel.add(restartButton);
		headerPanel.add(stopButton);

		add(headerPanel);
		headerPanel.setVisible(true);
	}
	
	private JButton createButtons(Icon buttonIcon, Icon rollOverIcon, Icon pressedIcon) {
		JButton button = new JButton(buttonIcon);
		button.setPreferredSize(new Dimension(buttonIcon.getIconWidth(), buttonIcon.getIconHeight()));
		button.setBorderPainted(false);
		button.setFocusable(true);
		button.setFocusPainted(false);
		button.setRolloverEnabled(true);
		button.setRolloverIcon(rollOverIcon);
		button.setPressedIcon(pressedIcon);
		button.setContentAreaFilled(false);
		button.addActionListener(new InnerButtonListener());
		return button;
	}
	
	private void setCannon() {
		Cannon cannon = new Cannon();
		add(cannon);
		
		addMouseMotionListener(new MouseMotionListener() {		
			@Override
			public void mouseMoved(MouseEvent e) {
				cannon.rotate(e.getX(), e.getY(), false);
			}		
			@Override
			public void mouseDragged(MouseEvent arg0) {
			}
		});
	
		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Cannon.setFire(true);
			}
			@Override
			public void mousePressed(MouseEvent e) {
				Cannon.setFire(true);
			}
			@Override
			public void mouseReleased(MouseEvent e) {
				Cannon.setFire(false);
			}		
		});
	}
	
	public Thread generator() {
		int quantity = 4;
		generateAliens(quantity);
		
		return new Thread(new Runnable() {	
			@Override
			public void run() {
				int s = 1000;
				while (!isGameOver && !isStopped) {
					try {
						Thread.sleep(s);
					} catch (InterruptedException e) {
						JOptionPane.showMessageDialog(null,
								"We are sorry about that!\nError: " + e.getMessage(),
								"Opps!! Something went wrong!", JOptionPane.ERROR_MESSAGE);
					}
					if (isStopped)
						return;
					if (!isGameOver)
						add(generator.randomlyGenerateNewEnemy());
					if (s > Game.REFRESH_TIME + 50)
						s -= 4;
					else
						s = Game.REFRESH_TIME + 50;
				}
			}
		});
	}
	
	public void generateAliens(int quantity) {
		for(int i = 0; i < quantity; ++i)
			add(generator.randomlyGenerateNewEnemy());
	}
	
	public void gameLoop() {
		generator().start();
		mainTimer = new Timer(Game.REFRESH_TIME, new ActionListener() {	
			@Override
			public void actionPerformed(ActionEvent arg0) {
				repaint();
				if(isGameOver) {
					gameOver();
					return;
				}
				for(Component e : getComponents()) {
					if(e instanceof Creature){
						Creature i = (Creature) e;
						if(!i.isAlive()) {
							score += i.getScorePoint();
							lblScore.setText(Integer.toString(score));
							remove(e);
						}
					}
				}
			}
		});
		mainTimer.start();
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		ImageObject imageObject = new ImageObject(FilePath.backGround);
		imageObject.paintGraphicsImage(g, 0, 0);
	}
	
	public void gameOver() {
		mainTimer.stop();
		for(Component c : getComponents()) {
			if(c instanceof Creature)
				((Creature) c).getAnimationTimer().stop();
			remove(c);
		}
		
		int selectedOption = JOptionPane.showConfirmDialog(this,
				("Your Score: " + score + "\nDo you want to play a new Game?"),
				"GAME OVER", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
		HighScore highScore = Game.getHighScore();
		highScore.setHighScore(score);
		
		switch (selectedOption) {
		case JOptionPane.YES_OPTION:
			Game.setState(GameState.CONTINUE);
			break;

		case JOptionPane.NO_OPTION:
			Game.setState(GameState.OVER);
			break;
		}
	}
	
	public class InnerButtonListener implements ActionListener {
		public void gameStop() {
			isStopped = true;
			mainTimer.stop();
			for (Component c : getComponents()) {
				if (c instanceof Creature)
					((Creature) c).getAnimationTimer().stop();
				remove(c);
			}
		}
		
		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource() == restartButton) {
				gameStop();
				Game.setState(GameState.CONTINUE);
			}
			else if(e.getSource() == stopButton) {
				gameStop();
				Game.setState(GameState.OVER);
			}
		}
	}
}
