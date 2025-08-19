package AptechAlogrithms;

import javax.crypto.spec.PSource;
import java.util.Scanner;

public class AlgorithmsTask {
public static void main(String[] args){
int[] singledaydisc = getUserInt();    //the user input
    Highestsingleday(singledaydisc);








}
//1.  The GeoDrill company has been sending exploration teams to 10 different offshore sites over
//    the last 6 months. Each site produces a daily report containing the number of barrels found
//    during survey operations. However, the reports are scattered, with numbers coming in random
//    order and sometimes multiple days for the same site in a row. The company’s new analytics
//    manager wants you to process the raw numbers and determine which site had the highest
//    single-day discovery. The management emphasizes that the solution should be dynamic   in case
//    the number of sites changes or more daily numbers are added. You are not allowed to hardcode
//    values, and the calculation must work with any list of numbers received. The result should
//    display the maximum barrels found in a single day and the site index (position in the dataset)
//    where this occurred. This will be used to quickly identify which exploration area has the most
//    promising reserves.
//    Input Example:
//            [300, 450, 120, 800, 540, 760, 310, 900, 500, 620] Expected Output:
//    Highest discovery: 900 barrels at position 7

public static int[] getUserInt(){
    Scanner input = new Scanner(System.in);
    System.out.println("Enter daily reports: ");    //adding the number of reports like 10
   int count = input.nextInt();

    int[] singledaydisc = new int[count];

   //loop through the raw number will input
    for (int i = 0; i < count; i++) {   //this will loop through till the number 10 is done;
        System.out.print("Enter barrels for day " + (i + 1) + ": ");   //this counts the days like day 1 day 2 etc
        singledaydisc[i] = input.nextInt();
    }
    return singledaydisc;
}
public static int  Highestsingleday(int[] discovery){
// int numbers = new int[];
 int highest =  discovery[0];
int index = 0;

 //loop through
    for(int i = 0; i <  discovery.length; i++){
        if(discovery[i] > highest){
            highest = discovery[i];
            index = i;
        }
    }
    System.out.println("Highest Discovery: " + highest + "barrels at position:" + index);

    return highest;
}
}
