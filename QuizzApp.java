import java.util.*;

public class QuizzApp {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Questions> questions = new ArrayList<>();

        questions.add(new Questions(
                "1. What is JVM?",
                Arrays.asList("Java Virtual Machine", "Java Variable Method", "Joint Virtual Machine", "None"),
                1));

        questions.add(new Questions(
                "2. Which keyword is used for inheritance?",
                Arrays.asList("implement", "extends", "inherits", "super"),
                2));

        questions.add(new Questions(
                "3. Which collection does not allow duplicates?",
                Arrays.asList("List", "ArrayList", "Set", "Vector"),
                3));

        questions.add(new Questions(
                "4. Which method is the entry point of a Java program?",
                Arrays.asList("start", "run" , "init" , "main" ),
                4));

        int score = 0;   
        for (Questions q : questions) {
            System.out.println(q.getQuestionText());

            List<String> opts = q.getOptions();
            for (int i = 0; i < opts.size(); i++) {
                System.out.println((i + 1) + ". " + opts.get(i));
            }

            System.out.print("Enter your answer (1-4): ");
            int userAnswer = scanner.nextInt();

            if (userAnswer == q.getCorrectAnswer()) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong!\n");
            }
        }

        System.out.println("Quiz Finished!");
        System.out.println("Your score: " + score + "/" + questions.size());

        scanner.close();
    }
}