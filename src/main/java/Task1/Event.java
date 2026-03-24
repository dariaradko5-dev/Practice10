package Task1;
import lombok.Value;
import java.time.LocalDateTime;
import java.time.ZoneId;
@Value

public class Event {
    //Створіть клас Event з полями: title, start, durationMinutes, zone, track
    String title;
    LocalDateTime start;
    long durationMinutes;
    ZoneId zone;
    String track;
public LocalDateTime end(){
    return start.plusMinutes(durationMinutes);
}
public String lable(){
    return title+" "+track;
}
public ZoneId getZone() {
    return zone;
}
}
