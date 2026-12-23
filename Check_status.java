public class Check_status {

    // Check if the player has stepped into a deadly room
    public boolean checkDeath(RoomType[] grid, int userPos){
        if(grid[userPos] == RoomType.RADIATION) {
            System.out.println("You step into a radioactive room! Game Over!");
            return true;  // Player dies in radiation
        }

        if (grid[userPos] == RoomType.VACUUM) {
            System.out.println("You were sucked out into space! Game Over!");
            return true;  // Player dies in vacuum
        }
        return false;  // Player didn't die
    }

    // Check if the player wins
    public boolean checkWin(int userPos, boolean userHasWeapon){
        if(userPos == 0 && userHasWeapon) return true;
        return false;
    }
}
