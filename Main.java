public class Main {

    public static void main(String[] args){
        
        //show the introduction
        Introduce_game introduce = new Introduce_game();
        introduce.introduce();

        //start the game
        Game game = new Game();
        game.start();
    }
}
