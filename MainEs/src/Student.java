public class Student extends Person{

    private double grade;

    public Student(){
    }

    public Student(String name, String lastName, int age, double grade){
        super(name,lastName,age);
        this.grade = grade;
    }

    @Override
    public void showInfo(){
    }

    public double getGrade() {
        return this.grade;
    }

    public double setGrade(double grade) {
        return this.grade = grade;
    }
}
