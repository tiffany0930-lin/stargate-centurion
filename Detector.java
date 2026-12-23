public class Detector {
    
    // Check if there is radiation adjacent to the user position
    public boolean detectRadiation(int userPos, RoomType[] grid){
        // find player's row and column
        int row = userPos / 8;
        int col = userPos % 8;

        if (row > 0 && grid[(row - 1) * 8 + col] == RoomType.RADIATION) return true; //check the room above
        if (row < 7 && grid[(row + 1) * 8 + col] == RoomType.RADIATION) return true; //check the room below
        if (col > 0 && grid[row * 8 + (col - 1)] == RoomType.RADIATION) return true; // check the room to the left
        if (col < 7 && grid[row * 8 + (col + 1)] == RoomType.RADIATION) return true; // check the room to the right
        else return false;
    }

    // Check if there is vacuum adjacent to the user position
    public boolean detectVacuum(int userPos, RoomType[] grid){
        int row = userPos / 8;
        int col = userPos % 8;

        if (row > 0 && grid[(row - 1) * 8 + col] == RoomType.VACUUM) return true; //check the room above
        if (row < 7 && grid[(row + 1) * 8 + col] == RoomType.VACUUM) return true; //check the room below
        if (col > 0 && grid[row * 8 + (col - 1)] == RoomType.VACUUM) return true; // check the room to the left
        if (col < 7 && grid[row * 8 + (col + 1)] == RoomType.VACUUM) return true; // check the room to the right
        else return false;
    }

    // Check if the current room has a weapon
    public boolean detectWeapon(int userPos, RoomType[] grid){
        if (grid[userPos] == RoomType.WEAPON) return true;
        else return false;
    }
}
