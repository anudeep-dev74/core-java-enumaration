package tasks;
enum Month {
    January,
    February,
    March,
    April,
    May,
    June,
    July,
    August,
    September,
    October,
    November,
    December;
}
public class Task_1 {
    static void main(String[] args) {
        for(Month month: Month.values()){
            System.out.println(month);
        }
    }
}
