// Name: Itay Ben Shitrit
// ID: 212630859
package assignment1;

import java.io.*;
import java.util.Scanner;

public class StudentsReport {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first file name (e.g., CS.txt): ");
        String file1 = input.nextLine();

        System.out.print("Enter second file name (e.g., hedva.txt): ");
        String file2 = input.nextLine();

        System.out.print("Enter output file name (e.g., report.txt): ");
        String file3 = input.nextLine();

        try (
            Scanner sc1 = new Scanner(new File(file1));
            Scanner sc2 = new Scanner(new File(file2));
            PrintWriter pw = new PrintWriter(file3)
        ) {
            String line1 = sc1.hasNextLine() ? sc1.nextLine() : null;
            String line2 = sc2.hasNextLine() ? sc2.nextLine() : null;

            while (line1 != null && line2 != null) {
                String[] parts1 = line1.split(" ");
                String[] parts2 = line2.split(" ");

                int id1 = Integer.parseInt(parts1[2]);
                int id2 = Integer.parseInt(parts2[0]);

                if (id1 == id2) {
                    double g1 = Double.parseDouble(parts2[1]);
                    double g2 = Double.parseDouble(parts2[2]);
                    int avg = (int) ((g1 + g2) / 2);

                    pw.println(id1 + " " + parts1[0] + " " + parts1[1] + " " + avg);

                    line1 = sc1.hasNextLine() ? sc1.nextLine() : null;
                    line2 = sc2.hasNextLine() ? sc2.nextLine() : null;
                } else if (id1 < id2) {
                    line1 = sc1.hasNextLine() ? sc1.nextLine() : null;
                } else {
                    line2 = sc2.hasNextLine() ? sc2.nextLine() : null;
                }
            }

            System.out.println("The report file '" + file3 + "' was created successfully.");
        } catch (IOException e) {
            System.out.println("Error reading or writing files: " + e.getMessage());
        }

        input.close();
    }
}
