package main;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;

public class Board {
	final int MAX_COL = 15;
	final int MAX_ROW = 15;
	public static final int SQUARE_SIZE = 50;
	public static final int HALF_SQUARE_SIZE = SQUARE_SIZE / 2;

	public void draw(Graphics2D g2) {
		g2.setColor(Color.white);
		for (int i = 0; i < MAX_ROW; i++)
			for (int j = 0; j < MAX_COL; j++) {
				if (((j == 6 || j == 7 || j == 8) || (i == 6 || i == 7 || i == 8))) {
					if (!(i == 7 && j == 7)) {
						g2.fillRect(j * SQUARE_SIZE, i * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
						g2.setColor(Color.BLACK);
						g2.setStroke(new BasicStroke(2));
						g2.drawRect(j * SQUARE_SIZE, i * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
						g2.setColor(Color.white);
					}
				}
				if (((i == 2 && j == 1) || (i == 2 && j == 3) || (i == 4 && j == 1) || (i == 4 && j == 3))
						|| ((i == 6 && j == 1) || (i == 7 && (j > 0 && j < 7)))) {
					g2.setColor(new Color(0, 255, 0));
					g2.fillRect(j * SQUARE_SIZE, i * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
					g2.setColor(Color.BLACK);
					g2.setStroke(new BasicStroke(2));
					g2.drawRect(j * SQUARE_SIZE, i * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
					g2.setColor(Color.white);
				}
				if (((i == 1 && j == 10) || (i == 1 && j == 12) || (i == 3 && j == 10) || (i == 3 && j == 12))
						|| ((i == 1 && j == 8) || (j == 7 && (i > 0 && i < 7)))) {
					g2.setColor(new Color(255, 0, 0));
					g2.fillRect(j * SQUARE_SIZE, i * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
					g2.setColor(Color.BLACK);
					g2.setStroke(new BasicStroke(2));
					g2.drawRect(j * SQUARE_SIZE, i * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
					g2.setColor(Color.white);
				}
				if (((i == 11 && j == 2) || (i == 11 && j == 4) || (i == 13 && j == 2) || (i == 13 && j == 4))
						|| ((i == 13 && j == 6) || (j == 7 && (i > 7 && i < 14)))) {
					g2.setColor(new Color(255, 255, 0));
					g2.fillRect(j * SQUARE_SIZE, i * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
					g2.setColor(Color.BLACK);
					g2.setStroke(new BasicStroke(2));
					g2.drawRect(j * SQUARE_SIZE, i * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
					g2.setColor(Color.white);
				}
				if (((i == 10 && j == 11) || (i == 10 && j == 13) || (i == 12 && j == 11) || (i == 12 && j == 13))
						|| ((i == 8 && j == 13) || (i == 7 && (j > 7 && j < 14)))) {
					g2.setColor(new Color(0, 0, 255));
					g2.fillRect(j * SQUARE_SIZE, i * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
					g2.setColor(Color.BLACK);
					g2.setStroke(new BasicStroke(2));
					g2.drawRect(j * SQUARE_SIZE, i * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
					g2.setColor(Color.white);
				}
			}
	}

}