import java.time.*;
import java.util.*;

public class DateTime {
    public static void main(String[] args) {
        // --- Legacy Date to Modern LocalDateTime ---
        Date legacyDate = new Date();
        Instant instant = legacyDate.toInstant();

        // Apply your system's default time zone (or a specific one like ZoneId.of("Africa/Lagos"))
        ZoneId zone = ZoneId.systemDefault();
        LocalDateTime modernDateTime = instant.atZone(zone).toLocalDateTime();

        System.out.println("Modern DateTime: " + modernDateTime);

        // Modern LocalDateTime back to Legacy Date ---
        LocalDateTime updatedTime = modernDateTime.plusDays(0);
        Instant updatedInstant = updatedTime.atZone(zone).toInstant();
        Date updatedLegacyDate = Date.from(updatedInstant);

        System.out.println("Updated Legacy Date: " + updatedLegacyDate);
    }
}
