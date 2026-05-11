import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) throws IOException {
        SplayTree tree = new SplayTree();
        Random random = new Random();
        int[] data = new int[10_000];
        Set<Integer> used = new HashSet<>();

        int index = 0;
        while (index < 10_000) {
            int value = random.nextInt(100_000);
            if (used.add(value)) {
                data[index] = value;
                index++;
            }
        }

        List<Integer> indexes = new ArrayList<>();
        for (int i = 0; i < 10_000; i++) {
            indexes.add(i);
        }
        Collections.shuffle(indexes);

        BufferedWriter insertWriter =
                new BufferedWriter(new FileWriter("insert.csv"));

        BufferedWriter searchWriter =
                new BufferedWriter(new FileWriter("search.csv"));

        BufferedWriter deleteWriter =
                new BufferedWriter(new FileWriter("delete.csv"));
        insertWriter.write("value,time_ns,operations\n");
        searchWriter.write("value,time_ns,operations\n");
        deleteWriter.write("value,time_ns,operations\n");

        for (int i = 0; i < 10_000; i++) {
            int value = data[i];
            tree.resetOperations();
            long start = System.nanoTime();
            tree.insert(value);
            long end = System.nanoTime();
            long time = end - start;
            insertWriter.write(value + "," + time + "," + tree.getOperations() + "\n");
        }

        for (int i = 0; i < 100; i++) {
            int value = data[indexes.get(i)];
            tree.resetOperations();
            long start = System.nanoTime();
            tree.search(value);
            long end = System.nanoTime();
            long time = end - start;
            searchWriter.write(value + "," + time + "," + tree.getOperations() + "\n");
        }

        for (int i = 100; i < 1100; i++) {
            int value = data[indexes.get(i)];
            tree.resetOperations();
            long start = System.nanoTime();
            tree.delete(value);
            long end = System.nanoTime();
            long time = end - start;
            deleteWriter.write(value + "," + time + "," + tree.getOperations() + "\n");
        }
        insertWriter.close();
        searchWriter.close();
        deleteWriter.close();
    }
}
