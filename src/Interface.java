interface I1 {
    //(public abstract) already compiler declared
    void show();

    //(public static final) already compiler declared
    int a = 10;

    default void Display() {
        //DEFAULT CONCRETE METHOD
        System.out.println("Display");
    }

    //(public) already compiler declared
    static void run() {
        //STATIC CONCRETE METHOD
        System.out.println("run");
    }

    private void A() {
        //PRIVATE CONCRETE METHOD
        System.out.println("A");
    }
}

class Test implements I1 {
    /*public is important because child class inner
     method is greater than parent class method or parent
     concrete method*/
    public void show() {
        System.out.println("hello world");
    }


    public static void main(String[] args) {
        Test t = new Test();
        t.show();
        t.Display();
    }
}