package org.projects.pojo;

public class QuestionAnswer {
    int id;
    String question;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public QuestionAnswer(String question, String answer,int id) {
        this.question = question;
        this.answer = answer;
        this.id = id;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    String answer;

    @Override
    public String toString() {
        return
                  id +
                ".) Ques : " + question + '\n' +
                "    Ans. " + answer  + '\n';
    }
}
