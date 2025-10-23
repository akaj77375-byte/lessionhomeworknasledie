//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
Proggrammer proggrammer=new Proggrammer("PROGRAMIST","AIDANA","Google");
Danser danser=new Danser("TANSOR","ALENA","HANTRIX");
Singer singer=new Singer("PEVETS","ALIHAN","SAJA BOIS");
        System.out.println(proggrammer);
        System.out.println(danser);
        System.out.println(singer);
        System.out.println(" VSY INFORMATCIA O LUDAH: ");
        System.out.println(proggrammer.name+": "+proggrammer.learn(" KAK PROGRAMIROVAT")+","+proggrammer.walk("" +
                " NA KURSE PO PROGRAMIROVANIYU")+","+proggrammer.eat(" cendvich")+","+proggrammer.coding(" java"));
        System.out.println(danser.name+": "+danser.learn(" KAK TANSEVATE")+","+danser.walk("NA TANSI")+","+danser.eat("" +
                " PISSU")+","+danser.dancing(" Breik dans"));
        System.out.println(singer.name+": "+singer.learn("KAK PET ")+","+singer.walk("NA KURSI PO PEHIYU ")+","+singer.eat("" +
                " SHOURMA")+","+singer.singing(" I LOVE YOU FATIMA")+","+singer.PlayGitar(" I WANT TO BE WITH YOU UNTIL THE END OF THE FATHME "));








    }
}