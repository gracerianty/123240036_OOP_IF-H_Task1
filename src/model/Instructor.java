/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author LENOVO
 */
public class Instructor {

    public Instructor(String name) {
    }

    public void giveExamClearance(Student student) {
        student.setExamClearance(true);
    }
}