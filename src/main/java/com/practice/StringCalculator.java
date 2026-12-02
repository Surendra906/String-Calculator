package com.practice;

import java.util.regex.Pattern;

public class StringCalculator {

    public int add(String numbers) {
        if(numbers.isEmpty()) {
            return 0;
        }
        String delimiterRegex = "[,\n]";
        String numbersToParse = numbers;

        if (numbers.startsWith("//")) {
            int delimiterEndIndex = numbers.indexOf("\n");
            String customDelimiter = numbers.substring(2, delimiterEndIndex);
            delimiterRegex = Pattern.quote(customDelimiter);
            numbersToParse = numbers.substring(delimiterEndIndex + 1);
        }

        String[] parts = numbersToParse.split(delimiterRegex);
            int sum=0;
            for(String part:parts){
                sum+=Integer.parseInt(part);
            }
            return sum;
    }
}