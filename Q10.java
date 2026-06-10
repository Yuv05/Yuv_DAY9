interface Exam {
    void evaluate();
}

class MCQExam implements Exam {
    public void evaluate() {
        System.out.println("Evaluating MCQ Exam");
    }
}

class CodingExam implements Exam {
    public void evaluate() {
        System.out.println("Evaluating Coding Exam");
    }
}

class VivaExam implements Exam {
    public void evaluate() {
        System.out.println("Evaluating Viva Exam");
    }
}

public class Q10{
    public static void main(String[] args) {
        Exam e = new CodingExam();
        e.evaluate();
    }
}