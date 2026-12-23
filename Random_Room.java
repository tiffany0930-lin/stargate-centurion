import java.util.Random;

public class Random_Room {

    RoomType[] grid = new RoomType[Display.roomQty];
    Random rnd = new Random();

    // Set up the grid with radiation, vacuum, and weapon rooms
    public void setGrid(){
        
        // Initialize all rooms to EMPTY first
        for(int i = 0; i < grid.length; i++){
            grid[i] = RoomType.EMPTY;
        }

        // Randomly place radiation, vacuum, and weapon rooms
        radiationGrid(grid);
        vacuumGrid(grid);
        weaponGrid(grid);
    }

    private void radiationGrid(RoomType[] grid){
        int count = 0;

        while(count < 12) {
            int room = rnd.nextInt(Display.roomQty);

            if (room == 0 || room == 1 || room == 8) continue;  //safe rooms
            if (grid[room] == RoomType.EMPTY) {
                grid[room] = RoomType.RADIATION;
                count++;
            }
        }
    }

    private void vacuumGrid(RoomType[] grid){
        while(true) {
            int room = rnd.nextInt(Display.roomQty);

            if (room == 0 || room == 1 || room == 8) continue;  //safe rooms
            if (grid[room] == RoomType.EMPTY) {
                grid[room] = RoomType.VACUUM;
                break;
            }
        }
    }

    private void weaponGrid(RoomType[] grid){
        while(true) {
            int room = rnd.nextInt(Display.roomQty);

            if (room == 0 || room == 1 || room == 8) continue;  //safe rooms
            if (grid[room] == RoomType.EMPTY) {
                grid[room] = RoomType.WEAPON;
                break;
            }
        }
    }

    public RoomType[] getGrid() {
        return grid;
    }
}
