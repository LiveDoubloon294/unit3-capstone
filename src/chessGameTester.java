public class chessGameTester{
   public static void main(String[] args){
      // Player: name, elo, age to constructor chessGame
      chessGame defaultGame = new chessGame();
      chessGame newGame = new chessGame("Kasparov's Immortal", 60, new Player("Garry Kasparov", 2812), new Player("Veselin Topalov", 2700));
      chessGame specificGame = new chessGame("Magnus Carlsen - Spike Ernst", 60, "1-0",  new Player("Magnus Carlsen", 2484), new Player("Spike Ernst", 2474), 29, true, 5, 2, "Caro-Kann Defense: Classical, Spassky Variation", "Middlegame");
      
      newGame.setName(specificGame.getName());
      newGame.setTimeControl(specificGame.getTimeControl());
      newGame.setResult(specificGame.getResult());
      newGame.setBlack(specificGame.getBlack().getName(), specificGame.getBlack().getElo());
      newGame.setWhite(specificGame.getWhite().getName(), specificGame.getWhite().getElo());

      newGame.setMovesPlayed(specificGame.getMovesPlayed());
      newGame.setGoodGame(specificGame.getGoodGame());
      newGame.setWhiteTime(specificGame.getWhiteTime());
      newGame.setBlackTime(specificGame.getBlackTime());
      newGame.setOpeningPlayed(specificGame.getOpeningPlayed());
      newGame.setCurrentPhase(specificGame.getCurrentPhase());
      
      System.out.println(newGame);
      System.out.print("Games Created: " + chessGame.getNumGames());
      
   }
}