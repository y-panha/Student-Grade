class Grade {
    private Student student;        // store student object
    private Subject subjectCode;    // store subject object
    private Exam examName;          // store exam object
    private double score;           // store score
    private String gradeLetter;     // store grade letter

    // constructor : used to initialize object when created
    public Grade(Student student, Subject subjectCode, Exam examName, double score, String gradeLetter) {
        this.student = student;
        this.subjectCode = subjectCode;
        this.examName = examName;
        this.score = score;
        this.gradeLetter = gradeLetter;
    }

    // getter methods : used to read data
    public Student getStudent() {
        return student;
    }

    public Subject getSubjectCode() {
        return subjectCode;
    }

    public Exam getExamName() {
        return examName;
    }

    public double getScore() {
        return score;
    }

    public String getGradeLetter() {
        return gradeLetter;
    }

    // setter methods : used to update data with validation

    public void setStudent(Student student) {
        // check if student is not null
        // prevents missing student data
        if (student != null) {
            this.student = student;
        }
    }

    public void setSubjectCode(Subject subjectCode) {
        // check if subject is not null
        // prevents missing subject data
        if (subjectCode != null) {
            this.subjectCode = subjectCode;
        }
    }

    public void setExamName(Exam examName) {
        // check if exam is not null
        // prevents missing exam data
        if (examName != null) {
            this.examName = examName;
        }
    }

    public void setScore(double score) {
        // check if score is >= 0
        // prevents negative score
        if (score >= 0) {
            this.score = score;
        }
    }

    public void setGradeLetter(String gradeLetter) {
        // check if gradeLetter is not null and not empty
        // prevents invalid or blank grade
        if (gradeLetter != null && !gradeLetter.isEmpty()) {
            this.gradeLetter = gradeLetter;
        }
    }

    @Override
    public String toString() {
        return "Grade [student= " + student + ", subjectCode= " + subjectCode + ", examName= " + examName + ", score= "
                + score + ", gradeLetter=" + gradeLetter + "]";
    }

}