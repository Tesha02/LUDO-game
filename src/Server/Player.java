package Server;

import java.io.PrintStream;


public class Player {
	private String name;
	public int color;
    private PrintStream out;
    private boolean active = true; // false ako je izasao iz igre, true sve dok ne izadje
    private boolean turn = false;

    public Player(String name, PrintStream out) {
        this.name = name;
        this.out = out;
    }

    public String getName() {
        return name;
    }
    
    public void setActive(boolean active) {
    	this.active = active;
    }
    
    public boolean getActive() {
    	return active;
    }
    
    public void setTurn(boolean turn) {
    	this.turn = turn;
    }
    
    public boolean getTurn() {
    	return turn;
    }
    
    public void setColor(int colorId) {
    	this.color = colorId;
    }
    
    public int getColor() {
    	return color;
    }
    

    public void sendMessage(String message) {
        out.println(message);
    }
}
