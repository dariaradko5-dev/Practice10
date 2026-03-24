package Task24;

import Task1.Event;

import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class DataTimeLab {
    public static Instant toInstant(Event event) {
        return event.getStart().atZone(event.getZone()).toInstant();
    }

    public static Instant toInstantEnd(Event event) {
        return event.end().atZone(event.getZone()).toInstant();
    }
    public static long minutesBetween(Event a, Event b) {
        Duration duration = Duration.between(toInstant(a), toInstant(b));
        return Math.abs(duration.toMinutes());
    }

    public static ZonedDateTime startInZone(Event event, String zone) {
        return event.getStart().atZone(event.getZone()).withZoneSameInstant(ZoneId.of(zone));
    }
}
