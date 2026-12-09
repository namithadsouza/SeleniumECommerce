package org.ecommerce.utilities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeUtility {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private DateTimeUtility() {}

    public static String getCurrentTimeStamp() {
        return LocalDateTime.now().format(FORMATTER);
    }
}
