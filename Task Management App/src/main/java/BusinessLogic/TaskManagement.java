package BusinessLogic;

import DataModel.Employee;
import DataModel.Task;
import DataModel.ComplexTask;

import java.io.Serializable;
import java.util.*;

public class TaskManagement implements Serializable
{

    private Map<Employee, List<Task>> map = new HashMap<>();
    private List<Task> unassignedTasks = new ArrayList<>();

    public void addEmployee(Employee e)
    {
        map.putIfAbsent(e, new ArrayList<>());
    }

    public Employee findEmployee(int id)
    {
        for (Employee e : map.keySet())
        {
            if (e.getIdEmployee() == id) return e;
        }
        return null;
    }

    public void addTask(Task task)
    {
        unassignedTasks.add(task);
    }

    public void assignTaskToEmployee(int idEmployee, int idTask)
    {
        Employee e = findEmployee(idEmployee);

        if (e != null)
        {
            Task found = null;

            for (Task t : unassignedTasks) {
                if (t.getIdTask() == idTask) {
                    found = t;
                    break;
                }
            }
            if (found != null)
            {
                map.get(e).add(found);
                unassignedTasks.remove(found);
            }
        }
    }

    public void deleteTask(int idTask)
    {

        unassignedTasks.removeIf(t -> t.getIdTask() == idTask);
        for (Employee e : map.keySet())
        {
            map.get(e).removeIf(t -> t.getIdTask() == idTask);
        }
    }

    public int calculateEmployeeWorkDuration(int idEmployee)
    {
        Employee e = findEmployee(idEmployee);
        int total = 0;

        if (e != null)
        {
            for (Task t : map.get(e))
            {
                if (t instanceof ComplexTask ct)
                {
                    ct.updateStatus();
                }

                if (t.getStatusTask().equals("Completed"))
                {
                    total += t.estimateDuration();
                }
            }
        }
        return total;
    }

    public Task findTask(int idTask)
    {
        for (Task t : unassignedTasks)
        {
            Task found = findRecursive(t, idTask);
            if (found != null)
                return found;
        }

        for (Employee e : map.keySet())
        {
            for (Task t : map.get(e))
            {
                Task found = findRecursive(t, idTask);
                if (found != null)
                    return found;
            }
        }

        return null;
    }

    private Task findRecursive(Task t, int idTask)
    {
        if (t.getIdTask() == idTask)
            return t;

        if (t instanceof ComplexTask ct)
        {
            for (Task sub : ct.getTasks())
            {
                Task found = findRecursive(sub, idTask);
                if (found != null)
                    return found;
            }
        }

        return null;
    }

    public void modifyTaskStatus(int idEmployee, int idTask)
    {
        Employee e = findEmployee(idEmployee);

        if (e != null)
        {
            for (Task t : map.get(e))
            {
                Task found = findRecursive(t, idTask);
                if (found != null)
                {
                    toggleTask(found);
                }
            }
        }
    }

    private void toggleTask(Task t)
    {
        if (t.getStatusTask().equals("Completed"))
            t.setStatusTask("Uncompleted");
        else
            t.setStatusTask("Completed");
    }

    public Map<Employee, List<Task>> getMap()
    {
        return map;
    }

    public List<Task> getUnassignedTasks()
    {
        return unassignedTasks;
    }
}