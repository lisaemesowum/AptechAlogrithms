package AptechAlogrithms;

import java.util.Scanner;

public class AlgorithmsTask {
public static void main(String[] args){
int[] singledaydisc = getUserInt();    //the user input
    Highestsingleday(singledaydisc);
//============================NO1======================================================================================

//    ===========================No2===========================================================================================

int[] deliverOrder = deliveries();
    refineryPlant((deliverOrder));  //culate total and alert



//==============================================================================================================================
int[] dailyRECORD =  recordCar();
    counts(dailyRECORD);





//    ===============================================================================================================================






//    =========================================================================================================




//    ======================================================================================================================
    int[] cal =  monitors();
    yieldbags(cal);



//    ===============================================================================================================================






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
//this finds the daily discoveries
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
    System.out.println("Highest Discovery: " + highest + "barrels at position: " + index);

    return highest;
}


//n02
//=================================================================================================================================
//    2. At CoastalRefine Ltd, trucks deliver crude oil daily to the refinery plant. The plant logs the
//    liters delivered each day. However, due to increased truck arrivals, management wants to
//    calculate the total liters received over the last week to check whether the refinery has exceeded
//    its capacity. The list of deliveries is stored in the system as sequential numbers, but the report
//    generation system needs an automatic total calculation. If the sum exceeds 10,000 liters, an alert
//    should be raised for immediate storage adjustment. The system must handle any length of
//    delivery history, not just a week’s worth, and still return both the total and the alert status if
//    triggered. You are tasked with writing the function.
//    Input Example:
//            [1200, 1800, 1500, 2000, 1750, 1400, 1650]
//    Expected Output:
//    Total delivered: 11300 liters   ALERT: Capacity Exceeded!

    //this is inpute of the user
    public static int[] deliveries(){
        System.out.println("enter the deliveries");
        Scanner input = new Scanner(System.in);
        int count = input.nextInt();

         int[] week = new int[count];
        //loop
        for(int i = 0; i < count; i++){
            System.out.println("Liters delivered each day "+ (i + 1) + ":");
            week[i] = input.nextInt();
        }
        return week;
    }

    //method for the count and alert
    public static int refineryPlant( int[] total){
//    int count = 0;
    int sum = 0;

    //for sum all delivers
    for(int i = 0; i < total.length; i++){
      sum += total[i];
    }
        System.out.println("Total delivered: " +  sum + " liters");
        if(sum > 10000){
            System.out.println("ALERT: Capacity Exceeded!");
        }else{
            System.out.println("capacity within limit");
        }
        return sum;
    }







//  =============================================================================================================================================================
//3. A car parts manufacturing plant records the number of defective parts detected in each
//    inspection shift. Management wants a summary that lists only the shifts where defects exceed 5.
//    The input is a daily record of defect counts. Your function should return only the counts that
//    exceed the limit, preserving the original order.
//    Input Example:
//            [2, 8, 1, 0, 6, 7, 3, 9, 5]
//    Expected Output:
//           [8, 6, 7, 9]

//not correct redo
public static int[] recordCar(){
    System.out.println("summary of list ");

    Scanner input = new Scanner(System.in);
    int count = input.nextInt();

    int[] record = new int [count];
    //loop
    for(int i = 0; i < count; i++){
        System.out.println("List " + (i + 1) +":");
         record[i] = input.nextInt();
    }
    return record;

}
    public static int counts(int[] defect){
    int count = 0;
        System.out.println("record counts" + count );
        if(count > 5){
            System.out.println("exceed the limit");
        }else{
            System.out.println("exceed");
        }
        return count;
    }































//    ===========================================================================================================================
//    4. A hospital pharmacy monitors daily drug consumption for several medicines. Each medicine’s
//    consumption is recorded for a week. The hospital wants to detect if any medicine had zero
//    consumption for two consecutive days, which might indicate stock shortage or reporting error.
//    Your function should scan the dataset and flag all such medicines.
//    Input Example:
//            [[5, 0, 0, 4, 6, 5, 4], [3, 1, 0, 2, 0, 1, 2], [0, 0, 0, 0, 0, 0, 0]]
//    Expected Output:
//            [ [5, 0, 0, 4, 6, 5, 4], [0, 0, 0, 0, 0, 0, 0] ]

































//    =========================================================================================================================================================
//    5. . A city bus company records the daily number of passengers for each bus route. Due to
//    complaints about overcrowding, management wants to know which routes exceed 100
//    passengers per day on average. The input data contains each route’s daily passenger counts. Your
//    function should return a list of route averages that meet or exceed 100, rounded to the nearest
//    whole number.
//    Input Example:
//            [[80, 90, 120], [105, 110, 115], [70, 85, 95], [130, 140, 125]]
//    Expected Output:
//            [119, 113, 132]












































//    ===========================================================================================
//6.  An agricultural research institute monitors the daily yield of maize from various farms. Each
//    farm submits the number of bags harvested each day, and the central database stores them in
//    chronological order. However, due to weather changes, they want to identify the lowest yield day
//for analysis. The function must return the minimum value in the dataset along with the day index
//    it occurred. The institute plans to run this calculation every month, so the solution must adapt to
//    any dataset size.
//    Input Example:
//            [45, 60, 38, 55, 70, 42, 39, 48]
//    Expected Output:
//    Lowest yield: 38 bags on day 2


public static int[] monitors(){


    System.out.println("farm Submits");
    Scanner input = new Scanner(System.in);
    int count = input.nextInt();

    int[] bags = new int [count];
    //loop
    for(int i =0; i < count; i++){
        System.out.println("bags harvested each day "+ (i + 1) + ":");
        bags[i] = input.nextInt();
    }
    return  bags;

}

public static int yieldbags(int[] dataset){
    int minimum = dataset[0];  //assume first day is minimum
    int index = 0;              //store in index
    //loop
    for(int i = 1; i < dataset.length; i++){
        if(dataset[i] < minimum){
            minimum = dataset[i];
            index=i;
        }
    }
    System.out.println("loweest Yield: " + minimum + " bags on day" + index);
    return  minimum;
}


















































//    ============================================================================================================================
//    7. A health NGO collects daily blood pressure readings from volunteers in rural communities.
//    The readings are recorded as pairs of systolic and diastolic values in sequence. However, they
//    want to find all readings where systolic pressure exceeds 140 (indicating hypertension). Your
//    function should scan through the dataset and return only those readings that meet the condition.
//    The NGO also insists that the function works even if hundreds of readings are added later
//    without any modification. The results will be used to schedule follow-up medical visits.
//    Input Example:
//            [[120, 80], [150, 95], [138, 85], [145, 92], [160, 100]]
//    Expected Output:
//            [ [150, 95], [145, 92], [160, 100] ]





















}
