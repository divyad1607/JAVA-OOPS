interface Animal {
    void sound();
}
class cat implements Animal{
    public void sound(){
        System.out.println("cat meows");
    }
}
public interface Interface {
    public static void main(String[] args){
        Animal a = new cat();
        a.sound();
    }
}
