package org.projects;

import org.projects.entity.Answer;
import org.projects.entity.Question;
import org.projects.service.AnswerService;
import org.projects.service.QuestionService;

import java.util.Scanner;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Choose one option\n" +
                "1.Add question\n" +
                "2.Show all question\n" +
                "3.Show all the answers\n" +
                "4.Update Question\n" +
                "5.Update Answer\n" +
                "6.Remove question\n" +
                "7.Remove Answer\n" +
                "8.Show Question-Answer\n");
        Scanner sc = new Scanner(System.in);
        System.out.println("Your Choice - ");
        int choice = sc.nextInt();
        sc.nextLine();
        QuestionService questionService = new QuestionService();
        AnswerService answerService = new AnswerService();

        if (choice == 1) {
            System.out.println("Enter question - ");
            String questionText = sc.nextLine();
            System.out.println("Enter the answer - ");
            String answerText = sc.nextLine();

            Question question = new
                    Question();
            question.setQuestionText(questionText);
            Answer answer = new Answer();

            answer.setAnswerText(answerText);

            question.setAnswer(answer);

            questionService.addQuestion(question);


        } else if (choice == 2) {
            questionService.showAllQuestion();
        } else if (choice == 3) {
            answerService.showAllAnswer();
        } else if (choice == 4) {
            questionService.updateQuestion(sc);
        } else if (choice == 5) {
            answerService.updateAnswer(sc);
        } else if (choice == 6) {
            questionService.deleteQuestion(sc);
        } else if (choice == 7) {
            answerService.deleteAnswer(sc);
        } else if (choice == 8) {
            answerService.showQuestionAnswer();
        }
    }
}
