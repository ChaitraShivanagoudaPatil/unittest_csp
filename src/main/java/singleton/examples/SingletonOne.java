package singleton.examples;


//Eager initialization
//The instance is created at the time of class loading.
//Drawback: If the instance is never used, it still gets created, leading to resource wastage.
public class SingletonOne {
    private static final SingletonOne instance=new SingletonOne();
    private SingletonOne(){
    }
    public static SingletonOne getInstance(){
       return instance;
    }

}
