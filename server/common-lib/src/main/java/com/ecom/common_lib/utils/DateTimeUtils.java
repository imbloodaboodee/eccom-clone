package com.ecom.common_lib.utils;

import java.time.*;
import java.time.format.DateTimeFormatter;

public final class DateTimeUtils {

    private static final ZoneId UTC = ZoneId.of("UTC");

    private DateTimeUtils() {}

    public static Instant now() {
        return Instant.now();
    }

    public static ZonedDateTime nowUtc() {
        return ZonedDateTime.now(UTC);
    }

    // Format & Parse ISO
    public static String formatIso(Instant instant) {
        return DateTimeFormatter.ISO_INSTANT.format(instant);
    }

    public static Instant parseIso(String text) {
        return Instant.parse(text);
    }

    // Convert timezone
    public static ZonedDateTime toUserTime(Instant instant, String zoneId) {
        return instant.atZone(UTC).withZoneSameInstant(ZoneId.of(zoneId));
    }
}
