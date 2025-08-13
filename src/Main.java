import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        String[][] fines = {{"128km","135km","139km"},{"155km","129km","175km"},{"129km","130km","185km"},{"195km","155km","221km"}};
        String[] months = {"JAN", "FEB", "MAR"};
        String[] cities = {"JHB", "DBN", "CTN", "PE"};

        System.out.println("*************************");
        System.out.println("Speeding Fines Report");
        System.out.println("*************************");
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t");

        for(int i = 0;i< months.length ; i++){
            System.out.println(months[i]+"\t\t\t");
        }
        System.out.println();
        for(int j=0;j<cities.length;j++) {
            System.out.println(cities[j]);
            for (int t=0;t< fines.length;t++){
                System.out.println("\t\t\t\t\t\t"+fines[j][t]);
            }
            System.out.println();
        }
        for(int m=0;m< fines.length;m++) {
        }
        }
    }

