package co.mlbb.dragon;

public class PrototypePatterndemo {
    public static void main(String[] args){
        Minion minion1 = new Minion(1, "red" , 100 , 100.0  ,"Magic user", 100.0, "Arrow ");

        Minion minion2 = (Minion) minion1.clone();
        minion2.setcolor("blue");
        minion2.setId(2);
        System.out.println("Minion1 : " + minion1);
        System.out.println("Minion2: " + minion2);

    }

}
