package piece;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.Board;
import main.GamePanel;

public class Piece {
	public BufferedImage figuraSlika;
	public int x, y;
	public int col, row, previousCol, previousRow;
	public int color;
	public boolean active;
	public int index;
	public Piece(int color,int index, int col, int row, boolean active) {
		this.color = color;
		this.col = col;
		this.row = row;
		this.active = active;
		this.index=index;
		x= getX(row);
		y = getY(col);
		previousRow = row;
		previousCol = col;
		switch(color) {
		case GamePanel.RED:
			switch(index) {
			case 0:	figuraSlika=getImage("/piece/pieceRed1");break;
			case 1:	figuraSlika=getImage("/piece/pieceRed2");break;
			case 2:	figuraSlika=getImage("/piece/pieceRed3");break;
			case 3:	figuraSlika=getImage("/piece/pieceRed4");break;
			}
			break;
		case GamePanel.BLUE:
			switch(index) {
			case 4:	figuraSlika=getImage("/piece/pieceBlue1");break;
			case 5:	figuraSlika=getImage("/piece/pieceBlue2");break;
			case 6:	figuraSlika=getImage("/piece/pieceBlue3");break;
			case 7:	figuraSlika=getImage("/piece/pieceBlue4");break;
			}
			break;
		case GamePanel.YELLOW:
			switch(index) {
			case 8:	figuraSlika=getImage("/piece/pieceYellow1");break;
			case 9:	figuraSlika=getImage("/piece/pieceYellow2");break;
			case 10:	figuraSlika=getImage("/piece/pieceYellow3");break;
			case 11:	figuraSlika=getImage("/piece/pieceYellow4");break;
			}
			break;
		case GamePanel.GREEN:
			switch(index) {
			case 12:	figuraSlika=getImage("/piece/pieceGreen1");break;
			case 13:	figuraSlika=getImage("/piece/pieceGreen2");break;
			case 14:	figuraSlika=getImage("/piece/pieceGreen3");break;
			case 15:	figuraSlika=getImage("/piece/pieceGreen4");break;
			}
			break;
		}
	}
	
	
	public int getX(int row) {
		return row*Board.SQUARE_SIZE;
	}
	public int getY(int col) {
		return col*Board.SQUARE_SIZE;
	}
	
	public BufferedImage getImage(String Path) {
		BufferedImage image = null;
		try {
			image = ImageIO.read(getClass().getResourceAsStream(Path + ".png"));
		} catch (IOException e) {
			System.out.println("Greska - getImage metoda u klasi Piece");
		}
		return image;
	}
	
	public void drawPiece(Graphics2D g2) {
		g2.drawImage(figuraSlika, y, x, Board.SQUARE_SIZE, Board.SQUARE_SIZE, null);
	}
}
