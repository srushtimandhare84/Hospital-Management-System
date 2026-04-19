package main;

import java.util.Scanner;
import dao.PatientDAO;
import model.Patient;

public class AddPatient {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();

        System.out.println("Enter Patient Name:");
        String name = sc.nextLine();

        System.out.println("Enter Age:");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.println("Enter Gender:");
        String gender = sc.nextLine();

        System.out.println("Enter Disease:");
        String disease = sc.nextLine();

        Patient p = new Patient();
        p.setName(name);
        p.setAge(age);
        p.setGender(gender);
        p.setDisease(disease);

        dao.addPatient(p);

        System.out.println("Patient added successfully!");
    }
}
