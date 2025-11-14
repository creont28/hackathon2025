import java.lang.reflect.Type;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            clearScreen();
            System.out.println("\r\n" + //
                        "         .------------------------------------------------.\r\n" + //
                        "        :  .--------------------------------------------.  :\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |--------------------------------------------- | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                   STRANGER                   | |\r\n" + //
                        "        | |                    DANGER                    | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |______________________________________________| |\r\n" + //
                        "        | |  1) Start            |  2) Exit              | |\r\n" + //
                        "        | |                      |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        : '----------------------------------------------' :\r\n" + //
                        "        \\                      Azzer                       /\r\n" + //
                        "         '------------------------------------------------'\r\n" + //
                        "");

            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        clearScreen();
                        startGame();
                        running = false; 
                        break;
                    case 2:
                        System.out.println("\r\n" + //
                        "         .------------------------------------------------.\r\n" + //
                        "        :  .--------------------------------------------.  :\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |--------------------------------------------- | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |              Thanks for playing!             | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |______________________________________________| |\r\n" + //
                        "        | |                      |                       | |\r\n" + //
                        "        | |                      |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        : '----------------------------------------------' :\r\n" + //
                        "        \\                      Azzer                       /\r\n" + //
                        "         '------------------------------------------------'\r\n" + //
                        "");
                        running = false;
                        break;
                    default:
                        System.out.println("Not in the choices. Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1 or 2).");
                sc.nextLine(); 
            }
        }
    }

    public static void startGame() {
        boolean running = true;
        
        clearScreen();
        typePrint("I'm Filipi\n\n");
        typePrint("I always wake up in the middle of the night... \r\n" + //
                        "with the feeling that someone is watching me.. \r\n" + //
                        "It's been happening quite a lot lately....\r\n" + //
                        "might as well distract myself on my computer...\n\n",50);
            
        while (running) {
            typePrint("Do you want to start now\n");
            System.out.print("[1] Yes\n");
            System.out.print("[2] No\n");

            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                clearScreen();

                switch (choice) {
                    case 1:
                        mainGame();
                        running = false; 
                        break;
                    case 2:
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                sc.nextLine(); 
            }
        }
    }

        public static void mainGame() {
        boolean running = true;

        System.out.println("");  
        System.out.println("\r\n" + //
                        "         .------------------------------------------------.\r\n" + //
                        "        :  .--------------------------------------------.  :\r\n" + //
                        "        | | @H0tmomma_                                   | |\r\n" + //
                        "        | |--------------------------------------------- | |\r\n" + //
                        "        | |> Hi                                          | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |______________________________________________| |\r\n" + //
                        "        | |  1) Hi         | 2) What      | 3) Ignore    | |\r\n" + //
                        "        | |                |              |              | |\r\n" + //
                        "        | |                |              |              | |\r\n" + //
                        "        | |                |              |              | |\r\n" + //                        
                        "        : '----------------------------------------------' :\r\n" + //
                        "        \\                      Azzer                       /\r\n" + //
                        "         '------------------------------------------------'\r\n" + //
                        "");
    
        while (running) {

            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        hiScene();
                        running = false; 
                        break;
                    case 2:
                        whatScene1();
                        running = false; 
                        break;
                    case 3:
                        ignore();
                        running = false; 
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                sc.nextLine(); 
            }
        }
    }
     // ------------First choice Scene 1------------------- //
        public static void hiScene() {
        boolean running = true;
        clearScreen();
           
        System.out.println("\r\n" + //
                        "         .------------------------------------------------.\r\n" + //
                        "        :  .--------------------------------------------.  :\r\n" + //
                        "        | | @H0tmomma_                                   | |\r\n" + //
                        "        | |--------------------------------------------- | |\r\n" + //
                        "        | | > How are you doing                          | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |______________________________________________| |\r\n" + //
                        "        | |  1) Good             |  2) Okay              | |\r\n" + //
                        "        | |                      |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        : '----------------------------------------------' :\r\n" + //
                        "        \\                      Azzer                       /\r\n" + //
                        "         '------------------------------------------------'\r\n" + //
                        "");
        
        while (running) {


            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        bothScene2();
                        running = false; 
                        break;
                    case 2:
                        bothScene2();
                        running = false; 
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                sc.nextLine(); 
            }
        }
    }
         // ------------Both Choice Scene 2------------------- //
        public static void bothScene2() {
        boolean running = true;
        clearScreen();
        System.out.println("\r\n" + //
                        "         .------------------------------------------------.\r\n" + //
                        "        :  .--------------------------------------------.  :\r\n" + //
                        "        | | @H0tmomma_                                   | |\r\n" + //
                        "        | |--------------------------------------------- | |\r\n" + //
                        "        | |> Cool wanna hangout? :)                      | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |______________________________________________| |\r\n" + //
                        "        | |  1) Okay             |  2) No                | |\r\n" + //
                        "        | |                      |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        : '----------------------------------------------' :\r\n" + //
                        "        \\                      Azzer                       /\r\n" + //
                        "         '------------------------------------------------'\r\n" + //
                        "");
        
        while (running) {  

            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        choiceAScene3();
                        running = false; 
                        break;
                    case 2:
                        choiceBScene3();
                        running = false; 
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                sc.nextLine(); 
            }
        }
    }
     // ------------Choice A Scene 3------------------- //
        public static void choiceAScene3() {
        boolean running = true;
        clearScreen();
        System.out.println("\r\n" + //
                        "         .------------------------------------------------.\r\n" + //
                        "        :  .--------------------------------------------.  :\r\n" + //
                        "        | | @H0tmomma_                                   | |\r\n" + //
                        "        | |--------------------------------------------- | |\r\n" + //
                        "        | |> Where are you from so we can meet?          | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |______________________________________________| |\r\n" + //
                        "        | |  1) I'm near LSPU    |                       | |\r\n" + //
                        "        | |                      |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        : '----------------------------------------------' :\r\n" + //
                        "        \\                      Azzer                       /\r\n" + //
                        "         '------------------------------------------------'\r\n" + //
                        "");
        
        while (running) {
          
            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:

                        System.out.print("\nX: I know, I see you over here :)");
                        pause(150);
                        System.out.print("\nYou: I know, I see you over here :)");
                        pause(150);
                        System.out.print("\nX: Did you lock your door?");
                        pause(150);
                        System.out.print("\nYou: What are you saying?\r\n");
                        pause(150);
                        System.out.print("You: Hello? ");
                        pause(150);
                        System.out.print("\nGame Over, The stranger found you...");
                        pause(150);
                        running = false; 
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                sc.nextLine(); 
            }
        }
    }
         // ------------Choice b Scene 3------------------- //
        public static void choiceBScene3() {
        boolean running = true;
        clearScreen();
        System.out.println("\r\n" + //
                        "         .------------------------------------------------.\r\n" + //
                        "        :  .--------------------------------------------.  :\r\n" + //
                        "        | | @H0tmomma_                                   | |\r\n" + //
                        "        | |--------------------------------------------- | |\r\n" + //
                        "        | | > Why                                        | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |______________________________________________| |\r\n" + //
                        "        | |  1) I don't want to  | 2) My mom says I cant | |\r\n" + //
                        "        | |                      |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        : '----------------------------------------------' :\r\n" + //
                        "        \\                      Azzer                       /\r\n" + //
                        "         '------------------------------------------------'\r\n" + //
                        "");
        
        while (running) {
 
            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        bothScene4();
                        running = false; 
                        break;
                    case 2:
                        bothScene4();
                        running = false; 
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                sc.nextLine(); 
            }
        }
    }
             // ------------Both Scene 4------------------- //
        public static void bothScene4() {
        boolean running = true;
        clearScreen();
        System.out.println("\r\n" + //
                        "         .------------------------------------------------.\r\n" + //
                        "        :  .--------------------------------------------.  :\r\n" + //
                        "        | | @H0tmomma_                                   | |\r\n" + //
                        "        | |--------------------------------------------- | |\r\n" + //
                        "        | | > Oh okay, Can I know your name?             | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |______________________________________________| |\r\n" + //
                        "        | | 1) My name is Filipi | 2) I'm not suppose    | |\r\n" + //
                        "        | |                      |to give it to strangers| |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        : '----------------------------------------------' :\r\n" + //
                        "        \\                      Azzer                       /\r\n" + //
                        "         '------------------------------------------------'\r\n" + //
                        "");
        
        while (running) {  

            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        System.out.print("\nX: Hi... Filipi :) ");
                        pause(150);
                        System.out.print("\nX: You are alone right? ");
                        pause(150);
                        System.out.print("\nYou: How did u know?");
                        pause(150);
                        System.out.print("\n X: I'd lock the door :)");
                        pause(150);
                        System.out.print("\nYou: Huh?!");
                        pause(150);
                        System.out.print("\nYou: DID YOU OPEN THE DOOR?");
                        pause(150);
                        System.out.print("\nYou: DONT COME ANY CLOSER!");
                        pause(150);
                        System.out.print("\nGame Over, The stranger found you...");
                        pause(150);
                        running = false; 
                        break;
                    case 2:
                        choiceBScene5();
                        running = false; 
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                sc.nextLine(); 
            }
        }
    }
                 // ------------Choice B Scene 5------------------- //
        public static void choiceBScene5() {
        boolean running = true;
        clearScreen();
        System.out.println("\r\n" + //
                        "         .------------------------------------------------.\r\n" + //
                        "        :  .--------------------------------------------.  :\r\n" + //
                        "        | | @H0tmomma_                                   | |\r\n" + //
                        "        | |--------------------------------------------- | |\r\n" + //
                        "        | | > I'm not a Stranger... I'm ^*^(^)^(,        | |\r\n" + //
                        "        | |   we've met before.. ;) hehe                 | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |______________________________________________| |\r\n" + //
                        "        | |  1) ??? Im still not |  2) Okay...?          | |\r\n" + //
                        "        | |      giving my name  |    I'm Filipi...      | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        : '----------------------------------------------' :\r\n" + //
                        "        \\                      Azzer                       /\r\n" + //
                        "         '------------------------------------------------'\r\n" + //
                        "");
        
        while (running) { 

            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        System.out.println("X: You're a smart one...");
                        pause(150);
                        System.out.println("X: I'll let you go this time...:)");
                        pause(150);
                        System.out.println("You: What?");
                        pause(150);
                        System.out.println("-Chat Ended-");
                        pause(150);
                        System.out.println("Game Over, You survived... for now :)");
                        running = false; 
                        break;
                    case 2:
                         System.out.println("X: You look cute when u sleep Filipi...");
                         pause(150);
                         System.out.println("You: What?");
                         pause(150);
                         System.out.println("X: You didn't even lock the door :)");
                         pause(150);
                         System.out.println("You: Huh?!");
                         pause(150);
                         System.out.println("You: DID YOU OPEN THE DOOR?");
                         pause(150);
                         System.err.println("You: GET OUT!!!");
                         pause(150);
                         System.out.println("Game Over, The stranger found you...");
                        running = false; 
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                sc.nextLine(); 
            }
        }
    }

    // -------------What Scenes-------------
     public static void whatScene1() {
        boolean running = true;
        clearScreen();
           
        System.out.println("\r\n" + //
                        "         .------------------------------------------------.\r\n" + //
                        "        :  .--------------------------------------------.  :\r\n" + //
                        "        | | @H0tmomma_                                   | |\r\n" + //
                        "        | |--------------------------------------------- | |\r\n" + //
                        "        | |> How Rude                                    | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |______________________________________________| |\r\n" + //
                        "        | |  1) I Dont Care      |  2) Sorry... Hi?      | |\r\n" + //
                        "        | |                      |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        : '----------------------------------------------' :\r\n" + //
                        "        \\                      Azzer                       /\r\n" + //
                        "         '------------------------------------------------'\r\n" + //
                        "");
        
        while (running) {

            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        
                        whatScene2A();
                        running = false; 
                        break;
                    case 2:
                        hiScene();
                        running = false; 
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                sc.nextLine(); 
            }
        }
    }
 // ----------------What scene 2-----------------
    public static void whatScene2A() {
        boolean running = true;
        clearScreen();
           
          System.out.println("\r\n" + //
                        "         .------------------------------------------------.\r\n" + //
                        "        :  .--------------------------------------------.  :\r\n" + //
                        "        | | @H0tmomma_                                   | |\r\n" + //
                        "        | |--------------------------------------------- | |\r\n" + //
                        "        | |> Are you sure??                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |______________________________________________| |\r\n" + //
                        "        | |  1) What do you want?|  2) (Ignore him)      | |\r\n" + //
                        "        | |                      |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        : '----------------------------------------------' :\r\n" + //
                        "        \\                      Azzer                       /\r\n" + //
                        "         '------------------------------------------------'\r\n" + //
                        "");
        
        while (running) {
  
            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        whatScene3A();
                        running = false; 
                        break;
                    case 2:
                        whatScene3B();
                        running = false; 
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                sc.nextLine(); 
            }
        }
    }

    // ----------------- What Scene 3 A----------------
    public static void whatScene3A() {
        boolean running = true;
        clearScreen();
           
          System.out.println("\r\n" + //
                        "         .------------------------------------------------.\r\n" + //
                        "        :  .--------------------------------------------.  :\r\n" + //
                        "        | | @H0tmomma_                                   | |\r\n" + //
                        "        | |--------------------------------------------- | |\r\n" + //
                        "        | | > You. :)                                    | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |______________________________________________| |\r\n" + //
                        "        | |  1) Weirdo...        |  2) What a creep lol  | |\r\n" + //
                        "        | |                      |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        : '----------------------------------------------' :\r\n" + //
                        "        \\                      Azzer                       /\r\n" + //
                        "         '------------------------------------------------'\r\n" + //
                        "");
        
        while (running) {
         
            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                    // Scene 4 b if both
                        System.out.print("X: You can still act feisty even when you're alone huh\n");
                        typePrint("", 50);
                        System.out.print("You: How did you know I was alone?n");
                        typePrint("", 50);
                        System.out.print("X: :)\n");
                        System.out.print("X: Look outside your window :)n");
                        typePrint("", 50);
                        System.out.print("You: ??\n");
                        typePrint("", 50);
                        System.out.print("You: I don't see anything..n");
                        typePrint("", 50);
                        System.out.print("X: Behind you....\n");
                        typePrint("", 50);
                        System.out.print("Game Over, The killer brutally killed you....\n");
                        running = false; 
                        break;
                    case 2:
                    
                        System.out.print("X: You can still act feisty even when you're alone huh\n");
                        typePrint("", 50);

                        System.out.print("You : How did you know I was alone?n");
                        typePrint("", 50);
                        System.out.print("X: :)\n");
                        typePrint("", 50);

                        System.out.print("X: Look outside your window :)n");
                        typePrint("", 50);
                        System.out.print("You: ??\n");
                        System.out.print("You: I don't see anything..n");
                        typePrint("", 50);

                        System.out.print("X: Behind you....\n");
                        System.out.print("Game Over, The killer brutally killed you....\n");
                        typePrint("", 50);
                        running = false; 
                       
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                sc.nextLine(); 
            }
        }
    }

        public static void whatScene3B() {
        boolean running = true;
        clearScreen();
           
        System.out.println("\r\n" + //
                        "         .------------------------------------------------.\r\n" + //
                        "        :  .--------------------------------------------.  :\r\n" + //
                        "        | | @H0tmomma_                                   | |\r\n" + //
                        "        | |--------------------------------------------- | |\r\n" + //
                        "        | | > Are you ignoring me?                       | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |______________________________________________| |\r\n" + //
                        "        | |  1) (Ignore)         |                       | |\r\n" + //
                        "        | |                      |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        : '----------------------------------------------' :\r\n" + //
                        "        \\                      Azzer                       /\r\n" + //
                        "         '------------------------------------------------'\r\n" + //
                        "");
        
        while (running) {
             
            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        System.out.println("X: Let's see if you can still ignore me.. when I'm near :)");
                        pause(150);
            
                        System.out.println("You: What?)");
                        pause(150);
                        System.out.println("X: I see you.. you look good in that shirt :)");
                        pause(150);
              
                        System.out.println("You: What? where are you?");
                        pause(150);
                        System.out.println("You: Hey!?");
                        pause(150);
                        System.out.println("You: Is that you outside of my window??!?");
              
                        System.out.println("X: You forgot to lock your doors...Filipi ");
                        pause(150);
             
                        System.out.println("Game Over, The stalker brutally killed you..");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                sc.nextLine(); 
            }
        }
    }
// --------------Ignore first choice A------------

public static void ignore(){
    boolean running = true;
        clearScreen();
           
        System.out.println("\r\n" + //
                        "         .------------------------------------------------.\r\n" + //
                        "        :  .--------------------------------------------.  :\r\n" + //
                        "        | | @H0tmomma_                                   | |\r\n" + //
                        "        | |--------------------------------------------- | |\r\n" + //
                        "        | | > Not gonna talk?                            | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |______________________________________________| |\r\n" + //
                        "        | |  1) (Ignore)         |  2) Hi                | |\r\n" + //
                        "        | |                      |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        : '----------------------------------------------' :\r\n" + //
                        "        \\                      Azzer                       /\r\n" + //
                        "         '------------------------------------------------'\r\n" + //
                        "");
        
        while (running) {

            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        // scene A if keep ignoring
                        ignoreScene2A();
                        running = false;
                        break;
                    case 2:
                        // scene B if keep ignoring
                        ignoreScene2B();
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                sc.nextLine(); 
            }
        }
}

// --------------Ignore scene 2------------

public static void ignoreScene2A(){
    boolean running = true;
        clearScreen();
           
         System.out.println("\r\n" + //
                        "         .------------------------------------------------.\r\n" + //
                        "        :  .--------------------------------------------.  :\r\n" + //
                        "        | | @H0tmomma_                                   | |\r\n" + //
                        "        | |--------------------------------------------- | |\r\n" + //
                        "        | | > Are you really gonna ignore me?            | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |                                              | |\r\n" + //
                        "        | |______________________________________________| |\r\n" + //
                        "        | |  1) (Ignore)         |                       | |\r\n" + //
                        "        | |                      |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        | |                   \t |                       | |\r\n" + //
                        "        : '----------------------------------------------' :\r\n" + //
                        "        \\                      Azzer                       /\r\n" + //
                        "         '------------------------------------------------'\r\n" + //
                        "");
        
        while (running) {   

            try {
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        System.out.print("X: its okay i can still see you\n");
                        typePrint("", 50);
                  
                        System.out.print("???");
                        typePrint("", 50);
              
                        System.out.println("Game Over, The stalker immediately killed you");
                        typePrint("", 50);
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                sc.nextLine(); 
            }
        }
}

// --------------Ignore scene 2B------------

    public static void ignoreScene2B(){
        clearScreen();
        mainGame();
    }
    public static void pause(int milliseconds) {
        try {
            Thread.sleep(150);
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
    }
    }
    public static void clearScreen() {

        System.out.print("\033[H\033[2J");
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
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
