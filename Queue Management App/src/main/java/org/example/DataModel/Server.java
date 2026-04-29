package org.example.DataModel;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class Server implements Runnable
{
    private final BlockingQueue<Task> tasks;
    private final BlockingQueue<Task> completedTasks;
    private volatile boolean running;

    public Server()
    {
        this.tasks = new LinkedBlockingQueue<>();
        this.completedTasks = new LinkedBlockingQueue<>();
        this.running = true;
    }

    public void addTask(Task task)
    {
        tasks.add(task);
    }

    public BlockingQueue<Task> getTasks()
    {
        return tasks;
    }

    public List<Task> drainCompletedTasks()
    {
        List<Task> completed = new ArrayList<>();
        completedTasks.drainTo(completed);
        return completed;
    }

    public void stopServer()
    {
        running = false;
    }

    @Override
    public void run()
    {
        while (running)
        {
            try
            {
                Task currentTask = tasks.peek();

                if (currentTask != null)
                {
                    currentTask.decrementServiceTime();

                    if (currentTask.getRemainingServiceTime() == 0)
                    {
                        Task finished = tasks.take();
                        completedTasks.put(finished);
                    }
                }

                Thread.sleep(1000);
            }
            catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}