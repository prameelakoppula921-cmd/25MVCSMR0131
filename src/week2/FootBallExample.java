package week2;

class FootBall{
    FootBall(){
        System.out.println("consturtor is called");
    }
    int players;

    void kick(){
        System.out.println("playing");
    }
}

public class FootBallExample{
    public static void main(String[] args) {
        FootBall obj=new FootBall();
        obj.kick();
    }
}