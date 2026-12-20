package multithreading;

public class Demos extends Thread {

    public static void main(String[] args) throws InterruptedException {

        // 1. NEW — object created, start() not called yet
        Demos d1 = new Demos();
        System.out.println("1. " + d1.getState());

        // 2. RUNNABLE — started and ready/running
        d1.start();
        
        System.out.println("2. " + d1.getState());
////
//        // 3. TIMED_WAITING — main pauses briefly so d1 hits sleep(2000)
//        Thread.sleep(20000);
//        System.out.println("3. " + d1.getState());
//
//        // 4. TERMINATED — main waits until d1 finishes run()
        d1.join();
        System.out.println("4. " + d1.getState());
    }

    @Override
    public void run() {
        try {
            Thread.sleep(2000); // d1 naps for 2 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}