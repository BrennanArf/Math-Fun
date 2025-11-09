import java.util.InputMismatchException;
import java.util.Scanner;

public class Tools {

    public void printOptions(){
        System.out.println("What would you like to do?");
        System.out.println("Input number corresponding to an action");
        System.out.println("Exit:0");
        System.out.println("Use the Quadratic Formula:1");
        System.out.println("Foil:2");
        System.out.println("Use Slope Formula:3");
        System.out.println("Find Greatest Common Factor of Quadratic:4");
        System.out.println("Take a Number to a Power:5");
    }

    public int getNewInt(Scanner stdin) {
        int currentInt = 0;
        boolean valid = false;

        while (!valid) {
            try {
                currentInt = stdin.nextInt();
                valid = true;
            } catch (InputMismatchException e) {
                System.out.println("Not an integer or too big of a number");
                stdin.next();
            }
        }
        return currentInt;
    }

    public int [] getInputInts(Scanner stdin,int argc){
        int [] args = new int [argc];
        int currentArg = 0;
        for(int i = 0; i < argc; i++){
            try{
                currentArg = stdin.nextInt();
            }catch(InputMismatchException e){
                currentArg = this.getNewInt(stdin);
            }
            args[i] = currentArg;
        }
        return args;
    }

    public double [] getInputDoubles(Scanner stdin,int argc){
        double [] args = new double [argc];
        double currentArg = 0;
        for(int i = 0; i < argc; i++){
            currentArg = stdin.nextDouble();
            args[i] = currentArg;
        }
        return args;
    }



}
