class Parent{
    void showMessage(){
        System.out.println("HELLLO FOR DADEE");
    }
}

class Child extends Parent{
    void greet(){
        System.out.println("Hello from anak");
    }
}

public class inheritance {
    public static void main(String[] args) {
        
        Child c = new Child();

        c.showMessage();
        c.greet();
    }
}
