public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator = 1;

    public Person() {
        this.id = idGenerator++;
        this.name = "Unknown";
        this.age = 0;
    }

    public Person(String name, int age) {
        this.id = idGenerator++;
        if (isValidName(name)) {
            this.name = name.trim();
        } else {
            this.name = "Unknown";
        }
        if (isValidAge(age)) {
            this.age = age;
        } else {
            this.age = 0;
        }
    }

    private boolean isValidName(String name) {
        return name != null  && !name.isBlank();
    }

    private boolean isValidAge(int age) {
        return age >= 0 && age <= 120;
    }

    public int getId() {
        return id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name) {
        if (isValidName(name)) {
            this.name = name.trim();
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (isValidAge(age)) {
            this.age = age;
        }
    }

    public void displayInfo() {
        System.out.println("ID: " + id + " | Name: " + name + " | Age: " + age);
    }

    @Override
    public String toString() {
        return "Person{id=" + id + ", name='" + name + "', age=" + age + "}";
    }
}


