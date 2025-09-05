public class Driver extends Array {
    public static void testshallowcopy(){
        try{
        Array v1=new Array();
        Array v2=(Array) v1.clone();
        System.out.println("v1 :" + v1);
        System.out.println("v2 :"+ v2);
        // Increment v2
        v2.increment();
        System.out.println("v2 :" + v2);
        // SEE IF IT CHANGE IN V1 ELEMENT AND DATA ITEMS.
        System.out.println("v1: "+ v1);
        }catch ( CloneNotSupportedException e){
            e.printStackTrace();
        }
        
    }
    
}
