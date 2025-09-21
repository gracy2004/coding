import java.util.*; // For ArrayList, Comparator, Collections

class Car {
    String brand;
    String model;
    int year;

    Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public String toString() {
        return brand + " " + model + " " + year;
    }
}
    public int compareTo(Object obj) {
        car c=(car)obj;
        if (year < c.year)
            return -1;
        if (year > c.year)
            return 1;
        return 0;
    }

public class demoComp {
    public static void main(String[] args) {
        ArrayList<Car> mycar = new ArrayList<Car>();
        mycar.add(new Car("Audi", "R8", 2023));
        mycar.add(new Car("L   and Rover", "X7", 2018));
        mycar.add(new Car("Ford", "GT", 2015));

        Collections.sort(mycar);

        for (Car c : mycar) {
            System.out.println(c);
        }

    }
}

