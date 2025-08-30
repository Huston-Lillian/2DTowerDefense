package objects;

import java.awt.image.BufferedImage;

// Stores imgs & booleans - can you walk on this tile? can you
// build on this tile? 
// one for each type of tile

public class Tile {

	private BufferedImage sprite;
	private int id;
	private String name;
	
	public Tile(BufferedImage sprite, int id, String name) {
		this.sprite = sprite;
		this.id = id;
		this.name = name;
	}
	
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public BufferedImage getSprite() {
		return sprite;
	}
}
