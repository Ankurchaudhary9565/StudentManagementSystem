public class Student {
    private final int id;
    private String name;
    private int age;
    private String course;

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCourse() { return course; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setCourse(String course) { this.course = course; }

    /** Tab-separated form used in the data file. */
    public String toFileLine() {
        return id + "\t" + name + "\t" + age + "\t" + course;
    }

    public static Student fromFileLine(String line) {
        String[] p = line.split("\t");
        if (p.length != 4) throw new IllegalArgumentException("Bad record: " + line);
        return new Student(Integer.parseInt(p[0]), p[1], Integer.parseInt(p[2]), p[3]);
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age + " | Course: " + course;
    }
}
