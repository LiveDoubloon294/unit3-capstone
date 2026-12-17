public class chessGame{
   // instance variables
   // has a
   // name, date, time control, result, whitePlayerName, blackPlayerName, movesPlayed, goodGame?, whitePlayerTime, blackPlayerTime, openingPlayed, currentPhase
   private String name;
   private double timeControl; // minutes
   private String result;
   private Player white; // make object
   private Player black; // make object
   private int movesPlayed;
   private boolean goodGame;
   private double whiteTime;
   private double blackTime;
   private String openingPlayed;
   private String currentPhase; // opening, middlegame, endgame
   
   private static int numGames = 0;
   
   // constructors
   public chessGame(){ // default
      name = "Clark - Bruce";
      timeControl = 30;
      result = "ongoing";
      white = new Player("Clark", 1200);
      black = new Player("Bruce", 1500);
      movesPlayed = 0;
      goodGame = true;
      whiteTime = timeControl;
      blackTime = timeControl;
      openingPlayed = "none";
      currentPhase = "opening";
      numGames++;
   }
   
   public chessGame(String name, // all instance constructor
                    double timeControl, 
                    String result,
                    Player white,
                    Player black,
                    int movesPlayed,
                    boolean goodGame,
                    double whiteTime,
                    double blackTime,
                    String openingPlayed,
                    String currentPhase){
      
      this.name = name;
      this.timeControl = timeControl;
      this.result = result;
      this.white = white;
      this.black = black;
      this.movesPlayed = movesPlayed;
      this.goodGame = goodGame;
      this.whiteTime = whiteTime;
      this.blackTime = blackTime;
      this.openingPlayed = openingPlayed;
      this.currentPhase = currentPhase;
      numGames++;
   }
   
   public chessGame(String name, // partial instance constructor (new game)
                    double timeControl,
                    Player white,
                    Player black){
      this.name = name;
      this.timeControl = timeControl;
      this.result = "ongoing";
      this.white = white;
      this.black = black;
      this.movesPlayed = 0;
      this.goodGame = true;
      this.whiteTime = this.timeControl;
      this.blackTime = this.timeControl;
      this.openingPlayed = "none";
      this.currentPhase = "opening";
      numGames++;
   }
   
   
                 
                    
   // methods
   // makeDraw
   // gameOver
   // resign
   // abandon
   
   // object player {String name, int elo, int age...}
   
   // getters
   
   public String getName(){
      return name;
   }
   
   public double getTimeControl(){
      return timeControl;
   }
   
   public String getResult(){
      return result;
   }
   
   public Player getWhite(){
      return white;
   }
   
   public Player getBlack(){
      return black;
   }
   
   public int getMovesPlayed(){
      return movesPlayed;
   }
   
   public boolean getGoodGame(){
      return goodGame;
   }
   
   public double getWhiteTime(){
      return whiteTime;
   }
   
   public double getBlackTime(){
      return blackTime;
   }
   
   public String getOpeningPlayed(){
      return openingPlayed;
   }
   
   public String getCurrentPhase(){
      return currentPhase;
   }
   
   public static int getNumGames(){
      return numGames;
   }
   // setters
   
   public void setName(String name){
      this.name = name;
   }
   
   public void setTimeControl(double timeControl){
      this.timeControl = timeControl; 
   }
   
   public void setResult(String result){
      this.result = result;
   }
   
   public void setMovesPlayed(int movesPlayed){
      this.movesPlayed = movesPlayed;
   }
   
   public void setGoodGame(boolean goodGame){
      this.goodGame = goodGame;
   }
   
   public void setBlack(Player black){
   
      //this.black.setName(black.getName());
      //this.black.setElo(black.getElo());
      
      this.black = new Player(black.getName(), black.getElo());
   }
   
   public void setWhite(Player white){
      
      //this.white.setName(white.getName());
      //this.white.setElo(white.getElo());
      
      this.white = new Player(white.getName(), white.getElo());
   }   
   
   /*
   public void setBlack(String name, int elo){
      this.black = new Player(name, elo);
   }
   
   public void setWhite(String name, int elo){
      this.white = new Player(name, elo);
   }
   */
   public void setBlackTime(double blackTime){
      this.blackTime = blackTime;
   }
   
   public void setWhiteTime(double whiteTime){
      this.whiteTime = whiteTime;
   }
   
   public void setOpeningPlayed(String openingPlayed){
      this.openingPlayed = openingPlayed;
   }
   
   public void setCurrentPhase(String currentPhase){
      this.currentPhase = currentPhase;
   }
   
   // to string
   
   public String toString(){
      String StringToReturn = "";
      StringToReturn += "time control: " + timeControl;
      StringToReturn += "\ncurrent phase: " + currentPhase;
      StringToReturn += "\nmoves played: " + movesPlayed;
      StringToReturn += "\nblack player time: " + blackTime;
      StringToReturn += "\nwhite player time: " + whiteTime;
      StringToReturn += "\nopening: " + openingPlayed;
      StringToReturn += "\nblack\n" + black;
      StringToReturn += "\nwhite\n" + white;
      StringToReturn += "\nresult: " + result;
      return StringToReturn;
   }
}