package class_and_objects;

public class PassDemo {
    static void addTen(int score){
        score += 10;
    }

    static void rename(Player player){
        player.name = "Ravi";
    }

    static void replace(Player player){
        player = new Player("AshaKiran");
    }

    public static void main(String[] args){
        int score = 5;
        addTen(score);

        System.out.println("Score: " + score);

        Player player = new Player("Bhuvneshwari");
        rename(player);
        System.out.println("after rename: "  + player.name);
        replace(player);
        System.out.println("after replace: " + player.name);
    }
}

class Player{
    String name;

    Player(String name){
        this.name = name;
    }
}
