import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DormitoryManager {
    private List<Student> students; // 存储所有学生的列表
    private static final String FILE_PATH = "students.txt"; // 文件路径.jhgfbhnmj,k.l,kmjhgtfrdsxazloik8u76yt5r4fe3dwaq =1` 12323\=-09843454.'////

    // 构造函数：初始化学生列表并加载文件中的数据
    public DormitoryManager() {
        students = new ArrayList<>();
        loadStudentsFromFile(); // 启动时加载数据，将文件中的信息传输到list中
    }

    // 添加学生
    public void addStudent(Student student) {
        students.add(student);
        saveStudentsToFile(); // 保存到文件
    }

    // 删除学生（根据学号）
    public void removeStudent(String id) {
        students.removeIf(student -> student.getId().equals(id));
        saveStudentsToFile(); // 保存到文件
    }

    // 获取所有学生
    public List<Student> getStudents() {
        return students;
    }

    // 更新学生状态（根据学号）
    public void updateStudentStatus(String id, String status) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                student.setStatus(status);
                break;
            }
        }
        saveStudentsToFile(); // 保存到文件
    }

    // 从文件加载学生信息
    private void loadStudentsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(","); // 按逗号分隔每行数据
                if (parts.length == 5) {
                    // 解析每行数据并创建 Student 对象
                    Student student = new Student(parts[0], parts[1], parts[2], parts[3], Integer.parseInt(parts[4]));
                    students.add(student); // 添加到学生列表
                }
            }
        } catch (IOException e) {
            System.out.println("文件读取失败，可能是文件不存在，将创建新文件。");
        }
    }

    // 保存学生信息到文件
    private void saveStudentsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {//将list的数据传输到文件中，覆盖之前的信息
            for (Student student : students) {
                // 将学生信息格式化为字符串并写入文件
                writer.write(student.getName() + "," +
                        student.getId() + "," +
                        student.getStatus() + "," +
                        student.getDormitory() + "," +
                        student.getBedNumber());
                writer.newLine(); // 换行
            }
        } catch (IOException e) {
            System.out.println("文件保存失败: " + e.getMessage());
        }
    }
}