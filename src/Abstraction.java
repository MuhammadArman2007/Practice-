abstract class Abstraction {
    int NoOfTyres=4;
    abstract void start();
    void driving(){
        System.out.println("driving with handle");
    }
}
class car extends Abstraction{
    @Override
    void start() {
        System.out.println("starts with key");
    }
}
class Scooter extends Abstraction{
    @Override /*same method name
               different class name
               same no. of arg,seq,type*/
    void start() {
        System.out.println("starts with kick");
    }

    public static void main(String[] args) {
        car a=new car();
        a.start();
        Scooter s=new Scooter();
        s.start();
        s.driving();
    }
}