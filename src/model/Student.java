/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author LENOVO
 */
public class Student {
    private String name;
    private String nik;
    private int trainingSessions;
    private boolean examClearance;

    public Student(String name, String nik) {
        this.name = name;
        this.nik = nik;
        this.trainingSessions = 0;
        this.examClearance = false;
    }

    public String getName() {
        return name;
    }

    public String getNik() {
        return nik;
    }

    public int getTrainingSessions() {
        return trainingSessions;
    }

    public boolean hasExamClearance() {
        return examClearance;
    }

    public void setExamClearance(boolean examClearance) {
        this.examClearance = examClearance;
    }

    public void addTrainingSession() {
        trainingSessions++;
    }

    public boolean isEligibleForExam() {
        return trainingSessions >= 3 || examClearance;
    }
}
