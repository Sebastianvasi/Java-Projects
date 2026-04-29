package org.example.BusinessLogic;

import org.example.DataModel.Server;
import org.example.DataModel.Task;
import org.example.GUI.SimulationFrame;

import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Random;

public class SimulationManager implements Runnable
{
    private final int timeLimit;
    private final int minArrival;
    private final int maxArrival;
    private final int minService;
    private final int maxService;
    private final int numClients;
    private final int numServers;

    private final Scheduler scheduler;
    private final List<Task> generatedTasks;
    private final FileWriter logWriter;
    private final SimulationFrame frame;

    private int currentTime = 0;

    private int totalWaitingTime = 0;
    private int totalServiceTime = 0;
    private int totalProcessedClients = 0;
    private final Map<Integer, Integer> clientsInQueuesAtTime = new HashMap<>();

    public SimulationManager(int timeLimit,
                             int minArrival,
                             int maxArrival,
                             int minService,
                             int maxService,
                             int numClients,
                             int numServers,
                             SimulationFrame frame) throws Exception
    {
        this.timeLimit = timeLimit;
        this.minArrival = minArrival;
        this.maxArrival = maxArrival;
        this.minService = minService;
        this.maxService = maxService;
        this.numClients = numClients;
        this.numServers = numServers;
        this.frame = frame;

        this.scheduler = new Scheduler(numServers);
        this.scheduler.changeStrategy(Scheduler.SelectionPolicy.SHORTEST_TIME);

        this.generatedTasks = new ArrayList<>();
        this.logWriter = new FileWriter("simulation_log.txt");
    }

    private void generateTasks()
    {
        Random random = new Random();

        for (int i = 1; i <= numClients; i++)
        {
            int arrival = random.nextInt(maxArrival - minArrival + 1) + minArrival;
            int service = random.nextInt(maxService - minService + 1) + minService;
            generatedTasks.add(new Task(i, arrival, service));
        }

        generatedTasks.sort(Comparator.comparingInt(Task::getArrivalTime));
    }

    @Override
    public void run()
    {
        generateTasks();

        while (currentTime <= timeLimit)
        {
            frame.updateSimulationTime(currentTime);

            dispatchArrivedTasks();
            markStartedTasks();
            updateStatistics();
            logStatus();

            if (generatedTasks.isEmpty() && !scheduler.hasTasksInServers())
            {
                break;
            }

            sleepOneSecond();
            currentTime++;
        }

        frame.updateSimulationTime(currentTime);
        updateStatistics();
        finishStats();
        scheduler.stopAllServers();
    }

    private void dispatchArrivedTasks()
    {
        Iterator<Task> iterator = generatedTasks.iterator();

        while (iterator.hasNext())
        {
            Task task = iterator.next();

            if (task.getArrivalTime() <= currentTime)
            {
                scheduler.dispatchTask(task, currentTime);
                iterator.remove();
            }
        }
    }

    private void markStartedTasks()
    {
        for (Server server : scheduler.getServers())
        {
            Task currentTask = server.getTasks().peek();

            if (currentTask != null && currentTask.getStartProcessingTime() == -1)
            {
                currentTask.setStartProcessingTime(currentTime);
            }
        }
    }

    private void updateStatistics()
    {
        int clientsInQueues = 0;

        for (Server server : scheduler.getServers())
        {
            clientsInQueues += server.getTasks().size();
        }

        clientsInQueuesAtTime.put(currentTime, clientsInQueues);

        for (Server server : scheduler.getServers())
        {
            List<Task> completedTasks = server.drainCompletedTasks();

            for (Task finished : completedTasks)
            {
                if (finished.getStartProcessingTime() != -1)
                {
                    int waitingTime =
                            finished.getStartProcessingTime() - finished.getArrivalTime();

                    totalWaitingTime += waitingTime;
                    totalServiceTime += finished.getServiceTime();
                    totalProcessedClients++;
                }
            }
        }
    }

    private void logStatus()
    {
        try
        {
            StringBuilder sb = new StringBuilder();

            sb.append("Time ").append(currentTime).append("\n");
            sb.append("Waiting clients: ");

            if (generatedTasks.isEmpty())
            {
                sb.append("none");
            }
            else
            {
                for (Task task : generatedTasks)
                {
                    sb.append(task).append("; ");
                }
            }

            sb.append("\n");

            int index = 1;
            for (Server server : scheduler.getServers())
            {
                sb.append("Queue ").append(index++).append(": ");

                if (server.getTasks().isEmpty())
                {
                    sb.append("closed");
                }
                else
                {
                    sb.append(server.getTasks());
                }

                sb.append("\n");
            }

            sb.append("\n");

            System.out.print(sb);
            logWriter.write(sb.toString());
            logWriter.flush();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    private void finishStats()
    {
        try
        {
            int peakHour = clientsInQueuesAtTime.entrySet()
                    .stream()
                    .max(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse(-1);

            double averageWaitingTime = totalProcessedClients == 0
                    ? 0
                    : (double) totalWaitingTime / totalProcessedClients;

            double averageServiceTime = totalProcessedClients == 0
                    ? 0
                    : (double) totalServiceTime / totalProcessedClients;

            logWriter.write("Simulation Finished\n");
            logWriter.write("Average waiting time: " + averageWaitingTime + "\n");
            logWriter.write("Average service time: " + averageServiceTime + "\n");
            logWriter.write("Peak hour: " + peakHour + "\n");
            logWriter.close();

            System.out.println("Simulation Finished");
            System.out.println("Average waiting time: " + averageWaitingTime);
            System.out.println("Average service time: " + averageServiceTime);
            System.out.println("Peak hour: " + peakHour);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    private void sleepOneSecond()
    {
        try
        {
            Thread.sleep(1000);
        }
        catch (InterruptedException e)
        {
            Thread.currentThread().interrupt();
        }
    }
}