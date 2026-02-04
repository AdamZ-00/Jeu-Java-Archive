/**
 * Cette classe permet de cree un item special, le beamer
 * qui est un teleporteur. D'abord on "charge"(sauvegarde) une 
 * room avec cet item. Puis on tire ("fire") pour que l'item 
 * nous ramene dans la room qu'on a "charge".
 * 
 * @author  Adam Z.
 * @version (Avril 2022)
 */

public class Beamer extends Item
{
  private Room aChargedRoom; // represente la room que le beamer charge
  
  /**
   * Cree un beamer (item special) avec une description, un poids
   */
  public Beamer (final String pDescription, final int pPoids){
      super (pDescription, pPoids);
      this.aChargedRoom = null;
  }
  
  /**
   * Recupere la room que le beamer charge (sauvegarde)
   * @return retourne la room que le beamer a sauvergarder
   */
  public Room getChargedRoom (){
      return this.aChargedRoom;
  }
  
  /**
   * Modifie la valeur de la room sauvergarde
   * par le beamer
   */
  public void setChargedRoom (final Room pRoom){
      this.aChargedRoom = pRoom;
  }
}// Beamer
