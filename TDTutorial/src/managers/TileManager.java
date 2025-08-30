package managers;

import java.awt.image.BufferedImage;
import java.util.ArrayList;

import helps.LoadSave;
import objects.Tile;

public class TileManager {

	public Tile GRASS, WATER, ROAD;
	public BufferedImage atlas;
	public ArrayList<Tile> tiles = new ArrayList<>();
	
	public TileManager() {
		
		loadAtlas();
		createTiles();
	}

	private void createTiles() {

		int id = 0;
		// Will pull the grass tile using subimage from the larger
		// atlas image. The grass tile is located at index 8 on 
		// the x axis and index 1 on the y axis. 
		tiles.add(GRASS =  new Tile(getSprite(8, 1), id++, "Grass")); 
		
		tiles.add(WATER =  new Tile(getSprite(0, 6), id++, "Water")); 
		
		tiles.add(ROAD =  new Tile(getSprite(9, 0), id++, "Road")); 
	}

	private void loadAtlas() {
		atlas = LoadSave.getSpriteAtlas();
	}
	
	public Tile getTile(int id) {
		return tiles.get(id);
	}
	
	// sprite id is based on order listed in createTiles method
	public BufferedImage getSprite(int id) {
		return tiles.get(id).getSprite();
	}
	
	// Coordinates will be x32
	private BufferedImage getSprite(int xCord, int yCord) {
		return atlas.getSubimage(xCord * 32, yCord * 32, 32, 32);
	}
	
}
