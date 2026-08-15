package tasks;
enum PizzaSize{
    SMALL(10),
    MEDIUM(15),
    LARGE(20);

    private int price;
    PizzaSize(int price){
        this.price=price;
    }

    public int getPrice(){
        return price;
    }
}
public class Task_4 {
    static void main(String[] args) {
        PizzaSize pizza = PizzaSize.SMALL;
        System.out.println("Size : " + pizza);
        System.out.println("Price : " + pizza.getPrice());
    }
}
