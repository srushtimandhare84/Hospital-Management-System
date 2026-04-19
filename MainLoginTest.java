package main;

public class MainLoginTest {

    public static void main(String[] args) {

        boolean status = Login.login();

        if (status) {
            System.out.println("Go to Dashboard...");
        } else {
            System.out.println("Exit System...");
        }
    }
}
