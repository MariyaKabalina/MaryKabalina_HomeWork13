package ThirdTask;

public class Exceptions {
    public void TryCatchExc() {
        try {
            int a = 8;
            int b = 0;
            int result = a / b;
            System.out.println(a + "/" + b);
        } catch (ArithmeticException e) {
            System.out.println("Запрещено " + e.getMessage());
        }
    }

    public void MultiCatches() {
        try {
            String s = null;
            System.out.println("Длина строки = " + s.length());
            int[] num = {1, 2, 3, 4, 5};
            System.out.println(num[10]);
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
    }

    public void MultiCatch() {
        try {
            Object obj = "Some string";
            Integer numbers = (Integer) obj;
        } catch (ClassCastException | NullPointerException e) {
            System.out.println(e.getClass().getSimpleName() + e.getMessage());
        }
    }

    public void TrCaFinally() {
        int[] array = {1, 2, 3, 4, 5};
        try {
            System.out.println(array[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println();
        }
    }
}
