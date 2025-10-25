package com.yaseen.fancy.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class FancyService {

    private Set<String> vipNumbers = new HashSet<>(Arrays.asList("8055","2212","8901"));
    private Set<String> vipNumbers2 = new HashSet<>(Arrays.asList("4884"));

    private Map<String, Double> specialYears = new HashMap<>() {{
        put("1947", 97.0);
        put("2025", 95.0);
    }};

    public double calculateFancyRating(String num) {
        int n = Integer.parseInt(num);

        if (vipNumbers.contains(num)) return 99.0;
        if (vipNumbers2.contains(num)) return 100.0;
        if (specialYears.containsKey(num)) return specialYears.get(num);

        if (n >= 1 && n <= 9) return 100.0;
        if (n % 10 == 0 && n <= 90) return 96.0;
        if (n % 11 == 0 && n <= 99) return 95.0;

        if (n >= 100 && n <= 999) {
            if (n % 100 == 0) return 96.0;
            if (isTier1Palindrome(num)) return 98.0;
            if (isTier1AllSame(num)) return 95.0;
            if (isMiddleTwoSame(num)) {
                if (num.charAt(0) == num.charAt(3)) return 88.0;
                else return 75.0;
            }
            if (num.charAt(0) == num.charAt(3)) return 75.0;
        }

        if (n >= 1000 && n <= 9999) {
            if (isAllSame(num)) return 100.0;
            if (num.charAt(1) == '0' && num.charAt(2) == '0' && num.charAt(3) == '0') return 99.8;
            if (isTier2Palindrome(num)) return 90.0;
            if (num.charAt(2) == '0' && num.charAt(3) == '0') return 94.0;
            if (isHalfMirror(num)) return 89.0;
            if (isSpecialHalfMirror(num)) return 95.0;
            if (num.charAt(1) == num.charAt(2)) return 75.0;
        }

        if (isDoubleDigitPair(num)) return 80.0;

        if (hasTwoRepeatedDigits(num)) return 55.0;

        return 48.0;
    }

    private boolean isTier1Palindrome(String num) { return num.charAt(0) == num.charAt(2) && num.charAt(1) == num.charAt(3); }

    private boolean isTier1AllSame(String num) { return num.charAt(1) == num.charAt(2) && num.charAt(2) == num.charAt(3) && num.charAt(0) != '0'; }

    private boolean isTier2Palindrome(String num) { return num.charAt(0) == num.charAt(3) && num.charAt(1) == num.charAt(2); }

    private boolean isHalfMirror(String num) { return (num.charAt(0) == num.charAt(2) && num.charAt(1) == num.charAt(3)); }

    private boolean isSpecialHalfMirror(String num) { return (num.charAt(0) == num.charAt(2) && num.charAt(1) == num.charAt(3)); }

    private boolean isDoubleDigitPair(String num) { return (num.charAt(0) == num.charAt(1) && num.charAt(2) == num.charAt(3)); }

    private boolean hasTwoRepeatedDigits(String num) {
        int[] freq = new int[10];
        for (char ch : num.toCharArray()) freq[ch - '0']++;
        int count = 0;
        for (int f : freq) if (f == 2) count++;
        return count >= 1;
    }

    private boolean isAllSame(String num) { return num.charAt(0) == num.charAt(1) && num.charAt(1) == num.charAt(2) && num.charAt(2) == num.charAt(3); }

    private boolean isMiddleTwoSame(String num) { return num.charAt(1) == num.charAt(2); }
}
