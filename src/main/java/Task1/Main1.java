package Task1;
import Task24.EventLab;
import Task3.LambdaRef;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

public class Main1 {
    public static void main(String[] args) {
        List<Event> events = List.of(
                new Event("Дзідзьо ", LocalDateTime.of(2026, 3, 17, 18, 0), 90, ZoneId.of("Europe/Kyiv"), "uryeuryt"),
                new Event("Тіна Кароль", LocalDateTime.of(2015, 1, 24, 11, 0), 120, ZoneId.of("Europe/Kyiv"), "rerge"),
                new Event("Scorpions", LocalDateTime.of(2026, 3, 14, 15, 0),200 ,ZoneId.of("Europe/Kyiv"), "rgegeth")
        );
        events.forEach(e -> System.out.println(e.lable() +" "+e.getStart()+" "+e.getZone()));

    }
    }
