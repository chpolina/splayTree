import java.io.BufferedReader;
import java.io.FileReader;

public class Statistic {
    public static void analyze(String file) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line = br.readLine();
        long sumTime = 0;
        long sumOps = 0;
        int count = 0;

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            long time = Long.parseLong(parts[1]);
            long ops = Long.parseLong(parts[2]);

            sumTime += time;
            sumOps += ops;
            count++;
        }
        br.close();

        System.out.println("Файл: " + file);
        System.out.println("Среднее время: " + ((double) sumTime / count));
        System.out.println("Среднее количество операций: " + ((double) sumOps / count) + "\n");
    }

    public static void main(String[] args) throws Exception {
        analyze("insert.csv");
        analyze("search.csv");
        analyze("delete.csv");
    }
}

