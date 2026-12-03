
import java.io.File;
import java.io.IOException;

public class InvoiceFileOps {

    public static void main(String[] args) {

        // Create a folder named invoices.
        File folder = new File("invoices");

        // mkdir() creates the directory if it does not already exist.
        if (folder.mkdir()) {
            System.out.println("Invoices folder created successfully.");
        } else {
            System.out.println("Invoices folder already exists or could not be created.");
        }

        // Create a File object for invoice-001.txt inside invoices folder.
        File invoiceFile = new File(folder, "invoice-001.txt");

        try {

            // createNewFile() creates a new empty file.
            // It returns true if the file is created successfully.
            if (invoiceFile.createNewFile()) {
                System.out.println("Invoice file created successfully.");
            } else {
                System.out.println("Invoice file already exists.");
            }

        } catch (IOException e) {
            System.err.println("Error creating invoice file: " + e.getMessage());
        }

        // exists() checks whether the file or directory exists.
        System.out.println("\n===== FILE INFORMATION =====");
        System.out.println("File exists: " + invoiceFile.exists());

        // getName() returns the file name.
        System.out.println("File name: " + invoiceFile.getName());

        // getAbsolutePath() returns the complete file path.
        System.out.println("Absolute path: " + invoiceFile.getAbsolutePath());

        // canRead() checks whether the file can be read.
        System.out.println("Can read: " + invoiceFile.canRead());

        // canWrite() checks whether the file can be modified.
        System.out.println("Can write: " + invoiceFile.canWrite());

        // isFile() checks whether the path represents a regular file.
        System.out.println("Is a file: " + invoiceFile.isFile());

        // isDirectory() checks whether the path represents a directory.
        System.out.println("Is a directory: " + folder.isDirectory());
    }
}
