public class Encapsulation {
    private int emp_id;
    public void SetEmp_id(int  eid){
        emp_id=eid;
    }
    public int getEmp_id(){
        return emp_id;
    }

    public static void main(String[] args) {
        Encapsulation e= new Encapsulation();
        e.SetEmp_id(10);
        System.out.println(e.getEmp_id());
    }
}
