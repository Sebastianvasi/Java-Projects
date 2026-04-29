package org.example.BusinessLogic;

import org.example.DataModel.Server;
import org.example.DataModel.Task;

import java.util.List;

public class TimeStrategy implements Strategy
{
    @Override
    public void addTask(List<Server> servers, Task task)
    {
        Server best = servers.get(0);
        int bestWaitingTime = calculateQueueTime(best);

        for (Server server : servers)
        {
            int waitingTime = calculateQueueTime(server);

            if (waitingTime < bestWaitingTime)
            {
                best = server;
                bestWaitingTime = waitingTime;
            }
        }

        best.addTask(task);
    }

    private int calculateQueueTime(Server server)
    {
        return server.getTasks().stream()
                .mapToInt(Task::getRemainingServiceTime)
                .sum();
    }
}