package DataAccess;
import java.io.*;

public class Access
{

    public static void save(Object obj, String file)
    {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file)))
        {
            oos.writeObject(obj);
        } catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    public static Object load(String file)
    {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file)))
        {
            return ois.readObject();
        } catch (Exception e)
        {
            System.out.println("Load failed, creating new data...");
            return null;
        }
    }
}