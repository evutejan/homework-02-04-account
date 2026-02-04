public class Main {
    public static void main(String[] args){
        Account personOne = new Account("0001", "Flip Flopas", 200);
        Account personTwo = new Account("0002", "Hekta Gonas", 10);
        Account personThree = new Account("0003", "Sama Gonas");

        System.out.println("First persons id: " + personOne.getId());
        System.out.println("Third persons name: " + personThree.getName());
        System.out.println("Second persons balance: " + personTwo.getBalance());

        System.out.println("First person wins 100 dollars! Now his balance is: " + personOne.credit(100));
        System.out.println("Now first person spends 67 dollars on hello kitty pancakes. His balance is now: " + personOne.debit(67));
        System.out.println("Lastly, first person spoils his wife sending her 75 dollars. His balance now is: " + personOne.tranferTo(75, personTwo));

        System.out.println(personOne.toString());
        System.out.println(personTwo.toString());
        System.out.println(personThree.toString());

    }
}
