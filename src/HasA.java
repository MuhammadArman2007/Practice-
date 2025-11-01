class Address {
    String state;
    String city;

    Address(String s, String d) {
        state = s;
        city = d;
    }

    void Display() {
        System.out.println(state + city);
    }
}

class std {
    String name;
    int roll;
    Address a = new Address("haryana", "mumbai");
//HAS A RELATIONSHIP
    std(String h, int e) {
        name = h;
        roll = e;
    }

    void Student() {
        System.out.println(name);
        System.out.println(roll);
        a.Display();


    }
}

public class HasA {
    public static void main(String[] args) {
        std s = new std("amit", 33);
        s.Student();

    }
}
