public class Display {

    static int colQty = 8;
    static int rowQty = 8;
    static String userSymbol = "O";
    public static int roomQty = rowQty * colQty;

    // Display the entire game grid
    public void showGrid(int userPos, RoomType[] grid, Detector detector, boolean[] visited) {
        for(int row = 0; row < rowQty; row++) {
            printLine();
            printRow(row, userPos, grid, detector, visited);
        }
        printLine();
    }

    // Print a horizontal line for the grid
    private static void printLine(){
        for(int i = 0; i < colQty - 1; i++) 
            System.out.print("- - - ");
        
        System.out.println(" ");
    }

    // Print one row of the grid
    private static void printRow(int row, int userPos, RoomType[] grid, Detector detector, boolean[] visited){
        for(int col = 0; col < colQty; col++) {
            
            int room = row * colQty + col;  // Calculate room index
            char[] cell = new char[] {' ', ' ', ' ', ' '};

            //check if radiation and vacuum is nearby
            if (visited[room]) {
                if (detector.detectRadiation(room, grid)) cell[1] = 'R';
                if (detector.detectVacuum(room, grid))   cell[2] = 'V';
            }
    
            //check if this is the player's current position
            if (room == userPos) {
                if (detector.detectWeapon(room, grid)) cell[3] = 'W'; //print 'W' if weapon is in the room
                cell[0] = 'O';
            }
            System.out.printf("|%c%c%c%c", cell[0], cell[1], cell[2], cell[3]);
        }
        System.out.println("|");
    }
}
