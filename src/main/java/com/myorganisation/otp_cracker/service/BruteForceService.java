package com.myorganisation.otp_cracker.service;

import com.myorganisation.otp_cracker.dto.CrackResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class BruteForceService {

    @Autowired
    private ExecutorService executor;

    @Autowired
    private BCryptPasswordEncoder encoder;

    public CrackResponseDto crackOtp(String hash, int digits) throws InterruptedException {
        System.out.println("Inside crackOtp");
        System.out.println("hash: " + hash);
        System.out.println("digits: " + digits);

        int max = (int) Math.pow(10, digits);
        int cores = Runtime.getRuntime().availableProcessors();

        AtomicBoolean found = new AtomicBoolean(false);
        AtomicReference<String> result = new AtomicReference<>(null);

        int chunkSize = max / cores;

        long startTime = System.currentTimeMillis();

        List<Callable<Void>> tasks = new ArrayList<>();

        for (int t = 0; t < cores; t++) {

            int start = t * chunkSize;
            int end = (t == cores - 1) ? max : start + chunkSize;

            tasks.add(() -> {
                for (int i = start; i < end && !found.get(); i++) {

                    String guess = String.format("%0" + digits + "d", i);

                    if (encoder.matches(guess, hash)) {
                        found.set(true);
                        result.set(guess);
                        break;
                    }
                }
                return null;
            });
        }

        executor.invokeAll(tasks);

        long endTime = System.currentTimeMillis();

        return new CrackResponseDto(
                result.get(),
                endTime - startTime,
                found.get()
        );
    }
}
