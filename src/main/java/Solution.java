public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        int length1= str.length();
        String a = "";
        for(int i=0;i<=length1;i+=2) {
            if(str.substring(i,i+1).contains(" "))
            {i++;
            }
         a+=(str.substring(i,i+1));
        }
        return a;
    }

    public int halvingSteps(int num) {
      int count = 0;
      while (num%2>1) {
        num = num/2;
        count++;
      }
        return count;
    }

    public double factorial(int num) {
        double a = 1.0;
        int num1 = num;
        if (num1==0) {
            return 0;
        }
        while (num1>0) {
            a*=num1;
            num1--;
        }
        return a;
    }

    public String rightTriangle(int rows, String symbol) {
        int a = 1;
        String b = "";
        while(a<=rows) {
             for(int i=0;i<=a;i++) {
                i++;
                b+=symbol;
          } 
          b+=\n;
                      a++;
        }
       
        
        return b;
    }

}
