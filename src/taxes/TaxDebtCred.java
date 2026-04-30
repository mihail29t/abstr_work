package taxes;

public class TaxDebtCred extends TaxSystem{
    @Override

    public int calcTaxFor(int debit, int credit) {

        if ((debit - credit) > 0){
            return (int)((debit  - credit) * 0.15);
        }else {
            return 0;
        }
    }
}
