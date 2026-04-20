class Student {
    private int studentId;     // store student ID
    private String name;       // store student name
    private Gender gender;     // store gender
    private String className;  // store class name

    // constructor : used to initialize object when created
    public Student(int studentId, String name, Gender gender, String className) {
        this.studentId = studentId;
        this.name = name;
        this.gender = gender;
        this.className = className;
    }

    // getter methods → used to read data
    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public Gender getGender() {
        return gender;
    }

    public String getClassName() {
        return className;
    }

    // setter methods → used to update data with validation

    public void setStudentId(int studentId) {
        // check if studentId is greater than 0
        // prevents invalid ID (negative or zero)
        if (studentId > 0) {
            this.studentId = studentId;
        }
    }

    public void setName(String name) {
        // check if name is not null and not empty
        // prevents blank or invalid name
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public void setGender(Gender gender) {
        // check if gender is not null
        // prevents missing gender
        if (gender != null) {
            this.gender = gender;
        }
    }

    public void setClassName(String className) {
        // check if className is not null and not empty
        // prevents invalid class name
        if (className != null && !className.isEmpty()) {
            this.className = className;
        }
    }

    @Override
    public String toString() {
        return "Student [studentId= " + studentId + ", name= " + name + ", gender= " + gender + ", className= " + className + "]";
    }
}