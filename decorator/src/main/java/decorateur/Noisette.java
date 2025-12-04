package decorateur;

import boissons.Boisson;

public class Noisette extends DecorateurBoissson{

    public Noisette(Boisson boisson) {
        super(boisson);
    }

    @Override
    public double cout() {
        return boisson.cout() + 1.9 ;
    }

    @Override
    public String getDescription() {
        return  boisson.getDescription() + " au noisette";
    }
}
