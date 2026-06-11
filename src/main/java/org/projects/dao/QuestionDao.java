package org.projects.dao;


import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.projects.entity.Question;
import org.projects.Util.hibernateUtil;
import org.projects.pojo.QuestionAnswer;

import java.util.ArrayList;
import java.util.List;


public class QuestionDao {
   public static boolean addQuestion(Question question) {
        Session session = null;
        Transaction transaction  = null;



       try{
           session = hibernateUtil.getSession();
           if(session == null){
               System.out.println("Session not found.");
               return false;
           }
           transaction = session.beginTransaction();
           session.persist(question);
           transaction.commit();
           return true;

       } catch (Exception e) {
           System.out.println("Error Occurred\nError Message - ");
           System.out.println(e.getMessage());
           if(transaction != null){
               transaction.rollback();
           }
           return false;
       }finally {
           if(session != null && session.isOpen()){
               session.close();

           }
       }

    }
   public ArrayList<Question> showAllQuestion() {
       ArrayList<Question> questionList = new ArrayList<>();
        Session session = null;
        Transaction transaction  = null;

        try{
            session = hibernateUtil.getSession();
            if(session == null){
                System.out.println("Session not found.");
                return questionList;
            }

            transaction = session.beginTransaction();
            Query query = session.createQuery("from Question");
            questionList = (ArrayList<Question>) query.getResultList();

            transaction.commit();
            return questionList;

        } catch (Exception e) {
            System.out.println("Error Occurred\nError Message - ");
            System.out.println(e.getMessage());
            if(transaction != null){
                transaction.rollback();
            }

        }finally {
            if(session != null && session.isOpen()){
                session.close();

            }
        }
        return questionList;
    }
   public boolean deleteQuestion(int id) {
        Session session = null;
        Transaction transaction = null;

        try{
            session = hibernateUtil.getSession();
            transaction = session.beginTransaction();
            Question question = session.find(Question.class,id);
            session.remove((question));
            transaction.commit();
            return true;
        } catch (Exception e) {
            System.out.println("Error happened.\nError Message : ");
            System.out.println(e.getMessage());
            if(transaction != null) transaction.rollback();

        }finally {
            if(session != null && session.isOpen()) session.close();
        }
        return false;
    }
   public boolean updateQuestion(String questionText2, int id) {

        Session session = null;
        Transaction transaction  = null;



        try{
            session = hibernateUtil.getSession();
            if(session == null){
                System.out.println("Session not found.");
                return false;
            }
            transaction = session.beginTransaction();
            Question question = session.find(Question.class,id);
            question.setQuestionText(questionText2);
            session.persist(question);
            transaction.commit();
            return true;

        } catch (Exception e) {
            System.out.println("Error Occurred\nError Message - ");
            System.out.println(e.getMessage());
            if(transaction != null){
                transaction.rollback();
            }
            return false;
        }finally {
            if(session != null && session.isOpen()){
                session.close();

            }
        }
    }

    public List<QuestionAnswer> getAllQuestionAnswer() {

        List<QuestionAnswer> list = new ArrayList<>();


        Session session = null;
        Transaction transaction  = null;



        try{
            session = hibernateUtil.getSession();
            if(session == null){
                System.out.println("Session not found.");
                return list;
            }
            transaction = session.beginTransaction();
//            Query query = session.createQuery("select q.id,questionText,answerText from Question q join Answer a on q.id = a.id", Object.class);
//
//
//            List<Object[]> list2 =  query.getResultList();
//
//
//            for(Object[] qa : list2){
//                int id = (int)qa[0];
//                String ques = (String) qa[1];
//                String ans = (String) qa[2];
//
//                System.out.println(id + ". " + ques);
//                System.out.println(ans);
//                System.out.println();
//
//            }

            Query query = session.createQuery("select  new QuestionAnswer(questionText,answerText,q.id) from Question q join Answer a on q.id = a.id", QuestionAnswer.class);
            list =  query.getResultList();

            transaction.commit();
            return list;

        } catch (Exception e) {
            System.out.println("Error Occurred\nError Message - ");
            System.out.println(e.getMessage());
            if(transaction != null){
                transaction.rollback();
            }
            return list;
        }finally {
            if(session != null && session.isOpen()){
                session.close();

            }
        }





    }
}
