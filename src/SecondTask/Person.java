package SecondTask;

public class Person {
    private String name;
    private int age;

    public Person(String name, int age) throws NotEighteenException {
        this.name = name;
        this.age = age;

        if (age < 18) {
            throw new NotEighteenException("Вам нет 18 лет, вход запрещен" + ", вам всего " + age);
        }
        System.out.println("Person: " + name + ", " + age);

    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
