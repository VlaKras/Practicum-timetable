import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class TimetableTest {
    @Test
    @DisplayName("Возвращение тренировки за день по расписанию")
    public void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник вернулось одно занятие
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        //Проверить, что за вторник не вернулось занятий
        Assertions.assertNull(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY));
    }

    @Test
    @DisplayName("Возвращение нескольких тренировок за день по расписанию")
    public void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        TimeOfDay firstSession = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY).firstKey();
        Assertions.assertEquals(new TimeOfDay(13,0), firstSession);
        TimeOfDay lastSession = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY).lastKey();
        Assertions.assertEquals(new TimeOfDay(20,0), lastSession);
        // Проверить, что за вторник не вернулось занятий
        Assertions.assertNull(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY));
    }

    @Test
    @DisplayName("Возвращение занятия из расписания по дню недели и времени")
    public void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        Assertions.assertEquals(1,timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY,
                singleTrainingSession.getTimeOfDay()).size());
        //Проверить, что за понедельник в 14:00 не вернулось занятий
        Assertions.assertNull(timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY,
                new TimeOfDay(14, 0)));
    }

    @Test
    @DisplayName("Возвращение расписание тренера")
    public void testGetCountByCoach(){
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession firstTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession secondTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(firstTrainingSession);
        timetable.addNewTrainingSession(secondTrainingSession);


        //Проверим, что список содержит только одну запись
        Assertions.assertEquals(1, timetable.getCountByCoaches().size());
        //Проверим, что в расписании занятия только у Васильева Николая Сергеевича
        Assertions.assertEquals(coach,timetable.getCountByCoaches().get(0).getCoach());
        //Проверим, что у Васильева Николая Сергеевича было 2 занятия на это неделе
        Assertions.assertEquals(2, timetable.getCountByCoaches().get(0).getTraningCount());

    }

    @Test
    @DisplayName("Возвращение расписания нескольких тренеров")
    public void testGetCountByCoaches() {
        Timetable timetable = new Timetable();

        Group group1 = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach1 = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession firstTrainingSession = new TrainingSession(group1, coach1,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession secondTrainingSession = new TrainingSession(group1, coach1,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        Group group2 = new Group("Гимнастика для взрослых", Age.ADULT, 90);
        Coach coach2 = new Coach("Сергеев", "Олег", "Генадьевич");
        TrainingSession thirdTrainingSession = new TrainingSession(group2, coach2,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(thirdTrainingSession);
        timetable.addNewTrainingSession(firstTrainingSession);
        timetable.addNewTrainingSession(secondTrainingSession);


        //Проверим, что список содержит две записи
        Assertions.assertEquals(2, timetable.getCountByCoaches().size());
        //Проверим, что первый в сортированном списке будет coach1, потому что у него больше занятий
        Assertions.assertEquals(coach1, timetable.getCountByCoaches().get(0).getCoach());
        //Проверим, что второй в сортированном списке будет coach2
        Assertions.assertEquals(coach2,timetable.getCountByCoaches().get(1).getCoach());
    }

    @Test
    @DisplayName("Возвращение списка тренеров и записанных тренировок, сортированный по убыванию")
    public void testGetCountByCoachesCounter() {
        Timetable timetable = new Timetable();

        Group group1 = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach1 = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession firstTrainingSession = new TrainingSession(group1, coach1,
                DayOfWeek.MONDAY, new TimeOfDay(10, 0));
        TrainingSession secondTrainingSession = new TrainingSession(group1, coach1,
                DayOfWeek.WEDNESDAY, new TimeOfDay(13, 0));
        TrainingSession thirdTrainingSession = new TrainingSession(group1, coach1,
                DayOfWeek.FRIDAY, new TimeOfDay(15, 0));
        Group group2 = new Group("Гимнастика для взрослых", Age.ADULT, 90);
        Coach coach2 = new Coach("Сергеев", "Олег", "Генадьевич");
        TrainingSession fourthTrainingSession = new TrainingSession(group2, coach2,
                DayOfWeek.TUESDAY, new TimeOfDay(18, 0));
        TrainingSession fifthTrainingSession = new TrainingSession(group2, coach2,
                DayOfWeek.THURSDAY, new TimeOfDay(18, 0));
        Group group3 = new Group("Растяжка для взрослых", Age.ADULT, 90);
        Coach coach3 = new Coach("Иванов", "Семён", "Григорьевич");
        TrainingSession sixthTrainingSession = new TrainingSession(group3, coach3,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(firstTrainingSession);
        timetable.addNewTrainingSession(sixthTrainingSession);
        timetable.addNewTrainingSession(secondTrainingSession);
        timetable.addNewTrainingSession(fourthTrainingSession);
        timetable.addNewTrainingSession(thirdTrainingSession);
        timetable.addNewTrainingSession(fifthTrainingSession);


        //Проверим, что список содержит три записи
        Assertions.assertEquals(3, timetable.getCountByCoaches().size());
        //Проверим, что количество занятий в первом объекте списка будет 3
        Assertions.assertEquals(3, timetable.getCountByCoaches().get(0).getTraningCount());
        //Проверим, что количество занятий во втором объекте списка будет 2
        Assertions.assertEquals(2, timetable.getCountByCoaches().get(1).getTraningCount());
        //Проверим, что количество занятий в третьем объекте списка будет 1
        Assertions.assertEquals(1, timetable.getCountByCoaches().get(2).getTraningCount());
    }
}
