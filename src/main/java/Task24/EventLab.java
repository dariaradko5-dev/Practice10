package Task24;

import Task1.Event;
import lombok.Value;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class EventLab {
    public static List<Event> pick(List<Event> events, Predicate<Event> rule){
        List<Event> result =new ArrayList<>();
            for (Event event: events){
                if (rule.test(event)){
                    result.add(event);
                }
            }
            return result;
    }
    public static List<String> labels(List<Event> events, Function<Event, String> form) {
        List<String> result = new ArrayList<>();
        for (Event event : events) {
            result.add(form.apply(event));
        }
        return result;
    }
    public static void notifyAll(List<Event> items, Consumer<Event> action) {
        for (Event item : items) {
            action.accept(item);
        }
    }
    public static Event create(Supplier<Event> factory) {
        return factory.get();
    }
    Predicate<Event> morning = event -> event.getStart().getHour() <12;
    Predicate<Event> evening = event -> event.getStart().getHour() >= 16;
    Predicate<Event> isLong = event -> event.getDurationMinutes() >= 120;
public static void findConflicts(List<Event> events  ){
    for (int i = 0; i < events.size(); i++) {
        for (int j = i + 1; j < events.size(); j++) {
            Event event1 = events.get(i);
            Event event2 = events.get(j);

            Instant start1 = DataTimeLab.toInstant(event1);
            Instant end1 = DataTimeLab.toInstantEnd(event1);
            Instant start2 = DataTimeLab.toInstant(event2);
            Instant end2 = DataTimeLab.toInstantEnd(event2);
            if (start1.isBefore(end2) && start2.isBefore(end1)) {
                System.out.println(event1.getTitle() + " перетинається з " + event2.getTitle());
            }
        }
    }
}
}
