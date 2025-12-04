package decorateur;

import boissons.Boisson;

public class Chocolat  extends DecorateurBoissson{

    public Chocolat(Boisson boisson) {
        super(boisson);
    }

    @Override
    public double cout() {
        return boisson.cout() + 1.5 ;
    }

    @Override
    public String getDescription() {
        return  boisson.getDescription() + " au chocolat";
    }
}
