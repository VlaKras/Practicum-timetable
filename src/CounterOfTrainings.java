public class CounterOfTrainings implements Comparable<CounterOfTrainings> {
    private Coach coach;
    private Integer traningCount;

    public CounterOfTrainings(Coach coach, Integer traningCount) {
        this.coach = coach;
        this.traningCount = traningCount;
    }

    public void setTraningCount(Integer traningCount) {
        this.traningCount = traningCount;
    }

    public Coach getCoach() {
        return coach;
    }

    public Integer getTraningCount() {
        return traningCount;
    }

    @Override
    public int compareTo(CounterOfTrainings c) {
        return c.traningCount - this.traningCount;
    }
    @Override
    public int hashCode() {
        int result = coach.hashCode();
        result = result + Integer.hashCode(traningCount);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CounterOfTrainings count = (CounterOfTrainings) o;
        return   coach.equals(count.coach);
    }

    @Override
    public String toString() {
        return "Тренер:" + coach + " количество занятий:" + traningCount;
    }
}
