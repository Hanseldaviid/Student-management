public class Person {

    private String name;
    private String lastName;
    private int age;


    public Person(){
    }
    Person(String name, String lastName, int age){
        this.name = name;
        this.lastName = lastName;
        this.age = age;
    }

    public String getName() {
        return name;
    }
    public String getLastName(){
        return lastName;
    }

    public int getAge() {
        return age;
    }


    public void showInfo(){
        System.out.println("Name: " + name);
        System.out.println("Last name: " + lastName);
        System.out.println("Age: " + age);
    }

}
