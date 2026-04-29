package DataModel;

import java.io.Serializable;
import java.util.Objects;

public class Employee implements Serializable
{
    private int idEmployee;
    private String name;

    public Employee(int idEmployee, String name)
    {
        this.idEmployee = idEmployee;
        this.name = name;
    }

    public int getIdEmployee()
    {
        return idEmployee;
    }

    public String getName()
    {
        return name;
    }

    @Override
    public String toString()
    {
        return idEmployee + " - " + name;
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;
        if (!(o instanceof Employee))
            return false;
        Employee e = (Employee) o;
        return idEmployee == e.idEmployee;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(idEmployee);
    }
}