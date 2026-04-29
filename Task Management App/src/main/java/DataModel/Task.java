package DataModel;

import java.io.Serializable;

public sealed abstract class Task implements Serializable
        permits SimpleTask, ComplexTask
{

    protected int idTask;
    protected String statusTask;

    public Task(int idTask)
    {
        this.idTask = idTask;
        this.statusTask = "Uncompleted";
    }

    public int getIdTask()
    {
        return idTask;
    }

    public String getStatusTask()
    {
        return statusTask;
    }

    public void setStatusTask(String statusTask)
    {
        this.statusTask = statusTask;
    }

    public abstract int estimateDuration();
}