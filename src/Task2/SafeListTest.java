package Task2;

public class SafeListTest {
    public static void main(String[] args) {
        SafeList safeList = new SafeList();

        Thread t1 = new Thread(new Adder(safeList, "A"), "Thread-1");
        Thread t2 = new Thread(new Adder(safeList, "B"), "Thread-2");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Size after adding: " + safeList.getSize());
        safeList.printList();

        Thread t3 = new Thread(new Remover(safeList, "A3"), "Thread-3");
        Thread t4 = new Thread(new Remover(safeList, "B2"), "Thread-4");

        t3.start();
        t4.start();

        try {
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Size after removing: " + safeList.getSize());
        safeList.printList();
    }
}
