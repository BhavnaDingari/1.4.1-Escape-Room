/*
* Problem 1: Escape Room
*
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;


/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{
  /* TO-DO: Process game commands from user input:
      right, left, up, down: move player size of move, m, if player try to go off grid or bump into wall, score decreases
      jump over 1 space: player cannot jump over walls
      pick up prize: score increases, if there is no prize, penalty
      help: display all possible commands
      end: reach the far right wall, score increase, game ends, if game ends without reaching far right wall, penalty
      replay: shows number of player steps and resets the board, player or another player can play the same board
       
      if player land on a trap, spring a trap to increase score: the program must first check if there is a trap, if none exists, penalty
      Note that you must adjust the score with any method that returns a score
      Optional: create a custom image for player - use the file player.png on disk
    */


  public static void main(String[] args)
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
   
    GameGUI game = new GameGUI();
    game.createBoard();


    // size of move
    int m = 60;
    // individual player moves
    int px = 0;
    int py = 0;
   
    int score = 0;


    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?", "trap", "t"};
 
    // set up game
    boolean play = true;
    int prizeCount = 0;

    while (play)
    {


      int dx = 0;
      int dy = 0;
      int trapCount = 0;

      // get user command and validate
      System.out.print("Enter command:");
      String input = UserInput.getValidInput(validCommands);


      /* process user commands*/
      if (input.equals("quit") || input.equals("q")){
        play = false;
        System.out.println("Thank you for playing!");
      }
      else if (input.equals("help") || input.equals("?")){
        System.out.println("Commands: " + "right/r, left/l, down/d, up/u, jumpup/ju, jumpdown/jd, jumpright/jr, jumpleft/jl, pickup/p, quit/q, help/?, trap/t");
      }
      else if (input.equals("pickup") || input.equals("p")){
        score += game.pickupPrize();
        prizeCount += 1;
      }
      else if (input.equals("up") || input.equals("u")){
        dy = -m;
      }
      else if (input.equals("down") || input.equals("d")){
        dy = m;
      }
      else if (input.equals("left") || input.equals("l")){
        dx = -m;
      }
      else if (input.equals("right") || input.equals("r")){
        dx = m;
      }
      else if (input.equals("jumpup") || input.equals("ju")){
        dy = -2*m;
      }
      else if (input.equals("jumpdown") || input.equals("jd")){
        dy = 2*m;
      }
      else if (input.equals("jumpleft") || input.equals("jl")){
        dx = -2*m;
      }
      else if (input.equals("jumpright") || input.equals("jr")){
        dx = 2*m;
      }
      else if (input.equals("trap") || input.equals("t")){
        if (game.isTrap(dx-m, dy)){ //left
          trapCount += 1;
        }
        if (game.isTrap(dx+m, dy)){ //right
          trapCount += 1;
        }
        if (game.isTrap(dx, dy-m)){ //up
          trapCount += 1;
        }
        if (game.isTrap(dx, dy+m)){ //down
          trapCount += 1;
        }
        System.out.println("There are " + trapCount + " trap(s) around you. Be careful!");
      }
      
      if (dx!=0 || dy!=0){
        score += game.movePlayer(dx, dy);
        score++;


        if (game.isTrap(dx, dy)) {
          score -= game.springTrap(dx, dy);
        }
      }

      if (game.generatedPrizesCount == prizeCount){
        System.out.println("You collected all of the coins! You won!");
        //score += game.endGame();

        System.out.println("score=" + score);
        System.out.println("steps=" + game.getSteps());
        play = false;
      }

      System.out.println("Score: " + score);
    }
 
}
}
