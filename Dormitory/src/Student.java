public class Student {
    private String name;        // 学生姓名
    private String id;          // 学生学号
    private String status;      // 学生状态（入住、放假、休学）
    private String dormitory;   // 寝室号（格式：楼层-寝室号，如 "1楼-寝室1"）
    private int bedNumber;      // 床位号（1-4）

    // 构造函数：初始化学生信息
    public Student(String name, String id, String status, String dormitory, int bedNumber) {
        this.name = name;
        this.id = id;
        this.status = status;
        this.dormitory = dormitory;
        this.bedNumber = bedNumber;
    }

    // Getter 和 Setter 方法：用于访问和修改学生信息
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDormitory() { return dormitory; }
    public void setDormitory(String dormitory) { this.dormitory = dormitory; }
    public int getBedNumber() { return bedNumber; }
    public void setBedNumber(int bedNumber) { this.bedNumber = bedNumber; }

    // toString 方法：返回学生信息的字符串表示
    public String toString() {
        return "姓名: " + name + ", 学号: " + id + ", 状态: " + status + ", 寝室: " + dormitory + ", 床位: " + bedNumber;
    }
}