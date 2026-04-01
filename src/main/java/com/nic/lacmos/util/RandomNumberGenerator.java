package com.nic.lacmos.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class RandomNumberGenerator {

	public static String randomNumber() {
		
		// Get current date
        LocalDate today = LocalDate.now();

        // Format date as DDMMYY
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMyy");
        String datePart = today.format(formatter);

        // Generate random 6 digit number
        Random random = new Random();
        int randomNumber = 100000 + random.nextInt(900000);

        // Combine
        String finalNumber = datePart + randomNumber;

        System.out.println(finalNumber);
        
        return finalNumber;
	}
}
