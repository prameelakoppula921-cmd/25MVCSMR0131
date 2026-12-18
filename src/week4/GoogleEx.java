package week4;

class GoogleAccount {
    int id;
    String pwd;

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public int getId() {
        return id;
    }

    public GoogleAccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }
}

public class GoogleEx {
    static void main() {
        GoogleAccount obj = new GoogleAccount(104, "ammu");

        System.out.println(obj.getId());



    }
}
