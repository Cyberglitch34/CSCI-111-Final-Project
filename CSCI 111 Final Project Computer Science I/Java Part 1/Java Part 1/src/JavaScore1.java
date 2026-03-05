/* JavaScore1.java
 * program that calculates average, minimum, and maximum of user's test scores
 * users enter input to the keyboard and output is displayed back to the screen
 * for CSCI 111
 * last edited April 16, 2023 by M. Nguyen
 */
import java.util.Scanner;
public class JavaScore1 { public static void main(String[] args) {
    //Input Variables
    int i;
    double [] score  = new double [5];
// This code asks score from user input on keyboard ******************************************
    Scanner keyboard = new Scanner(System.in);
    for (i = 0; i < 5; i++)
    {
        System.out.print ("Enter score Number " +(i+1) +" : ");
        score [i] = keyboard.nextDouble();

        // Output
        System.out.println("Your score is "+ score[i]);

    }
    keyboard.close(); //close keyboard stream
// end Asking for scores *********************************************************************

// Processing input data to calculate average, maximum, and minimum******************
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
// end Processing **********************************************************************

// Print the Results to Screen***********************
    System.out.println("Your five scores are: " + score[0] +", " + score[1]+ ", " + score[2] + ", " + score[3]+ ", " + score[4] );
    System.out.println("Your score average is : " + average);
    System.out.println("The highest score is: " + maximum);
    System.out.println("The lowest score is: " + minimum);
// end of Printing***********************************

} // end main
} // end Main Class

