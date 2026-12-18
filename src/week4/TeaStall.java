package week4;
class branch1{
    String name;
    int pricepercup;
    int cupssold;
    int employee;

    public branch1(String name, int pricepercup, int cupsold, int employee) {
        this.name = name;
        this.pricepercup = pricepercup;
        this.cupssold = cupsold;
        this.employee = employee;
    }
}

public class TeaStall {
    public static void main(String[] args) {
        branch1 obj = new branch1("lingampally",101,50,1);
        System.out.println(obj.name);
        System.out.println(obj.pricepercup);
        System.out.println(obj.cupssold);
        System.out.println(obj.employee);
    }
}


//        String branchname = "begumpet";
//        int pricepercup = 10;
//        int cupssold = 20;
//        int employee = 2;
//
//        System.out.println(branchname);
//        System.out.println(pricepercup);
//        System.out.println(cupssold);
//        System.out.println(employee);
//
//        String branchname2 = "lingampally";
//        int pricepercup2 = 15;
//        int cupssold2 = 40;
//        int employee2 = 5;
//
//        System.out.println("branchname:" +branchname2);
//        System.out.println("pricepercup:" +pricepercup2);
//        System.out.println("cupssold:" +cupssold2);
//        System.out.println("employee:" +employee2);
//
//
//        String branchname3 = "jublieehills";
//        int pricepercup3 = 20;
//        int cupssold3 = 100;
//        int employee3 = 10;
//
//        System.out.println("branchname:" +branchname3);
//        System.out.println("pricepercup:" +pricepercup3);
//        System.out.println("cupssold:" +cupssold3);
//        System.out.println("employee:" + employee3);