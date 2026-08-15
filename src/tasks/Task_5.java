package tasks;
enum Seasons {
    SPRING,
    SUMMER,
    WINTER,
    AUTUMN
}
public class Task_5 {
    static void main(String[] args) {
        for(Seasons season:Seasons.values()){
            System.out.println(season);
        }
    }
}
