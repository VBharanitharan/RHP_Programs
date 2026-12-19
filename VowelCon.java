import java.util.*;

public class VowelCon {
    private static boolean isVow(char ch) {
        return "aeiouAEIOU".indexOf(ch) != -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int n = s.length();
        long ans = 0;
        int sum = 0;
        HashMap<Integer, Integer> hm = new HashMap<>();
        hm.put(0, 1);

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (isVow(ch)) {
                sum += 1;
            } else if (Character.isLetter(ch)) {
                sum -= 1;
            }
            ans += hm.getOrDefault(sum, 0);
            hm.put(sum, hm.getOrDefault(sum, 0) + 1);
        }

        System.out.println(ans);
    }
}
