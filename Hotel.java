//Erstellen Sie ein neues GitHub-Repository nachname_hotel.
//
public class Hotel
{
    private String name;
    private int zimmer;
    private boolean pool;
    
    public String getName(){
        return name;
    }
    
    public int getZimmer(){
        return zimmer;
    }
    
    public boolean getPool(){
        return pool;
    }
    
    public void setName(String neuName){
        name = neuName;
    }
    
    public void setZimmer(int neuZimmer){
        zimmer = neuZimmer;
    }
    
    public void setPool(boolean neuPool){
        pool = neuPool;
    }
    
    public Hotel()
    {
        setName("UNKN");
        setZimmer(0);
        setPool(false);
    }
    
    public Hotel(String neuName, int neuZimmer, boolean neuPool)
    {
        setName(neuName);
        setZimmer(neuZimmer);
        setPool(neuPool);
    }
    
    
    
}