package org.projects.service;

import org.projects.dao.AnswerDao;
import org.projects.dao.QuestionDao;
import org.projects.entity.Answer;
import org.projects.entity.Question;
import org.projects.pojo.QuestionAnswer;

import java.util.*;

public class AnswerService {

    public void deleteAnswer(Scanner sc) {
        AnswerDao answerDao = new AnswerDao();
        List<Answer> answers = answerDao.showAllAnswer();
        if(answers.isEmpty()){
            System.out.println("No answer found.");
            return;
        }

        Set<Integer> ids = new HashSet<>();

        System.out.println("Here is all the answers.");
        System.out.println("ID \tAnswer");
        for(Answer ans : answers){
            System.out.println(ans.getId() + " \t" + ans.getAnswerText());
            ids.add(ans.getId());
        }
        System.out.print("Choose the answer Id to delete the answer : ");
        int id = sc.nextInt();
        sc.nextLine();

        if(!ids.contains(id)){
            System.out.println("Invalid ID.");
            return;
        }

      try{
          boolean deleted = answerDao.deleteAnswer(id);
          if(deleted){
              System.out.println("Deleted.");
          }else{
              System.out.println("Not Deleted.");
          }
      } catch (Exception e) {
          System.out.println("Can't delete the answer.");
      }



    }

    public void updateAnswer(Scanner sc) {
        AnswerDao answerDao = new AnswerDao();
        List<Answer> answers = answerDao.showAllAnswer();
        if(answers.isEmpty()){
            System.out.println("No answer found.");
            return;
        }

        Set<Integer> ids = new HashSet<>();

        System.out.println("Here is all the answers.");
        System.out.println("ID \tAnswer");
        for(Answer ans : answers){
            System.out.println(ans.getId() + " \t" + ans.getAnswerText());
            ids.add(ans.getId());
        }
        System.out.print("Choose the answer Id to update the answer : ");
        int id = sc.nextInt();
        sc.nextLine();

        if(!ids.contains(id)){
            System.out.println("Invalid ID.");
            return;
        }
        System.out.println("Enter the updated answer : ");
        String answerText2 = sc.nextLine();
        try{
            boolean updated = answerDao.updateAnswer(id,answerText2);
            if(updated){
                System.out.println("Updated.");
            }else{
                System.out.println("Not Updated.");
            }
        } catch (Exception e) {
            System.out.println("Can't update the answer.");
        }

    }

    public void showAllAnswer() {
        AnswerDao answerDao = new AnswerDao();
        List<Answer> answers = answerDao.showAllAnswer();
        if(answers.isEmpty()){
            System.out.println("No answer found.");
            return;
        }



        System.out.println("Here is all the answers.");
        System.out.println("ID \tAnswer");
        for(Answer ans : answers){
            System.out.println(ans.getId() + " \t" + ans.getAnswerText());

        }
    }

    public void showQuestionAnswer() {
        QuestionDao questionDao = new QuestionDao();
        List<QuestionAnswer> questionAnswers = questionDao.getAllQuestionAnswer();

        if(questionAnswers.isEmpty()){
            System.out.println("No data found.");
        }else{

            for(QuestionAnswer qa : questionAnswers){
                System.out.println(qa);
            }
        }
    }
}
