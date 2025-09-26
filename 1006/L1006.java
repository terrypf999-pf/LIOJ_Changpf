import java.util.Scanner;
import java.util.ArrayList;
import java.util.Iterator;

public class L1006 {

    public static ArrayList<int[]> group1number(int N) {
        ArrayList<int[]> result = new ArrayList<>();
        for (int i = 1; i <= N; i += 2) {
            if (i + 2 <= N) {
                result.add(new int[]{i, i + 2});
            }
        }
        return result;
    }

    public static ArrayList<int[]> group2number(int N) {
        ArrayList<int[]> result = new ArrayList<>();
        for (int i = 2; i <= N; i += 2) {
            if (i + 2 <= N) {
                result.add(new int[]{i, i + 2});
            }
        }
        return result;
    }

    public static ArrayList<int[]> group12number(int N) {
        ArrayList<int[]> result = new ArrayList<>();
        for (int i = 1; i <= N; i += 2) {
            if (i + 1 <= N) {
                result.add(new int[]{i, i + 1});
            }
        }
        return result;
    }


    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int table_num;
        int occ_num;
        int occ_table_num;
        int last_tables;

        while(true)
        {
            table_num = input.nextInt();
            if (table_num% 2 == 0) {
                if (table_num <= 30) {
                    break;
                } else {
                    System.out.println("No more than 30!");
                }
            }
            else {
                System.out.println("Only even numbers!");
            }
        }

        while(true){
            occ_num = input.nextInt();
            if (occ_num <= table_num){
                break;
            }
            else {
                System.out.println("Cannot be greater than the total!");
            }
        }

        ArrayList<int[]> oddnum = group1number(table_num);
        ArrayList<int[]> evennum = group2number(table_num);
        ArrayList<int[]> oddevennum = group12number(table_num);



        for(int i =0; i < occ_num; i++)
        {
            occ_table_num = input.nextInt();
            while(true){
                if (occ_table_num <= table_num)
                {break;}
                else
                {System.out.println("Error Numbers");}
            }

            Iterator<int[]> itodd = oddnum.iterator();
            Iterator<int[]> iteven = evennum.iterator();
            Iterator<int[]> itoddeven = oddevennum.iterator();

            while (itodd.hasNext()) {
                int[] pairodd = itodd.next();
                if (pairodd[0] == occ_table_num || pairodd[1] == occ_table_num) {
                    itodd.remove();
                }
            }
            while (iteven.hasNext()) {
                int[] paireven = iteven.next();
                if (paireven[0] == occ_table_num || paireven[1] == occ_table_num) {
                    iteven.remove();
                }
            }
            while (itoddeven.hasNext()) {
                int[] pairoddeven = itoddeven.next();
                if (pairoddeven[0] == occ_table_num || pairoddeven[1] == occ_table_num) {
                    itoddeven.remove();
                }
            }
        }

        last_tables = oddnum.size();
        last_tables += evennum.size();
        last_tables += oddevennum.size();

        // for (int[] pair1 : oddnum) {
        //     System.out.println("(" + pair1[0] + ", " + pair1[1] + ")");
        // }
        //
        // for (int[] pair2 : evennum) {
        //     System.out.println("(" + pair2[0] + ", " + pair2[1] + ")");
        // }
        //
        // for (int[] pair12 : oddevennum) {
        //     System.out.println("(" + pair12[0] + ", " + pair12[1] + ")");
        // }
        System.out.println(last_tables);
    }

}