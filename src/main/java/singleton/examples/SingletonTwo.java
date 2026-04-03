package singleton.examples;

//Lazy initialization
//The instance is created only when needed
//Not thread-safe in a multi-threaded environment
//Problem: If multiple threads call getInstance() at the same time,
// multiple instances may be created.
public class SingletonTwo {
    private static SingletonTwo instance;
    private SingletonTwo(){

    }
    public static SingletonTwo getInstance(){
        if(instance==null){
            instance=new SingletonTwo();
        }
        return instance;
    }
}
