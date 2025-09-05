public class Array implements Cloneable{
    private int[] anarray={1, 2, 3, 4, 5, 6};
    private int value=10;
    public void increment(){
        for(int i=0;i<anarray.length;i++){
            anarray[i]++;
        }
        value++;
        }
    public String toString(){
        return "Array[0]="+anarray[0]+", last="+anarray[anarray.length-1]+", Value="+value;
    }
    public Object clone() throws CloneNotSupportedException{
            Array copy= (Array) super.clone();
            copy.anarray=anarray.clone();
            return copy;
    }
     
  
   
}