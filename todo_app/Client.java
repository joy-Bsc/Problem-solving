package todo_app;

import java.util.Scanner;

public class Client {
    public static void showMenu(App appObject){
        Scanner scan = new Scanner(System.in);
        String choice="";
        int id;
        String taskName;

        while(true){
            System.out.println("1. Add Task");
            System.out.println("2. Show All Tasks");
            System.out.println("3. Press Q to Quit ");
            System.out.println("[Enter ant key that would not work]");

            choice = scan.nextLine();
            if (choice.equals("1")){
                System.out.println("Enter ID and Name of the Task Separated bt Space");
                id = scan.nextInt();
                taskName = scan.nextLine();
                appObject.addTodo(id,taskName);
            }
            else if (choice.equals("2")){
                appObject.showTodoList();
            }
            else if (choice.equals("Q")){
                break;
            }
        }

    }
    public static void main(String[] args) {
        App appObject = new App();
        showMenu(appObject);
    }
}
