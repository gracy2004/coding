import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    String name;
    int eid;
    double salary;

    Employee(String name, int eid, double salary) {
        this.name = name;
        this.eid = eid;
        this.salary = salary;
    }

    public String toString() {
        return name + " " + eid + " " + salary;
    }
}

class EmployeeList {
    public static ArrayList<Employee> getList() {
        return new ArrayList<Employee>();
    }

    public static ArrayList<Employee> appendList(ArrayList<Employee> list) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = sc.nextLine();  // Safely reads full name

        System.out.print("Enter employee ID: ");
        int eid = Integer.parseInt(sc.nextLine());  // Safer than nextInt()

        System.out.print("Enter salary: ");
        double salary = Double.parseDouble(sc.nextLine());  // Safer than nextDouble()

        Employee e = new Employee(name, eid, salary);
        list.add(e);
        return list;
    }
}

public class fri2 {
    public static void main(String[] args) {
        ArrayList<Employee> list = EmployeeList.getList();
        list = EmployeeList.appendList(list);

        for (Employee emp : list) {
            System.out.println(emp);
        }
    }
}