public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        String result = "";  
        for (int i = 0; i < str.length(); i += 2) {
            if (str.charAt(i) != ' ') {
                result += str.charAt(i);
            }
        }
        return result;
    }

    public int halvingSteps(int num) {
        int result = 0;

        while (num > 1) { 
            num = num / 2;
            result++;
        }
        
        return result;
    }

    public double factorial(int num) {
        
        double result = 1;
        for (int i = 1; i <= num; i++) {
            result = result * i;
        }
        
        if (num == 0) {
            return 1;
        } else {
            return result;
        }
    }

    public String rightTriangle(int rows, String symbol) {
        String result = "";

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                result += symbol;
            }
            result += "\n";
        }

        return result;
    }

}
