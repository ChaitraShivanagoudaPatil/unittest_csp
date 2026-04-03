package singleton.examples;

// Double-Checked Locking (Best Practice)
//Improves performance by using synchronized inside the if condition.
//Uses volatile to prevent reordering issues.
public class SingletonFour {
private static volatile SingletonFour instance;
private SingletonFour(){

}
public static SingletonFour getInstance(){
    if(instance==null){
        synchronized (SingletonFour.class){
            if(instance==null){
                instance=new SingletonFour();
            }
        }
    }
    return instance;
}
}
