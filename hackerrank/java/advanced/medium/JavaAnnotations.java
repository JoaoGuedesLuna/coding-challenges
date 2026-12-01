package advanced.medium;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Optional;
import java.util.Scanner;

/**
 * Platform: HackerRank
 * Challenge: Java Annotations
 * Problem: https://www.hackerrank.com/challenges/java-annotations/problem?isFullScreen=true
 *
 * @author João Guedes (https://github.com/JoaoGuedesLuna)
 */
public class JavaAnnotations {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        try (Scanner scanner = new Scanner(System.in)) {

            final int N = scanner.nextInt();

            Class<FamilyMember> familyMemberClass = FamilyMember.class;
            Method[] familyMemberMethods = familyMemberClass.getMethods();

            for (int i = 0; i < N; i++) {
                String userRole = scanner.next();
                int moneySpend = scanner.nextInt();

                Optional<Method> roleMethod = Arrays.stream(familyMemberMethods)
                        .filter(method -> method.isAnnotationPresent(FamilyBudget.class)
                                && method.getAnnotation(FamilyBudget.class).userRole().equals(userRole))
                        .findFirst();

                if (roleMethod.isEmpty()) continue;

                FamilyBudget familyBudget = roleMethod.get().getAnnotation(FamilyBudget.class);

                if (moneySpend <= familyBudget.budgetLimit()) {
                    roleMethod.get().invoke(
                            familyMemberClass.getDeclaredConstructor().newInstance(),
                            familyBudget.budgetLimit(),
                            moneySpend
                    );
                } else {
                    System.out.println("Budget Limit Over");
                }
            }

        }
    }

    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    private @interface FamilyBudget {
        String userRole() default "GUEST";
        int budgetLimit() default 0;
    }

    private static class FamilyMember {
        @FamilyBudget(userRole = "SENIOR", budgetLimit = 100)
        public void seniorMember(int budget, int moneySpend) {
            System.out.println("Senior Member");
            System.out.println("Spend: " + moneySpend);
            System.out.println("Budget Left: " + (budget - moneySpend));
        }

        @FamilyBudget(userRole = "JUNIOR", budgetLimit = 50)
        public void juniorUser(int budget, int moneySpend) {
            System.out.println("Junior Member");
            System.out.println("Spend: " + moneySpend);
            System.out.println("Budget Left: " + (budget - moneySpend));
        }
    }
}
