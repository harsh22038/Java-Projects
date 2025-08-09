package com.dsainjavademo;

import java.util.Arrays;

class Job {
    int id;       // Job ID
    int deadline; // Deadline of job
    int profit;   // Profit if job is done before or on deadline

    public Job(int id, int deadline, int profit) {
        this.id = id;
        this.deadline = deadline;
        this.profit = profit;
    }
}

public class JobScheduling {

    // Function to schedule jobs to maximize profit
    public static void jobScheduling(Job[] jobs) {
        // Step 1: Sort jobs by profit in descending order
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);

        // Step 2: Find the maximum deadline
        int maxDeadline = 0;
        for (Job job : jobs) {
            if (job.deadline > maxDeadline) {
                maxDeadline = job.deadline;
            }
        }

        // Step 3: Create time slots array
        int[] slot = new int[maxDeadline + 1];
        Arrays.fill(slot, -1); // -1 means empty slot

        int totalProfit = 0;
        int jobCount = 0;

        // Step 4: Assign jobs to slots
        for (Job job : jobs) {
            // Find a free slot from job.deadline to 1
            for (int t = job.deadline; t > 0; t--) {
                if (slot[t] == -1) {
                    slot[t] = job.id; // Assign job
                    totalProfit += job.profit;
                    jobCount++;
                    break;
                }
            }
        }

        // Step 5: Display results
        System.out.println("Total Jobs Done: " + jobCount);
        System.out.println("Total Profit: " + totalProfit);
        System.out.print("Job Sequence: ");
        for (int i = 1; i <= maxDeadline; i++) {
            if (slot[i] != -1) {
                System.out.print("Job" + slot[i] + " ");
            }
        }
        System.out.println();
    }

    // Driver method
    public static void main(String[] args) {
        Job[] jobs = {
                new Job(1, 2, 100),
                new Job(2, 1, 19),
                new Job(3, 2, 27),
                new Job(4, 1, 25),
                new Job(5, 3, 15)
        };

        jobScheduling(jobs);
    }
}
       