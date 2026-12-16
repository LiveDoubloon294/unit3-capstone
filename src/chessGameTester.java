public class chessGameTester{
   public static void main(String[] args){
      // Player: name, elo, age to constructor chessGame
      chessGame defaultGame = new chessGame();
      chessGame newGame = new chessGame("Kasparov, G. - Topalov, V.", new Player("Garry Kasparov", 2812), new Player("Veselin Topalov", 2700));
      chessGame specificGame = new chessGame();
   }
}