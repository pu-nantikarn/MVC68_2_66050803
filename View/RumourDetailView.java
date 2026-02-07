package View;

import Model.Rumour;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;

public class RumourDetailView extends JPanel{
    // Label สำหรับแสดงรายละเอียดต่างๆ
    private JLabel idLabel, topicLabel, sourceLabel, dateLabel, scoreLabel, statusLabel, countLabel;
    
    // ปุ่มและ Input
    private JButton reportBtn, verifyBtn, backBtn;
    private JComboBox<String> reportTypeBox;
    private JComboBox<String> verifyTypeBox; // สำหรับ Auditor เลือกผลการตรวจสอบ
    private JTextField userIdField; // จำลองการ Login ด้วยการกรอก ID

    // ตัวจัดรูปแบบวันที่
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

    public RumourDetailView() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

       // --- ส่วนแสดงข้อมูลข่าว ---
        JPanel infoPanel = new JPanel(new GridLayout(7, 2, 5, 5));
        infoPanel.setBorder(BorderFactory.createTitledBorder("Rumour Details"));
        // 1. รหัสข่าวลือ
        infoPanel.add(new JLabel("Rumour ID:")); 
        idLabel = new JLabel(); 
        infoPanel.add(idLabel);

        // 2. หัวข้อข่าว
        infoPanel.add(new JLabel("Topic:")); 
        topicLabel = new JLabel(); 
        infoPanel.add(topicLabel);

        // 3. แหล่งที่มา (New)
        infoPanel.add(new JLabel("Source:")); 
        sourceLabel = new JLabel(); 
        infoPanel.add(sourceLabel);

        // 4. วันที่สร้าง (New)
        infoPanel.add(new JLabel("Created Date:")); 
        dateLabel = new JLabel(); 
        infoPanel.add(dateLabel);

        // 5. คะแนนความน่าเชื่อถือ (New)
        infoPanel.add(new JLabel("Credibility Score:")); 
        scoreLabel = new JLabel(); 
        infoPanel.add(scoreLabel);
        
        // 6. สถานะ
        infoPanel.add(new JLabel("Current Status:")); 
        statusLabel = new JLabel(); 
        infoPanel.add(statusLabel);

        // 7. จำนวนรายงาน
        infoPanel.add(new JLabel("Report Count:")); 
        countLabel = new JLabel(); 
        infoPanel.add(countLabel);
        
        add(infoPanel, BorderLayout.NORTH);;

        // --- ส่วนจัดการ (Report & Verify) ---
        JPanel actionPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        
        // 1. User Report Section
        JPanel reportPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        reportPanel.setBorder(BorderFactory.createTitledBorder("User Report Section"));
        reportPanel.add(new JLabel("Your ID:"));
        userIdField = new JTextField(8);
        reportPanel.add(userIdField);
        reportPanel.add(new JLabel("Type:"));
        reportTypeBox = new JComboBox<>(new String[]{"Distorted", "Inciting", "Fake"});
        reportPanel.add(reportTypeBox);
        reportBtn = new JButton("Submit Report");
        reportPanel.add(reportBtn);
        
        // 2. Auditor Verify Section
        JPanel verifyPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        verifyPanel.setBorder(BorderFactory.createTitledBorder("Auditor Verification Zone"));
        verifyPanel.add(new JLabel("Result:"));
        verifyTypeBox = new JComboBox<>(new String[]{"Confirmed TRUE", "Confirmed FALSE"});
        verifyPanel.add(verifyTypeBox);
        verifyBtn = new JButton("Verify (Auditor Only)");
        verifyBtn.setBackground(new Color(220, 255, 220)); 
        verifyPanel.add(verifyBtn);

        actionPanel.add(reportPanel);
        actionPanel.add(verifyPanel);
        
        add(actionPanel, BorderLayout.CENTER);

        // ปุ่มย้อนกลับ
        backBtn = new JButton("Back to List");
        add(backBtn, BorderLayout.SOUTH);
    }

    // Method รับข้อมูลข่าวมาแสดงผล
    public void setRumourDetails(Rumour rumour, int count) {
        idLabel.setText(rumour.getRumourId());
        topicLabel.setText(rumour.getTopic());
        sourceLabel.setText(rumour.getSource());
        
        // ตรวจสอบว่ามีวันที่หรือไม่ ป้องกัน Null Pointer
        if (rumour.getCreatedDate() != null) {
            dateLabel.setText(dateFormat.format(rumour.getCreatedDate()));
        } else {
            dateLabel.setText("-");
        }

        scoreLabel.setText(String.valueOf(rumour.getCredibilityScore()));
        statusLabel.setText(rumour.getStatus());
        countLabel.setText(String.valueOf(count));
        userIdField.setText("");
        
        // ถ้าข่าวถูกตรวจสอบแล้ว ให้ปิดปุ่ม
        boolean isProcessed = rumour.isVerified();
        reportBtn.setEnabled(!isProcessed);
        verifyBtn.setEnabled(!isProcessed);
        if(isProcessed) {
            statusLabel.setText(rumour.getStatus() + " (CLOSED)");
        }
    }

    // Getters
    public JButton getReportBtn() { return reportBtn; }
    public JButton getVerifyBtn() { return verifyBtn; } 
    public JButton getBackBtn() { return backBtn; }
    
    public String getReportType() { return (String) reportTypeBox.getSelectedItem(); }
    public String getVerifyType() { return (String) verifyTypeBox.getSelectedItem(); }
    
    public String getInputUserId() { return userIdField.getText(); }
    public String getCurrentRumourId() { return idLabel.getText(); }
}
