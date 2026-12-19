import java.util.*;


public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int[] c = new int[256];
        Arrays.fill(c,0);
        int ans=0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if(c[ch]>0){
                ans+=1;
            }
            c[ch]++;
        }
        System.out.println(ans);


    }
}
