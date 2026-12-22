package com.expensetracker.smart_expense_tracker.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class RateLimitService {
    private final Map<String,List<Long>> requests = new ConcurrentHashMap<>();

    private final int MAX_REQUESTS = 6;
    private final long TIME_WINDOW = 60_000;

    public boolean isAllowed(String email){
        System.out.println("Rate limiter called for: " + email);
        long currentTime = System.currentTimeMillis();

        requests.putIfAbsent(email, new ArrayList<>());

        List<Long> userRequests = requests.get(email);

        synchronized(userRequests){
            userRequests.removeIf(time-> currentTime-time >= TIME_WINDOW);
             System.out.println(
            "Current request count: " + userRequests.size()
        );
            if(userRequests.size()>=MAX_REQUESTS){
                System.out.println("RATE LIMIT EXCEEDED!");
                return false;
            }

            userRequests.add(currentTime);

            return true;
        }
    }


}
