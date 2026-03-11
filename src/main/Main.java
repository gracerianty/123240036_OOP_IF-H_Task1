/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import model.Student;
import model.Instructor;
import exam.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== SKENARIO 1: STUDENT SUDAH 3 LATIHAN ===");
        Student andi = new Student("Andi", "123");
        andi.addTrainingSession();
        andi.addTrainingSession();
        andi.addTrainingSession();

        Exam ujianMotor = new MotorcycleExam();
        ujianMotor.startExam(andi);


        System.out.println("\n=== SKENARIO 2: STUDENT BELUM CUKUP LATIHAN ===");

        Student budi = new Student("Budi", "456");
     
        Exam ujianMobil = new CarExam();
        ujianMobil.startExam(budi);


        System.out.println("\n=== SKENARIO 3: STUDENT DAPAT IZIN INSTRUCTOR ===");

        Student citra = new Student("Citra", "789");

        Instructor instruktur = new Instructor("Pak Joko");
        instruktur.giveExamClearance(citra);

        Exam ujianBus = new BusExam();
        ujianBus.startExam(citra);


        System.out.println("\n=== SKENARIO 4: TAMBAH LATIHAN LAGI ===");

        Student dodi = new Student("Dodi", "999");
        dodi.addTrainingSession();
        dodi.addTrainingSession();

        System.out.println("Jumlah latihan Dodi: " + dodi.getTrainingSessions());

        dodi.addTrainingSession();

        System.out.println("Jumlah latihan setelah tambah: " + dodi.getTrainingSessions());

        Exam ujianMotor2 = new MotorcycleExam();
        ujianMotor2.startExam(dodi);

    }
}