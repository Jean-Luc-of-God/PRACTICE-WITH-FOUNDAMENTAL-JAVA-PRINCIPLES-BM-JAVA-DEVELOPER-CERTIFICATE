package Learn_Try_and_Catch_with_FinallyBlock;

public class Learn_Try_and_Catch_with_FinallyBlock{
        public static void main(String[] args) {
                System.out.println("LEARNING TRY AND CATCH");
                System.out.println("------------------------");
                int number1=12;
                int number2=0;

                try {
                        double dividend=number1/number2;
                }catch (MatchException m){
                        m.getMessage();
                }
//               finally {
//                       System.out.println("This will execute regardless");
//                }
                System.out.println("There is no finally block");
        }

        };

/* WHAT I LEARNT FROM THIS:
        I learnt that the try block is what we wrap in the block of code we expect to raise an error
        And then the catch block catches that error if it raises! and shows a message.

        Finally block:
        The finally block makes sure that the code in it is executed no matter what exception rises or not
        This is very crucial in error handling and other likewise issues

 */