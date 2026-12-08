package prj;

public class TestParcours {
    public static void main(String[] args) {
        //22
        Parcours p1 = new Parcours("foot", "Monastir", 120);
        Parcours p2 = new Parcours("padel", "Bizerte", 180);

        //23
        ParcoursGuide pg = new ParcoursGuide("padel", "Bizerte", 120, "Amine");

        //24
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(pg);

        //25
        p1.setDuree(150);

        //26
        System.out.println("Après modification :");
        System.out.println(p1);
    }
}