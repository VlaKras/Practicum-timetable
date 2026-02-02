import java.util.*;

public class Timetable {
    private Map<DayOfWeek, TreeMap<TimeOfDay, ArrayList<TrainingSession>>> timetable = new HashMap<>();
    private HashMap<Coach, Integer> coachesCounter = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        //сохраняем занятие в расписании
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> trainingSessionMap = new TreeMap<>();
        ArrayList<TrainingSession> trainingSessionList = new ArrayList<>();
        //Проверяем расписание. Если оно пустое, добавляем первое занятие в расписание
        if (timetable.isEmpty()) {
            addTraningSessionToTimatable(trainingSession,trainingSessionList, trainingSessionMap, timetable);
            //Если в расписании уже есть какие-то занятия, проверяем есть ли занятия в этот день
        } else if (timetable.containsKey(trainingSession.getDayOfWeek())) {
            // В расписании уже есть занятия в этот день, получаем расписание за день
            trainingSessionMap = timetable.get(trainingSession.getDayOfWeek());
            // Проверяем есть ли в расписании занятие в конкретное время
            if (trainingSessionMap.containsKey(trainingSession.getTimeOfDay())) {
                // Добавляем в расписание еще одно занятие в это время.
                trainingSessionList = trainingSessionMap.get(trainingSession.getTimeOfDay());
                addTraningSessionToTimatable(trainingSession,trainingSessionList, trainingSessionMap, timetable);
            } else {
                //Других занятий в конкретное время нет
                addTraningSessionToTimatable(trainingSession, trainingSessionList, trainingSessionMap, timetable);
            }
        } else {
            // В расписании есть занятия, но в другие дни. Вносим новое занятие в расписание
            addTraningSessionToTimatable(trainingSession,trainingSessionList, trainingSessionMap, timetable);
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
        ArrayList<CounterOfTrainings> counterOfTrainingsList = new ArrayList<>();
        for (Coach coach: coachesCounter.keySet()) {
            CounterOfTrainings counterOfTrainings = new CounterOfTrainings(coach, coachesCounter.get(coach));
            counterOfTrainingsList.add(counterOfTrainings);
        }
        Collections.sort(counterOfTrainingsList);
        return counterOfTrainingsList;
    }
    //Создал отдельный метод под повторяющиеся инструкции
    public void addTraningSessionToTimatable(TrainingSession trainingSession, ArrayList<TrainingSession> list,
                                             TreeMap<TimeOfDay, ArrayList<TrainingSession>> map,
                                             Map<DayOfWeek, TreeMap<TimeOfDay, ArrayList<TrainingSession>>> hashMap) {
        list.add(trainingSession);
        map.put(trainingSession.getTimeOfDay(), list);
        hashMap.put(trainingSession.getDayOfWeek(), map);
        Coach currentCoach = trainingSession.getCoach();
        coachesCounter.put(currentCoach, coachesCounter.getOrDefault(currentCoach, 0) + 1);
    }
}
