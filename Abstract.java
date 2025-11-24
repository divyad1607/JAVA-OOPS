abstract class Vehcile {
    abstract void start();
}

class car extends Vehcile{
    void start(){
        System.out.println("Car starts with key");
    }
}

public class Abstract {
    public static void main(String [] args){
        Vehcile v = new car();
        v.start();
    }
}
