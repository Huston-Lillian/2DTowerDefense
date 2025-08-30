package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.JPanel;

import inputs.KeyboardListener;
import inputs.MyMouseListener;

public class GameScreen extends JPanel{

	private Game game;
	private Dimension size;
	
	private MyMouseListener myMouseListener;
	private KeyboardListener keyboardListener;
	
	public GameScreen(Game game) {
		this.game = game;
		
		setPanelSize();		
	}
	
	public void initInputs() {
		myMouseListener = new MyMouseListener(game);
		keyboardListener = new KeyboardListener();
		
		addMouseListener(myMouseListener);
		addMouseMotionListener(myMouseListener);
		addKeyListener(keyboardListener);
		
		requestFocus();
	}
	
	
	private void setPanelSize() {
		size = new Dimension(640, 740); // 20 by 20 grid for sprites 32 by 32 
		setMinimumSize(size);
		setPreferredSize(size);
		setMaximumSize(size);	
	}



	public void paintComponent(Graphics g) {
		// Call superclass to do graphic drawing aspects that we don't mess with
		super.paintComponent(g);
		
		//g.drawImage(sprites.get(8),  0,  0,  null); // Draw specific subimage from arraylist
		//g.drawImage(img.getSubimage(32 * 9,  32,  32,  32), 0,  0, null); // Grabbing a subimage from a larger image
		game.getRender().render(g);
	}
	
	
	

}
