package Controller;

import Model.DataService;
import Model.Rumour;
import Model.User;
import View.*;

import javax.swing.*;
import java.awt.*;


public class RumourController {
    private DataService model;
    private JPanel mainContainer;
    private CardLayout cardLayout;
    
    // Views
    private RumourListView listView;
    private RumourDetailView detailView;
    private SummaryView summaryView;
    private ReportHistoryView historyView;

    public RumourController(DataService model, JPanel mainContainer, CardLayout cardLayout,
                            RumourListView listView, RumourDetailView detailView, SummaryView summaryView, ReportHistoryView historyView) {
        this.model = model;
        this.mainContainer = mainContainer;
        this.cardLayout = cardLayout;
        this.listView = listView;
        this.detailView = detailView;
        this.summaryView = summaryView;
        this.historyView = historyView;

        initController();
    }

    private void initController() {
        // 1. ไปยังหน้ารายละเอียด
        listView.getViewDetailBtn().addActionListener(e -> {
            int row = listView.getTable().getSelectedRow();
            if (row >= 0) {
                // แปลง index จาก view (กรณี sort) กลับเป็น model index
                int modelRow = listView.getTable().convertRowIndexToModel(row);
                String id = (String) listView.getTable().getModel().getValueAt(modelRow, 0);
                
                Rumour r = model.getAllRumours().stream()
                        .filter(rm -> rm.getRumourId().equals(id)).findFirst().orElse(null);
                
                if (r != null) {
                    detailView.setRumourDetails(r, model.getReportCount(id));
                    cardLayout.show(mainContainer, "DETAIL");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Please select a rumour.");
            }
        });

        // 2. ปุ่มย้อนกลับ
        detailView.getBackBtn().addActionListener(e -> {
            refreshAllViews();
            cardLayout.show(mainContainer, "LIST");
        });

        // 3. User Report Logic
        detailView.getReportBtn().addActionListener(e -> {
            String userId = detailView.getInputUserId();
            String rumourId = detailView.getCurrentRumourId();
            String type = detailView.getReportType();

            if (userId.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter User ID.");
                return;
            }

            // ตรวจสอบว่า User มีจริงไหม (optional logic)
            User user = model.getUser(userId);
            if (user == null) {
                 JOptionPane.showMessageDialog(null, "User ID not found!");
                 return;
            }

            String result = model.addReport(userId, rumourId, type);
            JOptionPane.showMessageDialog(null, result);
            refreshDetailView(rumourId);
        });

        // 4. Auditor Verify Logic 
        detailView.getVerifyBtn().addActionListener(e -> {
            String userId = detailView.getInputUserId();
            String rumourId = detailView.getCurrentRumourId();
            String verifyResult = detailView.getVerifyType(); // "Confirmed TRUE/FALSE"

            User user = model.getUser(userId);
            if (user == null) {
                JOptionPane.showMessageDialog(null, "User ID not found!");
                return;
            }

            // ตรวจสอบบทบาทว่าเป็น Auditor หรือไม่
            if (!"Auditor".equalsIgnoreCase(user.getRole())) {
                JOptionPane.showMessageDialog(null, "Access Denied: Only Auditors can verify.");
                return;
            }

            // ทำการ Verify
            Rumour r = model.getAllRumours().stream()
                    .filter(rm -> rm.getRumourId().equals(rumourId)).findFirst().orElse(null);
            
            if (r != null) {
                r.setVerified(true);
                // เปลี่ยนสถานะเป็นผลลัพธ์การตรวจสอบ (เช่น True News / Fake News)
                r.setStatus(verifyResult.contains("TRUE") ? "True News" : "Fake News");
                
                model.addVerificationLog(userId, rumourId, verifyResult);
                
                //บันทึกการตรวจสอบเข้าประวัติ
                JOptionPane.showMessageDialog(null, "Rumour verified successfully as " + r.getStatus());
                refreshDetailView(rumourId);
            }
        });
    }

    private void refreshDetailView(String rumourId) {
        Rumour r = model.getAllRumours().stream()
                .filter(rm -> rm.getRumourId().equals(rumourId)).findFirst().orElse(null);
        if (r != null) {
            detailView.setRumourDetails(r, model.getReportCount(rumourId));
        }
    }

    public void refreshAllViews() {
        // ส่ง method getReportCount เข้าไปเพื่อให้ view ดึงข้อมูลจำนวนรายงานได้
        listView.updateTable(model.getAllRumours(), id -> model.getReportCount(id));
        summaryView.updateSummary(model.getAllRumours());
        historyView.updateTable(model.getAllReports()); // อัปเดตตารางประวัติ
    }
}
