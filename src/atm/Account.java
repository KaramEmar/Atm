
package atm;

public class Account {
        private int Accountnum;
        private String name;
        private float Ammount;
        
  
        public void insert(int Accountnum,float Amt,String name){
        this.Accountnum=Accountnum;
       this.name=name;
        this.Ammount=Amt;}
        public void Deposit(float Amt){
        this.Ammount=this.Ammount+Amt;
            System.out.println("Deposited  "+Amt);
        }
          public void whitdraw(float Amt){
     
            if(Ammount<Amt){System.out.println("No enough money  ");}
            else{this.Ammount=this.Ammount-Amt;
            
                System.out.println("whitdraw "+Amt );
            }}
        public void CheckBalane(){
            System.out.println("The balance is ="+this.Ammount );
        
        }
 
    public String toString() {
        return "Account{" + "Accountnum=" + Accountnum + ", name=" + name + ", Ammount=" + Ammount + '}';
    }
        
        
}
