import com.getsdeready.designpatterns.creational.MySingleton;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        /*MySingleton object1 = new MySingleton();
        MySingleton object2 = new MySingleton();

        System.out.println(object1==object2);// false because these objs are having diff instances
        System.out.println(object1);//@6acbcfc0
        System.out.println(object2);//5f184fc6, hashes are different which means both are 2 diff objects*/

        /*MySingleton object1 = MySingleton.getInstance();
        MySingleton object2 = MySingleton.getInstance();*/
        //Earlier where we created getInstance() method but we were directly returning new MySingleton() that is it was still creating different ojects.
        //Solution - private static MySingleton INSTANCE = null;
        /*In the method we are checking the instance is null or not and then creating the instance and returning it
        if(INSTANCE==null){
            INSTANCE =new MySingleton();
        }*/

        /*MySingleton object1 = MySingleton.getInstance();
        MySingleton object2 = MySingleton.getInstance();

        System.out.println(object1==object2);// true because these objs are having diff instances
        System.out.println(object1);//@6acbcfc0
        System.out.println(object2);//@6acbcfc0,*/
        // In the second obj call the instance will not be null and hence it returns previous instance and hence both the objects hashes are same

        //create threads
        /*Thread t1 =new Thread(new SingletonThread());
        Thread t2 =new Thread(new SingletonThread());
        Thread t3 =new Thread(new SingletonThread());
        Thread t4 =new Thread(new SingletonThread());*/

        //start threads in parallel
        /*t1.start();
        t2.start();
        t3.start();
        t4.start();*/

        MySingleton object1 = MySingleton.getInstance();
        MySingleton object2 = MySingleton.getInstance();

        System.out.println(object1 == object2);//true


    }
}
    //Created a Runnable function which is used for creating threads
    class SingletonThread implements Runnable{

        @Override
        public void run() {
            MySingleton object = MySingleton.getInstance();
            System.out.println(object);
        }
    }