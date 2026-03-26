package com.examly.Service;

import java.util.List;
import java.util.Scanner;

import com.examly.Dao.QuestionDao;
import com.examly.Dao.QuestionDaoInterface;
import com.examly.Entity.Question;

public class ExamService {
    QuestionDaoInterface dao = new QuestionDao();
    Scanner sc = new Scanner(System.in);

    public void giveExam() {
        List<Question> questions = dao.getAllQuestions();
        int score = 0;
        for (Question q : questions) {
            System.out.println("\n" + q.getQuestionText());
            System.out.println("A. " + q.getOptionA());
            System.out.println("B. " + q.getOptionB());
            System.out.println("C. " + q.getOptionC());
            System.out.println("D. " + q.getOptionD());

            System.out.print("Your Answer: ");
            char ans = sc.next().toUpperCase().charAt(0);

            if (ans == q.getCorrectAnswer()) {
                score++;
            }
        }
        System.out.println(" Your Score: " + score + "/" + questions.size());
    }

}
