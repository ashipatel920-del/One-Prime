import java.util.Scanner;
public class problemH {
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        long n = sc.nextLong();
 
        int isprime = 1;
 
        if(n <= 1)
        {
            isprime = 0;
        }
 
        for(long i = 2; i < n; i++)
        {
            if(n % i == 0)
            {
                isprime = 0;
            }
        }
 
        if(isprime == 1)
            System.out.println("YES");
        else
            System.out.println("NO");
    }
}

