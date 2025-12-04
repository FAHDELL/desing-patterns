package decorateur;

import boissons.Boisson;

public abstract class DecorateurBoissson extends Boisson {
    protected  Boisson boisson;

    public DecorateurBoissson(Boisson boisson) {
        this.boisson = boisson;
    }

    @Override
    public abstract String getDescription();


}
