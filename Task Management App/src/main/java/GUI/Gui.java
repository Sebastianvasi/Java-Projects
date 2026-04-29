package GUI;

import DataModel.*;
import BusinessLogic.*;
import DataAccess.Access;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class Gui extends JFrame
{

    private TaskManagement tm;
    private JTextArea area = new JTextArea(20, 40);
    private final String FILE = "data.ser";

    public Gui()
    {

        Object obj = Access.load(FILE);
        if (obj != null)
            tm = (TaskManagement) obj;
        else
            tm = new TaskManagement();

        setTitle("Task Manager");
        setSize(750, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(0, 1));

        JButton addEmp = new JButton("Add Employee");
        JButton addSimpleTask = new JButton("Add Simple Task");
        JButton addComplexTask = new JButton("Add Complex Task");
        JButton assign = new JButton("Assign Task");
        JButton delete = new JButton("Delete Task");
        JButton modify = new JButton("Toggle Status");
        JButton duration = new JButton("Employee Duration");
        JButton stats = new JButton("Statistics");
        JButton save = new JButton("Save");

        panel.add(addEmp);
        panel.add(addSimpleTask);
        panel.add(addComplexTask);
        panel.add(assign);
        panel.add(delete);
        panel.add(modify);
        panel.add(duration);
        panel.add(stats);
        panel.add(save);

        add(panel, BorderLayout.WEST);
        add(new JScrollPane(area), BorderLayout.CENTER);

        Runnable refreshView = () ->
        {
            area.setText("");

            area.append("UNASSIGNED TASKS\n");
            for (Task t : tm.getUnassignedTasks())
            {
                printTask(t, 0);
            }

            area.append("\nEMPLOYEES\n");

            for (var entry : tm.getMap().entrySet())
            {
                area.append(entry.getKey() + "\n");

                int total = tm.calculateEmployeeWorkDuration(entry.getKey().getIdEmployee());
                area.append(" Duration: " + total + "\n");

                for (Task t : entry.getValue())
                {
                    printTask(t, 1);
                }
            }
        };

        addEmp.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID"));
            String name = JOptionPane.showInputDialog("Name");

            tm.addEmployee(new Employee(id, name));
            refreshView.run();
        });

        addSimpleTask.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Task ID"));
            int s = Integer.parseInt(JOptionPane.showInputDialog("Start"));
            int en = Integer.parseInt(JOptionPane.showInputDialog("End"));

            tm.addTask(new SimpleTask(id, s, en));
            refreshView.run();
        });

        addComplexTask.addActionListener(e -> {

            ComplexTask ct = createComplexTask();
            tm.addTask(ct);
            refreshView.run();
        });

        assign.addActionListener(e -> {
            int empId = Integer.parseInt(JOptionPane.showInputDialog("Employee ID"));
            int taskId = Integer.parseInt(JOptionPane.showInputDialog("Task ID"));

            tm.assignTaskToEmployee(empId, taskId);
            refreshView.run();
        });

        delete.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Task ID"));

            tm.deleteTask(id);
            refreshView.run();
        });

        modify.addActionListener(e -> {
            int empId = Integer.parseInt(JOptionPane.showInputDialog("Employee ID"));
            int taskId = Integer.parseInt(JOptionPane.showInputDialog("Task ID"));

            tm.modifyTaskStatus(empId, taskId);
            refreshView.run();
        });

        duration.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Employee ID"));

            int result = tm.calculateEmployeeWorkDuration(id);
            JOptionPane.showMessageDialog(this, "Duration: " + result);
        });

        stats.addActionListener(e -> {

            area.setText("");

            area.append(" > 40h \n");
            for (String s : Utility.filterEmployees(tm))
            {
                area.append(s + "\n");
            }

            area.append("\n STATS \n");

            Map<String, Map<String, Integer>> map = Utility.taskStats(tm);

            for (String emp : map.keySet())
            {
                area.append(emp + "\n");

                for (String status : map.get(emp).keySet())
                {
                    area.append("   " + status + ": " + map.get(emp).get(status) + "\n");
                }
            }
        });

        save.addActionListener(e -> {
            Access.save(tm, FILE);
            JOptionPane.showMessageDialog(this, "Saved!");
        });

        refreshView.run();
    }

    private ComplexTask createComplexTask()
    {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Complex ID"));
        ComplexTask ct = new ComplexTask(id);

        while (true)
        {
            String option = JOptionPane.showInputDialog(
                    "1 = new simple task\n2 = existing task\n3 = new complex task\n0 = stop");

            if (option.equals("0"))
                break;

            if (option.equals("1"))
            {
                int tid = Integer.parseInt(JOptionPane.showInputDialog("Subtask ID"));
                int s = Integer.parseInt(JOptionPane.showInputDialog("Start"));
                int en = Integer.parseInt(JOptionPane.showInputDialog("End"));

                ct.addTask(new SimpleTask(tid, s, en));
            }
            else if (option.equals("2"))
            {
                int tid = Integer.parseInt(JOptionPane.showInputDialog("Existing Task ID"));

                Task existing = tm.findTask(tid);

                if (existing != null)
                {
                    ct.addTask(existing);
                }
                else
                {
                    JOptionPane.showMessageDialog(this, "Task not found!");
                }
            }
            else if (option.equals("3"))
            {
                ComplexTask nested = createComplexTask();
                ct.addTask(nested);
            }
        }

        return ct;
    }

    private void printTask(Task t, int level)
    {
        String prefix = "   ".repeat(level);
        area.append(prefix + t + "\n");

        if (t instanceof ComplexTask ct)
        {
            for (Task sub : ct.getTasks())
            {
                printTask(sub, level + 1);
            }
        }
    }
}