import javax.swing.*;
import java.io.*;
import java.nio.file.*;
import java.util.List;

/**
 * Lab 14 - CMD Line Java and Scripting
 * Modified from Lab 12 FileInspector.
 * If a cmd line argument is provided, scans that file directly.
 * If no argument, launches JFileChooser for the user to pick a file.
 */
public class FileScan {

    public static void main(String[] args) {

        File selectedFile = null;

        // Check if a command line argument was provided
        if (args.length > 0) {
            // --- CMD LINE MODE: use the argument as the file name ---
            String fileName = args[0];

            // Look for the file in the current directory
            selectedFile = new File(fileName);

            if (!selectedFile.exists()) {
                System.out.println("File not found: " + fileName);
                System.out.println("Make sure the file is in the same directory as FileScan.class");
                return;
            }

            System.out.println("Running in CMD line mode.");
            System.out.println("File argument received: " + fileName);

        } else {
            // --- INTERACTIVE MODE: launch JFileChooser ---
            System.out.println("No argument provided. Launching file chooser...");

            String srcPath = System.getProperty("user.dir") + File.separator + "src";
            JFileChooser chooser = new JFileChooser(srcPath);
            chooser.setDialogTitle("Select a Text File to Scan");

            int result = chooser.showOpenDialog(null);

            if (result != JFileChooser.APPROVE_OPTION) {
                System.out.println("No file selected. Exiting.");
                return;
            }

            selectedFile = chooser.getSelectedFile();
        }

        // --- Scan the file ---
        scanFile(selectedFile);
    }

    /**
     * Reads the file line by line and prints a summary report.
     */
    private static void scanFile(File file) {
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try {
            List<String> lines = Files.readAllLines(file.toPath());

            System.out.println("\n===== FILE CONTENTS =====");

            for (String line : lines) {
                System.out.println(line);

                lineCount++;

                // Count words
                if (!line.trim().isEmpty()) {
                    String[] words = line.trim().split("\\s+");
                    wordCount += words.length;
                }

                // Count characters (not counting newline)
                charCount += line.length();
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        // --- Print summary report ---
        System.out.println("\n===== FILE SUMMARY REPORT =====");
        System.out.println("File Name  : " + file.getName());
        System.out.println("Lines      : " + lineCount);
        System.out.println("Words      : " + wordCount);
        System.out.println("Characters : " + charCount);
        System.out.println("================================");
    }
}   