import boissons.Boisson;
import boissons.Espresso;
import decorateur.Caramel;
import decorateur.Chocolat;
import decorateur.Noisette;

public class test {

    public static void main(String[] args) {
        Boisson boisson;

        boisson = new Espresso();

        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());

        System.out.println("****************");
        boisson = new Caramel(boisson);
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());

        System.out.println("****************");
        boisson = new Noisette(boisson);
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());

        System.out.println("****************");
        boisson = new Chocolat(boisson);
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());

        System.out.println("****************");
        boisson = new Noisette(boisson);
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());



    }
}
