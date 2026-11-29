public class Patient {
    private String id;
    private String name;
    private int age;
    private int priority; // 1 = Urgent, 2 = Medium, 3 = Routine

    public Patient(String id, String name, int age, int priority) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.priority = priority;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public int getPriority() { return priority; }

    @Override
    public String toString() {
        String priorityStr = (priority == 1) ? "Urgent" : (priority == 2) ? "Medium" : "Routine";
        return String.format("ID: %s | Name: %s | Age: %d | Priority: %s", id, name, age, priorityStr);
    }
}