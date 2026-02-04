/**
 * Cette classe permet de cree les items avec notament le poids
 * et la description.
 * 
 * @author  Adam Z.
 * @version (Avril 2022)
 **/
public class Item
{
    private String aDescription; // represente la description de l'item
    private int    aPoids; // represente le poids le l'item

    /**
     * Cree un item en initialisant ses attributs.
     * @param pDescription prend une String qui correspond a la 
     * description de l'item.
     * @param pPoids prend un int qui correspond au poids de 
     * l'item.
     */
    public Item(final String pDescription, final int pPoids)
    {
        this.aDescription  = pDescription;
        this.aPoids = pPoids;
    } 

    /**
     * Recupere la description de l'objet.
     * @return retourne la description de l'objet.
     */
    public String getDescription()
    {
        return this.aDescription;
    }

    /**
     * Recupere le poids de l'objet.
     * @return le poids de l'objet.
     */
    public int getPoids()
    {
        return this.aPoids;
    }
} // Item
