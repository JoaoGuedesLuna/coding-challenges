package advanced.medium;

import java.math.BigInteger;
import java.util.Scanner;

/**
 * Platform: HackerRank
 * Challenge: Java Lambda Expressions
 * Problem: https://www.hackerrank.com/challenges/java-lambda-expressions/problem?isFullScreen=true
 *
 * @author João Guedes (https://github.com/JoaoGuedesLuna)
 */
public class JavaLambdaExpressions {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            final int T = scanner.nextInt();

            PerformOperation isOdd = x -> x % 2 != 0;

            PerformOperation isPrime = x -> x > 1 && BigInteger.valueOf(x).isProbablePrime(100);

            PerformOperation isPalindrome = x -> {
                String original = String.valueOf(x);
                String reversed = new StringBuilder(original).reverse().toString();
                return original.equals(reversed);
            };

            for (int i = 0; i < T; i++) {
                int condition = scanner.nextInt();
                int number = scanner.nextInt();

                switch (condition) {
                    case 1 -> System.out.println(MyMath.checker(isOdd, number) ? "ODD" : "EVEN");
                    case 2 -> System.out.println(MyMath.checker(isPrime, number) ? "PRIME" : "COMPOSITE");
                    case 3 -> System.out.println(MyMath.checker(isPalindrome, number) ? "PALINDROME" : "NOT PALINDROME");
                }
            }

        }
    }

    @FunctionalInterface
    private interface PerformOperation {
        boolean check(int x);
    }

    private static class MyMath {
        public static boolean checker(PerformOperation op, int num) {
            return op.check(num);
        }
    }
}
