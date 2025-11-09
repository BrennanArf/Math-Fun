import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner stdin = new Scanner(System.in);
        Tools tools = new Tools();
        boolean running = true;
        final int numOfOptions = 6;
        int option = 0;

        do {
            tools.printOptions();

            try {
                option = stdin.nextInt();
            }
            catch (InputMismatchException e){
                option = tools.getNewInt(stdin);
            }



            Math98_108 math98_108 = new Math98_108();

            switch (option) {
                case (0):
                    running = false;
                    break;
                case (1):
                    System.out.println("Input 1 = a, Input 2 = b, Input 3 = c");
                    System.out.println("ax^2 + bx + c");
                    int[] input1 = tools.getInputInts(stdin, 3);
                    double[] quadForm = math98_108.quadraticFormula(input1[0], input1[1], input1[2]);
                    if(quadForm[0] == 0 && quadForm[1] == 0) {
                        System.out.println("No real solution");
                    }
                    else{
                        System.out.println("X = " + quadForm[0] + ", " + quadForm[1]);
                    }
                    break;
                case (2):
                    System.out.println("Input 1 = a, Input 2 = b, Input 3 = c, Input 4 = d");
                    System.out.println("(a b)(c d)");
                    int[] input2 = tools.getInputInts(stdin, 4);
                    int[] foiled = math98_108.foil(input2[0], input2[1], input2[2], input2[3]);
                    System.out.println("Foiled result = " + foiled[0] + " " + foiled[1] + " " + foiled[2] + " " + foiled[3]);
                    break;
                case (3):
                    System.out.println("Input 1 = x1, Input 2 = y1, Input 3 = x2, Input 4 = y2");
                    System.out.println("(x1,y1),(x2,y2)");
                    int[] input3 = tools.getInputInts(stdin, 4);
                    int slope = math98_108.slope(input3[0], input3[1], input3[2], input3[3]);
                    System.out.println("Slope = " + slope);
                    break;
                case (4):
                    System.out.println("Input 1 = a, Input 2 = b, Input 3 = c");
                    System.out.println("ax^2 + bx + c");
                    int[] input4 = tools.getInputInts(stdin, 3);
                    int gcf = math98_108.greatestCommonFactor(input4[0], input4[1], input4[2]);
                    System.out.println("Greatest Common Factor = " + gcf);
                    break;
                case (5):
                    System.out.println("Input 1 = x, Input 2 = pow");
                    System.out.println("x^pow");
                    int[] input5 = tools.getInputInts(stdin, 2);
                    int power = math98_108.power(input5[0], input5[1]);
                    System.out.println("" + input5[0] + " to the power of " + input5[1] + " = " + power);
                    break;
                default:
                    System.out.println("Incorrect input, type a correct option:");
                    break;
            }

        } while (running);

        System.out.println("Thank you\n\nApplication closed successfully");
        System.exit(0);
    }
}