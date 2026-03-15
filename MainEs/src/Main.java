
import java.io.FileWriter;
import java.util.Scanner;


public class Main{
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){

        Student[] students = new Student[5];
        int est = 0;
        int option;
        boolean isRunning = true;
        boolean isFound = false;

        while (isRunning){
            System.out.println("====HOMEWORK====");
            System.out.println("1) Add student ");
            System.out.println("2) Set grade ");
            System.out.println("3) Show students ");
            System.out.println("4) Save archive ");
            System.out.println("5) Exit ");
            do {
                System.out.println("Enter the option: (1-5) ");
                option = scanner.nextInt();
                scanner.nextLine();
                if (option < 1 || option > 5){
                    System.out.println("Invalid option. Try again");
                }
            }while (option < 1 || option > 5);

            switch (option){
                case 1: //Add student
                    if (est < students.length){
                        System.out.println("You can add students \n");
                        System.out.println("Enter the name: ");
                        String name = scanner.nextLine();
                        System.out.println("Enter last name: ");
                        String lastName = scanner.nextLine();
                        System.out.println("Enter age: ");
                        int age = scanner.nextInt();
                        scanner.nextLine();
                        Student nuevo = new Student(name,lastName,age,0);
                        students[est] = nuevo;
                        est++;
                        System.out.println("Students added successfully!");
                    }else {
                        System.out.println("You cannot add students");
                    }
                    break;
                case 2: //Set grade
                    System.out.println("Enter the name of the student to look for: ");
                    String searchStudent = scanner.nextLine();


                    for (int i = 0; i < est; i++){
                        if (students[i].getName().equals(searchStudent)) {
                            System.out.println("Name of the student found at index: " + i);
                            System.out.println("Enter the grade of the student: ");
                            double gradeStudent = scanner.nextDouble();
                            scanner.nextLine();
                            students[i].setGrade(gradeStudent);
                            System.out.println("Grade of the student set successfully!");
                            isFound = true;
                        }
                        if (!isFound){
                            System.out.println("Student not found");
                        }
                    }
                    break;
                case 3: //Show student
                    System.out.println("Show students: ");
                    for (int i = 0; i < est; i++){
                        students[i].showInfo();
                    }

                    break;
                case 4: //Save archive
                    try {
                        FileWriter writer = new FileWriter("students.txt");

                        for (int i = 0; i < est; i++) {
                            writer.write(
                                    students[i].getName() + " " +
                                            students[i].getLastName() + " " +
                                            students[i].getAge() + " " +
                                            students[i].getGrade() + "\n"
                            );
                        }

                        writer.close();
                        System.out.println("Students saved successfully!");

                    } catch (Exception e) {
                        System.out.println("Error saving file");
                    }
                    break;
                case 5: //Exit
                    System.out.println("Exiting of the program...");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid option again ");
            }
        }

        scanner.close();
    }
}

