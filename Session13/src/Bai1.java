import java.util.ArrayList;
import java.util.Iterator;

public class Bai1 {
    public static void main(String[] args) {
        ArrayList<Double> temps = new ArrayList<Double>();

        temps.add(36.5);
        temps.add(40.2);
        temps.add(37.0);
        temps.add(12.5);
        temps.add(39.8);
        temps.add(99.9);
        temps.add(36.8);

        System.out.println("Danh sách ban đầu: " + temps);

        Iterator<Double> iterator = temps.iterator();
        while (iterator.hasNext()) {
            Double temp = iterator.next();
            if (temp < 34.0 || temp > 42.0) {
                iterator.remove();
            }
        }

        double sum = 0;
        for (Double temp : temps) {
            sum += temp;
        }

        double average = temps.isEmpty() ? 0 : sum / temps.size();

        System.out.println("Danh sách sau khi lọc: " + temps);
        System.out.printf("Nhiệt độ trung bình: %.2f", average);
    }
}