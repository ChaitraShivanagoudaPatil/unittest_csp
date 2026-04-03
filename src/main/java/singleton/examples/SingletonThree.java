package singleton.examples;

//Thread-safe singleton(Synchronized)
//Uses synchronized to ensure only one instance is created in a multi-threaded environment.
//Drawback: Performance overhead due to synchronization
public class SingletonThree {
    private static SingletonThree instance;
    private SingletonThree(){

    }
    public static synchronized SingletonThree getInstance(){
        if(instance==null){
            instance=new SingletonThree();
        }
        return instance;
    }
}
