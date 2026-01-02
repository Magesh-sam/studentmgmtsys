package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import model.dto.Student;
import util.DBConfig;

public class AppUserDAO {

    private Connection conn = DBConfig.getConnection();

    private AppUserDAO instance;

    private AppUserDAO() {
    }

    public AppUserDAO getInstance() {
        if (instance == null) {
            instance = new AppUserDAO();
        }
        return instance;
    }

    public int registerUser(Student student) throws SQLException {
        String sql = "INSERT INTO  app_user (first_name, last_name, email, password, mobile) VALUES (?,?,?,?,?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, student.getFirstName());
            pstmt.setString(2, student.getLastName());
            pstmt.setString(3, student.getEmail());
            pstmt.setString(4, student.getPassword());
            pstmt.setString(5, student.getMobile());
            pstmt.executeUpdate();
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
                throw new SQLException("Unable to register user");
            }
        }
    }

    public Student getUserByEmail(String email) throws SQLException {
        String sql = "SELECT first_name,last_name,email,password,mobile FROM app_user WHERE email=?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, email);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return map(rs);
                }
            }
        }
        return null;
    }

    public boolean deleteUser(int studentId) throws SQLException {
        String sql = "DELETE FROM app_user where id =?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            return pstmt.executeUpdate() > 0;
        }
    }

    private Student map(ResultSet rs) throws SQLException {
        Student student = new Student();
        student.setStudentId(rs.getInt("id"));
        student.setFirstName(rs.getString("first_name"));
        student.setLastName(rs.getString("last_name"));
        student.setEmail(rs.getString("email"));
        student.setPassword(rs.getString("password"));
        student.setMobile((rs.getString("mobile")));
        return student;
    }

}
