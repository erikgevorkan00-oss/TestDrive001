import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scan=new Scanner(System.in);
        String numbers=scan.nextLine();
        String[][] leters={
                {},
                {"a","b","c"},
                {"d","e","f"},
                {"g","h","i"},
                {"j","k","l"},
                {"m","n","o"},
                {"p","q","r","s"},
                {"t","u","v"},
                {"w","x","y","z"}
        };
        int n=0;
        int number;
        int number2;
        ArrayList<String> leters_pair=new ArrayList<>();
        while(n<numbers.length()){
            number =Integer.parseInt(String.valueOf(numbers.charAt(n)));
            System.out.println("Вызов");
            for(short i=0;i<leters[number].length;i++){
                if(numbers.length()>1 && numbers.length()!=n+2){
                    number2=Integer.parseInt(String.valueOf(numbers.charAt(n+1)));
                    for(short i1=0;i1<leters[number2].length;i1++){

                    }
                }
            }

            n=n+1;



        }
        for(short i=0;i<leters_pair.toArray().length;i++){
            System.out.println(leters_pair.get(i));
        }

    }
}
//leters_pair.add(leters[number][0]+leters[number][1]);
//                leters_pair.add(leters[number][0]+leters[number][2]);
//                leters_pair.add(leters[number][0]+leters[number][3]);
//                leters_pair.add(leters[number][1]+leters[number][2]);
//                leters_pair.add(leters[number][1]+leters[number][3]);
//                leters_pair.add(leters[number][2]+leters[number][3]);
//                leters_pair.add(leters[number][1]+leters[number][0]);
//                leters_pair.add(leters[number][2]+leters[number][0]);
//                leters_pair.add(leters[number][3]+leters[number][0]);
//                leters_pair.add(leters[number][2]+leters[number][1]);
//                leters_pair.add(leters[number][3]+leters[number][1]);
//                leters_pair.add(leters[number][3]+leters[number][2]);
//n++;
