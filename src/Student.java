/**
 * Represents a student.
 */
public final class Student implements HasId {

    /**
     * id number of this Student instance
     */
    private final int id;
    /**
     * full name of this Student instance
     */
    private final String name;

    /**
     * construct a new student with id and name
     *
     * @param id - id of the student
     * @param name - full name of the student
     */
    public Student(int id, String name){
        this.id = id;
        this.name = name;
    }


    /**
     * Gets the name of the student
     *
     * @return full name of the student
     */
    public String name(){
        return name;
    }

    @Override
    public int id() {
        return id;
    }
}
