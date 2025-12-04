package decorateur;

import boissons.Boisson;

public class Caramel extends DecorateurBoissson{

    public Caramel(Boisson boisson) {
        super(boisson);
    }

    @Override
    public double cout() {
        return boisson.cout() + 1.2 ;
    }

    @Override
    public String getDescription() {
        return  boisson.getDescription() + " au caramel";
    }
}
