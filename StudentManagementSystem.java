import java.util.*;

class Student {
    int id;
    String name;
    int age;
    String department;

    Student(int id, String name, int age, String department) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
    }

    void display() {
        System.out.println("--------------------------------");
        System.out.println("Student ID   : " + id);
        System.out.println("Name         : " + name);
        System.out.println("Age          : " + age);
        System.out.println("Department   : " + department);
    }
}

public class StudentManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n========== STUDENT MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Total Students");
            System.out.println("7. Exit");
            System.out.print("Enter your choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID : ");
                    int id = sc.nextInt();

                    boolean exists = false;

                    for (Student s : students) {
                        if (s.id == id) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Student ID already exists!");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age : ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Department : ");
                    String dept = sc.nextLine();

                    students.add(new Student(id, name, age, dept));

                    System.out.println("Student Added Successfully!");
                    break;

                case 2:

                    if (students.isEmpty()) {
                        System.out.println("No Student Records Found.");
                    } else {
                        for (Student s : students) {
                            s.display();
                        }
                    }

                    break;
                case 3:

                    System.out.print("Enter Student ID to Search : ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Student s : students) {
                        if (s.id == searchId) {
                            s.display();
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Student Not Found.");

                    break;

                case 4:

                    System.out.print("Enter Student ID to Update : ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    boolean updated = false;

                    for (Student s : students) {

                        if (s.id == updateId) {

                            System.out.print("Enter New Name : ");
                            s.name = sc.nextLine();

                            System.out.print("Enter New Age : ");
                            s.age = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter New Department : ");
                            s.department = sc.nextLine();

                            updated = true;

                            System.out.println("Student Updated Successfully!");
                            break;
                        }
                    }

                    if (!updated)
                        System.out.println("Student Not Found.");

                    break;

                case 5:

                    System.out.print("Enter Student ID to Delete : ");
                    int deleteId = sc.nextInt();

                    boolean deleted = false;

                    for (int i = 0; i < students.size(); i++) {

                        if (students.get(i).id == deleteId) {
                            students.remove(i);
                            deleted = true;
                            System.out.println("Student Deleted Successfully!");
                            break;
                        }
                    }

                    if (!deleted)
                        System.out.println("Student Not Found.");

                    break;

                case 6:

                    System.out.println("Total Students : " + students.size());
                    break;

                case 7:

                    System.out.print("Are you sure you want to exit? (Y/N): ");
                    sc.nextLine();
                    char ch = sc.nextLine().charAt(0);

                    if (ch == 'Y' || ch == 'y') {
                        System.out.println("Thank You!");
                    } else {
                        choice = 0;
                    }

                    break;

                default:

                    System.out.println("Invalid Choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}