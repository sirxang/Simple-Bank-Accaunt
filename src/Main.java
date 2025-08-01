//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SavingAccount savings=new SavingAccount("123321",500,10);
        System.out.println(savings.calculateInterest());

        CheckingAccount checking =new CheckingAccount("12321",600,400);
        System.out.println(checking.withdraw(800));

    }
}