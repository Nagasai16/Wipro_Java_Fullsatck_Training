package Java_Fundamentals;
abstract class Generalbank {
    abstract void getSavingsInterestRate();
    abstract void getFixedDepositInterestRate();
}
class ICICIBank extends Generalbank {
    void getSavingsInterestRate() {
        System.out.println("ICICI Bank Savings Interest Rate: 4%");
    }
    void getFixedDepositInterestRate() {
        System.out.println("ICICI Bank Fixed Deposit Interest Rate: 8.5%");
    }
}
class KotakMBank extends Generalbank {
    void getSavingsInterestRate() {
        System.out.println("Kotak Mahindra Bank Savings Interest Rate: 6%");
    }
    void getFixedDepositInterestRate() {
        System.out.println("Kotak Mahindra Bank Fixed Deposit Interest Rate: 9%");
    }    
    public static void main(String[] args) {

        ICICIBank a = new ICICIBank();
        a.getSavingsInterestRate();
        a.getFixedDepositInterestRate();

        KotakMBank b = new KotakMBank();
        b.getSavingsInterestRate();
        b.getFixedDepositInterestRate();

        Generalbank c = new ICICIBank();
        c.getSavingsInterestRate();
        c.getFixedDepositInterestRate();
        
        Generalbank d = new KotakMBank();
        d.getSavingsInterestRate();
        d.getFixedDepositInterestRate();
    }
}