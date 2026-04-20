class Subject {
    private String subjectCode;
    private String subjectName;
    private String teacherName;

    // constructor
    public Subject(String subjectCode, String subjectName, String teacherName) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.teacherName = teacherName;
    }

    // getter methods
    public String getSubjectCode() {
        return subjectCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public String getTeacherName() {
        return teacherName;
    }

    // setter methods with validation
    public void setSubjectCode(String subjectCode) {
        if (subjectCode != null && !subjectCode.isEmpty()) {
            this.subjectCode = subjectCode;
        }
    }

    public void setSubjectName(String subjectName) {
        if (subjectName != null && !subjectName.isEmpty()) {
            this.subjectName = subjectName;
        }
    }

    public void setTeacherName(String teacherName) {
        if (teacherName != null && !teacherName.isEmpty()) {
            this.teacherName = teacherName;
        }
    }

    @Override
    public String toString() {
        return "Subject [subjectCode= " + subjectCode +
                ", subjectName= " + subjectName +
                ", teacherName= " + teacherName + "]";
    }
}