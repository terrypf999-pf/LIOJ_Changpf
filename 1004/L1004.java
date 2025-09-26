import java.math.BigInteger;
import java.util.Scanner;

public class L1004{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        int intimes = input.nextInt();

        input.nextLine();

        for(int i =0; i < intimes; i++) {
            String a = input.next();
            String b = input.next();
            int c = input.nextInt();

            BigInteger a1 = new BigInteger(a);
            BigInteger b1 = new BigInteger(b);

            int result = a1.compareTo(b1);

            if (c == 1)
            {
                if (result > 0) {
                    System.out.println("A");
                } else if (result < 0) {
                    System.out.println("B");
                } else {
                    System.out.println("DRAW");
                }
            } else if (c == -1) {
                if (result > 0) {
                    System.out.println("B");
                } else if (result < 0) {
                    System.out.println("A");
                } else {
                    System.out.println("DRAW");
                }
            }

        }
    }

}