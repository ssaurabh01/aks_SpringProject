package org.example;

//use case:- Monitor karna hai ki last X seconds mai kitni request aayi hai,
// like -> firewall,rate limiting, network analysis

//Title -> Real time request monitor using Sliding window

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

//Problem Statement: Har ek incoming request ka timestamp will store. Har second ya fixed interval pe check
//                  karenge ki pichle X seconds mai kitni request aayi hai. Agar request limit exceed ho gyi
//                  tho alert generate karenge.
public class SlidingWindowReallLifeExample {
    public static class RequestMonitor{
        private final Queue<Long> timestamps; //Queue kyuki FIFO , purani request phele hatni hai
        private final int timeWindowInSeconds;
        private final int maxRequests;


        public RequestMonitor(int timeWindowInSeconds, int maxRequests) {
            //Queue ek interface hai jiska actual object nahi ban shakta directly iss liye uska implementation
            //class LinkedList liye hai.
            this.timestamps = new LinkedList<>();
            this.timeWindowInSeconds = timeWindowInSeconds;
            this.maxRequests = maxRequests;
        }

        public boolean allowRequest(){
            //System is a final class to get clock current time in mili seconds
            long currentTime = System.currentTimeMillis();
            long windowStart = currentTime - (timeWindowInSeconds * 1000); //convert  milliseconds into seconds

            //remove timestamps older than time window
            while(!timestamps.isEmpty() && timestamps.peek() < windowStart){
                timestamps.poll();
            }
            if(timestamps.size() < maxRequests){
                timestamps.offer(currentTime);
                return true;
            }
            else {
                return false;
            }
        }
        public int getCurrentRequestCount(){
            return  timestamps.size();
        }
    }

    public static void main(String[] args) {
        RequestMonitor requestMonitor = new RequestMonitor(10,5);
        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.println("Send request (press enter)...");
            scanner.nextLine();

            if(requestMonitor.allowRequest()){
                System.out.println("Request allowed. Current count: " + requestMonitor.getCurrentRequestCount());

            }else{
                System.out.println("Request blocked! Too many requests...");
            }
        }
    }
}
