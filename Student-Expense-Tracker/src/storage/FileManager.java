package storage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private static final String TRANSACTION_FILE = "data/transactions.csv";

    private static final String PROFILE_FILE = "data/profile.txt";

    // Save transactions
    public static void saveTransactions(
            List<String[]> transactions) {

        try {
            File folder = new File("data");
            folder.mkdirs();

            PrintWriter writer = new PrintWriter(
                    new FileWriter(TRANSACTION_FILE));

            for (String[] t : transactions) {

                String line = "";

                for (int i = 0; i < t.length; i++) {

                    line += "\"" +
                            t[i].replace("\"", "\"\"") +
                            "\"";

                    if (i < t.length - 1) {
                        line += ",";
                    }
                }

                writer.println(line);
            }

            writer.close();

            System.out.println("Transactions saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving transactions: "
                    + e.getMessage());
        }
    }

    // Load transactions
    public static ArrayList<String[]> loadTransactions() {

        ArrayList<String[]> transactions = new ArrayList<>();

        File file = new File(TRANSACTION_FILE);

        if (!file.exists()) {
            return transactions;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (!line.trim().isEmpty()) {

                    String[] data = parseCSVLine(line);

                    if (data.length >= 4) {
                        transactions.add(data);
                    }
                }
            }

        } catch (IOException e) {

            System.out.println("Error loading transactions: "
                    + e.getMessage());
        }

        return transactions;
    }

    // Read CSV fields including quoted commas
    private static String[] parseCSVLine(String line) {

        ArrayList<String> values = new ArrayList<>();

        StringBuilder value = new StringBuilder();

        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {

            char c = line.charAt(i);

            if (c == '"') {

                if (insideQuotes &&
                        i + 1 < line.length() &&
                        line.charAt(i + 1) == '"') {

                    value.append('"');
                    i++;

                } else {
                    insideQuotes = !insideQuotes;
                }

            } else if (c == ',' && !insideQuotes) {

                values.add(value.toString());
                value.setLength(0);

            } else {

                value.append(c);
            }
        }

        values.add(value.toString());

        return values.toArray(new String[0]);
    }

    // Save student profile
    public static void saveProfile(
            String name, String studentID,
            double monthlyBudget) {

        try {

            File folder = new File("data");
            folder.mkdirs();

            PrintWriter writer = new PrintWriter(
                    new FileWriter(PROFILE_FILE));

            writer.println(name);
            writer.println(studentID);
            writer.println(monthlyBudget);

            writer.close();

        } catch (IOException e) {

            System.out.println("Error saving profile: "
                    + e.getMessage());
        }
    }

    // Load student profile
    public static String[] loadProfile() {

        String[] profile = {
                "", "", "0"
        };

        File file = new File(PROFILE_FILE);

        if (!file.exists()) {
            return profile;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String name = reader.readLine();
            String id = reader.readLine();
            String budget = reader.readLine();

            if (name != null)
                profile[0] = name;
            if (id != null)
                profile[1] = id;
            if (budget != null)
                profile[2] = budget;

        } catch (IOException e) {

            System.out.println("Error loading profile: "
                    + e.getMessage());
        }

        return profile;
    }
}