
import java.io.*;
import java.util.ArrayList;

public class MemberRecordManager {

    // File names used to store member records.
    private static final String TEXT_FILE = "members.txt";
    private static final String OBJECT_FILE = "members.dat";

    // Static nested Member class implementing Serializable.
    static class Member implements Serializable {

        private static final long serialVersionUID = 1L;

        private int memberId;
        private String memberName;
        private String membershipType;

        // Constructor initializes member details.
        public Member(int memberId, String memberName, String membershipType) {
            this.memberId = memberId;
            this.memberName = memberName;
            this.membershipType = membershipType;
        }

        // Getter methods provide access to private fields.
        public int getMemberId() {
            return memberId;
        }

        public String getMemberName() {
            return memberName;
        }

        public String getMembershipType() {
            return membershipType;
        }

        // Converts member details into a readable String.
        @Override
        public String toString() {
            return "Member ID: " + memberId
                    + " | Name: " + memberName
                    + " | Membership: " + membershipType;
        }
    }

    public static void main(String[] args) {

        // Create an ArrayList to store Member objects.
        ArrayList<Member> members = new ArrayList<>();

        members.add(new Member(101, "Pratiksha", "Premium"));
        members.add(new Member(102, "Rahul", "Standard"));
        members.add(new Member(103, "Sneha", "Gold"));

        System.out.println("===== MEMBER RECORD MANAGER =====");

        // Create the text file if it does not exist and check its properties.
        File memberFile = new File(TEXT_FILE);

        if (createAndCheckFile(memberFile)) {

            // Write member records into the text file.
            writeMembersToText(members, memberFile);

            // Read and display member records from the text file.
            readMembersFromText(memberFile);

            // Serialize Member objects into a binary file.
            serializeMembers(members);

            // Read and display deserialized Member objects.
            deserializeMembers();
        }
    }

    // Creates the file if missing and displays its properties.
    private static boolean createAndCheckFile(File file) {

        try {

            // exists() checks whether the file already exists.
            if (file.exists()) {
                System.out.println("Members file already exists.");
            } else {

                // createNewFile() creates an empty file.
                if (file.createNewFile()) {
                    System.out.println("Members file created successfully.");
                } else {
                    System.out.println("Unable to create members file.");
                    return false;
                }
            }

            System.out.println("\n===== FILE PROPERTIES =====");

            // getName() returns the file name.
            System.out.println("File name: " + file.getName());

            // getAbsolutePath() returns the complete file path.
            System.out.println("Absolute path: " + file.getAbsolutePath());

            // canRead() checks whether the file is readable.
            System.out.println("Can read: " + file.canRead());

            // canWrite() checks whether the file is writable.
            System.out.println("Can write: " + file.canWrite());

            // isFile() checks whether the path represents a regular file.
            System.out.println("Is a file: " + file.isFile());

            return true;

        } catch (IOException e) {
            System.err.println("Error creating or checking file: "
                    + e.getMessage());
            return false;
        }
    }

    // Writes member records using FileWriter, BufferedWriter and PrintWriter.
    private static void writeMembersToText(
            ArrayList<Member> members, File file) {

        // FileWriter writes character data.
        // BufferedWriter improves writing efficiency using buffering.
        // PrintWriter provides convenient print and println methods.
        // try-with-resources automatically closes all wrapped resources.
        try (PrintWriter writer = new PrintWriter(
                new BufferedWriter(new FileWriter(file)))) {

            writer.println("===== MEMBER RECORDS =====");

            // Write each member's details into the text file.
            for (Member member : members) {
                writer.println(member);
            }

            // PrintWriter suppresses some writing errors.
            // checkError() detects whether a write error occurred.
            if (writer.checkError()) {
                throw new IOException("Unable to write member records.");
            }

            System.out.println("\nMember records written successfully.");

        } catch (IOException e) {
            System.err.println("Error writing member records: "
                    + e.getMessage());
        }
    }

    // Reads member records using FileReader and BufferedReader.
    private static void readMembersFromText(File file) {

        // FileReader reads character data from the file.
        // BufferedReader provides efficient line-by-line reading.
        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            System.out.println("\n===== MEMBERS FROM TEXT FILE =====");

            String line;

            // readLine() reads one line at a time.
            // It returns null when the end of the file is reached.
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (FileNotFoundException e) {

            // Handles the case where the file cannot be found or opened.
            System.err.println("Members text file not found: " + file.getName());

        } catch (IOException e) {

            // Handles other file reading errors.
            System.err.println("Error reading member records: "
                    + e.getMessage());
        }
    }

    // Serializes Member objects into members.dat.
    private static void serializeMembers(ArrayList<Member> members) {

        // FileOutputStream writes bytes into the binary file.
        // ObjectOutputStream converts Java objects into byte streams.
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(OBJECT_FILE))) {

            // writeObject() serializes the complete ArrayList.
            output.writeObject(members);

            System.out.println("\nMember objects serialized successfully.");

        } catch (IOException e) {
            System.err.println("Error serializing members: " + e.getMessage());
        }
    }

    // Deserializes Member objects from members.dat.
    private static void deserializeMembers() {

        // FileInputStream reads bytes from the binary file.
        // ObjectInputStream converts stored bytes back into Java objects.
        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(OBJECT_FILE))) {

            // readObject() retrieves the serialized object.
            // Type casting converts Object into ArrayList<Member>.
            @SuppressWarnings("unchecked")
            ArrayList<Member> savedMembers =
                    (ArrayList<Member>) input.readObject();

            System.out.println("\n===== DESERIALIZED MEMBER RECORDS =====");

            // Display all retrieved Member objects.
            for (Member member : savedMembers) {
                System.out.println(member);
            }

            System.out.println("Total members retrieved: "
                    + savedMembers.size());

        } catch (FileNotFoundException e) {

            System.err.println("Serialized member file not found: "
                    + OBJECT_FILE);

        } catch (IOException e) {

            System.err.println("Error reading serialized members: "
                    + e.getMessage());

        } catch (ClassNotFoundException e) {

            System.err.println("Member class not found: "
                    + e.getMessage());
        }
    }
}

/*
 * CLASSES AND CONCEPTS USED:
 *
 * 1. File:
 *    Creates members.txt and checks file properties.
 *
 * 2. FileWriter:
 *    Writes character data into the text file.
 *
 * 3. BufferedWriter:
 *    Improves writing efficiency using a buffer.
 *
 * 4. PrintWriter:
 *    Provides convenient print() and println() methods.
 *
 * 5. FileReader:
 *    Reads character data from the text file.
 *
 * 6. BufferedReader:
 *    Reads text efficiently, line by line.
 *
 * 7. Serializable:
 *    Allows Member objects to be serialized.
 *
 * 8. FileOutputStream:
 *    Writes binary data into members.dat.
 *
 * 9. ObjectOutputStream:
 *    Serializes Member objects.
 *
 * 10. FileInputStream:
 *     Reads binary data from members.dat.
 *
 * 11. ObjectInputStream:
 *     Deserializes Member objects.
 *
 * 12. IOException:
 *     Handles general file input/output errors.
 *
 * 13. FileNotFoundException:
 *     Handles missing or inaccessible files.
 *
 * 14. ClassNotFoundException:
 *     Handles errors when the serialized class cannot be found.
 *
 * 15. try-with-resources:
 *     Automatically closes readers, writers and streams.
 *
 * 16. ArrayList:
 *     Stores multiple Member objects.
 *
 * 17. Encapsulation:
 *     Member fields are private and accessed through getters.
 */
