import java.util.Scanner;
public class EscapeRoom{
  public static void main(String[] args){      
    // Welcome Message:
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
   
    GameGUI game = new GameGUI();
    game.createBoard();


    // Size of Move
    int m = 60;
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?", "trap", "t"};
 
    // Set Up Game
    boolean play = true;
    int prizeCount = 0;

    while (play){
      int px = 0;
      int py = 0;
      int trapCount = 0;

      // Get User Command (Validate it Too)
      System.out.print("Enter Command:");
      String input = UserInput.getValidInput(validCommands);

      // Process Commands If Statements
      if (input.equals("quit") || input.equals("q")){
        play = false;
        System.out.println("Thank you for Playing!");
      }
      else if (input.equals("help") || input.equals("?")){
        System.out.println("Commands: " + "right/r, left/l, down/d, up/u, jumpup/ju, jumpdown/jd, jumpright/jr, jumpleft/jl, pickup/p, quit/q, help/?, trap/t, replay" );
      }
      else if (input.equals("pickup") || input.equals("p")){
        score += game.pickupPrize();
        prizeCount += 1;
      }
      else if (input.equals("up") || input.equals("u")){
        py = -m;
      }
      else if (input.equals("down") || input.equals("d")){
        py = m;
      }
      else if (input.equals("left") || input.equals("l")){
        px = -m;
      }
      else if (input.equals("right") || input.equals("r")){
        px = m;
      }
      else if (input.equals("jumpup") || input.equals("ju")){
        py = -2*m;
      }
      else if (input.equals("jumpdown") || input.equals("jd")){
        py = 2*m;
      }
      else if (input.equals("jumpleft") || input.equals("jl")){
        px = -2*m;
      }
      else if (input.equals("jumpright") || input.equals("jr")){
        px = 2*m;
      }
      else if (input.equals("trap") || input.equals("t")){
        if (game.isTrap(px - m, py)){ //Left
          trapCount += 1;
        }
        if (game.isTrap(px + m, py)){ //Right
          trapCount += 1;
        }
        if (game.isTrap(px, py - m)){ //Up
          trapCount += 1;
        }
        if (game.isTrap(px, py  +m)){ //Down
          trapCount += 1;
        }
        System.out.println("There are " + trapCount + " Trap(s) Around You. Be Careful!");
      }
      
      if (px!=0 || py!=0){
        score += game.movePlayer(px, py);
        score++;
        if (game.isTrap(px, py)){ //User Trap Sequence
          score -= game.springTrap(px, py);
        }
      }

      // Winning Game Sequence
      if (game.generatedPrizesCount == prizeCount){
        System.out.println("You Collected all of The Coins! You Won!");
        //score += game.endGame();
        play=false;
        
      }

      // Final Score + Steps Output
      System.out.println("Score: " + score);
      System.out.println("Steps: " + game.getSteps());
    }
  }
}
