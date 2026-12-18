package week5;

class KranthiDad {

    void laddu() {
        System.out.println("Kranthi Won");
    }
}

class Kranthi extends KranthiDad{
    void laddu() {
        System.out.println("Kranthi Won");
    }
    void jumka() {
        System.out.println("lakme jumka");
    }

}
public class RunTimePolymorphismEx {
    static void main() {
//          FrootiDad obj1 = new FrootiDad();
//          Frooti obj2 = new Frooti();
        KranthiDad obj = new Kranthi();
        obj.laddu();
        Kranthi obj3 = new Kranthi();
        obj3.jumka();
    }
}
/*
FrootiDad obj = new Frooti();
reference        actual object

 */