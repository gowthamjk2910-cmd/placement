package gowtham2;

import java.math.BigDecimal;

public class bigdecimal {

    public static void main(String[] args) {

        BigDecimal a = new BigDecimal("10.50");
        BigDecimal b = new BigDecimal("20.25");

        BigDecimal result = a.add(b);

        System.out.println(result);
    }
}