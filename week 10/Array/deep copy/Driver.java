public class Driver {
    public static void testdeepcopy() {
        try{
        Array v1=new Array();
        Array v2=(Array) v1.clone();
        System.out.println("v1:"+v1);
        System.out.println("v2:"+v2);
        v2.increment();
        System.err.println("after increment in v2");
        System.out.println("v2:"+v2);
        System.out.println("v1:"+v1);
       }catch(CloneNotSupportedException e){
        e.printStackTrace();
       }
    }
}
