package com.examly.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.examly.Entity.Question;
import com.examly.Util.DBConnection;

public class QuestionDao implements QuestionDaoInterface
{
    public void addQuestion(Question q) {
        String sql = "INSERT INTO Question (questionText, optionA, optionB, optionC, optionD, correctAnswer) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, q.getQuestionText());
            ps.setString(2, q.getOptionA());
            ps.setString(3, q.getOptionB());
            ps.setString(4, q.getOptionC());
            ps.setString(5, q.getOptionD());
            ps.setString(6, String.valueOf(q.getCorrectAnswer()));

            ps.executeUpdate();
            System.out.println("Question Added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2. View Questions
    public List<Question> getAllQuestions() {
        List<Question> list = new ArrayList<>();
        String sql = "SELECT * FROM Question";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Question q = new Question();
                q.setQuestionId(rs.getInt("questionId"));
                q.setQuestionText(rs.getString("questionText"));
                q.setOptionA(rs.getString("optionA"));
                q.setOptionB(rs.getString("optionB"));
                q.setOptionC(rs.getString("optionC"));
                q.setOptionD(rs.getString("optionD"));
                q.setCorrectAnswer(rs.getString("correctAnswer").charAt(0));

                list.add(q);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 3. Update Question
    public void updateQuestion(int id, String newText) {
        String sql = "UPDATE Question SET questionText=? WHERE questionId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newText);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Updated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
