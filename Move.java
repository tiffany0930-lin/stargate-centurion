public class Move {

    public int move(char direction, int userPos){
        switch (direction) {
            case 'R':
                return moveRight(userPos);
            case 'L':
                return moveLeft(userPos);
            case 'U':
                return moveUp(userPos);
            case 'D':
                return moveDown(userPos);
            default:
                System.out.println("Invalid input. Please enter again.");
                return -1;
        }
    }

    private int moveRight(int userPos){
        
        if (userPos % 8 < 7) return userPos + 1;  //check if player at the last column
        else {
            System.out.println("Can't move right! Please enter again.");
            return -1;
        }
    }

    private int moveLeft(int userPos){
 
        if (userPos % 8 > 0) return userPos - 1;  //check if player at the first column
        else {
            System.out.println("Can't move left! Please enter again.");
            return -1;
        }
    }

    private int moveUp(int userPos){
   
        if (userPos >= 8) return userPos - 8;  //check if player at the first row
        else {
            System.out.println("Can't move up! Please enter again.");
            return -1;
        }
    }

    private int moveDown(int userPos){
     
        if (userPos < 56) return userPos + 8;  //check if player at the last row
        else {
            System.out.println("Can't move down! Please enter again.");
            return -1;
        }
    }
}
