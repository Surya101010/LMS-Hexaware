package org.example.entity;

public class Assessment {
    private int assessmentId;
    private int courseId;
    private String title;
    private String type;
    private int maxScore;

    public Assessment() {}

    public Assessment(int assessmentId, int courseId, String title, String type, int maxScore) {
        this.assessmentId = assessmentId;
        this.courseId = courseId;
        this.title = title;
        this.type = type;
        this.maxScore = maxScore;
    }

    public int getAssessmentId() { return assessmentId; }
    public void setAssessmentId(int assessmentId) { this.assessmentId = assessmentId; }
    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getMaxScore() { return maxScore; }
    public void setMaxScore(int maxScore) { this.maxScore = maxScore; }

    @Override
    public String toString() {
        return "Assessment{" + "assessmentId=" + assessmentId + ", courseId=" + courseId +
                ", title='" + title + '\'' + ", maxScore=" + maxScore + '}';
    }
}
