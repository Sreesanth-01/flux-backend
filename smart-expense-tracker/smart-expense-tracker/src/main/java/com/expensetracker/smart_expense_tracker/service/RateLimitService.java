package com.expensetracker.smart_expense_tracker.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class RateLimitService {
    private final Map<String,List<Long>> requests = new ConcurrentHashMap<>();

    private final int MAX_REQUESTS = 10;
    private final long TIME_WINDOW = 60_000;

    public boolean isAllowed(String email){
        long currentTime = System.currentTimeMillis();

        requests.putIfAbsent(email, new ArrayList<>());

        List<Long> userRequests = requests.get(email);

        synchronized(userRequests){
            userRequests.removeIf(time-> currentTime-time >= TIME_WINDOW);

            if(userRequests.size()>=MAX_REQUESTS){
                return false;
            }

            userRequests.add(currentTime);

            return true;
        }
    }


}
