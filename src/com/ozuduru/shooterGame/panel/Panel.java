package com.ozuduru.shooterGame.panel;
import java.io.IOException;

import javax.swing.JPanel;

public abstract class Panel {
	protected JPanel panel;
	
	public abstract JPanel initializePanel() throws IOException;
	
	public JPanel getPanel() {
		return panel;
	}
	public void setPanel(JPanel panel) {
		this.panel = panel;
	}
}
