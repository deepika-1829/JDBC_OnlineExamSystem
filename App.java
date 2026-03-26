package com.examly;

import java.util.Scanner;

import com.examly.Entity.Member;
import com.examly.Entity.Question;
import com.examly.Service.ExamService;
import com.examly.Util.DBConnection;
import com.examly.Dao.MemberDao;
import com.examly.Dao.MemberDaoInterface;
import com.examly.Dao.QuestionDao;
import com.examly.Dao.QuestionDaoInterface;


public class App 
{
    public static void main( String[] args )
    {
        Scanner sc = new Scanner(System.in);
        QuestionDaoInterface qDao = new QuestionDao();
        MemberDaoInterface mDao = new MemberDao();
        ExamService exam = new ExamService();

        while (true) {
            System.out.println("\n1. Admin\n2. User\n3. Exit");
            int choice = sc.nextInt();

            switch (choice) {

                case 1: 
                    System.out.println("1.Add 2.Update 3.View");
                    int a = sc.nextInt();

                    if (a == 1) {
                        sc.nextLine();
                        System.out.print("Enter Question: ");
                        String q = sc.nextLine();

                        System.out.print("A: "); 
                        String A = sc.nextLine();
                        System.out.print("B: ");
                        String B = sc.nextLine();
                        System.out.print("C: "); 
                        String C = sc.nextLine();
                        System.out.print("D: "); String D = sc.nextLine();

                        System.out.print("Correct Answer (A/B/C/D): ");
                        char ans = sc.next().charAt(0);

                        qDao.addQuestion(new Question(q, A, B, C, D, ans));
                    }

                    else if (a == 2) {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Question: ");
                        String newQ = sc.nextLine();
                        qDao.updateQuestion(id, newQ);
                    }

                    else {
                        qDao.getAllQuestions().forEach(q -> 
                            System.out.println(q.getQuestionId() + " " + q.getQuestionText())
                        );
                    }
                    break;

                case 2: // User
                    System.out.println("1.Register 2.Give Exam");
                    int u = sc.nextInt();

                    if (u == 1) {
                        sc.nextLine();
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        mDao.register(new Member(name, email));
                    } else {
                        exam.giveExam();
                    }
                    break;

                case 3:
                    System.exit(0);
            }
        }
    }
}
