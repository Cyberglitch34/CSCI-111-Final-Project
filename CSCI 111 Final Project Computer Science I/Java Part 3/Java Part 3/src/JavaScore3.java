/* ScoreCalculator.java
 * program that calculates average, highest, lowest of user's test scores
 * the test scores are in a file called scores.txt
 * and output will be written in the file scoresout.txt
 * for CSCI 111
 * last edited April 17, 2023 by M. Nguyen
 */

import java.util.Scanner;
public class JavaScore3 {
    public static void main(String[] args) throws Exception {
        //Input Variables
        int i;
        double [] score  = new double [5];
// This part calls the readfile method to read the scores
        readfile(score);

// Processing input data to calculate average, maximum, and minimum
        // This part calls the method to find average of scores.
        double avg = average(score);

        // This part calls the method to find the lowest score
        double lowest = minimum(score);

        // This part calls the method to find the highest score
        double highest = maximum(score);
// end Processing
// This part calls the method printreport to print outputs
        printreport(score,avg,highest,lowest);
    } // end main
    // This method finds the average of an array
    public static double average(double[] score){
        double sum = 0;  //initialize sum
        double average;

        for(int i= 0; i < score.length ; i++)
            sum = sum + score[i];
        average = sum/ score.length;
        return average;

    } // end Average
    // This method finds the minimum of an array
    public static double minimum(double [] score){
        double minimum = score[0];

        for( int i= 1; i < score.length ; i++)
            if ( score[i] < minimum )
                minimum = score[i];
        return minimum;

    } // end of minimum
    // This method finds the maximum of an array
    public static double maximum(double [] score){
        double maximum = score[0];

        for( int i= 1; i < score.length ; i++)
            if ( score[i] > maximum )
                maximum = score[i];
        return maximum;
    } // end of maximum

    // This method will read the data file
    public static void readfile(double[] score) throws Exception {
        // Create a File class object x and give it the name of the file to read
        java.io.File x = new java.io.File("scores.txt");
        // Create a Scanner named y to read the input stream from the file x
        Scanner y = new Scanner(x);
        // Reading file begins
        System.out.println("Reading scores.txt begin.");
        // Read input scores from text file
        for (int i = 0; i < 5; i++)
            score [i] =y.nextDouble();
        // Reading finished
        System.out.println("Reading completed.\n");
        // Close the input data stream and associated file
        y.close();
    } // end of readfile

    // This method will print the results to an output file called "scoresout.txt"
    public static void printreport(double[] score, double avg, double highest, double lowest) throws Exception {
        // create a File class object and give the file the name hello.txt
        java.io.File xw = new java.io.File("scoresout.txt");
        // Create a PrintWriter text output stream and link it to the file x
        java.io.PrintWriter yw = new java.io.PrintWriter(xw);

        // Print the Results to Screen************************
        yw.println("Your five scores are: " + score[0] +", " + score[1]+ ", " + score[2] + ", " + score[3]+ ", " + score[4] );
        yw.println("Your score average is : " + avg);
        yw.println("The highest score is: " + highest);
        yw.println("The lowest score is: " + lowest);

        // end of Printing***********************************

        // close the data stream and associated file
        yw.close();
        // Tell user to open file
        System.out.println("Open the file scoresout.txt to see the result.\n");
    } // end of printreport
} // end Score calculator class
