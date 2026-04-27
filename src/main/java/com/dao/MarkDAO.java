package com.dao;

import java.sql.*;
import java.util.*;
import com.model.StudentMark;

public class MarkDAO {

    Connection con;

    // 🔥 Constructor (DB Connection)
    public MarkDAO() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/test",
                    "root",
                    "Karthik@07"   // your password
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ ADD MARK (INSERT)
    public void addMark(StudentMark s) throws Exception {

        String query = "INSERT INTO StudentMarks (studentID, studentName, subject, marks, examDate) VALUES (?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, s.getStudentID());
        ps.setString(2, s.getStudentName());
        ps.setString(3, s.getSubject());
        ps.setInt(4, s.getMarks());
        ps.setDate(5, s.getExamDate());

        ps.executeUpdate();
    }

    // ✅ CHECK ID EXISTS (PREVENT DUPLICATE)
    public boolean isIDExists(int id) throws Exception {

        String query = "SELECT * FROM StudentMarks WHERE studentID=?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        return rs.next(); // true if exists
    }

    // ✅ GET ALL RECORDS (DISPLAY)
    public List<StudentMark> getAllMarks() {

        List<StudentMark> list = new ArrayList<>();

        try {
            String query = "SELECT * FROM StudentMarks";

            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                StudentMark s = new StudentMark();

                s.setStudentID(rs.getInt("studentID"));
                s.setStudentName(rs.getString("studentName"));
                s.setSubject(rs.getString("subject"));
                s.setMarks(rs.getInt("marks"));
                s.setExamDate(rs.getDate("examDate"));

                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ✅ UPDATE MARK
    public void updateMark(StudentMark s) throws Exception {

        String query = "UPDATE StudentMarks SET studentName=?, subject=?, marks=?, examDate=? WHERE studentID=?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, s.getStudentName());
        ps.setString(2, s.getSubject());
        ps.setInt(3, s.getMarks());
        ps.setDate(4, s.getExamDate());
        ps.setInt(5, s.getStudentID());

        ps.executeUpdate();
    }

    // ✅ DELETE MARK
    public void deleteMark(int id) throws Exception {

        String query = "DELETE FROM StudentMarks WHERE studentID=?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ps.executeUpdate();
    }

    // ✅ REPORT FUNCTION
    public List<StudentMark> getReport(int marks, String subject, int top) {

        List<StudentMark> list = new ArrayList<>();

        try {
            String query = "SELECT * FROM StudentMarks WHERE 1=1";

            if (marks > 0) {
                query += " AND marks >= ?";
            }

            if (subject != null && !subject.trim().isEmpty()) {
                query += " AND subject = ?";
            }

            query += " ORDER BY marks DESC";

            if (top > 0) {
                query += " LIMIT ?";
            }

            PreparedStatement ps = con.prepareStatement(query);

            int index = 1;

            if (marks > 0) {
                ps.setInt(index++, marks);
            }

            if (subject != null && !subject.trim().isEmpty()) {
                ps.setString(index++, subject);
            }

            if (top > 0) {
                ps.setInt(index++, top);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                StudentMark s = new StudentMark();

                s.setStudentID(rs.getInt("studentID"));
                s.setStudentName(rs.getString("studentName"));
                s.setSubject(rs.getString("subject"));
                s.setMarks(rs.getInt("marks"));
                s.setExamDate(rs.getDate("examDate"));

                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}