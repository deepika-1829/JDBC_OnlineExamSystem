package com.examly.Dao;

import com.examly.Entity.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.examly.Util.DBConnection;

public class MemberDao implements MemberDaoInterface {
    public void register(Member m) {
        String sql = "INSERT INTO Member (name, email) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, m.getName());
            ps.setString(2, m.getEmail());

            ps.executeUpdate();
            System.out.println("Registered!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
