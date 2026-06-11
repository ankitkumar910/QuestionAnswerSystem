package org.projects.dao;

import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.projects.Util.hibernateUtil;
import org.projects.entity.Answer;
import org.projects.entity.Question;

import java.util.ArrayList;
import java.util.List;

public class AnswerDao {
    public List<Answer> showAllAnswer() {
        Session session = null;
//        Transaction transaction  = null;
        List<Answer> list = new ArrayList<>();


        try{
            session = hibernateUtil.getSession();
            if(session == null){
                System.out.println("Session not found.");
                return list;
            }


            Query query = session.createQuery("from Answer");
            List<Answer> answer = query.getResultList();


            return answer;

        } catch (Exception e) {
            System.out.println("Error Occurred\nError Message - ");
            System.out.println(e.getMessage());
//            if(transaction != null){
//                transaction.rollback();
//            }
            return list;
        }finally {
            if(session != null && session.isOpen()){
                session.close();

            }
        }

    }

    public boolean deleteAnswer(int id) {
        Session session = null;
        Transaction transaction  = null;



        try{
            session = hibernateUtil.getSession();
            if(session == null){
                System.out.println("Session not found.");
                return false;
            }

            transaction = session.beginTransaction();

            Answer answer = session.find(Answer.class,id);
            session.remove(answer);

            transaction.commit();
            return true;

        } catch (Exception e) {
            System.out.println("Error Occurred while deleting the answer.\nError Message - ");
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

    public boolean updateAnswer(int id, String answerText2) {

        Session session = null;
        Transaction transaction  = null;



        try{
            session = hibernateUtil.getSession();
            if(session == null){
                System.out.println("Session not found.");
                return false;
            }
            transaction = session.beginTransaction();
            Answer answer = session.find(Answer.class,id);

            answer.setAnswerText(answerText2);
            session.persist(answer);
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
}
