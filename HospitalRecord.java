

import java.io.*;

class PatientRecord<T1, T2> {

    T1 patientID;
    T2 doctorAssigned;

    void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    void displayRecord() {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Doctor Assigned: " + doctorAssigned);
        System.out.println();
    }
}

public class HospitalRecord {
    public static void main(String[] args) throws IOException {

        BufferedReader br =
            new BufferedReader(new InputStreamReader(System.in));

        PatientRecord<String, String> p1 =
            new PatientRecord<String, String>();

        PatientRecord<String, String> p2 =
            new PatientRecord<String, String>();

        System.out.print("Enter Alphanumeric Patient ID: ");
        String id1 = br.readLine();

        System.out.print("Enter Doctor Name: ");
        String d1 = br.readLine();

        p1.addRecord(id1, d1);

        System.out.print("Enter Numeric Patient ID: ");
        String id2 = br.readLine();

        System.out.print("Enter Doctor Name: ");
        String d2 = br.readLine();

        p2.addRecord(id2, d2);

        System.out.println("\nPATIENT RECORDS");

        p1.displayRecord();
        p2.displayRecord();
    }
}
