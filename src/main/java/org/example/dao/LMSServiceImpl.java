package org.example.dao;
import org.example.entity.*;
import org.example.exception.*;
import org.example.util.*;

import java.sql.*;
import java.util.Properties;

public class LMSServiceImpl implements LMSService {
    private final Connection conn;

    public LMSServiceImpl() {
        try {
            Properties props = DBPropertyUtil.loadProperties("db.properties");
            this.conn = DBConnUtil.getConnection(props);
        } catch (Exception e) {
            throw new RuntimeException("DB connection init failed: " + e.getMessage(), e);
        }
    }

    // ---------------- Courses ----------------
    @Override
    public boolean addCourse(Course course) {
        String sql = "INSERT INTO Courses(title, description, duration, instructor_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, course.getTitle());
            ps.setString(2, course.getDescription());
            ps.setString(3, course.getDuration());
            ps.setInt(4, course.getInstructorId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean updateCourse(Course course) {
        String sql = "UPDATE Courses SET title=?, description=?, duration=?, instructor_id=? WHERE course_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, course.getTitle());
            ps.setString(2, course.getDescription());
            ps.setString(3, course.getDuration());
            ps.setInt(4, course.getInstructorId());
            ps.setInt(5, course.getCourseId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public boolean deleteCourse(int courseId) {
        String sql = "DELETE FROM Courses WHERE course_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, courseId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public Course getCourseById(int courseId) throws CourseNotFoundException {
        String sql = "SELECT * FROM Courses WHERE course_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, courseId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Course(
                        rs.getInt("course_id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("duration"),
                        rs.getInt("instructor_id")
                );
            } else {
                throw new CourseNotFoundException("Course " + courseId + " not found");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // ---------------- Lessons ----------------
    @Override
    public boolean addLesson(Lesson lesson) {
        String sql = "INSERT INTO Lessons(course_id, title, content, order_number) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, lesson.getCourseId());
            ps.setString(2, lesson.getTitle());
            ps.setString(3, lesson.getContent());
            ps.setInt(4, lesson.getOrderNumber());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public boolean updateLesson(Lesson lesson) {
        String sql = "UPDATE Lessons SET course_id=?, title=?, content=?, order_number=? WHERE lesson_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, lesson.getCourseId());
            ps.setString(2, lesson.getTitle());
            ps.setString(3, lesson.getContent());
            ps.setInt(4, lesson.getOrderNumber());
            ps.setInt(5, lesson.getLessonId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public boolean deleteLesson(int lessonId) {
        String sql = "DELETE FROM Lessons WHERE lesson_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, lessonId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public Lesson getLessonById(int lessonId) throws LessonNotFoundException {
        String sql = "SELECT * FROM Lessons WHERE lesson_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, lessonId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Lesson(
                        rs.getInt("lesson_id"),
                        rs.getInt("course_id"),
                        rs.getString("title"),
                        rs.getString("content"),
                        rs.getInt("order_number")
                );
            } else {
                throw new LessonNotFoundException("Lesson " + lessonId + " not found");
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    // ---------------- Users ----------------
    @Override
    public boolean addUser(User user) {
        String sql = "INSERT INTO Users(name, email, role, password) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getRole());
            ps.setString(4, user.getPassword());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public boolean updateUser(User user) {
        String sql = "UPDATE Users SET name=?, email=?, role=?, password=? WHERE user_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getRole());
            ps.setString(4, user.getPassword());
            ps.setInt(5, user.getUserId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public boolean deleteUser(int userId) {
        String sql = "DELETE FROM Users WHERE user_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public User getUserById(int userId) throws UserNotFoundException {
        String sql = "SELECT * FROM Users WHERE user_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                        rs.getInt("user_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("role"),
                        rs.getString("password")
                );
            } else {
                throw new UserNotFoundException("User " + userId + " not found");
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    // ---------------- Assessments ----------------
    @Override
    public boolean addAssessment(Assessment assessment) {
        String sql = "INSERT INTO Assessments(course_id, title, type, max_score) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, assessment.getCourseId());
            ps.setString(2, assessment.getTitle());
            ps.setString(3, assessment.getType());
            ps.setInt(4, assessment.getMaxScore());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public boolean updateAssessment(Assessment assessment) {
        String sql = "UPDATE Assessments SET course_id=?, title=?, type=?, max_score=? WHERE assessment_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, assessment.getCourseId());
            ps.setString(2, assessment.getTitle());
            ps.setString(3, assessment.getType());
            ps.setInt(4, assessment.getMaxScore());
            ps.setInt(5, assessment.getAssessmentId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public boolean deleteAssessment(int assessmentId) {
        String sql = "DELETE FROM Assessments WHERE assessment_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, assessmentId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public Assessment getAssessmentById(int assessmentId) throws AssessmentNotFoundException {
        String sql = "SELECT * FROM Assessments WHERE assessment_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, assessmentId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Assessment(
                        rs.getInt("assessment_id"),
                        rs.getInt("course_id"),
                        rs.getString("title"),
                        rs.getString("type"),
                        rs.getInt("max_score")
                );
            } else {
                throw new AssessmentNotFoundException("Assessment " + assessmentId + " not found");
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    // ---------------- Certificates ----------------
    @Override
    public boolean issueCertificate(Certificate certificate) throws CertificateGenerationException {
        // minimal validation
        if (certificate.getGrade() == null || certificate.getGrade().trim().isEmpty()) {
            throw new CertificateGenerationException("Grade missing for certificate generation");
        }
        if (certificate.getUserId() <= 0 || certificate.getCourseId() <= 0) {
            throw new CertificateGenerationException("Invalid user/course for certificate");
        }
        String sql = "INSERT INTO Certificates(user_id, course_id, issue_date, grade) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, certificate.getUserId());
            ps.setInt(2, certificate.getCourseId());
            ps.setDate(3, certificate.getIssueDate());
            ps.setString(4, certificate.getGrade());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public boolean updateCertificate(Certificate certificate) {
        String sql = "UPDATE Certificates SET user_id=?, course_id=?, issue_date=?, grade=? WHERE certificate_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, certificate.getUserId());
            ps.setInt(2, certificate.getCourseId());
            ps.setDate(3, certificate.getIssueDate());
            ps.setString(4, certificate.getGrade());
            ps.setInt(5, certificate.getCertificateId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public boolean deleteCertificate(int certificateId) {
        String sql = "DELETE FROM Certificates WHERE certificate_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, certificateId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public Certificate getCertificateById(int certificateId) throws Exception {
        String sql = "SELECT * FROM Certificates WHERE certificate_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, certificateId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Certificate(
                        rs.getInt("certificate_id"),
                        rs.getInt("user_id"),
                        rs.getInt("course_id"),
                        rs.getDate("issue_date"),
                        rs.getString("grade")
                );
            } else {
                throw new Exception("Certificate " + certificateId + " not found");
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
}
