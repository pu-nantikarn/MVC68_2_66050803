package View;

import Model.Rumour;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SummaryView extends JPanel{
    //หน้าสรุปผล
    private JTextArea panicArea;
    private JTextArea verifiedArea;

    public SummaryView() {
        setLayout(new GridLayout(1, 2, 10, 0));
        
        // Panel ซ้าย:แสดง Panic
        JPanel panicPanel = new JPanel(new BorderLayout());
        JLabel panicHeader = new JLabel("Panic Rumours (High Reports)", SwingConstants.CENTER);
        panicHeader.setForeground(Color.RED);
        panicPanel.add(panicHeader, BorderLayout.NORTH);
        
        panicArea = new JTextArea();
        panicArea.setEditable(false);
        panicPanel.add(new JScrollPane(panicArea), BorderLayout.CENTER);

        // Panel ขวา:แสดง Verified
        JPanel verifiedPanel = new JPanel(new BorderLayout());
        JLabel verifiedHeader = new JLabel("Verified Rumours (Audited)", SwingConstants.CENTER);
        verifiedHeader.setForeground(new Color(0, 100, 0));
        verifiedPanel.add(verifiedHeader, BorderLayout.NORTH);
        
        verifiedArea = new JTextArea();
        verifiedArea.setEditable(false);
        verifiedPanel.add(new JScrollPane(verifiedArea), BorderLayout.CENTER);

        add(panicPanel);
        add(verifiedPanel);
    }

    public void updateSummary(List<Rumour> rumours) {
        panicArea.setText("");
        verifiedArea.setText("");
        for (Rumour r : rumours) {
            if ("Panic".equalsIgnoreCase(r.getStatus())) {
                panicArea.append(String.format("- [%s] %s\n", r.getRumourId(), r.getTopic()));
            }
            if (r.isVerified()) {
                // แสดงสถานะที่ตรวจสอบแล้ว (Verified: TRUE / Verified: FALSE)
                verifiedArea.append(String.format("- [%s] %s\n  Result: %s\n", 
                    r.getRumourId(), r.getTopic(), r.getStatus()));
            }
        }
    }
}
