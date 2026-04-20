import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Lab_13_FileListMaker
{
    static ArrayList<String> list = new ArrayList<>();
    static boolean needsToBeSaved = false;
    static String currentFileName = "";

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        boolean done = false;

        while (!done)
        {
            printList();

            System.out.print("\nA Add | D Delete | I Insert | M Move | V View | O Open | S Save | C Clear | Q Quit: ");
            String choice = in.nextLine().toUpperCase();

            switch (choice)
            {
                case "A":
                    addItem(in);
                    break;

                case "D":
                    deleteItem(in);
                    break;

                case "I":
                    insertItem(in);
                    break;

                case "M":
                    moveItem(in);
                    break;

                case "V":
                    printList();
                    break;

                case "O":
                    openFile(in);
                    break;

                case "S":
                    saveFile(in);
                    break;

                case "C":
                    clearList();
                    break;

                case "Q":
                    done = quitProgram(in);
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ---------------- MENU METHODS ----------------

    static void addItem(Scanner in)
    {
        System.out.print("Enter item: ");
        list.add(in.nextLine());
        needsToBeSaved = true;
    }

    static void deleteItem(Scanner in)
    {
        System.out.print("Enter index to delete: ");
        int i = Integer.parseInt(in.nextLine());

        if (i >= 0 && i < list.size())
        {
            list.remove(i);
            needsToBeSaved = true;
        }
    }

    static void insertItem(Scanner in)
    {
        System.out.print("Enter index: ");
        int i = Integer.parseInt(in.nextLine());

        System.out.print("Enter item: ");
        String item = in.nextLine();

        if (i >= 0 && i <= list.size())
        {
            list.add(i, item);
            needsToBeSaved = true;
        }
    }

    static void moveItem(Scanner in)
    {
        System.out.print("Move from index: ");
        int from = Integer.parseInt(in.nextLine());

        System.out.print("Move to index: ");
        int to = Integer.parseInt(in.nextLine());

        if (from >= 0 && from < list.size() && to >= 0 && to <= list.size())
        {
            String item = list.remove(from);
            list.add(to, item);
            needsToBeSaved = true;
        }
    }

    static void clearList()
    {
        list.clear();
        needsToBeSaved = true;
        System.out.println("List cleared.");
    }

    // ---------------- FILE METHODS ----------------

    static void openFile(Scanner in)
    {
        try
        {
            if (needsToBeSaved)
            {
                System.out.println("⚠ You have unsaved changes. Save first!");
                return;
            }

            System.out.print("Enter file name (with .txt): ");
            currentFileName = in.nextLine();

            list = new ArrayList<>(Files.readAllLines(Path.of(currentFileName)));
            needsToBeSaved = false;

            System.out.println("File loaded.");
        }
        catch (IOException e)
        {
            System.out.println("Error opening file.");
        }
    }

    static void saveFile(Scanner in)
    {
        try
        {
            if (currentFileName.isEmpty())
            {
                System.out.print("Enter file name (with .txt): ");
                currentFileName = in.nextLine();
            }

            Files.write(Path.of(currentFileName), list);
            needsToBeSaved = false;

            System.out.println("File saved.");
        }
        catch (IOException e)
        {
            System.out.println("Error saving file.");
        }
    }

    // ---------------- SAFETY EXIT ----------------

    static boolean quitProgram(Scanner in)
    {
        if (needsToBeSaved)
        {
            System.out.print("Unsaved changes. Save before exit? (Y/N): ");
            String ans = in.nextLine().toUpperCase();

            if (ans.equals("Y"))
            {
                saveFile(in);
            }
        }

        System.out.println("Goodbye!");
        return true;
    }

    // ---------------- DISPLAY ----------------

    static void printList()
    {
        System.out.println("\n--- CURRENT LIST ---");

        if (list.isEmpty())
        {
            System.out.println("[Empty]");
        }
        else
        {
            for (int i = 0; i < list.size(); i++)
            {
                System.out.println(i + ": " + list.get(i));
            }
        }
    }
}