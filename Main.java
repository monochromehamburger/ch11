public class Main {
    public static void main(String[] args) {
        VendingMachine chips = new VendingMachine("Chips", 2, 150);
        VendingMachine juice = new VendingMachine("Juice", 5, 225);
        System.out.println(chips);
        System.out.println(VendingMachine.getTotalSold());
        chips.insert(100);
        System.out.println(chips.purchase());
        chips.insert(100);
        System.out.println(chips.getCredit());
        System.out.println(chips.purchase());
        System.out.println(chips);
        chips.insert(500);
        System.out.println(chips.purchase());
        System.out.println(chips.purchase());
        System.out.println(chips.isSoldOut());
        System.out.println(chips.insert(200));
        System.out.println(chips);
        juice.insert(200);
        System.out.println(juice.purchase());
        System.out.println(juice.cancel());
        System.out.println(juice);
        juice.insert(225);
        System.out.println(juice.purchase());
        System.out.println(VendingMachine.getTotalSold());

    }
}
