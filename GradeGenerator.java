//Christopher Hunt 11/12/2025

import java.util.Scanner;

public class GradeGenerator {

    public static String[] calculateGrades(float[] scores) {
        String[] grades = new String[scores.length];

        for (int i = 0; i < scores.length; i++) {
            float score = scores[i];

            if (score >= 90) {
                grades[i] = "A";
            } else if (score >= 80) {
                grades[i] = "B";
            } else if (score >= 70) {
                grades[i] = "C";
            } else if (score >= 60) {
                grades[i] = "D";
            } else {
                grades[i] = "F";
            }
        }

        return grades;
    }

    public static void gradeDistribution(String[] grades) {
        int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;

        for (String grade : grades) {
            switch (grade) {
                case "A":
                    countA++;
                    break;
                case "B":
                    countB++;
                    break;
                case "C":
                    countC++;
                    break;
                case "D":
                    countD++;
                    break;
                case "F":
                    countF++;
                    break;
            }
        }

        System.out.println("\nGrade Distribution:");
        System.out.println("A: " + countA);
        System.out.println("B: " + countB);
        System.out.println("C: " + countC);
        System.out.println("D: " + countD);
        System.out.println("F: " + countF);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        float[] scores = new float[10];

        System.out.println("Enter 10 scores (0 - 100):");
        for (int i = 0; i < scores.length; i++) {
            System.out.print("Score " + (i + 1) + ": ");
            scores[i] = input.nextFloat();
        }

        String[] grades = calculateGrades(scores);
        
        gradeDistribution(grades);

        input.close();
    }
}
