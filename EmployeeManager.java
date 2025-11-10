// File Name: EmployeeManager.java
import java.io.*;
import java.util.*;

public class EmployeeManager {
    private static final String FILENAME = "employees.txt";

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage:");
            System.out.println("  l            -> list all employees");
            System.out.println("  s            -> show random employee");
            System.out.println("  +Name        -> add employee Name");
            System.out.println("  ?Name        -> search employee Name");
            System.out.println("  c            -> count words and chars");
            System.out.println("  uName        -> update Name -> 'Updated'");
            System.out.println("  dName        -> delete Name");
            return;
        }

        String cmd = args[0];

        if (cmd.equals("l")) {
            System.out.println("Loading data ...");
            try {
                String line = readLineFromFile();
                if (line == null) {
                    System.out.println("No data found.");
                } else {
                    String[] e = splitEmployees(line);
                    for (String emp : e) {
                        System.out.println(emp);
                    }
                }
            } catch (Exception ex) {
                System.out.println("Error reading file: " + ex.getMessage());
            }
            System.out.println("Data Loaded.");
        } else if (cmd.equals("s")) {
            System.out.println("Loading data ...");
            try {
                String line = readLineFromFile();
                if (line == null) {
                    System.out.println("No data to select from.");
                } else {
                    String[] e = splitEmployees(line);
                    if (e.length == 0) {
                        System.out.println("No data to select from.");
                    } else {
                        Random rand = new Random();
                        int idx = rand.nextInt(e.length);
                        System.out.println(e[idx]);
                    }
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println("Data Loaded.");
        } else if (cmd.startsWith("+")) {
            System.out.println("Loading data ...");
            String n = cmd.substring(1).trim();
            if (n.isEmpty()) {
                System.out.println("No name provided to add.");
            } else {
                try (BufferedWriter w = new BufferedWriter(new FileWriter(FILENAME, true))) {
                    
                    File f = new File(FILENAME);
                    if (f.length() == 0) {
                        w.write(n);
                    } else {
                        w.write(", " + n);
                    }
                } catch (Exception ex) {
                    System.out.println("Error writing file: " + ex.getMessage());
                }
                System.out.println("Data Loaded.");
            }
        } else if (cmd.startsWith("?")) {
            System.out.println("Loading data ...");
            String s = cmd.substring(1).trim();
            if (s.isEmpty()) {
                System.out.println("No name provided to search.");
            } else {
                try {
                    String line = readLineFromFile();
                    boolean found = false;
                    if (line != null) {
                        String[] e = splitEmployees(line);
                        for (String emp : e) {
                            if (emp.equals(s)) {
                                System.out.println("Employee found!");
                                found = true;
                                break;
                            }
                        }
                    }
                    if (!found) {
                        System.out.println("Employee not found.");
                    }
                } catch (Exception ex) {
                    System.out.println("Error: " + ex.getMessage());
                }
                System.out.println("Data Loaded.");
            }
        } else if (cmd.equals("c")) {
            System.out.println("Loading data ...");
            try {
                String line = readLineFromFile();
                if (line == null || line.trim().isEmpty()) {
                    System.out.println("0 word(s) found 0");
                } else {
                   
                    String trimmed = line.trim();
                    String[] words = trimmed.split("\\s+");
                    int wordCount = words.length;
                    int charCount = line.length();
                    System.out.println(wordCount + " word(s) found " + charCount);
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println("Data Loaded.");
        } else if (cmd.startsWith("u")) {
            System.out.println("Loading data ...");
            String n = cmd.substring(1).trim();
            if (n.isEmpty()) {
                System.out.println("No name provided to update.");
            } else {
                try {
                    String line = readLineFromFile();
                    if (line == null) {
                        System.out.println("No data to update.");
                    } else {
                        String[] e = splitEmployees(line);
                        boolean changed = false;
                        for (int i = 0; i < e.length; i++) {
                            if (e[i].equals(n)) {
                                e[i] = "Updated";
                                changed = true;
                            }
                        }
                        if (changed) {
                            writeEmployeesToFile(e);
                            System.out.println("Data Updated.");
                        } else {
                            System.out.println("Name not found to update.");
                        }
                    }
                } catch (Exception ex) {
                    System.out.println("Error: " + ex.getMessage());
                }
            }
        } else if (cmd.startsWith("d")) {
            System.out.println("Loading data ...");
            String n = cmd.substring(1).trim();
            if (n.isEmpty()) {
                System.out.println("No name provided to delete.");
            } else {
                try {
                    String line = readLineFromFile();
                    if (line == null) {
                        System.out.println("No data to delete.");
                    } else {
                        List<String> list = new ArrayList<>(Arrays.asList(splitEmployees(line)));
                        boolean removed = list.removeIf(emp -> emp.equals(n));
                        if (removed) {
                            writeEmployeesToFile(list.toArray(new String[0]));
                            System.out.println("Data Deleted.");
                        } else {
                            System.out.println("Name not found to delete.");
                        }
                    }
                } catch (Exception ex) {
                    System.out.println("Error: " + ex.getMessage());
                }
            }
        } else {
            System.out.println("Unknown command: " + cmd);
            System.out.println("Use no-arg to see usage.");
        }
    }

   
    private static String readLineFromFile() throws IOException {
        File file = new File(FILENAME);
        if (!file.exists() || file.length() == 0) return null;
        try (BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream(file)))) {
            String l = r.readLine();
            return (l != null) ? l.trim() : null;
        }
    }

 
    private static String[] splitEmployees(String line) {
        if (line == null || line.trim().isEmpty()) return new String[0];
        String[] parts = line.split(",\\s*");
        for (int i = 0; i < parts.length; i++) parts[i] = parts[i].trim();
        return parts;
    }

    private static void writeEmployeesToFile(String[] employees) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(FILENAME, false))) {
            if (employees.length == 0) {
                w.write("");
            } else {
                w.write(String.join(", ", employees));
            }
        }
    }
}
