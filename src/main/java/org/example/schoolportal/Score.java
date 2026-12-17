package org.example.schoolportal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Score {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long studentId;
    private String subject;
    private int mark;

    public Score() {}

    public Long getId() { return id; }
    public Long getStudentId() { return studentId; }
    public String getSubject() { return subject; }
    public int getMark() { return mark; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public void setSubject(String subject) { this.subject = subject; }
    public void setMark(int mark) { this.mark = mark; }
}