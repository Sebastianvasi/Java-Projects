package org.example.BusinessLogic;

import org.example.DataModel.Server;
import org.example.DataModel.Task;

import java.util.List;

public interface Strategy
{
    void addTask(List<Server> servers, Task task);
}