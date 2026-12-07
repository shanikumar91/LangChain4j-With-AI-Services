package com.example;
import com.example.dto.DayPlan;
import com.example.dto.StudyPlan;
import com.example.service.ChatHelper;
import java.util.Scanner;
public class App 
{
    public static void main( String[] args )
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("--------Welcome to ChatBot--------");
        System.out.println("Start conversation with ChatBot.....");
        System.out.println("Press One in English to create study plan:");
        System.out.println("Press any time 'quit' to exit ");
        System.out.println();

        while (true){
            System.out.print("You: ");
            String input = sc.nextLine();
            if(input.trim().equalsIgnoreCase("quit")){
                System.out.println("Exiting ChatBot...");
                System.out.println("Thank you for using ChatBot");
                break;
            }
            if(input.trim().equalsIgnoreCase("one")){
                System.out.println("Enter the topic");
                String topic = sc.nextLine();
                StudyPlan studyPlan =  ChatHelper.prepareStudyPlan(topic);
                System.out.println("-----Study Plan for topic "+studyPlan.planTitle()+" -----");
                System.out.println("Numbers of days to follow "+studyPlan.numberOfDays());
                System.out.println("Hours per day "+studyPlan.hoursPerDay());

                System.out.println("\n----- Day Plans-----");

                for (DayPlan dayPlan : studyPlan.dayPlan()) {

                    System.out.println("Day "+dayPlan.dayNumber()+": " + dayPlan.title());

                    System.out.println("Content: "
                            + dayPlan.content());

                    System.out.println("Practice Question: " + dayPlan.practiceQuestions());

                    System.out.println("------------------------");
                }
                continue;
            }
            String response = ChatHelper.getResponse(input);
            System.out.println("ChatBot: " + response);
            System.out.println("Hare Krishna");

        }
    }
}
