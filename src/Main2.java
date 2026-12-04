//import java.util.ArrayList;
//import java.util.Scanner;
//
//public class Main2 {
//    import java.util.ArrayList;
//import java.util.Scanner;
//
//    public class Main {
//        static void main() {
//            Scanner scan=new Scanner(System.in);
//            String numbers=scan.nextLine();
//            String[][] leters={
//                    {},
//                    {"a","b","c"},
//                    {"d","e","f"},
//                    {"g","h","i"},
//                    {"j","k","l"},
//                    {"m","n","o"},
//                    {"p","q","r","s"},
//                    {"t","u","v"},
//                    {"w","x","y","z"}
//            };
//            int n=0;
//            ArrayList<String> leters_pair=new ArrayList<>();
//            while(n<numbers.length()){
//                int number =Integer.parseInt(String.valueOf(numbers.charAt(n)));
//                if(leters[number].length==3){
//                    leters_pair.add(leters[number][0]+leters[number][1]);
//                    leters_pair.add(leters[number][0]+leters[number][2]);
//                    leters_pair.add(leters[number][1]+leters[number][2]);
//                    leters_pair.add(leters[number][1]+leters[number][0]);
//                    leters_pair.add(leters[number][2]+leters[number][0]);
//                    leters_pair.add(leters[number][2]+leters[number][1]);
//                    n++;
//
//                }
//                else{
//                    for(short i=0;i<leters[number].length;i++){
//                        for(short i1=0;i1<leters[number].length;i1++){
//                            if(i!=i1){
//                                leters_pair.add(leters[number][i]+leters[number][i1]);
//                            }
//                        }
//                    }
//                    n++;
//                }
//                for(short i=0;i<leters[number].length;i++){
//                    for(short i1=0;i<leters[number+1].length;i++){
//                        leters_pair.add(leters[number])
//                    }
//                }
//
//            }
//
//            for(short i=0;i<leters_pair.toArray().length;i++){
//                System.out.println(leters_pair.get(i));
//            }
//
//        }
//    }
//}
