public class UsesOFSuper {
    int a=30;
    void m1(){
        System.out.println("im in class UseOfSuper");
    }
    UsesOFSuper(){
        System.out.println("im constructor");
    }
}
class B extends UsesOFSuper{
    int a=20;
    void m2(){
       //by default super(); keyword is used
        System.out.println("im in class B");
    }
    void show(int a){
        //2nd use
        m2(); //or this.m2();
        super.m1();
        //1st use
        System.out.println(a); //current variable
        System.out.println(this.a);//current class instance variable
        System.out.println(super.a);//parent class instance variable
    }

    public static void main(String[] args) {
        B b=new B();
        b.show(10);
    }
}
