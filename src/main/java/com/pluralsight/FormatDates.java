package com.pluralsight;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FormatDates {
    public static void main(String[] args) {

        LocalDateTime today = LocalDateTime.now();

        DateTimeFormatter gmt =
                DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String formattedDate = today.format(gmt);
        System.out.println("Today is: " + formattedDate);



    }
}
