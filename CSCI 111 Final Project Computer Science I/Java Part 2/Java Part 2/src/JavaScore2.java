/* JavaScore2.java
 * program that calculates average, highest, lowest of user's test scores
 * the test scores are in a file called scores.txt
 * and output will be written in the file scoresout.txt
 * for CSCI 111
 * last edited April 17, 2023 by M. Nguyen
 */
import java.util.Scanner;

public class JavaScore2 {
    public static void main(String[] args) throws Exception {
        //Input Variables
        int i;
        double [] score  = new double [5];
// This part reads scores from "scores.text" from the project folder *****************************************
        // Create a File class object x and give it the name of the file to read
        java.io.File x = new java.io.File("scores.txt");
        // Create a Scanner named y to read the input stream from the file x
        Scanner y = new Scanner(x);
        // Reading file begins
        System.out.println("Reading scores.txt begin.");
        // Read input scores from text file
        for (i = 0; i < 5; i++)
            score [i] =y.nextDouble();
        // Reading finished
        System.out.println("Reading completed.\n");
        // Close the input data stream and associated file
        y.close();

// Processing input data to calculate average, maximum, and minimum******************/
        // This parts calculates the sum and average of the array.
        double sum = 0;  //initialize sum
        double average;

        for(i= 0; i < score.length ; i++)
            sum = sum + score[i];
        average = sum/ score.length;

        // This part calculates the minimum
        double minimum;
        minimum = score[0];
        for( i= 1; i < score.length ; i++)
            if ( score[i] < minimum )
                minimum = score[i];

        // This part calculates the maximum
        double maximum;
        maximum = score[0];
        for( i= 1; i < score.length ; i++)
            if ( score[i] > maximum )
                maximum = score[i];
// end Processing ***********************************************************************/

// Output Results to scoresout.txt
        // create a File class object and give the file the name hello.txt
        java.io.File xw = new java.io.File("scoresout.txt");
        // Create a PrintWriter text output stream and link it to the file x
        java.io.PrintWriter yw = new java.io.PrintWriter(xw);

        // Print the Results to Screen**********************************************/
        yw.println("Your five scores are: " + score[0] +", " + score[1]+ ", " + score[2] + ", " + score[3]+ ", " + score[4] );
        yw.println("Your score average is : " + average);
        yw.println("The highest score is: " + maximum);
        yw.println("The lowest score is: " + minimum);

        // end of Printing**********************************************************/

        // close the data stream and associated file
        yw.close();
        // Tell user to open file
        System.out.println("Open the file scoresout.txt to see the result.\n");
    } // end main
} // end Main Class



