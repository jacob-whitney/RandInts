import java.util.ArrayList;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int count = 200000;

        System.out.println();

        createDeleteArrayList(count);
        createDeleteLinkedList(count);
        createDeleteHashTable(count);
    }

    public static int getRandInt() {
        Random rand = new Random();
        return rand.nextInt();
    }

    public static void createDeleteArrayList(int count) {
        ArrayList<Integer> arrayList = createArrayListOfInts(count);
        deleteArrayListOfInts(arrayList);
    }

    public static ArrayList<Integer> createArrayListOfInts(int count) {
        System.out.println("Creating ArrayList of Integers...");
        ArrayList<Integer> list = new ArrayList<>();
        for ( int i = 0; i < count; i++ ) {
            list.add(getRandInt());
        }
        printArrayListMetadata(list);
        return list;
    }

    public static void deleteArrayListOfInts(ArrayList<Integer> list) {
        System.out.println("Deleting ArrayList of Integers...");
        for ( int i = list.size() - 1; i >= 0; i-- ) {
            list.remove(i);
        }
        printArrayListMetadata(list);
    }

    public static void printArrayListMetadata(ArrayList<Integer> list) {
        System.out.print("- ArrayList Metadata: ");
        if ( list.size() > 0 ) {
            System.out.print("(size = " + list.size() + ") ");
            System.out.print("(first: " + list.get(0) + ") ");
            System.out.print(" (last: " + list.get(list.size() - 1) + ")");
        } else {
            System.out.print("(size: 0) ");
            System.out.print("(first: dne) ");
            System.out.print("(last: dne) ");
        }

        System.out.println("\n");
    }

    public static void createDeleteLinkedList(int count) {
        LinkedList<Integer> list = createLinkedListOfInts(count);
        deleteLinkedListOfInts(list);
    }

    public static LinkedList<Integer> createLinkedListOfInts(int count) {
        System.out.println("Creating Linked List of Integers...");
        LinkedList<Integer> list = new LinkedList<>();
        for ( int i = 0; i < count; i++ ) {
            list.add(getRandInt());
        }
        printLinkedListMetadata(list);
        return list;
    }

    public static void deleteLinkedListOfInts(LinkedList<Integer> list) {
        System.out.println("Deleting Linked List of Integers...");
        for ( int i = list.size() - 1; i >= 0; i-- ) {
            list.remove(i);
        }
        printLinkedListMetadata(list);
    }

    public static void printLinkedListMetadata(LinkedList<Integer> list) {
        System.out.print("- LinkedList Metadata: ");
        if ( list.size() > 0 ) {
            System.out.print("(size = " + list.size() + ") ");
            System.out.print("(first: " + list.get(0) + ") ");
            System.out.print(" (last: " + list.get(list.size() - 1) + ")");
        } else {
            System.out.print("(size: 0) ");
            System.out.print("(first: dne) ");
            System.out.print("(last: dne) ");
        }

        System.out.println("\n");
    }

    public static void createDeleteHashTable(int count) {
        Hashtable<Integer, Integer> list = createHashTableOfInts(count);
        deleteHashTableOfInts(list);
    }

    public static Hashtable<Integer, Integer> createHashTableOfInts(int count) {
        System.out.println("Creating Hashtable of Integers...");
        Hashtable<Integer, Integer> list = new Hashtable<>();
        for ( int i = 0; i < count; i++ ) {
            list.put(i, getRandInt());
        }
        printHashTableMetadata(list);
        return list;
    }

    public static void deleteHashTableOfInts(Hashtable<Integer, Integer> list) {
        System.out.println("Deleting Linked List of Integers...");
        for ( int i = list.size() - 1; i >= 0; i-- ) {
            list.remove(i);
        }
        printHashTableMetadata(list);
    }

    public static void printHashTableMetadata(Hashtable<Integer, Integer> list) {
        System.out.print("- Hashtable Metadata: ");
        if ( list.size() > 0 ) {
            System.out.print("(size = " + list.size() + ") ");
            System.out.print("(first: " + list.get(0) + ") ");
            System.out.print(" (last: " + list.get(list.size() - 1) + ")");
        } else {
            System.out.print("(size: 0) ");
            System.out.print("(first: dne) ");
            System.out.print("(last: dne) ");
        }

        System.out.println("\n");
    }
}

