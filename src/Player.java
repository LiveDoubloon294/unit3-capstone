public class Player{
   private String name;
   private int elo;
   
   public Player(){
      name = "Clark";
      elo = 1200;

   }
   
   public Player(String name, int elo){
      this.name = name;
      this.elo = elo;

   }
   // getters
   
   public String getName(){
      return name;
   }
   
   public int getElo(){
      return elo;
   }

   // setters
   
   public void setName(String name){
      this.name = name;
   }
   
   public void setElo(int elo){
      this.elo = elo;
   }
   
   // to string
   public String toString(){
      String StringToReturn = "";
      StringToReturn += "name: " + name;
      StringToReturn += "\nelo: " + elo;
      return StringToReturn;
   }
   
}