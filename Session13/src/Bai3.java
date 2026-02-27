import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Bai3 {
    public static <T> List<T> findCommonPatients(List<T> listA, List<T> listB) {
        List<T> commonPatients = new ArrayList<>();
        for (T patient : listA) {
            if (listB.contains(patient)) {
                commonPatients.add(patient);
            }
        }
        return commonPatients;
    }

    public static void main(String[] args) {
        ArrayList<Integer> listA1 = new ArrayList<Integer>();
        listA1.add(101);
        listA1.add(102);
        listA1.add(105);

        ArrayList<Integer> listB1 = new ArrayList<Integer>();
        listB1.add(102);
        listB1.add(105);
        listB1.add(108);

        List<Integer> result1 = findCommonPatients(listA1, listB1);
        System.out.println("Test Case 1 Output: " + result1);

        ArrayList<String> listA2 = new ArrayList<String>();
        listA2.add("DN01");
        listA2.add("DN02");
        listA2.add("DN03");

        ArrayList<String> listB2 = new ArrayList<String>();
        listB2.add("DN02");
        listB2.add("DN04");

        List<String> result2 = findCommonPatients(listA2, listB2);
        System.out.println("Test Case 2 Output: " + result2);
    }
}