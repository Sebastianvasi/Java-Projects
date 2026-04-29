package org.example.DataModel;

public class Task
{
    private final int id;
    private final int arrivalTime;
    private final int serviceTime;
    private int remainingServiceTime;
    private int queueArrivalTime;
    private int startProcessingTime = -1;

    public Task(int id, int arrivalTime, int serviceTime)
    {
        this.id = id;
        this.arrivalTime = arrivalTime;
        this.serviceTime = serviceTime;
        this.remainingServiceTime = serviceTime;
    }

    public int getId()
    {
        return id;
    }

    public int getArrivalTime()
    {
        return arrivalTime;
    }

    public int getServiceTime()
    {
        return serviceTime;
    }

    public int getRemainingServiceTime()
    {
        return remainingServiceTime;
    }

    public int getStartProcessingTime()
    {
        return startProcessingTime;
    }

    public void setStartProcessingTime(int time)
    {
        this.startProcessingTime = time;
    }

    public void setQueueArrivalTime(int time)
    {
        this.queueArrivalTime = time;
    }

    public int getQueueArrivalTime()
    {
        return queueArrivalTime;
    }

    public void decrementServiceTime()
    {
        if (remainingServiceTime > 0)
        {
            remainingServiceTime--;
        }
    }

    @Override
    public String toString()
    {
        return "(" + id + "," + arrivalTime + "," + remainingServiceTime + ")";
    }
}