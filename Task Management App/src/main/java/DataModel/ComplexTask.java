package DataModel;

import java.util.ArrayList;
import java.util.List;

public final class ComplexTask extends Task
{

    private List<Task> tasks = new ArrayList<>();

    public ComplexTask(int idTask)
    {
        super(idTask);
    }

    public void addTask(Task task)
    {
        tasks.add(task);
        updateStatus();
    }

    public void deleteTask(Task task)
    {
        tasks.remove(task);
        updateStatus();
    }

    public List<Task> getTasks()
    {
        return tasks;
    }

    public void updateStatus()
    {
        if (tasks.isEmpty())
        {
            this.statusTask = "Uncompleted";
            return;
        }

        for (Task t : tasks)
        {
            if (t instanceof ComplexTask ct)
            {
                ct.updateStatus();
            }

            if (!t.getStatusTask().equals("Completed"))
            {
                this.statusTask = "Uncompleted";
                return;
            }
        }

        this.statusTask = "Completed";
    }

    @Override
    public int estimateDuration()
    {
        int sum = 0;
        for (Task t : tasks)
        {
            sum += t.estimateDuration();
        }
        return sum;
    }

    @Override
    public void setStatusTask(String statusTask)
    {
        updateStatus();
    }

    @Override
    public String toString()
    {
        return "ComplexTask " + idTask + " Duration=" + estimateDuration() + " Status=" + statusTask;
    }
}