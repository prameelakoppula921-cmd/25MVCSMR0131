package week4;

class KranthiDad {
    int height() {
        return 500;
    }
}


class Kranthi extends KranthiDad {
    int height() {
        return 500;
    }
}


public class InheritanceEx {
    static void main() {

        Kranthi obj = new Kranthi();
        System.out.println(obj.height());
    }
}
/*
Inheritance
accquring properties and methods from 1 class to another class

total 5

single
Multi Level
Hierachial

java does'nt support multiple and hybrid
 */
