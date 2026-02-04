import java.util.ArrayList;
import java.util.Random;

public class RoomRandomizer
{
    private ArrayList aList;
    private Random aRandom;
    
    public RoomRandomizer (final ArrayList pList){
        this.aList = pList;
        this.aRandom = new Random();
    }
    
    public Room randomRoom(){
        int vRandom = (int)this.aRandom.nextInt(this.aList.size());
        return (Room) this.aList.get(vRandom);
    }
    
    public ArrayList getList(){
        return this.aList;
    }
}
