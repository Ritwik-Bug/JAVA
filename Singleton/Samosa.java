package Singleton;

public class Samosa {
    
    // Samosa type: private static variable 
    // for holding the instance
    private static Samosa instance;

    // Constructor private
    private Samosa(){
    }

    // Public method to provide access to the instance
    public static Samosa getinstance(){
        
        // Object of this class
        if(instance==null)
{
    instance=new Samosa();
}        
        return instance;
    }
}
