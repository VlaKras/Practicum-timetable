public class Coach {
    //фамилия
    private String surname;
    //имя
    private String name;
    //отчество
    private String middleName;

    public Coach(String surname, String name, String middleName) {
        this.surname = surname;
        this.name = name;
        this.middleName = middleName;
    }

    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    public String getMiddleName() {
        return middleName;
    }

    @Override
    public String toString() {
        return  surname + " " + name + " " + middleName;
    }

    @Override
    public int hashCode() {
        int result = surname.hashCode();
        result = result + name.hashCode();
        result = result + middleName.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coach coach = (Coach) o;
        return surname.equals(coach.surname) && name.equals(coach.name) && middleName.equals(coach.middleName);
    }
}
