import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.security.spec.RSAOtherPrimeInfo;
import java.util.Scanner;

public class L1005 {

    public static int SUMVALUS(int s_value){
        if (s_value <= 1) {
            return 0;
        }
        int sum_result = 1;
        for (int i = 2; i <= s_value / 2; i++) {
            if (s_value % i == 0) {
                sum_result += i;
            }
        }
        return sum_result;

    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        while (input.hasNextLine()) {
            int value_boy = input.nextInt();
            int result_boy = SUMVALUS(value_boy);
            int result_girl = SUMVALUS(result_boy);

            if (value_boy == 0){
                break;
            }
            else
            {
                if (result_girl == value_boy)
                {
                    System.out.println(result_boy);
                }
                else
                {
                    System.out.println("QQ");
                }
            }

        }
    }
}