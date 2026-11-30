package advanced.medium;

import java.util.Scanner;

/**
 * Platform: HackerRank
 * Challenge: Can You Access?
 * Problem: https://www.hackerrank.com/challenges/can-you-access/problem?isFullScreen=true
 *
 * @author João Guedes (https://github.com/JoaoGuedesLuna)
 */
public class CanYouAccess {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            int num = scanner.nextInt();

            Inner innerClass = new Inner();
            Inner.Private privateClass = innerClass.new Private();

            System.out.println(privateClass.powerof2(num) ? num + " is power of 2" : num + " is not a power of 2");
            System.out.println("An instance of class: ".concat(privateClass.getClass().getCanonicalName()).concat(" has been created"));

        }
    }

    private static class Inner {
        private class Private {
            public boolean powerof2(int num) { return num > 0 && (num & num - 1) == 0; }
        }
    }
}
