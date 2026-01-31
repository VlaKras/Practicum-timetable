import java.util.*;

public class Timetable {
    private Map<DayOfWeek, TreeMap<TimeOfDay, ArrayList<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        //сохраняем занятие в расписании
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> trainingSessionMap = new TreeMap<>();
        ArrayList<TrainingSession> trainingSessionList = new ArrayList<>();
        //Проверяем расписание. Если оно пустое, добавляем первое занятие в расписание
        if (timetable.isEmpty()) {
            trainingSessionList.add(trainingSession);
            trainingSessionMap.put(trainingSession.getTimeOfDay(), trainingSessionList);
            timetable.put(trainingSession.getDayOfWeek(), trainingSessionMap);
            //Если в расписании уже есть какие-то занятия, проверяем есть ли занятия в этот день
        } else if (timetable.containsKey(trainingSession.getDayOfWeek())) {
            // В расписании уже есть занятия в этот день, получаем расписание за день
            trainingSessionMap = timetable.get(trainingSession.getDayOfWeek());
            // Проверяем есть ли в расписании занятие в конкретное время
            if (trainingSessionMap.containsKey(trainingSession.getTimeOfDay())) {
                // Добавляем в расписание еще одно занятие в это время.
                trainingSessionList = trainingSessionMap.get(trainingSession.getTimeOfDay());
                trainingSessionList.add(trainingSession);
                trainingSessionMap.put(trainingSession.getTimeOfDay(), trainingSessionList);
                timetable.put(trainingSession.getDayOfWeek(), trainingSessionMap);
            } else {
                //Других занятий в конкретное время нет
                trainingSessionList.add(trainingSession);
                trainingSessionMap.put(trainingSession.getTimeOfDay(),trainingSessionList);
                timetable.put(trainingSession.getDayOfWeek(), trainingSessionMap);
            }
        } else {
            // В расписании есть занятия, но в другие дни. Вносим новое занятие в расписание
            trainingSessionList.add(trainingSession);
            trainingSessionMap.put(trainingSession.getTimeOfDay(),trainingSessionList);
            timetable.put(trainingSession.getDayOfWeek(),trainingSessionMap);
        }
    }

    public TreeMap<TimeOfDay, ArrayList<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        return timetable.get(dayOfWeek);
    }

    public ArrayList<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        return timetable.get(dayOfWeek).get(timeOfDay);
    }

    public ArrayList<CounterOfTrainings> getCountByCoaches() {
        CounterOfTrainings counter;
        ArrayList<CounterOfTrainings> couchList = new ArrayList<>();
        int count = 1;
        for (Map.Entry<DayOfWeek, TreeMap<TimeOfDay, ArrayList<TrainingSession>>> entry : timetable.entrySet()){
            for (Map.Entry<TimeOfDay, ArrayList<TrainingSession>> session : entry.getValue().entrySet()) {
                for (TrainingSession trainingSession : session.getValue()) {
                    counter = new CounterOfTrainings(trainingSession.getCoach(), count);
                    if (couchList.isEmpty()) {
                        couchList.add(counter);
                    } else if (couchList.contains(counter)) {
                        count = couchList.get(couchList.indexOf(counter)).getTraningCount();
                        int index = couchList.indexOf(counter);
                        counter.setTraningCount(count + 1);
                        couchList.set(index, counter);
                    } else {
                        counter.setTraningCount(1);
                        couchList.add(counter);
                    }
                }
            }
        }
        Collections.sort(couchList);
        return couchList;
    }
}
