package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import piece.PathTile;
import piece.Piece;

public class GamePanel extends JPanel implements Runnable {

	private static final long serialVersionUID = 1L;
	public static final int WIDTH = 800;
	public static final int HEIGHT = 800;
	public static final int FPS = 60;
	Thread gameThread;
	Board board = new Board();
	Klijent client;
	JLabel diceImage = new JLabel();
	int indexOfMovedPiece=-1; // indeks pomerenog pijuna koji se šalje ostalima
	int xOfMoved=-1;
	int yOfMoved=-1;
	boolean win = false;
	
// Figure
	public static ArrayList<Piece> pieces = new ArrayList<Piece>();
	public static ArrayList<Piece> simPieces = new ArrayList<Piece>();

// Putanja
	public static ArrayList<PathTile> redPath = new ArrayList<PathTile>();
	public static ArrayList<PathTile> bluePath = new ArrayList<PathTile>();
	public static ArrayList<PathTile> yellowPath = new ArrayList<PathTile>();
	public static ArrayList<PathTile> greenPath = new ArrayList<PathTile>();
// Boje
	public static final int RED = 0;
	public static final int BLUE = 1;
	public static final int YELLOW = 2;
	public static final int GREEN = 3;
// TODO probaj enumeraciju
	public int chosenColor = 0;
	private boolean myTurn = false;
	
	
	public GamePanel(Klijent client) {
		this.client = client;
		setPieces();
		createPath();
		setPreferredSize(new Dimension(WIDTH, HEIGHT));
		setBackground(new Color(211, 211, 211));
		gameThread = new Thread();
		gameThread.start();
	}
	public void setMyTurn(boolean myTurn) {
		this.myTurn = myTurn;
	}
	
	public boolean getMyTurn() {
		return myTurn;
	}
	@Override
	public void run() {
		double drawInterval = 1000000000 / FPS;
		double delta = 0;
		long lastTime = System.nanoTime();
		long currentTime;
		while (gameThread != null) {
			currentTime = System.nanoTime();
			delta += (currentTime - lastTime) / drawInterval;
			lastTime = currentTime;
			if (delta >= 1) {
				repaint();
				delta--;
			}
		}
	}

// Kada se ova metoda poziva?
	public void paintComponent(Graphics g) {
		try {
			super.paintComponent(g);
			Graphics2D g2 = (Graphics2D) g;
			board.draw(g2);
			for (Piece p : pieces) {
				p.drawPiece(g2);
			}
		} catch (Exception e) {}
		
	}

	public void createPath() {
		// kreira putanje za sve boje
		redPath.add(new PathTile(1, 8));
		redPath.add(new PathTile(2, 8));
		redPath.add(new PathTile(3, 8));
		redPath.add(new PathTile(4, 8));
		redPath.add(new PathTile(5, 8));
		redPath.add(new PathTile(6, 8));
		redPath.add(new PathTile(6, 9));
		redPath.add(new PathTile(6, 10));
		redPath.add(new PathTile(6, 11));
		redPath.add(new PathTile(6, 12));
		redPath.add(new PathTile(6, 13));
		redPath.add(new PathTile(6, 14));
		redPath.add(new PathTile(7, 14));
		redPath.add(new PathTile(8, 14));
		redPath.add(new PathTile(8, 13));
		redPath.add(new PathTile(8, 12));
		redPath.add(new PathTile(8, 11));
		redPath.add(new PathTile(8, 10));
		redPath.add(new PathTile(8, 9));
		redPath.add(new PathTile(8, 8));
		redPath.add(new PathTile(9, 8));
		redPath.add(new PathTile(10, 8));
		redPath.add(new PathTile(11, 8));
		redPath.add(new PathTile(12, 8));
		redPath.add(new PathTile(13, 8));
		redPath.add(new PathTile(14, 8));
		redPath.add(new PathTile(14, 7));
		redPath.add(new PathTile(14, 6));
		redPath.add(new PathTile(13, 6));
		redPath.add(new PathTile(12, 6));
		redPath.add(new PathTile(11, 6));
		redPath.add(new PathTile(10, 6));
		redPath.add(new PathTile(9, 6));
		redPath.add(new PathTile(8, 6));
		redPath.add(new PathTile(8, 5));
		redPath.add(new PathTile(8, 4));
		redPath.add(new PathTile(8, 3));
		redPath.add(new PathTile(8, 2));
		redPath.add(new PathTile(8, 1));
		redPath.add(new PathTile(8, 0));
		redPath.add(new PathTile(7, 0));
		redPath.add(new PathTile(6, 0));
		redPath.add(new PathTile(6, 1));
		redPath.add(new PathTile(6, 2));
		redPath.add(new PathTile(6, 3));
		redPath.add(new PathTile(6, 4));
		redPath.add(new PathTile(6, 5));
		redPath.add(new PathTile(6, 6));
		redPath.add(new PathTile(5, 6));
		redPath.add(new PathTile(4, 6));
		redPath.add(new PathTile(3, 6));
		redPath.add(new PathTile(2, 6));
		redPath.add(new PathTile(1, 6));
		redPath.add(new PathTile(0, 6));
		redPath.add(new PathTile(0, 7));
		redPath.add(new PathTile(1, 7));
		redPath.add(new PathTile(2, 7));
		redPath.add(new PathTile(3, 7));
		redPath.add(new PathTile(4, 7));
		redPath.add(new PathTile(5, 7));
		redPath.add(new PathTile(6, 7));

		bluePath.add(new PathTile(8, 13));
		bluePath.add(new PathTile(8, 12));
		bluePath.add(new PathTile(8, 11));
		bluePath.add(new PathTile(8, 10));
		bluePath.add(new PathTile(8, 9));
		bluePath.add(new PathTile(8, 8));
		bluePath.add(new PathTile(9, 8));
		bluePath.add(new PathTile(10, 8));
		bluePath.add(new PathTile(11, 8));
		bluePath.add(new PathTile(12, 8));
		bluePath.add(new PathTile(13, 8));
		bluePath.add(new PathTile(14, 8));
		bluePath.add(new PathTile(14, 7));
		bluePath.add(new PathTile(14, 6));
		bluePath.add(new PathTile(13, 6));
		bluePath.add(new PathTile(12, 6));
		bluePath.add(new PathTile(11, 6));
		bluePath.add(new PathTile(10, 6));
		bluePath.add(new PathTile(9, 6));
		bluePath.add(new PathTile(8, 6));
		bluePath.add(new PathTile(8, 5));
		bluePath.add(new PathTile(8, 4));
		bluePath.add(new PathTile(8, 3));
		bluePath.add(new PathTile(8, 2));
		bluePath.add(new PathTile(8, 1));
		bluePath.add(new PathTile(8, 0));
		bluePath.add(new PathTile(7, 0));
		bluePath.add(new PathTile(6, 0));
		bluePath.add(new PathTile(6, 1));
		bluePath.add(new PathTile(6, 2));
		bluePath.add(new PathTile(6, 3));
		bluePath.add(new PathTile(6, 4));
		bluePath.add(new PathTile(6, 5));
		bluePath.add(new PathTile(6, 6));
		bluePath.add(new PathTile(5, 6));
		bluePath.add(new PathTile(4, 6));
		bluePath.add(new PathTile(3, 6));
		bluePath.add(new PathTile(2, 6));
		bluePath.add(new PathTile(1, 6));
		bluePath.add(new PathTile(0, 6));
		bluePath.add(new PathTile(0, 7));
		bluePath.add(new PathTile(0, 8));
		bluePath.add(new PathTile(1, 8));
		bluePath.add(new PathTile(2, 8));
		bluePath.add(new PathTile(3, 8));
		bluePath.add(new PathTile(4, 8));
		bluePath.add(new PathTile(5, 8));
		bluePath.add(new PathTile(6, 8));
		bluePath.add(new PathTile(6, 9));
		bluePath.add(new PathTile(6, 10));
		bluePath.add(new PathTile(6, 11));
		bluePath.add(new PathTile(6, 12));
		bluePath.add(new PathTile(6, 13));
		bluePath.add(new PathTile(6, 14));
		bluePath.add(new PathTile(7, 14));
		bluePath.add(new PathTile(7, 13));
		bluePath.add(new PathTile(7, 12));
		bluePath.add(new PathTile(7, 11));
		bluePath.add(new PathTile(7, 10));
		bluePath.add(new PathTile(7, 9));
		bluePath.add(new PathTile(7, 8));

		yellowPath.add(new PathTile(13, 6));
		yellowPath.add(new PathTile(12, 6));
		yellowPath.add(new PathTile(11, 6));
		yellowPath.add(new PathTile(10, 6));
		yellowPath.add(new PathTile(9, 6));
		yellowPath.add(new PathTile(8, 6));
		yellowPath.add(new PathTile(8, 5));
		yellowPath.add(new PathTile(8, 4));
		yellowPath.add(new PathTile(8, 3));
		yellowPath.add(new PathTile(8, 2));
		yellowPath.add(new PathTile(8, 1));
		yellowPath.add(new PathTile(8, 0));
		yellowPath.add(new PathTile(7, 0));
		yellowPath.add(new PathTile(6, 0));
		yellowPath.add(new PathTile(6, 1));
		yellowPath.add(new PathTile(6, 2));
		yellowPath.add(new PathTile(6, 3));
		yellowPath.add(new PathTile(6, 4));
		yellowPath.add(new PathTile(6, 5));
		yellowPath.add(new PathTile(6, 6));
		yellowPath.add(new PathTile(5, 6));
		yellowPath.add(new PathTile(4, 6));
		yellowPath.add(new PathTile(3, 6));
		yellowPath.add(new PathTile(2, 6));
		yellowPath.add(new PathTile(1, 6));
		yellowPath.add(new PathTile(0, 6));
		yellowPath.add(new PathTile(0, 7));
		yellowPath.add(new PathTile(0, 8));
		yellowPath.add(new PathTile(1, 8));
		yellowPath.add(new PathTile(2, 8));
		yellowPath.add(new PathTile(3, 8));
		yellowPath.add(new PathTile(4, 8));
		yellowPath.add(new PathTile(5, 8));
		yellowPath.add(new PathTile(6, 8));
		yellowPath.add(new PathTile(6, 9));
		yellowPath.add(new PathTile(6, 10));
		yellowPath.add(new PathTile(6, 11));
		yellowPath.add(new PathTile(6, 12));
		yellowPath.add(new PathTile(6, 13));
		yellowPath.add(new PathTile(6, 14));
		yellowPath.add(new PathTile(7, 14));
		yellowPath.add(new PathTile(8, 14));
		yellowPath.add(new PathTile(8, 13));
		yellowPath.add(new PathTile(8, 12));
		yellowPath.add(new PathTile(8, 11));
		yellowPath.add(new PathTile(8, 10));
		yellowPath.add(new PathTile(8, 9));
		yellowPath.add(new PathTile(8, 8));
		yellowPath.add(new PathTile(9, 8));
		yellowPath.add(new PathTile(10, 8));
		yellowPath.add(new PathTile(11, 8));
		yellowPath.add(new PathTile(12, 8));
		yellowPath.add(new PathTile(13, 8));
		yellowPath.add(new PathTile(14, 8));
		yellowPath.add(new PathTile(14, 7));
		yellowPath.add(new PathTile(13, 7));
		yellowPath.add(new PathTile(12, 7));
		yellowPath.add(new PathTile(11, 7));
		yellowPath.add(new PathTile(10, 7));
		yellowPath.add(new PathTile(9, 7));
		yellowPath.add(new PathTile(8, 7));

		greenPath.add(new PathTile(6, 1));
		greenPath.add(new PathTile(6, 2));
		greenPath.add(new PathTile(6, 3));
		greenPath.add(new PathTile(6, 4));
		greenPath.add(new PathTile(6, 5));
		greenPath.add(new PathTile(6, 6));
		greenPath.add(new PathTile(5, 6));
		greenPath.add(new PathTile(4, 6));
		greenPath.add(new PathTile(3, 6));
		greenPath.add(new PathTile(2, 6));
		greenPath.add(new PathTile(1, 6));
		greenPath.add(new PathTile(0, 6));
		greenPath.add(new PathTile(0, 7));
		greenPath.add(new PathTile(0, 8));
		greenPath.add(new PathTile(1, 8));
		greenPath.add(new PathTile(2, 8));
		greenPath.add(new PathTile(3, 8));
		greenPath.add(new PathTile(4, 8));
		greenPath.add(new PathTile(5, 8));
		greenPath.add(new PathTile(6, 8));
		greenPath.add(new PathTile(6, 9));
		greenPath.add(new PathTile(6, 10));
		greenPath.add(new PathTile(6, 11));
		greenPath.add(new PathTile(6, 12));
		greenPath.add(new PathTile(6, 13));
		greenPath.add(new PathTile(6, 14));
		greenPath.add(new PathTile(7, 14));
		greenPath.add(new PathTile(8, 14));
		greenPath.add(new PathTile(8, 13));
		greenPath.add(new PathTile(8, 12));
		greenPath.add(new PathTile(8, 11));
		greenPath.add(new PathTile(8, 10));
		greenPath.add(new PathTile(8, 9));
		greenPath.add(new PathTile(8, 8));
		greenPath.add(new PathTile(9, 8));
		greenPath.add(new PathTile(10, 8));
		greenPath.add(new PathTile(11, 8));
		greenPath.add(new PathTile(12, 8));
		greenPath.add(new PathTile(13, 8));
		greenPath.add(new PathTile(14, 8));
		greenPath.add(new PathTile(14, 7));
		greenPath.add(new PathTile(14, 6));
		greenPath.add(new PathTile(13, 6));
		greenPath.add(new PathTile(12, 6));
		greenPath.add(new PathTile(11, 6));
		greenPath.add(new PathTile(10, 6));
		greenPath.add(new PathTile(9, 6));
		greenPath.add(new PathTile(8, 6));
		greenPath.add(new PathTile(8, 5));
		greenPath.add(new PathTile(8, 4));
		greenPath.add(new PathTile(8, 3));
		greenPath.add(new PathTile(8, 2));
		greenPath.add(new PathTile(8, 1));
		greenPath.add(new PathTile(8, 0));
		greenPath.add(new PathTile(7, 0));
		greenPath.add(new PathTile(7, 1));
		greenPath.add(new PathTile(7, 2));
		greenPath.add(new PathTile(7, 3));
		greenPath.add(new PathTile(7, 4));
		greenPath.add(new PathTile(7, 5));
		greenPath.add(new PathTile(7, 6));

	}

	public void setPieces() {
		// Crveni igrac
		pieces.add(new Piece(RED, 0, 10, 1, false));
		pieces.add(new Piece(RED, 1, 10, 3, false));
		pieces.add(new Piece(RED, 2, 12, 1, false));
		pieces.add(new Piece(RED, 3, 12, 3, false));
		// Plavi igrac
		pieces.add(new Piece(BLUE, 4, 11, 10, false));
		pieces.add(new Piece(BLUE, 5, 11, 12, false));
		pieces.add(new Piece(BLUE, 6, 13, 10, false));
		pieces.add(new Piece(BLUE, 7, 13, 12, false));
		// Zuti igrac
		pieces.add(new Piece(YELLOW, 8, 2, 11, false));
		pieces.add(new Piece(YELLOW, 9, 2, 13, false));
		pieces.add(new Piece(YELLOW, 10, 4, 11, false));
		pieces.add(new Piece(YELLOW, 11, 4, 13, false));
		// Zeleni igrac
		pieces.add(new Piece(GREEN, 12, 1, 2, false));
		pieces.add(new Piece(GREEN, 13, 1, 4, false));
		pieces.add(new Piece(GREEN, 14, 3, 2, false));
		pieces.add(new Piece(GREEN, 15, 3, 4, false));

	}

// vraca true ako figura moze da se pomeri i dalje, odnosno ima dovoljno
// preostalih polja do kraja
	public boolean checkProximityToEnd(int pieceIndex, int result) {
		int index = 0;
		int indexP = 0;
		// pozicija x i y te figure
		int x = pieces.get(pieceIndex).previousRow;
		int y = pieces.get(pieceIndex).previousCol;
		switch (chosenColor) {
		case RED:
			for (PathTile path : redPath) {
				if (x == path.getX() && y == path.getY()) {
					indexP = index + result;
					break;
				}
				index++;
			}
			break;
		case BLUE:
			for (PathTile path : bluePath) {
				if (x == path.getX() && y == path.getY()) {
					indexP = index + result;
					break;
				}
				index++;
			}
			break;
		case YELLOW:
			for (PathTile path : yellowPath) {
				if (x == path.getX() && y == path.getY()) {
					indexP = index + result;
					break;
				}
				index++;
			}
			break;
		case GREEN:
			for (PathTile path : greenPath) {
				if (x == path.getX() && y == path.getY()) {
					indexP = index + result;
					break;
				}
				index++;
			}
			break;
		default:
			JOptionPane.showMessageDialog(this, "Izabrana boja je neodgovarajuca!");
			return false;
		}

		return indexP < 61;
	}

// Pomocna metoda koja vraca true ako su sve figure na poslednjoj poziciji (u
// kucici)
	public boolean gameEnd() {
		int counter = 0;
		switch (chosenColor) {
		case RED:
			for (int i = 0; i < 4; i++) {
				if (pieces.get(i).previousRow == redPath.get(redPath.size() - 1).getX()
						&& pieces.get(i).previousCol == redPath.get(redPath.size() - 1).getY()) {
					counter++;
				}
			}
			break;
		case BLUE:
			for (int i = 4; i < 8; i++) {
				if (pieces.get(i).previousRow == bluePath.get(bluePath.size() - 1).getX()
						&& pieces.get(i).previousCol == bluePath.get(bluePath.size() - 1).getY()) {
					counter++;
				}
			}
			break;
		case YELLOW:
			for (int i = 8; i < 12; i++) {
				if (pieces.get(i).previousRow == yellowPath.get(yellowPath.size() - 1).getX()
						&& pieces.get(i).previousCol == yellowPath.get(yellowPath.size() - 1).getY()) {
					counter++;
				}
			}
			break;
		case GREEN:
			for (int i = 12; i < 16; i++) {
				if (pieces.get(i).previousRow == greenPath.get(greenPath.size() - 1).getX()
						&& pieces.get(i).previousCol == greenPath.get(greenPath.size() - 1).getY()) {
					counter++;
				}
			}
			break;
		default:
			JOptionPane.showMessageDialog(this, "Izabrana boja je neodgovarajuca!");
			return false;
		}

		return counter == 4;
	}

// u zavisnosti od boje, broji koliko aktivnih (na tabli) ima figura
	public int countActive(int color) {
		int counter = 0;
		switch (color) {
		case RED:
			for (int i = 0; i < 4; i++) {
				if (pieces.get(i).active) {
					counter++;
				}
			}
			break;
		case BLUE:
			for (int i = 4; i < 8; i++) {
				if (pieces.get(i).active) {
					counter++;
				}
			}
			break;
		case YELLOW:
			for (int i = 8; i < 12; i++) {
				if (pieces.get(i).active) {
					counter++;
				}
			}
			break;
		case GREEN:
			for (int i = 12; i < 16; i++) {
				if (pieces.get(i).active) {
					counter++;
				}
			}
			break;
		default:
			JOptionPane.showMessageDialog(this, "Izabrana boja je neodgovarajuca!");
			return -1;
		}
		return counter;
	}

// Pomocna funkcija koja implementira izlazak iz baze
	public void exit(int index) {
		switch (chosenColor) {
		case RED:
			pieces.remove(index);
			pieces.add(index, new Piece(RED, index, 8, 1, true));
			this.indexOfMovedPiece = index;
			this.xOfMoved = 1;
			this.yOfMoved = 8;
			break;
		case BLUE:
			pieces.remove(index);
			pieces.add(index, new Piece(BLUE, index, 13, 8, true));
			this.indexOfMovedPiece = index;
			this.xOfMoved = 8;
			this.yOfMoved = 13;
			break;
		case YELLOW:
			pieces.remove(index);
			pieces.add(index, new Piece(YELLOW, index, 6, 13, true));
			this.indexOfMovedPiece = index;
			this.xOfMoved = 13;
			this.yOfMoved = 6;
			break;
		case GREEN:
			pieces.remove(index);
			pieces.add(index, new Piece(GREEN, index, 1, 6, true));
			this.indexOfMovedPiece = index;
			this.xOfMoved = 6;
			this.yOfMoved = 1;
			break;
		default:
			JOptionPane.showMessageDialog(this, "Izabrana boja je neodgovarajuca!");
			return;
		}
		repaint();
	}

// Pomocna funkcija koja implementira kretanje figure na osnovu dobijene
// vrednosti prilikom bacanja kocke
	public void movePiece(int pieceIndex, int result) {
		if (!checkPossibleMoves(result)) {
			return;
		}
		int index = 0;// ovo je samo brojac u for-each petlji
		int indexP = 0;
		int x = pieces.get(pieceIndex).previousRow;
		int y = pieces.get(pieceIndex).previousCol;

		switch (chosenColor) {
		case RED:
			for (PathTile path : redPath) {
				if (x == path.getX() && y == path.getY()) {
					indexP = index + result;
					break;
				}
				index++;
			}
			pieces.remove(pieceIndex);
			pieces.add(pieceIndex,new Piece(RED, pieceIndex, redPath.get(indexP).getY(), redPath.get(indexP).getX(), true));
			this.indexOfMovedPiece = pieceIndex;
			this.xOfMoved = redPath.get(indexP).getX();
			this.yOfMoved = redPath.get(indexP).getY();
			break;
		case BLUE:
			for (PathTile path : bluePath) {
				if (x == path.getX() && y == path.getY()) {
					indexP = index + result;
					break;
				}
				index++;
			}
			pieces.remove(pieceIndex);
			pieces.add(pieceIndex, new Piece(BLUE, pieceIndex, bluePath.get(indexP).getY(), bluePath.get(indexP).getX(), true));
			this.indexOfMovedPiece = pieceIndex;
			this.xOfMoved = bluePath.get(indexP).getX();
			this.yOfMoved = bluePath.get(indexP).getY();
			break;
		case YELLOW:
			for (PathTile path : yellowPath) {
				if (x == path.getX() && y == path.getY()) {
					indexP = index + result;
					break;
				}
				index++;
			}
			pieces.remove(pieceIndex);
			pieces.add(pieceIndex,new Piece(YELLOW, pieceIndex, yellowPath.get(indexP).getY(), yellowPath.get(indexP).getX(), true));
			this.indexOfMovedPiece = pieceIndex;
			this.xOfMoved = yellowPath.get(indexP).getX();
			this.yOfMoved = yellowPath.get(indexP).getY();
			break;
		case GREEN:
			for (PathTile path : greenPath) {
				if (x == path.getX() && y == path.getY()) {
					indexP = index + result;
					break;
				}
				index++;
			}
			pieces.remove(pieceIndex);
			pieces.add(pieceIndex,new Piece(GREEN, pieceIndex, greenPath.get(indexP).getY(), greenPath.get(indexP).getX(), true));
			this.indexOfMovedPiece = pieceIndex;
			this.xOfMoved = greenPath.get(indexP).getX();
			this.yOfMoved = greenPath.get(indexP).getY();
			break;
		default:
			JOptionPane.showMessageDialog(this, "Izabrana boja je neodgovarajuca!");
			return;
		}

	}

	public void moveOpponentsPiece(int pieceIndex, int x ,int y, int color) {
		pieces.remove(pieceIndex);
		pieces.add(pieceIndex,new Piece(color, pieceIndex, y, x, true));	
	}

	
	public void diceRolledProcess(int result) {
		if (gameEnd()) {
			JOptionPane.showMessageDialog(this, "Igra je zavrsena, sve figure su u kucici!");
			win = true;
			return;
		}
		// ako je active=true onda je figura na tabli, odnosno izasla je
		int rezultat = result;
		switch (chosenColor) {
		case RED:
			for (int i = 0; i < 4; i++) {
				if (pieces.get(i).active) {
					// pomeranje figura po tabli
					if (rezultat == 6 && countActive(RED) != 4) {
						int izbor = JOptionPane.showConfirmDialog(this, "Da li zelite da izvucete figuru iz baze?");
						if (izbor == JOptionPane.YES_OPTION) {
							exit(countActive(RED));
							break;
						}
					}
					if (countActive(RED) > 1) {
						chooseFigureToMove(rezultat);
						break;
					}
					movePiece(i, rezultat);
					break;
				} else {
					// izvlacenje figura iz baze
					if (rezultat == 6) {
						exit(i);
						break;
					}
				}
			}
			break;
		case BLUE:
			for (int i = 4; i < 8; i++) {
				if (pieces.get(i).active) {
					// pomeranje figura po tabli
					if (rezultat == 6 && countActive(BLUE) != 4) {
						int izbor = JOptionPane.showConfirmDialog(this, "Da li zelite da izvucete figuru iz baze?");
						if (izbor == JOptionPane.YES_OPTION) {
							exit(countActive(BLUE) + 4);
							break;
						}
					}
					if (countActive(BLUE) > 1) {
						chooseFigureToMove(rezultat);
						break;
					}
					movePiece(i, rezultat);
					break;
				} else {
					// izvlacenje figura iz baze
					if (rezultat == 6) {
						exit(i);
						break;
					}
				}
			}
			break;
		case YELLOW:
			for (int i = 8; i < 12; i++) {
				if (pieces.get(i).active) {
					// pomeranje figura po tabli
					if (rezultat == 6 && countActive(YELLOW) != 4) {
						int izbor = JOptionPane.showConfirmDialog(this, "Da li zelite da izvucete figuru iz baze?");
						if (izbor == JOptionPane.YES_OPTION) {
							exit(countActive(YELLOW) + 8);
							break;
						}
					}
					if (countActive(YELLOW) > 1) {
						chooseFigureToMove(rezultat);
						break;
					}
					movePiece(i, rezultat);
					break;
				} else {
					// izvlacenje figura iz baze
					if (rezultat == 6) {
						exit(i);
						break;
					}
				}
			}
			break;
		case GREEN:
			for (int i = 12; i < 16; i++) {
				if (pieces.get(i).active) {
					// pomeranje figura po tabli
					if (rezultat == 6 && countActive(GREEN) != 4) {
						int izbor = JOptionPane.showConfirmDialog(this, "Da li zelite da izvucete figuru iz baze?");
						if (izbor == JOptionPane.YES_OPTION) {
							exit(countActive(GREEN) + 12);
							break;
						}
					}
					if (countActive(GREEN) > 1) {
						chooseFigureToMove(rezultat);
						break;
					}
					movePiece(i, rezultat);
					break;
				} else {
					// izvlacenje figura iz baze
					if (rezultat == 6) {
						exit(i);
						break;
					}
				}
			}
			break;
		default:
			JOptionPane.showMessageDialog(this, "Izabrana boja je neodgovarajuca!");
			return;
		}
	}

	public void diceRolledMe(int result) {
		String imageName = "dice-img\\dice" + result + ".jpg";
		BufferedImage img;
		try {
			img = ImageIO.read(new File(imageName));
			ImageIcon icon = new ImageIcon(img);
			diceImage.setIcon(icon);
			diceImage.setVisible(true);
			diceImage.setLocation(350, 350);
			diceImage.setSize(50, 50);
			add(diceImage);
		} catch (IOException e1) {
			System.out.println("Greska");
		}
		diceRolledProcess(result);
	}

	public void diceRolledOpponents(int result) {
		String imageName = "dice-img\\dice" + result + ".jpg";
		BufferedImage img;
		try {
			img = ImageIO.read(new File(imageName));
			ImageIcon icon = new ImageIcon(img);
			diceImage.setIcon(icon);
			diceImage.setVisible(true);
			diceImage.setLocation(350, 350);
			diceImage.setSize(50, 50);
			add(diceImage);
		} catch (IOException e1) {
			System.out.println("Greska");
		}
	}

	// Pomocna metoda za izbor figure za pomeranje
	public void chooseFigureToMove(int randomBroj) {
		if (!checkPossibleMoves(randomBroj)) {
			return;
		}
		String izborS = JOptionPane.showInputDialog(this, "Unesite broj figure koju zelite da pomerite (1-4):");
		int izbor;
		if (izborS != null && izborS.matches("[1234]+") && izborS.length() == 1) {
			izbor = Integer.parseInt(izborS);
		} else {
			JOptionPane.showMessageDialog(this, "Pogresan unos, probajte opet: ");
			chooseFigureToMove(randomBroj);
			return;
		}
		switch (chosenColor) {
		case RED:
			if (izbor > countActive(RED)) {
				JOptionPane.showMessageDialog(this, "Figura koju pomerate mora da bude van baze!");
				chooseFigureToMove(randomBroj);
				return;
			}
			izbor--;
			if (!checkProximityToEnd(izbor, randomBroj)) {
				JOptionPane.showMessageDialog(this,
						"Izabrana figura nema dovoljno polja do kraja, izaberite drugu figuru.");
				if (!checkPossibleMoves(randomBroj)) {
					return;
				}
				chooseFigureToMove(randomBroj);
				return;
			}
			movePiece(izbor, randomBroj);
			break;
		case BLUE:
			if (izbor > countActive(BLUE)) {
				JOptionPane.showMessageDialog(this, "Figura koju pomerate mora da bude van baze!");
				chooseFigureToMove(randomBroj);
				return;
			}
			izbor--;
			if (!checkProximityToEnd(izbor + 4, randomBroj)) {
				JOptionPane.showMessageDialog(this,
						"Izabrana figura nema dovoljno polja do kraja, izaberite drugu figuru.");
				if (!checkPossibleMoves(randomBroj)) {
					return;
				}
				chooseFigureToMove(randomBroj);
				return;
			}
			movePiece(izbor + 4, randomBroj);
			break;
		case YELLOW:
			if (izbor > countActive(YELLOW)) {
				JOptionPane.showMessageDialog(this, "Figura koju pomerate mora da bude van baze!");
				chooseFigureToMove(randomBroj);
				return;
			}
			izbor--;
			if (!checkProximityToEnd(izbor + 8, randomBroj)) {
				JOptionPane.showMessageDialog(this,
						"Izabrana figura nema dovoljno polja do kraja, izaberite drugu figuru.");
				if (!checkPossibleMoves(randomBroj)) {
					return;
				}
				chooseFigureToMove(randomBroj);
				return;
			}
			movePiece(izbor + 8, randomBroj);
			break;
		case GREEN:
			if (izbor > countActive(GREEN)) {
				JOptionPane.showMessageDialog(this, "Figura koju pomerate mora da bude van baze!");
				chooseFigureToMove(randomBroj);
				return;
			}
			izbor--;
			if (!checkProximityToEnd(izbor + 12, randomBroj)) {
				JOptionPane.showMessageDialog(this,
						"Izabrana figura nema dovoljno polja do kraja, izaberite drugu figuru.");
				if (!checkPossibleMoves(randomBroj)) {
					return;
				}
				chooseFigureToMove(randomBroj);
				return;
			}
			movePiece(izbor + 12, randomBroj);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Izabrana boja nepravilna!");
			return;
		}

	}

// Pomocna metoda koja proverava da li postoji moguc potez, npr ako su 2 u
// kucici a 2 na cilju, odnosno nijedna figura ne moze da se pomeri, onda ide
// sledeci potez, vraca false ako nema mogucih poteza,true ako ima
	public boolean checkPossibleMoves(int randomBroj) {
		int counter = 0;
		switch (chosenColor) {
		case RED:
			for (int i = 0; i < 4; i++) {
				if (pieces.get(i).active && !checkProximityToEnd(i, randomBroj)) {
					counter++;
				}
			}
			if (counter == countActive(RED)) {
				JOptionPane.showMessageDialog(this, "Nemoguce, sledeci igrac igra.");
				return false;
			}
			break;
		case BLUE:
			for (int i = 4; i < 8; i++) {
				if (pieces.get(i).active && !checkProximityToEnd(i, randomBroj)) {
					counter++;
				}
			}
			if (counter == countActive(BLUE)) {
				JOptionPane.showMessageDialog(this, "Nemoguce, sledeci igrac igra.");
				return false;
			}
			break;
		case YELLOW:
			for (int i = 8; i < 12; i++) {
				if (pieces.get(i).active && !checkProximityToEnd(i, randomBroj)) {
					counter++;
				}
			}
			if (counter == countActive(YELLOW)) {
				JOptionPane.showMessageDialog(this, "Nemoguce, sledeci igrac igra.");
				return false;
			}
			break;
		case GREEN:
			for (int i = 12; i < 16; i++) {
				if (pieces.get(i).active && !checkProximityToEnd(i, randomBroj)) {
					counter++;
				}
			}
			if (counter == countActive(GREEN)) {
				JOptionPane.showMessageDialog(this, "Nemoguce, sledeci igrac igra.");
				return false;
			}
			break;
		default:
			JOptionPane.showMessageDialog(this, "Izbor boje nepravilan!");
			return false;
		}
		return true;
	}
	
	public void setColor(int color) {
		chosenColor = color;
	}
	
	public int getColor() {
		return chosenColor;
	}
	
	public int getIndexOfMovedPiece() {
		return indexOfMovedPiece;
	}
	
	public int getXOfMovedPiece() {
		return xOfMoved;
	}
	
	public int getYOfMovedPiece() {
		return yOfMoved;
	}
	
	public boolean isVictory() {
		return win;
	}
	
}