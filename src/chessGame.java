public class chessGame{
   // instance variables
   // has a
   // name, date, time control, result, whitePlayerName, blackPlayerName, movesPlayed, goodGame?, whitePlayerTime, blackPlayerTime, openingPlayed, currentPhase
   private double timeControl; // minutes
   private String result;
   private String white; // make object
   private String black; // make object
   private int movesPlayed;
   private boolean goodGame;
   private double whiteTime;
   private double blackTime;
   private String openingPlayed;
   private String currentPhase; // opening, middlegame, endgame
   
   // constructors
   public chessGame(){ // default
      timeControl = 30;
      result = "ongoing";
      white = "Clark"; //new Player("Clark", 1200, 25);
      black = "Bruce"; //new Player("Bruce", 1500, 30);
      movesPlayed = 0;
      goodGame = true;
      whiteTime = timeControl;
      blackTime = timeControl;
      openingPlayed = "none";
      currentPhase = "opening";
   }
   
   public chessGame(double timeControl, // all instance constructor
                    String result,
                    String white,
                    String black, // input age elo instead
                    int movesPlayed,
                    boolean goodGame,
                    double whiteTime,
                    double blackTime,
                    String openingPlayed,
                    String currentPhase){
                    
      this.timeControl = timeControl;
      this.result = result;
      this.white = white; //change
      this.black = black;
      this.movesPlayed = movesPlayed;
      this.goodGame = goodGame;
      this.whiteTime = whiteTime;
      this.blackTime = blackTime;
      this.openingPlayed = openingPlayed;
      this.currentPhase = currentPhase;
   }
   
   public chessGame(double timeControl, // partial instance constructor (new game)
                    String white,
                    String black){ // input age elo instead
                    
      this.timeControl = timeControl;
      this.result = "ongoing";
      this.white = white; //change
      this.black = black;
      this.movesPlayed = 0;
      this.goodGame = true;
      this.whiteTime = this.timeControl;
      this.blackTime = this.timeControl;
      this.openingPlayed = "none";
      this.currentPhase = "opening";
   }
   
   
                 
                    
   // methods
   // makeDraw
   // gameOver
   // resign
   // abandon
   
   // object player {String name, int elo, int age...}
   
   // getters
   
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
   
   // setters
   
   public void setTimeControl(double timeControl){
      this.timeControl = timeControl; 
   }
   
   public void setResult(String result){
      this.result = result;
   }
   
   public void setMovesPlayed(int movesPlayed){
      this.movesPlayed = movesPlayed;
   }
   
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