package org.example.BusinessLogic;

import org.example.DataModel.Server;
import org.example.DataModel.Task;

import java.util.List;

public class ShortestQueueStrategy implements Strategy
{
    @Override
    public void addTask(List<Server> servers, Task task)
    {
        Server best = servers.get(0);

        for (Server server : servers)
        {
            if (server.getTasks().size() < best.getTasks().size())
            {
                best = server;
            }
        }

        best.addTask(task);
    }
}