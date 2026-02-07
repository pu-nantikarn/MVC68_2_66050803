package Model;
import java.util.*;

public class Rumour {
    //รหัสข่าวลือ , หัวข้อข่าว, แหล่งที่มา, วันที่สร้าง, คะแนนความน่าเชื่อถือ (credibility score), สถานะ (ปกติ / panic)
    private String rumourId; 
    private String topic;
    private String source;
    private Date createdDate;
    private int credibilityScore;
    private String status; // "Normal" or "Panic"
    private boolean isVerified; //ข่าวที่ถูกตรวจสอบแล้ว

    public Rumour(String id, String topic, String source, int score) {
        if (id.length() != 8 || id.startsWith("0")) {
            throw new IllegalArgumentException("ID must be 8 digits and not start with 0");
        }//check รหัสข่าวลือ โดยตัวแรกไม่ขึ้นต้นด้วย 0 มี 8 หลัก
        this.rumourId = id;
        this.topic = topic;
        this.source = source;
        this.createdDate = new Date();
        this.credibilityScore = score;
        this.status = "Normal";
        this.isVerified = false;
    }

    // Getters and Setters
    public String getRumourId() { return rumourId; }
    public String getTopic() { return topic; }
    public String getStatus() { return status; }
    public String getSource() { return source; }
    public Date getCreatedDate() { return createdDate; }
    public void setStatus(String status) { this.status = status; }
    public int getCredibilityScore() { return credibilityScore; }
    public boolean isVerified() { return isVerified; }
    public void setVerified(boolean verified) { isVerified = verified; }
    
    @Override
    public String toString() { return topic + " (" + status + ")"; }
}
