package org.projects.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Answer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String answerText;

    public String getAnswerText() {
        return answerText;
    }

    public int getId() {
        return id;
    }

    public void setAnswerText(String answerText) {
        this.answerText = answerText;
    }
}
