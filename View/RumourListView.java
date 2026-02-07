package View;

import Model.Rumour;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import java.awt.*;
import java.util.List;

public class RumourListView extends JPanel{
    //หน้ารวมข่าวลือ
    private JTable table;
    private DefaultTableModel model;
    private JButton viewDetailBtn;

    public RumourListView() {
        setLayout(new BorderLayout());
        JLabel title = new JLabel("All Rumours", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        String[] columns = {"ID", "Topic", "Status", "Score", "Report Count"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // ป้องกันการแก้ไขข้อมูลในตารางโดยตรง
            }
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                // กำหนดประเภทข้อมูลเพื่อให้ Sort ตัวเลขได้ถูกต้อง
                if (columnIndex == 3 || columnIndex == 4) return Integer.class;
                return String.class;
            }
        };

        table = new JTable(model);

        // เปิดใช้งาน Sorting (คลิกที่หัวตารางเพื่อเรียงลำดับ คะแนน หรือ จำนวนรายงาน)
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        add(new JScrollPane(table), BorderLayout.CENTER);

        viewDetailBtn = new JButton("View Details / Report / Verify");
        JPanel btnPanel = new JPanel();
        btnPanel.add(viewDetailBtn);
        add(btnPanel, BorderLayout.SOUTH);
    }

    //แสดงข่าวลือทั้งหมด
    public void updateTable(List<Rumour> rumours, java.util.function.Function<String, Integer> countProvider) {
        model.setRowCount(0);
        for (Rumour r : rumours) {
            int count = countProvider.apply(r.getRumourId());
            model.addRow(new Object[]{
                r.getRumourId(), 
                r.getTopic(), 
                r.getStatus(), 
                r.getCredibilityScore(),
                count
            });
        }
    }

    public JButton getViewDetailBtn() { return viewDetailBtn; }
    public JTable getTable() { return table; }
}
