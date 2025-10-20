package org.example.entity;

public class Lesson {
    private int lessonId;
    private int courseId;
    private String title;
    private String content;
    private int orderNumber;

    public Lesson() {}

    public Lesson(int lessonId, int courseId, String title, String content, int orderNumber) {
        this.lessonId = lessonId;
        this.courseId = courseId;
        this.title = title;
        this.content = content;
        this.orderNumber = orderNumber;
    }

    public int getLessonId() { return lessonId; }
    public void setLessonId(int lessonId) { this.lessonId = lessonId; }
    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public int getOrderNumber() { return orderNumber; }
    public void setOrderNumber(int orderNumber) { this.orderNumber = orderNumber; }

    @Override
    public String toString() {
        return "Lesson{" + "lessonId=" + lessonId + ", courseId=" + courseId +
                ", title='" + title + '\'' + ", orderNumber=" + orderNumber + '}';
    }
}
