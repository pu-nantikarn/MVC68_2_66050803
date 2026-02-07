package View;

import Model.Report;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.List;
import java.awt.*;

public class ReportHistoryView extends JPanel{
    private JTable table;
    private DefaultTableModel model;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public ReportHistoryView() {
        setLayout(new BorderLayout());
        
        JLabel title = new JLabel("Report & Verification History", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        //Columns: รหัสผู้รายงาน, รหัสข่าวลือ, วันที่รายงาน, ประเภทรายงาน
        String[] columns = {"Reporter ID", "Rumour ID", "Date", "Type / Result"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        
        // ปรับขนาดคอลัมน์
        table.getColumnModel().getColumn(2).setPreferredWidth(150);
        table.getColumnModel().getColumn(3).setPreferredWidth(150);

        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void updateTable(List<Report> reports) {
        model.setRowCount(0);
        // เรียงลำดับตามเวลาล่าสุดขึ้นก่อน
        for (int i = reports.size() - 1; i >= 0; i--) {
            Report r = reports.get(i);
            model.addRow(new Object[]{
                r.getUserId(),
                r.getRumourId(),
                dateFormat.format(r.getReportDate()),
                r.getReportType()
            });
        }
    }
}
