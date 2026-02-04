import java.util.Stack;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.Timer;
import java.util.ArrayList;


/**
 * Cette est le coeur du jeu. C'est elle qui va initialise toute
 * ce qui se rapporte au jeu (Interface, lieux, Items, etc...).
 * 
 * @author  Adam Z.
 * @version (Avril 2022)
 */
public class GameEngine implements ActionListener
{
    private Parser        aParser; // Lecteur d'action
    private UserInterface aGui;// Interface
    private Player        aPlayer; // Joueur
    private Timer         aTime; // Time limit
    private ArrayList <Room>  aRoomList; // Liste des lieux
    private ArrayList <Item>  aItemList; // Liste des Items
    private boolean       aTestMode; // En mode test ou non ? 

    /**
     * Constructeur pour les objets de la classe GameEngine
     */
    public GameEngine()
    {
        this.aParser = new Parser();
        this.createRooms();
        this.aTime = new Timer (300000, this);
        this.aTime.start();
        this.aTestMode = false;
    }

    /**
     * Regarde quand le temps limit a ete atteint.
     * @param pE prend en parametre une ActionEvent qui ecoute
     * quand est ce que le temps limit est atteint et s'active 
     * en consequence.
     */
    public void actionPerformed(final ActionEvent pE) 
    {
        this.aTime.stop();
        this.timeLose();
    } 
    
    /**
     * Initialise l'interface graphique.
     * @param pUserInterface prend en parametre une UserInterface.
     */
    public void setGUI( final UserInterface pUserInterface )
    {
        this.aGui = pUserInterface;
        this.printWelcome();
    }

    /**
     * Affiche un message de bienvenue, la description et les sorties
     * du lieu de depart.
     */
    private void printWelcome(){
        this.aGui.println("Welcome to the Medieval Quest game!" + "\n" + "Medieval Quest is a new, incredibly crazy adventure game." + "\n" + "Type '"+ CommandWord.HELP +"' if you need help." + "\n");
        this.printLocationInfo();
        if (this.aPlayer.getCurrentRoom().getImageName() != null) 
        this.aGui.showImage (this.aPlayer.getCurrentRoom().getImageName());
    }

    /**
     * Cree tous les lieux et les lies entre eux. Cree aussi le 
     * joueur, les items et les portes des lieux.
     */
    private void createRooms()
    {
        this.aRoomList = new ArrayList <Room>();
        this.aItemList = new ArrayList <Item>();
        
        // Crée les différents lieux
        Room vGuilde1, vGuilde2, vRoute1, vRoute2, vRoute3, vMaison1, vMaison2, vMaison3, vDonjon, vDonjon1, vDonjon2, vDonjon3, vDonjon4, vDonjon5, vDonjon6 ;
        
        vGuilde1 = new Room("first floor of the guild", "Images/guilde.jpg");
        vGuilde2 = new Room ("second floor of the guild", "Images/guilde2.jpg");
        vRoute1 = new Room ("outside, in the road", "Images/route_1.jpg");
        vRoute2 = new Room ("outside, in the road", "Images/route_2.jpg");
        vRoute3 = new Room ("outside, in the road", "Images/route_3.jpg");
        vMaison1 = new Room ("in a house", "Images/maison_1.jpg");
        vMaison3 = new Room ("in a house", "Images/maison_3.jpg");
        vDonjon = new Room ("in front of a dungeon", "Images/entree_donjon.jpg");
        vDonjon2 = new Room("in front of the first monster", "Images/montre_1.jpg");
        vDonjon3 = new Room ("in front of the second monster", "Images/monstre_2.png");
        vDonjon4 = new Room ("in a tunnel of the dungeon", "Images/tunnek_donjon.jpg");
        vDonjon5 = new Room ("in front of the third monster", "Images/monstre_3.jpg");
        vDonjon6 = new TransporterRoom ("in the treasure room", "Images/salle_tresor.jpg", this.aRoomList);
        
        // Liste des items
        this.aRoomList.add(vDonjon);
        this.aRoomList.add(vDonjon2);
        this.aRoomList.add(vDonjon3);
        this.aRoomList.add(vDonjon4);
        this.aRoomList.add(vDonjon5);
        this.aRoomList.add(vDonjon6);
        this.aRoomList.add(vMaison1);
        this.aRoomList.add(vMaison3);
        this.aRoomList.add(vRoute1);
        this.aRoomList.add(vRoute2);
        this.aRoomList.add(vRoute3);
        this.aRoomList.add(vGuilde1);
        this.aRoomList.add(vGuilde2);
        
        // Crée les différents Items 
        Item vSword = new Item ("Sword" , 20);
        Item vShield = new Item ("Shield", 30);
        Item vPotion = new Item ("potion", 45);
        Item vBow = new Item ("Bow", 25);
        Item vTresor = new Item ("book", 400);
        Beamer vBeamer = new Beamer ("beamer", 200);
        Item vKey1 = new Item ("key1", 10);
        Item vKey2 = new Item ("key2", 1);
        
        // Liste des items
        this.aItemList.add(vSword);
        this.aItemList.add(vShield);
        this.aItemList.add(vPotion);
        this.aItemList.add(vBow);
        this.aItemList.add(vTresor);
        this.aItemList.add(vBeamer);
        this.aItemList.add(vKey1);
        this.aItemList.add(vKey2);
        
        //Crée les différents joueurs
        aPlayer = new Player ("YAYAAA",300);
        
        //Cree les portes
        Door vDoor1 = new Door (vKey1, false);
        Door vDoor2 = new Door (vKey2, false);
        Door vDoor3 = new Door (null, true);
        
        //Cree les PNJ
        PNJ vGuildePNJ1 = new PNJ ("Guest","Welcome to the guild", false);
        PNJ vGuildePNJ2 = new PNJ ("Adult","My daughter has been captured help me", true);
        PNJ vGuildePNJ3 = new PNJ ("Adventurer", "Hi, do you want to team up with me ?", false);
        PNJ vRoadPNJ1 = new PNJ ("Friend", "Hi, it's been a while, what have you been up to ? ", true);
        PNJ vRoadPNJ2 = new PNJ ("Merchant1", "I sell potions, choose the one you want.", true);
        PNJ vRoadPNJ3 = new PNJ ("Merchant2", "I sell swords, choose the one you want.", true);
        PNJ vRoadPNJ4 = new PNJ ("Merchant3", "I sell shields, choose the one you want.", true);
        PNJ vRoadPNJ5 = new PNJ ("Merchant4", "I sell bows, choose the one you want.", true);
        PNJ vDungeonPNJ1 = new PNJ ("The final boss", "AHHHHHHHHHHHHHH, YOU ARE DEAD !!!!!!!", false);

        
        //Met en relation les différents lieux, pour permettre ou non un deplacement
        vGuilde1.setExits ("up", vGuilde2);
        vGuilde1.setExits ("east", vRoute1);
        
        vGuilde2.setExits ("down", vGuilde1);
        
        vRoute1.setExits ("west", vGuilde1);
        vRoute1.setExits ("east", vRoute2);
        
        vRoute2.setExits ("west", vRoute1);
        vRoute2.setExits ("east", vRoute3);
        vRoute2.setExits ("north", vMaison1);
        
        vRoute3.setExits ("west", vRoute2);
        vRoute3.setExits ("east", vDonjon);
        vRoute3.setExits ("south", vMaison3);
        
        vMaison1.setExits ("south", vRoute2);
        vMaison3.setExits ("north", vRoute3);
        
        vDonjon.setExits ("west", vRoute3);
        vDonjon.setExits ("down", vDonjon2);
        vDonjon2.setExits ("up", vDonjon);
        vDonjon2.setExits ("down", vDonjon3);
        vDonjon3.setExits ("up", vDonjon2);
        vDonjon3.setExits ("down", vDonjon4);
        vDonjon4.setExits ("up", vDonjon3);
        vDonjon4.setExits ("down", vDonjon5);
        vDonjon5.setExits ("up", vDonjon4);
        vDonjon5.setExits ("down", vDonjon6);
        vDonjon6.setExits ("up", vDonjon5);
        
        vDonjon.setDoors("down", vDoor1);
        vDonjon4.setDoors("down", vDoor2);
        vRoute2.setDoors("north", vDoor3);
        
        vDonjon2.setDoors("up", vDoor1);
        vDonjon5.setDoors("up", vDoor2);
        vMaison1.setDoors("south", vDoor3);
        
        vRoute2.addItemRoom ("sword", vSword);
        vRoute3.addItemRoom ("shield", vShield);
        vMaison3.addItemRoom ("key2", vKey2);
        vRoute1.addItemRoom ("key1", vKey1);
        vRoute2.addItemRoom ("potion", vPotion);
        vRoute3.addItemRoom ("bow", vBow);
        vDonjon.addItemRoom ("beamer", vBeamer);
        vDonjon6.addItemRoom ("tresor", vTresor);
        
        vGuilde1.addPNJ (vGuildePNJ1);
        vGuilde1.addPNJ (vGuildePNJ2);
        vGuilde2.addPNJ (vGuildePNJ3);
        vRoute1.addPNJ (vRoadPNJ1);
        vRoute2.addPNJ (vRoadPNJ2);
        vRoute2.addPNJ (vRoadPNJ3);
        vRoute3.addPNJ (vRoadPNJ4);
        vRoute3.addPNJ (vRoadPNJ5);
        vDonjon5.addPNJ (vDungeonPNJ1);
        
        aPlayer.setCurrentRoom (vGuilde1);// fais commencé le jeu dans ce lieu
    }
    
    
    /**
     * Interprete la commande tapee par le joueur et en consequence
     * appelle une methode.
     * @param pCommandLine prend en parametre une String qui 
     * qui correspond a ce que le joueur ecrit.
     */
     public void interpretCommand(final String pCommandLine) 
    {
        this.aGui.println( "> " + pCommandLine );
        Command vCommand = this.aParser.getCommand( pCommandLine );
        CommandWord vCommandWord = vCommand.getCommandWord();

        if ( vCommandWord == null ){
            this.aGui.println( "I don't know what you mean..." );
            return;
        }
        
        switch (vCommandWord){
            case HELP:
                this.printHelp(vCommand);
                break;
            case GO:
                this.goRoom( vCommand );
                break;
            case QUIT : 
                this.endGame(vCommand);
                break;
            case BACK:
                this.back(vCommand);
                break;
            case TEST:
                this.test(vCommand);
                break;
            case TAKE:
                this.take(vCommand);
                break;
            case DROP:
                this.drop(vCommand);
                break;
            case INVENTORY:
                this.inventaire(vCommand);
                break;
            case EAT:
                this.eat(vCommand);
                break;
            case CHARGE :
                this.charge ();
                break;
            case FIRE :
                this.fire();
                break;
            case OPEN :
                this.open(vCommand);
                break;
            case CLOSE :
                this.close(vCommand);
                break;
            case LOOK :
                this.look(vCommand);
                break;
            case ALEA :
                this.alea(vCommand);
                break;
            case TALK :
                this.talk(vCommand);
                break;
            case MOVE :
                this.move(vCommand);
                break;
        }
    }

    /**
     * Affiche un message d'aide, avec les commandes 
     * disponibles (commande).
     */
    private void printHelp(final Command pCommand){
        if (pCommand.hasSecondWord())
            this.aGui.println ("The " + CommandWord.HELP + " command doesn't accept a second word.");
        else{
            this.aGui.println("You are lost; You are alone" + "\n" + "You Wander around at the university." + "\n" + "\n" + "Your command words are :");
            this.aGui.println(this.aParser.getCommandString());}
    }
    
    /**
     * Affiche toute les infos du lieu actuel.
     */
    private void printLocationInfo (){
        this.aGui.println(this.aPlayer.getCurrentRoom().getLongDescription());
    }// affiche les directions possibles en fonction du lieu actuel et la description du lieu
    
    /** 
     * Essaye d'aller dans une direction. S'il y a une sortie et 
     * que la porte est ouverte, entre dans la nouvelle pièce, 
     * sinon affiche un message d'erreur.
     */
    private void goRoom(final Command pCommand) 
    {
     if ( ! pCommand.hasSecondWord() ) {
            this.aGui.println( "Go where?" );
            return;
        }
     String vDirection = pCommand.getSecondWord(); 
     if (this.aPlayer.getCurrentRoom().getExit(vDirection) == null)
            this.aGui.println( "There is no door!" );
     else if (aPlayer.goNextRoom (vDirection)) {
        printLocationInfo();
        if (this.aPlayer.getCurrentRoom().getImageName() != null)
        this.aGui.showImage(this.aPlayer.getCurrentRoom().getImageName() );
        this.characterAutoTalk ();
        this.win();
        }
     else if (this.aPlayer.getCurrentRoom().getDoor(vDirection).getItemDoor() == null){
        this.aGui.println("This is a trapdoor, you can't use it");
     }
     else {
        this.aGui.println("There are a locked door, you need to open the door to go to the next room");
        }
        }
    
    /**
     * Affiche toute les caracteristiques du lieu precedent si 
     * le joueur a pu revenir en arriere. Sinon affiche un message
     * d'erreur.
     */
    private void back(final Command pCommand){
        if (pCommand.hasSecondWord()){
            this.aGui.println( "The "+ CommandWord.BACK+ " doesn't accept a second word." );
            }
        else{
            if (aPlayer.goBack() == 1){
            printLocationInfo();
            if (this.aPlayer.getCurrentRoom().getImageName() != null)
                this.aGui.showImage(this.aPlayer.getCurrentRoom().getImageName());
            }
            else if (aPlayer.goBack() == 2){
                this.aGui.println ("The door is close, you need to open it to use the back command");
            }
            else this.aGui.println ("You can't go back."); 
            }
    }
    
    /**
     * Lis un .txt est effectue toute les commandes ecrites dans celui-ci.
     * @param pCommand prend en parametre une commande. 
     */
    private void test(final Command pCommand){
        this.aTestMode = true;
        if (!pCommand.hasSecondWord()){
                this.aGui.println("test what ?");
            }
        else{
            try{
                Scanner vFichier = new Scanner (new File (pCommand.getSecondWord() + ".txt"));
                while (vFichier.hasNext()){
                    interpretCommand (vFichier.nextLine());
                }
            }
            catch (final FileNotFoundException pFNFE){
                this.aGui.println ("Erreur : "+pFNFE);
                }
        }
        this.aTestMode = false;
    }
    
    /**
     * Affiche tout ce qui est relatif a la methode take 
     * contenu dans player.
     * @param pCommand prend en parametre une commande.
     */
    private void take(final Command pCommand){
        if (!pCommand.hasSecondWord())
            this.aGui.println( "take what ?" ); 
        else
            this.aGui.println (this.aPlayer.takeItem(pCommand));
    }
    
    /**
     * Affiche tout ce qui est relatif a la methode drop 
     * contenu dans player.
     * @param pCommand prend en parametre une commande.
     */
    private void drop(final Command pCommand){
        if (!pCommand.hasSecondWord())
            this.aGui.println( "drop what ?" );
        else
            this.aGui.println (this.aPlayer.dropItem(pCommand));
    }
    
    /**
     * Affiche tout ce qui est relatif a la methode inventaire 
     * contenu dans player.
     * @param pCommand prend en parametre une commande.
     */
    private void inventaire(final Command pCommand){
        if (pCommand.hasSecondWord())
            this.aGui.println( "The " + CommandWord.INVENTORY + " command doesn't accept a second word." );
        else
            this.aGui.println (this.aPlayer.inventairePlayer());
    }
    
    /**
     * Affiche tout ce qui est relatif a la methode eat 
     * contenu dans player.
     * @param pCommand prend en parametre une commande.
     */
    private void eat(final Command pCommand){
        if (!pCommand.hasSecondWord())
            this.aGui.println( "eat what ?" );
        else 
            this.aGui.println (this.aPlayer.eatPlayer(pCommand));
    }
    
    /**
     * Affiche un message et une image quand le temps limit est 
     * atteint et arrete le jeu.
     */
    private void timeLose()
    {
        this.aGui.println( "You lose, looooseeeerrrrr" );
        this.aGui.showImage("Images/gameOver.png");
        this.aGui.enable( false );
    }
    
    /**
     * Affiche tout ce qui est relatif a la methode charge 
     * contenu dans player.
     */
    private void charge (){
        this.aGui.println (this.aPlayer.chargePlayer());
    }
    
    /**
     * Affiche tout ce qui est relatif a la methode fire 
     * contenu dans player.
     */
    private void fire(){
        this.aGui.println (this.aPlayer.firePlayer());
        if ( this.aPlayer.getCurrentRoom().getImageName() != null )
            this.aGui.showImage( this.aPlayer.getCurrentRoom().getImageName() );
    }
    
    /**
     * Affiche tout ce qui est relatif a la methode open 
     * contenu dans player.
     * @param pCommand prend en parametre une commande.
     */
    private void open (final Command pCommand){
        if ( ! pCommand.hasSecondWord() ) {
            this.aGui.println( "Open which door, you need to put a direction" );
            return;
        }
        this.aGui.println (this.aPlayer.openDoor(pCommand.getSecondWord()));
    }
    
    /**
     * Affiche tout ce qui est relatif a la methode close 
     * contenu dans player.
     * @param pCommand prend en parametre une commande.
     */
    private void close (final Command pCommand){
        if ( ! pCommand.hasSecondWord() ) {
            this.aGui.println( "Close which door, you need to put a direction" );
            return;
        }
        this.aGui.println (this.aPlayer.closeDoor(pCommand.getSecondWord()));
    }
    
    /**
     * Affiche tout ce qui est relatif a la methode look 
     * contenu dans player.
     * @param pCommand prend en parametre une commande.
     */
    private void look(final Command pCommand){
        if (pCommand.hasSecondWord())
            this.aGui.println( "The " + CommandWord.LOOK + " command doesn't accept a second word." );
        else printLocationInfo();
    }
    
    /**
     * Si le mode test est actif la commande va oblige la 
     * transporterRoom a transporter le joueur dans un certain 
     * lieu. Sinon alea ne fais rien.
     * @param pCommand prend en parametre une commande.
     */
    private void alea(final Command pCommand){
        if (!this.aTestMode){
            TransporterRoom vRoom = (TransporterRoom) this.aRoomList.get(5);
            if (pCommand.hasSecondWord()){
                int vAlea = Integer.parseInt(pCommand.getSecondWord());
                if (vAlea >= 0 && vAlea <= this.aRoomList.size()){
                    vRoom.setAleaInteger(vAlea);
                }
                else
                this.aGui.println ("The room you want to go doesn't exist");
            }
            else
            vRoom.setAleaInteger(-1);
        }
        else
        this.aGui.println ("You can use this command only in test mode");
    }
    
    private void characterAutoTalk (){
        if (!this.aPlayer.getCurrentRoom().getPNJList().isEmpty()){
            this.aGui.println (this.aPlayer.getCurrentRoom().getAutoTalkPNJString());
        }
    }
    
    private void talk (final Command pCommand){
        if (!pCommand.hasSecondWord() ) {
            this.aGui.println( "Who do you want to make speak ? , you need to put a name" );
            return;
        }
        this.aGui.println (this.aPlayer.getCurrentRoom().getSinglePNJTalk(pCommand.getSecondWord()));
    }
    
    private void move (final Command pCommand){
        if (!pCommand.hasSecondWord() ) {
            this.aGui.println( "Who do you want to move ? , you need to put a name" );
            return;
        }
        if (this.aPlayer.getCurrentRoom().getPNJ(pCommand.getSecondWord()) != null){
         RoomRandomizer vRandom = new RoomRandomizer (this.aRoomList);
         vRandom.randomRoom().addPNJ(this.aPlayer.getCurrentRoom().getPNJ(pCommand.getSecondWord()));
         this.aGui.println ("You have just randomly moved a npj to another room");
         this.aPlayer.getCurrentRoom().removePNJ(this.aPlayer.getCurrentRoom().getPNJ(pCommand.getSecondWord()));
        }
        else this.aGui.println ("The npj you are trying to move does not exist or has been written down incorrectly");
    }
    
    private void win(){
        if ((this.aPlayer.getCurrentRoom() == this.aRoomList.get(11)) && (this.aPlayer.getItemList().haveItem(this.aItemList.get(4)))){
            this.aGui.println( "GG YOU ARE TO STRONG FOR THE GAME" );
            this.aGui.showImage("Images/win.jpg");
            this.aGui.enable( false );
        }
    }
    
    /**
     * Affiche un message de fin, quand le jeu se termine.
     * @param pCommand prend en parametre une commande.
     */
    private void endGame(final Command pCommand)
    {
        if (pCommand.hasSecondWord())
            this.aGui.println( "Quit what?" );
        else
        this.aGui.println( "Thank you for playing.  Good bye." );
        this.aGui.enable( false );
    }
}// GameEngine
    
