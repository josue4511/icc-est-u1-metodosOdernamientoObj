package models;


public class Person {
    private String name;
    private int age;
    private int[] grades;

    public Person(String name, int age, int[] grades) {
        this.name = name;
        this.age = age;
        this.grades = grades;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int[] getGrades() {
        return grades;
    }

   
    public double getAverage() {
        if (grades == null || grades.length == 0) return 0;

        int suma = 0;
        for (int nota : grades) {
            suma += nota;
        }
        return (double) suma / grades.length;
    }

    @Override
    public String toString() {
        return "Person " + name + ", " + age + " promedio = " + getAverage();
    }
}