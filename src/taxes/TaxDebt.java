package taxes;

public class TaxDebt extends TaxSystem {

    @Override

    public int calcTaxFor(int debit, int credit) {

        return (int)(debit * 0.006);

        }

    }


