package cgpacalculator;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class GPACalculator implements ActionListener {

    JFrame frame;
    Button btnSem1, btnSem2, btnSem3, btnSem4, btnSem5, btnSem6, btnSem7, btnSem8;

    GPACalculator() {
        frame = new JFrame("GPA Calculator");

        Label lb = new Label("Computer Science & Engineering ");
        lb.setBounds(75, 50, 250, 50);

        btnSem1 = new Button("Sem 1");
        btnSem2 = new Button("Sem 2");
        btnSem3 = new Button("Sem 3");
        btnSem4 = new Button("Sem 4");
        btnSem5 = new Button("Sem 5");
        btnSem6 = new Button("Sem 6");
        btnSem7 = new Button("Sem 7");
        btnSem8 = new Button("Sem 8");

        Button[] btns = {btnSem1, btnSem2, btnSem3, btnSem4, btnSem5, btnSem6, btnSem7, btnSem8};

        int x = 50, y = 100;
        for (int i = 0; i < btns.length; i++) {
            btns[i].setBounds(x, y, 100, 40);
            btns[i].addActionListener(this);
            frame.add(btns[i]);

            y += 50;
            if (i == 3) {
                x = 200;
                y = 100;
            }
        }

        frame.add(lb);
        frame.setSize(375, 400);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSem1) new Semester1();
        else if (e.getSource() == btnSem2) new Semester2();
        else if (e.getSource() == btnSem3) new Semester3();
        else if (e.getSource() == btnSem4) new Semester4();
        else if (e.getSource() == btnSem5) new Semester5();
        else if (e.getSource() == btnSem6) new Semester6();
        else if (e.getSource() == btnSem7) new Semester7();
        else if (e.getSource() == btnSem8) new Semester8();
    }

    double getGradeValue(String grade) {
        grade = grade.trim().toUpperCase();

        switch (grade) {
            case "AA": return 10;
            case "AB": return 9;
            case "BB": return 8;
            case "BC": return 7;
            case "CC": return 6;
            case "CD": return 5;
            case "DD": return 4;
            default: return 0;
        }
    }

    // ---------- Semester Template ----------
    class BaseSemester extends JFrame implements ActionListener {
        Label result;
        Button btn;
        TextField[] fields;
        double[] credits;

        BaseSemester(String title, String[] subjects, double[] credits) {
            this.credits = credits;
            fields = new TextField[subjects.length];

            setTitle(title);
            setSize(750, 600);
            setLayout(new GridLayout(subjects.length + 1, 2));

            for (int i = 0; i < subjects.length; i++) {
                add(new Label(subjects[i]));
                fields[i] = new TextField();
                add(fields[i]);
            }

            btn = new Button("Calculate");
            result = new Label();

            btn.addActionListener(this);

            add(btn);
            add(result);

            setVisible(true);
        }

        public void actionPerformed(ActionEvent e) {
            double sum = 0, totalCredits = 0;

            for (int i = 0; i < fields.length; i++) {
                sum += getGradeValue(fields[i].getText()) * credits[i];
                totalCredits += credits[i];
            }

            double gpa = sum / totalCredits;
            result.setText("Your GPA is " + gpa);
        }
    }

    // ---------- All Semesters ----------
    class Semester1 extends BaseSemester {
        Semester1() {
            super("Semester 1",
                new String[]{
                    "Chemistry (3)", "Chem Lab (1.5)", "Electrical (3)", "Electrical Lab (1.5)",
                    "English (2)", "Lang Lab (1)", "Maths (4)", "DAV (0)",
                    "Mechanics (3)", "Mechanics Lab (1.5)", "OBE (0)"
                },
                new double[]{3,1.5,3,1.5,2,1,4,0,3,1.5,0});
        }
    }

    class Semester2 extends BaseSemester {
        Semester2() {
            super("Semester 2",
                new String[]{
                    "EVS (2)", "C Programming (3)", "C Lab (1.5)", "Electronics (3)",
                    "Social Sci (2)", "Maths-II (4)", "Drawing (2)", "Workshop (1.5)",
                    "Physics (3)", "Physics Lab (1.5)"
                },
                new double[]{2,3,1.5,3,2,4,2,1.5,3,1.5});
        }
    }

    class Semester3 extends BaseSemester {
        Semester3() {
            super("Semester 3",
                new String[]{
                    "DS (3)", "OOP (3)", "TOC (3)", "DLD (3)", "Signals (3)",
                    "Management (3)", "DS Lab (1.5)", "OOP Lab (1.5)", "DLD Lab (1)"
                },
                new double[]{3,3,3,3,3,3,1.5,1.5,1});
        }
    }

    class Semester4 extends BaseSemester {
        Semester4() {
            super("Semester 4",
                new String[]{
                    "COA (3)", "DAA (3)", "DBMS (3)", "Discrete (3)", "Probability (3)",
                    "Optimization (3)", "COA Lab (1.5)", "SP Lab (1.5)",
                    "Embedded Lab (1.5)", "DBMS Lab (1.5)"
                },
                new double[]{3,3,3,3,3,3,1.5,1.5,1.5,1.5});
        }
    }

    class Semester5 extends BaseSemester {
        Semester5() {
            super("Semester 5",
                new String[]{
                    "Sub1 (3)", "Sub2 (3)", "Sub3 (3)", "Sub4 (3)",
                    "Sub5 (3)", "Lab1 (1.5)", "Lab2 (1.5)", "Lab3 (1.5)"
                },
                new double[]{3,3,3,3,3,1.5,1.5,1.5});
        }
    }

    class Semester6 extends BaseSemester {
        Semester6() {
            super("Semester 6",
                new String[]{
                    "Sub1 (3)", "Sub2 (3)", "Sub3 (3)", "Sub4 (3)", "Sub5 (3)",
                    "Lab1 (1.5)", "Lab2 (1.5)", "Lab3 (1.5)", "Lab4 (1.5)"
                },
                new double[]{3,3,3,3,3,1.5,1.5,1.5,1.5});
        }
    }

    class Semester7 extends BaseSemester {
        Semester7() {
            super("Semester 7",
                new String[]{
                    "Sub1 (3)", "Sub2 (3)", "Sub3 (3)", "Project (5)", "Seminar (1)"
                },
                new double[]{3,3,3,5,1});
        }
    }

    class Semester8 extends BaseSemester {
        Semester8() {
            super("Semester 8",
                new String[]{
                    "Env (2)", "Sub (3)", "Project (10)", "Intern (1)", "Seminar (1)"
                },
                new double[]{2,3,10,1,1});
        }
    }

    public static void main(String[] args) {
        new GPACalculator();
    }
}
