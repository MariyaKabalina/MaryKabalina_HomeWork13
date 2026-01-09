package SecondTask;

public class Main {
    public static void main(String[] args) {
        try {
            Person person = new Person("Alexa", 19);
        } catch (NotEighteenException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();

        try {
            Person person1 = new Person("Den", 12);
        } catch (NotEighteenException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();

        try {
            Person person2 = new Person("Amanda", 18);
        } catch (NotEighteenException e) {
            System.out.println(e.getMessage());
        }
    }
}
