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

class SortByYear implements Comparator<Car> {
    public int compare(Car c1, Car c2) {
        if (c1.year < c2.year)
            return -1;
        if (c1.year > c2.year)
            return 1;
        return 0;
    }
}

public class demoComp {
    public static void main(String[] args) {
        ArrayList<Car> mycar = new ArrayList<Car>();
        mycar.add(new Car("Audi", "R8", 2023));
        mycar.add(new Car("Land Rover", "X7", 2018));
        mycar.add(new Car("Ford", "GT", 2015));

        Comparator<Car> mycomp = new SortByYear();

        for (Car c : mycar) {
            System.out.println(c);
        }

        Collections.sort(mycar, mycomp);

        for (Car c : mycar) {
            System.out.println(c);
        }
    }
}
