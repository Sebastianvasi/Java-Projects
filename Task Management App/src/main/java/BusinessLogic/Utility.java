package BusinessLogic;
import DataModel.Employee;
import DataModel.Task;
import java.util.*;

public class Utility
{

    public static List<String> filterEmployees(TaskManagement tm)
    {
        List<String> result = new ArrayList<>();

        for (Employee e : tm.getMap().keySet())
        {
            int duration = tm.calculateEmployeeWorkDuration(e.getIdEmployee());
            if (duration > 40)
            {
                result.add(e.getName() + " (" + duration + ")");
            }
        }

        result.sort(Comparator.naturalOrder());
        return result;
    }

    public static Map<String, Map<String, Integer>> taskStats(TaskManagement tm)
    {
        Map<String, Map<String, Integer>> result = new HashMap<>();

        for (Employee e : tm.getMap().keySet())
        {
            int completed = 0;
            int uncompleted = 0;

            for (Task t : tm.getMap().get(e))
            {
                if (t.getStatusTask().equals("Completed"))
                    completed++;
                else
                    uncompleted++;
            }

            Map<String, Integer> stats = new HashMap<>();
            stats.put("Completed", completed);
            stats.put("Uncompleted", uncompleted);

            result.put(e.getName(), stats);
        }

        return result;
    }
}