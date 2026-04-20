import java.util.Scanner;

public class SafeInput
{
    static Scanner in = new Scanner(System.in);

    public static String getNonZeroLenString(String prompt)
    {
        String input;
        do
        {
            System.out.print(prompt);
            input = in.nextLine();
        } while (input.length() == 0);

        return input;
    }

    public static String getRegExString(String prompt, String pattern)
    {
        String input;
        do
        {
            System.out.print(prompt);
            input = in.nextLine();
        } while (!input.matches(pattern));

        return input;
    }

    public static int getRangedInt(String prompt, int low, int high)
    {
        int input;
        while (true)
        {
            System.out.print(prompt);
            if (in.hasNextInt())
            {
                input = in.nextInt();
                in.nextLine(); // clear buffer

                if (input >= low && input <= high)
                    return input;
            }
            else
            {
                in.nextLine(); // clear bad input
            }
            System.out.println("Invalid input. Try again.");
        }
    }

    public static boolean getYNConfirm(String prompt)
    {
        String input;
        do
        {
            System.out.print(prompt + " (Y/N): ");
            input = in.nextLine();
        } while (!input.equalsIgnoreCase("Y") && !input.equalsIgnoreCase("N"));

        return input.equalsIgnoreCase("Y");
    }
}