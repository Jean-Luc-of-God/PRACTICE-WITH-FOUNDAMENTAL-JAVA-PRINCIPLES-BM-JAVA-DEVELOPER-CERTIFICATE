package  Learn_Try_and_Catch_with_FinallyBlock;

import java.util.InputMismatchException;
import java.util.Scanner;

public class  ExperimentingWithTryAndCatch{
    public static void main(String[] args) {
        System.out.println("Am trying to see if this try and catch can do");
        System.out.println("---------------------------------------------");
        Scanner sc=new Scanner(System.in);
        boolean iterator=true;
        int age=0;

        //Looping until exit is placed
        while(iterator){
            try{

                System.out.print("Enter your age: ");
                age=sc.nextInt();

                System.out.println("Successfully entered the required type! Thank you...");
                System.out.println("Your age is: "+age);
                iterator=false;

            }catch(InputMismatchException e){
                System.out.println("The input entered doesn't match the required type: "+e.getMessage());
                sc.nextLine();

            }



        }
        sc.close();


    }
        }

        /*
================================================================================
    REPORT: Experimenting With Try-Catch and Scanner Input Validation
================================================================================

Objective:
----------
The purpose of this program was to explore Java's exception handling using
`try-catch` blocks, specifically to handle user input errors when an integer
was expected. The goal was to create a robust input mechanism that would
prevent the program from crashing if invalid data (e.g., letters) was entered.

Process and Challenges:
-----------------------
1. Initially, the program attempted to read an integer using Scanner's
   `nextInt()` method inside a `try` block. When the user entered invalid
   input (letters instead of a number), an `InputMismatchException` was
   thrown.

2. Early attempts placed `sc.nextLine()` in the wrong location, and/or tried
   to close the scanner inside the loop. This caused two issues:
   - Invalid input remained in the buffer, causing an infinite loop.
   - Closing the scanner inside the loop prevented further input, breaking
     the program.

3. Through iterative testing and guidance, the solution was refined:
   - `try-catch` correctly handled invalid inputs.
   - `sc.nextLine()` was moved inside the `catch` block to clear the buffer
     after a failed input attempt.
   - The scanner was closed **once after the loop**, ensuring safe resource
     management without affecting input collection.

Outcome:
--------
- The program now successfully:
   - Prompts the user for their age until valid integer input is provided.
   - Handles invalid input gracefully with a clear error message.
   - Exits the loop properly once valid input is received.
   - Closes the scanner safely after all input operations are complete.

Lessons Learned:
----------------
- The `catch` block allows the program to recover from specific exceptions
  without crashing.
- Any input left in the scanner buffer after an invalid attempt must be
  cleared to avoid infinite loops.
- The `finally` block runs every time, but resource cleanup (like closing
  Scanner) should be placed carefully, especially when looping for input.

This session highlighted the importance of **understanding control flow** in
exception handling, and how small adjustments (like the placement of
`sc.nextLine()`) can completely change program behavior.

================================================================================
*/
