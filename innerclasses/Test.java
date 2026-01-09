package innerclasses;

public class Test {
    public static void main(String[] args) {
    Car car=new Car("TATA");

//      NEW engine is created with the help of instance of outer class
//     class k name outer.inner object name outer class k object name=inner class k object.new.
    Car.Engine engine=car.new Engine();
    engine.start();
    engine.stop();

    }
}


