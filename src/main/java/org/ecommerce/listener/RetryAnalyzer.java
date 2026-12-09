package org.ecommerce.listener;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class RetryAnalyzer implements IRetryAnalyzer {
    /*
    //This code is simple but not threadsafe
    private static final int MAX_RETRY=2;
    private int attempt=0;
    @Override
    public boolean retry(ITestResult iTestResult) {
        if(attempt<MAX_RETRY){
            attempt++;
            return true;
        }
        return false;
    }
     */

    private static final Logger logger = LogManager.getLogger(RetryAnalyzer.class);
    private static final int MAX_RETRY = 2;   // later: read from ConfigReader
    private static final Map<String, AtomicInteger> ATTEMPTS = new ConcurrentHashMap<>();

    @Override
    public boolean retry(ITestResult result) {
        String key = buildKey(result);
        int used = ATTEMPTS.computeIfAbsent(key, k -> new AtomicInteger(0)).get();

        if (used < MAX_RETRY) {
            int attemptNumber = ATTEMPTS.get(key).incrementAndGet();
            logger.warn("Retrying {} (retry {} of {})", key, attemptNumber, MAX_RETRY);
            return true;
        }
        ATTEMPTS.remove(key);   // finished, free the entry
        return false;
    }

    private String buildKey(ITestResult result) {
        return result.getTestClass().getName()
                + "." + result.getMethod().getMethodName()
                + Arrays.toString(result.getParameters());
    }
}
