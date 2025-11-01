public class Constructor1 {
    String student;
    int roll;

    Constructor1(String s, int r) {
        student = s;
        roll = r;
    }

    public static void main(String[] args) {
        Constructor1 f = new Constructor1("arman how are you", 33);
        System.out.println(f.student + f.roll);

    }
}