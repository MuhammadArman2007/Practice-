class printer {
    void Office(String h) {
        System.out.println("printing document " + h);
    }
}

class OfficeWork {
    void Work() {
        printer p = new printer();
        p.Office("java book");
        System.out.println("printing completed");
    }
}

public class UsesA {
    public static void main(String[] args) {
        OfficeWork o = new OfficeWork();
        o.Work();
    }
}