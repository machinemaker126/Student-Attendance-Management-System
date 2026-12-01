/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sams;

import java.sql.*;
import javax.swing.*;
import java.util.*;
import java.awt.*;

/**
 *
 * @author Sumukha B S
 */
public class Student extends javax.swing.JFrame {

    int bl1, bl2;
    String sem, sec, year, course;
    ArrayList<String> Name = new ArrayList<>();
    ArrayList<String> USN = new ArrayList<>();
    ArrayList<JRadioButton> buttonList = new ArrayList<>();
    ArrayList<JRadioButton> buttonList2 = new ArrayList<>();
    ArrayList<String> usnarray = new ArrayList<>();

    private JPanel jPanel1;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JLabel jLabel3;
    private JLabel jLabel4;
    private JButton jButton1;
    private JButton jButton2;
    private JButton jButton3;

    /**
     * Creates new form Student
     */
    public Student(String sem, String sec, String year, String course) {
        this.sem = sem;
        this.sec = sec;
        this.year = year;
        this.course = course;

        initComponents();
        setTitle("Student Attendance - " + course + " (" + sem + ", " + sec + ", " + year + ")");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                dispose();
                String user = Login.loggedInUsername;
                if (user == null || user.isEmpty()) user = "admin";
                new Home(user).setVisible(true);
            }
        });
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(950, 650));
        getContentPane().setLayout(new java.awt.BorderLayout());

        // Top info bar
        jPanel1 = new javax.swing.JPanel();
        jPanel1.setBackground(new java.awt.Color(240, 243, 246));
        jPanel1.setPreferredSize(new java.awt.Dimension(0, 60));
        jPanel1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 35, 16));
        jPanel1.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(210, 215, 220)));

        jLabel1 = new javax.swing.JLabel("Section : " + this.sec);
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
        jPanel1.add(jLabel1);

        jLabel2 = new javax.swing.JLabel("Course : " + this.course);
        jLabel2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
        jPanel1.add(jLabel2);

        jLabel3 = new javax.swing.JLabel("Semester : " + this.sem);
        jLabel3.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
        jPanel1.add(jLabel3);

        jLabel4 = new javax.swing.JLabel("Academic Year : " + this.year);
        jLabel4.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
        jPanel1.add(jLabel4);

        getContentPane().add(jPanel1, java.awt.BorderLayout.NORTH);

        // Fetch students
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "select USN,name from student where sem='" + this.sem + "' and course_id='" + this.course + "' and sec='" + this.sec + "' order by USN";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Name.add(rs.getString("name"));
                USN.add(rs.getString("USN"));
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        // Student Table Card
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 225, 230), 1),
            BorderFactory.createEmptyBorder(15, 25, 15, 25)
        ));

        // Table Header
        JPanel headerRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        headerRow.setBackground(new Color(245, 247, 250));
        headerRow.setPreferredSize(new Dimension(750, 45));
        headerRow.setMaximumSize(new Dimension(750, 45));
        headerRow.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(0, 120, 215)));

        JLabel hName = new JLabel("NAME");
        hName.setFont(new Font("Segoe UI", Font.BOLD, 16));
        hName.setPreferredSize(new Dimension(280, 25));
        headerRow.add(hName);

        JLabel hUsn = new JLabel("USN");
        hUsn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        hUsn.setPreferredSize(new Dimension(220, 25));
        headerRow.add(hUsn);

        JLabel hStatus = new JLabel("ATTENDANCE (P / A)");
        hStatus.setFont(new Font("Segoe UI", Font.BOLD, 16));
        hStatus.setPreferredSize(new Dimension(200, 25));
        hStatus.setHorizontalAlignment(SwingConstants.CENTER);
        headerRow.add(hStatus);

        cardPanel.add(headerRow);

        int Nsize = Name.size();
        if (Nsize == 0) {
            JPanel emptyRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 30));
            emptyRow.setBackground(Color.WHITE);
            JLabel emptyLbl = new JLabel("No students found in this course/section. Click 'Add Student' below.");
            emptyLbl.setFont(new Font("Segoe UI", Font.ITALIC, 15));
            emptyLbl.setForeground(Color.GRAY);
            emptyRow.add(emptyLbl);
            cardPanel.add(emptyRow);
        } else {
            for (int i = 0; i < Nsize; i++) {
                JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 8));
                row.setBackground(i % 2 == 0 ? Color.WHITE : new Color(250, 252, 255));
                row.setPreferredSize(new Dimension(750, 46));
                row.setMaximumSize(new Dimension(750, 46));
                row.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(240, 240, 240)));

                JLabel nameLbl = new JLabel(Name.get(i));
                nameLbl.setFont(new Font("Segoe UI", Font.PLAIN, 15));
                nameLbl.setPreferredSize(new Dimension(280, 28));
                row.add(nameLbl);

                JLabel usnLbl = new JLabel(USN.get(i));
                usnLbl.setFont(new Font("Segoe UI", Font.PLAIN, 15));
                usnLbl.setPreferredSize(new Dimension(220, 28));
                row.add(usnLbl);

                JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
                radioPanel.setOpaque(false);
                radioPanel.setPreferredSize(new Dimension(200, 28));

                ButtonGroup bg = new ButtonGroup();
                JRadioButton r1 = new JRadioButton("P");
                JRadioButton r2 = new JRadioButton("A");
                r1.setFont(new Font("Segoe UI", Font.BOLD, 15));
                r2.setFont(new Font("Segoe UI", Font.BOLD, 15));
                r1.setOpaque(false);
                r2.setOpaque(false);
                r1.setSelected(true); // Default Present

                bg.add(r1);
                bg.add(r2);
                radioPanel.add(r1);
                radioPanel.add(r2);
                row.add(radioPanel);

                usnarray.add(USN.get(i));
                buttonList.add(r1);
                buttonList2.add(r2);

                cardPanel.add(row);
            }
        }
        this.bl1 = buttonList.size();
        this.bl2 = buttonList2.size();

        // Center card wrapper to keep student table centered horizontally
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        centerWrapper.add(cardPanel, new GridBagConstraints());

        JScrollPane scrollPane = new JScrollPane(centerWrapper);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(null);
        getContentPane().add(scrollPane, java.awt.BorderLayout.CENTER);

        // Bottom footer panel
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 14));
        bottomPanel.setPreferredSize(new Dimension(0, 68));
        bottomPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(210, 215, 220)));

        jButton1 = new JButton("Add Student");
        jButton1.setFont(new Font("Segoe UI", Font.BOLD, 14));
        jButton1.setPreferredSize(new Dimension(160, 40));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        bottomPanel.add(jButton1);

        jButton2 = new JButton("Remove Student");
        jButton2.setFont(new Font("Segoe UI", Font.BOLD, 14));
        jButton2.setPreferredSize(new Dimension(160, 40));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        bottomPanel.add(jButton2);

        jButton3 = new JButton("Submit Attendance");
        jButton3.setFont(new Font("Segoe UI", Font.BOLD, 15));
        jButton3.setPreferredSize(new Dimension(190, 40));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        bottomPanel.add(jButton3);

        getContentPane().add(bottomPanel, java.awt.BorderLayout.SOUTH);

        pack();
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            new RemoveStudent(this.sem, this.sec, this.year, this.course).setVisible(true);
            setVisible(false);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            new AddStudent(this.sem, this.sec, this.year, this.course).setVisible(true);
            setVisible(false);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (bl1 == 0) {
                JOptionPane.showMessageDialog(null, "No students registered for this class!");
                return;
            }

            for (int i = 0; i < bl1; i++) {
                if (!buttonList.get(i).isSelected() && !buttonList2.get(i).isSelected()) {
                    JOptionPane.showMessageDialog(null, "Please select P or A for all students!");
                    return;
                }
            }

            Connection conn = DBConnection.getConnection();
            for (int i = 0; i < bl1; i++) {
                if (buttonList.get(i).isSelected()) {
                    String sql = "update attendance set no_of_attended_classes=no_of_attended_classes+1 where USN='" + usnarray.get(i) + "' and course_id='" + this.course + "' and year='" + this.year + "' and sem='" + this.sem + "'";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.executeUpdate();
                } else {
                    String sql2 = "update attendance set no_of_classes_absent=no_of_classes_absent+1 where USN='" + usnarray.get(i) + "' and course_id='" + this.course + "' and year='" + this.year + "' and sem='" + this.sem + "'";
                    PreparedStatement ps2 = conn.prepareStatement(sql2);
                    ps2.executeUpdate();
                }
            }
            try {
                CallableStatement storedProc = conn.prepareCall("{call cpr}");
                storedProc.execute();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            JOptionPane.showMessageDialog(null, "Attendance Updated Successfully!");
            setVisible(false);
            dispose();
            String user = Login.loggedInUsername;
            if (user == null || user.isEmpty()) {
                user = "admin";
            }
            new Home(user).setVisible(true);
        } catch (Exception e) {
            System.out.println(e);
            JOptionPane.showMessageDialog(null, e);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
    }
}
