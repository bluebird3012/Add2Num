package com.blue.math;

public class MyBigNumber {

    public static String sum(String stn1, String stn2) {
        int i = stn1.length() - 1;
        int j = stn2.length() - 1;

        int carry = 0;

        StringBuilder res = new StringBuilder();

        while (i >= 0 || j >= 0 || carry > 0) {
            int digit1 = i >= 0 ? stn1.charAt(i) - '0' : 0;
            int digit2 = j >= 0 ? stn2.charAt(j) - '0' : 0;

            int sum = digit1 + digit2 + carry;

            res.append(sum % 10);

            i--;
            j--;
            carry = sum / 10;
        }

        return res.reverse().toString();
    }

}
