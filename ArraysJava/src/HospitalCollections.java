import java.util.*;

public class HospitalCollections {

    public static void main(String[] args){

        // 1. ArrayList: Stores patient names.
        // ArrayList allows duplicate names and maintains insertion order.
        ArrayList<String> patientName = new ArrayList<>();

        patientName.add("Rahul");
        patientName.add("Pooja");
        patientName.add("Sarika");
        patientName.add("Ganesh");
        patientName.add("Rahul");

        // 2. HashSet: Stores unique hospital departments.
        // HashSet automatically prevents duplicate values.
        // It does not guarantee insertion order.
        HashSet<String> deptName = new HashSet<>();

        deptName.add("General");
        deptName.add("Neurology");
        deptName.add("Cardiology");
        deptName.add("Neurology");

        // 3. HashMap: Stores patient ID as key and patient name as value.
        // HashMap allows fast lookup using a unique patient ID.
        HashMap<Integer,String> patientRecords = new HashMap<>();

        patientRecords.put(100,"Rahul");
        patientRecords.put(101,"Pooja");
        patientRecords.put(102,"Sarika");
        patientRecords.put(103,"Ganesh");

        // 4. Queue: Maintains appointment order.
        // LinkedList implements Queue and follows FIFO order.
        // FIFO means First In, First Out.
        Queue<String> appoitments = new LinkedList<>();

        appoitments.add("Rahul");
        appoitments.add("Pooja");
        appoitments.add("Sarika");


        // Display all patient names.
        System.out.println("===== PATIENT NAMES (ArrayList) =====");
        for(String name: patientName){
                System.out.println(name);
        }

        // Display unique hospital departments.
        System.out.println("\n===== UNIQUE DEPARTMENTS (HashSet) =====");
        for(String departments : deptName){
            System.out.println(departments);
        }

        // Display patient ID and corresponding patient name.
        System.out.println("\n===== PATIENT RECORDS (HashMap) =====");

        for (Integer id : patientRecords.keySet()) {
            System.out.println(
                    "Patient ID: " + id
                            + ", Patient Name: " + patientRecords.get(id)
            );
        }

        // Display appointment queue.
        System.out.println("\n===== APPOINTMENT QUEUE =====");

        for (String patient : appoitments) {
            System.out.println(patient);
        }

        // Process appointments using poll().
        // poll() retrieves and removes the first patient in the queue.
        System.out.println("\n===== PROCESSING APPOINTMENTS =====");

        while (!appoitments.isEmpty()) {

            String currentPatient = appoitments.poll();

            System.out.println("Now attending: " + currentPatient);
        }

        // Display remaining appointments.
        System.out.println("\nRemaining appointments: "
                + appoitments.size());
    }
}


/*
 COLLECTIONS COMPARISON:

 1. ArrayList:
    - Stores patient names.
    - Allows duplicate values.
    - Maintains insertion order.
    - Suitable when we need an ordered list of patients.

 2. HashSet:
    - Stores unique department names.
    - Automatically prevents duplicate values.
    - Does not guarantee insertion order.
    - Suitable when duplicate departments are not required.

 3. HashMap:
    - Stores patient ID as key and patient name as value.
    - Uses key-value pairs.
    - Allows quick lookup using patient ID.
    - Suitable for managing patient records.

 4. Queue:
    - Stores patients waiting for appointments.
    - Follows FIFO (First In, First Out).
    - poll() removes and returns the first patient.
    - Suitable for managing appointment order.

 CONCLUSION:
 Different Java collections are useful for different
 data management requirements.
*/