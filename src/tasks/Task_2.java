package tasks;
enum Directions {
    NORTH,
    SOUTH,
    EAST,
    WEST
}
public class Task_2 {
    public static void main(String[] args) {
        for(Directions dir : Directions.values()){
            System.out.println(dir);
        }
    }
}
