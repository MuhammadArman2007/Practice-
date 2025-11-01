//1st use
class UseOfThis {
    int i;
    void setValue(int i){
        this.i=i; //NOT ONLY i
    }
    void show(){
        System.out.println(i);
    }
    //2nd use
    void display(){
        this.show(); //show(); also right
    }
    //3rd use
    UseOfThis(test t){ //test t class name
        this(10);
        System.out.println("non arg constructor");
    }
    UseOfThis(int a){
        System.out.println(a);
        System.out.println("parametrized constructor");
    }
    //4th use
    //this can be passed as an argument in method
    void m1(UseOfThis ut){
        System.out.println("im in m1 method");
    }
    void m2(){
        m1(this);
        System.out.println("im in m2 method");
    }
    //5th use class test me
    //6th use
    UseOfThis m4(){
        return this;
    }

    public static void main(String[] args) {
        UseOfThis u=new UseOfThis(2);
        u.setValue(10);
        u.show();
        u.display();
        u.m2();
        u.m4();
        test t= new test();
        t.m3();


    }
}
class test{
    void m3(){
        UseOfThis us=new UseOfThis(this);
    }
}
