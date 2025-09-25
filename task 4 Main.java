// Main.java
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // 4.f: create ArrayList of actions
        ArrayList<String> actions = new ArrayList<>();
        actions.add("1) Start game");
        actions.add("2) Resume game");
        actions.add("3) Pause game");
        actions.add("4) End game");

        // 4.g: arranger GameMenu med actions
        GameMenu gameMenu = new GameMenu(actions);

        // 4.i: display menu
        gameMenu.displayMenu();
    }
}
