import java.util.*;
public class JavaPrac2 {
    public static double averageWaitingTime(int[][] customers) {
        double total_waiting_time = 0;
        int current_time = 0;

        for (int[] customer : customers) {
            int arrival = customer[0];
            int service = customer[1];
            if (current_time < arrival) {
                current_time = arrival;
            }
            int waiting_time = current_time - arrival + service;
            total_waiting_time += waiting_time;
            current_time += service;
        }

        return total_waiting_time / customers.length;
    }
    public static void main(String args[]){
        int customers[][]={[1,2],[2,3]};
         JavaPrac2 obj = new JavaPrac2();
        double avgWaitingTime = obj.averageWaitingTime(customers);
        System.out.println("Average Waiting Time: " + avgWaitingTime);
    }
}