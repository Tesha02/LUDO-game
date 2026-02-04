package Server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;


public class PlayerHandler implements Runnable {
	 private Socket komSoket;
     private PrintStream out;
     private BufferedReader in;
     private Player player;
     private Server server;
     private static final List<Game> games = new ArrayList<>();
     private static final String DEFAULT_NAME = "(Ime igrača)";
     private String name = DEFAULT_NAME;
 	 private Game game;

     public PlayerHandler(Socket socket, Server server) {
         this.komSoket = socket;
         this.server = server;
     }

     @Override
     public void run() {
         try {
        	 boolean keepRunning = true;
             in = new BufferedReader(new InputStreamReader(komSoket.getInputStream()));
             out = new PrintStream(komSoket.getOutputStream(), true);
             sendToClient(ActionCode.SUBMIT);
             while(keepRunning) {
 				String input = in.readLine();
 				server.log("Primljen je input igrača:" + input);
 				if(input==null) {
 					keepRunning = false;
 				}
 				else if(input.length()>1) {
					String actionCode = input.substring(0, 2);
					String parameters = input.substring(2);
					switch (actionCode) {
					case ActionCode.NAME: {
						name = parameters;
						player = new Player(name, out);
						game = assignPlayerToGame(player);		
						break;
					}
					case ActionCode.ROLL:{
						game.rollDice(parameters);
						break;
					}
					case ActionCode.END_TURN:{
						String[] inputSplitted = input.split(",");
						game.sendIndexOfMovedPiece(inputSplitted[1],inputSplitted[2],inputSplitted[3],inputSplitted[4]);
						game.nextPlayerTurn(inputSplitted[5]);
						break;
					}
					case ActionCode.WINNER:{
						game.showWinner(parameters);
						break;
					}
					case ActionCode.QUIT: {
						keepRunning = false;
						game.playerQuit(parameters);
						break;
					}
					default:
						throw new IllegalArgumentException("Unexpected value: " + actionCode);
					}
				}
             }
         } catch (IOException e) {
             e.printStackTrace();
         } finally {
             try {
                 komSoket.close();
             } catch (IOException e) {
                 e.printStackTrace();
             }
         }
     }

     private Game assignPlayerToGame(Player player) {
         synchronized (games) {
             for (Game game : games) {
                 if (game.addPlayer(player, this)) {
                     return game;
                 }
             }
             Game newGame = new Game();
             newGame.addPlayer(player, this);
             games.add(newGame);
             return newGame;
         }
     }
     
     public void sendToClient(String s) {
 		out.println(s);
 		server.log(s + " je poslat igraču.");	
 	}
}