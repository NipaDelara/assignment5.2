package Task2;

import java.util.ArrayList;

class SafeList {
    private ArrayList<String> list;

    public SafeList() {
        list = new ArrayList<>();
    }

    public synchronized void addElement(String element) {
        list.add(element);
    }

    public synchronized void removeElement(String element) {
        list.remove(element);
    }

    public synchronized int getSize() {
        return list.size();
    }

    public synchronized void printList() {
        System.out.println(list);
    }
}

class Adder implements Runnable {
    private SafeList safeList;
    private String baseName;

    public Adder(SafeList safeList, String baseName) {
        this.safeList = safeList;
        this.baseName = baseName;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            String item = baseName + i;
            safeList.addElement(item);
            System.out.println(Thread.currentThread().getName() + " added: " + item);
        }
    }
}

class Remover implements Runnable {
    private SafeList safeList;
    private String itemToRemove;

    public Remover(SafeList safeList, String itemToRemove) {
        this.safeList = safeList;
        this.itemToRemove = itemToRemove;
    }

    @Override
    public void run() {
        safeList.removeElement(itemToRemove);
        System.out.println(Thread.currentThread().getName() + " removed: " + itemToRemove);
    }
}

