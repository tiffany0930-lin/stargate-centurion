import java.util.Scanner;

public class Game {

    int userPos = 0;
    boolean userHasWeapon = false;
    boolean[] visited = new boolean[Display.roomQty];
    RoomType[] grid;

    Scanner input = new Scanner(System.in);
    Random_Room randomRoom = new Random_Room();
    Display display = new Display();
    Move userMove = new Move();
    Detector detector = new Detector();
    Check_status check = new Check_status();

    // start the game
    public void start() {
        while (true) {
            play(); 

            if(askPlayAgain() == false) break;
        }
    }

    public void play(){

        //reset the status
        userPos = 0;
        userHasWeapon = false;
        for(int i = 0; i < visited.length;i++ ){
            visited[i] = false;
        }

        initialGrid();  // Randomly create the rooms
        printGrid();  // Show the initial map
        gamePlay();  // Start moving the player
    }

    private void initialGrid(){
        randomRoom.setGrid();
        grid = randomRoom.getGrid(); 
    }

    private void printGrid(){
        display.showGrid(userPos, grid, detector, visited);
        if (userHasWeapon) {
            System.out.println("You are holding the weapon");
        }
    }

    private void gamePlay(){
        while(true){
            char move = getMoveInput();

            if(move == 'P'){
                PickWeapon();
                printGrid();
                continue;
            }

            if(newMove(move) == false) continue;  // If move invalid, ask again

            if(check.checkDeath(grid, userPos)) return;  // Check if player dies

            if(check.checkWin(userPos, userHasWeapon)){
                userHasWeapon = false;
                printGrid();
                System.out.println("You've escaped with the weapon, well done!");
                return;
            }

            printGrid();
        }
    }

    // Ask the user for their next move
    private char getMoveInput(){
        System.out.print("Enter your move: \n" + 
                         "(R)ight, (L)eft, (U)p, (D)own, (P)ickup the weapon: ");
        return input.next().toUpperCase().charAt(0);
    }

    // If user pick up a weapon in the current room
    private void PickWeapon(){
        if(grid[userPos] == RoomType.WEAPON){
            userHasWeapon = true;
            grid[userPos] = RoomType.EMPTY;
            System.out.println("You are holding the weapon.");
        }
        else System.out.println("There is no weapon here!");
    }

    // Move the player
    private boolean newMove(char move){
        int newPos = userMove.move(move, userPos);
        if (newPos == -1) return false;
        else {
            userPos = newPos;
            visited[userPos] = true;
        }
        return true;
    }

    // Ask the player if they want to play again
    public boolean askPlayAgain(){
        while (true){
            System.out.print("Would you like to play again? (Y/N): ");
            String answer = input.next().toUpperCase();

            if (answer.equals("Y")) return true;
            else if (answer.equals("N")){
                System.out.println("Thanks for playing!");
                return false;
            }else {
                System.out.println("Invalid input. Please enter Y or N.");
            }
        }
    }
}
