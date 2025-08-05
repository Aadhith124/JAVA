import java.util.*;
public class DSA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer,Integer> val = new HashMap<>();
        Integer n=2;      
        int a = sc.nextInt();
        while(n>0){
        for(int i=0;i<a;i++){
            val.put(i,i*2);
            n = n-1;
        }
    }
    System.out.println(val);
    }
    
}
