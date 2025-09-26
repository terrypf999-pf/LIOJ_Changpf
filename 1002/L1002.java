import java.util.Scanner;
public class L1002 {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);

        while (in.hasNextLine()) {
            int a=in.nextInt();
            int b=in.nextInt();
            if (a == 0 && b ==0) {
                break;
            }
            if (a >b) {
            System.out.println(a);}
            else {
                System.out.println(b);
            }

            }
        }
    }


