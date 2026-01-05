
import  java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);

        System.out.println("Welcome to guessing game ");
        System.out.println("Enter your name: ");

        String name=sc.nextLine();

        System.out.println("Hello "+name+",let's start game!");
        SmartGuessingGame.startGame(sc);


        sc.close();

    }
}
