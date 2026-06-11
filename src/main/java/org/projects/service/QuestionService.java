package org.projects.service;

import org.projects.dao.QuestionDao;
import org.projects.entity.Question;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class QuestionService {
    QuestionDao questionDao = new QuestionDao();
    public void addQuestion(Question question) {
        boolean added = QuestionDao.addQuestion(question);

        if(added){
            System.out.println("Added.");
        }else{
            System.out.println("Not added.");
        }
    }



    public void deleteQuestion(Scanner sc) {
        ArrayList<Question> questions = questionDao.showAllQuestion();
        if(questions.isEmpty()){
            System.out.println("No question found.");
            return;
        }
        System.out.println("Available question : ");
        System.out.println("ID \tQuestion");
        Set<Integer> ids = new HashSet<>();
        for(Question q : questions){
            System.out.println(q.getId() + ".\t"+q.getQuestionText());
            ids.add(q.getId());
        }
        System.out.print("Choose question ID to delete : ");
        int id = sc.nextInt();
        sc.nextLine();
        if(!ids.contains(id)){
            System.out.println("Invalid choice");
            return;
        }

        boolean deleted =  questionDao.deleteQuestion(id);
        if(deleted){
            System.out.println("Deleted.");
        }else{
            System.out.println("Not Deleted.");
        }

    }

    public void updateQuestion(Scanner sc) {
        ArrayList<Question> questions = questionDao.showAllQuestion();
        if(questions.isEmpty()){
            System.out.println("No question found.");
            return;
        }
        System.out.println("Available question : ");
        System.out.println("ID \tQuestion");
        Set<Integer> ids = new HashSet<>();
        for(Question q : questions){
            System.out.println(q.getId() + ".\t"+q.getQuestionText());
            ids.add(q.getId());
        }
        System.out.print("Choose question ID to update : ");
        int id = sc.nextInt();
        sc.nextLine();
        if(!ids.contains(id)){
            System.out.println("Invalid choice");
            return;
        }
        System.out.println("Enter the updated description for the question no "+id + ". ");
        String questionText2 = sc.nextLine();
        boolean updated = questionDao.updateQuestion(questionText2,id);
        if(updated){
            System.out.println("Updated.");
        }else{
            System.out.println("Not Updated.");
        }
    }

    public void showAllQuestion() {
        ArrayList<Question> questions = questionDao.showAllQuestion();
        if(questions.isEmpty()){
            System.out.println("No question found.");
            return;
        }
        System.out.println("Available question : ");
        System.out.println("ID \tQuestion");

        for(Question q : questions){
            System.out.println(q.getId() + ".\t"+q.getQuestionText());

        }
    }
}
