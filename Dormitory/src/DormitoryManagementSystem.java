import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DormitoryManagementSystem extends JFrame {
    private DormitoryManager manager; // 寝室管理对象
    private JTextArea displayArea;    // 显示学生信息的文本区域

    // 构造函数：初始化界面
    public DormitoryManagementSystem() {
        manager = new DormitoryManager();
        initializeUI();
    }

    // 初始化界面
    private void initializeUI() {
        setTitle("寝室管理系统"); // 设置窗口标题
        setSize(600, 400);       // 设置窗口大小
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 关闭窗口时退出程序
        setLayout(new BorderLayout()); // 设置布局管理器

        // 输入面板：用于输入学生信息
        JPanel inputPanel = new JPanel(new GridLayout(6, 2)); // 6 行 2 列的网格布局
        JTextField nameField = new JTextField(); // 姓名输入框
        JTextField idField = new JTextField();   // 学号输入框
        JComboBox<String> statusComboBox = new JComboBox<>(new String[]{"入住", "放假", "休学"}); // 状态下拉框
        JComboBox<String> floorComboBox = new JComboBox<>(new String[]{"1楼", "2楼", "3楼", "4楼", "5楼", "6楼"}); // 楼层下拉框
        JComboBox<String> roomComboBox = new JComboBox<>(); // 寝室号下拉框
        for (int i = 1; i <= 20; i++) {
            roomComboBox.addItem("寝室" + i); // 添加寝室号选项
        }
        JComboBox<String> bedComboBox = new JComboBox<>(new String[]{"1号床", "2号床", "3号床", "4号床"}); // 床位下拉框

        // 将输入组件添加到输入面板
        inputPanel.add(new JLabel("姓名:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("学号:"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("状态:"));
        inputPanel.add(statusComboBox);
        inputPanel.add(new JLabel("楼层:"));
        inputPanel.add(floorComboBox);
        inputPanel.add(new JLabel("寝室号:"));
        inputPanel.add(roomComboBox);
        inputPanel.add(new JLabel("床位号:"));
        inputPanel.add(bedComboBox);

        // 按钮面板：用于操作学生信息
        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("添加学生");
        JButton removeButton = new JButton("删除学生");
        JButton updateButton = new JButton("更新状态");
        JButton viewAllButton = new JButton("查看所有学生");

        // 将按钮添加到按钮面板
        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(viewAllButton);

        // 显示区域：用于显示学生信息
        displayArea = new JTextArea();
        displayArea.setEditable(false); // 设置为不可编辑
        JScrollPane scrollPane = new JScrollPane(displayArea); // 添加滚动条

        // 将组件添加到主窗口
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        // 添加按钮事件监听器
        addButton.addActionListener(e -> {
            String name = nameField.getText();
            String id = idField.getText();
            String status = (String) statusComboBox.getSelectedItem();
            String dormitory = floorComboBox.getSelectedItem() + "-" + roomComboBox.getSelectedItem();
            int bedNumber = bedComboBox.getSelectedIndex() + 1;

            Student student = new Student(name, id, status, dormitory, bedNumber);
            manager.addStudent(student);
            updateDisplay(); // 更新显示区域
        });

        removeButton.addActionListener(e -> {
            String id = idField.getText();
            manager.removeStudent(id);
            updateDisplay(); // 更新显示区域
        });

        updateButton.addActionListener(e -> {
            String id = idField.getText();
            String status = (String) statusComboBox.getSelectedItem();
            manager.updateStudentStatus(id, status);
            updateDisplay(); // 更新显示区域
        });

        viewAllButton.addActionListener(e -> {
            showAllStudents(); // 显示所有学生信息
        });
    }

    // 更新显示区域
    private void updateDisplay() {
        displayArea.setText(""); // 清空显示区域
        for (Student student : manager.getStudents()) {
            displayArea.append(student.toString() + "\n"); // 添加学生信息
        }
    }

    // 显示所有学生信息
    private void showAllStudents() {
        JFrame allStudentsFrame = new JFrame("所有学生信息");
        allStudentsFrame.setSize(500, 400);
        allStudentsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextArea allStudentsArea = new JTextArea();
        allStudentsArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(allStudentsArea);

        for (Student student : manager.getStudents()) {
            allStudentsArea.append(student.toString() + "\n"); // 添加学生信息
        }

        allStudentsFrame.add(scrollPane);
        allStudentsFrame.setVisible(true);
    }

    // 主方法：启动程序
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DormitoryManagementSystem().setVisible(true);
        });
    }
}