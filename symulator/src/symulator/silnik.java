package symulator;

public class silnik extends komponent{
    protected int maxObroty;
    protected int obroty;
    samochod samochod;
    protected boolean stan;
    int startowe = 1500;
    public silnik(String producent, String model , int maxObroty)
    {
        super(model,producent);
        this.maxObroty = maxObroty;
    }
    String getProducent()
    {
        return producent;
    }
    String getModel()
    {
        return model;
    }
    int uruchom()
    {

        obroty = startowe;
        return obroty;
    }
    int zatrzymaj()
    {
        obroty = 0;
        return obroty;
    }
    int zwieksz_obroty()
    {
        if(obroty+100<maxObroty)
            return obroty+100;

        return obroty;
    }
    int zmniejsz_obroty()
    {
        if(obroty-100>startowe)
            return obroty-100;

        return obroty;
    }
    int GetObroty()
    {
        return obroty;
    }
}
