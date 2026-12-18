package week4;

class Student {
    int sid;
    String Sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid > 0) {
            this.sid = sid;
        }
    }

    public String getSname() {
        return Sname;
    }

    public void setSname(String sname) {
        Sname = sname;
    }
}

public class EncapsulationEx {
    static void main() {


        Student obj = new Student();
        obj.sid = -101;
        obj.Sname = "Sai kumar";

        System.out.println(obj.sid);
        System.out.println(obj.Sname);
        }

    }



/*
Encapsulation

Binding data and methods together in an single entity(to protect data through methods)

keep variable private, access variable through methods(public)
 */
