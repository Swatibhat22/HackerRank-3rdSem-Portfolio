import java.util.*;

public class Solution {

    public static List<Integer> matchingStrings(List<String> stringList, List<String> queries) {

        Map<String, Integer> map = new HashMap<>();

        for (String str : stringList) {

            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        List<Integer> result = new ArrayList<>();

        for (String query : queries) {

            result.add(map.getOrDefault(query, 0));
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        List<String> stringList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            stringList.add(sc.next());
        }

        int q = sc.nextInt();

        List<String> queries = new ArrayList<>();

        for (int i = 0; i < q; i++) {
            queries.add(sc.next());
        }

        List<Integer> result = matchingStrings(stringList, queries);

        for (int value : result) {
            System.out.println(value);
        }

        sc.close();
    }
}