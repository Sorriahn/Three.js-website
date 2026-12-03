import java.util.*;

class Password1 {
    protected static String defaultPassword = "Def@u1tPa$$w0rd";

    protected static int length = 8;

    protected int numSymbols;
    protected int numCap;
    protected int numSmall;
    protected int numDigits;
    protected String password;

    Password1() {
        this(1, 1, 1, 1);
    }

    Password1(int numSymbols, int numCap, int numSmall, int numDigits) {
        this.numSymbols = numSymbols;
        this.numCap = numCap;
        this.numSmall = numSmall;
        this.numDigits = numDigits;
        this.password = defaultPassword;
    }

    public boolean validLength(String pass) {
        return pass.length() >= length;
    }

    public boolean checkSymbols(String pass) {
        int count = 0;
        boolean answer = false;
        for (int i = 0; i < pass.length(); i++) {
            char c = pass.charAt(i);
            if ((c >= 32 && c <= 47) || (c >= 58 && c <= 64))
                count++;
            if (count >= numSymbols) {
                answer = true;
                break;
            }
        }
        return answer;
    }

    public boolean checkDigits(String pass) {
        int count = 0;
        boolean answer = false;
        for (int i = 0; i < pass.length(); i++) {
            char c = pass.charAt(i);
            if (c >= 48 && c <= 57)
                count++;
            if (count >= numDigits) {
                answer = true;
                break;
            }
        }
        return answer;
    }

    public boolean checkCapitals(String pass) {
        int count = 0;
        boolean answer = false;
        for (int i = 0; i < pass.length(); i++) {
            char c = pass.charAt(i);
            if (c >= 65 && c <= 90)
                count++;
            if (count >= numCap) {
                answer = true;
                break;
            }
        }
        return answer;
    }

    public boolean checkLowercase(String pass) {
        int count = 0;
        boolean answer = false;
        for (int i = 0; i < pass.length(); i++) {
            char c = pass.charAt(i);
            if (c >= 97 && c <= 122)
                count++;
            if (count >= numSmall) {
                answer = true;
                break;
            }
        }
        return answer;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword() {
        String pass;
        Scanner input = new Scanner(System.in);
        boolean flag = true;

        while (flag) {
            System.out.println("Enter a password with at least " + length + " characters, "
                    + numCap + " capital letter(s), " + numSmall + " lowercase letter(s), "
                    + numSymbols + " symbol(s) and " + numDigits + " digit(s):");
            pass = input.nextLine();

            if (!validLength(pass))
                System.out.println("Password must be at least " + length + " characters long.");
            else if (!checkCapitals(pass))
                System.out.println("Password must contain at least " + numCap + " capital letter(s).");
            else if (!checkLowercase(pass))
                System.out.println("Password must contain at least " + numSmall + " lowercase letter(s).");
            else if (!checkSymbols(pass))
                System.out.println("Password must contain at least " + numSymbols + " symbol(s).");
            else if (!checkDigits(pass))
                System.out.println("Password must contain at least " + numDigits + " digit(s).");
            else {
                password = pass;
                flag = false;
            }
        }
    }
}

public class Password2 extends Password1 {
    private int minSettings;

    private static final int MAX_SETTING = 3;

    private static final Random rand = new Random();

    private static final Scanner keyboard = new Scanner(System.in);

    Password2() {
        super();
        minSettings = actualLength();
    }

    Password2(int numSymbols, int numCap, int numSmall, int numDigits) {
        super(numSymbols, numCap, numSmall, numDigits);

        if (!inRange(numSymbols) || !inRange(numCap)
                || !inRange(numSmall) || !inRange(numDigits)) {
            System.out.println("The settings provided (symbols=" + numSymbols
                    + ", capitals=" + numCap + ", lowercase=" + numSmall
                    + ", digits=" + numDigits + ") are not acceptable. "
                    + "Default settings applied.");
            this.numSymbols = 1;
            this.numCap = 1;
            this.numSmall = 1;
            this.numDigits = 1;
        }
        minSettings = actualLength();
    }

    private static boolean inRange(int value) {
        return value >= 1 && value <= MAX_SETTING;
    }

    public int actualLength() {
        int sum = numSymbols + numCap + numSmall + numDigits;
        return (sum < length) ? length : sum;
    }

    public static boolean checkRange(String pass, int required, char start, char end) {
        int count = 0;
        for (int i = 0; i < pass.length(); i++) {
            char c = pass.charAt(i);
            if (c >= start && c <= end)
                count++;
        }
        return count >= required;
    }

    @Override
    public void setPassword() {
        String pass;
        boolean flag = true;

        ArrayList<String> suggestions = Generate();
        System.out.println("\nSuggested passwords:");
        for (int i = 0; i < suggestions.size(); i++)
            System.out.println("  " + (i + 1) + ") " + suggestions.get(i));

        while (flag) {
            System.out.println("Choose a suggested password (1-" + suggestions.size()
                    + ") or type your own password.");
            System.out.println("Requirements: at least " + minSettings + " characters, "
                    + numCap + " capital(s), " + numSmall + " lowercase, "
                    + numSymbols + " symbol(s), " + numDigits + " digit(s), "
                    + "no identical consecutive characters.");
            System.out.print("Password: ");
            pass = keyboard.nextLine();

            if (pass.matches("[1-4]") && Integer.parseInt(pass) <= suggestions.size())
                pass = suggestions.get(Integer.parseInt(pass) - 1);

            if (pass.length() < minSettings) {
                System.out.println("Password must be at least " + minSettings + " characters long.\n");
                continue;
            }

            if (!checkRange(pass, numCap, 'A', 'Z')) {
                System.out.println("Password must contain at least " + numCap + " capital letter(s).\n");
                continue;
            }

            if (!checkRange(pass, numSmall, 'a', 'z')) {
                System.out.println("Password must contain at least " + numSmall + " lowercase letter(s).\n");
                continue;
            }

            if (!checkRange(pass, numSymbols, ' ', '/')) {
                System.out.println("Password must contain at least " + numSymbols
                        + " symbol(s) from: space ! \" # $ % & ' ( ) * + , - . /\n");
                continue;
            }

            if (!checkRange(pass, numDigits, '0', '9')) {
                System.out.println("Password must contain at least " + numDigits + " digit(s).\n");
                continue;
            }

            if (Consecutive(pass)) {
                System.out.println("Password must not contain identical consecutive characters.\n");
                continue;
            }

            password = pass;
            flag = false;
        }
    }

    public ArrayList<String> Generate() {
        ArrayList<String> result = new ArrayList<String>();

        while (result.size() < 4) {
            ArrayList<Character> chars = new ArrayList<Character>();

            for (int i = 0; i < numCap; i++)
                chars.add((char) ('A' + rand.nextInt(26)));

            for (int i = 0; i < numSmall; i++)
                chars.add((char) ('a' + rand.nextInt(26)));

            for (int i = 0; i < numDigits; i++)
                chars.add((char) ('0' + rand.nextInt(10)));

            for (int i = 0; i < numSymbols; i++)
                chars.add((char) (33 + rand.nextInt(15)));

            while (chars.size() < minSettings)
                chars.add((char) ('a' + rand.nextInt(26)));

            Collections.shuffle(chars, rand);

            StringBuilder sb = new StringBuilder();
            for (char c : chars)
                sb.append(c);
            String candidate = sb.toString();

            if (!Consecutive(candidate) && !result.contains(candidate))
                result.add(candidate);
        }

        return result;
    }

    public boolean Consecutive(String pass) {
        for (int i = 0; i < pass.length() - 1; i++) {
            if (pass.charAt(i) == pass.charAt(i + 1))
                return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("===== Level 1 client (default settings) =====");
        Password1 level1 = new Password2();
        System.out.println("Default password: " + level1.getPassword());
        level1.setPassword();
        System.out.println("New password: " + level1.getPassword());

        System.out.println("\n===== Level 2 client (2 of each) =====");
        Password1 level2 = new Password2(2, 2, 2, 2);
        level2.setPassword();
        System.out.println("New password: " + level2.getPassword());

        System.out.println("\n===== Level 3 client (3 of each) =====");
        Password1 level3 = new Password2(3, 3, 3, 3);
        System.out.println("Settings accepted. Minimum length: "
                + ((Password2) level3).actualLength());

        System.out.println("\n===== Extreme case =====");
        Password1 extreme = new Password2(10, 0, 100, -1);
        System.out.println("Minimum length after defaults: "
                + ((Password2) extreme).actualLength());
    }
}