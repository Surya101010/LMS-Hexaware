package org.example.dao;

import org.example.entity.*;
import org.example.exception.*;

public interface LMSService {
    boolean addCourse(Course course);
    boolean updateCourse(Course course);
    boolean deleteCourse(int courseId);
    Course getCourseById(int courseId) throws CourseNotFoundException;

    boolean addLesson(Lesson lesson);
    boolean updateLesson(Lesson lesson);
    boolean deleteLesson(int lessonId);
    Lesson getLessonById(int lessonId) throws LessonNotFoundException;

    boolean addUser(User user);
    boolean updateUser(User user);
    boolean deleteUser(int userId);
    User getUserById(int userId) throws UserNotFoundException;

    boolean addAssessment(Assessment assessment);
    boolean updateAssessment(Assessment assessment);
    boolean deleteAssessment(int assessmentId);
    Assessment getAssessmentById(int assessmentId) throws AssessmentNotFoundException;

    boolean issueCertificate(Certificate certificate) throws CertificateGenerationException;
    boolean updateCertificate(Certificate certificate);
    boolean deleteCertificate(int certificateId);
    Certificate getCertificateById(int certificateId) throws Exception;
}
