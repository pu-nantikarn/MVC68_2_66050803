package Model;

import java.util.*;

public class DataService {
    public static List<User> usersTable = new ArrayList<>(); // ตารางเก็บข้อมูลผู้ใช้
    public static List<Rumour> rumourTable = new ArrayList<>(); //ตารางเก็บข้อมูลข่าวลือ
    public static List<Report> reportTable = new ArrayList<>(); // ตารางเก็บข้อมูลประวัติการรายงาน

    public DataService() {
        seedUsers();
        seedRumours();
        seedReports();
    }

    private void seedUsers() {
        // สร้างข้อมูลผู้ใช้ตัวอย่าง 10 คน
        // กลุ่มผู้ใช้ทั่วไป (General Users)
        usersTable.add(new User("id001", "Somchai Jaidee", "General"));
        usersTable.add(new User("id002", "Wipawee Raksangob", "General"));
        usersTable.add(new User("id003", "Karn Thanakul", "General"));
        usersTable.add(new User("id004", "Ladda Panich", "General"));
        usersTable.add(new User("id005", "Prasert Lertlam", "General"));
        usersTable.add(new User("id006", "Aree Meesuk", "General"));
        usersTable.add(new User("id007", "Thanapol Khonkhayan", "General"));
        usersTable.add(new User("id008", "Siriporn Onwan", "General"));

        // กลุ่มผู้ตรวจสอบ (Auditors)
        usersTable.add(new User("id009", "Nattawut Yutitham", "Auditor"));
        usersTable.add(new User("id010", "Pimchanok Truatsop", "Auditor"));
    }
    

    //สร้างข้อมูลข่าวลือตัวอย่าง 8 ข่าว
    private void seedRumours() {
        rumourTable.add(new Rumour("10000001", "Massive Flood Warning in Bangkok", "Facebook", 20));
        rumourTable.add(new Rumour("20000002", "Government Gives Away 20,000 Digital Coin", "Line Group", 40));
        rumourTable.add(new Rumour("30000003", "New Deadly Virus Strain Detected", "Twitter", 15));
        rumourTable.add(new Rumour("40000004", "Famous Celebrity Secret Affair Exposed", "TikTok", 10));
        rumourTable.add(new Rumour("50000005", "Heavy Snowfall Reported in Chiang Mai", "Website", 5));
        rumourTable.add(new Rumour("60000006", "Oil Price Drops to 10 Baht per Liter", "News", 30));
        rumourTable.add(new Rumour("70000007", "Alien Invasion Confirmed by NASA", "YouTube", 5));
        rumourTable.add(new Rumour("80000008", "Stock Market Permanent Closure Announced", "SMS", 10));
    }

    // สร้างรายงานตัวอย่าง: 3 ข่าว ที่มี Panic
    private void seedReports() {
        // --- Panic News #1: Flood Warning (10000001) ---
        // รายงาน 6 ครั้ง
        addReport("id001", "10000001", "Fake");
        addReport("id002", "10000001", "Inciting");
        addReport("id003", "10000001", "Distorted");
        addReport("id004", "10000001", "Fake");
        addReport("id005", "10000001", "Inciting");
        addReport("id006", "10000001", "Distorted");

        // --- Panic News #2: Digital Coin Giveaway (20000002) ---
        // รายงาน 6 ครั้ง
        addReport("id001", "20000002", "Distorted");
        addReport("id002", "20000002", "Fake");
        addReport("id003", "20000002", "Fake");
        addReport("id007", "20000002", "Inciting"); // ใช้ id007 บ้าง
        addReport("id008", "20000002", "Distorted");
        addReport("id009", "20000002", "Fake");

        // --- Panic News #3: New Virus (30000003) ---
        // รายงาน 7 ครั้ง
        addReport("id001", "30000003", "Panic");
        addReport("id002", "30000003", "Fake");
        addReport("id004", "30000003", "Inciting");
        addReport("id005", "30000003", "Distorted");
        addReport("id006", "30000003", "Fake");
        addReport("id007", "30000003", "Distorted");
        addReport("id008", "30000003", "Inciting");

        // --- Normal News ---
        // Celebrity Affair (40000004) - 2 รายงาน
        addReport("id003", "40000004", "Gossip");
        addReport("id004", "40000004", "Fake");

        // Oil Price Drops to 10 Baht  (60000006) - 2 รายงาน
        addReport("id006", "60000006", "Gossip");
        addReport("id007", "60000006", "Distorted");
        
    }

    public List<Rumour> getAllRumours() { return rumourTable; }
    
    public User getUser(String id) { 
        return usersTable.stream().filter(u -> u.getUserId().equals(id)).findFirst().orElse(null); 
    }

    // ค้นหา User ตาม ID
    public List<Report> getAllReports() {
        return reportTable;
    }

    public int getReportCount(String rumourId) {
        return (int) reportTable.stream().filter(r -> r.getRumourId().equals(rumourId)).count();
    }

    //ฟังก์ชันเพิ่มรายงานข่าวและตรวจสอบเงื่อนไข Panic
    public String addReport(String userId, String rumourId, String type) {
        // ค้นหาข่าวลือจาก ID
        Rumour rumour = rumourTable.stream().filter(rm -> rm.getRumourId().equals(rumourId)).findFirst().orElse(null);
        if (rumour == null) return "Rumour not found.";
        
        //ข่าวที่ตรวจสอบแล้วรายงานเพิ่มไม่ได้
        if (rumour.isVerified()) return "Cannot report verified rumour.";

        //ผู้ใช้หนึ่งคนรายงานซ้ำไม่ได้
        boolean alreadyReported = reportTable.stream()
                .anyMatch(rep -> rep.getUserId().equals(userId) && rep.getRumourId().equals(rumourId));
        if (alreadyReported) return "You have already reported this rumour.";

        //บันทึกการรายงานลงใน List
        reportTable.add(new Report(userId, rumourId, type));

        //เกิน 5 รายงาน -> Panic 
        if (getReportCount(rumourId) > 5) {
            rumour.setStatus("Panic");
        }
        return "Reported successfully.";
    }

    // ฟังก์ชันบันทึกประวัติการตรวจสอบข่าวโดย Auditor
    public void addVerificationLog(String auditorId, String rumourId, String result) {
        reportTable.add(new Report(auditorId, rumourId, "AUDIT: " + result));
    }
}
