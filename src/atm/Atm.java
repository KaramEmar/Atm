
package atm;


public class Atm {

    public static void main(String[] args) {
Account A1=new Account();
       A1.CheckBalane();
Account A2=new Account();
Account A3=new Account();
A1.insert(4451238, 10000, "mohammed");
 System.out.println(A1.toString());
A1.Deposit(12000);
A1.whitdraw(2000);
A1.CheckBalane();
A1.toString();
        A2.insert(42547, 4242, "Hannen");
        System.out.println(A2.toString());
A2.Deposit(2432);
A2.whitdraw(200023);
A2.CheckBalane();
A2.toString();
        








    }
    
}
