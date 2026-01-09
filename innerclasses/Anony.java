package innerclasses;

public class Anony {
    
    // Outerclass is child
    // it is used only ek baaar
    // instead of subclass anonymous class bnaskte h
    Outer Anonymous=new Outer(){
        // can write multiple methods in it 
        // ALso can override

    };
    
    Super S1=new Super() {
        public void hello(){
           
        }
    };


}

class Outer{
    public void Outermethod(){

    };
}

interface Super{
    public void hello();
}
