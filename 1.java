class Mythread extends Thread {
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Third Thread");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e);
            }
        }
    }
}

class demoThread {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getPriority());
        Mythread t = new Mythread();
        System.out.println(t.getPriority());
        t.setPriority(8);
        t.start();

        for (int i = 0; i < 10; i++) {
            System.out.println("Main Thread");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted: " + e);
            }
        }
    }
}
