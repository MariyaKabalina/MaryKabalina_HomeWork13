public class FirstTask {
    public static void main(String[] args) {
        int[] num = {1, 2, 3, 4, 5};

        //1.1
        try {
            System.out.println(num[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }

        //1.2
        try {
            int result = 2 / 0;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Запрещено  " + e.getMessage());
        }

        //1.3
        try {
            System.out.println(num[10]);
            //int result = 2 / 0;
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName() + e.getMessage());
        }
    }
}
