package advanced.medium;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

/**
 * Platform: HackerRank
 * Challenge: Java SHA-256
 * Problem: https://www.hackerrank.com/challenges/sha-256/problem?isFullScreen=true
 *
 * @author João Guedes (https://github.com/JoaoGuedesLuna)
 */
public class JavaSHA256 {
    public static void main(String[] args) throws NoSuchAlgorithmException {
        try (Scanner scanner = new Scanner(System.in)) {

            String s = scanner.next();

            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");

            byte[] digest = messageDigest.digest(s.getBytes(StandardCharsets.UTF_8));

            StringBuilder hash = new StringBuilder();

            for (byte b : digest) hash.append(String.format("%02x", b & 0xFF));

            System.out.println(hash);

        }
    }
}
