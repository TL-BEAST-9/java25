import java.io.*;
import java.util.*;


public class RandNum 
{
    public static void main(String[] args) 
    {
        Vector<Integer> vector = new Vector<>();
        int[] arr = new int[100];
        Random rand = new Random();
        int cnt = 0;

        
        while (cnt < 100) {
            int num = rand.nextInt(1000); // 0 to 999
            if (!vector.contains(num)) {
                vector.add(num);
                arr[cnt] = num;
                cnt++;
            }
        }

       
        vector.sort(null);
        Arrays.sort(arr);

        
        try 
        {
            FileWriter fw = new FileWriter("num.tat");
            for (int i = 0; i < arr.length; i++) 
            {
                fw.write(arr[i] + "\n");
            }
            fw.close();
        } 
        catch (Exception e) {}
    }
}
