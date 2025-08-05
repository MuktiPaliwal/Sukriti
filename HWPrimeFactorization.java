public class HWPrimeFactorization {
    public static void main(String[] args) {
        //number youre prime factorizing
        int x = 36;

        for (int i =2; i<=x/2; i++) {

            //check if its a factor
            if (x%i==0) {
                //check if its prime
                int flag = 0;
                for (int j = 2; j<=i/2; j++) {
                    if (i%j==0) {
                       flag=1;
                       break;
                    }
                }
                if (flag==0) {
                    System.out.println(i);
                }
            }
        }
    }
}