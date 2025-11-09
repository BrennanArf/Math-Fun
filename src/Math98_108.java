import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class Math98_108 {

    Math98_108() {

    }

    public double[] quadraticFormula(int a, int b, int c) {
        double[] result = new double[2];
        if (!(pow(b, 2) - (4 * a * c) < 0)) {
            double x1;
            double x2;
            if(a == 0){
                System.out.println("Division by 0");
                result[0] = 0;
                result[1] = 0;
                return result;
            }
            x1 = (-b + sqrt(pow(b, 2) - (4 * a * c))) / (2 * a);
            x2 = (-b - sqrt(pow(b, 2) - (4 * a * c))) / (2 * a);
            result[0] = x1;
            result[1] = x2;
            return result;
        }
        result[0] = 0;
        result[1] = 0;
        return result;
    }

    public int [] foil (int a,int b, int c, int d){
        int[] result  = new int [4];
        int x1 = a*c;
        int x2 = a*d;
        int x3 = b*c;
        int x4 = b*d;
        result [0] = x1;
        result [1] = x2;
        result [2] = x3;
        result [3] = x4;
        return result;
    }

    public int slope (int x1,int y1,int x2,int y2){
        if((x2-x1) == 0 ){
            System.out.print("Division by 0");
            return 0;
        }
        return (y2 - y1)/(x2 - x1);
    }

    public int greatestCommonFactor(int a, int b, int c) {
        int gcf = 1;
        int smallestNum = Math.min(a, Math.min(b, c));
        for (int i = 1; i <= smallestNum; i++) {
            if ((a % i == 0) && (b % i == 0) && (c % i == 0)) {
                gcf = i;
            }
        }
        return gcf;
    }

    public int power(int x, int pow) {
        int res = 1;
        if (pow == 0) {
            return 1;
        }
        if(x ==0){
            return 0;
        }
        for (int i = 0; i < pow; i++) {
            if (res > Integer.MAX_VALUE / x){
                System.out.println("Number too big!");
                return 0;
            }
            res = res * x;
        }
        return res;
    }


}