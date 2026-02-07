package Model;

import java.util.*;

public class Report {
    //รหัสผู้รายงาน, รหัสข่าวลือ, วันที่รายงาน, ประเภทรายงาน
    private String userId;
    private String rumourId;
    private Date reportDate;
    private String reportType; // "Distorted", "Inciting", "Fake"

    public Report(String userId, String rumourId, String type) {
        this.userId = userId;
        this.rumourId = rumourId;
        this.reportDate = new Date();
        this.reportType = type;
    }
    // Getters 
    public String getRumourId() { return rumourId; }
    public String getUserId() { return userId; }
    public Date getReportDate() { return reportDate; }
    public String getReportType() { return reportType; }
}
