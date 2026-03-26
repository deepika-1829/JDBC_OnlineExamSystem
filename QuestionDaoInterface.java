package com.examly.Dao;

import java.util.List;

import com.examly.Entity.Question;
;
public interface QuestionDaoInterface {
    void addQuestion(Question q);
    List<Question> getAllQuestions() ;
 void updateQuestion(int id, String newText);

}
