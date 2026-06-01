package cascade;


public class Tile {

    private int owner; // which tile is in play
    private boolean[] arrows; // what directions the tile presents 
	private int value; //the value of the tile

	/**
     * - Sets the owner of the tile to 0
     * - Gives the tile a value at random from 0-9
     * - sets arrows in a array from 0-4
     * - loops through the arrows index and decides at random if a arrow will go 
     *   into a location or not
     */
    public Tile() {
        this.owner = 0;
        this.value = (int)(Math.random()*10);
        this.arrows = new boolean[4];
        for (int i = 0; i < 4; i++) {
        	this.arrows[i] = Math.random() < 0.5;
        			
        }
    }
    
    public int getValue() {return value;}
    /**
     * gets the owner from the controller
     */
    public int getOwner() { return owner;}
    /**
     * sets the owner so the controller can grab it
     */
    public void setOwner(int newOwner) {this.owner = newOwner;}
    /**
     * up arrow [0]
     */
    public boolean hasUp() {return arrows[0];}
    /**
     * right arrow [1]
     */
    public boolean hasRight() {return arrows[1]; }
    /**
     * down arrow [2]
     */
    public boolean hasDown() {return arrows[2]; }
    /**
     * down arrow [3]
     */
    public boolean hasLeft() {return arrows[3];}
    
   

    public void rotateClockwise() {

		boolean last = arrows[3];
		for (int i =3 ; i > 0; i--) {
			arrows[i] = arrows[i-1];		
		}
		arrows[0] = last;
	}
    public void rotateCounterClockwise() {
    	rotateClockwise();
        rotateClockwise();
        rotateClockwise(); }
}