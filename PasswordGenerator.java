
    import java.util.*;

public class PasswordGenerator {

    public static String generatePassword(int length, boolean useLower, boolean useUpper,
                                          boolean useDigits, boolean useSpecial) {
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String digits = "0123456789";
        String special = "!#@$%&^*()_+-={}[]/|<>?";

        StringBuilder characterPool = new StringBuilder();
        Random random = new Random();
        if (useLower) characterPool.append(lower);
        if (useUpper) characterPool.append(upper);
        if (useDigits) characterPool.append(digits);
        if (useSpecial) characterPool.append(special);

        if (characterPool.length() == 0) {
            return "Pick atleast one type of character";
        }
        StringBuilder password = new StringBuilder();
        if (useLower) password.append(lower.charAt(random.nextInt(lower.length())));
        if (useUpper) password.append(upper.charAt(random.nextInt(upper.length())));
        if (useDigits) password.append(digits.charAt(random.nextInt(digits.length())));
        if (useSpecial) password.append(special.charAt(random.nextInt(special.length())));

        while (password.length() < length) {
            password.append(characterPool.charAt(random.nextInt(characterPool.length())));
        }

        List<Character> passwordChars = new ArrayList<>();
        for (char c : password.toString().toCharArray()) {
            passwordChars.add(c);
        }
        Collections.shuffle(passwordChars);

        StringBuilder finalPassword = new StringBuilder();
        for (char c : passwordChars) {
            finalPassword.append(c);
        }

        return finalPassword.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" *RANDOM PASSWORD GENERATOR*");

        System.out.print("Enter the length of password ");
        int length = sc.nextInt();

        System.out.print(" Do you want to include lowercase letters? (y/n): ");
        boolean useLower = sc.next().equalsIgnoreCase("y");

        System.out.print(" Do you want to include uppercase letters? (y/n): ");
        boolean useUpper = sc.next().equalsIgnoreCase("y");

        System.out.print("Do you want to include digits? (y/n): ");
        boolean useDigits = sc.next().equalsIgnoreCase("y");

        System.out.print("Do you want to include special characters? (y/n): ");
        boolean useSpecial = sc.next().equalsIgnoreCase("y");

        String password = generatePassword(length, useLower, useUpper, useDigits, useSpecial);
        System.out.println("Password generated: " + password);

        sc.close();
    }
}

    

