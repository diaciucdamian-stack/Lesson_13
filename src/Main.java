//clasa este un sablon, tip nou de date
//obiect este o instanta a unei clase

//o clasa poate mosteni de la alta clasa
//permite reutilizarea codului
public class Main{
    public static void main(String[] args){
        Dog myDog = new Dog();
        Cat myCat = new Cat();
        Parrot myParrot = new Parrot();

        myDog.bark();
        myDog.eat();

        myCat.sleep();
        myCat.meow();
        myCat.eat();

        myParrot.speak();
        myParrot.sleep();
        myParrot.eat();

        //datele interne ale unui obiect sunt ascunse
        //se foloseste private pentru variabile si metodele get/set
    }
}


