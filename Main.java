import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    
    public static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        boolean running = true;
        
            while (running){
                System.out.println("[1]. Start");
                System.out.println("[2]. Exit");
                int choice = sc.nextInt(); sc.nextLine();
                switch (choice) {
                    case 1:
                        clearScreen();
                        startGame();
                        running = false;
                        break;
                    case 2:
                        System.out.println("Thanks");
                        running = false;
                        break;
                    default:
                        System.out.println("Not in the choices");

                        break;
                }
            }
         }  
    public static void startGame() {
        boolean running = true;

        System.out.println("Hello baby, What's your name?");

        System.out.println("[1] Safe");
        System.out.println("[2] Neutral");
        System.out.println("[3] Danger");
        
        int choice = sc.nextInt();

        while (running){
            switch (choice) {
            case 1: 
                scenarioSafe1();
                running = false;
                break;
            case 2:
                scenarioNeutral1();
                running = false;
                break;
            case 3:
                scenarioDanger1();
                running = false;
                break;
            default:
                System.out.println("Invalid");
                break;

        }
    }
}

    public static void scenarioSafe1(){

    }

    public static void scenarioNeutral1(){
        
    }

    public static void scenarioDanger1(){
        
    }

    // ---------------------- neutral ending ------------------ //
    public static void neutralEnding() {
        System.out.println("Chat Ended");
    
    } 




    public static void clearScreen() {
        System.out.print("\033[H\033[2J]");
        System.out.flush();
    }
    public static void typePrint(String text) {
        typePrint(text, 50);

    }
    public static void typePrint(String text, int delay) {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            try {
                Thread.sleep(delay);
            } 
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

