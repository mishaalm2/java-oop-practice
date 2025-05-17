public class Pet {
    private String name;
    private double weight;
    private int age;
    public Pet(String name, double weight, int age) {
        this.name = name;
        this.weight = weight;
        this.age = age;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setWeight(double weight) {
        this.weight = weight;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public double getWeight() {
        return weight;
    }
    public int getAge() {
        return age;
    }
    public void displayInfo() {
        if (weight > 0 && age > 0) {
            System.out.println("Pet Name: " + name);
            System.out.println("Weight: " + weight);
            System.out.println("Age: " + age);
        } else {
            System.out.println
("Invalid pet data: Weight and Age must be more than 0.");
        }
    }
}
