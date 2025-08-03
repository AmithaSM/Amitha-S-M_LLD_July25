package com.getsdeready.designpatterns.creational;

public class MySingleton {

    //hot start - because it works for single and multithreaded environments
    //problem with hot start at the time of application start, this object will be created
    //prob1- whether you want to use this class or not obj will be created
    //prob2- it will increase the startup time, if this object is too heavy then it will delay the starting up of the app because it will delay the class loading.
    //that is why it is not used frequently.

    //private static final MySingleton INSTANCE = new MySingleton();
    //private - constructor cannot be used outside the class
    private MySingleton(){}

    //since we made the constructor private, create static method inorder to create the instance of the class
    //static variables are shared variables among all the objects

    //singleton for single threaded environments
    //public synchronized static MySingleton getInstance(){

    //Billpugh method
    //Advantage of using this class is not loaded at the same time of class loading, it will be loaded when we are referring the class. we are referring the class while returning. Therefore, it is a cold start
    //final class cannot be extended
    private static final class InstanceHolder {
        //these kinds of classes are called cold start where INSTANCE is initially null
        //cold start
        private static final MySingleton INSTANCE = new MySingleton();
    }

    public static MySingleton getInstance(){
        //comment out if block and then directly return INSTANCE for hot start

        //4 threads came here at the same time

        //synchronized - 1 thread enters
        //problem with synchronized is all the other threads keep waiting - avoid this by using double locking

        //4 threads
        //Double-checked locking
        /*if(INSTANCE==null){ // instance is not null from second thread so it will directly return already created instance
            //4 threads can enter this line at the same time, and it will start creating different instances, and we have to avoid that.
            //Solution is make the method synchronized - only 1 thread can access shared resources so now only 1 thread enters
            //1 thread enters line INSTANCE =new MySingleton(); and all the other threads keep waiting which is a problem

            //to avoid the above problem. follow bellow code which is thread safe, non-performance impacting and singleton implementation

            //4 threads
            synchronized(MySingleton.class){
                // 1st thread, 2nd thread - //2nd thread - no execution of below code
                if(INSTANCE == null){
                    //1 thread
                    INSTANCE =new MySingleton(); // instance is created for thread 1
                }
            }

            //INSTANCE =new MySingleton();
        }*/


        // instance is not null from second thread so it will directly return already created instance
        //4 threads can enter this line at the same time, and it will start creating different instances, and we have to avoid that.
        //Solution is make the method synchronized - only 1 thread can access shared resources so now only 1 thread enters
        //1 thread enters line INSTANCE =new MySingleton(); and all the other threads keep waiting which is a problem
        //to avoid the above problem. follow bellow code which is thread safe, non-performance impacting and singleton implementation
        //4 threads
        // 1st thread, 2nd thread - //2nd thread - no execution of below code
        //1 thread
        // instance is created for thread 1
        //INSTANCE =new MySingleton();
        return InstanceHolder.INSTANCE;
    }
}
