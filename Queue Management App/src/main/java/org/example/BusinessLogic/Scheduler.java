package org.example.BusinessLogic;

import org.example.DataModel.Server;
import org.example.DataModel.Task;

import java.util.ArrayList;
import java.util.List;

public class Scheduler
{
    private final List<Server> servers;
    private final List<Thread> threads;
    private Strategy strategy;

    public Scheduler(int maxServers)
    {
        servers = new ArrayList<>();
        threads = new ArrayList<>();

        for (int i = 0; i < maxServers; i++)
        {
            Server server = new Server();
            servers.add(server);

            Thread thread = new Thread(server);
            threads.add(thread);
            thread.start();
        }
    }

    public void changeStrategy(SelectionPolicy policy)
    {
        if (policy == SelectionPolicy.SHORTEST_QUEUE)
        {
            strategy = new ShortestQueueStrategy();
        }
        else
        {
            strategy = new TimeStrategy();
        }
    }

    public void dispatchTask(Task task, int currentTime)
    {
        task.setQueueArrivalTime(currentTime);
        strategy.addTask(servers, task);
    }

    public List<Server> getServers()
    {
        return servers;
    }

    public boolean hasTasksInServers()
    {
        for (Server server : servers)
        {
            if (!server.getTasks().isEmpty())
            {
                return true;
            }
        }
        return false;
    }

    public void stopAllServers()
    {
        for (Server server : servers)
        {
            server.stopServer();
        }

        for (Thread thread : threads)
        {
            thread.interrupt();
        }
    }

    public enum SelectionPolicy
    {
        SHORTEST_QUEUE, SHORTEST_TIME
    }
}