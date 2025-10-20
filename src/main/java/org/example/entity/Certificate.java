package org.example.entity;
import java.sql.Date;

public class Certificate {
    private int certificateId;
    private int userId;
    private int courseId;
    private Date issueDate;
    private String grade;

    public Certificate() {}

    public Certificate(int certificateId, int userId, int courseId, Date issueDate, String grade) {
        this.certificateId = certificateId;
        this.userId = userId;
        this.courseId = courseId;
        this.issueDate = issueDate;
        this.grade = grade;
    }

    public int getCertificateId() { return certificateId; }
    public void setCertificateId(int certificateId) { this.certificateId = certificateId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }
    public Date getIssueDate() { return issueDate; }
    public void setIssueDate(Date issueDate) { this.issueDate = issueDate; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    @Override
    public String toString() {
        return "Certificate{" + "certificateId=" + certificateId + ", userId=" + userId +
                ", courseId=" + courseId + ", issueDate=" + issueDate + ", grade='" + grade + '\'' + '}';
    }
}
