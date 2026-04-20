class Exam {
    private String examName;   // exam name
    private String examDate;   // exam date


    public Exam(String examName, String examDate) {
        this.examName = examName;
        this.examDate = examDate;
    }

    // getter methods
    public String getExamName() {
        return examName;
    }

    public String getExamDate() {
        return examDate;
    }

    // setter methods with validation
    public void setExamName(String examName) {
        if (examName != null && !examName.isEmpty()) {
            this.examName = examName;
        }
    }

    public void setExamDate(String examDate) {
        if (examDate != null && !examDate.isEmpty()) {
            this.examDate = examDate;
        }
    }

    @Override
    public String toString() {
        return "Exam [examName= " + examName + ", examDate= " + examDate + "]";
    }
}