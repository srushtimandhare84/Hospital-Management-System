package main;

import java.util.Scanner;
import model.Patient;
import dao.PatientDAO;

public class MainApp {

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
    }
}
