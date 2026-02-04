package Server;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Game {
	private static int gameCounter = 0;
	private int id;
	private List<Player> players = new ArrayList<>();
	private List<Integer> colors = Arrays.asList(0, 1, 2, 3);
	private static final int MAX_PLAYERS_PER_GAME = 4;
	private int turn = 0; // redoled igraca
	private int playersReady = 0;

	public Game() {
		this.id = ++gameCounter;
		Collections.shuffle(colors);
	}

	public int getId() {
		return id;
	}

	public int getIndexOfPlayer(String nameOfPlayer) {
		int indexCurrent = 0;
		for (Player player : players) {
			if (player.getName().equals(nameOfPlayer)) {
				return indexCurrent;
			}
			indexCurrent++;
		}
		return -1;
	}

	public void nextPlayerTurn(String nameOfPrevious) {
		int indexOfPrevious = getIndexOfPlayer(nameOfPrevious);
		int colorOfPrevious = players.get(indexOfPrevious).getColor();
		players.get(indexOfPrevious).setTurn(false);
		for (Player player : players) {
			if (colorOfPrevious - 3 == player.getColor()) {
				if (player.getActive()) {
					if (countActive() == 1) {
						player.sendMessage(ActionCode.WINNER + player.getName());
					} else {
						player.sendMessage(ActionCode.MY_TURN);
						player.setTurn(true);
						sendToAll(ActionCode.MESSAGE + player.getName() + " je na potezu.");
					}
				} else {
					nextPlayerTurn(player.getName());
				}
			} else if (colorOfPrevious + 1 == player.getColor()) {
				if (player.getActive()) {
					if (countActive() == 1) {
						player.sendMessage(ActionCode.WINNER + player.getName());
					} else {
						player.sendMessage(ActionCode.MY_TURN);
						player.setTurn(true);
						sendToAll(ActionCode.MESSAGE + player.getName() + " je na potezu.");
					}
				} else {
					nextPlayerTurn(player.getName());
				}
			}
		}
	}

	public int countActive() {
		int counter = 0;
		for (Player player : players) {
			if (player.getActive()) {
				counter++;
			}
		}
		return counter;
	}

	public boolean addPlayer(Player player, PlayerHandler handler) {
		if (players.size() < MAX_PLAYERS_PER_GAME) {
			if (!nameExist(player.getName())) {
				player.setColor(colors.get(turn));
				players.add(player);
				handler.sendToClient(ActionCode.MESSAGE + "Sačekajte da se ostali igrači pridruže...");
				handler.sendToClient(ActionCode.ACCEPTED);
				sendToAll(ActionCode.JOINED + player.getName());
				handler.sendToClient(ActionCode.YOUR_COLOR + Integer.toString(player.getColor()));
				turn++;
				playersReady++;
				if (playersReady == 4) {
					sendToAll(ActionCode.MESSAGE + "Igra je počela!");
					for (Player playerIn : players) {
						if (playerIn.getColor() == 0) {
							// playerIn.setTurn(true);
							playerIn.sendMessage(ActionCode.MY_TURN);
						}
					}
				}
				return true;
			} else {
				handler.sendToClient(ActionCode.REJECTED);
			}
		}
		return false;
	}

	public void playerQuit(String name) {
		for (Player player : players) {
			if (player.getName().equals(name)) {
				if (player.getTurn()) {
					nextPlayerTurn(name);
				}
				player.setActive(false);
				sendToAll(ActionCode.QUIT + name);
			}
		}
	}

	public boolean nameExist(String name) {
		for (Player player : players) {
			if (player.getName().equals(name)) {
				return true;
			}
		}
		return false;
	}

	private void sendToAll(String message) {
		for (Player player : players) {
			player.sendMessage(message);
		}
	}

	public void sendIndexOfMovedPiece(String indexOFMovedPiece, String x, String y, String color) {
		sendToAll(ActionCode.INDEX_OF_MOVED_PIECE + "," + indexOFMovedPiece + "," + x + "," + y + "," + color);
	}

	public void rollDice(String name) {
		int result = (int) (Math.random() * 6) + 1;
		sendToAll(ActionCode.DICE_RESULT + result + name);
	}
	
	public void showWinner(String name) {
		sendToAll(ActionCode.WINNER + name);
	}

}