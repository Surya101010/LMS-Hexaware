package org.example.entity;

public class Course {
    private int courseId;
    private String title;
    private String description;
    private String duration;
    private int instructorId;

    public Course() {}
    public Course(int courseId, String title, String description, String duration, int instructorId) {
        this.courseId = courseId;
        this.title = title;
        this.description = description;
        this.duration = duration;
        this.instructorId = instructorId;
    }

    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
    public int getInstructorId() { return instructorId; }
    public void setInstructorId(int instructorId) { this.instructorId = instructorId; }
    @Override
    public String toString() {
        return "Course{" + "courseId=" + courseId + ", title='" + title + '\'' +
                ", description='" + description + '\'' + ", duration='" + duration + '\'' +
                ", instructorId=" + instructorId + '}';
    }
}
