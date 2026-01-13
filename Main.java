package TaskSchedule;

import java.util.Scanner;

public class Main {
    private static void function_call(String function) {
        String func = function.split(" ")[0].toLowerCase();
        
        Integer time = Integer.parseInt(function.split(" ")[1]);
        if (func.equals("sleep")) {
            if (time < 10000 && time > 0) {
                // execute
                Thread t = Thread.currentThread();
                try {
                    System.out.println("Before sleep: " +t.getState());
                     Thread.sleep(time);
                    System.out.println("After sleep: "+t.getState());
                }catch(Exception e){
                    System.out.println(e);
                }
            }
        }
    }

    private static String function_call_parse(Scanner scanner) {
        System.out.println("input a task in order <task>,<RunTime>");
        String input[] = scanner.nextLine().split(",");
        String function = input[0];
        String time = input[1];
        System.out.println(function + " " + time);
        return function + " " + time;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String function = function_call_parse(scanner);
        try {
            function_call(function);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}