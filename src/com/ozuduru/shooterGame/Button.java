package com.ozuduru.shooterGame;

import javax.swing.ImageIcon;
import javax.swing.JButton;

public class Button {	
	private JButton button;
	
	public void initialize(String filePathButtonIcon, String filePathRoleOverIcon, String filePathPressedIcon) {
		button = createButton(new String[] {filePathButtonIcon,
				filePathRoleOverIcon,
				filePathPressedIcon});
	}
	
	public JButton getButton() {
		return button;
	}

	public void setButton(JButton button) {
		this.button = button;
	}
	
	private JButton createButton(String[] iconFiles) {
		ImageIcon[] icon = initializeImageIcon(iconFiles);

		JButton button = new JButton(icon[0]);
		button.setBorderPainted(false);
		button.setFocusable(true);
		button.setFocusPainted(false);
		button.setRolloverEnabled(true);
		button.setRolloverIcon(icon[1]);
		button.setPressedIcon(icon[2]);
		button.setContentAreaFilled(false);
		return button;
	}
	
	public ImageIcon[] initializeImageIcon(String[] iconFiles) {
		ImageIcon[] icon = new ImageIcon[iconFiles.length];
		ImageIcon buttonIcon = new ImageIcon(getClass().getResource(iconFiles[0]));
		icon[0] = buttonIcon;
		ImageIcon rollOverIcon = new ImageIcon(getClass().getResource(iconFiles[1]));
		icon[1] = rollOverIcon;
		ImageIcon pressedIcon = new ImageIcon(getClass().getResource(iconFiles[2]));
		icon[2] = pressedIcon;
		return icon;
	}
}
