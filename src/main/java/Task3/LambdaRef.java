package Task3;

import Task1.Event;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
public class LambdaRef {

        // анонімний
        public static void sortAnonymous(List<Event> events) {
            Collections.sort(events, new Comparator<Event>() {
                @Override
                public int compare(Event e1, Event e2) {
                    return e1.getStart().compareTo(e2.getStart());
                }
            });
        }

        // лямбда
        public static void sortLambda(List<Event> events) {
            events.sort((e1, e2) -> e1.getStart().compareTo(e2.getStart()));
        }

        // method reference
        public static void sortMethodRef(List<Event> events) {
            events.sort(Comparator.comparing(Event::getStart));
        }
    }

