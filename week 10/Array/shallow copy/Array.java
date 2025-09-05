public class Array implements Cloneable{
private int[] anArray={1, 2, 3, 4, 5, 6};
private int value=10;
public void increment(){
    for(int i=0;i < anArray.length;i++){
        anArray[i]++;
    }
    value++;

}
public String toString(){
    return "Array[0]="+anArray[0] +
    ", last="+anArray[anArray.length-1]+", value="+value;
}
public Object clone() throws CloneNotSupportedException{
   return super.clone();
}
}
