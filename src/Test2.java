class Parent{

    public void karun() {
        System.out.println("hello world ");
    }}

class Child extends Parent {
    @override
    public void karun() {
        System.out.println("hello world1");
    }}
public class Test2 {
    public static void main(String[] args) {
        Parent k2 = new Parent();
        Child k3 = new Child();
        Parent k4 = new Child();
        k4.karun();
        k2.karun();
        k3.karun();///karun
    }
}
