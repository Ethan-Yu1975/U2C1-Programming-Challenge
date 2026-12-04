public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        int length1= str.length();
        String a = "";
        for(int i=0;i<length1;i+=2) {
            char c = str.charAt(i);
         if (c!=' ') {
            a+=c;
         }
        }
        return a;
    }

    public int halvingSteps(int num) {
      int count = 1;
      while (num/2>1) {
        num = num/2;
        count++;
      }
        return count;
    }

    public double factorial(int num) {
        double a = 1.0;
        int num1 = num;
        while (num1>0) {
            a*=num1;
            num1--;
        }
        return a;
    }

    public String rightTriangle(int rows, String symbol) {
        String b = "";
        for (int a =1;a<=rows;a++){

             for(int i=0;i<a;i++) {
                b+=symbol;
          } 
          b+="\n";
        }
        return b;
    }

}
