class Mythread extends Thread {
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Third Thread");
            try {
                Thread.sleep(1000); // Sleep for 1 second
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e);
            }
        }
    }
}

class demoThreads {
    public static void main(String[] args) {
        System.out.println("Main Thread Priority: " + Thread.currentThread().getPriority());

        Mythread t = new Mythread();
        System.out.println("Default Child Thread Priority: " + t.getPriority());

        t.setPriority(8); // Set higher priority
        t.start();

        for (int i = 0; i < 10; i++) {
            System.out.println("Main Thread");
            Thread.yield(); // Yield execution
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted: " + e);
            }
        }
    }
}
