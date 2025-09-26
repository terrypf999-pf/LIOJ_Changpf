import java.util.Scanner;

public class L1003 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int arr_size = input.nextInt();

        String[] arr = new String[arr_size];
        StringBuilder str1 = new StringBuilder();
        StringBuilder str2 = new StringBuilder();

        input.nextLine();

        for (int i = 0; i < arr_size; i++)
        {
            //System.out.println(i);
            arr[i] = input.nextLine();
            str1.append(arr[i]);
            //System.out.println(str1);
        }

        int arr_size2 = input.nextInt();
        //input.nextLine();
        int[] arr2 = new int[arr_size2];

        for (int j = 0; j < arr_size2; j++)
        {
            //System.out.println(j);
            arr2[j] = input.nextInt();
            //input.nextLine();
            str2.append(str1.charAt(arr2[j]-1));
        }
        System.out.println(str2);

    }
}