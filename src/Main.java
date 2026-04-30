import taxes.TaxSystem;
import taxes.TaxDebt;
import taxes.TaxDebtCred;

public class Main {
    public static void main(String[] args) {
        // Создаём компанию с системой УСН Доходы
        Company company = new Company("тест", new TaxDebt());

        // Проводим операции
        company.shiftMoney(1000);   // доход 1000
        company.shiftMoney(-200);   // расход 200
        company.payTaxes();          // налог 6% от 1000 = 60 руб.

        //проверка зануления
        System.out.println(company.debit + " " + company.credit);

        // Меняем систему на УСН Доходы минус расходы
        company.setTaxSystem(new TaxDebtCred());

        company.shiftMoney(3000);
        company.shiftMoney(-500);
        company.payTaxes();

        //проверка зануления
        System.out.println(company.debit + " " + company.credit);

        // Проверка отрицательного налога (не бывает)
        company.setTaxSystem(new TaxDebtCred());
        company.shiftMoney(1000);
        company.shiftMoney(-2000);
        company.payTaxes();

        //проверка зануления
        System.out.println(company.debit + " " + company.credit);
    }
}

