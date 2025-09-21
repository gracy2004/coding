import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int id;
    String subject;

    Student(String name, int id, String subject) {
        this.name = name;
        this.id = id;
        this.subject = subject;
    }

    public String toString() {
        return name + " " + id + " " + subject;
    }
}

class StudentList {
    public static ArrayList<Student> getList() {
        return new ArrayList<Student>();
    }

    public static ArrayList<Student> appendList(ArrayList<Student> list, Scanner sc) {
        System.out.print("Enter name: ");
        String name = sc.next();

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        System.out.print("Enter subject: ");
        String subject = sc.next();

        Student s = new Student(name, id, subject);
        list.add(s);
        return list;
    }
}

public class fri4 {
    public static void main(String[] args) {
        ArrayList<Student> list = StudentList.getList();
        Scanner sc = new Scanner(System.in);

        // Add exactly 5 students
        for (int i = 1; i <= 5; i++) {
            System.out.println("\nEnter details for Student " + i + ":");
            StudentList.appendList(list, sc);
        }

        System.out.println("\n----- Student List -----");
        for (Student st : list) {
            System.out.println(st);
        }

        sc.close();
    }
}
