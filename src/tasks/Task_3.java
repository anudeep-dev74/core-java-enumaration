package tasks;

public class Task_3 {
    static void main(String[] args) {
        enum grades {A, B, C, D, F};
        grades garde = grades.A;
        switch (garde) {
            case A:
                System.out.println("Outstanding Student");
                break;
            case B:
                System.out.println("Excellent Student");
                break;
            case C:
                System.out.println("Average Student");
                break;
            case D:
                System.out.println("Bellow Average Student");
                break;
            case F:
                System.out.println("Failed Student");
                break;
        }
    }
}
